package com.baidu.location.indoor.mapversion;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.baidu.location.indoor.mapversion.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4294a {

    /* renamed from: a */
    private static Lock f10519a = new ReentrantLock();

    /* renamed from: a */
    public static synchronized String m10878a(int i9, float[] fArr, long j9) {
        String strPhs;
        f10519a.lock();
        strPhs = null;
        try {
            if (m10881c() && fArr != null && fArr.length >= 3) {
                strPhs = IndoorJni.phs(i9, fArr[0], fArr[1], fArr[2], j9);
            }
        } finally {
            try {
                f10519a.unlock();
                return strPhs;
            } catch (Throwable th) {
            }
        }
        f10519a.unlock();
        return strPhs;
    }

    /* renamed from: a */
    public static void m10879a() {
        f10519a.lock();
        try {
            IndoorJni.startPdr();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: b */
    public static void m10880b() {
        f10519a.lock();
        try {
            IndoorJni.stopPdr();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: c */
    public static boolean m10881c() {
        return IndoorJni.loadJniSuccess;
    }

    /* renamed from: d */
    public static float m10882d() {
        f10519a.lock();
        try {
            return IndoorJni.pgo();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                f10519a.unlock();
                return -1.0f;
            } finally {
                f10519a.unlock();
            }
        }
    }
}
