package kotlinx.coroutines.flow;

import com.landicorp.android.band.openmobileapi.service.security.gpac.dataobjects.AR_DO;
import h50.C33543a;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.flow.InterfaceC36988r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", m135786f = "Share.kt", m135787i = {}, m135788l = {214, 218, 219, 225}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ShareKt$launchSharing$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ T $initialValue;
    final /* synthetic */ InterfaceC36955i<T> $shared;
    final /* synthetic */ InterfaceC36988r $started;
    final /* synthetic */ InterfaceC36951e<T> $upstream;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", m135786f = "Share.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1 */
    public static final class C369051 extends SuspendLambda implements InterfaceC39214p<Integer, InterfaceC35446e<? super Boolean>, Object> {
        /* synthetic */ int I$0;
        int label;

        public C369051(InterfaceC35446e<? super C369051> interfaceC35446e) {
            super(2, interfaceC35446e);
        }

        @Nullable
        public final Object invoke(int i11, @Nullable InterfaceC35446e<? super Boolean> interfaceC35446e) {
            return ((C369051) create(Integer.valueOf(i11), interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            C369051 c369051 = new C369051(interfaceC35446e);
            c369051.I$0 = ((Number) obj).intValue();
            return c369051;
        }

        @Override // q50.InterfaceC39214p
        public /* bridge */ /* synthetic */ Object invoke(Integer num, InterfaceC35446e<? super Boolean> interfaceC35446e) {
            return invoke(num.intValue(), interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            boolean z11;
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                if (this.I$0 > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                return C33543a.m135777a(z11);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", m135786f = "Share.kt", m135787i = {}, m135788l = {AR_DO._TAG}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2 */
    public static final class C369062 extends SuspendLambda implements InterfaceC39214p<SharingCommand, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ T $initialValue;
        final /* synthetic */ InterfaceC36955i<T> $shared;
        final /* synthetic */ InterfaceC36951e<T> $upstream;
        /* synthetic */ Object L$0;
        int label;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f136994a;

            static {
                int[] iArr = new int[SharingCommand.values().length];
                try {
                    iArr[SharingCommand.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SharingCommand.STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SharingCommand.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f136994a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C369062(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC36955i<T> interfaceC36955i, T t11, InterfaceC35446e<? super C369062> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$upstream = interfaceC36951e;
            this.$shared = interfaceC36955i;
            this.$initialValue = t11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            C369062 c369062 = new C369062(this.$upstream, this.$shared, this.$initialValue, interfaceC35446e);
            c369062.L$0 = obj;
            return c369062;
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull SharingCommand sharingCommand, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C369062) create(sharingCommand, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                int i12 = a.f136994a[((SharingCommand) this.L$0).ordinal()];
                if (i12 != 1) {
                    if (i12 == 3) {
                        T t11 = this.$initialValue;
                        if (t11 == C36985o.f137139a) {
                            this.$shared.mo152051b();
                        } else {
                            this.$shared.mo152054e(t11);
                        }
                    }
                } else {
                    InterfaceC36951e<T> interfaceC36951e = this.$upstream;
                    InterfaceC36952f interfaceC36952f = this.$shared;
                    this.label = 1;
                    if (interfaceC36951e.collect(interfaceC36952f, this) == objM143544l) {
                        return objM143544l;
                    }
                }
            }
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ShareKt$launchSharing$1(InterfaceC36988r interfaceC36988r, InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC36955i<T> interfaceC36955i, T t11, InterfaceC35446e<? super FlowKt__ShareKt$launchSharing$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$started = interfaceC36988r;
        this.$upstream = interfaceC36951e;
        this.$shared = interfaceC36955i;
        this.$initialValue = t11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        return new FlowKt__ShareKt$launchSharing$1(this.$started, this.$upstream, this.$shared, this.$initialValue, interfaceC35446e);
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FlowKt__ShareKt$launchSharing$1) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (r8.collect(r1, r7) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        if (r8.collect(r1, r7) != r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008b, code lost:
    
        if (kotlinx.coroutines.flow.C36953g.m152071A(r8, r1, r7) == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3 && i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    C35328a1.m140697n(obj);
                    InterfaceC36951e<T> interfaceC36951e = this.$upstream;
                    InterfaceC36952f interfaceC36952f = this.$shared;
                    this.label = 3;
                }
            }
            C35328a1.m140697n(obj);
            return C35487h2.f133515a;
        }
        C35328a1.m140697n(obj);
        InterfaceC36988r interfaceC36988r = this.$started;
        InterfaceC36988r.a aVar = InterfaceC36988r.f137146a;
        if (interfaceC36988r == aVar.m152295c()) {
            InterfaceC36951e<T> interfaceC36951e2 = this.$upstream;
            InterfaceC36952f interfaceC36952f2 = this.$shared;
            this.label = 1;
        } else {
            if (this.$started == aVar.m152296d()) {
                InterfaceC36991u<Integer> interfaceC36991uM152243f = this.$shared.m152243f();
                C369051 c369051 = new C369051(null);
                this.label = 2;
                if (C36953g.m152221v0(interfaceC36991uM152243f, c369051, this) != objM143544l) {
                    InterfaceC36951e<T> interfaceC36951e3 = this.$upstream;
                    InterfaceC36952f interfaceC36952f3 = this.$shared;
                    this.label = 3;
                }
            } else {
                InterfaceC36951e interfaceC36951eM152174g0 = C36953g.m152174g0(this.$started.mo152057a(this.$shared.m152243f()));
                C369062 c369062 = new C369062(this.$upstream, this.$shared, this.$initialValue, null);
                this.label = 4;
            }
            return objM143544l;
        }
    }
}
