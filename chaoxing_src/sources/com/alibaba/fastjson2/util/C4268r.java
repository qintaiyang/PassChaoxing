package com.alibaba.fastjson2.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C4268r {
    /* renamed from: a */
    public static /* synthetic */ long m11176a(long j11, long j12) {
        long j13 = j11 / j12;
        return (j11 - (j12 * j13) != 0 && (((j11 ^ j12) >> 63) | 1) < 0) ? j13 - 1 : j13;
    }
}
