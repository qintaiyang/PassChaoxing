package kotlinx.coroutines;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35381h0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n37#2,2:128\n13579#3,2:130\n1855#4,2:132\n*S KotlinDebug\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitKt\n*L\n42#1:128,2\n54#1:130,2\n66#1:132,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AwaitKt {
    @Nullable
    /* renamed from: b */
    public static final <T> Object m151005b(@NotNull InterfaceC37222u0<? extends T>[] interfaceC37222u0Arr, @NotNull InterfaceC35446e<? super List<? extends T>> interfaceC35446e) {
        return interfaceC37222u0Arr.length == 0 ? C35381h0.m142535J() : new C36851e(interfaceC37222u0Arr).m151739c(interfaceC35446e);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m151006c(@NotNull Collection<? extends InterfaceC36798c2> collection, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        AwaitKt$joinAll$3 awaitKt$joinAll$3;
        Iterator it;
        if (interfaceC35446e instanceof AwaitKt$joinAll$3) {
            awaitKt$joinAll$3 = (AwaitKt$joinAll$3) interfaceC35446e;
            int i11 = awaitKt$joinAll$3.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                awaitKt$joinAll$3.label = i11 - Integer.MIN_VALUE;
            } else {
                awaitKt$joinAll$3 = new AwaitKt$joinAll$3(interfaceC35446e);
            }
        }
        Object obj = awaitKt$joinAll$3.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = awaitKt$joinAll$3.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            it = collection.iterator();
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) awaitKt$joinAll$3.L$0;
            C35328a1.m140697n(obj);
        }
        while (it.hasNext()) {
            InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) it.next();
            awaitKt$joinAll$3.L$0 = it;
            awaitKt$joinAll$3.label = 1;
            if (interfaceC36798c2.join(awaitKt$joinAll$3) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0053 -> B:19:0x0056). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m151007d(@NotNull InterfaceC36798c2[] interfaceC36798c2Arr, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        AwaitKt$joinAll$1 awaitKt$joinAll$1;
        int i11;
        InterfaceC36798c2[] interfaceC36798c2Arr2;
        int length;
        if (interfaceC35446e instanceof AwaitKt$joinAll$1) {
            awaitKt$joinAll$1 = (AwaitKt$joinAll$1) interfaceC35446e;
            int i12 = awaitKt$joinAll$1.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                awaitKt$joinAll$1.label = i12 - Integer.MIN_VALUE;
            } else {
                awaitKt$joinAll$1 = new AwaitKt$joinAll$1(interfaceC35446e);
            }
        }
        Object obj = awaitKt$joinAll$1.result;
        Object objM143544l = C35460b.m143544l();
        int i13 = awaitKt$joinAll$1.label;
        if (i13 == 0) {
            C35328a1.m140697n(obj);
            i11 = 0;
            interfaceC36798c2Arr2 = interfaceC36798c2Arr;
            length = interfaceC36798c2Arr.length;
            if (i11 < length) {
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = awaitKt$joinAll$1.I$1;
            i11 = awaitKt$joinAll$1.I$0;
            InterfaceC36798c2[] interfaceC36798c2Arr3 = (InterfaceC36798c2[]) awaitKt$joinAll$1.L$0;
            C35328a1.m140697n(obj);
            interfaceC36798c2Arr2 = interfaceC36798c2Arr3;
            i11++;
            if (i11 < length) {
                InterfaceC36798c2 interfaceC36798c2 = interfaceC36798c2Arr2[i11];
                awaitKt$joinAll$1.L$0 = interfaceC36798c2Arr2;
                awaitKt$joinAll$1.I$0 = i11;
                awaitKt$joinAll$1.I$1 = length;
                awaitKt$joinAll$1.label = 1;
                if (interfaceC36798c2.join(awaitKt$joinAll$1) == objM143544l) {
                    return objM143544l;
                }
                i11++;
                if (i11 < length) {
                    return C35487h2.f133515a;
                }
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static final <T> Object m151004a(@NotNull Collection<? extends InterfaceC37222u0<? extends T>> collection, @NotNull InterfaceC35446e<? super List<? extends T>> interfaceC35446e) {
        if (collection.isEmpty()) {
            return C35381h0.m142535J();
        }
        return new C36851e((InterfaceC37222u0[]) collection.toArray(new InterfaceC37222u0[0])).m151739c(interfaceC35446e);
    }
}
