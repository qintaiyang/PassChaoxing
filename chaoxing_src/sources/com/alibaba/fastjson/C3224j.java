package com.alibaba.fastjson;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Map;
import p282n0.C6265j;
import p388x0.C7725e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3224j {

    /* renamed from: a */
    public final JSONPath f5695a;

    /* renamed from: b */
    public static C3224j m6512b(String str) {
        if (str != null) {
            return new C3224j(JSONPath.m6641B(str));
        }
        throw new JSONException("jsonpath can not be null");
    }

    /* renamed from: d */
    public Object m6522d(Object obj) {
        return this.f5695a.mo6675h(obj);
    }

    /* renamed from: g */
    public String m6523g() {
        return this.f5695a.toString();
    }

    /* renamed from: m */
    public boolean m6524m(Object obj, Object obj2) {
        this.f5695a.mo6665L(obj, obj2);
        return true;
    }

    public C3224j(JSONPath jSONPath) {
        this.f5695a = jSONPath;
    }

    /* renamed from: a */
    public static void m6511a(Object obj, String str, Object... objArr) {
        JSONPath.m6641B(str).m6673b(obj, objArr);
    }

    /* renamed from: c */
    public static boolean m6513c(Object obj, String str) {
        return JSONPath.m6641B(str).mo6674f(obj);
    }

    /* renamed from: e */
    public static Object m6514e(Object obj, String str) {
        return JSONPath.m6641B(str).mo6675h(obj);
    }

    /* renamed from: f */
    public static Object m6515f(String str, String str2) {
        return JSONPath.m6641B(str2).mo6676l(JSONReader.m6709A1(str));
    }

    /* renamed from: h */
    public static Map<String, Object> m6516h(Object obj) {
        return JSONPath.m6644E(obj);
    }

    /* renamed from: i */
    public static Object m6517i(String str, String str2) {
        return JSONPath.m6660m(str, str2);
    }

    /* renamed from: j */
    public static <T> T m6518j(String str, String str2, Type type) {
        return (T) C7725e.m25315d(JSONPath.m6641B(str2).mo6676l(JSONReader.m6709A1(str)), type, C6265j.f19263g);
    }

    /* renamed from: k */
    public static <T> T m6519k(String str, String str2, Type type, C6265j c6265j) {
        return (T) C7725e.m25315d(JSONPath.m6641B(str2).mo6676l(JSONReader.m6709A1(str)), type, c6265j);
    }

    /* renamed from: l */
    public static boolean m6520l(Object obj, String str) {
        return JSONPath.m6641B(str).mo6664I(obj);
    }

    /* renamed from: n */
    public static boolean m6521n(Object obj, String str, Object obj2) {
        JSONPath.m6641B(str).mo6665L(obj, obj2);
        return true;
    }
}
