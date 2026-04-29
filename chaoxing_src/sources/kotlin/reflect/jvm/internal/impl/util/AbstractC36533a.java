package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36533a<K, V> implements Iterable<V>, InterfaceC39452a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.a$a */
    public static abstract class a<K, V, T extends V> {

        /* renamed from: a */
        @NotNull
        public final InterfaceC35725d<? extends K> f136170a;

        /* renamed from: b */
        public final int f136171b;

        public a(@NotNull InterfaceC35725d<? extends K> key, int i11) {
            C35645f0.m144276p(key, "key");
            this.f136170a = key;
            this.f136171b = i11;
        }

        @Nullable
        /* renamed from: c */
        public final T m149086c(@NotNull AbstractC36533a<K, V> thisRef) {
            C35645f0.m144276p(thisRef, "thisRef");
            return thisRef.mo149084a().get(this.f136171b);
        }
    }

    @NotNull
    /* renamed from: a */
    public abstract AbstractC36535c<V> mo149084a();

    @NotNull
    /* renamed from: c */
    public abstract TypeRegistry<K, V> mo149053c();

    /* renamed from: d */
    public abstract void mo149085d(@NotNull InterfaceC35725d<? extends K> interfaceC35725d, @NotNull V v11);

    public final boolean isEmpty() {
        if (mo149084a().mo149088a() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<V> iterator() {
        return mo149084a().iterator();
    }
}
