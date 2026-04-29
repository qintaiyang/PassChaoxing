package androidx.room;

import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteConnection;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC37110o0;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "androidx.room.RxRoom$Companion$createSingle$1", m135786f = "RxRoom.kt", m135787i = {}, m135788l = {109}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class RxRoom$Companion$createSingle$1<T> extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super T>, Object> {
    final /* synthetic */ InterfaceC39210l<SQLiteConnection, T> $block;
    final /* synthetic */ RoomDatabase $db;
    final /* synthetic */ boolean $inTransaction;
    final /* synthetic */ boolean $isReadOnly;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RxRoom$Companion$createSingle$1(RoomDatabase roomDatabase, boolean z11, boolean z12, InterfaceC39210l<? super SQLiteConnection, ? extends T> interfaceC39210l, InterfaceC35446e<? super RxRoom$Companion$createSingle$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$db = roomDatabase;
        this.$isReadOnly = z11;
        this.$inTransaction = z12;
        this.$block = interfaceC39210l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        return new RxRoom$Companion$createSingle$1(this.$db, this.$isReadOnly, this.$inTransaction, this.$block, interfaceC35446e);
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super T> interfaceC35446e) {
        return ((RxRoom$Companion$createSingle$1) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                C35328a1.m140697n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            RoomDatabase roomDatabase = this.$db;
            boolean z11 = this.$isReadOnly;
            boolean z12 = this.$inTransaction;
            InterfaceC39210l<SQLiteConnection, T> interfaceC39210l = this.$block;
            this.label = 1;
            obj = DBUtil.performSuspending(roomDatabase, z11, z12, interfaceC39210l, this);
            if (obj == objM143544l) {
                return objM143544l;
            }
        }
        if (obj != null) {
            return obj;
        }
        throw new EmptyResultSetException("Query returned empty result set.");
    }
}
