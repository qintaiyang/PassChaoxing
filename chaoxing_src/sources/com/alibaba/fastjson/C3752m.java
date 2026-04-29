package com.alibaba.fastjson;

import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson2.JSONWriter;
import java.io.IOException;
import java.io.Writer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3752m {

    /* renamed from: a */
    public final Writer f7452a;

    /* renamed from: b */
    public final JSONWriter f7453b = JSONWriter.m10216U0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.m$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7454a;

        static {
            int[] iArr = new int[SerializerFeature.values().length];
            f7454a = iArr;
            try {
                iArr[SerializerFeature.UseISO8601DateFormat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7454a[SerializerFeature.WriteMapNullValue.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7454a[SerializerFeature.WriteNullListAsEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7454a[SerializerFeature.WriteNullStringAsEmpty.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7454a[SerializerFeature.WriteNullNumberAsZero.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7454a[SerializerFeature.WriteNullBooleanAsFalse.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7454a[SerializerFeature.BrowserCompatible.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7454a[SerializerFeature.WriteClassName.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7454a[SerializerFeature.WriteNonStringValueAsString.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7454a[SerializerFeature.WriteEnumUsingToString.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7454a[SerializerFeature.NotWriteRootClassName.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7454a[SerializerFeature.IgnoreErrorGetter.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7454a[SerializerFeature.WriteDateUseDateFormat.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f7454a[SerializerFeature.BeanToArray.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* renamed from: a */
    public void m9828a() throws IOException {
        this.f7453b.close();
        try {
            this.f7452a.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: b */
    public void m9829b(SerializerFeature serializerFeature, boolean z11) {
        JSONWriter.C3839a c3839aM10265c0 = this.f7453b.m10265c0();
        switch (a.f7454a[serializerFeature.ordinal()]) {
            case 1:
                if (z11) {
                    c3839aM10265c0.m10342F("iso8601");
                    break;
                }
                break;
            case 2:
                c3839aM10265c0.m10349a(JSONWriter.Feature.WriteNulls, z11);
                break;
            case 3:
                c3839aM10265c0.m10349a(JSONWriter.Feature.WriteNullListAsEmpty, z11);
                break;
            case 4:
                c3839aM10265c0.m10349a(JSONWriter.Feature.WriteNullStringAsEmpty, z11);
                break;
            case 5:
                c3839aM10265c0.m10349a(JSONWriter.Feature.WriteNullNumberAsZero, z11);
                break;
            case 6:
                c3839aM10265c0.m10349a(JSONWriter.Feature.WriteNullBooleanAsFalse, z11);
                break;
            case 7:
                c3839aM10265c0.m10349a(JSONWriter.Feature.BrowserCompatible, z11);
                break;
            case 8:
                c3839aM10265c0.m10349a(JSONWriter.Feature.WriteClassName, z11);
                break;
            case 9:
                c3839aM10265c0.m10349a(JSONWriter.Feature.WriteNonStringValueAsString, z11);
                break;
            case 10:
                c3839aM10265c0.m10349a(JSONWriter.Feature.WriteEnumUsingToString, z11);
                break;
            case 11:
                c3839aM10265c0.m10349a(JSONWriter.Feature.NotWriteRootClassName, z11);
                break;
            case 12:
                c3839aM10265c0.m10349a(JSONWriter.Feature.IgnoreErrorGetter, z11);
                break;
            case 13:
                if (z11) {
                    c3839aM10265c0.m10342F(AbstractC3746g.DEFFAULT_DATE_FORMAT);
                    break;
                }
                break;
            case 14:
                if (z11) {
                    c3839aM10265c0.m10350b(JSONWriter.Feature.BeanToArray);
                    break;
                }
                break;
        }
    }

    /* renamed from: c */
    public void m9830c() throws IOException {
        this.f7453b.mo10306q(this.f7452a);
        this.f7452a.flush();
    }

    /* renamed from: d */
    public void m9831d(Object obj) {
        this.f7453b.mo10291l1(obj);
    }

    public C3752m(Writer writer) {
        this.f7452a = writer;
    }
}
