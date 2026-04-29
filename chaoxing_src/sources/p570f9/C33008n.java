package p570f9;

import androidx.annotation.NonNull;
import com.chaoxing.android.crypto.Ciphertext;
import com.chaoxing.android.crypto.Plaintext;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.Cipher;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33008n implements InterfaceC33005k {

    /* renamed from: a */
    public PublicKey f127142a;

    /* renamed from: b */
    public PrivateKey f127143b;

    public C33008n(@NonNull PublicKey publicKey) {
        this.f127142a = publicKey;
    }

    @Override // p570f9.InterfaceC33005k
    @NonNull
    /* renamed from: a */
    public Ciphertext mo134099a(@NonNull Plaintext plaintext) throws Exception {
        Cipher cipher = Cipher.getInstance(C32950d.f126955a);
        Key key = this.f127142a;
        if (key == null) {
            key = this.f127143b;
        }
        cipher.init(1, key);
        return new Ciphertext(cipher.doFinal(plaintext.getBytes()));
    }

    public C33008n(@NonNull PrivateKey privateKey) {
        this.f127143b = privateKey;
    }
}
