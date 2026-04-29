package p570f9;

import androidx.annotation.NonNull;
import com.chaoxing.android.crypto.Ciphertext;
import com.chaoxing.android.crypto.Plaintext;
import com.chaoxing.mobile.chat.util.C10021j;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33002h implements InterfaceC33000f {

    /* renamed from: a */
    public byte[] f127131a;

    @Override // p570f9.InterfaceC33000f
    @NonNull
    /* renamed from: a */
    public Plaintext mo134098a(@NonNull Ciphertext ciphertext) throws Exception {
        SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance(C10021j.f33519d).generateSecret(new DESKeySpec(this.f127131a));
        Cipher cipher = Cipher.getInstance(C10021j.f33519d);
        cipher.init(2, secretKeyGenerateSecret);
        return new Plaintext(cipher.doFinal(ciphertext.getBytes()));
    }

    public C33002h(@NonNull byte[] key) {
        this.f127131a = key;
    }
}
