package androidx.room.util;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC37110o0;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "androidx.room.util.DBUtil__DBUtil_androidKt$compatCoroutineExecute$2", m135786f = "DBUtil.android.kt", m135787i = {}, m135788l = {111}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class DBUtil__DBUtil_androidKt$compatCoroutineExecute$2<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super R>, Object> {
    final /* synthetic */ InterfaceC39210l<InterfaceC35446e<? super R>, Object> $block;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DBUtil__DBUtil_androidKt$compatCoroutineExecute$2(InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l, InterfaceC35446e<? super DBUtil__DBUtil_androidKt$compatCoroutineExecute$2> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$block = interfaceC39210l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        return new DBUtil__DBUtil_androidKt$compatCoroutineExecute$2(this.$block, interfaceC35446e);
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(InterfaceC37110o0 interfaceC37110o0, InterfaceC35446e<? super R> interfaceC35446e) {
        return ((DBUtil__DBUtil_androidKt$compatCoroutineExecute$2) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        return this.$block.invoke(this);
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
        InterfaceC39210l<InterfaceC35446e<? super R>, Object> interfaceC39210l = this.$block;
        this.label = 1;
        Object objInvoke = interfaceC39210l.invoke(this);
        if (objInvoke == objM143544l) {
            return objM143544l;
        }
        return objInvoke;
    }
}
