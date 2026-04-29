package p758m3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m3.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C37615e implements InterfaceC37612b {

    /* renamed from: c */
    public final ArrayMap<C37614d<?>, Object> f138643c = new CachedHashCodeArrayMap();

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        for (int i11 = 0; i11 < this.f138643c.size(); i11++) {
            m154616f(this.f138643c.keyAt(i11), this.f138643c.valueAt(i11), messageDigest);
        }
    }

    @Nullable
    /* renamed from: c */
    public <T> T m154617c(@NonNull C37614d<T> c37614d) {
        return this.f138643c.containsKey(c37614d) ? (T) this.f138643c.get(c37614d) : c37614d.m154613d();
    }

    /* renamed from: d */
    public void m154618d(@NonNull C37615e c37615e) {
        this.f138643c.putAll((SimpleArrayMap<? extends C37614d<?>, ? extends Object>) c37615e.f138643c);
    }

    @NonNull
    /* renamed from: e */
    public <T> C37615e m154619e(@NonNull C37614d<T> c37614d, @NonNull T t11) {
        this.f138643c.put(c37614d, t11);
        return this;
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (obj instanceof C37615e) {
            return this.f138643c.equals(((C37615e) obj).f138643c);
        }
        return false;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        return this.f138643c.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f138643c + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static <T> void m154616f(@NonNull C37614d<T> c37614d, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        c37614d.m154615h(obj, messageDigest);
    }
}
