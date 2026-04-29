package com.baidu.location.indoor;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.baidu.location.indoor.mapversion.IndoorJni;
import com.baidu.location.p110h.C4280i;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.baidu.location.indoor.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4287g {

    /* renamed from: a */
    private static Lock f10325a = new ReentrantLock();

    /* renamed from: b */
    private static final byte[] f10326b = {100, 101, 102, 103, 104, InterfaceC3351j.a.f6129s0, 112, 113, 114, 115, 116, 117, 118, 119, InterfaceC3351j.a.f6137w0, InterfaceC3351j.a.f6139x0};

    /* renamed from: c */
    private static boolean f10327c = false;

    /* renamed from: a */
    public static int m10713a(int i9) {
        if (!m10717a()) {
            return -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f10325a.lock();
        try {
            return IndoorJni.getInout(jCurrentTimeMillis, i9);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                return -1;
            } finally {
                f10325a.unlock();
            }
        }
    }

    /* renamed from: b */
    public static String m10719b() {
        if (!m10717a()) {
            return "";
        }
        f10325a.lock();
        try {
            String buildingId = IndoorJni.getBuildingId(System.currentTimeMillis());
            f10325a.unlock();
            return buildingId;
        } catch (Throwable unused) {
            f10325a.unlock();
            return "";
        }
    }

    /* renamed from: a */
    public static void m10714a(double d10, double d11, float f10, float f11, float f12, double d12, int i9, long j9) {
        if (m10717a()) {
            f10325a.lock();
            try {
                IndoorJni.setGps(d10, d11, f10, f11, f12, d12, i9, j9);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    /* renamed from: b */
    public static String m10720b(int i9) {
        if (!m10717a()) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f10325a.lock();
        try {
            return IndoorJni.getFloor(jCurrentTimeMillis, i9);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                return "";
            } finally {
                f10325a.unlock();
            }
        }
    }

    /* renamed from: a */
    public static void m10715a(double d10, double d11, String str, int i9, long j9, int i10) {
        if (m10717a()) {
            if (str == null || "".equals(str)) {
                str = "unknow";
            }
            String str2 = str;
            f10325a.lock();
            try {
                IndoorJni.setBleLoc4Scenario(d10, d11, str2, i9, j9, i10);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    /* renamed from: a */
    public static void m10716a(float f10, long j9) {
        if (m10717a()) {
            f10325a.lock();
            try {
                IndoorJni.setBarometers(f10, j9);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m10717a() {
        return IndoorJni.loadJniSuccess;
    }

    /* renamed from: a */
    public static String[] m10718a(int i9, int i10, String str) {
        String[] strArr = new String[0];
        byte[] bArrM10612d = C4280i.m10612d(str);
        if (m10717a()) {
            try {
                return IndoorJni.decrypt(i9, i10, bArrM10612d, f10326b).split(",");
            } catch (Throwable unused) {
            }
        }
        return strArr;
    }
}
