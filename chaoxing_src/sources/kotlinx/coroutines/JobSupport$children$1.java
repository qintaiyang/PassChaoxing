package kotlinx.coroutines;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.AbstractC36629o;
import kotlinx.coroutines.internal.C37074v;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$children$1\n+ 2 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n*L\n1#1,1454:1\n341#2,6:1455\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$children$1\n*L\n958#1:1455,6\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.JobSupport$children$1", m135786f = "JobSupport.kt", m135787i = {1, 1, 1}, m135788l = {956, 958}, m135789m = "invokeSuspend", m135790n = {"$this$sequence", "this_$iv", "cur$iv"}, m135791s = {"L$0", "L$1", "L$2"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class JobSupport$children$1 extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super InterfaceC36798c2>, InterfaceC35446e<? super C35487h2>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ JobSupport this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobSupport$children$1(JobSupport jobSupport, InterfaceC35446e<? super JobSupport$children$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = jobSupport;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        JobSupport$children$1 jobSupport$children$1 = new JobSupport$children$1(this.this$0, interfaceC35446e);
        jobSupport$children$1.L$0 = obj;
        return jobSupport$children$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull AbstractC36629o<? super InterfaceC36798c2> abstractC36629o, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((JobSupport$children$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        if (r6.mo149569a(r1, r5) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
    
        if (r4.mo149569a(r6, r5) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006d -> B:27:0x0083). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0080 -> B:27:0x0083). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        C37107n2 c37107n2Mo151065b;
        C37074v c37074v;
        LockFreeLinkedListNode lockFreeLinkedListNodeM152414p;
        AbstractC36629o abstractC36629o;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    lockFreeLinkedListNodeM152414p = (LockFreeLinkedListNode) this.L$2;
                    c37074v = (C37074v) this.L$1;
                    abstractC36629o = (AbstractC36629o) this.L$0;
                    C35328a1.m140697n(obj);
                    lockFreeLinkedListNodeM152414p = lockFreeLinkedListNodeM152414p.m152414p();
                    if (!C35645f0.m144267g(lockFreeLinkedListNodeM152414p, c37074v)) {
                        if (lockFreeLinkedListNodeM152414p instanceof C37225v) {
                            InterfaceC37229w interfaceC37229w = ((C37225v) lockFreeLinkedListNodeM152414p).f137571e;
                            this.L$0 = abstractC36629o;
                            this.L$1 = c37074v;
                            this.L$2 = lockFreeLinkedListNodeM152414p;
                            this.label = 2;
                        }
                        lockFreeLinkedListNodeM152414p = lockFreeLinkedListNodeM152414p.m152414p();
                        if (!C35645f0.m144267g(lockFreeLinkedListNodeM152414p, c37074v)) {
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
            }
        } else {
            C35328a1.m140697n(obj);
            AbstractC36629o abstractC36629o2 = (AbstractC36629o) this.L$0;
            Object state$kotlinx_coroutines_core = this.this$0.getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof C37225v) {
                InterfaceC37229w interfaceC37229w2 = ((C37225v) state$kotlinx_coroutines_core).f137571e;
                this.label = 1;
            } else if ((state$kotlinx_coroutines_core instanceof InterfaceC37231w1) && (c37107n2Mo151065b = ((InterfaceC37231w1) state$kotlinx_coroutines_core).mo151065b()) != null) {
                Object objM152413o = c37107n2Mo151065b.m152413o();
                C35645f0.m144274n(objM152413o, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) objM152413o;
                c37074v = c37107n2Mo151065b;
                lockFreeLinkedListNodeM152414p = lockFreeLinkedListNode;
                abstractC36629o = abstractC36629o2;
                if (!C35645f0.m144267g(lockFreeLinkedListNodeM152414p, c37074v)) {
                }
            }
        }
        return C35487h2.f133515a;
    }
}
