package com.ndk.cxim.messageBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMReceiptMessageBody extends CXIMMessageBody {
    public CXIMReceiptMessageBody() {
        super(6);
        this.messageBodyObj = CreateReceiptMessageBodyObj();
    }

    private native long CreateReceiptMessageBodyObj();

    private native String GetEndMessageIdJni(long obj);

    private native String GetStartMessageIdJni(long obj);

    public String getEndMessageId() {
        return GetEndMessageIdJni(this.messageBodyObj);
    }

    public String getStartMessageId() {
        return GetStartMessageIdJni(this.messageBodyObj);
    }
}
