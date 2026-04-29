package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter$Companion\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,261:1\n1855#2,2:262\n1726#2,3:264\n288#2,2:267\n1603#2,9:269\n1855#2:278\n1856#2:280\n1612#2:281\n1603#2,9:286\n1855#2:295\n1856#2:297\n1612#2:298\n766#2:303\n857#2,2:304\n1603#2,9:306\n1855#2:315\n1856#2:317\n1612#2:318\n1#3:279\n1#3:296\n1#3:316\n210#4:282\n210#4:299\n3792#5:283\n4307#5,2:284\n3792#5:300\n4307#5,2:301\n*S KotlinDebug\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter\n*L\n98#1:262,2\n103#1:264,3\n129#1:267,2\n131#1:269,9\n131#1:278\n131#1:280\n131#1:281\n197#1:286,9\n197#1:295\n197#1:297\n197#1:298\n203#1:303\n203#1:304,2\n204#1:306,9\n204#1:315\n204#1:317\n204#1:318\n131#1:279\n197#1:296\n204#1:316\n196#1:282\n202#1:299\n196#1:283\n196#1:284,2\n202#1:300\n202#1:301,2\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36322d {

    /* renamed from: c */
    @NotNull
    public static final a f135712c;

    /* renamed from: d */
    public static int f135713d;

    /* renamed from: e */
    public static final int f135714e;

    /* renamed from: f */
    public static final int f135715f;

    /* renamed from: g */
    public static final int f135716g;

    /* renamed from: h */
    public static final int f135717h;

    /* renamed from: i */
    public static final int f135718i;

    /* renamed from: j */
    public static final int f135719j;

    /* renamed from: k */
    public static final int f135720k;

    /* renamed from: l */
    public static final int f135721l;

    /* renamed from: m */
    public static final int f135722m;

    /* renamed from: n */
    public static final int f135723n;

    /* renamed from: o */
    @InterfaceC38922g
    @NotNull
    public static final C36322d f135724o;

    /* renamed from: p */
    @InterfaceC38922g
    @NotNull
    public static final C36322d f135725p;

    /* renamed from: q */
    @InterfaceC38922g
    @NotNull
    public static final C36322d f135726q;

    /* renamed from: r */
    @InterfaceC38922g
    @NotNull
    public static final C36322d f135727r;

    /* renamed from: s */
    @InterfaceC38922g
    @NotNull
    public static final C36322d f135728s;

    /* renamed from: t */
    @InterfaceC38922g
    @NotNull
    public static final C36322d f135729t;

    /* renamed from: u */
    @InterfaceC38922g
    @NotNull
    public static final C36322d f135730u;

    /* renamed from: v */
    @InterfaceC38922g
    @NotNull
    public static final C36322d f135731v;

    /* renamed from: w */
    @InterfaceC38922g
    @NotNull
    public static final C36322d f135732w;

    /* renamed from: x */
    @InterfaceC38922g
    @NotNull
    public static final C36322d f135733x;

    /* renamed from: y */
    @NotNull
    public static final List<a.C42265a> f135734y;

    /* renamed from: z */
    @NotNull
    public static final List<a.C42265a> f135735z;

    /* renamed from: a */
    @NotNull
    public final List<AbstractC36321c> f135736a;

    /* renamed from: b */
    public final int f135737b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,261:1\n1#2:262\n3792#3:263\n4307#3,2:264\n*S KotlinDebug\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter$Companion\n*L\n210#1:263\n210#1:264,2\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.d$a */
    public static final class a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.d$a$a, reason: collision with other inner class name */
        public static final class C42265a {

            /* renamed from: a */
            public final int f135738a;

            /* renamed from: b */
            @NotNull
            public final String f135739b;

            public C42265a(int i11, @NotNull String name) {
                C35645f0.m144276p(name, "name");
                this.f135738a = i11;
                this.f135739b = name;
            }

            /* renamed from: a */
            public final int m148289a() {
                return this.f135738a;
            }

            @NotNull
            /* renamed from: b */
            public final String m148290b() {
                return this.f135739b;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: b */
        public final int m148280b() {
            return C36322d.f135720k;
        }

        /* renamed from: c */
        public final int m148281c() {
            return C36322d.f135721l;
        }

        /* renamed from: d */
        public final int m148282d() {
            return C36322d.f135718i;
        }

        /* renamed from: e */
        public final int m148283e() {
            return C36322d.f135714e;
        }

        /* renamed from: f */
        public final int m148284f() {
            return C36322d.f135717h;
        }

        /* renamed from: g */
        public final int m148285g() {
            return C36322d.f135715f;
        }

        /* renamed from: h */
        public final int m148286h() {
            return C36322d.f135716g;
        }

        /* renamed from: i */
        public final int m148287i() {
            return C36322d.f135719j;
        }

        /* renamed from: j */
        public final int m148288j() {
            int i11 = C36322d.f135713d;
            a aVar = C36322d.f135712c;
            C36322d.f135713d <<= 1;
            return i11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36322d(int i11, @NotNull List<? extends AbstractC36321c> excludes) {
        C35645f0.m144276p(excludes, "excludes");
        this.f135736a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i11 &= ~((AbstractC36321c) it.next()).mo148264a();
        }
        this.f135737b = i11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C35645f0.m144267g(C36322d.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        C35645f0.m144274n(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        C36322d c36322d = (C36322d) obj;
        return C35645f0.m144267g(this.f135736a, c36322d.f135736a) && this.f135737b == c36322d.f135737b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        a.C42265a c42265a;
        a.C42265a c42265a2;
        a aVar = new a(null);
        f135712c = aVar;
        f135713d = 1;
        int iM148288j = aVar.m148288j();
        f135714e = iM148288j;
        int iM148288j2 = aVar.m148288j();
        f135715f = iM148288j2;
        int iM148288j3 = aVar.m148288j();
        f135716g = iM148288j3;
        int iM148288j4 = aVar.m148288j();
        f135717h = iM148288j4;
        int iM148288j5 = aVar.m148288j();
        f135718i = iM148288j5;
        int iM148288j6 = aVar.m148288j();
        f135719j = iM148288j6;
        int iM148288j7 = aVar.m148288j() - 1;
        f135720k = iM148288j7;
        int i11 = iM148288j | iM148288j2 | iM148288j3;
        f135721l = i11;
        int i12 = iM148288j2 | iM148288j5 | iM148288j6;
        f135722m = i12;
        int i13 = iM148288j5 | iM148288j6;
        f135723n = i13;
        int i14 = 2;
        f135724o = new C36322d(iM148288j7, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f135725p = new C36322d(i13, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f135726q = new C36322d(iM148288j, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f135727r = new C36322d(iM148288j2, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f135728s = new C36322d(iM148288j3, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f135729t = new C36322d(i11, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f135730u = new C36322d(iM148288j4, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f135731v = new C36322d(iM148288j5, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f135732w = new C36322d(iM148288j6, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f135733x = new C36322d(i12, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        Field[] fields = C36322d.class.getFields();
        C35645f0.m144275o(fields, "T::class.java.fields");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj = field2.get(null);
            C36322d c36322d = obj instanceof C36322d ? (C36322d) obj : null;
            if (c36322d != null) {
                int i15 = c36322d.f135737b;
                String name = field2.getName();
                C35645f0.m144275o(name, "field.name");
                c42265a2 = new a.C42265a(i15, name);
            } else {
                c42265a2 = null;
            }
            if (c42265a2 != null) {
                arrayList2.add(c42265a2);
            }
        }
        f135734y = arrayList2;
        Field[] fields2 = C36322d.class.getFields();
        C35645f0.m144275o(fields2, "T::class.java.fields");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (C35645f0.m144267g(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            C35645f0.m144274n(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                C35645f0.m144275o(name2, "field.name");
                c42265a = new a.C42265a(iIntValue, name2);
            } else {
                c42265a = null;
            }
            if (c42265a != null) {
                arrayList5.add(c42265a);
            }
        }
        f135735z = arrayList5;
    }

    /* renamed from: a */
    public final boolean m148275a(int i11) {
        return (i11 & this.f135737b) != 0;
    }

    public int hashCode() {
        return (this.f135736a.hashCode() * 31) + this.f135737b;
    }

    @NotNull
    /* renamed from: l */
    public final List<AbstractC36321c> m148276l() {
        return this.f135736a;
    }

    /* renamed from: m */
    public final int m148277m() {
        return this.f135737b;
    }

    @Nullable
    /* renamed from: n */
    public final C36322d m148278n(int i11) {
        int i12 = i11 & this.f135737b;
        if (i12 == 0) {
            return null;
        }
        return new C36322d(i12, this.f135736a);
    }

    @NotNull
    public String toString() {
        Object next;
        Iterator<T> it = f135734y.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((a.C42265a) next).m148289a() == this.f135737b) {
                break;
            }
        }
        a.C42265a c42265a = (a.C42265a) next;
        String strM148290b = c42265a != null ? c42265a.m148290b() : null;
        if (strM148290b == null) {
            List<a.C42265a> list = f135735z;
            ArrayList arrayList = new ArrayList();
            for (a.C42265a c42265a2 : list) {
                String strM148290b2 = m148275a(c42265a2.m148289a()) ? c42265a2.m148290b() : null;
                if (strM148290b2 != null) {
                    arrayList.add(strM148290b2);
                }
            }
            strM148290b = C35411r0.m143370r3(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strM148290b + ", " + this.f135736a + ')';
    }

    public /* synthetic */ C36322d(int i11, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? C35381h0.m142535J() : list);
    }
}
