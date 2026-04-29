package org.apache.commons.httpclient;

import anet.channel.util.HttpConstant;
import org.apache.commons.httpclient.protocol.Protocol;
import org.apache.commons.httpclient.util.LangUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpHost implements Cloneable {
    private String hostname;
    private int port;
    private Protocol protocol;

    public HttpHost(String str, int i11, Protocol protocol) {
        this.hostname = null;
        this.port = -1;
        this.protocol = null;
        if (str == null) {
            throw new IllegalArgumentException("Host name may not be null");
        }
        if (protocol == null) {
            throw new IllegalArgumentException("Protocol may not be null");
        }
        this.hostname = str;
        this.protocol = protocol;
        if (i11 >= 0) {
            this.port = i11;
        } else {
            this.port = protocol.getDefaultPort();
        }
    }

    private void init(HttpHost httpHost) {
        this.hostname = httpHost.hostname;
        this.port = httpHost.port;
        this.protocol = httpHost.protocol;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HttpHost)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        HttpHost httpHost = (HttpHost) obj;
        return this.hostname.equalsIgnoreCase(httpHost.hostname) && this.port == httpHost.port && this.protocol.equals(httpHost.protocol);
    }

    public String getHostName() {
        return this.hostname;
    }

    public int getPort() {
        return this.port;
    }

    public Protocol getProtocol() {
        return this.protocol;
    }

    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(LangUtils.hashCode(17, this.hostname), this.port), this.protocol);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(50);
        stringBuffer.append(toURI());
        return stringBuffer.toString();
    }

    public String toURI() {
        StringBuffer stringBuffer = new StringBuffer(50);
        stringBuffer.append(this.protocol.getScheme());
        stringBuffer.append(HttpConstant.SCHEME_SPLIT);
        stringBuffer.append(this.hostname);
        if (this.port != this.protocol.getDefaultPort()) {
            stringBuffer.append(':');
            stringBuffer.append(this.port);
        }
        return stringBuffer.toString();
    }

    public Object clone() throws CloneNotSupportedException {
        HttpHost httpHost = (HttpHost) super.clone();
        httpHost.init(this);
        return httpHost;
    }

    public HttpHost(String str, int i11) {
        this(str, i11, Protocol.getProtocol("http"));
    }

    public HttpHost(String str) {
        this(str, -1, Protocol.getProtocol("http"));
    }

    public HttpHost(URI uri) throws URIException {
        this(uri.getHost(), uri.getPort(), Protocol.getProtocol(uri.getScheme()));
    }

    public HttpHost(HttpHost httpHost) {
        this.hostname = null;
        this.port = -1;
        this.protocol = null;
        init(httpHost);
    }
}
