package androidx.room;

import android.database.SQLException;
import androidx.room.Transactor;
import h50.InterfaceC33546d;
import java.util.Set;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35424v1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", m135786f = "InvalidationTracker.kt", m135787i = {0}, m135788l = {413, 420}, m135789m = "invokeSuspend", m135790n = {"connection"}, m135791s = {"L$0"})
/* renamed from: androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C1956xcf25c6f6 extends SuspendLambda implements InterfaceC39214p<Transactor, InterfaceC35446e<? super Set<? extends Integer>>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TriggerBasedInvalidationTracker this$0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1", m135786f = "InvalidationTracker.kt", m135787i = {}, m135788l = {421}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements InterfaceC39214p<TransactionScope<Set<? extends Integer>>, InterfaceC35446e<? super Set<? extends Integer>>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ TriggerBasedInvalidationTracker this$0;

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(TransactionScope<Set<Integer>> transactionScope, InterfaceC35446e<? super Set<Integer>> interfaceC35446e) {
            return ((AnonymousClass1) create(transactionScope, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, InterfaceC35446e<? super AnonymousClass1> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.this$0 = triggerBasedInvalidationTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, interfaceC35446e);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // q50.InterfaceC39214p
        public /* bridge */ /* synthetic */ Object invoke(TransactionScope<Set<? extends Integer>> transactionScope, InterfaceC35446e<? super Set<? extends Integer>> interfaceC35446e) {
            return invoke2((TransactionScope<Set<Integer>>) transactionScope, (InterfaceC35446e<? super Set<Integer>>) interfaceC35446e);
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
            TransactionScope transactionScope = (TransactionScope) this.L$0;
            TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = this.this$0;
            this.label = 1;
            Object objCheckInvalidatedTables = triggerBasedInvalidationTracker.checkInvalidatedTables(transactionScope, this);
            if (objCheckInvalidatedTables == objM143544l) {
                return objM143544l;
            }
            return objCheckInvalidatedTables;
        }
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Transactor transactor, InterfaceC35446e<? super Set<Integer>> interfaceC35446e) {
        return ((C1956xcf25c6f6) create(transactor, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1956xcf25c6f6(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, InterfaceC35446e<? super C1956xcf25c6f6> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.this$0 = triggerBasedInvalidationTracker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        C1956xcf25c6f6 c1956xcf25c6f6 = new C1956xcf25c6f6(this.this$0, interfaceC35446e);
        c1956xcf25c6f6.L$0 = obj;
        return c1956xcf25c6f6;
    }

    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ Object invoke(Transactor transactor, InterfaceC35446e<? super Set<? extends Integer>> interfaceC35446e) {
        return invoke2(transactor, (InterfaceC35446e<? super Set<Integer>>) interfaceC35446e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r7 == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Transactor transactor;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        C35328a1.m140697n(obj);
                        return (Set) obj;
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
                return C35424v1.m143436k();
            }
            Transactor.SQLiteTransactionType sQLiteTransactionType = Transactor.SQLiteTransactionType.IMMEDIATE;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.L$0 = null;
            this.label = 2;
            obj = transactor.withTransaction(sQLiteTransactionType, anonymousClass1, this);
        } catch (SQLException unused) {
            return C35424v1.m143436k();
        }
    }
}
