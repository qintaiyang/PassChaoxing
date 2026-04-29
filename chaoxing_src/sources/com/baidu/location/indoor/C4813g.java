package com.baidu.location.indoor;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.baidu.location.indoor.mapversion.IndoorJni;
import com.baidu.location.p143h.C4806i;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.baidu.location.indoor.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4813g {

    /* renamed from: a */
    private static Lock f12052a = new ReentrantLock();

    /* renamed from: b */
    private static final byte[] f12053b = {100, 101, 102, 103, 104, InterfaceC3877j.a.f7856s0, ISO7816.INS_MANAGE_CHANNEL, 113, 114, 115, 116, 117, 118, 119, InterfaceC3877j.a.f7864w0, InterfaceC3877j.a.f7866x0};

    /* renamed from: c */
    private static boolean f12054c = false;

    /* renamed from: a */
    public static int m13994a(int i11) {
        if (!m13998a()) {
            return -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f12052a.lock();
        try {
            return IndoorJni.getInout(jCurrentTimeMillis, i11);
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                return -1;
            } finally {
                f12052a.unlock();
            }
        }
    }

    /* renamed from: b */
    public static String m14000b() {
        if (!m13998a()) {
            return "";
        }
        f12052a.lock();
        try {
            String buildingId = IndoorJni.getBuildingId(System.currentTimeMillis());
            f12052a.unlock();
            return buildingId;
        } catch (Throwable unused) {
            f12052a.unlock();
            return "";
        }
    }

    /* renamed from: a */
    public static void m13995a(double d11, double d12, float f11, float f12, float f13, double d13, int i11, long j11) {
        if (m13998a()) {
            f12052a.lock();
            try {
                IndoorJni.setGps(d11, d12, f11, f12, f13, d13, i11, j11);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    /* renamed from: b */
    public static String m14001b(int i11) {
        if (!m13998a()) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f12052a.lock();
        try {
            return IndoorJni.getFloor(jCurrentTimeMillis, i11);
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                return "";
            } finally {
                f12052a.unlock();
            }
        }
    }

    /* renamed from: a */
    public static void m13996a(double d11, double d12, String str, int i11, long j11, int i12) {
        if (m13998a()) {
            if (str == null || "".equals(str)) {
                str = "unknow";
            }
            String str2 = str;
            f12052a.lock();
            try {
                IndoorJni.setBleLoc4Scenario(d11, d12, str2, i11, j11, i12);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    /* renamed from: a */
    public static void m13997a(float f11, long j11) {
        if (m13998a()) {
            f12052a.lock();
            try {
                IndoorJni.setBarometers(f11, j11);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m13998a() {
        return IndoorJni.loadJniSuccess;
    }

    /* renamed from: a */
    public static String[] m13999a(int i11, int i12, String str) {
        String[] strArr = new String[0];
        byte[] bArrM13893d = C4806i.m13893d(str);
        if (m13998a()) {
            try {
                return IndoorJni.decrypt(i11, i12, bArrM13893d, f12053b).split(",");
            } catch (Throwable unused) {
            }
        }
        return strArr;
    }
}
