package com.coralline.sea01;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.p721io.encoding.Base64;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25325j0 {

    /* renamed from: a */
    public static final byte[] f96403a = {ISO7816.INS_UPDATE_BINARY_D6, InterfaceC3877j.a.f7819a, -23, -2, -52, -31, Base64.f133528k, InterfaceC3877j.a.f7791B, 22, InterfaceC3877j.a.f7789A, 20, ISO7816.INS_ENVELOPE_C2, 40, -5, ISO7816.INS_RESET_RETRY_CTR, 5, 43, 103, -102, 118, 42, InterfaceC3877j.a.f7801I, 4, ISO7816.INS_ENVELOPE_C3, -86, 68, 19, ISO7816.INS_DISABLE_VERIF_REQ, 73, ISO7816.INS_GENERAL_AUTHENTICATE_86, 6, -103, -100, 66, 80, -12, InterfaceC3877j.a.f7821b, InterfaceC3877j.a.f7814V, -104, InterfaceC3877j.a.f7868y0, 51, 84, 11, 67, -19, -49, InterfaceC3877j.a.f7851q, 98, SecureStorageProvider.INS_DELETE_SS_ENTRY, -77, 28, InterfaceC3877j.a.f7845n, -55, 8, -24, -107, Byte.MIN_VALUE, -33, -108, -6, 117, -113, 63, InterfaceC3877j.a.f7839k, InterfaceC3877j.a.f7836i0, 7, InterfaceC3877j.a.f7841l, -4, -13, 115, CommPackage.ETB, InterfaceC3877j.a.f7797E, FileViewProvider.FCP.FCPTAG_FILE_ID, 89, 60, 25, -26, -123, ASN1.TAG_ApplIdentifier, InterfaceC3877j.a.f7843m, 104, 107, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, -78, 113, 100, -38, -117, -8, -21, 15, 75, ISO7816.INS_MANAGE_CHANNEL, 86, -99, 53, 30, ISO7816.INS_CHANGE_REF_DATA, 14, 94, ISO7816.SW1_63, 88, ISO7816.INS_WRITE_BINARY_D1, ISO7816.INS_SEARCH_RECORD, 37, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, InterfaceC3877j.a.f7790A0, 59, 1, ISO7816.INS_VERIFY_21, InterfaceC3877j.a.f7864w0, ISO7816.INS_GENERAL_AUTHENTICATE_87, -44, 0, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 87, -97, -45, 39, 82, 76, 54, 2, -25, ISO7816.INS_SEARCH_BINARY_A0, InterfaceC3877j.a.f7808P, InterfaceC3877j.a.f7810R, -98, -22, InterfaceC3877j.a.f7802J, FileViewProvider.FCP.FCPTAG_LCS, ISO7816.INS_WRITE_RECORD, InterfaceC3877j.a.f7832g0, InterfaceC3877j.a.f7809Q, 56, InterfaceC3877j.a.f7869z, InterfaceC3877j.a.f7833h, -9, -14, -50, -7, ASN1.TAG_ApplTemplate, 21, ISO7816.INS_SEARCH_BINARY_A1, SecureStorageProvider.INS_CREATE_SS_ENTRY, InterfaceC3877j.a.f7855s, 93, -92, -101, 52, 26, 85, InterfaceC3877j.a.f7853r, InterfaceC3877j.a.f7825d, 50, 48, -11, -116, -79, -29, 29, -10, ISO7816.INS_APPEND_RECORD, 46, -126, 102, -54, 96, -64, 41, 35, InterfaceC3877j.a.f7849p, 13, 83, 78, 111, -43, ISO7816.INS_PUT_DATA_DB, 55, 69, -34, -3, -114, InterfaceC3877j.a.f7824c0, 3, -1, 106, 114, InterfaceC3877j.a.f7858t0, 108, 91, ASN1.TAG_ApplPath, -115, 27, InterfaceC3877j.a.f7857t, InterfaceC3877j.a.f7823c, InterfaceC3877j.a.f7798F, ISO7816.INS_UPDATE_RECORD_DD, InterfaceC3877j.a.f7799G, Byte.MAX_VALUE, 17, -39, 92, 65, 31, 16, 90, InterfaceC3877j.a.f7813U, 10, -63, 49, -120, -91, -51, InterfaceC3877j.a.f7870z0, InterfaceC3877j.a.f7800H, 45, 116, -48, 18, InterfaceC3877j.a.f7793C, SecureStorageProvider.INS_DELETE_ALL_SS_ENTRIES, InterfaceC3877j.a.f7867y, -80, -119, InterfaceC3877j.a.f7856s0, -105, InterfaceC3877j.a.f7850p0, 12, -106, 119, InterfaceC3877j.a.f7794C0, 101, InterfaceC3877j.a.f7795D, -15, 9, -59, 110, -58, ISO7816.INS_GET_CHALLENGE, 24, InterfaceC3877j.a.f7822b0, InterfaceC3877j.a.f7792B0, -20, 58, ISO7816.INS_UPDATE_RECORD_DC, 77, ISO7816.INS_VERIFY_20, InterfaceC3877j.a.f7866x0, -18, 95, 62, -41, ISO7816.INS_GET_DATA_CB, 57, InterfaceC3877j.a.f7838j0};

    /* renamed from: b */
    public static final int[] f96404b = {-1548633402, 1453994832, 1736282519, -1301273892};

    /* renamed from: c */
    public static final int[] f96405c = {462357, 472066609, 943670861, 1415275113, 1886879365, -1936483679, -1464879427, -993275175, -521670923, -66909679, 404694573, 876298825, 1347903077, 1819507329, -2003855715, -1532251463, -1060647211, -589042959, -117504499, 337322537, 808926789, 1280531041, 1752135293, -2071227751, -1599623499, -1128019247, -656414995, -184876535, 269950501, 741554753, 1213159005, 1684763257};

    /* renamed from: b */
    public static String m103544b(String str) {
        return android.util.Base64.encodeToString(m103545c(str.getBytes(), 1), 2);
    }

    /* renamed from: a */
    public final byte m103546a(byte b11) {
        return f96403a[b11 & 255];
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:43)|44|(4:126|45|124|46)|(6:128|(2:(4:49|(1:51)|138|54)|137)(3:55|(4:57|(1:59)|140|60)|139)|61|(1:63)|120|66)|118|102|106|107) */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0212, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0213, code lost:
    
        r0.printStackTrace();
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m103545c(byte[] bArr, int i11) throws Exception {
        boolean z11;
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr2;
        byte[] byteArray;
        ByteArrayInputStream byteArrayInputStream;
        byte[] bArrM103552b = bArr;
        long[] jArr = new long[32];
        C25325j0 c25325j0 = new C25325j0();
        int[] iArr = new int[16];
        iArr[0] = 54;
        iArr[1] = 99;
        iArr[2] = 70;
        iArr[3] = 104;
        iArr[4] = 57;
        iArr[5] = 83;
        iArr[6] = 78;
        iArr[7] = 75;
        iArr[8] = 69;
        iArr[9] = 86;
        iArr[10] = 73;
        iArr[11] = 78;
        iArr[12] = 68;
        iArr[13] = 57;
        iArr[14] = 102;
        iArr[15] = 87;
        byte[] bArr3 = new byte[16];
        int i12 = 0;
        while (i12 < 16) {
            int i13 = i12 + 1;
            bArr3[i12] = (byte) iArr[i12];
            for (int i14 = i13; i14 < 16; i14++) {
                bArr3[i14] = (byte) ((iArr[i14] * 2) - 1);
            }
            i12 = i13;
        }
        for (int i15 = 0; i15 < 16; i15++) {
            byte b11 = bArr3[i15];
            iArr[i15] = iArr[i15] * b11;
            byte b12 = b11;
            bArr3[i15] = b12;
            byte b13 = (byte) (~b12);
            bArr3[i15] = b13;
            bArr3[i15] = (byte) (~b13);
        }
        String str = new String(bArr3);
        byte[] bArr4 = new byte[16];
        int[] iArr2 = new int[16];
        iArr2[0] = 85;
        iArr2[1] = 73;
        iArr2[2] = 83;
        iArr2[3] = 119;
        iArr2[4] = 68;
        iArr2[5] = 57;
        iArr2[6] = 102;
        iArr2[7] = 87;
        iArr2[8] = 54;
        iArr2[9] = 99;
        iArr2[10] = 70;
        iArr2[11] = 104;
        iArr2[12] = 57;
        iArr2[13] = 83;
        iArr2[14] = 78;
        iArr2[15] = 83;
        int i16 = 0;
        while (i16 < 16) {
            int i17 = i16 + 1;
            bArr4[i16] = (byte) iArr2[i16];
            for (int i18 = i17; i18 < 16; i18++) {
                bArr4[i18] = (byte) ((iArr2[i18] * 2) - 1);
            }
            i16 = i17;
        }
        for (int i19 = 0; i19 < 16; i19++) {
            byte b14 = bArr4[i19];
            iArr2[i19] = iArr2[i19] * b14;
            byte b15 = b14;
            bArr4[i19] = b15;
            byte b16 = (byte) (~b15);
            bArr4[i19] = b16;
            bArr4[i19] = (byte) (~b16);
        }
        String str2 = new String(bArr4);
        if (i11 == 0) {
            byte[] bytes = str.getBytes();
            if (bytes == null || bytes.length != 16) {
                throw new Exception("key error!");
            }
            c25325j0.m103550a(jArr, bytes);
            for (int i21 = 0; i21 < 16; i21++) {
                long j11 = jArr[i21];
                int i22 = 31 - i21;
                jArr[i21] = jArr[i22];
                jArr[i22] = j11;
            }
            z11 = false;
        } else {
            byte[] bytes2 = str.getBytes();
            if (bytes2 == null || bytes2.length != 16) {
                throw new Exception("key error!");
            }
            c25325j0.m103550a(jArr, bytes2);
            z11 = true;
        }
        byte[] bytes3 = str2.getBytes();
        if (bytes3 == null || bytes3.length != 16) {
            throw new Exception("iv error!");
        }
        if (bArrM103552b == null) {
            throw new Exception("input is null!");
        }
        if (z11) {
            bArrM103552b = c25325j0.m103552b(bArrM103552b, 1);
        }
        int length = bArrM103552b.length;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArrM103552b);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Exception unused) {
                bArr2 = null;
                byteArrayOutputStream = null;
            } catch (Throwable th3) {
                th2 = th3;
                byteArrayOutputStream = null;
            }
        } catch (Exception unused2) {
            bArr2 = null;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th2 = th4;
            byteArrayOutputStream = null;
        }
        try {
            if (z11) {
                while (length > 0) {
                    byte[] bArr5 = new byte[16];
                    byte[] bArr6 = new byte[16];
                    byte[] bArr7 = new byte[16];
                    byteArrayInputStream.read(bArr5);
                    for (int i23 = 0; i23 < 16; i23++) {
                        bArr6[i23] = (byte) (bArr5[i23] ^ bytes3[i23]);
                    }
                    c25325j0.m103551a(jArr, bArr6, bArr7);
                    System.arraycopy(bArr7, 0, bytes3, 0, 16);
                    byteArrayOutputStream.write(bArr7);
                    length -= 16;
                }
            } else {
                byte[] bArr8 = new byte[16];
                while (length > 0) {
                    byte[] bArr9 = new byte[16];
                    byte[] bArr10 = new byte[16];
                    byte[] bArr11 = new byte[16];
                    byteArrayInputStream.read(bArr9);
                    System.arraycopy(bArr9, 0, bArr8, 0, 16);
                    c25325j0.m103551a(jArr, bArr9, bArr10);
                    for (int i24 = 0; i24 < 16; i24++) {
                        bArr11[i24] = (byte) (bArr10[i24] ^ bytes3[i24]);
                    }
                    System.arraycopy(bArr8, 0, bytes3, 0, 16);
                    byteArrayOutputStream.write(bArr11);
                    length -= 16;
                }
            }
            byteArray = byteArrayOutputStream.toByteArray();
            if (!z11) {
                byteArray = c25325j0.m103552b(byteArray, 0);
            }
            try {
                byteArrayInputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        } catch (Exception unused3) {
            bArr2 = null;
            byteArrayInputStream2 = byteArrayInputStream;
            if (byteArrayInputStream2 != null) {
                try {
                    byteArrayInputStream2.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
            if (byteArrayOutputStream == null) {
                return bArr2;
            }
            byteArray = bArr2;
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th5) {
            th2 = th5;
            byteArrayInputStream2 = byteArrayInputStream;
            if (byteArrayInputStream2 != null) {
                try {
                    byteArrayInputStream2.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            if (byteArrayOutputStream == null) {
                throw th2;
            }
            try {
                byteArrayOutputStream.close();
                throw th2;
            } catch (IOException e14) {
                e14.printStackTrace();
                throw th2;
            }
        }
        byteArrayOutputStream.close();
        return byteArray;
    }

    /* renamed from: a */
    public final long m103547a(long j11, int i11) {
        return (j11 >> (32 - i11)) | (j11 << i11);
    }

    /* renamed from: b */
    public final byte[] m103552b(byte[] bArr, int i11) {
        if (bArr == null) {
            return null;
        }
        if (i11 != 1) {
            int i12 = bArr[bArr.length - 1];
            byte[] bArr2 = new byte[bArr.length - i12];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length - i12);
            return bArr2;
        }
        int length = 16 - (bArr.length % 16);
        byte[] bArr3 = new byte[bArr.length + length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        for (int i13 = 0; i13 < length; i13++) {
            bArr3[bArr.length + i13] = (byte) length;
        }
        return bArr3;
    }

    /* renamed from: a */
    public final long m103548a(byte[] bArr, int i11) {
        return (bArr[i11 + 3] & 255 & 4294967295L) | ((bArr[i11] & 255) << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8);
    }

    /* renamed from: a */
    public static String m103543a(String str) {
        return new String(m103545c(android.util.Base64.decode(str, 2), 0));
    }

    /* renamed from: a */
    public final void m103549a(long j11, byte[] bArr, int i11) {
        bArr[i11] = (byte) ((j11 >> 24) & 255);
        bArr[i11 + 1] = (byte) ((j11 >> 16) & 255);
        bArr[i11 + 2] = (byte) ((j11 >> 8) & 255);
        bArr[i11 + 3] = (byte) (j11 & 255);
    }

    /* renamed from: a */
    public final void m103551a(long[] jArr, byte[] bArr, byte[] bArr2) {
        long[] jArr2 = new long[36];
        jArr2[0] = m103548a(bArr, 0);
        jArr2[1] = m103548a(bArr, 4);
        jArr2[2] = m103548a(bArr, 8);
        jArr2[3] = m103548a(bArr, 12);
        int i11 = 0;
        while (i11 < 32) {
            long j11 = jArr2[i11];
            int i12 = i11 + 1;
            long j12 = ((jArr2[i12] ^ jArr2[i11 + 2]) ^ jArr2[i11 + 3]) ^ jArr[i11];
            byte[] bArr3 = new byte[4];
            m103549a(j12, bArr3, 0);
            long jM103548a = m103548a(new byte[]{m103546a(bArr3[0]), m103546a(bArr3[1]), m103546a(bArr3[2]), m103546a(bArr3[3])}, 0);
            jArr2[i11 + 4] = ((((jM103548a ^ m103547a(jM103548a, 2)) ^ m103547a(jM103548a, 10)) ^ m103547a(jM103548a, 18)) ^ m103547a(jM103548a, 24)) ^ j11;
            i11 = i12;
        }
        m103549a(jArr2[35], bArr2, 0);
        m103549a(jArr2[34], bArr2, 4);
        m103549a(jArr2[33], bArr2, 8);
        m103549a(jArr2[32], bArr2, 12);
    }

    /* renamed from: a */
    public final void m103550a(long[] jArr, byte[] bArr) {
        long[] jArr2 = new long[36];
        char c11 = 1;
        long[] jArr3 = {m103548a(bArr, 0), m103548a(bArr, 4), m103548a(bArr, 8), m103548a(bArr, 12)};
        long j11 = jArr3[0];
        int[] iArr = f96404b;
        jArr2[0] = j11 ^ iArr[0];
        jArr2[1] = jArr3[1] ^ iArr[1];
        jArr2[2] = jArr3[2] ^ iArr[2];
        jArr2[3] = jArr3[3] ^ iArr[3];
        int i11 = 0;
        while (i11 < 32) {
            long j12 = jArr2[i11];
            int i12 = i11 + 1;
            byte[] bArr2 = new byte[4];
            m103549a(((jArr2[i12] ^ jArr2[i11 + 2]) ^ jArr2[i11 + 3]) ^ f96405c[i11], bArr2, 0);
            long jM103548a = m103548a(new byte[]{m103546a(bArr2[0]), m103546a(bArr2[c11]), m103546a(bArr2[2]), m103546a(bArr2[3])}, 0);
            long jM103547a = j12 ^ (m103547a(jM103548a, 23) ^ (m103547a(jM103548a, 13) ^ jM103548a));
            jArr2[i11 + 4] = jM103547a;
            jArr[i11] = jM103547a;
            i11 = i12;
            c11 = 1;
        }
    }
}
