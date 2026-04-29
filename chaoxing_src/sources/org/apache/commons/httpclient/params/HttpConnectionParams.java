package org.apache.commons.httpclient.params;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpConnectionParams extends DefaultHttpParams {
    public static final String CONNECTION_TIMEOUT = "http.connection.timeout";
    public static final String SO_LINGER = "http.socket.linger";
    public static final String SO_RCVBUF = "http.socket.receivebuffer";
    public static final String SO_SNDBUF = "http.socket.sendbuffer";
    public static final String SO_TIMEOUT = "http.socket.timeout";
    public static final String STALE_CONNECTION_CHECK = "http.connection.stalecheck";
    public static final String TCP_NODELAY = "http.tcp.nodelay";

    public int getConnectionTimeout() {
        return getIntParameter("http.connection.timeout", 0);
    }

    public int getLinger() {
        return getIntParameter("http.socket.linger", -1);
    }

    public int getReceiveBufferSize() {
        return getIntParameter(SO_RCVBUF, -1);
    }

    public int getSendBufferSize() {
        return getIntParameter(SO_SNDBUF, -1);
    }

    public int getSoTimeout() {
        return getIntParameter("http.socket.timeout", 0);
    }

    public boolean getTcpNoDelay() {
        return getBooleanParameter("http.tcp.nodelay", true);
    }

    public boolean isStaleCheckingEnabled() {
        return getBooleanParameter("http.connection.stalecheck", true);
    }

    public void setConnectionTimeout(int i11) {
        setIntParameter("http.connection.timeout", i11);
    }

    public void setLinger(int i11) {
        setIntParameter("http.socket.linger", i11);
    }

    public void setReceiveBufferSize(int i11) {
        setIntParameter(SO_RCVBUF, i11);
    }

    public void setSendBufferSize(int i11) {
        setIntParameter(SO_SNDBUF, i11);
    }

    public void setSoTimeout(int i11) {
        setIntParameter("http.socket.timeout", i11);
    }

    public void setStaleCheckingEnabled(boolean z11) {
        setBooleanParameter("http.connection.stalecheck", z11);
    }

    public void setTcpNoDelay(boolean z11) {
        setBooleanParameter("http.tcp.nodelay", z11);
    }
}
