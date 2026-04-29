package p275m3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.security.MessageDigest;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6225d<T> {

    /* renamed from: e */
    public static final b<Object> f19141e = new a();

    /* renamed from: a */
    public final T f19142a;

    /* renamed from: b */
    public final b<T> f19143b;

    /* renamed from: c */
    public final String f19144c;

    /* renamed from: d */
    public volatile byte[] f19145d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m3.d$b */
    public interface b<T> {
        /* renamed from: a */
        void mo14686a(@NonNull byte[] bArr, @NonNull T t9, @NonNull MessageDigest messageDigest);
    }

    @NonNull
    /* renamed from: a */
    public static <T> C6225d<T> m20699a(@NonNull String str, @Nullable T t9, @NonNull b<T> bVar) {
        return new C6225d<>(str, t9, bVar);
    }

    @NonNull
    /* renamed from: b */
    public static <T> C6225d<T> m20700b(@NonNull String str, @NonNull b<T> bVar) {
        return new C6225d<>(str, null, bVar);
    }

    @NonNull
    /* renamed from: c */
    public static <T> b<T> m20701c() {
        return (b<T>) f19141e;
    }

    @NonNull
    /* renamed from: f */
    public static <T> C6225d<T> m20702f(@NonNull String str) {
        return new C6225d<>(str, null, m20701c());
    }

    @NonNull
    /* renamed from: g */
    public static <T> C6225d<T> m20703g(@NonNull String str, @NonNull T t9) {
        return new C6225d<>(str, t9, m20701c());
    }

    @Nullable
    /* renamed from: d */
    public T m20704d() {
        return this.f19142a;
    }

    @NonNull
    /* renamed from: e */
    public final byte[] m20705e() {
        if (this.f19145d == null) {
            this.f19145d = this.f19144c.getBytes(InterfaceC6223b.f19139b);
        }
        return this.f19145d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6225d) {
            return this.f19144c.equals(((C6225d) obj).f19144c);
        }
        return false;
    }

    /* renamed from: h */
    public void m20706h(@NonNull T t9, @NonNull MessageDigest messageDigest) {
        this.f19143b.mo14686a(m20705e(), t9, messageDigest);
    }

    public int hashCode() {
        return this.f19144c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f19144c + "'}";
    }

    public C6225d(@NonNull String str, @Nullable T t9, @NonNull b<T> bVar) {
        this.f19144c = C2669l.m2149b(str);
        this.f19142a = t9;
        this.f19143b = (b) C2669l.m2151d(bVar);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m3.d$a */
    public class a implements b<Object> {
        @Override // p275m3.C6225d.b
        /* renamed from: a */
        public void mo14686a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }
}
