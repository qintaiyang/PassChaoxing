package com.alibaba.fastjson2;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC3955d5;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4239c0;
import com.alibaba.fastjson2.util.C4251i0;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.IdentityHashMap;
import java.util.List;
import p002a1.InterfaceC0040o;
import p1035w1.InterfaceC41010o2;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C3873i {
    /* renamed from: I */
    public static byte[] m10551I(String str, Charset charset) {
        byte b11;
        if (str == null) {
            return new byte[]{InterfaceC3877j.a.f7857t};
        }
        if (charset == StandardCharsets.UTF_16) {
            b11 = InterfaceC3877j.a.f7870z0;
        } else if (charset == StandardCharsets.UTF_16BE) {
            b11 = InterfaceC3877j.a.f7792B0;
        } else if (charset == StandardCharsets.UTF_16LE) {
            b11 = InterfaceC3877j.a.f7790A0;
        } else {
            if (charset == null || !"GB18030".equals(charset.name())) {
                return m10550H(str);
            }
            b11 = InterfaceC3877j.a.f7794C0;
        }
        byte[] bytes = str.getBytes(charset);
        int length = bytes.length;
        int i11 = length + 2;
        if (bytes.length > 47) {
            i11 = bytes.length <= 2047 ? length + 3 : bytes.length <= 262143 ? length + 4 : length + 6;
        }
        byte[] bArr = new byte[i11];
        bArr[0] = b11;
        System.arraycopy(bytes, 0, bArr, m10556N(bArr, 1, bytes.length) + 1, bytes.length);
        return bArr;
    }

    /* renamed from: c */
    public static Object m10560c(byte[] bArr, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM10007P1 = JSONReader.m10007P1(bArr, 0, bArr.length);
        jSONReaderM10007P1.m10153t0().m10178d(featureArr);
        Object objMo9751K = jSONReaderM10007P1.m10028B0(Object.class).mo9751K(jSONReaderM10007P1, null, null, 0L);
        if (jSONReaderM10007P1.f7644b != null) {
            jSONReaderM10007P1.m10041H0(objMo9751K);
        }
        return objMo9751K;
    }

    /* renamed from: e */
    public static <T> List<T> m10562e(byte[] bArr, Type type, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        C4251i0 c4251i0 = new C4251i0(new Type[]{type}, null, List.class);
        JSONReader jSONReaderM10010S1 = JSONReader.m10010S1(bArr, featureArr);
        try {
            jSONReaderM10010S1.f7643a.m10178d(featureArr);
            List<T> list = (List) jSONReaderM10010S1.mo10068U1(c4251i0);
            if (jSONReaderM10010S1.f7644b != null) {
                jSONReaderM10010S1.m10041H0(list);
            }
            jSONReaderM10010S1.close();
            return list;
        } catch (Throwable th2) {
            if (jSONReaderM10010S1 != null) {
                try {
                    jSONReaderM10010S1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: A */
    public static byte[] m10543A(long j11) {
        if (j11 >= -8 && j11 <= 15) {
            return new byte[]{(byte) (j11 - 32)};
        }
        JSONWriter jSONWriterM10210O0 = JSONWriter.m10210O0();
        try {
            jSONWriterM10210O0.mo10246Q1(j11);
            byte[] bArrMo10322v = jSONWriterM10210O0.mo10322v();
            jSONWriterM10210O0.close();
            return bArrMo10322v;
        } catch (Throwable th2) {
            if (jSONWriterM10210O0 != null) {
                try {
                    jSONWriterM10210O0.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: B */
    public static byte[] m10544B(Object obj) {
        C3904p2 c3904p2 = new C3904p2(new JSONWriter.C3839a(C3885l.f7874C), null);
        try {
            if (obj == null) {
                c3904p2.mo10277g2();
            } else {
                Class<?> cls = obj.getClass();
                JSONWriter.C3839a c3839a = c3904p2.f7694a;
                c3839a.f7708a.m166028i(cls, cls, (c3839a.f7718k & JSONWriter.Feature.FieldBased.mask) != 0).mo9791m(c3904p2, obj, null, null, 0L);
            }
            byte[] bArrMo10322v = c3904p2.mo10322v();
            c3904p2.close();
            return bArrMo10322v;
        } finally {
        }
    }

    /* renamed from: C */
    public static byte[] m10545C(Object obj, JSONWriter.C3839a c3839a) {
        if (c3839a == null) {
            c3839a = C3885l.m10606j();
        }
        JSONWriter c3904p2 = new C3904p2(c3839a, null);
        try {
            if (obj == null) {
                c3904p2.mo10277g2();
            } else {
                c3904p2.m10266c1(obj);
                Class<?> cls = obj.getClass();
                c3904p2.m10293m0(cls, cls).mo9791m(c3904p2, obj, null, null, 0L);
            }
            byte[] bArrMo10322v = c3904p2.mo10322v();
            c3904p2.close();
            return bArrMo10322v;
        } finally {
        }
    }

    /* renamed from: D */
    public static byte[] m10546D(Object obj, InterfaceC4233u2 interfaceC4233u2) {
        JSONWriter c3904p2 = new C3904p2(new JSONWriter.C3839a(C3885l.f7874C), interfaceC4233u2);
        try {
            if (obj == null) {
                c3904p2.mo10277g2();
            } else {
                c3904p2.m10266c1(obj);
                Class<?> cls = obj.getClass();
                c3904p2.m10293m0(cls, cls).mo9791m(c3904p2, obj, null, null, 0L);
            }
            byte[] bArrMo10322v = c3904p2.mo10322v();
            c3904p2.close();
            return bArrMo10322v;
        } finally {
        }
    }

    /* renamed from: E */
    public static byte[] m10547E(Object obj, InterfaceC4233u2 interfaceC4233u2, InterfaceC0040o[] interfaceC0040oArr, JSONWriter.Feature... featureArr) {
        C3904p2 c3904p2 = new C3904p2(new JSONWriter.C3839a(C3885l.f7874C, featureArr), interfaceC4233u2);
        try {
            JSONWriter.C3839a c3839a = c3904p2.f7694a;
            c3839a.m10350b(featureArr);
            c3839a.m10351c(interfaceC0040oArr);
            if (obj == null) {
                c3904p2.mo10277g2();
            } else {
                c3904p2.m10266c1(obj);
                Class<?> cls = obj.getClass();
                InterfaceC41010o2 interfaceC41010o2M166028i = c3839a.f7708a.m166028i(cls, cls, (c3839a.f7718k & JSONWriter.Feature.FieldBased.mask) != 0);
                if ((c3839a.f7718k & JSONWriter.Feature.BeanToArray.mask) != 0) {
                    interfaceC41010o2M166028i.mo9795z(c3904p2, obj, null, null, 0L);
                } else {
                    interfaceC41010o2M166028i.mo9791m(c3904p2, obj, null, null, 0L);
                }
            }
            byte[] bArrMo10322v = c3904p2.mo10322v();
            c3904p2.close();
            return bArrMo10322v;
        } finally {
        }
    }

    /* renamed from: F */
    public static byte[] m10548F(Object obj, InterfaceC4233u2 interfaceC4233u2, JSONWriter.Feature... featureArr) {
        C3904p2 c3904p2 = new C3904p2(new JSONWriter.C3839a(C3885l.f7874C, featureArr), interfaceC4233u2);
        try {
            JSONWriter.C3839a c3839a = c3904p2.f7694a;
            c3839a.m10350b(featureArr);
            if (obj == null) {
                c3904p2.mo10277g2();
            } else {
                c3904p2.m10266c1(obj);
                Class<?> cls = obj.getClass();
                InterfaceC41010o2 interfaceC41010o2M166028i = c3839a.f7708a.m166028i(cls, cls, (c3839a.f7718k & JSONWriter.Feature.FieldBased.mask) != 0);
                if ((c3839a.f7718k & JSONWriter.Feature.BeanToArray.mask) != 0) {
                    interfaceC41010o2M166028i.mo9795z(c3904p2, obj, null, null, 0L);
                } else {
                    interfaceC41010o2M166028i.mo9791m(c3904p2, obj, null, null, 0L);
                }
            }
            byte[] bArrMo10322v = c3904p2.mo10322v();
            c3904p2.close();
            return bArrMo10322v;
        } finally {
        }
    }

    /* renamed from: G */
    public static byte[] m10549G(Object obj, JSONWriter.Feature... featureArr) {
        C3904p2 c3904p2 = new C3904p2(new JSONWriter.C3839a(C3885l.f7874C, featureArr), null);
        try {
            JSONWriter.C3839a c3839a = c3904p2.f7694a;
            if (obj == null) {
                c3904p2.mo10277g2();
            } else {
                c3904p2.f7701h = obj;
                if ((c3839a.f7718k & JSONWriter.Feature.ReferenceDetection.mask) != 0) {
                    IdentityHashMap<Object, JSONWriter.C3840b> identityHashMap = new IdentityHashMap<>(8);
                    c3904p2.f7702i = identityHashMap;
                    JSONWriter.C3840b c3840b = JSONWriter.C3840b.f7729g;
                    c3904p2.f7703j = c3840b;
                    identityHashMap.put(obj, c3840b);
                }
                boolean z11 = (c3839a.f7718k & JSONWriter.Feature.FieldBased.mask) != 0;
                Class<?> cls = obj.getClass();
                InterfaceC41010o2 interfaceC41010o2M166028i = c3839a.f7708a.m166028i(cls, cls, z11);
                if ((c3839a.f7718k & JSONWriter.Feature.BeanToArray.mask) != 0) {
                    interfaceC41010o2M166028i.mo9795z(c3904p2, obj, null, null, 0L);
                } else {
                    interfaceC41010o2M166028i.mo9791m(c3904p2, obj, null, null, 0L);
                }
            }
            byte[] bArrMo10322v = c3904p2.mo10322v();
            c3904p2.close();
            return bArrMo10322v;
        } finally {
        }
    }

    /* renamed from: H */
    public static byte[] m10550H(String str) {
        if (str == null) {
            return new byte[]{InterfaceC3877j.a.f7857t};
        }
        C3904p2 c3904p2 = new C3904p2(new JSONWriter.C3839a(C3885l.f7874C), null);
        try {
            c3904p2.mo10305p2(str);
            byte[] bArrMo10322v = c3904p2.mo10322v();
            c3904p2.close();
            return bArrMo10322v;
        } catch (Throwable th2) {
            try {
                c3904p2.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: J */
    public static byte[] m10552J(boolean z11) {
        return new byte[]{z11 ? (byte) -79 : (byte) -80};
    }

    /* renamed from: K */
    public static String m10553K(byte[] bArr) {
        return new C4239c0(bArr, false).toString();
    }

    /* renamed from: L */
    public static String m10554L(byte[] bArr, InterfaceC4233u2 interfaceC4233u2) {
        return new C4239c0(bArr, interfaceC4233u2, false).toString();
    }

    /* renamed from: M */
    public static String m10555M(byte b11) {
        if (b11 == 72) {
            return "INT32 " + Integer.toString(b11);
        }
        if (b11 == Byte.MAX_VALUE) {
            return "SYMBOL " + Integer.toString(b11);
        }
        switch (b11) {
            case -111:
                return "BINARY " + Integer.toString(b11);
            case -110:
                return "TYPED_ANY " + Integer.toString(b11);
            case -109:
                return "REFERENCE " + Integer.toString(b11);
            default:
                switch (b11) {
                    case -91:
                        return "OBJECT_END " + Integer.toString(b11);
                    case -90:
                        return "OBJECT " + Integer.toString(b11);
                    case -89:
                        return "LOCAL_TIME " + Integer.toString(b11);
                    case -88:
                        return "LOCAL_DATETIME " + Integer.toString(b11);
                    case -87:
                        return "LOCAL_DATE " + Integer.toString(b11);
                    case -86:
                        return "TIMESTAMP_WITH_TIMEZONE " + Integer.toString(b11);
                    case -85:
                        return "TIMESTAMP_MILLIS " + Integer.toString(b11);
                    case -84:
                        return "TIMESTAMP_SECONDS " + Integer.toString(b11);
                    case -83:
                        return "TIMESTAMP_MINUTES " + Integer.toString(b11);
                    case -82:
                        return "TIMESTAMP " + Integer.toString(b11);
                    case -81:
                        return "NULL " + Integer.toString(b11);
                    case -80:
                        return "FALSE " + Integer.toString(b11);
                    case -79:
                        return "TRUE " + Integer.toString(b11);
                    case -78:
                    case -77:
                    case -76:
                    case -75:
                        return "DOUBLE " + Integer.toString(b11);
                    case -74:
                    case -73:
                        return "FLOAT " + Integer.toString(b11);
                    case -72:
                    case -71:
                        return "DECIMAL " + Integer.toString(b11);
                    case -70:
                    case -69:
                        return "BIGINT " + Integer.toString(b11);
                    case -68:
                        return "INT16 " + Integer.toString(b11);
                    case -67:
                        return "INT8 " + Integer.toString(b11);
                    case -66:
                    case -65:
                        return "INT64 " + Integer.toString(b11);
                    default:
                        switch (b11) {
                            case 122:
                                return "STR_UTF8 " + Integer.toString(b11);
                            case 123:
                                return "STR_UTF16 " + Integer.toString(b11);
                            case InterfaceC32369r.f125218l0 /* 124 */:
                                return "STR_UTF16LE " + Integer.toString(b11);
                            case 125:
                                return "STR_UTF16BE " + Integer.toString(b11);
                            default:
                                if (b11 >= -108 && b11 <= -92) {
                                    return "ARRAY " + Integer.toString(b11);
                                }
                                if (b11 >= 73 && b11 <= 121) {
                                    return "STR_ASCII " + Integer.toString(b11);
                                }
                                if (b11 >= -16 && b11 <= 47) {
                                    return "INT32 " + Integer.toString(b11);
                                }
                                if (b11 >= 48 && b11 <= 63) {
                                    return "INT32 " + Integer.toString(b11);
                                }
                                if (b11 >= 64 && b11 <= 71) {
                                    return "INT32 " + Integer.toString(b11);
                                }
                                if (b11 >= -40 && b11 <= -17) {
                                    return "INT64 " + Integer.toString(b11);
                                }
                                if (b11 >= -56 && b11 <= -41) {
                                    return "INT64 " + Integer.toString(b11);
                                }
                                if (b11 < -64 || b11 > -57) {
                                    return Integer.toString(b11);
                                }
                                return "INT64 " + Integer.toString(b11);
                        }
                }
        }
    }

    /* renamed from: N */
    public static int m10556N(byte[] bArr, int i11, int i12) {
        if (i12 >= -16 && i12 <= 47) {
            bArr[i11] = (byte) i12;
            return 1;
        }
        if (i12 >= -2048 && i12 <= 2047) {
            bArr[i11] = (byte) ((i12 >> 8) + 56);
            bArr[i11 + 1] = (byte) i12;
            return 2;
        }
        if (i12 >= -262144 && i12 <= 262143) {
            bArr[i11] = (byte) ((i12 >> 16) + 68);
            bArr[i11 + 1] = (byte) (i12 >> 8);
            bArr[i11 + 2] = (byte) i12;
            return 3;
        }
        bArr[i11] = InterfaceC3877j.a.f7838j0;
        bArr[i11 + 1] = (byte) (i12 >>> 24);
        bArr[i11 + 2] = (byte) (i12 >>> 16);
        bArr[i11 + 3] = (byte) (i12 >>> 8);
        bArr[i11 + 4] = (byte) i12;
        return 5;
    }

    /* renamed from: d */
    public static JSONArray m10561d(byte[] bArr) {
        C3875i1 c3875i1 = new C3875i1(new JSONReader.C3837b(C3885l.m10613q()), bArr, 0, bArr.length);
        JSONArray jSONArray = (JSONArray) c3875i1.mo10087a2();
        if (c3875i1.f7644b != null) {
            c3875i1.m10041H0(jSONArray);
        }
        return jSONArray;
    }

    /* renamed from: f */
    public static JSONObject m10563f(byte[] bArr) {
        C3875i1 c3875i1 = new C3875i1(new JSONReader.C3837b(C3885l.m10613q()), bArr, 0, bArr.length);
        JSONObject jSONObject = (JSONObject) c3875i1.mo10084Z2();
        if (c3875i1.f7644b != null) {
            c3875i1.m10041H0(jSONObject);
        }
        return jSONObject;
    }

    /* renamed from: g */
    public static JSONObject m10564g(byte[] bArr, JSONReader.Feature... featureArr) {
        JSONReader.C3837b c3837b = new JSONReader.C3837b(C3885l.m10613q());
        c3837b.m10178d(featureArr);
        C3875i1 c3875i1 = new C3875i1(c3837b, bArr, 0, bArr.length);
        JSONObject jSONObject = (JSONObject) c3875i1.mo10084Z2();
        if (c3875i1.f7644b != null) {
            c3875i1.m10041H0(jSONObject);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.alibaba.fastjson2.JSONReader$Feature] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.alibaba.fastjson2.JSONReader] */
    /* renamed from: v */
    public static <T> T m10579v(byte[] bArr, Type type, InterfaceC4233u2 interfaceC4233u2, InterfaceC0040o[] interfaceC0040oArr, JSONReader.Feature... featureArr) throws Throwable {
        ?? r22;
        Throwable th2;
        C3875i1 c3875i1;
        T t11;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        JSONReader.C3837b c3837b = new JSONReader.C3837b(objectReaderProviderM10613q, interfaceC4233u2);
        c3837b.m10177c(interfaceC0040oArr, featureArr);
        C3875i1 c3875i12 = new C3875i1(c3837b, bArr, 0, bArr.length);
        try {
            int length = featureArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                try {
                    r22 = featureArr[i11];
                    c3837b.f7676m |= r22.mask;
                } catch (Throwable th3) {
                    th2 = th3;
                    c3875i1 = c3875i12;
                    try {
                        c3875i1.close();
                        throw th2;
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                        throw th2;
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            r22 = c3875i12;
        }
        try {
            if (type != Object.class) {
                t11 = (T) objectReaderProviderM10613q.m10676q(type, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9751K(c3875i12, null, null, 0L);
                r22 = c3875i12;
            } else if (c3875i12.mo10037F0() == -110) {
                t11 = (T) c3875i12.mo10122l0(Object.class, 0L, 0L).mo9751K(c3875i12, null, null, c3837b.f7676m);
                r22 = c3875i12;
            } else {
                C3875i1 c3875i13 = c3875i12;
                t11 = (T) c3875i13.mo10083Z1();
                r22 = c3875i13;
            }
            if (r22.f7644b != null) {
                r22.m10041H0(t11);
            }
            r22.close();
            return t11;
        } catch (Throwable th6) {
            th = th6;
            th2 = th;
            c3875i1 = r22;
            c3875i1.close();
            throw th2;
        }
    }

    /* renamed from: y */
    public static InterfaceC4233u2 m10582y(String... strArr) {
        return new C3885l.d(strArr);
    }

    /* renamed from: z */
    public static byte[] m10583z(int i11) {
        if (i11 >= -16 && i11 <= 47) {
            return new byte[]{(byte) i11};
        }
        JSONWriter jSONWriterM10210O0 = JSONWriter.m10210O0();
        try {
            jSONWriterM10210O0.mo10244O1(i11);
            byte[] bArrMo10322v = jSONWriterM10210O0.mo10322v();
            jSONWriterM10210O0.close();
            return bArrMo10322v;
        } catch (Throwable th2) {
            if (jSONWriterM10210O0 != null) {
                try {
                    jSONWriterM10210O0.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: O */
    public static int m10557O(OutputStream outputStream, Object obj, JSONWriter.Feature... featureArr) {
        try {
            JSONWriter jSONWriterM10210O0 = JSONWriter.m10210O0();
            try {
                jSONWriterM10210O0.m10262b(featureArr);
                if (obj == null) {
                    jSONWriterM10210O0.mo10277g2();
                } else {
                    jSONWriterM10210O0.m10266c1(obj);
                    Class<?> cls = obj.getClass();
                    jSONWriterM10210O0.m10293m0(cls, cls).mo9791m(jSONWriterM10210O0, obj, null, null, 0L);
                }
                int iMo10285j = jSONWriterM10210O0.mo10285j(outputStream);
                jSONWriterM10210O0.close();
                return iMo10285j;
            } finally {
            }
        } catch (IOException e11) {
            throw new JSONException("writeJSONString error", e11);
        }
    }

    /* renamed from: a */
    public static byte[] m10558a(byte[] bArr) {
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        return m10544B(jSONReaderM9995E1.m10028B0(Object.class).mo9758e(jSONReaderM9995E1, null, null, 0L));
    }

    /* renamed from: b */
    public static byte[] m10559b(String str) {
        return m10544B(C3853d.m10507r(str));
    }

    /* renamed from: h */
    public static <T> T m10565h(byte[] bArr, int i11, int i12, Class<T> cls) {
        boolean z11;
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        JSONReader.C3837b c3837b = new JSONReader.C3837b(objectReaderProviderM10613q);
        C3875i1 c3875i1 = new C3875i1(c3837b, bArr, i11, i12);
        if ((c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        T t11 = (T) objectReaderProviderM10613q.m10676q(cls, z11).mo9751K(c3875i1, null, null, 0L);
        if (c3875i1.f7644b != null) {
            c3875i1.m10041H0(t11);
        }
        return t11;
    }

    /* renamed from: i */
    public static <T> T m10566i(byte[] bArr, int i11, int i12, Class<T> cls, InterfaceC4233u2 interfaceC4233u2) {
        JSONReader jSONReaderM10008Q1 = JSONReader.m10008Q1(bArr, i11, i12, interfaceC4233u2);
        T t11 = (T) jSONReaderM10008Q1.m10028B0(cls).mo9751K(jSONReaderM10008Q1, null, null, 0L);
        if (jSONReaderM10008Q1.f7644b != null) {
            jSONReaderM10008Q1.m10041H0(t11);
        }
        return t11;
    }

    /* renamed from: j */
    public static <T> T m10567j(byte[] bArr, int i11, int i12, Class<T> cls, InterfaceC4233u2 interfaceC4233u2, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM10008Q1 = JSONReader.m10008Q1(bArr, i11, i12, interfaceC4233u2);
        jSONReaderM10008Q1.m10153t0().m10178d(featureArr);
        T t11 = (T) jSONReaderM10008Q1.m10028B0(cls).mo9751K(jSONReaderM10008Q1, null, null, 0L);
        if (jSONReaderM10008Q1.f7644b != null) {
            jSONReaderM10008Q1.m10041H0(t11);
        }
        return t11;
    }

    /* renamed from: k */
    public static <T> T m10568k(byte[] bArr, int i11, int i12, Class<T> cls, JSONReader.Feature... featureArr) {
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        JSONReader.C3837b c3837b = new JSONReader.C3837b(objectReaderProviderM10613q);
        boolean z11 = false;
        for (JSONReader.Feature feature : featureArr) {
            c3837b.f7676m |= feature.mask;
        }
        C3875i1 c3875i1 = new C3875i1(c3837b, bArr, i11, i12);
        if ((c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0) {
            z11 = true;
        }
        T t11 = (T) objectReaderProviderM10613q.m10676q(cls, z11).mo9751K(c3875i1, null, null, 0L);
        if (c3875i1.f7644b != null) {
            c3875i1.m10041H0(t11);
        }
        return t11;
    }

    /* renamed from: l */
    public static <T> T m10569l(byte[] bArr, int i11, int i12, Type type) {
        boolean z11;
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        JSONReader.C3837b c3837b = new JSONReader.C3837b(objectReaderProviderM10613q);
        C3875i1 c3875i1 = new C3875i1(c3837b, bArr, i11, i12);
        if ((c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        T t11 = (T) objectReaderProviderM10613q.m10676q(type, z11).mo9751K(c3875i1, null, null, 0L);
        if (c3875i1.f7644b != null) {
            c3875i1.m10041H0(t11);
        }
        return t11;
    }

    /* renamed from: m */
    public static <T> T m10570m(byte[] bArr, int i11, int i12, Type type, InterfaceC4233u2 interfaceC4233u2) {
        JSONReader jSONReaderM10008Q1 = JSONReader.m10008Q1(bArr, i11, i12, interfaceC4233u2);
        T t11 = (T) jSONReaderM10008Q1.m10028B0(type).mo9751K(jSONReaderM10008Q1, null, null, 0L);
        if (jSONReaderM10008Q1.f7644b != null) {
            jSONReaderM10008Q1.m10041H0(t11);
        }
        return t11;
    }

    /* renamed from: n */
    public static <T> T m10571n(byte[] bArr, int i11, int i12, Type type, InterfaceC4233u2 interfaceC4233u2, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM10008Q1 = JSONReader.m10008Q1(bArr, i11, i12, interfaceC4233u2);
        jSONReaderM10008Q1.m10153t0().m10178d(featureArr);
        T t11 = (T) jSONReaderM10008Q1.m10028B0(type).mo9751K(jSONReaderM10008Q1, null, null, 0L);
        if (jSONReaderM10008Q1.f7644b != null) {
            jSONReaderM10008Q1.m10041H0(t11);
        }
        return t11;
    }

    /* renamed from: o */
    public static <T> T m10572o(byte[] bArr, int i11, int i12, Type type, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM10007P1 = JSONReader.m10007P1(bArr, i11, i12);
        jSONReaderM10007P1.m10153t0().m10178d(featureArr);
        T t11 = (T) jSONReaderM10007P1.m10028B0(type).mo9751K(jSONReaderM10007P1, null, null, 0L);
        if (jSONReaderM10007P1.f7644b != null) {
            jSONReaderM10007P1.m10041H0(t11);
        }
        return t11;
    }

    /* renamed from: p */
    public static <T> T m10573p(byte[] bArr, AbstractC4285v2 abstractC4285v2, JSONReader.Feature... featureArr) {
        return (T) m10581x(bArr, abstractC4285v2.m11274d(), featureArr);
    }

    /* renamed from: q */
    public static <T> T m10574q(byte[] bArr, Class<T> cls) {
        JSONReader c3875i1;
        T t11;
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        JSONReader.C3837b c3837b = new JSONReader.C3837b(objectReaderProviderM10613q);
        if (C4237b0.f8814h) {
            c3875i1 = new C3879j1(c3837b, bArr, 0, bArr.length);
        } else {
            c3875i1 = new C3875i1(c3837b, bArr, 0, bArr.length);
        }
        JSONReader jSONReader = c3875i1;
        try {
            if (cls == Object.class) {
                t11 = (T) jSONReader.mo10083Z1();
            } else {
                t11 = (T) objectReaderProviderM10613q.m10675p(cls).mo9751K(jSONReader, null, null, 0L);
            }
            if (jSONReader.f7644b != null) {
                jSONReader.m10041H0(t11);
            }
            jSONReader.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: r */
    public static <T> T m10575r(byte[] bArr, Class<T> cls, InterfaceC0040o interfaceC0040o, JSONReader.Feature... featureArr) throws Throwable {
        C3875i1 c3875i1;
        Throwable th2;
        Object objMo10083Z1;
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        JSONReader.C3837b c3837b = new JSONReader.C3837b(objectReaderProviderM10613q);
        c3837b.m10175a(interfaceC0040o, featureArr);
        boolean z11 = false;
        C3875i1 c3875i12 = new C3875i1(c3837b, bArr, 0, bArr.length);
        try {
            for (JSONReader.Feature feature : featureArr) {
                try {
                    c3837b.f7676m |= feature.mask;
                } catch (Throwable th3) {
                    th2 = th3;
                    c3875i1 = c3875i12;
                    try {
                        c3875i1.close();
                        throw th2;
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                        throw th2;
                    }
                }
            }
            if (cls == Object.class) {
                if (c3875i12.mo10037F0() == -110) {
                    c3875i1 = c3875i12;
                    try {
                        c3875i12 = c3875i1;
                        objMo10083Z1 = (T) c3875i1.mo10122l0(Object.class, 0L, 0L).mo9751K(c3875i12, null, null, c3837b.f7676m);
                    } catch (Throwable th5) {
                        th = th5;
                        th2 = th;
                        c3875i1.close();
                        throw th2;
                    }
                } else {
                    objMo10083Z1 = c3875i12.mo10083Z1();
                }
                c3875i1 = c3875i12;
            } else {
                if ((c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0) {
                    z11 = true;
                }
                objMo10083Z1 = (T) objectReaderProviderM10613q.m10676q(cls, z11).mo9751K(c3875i12, null, null, 0L);
                c3875i1 = c3875i12;
            }
            try {
                if (c3875i1.f7644b != null) {
                    c3875i1.m10041H0(objMo10083Z1);
                }
                c3875i1.close();
                return (T) objMo10083Z1;
            } catch (Throwable th6) {
                th = th6;
                th2 = th;
                c3875i1.close();
                throw th2;
            }
        } catch (Throwable th7) {
            th = th7;
            c3875i1 = c3875i12;
        }
    }

    /* renamed from: s */
    public static <T> T m10576s(byte[] bArr, Class<T> cls, JSONReader.Feature... featureArr) throws Throwable {
        JSONReader c3875i1;
        T t11;
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        JSONReader.C3837b c3837b = new JSONReader.C3837b(objectReaderProviderM10613q);
        boolean z11 = false;
        if (C4237b0.f8814h) {
            c3875i1 = new C3879j1(c3837b, bArr, 0, bArr.length);
        } else {
            c3875i1 = new C3875i1(c3837b, bArr, 0, bArr.length);
        }
        JSONReader jSONReader = c3875i1;
        try {
            for (JSONReader.Feature feature : featureArr) {
                c3837b.f7676m = feature.mask | c3837b.f7676m;
            }
            if (cls == Object.class) {
                if (jSONReader.mo10037F0() == -110) {
                    try {
                        InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(Object.class, 0L, 0L);
                        jSONReader = jSONReader;
                        t11 = (T) interfaceC4144u3Mo10122l0.mo9751K(jSONReader, null, null, c3837b.f7676m);
                    } catch (Throwable th2) {
                        th = th2;
                        jSONReader = jSONReader;
                        Throwable th3 = th;
                        try {
                            jSONReader.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } else {
                    t11 = (T) jSONReader.mo10083Z1();
                }
            } else {
                if ((c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0) {
                    z11 = true;
                }
                InterfaceC4144u3 interfaceC4144u3M10676q = objectReaderProviderM10613q.m10676q(cls, z11);
                if ((c3837b.f7676m & JSONReader.Feature.SupportArrayToBean.mask) != 0 && jSONReader.mo10049L0() && (interfaceC4144u3M10676q instanceof AbstractC3955d5)) {
                    t11 = (T) interfaceC4144u3M10676q.mo9756S(jSONReader, null, null, 0L);
                } else {
                    t11 = (T) interfaceC4144u3M10676q.mo9751K(jSONReader, null, null, 0L);
                }
            }
            if (jSONReader.f7644b != null) {
                jSONReader.m10041H0(t11);
            }
            jSONReader.close();
            return t11;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* renamed from: t */
    public static <T> T m10577t(byte[] bArr, Type type) {
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        C3875i1 c3875i1 = new C3875i1(new JSONReader.C3837b(objectReaderProviderM10613q), bArr, 0, bArr.length);
        T t11 = (T) objectReaderProviderM10613q.m10675p(type).mo9751K(c3875i1, null, null, 0L);
        if (c3875i1.f7644b != null) {
            c3875i1.m10041H0(t11);
        }
        return t11;
    }

    /* renamed from: u */
    public static <T> T m10578u(byte[] bArr, Type type, InterfaceC4233u2 interfaceC4233u2) {
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        C3875i1 c3875i1 = new C3875i1(new JSONReader.C3837b(objectReaderProviderM10613q, interfaceC4233u2), bArr, 0, bArr.length);
        T t11 = (T) objectReaderProviderM10613q.m10675p(type).mo9751K(c3875i1, null, null, 0L);
        if (c3875i1.f7644b != null) {
            c3875i1.m10041H0(t11);
        }
        return t11;
    }

    /* renamed from: w */
    public static <T> T m10580w(byte[] bArr, Type type, InterfaceC4233u2 interfaceC4233u2, JSONReader.Feature... featureArr) {
        JSONReader c3875i1;
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        JSONReader.C3837b c3837b = new JSONReader.C3837b(objectReaderProviderM10613q, interfaceC4233u2);
        boolean z11 = false;
        if (C4237b0.f8814h) {
            c3875i1 = new C3879j1(c3837b, bArr, 0, bArr.length);
        } else {
            c3875i1 = new C3875i1(c3837b, bArr, 0, bArr.length);
        }
        JSONReader jSONReader = c3875i1;
        try {
            for (JSONReader.Feature feature : featureArr) {
                c3837b.f7676m = feature.mask | c3837b.f7676m;
            }
            if ((c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0) {
                z11 = true;
            }
            T t11 = (T) objectReaderProviderM10613q.m10676q(type, z11).mo9751K(jSONReader, null, null, 0L);
            if (jSONReader.f7644b != null) {
                jSONReader.m10041H0(t11);
            }
            jSONReader.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: x */
    public static <T> T m10581x(byte[] bArr, Type type, JSONReader.Feature... featureArr) {
        ObjectReaderProvider objectReaderProviderM10613q = C3885l.m10613q();
        JSONReader.C3837b c3837b = new JSONReader.C3837b(objectReaderProviderM10613q);
        boolean z11 = false;
        C3875i1 c3875i1 = new C3875i1(c3837b, bArr, 0, bArr.length);
        for (JSONReader.Feature feature : featureArr) {
            c3837b.f7676m |= feature.mask;
        }
        if ((c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0) {
            z11 = true;
        }
        T t11 = (T) objectReaderProviderM10613q.m10676q(type, z11).mo9751K(c3875i1, null, null, 0L);
        if (c3875i1.f7644b != null) {
            c3875i1.m10041H0(t11);
        }
        return t11;
    }
}
