package com.alibaba.sdk.android.httpdns.p105n;

import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p094c.C4314b;
import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.n.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4391b {

    /* renamed from: a */
    private C4326b f9399a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.n.b$a */
    public class a implements InterfaceC4390a {
        public a() {
        }

        @Override // com.alibaba.sdk.android.httpdns.p105n.InterfaceC4390a
        /* renamed from: a */
        public void mo11701a(String[] strArr, int[] iArr) {
            C4391b.this.f9399a.m11416a().m11373a(strArr, iArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.n.b$b */
    public class b implements InterfaceC4390a {
        public b() {
        }

        @Override // com.alibaba.sdk.android.httpdns.p105n.InterfaceC4390a
        /* renamed from: a */
        public void mo11701a(String[] strArr, int[] iArr) {
            C4391b.this.f9399a.m11416a().m11378b(strArr, iArr);
        }
    }

    /* renamed from: a */
    public void m11703a(C4314b c4314b) {
        if (c4314b.m11367b() != null && c4314b.m11367b().length > 1) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("start ranking server ips: " + Arrays.toString(c4314b.m11367b()) + ", ports: " + Arrays.toString(c4314b.m11366b()));
            }
            try {
                this.f9399a.m11436c().execute(new RunnableC4392c(this.f9399a.m11441e(), c4314b.m11367b(), c4314b.m11366b(), new a()));
            } catch (Exception unused) {
            }
        }
        if (c4314b.m11365a() == null || c4314b.m11365a().length <= 1 || this.f9399a.m11414a().getNetType(this.f9399a.m11413a()) != NetType.v6) {
            return;
        }
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("start ranking server ipv6s: " + Arrays.toString(c4314b.m11365a()) + ", ports: " + Arrays.toString(c4314b.m11364a()));
        }
        try {
            this.f9399a.m11436c().execute(new RunnableC4392c(this.f9399a.m11441e(), c4314b.m11365a(), c4314b.m11364a(), new b()));
        } catch (Exception unused2) {
        }
    }

    public C4391b(C4326b c4326b) {
        this.f9399a = c4326b;
    }
}
