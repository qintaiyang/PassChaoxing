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
public class C3750k implements Closeable {

    /* renamed from: a */
    public final Reader f7423a;

    /* renamed from: b */
    public final JSONReader f7424b;

    public C3750k(Reader reader) {
        this(reader, new Feature[0]);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.k$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7425a;

        static {
            int[] iArr = new int[Feature.values().length];
            f7425a = iArr;
            try {
                iArr[Feature.SupportArrayToBean.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7425a[Feature.UseNativeJavaObject.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7425a[Feature.SupportAutoType.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C3750k(Reader reader, Feature... featureArr) {
        JSONReader.C3837b c3837bCreateReadContext = AbstractC3746g.createReadContext(AbstractC3746g.DEFAULT_PARSER_FEATURE, featureArr);
        this.f7424b = JSONReader.m10025z1(reader, c3837bCreateReadContext);
        this.f7423a = reader;
        for (Feature feature : featureArr) {
            if (feature == Feature.SupportArrayToBean) {
                c3837bCreateReadContext.m10178d(JSONReader.Feature.SupportArrayToBean);
            }
        }
    }

    /* renamed from: D */
    public <T> T m9813D(Class<T> cls) {
        this.f7424b.mo10119k1(':');
        try {
            return (T) this.f7424b.mo10065T1(cls);
        } catch (com.alibaba.fastjson2.JSONException e11) {
            throw new JSONException(e11.getMessage(), e11.getCause());
        }
    }

    /* renamed from: a */
    public void m9814a(Feature feature, boolean z11) {
        int i11 = a.f7425a[feature.ordinal()];
        JSONReader.Feature feature2 = i11 != 1 ? i11 != 2 ? i11 != 3 ? null : JSONReader.Feature.SupportAutoType : JSONReader.Feature.UseNativeObject : JSONReader.Feature.SupportArrayToBean;
        if (feature2 == null) {
            return;
        }
        this.f7424b.m10153t0().m10176b(feature2, z11);
    }

    /* renamed from: c0 */
    public void m9815c0(Object obj) {
        this.f7424b.mo10119k1(':');
        this.f7424b.m10092b3(obj, new JSONReader.Feature[0]);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f7423a.close();
    }

    /* renamed from: f0 */
    public String m9816f0() {
        this.f7424b.mo10119k1(':');
        return this.f7424b.mo10101e3();
    }

    /* renamed from: g */
    public void m9817g() {
        if (!this.f7424b.mo10119k1(']')) {
            throw new JSONException("not support operation");
        }
        this.f7424b.mo10119k1(',');
    }

    /* renamed from: h */
    public void m9818h() {
        if (!this.f7424b.mo10119k1('}')) {
            throw new JSONException(this.f7424b.mo10047K0("not support operation"));
        }
        this.f7424b.mo10119k1(',');
    }

    /* renamed from: i */
    public Locale m9819i() {
        return this.f7424b.m10153t0().m10185k();
    }

    /* renamed from: i0 */
    public void m9820i0(TimeZone timeZone) {
        this.f7424b.m10153t0().m10173A(timeZone);
    }

    /* renamed from: j */
    public TimeZone m9821j() {
        return this.f7424b.m10153t0().m10192r();
    }

    /* renamed from: l0 */
    public void m9822l0() {
        this.f7424b.mo10119k1(':');
        if (!this.f7424b.mo10119k1('[')) {
            throw new JSONException("not support operation");
        }
    }

    /* renamed from: m0 */
    public void m9823m0() {
        this.f7424b.mo10119k1(':');
        if (!this.f7424b.mo10119k1('{')) {
            throw new JSONException("not support operation");
        }
    }

    /* renamed from: p */
    public boolean m9824p() {
        char cM10126m0;
        return (this.f7424b.m10055O0() || (cM10126m0 = this.f7424b.m10126m0()) == ']' || cM10126m0 == '}') ? false : true;
    }

    /* renamed from: q */
    public Integer m9825q() {
        this.f7424b.mo10119k1(':');
        return this.f7424b.mo10164w2();
    }

    public Object readObject() {
        this.f7424b.mo10119k1(':');
        return this.f7424b.mo10083Z1();
    }

    public void setLocale(Locale locale) {
        this.f7424b.m10153t0().m10199y(locale);
    }

    /* renamed from: v */
    public Long m9826v() {
        this.f7424b.mo10119k1(':');
        return this.f7424b.mo10170y2();
    }
}
