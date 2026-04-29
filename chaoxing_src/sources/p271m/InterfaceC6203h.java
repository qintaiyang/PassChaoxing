package p271m;

import anet.channel.request.BodyEntry;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC6203h {
    /* renamed from: A */
    String mo1830A(String str);

    /* renamed from: B */
    void mo1831B(int i9);

    /* renamed from: a */
    List<InterfaceC6196a> mo1833a();

    void addHeader(String str, String str2);

    /* renamed from: b */
    void mo1834b(String str);

    /* renamed from: c */
    int mo1835c();

    /* renamed from: d */
    void mo1836d(List<InterfaceC6202g> list);

    /* renamed from: e */
    String mo1837e();

    /* renamed from: f */
    String mo1838f();

    @Deprecated
    /* renamed from: g */
    InterfaceC6197b mo1839g();

    String getCharset();

    boolean getFollowRedirects();

    InterfaceC6196a[] getHeaders(String str);

    String getMethod();

    List<InterfaceC6202g> getParams();

    int getReadTimeout();

    @Deprecated
    URI getURI();

    @Deprecated
    URL getURL();

    /* renamed from: h */
    void mo1840h(InterfaceC6196a interfaceC6196a);

    @Deprecated
    /* renamed from: i */
    boolean mo1841i();

    /* renamed from: j */
    BodyEntry mo1842j();

    /* renamed from: k */
    String mo1843k();

    @Deprecated
    /* renamed from: l */
    void mo1844l(URI uri);

    /* renamed from: m */
    void mo1845m(List<InterfaceC6196a> list);

    /* renamed from: n */
    int mo1846n();

    /* renamed from: o */
    void mo1847o(int i9);

    /* renamed from: p */
    void mo1848p(String str);

    /* renamed from: q */
    void mo1849q(String str, String str2);

    /* renamed from: r */
    void mo1850r(InterfaceC6196a interfaceC6196a);

    @Deprecated
    /* renamed from: s */
    void mo1851s(boolean z9);

    void setFollowRedirects(boolean z9);

    @Deprecated
    /* renamed from: t */
    void mo1852t(InterfaceC6197b interfaceC6197b);

    /* renamed from: u */
    Map<String, String> mo1853u();

    /* renamed from: v */
    void mo1854v(String str);

    /* renamed from: w */
    void mo1855w(BodyEntry bodyEntry);

    @Deprecated
    /* renamed from: x */
    void mo1856x(int i9);

    /* renamed from: y */
    void mo1857y(int i9);

    /* renamed from: z */
    void mo1858z(String str);
}
