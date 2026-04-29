package com.rkcloud.rtcengine.model;

import kotlin.enums.C35475c;
import kotlin.enums.InterfaceC35473a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ConsumerState {
    private static final /* synthetic */ InterfaceC35473a $ENTRIES;
    private static final /* synthetic */ ConsumerState[] $VALUES;
    public static final ConsumerState IDLE = new ConsumerState("IDLE", 0);
    public static final ConsumerState CONSUMING = new ConsumerState("CONSUMING", 1);
    public static final ConsumerState CONSUMED = new ConsumerState("CONSUMED", 2);

    private static final /* synthetic */ ConsumerState[] $values() {
        return new ConsumerState[]{IDLE, CONSUMING, CONSUMED};
    }

    static {
        ConsumerState[] consumerStateArr$values = $values();
        $VALUES = consumerStateArr$values;
        $ENTRIES = C35475c.m143652c(consumerStateArr$values);
    }

    public static InterfaceC35473a<ConsumerState> getEntries() {
        return $ENTRIES;
    }

    public static ConsumerState valueOf(String str) {
        return (ConsumerState) Enum.valueOf(ConsumerState.class, str);
    }

    public static ConsumerState[] values() {
        return (ConsumerState[]) $VALUES.clone();
    }

    private ConsumerState(String str, int i11) {
    }
}
