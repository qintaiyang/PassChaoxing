package org.apache.commons.httpclient.cookie;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class CookiePolicy {
    public static final String BROWSER_COMPATIBILITY = "compatibility";
    public static final int COMPATIBILITY = 0;
    public static final String DEFAULT = "default";
    public static final String IGNORE_COOKIES = "ignoreCookies";
    protected static final Log LOG;
    public static final String NETSCAPE = "netscape";
    public static final int NETSCAPE_DRAFT = 1;
    public static final int RFC2109 = 2;
    public static final int RFC2965 = 3;
    public static final String RFC_2109 = "rfc2109";
    public static final String RFC_2965 = "rfc2965";
    private static Map SPECS = Collections.synchronizedMap(new HashMap());
    static /* synthetic */ Class class$org$apache$commons$httpclient$cookie$CookiePolicy;
    static /* synthetic */ Class class$org$apache$commons$httpclient$cookie$CookieSpecBase;
    static /* synthetic */ Class class$org$apache$commons$httpclient$cookie$IgnoreCookiesSpec;
    static /* synthetic */ Class class$org$apache$commons$httpclient$cookie$NetscapeDraftSpec;
    static /* synthetic */ Class class$org$apache$commons$httpclient$cookie$RFC2109Spec;
    static /* synthetic */ Class class$org$apache$commons$httpclient$cookie$RFC2965Spec;
    private static int defaultPolicy;

    public static CookieSpec getCompatibilitySpec() {
        return getSpecByPolicy(0);
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$cookie$RFC2109Spec;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.cookie.RFC2109Spec");
            class$org$apache$commons$httpclient$cookie$RFC2109Spec = clsClass$;
        }
        registerCookieSpec("default", clsClass$);
        Class clsClass$2 = class$org$apache$commons$httpclient$cookie$RFC2109Spec;
        if (clsClass$2 == null) {
            clsClass$2 = class$("org.apache.commons.httpclient.cookie.RFC2109Spec");
            class$org$apache$commons$httpclient$cookie$RFC2109Spec = clsClass$2;
        }
        registerCookieSpec(RFC_2109, clsClass$2);
        Class clsClass$3 = class$org$apache$commons$httpclient$cookie$RFC2965Spec;
        if (clsClass$3 == null) {
            clsClass$3 = class$("org.apache.commons.httpclient.cookie.RFC2965Spec");
            class$org$apache$commons$httpclient$cookie$RFC2965Spec = clsClass$3;
        }
        registerCookieSpec(RFC_2965, clsClass$3);
        Class clsClass$4 = class$org$apache$commons$httpclient$cookie$CookieSpecBase;
        if (clsClass$4 == null) {
            clsClass$4 = class$("org.apache.commons.httpclient.cookie.CookieSpecBase");
            class$org$apache$commons$httpclient$cookie$CookieSpecBase = clsClass$4;
        }
        registerCookieSpec(BROWSER_COMPATIBILITY, clsClass$4);
        Class clsClass$5 = class$org$apache$commons$httpclient$cookie$NetscapeDraftSpec;
        if (clsClass$5 == null) {
            clsClass$5 = class$("org.apache.commons.httpclient.cookie.NetscapeDraftSpec");
            class$org$apache$commons$httpclient$cookie$NetscapeDraftSpec = clsClass$5;
        }
        registerCookieSpec(NETSCAPE, clsClass$5);
        Class clsClass$6 = class$org$apache$commons$httpclient$cookie$IgnoreCookiesSpec;
        if (clsClass$6 == null) {
            clsClass$6 = class$("org.apache.commons.httpclient.cookie.IgnoreCookiesSpec");
            class$org$apache$commons$httpclient$cookie$IgnoreCookiesSpec = clsClass$6;
        }
        registerCookieSpec(IGNORE_COOKIES, clsClass$6);
        defaultPolicy = 2;
        Class clsClass$7 = class$org$apache$commons$httpclient$cookie$CookiePolicy;
        if (clsClass$7 == null) {
            clsClass$7 = class$("org.apache.commons.httpclient.cookie.CookiePolicy");
            class$org$apache$commons$httpclient$cookie$CookiePolicy = clsClass$7;
        }
        LOG = LogFactory.getLog(clsClass$7);
    }

    public static CookieSpec getCookieSpec(String str) throws IllegalStateException {
        if (str == null) {
            throw new IllegalArgumentException("Id may not be null");
        }
        Class cls = (Class) SPECS.get(str.toLowerCase());
        if (cls == null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Unsupported cookie spec ");
            stringBuffer.append(str);
            throw new IllegalStateException(stringBuffer.toString());
        }
        try {
            return (CookieSpec) cls.newInstance();
        } catch (Exception e11) {
            Log log = LOG;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Error initializing cookie spec: ");
            stringBuffer2.append(str);
            log.error(stringBuffer2.toString(), e11);
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(str);
            stringBuffer3.append(" cookie spec implemented by ");
            stringBuffer3.append(cls.getName());
            stringBuffer3.append(" could not be initialized");
            throw new IllegalStateException(stringBuffer3.toString());
        }
    }

    public static int getDefaultPolicy() {
        return defaultPolicy;
    }

    public static CookieSpec getDefaultSpec() {
        try {
            return getCookieSpec("default");
        } catch (IllegalStateException unused) {
            LOG.warn("Default cookie policy is not registered");
            return new RFC2109Spec();
        }
    }

    public static String[] getRegisteredCookieSpecs() {
        return (String[]) SPECS.keySet().toArray(new String[SPECS.size()]);
    }

    public static CookieSpec getSpecByPolicy(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? getDefaultSpec() : new RFC2965Spec() : new RFC2109Spec() : new NetscapeDraftSpec() : new CookieSpecBase();
    }

    public static CookieSpec getSpecByVersion(int i11) {
        return i11 != 0 ? i11 != 1 ? getDefaultSpec() : new RFC2109Spec() : new NetscapeDraftSpec();
    }

    public static void registerCookieSpec(String str, Class cls) {
        if (str == null) {
            throw new IllegalArgumentException("Id may not be null");
        }
        if (cls == null) {
            throw new IllegalArgumentException("Cookie spec class may not be null");
        }
        SPECS.put(str.toLowerCase(), cls);
    }

    public static void setDefaultPolicy(int i11) {
        defaultPolicy = i11;
    }

    public static void unregisterCookieSpec(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Id may not be null");
        }
        SPECS.remove(str.toLowerCase());
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }
}
