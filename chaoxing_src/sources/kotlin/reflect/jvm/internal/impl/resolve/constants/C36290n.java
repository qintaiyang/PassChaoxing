package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36290n implements InterfaceC36526z0 {

    /* renamed from: a */
    public final long f135658a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35855d0 f135659b;

    /* renamed from: c */
    @NotNull
    public final ArrayList<AbstractC36466d0> f135660c;

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    /* renamed from: d */
    public boolean mo487d() {
        return false;
    }

    @Nullable
    /* renamed from: e */
    public Void m148057e() {
        return null;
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
    /* renamed from: i */
    public Collection<AbstractC36466d0> mo145452i() {
        return this.f135660c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    /* renamed from: s */
    public AbstractC35802g mo145453s() {
        return this.f135659b.mo145426s();
    }

    @NotNull
    public String toString() {
        return "IntegerValueType(" + this.f135658a + ')';
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    /* renamed from: c */
    public /* bridge */ /* synthetic */ InterfaceC35860f mo486c() {
        return (InterfaceC35860f) m148057e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0
    @NotNull
    public List<InterfaceC35967y0> getParameters() {
        return C35381h0.m142535J();
    }
}
