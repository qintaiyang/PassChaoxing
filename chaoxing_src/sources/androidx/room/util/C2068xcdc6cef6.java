package androidx.room.util;

import androidx.room.RoomDatabase;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37110o0;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$compatCoroutineExecute$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 3 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,111:1\n53#2:112\n56#2:115\n48#3:113\n67#3:114\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n53#1:113\n53#1:114\n*E\n"})
@InterfaceC33546d(m135785c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", m135786f = "DBUtil.android.kt", m135787i = {}, m135788l = {113}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2068xcdc6cef6<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super R>, Object> {
    final /* synthetic */ InterfaceC39210l $block$inlined;
    final /* synthetic */ RoomDatabase $db$inlined;
    final /* synthetic */ boolean $inTransaction$inlined;
    final /* synthetic */ boolean $isReadOnly$inlined;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2068xcdc6cef6(InterfaceC35446e interfaceC35446e, RoomDatabase roomDatabase, boolean z11, boolean z12, InterfaceC39210l interfaceC39210l) {
        super(2, interfaceC35446e);
        this.$db$inlined = roomDatabase;
        this.$isReadOnly$inlined = z11;
        this.$inTransaction$inlined = z12;
        this.$block$inlined = interfaceC39210l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        return new C2068xcdc6cef6(interfaceC35446e, this.$db$inlined, this.$isReadOnly$inlined, this.$inTransaction$inlined, this.$block$inlined);
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super R> interfaceC35446e) {
        return ((C2068xcdc6cef6) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
        RoomDatabase roomDatabase = this.$db$inlined;
        boolean z11 = this.$isReadOnly$inlined;
        C2069x2db6401c c2069x2db6401c = new C2069x2db6401c(this.$inTransaction$inlined, z11, roomDatabase, null, this.$block$inlined);
        this.label = 1;
        Object objUseConnection$room_runtime_release = roomDatabase.useConnection$room_runtime_release(z11, c2069x2db6401c, this);
        if (objUseConnection$room_runtime_release == objM143544l) {
            return objM143544l;
        }
        return objUseConnection$room_runtime_release;
    }
}
