package com.chaoxing.libspeechrecognizer;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libspeechrecognizer.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8182f extends FileInputStream {

    /* renamed from: a */
    public byte[] f26624a;

    public C8182f(String str) throws FileNotFoundException {
        super(str);
    }

    public C8182f(File file) throws FileNotFoundException {
        super(file);
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        if (this.f26624a == null) {
            this.f26624a = new byte[bArr.length * 2];
        }
        int i13 = super.read(this.f26624a, i11 * 2, i12 * 2);
        if (i13 == -1) {
            return -1;
        }
        int i14 = i13 / 2;
        int i15 = 0;
        for (int i16 = 0; i16 < i14 - 1; i16 += 2) {
            byte[] bArr2 = this.f26624a;
            bArr[i16] = bArr2[i15];
            bArr[i16 + 1] = bArr2[i15 + 1];
            i15 += 4;
        }
        return i14;
    }
}
