package org.apache.commons.httpclient.auth;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AuthPolicy {
    public static final String AUTH_SCHEME_PRIORITY = "http.auth.scheme-priority";
    public static final String BASIC = "Basic";
    public static final String DIGEST = "Digest";
    protected static final Log LOG;
    public static final String NTLM = "NTLM";
    private static final HashMap SCHEMES = new HashMap();
    private static final ArrayList SCHEME_LIST = new ArrayList();
    static /* synthetic */ Class class$org$apache$commons$httpclient$auth$AuthPolicy;
    static /* synthetic */ Class class$org$apache$commons$httpclient$auth$BasicScheme;
    static /* synthetic */ Class class$org$apache$commons$httpclient$auth$DigestScheme;
    static /* synthetic */ Class class$org$apache$commons$httpclient$auth$NTLMScheme;

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$auth$NTLMScheme;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.auth.NTLMScheme");
            class$org$apache$commons$httpclient$auth$NTLMScheme = clsClass$;
        }
        registerAuthScheme(NTLM, clsClass$);
        Class clsClass$2 = class$org$apache$commons$httpclient$auth$DigestScheme;
        if (clsClass$2 == null) {
            clsClass$2 = class$("org.apache.commons.httpclient.auth.DigestScheme");
            class$org$apache$commons$httpclient$auth$DigestScheme = clsClass$2;
        }
        registerAuthScheme(DIGEST, clsClass$2);
        Class clsClass$3 = class$org$apache$commons$httpclient$auth$BasicScheme;
        if (clsClass$3 == null) {
            clsClass$3 = class$("org.apache.commons.httpclient.auth.BasicScheme");
            class$org$apache$commons$httpclient$auth$BasicScheme = clsClass$3;
        }
        registerAuthScheme(BASIC, clsClass$3);
        Class clsClass$4 = class$org$apache$commons$httpclient$auth$AuthPolicy;
        if (clsClass$4 == null) {
            clsClass$4 = class$("org.apache.commons.httpclient.auth.AuthPolicy");
            class$org$apache$commons$httpclient$auth$AuthPolicy = clsClass$4;
        }
        LOG = LogFactory.getLog(clsClass$4);
    }

    public static synchronized AuthScheme getAuthScheme(String str) throws IllegalStateException {
        Class cls;
        if (str == null) {
            throw new IllegalArgumentException("Id may not be null");
        }
        cls = (Class) SCHEMES.get(str.toLowerCase());
        if (cls == null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Unsupported authentication scheme ");
            stringBuffer.append(str);
            throw new IllegalStateException(stringBuffer.toString());
        }
        try {
        } catch (Exception e11) {
            Log log = LOG;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Error initializing authentication scheme: ");
            stringBuffer2.append(str);
            log.error(stringBuffer2.toString(), e11);
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(str);
            stringBuffer3.append(" authentication scheme implemented by ");
            stringBuffer3.append(cls.getName());
            stringBuffer3.append(" could not be initialized");
            throw new IllegalStateException(stringBuffer3.toString());
        }
        return (AuthScheme) cls.newInstance();
    }

    public static synchronized List getDefaultAuthPrefs() {
        return (List) SCHEME_LIST.clone();
    }

    public static synchronized void registerAuthScheme(String str, Class cls) {
        if (str == null) {
            throw new IllegalArgumentException("Id may not be null");
        }
        if (cls == null) {
            throw new IllegalArgumentException("Authentication scheme class may not be null");
        }
        SCHEMES.put(str.toLowerCase(), cls);
        SCHEME_LIST.add(str.toLowerCase());
    }

    public static synchronized void unregisterAuthScheme(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Id may not be null");
        }
        SCHEMES.remove(str.toLowerCase());
        SCHEME_LIST.remove(str.toLowerCase());
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }
}
