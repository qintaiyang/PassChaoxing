package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.C25607bi;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.as */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final /* synthetic */ class C25590as {

    /* renamed from: a */
    public static final /* synthetic */ int[] f97617a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f97618b;

    /* renamed from: c */
    public static final /* synthetic */ int[] f97619c;

    /* renamed from: d */
    public static final /* synthetic */ int[] f97620d;

    static {
        int[] iArr = new int[C25607bi.b.values().length];
        f97617a = iArr;
        C25607bi.b bVar = C25607bi.b.LEAKING;
        iArr[bVar.ordinal()] = 1;
        C25607bi.b bVar2 = C25607bi.b.UNKNOWN;
        iArr[bVar2.ordinal()] = 2;
        C25607bi.b bVar3 = C25607bi.b.NOT_LEAKING;
        iArr[bVar3.ordinal()] = 3;
        int[] iArr2 = new int[C25607bi.b.values().length];
        f97618b = iArr2;
        iArr2[bVar.ordinal()] = 1;
        iArr2[bVar2.ordinal()] = 2;
        iArr2[bVar3.ordinal()] = 3;
        int[] iArr3 = new int[C25607bi.b.values().length];
        f97619c = iArr3;
        iArr3[bVar2.ordinal()] = 1;
        iArr3[bVar3.ordinal()] = 2;
        iArr3[bVar.ordinal()] = 3;
        int[] iArr4 = new int[C25607bi.b.values().length];
        f97620d = iArr4;
        iArr4[bVar2.ordinal()] = 1;
        iArr4[bVar.ordinal()] = 2;
        iArr4[bVar3.ordinal()] = 3;
    }
}
