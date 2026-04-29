package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36570w {

    /* renamed from: a */
    @NotNull
    public final WeakReference<ClassLoader> f136296a;

    /* renamed from: b */
    public final int f136297b;

    /* renamed from: c */
    @Nullable
    public ClassLoader f136298c;

    public C36570w(@NotNull ClassLoader classLoader) {
        C35645f0.m144276p(classLoader, "classLoader");
        this.f136296a = new WeakReference<>(classLoader);
        this.f136297b = System.identityHashCode(classLoader);
        this.f136298c = classLoader;
    }

    /* renamed from: a */
    public final void m149233a(@Nullable ClassLoader classLoader) {
        this.f136298c = classLoader;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C36570w) && this.f136296a.get() == ((C36570w) obj).f136296a.get();
    }

    public int hashCode() {
        return this.f136297b;
    }

    @NotNull
    public String toString() {
        String string;
        ClassLoader classLoader = this.f136296a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
