package androidx.room;

import kotlin.a1;
import kotlin.coroutines.i;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.h2;
import kotlinx.coroutines.o0;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@h50.d(c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1", f = "RoomDatabase.android.kt", i = {0}, l = {2015}, m = "invokeSuspend", n = {"transactionElement"}, s = {"L$0"})
/* renamed from: androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C1753x2e53b6b3<R> extends SuspendLambda implements q50.p<o0, kotlin.coroutines.e<? super R>, Object> {
    final /* synthetic */ q50.l<kotlin.coroutines.e<? super R>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1753x2e53b6b3(q50.l<? super kotlin.coroutines.e<? super R>, ? extends Object> lVar, kotlin.coroutines.e<? super C1753x2e53b6b3> eVar) {
        super(2, eVar);
        this.$block = lVar;
    }

    public final kotlin.coroutines.e<h2> create(Object obj, kotlin.coroutines.e<?> eVar) {
        C1753x2e53b6b3 c1753x2e53b6b3 = new C1753x2e53b6b3(this.$block, eVar);
        c1753x2e53b6b3.L$0 = obj;
        return c1753x2e53b6b3;
    }

    public final Object invoke(o0 o0Var, kotlin.coroutines.e<? super R> eVar) {
        return create(o0Var, eVar).invokeSuspend(h2.a);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        TransactionElement transactionElement;
        Throwable th;
        Object objL = kotlin.coroutines.intrinsics.b.l();
        int i9 = this.label;
        if (i9 != 0) {
            if (i9 == 1) {
                transactionElement = (TransactionElement) this.L$0;
                try {
                    a1.n(obj);
                    transactionElement.release();
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    transactionElement.release();
                    throw th;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a1.n(obj);
        i.b bVar = ((o0) this.L$0).getCoroutineContext().get(TransactionElement.Key);
        kotlin.jvm.internal.f0.m(bVar);
        TransactionElement transactionElement2 = (TransactionElement) bVar;
        transactionElement2.acquire();
        try {
            q50.l<kotlin.coroutines.e<? super R>, Object> lVar = this.$block;
            this.L$0 = transactionElement2;
            this.label = 1;
            Object objInvoke = lVar.invoke(this);
            if (objInvoke == objL) {
                return objL;
            }
            transactionElement = transactionElement2;
            obj = objInvoke;
            transactionElement.release();
            return obj;
        } catch (Throwable th3) {
            transactionElement = transactionElement2;
            th = th3;
            transactionElement.release();
            throw th;
        }
    }
}
