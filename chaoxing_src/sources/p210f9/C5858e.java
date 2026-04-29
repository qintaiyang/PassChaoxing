package p210f9;

import androidx.annotation.NonNull;
import java.security.PrivateKey;
import java.security.PublicKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5858e {
    @NonNull
    /* renamed from: a */
    public static InterfaceC5859f m19721a(@NonNull byte[] key) {
        return new C5854a(key);
    }

    @NonNull
    /* renamed from: b */
    public static InterfaceC5864k m19722b(@NonNull byte[] key) {
        return new C5855b(key);
    }

    @NonNull
    /* renamed from: c */
    public static InterfaceC5859f m19723c(@NonNull byte[] key) {
        return new C5861h(key);
    }

    @NonNull
    /* renamed from: d */
    public static InterfaceC5859f m19724d(@NonNull byte[] key, @NonNull byte[] iv) {
        return new C5860g(key, iv);
    }

    @NonNull
    /* renamed from: e */
    public static InterfaceC5864k m19725e(@NonNull byte[] key) {
        return new C5863j(key);
    }

    @NonNull
    /* renamed from: f */
    public static InterfaceC5864k m19726f(@NonNull byte[] key, @NonNull byte[] iv) {
        return new C5862i(key, iv);
    }

    @NonNull
    /* renamed from: g */
    public static InterfaceC5859f m19727g(@NonNull C5868o privateKey) {
        return new C5866m(privateKey.f18461a);
    }

    @NonNull
    /* renamed from: h */
    public static InterfaceC5859f m19728h(@NonNull C5869p publicKey) {
        return new C5866m(publicKey.f18462a);
    }

    @NonNull
    /* renamed from: i */
    public static InterfaceC5864k m19729i(@NonNull C5868o privateKey) {
        return new C5867n(privateKey.f18461a);
    }

    @NonNull
    /* renamed from: j */
    public static InterfaceC5864k m19730j(@NonNull C5869p publicKey) {
        return new C5867n(publicKey.f18462a);
    }

    @NonNull
    /* renamed from: k */
    public static C5870q m19731k(@NonNull PublicKey publicKey) {
        return new C5870q(publicKey);
    }

    @NonNull
    /* renamed from: l */
    public static C5871r m19732l(@NonNull PrivateKey privateKey) {
        return new C5871r(privateKey);
    }
}
