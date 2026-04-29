package com.baidu.platform.comapi.bmsdk.style;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.bmsdk.style.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5152a {
    /* renamed from: a */
    public static int m16216a(int i11) {
        int i12 = ((-16777216) & i11) >> 24;
        int i13 = (65280 & i11) >> 8;
        return ((i11 & 255) << 16) | (i12 << 24) | (i13 << 8) | ((16711680 & i11) >> 16);
    }
}
