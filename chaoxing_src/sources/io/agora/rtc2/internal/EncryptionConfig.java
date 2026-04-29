package io.agora.rtc2.internal;

import java.util.Arrays;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class EncryptionConfig {
    public final byte[] encryptionKdfSalt;
    public EncryptionMode encryptionMode = EncryptionMode.AES_128_GCM2;
    public String encryptionKey = null;
    public boolean datastreamEncryptionEnabled = false;

    public enum EncryptionMode {
        AES_128_XTS(1),
        AES_128_ECB(2),
        AES_256_XTS(3),
        SM4_128_ECB(4),
        AES_128_GCM(5),
        AES_256_GCM(6),
        AES_128_GCM2(7),
        AES_256_GCM2(8),
        MODE_END(9);

        private int value;

        public int getValue() {
            return this.value;
        }

        EncryptionMode(int v11) {
            this.value = v11;
        }
    }

    public EncryptionConfig() {
        byte[] bArr = new byte[32];
        this.encryptionKdfSalt = bArr;
        Arrays.fill(bArr, (byte) 0);
    }
}
