package w80;

import android.graphics.Color;
import androidx.core.internal.view.SupportMenu;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w80.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7708c {

    /* renamed from: b */
    public static final C7708c f23668b;

    /* renamed from: c */
    public static final C7708c f23669c;

    /* renamed from: d */
    public static final C7708c f23670d;

    /* renamed from: e */
    public static final C7708c f23671e;

    /* renamed from: f */
    public static final C7708c f23672f;

    /* renamed from: g */
    public static final C7708c f23673g;

    /* renamed from: h */
    public static final C7708c f23674h;

    /* renamed from: i */
    public static final C7708c f23675i;

    /* renamed from: j */
    public static final C7708c f23676j;

    /* renamed from: k */
    public static final C7708c f23677k;

    /* renamed from: a */
    public final int f23678a;

    public C7708c(int i9) {
        this.f23678a = i9;
    }

    static {
        C7708c c7708c = new C7708c(-16777216);
        f23668b = c7708c;
        f23669c = new C7708c(-1);
        C7708c c7708c2 = new C7708c(SupportMenu.CATEGORY_MASK);
        f23670d = c7708c2;
        f23671e = new C7708c(-16711936);
        f23672f = new C7708c(-16776961);
        f23673g = new C7708c(Color.parseColor("cyan"));
        f23674h = new C7708c(Color.parseColor("magenta"));
        f23675i = new C7708c(Color.parseColor("yellow"));
        f23676j = c7708c;
        f23677k = c7708c2;
    }

    /* renamed from: a */
    public static C7708c m25237a(String str) {
        return new C7708c(Color.parseColor(str));
    }

    /* renamed from: b */
    public int m25238b() {
        return 255;
    }

    /* renamed from: c */
    public int m25239c() {
        return Color.blue(this.f23678a);
    }

    /* renamed from: d */
    public int m25240d() {
        return this.f23678a;
    }

    /* renamed from: e */
    public int m25241e() {
        return Color.green(this.f23678a);
    }

    /* renamed from: f */
    public int m25242f() {
        return Color.red(this.f23678a);
    }

    public C7708c(int i9, int i10, int i11) {
        this(Color.rgb(i9, i10, i11));
    }

    public C7708c(float f10, float f11, float f12) {
        this((int) ((f10 * 255.0f) + 0.5f), (int) ((f11 * 255.0f) + 0.5f), (int) ((f12 * 255.0f) + 0.5f));
    }
}
