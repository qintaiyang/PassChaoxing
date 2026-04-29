package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", m135786f = "SharingStarted.kt", m135787i = {1, 2, 3}, m135788l = {InterfaceC32369r.f125198e1, 180, InterfaceC32369r.f125210i1, InterfaceC32369r.f125213j1, 185}, m135789m = "invokeSuspend", m135790n = {"$this$transformLatest", "$this$transformLatest", "$this$transformLatest"}, m135791s = {"L$0", "L$0", "L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class StartedWhileSubscribed$command$1 extends SuspendLambda implements InterfaceC39215q<InterfaceC36952f<? super SharingCommand>, Integer, InterfaceC35446e<? super C35487h2>, Object> {
    /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StartedWhileSubscribed this$0;

    @Override // q50.InterfaceC39215q
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC36952f<? super SharingCommand> interfaceC36952f, Integer num, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return invoke(interfaceC36952f, num.intValue(), interfaceC35446e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartedWhileSubscribed$command$1(StartedWhileSubscribed startedWhileSubscribed, InterfaceC35446e<? super StartedWhileSubscribed$command$1> interfaceC35446e) {
        super(3, interfaceC35446e);
        this.this$0 = startedWhileSubscribed;
    }

    @Nullable
    public final Object invoke(@NotNull InterfaceC36952f<? super SharingCommand> interfaceC36952f, int i11, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(this.this$0, interfaceC35446e);
        startedWhileSubscribed$command$1.L$0 = interfaceC36952f;
        startedWhileSubscribed$command$1.I$0 = i11;
        return startedWhileSubscribed$command$1.invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r1.emit(r10, r9) == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009a, code lost:
    
        if (r1.emit(r10, r9) != r0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f A[PHI: r1
  0x008f: PHI (r1v5 kotlinx.coroutines.flow.f) = (r1v3 kotlinx.coroutines.flow.f), (r1v4 kotlinx.coroutines.flow.f), (r1v11 kotlinx.coroutines.flow.f) binds: [B:25:0x006f, B:30:0x008c, B:12:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        InterfaceC36952f interfaceC36952f;
        long j11;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            interfaceC36952f = (InterfaceC36952f) this.L$0;
                            C35328a1.m140697n(obj);
                            SharingCommand sharingCommand = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                            this.L$0 = null;
                            this.label = 5;
                        }
                    } else {
                        interfaceC36952f = (InterfaceC36952f) this.L$0;
                        C35328a1.m140697n(obj);
                        j11 = this.this$0.f137071c;
                        this.L$0 = interfaceC36952f;
                        this.label = 4;
                        if (DelayKt.m151018b(j11, this) != objM143544l) {
                            SharingCommand sharingCommand2 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                            this.L$0 = null;
                            this.label = 5;
                        }
                        return objM143544l;
                    }
                } else {
                    interfaceC36952f = (InterfaceC36952f) this.L$0;
                    C35328a1.m140697n(obj);
                    if (this.this$0.f137071c <= 0) {
                        SharingCommand sharingCommand3 = SharingCommand.STOP;
                        this.L$0 = interfaceC36952f;
                        this.label = 3;
                        if (interfaceC36952f.emit(sharingCommand3, this) != objM143544l) {
                            j11 = this.this$0.f137071c;
                            this.L$0 = interfaceC36952f;
                            this.label = 4;
                            if (DelayKt.m151018b(j11, this) != objM143544l) {
                            }
                        }
                    }
                    return objM143544l;
                }
            }
            C35328a1.m140697n(obj);
            return C35487h2.f133515a;
        }
        C35328a1.m140697n(obj);
        interfaceC36952f = (InterfaceC36952f) this.L$0;
        if (this.I$0 <= 0) {
            long j12 = this.this$0.f137070b;
            this.L$0 = interfaceC36952f;
            this.label = 2;
            if (DelayKt.m151018b(j12, this) != objM143544l) {
                if (this.this$0.f137071c <= 0) {
                }
            }
        } else {
            SharingCommand sharingCommand4 = SharingCommand.START;
            this.label = 1;
        }
        return objM143544l;
    }
}
