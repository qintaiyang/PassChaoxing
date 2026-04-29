package org.apache.commons.httpclient;

import com.xiaomi.mipush.sdk.Constants;
import org.apache.commons.httpclient.util.LangUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class UsernamePasswordCredentials implements Credentials {
    private String password;
    private String userName;

    public UsernamePasswordCredentials() {
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass().equals(obj.getClass())) {
            UsernamePasswordCredentials usernamePasswordCredentials = (UsernamePasswordCredentials) obj;
            if (LangUtils.equals(this.userName, usernamePasswordCredentials.userName) && LangUtils.equals(this.password, usernamePasswordCredentials.password)) {
                return true;
            }
        }
        return false;
    }

    public UsernamePasswordCredentials(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Username:password string may not be null");
        }
        int iIndexOf = str.indexOf(58);
        if (iIndexOf < 0) {
            this.userName = str;
        } else {
            this.userName = str.substring(0, iIndexOf);
            this.password = str.substring(iIndexOf + 1);
        }
    }

    public String getPassword() {
        return this.password;
    }

    public String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(17, this.userName), this.password);
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setUserName(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Username may not be null");
        }
        this.userName = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.userName);
        stringBuffer.append(Constants.COLON_SEPARATOR);
        String str = this.password;
        if (str == null) {
            str = "null";
        }
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    public UsernamePasswordCredentials(String str, String str2) {
        if (str != null) {
            this.userName = str;
            this.password = str2;
            return;
        }
        throw new IllegalArgumentException("Username may not be null");
    }
}
