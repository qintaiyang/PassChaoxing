package org.webrtc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class CryptoOptions {
    private final SFrame sframe;
    private final Srtp srtp;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private boolean enableAes128Sha1_32CryptoCipher;
        private boolean enableEncryptedRtpHeaderExtensions;
        private boolean enableGcmCryptoSuites;
        private boolean requireFrameEncryption;

        private Builder() {
        }

        public CryptoOptions createCryptoOptions() {
            return new CryptoOptions(this.enableGcmCryptoSuites, this.enableAes128Sha1_32CryptoCipher, this.enableEncryptedRtpHeaderExtensions, this.requireFrameEncryption);
        }

        public Builder setEnableAes128Sha1_32CryptoCipher(boolean z11) {
            this.enableAes128Sha1_32CryptoCipher = z11;
            return this;
        }

        public Builder setEnableEncryptedRtpHeaderExtensions(boolean z11) {
            this.enableEncryptedRtpHeaderExtensions = z11;
            return this;
        }

        public Builder setEnableGcmCryptoSuites(boolean z11) {
            this.enableGcmCryptoSuites = z11;
            return this;
        }

        public Builder setRequireFrameEncryption(boolean z11) {
            this.requireFrameEncryption = z11;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class SFrame {
        private final boolean requireFrameEncryption;

        private SFrame(boolean z11) {
            this.requireFrameEncryption = z11;
        }

        public boolean getRequireFrameEncryption() {
            return this.requireFrameEncryption;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class Srtp {
        private final boolean enableAes128Sha1_32CryptoCipher;
        private final boolean enableEncryptedRtpHeaderExtensions;
        private final boolean enableGcmCryptoSuites;

        private Srtp(boolean z11, boolean z12, boolean z13) {
            this.enableGcmCryptoSuites = z11;
            this.enableAes128Sha1_32CryptoCipher = z12;
            this.enableEncryptedRtpHeaderExtensions = z13;
        }

        public boolean getEnableAes128Sha1_32CryptoCipher() {
            return this.enableAes128Sha1_32CryptoCipher;
        }

        public boolean getEnableEncryptedRtpHeaderExtensions() {
            return this.enableEncryptedRtpHeaderExtensions;
        }

        public boolean getEnableGcmCryptoSuites() {
            return this.enableGcmCryptoSuites;
        }
    }

    private CryptoOptions(boolean z11, boolean z12, boolean z13, boolean z14) {
        this.srtp = new Srtp(z11, z12, z13);
        this.sframe = new SFrame(z14);
    }

    public static Builder builder() {
        return new Builder();
    }

    public SFrame getSFrame() {
        return this.sframe;
    }

    public Srtp getSrtp() {
        return this.srtp;
    }
}
