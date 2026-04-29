package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.load.java.C36042t;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36282f;
import m60.C37670a;
import m60.C37674e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36108a implements InterfaceC36116p.c {

    /* renamed from: j */
    public static final boolean f134997j = C40111a.f146200j.equals(System.getProperty("kotlin.ignore.old.metadata"));

    /* renamed from: k */
    public static final Map<C36202b, KotlinClassHeader.Kind> f134998k;

    /* renamed from: a */
    public int[] f134999a = null;

    /* renamed from: b */
    public String f135000b = null;

    /* renamed from: c */
    public int f135001c = 0;

    /* renamed from: d */
    public String f135002d = null;

    /* renamed from: e */
    public String[] f135003e = null;

    /* renamed from: f */
    public String[] f135004f = null;

    /* renamed from: g */
    public String[] f135005g = null;

    /* renamed from: h */
    public KotlinClassHeader.Kind f135006h = null;

    /* renamed from: i */
    public String[] f135007i = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.a$b */
    public static abstract class b implements InterfaceC36116p.b {

        /* renamed from: a */
        public final List<String> f135008a = new ArrayList();

        /* renamed from: f */
        private static /* synthetic */ void m146600f(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "enumEntryName";
            } else if (i11 == 2) {
                objArr[0] = "classLiteralValue";
            } else if (i11 != 3) {
                objArr[0] = "enumClassId";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (i11 == 2) {
                objArr[2] = "visitClassLiteral";
            } else if (i11 != 3) {
                objArr[2] = "visitEnum";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* renamed from: g */
        public abstract void mo146601g(@NotNull String[] strArr);

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.b
        /* renamed from: a */
        public void mo146556a() {
            mo146601g((String[]) this.f135008a.toArray(new String[0]));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.b
        /* renamed from: b */
        public void mo146557b(@Nullable Object obj) {
            if (obj instanceof String) {
                this.f135008a.add((String) obj);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.b
        @Nullable
        /* renamed from: c */
        public InterfaceC36116p.a mo146558c(@NotNull C36202b c36202b) {
            if (c36202b != null) {
                return null;
            }
            m146600f(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.b
        /* renamed from: d */
        public void mo146559d(@NotNull C36202b c36202b, @NotNull C36206f c36206f) {
            if (c36202b == null) {
                m146600f(0);
            }
            if (c36206f == null) {
                m146600f(1);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.b
        /* renamed from: e */
        public void mo146560e(@NotNull C36282f c36282f) {
            if (c36282f == null) {
                m146600f(2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.a$c */
    public class c implements InterfaceC36116p.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.a$c$a */
        public class a extends b {
            /* renamed from: f */
            public static /* synthetic */ void m146605f(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
            }

            public a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.C36108a.b
            /* renamed from: g */
            public void mo146601g(@NotNull String[] strArr) {
                if (strArr == null) {
                    m146605f(0);
                }
                C36108a.this.f135003e = strArr;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.a$c$b */
        public class b extends b {
            /* renamed from: f */
            private static /* synthetic */ void m146606f(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
            }

            public b() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.C36108a.b
            /* renamed from: g */
            public void mo146601g(@NotNull String[] strArr) {
                if (strArr == null) {
                    m146606f(0);
                }
                C36108a.this.f135004f = strArr;
            }
        }

        public c() {
        }

        /* renamed from: g */
        public static /* synthetic */ void m146602g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "enumClassId";
            } else if (i11 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i11 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            if (i11 == 1 || i11 == 2) {
                objArr[2] = "visitEnum";
            } else if (i11 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        @Nullable
        /* renamed from: f */
        public InterfaceC36116p.b mo146551f(@Nullable C36206f c36206f) {
            String strM147338b = c36206f != null ? c36206f.m147338b() : null;
            if ("d1".equals(strM147338b)) {
                return m146603h();
            }
            if ("d2".equals(strM147338b)) {
                return m146604i();
            }
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: b */
        public void mo146547b(@Nullable C36206f c36206f, @NotNull C36202b c36202b, @NotNull C36206f c36206f2) {
            if (c36202b == null) {
                m146602g(1);
            }
            if (c36206f2 == null) {
                m146602g(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        @Nullable
        /* renamed from: c */
        public InterfaceC36116p.a mo146548c(@Nullable C36206f c36206f, @NotNull C36202b c36202b) {
            if (c36202b != null) {
                return null;
            }
            m146602g(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: d */
        public void mo146549d(@Nullable C36206f c36206f, @NotNull C36282f c36282f) {
            if (c36282f == null) {
                m146602g(0);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: e */
        public void mo146550e(@Nullable C36206f c36206f, @Nullable Object obj) {
            if (c36206f == null) {
                return;
            }
            String strM147338b = c36206f.m147338b();
            if ("k".equals(strM147338b)) {
                if (obj instanceof Integer) {
                    C36108a.this.f135006h = KotlinClassHeader.Kind.getById(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strM147338b)) {
                if (obj instanceof int[]) {
                    C36108a.this.f134999a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strM147338b)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    C36108a.this.f135000b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strM147338b)) {
                if (obj instanceof Integer) {
                    C36108a.this.f135001c = ((Integer) obj).intValue();
                    return;
                }
                return;
            }
            if ("pn".equals(strM147338b) && (obj instanceof String)) {
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    return;
                }
                C36108a.this.f135002d = str2;
            }
        }

        @NotNull
        /* renamed from: h */
        public final InterfaceC36116p.b m146603h() {
            return new a();
        }

        @NotNull
        /* renamed from: i */
        public final InterfaceC36116p.b m146604i() {
            return new b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: a */
        public void mo146554a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.a$d */
    public class d implements InterfaceC36116p.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.a$d$a */
        public class a extends b {
            /* renamed from: f */
            private static /* synthetic */ void m146609f(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
            }

            public a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.C36108a.b
            /* renamed from: g */
            public void mo146601g(@NotNull String[] strArr) {
                if (strArr == null) {
                    m146609f(0);
                }
                C36108a.this.f135007i = strArr;
            }
        }

        public d() {
        }

        /* renamed from: g */
        private static /* synthetic */ void m146607g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "enumClassId";
            } else if (i11 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i11 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (i11 == 1 || i11 == 2) {
                objArr[2] = "visitEnum";
            } else if (i11 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        @Nullable
        /* renamed from: f */
        public InterfaceC36116p.b mo146551f(@Nullable C36206f c36206f) {
            if ("b".equals(c36206f != null ? c36206f.m147338b() : null)) {
                return m146608h();
            }
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: b */
        public void mo146547b(@Nullable C36206f c36206f, @NotNull C36202b c36202b, @NotNull C36206f c36206f2) {
            if (c36202b == null) {
                m146607g(1);
            }
            if (c36206f2 == null) {
                m146607g(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        @Nullable
        /* renamed from: c */
        public InterfaceC36116p.a mo146548c(@Nullable C36206f c36206f, @NotNull C36202b c36202b) {
            if (c36202b != null) {
                return null;
            }
            m146607g(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: d */
        public void mo146549d(@Nullable C36206f c36206f, @NotNull C36282f c36282f) {
            if (c36282f == null) {
                m146607g(0);
            }
        }

        @NotNull
        /* renamed from: h */
        public final InterfaceC36116p.b m146608h() {
            return new a();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: a */
        public void mo146554a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: e */
        public void mo146550e(@Nullable C36206f c36206f, @Nullable Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.a$e */
    public class e implements InterfaceC36116p.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.a$e$a */
        public class a extends b {
            /* renamed from: f */
            private static /* synthetic */ void m146613f(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
            }

            public a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.C36108a.b
            /* renamed from: g */
            public void mo146601g(@NotNull String[] strArr) {
                if (strArr == null) {
                    m146613f(0);
                }
                C36108a.this.f135003e = strArr;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.a$e$b */
        public class b extends b {
            /* renamed from: f */
            private static /* synthetic */ void m146614f(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
            }

            public b() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.header.C36108a.b
            /* renamed from: g */
            public void mo146601g(@NotNull String[] strArr) {
                if (strArr == null) {
                    m146614f(0);
                }
                C36108a.this.f135004f = strArr;
            }
        }

        public e() {
        }

        /* renamed from: g */
        private static /* synthetic */ void m146610g(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "enumClassId";
            } else if (i11 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i11 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            if (i11 == 1 || i11 == 2) {
                objArr[2] = "visitEnum";
            } else if (i11 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        @Nullable
        /* renamed from: f */
        public InterfaceC36116p.b mo146551f(@Nullable C36206f c36206f) {
            String strM147338b = c36206f != null ? c36206f.m147338b() : null;
            if ("data".equals(strM147338b) || "filePartClassNames".equals(strM147338b)) {
                return m146611h();
            }
            if ("strings".equals(strM147338b)) {
                return m146612i();
            }
            return null;
        }

        @NotNull
        /* renamed from: h */
        private InterfaceC36116p.b m146611h() {
            return new a();
        }

        @NotNull
        /* renamed from: i */
        private InterfaceC36116p.b m146612i() {
            return new b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: b */
        public void mo146547b(@Nullable C36206f c36206f, @NotNull C36202b c36202b, @NotNull C36206f c36206f2) {
            if (c36202b == null) {
                m146610g(1);
            }
            if (c36206f2 == null) {
                m146610g(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        @Nullable
        /* renamed from: c */
        public InterfaceC36116p.a mo146548c(@Nullable C36206f c36206f, @NotNull C36202b c36202b) {
            if (c36202b != null) {
                return null;
            }
            m146610g(3);
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: d */
        public void mo146549d(@Nullable C36206f c36206f, @NotNull C36282f c36282f) {
            if (c36282f == null) {
                m146610g(0);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: e */
        public void mo146550e(@Nullable C36206f c36206f, @Nullable Object obj) {
            if (c36206f == null) {
                return;
            }
            String strM147338b = c36206f.m147338b();
            if ("version".equals(strM147338b)) {
                if (obj instanceof int[]) {
                    C36108a.this.f134999a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strM147338b)) {
                C36108a.this.f135000b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.a
        /* renamed from: a */
        public void mo146554a() {
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m146588d(int i11) {
        Object[] objArr = new Object[3];
        if (i11 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    static {
        HashMap map = new HashMap();
        f134998k = map;
        map.put(C36202b.m147291m(new C36203c("kotlin.jvm.internal.KotlinClass")), KotlinClassHeader.Kind.CLASS);
        map.put(C36202b.m147291m(new C36203c("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.Kind.FILE_FACADE);
        map.put(C36202b.m147291m(new C36203c("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.Kind.MULTIFILE_CLASS);
        map.put(C36202b.m147291m(new C36203c("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);
        map.put(C36202b.m147291m(new C36203c("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.Kind.SYNTHETIC_CLASS);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.c
    @Nullable
    /* renamed from: c */
    public InterfaceC36116p.a mo146486c(@NotNull C36202b c36202b, @NotNull InterfaceC35957t0 interfaceC35957t0) {
        KotlinClassHeader.Kind kind;
        if (c36202b == null) {
            m146588d(0);
        }
        if (interfaceC35957t0 == null) {
            m146588d(1);
        }
        C36203c c36203cM147292b = c36202b.m147292b();
        if (c36203cM147292b.equals(C36042t.f134844a)) {
            return new c();
        }
        if (c36203cM147292b.equals(C36042t.f134862s)) {
            return new d();
        }
        if (f134997j || this.f135006h != null || (kind = f134998k.get(c36202b)) == null) {
            return null;
        }
        this.f135006h = kind;
        return new e();
    }

    @Nullable
    /* renamed from: m */
    public KotlinClassHeader m146597m(C37674e c37674e) {
        if (this.f135006h == null || this.f134999a == null) {
            return null;
        }
        C37674e c37674e2 = new C37674e(this.f134999a, (this.f135001c & 8) != 0);
        if (!c37674e2.m154767h(c37674e)) {
            this.f135005g = this.f135003e;
            this.f135003e = null;
        } else if (m146599o() && this.f135003e == null) {
            return null;
        }
        String[] strArr = this.f135007i;
        return new KotlinClassHeader(this.f135006h, c37674e2, this.f135003e, this.f135005g, this.f135004f, this.f135000b, this.f135001c, this.f135002d, strArr != null ? C37670a.m154757e(strArr) : null);
    }

    @Nullable
    /* renamed from: n */
    public KotlinClassHeader m146598n() {
        return m146597m(C37674e.f138756i);
    }

    /* renamed from: o */
    public final boolean m146599o() {
        KotlinClassHeader.Kind kind = this.f135006h;
        return kind == KotlinClassHeader.Kind.CLASS || kind == KotlinClassHeader.Kind.FILE_FACADE || kind == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p.c
    /* renamed from: a */
    public void mo146485a() {
    }
}
