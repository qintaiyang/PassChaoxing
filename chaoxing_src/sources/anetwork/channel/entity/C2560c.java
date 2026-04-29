package anetwork.channel.entity;

import android.text.TextUtils;
import anet.channel.request.BodyEntry;
import anet.channel.request.Request;
import anet.channel.util.ALog;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p271m.InterfaceC6196a;
import p271m.InterfaceC6197b;
import p271m.InterfaceC6202g;
import p271m.InterfaceC6203h;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.entity.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2560c implements InterfaceC6203h {

    /* renamed from: a */
    @Deprecated
    public URI f1871a;

    /* renamed from: b */
    @Deprecated
    public URL f1872b;

    /* renamed from: c */
    public String f1873c;

    /* renamed from: e */
    public List<InterfaceC6196a> f1875e;

    /* renamed from: g */
    public List<InterfaceC6202g> f1877g;

    /* renamed from: k */
    public int f1881k;

    /* renamed from: l */
    public int f1882l;

    /* renamed from: m */
    public String f1883m;

    /* renamed from: n */
    public String f1884n;

    /* renamed from: o */
    public Map<String, String> f1885o;

    /* renamed from: d */
    public boolean f1874d = true;

    /* renamed from: f */
    public String f1876f = Request.Method.GET;

    /* renamed from: h */
    public int f1878h = 2;

    /* renamed from: i */
    public String f1879i = "utf-8";

    /* renamed from: j */
    public BodyEntry f1880j = null;

    public C2560c() {
    }

    @Override // p271m.InterfaceC6203h
    @Deprecated
    /* renamed from: g */
    public InterfaceC6197b mo1839g() {
        return null;
    }

    @Override // p271m.InterfaceC6203h
    public InterfaceC6196a[] getHeaders(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f1875e != null) {
            for (int i9 = 0; i9 < this.f1875e.size(); i9++) {
                if (this.f1875e.get(i9) != null && this.f1875e.get(i9).getName() != null && this.f1875e.get(i9).getName().equalsIgnoreCase(str)) {
                    arrayList.add(this.f1875e.get(i9));
                }
            }
            if (arrayList.size() > 0) {
                InterfaceC6196a[] interfaceC6196aArr = new InterfaceC6196a[arrayList.size()];
                arrayList.toArray(interfaceC6196aArr);
                return interfaceC6196aArr;
            }
        }
        return null;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: A */
    public String mo1830A(String str) {
        Map<String, String> map = this.f1885o;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: B */
    public void mo1831B(int i9) {
        this.f1878h = i9;
    }

    @Deprecated
    /* renamed from: C */
    public void m1832C(URL url) {
        this.f1872b = url;
        this.f1873c = url.toString();
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: a */
    public List<InterfaceC6196a> mo1833a() {
        return this.f1875e;
    }

    @Override // p271m.InterfaceC6203h
    public void addHeader(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        if (this.f1875e == null) {
            this.f1875e = new ArrayList();
        }
        this.f1875e.add(new C2558a(str, str2));
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: b */
    public void mo1834b(String str) {
        this.f1884n = str;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: c */
    public int mo1835c() {
        return this.f1878h;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: d */
    public void mo1836d(List<InterfaceC6202g> list) {
        this.f1877g = list;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: e */
    public String mo1837e() {
        return this.f1883m;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: f */
    public String mo1838f() {
        return this.f1873c;
    }

    @Override // p271m.InterfaceC6203h
    public String getCharset() {
        return this.f1879i;
    }

    @Override // p271m.InterfaceC6203h
    public boolean getFollowRedirects() {
        return this.f1874d;
    }

    @Override // p271m.InterfaceC6203h
    public String getMethod() {
        return this.f1876f;
    }

    @Override // p271m.InterfaceC6203h
    public List<InterfaceC6202g> getParams() {
        return this.f1877g;
    }

    @Override // p271m.InterfaceC6203h
    public int getReadTimeout() {
        return this.f1882l;
    }

    @Override // p271m.InterfaceC6203h
    @Deprecated
    public URI getURI() {
        URI uri = this.f1871a;
        if (uri != null) {
            return uri;
        }
        if (this.f1873c != null) {
            try {
                this.f1871a = new URI(this.f1873c);
            } catch (Exception e10) {
                ALog.m1717e("anet.RequestImpl", "uri error", this.f1884n, e10, new Object[0]);
            }
        }
        return this.f1871a;
    }

    @Override // p271m.InterfaceC6203h
    @Deprecated
    public URL getURL() {
        URL url = this.f1872b;
        if (url != null) {
            return url;
        }
        if (this.f1873c != null) {
            try {
                this.f1872b = new URL(this.f1873c);
            } catch (Exception e10) {
                ALog.m1717e("anet.RequestImpl", "url error", this.f1884n, e10, new Object[0]);
            }
        }
        return this.f1872b;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: h */
    public void mo1840h(InterfaceC6196a interfaceC6196a) {
        if (interfaceC6196a == null) {
            return;
        }
        if (this.f1875e == null) {
            this.f1875e = new ArrayList();
        }
        int size = this.f1875e.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                break;
            }
            if (interfaceC6196a.getName().equalsIgnoreCase(this.f1875e.get(i9).getName())) {
                this.f1875e.set(i9, interfaceC6196a);
                break;
            }
            i9++;
        }
        if (i9 < this.f1875e.size()) {
            this.f1875e.add(interfaceC6196a);
        }
    }

    @Override // p271m.InterfaceC6203h
    @Deprecated
    /* renamed from: i */
    public boolean mo1841i() {
        return !C7227a.f22671k.equals(mo1830A(C7227a.f22664d));
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: j */
    public BodyEntry mo1842j() {
        return this.f1880j;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: k */
    public String mo1843k() {
        return this.f1884n;
    }

    @Override // p271m.InterfaceC6203h
    @Deprecated
    /* renamed from: l */
    public void mo1844l(URI uri) {
        this.f1871a = uri;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: m */
    public void mo1845m(List<InterfaceC6196a> list) {
        this.f1875e = list;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: n */
    public int mo1846n() {
        return this.f1881k;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: o */
    public void mo1847o(int i9) {
        this.f1881k = i9;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: p */
    public void mo1848p(String str) {
        this.f1879i = str;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: r */
    public void mo1850r(InterfaceC6196a interfaceC6196a) {
        List<InterfaceC6196a> list = this.f1875e;
        if (list != null) {
            list.remove(interfaceC6196a);
        }
    }

    @Override // p271m.InterfaceC6203h
    @Deprecated
    /* renamed from: s */
    public void mo1851s(boolean z9) {
        mo1849q(C7227a.f22664d, z9 ? C7227a.f22670j : C7227a.f22671k);
    }

    @Override // p271m.InterfaceC6203h
    public void setFollowRedirects(boolean z9) {
        this.f1874d = z9;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: t */
    public void mo1852t(InterfaceC6197b interfaceC6197b) {
        this.f1880j = new BodyHandlerEntry(interfaceC6197b);
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: u */
    public Map<String, String> mo1853u() {
        return this.f1885o;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: v */
    public void mo1854v(String str) {
        this.f1883m = str;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: w */
    public void mo1855w(BodyEntry bodyEntry) {
        this.f1880j = bodyEntry;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: y */
    public void mo1857y(int i9) {
        this.f1882l = i9;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: z */
    public void mo1858z(String str) {
        this.f1876f = str;
    }

    @Override // p271m.InterfaceC6203h
    /* renamed from: q */
    public void mo1849q(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f1885o == null) {
            this.f1885o = new HashMap();
        }
        this.f1885o.put(str, str2);
    }

    @Override // p271m.InterfaceC6203h
    @Deprecated
    /* renamed from: x */
    public void mo1856x(int i9) {
        this.f1883m = String.valueOf(i9);
    }

    @Deprecated
    public C2560c(URI uri) {
        this.f1871a = uri;
        this.f1873c = uri.toString();
    }

    @Deprecated
    public C2560c(URL url) {
        this.f1872b = url;
        this.f1873c = url.toString();
    }

    public C2560c(String str) {
        this.f1873c = str;
    }
}
