package org.apache.commons.codec.binary;

import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Base64OutputStream extends BaseNCodecOutputStream {
    public Base64OutputStream(OutputStream outputStream) {
        this(outputStream, true);
    }

    public Base64OutputStream(OutputStream outputStream, boolean z11) {
        super(outputStream, new Base64(false), z11);
    }

    public Base64OutputStream(OutputStream outputStream, boolean z11, int i11, byte[] bArr) {
        super(outputStream, new Base64(i11, bArr), z11);
    }
}
