package org.apache.commons.httpclient.cookie;

import java.util.Collection;
import org.apache.commons.httpclient.Cookie;
import org.apache.commons.httpclient.Header;
import org.apache.commons.httpclient.NameValuePair;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface CookieSpec {
    public static final String PATH_DELIM = "/";
    public static final char PATH_DELIM_CHAR = "/".charAt(0);

    boolean domainMatch(String str, String str2);

    String formatCookie(Cookie cookie);

    Header formatCookieHeader(Cookie cookie) throws IllegalArgumentException;

    Header formatCookieHeader(Cookie[] cookieArr) throws IllegalArgumentException;

    String formatCookies(Cookie[] cookieArr) throws IllegalArgumentException;

    Collection getValidDateFormats();

    boolean match(String str, int i11, String str2, boolean z11, Cookie cookie);

    Cookie[] match(String str, int i11, String str2, boolean z11, Cookie[] cookieArr);

    Cookie[] parse(String str, int i11, String str2, boolean z11, String str3) throws MalformedCookieException, IllegalArgumentException;

    Cookie[] parse(String str, int i11, String str2, boolean z11, Header header) throws MalformedCookieException, IllegalArgumentException;

    void parseAttribute(NameValuePair nameValuePair, Cookie cookie) throws MalformedCookieException, IllegalArgumentException;

    boolean pathMatch(String str, String str2);

    void setValidDateFormats(Collection collection);

    void validate(String str, int i11, String str2, boolean z11, Cookie cookie) throws MalformedCookieException, IllegalArgumentException;
}
