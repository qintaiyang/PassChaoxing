package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.strategy.C2701l;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ConnProtocol implements Serializable {
    private static final long serialVersionUID = -3523201990674557001L;
    final int isHttp;
    public final String name;
    public final String protocol;
    public final String publicKey;
    public final String rtt;
    private static Map<String, ConnProtocol> protocolMap = new HashMap();
    public static final ConnProtocol HTTP = valueOf("http", null, null);
    public static final ConnProtocol HTTPS = valueOf("https", null, null);

    public static ConnProtocol valueOf(C2701l.a aVar) {
        if (aVar == null) {
            return null;
        }
        return valueOf(aVar.f2377b, aVar.f2382g, aVar.f2383h);
    }

    @Deprecated
    public static ConnProtocol valueOf(String str, String str2, String str3, @Deprecated boolean z11) {
        return valueOf(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ConnProtocol)) {
            return false;
        }
        return this.name.equals(((ConnProtocol) obj).name);
    }

    public int hashCode() {
        int iHashCode = 527 + this.protocol.hashCode();
        String str = this.rtt;
        if (str != null) {
            iHashCode = (iHashCode * 31) + str.hashCode();
        }
        String str2 = this.publicKey;
        return str2 != null ? (iHashCode * 31) + str2.hashCode() : iHashCode;
    }

    public String toString() {
        return this.name;
    }

    private ConnProtocol(String str, String str2, String str3, String str4) {
        int i11;
        this.name = str;
        this.protocol = str2;
        this.rtt = str3;
        this.publicKey = str4;
        if (!"http".equalsIgnoreCase(str2) && !"https".equalsIgnoreCase(str2)) {
            i11 = 0;
        } else {
            i11 = 1;
        }
        this.isHttp = i11;
    }

    private static String buildName(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(18);
        sb2.append(str);
        if (!TextUtils.isEmpty(str2)) {
            sb2.append("_");
            sb2.append(str2);
        } else {
            sb2.append("_0rtt");
        }
        sb2.append("_");
        sb2.append(str3);
        return sb2.toString();
    }

    public static ConnProtocol valueOf(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strBuildName = buildName(str, str2, str3);
        synchronized (protocolMap) {
            try {
                if (protocolMap.containsKey(strBuildName)) {
                    return protocolMap.get(strBuildName);
                }
                ConnProtocol connProtocol = new ConnProtocol(strBuildName, str, str2, str3);
                protocolMap.put(strBuildName, connProtocol);
                return connProtocol;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
