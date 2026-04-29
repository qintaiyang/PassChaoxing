package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.AbstractC3221g;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.serializer.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3241h {

    /* renamed from: a */
    public final SerializeWriter f5742a;

    /* renamed from: b */
    public final JSONWriter f5743b;

    /* renamed from: c */
    public C3255v f5744c;

    public C3241h() {
        this(new SerializeWriter());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.serializer.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5745a;

        static {
            int[] iArr = new int[SerializerFeature.values().length];
            f5745a = iArr;
            try {
                iArr[SerializerFeature.UseISO8601DateFormat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5745a[SerializerFeature.WriteMapNullValue.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5745a[SerializerFeature.WriteNullListAsEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5745a[SerializerFeature.WriteNullStringAsEmpty.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5745a[SerializerFeature.WriteNullNumberAsZero.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5745a[SerializerFeature.WriteNullBooleanAsFalse.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5745a[SerializerFeature.BrowserCompatible.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5745a[SerializerFeature.WriteClassName.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5745a[SerializerFeature.WriteNonStringValueAsString.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5745a[SerializerFeature.WriteEnumUsingToString.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5745a[SerializerFeature.NotWriteRootClassName.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5745a[SerializerFeature.IgnoreErrorGetter.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f5745a[SerializerFeature.WriteDateUseDateFormat.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f5745a[SerializerFeature.BeanToArray.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f5745a[SerializerFeature.UseSingleQuotes.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public C3241h(C3256w c3256w) {
        this(new SerializeWriter(c3256w, new SerializerFeature[0]));
    }

    /* renamed from: l */
    public static void m6580l(SerializeWriter serializeWriter, Object obj) {
        serializeWriter.f5731b.mo7009l1(obj);
    }

    /* renamed from: a */
    public void m6581a(SerializerFeature serializerFeature, boolean z9) {
        if (!z9) {
            throw new JSONException("not support");
        }
        JSONWriter.C3313a c3313aM6983c0 = this.f5743b.m6983c0();
        switch (a.f5745a[serializerFeature.ordinal()]) {
            case 1:
                c3313aM6983c0.m7060F("iso8601");
                return;
            case 2:
                c3313aM6983c0.m7068b(JSONWriter.Feature.WriteNulls);
                return;
            case 3:
                c3313aM6983c0.m7068b(JSONWriter.Feature.WriteNullListAsEmpty);
                return;
            case 4:
                c3313aM6983c0.m7068b(JSONWriter.Feature.WriteNullStringAsEmpty);
                return;
            case 5:
                c3313aM6983c0.m7068b(JSONWriter.Feature.WriteNullNumberAsZero);
                return;
            case 6:
                c3313aM6983c0.m7068b(JSONWriter.Feature.WriteNullBooleanAsFalse);
                return;
            case 7:
                c3313aM6983c0.m7068b(JSONWriter.Feature.BrowserCompatible);
                return;
            case 8:
                c3313aM6983c0.m7068b(JSONWriter.Feature.WriteClassName);
                return;
            case 9:
                c3313aM6983c0.m7068b(JSONWriter.Feature.WriteNonStringValueAsString);
                return;
            case 10:
                c3313aM6983c0.m7068b(JSONWriter.Feature.WriteEnumUsingToString);
                return;
            case 11:
                c3313aM6983c0.m7068b(JSONWriter.Feature.NotWriteRootClassName);
                return;
            case 12:
                c3313aM6983c0.m7068b(JSONWriter.Feature.IgnoreErrorGetter);
                return;
            case 13:
                c3313aM6983c0.m7060F(AbstractC3221g.DEFFAULT_DATE_FORMAT);
                return;
            case 14:
                c3313aM6983c0.m7068b(JSONWriter.Feature.BeanToArray);
                return;
            case 15:
                c3313aM6983c0.m7068b(JSONWriter.Feature.UseSingleQuotes);
                return;
            default:
                return;
        }
    }

    /* renamed from: b */
    public List<AbstractC3230a> m6582b() {
        return this.f5742a.m6550c();
    }

    /* renamed from: c */
    public List<AbstractC3234c> m6583c() {
        return this.f5742a.m6551d();
    }

    /* renamed from: d */
    public C3255v m6584d() {
        return this.f5744c;
    }

    /* renamed from: e */
    public C3256w m6585e() {
        return this.f5742a.f5730a;
    }

    /* renamed from: f */
    public List<InterfaceC3249p> m6586f() {
        return this.f5742a.m6552e();
    }

    /* renamed from: g */
    public InterfaceC3251r m6587g(Class<?> cls) {
        return this.f5742a.f5730a.m6615f(cls);
    }

    /* renamed from: h */
    public List<InterfaceC3253t> m6588h() {
        return this.f5742a.m6553f();
    }

    /* renamed from: i */
    public List<InterfaceC3237d0> m6589i() {
        return this.f5742a.m6554g();
    }

    /* renamed from: j */
    public SerializeWriter m6590j() {
        return this.f5742a;
    }

    /* renamed from: k */
    public void m6591k(C3255v c3255v) {
        this.f5744c = c3255v;
    }

    /* renamed from: m */
    public final void m6592m(Object obj) {
        this.f5743b.mo7009l1(obj);
    }

    /* renamed from: n */
    public void m6593n(String str) {
        this.f5743b.mo7023p2(str);
    }

    /* renamed from: o */
    public void m6594o(boolean z9) {
        this.f5743b.mo7029r1(z9);
    }

    /* renamed from: p */
    public final void m6595p(Object obj, Class cls) {
        this.f5743b.m7008l0(cls).mo6506y(this.f5743b, 0);
    }

    /* renamed from: q */
    public void m6596q(int i9) {
        this.f5743b.mo6962O1(i9);
    }

    /* renamed from: r */
    public void m6597r(long j9) {
        this.f5743b.mo6964Q1(j9);
    }

    /* renamed from: s */
    public void m6598s() {
        this.f5743b.mo6995g2();
    }

    public String toString() {
        return this.f5743b.toString();
    }

    public C3241h(JSONWriter jSONWriter) {
        this(new SerializeWriter(jSONWriter));
    }

    public C3241h(SerializeWriter serializeWriter) {
        this.f5742a = serializeWriter;
        this.f5743b = serializeWriter.f5731b;
    }

    public C3241h(SerializeWriter serializeWriter, C3256w c3256w) {
        this.f5742a = serializeWriter;
        this.f5743b = serializeWriter.f5731b;
    }
}
