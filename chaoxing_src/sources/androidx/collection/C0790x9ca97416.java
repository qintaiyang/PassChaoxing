package androidx.collection;

import h50.d;
import kotlin.a1;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.h2;
import kotlin.jvm.internal.t0;
import kotlin.sequences.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@t0({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$values$1$iterator$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1850:1\n363#2,6:1851\n373#2,3:1858\n376#2,9:1862\n1826#3:1857\n1688#3:1861\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableScatterMap$MutableMapWrapper$values$1$iterator$1$iterator$1\n*L\n1510#1:1851,6\n1510#1:1858,3\n1510#1:1862,9\n1510#1:1857\n1510#1:1861\n*E\n"})
@d(c = "androidx.collection.MutableScatterMap$MutableMapWrapper$values$1$iterator$1$iterator$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1511}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$1", "I$0", "I$1", "J$0", "I$2", "I$3"})
/* renamed from: androidx.collection.MutableScatterMap$MutableMapWrapper$values$1$iterator$1$iterator$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C0790x9ca97416 extends RestrictedSuspendLambda implements p<o<? super Integer>, e<? super h2>, Object> {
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
    public C0790x9ca97416(MutableScatterMap<K, V> mutableScatterMap, e<? super C0790x9ca97416> eVar) {
        super(2, eVar);
        this.this$0 = mutableScatterMap;
    }

    @NotNull
    public final e<h2> create(@Nullable Object obj, @NotNull e<?> eVar) {
        C0790x9ca97416 c0790x9ca97416 = new C0790x9ca97416(this.this$0, eVar);
        c0790x9ca97416.L$0 = obj;
        return c0790x9ca97416;
    }

    @Nullable
    public final Object invoke(@NotNull o<? super Integer> oVar, @Nullable e<? super h2> eVar) {
        return create(oVar, eVar).invokeSuspend(h2.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004e -> B:23:0x0094). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0050 -> B:14:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006b -> B:20:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0088 -> B:20:0x008b). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        o oVar;
        long[] jArr;
        int length;
        int i9;
        long j9;
        Object objL = kotlin.coroutines.intrinsics.b.l();
        int i10 = this.label;
        if (i10 == 0) {
            a1.n(obj);
            oVar = (o) this.L$0;
            jArr = this.this$0.metadata;
            length = jArr.length - 2;
            if (length >= 0) {
                i9 = 0;
                j9 = jArr[i9];
                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                }
                if (i9 != length) {
                }
            }
            return h2.a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i11 = this.I$3;
        int i12 = this.I$2;
        long j10 = this.J$0;
        int i13 = this.I$1;
        int i14 = this.I$0;
        long[] jArr2 = (long[]) this.L$1;
        o oVar2 = (o) this.L$0;
        a1.n(obj);
        j10 >>= 8;
        i11++;
        if (i11 < i12) {
            if (i12 == 8) {
                i9 = i13;
                length = i14;
                jArr = jArr2;
                oVar = oVar2;
                if (i9 != length) {
                    i9++;
                    j9 = jArr[i9];
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        jArr2 = jArr;
                        i12 = 8 - ((~(i9 - length)) >>> 31);
                        oVar2 = oVar;
                        i11 = 0;
                        i14 = length;
                        i13 = i9;
                        j10 = j9;
                        if (i11 < i12) {
                            if ((255 & j10) < 128) {
                                Integer numF = h50.a.f((i13 << 3) + i11);
                                this.L$0 = oVar2;
                                this.L$1 = jArr2;
                                this.I$0 = i14;
                                this.I$1 = i13;
                                this.J$0 = j10;
                                this.I$2 = i12;
                                this.I$3 = i11;
                                this.label = 1;
                                if (oVar2.a(numF, this) == objL) {
                                    return objL;
                                }
                            }
                            j10 >>= 8;
                            i11++;
                            if (i11 < i12) {
                            }
                        }
                    }
                    if (i9 != length) {
                    }
                }
            }
            return h2.a;
        }
    }
}
