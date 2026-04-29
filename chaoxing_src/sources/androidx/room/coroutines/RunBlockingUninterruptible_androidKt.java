package androidx.room.coroutines;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37017h;
import kotlinx.coroutines.C37022i;
import kotlinx.coroutines.C37223u1;
import kotlinx.coroutines.C37241z;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37233x;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class RunBlockingUninterruptible_androidKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1", m135786f = "RunBlockingUninterruptible.android.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1 */
    public static final class C19761<T> extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super T>, Object> {
        final /* synthetic */ InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super T>, Object> $block;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nRunBlockingUninterruptible.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunBlockingUninterruptible.android.kt\nandroidx/room/coroutines/RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
        @InterfaceC33546d(m135785c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1", m135786f = "RunBlockingUninterruptible.android.kt", m135787i = {}, m135788l = {52}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
        /* renamed from: androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
            final /* synthetic */ InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super T>, Object> $block;
            final /* synthetic */ InterfaceC37233x<T> $deferred;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(InterfaceC37233x<T> interfaceC37233x, InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super AnonymousClass1> interfaceC35446e) {
                super(2, interfaceC35446e);
                this.$deferred = interfaceC37233x;
                this.$block = interfaceC39214p;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$deferred, this.$block, interfaceC35446e);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // q50.InterfaceC39214p
            public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                return ((AnonymousClass1) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC37233x<T> interfaceC37233x;
                Object objM170506constructorimpl;
                Object objM143544l = C35460b.m143544l();
                int i11 = this.label;
                if (i11 != 0) {
                    if (i11 == 1) {
                        interfaceC37233x = (InterfaceC37233x) this.L$0;
                        try {
                            C35328a1.m140697n(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            Result.C35324a c35324a = Result.Companion;
                            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th));
                            C37241z.m153194d(interfaceC37233x, objM170506constructorimpl);
                            return C35487h2.f133515a;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    C35328a1.m140697n(obj);
                    InterfaceC37110o0 interfaceC37110o0 = (InterfaceC37110o0) this.L$0;
                    InterfaceC37233x<T> interfaceC37233x2 = this.$deferred;
                    InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super T>, Object> interfaceC39214p = this.$block;
                    try {
                        Result.C35324a c35324a2 = Result.Companion;
                        this.L$0 = interfaceC37233x2;
                        this.label = 1;
                        obj = interfaceC39214p.invoke(interfaceC37110o0, this);
                        if (obj == objM143544l) {
                            return objM143544l;
                        }
                        interfaceC37233x = interfaceC37233x2;
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC37233x = interfaceC37233x2;
                        Result.C35324a c35324a3 = Result.Companion;
                        objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th));
                        C37241z.m153194d(interfaceC37233x, objM170506constructorimpl);
                        return C35487h2.f133515a;
                    }
                }
                objM170506constructorimpl = Result.m170506constructorimpl(obj);
                C37241z.m153194d(interfaceC37233x, objM170506constructorimpl);
                return C35487h2.f133515a;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC33546d(m135785c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$2", m135786f = "RunBlockingUninterruptible.android.kt", m135787i = {}, m135788l = {58}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
        /* renamed from: androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super T>, Object> {
            final /* synthetic */ InterfaceC37233x<T> $deferred;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(InterfaceC37233x<T> interfaceC37233x, InterfaceC35446e<? super AnonymousClass2> interfaceC35446e) {
                super(2, interfaceC35446e);
                this.$deferred = interfaceC37233x;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
                return new AnonymousClass2(this.$deferred, interfaceC35446e);
            }

            @Override // q50.InterfaceC39214p
            public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super T> interfaceC35446e) {
                return ((AnonymousClass2) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM143544l = C35460b.m143544l();
                int i11 = this.label;
                if (i11 != 0) {
                    if (i11 == 1) {
                        C35328a1.m140697n(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj);
                InterfaceC37233x<T> interfaceC37233x = this.$deferred;
                this.label = 1;
                Object objMo153160i = interfaceC37233x.mo153160i(this);
                if (objMo153160i == objM143544l) {
                    return objM143544l;
                }
                return objMo153160i;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C19761(InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super C19761> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$block = interfaceC39214p;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            C19761 c19761 = new C19761(this.$block, interfaceC35446e);
            c19761.L$0 = obj;
            return c19761;
        }

        @Override // q50.InterfaceC39214p
        public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super T> interfaceC35446e) {
            return ((C19761) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                InterfaceC35450i.b bVar = ((InterfaceC37110o0) this.L$0).getCoroutineContext().get(InterfaceC35447f.f133496v0);
                C35645f0.m144273m(bVar);
                InterfaceC35447f interfaceC35447f = (InterfaceC35447f) bVar;
                InterfaceC37233x interfaceC37233xM153193c = C37241z.m153193c(null, 1, null);
                C37017h.m152346d(C37223u1.f137569a, interfaceC35447f, CoroutineStart.UNDISPATCHED, new AnonymousClass1(interfaceC37233xM153193c, this.$block, null));
                while (!interfaceC37233xM153193c.isCompleted()) {
                    try {
                        return C37017h.m152348f(interfaceC35447f, new AnonymousClass2(interfaceC37233xM153193c, null));
                    } catch (InterruptedException unused) {
                    }
                }
                return interfaceC37233xM153193c.mo153159h();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static final <T> T runBlockingUninterruptible(@NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> block) {
        C35645f0.m144276p(block, "block");
        Thread.interrupted();
        return (T) C37022i.m152384b(null, new C19761(block, null), 1, null);
    }
}
