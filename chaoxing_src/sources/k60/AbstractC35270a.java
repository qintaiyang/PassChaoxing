package k60;

import com.alibaba.android.arouter.utils.C3734b;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35407q;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBinaryVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,101:1\n5306#2,7:102\n*S KotlinDebug\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion\n*L\n73#1:102,7\n*E\n"})
/* renamed from: k60.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35270a {

    /* renamed from: f */
    @NotNull
    public static final a f133198f = new a(null);

    /* renamed from: a */
    @NotNull
    public final int[] f133199a;

    /* renamed from: b */
    public final int f133200b;

    /* renamed from: c */
    public final int f133201c;

    /* renamed from: d */
    public final int f133202d;

    /* renamed from: e */
    @NotNull
    public final List<Integer> f133203e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nBinaryVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,101:1\n1549#2:102\n1620#2,3:103\n37#3,2:106\n*S KotlinDebug\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion$Companion\n*L\n97#1:102\n97#1:103,3\n98#1:106,2\n*E\n"})
    /* renamed from: k60.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public AbstractC35270a(@NotNull int... numbers) {
        List<Integer> listM142535J;
        C35645f0.m144276p(numbers, "numbers");
        this.f133199a = numbers;
        Integer numM141460We = C35340a0.m141460We(numbers, 0);
        this.f133200b = numM141460We != null ? numM141460We.intValue() : -1;
        Integer numM141460We2 = C35340a0.m141460We(numbers, 1);
        this.f133201c = numM141460We2 != null ? numM141460We2.intValue() : -1;
        Integer numM141460We3 = C35340a0.m141460We(numbers, 2);
        this.f133202d = numM141460We3 != null ? numM141460We3.intValue() : -1;
        if (numbers.length <= 3) {
            listM142535J = C35381h0.m142535J();
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + numbers.length + '.');
            }
            listM142535J = C35411r0.m143288a6(C35407q.m143066r(numbers).subList(3, numbers.length));
        }
        this.f133203e = listM142535J;
    }

    /* renamed from: a */
    public final int m140373a() {
        return this.f133200b;
    }

    /* renamed from: b */
    public final int m140374b() {
        return this.f133201c;
    }

    /* renamed from: c */
    public final boolean m140375c(int i11, int i12, int i13) {
        int i14 = this.f133200b;
        if (i14 > i11) {
            return true;
        }
        if (i14 < i11) {
            return false;
        }
        int i15 = this.f133201c;
        if (i15 > i12) {
            return true;
        }
        return i15 >= i12 && this.f133202d >= i13;
    }

    /* renamed from: d */
    public final boolean m140376d(@NotNull AbstractC35270a version) {
        C35645f0.m144276p(version, "version");
        return m140375c(version.f133200b, version.f133201c, version.f133202d);
    }

    /* renamed from: e */
    public final boolean m140377e(int i11, int i12, int i13) {
        int i14 = this.f133200b;
        if (i14 < i11) {
            return true;
        }
        if (i14 > i11) {
            return false;
        }
        int i15 = this.f133201c;
        if (i15 < i12) {
            return true;
        }
        return i15 <= i12 && this.f133202d <= i13;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null || !C35645f0.m144267g(getClass(), obj.getClass())) {
            return false;
        }
        AbstractC35270a abstractC35270a = (AbstractC35270a) obj;
        return this.f133200b == abstractC35270a.f133200b && this.f133201c == abstractC35270a.f133201c && this.f133202d == abstractC35270a.f133202d && C35645f0.m144267g(this.f133203e, abstractC35270a.f133203e);
    }

    /* renamed from: f */
    public final boolean m140378f(@NotNull AbstractC35270a ourVersion) {
        C35645f0.m144276p(ourVersion, "ourVersion");
        int i11 = this.f133200b;
        return i11 == 0 ? ourVersion.f133200b == 0 && this.f133201c == ourVersion.f133201c : i11 == ourVersion.f133200b && this.f133201c <= ourVersion.f133201c;
    }

    @NotNull
    /* renamed from: g */
    public final int[] m140379g() {
        return this.f133199a;
    }

    public int hashCode() {
        int i11 = this.f133200b;
        int i12 = i11 + (i11 * 31) + this.f133201c;
        int i13 = i12 + (i12 * 31) + this.f133202d;
        return i13 + (i13 * 31) + this.f133203e.hashCode();
    }

    @NotNull
    public String toString() {
        int[] iArrM140379g = m140379g();
        ArrayList arrayList = new ArrayList();
        for (int i11 : iArrM140379g) {
            if (i11 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i11));
        }
        if (arrayList.isEmpty()) {
            return "unknown";
        }
        return C35411r0.m143370r3(arrayList, C3734b.f7400h, null, null, 0, null, null, 62, null);
    }
}
