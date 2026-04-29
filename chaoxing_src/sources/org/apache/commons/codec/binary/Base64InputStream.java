package org.apache.commons.codec.binary;

import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Base64InputStream extends BaseNCodecInputStream {
    public Base64InputStream(InputStream inputStream) {
        this(inputStream, false);
    }

    public Base64InputStream(InputStream inputStream, boolean z11) {
        super(inputStream, new Base64(false), z11);
    }

    public Base64InputStream(InputStream inputStream, boolean z11, int i11, byte[] bArr) {
        super(inputStream, new Base64(i11, bArr), z11);
    }
}
