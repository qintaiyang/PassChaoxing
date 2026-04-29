package org.apache.commons.httpclient;

import com.alibaba.android.arouter.utils.C3734b;
import org.apache.commons.httpclient.util.LangUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class NTCredentials extends UsernamePasswordCredentials {
    private String domain;
    private String host;

    public NTCredentials() {
    }

    @Override // org.apache.commons.httpclient.UsernamePasswordCredentials
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (super.equals(obj) && (obj instanceof NTCredentials)) {
            NTCredentials nTCredentials = (NTCredentials) obj;
            if (LangUtils.equals(this.domain, nTCredentials.domain) && LangUtils.equals(this.host, nTCredentials.host)) {
                return true;
            }
        }
        return false;
    }

    public NTCredentials(String str, String str2, String str3, String str4) {
        super(str, str2);
        if (str4 == null) {
            throw new IllegalArgumentException("Domain may not be null");
        }
        this.domain = str4;
        if (str3 == null) {
            throw new IllegalArgumentException("Host may not be null");
        }
        this.host = str3;
    }

    public String getDomain() {
        return this.domain;
    }

    public String getHost() {
        return this.host;
    }

    public void setDomain(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Domain may not be null");
        }
        this.domain = str;
    }

    public void setHost(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Host may not be null");
        }
        this.host = str;
    }

    @Override // org.apache.commons.httpclient.UsernamePasswordCredentials
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(super.toString());
        stringBuffer.append("@");
        stringBuffer.append(this.host);
        stringBuffer.append(C3734b.f7400h);
        stringBuffer.append(this.domain);
        return stringBuffer.toString();
    }

    @Override // org.apache.commons.httpclient.UsernamePasswordCredentials
    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(super.hashCode(), this.host), this.domain);
    }
}
