package com.baidu.location.indoor.mapversion;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.baidu.location.indoor.mapversion.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4820a {

    /* renamed from: a */
    private static Lock f12246a = new ReentrantLock();

    /* renamed from: a */
    public static synchronized String m14159a(int i11, float[] fArr, long j11) {
        String strPhs;
        f12246a.lock();
        strPhs = null;
        try {
            if (m14162c() && fArr != null && fArr.length >= 3) {
                strPhs = IndoorJni.phs(i11, fArr[0], fArr[1], fArr[2], j11);
            }
        } finally {
            try {
                f12246a.unlock();
                return strPhs;
            } catch (Throwable th2) {
            }
        }
        f12246a.unlock();
        return strPhs;
    }

    /* renamed from: a */
    public static void m14160a() {
        f12246a.lock();
        try {
            IndoorJni.startPdr();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: b */
    public static void m14161b() {
        f12246a.lock();
        try {
            IndoorJni.stopPdr();
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: c */
    public static boolean m14162c() {
        return IndoorJni.loadJniSuccess;
    }

    /* renamed from: d */
    public static float m14163d() {
        f12246a.lock();
        try {
            return IndoorJni.pgo();
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                f12246a.unlock();
                return -1.0f;
            } finally {
                f12246a.unlock();
            }
        }
    }
}
