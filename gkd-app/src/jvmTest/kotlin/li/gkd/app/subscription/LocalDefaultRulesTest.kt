package li.gkd.app.subscription

import kotlinx.serialization.encodeToString
import li.gkd.app.model.ExcludeData
import li.gkd.app.rule.RuleGroupPolicy
import li.gkd.app.rule.RuleGroupSources
import li.gkd.db.SubsItem
import li.gkd.db.SubscriptionIds
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalDefaultRulesTest {
    @Test
    fun seededLocalGroupMatchesOtherAppsAfterFileRoundTrip() {
        val groups = LocalDefaultRules.globalGroups(text)
        // The local file is written as JSON and read back by the same parser the repository uses.
        val encoded =
            SubscriptionJson.json.encodeToString(
                RawSubscription(
                    id = SubscriptionIds.LOCAL,
                    name = "Local",
                    version = 0,
                    globalGroups = groups,
                ),
            )
        val subscription = RawSubscriptionParser.parse(encoded, json5 = false)
        val group = subscription.globalGroups.single()
        assertEquals(groups.single().key, group.key)
        assertEquals(text.groupName, group.name)
        assertEquals(listOf(1, 2, 3), group.rules.map { it.key })
        // Selector and type validation; an invalid selector would silently disable the group.
        assertTrue(group.valid)
        assertEquals(true, group.enable)
        assertEquals(true, group.matchAnyApp)
        assertEquals("activity", group.resetMatch)
        assertTrue(RuleGroupPolicy.getGroupEnabled(group, null))
        // On by default in ordinary apps; the launcher and system apps stay untouched.
        assertEquals(
            true,
            RuleGroupPolicy.getGlobalGroupChecked(
                subscription,
                ExcludeData.parse(null),
                group,
                appId = "com.example.app",
                launcherAppId = "com.example.launcher",
                systemAppIds = emptySet(),
            ),
        )
        assertEquals(
            false,
            RuleGroupPolicy.getGlobalGroupChecked(
                subscription,
                ExcludeData.parse(null),
                group,
                appId = "com.example.launcher",
                launcherAppId = "com.example.launcher",
                systemAppIds = emptySet(),
            ),
        )
        assertEquals(
            false,
            RuleGroupPolicy.getGlobalGroupChecked(
                subscription,
                ExcludeData.parse(null),
                group,
                appId = "com.android.systemui",
                launcherAppId = "com.example.launcher",
                systemAppIds = setOf("com.android.systemui"),
            ),
        )
        // Enabled item plus seeded rules is what makes the built-in rules run without importing.
        assertEquals(
            1,
            RuleGroupSources.usedSubscriptions(
                    listOf(SubsItem(SubscriptionIds.LOCAL, enable = true, order = 0)),
                    mapOf(SubscriptionIds.LOCAL to subscription),
                )
                .size,
        )
    }

    private val text =
        LocalDefaultRuleText(
            groupName = "Skip ads",
            groupDesc = "Tap skip or close-ad buttons in other apps",
            skipName = "Skip button",
            skipIconName = "Skip icon",
            closeAdName = "Close ad",
        )
}
