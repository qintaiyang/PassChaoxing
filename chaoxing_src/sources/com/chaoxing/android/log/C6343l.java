package com.chaoxing.android.log;

import androidx.annotation.NonNull;
import com.chaoxing.android.log.LogCipher;
import java.security.PublicKey;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.log.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6343l implements LogCipher.InterfaceC6325a {

    /* renamed from: a */
    public byte[] f19542a;

    @NonNull
    /* renamed from: b */
    public static LogCipher.Ciphertext m22975b(@NonNull byte[] bArr, @NonNull LogCipher.Plaintext plaintext) throws Exception {
        Cipher cipher = Cipher.getInstance(C37811a.f139584d);
        cipher.init(1, new SecretKeySpec(bArr, C37811a.f139583c));
        return new LogCipher.Ciphertext(cipher.doFinal(plaintext.getBytes()));
    }

    @NonNull
    /* renamed from: c */
    public static LogCipher.Ciphertext m22976c(@NonNull PublicKey publicKey, @NonNull LogCipher.Plaintext plaintext) throws Exception {
        Cipher cipher = Cipher.getInstance(C32950d.f126955a);
        cipher.init(1, publicKey);
        return new LogCipher.Ciphertext(cipher.doFinal(plaintext.getBytes()));
    }

    @Override // com.chaoxing.android.log.LogCipher.InterfaceC6325a
    @NonNull
    /* renamed from: a */
    public LogCipher.Ciphertext mo22898a(@NonNull LogCipher.Plaintext plaintext) throws Exception {
        return m22975b(this.f19542a, plaintext);
    }

    public C6343l(byte[] bArr) {
        this.f19542a = bArr;
    }
}
