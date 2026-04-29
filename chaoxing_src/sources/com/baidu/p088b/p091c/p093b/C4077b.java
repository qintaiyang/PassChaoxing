package com.baidu.p088b.p091c.p093b;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.baidu.p088b.p091c.p094c.C4080b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import java.util.Random;

/* renamed from: com.baidu.b.c.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4077b {

    /* renamed from: a */
    private static final int[] f8380a = m9223a(new byte[]{101, InterfaceC3351j.a.f6137w0, 112, 97, 110, 100, 32, 51, 50, 45, 98, InterfaceC3351j.a.f6139x0, 116, 101, 32, 107});

    /* renamed from: b */
    private final int f8381b;

    /* renamed from: a */
    public int m9224a() {
        return 12;
    }

    /* renamed from: b */
    public byte[] m9230b(byte[] bArr) throws GeneralSecurityException {
        return m9228a(bArr, (byte[]) null);
    }

    /* renamed from: a */
    private static int m9218a(int i9, int i10) {
        return (i9 >>> (-i10)) | (i9 << i10);
    }

    public C4077b(int i9) {
        this.f8381b = i9;
    }

    /* renamed from: a */
    public ByteBuffer m9225a(byte[] bArr, byte[] bArr2, int i9) {
        int[] iArrM9229a = m9229a(m9223a(bArr), m9223a(bArr2), i9);
        int[] iArr = (int[]) iArrM9229a.clone();
        m9220a(iArr);
        for (int i10 = 0; i10 < iArrM9229a.length; i10++) {
            iArrM9229a[i10] = iArrM9229a[i10] + iArr[i10];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrM9229a, 0, 16);
        return byteBufferOrder;
    }

    /* renamed from: c */
    public byte[] m9231c(byte[] bArr) throws GeneralSecurityException {
        return m9227a(ByteBuffer.wrap(bArr));
    }

    /* renamed from: a */
    public void m9226a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() - m9224a() < bArr.length) {
            throw new IllegalArgumentException("data output is too small");
        }
        if (bArr2 == null) {
            bArr2 = new byte[m9224a()];
            new Random().nextBytes(bArr2);
        }
        byteBuffer.put(bArr2);
        m9219a(bArr2, C4080b.m9234a(), byteBuffer, ByteBuffer.wrap(bArr));
    }

    /* renamed from: a */
    private void m9219a(byte[] bArr, byte[] bArr2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        int iRemaining = byteBuffer2.remaining();
        int i9 = iRemaining / 64;
        int i10 = i9 + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            ByteBuffer byteBufferM9225a = m9225a(bArr, bArr2, this.f8381b + i11);
            int i12 = 64;
            if (i11 == i9) {
                i12 = iRemaining % 64;
            }
            C4076a.m9217a(byteBuffer, byteBuffer2, byteBufferM9225a, i12);
        }
    }

    /* renamed from: a */
    public static void m9220a(int[] iArr) {
        for (int i9 = 0; i9 < 10; i9++) {
            m9221a(iArr, 0, 4, 8, 12);
            m9221a(iArr, 1, 5, 9, 13);
            m9221a(iArr, 2, 6, 10, 14);
            m9221a(iArr, 3, 7, 11, 15);
            m9221a(iArr, 0, 5, 10, 15);
            m9221a(iArr, 1, 6, 11, 12);
            m9221a(iArr, 2, 7, 8, 13);
            m9221a(iArr, 3, 4, 9, 14);
        }
    }

    /* renamed from: a */
    public static void m9221a(int[] iArr, int i9, int i10, int i11, int i12) {
        int i13 = iArr[i9] + iArr[i10];
        iArr[i9] = i13;
        int iM9218a = m9218a(i13 ^ iArr[i12], 16);
        iArr[i12] = iM9218a;
        int i14 = iArr[i11] + iM9218a;
        iArr[i11] = i14;
        int iM9218a2 = m9218a(iArr[i10] ^ i14, 12);
        iArr[i10] = iM9218a2;
        int i15 = iArr[i9] + iM9218a2;
        iArr[i9] = i15;
        int iM9218a3 = m9218a(iArr[i12] ^ i15, 8);
        iArr[i12] = iM9218a3;
        int i16 = iArr[i11] + iM9218a3;
        iArr[i11] = i16;
        iArr[i10] = m9218a(iArr[i10] ^ i16, 7);
    }

    /* renamed from: a */
    public static void m9222a(int[] iArr, int[] iArr2) {
        int[] iArr3 = f8380a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }

    /* renamed from: a */
    public byte[] m9227a(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() < m9224a()) {
            throw new GeneralSecurityException("data too short");
        }
        byte[] bArr = new byte[m9224a()];
        byteBuffer.get(bArr);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        m9219a(bArr, C4080b.m9235b(), byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    /* renamed from: a */
    public byte[] m9228a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > Integer.MAX_VALUE - m9224a()) {
            throw new GeneralSecurityException("data too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(m9224a() + bArr.length);
        m9226a(byteBufferAllocate, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    /* renamed from: a */
    public static int[] m9223a(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    /* renamed from: a */
    public int[] m9229a(int[] iArr, int[] iArr2, int i9) {
        if (iArr.length != m9224a() / 4) {
            throw new IllegalArgumentException(String.format("need 96-bit param, but got a %d-bit param", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr3 = new int[16];
        m9222a(iArr3, iArr2);
        iArr3[12] = i9;
        System.arraycopy(iArr, 0, iArr3, 13, iArr.length);
        return iArr3;
    }
}
