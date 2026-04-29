package androidx.room;

import androidx.room.ObservedTableStates;
import androidx.room.Transactor;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", m135786f = "InvalidationTracker.kt", m135787i = {0}, m135788l = {301, 309}, m135789m = "invokeSuspend", m135790n = {"connection"}, m135791s = {"L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TriggerBasedInvalidationTracker$syncTriggers$2$1 extends SuspendLambda implements InterfaceC39214p<Transactor, InterfaceC35446e<? super C35487h2>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TriggerBasedInvalidationTracker this$0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,604:1\n13467#2,3:605\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/TriggerBasedInvalidationTracker$syncTriggers$2$1$1\n*L\n310#1:605,3\n*E\n"})
    @InterfaceC33546d(m135785c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1", m135786f = "InvalidationTracker.kt", m135787i = {0, 0, 1, 1}, m135788l = {313, 314}, m135789m = "invokeSuspend", m135790n = {"$this$forEachIndexed$iv", "index$iv", "$this$forEachIndexed$iv", "index$iv"}, m135791s = {"L$0", "I$0", "L$0", "I$0"})
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1 */
    public static final class C19591 extends SuspendLambda implements InterfaceC39214p<TransactionScope<C35487h2>, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ Transactor $connection;
        final /* synthetic */ ObservedTableStates.ObserveOp[] $tablesToSync;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ TriggerBasedInvalidationTracker this$0;

        @Override // q50.InterfaceC39214p
        public final Object invoke(TransactionScope<C35487h2> transactionScope, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C19591) create(transactionScope, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ObservedTableStates.ObserveOp.values().length];
                try {
                    iArr[ObservedTableStates.ObserveOp.NO_OP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ObservedTableStates.ObserveOp.ADD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ObservedTableStates.ObserveOp.REMOVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19591(ObservedTableStates.ObserveOp[] observeOpArr, TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, Transactor transactor, InterfaceC35446e<? super C19591> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$tablesToSync = observeOpArr;
            this.this$0 = triggerBasedInvalidationTracker;
            this.$connection = transactor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            return new C19591(this.$tablesToSync, this.this$0, this.$connection, interfaceC35446e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
        
            if (r7.startTrackingTable(r12, r6, r11) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
        
            r6 = r12;
            r5 = r9;
         */
        /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0087 -> B:27:0x0088). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i11;
            ObservedTableStates.ObserveOp[] observeOpArr;
            TriggerBasedInvalidationTracker triggerBasedInvalidationTracker;
            Transactor transactor;
            int i12;
            int i13;
            Object objM143544l = C35460b.m143544l();
            int i14 = this.label;
            if (i14 != 0) {
                if (i14 == 1 || i14 == 2) {
                    i12 = this.I$2;
                    i13 = this.I$1;
                    int i15 = this.I$0;
                    Transactor transactor2 = (Transactor) this.L$2;
                    triggerBasedInvalidationTracker = (TriggerBasedInvalidationTracker) this.L$1;
                    observeOpArr = (ObservedTableStates.ObserveOp[]) this.L$0;
                    C35328a1.m140697n(obj);
                    transactor = transactor2;
                    i11 = i15;
                    i13++;
                    if (i13 >= i12) {
                        int i16 = i11 + 1;
                        int i17 = WhenMappings.$EnumSwitchMapping$0[observeOpArr[i13].ordinal()];
                        if (i17 != 1) {
                            if (i17 != 2) {
                                if (i17 == 3) {
                                    this.L$0 = observeOpArr;
                                    this.L$1 = triggerBasedInvalidationTracker;
                                    this.L$2 = transactor;
                                    this.I$0 = i16;
                                    this.I$1 = i13;
                                    this.I$2 = i12;
                                    this.label = 2;
                                    if (triggerBasedInvalidationTracker.stopTrackingTable(transactor, i11, this) != objM143544l) {
                                        transactor2 = transactor;
                                        i15 = i16;
                                        transactor = transactor2;
                                        i11 = i15;
                                    }
                                    return objM143544l;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            this.L$0 = observeOpArr;
                            this.L$1 = triggerBasedInvalidationTracker;
                            this.L$2 = transactor;
                            this.I$0 = i16;
                            this.I$1 = i13;
                            this.I$2 = i12;
                            this.label = 1;
                            i13++;
                            if (i13 >= i12) {
                            }
                        } else {
                            i11 = i16;
                            i13++;
                            if (i13 >= i12) {
                                return C35487h2.f133515a;
                            }
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                ObservedTableStates.ObserveOp[] observeOpArr2 = this.$tablesToSync;
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker2 = this.this$0;
                Transactor transactor3 = this.$connection;
                int length = observeOpArr2.length;
                i11 = 0;
                observeOpArr = observeOpArr2;
                triggerBasedInvalidationTracker = triggerBasedInvalidationTracker2;
                transactor = transactor3;
                i12 = length;
                i13 = 0;
                if (i13 >= i12) {
                }
            }
        }
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(Transactor transactor, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((TriggerBasedInvalidationTracker$syncTriggers$2$1) create(transactor, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$syncTriggers$2$1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, InterfaceC35446e<? super TriggerBasedInvalidationTracker$syncTriggers$2$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = triggerBasedInvalidationTracker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        TriggerBasedInvalidationTracker$syncTriggers$2$1 triggerBasedInvalidationTracker$syncTriggers$2$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1(this.this$0, interfaceC35446e);
        triggerBasedInvalidationTracker$syncTriggers$2$1.L$0 = obj;
        return triggerBasedInvalidationTracker$syncTriggers$2$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r1.withTransaction(r3, r4, r7) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Transactor transactor;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    C35328a1.m140697n(obj);
                    return C35487h2.f133515a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            transactor = (Transactor) this.L$0;
            C35328a1.m140697n(obj);
        } else {
            C35328a1.m140697n(obj);
            transactor = (Transactor) this.L$0;
            this.L$0 = transactor;
            this.label = 1;
            obj = transactor.inTransaction(this);
            if (obj != objM143544l) {
            }
            return objM143544l;
        }
        if (((Boolean) obj).booleanValue()) {
            return C35487h2.f133515a;
        }
        ObservedTableStates.ObserveOp[] tablesToSync$room_runtime_release = this.this$0.observedTableStates.getTablesToSync$room_runtime_release();
        if (tablesToSync$room_runtime_release != null) {
            Transactor.SQLiteTransactionType sQLiteTransactionType = Transactor.SQLiteTransactionType.IMMEDIATE;
            C19591 c19591 = new C19591(tablesToSync$room_runtime_release, this.this$0, transactor, null);
            this.L$0 = null;
            this.label = 2;
        }
        return C35487h2.f133515a;
    }
}
