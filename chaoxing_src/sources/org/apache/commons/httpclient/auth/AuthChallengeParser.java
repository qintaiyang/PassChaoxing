package org.apache.commons.httpclient.auth;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.httpclient.Header;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.util.ParameterParser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AuthChallengeParser {
    public static Map extractParams(String str) throws MalformedChallengeException {
        if (str == null) {
            throw new IllegalArgumentException("Challenge may not be null");
        }
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Invalid challenge: ");
            stringBuffer.append(str);
            throw new MalformedChallengeException(stringBuffer.toString());
        }
        HashMap map = new HashMap();
        List list = new ParameterParser().parse(str.substring(iIndexOf + 1, str.length()), ',');
        for (int i11 = 0; i11 < list.size(); i11++) {
            NameValuePair nameValuePair = (NameValuePair) list.get(i11);
            map.put(nameValuePair.getName().toLowerCase(), nameValuePair.getValue());
        }
        return map;
    }

    public static String extractScheme(String str) throws MalformedChallengeException {
        if (str == null) {
            throw new IllegalArgumentException("Challenge may not be null");
        }
        int iIndexOf = str.indexOf(32);
        String strSubstring = iIndexOf == -1 ? str : str.substring(0, iIndexOf);
        if (!strSubstring.equals("")) {
            return strSubstring.toLowerCase();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Invalid challenge: ");
        stringBuffer.append(str);
        throw new MalformedChallengeException(stringBuffer.toString());
    }

    public static Map parseChallenges(Header[] headerArr) throws MalformedChallengeException {
        if (headerArr == null) {
            throw new IllegalArgumentException("Array of challenges may not be null");
        }
        HashMap map = new HashMap(headerArr.length);
        for (Header header : headerArr) {
            String value = header.getValue();
            map.put(extractScheme(value), value);
        }
        return map;
    }
}
