package anet.channel.entity;

import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.strategy.ConnProtocol;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFolderAdapter;
import com.p457uc.crashsdk.export.LogType;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ConnType {
    public static final String H2S = "h2s";
    public static final String HTTP2 = "http2";
    public static final String HTTP3 = "http3";
    public static final String HTTP3_1RTT = "http3_1rtt";
    public static final String HTTP3_PLAIN = "http3plain";
    public static final String PK_ACS = "acs";
    public static final String PK_AUTO = "auto";
    public static final String PK_CDN = "cdn";
    public static final String PK_OPEN = "open";
    public static final String QUIC = "quic";
    public static final String QUIC_PLAIN = "quicplain";
    public static final String RTT_0 = "0rtt";
    public static final String RTT_1 = "1rtt";
    public static final String SPDY = "spdy";
    private String name;
    private String publicKey;
    private int spdyProtocol;
    public static ConnType HTTP = new ConnType("http");
    public static ConnType HTTPS = new ConnType("https");
    private static Map<ConnProtocol, ConnType> connTypeMap = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Deprecated
    public enum TypeLevel {
        SPDY,
        HTTP
    }

    public static ConnType valueOf(ConnProtocol connProtocol) {
        if (connProtocol == null) {
            return null;
        }
        if ("http".equalsIgnoreCase(connProtocol.protocol)) {
            return HTTP;
        }
        if ("https".equalsIgnoreCase(connProtocol.protocol)) {
            return HTTPS;
        }
        synchronized (connTypeMap) {
            try {
                if (connTypeMap.containsKey(connProtocol)) {
                    return connTypeMap.get(connProtocol);
                }
                ConnType connType = new ConnType(connProtocol.toString());
                connType.publicKey = connProtocol.publicKey;
                if (HTTP2.equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol |= 8;
                } else if (SPDY.equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol |= 2;
                } else if (H2S.equals(connProtocol.protocol)) {
                    connType.spdyProtocol = 40;
                } else if (QUIC.equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol = 12;
                } else if (QUIC_PLAIN.equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol = 32780;
                } else if (HTTP3.equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol = 256;
                } else if (HTTP3_1RTT.equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol = LogType.UNEXP_EXIT;
                } else if (HTTP3_PLAIN.equalsIgnoreCase(connProtocol.protocol)) {
                    connType.spdyProtocol = CloudFolderAdapter.f35703j;
                }
                if (connType.spdyProtocol == 0) {
                    return null;
                }
                if (!TextUtils.isEmpty(connProtocol.publicKey)) {
                    connType.spdyProtocol |= 128;
                    if (RTT_1.equalsIgnoreCase(connProtocol.rtt)) {
                        connType.spdyProtocol |= 8192;
                    } else {
                        if (!RTT_0.equalsIgnoreCase(connProtocol.rtt)) {
                            return null;
                        }
                        connType.spdyProtocol |= 4096;
                    }
                }
                connTypeMap.put(connProtocol, connType);
                return connType;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private int getPriority() {
        int i11 = this.spdyProtocol;
        if ((i11 & 8) != 0) {
            return 0;
        }
        return (i11 & 2) != 0 ? 1 : 2;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ConnType)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return this.name.equals(((ConnType) obj).name);
    }

    public int getTnetConType() {
        return this.spdyProtocol;
    }

    public int getTnetPublicKey(boolean z11) {
        if (PK_CDN.equals(this.publicKey)) {
            return 1;
        }
        if (GlobalAppRuntimeInfo.getEnv() == ENV.TEST) {
            return 0;
        }
        if ("open".equals(this.publicKey)) {
            return z11 ? 11 : 10;
        }
        if (PK_ACS.equals(this.publicKey)) {
            return z11 ? 4 : 3;
        }
        return -1;
    }

    public int getType() {
        return (equals(HTTP) || equals(HTTPS)) ? C2640c.f2114b : C2640c.f2113a;
    }

    public boolean isH2S() {
        return this.spdyProtocol == 40;
    }

    public boolean isHTTP3() {
        int i11 = this.spdyProtocol;
        return i11 == 256 || i11 == 8448 || i11 == 33024;
    }

    public boolean isHttpType() {
        return equals(HTTP) || equals(HTTPS);
    }

    public boolean isPublicKeyAuto() {
        return "auto".equals(this.publicKey);
    }

    public boolean isQuic() {
        return (this.spdyProtocol & 4) != 0;
    }

    public boolean isSSL() {
        int i11 = this.spdyProtocol;
        return (i11 & 128) != 0 || (i11 & 32) != 0 || i11 == 12 || i11 == 256 || i11 == 8448 || equals(HTTPS);
    }

    public String toString() {
        return this.name;
    }

    private ConnType(String str) {
        this.name = str;
    }

    public static int compare(ConnType connType, ConnType connType2) {
        return connType.getPriority() - connType2.getPriority();
    }

    @Deprecated
    public TypeLevel getTypeLevel() {
        if (isHttpType()) {
            return TypeLevel.HTTP;
        }
        return TypeLevel.SPDY;
    }
}
