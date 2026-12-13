package carpet_hao_addition;

import carpet.CarpetServer;
import carpet.api.settings.CarpetRule;
import carpet.api.settings.Rule;

/** Renewable end stone in the End Highlands; registered only on maintained versions. */
public final class RenewableEndStoneSettings {
    public static final String RULE_NAME = "haoRenewableEndStone";

    @Rule(categories = {"Hao"})
    public static boolean haoRenewableEndStone = false;

    private RenewableEndStoneSettings() {
    }

    public static boolean isEnabled() {
        CarpetRule<?> rule = CarpetServer.settingsManager.getCarpetRule(RULE_NAME);
        return rule != null && rule.value() instanceof Boolean enabled && enabled;
    }
}
