package p210f9;

import androidx.annotation.NonNull;
import com.chaoxing.android.crypto.Ciphertext;
import com.chaoxing.android.crypto.Plaintext;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5861h implements InterfaceC5859f {

    /* renamed from: a */
    public byte[] f18448a;

    @Override // p210f9.InterfaceC5859f
    @NonNull
    /* renamed from: a */
    public Plaintext mo19717a(@NonNull Ciphertext ciphertext) throws Exception {
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(this.f18448a));
        Cipher cipher = Cipher.getInstance("DES");
        cipher.init(2, secretKeyGenerateSecret);
        return new Plaintext(cipher.doFinal(ciphertext.getBytes()));
    }

    public C5861h(@NonNull byte[] key) {
        this.f18448a = key;
    }
}
