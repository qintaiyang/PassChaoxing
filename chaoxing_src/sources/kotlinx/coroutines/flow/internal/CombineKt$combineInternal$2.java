package kotlinx.coroutines.flow.internal;

import h50.InterfaceC33546d;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35407q;
import kotlin.collections.C35435z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.C36815i;
import kotlinx.coroutines.channels.C36816j;
import kotlinx.coroutines.channels.InterfaceC36813g;
import kotlinx.coroutines.channels.InterfaceC36825s;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", m135786f = "Combine.kt", m135787i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, m135788l = {54, 76, 79}, m135789m = "invokeSuspend", m135790n = {"latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch", "latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch", "latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch"}, m135791s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CombineKt$combineInternal$2 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC39199a<T[]> $arrayFactory;
    final /* synthetic */ InterfaceC36951e<T>[] $flows;
    final /* synthetic */ InterfaceC36952f<R> $this_combineInternal;
    final /* synthetic */ InterfaceC39215q<InterfaceC36952f<? super R>, T[], InterfaceC35446e<? super C35487h2>, Object> $transform;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", m135786f = "Combine.kt", m135787i = {}, m135788l = {31}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1 */
    public static final class C369601 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ InterfaceC36951e<T>[] $flows;

        /* renamed from: $i */
        final /* synthetic */ int f137103$i;
        final /* synthetic */ AtomicInteger $nonClosed;
        final /* synthetic */ InterfaceC36813g<C35435z0<Object>> $resultChannel;
        int label;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC36952f {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC36813g<C35435z0<Object>> f137104a;

            /* renamed from: b */
            public final /* synthetic */ int f137105b;

            public AnonymousClass1(InterfaceC36813g<C35435z0<Object>> interfaceC36813g, int i11) {
                this.f137104a = interfaceC36813g;
                this.f137105b = i11;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
            
                if (kotlinx.coroutines.C37123q3.m152741a(r0) == r1) goto L21;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.InterfaceC36952f
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
                CombineKt$combineInternal$2$1$1$emit$1 combineKt$combineInternal$2$1$1$emit$1;
                if (interfaceC35446e instanceof CombineKt$combineInternal$2$1$1$emit$1) {
                    combineKt$combineInternal$2$1$1$emit$1 = (CombineKt$combineInternal$2$1$1$emit$1) interfaceC35446e;
                    int i11 = combineKt$combineInternal$2$1$1$emit$1.label;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        combineKt$combineInternal$2$1$1$emit$1.label = i11 - Integer.MIN_VALUE;
                    } else {
                        combineKt$combineInternal$2$1$1$emit$1 = new CombineKt$combineInternal$2$1$1$emit$1(this, interfaceC35446e);
                    }
                }
                Object obj = combineKt$combineInternal$2$1$1$emit$1.result;
                Object objM143544l = C35460b.m143544l();
                int i12 = combineKt$combineInternal$2$1$1$emit$1.label;
                if (i12 == 0) {
                    C35328a1.m140697n(obj);
                    InterfaceC36813g<C35435z0<Object>> interfaceC36813g = this.f137104a;
                    C35435z0<Object> c35435z0 = new C35435z0<>(this.f137105b, t11);
                    combineKt$combineInternal$2$1$1$emit$1.label = 1;
                    if (interfaceC36813g.mo151192x(c35435z0, combineKt$combineInternal$2$1$1$emit$1) != objM143544l) {
                    }
                    return objM143544l;
                }
                if (i12 != 1) {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C35328a1.m140697n(obj);
                    return C35487h2.f133515a;
                }
                C35328a1.m140697n(obj);
                combineKt$combineInternal$2$1$1$emit$1.label = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C369601(InterfaceC36951e<? extends T>[] interfaceC36951eArr, int i11, AtomicInteger atomicInteger, InterfaceC36813g<C35435z0<Object>> interfaceC36813g, InterfaceC35446e<? super C369601> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$flows = interfaceC36951eArr;
            this.f137103$i = i11;
            this.$nonClosed = atomicInteger;
            this.$resultChannel = interfaceC36813g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            return new C369601(this.$flows, this.f137103$i, this.$nonClosed, this.$resultChannel, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C369601) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            AtomicInteger atomicInteger;
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        C35328a1.m140697n(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    C35328a1.m140697n(obj);
                    InterfaceC36951e[] interfaceC36951eArr = this.$flows;
                    int i12 = this.f137103$i;
                    InterfaceC36951e interfaceC36951e = interfaceC36951eArr[i12];
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$resultChannel, i12);
                    this.label = 1;
                    if (interfaceC36951e.collect(anonymousClass1, this) == objM143544l) {
                        return objM143544l;
                    }
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    InterfaceC36825s.a.m151612a(this.$resultChannel, null, 1, null);
                }
                return C35487h2.f133515a;
            } finally {
                if (this.$nonClosed.decrementAndGet() == 0) {
                    InterfaceC36825s.a.m151612a(this.$resultChannel, null, 1, null);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CombineKt$combineInternal$2(InterfaceC36951e<? extends T>[] interfaceC36951eArr, InterfaceC39199a<T[]> interfaceC39199a, InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T[], ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q, InterfaceC36952f<? super R> interfaceC36952f, InterfaceC35446e<? super CombineKt$combineInternal$2> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$flows = interfaceC36951eArr;
        this.$arrayFactory = interfaceC39199a;
        this.$transform = interfaceC39215q;
        this.$this_combineInternal = interfaceC36952f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(this.$flows, this.$arrayFactory, this.$transform, this.$this_combineInternal, interfaceC35446e);
        combineKt$combineInternal$2.L$0 = obj;
        return combineKt$combineInternal$2;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((CombineKt$combineInternal$2) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0106, code lost:
    
        if (r10.invoke(r11, r9, r21) == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0126, code lost:
    
        if (r11.invoke(r12, r10, r21) == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0129, code lost:
    
        if (r6 != 0) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1 A[LOOP:0: B:28:0x00c1->B:47:?, LOOP_START, PHI: r6 r10
  0x00c1: PHI (r6v4 int) = (r6v3 int), (r6v5 int) binds: [B:25:0x00bc, B:47:?] A[DONT_GENERATE, DONT_INLINE]
  0x00c1: PHI (r10v5 kotlin.collections.z0) = (r10v4 kotlin.collections.z0), (r10v12 kotlin.collections.z0) binds: [B:25:0x00bc, B:47:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0106 -> B:44:0x0129). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0126 -> B:44:0x0129). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        int length;
        int i11;
        byte[] bArr;
        Object[] objArr;
        InterfaceC36813g interfaceC36813g;
        Object objMo151304o;
        Object[] objArr2;
        byte[] bArr2;
        int i12;
        int i13;
        C35435z0 c35435z0;
        Object objM143544l = C35460b.m143544l();
        int i14 = this.label;
        if (i14 == 0) {
            C35328a1.m140697n(obj);
            InterfaceC37110o0 interfaceC37110o0 = (InterfaceC37110o0) this.L$0;
            length = this.$flows.length;
            if (length == 0) {
                return C35487h2.f133515a;
            }
            Object[] objArr3 = new Object[length];
            C35407q.m142954V1(objArr3, C36976l.f137129b, 0, 0, 6, null);
            InterfaceC36813g interfaceC36813gM151497d = C36815i.m151497d(length, null, null, 6, null);
            AtomicInteger atomicInteger = new AtomicInteger(length);
            i11 = 0;
            int i15 = 0;
            while (i15 < length) {
                AtomicInteger atomicInteger2 = atomicInteger;
                C37084j.m152652f(interfaceC37110o0, null, null, new C369601(this.$flows, i15, atomicInteger2, interfaceC36813gM151497d, null), 3, null);
                i15++;
                atomicInteger = atomicInteger2;
            }
            bArr = new byte[length];
            objArr = objArr3;
            interfaceC36813g = interfaceC36813gM151497d;
            byte b11 = (byte) (i11 + 1);
            this.L$0 = objArr;
            this.L$1 = interfaceC36813g;
            this.L$2 = bArr;
            this.I$0 = length;
            this.I$1 = b11;
            this.label = 1;
            objMo151304o = interfaceC36813g.mo151304o(this);
            if (objMo151304o != objM143544l) {
            }
            return objM143544l;
        }
        if (i14 != 1) {
            if (i14 != 2 && i14 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i13 = this.I$1;
            i12 = this.I$0;
            bArr2 = (byte[]) this.L$2;
            interfaceC36813g = (InterfaceC36813g) this.L$1;
            objArr2 = (Object[]) this.L$0;
            C35328a1.m140697n(obj);
            i11 = i13;
            length = i12;
            bArr = bArr2;
            objArr = objArr2;
            byte b112 = (byte) (i11 + 1);
            this.L$0 = objArr;
            this.L$1 = interfaceC36813g;
            this.L$2 = bArr;
            this.I$0 = length;
            this.I$1 = b112;
            this.label = 1;
            objMo151304o = interfaceC36813g.mo151304o(this);
            if (objMo151304o != objM143544l) {
                byte[] bArr3 = bArr;
                i12 = length;
                i13 = b112;
                objArr2 = objArr;
                bArr2 = bArr3;
                c35435z0 = (C35435z0) C36816j.m151509h(objMo151304o);
                if (c35435z0 != null) {
                    return C35487h2.f133515a;
                }
                while (true) {
                    int iM143476e = c35435z0.m143476e();
                    Object obj2 = objArr2[iM143476e];
                    objArr2[iM143476e] = c35435z0.m143477f();
                    if (obj2 == C36976l.f137129b) {
                        i12--;
                    }
                    if (bArr2[iM143476e] != i13) {
                        bArr2[iM143476e] = (byte) i13;
                        c35435z0 = (C35435z0) C36816j.m151509h(interfaceC36813g.mo151296l());
                        if (c35435z0 == null) {
                            if (i12 == 0) {
                            }
                        }
                    } else if (i12 == 0) {
                        Object[] objArr4 = (Object[]) this.$arrayFactory.invoke();
                        if (objArr4 == null) {
                            InterfaceC39215q<InterfaceC36952f<? super R>, T[], InterfaceC35446e<? super C35487h2>, Object> interfaceC39215q = this.$transform;
                            Object obj3 = this.$this_combineInternal;
                            this.L$0 = objArr2;
                            this.L$1 = interfaceC36813g;
                            this.L$2 = bArr2;
                            this.I$0 = i12;
                            this.I$1 = i13;
                            this.label = 2;
                        } else {
                            C35407q.m142888K0(objArr2, objArr4, 0, 0, 0, 14, null);
                            InterfaceC39215q<InterfaceC36952f<? super R>, T[], InterfaceC35446e<? super C35487h2>, Object> interfaceC39215q2 = this.$transform;
                            Object obj4 = this.$this_combineInternal;
                            this.L$0 = objArr2;
                            this.L$1 = interfaceC36813g;
                            this.L$2 = bArr2;
                            this.I$0 = i12;
                            this.I$1 = i13;
                            this.label = 3;
                        }
                    }
                    byte b1122 = (byte) (i11 + 1);
                    this.L$0 = objArr;
                    this.L$1 = interfaceC36813g;
                    this.L$2 = bArr;
                    this.I$0 = length;
                    this.I$1 = b1122;
                    this.label = 1;
                    objMo151304o = interfaceC36813g.mo151304o(this);
                    if (objMo151304o != objM143544l) {
                    }
                }
            }
            return objM143544l;
        }
        i13 = this.I$1;
        i12 = this.I$0;
        bArr2 = (byte[]) this.L$2;
        interfaceC36813g = (InterfaceC36813g) this.L$1;
        objArr2 = (Object[]) this.L$0;
        C35328a1.m140697n(obj);
        objMo151304o = ((C36816j) obj).m151516o();
        c35435z0 = (C35435z0) C36816j.m151509h(objMo151304o);
        if (c35435z0 != null) {
        }
    }
}
