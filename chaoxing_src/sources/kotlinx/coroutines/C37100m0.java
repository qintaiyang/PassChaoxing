package kotlinx.coroutines;

import androidx.collection.C0990a;
import kotlin.InterfaceC36762y0;
import kotlin.coroutines.AbstractC35442a;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36680l0;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36762y0
@IgnoreJRERequirement
/* renamed from: kotlinx.coroutines.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37100m0 extends AbstractC35442a implements InterfaceC36799c3<String> {

    /* renamed from: b */
    @NotNull
    public static final a f137292b = new a(null);

    /* renamed from: a */
    public final long f137293a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.m0$a */
    public static final class a implements InterfaceC35450i.c<C37100m0> {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C37100m0) && this.f137293a == ((C37100m0) obj).f137293a;
    }

    public C37100m0(long j11) {
        super(f137292b);
        this.f137293a = j11;
    }

    /* renamed from: n0 */
    public static /* synthetic */ C37100m0 m152683n0(C37100m0 c37100m0, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = c37100m0.f137293a;
        }
        return c37100m0.m152685m0(j11);
    }

    public int hashCode() {
        return C0990a.m1535a(this.f137293a);
    }

    /* renamed from: l0 */
    public final long m152684l0() {
        return this.f137293a;
    }

    @NotNull
    /* renamed from: m0 */
    public final C37100m0 m152685m0(long j11) {
        return new C37100m0(j11);
    }

    /* renamed from: o0 */
    public final long m152686o0() {
        return this.f137293a;
    }

    @Override // kotlinx.coroutines.InterfaceC36799c3
    @NotNull
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public String mo151171i0(@NotNull InterfaceC35450i interfaceC35450i) {
        String name;
        C37105n0 c37105n0 = (C37105n0) interfaceC35450i.get(C37105n0.f137295b);
        if (c37105n0 == null || (name = c37105n0.getName()) == null) {
            name = "coroutine";
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name2 = threadCurrentThread.getName();
        int iM150152Y3 = C36680l0.m150152Y3(name2, CoroutineContextKt.f136668a, 0, false, 6, null);
        if (iM150152Y3 < 0) {
            iM150152Y3 = name2.length();
        }
        StringBuilder sb2 = new StringBuilder(name.length() + iM150152Y3 + 10);
        String strSubstring = name2.substring(0, iM150152Y3);
        C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb2.append(strSubstring);
        sb2.append(CoroutineContextKt.f136668a);
        sb2.append(name);
        sb2.append('#');
        sb2.append(this.f137293a);
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder(capacity).…builderAction).toString()");
        threadCurrentThread.setName(string);
        return name2;
    }

    @NotNull
    public String toString() {
        return "CoroutineId(" + this.f137293a + ')';
    }

    @Override // kotlinx.coroutines.InterfaceC36799c3
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public void mo151172p(@NotNull InterfaceC35450i interfaceC35450i, @NotNull String str) {
        Thread.currentThread().setName(str);
    }
}
