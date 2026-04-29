package kotlinx.coroutines.internal;

import androidx.activity.C0264s;
import androidx.exifinterface.media.ExifInterface;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.internal.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37074v extends LockFreeLinkedListNode {
    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    /* renamed from: r */
    public boolean mo152416r() {
        return false;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    @Nullable
    /* renamed from: u */
    public LockFreeLinkedListNode mo152418u() {
        return null;
    }

    @NotNull
    /* renamed from: C */
    public final Void m152586C() {
        throw new IllegalStateException("head cannot be removed");
    }

    /* renamed from: A */
    public final /* synthetic */ <T extends LockFreeLinkedListNode> void m152584A(InterfaceC39210l<? super T, C35487h2> interfaceC39210l) {
        Object objM152413o = m152413o();
        C35645f0.m144274n(objM152413o, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        for (LockFreeLinkedListNode lockFreeLinkedListNodeM152414p = (LockFreeLinkedListNode) objM152413o; !C35645f0.m144267g(lockFreeLinkedListNodeM152414p, this); lockFreeLinkedListNodeM152414p = lockFreeLinkedListNodeM152414p.m152414p()) {
            C35645f0.m144285y(3, ExifInterface.GPS_DIRECTION_TRUE);
            if (C0264s.m968a(lockFreeLinkedListNodeM152414p)) {
                interfaceC39210l.invoke(lockFreeLinkedListNodeM152414p);
            }
        }
    }

    /* renamed from: B */
    public final boolean m152585B() {
        if (m152413o() == this) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlinx.coroutines.internal.LockFreeLinkedListNode] */
    /* renamed from: D */
    public final void m152587D() {
        Object objM152413o = m152413o();
        C35645f0.m144274n(objM152413o, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C37074v c37074v = this;
        C37074v c37074v2 = (LockFreeLinkedListNode) objM152413o;
        while (!C35645f0.m144267g(c37074v2, this)) {
            LockFreeLinkedListNode lockFreeLinkedListNodeM152414p = c37074v2.m152414p();
            c37074v2.m152423z(c37074v, lockFreeLinkedListNodeM152414p);
            c37074v = c37074v2;
            c37074v2 = lockFreeLinkedListNodeM152414p;
        }
        Object objM152413o2 = m152413o();
        C35645f0.m144274n(objM152413o2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        m152423z(c37074v, (LockFreeLinkedListNode) objM152413o2);
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    /* renamed from: v */
    public /* bridge */ /* synthetic */ boolean mo152419v() {
        return ((Boolean) m152586C()).booleanValue();
    }
}
