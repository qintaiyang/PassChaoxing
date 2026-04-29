package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.AbstractC3746g;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.serializer.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3766h {

    /* renamed from: a */
    public final SerializeWriter f7469a;

    /* renamed from: b */
    public final JSONWriter f7470b;

    /* renamed from: c */
    public C3780v f7471c;

    public C3766h() {
        this(new SerializeWriter());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.serializer.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7472a;

        static {
            int[] iArr = new int[SerializerFeature.values().length];
            f7472a = iArr;
            try {
                iArr[SerializerFeature.UseISO8601DateFormat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7472a[SerializerFeature.WriteMapNullValue.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7472a[SerializerFeature.WriteNullListAsEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7472a[SerializerFeature.WriteNullStringAsEmpty.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7472a[SerializerFeature.WriteNullNumberAsZero.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7472a[SerializerFeature.WriteNullBooleanAsFalse.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7472a[SerializerFeature.BrowserCompatible.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7472a[SerializerFeature.WriteClassName.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7472a[SerializerFeature.WriteNonStringValueAsString.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7472a[SerializerFeature.WriteEnumUsingToString.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7472a[SerializerFeature.NotWriteRootClassName.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7472a[SerializerFeature.IgnoreErrorGetter.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7472a[SerializerFeature.WriteDateUseDateFormat.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f7472a[SerializerFeature.BeanToArray.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f7472a[SerializerFeature.UseSingleQuotes.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public C3766h(C3781w c3781w) {
        this(new SerializeWriter(c3781w, new SerializerFeature[0]));
    }

    /* renamed from: l */
    public static void m9866l(SerializeWriter serializeWriter, Object obj) {
        serializeWriter.f7458b.mo10291l1(obj);
    }

    /* renamed from: a */
    public void m9867a(SerializerFeature serializerFeature, boolean z11) {
        if (!z11) {
            throw new JSONException("not support");
        }
        JSONWriter.C3839a c3839aM10265c0 = this.f7470b.m10265c0();
        switch (a.f7472a[serializerFeature.ordinal()]) {
            case 1:
                c3839aM10265c0.m10342F("iso8601");
                return;
            case 2:
                c3839aM10265c0.m10350b(JSONWriter.Feature.WriteNulls);
                return;
            case 3:
                c3839aM10265c0.m10350b(JSONWriter.Feature.WriteNullListAsEmpty);
                return;
            case 4:
                c3839aM10265c0.m10350b(JSONWriter.Feature.WriteNullStringAsEmpty);
                return;
            case 5:
                c3839aM10265c0.m10350b(JSONWriter.Feature.WriteNullNumberAsZero);
                return;
            case 6:
                c3839aM10265c0.m10350b(JSONWriter.Feature.WriteNullBooleanAsFalse);
                return;
            case 7:
                c3839aM10265c0.m10350b(JSONWriter.Feature.BrowserCompatible);
                return;
            case 8:
                c3839aM10265c0.m10350b(JSONWriter.Feature.WriteClassName);
                return;
            case 9:
                c3839aM10265c0.m10350b(JSONWriter.Feature.WriteNonStringValueAsString);
                return;
            case 10:
                c3839aM10265c0.m10350b(JSONWriter.Feature.WriteEnumUsingToString);
                return;
            case 11:
                c3839aM10265c0.m10350b(JSONWriter.Feature.NotWriteRootClassName);
                return;
            case 12:
                c3839aM10265c0.m10350b(JSONWriter.Feature.IgnoreErrorGetter);
                return;
            case 13:
                c3839aM10265c0.m10342F(AbstractC3746g.DEFFAULT_DATE_FORMAT);
                return;
            case 14:
                c3839aM10265c0.m10350b(JSONWriter.Feature.BeanToArray);
                return;
            case 15:
                c3839aM10265c0.m10350b(JSONWriter.Feature.UseSingleQuotes);
                return;
            default:
                return;
        }
    }

    /* renamed from: b */
    public List<AbstractC3755a> m9868b() {
        return this.f7469a.m9838c();
    }

    /* renamed from: c */
    public List<AbstractC3759c> m9869c() {
        return this.f7469a.m9839d();
    }

    /* renamed from: d */
    public C3780v m9870d() {
        return this.f7471c;
    }

    /* renamed from: e */
    public C3781w m9871e() {
        return this.f7469a.f7457a;
    }

    /* renamed from: f */
    public List<InterfaceC3774p> m9872f() {
        return this.f7469a.m9840e();
    }

    /* renamed from: g */
    public InterfaceC3776r m9873g(Class<?> cls) {
        return this.f7469a.f7457a.m9899f(cls);
    }

    /* renamed from: h */
    public List<InterfaceC3778t> m9874h() {
        return this.f7469a.m9841f();
    }

    /* renamed from: i */
    public List<InterfaceC3762d0> m9875i() {
        return this.f7469a.m9842g();
    }

    /* renamed from: j */
    public SerializeWriter m9876j() {
        return this.f7469a;
    }

    /* renamed from: k */
    public void m9877k(C3780v c3780v) {
        this.f7471c = c3780v;
    }

    /* renamed from: m */
    public final void m9878m(Object obj) {
        this.f7470b.mo10291l1(obj);
    }

    /* renamed from: n */
    public void m9879n(String str) {
        this.f7470b.mo10305p2(str);
    }

    /* renamed from: o */
    public void m9880o(boolean z11) {
        this.f7470b.mo10311r1(z11);
    }

    /* renamed from: p */
    public final void m9881p(Object obj, Class cls) {
        this.f7470b.m10290l0(cls).mo9794y(this.f7470b, 0);
    }

    /* renamed from: q */
    public void m9882q(int i11) {
        this.f7470b.mo10244O1(i11);
    }

    /* renamed from: r */
    public void m9883r(long j11) {
        this.f7470b.mo10246Q1(j11);
    }

    /* renamed from: s */
    public void m9884s() {
        this.f7470b.mo10277g2();
    }

    public String toString() {
        return this.f7470b.toString();
    }

    public C3766h(JSONWriter jSONWriter) {
        this(new SerializeWriter(jSONWriter));
    }

    public C3766h(SerializeWriter serializeWriter) {
        this.f7469a = serializeWriter;
        this.f7470b = serializeWriter.f7458b;
    }

    public C3766h(SerializeWriter serializeWriter, C3781w c3781w) {
        this.f7469a = serializeWriter;
        this.f7470b = serializeWriter.f7458b;
    }
}
