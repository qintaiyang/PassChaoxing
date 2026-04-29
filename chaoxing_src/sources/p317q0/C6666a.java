package p317q0;

import com.alibaba.fastjson.AbstractC3221g;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.C3256w;
import com.alibaba.fastjson.serializer.InterfaceC3257x;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.nio.charset.Charset;
import java.util.Map;
import p282n0.C6265j;
import p292o0.InterfaceC6307f;
import p388x0.C7723c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6666a {

    /* renamed from: d */
    public InterfaceC6307f f20108d;

    /* renamed from: h */
    public Map<Class<?>, InterfaceC3257x> f20112h;

    /* renamed from: i */
    public String f20113i;

    /* renamed from: a */
    public Charset f20105a = C7723c.f23726a;

    /* renamed from: b */
    public C3256w f20106b = C3256w.m6610e();

    /* renamed from: c */
    public C6265j f20107c = C6265j.m20829m();

    /* renamed from: e */
    public SerializerFeature[] f20109e = {SerializerFeature.BrowserSecure};

    /* renamed from: f */
    public InterfaceC3257x[] f20110f = new InterfaceC3257x[0];

    /* renamed from: g */
    public Feature[] f20111g = new Feature[0];

    /* renamed from: j */
    public boolean f20114j = true;

    /* renamed from: a */
    public Charset m22002a() {
        return this.f20105a;
    }

    /* renamed from: b */
    public Map<Class<?>, InterfaceC3257x> m22003b() {
        return this.f20112h;
    }

    /* renamed from: c */
    public String m22004c() {
        String str = AbstractC3221g.DEFFAULT_DATE_FORMAT;
        this.f20113i = str;
        return str;
    }

    /* renamed from: d */
    public Feature[] m22005d() {
        return this.f20111g;
    }

    /* renamed from: e */
    public InterfaceC6307f m22006e() {
        return this.f20108d;
    }

    /* renamed from: f */
    public C6265j m22007f() {
        return this.f20107c;
    }

    /* renamed from: g */
    public C3256w m22008g() {
        return this.f20106b;
    }

    /* renamed from: h */
    public InterfaceC3257x[] m22009h() {
        return this.f20110f;
    }

    /* renamed from: i */
    public SerializerFeature[] m22010i() {
        return this.f20109e;
    }

    /* renamed from: j */
    public boolean m22011j() {
        return this.f20114j;
    }

    /* renamed from: k */
    public void m22012k(Charset charset) {
        this.f20105a = charset;
    }

    /* renamed from: l */
    public void m22013l(Map<Class<?>, InterfaceC3257x> map) {
        this.f20112h = map;
    }

    /* renamed from: m */
    public void m22014m(String str) {
        AbstractC3221g.DEFFAULT_DATE_FORMAT = str;
        this.f20113i = str;
    }

    /* renamed from: n */
    public void m22015n(Feature... featureArr) {
        this.f20111g = featureArr;
    }

    /* renamed from: o */
    public void m22016o(InterfaceC6307f interfaceC6307f) {
        this.f20108d = interfaceC6307f;
    }

    /* renamed from: p */
    public void m22017p(C6265j c6265j) {
        this.f20107c = c6265j;
    }

    /* renamed from: q */
    public void m22018q(C3256w c3256w) {
        this.f20106b = c3256w;
    }

    /* renamed from: r */
    public void m22019r(InterfaceC3257x... interfaceC3257xArr) {
        this.f20110f = interfaceC3257xArr;
    }

    /* renamed from: s */
    public void m22020s(SerializerFeature... serializerFeatureArr) {
        this.f20109e = serializerFeatureArr;
    }

    /* renamed from: t */
    public void m22021t(boolean z9) {
        this.f20114j = z9;
    }
}
