package androidx.room;

import h50.InterfaceC33546d;
import java.util.Arrays;
import java.util.Set;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35424v1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.flow.InterfaceC36955i;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1", m135786f = "MultiInstanceInvalidationClient.android.kt", m135787i = {0}, m135788l = {87}, m135789m = "invokeSuspend", m135790n = {"invalidatedTablesSet"}, m135791s = {"L$0"})
/* renamed from: androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C1937x5cbf7351 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ String[] $tables;
    Object L$0;
    int label;
    final /* synthetic */ MultiInstanceInvalidationClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1937x5cbf7351(String[] strArr, MultiInstanceInvalidationClient multiInstanceInvalidationClient, InterfaceC35446e<? super C1937x5cbf7351> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$tables = strArr;
        this.this$0 = multiInstanceInvalidationClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        return new C1937x5cbf7351(this.$tables, this.this$0, interfaceC35446e);
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((C1937x5cbf7351) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Set<String> set;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                set = (Set) this.L$0;
                C35328a1.m140697n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            String[] strArr = this.$tables;
            Set<String> setM143446u = C35424v1.m143446u(Arrays.copyOf(strArr, strArr.length));
            InterfaceC36955i interfaceC36955i = this.this$0.invalidatedTables;
            this.L$0 = setM143446u;
            this.label = 1;
            if (interfaceC36955i.emit(setM143446u, this) == objM143544l) {
                return objM143544l;
            }
            set = setM143446u;
        }
        this.this$0.getInvalidationTracker().notifyObserversByTableNames$room_runtime_release(set);
        return C35487h2.f133515a;
    }
}
