package org.apache.commons.httpclient;

import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.httpclient.auth.AuthChallengeException;
import org.apache.commons.httpclient.auth.AuthChallengeParser;
import org.apache.commons.httpclient.auth.AuthChallengeProcessor;
import org.apache.commons.httpclient.auth.AuthScheme;
import org.apache.commons.httpclient.auth.AuthScope;
import org.apache.commons.httpclient.auth.AuthState;
import org.apache.commons.httpclient.auth.AuthenticationException;
import org.apache.commons.httpclient.auth.CredentialsNotAvailableException;
import org.apache.commons.httpclient.auth.CredentialsProvider;
import org.apache.commons.httpclient.auth.MalformedChallengeException;
import org.apache.commons.httpclient.params.HostParams;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.commons.httpclient.params.HttpMethodParams;
import org.apache.commons.httpclient.params.HttpParams;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class HttpMethodDirector {
    private static final Log LOG;
    public static final String PROXY_AUTH_CHALLENGE = "Proxy-Authenticate";
    public static final String PROXY_AUTH_RESP = "Proxy-Authorization";
    public static final String WWW_AUTH_CHALLENGE = "WWW-Authenticate";
    public static final String WWW_AUTH_RESP = "Authorization";
    static /* synthetic */ Class class$org$apache$commons$httpclient$HttpMethodDirector;
    private AuthChallengeProcessor authProcessor;
    private HttpConnection conn;
    private ConnectMethod connectMethod;
    private HttpConnectionManager connectionManager;
    private HostConfiguration hostConfiguration;
    private HttpClientParams params;
    private HttpState state;
    private boolean releaseConnection = false;
    private Set redirectLocations = null;

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$HttpMethodDirector;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.HttpMethodDirector");
            class$org$apache$commons$httpclient$HttpMethodDirector = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    private void authenticate(HttpMethod httpMethod) {
        try {
            if (this.conn.isProxied() && !this.conn.isSecure()) {
                authenticateProxy(httpMethod);
            }
            authenticateHost(httpMethod);
        } catch (AuthenticationException e11) {
            LOG.error(e11.getMessage(), e11);
        }
    }

    private void authenticateHost(HttpMethod httpMethod) throws AuthenticationException {
        AuthState hostAuthState;
        AuthScheme authScheme;
        if (cleanAuthHeaders(httpMethod, "Authorization") && (authScheme = (hostAuthState = httpMethod.getHostAuthState()).getAuthScheme()) != null) {
            if (hostAuthState.isAuthRequested() || !authScheme.isConnectionBased()) {
                String virtualHost = httpMethod.getParams().getVirtualHost();
                if (virtualHost == null) {
                    virtualHost = this.conn.getHost();
                }
                AuthScope authScope = new AuthScope(virtualHost, this.conn.getPort(), authScheme.getRealm(), authScheme.getSchemeName());
                Log log = LOG;
                if (log.isDebugEnabled()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Authenticating with ");
                    stringBuffer.append(authScope);
                    log.debug(stringBuffer.toString());
                }
                Credentials credentials = this.state.getCredentials(authScope);
                if (credentials != null) {
                    String strAuthenticate = authScheme.authenticate(credentials, httpMethod);
                    if (strAuthenticate != null) {
                        httpMethod.addRequestHeader(new Header("Authorization", strAuthenticate, true));
                        return;
                    }
                    return;
                }
                if (log.isWarnEnabled()) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("Required credentials not available for ");
                    stringBuffer2.append(authScope);
                    log.warn(stringBuffer2.toString());
                    if (httpMethod.getHostAuthState().isPreemptive()) {
                        log.warn("Preemptive authentication requested but no default credentials available");
                    }
                }
            }
        }
    }

    private void authenticateProxy(HttpMethod httpMethod) throws AuthenticationException {
        AuthState proxyAuthState;
        AuthScheme authScheme;
        if (cleanAuthHeaders(httpMethod, "Proxy-Authorization") && (authScheme = (proxyAuthState = httpMethod.getProxyAuthState()).getAuthScheme()) != null) {
            if (proxyAuthState.isAuthRequested() || !authScheme.isConnectionBased()) {
                AuthScope authScope = new AuthScope(this.conn.getProxyHost(), this.conn.getProxyPort(), authScheme.getRealm(), authScheme.getSchemeName());
                Log log = LOG;
                if (log.isDebugEnabled()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Authenticating with ");
                    stringBuffer.append(authScope);
                    log.debug(stringBuffer.toString());
                }
                Credentials proxyCredentials = this.state.getProxyCredentials(authScope);
                if (proxyCredentials != null) {
                    String strAuthenticate = authScheme.authenticate(proxyCredentials, httpMethod);
                    if (strAuthenticate != null) {
                        httpMethod.addRequestHeader(new Header("Proxy-Authorization", strAuthenticate, true));
                        return;
                    }
                    return;
                }
                if (log.isWarnEnabled()) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("Required proxy credentials not available for ");
                    stringBuffer2.append(authScope);
                    log.warn(stringBuffer2.toString());
                    if (httpMethod.getProxyAuthState().isPreemptive()) {
                        log.warn("Preemptive authentication requested but no default proxy credentials available");
                    }
                }
            }
        }
    }

    private boolean executeConnect() throws IllegalStateException, IOException {
        int statusCode;
        ConnectMethod connectMethod = new ConnectMethod(this.hostConfiguration);
        this.connectMethod = connectMethod;
        connectMethod.getParams().setDefaults(this.hostConfiguration.getParams());
        while (true) {
            if (!this.conn.isOpen()) {
                this.conn.open();
            }
            if (this.params.isAuthenticationPreemptive() || this.state.isAuthenticationPreemptive()) {
                LOG.debug("Preemptively sending default basic credentials");
                this.connectMethod.getProxyAuthState().setPreemptive();
                this.connectMethod.getProxyAuthState().setAuthAttempted(true);
            }
            try {
                authenticateProxy(this.connectMethod);
            } catch (AuthenticationException e11) {
                LOG.error(e11.getMessage(), e11);
            }
            applyConnectionParams(this.connectMethod);
            this.connectMethod.execute(this.state, this.conn);
            statusCode = this.connectMethod.getStatusCode();
            AuthState proxyAuthState = this.connectMethod.getProxyAuthState();
            proxyAuthState.setAuthRequested(statusCode == 407);
            if (!proxyAuthState.isAuthRequested() || !processAuthenticationResponse(this.connectMethod)) {
                break;
            }
            if (this.connectMethod.getResponseBodyAsStream() != null) {
                this.connectMethod.getResponseBodyAsStream().close();
            }
        }
        if (statusCode < 200 || statusCode >= 300) {
            this.conn.close();
            return false;
        }
        this.conn.tunnelCreated();
        this.connectMethod = null;
        return true;
    }

    private void executeWithRetry(HttpMethod httpMethod) throws IOException {
        HttpMethod httpMethod2;
        MethodRetryHandler methodRetryHandler;
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            try {
                Log log = LOG;
                if (log.isTraceEnabled()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Attempt number ");
                    stringBuffer.append(i12);
                    stringBuffer.append(" to process request");
                    log.trace(stringBuffer.toString());
                }
                if (this.conn.getParams().isStaleCheckingEnabled()) {
                    this.conn.closeIfStale();
                }
                if (!this.conn.isOpen()) {
                    this.conn.open();
                    if (this.conn.isProxied() && this.conn.isSecure() && !(httpMethod instanceof ConnectMethod) && !executeConnect()) {
                        return;
                    }
                }
                applyConnectionParams(httpMethod);
                httpMethod.execute(this.state, this.conn);
                return;
            } catch (HttpException e11) {
                throw e11;
            } catch (IOException e12) {
                try {
                    try {
                        Log log2 = LOG;
                        log2.debug("Closing the connection.");
                        this.conn.close();
                        if (!(httpMethod instanceof HttpMethodBase) || (methodRetryHandler = ((HttpMethodBase) httpMethod).getMethodRetryHandler()) == null) {
                            httpMethod2 = httpMethod;
                        } else {
                            httpMethod2 = httpMethod;
                            if (!methodRetryHandler.retryMethod(httpMethod2, this.conn, new HttpRecoverableException(e12.getMessage()), i12, httpMethod.isRequestSent())) {
                                log2.debug("Method retry handler returned false. Automatic recovery will not be attempted");
                                throw e12;
                            }
                        }
                        HttpMethodRetryHandler defaultHttpMethodRetryHandler = (HttpMethodRetryHandler) httpMethod2.getParams().getParameter(HttpMethodParams.RETRY_HANDLER);
                        if (defaultHttpMethodRetryHandler == null) {
                            defaultHttpMethodRetryHandler = new DefaultHttpMethodRetryHandler();
                        }
                        if (!defaultHttpMethodRetryHandler.retryMethod(httpMethod2, e12, i12)) {
                            log2.debug("Method retry handler returned false. Automatic recovery will not be attempted");
                            throw e12;
                        }
                        if (log2.isInfoEnabled()) {
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("I/O exception (");
                            stringBuffer2.append(e12.getClass().getName());
                            stringBuffer2.append(") caught when processing request: ");
                            stringBuffer2.append(e12.getMessage());
                            log2.info(stringBuffer2.toString());
                        }
                        if (log2.isDebugEnabled()) {
                            log2.debug(e12.getMessage(), e12);
                        }
                        log2.info("Retrying request");
                        httpMethod = httpMethod2;
                        i11 = i12;
                    } catch (IOException e13) {
                        if (this.conn.isOpen()) {
                            LOG.debug("Closing the connection.");
                            this.conn.close();
                        }
                        this.releaseConnection = true;
                        throw e13;
                    }
                } catch (RuntimeException e14) {
                    if (this.conn.isOpen()) {
                        LOG.debug("Closing the connection.");
                        this.conn.close();
                    }
                    this.releaseConnection = true;
                    throw e14;
                }
            }
        }
    }

    private void fakeResponse(HttpMethod httpMethod) throws IOException {
        Log log = LOG;
        log.debug("CONNECT failed, fake the response for the original method");
        if (!(httpMethod instanceof HttpMethodBase)) {
            this.releaseConnection = true;
            log.warn("Unable to fake response on method as it is not derived from HttpMethodBase.");
        } else {
            ((HttpMethodBase) httpMethod).fakeResponse(this.connectMethod.getStatusLine(), this.connectMethod.getResponseHeaderGroup(), this.connectMethod.getResponseBodyAsStream());
            httpMethod.getProxyAuthState().setAuthScheme(this.connectMethod.getProxyAuthState().getAuthScheme());
            this.connectMethod = null;
        }
    }

    private boolean processAuthenticationResponse(HttpMethod httpMethod) {
        LOG.trace("enter HttpMethodBase.processAuthenticationResponse(HttpState, HttpConnection)");
        try {
            int statusCode = httpMethod.getStatusCode();
            if (statusCode == 401) {
                return processWWWAuthChallenge(httpMethod);
            }
            if (statusCode != 407) {
                return false;
            }
            return processProxyAuthChallenge(httpMethod);
        } catch (Exception e11) {
            Log log = LOG;
            if (log.isErrorEnabled()) {
                log.error(e11.getMessage(), e11);
            }
            return false;
        }
    }

    private boolean processRedirectResponse(HttpMethod httpMethod) throws RedirectException {
        Header responseHeader = httpMethod.getResponseHeader("location");
        if (responseHeader == null) {
            Log log = LOG;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Received redirect response ");
            stringBuffer.append(httpMethod.getStatusCode());
            stringBuffer.append(" but no location header");
            log.error(stringBuffer.toString());
            return false;
        }
        String value = responseHeader.getValue();
        Log log2 = LOG;
        if (log2.isDebugEnabled()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Redirect requested to location '");
            stringBuffer2.append(value);
            stringBuffer2.append("'");
            log2.debug(stringBuffer2.toString());
        }
        try {
            URI uri = new URI(this.conn.getProtocol().getScheme(), (String) null, this.conn.getHost(), this.conn.getPort(), httpMethod.getPath());
            URI uri2 = new URI(value, true, httpMethod.getParams().getUriCharset());
            if (!uri2.isRelativeURI()) {
                httpMethod.getParams().setDefaults(this.params);
            } else {
                if (this.params.isParameterTrue(HttpClientParams.REJECT_RELATIVE_REDIRECT)) {
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("Relative redirect location '");
                    stringBuffer3.append(value);
                    stringBuffer3.append("' not allowed");
                    log2.warn(stringBuffer3.toString());
                    return false;
                }
                log2.debug("Redirect URI is not absolute - parsing as relative");
                uri2 = new URI(uri, uri2);
            }
            httpMethod.setURI(uri2);
            this.hostConfiguration.setHost(uri2);
            if (this.params.isParameterFalse(HttpClientParams.ALLOW_CIRCULAR_REDIRECTS)) {
                if (this.redirectLocations == null) {
                    this.redirectLocations = new HashSet();
                }
                this.redirectLocations.add(uri);
                try {
                    if (uri2.hasQuery()) {
                        uri2.setQuery(null);
                    }
                    if (this.redirectLocations.contains(uri2)) {
                        StringBuffer stringBuffer4 = new StringBuffer();
                        stringBuffer4.append("Circular redirect to '");
                        stringBuffer4.append(uri2);
                        stringBuffer4.append("'");
                        throw new CircularRedirectException(stringBuffer4.toString());
                    }
                } catch (URIException unused) {
                    return false;
                }
            }
            if (log2.isDebugEnabled()) {
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append("Redirecting from '");
                stringBuffer5.append(uri.getEscapedURI());
                stringBuffer5.append("' to '");
                stringBuffer5.append(uri2.getEscapedURI());
                log2.debug(stringBuffer5.toString());
            }
            httpMethod.getHostAuthState().invalidate();
            return true;
        } catch (URIException e11) {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append("Invalid redirect location: ");
            stringBuffer6.append(value);
            throw new InvalidRedirectLocationException(stringBuffer6.toString(), value, e11);
        }
    }

    private Credentials promptForCredentials(AuthScheme authScheme, HttpParams httpParams, AuthScope authScope) {
        Log log = LOG;
        log.debug("Credentials required");
        CredentialsProvider credentialsProvider = (CredentialsProvider) httpParams.getParameter(CredentialsProvider.PROVIDER);
        Credentials credentials = null;
        if (credentialsProvider == null) {
            log.debug("Credentials provider not available");
            return null;
        }
        try {
            credentials = credentialsProvider.getCredentials(authScheme, authScope.getHost(), authScope.getPort(), false);
        } catch (CredentialsNotAvailableException e11) {
            LOG.warn(e11.getMessage());
        }
        if (credentials != null) {
            this.state.setCredentials(authScope, credentials);
            Log log2 = LOG;
            if (log2.isDebugEnabled()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(authScope);
                stringBuffer.append(" new credentials given");
                log2.debug(stringBuffer.toString());
            }
        }
        return credentials;
    }

    private Credentials promptForProxyCredentials(AuthScheme authScheme, HttpParams httpParams, AuthScope authScope) {
        Log log = LOG;
        log.debug("Proxy credentials required");
        CredentialsProvider credentialsProvider = (CredentialsProvider) httpParams.getParameter(CredentialsProvider.PROVIDER);
        Credentials credentials = null;
        if (credentialsProvider == null) {
            log.debug("Proxy credentials provider not available");
            return null;
        }
        try {
            credentials = credentialsProvider.getCredentials(authScheme, authScope.getHost(), authScope.getPort(), true);
        } catch (CredentialsNotAvailableException e11) {
            LOG.warn(e11.getMessage());
        }
        if (credentials != null) {
            this.state.setProxyCredentials(authScope, credentials);
            Log log2 = LOG;
            if (log2.isDebugEnabled()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(authScope);
                stringBuffer.append(" new credentials given");
                log2.debug(stringBuffer.toString());
            }
        }
        return credentials;
    }

    public void executeMethod(HttpMethod httpMethod) throws IOException {
        HttpConnection httpConnection;
        HttpConnection httpConnection2;
        boolean z11;
        if (httpMethod == null) {
            throw new IllegalArgumentException("Method may not be null");
        }
        this.hostConfiguration.getParams().setDefaults(this.params);
        httpMethod.getParams().setDefaults(this.hostConfiguration.getParams());
        Collection collection = (Collection) this.hostConfiguration.getParams().getParameter(HostParams.DEFAULT_HEADERS);
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                httpMethod.addRequestHeader((Header) it.next());
            }
        }
        try {
            int intParameter = this.params.getIntParameter(HttpClientParams.MAX_REDIRECTS, 100);
            int i11 = 0;
            while (true) {
                HttpConnection httpConnection3 = this.conn;
                if (httpConnection3 != null && !this.hostConfiguration.hostEquals(httpConnection3)) {
                    this.conn.setLocked(false);
                    this.conn.releaseConnection();
                    this.conn = null;
                }
                boolean z12 = true;
                if (this.conn == null) {
                    HttpConnection connectionWithTimeout = this.connectionManager.getConnectionWithTimeout(this.hostConfiguration, this.params.getConnectionManagerTimeout());
                    this.conn = connectionWithTimeout;
                    connectionWithTimeout.setLocked(true);
                    if (this.params.isAuthenticationPreemptive() || this.state.isAuthenticationPreemptive()) {
                        LOG.debug("Preemptively sending default basic credentials");
                        httpMethod.getHostAuthState().setPreemptive();
                        httpMethod.getHostAuthState().setAuthAttempted(true);
                        if (this.conn.isProxied() && !this.conn.isSecure()) {
                            httpMethod.getProxyAuthState().setPreemptive();
                            httpMethod.getProxyAuthState().setAuthAttempted(true);
                        }
                    }
                }
                authenticate(httpMethod);
                executeWithRetry(httpMethod);
                if (this.connectMethod != null) {
                    fakeResponse(httpMethod);
                    break;
                }
                if (isRedirectNeeded(httpMethod) && processRedirectResponse(httpMethod)) {
                    i11++;
                    if (i11 >= intParameter) {
                        LOG.error("Narrowly avoided an infinite loop in execute");
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("Maximum redirects (");
                        stringBuffer.append(intParameter);
                        stringBuffer.append(") exceeded");
                        throw new RedirectException(stringBuffer.toString());
                    }
                    Log log = LOG;
                    if (log.isDebugEnabled()) {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("Execute redirect ");
                        stringBuffer2.append(i11);
                        stringBuffer2.append(" of ");
                        stringBuffer2.append(intParameter);
                        log.debug(stringBuffer2.toString());
                    }
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (isAuthenticationNeeded(httpMethod) && processAuthenticationResponse(httpMethod)) {
                    LOG.debug("Retry authentication");
                } else {
                    z12 = z11;
                }
                if (!z12) {
                    break;
                } else if (httpMethod.getResponseBodyAsStream() != null) {
                    httpMethod.getResponseBodyAsStream().close();
                }
            }
            HttpConnection httpConnection4 = this.conn;
            if (httpConnection4 != null) {
                httpConnection4.setLocked(false);
            }
            if ((this.releaseConnection || httpMethod.getResponseBodyAsStream() == null) && (httpConnection2 = this.conn) != null) {
                httpConnection2.releaseConnection();
            }
        } catch (Throwable th2) {
            HttpConnection httpConnection5 = this.conn;
            if (httpConnection5 != null) {
                httpConnection5.setLocked(false);
            }
            if ((this.releaseConnection || httpMethod.getResponseBodyAsStream() == null) && (httpConnection = this.conn) != null) {
                httpConnection.releaseConnection();
            }
            throw th2;
        }
    }

    public HttpConnectionManager getConnectionManager() {
        return this.connectionManager;
    }

    public HostConfiguration getHostConfiguration() {
        return this.hostConfiguration;
    }

    public HttpParams getParams() {
        return this.params;
    }

    public HttpState getState() {
        return this.state;
    }

    public HttpMethodDirector(HttpConnectionManager httpConnectionManager, HostConfiguration hostConfiguration, HttpClientParams httpClientParams, HttpState httpState) {
        this.authProcessor = null;
        this.connectionManager = httpConnectionManager;
        this.hostConfiguration = hostConfiguration;
        this.params = httpClientParams;
        this.state = httpState;
        this.authProcessor = new AuthChallengeProcessor(this.params);
    }

    private void applyConnectionParams(HttpMethod httpMethod) throws IllegalStateException, IOException {
        int iIntValue;
        Object parameter = httpMethod.getParams().getParameter("http.socket.timeout");
        if (parameter == null) {
            parameter = this.conn.getParams().getParameter("http.socket.timeout");
        }
        if (parameter != null) {
            iIntValue = ((Integer) parameter).intValue();
        } else {
            iIntValue = 0;
        }
        this.conn.setSocketTimeout(iIntValue);
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    private boolean cleanAuthHeaders(HttpMethod httpMethod, String str) {
        boolean z11 = true;
        for (Header header : httpMethod.getRequestHeaders(str)) {
            if (header.isAutogenerated()) {
                httpMethod.removeRequestHeader(header);
            } else {
                z11 = false;
            }
        }
        return z11;
    }

    private boolean isAuthenticationNeeded(HttpMethod httpMethod) {
        boolean z11;
        boolean z12;
        AuthState hostAuthState = httpMethod.getHostAuthState();
        if (httpMethod.getStatusCode() == 401) {
            z11 = true;
        } else {
            z11 = false;
        }
        hostAuthState.setAuthRequested(z11);
        AuthState proxyAuthState = httpMethod.getProxyAuthState();
        if (httpMethod.getStatusCode() == 407) {
            z12 = true;
        } else {
            z12 = false;
        }
        proxyAuthState.setAuthRequested(z12);
        if (!httpMethod.getHostAuthState().isAuthRequested() && !httpMethod.getProxyAuthState().isAuthRequested()) {
            return false;
        }
        Log log = LOG;
        log.debug("Authorization required");
        if (httpMethod.getDoAuthentication()) {
            return true;
        }
        log.info("Authentication requested but doAuthentication is disabled");
        return false;
    }

    private boolean isRedirectNeeded(HttpMethod httpMethod) {
        int statusCode = httpMethod.getStatusCode();
        if (statusCode != 307) {
            switch (statusCode) {
            }
            return false;
        }
        LOG.debug("Redirect required");
        if (!httpMethod.getFollowRedirects()) {
            return false;
        }
        return true;
    }

    private boolean processProxyAuthChallenge(HttpMethod httpMethod) throws MalformedChallengeException, AuthenticationException {
        AuthScheme authSchemeProcessChallenge;
        AuthState proxyAuthState = httpMethod.getProxyAuthState();
        Map challenges = AuthChallengeParser.parseChallenges(httpMethod.getResponseHeaders("Proxy-Authenticate"));
        if (challenges.isEmpty()) {
            LOG.debug("Proxy authentication challenge(s) not found");
            return false;
        }
        try {
            authSchemeProcessChallenge = this.authProcessor.processChallenge(proxyAuthState, challenges);
        } catch (AuthChallengeException e11) {
            Log log = LOG;
            if (log.isWarnEnabled()) {
                log.warn(e11.getMessage());
            }
            authSchemeProcessChallenge = null;
        }
        if (authSchemeProcessChallenge == null) {
            return false;
        }
        AuthScope authScope = new AuthScope(this.conn.getProxyHost(), this.conn.getProxyPort(), authSchemeProcessChallenge.getRealm(), authSchemeProcessChallenge.getSchemeName());
        Log log2 = LOG;
        if (log2.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Proxy authentication scope: ");
            stringBuffer.append(authScope);
            log2.debug(stringBuffer.toString());
        }
        if (proxyAuthState.isAuthAttempted() && authSchemeProcessChallenge.isComplete()) {
            if (promptForProxyCredentials(authSchemeProcessChallenge, httpMethod.getParams(), authScope) != null) {
                return true;
            }
            if (log2.isInfoEnabled()) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("Failure authenticating with ");
                stringBuffer2.append(authScope);
                log2.info(stringBuffer2.toString());
            }
            return false;
        }
        proxyAuthState.setAuthAttempted(true);
        Credentials proxyCredentials = this.state.getProxyCredentials(authScope);
        if (proxyCredentials == null) {
            proxyCredentials = promptForProxyCredentials(authSchemeProcessChallenge, httpMethod.getParams(), authScope);
        }
        if (proxyCredentials != null) {
            return true;
        }
        if (log2.isInfoEnabled()) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("No credentials available for ");
            stringBuffer3.append(authScope);
            log2.info(stringBuffer3.toString());
        }
        return false;
    }

    private boolean processWWWAuthChallenge(HttpMethod httpMethod) throws MalformedChallengeException, AuthenticationException {
        AuthScheme authSchemeProcessChallenge;
        AuthState hostAuthState = httpMethod.getHostAuthState();
        Map challenges = AuthChallengeParser.parseChallenges(httpMethod.getResponseHeaders("WWW-Authenticate"));
        if (challenges.isEmpty()) {
            LOG.debug("Authentication challenge(s) not found");
            return false;
        }
        try {
            authSchemeProcessChallenge = this.authProcessor.processChallenge(hostAuthState, challenges);
        } catch (AuthChallengeException e11) {
            Log log = LOG;
            if (log.isWarnEnabled()) {
                log.warn(e11.getMessage());
            }
            authSchemeProcessChallenge = null;
        }
        if (authSchemeProcessChallenge == null) {
            return false;
        }
        String virtualHost = httpMethod.getParams().getVirtualHost();
        if (virtualHost == null) {
            virtualHost = this.conn.getHost();
        }
        AuthScope authScope = new AuthScope(virtualHost, this.conn.getPort(), authSchemeProcessChallenge.getRealm(), authSchemeProcessChallenge.getSchemeName());
        Log log2 = LOG;
        if (log2.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Authentication scope: ");
            stringBuffer.append(authScope);
            log2.debug(stringBuffer.toString());
        }
        if (hostAuthState.isAuthAttempted() && authSchemeProcessChallenge.isComplete()) {
            if (promptForCredentials(authSchemeProcessChallenge, httpMethod.getParams(), authScope) != null) {
                return true;
            }
            if (log2.isInfoEnabled()) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("Failure authenticating with ");
                stringBuffer2.append(authScope);
                log2.info(stringBuffer2.toString());
            }
            return false;
        }
        hostAuthState.setAuthAttempted(true);
        Credentials credentials = this.state.getCredentials(authScope);
        if (credentials == null) {
            credentials = promptForCredentials(authSchemeProcessChallenge, httpMethod.getParams(), authScope);
        }
        if (credentials != null) {
            return true;
        }
        if (log2.isInfoEnabled()) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("No credentials available for ");
            stringBuffer3.append(authScope);
            log2.info(stringBuffer3.toString());
        }
        return false;
    }
}
