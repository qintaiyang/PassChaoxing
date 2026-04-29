package com.hyphenate.chat.adapter.message;

import com.hyphenate.chat.adapter.EMABase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class EMAMessageBody extends EMABase {
    public static final int EMAMessaeBody_Type_CUSTOM = 7;
    public static final int EMAMessageBodyTYPE_COMBINE = 8;
    public static final int EMAMessageBodyType_COMMAND = 6;
    public static final int EMAMessageBodyType_FILE = 5;
    public static final int EMAMessageBodyType_IMAGE = 1;
    public static final int EMAMessageBodyType_LOCATION = 3;
    public static final int EMAMessageBodyType_TEXT = 0;
    public static final int EMAMessageBodyType_VIDEO = 2;
    public static final int EMAMessageBodyType_VOICE = 4;
    public int type = 0;

    public native int nativeOperationCount();

    public native long nativeOperationTime();

    public native String nativeOperatorId();

    public native int nativeType();

    public int operationCount() {
        return nativeOperationCount();
    }

    public long operationTime() {
        return nativeOperationTime();
    }

    public String operatorId() {
        return nativeOperatorId();
    }

    public int type() {
        return nativeType();
    }
}
