package p570f9;

import androidx.annotation.NonNull;
import com.chaoxing.android.crypto.Ciphertext;
import com.chaoxing.android.crypto.Plaintext;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32995a implements InterfaceC33000f {

    /* renamed from: a */
    public byte[] f127127a;

    @Override // p570f9.InterfaceC33000f
    @NonNull
    /* renamed from: a */
    public Plaintext mo134098a(@NonNull Ciphertext ciphertext) throws Exception {
        Cipher cipher = Cipher.getInstance(C37811a.f139584d);
        cipher.init(2, new SecretKeySpec(this.f127127a, C37811a.f139583c));
        return new Plaintext(cipher.doFinal(ciphertext.getBytes()));
    }

    public C32995a(@NonNull byte[] key) {
        this.f127127a = key;
    }
}
