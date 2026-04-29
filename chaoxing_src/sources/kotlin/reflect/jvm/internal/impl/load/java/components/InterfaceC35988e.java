package kotlin.reflect.jvm.internal.impl.load.java.components;

import h60.InterfaceC33579r;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC35988e {

    /* renamed from: a */
    public static final InterfaceC35988e f134625a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.e$a */
    public static class a implements InterfaceC35988e {
        /* renamed from: c */
        public static /* synthetic */ void m145984c(int i11) {
            Object[] objArr = new Object[3];
            switch (i11) {
                case 1:
                    objArr[0] = "owner";
                    break;
                case 2:
                    objArr[0] = "returnType";
                    break;
                case 3:
                    objArr[0] = "valueParameters";
                    break;
                case 4:
                    objArr[0] = "typeParameters";
                    break;
                case 5:
                    objArr[0] = "descriptor";
                    break;
                case 6:
                    objArr[0] = "signatureErrors";
                    break;
                default:
                    objArr[0] = "method";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
            if (i11 == 5 || i11 == 6) {
                objArr[2] = "reportSignatureErrors";
            } else {
                objArr[2] = "resolvePropagatedSignature";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35988e
        /* renamed from: a */
        public void mo145982a(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull List<String> list) {
            if (callableMemberDescriptor == null) {
                m145984c(5);
            }
            if (list == null) {
                m145984c(6);
            }
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.InterfaceC35988e
        @NotNull
        /* renamed from: b */
        public b mo145983b(@NotNull InterfaceC33579r interfaceC33579r, @NotNull InterfaceC35854d interfaceC35854d, @NotNull AbstractC36466d0 abstractC36466d0, @Nullable AbstractC36466d0 abstractC36466d02, @NotNull List<InterfaceC35850b1> list, @NotNull List<InterfaceC35967y0> list2) {
            if (interfaceC33579r == null) {
                m145984c(0);
            }
            if (interfaceC35854d == null) {
                m145984c(1);
            }
            if (abstractC36466d0 == null) {
                m145984c(2);
            }
            if (list == null) {
                m145984c(3);
            }
            if (list2 == null) {
                m145984c(4);
            }
            return new b(abstractC36466d0, abstractC36466d02, list, list2, Collections.EMPTY_LIST, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.components.e$b */
    public static class b {

        /* renamed from: a */
        public final AbstractC36466d0 f134626a;

        /* renamed from: b */
        public final AbstractC36466d0 f134627b;

        /* renamed from: c */
        public final List<InterfaceC35850b1> f134628c;

        /* renamed from: d */
        public final List<InterfaceC35967y0> f134629d;

        /* renamed from: e */
        public final List<String> f134630e;

        /* renamed from: f */
        public final boolean f134631f;

        /* renamed from: a */
        public static /* synthetic */ void m145985a(int i11) {
            String str = (i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) ? 2 : 3];
            switch (i11) {
                case 1:
                    objArr[0] = "valueParameters";
                    break;
                case 2:
                    objArr[0] = "typeParameters";
                    break;
                case 3:
                    objArr[0] = "signatureErrors";
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                    break;
                default:
                    objArr[0] = "returnType";
                    break;
            }
            if (i11 == 4) {
                objArr[1] = "getReturnType";
            } else if (i11 == 5) {
                objArr[1] = "getValueParameters";
            } else if (i11 == 6) {
                objArr[1] = "getTypeParameters";
            } else if (i11 != 7) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
            } else {
                objArr[1] = "getErrors";
            }
            if (i11 != 4 && i11 != 5 && i11 != 6 && i11 != 7) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 != 4 && i11 != 5 && i11 != 6 && i11 != 7) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public b(@NotNull AbstractC36466d0 abstractC36466d0, @Nullable AbstractC36466d0 abstractC36466d02, @NotNull List<InterfaceC35850b1> list, @NotNull List<InterfaceC35967y0> list2, @NotNull List<String> list3, boolean z11) {
            if (abstractC36466d0 == null) {
                m145985a(0);
            }
            if (list == null) {
                m145985a(1);
            }
            if (list2 == null) {
                m145985a(2);
            }
            if (list3 == null) {
                m145985a(3);
            }
            this.f134626a = abstractC36466d0;
            this.f134627b = abstractC36466d02;
            this.f134628c = list;
            this.f134629d = list2;
            this.f134630e = list3;
            this.f134631f = z11;
        }

        @NotNull
        /* renamed from: b */
        public List<String> m145986b() {
            List<String> list = this.f134630e;
            if (list == null) {
                m145985a(7);
            }
            return list;
        }

        @Nullable
        /* renamed from: c */
        public AbstractC36466d0 m145987c() {
            return this.f134627b;
        }

        @NotNull
        /* renamed from: d */
        public AbstractC36466d0 m145988d() {
            AbstractC36466d0 abstractC36466d0 = this.f134626a;
            if (abstractC36466d0 == null) {
                m145985a(4);
            }
            return abstractC36466d0;
        }

        @NotNull
        /* renamed from: e */
        public List<InterfaceC35967y0> m145989e() {
            List<InterfaceC35967y0> list = this.f134629d;
            if (list == null) {
                m145985a(6);
            }
            return list;
        }

        @NotNull
        /* renamed from: f */
        public List<InterfaceC35850b1> m145990f() {
            List<InterfaceC35850b1> list = this.f134628c;
            if (list == null) {
                m145985a(5);
            }
            return list;
        }

        /* renamed from: g */
        public boolean m145991g() {
            return this.f134631f;
        }
    }

    /* renamed from: a */
    void mo145982a(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull List<String> list);

    @NotNull
    /* renamed from: b */
    b mo145983b(@NotNull InterfaceC33579r interfaceC33579r, @NotNull InterfaceC35854d interfaceC35854d, @NotNull AbstractC36466d0 abstractC36466d0, @Nullable AbstractC36466d0 abstractC36466d02, @NotNull List<InterfaceC35850b1> list, @NotNull List<InterfaceC35967y0> list2);
}
