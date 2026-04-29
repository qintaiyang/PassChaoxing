package org.apache.commons.httpclient.cookie;

import com.alibaba.android.arouter.utils.C3734b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import org.apache.commons.httpclient.Cookie;
import org.apache.commons.httpclient.Header;
import org.apache.commons.httpclient.HeaderElement;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.util.ParameterFormatter;
import org.apache.commons.logging.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class RFC2965Spec extends CookieSpecBase implements CookieVersionSupport {
    private static final Comparator PATH_COMPOARATOR = new CookiePathComparator();
    public static final String SET_COOKIE2_KEY = "set-cookie2";
    private final List attribHandlerList;
    private final Map attribHandlerMap;
    private final ParameterFormatter formatter;
    private final CookieSpec rfc2109;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Cookie2DomainAttributeHandler implements CookieAttributeHandler {
        private Cookie2DomainAttributeHandler() {
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public boolean match(Cookie cookie, CookieOrigin cookieOrigin) {
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if (cookieOrigin == null) {
                throw new IllegalArgumentException("Cookie origin may not be null");
            }
            String lowerCase = cookieOrigin.getHost().toLowerCase();
            String domain = cookie.getDomain();
            return RFC2965Spec.this.domainMatch(lowerCase, domain) && lowerCase.substring(0, lowerCase.length() - domain.length()).indexOf(46) == -1;
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void parse(Cookie cookie, String str) throws MalformedCookieException {
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if (str == null) {
                throw new MalformedCookieException("Missing value for domain attribute");
            }
            if (str.trim().equals("")) {
                throw new MalformedCookieException("Blank value for domain attribute");
            }
            String lowerCase = str.toLowerCase();
            if (!lowerCase.startsWith(C3734b.f7400h)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(C3734b.f7400h);
                stringBuffer.append(lowerCase);
                lowerCase = stringBuffer.toString();
            }
            cookie.setDomain(lowerCase);
            cookie.setDomainAttributeSpecified(true);
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void validate(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if (cookieOrigin == null) {
                throw new IllegalArgumentException("Cookie origin may not be null");
            }
            String lowerCase = cookieOrigin.getHost().toLowerCase();
            if (cookie.getDomain() == null) {
                throw new MalformedCookieException("Invalid cookie state: domain not specified");
            }
            String lowerCase2 = cookie.getDomain().toLowerCase();
            if (!cookie.isDomainAttributeSpecified()) {
                if (cookie.getDomain().equals(lowerCase)) {
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Illegal domain attribute: \"");
                stringBuffer.append(cookie.getDomain());
                stringBuffer.append("\".");
                stringBuffer.append("Domain of origin: \"");
                stringBuffer.append(lowerCase);
                stringBuffer.append("\"");
                throw new MalformedCookieException(stringBuffer.toString());
            }
            if (!lowerCase2.startsWith(C3734b.f7400h)) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("Domain attribute \"");
                stringBuffer2.append(cookie.getDomain());
                stringBuffer2.append("\" violates RFC 2109: domain must start with a dot");
                throw new MalformedCookieException(stringBuffer2.toString());
            }
            int iIndexOf = lowerCase2.indexOf(46, 1);
            if ((iIndexOf < 0 || iIndexOf == lowerCase2.length() - 1) && !lowerCase2.equals(".local")) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("Domain attribute \"");
                stringBuffer3.append(cookie.getDomain());
                stringBuffer3.append("\" violates RFC 2965: the value contains no embedded dots ");
                stringBuffer3.append("and the value is not .local");
                throw new MalformedCookieException(stringBuffer3.toString());
            }
            if (!RFC2965Spec.this.domainMatch(lowerCase, lowerCase2)) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("Domain attribute \"");
                stringBuffer4.append(cookie.getDomain());
                stringBuffer4.append("\" violates RFC 2965: effective host name does not ");
                stringBuffer4.append("domain-match domain attribute.");
                throw new MalformedCookieException(stringBuffer4.toString());
            }
            if (lowerCase.substring(0, lowerCase.length() - lowerCase2.length()).indexOf(46) == -1) {
                return;
            }
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("Domain attribute \"");
            stringBuffer5.append(cookie.getDomain());
            stringBuffer5.append("\" violates RFC 2965: ");
            stringBuffer5.append("effective host minus domain may not contain any dots");
            throw new MalformedCookieException(stringBuffer5.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Cookie2MaxageAttributeHandler implements CookieAttributeHandler {
        private Cookie2MaxageAttributeHandler() {
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public boolean match(Cookie cookie, CookieOrigin cookieOrigin) {
            return true;
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void parse(Cookie cookie, String str) throws MalformedCookieException, NumberFormatException {
            int i11;
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if (str == null) {
                throw new MalformedCookieException("Missing value for max-age attribute");
            }
            try {
                i11 = Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                i11 = -1;
            }
            if (i11 < 0) {
                throw new MalformedCookieException("Invalid max-age attribute.");
            }
            cookie.setExpiryDate(new Date(System.currentTimeMillis() + (i11 * 1000)));
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void validate(Cookie cookie, CookieOrigin cookieOrigin) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Cookie2PathAttributeHandler implements CookieAttributeHandler {
        private Cookie2PathAttributeHandler() {
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public boolean match(Cookie cookie, CookieOrigin cookieOrigin) {
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if (cookieOrigin == null) {
                throw new IllegalArgumentException("Cookie origin may not be null");
            }
            String path = cookieOrigin.getPath();
            if (cookie.getPath() == null) {
                CookieSpecBase.LOG.warn("Invalid cookie state: path attribute is null.");
                return false;
            }
            if (path.trim().equals("")) {
                path = "/";
            }
            return RFC2965Spec.this.pathMatch(path, cookie.getPath());
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void parse(Cookie cookie, String str) throws MalformedCookieException {
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if (str == null) {
                throw new MalformedCookieException("Missing value for path attribute");
            }
            if (str.trim().equals("")) {
                throw new MalformedCookieException("Blank value for path attribute");
            }
            cookie.setPath(str);
            cookie.setPathAttributeSpecified(true);
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void validate(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if (cookieOrigin == null) {
                throw new IllegalArgumentException("Cookie origin may not be null");
            }
            String path = cookieOrigin.getPath();
            if (path == null) {
                throw new IllegalArgumentException("Path of origin host may not be null.");
            }
            if (cookie.getPath() == null) {
                throw new MalformedCookieException("Invalid cookie state: path attribute is null.");
            }
            if (path.trim().equals("")) {
                path = "/";
            }
            if (RFC2965Spec.this.pathMatch(path, cookie.getPath())) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Illegal path attribute \"");
            stringBuffer.append(cookie.getPath());
            stringBuffer.append("\". Path of origin: \"");
            stringBuffer.append(path);
            stringBuffer.append("\"");
            throw new MalformedCookieException(stringBuffer.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Cookie2PortAttributeHandler implements CookieAttributeHandler {
        private Cookie2PortAttributeHandler() {
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public boolean match(Cookie cookie, CookieOrigin cookieOrigin) {
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if (cookieOrigin == null) {
                throw new IllegalArgumentException("Cookie origin may not be null");
            }
            if (!(cookie instanceof Cookie2)) {
                return false;
            }
            Cookie2 cookie2 = (Cookie2) cookie;
            int port = cookieOrigin.getPort();
            if (!cookie2.isPortAttributeSpecified()) {
                return true;
            }
            if (cookie2.getPorts() != null) {
                return RFC2965Spec.this.portMatch(port, cookie2.getPorts());
            }
            CookieSpecBase.LOG.warn("Invalid cookie state: port not specified");
            return false;
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void parse(Cookie cookie, String str) throws MalformedCookieException {
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if (cookie instanceof Cookie2) {
                Cookie2 cookie2 = (Cookie2) cookie;
                if (str == null || str.trim().equals("")) {
                    cookie2.setPortAttributeBlank(true);
                } else {
                    cookie2.setPorts(RFC2965Spec.this.parsePortAttribute(str));
                }
                cookie2.setPortAttributeSpecified(true);
            }
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void validate(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if (cookieOrigin == null) {
                throw new IllegalArgumentException("Cookie origin may not be null");
            }
            if (cookie instanceof Cookie2) {
                Cookie2 cookie2 = (Cookie2) cookie;
                int port = cookieOrigin.getPort();
                if (cookie2.isPortAttributeSpecified() && !RFC2965Spec.this.portMatch(port, cookie2.getPorts())) {
                    throw new MalformedCookieException("Port attribute violates RFC 2965: Request port not found in cookie's port list.");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class Cookie2VersionAttributeHandler implements CookieAttributeHandler {
        private Cookie2VersionAttributeHandler() {
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public boolean match(Cookie cookie, CookieOrigin cookieOrigin) {
            return true;
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void parse(Cookie cookie, String str) throws MalformedCookieException, NumberFormatException {
            int i11;
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if (cookie instanceof Cookie2) {
                Cookie2 cookie2 = (Cookie2) cookie;
                if (str == null) {
                    throw new MalformedCookieException("Missing value for version attribute");
                }
                try {
                    i11 = Integer.parseInt(str);
                } catch (NumberFormatException unused) {
                    i11 = -1;
                }
                if (i11 < 0) {
                    throw new MalformedCookieException("Invalid cookie version.");
                }
                cookie2.setVersion(i11);
                cookie2.setVersionAttributeSpecified(true);
            }
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void validate(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if ((cookie instanceof Cookie2) && !((Cookie2) cookie).isVersionAttributeSpecified()) {
                throw new MalformedCookieException("Violates RFC 2965. Version attribute is required.");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CookieCommentUrlAttributeHandler implements CookieAttributeHandler {
        private CookieCommentUrlAttributeHandler() {
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public boolean match(Cookie cookie, CookieOrigin cookieOrigin) {
            return true;
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void parse(Cookie cookie, String str) throws MalformedCookieException {
            if (cookie instanceof Cookie2) {
                ((Cookie2) cookie).setCommentURL(str);
            }
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void validate(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CookieDiscardAttributeHandler implements CookieAttributeHandler {
        private CookieDiscardAttributeHandler() {
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public boolean match(Cookie cookie, CookieOrigin cookieOrigin) {
            return true;
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void parse(Cookie cookie, String str) throws MalformedCookieException {
            if (cookie instanceof Cookie2) {
                ((Cookie2) cookie).setDiscard(true);
            }
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void validate(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CookieSecureAttributeHandler implements CookieAttributeHandler {
        private CookieSecureAttributeHandler() {
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void parse(Cookie cookie, String str) throws MalformedCookieException {
            cookie.setSecure(true);
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public boolean match(Cookie cookie, CookieOrigin cookieOrigin) {
            if (cookie == null) {
                throw new IllegalArgumentException("Cookie may not be null");
            }
            if (cookieOrigin != null) {
                return cookie.getSecure() == cookieOrigin.isSecure();
            }
            throw new IllegalArgumentException("Cookie origin may not be null");
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void validate(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean portMatch(int i11, int[] iArr) {
        for (int i12 : iArr) {
            if (i11 == i12) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieVersionSupport
    public int getVersion() {
        return 1;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public Cookie[] parse(String str, int i11, String str2, boolean z11, Header header) throws MalformedCookieException {
        CookieSpecBase.LOG.trace("enter RFC2965.parse(String, int, String, boolean, Header)");
        if (header == null) {
            throw new IllegalArgumentException("Header may not be null.");
        }
        if (header.getName() == null) {
            throw new IllegalArgumentException("Header name may not be null.");
        }
        if (header.getName().equalsIgnoreCase(SET_COOKIE2_KEY)) {
            return parse(str, i11, str2, z11, header.getValue());
        }
        if (header.getName().equalsIgnoreCase(RFC2109Spec.SET_COOKIE_KEY)) {
            return this.rfc2109.parse(str, i11, str2, z11, header.getValue());
        }
        throw new MalformedCookieException("Header name is not valid. RFC 2965 supports \"set-cookie\" and \"set-cookie2\" headers.");
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CookieCommentAttributeHandler implements CookieAttributeHandler {
        private CookieCommentAttributeHandler() {
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public boolean match(Cookie cookie, CookieOrigin cookieOrigin) {
            return true;
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void parse(Cookie cookie, String str) throws MalformedCookieException {
            cookie.setComment(str);
        }

        @Override // org.apache.commons.httpclient.cookie.CookieAttributeHandler
        public void validate(Cookie cookie, CookieOrigin cookieOrigin) throws MalformedCookieException {
        }
    }

    private String createPortAttribute(int[] iArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 > 0) {
                stringBuffer.append(",");
            }
            stringBuffer.append(iArr[i11]);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] parsePortAttribute(String str) throws MalformedCookieException, NumberFormatException {
        StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
        int[] iArr = new int[stringTokenizer.countTokens()];
        int i11 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            try {
                int i12 = Integer.parseInt(stringTokenizer.nextToken().trim());
                iArr[i11] = i12;
                if (i12 < 0) {
                    throw new MalformedCookieException("Invalid Port attribute.");
                }
                i11++;
            } catch (NumberFormatException e11) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Invalid Port attribute: ");
                stringBuffer.append(e11.getMessage());
                throw new MalformedCookieException(stringBuffer.toString());
            }
        }
        return iArr;
    }

    public CookieAttributeHandler findAttribHandler(String str) {
        return (CookieAttributeHandler) this.attribHandlerMap.get(str);
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public String formatCookie(Cookie cookie) {
        CookieSpecBase.LOG.trace("enter RFC2965Spec.formatCookie(Cookie)");
        if (cookie == null) {
            throw new IllegalArgumentException("Cookie may not be null");
        }
        if (!(cookie instanceof Cookie2)) {
            return this.rfc2109.formatCookie(cookie);
        }
        Cookie2 cookie2 = (Cookie2) cookie;
        int version = cookie2.getVersion();
        StringBuffer stringBuffer = new StringBuffer();
        this.formatter.format(stringBuffer, new NameValuePair("$Version", Integer.toString(version)));
        stringBuffer.append("; ");
        doFormatCookie2(cookie2, stringBuffer);
        return stringBuffer.toString();
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public String formatCookies(Cookie[] cookieArr) {
        boolean z11;
        CookieSpecBase.LOG.trace("enter RFC2965Spec.formatCookieHeader(Cookie[])");
        if (cookieArr == null) {
            throw new IllegalArgumentException("Cookies may not be null");
        }
        int version = -1;
        int i11 = 0;
        while (true) {
            if (i11 >= cookieArr.length) {
                z11 = false;
                break;
            }
            Cookie cookie = cookieArr[i11];
            if (!(cookie instanceof Cookie2)) {
                z11 = true;
                break;
            }
            if (cookie.getVersion() > version) {
                version = cookie.getVersion();
            }
            i11++;
        }
        if (version < 0) {
            version = 0;
        }
        if (z11 || version < 1) {
            return this.rfc2109.formatCookies(cookieArr);
        }
        Arrays.sort(cookieArr, PATH_COMPOARATOR);
        StringBuffer stringBuffer = new StringBuffer();
        this.formatter.format(stringBuffer, new NameValuePair("$Version", Integer.toString(version)));
        for (Cookie cookie2 : cookieArr) {
            stringBuffer.append("; ");
            doFormatCookie2((Cookie2) cookie2, stringBuffer);
        }
        return stringBuffer.toString();
    }

    public Iterator getAttribHandlerIterator() {
        return this.attribHandlerList.iterator();
    }

    @Override // org.apache.commons.httpclient.cookie.CookieVersionSupport
    public Header getVersionHeader() {
        ParameterFormatter parameterFormatter = new ParameterFormatter();
        StringBuffer stringBuffer = new StringBuffer();
        parameterFormatter.format(stringBuffer, new NameValuePair("$Version", Integer.toString(getVersion())));
        return new Header("Cookie2", stringBuffer.toString(), true);
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public boolean match(String str, int i11, String str2, boolean z11, Cookie cookie) {
        CookieSpecBase.LOG.trace("enter RFC2965.match(String, int, String, boolean, Cookie");
        if (cookie == null) {
            throw new IllegalArgumentException("Cookie may not be null");
        }
        if (!(cookie instanceof Cookie2)) {
            return this.rfc2109.match(str, i11, str2, z11, cookie);
        }
        if (cookie.isPersistent() && cookie.isExpired()) {
            return false;
        }
        CookieOrigin cookieOrigin = new CookieOrigin(getEffectiveHost(str), i11, str2, z11);
        Iterator attribHandlerIterator = getAttribHandlerIterator();
        while (attribHandlerIterator.hasNext()) {
            if (!((CookieAttributeHandler) attribHandlerIterator.next()).match(cookie, cookieOrigin)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public void parseAttribute(NameValuePair nameValuePair, Cookie cookie) throws MalformedCookieException {
        if (nameValuePair == null) {
            throw new IllegalArgumentException("Attribute may not be null.");
        }
        if (nameValuePair.getName() == null) {
            throw new IllegalArgumentException("Attribute Name may not be null.");
        }
        if (cookie == null) {
            throw new IllegalArgumentException("Cookie may not be null.");
        }
        String lowerCase = nameValuePair.getName().toLowerCase();
        String value = nameValuePair.getValue();
        CookieAttributeHandler cookieAttributeHandlerFindAttribHandler = findAttribHandler(lowerCase);
        if (cookieAttributeHandlerFindAttribHandler != null) {
            cookieAttributeHandlerFindAttribHandler.parse(cookie, value);
            return;
        }
        Log log = CookieSpecBase.LOG;
        if (log.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Unrecognized cookie attribute: ");
            stringBuffer.append(nameValuePair.toString());
            log.debug(stringBuffer.toString());
        }
    }

    public void registerAttribHandler(String str, CookieAttributeHandler cookieAttributeHandler) {
        if (str == null) {
            throw new IllegalArgumentException("Attribute name may not be null");
        }
        if (cookieAttributeHandler == null) {
            throw new IllegalArgumentException("Attribute handler may not be null");
        }
        if (!this.attribHandlerList.contains(cookieAttributeHandler)) {
            this.attribHandlerList.add(cookieAttributeHandler);
        }
        this.attribHandlerMap.put(str, cookieAttributeHandler);
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public void validate(String str, int i11, String str2, boolean z11, Cookie cookie) throws MalformedCookieException, IllegalArgumentException {
        CookieSpecBase.LOG.trace("enter RFC2965Spec.validate(String, int, String, boolean, Cookie)");
        if (!(cookie instanceof Cookie2)) {
            this.rfc2109.validate(str, i11, str2, z11, cookie);
            return;
        }
        if (cookie.getName().indexOf(32) != -1) {
            throw new MalformedCookieException("Cookie name may not contain blanks");
        }
        if (cookie.getName().startsWith("$")) {
            throw new MalformedCookieException("Cookie name may not start with $");
        }
        CookieOrigin cookieOrigin = new CookieOrigin(getEffectiveHost(str), i11, str2, z11);
        Iterator attribHandlerIterator = getAttribHandlerIterator();
        while (attribHandlerIterator.hasNext()) {
            ((CookieAttributeHandler) attribHandlerIterator.next()).validate(cookie, cookieOrigin);
        }
    }

    public RFC2965Spec() {
        ParameterFormatter parameterFormatter = new ParameterFormatter();
        this.formatter = parameterFormatter;
        parameterFormatter.setAlwaysUseQuotes(true);
        this.attribHandlerMap = new HashMap(10);
        this.attribHandlerList = new ArrayList(10);
        this.rfc2109 = new RFC2109Spec();
        registerAttribHandler("path", new Cookie2PathAttributeHandler());
        registerAttribHandler("domain", new Cookie2DomainAttributeHandler());
        registerAttribHandler("port", new Cookie2PortAttributeHandler());
        registerAttribHandler(Cookie2.MAXAGE, new Cookie2MaxageAttributeHandler());
        registerAttribHandler(Cookie2.SECURE, new CookieSecureAttributeHandler());
        registerAttribHandler(Cookie2.COMMENT, new CookieCommentAttributeHandler());
        registerAttribHandler(Cookie2.COMMENTURL, new CookieCommentUrlAttributeHandler());
        registerAttribHandler(Cookie2.DISCARD, new CookieDiscardAttributeHandler());
        registerAttribHandler("version", new Cookie2VersionAttributeHandler());
    }

    private void doFormatCookie2(Cookie2 cookie2, StringBuffer stringBuffer) {
        String name = cookie2.getName();
        String value = cookie2.getValue();
        String strCreatePortAttribute = "";
        if (value == null) {
            value = "";
        }
        this.formatter.format(stringBuffer, new NameValuePair(name, value));
        if (cookie2.getDomain() != null && cookie2.isDomainAttributeSpecified()) {
            stringBuffer.append("; ");
            this.formatter.format(stringBuffer, new NameValuePair("$Domain", cookie2.getDomain()));
        }
        if (cookie2.getPath() != null && cookie2.isPathAttributeSpecified()) {
            stringBuffer.append("; ");
            this.formatter.format(stringBuffer, new NameValuePair("$Path", cookie2.getPath()));
        }
        if (cookie2.isPortAttributeSpecified()) {
            if (!cookie2.isPortAttributeBlank()) {
                strCreatePortAttribute = createPortAttribute(cookie2.getPorts());
            }
            stringBuffer.append("; ");
            this.formatter.format(stringBuffer, new NameValuePair("$Port", strCreatePortAttribute));
        }
    }

    private static String getEffectiveHost(String str) {
        String lowerCase = str.toLowerCase();
        if (str.indexOf(46) < 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(lowerCase);
            stringBuffer.append(".local");
            return stringBuffer.toString();
        }
        return lowerCase;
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

    public CookieAttributeHandler getAttribHandler(String str) {
        CookieAttributeHandler cookieAttributeHandlerFindAttribHandler = findAttribHandler(str);
        if (cookieAttributeHandlerFindAttribHandler != null) {
            return cookieAttributeHandlerFindAttribHandler;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Handler not registered for ");
        stringBuffer.append(str);
        stringBuffer.append(" attribute.");
        throw new IllegalStateException(stringBuffer.toString());
    }

    @Override // org.apache.commons.httpclient.cookie.CookieSpecBase, org.apache.commons.httpclient.cookie.CookieSpec
    public Cookie[] parse(String str, int i11, String str2, boolean z11, String str3) throws MalformedCookieException {
        CookieSpecBase.LOG.trace("enter RFC2965Spec.parse(String, int, String, boolean, String)");
        if (str != null) {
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
            if (str3 != null) {
                if (str2.trim().equals("")) {
                    str2 = "/";
                }
                String str4 = str2;
                String effectiveHost = getEffectiveHost(str);
                HeaderElement[] elements = HeaderElement.parseElements(str3.toCharArray());
                LinkedList linkedList = new LinkedList();
                for (HeaderElement headerElement : elements) {
                    try {
                        Cookie2 cookie2 = new Cookie2(effectiveHost, headerElement.getName(), headerElement.getValue(), str4, null, false, new int[]{i11});
                        NameValuePair[] parameters = headerElement.getParameters();
                        if (parameters != null) {
                            HashMap map = new HashMap(parameters.length);
                            for (int length = parameters.length - 1; length >= 0; length--) {
                                NameValuePair nameValuePair = parameters[length];
                                map.put(nameValuePair.getName().toLowerCase(), nameValuePair);
                            }
                            Iterator it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                parseAttribute((NameValuePair) ((Map.Entry) it.next()).getValue(), cookie2);
                            }
                        }
                        linkedList.add(cookie2);
                    } catch (IllegalArgumentException e11) {
                        throw new MalformedCookieException(e11.getMessage());
                    }
                }
                return (Cookie[]) linkedList.toArray(new Cookie[linkedList.size()]);
            }
            throw new IllegalArgumentException("Header may not be null.");
        }
        throw new IllegalArgumentException("Host of origin may not be null");
    }
}
