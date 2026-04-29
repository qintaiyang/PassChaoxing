package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t60.C40218h;
import v60.InterfaceC40664b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nNewCapturedType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36450h extends AbstractC36484j0 implements InterfaceC40664b {

    /* renamed from: b */
    @NotNull
    public final CaptureStatus f136061b;

    /* renamed from: c */
    @NotNull
    public final NewCapturedTypeConstructor f136062c;

    /* renamed from: d */
    @Nullable
    public final AbstractC36491l1 f136063d;

    /* renamed from: e */
    @NotNull
    public final C36520w0 f136064e;

    /* renamed from: f */
    public final boolean f136065f;

    /* renamed from: g */
    public final boolean f136066g;

    public /* synthetic */ C36450h(CaptureStatus captureStatus, NewCapturedTypeConstructor newCapturedTypeConstructor, AbstractC36491l1 abstractC36491l1, C36520w0 c36520w0, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(captureStatus, newCapturedTypeConstructor, abstractC36491l1, (i11 & 8) != 0 ? C36520w0.f136148b.m149062h() : c36520w0, (i11 & 16) != 0 ? false : z11, (i11 & 32) != 0 ? false : z12);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: I0 */
    public C36520w0 mo148012I0() {
        return this.f136064e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    /* renamed from: K0 */
    public boolean mo146399K0() {
        return this.f136065f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: R0 */
    public AbstractC36484j0 mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return new C36450h(this.f136061b, mo148013J0(), this.f136063d, newAttributes, mo146399K0(), this.f136066g);
    }

    @NotNull
    /* renamed from: S0 */
    public final CaptureStatus m148851S0() {
        return this.f136061b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public NewCapturedTypeConstructor mo148013J0() {
        return this.f136062c;
    }

    @Nullable
    /* renamed from: U0 */
    public final AbstractC36491l1 m148853U0() {
        return this.f136063d;
    }

    /* renamed from: V0 */
    public final boolean m148854V0() {
        return this.f136066g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0
    @NotNull
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C36450h mo146400Q0(boolean z11) {
        return new C36450h(this.f136061b, mo148013J0(), this.f136063d, mo148012I0(), z11, false, 32, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: X0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C36450h mo148718T0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        CaptureStatus captureStatus = this.f136061b;
        NewCapturedTypeConstructor newCapturedTypeConstructorMo145450a = mo148013J0().mo145450a(kotlinTypeRefiner);
        AbstractC36491l1 abstractC36491l1 = this.f136063d;
        return new C36450h(captureStatus, newCapturedTypeConstructorMo145450a, abstractC36491l1 != null ? kotlinTypeRefiner.mo148847a(abstractC36491l1).mo148888M0() : null, mo148012I0(), mo146399K0(), false, 32, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: t */
    public MemberScope mo146279t() {
        return C40218h.m163384a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public C36450h(@NotNull CaptureStatus captureStatus, @NotNull NewCapturedTypeConstructor constructor, @Nullable AbstractC36491l1 abstractC36491l1, @NotNull C36520w0 attributes, boolean z11, boolean z12) {
        C35645f0.m144276p(captureStatus, "captureStatus");
        C35645f0.m144276p(constructor, "constructor");
        C35645f0.m144276p(attributes, "attributes");
        this.f136061b = captureStatus;
        this.f136062c = constructor;
        this.f136063d = abstractC36491l1;
        this.f136064e = attributes;
        this.f136065f = z11;
        this.f136066g = z12;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: H0 */
    public List<InterfaceC36437c1> mo148011H0() {
        return C35381h0.m142535J();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C36450h(@NotNull CaptureStatus captureStatus, @Nullable AbstractC36491l1 abstractC36491l1, @NotNull InterfaceC36437c1 projection, @NotNull InterfaceC35967y0 typeParameter) {
        C35645f0.m144276p(captureStatus, "captureStatus");
        C35645f0.m144276p(projection, "projection");
        C35645f0.m144276p(typeParameter, "typeParameter");
        C36520w0 c36520w0 = null;
        boolean z11 = false;
        boolean z12 = false;
        this(captureStatus, new NewCapturedTypeConstructor(projection, null, null, typeParameter, 6, null), abstractC36491l1, c36520w0, z11, z12, 56, null);
    }
}
