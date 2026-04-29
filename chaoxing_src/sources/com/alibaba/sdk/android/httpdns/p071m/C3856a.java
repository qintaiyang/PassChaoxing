package com.alibaba.sdk.android.httpdns.p071m;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3856a {

    /* renamed from: a */
    private final int f7645a;

    /* renamed from: a */
    private final String f7646a;

    /* renamed from: a */
    public int m8389a(String str) {
        return CommonUtil.getPort(this.f7645a, str);
    }

    /* renamed from: a */
    public String m8390a() {
        return this.f7646a;
    }

    public C3856a(String str, int i9) {
        this.f7646a = str;
        this.f7645a = i9;
    }
}
