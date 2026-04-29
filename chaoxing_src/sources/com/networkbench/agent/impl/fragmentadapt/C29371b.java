package com.networkbench.agent.impl.fragmentadapt;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.LruCache;
import com.networkbench.agent.impl.util.Logger;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.fragmentadapt.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29371b {

    /* renamed from: a */
    private static final String f110979a = "NBSAgent.FragmentCacheUtil";

    /* renamed from: b */
    @SuppressLint({"NewApi"})
    private static LruCache<String, WeakReference<Object>> f110980b = new LruCache<>(Integer.MAX_VALUE);

    /* renamed from: a */
    public static void m118249a(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        f110980b.put(str, new WeakReference<>(obj));
    }

    /* renamed from: a */
    public static Object m118248a(String str) throws IllegalAccessException, InstantiationException {
        Object obj;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            WeakReference<Object> weakReference = f110980b.get(str);
            if (weakReference != null && (obj = weakReference.get()) != null) {
                return obj;
            }
            Object objNewInstance = Class.forName(str).newInstance();
            f110980b.put(str, new WeakReference<>(objNewInstance));
            return objNewInstance;
        } catch (Exception e11) {
            Logger.warning(f110979a, "getFragmentFromCache error:" + e11);
            return null;
        }
    }
}
