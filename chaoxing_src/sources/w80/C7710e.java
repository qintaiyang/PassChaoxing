package w80;

import android.graphics.Typeface;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w80.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7710e {

    /* renamed from: d */
    public static final int f23679d = 0;

    /* renamed from: e */
    public static final int f23680e = 1;

    /* renamed from: f */
    public static final int f23681f = 2;

    /* renamed from: a */
    public final Typeface f23682a;

    /* renamed from: b */
    public int f23683b;

    /* renamed from: c */
    public float f23684c;

    public C7710e(String str, int i9, int i10) {
        this(m25247d(str, i9), i9, i10);
    }

    @Deprecated
    /* renamed from: b */
    public static C7710e m25245b(int i9, InputStream inputStream) {
        return null;
    }

    /* renamed from: j */
    public static int m25248j(int i9) {
        if (i9 == 0) {
            return 0;
        }
        return ((i9 & 1) != 0 ? 1 : 0) | ((i9 & 2) != 0 ? 2 : 0);
    }

    public C7710e(@NonNull Typeface typeface, int i9, float f10) {
        this.f23682a = m25244a(typeface, i9);
        this.f23683b = i9;
        this.f23684c = f10;
    }

    @NonNull
    /* renamed from: c */
    public static C7710e m25246c(@NonNull Typeface typeface, float f10) {
        return new C7710e(typeface, 0, f10);
    }

    @NonNull
    /* renamed from: d */
    public static Typeface m25247d(@NonNull String str, int i9) {
        Typeface typefaceCreate = Typeface.create(str.toLowerCase(Locale.US), m25248j(i9));
        return typefaceCreate == null ? Typeface.DEFAULT : typefaceCreate;
    }

    /* renamed from: e */
    public C7710e m25249e(int i9) {
        return new C7710e(this.f23682a, i9, this.f23684c);
    }

    /* renamed from: f */
    public boolean m25250f() {
        return (this.f23683b & 1) != 0;
    }

    /* renamed from: g */
    public boolean m25251g() {
        return (this.f23683b & 2) != 0;
    }

    /* renamed from: h */
    public float m25252h() {
        return this.f23684c;
    }

    /* renamed from: i */
    public int m25253i() {
        return this.f23683b;
    }

    /* renamed from: k */
    public Typeface m25254k() {
        return this.f23682a;
    }

    @NonNull
    /* renamed from: a */
    public static Typeface m25244a(@NonNull Typeface typeface, int i9) {
        int i10;
        int i11;
        boolean zIsBold = typeface.isBold();
        int i12 = 0;
        if (typeface.isItalic()) {
            i10 = 2;
        } else {
            i10 = 0;
        }
        if (((zIsBold ? 1 : 0) | i10) != i9) {
            if ((i9 & 1) != 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            if ((i9 & 2) != 0) {
                i12 = 2;
            }
            return Typeface.create(typeface, i11 | i12);
        }
        return typeface;
    }
}
