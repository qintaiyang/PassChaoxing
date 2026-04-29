package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35340a0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAnnotations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/CompositeAnnotations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,123:1\n1726#2,3:124\n1360#2:129\n1446#2,5:130\n1229#3,2:127\n*S KotlinDebug\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/CompositeAnnotations\n*L\n105#1:124,3\n112#1:129\n112#1:130,5\n107#1:127,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CompositeAnnotations implements InterfaceC35844e {

    /* renamed from: a */
    @NotNull
    public final List<InterfaceC35844e> f134199a;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeAnnotations(@NotNull List<? extends InterfaceC35844e> delegates) {
        C35645f0.m144276p(delegates, "delegates");
        this.f134199a = delegates;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    @Nullable
    /* renamed from: b */
    public InterfaceC35842c mo145390b(@NotNull final C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        return (InterfaceC35842c) SequencesKt___SequencesKt.m149436i1(SequencesKt___SequencesKt.m149373S1(C35411r0.m143174E1(this.f134199a), new InterfaceC39210l<InterfaceC35844e, InterfaceC35842c>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations$findAnnotation$1
            {
                super(1);
            }

            @Override // q50.InterfaceC39210l
            @Nullable
            public final InterfaceC35842c invoke(@NotNull InterfaceC35844e it) {
                C35645f0.m144276p(it, "it");
                return it.mo145390b(fqName);
            }
        }));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    /* renamed from: f0 */
    public boolean mo145391f0(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        Iterator it = C35411r0.m143174E1(this.f134199a).iterator();
        while (it.hasNext()) {
            if (((InterfaceC35844e) it.next()).mo145391f0(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    public boolean isEmpty() {
        List<InterfaceC35844e> list = this.f134199a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((InterfaceC35844e) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<InterfaceC35842c> iterator() {
        return SequencesKt___SequencesKt.m149444k1(C35411r0.m143174E1(this.f134199a), new InterfaceC39210l<InterfaceC35844e, InterfaceC36625m<? extends InterfaceC35842c>>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations.iterator.1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final InterfaceC36625m<InterfaceC35842c> invoke(@NotNull InterfaceC35844e it) {
                C35645f0.m144276p(it, "it");
                return C35411r0.m143174E1(it);
            }
        }).iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompositeAnnotations(@NotNull InterfaceC35844e... delegates) {
        this((List<? extends InterfaceC35844e>) C35340a0.m141414Uy(delegates));
        C35645f0.m144276p(delegates, "delegates");
    }
}
