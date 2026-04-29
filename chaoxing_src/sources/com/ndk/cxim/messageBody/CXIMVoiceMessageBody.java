package com.ndk.cxim.messageBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMVoiceMessageBody extends CXIMMessageBody {
    public CXIMVoiceMessageBody() {
        super(3);
        this.messageBodyObj = CreateVoiceMessageBodyObj();
    }

    private native long CreateVoiceMessageBodyObj();

    private native int GetDurationJni(long obj);

    private native String GetPathJni(long obj, boolean isLocal);

    private native void SetPathJni(long obj, String localPath, boolean isLocal);

    private native void SetVoiceDurationJni(long obj, int duration);

    public int getDuration() {
        return GetDurationJni(this.messageBodyObj);
    }

    public String getLocalPath() {
        return GetPathJni(this.messageBodyObj, true);
    }

    public String getRemotePath() {
        return GetPathJni(this.messageBodyObj, false);
    }

    public void setRemotePath(String remotePath) {
        SetPathJni(this.messageBodyObj, remotePath, false);
    }

    public void setVoiceDuration(int duration) {
        SetVoiceDurationJni(this.messageBodyObj, duration);
    }

    public CXIMVoiceMessageBody(String voiceFilePath) {
        super(3);
        this.messageBodyObj = CreateVoiceMessageBodyObj();
    }

    public void setLocalPath(String localPath) {
        SetPathJni(this.messageBodyObj, SaveAs(localPath), true);
    }
}
