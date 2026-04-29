package com.rkcloud.common;

import kotlin.enums.C35475c;
import kotlin.enums.InterfaceC35473a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LogLevel {
    private static final /* synthetic */ InterfaceC35473a $ENTRIES;
    private static final /* synthetic */ LogLevel[] $VALUES;
    private final int value;
    public static final LogLevel LOG_NONE = new LogLevel("LOG_NONE", 0, 0);
    public static final LogLevel LOG_ERROR = new LogLevel("LOG_ERROR", 1, 1);
    public static final LogLevel LOG_WARN = new LogLevel("LOG_WARN", 2, 2);
    public static final LogLevel LOG_DEBUG = new LogLevel("LOG_DEBUG", 3, 3);
    public static final LogLevel LOG_TRACE = new LogLevel("LOG_TRACE", 4, 4);

    private static final /* synthetic */ LogLevel[] $values() {
        return new LogLevel[]{LOG_NONE, LOG_ERROR, LOG_WARN, LOG_DEBUG, LOG_TRACE};
    }

    static {
        LogLevel[] logLevelArr$values = $values();
        $VALUES = logLevelArr$values;
        $ENTRIES = C35475c.m143652c(logLevelArr$values);
    }

    public static InterfaceC35473a<LogLevel> getEntries() {
        return $ENTRIES;
    }

    public static LogLevel valueOf(String str) {
        return (LogLevel) Enum.valueOf(LogLevel.class, str);
    }

    public static LogLevel[] values() {
        return (LogLevel[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }

    private LogLevel(String str, int i11, int i12) {
        this.value = i12;
    }
}
