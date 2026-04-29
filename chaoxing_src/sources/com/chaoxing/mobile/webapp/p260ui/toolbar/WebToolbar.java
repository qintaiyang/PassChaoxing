package com.chaoxing.mobile.webapp.p260ui.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebToolbar extends CToolbar {

    /* renamed from: B */
    public LinearLayout f86162B;

    /* renamed from: C */
    public WebActionView f86163C;

    /* renamed from: D */
    public ImageView f86164D;

    /* renamed from: E */
    public WebActionView f86165E;

    /* renamed from: F */
    public LinearLayout f86166F;

    /* renamed from: G */
    public WebActionView f86167G;

    /* renamed from: H */
    public WebActionView f86168H;

    /* renamed from: I */
    public WebActionView f86169I;

    /* renamed from: J */
    public View f86170J;

    /* renamed from: K */
    public LinearLayout f86171K;

    /* renamed from: L */
    public boolean f86172L;

    /* renamed from: M */
    public InterfaceC23362a f86173M;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.toolbar.WebToolbar$a */
    public interface InterfaceC23362a {
        /* renamed from: a */
        void mo93648a(boolean isVisible);
    }

    public WebToolbar(Context context) {
        this(context, null);
    }

    public WebToolbar(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public LinearLayout getCustomTitleLayout() {
        return this.f86171K;
    }

    public View getCustomTitleView() {
        return this.f86170J;
    }

    @Override // com.chaoxing.library.widget.CToolbar
    public LinearLayout getLeftActionLayout() {
        return this.f86162B;
    }

    public WebActionView getLeftWebAction() {
        return this.f86163C;
    }

    public WebActionView getLeftWebAction2() {
        return this.f86165E;
    }

    public ImageView getLeftWebClose() {
        return this.f86164D;
    }

    @Override // com.chaoxing.library.widget.CToolbar
    public LinearLayout getRightActionLayout() {
        return this.f86166F;
    }

    public WebActionView getRightWebAction() {
        return this.f86167G;
    }

    public WebActionView getRightWebAction2() {
        return this.f86168H;
    }

    public WebActionView getRightWebAction3() {
        return this.f86169I;
    }

    /* renamed from: h */
    public final void m93644h() {
        this.f86171K = new LinearLayout(getContext());
        this.f86171K.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f86171K.setGravity(17);
        this.f86171K.setOrientation(0);
        getTitleLayoutParent().addView(this.f86171K);
    }

    /* renamed from: j */
    public void m93646j() {
        try {
            if (this.f86172L && getRightActionLayout() != null) {
                int childCount = getRightActionLayout().getChildCount();
                boolean z11 = false;
                for (int i11 = 0; i11 < childCount; i11++) {
                    z11 = z11 || getRightActionLayout().getChildAt(i11).getVisibility() == 0;
                }
                if (!z11 && getRightActionLayoutParent().getVisibility() == 0) {
                    getRightActionLayoutParent().setVisibility(8);
                    InterfaceC23362a interfaceC23362a = this.f86173M;
                    if (interfaceC23362a != null) {
                        interfaceC23362a.mo93648a(false);
                        return;
                    }
                    return;
                }
                if (z11 && getRightActionLayoutParent().getVisibility() == 8) {
                    getRightActionLayoutParent().setVisibility(0);
                    InterfaceC23362a interfaceC23362a2 = this.f86173M;
                    if (interfaceC23362a2 != null) {
                        interfaceC23362a2.mo93648a(true);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public void setLayoutLinear(boolean layoutLinear) {
        this.f86172L = layoutLinear;
    }

    public void setOnChildLayoutStateListener(InterfaceC23362a onChildLayoutStateListener) {
        this.f86173M = onChildLayoutStateListener;
    }

    public WebToolbar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m93642f();
        m93643g();
        m93644h();
        getTitleLayoutParent().setDisplayedChild(0);
    }

    /* renamed from: f */
    public final void m93642f() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_web_toolbar_left, (ViewGroup) getLeftActionLayoutParent(), false);
        this.f86162B = (LinearLayout) viewInflate.findViewById(C8207R.id.ll_web_toolbar_left);
        WebActionView webActionView = (WebActionView) viewInflate.findViewById(C8207R.id.web_toolbar_left_action);
        this.f86163C = webActionView;
        webActionView.m93638e().setContentDescription(getResources().getString(C25727R.string.accessibility_back_content_description));
        this.f86163C.m93638e().setFocusable(true);
        this.f86164D = (ImageView) viewInflate.findViewById(C8207R.id.web_toolbar_close);
        WebActionView webActionView2 = (WebActionView) viewInflate.findViewById(C8207R.id.web_toolbar_left_action2);
        this.f86165E = webActionView2;
        webActionView2.m93638e().setContentDescription(getResources().getString(C25727R.string.accessibility_back_content_description));
        this.f86165E.m93638e().setFocusable(true);
        getLeftActionLayoutParent().addView(viewInflate, 0);
        getLeftActionLayoutParent().setDisplayedChild(0);
    }

    /* renamed from: g */
    public final void m93643g() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_web_toolbar_right, (ViewGroup) getRightActionLayoutParent(), false);
        this.f86166F = (LinearLayout) viewInflate.findViewById(C8207R.id.ll_web_toolbar_right);
        this.f86167G = (WebActionView) viewInflate.findViewById(C8207R.id.web_toolbar_right_action);
        this.f86168H = (WebActionView) viewInflate.findViewById(C8207R.id.web_toolbar_right_action2);
        this.f86169I = (WebActionView) viewInflate.findViewById(C8207R.id.web_toolbar_right_action3);
        getRightActionLayoutParent().addView(viewInflate, 0);
        getRightActionLayoutParent().setDisplayedChild(0);
    }

    /* renamed from: i */
    public void m93645i(View view, LinearLayout.LayoutParams lp2) {
        view.setLayoutParams(lp2);
        if (this.f86171K.indexOfChild(view) == -1) {
            this.f86171K.addView(view);
        }
        view.setVisibility(0);
        getTitleLayoutParent().setDisplayedChild(1);
        this.f86170J = view;
    }

    /* renamed from: k */
    public void m93647k(int unit, float size) {
        getTitleView().setTextSize(unit, size);
    }

    @Override // com.chaoxing.library.widget.CToolbar, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        super.onLayout(changed, l11, t11, r11, b11);
        m93646j();
    }

    @Override // com.chaoxing.library.widget.CToolbar
    public void setTitle(String title) {
        getTitleView().setText(title);
    }

    public void setTitleColor(int color) {
        getTitleView().setTextColor(color);
    }
}
