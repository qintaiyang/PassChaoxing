package p210f9;

import androidx.annotation.NonNull;
import com.chaoxing.android.crypto.Ciphertext;
import com.chaoxing.android.crypto.Plaintext;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5860g implements InterfaceC5859f {

    /* renamed from: a */
    public byte[] f18446a;

    /* renamed from: b */
    public byte[] f18447b;

    @Override // p210f9.InterfaceC5859f
    @NonNull
    /* renamed from: a */
    public Plaintext mo19717a(@NonNull Ciphertext ciphertext) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f18446a, "DES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f18447b);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return new Plaintext(cipher.doFinal(ciphertext.getBytes()));
    }

    public C5860g(@NonNull byte[] key, @NonNull byte[] iv) {
        this.f18446a = key;
        this.f18447b = iv;
    }
}
