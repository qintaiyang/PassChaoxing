package com.rkcloud.rtcengine.protoo;

import kotlin.enums.C35475c;
import kotlin.enums.InterfaceC35473a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ConnectState {
    private static final /* synthetic */ InterfaceC35473a $ENTRIES;
    private static final /* synthetic */ ConnectState[] $VALUES;
    public static final ConnectState IDLE = new ConnectState("IDLE", 0);
    public static final ConnectState CONNECTING = new ConnectState("CONNECTING", 1);
    public static final ConnectState RECONNECTING = new ConnectState("RECONNECTING", 2);
    public static final ConnectState CONNECTED = new ConnectState("CONNECTED", 3);

    private static final /* synthetic */ ConnectState[] $values() {
        return new ConnectState[]{IDLE, CONNECTING, RECONNECTING, CONNECTED};
    }

    static {
        ConnectState[] connectStateArr$values = $values();
        $VALUES = connectStateArr$values;
        $ENTRIES = C35475c.m143652c(connectStateArr$values);
    }

    public static InterfaceC35473a<ConnectState> getEntries() {
        return $ENTRIES;
    }

    public static ConnectState valueOf(String str) {
        return (ConnectState) Enum.valueOf(ConnectState.class, str);
    }

    public static ConnectState[] values() {
        return (ConnectState[]) $VALUES.clone();
    }

    private ConnectState(String str, int i11) {
    }
}
