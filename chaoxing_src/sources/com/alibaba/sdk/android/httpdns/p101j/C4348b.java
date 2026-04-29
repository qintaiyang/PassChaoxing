package com.alibaba.sdk.android.httpdns.p101j;

import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p101j.RunnableC4349c;
import com.alibaba.sdk.android.httpdns.ranking.IPRankingBean;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.j.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4348b {

    /* renamed from: a */
    private final C4326b f9215a;

    /* renamed from: a */
    private List<IPRankingBean> f9217a;

    /* renamed from: a */
    private RunnableC4349c.a f9216a = new a();

    /* renamed from: a */
    private final ConcurrentSkipListSet<String> f9218a = new ConcurrentSkipListSet<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.j.b$a */
    public class a implements RunnableC4349c.a {
        public a() {
        }

        @Override // com.alibaba.sdk.android.httpdns.p101j.RunnableC4349c.a
        /* renamed from: a */
        public Socket mo11539a() {
            return new Socket();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.j.b$b */
    public class b implements InterfaceC4347a {

        /* renamed from: a */
        final /* synthetic */ InterfaceC4347a f9220a;

        public b(InterfaceC4347a interfaceC4347a) {
            this.f9220a = interfaceC4347a;
        }

        @Override // com.alibaba.sdk.android.httpdns.p101j.InterfaceC4347a
        /* renamed from: a */
        public void mo11534a(String str, String[] strArr) {
            C4348b.this.f9218a.remove(str);
            InterfaceC4347a interfaceC4347a = this.f9220a;
            if (interfaceC4347a != null) {
                interfaceC4347a.mo11534a(str, strArr);
            }
        }
    }

    /* renamed from: a */
    private IPRankingBean m11535a(String str) {
        List<IPRankingBean> list = this.f9217a;
        if (list == null || list.size() <= 0) {
            return null;
        }
        Iterator it = new ArrayList(this.f9217a).iterator();
        while (it.hasNext()) {
            IPRankingBean iPRankingBean = (IPRankingBean) it.next();
            if (str.equals(iPRankingBean.getHostName())) {
                return iPRankingBean;
            }
        }
        return null;
    }

    public C4348b(C4326b c4326b) {
        this.f9215a = c4326b;
    }

    /* renamed from: a */
    public void m11537a(String str, String[] strArr, InterfaceC4347a interfaceC4347a) {
        IPRankingBean iPRankingBeanM11535a;
        String str2;
        if (this.f9215a.m11440d() || (iPRankingBeanM11535a = m11535a(str)) == null || strArr == null || strArr.length <= 1 || this.f9218a.contains(str)) {
            return;
        }
        this.f9218a.add(str);
        try {
            str2 = str;
            try {
                this.f9215a.m11436c().execute(new RunnableC4349c(this.f9216a, str2, strArr, iPRankingBeanM11535a, new b(interfaceC4347a)));
            } catch (Exception unused) {
                this.f9218a.remove(str2);
            }
        } catch (Exception unused2) {
            str2 = str;
        }
    }

    /* renamed from: a */
    public void m11538a(List<IPRankingBean> list) {
        this.f9217a = list;
    }
}
