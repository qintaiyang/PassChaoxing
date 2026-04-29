package com.baidu.sec.privacy.p200f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.baidu.sec.privacy.p196b.C5323b;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import io.agora.rtc2.internal.CommonUtility;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import kotlin.p721io.encoding.Base64;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5332b {

    /* renamed from: a */
    public static final int[] f15396a = m16867a(new byte[]{101, InterfaceC3877j.a.f7864w0, ISO7816.INS_MANAGE_CHANNEL, ASN1.TAG_ApplTemplate, 110, 100, ISO7816.INS_VERIFY_20, 51, 50, 45, 98, InterfaceC3877j.a.f7866x0, 116, 101, ISO7816.INS_VERIFY_20, 107});

    /* renamed from: b */
    public static final byte[] f15397b = {ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, InterfaceC3877j.a.f7864w0, 93, 28, 86, InterfaceC3877j.a.f7792B0, 58, InterfaceC3877j.a.f7793C, 104, -79, 40, InterfaceC3877j.a.f7792B0, 82, -26, InterfaceC3877j.a.f7849p, InterfaceC3877j.a.f7790A0, -100, -25, 25, 17, 88, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, -116, -8, 0, ISO7816.INS_VERIFY_21, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, -4, -1, InterfaceC3877j.a.f7823c, InterfaceC3877j.a.f7798F, InterfaceC3877j.a.f7849p, 5, ASN1.TAG_ApplPath, InterfaceC3877j.a.f7797E, SecureStorageProvider.INS_DELETE_ALL_SS_ENTRIES, -98, -7, 42, InterfaceC3877j.a.f7790A0, InterfaceC3877j.a.f7789A, InterfaceC3877j.a.f7824c0, -120, InterfaceC3877j.a.f7790A0, 20, -14, InterfaceC3877j.a.f7850p0, -107, InterfaceC3877j.a.f7798F, 116, -101, -8, InterfaceC3877j.a.f7841l, InterfaceC3877j.a.f7795D, ISO7816.SW1_63, ISO7816.INS_GET_CHALLENGE, 9, 55, 107, -18, -114, 5, -79, 58, InterfaceC3877j.a.f7832g0, InterfaceC3877j.a.f7823c, -51, 78, -29, 69, -51, 63, -77, InterfaceC3877j.a.f7791B, 106, 43, 10, ISO7816.INS_SEARCH_BINARY_A1, -98, InterfaceC3877j.a.f7819a, -50, InterfaceC3877j.a.f7845n, -98, -91, ISO7816.INS_ENVELOPE_C3, -39, 57, InterfaceC3877j.a.f7869z, -31, InterfaceC3877j.a.f7849p, 80, 89, 42, -25, 45, -119, -18, InterfaceC3877j.a.f7839k, InterfaceC3877j.a.f7810R, -101, -23, 59, -91, -52, InterfaceC3877j.a.f7790A0, 83, Base64.f133528k, -20, 119, -105, InterfaceC3877j.a.f7789A, 102, SecureStorageProvider.INS_DELETE_ALL_SS_ENTRIES, 86, 17, -15, InterfaceC3877j.a.f7823c, 75, -59, InterfaceC3877j.a.f7870z0, -24, 42, 117, 48, 11, 11, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, 9, 12, InterfaceC3877j.a.f7809Q, 93, -92, ISO7816.INS_APPEND_RECORD, ISO7816.INS_WRITE_BINARY_D1, -4, InterfaceC3877j.a.f7858t0, InterfaceC3877j.a.f7800H, 101, ISO7816.INS_DISABLE_VERIF_REQ, -91, InterfaceC3877j.a.f7791B, InterfaceC3877j.a.f7869z, -25, 66, -41, -43, SecureStorageProvider.INS_DELETE_SS_ENTRY, InterfaceC3877j.a.f7851q, -50, ISO7816.INS_VERIFY_21, InterfaceC3877j.a.f7802J, 10, ISO7816.INS_SEARCH_RECORD, 5, -49, ISO7816.INS_UPDATE_RECORD_DC, InterfaceC3877j.a.f7832g0, -101, 87, -12, 78, 35, -44, 94, ISO7816.INS_GET_DATA_CB, SecureStorageProvider.INS_DELETE_SS_ENTRY, 115, 107, 117, InterfaceC3877j.a.f7857t, -6, 51, 86, 40, -108, -80, 110, InterfaceC3877j.a.f7795D, ISO7816.INS_APPEND_RECORD, -9, 49, -49, 100, 50, -41, 20, -97, ISO7816.INS_VERIFY_20, -34, -14, 60, -25, 53, -97, 35, ISO7816.INS_PUT_DATA_DB, ISO7816.INS_GENERAL_AUTHENTICATE_86, ISO7816.INS_GENERAL_AUTHENTICATE_86, -80, 41, 54, 0, -9, InterfaceC3877j.a.f7821b, 55, 90, 17, 41, 82, -49, InterfaceC3877j.a.f7791B, 51, 9, 56, 92, ASN1.TAG_ApplTemplate, -126, 85, 4, -114, -48, InterfaceC3877j.a.f7858t0, InterfaceC3877j.a.f7809Q, 96, -31, -102, InterfaceC3877j.a.f7795D, InterfaceC3877j.a.f7845n, InterfaceC3877j.a.f7867y, -77, -52, 58, 107, 66, -103, 35, 5, InterfaceC3877j.a.f7824c0, InterfaceC3877j.a.f7819a, 39, -58, 101, 77, -21, 4, -59, 41, -3, 35, ISO7816.INS_UPDATE_RECORD_DC, ISO7816.INS_RESET_RETRY_CTR, InterfaceC3877j.a.f7858t0, 40, InterfaceC3877j.a.f7821b, 115, CommPackage.ETB};

    /* renamed from: c */
    public static final byte[] f15398c = {0, InterfaceC3877j.a.f7797E, 42, -20, ISO7816.INS_WRITE_RECORD, -12, -1, -114, InterfaceC3877j.a.f7850p0, ISO7816.INS_WRITE_BINARY_D1, InterfaceC3877j.a.f7794C0, InterfaceC3877j.a.f7839k, CommPackage.ETB, -7, -79, -117, InterfaceC3877j.a.f7839k, 82, 94, 22, InterfaceC3877j.a.f7810R, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, InterfaceC3877j.a.f7795D, -22, 52, 103, -86, InterfaceC3877j.a.f7839k, -58, -3, 60, InterfaceC3877j.a.f7822b0, 92, 55, 73, -24, InterfaceC3877j.a.f7824c0, FileViewProvider.FCP.FCPTAG_FILE_ID, 16, 17, ISO7816.INS_SEARCH_BINARY_A0, ISO7816.INS_UPDATE_BINARY_D6, 96, 93, Base64.f133528k, InterfaceC3877j.a.f7839k, 43, InterfaceC3877j.a.f7793C, ISO7816.INS_WRITE_BINARY_D1, 68, 59, -106, -59, 67, 103, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 69, InterfaceC3877j.a.f7843m, -92, -19, -15, InterfaceC3877j.a.f7819a, 58, 17, 94, ISO7816.INS_DISABLE_VERIF_REQ, -48, 35, ISO7816.INS_ENVELOPE_C2, CommPackage.ETB, InterfaceC3877j.a.f7810R, InterfaceC3877j.a.f7802J, -2, 43, 65, -119, -50, -59, InterfaceC3877j.a.f7839k, -119, 17, InterfaceC3877j.a.f7801I, -99, 90, InterfaceC3877j.a.f7795D, InterfaceC3877j.a.f7821b, -64, 10, ISO7816.INS_APPEND_RECORD, -64, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 52, ASN1.TAG_ApplTemplate, ISO7816.INS_VERIFY_21, 114, -15, 63, InterfaceC3877j.a.f7836i0, -54, -54, InterfaceC3877j.a.f7867y, -6, ASN1.TAG_ApplIdentifier, ISO7816.INS_GET_DATA_CB, 24, ASN1.TAG_ApplIdentifier, InterfaceC3877j.a.f7857t, 24, -48, 1, CommPackage.ETB, -63, 89, -86, InterfaceC3877j.a.f7853r, ISO7816.INS_GENERAL_AUTHENTICATE_87, -1, 42, Byte.MAX_VALUE, ISO7816.INS_WRITE_RECORD, 93, 3, 77, -39, InterfaceC3877j.a.f7857t, InterfaceC3877j.a.f7870z0, 114, 20, 89};

    /* renamed from: d */
    public static final byte[] f15399d = {0, -113, InterfaceC3877j.a.f7866x0, 53, -39, InterfaceC3877j.a.f7795D, -86, -23, InterfaceC3877j.a.f7802J, InterfaceC3877j.a.f7849p, -19, -120, InterfaceC3877j.a.f7868y0, -49, 73, ASN1.TAG_ApplPath, InterfaceC3877j.a.f7789A, -13, 46, -59, -98, 59, InterfaceC3877j.a.f7857t, 55, 24, -24, -22, InterfaceC3877j.a.f7808P, -106, 31, 62, -3, 54, 6, -25, 67, ASN1.TAG_ApplPath, InterfaceC3877j.a.f7845n, InterfaceC3877j.a.f7808P, 24, 51, 57, InterfaceC3877j.a.f7793C, 9, -25, ISO7816.INS_ENVELOPE_C2, InterfaceC3877j.a.f7855s, 28, 83, -101, InterfaceC3877j.a.f7841l, InterfaceC3877j.a.f7836i0, 91, -123, -48, 17, InterfaceC3877j.a.f7853r, InterfaceC3877j.a.f7793C, InterfaceC3877j.a.f7867y, InterfaceC3877j.a.f7866x0, ISO7816.INS_GENERAL_AUTHENTICATE_87, 117, 73, ISO7816.INS_GET_CHALLENGE, InterfaceC3877j.a.f7856s0, 92, InterfaceC3877j.a.f7851q, 14, -113, 20, -77, 54, 8, 40, ISO7816.INS_SEARCH_RECORD, InterfaceC3877j.a.f7824c0, -6, 39, 17, 10, Base64.f133528k, 98, InterfaceC3877j.a.f7845n, InterfaceC3877j.a.f7825d, 69, 52, 9, ISO7816.INS_SEARCH_BINARY_A0, -2, InterfaceC3877j.a.f7856s0, 108, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 88, -8, 75, ISO7816.INS_UPDATE_RECORD_DD, ISO7816.INS_VERIFY_20, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, -100, 55, 9, ISO7816.INS_SEARCH_BINARY_A0, 16, 87, -79, -107, InterfaceC3877j.a.f7853r, -51, 0, 35, Base64.f133528k, InterfaceC3877j.a.f7797E, 84, ISO7816.INS_GET_CHALLENGE, InterfaceC3877j.a.f7789A, 41, 31, -99, 100, -114, -8, FileViewProvider.FCP.FCPTAG_FILE_ID, 68, ISO7816.INS_GENERAL_AUTHENTICATE_86, 119, -105, -100, -20, 4, InterfaceC3877j.a.f7867y, 52, InterfaceC3877j.a.f7839k, InterfaceC3877j.a.f7851q, 46, 117, -23, -104, 93, ISO7816.INS_APPEND_RECORD, Base64.f133528k, -80, 41, InterfaceC3877j.a.f7824c0, -63, 17, -116, -97, -6, -99, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, -25, 51, -115, InterfaceC3877j.a.f7791B, InterfaceC3877j.a.f7823c, InterfaceC3877j.a.f7791B, 48, -41, InterfaceC3877j.a.f7795D, -29, 73, 89, InterfaceC3877j.a.f7824c0, 104, 9, -104, 114, 21, 57, 21, -22, Base64.f133528k, 107, -117, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 83, -58, 51, 69, -113, Byte.MIN_VALUE, 59, 50, -92, ISO7816.INS_ENVELOPE_C2, SecureStorageProvider.INS_CREATE_SS_ENTRY, -14, 114, InterfaceC3877j.a.f7819a, 37, 110, 78, 63, FileViewProvider.FCP.FCPTAG_LCS, 59, 8, 56, ISO7816.INS_SEARCH_BINARY_A1, InterfaceC3877j.a.f7808P, 80, SecureStorageProvider.INS_DELETE_SS_ENTRY, -31, -116, 26, 41, InterfaceC3877j.a.f7833h, InterfaceC3877j.a.f7792B0, -33, 94, ISO7816.INS_SEARCH_BINARY_A1, 67, -34, 75, 102, -1, 4, InterfaceC3877j.a.f7819a, 62, -43, -49, 22, 35, -31, 88, -44, ISO7816.INS_GENERAL_AUTHENTICATE_87, -58, 8, -23, Byte.MAX_VALUE, ISO7816.INS_VERIFY_21, 28, InterfaceC3877j.a.f7813U, 29, -54, 35, ISO7816.INS_GET_DATA_CB, 110, 56, 7, 101, -8, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, -29, 66, InterfaceC3877j.a.f7801I, InterfaceC3877j.a.f7838j0, 76, 5, 118, 57, 57, 96, 28, ISO7816.INS_UPDATE_BINARY_D6, 103};

    /* renamed from: a */
    public static int m16857a(int i11, int i12) {
        return (i11 >>> (-i12)) | (i11 << i12);
    }

    /* renamed from: a */
    public static String m16858a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            File fileMo16778a = C5323b.m16782a(context).mo16778a(context.getFilesDir().getParent() + "/.helios/ids/aid/aid.dat");
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                fileInputStream = new FileInputStream(fileMo16778a);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        try {
            byte[] bArr = new byte[32];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 <= 0) {
                    String str = new String(m16866a(ByteBuffer.wrap(byteArrayOutputStream.toByteArray())), "UTF-8");
                    try {
                        fileInputStream.close();
                        byteArrayOutputStream.close();
                        return str;
                    } catch (Throwable th4) {
                        C5333c.m16870a(th4);
                        return str;
                    }
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (Throwable th5) {
            th = th5;
            fileInputStream2 = fileInputStream;
            try {
                C5333c.m16870a(th);
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (Throwable th6) {
                        C5333c.m16870a(th6);
                        return "";
                    }
                }
                if (byteArrayOutputStream == null) {
                    return "";
                }
                byteArrayOutputStream.close();
                return "";
            } catch (Throwable th7) {
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (Throwable th8) {
                        C5333c.m16870a(th8);
                        throw th7;
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                throw th7;
            }
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static String m16869b(Context context) {
        try {
            IBinder binder = context.getContentResolver().call(Uri.parse(CommonUtility.PREFIX_URI + context.getPackageName() + ".helios.ipc.default"), "_method_get_bridge", "", new Bundle()).getBinder("bridge_binder");
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain.writeInterfaceToken("com.baidu.helios.bridge.multiprocess.IMultiProcessBridge");
            parcelObtain.writeString("aid");
            binder.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (parcelObtain2.readInt() != 0) {
                return ((Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2)).getString("id");
            }
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
        return "";
    }

    /* renamed from: a */
    public static byte[] m16866a(ByteBuffer byteBuffer) throws GeneralSecurityException {
        if (byteBuffer.remaining() >= 12) {
            byte[] bArr = new byte[12];
            byteBuffer.get(bArr);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            m16861a(bArr, m16865a(), byteBufferAllocate, byteBuffer);
            return byteBufferAllocate.array();
        }
        throw new GeneralSecurityException("data too short");
    }

    /* renamed from: a */
    public static void m16860a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i11) {
        if (i11 < 0 || byteBuffer2.remaining() < i11 || byteBuffer3.remaining() < i11 || byteBuffer.remaining() < i11) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i12 = 0; i12 < i11; i12++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    /* renamed from: a */
    public static void m16861a(byte[] bArr, byte[] bArr2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iRemaining = byteBuffer2.remaining();
        int i11 = iRemaining / 64;
        int i12 = i11 + 1;
        for (int i13 = 0; i13 < i12; i13++) {
            ByteBuffer byteBufferM16859a = m16859a(bArr, bArr2, i13 + 32);
            if (i13 == i11) {
                m16860a(byteBuffer, byteBuffer2, byteBufferM16859a, iRemaining % 64);
            } else {
                m16860a(byteBuffer, byteBuffer2, byteBufferM16859a, 64);
            }
        }
    }

    /* renamed from: a */
    public static ByteBuffer m16859a(byte[] bArr, byte[] bArr2, int i11) {
        int[] iArrM16868a = m16868a(m16867a(bArr), m16867a(bArr2), i11);
        int[] iArr = (int[]) iArrM16868a.clone();
        m16862a(iArr);
        for (int i12 = 0; i12 < iArrM16868a.length; i12++) {
            iArrM16868a[i12] = iArrM16868a[i12] + iArr[i12];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrM16868a, 0, 16);
        return byteBufferOrder;
    }

    /* renamed from: a */
    public static void m16862a(int[] iArr) {
        for (int i11 = 0; i11 < 10; i11++) {
            m16863a(iArr, 0, 4, 8, 12);
            m16863a(iArr, 1, 5, 9, 13);
            m16863a(iArr, 2, 6, 10, 14);
            m16863a(iArr, 3, 7, 11, 15);
            m16863a(iArr, 0, 5, 10, 15);
            m16863a(iArr, 1, 6, 11, 12);
            m16863a(iArr, 2, 7, 8, 13);
            m16863a(iArr, 3, 4, 9, 14);
        }
    }

    /* renamed from: a */
    public static void m16863a(int[] iArr, int i11, int i12, int i13, int i14) {
        int i15 = iArr[i11] + iArr[i12];
        iArr[i11] = i15;
        int iM16857a = m16857a(i15 ^ iArr[i14], 16);
        iArr[i14] = iM16857a;
        int i16 = iArr[i13] + iM16857a;
        iArr[i13] = i16;
        int iM16857a2 = m16857a(iArr[i12] ^ i16, 12);
        iArr[i12] = iM16857a2;
        int i17 = iArr[i11] + iM16857a2;
        iArr[i11] = i17;
        int iM16857a3 = m16857a(iArr[i14] ^ i17, 8);
        iArr[i14] = iM16857a3;
        int i18 = iArr[i13] + iM16857a3;
        iArr[i13] = i18;
        iArr[i12] = m16857a(iArr[i12] ^ i18, 7);
    }

    /* renamed from: a */
    public static byte[] m16865a() {
        return new BigInteger(f15397b).modPow(new BigInteger(f15398c), new BigInteger(f15399d)).toByteArray();
    }

    /* renamed from: a */
    public static int[] m16868a(int[] iArr, int[] iArr2, int i11) {
        if (iArr.length == 3) {
            int[] iArr3 = new int[16];
            m16864a(iArr3, iArr2);
            iArr3[12] = i11;
            System.arraycopy(iArr, 0, iArr3, 13, iArr.length);
            return iArr3;
        }
        throw new IllegalArgumentException(String.format("need 96-bit param, but got a %d-bit param", Integer.valueOf(iArr.length * 32)));
    }

    /* renamed from: a */
    public static int[] m16867a(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    /* renamed from: a */
    public static void m16864a(int[] iArr, int[] iArr2) {
        int[] iArr3 = f15396a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }
}
