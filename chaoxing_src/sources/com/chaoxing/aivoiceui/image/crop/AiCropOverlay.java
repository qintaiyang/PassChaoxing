package com.chaoxing.aivoiceui.image.crop;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.C5659d;
import p507d7.C32422i;
import p538e7.C32735a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCropOverlay extends View {

    /* renamed from: A */
    public float f17603A;

    /* renamed from: B */
    public boolean f17604B;

    /* renamed from: C */
    @ColorInt
    public int f17605C;

    /* renamed from: D */
    public int f17606D;

    /* renamed from: E */
    public int f17607E;

    /* renamed from: F */
    public int f17608F;

    /* renamed from: G */
    public boolean f17609G;

    /* renamed from: H */
    public boolean f17610H;

    /* renamed from: I */
    public final C32422i f17611I;

    /* renamed from: a */
    public final int f17612a;

    /* renamed from: b */
    public final int f17613b;

    /* renamed from: c */
    public final int f17614c;

    /* renamed from: d */
    public final int f17615d;

    /* renamed from: e */
    public final int f17616e;

    /* renamed from: f */
    public final int f17617f;

    /* renamed from: g */
    public final int f17618g;

    /* renamed from: h */
    public final int f17619h;

    /* renamed from: i */
    public final int f17620i;

    /* renamed from: j */
    public final int f17621j;

    /* renamed from: k */
    public final int f17622k;

    /* renamed from: l */
    public final int f17623l;

    /* renamed from: m */
    public final int f17624m;

    /* renamed from: n */
    public final int f17625n;

    /* renamed from: o */
    public float f17626o;

    /* renamed from: p */
    public float f17627p;

    /* renamed from: q */
    public int f17628q;

    /* renamed from: r */
    public int f17629r;

    /* renamed from: s */
    public final Path f17630s;

    /* renamed from: t */
    public final Rect f17631t;

    /* renamed from: u */
    public final Rect f17632u;

    /* renamed from: v */
    public final C32735a f17633v;

    /* renamed from: w */
    public final int f17634w;

    /* renamed from: x */
    public int f17635x;

    /* renamed from: y */
    public int f17636y;

    /* renamed from: z */
    public int f17637z;

    public AiCropOverlay(Context context) {
        this(context, null);
    }

    public AiCropOverlay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final Size m20447a(Size size) {
        int iMin;
        int height;
        int width;
        int i11;
        int i12 = this.f17608F;
        if (i12 == 90 || i12 == 270) {
            iMin = Math.min(size.getWidth(), this.f17637z);
            int height2 = size.getHeight();
            int i13 = this.f17635x * 4;
            height = size.getHeight();
            if (height2 > i13) {
                height -= this.f17635x * 2;
            }
        } else {
            if (getWidth() - size.getWidth() < this.f17635x * 2) {
                width = size.getWidth();
                i11 = this.f17635x * 2;
            } else if (size.getWidth() > this.f17635x * 4) {
                width = size.getWidth();
                i11 = this.f17635x;
            } else {
                iMin = size.getWidth();
                height = Math.min(size.getHeight(), this.f17637z);
            }
            iMin = width - i11;
            height = Math.min(size.getHeight(), this.f17637z);
        }
        return new Size(iMin, height);
    }

    /* renamed from: b */
    public final Size m20448b(int i11, int i12) {
        if (i11 > 0 && i12 > 0) {
            float f11 = i11;
            float f12 = i12;
            if ((f11 * 1.0f) / f12 != (getWidth() * 1.0f) / getHeight()) {
                float width = (getWidth() * 1.0f) / f11;
                float height = (getHeight() * 1.0f) / f12;
                int i13 = (int) (f11 * width);
                int i14 = (int) (width * f12);
                if (i14 > getHeight()) {
                    i13 = (int) (f11 * height);
                    i14 = (int) (f12 * height);
                }
                return new Size(i13, i14);
            }
        }
        return new Size(getWidth(), getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        if (r2 < (r5 - r0)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        return (r5 - r0) - r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
    
        if (r2 > (r5 - r0)) goto L21;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m20449c(int i11, int i12) {
        int i13;
        int i14;
        int iM133128g = this.f17633v.m133128g();
        if (i11 != 1) {
            if (i11 != 3) {
                switch (i11) {
                    case 5:
                    case 7:
                        break;
                    case 6:
                    case 8:
                        break;
                    case 9:
                        if (i12 < 0) {
                            int i15 = this.f17632u.left;
                            int i16 = i15 + i12;
                            int i17 = this.f17631t.left;
                            if (i16 < i17) {
                                return i17 - i15;
                            }
                        } else {
                            int i18 = this.f17632u.right;
                            int i19 = i18 + i12;
                            int i21 = this.f17631t.right;
                            if (i19 > i21) {
                                return i21 - i18;
                            }
                        }
                        return i12;
                    default:
                        return 0;
                }
            }
            if (i12 < 0) {
                Rect rect = this.f17632u;
                i13 = rect.right;
                int i22 = i13 + i12;
                i14 = rect.left;
            } else {
                int i23 = this.f17632u.right;
                int i24 = i23 + i12;
                int i25 = this.f17631t.right;
                if (i24 > i25) {
                    return i25 - i23;
                }
            }
            return i12;
        }
        if (i12 < 0) {
            int i26 = this.f17632u.left;
            int i27 = i26 + i12;
            int i28 = this.f17631t.left;
            if (i27 < i28) {
                return i28 - i26;
            }
        } else {
            Rect rect2 = this.f17632u;
            i13 = rect2.left;
            int i29 = i13 + i12;
            i14 = rect2.right;
        }
        return i12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        if (r2 < (r5 - r0)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        return (r5 - r0) - r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0062, code lost:
    
        if (r2 > (r5 - r0)) goto L18;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m20450d(int i11, int i12) {
        int i13;
        int i14;
        int iM133128g = this.f17633v.m133128g();
        switch (i11) {
            case 2:
            case 5:
            case 6:
                if (i12 >= 0) {
                    Rect rect = this.f17632u;
                    i13 = rect.top;
                    int i15 = i13 + i12;
                    i14 = rect.bottom;
                    break;
                } else {
                    int i16 = this.f17632u.top;
                    int i17 = i16 + i12;
                    int i18 = this.f17631t.top;
                    if (i17 < i18) {
                        return i18 - i16;
                    }
                }
                return i12;
            case 3:
            default:
                return 0;
            case 4:
            case 7:
            case 8:
                if (i12 < 0) {
                    Rect rect2 = this.f17632u;
                    i13 = rect2.bottom;
                    int i19 = i13 + i12;
                    i14 = rect2.top;
                    break;
                } else {
                    int i21 = this.f17632u.bottom;
                    int i22 = i21 + i12;
                    int i23 = this.f17631t.bottom;
                    if (i22 > i23) {
                        return i23 - i21;
                    }
                }
                return i12;
            case 9:
                if (i12 < 0) {
                    int i24 = this.f17632u.top;
                    int i25 = i24 + i12;
                    int i26 = this.f17631t.top;
                    if (i25 < i26) {
                        return i26 - i24;
                    }
                } else {
                    int i27 = this.f17632u.bottom;
                    int i28 = i27 + i12;
                    int i29 = this.f17631t.bottom;
                    if (i28 > i29) {
                        return i29 - i27;
                    }
                }
                return i12;
        }
    }

    /* renamed from: e */
    public final int m20451e(int i11, int i12) {
        Rect bounds = this.f17633v.getBounds();
        int iM133128g = this.f17633v.m133128g();
        int iM133127f = this.f17633v.m133127f();
        int i13 = bounds.top;
        if (i13 - iM133127f <= i12 && i12 < i13 + iM133127f) {
            int i14 = bounds.left;
            if (i14 - iM133128g <= i11 && i11 < i14 + iM133128g) {
                return 5;
            }
            int i15 = bounds.right;
            return (i15 - iM133128g > i11 || i11 >= i15 + iM133128g) ? 2 : 6;
        }
        int i16 = bounds.bottom;
        if (i16 - iM133127f <= i12 && i12 < i16 + iM133127f) {
            int i17 = bounds.left;
            if (i17 - iM133128g <= i11 && i11 < i17 + iM133128g) {
                return 7;
            }
            int i18 = bounds.right;
            return (i18 - iM133128g > i11 || i11 >= i18 + iM133128g) ? 4 : 8;
        }
        int i19 = bounds.left;
        if (i19 - iM133128g <= i11 && i11 < i19 + iM133128g) {
            return 1;
        }
        int i21 = bounds.right;
        if (i21 - iM133128g > i11 || i11 >= i21 + iM133128g) {
            return bounds.contains(i11, i12) ? 9 : 10;
        }
        return 3;
    }

    /* renamed from: f */
    public Rect m20452f(float f11) {
        Rect rect = new Rect(this.f17632u);
        Rect rect2 = this.f17631t;
        rect.offset(-rect2.left, -rect2.top);
        rect.left = (int) (rect.left / f11);
        rect.top = (int) (rect.top / f11);
        rect.right = (int) (rect.right / f11);
        rect.bottom = (int) (rect.bottom / f11);
        return rect;
    }

    /* renamed from: g */
    public final void m20453g(MotionEvent motionEvent) {
        int i11 = this.f17628q;
        if (i11 != 3 && i11 == 1) {
            int x11 = (int) (motionEvent.getX() - this.f17626o);
            int y11 = (int) (motionEvent.getY() - this.f17627p);
            this.f17626o = motionEvent.getX();
            this.f17627p = motionEvent.getY();
            if (x11 == 0 && y11 == 0) {
                return;
            }
            int iM20449c = m20449c(this.f17629r, x11);
            int iM20450d = m20450d(this.f17629r, y11);
            switch (this.f17629r) {
                case 1:
                    Rect rect = this.f17632u;
                    rect.set(rect.left + iM20449c, rect.top, rect.right, rect.bottom);
                    break;
                case 2:
                    Rect rect2 = this.f17632u;
                    rect2.set(rect2.left, rect2.top + iM20450d, rect2.right, rect2.bottom);
                    break;
                case 3:
                    Rect rect3 = this.f17632u;
                    rect3.set(rect3.left, rect3.top, rect3.right + iM20449c, rect3.bottom);
                    break;
                case 4:
                    Rect rect4 = this.f17632u;
                    rect4.set(rect4.left, rect4.top, rect4.right, rect4.bottom + iM20450d);
                    break;
                case 5:
                    Rect rect5 = this.f17632u;
                    rect5.set(rect5.left + iM20449c, rect5.top + iM20450d, rect5.right, rect5.bottom);
                    break;
                case 6:
                    Rect rect6 = this.f17632u;
                    rect6.set(rect6.left, rect6.top + iM20450d, rect6.right + iM20449c, rect6.bottom);
                    break;
                case 7:
                    Rect rect7 = this.f17632u;
                    rect7.set(rect7.left + iM20449c, rect7.top, rect7.right, rect7.bottom + iM20450d);
                    break;
                case 8:
                    Rect rect8 = this.f17632u;
                    rect8.set(rect8.left, rect8.top, rect8.right + iM20449c, rect8.bottom + iM20450d);
                    break;
                case 9:
                    if (this.f17610H) {
                        this.f17632u.offset(iM20449c, iM20450d);
                        break;
                    }
                    break;
            }
            this.f17632u.sort();
            invalidate();
        }
    }

    public Rect getCropRect() {
        return this.f17632u;
    }

    /* renamed from: h */
    public final void m20454h() {
        if (this.f17609G) {
            Size sizeM20448b = m20448b(this.f17606D, this.f17607E);
            Size sizeM20447a = m20447a(sizeM20448b);
            int width = (getWidth() - sizeM20447a.getWidth()) / 2;
            int height = (getHeight() - sizeM20447a.getHeight()) / 2;
            this.f17632u.set(width, height, sizeM20447a.getWidth() + width, sizeM20447a.getHeight() + height);
            this.f17631t.left = (getWidth() - sizeM20448b.getWidth()) / 2;
            this.f17631t.top = (getHeight() - sizeM20448b.getHeight()) / 2;
            Rect rect = this.f17631t;
            rect.right = rect.left + sizeM20448b.getWidth();
            Rect rect2 = this.f17631t;
            rect2.bottom = rect2.top + sizeM20448b.getHeight();
            this.f17609G = false;
        }
    }

    /* renamed from: i */
    public void m20455i(int i11, int i12, int i13, int i14, int i15) {
        float f11 = i15;
        this.f17633v.m133132k(f11);
        this.f17606D = i11;
        this.f17607E = i12;
        this.f17635x = i13;
        this.f17637z = i14;
        this.f17603A = f11;
        this.f17609G = true;
        postInvalidate();
    }

    /* renamed from: j */
    public void m20456j(Rect rect, float f11) {
        rect.left = (int) (rect.left * f11);
        rect.top = (int) (rect.top * f11);
        rect.right = (int) (rect.right * f11);
        rect.bottom = (int) (rect.bottom * f11);
        Rect rect2 = this.f17631t;
        rect.offset(rect2.left, rect2.top);
        if (rect.width() < this.f17633v.m133128g() * 2) {
            if (rect.left + (this.f17633v.m133128g() * 2) > this.f17631t.right) {
                rect.left = rect.right - (this.f17633v.m133128g() * 2);
            } else {
                rect.right = rect.left + (this.f17633v.m133128g() * 2);
            }
        }
        if (rect.height() < this.f17633v.m133128g() * 2) {
            if (rect.bottom + (this.f17633v.m133128g() * 2) > this.f17631t.bottom) {
                rect.top = rect.bottom - (this.f17633v.m133128g() * 2);
            } else {
                rect.bottom = rect.top + (this.f17633v.m133128g() * 2);
            }
        }
        this.f17611I.m132067k(this, this.f17632u, rect);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f17604B) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getPointerCount() > 1) {
            int i11 = this.f17628q;
            if (i11 == 1) {
                this.f17628q = 2;
            } else if (i11 == 2) {
                this.f17628q = 3;
            }
        } else {
            int i12 = this.f17628q;
            if (i12 == 2 || i12 == 3) {
                this.f17626o = motionEvent.getX();
                this.f17627p = motionEvent.getY();
            }
            this.f17628q = 1;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f17626o = motionEvent.getX();
            float y11 = motionEvent.getY();
            this.f17627p = y11;
            this.f17629r = m20451e((int) this.f17626o, (int) y11);
            this.f17610H = this.f17632u.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        } else if (action == 1) {
            this.f17629r = 11;
        } else if (action == 2) {
            m20453g(motionEvent);
        }
        return true;
    }

    public void setBgColor(@ColorInt int i11) {
        this.f17605C = i11;
    }

    public void setEnableMove(boolean z11) {
        this.f17604B = z11;
    }

    public void setRotation(int i11) {
        this.f17608F = i11;
        this.f17609G = true;
        postInvalidate();
    }

    public AiCropOverlay(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17612a = 1;
        this.f17613b = 2;
        this.f17614c = 3;
        this.f17615d = 1;
        this.f17616e = 2;
        this.f17617f = 3;
        this.f17618g = 4;
        this.f17619h = 5;
        this.f17620i = 6;
        this.f17621j = 7;
        this.f17622k = 8;
        this.f17623l = 9;
        this.f17624m = 10;
        this.f17625n = 11;
        this.f17626o = 0.0f;
        this.f17627p = 0.0f;
        this.f17628q = 1;
        this.f17629r = 11;
        this.f17630s = new Path();
        this.f17631t = new Rect();
        this.f17632u = new Rect();
        this.f17633v = new C32735a(getContext());
        this.f17605C = -1711276032;
        this.f17609G = true;
        this.f17610H = true;
        this.f17611I = new C32422i();
        this.f17634w = (int) C5659d.m18810a(context, 40.0f);
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        m20454h();
        this.f17633v.setBounds(this.f17632u);
        canvas.save();
        this.f17630s.reset();
        Path path = this.f17630s;
        RectF rectFM133129h = this.f17633v.m133129h(this.f17632u);
        float f11 = this.f17603A;
        path.addRoundRect(rectFM133129h, f11, f11, Path.Direction.CW);
        canvas.clipPath(this.f17630s, Region.Op.DIFFERENCE);
        canvas.drawColor(this.f17605C);
        canvas.restore();
        this.f17633v.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        Rect rect = this.f17631t;
        rect.left = 0;
        rect.top = 0;
        rect.right = getMeasuredWidth();
        this.f17631t.bottom = getMeasuredHeight();
    }
}
