package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36474g;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import v60.InterfaceC40669g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36448f extends AbstractC36474g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.f$a */
    public static final class a extends AbstractC36448f {

        /* renamed from: a */
        @NotNull
        public static final a f136059a = new a();

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f
        @Nullable
        /* renamed from: b */
        public InterfaceC35854d mo148840b(@NotNull C36202b classId) {
            C35645f0.m144276p(classId, "classId");
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f
        @NotNull
        /* renamed from: c */
        public <S extends MemberScope> S mo148841c(@NotNull InterfaceC35854d classDescriptor, @NotNull InterfaceC39199a<? extends S> compute) {
            C35645f0.m144276p(classDescriptor, "classDescriptor");
            C35645f0.m144276p(compute, "compute");
            return compute.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f
        /* renamed from: d */
        public boolean mo148842d(@NotNull InterfaceC35855d0 moduleDescriptor) {
            C35645f0.m144276p(moduleDescriptor, "moduleDescriptor");
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f
        /* renamed from: e */
        public boolean mo148843e(@NotNull InterfaceC36526z0 typeConstructor) {
            C35645f0.m144276p(typeConstructor, "typeConstructor");
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f
        @NotNull
        /* renamed from: g */
        public Collection<AbstractC36466d0> mo148845g(@NotNull InterfaceC35854d classDescriptor) {
            C35645f0.m144276p(classDescriptor, "classDescriptor");
            Collection<AbstractC36466d0> collectionMo145452i = classDescriptor.mo477q().mo145452i();
            C35645f0.m144275o(collectionMo145452i, "classDescriptor.typeConstructor.supertypes");
            return collectionMo145452i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36474g
        @NotNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public AbstractC36466d0 mo148847a(@NotNull InterfaceC40669g type) {
            C35645f0.m144276p(type, "type");
            return (AbstractC36466d0) type;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f
        @Nullable
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public InterfaceC35854d mo148844f(@NotNull InterfaceC35911k descriptor) {
            C35645f0.m144276p(descriptor, "descriptor");
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    public abstract InterfaceC35854d mo148840b(@NotNull C36202b c36202b);

    @NotNull
    /* renamed from: c */
    public abstract <S extends MemberScope> S mo148841c(@NotNull InterfaceC35854d interfaceC35854d, @NotNull InterfaceC39199a<? extends S> interfaceC39199a);

    /* renamed from: d */
    public abstract boolean mo148842d(@NotNull InterfaceC35855d0 interfaceC35855d0);

    /* renamed from: e */
    public abstract boolean mo148843e(@NotNull InterfaceC36526z0 interfaceC36526z0);

    @Nullable
    /* renamed from: f */
    public abstract InterfaceC35860f mo148844f(@NotNull InterfaceC35911k interfaceC35911k);

    @NotNull
    /* renamed from: g */
    public abstract Collection<AbstractC36466d0> mo148845g(@NotNull InterfaceC35854d interfaceC35854d);

    @NotNull
    /* renamed from: h */
    public abstract AbstractC36466d0 mo148847a(@NotNull InterfaceC40669g interfaceC40669g);
}
