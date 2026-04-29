package p754m;

import anet.channel.request.BodyEntry;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC37584h {
    /* renamed from: A */
    String mo2766A(String str);

    /* renamed from: B */
    void mo2767B(int i11);

    /* renamed from: a */
    List<InterfaceC37577a> mo2769a();

    void addHeader(String str, String str2);

    /* renamed from: b */
    void mo2770b(String str);

    /* renamed from: c */
    int mo2771c();

    /* renamed from: d */
    void mo2772d(List<InterfaceC37583g> list);

    /* renamed from: e */
    String mo2773e();

    /* renamed from: f */
    String mo2774f();

    @Deprecated
    /* renamed from: g */
    InterfaceC37578b mo2775g();

    String getCharset();

    boolean getFollowRedirects();

    InterfaceC37577a[] getHeaders(String str);

    String getMethod();

    List<InterfaceC37583g> getParams();

    int getReadTimeout();

    @Deprecated
    URI getURI();

    @Deprecated
    URL getURL();

    /* renamed from: h */
    void mo2776h(InterfaceC37577a interfaceC37577a);

    @Deprecated
    /* renamed from: i */
    boolean mo2777i();

    /* renamed from: j */
    BodyEntry mo2778j();

    /* renamed from: k */
    String mo2779k();

    @Deprecated
    /* renamed from: l */
    void mo2780l(URI uri);

    /* renamed from: m */
    void mo2781m(List<InterfaceC37577a> list);

    /* renamed from: n */
    int mo2782n();

    /* renamed from: o */
    void mo2783o(int i11);

    /* renamed from: p */
    void mo2784p(String str);

    /* renamed from: q */
    void mo2785q(String str, String str2);

    /* renamed from: r */
    void mo2786r(InterfaceC37577a interfaceC37577a);

    @Deprecated
    /* renamed from: s */
    void mo2787s(boolean z11);

    void setFollowRedirects(boolean z11);

    @Deprecated
    /* renamed from: t */
    void mo2788t(InterfaceC37578b interfaceC37578b);

    /* renamed from: u */
    Map<String, String> mo2789u();

    /* renamed from: v */
    void mo2790v(String str);

    /* renamed from: w */
    void mo2791w(BodyEntry bodyEntry);

    @Deprecated
    /* renamed from: x */
    void mo2792x(int i11);

    /* renamed from: y */
    void mo2793y(int i11);

    /* renamed from: z */
    void mo2794z(String str);
}
