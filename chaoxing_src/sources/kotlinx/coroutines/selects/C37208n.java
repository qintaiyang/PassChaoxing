package kotlinx.coroutines.selects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.InterfaceC36762y0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.selects.SelectImplementation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSelectUnbiased.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectUnbiased.kt\nkotlinx/coroutines/selects/UnbiasedSelectImplementation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1855#2,2:69\n*S KotlinDebug\n*F\n+ 1 SelectUnbiased.kt\nkotlinx/coroutines/selects/UnbiasedSelectImplementation\n*L\n63#1:69,2\n*E\n"})
@InterfaceC36762y0
/* renamed from: kotlinx.coroutines.selects.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37208n<R> extends SelectImplementation<R> {

    /* renamed from: g */
    @NotNull
    public final List<SelectImplementation<R>.C37193a> f137532g;

    /* renamed from: P */
    public final void m153095P() {
        try {
            Collections.shuffle(this.f137532g);
            Iterator<T> it = this.f137532g.iterator();
            while (it.hasNext()) {
                SelectImplementation.m153017I(this, (SelectImplementation.C37193a) it.next(), false, 1, null);
            }
        } finally {
            this.f137532g.clear();
        }
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.InterfaceC37196b
    /* renamed from: a */
    public void mo153039a(@NotNull InterfaceC37197c interfaceC37197c, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l) {
        this.f137532g.add(new SelectImplementation.C37193a(interfaceC37197c.mo153083d(), interfaceC37197c.mo153082c(), interfaceC37197c.mo153081b(), SelectKt.m153067l(), interfaceC39210l, interfaceC37197c.mo153080a()));
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.InterfaceC37196b
    /* renamed from: b */
    public <Q> void mo153040b(@NotNull InterfaceC37199e<? extends Q> interfaceC37199e, @NotNull InterfaceC39214p<? super Q, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        this.f137532g.add(new SelectImplementation.C37193a(interfaceC37199e.mo153083d(), interfaceC37199e.mo153082c(), interfaceC37199e.mo153081b(), null, interfaceC39214p, interfaceC37199e.mo153080a()));
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation, kotlinx.coroutines.selects.InterfaceC37196b
    /* renamed from: e */
    public <P, Q> void mo153041e(@NotNull InterfaceC37201g<? super P, ? extends Q> interfaceC37201g, P p11, @NotNull InterfaceC39214p<? super Q, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        this.f137532g.add(new SelectImplementation.C37193a(interfaceC37201g.mo153083d(), interfaceC37201g.mo153082c(), interfaceC37201g.mo153081b(), p11, interfaceC39214p, interfaceC37201g.mo153080a()));
    }

    public C37208n(@NotNull InterfaceC35450i interfaceC35450i) {
        super(interfaceC35450i);
        this.f137532g = new ArrayList();
    }

    @InterfaceC36762y0
    /* renamed from: O */
    public static /* synthetic */ <R> Object m153094O(C37208n<R> c37208n, InterfaceC35446e<? super R> interfaceC35446e) {
        c37208n.m153095P();
        return super.mo153050y(interfaceC35446e);
    }

    @Override // kotlinx.coroutines.selects.SelectImplementation
    @InterfaceC36762y0
    @Nullable
    /* renamed from: y */
    public Object mo153050y(@NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        return m153094O(this, interfaceC35446e);
    }
}
