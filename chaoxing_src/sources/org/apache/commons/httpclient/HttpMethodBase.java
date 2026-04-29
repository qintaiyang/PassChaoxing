package org.apache.commons.httpclient;

import anet.channel.util.HttpConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collection;
import org.apache.commons.httpclient.auth.AuthState;
import org.apache.commons.httpclient.cookie.CookiePolicy;
import org.apache.commons.httpclient.cookie.CookieSpec;
import org.apache.commons.httpclient.cookie.CookieVersionSupport;
import org.apache.commons.httpclient.cookie.MalformedCookieException;
import org.apache.commons.httpclient.cookie.RFC2109Spec;
import org.apache.commons.httpclient.cookie.RFC2965Spec;
import org.apache.commons.httpclient.params.HttpMethodParams;
import org.apache.commons.httpclient.protocol.Protocol;
import org.apache.commons.httpclient.util.EncodingUtil;
import org.apache.commons.httpclient.util.ExceptionUtil;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.protocol.HTTP;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class HttpMethodBase implements HttpMethod {
    private static final int DEFAULT_INITIAL_BUFFER_SIZE = 4096;
    private static final Log LOG;
    private static final int RESPONSE_WAIT_TIME_MS = 3000;
    static /* synthetic */ Class class$org$apache$commons$httpclient$HttpMethodBase;
    private MethodRetryHandler methodRetryHandler;
    private HeaderGroup requestHeaders = new HeaderGroup();
    protected StatusLine statusLine = null;
    private HeaderGroup responseHeaders = new HeaderGroup();
    private HeaderGroup responseTrailerHeaders = new HeaderGroup();
    private String path = null;
    private String queryString = null;
    private InputStream responseStream = null;
    private HttpConnection responseConnection = null;
    private byte[] responseBody = null;
    private boolean followRedirects = false;
    private boolean doAuthentication = true;
    private HttpMethodParams params = new HttpMethodParams();
    private AuthState hostAuthState = new AuthState();
    private AuthState proxyAuthState = new AuthState();
    private boolean used = false;
    private int recoverableExceptionCount = 0;
    private HttpHost httphost = null;
    private boolean connectionCloseForced = false;
    protected HttpVersion effectiveVersion = null;
    private volatile boolean aborted = false;
    private boolean requestSent = false;
    private CookieSpec cookiespec = null;

    public HttpMethodBase() {
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void addRequestHeader(Header header) {
        Log log = LOG;
        log.trace("HttpMethodBase.addRequestHeader(Header)");
        if (header == null) {
            log.debug("null header value ignored");
        } else {
            getRequestHeaderGroup().addHeader(header);
        }
    }

    public void fakeResponse(StatusLine statusLine, HeaderGroup headerGroup, InputStream inputStream) {
        this.used = true;
        this.statusLine = statusLine;
        this.responseHeaders = headerGroup;
        this.responseBody = null;
        this.responseStream = inputStream;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public abstract String getName();

    @Override // org.apache.commons.httpclient.HttpMethod
    public Header[] getRequestHeaders() {
        return getRequestHeaderGroup().getAllHeaders();
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public byte[] getResponseBody() throws IOException {
        InputStream responseBodyAsStream;
        if (this.responseBody == null && (responseBodyAsStream = getResponseBodyAsStream()) != null) {
            long responseContentLength = getResponseContentLength();
            if (responseContentLength > 2147483647L) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Content too large to be buffered: ");
                stringBuffer.append(responseContentLength);
                stringBuffer.append(" bytes");
                throw new IOException(stringBuffer.toString());
            }
            int intParameter = getParams().getIntParameter(HttpMethodParams.BUFFER_WARN_TRIGGER_LIMIT, 1048576);
            if (responseContentLength == -1 || responseContentLength > intParameter) {
                LOG.warn("Going to buffer response body of large or unknown size. Using getResponseBodyAsStream instead is recommended.");
            }
            LOG.debug("Buffering response body");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(responseContentLength > 0 ? (int) responseContentLength : 4096);
            byte[] bArr = new byte[4096];
            while (true) {
                int i11 = responseBodyAsStream.read(bArr);
                if (i11 <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
            byteArrayOutputStream.close();
            setResponseStream(null);
            this.responseBody = byteArrayOutputStream.toByteArray();
        }
        return this.responseBody;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public String getResponseBodyAsString() throws IOException {
        byte[] responseBody = responseAvailable() ? getResponseBody() : null;
        if (responseBody != null) {
            return EncodingUtil.getString(responseBody, getResponseCharSet());
        }
        return null;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public Header[] getResponseHeaders(String str) {
        return getResponseHeaderGroup().getHeaders(str);
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public boolean isStrictMode() {
        return false;
    }

    public void readResponseBody(HttpState httpState, HttpConnection httpConnection) throws IllegalStateException, IOException {
        LOG.trace("enter HttpMethodBase.readResponseBody(HttpState, HttpConnection)");
        InputStream responseBody = readResponseBody(httpConnection);
        if (responseBody == null) {
            responseBodyConsumed();
        } else {
            httpConnection.setLastResponseInputStream(responseBody);
            setResponseStream(responseBody);
        }
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void removeRequestHeader(String str) {
        for (Header header : getRequestHeaderGroup().getHeaders(str)) {
            getRequestHeaderGroup().removeHeader(header);
        }
    }

    public void responseBodyConsumed() throws IOException {
        this.responseStream = null;
        HttpConnection httpConnection = this.responseConnection;
        if (httpConnection != null) {
            httpConnection.setLastResponseInputStream(null);
            if (shouldCloseConnection(this.responseConnection)) {
                this.responseConnection.close();
            } else {
                try {
                    if (this.responseConnection.isResponseAvailable()) {
                        if (getParams().isParameterTrue(HttpMethodParams.WARN_EXTRA_INPUT)) {
                            LOG.warn("Extra response data detected - closing connection");
                        }
                        this.responseConnection.close();
                    }
                } catch (IOException e11) {
                    LOG.warn(e11.getMessage());
                    this.responseConnection.close();
                }
            }
        }
        this.connectionCloseForced = false;
        ensureConnectionRelease();
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void setQueryString(String str) {
        this.queryString = str;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void setRequestHeader(String str, String str2) {
        setRequestHeader(new Header(str, str2));
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public boolean validate() {
        return true;
    }

    public boolean writeRequestBody(HttpState httpState, HttpConnection httpConnection) throws IOException {
        return true;
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$HttpMethodBase;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.HttpMethodBase");
            class$org$apache$commons$httpclient$HttpMethodBase = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    private static boolean canResponseHaveBody(int i11) {
        LOG.trace("enter HttpMethodBase.canResponseHaveBody(int)");
        return ((i11 >= 100 && i11 <= 199) || i11 == 204 || i11 == 304) ? false : true;
    }

    private void checkExecuteConditions(HttpState httpState, HttpConnection httpConnection) throws HttpException {
        if (httpState == null) {
            throw new IllegalArgumentException("HttpState parameter may not be null");
        }
        if (httpConnection == null) {
            throw new IllegalArgumentException("HttpConnection parameter may not be null");
        }
        if (this.aborted) {
            throw new IllegalStateException("Method has been aborted");
        }
        if (!validate()) {
            throw new ProtocolException("HttpMethodBase object not valid");
        }
    }

    private void ensureConnectionRelease() {
        HttpConnection httpConnection = this.responseConnection;
        if (httpConnection != null) {
            httpConnection.releaseConnection();
            this.responseConnection = null;
        }
    }

    public static String generateRequestLine(HttpConnection httpConnection, String str, String str2, String str3, String str4) {
        LOG.trace("enter HttpMethodBase.generateRequestLine(HttpConnection, String, String, String, String)");
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(" ");
        if (!httpConnection.isTransparent()) {
            Protocol protocol = httpConnection.getProtocol();
            stringBuffer.append(protocol.getScheme().toLowerCase());
            stringBuffer.append(HttpConstant.SCHEME_SPLIT);
            stringBuffer.append(httpConnection.getHost());
            if (httpConnection.getPort() != -1 && httpConnection.getPort() != protocol.getDefaultPort()) {
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(httpConnection.getPort());
            }
        }
        if (str2 == null) {
            stringBuffer.append("/");
        } else {
            if (!httpConnection.isTransparent() && !str2.startsWith("/")) {
                stringBuffer.append("/");
            }
            stringBuffer.append(str2);
        }
        if (str3 != null) {
            if (str3.indexOf("?") != 0) {
                stringBuffer.append("?");
            }
            stringBuffer.append(str3);
        }
        stringBuffer.append(" ");
        stringBuffer.append(str4);
        stringBuffer.append("\r\n");
        return stringBuffer.toString();
    }

    private CookieSpec getCookieSpec(HttpState httpState) {
        if (this.cookiespec == null) {
            int cookiePolicy = httpState.getCookiePolicy();
            if (cookiePolicy == -1) {
                this.cookiespec = CookiePolicy.getCookieSpec(this.params.getCookiePolicy());
            } else {
                this.cookiespec = CookiePolicy.getSpecByPolicy(cookiePolicy);
            }
            this.cookiespec.setValidDateFormats((Collection) this.params.getParameter(HttpMethodParams.DATE_PATTERNS));
        }
        return this.cookiespec;
    }

    private boolean responseAvailable() {
        return (this.responseBody == null && this.responseStream == null) ? false : true;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void abort() throws IOException {
        if (this.aborted) {
            return;
        }
        this.aborted = true;
        HttpConnection httpConnection = this.responseConnection;
        if (httpConnection != null) {
            httpConnection.close();
        }
    }

    public void addCookieRequestHeader(HttpState httpState, HttpConnection httpConnection) throws IOException, IllegalArgumentException {
        LOG.trace("enter HttpMethodBase.addCookieRequestHeader(HttpState, HttpConnection)");
        for (Header header : getRequestHeaderGroup().getHeaders(HttpConstant.COOKIE)) {
            if (header.isAutogenerated()) {
                getRequestHeaderGroup().removeHeader(header);
            }
        }
        CookieSpec cookieSpec = getCookieSpec(httpState);
        String virtualHost = this.params.getVirtualHost();
        if (virtualHost == null) {
            virtualHost = httpConnection.getHost();
        }
        Cookie[] cookieArrMatch = cookieSpec.match(virtualHost, httpConnection.getPort(), getPath(), httpConnection.isSecure(), httpState.getCookies());
        if (cookieArrMatch == null || cookieArrMatch.length <= 0) {
            return;
        }
        if (getParams().isParameterTrue(HttpMethodParams.SINGLE_COOKIE_HEADER)) {
            getRequestHeaderGroup().addHeader(new Header(HttpConstant.COOKIE, cookieSpec.formatCookies(cookieArrMatch), true));
        } else {
            for (Cookie cookie : cookieArrMatch) {
                getRequestHeaderGroup().addHeader(new Header(HttpConstant.COOKIE, cookieSpec.formatCookie(cookie), true));
            }
        }
        if (cookieSpec instanceof CookieVersionSupport) {
            CookieVersionSupport cookieVersionSupport = (CookieVersionSupport) cookieSpec;
            int version = cookieVersionSupport.getVersion();
            boolean z11 = false;
            for (Cookie cookie2 : cookieArrMatch) {
                if (version != cookie2.getVersion()) {
                    z11 = true;
                }
            }
            if (z11) {
                getRequestHeaderGroup().addHeader(cookieVersionSupport.getVersionHeader());
            }
        }
    }

    public void addHostRequestHeader(HttpState httpState, HttpConnection httpConnection) throws IOException {
        Log log = LOG;
        log.trace("enter HttpMethodBase.addHostRequestHeader(HttpState, HttpConnection)");
        String virtualHost = this.params.getVirtualHost();
        if (virtualHost != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Using virtual host name: ");
            stringBuffer.append(virtualHost);
            log.debug(stringBuffer.toString());
        } else {
            virtualHost = httpConnection.getHost();
        }
        int port = httpConnection.getPort();
        if (log.isDebugEnabled()) {
            log.debug("Adding Host request header");
        }
        if (httpConnection.getProtocol().getDefaultPort() != port) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(virtualHost);
            stringBuffer2.append(Constants.COLON_SEPARATOR);
            stringBuffer2.append(port);
            virtualHost = stringBuffer2.toString();
        }
        setRequestHeader("Host", virtualHost);
    }

    public void addProxyConnectionHeader(HttpState httpState, HttpConnection httpConnection) throws IOException {
        LOG.trace("enter HttpMethodBase.addProxyConnectionHeader(HttpState, HttpConnection)");
        if (httpConnection.isTransparent() || getRequestHeader("Proxy-Connection") != null) {
            return;
        }
        addRequestHeader("Proxy-Connection", HTTP.CONN_KEEP_ALIVE);
    }

    public void addRequestHeaders(HttpState httpState, HttpConnection httpConnection) throws IOException, IllegalArgumentException {
        LOG.trace("enter HttpMethodBase.addRequestHeaders(HttpState, HttpConnection)");
        addUserAgentRequestHeader(httpState, httpConnection);
        addHostRequestHeader(httpState, httpConnection);
        addCookieRequestHeader(httpState, httpConnection);
        addProxyConnectionHeader(httpState, httpConnection);
    }

    public void addUserAgentRequestHeader(HttpState httpState, HttpConnection httpConnection) throws IOException {
        LOG.trace("enter HttpMethodBase.addUserAgentRequestHeaders(HttpState, HttpConnection)");
        if (getRequestHeader("User-Agent") == null) {
            String str = (String) getParams().getParameter("http.useragent");
            if (str == null) {
                str = "Jakarta Commons-HttpClient";
            }
            setRequestHeader("User-Agent", str);
        }
    }

    public void checkNotUsed() throws IllegalStateException {
        if (this.used) {
            throw new IllegalStateException("Already used.");
        }
    }

    public void checkUsed() throws IllegalStateException {
        if (!this.used) {
            throw new IllegalStateException("Not Used.");
        }
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public int execute(HttpState httpState, HttpConnection httpConnection) throws IllegalStateException, IOException, IllegalArgumentException {
        LOG.trace("enter HttpMethodBase.execute(HttpState, HttpConnection)");
        this.responseConnection = httpConnection;
        checkExecuteConditions(httpState, httpConnection);
        this.statusLine = null;
        this.connectionCloseForced = false;
        httpConnection.setLastResponseInputStream(null);
        if (this.effectiveVersion == null) {
            this.effectiveVersion = this.params.getVersion();
        }
        writeRequest(httpState, httpConnection);
        this.requestSent = true;
        readResponse(httpState, httpConnection);
        this.used = true;
        return this.statusLine.getStatusCode();
    }

    public String getAuthenticationRealm() {
        return this.hostAuthState.getRealm();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getContentCharSet(Header header) {
        String value;
        NameValuePair parameterByName;
        Log log = LOG;
        log.trace("enter getContentCharSet( Header contentheader )");
        if (header != null) {
            HeaderElement[] elements = header.getElements();
            value = (elements.length != 1 || (parameterByName = elements[0].getParameterByName("charset")) == null) ? null : parameterByName.getValue();
        }
        if (value == null) {
            value = getParams().getContentCharset();
            if (log.isDebugEnabled()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Default charset used: ");
                stringBuffer.append(value);
                log.debug(stringBuffer.toString());
            }
        }
        return value;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public boolean getDoAuthentication() {
        return this.doAuthentication;
    }

    public HttpVersion getEffectiveVersion() {
        return this.effectiveVersion;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public boolean getFollowRedirects() {
        return this.followRedirects;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public AuthState getHostAuthState() {
        return this.hostAuthState;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public HostConfiguration getHostConfiguration() {
        HostConfiguration hostConfiguration = new HostConfiguration();
        hostConfiguration.setHost(this.httphost);
        return hostConfiguration;
    }

    public MethodRetryHandler getMethodRetryHandler() {
        return this.methodRetryHandler;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public HttpMethodParams getParams() {
        return this.params;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public String getPath() {
        String str = this.path;
        return (str == null || str.equals("")) ? "/" : this.path;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public AuthState getProxyAuthState() {
        return this.proxyAuthState;
    }

    public String getProxyAuthenticationRealm() {
        return this.proxyAuthState.getRealm();
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public String getQueryString() {
        return this.queryString;
    }

    public int getRecoverableExceptionCount() {
        return this.recoverableExceptionCount;
    }

    public String getRequestCharSet() {
        return getContentCharSet(getRequestHeader("Content-Type"));
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public Header getRequestHeader(String str) {
        if (str == null) {
            return null;
        }
        return getRequestHeaderGroup().getCondensedHeader(str);
    }

    public HeaderGroup getRequestHeaderGroup() {
        return this.requestHeaders;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public Header[] getRequestHeaders(String str) {
        return getRequestHeaderGroup().getHeaders(str);
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public InputStream getResponseBodyAsStream() throws IOException {
        InputStream inputStream = this.responseStream;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.responseBody == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.responseBody);
        LOG.debug("re-creating response stream from byte array");
        return byteArrayInputStream;
    }

    public String getResponseCharSet() {
        return getContentCharSet(getResponseHeader("Content-Type"));
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public Header getResponseFooter(String str) {
        if (str == null) {
            return null;
        }
        return getResponseTrailerHeaderGroup().getCondensedHeader(str);
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public Header getResponseHeader(String str) {
        if (str == null) {
            return null;
        }
        return getResponseHeaderGroup().getCondensedHeader(str);
    }

    public HeaderGroup getResponseHeaderGroup() {
        return this.responseHeaders;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public Header[] getResponseHeaders() {
        return getResponseHeaderGroup().getAllHeaders();
    }

    public InputStream getResponseStream() {
        return this.responseStream;
    }

    public HeaderGroup getResponseTrailerHeaderGroup() {
        return this.responseTrailerHeaders;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public int getStatusCode() {
        return this.statusLine.getStatusCode();
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public StatusLine getStatusLine() {
        return this.statusLine;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public String getStatusText() {
        return this.statusLine.getReasonPhrase();
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public URI getURI() throws URIException {
        StringBuffer stringBuffer = new StringBuffer();
        HttpHost httpHost = this.httphost;
        if (httpHost != null) {
            stringBuffer.append(httpHost.getProtocol().getScheme());
            stringBuffer.append(HttpConstant.SCHEME_SPLIT);
            stringBuffer.append(this.httphost.getHostName());
            int port = this.httphost.getPort();
            if (port != -1 && port != this.httphost.getProtocol().getDefaultPort()) {
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(port);
            }
        }
        stringBuffer.append(this.path);
        if (this.queryString != null) {
            stringBuffer.append('?');
            stringBuffer.append(this.queryString);
        }
        return new URI(stringBuffer.toString(), true, getParams().getUriCharset());
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public boolean hasBeenUsed() {
        return this.used;
    }

    public boolean isAborted() {
        return this.aborted;
    }

    public boolean isConnectionCloseForced() {
        return this.connectionCloseForced;
    }

    public boolean isHttp11() {
        return this.params.getVersion().equals(HttpVersion.HTTP_1_1);
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public boolean isRequestSent() {
        return this.requestSent;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void processCookieHeaders(CookieSpec cookieSpec, Header[] headerArr, HttpState httpState, HttpConnection httpConnection) throws IllegalArgumentException {
        CookieSpec cookieSpec2;
        Cookie[] cookieArr;
        LOG.trace("enter HttpMethodBase.processCookieHeaders(Header[], HttpState, HttpConnection)");
        String virtualHost = this.params.getVirtualHost();
        if (virtualHost == null) {
            virtualHost = httpConnection.getHost();
        }
        String str = virtualHost;
        int i11 = 0;
        while (i11 < headerArr.length) {
            Header header = headerArr[i11];
            try {
                cookieSpec2 = cookieSpec;
            } catch (MalformedCookieException e11) {
                e = e11;
                cookieSpec2 = cookieSpec;
            }
            try {
                cookieArr = cookieSpec2.parse(str, httpConnection.getPort(), getPath(), httpConnection.isSecure(), header);
            } catch (MalformedCookieException e12) {
                e = e12;
                MalformedCookieException malformedCookieException = e;
                Log log = LOG;
                if (log.isWarnEnabled()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Invalid cookie header: \"");
                    stringBuffer.append(header.getValue());
                    stringBuffer.append("\". ");
                    stringBuffer.append(malformedCookieException.getMessage());
                    log.warn(stringBuffer.toString());
                }
                cookieArr = null;
                if (cookieArr == null) {
                }
                i11++;
                cookieSpec = cookieSpec2;
            }
            if (cookieArr == null) {
                for (Cookie cookie : cookieArr) {
                    try {
                        cookieSpec2.validate(str, httpConnection.getPort(), getPath(), httpConnection.isSecure(), cookie);
                        httpState.addCookie(cookie);
                        Log log2 = LOG;
                        if (log2.isDebugEnabled()) {
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("Cookie accepted: \"");
                            stringBuffer2.append(cookieSpec2.formatCookie(cookie));
                            stringBuffer2.append("\"");
                            log2.debug(stringBuffer2.toString());
                        }
                    } catch (MalformedCookieException e13) {
                        Log log3 = LOG;
                        if (log3.isWarnEnabled()) {
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append("Cookie rejected: \"");
                            stringBuffer3.append(cookieSpec2.formatCookie(cookie));
                            stringBuffer3.append("\". ");
                            stringBuffer3.append(e13.getMessage());
                            log3.warn(stringBuffer3.toString());
                        }
                    }
                }
            }
            i11++;
            cookieSpec = cookieSpec2;
        }
    }

    public void processResponseHeaders(HttpState httpState, HttpConnection httpConnection) throws IllegalArgumentException {
        LOG.trace("enter HttpMethodBase.processResponseHeaders(HttpState, HttpConnection)");
        CookieSpec cookieSpec = getCookieSpec(httpState);
        processCookieHeaders(cookieSpec, getResponseHeaderGroup().getHeaders(RFC2109Spec.SET_COOKIE_KEY), httpState, httpConnection);
        if (!(cookieSpec instanceof CookieVersionSupport) || ((CookieVersionSupport) cookieSpec).getVersion() <= 0) {
            return;
        }
        processCookieHeaders(cookieSpec, getResponseHeaderGroup().getHeaders(RFC2965Spec.SET_COOKIE2_KEY), httpState, httpConnection);
    }

    public void readResponse(HttpState httpState, HttpConnection httpConnection) throws IllegalStateException, IOException, IllegalArgumentException {
        LOG.trace("enter HttpMethodBase.readResponse(HttpState, HttpConnection)");
        while (this.statusLine == null) {
            readStatusLine(httpState, httpConnection);
            processStatusLine(httpState, httpConnection);
            readResponseHeaders(httpState, httpConnection);
            processResponseHeaders(httpState, httpConnection);
            int statusCode = this.statusLine.getStatusCode();
            if (statusCode >= 100 && statusCode < 200) {
                Log log = LOG;
                if (log.isInfoEnabled()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Discarding unexpected response: ");
                    stringBuffer.append(this.statusLine.toString());
                    log.info(stringBuffer.toString());
                }
                this.statusLine = null;
            }
        }
        readResponseBody(httpState, httpConnection);
        processResponseBody(httpState, httpConnection);
    }

    public void readResponseHeaders(HttpState httpState, HttpConnection httpConnection) throws IOException {
        LOG.trace("enter HttpMethodBase.readResponseHeaders(HttpState,HttpConnection)");
        getResponseHeaderGroup().clear();
        getResponseHeaderGroup().setHeaders(HttpParser.parseHeaders(httpConnection.getResponseInputStream(), getParams().getHttpElementCharset()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ce, code lost:
    
        r0 = new java.lang.StringBuffer();
        r0.append("The server ");
        r0.append(r8.getHost());
        r0.append(" failed to respond with a valid HTTP response");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ec, code lost:
    
        throw new org.apache.commons.httpclient.ProtocolException(r0.toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void readStatusLine(HttpState httpState, HttpConnection httpConnection) throws IllegalStateException, IOException {
        LOG.trace("enter HttpMethodBase.readStatusLine(HttpState, HttpConnection)");
        int intParameter = getParams().getIntParameter(HttpMethodParams.STATUS_LINE_GARBAGE_LIMIT, Integer.MAX_VALUE);
        int i11 = 0;
        while (true) {
            String line = httpConnection.readLine(getParams().getHttpElementCharset());
            if (line == null && i11 == 0) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("The server ");
                stringBuffer.append(httpConnection.getHost());
                stringBuffer.append(" failed to respond");
                throw new NoHttpResponseException(stringBuffer.toString());
            }
            if (Wire.HEADER_WIRE.enabled()) {
                Wire wire = Wire.HEADER_WIRE;
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(line);
                stringBuffer2.append("\r\n");
                wire.input(stringBuffer2.toString());
            }
            if (line != null && StatusLine.startsWithHTTP(line)) {
                StatusLine statusLine = new StatusLine(line);
                this.statusLine = statusLine;
                String httpVersion = statusLine.getHttpVersion();
                if (!getParams().isParameterFalse(HttpMethodParams.UNAMBIGUOUS_STATUS_LINE) || !httpVersion.equals(org.apache.http.HttpVersion.HTTP)) {
                    this.effectiveVersion = HttpVersion.parse(httpVersion);
                    return;
                }
                getParams().setVersion(HttpVersion.HTTP_1_0);
                Log log = LOG;
                if (log.isWarnEnabled()) {
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("Ambiguous status line (HTTP protocol version missing):");
                    stringBuffer3.append(this.statusLine.toString());
                    log.warn(stringBuffer3.toString());
                    return;
                }
                return;
            }
            if (line == null || i11 >= intParameter) {
                break;
            } else {
                i11++;
            }
        }
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void recycle() {
        LOG.trace("enter HttpMethodBase.recycle()");
        releaseConnection();
        this.path = null;
        this.followRedirects = false;
        this.doAuthentication = true;
        this.queryString = null;
        getRequestHeaderGroup().clear();
        getResponseHeaderGroup().clear();
        getResponseTrailerHeaderGroup().clear();
        this.statusLine = null;
        this.effectiveVersion = null;
        this.aborted = false;
        this.used = false;
        this.params = new HttpMethodParams();
        this.responseBody = null;
        this.recoverableExceptionCount = 0;
        this.connectionCloseForced = false;
        this.hostAuthState.invalidate();
        this.proxyAuthState.invalidate();
        this.cookiespec = null;
        this.requestSent = false;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void releaseConnection() {
        try {
            InputStream inputStream = this.responseStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
        } finally {
            ensureConnectionRelease();
        }
    }

    public void setConnectionCloseForced(boolean z11) {
        Log log = LOG;
        if (log.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Force-close connection: ");
            stringBuffer.append(z11);
            log.debug(stringBuffer.toString());
        }
        this.connectionCloseForced = z11;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void setDoAuthentication(boolean z11) {
        this.doAuthentication = z11;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void setFollowRedirects(boolean z11) {
        this.followRedirects = z11;
    }

    public void setHostConfiguration(HostConfiguration hostConfiguration) {
        if (hostConfiguration != null) {
            this.httphost = new HttpHost(hostConfiguration.getHost(), hostConfiguration.getPort(), hostConfiguration.getProtocol());
        } else {
            this.httphost = null;
        }
    }

    public void setHttp11(boolean z11) {
        if (z11) {
            this.params.setVersion(HttpVersion.HTTP_1_1);
        } else {
            this.params.setVersion(HttpVersion.HTTP_1_0);
        }
    }

    public void setMethodRetryHandler(MethodRetryHandler methodRetryHandler) {
        this.methodRetryHandler = methodRetryHandler;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void setParams(HttpMethodParams httpMethodParams) {
        if (httpMethodParams == null) {
            throw new IllegalArgumentException("Parameters may not be null");
        }
        this.params = httpMethodParams;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void setPath(String str) {
        this.path = str;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void setQueryString(NameValuePair[] nameValuePairArr) {
        LOG.trace("enter HttpMethodBase.setQueryString(NameValuePair[])");
        this.queryString = EncodingUtil.formUrlEncode(nameValuePairArr, "UTF-8");
    }

    public void setResponseStream(InputStream inputStream) {
        this.responseStream = inputStream;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void setStrictMode(boolean z11) {
        if (z11) {
            this.params.makeStrict();
        } else {
            this.params.makeLenient();
        }
    }

    public void writeRequest(HttpState httpState, HttpConnection httpConnection) throws IllegalStateException, IOException, IllegalArgumentException {
        Log log = LOG;
        log.trace("enter HttpMethodBase.writeRequest(HttpState, HttpConnection)");
        writeRequestLine(httpState, httpConnection);
        writeRequestHeaders(httpState, httpConnection);
        httpConnection.writeLine();
        if (Wire.HEADER_WIRE.enabled()) {
            Wire.HEADER_WIRE.output("\r\n");
        }
        HttpVersion version = getParams().getVersion();
        Header requestHeader = getRequestHeader("Expect");
        String value = requestHeader != null ? requestHeader.getValue() : null;
        if (value != null && value.compareToIgnoreCase(HTTP.EXPECT_CONTINUE) == 0) {
            if (version.greaterEquals(HttpVersion.HTTP_1_1)) {
                httpConnection.flushRequestOutputStream();
                int soTimeout = httpConnection.getParams().getSoTimeout();
                try {
                    try {
                        httpConnection.setSocketTimeout(3000);
                        readStatusLine(httpState, httpConnection);
                        processStatusLine(httpState, httpConnection);
                        readResponseHeaders(httpState, httpConnection);
                        processResponseHeaders(httpState, httpConnection);
                    } catch (InterruptedIOException e11) {
                        if (!ExceptionUtil.isSocketTimeoutException(e11)) {
                            throw e11;
                        }
                        removeRequestHeader("Expect");
                        LOG.info("100 (continue) read timeout. Resume sending the request");
                    }
                    if (this.statusLine.getStatusCode() != 100) {
                        return;
                    }
                    this.statusLine = null;
                    log.debug("OK to continue received");
                } finally {
                    httpConnection.setSocketTimeout(soTimeout);
                }
            } else {
                removeRequestHeader("Expect");
                log.info("'Expect: 100-continue' handshake is only supported by HTTP/1.1 or higher");
            }
        }
        writeRequestBody(httpState, httpConnection);
        httpConnection.flushRequestOutputStream();
    }

    public void writeRequestHeaders(HttpState httpState, HttpConnection httpConnection) throws IllegalStateException, IOException, IllegalArgumentException {
        LOG.trace("enter HttpMethodBase.writeRequestHeaders(HttpState,HttpConnection)");
        addRequestHeaders(httpState, httpConnection);
        String httpElementCharset = getParams().getHttpElementCharset();
        for (Header header : getRequestHeaders()) {
            String externalForm = header.toExternalForm();
            if (Wire.HEADER_WIRE.enabled()) {
                Wire.HEADER_WIRE.output(externalForm);
            }
            httpConnection.print(externalForm, httpElementCharset);
        }
    }

    public void writeRequestLine(HttpState httpState, HttpConnection httpConnection) throws IllegalStateException, IOException {
        LOG.trace("enter HttpMethodBase.writeRequestLine(HttpState, HttpConnection)");
        String requestLine = getRequestLine(httpConnection);
        if (Wire.HEADER_WIRE.enabled()) {
            Wire.HEADER_WIRE.output(requestLine);
        }
        httpConnection.print(requestLine, getParams().getHttpElementCharset());
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    private String getRequestLine(HttpConnection httpConnection) {
        return generateRequestLine(httpConnection, getName(), getPath(), getQueryString(), this.effectiveVersion.toString());
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void addResponseFooter(Header header) {
        getResponseTrailerHeaderGroup().addHeader(header);
    }

    public long getResponseContentLength() {
        Header[] headers = getResponseHeaderGroup().getHeaders("Content-Length");
        if (headers.length == 0) {
            return -1L;
        }
        if (headers.length > 1) {
            LOG.warn("Multiple content-length headers detected");
        }
        for (int length = headers.length - 1; length >= 0; length--) {
            try {
                return Long.parseLong(headers[length].getValue());
            } catch (NumberFormatException e11) {
                Log log = LOG;
                if (log.isWarnEnabled()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Invalid content-length value: ");
                    stringBuffer.append(e11.getMessage());
                    log.warn(stringBuffer.toString());
                }
            }
        }
        return -1L;
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public Header[] getResponseFooters() {
        return getResponseTrailerHeaderGroup().getAllHeaders();
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void setRequestHeader(Header header) {
        for (Header header2 : getRequestHeaderGroup().getHeaders(header.getName())) {
            getRequestHeaderGroup().removeHeader(header2);
        }
        getRequestHeaderGroup().addHeader(header);
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void setURI(URI uri) throws URIException {
        String escapedPath;
        if (uri.isAbsoluteURI()) {
            this.httphost = new HttpHost(uri);
        }
        if (uri.getPath() == null) {
            escapedPath = "/";
        } else {
            escapedPath = uri.getEscapedPath();
        }
        setPath(escapedPath);
        setQueryString(uri.getEscapedQuery());
    }

    public boolean shouldCloseConnection(HttpConnection httpConnection) {
        Header firstHeader;
        if (isConnectionCloseForced()) {
            LOG.debug("Should force-close connection.");
            return true;
        }
        if (!httpConnection.isTransparent()) {
            firstHeader = this.responseHeaders.getFirstHeader("proxy-connection");
        } else {
            firstHeader = null;
        }
        if (firstHeader == null) {
            firstHeader = this.responseHeaders.getFirstHeader("connection");
        }
        if (firstHeader == null) {
            firstHeader = this.requestHeaders.getFirstHeader("connection");
        }
        if (firstHeader != null) {
            if (firstHeader.getValue().equalsIgnoreCase("close")) {
                Log log = LOG;
                if (log.isDebugEnabled()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Should close connection in response to directive: ");
                    stringBuffer.append(firstHeader.getValue());
                    log.debug(stringBuffer.toString());
                }
                return true;
            }
            if (firstHeader.getValue().equalsIgnoreCase("keep-alive")) {
                Log log2 = LOG;
                if (log2.isDebugEnabled()) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("Should NOT close connection in response to directive: ");
                    stringBuffer2.append(firstHeader.getValue());
                    log2.debug(stringBuffer2.toString());
                    return false;
                }
                return false;
            }
            Log log3 = LOG;
            if (log3.isDebugEnabled()) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("Unknown directive: ");
                stringBuffer3.append(firstHeader.toExternalForm());
                log3.debug(stringBuffer3.toString());
            }
        }
        Log log4 = LOG;
        log4.debug("Resorting to protocol version default close connection policy");
        if (this.effectiveVersion.greaterEquals(HttpVersion.HTTP_1_1)) {
            if (log4.isDebugEnabled()) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("Should NOT close connection, using ");
                stringBuffer4.append(this.effectiveVersion.toString());
                log4.debug(stringBuffer4.toString());
            }
        } else if (log4.isDebugEnabled()) {
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("Should close connection, using ");
            stringBuffer5.append(this.effectiveVersion.toString());
            log4.debug(stringBuffer5.toString());
        }
        return this.effectiveVersion.lessEquals(HttpVersion.HTTP_1_0);
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void addRequestHeader(String str, String str2) {
        addRequestHeader(new Header(str, str2));
    }

    public String getResponseBodyAsString(int i11) throws IOException {
        if (i11 >= 0) {
            byte[] responseBody = responseAvailable() ? getResponseBody(i11) : null;
            if (responseBody != null) {
                return EncodingUtil.getString(responseBody, getResponseCharSet());
            }
            return null;
        }
        throw new IllegalArgumentException("maxlen must be positive");
    }

    @Override // org.apache.commons.httpclient.HttpMethod
    public void removeRequestHeader(Header header) {
        if (header == null) {
            return;
        }
        getRequestHeaderGroup().removeHeader(header);
    }

    private InputStream readResponseBody(HttpConnection httpConnection) throws IllegalStateException, IOException {
        InputStream contentLengthInputStream;
        Log log = LOG;
        log.trace("enter HttpMethodBase.readResponseBody(HttpConnection)");
        this.responseBody = null;
        InputStream responseInputStream = httpConnection.getResponseInputStream();
        if (Wire.CONTENT_WIRE.enabled()) {
            responseInputStream = new WireLogInputStream(responseInputStream, Wire.CONTENT_WIRE);
        }
        boolean zCanResponseHaveBody = canResponseHaveBody(this.statusLine.getStatusCode());
        Header firstHeader = this.responseHeaders.getFirstHeader("Transfer-Encoding");
        if (firstHeader != null) {
            String value = firstHeader.getValue();
            if (!"chunked".equalsIgnoreCase(value) && !HTTP.IDENTITY_CODING.equalsIgnoreCase(value) && log.isWarnEnabled()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Unsupported transfer encoding: ");
                stringBuffer.append(value);
                log.warn(stringBuffer.toString());
            }
            HeaderElement[] elements = firstHeader.getElements();
            int length = elements.length;
            if (length > 0 && "chunked".equalsIgnoreCase(elements[length - 1].getName())) {
                if (httpConnection.isResponseAvailable(httpConnection.getParams().getSoTimeout())) {
                    contentLengthInputStream = new ChunkedInputStream(responseInputStream, this);
                    responseInputStream = contentLengthInputStream;
                } else if (!getParams().isParameterTrue("http.protocol.strict-transfer-encoding")) {
                    log.warn("Chunk-encoded body missing");
                    responseInputStream = null;
                } else {
                    throw new ProtocolException("Chunk-encoded body declared but not sent");
                }
            } else {
                log.info("Response content is not chunk-encoded");
                setConnectionCloseForced(true);
            }
        } else {
            long responseContentLength = getResponseContentLength();
            if (responseContentLength == -1) {
                if (zCanResponseHaveBody && this.effectiveVersion.greaterEquals(HttpVersion.HTTP_1_1)) {
                    Header firstHeader2 = this.responseHeaders.getFirstHeader("Connection");
                    if (!"close".equalsIgnoreCase(firstHeader2 != null ? firstHeader2.getValue() : null)) {
                        log.info("Response content length is not known");
                        setConnectionCloseForced(true);
                    }
                }
            } else {
                contentLengthInputStream = new ContentLengthInputStream(responseInputStream, responseContentLength);
                responseInputStream = contentLengthInputStream;
            }
        }
        InputStream inputStream = zCanResponseHaveBody ? responseInputStream : null;
        return inputStream != null ? new AutoCloseInputStream(inputStream, new ResponseConsumedWatcher() { // from class: org.apache.commons.httpclient.HttpMethodBase.1
            @Override // org.apache.commons.httpclient.ResponseConsumedWatcher
            public void responseConsumed() throws IOException {
                HttpMethodBase.this.responseBodyConsumed();
            }
        }) : inputStream;
    }

    public byte[] getResponseBody(int i11) throws IOException {
        InputStream responseBodyAsStream;
        if (i11 >= 0) {
            if (this.responseBody == null && (responseBodyAsStream = getResponseBodyAsStream()) != null) {
                long responseContentLength = getResponseContentLength();
                if (responseContentLength != -1 && responseContentLength > i11) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Content-Length is ");
                    stringBuffer.append(responseContentLength);
                    throw new HttpContentTooLargeException(stringBuffer.toString(), i11);
                }
                LOG.debug("Buffering response body");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(responseContentLength > 0 ? (int) responseContentLength : 4096);
                byte[] bArr = new byte[2048];
                int i12 = 0;
                do {
                    int i13 = responseBodyAsStream.read(bArr, 0, Math.min(2048, i11 - i12));
                    if (i13 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i13);
                    i12 += i13;
                } while (i12 < i11);
                setResponseStream(null);
                if (i12 == i11 && responseBodyAsStream.read() != -1) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("Content-Length not known but larger than ");
                    stringBuffer2.append(i11);
                    throw new HttpContentTooLargeException(stringBuffer2.toString(), i11);
                }
                this.responseBody = byteArrayOutputStream.toByteArray();
            }
            return this.responseBody;
        }
        throw new IllegalArgumentException("maxlen must be positive");
    }

    public HttpMethodBase(String str) throws IllegalStateException, IllegalArgumentException {
        if (str != null) {
            try {
                str = str.equals("") ? "/" : str;
            } catch (URIException e11) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Invalid uri '");
                stringBuffer.append(str);
                stringBuffer.append("': ");
                stringBuffer.append(e11.getMessage());
                throw new IllegalArgumentException(stringBuffer.toString());
            }
        }
        setURI(new URI(str, true, getParams().getUriCharset()));
    }

    public void processResponseBody(HttpState httpState, HttpConnection httpConnection) {
    }

    public void processStatusLine(HttpState httpState, HttpConnection httpConnection) {
    }
}
