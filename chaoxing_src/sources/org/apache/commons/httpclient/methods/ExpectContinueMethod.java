package org.apache.commons.httpclient.methods;

import java.io.IOException;
import org.apache.commons.httpclient.HttpConnection;
import org.apache.commons.httpclient.HttpMethodBase;
import org.apache.commons.httpclient.HttpState;
import org.apache.commons.httpclient.HttpVersion;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.protocol.HTTP;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class ExpectContinueMethod extends HttpMethodBase {
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$methods$ExpectContinueMethod;

    public ExpectContinueMethod() {
    }

    public abstract boolean hasRequestContent();

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$methods$ExpectContinueMethod;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.methods.ExpectContinueMethod");
            class$org$apache$commons$httpclient$methods$ExpectContinueMethod = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    public ExpectContinueMethod(String str) {
        super(str);
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase
    public void addRequestHeaders(HttpState httpState, HttpConnection httpConnection) throws IOException, IllegalArgumentException {
        LOG.trace("enter ExpectContinueMethod.addRequestHeaders(HttpState, HttpConnection)");
        super.addRequestHeaders(httpState, httpConnection);
        boolean z11 = getRequestHeader("Expect") != null;
        if (getParams().isParameterTrue("http.protocol.expect-continue") && getEffectiveVersion().greaterEquals(HttpVersion.HTTP_1_1) && hasRequestContent()) {
            if (z11) {
                return;
            }
            setRequestHeader("Expect", HTTP.EXPECT_CONTINUE);
        } else if (z11) {
            removeRequestHeader("Expect");
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public boolean getUseExpectHeader() {
        return getParams().getBooleanParameter("http.protocol.expect-continue", false);
    }

    public void setUseExpectHeader(boolean z11) {
        getParams().setBooleanParameter("http.protocol.expect-continue", z11);
    }
}
