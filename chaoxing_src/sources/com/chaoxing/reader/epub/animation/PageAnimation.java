package com.chaoxing.reader.epub.animation;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class PageAnimation {

    /* renamed from: a */
    public View f87875a;

    /* renamed from: b */
    public Scroller f87876b;

    /* renamed from: c */
    public InterfaceC23613a f87877c;

    /* renamed from: d */
    public Direction f87878d;

    /* renamed from: e */
    public boolean f87879e;

    /* renamed from: f */
    public int f87880f;

    /* renamed from: g */
    public int f87881g;

    /* renamed from: h */
    public int f87882h;

    /* renamed from: i */
    public int f87883i;

    /* renamed from: j */
    public int f87884j;

    /* renamed from: k */
    public int f87885k;

    /* renamed from: l */
    public float f87886l;

    /* renamed from: m */
    public float f87887m;

    /* renamed from: n */
    public float f87888n;

    /* renamed from: o */
    public float f87889o;

    /* renamed from: p */
    public float f87890p;

    /* renamed from: q */
    public float f87891q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.animation.PageAnimation$a */
    public interface InterfaceC23613a {
        /* renamed from: a */
        boolean mo95384a();

        /* renamed from: b */
        void mo95385b();

        boolean hasNext();
    }

    public PageAnimation(int w11, int h11, View view, InterfaceC23613a listener) {
        this(w11, h11, 0, 0, view, listener);
    }

    /* renamed from: a */
    public abstract void mo95372a();

    /* renamed from: b */
    public void m95373b() {
        this.f87875a = null;
    }

    /* renamed from: c */
    public abstract void mo95374c(Canvas canvas);

    /* renamed from: e */
    public abstract Bitmap mo95376e();

    /* renamed from: g */
    public abstract boolean mo95378g(MotionEvent event);

    /* renamed from: h */
    public abstract void mo95379h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Direction {
        NONE(true),
        NEXT(true),
        PRE(true),
        UP(false),
        DOWN(false);

        public final boolean isHorizontal;

        Direction(boolean isHorizontal) {
            this.isHorizontal = isHorizontal;
        }
    }

    public PageAnimation(int w11, int h11, int marginWidth, int marginHeight, View view, InterfaceC23613a listener) {
        this.f87878d = Direction.NEXT;
        this.f87879e = false;
        this.f87880f = w11;
        this.f87881g = h11;
        this.f87882h = marginWidth;
        this.f87883i = marginHeight;
        this.f87884j = w11 - (marginWidth * 2);
        this.f87885k = h11 - (marginHeight * 2);
        this.f87875a = view;
        this.f87877c = listener;
        this.f87876b = new Scroller(this.f87875a.getContext(), new LinearInterpolator());
    }

    /* renamed from: d */
    public Direction m95375d() {
        return this.f87878d;
    }

    /* renamed from: f */
    public boolean m95377f() {
        return this.f87879e;
    }

    /* renamed from: i */
    public void mo95380i(Direction direction) {
        this.f87878d = direction;
    }

    /* renamed from: j */
    public void mo95381j(float x11, float y11) {
        this.f87886l = x11;
        this.f87887m = y11;
        this.f87890p = x11;
        this.f87891q = y11;
    }

    /* renamed from: k */
    public void mo95382k(float x11, float y11) {
        this.f87890p = this.f87888n;
        this.f87891q = this.f87889o;
        this.f87888n = x11;
        this.f87889o = y11;
    }

    /* renamed from: l */
    public void mo95383l() {
        if (this.f87879e) {
            return;
        }
        this.f87879e = true;
    }
}
