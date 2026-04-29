package p050m;

import anet.channel.request.BodyEntry;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2891h {
    /* renamed from: A */
    String mo1830A(String str);

    /* renamed from: B */
    void mo1831B(int i2);

    /* renamed from: a */
    List<InterfaceC2884a> mo1833a();

    void addHeader(String str, String str2);

    /* renamed from: b */
    void mo1834b(String str);

    /* renamed from: c */
    int mo1835c();

    /* renamed from: d */
    void mo1836d(List<InterfaceC2890g> list);

    /* renamed from: e */
    String mo1837e();

    /* renamed from: f */
    String mo1838f();

    @Deprecated
    /* renamed from: g */
    InterfaceC2885b mo1839g();

    String getCharset();

    boolean getFollowRedirects();

    InterfaceC2884a[] getHeaders(String str);

    String getMethod();

    List<InterfaceC2890g> getParams();

    int getReadTimeout();

    @Deprecated
    URI getURI();

    @Deprecated
    URL getURL();

    /* renamed from: h */
    void mo1840h(InterfaceC2884a interfaceC2884a);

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
    void mo1845m(List<InterfaceC2884a> list);

    /* renamed from: n */
    int mo1846n();

    /* renamed from: o */
    void mo1847o(int i2);

    /* renamed from: p */
    void mo1848p(String str);

    /* renamed from: q */
    void mo1849q(String str, String str2);

    /* renamed from: r */
    void mo1850r(InterfaceC2884a interfaceC2884a);

    @Deprecated
    /* renamed from: s */
    void mo1851s(boolean z);

    void setFollowRedirects(boolean z);

    @Deprecated
    /* renamed from: t */
    void mo1852t(InterfaceC2885b interfaceC2885b);

    /* renamed from: u */
    Map<String, String> mo1853u();

    /* renamed from: v */
    void mo1854v(String str);

    /* renamed from: w */
    void mo1855w(BodyEntry bodyEntry);

    @Deprecated
    /* renamed from: x */
    void mo1856x(int i2);

    /* renamed from: y */
    void mo1857y(int i2);

    /* renamed from: z */
    void mo1858z(String str);
}
