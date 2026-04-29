package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ct */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30804ct implements Serializable {

    /* renamed from: d */
    private static Map<Class<? extends InterfaceC30792ch>, Map<? extends InterfaceC30799co, C30804ct>> f118186d = new HashMap();

    /* renamed from: a */
    public final String f118187a;

    /* renamed from: b */
    public final byte f118188b;

    /* renamed from: c */
    public final C30805cu f118189c;

    /* renamed from: a */
    public static void m125510a(Class<? extends InterfaceC30792ch> cls, Map<? extends InterfaceC30799co, C30804ct> map) {
        f118186d.put(cls, map);
    }

    /* renamed from: a */
    public static Map<? extends InterfaceC30799co, C30804ct> m125509a(Class<? extends InterfaceC30792ch> cls) throws IllegalAccessException, InstantiationException {
        if (!f118186d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e11.getMessage());
            } catch (InstantiationException e12) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e12.getMessage());
            }
        }
        return f118186d.get(cls);
    }

    public C30804ct(String str, byte b11, C30805cu c30805cu) {
        this.f118187a = str;
        this.f118188b = b11;
        this.f118189c = c30805cu;
    }
}
