package org.apache.commons.httpclient.auth;

import java.util.HashMap;
import org.apache.commons.httpclient.Credentials;
import org.apache.commons.httpclient.Header;
import org.apache.commons.httpclient.HttpConnection;
import org.apache.commons.httpclient.HttpMethod;
import org.apache.commons.httpclient.HttpState;
import org.apache.commons.httpclient.UsernamePasswordCredentials;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class HttpAuthenticator {
    private static final Log LOG;
    public static final String PROXY_AUTH = "Proxy-Authenticate";
    public static final String PROXY_AUTH_RESP = "Proxy-Authorization";
    public static final String WWW_AUTH = "WWW-Authenticate";
    public static final String WWW_AUTH_RESP = "Authorization";
    static /* synthetic */ Class class$org$apache$commons$httpclient$auth$HttpAuthenticator;

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$auth$HttpAuthenticator;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.auth.HttpAuthenticator");
            class$org$apache$commons$httpclient$auth$HttpAuthenticator = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    public static boolean authenticate(AuthScheme authScheme, HttpMethod httpMethod, HttpConnection httpConnection, HttpState httpState) throws AuthenticationException {
        LOG.trace("enter HttpAuthenticator.authenticate(AuthScheme, HttpMethod, HttpConnection, HttpState)");
        return doAuthenticate(authScheme, httpMethod, httpConnection, httpState, false);
    }

    public static boolean authenticateDefault(HttpMethod httpMethod, HttpConnection httpConnection, HttpState httpState) throws AuthenticationException {
        LOG.trace("enter HttpAuthenticator.authenticateDefault(HttpMethod, HttpConnection, HttpState)");
        return doAuthenticateDefault(httpMethod, httpConnection, httpState, false);
    }

    public static boolean authenticateProxy(AuthScheme authScheme, HttpMethod httpMethod, HttpConnection httpConnection, HttpState httpState) throws AuthenticationException {
        LOG.trace("enter HttpAuthenticator.authenticateProxy(AuthScheme, HttpMethod, HttpState)");
        return doAuthenticate(authScheme, httpMethod, httpConnection, httpState, true);
    }

    public static boolean authenticateProxyDefault(HttpMethod httpMethod, HttpConnection httpConnection, HttpState httpState) throws AuthenticationException {
        LOG.trace("enter HttpAuthenticator.authenticateProxyDefault(HttpMethod, HttpState)");
        return doAuthenticateDefault(httpMethod, httpConnection, httpState, true);
    }

    private static boolean doAuthenticate(AuthScheme authScheme, HttpMethod httpMethod, HttpConnection httpConnection, HttpState httpState, boolean z11) throws AuthenticationException {
        String host;
        if (authScheme == null) {
            throw new IllegalArgumentException("Authentication scheme may not be null");
        }
        if (httpMethod == null) {
            throw new IllegalArgumentException("HTTP method may not be null");
        }
        if (httpState == null) {
            throw new IllegalArgumentException("HTTP state may not be null");
        }
        if (httpConnection == null) {
            host = null;
        } else if (z11) {
            host = httpConnection.getProxyHost();
        } else {
            String virtualHost = httpMethod.getParams().getVirtualHost();
            host = virtualHost == null ? httpConnection.getHost() : virtualHost;
        }
        String realm = authScheme.getRealm();
        Log log = LOG;
        if (log.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Using credentials for ");
            if (realm == null) {
                stringBuffer.append("default");
            } else {
                stringBuffer.append('\'');
                stringBuffer.append(realm);
                stringBuffer.append('\'');
            }
            stringBuffer.append(" authentication realm at ");
            stringBuffer.append(host);
            log.debug(stringBuffer.toString());
        }
        Credentials proxyCredentials = z11 ? httpState.getProxyCredentials(realm, host) : httpState.getCredentials(realm, host);
        if (proxyCredentials != null) {
            String strAuthenticate = authScheme.authenticate(proxyCredentials, httpMethod);
            if (strAuthenticate == null) {
                return false;
            }
            httpMethod.addRequestHeader(new Header(z11 ? "Proxy-Authorization" : "Authorization", strAuthenticate, true));
            return true;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("No credentials available for the ");
        if (realm == null) {
            stringBuffer2.append("default");
        } else {
            stringBuffer2.append('\'');
            stringBuffer2.append(realm);
            stringBuffer2.append('\'');
        }
        stringBuffer2.append(" authentication realm at ");
        stringBuffer2.append(host);
        throw new CredentialsNotAvailableException(stringBuffer2.toString());
    }

    private static boolean doAuthenticateDefault(HttpMethod httpMethod, HttpConnection httpConnection, HttpState httpState, boolean z11) throws AuthenticationException {
        if (httpMethod == null) {
            throw new IllegalArgumentException("HTTP method may not be null");
        }
        if (httpState == null) {
            throw new IllegalArgumentException("HTTP state may not be null");
        }
        String proxyHost = httpConnection != null ? z11 ? httpConnection.getProxyHost() : httpConnection.getHost() : null;
        Credentials proxyCredentials = z11 ? httpState.getProxyCredentials(null, proxyHost) : httpState.getCredentials(null, proxyHost);
        if (proxyCredentials == null) {
            return false;
        }
        if (!(proxyCredentials instanceof UsernamePasswordCredentials)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Credentials cannot be used for basic authentication: ");
            stringBuffer.append(proxyCredentials.toString());
            throw new InvalidCredentialsException(stringBuffer.toString());
        }
        String strAuthenticate = BasicScheme.authenticate((UsernamePasswordCredentials) proxyCredentials, httpMethod.getParams().getCredentialCharset());
        if (strAuthenticate == null) {
            return false;
        }
        httpMethod.addRequestHeader(new Header(z11 ? "Proxy-Authorization" : "Authorization", strAuthenticate, true));
        return true;
    }

    public static AuthScheme selectAuthScheme(Header[] headerArr) throws MalformedChallengeException {
        LOG.trace("enter HttpAuthenticator.selectAuthScheme(Header[])");
        if (headerArr == null) {
            throw new IllegalArgumentException("Array of challenges may not be null");
        }
        if (headerArr.length == 0) {
            throw new IllegalArgumentException("Array of challenges may not be empty");
        }
        HashMap map = new HashMap(headerArr.length);
        for (Header header : headerArr) {
            String value = header.getValue();
            map.put(AuthChallengeParser.extractScheme(value), value);
        }
        String str = (String) map.get("ntlm");
        if (str != null) {
            return new NTLMScheme(str);
        }
        String str2 = (String) map.get("digest");
        if (str2 != null) {
            return new DigestScheme(str2);
        }
        String str3 = (String) map.get(AuthState.PREEMPTIVE_AUTH_SCHEME);
        if (str3 != null) {
            return new BasicScheme(str3);
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Authentication scheme(s) not supported: ");
        stringBuffer.append(map.toString());
        throw new UnsupportedOperationException(stringBuffer.toString());
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }
}
