package t60;

import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35421u1;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35882e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35886g;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t60.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C40211a extends C35886g {
    /* JADX WARN: Illegal instructions before constructor call */
    public C40211a(@NotNull C36206f name) {
        C35645f0.m144276p(name, "name");
        C40218h c40218h = C40218h.f146504a;
        InterfaceC35855d0 interfaceC35855d0M163394i = c40218h.m163394i();
        Modality modality = Modality.OPEN;
        ClassKind classKind = ClassKind.CLASS;
        List listM142535J = C35381h0.m142535J();
        InterfaceC35957t0 interfaceC35957t0 = InterfaceC35957t0.f134543a;
        super(interfaceC35855d0M163394i, name, modality, classKind, listM142535J, interfaceC35957t0, false, LockBasedStorageManager.f135951e);
        C35882e c35882eM145537j1 = C35882e.m145537j1(this, InterfaceC35844e.f134204w0.m145396b(), true, interfaceC35957t0);
        c35882eM145537j1.m145544m1(C35381h0.m142535J(), C35925r.f134478d);
        C35645f0.m144275o(c35882eM145537j1, "create(this, Annotations…          )\n            }");
        ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
        String string = c35882eM145537j1.getName().toString();
        C35645f0.m144275o(string, "errorConstructor.name.toString()");
        MemberScope memberScopeM163385b = C40218h.m163385b(errorScopeKind, string, "");
        ErrorTypeKind errorTypeKind = ErrorTypeKind.ERROR_CLASS;
        c35882eM145537j1.m145628c1(new C40216f(c40218h.m163390e(errorTypeKind, new String[0]), memberScopeM163385b, errorTypeKind, null, false, new String[0], 24, null));
        m145551G0(memberScopeM163385b, C35421u1.m143431f(c35882eM145537j1), c35882eM145537j1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35874a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35961v0
    @NotNull
    /* renamed from: F0 */
    public InterfaceC35854d mo145415c(@NotNull TypeSubstitutor substitutor) {
        C35645f0.m144276p(substitutor, "substitutor");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35874a, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35900r
    @NotNull
    /* renamed from: p */
    public MemberScope mo145500p(@NotNull AbstractC36473f1 typeSubstitution, @NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(typeSubstitution, "typeSubstitution");
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        ErrorScopeKind errorScopeKind = ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
        String string = getName().toString();
        C35645f0.m144275o(string, "name.toString()");
        return C40218h.m163385b(errorScopeKind, string, typeSubstitution.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35886g
    @NotNull
    public String toString() {
        String strM147338b = getName().m147338b();
        C35645f0.m144275o(strM147338b, "name.asString()");
        return strM147338b;
    }
}
