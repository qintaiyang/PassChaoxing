package androidx.room;

import java.util.Arrays;
import java.util.Set;
import kotlin.a1;
import kotlin.collections.v1;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.h2;
import kotlinx.coroutines.o0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@h50.d(c = "androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1", f = "MultiInstanceInvalidationClient.android.kt", i = {0}, l = {87}, m = "invokeSuspend", n = {"invalidatedTablesSet"}, s = {"L$0"})
/* renamed from: androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C1741x5cbf7351 extends SuspendLambda implements q50.p<o0, kotlin.coroutines.e<? super h2>, Object> {
    final /* synthetic */ String[] $tables;
    Object L$0;
    int label;
    final /* synthetic */ MultiInstanceInvalidationClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1741x5cbf7351(String[] strArr, MultiInstanceInvalidationClient multiInstanceInvalidationClient, kotlin.coroutines.e<? super C1741x5cbf7351> eVar) {
        super(2, eVar);
        this.$tables = strArr;
        this.this$0 = multiInstanceInvalidationClient;
    }

    public final kotlin.coroutines.e<h2> create(Object obj, kotlin.coroutines.e<?> eVar) {
        return new C1741x5cbf7351(this.$tables, this.this$0, eVar);
    }

    public final Object invoke(o0 o0Var, kotlin.coroutines.e<? super h2> eVar) {
        return create(o0Var, eVar).invokeSuspend(h2.a);
    }

    public final Object invokeSuspend(Object obj) {
        Set<String> set;
        Object objL = kotlin.coroutines.intrinsics.b.l();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                set = (Set) this.L$0;
                a1.n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            a1.n(obj);
            String[] strArr = this.$tables;
            Set<String> setU = v1.u(Arrays.copyOf(strArr, strArr.length));
            kotlinx.coroutines.flow.i iVar = this.this$0.invalidatedTables;
            this.L$0 = setU;
            this.label = 1;
            if (iVar.emit(setU, this) == objL) {
                return objL;
            }
            set = setU;
        }
        this.this$0.getInvalidationTracker().notifyObserversByTableNames$room_runtime_release(set);
        return h2.a;
    }
}
