package com.chaoxing.record;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.record.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23911b extends InputStream {

    /* renamed from: a */
    public boolean f89894a;

    /* renamed from: b */
    public LinkedList<Byte> f89895b = new LinkedList<>();

    @Override // java.io.InputStream
    public int read() throws IOException {
        return 0;
    }

    /* renamed from: a */
    public void m97443a(byte[] bArr) {
        synchronized (this.f89895b) {
            if (bArr != null) {
                try {
                    if (bArr.length > 0) {
                        for (byte b11 : bArr) {
                            this.f89895b.add(Byte.valueOf(b11));
                        }
                        this.f89895b.notify();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr, int i11, int i12) throws IOException {
        bArr.getClass();
        if (i11 < 0 || i12 < 0 || i12 > bArr.length - i11) {
            throw new IndexOutOfBoundsException();
        }
        int i13 = 0;
        if (i12 == 0) {
            return 0;
        }
        synchronized (this.f89895b) {
            try {
                if (this.f89895b.isEmpty() && this.f89894a) {
                    return -1;
                }
                while (i13 < i12) {
                    if (!this.f89895b.isEmpty()) {
                        bArr[i11 + i13] = this.f89895b.remove().byteValue();
                    } else {
                        if (this.f89894a) {
                            break;
                        }
                        try {
                            System.currentTimeMillis();
                            this.f89895b.wait(3000L);
                            i13--;
                        } catch (InterruptedException e11) {
                            e11.printStackTrace();
                        }
                    }
                    i13++;
                }
                return i13;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.f89894a = true;
        synchronized (this.f89895b) {
            this.f89895b.notify();
        }
    }
}
