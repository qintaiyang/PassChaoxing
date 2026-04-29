package com.alibaba.sdk.android.httpdns.p100i;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.net.UnknownHostException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.i.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4338b extends AbstractC4342f implements InterfaceC4340d, InterfaceC4341e {
    @Override // com.alibaba.sdk.android.httpdns.p100i.AbstractC4342f, com.alibaba.sdk.android.httpdns.p100i.InterfaceC4341e
    /* renamed from: a */
    public int mo11507a() {
        return ((AbstractC4342f) this).f9205b;
    }

    /* renamed from: a */
    private void m11506a() {
        ((AbstractC4342f) this).f9211e++;
    }

    /* renamed from: d */
    public void m11513d(int i11) {
        ((AbstractC4342f) this).f9205b = i11 | ((AbstractC4342f) this).f9205b;
    }

    /* renamed from: e */
    public void m11514e(int i11) {
        ((AbstractC4342f) this).f9205b = i11 | ((AbstractC4342f) this).f9205b;
    }

    /* renamed from: f */
    public void m11515f(int i11) {
        ((AbstractC4342f) this).f9205b = i11 | ((AbstractC4342f) this).f9205b;
    }

    public C4338b(long j11) {
        ((AbstractC4342f) this).f9203a = j11;
        ((AbstractC4342f) this).f9202a = 5;
        ((AbstractC4342f) this).f9211e = 1;
    }

    /* renamed from: a */
    public void m11508a(long j11) {
        ((AbstractC4342f) this).f9203a = j11;
    }

    /* renamed from: a */
    public void m11509a(RequestIpType requestIpType) {
        int i11;
        if (requestIpType == RequestIpType.v4) {
            i11 = ((AbstractC4342f) this).f9205b | 1;
        } else if (requestIpType == RequestIpType.v6) {
            i11 = ((AbstractC4342f) this).f9205b | 2;
        } else if (requestIpType != RequestIpType.both) {
            return;
        } else {
            i11 = ((AbstractC4342f) this).f9205b | 3;
        }
        ((AbstractC4342f) this).f9205b = i11;
    }

    @Override // com.alibaba.sdk.android.httpdns.p100i.InterfaceC4340d
    /* renamed from: a */
    public void mo11510a(AbstractC4342f abstractC4342f) {
        m11508a(abstractC4342f.mo11507a());
        ((AbstractC4342f) this).f9206b = abstractC4342f.m11527d();
        int iM11520b = m11520b() * m11523c();
        m11506a();
        m11519a((iM11520b + abstractC4342f.m11520b()) / m11523c());
        if (!TextUtils.isEmpty(abstractC4342f.m11521b())) {
            this.f9213f = abstractC4342f.m11521b();
        }
        if (TextUtils.isEmpty(abstractC4342f.m11524c())) {
            return;
        }
        this.f9214g = abstractC4342f.m11524c();
    }

    @Override // com.alibaba.sdk.android.httpdns.p100i.InterfaceC4341e
    /* renamed from: a */
    public /* synthetic */ void mo11511a(String str) throws UnknownHostException {
        C4346j.m11533a(this, str);
    }

    @Override // com.alibaba.sdk.android.httpdns.p100i.InterfaceC4340d
    /* renamed from: a */
    public boolean mo11512a(AbstractC4342f abstractC4342f) {
        return abstractC4342f != null && TextUtils.equals(m11518a(), abstractC4342f.m11518a()) && m11528e() == abstractC4342f.m11528e();
    }
}
