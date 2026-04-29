package org.apache.commons.httpclient;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.httpclient.params.HttpConnectionManagerParams;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SimpleHttpConnectionManager implements HttpConnectionManager {
    private static final Log LOG;
    private static final String MISUSE_MESSAGE = "SimpleHttpConnectionManager being used incorrectly.  Be sure that HttpMethod.releaseConnection() is always called and that only one thread and/or method is using this connection manager at a time.";
    static /* synthetic */ Class class$org$apache$commons$httpclient$SimpleHttpConnectionManager;
    private boolean alwaysClose;
    protected HttpConnection httpConnection;
    private long idleStartTime;
    private volatile boolean inUse;
    private HttpConnectionManagerParams params;

    public SimpleHttpConnectionManager(boolean z11) {
        this.params = new HttpConnectionManagerParams();
        this.idleStartTime = Long.MAX_VALUE;
        this.inUse = false;
        this.alwaysClose = z11;
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public HttpConnection getConnection(HostConfiguration hostConfiguration) {
        return getConnection(hostConfiguration, 0L);
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$SimpleHttpConnectionManager;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.SimpleHttpConnectionManager");
            class$org$apache$commons$httpclient$SimpleHttpConnectionManager = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public HttpConnection getConnection(HostConfiguration hostConfiguration, long j11) {
        return getConnectionWithTimeout(hostConfiguration, j11);
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public HttpConnection getConnectionWithTimeout(HostConfiguration hostConfiguration, long j11) throws IllegalStateException, IOException {
        HttpConnection httpConnection = this.httpConnection;
        if (httpConnection == null) {
            HttpConnection httpConnection2 = new HttpConnection(hostConfiguration);
            this.httpConnection = httpConnection2;
            httpConnection2.setHttpConnectionManager(this);
            this.httpConnection.getParams().setDefaults(this.params);
        } else if (hostConfiguration.hostEquals(httpConnection) && hostConfiguration.proxyEquals(this.httpConnection)) {
            finishLastResponse(this.httpConnection);
        } else {
            if (this.httpConnection.isOpen()) {
                this.httpConnection.close();
            }
            this.httpConnection.setHost(hostConfiguration.getHost());
            this.httpConnection.setPort(hostConfiguration.getPort());
            this.httpConnection.setProtocol(hostConfiguration.getProtocol());
            this.httpConnection.setLocalAddress(hostConfiguration.getLocalAddress());
            this.httpConnection.setProxyHost(hostConfiguration.getProxyHost());
            this.httpConnection.setProxyPort(hostConfiguration.getProxyPort());
        }
        this.idleStartTime = Long.MAX_VALUE;
        if (this.inUse) {
            LOG.warn(MISUSE_MESSAGE);
        }
        this.inUse = true;
        return this.httpConnection;
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public HttpConnectionManagerParams getParams() {
        return this.params;
    }

    public boolean isConnectionStaleCheckingEnabled() {
        return this.params.isStaleCheckingEnabled();
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public void releaseConnection(HttpConnection httpConnection) throws IOException {
        HttpConnection httpConnection2 = this.httpConnection;
        if (httpConnection != httpConnection2) {
            throw new IllegalStateException("Unexpected release of an unknown connection.");
        }
        if (this.alwaysClose) {
            httpConnection2.close();
        } else {
            finishLastResponse(httpConnection2);
        }
        this.inUse = false;
        this.idleStartTime = System.currentTimeMillis();
    }

    public void setConnectionStaleCheckingEnabled(boolean z11) {
        this.params.setStaleCheckingEnabled(z11);
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public void setParams(HttpConnectionManagerParams httpConnectionManagerParams) {
        if (httpConnectionManagerParams == null) {
            throw new IllegalArgumentException("Parameters may not be null");
        }
        this.params = httpConnectionManagerParams;
    }

    public void shutdown() throws IOException {
        this.httpConnection.close();
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public static void finishLastResponse(HttpConnection httpConnection) throws IOException {
        InputStream lastResponseInputStream = httpConnection.getLastResponseInputStream();
        if (lastResponseInputStream != null) {
            httpConnection.setLastResponseInputStream(null);
            try {
                lastResponseInputStream.close();
            } catch (IOException unused) {
                httpConnection.close();
            }
        }
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public void closeIdleConnections(long j11) throws IOException {
        if (this.idleStartTime <= System.currentTimeMillis() - j11) {
            this.httpConnection.close();
        }
    }

    public SimpleHttpConnectionManager() {
        this.params = new HttpConnectionManagerParams();
        this.idleStartTime = Long.MAX_VALUE;
        this.inUse = false;
        this.alwaysClose = false;
    }
}
