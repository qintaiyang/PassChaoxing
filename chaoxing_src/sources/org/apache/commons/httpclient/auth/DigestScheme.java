package org.apache.commons.httpclient.auth;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.xiaomi.mipush.sdk.Constants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.StringTokenizer;
import org.apache.commons.httpclient.Credentials;
import org.apache.commons.httpclient.HttpClientError;
import org.apache.commons.httpclient.HttpMethod;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.UsernamePasswordCredentials;
import org.apache.commons.httpclient.util.EncodingUtil;
import org.apache.commons.httpclient.util.ParameterFormatter;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DigestScheme extends RFC2617Scheme {
    private static final char[] HEXADECIMAL;
    private static final Log LOG;

    /* renamed from: NC */
    private static final String f141275NC = "00000001";
    private static final int QOP_AUTH = 2;
    private static final int QOP_AUTH_INT = 1;
    private static final int QOP_MISSING = 0;
    static /* synthetic */ Class class$org$apache$commons$httpclient$auth$DigestScheme;
    private String cnonce;
    private boolean complete;
    private final ParameterFormatter formatter;
    private int qopVariant;

    public DigestScheme() {
        this.qopVariant = 0;
        this.complete = false;
        this.formatter = new ParameterFormatter();
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public String authenticate(Credentials credentials, String str, String str2) throws NoSuchAlgorithmException, AuthenticationException {
        LOG.trace("enter DigestScheme.authenticate(Credentials, String, String)");
        try {
            UsernamePasswordCredentials usernamePasswordCredentials = (UsernamePasswordCredentials) credentials;
            getParameters().put("methodname", str);
            getParameters().put("uri", str2);
            String strCreateDigest = createDigest(usernamePasswordCredentials.getUserName(), usernamePasswordCredentials.getPassword());
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Digest ");
            stringBuffer.append(createDigestHeader(usernamePasswordCredentials.getUserName(), strCreateDigest));
            return stringBuffer.toString();
        } catch (ClassCastException unused) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Credentials cannot be used for digest authentication: ");
            stringBuffer2.append(credentials.getClass().getName());
            throw new InvalidCredentialsException(stringBuffer2.toString());
        }
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public boolean isConnectionBased() {
        return false;
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$auth$DigestScheme;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.auth.DigestScheme");
            class$org$apache$commons$httpclient$auth$DigestScheme = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
        HEXADECIMAL = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static String createCnonce() throws NoSuchAlgorithmException {
        LOG.trace("enter DigestScheme.createCnonce()");
        try {
            return encode(MessageDigest.getInstance("MD5").digest(EncodingUtil.getAsciiBytes(Long.toString(System.currentTimeMillis()))));
        } catch (NoSuchAlgorithmException unused) {
            throw new HttpClientError("Unsupported algorithm in HTTP Digest authentication: MD5");
        }
    }

    private String createDigest(String str, String str2) throws NoSuchAlgorithmException, AuthenticationException {
        String string;
        String string2;
        Log log = LOG;
        log.trace("enter DigestScheme.createDigest(String, String, Map)");
        String parameter = getParameter("uri");
        String parameter2 = getParameter("realm");
        String parameter3 = getParameter("nonce");
        String parameter4 = getParameter("qop");
        String parameter5 = getParameter("methodname");
        String parameter6 = getParameter("algorithm");
        if (parameter6 == null) {
            parameter6 = "MD5";
        }
        String parameter7 = getParameter("charset");
        if (parameter7 == null) {
            parameter7 = "ISO-8859-1";
        }
        if (this.qopVariant == 1) {
            log.warn("qop=auth-int is not supported");
            throw new AuthenticationException("Unsupported qop in HTTP Digest authentication");
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            StringBuffer stringBuffer = new StringBuffer(str.length() + parameter2.length() + str2.length() + 2);
            stringBuffer.append(str);
            stringBuffer.append(':');
            stringBuffer.append(parameter2);
            stringBuffer.append(':');
            stringBuffer.append(str2);
            String string3 = stringBuffer.toString();
            if (parameter6.equals("MD5-sess")) {
                String strEncode = encode(messageDigest.digest(EncodingUtil.getBytes(string3, parameter7)));
                StringBuffer stringBuffer2 = new StringBuffer(strEncode.length() + parameter3.length() + this.cnonce.length() + 2);
                stringBuffer2.append(strEncode);
                stringBuffer2.append(':');
                stringBuffer2.append(parameter3);
                stringBuffer2.append(':');
                stringBuffer2.append(this.cnonce);
                string3 = stringBuffer2.toString();
            } else if (!parameter6.equals("MD5")) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("Unhandled algorithm ");
                stringBuffer3.append(parameter6);
                stringBuffer3.append(" requested");
                log.warn(stringBuffer3.toString());
            }
            String strEncode2 = encode(messageDigest.digest(EncodingUtil.getBytes(string3, parameter7)));
            if (this.qopVariant == 1) {
                log.error("Unhandled qop auth-int");
                string = null;
            } else {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(parameter5);
                stringBuffer4.append(Constants.COLON_SEPARATOR);
                stringBuffer4.append(parameter);
                string = stringBuffer4.toString();
            }
            String strEncode3 = encode(messageDigest.digest(EncodingUtil.getAsciiBytes(string)));
            if (this.qopVariant == 0) {
                log.debug("Using null qop method");
                StringBuffer stringBuffer5 = new StringBuffer(strEncode2.length() + parameter3.length() + strEncode3.length());
                stringBuffer5.append(strEncode2);
                stringBuffer5.append(':');
                stringBuffer5.append(parameter3);
                stringBuffer5.append(':');
                stringBuffer5.append(strEncode3);
                string2 = stringBuffer5.toString();
            } else {
                if (log.isDebugEnabled()) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append("Using qop method ");
                    stringBuffer6.append(parameter4);
                    log.debug(stringBuffer6.toString());
                }
                String qopVariantString = getQopVariantString();
                StringBuffer stringBuffer7 = new StringBuffer(strEncode2.length() + parameter3.length() + 8 + this.cnonce.length() + qopVariantString.length() + strEncode3.length() + 5);
                stringBuffer7.append(strEncode2);
                stringBuffer7.append(':');
                stringBuffer7.append(parameter3);
                stringBuffer7.append(':');
                stringBuffer7.append(f141275NC);
                stringBuffer7.append(':');
                stringBuffer7.append(this.cnonce);
                stringBuffer7.append(':');
                stringBuffer7.append(qopVariantString);
                stringBuffer7.append(':');
                stringBuffer7.append(strEncode3);
                string2 = stringBuffer7.toString();
            }
            return encode(messageDigest.digest(EncodingUtil.getAsciiBytes(string2)));
        } catch (Exception unused) {
            throw new AuthenticationException("Unsupported algorithm in HTTP Digest authentication: MD5");
        }
    }

    private String createDigestHeader(String str, String str2) throws AuthenticationException {
        LOG.trace("enter DigestScheme.createDigestHeader(String, Map, String)");
        String parameter = getParameter("uri");
        String parameter2 = getParameter("realm");
        String parameter3 = getParameter("nonce");
        String parameter4 = getParameter("opaque");
        String parameter5 = getParameter("algorithm");
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(new NameValuePair("username", str));
        arrayList.add(new NameValuePair("realm", parameter2));
        arrayList.add(new NameValuePair("nonce", parameter3));
        arrayList.add(new NameValuePair("uri", parameter));
        arrayList.add(new NameValuePair("response", str2));
        if (this.qopVariant != 0) {
            arrayList.add(new NameValuePair("qop", getQopVariantString()));
            arrayList.add(new NameValuePair("nc", f141275NC));
            arrayList.add(new NameValuePair("cnonce", this.cnonce));
        }
        if (parameter5 != null) {
            arrayList.add(new NameValuePair("algorithm", parameter5));
        }
        if (parameter4 != null) {
            arrayList.add(new NameValuePair("opaque", parameter4));
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            NameValuePair nameValuePair = (NameValuePair) arrayList.get(i11);
            if (i11 > 0) {
                stringBuffer.append(", ");
            }
            this.formatter.setAlwaysUseQuotes(!("nc".equals(nameValuePair.getName()) || "qop".equals(nameValuePair.getName())));
            this.formatter.format(stringBuffer, nameValuePair);
        }
        return stringBuffer.toString();
    }

    private static String encode(byte[] bArr) {
        LOG.trace("enter DigestScheme.encode(byte[])");
        if (bArr.length != 16) {
            return null;
        }
        char[] cArr = new char[32];
        for (int i11 = 0; i11 < 16; i11++) {
            byte b11 = bArr[i11];
            int i12 = b11 & 15;
            int i13 = (b11 & InterfaceC3877j.a.f7822b0) >> 4;
            int i14 = i11 * 2;
            char[] cArr2 = HEXADECIMAL;
            cArr[i14] = cArr2[i13];
            cArr[i14 + 1] = cArr2[i12];
        }
        return new String(cArr);
    }

    private String getQopVariantString() {
        return this.qopVariant == 1 ? "auth-int" : "auth";
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public String getSchemeName() {
        return "digest";
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public boolean isComplete() {
        if (C40111a.f146200j.equalsIgnoreCase(getParameter("stale"))) {
            return false;
        }
        return this.complete;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    @Override // org.apache.commons.httpclient.auth.RFC2617Scheme, org.apache.commons.httpclient.auth.AuthScheme
    public String getID() {
        String realm = getRealm();
        String parameter = getParameter("nonce");
        if (parameter != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(realm);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            stringBuffer.append(parameter);
            return stringBuffer.toString();
        }
        return realm;
    }

    @Override // org.apache.commons.httpclient.auth.RFC2617Scheme, org.apache.commons.httpclient.auth.AuthScheme
    public void processChallenge(String str) throws MalformedChallengeException {
        super.processChallenge(str);
        if (getParameter("realm") != null) {
            if (getParameter("nonce") != null) {
                String parameter = getParameter("qop");
                boolean z11 = false;
                if (parameter != null) {
                    StringTokenizer stringTokenizer = new StringTokenizer(parameter, ",");
                    while (true) {
                        if (!stringTokenizer.hasMoreTokens()) {
                            break;
                        }
                        String strTrim = stringTokenizer.nextToken().trim();
                        if (strTrim.equals("auth")) {
                            this.qopVariant = 2;
                            break;
                        }
                        if (strTrim.equals("auth-int")) {
                            this.qopVariant = 1;
                        } else {
                            Log log = LOG;
                            StringBuffer stringBuffer = new StringBuffer();
                            stringBuffer.append("Unsupported qop detected: ");
                            stringBuffer.append(strTrim);
                            log.warn(stringBuffer.toString());
                            z11 = true;
                        }
                    }
                }
                if (z11 && this.qopVariant == 0) {
                    throw new MalformedChallengeException("None of the qop methods is supported");
                }
                this.cnonce = createCnonce();
                this.complete = true;
                return;
            }
            throw new MalformedChallengeException("missing nonce in challange");
        }
        throw new MalformedChallengeException("missing realm in challange");
    }

    public DigestScheme(String str) throws MalformedChallengeException {
        this();
        processChallenge(str);
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public String authenticate(Credentials credentials, HttpMethod httpMethod) throws NoSuchAlgorithmException, AuthenticationException {
        LOG.trace("enter DigestScheme.authenticate(Credentials, HttpMethod)");
        try {
            UsernamePasswordCredentials usernamePasswordCredentials = (UsernamePasswordCredentials) credentials;
            getParameters().put("methodname", httpMethod.getName());
            StringBuffer stringBuffer = new StringBuffer(httpMethod.getPath());
            String queryString = httpMethod.getQueryString();
            if (queryString != null) {
                if (queryString.indexOf("?") != 0) {
                    stringBuffer.append("?");
                }
                stringBuffer.append(httpMethod.getQueryString());
            }
            getParameters().put("uri", stringBuffer.toString());
            if (getParameter("charset") == null) {
                getParameters().put("charset", httpMethod.getParams().getCredentialCharset());
            }
            String strCreateDigest = createDigest(usernamePasswordCredentials.getUserName(), usernamePasswordCredentials.getPassword());
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Digest ");
            stringBuffer2.append(createDigestHeader(usernamePasswordCredentials.getUserName(), strCreateDigest));
            return stringBuffer2.toString();
        } catch (ClassCastException unused) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("Credentials cannot be used for digest authentication: ");
            stringBuffer3.append(credentials.getClass().getName());
            throw new InvalidCredentialsException(stringBuffer3.toString());
        }
    }
}
