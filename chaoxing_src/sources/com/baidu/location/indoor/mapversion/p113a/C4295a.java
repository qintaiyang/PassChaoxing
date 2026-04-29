package com.baidu.location.indoor.mapversion.p113a;

import com.baidu.location.BDLocation;
import com.baidu.location.indoor.C4284d;
import com.baidu.location.indoor.C4287g;
import com.baidu.location.indoor.mapversion.IndoorJni;
import com.baidu.location.indoor.mapversion.p114b.C4296a;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.baidu.location.indoor.mapversion.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4295a {

    /* renamed from: b */
    private static final Lock f10521b = new ReentrantLock();

    /* renamed from: a */
    public static boolean f10520a = false;

    /* renamed from: a */
    public static boolean m10883a() {
        return IndoorJni.loadJniSuccess;
    }

    /* renamed from: a */
    public static synchronized boolean m10884a(String str) {
        if (!m10883a()) {
            return false;
        }
        C4296a.d dVarM10916b = C4296a.m10890a().m10916b(str);
        double[][] dArrM10919c = C4296a.m10890a().m10919c(str);
        if (dVarM10916b == null) {
            return false;
        }
        dVarM10916b.m10923a("gcj02");
        short[][] sArr = dVarM10916b.f10553h;
        double d10 = dVarM10916b.m10922a().f10535a;
        double d11 = dVarM10916b.m10922a().f10536b;
        C4296a.d dVarM10918c = C4296a.m10890a().m10918c();
        if (dVarM10918c == null) {
            return false;
        }
        double dM10921a = dVarM10918c.m10921a(-dVarM10916b.m10922a().f10538d);
        double dM10924b = dVarM10918c.m10924b(-dVarM10916b.m10922a().f10540f);
        Lock lock = f10521b;
        lock.lock();
        try {
            C4296a.a aVar = dVarM10916b.f10552g;
            IndoorJni.setPfRdnt(str, sArr, d10, d11, (int) aVar.f10541g, (int) aVar.f10542h, dM10921a, dM10924b, dVarM10916b.f10548c);
            C4296a.a aVar2 = dVarM10916b.f10552g;
            IndoorJni.setPfGeoMap(dArrM10919c, str, (int) aVar2.f10541g, (int) aVar2.f10542h);
            lock.unlock();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
            } finally {
                f10521b.unlock();
            }
        }
        return true;
    }

    /* renamed from: a */
    private static double[] m10885a(double d10, double d11, double d12, double d13, String str, String str2, long j9, int i9, String str3) {
        String str4 = str;
        double[] dArr = {-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d};
        if (m10883a()) {
            if (str4 == null || "".equals(str4)) {
                str4 = "unknow";
            }
            String str5 = str4;
            Lock lock = f10521b;
            lock.lock();
            try {
                double[] pfBle = IndoorJni.setPfBle(d10, d11, d12, d13, str5, str2, j9, i9, str3);
                lock.unlock();
                return pfBle;
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    f10521b.unlock();
                }
            }
        }
        return dArr;
    }

    /* renamed from: b */
    public static void m10888b() {
        if (!m10883a()) {
            return;
        }
        Lock lock = f10521b;
        lock.lock();
        try {
            IndoorJni.initPf();
            lock.unlock();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
            } finally {
                f10521b.unlock();
            }
        }
    }

    /* renamed from: c */
    public static void m10889c() {
        if (!m10883a()) {
            return;
        }
        Lock lock = f10521b;
        lock.lock();
        try {
            IndoorJni.resetPf();
            lock.unlock();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
            } finally {
                f10521b.unlock();
            }
        }
    }

    /* renamed from: a */
    public static synchronized double[] m10886a(String str, double d10, double d11, double d12, String str2) {
        if (!m10883a()) {
            return null;
        }
        C4296a.d dVarM10918c = C4296a.m10890a().m10918c();
        double[] pfDr = {-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d};
        if (dVarM10918c != null) {
            Lock lock = f10521b;
            lock.lock();
            try {
                pfDr = IndoorJni.setPfDr(d11, d12, str2, System.currentTimeMillis());
                lock.unlock();
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    f10521b.unlock();
                }
            }
            if (pfDr[0] == 0.0d) {
                double dM10926c = dVarM10918c.m10926c(pfDr[1]);
                double dM10927d = dVarM10918c.m10927d(pfDr[2]);
                pfDr[1] = dM10926c;
                pfDr[2] = dM10927d;
            }
        }
        return pfDr;
    }

    /* renamed from: a */
    public static synchronized double[] m10887a(boolean z9, BDLocation bDLocation) {
        try {
            if (!m10883a()) {
                return null;
            }
            C4296a.d dVarM10918c = C4296a.m10890a().m10918c();
            double[] pfWf = {-1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d, -1.0d};
            if (dVarM10918c != null) {
                double dM10921a = dVarM10918c.m10921a(bDLocation.getLongitude());
                double dM10924b = dVarM10918c.m10924b(bDLocation.getLatitude());
                if (z9) {
                    String strM10720b = C4287g.m10720b(2);
                    if (strM10720b != null || !"".equals(strM10720b)) {
                        strM10720b = strM10720b.split("_")[0];
                    }
                    if (strM10720b == null || "".equals(strM10720b)) {
                        strM10720b = "unknow";
                    }
                    String str = strM10720b;
                    String strM10681e = C4284d.m10667a().m10681e();
                    if (strM10681e == null || "".equals(strM10681e)) {
                        strM10681e = "unknow";
                    }
                    String str2 = strM10681e;
                    str.toUpperCase();
                    int iM10713a = C4287g.m10713a(2);
                    String buildingName = bDLocation.getBuildingName();
                    if (buildingName == null || "".equals(buildingName)) {
                        buildingName = "unknown";
                    }
                    pfWf = m10885a(dM10921a, dM10924b, bDLocation.getRadius(), bDLocation.getAcc(), str, str2, System.currentTimeMillis(), iM10713a, buildingName);
                } else {
                    Lock lock = f10521b;
                    lock.lock();
                    try {
                        pfWf = IndoorJni.setPfWf(dM10921a, dM10924b, 8.0d, System.currentTimeMillis());
                    } catch (Throwable th) {
                        try {
                            th.printStackTrace();
                            lock = f10521b;
                        } catch (Throwable th2) {
                            f10521b.unlock();
                            throw th2;
                        }
                    }
                    lock.unlock();
                }
                if (pfWf[0] == 0.0d) {
                    double dM10926c = dVarM10918c.m10926c(pfWf[1]);
                    double dM10927d = dVarM10918c.m10927d(pfWf[2]);
                    pfWf[1] = dM10926c;
                    pfWf[2] = dM10927d;
                }
            }
            return pfWf;
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
