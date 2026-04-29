package com.macoli.reflect_helper;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class NativeReflect {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.macoli.reflect_helper.NativeReflect$b */
    public static class C28863b {

        /* renamed from: a */
        public static final NativeReflect f108684a = new NativeReflect();
    }

    public native Constructor getDeclaredConstructor(Class<?> cls, Class<?>[] clsArr);

    public native Field getDeclaredField(Class<?> cls, String str);

    public native Method getDeclaredMethod(Class<?> cls, String str, Class<?>[] clsArr);

    static {
        System.loadLibrary("reflect_helper");
    }

    public NativeReflect() {
    }

    /* renamed from: a */
    public static NativeReflect m115378a() {
        return C28863b.f108684a;
    }
}
