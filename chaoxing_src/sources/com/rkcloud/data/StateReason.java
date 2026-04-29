package com.rkcloud.data;

import kotlin.enums.C35475c;
import kotlin.enums.InterfaceC35473a;
import yt.C41767e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class StateReason {
    private static final /* synthetic */ InterfaceC35473a $ENTRIES;
    private static final /* synthetic */ StateReason[] $VALUES;
    private final String reason;
    public static final StateReason NONE = new StateReason(C41767e.f151484g, 0, "");
    public static final StateReason VISIBLE = new StateReason("VISIBLE", 1, "The captured region is visible");
    public static final StateReason INVISIBLE = new StateReason("INVISIBLE", 2, "The captured region is invisible");
    public static final StateReason STOP = new StateReason("STOP", 3, "MediaProjection has been stopped");

    private static final /* synthetic */ StateReason[] $values() {
        return new StateReason[]{NONE, VISIBLE, INVISIBLE, STOP};
    }

    static {
        StateReason[] stateReasonArr$values = $values();
        $VALUES = stateReasonArr$values;
        $ENTRIES = C35475c.m143652c(stateReasonArr$values);
    }

    public static InterfaceC35473a<StateReason> getEntries() {
        return $ENTRIES;
    }

    public static StateReason valueOf(String str) {
        return (StateReason) Enum.valueOf(StateReason.class, str);
    }

    public static StateReason[] values() {
        return (StateReason[]) $VALUES.clone();
    }

    public final String getReason() {
        return this.reason;
    }

    private StateReason(String str, int i11, String str2) {
        this.reason = str2;
    }
}
