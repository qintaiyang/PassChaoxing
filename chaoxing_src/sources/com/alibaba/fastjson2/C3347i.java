package com.alibaba.fastjson2;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC3429d5;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3713c0;
import com.alibaba.fastjson2.util.C3725i0;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.IdentityHashMap;
import java.util.List;
import p179d1.InterfaceC5687r;
import p379w1.InterfaceC7577o2;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C3347i {
    /* renamed from: I */
    public static byte[] m7269I(String str, Charset charset) {
        byte b2;
        if (str == null) {
            return new byte[]{InterfaceC3351j.a.f6130t};
        }
        if (charset == StandardCharsets.UTF_16) {
            b2 = InterfaceC3351j.a.f6143z0;
        } else if (charset == StandardCharsets.UTF_16BE) {
            b2 = InterfaceC3351j.a.f6065B0;
        } else if (charset == StandardCharsets.UTF_16LE) {
            b2 = InterfaceC3351j.a.f6063A0;
        } else {
            if (charset == null || !"GB18030".equals(charset.name())) {
                return m7268H(str);
            }
            b2 = InterfaceC3351j.a.f6067C0;
        }
        byte[] bytes = str.getBytes(charset);
        int length = bytes.length;
        int i9 = length + 2;
        if (bytes.length > 47) {
            i9 = bytes.length <= 2047 ? length + 3 : bytes.length <= 262143 ? length + 4 : length + 6;
        }
        byte[] bArr = new byte[i9];
        bArr[0] = b2;
        System.arraycopy(bytes, 0, bArr, m7274N(bArr, 1, bytes.length) + 1, bytes.length);
        return bArr;
    }

    /* renamed from: c */
    public static Object m7278c(byte[] bArr, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM6725P1 = JSONReader.m6725P1(bArr, 0, bArr.length);
        jSONReaderM6725P1.m6871t0().m6896d(featureArr);
        Object objMo6463K = jSONReaderM6725P1.m6746B0(Object.class).mo6463K(jSONReaderM6725P1, null, null, 0L);
        if (jSONReaderM6725P1.f5917b != null) {
            jSONReaderM6725P1.m6759H0(objMo6463K);
        }
        return objMo6463K;
    }

    /* renamed from: e */
    public static <T> List<T> m7280e(byte[] bArr, Type type, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        C3725i0 c3725i0 = new C3725i0(new Type[]{type}, null, List.class);
        JSONReader jSONReaderM6728S1 = JSONReader.m6728S1(bArr, featureArr);
        try {
            jSONReaderM6728S1.f5916a.m6896d(featureArr);
            List<T> list = (List) jSONReaderM6728S1.mo6786U1(c3725i0);
            if (jSONReaderM6728S1.f5917b != null) {
                jSONReaderM6728S1.m6759H0(list);
            }
            jSONReaderM6728S1.close();
            return list;
        } catch (Throwable th) {
            if (jSONReaderM6728S1 != null) {
                try {
                    jSONReaderM6728S1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: A */
    public static byte[] m7261A(long j9) {
        if (j9 >= -8 && j9 <= 15) {
            return new byte[]{(byte) (j9 - 32)};
        }
        JSONWriter jSONWriterM6928O0 = JSONWriter.m6928O0();
        try {
            jSONWriterM6928O0.mo6964Q1(j9);
            byte[] bArrMo7040v = jSONWriterM6928O0.mo7040v();
            jSONWriterM6928O0.close();
            return bArrMo7040v;
        } catch (Throwable th) {
            if (jSONWriterM6928O0 != null) {
                try {
                    jSONWriterM6928O0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: B */
    public static byte[] m7262B(Object obj) {
        C3378p2 c3378p2 = new C3378p2(new JSONWriter.C3313a(C3359l.f6147C), null);
        try {
            if (obj == null) {
                c3378p2.mo6995g2();
            } else {
                Class<?> cls = obj.getClass();
                JSONWriter.C3313a c3313a = c3378p2.f5967a;
                c3313a.f5981a.m24972i(cls, cls, (c3313a.f5991k & JSONWriter.Feature.FieldBased.mask) != 0).mo6503m(c3378p2, obj, null, null, 0L);
            }
            byte[] bArrMo7040v = c3378p2.mo7040v();
            c3378p2.close();
            return bArrMo7040v;
        } finally {
        }
    }

    /* renamed from: C */
    public static byte[] m7263C(Object obj, JSONWriter.C3313a c3313a) {
        if (c3313a == null) {
            c3313a = C3359l.m7324j();
        }
        JSONWriter c3378p2 = new C3378p2(c3313a, null);
        try {
            if (obj == null) {
                c3378p2.mo6995g2();
            } else {
                c3378p2.m6984c1(obj);
                Class<?> cls = obj.getClass();
                c3378p2.m7011m0(cls, cls).mo6503m(c3378p2, obj, null, null, 0L);
            }
            byte[] bArrMo7040v = c3378p2.mo7040v();
            c3378p2.close();
            return bArrMo7040v;
        } finally {
        }
    }

    /* renamed from: D */
    public static byte[] m7264D(Object obj, InterfaceC3707u2 interfaceC3707u2) {
        JSONWriter c3378p2 = new C3378p2(new JSONWriter.C3313a(C3359l.f6147C), interfaceC3707u2);
        try {
            if (obj == null) {
                c3378p2.mo6995g2();
            } else {
                c3378p2.m6984c1(obj);
                Class<?> cls = obj.getClass();
                c3378p2.m7011m0(cls, cls).mo6503m(c3378p2, obj, null, null, 0L);
            }
            byte[] bArrMo7040v = c3378p2.mo7040v();
            c3378p2.close();
            return bArrMo7040v;
        } finally {
        }
    }

    /* renamed from: E */
    public static byte[] m7265E(Object obj, InterfaceC3707u2 interfaceC3707u2, a1.o[] oVarArr, JSONWriter.Feature... featureArr) {
        C3378p2 c3378p2 = new C3378p2(new JSONWriter.C3313a(C3359l.f6147C, featureArr), interfaceC3707u2);
        try {
            JSONWriter.C3313a c3313a = c3378p2.f5967a;
            c3313a.m7068b(featureArr);
            c3313a.m7069c(oVarArr);
            if (obj == null) {
                c3378p2.mo6995g2();
            } else {
                c3378p2.m6984c1(obj);
                Class<?> cls = obj.getClass();
                InterfaceC7577o2 interfaceC7577o2M24972i = c3313a.f5981a.m24972i(cls, cls, (c3313a.f5991k & JSONWriter.Feature.FieldBased.mask) != 0);
                if ((c3313a.f5991k & JSONWriter.Feature.BeanToArray.mask) != 0) {
                    interfaceC7577o2M24972i.mo6507z(c3378p2, obj, null, null, 0L);
                } else {
                    interfaceC7577o2M24972i.mo6503m(c3378p2, obj, null, null, 0L);
                }
            }
            byte[] bArrMo7040v = c3378p2.mo7040v();
            c3378p2.close();
            return bArrMo7040v;
        } finally {
        }
    }

    /* renamed from: F */
    public static byte[] m7266F(Object obj, InterfaceC3707u2 interfaceC3707u2, JSONWriter.Feature... featureArr) {
        C3378p2 c3378p2 = new C3378p2(new JSONWriter.C3313a(C3359l.f6147C, featureArr), interfaceC3707u2);
        try {
            JSONWriter.C3313a c3313a = c3378p2.f5967a;
            c3313a.m7068b(featureArr);
            if (obj == null) {
                c3378p2.mo6995g2();
            } else {
                c3378p2.m6984c1(obj);
                Class<?> cls = obj.getClass();
                InterfaceC7577o2 interfaceC7577o2M24972i = c3313a.f5981a.m24972i(cls, cls, (c3313a.f5991k & JSONWriter.Feature.FieldBased.mask) != 0);
                if ((c3313a.f5991k & JSONWriter.Feature.BeanToArray.mask) != 0) {
                    interfaceC7577o2M24972i.mo6507z(c3378p2, obj, null, null, 0L);
                } else {
                    interfaceC7577o2M24972i.mo6503m(c3378p2, obj, null, null, 0L);
                }
            }
            byte[] bArrMo7040v = c3378p2.mo7040v();
            c3378p2.close();
            return bArrMo7040v;
        } finally {
        }
    }

    /* renamed from: G */
    public static byte[] m7267G(Object obj, JSONWriter.Feature... featureArr) {
        C3378p2 c3378p2 = new C3378p2(new JSONWriter.C3313a(C3359l.f6147C, featureArr), null);
        try {
            JSONWriter.C3313a c3313a = c3378p2.f5967a;
            if (obj == null) {
                c3378p2.mo6995g2();
            } else {
                c3378p2.f5974h = obj;
                if ((c3313a.f5991k & JSONWriter.Feature.ReferenceDetection.mask) != 0) {
                    IdentityHashMap<Object, JSONWriter.C3314b> identityHashMap = new IdentityHashMap<>(8);
                    c3378p2.f5975i = identityHashMap;
                    JSONWriter.C3314b c3314b = JSONWriter.C3314b.f6002g;
                    c3378p2.f5976j = c3314b;
                    identityHashMap.put(obj, c3314b);
                }
                boolean z9 = (c3313a.f5991k & JSONWriter.Feature.FieldBased.mask) != 0;
                Class<?> cls = obj.getClass();
                InterfaceC7577o2 interfaceC7577o2M24972i = c3313a.f5981a.m24972i(cls, cls, z9);
                if ((c3313a.f5991k & JSONWriter.Feature.BeanToArray.mask) != 0) {
                    interfaceC7577o2M24972i.mo6507z(c3378p2, obj, null, null, 0L);
                } else {
                    interfaceC7577o2M24972i.mo6503m(c3378p2, obj, null, null, 0L);
                }
            }
            byte[] bArrMo7040v = c3378p2.mo7040v();
            c3378p2.close();
            return bArrMo7040v;
        } finally {
        }
    }

    /* renamed from: H */
    public static byte[] m7268H(String str) {
        if (str == null) {
            return new byte[]{InterfaceC3351j.a.f6130t};
        }
        C3378p2 c3378p2 = new C3378p2(new JSONWriter.C3313a(C3359l.f6147C), null);
        try {
            c3378p2.mo7023p2(str);
            byte[] bArrMo7040v = c3378p2.mo7040v();
            c3378p2.close();
            return bArrMo7040v;
        } catch (Throwable th) {
            try {
                c3378p2.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: J */
    public static byte[] m7270J(boolean z9) {
        return new byte[]{z9 ? InterfaceC3351j.a.f6134v : InterfaceC3351j.a.f6132u};
    }

    /* renamed from: K */
    public static String m7271K(byte[] bArr) {
        return new C3713c0(bArr, false).toString();
    }

    /* renamed from: L */
    public static String m7272L(byte[] bArr, InterfaceC3707u2 interfaceC3707u2) {
        return new C3713c0(bArr, interfaceC3707u2, false).toString();
    }

    /* renamed from: M */
    public static String m7273M(byte b2) {
        if (b2 == 72) {
            return "INT32 " + Integer.toString(b2);
        }
        if (b2 == Byte.MAX_VALUE) {
            return "SYMBOL " + Integer.toString(b2);
        }
        switch (b2) {
            case -111:
                return "BINARY " + Integer.toString(b2);
            case IMediaPlayer.MEDIA_ERROR_TIMED_OUT /* -110 */:
                return "TYPED_ANY " + Integer.toString(b2);
            case -109:
                return "REFERENCE " + Integer.toString(b2);
            default:
                switch (b2) {
                    case -91:
                        return "OBJECT_END " + Integer.toString(b2);
                    case -90:
                        return "OBJECT " + Integer.toString(b2);
                    case -89:
                        return "LOCAL_TIME " + Integer.toString(b2);
                    case -88:
                        return "LOCAL_DATETIME " + Integer.toString(b2);
                    case -87:
                        return "LOCAL_DATE " + Integer.toString(b2);
                    case -86:
                        return "TIMESTAMP_WITH_TIMEZONE " + Integer.toString(b2);
                    case -85:
                        return "TIMESTAMP_MILLIS " + Integer.toString(b2);
                    case -84:
                        return "TIMESTAMP_SECONDS " + Integer.toString(b2);
                    case -83:
                        return "TIMESTAMP_MINUTES " + Integer.toString(b2);
                    case -82:
                        return "TIMESTAMP " + Integer.toString(b2);
                    case -81:
                        return "NULL " + Integer.toString(b2);
                    case -80:
                        return "FALSE " + Integer.toString(b2);
                    case -79:
                        return "TRUE " + Integer.toString(b2);
                    case -78:
                    case -77:
                    case -76:
                    case -75:
                        return "DOUBLE " + Integer.toString(b2);
                    case -74:
                    case -73:
                        return "FLOAT " + Integer.toString(b2);
                    case -72:
                    case -71:
                        return "DECIMAL " + Integer.toString(b2);
                    case -70:
                    case -69:
                        return "BIGINT " + Integer.toString(b2);
                    case -68:
                        return "INT16 " + Integer.toString(b2);
                    case -67:
                        return "INT8 " + Integer.toString(b2);
                    case -66:
                    case -65:
                        return "INT64 " + Integer.toString(b2);
                    default:
                        switch (b2) {
                            case 122:
                                return "STR_UTF8 " + Integer.toString(b2);
                            case InterfaceC5687r.f17558k0 /* 123 */:
                                return "STR_UTF16 " + Integer.toString(b2);
                            case InterfaceC5687r.f17561l0 /* 124 */:
                                return "STR_UTF16LE " + Integer.toString(b2);
                            case 125:
                                return "STR_UTF16BE " + Integer.toString(b2);
                            default:
                                if (b2 >= -108 && b2 <= -92) {
                                    return "ARRAY " + Integer.toString(b2);
                                }
                                if (b2 >= 73 && b2 <= 121) {
                                    return "STR_ASCII " + Integer.toString(b2);
                                }
                                if (b2 >= -16 && b2 <= 47) {
                                    return "INT32 " + Integer.toString(b2);
                                }
                                if (b2 >= 48 && b2 <= 63) {
                                    return "INT32 " + Integer.toString(b2);
                                }
                                if (b2 >= 64 && b2 <= 71) {
                                    return "INT32 " + Integer.toString(b2);
                                }
                                if (b2 >= -40 && b2 <= -17) {
                                    return "INT64 " + Integer.toString(b2);
                                }
                                if (b2 >= -56 && b2 <= -41) {
                                    return "INT64 " + Integer.toString(b2);
                                }
                                if (b2 < -64 || b2 > -57) {
                                    return Integer.toString(b2);
                                }
                                return "INT64 " + Integer.toString(b2);
                        }
                }
        }
    }

    /* renamed from: N */
    public static int m7274N(byte[] bArr, int i9, int i10) {
        if (i10 >= -16 && i10 <= 47) {
            bArr[i9] = (byte) i10;
            return 1;
        }
        if (i10 >= -2048 && i10 <= 2047) {
            bArr[i9] = (byte) ((i10 >> 8) + 56);
            bArr[i9 + 1] = (byte) i10;
            return 2;
        }
        if (i10 >= -262144 && i10 <= 262143) {
            bArr[i9] = (byte) ((i10 >> 16) + 68);
            bArr[i9 + 1] = (byte) (i10 >> 8);
            bArr[i9 + 2] = (byte) i10;
            return 3;
        }
        bArr[i9] = InterfaceC3351j.a.f6111j0;
        bArr[i9 + 1] = (byte) (i10 >>> 24);
        bArr[i9 + 2] = (byte) (i10 >>> 16);
        bArr[i9 + 3] = (byte) (i10 >>> 8);
        bArr[i9 + 4] = (byte) i10;
        return 5;
    }

    /* renamed from: d */
    public static JSONArray m7279d(byte[] bArr) {
        C3349i1 c3349i1 = new C3349i1(new JSONReader.C3311b(C3359l.m7331q()), bArr, 0, bArr.length);
        JSONArray jSONArray = (JSONArray) c3349i1.mo6805a2();
        if (c3349i1.f5917b != null) {
            c3349i1.m6759H0(jSONArray);
        }
        return jSONArray;
    }

    /* renamed from: f */
    public static JSONObject m7281f(byte[] bArr) {
        C3349i1 c3349i1 = new C3349i1(new JSONReader.C3311b(C3359l.m7331q()), bArr, 0, bArr.length);
        JSONObject jSONObject = (JSONObject) c3349i1.mo6802Z2();
        if (c3349i1.f5917b != null) {
            c3349i1.m6759H0(jSONObject);
        }
        return jSONObject;
    }

    /* renamed from: g */
    public static JSONObject m7282g(byte[] bArr, JSONReader.Feature... featureArr) {
        JSONReader.C3311b c3311b = new JSONReader.C3311b(C3359l.m7331q());
        c3311b.m6896d(featureArr);
        C3349i1 c3349i1 = new C3349i1(c3311b, bArr, 0, bArr.length);
        JSONObject jSONObject = (JSONObject) c3349i1.mo6802Z2();
        if (c3349i1.f5917b != null) {
            c3349i1.m6759H0(jSONObject);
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
    public static <T> T m7297v(byte[] bArr, Type type, InterfaceC3707u2 interfaceC3707u2, a1.o[] oVarArr, JSONReader.Feature... featureArr) throws Throwable {
        ?? r22;
        Throwable th;
        C3349i1 c3349i1;
        T t9;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        JSONReader.C3311b c3311b = new JSONReader.C3311b(objectReaderProviderM7331q, interfaceC3707u2);
        c3311b.m6895c(oVarArr, featureArr);
        C3349i1 c3349i12 = new C3349i1(c3311b, bArr, 0, bArr.length);
        try {
            int length = featureArr.length;
            for (int i9 = 0; i9 < length; i9++) {
                try {
                    r22 = featureArr[i9];
                    c3311b.f5949m |= r22.mask;
                } catch (Throwable th2) {
                    th = th2;
                    c3349i1 = c3349i12;
                    try {
                        c3349i1.close();
                        throw th;
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                        throw th;
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            r22 = c3349i12;
        }
        try {
            if (type != Object.class) {
                t9 = (T) objectReaderProviderM7331q.m7394q(type, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6463K(c3349i12, null, null, 0L);
                r22 = c3349i12;
            } else if (c3349i12.mo6755F0() == -110) {
                t9 = (T) c3349i12.mo6840l0(Object.class, 0L, 0L).mo6463K(c3349i12, null, null, c3311b.f5949m);
                r22 = c3349i12;
            } else {
                C3349i1 c3349i13 = c3349i12;
                t9 = (T) c3349i13.mo6801Z1();
                r22 = c3349i13;
            }
            if (r22.f5917b != null) {
                r22.m6759H0(t9);
            }
            r22.close();
            return t9;
        } catch (Throwable th5) {
            th = th5;
            th = th;
            c3349i1 = r22;
            c3349i1.close();
            throw th;
        }
    }

    /* renamed from: y */
    public static InterfaceC3707u2 m7300y(String... strArr) {
        return new C3359l.d(strArr);
    }

    /* renamed from: z */
    public static byte[] m7301z(int i9) {
        if (i9 >= -16 && i9 <= 47) {
            return new byte[]{(byte) i9};
        }
        JSONWriter jSONWriterM6928O0 = JSONWriter.m6928O0();
        try {
            jSONWriterM6928O0.mo6962O1(i9);
            byte[] bArrMo7040v = jSONWriterM6928O0.mo7040v();
            jSONWriterM6928O0.close();
            return bArrMo7040v;
        } catch (Throwable th) {
            if (jSONWriterM6928O0 != null) {
                try {
                    jSONWriterM6928O0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: O */
    public static int m7275O(OutputStream outputStream, Object obj, JSONWriter.Feature... featureArr) {
        try {
            JSONWriter jSONWriterM6928O0 = JSONWriter.m6928O0();
            try {
                jSONWriterM6928O0.m6980b(featureArr);
                if (obj == null) {
                    jSONWriterM6928O0.mo6995g2();
                } else {
                    jSONWriterM6928O0.m6984c1(obj);
                    Class<?> cls = obj.getClass();
                    jSONWriterM6928O0.m7011m0(cls, cls).mo6503m(jSONWriterM6928O0, obj, null, null, 0L);
                }
                int iMo7003j = jSONWriterM6928O0.mo7003j(outputStream);
                jSONWriterM6928O0.close();
                return iMo7003j;
            } finally {
            }
        } catch (IOException e10) {
            throw new JSONException("writeJSONString error", e10);
        }
    }

    /* renamed from: a */
    public static byte[] m7276a(byte[] bArr) {
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        return m7262B(jSONReaderM6713E1.m6746B0(Object.class).mo6470e(jSONReaderM6713E1, null, null, 0L));
    }

    /* renamed from: b */
    public static byte[] m7277b(String str) {
        return m7262B(C3327d.m7225r(str));
    }

    /* renamed from: h */
    public static <T> T m7283h(byte[] bArr, int i9, int i10, Class<T> cls) {
        boolean z9;
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        JSONReader.C3311b c3311b = new JSONReader.C3311b(objectReaderProviderM7331q);
        C3349i1 c3349i1 = new C3349i1(c3311b, bArr, i9, i10);
        if ((c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        T t9 = (T) objectReaderProviderM7331q.m7394q(cls, z9).mo6463K(c3349i1, null, null, 0L);
        if (c3349i1.f5917b != null) {
            c3349i1.m6759H0(t9);
        }
        return t9;
    }

    /* renamed from: i */
    public static <T> T m7284i(byte[] bArr, int i9, int i10, Class<T> cls, InterfaceC3707u2 interfaceC3707u2) {
        JSONReader jSONReaderM6726Q1 = JSONReader.m6726Q1(bArr, i9, i10, interfaceC3707u2);
        T t9 = (T) jSONReaderM6726Q1.m6746B0(cls).mo6463K(jSONReaderM6726Q1, null, null, 0L);
        if (jSONReaderM6726Q1.f5917b != null) {
            jSONReaderM6726Q1.m6759H0(t9);
        }
        return t9;
    }

    /* renamed from: j */
    public static <T> T m7285j(byte[] bArr, int i9, int i10, Class<T> cls, InterfaceC3707u2 interfaceC3707u2, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM6726Q1 = JSONReader.m6726Q1(bArr, i9, i10, interfaceC3707u2);
        jSONReaderM6726Q1.m6871t0().m6896d(featureArr);
        T t9 = (T) jSONReaderM6726Q1.m6746B0(cls).mo6463K(jSONReaderM6726Q1, null, null, 0L);
        if (jSONReaderM6726Q1.f5917b != null) {
            jSONReaderM6726Q1.m6759H0(t9);
        }
        return t9;
    }

    /* renamed from: k */
    public static <T> T m7286k(byte[] bArr, int i9, int i10, Class<T> cls, JSONReader.Feature... featureArr) {
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        JSONReader.C3311b c3311b = new JSONReader.C3311b(objectReaderProviderM7331q);
        boolean z9 = false;
        for (JSONReader.Feature feature : featureArr) {
            c3311b.f5949m |= feature.mask;
        }
        C3349i1 c3349i1 = new C3349i1(c3311b, bArr, i9, i10);
        if ((c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0) {
            z9 = true;
        }
        T t9 = (T) objectReaderProviderM7331q.m7394q(cls, z9).mo6463K(c3349i1, null, null, 0L);
        if (c3349i1.f5917b != null) {
            c3349i1.m6759H0(t9);
        }
        return t9;
    }

    /* renamed from: l */
    public static <T> T m7287l(byte[] bArr, int i9, int i10, Type type) {
        boolean z9;
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        JSONReader.C3311b c3311b = new JSONReader.C3311b(objectReaderProviderM7331q);
        C3349i1 c3349i1 = new C3349i1(c3311b, bArr, i9, i10);
        if ((c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        T t9 = (T) objectReaderProviderM7331q.m7394q(type, z9).mo6463K(c3349i1, null, null, 0L);
        if (c3349i1.f5917b != null) {
            c3349i1.m6759H0(t9);
        }
        return t9;
    }

    /* renamed from: m */
    public static <T> T m7288m(byte[] bArr, int i9, int i10, Type type, InterfaceC3707u2 interfaceC3707u2) {
        JSONReader jSONReaderM6726Q1 = JSONReader.m6726Q1(bArr, i9, i10, interfaceC3707u2);
        T t9 = (T) jSONReaderM6726Q1.m6746B0(type).mo6463K(jSONReaderM6726Q1, null, null, 0L);
        if (jSONReaderM6726Q1.f5917b != null) {
            jSONReaderM6726Q1.m6759H0(t9);
        }
        return t9;
    }

    /* renamed from: n */
    public static <T> T m7289n(byte[] bArr, int i9, int i10, Type type, InterfaceC3707u2 interfaceC3707u2, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM6726Q1 = JSONReader.m6726Q1(bArr, i9, i10, interfaceC3707u2);
        jSONReaderM6726Q1.m6871t0().m6896d(featureArr);
        T t9 = (T) jSONReaderM6726Q1.m6746B0(type).mo6463K(jSONReaderM6726Q1, null, null, 0L);
        if (jSONReaderM6726Q1.f5917b != null) {
            jSONReaderM6726Q1.m6759H0(t9);
        }
        return t9;
    }

    /* renamed from: o */
    public static <T> T m7290o(byte[] bArr, int i9, int i10, Type type, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM6725P1 = JSONReader.m6725P1(bArr, i9, i10);
        jSONReaderM6725P1.m6871t0().m6896d(featureArr);
        T t9 = (T) jSONReaderM6725P1.m6746B0(type).mo6463K(jSONReaderM6725P1, null, null, 0L);
        if (jSONReaderM6725P1.f5917b != null) {
            jSONReaderM6725P1.m6759H0(t9);
        }
        return t9;
    }

    /* renamed from: p */
    public static <T> T m7291p(byte[] bArr, AbstractC3759v2 abstractC3759v2, JSONReader.Feature... featureArr) {
        return (T) m7299x(bArr, abstractC3759v2.m7992d(), featureArr);
    }

    /* renamed from: q */
    public static <T> T m7292q(byte[] bArr, Class<T> cls) {
        JSONReader c3349i1;
        T t9;
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        JSONReader.C3311b c3311b = new JSONReader.C3311b(objectReaderProviderM7331q);
        if (C3711b0.f7087h) {
            c3349i1 = new C3353j1(c3311b, bArr, 0, bArr.length);
        } else {
            c3349i1 = new C3349i1(c3311b, bArr, 0, bArr.length);
        }
        JSONReader jSONReader = c3349i1;
        try {
            if (cls == Object.class) {
                t9 = (T) jSONReader.mo6801Z1();
            } else {
                t9 = (T) objectReaderProviderM7331q.m7393p(cls).mo6463K(jSONReader, null, null, 0L);
            }
            if (jSONReader.f5917b != null) {
                jSONReader.m6759H0(t9);
            }
            jSONReader.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: r */
    public static <T> T m7293r(byte[] bArr, Class<T> cls, a1.o oVar, JSONReader.Feature... featureArr) throws Throwable {
        C3349i1 c3349i1;
        Throwable th;
        Object objMo6801Z1;
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        JSONReader.C3311b c3311b = new JSONReader.C3311b(objectReaderProviderM7331q);
        c3311b.m6893a(oVar, featureArr);
        boolean z9 = false;
        C3349i1 c3349i12 = new C3349i1(c3311b, bArr, 0, bArr.length);
        try {
            for (JSONReader.Feature feature : featureArr) {
                try {
                    c3311b.f5949m |= feature.mask;
                } catch (Throwable th2) {
                    th = th2;
                    c3349i1 = c3349i12;
                    try {
                        c3349i1.close();
                        throw th;
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                        throw th;
                    }
                }
            }
            if (cls == Object.class) {
                if (c3349i12.mo6755F0() == -110) {
                    c3349i1 = c3349i12;
                    try {
                        c3349i12 = c3349i1;
                        objMo6801Z1 = (T) c3349i1.mo6840l0(Object.class, 0L, 0L).mo6463K(c3349i12, null, null, c3311b.f5949m);
                    } catch (Throwable th4) {
                        th = th4;
                        th = th;
                        c3349i1.close();
                        throw th;
                    }
                } else {
                    objMo6801Z1 = c3349i12.mo6801Z1();
                }
                c3349i1 = c3349i12;
            } else {
                if ((c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0) {
                    z9 = true;
                }
                objMo6801Z1 = (T) objectReaderProviderM7331q.m7394q(cls, z9).mo6463K(c3349i12, null, null, 0L);
                c3349i1 = c3349i12;
            }
            try {
                if (c3349i1.f5917b != null) {
                    c3349i1.m6759H0(objMo6801Z1);
                }
                c3349i1.close();
                return (T) objMo6801Z1;
            } catch (Throwable th5) {
                th = th5;
                th = th;
                c3349i1.close();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            c3349i1 = c3349i12;
        }
    }

    /* renamed from: s */
    public static <T> T m7294s(byte[] bArr, Class<T> cls, JSONReader.Feature... featureArr) throws Throwable {
        JSONReader c3349i1;
        T t9;
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        JSONReader.C3311b c3311b = new JSONReader.C3311b(objectReaderProviderM7331q);
        boolean z9 = false;
        if (C3711b0.f7087h) {
            c3349i1 = new C3353j1(c3311b, bArr, 0, bArr.length);
        } else {
            c3349i1 = new C3349i1(c3311b, bArr, 0, bArr.length);
        }
        JSONReader jSONReader = c3349i1;
        try {
            for (JSONReader.Feature feature : featureArr) {
                c3311b.f5949m = feature.mask | c3311b.f5949m;
            }
            if (cls == Object.class) {
                if (jSONReader.mo6755F0() == -110) {
                    try {
                        InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(Object.class, 0L, 0L);
                        jSONReader = jSONReader;
                        t9 = (T) interfaceC3618u3Mo6840l0.mo6463K(jSONReader, null, null, c3311b.f5949m);
                    } catch (Throwable th) {
                        th = th;
                        jSONReader = jSONReader;
                        Throwable th2 = th;
                        try {
                            jSONReader.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } else {
                    t9 = (T) jSONReader.mo6801Z1();
                }
            } else {
                if ((c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0) {
                    z9 = true;
                }
                InterfaceC3618u3 interfaceC3618u3M7394q = objectReaderProviderM7331q.m7394q(cls, z9);
                if ((c3311b.f5949m & JSONReader.Feature.SupportArrayToBean.mask) != 0 && jSONReader.mo6767L0() && (interfaceC3618u3M7394q instanceof AbstractC3429d5)) {
                    t9 = (T) interfaceC3618u3M7394q.mo6468S(jSONReader, null, null, 0L);
                } else {
                    t9 = (T) interfaceC3618u3M7394q.mo6463K(jSONReader, null, null, 0L);
                }
            }
            if (jSONReader.f5917b != null) {
                jSONReader.m6759H0(t9);
            }
            jSONReader.close();
            return t9;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: t */
    public static <T> T m7295t(byte[] bArr, Type type) {
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        C3349i1 c3349i1 = new C3349i1(new JSONReader.C3311b(objectReaderProviderM7331q), bArr, 0, bArr.length);
        T t9 = (T) objectReaderProviderM7331q.m7393p(type).mo6463K(c3349i1, null, null, 0L);
        if (c3349i1.f5917b != null) {
            c3349i1.m6759H0(t9);
        }
        return t9;
    }

    /* renamed from: u */
    public static <T> T m7296u(byte[] bArr, Type type, InterfaceC3707u2 interfaceC3707u2) {
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        C3349i1 c3349i1 = new C3349i1(new JSONReader.C3311b(objectReaderProviderM7331q, interfaceC3707u2), bArr, 0, bArr.length);
        T t9 = (T) objectReaderProviderM7331q.m7393p(type).mo6463K(c3349i1, null, null, 0L);
        if (c3349i1.f5917b != null) {
            c3349i1.m6759H0(t9);
        }
        return t9;
    }

    /* renamed from: w */
    public static <T> T m7298w(byte[] bArr, Type type, InterfaceC3707u2 interfaceC3707u2, JSONReader.Feature... featureArr) {
        JSONReader c3349i1;
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        JSONReader.C3311b c3311b = new JSONReader.C3311b(objectReaderProviderM7331q, interfaceC3707u2);
        boolean z9 = false;
        if (C3711b0.f7087h) {
            c3349i1 = new C3353j1(c3311b, bArr, 0, bArr.length);
        } else {
            c3349i1 = new C3349i1(c3311b, bArr, 0, bArr.length);
        }
        JSONReader jSONReader = c3349i1;
        try {
            for (JSONReader.Feature feature : featureArr) {
                c3311b.f5949m = feature.mask | c3311b.f5949m;
            }
            if ((c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0) {
                z9 = true;
            }
            T t9 = (T) objectReaderProviderM7331q.m7394q(type, z9).mo6463K(jSONReader, null, null, 0L);
            if (jSONReader.f5917b != null) {
                jSONReader.m6759H0(t9);
            }
            jSONReader.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: x */
    public static <T> T m7299x(byte[] bArr, Type type, JSONReader.Feature... featureArr) {
        ObjectReaderProvider objectReaderProviderM7331q = C3359l.m7331q();
        JSONReader.C3311b c3311b = new JSONReader.C3311b(objectReaderProviderM7331q);
        boolean z9 = false;
        C3349i1 c3349i1 = new C3349i1(c3311b, bArr, 0, bArr.length);
        for (JSONReader.Feature feature : featureArr) {
            c3311b.f5949m |= feature.mask;
        }
        if ((c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0) {
            z9 = true;
        }
        T t9 = (T) objectReaderProviderM7331q.m7394q(type, z9).mo6463K(c3349i1, null, null, 0L);
        if (c3349i1.f5917b != null) {
            c3349i1.m6759H0(t9);
        }
        return t9;
    }
}
