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
/* renamed from: f9.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33007m implements InterfaceC33000f {

    /* renamed from: a */
    public PrivateKey f127140a;

    /* renamed from: b */
    public PublicKey f127141b;

    public C33007m(@NonNull PrivateKey privateKey) {
        this.f127140a = privateKey;
    }

    @Override // p570f9.InterfaceC33000f
    @NonNull
    /* renamed from: a */
    public Plaintext mo134098a(@NonNull Ciphertext ciphertext) throws Exception {
        Cipher cipher = Cipher.getInstance(C32950d.f126955a);
        Key key = this.f127140a;
        if (key == null) {
            key = this.f127141b;
        }
        cipher.init(2, key);
        return new Plaintext(cipher.doFinal(ciphertext.getBytes()));
    }

    public C33007m(@NonNull PublicKey publicKey) {
        this.f127141b = publicKey;
    }
}
