package w80;

import android.graphics.Typeface;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w80.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41159e {

    /* renamed from: d */
    public static final int f149463d = 0;

    /* renamed from: e */
    public static final int f149464e = 1;

    /* renamed from: f */
    public static final int f149465f = 2;

    /* renamed from: a */
    public final Typeface f149466a;

    /* renamed from: b */
    public int f149467b;

    /* renamed from: c */
    public float f149468c;

    public C41159e(String str, int i11, int i12) {
        this(m166545d(str, i11), i11, i12);
    }

    @Deprecated
    /* renamed from: b */
    public static C41159e m166543b(int i11, InputStream inputStream) {
        return null;
    }

    /* renamed from: j */
    public static int m166546j(int i11) {
        if (i11 == 0) {
            return 0;
        }
        return ((i11 & 1) != 0 ? 1 : 0) | ((i11 & 2) != 0 ? 2 : 0);
    }

    public C41159e(@NonNull Typeface typeface, int i11, float f11) {
        this.f149466a = m166542a(typeface, i11);
        this.f149467b = i11;
        this.f149468c = f11;
    }

    @NonNull
    /* renamed from: c */
    public static C41159e m166544c(@NonNull Typeface typeface, float f11) {
        return new C41159e(typeface, 0, f11);
    }

    @NonNull
    /* renamed from: d */
    public static Typeface m166545d(@NonNull String str, int i11) {
        Typeface typefaceCreate = Typeface.create(str.toLowerCase(Locale.US), m166546j(i11));
        return typefaceCreate == null ? Typeface.DEFAULT : typefaceCreate;
    }

    /* renamed from: e */
    public C41159e m166547e(int i11) {
        return new C41159e(this.f149466a, i11, this.f149468c);
    }

    /* renamed from: f */
    public boolean m166548f() {
        return (this.f149467b & 1) != 0;
    }

    /* renamed from: g */
    public boolean m166549g() {
        return (this.f149467b & 2) != 0;
    }

    /* renamed from: h */
    public float m166550h() {
        return this.f149468c;
    }

    /* renamed from: i */
    public int m166551i() {
        return this.f149467b;
    }

    /* renamed from: k */
    public Typeface m166552k() {
        return this.f149466a;
    }

    @NonNull
    /* renamed from: a */
    public static Typeface m166542a(@NonNull Typeface typeface, int i11) {
        int i12;
        int i13;
        boolean zIsBold = typeface.isBold();
        int i14 = 0;
        if (typeface.isItalic()) {
            i12 = 2;
        } else {
            i12 = 0;
        }
        if (((zIsBold ? 1 : 0) | i12) != i11) {
            if ((i11 & 1) != 0) {
                i13 = 1;
            } else {
                i13 = 0;
            }
            if ((i11 & 2) != 0) {
                i14 = 2;
            }
            return Typeface.create(typeface, i13 | i14);
        }
        return typeface;
    }
}
