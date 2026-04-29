package org.android.spdy;

import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SessionInfo {
    private static int INVALID_PUBLIC_SEQNUM = -1;
    private String domain;
    private String host;
    private int mode;
    private int port;
    private String proxyHost;
    private int proxyPort;
    private SessionCb sessionCb;
    private Object sessionUserData;
    private String certHost = null;
    private int pubkey_seqnum = INVALID_PUBLIC_SEQNUM;
    private int connTimeoutMs = -1;

    public String getAuthority() {
        if (this.proxyHost == null || this.proxyPort == 0) {
            return this.host + Constants.COLON_SEPARATOR + this.port;
        }
        return this.host + Constants.COLON_SEPARATOR + this.port + "/" + this.proxyHost + Constants.COLON_SEPARATOR + this.proxyPort;
    }

    public String getCertHost() {
        if (this.pubkey_seqnum != INVALID_PUBLIC_SEQNUM) {
            return null;
        }
        return this.certHost;
    }

    public int getConnectionTimeoutMs() {
        return this.connTimeoutMs;
    }

    public String getDomain() {
        return this.domain;
    }

    public int getMode() {
        return this.mode;
    }

    public int getPubKeySeqNum() {
        return this.pubkey_seqnum;
    }

    public SessionCb getSessionCb() {
        return this.sessionCb;
    }

    public Object getSessonUserData() {
        return this.sessionUserData;
    }

    public void setCertHost(String str) {
        this.certHost = str;
    }

    public void setConnectionTimeoutMs(int i11) {
        this.connTimeoutMs = i11;
    }

    public void setPubKeySeqNum(int i11) {
        this.pubkey_seqnum = i11;
    }

    public SessionInfo(String str, int i11, String str2, String str3, int i12, Object obj, SessionCb sessionCb, int i13) {
        this.host = str;
        this.port = i11;
        this.domain = str2;
        this.proxyHost = str3;
        this.proxyPort = i12;
        this.sessionUserData = obj;
        this.sessionCb = sessionCb;
        this.mode = i13;
    }
}
