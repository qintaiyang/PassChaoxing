package com.alibaba.sdk.android.httpdns.p104m;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4382a {

    /* renamed from: a */
    private final int f9372a;

    /* renamed from: a */
    private final String f9373a;

    /* renamed from: a */
    public int m11671a(String str) {
        return CommonUtil.getPort(this.f9372a, str);
    }

    /* renamed from: a */
    public String m11672a() {
        return this.f9373a;
    }

    public C4382a(String str, int i11) {
        this.f9373a = str;
        this.f9372a = i11;
    }
}
