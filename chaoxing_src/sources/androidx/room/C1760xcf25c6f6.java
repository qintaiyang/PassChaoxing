package androidx.room;

import android.database.SQLException;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.room.Transactor;
import java.util.Set;
import kotlin.a1;
import kotlin.collections.v1;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.h2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@h50.d(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", f = "InvalidationTracker.kt", i = {0}, l = {413, TypedValues.CycleType.TYPE_EASING}, m = "invokeSuspend", n = {"connection"}, s = {"L$0"})
/* renamed from: androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C1760xcf25c6f6 extends SuspendLambda implements q50.p<Transactor, kotlin.coroutines.e<? super Set<? extends Integer>>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TriggerBasedInvalidationTracker this$0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @h50.d(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1", f = "InvalidationTracker.kt", i = {}, l = {TypedValues.CycleType.TYPE_WAVE_SHAPE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements q50.p<TransactionScope<Set<? extends Integer>>, kotlin.coroutines.e<? super Set<? extends Integer>>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ TriggerBasedInvalidationTracker this$0;

        public final Object invoke(TransactionScope<Set<Integer>> transactionScope, kotlin.coroutines.e<? super Set<Integer>> eVar) {
            return create(transactionScope, eVar).invokeSuspend(h2.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.this$0 = triggerBasedInvalidationTracker;
        }

        public final kotlin.coroutines.e<h2> create(Object obj, kotlin.coroutines.e<?> eVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, eVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            Object objL = kotlin.coroutines.intrinsics.b.l();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    a1.n(obj);
                    return obj;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a1.n(obj);
            TransactionScope transactionScope = (TransactionScope) this.L$0;
            TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = this.this$0;
            this.label = 1;
            Object objCheckInvalidatedTables = triggerBasedInvalidationTracker.checkInvalidatedTables(transactionScope, this);
            if (objCheckInvalidatedTables == objL) {
                return objL;
            }
            return objCheckInvalidatedTables;
        }
    }

    public final Object invoke(Transactor transactor, kotlin.coroutines.e<? super Set<Integer>> eVar) {
        return create(transactor, eVar).invokeSuspend(h2.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1760xcf25c6f6(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, kotlin.coroutines.e<? super C1760xcf25c6f6> eVar) {
        super(2, eVar);
        this.this$0 = triggerBasedInvalidationTracker;
    }

    public final kotlin.coroutines.e<h2> create(Object obj, kotlin.coroutines.e<?> eVar) {
        C1760xcf25c6f6 c1760xcf25c6f6 = new C1760xcf25c6f6(this.this$0, eVar);
        c1760xcf25c6f6.L$0 = obj;
        return c1760xcf25c6f6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        if (r7 == r0) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Transactor transactor;
        Object objL = kotlin.coroutines.intrinsics.b.l();
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        a1.n(obj);
                        return (Set) obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                transactor = (Transactor) this.L$0;
                a1.n(obj);
            } else {
                a1.n(obj);
                transactor = (Transactor) this.L$0;
                this.L$0 = transactor;
                this.label = 1;
                obj = transactor.inTransaction(this);
                if (obj != objL) {
                }
                return objL;
            }
            if (((Boolean) obj).booleanValue()) {
                return v1.k();
            }
            Transactor.SQLiteTransactionType sQLiteTransactionType = Transactor.SQLiteTransactionType.IMMEDIATE;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.L$0 = null;
            this.label = 2;
            obj = transactor.withTransaction(sQLiteTransactionType, anonymousClass1, this);
        } catch (SQLException unused) {
            return v1.k();
        }
    }
}
