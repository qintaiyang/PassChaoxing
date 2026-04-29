package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35725d;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class TypeRegistry<K, V> {

    /* renamed from: a */
    @NotNull
    public final ConcurrentHashMap<String, Integer> f136168a = new ConcurrentHashMap<>();

    /* renamed from: b */
    @NotNull
    public final AtomicInteger f136169b = new AtomicInteger(0);

    /* renamed from: b */
    public abstract int mo149060b(@NotNull ConcurrentHashMap<String, Integer> concurrentHashMap, @NotNull String str, @NotNull InterfaceC39210l<? super String, Integer> interfaceC39210l);

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: c */
    public final <T extends V, KK extends K> C36545m<K, V, T> m149081c(@NotNull InterfaceC35725d<KK> kClass) {
        C35645f0.m144276p(kClass, "kClass");
        return new C36545m<>(kClass, m149082d(kClass));
    }

    /* renamed from: d */
    public final <T extends K> int m149082d(@NotNull InterfaceC35725d<T> kClass) {
        C35645f0.m144276p(kClass, "kClass");
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.f136168a;
        String strMo144428z = kClass.mo144428z();
        C35645f0.m144273m(strMo144428z);
        return mo149060b(concurrentHashMap, strMo144428z, new InterfaceC39210l<String, Integer>(this) { // from class: kotlin.reflect.jvm.internal.impl.util.TypeRegistry$getId$1
            final /* synthetic */ TypeRegistry<K, V> this$0;

            @Override // q50.InterfaceC39210l
            @NotNull
            public final Integer invoke(@NotNull String it) {
                C35645f0.m144276p(it, "it");
                return Integer.valueOf(this.this$0.f136169b.getAndIncrement());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }
        });
    }

    @NotNull
    /* renamed from: e */
    public final Collection<Integer> m149083e() {
        Collection<Integer> collectionValues = this.f136168a.values();
        C35645f0.m144275o(collectionValues, "idPerType.values");
        return collectionValues;
    }
}
