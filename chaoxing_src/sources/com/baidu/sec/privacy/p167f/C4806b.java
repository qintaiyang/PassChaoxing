package com.baidu.sec.privacy.p167f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import com.baidu.sec.privacy.p163b.C4797b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4806b {

    /* renamed from: a */
    public static final int[] f13669a = m13586a(new byte[]{101, InterfaceC3351j.a.f6137w0, 112, 97, 110, 100, 32, 51, 50, 45, 98, InterfaceC3351j.a.f6139x0, 116, 101, 32, 107});

    /* renamed from: b */
    public static final byte[] f13670b = {34, InterfaceC3351j.a.f6137w0, 93, 28, 86, InterfaceC3351j.a.f6065B0, 58, InterfaceC3351j.a.f6066C, 104, InterfaceC3351j.a.f6134v, 40, InterfaceC3351j.a.f6065B0, 82, -26, InterfaceC3351j.a.f6122p, InterfaceC3351j.a.f6063A0, -100, -25, 25, 17, 88, -127, -116, -8, 0, 33, 70, -4, -1, InterfaceC3351j.a.f6096c, InterfaceC3351j.a.f6071F, InterfaceC3351j.a.f6122p, 5, 81, InterfaceC3351j.a.f6070E, -27, -98, -7, 42, InterfaceC3351j.a.f6063A0, InterfaceC3351j.a.f6062A, InterfaceC3351j.a.f6097c0, -120, InterfaceC3351j.a.f6063A0, 20, -14, InterfaceC3351j.a.f6123p0, -107, InterfaceC3351j.a.f6071F, 116, -101, -8, InterfaceC3351j.a.f6114l, InterfaceC3351j.a.f6068D, 99, -124, 9, 55, 107, -18, -114, 5, InterfaceC3351j.a.f6134v, 58, InterfaceC3351j.a.f6105g0, InterfaceC3351j.a.f6096c, -51, InterfaceC3351j.a.f6127r0, -29, 69, -51, InterfaceC3351j.a.f6103f0, InterfaceC3351j.a.f6138x, InterfaceC3351j.a.f6064B, 106, 43, 10, -95, -98, InterfaceC3351j.a.f6092a, -50, InterfaceC3351j.a.f6118n, -98, InterfaceC3351j.a.f6110j, -61, -39, 57, InterfaceC3351j.a.f6142z, -31, InterfaceC3351j.a.f6122p, 80, 89, 42, -25, 45, -119, -18, InterfaceC3351j.a.f6112k, InterfaceC3351j.a.f6083R, -101, -23, 59, InterfaceC3351j.a.f6110j, -52, InterfaceC3351j.a.f6063A0, 83, 61, -20, 119, -105, InterfaceC3351j.a.f6062A, 102, -27, 86, 17, -15, InterfaceC3351j.a.f6096c, 75, -59, InterfaceC3351j.a.f6143z0, -24, 42, 117, InterfaceC3351j.a.f6099d0, JSONReader.f5906I, JSONReader.f5906I, -127, 9, JSONReader.f5907J, InterfaceC3351j.a.f6082Q, 93, InterfaceC3351j.a.f6108i, -30, -47, -4, InterfaceC3351j.a.f6131t0, InterfaceC3351j.a.f6073H, 101, 38, InterfaceC3351j.a.f6110j, InterfaceC3351j.a.f6064B, InterfaceC3351j.a.f6142z, -25, 66, InterfaceC3351j.a.f6085T, -43, -28, InterfaceC3351j.a.f6124q, -50, 33, InterfaceC3351j.a.f6075J, 10, -94, 5, -49, -36, InterfaceC3351j.a.f6105g0, -101, 87, -12, InterfaceC3351j.a.f6127r0, 35, -44, 94, -53, -28, 115, 107, 117, InterfaceC3351j.a.f6130t, -6, 51, 86, 40, -108, InterfaceC3351j.a.f6132u, 110, InterfaceC3351j.a.f6068D, -30, -9, 49, -49, 100, 50, InterfaceC3351j.a.f6085T, 20, -97, 32, -34, -14, 60, -25, 53, -97, 35, -37, -122, -122, InterfaceC3351j.a.f6132u, 41, 54, 0, -9, InterfaceC3351j.a.f6094b, 55, 90, 17, 41, 82, -49, InterfaceC3351j.a.f6064B, 51, 9, InterfaceC3351j.a.f6101e0, 92, 97, -126, 85, 4, -114, InterfaceC3351j.a.f6084S, InterfaceC3351j.a.f6131t0, InterfaceC3351j.a.f6082Q, 96, -31, -102, InterfaceC3351j.a.f6068D, InterfaceC3351j.a.f6118n, InterfaceC3351j.a.f6140y, InterfaceC3351j.a.f6138x, -52, 58, 107, 66, -103, 35, 5, InterfaceC3351j.a.f6097c0, InterfaceC3351j.a.f6092a, 39, -58, 101, InterfaceC3351j.a.f6125q0, -21, 4, -59, 41, -3, 35, -36, 44, InterfaceC3351j.a.f6131t0, 40, InterfaceC3351j.a.f6094b, 115, 23};

    /* renamed from: c */
    public static final byte[] f13671c = {0, InterfaceC3351j.a.f6070E, 42, -20, -46, -12, -1, -114, InterfaceC3351j.a.f6123p0, -47, InterfaceC3351j.a.f6067C0, InterfaceC3351j.a.f6112k, 23, -7, InterfaceC3351j.a.f6134v, -117, InterfaceC3351j.a.f6112k, 82, 94, 22, InterfaceC3351j.a.f6083R, 34, InterfaceC3351j.a.f6068D, -22, 52, 103, InterfaceC3351j.a.f6120o, InterfaceC3351j.a.f6112k, -58, -3, 60, InterfaceC3351j.a.f6095b0, 92, 55, 73, -24, InterfaceC3351j.a.f6097c0, -125, InterfaceC3351j.a.f6093a0, 17, -96, -42, 96, 93, 61, InterfaceC3351j.a.f6112k, 43, InterfaceC3351j.a.f6066C, -47, InterfaceC3351j.a.f6107h0, 59, -106, -59, 67, 103, 34, 69, InterfaceC3351j.a.f6116m, InterfaceC3351j.a.f6108i, -19, -15, InterfaceC3351j.a.f6092a, 58, 17, 94, 38, InterfaceC3351j.a.f6084S, 35, -62, 23, InterfaceC3351j.a.f6083R, InterfaceC3351j.a.f6075J, -2, 43, 65, -119, -50, -59, InterfaceC3351j.a.f6112k, -119, 17, InterfaceC3351j.a.f6074I, -99, 90, InterfaceC3351j.a.f6068D, InterfaceC3351j.a.f6094b, InterfaceC3351j.a.f6080O, 10, -30, InterfaceC3351j.a.f6080O, 70, 52, 97, 33, 114, -15, InterfaceC3351j.a.f6103f0, InterfaceC3351j.a.f6109i0, -54, -54, InterfaceC3351j.a.f6140y, -6, 79, -53, 24, 79, InterfaceC3351j.a.f6130t, 24, InterfaceC3351j.a.f6084S, 1, 23, -63, 89, InterfaceC3351j.a.f6120o, InterfaceC3351j.a.f6126r, -121, -1, 42, InterfaceC3351j.a.f6069D0, -46, 93, 3, InterfaceC3351j.a.f6125q0, -39, InterfaceC3351j.a.f6130t, InterfaceC3351j.a.f6143z0, 114, 20, 89};

    /* renamed from: d */
    public static final byte[] f13672d = {0, -113, InterfaceC3351j.a.f6139x0, 53, -39, InterfaceC3351j.a.f6068D, InterfaceC3351j.a.f6120o, -23, InterfaceC3351j.a.f6075J, InterfaceC3351j.a.f6122p, -19, -120, InterfaceC3351j.a.f6141y0, -49, 73, 81, InterfaceC3351j.a.f6062A, -13, 46, -59, -98, 59, InterfaceC3351j.a.f6130t, 55, 24, -24, -22, InterfaceC3351j.a.f6081P, -106, 31, 62, -3, 54, 6, -25, 67, 81, InterfaceC3351j.a.f6118n, InterfaceC3351j.a.f6081P, 24, 51, 57, InterfaceC3351j.a.f6066C, 9, -25, -62, InterfaceC3351j.a.f6128s, 28, 83, -101, InterfaceC3351j.a.f6114l, InterfaceC3351j.a.f6109i0, 91, -123, InterfaceC3351j.a.f6084S, 17, InterfaceC3351j.a.f6126r, InterfaceC3351j.a.f6066C, InterfaceC3351j.a.f6140y, InterfaceC3351j.a.f6139x0, -121, 117, 73, -124, InterfaceC3351j.a.f6129s0, 92, InterfaceC3351j.a.f6124q, 14, -113, 20, InterfaceC3351j.a.f6138x, 54, 8, 40, -94, InterfaceC3351j.a.f6097c0, -6, 39, 17, 10, 61, 98, InterfaceC3351j.a.f6118n, InterfaceC3351j.a.f6098d, 69, 52, 9, -96, -2, InterfaceC3351j.a.f6129s0, 108, 70, 88, -8, 75, -35, 32, -127, -100, 55, 9, -96, InterfaceC3351j.a.f6093a0, 87, InterfaceC3351j.a.f6134v, -107, InterfaceC3351j.a.f6126r, -51, 0, 35, 61, InterfaceC3351j.a.f6070E, 84, -124, InterfaceC3351j.a.f6062A, 41, 31, -99, 100, -114, -8, -125, InterfaceC3351j.a.f6107h0, -122, 119, -105, -100, -20, 4, InterfaceC3351j.a.f6140y, 52, InterfaceC3351j.a.f6112k, InterfaceC3351j.a.f6124q, 46, 117, -23, -104, 93, -30, 61, InterfaceC3351j.a.f6132u, 41, InterfaceC3351j.a.f6097c0, -63, 17, -116, -97, -6, -99, -127, -127, -25, 51, -115, InterfaceC3351j.a.f6064B, InterfaceC3351j.a.f6096c, InterfaceC3351j.a.f6064B, InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6085T, InterfaceC3351j.a.f6068D, -29, 73, 89, InterfaceC3351j.a.f6097c0, 104, 9, -104, 114, 21, 57, 21, -22, 61, 107, -117, 70, 83, -58, 51, 69, -113, Byte.MIN_VALUE, 59, 50, InterfaceC3351j.a.f6108i, -62, -32, -14, 114, InterfaceC3351j.a.f6092a, 37, 110, InterfaceC3351j.a.f6127r0, InterfaceC3351j.a.f6103f0, -118, 59, 8, InterfaceC3351j.a.f6101e0, -95, InterfaceC3351j.a.f6081P, 80, -28, -31, -116, 26, 41, InterfaceC3351j.a.f6106h, InterfaceC3351j.a.f6065B0, -33, 94, -95, 67, -34, 75, 102, -1, 4, InterfaceC3351j.a.f6092a, 62, -43, -49, 22, 35, -31, 88, -44, -121, -58, 8, -23, InterfaceC3351j.a.f6069D0, 33, 28, InterfaceC3351j.a.f6086U, 29, -54, 35, -53, 110, InterfaceC3351j.a.f6101e0, 7, 101, -8, 34, -29, 66, InterfaceC3351j.a.f6074I, InterfaceC3351j.a.f6111j0, 76, 5, 118, 57, 57, 96, 28, -42, 103};

    /* renamed from: a */
    public static int m13576a(int i9, int i10) {
        return (i9 >>> (-i10)) | (i9 << i10);
    }

    /* renamed from: a */
    public static String m13577a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            File fileMo13497a = C4797b.m13501a(context).mo13497a(context.getFilesDir().getParent() + "/.helios/ids/aid/aid.dat");
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                fileInputStream = new FileInputStream(fileMo13497a);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
        try {
            byte[] bArr = new byte[32];
            while (true) {
                int i9 = fileInputStream.read(bArr);
                if (i9 <= 0) {
                    String str = new String(m13585a(ByteBuffer.wrap(byteArrayOutputStream.toByteArray())), "UTF-8");
                    try {
                        fileInputStream.close();
                        byteArrayOutputStream.close();
                        return str;
                    } catch (Throwable th3) {
                        C4807c.m13589a(th3);
                        return str;
                    }
                }
                byteArrayOutputStream.write(bArr, 0, i9);
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream2 = fileInputStream;
            try {
                C4807c.m13589a(th);
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (Throwable th5) {
                        C4807c.m13589a(th5);
                        return "";
                    }
                }
                if (byteArrayOutputStream == null) {
                    return "";
                }
                byteArrayOutputStream.close();
                return "";
            } catch (Throwable th6) {
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (Throwable th7) {
                        C4807c.m13589a(th7);
                        throw th6;
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                throw th6;
            }
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static String m13588b(Context context) {
        try {
            IBinder binder = context.getContentResolver().call(Uri.parse("content://" + context.getPackageName() + ".helios.ipc.default"), "_method_get_bridge", "", new Bundle()).getBinder("bridge_binder");
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeInterfaceToken("com.baidu.helios.bridge.multiprocess.IMultiProcessBridge");
            parcelObtain.writeString("aid");
            binder.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (parcelObtain2.readInt() != 0) {
                return ((Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2)).getString("id");
            }
        } catch (Throwable th) {
            C4807c.m13589a(th);
        }
        return "";
    }

    /* renamed from: a */
    public static byte[] m13585a(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() >= 12) {
            byte[] bArr = new byte[12];
            byteBuffer.get(bArr);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            m13580a(bArr, m13584a(), byteBufferAllocate, byteBuffer);
            return byteBufferAllocate.array();
        }
        throw new GeneralSecurityException("data too short");
    }

    /* renamed from: a */
    public static void m13579a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i9) {
        if (i9 < 0 || byteBuffer2.remaining() < i9 || byteBuffer3.remaining() < i9 || byteBuffer.remaining() < i9) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i10 = 0; i10 < i9; i10++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    /* renamed from: a */
    public static void m13580a(byte[] bArr, byte[] bArr2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iRemaining = byteBuffer2.remaining();
        int i9 = iRemaining / 64;
        int i10 = i9 + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            ByteBuffer byteBufferM13578a = m13578a(bArr, bArr2, i11 + 32);
            if (i11 == i9) {
                m13579a(byteBuffer, byteBuffer2, byteBufferM13578a, iRemaining % 64);
            } else {
                m13579a(byteBuffer, byteBuffer2, byteBufferM13578a, 64);
            }
        }
    }

    /* renamed from: a */
    public static ByteBuffer m13578a(byte[] bArr, byte[] bArr2, int i9) {
        int[] iArrM13587a = m13587a(m13586a(bArr), m13586a(bArr2), i9);
        int[] iArr = (int[]) iArrM13587a.clone();
        m13581a(iArr);
        for (int i10 = 0; i10 < iArrM13587a.length; i10++) {
            iArrM13587a[i10] = iArrM13587a[i10] + iArr[i10];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrM13587a, 0, 16);
        return byteBufferOrder;
    }

    /* renamed from: a */
    public static void m13581a(int[] iArr) {
        for (int i9 = 0; i9 < 10; i9++) {
            m13582a(iArr, 0, 4, 8, 12);
            m13582a(iArr, 1, 5, 9, 13);
            m13582a(iArr, 2, 6, 10, 14);
            m13582a(iArr, 3, 7, 11, 15);
            m13582a(iArr, 0, 5, 10, 15);
            m13582a(iArr, 1, 6, 11, 12);
            m13582a(iArr, 2, 7, 8, 13);
            m13582a(iArr, 3, 4, 9, 14);
        }
    }

    /* renamed from: a */
    public static void m13582a(int[] iArr, int i9, int i10, int i11, int i12) {
        int i13 = iArr[i9] + iArr[i10];
        iArr[i9] = i13;
        int iM13576a = m13576a(i13 ^ iArr[i12], 16);
        iArr[i12] = iM13576a;
        int i14 = iArr[i11] + iM13576a;
        iArr[i11] = i14;
        int iM13576a2 = m13576a(iArr[i10] ^ i14, 12);
        iArr[i10] = iM13576a2;
        int i15 = iArr[i9] + iM13576a2;
        iArr[i9] = i15;
        int iM13576a3 = m13576a(iArr[i12] ^ i15, 8);
        iArr[i12] = iM13576a3;
        int i16 = iArr[i11] + iM13576a3;
        iArr[i11] = i16;
        iArr[i10] = m13576a(iArr[i10] ^ i16, 7);
    }

    /* renamed from: a */
    public static byte[] m13584a() {
        return new BigInteger(f13670b).modPow(new BigInteger(f13671c), new BigInteger(f13672d)).toByteArray();
    }

    /* renamed from: a */
    public static int[] m13587a(int[] iArr, int[] iArr2, int i9) {
        if (iArr.length == 3) {
            int[] iArr3 = new int[16];
            m13583a(iArr3, iArr2);
            iArr3[12] = i9;
            System.arraycopy(iArr, 0, iArr3, 13, iArr.length);
            return iArr3;
        }
        throw new IllegalArgumentException(String.format("need 96-bit param, but got a %d-bit param", Integer.valueOf(iArr.length * 32)));
    }

    /* renamed from: a */
    public static int[] m13586a(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    /* renamed from: a */
    public static void m13583a(int[] iArr, int[] iArr2) {
        int[] iArr3 = f13669a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }
}
