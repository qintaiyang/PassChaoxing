package androidx.collection;

import h50.InterfaceC33546d;
import java.util.Map;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.AbstractC36629o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$entries$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n363#2,6:1851\n373#2,3:1858\n376#2,9:1862\n1826#3:1857\n1688#3:1861\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$entries$1$iterator$1\n*L\n699#1:1851,6\n699#1:1858,3\n699#1:1862,9\n699#1:1857\n699#1:1861\n*E\n"})
@InterfaceC33546d(m135785c = "androidx.collection.ScatterMap$MapWrapper$entries$1$iterator$1", m135786f = "ScatterMap.kt", m135787i = {0, 0, 0, 0, 0, 0, 0}, m135788l = {701}, m135789m = "invokeSuspend", m135790n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, m135791s = {"L$0", "L$2", "I$0", "I$1", "J$0", "I$2", "I$3"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ScatterMap$MapWrapper$entries$1$iterator$1<K, V> extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super Map.Entry<? extends K, ? extends V>>, InterfaceC35446e<? super C35487h2>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ScatterMap<K, V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScatterMap$MapWrapper$entries$1$iterator$1(ScatterMap<K, V> scatterMap, InterfaceC35446e<? super ScatterMap$MapWrapper$entries$1$iterator$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = scatterMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ScatterMap$MapWrapper$entries$1$iterator$1 scatterMap$MapWrapper$entries$1$iterator$1 = new ScatterMap$MapWrapper$entries$1$iterator$1(this.this$0, interfaceC35446e);
        scatterMap$MapWrapper$entries$1$iterator$1.L$0 = obj;
        return scatterMap$MapWrapper$entries$1$iterator$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull AbstractC36629o<? super Map.Entry<? extends K, ? extends V>> abstractC36629o, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ScatterMap$MapWrapper$entries$1$iterator$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0054 -> B:14:0x0066). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006f -> B:20:0x009c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0099 -> B:21:0x009e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ad -> B:26:0x00af). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        AbstractC36629o abstractC36629o;
        ScatterMap<K, V> scatterMap;
        long[] jArr;
        int length;
        int i11;
        long j11;
        Object objM143544l = C35460b.m143544l();
        int i12 = this.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            abstractC36629o = (AbstractC36629o) this.L$0;
            scatterMap = this.this$0;
            jArr = scatterMap.metadata;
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
        int i13 = this.I$3;
        int i14 = this.I$2;
        long j12 = this.J$0;
        i11 = this.I$1;
        int i15 = this.I$0;
        long[] jArr2 = (long[]) this.L$2;
        ScatterMap<K, V> scatterMap2 = (ScatterMap) this.L$1;
        AbstractC36629o abstractC36629o2 = (AbstractC36629o) this.L$0;
        C35328a1.m140697n(obj);
        char c11 = '\b';
        j12 >>= c11;
        i13++;
        if (i13 < i14) {
            if (i14 == 8) {
                length = i15;
                jArr = jArr2;
                scatterMap = scatterMap2;
                abstractC36629o = abstractC36629o2;
                if (i11 != length) {
                    i11++;
                    j11 = jArr[i11];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                        scatterMap2 = scatterMap;
                        i14 = 8 - ((~(i11 - length)) >>> 31);
                        abstractC36629o2 = abstractC36629o;
                        i13 = 0;
                        jArr2 = jArr;
                        i15 = length;
                        j12 = j11;
                        if (i13 < i14) {
                            if ((255 & j12) < 128) {
                                int i16 = (i11 << 3) + i13;
                                c11 = '\b';
                                MapEntry mapEntry = new MapEntry(scatterMap2.keys[i16], scatterMap2.values[i16]);
                                this.L$0 = abstractC36629o2;
                                this.L$1 = scatterMap2;
                                this.L$2 = jArr2;
                                this.I$0 = i15;
                                this.I$1 = i11;
                                this.J$0 = j12;
                                this.I$2 = i14;
                                this.I$3 = i13;
                                this.label = 1;
                                if (abstractC36629o2.mo149569a(mapEntry, this) == objM143544l) {
                                    return objM143544l;
                                }
                            } else {
                                char c112 = '\b';
                            }
                            j12 >>= c112;
                            i13++;
                            if (i13 < i14) {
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
