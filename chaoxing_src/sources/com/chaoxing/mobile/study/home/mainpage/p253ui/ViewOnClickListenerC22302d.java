package com.chaoxing.mobile.study.home.mainpage.p253ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.p434rd.animation.type.C29916b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewOnClickListenerC22302d implements View.OnClickListener {

    /* renamed from: a */
    public PopupWindow f82157a;

    /* renamed from: b */
    public View f82158b;

    /* renamed from: c */
    public View f82159c;

    /* renamed from: d */
    public View f82160d;

    /* renamed from: e */
    public View f82161e;

    /* renamed from: f */
    public View f82162f;

    /* renamed from: g */
    public View f82163g;

    /* renamed from: h */
    public View f82164h;

    /* renamed from: i */
    public View f82165i;

    /* renamed from: j */
    public View f82166j;

    /* renamed from: k */
    public View f82167k;

    /* renamed from: l */
    public ImageView f82168l;

    /* renamed from: m */
    public ImageView f82169m;

    /* renamed from: n */
    public a f82170n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.d$a */
    public interface a {
        /* renamed from: a */
        void mo88665a();

        /* renamed from: b */
        void mo88666b(int uninterestType);
    }

    /* renamed from: j */
    public final void m88770j(boolean showReport) {
        if (showReport) {
            this.f82160d.setVisibility(8);
            this.f82161e.setVisibility(0);
        } else {
            this.f82160d.setVisibility(0);
            this.f82161e.setVisibility(8);
        }
    }

    /* renamed from: b */
    public void m88762b(float dimAmount, Context context) {
        if (context instanceof Activity) {
            ViewGroup viewGroup = (ViewGroup) ((Activity) context).getWindow().getDecorView().getRootView();
            ColorDrawable colorDrawable = new ColorDrawable(-16777216);
            colorDrawable.setBounds(0, 0, viewGroup.getWidth(), viewGroup.getHeight());
            colorDrawable.setAlpha((int) (dimAmount * 255.0f));
            viewGroup.getOverlay().add(colorDrawable);
        }
    }

    /* renamed from: d */
    public void m88764d(Context context) {
        if (context instanceof Activity) {
            ((ViewGroup) ((Activity) context).getWindow().getDecorView().getRootView()).getOverlay().clear();
        }
    }

    /* renamed from: e */
    public final Drawable m88765e(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C6514d.m23592a(context, 8.0f));
        gradientDrawable.setColor(Color.parseColor(C29916b.f113391i));
        return gradientDrawable;
    }

    /* renamed from: h */
    public final void m88768h(final Context context) {
        PopupWindow popupWindow = new PopupWindow(context);
        this.f82157a = popupWindow;
        popupWindow.setContentView(this.f82158b);
        this.f82157a.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
        this.f82157a.setFocusable(true);
        this.f82157a.setOutsideTouchable(true);
        int width = (int) (C6515e.m23597b(C6515e.m23600e(context)).getWidth() - C6514d.m23592a(context, 30.0f));
        int iM23592a = (int) C6514d.m23592a(context, 144.0f);
        this.f82157a.setWidth(width);
        this.f82157a.setHeight(iM23592a);
        this.f82157a.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.chaoxing.mobile.study.home.mainpage.ui.c
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.f82155a.m88764d(context);
            }
        });
    }

    /* renamed from: i */
    public void m88769i(a mDialogListener) {
        this.f82170n = mDialogListener;
    }

    /* renamed from: k */
    public void m88771k(View anchorView) {
        View view = this.f82160d;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.f82161e;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        int[] iArr = new int[2];
        anchorView.getLocationInWindow(iArr);
        int[] iArrM88763c = m88763c(anchorView.getContext(), anchorView.getMeasuredHeight(), iArr);
        this.f82157a.showAtLocation(anchorView, 8388659, iArrM88763c[0], iArrM88763c[1]);
        m88762b(0.3f, anchorView.getContext());
    }

    /* renamed from: c */
    public final int[] m88763c(Context context, int anchorHeight, int[] anchorLocation) {
        int i11;
        int dimension = (int) context.getResources().getDimension(C8207R.dimen.home_item_margin_right);
        boolean z11 = true;
        int iM23592a = (int) ((anchorLocation[1] + anchorHeight) - C6514d.m23592a(context, 3.0f));
        int i12 = 0;
        if (C6515e.m23597b(C6515e.m23600e(context)).getHeight() - anchorLocation[1] < this.f82157a.getHeight()) {
            iM23592a = anchorLocation[1] - this.f82157a.getHeight();
            z11 = false;
        }
        ImageView imageView = this.f82168l;
        if (z11) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView.setVisibility(i11);
        ImageView imageView2 = this.f82169m;
        if (z11) {
            i12 = 8;
        }
        imageView2.setVisibility(i12);
        return new int[]{dimension, iM23592a};
    }

    /* renamed from: f */
    public void m88766f(Context context) {
        m88767g(context);
        m88768h(context);
    }

    /* renamed from: g */
    public final void m88767g(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.layout_home_dialog_uninterested, (ViewGroup) null);
        this.f82158b = viewInflate;
        this.f82159c = viewInflate.findViewById(C8207R.id.rl_container);
        this.f82160d = this.f82158b.findViewById(C8207R.id.ll_layout1);
        this.f82161e = this.f82158b.findViewById(C8207R.id.ll_layout2);
        this.f82162f = this.f82158b.findViewById(C8207R.id.rl_uninterested);
        this.f82163g = this.f82158b.findViewById(C8207R.id.rl_report);
        this.f82164h = this.f82158b.findViewById(C8207R.id.tv_back);
        this.f82165i = this.f82158b.findViewById(C8207R.id.tv_title_exaggerate);
        this.f82166j = this.f82158b.findViewById(C8207R.id.tv_content_sham);
        this.f82167k = this.f82158b.findViewById(C8207R.id.tv_content_bad);
        this.f82168l = (ImageView) this.f82158b.findViewById(C8207R.id.iv_arrow);
        this.f82169m = (ImageView) this.f82158b.findViewById(C8207R.id.iv_arrow2);
        this.f82162f.setOnClickListener(this);
        this.f82163g.setOnClickListener(this);
        this.f82164h.setOnClickListener(this);
        this.f82165i.setOnClickListener(this);
        this.f82166j.setOnClickListener(this);
        this.f82167k.setOnClickListener(this);
        this.f82159c.setBackground(m88765e(context));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f82163g) {
            a aVar = this.f82170n;
            if (aVar != null) {
                aVar.mo88665a();
            }
            this.f82157a.dismiss();
        } else if (v11 == this.f82164h) {
            m88770j(false);
        } else if (v11 == this.f82162f) {
            a aVar2 = this.f82170n;
            if (aVar2 != null) {
                aVar2.mo88666b(1);
            }
            this.f82157a.dismiss();
        } else if (v11 == this.f82165i) {
            a aVar3 = this.f82170n;
            if (aVar3 != null) {
                aVar3.mo88666b(101);
            }
            this.f82157a.dismiss();
        } else if (v11 == this.f82166j) {
            a aVar4 = this.f82170n;
            if (aVar4 != null) {
                aVar4.mo88666b(102);
            }
            this.f82157a.dismiss();
        } else if (v11 == this.f82167k) {
            a aVar5 = this.f82170n;
            if (aVar5 != null) {
                aVar5.mo88666b(103);
            }
            this.f82157a.dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
