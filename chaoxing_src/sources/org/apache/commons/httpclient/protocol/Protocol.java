package org.apache.commons.httpclient.protocol;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.httpclient.util.LangUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Protocol {
    private static final Map PROTOCOLS = Collections.synchronizedMap(new HashMap());
    private int defaultPort;
    private String scheme;
    private boolean secure;
    private ProtocolSocketFactory socketFactory;

    public Protocol(String str, ProtocolSocketFactory protocolSocketFactory, int i11) {
        if (str == null) {
            throw new IllegalArgumentException("scheme is null");
        }
        if (protocolSocketFactory == null) {
            throw new IllegalArgumentException("socketFactory is null");
        }
        if (i11 <= 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("port is invalid: ");
            stringBuffer.append(i11);
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        this.scheme = str;
        this.socketFactory = protocolSocketFactory;
        this.defaultPort = i11;
        this.secure = protocolSocketFactory instanceof SecureProtocolSocketFactory;
    }

    public static Protocol getProtocol(String str) throws IllegalStateException {
        if (str == null) {
            throw new IllegalArgumentException("id is null");
        }
        Protocol protocol = (Protocol) PROTOCOLS.get(str);
        return protocol == null ? lazyRegisterProtocol(str) : protocol;
    }

    private static Protocol lazyRegisterProtocol(String str) throws IllegalStateException {
        if ("http".equals(str)) {
            Protocol protocol = new Protocol("http", DefaultProtocolSocketFactory.getSocketFactory(), 80);
            registerProtocol("http", protocol);
            return protocol;
        }
        if ("https".equals(str)) {
            Protocol protocol2 = new Protocol("https", (SecureProtocolSocketFactory) SSLProtocolSocketFactory.getSocketFactory(), 443);
            registerProtocol("https", protocol2);
            return protocol2;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("unsupported protocol: '");
        stringBuffer.append(str);
        stringBuffer.append("'");
        throw new IllegalStateException(stringBuffer.toString());
    }

    public static void registerProtocol(String str, Protocol protocol) {
        if (str == null) {
            throw new IllegalArgumentException("id is null");
        }
        if (protocol == null) {
            throw new IllegalArgumentException("protocol is null");
        }
        PROTOCOLS.put(str, protocol);
    }

    public static void unregisterProtocol(String str) {
        if (str == null) {
            throw new IllegalArgumentException("id is null");
        }
        PROTOCOLS.remove(str);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Protocol) {
            Protocol protocol = (Protocol) obj;
            if (this.defaultPort == protocol.getDefaultPort() && this.scheme.equalsIgnoreCase(protocol.getScheme()) && this.secure == protocol.isSecure() && this.socketFactory.equals(protocol.getSocketFactory())) {
                return true;
            }
        }
        return false;
    }

    public int getDefaultPort() {
        return this.defaultPort;
    }

    public String getScheme() {
        return this.scheme;
    }

    public ProtocolSocketFactory getSocketFactory() {
        return this.socketFactory;
    }

    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(17, this.defaultPort), this.scheme.toLowerCase()), this.secure), this.socketFactory);
    }

    public boolean isSecure() {
        return this.secure;
    }

    public int resolvePort(int i11) {
        return i11 <= 0 ? getDefaultPort() : i11;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.scheme);
        stringBuffer.append(Constants.COLON_SEPARATOR);
        stringBuffer.append(this.defaultPort);
        return stringBuffer.toString();
    }

    public Protocol(String str, SecureProtocolSocketFactory secureProtocolSocketFactory, int i11) {
        this(str, (ProtocolSocketFactory) secureProtocolSocketFactory, i11);
    }
}
