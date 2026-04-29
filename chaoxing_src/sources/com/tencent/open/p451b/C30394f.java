package com.tencent.open.p451b;

import com.tencent.open.utils.C30420h;
import com.tencent.open.utils.C30422j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30394f {
    /* renamed from: a */
    public static int m123080a(String str) {
        int iM123233a;
        if (C30420h.m123213a() == null || (iM123233a = C30422j.m123224a(C30420h.m123213a(), str).m123233a("Common_BusinessReportFrequency")) == 0) {
            return 100;
        }
        return iM123233a;
    }

    /* renamed from: a */
    public static int m123079a() {
        int iM123233a = C30422j.m123224a(C30420h.m123213a(), (String) null).m123233a("Common_HttpRetryCount");
        if (iM123233a == 0) {
            return 2;
        }
        return iM123233a;
    }
}
