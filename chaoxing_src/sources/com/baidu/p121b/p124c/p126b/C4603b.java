package com.baidu.p121b.p124c.p126b;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.baidu.p121b.p124c.p127c.C4606b;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import java.util.Random;

/* renamed from: com.baidu.b.c.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4603b {

    /* renamed from: a */
    private static final int[] f10107a = m12504a(new byte[]{101, InterfaceC3877j.a.f7864w0, ISO7816.INS_MANAGE_CHANNEL, ASN1.TAG_ApplTemplate, 110, 100, ISO7816.INS_VERIFY_20, 51, 50, 45, 98, InterfaceC3877j.a.f7866x0, 116, 101, ISO7816.INS_VERIFY_20, 107});

    /* renamed from: b */
    private final int f10108b;

    /* renamed from: a */
    public int m12505a() {
        return 12;
    }

    /* renamed from: b */
    public byte[] m12511b(byte[] bArr) throws GeneralSecurityException {
        return m12509a(bArr, (byte[]) null);
    }

    /* renamed from: a */
    private static int m12499a(int i11, int i12) {
        return (i11 >>> (-i12)) | (i11 << i12);
    }

    public C4603b(int i11) {
        this.f10108b = i11;
    }

    /* renamed from: a */
    public ByteBuffer m12506a(byte[] bArr, byte[] bArr2, int i11) {
        int[] iArrM12510a = m12510a(m12504a(bArr), m12504a(bArr2), i11);
        int[] iArr = (int[]) iArrM12510a.clone();
        m12501a(iArr);
        for (int i12 = 0; i12 < iArrM12510a.length; i12++) {
            iArrM12510a[i12] = iArrM12510a[i12] + iArr[i12];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrM12510a, 0, 16);
        return byteBufferOrder;
    }

    /* renamed from: c */
    public byte[] m12512c(byte[] bArr) throws GeneralSecurityException {
        return m12508a(ByteBuffer.wrap(bArr));
    }

    /* renamed from: a */
    public void m12507a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() - m12505a() < bArr.length) {
            throw new IllegalArgumentException("data output is too small");
        }
        if (bArr2 == null) {
            bArr2 = new byte[m12505a()];
            new Random().nextBytes(bArr2);
        }
        byteBuffer.put(bArr2);
        m12500a(bArr2, C4606b.m12515a(), byteBuffer, ByteBuffer.wrap(bArr));
    }

    /* renamed from: a */
    private void m12500a(byte[] bArr, byte[] bArr2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        int iRemaining = byteBuffer2.remaining();
        int i11 = iRemaining / 64;
        int i12 = i11 + 1;
        for (int i13 = 0; i13 < i12; i13++) {
            ByteBuffer byteBufferM12506a = m12506a(bArr, bArr2, this.f10108b + i13);
            int i14 = 64;
            if (i13 == i11) {
                i14 = iRemaining % 64;
            }
            C4602a.m12498a(byteBuffer, byteBuffer2, byteBufferM12506a, i14);
        }
    }

    /* renamed from: a */
    public static void m12501a(int[] iArr) {
        for (int i11 = 0; i11 < 10; i11++) {
            m12502a(iArr, 0, 4, 8, 12);
            m12502a(iArr, 1, 5, 9, 13);
            m12502a(iArr, 2, 6, 10, 14);
            m12502a(iArr, 3, 7, 11, 15);
            m12502a(iArr, 0, 5, 10, 15);
            m12502a(iArr, 1, 6, 11, 12);
            m12502a(iArr, 2, 7, 8, 13);
            m12502a(iArr, 3, 4, 9, 14);
        }
    }

    /* renamed from: a */
    public static void m12502a(int[] iArr, int i11, int i12, int i13, int i14) {
        int i15 = iArr[i11] + iArr[i12];
        iArr[i11] = i15;
        int iM12499a = m12499a(i15 ^ iArr[i14], 16);
        iArr[i14] = iM12499a;
        int i16 = iArr[i13] + iM12499a;
        iArr[i13] = i16;
        int iM12499a2 = m12499a(iArr[i12] ^ i16, 12);
        iArr[i12] = iM12499a2;
        int i17 = iArr[i11] + iM12499a2;
        iArr[i11] = i17;
        int iM12499a3 = m12499a(iArr[i14] ^ i17, 8);
        iArr[i14] = iM12499a3;
        int i18 = iArr[i13] + iM12499a3;
        iArr[i13] = i18;
        iArr[i12] = m12499a(iArr[i12] ^ i18, 7);
    }

    /* renamed from: a */
    public static void m12503a(int[] iArr, int[] iArr2) {
        int[] iArr3 = f10107a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }

    /* renamed from: a */
    public byte[] m12508a(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() < m12505a()) {
            throw new GeneralSecurityException("data too short");
        }
        byte[] bArr = new byte[m12505a()];
        byteBuffer.get(bArr);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        m12500a(bArr, C4606b.m12516b(), byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    /* renamed from: a */
    public byte[] m12509a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > Integer.MAX_VALUE - m12505a()) {
            throw new GeneralSecurityException("data too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(m12505a() + bArr.length);
        m12507a(byteBufferAllocate, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    /* renamed from: a */
    public static int[] m12504a(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    /* renamed from: a */
    public int[] m12510a(int[] iArr, int[] iArr2, int i11) {
        if (iArr.length != m12505a() / 4) {
            throw new IllegalArgumentException(String.format("need 96-bit param, but got a %d-bit param", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr3 = new int[16];
        m12503a(iArr3, iArr2);
        iArr3[12] = i11;
        System.arraycopy(iArr, 0, iArr3, 13, iArr.length);
        return iArr3;
    }
}
