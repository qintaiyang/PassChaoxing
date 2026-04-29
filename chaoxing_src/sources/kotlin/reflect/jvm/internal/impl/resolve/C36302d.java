package kotlin.reflect.jvm.internal.impl.resolve;

import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import com.baidu.entity.p132pb.PoiResult;
import com.google.gson.internal.bind.TypeAdapters;
import com.tencent.connect.common.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35805j;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35954s;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35855d0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35856d1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35912k0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35917n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35919o;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35924q0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35926r0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35959u0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36208h;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC36447e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p929rq.C39598f;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36302d {

    /* renamed from: a */
    public static final C36203c f135664a = new C36203c("kotlin.jvm.JvmName");

    /* renamed from: b */
    public static final /* synthetic */ boolean f135665b = false;

    /* renamed from: E */
    public static boolean m148073E(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m148082a(1);
        }
        while (interfaceC35911k != null) {
            if (m148102u(interfaceC35911k) || m148106y(interfaceC35911k)) {
                return true;
            }
            interfaceC35911k = interfaceC35911k.mo468b();
        }
        return false;
    }

    /* renamed from: A */
    public static boolean m148069A(@Nullable InterfaceC35911k interfaceC35911k) {
        return m148072D(interfaceC35911k, ClassKind.ENUM_CLASS);
    }

    /* renamed from: B */
    public static boolean m148070B(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m148082a(36);
        }
        return m148072D(interfaceC35911k, ClassKind.ENUM_ENTRY);
    }

    /* renamed from: C */
    public static boolean m148071C(@Nullable InterfaceC35911k interfaceC35911k) {
        return m148072D(interfaceC35911k, ClassKind.INTERFACE);
    }

    /* renamed from: D */
    public static boolean m148072D(@Nullable InterfaceC35911k interfaceC35911k, @NotNull ClassKind classKind) {
        if (classKind == null) {
            m148082a(37);
        }
        return (interfaceC35911k instanceof InterfaceC35854d) && ((InterfaceC35854d) interfaceC35911k).mo470h() == classKind;
    }

    /* renamed from: F */
    public static boolean m148074F(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC35911k interfaceC35911k) {
        if (abstractC36466d0 == null) {
            m148082a(30);
        }
        if (interfaceC35911k == null) {
            m148082a(31);
        }
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c == null) {
            return false;
        }
        InterfaceC35911k interfaceC35911kMo145348a = interfaceC35860fMo486c.mo145348a();
        return (interfaceC35911kMo145348a instanceof InterfaceC35860f) && (interfaceC35911k instanceof InterfaceC35860f) && ((InterfaceC35860f) interfaceC35911k).mo477q().equals(((InterfaceC35860f) interfaceC35911kMo145348a).mo477q());
    }

    /* renamed from: G */
    public static boolean m148075G(@Nullable InterfaceC35911k interfaceC35911k) {
        return (m148072D(interfaceC35911k, ClassKind.CLASS) || m148072D(interfaceC35911k, ClassKind.INTERFACE)) && ((InterfaceC35854d) interfaceC35911k).mo472i() == Modality.SEALED;
    }

    /* renamed from: H */
    public static boolean m148076H(@NotNull InterfaceC35854d interfaceC35854d, @NotNull InterfaceC35854d interfaceC35854d2) {
        if (interfaceC35854d == null) {
            m148082a(28);
        }
        if (interfaceC35854d2 == null) {
            m148082a(29);
        }
        return m148077I(interfaceC35854d.mo145407u(), interfaceC35854d2.mo145348a());
    }

    /* renamed from: I */
    public static boolean m148077I(@NotNull AbstractC36466d0 abstractC36466d0, @NotNull InterfaceC35911k interfaceC35911k) {
        if (abstractC36466d0 == null) {
            m148082a(32);
        }
        if (interfaceC35911k == null) {
            m148082a(33);
        }
        if (m148074F(abstractC36466d0, interfaceC35911k)) {
            return true;
        }
        Iterator<AbstractC36466d0> it = abstractC36466d0.mo148013J0().mo145452i().iterator();
        while (it.hasNext()) {
            if (m148077I(it.next(), interfaceC35911k)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: J */
    public static boolean m148078J(@Nullable InterfaceC35911k interfaceC35911k) {
        return interfaceC35911k != null && (interfaceC35911k.mo468b() instanceof InterfaceC35864g0);
    }

    /* renamed from: K */
    public static boolean m148079K(@NotNull InterfaceC35856d1 interfaceC35856d1, @NotNull AbstractC36466d0 abstractC36466d0) {
        if (interfaceC35856d1 == null) {
            m148082a(66);
        }
        if (abstractC36466d0 == null) {
            m148082a(67);
        }
        if (interfaceC35856d1.mo145430E() || C36469e0.m148892a(abstractC36466d0)) {
            return false;
        }
        if (C36482i1.m148917b(abstractC36466d0)) {
            return true;
        }
        AbstractC35802g abstractC35802gM148117j = DescriptorUtilsKt.m148117j(interfaceC35856d1);
        if (!AbstractC35802g.m145190s0(abstractC36466d0)) {
            InterfaceC36447e interfaceC36447e = InterfaceC36447e.f136058a;
            if (!interfaceC36447e.mo148838a(abstractC35802gM148117j.m145217W(), abstractC36466d0) && !interfaceC36447e.mo148838a(abstractC35802gM148117j.m145208K().mo145407u(), abstractC36466d0) && !interfaceC36447e.mo148838a(abstractC35802gM148117j.m145224i(), abstractC36466d0)) {
                C35805j c35805j = C35805j.f134106a;
                if (!C35805j.m145260d(abstractC36466d0)) {
                    return false;
                }
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: L */
    public static <D extends CallableMemberDescriptor> D m148080L(@NotNull D d11) {
        if (d11 == null) {
            m148082a(59);
        }
        while (d11.mo145351h() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            Collection<? extends CallableMemberDescriptor> collectionMo145349e = d11.mo145349e();
            if (collectionMo145349e.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + d11);
            }
            d11 = (D) collectionMo145349e.iterator().next();
        }
        return d11;
    }

    @NotNull
    /* renamed from: M */
    public static <D extends InterfaceC35919o> D m148081M(@NotNull D d11) {
        if (d11 == null) {
            m148082a(64);
        }
        if (d11 instanceof CallableMemberDescriptor) {
            return m148080L((CallableMemberDescriptor) d11);
        }
        if (d11 == null) {
            m148082a(65);
        }
        return d11;
    }

    /* renamed from: b */
    public static boolean m148083b(@NotNull InterfaceC35911k interfaceC35911k, @NotNull InterfaceC35911k interfaceC35911k2) {
        if (interfaceC35911k == null) {
            m148082a(16);
        }
        if (interfaceC35911k2 == null) {
            m148082a(17);
        }
        return m148088g(interfaceC35911k).equals(m148088g(interfaceC35911k2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static <D extends InterfaceC35834a> void m148084c(@NotNull D d11, @NotNull Set<D> set) {
        if (d11 == null) {
            m148082a(73);
        }
        if (set == 0) {
            m148082a(74);
        }
        if (set.contains(d11)) {
            return;
        }
        Iterator<? extends InterfaceC35834a> it = d11.mo145348a().mo145349e().iterator();
        while (it.hasNext()) {
            InterfaceC35834a interfaceC35834aMo145348a = it.next().mo145348a();
            m148084c(interfaceC35834aMo145348a, set);
            set.add(interfaceC35834aMo145348a);
        }
    }

    @NotNull
    /* renamed from: d */
    public static <D extends InterfaceC35834a> Set<D> m148085d(@NotNull D d11) {
        if (d11 == null) {
            m148082a(71);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m148084c(d11.mo145348a(), linkedHashSet);
        return linkedHashSet;
    }

    @NotNull
    /* renamed from: e */
    public static InterfaceC35854d m148086e(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148082a(45);
        }
        return m148087f(abstractC36466d0.mo148013J0());
    }

    @NotNull
    /* renamed from: f */
    public static InterfaceC35854d m148087f(@NotNull InterfaceC36526z0 interfaceC36526z0) {
        if (interfaceC36526z0 == null) {
            m148082a(46);
        }
        InterfaceC35854d interfaceC35854d = (InterfaceC35854d) interfaceC36526z0.mo486c();
        if (interfaceC35854d == null) {
            m148082a(47);
        }
        return interfaceC35854d;
    }

    @NotNull
    /* renamed from: g */
    public static InterfaceC35855d0 m148088g(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m148082a(21);
        }
        InterfaceC35855d0 interfaceC35855d0M148089h = m148089h(interfaceC35911k);
        if (interfaceC35855d0M148089h == null) {
            m148082a(22);
        }
        return interfaceC35855d0M148089h;
    }

    @Nullable
    /* renamed from: h */
    public static InterfaceC35855d0 m148089h(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m148082a(23);
        }
        while (interfaceC35911k != null) {
            if (interfaceC35911k instanceof InterfaceC35855d0) {
                return (InterfaceC35855d0) interfaceC35911k;
            }
            if (interfaceC35911k instanceof InterfaceC35912k0) {
                return ((InterfaceC35912k0) interfaceC35911k).mo145454D0();
            }
            interfaceC35911k = interfaceC35911k.mo468b();
        }
        return null;
    }

    @Nullable
    /* renamed from: i */
    public static InterfaceC35855d0 m148090i(@NotNull AbstractC36466d0 abstractC36466d0) {
        if (abstractC36466d0 == null) {
            m148082a(20);
        }
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        if (interfaceC35860fMo486c == null) {
            return null;
        }
        return m148089h(interfaceC35860fMo486c);
    }

    @NotNull
    /* renamed from: j */
    public static InterfaceC35959u0 m148091j(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m148082a(82);
        }
        if (interfaceC35911k instanceof InterfaceC35924q0) {
            interfaceC35911k = ((InterfaceC35924q0) interfaceC35911k).mo145713i0();
        }
        if (interfaceC35911k instanceof InterfaceC35917n) {
            InterfaceC35959u0 interfaceC35959u0Mo132017b = ((InterfaceC35917n) interfaceC35911k).getSource().mo132017b();
            if (interfaceC35959u0Mo132017b == null) {
                m148082a(83);
            }
            return interfaceC35959u0Mo132017b;
        }
        InterfaceC35959u0 interfaceC35959u0 = InterfaceC35959u0.f134544a;
        if (interfaceC35959u0 == null) {
            m148082a(84);
        }
        return interfaceC35959u0;
    }

    @NotNull
    /* renamed from: k */
    public static AbstractC35954s m148092k(@NotNull InterfaceC35854d interfaceC35854d, boolean z11) {
        if (interfaceC35854d == null) {
            m148082a(48);
        }
        ClassKind classKindMo470h = interfaceC35854d.mo470h();
        if (classKindMo470h == ClassKind.ENUM_CLASS || classKindMo470h.isSingleton()) {
            AbstractC35954s abstractC35954s = C35925r.f134475a;
            if (abstractC35954s == null) {
                m148082a(49);
            }
            return abstractC35954s;
        }
        if (m148075G(interfaceC35854d)) {
            if (z11) {
                AbstractC35954s abstractC35954s2 = C35925r.f134477c;
                if (abstractC35954s2 == null) {
                    m148082a(50);
                }
                return abstractC35954s2;
            }
            AbstractC35954s abstractC35954s3 = C35925r.f134475a;
            if (abstractC35954s3 == null) {
                m148082a(51);
            }
            return abstractC35954s3;
        }
        if (m148102u(interfaceC35854d)) {
            AbstractC35954s abstractC35954s4 = C35925r.f134486l;
            if (abstractC35954s4 == null) {
                m148082a(52);
            }
            return abstractC35954s4;
        }
        AbstractC35954s abstractC35954s5 = C35925r.f134479e;
        if (abstractC35954s5 == null) {
            m148082a(53);
        }
        return abstractC35954s5;
    }

    @Nullable
    /* renamed from: l */
    public static InterfaceC35926r0 m148093l(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m148082a(0);
        }
        if (interfaceC35911k instanceof InterfaceC35854d) {
            return ((InterfaceC35854d) interfaceC35911k).mo145418W();
        }
        return null;
    }

    @NotNull
    /* renamed from: m */
    public static C36204d m148094m(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m148082a(2);
        }
        C36203c c36203cM148096o = m148096o(interfaceC35911k);
        return c36203cM148096o != null ? c36203cM148096o.m147311j() : m148097p(interfaceC35911k);
    }

    @NotNull
    /* renamed from: n */
    public static C36203c m148095n(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m148082a(3);
        }
        C36203c c36203cM148096o = m148096o(interfaceC35911k);
        if (c36203cM148096o == null) {
            c36203cM148096o = m148097p(interfaceC35911k).m147324l();
        }
        if (c36203cM148096o == null) {
            m148082a(4);
        }
        return c36203cM148096o;
    }

    @Nullable
    /* renamed from: o */
    public static C36203c m148096o(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m148082a(5);
        }
        if ((interfaceC35911k instanceof InterfaceC35855d0) || C40218h.m163387m(interfaceC35911k)) {
            return C36203c.f135291c;
        }
        if (interfaceC35911k instanceof InterfaceC35912k0) {
            return ((InterfaceC35912k0) interfaceC35911k).mo145458d();
        }
        if (interfaceC35911k instanceof InterfaceC35864g0) {
            return ((InterfaceC35864g0) interfaceC35911k).mo145436d();
        }
        return null;
    }

    @NotNull
    /* renamed from: p */
    public static C36204d m148097p(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m148082a(6);
        }
        C36204d c36204dM147315c = m148094m(interfaceC35911k.mo468b()).m147315c(interfaceC35911k.getName());
        if (c36204dM147315c == null) {
            m148082a(7);
        }
        return c36204dM147315c;
    }

    @Nullable
    /* renamed from: q */
    public static <D extends InterfaceC35911k> D m148098q(@Nullable InterfaceC35911k interfaceC35911k, @NotNull Class<D> cls) {
        if (cls == null) {
            m148082a(18);
        }
        return (D) m148099r(interfaceC35911k, cls, true);
    }

    @Nullable
    /* renamed from: r */
    public static <D extends InterfaceC35911k> D m148099r(@Nullable InterfaceC35911k interfaceC35911k, @NotNull Class<D> cls, boolean z11) {
        if (cls == null) {
            m148082a(19);
        }
        if (interfaceC35911k == null) {
            return null;
        }
        if (z11) {
            interfaceC35911k = (D) interfaceC35911k.mo468b();
        }
        while (interfaceC35911k != null) {
            if (cls.isInstance(interfaceC35911k)) {
                return (D) interfaceC35911k;
            }
            interfaceC35911k = (D) interfaceC35911k.mo468b();
        }
        return null;
    }

    @Nullable
    /* renamed from: s */
    public static InterfaceC35854d m148100s(@NotNull InterfaceC35854d interfaceC35854d) {
        if (interfaceC35854d == null) {
            m148082a(44);
        }
        Iterator<AbstractC36466d0> it = interfaceC35854d.mo477q().mo145452i().iterator();
        while (it.hasNext()) {
            InterfaceC35854d interfaceC35854dM148086e = m148086e(it.next());
            if (interfaceC35854dM148086e.mo470h() != ClassKind.INTERFACE) {
                return interfaceC35854dM148086e;
            }
        }
        return null;
    }

    /* renamed from: t */
    public static boolean m148101t(@Nullable InterfaceC35911k interfaceC35911k) {
        return m148072D(interfaceC35911k, ClassKind.ANNOTATION_CLASS);
    }

    /* renamed from: u */
    public static boolean m148102u(@NotNull InterfaceC35911k interfaceC35911k) {
        if (interfaceC35911k == null) {
            m148082a(34);
        }
        return m148103v(interfaceC35911k) && interfaceC35911k.getName().equals(C36208h.f135307b);
    }

    /* renamed from: v */
    public static boolean m148103v(@Nullable InterfaceC35911k interfaceC35911k) {
        return m148072D(interfaceC35911k, ClassKind.CLASS);
    }

    /* renamed from: x */
    public static boolean m148105x(@Nullable InterfaceC35911k interfaceC35911k) {
        return m148072D(interfaceC35911k, ClassKind.OBJECT) && ((InterfaceC35854d) interfaceC35911k).mo475m0();
    }

    /* renamed from: y */
    public static boolean m148106y(InterfaceC35911k interfaceC35911k) {
        return (interfaceC35911k instanceof InterfaceC35919o) && ((InterfaceC35919o) interfaceC35911k).getVisibility() == C35925r.f134480f;
    }

    /* renamed from: z */
    public static boolean m148107z(@NotNull InterfaceC35854d interfaceC35854d, @NotNull InterfaceC35854d interfaceC35854d2) {
        if (interfaceC35854d == null) {
            m148082a(26);
        }
        if (interfaceC35854d2 == null) {
            m148082a(27);
        }
        Iterator<AbstractC36466d0> it = interfaceC35854d.mo477q().mo145452i().iterator();
        while (it.hasNext()) {
            if (m148074F(it.next(), interfaceC35854d2.mo145348a())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static /* synthetic */ void m148082a(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 59:
            case 61:
            case 64:
            case 82:
            case 95:
            case 97:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = TypeAdapters.C2690526.f101425f;
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 67:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 68:
            case 69:
            case 70:
            case 77:
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 66:
                objArr[0] = "variable";
                break;
            case 71:
                objArr[0] = C39598f.f143720f;
                break;
            case 73:
                objArr[0] = InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT;
                break;
            case 74:
                objArr[0] = "result";
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case 79:
            case 80:
            case 81:
                objArr[0] = "annotated";
                break;
            case 85:
            case 87:
            case 90:
            case 92:
                objArr[0] = Constants.PARAM_SCOPE;
                break;
            case 88:
            case 91:
            case 93:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i11) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 60:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 62:
            case 63:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 65:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 72:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 76:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 83:
            case 84:
                objArr[1] = "getContainingSourceFile";
                break;
            case 86:
                objArr[1] = "getAllDescriptors";
                break;
            case 89:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case 96:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i11) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case 59:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 61:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 66:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 70:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 71:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 73:
            case 74:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 77:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 79:
                objArr[2] = "getJvmName";
                break;
            case 80:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 82:
                objArr[2] = "getContainingSourceFile";
                break;
            case 85:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case 88:
                objArr[2] = "getFunctionByName";
                break;
            case 90:
            case 91:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case 93:
                objArr[2] = "getPropertyByName";
                break;
            case 95:
                objArr[2] = "getDirectMember";
                break;
            case 97:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* renamed from: w */
    public static boolean m148104w(@Nullable InterfaceC35911k interfaceC35911k) {
        if (!m148103v(interfaceC35911k) && !m148069A(interfaceC35911k)) {
            return false;
        }
        return true;
    }
}
