package com.alibaba.sdk.android.httpdns.p068j;

import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p068j.RunnableC3823c;
import com.alibaba.sdk.android.httpdns.ranking.IPRankingBean;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.j.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3822b {

    /* renamed from: a */
    private final C3800b f7488a;

    /* renamed from: a */
    private List<IPRankingBean> f7490a;

    /* renamed from: a */
    private RunnableC3823c.a f7489a = new a();

    /* renamed from: a */
    private final ConcurrentSkipListSet<String> f7491a = new ConcurrentSkipListSet<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.j.b$a */
    public class a implements RunnableC3823c.a {
        public a() {
        }

        @Override // com.alibaba.sdk.android.httpdns.p068j.RunnableC3823c.a
        /* renamed from: a */
        public Socket mo8257a() {
            return new Socket();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.j.b$b */
    public class b implements InterfaceC3821a {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3821a f7493a;

        public b(InterfaceC3821a interfaceC3821a) {
            this.f7493a = interfaceC3821a;
        }

        @Override // com.alibaba.sdk.android.httpdns.p068j.InterfaceC3821a
        /* renamed from: a */
        public void mo8252a(String str, String[] strArr) {
            C3822b.this.f7491a.remove(str);
            InterfaceC3821a interfaceC3821a = this.f7493a;
            if (interfaceC3821a != null) {
                interfaceC3821a.mo8252a(str, strArr);
            }
        }
    }

    /* renamed from: a */
    private IPRankingBean m8253a(String str) {
        List<IPRankingBean> list = this.f7490a;
        if (list == null || list.size() <= 0) {
            return null;
        }
        Iterator it = new ArrayList(this.f7490a).iterator();
        while (it.hasNext()) {
            IPRankingBean iPRankingBean = (IPRankingBean) it.next();
            if (str.equals(iPRankingBean.getHostName())) {
                return iPRankingBean;
            }
        }
        return null;
    }

    public C3822b(C3800b c3800b) {
        this.f7488a = c3800b;
    }

    /* renamed from: a */
    public void m8255a(String str, String[] strArr, InterfaceC3821a interfaceC3821a) {
        IPRankingBean iPRankingBeanM8253a;
        String str2;
        if (this.f7488a.m8158d() || (iPRankingBeanM8253a = m8253a(str)) == null || strArr == null || strArr.length <= 1 || this.f7491a.contains(str)) {
            return;
        }
        this.f7491a.add(str);
        try {
            str2 = str;
            try {
                this.f7488a.m8154c().execute(new RunnableC3823c(this.f7489a, str2, strArr, iPRankingBeanM8253a, new b(interfaceC3821a)));
            } catch (Exception unused) {
                this.f7491a.remove(str2);
            }
        } catch (Exception unused2) {
            str2 = str;
        }
    }

    /* renamed from: a */
    public void m8256a(List<IPRankingBean> list) {
        this.f7490a = list;
    }
}
