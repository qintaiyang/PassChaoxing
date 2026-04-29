package com.hyphenate.chat.adapter.message;

import android.net.Uri;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAVoiceMessageBody extends EMAFileMessageBody {
    public EMAVoiceMessageBody(String str, int i11) {
        super(str, 4);
        nativeInit(str, i11);
    }

    public native int nativeDuration();

    @Override // com.hyphenate.chat.adapter.message.EMAFileMessageBody
    public native void nativeFinalize();

    public native void nativeInit(EMAVoiceMessageBody eMAVoiceMessageBody);

    @Override // com.hyphenate.chat.adapter.message.EMAFileMessageBody
    public native void nativeInit(String str, int i11);

    public native void nativeSetDuration(int i11);

    public EMAVoiceMessageBody(Uri uri, int i11) {
        super(uri, 4);
        nativeInit(uri != null ? uri.toString() : "", i11);
    }

    public int duration() {
        return nativeDuration();
    }

    @Override // com.hyphenate.chat.adapter.message.EMAFileMessageBody
    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public void setDuration(int i11) {
        nativeSetDuration(i11);
    }

    public EMAVoiceMessageBody(EMAVoiceMessageBody eMAVoiceMessageBody) {
        super("", 4);
        nativeInit(eMAVoiceMessageBody);
    }

    private EMAVoiceMessageBody() {
        super("", 4);
        nativeInit("", 0);
    }
}
