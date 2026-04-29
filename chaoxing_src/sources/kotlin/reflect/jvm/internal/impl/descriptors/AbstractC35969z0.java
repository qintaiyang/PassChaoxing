package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C35632j1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import v60.InterfaceC40671i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nValueClassRepresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueClassRepresentation.kt\norg/jetbrains/kotlin/descriptors/ValueClassRepresentation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n1549#2:51\n1620#2,3:52\n*S KotlinDebug\n*F\n+ 1 ValueClassRepresentation.kt\norg/jetbrains/kotlin/descriptors/ValueClassRepresentation\n*L\n22#1:51\n22#1:52,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35969z0<Type extends InterfaceC40671i> {
    public /* synthetic */ AbstractC35969z0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract List<Pair<C36206f, Type>> mo145432a();

    public AbstractC35969z0() {
    }

    @NotNull
    /* renamed from: b */
    public final <Other extends InterfaceC40671i> AbstractC35969z0<Other> m145861b(@NotNull InterfaceC39210l<? super Type, ? extends Other> transform) {
        C35645f0.m144276p(transform, "transform");
        if (this instanceof C35964x) {
            C35964x c35964x = (C35964x) this;
            return new C35964x(c35964x.m145854c(), transform.invoke(c35964x.m145855d()));
        }
        if (!(this instanceof C35858e0)) {
            throw new NoWhenBranchMatchedException();
        }
        List<Pair<C36206f, Type>> listMo145432a = mo145432a();
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listMo145432a, 10));
        Iterator<T> it = listMo145432a.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(C35632j1.m144207a((C36206f) pair.component1(), transform.invoke((InterfaceC40671i) pair.component2())));
        }
        return new C35858e0(arrayList);
    }
}
