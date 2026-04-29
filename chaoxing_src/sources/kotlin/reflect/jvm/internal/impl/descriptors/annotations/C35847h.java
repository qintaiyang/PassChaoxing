package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAnnotations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/FilteredAnnotations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n766#2:124\n857#2,2:125\n1747#2,3:127\n*S KotlinDebug\n*F\n+ 1 Annotations.kt\norg/jetbrains/kotlin/descriptors/annotations/FilteredAnnotations\n*L\n69#1:124\n69#1:125,2\n72#1:127,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.annotations.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35847h implements InterfaceC35844e {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35844e f134208a;

    /* renamed from: b */
    public final boolean f134209b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC39210l<C36203c, Boolean> f134210c;

    /* JADX WARN: Multi-variable type inference failed */
    public C35847h(@NotNull InterfaceC35844e delegate, boolean z11, @NotNull InterfaceC39210l<? super C36203c, Boolean> fqNameFilter) {
        C35645f0.m144276p(delegate, "delegate");
        C35645f0.m144276p(fqNameFilter, "fqNameFilter");
        this.f134208a = delegate;
        this.f134209b = z11;
        this.f134210c = fqNameFilter;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    @Nullable
    /* renamed from: b */
    public InterfaceC35842c mo145390b(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        if (this.f134210c.invoke(fqName).booleanValue()) {
            return this.f134208a.mo145390b(fqName);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    /* renamed from: f0 */
    public boolean mo145391f0(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        if (this.f134210c.invoke(fqName).booleanValue()) {
            return this.f134208a.mo145391f0(fqName);
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    public boolean isEmpty() {
        boolean z11;
        InterfaceC35844e interfaceC35844e = this.f134208a;
        if ((interfaceC35844e instanceof Collection) && ((Collection) interfaceC35844e).isEmpty()) {
            z11 = false;
        } else {
            Iterator<InterfaceC35842c> it = interfaceC35844e.iterator();
            while (it.hasNext()) {
                if (m145401a(it.next())) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        return this.f134209b ? !z11 : z11;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<InterfaceC35842c> iterator() {
        InterfaceC35844e interfaceC35844e = this.f134208a;
        ArrayList arrayList = new ArrayList();
        for (InterfaceC35842c interfaceC35842c : interfaceC35844e) {
            if (m145401a(interfaceC35842c)) {
                arrayList.add(interfaceC35842c);
            }
        }
        return arrayList.iterator();
    }

    /* renamed from: a */
    public final boolean m145401a(InterfaceC35842c interfaceC35842c) {
        C36203c c36203cMo145389d = interfaceC35842c.mo145389d();
        if (c36203cMo145389d != null && this.f134210c.invoke(c36203cMo145389d).booleanValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C35847h(@NotNull InterfaceC35844e delegate, @NotNull InterfaceC39210l<? super C36203c, Boolean> fqNameFilter) {
        this(delegate, false, fqNameFilter);
        C35645f0.m144276p(delegate, "delegate");
        C35645f0.m144276p(fqNameFilter, "fqNameFilter");
    }
}
