package com.networkbench.agent.impl.fragmentadapt;

import android.graphics.Rect;
import android.view.View;
import com.networkbench.agent.impl.util.Logger;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.fragmentadapt.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29374e {

    /* renamed from: a */
    private static final String f110984a = "NBSAgent.FragmentUtils";

    /* renamed from: d */
    public static boolean m118264d(Object obj) throws ClassNotFoundException {
        Class<?> cls;
        Class<?> cls2;
        if (obj == null) {
            return false;
        }
        Class<?> cls3 = null;
        try {
            cls = Class.forName("android.app.Fragment");
        } catch (Exception unused) {
            cls = null;
        }
        try {
            cls2 = Class.forName("android.support.v4.app.Fragment");
        } catch (Exception unused2) {
            cls2 = null;
        }
        try {
            cls3 = Class.forName("androidx.fragment.app.Fragment");
        } catch (Exception unused3) {
        }
        if (cls2 == null && cls3 == null && cls == null) {
            return false;
        }
        if (cls2 != null) {
            try {
                if (cls2.isInstance(obj)) {
                    return true;
                }
            } catch (Exception unused4) {
            }
        }
        if (cls3 != null && cls3.isInstance(obj)) {
            return true;
        }
        if (cls != null) {
            if (cls.isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static Rect m118266f(Object obj) throws NullPointerException {
        try {
            Rect rect = new Rect();
            ((View) obj.getClass().getMethod("getView", null).invoke(obj, null)).getGlobalVisibleRect(rect);
            return rect;
        } catch (Throwable th2) {
            Logger.debug(f110984a, "error get fragment rect:" + th2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m118261a(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke = null;
        try {
            objInvoke = obj.getClass().getMethod("getParentFragment", null).invoke(obj, null);
        } catch (Exception e11) {
            Logger.warning(f110984a, "isFragmentVisible error" + e11);
        }
        try {
            if (objInvoke == null) {
                if (!m118263c(obj) && m118262b(obj) && m118265e(obj)) {
                    return true;
                }
            } else if (!m118263c(obj) && m118262b(obj) && m118265e(obj) && !m118263c(objInvoke) && m118262b(objInvoke) && m118265e(objInvoke)) {
                return true;
            }
            return false;
        } catch (Exception e12) {
            Logger.warning(f110984a, "isFragmentVisible error" + e12);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m118262b(Object obj) {
        try {
            return ((Boolean) obj.getClass().getMethod("getUserVisibleHint", null).invoke(obj, null)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m118263c(Object obj) {
        try {
            return ((Boolean) obj.getClass().getMethod("isHidden", null).invoke(obj, null)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m118265e(Object obj) {
        try {
            return ((Boolean) obj.getClass().getMethod("isResumed", null).invoke(obj, null)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }
}
