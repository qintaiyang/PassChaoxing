package p218g6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5910b<T> {

    /* renamed from: a */
    public final String f18525a;

    @NonNull
    /* renamed from: e */
    public static <T> C5910b<T> m19912e(@NonNull Class<T> type, @NonNull String name) {
        return new C5910b<>(name);
    }

    @NonNull
    /* renamed from: f */
    public static <T> C5910b<T> m19913f(@NonNull String name) {
        return new C5910b<>(name);
    }

    @NonNull
    /* renamed from: d */
    public String m19917d() {
        return this.f18525a;
    }

    public boolean equals(Object o9) {
        if (this == o9) {
            return true;
        }
        if (o9 == null || getClass() != o9.getClass()) {
            return false;
        }
        return this.f18525a.equals(((C5910b) o9).f18525a);
    }

    public int hashCode() {
        return this.f18525a.hashCode();
    }

    public C5910b(@NonNull String name) {
        this.f18525a = name;
    }

    /* renamed from: a */
    public void m19914a(@NonNull InterfaceC5911c props) {
        props.mo19910e(this);
    }

    @Nullable
    /* renamed from: b */
    public T m19915b(@NonNull InterfaceC5911c interfaceC5911c) {
        return (T) interfaceC5911c.mo19908c(this);
    }

    @NonNull
    /* renamed from: c */
    public T m19916c(@NonNull InterfaceC5911c interfaceC5911c, @NonNull T t9) {
        return (T) interfaceC5911c.mo19907b(this, t9);
    }

    @NonNull
    /* renamed from: g */
    public T m19918g(@NonNull InterfaceC5911c props) {
        T tM19915b = m19915b(props);
        if (tM19915b != null) {
            return tM19915b;
        }
        throw new NullPointerException(this.f18525a);
    }

    /* renamed from: h */
    public void m19919h(@NonNull InterfaceC5911c props, @Nullable T value) {
        props.mo19909d(this, value);
    }
}
