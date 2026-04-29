package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMASessionManager extends EMABase {
    public native String nativeDecrypt(String str);

    public native String nativeEncrypt(String str);

    public native byte[] nativeGetEncryptionKey(String str, String str2);

    public String decrypt(String str) {
        return nativeDecrypt(str);
    }

    public String encrypt(String str) {
        return nativeEncrypt(str);
    }

    public byte[] getEncryptionKey(String str, String str2) {
        return nativeGetEncryptionKey(str, str2);
    }
}
