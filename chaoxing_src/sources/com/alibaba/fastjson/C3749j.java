package com.alibaba.fastjson;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Map;
import p1069x0.C41263e;
import p772n0.C37835j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3749j {

    /* renamed from: a */
    public final JSONPath f7422a;

    /* renamed from: b */
    public static C3749j m9800b(String str) {
        if (str != null) {
            return new C3749j(JSONPath.m9923B(str));
        }
        throw new JSONException("jsonpath can not be null");
    }

    /* renamed from: d */
    public Object m9810d(Object obj) {
        return this.f7422a.mo9957h(obj);
    }

    /* renamed from: g */
    public String m9811g() {
        return this.f7422a.toString();
    }

    /* renamed from: m */
    public boolean m9812m(Object obj, Object obj2) {
        this.f7422a.mo9947L(obj, obj2);
        return true;
    }

    public C3749j(JSONPath jSONPath) {
        this.f7422a = jSONPath;
    }

    /* renamed from: a */
    public static void m9799a(Object obj, String str, Object... objArr) {
        JSONPath.m9923B(str).m9955b(obj, objArr);
    }

    /* renamed from: c */
    public static boolean m9801c(Object obj, String str) {
        return JSONPath.m9923B(str).mo9956f(obj);
    }

    /* renamed from: e */
    public static Object m9802e(Object obj, String str) {
        return JSONPath.m9923B(str).mo9957h(obj);
    }

    /* renamed from: f */
    public static Object m9803f(String str, String str2) {
        return JSONPath.m9923B(str2).mo9958l(JSONReader.m9991A1(str));
    }

    /* renamed from: h */
    public static Map<String, Object> m9804h(Object obj) {
        return JSONPath.m9926E(obj);
    }

    /* renamed from: i */
    public static Object m9805i(String str, String str2) {
        return JSONPath.m9942m(str, str2);
    }

    /* renamed from: j */
    public static <T> T m9806j(String str, String str2, Type type) {
        return (T) C41263e.m167011d(JSONPath.m9923B(str2).mo9958l(JSONReader.m9991A1(str)), type, C37835j.f139702g);
    }

    /* renamed from: k */
    public static <T> T m9807k(String str, String str2, Type type, C37835j c37835j) {
        return (T) C41263e.m167011d(JSONPath.m9923B(str2).mo9958l(JSONReader.m9991A1(str)), type, c37835j);
    }

    /* renamed from: l */
    public static boolean m9808l(Object obj, String str) {
        return JSONPath.m9923B(str).mo9946I(obj);
    }

    /* renamed from: n */
    public static boolean m9809n(Object obj, String str, Object obj2) {
        JSONPath.m9923B(str).mo9947L(obj, obj2);
        return true;
    }
}
