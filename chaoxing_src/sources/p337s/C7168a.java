package p337s;

import android.content.Context;
import anet.channel.monitor.C2457a;
import anet.channel.monitor.C2458b;
import anet.channel.monitor.C2462f;
import anet.channel.monitor.INetworkQualityChangeListener;
import anet.channel.monitor.NetworkSpeed;
import anet.channel.util.ALog;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C7168a {

    /* renamed from: a */
    public static final String f22502a = "anet.Monitor";

    /* renamed from: b */
    public static AtomicBoolean f22503b = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m23969a(INetworkQualityChangeListener iNetworkQualityChangeListener) {
        m23970b(iNetworkQualityChangeListener, null);
    }

    /* renamed from: c */
    public static NetworkSpeed m23971c() {
        NetworkSpeed networkSpeed = NetworkSpeed.Fast;
        try {
            return NetworkSpeed.valueOfCode(C2458b.m1529a().m1535b());
        } catch (Throwable th) {
            ALog.m1717e(f22502a, "getNetworkSpeed failed", null, th, new Object[0]);
            return networkSpeed;
        }
    }

    /* renamed from: f */
    public static synchronized void m23974f() {
        if (f22503b.compareAndSet(false, true)) {
            C2458b.m1529a().m1537d();
        }
    }

    @Deprecated
    /* renamed from: g */
    public static synchronized void m23975g(Context context) {
        m23974f();
    }

    /* renamed from: b */
    public static void m23970b(INetworkQualityChangeListener iNetworkQualityChangeListener, C2462f c2462f) {
        C2457a.m1524a().m1527a(iNetworkQualityChangeListener, c2462f);
    }

    /* renamed from: d */
    public static double m23972d() {
        return C2458b.m1529a().m1536c();
    }

    @Deprecated
    /* renamed from: e */
    public static anetwork.channel.monitor.speed.NetworkSpeed m23973e() {
        return anetwork.channel.monitor.speed.NetworkSpeed.valueOfCode(m23971c().getCode());
    }

    /* renamed from: h */
    public static void m23976h(INetworkQualityChangeListener iNetworkQualityChangeListener) {
        C2457a.m1524a().m1526a(iNetworkQualityChangeListener);
    }

    /* renamed from: i */
    public static void m23977i() {
        try {
            C2458b.m1529a().m1537d();
        } catch (Throwable th) {
            ALog.m1717e(f22502a, "start failed", null, th, new Object[0]);
        }
    }

    /* renamed from: j */
    public static void m23978j() {
        try {
            C2458b.m1529a().m1538e();
        } catch (Throwable th) {
            ALog.m1717e(f22502a, "stop failed", null, th, new Object[0]);
        }
    }
}
