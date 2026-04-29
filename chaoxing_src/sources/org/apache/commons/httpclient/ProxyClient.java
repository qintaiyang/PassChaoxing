package org.apache.commons.httpclient;

import java.io.IOException;
import java.net.Socket;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.commons.httpclient.params.HttpConnectionManagerParams;
import org.apache.commons.httpclient.params.HttpParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ProxyClient {
    private HostConfiguration hostConfiguration;
    private HttpClientParams params;
    private HttpState state;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ConnectResponse {
        private ConnectMethod connectMethod;
        private Socket socket;

        private ConnectResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnectMethod(ConnectMethod connectMethod) {
            this.connectMethod = connectMethod;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSocket(Socket socket) {
            this.socket = socket;
        }

        public ConnectMethod getConnectMethod() {
            return this.connectMethod;
        }

        public Socket getSocket() {
            return this.socket;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DummyConnectionManager implements HttpConnectionManager {
        private HttpParams connectionParams;
        private HttpConnection httpConnection;

        public HttpConnection getConnection() {
            return this.httpConnection;
        }

        @Override // org.apache.commons.httpclient.HttpConnectionManager
        public HttpConnectionManagerParams getParams() {
            return null;
        }

        @Override // org.apache.commons.httpclient.HttpConnectionManager
        public HttpConnection getConnection(HostConfiguration hostConfiguration, long j11) throws HttpException {
            return getConnectionWithTimeout(hostConfiguration, j11);
        }

        @Override // org.apache.commons.httpclient.HttpConnectionManager
        public HttpConnection getConnectionWithTimeout(HostConfiguration hostConfiguration, long j11) {
            HttpConnection httpConnection = new HttpConnection(hostConfiguration);
            this.httpConnection = httpConnection;
            httpConnection.setHttpConnectionManager(this);
            this.httpConnection.getParams().setDefaults(this.connectionParams);
            return this.httpConnection;
        }

        public void setConnectionParams(HttpParams httpParams) {
            this.connectionParams = httpParams;
        }

        @Override // org.apache.commons.httpclient.HttpConnectionManager
        public HttpConnection getConnection(HostConfiguration hostConfiguration) {
            return getConnectionWithTimeout(hostConfiguration, -1L);
        }

        @Override // org.apache.commons.httpclient.HttpConnectionManager
        public void closeIdleConnections(long j11) {
        }

        @Override // org.apache.commons.httpclient.HttpConnectionManager
        public void releaseConnection(HttpConnection httpConnection) {
        }

        @Override // org.apache.commons.httpclient.HttpConnectionManager
        public void setParams(HttpConnectionManagerParams httpConnectionManagerParams) {
        }
    }

    public ProxyClient() {
        this(new HttpClientParams());
    }

    public synchronized HostConfiguration getHostConfiguration() {
        return this.hostConfiguration;
    }

    public synchronized HttpClientParams getParams() {
        return this.params;
    }

    public synchronized HttpState getState() {
        return this.state;
    }

    public synchronized void setHostConfiguration(HostConfiguration hostConfiguration) {
        this.hostConfiguration = hostConfiguration;
    }

    public synchronized void setParams(HttpClientParams httpClientParams) {
        if (httpClientParams == null) {
            throw new IllegalArgumentException("Parameters may not be null");
        }
        this.params = httpClientParams;
    }

    public synchronized void setState(HttpState httpState) {
        this.state = httpState;
    }

    public ProxyClient(HttpClientParams httpClientParams) {
        this.state = new HttpState();
        this.params = null;
        this.hostConfiguration = new HostConfiguration();
        if (httpClientParams == null) {
            throw new IllegalArgumentException("Params may not be null");
        }
        this.params = httpClientParams;
    }

    public ConnectResponse connect() throws IOException {
        HostConfiguration hostConfiguration = getHostConfiguration();
        if (hostConfiguration.getProxyHost() != null) {
            if (hostConfiguration.getHost() != null) {
                if (!hostConfiguration.getProtocol().isSecure()) {
                    ConnectMethod connectMethod = new ConnectMethod(getHostConfiguration());
                    connectMethod.getParams().setDefaults(getParams());
                    DummyConnectionManager dummyConnectionManager = new DummyConnectionManager();
                    dummyConnectionManager.setConnectionParams(getParams());
                    new HttpMethodDirector(dummyConnectionManager, hostConfiguration, getParams(), getState()).executeMethod(connectMethod);
                    ConnectResponse connectResponse = new ConnectResponse();
                    connectResponse.setConnectMethod(connectMethod);
                    if (connectMethod.getStatusCode() == 200) {
                        connectResponse.setSocket(dummyConnectionManager.getConnection().getSocket());
                        return connectResponse;
                    }
                    dummyConnectionManager.getConnection().close();
                    return connectResponse;
                }
                throw new IllegalStateException("secure protocol socket factory may not be used");
            }
            throw new IllegalStateException("destination host must be configured");
        }
        throw new IllegalStateException("proxy host must be configured");
    }
}
