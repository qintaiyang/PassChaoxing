package androidx.collection;

import h50.InterfaceC33546d;
import java.util.Iterator;
import java.util.Map;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.AbstractC36629o;
import kotlin.sequences.C36633q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import r50.InterfaceC39455d;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MutableScatterMap$MutableMapWrapper$entries$1$iterator$1<K, V> implements Iterator<Map.Entry<K, V>>, InterfaceC39455d {
    private int current = -1;

    @NotNull
    private Iterator<? extends Map.Entry<K, V>> iterator;
    final /* synthetic */ MutableScatterMap<K, V> this$0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n363#2,6:1851\n373#2,3:1858\n376#2,9:1862\n1826#3:1857\n1688#3:1861\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1\n*L\n1326#1:1851,6\n1326#1:1858,3\n1326#1:1862,9\n1326#1:1857\n1326#1:1861\n*E\n"})
    @InterfaceC33546d(m135785c = "androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1", m135786f = "ScatterMap.kt", m135787i = {0, 0, 0, 0, 0, 0, 0}, m135788l = {1328}, m135789m = "invokeSuspend", m135790n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, m135791s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
    /* renamed from: androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 */
    public static final class C09841 extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super Map.Entry<K, V>>, InterfaceC35446e<? super C35487h2>, Object> {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ MutableScatterMap<K, V> this$0;
        final /* synthetic */ MutableScatterMap$MutableMapWrapper$entries$1$iterator$1 this$1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09841(MutableScatterMap<K, V> mutableScatterMap, MutableScatterMap$MutableMapWrapper$entries$1$iterator$1 mutableScatterMap$MutableMapWrapper$entries$1$iterator$1, InterfaceC35446e<? super C09841> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.this$0 = mutableScatterMap;
            this.this$1 = mutableScatterMap$MutableMapWrapper$entries$1$iterator$1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            C09841 c09841 = new C09841(this.this$0, this.this$1, interfaceC35446e);
            c09841.L$0 = obj;
            return c09841;
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull AbstractC36629o<? super Map.Entry<K, V>> abstractC36629o, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C09841) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00c2  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005a -> B:14:0x006e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0077 -> B:20:0x00aa). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a7 -> B:21:0x00ad). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00bf -> B:26:0x00c0). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            AbstractC36629o abstractC36629o;
            MutableScatterMap<K, V> mutableScatterMap;
            MutableScatterMap$MutableMapWrapper$entries$1$iterator$1 mutableScatterMap$MutableMapWrapper$entries$1$iterator$1;
            long[] jArr;
            int length;
            int i11;
            long j11;
            Object objM143544l = C35460b.m143544l();
            int i12 = this.label;
            int i13 = 8;
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                abstractC36629o = (AbstractC36629o) this.L$0;
                mutableScatterMap = this.this$0;
                mutableScatterMap$MutableMapWrapper$entries$1$iterator$1 = this.this$1;
                jArr = mutableScatterMap.metadata;
                length = jArr.length - 2;
                if (length >= 0) {
                    i11 = 0;
                    j11 = jArr[i11];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                    }
                }
                return C35487h2.f133515a;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i14 = this.I$3;
            int i15 = this.I$2;
            long j12 = this.J$0;
            int i16 = this.I$1;
            int i17 = this.I$0;
            long[] jArr2 = (long[]) this.L$3;
            MutableScatterMap<K, V> mutableScatterMap2 = (MutableScatterMap) this.L$2;
            MutableScatterMap$MutableMapWrapper$entries$1$iterator$1 mutableScatterMap$MutableMapWrapper$entries$1$iterator$12 = (MutableScatterMap$MutableMapWrapper$entries$1$iterator$1) this.L$1;
            AbstractC36629o abstractC36629o2 = (AbstractC36629o) this.L$0;
            C35328a1.m140697n(obj);
            int i18 = 1;
            char c11 = '\b';
            j12 >>= c11;
            i14 += i18;
            i13 = 8;
            if (i14 < i15) {
                if (i15 == i13) {
                    int i19 = i17;
                    i11 = i16;
                    length = i19;
                    jArr = jArr2;
                    mutableScatterMap = mutableScatterMap2;
                    mutableScatterMap$MutableMapWrapper$entries$1$iterator$1 = mutableScatterMap$MutableMapWrapper$entries$1$iterator$12;
                    abstractC36629o = abstractC36629o2;
                    if (i11 != length) {
                        i11++;
                        j11 = jArr[i11];
                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                            int i21 = 8 - ((~(i11 - length)) >>> 31);
                            int i22 = i11;
                            i17 = length;
                            i16 = i22;
                            abstractC36629o2 = abstractC36629o;
                            i14 = 0;
                            mutableScatterMap2 = mutableScatterMap;
                            jArr2 = jArr;
                            i15 = i21;
                            mutableScatterMap$MutableMapWrapper$entries$1$iterator$12 = mutableScatterMap$MutableMapWrapper$entries$1$iterator$1;
                            j12 = j11;
                            if (i14 < i15) {
                                if ((255 & j12) < 128) {
                                    mutableScatterMap$MutableMapWrapper$entries$1$iterator$12.setCurrent((i16 << 3) + i14);
                                    c11 = '\b';
                                    MutableMapEntry mutableMapEntry = new MutableMapEntry(mutableScatterMap2.keys, mutableScatterMap2.values, mutableScatterMap$MutableMapWrapper$entries$1$iterator$12.getCurrent());
                                    this.L$0 = abstractC36629o2;
                                    this.L$1 = mutableScatterMap$MutableMapWrapper$entries$1$iterator$12;
                                    this.L$2 = mutableScatterMap2;
                                    this.L$3 = jArr2;
                                    this.I$0 = i17;
                                    this.I$1 = i16;
                                    this.J$0 = j12;
                                    this.I$2 = i15;
                                    this.I$3 = i14;
                                    i18 = 1;
                                    this.label = 1;
                                    if (abstractC36629o2.mo149569a(mutableMapEntry, this) == objM143544l) {
                                        return objM143544l;
                                    }
                                } else {
                                    int i182 = 1;
                                    char c112 = '\b';
                                }
                                j12 >>= c112;
                                i14 += i182;
                                i13 = 8;
                                if (i14 < i15) {
                                }
                            }
                        } else if (i11 != length) {
                        }
                    }
                }
                return C35487h2.f133515a;
            }
        }
    }

    public MutableScatterMap$MutableMapWrapper$entries$1$iterator$1(MutableScatterMap<K, V> mutableScatterMap) {
        this.this$0 = mutableScatterMap;
        this.iterator = C36633q.m149598a(new C09841(mutableScatterMap, this, null));
    }

    public final int getCurrent() {
        return this.current;
    }

    @NotNull
    public final Iterator<Map.Entry<K, V>> getIterator() {
        return this.iterator;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iterator.hasNext();
    }

    @Override // java.util.Iterator
    @NotNull
    public Map.Entry<K, V> next() {
        return this.iterator.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        int i11 = this.current;
        if (i11 != -1) {
            this.this$0.removeValueAt(i11);
            this.current = -1;
        }
    }

    public final void setCurrent(int i11) {
        this.current = i11;
    }

    public final void setIterator(@NotNull Iterator<? extends Map.Entry<K, V>> it) {
        C35645f0.m144276p(it, "<set-?>");
        this.iterator = it;
    }
}
