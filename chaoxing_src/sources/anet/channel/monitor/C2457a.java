package anet.channel.monitor;

import anet.channel.util.ALog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.monitor.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2457a {

    /* renamed from: a */
    private static volatile C2457a f1418a;

    /* renamed from: b */
    private Map<INetworkQualityChangeListener, C2462f> f1419b = new ConcurrentHashMap();

    /* renamed from: c */
    private C2462f f1420c = new C2462f();

    /* renamed from: a */
    public static C2457a m1524a() {
        if (f1418a == null) {
            synchronized (C2457a.class) {
                try {
                    if (f1418a == null) {
                        f1418a = new C2457a();
                    }
                } finally {
                }
            }
        }
        return f1418a;
    }

    private C2457a() {
    }

    /* renamed from: a */
    public void m1527a(INetworkQualityChangeListener iNetworkQualityChangeListener, C2462f c2462f) {
        if (iNetworkQualityChangeListener == null) {
            ALog.m1718e("BandWidthListenerHelp", "listener is null", null, new Object[0]);
            return;
        }
        if (c2462f == null) {
            this.f1420c.f1453b = System.currentTimeMillis();
            this.f1419b.put(iNetworkQualityChangeListener, this.f1420c);
        } else {
            c2462f.f1453b = System.currentTimeMillis();
            this.f1419b.put(iNetworkQualityChangeListener, c2462f);
        }
    }

    /* renamed from: a */
    public void m1526a(INetworkQualityChangeListener iNetworkQualityChangeListener) {
        this.f1419b.remove(iNetworkQualityChangeListener);
    }

    /* renamed from: a */
    public void m1525a(double d10) {
        boolean zM1542a;
        for (Map.Entry<INetworkQualityChangeListener, C2462f> entry : this.f1419b.entrySet()) {
            INetworkQualityChangeListener key = entry.getKey();
            C2462f value = entry.getValue();
            if (key != null && value != null && !value.m1543b() && value.f1452a != (zM1542a = value.m1542a(d10))) {
                value.f1452a = zM1542a;
                key.onNetworkQualityChanged(zM1542a ? NetworkSpeed.Slow : NetworkSpeed.Fast);
            }
        }
    }
}
