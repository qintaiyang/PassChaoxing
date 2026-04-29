package androidx.room;

import com.chaoxing.mobile.office.calendarview.CalendarPunchView;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.InterfaceC37110o0;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1", m135786f = "RoomDatabase.android.kt", m135787i = {0}, m135788l = {CalendarPunchView.f73522u}, m135789m = "invokeSuspend", m135790n = {"transactionElement"}, m135791s = {"L$0"})
/* renamed from: androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C1948x2e53b6b3<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super R>, Object> {
    final /* synthetic */ InterfaceC39210l<InterfaceC35446e<? super R>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1948x2e53b6b3(InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l, InterfaceC35446e<? super C1948x2e53b6b3> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$block = interfaceC39210l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        C1948x2e53b6b3 c1948x2e53b6b3 = new C1948x2e53b6b3(this.$block, interfaceC35446e);
        c1948x2e53b6b3.L$0 = obj;
        return c1948x2e53b6b3;
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super R> interfaceC35446e) {
        return ((C1948x2e53b6b3) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        TransactionElement transactionElement;
        Throwable th2;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                transactionElement = (TransactionElement) this.L$0;
                try {
                    C35328a1.m140697n(obj);
                    transactionElement.release();
                    return obj;
                } catch (Throwable th3) {
                    th2 = th3;
                    transactionElement.release();
                    throw th2;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C35328a1.m140697n(obj);
        InterfaceC35450i.b bVar = ((InterfaceC37110o0) this.L$0).getCoroutineContext().get(TransactionElement.Key);
        C35645f0.m144273m(bVar);
        TransactionElement transactionElement2 = (TransactionElement) bVar;
        transactionElement2.acquire();
        try {
            InterfaceC39210l<InterfaceC35446e<? super R>, Object> interfaceC39210l = this.$block;
            this.L$0 = transactionElement2;
            this.label = 1;
            Object objInvoke = interfaceC39210l.invoke(this);
            if (objInvoke == objM143544l) {
                return objM143544l;
            }
            transactionElement = transactionElement2;
            obj = objInvoke;
            transactionElement.release();
            return obj;
        } catch (Throwable th4) {
            transactionElement = transactionElement2;
            th2 = th4;
            transactionElement.release();
            throw th2;
        }
    }
}
