package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC3955d5;
import com.alibaba.fastjson2.reader.AbstractC4030k;
import com.alibaba.fastjson2.reader.C4205z9;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4271s0;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.lang.reflect.Type;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import p002a1.AbstractC0019a;
import p002a1.AbstractC0023c;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0036k;
import p002a1.InterfaceC0037l;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0041p;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1035w1.AbstractC40927e;
import p1035w1.C40917c7;
import p1035w1.C41018p2;
import p1035w1.InterfaceC41010o2;
import p642i1.InterfaceC33756e;
import p642i1.InterfaceC33760i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C3853d {
    /* renamed from: B */
    public static JSONArray m10413B(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            if (jSONReaderM9995E1.mo10139p1()) {
                jSONReaderM9995E1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            jSONReaderM9995E1.m10074W1(jSONArray);
            if (jSONReaderM9995E1.f7644b != null) {
                jSONReaderM9995E1.m10041H0(jSONArray);
            }
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return jSONArray;
        } catch (Throwable th2) {
            if (jSONReaderM9995E1 != null) {
                try {
                    jSONReaderM9995E1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: C */
    public static JSONArray m10415C(byte[] bArr, int i11, int i12, Charset charset) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9997G1 = JSONReader.m9997G1(bArr, i11, i12, charset);
        try {
            if (jSONReaderM9997G1.mo10139p1()) {
                jSONReaderM9997G1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            jSONReaderM9997G1.m10074W1(jSONArray);
            if (jSONReaderM9997G1.f7644b != null) {
                jSONReaderM9997G1.m10041H0(jSONArray);
            }
            if (jSONReaderM9997G1.f7646d != 26 && (jSONReaderM9997G1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9997G1.mo10047K0("input not end"));
            }
            jSONReaderM9997G1.close();
            return jSONArray;
        } catch (Throwable th2) {
            if (jSONReaderM9997G1 != null) {
                try {
                    jSONReaderM9997G1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: D */
    public static JSONArray m10417D(char[] cArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM10000J1 = JSONReader.m10000J1(cArr);
        try {
            if (jSONReaderM10000J1.mo10139p1()) {
                jSONReaderM10000J1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            jSONReaderM10000J1.m10074W1(jSONArray);
            if (jSONReaderM10000J1.f7644b != null) {
                jSONReaderM10000J1.m10041H0(jSONArray);
            }
            if (jSONReaderM10000J1.f7646d != 26 && (jSONReaderM10000J1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10000J1.mo10047K0("input not end"));
            }
            jSONReaderM10000J1.close();
            return jSONArray;
        } catch (Throwable th2) {
            if (jSONReaderM10000J1 != null) {
                try {
                    jSONReaderM10000J1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: G */
    public static <T> List<T> m10423G(String str, Type[] typeArr, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(typeArr.length);
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            if (jSONReaderM9991A1.mo10139p1()) {
                jSONReaderM9991A1.close();
                return null;
            }
            jSONReaderM9991A1.f7643a.m10178d(featureArr);
            jSONReaderM9991A1.mo10141p3();
            for (Type type : typeArr) {
                arrayList.add(jSONReaderM9991A1.mo10068U1(type));
            }
            jSONReaderM9991A1.m10130n0();
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(arrayList);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return arrayList;
        } catch (Throwable th2) {
            if (jSONReaderM9991A1 != null) {
                try {
                    jSONReaderM9991A1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: L */
    public static JSONObject m10433L(InputStream inputStream, Charset charset) {
        if (inputStream == null) {
            return null;
        }
        JSONReader jSONReaderM10022w1 = JSONReader.m10022w1(inputStream, charset);
        try {
            if (jSONReaderM10022w1.mo10139p1()) {
                jSONReaderM10022w1.close();
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONReaderM10022w1.m10077X1(jSONObject, 0L);
            if (jSONReaderM10022w1.f7644b != null) {
                jSONReaderM10022w1.m10041H0(jSONObject);
            }
            if (jSONReaderM10022w1.f7646d != 26 && (jSONReaderM10022w1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10022w1.mo10047K0("input not end"));
            }
            jSONReaderM10022w1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM10022w1 != null) {
                try {
                    jSONReaderM10022w1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: M */
    public static JSONObject m10435M(InputStream inputStream, JSONReader.Feature... featureArr) {
        if (inputStream == null) {
            return null;
        }
        JSONReader jSONReaderM10022w1 = JSONReader.m10022w1(inputStream, StandardCharsets.UTF_8);
        try {
            if (jSONReaderM10022w1.m10055O0()) {
                jSONReaderM10022w1.close();
                return null;
            }
            jSONReaderM10022w1.f7643a.m10178d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM10022w1.m10077X1(jSONObject, 0L);
            if (jSONReaderM10022w1.f7644b != null) {
                jSONReaderM10022w1.m10041H0(jSONObject);
            }
            if (jSONReaderM10022w1.f7646d != 26 && (jSONReaderM10022w1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10022w1.mo10047K0("input not end"));
            }
            jSONReaderM10022w1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM10022w1 != null) {
                try {
                    jSONReaderM10022w1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: N */
    public static JSONObject m10437N(Reader reader, JSONReader.Feature... featureArr) {
        if (reader == null) {
            return null;
        }
        JSONReader jSONReaderM10024y1 = JSONReader.m10024y1(reader);
        try {
            if (jSONReaderM10024y1.m10055O0()) {
                jSONReaderM10024y1.close();
                return null;
            }
            jSONReaderM10024y1.f7643a.m10178d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM10024y1.m10077X1(jSONObject, 0L);
            if (jSONReaderM10024y1.f7644b != null) {
                jSONReaderM10024y1.m10041H0(jSONObject);
            }
            if (jSONReaderM10024y1.f7646d != 26 && (jSONReaderM10024y1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10024y1.mo10047K0("input not end"));
            }
            jSONReaderM10024y1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM10024y1 != null) {
                try {
                    jSONReaderM10024y1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: O */
    public static JSONObject m10439O(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            if (jSONReaderM9991A1.mo10139p1()) {
                jSONReaderM9991A1.close();
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONReaderM9991A1.m10077X1(jSONObject, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(jSONObject);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM9991A1 != null) {
                try {
                    jSONReaderM9991A1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: P */
    public static JSONObject m10441P(String str, int i11, int i12, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty() || i12 == 0) {
            return null;
        }
        JSONReader jSONReaderM9992B1 = JSONReader.m9992B1(str, i11, i12);
        try {
            if (jSONReaderM9992B1.mo10139p1()) {
                jSONReaderM9992B1.close();
                return null;
            }
            jSONReaderM9992B1.f7643a.m10178d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM9992B1.m10077X1(jSONObject, 0L);
            if (jSONReaderM9992B1.f7644b != null) {
                jSONReaderM9992B1.m10041H0(jSONObject);
            }
            if (jSONReaderM9992B1.f7646d != 26 && (jSONReaderM9992B1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9992B1.mo10047K0("input not end"));
            }
            jSONReaderM9992B1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM9992B1 != null) {
                try {
                    jSONReaderM9992B1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: Q */
    public static JSONObject m10443Q(String str, JSONReader.C3837b c3837b) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, c3837b);
        try {
            if (jSONReaderM9994D1.mo10139p1()) {
                jSONReaderM9994D1.close();
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONReaderM9994D1.m10077X1(jSONObject, 0L);
            if (jSONReaderM9994D1.f7644b != null) {
                jSONReaderM9994D1.m10041H0(jSONObject);
            }
            if (jSONReaderM9994D1.f7646d != 26 && (jSONReaderM9994D1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9994D1.mo10047K0("input not end"));
            }
            jSONReaderM9994D1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM9994D1 != null) {
                try {
                    jSONReaderM9994D1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: R */
    public static JSONObject m10445R(String str, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            if (jSONReaderM9991A1.mo10139p1()) {
                jSONReaderM9991A1.close();
                return null;
            }
            jSONReaderM9991A1.f7643a.m10178d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM9991A1.m10077X1(jSONObject, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(jSONObject);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM9991A1 != null) {
                try {
                    jSONReaderM9991A1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: S0 */
    public static Object m10448S0(Object obj) {
        return m10450T0(obj, new JSONWriter.Feature[0]);
    }

    /* renamed from: T */
    public static JSONObject m10449T(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            if (jSONReaderM9995E1.mo10139p1()) {
                jSONReaderM9995E1.close();
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONReaderM9995E1.m10077X1(jSONObject, 0L);
            if (jSONReaderM9995E1.f7644b != null) {
                jSONReaderM9995E1.m10041H0(jSONObject);
            }
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM9995E1 != null) {
                try {
                    jSONReaderM9995E1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: U */
    public static JSONObject m10451U(byte[] bArr, int i11, int i12, Charset charset, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0 || i12 == 0) {
            return null;
        }
        JSONReader jSONReaderM9997G1 = JSONReader.m9997G1(bArr, i11, i12, charset);
        try {
            if (jSONReaderM9997G1.mo10139p1()) {
                jSONReaderM9997G1.close();
                return null;
            }
            jSONReaderM9997G1.f7643a.m10178d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM9997G1.m10077X1(jSONObject, 0L);
            if (jSONReaderM9997G1.f7644b != null) {
                jSONReaderM9997G1.m10041H0(jSONObject);
            }
            if (jSONReaderM9997G1.f7646d != 26 && (jSONReaderM9997G1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9997G1.mo10047K0("input not end"));
            }
            jSONReaderM9997G1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM9997G1 != null) {
                try {
                    jSONReaderM9997G1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: V */
    public static JSONObject m10453V(byte[] bArr, int i11, int i12, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0 || i12 == 0) {
            return null;
        }
        JSONReader jSONReaderM9996F1 = JSONReader.m9996F1(bArr, i11, i12);
        try {
            if (jSONReaderM9996F1.mo10139p1()) {
                jSONReaderM9996F1.close();
                return null;
            }
            jSONReaderM9996F1.f7643a.m10178d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM9996F1.m10077X1(jSONObject, 0L);
            if (jSONReaderM9996F1.f7644b != null) {
                jSONReaderM9996F1.m10041H0(jSONObject);
            }
            if (jSONReaderM9996F1.f7646d != 26 && (jSONReaderM9996F1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9996F1.mo10047K0("input not end"));
            }
            jSONReaderM9996F1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM9996F1 != null) {
                try {
                    jSONReaderM9996F1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: W */
    public static JSONObject m10455W(byte[] bArr, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            if (jSONReaderM9995E1.mo10139p1()) {
                jSONReaderM9995E1.close();
                return null;
            }
            jSONReaderM9995E1.f7643a.m10178d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM9995E1.m10077X1(jSONObject, 0L);
            if (jSONReaderM9995E1.f7644b != null) {
                jSONReaderM9995E1.m10041H0(jSONObject);
            }
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM9995E1 != null) {
                try {
                    jSONReaderM9995E1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: X */
    public static JSONObject m10457X(char[] cArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM10000J1 = JSONReader.m10000J1(cArr);
        try {
            if (jSONReaderM10000J1.mo10139p1()) {
                jSONReaderM10000J1.close();
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONReaderM10000J1.m10077X1(jSONObject, 0L);
            if (jSONReaderM10000J1.f7644b != null) {
                jSONReaderM10000J1.m10041H0(jSONObject);
            }
            if (jSONReaderM10000J1.f7646d != 26 && (jSONReaderM10000J1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10000J1.mo10047K0("input not end"));
            }
            jSONReaderM10000J1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM10000J1 != null) {
                try {
                    jSONReaderM10000J1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: Y */
    public static JSONObject m10459Y(char[] cArr, int i11, int i12, JSONReader.Feature... featureArr) {
        if (cArr == null || cArr.length == 0 || i12 == 0) {
            return null;
        }
        JSONReader jSONReaderM10001K1 = JSONReader.m10001K1(cArr, i11, i12);
        try {
            if (jSONReaderM10001K1.mo10139p1()) {
                jSONReaderM10001K1.close();
                return null;
            }
            jSONReaderM10001K1.f7643a.m10178d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM10001K1.m10077X1(jSONObject, 0L);
            if (jSONReaderM10001K1.f7644b != null) {
                jSONReaderM10001K1.m10041H0(jSONObject);
            }
            if (jSONReaderM10001K1.f7646d != 26 && (jSONReaderM10001K1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10001K1.mo10047K0("input not end"));
            }
            jSONReaderM10001K1.close();
            return jSONObject;
        } catch (Throwable th2) {
            if (jSONReaderM10001K1 != null) {
                try {
                    jSONReaderM10001K1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: a0 */
    public static <T> T m10464a0(InputStream inputStream, Type type, JSONReader.Feature... featureArr) {
        if (inputStream == null) {
            return null;
        }
        JSONReader jSONReaderM10022w1 = JSONReader.m10022w1(inputStream, StandardCharsets.UTF_8);
        try {
            if (jSONReaderM10022w1.m10055O0()) {
                jSONReaderM10022w1.close();
                return null;
            }
            jSONReaderM10022w1.f7643a.m10178d(featureArr);
            T t11 = (T) jSONReaderM10022w1.m10028B0(type).mo9758e(jSONReaderM10022w1, null, null, 0L);
            if (jSONReaderM10022w1.f7644b != null) {
                jSONReaderM10022w1.m10041H0(t11);
            }
            if (jSONReaderM10022w1.f7646d != 26 && (jSONReaderM10022w1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10022w1.mo10047K0("input not end"));
            }
            jSONReaderM10022w1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: c */
    public static void m10469c(JSONReader.Feature... featureArr) {
        for (JSONReader.Feature feature : featureArr) {
            if (feature == JSONReader.Feature.SupportAutoType) {
                throw new JSONException("not support config global autotype support");
            }
            C3885l.f7890h |= feature.mask;
        }
    }

    /* renamed from: c0 */
    public static <T> T m10470c0(Reader reader, Type type, JSONReader.Feature... featureArr) {
        if (reader == null) {
            return null;
        }
        JSONReader jSONReaderM10024y1 = JSONReader.m10024y1(reader);
        try {
            if (jSONReaderM10024y1.m10055O0()) {
                jSONReaderM10024y1.close();
                return null;
            }
            jSONReaderM10024y1.f7643a.m10178d(featureArr);
            T t11 = (T) jSONReaderM10024y1.m10028B0(type).mo9758e(jSONReaderM10024y1, null, null, 0L);
            if (jSONReaderM10024y1.f7644b != null) {
                jSONReaderM10024y1.m10041H0(t11);
            }
            if (jSONReaderM10024y1.f7646d != 26 && (jSONReaderM10024y1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10024y1.mo10047K0("input not end"));
            }
            jSONReaderM10024y1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: d */
    public static void m10472d(JSONWriter.Feature... featureArr) {
        for (JSONWriter.Feature feature : featureArr) {
            C3885l.f7891i |= feature.mask;
        }
    }

    /* renamed from: h0 */
    public static <T> T m10485h0(String str, Class<T> cls, InterfaceC0040o interfaceC0040o, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            if (jSONReaderM9991A1.mo10139p1()) {
                jSONReaderM9991A1.close();
                return null;
            }
            JSONReader.C3837b c3837b = jSONReaderM9991A1.f7643a;
            c3837b.m10175a(interfaceC0040o, featureArr);
            T t11 = (T) c3837b.f7683t.m10676q(cls, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(t11);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return t11;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m10487i(String str) {
        boolean z11;
        if (str != null && !str.isEmpty()) {
            try {
                JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
                try {
                    jSONReaderM9991A1.mo10137o3();
                    if (jSONReaderM9991A1.m10055O0()) {
                        z11 = !jSONReaderM9991A1.f7647e;
                    }
                    jSONReaderM9991A1.close();
                    return z11;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: j */
    public static boolean m10490j(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
                try {
                    jSONReaderM9995E1.mo10137o3();
                    boolean zM10055O0 = jSONReaderM9995E1.m10055O0();
                    jSONReaderM9995E1.close();
                    return zM10055O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: k */
    public static boolean m10493k(byte[] bArr, int i11, int i12, Charset charset) {
        if (bArr != null && bArr.length != 0) {
            try {
                JSONReader jSONReaderM9997G1 = JSONReader.m9997G1(bArr, i11, i12, charset);
                try {
                    jSONReaderM9997G1.mo10137o3();
                    boolean zM10055O0 = jSONReaderM9997G1.m10055O0();
                    jSONReaderM9997G1.close();
                    return zM10055O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: l */
    public static boolean m10495l(char[] cArr) {
        if (cArr != null && cArr.length != 0) {
            try {
                JSONReader jSONReaderM10000J1 = JSONReader.m10000J1(cArr);
                try {
                    jSONReaderM10000J1.mo10137o3();
                    boolean zM10055O0 = jSONReaderM10000J1.m10055O0();
                    jSONReaderM10000J1.close();
                    return zM10055O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: m */
    public static boolean m10497m(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
                try {
                    if (!jSONReaderM9991A1.mo10049L0()) {
                        jSONReaderM9991A1.close();
                        return false;
                    }
                    jSONReaderM9991A1.mo10137o3();
                    boolean zM10055O0 = jSONReaderM9991A1.m10055O0();
                    jSONReaderM9991A1.close();
                    return zM10055O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: n */
    public static boolean m10499n(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
                try {
                    if (!jSONReaderM9995E1.mo10049L0()) {
                        jSONReaderM9995E1.close();
                        return false;
                    }
                    jSONReaderM9995E1.mo10137o3();
                    boolean zM10055O0 = jSONReaderM9995E1.m10055O0();
                    jSONReaderM9995E1.close();
                    return zM10055O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: n0 */
    public static <T> T m10500n0(String str, Type type, String str2, InterfaceC0040o[] interfaceC0040oArr, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            if (jSONReaderM9991A1.mo10139p1()) {
                jSONReaderM9991A1.close();
                return null;
            }
            JSONReader.C3837b c3837b = jSONReaderM9991A1.f7643a;
            c3837b.m10196v(str2);
            c3837b.m10177c(interfaceC0040oArr, featureArr);
            T t11 = (T) c3837b.f7683t.m10676q(type, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(t11);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: o */
    public static boolean m10501o(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
                try {
                    if (!jSONReaderM9991A1.mo10076X0()) {
                        jSONReaderM9991A1.close();
                        return false;
                    }
                    jSONReaderM9991A1.mo10137o3();
                    boolean zM10055O0 = jSONReaderM9991A1.m10055O0();
                    jSONReaderM9991A1.close();
                    return zM10055O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: p */
    public static boolean m10503p(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
                try {
                    if (!jSONReaderM9995E1.mo10076X0()) {
                        jSONReaderM9995E1.close();
                        return false;
                    }
                    jSONReaderM9995E1.mo10137o3();
                    boolean zM10055O0 = jSONReaderM9995E1.m10055O0();
                    jSONReaderM9995E1.close();
                    return zM10055O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: s0 */
    public static <T> T m10510s0(URL url, Function<JSONObject, T> function, JSONReader.Feature... featureArr) throws IOException {
        if (url == null) {
            return null;
        }
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                JSONObject jSONObjectM10435M = m10435M(inputStreamOpenStream, featureArr);
                if (jSONObjectM10435M == null) {
                    if (inputStreamOpenStream == null) {
                        return null;
                    }
                    inputStreamOpenStream.close();
                    return null;
                }
                T t11 = (T) function.apply(jSONObjectM10435M);
                if (inputStreamOpenStream != null) {
                    inputStreamOpenStream.close();
                }
                return t11;
            } finally {
            }
        } catch (IOException e11) {
            throw new JSONException("JSON#parseObject cannot parse '" + url + "'", e11);
        }
    }

    /* renamed from: y */
    public static JSONArray m10521y(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            if (jSONReaderM9991A1.mo10139p1()) {
                jSONReaderM9991A1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            jSONReaderM9991A1.m10074W1(jSONArray);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(jSONArray);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return jSONArray;
        } catch (Throwable th2) {
            if (jSONReaderM9991A1 != null) {
                try {
                    jSONReaderM9991A1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: z */
    public static JSONArray m10523z(String str, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            jSONReaderM9991A1.f7643a.m10178d(featureArr);
            if (jSONReaderM9991A1.mo10139p1()) {
                jSONReaderM9991A1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            jSONReaderM9991A1.m10074W1(jSONArray);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(jSONArray);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return jSONArray;
        } catch (Throwable th2) {
            if (jSONReaderM9991A1 != null) {
                try {
                    jSONReaderM9991A1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: A */
    public static JSONArray m10411A(URL url, JSONReader.Feature... featureArr) throws IOException {
        if (url == null) {
            return null;
        }
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                JSONArray jSONArrayM10519x = m10519x(inputStreamOpenStream, featureArr);
                if (inputStreamOpenStream == null) {
                    return jSONArrayM10519x;
                }
                inputStreamOpenStream.close();
                return jSONArrayM10519x;
            } finally {
            }
        } catch (IOException e11) {
            throw new JSONException("JSON#parseArray cannot parse '" + url + "' to '" + JSONArray.class + "'", e11);
        }
    }

    /* renamed from: A0 */
    public static <T> T m10412A0(byte[] bArr, Type type) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        T t11 = (T) jSONReaderM9995E1.m10028B0(type).mo9758e(jSONReaderM9995E1, null, null, 0L);
        if (jSONReaderM9995E1.f7644b != null) {
            jSONReaderM9995E1.m10041H0(t11);
        }
        if (jSONReaderM9995E1.f7646d == 26 || (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) != 0) {
            return t11;
        }
        throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
    }

    /* renamed from: B0 */
    public static <T> T m10414B0(byte[] bArr, Type type, InterfaceC0040o interfaceC0040o, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            jSONReaderM9995E1.f7643a.m10175a(interfaceC0040o, featureArr);
            T t11 = (T) jSONReaderM9995E1.m10028B0(type).mo9758e(jSONReaderM9995E1, null, null, 0L);
            if (jSONReaderM9995E1.f7644b != null) {
                jSONReaderM9995E1.m10041H0(t11);
            }
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: C0 */
    public static <T> T m10416C0(byte[] bArr, Type type, String str, InterfaceC0040o[] interfaceC0040oArr, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            JSONReader.C3837b c3837b = jSONReaderM9995E1.f7643a;
            c3837b.m10196v(str);
            c3837b.m10177c(interfaceC0040oArr, featureArr);
            T t11 = (T) c3837b.f7683t.m10676q(type, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9758e(jSONReaderM9995E1, null, null, 0L);
            if (jSONReaderM9995E1.f7644b != null) {
                jSONReaderM9995E1.m10041H0(t11);
            }
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: D0 */
    public static <T> T m10418D0(byte[] bArr, Type type, String str, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            JSONReader.C3837b c3837b = jSONReaderM9995E1.f7643a;
            if (str != null && !str.isEmpty()) {
                c3837b.m10196v(str);
            }
            c3837b.m10178d(featureArr);
            T t11 = (T) jSONReaderM9995E1.m10028B0(type).mo9758e(jSONReaderM9995E1, null, null, 0L);
            if (jSONReaderM9995E1.f7644b != null) {
                jSONReaderM9995E1.m10041H0(t11);
            }
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: E */
    public static <T> List<T> m10419E(String str, Class<T> cls, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            jSONReaderM9991A1.f7643a.m10178d(featureArr);
            List<T> listMo10091b2 = jSONReaderM9991A1.mo10091b2(cls);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(listMo10091b2);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return listMo10091b2;
        } catch (Throwable th2) {
            if (jSONReaderM9991A1 != null) {
                try {
                    jSONReaderM9991A1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: E0 */
    public static <T> T m10420E0(byte[] bArr, Type type, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            jSONReaderM9995E1.f7643a.m10178d(featureArr);
            T t11 = (T) jSONReaderM9995E1.m10028B0(type).mo9758e(jSONReaderM9995E1, null, null, 0L);
            if (jSONReaderM9995E1.f7644b != null) {
                jSONReaderM9995E1.m10041H0(t11);
            }
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: F */
    public static <T> List<T> m10421F(String str, Type type, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            jSONReaderM9991A1.f7643a.m10178d(featureArr);
            List<T> listMo10091b2 = jSONReaderM9991A1.mo10091b2(type);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(listMo10091b2);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return listMo10091b2;
        } catch (Throwable th2) {
            if (jSONReaderM9991A1 != null) {
                try {
                    jSONReaderM9991A1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: F0 */
    public static <T> T m10422F0(char[] cArr, int i11, int i12, Type type, JSONReader.Feature... featureArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM10001K1 = JSONReader.m10001K1(cArr, i11, i12);
        try {
            jSONReaderM10001K1.f7643a.m10178d(featureArr);
            T t11 = (T) jSONReaderM10001K1.m10028B0(type).mo9758e(jSONReaderM10001K1, null, null, 0L);
            if (jSONReaderM10001K1.f7644b != null) {
                jSONReaderM10001K1.m10041H0(t11);
            }
            if (jSONReaderM10001K1.f7646d != 26 && (jSONReaderM10001K1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10001K1.mo10047K0("input not end"));
            }
            jSONReaderM10001K1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: G0 */
    public static <T> T m10424G0(char[] cArr, Class<T> cls) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM10000J1 = JSONReader.m10000J1(cArr);
        try {
            T t11 = (T) jSONReaderM10000J1.m10028B0(cls).mo9758e(jSONReaderM10000J1, null, null, 0L);
            if (jSONReaderM10000J1.f7644b != null) {
                jSONReaderM10000J1.m10041H0(t11);
            }
            if (jSONReaderM10000J1.f7646d != 26 && (jSONReaderM10000J1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10000J1.mo10047K0("input not end"));
            }
            jSONReaderM10000J1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: H */
    public static <T> List<T> m10425H(byte[] bArr, int i11, int i12, Charset charset, Class<T> cls, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9997G1 = JSONReader.m9997G1(bArr, i11, i12, charset);
        try {
            jSONReaderM9997G1.f7643a.m10178d(featureArr);
            List<T> listMo10091b2 = jSONReaderM9997G1.mo10091b2(cls);
            if (jSONReaderM9997G1.f7644b != null) {
                jSONReaderM9997G1.m10041H0(listMo10091b2);
            }
            if (jSONReaderM9997G1.f7646d != 26 && (jSONReaderM9997G1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9997G1.mo10047K0("input not end"));
            }
            jSONReaderM9997G1.close();
            return listMo10091b2;
        } catch (Throwable th2) {
            if (jSONReaderM9997G1 != null) {
                try {
                    jSONReaderM9997G1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: H0 */
    public static <T> void m10426H0(InputStream inputStream, Type type, Consumer<T> consumer, JSONReader.Feature... featureArr) throws Throwable {
        m10428I0(inputStream, StandardCharsets.UTF_8, '\n', type, consumer, featureArr);
    }

    /* renamed from: I */
    public static <T> List<T> m10427I(byte[] bArr, Class<T> cls, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            jSONReaderM9995E1.f7643a.m10178d(featureArr);
            List<T> listMo10091b2 = jSONReaderM9995E1.mo10091b2(cls);
            if (jSONReaderM9995E1.f7644b != null) {
                jSONReaderM9995E1.m10041H0(listMo10091b2);
            }
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return listMo10091b2;
        } catch (Throwable th2) {
            if (jSONReaderM9995E1 != null) {
                try {
                    jSONReaderM9995E1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: I0 */
    public static <T> void m10428I0(InputStream inputStream, Charset charset, char c11, Type type, Consumer<T> consumer, JSONReader.Feature... featureArr) throws Throwable {
        byte[] bArr;
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        byte[] bArrM10598b = C3885l.m10598b(iIdentityHashCode);
        InterfaceC4144u3 interfaceC4144u3M10028B0 = null;
        int length = 0;
        while (true) {
            int i11 = 0;
            while (true) {
                try {
                    try {
                        int i12 = inputStream.read(bArrM10598b, length, bArrM10598b.length - length);
                        if (i12 == -1) {
                            C3885l.m10618v(iIdentityHashCode, bArrM10598b);
                            return;
                        }
                        int i13 = i12 + length;
                        boolean z11 = false;
                        while (length < i13) {
                            try {
                                if (bArrM10598b[length] == c11) {
                                    JSONReader jSONReaderM9997G1 = JSONReader.m9997G1(bArrM10598b, i11, length - i11, charset);
                                    jSONReaderM9997G1.f7643a.m10178d(featureArr);
                                    if (interfaceC4144u3M10028B0 == null) {
                                        interfaceC4144u3M10028B0 = jSONReaderM9997G1.m10028B0(type);
                                    }
                                    InterfaceC4144u3 interfaceC4144u3 = interfaceC4144u3M10028B0;
                                    Object objMo9758e = interfaceC4144u3.mo9758e(jSONReaderM9997G1, null, null, 0L);
                                    if (jSONReaderM9997G1.f7644b != null) {
                                        jSONReaderM9997G1.m10041H0(objMo9758e);
                                    }
                                    if (jSONReaderM9997G1.f7646d != 26) {
                                        bArr = bArrM10598b;
                                        try {
                                            if ((JSONReader.Feature.IgnoreCheckClose.mask & jSONReaderM9997G1.f7643a.f7676m) == 0) {
                                                throw new JSONException(jSONReaderM9997G1.mo10047K0("input not end"));
                                            }
                                        } catch (IOException e11) {
                                            e = e11;
                                            bArrM10598b = bArr;
                                            throw new JSONException("JSON#parseObject cannot parse the 'InputStream' to '" + type + "'", e);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bArrM10598b = bArr;
                                            C3885l.m10618v(iIdentityHashCode, bArrM10598b);
                                            throw th;
                                        }
                                    } else {
                                        bArr = bArrM10598b;
                                    }
                                    consumer.accept(objMo9758e);
                                    i11 = length + 1;
                                    interfaceC4144u3M10028B0 = interfaceC4144u3;
                                    z11 = true;
                                } else {
                                    bArr = bArrM10598b;
                                }
                                length++;
                                bArrM10598b = bArr;
                            } catch (IOException e12) {
                                e = e12;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        if (i13 == bArrM10598b.length) {
                            if (z11) {
                                break;
                            } else {
                                bArrM10598b = Arrays.copyOf(bArrM10598b, bArrM10598b.length + 8192);
                            }
                        }
                        length = i13;
                    } catch (IOException e13) {
                        e = e13;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            length = bArrM10598b.length - i11;
            System.arraycopy(bArrM10598b, i11, bArrM10598b, 0, length);
        }
    }

    /* renamed from: J */
    public static <T> List<T> m10429J(byte[] bArr, Type type, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            jSONReaderM9995E1.f7643a.m10178d(featureArr);
            List<T> listMo10091b2 = jSONReaderM9995E1.mo10091b2(type);
            if (jSONReaderM9995E1.f7644b != null) {
                jSONReaderM9995E1.m10041H0(listMo10091b2);
            }
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return listMo10091b2;
        } catch (Throwable th2) {
            if (jSONReaderM9995E1 != null) {
                try {
                    jSONReaderM9995E1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: J0 */
    public static <T> void m10430J0(Reader reader, char c11, Type type, Consumer<T> consumer) {
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        char[] cArrM10599c = C3885l.m10599c(iIdentityHashCode);
        InterfaceC4144u3 interfaceC4144u3M10028B0 = null;
        int length = 0;
        while (true) {
            int i11 = 0;
            while (true) {
                try {
                    try {
                        int i12 = reader.read(cArrM10599c, length, cArrM10599c.length - length);
                        if (i12 == -1) {
                            C3885l.m10619w(iIdentityHashCode, cArrM10599c);
                            return;
                        }
                        int i13 = i12 + length;
                        boolean z11 = false;
                        while (length < i13) {
                            if (cArrM10599c[length] == c11) {
                                JSONReader jSONReaderM10001K1 = JSONReader.m10001K1(cArrM10599c, i11, length - i11);
                                if (interfaceC4144u3M10028B0 == null) {
                                    interfaceC4144u3M10028B0 = jSONReaderM10001K1.m10028B0(type);
                                }
                                InterfaceC4144u3 interfaceC4144u3 = interfaceC4144u3M10028B0;
                                consumer.accept(interfaceC4144u3.mo9758e(jSONReaderM10001K1, null, null, 0L));
                                z11 = true;
                                i11 = length + 1;
                                interfaceC4144u3M10028B0 = interfaceC4144u3;
                            }
                            length++;
                        }
                        if (i13 == cArrM10599c.length) {
                            if (z11) {
                                break;
                            } else {
                                cArrM10599c = Arrays.copyOf(cArrM10599c, cArrM10599c.length + 8192);
                            }
                        }
                        length = i13;
                    } catch (IOException e11) {
                        throw new JSONException("JSON#parseObject cannot parse the 'Reader' to '" + type + "'", e11);
                    }
                } catch (Throwable th2) {
                    C3885l.m10619w(iIdentityHashCode, cArrM10599c);
                    throw th2;
                }
            }
            length = cArrM10599c.length - i11;
            System.arraycopy(cArrM10599c, i11, cArrM10599c, 0, length);
        }
    }

    /* renamed from: K */
    public static <T> List<T> m10431K(char[] cArr, Class<T> cls, JSONReader.Feature... featureArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM10000J1 = JSONReader.m10000J1(cArr);
        try {
            jSONReaderM10000J1.f7643a.m10178d(featureArr);
            List<T> listMo10091b2 = jSONReaderM10000J1.mo10091b2(cls);
            if (jSONReaderM10000J1.f7644b != null) {
                jSONReaderM10000J1.m10041H0(listMo10091b2);
            }
            if (jSONReaderM10000J1.f7646d != 26 && (jSONReaderM10000J1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10000J1.mo10047K0("input not end"));
            }
            jSONReaderM10000J1.close();
            return listMo10091b2;
        } catch (Throwable th2) {
            if (jSONReaderM10000J1 != null) {
                try {
                    jSONReaderM10000J1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: M0 */
    public static void m10436M0(Class cls, InterfaceC0040o interfaceC0040o) {
        if ((interfaceC0040o instanceof AbstractC0019a) || (interfaceC0040o instanceof AbstractC0023c) || (interfaceC0040o instanceof InterfaceC0036k) || (interfaceC0040o instanceof InterfaceC0037l) || (interfaceC0040o instanceof InterfaceC0041p) || (interfaceC0040o instanceof InterfaceC0047v) || (interfaceC0040o instanceof InterfaceC0049x) || (interfaceC0040o instanceof InterfaceC0050y) || (interfaceC0040o instanceof InterfaceC0032g0)) {
            C3885l.m10615s().m166026g(cls).mo9785R(interfaceC0040o);
        }
    }

    /* renamed from: R0 */
    public static <T> T m10446R0(Class<T> cls, Object obj) {
        if (obj == null) {
            return null;
        }
        return obj instanceof JSONObject ? (T) ((JSONObject) obj).m9918to((Class) cls, new JSONReader.Feature[0]) : (T) C4271s0.m11186b(obj, cls, C3885l.m10613q());
    }

    /* renamed from: S */
    public static JSONObject m10447S(URL url) throws IOException {
        if (url == null) {
            return null;
        }
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                JSONObject jSONObjectM10433L = m10433L(inputStreamOpenStream, StandardCharsets.UTF_8);
                if (inputStreamOpenStream == null) {
                    return jSONObjectM10433L;
                }
                inputStreamOpenStream.close();
                return jSONObjectM10433L;
            } finally {
            }
        } catch (IOException e11) {
            throw new JSONException("JSON#parseObject cannot parse '" + url + "'", e11);
        }
    }

    /* renamed from: T0 */
    public static Object m10450T0(Object obj, JSONWriter.Feature... featureArr) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return obj;
        }
        if (obj instanceof JSONArray) {
            return obj;
        }
        JSONWriter.C3839a c3839aM10608l = C3885l.m10608l(featureArr);
        Class<?> cls = obj.getClass();
        InterfaceC41010o2 interfaceC41010o2M10362n = c3839aM10608l.m10362n(cls, cls);
        if ((interfaceC41010o2M10362n instanceof C41018p2) && !c3839aM10608l.m10374z(JSONWriter.Feature.ReferenceDetection)) {
            return ((C41018p2) interfaceC41010o2M10362n).m166131d(obj);
        }
        try {
            JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(c3839aM10608l);
            try {
                interfaceC41010o2M10362n.mo9787c(jSONWriterM10207L0, obj, null, null, 0L);
                String string = jSONWriterM10207L0.toString();
                jSONWriterM10207L0.close();
                return m10507r(string);
            } finally {
            }
        } catch (NullPointerException | NumberFormatException e11) {
            throw new JSONException("toJSONString error", e11);
        }
    }

    /* renamed from: Z */
    public static <T> T m10461Z(InputStream inputStream, Type type, String str, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM10022w1 = JSONReader.m10022w1(inputStream, StandardCharsets.UTF_8);
        try {
            JSONReader.C3837b c3837b = jSONReaderM10022w1.f7643a;
            if (str != null && !str.isEmpty()) {
                c3837b.m10196v(str);
            }
            c3837b.m10178d(featureArr);
            T t11 = (T) jSONReaderM10022w1.m10028B0(type).mo9758e(jSONReaderM10022w1, null, null, 0L);
            if (jSONReaderM10022w1.f7644b != null) {
                jSONReaderM10022w1.m10041H0(t11);
            }
            if (jSONReaderM10022w1.f7646d != 26 && (jSONReaderM10022w1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10022w1.mo10047K0("input not end"));
            }
            jSONReaderM10022w1.close();
            return t11;
        } catch (Throwable th2) {
            if (jSONReaderM10022w1 == null) {
                throw th2;
            }
            try {
                jSONReaderM10022w1.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* renamed from: Z0 */
    public static String m10462Z0(Object obj) throws Throwable {
        JSONWriter c3908q2;
        JSONWriter.C3839a c3839a = new JSONWriter.C3839a(C3885l.f7874C);
        long j11 = c3839a.f7718k;
        ?? r32 = (JSONWriter.Feature.PrettyFormat.mask & j11) != 0 ? 1 : 0;
        JSONWriter c4209s2 = C4237b0.f8807a == 8 ? new C4209s2(c3839a) : (j11 & JSONWriter.Feature.OptimizedForAscii.mask) != 0 ? new C4229t2(c3839a) : new C3912r2(c3839a);
        if (r32 != 0) {
            try {
                c3908q2 = new C3908q2(c4209s2);
            } catch (NullPointerException | NumberFormatException e11) {
                e = e11;
                r32 = obj;
                throw new JSONException("JSON#toJSONString cannot serialize '" + r32 + "'", e);
            }
        } else {
            c3908q2 = c4209s2;
        }
        try {
            try {
                if (obj == null) {
                    c3908q2.mo10277g2();
                } else {
                    c3908q2.m10266c1(obj);
                    Class<?> cls = obj.getClass();
                    if (cls != JSONObject.class) {
                        JSONWriter.C3839a c3839a2 = c3908q2.f7694a;
                        try {
                            c3839a2.f7708a.m166028i(cls, cls, (c3839a2.f7718k & JSONWriter.Feature.FieldBased.mask) != 0).mo9787c(c3908q2, obj, null, null, 0L);
                            String string = c3908q2.toString();
                            c3908q2.close();
                            return string;
                        } catch (Throwable th2) {
                            th = th2;
                            Throwable th3 = th;
                            try {
                                c3908q2.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    }
                    c3908q2.mo10279h1((JSONObject) obj);
                }
                String string2 = c3908q2.toString();
                c3908q2.close();
                return string2;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (NullPointerException e12) {
            e = e12;
            throw new JSONException("JSON#toJSONString cannot serialize '" + r32 + "'", e);
        } catch (NumberFormatException e13) {
            e = e13;
            throw new JSONException("JSON#toJSONString cannot serialize '" + r32 + "'", e);
        }
    }

    /* renamed from: a */
    public static void m10463a(JSONReader.Feature feature, boolean z11) {
        if (feature == JSONReader.Feature.SupportAutoType && z11) {
            throw new JSONException("not support config global autotype support");
        }
        if (z11) {
            C3885l.f7890h = feature.mask | C3885l.f7890h;
        } else {
            C3885l.f7890h = (~feature.mask) & C3885l.f7890h;
        }
    }

    /* renamed from: b */
    public static void m10466b(JSONWriter.Feature feature, boolean z11) {
        if (z11) {
            C3885l.f7891i = feature.mask | C3885l.f7891i;
        } else {
            C3885l.f7891i = (~feature.mask) & C3885l.f7891i;
        }
    }

    /* renamed from: d0 */
    public static <T> T m10473d0(String str, int i11, int i12, Class<T> cls, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty() || i12 == 0) {
            return null;
        }
        JSONReader jSONReaderM9992B1 = JSONReader.m9992B1(str, i11, i12);
        try {
            JSONReader.C3837b c3837b = jSONReaderM9992B1.f7643a;
            c3837b.m10178d(featureArr);
            T t11 = (T) c3837b.f7683t.m10676q(cls, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9758e(jSONReaderM9992B1, null, null, 0L);
            if (jSONReaderM9992B1.f7644b != null) {
                jSONReaderM9992B1.m10041H0(t11);
            }
            if (jSONReaderM9992B1.f7646d != 26 && (jSONReaderM9992B1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9992B1.mo10047K0("input not end"));
            }
            jSONReaderM9992B1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: e */
    public static <T> T m10475e(T t11, JSONWriter.Feature... featureArr) {
        if (t11 == null) {
            return null;
        }
        Class<?> cls = t11.getClass();
        if (C40917c7.m166020m(cls)) {
            return t11;
        }
        long j11 = 0;
        boolean z11 = false;
        boolean z12 = false;
        for (JSONWriter.Feature feature : featureArr) {
            j11 |= feature.mask;
            if (feature == JSONWriter.Feature.FieldBased) {
                z11 = true;
            } else if (feature == JSONWriter.Feature.BeanToArray) {
                z12 = true;
            }
        }
        InterfaceC41010o2 interfaceC41010o2M166028i = C3885l.f7874C.m166028i(cls, cls, z11);
        InterfaceC4144u3 interfaceC4144u3M10676q = C3885l.f7875D.m10676q(cls, z11);
        if ((interfaceC41010o2M166028i instanceof C41018p2) && (interfaceC4144u3M10676q instanceof AbstractC3955d5)) {
            List<AbstractC40927e> listMo9782J = interfaceC41010o2M166028i.mo9782J();
            if (interfaceC4144u3M10676q instanceof C4205z9) {
                HashMap map = new HashMap(listMo9782J.size());
                for (AbstractC40927e abstractC40927e : listMo9782J) {
                    map.put(abstractC40927e.f148900a, abstractC40927e.mo165991a(t11));
                }
                return (T) interfaceC4144u3M10676q.mo9767s(map, j11);
            }
            T t12 = (T) interfaceC4144u3M10676q.mo9750I(j11);
            for (AbstractC40927e abstractC40927e2 : listMo9782J) {
                AbstractC4030k abstractC4030kMo9768u = interfaceC4144u3M10676q.mo9768u(abstractC40927e2.f148900a);
                if (abstractC4030kMo9768u != null) {
                    abstractC4030kMo9768u.mo10691i(t12, m10475e(abstractC40927e2.mo165991a(t11), new JSONWriter.Feature[0]));
                }
            }
            return t12;
        }
        JSONWriter jSONWriterM10212Q0 = JSONWriter.m10212Q0(featureArr);
        try {
            jSONWriterM10212Q0.m10262b(JSONWriter.Feature.WriteClassName);
            interfaceC41010o2M166028i.mo9791m(jSONWriterM10212Q0, t11, null, null, 0L);
            byte[] bArrMo10322v = jSONWriterM10212Q0.mo10322v();
            jSONWriterM10212Q0.close();
            JSONReader jSONReaderM10010S1 = JSONReader.m10010S1(bArrMo10322v, JSONReader.Feature.SupportAutoType, JSONReader.Feature.SupportClassForName);
            if (z12) {
                try {
                    jSONReaderM10010S1.f7643a.m10178d(JSONReader.Feature.SupportArrayToBean);
                } finally {
                }
            }
            T t13 = (T) interfaceC4144u3M10676q.mo9751K(jSONReaderM10010S1, null, null, 0L);
            if (jSONReaderM10010S1 != null) {
                jSONReaderM10010S1.close();
            }
            return t13;
        } finally {
        }
    }

    /* renamed from: e0 */
    public static <T> T m10476e0(String str, AbstractC4285v2 abstractC4285v2, InterfaceC0040o interfaceC0040o, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            JSONReader.C3837b c3837b = jSONReaderM9991A1.f7643a;
            c3837b.m10175a(interfaceC0040o, featureArr);
            T t11 = (T) c3837b.f7683t.m10676q(abstractC4285v2.m11274d(), (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(t11);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: f */
    public static <T> T m10478f(Object obj, Class<T> cls, JSONWriter.Feature... featureArr) {
        if (obj == null) {
            return null;
        }
        Class<?> cls2 = obj.getClass();
        long j11 = 0;
        boolean z11 = false;
        boolean z12 = false;
        for (JSONWriter.Feature feature : featureArr) {
            j11 |= feature.mask;
            if (feature == JSONWriter.Feature.FieldBased) {
                z11 = true;
            } else if (feature == JSONWriter.Feature.BeanToArray) {
                z12 = true;
            }
        }
        InterfaceC41010o2 interfaceC41010o2M166028i = C3885l.f7874C.m166028i(cls2, cls, z11);
        InterfaceC4144u3 interfaceC4144u3M10676q = C3885l.f7875D.m10676q(cls, z11);
        if ((interfaceC41010o2M166028i instanceof C41018p2) && (interfaceC4144u3M10676q instanceof AbstractC3955d5)) {
            List<AbstractC40927e> listMo9782J = interfaceC41010o2M166028i.mo9782J();
            if (interfaceC4144u3M10676q instanceof C4205z9) {
                HashMap map = new HashMap(listMo9782J.size());
                for (AbstractC40927e abstractC40927e : listMo9782J) {
                    map.put(abstractC40927e.f148900a, abstractC40927e.mo165991a(obj));
                }
                return (T) interfaceC4144u3M10676q.mo9767s(map, j11);
            }
            T t11 = (T) interfaceC4144u3M10676q.mo9750I(j11);
            for (AbstractC40927e abstractC40927e2 : listMo9782J) {
                AbstractC4030k abstractC4030kMo9768u = interfaceC4144u3M10676q.mo9768u(abstractC40927e2.f148900a);
                if (abstractC4030kMo9768u != null) {
                    abstractC4030kMo9768u.mo10691i(t11, m10475e(abstractC40927e2.mo165991a(obj), new JSONWriter.Feature[0]));
                }
            }
            return t11;
        }
        JSONWriter jSONWriterM10212Q0 = JSONWriter.m10212Q0(featureArr);
        try {
            jSONWriterM10212Q0.m10262b(JSONWriter.Feature.WriteClassName);
            interfaceC41010o2M166028i.mo9791m(jSONWriterM10212Q0, obj, null, null, 0L);
            byte[] bArrMo10322v = jSONWriterM10212Q0.mo10322v();
            jSONWriterM10212Q0.close();
            JSONReader jSONReaderM10010S1 = JSONReader.m10010S1(bArrMo10322v, JSONReader.Feature.SupportAutoType, JSONReader.Feature.SupportClassForName);
            if (z12) {
                try {
                    jSONReaderM10010S1.f7643a.m10178d(JSONReader.Feature.SupportArrayToBean);
                } finally {
                }
            }
            T t12 = (T) interfaceC4144u3M10676q.mo9751K(jSONReaderM10010S1, null, null, 0L);
            if (jSONReaderM10010S1 != null) {
                jSONReaderM10010S1.close();
            }
            return t12;
        } finally {
        }
    }

    /* renamed from: f0 */
    public static <T> T m10479f0(String str, AbstractC4285v2 abstractC4285v2, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            JSONReader.C3837b c3837b = jSONReaderM9991A1.f7643a;
            c3837b.m10178d(featureArr);
            T t11 = (T) c3837b.f7683t.m10676q(abstractC4285v2.m11274d(), (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(t11);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: f1 */
    public static String m10480f1(Object obj, JSONWriter.Feature... featureArr) throws Throwable {
        JSONWriter jSONWriter;
        Throwable th2;
        JSONWriter.C3839a c3839a = new JSONWriter.C3839a(C3885l.f7874C, featureArr);
        long j11 = c3839a.f7718k;
        boolean z11 = (JSONWriter.Feature.PrettyFormat.mask & j11) != 0;
        JSONWriter c4209s2 = C4237b0.f8807a == 8 ? new C4209s2(c3839a) : (j11 & JSONWriter.Feature.OptimizedForAscii.mask) != 0 ? new C4229t2(c3839a) : new C3912r2(c3839a);
        if (z11) {
            c4209s2 = new C3908q2(c4209s2);
        }
        if (obj == null) {
            try {
                c4209s2.mo10277g2();
                jSONWriter = c4209s2;
            } catch (Throwable th3) {
                th2 = th3;
                jSONWriter = c4209s2;
                try {
                    jSONWriter.close();
                    throw th2;
                } catch (Throwable th4) {
                    th2.addSuppressed(th4);
                    throw th2;
                }
            }
        } else {
            try {
                c4209s2.m10266c1(obj);
                Class<?> cls = obj.getClass();
                jSONWriter = c4209s2;
                try {
                    c3839a.f7708a.m166028i(cls, cls, (c3839a.f7718k & JSONWriter.Feature.FieldBased.mask) != 0).mo9787c(jSONWriter, obj, null, null, 0L);
                } catch (Throwable th5) {
                    th = th5;
                    th2 = th;
                    jSONWriter.close();
                    throw th2;
                }
            } catch (Throwable th6) {
                th = th6;
                jSONWriter = c4209s2;
                th2 = th;
                jSONWriter.close();
                throw th2;
            }
        }
        String string = jSONWriter.toString();
        jSONWriter.close();
        return string;
    }

    /* renamed from: g */
    public static boolean m10481g(JSONReader.Feature feature) {
        return (C3885l.f7890h & feature.mask) != 0;
    }

    /* renamed from: g0 */
    public static <T> T m10482g0(String str, Class<T> cls) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            JSONReader.C3837b c3837b = jSONReaderM9991A1.f7643a;
            T t11 = (T) c3837b.f7683t.m10676q(cls, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(t11);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: h */
    public static boolean m10484h(JSONWriter.Feature feature) {
        return (C3885l.f7891i & feature.mask) != 0;
    }

    /* renamed from: i0 */
    public static <T> T m10488i0(String str, Class<T> cls, JSONReader.C3837b c3837b) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, c3837b);
        try {
            T t11 = (T) c3837b.f7683t.m10676q(cls, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9758e(jSONReaderM9994D1, null, null, 0L);
            if (jSONReaderM9994D1.f7644b != null) {
                jSONReaderM9994D1.m10041H0(t11);
            }
            if (jSONReaderM9994D1.f7646d != 26 && (jSONReaderM9994D1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9994D1.mo10047K0("input not end"));
            }
            jSONReaderM9994D1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: j0 */
    public static <T> T m10491j0(String str, Class<T> cls, String str2, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            JSONReader.C3837b c3837b = jSONReaderM9991A1.f7643a;
            if (str2 != null && !str2.isEmpty()) {
                c3837b.m10196v(str2);
            }
            c3837b.m10178d(featureArr);
            T t11 = (T) c3837b.f7683t.m10676q(cls, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(t11);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: k0 */
    public static <T> T m10494k0(String str, Class<T> cls, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            JSONReader.C3837b c3837b = jSONReaderM9991A1.f7643a;
            c3837b.m10178d(featureArr);
            T t11 = (T) c3837b.f7683t.m10676q(cls, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(t11);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: l0 */
    public static <T> T m10496l0(String str, Type type) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            T t11 = (T) jSONReaderM9991A1.f7643a.f7683t.m10675p(type).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(t11);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: m0 */
    public static <T> T m10498m0(String str, Type type, InterfaceC0040o interfaceC0040o, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            jSONReaderM9991A1.f7643a.m10175a(interfaceC0040o, featureArr);
            T t11 = (T) jSONReaderM9991A1.m10028B0(type).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(t11);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: o0 */
    public static <T> T m10502o0(String str, Type type, String str2, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            JSONReader.C3837b c3837b = jSONReaderM9991A1.f7643a;
            if (str2 != null && !str2.isEmpty()) {
                c3837b.m10196v(str2);
            }
            c3837b.m10178d(featureArr);
            T t11 = (T) jSONReaderM9991A1.m10028B0(type).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(t11);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: p0 */
    public static <T> T m10504p0(String str, Type type, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            jSONReaderM9991A1.f7643a.m10178d(featureArr);
            T t11 = (T) jSONReaderM9991A1.m10028B0(type).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7644b != null) {
                jSONReaderM9991A1.m10041H0(t11);
            }
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: q */
    public static void m10505q(Class<?> cls, Class<?> cls2) {
        C3885l.f7874C.m166031n(cls, cls2);
        C3885l.m10613q().m10680u(cls, cls2);
    }

    /* renamed from: q0 */
    public static <T> T m10506q0(URL url, Class<T> cls, JSONReader.Feature... featureArr) throws IOException {
        if (url == null) {
            return null;
        }
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                T t11 = (T) m10464a0(inputStreamOpenStream, cls, featureArr);
                if (inputStreamOpenStream == null) {
                    return t11;
                }
                inputStreamOpenStream.close();
                return t11;
            } finally {
            }
        } catch (IOException e11) {
            throw new JSONException("JSON#parseObject cannot parse '" + url + "' to '" + cls + "'", e11);
        }
    }

    /* renamed from: r */
    public static Object m10507r(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            Object objMo9758e = jSONReaderM9991A1.m10028B0(Object.class).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return objMo9758e;
        } finally {
        }
    }

    /* renamed from: r0 */
    public static <T> T m10508r0(URL url, Type type, JSONReader.Feature... featureArr) throws IOException {
        if (url == null) {
            return null;
        }
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                T t11 = (T) m10464a0(inputStreamOpenStream, type, featureArr);
                if (inputStreamOpenStream != null) {
                    inputStreamOpenStream.close();
                }
                return t11;
            } finally {
            }
        } catch (IOException e11) {
            throw new JSONException("parseObject error", e11);
        }
    }

    /* renamed from: s */
    public static Object m10509s(String str, int i11, int i12, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty() || i12 == 0) {
            return null;
        }
        JSONReader jSONReaderM9992B1 = JSONReader.m9992B1(str, i11, i12);
        try {
            jSONReaderM9992B1.f7643a.m10178d(featureArr);
            Object objMo9758e = jSONReaderM9992B1.m10028B0(Object.class).mo9758e(jSONReaderM9992B1, null, null, 0L);
            if (jSONReaderM9992B1.f7646d != 26 && (jSONReaderM9992B1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9992B1.mo10047K0("input not end"));
            }
            jSONReaderM9992B1.close();
            return objMo9758e;
        } finally {
        }
    }

    /* renamed from: t */
    public static Object m10511t(String str, JSONReader.C3837b c3837b) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9994D1 = JSONReader.m9994D1(str, c3837b);
        try {
            Object objMo9758e = jSONReaderM9994D1.m10028B0(Object.class).mo9758e(jSONReaderM9994D1, null, null, 0L);
            if (jSONReaderM9994D1.f7646d != 26 && (jSONReaderM9994D1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9994D1.mo10047K0("input not end"));
            }
            jSONReaderM9994D1.close();
            return objMo9758e;
        } finally {
        }
    }

    /* renamed from: t0 */
    public static <T> T m10512t0(byte[] bArr, int i11, int i12, Type type, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9996F1 = JSONReader.m9996F1(bArr, i11, i12);
        try {
            jSONReaderM9996F1.f7643a.m10178d(featureArr);
            T t11 = (T) jSONReaderM9996F1.m10028B0(type).mo9758e(jSONReaderM9996F1, null, null, 0L);
            if (jSONReaderM9996F1.f7644b != null) {
                jSONReaderM9996F1.m10041H0(t11);
            }
            if (jSONReaderM9996F1.f7646d != 26 && (jSONReaderM9996F1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9996F1.mo10047K0("input not end"));
            }
            jSONReaderM9996F1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: u */
    public static Object m10513u(String str, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM9991A1 = JSONReader.m9991A1(str);
        try {
            jSONReaderM9991A1.f7643a.m10178d(featureArr);
            Object objMo9758e = jSONReaderM9991A1.m10028B0(Object.class).mo9758e(jSONReaderM9991A1, null, null, 0L);
            if (jSONReaderM9991A1.f7646d != 26 && (jSONReaderM9991A1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9991A1.mo10047K0("input not end"));
            }
            jSONReaderM9991A1.close();
            return objMo9758e;
        } finally {
        }
    }

    /* renamed from: u0 */
    public static <T> T m10514u0(byte[] bArr, int i11, int i12, Charset charset, Class<T> cls, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9997G1 = JSONReader.m9997G1(bArr, i11, i12, charset);
        try {
            jSONReaderM9997G1.f7643a.m10178d(featureArr);
            T t11 = (T) jSONReaderM9997G1.m10028B0(cls).mo9758e(jSONReaderM9997G1, null, null, 0L);
            if (jSONReaderM9997G1.f7644b != null) {
                jSONReaderM9997G1.m10041H0(t11);
            }
            if (jSONReaderM9997G1.f7646d != 26 && (jSONReaderM9997G1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9997G1.mo10047K0("input not end"));
            }
            jSONReaderM9997G1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: v */
    public static Object m10515v(byte[] bArr, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            jSONReaderM9995E1.f7643a.m10178d(featureArr);
            Object objMo9758e = jSONReaderM9995E1.m10028B0(Object.class).mo9758e(jSONReaderM9995E1, null, null, 0L);
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return objMo9758e;
        } finally {
        }
    }

    /* renamed from: v0 */
    public static <T> T m10516v0(byte[] bArr, int i11, int i12, Charset charset, Type type) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9997G1 = JSONReader.m9997G1(bArr, i11, i12, charset);
        try {
            T t11 = (T) jSONReaderM9997G1.m10028B0(type).mo9758e(jSONReaderM9997G1, null, null, 0L);
            if (jSONReaderM9997G1.f7644b != null) {
                jSONReaderM9997G1.m10041H0(t11);
            }
            if (jSONReaderM9997G1.f7646d != 26 && (jSONReaderM9997G1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9997G1.mo10047K0("input not end"));
            }
            jSONReaderM9997G1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: w */
    public static Object m10517w(char[] cArr, JSONReader.Feature... featureArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM10000J1 = JSONReader.m10000J1(cArr);
        try {
            jSONReaderM10000J1.f7643a.m10178d(featureArr);
            Object objMo9758e = jSONReaderM10000J1.m10028B0(Object.class).mo9758e(jSONReaderM10000J1, null, null, 0L);
            if (jSONReaderM10000J1.f7646d != 26 && (jSONReaderM10000J1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10000J1.mo10047K0("input not end"));
            }
            jSONReaderM10000J1.close();
            return objMo9758e;
        } finally {
        }
    }

    /* renamed from: w0 */
    public static <T> T m10518w0(byte[] bArr, Class<T> cls) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            T t11 = (T) jSONReaderM9995E1.m10028B0(cls).mo9758e(jSONReaderM9995E1, null, null, 0L);
            if (jSONReaderM9995E1.f7644b != null) {
                jSONReaderM9995E1.m10041H0(t11);
            }
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: x */
    public static JSONArray m10519x(InputStream inputStream, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM10022w1 = JSONReader.m10022w1(inputStream, StandardCharsets.UTF_8);
        try {
            if (jSONReaderM10022w1.mo10139p1()) {
                jSONReaderM10022w1.close();
                return null;
            }
            jSONReaderM10022w1.f7643a.m10178d(featureArr);
            JSONArray jSONArray = new JSONArray();
            jSONReaderM10022w1.m10074W1(jSONArray);
            if (jSONReaderM10022w1.f7644b != null) {
                jSONReaderM10022w1.m10041H0(jSONArray);
            }
            if (jSONReaderM10022w1.f7646d != 26 && (jSONReaderM10022w1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10022w1.mo10047K0("input not end"));
            }
            jSONReaderM10022w1.close();
            return jSONArray;
        } catch (Throwable th2) {
            if (jSONReaderM10022w1 != null) {
                try {
                    jSONReaderM10022w1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: x0 */
    public static <T> T m10520x0(byte[] bArr, Class<T> cls, InterfaceC0040o interfaceC0040o, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            JSONReader.C3837b c3837b = jSONReaderM9995E1.f7643a;
            c3837b.m10175a(interfaceC0040o, featureArr);
            T t11 = (T) c3837b.f7683t.m10676q(cls, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9758e(jSONReaderM9995E1, null, null, 0L);
            if (jSONReaderM9995E1.f7644b != null) {
                jSONReaderM9995E1.m10041H0(t11);
            }
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: y0 */
    public static <T> T m10522y0(byte[] bArr, Class<T> cls, JSONReader.C3837b c3837b) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9999I1 = JSONReader.m9999I1(bArr, c3837b);
        try {
            T t11 = (T) c3837b.f7683t.m10676q(cls, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9758e(jSONReaderM9999I1, null, null, 0L);
            if (jSONReaderM9999I1.f7644b != null) {
                jSONReaderM9999I1.m10041H0(t11);
            }
            if (jSONReaderM9999I1.f7646d != 26 && (jSONReaderM9999I1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9999I1.mo10047K0("input not end"));
            }
            jSONReaderM9999I1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: z0 */
    public static <T> T m10524z0(byte[] bArr, Class<T> cls, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM9995E1 = JSONReader.m9995E1(bArr);
        try {
            jSONReaderM9995E1.f7643a.m10178d(featureArr);
            T t11 = (T) jSONReaderM9995E1.m10028B0(cls).mo9758e(jSONReaderM9995E1, null, null, 0L);
            if (jSONReaderM9995E1.f7644b != null) {
                jSONReaderM9995E1.m10041H0(t11);
            }
            if (jSONReaderM9995E1.f7646d != 26 && (jSONReaderM9995E1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM9995E1.mo10047K0("input not end"));
            }
            jSONReaderM9995E1.close();
            return t11;
        } finally {
        }
    }

    /* renamed from: K0 */
    public static InterfaceC4144u3<?> m10432K0(Type type, InterfaceC4144u3<?> interfaceC4144u3) {
        return C3885l.m10613q().m10681v(type, interfaceC4144u3);
    }

    /* renamed from: L0 */
    public static InterfaceC41010o2<?> m10434L0(Type type, InterfaceC41010o2<?> interfaceC41010o2) {
        return C3885l.m10615s().m166032o(type, interfaceC41010o2);
    }

    /* renamed from: N0 */
    public static boolean m10438N0(InterfaceC33756e interfaceC33756e) {
        return C3885l.m10613q().m10682w(interfaceC33756e);
    }

    /* renamed from: O0 */
    public static boolean m10440O0(InterfaceC33760i interfaceC33760i) {
        return C3885l.m10615s().m166033p(interfaceC33760i);
    }

    /* renamed from: P0 */
    public static InterfaceC4144u3<?> m10442P0(Type type, InterfaceC4144u3<?> interfaceC4144u3) {
        return C3885l.m10613q().m10683x(type, interfaceC4144u3);
    }

    /* renamed from: Q0 */
    public static InterfaceC41010o2<?> m10444Q0(Type type, InterfaceC41010o2<?> interfaceC41010o2) {
        return C3885l.m10615s().m166034q(type, interfaceC41010o2);
    }

    /* renamed from: U0 */
    public static byte[] m10452U0(Object obj) {
        JSONWriter jSONWriterM10216U0 = JSONWriter.m10216U0();
        try {
            if (obj == null) {
                jSONWriterM10216U0.mo10277g2();
            } else {
                jSONWriterM10216U0.m10266c1(obj);
                Class<?> cls = obj.getClass();
                jSONWriterM10216U0.m10293m0(cls, cls).mo9787c(jSONWriterM10216U0, obj, null, null, 0L);
            }
            byte[] bArrMo10322v = jSONWriterM10216U0.mo10322v();
            jSONWriterM10216U0.close();
            return bArrMo10322v;
        } catch (Throwable th2) {
            if (jSONWriterM10216U0 != null) {
                try {
                    jSONWriterM10216U0.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
            throw th2;
        }
    }

    /* renamed from: V0 */
    public static byte[] m10454V0(Object obj, String str, InterfaceC0040o[] interfaceC0040oArr, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM10218W0 = JSONWriter.m10218W0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM10218W0.mo10277g2();
            } else {
                jSONWriterM10218W0.m10266c1(obj);
                if (str != null && !str.isEmpty()) {
                    jSONWriterM10218W0.f7694a.m10342F(str);
                }
                if (interfaceC0040oArr != null && interfaceC0040oArr.length != 0) {
                    jSONWriterM10218W0.f7694a.m10351c(interfaceC0040oArr);
                }
                Class<?> cls = obj.getClass();
                jSONWriterM10218W0.m10293m0(cls, cls).mo9787c(jSONWriterM10218W0, obj, null, null, 0L);
            }
            byte[] bArrMo10322v = jSONWriterM10218W0.mo10322v();
            jSONWriterM10218W0.close();
            return bArrMo10322v;
        } catch (Throwable th2) {
            if (jSONWriterM10218W0 != null) {
                try {
                    jSONWriterM10218W0.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
            throw th2;
        }
    }

    /* renamed from: W0 */
    public static byte[] m10456W0(Object obj, InterfaceC0040o... interfaceC0040oArr) {
        JSONWriter jSONWriterM10216U0 = JSONWriter.m10216U0();
        if (interfaceC0040oArr != null) {
            try {
                if (interfaceC0040oArr.length != 0) {
                    jSONWriterM10216U0.f7694a.m10351c(interfaceC0040oArr);
                }
            } finally {
            }
        }
        if (obj == null) {
            jSONWriterM10216U0.mo10277g2();
        } else {
            jSONWriterM10216U0.m10266c1(obj);
            Class<?> cls = obj.getClass();
            jSONWriterM10216U0.m10293m0(cls, cls).mo9787c(jSONWriterM10216U0, obj, null, null, 0L);
        }
        byte[] bArrMo10322v = jSONWriterM10216U0.mo10322v();
        jSONWriterM10216U0.close();
        return bArrMo10322v;
    }

    /* renamed from: X0 */
    public static byte[] m10458X0(Object obj, InterfaceC0040o[] interfaceC0040oArr, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM10218W0 = JSONWriter.m10218W0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM10218W0.mo10277g2();
            } else {
                jSONWriterM10218W0.m10266c1(obj);
                if (interfaceC0040oArr != null && interfaceC0040oArr.length != 0) {
                    jSONWriterM10218W0.f7694a.m10351c(interfaceC0040oArr);
                }
                Class<?> cls = obj.getClass();
                jSONWriterM10218W0.m10293m0(cls, cls).mo9787c(jSONWriterM10218W0, obj, null, null, 0L);
            }
            byte[] bArrMo10322v = jSONWriterM10218W0.mo10322v();
            jSONWriterM10218W0.close();
            return bArrMo10322v;
        } catch (Throwable th2) {
            if (jSONWriterM10218W0 != null) {
                try {
                    jSONWriterM10218W0.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
            throw th2;
        }
    }

    /* renamed from: Y0 */
    public static byte[] m10460Y0(Object obj, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM10218W0 = JSONWriter.m10218W0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM10218W0.mo10277g2();
            } else {
                jSONWriterM10218W0.m10266c1(obj);
                Class<?> cls = obj.getClass();
                jSONWriterM10218W0.m10293m0(cls, cls).mo9787c(jSONWriterM10218W0, obj, null, null, 0L);
            }
            byte[] bArrMo10322v = jSONWriterM10218W0.mo10322v();
            jSONWriterM10218W0.close();
            return bArrMo10322v;
        } catch (Throwable th2) {
            if (jSONWriterM10218W0 != null) {
                try {
                    jSONWriterM10218W0.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
            throw th2;
        }
    }

    /* renamed from: a1 */
    public static String m10465a1(Object obj, InterfaceC0040o interfaceC0040o, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM10209N0 = JSONWriter.m10209N0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM10209N0.mo10277g2();
            } else {
                jSONWriterM10209N0.m10266c1(obj);
                if (interfaceC0040o != null) {
                    jSONWriterM10209N0.f7694a.m10351c(interfaceC0040o);
                }
                Class<?> cls = obj.getClass();
                jSONWriterM10209N0.m10293m0(cls, cls).mo9787c(jSONWriterM10209N0, obj, null, null, 0L);
            }
            String string = jSONWriterM10209N0.toString();
            jSONWriterM10209N0.close();
            return string;
        } catch (Throwable th2) {
            if (jSONWriterM10209N0 != null) {
                try {
                    jSONWriterM10209N0.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
            throw th2;
        }
    }

    /* renamed from: b0 */
    public static <T> T m10467b0(InputStream inputStream, Charset charset, Type type, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM10022w1 = JSONReader.m10022w1(inputStream, charset);
        try {
            jSONReaderM10022w1.f7643a.m10178d(featureArr);
            T t11 = (T) jSONReaderM10022w1.m10028B0(type).mo9758e(jSONReaderM10022w1, null, null, 0L);
            if (jSONReaderM10022w1.f7644b != null) {
                jSONReaderM10022w1.m10041H0(t11);
            }
            if (jSONReaderM10022w1.f7646d != 26 && (jSONReaderM10022w1.f7643a.f7676m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM10022w1.mo10047K0("input not end"));
            }
            jSONReaderM10022w1.close();
            return t11;
        } catch (Throwable th2) {
            if (jSONReaderM10022w1 != null) {
                try {
                    jSONReaderM10022w1.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[Catch: NumberFormatException -> 0x002a, NullPointerException -> 0x002d, SYNTHETIC, TRY_LEAVE, TryCatch #8 {NullPointerException -> 0x002d, NumberFormatException -> 0x002a, blocks: (B:12:0x0026, B:28:0x0040, B:27:0x003d), top: B:43:0x0004 }] */
    /* renamed from: b1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m10468b1(Object obj, JSONWriter.C3839a c3839a) throws Throwable {
        Throwable th2;
        Throwable th3;
        Class<?> cls;
        try {
            JSONWriter jSONWriterM10207L0 = JSONWriter.m10207L0(c3839a);
            try {
                if (obj == null) {
                    try {
                        jSONWriterM10207L0.mo10277g2();
                    } catch (Throwable th4) {
                        th2 = th4;
                        if (jSONWriterM10207L0 != null) {
                        }
                    }
                } else {
                    try {
                        jSONWriterM10207L0.m10266c1(obj);
                        cls = obj.getClass();
                    } catch (Throwable th5) {
                        th3 = th5;
                        th2 = th3;
                        if (jSONWriterM10207L0 != null) {
                            try {
                                jSONWriterM10207L0.close();
                                throw th2;
                            } catch (Throwable th6) {
                                th2.addSuppressed(th6);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                    try {
                        jSONWriterM10207L0.m10293m0(cls, cls).mo9787c(jSONWriterM10207L0, obj, null, null, 0L);
                    } catch (Throwable th7) {
                        th3 = th7;
                        th2 = th3;
                        if (jSONWriterM10207L0 != null) {
                        }
                    }
                }
                String string = jSONWriterM10207L0.toString();
                jSONWriterM10207L0.close();
                return string;
            } catch (NullPointerException e11) {
                e = e11;
                throw new JSONException("JSON#toJSONString cannot serialize '" + obj + "'", e);
            } catch (NumberFormatException e12) {
                e = e12;
                throw new JSONException("JSON#toJSONString cannot serialize '" + obj + "'", e);
            }
        } catch (NullPointerException | NumberFormatException e13) {
            e = e13;
        }
    }

    /* renamed from: c1 */
    public static String m10471c1(Object obj, String str, InterfaceC0040o[] interfaceC0040oArr, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM10209N0 = JSONWriter.m10209N0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM10209N0.mo10277g2();
            } else {
                jSONWriterM10209N0.m10266c1(obj);
                if (str != null && !str.isEmpty()) {
                    jSONWriterM10209N0.f7694a.m10342F(str);
                }
                if (interfaceC0040oArr != null && interfaceC0040oArr.length != 0) {
                    jSONWriterM10209N0.f7694a.m10351c(interfaceC0040oArr);
                }
                Class<?> cls = obj.getClass();
                jSONWriterM10209N0.m10293m0(cls, cls).mo9787c(jSONWriterM10209N0, obj, null, null, 0L);
            }
            String string = jSONWriterM10209N0.toString();
            jSONWriterM10209N0.close();
            return string;
        } catch (Throwable th2) {
            if (jSONWriterM10209N0 != null) {
                try {
                    jSONWriterM10209N0.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
            throw th2;
        }
    }

    /* renamed from: d1 */
    public static String m10474d1(Object obj, String str, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM10209N0 = JSONWriter.m10209N0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM10209N0.mo10277g2();
            } else {
                jSONWriterM10209N0.m10266c1(obj);
                if (str != null && !str.isEmpty()) {
                    jSONWriterM10209N0.f7694a.m10342F(str);
                }
                Class<?> cls = obj.getClass();
                jSONWriterM10209N0.m10293m0(cls, cls).mo9787c(jSONWriterM10209N0, obj, null, null, 0L);
            }
            String string = jSONWriterM10209N0.toString();
            jSONWriterM10209N0.close();
            return string;
        } catch (Throwable th2) {
            if (jSONWriterM10209N0 != null) {
                try {
                    jSONWriterM10209N0.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
            throw th2;
        }
    }

    /* renamed from: e1 */
    public static String m10477e1(Object obj, InterfaceC0040o[] interfaceC0040oArr, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM10209N0 = JSONWriter.m10209N0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM10209N0.mo10277g2();
            } else {
                jSONWriterM10209N0.m10266c1(obj);
                if (interfaceC0040oArr != null && interfaceC0040oArr.length != 0) {
                    jSONWriterM10209N0.f7694a.m10351c(interfaceC0040oArr);
                }
                Class<?> cls = obj.getClass();
                jSONWriterM10209N0.m10293m0(cls, cls).mo9787c(jSONWriterM10209N0, obj, null, null, 0L);
            }
            String string = jSONWriterM10209N0.toString();
            jSONWriterM10209N0.close();
            return string;
        } catch (Throwable th2) {
            if (jSONWriterM10209N0 != null) {
                try {
                    jSONWriterM10209N0.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
            throw th2;
        }
    }

    /* renamed from: g1 */
    public static <T> T m10483g1(Object obj, Class<T> cls) {
        return (T) m10446R0(cls, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[Catch: Exception -> 0x0041, SYNTHETIC, TRY_LEAVE, TryCatch #5 {Exception -> 0x0041, blocks: (B:21:0x003d, B:35:0x0055, B:34:0x0052, B:30:0x004c), top: B:48:0x0004, inners: #0 }] */
    /* renamed from: h1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m10486h1(OutputStream outputStream, Object obj, String str, InterfaceC0040o[] interfaceC0040oArr, JSONWriter.Feature... featureArr) throws Throwable {
        Object obj2;
        JSONWriter jSONWriterM10218W0;
        Throwable th2;
        try {
            jSONWriterM10218W0 = JSONWriter.m10218W0(featureArr);
        } catch (Exception e11) {
            e = e11;
            obj2 = obj;
        }
        try {
            try {
                if (obj == null) {
                    jSONWriterM10218W0.mo10277g2();
                    obj2 = obj;
                } else {
                    try {
                        jSONWriterM10218W0.m10266c1(obj);
                        if (str != null && !str.isEmpty()) {
                            jSONWriterM10218W0.f7694a.m10342F(str);
                        }
                        if (interfaceC0040oArr != null && interfaceC0040oArr.length != 0) {
                            jSONWriterM10218W0.f7694a.m10351c(interfaceC0040oArr);
                        }
                        Class<?> cls = obj.getClass();
                        obj2 = obj;
                        try {
                            jSONWriterM10218W0.m10293m0(cls, cls).mo9787c(jSONWriterM10218W0, obj2, null, null, 0L);
                        } catch (Throwable th3) {
                            th = th3;
                            th2 = th;
                            if (jSONWriterM10218W0 == null) {
                                try {
                                    jSONWriterM10218W0.close();
                                    throw th2;
                                } catch (Throwable th4) {
                                    th2.addSuppressed(th4);
                                    throw th2;
                                }
                            }
                            throw th2;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        obj2 = obj;
                        th2 = th;
                        if (jSONWriterM10218W0 == null) {
                        }
                    }
                }
                int iMo10285j = jSONWriterM10218W0.mo10285j(outputStream);
                jSONWriterM10218W0.close();
                return iMo10285j;
            } catch (Throwable th6) {
                th2 = th6;
                obj2 = obj;
            }
        } catch (Exception e12) {
            e = e12;
            throw new JSONException("JSON#writeTo cannot serialize '" + obj2 + "' to 'OutputStream'", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[Catch: Exception -> 0x0034, SYNTHETIC, TRY_LEAVE, TryCatch #5 {Exception -> 0x0034, blocks: (B:17:0x0030, B:31:0x0048, B:30:0x0045, B:26:0x003f), top: B:44:0x0004, inners: #0 }] */
    /* renamed from: i1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m10489i1(OutputStream outputStream, Object obj, InterfaceC0040o[] interfaceC0040oArr, JSONWriter.Feature... featureArr) throws Throwable {
        Object obj2;
        JSONWriter jSONWriterM10218W0;
        Throwable th2;
        try {
            jSONWriterM10218W0 = JSONWriter.m10218W0(featureArr);
        } catch (Exception e11) {
            e = e11;
            obj2 = obj;
        }
        try {
            try {
                if (obj == null) {
                    jSONWriterM10218W0.mo10277g2();
                    obj2 = obj;
                } else {
                    try {
                        jSONWriterM10218W0.m10266c1(obj);
                        if (interfaceC0040oArr != null && interfaceC0040oArr.length != 0) {
                            jSONWriterM10218W0.f7694a.m10351c(interfaceC0040oArr);
                        }
                        Class<?> cls = obj.getClass();
                        obj2 = obj;
                        try {
                            jSONWriterM10218W0.m10293m0(cls, cls).mo9787c(jSONWriterM10218W0, obj2, null, null, 0L);
                        } catch (Throwable th3) {
                            th = th3;
                            th2 = th;
                            if (jSONWriterM10218W0 == null) {
                                try {
                                    jSONWriterM10218W0.close();
                                    throw th2;
                                } catch (Throwable th4) {
                                    th2.addSuppressed(th4);
                                    throw th2;
                                }
                            }
                            throw th2;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        obj2 = obj;
                        th2 = th;
                        if (jSONWriterM10218W0 == null) {
                        }
                    }
                }
                int iMo10285j = jSONWriterM10218W0.mo10285j(outputStream);
                jSONWriterM10218W0.close();
                return iMo10285j;
            } catch (Throwable th6) {
                th2 = th6;
                obj2 = obj;
            }
        } catch (Exception e12) {
            e = e12;
            throw new JSONException("JSON#writeTo cannot serialize '" + obj2 + "' to 'OutputStream'", e);
        }
    }

    /* renamed from: j1 */
    public static int m10492j1(OutputStream outputStream, Object obj, JSONWriter.Feature... featureArr) {
        try {
            JSONWriter jSONWriterM10218W0 = JSONWriter.m10218W0(featureArr);
            try {
                if (obj == null) {
                    jSONWriterM10218W0.mo10277g2();
                } else {
                    jSONWriterM10218W0.m10266c1(obj);
                    Class<?> cls = obj.getClass();
                    jSONWriterM10218W0.m10293m0(cls, cls).mo9787c(jSONWriterM10218W0, obj, null, null, 0L);
                }
                int iMo10285j = jSONWriterM10218W0.mo10285j(outputStream);
                jSONWriterM10218W0.close();
                return iMo10285j;
            } finally {
            }
        } catch (Exception e11) {
            throw new JSONException(e11.getMessage(), e11);
        }
    }
}
