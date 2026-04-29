package m60;

import java.util.Arrays;
import k60.AbstractC35270a;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m60.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37674e extends AbstractC35270a {

    /* renamed from: h */
    @NotNull
    public static final a f138755h = new a(null);

    /* renamed from: i */
    @InterfaceC38922g
    @NotNull
    public static final C37674e f138756i;

    /* renamed from: j */
    @InterfaceC38922g
    @NotNull
    public static final C37674e f138757j;

    /* renamed from: k */
    @InterfaceC38922g
    @NotNull
    public static final C37674e f138758k;

    /* renamed from: g */
    public final boolean f138759g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m60.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37674e(@NotNull int[] versionArray, boolean z11) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        C35645f0.m144276p(versionArray, "versionArray");
        this.f138759g = z11;
    }

    static {
        C37674e c37674e = new C37674e(1, 8, 0);
        f138756i = c37674e;
        f138757j = c37674e.m154772m();
        f138758k = new C37674e(new int[0]);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C37674e(@NotNull int... numbers) {
        this(numbers, false);
        C35645f0.m144276p(numbers, "numbers");
    }

    /* renamed from: h */
    public final boolean m154767h(@NotNull C37674e metadataVersionFromLanguageVersion) {
        C35645f0.m144276p(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        if (m140373a() == 2 && m140374b() == 0) {
            C37674e c37674e = f138756i;
            if (c37674e.m140373a() == 1 && c37674e.m140374b() == 8) {
                return true;
            }
        }
        return m154768i(metadataVersionFromLanguageVersion.m154770k(this.f138759g));
    }

    /* renamed from: j */
    public final boolean m154769j() {
        return this.f138759g;
    }

    @NotNull
    /* renamed from: k */
    public final C37674e m154770k(boolean z11) {
        C37674e c37674e = z11 ? f138756i : f138757j;
        return c37674e.m154771l(this) ? c37674e : this;
    }

    /* renamed from: i */
    public final boolean m154768i(C37674e c37674e) {
        if ((m140373a() == 1 && m140374b() == 0) || m140373a() == 0) {
            return false;
        }
        return !m154771l(c37674e);
    }

    /* renamed from: l */
    public final boolean m154771l(C37674e c37674e) {
        if (m140373a() > c37674e.m140373a()) {
            return true;
        }
        if (m140373a() >= c37674e.m140373a() && m140374b() > c37674e.m140374b()) {
            return true;
        }
        return false;
    }

    @NotNull
    /* renamed from: m */
    public final C37674e m154772m() {
        if (m140373a() == 1 && m140374b() == 9) {
            return new C37674e(2, 0, 0);
        }
        return new C37674e(m140373a(), m140374b() + 1, 0);
    }
}
