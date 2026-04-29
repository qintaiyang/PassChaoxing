package com.rongkecloud.p435av.entity;

import com.rongkecloud.p435av.util.FileLog;
import com.rongkecloud.sdkbase.RKCloud;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CallInfo {
    public static final int CALLTYPE_INCOMING = 0;
    public static final int CALLTYPE_OUTGOING = 1;
    public long callAnswerTime;
    public long callStartTime;
    public int callType;
    public String icePwd;
    public String iceServer;
    public String iceUser;
    public boolean isVideoCall;
    public long lastDialTime;
    public String localSdp;
    public String mCallId;
    public int regId;
    public String remoteAccount;
    public String remoteSdp;
    public String remoteUid;

    /* renamed from: rs */
    public String f113871rs;
    public String rsTcpPort;
    public String rsTlsPort;
    public String rsWssPort;
    public int iaxNo = -1;
    public boolean mIsCurrVideoOpen = true;
    public boolean isCaller = false;
    public int hangUpReason = 3000;
    public boolean iceConnectedFailed = false;

    public void log(String str) throws IOException {
        if (this.isCaller) {
            FileLog.log(this.mCallId, str, RKCloud.getUserName(), this.remoteAccount);
        } else {
            FileLog.log(this.mCallId, str, this.remoteAccount, RKCloud.getUserName());
        }
    }

    public void reset() {
        this.iaxNo = -1;
        this.isVideoCall = false;
        this.regId = -1;
        this.mIsCurrVideoOpen = true;
        this.isCaller = false;
        this.remoteAccount = "";
        this.remoteUid = "";
        this.callAnswerTime = 0L;
        this.callStartTime = 0L;
        this.localSdp = "";
        this.remoteSdp = "";
        this.f113871rs = "";
        this.iceConnectedFailed = false;
        this.hangUpReason = 3000;
    }

    public void log(String str, boolean z11) {
        if (this.isCaller) {
            FileLog.log(this.mCallId, str, RKCloud.getUserName(), this.remoteAccount, z11);
        } else {
            FileLog.log(this.mCallId, str, this.remoteAccount, RKCloud.getUserName(), z11);
        }
    }
}
