package androidx.core.util;

import android.util.LruCache;
import kotlin.C35487h2;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39216r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class LruCacheKt {

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/core/util/LruCacheKt$lruCache$4\n*L\n1#1,54:1\n*E\n"})
    /* renamed from: androidx.core.util.LruCacheKt$lruCache$4 */
    public static final class C13314<K, V> extends LruCache<K, V> {
        final /* synthetic */ InterfaceC39210l<K, V> $create;
        final /* synthetic */ InterfaceC39216r<Boolean, K, V, V, C35487h2> $onEntryRemoved;
        final /* synthetic */ InterfaceC39214p<K, V, Integer> $sizeOf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C13314(int i11, InterfaceC39214p<? super K, ? super V, Integer> interfaceC39214p, InterfaceC39210l<? super K, ? extends V> interfaceC39210l, InterfaceC39216r<? super Boolean, ? super K, ? super V, ? super V, C35487h2> interfaceC39216r) {
            super(i11);
            this.$sizeOf = interfaceC39214p;
            this.$create = interfaceC39210l;
            this.$onEntryRemoved = interfaceC39216r;
        }

        @Override // android.util.LruCache
        @Nullable
        public V create(@NotNull K k11) {
            return this.$create.invoke(k11);
        }

        @Override // android.util.LruCache
        public void entryRemoved(boolean z11, @NotNull K k11, @NotNull V v11, @Nullable V v12) {
            this.$onEntryRemoved.invoke(Boolean.valueOf(z11), k11, v11, v12);
        }

        @Override // android.util.LruCache
        public int sizeOf(@NotNull K k11, @NotNull V v11) {
            return this.$sizeOf.invoke(k11, v11).intValue();
        }
    }

    @NotNull
    public static final <K, V> LruCache<K, V> lruCache(int i11, @NotNull InterfaceC39214p<? super K, ? super V, Integer> interfaceC39214p, @NotNull InterfaceC39210l<? super K, ? extends V> interfaceC39210l, @NotNull InterfaceC39216r<? super Boolean, ? super K, ? super V, ? super V, C35487h2> interfaceC39216r) {
        return new C13314(i11, interfaceC39214p, interfaceC39210l, interfaceC39216r);
    }

    public static /* synthetic */ LruCache lruCache$default(int i11, InterfaceC39214p interfaceC39214p, InterfaceC39210l interfaceC39210l, InterfaceC39216r interfaceC39216r, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            interfaceC39214p = new InterfaceC39214p<Object, Object, Integer>() { // from class: androidx.core.util.LruCacheKt.lruCache.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // q50.InterfaceC39214p
                @NotNull
                public final Integer invoke(@NotNull Object obj2, @NotNull Object obj3) {
                    return 1;
                }
            };
        }
        if ((i12 & 4) != 0) {
            interfaceC39210l = new InterfaceC39210l<Object, Object>() { // from class: androidx.core.util.LruCacheKt.lruCache.2
                @Override // q50.InterfaceC39210l
                @Nullable
                public final Object invoke(@NotNull Object obj2) {
                    return null;
                }
            };
        }
        if ((i12 & 8) != 0) {
            interfaceC39216r = new InterfaceC39216r<Boolean, Object, Object, Object, C35487h2>() { // from class: androidx.core.util.LruCacheKt.lruCache.3
                public final void invoke(boolean z11, @NotNull Object obj2, @NotNull Object obj3, @Nullable Object obj4) {
                }

                @Override // q50.InterfaceC39216r
                public /* bridge */ /* synthetic */ C35487h2 invoke(Boolean bool, Object obj2, Object obj3, Object obj4) {
                    invoke(bool.booleanValue(), obj2, obj3, obj4);
                    return C35487h2.f133515a;
                }
            };
        }
        return new C13314(i11, interfaceC39214p, interfaceC39210l, interfaceC39216r);
    }
}
