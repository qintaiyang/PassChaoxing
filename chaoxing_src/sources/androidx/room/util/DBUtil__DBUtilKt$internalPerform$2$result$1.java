package androidx.room.util;

import androidx.room.PooledConnection;
import androidx.room.TransactionScope;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "androidx.room.util.DBUtil__DBUtilKt$internalPerform$2$result$1", m135786f = "DBUtil.kt", m135787i = {}, m135788l = {59}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class DBUtil__DBUtilKt$internalPerform$2$result$1<R> extends SuspendLambda implements InterfaceC39214p<TransactionScope<R>, InterfaceC35446e<? super R>, Object> {
    final /* synthetic */ InterfaceC39214p<PooledConnection, InterfaceC35446e<? super R>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    @Override // q50.InterfaceC39214p
    public final Object invoke(TransactionScope<R> transactionScope, InterfaceC35446e<? super R> interfaceC35446e) {
        return ((DBUtil__DBUtilKt$internalPerform$2$result$1) create(transactionScope, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DBUtil__DBUtilKt$internalPerform$2$result$1(InterfaceC39214p<? super PooledConnection, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super DBUtil__DBUtilKt$internalPerform$2$result$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$block = interfaceC39214p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        DBUtil__DBUtilKt$internalPerform$2$result$1 dBUtil__DBUtilKt$internalPerform$2$result$1 = new DBUtil__DBUtilKt$internalPerform$2$result$1(this.$block, interfaceC35446e);
        dBUtil__DBUtilKt$internalPerform$2$result$1.L$0 = obj;
        return dBUtil__DBUtilKt$internalPerform$2$result$1;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        return this.$block.invoke((TransactionScope) this.L$0, this);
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
        InterfaceC39214p<PooledConnection, InterfaceC35446e<? super R>, Object> interfaceC39214p = this.$block;
        this.label = 1;
        Object objInvoke = interfaceC39214p.invoke(transactionScope, this);
        if (objInvoke == objM143544l) {
            return objM143544l;
        }
        return objInvoke;
    }
}
