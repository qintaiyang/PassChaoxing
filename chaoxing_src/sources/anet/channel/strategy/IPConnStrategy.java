package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.strategy.C2701l;
import io.noties.markwon.ext.latex.C34207e;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class IPConnStrategy implements IConnStrategy, Serializable {
    public static final int SOURCE_AMDC = 0;
    public static final int SOURCE_CUSTOMIZED = 2;
    public static final int SOURCE_LOCAL_DNS = 1;
    public static final int TYPE_IP_TO_HOST = -1;
    public static final int TYPE_NORMAL = 1;
    public static final int TYPE_STATIC_BANDWITDH = 0;

    /* renamed from: a */
    volatile int f2305a = 1;

    /* renamed from: b */
    volatile int f2306b = 1;

    /* renamed from: c */
    transient boolean f2307c;
    public volatile int cto;
    public volatile int heartbeat;

    /* renamed from: ip */
    public final String f2308ip;
    public final int port;
    public final ConnProtocol protocol;
    public volatile int retry;
    public volatile int rto;

    /* renamed from: a */
    public static IPConnStrategy m2569a(String str, C2701l.a aVar) {
        ConnProtocol connProtocolValueOf = ConnProtocol.valueOf(aVar);
        if (connProtocolValueOf == null) {
            return null;
        }
        return m2568a(str, aVar.f2376a, connProtocolValueOf, aVar.f2378c, aVar.f2379d, aVar.f2380e, aVar.f2381f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof IPConnStrategy)) {
            IPConnStrategy iPConnStrategy = (IPConnStrategy) obj;
            if (this.port == iPConnStrategy.port && this.f2308ip.equals(iPConnStrategy.f2308ip) && this.protocol.equals(iPConnStrategy.protocol)) {
                return true;
            }
        }
        return false;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getConnectionTimeout() {
        return this.cto;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getHeartbeat() {
        return this.heartbeat;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public String getIp() {
        return this.f2308ip;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getIpSource() {
        return this.f2306b;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getIpType() {
        return this.f2305a;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getPort() {
        return this.port;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public ConnProtocol getProtocol() {
        return this.protocol;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getReadTimeout() {
        return this.rto;
    }

    @Override // anet.channel.strategy.IConnStrategy
    public int getRetryTimes() {
        return this.retry;
    }

    public int hashCode() {
        return ((((527 + this.f2308ip.hashCode()) * 31) + this.port) * 31) + this.protocol.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append('{');
        sb2.append(this.f2308ip);
        if (this.f2305a == 0) {
            sb2.append("(*)");
        }
        sb2.append(C34207e.f129636e);
        sb2.append(this.port);
        sb2.append(C34207e.f129636e);
        sb2.append(this.protocol);
        sb2.append('}');
        return sb2.toString();
    }

    private IPConnStrategy(String str, int i11, ConnProtocol connProtocol, int i12, int i13, int i14, int i15) {
        this.f2308ip = str;
        this.port = i11;
        this.protocol = connProtocol;
        this.cto = i12;
        this.rto = i13;
        this.retry = i14;
        this.heartbeat = i15;
    }

    /* renamed from: a */
    public static IPConnStrategy m2568a(String str, int i11, ConnProtocol connProtocol, int i12, int i13, int i14, int i15) {
        if (TextUtils.isEmpty(str) || connProtocol == null || i11 <= 0) {
            return null;
        }
        return new IPConnStrategy(str, i11, connProtocol, i12, i13, i14, i15);
    }

    public int getUniqueId() {
        return hashCode();
    }
}
