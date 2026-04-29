package p275m3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6226e implements InterfaceC6223b {

    /* renamed from: c */
    public final ArrayMap<C6225d<?>, Object> f19146c = new CachedHashCodeArrayMap();

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        for (int i9 = 0; i9 < this.f19146c.size(); i9++) {
            m20707f(this.f19146c.keyAt(i9), this.f19146c.valueAt(i9), messageDigest);
        }
    }

    @Nullable
    /* renamed from: c */
    public <T> T m20708c(@NonNull C6225d<T> c6225d) {
        return this.f19146c.containsKey(c6225d) ? (T) this.f19146c.get(c6225d) : c6225d.m20704d();
    }

    /* renamed from: d */
    public void m20709d(@NonNull C6226e c6226e) {
        this.f19146c.putAll((SimpleArrayMap<? extends C6225d<?>, ? extends Object>) c6226e.f19146c);
    }

    @NonNull
    /* renamed from: e */
    public <T> C6226e m20710e(@NonNull C6225d<T> c6225d, @NonNull T t9) {
        this.f19146c.put(c6225d, t9);
        return this;
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (obj instanceof C6226e) {
            return this.f19146c.equals(((C6226e) obj).f19146c);
        }
        return false;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        return this.f19146c.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f19146c + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static <T> void m20707f(@NonNull C6225d<T> c6225d, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        c6225d.m20706h(obj, messageDigest);
    }
}
