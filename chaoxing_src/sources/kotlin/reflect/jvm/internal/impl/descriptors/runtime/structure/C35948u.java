package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33558a;
import h60.InterfaceC33568g;
import h60.InterfaceC33582u;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35948u extends AbstractC35941n implements InterfaceC33582u {

    /* renamed from: a */
    @NotNull
    public final C36203c f134531a;

    @Override // h60.InterfaceC33564d
    /* renamed from: v */
    public boolean mo135847v() {
        return false;
    }

    public C35948u(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        this.f134531a = fqName;
    }

    @Override // h60.InterfaceC33564d
    @Nullable
    /* renamed from: b */
    public InterfaceC33558a mo135846b(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        return null;
    }

    @Override // h60.InterfaceC33582u
    @NotNull
    /* renamed from: d */
    public C36203c mo135883d() {
        return this.f134531a;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C35948u) && C35645f0.m144267g(mo135883d(), ((C35948u) obj).mo135883d());
    }

    @Override // h60.InterfaceC33564d
    @NotNull
    public List<InterfaceC33558a> getAnnotations() {
        return C35381h0.m142535J();
    }

    @NotNull
    public String toString() {
        return C35948u.class.getName() + ": " + mo135883d();
    }

    @Override // h60.InterfaceC33582u
    @NotNull
    /* renamed from: z */
    public Collection<InterfaceC33568g> mo135885z(@NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(nameFilter, "nameFilter");
        return C35381h0.m142535J();
    }

    public int hashCode() {
        return mo135883d().hashCode();
    }

    @Override // h60.InterfaceC33582u
    @NotNull
    /* renamed from: l */
    public Collection<InterfaceC33582u> mo135884l() {
        return C35381h0.m142535J();
    }
}
