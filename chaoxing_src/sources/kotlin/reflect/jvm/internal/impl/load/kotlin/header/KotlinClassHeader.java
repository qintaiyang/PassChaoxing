package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.C35381h0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import m60.C37674e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKotlinClassHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinClassHeader.kt\norg/jetbrains/kotlin/load/kotlin/header/KotlinClassHeader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n1#2:79\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class KotlinClassHeader {

    /* renamed from: a */
    @NotNull
    public final Kind f134987a;

    /* renamed from: b */
    @NotNull
    public final C37674e f134988b;

    /* renamed from: c */
    @Nullable
    public final String[] f134989c;

    /* renamed from: d */
    @Nullable
    public final String[] f134990d;

    /* renamed from: e */
    @Nullable
    public final String[] f134991e;

    /* renamed from: f */
    @Nullable
    public final String f134992f;

    /* renamed from: g */
    public final int f134993g;

    /* renamed from: h */
    @Nullable
    public final String f134994h;

    /* renamed from: i */
    @Nullable
    public final byte[] f134995i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nKotlinClassHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinClassHeader.kt\norg/jetbrains/kotlin/load/kotlin/header/KotlinClassHeader$Kind\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,78:1\n8811#2,2:79\n9071#2,4:81\n*S KotlinDebug\n*F\n+ 1 KotlinClassHeader.kt\norg/jetbrains/kotlin/load/kotlin/header/KotlinClassHeader$Kind\n*L\n34#1:79,2\n34#1:81,4\n*E\n"})
    public enum Kind {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);


        @NotNull
        public static final C36107a Companion = new C36107a(null);

        @NotNull
        private static final Map<Integer, Kind> entryById;

        /* renamed from: id */
        private final int f134996id;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind$a */
        public static final class C36107a {
            public /* synthetic */ C36107a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C36107a() {
            }

            @InterfaceC38930o
            @NotNull
            /* renamed from: a */
            public final Kind m146587a(int i11) {
                Kind kind = (Kind) Kind.entryById.get(Integer.valueOf(i11));
                if (kind == null) {
                    return Kind.UNKNOWN;
                }
                return kind;
            }
        }

        static {
            Kind[] kindArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41577u.m168385u(C35388j1.m142584j(kindArrValues.length), 16));
            for (Kind kind : kindArrValues) {
                linkedHashMap.put(Integer.valueOf(kind.f134996id), kind);
            }
            entryById = linkedHashMap;
        }

        @InterfaceC38930o
        @NotNull
        public static final Kind getById(int i11) {
            return Companion.m146587a(i11);
        }

        Kind(int i11) {
            this.f134996id = i11;
        }
    }

    /* renamed from: h */
    public final boolean m146583h(int i11, int i12) {
        return (i11 & i12) != 0;
    }

    public KotlinClassHeader(@NotNull Kind kind, @NotNull C37674e metadataVersion, @Nullable String[] strArr, @Nullable String[] strArr2, @Nullable String[] strArr3, @Nullable String str, int i11, @Nullable String str2, @Nullable byte[] bArr) {
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(metadataVersion, "metadataVersion");
        this.f134987a = kind;
        this.f134988b = metadataVersion;
        this.f134989c = strArr;
        this.f134990d = strArr2;
        this.f134991e = strArr3;
        this.f134992f = str;
        this.f134993g = i11;
        this.f134994h = str2;
        this.f134995i = bArr;
    }

    @Nullable
    /* renamed from: a */
    public final String[] m146576a() {
        return this.f134989c;
    }

    @Nullable
    /* renamed from: b */
    public final String[] m146577b() {
        return this.f134990d;
    }

    @NotNull
    /* renamed from: c */
    public final Kind m146578c() {
        return this.f134987a;
    }

    @NotNull
    /* renamed from: d */
    public final C37674e m146579d() {
        return this.f134988b;
    }

    @Nullable
    /* renamed from: e */
    public final String m146580e() {
        String str = this.f134992f;
        if (this.f134987a == Kind.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    @NotNull
    /* renamed from: f */
    public final List<String> m146581f() {
        String[] strArr = this.f134989c;
        if (this.f134987a != Kind.MULTIFILE_CLASS) {
            strArr = null;
        }
        List<String> listM143078t = strArr != null ? C35407q.m143078t(strArr) : null;
        return listM143078t == null ? C35381h0.m142535J() : listM143078t;
    }

    @Nullable
    /* renamed from: g */
    public final String[] m146582g() {
        return this.f134991e;
    }

    /* renamed from: i */
    public final boolean m146584i() {
        return m146583h(this.f134993g, 2);
    }

    /* renamed from: j */
    public final boolean m146585j() {
        return m146583h(this.f134993g, 64) && !m146583h(this.f134993g, 32);
    }

    /* renamed from: k */
    public final boolean m146586k() {
        return m146583h(this.f134993g, 16) && !m146583h(this.f134993g, 32);
    }

    @NotNull
    public String toString() {
        return this.f134987a + " version=" + this.f134988b;
    }
}
