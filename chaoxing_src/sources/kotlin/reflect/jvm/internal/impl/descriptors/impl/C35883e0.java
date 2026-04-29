package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C35381h0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36321c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import kotlin.reflect.jvm.internal.impl.utils.C36551a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35883e0 extends AbstractC36324f {

    /* renamed from: b */
    @NotNull
    public final InterfaceC35855d0 f134300b;

    /* renamed from: c */
    @NotNull
    public final C36203c f134301c;

    public C35883e0(@NotNull InterfaceC35855d0 moduleDescriptor, @NotNull C36203c fqName) {
        C35645f0.m144276p(moduleDescriptor, "moduleDescriptor");
        C35645f0.m144276p(fqName, "fqName");
        this.f134300b = moduleDescriptor;
        this.f134301c = fqName;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: g */
    public Collection<InterfaceC35911k> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        if (!kindFilter.m148275a(C36322d.f135712c.m148284f())) {
            return C35381h0.m142535J();
        }
        if (this.f134301c.m147305d() && kindFilter.m148276l().contains(AbstractC36321c.b.f135711a)) {
            return C35381h0.m142535J();
        }
        Collection<C36203c> collectionMo145425n = this.f134300b.mo145425n(this.f134301c, nameFilter);
        ArrayList arrayList = new ArrayList(collectionMo145425n.size());
        Iterator<C36203c> it = collectionMo145425n.iterator();
        while (it.hasNext()) {
            C36206f c36206fM147308g = it.next().m147308g();
            C35645f0.m144275o(c36206fM147308g, "subFqName.shortName()");
            if (nameFilter.invoke(c36206fM147308g).booleanValue()) {
                C36551a.m149112a(arrayList, m145548i(c36206fM147308g));
            }
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: i */
    public final InterfaceC35912k0 m145548i(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        if (name.m147341i()) {
            return null;
        }
        InterfaceC35855d0 interfaceC35855d0 = this.f134300b;
        C36203c c36203cM147304c = this.f134301c.m147304c(name);
        C35645f0.m144275o(c36203cM147304c, "fqName.child(name)");
        InterfaceC35912k0 interfaceC35912k0Mo145422O = interfaceC35855d0.mo145422O(c36203cM147304c);
        if (interfaceC35912k0Mo145422O.isEmpty()) {
            return null;
        }
        return interfaceC35912k0Mo145422O;
    }

    @NotNull
    public String toString() {
        return "subpackages of " + this.f134301c + " from " + this.f134300b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractC36324f, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: f */
    public Set<C36206f> mo145546f() {
        return C35424v1.m143436k();
    }
}
