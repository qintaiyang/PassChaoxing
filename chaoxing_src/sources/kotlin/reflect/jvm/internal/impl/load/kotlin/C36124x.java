package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36124x implements InterfaceC36123w<AbstractC36111k> {

    /* renamed from: a */
    @NotNull
    public static final C36124x f135052a = new C36124x();

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36123w
    @Nullable
    /* renamed from: b */
    public String mo146679b(@NotNull InterfaceC35854d classDescriptor) {
        C35645f0.m144276p(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36123w
    @Nullable
    /* renamed from: c */
    public AbstractC36466d0 mo146680c(AbstractC36466d0 kotlinType) {
        C35645f0.m144276p(kotlinType, "kotlinType");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36123w
    @Nullable
    /* renamed from: d */
    public String mo146681d(InterfaceC35854d classDescriptor) {
        C35645f0.m144276p(classDescriptor, "classDescriptor");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36123w
    /* renamed from: e */
    public void mo146682e(@NotNull AbstractC36466d0 kotlinType, @NotNull InterfaceC35854d descriptor) {
        C35645f0.m144276p(kotlinType, "kotlinType");
        C35645f0.m144276p(descriptor, "descriptor");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36123w
    @NotNull
    /* renamed from: f */
    public AbstractC36466d0 mo146683f(@NotNull Collection<? extends AbstractC36466d0> types) {
        C35645f0.m144276p(types, "types");
        throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + C35411r0.m143370r3(types, null, null, null, 0, null, null, 63, null));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36123w
    @Nullable
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC36111k mo146678a(@NotNull InterfaceC35854d classDescriptor) {
        C35645f0.m144276p(classDescriptor, "classDescriptor");
        return null;
    }
}
