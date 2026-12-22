package li.gkd.app.subscription

/** Creation-time texts of the built-in local rules, resolved once when the local file is created. */
data class LocalDefaultRuleText(
    val groupName: String,
    val groupDesc: String,
    val skipName: String,
    val skipIconName: String,
    val closeAdName: String,
)

/**
 * Rules that work without importing any subscription: skip splash ads and close ad popups in other
 * apps. Actions are limited per activity and reset with it, so a label that stays on screen cannot
 * be tapped repeatedly.
 */
object LocalDefaultRules {
    fun globalGroups(text: LocalDefaultRuleText): List<RawSubscription.RawGlobalGroup> =
        listOf(
            RawSubscription.RawGlobalGroup(
                key = 1,
                name = text.groupName,
                desc = text.groupDesc,
                enable = true,
                scopeKeys = null,
                actionCd = null,
                actionDelay = null,
                fastQuery = null,
                matchRoot = null,
                matchDelay = null,
                matchTime = null,
                actionMaximum = null,
                resetMatch = "activity",
                actionCdKey = null,
                actionMaximumKey = null,
                priorityTime = null,
                priorityActionMaximum = null,
                order = null,
                forcedTime = null,
                snapshotUrls = null,
                excludeSnapshotUrls = null,
                exampleUrls = null,
                matchAnyApp = true,
                matchSystemApp = null,
                matchLauncher = null,
                disableIfAppGroupMatch = null,
                rules =
                    listOf(
                        globalRule(
                            key = 1,
                            name = text.skipName,
                            selector = "[text^=\"跳过\"]",
                            actionMaximum = 3,
                        ),
                        globalRule(
                            key = 2,
                            name = text.closeAdName,
                            selector = "[text=\"关闭广告\"]",
                            actionMaximum = 2,
                        ),
                        // Icon-only skip buttons expose no text, only a content description.
                        globalRule(
                            key = 3,
                            name = text.skipIconName,
                            selector = "[desc^=\"跳过\"]",
                            actionMaximum = 3,
                        ),
                    ),
                apps = null,
            ),
        )

    private fun globalRule(
        key: Int,
        name: String,
        selector: String,
        actionMaximum: Int,
    ): RawSubscription.RawGlobalRule =
        RawSubscription.RawGlobalRule(
            key = key,
            name = name,
            actionCd = null,
            actionDelay = null,
            fastQuery = null,
            matchRoot = null,
            matchDelay = null,
            matchTime = null,
            actionMaximum = actionMaximum,
            resetMatch = null,
            actionCdKey = null,
            actionMaximumKey = null,
            priorityTime = null,
            priorityActionMaximum = null,
            order = null,
            forcedTime = null,
            snapshotUrls = null,
            excludeSnapshotUrls = null,
            exampleUrls = null,
            preKeys = null,
            // Plain click: the clicked node when it is clickable, otherwise its center.
            action = "click",
            position = null,
            swipeArg = null,
            matches = listOf(selector),
            excludeMatches = null,
            excludeAllMatches = null,
            anyMatches = null,
            apps = null,
        )
}
