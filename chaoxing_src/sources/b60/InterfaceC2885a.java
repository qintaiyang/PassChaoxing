package b60;

import java.util.Collection;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b60.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC2885a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b60.a$a */
    public static final class a implements InterfaceC2885a {

        /* renamed from: a */
        @NotNull
        public static final a f2883a = new a();

        @Override // b60.InterfaceC2885a
        @NotNull
        /* renamed from: b */
        public Collection<InterfaceC35851c> mo3997b(@NotNull InterfaceC35854d classDescriptor) {
            C35645f0.m144276p(classDescriptor, "classDescriptor");
            return C35381h0.m142535J();
        }

        @Override // b60.InterfaceC2885a
        @NotNull
        /* renamed from: c */
        public Collection<AbstractC36466d0> mo3998c(@NotNull InterfaceC35854d classDescriptor) {
            C35645f0.m144276p(classDescriptor, "classDescriptor");
            return C35381h0.m142535J();
        }

        @Override // b60.InterfaceC2885a
        @NotNull
        /* renamed from: d */
        public Collection<InterfaceC35955s0> mo3999d(@NotNull C36206f name, @NotNull InterfaceC35854d classDescriptor) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(classDescriptor, "classDescriptor");
            return C35381h0.m142535J();
        }

        @Override // b60.InterfaceC2885a
        @NotNull
        /* renamed from: e */
        public Collection<C36206f> mo4000e(@NotNull InterfaceC35854d classDescriptor) {
            C35645f0.m144276p(classDescriptor, "classDescriptor");
            return C35381h0.m142535J();
        }
    }

    @NotNull
    /* renamed from: b */
    Collection<InterfaceC35851c> mo3997b(@NotNull InterfaceC35854d interfaceC35854d);

    @NotNull
    /* renamed from: c */
    Collection<AbstractC36466d0> mo3998c(@NotNull InterfaceC35854d interfaceC35854d);

    @NotNull
    /* renamed from: d */
    Collection<InterfaceC35955s0> mo3999d(@NotNull C36206f c36206f, @NotNull InterfaceC35854d interfaceC35854d);

    @NotNull
    /* renamed from: e */
    Collection<C36206f> mo4000e(@NotNull InterfaceC35854d interfaceC35854d);
}
