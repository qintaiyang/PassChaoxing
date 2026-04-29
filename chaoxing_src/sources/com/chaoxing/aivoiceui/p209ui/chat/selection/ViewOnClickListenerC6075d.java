package com.chaoxing.aivoiceui.p209ui.chat.selection;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5660e;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnClickListenerC6075d implements View.OnClickListener, PopupWindow.OnDismissListener {

    /* renamed from: a */
    public PopupWindow f18340a;

    /* renamed from: b */
    public View f18341b;

    /* renamed from: c */
    public ImageView f18342c;

    /* renamed from: d */
    public ImageView f18343d;

    /* renamed from: e */
    public LinearLayout f18344e;

    /* renamed from: f */
    public LinearLayout f18345f;

    /* renamed from: g */
    public LinearLayout f18346g;

    /* renamed from: h */
    public ImageView f18347h;

    /* renamed from: i */
    public LinearLayout f18348i;

    /* renamed from: j */
    public LinearLayout f18349j;

    /* renamed from: k */
    public final int f18350k;

    /* renamed from: l */
    public final int f18351l;

    /* renamed from: m */
    public final int f18352m;

    /* renamed from: n */
    public final int f18353n;

    /* renamed from: o */
    public final int f18354o;

    /* renamed from: p */
    public a f18355p;

    /* renamed from: q */
    public int f18356q;

    /* renamed from: r */
    public boolean f18357r;

    /* renamed from: s */
    public View f18358s;

    /* renamed from: t */
    public int f18359t = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.d$a */
    public interface a {
        /* renamed from: a */
        void mo20706a(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view);

        /* renamed from: b */
        void mo21445b(int i11);
    }

    /* renamed from: d */
    public final int[] m21428d(View view, int i11, int i12) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i13 = i11 + iArr[0];
        int i14 = i12 + iArr[1];
        this.f18341b.measure(0, 0);
        int measuredWidth = this.f18341b.getMeasuredWidth();
        int measuredHeight = this.f18341b.getMeasuredHeight();
        int iMin = Math.min(Math.max(this.f18352m, i13 - (measuredWidth / 2)), this.f18353n - measuredWidth);
        int i15 = (i14 - measuredHeight) - this.f18354o;
        this.f18342c.setVisibility(8);
        this.f18343d.setVisibility(0);
        return new int[]{iMin, i15};
    }

    /* renamed from: n */
    public final boolean m21438n(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        View view2 = this.f18358s;
        if (view2 != null) {
            view2.getLocationInWindow(iArr);
            boolean z11 = motionEvent.getRawX() >= ((float) iArr[0]) && motionEvent.getRawX() <= ((float) (iArr[0] + this.f18358s.getMeasuredWidth()));
            boolean z12 = motionEvent.getRawY() >= ((float) iArr[1]) && motionEvent.getRawY() <= ((float) (iArr[1] + this.f18358s.getMeasuredHeight()));
            if (z11 && z12) {
                return false;
            }
        }
        int measuredHeight = view.getMeasuredHeight();
        if (motionEvent.getY() > 0.0f && measuredHeight - motionEvent.getY() > 0.0f) {
            return false;
        }
        C6076e.m21446c().m21450e(null);
        m21429e();
        return true;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f18357r = false;
    }

    /* renamed from: b */
    public final int[] m21426b(View view, int i11, int i12, int i13, int i14) {
        this.f18341b.measure(0, 0);
        int measuredWidth = this.f18341b.getMeasuredWidth();
        int measuredHeight = this.f18341b.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i15 = iArr[0];
        int iAbs = i12 == i14 ? Math.abs(i13 - i11) : (view.getMeasuredWidth() + i15) - i11;
        int iMax = Math.max(i11, (i15 + view.getMeasuredWidth()) - measuredWidth);
        this.f18342c.setVisibility(8);
        this.f18343d.setVisibility(0);
        return new int[]{Math.min(i11 + ((iAbs / 2) - (measuredWidth / 2)), iMax), i12 - measuredHeight};
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] m21427c(View view) {
        int measuredWidth;
        int i11;
        this.f18341b.measure(0, 0);
        int measuredWidth2 = this.f18341b.getMeasuredWidth();
        int measuredHeight = this.f18341b.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        boolean z11 = true;
        int i12 = iArr[1];
        int iM18810a = (int) (this.f18350k + C5659d.m18810a(view.getContext(), 50.0f));
        int iM18810a2 = (int) C5659d.m18810a(view.getContext(), 2.0f);
        if (i12 >= iM18810a && i12 + measuredHeight + iM18810a2 >= this.f18350k) {
            measuredWidth = (view.getMeasuredWidth() / 2) - (measuredWidth2 / 2);
            i11 = -view.getMeasuredHeight();
        } else {
            if (i12 + view.getMeasuredHeight() + measuredHeight + iM18810a2 <= this.f18351l) {
                measuredWidth = (view.getMeasuredWidth() / 2) - (measuredWidth2 / 2);
                z11 = false;
                this.f18342c.setVisibility(z11 ? 0 : 8);
                this.f18343d.setVisibility(z11 ? 0 : 8);
                return new int[]{measuredWidth, iM18810a2};
            }
            measuredWidth = (view.getMeasuredWidth() / 2) - (measuredWidth2 / 2);
            i11 = (-view.getMeasuredHeight()) / 2;
        }
        iM18810a2 = (i11 - measuredHeight) - iM18810a2;
        this.f18342c.setVisibility(z11 ? 0 : 8);
        this.f18343d.setVisibility(z11 ? 0 : 8);
        return new int[]{measuredWidth, iM18810a2};
    }

    /* renamed from: e */
    public void m21429e() {
        this.f18340a.dismiss();
    }

    /* renamed from: f */
    public View m21430f() {
        return this.f18348i;
    }

    /* renamed from: g */
    public View m21431g() {
        return this.f18346g;
    }

    /* renamed from: h */
    public View m21432h() {
        return this.f18345f;
    }

    /* renamed from: i */
    public View m21433i() {
        return this.f18349j;
    }

    /* renamed from: j */
    public int m21434j() {
        return this.f18359t;
    }

    /* renamed from: l */
    public final void m21436l(Context context) {
        PopupWindow popupWindow = new PopupWindow(context);
        this.f18340a = popupWindow;
        popupWindow.setContentView(this.f18341b);
        this.f18340a.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
        this.f18340a.setFocusable(false);
        this.f18340a.setOutsideTouchable(true);
        this.f18340a.setWidth(-2);
        this.f18340a.setHeight(-2);
        this.f18340a.setOnDismissListener(this);
        this.f18340a.setTouchInterceptor(new View.OnTouchListener() { // from class: com.chaoxing.aivoiceui.ui.chat.selection.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f18339a.m21438n(view, motionEvent);
            }
        });
    }

    /* renamed from: m */
    public boolean m21437m() {
        return this.f18357r;
    }

    /* renamed from: o */
    public final void m21439o(C6086o c6086o) {
        this.f18346g.setVisibility(c6086o.m21542d() ? 0 : 8);
        this.f18347h.setImageResource(c6086o.m21540b() == 1 ? C5947R.drawable.cxai_ic_pop_liked : C5947R.drawable.cxai_ic_pop_like);
    }

    /* renamed from: p */
    public void m21440p(a aVar) {
        this.f18355p = aVar;
    }

    /* renamed from: q */
    public void m21441q(View view, C6086o c6086o) {
        this.f18358s = view;
        this.f18359t = 0;
        this.f18357r = true;
        this.f18344e.setVisibility(0);
        this.f18345f.setVisibility(8);
        this.f18348i.setVisibility(8);
        this.f18349j.setVisibility(c6086o.m21543e() ? 0 : 8);
        int[] iArrM21427c = m21427c(view);
        this.f18340a.showAsDropDown(view, iArrM21427c[0], iArrM21427c[1]);
        this.f18356q = 1;
    }

    /* renamed from: r */
    public void m21442r(View view, C6086o c6086o) {
        this.f18358s = view;
        this.f18359t = 0;
        this.f18357r = true;
        this.f18344e.setVisibility(8);
        this.f18345f.setVisibility(8);
        this.f18348i.setVisibility(c6086o.m21541c() ? 0 : 8);
        this.f18349j.setVisibility(c6086o.m21543e() ? 0 : 8);
        int[] iArrM21427c = m21427c(view);
        this.f18340a.showAsDropDown(view, iArrM21427c[0], iArrM21427c[1]);
    }

    /* renamed from: s */
    public void m21443s(View view, C6086o c6086o, int i11, int i12) {
        this.f18358s = view;
        this.f18359t = 0;
        this.f18357r = true;
        this.f18344e.setVisibility(0);
        this.f18345f.setVisibility(0);
        this.f18348i.setVisibility(c6086o.m21541c() ? 0 : 8);
        this.f18349j.setVisibility(c6086o.m21543e() ? 0 : 8);
        m21439o(c6086o);
        int[] iArrM21428d = m21428d(view, i11, i12);
        this.f18340a.showAtLocation(view, 0, iArrM21428d[0], iArrM21428d[1]);
        this.f18356q = 0;
    }

    /* renamed from: t */
    public void m21444t(View view, int i11, int i12, int i13, int i14) {
        this.f18358s = view;
        this.f18359t = 1;
        this.f18357r = true;
        this.f18344e.setVisibility(0);
        this.f18345f.setVisibility(8);
        this.f18348i.setVisibility(8);
        this.f18349j.setVisibility(8);
        int[] iArrM21426b = m21426b(view, i11, i12, i13, i14);
        if (this.f18340a.isShowing()) {
            this.f18340a.update(view, iArrM21426b[0], iArrM21426b[1], -1, -1);
        } else {
            this.f18340a.showAtLocation(view, 0, iArrM21426b[0], iArrM21426b[1]);
        }
        this.f18356q = 1;
    }

    public ViewOnClickListenerC6075d(Context context) {
        Size sizeM18815b = C5660e.m18815b(C5660e.m18818e(context));
        this.f18350k = (int) (C5660e.m18817d(context) + C5659d.m18810a(context, 48.0f));
        this.f18351l = (int) ((sizeM18815b.getHeight() - C5660e.m18816c(context)) - C5659d.m18810a(context, 50.0f));
        int iM18810a = (int) C5659d.m18810a(context, 5.0f);
        this.f18352m = iM18810a;
        this.f18353n = sizeM18815b.getWidth() - iM18810a;
        this.f18354o = (int) C5659d.m18810a(context, 10.0f);
        m21435k(context);
        m21436l(context);
    }

    /* renamed from: k */
    public final void m21435k(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C5947R.layout.cxai_window_message, (ViewGroup) null);
        this.f18341b = viewInflate;
        this.f18342c = (ImageView) viewInflate.findViewById(C5947R.id.iv_arrow_top);
        this.f18343d = (ImageView) this.f18341b.findViewById(C5947R.id.iv_arrow_bottom);
        this.f18344e = (LinearLayout) this.f18341b.findViewById(C5947R.id.ll_copy);
        this.f18345f = (LinearLayout) this.f18341b.findViewById(C5947R.id.ll_select_text);
        this.f18346g = (LinearLayout) this.f18341b.findViewById(C5947R.id.ll_like);
        this.f18347h = (ImageView) this.f18341b.findViewById(C5947R.id.iv_like);
        this.f18348i = (LinearLayout) this.f18341b.findViewById(C5947R.id.ll_dislike);
        this.f18349j = (LinearLayout) this.f18341b.findViewById(C5947R.id.ll_share);
        this.f18344e.setOnClickListener(this);
        this.f18345f.setOnClickListener(this);
        this.f18346g.setOnClickListener(this);
        this.f18348i.setOnClickListener(this);
        this.f18349j.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18344e) {
            a aVar = this.f18355p;
            if (aVar != null) {
                aVar.mo21445b(this.f18356q);
            }
            this.f18340a.dismiss();
        } else {
            a aVar2 = this.f18355p;
            if (aVar2 != null) {
                aVar2.mo20706a(this, view);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.d$b */
    public static class b implements a {
        @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d.a
        /* renamed from: b */
        public void mo21445b(int i11) {
        }

        @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d.a
        /* renamed from: a */
        public void mo20706a(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
        }
    }
}
