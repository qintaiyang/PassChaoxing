package p598g6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33258b<T> {

    /* renamed from: a */
    public final String f127702a;

    @NonNull
    /* renamed from: e */
    public static <T> C33258b<T> m134991e(@NonNull Class<T> type, @NonNull String name) {
        return new C33258b<>(name);
    }

    @NonNull
    /* renamed from: f */
    public static <T> C33258b<T> m134992f(@NonNull String name) {
        return new C33258b<>(name);
    }

    @NonNull
    /* renamed from: d */
    public String m134996d() {
        return this.f127702a;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return this.f127702a.equals(((C33258b) o11).f127702a);
    }

    public int hashCode() {
        return this.f127702a.hashCode();
    }

    public C33258b(@NonNull String name) {
        this.f127702a = name;
    }

    /* renamed from: a */
    public void m134993a(@NonNull InterfaceC33259c props) {
        props.mo134989e(this);
    }

    @Nullable
    /* renamed from: b */
    public T m134994b(@NonNull InterfaceC33259c interfaceC33259c) {
        return (T) interfaceC33259c.mo134987c(this);
    }

    @NonNull
    /* renamed from: c */
    public T m134995c(@NonNull InterfaceC33259c interfaceC33259c, @NonNull T t11) {
        return (T) interfaceC33259c.mo134986b(this, t11);
    }

    @NonNull
    /* renamed from: g */
    public T m134997g(@NonNull InterfaceC33259c props) {
        T tM134994b = m134994b(props);
        if (tM134994b != null) {
            return tM134994b;
        }
        throw new NullPointerException(this.f127702a);
    }

    /* renamed from: h */
    public void m134998h(@NonNull InterfaceC33259c props, @Nullable T value) {
        props.mo134988d(this, value);
    }
}
