package com.fanzhou.scholarship.widget;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.widget.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26045b {

    /* renamed from: j */
    public static final String f100042j = "Cell";

    /* renamed from: a */
    public Rect f100043a;

    /* renamed from: b */
    public int f100044b;

    /* renamed from: c */
    public Paint f100045c;

    /* renamed from: d */
    public int f100046d;

    /* renamed from: e */
    public int f100047e;

    /* renamed from: f */
    public int f100048f;

    /* renamed from: g */
    public boolean f100049g;

    /* renamed from: h */
    public int f100050h;

    /* renamed from: i */
    public int f100051i;

    public C26045b(int year, int month, int dayOfMon, Rect rect, float textSize, boolean bold) {
        this.f100043a = null;
        this.f100044b = 1;
        Paint paint = new Paint(InterfaceC32369r.f125233q0);
        this.f100045c = paint;
        this.f100049g = false;
        this.f100044b = dayOfMon;
        this.f100046d = year;
        this.f100047e = month;
        this.f100043a = rect;
        paint.setTextSize(textSize);
        this.f100045c.setColor(Color.rgb(102, 102, 102));
        m106426i(bold);
        this.f100050h = ((int) this.f100045c.measureText(String.valueOf(this.f100044b))) / 2;
        this.f100051i = ((int) ((-this.f100045c.ascent()) + this.f100045c.descent())) / 2;
    }

    /* renamed from: a */
    public void m106418a(Canvas canvas) {
        canvas.drawText(String.valueOf(this.f100044b), this.f100043a.centerX() - this.f100050h, this.f100043a.centerY() + this.f100051i, this.f100045c);
    }

    /* renamed from: b */
    public Rect m106419b() {
        return this.f100043a;
    }

    /* renamed from: c */
    public int m106420c() {
        return this.f100048f;
    }

    /* renamed from: d */
    public int m106421d() {
        return this.f100044b;
    }

    /* renamed from: e */
    public int m106422e() {
        return this.f100047e;
    }

    /* renamed from: f */
    public int m106423f() {
        return this.f100046d;
    }

    /* renamed from: g */
    public boolean m106424g(int x11, int y11) {
        return this.f100043a.contains(x11, y11);
    }

    /* renamed from: h */
    public boolean m106425h() {
        return this.f100049g;
    }

    /* renamed from: i */
    public void m106426i(boolean bold) {
        if (bold) {
            this.f100045c.setFakeBoldText(true);
        } else {
            this.f100045c.setFakeBoldText(false);
        }
    }

    /* renamed from: j */
    public void m106427j(int color) {
        this.f100048f = color;
        this.f100045c.setColor(color);
    }

    /* renamed from: k */
    public void m106428k(boolean isSelected) {
        this.f100049g = isSelected;
    }

    /* renamed from: l */
    public void m106429l(int color) {
        this.f100045c.setColor(color);
    }

    /* renamed from: m */
    public void m106430m(int mMonth) {
        this.f100047e = mMonth;
    }

    /* renamed from: n */
    public void m106431n(int mYear) {
        this.f100046d = mYear;
    }

    public String toString() {
        return String.valueOf(this.f100044b) + "(" + this.f100043a.toString() + ")";
    }

    public C26045b(int year, int month, int dayOfMon, Rect rect, float textSize) {
        this(year, month, dayOfMon, rect, textSize, false);
    }
}
