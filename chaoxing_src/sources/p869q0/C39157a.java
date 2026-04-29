package p869q0;

import com.alibaba.fastjson.AbstractC3746g;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.C3781w;
import com.alibaba.fastjson.serializer.InterfaceC3782x;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.nio.charset.Charset;
import java.util.Map;
import p1069x0.C41261c;
import p772n0.C37835j;
import p797o0.InterfaceC38038f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39157a {

    /* renamed from: d */
    public InterfaceC38038f f142380d;

    /* renamed from: h */
    public Map<Class<?>, InterfaceC3782x> f142384h;

    /* renamed from: i */
    public String f142385i;

    /* renamed from: a */
    public Charset f142377a = C41261c.f149935a;

    /* renamed from: b */
    public C3781w f142378b = C3781w.m9894e();

    /* renamed from: c */
    public C37835j f142379c = C37835j.m155628m();

    /* renamed from: e */
    public SerializerFeature[] f142381e = {SerializerFeature.BrowserSecure};

    /* renamed from: f */
    public InterfaceC3782x[] f142382f = new InterfaceC3782x[0];

    /* renamed from: g */
    public Feature[] f142383g = new Feature[0];

    /* renamed from: j */
    public boolean f142386j = true;

    /* renamed from: a */
    public Charset m159486a() {
        return this.f142377a;
    }

    /* renamed from: b */
    public Map<Class<?>, InterfaceC3782x> m159487b() {
        return this.f142384h;
    }

    /* renamed from: c */
    public String m159488c() {
        String str = AbstractC3746g.DEFFAULT_DATE_FORMAT;
        this.f142385i = str;
        return str;
    }

    /* renamed from: d */
    public Feature[] m159489d() {
        return this.f142383g;
    }

    /* renamed from: e */
    public InterfaceC38038f m159490e() {
        return this.f142380d;
    }

    /* renamed from: f */
    public C37835j m159491f() {
        return this.f142379c;
    }

    /* renamed from: g */
    public C3781w m159492g() {
        return this.f142378b;
    }

    /* renamed from: h */
    public InterfaceC3782x[] m159493h() {
        return this.f142382f;
    }

    /* renamed from: i */
    public SerializerFeature[] m159494i() {
        return this.f142381e;
    }

    /* renamed from: j */
    public boolean m159495j() {
        return this.f142386j;
    }

    /* renamed from: k */
    public void m159496k(Charset charset) {
        this.f142377a = charset;
    }

    /* renamed from: l */
    public void m159497l(Map<Class<?>, InterfaceC3782x> map) {
        this.f142384h = map;
    }

    /* renamed from: m */
    public void m159498m(String str) {
        AbstractC3746g.DEFFAULT_DATE_FORMAT = str;
        this.f142385i = str;
    }

    /* renamed from: n */
    public void m159499n(Feature... featureArr) {
        this.f142383g = featureArr;
    }

    /* renamed from: o */
    public void m159500o(InterfaceC38038f interfaceC38038f) {
        this.f142380d = interfaceC38038f;
    }

    /* renamed from: p */
    public void m159501p(C37835j c37835j) {
        this.f142379c = c37835j;
    }

    /* renamed from: q */
    public void m159502q(C3781w c3781w) {
        this.f142378b = c3781w;
    }

    /* renamed from: r */
    public void m159503r(InterfaceC3782x... interfaceC3782xArr) {
        this.f142382f = interfaceC3782xArr;
    }

    /* renamed from: s */
    public void m159504s(SerializerFeature... serializerFeatureArr) {
        this.f142381e = serializerFeatureArr;
    }

    /* renamed from: t */
    public void m159505t(boolean z11) {
        this.f142386j = z11;
    }
}
