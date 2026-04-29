package anet.channel.monitor;

import anet.channel.util.ALog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.monitor.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2652a {

    /* renamed from: a */
    private static volatile C2652a f2148a;

    /* renamed from: b */
    private Map<INetworkQualityChangeListener, C2657f> f2149b = new ConcurrentHashMap();

    /* renamed from: c */
    private C2657f f2150c = new C2657f();

    /* renamed from: a */
    public static C2652a m2460a() {
        if (f2148a == null) {
            synchronized (C2652a.class) {
                try {
                    if (f2148a == null) {
                        f2148a = new C2652a();
                    }
                } finally {
                }
            }
        }
        return f2148a;
    }

    private C2652a() {
    }

    /* renamed from: a */
    public void m2463a(INetworkQualityChangeListener iNetworkQualityChangeListener, C2657f c2657f) {
        if (iNetworkQualityChangeListener == null) {
            ALog.m2654e("BandWidthListenerHelp", "listener is null", null, new Object[0]);
            return;
        }
        if (c2657f == null) {
            this.f2150c.f2183b = System.currentTimeMillis();
            this.f2149b.put(iNetworkQualityChangeListener, this.f2150c);
        } else {
            c2657f.f2183b = System.currentTimeMillis();
            this.f2149b.put(iNetworkQualityChangeListener, c2657f);
        }
    }

    /* renamed from: a */
    public void m2462a(INetworkQualityChangeListener iNetworkQualityChangeListener) {
        this.f2149b.remove(iNetworkQualityChangeListener);
    }

    /* renamed from: a */
    public void m2461a(double d11) {
        boolean zM2478a;
        for (Map.Entry<INetworkQualityChangeListener, C2657f> entry : this.f2149b.entrySet()) {
            INetworkQualityChangeListener key = entry.getKey();
            C2657f value = entry.getValue();
            if (key != null && value != null && !value.m2479b() && value.f2182a != (zM2478a = value.m2478a(d11))) {
                value.f2182a = zM2478a;
                key.onNetworkQualityChanged(zM2478a ? NetworkSpeed.Slow : NetworkSpeed.Fast);
            }
        }
    }
}
