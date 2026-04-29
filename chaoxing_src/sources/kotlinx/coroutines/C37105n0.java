package kotlinx.coroutines;

import kotlin.coroutines.AbstractC35442a;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37105n0 extends AbstractC35442a {

    /* renamed from: b */
    @NotNull
    public static final a f137295b = new a(null);

    /* renamed from: a */
    @NotNull
    public final String f137296a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.n0$a */
    public static final class a implements InterfaceC35450i.c<C37105n0> {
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
        return (obj instanceof C37105n0) && C35645f0.m144267g(this.f137296a, ((C37105n0) obj).f137296a);
    }

    public C37105n0(@NotNull String str) {
        super(f137295b);
        this.f137296a = str;
    }

    /* renamed from: n0 */
    public static /* synthetic */ C37105n0 m152692n0(C37105n0 c37105n0, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c37105n0.f137296a;
        }
        return c37105n0.m152694m0(str);
    }

    @NotNull
    public final String getName() {
        return this.f137296a;
    }

    public int hashCode() {
        return this.f137296a.hashCode();
    }

    @NotNull
    /* renamed from: l0 */
    public final String m152693l0() {
        return this.f137296a;
    }

    @NotNull
    /* renamed from: m0 */
    public final C37105n0 m152694m0(@NotNull String str) {
        return new C37105n0(str);
    }

    @NotNull
    public String toString() {
        return "CoroutineName(" + this.f137296a + ')';
    }
}
