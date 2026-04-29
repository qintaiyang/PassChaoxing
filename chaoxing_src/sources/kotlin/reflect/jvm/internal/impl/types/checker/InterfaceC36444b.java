package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.C35849b0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35964x;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.resolve.C36306e;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.C36272a;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36431a1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36523y;
import kotlin.reflect.jvm.internal.impl.types.C36469e0;
import kotlin.reflect.jvm.internal.impl.types.C36482i1;
import kotlin.reflect.jvm.internal.impl.types.C36493m0;
import kotlin.reflect.jvm.internal.impl.types.C36495n;
import kotlin.reflect.jvm.internal.impl.types.C36507t;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36475g0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36479h1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36481i0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v60.C40679q;
import v60.InterfaceC40663a;
import v60.InterfaceC40664b;
import v60.InterfaceC40665c;
import v60.InterfaceC40666d;
import v60.InterfaceC40667e;
import v60.InterfaceC40669g;
import v60.InterfaceC40670h;
import v60.InterfaceC40671i;
import v60.InterfaceC40673k;
import v60.InterfaceC40674l;
import v60.InterfaceC40675m;
import v60.InterfaceC40676n;
import v60.InterfaceC40680r;
import v60.InterfaceC40682t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36444b extends InterfaceC36479h1, InterfaceC40680r {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nClassicTypeSystemContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassicTypeSystemContext.kt\norg/jetbrains/kotlin/types/checker/ClassicTypeSystemContext$DefaultImpls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ClassicTypeSystemContext.kt\norg/jetbrains/kotlin/types/checker/ClassicTypeSystemContextKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n+ 6 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n*L\n1#1,951:1\n1#2:952\n945#3:953\n945#3:954\n945#3:955\n945#3:956\n945#3:957\n945#3:958\n945#3:959\n945#3:960\n945#3:961\n945#3:962\n945#3:963\n945#3:964\n945#3:965\n945#3:966\n945#3:967\n945#3:968\n945#3:969\n945#3:970\n945#3:971\n945#3:972\n945#3:973\n945#3:974\n945#3:975\n945#3:976\n945#3:977\n945#3:978\n945#3:979\n945#3:980\n945#3:981\n945#3:982\n945#3:983\n945#3:984\n945#3:985\n945#3:986\n945#3:987\n945#3:988\n945#3:989\n945#3:990\n945#3:991\n945#3:992\n945#3:993\n945#3:994\n945#3:995\n945#3:996\n945#3:997\n945#3:998\n945#3:999\n945#3:1000\n945#3:1001\n945#3:1002\n945#3:1003\n945#3:1004\n945#3:1005\n945#3:1006\n945#3:1007\n945#3:1008\n945#3:1009\n945#3:1010\n945#3:1011\n945#3:1012\n945#3:1013\n945#3:1014\n945#3:1015\n945#3:1016\n945#3:1017\n945#3:1018\n945#3:1019\n945#3:1020\n945#3:1021\n945#3:1022\n945#3:1023\n945#3:1024\n945#3:1025\n945#3:1029\n945#3:1030\n945#3:1031\n945#3:1032\n945#3:1033\n945#3:1034\n945#3:1035\n945#3:1036\n945#3:1042\n945#3:1043\n945#3:1044\n945#3:1045\n945#3:1046\n945#3:1047\n945#3:1054\n945#3:1055\n945#3:1056\n945#3:1071\n945#3:1072\n945#3:1073\n945#3:1074\n945#3:1075\n945#3:1076\n945#3:1090\n945#3:1091\n945#3:1092\n945#3:1093\n945#3:1094\n945#3:1095\n945#3:1096\n945#3:1097\n945#3:1098\n945#3:1099\n945#3:1100\n945#3:1101\n945#3:1102\n945#3:1103\n945#3:1104\n945#3:1105\n945#3:1106\n945#3:1107\n945#3:1108\n945#3:1109\n945#3:1110\n945#3:1111\n945#3:1112\n945#3:1113\n945#3:1114\n945#3:1115\n945#3:1116\n819#4:1026\n847#4,2:1027\n766#4:1039\n857#4,2:1040\n1549#4:1050\n1620#4,3:1051\n1549#4:1057\n1620#4,3:1058\n2661#4,7:1061\n819#4:1068\n847#4,2:1069\n819#4:1077\n847#4,2:1078\n1549#4:1080\n1620#4,3:1081\n1271#4,2:1084\n1285#4,4:1086\n20#5,2:1037\n280#6,2:1048\n*S KotlinDebug\n*F\n+ 1 ClassicTypeSystemContext.kt\norg/jetbrains/kotlin/types/checker/ClassicTypeSystemContext$DefaultImpls\n*L\n40#1:953\n45#1:954\n58#1:955\n63#1:956\n69#1:957\n75#1:958\n80#1:959\n85#1:960\n90#1:961\n95#1:962\n100#1:963\n105#1:964\n110#1:965\n119#1:966\n125#1:967\n130#1:968\n135#1:969\n136#1:970\n141#1:971\n146#1:972\n151#1:973\n156#1:974\n161#1:975\n166#1:976\n171#1:977\n176#1:978\n184#1:979\n189#1:980\n194#1:981\n199#1:982\n204#1:983\n209#1:984\n214#1:985\n219#1:986\n224#1:987\n229#1:988\n230#1:989\n235#1:990\n241#1:991\n246#1:992\n251#1:993\n256#1:994\n261#1:995\n266#1:996\n271#1:997\n276#1:998\n281#1:999\n286#1:1000\n287#1:1001\n293#1:1002\n294#1:1003\n299#1:1004\n304#1:1005\n309#1:1006\n315#1:1007\n323#1:1008\n329#1:1009\n334#1:1010\n339#1:1011\n344#1:1012\n349#1:1013\n354#1:1014\n368#1:1015\n378#1:1016\n383#1:1017\n409#1:1018\n414#1:1019\n419#1:1020\n420#1:1021\n460#1:1022\n466#1:1023\n471#1:1024\n476#1:1025\n482#1:1029\n487#1:1030\n504#1:1031\n510#1:1032\n515#1:1033\n520#1:1034\n527#1:1035\n538#1:1036\n561#1:1042\n566#1:1043\n571#1:1044\n578#1:1045\n583#1:1046\n589#1:1047\n595#1:1054\n617#1:1055\n618#1:1056\n674#1:1071\n679#1:1072\n684#1:1073\n689#1:1074\n694#1:1075\n699#1:1076\n737#1:1090\n742#1:1091\n747#1:1092\n752#1:1093\n757#1:1094\n762#1:1095\n767#1:1096\n772#1:1097\n777#1:1098\n782#1:1099\n787#1:1100\n792#1:1101\n797#1:1102\n802#1:1103\n807#1:1104\n812#1:1105\n817#1:1106\n822#1:1107\n827#1:1108\n836#1:1109\n837#1:1110\n848#1:1111\n853#1:1112\n858#1:1113\n863#1:1114\n881#1:1115\n888#1:1116\n477#1:1026\n477#1:1027,2\n546#1:1039\n546#1:1040,2\n591#1:1050\n591#1:1051,3\n660#1:1057\n660#1:1058,3\n660#1:1061,7\n666#1:1068\n666#1:1069,2\n700#1:1077\n700#1:1078,2\n725#1:1080\n725#1:1081,3\n726#1:1084,2\n726#1:1086,4\n540#1:1037,2\n591#1:1048,2\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.b$a */
    public static final class a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.b$a$a, reason: collision with other inner class name */
        public static final class C42268a extends TypeCheckerState.AbstractC36424b.a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC36444b f136056a;

            /* renamed from: b */
            public final /* synthetic */ TypeSubstitutor f136057b;

            public C42268a(InterfaceC36444b interfaceC36444b, TypeSubstitutor typeSubstitutor) {
                this.f136056a = interfaceC36444b;
                this.f136057b = typeSubstitutor;
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.AbstractC36424b
            @NotNull
            /* renamed from: a */
            public InterfaceC40671i mo148684a(@NotNull TypeCheckerState state, @NotNull InterfaceC40669g type) {
                C35645f0.m144276p(state, "state");
                C35645f0.m144276p(type, "type");
                InterfaceC36444b interfaceC36444b = this.f136056a;
                TypeSubstitutor typeSubstitutor = this.f136057b;
                InterfaceC40669g interfaceC40669gMo148230x = interfaceC36444b.mo148230x(type);
                C35645f0.m144274n(interfaceC40669gMo148230x, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                AbstractC36466d0 abstractC36466d0M148709n = typeSubstitutor.m148709n((AbstractC36466d0) interfaceC40669gMo148230x, Variance.INVARIANT);
                C35645f0.m144275o(abstractC36466d0M148709n, "substitutor.safeSubstitu…VARIANT\n                )");
                InterfaceC40671i interfaceC40671iMo148192e = interfaceC36444b.mo148192e(abstractC36466d0M148709n);
                C35645f0.m144273m(interfaceC40671iMo148192e);
                return interfaceC40671iMo148192e;
            }
        }

        @NotNull
        /* renamed from: A */
        public static TypeVariance m148766A(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40674l receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36437c1) {
                Variance varianceMo148664c = ((InterfaceC36437c1) receiver).mo148664c();
                C35645f0.m144275o(varianceMo148664c, "this.projectionKind");
                return C40679q.m165532a(varianceMo148664c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: B */
        public static TypeVariance m148767B(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40676n receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC35967y0) {
                Variance varianceMo145406l = ((InterfaceC35967y0) receiver).mo145406l();
                C35645f0.m144275o(varianceMo145406l, "this.variance");
                return C40679q.m165532a(varianceMo145406l);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: C */
        public static boolean m148768C(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver, @NotNull C36203c fqName) {
            C35645f0.m144276p(receiver, "$receiver");
            C35645f0.m144276p(fqName, "fqName");
            if (receiver instanceof AbstractC36466d0) {
                return ((AbstractC36466d0) receiver).getAnnotations().mo145391f0(fqName);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: D */
        public static boolean m148769D(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40676n receiver, @Nullable InterfaceC40675m interfaceC40675m) {
            C35645f0.m144276p(receiver, "$receiver");
            if (!(receiver instanceof InterfaceC35967y0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
            }
            if (interfaceC40675m == null ? true : interfaceC40675m instanceof InterfaceC36526z0) {
                return TypeUtilsKt.m149018m((InterfaceC35967y0) receiver, (InterfaceC36526z0) interfaceC40675m, null, 4, null);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: E */
        public static boolean m148770E(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i a11, @NotNull InterfaceC40671i b11) {
            C35645f0.m144276p(a11, "a");
            C35645f0.m144276p(b11, "b");
            if (!(a11 instanceof AbstractC36484j0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + a11 + ", " + C35661n0.m144339d(a11.getClass())).toString());
            }
            if (b11 instanceof AbstractC36484j0) {
                return ((AbstractC36484j0) a11).mo148011H0() == ((AbstractC36484j0) b11).mo148011H0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + b11 + ", " + C35661n0.m144339d(b11.getClass())).toString());
        }

        @NotNull
        /* renamed from: F */
        public static InterfaceC40669g m148771F(@NotNull InterfaceC36444b interfaceC36444b, @NotNull List<? extends InterfaceC40669g> types) {
            C35645f0.m144276p(types, "types");
            return C36446d.m148837a(types);
        }

        /* renamed from: G */
        public static boolean m148772G(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                return AbstractC35802g.m145194w0((InterfaceC36526z0) receiver, C35803h.a.f134055b);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: H */
        public static boolean m148773H(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                return ((InterfaceC36526z0) receiver).mo486c() instanceof InterfaceC35854d;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: I */
        public static boolean m148774I(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                InterfaceC35860f interfaceC35860fMo486c = ((InterfaceC36526z0) receiver).mo486c();
                InterfaceC35854d interfaceC35854d = interfaceC35860fMo486c instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo486c : null;
                return (interfaceC35854d == null || !C35849b0.m145408a(interfaceC35854d) || interfaceC35854d.mo470h() == ClassKind.ENUM_ENTRY || interfaceC35854d.mo470h() == ClassKind.ANNOTATION_CLASS) ? false : true;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: J */
        public static boolean m148775J(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                return ((InterfaceC36526z0) receiver).mo487d();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: K */
        public static boolean m148776K(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36466d0) {
                return C36469e0.m148892a((AbstractC36466d0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: L */
        public static boolean m148777L(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                InterfaceC35860f interfaceC35860fMo486c = ((InterfaceC36526z0) receiver).mo486c();
                InterfaceC35854d interfaceC35854d = interfaceC35860fMo486c instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo486c : null;
                return (interfaceC35854d != null ? interfaceC35854d.mo471h0() : null) instanceof C35964x;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: M */
        public static boolean m148778M(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                return receiver instanceof IntegerLiteralTypeConstructor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: N */
        public static boolean m148779N(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                return receiver instanceof IntersectionTypeConstructor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: O */
        public static boolean m148780O(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36484j0) {
                return ((AbstractC36484j0) receiver).mo146399K0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: P */
        public static boolean m148781P(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            return receiver instanceof InterfaceC36475g0;
        }

        /* renamed from: Q */
        public static boolean m148782Q(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                return AbstractC35802g.m145194w0((InterfaceC36526z0) receiver, C35803h.a.f134057c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: R */
        public static boolean m148783R(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36466d0) {
                return C36482i1.m148927l((AbstractC36466d0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: S */
        public static boolean m148784S(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40664b receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            return receiver instanceof C36272a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: T */
        public static boolean m148785T(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36466d0) {
                return AbstractC35802g.m145190s0((AbstractC36466d0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: U */
        public static boolean m148786U(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40664b receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof C36450h) {
                return ((C36450h) receiver).m148854V0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: V */
        public static boolean m148787V(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36484j0) {
                if (C36469e0.m148892a((AbstractC36466d0) receiver)) {
                    return false;
                }
                AbstractC36484j0 abstractC36484j0 = (AbstractC36484j0) receiver;
                if (abstractC36484j0.mo148013J0().mo486c() instanceof InterfaceC35965x0) {
                    return false;
                }
                return abstractC36484j0.mo148013J0().mo486c() != null || (receiver instanceof C36272a) || (receiver instanceof C36450h) || (receiver instanceof C36495n) || (abstractC36484j0.mo148013J0() instanceof IntegerLiteralTypeConstructor) || m148788W(interfaceC36444b, receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: W */
        public static boolean m148788W(InterfaceC36444b interfaceC36444b, InterfaceC40671i interfaceC40671i) {
            return (interfaceC40671i instanceof C36493m0) && interfaceC36444b.mo148190d(((C36493m0) interfaceC40671i).mo148726p());
        }

        /* renamed from: X */
        public static boolean m148789X(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40674l receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36437c1) {
                return ((InterfaceC36437c1) receiver).mo148663b();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: Y */
        public static boolean m148790Y(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36484j0) {
                return TypeUtilsKt.m149021p((AbstractC36466d0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: Z */
        public static boolean m148791Z(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36484j0) {
                return TypeUtilsKt.m149022q((AbstractC36466d0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: a */
        public static boolean m148792a(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m c12, @NotNull InterfaceC40675m c22) {
            C35645f0.m144276p(c12, "c1");
            C35645f0.m144276p(c22, "c2");
            if (!(c12 instanceof InterfaceC36526z0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c12 + ", " + C35661n0.m144339d(c12.getClass())).toString());
            }
            if (c22 instanceof InterfaceC36526z0) {
                return C35645f0.m144267g(c12, c22);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c22 + ", " + C35661n0.m144339d(c22.getClass())).toString());
        }

        /* renamed from: a0 */
        public static boolean m148793a0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            return (receiver instanceof AbstractC36491l1) && (((AbstractC36491l1) receiver).mo148013J0() instanceof InterfaceC36454l);
        }

        /* renamed from: b */
        public static int m148794b(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36466d0) {
                return ((AbstractC36466d0) receiver).mo148011H0().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: b0 */
        public static boolean m148795b0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                InterfaceC35860f interfaceC35860fMo486c = ((InterfaceC36526z0) receiver).mo486c();
                return interfaceC35860fMo486c != null && AbstractC35802g.m145161B0(interfaceC35860fMo486c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: c */
        public static InterfaceC40673k m148796c(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36484j0) {
                return (InterfaceC40673k) receiver;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: c0 */
        public static InterfaceC40671i m148797c0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40667e receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36523y) {
                return ((AbstractC36523y) receiver).m149067R0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @Nullable
        /* renamed from: d */
        public static InterfaceC40664b m148798d(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36484j0) {
                if (receiver instanceof C36493m0) {
                    return interfaceC36444b.mo148188c(((C36493m0) receiver).mo148726p());
                }
                if (receiver instanceof C36450h) {
                    return (C36450h) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @Nullable
        /* renamed from: d0 */
        public static InterfaceC40669g m148799d0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40664b receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof C36450h) {
                return ((C36450h) receiver).m148853U0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @Nullable
        /* renamed from: e */
        public static InterfaceC40665c m148800e(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36484j0) {
                if (receiver instanceof C36495n) {
                    return (C36495n) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: e0 */
        public static InterfaceC40669g m148801e0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36491l1) {
                return C36445c.m148836b((AbstractC36491l1) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @Nullable
        /* renamed from: f */
        public static InterfaceC40666d m148802f(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40667e receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36523y) {
                if (receiver instanceof C36507t) {
                    return (C36507t) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: f0 */
        public static TypeCheckerState m148803f0(@NotNull InterfaceC36444b interfaceC36444b, boolean z11, boolean z12) {
            return C36443a.m148765b(z11, z12, interfaceC36444b, null, null, 24, null);
        }

        @Nullable
        /* renamed from: g */
        public static InterfaceC40667e m148804g(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36466d0) {
                AbstractC36491l1 abstractC36491l1Mo148888M0 = ((AbstractC36466d0) receiver).mo148888M0();
                if (abstractC36491l1Mo148888M0 instanceof AbstractC36523y) {
                    return (AbstractC36523y) abstractC36491l1Mo148888M0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: g0 */
        public static InterfaceC40671i m148805g0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40665c receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof C36495n) {
                return ((C36495n) receiver).m148954V0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @Nullable
        /* renamed from: h */
        public static InterfaceC40670h m148806h(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40667e receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36523y) {
                if (receiver instanceof InterfaceC36481i0) {
                    return (InterfaceC36481i0) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        /* renamed from: h0 */
        public static int m148807h0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                return ((InterfaceC36526z0) receiver).getParameters().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @Nullable
        /* renamed from: i */
        public static InterfaceC40671i m148808i(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36466d0) {
                AbstractC36491l1 abstractC36491l1Mo148888M0 = ((AbstractC36466d0) receiver).mo148888M0();
                if (abstractC36491l1Mo148888M0 instanceof AbstractC36484j0) {
                    return (AbstractC36484j0) abstractC36491l1Mo148888M0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: i0 */
        public static Collection<InterfaceC40669g> m148809i0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            InterfaceC40675m interfaceC40675mMo148194f = interfaceC36444b.mo148194f(receiver);
            if (interfaceC40675mMo148194f instanceof IntegerLiteralTypeConstructor) {
                return ((IntegerLiteralTypeConstructor) interfaceC40675mMo148194f).m148030j();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: j */
        public static InterfaceC40674l m148810j(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36466d0) {
                return TypeUtilsKt.m149006a((AbstractC36466d0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: j0 */
        public static InterfaceC40674l m148811j0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40663a receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof NewCapturedTypeConstructor) {
                return ((NewCapturedTypeConstructor) receiver).getProjection();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @Nullable
        /* renamed from: k */
        public static InterfaceC40671i m148812k(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i type, @NotNull CaptureStatus status) {
            C35645f0.m144276p(type, "type");
            C35645f0.m144276p(status, "status");
            if (type instanceof AbstractC36484j0) {
                return C36451i.m148858b((AbstractC36484j0) type, status);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + C35661n0.m144339d(type.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: k0 */
        public static TypeCheckerState.AbstractC36424b m148813k0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i type) {
            C35645f0.m144276p(type, "type");
            if (type instanceof AbstractC36484j0) {
                return new C42268a(interfaceC36444b, AbstractC36431a1.f136040c.m148732a((AbstractC36466d0) type).m148896c());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + C35661n0.m144339d(type.getClass())).toString());
        }

        @NotNull
        /* renamed from: l */
        public static CaptureStatus m148814l(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40664b receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof C36450h) {
                return ((C36450h) receiver).m148851S0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: l0 */
        public static Collection<InterfaceC40669g> m148815l0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                Collection<AbstractC36466d0> collectionMo145452i = ((InterfaceC36526z0) receiver).mo145452i();
                C35645f0.m144275o(collectionMo145452i, "this.supertypes");
                return collectionMo145452i;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: m */
        public static InterfaceC40669g m148816m(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i lowerBound, @NotNull InterfaceC40671i upperBound) {
            C35645f0.m144276p(lowerBound, "lowerBound");
            C35645f0.m144276p(upperBound, "upperBound");
            if (!(lowerBound instanceof AbstractC36484j0)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + interfaceC36444b + ", " + C35661n0.m144339d(interfaceC36444b.getClass())).toString());
            }
            if (upperBound instanceof AbstractC36484j0) {
                return KotlinTypeFactory.m148643d((AbstractC36484j0) lowerBound, (AbstractC36484j0) upperBound);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + interfaceC36444b + ", " + C35661n0.m144339d(interfaceC36444b.getClass())).toString());
        }

        @NotNull
        /* renamed from: m0 */
        public static InterfaceC40663a m148817m0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40664b receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof C36450h) {
                return ((C36450h) receiver).mo148013J0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: n */
        public static InterfaceC40674l m148818n(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver, int i11) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36466d0) {
                return ((AbstractC36466d0) receiver).mo148011H0().get(i11);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: n0 */
        public static InterfaceC40675m m148819n0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36484j0) {
                return ((AbstractC36484j0) receiver).mo148013J0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: o */
        public static List<InterfaceC40674l> m148820o(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36466d0) {
                return ((AbstractC36466d0) receiver).mo148011H0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: o0 */
        public static InterfaceC40671i m148821o0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40667e receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36523y) {
                return ((AbstractC36523y) receiver).m149068S0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: p */
        public static C36204d m148822p(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                InterfaceC35860f interfaceC35860fMo486c = ((InterfaceC36526z0) receiver).mo486c();
                C35645f0.m144274n(interfaceC35860fMo486c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return DescriptorUtilsKt.m148120m((InterfaceC35854d) interfaceC35860fMo486c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: p0 */
        public static InterfaceC40669g m148823p0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver, boolean z11) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC40671i) {
                return interfaceC36444b.mo148184a((InterfaceC40671i) receiver, z11);
            }
            if (!(receiver instanceof InterfaceC40667e)) {
                throw new IllegalStateException("sealed");
            }
            InterfaceC40667e interfaceC40667e = (InterfaceC40667e) receiver;
            return interfaceC36444b.mo148178U(interfaceC36444b.mo148184a(interfaceC36444b.mo148196g(interfaceC40667e), z11), interfaceC36444b.mo148184a(interfaceC36444b.mo148186b(interfaceC40667e), z11));
        }

        @NotNull
        /* renamed from: q */
        public static InterfaceC40676n m148824q(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver, int i11) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                InterfaceC35967y0 interfaceC35967y0 = ((InterfaceC36526z0) receiver).getParameters().get(i11);
                C35645f0.m144275o(interfaceC35967y0, "this.parameters[index]");
                return interfaceC35967y0;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: q0 */
        public static InterfaceC40671i m148825q0(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40671i receiver, boolean z11) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36484j0) {
                return ((AbstractC36484j0) receiver).mo146400Q0(z11);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: r */
        public static List<InterfaceC40676n> m148826r(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                List<InterfaceC35967y0> parameters = ((InterfaceC36526z0) receiver).getParameters();
                C35645f0.m144275o(parameters, "this.parameters");
                return parameters;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @Nullable
        /* renamed from: s */
        public static PrimitiveType m148827s(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                InterfaceC35860f interfaceC35860fMo486c = ((InterfaceC36526z0) receiver).mo486c();
                C35645f0.m144274n(interfaceC35860fMo486c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return AbstractC35802g.m145165P((InterfaceC35854d) interfaceC35860fMo486c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @Nullable
        /* renamed from: t */
        public static PrimitiveType m148828t(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                InterfaceC35860f interfaceC35860fMo486c = ((InterfaceC36526z0) receiver).mo486c();
                C35645f0.m144274n(interfaceC35860fMo486c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return AbstractC35802g.m145166S((InterfaceC35854d) interfaceC35860fMo486c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: u */
        public static InterfaceC40669g m148829u(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40676n receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC35967y0) {
                return TypeUtilsKt.m149015j((InterfaceC35967y0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: v */
        public static InterfaceC40669g m148830v(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40674l receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36437c1) {
                return ((InterfaceC36437c1) receiver).getType().mo148888M0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @Nullable
        /* renamed from: w */
        public static InterfaceC40676n m148831w(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40682t receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36454l) {
                return ((InterfaceC36454l) receiver).m148866b();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @Nullable
        /* renamed from: x */
        public static InterfaceC40676n m148832x(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40675m receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC36526z0) {
                InterfaceC35860f interfaceC35860fMo486c = ((InterfaceC36526z0) receiver).mo486c();
                if (interfaceC35860fMo486c instanceof InterfaceC35967y0) {
                    return (InterfaceC35967y0) interfaceC35860fMo486c;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @Nullable
        /* renamed from: y */
        public static InterfaceC40669g m148833y(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40669g receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof AbstractC36466d0) {
                return C36306e.m148140g((AbstractC36466d0) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }

        @NotNull
        /* renamed from: z */
        public static List<InterfaceC40669g> m148834z(@NotNull InterfaceC36444b interfaceC36444b, @NotNull InterfaceC40676n receiver) {
            C35645f0.m144276p(receiver, "$receiver");
            if (receiver instanceof InterfaceC35967y0) {
                List<AbstractC36466d0> upperBounds = ((InterfaceC35967y0) receiver).getUpperBounds();
                C35645f0.m144275o(upperBounds, "this.upperBounds");
                return upperBounds;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + C35661n0.m144339d(receiver.getClass())).toString());
        }
    }

    @NotNull
    /* renamed from: U */
    InterfaceC40669g mo148178U(@NotNull InterfaceC40671i interfaceC40671i, @NotNull InterfaceC40671i interfaceC40671i2);

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: a */
    InterfaceC40671i mo148184a(@NotNull InterfaceC40671i interfaceC40671i, boolean z11);

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: b */
    InterfaceC40671i mo148186b(@NotNull InterfaceC40667e interfaceC40667e);

    @Override // v60.InterfaceC40678p
    @Nullable
    /* renamed from: c */
    InterfaceC40664b mo148188c(@NotNull InterfaceC40671i interfaceC40671i);

    @Override // v60.InterfaceC40678p
    /* renamed from: d */
    boolean mo148190d(@NotNull InterfaceC40671i interfaceC40671i);

    @Override // v60.InterfaceC40678p
    @Nullable
    /* renamed from: e */
    InterfaceC40671i mo148192e(@NotNull InterfaceC40669g interfaceC40669g);

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: f */
    InterfaceC40675m mo148194f(@NotNull InterfaceC40671i interfaceC40671i);

    @Override // v60.InterfaceC40678p
    @NotNull
    /* renamed from: g */
    InterfaceC40671i mo148196g(@NotNull InterfaceC40667e interfaceC40667e);
}
