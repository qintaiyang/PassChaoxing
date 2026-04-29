package com.huawei.hms.feature.dynamic.p307e;

import android.util.Log;
import dalvik.system.PathClassLoader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.feature.dynamic.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27332a extends PathClassLoader {

    /* renamed from: a */
    public static final String f103013a = "a";

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z11) throws ClassNotFoundException {
        if (!str.startsWith("java.") && !str.startsWith("android.")) {
            try {
                return findClass(str);
            } catch (ClassNotFoundException unused) {
                Log.w(f103013a, "Cannot find The class:" + str);
            }
        }
        return super.loadClass(str, z11);
    }

    public C27332a(String str, ClassLoader classLoader) {
        super(str, classLoader);
    }
}
