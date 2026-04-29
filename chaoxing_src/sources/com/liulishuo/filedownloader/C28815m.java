package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.InterfaceC28803a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.filedownloader.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28815m {

    /* renamed from: a */
    public boolean f108406a;

    /* renamed from: b */
    public InterfaceC28803a[] f108407b;

    /* renamed from: c */
    public AbstractC28813k f108408c;

    /* renamed from: d */
    public List<InterfaceC28803a.a> f108409d;

    /* renamed from: e */
    public Integer f108410e;

    /* renamed from: f */
    public Boolean f108411f;

    /* renamed from: g */
    public Boolean f108412g;

    /* renamed from: h */
    public Boolean f108413h;

    /* renamed from: i */
    public Integer f108414i;

    /* renamed from: j */
    public Integer f108415j;

    /* renamed from: k */
    public Object f108416k;

    /* renamed from: l */
    public String f108417l;

    /* renamed from: b */
    public C28815m m114869b() {
        return m114879l(0);
    }

    /* renamed from: c */
    public C28815m m114870c(List<InterfaceC28803a> list) {
        this.f108406a = true;
        InterfaceC28803a[] interfaceC28803aArr = new InterfaceC28803a[list.size()];
        this.f108407b = interfaceC28803aArr;
        list.toArray(interfaceC28803aArr);
        return this;
    }

    /* renamed from: d */
    public C28815m m114871d(InterfaceC28803a... interfaceC28803aArr) {
        this.f108406a = true;
        this.f108407b = interfaceC28803aArr;
        return this;
    }

    /* renamed from: e */
    public C28815m m114872e(List<InterfaceC28803a> list) {
        this.f108406a = false;
        InterfaceC28803a[] interfaceC28803aArr = new InterfaceC28803a[list.size()];
        this.f108407b = interfaceC28803aArr;
        list.toArray(interfaceC28803aArr);
        return this;
    }

    /* renamed from: f */
    public C28815m m114873f(InterfaceC28803a... interfaceC28803aArr) {
        this.f108406a = false;
        this.f108407b = interfaceC28803aArr;
        return this;
    }

    /* renamed from: g */
    public C28815m m114874g() {
        m114879l(-1);
        return this;
    }

    /* renamed from: a */
    public C28815m m114868a(InterfaceC28803a.a aVar) {
        if (this.f108409d == null) {
            this.f108409d = new ArrayList();
        }
        this.f108409d.add(aVar);
        return this;
    }

    /* renamed from: i */
    public void m114876i() {
        for (InterfaceC28803a interfaceC28803a : this.f108407b) {
            interfaceC28803a.mo114711A();
        }
        m114885r();
    }

    /* renamed from: m */
    public C28815m m114880m(String str) {
        this.f108417l = str;
        return this;
    }

    /* renamed from: p */
    public C28815m m114883p(Object obj) {
        this.f108416k = obj;
        return this;
    }

    /* renamed from: r */
    public void m114885r() {
        for (InterfaceC28803a interfaceC28803a : this.f108407b) {
            interfaceC28803a.mo114725U(this.f108408c);
            Integer num = this.f108410e;
            if (num != null) {
                interfaceC28803a.mo114754x(num.intValue());
            }
            Boolean bool = this.f108411f;
            if (bool != null) {
                interfaceC28803a.mo114738e0(bool.booleanValue());
            }
            Boolean bool2 = this.f108412g;
            if (bool2 != null) {
                interfaceC28803a.mo114744j(bool2.booleanValue());
            }
            Integer num2 = this.f108414i;
            if (num2 != null) {
                interfaceC28803a.mo114755y(num2.intValue());
            }
            Integer num3 = this.f108415j;
            if (num3 != null) {
                interfaceC28803a.mo114718L(num3.intValue());
            }
            Object obj = this.f108416k;
            if (obj != null) {
                interfaceC28803a.mo114715G(obj);
            }
            List<InterfaceC28803a.a> list = this.f108409d;
            if (list != null) {
                Iterator<InterfaceC28803a.a> it = list.iterator();
                while (it.hasNext()) {
                    interfaceC28803a.mo114730Z(it.next());
                }
            }
            String str = this.f108417l;
            if (str != null) {
                interfaceC28803a.mo114732a0(str, true);
            }
            Boolean bool3 = this.f108413h;
            if (bool3 != null) {
                interfaceC28803a.mo114746l(bool3.booleanValue());
            }
            interfaceC28803a.mo114748n().mo114771a();
        }
        m114875h();
    }

    public C28815m(AbstractC28813k abstractC28813k) {
        if (abstractC28813k != null) {
            this.f108408c = abstractC28813k;
            return;
        }
        throw new IllegalArgumentException("create FileDownloadQueueSet must with valid target!");
    }

    /* renamed from: h */
    public void m114875h() {
        C28820p.m114903k().m114915K(this.f108408c, this.f108406a);
    }

    /* renamed from: j */
    public C28815m m114877j(int i11) {
        this.f108410e = Integer.valueOf(i11);
        return this;
    }

    /* renamed from: k */
    public C28815m m114878k(int i11) {
        this.f108415j = Integer.valueOf(i11);
        return this;
    }

    /* renamed from: l */
    public C28815m m114879l(int i11) {
        this.f108414i = Integer.valueOf(i11);
        return this;
    }

    /* renamed from: n */
    public C28815m m114881n(boolean z11) {
        this.f108412g = Boolean.valueOf(z11);
        return this;
    }

    /* renamed from: o */
    public C28815m m114882o(boolean z11) {
        this.f108411f = Boolean.valueOf(z11);
        return this;
    }

    /* renamed from: q */
    public C28815m m114884q(boolean z11) {
        this.f108413h = Boolean.valueOf(z11);
        return this;
    }
}
