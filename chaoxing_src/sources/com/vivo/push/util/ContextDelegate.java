package com.vivo.push.util;

import android.content.Context;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ContextDelegate {
    private static final String TAG = "ContextDelegate";
    private static Context mContext;
    private static Method mCreateCredentialProtectedStorageContext;
    private static Method mCreateDeviceProtectedStorageContext;
    private static boolean mDelegateEnable;
    private static Boolean mIsFbeProject;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.vivo.push.util.ContextDelegate$a */
    public static class C31773a {

        /* renamed from: a */
        private static ContextDelegate f121620a = new ContextDelegate();
    }

    private static Context createCredentialProtectedStorageContext(Context context) {
        try {
            if (mCreateCredentialProtectedStorageContext == null) {
                mCreateCredentialProtectedStorageContext = Context.class.getMethod("createCredentialProtectedStorageContext", null);
            }
            return (Context) mCreateCredentialProtectedStorageContext.invoke(context, null);
        } catch (Exception e11) {
            e11.printStackTrace();
            return context;
        }
    }

    private static Context createDeviceProtectedStorageContext(Context context) {
        try {
            if (mCreateDeviceProtectedStorageContext == null) {
                mCreateDeviceProtectedStorageContext = Context.class.getMethod("createDeviceProtectedStorageContext", null);
            }
            return (Context) mCreateDeviceProtectedStorageContext.invoke(context, null);
        } catch (Exception e11) {
            e11.printStackTrace();
            return context;
        }
    }

    public static boolean isFBEProject() {
        if (mIsFbeProject == null) {
            try {
                mIsFbeProject = Boolean.valueOf("file".equals(C31795n.m128109a("ro.crypto.type", "unknow")));
                C31802u.m128143b(TAG, "mIsFbeProject = " + mIsFbeProject.toString());
            } catch (Exception e11) {
                C31802u.m128134a(TAG, "mIsFbeProject = " + e11.getMessage());
            }
        }
        Boolean bool = mIsFbeProject;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private static void setAppContext() {
        Context context = mContext;
        if (context == null) {
            return;
        }
        setContext(context);
    }

    private static void setContext(Context context) {
        if (mDelegateEnable) {
            mContext = createDeviceProtectedStorageContext(context);
        } else {
            mContext = createCredentialProtectedStorageContext(context);
        }
    }

    public static void setEnable(boolean z11) {
        mDelegateEnable = z11;
        setAppContext();
    }

    public static Context getContext(Context context) {
        if (isFBEProject() && context != null) {
            Context context2 = mContext;
            if (context2 != null) {
                return context2;
            }
            setContext(context);
            return mContext;
        }
        return context;
    }

    public static ContextDelegate getInstance() {
        return C31773a.f121620a;
    }
}
