package com.umeng.umzid;

import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Spy {
    public static boolean initSuccess;

    public static native String getNativeID(boolean z11);

    public static native String getNativeLibraryVersion();

    public static native String getNativeTag(boolean z11, boolean z12, boolean z13);

    public static String getID() {
        if (initSuccess) {
            return getNativeID(Build.VERSION.SDK_INT >= 29);
        }
        return null;
    }

    public static synchronized String getTag(Context context) {
        boolean zM127235j;
        if (context != null) {
            try {
                zM127235j = C31495d.m127235j(context);
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            zM127235j = false;
        }
        return getNativeTag(zM127235j, context != null ? C31495d.m127234i(context) : false, Build.VERSION.SDK_INT >= 29);
    }

    public static String getVersion() {
        if (initSuccess) {
            return getNativeLibraryVersion();
        }
        return null;
    }

    static {
        try {
            System.loadLibrary("umeng-spy");
            initSuccess = true;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
