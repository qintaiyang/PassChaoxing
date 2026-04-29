package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36497o extends AbstractC36473f1 {

    /* renamed from: c */
    @NotNull
    public final AbstractC36473f1 f136119c;

    public C36497o(@NotNull AbstractC36473f1 substitution) {
        C35645f0.m144276p(substitution, "substitution");
        this.f136119c = substitution;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    /* renamed from: a */
    public boolean mo148736a() {
        return this.f136119c.mo148736a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    /* renamed from: b */
    public boolean mo148010b() {
        return this.f136119c.mo148010b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    @NotNull
    /* renamed from: d */
    public InterfaceC35844e mo148897d(@NotNull InterfaceC35844e annotations) {
        C35645f0.m144276p(annotations, "annotations");
        return this.f136119c.mo148897d(annotations);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    @Nullable
    /* renamed from: e */
    public InterfaceC36437c1 mo146262e(@NotNull AbstractC36466d0 key) {
        C35645f0.m144276p(key, "key");
        return this.f136119c.mo146262e(key);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    /* renamed from: f */
    public boolean mo146263f() {
        return this.f136119c.mo146263f();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1
    @NotNull
    /* renamed from: g */
    public AbstractC36466d0 mo148898g(@NotNull AbstractC36466d0 topLevelType, @NotNull Variance position) {
        C35645f0.m144276p(topLevelType, "topLevelType");
        C35645f0.m144276p(position, "position");
        return this.f136119c.mo148898g(topLevelType, position);
    }
}
