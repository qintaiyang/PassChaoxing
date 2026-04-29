package com.ndk.cxim.messageBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMCmdMessageBody extends CXIMMessageBody {
    public CXIMCmdMessageBody() {
        super(5);
        this.messageBodyObj = CreateCmdMessageBodyObj();
    }

    private native long CreateCmdMessageBodyObj();

    private native String GetActionJni(long obj);

    private native String GetValueJni(long obj);

    private native void SetActionJni(long obj, String action);

    private native void SetValueJni(long obj, String Value);

    public String getAction() {
        return GetActionJni(this.messageBodyObj);
    }

    public String getValue() {
        return GetValueJni(this.messageBodyObj);
    }

    public void setAction(String action) {
        SetActionJni(this.messageBodyObj, action);
    }

    public void setValue(String value) {
        SetValueJni(this.messageBodyObj, value);
    }

    public CXIMCmdMessageBody(String action) {
        super(5);
        this.messageBodyObj = CreateCmdMessageBodyObj();
        setAction(action);
    }
}
