package t60;

import f60.InterfaceC32981b;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t60.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C40219i extends C40215e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C40219i(@NotNull ErrorScopeKind kind, @NotNull String... formatParams) {
        super(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(formatParams, "formatParams");
    }

    @Override // t60.C40215e, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Set<C36206f> mo145592b() {
        throw new IllegalStateException();
    }

    @Override // t60.C40215e, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: d */
    public Set<C36206f> mo145594d() {
        throw new IllegalStateException();
    }

    @Override // t60.C40215e, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: f */
    public Set<C36206f> mo145546f() {
        throw new IllegalStateException();
    }

    @Override // t60.C40215e, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: g */
    public Collection<InterfaceC35911k> mo145547g(@NotNull C36322d kindFilter, @NotNull InterfaceC39210l<? super C36206f, Boolean> nameFilter) {
        C35645f0.m144276p(kindFilter, "kindFilter");
        C35645f0.m144276p(nameFilter, "nameFilter");
        throw new IllegalStateException(m163377k());
    }

    @Override // t60.C40215e, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: h */
    public InterfaceC35860f mo146093h(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        throw new IllegalStateException(m163377k() + ", required name: " + name);
    }

    @Override // t60.C40215e, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: i */
    public Set<InterfaceC35955s0> mo145591a(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        throw new IllegalStateException(m163377k() + ", required name: " + name);
    }

    @Override // t60.C40215e, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: j */
    public Set<InterfaceC35920o0> mo145593c(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        throw new IllegalStateException(m163377k() + ", required name: " + name);
    }

    @Override // t60.C40215e, kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public Void mo146092e(@NotNull C36206f name, @NotNull InterfaceC32981b location) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(location, "location");
        throw new IllegalStateException();
    }

    @Override // t60.C40215e
    @NotNull
    public String toString() {
        return "ThrowingScope{" + m163377k() + '}';
    }
}
