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
/* renamed from: f9.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5866m implements InterfaceC5859f {

    /* renamed from: a */
    public PrivateKey f18457a;

    /* renamed from: b */
    public PublicKey f18458b;

    public C5866m(@NonNull PrivateKey privateKey) {
        this.f18457a = privateKey;
    }

    @Override // p210f9.InterfaceC5859f
    @NonNull
    /* renamed from: a */
    public Plaintext mo19717a(@NonNull Ciphertext ciphertext) throws Exception {
        Cipher cipher = Cipher.getInstance(C5836d.f18331a);
        Key key = this.f18457a;
        if (key == null) {
            key = this.f18458b;
        }
        cipher.init(2, key);
        return new Plaintext(cipher.doFinal(ciphertext.getBytes()));
    }

    public C5866m(@NonNull PublicKey publicKey) {
        this.f18458b = publicKey;
    }
}
