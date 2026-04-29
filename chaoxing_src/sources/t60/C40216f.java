package t60;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38926k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t60.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C40216f extends AbstractC36484j0 {

    /* renamed from: b */
    @NotNull
    public final InterfaceC36526z0 f146494b;

    /* renamed from: c */
    @NotNull
    public final MemberScope f146495c;

    /* renamed from: d */
    @NotNull
    public final ErrorTypeKind f146496d;

    /* renamed from: e */
    @NotNull
    public final List<InterfaceC36437c1> f146497e;

    /* renamed from: f */
    public final boolean f146498f;

    /* renamed from: g */
    @NotNull
    public final String[] f146499g;

    /* renamed from: h */
    @NotNull
    public final String f146500h;

    public /* synthetic */ C40216f(InterfaceC36526z0 interfaceC36526z0, MemberScope memberScope, ErrorTypeKind errorTypeKind, List list, boolean z11, String[] strArr, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC36526z0, memberScope, errorTypeKind, (i11 & 8) != 0 ? C35381h0.m142535J() : list, (i11 & 16) != 0 ? false : z11, strArr);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: H0 */
    public List<InterfaceC36437c1> mo148011H0() {
        return this.f146497e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: I0 */
    public C36520w0 mo148012I0() {
        return C36520w0.f136148b.m149062h();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: J0 */
    public InterfaceC36526z0 mo148013J0() {
        return this.f146494b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    /* renamed from: K0 */
    public boolean mo146399K0() {
        return this.f146498f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: Q0 */
    public AbstractC36484j0 mo146400Q0(boolean z11) {
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = mo148013J0();
        MemberScope memberScopeMo146279t = mo146279t();
        ErrorTypeKind errorTypeKind = this.f146496d;
        List<InterfaceC36437c1> listMo148011H0 = mo148011H0();
        String[] strArr = this.f146499g;
        return new C40216f(interfaceC36526z0Mo148013J0, memberScopeMo146279t, errorTypeKind, listMo148011H0, z11, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: R0 */
    public AbstractC36484j0 mo146273P0(@NotNull C36520w0 newAttributes) {
        C35645f0.m144276p(newAttributes, "newAttributes");
        return this;
    }

    @NotNull
    /* renamed from: S0 */
    public final String m163378S0() {
        return this.f146500h;
    }

    @NotNull
    /* renamed from: T0 */
    public final ErrorTypeKind m163379T0() {
        return this.f146496d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1
    @NotNull
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public C40216f mo148718T0(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @NotNull
    /* renamed from: V0 */
    public final C40216f m163381V0(@NotNull List<? extends InterfaceC36437c1> newArguments) {
        C35645f0.m144276p(newArguments, "newArguments");
        InterfaceC36526z0 interfaceC36526z0Mo148013J0 = mo148013J0();
        MemberScope memberScopeMo146279t = mo146279t();
        ErrorTypeKind errorTypeKind = this.f146496d;
        boolean zMo146399K0 = mo146399K0();
        String[] strArr = this.f146499g;
        return new C40216f(interfaceC36526z0Mo148013J0, memberScopeMo146279t, errorTypeKind, newArguments, zMo146399K0, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: t */
    public MemberScope mo146279t() {
        return this.f146495c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38926k
    public C40216f(@NotNull InterfaceC36526z0 constructor, @NotNull MemberScope memberScope, @NotNull ErrorTypeKind kind, @NotNull List<? extends InterfaceC36437c1> arguments, boolean z11, @NotNull String... formatParams) {
        C35645f0.m144276p(constructor, "constructor");
        C35645f0.m144276p(memberScope, "memberScope");
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(arguments, "arguments");
        C35645f0.m144276p(formatParams, "formatParams");
        this.f146494b = constructor;
        this.f146495c = memberScope;
        this.f146496d = kind;
        this.f146497e = arguments;
        this.f146498f = z11;
        this.f146499g = formatParams;
        C35677v0 c35677v0 = C35677v0.f133720a;
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        C35645f0.m144275o(str, "format(format, *args)");
        this.f146500h = str;
    }
}
