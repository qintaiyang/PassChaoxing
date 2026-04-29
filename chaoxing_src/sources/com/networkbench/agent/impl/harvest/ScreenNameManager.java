package com.networkbench.agent.impl.harvest;

import com.networkbench.agent.impl.util.C29713x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ScreenNameManager {
    private static String currentActivityName = "";
    private static String currentFragmentName = "";

    public static String getCurrentActivityName() {
        return currentActivityName;
    }

    public static String getCurrentFragmentName() {
        return currentFragmentName;
    }

    public static final String getCurrentScreenName() {
        return C29713x.m120074c(currentFragmentName) ? currentActivityName : currentFragmentName;
    }

    public static void setCurrentActivityName(String str) {
        if (str == null) {
            str = "";
        }
        currentActivityName = str;
    }

    public static void setCurrentFragmentName(String str) {
        if (str == null) {
            str = "";
        }
        currentFragmentName = str;
    }
}
