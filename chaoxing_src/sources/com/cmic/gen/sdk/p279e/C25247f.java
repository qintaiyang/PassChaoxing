package com.cmic.gen.sdk.p279e;

import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.auth.GenTokenListener;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.e.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25247f {

    /* renamed from: a */
    private static ConcurrentHashMap<String, GenTokenListener> f95925a = new ConcurrentHashMap<>(16);

    /* renamed from: b */
    private static ConcurrentHashMap<String, C25198a> f95926b = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static boolean m103195a(String str) {
        return !f95925a.containsKey(str);
    }

    /* renamed from: a */
    public static void m103194a(String str, GenTokenListener genTokenListener) {
        f95925a.put(str, genTokenListener);
    }

    /* renamed from: b */
    public static void m103196b(String str) {
        f95925a.remove(str);
    }

    /* renamed from: c */
    public static GenTokenListener m103197c(String str) {
        return f95925a.get(str);
    }

    /* renamed from: d */
    public static C25198a m103198d(String str) {
        return str != null ? f95926b.get(str) : new C25198a(0);
    }

    /* renamed from: a */
    public static void m103193a(String str, C25198a c25198a) {
        if (str == null || c25198a == null) {
            return;
        }
        f95926b.put(str, c25198a);
    }
}
