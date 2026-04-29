package org.apache.commons.httpclient.methods;

import anet.channel.request.Request;
import java.util.Enumeration;
import java.util.StringTokenizer;
import java.util.Vector;
import org.apache.commons.httpclient.Header;
import org.apache.commons.httpclient.HttpConnection;
import org.apache.commons.httpclient.HttpMethodBase;
import org.apache.commons.httpclient.HttpState;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class OptionsMethod extends HttpMethodBase {
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$methods$OptionsMethod;
    private Vector methodsAllowed;

    public OptionsMethod() {
        this.methodsAllowed = new Vector();
    }

    public boolean needContentLength() {
        return false;
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$methods$OptionsMethod;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.methods.OptionsMethod");
            class$org$apache$commons$httpclient$methods$OptionsMethod = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase, org.apache.commons.httpclient.HttpMethod
    public String getName() {
        return Request.Method.OPTION;
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase
    public void processResponseHeaders(HttpState httpState, HttpConnection httpConnection) {
        LOG.trace("enter OptionsMethod.processResponseHeaders(HttpState, HttpConnection)");
        Header responseHeader = getResponseHeader("allow");
        if (responseHeader != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(responseHeader.getValue(), ",");
            while (stringTokenizer.hasMoreElements()) {
                this.methodsAllowed.addElement(stringTokenizer.nextToken().trim().toUpperCase());
            }
        }
    }

    public OptionsMethod(String str) {
        super(str);
        this.methodsAllowed = new Vector();
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public Enumeration getAllowedMethods() throws IllegalStateException {
        checkUsed();
        return this.methodsAllowed.elements();
    }

    public boolean isAllowed(String str) throws IllegalStateException {
        checkUsed();
        return this.methodsAllowed.contains(str);
    }
}
