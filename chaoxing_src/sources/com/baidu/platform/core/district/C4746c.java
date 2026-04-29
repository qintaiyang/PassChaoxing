package com.baidu.platform.core.district;

import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.domain.InterfaceC4791c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.district.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4746c extends AbstractC4613c {
    /* renamed from: b */
    private void m13361b(String str) {
        this.f12857c.m13495a("qt", "ext");
        this.f12857c.m13495a("num", "1000");
        this.f12857c.m13495a("l", "10");
        this.f12857c.m13495a("ie", "utf-8");
        this.f12857c.m13495a("oue", "1");
        this.f12857c.m13495a("res", "api");
        this.f12857c.m13495a("fromproduct", "android_map_sdk");
        this.f12857c.m13495a("uid", str);
    }

    public C4746c(String str) {
        m13361b(str);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13486p();
    }
}
