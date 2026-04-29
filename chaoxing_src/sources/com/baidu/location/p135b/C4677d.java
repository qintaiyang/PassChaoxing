package com.baidu.location.p135b;

import com.baidu.location.indoor.mapversion.IndoorJni;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.baidu.location.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4677d {

    /* renamed from: a */
    private static final Lock f10817a = new ReentrantLock();

    /* renamed from: a */
    public static int m12913a(String str) {
        if (str != null && !"".equals(str) && m12915a()) {
            Lock lock = f10817a;
            lock.lock();
            try {
                int gpsStatus = IndoorJni.getGpsStatus(0, str);
                lock.unlock();
                return gpsStatus;
            } catch (Throwable unused) {
                f10817a.unlock();
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static int m12914a(String str, String str2) {
        if (str == null || "".equals(str)) {
            return -100;
        }
        if (str2 == null || "".equals(str2)) {
            str2 = "default";
        }
        if (!m12915a()) {
            return -101;
        }
        Lock lock = f10817a;
        lock.lock();
        try {
            int iInitGpsChecker = IndoorJni.initGpsChecker(0, str, str2);
            lock.unlock();
            return iInitGpsChecker;
        } catch (Throwable unused) {
            f10817a.unlock();
            return -101;
        }
    }

    /* renamed from: a */
    public static boolean m12915a() {
        return IndoorJni.loadJniSuccess;
    }

    /* renamed from: b */
    public static int m12916b() {
        if (m12915a()) {
            Lock lock = f10817a;
            lock.lock();
            try {
                int iDestroyGpsChecker = IndoorJni.destroyGpsChecker();
                lock.unlock();
                return iDestroyGpsChecker;
            } catch (Throwable unused) {
                f10817a.unlock();
                return 0;
            }
        }
        return 0;
    }
}
