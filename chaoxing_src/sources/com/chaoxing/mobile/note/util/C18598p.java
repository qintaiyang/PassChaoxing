package com.chaoxing.mobile.note.util;

import android.hardware.Camera;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18598p {

    /* renamed from: a */
    public static Method f67477a;

    /* renamed from: b */
    public static Method f67478b;

    /* renamed from: c */
    public static List<Camera.Size> m73195c(Camera.Parameters p11, Method method) {
        if (method == null) {
            return null;
        }
        try {
            return (List) method.invoke(p11, null);
        } catch (IllegalAccessException unused) {
            return null;
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: a */
    public static List<Camera.Size> m73193a(Camera.Parameters p11) {
        return m73195c(p11, f67478b);
    }

    /* renamed from: b */
    public static List<Camera.Size> m73194b(Camera.Parameters p11) {
        return m73195c(p11, f67477a);
    }

    /* renamed from: d */
    public static void m73196d() {
        try {
            f67477a = Camera.Parameters.class.getMethod("getSupportedPreviewSizes", null);
            f67478b = Camera.Parameters.class.getMethod("getSupportedPictureSizes", null);
        } catch (NoSuchMethodException e11) {
            e11.printStackTrace();
            f67478b = null;
            f67477a = null;
        }
    }

    static {
        m73196d();
    }
}
