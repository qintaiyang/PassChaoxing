package com.bun.miitmdid.core;

import android.content.Context;
import com.bun.miitmdid.C5588e;
import com.bun.miitmdid.interfaces.IIdentifierListener;
import com.bun.miitmdid.interfaces.IPermissionCallbackListener;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MdidSdkHelper {
    public static final int SDK_VERSION_CODE = C5588e.m18407b();
    public static final String SDK_VERSION = C5588e.m18404a();
    private static long globalTimeout = 5000;

    public static boolean InitCert(Context context, String str) {
        try {
            return C5588e.m18406a(context, str);
        } catch (AbstractMethodError | Error | Exception unused) {
            return false;
        }
    }

    public static int InitSdk(Context context, boolean z11, IIdentifierListener iIdentifierListener) {
        try {
            return new C5588e(z11, globalTimeout).m18409a(context, iIdentifierListener);
        } catch (UnsatisfiedLinkError | Error | Exception unused) {
            return 1008615;
        }
    }

    public static int InitSdk(Context context, boolean z11, boolean z12, boolean z13, boolean z14, IIdentifierListener iIdentifierListener) {
        try {
            return new C5588e(z11, globalTimeout, z12, z13, z14).m18409a(context, iIdentifierListener);
        } catch (UnsatisfiedLinkError | Error | Exception unused) {
            return 1008615;
        }
    }

    public static boolean setGlobalTimeout(long j11) {
        if (j11 <= 0) {
            return false;
        }
        globalTimeout = j11;
        return true;
    }

    public static void requestOAIDPermission(Context context, IPermissionCallbackListener iPermissionCallbackListener) {
        C5588e.m18405a(context, iPermissionCallbackListener);
    }
}
