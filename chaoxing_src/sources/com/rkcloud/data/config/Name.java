package com.rkcloud.data.config;

import kotlin.enums.C35475c;
import kotlin.enums.InterfaceC35473a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Name {
    private static final /* synthetic */ InterfaceC35473a $ENTRIES;
    private static final /* synthetic */ Name[] $VALUES;
    private final String action;
    public static final Name DUAL_STREAM_H_264 = new Name("DUAL_STREAM_H_264", 0, "dualStreamH264");
    public static final Name GET_SCREEN_SIZE_FORM_LOG = new Name("GET_SCREEN_SIZE_FORM_LOG", 1, "getScreenSizeFormLog");
    public static final Name MODE_IN_CALL = new Name("MODE_IN_CALL", 2, "modeInCall");
    public static final Name VIDEO_ENCODER = new Name("VIDEO_ENCODER", 3, "videoEncoder");
    public static final Name VIDEO_DECODER = new Name("VIDEO_DECODER", 4, "videoDecoder");
    public static final Name SOFT_CODEC_DECODER = new Name("SOFT_CODEC_DECODER", 5, "softCodecDecoder");
    public static final Name MAXIMUM_WINDOW_METRICS = new Name("MAXIMUM_WINDOW_METRICS", 6, "maximumWindowMetrics");

    private static final /* synthetic */ Name[] $values() {
        return new Name[]{DUAL_STREAM_H_264, GET_SCREEN_SIZE_FORM_LOG, MODE_IN_CALL, VIDEO_ENCODER, VIDEO_DECODER, SOFT_CODEC_DECODER, MAXIMUM_WINDOW_METRICS};
    }

    static {
        Name[] nameArr$values = $values();
        $VALUES = nameArr$values;
        $ENTRIES = C35475c.m143652c(nameArr$values);
    }

    public static InterfaceC35473a<Name> getEntries() {
        return $ENTRIES;
    }

    public static Name valueOf(String str) {
        return (Name) Enum.valueOf(Name.class, str);
    }

    public static Name[] values() {
        return (Name[]) $VALUES.clone();
    }

    public final String getAction() {
        return this.action;
    }

    private Name(String str, int i11, String str2) {
        this.action = str2;
    }
}
