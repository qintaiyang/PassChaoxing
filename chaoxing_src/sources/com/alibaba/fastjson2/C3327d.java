package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC3429d5;
import com.alibaba.fastjson2.reader.AbstractC3504k;
import com.alibaba.fastjson2.reader.C3679z9;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3745s0;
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
import p233i1.InterfaceC6012e;
import p233i1.InterfaceC6016i;
import p379w1.AbstractC7494e;
import p379w1.C7484c7;
import p379w1.C7585p2;
import p379w1.InterfaceC7577o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final /* synthetic */ class C3327d {
    /* renamed from: B */
    public static JSONArray m7131B(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            if (jSONReaderM6713E1.mo6857p1()) {
                jSONReaderM6713E1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            jSONReaderM6713E1.m6792W1(jSONArray);
            if (jSONReaderM6713E1.f5917b != null) {
                jSONReaderM6713E1.m6759H0(jSONArray);
            }
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return jSONArray;
        } catch (Throwable th) {
            if (jSONReaderM6713E1 != null) {
                try {
                    jSONReaderM6713E1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: C */
    public static JSONArray m7133C(byte[] bArr, int i9, int i10, Charset charset) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6715G1 = JSONReader.m6715G1(bArr, i9, i10, charset);
        try {
            if (jSONReaderM6715G1.mo6857p1()) {
                jSONReaderM6715G1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            jSONReaderM6715G1.m6792W1(jSONArray);
            if (jSONReaderM6715G1.f5917b != null) {
                jSONReaderM6715G1.m6759H0(jSONArray);
            }
            if (jSONReaderM6715G1.f5919d != 26 && (jSONReaderM6715G1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6715G1.mo6765K0("input not end"));
            }
            jSONReaderM6715G1.close();
            return jSONArray;
        } catch (Throwable th) {
            if (jSONReaderM6715G1 != null) {
                try {
                    jSONReaderM6715G1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: D */
    public static JSONArray m7135D(char[] cArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6718J1 = JSONReader.m6718J1(cArr);
        try {
            if (jSONReaderM6718J1.mo6857p1()) {
                jSONReaderM6718J1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            jSONReaderM6718J1.m6792W1(jSONArray);
            if (jSONReaderM6718J1.f5917b != null) {
                jSONReaderM6718J1.m6759H0(jSONArray);
            }
            if (jSONReaderM6718J1.f5919d != 26 && (jSONReaderM6718J1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6718J1.mo6765K0("input not end"));
            }
            jSONReaderM6718J1.close();
            return jSONArray;
        } catch (Throwable th) {
            if (jSONReaderM6718J1 != null) {
                try {
                    jSONReaderM6718J1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: G */
    public static <T> List<T> m7141G(String str, Type[] typeArr, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(typeArr.length);
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            if (jSONReaderM6709A1.mo6857p1()) {
                jSONReaderM6709A1.close();
                return null;
            }
            jSONReaderM6709A1.f5916a.m6896d(featureArr);
            jSONReaderM6709A1.mo6859p3();
            for (Type type : typeArr) {
                arrayList.add(jSONReaderM6709A1.mo6786U1(type));
            }
            jSONReaderM6709A1.m6848n0();
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(arrayList);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return arrayList;
        } catch (Throwable th) {
            if (jSONReaderM6709A1 != null) {
                try {
                    jSONReaderM6709A1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: L */
    public static JSONObject m7151L(InputStream inputStream, Charset charset) {
        if (inputStream == null) {
            return null;
        }
        JSONReader jSONReaderM6740w1 = JSONReader.m6740w1(inputStream, charset);
        try {
            if (jSONReaderM6740w1.mo6857p1()) {
                jSONReaderM6740w1.close();
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6740w1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6740w1.f5917b != null) {
                jSONReaderM6740w1.m6759H0(jSONObject);
            }
            if (jSONReaderM6740w1.f5919d != 26 && (jSONReaderM6740w1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6740w1.mo6765K0("input not end"));
            }
            jSONReaderM6740w1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6740w1 != null) {
                try {
                    jSONReaderM6740w1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: M */
    public static JSONObject m7153M(InputStream inputStream, JSONReader.Feature... featureArr) {
        if (inputStream == null) {
            return null;
        }
        JSONReader jSONReaderM6740w1 = JSONReader.m6740w1(inputStream, StandardCharsets.UTF_8);
        try {
            if (jSONReaderM6740w1.m6773O0()) {
                jSONReaderM6740w1.close();
                return null;
            }
            jSONReaderM6740w1.f5916a.m6896d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6740w1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6740w1.f5917b != null) {
                jSONReaderM6740w1.m6759H0(jSONObject);
            }
            if (jSONReaderM6740w1.f5919d != 26 && (jSONReaderM6740w1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6740w1.mo6765K0("input not end"));
            }
            jSONReaderM6740w1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6740w1 != null) {
                try {
                    jSONReaderM6740w1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: N */
    public static JSONObject m7155N(Reader reader, JSONReader.Feature... featureArr) {
        if (reader == null) {
            return null;
        }
        JSONReader jSONReaderM6742y1 = JSONReader.m6742y1(reader);
        try {
            if (jSONReaderM6742y1.m6773O0()) {
                jSONReaderM6742y1.close();
                return null;
            }
            jSONReaderM6742y1.f5916a.m6896d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6742y1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6742y1.f5917b != null) {
                jSONReaderM6742y1.m6759H0(jSONObject);
            }
            if (jSONReaderM6742y1.f5919d != 26 && (jSONReaderM6742y1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6742y1.mo6765K0("input not end"));
            }
            jSONReaderM6742y1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6742y1 != null) {
                try {
                    jSONReaderM6742y1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: O */
    public static JSONObject m7157O(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            if (jSONReaderM6709A1.mo6857p1()) {
                jSONReaderM6709A1.close();
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6709A1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(jSONObject);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6709A1 != null) {
                try {
                    jSONReaderM6709A1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: P */
    public static JSONObject m7159P(String str, int i9, int i10, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty() || i10 == 0) {
            return null;
        }
        JSONReader jSONReaderM6710B1 = JSONReader.m6710B1(str, i9, i10);
        try {
            if (jSONReaderM6710B1.mo6857p1()) {
                jSONReaderM6710B1.close();
                return null;
            }
            jSONReaderM6710B1.f5916a.m6896d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6710B1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6710B1.f5917b != null) {
                jSONReaderM6710B1.m6759H0(jSONObject);
            }
            if (jSONReaderM6710B1.f5919d != 26 && (jSONReaderM6710B1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6710B1.mo6765K0("input not end"));
            }
            jSONReaderM6710B1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6710B1 != null) {
                try {
                    jSONReaderM6710B1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: Q */
    public static JSONObject m7161Q(String str, JSONReader.C3311b c3311b) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, c3311b);
        try {
            if (jSONReaderM6712D1.mo6857p1()) {
                jSONReaderM6712D1.close();
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6712D1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6712D1.f5917b != null) {
                jSONReaderM6712D1.m6759H0(jSONObject);
            }
            if (jSONReaderM6712D1.f5919d != 26 && (jSONReaderM6712D1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6712D1.mo6765K0("input not end"));
            }
            jSONReaderM6712D1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6712D1 != null) {
                try {
                    jSONReaderM6712D1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: R */
    public static JSONObject m7163R(String str, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            if (jSONReaderM6709A1.mo6857p1()) {
                jSONReaderM6709A1.close();
                return null;
            }
            jSONReaderM6709A1.f5916a.m6896d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6709A1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(jSONObject);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6709A1 != null) {
                try {
                    jSONReaderM6709A1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: S0 */
    public static Object m7166S0(Object obj) {
        return m7168T0(obj, new JSONWriter.Feature[0]);
    }

    /* renamed from: T */
    public static JSONObject m7167T(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            if (jSONReaderM6713E1.mo6857p1()) {
                jSONReaderM6713E1.close();
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6713E1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6713E1.f5917b != null) {
                jSONReaderM6713E1.m6759H0(jSONObject);
            }
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6713E1 != null) {
                try {
                    jSONReaderM6713E1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: U */
    public static JSONObject m7169U(byte[] bArr, int i9, int i10, Charset charset, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0 || i10 == 0) {
            return null;
        }
        JSONReader jSONReaderM6715G1 = JSONReader.m6715G1(bArr, i9, i10, charset);
        try {
            if (jSONReaderM6715G1.mo6857p1()) {
                jSONReaderM6715G1.close();
                return null;
            }
            jSONReaderM6715G1.f5916a.m6896d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6715G1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6715G1.f5917b != null) {
                jSONReaderM6715G1.m6759H0(jSONObject);
            }
            if (jSONReaderM6715G1.f5919d != 26 && (jSONReaderM6715G1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6715G1.mo6765K0("input not end"));
            }
            jSONReaderM6715G1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6715G1 != null) {
                try {
                    jSONReaderM6715G1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: V */
    public static JSONObject m7171V(byte[] bArr, int i9, int i10, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0 || i10 == 0) {
            return null;
        }
        JSONReader jSONReaderM6714F1 = JSONReader.m6714F1(bArr, i9, i10);
        try {
            if (jSONReaderM6714F1.mo6857p1()) {
                jSONReaderM6714F1.close();
                return null;
            }
            jSONReaderM6714F1.f5916a.m6896d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6714F1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6714F1.f5917b != null) {
                jSONReaderM6714F1.m6759H0(jSONObject);
            }
            if (jSONReaderM6714F1.f5919d != 26 && (jSONReaderM6714F1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6714F1.mo6765K0("input not end"));
            }
            jSONReaderM6714F1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6714F1 != null) {
                try {
                    jSONReaderM6714F1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: W */
    public static JSONObject m7173W(byte[] bArr, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            if (jSONReaderM6713E1.mo6857p1()) {
                jSONReaderM6713E1.close();
                return null;
            }
            jSONReaderM6713E1.f5916a.m6896d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6713E1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6713E1.f5917b != null) {
                jSONReaderM6713E1.m6759H0(jSONObject);
            }
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6713E1 != null) {
                try {
                    jSONReaderM6713E1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: X */
    public static JSONObject m7175X(char[] cArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6718J1 = JSONReader.m6718J1(cArr);
        try {
            if (jSONReaderM6718J1.mo6857p1()) {
                jSONReaderM6718J1.close();
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6718J1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6718J1.f5917b != null) {
                jSONReaderM6718J1.m6759H0(jSONObject);
            }
            if (jSONReaderM6718J1.f5919d != 26 && (jSONReaderM6718J1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6718J1.mo6765K0("input not end"));
            }
            jSONReaderM6718J1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6718J1 != null) {
                try {
                    jSONReaderM6718J1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: Y */
    public static JSONObject m7177Y(char[] cArr, int i9, int i10, JSONReader.Feature... featureArr) {
        if (cArr == null || cArr.length == 0 || i10 == 0) {
            return null;
        }
        JSONReader jSONReaderM6719K1 = JSONReader.m6719K1(cArr, i9, i10);
        try {
            if (jSONReaderM6719K1.mo6857p1()) {
                jSONReaderM6719K1.close();
                return null;
            }
            jSONReaderM6719K1.f5916a.m6896d(featureArr);
            JSONObject jSONObject = new JSONObject();
            jSONReaderM6719K1.m6795X1(jSONObject, 0L);
            if (jSONReaderM6719K1.f5917b != null) {
                jSONReaderM6719K1.m6759H0(jSONObject);
            }
            if (jSONReaderM6719K1.f5919d != 26 && (jSONReaderM6719K1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6719K1.mo6765K0("input not end"));
            }
            jSONReaderM6719K1.close();
            return jSONObject;
        } catch (Throwable th) {
            if (jSONReaderM6719K1 != null) {
                try {
                    jSONReaderM6719K1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: a0 */
    public static <T> T m7182a0(InputStream inputStream, Type type, JSONReader.Feature... featureArr) {
        if (inputStream == null) {
            return null;
        }
        JSONReader jSONReaderM6740w1 = JSONReader.m6740w1(inputStream, StandardCharsets.UTF_8);
        try {
            if (jSONReaderM6740w1.m6773O0()) {
                jSONReaderM6740w1.close();
                return null;
            }
            jSONReaderM6740w1.f5916a.m6896d(featureArr);
            T t9 = (T) jSONReaderM6740w1.m6746B0(type).mo6470e(jSONReaderM6740w1, null, null, 0L);
            if (jSONReaderM6740w1.f5917b != null) {
                jSONReaderM6740w1.m6759H0(t9);
            }
            if (jSONReaderM6740w1.f5919d != 26 && (jSONReaderM6740w1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6740w1.mo6765K0("input not end"));
            }
            jSONReaderM6740w1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: c */
    public static void m7187c(JSONReader.Feature... featureArr) {
        for (JSONReader.Feature feature : featureArr) {
            if (feature == JSONReader.Feature.SupportAutoType) {
                throw new JSONException("not support config global autotype support");
            }
            C3359l.f6163h |= feature.mask;
        }
    }

    /* renamed from: c0 */
    public static <T> T m7188c0(Reader reader, Type type, JSONReader.Feature... featureArr) {
        if (reader == null) {
            return null;
        }
        JSONReader jSONReaderM6742y1 = JSONReader.m6742y1(reader);
        try {
            if (jSONReaderM6742y1.m6773O0()) {
                jSONReaderM6742y1.close();
                return null;
            }
            jSONReaderM6742y1.f5916a.m6896d(featureArr);
            T t9 = (T) jSONReaderM6742y1.m6746B0(type).mo6470e(jSONReaderM6742y1, null, null, 0L);
            if (jSONReaderM6742y1.f5917b != null) {
                jSONReaderM6742y1.m6759H0(t9);
            }
            if (jSONReaderM6742y1.f5919d != 26 && (jSONReaderM6742y1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6742y1.mo6765K0("input not end"));
            }
            jSONReaderM6742y1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: d */
    public static void m7190d(JSONWriter.Feature... featureArr) {
        for (JSONWriter.Feature feature : featureArr) {
            C3359l.f6164i |= feature.mask;
        }
    }

    /* renamed from: h0 */
    public static <T> T m7203h0(String str, Class<T> cls, a1.o oVar, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            if (jSONReaderM6709A1.mo6857p1()) {
                jSONReaderM6709A1.close();
                return null;
            }
            JSONReader.C3311b c3311b = jSONReaderM6709A1.f5916a;
            c3311b.m6893a(oVar, featureArr);
            T t9 = (T) c3311b.f5956t.m7394q(cls, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(t9);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return t9;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m7205i(String str) {
        boolean z9;
        if (str != null && !str.isEmpty()) {
            try {
                JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
                try {
                    jSONReaderM6709A1.mo6855o3();
                    if (jSONReaderM6709A1.m6773O0()) {
                        z9 = !jSONReaderM6709A1.f5920e;
                    }
                    jSONReaderM6709A1.close();
                    return z9;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: j */
    public static boolean m7208j(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
                try {
                    jSONReaderM6713E1.mo6855o3();
                    boolean zM6773O0 = jSONReaderM6713E1.m6773O0();
                    jSONReaderM6713E1.close();
                    return zM6773O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: k */
    public static boolean m7211k(byte[] bArr, int i9, int i10, Charset charset) {
        if (bArr != null && bArr.length != 0) {
            try {
                JSONReader jSONReaderM6715G1 = JSONReader.m6715G1(bArr, i9, i10, charset);
                try {
                    jSONReaderM6715G1.mo6855o3();
                    boolean zM6773O0 = jSONReaderM6715G1.m6773O0();
                    jSONReaderM6715G1.close();
                    return zM6773O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: l */
    public static boolean m7213l(char[] cArr) {
        if (cArr != null && cArr.length != 0) {
            try {
                JSONReader jSONReaderM6718J1 = JSONReader.m6718J1(cArr);
                try {
                    jSONReaderM6718J1.mo6855o3();
                    boolean zM6773O0 = jSONReaderM6718J1.m6773O0();
                    jSONReaderM6718J1.close();
                    return zM6773O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: m */
    public static boolean m7215m(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
                try {
                    if (!jSONReaderM6709A1.mo6767L0()) {
                        jSONReaderM6709A1.close();
                        return false;
                    }
                    jSONReaderM6709A1.mo6855o3();
                    boolean zM6773O0 = jSONReaderM6709A1.m6773O0();
                    jSONReaderM6709A1.close();
                    return zM6773O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: n */
    public static boolean m7217n(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
                try {
                    if (!jSONReaderM6713E1.mo6767L0()) {
                        jSONReaderM6713E1.close();
                        return false;
                    }
                    jSONReaderM6713E1.mo6855o3();
                    boolean zM6773O0 = jSONReaderM6713E1.m6773O0();
                    jSONReaderM6713E1.close();
                    return zM6773O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: n0 */
    public static <T> T m7218n0(String str, Type type, String str2, a1.o[] oVarArr, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            if (jSONReaderM6709A1.mo6857p1()) {
                jSONReaderM6709A1.close();
                return null;
            }
            JSONReader.C3311b c3311b = jSONReaderM6709A1.f5916a;
            c3311b.m6914v(str2);
            c3311b.m6895c(oVarArr, featureArr);
            T t9 = (T) c3311b.f5956t.m7394q(type, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(t9);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: o */
    public static boolean m7219o(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
                try {
                    if (!jSONReaderM6709A1.mo6794X0()) {
                        jSONReaderM6709A1.close();
                        return false;
                    }
                    jSONReaderM6709A1.mo6855o3();
                    boolean zM6773O0 = jSONReaderM6709A1.m6773O0();
                    jSONReaderM6709A1.close();
                    return zM6773O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: p */
    public static boolean m7221p(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
                try {
                    if (!jSONReaderM6713E1.mo6794X0()) {
                        jSONReaderM6713E1.close();
                        return false;
                    }
                    jSONReaderM6713E1.mo6855o3();
                    boolean zM6773O0 = jSONReaderM6713E1.m6773O0();
                    jSONReaderM6713E1.close();
                    return zM6773O0;
                } finally {
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    /* renamed from: s0 */
    public static <T> T m7228s0(URL url, Function<JSONObject, T> function, JSONReader.Feature... featureArr) throws IOException {
        if (url == null) {
            return null;
        }
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                JSONObject jSONObjectM7153M = m7153M(inputStreamOpenStream, featureArr);
                if (jSONObjectM7153M == null) {
                    if (inputStreamOpenStream == null) {
                        return null;
                    }
                    inputStreamOpenStream.close();
                    return null;
                }
                T t9 = (T) function.apply(jSONObjectM7153M);
                if (inputStreamOpenStream != null) {
                    inputStreamOpenStream.close();
                }
                return t9;
            } finally {
            }
        } catch (IOException e10) {
            throw new JSONException("JSON#parseObject cannot parse '" + url + "'", e10);
        }
    }

    /* renamed from: y */
    public static JSONArray m7239y(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            if (jSONReaderM6709A1.mo6857p1()) {
                jSONReaderM6709A1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            jSONReaderM6709A1.m6792W1(jSONArray);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(jSONArray);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return jSONArray;
        } catch (Throwable th) {
            if (jSONReaderM6709A1 != null) {
                try {
                    jSONReaderM6709A1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: z */
    public static JSONArray m7241z(String str, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            jSONReaderM6709A1.f5916a.m6896d(featureArr);
            if (jSONReaderM6709A1.mo6857p1()) {
                jSONReaderM6709A1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            jSONReaderM6709A1.m6792W1(jSONArray);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(jSONArray);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return jSONArray;
        } catch (Throwable th) {
            if (jSONReaderM6709A1 != null) {
                try {
                    jSONReaderM6709A1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: A */
    public static JSONArray m7129A(URL url, JSONReader.Feature... featureArr) throws IOException {
        if (url == null) {
            return null;
        }
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                JSONArray jSONArrayM7237x = m7237x(inputStreamOpenStream, featureArr);
                if (inputStreamOpenStream == null) {
                    return jSONArrayM7237x;
                }
                inputStreamOpenStream.close();
                return jSONArrayM7237x;
            } finally {
            }
        } catch (IOException e10) {
            throw new JSONException("JSON#parseArray cannot parse '" + url + "' to '" + JSONArray.class + "'", e10);
        }
    }

    /* renamed from: A0 */
    public static <T> T m7130A0(byte[] bArr, Type type) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        T t9 = (T) jSONReaderM6713E1.m6746B0(type).mo6470e(jSONReaderM6713E1, null, null, 0L);
        if (jSONReaderM6713E1.f5917b != null) {
            jSONReaderM6713E1.m6759H0(t9);
        }
        if (jSONReaderM6713E1.f5919d == 26 || (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) != 0) {
            return t9;
        }
        throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
    }

    /* renamed from: B0 */
    public static <T> T m7132B0(byte[] bArr, Type type, a1.o oVar, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            jSONReaderM6713E1.f5916a.m6893a(oVar, featureArr);
            T t9 = (T) jSONReaderM6713E1.m6746B0(type).mo6470e(jSONReaderM6713E1, null, null, 0L);
            if (jSONReaderM6713E1.f5917b != null) {
                jSONReaderM6713E1.m6759H0(t9);
            }
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: C0 */
    public static <T> T m7134C0(byte[] bArr, Type type, String str, a1.o[] oVarArr, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            JSONReader.C3311b c3311b = jSONReaderM6713E1.f5916a;
            c3311b.m6914v(str);
            c3311b.m6895c(oVarArr, featureArr);
            T t9 = (T) c3311b.f5956t.m7394q(type, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6470e(jSONReaderM6713E1, null, null, 0L);
            if (jSONReaderM6713E1.f5917b != null) {
                jSONReaderM6713E1.m6759H0(t9);
            }
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: D0 */
    public static <T> T m7136D0(byte[] bArr, Type type, String str, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            JSONReader.C3311b c3311b = jSONReaderM6713E1.f5916a;
            if (str != null && !str.isEmpty()) {
                c3311b.m6914v(str);
            }
            c3311b.m6896d(featureArr);
            T t9 = (T) jSONReaderM6713E1.m6746B0(type).mo6470e(jSONReaderM6713E1, null, null, 0L);
            if (jSONReaderM6713E1.f5917b != null) {
                jSONReaderM6713E1.m6759H0(t9);
            }
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: E */
    public static <T> List<T> m7137E(String str, Class<T> cls, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            jSONReaderM6709A1.f5916a.m6896d(featureArr);
            List<T> listMo6809b2 = jSONReaderM6709A1.mo6809b2(cls);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(listMo6809b2);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return listMo6809b2;
        } catch (Throwable th) {
            if (jSONReaderM6709A1 != null) {
                try {
                    jSONReaderM6709A1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: E0 */
    public static <T> T m7138E0(byte[] bArr, Type type, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            jSONReaderM6713E1.f5916a.m6896d(featureArr);
            T t9 = (T) jSONReaderM6713E1.m6746B0(type).mo6470e(jSONReaderM6713E1, null, null, 0L);
            if (jSONReaderM6713E1.f5917b != null) {
                jSONReaderM6713E1.m6759H0(t9);
            }
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: F */
    public static <T> List<T> m7139F(String str, Type type, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            jSONReaderM6709A1.f5916a.m6896d(featureArr);
            List<T> listMo6809b2 = jSONReaderM6709A1.mo6809b2(type);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(listMo6809b2);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return listMo6809b2;
        } catch (Throwable th) {
            if (jSONReaderM6709A1 != null) {
                try {
                    jSONReaderM6709A1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: F0 */
    public static <T> T m7140F0(char[] cArr, int i9, int i10, Type type, JSONReader.Feature... featureArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6719K1 = JSONReader.m6719K1(cArr, i9, i10);
        try {
            jSONReaderM6719K1.f5916a.m6896d(featureArr);
            T t9 = (T) jSONReaderM6719K1.m6746B0(type).mo6470e(jSONReaderM6719K1, null, null, 0L);
            if (jSONReaderM6719K1.f5917b != null) {
                jSONReaderM6719K1.m6759H0(t9);
            }
            if (jSONReaderM6719K1.f5919d != 26 && (jSONReaderM6719K1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6719K1.mo6765K0("input not end"));
            }
            jSONReaderM6719K1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: G0 */
    public static <T> T m7142G0(char[] cArr, Class<T> cls) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6718J1 = JSONReader.m6718J1(cArr);
        try {
            T t9 = (T) jSONReaderM6718J1.m6746B0(cls).mo6470e(jSONReaderM6718J1, null, null, 0L);
            if (jSONReaderM6718J1.f5917b != null) {
                jSONReaderM6718J1.m6759H0(t9);
            }
            if (jSONReaderM6718J1.f5919d != 26 && (jSONReaderM6718J1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6718J1.mo6765K0("input not end"));
            }
            jSONReaderM6718J1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: H */
    public static <T> List<T> m7143H(byte[] bArr, int i9, int i10, Charset charset, Class<T> cls, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6715G1 = JSONReader.m6715G1(bArr, i9, i10, charset);
        try {
            jSONReaderM6715G1.f5916a.m6896d(featureArr);
            List<T> listMo6809b2 = jSONReaderM6715G1.mo6809b2(cls);
            if (jSONReaderM6715G1.f5917b != null) {
                jSONReaderM6715G1.m6759H0(listMo6809b2);
            }
            if (jSONReaderM6715G1.f5919d != 26 && (jSONReaderM6715G1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6715G1.mo6765K0("input not end"));
            }
            jSONReaderM6715G1.close();
            return listMo6809b2;
        } catch (Throwable th) {
            if (jSONReaderM6715G1 != null) {
                try {
                    jSONReaderM6715G1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: H0 */
    public static <T> void m7144H0(InputStream inputStream, Type type, Consumer<T> consumer, JSONReader.Feature... featureArr) throws Throwable {
        m7146I0(inputStream, StandardCharsets.UTF_8, '\n', type, consumer, featureArr);
    }

    /* renamed from: I */
    public static <T> List<T> m7145I(byte[] bArr, Class<T> cls, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            jSONReaderM6713E1.f5916a.m6896d(featureArr);
            List<T> listMo6809b2 = jSONReaderM6713E1.mo6809b2(cls);
            if (jSONReaderM6713E1.f5917b != null) {
                jSONReaderM6713E1.m6759H0(listMo6809b2);
            }
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return listMo6809b2;
        } catch (Throwable th) {
            if (jSONReaderM6713E1 != null) {
                try {
                    jSONReaderM6713E1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: I0 */
    public static <T> void m7146I0(InputStream inputStream, Charset charset, char c10, Type type, Consumer<T> consumer, JSONReader.Feature... featureArr) throws Throwable {
        byte[] bArr;
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        byte[] bArrM7316b = C3359l.m7316b(iIdentityHashCode);
        InterfaceC3618u3 interfaceC3618u3M6746B0 = null;
        int length = 0;
        while (true) {
            int i9 = 0;
            while (true) {
                try {
                    try {
                        int i10 = inputStream.read(bArrM7316b, length, bArrM7316b.length - length);
                        if (i10 == -1) {
                            C3359l.m7336v(iIdentityHashCode, bArrM7316b);
                            return;
                        }
                        int i11 = i10 + length;
                        boolean z9 = false;
                        while (length < i11) {
                            try {
                                if (bArrM7316b[length] == c10) {
                                    JSONReader jSONReaderM6715G1 = JSONReader.m6715G1(bArrM7316b, i9, length - i9, charset);
                                    jSONReaderM6715G1.f5916a.m6896d(featureArr);
                                    if (interfaceC3618u3M6746B0 == null) {
                                        interfaceC3618u3M6746B0 = jSONReaderM6715G1.m6746B0(type);
                                    }
                                    InterfaceC3618u3 interfaceC3618u3 = interfaceC3618u3M6746B0;
                                    Object objMo6470e = interfaceC3618u3.mo6470e(jSONReaderM6715G1, null, null, 0L);
                                    if (jSONReaderM6715G1.f5917b != null) {
                                        jSONReaderM6715G1.m6759H0(objMo6470e);
                                    }
                                    if (jSONReaderM6715G1.f5919d != 26) {
                                        bArr = bArrM7316b;
                                        try {
                                            if ((JSONReader.Feature.IgnoreCheckClose.mask & jSONReaderM6715G1.f5916a.f5949m) == 0) {
                                                throw new JSONException(jSONReaderM6715G1.mo6765K0("input not end"));
                                            }
                                        } catch (IOException e10) {
                                            e = e10;
                                            bArrM7316b = bArr;
                                            throw new JSONException("JSON#parseObject cannot parse the 'InputStream' to '" + type + "'", e);
                                        } catch (Throwable th) {
                                            th = th;
                                            bArrM7316b = bArr;
                                            C3359l.m7336v(iIdentityHashCode, bArrM7316b);
                                            throw th;
                                        }
                                    } else {
                                        bArr = bArrM7316b;
                                    }
                                    consumer.accept(objMo6470e);
                                    i9 = length + 1;
                                    interfaceC3618u3M6746B0 = interfaceC3618u3;
                                    z9 = true;
                                } else {
                                    bArr = bArrM7316b;
                                }
                                length++;
                                bArrM7316b = bArr;
                            } catch (IOException e11) {
                                e = e11;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        if (i11 == bArrM7316b.length) {
                            if (z9) {
                                break;
                            } else {
                                bArrM7316b = Arrays.copyOf(bArrM7316b, bArrM7316b.length + 8192);
                            }
                        }
                        length = i11;
                    } catch (IOException e12) {
                        e = e12;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            length = bArrM7316b.length - i9;
            System.arraycopy(bArrM7316b, i9, bArrM7316b, 0, length);
        }
    }

    /* renamed from: J */
    public static <T> List<T> m7147J(byte[] bArr, Type type, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            jSONReaderM6713E1.f5916a.m6896d(featureArr);
            List<T> listMo6809b2 = jSONReaderM6713E1.mo6809b2(type);
            if (jSONReaderM6713E1.f5917b != null) {
                jSONReaderM6713E1.m6759H0(listMo6809b2);
            }
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return listMo6809b2;
        } catch (Throwable th) {
            if (jSONReaderM6713E1 != null) {
                try {
                    jSONReaderM6713E1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: J0 */
    public static <T> void m7148J0(Reader reader, char c10, Type type, Consumer<T> consumer) {
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        char[] cArrM7317c = C3359l.m7317c(iIdentityHashCode);
        InterfaceC3618u3 interfaceC3618u3M6746B0 = null;
        int length = 0;
        while (true) {
            int i9 = 0;
            while (true) {
                try {
                    try {
                        int i10 = reader.read(cArrM7317c, length, cArrM7317c.length - length);
                        if (i10 == -1) {
                            C3359l.m7337w(iIdentityHashCode, cArrM7317c);
                            return;
                        }
                        int i11 = i10 + length;
                        boolean z9 = false;
                        while (length < i11) {
                            if (cArrM7317c[length] == c10) {
                                JSONReader jSONReaderM6719K1 = JSONReader.m6719K1(cArrM7317c, i9, length - i9);
                                if (interfaceC3618u3M6746B0 == null) {
                                    interfaceC3618u3M6746B0 = jSONReaderM6719K1.m6746B0(type);
                                }
                                InterfaceC3618u3 interfaceC3618u3 = interfaceC3618u3M6746B0;
                                consumer.accept(interfaceC3618u3.mo6470e(jSONReaderM6719K1, null, null, 0L));
                                z9 = true;
                                i9 = length + 1;
                                interfaceC3618u3M6746B0 = interfaceC3618u3;
                            }
                            length++;
                        }
                        if (i11 == cArrM7317c.length) {
                            if (z9) {
                                break;
                            } else {
                                cArrM7317c = Arrays.copyOf(cArrM7317c, cArrM7317c.length + 8192);
                            }
                        }
                        length = i11;
                    } catch (IOException e10) {
                        throw new JSONException("JSON#parseObject cannot parse the 'Reader' to '" + type + "'", e10);
                    }
                } catch (Throwable th) {
                    C3359l.m7337w(iIdentityHashCode, cArrM7317c);
                    throw th;
                }
            }
            length = cArrM7317c.length - i9;
            System.arraycopy(cArrM7317c, i9, cArrM7317c, 0, length);
        }
    }

    /* renamed from: K */
    public static <T> List<T> m7149K(char[] cArr, Class<T> cls, JSONReader.Feature... featureArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6718J1 = JSONReader.m6718J1(cArr);
        try {
            jSONReaderM6718J1.f5916a.m6896d(featureArr);
            List<T> listMo6809b2 = jSONReaderM6718J1.mo6809b2(cls);
            if (jSONReaderM6718J1.f5917b != null) {
                jSONReaderM6718J1.m6759H0(listMo6809b2);
            }
            if (jSONReaderM6718J1.f5919d != 26 && (jSONReaderM6718J1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6718J1.mo6765K0("input not end"));
            }
            jSONReaderM6718J1.close();
            return listMo6809b2;
        } catch (Throwable th) {
            if (jSONReaderM6718J1 != null) {
                try {
                    jSONReaderM6718J1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: M0 */
    public static void m7154M0(Class cls, a1.o oVar) {
        if ((oVar instanceof a1.a) || (oVar instanceof a1.c) || (oVar instanceof a1.k) || (oVar instanceof a1.l) || (oVar instanceof a1.p) || (oVar instanceof a1.v) || (oVar instanceof a1.x) || (oVar instanceof a1.y) || (oVar instanceof a1.g0)) {
            C3359l.m7333s().m24970g(cls).mo6497R(oVar);
        }
    }

    /* renamed from: R0 */
    public static <T> T m7164R0(Class<T> cls, Object obj) {
        if (obj == null) {
            return null;
        }
        return obj instanceof JSONObject ? (T) ((JSONObject) obj).m6636to((Class) cls, new JSONReader.Feature[0]) : (T) C3745s0.m7904b(obj, cls, C3359l.m7331q());
    }

    /* renamed from: S */
    public static JSONObject m7165S(URL url) throws IOException {
        if (url == null) {
            return null;
        }
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                JSONObject jSONObjectM7151L = m7151L(inputStreamOpenStream, StandardCharsets.UTF_8);
                if (inputStreamOpenStream == null) {
                    return jSONObjectM7151L;
                }
                inputStreamOpenStream.close();
                return jSONObjectM7151L;
            } finally {
            }
        } catch (IOException e10) {
            throw new JSONException("JSON#parseObject cannot parse '" + url + "'", e10);
        }
    }

    /* renamed from: T0 */
    public static Object m7168T0(Object obj, JSONWriter.Feature... featureArr) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return obj;
        }
        if (obj instanceof JSONArray) {
            return obj;
        }
        JSONWriter.C3313a c3313aM7326l = C3359l.m7326l(featureArr);
        Class<?> cls = obj.getClass();
        InterfaceC7577o2 interfaceC7577o2M7080n = c3313aM7326l.m7080n(cls, cls);
        if ((interfaceC7577o2M7080n instanceof C7585p2) && !c3313aM7326l.m7092z(JSONWriter.Feature.ReferenceDetection)) {
            return ((C7585p2) interfaceC7577o2M7080n).m25075d(obj);
        }
        try {
            JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(c3313aM7326l);
            try {
                interfaceC7577o2M7080n.mo6499c(jSONWriterM6925L0, obj, null, null, 0L);
                String string = jSONWriterM6925L0.toString();
                jSONWriterM6925L0.close();
                return m7225r(string);
            } finally {
            }
        } catch (NullPointerException | NumberFormatException e10) {
            throw new JSONException("toJSONString error", e10);
        }
    }

    /* renamed from: Z */
    public static <T> T m7179Z(InputStream inputStream, Type type, String str, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM6740w1 = JSONReader.m6740w1(inputStream, StandardCharsets.UTF_8);
        try {
            JSONReader.C3311b c3311b = jSONReaderM6740w1.f5916a;
            if (str != null && !str.isEmpty()) {
                c3311b.m6914v(str);
            }
            c3311b.m6896d(featureArr);
            T t9 = (T) jSONReaderM6740w1.m6746B0(type).mo6470e(jSONReaderM6740w1, null, null, 0L);
            if (jSONReaderM6740w1.f5917b != null) {
                jSONReaderM6740w1.m6759H0(t9);
            }
            if (jSONReaderM6740w1.f5919d != 26 && (jSONReaderM6740w1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6740w1.mo6765K0("input not end"));
            }
            jSONReaderM6740w1.close();
            return t9;
        } catch (Throwable th) {
            if (jSONReaderM6740w1 == null) {
                throw th;
            }
            try {
                jSONReaderM6740w1.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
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
    public static String m7180Z0(Object obj) throws Throwable {
        JSONWriter c3382q2;
        JSONWriter.C3313a c3313a = new JSONWriter.C3313a(C3359l.f6147C);
        long j9 = c3313a.f5991k;
        ?? r32 = (JSONWriter.Feature.PrettyFormat.mask & j9) != 0 ? 1 : 0;
        JSONWriter c3683s2 = C3711b0.f7080a == 8 ? new C3683s2(c3313a) : (j9 & JSONWriter.Feature.OptimizedForAscii.mask) != 0 ? new C3703t2(c3313a) : new C3386r2(c3313a);
        if (r32 != 0) {
            try {
                c3382q2 = new C3382q2(c3683s2);
            } catch (NullPointerException | NumberFormatException e10) {
                e = e10;
                r32 = obj;
                throw new JSONException("JSON#toJSONString cannot serialize '" + r32 + "'", e);
            }
        } else {
            c3382q2 = c3683s2;
        }
        try {
            try {
                if (obj == null) {
                    c3382q2.mo6995g2();
                } else {
                    c3382q2.m6984c1(obj);
                    Class<?> cls = obj.getClass();
                    if (cls != JSONObject.class) {
                        JSONWriter.C3313a c3313a2 = c3382q2.f5967a;
                        try {
                            c3313a2.f5981a.m24972i(cls, cls, (c3313a2.f5991k & JSONWriter.Feature.FieldBased.mask) != 0).mo6499c(c3382q2, obj, null, null, 0L);
                            String string = c3382q2.toString();
                            c3382q2.close();
                            return string;
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            try {
                                c3382q2.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    }
                    c3382q2.mo6997h1((JSONObject) obj);
                }
                String string2 = c3382q2.toString();
                c3382q2.close();
                return string2;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (NullPointerException e11) {
            e = e11;
            throw new JSONException("JSON#toJSONString cannot serialize '" + r32 + "'", e);
        } catch (NumberFormatException e12) {
            e = e12;
            throw new JSONException("JSON#toJSONString cannot serialize '" + r32 + "'", e);
        }
    }

    /* renamed from: a */
    public static void m7181a(JSONReader.Feature feature, boolean z9) {
        if (feature == JSONReader.Feature.SupportAutoType && z9) {
            throw new JSONException("not support config global autotype support");
        }
        if (z9) {
            C3359l.f6163h = feature.mask | C3359l.f6163h;
        } else {
            C3359l.f6163h = (~feature.mask) & C3359l.f6163h;
        }
    }

    /* renamed from: b */
    public static void m7184b(JSONWriter.Feature feature, boolean z9) {
        if (z9) {
            C3359l.f6164i = feature.mask | C3359l.f6164i;
        } else {
            C3359l.f6164i = (~feature.mask) & C3359l.f6164i;
        }
    }

    /* renamed from: d0 */
    public static <T> T m7191d0(String str, int i9, int i10, Class<T> cls, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty() || i10 == 0) {
            return null;
        }
        JSONReader jSONReaderM6710B1 = JSONReader.m6710B1(str, i9, i10);
        try {
            JSONReader.C3311b c3311b = jSONReaderM6710B1.f5916a;
            c3311b.m6896d(featureArr);
            T t9 = (T) c3311b.f5956t.m7394q(cls, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6470e(jSONReaderM6710B1, null, null, 0L);
            if (jSONReaderM6710B1.f5917b != null) {
                jSONReaderM6710B1.m6759H0(t9);
            }
            if (jSONReaderM6710B1.f5919d != 26 && (jSONReaderM6710B1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6710B1.mo6765K0("input not end"));
            }
            jSONReaderM6710B1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: e */
    public static <T> T m7193e(T t9, JSONWriter.Feature... featureArr) {
        if (t9 == null) {
            return null;
        }
        Class<?> cls = t9.getClass();
        if (C7484c7.m24964m(cls)) {
            return t9;
        }
        long j9 = 0;
        boolean z9 = false;
        boolean z10 = false;
        for (JSONWriter.Feature feature : featureArr) {
            j9 |= feature.mask;
            if (feature == JSONWriter.Feature.FieldBased) {
                z9 = true;
            } else if (feature == JSONWriter.Feature.BeanToArray) {
                z10 = true;
            }
        }
        InterfaceC7577o2 interfaceC7577o2M24972i = C3359l.f6147C.m24972i(cls, cls, z9);
        InterfaceC3618u3 interfaceC3618u3M7394q = C3359l.f6148D.m7394q(cls, z9);
        if ((interfaceC7577o2M24972i instanceof C7585p2) && (interfaceC3618u3M7394q instanceof AbstractC3429d5)) {
            List<AbstractC7494e> listMo6494J = interfaceC7577o2M24972i.mo6494J();
            if (interfaceC3618u3M7394q instanceof C3679z9) {
                HashMap map = new HashMap(listMo6494J.size());
                for (AbstractC7494e abstractC7494e : listMo6494J) {
                    map.put(abstractC7494e.f23243a, abstractC7494e.mo24935a(t9));
                }
                return (T) interfaceC3618u3M7394q.mo6479s(map, j9);
            }
            T t10 = (T) interfaceC3618u3M7394q.mo6462I(j9);
            for (AbstractC7494e abstractC7494e2 : listMo6494J) {
                AbstractC3504k abstractC3504kMo6480u = interfaceC3618u3M7394q.mo6480u(abstractC7494e2.f23243a);
                if (abstractC3504kMo6480u != null) {
                    abstractC3504kMo6480u.mo7409i(t10, m7193e(abstractC7494e2.mo24935a(t9), new JSONWriter.Feature[0]));
                }
            }
            return t10;
        }
        JSONWriter jSONWriterM6930Q0 = JSONWriter.m6930Q0(featureArr);
        try {
            jSONWriterM6930Q0.m6980b(JSONWriter.Feature.WriteClassName);
            interfaceC7577o2M24972i.mo6503m(jSONWriterM6930Q0, t9, null, null, 0L);
            byte[] bArrMo7040v = jSONWriterM6930Q0.mo7040v();
            jSONWriterM6930Q0.close();
            JSONReader jSONReaderM6728S1 = JSONReader.m6728S1(bArrMo7040v, JSONReader.Feature.SupportAutoType, JSONReader.Feature.SupportClassForName);
            if (z10) {
                try {
                    jSONReaderM6728S1.f5916a.m6896d(JSONReader.Feature.SupportArrayToBean);
                } finally {
                }
            }
            T t11 = (T) interfaceC3618u3M7394q.mo6463K(jSONReaderM6728S1, null, null, 0L);
            if (jSONReaderM6728S1 != null) {
                jSONReaderM6728S1.close();
            }
            return t11;
        } finally {
        }
    }

    /* renamed from: e0 */
    public static <T> T m7194e0(String str, AbstractC3759v2 abstractC3759v2, a1.o oVar, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            JSONReader.C3311b c3311b = jSONReaderM6709A1.f5916a;
            c3311b.m6893a(oVar, featureArr);
            T t9 = (T) c3311b.f5956t.m7394q(abstractC3759v2.m7992d(), (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(t9);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: f */
    public static <T> T m7196f(Object obj, Class<T> cls, JSONWriter.Feature... featureArr) {
        if (obj == null) {
            return null;
        }
        Class<?> cls2 = obj.getClass();
        long j9 = 0;
        boolean z9 = false;
        boolean z10 = false;
        for (JSONWriter.Feature feature : featureArr) {
            j9 |= feature.mask;
            if (feature == JSONWriter.Feature.FieldBased) {
                z9 = true;
            } else if (feature == JSONWriter.Feature.BeanToArray) {
                z10 = true;
            }
        }
        InterfaceC7577o2 interfaceC7577o2M24972i = C3359l.f6147C.m24972i(cls2, cls, z9);
        InterfaceC3618u3 interfaceC3618u3M7394q = C3359l.f6148D.m7394q(cls, z9);
        if ((interfaceC7577o2M24972i instanceof C7585p2) && (interfaceC3618u3M7394q instanceof AbstractC3429d5)) {
            List<AbstractC7494e> listMo6494J = interfaceC7577o2M24972i.mo6494J();
            if (interfaceC3618u3M7394q instanceof C3679z9) {
                HashMap map = new HashMap(listMo6494J.size());
                for (AbstractC7494e abstractC7494e : listMo6494J) {
                    map.put(abstractC7494e.f23243a, abstractC7494e.mo24935a(obj));
                }
                return (T) interfaceC3618u3M7394q.mo6479s(map, j9);
            }
            T t9 = (T) interfaceC3618u3M7394q.mo6462I(j9);
            for (AbstractC7494e abstractC7494e2 : listMo6494J) {
                AbstractC3504k abstractC3504kMo6480u = interfaceC3618u3M7394q.mo6480u(abstractC7494e2.f23243a);
                if (abstractC3504kMo6480u != null) {
                    abstractC3504kMo6480u.mo7409i(t9, m7193e(abstractC7494e2.mo24935a(obj), new JSONWriter.Feature[0]));
                }
            }
            return t9;
        }
        JSONWriter jSONWriterM6930Q0 = JSONWriter.m6930Q0(featureArr);
        try {
            jSONWriterM6930Q0.m6980b(JSONWriter.Feature.WriteClassName);
            interfaceC7577o2M24972i.mo6503m(jSONWriterM6930Q0, obj, null, null, 0L);
            byte[] bArrMo7040v = jSONWriterM6930Q0.mo7040v();
            jSONWriterM6930Q0.close();
            JSONReader jSONReaderM6728S1 = JSONReader.m6728S1(bArrMo7040v, JSONReader.Feature.SupportAutoType, JSONReader.Feature.SupportClassForName);
            if (z10) {
                try {
                    jSONReaderM6728S1.f5916a.m6896d(JSONReader.Feature.SupportArrayToBean);
                } finally {
                }
            }
            T t10 = (T) interfaceC3618u3M7394q.mo6463K(jSONReaderM6728S1, null, null, 0L);
            if (jSONReaderM6728S1 != null) {
                jSONReaderM6728S1.close();
            }
            return t10;
        } finally {
        }
    }

    /* renamed from: f0 */
    public static <T> T m7197f0(String str, AbstractC3759v2 abstractC3759v2, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            JSONReader.C3311b c3311b = jSONReaderM6709A1.f5916a;
            c3311b.m6896d(featureArr);
            T t9 = (T) c3311b.f5956t.m7394q(abstractC3759v2.m7992d(), (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(t9);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: f1 */
    public static String m7198f1(Object obj, JSONWriter.Feature... featureArr) throws Throwable {
        JSONWriter jSONWriter;
        Throwable th;
        JSONWriter.C3313a c3313a = new JSONWriter.C3313a(C3359l.f6147C, featureArr);
        long j9 = c3313a.f5991k;
        boolean z9 = (JSONWriter.Feature.PrettyFormat.mask & j9) != 0;
        JSONWriter c3683s2 = C3711b0.f7080a == 8 ? new C3683s2(c3313a) : (j9 & JSONWriter.Feature.OptimizedForAscii.mask) != 0 ? new C3703t2(c3313a) : new C3386r2(c3313a);
        if (z9) {
            c3683s2 = new C3382q2(c3683s2);
        }
        if (obj == null) {
            try {
                c3683s2.mo6995g2();
                jSONWriter = c3683s2;
            } catch (Throwable th2) {
                th = th2;
                jSONWriter = c3683s2;
                try {
                    jSONWriter.close();
                    throw th;
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                    throw th;
                }
            }
        } else {
            try {
                c3683s2.m6984c1(obj);
                Class<?> cls = obj.getClass();
                jSONWriter = c3683s2;
                try {
                    c3313a.f5981a.m24972i(cls, cls, (c3313a.f5991k & JSONWriter.Feature.FieldBased.mask) != 0).mo6499c(jSONWriter, obj, null, null, 0L);
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    jSONWriter.close();
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                jSONWriter = c3683s2;
                th = th;
                jSONWriter.close();
                throw th;
            }
        }
        String string = jSONWriter.toString();
        jSONWriter.close();
        return string;
    }

    /* renamed from: g */
    public static boolean m7199g(JSONReader.Feature feature) {
        return (C3359l.f6163h & feature.mask) != 0;
    }

    /* renamed from: g0 */
    public static <T> T m7200g0(String str, Class<T> cls) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            JSONReader.C3311b c3311b = jSONReaderM6709A1.f5916a;
            T t9 = (T) c3311b.f5956t.m7394q(cls, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(t9);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: h */
    public static boolean m7202h(JSONWriter.Feature feature) {
        return (C3359l.f6164i & feature.mask) != 0;
    }

    /* renamed from: i0 */
    public static <T> T m7206i0(String str, Class<T> cls, JSONReader.C3311b c3311b) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, c3311b);
        try {
            T t9 = (T) c3311b.f5956t.m7394q(cls, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6470e(jSONReaderM6712D1, null, null, 0L);
            if (jSONReaderM6712D1.f5917b != null) {
                jSONReaderM6712D1.m6759H0(t9);
            }
            if (jSONReaderM6712D1.f5919d != 26 && (jSONReaderM6712D1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6712D1.mo6765K0("input not end"));
            }
            jSONReaderM6712D1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: j0 */
    public static <T> T m7209j0(String str, Class<T> cls, String str2, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            JSONReader.C3311b c3311b = jSONReaderM6709A1.f5916a;
            if (str2 != null && !str2.isEmpty()) {
                c3311b.m6914v(str2);
            }
            c3311b.m6896d(featureArr);
            T t9 = (T) c3311b.f5956t.m7394q(cls, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(t9);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: k0 */
    public static <T> T m7212k0(String str, Class<T> cls, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            JSONReader.C3311b c3311b = jSONReaderM6709A1.f5916a;
            c3311b.m6896d(featureArr);
            T t9 = (T) c3311b.f5956t.m7394q(cls, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(t9);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: l0 */
    public static <T> T m7214l0(String str, Type type) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            T t9 = (T) jSONReaderM6709A1.f5916a.f5956t.m7393p(type).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(t9);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: m0 */
    public static <T> T m7216m0(String str, Type type, a1.o oVar, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            jSONReaderM6709A1.f5916a.m6893a(oVar, featureArr);
            T t9 = (T) jSONReaderM6709A1.m6746B0(type).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(t9);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: o0 */
    public static <T> T m7220o0(String str, Type type, String str2, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            JSONReader.C3311b c3311b = jSONReaderM6709A1.f5916a;
            if (str2 != null && !str2.isEmpty()) {
                c3311b.m6914v(str2);
            }
            c3311b.m6896d(featureArr);
            T t9 = (T) jSONReaderM6709A1.m6746B0(type).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(t9);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: p0 */
    public static <T> T m7222p0(String str, Type type, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            jSONReaderM6709A1.f5916a.m6896d(featureArr);
            T t9 = (T) jSONReaderM6709A1.m6746B0(type).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5917b != null) {
                jSONReaderM6709A1.m6759H0(t9);
            }
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: q */
    public static void m7223q(Class<?> cls, Class<?> cls2) {
        C3359l.f6147C.m24975n(cls, cls2);
        C3359l.m7331q().m7398u(cls, cls2);
    }

    /* renamed from: q0 */
    public static <T> T m7224q0(URL url, Class<T> cls, JSONReader.Feature... featureArr) throws IOException {
        if (url == null) {
            return null;
        }
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                T t9 = (T) m7182a0(inputStreamOpenStream, cls, featureArr);
                if (inputStreamOpenStream == null) {
                    return t9;
                }
                inputStreamOpenStream.close();
                return t9;
            } finally {
            }
        } catch (IOException e10) {
            throw new JSONException("JSON#parseObject cannot parse '" + url + "' to '" + cls + "'", e10);
        }
    }

    /* renamed from: r */
    public static Object m7225r(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            Object objMo6470e = jSONReaderM6709A1.m6746B0(Object.class).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return objMo6470e;
        } finally {
        }
    }

    /* renamed from: r0 */
    public static <T> T m7226r0(URL url, Type type, JSONReader.Feature... featureArr) throws IOException {
        if (url == null) {
            return null;
        }
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                T t9 = (T) m7182a0(inputStreamOpenStream, type, featureArr);
                if (inputStreamOpenStream != null) {
                    inputStreamOpenStream.close();
                }
                return t9;
            } finally {
            }
        } catch (IOException e10) {
            throw new JSONException("parseObject error", e10);
        }
    }

    /* renamed from: s */
    public static Object m7227s(String str, int i9, int i10, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty() || i10 == 0) {
            return null;
        }
        JSONReader jSONReaderM6710B1 = JSONReader.m6710B1(str, i9, i10);
        try {
            jSONReaderM6710B1.f5916a.m6896d(featureArr);
            Object objMo6470e = jSONReaderM6710B1.m6746B0(Object.class).mo6470e(jSONReaderM6710B1, null, null, 0L);
            if (jSONReaderM6710B1.f5919d != 26 && (jSONReaderM6710B1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6710B1.mo6765K0("input not end"));
            }
            jSONReaderM6710B1.close();
            return objMo6470e;
        } finally {
        }
    }

    /* renamed from: t */
    public static Object m7229t(String str, JSONReader.C3311b c3311b) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6712D1 = JSONReader.m6712D1(str, c3311b);
        try {
            Object objMo6470e = jSONReaderM6712D1.m6746B0(Object.class).mo6470e(jSONReaderM6712D1, null, null, 0L);
            if (jSONReaderM6712D1.f5919d != 26 && (jSONReaderM6712D1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6712D1.mo6765K0("input not end"));
            }
            jSONReaderM6712D1.close();
            return objMo6470e;
        } finally {
        }
    }

    /* renamed from: t0 */
    public static <T> T m7230t0(byte[] bArr, int i9, int i10, Type type, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6714F1 = JSONReader.m6714F1(bArr, i9, i10);
        try {
            jSONReaderM6714F1.f5916a.m6896d(featureArr);
            T t9 = (T) jSONReaderM6714F1.m6746B0(type).mo6470e(jSONReaderM6714F1, null, null, 0L);
            if (jSONReaderM6714F1.f5917b != null) {
                jSONReaderM6714F1.m6759H0(t9);
            }
            if (jSONReaderM6714F1.f5919d != 26 && (jSONReaderM6714F1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6714F1.mo6765K0("input not end"));
            }
            jSONReaderM6714F1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: u */
    public static Object m7231u(String str, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader jSONReaderM6709A1 = JSONReader.m6709A1(str);
        try {
            jSONReaderM6709A1.f5916a.m6896d(featureArr);
            Object objMo6470e = jSONReaderM6709A1.m6746B0(Object.class).mo6470e(jSONReaderM6709A1, null, null, 0L);
            if (jSONReaderM6709A1.f5919d != 26 && (jSONReaderM6709A1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6709A1.mo6765K0("input not end"));
            }
            jSONReaderM6709A1.close();
            return objMo6470e;
        } finally {
        }
    }

    /* renamed from: u0 */
    public static <T> T m7232u0(byte[] bArr, int i9, int i10, Charset charset, Class<T> cls, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6715G1 = JSONReader.m6715G1(bArr, i9, i10, charset);
        try {
            jSONReaderM6715G1.f5916a.m6896d(featureArr);
            T t9 = (T) jSONReaderM6715G1.m6746B0(cls).mo6470e(jSONReaderM6715G1, null, null, 0L);
            if (jSONReaderM6715G1.f5917b != null) {
                jSONReaderM6715G1.m6759H0(t9);
            }
            if (jSONReaderM6715G1.f5919d != 26 && (jSONReaderM6715G1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6715G1.mo6765K0("input not end"));
            }
            jSONReaderM6715G1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: v */
    public static Object m7233v(byte[] bArr, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            jSONReaderM6713E1.f5916a.m6896d(featureArr);
            Object objMo6470e = jSONReaderM6713E1.m6746B0(Object.class).mo6470e(jSONReaderM6713E1, null, null, 0L);
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return objMo6470e;
        } finally {
        }
    }

    /* renamed from: v0 */
    public static <T> T m7234v0(byte[] bArr, int i9, int i10, Charset charset, Type type) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6715G1 = JSONReader.m6715G1(bArr, i9, i10, charset);
        try {
            T t9 = (T) jSONReaderM6715G1.m6746B0(type).mo6470e(jSONReaderM6715G1, null, null, 0L);
            if (jSONReaderM6715G1.f5917b != null) {
                jSONReaderM6715G1.m6759H0(t9);
            }
            if (jSONReaderM6715G1.f5919d != 26 && (jSONReaderM6715G1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6715G1.mo6765K0("input not end"));
            }
            jSONReaderM6715G1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: w */
    public static Object m7235w(char[] cArr, JSONReader.Feature... featureArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6718J1 = JSONReader.m6718J1(cArr);
        try {
            jSONReaderM6718J1.f5916a.m6896d(featureArr);
            Object objMo6470e = jSONReaderM6718J1.m6746B0(Object.class).mo6470e(jSONReaderM6718J1, null, null, 0L);
            if (jSONReaderM6718J1.f5919d != 26 && (jSONReaderM6718J1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6718J1.mo6765K0("input not end"));
            }
            jSONReaderM6718J1.close();
            return objMo6470e;
        } finally {
        }
    }

    /* renamed from: w0 */
    public static <T> T m7236w0(byte[] bArr, Class<T> cls) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            T t9 = (T) jSONReaderM6713E1.m6746B0(cls).mo6470e(jSONReaderM6713E1, null, null, 0L);
            if (jSONReaderM6713E1.f5917b != null) {
                jSONReaderM6713E1.m6759H0(t9);
            }
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: x */
    public static JSONArray m7237x(InputStream inputStream, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM6740w1 = JSONReader.m6740w1(inputStream, StandardCharsets.UTF_8);
        try {
            if (jSONReaderM6740w1.mo6857p1()) {
                jSONReaderM6740w1.close();
                return null;
            }
            jSONReaderM6740w1.f5916a.m6896d(featureArr);
            JSONArray jSONArray = new JSONArray();
            jSONReaderM6740w1.m6792W1(jSONArray);
            if (jSONReaderM6740w1.f5917b != null) {
                jSONReaderM6740w1.m6759H0(jSONArray);
            }
            if (jSONReaderM6740w1.f5919d != 26 && (jSONReaderM6740w1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6740w1.mo6765K0("input not end"));
            }
            jSONReaderM6740w1.close();
            return jSONArray;
        } catch (Throwable th) {
            if (jSONReaderM6740w1 != null) {
                try {
                    jSONReaderM6740w1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: x0 */
    public static <T> T m7238x0(byte[] bArr, Class<T> cls, a1.o oVar, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            JSONReader.C3311b c3311b = jSONReaderM6713E1.f5916a;
            c3311b.m6893a(oVar, featureArr);
            T t9 = (T) c3311b.f5956t.m7394q(cls, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6470e(jSONReaderM6713E1, null, null, 0L);
            if (jSONReaderM6713E1.f5917b != null) {
                jSONReaderM6713E1.m6759H0(t9);
            }
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: y0 */
    public static <T> T m7240y0(byte[] bArr, Class<T> cls, JSONReader.C3311b c3311b) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6717I1 = JSONReader.m6717I1(bArr, c3311b);
        try {
            T t9 = (T) c3311b.f5956t.m7394q(cls, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6470e(jSONReaderM6717I1, null, null, 0L);
            if (jSONReaderM6717I1.f5917b != null) {
                jSONReaderM6717I1.m6759H0(t9);
            }
            if (jSONReaderM6717I1.f5919d != 26 && (jSONReaderM6717I1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6717I1.mo6765K0("input not end"));
            }
            jSONReaderM6717I1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: z0 */
    public static <T> T m7242z0(byte[] bArr, Class<T> cls, JSONReader.Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReader jSONReaderM6713E1 = JSONReader.m6713E1(bArr);
        try {
            jSONReaderM6713E1.f5916a.m6896d(featureArr);
            T t9 = (T) jSONReaderM6713E1.m6746B0(cls).mo6470e(jSONReaderM6713E1, null, null, 0L);
            if (jSONReaderM6713E1.f5917b != null) {
                jSONReaderM6713E1.m6759H0(t9);
            }
            if (jSONReaderM6713E1.f5919d != 26 && (jSONReaderM6713E1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6713E1.mo6765K0("input not end"));
            }
            jSONReaderM6713E1.close();
            return t9;
        } finally {
        }
    }

    /* renamed from: K0 */
    public static InterfaceC3618u3<?> m7150K0(Type type, InterfaceC3618u3<?> interfaceC3618u3) {
        return C3359l.m7331q().m7399v(type, interfaceC3618u3);
    }

    /* renamed from: L0 */
    public static InterfaceC7577o2<?> m7152L0(Type type, InterfaceC7577o2<?> interfaceC7577o2) {
        return C3359l.m7333s().m24976o(type, interfaceC7577o2);
    }

    /* renamed from: N0 */
    public static boolean m7156N0(InterfaceC6012e interfaceC6012e) {
        return C3359l.m7331q().m7400w(interfaceC6012e);
    }

    /* renamed from: O0 */
    public static boolean m7158O0(InterfaceC6016i interfaceC6016i) {
        return C3359l.m7333s().m24977p(interfaceC6016i);
    }

    /* renamed from: P0 */
    public static InterfaceC3618u3<?> m7160P0(Type type, InterfaceC3618u3<?> interfaceC3618u3) {
        return C3359l.m7331q().m7401x(type, interfaceC3618u3);
    }

    /* renamed from: Q0 */
    public static InterfaceC7577o2<?> m7162Q0(Type type, InterfaceC7577o2<?> interfaceC7577o2) {
        return C3359l.m7333s().m24978q(type, interfaceC7577o2);
    }

    /* renamed from: U0 */
    public static byte[] m7170U0(Object obj) {
        JSONWriter jSONWriterM6934U0 = JSONWriter.m6934U0();
        try {
            if (obj == null) {
                jSONWriterM6934U0.mo6995g2();
            } else {
                jSONWriterM6934U0.m6984c1(obj);
                Class<?> cls = obj.getClass();
                jSONWriterM6934U0.m7011m0(cls, cls).mo6499c(jSONWriterM6934U0, obj, null, null, 0L);
            }
            byte[] bArrMo7040v = jSONWriterM6934U0.mo7040v();
            jSONWriterM6934U0.close();
            return bArrMo7040v;
        } catch (Throwable th) {
            if (jSONWriterM6934U0 != null) {
                try {
                    jSONWriterM6934U0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* renamed from: V0 */
    public static byte[] m7172V0(Object obj, String str, a1.o[] oVarArr, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM6936W0 = JSONWriter.m6936W0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM6936W0.mo6995g2();
            } else {
                jSONWriterM6936W0.m6984c1(obj);
                if (str != null && !str.isEmpty()) {
                    jSONWriterM6936W0.f5967a.m7060F(str);
                }
                if (oVarArr != null && oVarArr.length != 0) {
                    jSONWriterM6936W0.f5967a.m7069c(oVarArr);
                }
                Class<?> cls = obj.getClass();
                jSONWriterM6936W0.m7011m0(cls, cls).mo6499c(jSONWriterM6936W0, obj, null, null, 0L);
            }
            byte[] bArrMo7040v = jSONWriterM6936W0.mo7040v();
            jSONWriterM6936W0.close();
            return bArrMo7040v;
        } catch (Throwable th) {
            if (jSONWriterM6936W0 != null) {
                try {
                    jSONWriterM6936W0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* renamed from: W0 */
    public static byte[] m7174W0(Object obj, a1.o... oVarArr) {
        JSONWriter jSONWriterM6934U0 = JSONWriter.m6934U0();
        if (oVarArr != null) {
            try {
                if (oVarArr.length != 0) {
                    jSONWriterM6934U0.f5967a.m7069c(oVarArr);
                }
            } finally {
            }
        }
        if (obj == null) {
            jSONWriterM6934U0.mo6995g2();
        } else {
            jSONWriterM6934U0.m6984c1(obj);
            Class<?> cls = obj.getClass();
            jSONWriterM6934U0.m7011m0(cls, cls).mo6499c(jSONWriterM6934U0, obj, null, null, 0L);
        }
        byte[] bArrMo7040v = jSONWriterM6934U0.mo7040v();
        jSONWriterM6934U0.close();
        return bArrMo7040v;
    }

    /* renamed from: X0 */
    public static byte[] m7176X0(Object obj, a1.o[] oVarArr, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM6936W0 = JSONWriter.m6936W0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM6936W0.mo6995g2();
            } else {
                jSONWriterM6936W0.m6984c1(obj);
                if (oVarArr != null && oVarArr.length != 0) {
                    jSONWriterM6936W0.f5967a.m7069c(oVarArr);
                }
                Class<?> cls = obj.getClass();
                jSONWriterM6936W0.m7011m0(cls, cls).mo6499c(jSONWriterM6936W0, obj, null, null, 0L);
            }
            byte[] bArrMo7040v = jSONWriterM6936W0.mo7040v();
            jSONWriterM6936W0.close();
            return bArrMo7040v;
        } catch (Throwable th) {
            if (jSONWriterM6936W0 != null) {
                try {
                    jSONWriterM6936W0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* renamed from: Y0 */
    public static byte[] m7178Y0(Object obj, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM6936W0 = JSONWriter.m6936W0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM6936W0.mo6995g2();
            } else {
                jSONWriterM6936W0.m6984c1(obj);
                Class<?> cls = obj.getClass();
                jSONWriterM6936W0.m7011m0(cls, cls).mo6499c(jSONWriterM6936W0, obj, null, null, 0L);
            }
            byte[] bArrMo7040v = jSONWriterM6936W0.mo7040v();
            jSONWriterM6936W0.close();
            return bArrMo7040v;
        } catch (Throwable th) {
            if (jSONWriterM6936W0 != null) {
                try {
                    jSONWriterM6936W0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* renamed from: a1 */
    public static String m7183a1(Object obj, a1.o oVar, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM6927N0 = JSONWriter.m6927N0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM6927N0.mo6995g2();
            } else {
                jSONWriterM6927N0.m6984c1(obj);
                if (oVar != null) {
                    jSONWriterM6927N0.f5967a.m7069c(oVar);
                }
                Class<?> cls = obj.getClass();
                jSONWriterM6927N0.m7011m0(cls, cls).mo6499c(jSONWriterM6927N0, obj, null, null, 0L);
            }
            String string = jSONWriterM6927N0.toString();
            jSONWriterM6927N0.close();
            return string;
        } catch (Throwable th) {
            if (jSONWriterM6927N0 != null) {
                try {
                    jSONWriterM6927N0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* renamed from: b0 */
    public static <T> T m7185b0(InputStream inputStream, Charset charset, Type type, JSONReader.Feature... featureArr) {
        JSONReader jSONReaderM6740w1 = JSONReader.m6740w1(inputStream, charset);
        try {
            jSONReaderM6740w1.f5916a.m6896d(featureArr);
            T t9 = (T) jSONReaderM6740w1.m6746B0(type).mo6470e(jSONReaderM6740w1, null, null, 0L);
            if (jSONReaderM6740w1.f5917b != null) {
                jSONReaderM6740w1.m6759H0(t9);
            }
            if (jSONReaderM6740w1.f5919d != 26 && (jSONReaderM6740w1.f5916a.f5949m & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderM6740w1.mo6765K0("input not end"));
            }
            jSONReaderM6740w1.close();
            return t9;
        } catch (Throwable th) {
            if (jSONReaderM6740w1 != null) {
                try {
                    jSONReaderM6740w1.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[Catch: NumberFormatException -> 0x002a, NullPointerException -> 0x002d, SYNTHETIC, TRY_LEAVE, TryCatch #8 {NullPointerException -> 0x002d, NumberFormatException -> 0x002a, blocks: (B:12:0x0026, B:28:0x0040, B:27:0x003d), top: B:43:0x0004 }] */
    /* renamed from: b1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m7186b1(Object obj, JSONWriter.C3313a c3313a) throws Throwable {
        Throwable th;
        Throwable th2;
        Class<?> cls;
        try {
            JSONWriter jSONWriterM6925L0 = JSONWriter.m6925L0(c3313a);
            try {
                if (obj == null) {
                    try {
                        jSONWriterM6925L0.mo6995g2();
                    } catch (Throwable th3) {
                        th = th3;
                        if (jSONWriterM6925L0 != null) {
                        }
                    }
                } else {
                    try {
                        jSONWriterM6925L0.m6984c1(obj);
                        cls = obj.getClass();
                    } catch (Throwable th4) {
                        th2 = th4;
                        th = th2;
                        if (jSONWriterM6925L0 != null) {
                            try {
                                jSONWriterM6925L0.close();
                                throw th;
                            } catch (Throwable th5) {
                                th.addSuppressed(th5);
                                throw th;
                            }
                        }
                        throw th;
                    }
                    try {
                        jSONWriterM6925L0.m7011m0(cls, cls).mo6499c(jSONWriterM6925L0, obj, null, null, 0L);
                    } catch (Throwable th6) {
                        th2 = th6;
                        th = th2;
                        if (jSONWriterM6925L0 != null) {
                        }
                    }
                }
                String string = jSONWriterM6925L0.toString();
                jSONWriterM6925L0.close();
                return string;
            } catch (NullPointerException e10) {
                e = e10;
                throw new JSONException("JSON#toJSONString cannot serialize '" + obj + "'", e);
            } catch (NumberFormatException e11) {
                e = e11;
                throw new JSONException("JSON#toJSONString cannot serialize '" + obj + "'", e);
            }
        } catch (NullPointerException | NumberFormatException e12) {
            e = e12;
        }
    }

    /* renamed from: c1 */
    public static String m7189c1(Object obj, String str, a1.o[] oVarArr, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM6927N0 = JSONWriter.m6927N0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM6927N0.mo6995g2();
            } else {
                jSONWriterM6927N0.m6984c1(obj);
                if (str != null && !str.isEmpty()) {
                    jSONWriterM6927N0.f5967a.m7060F(str);
                }
                if (oVarArr != null && oVarArr.length != 0) {
                    jSONWriterM6927N0.f5967a.m7069c(oVarArr);
                }
                Class<?> cls = obj.getClass();
                jSONWriterM6927N0.m7011m0(cls, cls).mo6499c(jSONWriterM6927N0, obj, null, null, 0L);
            }
            String string = jSONWriterM6927N0.toString();
            jSONWriterM6927N0.close();
            return string;
        } catch (Throwable th) {
            if (jSONWriterM6927N0 != null) {
                try {
                    jSONWriterM6927N0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* renamed from: d1 */
    public static String m7192d1(Object obj, String str, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM6927N0 = JSONWriter.m6927N0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM6927N0.mo6995g2();
            } else {
                jSONWriterM6927N0.m6984c1(obj);
                if (str != null && !str.isEmpty()) {
                    jSONWriterM6927N0.f5967a.m7060F(str);
                }
                Class<?> cls = obj.getClass();
                jSONWriterM6927N0.m7011m0(cls, cls).mo6499c(jSONWriterM6927N0, obj, null, null, 0L);
            }
            String string = jSONWriterM6927N0.toString();
            jSONWriterM6927N0.close();
            return string;
        } catch (Throwable th) {
            if (jSONWriterM6927N0 != null) {
                try {
                    jSONWriterM6927N0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* renamed from: e1 */
    public static String m7195e1(Object obj, a1.o[] oVarArr, JSONWriter.Feature... featureArr) {
        JSONWriter jSONWriterM6927N0 = JSONWriter.m6927N0(featureArr);
        try {
            if (obj == null) {
                jSONWriterM6927N0.mo6995g2();
            } else {
                jSONWriterM6927N0.m6984c1(obj);
                if (oVarArr != null && oVarArr.length != 0) {
                    jSONWriterM6927N0.f5967a.m7069c(oVarArr);
                }
                Class<?> cls = obj.getClass();
                jSONWriterM6927N0.m7011m0(cls, cls).mo6499c(jSONWriterM6927N0, obj, null, null, 0L);
            }
            String string = jSONWriterM6927N0.toString();
            jSONWriterM6927N0.close();
            return string;
        } catch (Throwable th) {
            if (jSONWriterM6927N0 != null) {
                try {
                    jSONWriterM6927N0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* renamed from: g1 */
    public static <T> T m7201g1(Object obj, Class<T> cls) {
        return (T) m7164R0(cls, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[Catch: Exception -> 0x0041, SYNTHETIC, TRY_LEAVE, TryCatch #5 {Exception -> 0x0041, blocks: (B:21:0x003d, B:35:0x0055, B:34:0x0052, B:30:0x004c), top: B:48:0x0004, inners: #0 }] */
    /* renamed from: h1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m7204h1(OutputStream outputStream, Object obj, String str, a1.o[] oVarArr, JSONWriter.Feature... featureArr) throws Throwable {
        Object obj2;
        JSONWriter jSONWriterM6936W0;
        Throwable th;
        try {
            jSONWriterM6936W0 = JSONWriter.m6936W0(featureArr);
        } catch (Exception e10) {
            e = e10;
            obj2 = obj;
        }
        try {
            try {
                if (obj == null) {
                    jSONWriterM6936W0.mo6995g2();
                    obj2 = obj;
                } else {
                    try {
                        jSONWriterM6936W0.m6984c1(obj);
                        if (str != null && !str.isEmpty()) {
                            jSONWriterM6936W0.f5967a.m7060F(str);
                        }
                        if (oVarArr != null && oVarArr.length != 0) {
                            jSONWriterM6936W0.f5967a.m7069c(oVarArr);
                        }
                        Class<?> cls = obj.getClass();
                        obj2 = obj;
                        try {
                            jSONWriterM6936W0.m7011m0(cls, cls).mo6499c(jSONWriterM6936W0, obj2, null, null, 0L);
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            if (jSONWriterM6936W0 == null) {
                                try {
                                    jSONWriterM6936W0.close();
                                    throw th;
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj2 = obj;
                        th = th;
                        if (jSONWriterM6936W0 == null) {
                        }
                    }
                }
                int iMo7003j = jSONWriterM6936W0.mo7003j(outputStream);
                jSONWriterM6936W0.close();
                return iMo7003j;
            } catch (Throwable th5) {
                th = th5;
                obj2 = obj;
            }
        } catch (Exception e11) {
            e = e11;
            throw new JSONException("JSON#writeTo cannot serialize '" + obj2 + "' to 'OutputStream'", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[Catch: Exception -> 0x0034, SYNTHETIC, TRY_LEAVE, TryCatch #5 {Exception -> 0x0034, blocks: (B:17:0x0030, B:31:0x0048, B:30:0x0045, B:26:0x003f), top: B:44:0x0004, inners: #0 }] */
    /* renamed from: i1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m7207i1(OutputStream outputStream, Object obj, a1.o[] oVarArr, JSONWriter.Feature... featureArr) throws Throwable {
        Object obj2;
        JSONWriter jSONWriterM6936W0;
        Throwable th;
        try {
            jSONWriterM6936W0 = JSONWriter.m6936W0(featureArr);
        } catch (Exception e10) {
            e = e10;
            obj2 = obj;
        }
        try {
            try {
                if (obj == null) {
                    jSONWriterM6936W0.mo6995g2();
                    obj2 = obj;
                } else {
                    try {
                        jSONWriterM6936W0.m6984c1(obj);
                        if (oVarArr != null && oVarArr.length != 0) {
                            jSONWriterM6936W0.f5967a.m7069c(oVarArr);
                        }
                        Class<?> cls = obj.getClass();
                        obj2 = obj;
                        try {
                            jSONWriterM6936W0.m7011m0(cls, cls).mo6499c(jSONWriterM6936W0, obj2, null, null, 0L);
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            if (jSONWriterM6936W0 == null) {
                                try {
                                    jSONWriterM6936W0.close();
                                    throw th;
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj2 = obj;
                        th = th;
                        if (jSONWriterM6936W0 == null) {
                        }
                    }
                }
                int iMo7003j = jSONWriterM6936W0.mo7003j(outputStream);
                jSONWriterM6936W0.close();
                return iMo7003j;
            } catch (Throwable th5) {
                th = th5;
                obj2 = obj;
            }
        } catch (Exception e11) {
            e = e11;
            throw new JSONException("JSON#writeTo cannot serialize '" + obj2 + "' to 'OutputStream'", e);
        }
    }

    /* renamed from: j1 */
    public static int m7210j1(OutputStream outputStream, Object obj, JSONWriter.Feature... featureArr) {
        try {
            JSONWriter jSONWriterM6936W0 = JSONWriter.m6936W0(featureArr);
            try {
                if (obj == null) {
                    jSONWriterM6936W0.mo6995g2();
                } else {
                    jSONWriterM6936W0.m6984c1(obj);
                    Class<?> cls = obj.getClass();
                    jSONWriterM6936W0.m7011m0(cls, cls).mo6499c(jSONWriterM6936W0, obj, null, null, 0L);
                }
                int iMo7003j = jSONWriterM6936W0.mo7003j(outputStream);
                jSONWriterM6936W0.close();
                return iMo7003j;
            } finally {
            }
        } catch (Exception e10) {
            throw new JSONException(e10.getMessage(), e10);
        }
    }
}
