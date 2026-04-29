package com.xiaomi.push;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32057h {

    /* renamed from: a */
    private static final byte[] f123389a = {100, CommPackage.ETB, 84, 114, InterfaceC3877j.a.f7838j0, 0, 4, ASN1.TAG_ApplTemplate, 73, ASN1.TAG_ApplTemplate, 2, 52, 84, 102, 18, ISO7816.INS_VERIFY_20};

    /* renamed from: a */
    public static byte[] m130122a(byte[] bArr, byte[] bArr2) {
        return m130121a(bArr, 2).doFinal(bArr2);
    }

    /* renamed from: b */
    public static byte[] m130123b(byte[] bArr, byte[] bArr2) {
        return m130121a(bArr, 1).doFinal(bArr2);
    }

    /* renamed from: a */
    private static Cipher m130121a(byte[] bArr, int i11) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, C37811a.f139583c);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(f123389a);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(i11, secretKeySpec, ivParameterSpec);
        return cipher;
    }
}
