package com.hyphenate.monitor;

import android.annotation.SuppressLint;
import android.net.TrafficStats;
import android.os.Process;
import com.hyphenate.util.EMLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi"})
/* renamed from: com.hyphenate.monitor.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28153a {

    /* renamed from: a */
    static final String f105687a = "net";

    /* renamed from: b */
    protected static C28153a f105688b;

    /* renamed from: c */
    static long f105689c;

    /* renamed from: d */
    static long f105690d;

    /* renamed from: e */
    static long f105691e;

    /* renamed from: f */
    static long f105692f;

    /* renamed from: g */
    static long f105693g;

    /* renamed from: h */
    static long f105694h;

    /* renamed from: i */
    static long f105695i;

    /* renamed from: j */
    static long f105696j;

    /* renamed from: k */
    static long f105697k;

    /* renamed from: l */
    static long f105698l;

    /* renamed from: m */
    static long f105699m;

    /* renamed from: n */
    static long f105700n;

    /* renamed from: o */
    static long f105701o;

    /* renamed from: p */
    static long f105702p;

    /* renamed from: q */
    static long f105703q;

    /* renamed from: r */
    static long f105704r;

    /* renamed from: s */
    static int f105705s;

    /* renamed from: t */
    static long f105706t;

    /* renamed from: u */
    static long f105707u;

    /* renamed from: v */
    static boolean f105708v;

    /* renamed from: d */
    public static void m113116d() {
        f105708v = false;
        m113114b();
    }

    /* renamed from: a */
    public static void m113113a() {
        long j11;
        if (f105708v) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j12 = (jCurrentTimeMillis - f105706t) / 1000;
            if (j12 == 0) {
                j12 = 1;
            }
            f105701o = TrafficStats.getUidRxBytes(f105705s);
            long uidTxBytes = TrafficStats.getUidTxBytes(f105705s);
            f105702p = uidTxBytes;
            long j13 = f105701o - f105689c;
            f105697k = j13;
            long j14 = uidTxBytes - f105690d;
            f105698l = j14;
            f105693g += j13;
            f105694h += j14;
            f105703q = TrafficStats.getUidRxPackets(f105705s);
            long uidTxPackets = TrafficStats.getUidTxPackets(f105705s);
            f105704r = uidTxPackets;
            long j15 = f105703q - f105691e;
            f105699m = j15;
            long j16 = uidTxPackets - f105692f;
            f105700n = j16;
            f105695i += j15;
            f105696j += j16;
            if (f105697k == 0 && f105698l == 0) {
                EMLog.m113210d("net", "no network traffice");
                return;
            }
            EMLog.m113210d("net", f105698l + " bytes send; " + f105697k + " bytes received in " + j12 + " sec");
            if (f105700n > 0) {
                StringBuilder sb2 = new StringBuilder();
                j11 = 1000;
                sb2.append(f105700n);
                sb2.append(" packets send; ");
                sb2.append(f105699m);
                sb2.append(" packets received in ");
                sb2.append(j12);
                sb2.append(" sec");
                EMLog.m113210d("net", sb2.toString());
            } else {
                j11 = 1000;
            }
            EMLog.m113210d("net", "total:" + f105694h + " bytes send; " + f105693g + " bytes received");
            if (f105696j > 0) {
                EMLog.m113210d("net", "total:" + f105696j + " packets send; " + f105695i + " packets received in " + ((System.currentTimeMillis() - f105707u) / j11));
            }
            f105689c = f105701o;
            f105690d = f105702p;
            f105691e = f105703q;
            f105692f = f105704r;
            f105706t = jCurrentTimeMillis;
        }
    }

    /* renamed from: b */
    public static void m113114b() {
        f105689c = TrafficStats.getUidRxBytes(f105705s);
        f105690d = TrafficStats.getUidTxBytes(f105705s);
        f105691e = TrafficStats.getUidRxPackets(f105705s);
        f105692f = TrafficStats.getUidTxPackets(f105705s);
        f105697k = 0L;
        f105698l = 0L;
        f105699m = 0L;
        f105700n = 0L;
        f105701o = 0L;
        f105702p = 0L;
        f105703q = 0L;
        f105704r = 0L;
        f105707u = System.currentTimeMillis();
        f105706t = System.currentTimeMillis();
    }

    /* renamed from: c */
    public static void m113115c() {
        f105705s = Process.myUid();
        m113114b();
        f105708v = true;
    }
}
