package org.apache.commons.httpclient;

import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ConnectMethod extends HttpMethodBase {
    private static final Log LOG;
    public static final String NAME = "CONNECT";
    static /* synthetic */ Class class$org$apache$commons$httpclient$ConnectMethod;
    private final HostConfiguration targethost;

    public ConnectMethod() {
        this.targethost = null;
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$ConnectMethod;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.ConnectMethod");
            class$org$apache$commons$httpclient$ConnectMethod = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase
    public void addRequestHeaders(HttpState httpState, HttpConnection httpConnection) throws IOException {
        LOG.trace("enter ConnectMethod.addRequestHeaders(HttpState, HttpConnection)");
        addUserAgentRequestHeader(httpState, httpConnection);
        addHostRequestHeader(httpState, httpConnection);
        addProxyConnectionHeader(httpState, httpConnection);
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase, org.apache.commons.httpclient.HttpMethod
    public int execute(HttpState httpState, HttpConnection httpConnection) throws IOException {
        Log log = LOG;
        log.trace("enter ConnectMethod.execute(HttpState, HttpConnection)");
        int iExecute = super.execute(httpState, httpConnection);
        if (log.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("CONNECT status code ");
            stringBuffer.append(iExecute);
            log.debug(stringBuffer.toString());
        }
        return iExecute;
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase, org.apache.commons.httpclient.HttpMethod
    public String getName() {
        return NAME;
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase, org.apache.commons.httpclient.HttpMethod
    public String getPath() {
        if (this.targethost == null) {
            return "/";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.targethost.getHost());
        int port = this.targethost.getPort();
        if (port == -1) {
            port = this.targethost.getProtocol().getDefaultPort();
        }
        stringBuffer.append(':');
        stringBuffer.append(port);
        return stringBuffer.toString();
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase
    public void writeRequestLine(HttpState httpState, HttpConnection httpConnection) throws IllegalStateException, IOException {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getName());
        stringBuffer.append(C34207e.f129636e);
        if (this.targethost != null) {
            stringBuffer.append(getPath());
        } else {
            int port = httpConnection.getPort();
            if (port == -1) {
                port = httpConnection.getProtocol().getDefaultPort();
            }
            stringBuffer.append(httpConnection.getHost());
            stringBuffer.append(':');
            stringBuffer.append(port);
        }
        stringBuffer.append(" ");
        stringBuffer.append(getEffectiveVersion());
        String string = stringBuffer.toString();
        httpConnection.printLine(string, getParams().getHttpElementCharset());
        if (Wire.HEADER_WIRE.enabled()) {
            Wire.HEADER_WIRE.output(string);
        }
    }

    public ConnectMethod(HttpMethod httpMethod) {
        this.targethost = null;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase, org.apache.commons.httpclient.HttpMethod
    public URI getURI() throws URIException {
        return new URI(getPath(), true, getParams().getUriCharset());
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase
    public boolean shouldCloseConnection(HttpConnection httpConnection) {
        Header responseHeader;
        if (getStatusCode() == 200) {
            if (!httpConnection.isTransparent()) {
                responseHeader = getResponseHeader("proxy-connection");
            } else {
                responseHeader = null;
            }
            if (responseHeader == null) {
                responseHeader = getResponseHeader("connection");
            }
            if (responseHeader != null && responseHeader.getValue().equalsIgnoreCase("close")) {
                Log log = LOG;
                if (log.isWarnEnabled()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Invalid header encountered '");
                    stringBuffer.append(responseHeader.toExternalForm());
                    stringBuffer.append("' in response ");
                    stringBuffer.append(getStatusLine().toString());
                    log.warn(stringBuffer.toString());
                    return false;
                }
                return false;
            }
            return false;
        }
        return super.shouldCloseConnection(httpConnection);
    }

    public ConnectMethod(HostConfiguration hostConfiguration) {
        if (hostConfiguration != null) {
            this.targethost = hostConfiguration;
            return;
        }
        throw new IllegalArgumentException("Target host may not be null");
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase
    public void addCookieRequestHeader(HttpState httpState, HttpConnection httpConnection) throws IOException {
    }
}
