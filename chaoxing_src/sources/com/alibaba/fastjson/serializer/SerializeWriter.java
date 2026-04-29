package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.AbstractC3746g;
import com.alibaba.fastjson2.JSONWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import p002a1.InterfaceC0041p;
import p002a1.InterfaceC0050y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SerializeWriter implements Cloneable {

    /* renamed from: a */
    public C3781w f7457a;

    /* renamed from: b */
    public final JSONWriter f7458b;

    /* renamed from: c */
    public final ListWrapper<InterfaceC3778t> f7459c;

    /* renamed from: d */
    public final ListWrapper<InterfaceC3762d0> f7460d;

    /* renamed from: e */
    public final ListWrapper<InterfaceC3774p> f7461e;

    /* renamed from: f */
    public final ListWrapper<AbstractC3759c> f7462f;

    /* renamed from: g */
    public final ListWrapper<AbstractC3755a> f7463g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ListWrapper<T> extends ArrayList<T> {
        public ListWrapper() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(T t11) {
            JSONWriter.C3839a c3839aM10265c0 = SerializeWriter.this.f7458b.m10265c0();
            if (t11 instanceof InterfaceC3778t) {
                c3839aM10265c0.m10345I((InterfaceC3778t) t11);
            }
            if (t11 instanceof InterfaceC3762d0) {
                c3839aM10265c0.m10347K((InterfaceC3762d0) t11);
            }
            if (t11 instanceof InterfaceC3774p) {
                c3839aM10265c0.m10344H((InterfaceC3774p) t11);
            }
            if (t11 instanceof InterfaceC0050y) {
                c3839aM10265c0.m10346J((InterfaceC0050y) t11);
            }
            if (t11 instanceof AbstractC3759c) {
                c3839aM10265c0.m10339C((AbstractC3759c) t11);
            }
            if (t11 instanceof AbstractC3755a) {
                c3839aM10265c0.m10338B((AbstractC3755a) t11);
            }
            if (t11 instanceof InterfaceC0041p) {
                c3839aM10265c0.m10343G((InterfaceC0041p) t11);
            }
            return super.add(t11);
        }
    }

    public SerializeWriter() {
        this(JSONWriter.m10206K0());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.serializer.SerializeWriter$a */
    public static /* synthetic */ class C3754a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7464a;

        static {
            int[] iArr = new int[SerializerFeature.values().length];
            f7464a = iArr;
            try {
                iArr[SerializerFeature.BeanToArray.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7464a[SerializerFeature.WriteMapNullValue.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7464a[SerializerFeature.WriteEnumUsingToString.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7464a[SerializerFeature.WriteEnumUsingName.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7464a[SerializerFeature.WriteNullListAsEmpty.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7464a[SerializerFeature.WriteNullStringAsEmpty.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7464a[SerializerFeature.WriteNullNumberAsZero.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7464a[SerializerFeature.WriteNullBooleanAsFalse.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7464a[SerializerFeature.WriteClassName.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7464a[SerializerFeature.NotWriteRootClassName.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7464a[SerializerFeature.WriteNonStringKeyAsString.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7464a[SerializerFeature.NotWriteDefaultValue.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7464a[SerializerFeature.BrowserCompatible.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f7464a[SerializerFeature.IgnoreNonFieldGetter.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f7464a[SerializerFeature.WriteNonStringValueAsString.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f7464a[SerializerFeature.IgnoreErrorGetter.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f7464a[SerializerFeature.WriteBigDecimalAsPlain.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public SerializeWriter(SerializerFeature... serializerFeatureArr) {
        this(JSONWriter.m10207L0(AbstractC3746g.createWriteContext(C3781w.f7482d, AbstractC3746g.DEFAULT_PARSER_FEATURE, serializerFeatureArr)));
    }

    /* renamed from: a */
    public SerializeWriter m9836a(char c11) {
        this.f7458b.mo10287j2(c11);
        return this;
    }

    /* renamed from: b */
    public void m9837b() {
        this.f7458b.close();
    }

    /* renamed from: c */
    public List<AbstractC3755a> m9838c() {
        return this.f7463g;
    }

    /* renamed from: d */
    public List<AbstractC3759c> m9839d() {
        return this.f7462f;
    }

    /* renamed from: e */
    public List<InterfaceC3774p> m9840e() {
        return this.f7461e;
    }

    /* renamed from: f */
    public List<InterfaceC3778t> m9841f() {
        return this.f7459c;
    }

    /* renamed from: g */
    public List<InterfaceC3762d0> m9842g() {
        return this.f7460d;
    }

    /* renamed from: j */
    public boolean m9843j(SerializerFeature serializerFeature) {
        JSONWriter.Feature feature;
        switch (C3754a.f7464a[serializerFeature.ordinal()]) {
            case 1:
                feature = JSONWriter.Feature.BeanToArray;
                break;
            case 2:
                feature = JSONWriter.Feature.WriteMapNullValue;
                break;
            case 3:
                feature = JSONWriter.Feature.WriteEnumUsingToString;
                break;
            case 4:
                feature = JSONWriter.Feature.WriteEnumsUsingName;
                break;
            case 5:
                feature = JSONWriter.Feature.WriteNullListAsEmpty;
                break;
            case 6:
                feature = JSONWriter.Feature.WriteNullStringAsEmpty;
                break;
            case 7:
                feature = JSONWriter.Feature.WriteNullNumberAsZero;
                break;
            case 8:
                feature = JSONWriter.Feature.WriteNullBooleanAsFalse;
                break;
            case 9:
                feature = JSONWriter.Feature.WriteClassName;
                break;
            case 10:
                feature = JSONWriter.Feature.NotWriteRootClassName;
                break;
            case 11:
                feature = JSONWriter.Feature.WriteNonStringKeyAsString;
                break;
            case 12:
                feature = JSONWriter.Feature.NotWriteDefaultValue;
                break;
            case 13:
                feature = JSONWriter.Feature.BrowserCompatible;
                break;
            case 14:
                feature = JSONWriter.Feature.IgnoreNonFieldGetter;
                break;
            case 15:
                feature = JSONWriter.Feature.WriteNonStringValueAsString;
                break;
            case 16:
                feature = JSONWriter.Feature.IgnoreErrorGetter;
                break;
            case 17:
                feature = JSONWriter.Feature.WriteBigDecimalAsPlain;
                break;
            default:
                feature = null;
                break;
        }
        if (feature != null) {
            return this.f7458b.m10313s0(feature);
        }
        return false;
    }

    /* renamed from: k */
    public byte[] m9844k(String str) {
        return this.f7458b.mo10225D(Charset.forName(str));
    }

    /* renamed from: l */
    public byte[] m9845l(Charset charset) {
        return this.f7458b.mo10225D(charset);
    }

    /* renamed from: m */
    public void m9846m(char c11) {
        this.f7458b.mo10287j2(c11);
    }

    /* renamed from: n */
    public void m9847n(int i11) {
        this.f7458b.mo10287j2((char) i11);
    }

    /* renamed from: o */
    public void m9848o(String str) {
        this.f7458b.mo10289k2(str);
    }

    /* renamed from: p */
    public void m9849p(String str) {
        this.f7458b.mo10258Z1(str);
    }

    /* renamed from: q */
    public void m9850q(int i11) {
        this.f7458b.mo10244O1(i11);
    }

    /* renamed from: r */
    public void m9851r(long j11) {
        this.f7458b.mo10246Q1(j11);
    }

    /* renamed from: s */
    public void m9852s() {
        this.f7458b.mo10277g2();
    }

    /* renamed from: t */
    public void m9853t(SerializerFeature serializerFeature) {
        this.f7458b.mo10277g2();
    }

    public String toString() {
        return this.f7458b.toString();
    }

    /* renamed from: u */
    public void m9854u(String str) {
        this.f7458b.mo10305p2(str);
    }

    /* renamed from: v */
    public void m9855v(Writer writer) throws IOException {
        this.f7458b.mo10306q(writer);
    }

    public SerializeWriter(C3781w c3781w, SerializerFeature... serializerFeatureArr) {
        this(JSONWriter.m10207L0(AbstractC3746g.createWriteContext(c3781w, AbstractC3746g.DEFAULT_PARSER_FEATURE, serializerFeatureArr)));
        this.f7457a = c3781w;
    }

    public SerializeWriter(JSONWriter jSONWriter) {
        this.f7458b = jSONWriter;
        this.f7459c = new ListWrapper<>();
        this.f7460d = new ListWrapper<>();
        this.f7461e = new ListWrapper<>();
        this.f7462f = new ListWrapper<>();
        this.f7463g = new ListWrapper<>();
    }
}
