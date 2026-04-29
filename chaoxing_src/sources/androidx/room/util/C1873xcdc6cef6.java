package androidx.room.util;

import androidx.room.RoomDatabase;
import h50.d;
import kotlin.a1;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.h2;
import kotlin.jvm.internal.t0;
import kotlinx.coroutines.o0;
import q50.l;
import q50.p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@t0({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$compatCoroutineExecute$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 3 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,111:1\n53#2:112\n56#2:115\n48#3:113\n67#3:114\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n53#1:113\n53#1:114\n*E\n"})
@d(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", f = "DBUtil.android.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
/* renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C1873xcdc6cef6<R> extends SuspendLambda implements p<o0, e<? super R>, Object> {
    final /* synthetic */ l $block$inlined;
    final /* synthetic */ RoomDatabase $db$inlined;
    final /* synthetic */ boolean $inTransaction$inlined;
    final /* synthetic */ boolean $isReadOnly$inlined;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1873xcdc6cef6(e eVar, RoomDatabase roomDatabase, boolean z9, boolean z10, l lVar) {
        super(2, eVar);
        this.$db$inlined = roomDatabase;
        this.$isReadOnly$inlined = z9;
        this.$inTransaction$inlined = z10;
        this.$block$inlined = lVar;
    }

    public final e<h2> create(Object obj, e<?> eVar) {
        return new C1873xcdc6cef6(eVar, this.$db$inlined, this.$isReadOnly$inlined, this.$inTransaction$inlined, this.$block$inlined);
    }

    public final Object invoke(o0 o0Var, e<? super R> eVar) {
        return create(o0Var, eVar).invokeSuspend(h2.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objL = b.l();
        int i9 = this.label;
        if (i9 != 0) {
            if (i9 == 1) {
                a1.n(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a1.n(obj);
        RoomDatabase roomDatabase = this.$db$inlined;
        boolean z9 = this.$isReadOnly$inlined;
        C1874x2db6401c c1874x2db6401c = new C1874x2db6401c(this.$inTransaction$inlined, z9, roomDatabase, null, this.$block$inlined);
        this.label = 1;
        Object objUseConnection$room_runtime_release = roomDatabase.useConnection$room_runtime_release(z9, c1874x2db6401c, this);
        if (objUseConnection$room_runtime_release == objL) {
            return objL;
        }
        return objUseConnection$room_runtime_release;
    }
}
