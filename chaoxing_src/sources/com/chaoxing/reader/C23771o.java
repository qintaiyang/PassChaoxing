package com.chaoxing.reader;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6514d;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23771o {

    /* renamed from: j */
    public static final int f89046j = 0;

    /* renamed from: k */
    public static final int f89047k = 1;

    /* renamed from: l */
    public static final int f89048l = 2;

    /* renamed from: m */
    public static final int f89049m = 3;

    /* renamed from: a */
    public final View f89050a;

    /* renamed from: b */
    public final ImageView[] f89051b;

    /* renamed from: c */
    public final LayoutInflater f89052c;

    /* renamed from: d */
    public final RelativeLayout f89053d;

    /* renamed from: e */
    public View f89054e;

    /* renamed from: f */
    public final WindowManager f89055f;

    /* renamed from: g */
    public LinearLayout f89056g;

    /* renamed from: h */
    public final Context f89057h;

    /* renamed from: i */
    public boolean f89058i;

    /* renamed from: c */
    public void m96314c(int resId) {
        int i11 = 0;
        while (true) {
            ImageView[] imageViewArr = this.f89051b;
            if (i11 >= imageViewArr.length) {
                return;
            }
            imageViewArr[i11].setImageResource(resId);
            if (resId == C25727R.drawable.read_popup_arrow_down_white) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f89051b[i11].getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f89056g.getLayoutParams();
                if (i11 == 0) {
                    marginLayoutParams2.topMargin = (int) (marginLayoutParams2.topMargin + (C6514d.m23592a(this.f89057h, 2.0f) - 1.0f));
                } else if (i11 == 1) {
                    marginLayoutParams.topMargin = (int) (marginLayoutParams.topMargin + C6514d.m23592a(this.f89057h, 4.0f) + 1.0f);
                }
            }
            i11++;
        }
    }

    /* renamed from: h */
    public final void m96319h(int whichArrow, int requestedX, int rootWidth) {
        int i11 = 0;
        while (true) {
            ImageView[] imageViewArr = this.f89051b;
            if (i11 >= imageViewArr.length) {
                return;
            }
            if (i11 == whichArrow) {
                imageViewArr[i11].setVisibility(0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f89051b[i11].getLayoutParams();
                int measuredWidth = this.f89051b[i11].getMeasuredWidth();
                int i12 = measuredWidth / 2;
                int i13 = requestedX - i12;
                if (i13 < measuredWidth) {
                    marginLayoutParams.leftMargin = measuredWidth;
                } else if (requestedX + measuredWidth + i12 > rootWidth) {
                    marginLayoutParams.leftMargin = (rootWidth - (measuredWidth << 1)) - 5;
                } else {
                    marginLayoutParams.leftMargin = i13;
                }
            } else {
                imageViewArr[i11].setVisibility(4);
            }
            i11++;
        }
    }

    /* renamed from: i */
    public void m96320i(View anchor) {
        int[] iArr = new int[2];
        anchor.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        Rect rect = new Rect(i11, iArr[1], anchor.getWidth() + i11, iArr[1] + anchor.getHeight());
        this.f89050a.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.f89050a.measure(-2, -2);
        int measuredHeight = this.f89050a.getMeasuredHeight();
        int measuredWidth = this.f89050a.getMeasuredWidth();
        int measuredWidth2 = this.f89053d.getMeasuredWidth();
        if (measuredWidth > measuredWidth2) {
            measuredWidth = measuredWidth2;
        }
        int i12 = this.f89057h.getResources().getDisplayMetrics().widthPixels;
        int iCenterX = rect.centerX();
        int i13 = measuredWidth / 2;
        int i14 = iCenterX - i13;
        if (i14 < 0) {
            i14 = 0;
        } else if (iCenterX + i13 > i12) {
            i14 = i12 - measuredWidth;
        }
        int i15 = rect.top;
        int i16 = rect.bottom;
        int i17 = i15 > measuredHeight ? 1 : 0;
        if (i17 != 0) {
            i16 = measuredHeight > i15 ? 15 : i15 - measuredHeight;
        }
        m96319h(i17, rect.centerX() - i14, measuredWidth);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f89050a.getLayoutParams();
        marginLayoutParams.leftMargin = i14;
        marginLayoutParams.topMargin = i16;
    }

    /* renamed from: a */
    public void m96312a() {
        View view = this.f89054e;
        if (view != null) {
            this.f89056g.removeView(view);
        }
        this.f89053d.removeView(this.f89050a);
        m96317f(false);
    }

    /* renamed from: b */
    public boolean m96313b() {
        return this.f89058i;
    }

    /* renamed from: d */
    public void m96315d(int resId) {
        this.f89056g.setBackgroundResource(resId);
    }

    /* renamed from: e */
    public void m96316e(View contentView) {
        View view = this.f89054e;
        if (view != null) {
            this.f89056g.removeView(view);
        }
        this.f89054e = contentView;
        this.f89056g.addView(contentView);
    }

    /* renamed from: f */
    public final void m96317f(boolean isShowing) {
        this.f89058i = isShowing;
    }

    public C23771o(RelativeLayout parentView, View contentView) {
        Context context = contentView.getContext();
        this.f89057h = context;
        this.f89053d = parentView;
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f89052c = layoutInflater;
        this.f89055f = (WindowManager) context.getSystemService("window");
        ViewGroup viewGroup = (ViewGroup) layoutInflater.inflate(C25727R.layout.popup_view_with_triangle, (ViewGroup) null);
        this.f89050a = viewGroup;
        this.f89056g = (LinearLayout) viewGroup.findViewById(C25727R.id.popup_content);
        this.f89051b = new ImageView[]{(ImageView) viewGroup.findViewById(C25727R.id.popup_arrow_up), (ImageView) viewGroup.findViewById(C25727R.id.popup_arrow_down), (ImageView) viewGroup.findViewById(C25727R.id.popup_arrow_left), (ImageView) viewGroup.findViewById(C25727R.id.popup_arrow_right)};
        m96316e(contentView);
        m96317f(false);
    }

    /* renamed from: g */
    public void m96318g(View anchor) {
        m96320i(anchor);
        this.f89053d.addView(this.f89050a);
        m96317f(true);
    }
}
