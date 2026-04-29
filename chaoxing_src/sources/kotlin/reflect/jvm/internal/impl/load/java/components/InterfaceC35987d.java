package kotlin.reflect.jvm.internal.impl.load.java.components;

import h60.InterfaceC33568g;
import h60.InterfaceC33573l;
import h60.InterfaceC33575n;
import h60.InterfaceC33578q;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35920o0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35987d {

    /* renamed from: a */
    public static final InterfaceC35987d f134624a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.d$a */
    public static class a implements InterfaceC35987d {
        /* renamed from: f */
        public static /* synthetic */ void m145981f(int i11) {
            Object[] objArr = new Object[3];
            switch (i11) {
                case 1:
                    objArr[0] = "member";
                    break;
                case 2:
                case 4:
                case 6:
                case 8:
                    objArr[0] = "descriptor";
                    break;
                case 3:
                    objArr[0] = "element";
                    break;
                case 5:
                    objArr[0] = "field";
                    break;
                case 7:
                    objArr[0] = "javaClass";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
            switch (i11) {
                case 1:
                case 2:
                    objArr[2] = "recordMethod";
                    break;
                case 3:
                case 4:
                    objArr[2] = "recordConstructor";
                    break;
                case 5:
                case 6:
                    objArr[2] = "recordField";
                    break;
                case 7:
                case 8:
                    objArr[2] = "recordClass";
                    break;
                default:
                    objArr[2] = "getClassResolvedFromSource";
                    break;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35987d
        /* renamed from: a */
        public void mo145976a(@NotNull InterfaceC33575n interfaceC33575n, @NotNull InterfaceC35920o0 interfaceC35920o0) {
            if (interfaceC33575n == null) {
                m145981f(5);
            }
            if (interfaceC35920o0 == null) {
                m145981f(6);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35987d
        /* renamed from: b */
        public void mo145977b(@NotNull InterfaceC33568g interfaceC33568g, @NotNull InterfaceC35854d interfaceC35854d) {
            if (interfaceC33568g == null) {
                m145981f(7);
            }
            if (interfaceC35854d == null) {
                m145981f(8);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35987d
        /* renamed from: c */
        public void mo145978c(@NotNull InterfaceC33573l interfaceC33573l, @NotNull InterfaceC35909j interfaceC35909j) {
            if (interfaceC33573l == null) {
                m145981f(3);
            }
            if (interfaceC35909j == null) {
                m145981f(4);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35987d
        @Nullable
        /* renamed from: d */
        public InterfaceC35854d mo145979d(@NotNull C36203c c36203c) {
            if (c36203c != null) {
                return null;
            }
            m145981f(0);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35987d
        /* renamed from: e */
        public void mo145980e(@NotNull InterfaceC33578q interfaceC33578q, @NotNull InterfaceC35955s0 interfaceC35955s0) {
            if (interfaceC33578q == null) {
                m145981f(1);
            }
            if (interfaceC35955s0 == null) {
                m145981f(2);
            }
        }
    }

    /* renamed from: a */
    void mo145976a(@NotNull InterfaceC33575n interfaceC33575n, @NotNull InterfaceC35920o0 interfaceC35920o0);

    /* renamed from: b */
    void mo145977b(@NotNull InterfaceC33568g interfaceC33568g, @NotNull InterfaceC35854d interfaceC35854d);

    /* renamed from: c */
    void mo145978c(@NotNull InterfaceC33573l interfaceC33573l, @NotNull InterfaceC35909j interfaceC35909j);

    @Nullable
    /* renamed from: d */
    InterfaceC35854d mo145979d(@NotNull C36203c c36203c);

    /* renamed from: e */
    void mo145980e(@NotNull InterfaceC33578q interfaceC33578q, @NotNull InterfaceC35955s0 interfaceC35955s0);
}
