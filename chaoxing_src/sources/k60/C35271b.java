package k60;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.C36230h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k60.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35271b {

    /* renamed from: A */
    public static final b f133204A;

    /* renamed from: B */
    public static final b f133205B;

    /* renamed from: C */
    public static final b f133206C;

    /* renamed from: D */
    public static final b f133207D;

    /* renamed from: E */
    public static final b f133208E;

    /* renamed from: F */
    public static final b f133209F;

    /* renamed from: G */
    public static final b f133210G;

    /* renamed from: H */
    public static final b f133211H;

    /* renamed from: I */
    public static final b f133212I;

    /* renamed from: J */
    public static final b f133213J;

    /* renamed from: K */
    public static final b f133214K;

    /* renamed from: L */
    public static final b f133215L;

    /* renamed from: M */
    public static final b f133216M;

    /* renamed from: N */
    public static final b f133217N;

    /* renamed from: O */
    public static final b f133218O;

    /* renamed from: a */
    public static final b f133219a;

    /* renamed from: b */
    public static final b f133220b;

    /* renamed from: c */
    public static final b f133221c;

    /* renamed from: d */
    public static final d<ProtoBuf.Visibility> f133222d;

    /* renamed from: e */
    public static final d<ProtoBuf.Modality> f133223e;

    /* renamed from: f */
    public static final d<ProtoBuf.Class.Kind> f133224f;

    /* renamed from: g */
    public static final b f133225g;

    /* renamed from: h */
    public static final b f133226h;

    /* renamed from: i */
    public static final b f133227i;

    /* renamed from: j */
    public static final b f133228j;

    /* renamed from: k */
    public static final b f133229k;

    /* renamed from: l */
    public static final b f133230l;

    /* renamed from: m */
    public static final b f133231m;

    /* renamed from: n */
    public static final b f133232n;

    /* renamed from: o */
    public static final d<ProtoBuf.MemberKind> f133233o;

    /* renamed from: p */
    public static final b f133234p;

    /* renamed from: q */
    public static final b f133235q;

    /* renamed from: r */
    public static final b f133236r;

    /* renamed from: s */
    public static final b f133237s;

    /* renamed from: t */
    public static final b f133238t;

    /* renamed from: u */
    public static final b f133239u;

    /* renamed from: v */
    public static final b f133240v;

    /* renamed from: w */
    public static final b f133241w;

    /* renamed from: x */
    public static final b f133242x;

    /* renamed from: y */
    public static final b f133243y;

    /* renamed from: z */
    public static final b f133244z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k60.b$b */
    public static class b extends d<Boolean> {
        public b(int i11) {
            super(i11, 1);
        }

        /* renamed from: f */
        public static /* synthetic */ void m140382f(int i11) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField", C40592d.f148095f));
        }

        @Override // k60.C35271b.d
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Boolean mo140383d(int i11) {
            return Boolean.valueOf((i11 & (1 << this.f133246a)) != 0);
        }

        @Override // k60.C35271b.d
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public int mo140384e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f133246a;
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k60.b$c */
    public static class c<E extends C36230h.a> extends d<E> {

        /* renamed from: c */
        public final E[] f133245c;

        /* renamed from: f */
        private static /* synthetic */ void m140387f(int i11) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        /* renamed from: g */
        public static <E> int m140388g(@NotNull E[] eArr) {
            if (eArr == null) {
                m140387f(0);
            }
            int length = eArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i11 = 31; i11 >= 0; i11--) {
                if (((1 << i11) & length) != 0) {
                    return i11 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + eArr.getClass());
        }

        @Override // k60.C35271b.d
        @Nullable
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public E mo140383d(int i11) {
            int i12 = (1 << this.f133247b) - 1;
            int i13 = this.f133246a;
            int i14 = (i11 & (i12 << i13)) >> i13;
            for (E e11 : this.f133245c) {
                if (e11.getNumber() == i14) {
                    return e11;
                }
            }
            return null;
        }

        public c(int i11, E[] eArr) {
            super(i11, m140388g(eArr));
            this.f133245c = eArr;
        }

        @Override // k60.C35271b.d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public int mo140384e(E e11) {
            return e11.getNumber() << this.f133246a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k60.b$d */
    public static abstract class d<E> {

        /* renamed from: a */
        public final int f133246a;

        /* renamed from: b */
        public final int f133247b;

        /* renamed from: d */
        public abstract E mo140383d(int i11);

        /* renamed from: e */
        public abstract int mo140384e(E e11);

        public d(int i11, int i12) {
            this.f133246a = i11;
            this.f133247b = i12;
        }

        /* JADX WARN: Incorrect types in method signature: <E::Lkotlin/reflect/jvm/internal/impl/protobuf/h$a;>(Lk60/b$d<*>;[TE;)Lk60/b$d<TE;>; */
        /* renamed from: a */
        public static d m140391a(d dVar, C36230h.a[] aVarArr) {
            return new c(dVar.f133246a + dVar.f133247b, aVarArr);
        }

        /* renamed from: b */
        public static b m140392b(d<?> dVar) {
            return new b(dVar.f133246a + dVar.f133247b);
        }

        /* renamed from: c */
        public static b m140393c() {
            return new b(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m140380a(int i11) {
        Object[] objArr = new Object[3];
        if (i11 == 1) {
            objArr[0] = "modality";
        } else if (i11 == 2) {
            objArr[0] = "kind";
        } else if (i11 != 5) {
            if (i11 == 6) {
                objArr[0] = "memberKind";
            } else if (i11 != 8) {
                if (i11 != 9) {
                    if (i11 != 11) {
                        objArr[0] = "visibility";
                    }
                }
            }
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i11) {
            case 3:
                objArr[2] = "getConstructorFlags";
                break;
            case 4:
            case 5:
            case 6:
                objArr[2] = "getFunctionFlags";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "getPropertyFlags";
                break;
            case 10:
            case 11:
                objArr[2] = "getAccessorFlags";
                break;
            default:
                objArr[2] = "getClassFlags";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* renamed from: b */
    public static int m140381b(boolean z11, @NotNull ProtoBuf.Visibility visibility, @NotNull ProtoBuf.Modality modality, boolean z12, boolean z13, boolean z14) {
        if (visibility == null) {
            m140380a(10);
        }
        if (modality == null) {
            m140380a(11);
        }
        return f133221c.mo140384e(Boolean.valueOf(z11)) | f133223e.mo140384e(modality) | f133222d.mo140384e(visibility) | f133213J.mo140384e(Boolean.valueOf(z12)) | f133214K.mo140384e(Boolean.valueOf(z13)) | f133215L.mo140384e(Boolean.valueOf(z14));
    }

    static {
        b bVarM140393c = d.m140393c();
        f133219a = bVarM140393c;
        f133220b = d.m140392b(bVarM140393c);
        b bVarM140393c2 = d.m140393c();
        f133221c = bVarM140393c2;
        d<ProtoBuf.Visibility> dVarM140391a = d.m140391a(bVarM140393c2, ProtoBuf.Visibility.values());
        f133222d = dVarM140391a;
        d<ProtoBuf.Modality> dVarM140391a2 = d.m140391a(dVarM140391a, ProtoBuf.Modality.values());
        f133223e = dVarM140391a2;
        d<ProtoBuf.Class.Kind> dVarM140391a3 = d.m140391a(dVarM140391a2, ProtoBuf.Class.Kind.values());
        f133224f = dVarM140391a3;
        b bVarM140392b = d.m140392b(dVarM140391a3);
        f133225g = bVarM140392b;
        b bVarM140392b2 = d.m140392b(bVarM140392b);
        f133226h = bVarM140392b2;
        b bVarM140392b3 = d.m140392b(bVarM140392b2);
        f133227i = bVarM140392b3;
        b bVarM140392b4 = d.m140392b(bVarM140392b3);
        f133228j = bVarM140392b4;
        b bVarM140392b5 = d.m140392b(bVarM140392b4);
        f133229k = bVarM140392b5;
        f133230l = d.m140392b(bVarM140392b5);
        b bVarM140392b6 = d.m140392b(dVarM140391a);
        f133231m = bVarM140392b6;
        f133232n = d.m140392b(bVarM140392b6);
        d<ProtoBuf.MemberKind> dVarM140391a4 = d.m140391a(dVarM140391a2, ProtoBuf.MemberKind.values());
        f133233o = dVarM140391a4;
        b bVarM140392b7 = d.m140392b(dVarM140391a4);
        f133234p = bVarM140392b7;
        b bVarM140392b8 = d.m140392b(bVarM140392b7);
        f133235q = bVarM140392b8;
        b bVarM140392b9 = d.m140392b(bVarM140392b8);
        f133236r = bVarM140392b9;
        b bVarM140392b10 = d.m140392b(bVarM140392b9);
        f133237s = bVarM140392b10;
        b bVarM140392b11 = d.m140392b(bVarM140392b10);
        f133238t = bVarM140392b11;
        b bVarM140392b12 = d.m140392b(bVarM140392b11);
        f133239u = bVarM140392b12;
        b bVarM140392b13 = d.m140392b(bVarM140392b12);
        f133240v = bVarM140392b13;
        f133241w = d.m140392b(bVarM140392b13);
        b bVarM140392b14 = d.m140392b(dVarM140391a4);
        f133242x = bVarM140392b14;
        b bVarM140392b15 = d.m140392b(bVarM140392b14);
        f133243y = bVarM140392b15;
        b bVarM140392b16 = d.m140392b(bVarM140392b15);
        f133244z = bVarM140392b16;
        b bVarM140392b17 = d.m140392b(bVarM140392b16);
        f133204A = bVarM140392b17;
        b bVarM140392b18 = d.m140392b(bVarM140392b17);
        f133205B = bVarM140392b18;
        b bVarM140392b19 = d.m140392b(bVarM140392b18);
        f133206C = bVarM140392b19;
        b bVarM140392b20 = d.m140392b(bVarM140392b19);
        f133207D = bVarM140392b20;
        b bVarM140392b21 = d.m140392b(bVarM140392b20);
        f133208E = bVarM140392b21;
        f133209F = d.m140392b(bVarM140392b21);
        b bVarM140392b22 = d.m140392b(bVarM140393c2);
        f133210G = bVarM140392b22;
        b bVarM140392b23 = d.m140392b(bVarM140392b22);
        f133211H = bVarM140392b23;
        f133212I = d.m140392b(bVarM140392b23);
        b bVarM140392b24 = d.m140392b(dVarM140391a2);
        f133213J = bVarM140392b24;
        b bVarM140392b25 = d.m140392b(bVarM140392b24);
        f133214K = bVarM140392b25;
        f133215L = d.m140392b(bVarM140392b25);
        b bVarM140393c3 = d.m140393c();
        f133216M = bVarM140393c3;
        f133217N = d.m140392b(bVarM140393c3);
        f133218O = d.m140393c();
    }
}
