package com.baidu.location.p102b;

import com.baidu.location.indoor.mapversion.IndoorJni;
import com.baidu.platform.comapi.map.MapController;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.baidu.location.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4151d {

    /* renamed from: a */
    private static final Lock f9090a = new ReentrantLock();

    /* renamed from: a */
    public static int m9632a(String str) {
        if (str != null && !"".equals(str) && m9634a()) {
            Lock lock = f9090a;
            lock.lock();
            try {
                int gpsStatus = IndoorJni.getGpsStatus(0, str);
                lock.unlock();
                return gpsStatus;
            } catch (Throwable unused) {
                f9090a.unlock();
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static int m9633a(String str, String str2) {
        if (str == null || "".equals(str)) {
            return -100;
        }
        if (str2 == null || "".equals(str2)) {
            str2 = MapController.DEFAULT_LAYER_TAG;
        }
        if (!m9634a()) {
            return -101;
        }
        Lock lock = f9090a;
        lock.lock();
        try {
            int iInitGpsChecker = IndoorJni.initGpsChecker(0, str, str2);
            lock.unlock();
            return iInitGpsChecker;
        } catch (Throwable unused) {
            f9090a.unlock();
            return -101;
        }
    }

    /* renamed from: a */
    public static boolean m9634a() {
        return IndoorJni.loadJniSuccess;
    }

    /* renamed from: b */
    public static int m9635b() {
        if (m9634a()) {
            Lock lock = f9090a;
            lock.lock();
            try {
                int iDestroyGpsChecker = IndoorJni.destroyGpsChecker();
                lock.unlock();
                return iDestroyGpsChecker;
            } catch (Throwable unused) {
                f9090a.unlock();
                return 0;
            }
        }
        return 0;
    }
}
