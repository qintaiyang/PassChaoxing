package anetwork.channel.entity;

import android.text.TextUtils;
import anet.channel.request.BodyEntry;
import anet.channel.util.ALog;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p754m.InterfaceC37577a;
import p754m.InterfaceC37578b;
import p754m.InterfaceC37583g;
import p754m.InterfaceC37584h;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2755c implements InterfaceC37584h {

    /* renamed from: a */
    @Deprecated
    public URI f2601a;

    /* renamed from: b */
    @Deprecated
    public URL f2602b;

    /* renamed from: c */
    public String f2603c;

    /* renamed from: e */
    public List<InterfaceC37577a> f2605e;

    /* renamed from: g */
    public List<InterfaceC37583g> f2607g;

    /* renamed from: k */
    public int f2611k;

    /* renamed from: l */
    public int f2612l;

    /* renamed from: m */
    public String f2613m;

    /* renamed from: n */
    public String f2614n;

    /* renamed from: o */
    public Map<String, String> f2615o;

    /* renamed from: d */
    public boolean f2604d = true;

    /* renamed from: f */
    public String f2606f = "GET";

    /* renamed from: h */
    public int f2608h = 2;

    /* renamed from: i */
    public String f2609i = "utf-8";

    /* renamed from: j */
    public BodyEntry f2610j = null;

    public C2755c() {
    }

    @Override // p754m.InterfaceC37584h
    @Deprecated
    /* renamed from: g */
    public InterfaceC37578b mo2775g() {
        return null;
    }

    @Override // p754m.InterfaceC37584h
    public InterfaceC37577a[] getHeaders(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f2605e != null) {
            for (int i11 = 0; i11 < this.f2605e.size(); i11++) {
                if (this.f2605e.get(i11) != null && this.f2605e.get(i11).getName() != null && this.f2605e.get(i11).getName().equalsIgnoreCase(str)) {
                    arrayList.add(this.f2605e.get(i11));
                }
            }
            if (arrayList.size() > 0) {
                InterfaceC37577a[] interfaceC37577aArr = new InterfaceC37577a[arrayList.size()];
                arrayList.toArray(interfaceC37577aArr);
                return interfaceC37577aArr;
            }
        }
        return null;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: A */
    public String mo2766A(String str) {
        Map<String, String> map = this.f2615o;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: B */
    public void mo2767B(int i11) {
        this.f2608h = i11;
    }

    @Deprecated
    /* renamed from: C */
    public void m2768C(URL url) {
        this.f2602b = url;
        this.f2603c = url.toString();
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: a */
    public List<InterfaceC37577a> mo2769a() {
        return this.f2605e;
    }

    @Override // p754m.InterfaceC37584h
    public void addHeader(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        if (this.f2605e == null) {
            this.f2605e = new ArrayList();
        }
        this.f2605e.add(new C2753a(str, str2));
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: b */
    public void mo2770b(String str) {
        this.f2614n = str;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: c */
    public int mo2771c() {
        return this.f2608h;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: d */
    public void mo2772d(List<InterfaceC37583g> list) {
        this.f2607g = list;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: e */
    public String mo2773e() {
        return this.f2613m;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: f */
    public String mo2774f() {
        return this.f2603c;
    }

    @Override // p754m.InterfaceC37584h
    public String getCharset() {
        return this.f2609i;
    }

    @Override // p754m.InterfaceC37584h
    public boolean getFollowRedirects() {
        return this.f2604d;
    }

    @Override // p754m.InterfaceC37584h
    public String getMethod() {
        return this.f2606f;
    }

    @Override // p754m.InterfaceC37584h
    public List<InterfaceC37583g> getParams() {
        return this.f2607g;
    }

    @Override // p754m.InterfaceC37584h
    public int getReadTimeout() {
        return this.f2612l;
    }

    @Override // p754m.InterfaceC37584h
    @Deprecated
    public URI getURI() {
        URI uri = this.f2601a;
        if (uri != null) {
            return uri;
        }
        if (this.f2603c != null) {
            try {
                this.f2601a = new URI(this.f2603c);
            } catch (Exception e11) {
                ALog.m2653e("anet.RequestImpl", "uri error", this.f2614n, e11, new Object[0]);
            }
        }
        return this.f2601a;
    }

    @Override // p754m.InterfaceC37584h
    @Deprecated
    public URL getURL() {
        URL url = this.f2602b;
        if (url != null) {
            return url;
        }
        if (this.f2603c != null) {
            try {
                this.f2602b = new URL(this.f2603c);
            } catch (Exception e11) {
                ALog.m2653e("anet.RequestImpl", "url error", this.f2614n, e11, new Object[0]);
            }
        }
        return this.f2602b;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: h */
    public void mo2776h(InterfaceC37577a interfaceC37577a) {
        if (interfaceC37577a == null) {
            return;
        }
        if (this.f2605e == null) {
            this.f2605e = new ArrayList();
        }
        int size = this.f2605e.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                break;
            }
            if (interfaceC37577a.getName().equalsIgnoreCase(this.f2605e.get(i11).getName())) {
                this.f2605e.set(i11, interfaceC37577a);
                break;
            }
            i11++;
        }
        if (i11 < this.f2605e.size()) {
            this.f2605e.add(interfaceC37577a);
        }
    }

    @Override // p754m.InterfaceC37584h
    @Deprecated
    /* renamed from: i */
    public boolean mo2777i() {
        return !"false".equals(mo2766A(C40111a.f146194d));
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: j */
    public BodyEntry mo2778j() {
        return this.f2610j;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: k */
    public String mo2779k() {
        return this.f2614n;
    }

    @Override // p754m.InterfaceC37584h
    @Deprecated
    /* renamed from: l */
    public void mo2780l(URI uri) {
        this.f2601a = uri;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: m */
    public void mo2781m(List<InterfaceC37577a> list) {
        this.f2605e = list;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: n */
    public int mo2782n() {
        return this.f2611k;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: o */
    public void mo2783o(int i11) {
        this.f2611k = i11;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: p */
    public void mo2784p(String str) {
        this.f2609i = str;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: r */
    public void mo2786r(InterfaceC37577a interfaceC37577a) {
        List<InterfaceC37577a> list = this.f2605e;
        if (list != null) {
            list.remove(interfaceC37577a);
        }
    }

    @Override // p754m.InterfaceC37584h
    @Deprecated
    /* renamed from: s */
    public void mo2787s(boolean z11) {
        mo2785q(C40111a.f146194d, z11 ? C40111a.f146200j : "false");
    }

    @Override // p754m.InterfaceC37584h
    public void setFollowRedirects(boolean z11) {
        this.f2604d = z11;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: t */
    public void mo2788t(InterfaceC37578b interfaceC37578b) {
        this.f2610j = new BodyHandlerEntry(interfaceC37578b);
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: u */
    public Map<String, String> mo2789u() {
        return this.f2615o;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: v */
    public void mo2790v(String str) {
        this.f2613m = str;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: w */
    public void mo2791w(BodyEntry bodyEntry) {
        this.f2610j = bodyEntry;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: y */
    public void mo2793y(int i11) {
        this.f2612l = i11;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: z */
    public void mo2794z(String str) {
        this.f2606f = str;
    }

    @Override // p754m.InterfaceC37584h
    /* renamed from: q */
    public void mo2785q(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f2615o == null) {
            this.f2615o = new HashMap();
        }
        this.f2615o.put(str, str2);
    }

    @Override // p754m.InterfaceC37584h
    @Deprecated
    /* renamed from: x */
    public void mo2792x(int i11) {
        this.f2613m = String.valueOf(i11);
    }

    @Deprecated
    public C2755c(URI uri) {
        this.f2601a = uri;
        this.f2603c = uri.toString();
    }

    @Deprecated
    public C2755c(URL url) {
        this.f2602b = url;
        this.f2603c = url.toString();
    }

    public C2755c(String str) {
        this.f2603c = str;
    }
}
