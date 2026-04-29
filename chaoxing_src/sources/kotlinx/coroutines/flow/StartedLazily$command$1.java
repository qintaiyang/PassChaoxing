package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.StartedLazily$command$1", m135786f = "SharingStarted.kt", m135787i = {}, m135788l = {InterfaceC32369r.f125149I0}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class StartedLazily$command$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC36952f<? super SharingCommand>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36991u<Integer> $subscriptionCount;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.flow.StartedLazily$command$1$1 */
    public static final class C369441<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ Ref.BooleanRef f137068a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC36952f<SharingCommand> f137069b;

        /* JADX WARN: Multi-variable type inference failed */
        public C369441(Ref.BooleanRef booleanRef, InterfaceC36952f<? super SharingCommand> interfaceC36952f) {
            this.f137068a = booleanRef;
            this.f137069b = interfaceC36952f;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Nullable
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object m152058a(int i11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
            StartedLazily$command$1$1$emit$1 startedLazily$command$1$1$emit$1;
            if (interfaceC35446e instanceof StartedLazily$command$1$1$emit$1) {
                startedLazily$command$1$1$emit$1 = (StartedLazily$command$1$1$emit$1) interfaceC35446e;
                int i12 = startedLazily$command$1$1$emit$1.label;
                if ((i12 & Integer.MIN_VALUE) != 0) {
                    startedLazily$command$1$1$emit$1.label = i12 - Integer.MIN_VALUE;
                } else {
                    startedLazily$command$1$1$emit$1 = new StartedLazily$command$1$1$emit$1(this, interfaceC35446e);
                }
            }
            Object obj = startedLazily$command$1$1$emit$1.result;
            Object objM143544l = C35460b.m143544l();
            int i13 = startedLazily$command$1$1$emit$1.label;
            if (i13 == 0) {
                C35328a1.m140697n(obj);
                if (i11 > 0) {
                    Ref.BooleanRef booleanRef = this.f137068a;
                    if (!booleanRef.element) {
                        booleanRef.element = true;
                        InterfaceC36952f<SharingCommand> interfaceC36952f = this.f137069b;
                        SharingCommand sharingCommand = SharingCommand.START;
                        startedLazily$command$1$1$emit$1.label = 1;
                        if (interfaceC36952f.emit(sharingCommand, startedLazily$command$1$1$emit$1) == objM143544l) {
                            return objM143544l;
                        }
                    }
                }
                return C35487h2.f133515a;
            }
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            return C35487h2.f133515a;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC35446e interfaceC35446e) {
            return m152058a(((Number) obj).intValue(), interfaceC35446e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartedLazily$command$1(InterfaceC36991u<Integer> interfaceC36991u, InterfaceC35446e<? super StartedLazily$command$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$subscriptionCount = interfaceC36991u;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        StartedLazily$command$1 startedLazily$command$1 = new StartedLazily$command$1(this.$subscriptionCount, interfaceC35446e);
        startedLazily$command$1.L$0 = obj;
        return startedLazily$command$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36952f<? super SharingCommand> interfaceC36952f, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((StartedLazily$command$1) create(interfaceC36952f, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
        } else {
            C35328a1.m140697n(obj);
            InterfaceC36952f interfaceC36952f = (InterfaceC36952f) this.L$0;
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            InterfaceC36991u<Integer> interfaceC36991u = this.$subscriptionCount;
            C369441 c369441 = new C369441(booleanRef, interfaceC36952f);
            this.label = 1;
            if (interfaceC36991u.collect(c369441, this) == objM143544l) {
                return objM143544l;
            }
        }
        throw new KotlinNothingValueException();
    }
}
