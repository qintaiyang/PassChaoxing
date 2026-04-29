package com.baidu.location.indoor.mapversion.p146a;

import com.baidu.location.BDLocation;
import com.baidu.location.indoor.C4810d;
import com.baidu.location.indoor.C4813g;
import com.baidu.location.indoor.mapversion.IndoorJni;
import com.baidu.location.indoor.mapversion.p147b.C4822a;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.baidu.location.indoor.mapversion.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4821a {

    /* renamed from: b */
    private static final Lock f12248b = new ReentrantLock();

    /* renamed from: a */
    public static boolean f12247a = false;

    /* renamed from: a */
    public static boolean m14164a() {
        return IndoorJni.loadJniSuccess;
    }

    /* renamed from: a */
    public static synchronized boolean m14165a(String str) {
        if (!m14164a()) {
            return false;
        }
        C4822a.d dVarM14197b = C4822a.m14171a().m14197b(str);
        double[][] dArrM14200c = C4822a.m14171a().m14200c(str);
        if (dVarM14197b == null) {
            return false;
        }
        dVarM14197b.m14204a("gcj02");
        short[][] sArr = dVarM14197b.f12280h;
        double d11 = dVarM14197b.m14203a().f12262a;
        double d12 = dVarM14197b.m14203a().f12263b;
        C4822a.d dVarM14199c = C4822a.m14171a().m14199c();
        if (dVarM14199c == null) {
            return false;
        }
        double dM14202a = dVarM14199c.m14202a(-dVarM14197b.m14203a().f12265d);
        double dM14205b = dVarM14199c.m14205b(-dVarM14197b.m14203a().f12267f);
        Lock lock = f12248b;
        lock.lock();
        try {
            C4822a.a aVar = dVarM14197b.f12279g;
            IndoorJni.setPfRdnt(str, sArr, d11, d12, (int) aVar.f12268g, (int) aVar.f12269h, dM14202a, dM14205b, dVarM14197b.f12275c);
            C4822a.a aVar2 = dVarM14197b.f12279g;
            IndoorJni.setPfGeoMap(dArrM14200c, str, (int) aVar2.f12268g, (int) aVar2.f12269h);
            lock.unlock();
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
            } finally {
                f12248b.unlock();
            }
        }
        return true;
    }

    /* renamed from: a */
    private static double[] m14166a(double d11, double d12, double d13, double d14, String str, String str2, long j11, int i11, String str3) {
        String str4 = str;
        double[] dArr = {-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d};
        if (m14164a()) {
            if (str4 == null || "".equals(str4)) {
                str4 = "unknow";
            }
            String str5 = str4;
            Lock lock = f12248b;
            lock.lock();
            try {
                double[] pfBle = IndoorJni.setPfBle(d11, d12, d13, d14, str5, str2, j11, i11, str3);
                lock.unlock();
                return pfBle;
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                } finally {
                    f12248b.unlock();
                }
            }
        }
        return dArr;
    }

    /* renamed from: b */
    public static void m14169b() {
        if (!m14164a()) {
            return;
        }
        Lock lock = f12248b;
        lock.lock();
        try {
            IndoorJni.initPf();
            lock.unlock();
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
            } finally {
                f12248b.unlock();
            }
        }
    }

    /* renamed from: c */
    public static void m14170c() {
        if (!m14164a()) {
            return;
        }
        Lock lock = f12248b;
        lock.lock();
        try {
            IndoorJni.resetPf();
            lock.unlock();
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
            } finally {
                f12248b.unlock();
            }
        }
    }

    /* renamed from: a */
    public static synchronized double[] m14167a(String str, double d11, double d12, double d13, String str2) {
        if (!m14164a()) {
            return null;
        }
        C4822a.d dVarM14199c = C4822a.m14171a().m14199c();
        double[] pfDr = {-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d};
        if (dVarM14199c != null) {
            Lock lock = f12248b;
            lock.lock();
            try {
                pfDr = IndoorJni.setPfDr(d12, d13, str2, System.currentTimeMillis());
                lock.unlock();
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                } finally {
                    f12248b.unlock();
                }
            }
            if (pfDr[0] == 0.0d) {
                double dM14207c = dVarM14199c.m14207c(pfDr[1]);
                double dM14208d = dVarM14199c.m14208d(pfDr[2]);
                pfDr[1] = dM14207c;
                pfDr[2] = dM14208d;
            }
        }
        return pfDr;
    }

    /* renamed from: a */
    public static synchronized double[] m14168a(boolean z11, BDLocation bDLocation) {
        try {
            if (!m14164a()) {
                return null;
            }
            C4822a.d dVarM14199c = C4822a.m14171a().m14199c();
            double[] pfWf = {-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d};
            if (dVarM14199c != null) {
                double dM14202a = dVarM14199c.m14202a(bDLocation.getLongitude());
                double dM14205b = dVarM14199c.m14205b(bDLocation.getLatitude());
                if (z11) {
                    String strM14001b = C4813g.m14001b(2);
                    if (strM14001b != null || !"".equals(strM14001b)) {
                        strM14001b = strM14001b.split("_")[0];
                    }
                    if (strM14001b == null || "".equals(strM14001b)) {
                        strM14001b = "unknow";
                    }
                    String str = strM14001b;
                    String strM13962e = C4810d.m13948a().m13962e();
                    if (strM13962e == null || "".equals(strM13962e)) {
                        strM13962e = "unknow";
                    }
                    String str2 = strM13962e;
                    str.toUpperCase();
                    int iM13994a = C4813g.m13994a(2);
                    String buildingName = bDLocation.getBuildingName();
                    if (buildingName == null || "".equals(buildingName)) {
                        buildingName = "unknown";
                    }
                    pfWf = m14166a(dM14202a, dM14205b, bDLocation.getRadius(), bDLocation.getAcc(), str, str2, System.currentTimeMillis(), iM13994a, buildingName);
                } else {
                    Lock lock = f12248b;
                    lock.lock();
                    try {
                        pfWf = IndoorJni.setPfWf(dM14202a, dM14205b, 8.0d, System.currentTimeMillis());
                    } catch (Throwable th2) {
                        try {
                            th2.printStackTrace();
                            lock = f12248b;
                        } catch (Throwable th3) {
                            f12248b.unlock();
                            throw th3;
                        }
                    }
                    lock.unlock();
                }
                if (pfWf[0] == 0.0d) {
                    double dM14207c = dVarM14199c.m14207c(pfWf[1]);
                    double dM14208d = dVarM14199c.m14208d(pfWf[2]);
                    pfWf[1] = dM14207c;
                    pfWf[2] = dM14208d;
                }
            }
            return pfWf;
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
