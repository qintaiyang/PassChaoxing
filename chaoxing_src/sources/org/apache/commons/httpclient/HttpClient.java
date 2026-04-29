package org.apache.commons.httpclient;

import java.io.IOException;
import java.security.Provider;
import java.security.Security;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpClient {
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$HttpClient;
    private HostConfiguration hostConfiguration;
    private HttpConnectionManager httpConnectionManager;
    private HttpClientParams params;
    private HttpState state;

    public HttpClient() {
        this(new HttpClientParams());
    }

    public int executeMethod(HttpMethod httpMethod) throws IOException {
        LOG.trace("enter HttpClient.executeMethod(HttpMethod)");
        return executeMethod(null, httpMethod, null);
    }

    public synchronized HostConfiguration getHostConfiguration() {
        return this.hostConfiguration;
    }

    public synchronized HttpConnectionManager getHttpConnectionManager() {
        return this.httpConnectionManager;
    }

    public synchronized HttpState getState() {
        return this.state;
    }

    public synchronized boolean isStrictMode() {
        return false;
    }

    public synchronized void setConnectionTimeout(int i11) {
        this.httpConnectionManager.getParams().setConnectionTimeout(i11);
    }

    public synchronized void setHostConfiguration(HostConfiguration hostConfiguration) {
        this.hostConfiguration = hostConfiguration;
    }

    public synchronized void setHttpConnectionFactoryTimeout(long j11) {
        this.params.setConnectionManagerTimeout(j11);
    }

    public synchronized void setHttpConnectionManager(HttpConnectionManager httpConnectionManager) {
        this.httpConnectionManager = httpConnectionManager;
        if (httpConnectionManager != null) {
            httpConnectionManager.getParams().setDefaults(this.params);
        }
    }

    public synchronized void setState(HttpState httpState) {
        this.state = httpState;
    }

    public synchronized void setStrictMode(boolean z11) {
        try {
            if (z11) {
                this.params.makeStrict();
            } else {
                this.params.makeLenient();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void setTimeout(int i11) {
        this.params.setSoTimeout(i11);
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$HttpClient;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.HttpClient");
            class$org$apache$commons$httpclient$HttpClient = clsClass$;
        }
        Log log = LogFactory.getLog(clsClass$);
        LOG = log;
        if (log.isDebugEnabled()) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Java version: ");
                stringBuffer.append(System.getProperty("java.version"));
                log.debug(stringBuffer.toString());
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("Java vendor: ");
                stringBuffer2.append(System.getProperty("java.vendor"));
                log.debug(stringBuffer2.toString());
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("Java class path: ");
                stringBuffer3.append(System.getProperty("java.class.path"));
                log.debug(stringBuffer3.toString());
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("Operating system name: ");
                stringBuffer4.append(System.getProperty("os.name"));
                log.debug(stringBuffer4.toString());
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append("Operating system architecture: ");
                stringBuffer5.append(System.getProperty("os.arch"));
                log.debug(stringBuffer5.toString());
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append("Operating system version: ");
                stringBuffer6.append(System.getProperty("os.version"));
                log.debug(stringBuffer6.toString());
                for (Provider provider : Security.getProviders()) {
                    Log log2 = LOG;
                    StringBuffer stringBuffer7 = new StringBuffer();
                    stringBuffer7.append(provider.getName());
                    stringBuffer7.append(" ");
                    stringBuffer7.append(provider.getVersion());
                    stringBuffer7.append(": ");
                    stringBuffer7.append(provider.getInfo());
                    log2.debug(stringBuffer7.toString());
                }
            } catch (SecurityException unused) {
            }
        }
    }

    public HttpClient(HttpClientParams httpClientParams) {
        this.state = new HttpState();
        this.params = null;
        this.hostConfiguration = new HostConfiguration();
        if (httpClientParams == null) {
            throw new IllegalArgumentException("Params may not be null");
        }
        this.params = httpClientParams;
        this.httpConnectionManager = null;
        Class connectionManagerClass = httpClientParams.getConnectionManagerClass();
        if (connectionManagerClass != null) {
            try {
                this.httpConnectionManager = (HttpConnectionManager) connectionManagerClass.newInstance();
            } catch (Exception e11) {
                LOG.warn("Error instantiating connection manager class, defaulting to SimpleHttpConnectionManager", e11);
            }
        }
        if (this.httpConnectionManager == null) {
            this.httpConnectionManager = new SimpleHttpConnectionManager();
        }
        HttpConnectionManager httpConnectionManager = this.httpConnectionManager;
        if (httpConnectionManager != null) {
            httpConnectionManager.getParams().setDefaults(this.params);
        }
    }

    public String getHost() {
        return this.hostConfiguration.getHost();
    }

    public HttpClientParams getParams() {
        return this.params;
    }

    public int getPort() {
        return this.hostConfiguration.getPort();
    }

    public void setParams(HttpClientParams httpClientParams) {
        if (httpClientParams == null) {
            throw new IllegalArgumentException("Parameters may not be null");
        }
        this.params = httpClientParams;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public int executeMethod(HostConfiguration hostConfiguration, HttpMethod httpMethod) throws IOException {
        LOG.trace("enter HttpClient.executeMethod(HostConfiguration,HttpMethod)");
        return executeMethod(hostConfiguration, httpMethod, null);
    }

    public int executeMethod(HostConfiguration hostConfiguration, HttpMethod httpMethod, HttpState httpState) throws IOException {
        LOG.trace("enter HttpClient.executeMethod(HostConfiguration,HttpMethod,HttpState)");
        if (httpMethod != null) {
            HostConfiguration hostConfiguration2 = getHostConfiguration();
            if (hostConfiguration == null) {
                hostConfiguration = hostConfiguration2;
            }
            URI uri = httpMethod.getURI();
            if (hostConfiguration == hostConfiguration2 || uri.isAbsoluteURI()) {
                hostConfiguration = (HostConfiguration) hostConfiguration.clone();
                if (uri.isAbsoluteURI()) {
                    hostConfiguration.setHost(uri);
                }
            }
            HttpConnectionManager httpConnectionManager = getHttpConnectionManager();
            HttpClientParams httpClientParams = this.params;
            if (httpState == null) {
                httpState = getState();
            }
            new HttpMethodDirector(httpConnectionManager, hostConfiguration, httpClientParams, httpState).executeMethod(httpMethod);
            return httpMethod.getStatusCode();
        }
        throw new IllegalArgumentException("HttpMethod parameter may not be null");
    }

    public HttpClient(HttpClientParams httpClientParams, HttpConnectionManager httpConnectionManager) {
        this.state = new HttpState();
        this.params = null;
        this.hostConfiguration = new HostConfiguration();
        if (httpConnectionManager == null) {
            throw new IllegalArgumentException("httpConnectionManager cannot be null");
        }
        if (httpClientParams != null) {
            this.params = httpClientParams;
            this.httpConnectionManager = httpConnectionManager;
            httpConnectionManager.getParams().setDefaults(this.params);
            return;
        }
        throw new IllegalArgumentException("Params may not be null");
    }

    public HttpClient(HttpConnectionManager httpConnectionManager) {
        this(new HttpClientParams(), httpConnectionManager);
    }
}
