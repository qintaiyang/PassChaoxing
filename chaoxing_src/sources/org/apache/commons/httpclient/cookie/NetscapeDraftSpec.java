package org.apache.commons.httpclient.cookie;

import com.alibaba.android.arouter.utils.C3734b;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.StringTokenizer;
import org.apache.commons.httpclient.Cookie;
import org.apache.commons.httpclient.HeaderElement;
import org.apache.commons.httpclient.NameValuePair;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class NetscapeDraftSpec extends CookieSpecBase {
    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public Cookie[] parse(String str, int i11, String str2, boolean z11, String str3) throws MalformedCookieException, NumberFormatException {
        CookieSpecBase.LOG.trace("enter NetscapeDraftSpec.parse(String, port, path, boolean, Header)");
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
        HeaderElement headerElement = new HeaderElement(str3.toCharArray());
        Cookie cookie = new Cookie(lowerCase, headerElement.getName(), headerElement.getValue(), str2, (Date) null, false);
        NameValuePair[] parameters = headerElement.getParameters();
        if (parameters != null) {
            for (NameValuePair nameValuePair : parameters) {
                parseAttribute(nameValuePair, cookie);
            }
        }
        return new Cookie[]{cookie};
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
        if (!lowerCase.equals("expires")) {
            super.parseAttribute(nameValuePair, cookie);
            return;
        }
        if (value == null) {
            throw new MalformedCookieException("Missing value for expires attribute");
        }
        try {
            cookie.setExpiryDate(new SimpleDateFormat("EEE, dd-MMM-yyyy HH:mm:ss z", Locale.US).parse(value));
        } catch (ParseException e11) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid expires attribute: ");
            stringBuffer.append(e11.getMessage());
            throw new MalformedCookieException(stringBuffer.toString());
        }
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public void validate(String str, int i11, String str2, boolean z11, Cookie cookie) throws MalformedCookieException {
        CookieSpecBase.LOG.trace("enterNetscapeDraftCookieProcessor RCF2109CookieProcessor.validate(Cookie)");
        super.validate(str, i11, str2, z11, cookie);
        if (str.indexOf(C3734b.f7400h) >= 0) {
            int iCountTokens = new StringTokenizer(cookie.getDomain(), C3734b.f7400h).countTokens();
            if (!isSpecialDomain(cookie.getDomain())) {
                if (iCountTokens >= 3) {
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Domain attribute \"");
                stringBuffer.append(cookie.getDomain());
                stringBuffer.append("\" violates the Netscape cookie specification");
                throw new MalformedCookieException(stringBuffer.toString());
            }
            if (iCountTokens >= 2) {
                return;
            }
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Domain attribute \"");
            stringBuffer2.append(cookie.getDomain());
            stringBuffer2.append("\" violates the Netscape cookie specification for ");
            stringBuffer2.append("special domains");
            throw new MalformedCookieException(stringBuffer2.toString());
        }
    }

    private static boolean isSpecialDomain(String str) {
        String upperCase = str.toUpperCase();
        if (!upperCase.endsWith(".COM") && !upperCase.endsWith(".EDU") && !upperCase.endsWith(".NET") && !upperCase.endsWith(".GOV") && !upperCase.endsWith(".MIL") && !upperCase.endsWith(".ORG") && !upperCase.endsWith(".INT")) {
            return false;
        }
        return true;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public boolean domainMatch(String str, String str2) {
        return str.endsWith(str2);
    }
}
