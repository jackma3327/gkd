package li.gkd.app.subscription

import li.gkd.app.resources.*
import org.jetbrains.compose.resources.getString

/** Values used only when initialization creates missing built-in subscription files. */
data class SubscriptionDefaults(
    val localName: String,
    val memoryName: String,
    val localGlobalGroups: List<RawSubscription.RawGlobalGroup> = emptyList(),
) {
    companion object {
        suspend fun fromResources(): SubscriptionDefaults =
            SubscriptionDefaults(
                localName = getString(Res.string.subscription_local),
                memoryName = getString(Res.string.subscription_memory),
                localGlobalGroups =
                    LocalDefaultRules.globalGroups(
                        LocalDefaultRuleText(
                            groupName = getString(Res.string.local_rule_group_skip_ad),
                            groupDesc = getString(Res.string.local_rule_group_skip_ad_desc),
                            skipName = getString(Res.string.local_rule_skip_button),
                            skipIconName = getString(Res.string.local_rule_skip_icon),
                            closeAdName = getString(Res.string.local_rule_close_ad),
                        ),
                    ),
            )
    }
}
