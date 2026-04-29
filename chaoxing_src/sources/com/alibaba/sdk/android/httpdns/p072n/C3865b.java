package com.alibaba.sdk.android.httpdns.p072n;

import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p061c.C3788b;
import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.n.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3865b {

    /* renamed from: a */
    private C3800b f7672a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.n.b$a */
    public class a implements InterfaceC3864a {
        public a() {
        }

        @Override // com.alibaba.sdk.android.httpdns.p072n.InterfaceC3864a
        /* renamed from: a */
        public void mo8419a(String[] strArr, int[] iArr) {
            C3865b.this.f7672a.m8134a().m8091a(strArr, iArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.n.b$b */
    public class b implements InterfaceC3864a {
        public b() {
        }

        @Override // com.alibaba.sdk.android.httpdns.p072n.InterfaceC3864a
        /* renamed from: a */
        public void mo8419a(String[] strArr, int[] iArr) {
            C3865b.this.f7672a.m8134a().m8096b(strArr, iArr);
        }
    }

    /* renamed from: a */
    public void m8421a(C3788b c3788b) {
        if (c3788b.m8085b() != null && c3788b.m8085b().length > 1) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("start ranking server ips: " + Arrays.toString(c3788b.m8085b()) + ", ports: " + Arrays.toString(c3788b.m8084b()));
            }
            try {
                this.f7672a.m8154c().execute(new RunnableC3866c(this.f7672a.m8159e(), c3788b.m8085b(), c3788b.m8084b(), new a()));
            } catch (Exception unused) {
            }
        }
        if (c3788b.m8083a() == null || c3788b.m8083a().length <= 1 || this.f7672a.m8132a().getNetType(this.f7672a.m8131a()) != NetType.v6) {
            return;
        }
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("start ranking server ipv6s: " + Arrays.toString(c3788b.m8083a()) + ", ports: " + Arrays.toString(c3788b.m8082a()));
        }
        try {
            this.f7672a.m8154c().execute(new RunnableC3866c(this.f7672a.m8159e(), c3788b.m8083a(), c3788b.m8082a(), new b()));
        } catch (Exception unused2) {
        }
    }

    public C3865b(C3800b c3800b) {
        this.f7672a = c3800b;
    }
}
