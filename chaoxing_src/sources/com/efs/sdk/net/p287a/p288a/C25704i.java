package com.efs.sdk.net.p287a.p288a;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.net.a.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25704i {
    /* renamed from: a */
    public static void m105111a(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 != -1) {
                outputStream.write(bArr, 0, i11);
            } else {
                return;
            }
        }
    }
}
