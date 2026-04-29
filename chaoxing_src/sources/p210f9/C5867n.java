package p210f9;

import androidx.annotation.NonNull;
import com.chaoxing.android.crypto.Ciphertext;
import com.chaoxing.android.crypto.Plaintext;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.Cipher;
import p203f2.C5836d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5867n implements InterfaceC5864k {

    /* renamed from: a */
    public PublicKey f18459a;

    /* renamed from: b */
    public PrivateKey f18460b;

    public C5867n(@NonNull PublicKey publicKey) {
        this.f18459a = publicKey;
    }

    @Override // p210f9.InterfaceC5864k
    @NonNull
    /* renamed from: a */
    public Ciphertext mo19718a(@NonNull Plaintext plaintext) throws Exception {
        Cipher cipher = Cipher.getInstance(C5836d.f18331a);
        Key key = this.f18459a;
        if (key == null) {
            key = this.f18460b;
        }
        cipher.init(1, key);
        return new Ciphertext(cipher.doFinal(plaintext.getBytes()));
    }

    public C5867n(@NonNull PrivateKey privateKey) {
        this.f18460b = privateKey;
    }
}
