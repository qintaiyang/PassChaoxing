package t70;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t70.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C40224c extends PopupWindow {

    /* renamed from: c */
    public static final String f146530c = "PopupView";

    /* renamed from: d */
    public static final int f146531d = 0;

    /* renamed from: e */
    public static final int f146532e = 1;

    /* renamed from: f */
    public static final int f146533f = 2;

    /* renamed from: g */
    public static final int f146534g = 3;

    /* renamed from: a */
    public int f146535a;

    /* renamed from: b */
    public Context f146536b;

    /* renamed from: g */
    public int[] m163430g(View view, Rect rect, Point point) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        if (point.x < 0 || point.y < 0) {
            point.set(view.getWidth() >> 1, view.getHeight() >> 1);
        }
        if (!rect.isEmpty() && rect.contains(point.x + iArr[0], point.y + iArr[1])) {
            return iArr;
        }
        view.getWindowVisibleDisplayFrame(rect);
        return iArr;
    }

    /* renamed from: j */
    public void m163433j(View view) {
        mo155243m(view, null, null);
    }

    /* renamed from: k */
    public void m163434k(View view, Point point) {
        mo155243m(view, null, point);
    }

    /* renamed from: l */
    public void m163435l(View view, Rect rect) {
        mo155243m(view, rect, null);
    }

    /* renamed from: d */
    public Context m163427d() {
        return this.f146536b;
    }

    /* renamed from: e */
    public final Point m163428e(Rect rect, Rect rect2, int i11, int i12) {
        Rect rect3 = new Rect(rect2);
        rect3.offset(i11 - rect3.centerX(), i12 - rect3.centerY());
        if (!rect.contains(rect3)) {
            int i13 = rect3.bottom;
            int i14 = rect.bottom;
            int i15 = i13 > i14 ? i14 - i13 : 0;
            int i16 = rect3.top;
            int i17 = rect.top;
            if (i16 < i17) {
                i15 = i17 - i16;
            }
            int i18 = rect3.right;
            int i19 = rect.right;
            int i21 = i18 > i19 ? i19 - i18 : 0;
            int i22 = rect3.left;
            int i23 = rect.left;
            if (i22 < i23) {
                i21 = i23 - i22;
            }
            rect3.offset(i21, i15);
        }
        return new Point(rect3.left - rect2.left, rect3.top - rect2.top);
    }

    /* renamed from: h */
    public void m163431h(int i11) {
        this.f146535a = i11;
    }

    /* renamed from: i */
    public void m163432i(int... iArr) {
        if (iArr != null) {
            this.f146535a = 0;
            for (int i11 = 0; i11 < iArr.length; i11++) {
                this.f146535a |= iArr[i11] << (i11 << 1);
            }
        }
    }

    /* renamed from: m */
    public void mo155243m(View view, Rect rect, Point point) {
        Point point2 = point == null ? new Point(-1, -1) : point;
        Rect rect2 = rect == null ? new Rect() : rect;
        int[] iArrM163430g = m163430g(view, rect2, point2);
        int i11 = iArrM163430g[0];
        int i12 = 1;
        int i13 = iArrM163430g[1];
        int width = view.getWidth();
        int height = view.getHeight();
        int iM163426c = m163426c();
        int iM163425b = m163425b();
        int i14 = i13 + height;
        Point pointM163428e = m163428e(rect2, new Rect(i11, i14, iM163426c + i11, iM163425b + i13 + height), point2.x + i11, point2.y + i13);
        int i15 = this.f146535a;
        while (true) {
            int i16 = i15 & 3;
            if (i16 != 0) {
                if (i16 != i12) {
                    if (i16 != 2) {
                        if (i16 == 3 && i14 + iM163425b < rect2.bottom) {
                            mo155244n(view, point2, pointM163428e.x, 0);
                            return;
                        }
                    } else if (i11 + width + iM163426c < rect2.right) {
                        mo155246p(view, point2, width, pointM163428e.y);
                        return;
                    }
                } else if (i11 - iM163426c > rect2.left) {
                    mo155245o(view, point2, -iM163426c, pointM163428e.y);
                    return;
                }
            } else if (i13 - iM163425b > rect2.top) {
                mo155247q(view, point2, pointM163428e.x, (-height) - iM163425b);
                return;
            }
            if (i15 <= 0 || (i15 = i15 >> 2) < 0) {
                return;
            } else {
                i12 = 1;
            }
        }
    }

    public C40224c(Context context) {
        super(context);
        this.f146535a = InterfaceC32369r.f125151J0;
        this.f146536b = context;
        setWidth(-2);
        setHeight(-2);
        setBackgroundDrawable(new ColorDrawable(0));
        setFocusable(true);
        setOutsideTouchable(true);
    }

    /* renamed from: b */
    public int m163425b() {
        return getContentView().getMeasuredHeight();
    }

    /* renamed from: c */
    public int m163426c() {
        return getContentView().getMeasuredWidth();
    }

    /* renamed from: f */
    public void m163429f() {
        if (getContentView() != null) {
            getContentView().measure(0, 0);
        }
    }

    /* renamed from: n */
    public void mo155244n(View view, Point point, int i11, int i12) {
        showAsDropDown(view, i11, i12);
    }

    /* renamed from: o */
    public void mo155245o(View view, Point point, int i11, int i12) {
        showAsDropDown(view, i11, i12);
    }

    /* renamed from: p */
    public void mo155246p(View view, Point point, int i11, int i12) {
        showAsDropDown(view, i11, i12);
    }

    /* renamed from: q */
    public void mo155247q(View view, Point point, int i11, int i12) {
        showAsDropDown(view, i11, i12);
    }
}
