package androidx.collection;

import h50.C33543a;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n363#2,6:1851\n373#2,3:1858\n376#2,9:1862\n1826#3:1857\n1688#3:1861\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1\n*L\n1430#1:1851,6\n1430#1:1858,3\n1430#1:1862,9\n1430#1:1857\n1430#1:1861\n*E\n"})
@InterfaceC33546d(m135785c = "androidx.collection.MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1", m135786f = "ScatterMap.kt", m135787i = {0, 0, 0, 0, 0, 0, 0}, m135788l = {1431}, m135789m = "invokeSuspend", m135790n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, m135791s = {"L$0", "L$1", "I$0", "I$1", "J$0", "I$2", "I$3"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1 extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super Integer>, InterfaceC35446e<? super C35487h2>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MutableScatterMap<K, V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1(MutableScatterMap<K, V> mutableScatterMap, InterfaceC35446e<? super MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = mutableScatterMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1 mutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1 = new MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1(this.this$0, interfaceC35446e);
        mutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1.L$0 = obj;
        return mutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull AbstractC36629o<? super Integer> abstractC36629o, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((MutableScatterMap$MutableMapWrapper$keys$1$iterator$1$iterator$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004e -> B:23:0x0094). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0050 -> B:14:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006b -> B:20:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0088 -> B:20:0x008b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        AbstractC36629o abstractC36629o;
        long[] jArr;
        int length;
        int i11;
        long j11;
        Object objM143544l = C35460b.m143544l();
        int i12 = this.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            abstractC36629o = (AbstractC36629o) this.L$0;
            jArr = this.this$0.metadata;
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
        int i15 = this.I$1;
        int i16 = this.I$0;
        long[] jArr2 = (long[]) this.L$1;
        AbstractC36629o abstractC36629o2 = (AbstractC36629o) this.L$0;
        C35328a1.m140697n(obj);
        j12 >>= 8;
        i13++;
        if (i13 < i14) {
            if (i14 == 8) {
                i11 = i15;
                length = i16;
                jArr = jArr2;
                abstractC36629o = abstractC36629o2;
                if (i11 != length) {
                    i11++;
                    j11 = jArr[i11];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        jArr2 = jArr;
                        i14 = 8 - ((~(i11 - length)) >>> 31);
                        abstractC36629o2 = abstractC36629o;
                        i13 = 0;
                        i16 = length;
                        i15 = i11;
                        j12 = j11;
                        if (i13 < i14) {
                            if ((255 & j12) < 128) {
                                Integer numM135782f = C33543a.m135782f((i15 << 3) + i13);
                                this.L$0 = abstractC36629o2;
                                this.L$1 = jArr2;
                                this.I$0 = i16;
                                this.I$1 = i15;
                                this.J$0 = j12;
                                this.I$2 = i14;
                                this.I$3 = i13;
                                this.label = 1;
                                if (abstractC36629o2.mo149569a(numM135782f, this) == objM143544l) {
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
