package com.umeng.ccg;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ccg.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30870b {

    /* renamed from: a */
    private static volatile boolean f118776a = true;

    /* renamed from: b */
    private static volatile boolean f118777b = true;

    /* renamed from: c */
    private static volatile boolean f118778c = true;

    /* renamed from: d */
    private static volatile boolean f118779d = true;

    /* renamed from: e */
    private static volatile boolean f118780e = true;

    /* renamed from: g */
    private static Map<String, Boolean> f118782g = new HashMap();

    /* renamed from: f */
    private static Object f118781f = new Object();

    /* renamed from: a */
    public static boolean m125846a() {
        boolean z11;
        synchronized (f118781f) {
            z11 = f118776a;
        }
        return z11;
    }

    /* renamed from: b */
    public static boolean m125849b() {
        boolean z11;
        synchronized (f118781f) {
            z11 = f118777b;
        }
        return z11;
    }

    /* renamed from: c */
    public static boolean m125850c() {
        boolean z11;
        synchronized (f118781f) {
            z11 = f118778c;
        }
        return z11;
    }

    /* renamed from: d */
    public static boolean m125851d() {
        boolean z11;
        synchronized (f118781f) {
            z11 = f118779d;
        }
        return z11;
    }

    /* renamed from: a */
    public static void m125845a(boolean z11) {
        synchronized (f118781f) {
            f118779d = z11;
            f118782g.put(C30869a.f118754e, Boolean.valueOf(z11));
        }
    }

    /* renamed from: b */
    public static void m125848b(boolean z11) {
        synchronized (f118781f) {
            f118780e = z11;
            f118782g.put(C30869a.f118758i, Boolean.valueOf(z11));
        }
    }

    /* renamed from: a */
    public static boolean m125847a(String str) {
        boolean zBooleanValue;
        synchronized (f118781f) {
            try {
                zBooleanValue = f118782g.containsKey(str) ? f118782g.get(str).booleanValue() : true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zBooleanValue;
    }
}
