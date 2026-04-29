package com.chaoxing.reader.pdz.booknote.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.internal.view.SupportMenu;
import p1095xq.AbstractC41454a;
import p1095xq.C41455b;
import p1095xq.C41456c;
import p1095xq.C41457d;
import p1131yq.C41756c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteSubView extends View {

    /* renamed from: a */
    public boolean f89229a;

    /* renamed from: b */
    public int f89230b;

    /* renamed from: c */
    public int f89231c;

    /* renamed from: d */
    public AbstractC41454a f89232d;

    /* renamed from: e */
    public C41756c f89233e;

    /* renamed from: f */
    public Paint f89234f;

    /* renamed from: g */
    public Rect f89235g;

    /* renamed from: b */
    public NoteSubView m96524b(int height) {
        this.f89231c = height;
        return this;
    }

    /* renamed from: c */
    public NoteSubView m96525c(int with) {
        this.f89230b = with;
        return this;
    }

    /* renamed from: d */
    public NoteSubView m96526d() {
        float f11;
        float f12;
        RectF bounds = this.f89232d.getBounds();
        float fM168857a = this.f89233e.m168857a();
        float f13 = bounds.right;
        float f14 = bounds.left;
        float size = (f13 - f14) * fM168857a;
        float f15 = bounds.bottom;
        float f16 = bounds.top;
        float size2 = (f15 - f16) * fM168857a;
        C41756c c41756c = this.f89233e;
        float f17 = c41756c.f151398a;
        float f18 = (f14 * fM168857a) + f17;
        float f19 = c41756c.f151399b;
        float f21 = (f16 * fM168857a) + f19;
        if (f18 < f17) {
            f11 = f18 - f17;
            f18 -= f11;
        } else {
            int i11 = this.f89230b;
            if (f18 > ((i11 * fM168857a) + f17) - size) {
                f17 = (f17 + (i11 * fM168857a)) - size;
                f11 = f18 - f17;
                f18 -= f11;
            } else {
                f11 = 0.0f;
            }
        }
        if (f21 < f19) {
            f12 = f21 - f19;
            f21 -= f12;
        } else {
            int i12 = this.f89231c;
            if (f21 > ((i12 * fM168857a) + f19) - size2) {
                f19 = (f19 + (i12 * fM168857a)) - size2;
                f12 = f21 - f19;
                f21 -= f12;
            } else {
                f12 = 0.0f;
            }
        }
        if (f11 != 0.0f || f12 != 0.0f) {
            this.f89232d.mo167819n(f11, f12);
        }
        AbstractC41454a abstractC41454a = this.f89232d;
        if ((abstractC41454a instanceof C41456c) || (abstractC41454a instanceof C41457d)) {
            if (size > 0.0f) {
                size2 = abstractC41454a.mo167812t().getSize() * fM168857a;
            } else {
                size = abstractC41454a.mo167812t().getSize() * fM168857a;
            }
        } else if (abstractC41454a instanceof C41455b) {
            size += abstractC41454a.mo167812t().getSize() * fM168857a;
            size2 += this.f89232d.mo167812t().getSize() * fM168857a;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        }
        layoutParams.width = (int) size;
        layoutParams.height = (int) size2;
        layoutParams.leftMargin = (int) f18;
        layoutParams.topMargin = (int) f21;
        this.f89235g = new Rect(0, 0, layoutParams.width, layoutParams.height);
        setLayoutParams(layoutParams);
        return this;
    }

    /* renamed from: e */
    public NoteSubView m96527e(AbstractC41454a note) {
        this.f89232d = note;
        return this;
    }

    /* renamed from: f */
    public NoteSubView m96528f(C41756c noteParams) {
        this.f89233e = noteParams;
        return this;
    }

    public AbstractC41454a getNote() {
        return this.f89232d;
    }

    public C41756c getNoteParams() {
        return this.f89233e;
    }

    public NoteSubView(Context context) {
        super(context);
        this.f89229a = false;
        Paint paint = new Paint();
        this.f89234f = paint;
        paint.setAntiAlias(true);
        this.f89234f.setStyle(Paint.Style.STROKE);
        this.f89234f.setColor(SupportMenu.CATEGORY_MASK);
        this.f89234f.setStrokeWidth(1.0f);
    }

    /* renamed from: a */
    public void m96523a() {
        m96526d();
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        if (this.f89229a) {
            canvas.drawRect(this.f89235g, this.f89234f);
        }
        float fM168857a = this.f89233e.m168857a();
        AbstractC41454a abstractC41454a = this.f89232d;
        if (!(abstractC41454a instanceof C41457d) && !(abstractC41454a instanceof C41456c) && !(abstractC41454a instanceof C41455b)) {
            canvas.translate((-abstractC41454a.getBounds().left) * fM168857a, (-this.f89232d.getBounds().top) * fM168857a);
        } else {
            canvas.translate(((-abstractC41454a.getBounds().left) * fM168857a) + ((this.f89232d.mo167812t().getSize() * fM168857a) / 2.0f), ((-this.f89232d.getBounds().top) * fM168857a) + ((this.f89232d.mo167812t().getSize() * fM168857a) / 2.0f));
        }
        canvas.scale(fM168857a, fM168857a);
        AbstractC41454a abstractC41454a2 = this.f89232d;
        if (abstractC41454a2 != null) {
            abstractC41454a2.draw(canvas);
        }
        canvas.restore();
    }
}
