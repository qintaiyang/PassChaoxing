package org.apache.commons.httpclient.cookie;

import com.alibaba.android.arouter.utils.C3734b;
import org.apache.commons.httpclient.Cookie;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.util.ParameterFormatter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class RFC2109Spec extends CookieSpecBase {
    public static final String SET_COOKIE_KEY = "set-cookie";
    private final ParameterFormatter formatter;

    private void formatParam(StringBuffer stringBuffer, NameValuePair nameValuePair, int i11) {
        if (i11 >= 1) {
            this.formatter.format(stringBuffer, nameValuePair);
            return;
        }
        stringBuffer.append(nameValuePair.getName());
        stringBuffer.append("=");
        if (nameValuePair.getValue() != null) {
            stringBuffer.append(nameValuePair.getValue());
        }
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public String formatCookie(Cookie cookie) {
        CookieSpecBase.LOG.trace("enter RFC2109Spec.formatCookie(Cookie)");
        if (cookie == null) {
            throw new IllegalArgumentException("Cookie may not be null");
        }
        int version = cookie.getVersion();
        StringBuffer stringBuffer = new StringBuffer();
        formatParam(stringBuffer, new NameValuePair("$Version", Integer.toString(version)), version);
        stringBuffer.append("; ");
        formatCookieAsVer(stringBuffer, cookie, version);
        return stringBuffer.toString();
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public String formatCookies(Cookie[] cookieArr) {
        CookieSpecBase.LOG.trace("enter RFC2109Spec.formatCookieHeader(Cookie[])");
        int version = Integer.MAX_VALUE;
        for (Cookie cookie : cookieArr) {
            if (cookie.getVersion() < version) {
                version = cookie.getVersion();
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        formatParam(stringBuffer, new NameValuePair("$Version", Integer.toString(version)), version);
        for (Cookie cookie2 : cookieArr) {
            stringBuffer.append("; ");
            formatCookieAsVer(stringBuffer, cookie2, version);
        }
        return stringBuffer.toString();
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public void parseAttribute(NameValuePair nameValuePair, Cookie cookie) throws MalformedCookieException, NumberFormatException {
        if (nameValuePair == null) {
            throw new IllegalArgumentException("Attribute may not be null.");
        }
        if (cookie == null) {
            throw new IllegalArgumentException("Cookie may not be null.");
        }
        String lowerCase = nameValuePair.getName().toLowerCase();
        String value = nameValuePair.getValue();
        if (lowerCase.equals("path")) {
            if (value == null) {
                throw new MalformedCookieException("Missing value for path attribute");
            }
            if (value.trim().equals("")) {
                throw new MalformedCookieException("Blank value for path attribute");
            }
            cookie.setPath(value);
            cookie.setPathAttributeSpecified(true);
            return;
        }
        if (!lowerCase.equals("version")) {
            super.parseAttribute(nameValuePair, cookie);
            return;
        }
        if (value == null) {
            throw new MalformedCookieException("Missing value for version attribute");
        }
        try {
            cookie.setVersion(Integer.parseInt(value));
        } catch (NumberFormatException e11) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid version: ");
            stringBuffer.append(e11.getMessage());
            throw new MalformedCookieException(stringBuffer.toString());
        }
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public void validate(String str, int i11, String str2, boolean z11, Cookie cookie) throws MalformedCookieException {
        CookieSpecBase.LOG.trace("enter RFC2109Spec.validate(String, int, String, boolean, Cookie)");
        super.validate(str, i11, str2, z11, cookie);
        if (cookie.getName().indexOf(32) != -1) {
            throw new MalformedCookieException("Cookie name may not contain blanks");
        }
        if (cookie.getName().startsWith("$")) {
            throw new MalformedCookieException("Cookie name may not start with $");
        }
        if (!cookie.isDomainAttributeSpecified() || cookie.getDomain().equals(str)) {
            return;
        }
        if (!cookie.getDomain().startsWith(C3734b.f7400h)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Domain attribute \"");
            stringBuffer.append(cookie.getDomain());
            stringBuffer.append("\" violates RFC 2109: domain must start with a dot");
            throw new MalformedCookieException(stringBuffer.toString());
        }
        int iIndexOf = cookie.getDomain().indexOf(46, 1);
        if (iIndexOf < 0 || iIndexOf == cookie.getDomain().length() - 1) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Domain attribute \"");
            stringBuffer2.append(cookie.getDomain());
            stringBuffer2.append("\" violates RFC 2109: domain must contain an embedded dot");
            throw new MalformedCookieException(stringBuffer2.toString());
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.endsWith(cookie.getDomain())) {
            if (lowerCase.substring(0, lowerCase.length() - cookie.getDomain().length()).indexOf(46) == -1) {
                return;
            }
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("Domain attribute \"");
            stringBuffer3.append(cookie.getDomain());
            stringBuffer3.append("\" violates RFC 2109: host minus domain may not contain any dots");
            throw new MalformedCookieException(stringBuffer3.toString());
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append("Illegal domain attribute \"");
        stringBuffer4.append(cookie.getDomain());
        stringBuffer4.append("\". Domain of origin: \"");
        stringBuffer4.append(lowerCase);
        stringBuffer4.append("\"");
        throw new MalformedCookieException(stringBuffer4.toString());
    }

    public RFC2109Spec() {
        ParameterFormatter parameterFormatter = new ParameterFormatter();
        this.formatter = parameterFormatter;
        parameterFormatter.setAlwaysUseQuotes(true);
    }

    private void formatCookieAsVer(StringBuffer stringBuffer, Cookie cookie, int i11) {
        String value = cookie.getValue();
        if (value == null) {
            value = "";
        }
        formatParam(stringBuffer, new NameValuePair(cookie.getName(), value), i11);
        if (cookie.getPath() != null && cookie.isPathAttributeSpecified()) {
            stringBuffer.append("; ");
            formatParam(stringBuffer, new NameValuePair("$Path", cookie.getPath()), i11);
        }
        if (cookie.getDomain() != null && cookie.isDomainAttributeSpecified()) {
            stringBuffer.append("; ");
            formatParam(stringBuffer, new NameValuePair("$Domain", cookie.getDomain()), i11);
        }
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public boolean domainMatch(String str, String str2) {
        if (!str.equals(str2)) {
            if (!str2.startsWith(C3734b.f7400h) || !str.endsWith(str2)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
