package com.umeng.commonsdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.utils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30963b {

    /* renamed from: a */
    private static HashMap<String, PackageInfo> f119387a = new HashMap<>();

    /* renamed from: b */
    private static Object f119388b = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.utils.b$a */
    public static class a {

        /* renamed from: a */
        private static final C30963b f119389a = new C30963b();

        private a() {
        }
    }

    /* renamed from: a */
    public static C30963b m126493a() {
        return a.f119389a;
    }

    private C30963b() {
    }

    /* renamed from: a */
    public PackageInfo m126494a(Context context, String str, int i11) {
        PackageInfo packageInfo;
        synchronized (f119388b) {
            try {
                if (f119387a.containsKey(str)) {
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> pkg： " + str + ", pkgInfo缓存命中，直接返回");
                    packageInfo = f119387a.get(str);
                } else {
                    try {
                        packageInfo = context.getPackageManager().getPackageInfo(str, i11);
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> pkg： " + str + ", 获取pkgInfo并缓存");
                        f119387a.put(str, packageInfo);
                    } catch (PackageManager.NameNotFoundException unused) {
                        f119387a.put(str, null);
                        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> pkg: " + str + "，目标包未安装。");
                        packageInfo = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return packageInfo;
    }
}
