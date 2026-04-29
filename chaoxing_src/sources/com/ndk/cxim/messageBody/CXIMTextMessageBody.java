package com.ndk.cxim.messageBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMTextMessageBody extends CXIMMessageBody {
    public CXIMTextMessageBody() {
        super(0);
        this.messageBodyObj = CreateTextMessageBodyObj();
    }

    private native long CreateTextMessageBodyObj();

    private native String GetTextContentObj(long obj);

    private native void SetTextContentObj(long obj, String strText);

    public String getTextContent() {
        return GetTextContentObj(this.messageBodyObj);
    }

    public void setTextContent(String strText) {
        SetTextContentObj(this.messageBodyObj, strText);
    }
}
