package io.agora.base.internal;

import android.content.Context;
import android.os.Process;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PermissionChecker {
    static boolean forceCheckPermissionFail;

    @CalledByNative
    public static boolean hasCameraPermission() {
        return hasPermission("android.permission.CAMERA");
    }

    @CalledByNative
    public static boolean hasChangeNetPermission() {
        return hasPermission("android.permission.CHANGE_NETWORK_STATE");
    }

    @CalledByNative
    public static boolean hasRecordAudioPermission() {
        return hasPermission("android.permission.RECORD_AUDIO");
    }

    public static void setForceCheckPermissionFail(boolean forceCheckPermissionFail2) {
        forceCheckPermissionFail = forceCheckPermissionFail2;
    }

    public static boolean hasPermission(String perm) {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null || forceCheckPermissionFail || applicationContext.checkPermission(perm, Process.myPid(), Process.myUid()) != 0) {
            return false;
        }
        return true;
    }
}
