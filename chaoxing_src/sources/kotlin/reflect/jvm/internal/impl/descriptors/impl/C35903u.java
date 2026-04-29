package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35903u implements InterfaceC35902t {

    /* renamed from: a */
    @NotNull
    public final List<ModuleDescriptorImpl> f134410a;

    /* renamed from: b */
    @NotNull
    public final Set<ModuleDescriptorImpl> f134411b;

    /* renamed from: c */
    @NotNull
    public final List<ModuleDescriptorImpl> f134412c;

    /* renamed from: d */
    @NotNull
    public final Set<ModuleDescriptorImpl> f134413d;

    public C35903u(@NotNull List<ModuleDescriptorImpl> allDependencies, @NotNull Set<ModuleDescriptorImpl> modulesWhoseInternalsAreVisible, @NotNull List<ModuleDescriptorImpl> directExpectedByDependencies, @NotNull Set<ModuleDescriptorImpl> allExpectedByDependencies) {
        C35645f0.m144276p(allDependencies, "allDependencies");
        C35645f0.m144276p(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        C35645f0.m144276p(directExpectedByDependencies, "directExpectedByDependencies");
        C35645f0.m144276p(allExpectedByDependencies, "allExpectedByDependencies");
        this.f134410a = allDependencies;
        this.f134411b = modulesWhoseInternalsAreVisible;
        this.f134412c = directExpectedByDependencies;
        this.f134413d = allExpectedByDependencies;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.InterfaceC35902t
    @NotNull
    /* renamed from: a */
    public List<ModuleDescriptorImpl> mo145695a() {
        return this.f134412c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.InterfaceC35902t
    @NotNull
    /* renamed from: b */
    public Set<ModuleDescriptorImpl> mo145696b() {
        return this.f134411b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.InterfaceC35902t
    @NotNull
    /* renamed from: c */
    public List<ModuleDescriptorImpl> mo145697c() {
        return this.f134410a;
    }
}
