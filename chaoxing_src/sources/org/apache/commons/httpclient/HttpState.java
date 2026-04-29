package org.apache.commons.httpclient;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.httpclient.auth.AuthScope;
import org.apache.commons.httpclient.cookie.CookiePolicy;
import org.apache.commons.httpclient.cookie.CookieSpec;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpState {
    private static final Log LOG;
    public static final String PREEMPTIVE_DEFAULT = "false";
    public static final String PREEMPTIVE_PROPERTY = "httpclient.authentication.preemptive";
    static /* synthetic */ Class class$org$apache$commons$httpclient$HttpState;
    protected HashMap credMap = new HashMap();
    protected HashMap proxyCred = new HashMap();
    protected ArrayList cookies = new ArrayList();
    private boolean preemptive = false;
    private int cookiePolicy = -1;

    public synchronized void addCookie(Cookie cookie) {
        try {
            LOG.trace("enter HttpState.addCookie(Cookie)");
            if (cookie != null) {
                Iterator it = this.cookies.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (cookie.equals((Cookie) it.next())) {
                        it.remove();
                        break;
                    }
                }
                if (!cookie.isExpired()) {
                    this.cookies.add(cookie);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void addCookies(Cookie[] cookieArr) {
        LOG.trace("enter HttpState.addCookies(Cookie[])");
        if (cookieArr != null) {
            for (Cookie cookie : cookieArr) {
                addCookie(cookie);
            }
        }
    }

    public synchronized void clearCookies() {
        this.cookies.clear();
    }

    public synchronized Cookie[] getCookies() {
        ArrayList arrayList;
        LOG.trace("enter HttpState.getCookies()");
        arrayList = this.cookies;
        return (Cookie[]) arrayList.toArray(new Cookie[arrayList.size()]);
    }

    public synchronized Credentials getCredentials(String str, String str2) {
        LOG.trace("enter HttpState.getCredentials(String, String");
        return matchCredentials(this.credMap, new AuthScope(str2, -1, str, AuthScope.ANY_SCHEME));
    }

    public synchronized Credentials getProxyCredentials(String str, String str2) {
        LOG.trace("enter HttpState.getCredentials(String, String");
        return matchCredentials(this.proxyCred, new AuthScope(str2, -1, str, AuthScope.ANY_SCHEME));
    }

    public synchronized boolean purgeExpiredCookies() {
        LOG.trace("enter HttpState.purgeExpiredCookies()");
        return purgeExpiredCookies(new Date());
    }

    public synchronized void setCredentials(String str, String str2, Credentials credentials) {
        LOG.trace("enter HttpState.setCredentials(String, String, Credentials)");
        this.credMap.put(new AuthScope(str2, -1, str, AuthScope.ANY_SCHEME), credentials);
    }

    public synchronized void setProxyCredentials(String str, String str2, Credentials credentials) {
        LOG.trace("enter HttpState.setProxyCredentials(String, String, Credentials");
        this.proxyCred.put(new AuthScope(str2, -1, str, AuthScope.ANY_SCHEME), credentials);
    }

    public synchronized String toString() {
        StringBuffer stringBuffer;
        stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        stringBuffer.append(getCredentialsStringRepresentation(this.proxyCred));
        stringBuffer.append(" | ");
        stringBuffer.append(getCredentialsStringRepresentation(this.credMap));
        stringBuffer.append(" | ");
        stringBuffer.append(getCookiesStringRepresentation(this.cookies));
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$HttpState;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.HttpState");
            class$org$apache$commons$httpclient$HttpState = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    private static String getCookiesStringRepresentation(List list) {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            if (stringBuffer.length() > 0) {
                stringBuffer.append("#");
            }
            stringBuffer.append(cookie.toExternalForm());
        }
        return stringBuffer.toString();
    }

    private static String getCredentialsStringRepresentation(Map map) {
        StringBuffer stringBuffer = new StringBuffer();
        for (Object obj : map.keySet()) {
            Credentials credentials = (Credentials) map.get(obj);
            if (stringBuffer.length() > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(obj);
            stringBuffer.append("#");
            stringBuffer.append(credentials.toString());
        }
        return stringBuffer.toString();
    }

    public void clearCredentials() {
        this.credMap.clear();
    }

    public void clearProxyCredentials() {
        this.proxyCred.clear();
    }

    public int getCookiePolicy() {
        return this.cookiePolicy;
    }

    public boolean isAuthenticationPreemptive() {
        return this.preemptive;
    }

    public void setAuthenticationPreemptive(boolean z11) {
        this.preemptive = z11;
    }

    public void setCookiePolicy(int i11) {
        this.cookiePolicy = i11;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    private static Credentials matchCredentials(HashMap map, AuthScope authScope) {
        Credentials credentials = (Credentials) map.get(authScope);
        if (credentials == null) {
            int i11 = -1;
            AuthScope authScope2 = null;
            for (AuthScope authScope3 : map.keySet()) {
                int iMatch = authScope.match(authScope3);
                if (iMatch > i11) {
                    authScope2 = authScope3;
                    i11 = iMatch;
                }
            }
            if (authScope2 != null) {
                return (Credentials) map.get(authScope2);
            }
        }
        return credentials;
    }

    public void clear() {
        clearCookies();
        clearCredentials();
        clearProxyCredentials();
    }

    public synchronized Cookie[] getCookies(String str, int i11, String str2, boolean z11) {
        ArrayList arrayList;
        try {
            LOG.trace("enter HttpState.getCookies(String, int, String, boolean)");
            CookieSpec defaultSpec = CookiePolicy.getDefaultSpec();
            arrayList = new ArrayList(this.cookies.size());
            int size = this.cookies.size();
            int i12 = 0;
            while (i12 < size) {
                Cookie cookie = (Cookie) this.cookies.get(i12);
                String str3 = str;
                int i13 = i11;
                String str4 = str2;
                boolean z12 = z11;
                if (defaultSpec.match(str3, i13, str4, z12, cookie)) {
                    arrayList.add(cookie);
                }
                i12++;
                str = str3;
                i11 = i13;
                str2 = str4;
                z11 = z12;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (Cookie[]) arrayList.toArray(new Cookie[arrayList.size()]);
    }

    public synchronized Credentials getCredentials(AuthScope authScope) {
        if (authScope != null) {
            LOG.trace("enter HttpState.getCredentials(AuthScope)");
        } else {
            throw new IllegalArgumentException("Authentication scope may not be null");
        }
        return matchCredentials(this.credMap, authScope);
    }

    public synchronized Credentials getProxyCredentials(AuthScope authScope) {
        if (authScope != null) {
            LOG.trace("enter HttpState.getProxyCredentials(AuthScope)");
        } else {
            throw new IllegalArgumentException("Authentication scope may not be null");
        }
        return matchCredentials(this.proxyCred, authScope);
    }

    public synchronized boolean purgeExpiredCookies(Date date) {
        boolean z11;
        LOG.trace("enter HttpState.purgeExpiredCookies(Date)");
        Iterator it = this.cookies.iterator();
        z11 = false;
        while (it.hasNext()) {
            if (((Cookie) it.next()).isExpired(date)) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    public synchronized void setCredentials(AuthScope authScope, Credentials credentials) {
        if (authScope != null) {
            LOG.trace("enter HttpState.setCredentials(AuthScope, Credentials)");
            this.credMap.put(authScope, credentials);
        } else {
            throw new IllegalArgumentException("Authentication scope may not be null");
        }
    }

    public synchronized void setProxyCredentials(AuthScope authScope, Credentials credentials) {
        if (authScope != null) {
            LOG.trace("enter HttpState.setProxyCredentials(AuthScope, Credentials)");
            this.proxyCred.put(authScope, credentials);
        } else {
            throw new IllegalArgumentException("Authentication scope may not be null");
        }
    }
}
