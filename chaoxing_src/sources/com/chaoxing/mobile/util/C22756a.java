package com.chaoxing.mobile.util;

import android.app.Activity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22756a {

    /* renamed from: a */
    public static Map<String, Activity> f84117a = new HashMap();

    /* renamed from: a */
    public static void m91282a(Activity value, String key) {
        f84117a.put(key, value);
    }

    /* renamed from: b */
    public static Activity m91283b(String key) {
        return f84117a.get(key);
    }

    /* renamed from: c */
    public static Map<String, Activity> m91284c() {
        return f84117a;
    }

    /* renamed from: d */
    public static void m91285d(String key) {
        f84117a.remove(key);
    }

    /* renamed from: e */
    public static void m91286e() {
        Iterator<Activity> it = f84117a.values().iterator();
        while (it.hasNext()) {
            it.next().finish();
        }
        f84117a.clear();
    }
}
