package com.unicom.online.account.kernel;

import com.networkbench.agent.impl.util.p427a.C29674h;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.unicom.online.account.kernel.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31560v {
    /* renamed from: a */
    public static byte[] m127493a(byte[] bArr, byte[] bArr2, byte[] bArr3, int i11) throws NoSuchPaddingException, NoSuchAlgorithmException, C31561w, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (bArr == null || bArr.length != 16) {
            throw new C31561w(EnumC31555q.E10410);
        }
        if (bArr3 == null) {
            throw new C31561w(EnumC31555q.E10400);
        }
        if (bArr2 == null) {
            throw new C31561w(EnumC31555q.E10411);
        }
        int length = bArr3.length;
        if (i11 == 1) {
            if (length <= 0) {
                throw new C31561w(EnumC31555q.E10408);
            }
        } else if (length <= 0 || bArr3.length % 16 != 0) {
            throw new C31561w(EnumC31555q.E10409);
        }
        if (bArr2.length != 16) {
            throw new C31561w(EnumC31555q.E10411);
        }
        new SecretKeySpec(bArr, "SM4");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
        try {
            Cipher cipher = Cipher.getInstance(C29674h.f112115d, "BC");
            cipher.init(i11, new SecretKeySpec(bArr, "SM4"), ivParameterSpec);
            return cipher.doFinal(bArr3);
        } catch (Exception e11) {
            if (i11 == 1) {
                throw new C31561w(EnumC31555q.E10204, e11);
            }
            throw new C31561w(EnumC31555q.E10205, e11);
        }
    }
}
