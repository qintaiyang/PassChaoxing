package kotlinx.coroutines;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.internal.C37074v;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/NodeList\n+ 2 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n*L\n1#1,1454:1\n341#2,6:1455\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/NodeList\n*L\n1364#1:1455,6\n*E\n"})
/* renamed from: kotlinx.coroutines.n2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37107n2 extends C37074v implements InterfaceC37231w1 {
    @Override // kotlinx.coroutines.InterfaceC37231w1
    public boolean isActive() {
        return true;
    }

    @NotNull
    /* renamed from: E */
    public final String m152700E(@NotNull String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("List{");
        sb2.append(str);
        sb2.append("}[");
        Object objM152413o = m152413o();
        C35645f0.m144274n(objM152413o, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        boolean z11 = true;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeM152414p = (LockFreeLinkedListNode) objM152413o; !C35645f0.m144267g(lockFreeLinkedListNodeM152414p, this); lockFreeLinkedListNodeM152414p = lockFreeLinkedListNodeM152414p.m152414p()) {
            if (lockFreeLinkedListNodeM152414p instanceof AbstractC37025i2) {
                AbstractC37025i2 abstractC37025i2 = (AbstractC37025i2) lockFreeLinkedListNodeM152414p;
                if (z11) {
                    z11 = false;
                } else {
                    sb2.append(", ");
                }
                sb2.append(abstractC37025i2);
            }
        }
        sb2.append("]");
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    @NotNull
    public String toString() {
        return super.toString();
    }

    @Override // kotlinx.coroutines.InterfaceC37231w1
    @NotNull
    /* renamed from: b */
    public C37107n2 mo151065b() {
        return this;
    }
}
