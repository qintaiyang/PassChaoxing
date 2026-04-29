package org.apache.commons.httpclient.cookie;

import anet.channel.util.HttpConstant;
import com.alibaba.android.arouter.utils.C3734b;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import org.apache.commons.httpclient.Cookie;
import org.apache.commons.httpclient.Header;
import org.apache.commons.httpclient.HeaderElement;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.util.DateParseException;
import org.apache.commons.httpclient.util.DateUtil;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class CookieSpecBase implements CookieSpec {
    protected static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$cookie$CookieSpec;
    private Collection datepatterns = null;

    private static void addInPathOrder(List list, Cookie cookie) {
        int i11 = 0;
        while (i11 < list.size() && cookie.compare(cookie, (Cookie) list.get(i11)) <= 0) {
            i11++;
        }
        list.add(i11, cookie);
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public Header formatCookieHeader(Cookie[] cookieArr) {
        LOG.trace("enter CookieSpecBase.formatCookieHeader(Cookie[])");
        return new Header(HttpConstant.COOKIE, formatCookies(cookieArr));
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public boolean match(String str, int i11, String str2, boolean z11, Cookie cookie) {
        Log log = LOG;
        log.trace("enter CookieSpecBase.match(String, int, String, boolean, Cookie");
        if (str == null) {
            throw new IllegalArgumentException("Host of origin may not be null");
        }
        if (str.trim().equals("")) {
            throw new IllegalArgumentException("Host of origin may not be blank");
        }
        if (i11 < 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid port: ");
            stringBuffer.append(i11);
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        if (str2 == null) {
            throw new IllegalArgumentException("Path of origin may not be null.");
        }
        if (cookie == null) {
            throw new IllegalArgumentException("Cookie may not be null");
        }
        if (str2.trim().equals("")) {
            str2 = "/";
        }
        String lowerCase = str.toLowerCase();
        if (cookie.getDomain() == null) {
            log.warn("Invalid cookie state: domain not specified");
            return false;
        }
        if (cookie.getPath() != null) {
            return (cookie.getExpiryDate() == null || cookie.getExpiryDate().after(new Date())) && domainMatch(lowerCase, cookie.getDomain()) && pathMatch(str2, cookie.getPath()) && (!cookie.getSecure() || z11);
        }
        log.warn("Invalid cookie state: path not specified");
        return false;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public Cookie[] parse(String str, int i11, String str2, boolean z11, String str3) throws MalformedCookieException, NumberFormatException {
        HeaderElement[] elements;
        LOG.trace("enter CookieSpecBase.parse(String, port, path, boolean, Header)");
        if (str == null) {
            throw new IllegalArgumentException("Host of origin may not be null");
        }
        if (str.trim().equals("")) {
            throw new IllegalArgumentException("Host of origin may not be blank");
        }
        if (i11 < 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid port: ");
            stringBuffer.append(i11);
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        if (str2 == null) {
            throw new IllegalArgumentException("Path of origin may not be null.");
        }
        if (str3 == null) {
            throw new IllegalArgumentException("Header may not be null.");
        }
        if (str2.trim().equals("")) {
            str2 = "/";
        }
        String lowerCase = str.toLowerCase();
        int iLastIndexOf = str2.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            if (iLastIndexOf == 0) {
                iLastIndexOf = 1;
            }
            str2 = str2.substring(0, iLastIndexOf);
        }
        String str4 = str2;
        int iIndexOf = str3.toLowerCase().indexOf("expires=");
        if (iIndexOf != -1) {
            int i12 = iIndexOf + 8;
            int iIndexOf2 = str3.indexOf(";", i12);
            if (iIndexOf2 == -1) {
                iIndexOf2 = str3.length();
            }
            try {
                DateUtil.parseDate(str3.substring(i12, iIndexOf2), this.datepatterns);
                elements = new HeaderElement[]{new HeaderElement(str3.toCharArray())};
            } catch (DateParseException unused) {
            }
        } else {
            elements = HeaderElement.parseElements(str3.toCharArray());
        }
        Cookie[] cookieArr = new Cookie[elements.length];
        for (int i13 = 0; i13 < elements.length; i13++) {
            HeaderElement headerElement = elements[i13];
            try {
                Cookie cookie = new Cookie(lowerCase, headerElement.getName(), headerElement.getValue(), str4, (Date) null, false);
                NameValuePair[] parameters = headerElement.getParameters();
                if (parameters != null) {
                    for (NameValuePair nameValuePair : parameters) {
                        parseAttribute(nameValuePair, cookie);
                    }
                }
                cookieArr[i13] = cookie;
            } catch (IllegalArgumentException e11) {
                throw new MalformedCookieException(e11.getMessage());
            }
        }
        return cookieArr;
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$cookie$CookieSpec;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.cookie.CookieSpec");
            class$org$apache$commons$httpclient$cookie$CookieSpec = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public String formatCookie(Cookie cookie) {
        LOG.trace("enter CookieSpecBase.formatCookie(Cookie)");
        if (cookie == null) {
            throw new IllegalArgumentException("Cookie may not be null");
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cookie.getName());
        stringBuffer.append("=");
        String value = cookie.getValue();
        if (value != null) {
            stringBuffer.append(value);
        }
        return stringBuffer.toString();
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public String formatCookies(Cookie[] cookieArr) throws IllegalArgumentException {
        LOG.trace("enter CookieSpecBase.formatCookies(Cookie[])");
        if (cookieArr == null) {
            throw new IllegalArgumentException("Cookie array may not be null");
        }
        if (cookieArr.length == 0) {
            throw new IllegalArgumentException("Cookie array may not be empty");
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < cookieArr.length; i11++) {
            if (i11 > 0) {
                stringBuffer.append("; ");
            }
            stringBuffer.append(formatCookie(cookieArr[i11]));
        }
        return stringBuffer.toString();
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public Collection getValidDateFormats() {
        return this.datepatterns;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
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
            if (value == null || value.trim().equals("")) {
                value = "/";
            }
            cookie.setPath(value);
            cookie.setPathAttributeSpecified(true);
            return;
        }
        if (lowerCase.equals("domain")) {
            if (value == null) {
                throw new MalformedCookieException("Missing value for domain attribute");
            }
            if (value.trim().equals("")) {
                throw new MalformedCookieException("Blank value for domain attribute");
            }
            cookie.setDomain(value);
            cookie.setDomainAttributeSpecified(true);
            return;
        }
        if (lowerCase.equals(Cookie2.MAXAGE)) {
            if (value == null) {
                throw new MalformedCookieException("Missing value for max-age attribute");
            }
            try {
                cookie.setExpiryDate(new Date(System.currentTimeMillis() + (Integer.parseInt(value) * 1000)));
                return;
            } catch (NumberFormatException e11) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Invalid max-age attribute: ");
                stringBuffer.append(e11.getMessage());
                throw new MalformedCookieException(stringBuffer.toString());
            }
        }
        if (lowerCase.equals(Cookie2.SECURE)) {
            cookie.setSecure(true);
            return;
        }
        if (lowerCase.equals(Cookie2.COMMENT)) {
            cookie.setComment(value);
            return;
        }
        if (!lowerCase.equals("expires")) {
            Log log = LOG;
            if (log.isDebugEnabled()) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("Unrecognized cookie attribute: ");
                stringBuffer2.append(nameValuePair.toString());
                log.debug(stringBuffer2.toString());
                return;
            }
            return;
        }
        if (value == null) {
            throw new MalformedCookieException("Missing value for expires attribute");
        }
        try {
            cookie.setExpiryDate(DateUtil.parseDate(value, this.datepatterns));
        } catch (DateParseException e12) {
            LOG.debug("Error parsing cookie date", e12);
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("Unable to parse expiration date parameter: ");
            stringBuffer3.append(value);
            throw new MalformedCookieException(stringBuffer3.toString());
        }
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public void setValidDateFormats(Collection collection) {
        this.datepatterns = collection;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public void validate(String str, int i11, String str2, boolean z11, Cookie cookie) throws MalformedCookieException {
        LOG.trace("enter CookieSpecBase.validate(String, port, path, boolean, Cookie)");
        if (str == null) {
            throw new IllegalArgumentException("Host of origin may not be null");
        }
        if (str.trim().equals("")) {
            throw new IllegalArgumentException("Host of origin may not be blank");
        }
        if (i11 < 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid port: ");
            stringBuffer.append(i11);
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        if (str2 == null) {
            throw new IllegalArgumentException("Path of origin may not be null.");
        }
        if (str2.trim().equals("")) {
            str2 = "/";
        }
        String lowerCase = str.toLowerCase();
        if (cookie.getVersion() < 0) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Illegal version number ");
            stringBuffer2.append(cookie.getValue());
            throw new MalformedCookieException(stringBuffer2.toString());
        }
        if (lowerCase.indexOf(C3734b.f7400h) >= 0) {
            if (!lowerCase.endsWith(cookie.getDomain())) {
                String domain = cookie.getDomain();
                if (domain.startsWith(C3734b.f7400h)) {
                    domain = domain.substring(1, domain.length());
                }
                if (!lowerCase.equals(domain)) {
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("Illegal domain attribute \"");
                    stringBuffer3.append(cookie.getDomain());
                    stringBuffer3.append("\". Domain of origin: \"");
                    stringBuffer3.append(lowerCase);
                    stringBuffer3.append("\"");
                    throw new MalformedCookieException(stringBuffer3.toString());
                }
            }
        } else if (!lowerCase.equals(cookie.getDomain())) {
            StringBuffer stringBuffer4 = new StringBuffer();
            stringBuffer4.append("Illegal domain attribute \"");
            stringBuffer4.append(cookie.getDomain());
            stringBuffer4.append("\". Domain of origin: \"");
            stringBuffer4.append(lowerCase);
            stringBuffer4.append("\"");
            throw new MalformedCookieException(stringBuffer4.toString());
        }
        if (str2.startsWith(cookie.getPath())) {
            return;
        }
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append("Illegal path attribute \"");
        stringBuffer5.append(cookie.getPath());
        stringBuffer5.append("\". Path of origin: \"");
        stringBuffer5.append(str2);
        stringBuffer5.append("\"");
        throw new MalformedCookieException(stringBuffer5.toString());
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public boolean domainMatch(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (!str2.startsWith(C3734b.f7400h)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(C3734b.f7400h);
            stringBuffer.append(str2);
            str2 = stringBuffer.toString();
        }
        if (str.endsWith(str2) || str.equals(str2.substring(1))) {
            return true;
        }
        return false;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public Header formatCookieHeader(Cookie cookie) {
        LOG.trace("enter CookieSpecBase.formatCookieHeader(Cookie)");
        return new Header(HttpConstant.COOKIE, formatCookie(cookie));
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public boolean pathMatch(String str, String str2) {
        boolean zStartsWith = str.startsWith(str2);
        if (zStartsWith && str.length() != str2.length() && !str2.endsWith("/")) {
            if (str.charAt(str2.length()) == CookieSpec.PATH_DELIM_CHAR) {
                return true;
            }
            return false;
        }
        return zStartsWith;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public Cookie[] match(String str, int i11, String str2, boolean z11, Cookie[] cookieArr) {
        LOG.trace("enter CookieSpecBase.match(String, int, String, boolean, Cookie[])");
        if (cookieArr == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        int i12 = 0;
        while (i12 < cookieArr.length) {
            String str3 = str;
            int i13 = i11;
            String str4 = str2;
            boolean z12 = z11;
            if (match(str3, i13, str4, z12, cookieArr[i12])) {
                addInPathOrder(linkedList, cookieArr[i12]);
            }
            i12++;
            str = str3;
            i11 = i13;
            str2 = str4;
            z11 = z12;
        }
        return (Cookie[]) linkedList.toArray(new Cookie[linkedList.size()]);
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpec
    public Cookie[] parse(String str, int i11, String str2, boolean z11, Header header) throws MalformedCookieException {
        LOG.trace("enter CookieSpecBase.parse(String, port, path, boolean, String)");
        if (header != null) {
            return parse(str, i11, str2, z11, header.getValue());
        }
        throw new IllegalArgumentException("Header may not be null.");
    }
}
