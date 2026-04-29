package t60;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35797d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t60.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C40217g implements InterfaceC36526z0 {

    /* renamed from: a */
    @NotNull
    public final ErrorTypeKind f146501a;

    /* renamed from: b */
    @NotNull
    public final String[] f146502b;

    /* renamed from: c */
    @NotNull
    public final String f146503c;

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    /* renamed from: d */
    public boolean mo487d() {
        return false;
    }

    public C40217g(@NotNull ErrorTypeKind kind, @NotNull String... formatParams) {
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(formatParams, "formatParams");
        this.f146501a = kind;
        this.f146502b = formatParams;
        String debugText = ErrorEntity.ERROR_TYPE.getDebugText();
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        C35645f0.m144275o(str, "format(this, *args)");
        String str2 = String.format(debugText, Arrays.copyOf(new Object[]{str}, 1));
        C35645f0.m144275o(str2, "format(this, *args)");
        this.f146503c = str2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: a */
    public InterfaceC36526z0 mo145450a(@NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: c */
    public InterfaceC35860f mo486c() {
        return C40218h.f146504a.m163393h();
    }

    @NotNull
    /* renamed from: e */
    public final ErrorTypeKind m163382e() {
        return this.f146501a;
    }

    @NotNull
    /* renamed from: f */
    public final String m163383f(int i11) {
        return this.f146502b[i11];
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: s */
    public AbstractC35802g mo145453s() {
        return C35797d.f133965i.m145131a();
    }

    @NotNull
    public String toString() {
        return this.f146503c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    public List<InterfaceC35967y0> getParameters() {
        return C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: i */
    public Collection<AbstractC36466d0> mo145452i() {
        return C35381h0.m142535J();
    }
}
