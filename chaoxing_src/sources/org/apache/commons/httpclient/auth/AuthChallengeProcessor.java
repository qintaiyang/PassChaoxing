package org.apache.commons.httpclient.auth;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.httpclient.params.HttpParams;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AuthChallengeProcessor {
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$auth$AuthChallengeProcessor;
    private HttpParams params;

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$auth$AuthChallengeProcessor;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.auth.AuthChallengeProcessor");
            class$org$apache$commons$httpclient$auth$AuthChallengeProcessor = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    public AuthScheme processChallenge(AuthState authState, Map map) throws MalformedChallengeException, AuthenticationException {
        if (authState == null) {
            throw new IllegalArgumentException("Authentication state may not be null");
        }
        if (map == null) {
            throw new IllegalArgumentException("Challenge map may not be null");
        }
        if (authState.isPreemptive() || authState.getAuthScheme() == null) {
            authState.setAuthScheme(selectAuthScheme(map));
        }
        AuthScheme authScheme = authState.getAuthScheme();
        String schemeName = authScheme.getSchemeName();
        Log log = LOG;
        if (log.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Using authentication scheme: ");
            stringBuffer.append(schemeName);
            log.debug(stringBuffer.toString());
        }
        String str = (String) map.get(schemeName.toLowerCase());
        if (str != null) {
            authScheme.processChallenge(str);
            log.debug("Authorization challenge processed");
            return authScheme;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(schemeName);
        stringBuffer2.append(" authorization challenge expected, but not found");
        throw new AuthenticationException(stringBuffer2.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        if (r0 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a6, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a7, code lost:
    
        r1 = new java.lang.StringBuffer();
        r1.append("Unable to respond to any of these challenges: ");
        r1.append(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00be, code lost:
    
        throw new org.apache.commons.httpclient.auth.AuthChallengeException(r1.toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AuthScheme selectAuthScheme(Map map) throws AuthChallengeException {
        AuthScheme authScheme;
        if (map == null) {
            throw new IllegalArgumentException("Challenge map may not be null");
        }
        Collection defaultAuthPrefs = (Collection) this.params.getParameter(AuthPolicy.AUTH_SCHEME_PRIORITY);
        if (defaultAuthPrefs == null || defaultAuthPrefs.isEmpty()) {
            defaultAuthPrefs = AuthPolicy.getDefaultAuthPrefs();
        }
        Log log = LOG;
        if (log.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Supported authentication schemes in the order of preference: ");
            stringBuffer.append(defaultAuthPrefs);
            log.debug(stringBuffer.toString());
        }
        Iterator it = defaultAuthPrefs.iterator();
        while (true) {
            if (!it.hasNext()) {
                authScheme = null;
                break;
            }
            String str = (String) it.next();
            if (((String) map.get(str.toLowerCase())) != null) {
                Log log2 = LOG;
                if (log2.isInfoEnabled()) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(str);
                    stringBuffer2.append(" authentication scheme selected");
                    log2.info(stringBuffer2.toString());
                }
                try {
                    authScheme = AuthPolicy.getAuthScheme(str);
                } catch (IllegalStateException e11) {
                    throw new AuthChallengeException(e11.getMessage());
                }
            } else {
                Log log3 = LOG;
                if (log3.isDebugEnabled()) {
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("Challenge for ");
                    stringBuffer3.append(str);
                    stringBuffer3.append(" authentication scheme not available");
                    log3.debug(stringBuffer3.toString());
                }
            }
        }
    }

    public AuthChallengeProcessor(HttpParams httpParams) {
        this.params = null;
        if (httpParams != null) {
            this.params = httpParams;
            return;
        }
        throw new IllegalArgumentException("Parameter collection may not be null");
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }
}
