package com.chaoxing.reader;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.chaoxing.core.util.C6778g;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23719g {

    /* renamed from: a */
    public Context f88411a;

    /* renamed from: b */
    public final View f88412b;

    /* renamed from: c */
    public final PopupWindow f88413c;

    /* renamed from: d */
    public View f88414d;

    /* renamed from: e */
    public Drawable f88415e = null;

    /* renamed from: f */
    public final WindowManager f88416f;

    /* renamed from: g */
    public final View f88417g;

    /* renamed from: h */
    public int f88418h;

    /* renamed from: i */
    public int f88419i;

    /* renamed from: j */
    public c f88420j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.g$a */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 4) {
                C23719g.this.f88413c.dismiss();
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.g$b */
    public class b implements PopupWindow.OnDismissListener {
        public b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            c cVar = C23719g.this.f88420j;
            if (cVar != null) {
                cVar.m95844b();
            }
            C23719g.this.m95833h(1.0f);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.g$c */
    public interface c {
        /* renamed from: a */
        void m95843a();

        /* renamed from: b */
        void m95844b();
    }

    /* renamed from: n */
    public void m95839n() {
        m95840o(0, 0);
    }

    /* renamed from: p */
    public void m95841p() {
        m95842q(0, 0);
    }

    /* renamed from: b */
    public void m95827b() {
        this.f88413c.setAnimationStyle(C25727R.anim.slide_out_left);
        this.f88413c.dismiss();
    }

    /* renamed from: d */
    public void m95829d() {
        c cVar = this.f88420j;
        if (cVar != null) {
            cVar.m95843a();
        }
    }

    /* renamed from: e */
    public void m95830e() {
        if (this.f88414d == null) {
            throw new IllegalStateException("setContentView was not called with a view to display.");
        }
        m95829d();
        Drawable drawable = this.f88415e;
        if (drawable == null) {
            this.f88413c.setBackgroundDrawable(new BitmapDrawable());
        } else {
            this.f88413c.setBackgroundDrawable(drawable);
        }
        this.f88413c.setWidth(-2);
        this.f88413c.setHeight(-1);
        this.f88413c.setTouchable(true);
        this.f88413c.setFocusable(true);
        this.f88413c.setOutsideTouchable(true);
        this.f88413c.setContentView(this.f88414d);
    }

    /* renamed from: f */
    public void m95831f(c listerner) {
        this.f88420j = listerner;
    }

    /* renamed from: g */
    public void m95832g(Drawable background) {
        this.f88415e = background;
    }

    /* renamed from: h */
    public final void m95833h(float f11) {
        WindowManager.LayoutParams attributes = ((Activity) this.f88411a).getWindow().getAttributes();
        attributes.alpha = f11;
        ((Activity) this.f88411a).getWindow().setAttributes(attributes);
    }

    /* renamed from: i */
    public void m95834i(int layoutResID) {
        m95835j(((LayoutInflater) this.f88412b.getContext().getSystemService("layout_inflater")).inflate(layoutResID, (ViewGroup) null));
    }

    /* renamed from: j */
    public void m95835j(View root) {
        this.f88414d = root;
        this.f88413c.setContentView(root);
    }

    /* renamed from: k */
    public void m95836k(int md2) {
        this.f88418h = md2;
    }

    /* renamed from: l */
    public void m95837l(int oy2) {
        this.f88419i = oy2;
    }

    /* renamed from: m */
    public void m95838m(PopupWindow.OnDismissListener listener) {
        this.f88413c.setOnDismissListener(listener);
    }

    public C23719g(final View anchor, View av2) {
        this.f88411a = anchor.getContext();
        this.f88412b = anchor;
        this.f88417g = av2;
        PopupWindow popupWindow = new PopupWindow(anchor.getContext());
        this.f88413c = popupWindow;
        popupWindow.setTouchInterceptor(new a());
        popupWindow.setOnDismissListener(new b());
        this.f88416f = (WindowManager) anchor.getContext().getSystemService("window");
        m95828c();
    }

    /* renamed from: o */
    public void m95840o(int xOffset, int yOffset) {
        m95830e();
        this.f88413c.setAnimationStyle(C25727R.style.Animations_PopDownMenu);
        this.f88413c.showAsDropDown(this.f88412b, xOffset, yOffset);
        C6778g.m24682d().m24684b(this.f88413c);
    }

    /* renamed from: q */
    public void m95842q(int xOffset, int yOffset) {
        m95830e();
        this.f88413c.setAnimationStyle(C25727R.style.Animations_PopUpMenu_Center);
        int[] iArr = new int[2];
        this.f88412b.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        Rect rect = new Rect(i11, iArr[1], this.f88412b.getWidth() + i11, iArr[1] + this.f88412b.getHeight());
        this.f88414d.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f88414d.measure(-2, -2);
        int measuredWidth = this.f88414d.getMeasuredWidth();
        int measuredHeight = this.f88414d.getMeasuredHeight();
        int width = ((this.f88416f.getDefaultDisplay().getWidth() - measuredWidth) / 2) + xOffset;
        int i12 = (rect.top - measuredHeight) + yOffset;
        if (measuredHeight > this.f88412b.getTop()) {
            i12 = rect.bottom + yOffset;
            this.f88413c.setAnimationStyle(C25727R.style.Animations_PopDownMenu_Center);
        }
        this.f88413c.showAtLocation(this.f88412b, 0, width, i12);
        C6778g.m24682d().m24684b(this.f88413c);
    }

    /* renamed from: c */
    public void m95828c() {
    }
}
