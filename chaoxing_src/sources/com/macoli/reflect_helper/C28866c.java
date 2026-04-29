package com.macoli.reflect_helper;

import android.os.Build;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.macoli.reflect_helper.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28866c {
    /* renamed from: b */
    public static Field m115381b(Class<?> cls, String str) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return Build.VERSION.SDK_INT > 26 ? NativeReflect.m115378a().getDeclaredField(cls, str) : (Field) Class.class.getMethod("getDeclaredField", String.class).invoke(cls, str);
    }

    /* renamed from: c */
    public static Method m115382c(Class<?> cls, String str, Class<?>[] clsArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return Build.VERSION.SDK_INT > 26 ? NativeReflect.m115378a().getDeclaredMethod(cls, str, clsArr) : (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class).invoke(cls, str, clsArr);
    }

    /* renamed from: d */
    public static void m115383d() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Method methodM115382c = m115382c(Looper.class, "setTraceTag", new Class[]{Long.TYPE});
            methodM115382c.invoke(Looper.getMainLooper(), 1000);
            Log.d("gggl", methodM115382c.toString());
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        } catch (NoSuchMethodException e12) {
            e12.printStackTrace();
        } catch (InvocationTargetException e13) {
            e13.printStackTrace();
        }
    }

    /* renamed from: a */
    public static Constructor m115380a(Class<?> cls, Class<?>[] clsArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return NativeReflect.m115378a().getDeclaredConstructor(cls, clsArr);
    }
}
