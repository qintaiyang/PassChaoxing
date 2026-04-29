package com.umeng.commonsdk.internal.utils;

import android.os.Build;
import com.chaoxing.mobile.chat.util.C10018h0;
import com.umeng.commonsdk.internal.utils.C30912e;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.internal.utils.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30915h {
    /* renamed from: c */
    private static boolean m126058c() {
        try {
            if (new File("/system/app/Superuser.apk").exists()) {
                return true;
            }
        } catch (Exception unused) {
        }
        try {
            return new File("/system/app/Kinguser.apk").exists();
        } catch (Exception unused2) {
            return false;
        }
    }

    /* renamed from: b */
    private static boolean m126057b() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* renamed from: d */
    private static boolean m126059d() {
        return new C30912e().m126053a(C30912e.a.check_su_binary) != null;
    }

    /* renamed from: e */
    private static boolean m126060e() {
        String[] strArr = {"/bin", "/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/", "/su/bin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
        for (int i11 = 0; i11 < 12; i11++) {
            if (new File(strArr[i11] + C10018h0.f33502a).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m126056a() {
        if (m126057b() || m126058c() || m126059d() || m126060e()) {
            return true;
        }
        return false;
    }
}
