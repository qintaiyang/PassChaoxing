package org.apache.commons.httpclient.auth;

import org.apache.commons.httpclient.Credentials;
import org.apache.commons.httpclient.HttpMethod;
import org.apache.commons.httpclient.NTCredentials;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class NTLMScheme implements AuthScheme {
    private static final int FAILED = Integer.MAX_VALUE;
    private static final int INITIATED = 1;
    private static final Log LOG;
    private static final int TYPE1_MSG_GENERATED = 2;
    private static final int TYPE2_MSG_RECEIVED = 3;
    private static final int TYPE3_MSG_GENERATED = 4;
    private static final int UNINITIATED = 0;
    static /* synthetic */ Class class$org$apache$commons$httpclient$auth$NTLMScheme;
    private String ntlmchallenge;
    private int state;

    public NTLMScheme() {
        this.ntlmchallenge = null;
        this.state = 0;
    }

    public static String authenticate(NTCredentials nTCredentials, String str) throws AuthenticationException {
        LOG.trace("enter NTLMScheme.authenticate(NTCredentials, String)");
        if (nTCredentials == null) {
            throw new IllegalArgumentException("Credentials may not be null");
        }
        String responseFor = new NTLM().getResponseFor(str, nTCredentials.getUserName(), nTCredentials.getPassword(), nTCredentials.getHost(), nTCredentials.getDomain());
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("NTLM ");
        stringBuffer.append(responseFor);
        return stringBuffer.toString();
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public String getRealm() {
        return null;
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public boolean isConnectionBased() {
        return true;
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$auth$NTLMScheme;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.auth.NTLMScheme");
            class$org$apache$commons$httpclient$auth$NTLMScheme = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public String getID() {
        return this.ntlmchallenge;
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public String getParameter(String str) {
        if (str != null) {
            return null;
        }
        throw new IllegalArgumentException("Parameter name may not be null");
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public String getSchemeName() {
        return "ntlm";
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public boolean isComplete() {
        int i11 = this.state;
        return i11 == 4 || i11 == Integer.MAX_VALUE;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public void processChallenge(String str) throws MalformedChallengeException {
        if (AuthChallengeParser.extractScheme(str).equalsIgnoreCase(getSchemeName())) {
            int iIndexOf = str.indexOf(32);
            if (iIndexOf != -1) {
                this.ntlmchallenge = str.substring(iIndexOf, str.length()).trim();
                this.state = 3;
                return;
            }
            this.ntlmchallenge = "";
            if (this.state == 0) {
                this.state = 1;
                return;
            } else {
                this.state = Integer.MAX_VALUE;
                return;
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Invalid NTLM challenge: ");
        stringBuffer.append(str);
        throw new MalformedChallengeException(stringBuffer.toString());
    }

    public NTLMScheme(String str) throws MalformedChallengeException {
        this.ntlmchallenge = null;
        processChallenge(str);
    }

    public static String authenticate(NTCredentials nTCredentials, String str, String str2) throws AuthenticationException {
        LOG.trace("enter NTLMScheme.authenticate(NTCredentials, String)");
        if (nTCredentials != null) {
            NTLM ntlm = new NTLM();
            ntlm.setCredentialCharset(str2);
            String responseFor = ntlm.getResponseFor(str, nTCredentials.getUserName(), nTCredentials.getPassword(), nTCredentials.getHost(), nTCredentials.getDomain());
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NTLM ");
            stringBuffer.append(responseFor);
            return stringBuffer.toString();
        }
        throw new IllegalArgumentException("Credentials may not be null");
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public String authenticate(Credentials credentials, String str, String str2) throws AuthenticationException {
        LOG.trace("enter NTLMScheme.authenticate(Credentials, String, String)");
        try {
            return authenticate((NTCredentials) credentials, this.ntlmchallenge);
        } catch (ClassCastException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Credentials cannot be used for NTLM authentication: ");
            stringBuffer.append(credentials.getClass().getName());
            throw new InvalidCredentialsException(stringBuffer.toString());
        }
    }

    @Override // org.apache.commons.httpclient.auth.AuthScheme
    public String authenticate(Credentials credentials, HttpMethod httpMethod) throws AuthenticationException {
        String type1Message;
        LOG.trace("enter NTLMScheme.authenticate(Credentials, HttpMethod)");
        if (this.state != 0) {
            try {
                NTCredentials nTCredentials = (NTCredentials) credentials;
                NTLM ntlm = new NTLM();
                ntlm.setCredentialCharset(httpMethod.getParams().getCredentialCharset());
                int i11 = this.state;
                if (i11 != 1 && i11 != Integer.MAX_VALUE) {
                    type1Message = ntlm.getType3Message(nTCredentials.getUserName(), nTCredentials.getPassword(), nTCredentials.getHost(), nTCredentials.getDomain(), ntlm.parseType2Message(this.ntlmchallenge));
                    this.state = 4;
                } else {
                    type1Message = ntlm.getType1Message(nTCredentials.getHost(), nTCredentials.getDomain());
                    this.state = 2;
                }
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("NTLM ");
                stringBuffer.append(type1Message);
                return stringBuffer.toString();
            } catch (ClassCastException unused) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("Credentials cannot be used for NTLM authentication: ");
                stringBuffer2.append(credentials.getClass().getName());
                throw new InvalidCredentialsException(stringBuffer2.toString());
            }
        }
        throw new IllegalStateException("NTLM authentication process has not been initiated");
    }
}
