package p210f9;

import androidx.annotation.NonNull;
import com.chaoxing.android.crypto.Ciphertext;
import com.chaoxing.android.crypto.Plaintext;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5862i implements InterfaceC5864k {

    /* renamed from: a */
    public byte[] f18449a;

    /* renamed from: b */
    public byte[] f18450b;

    @Override // p210f9.InterfaceC5864k
    @NonNull
    /* renamed from: a */
    public Ciphertext mo19718a(@NonNull Plaintext plaintext) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f18449a, "DES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f18450b);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, ivParameterSpec);
        return new Ciphertext(cipher.doFinal(plaintext.getBytes()));
    }

    public C5862i(@NonNull byte[] key, @NonNull byte[] iv) {
        this.f18449a = key;
        this.f18450b = iv;
    }
}
