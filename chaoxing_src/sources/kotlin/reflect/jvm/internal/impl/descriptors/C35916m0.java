package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35916m0 {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35863g f134471a;

    /* renamed from: b */
    @NotNull
    public final List<InterfaceC36437c1> f134472b;

    /* renamed from: c */
    @Nullable
    public final C35916m0 f134473c;

    /* JADX WARN: Multi-variable type inference failed */
    public C35916m0(@NotNull InterfaceC35863g classifierDescriptor, @NotNull List<? extends InterfaceC36437c1> arguments, @Nullable C35916m0 c35916m0) {
        C35645f0.m144276p(classifierDescriptor, "classifierDescriptor");
        C35645f0.m144276p(arguments, "arguments");
        this.f134471a = classifierDescriptor;
        this.f134472b = arguments;
        this.f134473c = c35916m0;
    }

    @NotNull
    /* renamed from: a */
    public final List<InterfaceC36437c1> m145760a() {
        return this.f134472b;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC35863g m145761b() {
        return this.f134471a;
    }

    @Nullable
    /* renamed from: c */
    public final C35916m0 m145762c() {
        return this.f134473c;
    }
}
