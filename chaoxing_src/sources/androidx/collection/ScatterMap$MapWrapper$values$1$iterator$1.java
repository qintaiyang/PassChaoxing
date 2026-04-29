package androidx.collection;

import h50.InterfaceC33546d;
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

/* JADX INFO: Add missing generic type declarations: [V] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$values$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n418#2,3:1851\n363#2,6:1854\n373#2,3:1861\n376#2,2:1865\n422#2,2:1867\n379#2,6:1869\n424#2:1875\n1826#3:1860\n1688#3:1864\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMap$MapWrapper$values$1$iterator$1\n*L\n743#1:1851,3\n743#1:1854,6\n743#1:1861,3\n743#1:1865,2\n743#1:1867,2\n743#1:1869,6\n743#1:1875\n743#1:1860\n743#1:1864\n*E\n"})
@InterfaceC33546d(m135785c = "androidx.collection.ScatterMap$MapWrapper$values$1$iterator$1", m135786f = "ScatterMap.kt", m135787i = {0, 0, 0, 0, 0, 0, 0, 0}, m135788l = {744}, m135789m = "invokeSuspend", m135790n = {"$this$iterator", "v$iv", "m$iv$iv", "lastIndex$iv$iv", "i$iv$iv", "slot$iv$iv", "bitCount$iv$iv", "j$iv$iv"}, m135791s = {"L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "I$2", "I$3"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ScatterMap$MapWrapper$values$1$iterator$1<V> extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super V>, InterfaceC35446e<? super C35487h2>, Object> {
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
    public ScatterMap$MapWrapper$values$1$iterator$1(ScatterMap<K, V> scatterMap, InterfaceC35446e<? super ScatterMap$MapWrapper$values$1$iterator$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = scatterMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        ScatterMap$MapWrapper$values$1$iterator$1 scatterMap$MapWrapper$values$1$iterator$1 = new ScatterMap$MapWrapper$values$1$iterator$1(this.this$0, interfaceC35446e);
        scatterMap$MapWrapper$values$1$iterator$1.L$0 = obj;
        return scatterMap$MapWrapper$values$1$iterator$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull AbstractC36629o<? super V> abstractC36629o, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((ScatterMap$MapWrapper$values$1$iterator$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0054 -> B:23:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0056 -> B:14:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0070 -> B:20:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x008d -> B:20:0x0090). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        AbstractC36629o abstractC36629o;
        Object[] objArr;
        long[] jArr;
        int length;
        int i11;
        long j11;
        Object objM143544l = C35460b.m143544l();
        int i12 = this.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            abstractC36629o = (AbstractC36629o) this.L$0;
            ScatterMap<K, V> scatterMap = this.this$0;
            objArr = scatterMap.values;
            jArr = scatterMap.metadata;
            length = jArr.length - 2;
            if (length >= 0) {
                i11 = 0;
                j11 = jArr[i11];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                }
                if (i11 != length) {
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
        Object[] objArr2 = (Object[]) this.L$1;
        AbstractC36629o abstractC36629o2 = (AbstractC36629o) this.L$0;
        C35328a1.m140697n(obj);
        j12 >>= 8;
        i13++;
        if (i13 < i14) {
            if (i14 == 8) {
                length = i15;
                jArr = jArr2;
                objArr = objArr2;
                abstractC36629o = abstractC36629o2;
                if (i11 != length) {
                    i11++;
                    j11 = jArr[i11];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        abstractC36629o2 = abstractC36629o;
                        i13 = 0;
                        jArr2 = jArr;
                        i15 = length;
                        i14 = 8 - ((~(i11 - length)) >>> 31);
                        objArr2 = objArr;
                        j12 = j11;
                        if (i13 < i14) {
                            if ((255 & j12) < 128) {
                                Object obj2 = objArr2[(i11 << 3) + i13];
                                this.L$0 = abstractC36629o2;
                                this.L$1 = objArr2;
                                this.L$2 = jArr2;
                                this.I$0 = i15;
                                this.I$1 = i11;
                                this.J$0 = j12;
                                this.I$2 = i14;
                                this.I$3 = i13;
                                this.label = 1;
                                if (abstractC36629o2.mo149569a(obj2, this) == objM143544l) {
                                    return objM143544l;
                                }
                            }
                            j12 >>= 8;
                            i13++;
                            if (i13 < i14) {
                            }
                        }
                    }
                    if (i11 != length) {
                    }
                }
            }
            return C35487h2.f133515a;
        }
    }
}
