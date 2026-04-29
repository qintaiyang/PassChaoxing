package p936s;

import android.content.Context;
import anet.channel.monitor.C2652a;
import anet.channel.monitor.C2653b;
import anet.channel.monitor.C2657f;
import anet.channel.monitor.INetworkQualityChangeListener;
import anet.channel.monitor.NetworkSpeed;
import anet.channel.util.ALog;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C39959a {

    /* renamed from: a */
    public static final String f145746a = "anet.Monitor";

    /* renamed from: b */
    public static AtomicBoolean f145747b = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m162456a(INetworkQualityChangeListener iNetworkQualityChangeListener) {
        m162457b(iNetworkQualityChangeListener, null);
    }

    /* renamed from: c */
    public static NetworkSpeed m162458c() {
        NetworkSpeed networkSpeed = NetworkSpeed.Fast;
        try {
            return NetworkSpeed.valueOfCode(C2653b.m2465a().m2471b());
        } catch (Throwable th2) {
            ALog.m2653e(f145746a, "getNetworkSpeed failed", null, th2, new Object[0]);
            return networkSpeed;
        }
    }

    /* renamed from: f */
    public static synchronized void m162461f() {
        if (f145747b.compareAndSet(false, true)) {
            C2653b.m2465a().m2473d();
        }
    }

    @Deprecated
    /* renamed from: g */
    public static synchronized void m162462g(Context context) {
        m162461f();
    }

    /* renamed from: b */
    public static void m162457b(INetworkQualityChangeListener iNetworkQualityChangeListener, C2657f c2657f) {
        C2652a.m2460a().m2463a(iNetworkQualityChangeListener, c2657f);
    }

    /* renamed from: d */
    public static double m162459d() {
        return C2653b.m2465a().m2472c();
    }

    @Deprecated
    /* renamed from: e */
    public static anetwork.channel.monitor.speed.NetworkSpeed m162460e() {
        return anetwork.channel.monitor.speed.NetworkSpeed.valueOfCode(m162458c().getCode());
    }

    /* renamed from: h */
    public static void m162463h(INetworkQualityChangeListener iNetworkQualityChangeListener) {
        C2652a.m2460a().m2462a(iNetworkQualityChangeListener);
    }

    /* renamed from: i */
    public static void m162464i() {
        try {
            C2653b.m2465a().m2473d();
        } catch (Throwable th2) {
            ALog.m2653e(f145746a, "start failed", null, th2, new Object[0]);
        }
    }

    /* renamed from: j */
    public static void m162465j() {
        try {
            C2653b.m2465a().m2474e();
        } catch (Throwable th2) {
            ALog.m2653e(f145746a, "stop failed", null, th2, new Object[0]);
        }
    }
}
