package com.chaoxing.reader.epub.animation;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.chaoxing.reader.epub.animation.PageAnimation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.animation.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC23615b extends PageAnimation {

    /* renamed from: r */
    public Bitmap f87898r;

    /* renamed from: s */
    public Bitmap f87899s;

    /* renamed from: t */
    public boolean f87900t;

    /* renamed from: u */
    public int f87901u;

    /* renamed from: v */
    public int f87902v;

    /* renamed from: w */
    public boolean f87903w;

    /* renamed from: x */
    public boolean f87904x;

    /* renamed from: y */
    public boolean f87905y;

    public AbstractC23615b(int w11, int h11, View view, PageAnimation.InterfaceC23613a listener) {
        this(w11, h11, 0, 0, view, listener);
    }

    /* renamed from: n */
    public abstract void mo95386n(Canvas canvas);

    /* renamed from: o */
    public abstract void mo95387o(Canvas canvas);

    public AbstractC23615b(int w11, int h11, int marginWidth, int marginHeight, View view, PageAnimation.InterfaceC23613a listener) {
        super(w11, h11, marginWidth, marginHeight, view, listener);
        this.f87900t = false;
        this.f87901u = 0;
        this.f87902v = 0;
        this.f87903w = true;
        this.f87904x = true;
        this.f87905y = false;
        int i11 = this.f87884j;
        int i12 = this.f87885k;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.f87898r = Bitmap.createBitmap(i11, i12, config);
        this.f87899s = Bitmap.createBitmap(this.f87884j, this.f87885k, config);
    }

    @Override // com.chaoxing.reader.epub.animation.PageAnimation
    /* renamed from: a */
    public void mo95372a() {
        if (this.f87876b.isFinished()) {
            return;
        }
        this.f87876b.abortAnimation();
        this.f87879e = false;
        mo95382k(this.f87876b.getFinalX(), this.f87876b.getFinalY());
        this.f87875a.postInvalidate();
    }

    @Override // com.chaoxing.reader.epub.animation.PageAnimation
    /* renamed from: c */
    public void mo95374c(Canvas canvas) {
        if (this.f87879e) {
            mo95386n(canvas);
            return;
        }
        if (this.f87900t) {
            this.f87899s = this.f87898r.copy(Bitmap.Config.ARGB_8888, true);
        }
        mo95387o(canvas);
    }

    @Override // com.chaoxing.reader.epub.animation.PageAnimation
    /* renamed from: e */
    public Bitmap mo95376e() {
        return this.f87899s;
    }

    @Override // com.chaoxing.reader.epub.animation.PageAnimation
    /* renamed from: h */
    public void mo95379h() {
        if (this.f87876b.computeScrollOffset()) {
            int currX = this.f87876b.getCurrX();
            int currY = this.f87876b.getCurrY();
            mo95382k(currX, currY);
            if (this.f87876b.getFinalX() == currX && this.f87876b.getFinalY() == currY) {
                this.f87879e = false;
            }
            this.f87875a.postInvalidate();
        }
    }

    /* renamed from: m */
    public void m95390m() {
        Bitmap bitmap = this.f87898r;
        this.f87898r = this.f87899s;
        this.f87899s = bitmap;
    }

    @Override // com.chaoxing.reader.epub.animation.PageAnimation
    /* renamed from: g */
    public boolean mo95378g(MotionEvent event) {
        boolean z11;
        int x11 = (int) event.getX();
        int y11 = (int) event.getY();
        float f11 = x11;
        float f12 = y11;
        mo95382k(f11, f12);
        int action = event.getAction();
        boolean z12 = false;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int scaledTouchSlop = ViewConfiguration.get(this.f87875a.getContext()).getScaledTouchSlop();
                    if (!this.f87903w) {
                        float f13 = scaledTouchSlop;
                        if (Math.abs(this.f87886l - f11) <= f13 && Math.abs(this.f87887m - f12) <= f13) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        this.f87903w = z11;
                    }
                    if (this.f87903w) {
                        int i11 = this.f87901u;
                        if (i11 == 0 && this.f87902v == 0) {
                            if (f11 - this.f87886l > 0.0f) {
                                this.f87904x = false;
                                boolean zMo95384a = this.f87877c.mo95384a();
                                mo95380i(PageAnimation.Direction.PRE);
                                if (!zMo95384a) {
                                    this.f87905y = true;
                                    return true;
                                }
                            } else {
                                this.f87904x = true;
                                boolean zHasNext = this.f87877c.hasNext();
                                mo95380i(PageAnimation.Direction.NEXT);
                                if (!zHasNext) {
                                    this.f87905y = true;
                                    return true;
                                }
                            }
                        } else if (this.f87904x) {
                            if (x11 - i11 > 0) {
                                z12 = true;
                            }
                            this.f87900t = z12;
                        } else {
                            if (x11 - i11 < 0) {
                                z12 = true;
                            }
                            this.f87900t = z12;
                        }
                        this.f87901u = x11;
                        this.f87902v = y11;
                        this.f87879e = true;
                        this.f87875a.invalidate();
                    }
                }
            } else {
                if (!this.f87903w) {
                    if (x11 >= this.f87880f / 2) {
                        z12 = true;
                    }
                    this.f87904x = z12;
                    if (z12) {
                        boolean zHasNext2 = this.f87877c.hasNext();
                        mo95380i(PageAnimation.Direction.NEXT);
                        if (!zHasNext2) {
                            return true;
                        }
                    } else {
                        boolean zMo95384a2 = this.f87877c.mo95384a();
                        mo95380i(PageAnimation.Direction.PRE);
                        if (!zMo95384a2) {
                            return true;
                        }
                    }
                }
                if (this.f87900t) {
                    this.f87877c.mo95385b();
                }
                if (!this.f87905y) {
                    mo95383l();
                    this.f87875a.invalidate();
                }
            }
        } else {
            this.f87901u = 0;
            this.f87902v = 0;
            this.f87903w = false;
            this.f87905y = false;
            this.f87904x = false;
            this.f87879e = false;
            this.f87900t = false;
            mo95381j(f11, f12);
            mo95372a();
        }
        return true;
    }
}
