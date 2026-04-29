package kotlinx.coroutines.flow;

import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import kotlinx.coroutines.channels.InterfaceC36823q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import y50.C41568l;
import y50.C41571o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,354:1\n107#2:355\n107#2:356\n107#2:357\n107#2:358\n107#2:359\n107#2:360\n107#2:361\n107#2:362\n107#2:363\n107#2:364\n107#2:365\n107#2:366\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n68#1:355\n82#1:356\n89#1:357\n98#1:358\n107#1:359\n122#1:360\n131#1:361\n153#1:362\n164#1:363\n175#1:364\n184#1:365\n193#1:366\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__BuildersKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n1#1,113:1\n69#2,2:114\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$a */
    public static final class C36874a<T> implements InterfaceC36951e<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39199a f136913a;

        public C36874a(InterfaceC39199a interfaceC39199a) {
            this.f136913a = interfaceC39199a;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36951e
        @Nullable
        public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Object objEmit = interfaceC36952f.emit((Object) this.f136913a.invoke(), interfaceC35446e);
            return objEmit == C35460b.m143544l() ? objEmit : C35487h2.f133515a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n1#1,113:1\n136#2,2:114\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$b */
    public static final class C36875b<T> implements InterfaceC36951e<T> {

        /* renamed from: a */
        public final /* synthetic */ Object f136914a;

        public C36875b(Object obj) {
            this.f136914a = obj;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36951e
        @Nullable
        public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Object objEmit = interfaceC36952f.emit((Object) this.f136914a, interfaceC35446e);
            return objEmit == C35460b.m143544l() ? objEmit : C35487h2.f133515a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC36951e<T> m151791a(@NotNull Iterable<? extends T> iterable) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3(iterable);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC36951e<T> m151792b(@NotNull Iterator<? extends T> it) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4(it);
    }

    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC36951e<T> m151793c(@NotNull InterfaceC36625m<? extends T> interfaceC36625m) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5(interfaceC36625m);
    }

    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC36951e<T> m151794d(@NotNull InterfaceC39199a<? extends T> interfaceC39199a) {
        return new C36874a(interfaceC39199a);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC36951e<T> m151795e(@NotNull InterfaceC39210l<? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39210l) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2(interfaceC39210l);
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC36951e<Integer> m151796f(@NotNull C41568l c41568l) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9(c41568l);
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC36951e<Long> m151797g(@NotNull C41571o c41571o) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10(c41571o);
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC36951e<Integer> m151798h(@NotNull int[] iArr) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7(iArr);
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC36951e<Long> m151799i(@NotNull long[] jArr) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8(jArr);
    }

    @NotNull
    /* renamed from: j */
    public static final <T> InterfaceC36951e<T> m151800j(@NotNull T[] tArr) {
        return new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6(tArr);
    }

    @NotNull
    /* renamed from: k */
    public static final <T> InterfaceC36951e<T> m151801k(@InterfaceC35330b @NotNull InterfaceC39214p<? super InterfaceC36823q<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        return new CallbackFlowBuilder(interfaceC39214p, null, 0, null, 14, null);
    }

    @NotNull
    /* renamed from: l */
    public static final <T> InterfaceC36951e<T> m151802l(@InterfaceC35330b @NotNull InterfaceC39214p<? super InterfaceC36823q<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        return new C36949c(interfaceC39214p, null, 0, null, 14, null);
    }

    @NotNull
    /* renamed from: m */
    public static final <T> InterfaceC36951e<T> m151803m() {
        return C36950d.f137082a;
    }

    @NotNull
    /* renamed from: n */
    public static final <T> InterfaceC36951e<T> m151804n(@InterfaceC35330b @NotNull InterfaceC39214p<? super InterfaceC36952f<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        return new C36983m(interfaceC39214p);
    }

    @NotNull
    /* renamed from: o */
    public static final <T> InterfaceC36951e<T> m151805o(T t11) {
        return new C36875b(t11);
    }

    @NotNull
    /* renamed from: p */
    public static final <T> InterfaceC36951e<T> m151806p(@NotNull T... tArr) {
        return new FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1(tArr);
    }
}
