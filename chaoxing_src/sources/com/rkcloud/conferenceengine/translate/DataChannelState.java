package com.rkcloud.conferenceengine.translate;

import kotlin.enums.C35475c;
import kotlin.enums.InterfaceC35473a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class DataChannelState {
    private static final /* synthetic */ InterfaceC35473a $ENTRIES;
    private static final /* synthetic */ DataChannelState[] $VALUES;
    public static final DataChannelState CONNECTED = new DataChannelState("CONNECTED", 0);
    public static final DataChannelState DISCONNECTED = new DataChannelState("DISCONNECTED", 1);

    private static final /* synthetic */ DataChannelState[] $values() {
        return new DataChannelState[]{CONNECTED, DISCONNECTED};
    }

    static {
        DataChannelState[] dataChannelStateArr$values = $values();
        $VALUES = dataChannelStateArr$values;
        $ENTRIES = C35475c.m143652c(dataChannelStateArr$values);
    }

    public static InterfaceC35473a<DataChannelState> getEntries() {
        return $ENTRIES;
    }

    public static DataChannelState valueOf(String str) {
        return (DataChannelState) Enum.valueOf(DataChannelState.class, str);
    }

    public static DataChannelState[] values() {
        return (DataChannelState[]) $VALUES.clone();
    }

    private DataChannelState(String str, int i11) {
    }
}
