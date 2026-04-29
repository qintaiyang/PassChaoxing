package io.noties.markwon;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.noties.markwon.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C34324v<T> {

    /* renamed from: a */
    public final String f129839a;

    @NonNull
    /* renamed from: e */
    public static <T> C34324v<T> m137806e(@NonNull Class<T> cls, @NonNull String str) {
        return new C34324v<>(str);
    }

    @NonNull
    /* renamed from: f */
    public static <T> C34324v<T> m137807f(@NonNull String str) {
        return new C34324v<>(str);
    }

    @NonNull
    /* renamed from: d */
    public String m137811d() {
        return this.f129839a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f129839a.equals(((C34324v) obj).f129839a);
    }

    public int hashCode() {
        return this.f129839a.hashCode();
    }

    public String toString() {
        return "Prop{name='" + this.f129839a + "'}";
    }

    public C34324v(@NonNull String str) {
        this.f129839a = str;
    }

    /* renamed from: a */
    public void m137808a(@NonNull InterfaceC34326x interfaceC34326x) {
        interfaceC34326x.mo137822e(this);
    }

    @Nullable
    /* renamed from: b */
    public T m137809b(@NonNull InterfaceC34326x interfaceC34326x) {
        return (T) interfaceC34326x.mo137821d(this);
    }

    @NonNull
    /* renamed from: c */
    public T m137810c(@NonNull InterfaceC34326x interfaceC34326x, @NonNull T t11) {
        return (T) interfaceC34326x.mo137819b(this, t11);
    }

    @NonNull
    /* renamed from: g */
    public T m137812g(@NonNull InterfaceC34326x interfaceC34326x) {
        T tM137809b = m137809b(interfaceC34326x);
        if (tM137809b != null) {
            return tM137809b;
        }
        throw new NullPointerException(this.f129839a);
    }

    /* renamed from: h */
    public void m137813h(@NonNull InterfaceC34326x interfaceC34326x, @Nullable T t11) {
        interfaceC34326x.mo137820c(this, t11);
    }
}
