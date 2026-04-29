package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35851c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.AbstractC36308g;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35984a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.a$a */
    public static class a extends AbstractC36308g {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36375m f134614a;

        /* renamed from: b */
        public final /* synthetic */ Set f134615b;

        /* renamed from: c */
        public final /* synthetic */ boolean f134616c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.a$a$a, reason: collision with other inner class name */
        public class C42256a implements InterfaceC39210l<CallableMemberDescriptor, C35487h2> {
            /* renamed from: a */
            private static /* synthetic */ void m145967a(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
            }

            public C42256a() {
            }

            @Override // q50.InterfaceC39210l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public C35487h2 invoke(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
                if (callableMemberDescriptor == null) {
                    m145967a(0);
                }
                a.this.f134614a.mo132045a(callableMemberDescriptor);
                return C35487h2.f133515a;
            }
        }

        /* renamed from: f */
        private static /* synthetic */ void m145965f(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "fromSuper";
            } else if (i11 == 2) {
                objArr[0] = "fromCurrent";
            } else if (i11 == 3) {
                objArr[0] = "member";
            } else if (i11 != 4) {
                objArr[0] = "fakeOverride";
            } else {
                objArr[0] = "overridden";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
            if (i11 == 1 || i11 == 2) {
                objArr[2] = "conflict";
            } else if (i11 == 3 || i11 == 4) {
                objArr[2] = "setOverriddenDescriptors";
            } else {
                objArr[2] = "addFakeOverride";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public a(InterfaceC36375m interfaceC36375m, Set set, boolean z11) {
            this.f134614a = interfaceC36375m;
            this.f134615b = set;
            this.f134616c = z11;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.AbstractC36309h
        /* renamed from: a */
        public void mo145604a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
            if (callableMemberDescriptor == null) {
                m145965f(0);
            }
            OverridingUtil.m147939K(callableMemberDescriptor, new C42256a());
            this.f134615b.add(callableMemberDescriptor);
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.AbstractC36309h
        /* renamed from: d */
        public void mo145966d(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull Collection<? extends CallableMemberDescriptor> collection) {
            if (callableMemberDescriptor == null) {
                m145965f(3);
            }
            if (collection == null) {
                m145965f(4);
            }
            if (!this.f134616c || callableMemberDescriptor.mo145351h() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                super.mo145966d(callableMemberDescriptor, collection);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.AbstractC36308g
        /* renamed from: e */
        public void mo145605e(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull CallableMemberDescriptor callableMemberDescriptor2) {
            if (callableMemberDescriptor == null) {
                m145965f(1);
            }
            if (callableMemberDescriptor2 == null) {
                m145965f(2);
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m145960a(int i11) {
        String str = i11 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 18 ? 3 : 2];
        switch (i11) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i11 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i11) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    @Nullable
    /* renamed from: b */
    public static InterfaceC35850b1 m145961b(@NotNull C36206f c36206f, @NotNull InterfaceC35854d interfaceC35854d) {
        if (c36206f == null) {
            m145960a(19);
        }
        if (interfaceC35854d == null) {
            m145960a(20);
        }
        Collection<InterfaceC35851c> collectionMo469f = interfaceC35854d.mo469f();
        if (collectionMo469f.size() != 1) {
            return null;
        }
        for (InterfaceC35850b1 interfaceC35850b1 : collectionMo469f.iterator().next().mo145382g()) {
            if (interfaceC35850b1.getName().equals(c36206f)) {
                return interfaceC35850b1;
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static <D extends CallableMemberDescriptor> Collection<D> m145962c(@NotNull C36206f c36206f, @NotNull Collection<D> collection, @NotNull Collection<D> collection2, @NotNull InterfaceC35854d interfaceC35854d, @NotNull InterfaceC36375m interfaceC36375m, @NotNull OverridingUtil overridingUtil, boolean z11) {
        if (c36206f == null) {
            m145960a(12);
        }
        if (collection == null) {
            m145960a(13);
        }
        if (collection2 == null) {
            m145960a(14);
        }
        if (interfaceC35854d == null) {
            m145960a(15);
        }
        if (interfaceC36375m == null) {
            m145960a(16);
        }
        if (overridingUtil == null) {
            m145960a(17);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        overridingUtil.m147969v(c36206f, collection, collection2, interfaceC35854d, new a(interfaceC36375m, linkedHashSet, z11));
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: d */
    public static <D extends CallableMemberDescriptor> Collection<D> m145963d(@NotNull C36206f c36206f, @NotNull Collection<D> collection, @NotNull Collection<D> collection2, @NotNull InterfaceC35854d interfaceC35854d, @NotNull InterfaceC36375m interfaceC36375m, @NotNull OverridingUtil overridingUtil) {
        if (c36206f == null) {
            m145960a(0);
        }
        if (collection == null) {
            m145960a(1);
        }
        if (collection2 == null) {
            m145960a(2);
        }
        if (interfaceC35854d == null) {
            m145960a(3);
        }
        if (interfaceC36375m == null) {
            m145960a(4);
        }
        if (overridingUtil == null) {
            m145960a(5);
        }
        return m145962c(c36206f, collection, collection2, interfaceC35854d, interfaceC36375m, overridingUtil, false);
    }

    @NotNull
    /* renamed from: e */
    public static <D extends CallableMemberDescriptor> Collection<D> m145964e(@NotNull C36206f c36206f, @NotNull Collection<D> collection, @NotNull Collection<D> collection2, @NotNull InterfaceC35854d interfaceC35854d, @NotNull InterfaceC36375m interfaceC36375m, @NotNull OverridingUtil overridingUtil) {
        if (c36206f == null) {
            m145960a(6);
        }
        if (collection == null) {
            m145960a(7);
        }
        if (collection2 == null) {
            m145960a(8);
        }
        if (interfaceC35854d == null) {
            m145960a(9);
        }
        if (interfaceC36375m == null) {
            m145960a(10);
        }
        if (overridingUtil == null) {
            m145960a(11);
        }
        return m145962c(c36206f, collection, collection2, interfaceC35854d, interfaceC36375m, overridingUtil, true);
    }
}
