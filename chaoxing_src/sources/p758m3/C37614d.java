package p758m3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.security.MessageDigest;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C37614d<T> {

    /* renamed from: e */
    public static final b<Object> f138638e = new a();

    /* renamed from: a */
    public final T f138639a;

    /* renamed from: b */
    public final b<T> f138640b;

    /* renamed from: c */
    public final String f138641c;

    /* renamed from: d */
    public volatile byte[] f138642d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m3.d$b */
    public interface b<T> {
        /* renamed from: a */
        void mo17956a(@NonNull byte[] bArr, @NonNull T t11, @NonNull MessageDigest messageDigest);
    }

    @NonNull
    /* renamed from: a */
    public static <T> C37614d<T> m154608a(@NonNull String str, @Nullable T t11, @NonNull b<T> bVar) {
        return new C37614d<>(str, t11, bVar);
    }

    @NonNull
    /* renamed from: b */
    public static <T> C37614d<T> m154609b(@NonNull String str, @NonNull b<T> bVar) {
        return new C37614d<>(str, null, bVar);
    }

    @NonNull
    /* renamed from: c */
    public static <T> b<T> m154610c() {
        return (b<T>) f138638e;
    }

    @NonNull
    /* renamed from: f */
    public static <T> C37614d<T> m154611f(@NonNull String str) {
        return new C37614d<>(str, null, m154610c());
    }

    @NonNull
    /* renamed from: g */
    public static <T> C37614d<T> m154612g(@NonNull String str, @NonNull T t11) {
        return new C37614d<>(str, t11, m154610c());
    }

    @Nullable
    /* renamed from: d */
    public T m154613d() {
        return this.f138639a;
    }

    @NonNull
    /* renamed from: e */
    public final byte[] m154614e() {
        if (this.f138642d == null) {
            this.f138642d = this.f138641c.getBytes(InterfaceC37612b.f138636b);
        }
        return this.f138642d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C37614d) {
            return this.f138641c.equals(((C37614d) obj).f138641c);
        }
        return false;
    }

    /* renamed from: h */
    public void m154615h(@NonNull T t11, @NonNull MessageDigest messageDigest) {
        this.f138640b.mo17956a(m154614e(), t11, messageDigest);
    }

    public int hashCode() {
        return this.f138641c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f138641c + "'}";
    }

    public C37614d(@NonNull String str, @Nullable T t11, @NonNull b<T> bVar) {
        this.f138641c = C3114l.m5080b(str);
        this.f138639a = t11;
        this.f138640b = (b) C3114l.m5082d(bVar);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m3.d$a */
    public class a implements b<Object> {
        @Override // p758m3.C37614d.b
        /* renamed from: a */
        public void mo17956a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }
}
