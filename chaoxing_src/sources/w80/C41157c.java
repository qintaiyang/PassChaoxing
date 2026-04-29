package w80;

import android.graphics.Color;
import androidx.core.internal.view.SupportMenu;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w80.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41157c {

    /* renamed from: b */
    public static final C41157c f149452b;

    /* renamed from: c */
    public static final C41157c f149453c;

    /* renamed from: d */
    public static final C41157c f149454d;

    /* renamed from: e */
    public static final C41157c f149455e;

    /* renamed from: f */
    public static final C41157c f149456f;

    /* renamed from: g */
    public static final C41157c f149457g;

    /* renamed from: h */
    public static final C41157c f149458h;

    /* renamed from: i */
    public static final C41157c f149459i;

    /* renamed from: j */
    public static final C41157c f149460j;

    /* renamed from: k */
    public static final C41157c f149461k;

    /* renamed from: a */
    public final int f149462a;

    public C41157c(int i11) {
        this.f149462a = i11;
    }

    static {
        C41157c c41157c = new C41157c(-16777216);
        f149452b = c41157c;
        f149453c = new C41157c(-1);
        C41157c c41157c2 = new C41157c(SupportMenu.CATEGORY_MASK);
        f149454d = c41157c2;
        f149455e = new C41157c(-16711936);
        f149456f = new C41157c(-16776961);
        f149457g = new C41157c(Color.parseColor("cyan"));
        f149458h = new C41157c(Color.parseColor("magenta"));
        f149459i = new C41157c(Color.parseColor("yellow"));
        f149460j = c41157c;
        f149461k = c41157c2;
    }

    /* renamed from: a */
    public static C41157c m166535a(String str) {
        return new C41157c(Color.parseColor(str));
    }

    /* renamed from: b */
    public int m166536b() {
        return 255;
    }

    /* renamed from: c */
    public int m166537c() {
        return Color.blue(this.f149462a);
    }

    /* renamed from: d */
    public int m166538d() {
        return this.f149462a;
    }

    /* renamed from: e */
    public int m166539e() {
        return Color.green(this.f149462a);
    }

    /* renamed from: f */
    public int m166540f() {
        return Color.red(this.f149462a);
    }

    public C41157c(int i11, int i12, int i13) {
        this(Color.rgb(i11, i12, i13));
    }

    public C41157c(float f11, float f12, float f13) {
        this((int) ((f11 * 255.0f) + 0.5f), (int) ((f12 * 255.0f) + 0.5f), (int) ((f13 * 255.0f) + 0.5f));
    }
}
