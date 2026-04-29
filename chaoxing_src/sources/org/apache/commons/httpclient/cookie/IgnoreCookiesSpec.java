package org.apache.commons.httpclient.cookie;

import java.util.Collection;
import org.apache.commons.httpclient.Cookie;
import org.apache.commons.httpclient.Header;
import org.apache.commons.httpclient.NameValuePair;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class IgnoreCookiesSpec implements CookieSpec {
    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public boolean domainMatch(String str, String str2) {
        return false;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public String formatCookie(Cookie cookie) {
        return null;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public Header formatCookieHeader(Cookie cookie) throws IllegalArgumentException {
        return null;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public String formatCookies(Cookie[] cookieArr) throws IllegalArgumentException {
        return null;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public Collection getValidDateFormats() {
        return null;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public boolean match(String str, int i11, String str2, boolean z11, Cookie cookie) {
        return false;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public Cookie[] parse(String str, int i11, String str2, boolean z11, String str3) throws MalformedCookieException {
        return new Cookie[0];
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public boolean pathMatch(String str, String str2) {
        return false;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public Header formatCookieHeader(Cookie[] cookieArr) throws IllegalArgumentException {
        return null;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public Cookie[] match(String str, int i11, String str2, boolean z11, Cookie[] cookieArr) {
        return new Cookie[0];
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public Cookie[] parse(String str, int i11, String str2, boolean z11, Header header) throws MalformedCookieException, IllegalArgumentException {
        return new Cookie[0];
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public void setValidDateFormats(Collection collection) {
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public void parseAttribute(NameValuePair nameValuePair, Cookie cookie) throws MalformedCookieException, IllegalArgumentException {
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public void validate(String str, int i11, String str2, boolean z11, Cookie cookie) throws MalformedCookieException, IllegalArgumentException {
    }
}
