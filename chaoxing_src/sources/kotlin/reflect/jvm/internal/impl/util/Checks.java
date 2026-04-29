package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.util.AbstractC36539g;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Checks {

    /* renamed from: a */
    @Nullable
    public final C36206f f136155a;

    /* renamed from: b */
    @Nullable
    public final Regex f136156b;

    /* renamed from: c */
    @Nullable
    public final Collection<C36206f> f136157c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC39210l<InterfaceC35962w, String> f136158d;

    /* renamed from: e */
    @NotNull
    public final InterfaceC36538f[] f136159e;

    /* JADX WARN: Multi-variable type inference failed */
    public Checks(C36206f c36206f, Regex regex, Collection<C36206f> collection, InterfaceC39210l<? super InterfaceC35962w, String> interfaceC39210l, InterfaceC36538f... interfaceC36538fArr) {
        this.f136155a = c36206f;
        this.f136156b = regex;
        this.f136157c = collection;
        this.f136158d = interfaceC39210l;
        this.f136159e = interfaceC36538fArr;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC36539g m149073a(@NotNull InterfaceC35962w functionDescriptor) {
        C35645f0.m144276p(functionDescriptor, "functionDescriptor");
        for (InterfaceC36538f interfaceC36538f : this.f136159e) {
            String strMo149078a = interfaceC36538f.mo149078a(functionDescriptor);
            if (strMo149078a != null) {
                return new AbstractC36539g.b(strMo149078a);
            }
        }
        String strInvoke = this.f136158d.invoke(functionDescriptor);
        return strInvoke != null ? new AbstractC36539g.b(strInvoke) : AbstractC36539g.c.f136181b;
    }

    /* renamed from: b */
    public final boolean m149074b(@NotNull InterfaceC35962w functionDescriptor) {
        C35645f0.m144276p(functionDescriptor, "functionDescriptor");
        if (this.f136155a != null && !C35645f0.m144267g(functionDescriptor.getName(), this.f136155a)) {
            return false;
        }
        if (this.f136156b != null) {
            String strM147338b = functionDescriptor.getName().m147338b();
            C35645f0.m144275o(strM147338b, "functionDescriptor.name.asString()");
            if (!this.f136156b.matches(strM147338b)) {
                return false;
            }
        }
        Collection<C36206f> collection = this.f136157c;
        return collection == null || collection.contains(functionDescriptor.getName());
    }

    public /* synthetic */ Checks(C36206f c36206f, InterfaceC36538f[] interfaceC36538fArr, InterfaceC39210l interfaceC39210l, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36206f, interfaceC36538fArr, (InterfaceC39210l<? super InterfaceC35962w, String>) ((i11 & 4) != 0 ? new InterfaceC39210l() { // from class: kotlin.reflect.jvm.internal.impl.util.Checks.2
            @Override // q50.InterfaceC39210l
            @Nullable
            public final Void invoke(@NotNull InterfaceC35962w interfaceC35962w) {
                C35645f0.m144276p(interfaceC35962w, "$this$null");
                return null;
            }
        } : interfaceC39210l));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(@NotNull C36206f name, @NotNull InterfaceC36538f[] checks, @NotNull InterfaceC39210l<? super InterfaceC35962w, String> additionalChecks) {
        this(name, (Regex) null, (Collection<C36206f>) null, additionalChecks, (InterfaceC36538f[]) Arrays.copyOf(checks, checks.length));
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(checks, "checks");
        C35645f0.m144276p(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ Checks(Regex regex, InterfaceC36538f[] interfaceC36538fArr, InterfaceC39210l interfaceC39210l, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(regex, interfaceC36538fArr, (InterfaceC39210l<? super InterfaceC35962w, String>) ((i11 & 4) != 0 ? new InterfaceC39210l() { // from class: kotlin.reflect.jvm.internal.impl.util.Checks.3
            @Override // q50.InterfaceC39210l
            @Nullable
            public final Void invoke(@NotNull InterfaceC35962w interfaceC35962w) {
                C35645f0.m144276p(interfaceC35962w, "$this$null");
                return null;
            }
        } : interfaceC39210l));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(@NotNull Regex regex, @NotNull InterfaceC36538f[] checks, @NotNull InterfaceC39210l<? super InterfaceC35962w, String> additionalChecks) {
        this((C36206f) null, regex, (Collection<C36206f>) null, additionalChecks, (InterfaceC36538f[]) Arrays.copyOf(checks, checks.length));
        C35645f0.m144276p(regex, "regex");
        C35645f0.m144276p(checks, "checks");
        C35645f0.m144276p(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ Checks(Collection collection, InterfaceC36538f[] interfaceC36538fArr, InterfaceC39210l interfaceC39210l, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((Collection<C36206f>) collection, interfaceC36538fArr, (InterfaceC39210l<? super InterfaceC35962w, String>) ((i11 & 4) != 0 ? new InterfaceC39210l() { // from class: kotlin.reflect.jvm.internal.impl.util.Checks.4
            @Override // q50.InterfaceC39210l
            @Nullable
            public final Void invoke(@NotNull InterfaceC35962w interfaceC35962w) {
                C35645f0.m144276p(interfaceC35962w, "$this$null");
                return null;
            }
        } : interfaceC39210l));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(@NotNull Collection<C36206f> nameList, @NotNull InterfaceC36538f[] checks, @NotNull InterfaceC39210l<? super InterfaceC35962w, String> additionalChecks) {
        this((C36206f) null, (Regex) null, nameList, additionalChecks, (InterfaceC36538f[]) Arrays.copyOf(checks, checks.length));
        C35645f0.m144276p(nameList, "nameList");
        C35645f0.m144276p(checks, "checks");
        C35645f0.m144276p(additionalChecks, "additionalChecks");
    }
}
