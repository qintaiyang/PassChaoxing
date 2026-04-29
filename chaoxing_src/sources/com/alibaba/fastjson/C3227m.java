package com.alibaba.fastjson;

import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson2.JSONWriter;
import java.io.IOException;
import java.io.Writer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3227m {

    /* renamed from: a */
    public final Writer f5725a;

    /* renamed from: b */
    public final JSONWriter f5726b = JSONWriter.m6934U0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.m$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5727a;

        static {
            int[] iArr = new int[SerializerFeature.values().length];
            f5727a = iArr;
            try {
                iArr[SerializerFeature.UseISO8601DateFormat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5727a[SerializerFeature.WriteMapNullValue.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5727a[SerializerFeature.WriteNullListAsEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5727a[SerializerFeature.WriteNullStringAsEmpty.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5727a[SerializerFeature.WriteNullNumberAsZero.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5727a[SerializerFeature.WriteNullBooleanAsFalse.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5727a[SerializerFeature.BrowserCompatible.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5727a[SerializerFeature.WriteClassName.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5727a[SerializerFeature.WriteNonStringValueAsString.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5727a[SerializerFeature.WriteEnumUsingToString.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5727a[SerializerFeature.NotWriteRootClassName.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5727a[SerializerFeature.IgnoreErrorGetter.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f5727a[SerializerFeature.WriteDateUseDateFormat.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f5727a[SerializerFeature.BeanToArray.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* renamed from: a */
    public void m6540a() throws IOException {
        this.f5726b.close();
        try {
            this.f5725a.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: b */
    public void m6541b(SerializerFeature serializerFeature, boolean z9) {
        JSONWriter.C3313a c3313aM6983c0 = this.f5726b.m6983c0();
        switch (a.f5727a[serializerFeature.ordinal()]) {
            case 1:
                if (z9) {
                    c3313aM6983c0.m7060F("iso8601");
                    break;
                }
                break;
            case 2:
                c3313aM6983c0.m7067a(JSONWriter.Feature.WriteNulls, z9);
                break;
            case 3:
                c3313aM6983c0.m7067a(JSONWriter.Feature.WriteNullListAsEmpty, z9);
                break;
            case 4:
                c3313aM6983c0.m7067a(JSONWriter.Feature.WriteNullStringAsEmpty, z9);
                break;
            case 5:
                c3313aM6983c0.m7067a(JSONWriter.Feature.WriteNullNumberAsZero, z9);
                break;
            case 6:
                c3313aM6983c0.m7067a(JSONWriter.Feature.WriteNullBooleanAsFalse, z9);
                break;
            case 7:
                c3313aM6983c0.m7067a(JSONWriter.Feature.BrowserCompatible, z9);
                break;
            case 8:
                c3313aM6983c0.m7067a(JSONWriter.Feature.WriteClassName, z9);
                break;
            case 9:
                c3313aM6983c0.m7067a(JSONWriter.Feature.WriteNonStringValueAsString, z9);
                break;
            case 10:
                c3313aM6983c0.m7067a(JSONWriter.Feature.WriteEnumUsingToString, z9);
                break;
            case 11:
                c3313aM6983c0.m7067a(JSONWriter.Feature.NotWriteRootClassName, z9);
                break;
            case 12:
                c3313aM6983c0.m7067a(JSONWriter.Feature.IgnoreErrorGetter, z9);
                break;
            case 13:
                if (z9) {
                    c3313aM6983c0.m7060F(AbstractC3221g.DEFFAULT_DATE_FORMAT);
                    break;
                }
                break;
            case 14:
                if (z9) {
                    c3313aM6983c0.m7068b(JSONWriter.Feature.BeanToArray);
                    break;
                }
                break;
        }
    }

    /* renamed from: c */
    public void m6542c() throws IOException {
        this.f5726b.mo7024q(this.f5725a);
        this.f5725a.flush();
    }

    /* renamed from: d */
    public void m6543d(Object obj) {
        this.f5726b.mo7009l1(obj);
    }

    public C3227m(Writer writer) {
        this.f5725a = writer;
    }
}
