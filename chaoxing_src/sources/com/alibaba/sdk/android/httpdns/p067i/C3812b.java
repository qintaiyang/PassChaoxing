package com.alibaba.sdk.android.httpdns.p067i;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.net.UnknownHostException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.i.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3812b extends AbstractC3816f implements InterfaceC3814d, InterfaceC3815e {
    @Override // com.alibaba.sdk.android.httpdns.p067i.AbstractC3816f, com.alibaba.sdk.android.httpdns.p067i.InterfaceC3815e
    /* renamed from: a */
    public int mo8225a() {
        return ((AbstractC3816f) this).f7478b;
    }

    /* renamed from: a */
    private void m8224a() {
        ((AbstractC3816f) this).f7484e++;
    }

    /* renamed from: d */
    public void m8231d(int i9) {
        ((AbstractC3816f) this).f7478b = i9 | ((AbstractC3816f) this).f7478b;
    }

    /* renamed from: e */
    public void m8232e(int i9) {
        ((AbstractC3816f) this).f7478b = i9 | ((AbstractC3816f) this).f7478b;
    }

    /* renamed from: f */
    public void m8233f(int i9) {
        ((AbstractC3816f) this).f7478b = i9 | ((AbstractC3816f) this).f7478b;
    }

    public C3812b(long j9) {
        ((AbstractC3816f) this).f7476a = j9;
        ((AbstractC3816f) this).f7475a = 5;
        ((AbstractC3816f) this).f7484e = 1;
    }

    /* renamed from: a */
    public void m8226a(long j9) {
        ((AbstractC3816f) this).f7476a = j9;
    }

    /* renamed from: a */
    public void m8227a(RequestIpType requestIpType) {
        int i9;
        if (requestIpType == RequestIpType.v4) {
            i9 = ((AbstractC3816f) this).f7478b | 1;
        } else if (requestIpType == RequestIpType.v6) {
            i9 = ((AbstractC3816f) this).f7478b | 2;
        } else if (requestIpType != RequestIpType.both) {
            return;
        } else {
            i9 = ((AbstractC3816f) this).f7478b | 3;
        }
        ((AbstractC3816f) this).f7478b = i9;
    }

    @Override // com.alibaba.sdk.android.httpdns.p067i.InterfaceC3814d
    /* renamed from: a */
    public void mo8228a(AbstractC3816f abstractC3816f) {
        m8226a(abstractC3816f.mo8225a());
        ((AbstractC3816f) this).f7479b = abstractC3816f.m8245d();
        int iM8238b = m8238b() * m8241c();
        m8224a();
        m8237a((iM8238b + abstractC3816f.m8238b()) / m8241c());
        if (!TextUtils.isEmpty(abstractC3816f.m8239b())) {
            this.f7486f = abstractC3816f.m8239b();
        }
        if (TextUtils.isEmpty(abstractC3816f.m8242c())) {
            return;
        }
        this.f7487g = abstractC3816f.m8242c();
    }

    @Override // com.alibaba.sdk.android.httpdns.p067i.InterfaceC3815e
    /* renamed from: a */
    public /* synthetic */ void mo8229a(String str) throws UnknownHostException {
        C3820j.m8251a(this, str);
    }

    @Override // com.alibaba.sdk.android.httpdns.p067i.InterfaceC3814d
    /* renamed from: a */
    public boolean mo8230a(AbstractC3816f abstractC3816f) {
        return abstractC3816f != null && TextUtils.equals(m8236a(), abstractC3816f.m8236a()) && m8246e() == abstractC3816f.m8246e();
    }
}
