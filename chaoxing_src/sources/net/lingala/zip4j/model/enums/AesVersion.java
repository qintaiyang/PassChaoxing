package net.lingala.zip4j.model.enums;

import net.lingala.zip4j.exception.ZipException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum AesVersion {
    ONE(1),
    TWO(2);

    private int versionNumber;

    public int getVersionNumber() {
        return this.versionNumber;
    }

    AesVersion(int i11) {
        this.versionNumber = i11;
    }

    public static AesVersion getFromVersionNumber(int i11) throws ZipException {
        for (AesVersion aesVersion : values()) {
            if (aesVersion.versionNumber == i11) {
                return aesVersion;
            }
        }
        throw new ZipException("Unsupported Aes version");
    }
}
