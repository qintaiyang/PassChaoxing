package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAGroupReadAck extends EMABase {
    public EMAGroupReadAck() {
        nativeInit();
    }

    public native void nativeFinalize();

    public native String nativeGetAckId();

    public native String nativeGetContent();

    public native int nativeGetCount();

    public native String nativeGetFrom();

    public native String nativeGetMsgId();

    public native long nativeGetTimestamp();

    public native void nativeInit();

    public native void nativeInit(EMAGroupReadAck eMAGroupReadAck);

    public EMAGroupReadAck(EMAGroupReadAck eMAGroupReadAck) {
        nativeInit(eMAGroupReadAck);
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String getAckId() {
        return nativeGetAckId();
    }

    public String getContent() {
        return nativeGetContent();
    }

    public int getCount() {
        return nativeGetCount();
    }

    public String getFrom() {
        return nativeGetFrom();
    }

    public String getMsgId() {
        return nativeGetMsgId();
    }

    public long getTimestamp() {
        return nativeGetTimestamp();
    }
}
