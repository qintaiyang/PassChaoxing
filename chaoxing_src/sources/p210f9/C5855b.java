package p210f9;

import androidx.annotation.NonNull;
import com.chaoxing.android.crypto.Ciphertext;
import com.chaoxing.android.crypto.Plaintext;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5855b implements InterfaceC5864k {

    /* renamed from: a */
    public byte[] f18445a;

    @Override // p210f9.InterfaceC5864k
    @NonNull
    /* renamed from: a */
    public Ciphertext mo19718a(@NonNull Plaintext plaintext) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(1, new SecretKeySpec(this.f18445a, "AES"));
        return new Ciphertext(cipher.doFinal(plaintext.getBytes()));
    }

    public C5855b(@NonNull byte[] key) {
        this.f18445a = key;
    }
}
