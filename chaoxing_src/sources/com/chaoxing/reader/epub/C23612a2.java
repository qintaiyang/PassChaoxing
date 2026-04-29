package com.chaoxing.reader.epub;

import android.content.Context;
import android.graphics.Rect;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.epub.animation.PageMode;
import com.chaoxing.reader.util.C23893r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23612a2 {

    /* renamed from: a */
    public int f87863a;

    /* renamed from: b */
    public int f87864b;

    /* renamed from: c */
    public Rect f87865c;

    /* renamed from: d */
    public float f87866d;

    /* renamed from: e */
    public int f87867e;

    /* renamed from: f */
    public int f87868f;

    /* renamed from: g */
    public int f87869g;

    /* renamed from: h */
    public int f87870h;

    /* renamed from: i */
    public int f87871i;

    /* renamed from: j */
    public String f87872j;

    /* renamed from: k */
    public String f87873k;

    /* renamed from: l */
    public int f87874l = PageMode.SLIDE.ordinal();

    /* renamed from: c */
    public static int m95344c(Context context, int style) {
        return style == 1 ? context.getResources().getColor(C23502R.color.lib_reader_page_background_1) : style == 2 ? context.getResources().getColor(C23502R.color.lib_reader_page_background_2) : style == 3 ? context.getResources().getColor(C23502R.color.lib_reader_page_background_night) : context.getResources().getColor(C23502R.color.lib_reader_page_background);
    }

    /* renamed from: j */
    public static int m95345j(Context context, int style) {
        return style == 1 ? context.getResources().getColor(C23502R.color.lib_reader_page_foreground_1) : style == 2 ? context.getResources().getColor(C23502R.color.lib_reader_page_foreground_2) : style == 3 ? context.getResources().getColor(C23502R.color.lib_reader_page_foreground_night) : context.getResources().getColor(C23502R.color.lib_reader_page_foreground);
    }

    /* renamed from: p */
    public static boolean m95346p(C23612a2 oldSettings, C23612a2 newSettings) {
        if (oldSettings == null || newSettings == null) {
            return false;
        }
        return (oldSettings.m95361o() == newSettings.m95361o() && oldSettings.m95357k() == newSettings.m95357k() && C23893r.m97223a(oldSettings.m95351d(), newSettings.m95351d()) && oldSettings.m95353f() == newSettings.m95353f() && oldSettings.m95360n() == newSettings.m95360n() && C23893r.m97223a(oldSettings.m95355h(), newSettings.m95355h()) && C23893r.m97223a(oldSettings.m95354g(), newSettings.m95354g())) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C23612a2)) {
            return false;
        }
        C23612a2 c23612a2 = (C23612a2) obj;
        return c23612a2.m95361o() == this.f87863a && c23612a2.m95357k() == this.f87864b && C23893r.m97223a(c23612a2.m95351d(), this.f87865c) && c23612a2.m95353f() == this.f87866d && c23612a2.m95359m() == this.f87867e && c23612a2.m95356i() == this.f87868f && c23612a2.m95350b() == this.f87869g && c23612a2.m95360n() == this.f87870h && c23612a2.m95352e() == this.f87871i && C23893r.m97223a(c23612a2.m95355h(), this.f87872j) && C23893r.m97223a(c23612a2.m95354g(), this.f87873k) && c23612a2.m95358l() == this.f87874l;
    }

    /* renamed from: A */
    public void m95347A(int textLevel) {
        this.f87870h = textLevel;
    }

    /* renamed from: B */
    public void m95348B(int width) {
        this.f87863a = width;
    }

    /* renamed from: a */
    public C23612a2 m95349a() {
        C23612a2 c23612a2 = new C23612a2();
        c23612a2.m95348B(m95361o());
        c23612a2.m95369x(m95357k());
        c23612a2.m95363r(m95351d());
        c23612a2.m95365t(m95353f());
        c23612a2.m95371z(m95359m());
        c23612a2.m95368w(m95356i());
        c23612a2.m95362q(m95350b());
        c23612a2.m95347A(m95360n());
        c23612a2.m95364s(m95352e());
        c23612a2.m95367v(m95355h());
        c23612a2.m95366u(m95354g());
        c23612a2.m95370y(m95358l());
        return c23612a2;
    }

    /* renamed from: b */
    public int m95350b() {
        return this.f87869g;
    }

    /* renamed from: d */
    public Rect m95351d() {
        return this.f87865c;
    }

    /* renamed from: e */
    public int m95352e() {
        return this.f87871i;
    }

    /* renamed from: f */
    public float m95353f() {
        return this.f87866d;
    }

    /* renamed from: g */
    public String m95354g() {
        return this.f87873k;
    }

    /* renamed from: h */
    public String m95355h() {
        return this.f87872j;
    }

    public int hashCode() {
        return C23893r.m97224b(Integer.valueOf(this.f87863a), Integer.valueOf(this.f87864b), this.f87865c, Float.valueOf(this.f87866d), Integer.valueOf(this.f87867e), Integer.valueOf(this.f87868f), Integer.valueOf(this.f87869g), Integer.valueOf(this.f87870h), Integer.valueOf(this.f87871i), this.f87872j, this.f87873k, Integer.valueOf(this.f87874l));
    }

    /* renamed from: i */
    public int m95356i() {
        return this.f87868f;
    }

    /* renamed from: k */
    public int m95357k() {
        return this.f87864b;
    }

    /* renamed from: l */
    public int m95358l() {
        return this.f87874l;
    }

    /* renamed from: m */
    public int m95359m() {
        return this.f87867e;
    }

    /* renamed from: n */
    public int m95360n() {
        return this.f87870h;
    }

    /* renamed from: o */
    public int m95361o() {
        return this.f87863a;
    }

    /* renamed from: q */
    public void m95362q(int backgroundColor) {
        this.f87869g = backgroundColor;
    }

    /* renamed from: r */
    public void m95363r(Rect bounds) {
        this.f87865c = bounds;
    }

    /* renamed from: s */
    public void m95364s(int brightness) {
        this.f87871i = brightness;
    }

    /* renamed from: t */
    public void m95365t(float density) {
        this.f87866d = density;
    }

    /* renamed from: u */
    public void m95366u(String fontIdEN) {
        this.f87873k = fontIdEN;
    }

    /* renamed from: v */
    public void m95367v(String fontIdZH) {
        this.f87872j = fontIdZH;
    }

    /* renamed from: w */
    public void m95368w(int foregroundColor) {
        this.f87868f = foregroundColor;
    }

    /* renamed from: x */
    public void m95369x(int height) {
        this.f87864b = height;
    }

    /* renamed from: y */
    public void m95370y(int pageStyle) {
        this.f87874l = pageStyle;
    }

    /* renamed from: z */
    public void m95371z(int style) {
        this.f87867e = style;
    }
}
