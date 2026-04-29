package m30;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.core.content.ContextCompat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m30.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37627i {

    /* renamed from: a */
    public Context f138669a;

    /* renamed from: b */
    public Drawable f138670b;

    /* renamed from: c */
    public Drawable f138671c;

    /* renamed from: d */
    public String f138672d;

    /* renamed from: e */
    public ColorStateList f138673e;

    /* renamed from: f */
    public int f138674f;

    /* renamed from: g */
    public Typeface f138675g;

    /* renamed from: h */
    public int f138676h;

    /* renamed from: i */
    public int f138677i = -2;

    /* renamed from: j */
    public int f138678j = -2;

    /* renamed from: k */
    public int f138679k = 0;

    /* renamed from: a */
    public Drawable m154652a() {
        return this.f138670b;
    }

    /* renamed from: b */
    public int m154653b() {
        return this.f138678j;
    }

    /* renamed from: c */
    public Drawable m154654c() {
        return this.f138671c;
    }

    /* renamed from: d */
    public String m154655d() {
        return this.f138672d;
    }

    /* renamed from: e */
    public int m154656e() {
        return this.f138676h;
    }

    /* renamed from: f */
    public int m154657f() {
        return this.f138674f;
    }

    /* renamed from: g */
    public Typeface m154658g() {
        return this.f138675g;
    }

    /* renamed from: h */
    public ColorStateList m154659h() {
        return this.f138673e;
    }

    /* renamed from: i */
    public int m154660i() {
        return this.f138679k;
    }

    /* renamed from: j */
    public int m154661j() {
        return this.f138677i;
    }

    /* renamed from: k */
    public C37627i m154662k(@DrawableRes int i11) {
        return m154663l(ContextCompat.getDrawable(this.f138669a, i11));
    }

    /* renamed from: l */
    public C37627i m154663l(Drawable drawable) {
        this.f138670b = drawable;
        return this;
    }

    /* renamed from: m */
    public C37627i m154664m(@ColorInt int i11) {
        this.f138670b = new ColorDrawable(i11);
        return this;
    }

    /* renamed from: n */
    public C37627i m154665n(@ColorRes int i11) {
        return m154664m(ContextCompat.getColor(this.f138669a, i11));
    }

    /* renamed from: o */
    public C37627i m154666o(int i11) {
        this.f138678j = i11;
        return this;
    }

    /* renamed from: p */
    public C37627i m154667p(@DrawableRes int i11) {
        return m154668q(ContextCompat.getDrawable(this.f138669a, i11));
    }

    /* renamed from: q */
    public C37627i m154668q(Drawable drawable) {
        this.f138671c = drawable;
        return this;
    }

    /* renamed from: r */
    public C37627i m154669r(@StringRes int i11) {
        return m154670s(this.f138669a.getString(i11));
    }

    /* renamed from: s */
    public C37627i m154670s(String str) {
        this.f138672d = str;
        return this;
    }

    /* renamed from: t */
    public C37627i m154671t(@StyleRes int i11) {
        this.f138676h = i11;
        return this;
    }

    /* renamed from: v */
    public C37627i m154673v(@ColorRes int i11) {
        return m154672u(ContextCompat.getColor(this.f138669a, i11));
    }

    /* renamed from: w */
    public C37627i m154674w(int i11) {
        this.f138674f = i11;
        return this;
    }

    /* renamed from: x */
    public C37627i m154675x(Typeface typeface) {
        this.f138675g = typeface;
        return this;
    }

    /* renamed from: y */
    public C37627i m154676y(int i11) {
        this.f138679k = i11;
        return this;
    }

    /* renamed from: z */
    public C37627i m154677z(int i11) {
        this.f138677i = i11;
        return this;
    }

    public C37627i(Context context) {
        this.f138669a = context;
    }

    /* renamed from: u */
    public C37627i m154672u(@ColorInt int i11) {
        this.f138673e = ColorStateList.valueOf(i11);
        return this;
    }
}
