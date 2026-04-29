package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson2.JSONReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3225k implements Closeable {

    /* renamed from: a */
    public final Reader f5696a;

    /* renamed from: b */
    public final JSONReader f5697b;

    public C3225k(Reader reader) {
        this(reader, new Feature[0]);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.k$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5698a;

        static {
            int[] iArr = new int[Feature.values().length];
            f5698a = iArr;
            try {
                iArr[Feature.SupportArrayToBean.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5698a[Feature.UseNativeJavaObject.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5698a[Feature.SupportAutoType.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C3225k(Reader reader, Feature... featureArr) {
        JSONReader.C3311b c3311bCreateReadContext = AbstractC3221g.createReadContext(AbstractC3221g.DEFAULT_PARSER_FEATURE, featureArr);
        this.f5697b = JSONReader.m6743z1(reader, c3311bCreateReadContext);
        this.f5696a = reader;
        for (Feature feature : featureArr) {
            if (feature == Feature.SupportArrayToBean) {
                c3311bCreateReadContext.m6896d(JSONReader.Feature.SupportArrayToBean);
            }
        }
    }

    /* renamed from: D */
    public <T> T m6525D(Class<T> cls) {
        this.f5697b.mo6837k1(':');
        try {
            return (T) this.f5697b.mo6783T1(cls);
        } catch (com.alibaba.fastjson2.JSONException e10) {
            throw new JSONException(e10.getMessage(), e10.getCause());
        }
    }

    /* renamed from: a */
    public void m6526a(Feature feature, boolean z9) {
        int i9 = a.f5698a[feature.ordinal()];
        JSONReader.Feature feature2 = i9 != 1 ? i9 != 2 ? i9 != 3 ? null : JSONReader.Feature.SupportAutoType : JSONReader.Feature.UseNativeObject : JSONReader.Feature.SupportArrayToBean;
        if (feature2 == null) {
            return;
        }
        this.f5697b.m6871t0().m6894b(feature2, z9);
    }

    /* renamed from: c0 */
    public void m6527c0(Object obj) {
        this.f5697b.mo6837k1(':');
        this.f5697b.m6810b3(obj, new JSONReader.Feature[0]);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5696a.close();
    }

    /* renamed from: f0 */
    public String m6528f0() {
        this.f5697b.mo6837k1(':');
        return this.f5697b.mo6819e3();
    }

    /* renamed from: g */
    public void m6529g() {
        if (!this.f5697b.mo6837k1(']')) {
            throw new JSONException("not support operation");
        }
        this.f5697b.mo6837k1(',');
    }

    /* renamed from: h */
    public void m6530h() {
        if (!this.f5697b.mo6837k1('}')) {
            throw new JSONException(this.f5697b.mo6765K0("not support operation"));
        }
        this.f5697b.mo6837k1(',');
    }

    /* renamed from: i */
    public Locale m6531i() {
        return this.f5697b.m6871t0().m6903k();
    }

    /* renamed from: i0 */
    public void m6532i0(TimeZone timeZone) {
        this.f5697b.m6871t0().m6891A(timeZone);
    }

    /* renamed from: j */
    public TimeZone m6533j() {
        return this.f5697b.m6871t0().m6910r();
    }

    /* renamed from: l0 */
    public void m6534l0() {
        this.f5697b.mo6837k1(':');
        if (!this.f5697b.mo6837k1('[')) {
            throw new JSONException("not support operation");
        }
    }

    /* renamed from: m0 */
    public void m6535m0() {
        this.f5697b.mo6837k1(':');
        if (!this.f5697b.mo6837k1('{')) {
            throw new JSONException("not support operation");
        }
    }

    /* renamed from: p */
    public boolean m6536p() {
        char cM6844m0;
        return (this.f5697b.m6773O0() || (cM6844m0 = this.f5697b.m6844m0()) == ']' || cM6844m0 == '}') ? false : true;
    }

    /* renamed from: q */
    public Integer m6537q() {
        this.f5697b.mo6837k1(':');
        return this.f5697b.mo6882w2();
    }

    public Object readObject() {
        this.f5697b.mo6837k1(':');
        return this.f5697b.mo6801Z1();
    }

    public void setLocale(Locale locale) {
        this.f5697b.m6871t0().m6917y(locale);
    }

    /* renamed from: v */
    public Long m6538v() {
        this.f5697b.mo6837k1(':');
        return this.f5697b.mo6888y2();
    }
}
