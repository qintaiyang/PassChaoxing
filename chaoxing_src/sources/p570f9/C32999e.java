package p570f9;

import androidx.annotation.NonNull;
import java.security.PrivateKey;
import java.security.PublicKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32999e {
    @NonNull
    /* renamed from: a */
    public static InterfaceC33000f m134102a(@NonNull byte[] key) {
        return new C32995a(key);
    }

    @NonNull
    /* renamed from: b */
    public static InterfaceC33005k m134103b(@NonNull byte[] key) {
        return new C32996b(key);
    }

    @NonNull
    /* renamed from: c */
    public static InterfaceC33000f m134104c(@NonNull byte[] key) {
        return new C33002h(key);
    }

    @NonNull
    /* renamed from: d */
    public static InterfaceC33000f m134105d(@NonNull byte[] key, @NonNull byte[] iv2) {
        return new C33001g(key, iv2);
    }

    @NonNull
    /* renamed from: e */
    public static InterfaceC33005k m134106e(@NonNull byte[] key) {
        return new C33004j(key);
    }

    @NonNull
    /* renamed from: f */
    public static InterfaceC33005k m134107f(@NonNull byte[] key, @NonNull byte[] iv2) {
        return new C33003i(key, iv2);
    }

    @NonNull
    /* renamed from: g */
    public static InterfaceC33000f m134108g(@NonNull C33009o privateKey) {
        return new C33007m(privateKey.f127144a);
    }

    @NonNull
    /* renamed from: h */
    public static InterfaceC33000f m134109h(@NonNull C33010p publicKey) {
        return new C33007m(publicKey.f127145a);
    }

    @NonNull
    /* renamed from: i */
    public static InterfaceC33005k m134110i(@NonNull C33009o privateKey) {
        return new C33008n(privateKey.f127144a);
    }

    @NonNull
    /* renamed from: j */
    public static InterfaceC33005k m134111j(@NonNull C33010p publicKey) {
        return new C33008n(publicKey.f127145a);
    }

    @NonNull
    /* renamed from: k */
    public static C33011q m134112k(@NonNull PublicKey publicKey) {
        return new C33011q(publicKey);
    }

    @NonNull
    /* renamed from: l */
    public static C33012r m134113l(@NonNull PrivateKey privateKey) {
        return new C33012r(privateKey);
    }
}
