package com.xiaomi.push.service;

import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.av */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32168av {

    /* renamed from: a */
    private static RSAPublicKey f124072a;

    /* renamed from: a */
    private static final byte[] f124073a;

    /* renamed from: a */
    public static String m130894a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, f124072a);
            return Base64.encodeToString(m130895a(cipher, 1, str.getBytes("UTF-8"), f124072a.getModulus().bitLength()), 2);
        } catch (Throwable unused) {
            return null;
        }
    }

    static {
        byte[] bArr = {48, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, -97, 48, 13, 6, 9, 42, ISO7816.INS_GENERAL_AUTHENTICATE_86, InterfaceC3877j.a.f7838j0, ISO7816.INS_GENERAL_AUTHENTICATE_86, -9, 13, 1, 1, 1, 5, 0, 3, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, -115, 0, 48, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, -119, 2, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, 0, InterfaceC3877j.a.f7825d, -38, -114, 26, InterfaceC3877j.a.f7793C, 78, 16, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, InterfaceC3877j.a.f7839k, 113, ISO7816.INS_APPEND_RECORD, ISO7816.INS_CHANGE_REF_DATA, 85, -3, -43, InterfaceC3877j.a.f7870z0, kotlin.p721io.encoding.Base64.f133528k, -98, 4, InterfaceC3877j.a.f7822b0, 67, 19, InterfaceC3877j.a.f7839k, InterfaceC3877j.a.f7791B, -5, InterfaceC3877j.a.f7841l, ISO7816.INS_CHANGE_REF_DATA, ISO7816.INS_RESET_RETRY_CTR, SecureStorageProvider.INS_DELETE_ALL_SS_ENTRIES, 59, -123, InterfaceC3877j.a.f7838j0, InterfaceC3877j.a.f7791B, -48, 49, 13, 16, 50, SecureStorageProvider.INS_DELETE_ALL_SS_ENTRIES, InterfaceC3877j.a.f7855s, 18, SecureStorageProvider.INS_DELETE_SS_ENTRY, 84, 0, -41, 16, 69, -39, 7, 82, 56, ASN1.TAG_ApplIdentifier, ISO7816.INS_PUT_DATA_DB, 40, 85, 107, 98, ISO7816.INS_VERIFY_21, InterfaceC3877j.a.f7870z0, -34, -49, 111, -11, 49, 28, 117, InterfaceC3877j.a.f7789A, 114, ISO7816.INS_GENERAL_AUTHENTICATE_86, -29, InterfaceC3877j.a.f7851q, 82, 22, ISO7816.INS_GENERAL_AUTHENTICATE_86, 42, InterfaceC3877j.a.f7813U, -79, 18, -116, ISO7816.INS_UPDATE_BINARY_D6, 101, InterfaceC3877j.a.f7797E, ISO7816.INS_RESET_RETRY_CTR, 11, 62, -49, -3, -22, -2, 66, 90, -116, InterfaceC3877j.a.f7869z, -99, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, InterfaceC3877j.a.f7866x0, 69, 10, InterfaceC3877j.a.f7857t, InterfaceC3877j.a.f7809Q, 89, -23, ISO7816.INS_UPDATE_RECORD_DC, InterfaceC3877j.a.f7808P, InterfaceC3877j.a.f7857t, 67, -114, 10, ASN1.TAG_ApplIdentifier, 100, 29, InterfaceC3877j.a.f7824c0, -24, 110, InterfaceC3877j.a.f7801I, -7, 87, 16, FileViewProvider.FCP.FCPTAG_FILE_ID, -91, -43, -103, 67, -20, 41, 117, ISO7816.INS_PUT_DATA_DB, -11, 2, 3, 1, 0, 1};
        f124073a = bArr;
        try {
            f124072a = (RSAPublicKey) KeyFactory.getInstance(C32950d.f126955a).generatePublic(new X509EncodedKeySpec(bArr));
        } catch (Throwable unused) {
            AbstractC31818b.m128241d("rsa key pair init failure!!!");
        }
    }

    /* renamed from: a */
    private static byte[] m130895a(Cipher cipher, int i11, byte[] bArr, int i12) throws BadPaddingException, IllegalBlockSizeException {
        int i13;
        byte[] bArrDoFinal;
        if (cipher == null || bArr == null) {
            return null;
        }
        if (i11 == 2) {
            i13 = i12 / 8;
        } else {
            i13 = (i12 / 8) - 11;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i14 = 0;
            int i15 = 0;
            while (bArr.length > i14) {
                if (bArr.length - i14 > i13) {
                    bArrDoFinal = cipher.doFinal(bArr, i14, i13);
                } else {
                    bArrDoFinal = cipher.doFinal(bArr, i14, bArr.length - i14);
                }
                byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                i15++;
                i14 = i15 * i13;
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }
}
