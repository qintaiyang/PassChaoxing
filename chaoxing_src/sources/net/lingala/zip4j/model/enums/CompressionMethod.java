package net.lingala.zip4j.model.enums;

import net.lingala.zip4j.exception.ZipException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public enum CompressionMethod {
    STORE(0),
    DEFLATE(8),
    AES_INTERNAL_ONLY(99);

    private int code;

    public int getCode() {
        return this.code;
    }

    CompressionMethod(int i11) {
        this.code = i11;
    }

    public static CompressionMethod getCompressionMethodFromCode(int i11) throws ZipException {
        for (CompressionMethod compressionMethod : values()) {
            if (compressionMethod.getCode() == i11) {
                return compressionMethod;
            }
        }
        throw new ZipException("Unknown compression method", ZipException.Type.UNKNOWN_COMPRESSION_METHOD);
    }
}
