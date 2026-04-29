package com.chaoxing.library.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ViewFlipper;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.TextViewCompat;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.C8096R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33968n;
import ie.InterfaceC33966l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p065ce.C3185a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CToolbar extends FrameLayout {

    /* renamed from: A */
    public View.OnClickListener f26577A;

    /* renamed from: a */
    public InterfaceC8173c f26578a;

    /* renamed from: b */
    public ViewFlipper f26579b;

    /* renamed from: c */
    public LinearLayout f26580c;

    /* renamed from: d */
    public AppCompatTextView f26581d;

    /* renamed from: e */
    public Rect f26582e;

    /* renamed from: f */
    public Paint f26583f;

    /* renamed from: g */
    public ViewFlipper f26584g;

    /* renamed from: h */
    public LinearLayout f26585h;

    /* renamed from: i */
    public ActionView f26586i;

    /* renamed from: j */
    public ActionView f26587j;

    /* renamed from: k */
    public ViewFlipper f26588k;

    /* renamed from: l */
    public LinearLayout f26589l;

    /* renamed from: m */
    public ActionView f26590m;

    /* renamed from: n */
    public ActionView f26591n;

    /* renamed from: o */
    public AppCompatImageView f26592o;

    /* renamed from: p */
    public View f26593p;

    /* renamed from: q */
    public String f26594q;

    /* renamed from: r */
    public Drawable f26595r;

    /* renamed from: s */
    public Drawable f26596s;

    /* renamed from: t */
    public Drawable f26597t;

    /* renamed from: u */
    public Drawable f26598u;

    /* renamed from: v */
    public String f26599v;

    /* renamed from: w */
    public String f26600w;

    /* renamed from: x */
    public String f26601x;

    /* renamed from: y */
    public String f26602y;

    /* renamed from: z */
    public Drawable f26603z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.library.widget.CToolbar$a */
    public class ViewOnClickListenerC8171a implements View.OnClickListener {
        public ViewOnClickListenerC8171a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CToolbar.this.f26578a != null) {
                CToolbar.this.f26578a.onActionClick(CToolbar.this, v11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.widget.CToolbar$b */
    public class C8172b implements InterfaceC33966l<String> {

        /* renamed from: a */
        public final /* synthetic */ int f26605a;

        public C8172b(final int val$resId) {
            this.f26605a = val$resId;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String run() throws Throwable {
            if (this.f26605a != 0) {
                return CToolbar.this.getResources().getString(this.f26605a);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.widget.CToolbar$c */
    public interface InterfaceC8173c {
        void onActionClick(CToolbar toolbar, View actionView);
    }

    public CToolbar(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public void m31338d(View rightActionView, List<String> menus, C3185a.c onMenuItemClickListener) {
        m31339e(rightActionView, menus, onMenuItemClickListener, null);
    }

    public void setTitle(@StringRes final int resId) {
        this.f26581d.setText((String) C33968n.m137220a(null, new C8172b(resId)));
    }

    public CToolbar(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public void m31337c(View rightActionView, int menuResId, C3185a.c onMenuItemClickListener) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(getResources().getStringArray(menuResId)));
        m31339e(rightActionView, arrayList, onMenuItemClickListener, null);
    }

    /* renamed from: e */
    public void m31339e(View rightActionView, List<String> menus, C3185a.c onMenuItemClickListener, PopupWindow.OnDismissListener onDismissListener) {
        new C3185a().m5471e(getResources().getDrawable(C8096R.mipmap.cl_toolbar_menu_background_r20dp)).m5473g(menus).m5475i(onMenuItemClickListener).m5474h(onDismissListener).m5479m(rightActionView, (int) C6514d.m23592a(getContext(), 8.0f), 0, 8388693);
    }

    public AppCompatImageView getBackgroundView() {
        return this.f26592o;
    }

    public View getBottomLine() {
        return this.f26593p;
    }

    public int getIconArrowLeft() {
        return C8096R.drawable.cl_ic_toolbar_arrow_left_24dp;
    }

    public int getIconDarkArrowLeft() {
        return C8096R.drawable.cl_ic_toolbar_arrow_left_white_24dp;
    }

    public int getIconDarkMore() {
        return C8096R.drawable.cl_ic_toolbar_more_white_24dp;
    }

    public int getIconDarkPlus() {
        return C8096R.drawable.cl_ic_toolbar_plus_white_24dp;
    }

    public int getIconMore() {
        return C8096R.drawable.cl_ic_toolbar_more_24dp;
    }

    public int getIconPlus() {
        return C8096R.drawable.cl_ic_toolbar_plus_24dp;
    }

    public int getIconShare() {
        return C8096R.mipmap.cl_ic_toolbar_share_24dp;
    }

    public ActionView getLeftAction() {
        return this.f26586i;
    }

    public ActionView getLeftAction2() {
        return this.f26587j;
    }

    public LinearLayout getLeftActionLayout() {
        return this.f26585h;
    }

    public ViewFlipper getLeftActionLayoutParent() {
        return this.f26584g;
    }

    public ActionView getRightAction() {
        return this.f26590m;
    }

    public ActionView getRightAction2() {
        return this.f26591n;
    }

    public LinearLayout getRightActionLayout() {
        return this.f26589l;
    }

    public ViewFlipper getRightActionLayoutParent() {
        return this.f26588k;
    }

    public LinearLayout getTitleLayout() {
        return this.f26580c;
    }

    public ViewFlipper getTitleLayoutParent() {
        return this.f26579b;
    }

    public AppCompatTextView getTitleView() {
        return this.f26581d;
    }

    public void setOnActionClickListener(InterfaceC8173c onActionClickListener) {
        this.f26578a = onActionClickListener;
    }

    public CToolbar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f26582e = new Rect();
        this.f26583f = new Paint();
        this.f26577A = new ViewOnClickListenerC8171a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C8096R.styleable.cl_CToolbar);
        this.f26594q = typedArrayObtainStyledAttributes.getString(C8096R.styleable.cl_CToolbar_cl_title);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C8096R.styleable.cl_CToolbar_cl_left_action_icon);
        this.f26595r = drawable == null ? getResources().getDrawable(C8096R.drawable.cl_ic_toolbar_arrow_left_24dp) : drawable;
        this.f26596s = typedArrayObtainStyledAttributes.getDrawable(C8096R.styleable.cl_CToolbar_cl_left_action2_icon);
        this.f26597t = typedArrayObtainStyledAttributes.getDrawable(C8096R.styleable.cl_CToolbar_cl_right_action_icon);
        this.f26598u = typedArrayObtainStyledAttributes.getDrawable(C8096R.styleable.cl_CToolbar_cl_right_action2_icon);
        this.f26599v = typedArrayObtainStyledAttributes.getString(C8096R.styleable.cl_CToolbar_cl_left_action_text);
        this.f26600w = typedArrayObtainStyledAttributes.getString(C8096R.styleable.cl_CToolbar_cl_left_action2_text);
        this.f26601x = typedArrayObtainStyledAttributes.getString(C8096R.styleable.cl_CToolbar_cl_right_action_text);
        this.f26602y = typedArrayObtainStyledAttributes.getString(C8096R.styleable.cl_CToolbar_cl_right_action2_text);
        this.f26603z = typedArrayObtainStyledAttributes.getDrawable(C8096R.styleable.cl_CToolbar_cl_background_image);
        typedArrayObtainStyledAttributes.recycle();
        m31336b();
    }

    /* renamed from: b */
    public void m31336b() {
        View viewInflate = View.inflate(getContext(), C8096R.layout.cl_toolbar, this);
        this.f26579b = (ViewFlipper) viewInflate.findViewById(C8096R.id.toolbar_title_layout_parent);
        this.f26580c = (LinearLayout) viewInflate.findViewById(C8096R.id.toolbar_title_layout);
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(C8096R.id.toolbar_tv_title);
        this.f26581d = appCompatTextView;
        appCompatTextView.setText(this.f26594q);
        this.f26581d.setVisibility(0);
        this.f26584g = (ViewFlipper) viewInflate.findViewById(C8096R.id.toolbar_left_action_layout_parent);
        this.f26585h = (LinearLayout) viewInflate.findViewById(C8096R.id.toolbar_left_action_layout);
        ActionView actionView = (ActionView) viewInflate.findViewById(C8096R.id.toolbar_left_action);
        this.f26586i = actionView;
        actionView.setOnClickListener(this.f26577A);
        this.f26586i.setActionIcon(this.f26595r);
        this.f26586i.setActionText(this.f26599v);
        ActionView actionView2 = (ActionView) viewInflate.findViewById(C8096R.id.toolbar_left_action2);
        this.f26587j = actionView2;
        actionView2.setOnClickListener(this.f26577A);
        this.f26587j.setActionIcon(this.f26596s);
        this.f26587j.setActionText(this.f26600w);
        this.f26588k = (ViewFlipper) viewInflate.findViewById(C8096R.id.toolbar_right_action_parent_layout);
        this.f26589l = (LinearLayout) viewInflate.findViewById(C8096R.id.toolbar_right_action_layout);
        ActionView actionView3 = (ActionView) viewInflate.findViewById(C8096R.id.toolbar_right_action);
        this.f26590m = actionView3;
        actionView3.setOnClickListener(this.f26577A);
        this.f26590m.setActionIcon(this.f26597t);
        this.f26590m.setActionText(this.f26601x);
        ActionView actionView4 = (ActionView) viewInflate.findViewById(C8096R.id.toolbar_right_action2);
        this.f26591n = actionView4;
        actionView4.setOnClickListener(this.f26577A);
        this.f26591n.setActionIcon(this.f26598u);
        this.f26591n.setActionText(this.f26602y);
        this.f26593p = viewInflate.findViewById(C8096R.id.bottom_line);
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(C8096R.id.toolbar_background_view);
        this.f26592o = appCompatImageView;
        appCompatImageView.setImageDrawable(this.f26603z);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        int width;
        int width2;
        float dimension;
        float intrinsicWidth;
        super.onLayout(changed, l11, t11, r11, b11);
        int width3 = (this.f26584g.getWidth() - this.f26584g.getPaddingLeft()) - this.f26584g.getPaddingRight();
        int width4 = (this.f26588k.getWidth() - this.f26588k.getPaddingLeft()) - this.f26588k.getPaddingRight();
        View currentView = this.f26584g.getCurrentView();
        View currentView2 = this.f26588k.getCurrentView();
        if (currentView != null && currentView2 != null) {
            int iMax = Math.max(currentView.getWidth(), currentView2.getWidth());
            if (width3 != iMax) {
                this.f26584g.setMinimumWidth(iMax);
            }
            if (width4 != iMax) {
                this.f26588k.setMinimumWidth(iMax);
            }
        } else if (currentView == null) {
            if (currentView2 != null && width3 != (width2 = (currentView2.getWidth() - currentView2.getPaddingLeft()) - currentView2.getPaddingRight())) {
                this.f26584g.setMinimumWidth(width2);
            }
        } else if (currentView2 == null && width4 != (width = (currentView.getWidth() - currentView.getPaddingLeft()) - currentView.getPaddingRight())) {
            this.f26588k.setMinimumWidth(width);
        }
        if (TextViewCompat.getAutoSizeTextType(this.f26581d) == 0) {
            Drawable[] compoundDrawables = this.f26581d.getCompoundDrawables();
            float f11 = 0.0f;
            if (compoundDrawables != null) {
                if (compoundDrawables[0] != null) {
                    intrinsicWidth = r9.getIntrinsicWidth() + getResources().getDimension(C8096R.dimen.cl_toolbar_title_drawable_padding);
                } else {
                    intrinsicWidth = 0.0f;
                }
                if (compoundDrawables[2] != null) {
                    dimension = getResources().getDimension(C8096R.dimen.cl_toolbar_title_drawable_padding) + r6.getIntrinsicWidth();
                    f11 = intrinsicWidth;
                } else {
                    f11 = intrinsicWidth;
                    dimension = 0.0f;
                }
            } else {
                dimension = 0.0f;
            }
            this.f26583f.setTextSize(TypedValue.applyDimension(1, getResources().getInteger(C8096R.integer.cl_toolbar_title_font_size_max), getResources().getDisplayMetrics()));
            String string = this.f26581d.getText().toString();
            this.f26583f.getTextBounds(string, 0, string.length(), this.f26582e);
            int iCeil = (int) Math.ceil(this.f26582e.width() / (((((((this.f26580c.getWidth() - this.f26580c.getPaddingLeft()) - this.f26580c.getPaddingRight()) - this.f26581d.getPaddingLeft()) - this.f26581d.getPaddingRight()) - f11) - dimension) - C6514d.m23592a(getContext(), 6.0f)));
            float textSize = this.f26581d.getTextSize();
            if (iCeil > 1) {
                this.f26581d.setTextSize(1, getResources().getInteger(C8096R.integer.cl_toolbar_title_font_size_min));
            } else {
                this.f26581d.setTextSize(1, getResources().getInteger(C8096R.integer.cl_toolbar_title_font_size_max));
            }
            if (textSize != this.f26581d.getTextSize()) {
                this.f26581d.requestLayout();
            }
        }
    }

    public void setTitle(String title) {
        this.f26581d.setText(title);
    }
}
