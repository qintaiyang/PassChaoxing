package anet.channel.entity;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import anet.channel.strategy.IConnStrategy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.entity.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2442a {

    /* renamed from: a */
    public final IConnStrategy f1375a;

    /* renamed from: b */
    public int f1376b = 0;

    /* renamed from: c */
    public int f1377c = 0;

    /* renamed from: d */
    private String f1378d;

    /* renamed from: e */
    private String f1379e;

    /* renamed from: a */
    public String m1511a() {
        IConnStrategy iConnStrategy = this.f1375a;
        if (iConnStrategy != null) {
            return iConnStrategy.getIp();
        }
        return null;
    }

    /* renamed from: b */
    public int m1512b() {
        IConnStrategy iConnStrategy = this.f1375a;
        if (iConnStrategy != null) {
            return iConnStrategy.getPort();
        }
        return 0;
    }

    /* renamed from: c */
    public ConnType m1513c() {
        IConnStrategy iConnStrategy = this.f1375a;
        return iConnStrategy != null ? ConnType.valueOf(iConnStrategy.getProtocol()) : ConnType.HTTP;
    }

    /* renamed from: d */
    public int m1514d() {
        IConnStrategy iConnStrategy = this.f1375a;
        return (iConnStrategy == null || iConnStrategy.getConnectionTimeout() == 0) ? AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH : this.f1375a.getConnectionTimeout();
    }

    /* renamed from: e */
    public int m1515e() {
        IConnStrategy iConnStrategy = this.f1375a;
        return (iConnStrategy == null || iConnStrategy.getReadTimeout() == 0) ? AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH : this.f1375a.getReadTimeout();
    }

    /* renamed from: f */
    public String m1516f() {
        return this.f1378d;
    }

    /* renamed from: g */
    public int m1517g() {
        IConnStrategy iConnStrategy = this.f1375a;
        if (iConnStrategy != null) {
            return iConnStrategy.getHeartbeat();
        }
        return 45000;
    }

    /* renamed from: h */
    public String m1518h() {
        return this.f1379e;
    }

    public String toString() {
        return "ConnInfo [ip=" + m1511a() + ",port=" + m1512b() + ",type=" + m1513c() + ",hb" + m1517g() + "]";
    }

    public C2442a(String str, String str2, IConnStrategy iConnStrategy) {
        this.f1375a = iConnStrategy;
        this.f1378d = str;
        this.f1379e = str2;
    }
}
