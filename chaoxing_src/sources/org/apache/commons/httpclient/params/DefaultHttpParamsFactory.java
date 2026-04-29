package org.apache.commons.httpclient.params;

import java.util.ArrayList;
import java.util.Arrays;
import org.apache.commons.httpclient.DefaultHttpMethodRetryHandler;
import org.apache.commons.httpclient.HttpState;
import org.apache.commons.httpclient.HttpVersion;
import org.apache.commons.httpclient.cookie.CookiePolicy;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DefaultHttpParamsFactory implements HttpParamsFactory {
    static /* synthetic */ Class class$org$apache$commons$httpclient$SimpleHttpConnectionManager;
    private HttpParams httpParams;

    @Override // org.apache.commons.httpclient.params.HttpParamsFactory
    public synchronized HttpParams getDefaultParams() {
        try {
            if (this.httpParams == null) {
                this.httpParams = createParams();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.httpParams;
    }

    public HttpParams createParams() {
        String property;
        String property2;
        String property3 = null;
        HttpClientParams httpClientParams = new HttpClientParams(null);
        httpClientParams.setParameter("http.useragent", "Jakarta Commons-HttpClient/3.1");
        httpClientParams.setVersion(HttpVersion.HTTP_1_1);
        Class clsClass$ = class$org$apache$commons$httpclient$SimpleHttpConnectionManager;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.SimpleHttpConnectionManager");
            class$org$apache$commons$httpclient$SimpleHttpConnectionManager = clsClass$;
        }
        httpClientParams.setConnectionManagerClass(clsClass$);
        httpClientParams.setCookiePolicy("default");
        httpClientParams.setHttpElementCharset("US-ASCII");
        httpClientParams.setContentCharset("ISO-8859-1");
        httpClientParams.setParameter(HttpMethodParams.RETRY_HANDLER, new DefaultHttpMethodRetryHandler());
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList("EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z"));
        httpClientParams.setParameter(HttpMethodParams.DATE_PATTERNS, arrayList);
        try {
            property = System.getProperty("httpclient.useragent");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            httpClientParams.setParameter("http.useragent", property);
        }
        try {
            property2 = System.getProperty(HttpState.PREEMPTIVE_PROPERTY);
        } catch (SecurityException unused2) {
            property2 = null;
        }
        if (property2 != null) {
            String lowerCase = property2.trim().toLowerCase();
            if (lowerCase.equals(C40111a.f146200j)) {
                httpClientParams.setParameter(HttpClientParams.PREEMPTIVE_AUTHENTICATION, Boolean.TRUE);
            } else if (lowerCase.equals("false")) {
                httpClientParams.setParameter(HttpClientParams.PREEMPTIVE_AUTHENTICATION, Boolean.FALSE);
            }
        }
        try {
            property3 = System.getProperty("apache.commons.httpclient.cookiespec");
        } catch (SecurityException unused3) {
        }
        if (property3 != null) {
            if ("COMPATIBILITY".equalsIgnoreCase(property3)) {
                httpClientParams.setCookiePolicy(CookiePolicy.BROWSER_COMPATIBILITY);
            } else if ("NETSCAPE_DRAFT".equalsIgnoreCase(property3)) {
                httpClientParams.setCookiePolicy(CookiePolicy.NETSCAPE);
            } else if ("RFC2109".equalsIgnoreCase(property3)) {
                httpClientParams.setCookiePolicy(CookiePolicy.RFC_2109);
            }
        }
        return httpClientParams;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }
}
