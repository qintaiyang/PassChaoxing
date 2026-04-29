package com.chaoxing.aivoiceui.p176ui.chat.selection;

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
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicommon.utils.C5134e;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnClickListenerC5549d implements View.OnClickListener, PopupWindow.OnDismissListener {

    /* renamed from: a */
    public PopupWindow f16613a;

    /* renamed from: b */
    public View f16614b;

    /* renamed from: c */
    public ImageView f16615c;

    /* renamed from: d */
    public ImageView f16616d;

    /* renamed from: e */
    public LinearLayout f16617e;

    /* renamed from: f */
    public LinearLayout f16618f;

    /* renamed from: g */
    public LinearLayout f16619g;

    /* renamed from: h */
    public ImageView f16620h;

    /* renamed from: i */
    public LinearLayout f16621i;

    /* renamed from: j */
    public LinearLayout f16622j;

    /* renamed from: k */
    public final int f16623k;

    /* renamed from: l */
    public final int f16624l;

    /* renamed from: m */
    public final int f16625m;

    /* renamed from: n */
    public final int f16626n;

    /* renamed from: o */
    public final int f16627o;

    /* renamed from: p */
    public a f16628p;

    /* renamed from: q */
    public int f16629q;

    /* renamed from: r */
    public boolean f16630r;

    /* renamed from: s */
    public View f16631s;

    /* renamed from: t */
    public int f16632t = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.d$a */
    public interface a {
        /* renamed from: a */
        void mo17447a(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view);

        /* renamed from: b */
        void mo18196b(int i9);
    }

    /* renamed from: d */
    public final int[] m18179d(View view, int i9, int i10) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i11 = i9 + iArr[0];
        int i12 = i10 + iArr[1];
        this.f16614b.measure(0, 0);
        int measuredWidth = this.f16614b.getMeasuredWidth();
        int measuredHeight = this.f16614b.getMeasuredHeight();
        int iMin = Math.min(Math.max(this.f16625m, i11 - (measuredWidth / 2)), this.f16626n - measuredWidth);
        int i13 = (i12 - measuredHeight) - this.f16627o;
        this.f16615c.setVisibility(8);
        this.f16616d.setVisibility(0);
        return new int[]{iMin, i13};
    }

    /* renamed from: n */
    public final boolean m18189n(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        View view2 = this.f16631s;
        if (view2 != null) {
            view2.getLocationInWindow(iArr);
            boolean z9 = motionEvent.getRawX() >= ((float) iArr[0]) && motionEvent.getRawX() <= ((float) (iArr[0] + this.f16631s.getMeasuredWidth()));
            boolean z10 = motionEvent.getRawY() >= ((float) iArr[1]) && motionEvent.getRawY() <= ((float) (iArr[1] + this.f16631s.getMeasuredHeight()));
            if (z9 && z10) {
                return false;
            }
        }
        int measuredHeight = view.getMeasuredHeight();
        if (motionEvent.getY() > 0.0f && measuredHeight - motionEvent.getY() > 0.0f) {
            return false;
        }
        C5550e.m18197c().m18201e(null);
        m18180e();
        return true;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f16630r = false;
    }

    /* renamed from: b */
    public final int[] m18177b(View view, int i9, int i10, int i11, int i12) {
        this.f16614b.measure(0, 0);
        int measuredWidth = this.f16614b.getMeasuredWidth();
        int measuredHeight = this.f16614b.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i13 = iArr[0];
        int iAbs = i10 == i12 ? Math.abs(i11 - i9) : (view.getMeasuredWidth() + i13) - i9;
        int iMax = Math.max(i9, (i13 + view.getMeasuredWidth()) - measuredWidth);
        this.f16615c.setVisibility(8);
        this.f16616d.setVisibility(0);
        return new int[]{Math.min(i9 + ((iAbs / 2) - (measuredWidth / 2)), iMax), i10 - measuredHeight};
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] m18178c(View view) {
        int measuredWidth;
        int i9;
        this.f16614b.measure(0, 0);
        int measuredWidth2 = this.f16614b.getMeasuredWidth();
        int measuredHeight = this.f16614b.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        boolean z9 = true;
        int i10 = iArr[1];
        int iM15540a = (int) (this.f16623k + C5133d.m15540a(view.getContext(), 50.0f));
        int iM15540a2 = (int) C5133d.m15540a(view.getContext(), 2.0f);
        if (i10 >= iM15540a && i10 + measuredHeight + iM15540a2 >= this.f16623k) {
            measuredWidth = (view.getMeasuredWidth() / 2) - (measuredWidth2 / 2);
            i9 = -view.getMeasuredHeight();
        } else {
            if (i10 + view.getMeasuredHeight() + measuredHeight + iM15540a2 <= this.f16624l) {
                measuredWidth = (view.getMeasuredWidth() / 2) - (measuredWidth2 / 2);
                z9 = false;
                this.f16615c.setVisibility(z9 ? 0 : 8);
                this.f16616d.setVisibility(z9 ? 0 : 8);
                return new int[]{measuredWidth, iM15540a2};
            }
            measuredWidth = (view.getMeasuredWidth() / 2) - (measuredWidth2 / 2);
            i9 = (-view.getMeasuredHeight()) / 2;
        }
        iM15540a2 = (i9 - measuredHeight) - iM15540a2;
        this.f16615c.setVisibility(z9 ? 0 : 8);
        this.f16616d.setVisibility(z9 ? 0 : 8);
        return new int[]{measuredWidth, iM15540a2};
    }

    /* renamed from: e */
    public void m18180e() {
        this.f16613a.dismiss();
    }

    /* renamed from: f */
    public View m18181f() {
        return this.f16621i;
    }

    /* renamed from: g */
    public View m18182g() {
        return this.f16619g;
    }

    /* renamed from: h */
    public View m18183h() {
        return this.f16618f;
    }

    /* renamed from: i */
    public View m18184i() {
        return this.f16622j;
    }

    /* renamed from: j */
    public int m18185j() {
        return this.f16632t;
    }

    /* renamed from: l */
    public final void m18187l(Context context) {
        PopupWindow popupWindow = new PopupWindow(context);
        this.f16613a = popupWindow;
        popupWindow.setContentView(this.f16614b);
        this.f16613a.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
        this.f16613a.setFocusable(false);
        this.f16613a.setOutsideTouchable(true);
        this.f16613a.setWidth(-2);
        this.f16613a.setHeight(-2);
        this.f16613a.setOnDismissListener(this);
        this.f16613a.setTouchInterceptor(new View.OnTouchListener() { // from class: com.chaoxing.aivoiceui.ui.chat.selection.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f16612a.m18189n(view, motionEvent);
            }
        });
    }

    /* renamed from: m */
    public boolean m18188m() {
        return this.f16630r;
    }

    /* renamed from: o */
    public final void m18190o(C5560o c5560o) {
        this.f16619g.setVisibility(c5560o.m18293d() ? 0 : 8);
        this.f16620h.setImageResource(c5560o.m18291b() == 1 ? C5421R.drawable.cxai_ic_pop_liked : C5421R.drawable.cxai_ic_pop_like);
    }

    /* renamed from: p */
    public void m18191p(a aVar) {
        this.f16628p = aVar;
    }

    /* renamed from: q */
    public void m18192q(View view, C5560o c5560o) {
        this.f16631s = view;
        this.f16632t = 0;
        this.f16630r = true;
        this.f16617e.setVisibility(0);
        this.f16618f.setVisibility(8);
        this.f16621i.setVisibility(8);
        this.f16622j.setVisibility(c5560o.m18294e() ? 0 : 8);
        int[] iArrM18178c = m18178c(view);
        this.f16613a.showAsDropDown(view, iArrM18178c[0], iArrM18178c[1]);
        this.f16629q = 1;
    }

    /* renamed from: r */
    public void m18193r(View view, C5560o c5560o) {
        this.f16631s = view;
        this.f16632t = 0;
        this.f16630r = true;
        this.f16617e.setVisibility(8);
        this.f16618f.setVisibility(8);
        this.f16621i.setVisibility(c5560o.m18292c() ? 0 : 8);
        this.f16622j.setVisibility(c5560o.m18294e() ? 0 : 8);
        int[] iArrM18178c = m18178c(view);
        this.f16613a.showAsDropDown(view, iArrM18178c[0], iArrM18178c[1]);
    }

    /* renamed from: s */
    public void m18194s(View view, C5560o c5560o, int i9, int i10) {
        this.f16631s = view;
        this.f16632t = 0;
        this.f16630r = true;
        this.f16617e.setVisibility(0);
        this.f16618f.setVisibility(0);
        this.f16621i.setVisibility(c5560o.m18292c() ? 0 : 8);
        this.f16622j.setVisibility(c5560o.m18294e() ? 0 : 8);
        m18190o(c5560o);
        int[] iArrM18179d = m18179d(view, i9, i10);
        this.f16613a.showAtLocation(view, 0, iArrM18179d[0], iArrM18179d[1]);
        this.f16629q = 0;
    }

    /* renamed from: t */
    public void m18195t(View view, int i9, int i10, int i11, int i12) {
        this.f16631s = view;
        this.f16632t = 1;
        this.f16630r = true;
        this.f16617e.setVisibility(0);
        this.f16618f.setVisibility(8);
        this.f16621i.setVisibility(8);
        this.f16622j.setVisibility(8);
        int[] iArrM18177b = m18177b(view, i9, i10, i11, i12);
        if (this.f16613a.isShowing()) {
            this.f16613a.update(view, iArrM18177b[0], iArrM18177b[1], -1, -1);
        } else {
            this.f16613a.showAtLocation(view, 0, iArrM18177b[0], iArrM18177b[1]);
        }
        this.f16629q = 1;
    }

    public ViewOnClickListenerC5549d(Context context) {
        Size sizeM15545b = C5134e.m15545b(C5134e.m15548e(context));
        this.f16623k = (int) (C5134e.m15547d(context) + C5133d.m15540a(context, 48.0f));
        this.f16624l = (int) ((sizeM15545b.getHeight() - C5134e.m15546c(context)) - C5133d.m15540a(context, 50.0f));
        int iM15540a = (int) C5133d.m15540a(context, 5.0f);
        this.f16625m = iM15540a;
        this.f16626n = sizeM15545b.getWidth() - iM15540a;
        this.f16627o = (int) C5133d.m15540a(context, 10.0f);
        m18186k(context);
        m18187l(context);
    }

    /* renamed from: k */
    public final void m18186k(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C5421R.layout.cxai_window_message, (ViewGroup) null);
        this.f16614b = viewInflate;
        this.f16615c = (ImageView) viewInflate.findViewById(C5421R.id.iv_arrow_top);
        this.f16616d = (ImageView) this.f16614b.findViewById(C5421R.id.iv_arrow_bottom);
        this.f16617e = (LinearLayout) this.f16614b.findViewById(C5421R.id.ll_copy);
        this.f16618f = (LinearLayout) this.f16614b.findViewById(C5421R.id.ll_select_text);
        this.f16619g = (LinearLayout) this.f16614b.findViewById(C5421R.id.ll_like);
        this.f16620h = (ImageView) this.f16614b.findViewById(C5421R.id.iv_like);
        this.f16621i = (LinearLayout) this.f16614b.findViewById(C5421R.id.ll_dislike);
        this.f16622j = (LinearLayout) this.f16614b.findViewById(C5421R.id.ll_share);
        this.f16617e.setOnClickListener(this);
        this.f16618f.setOnClickListener(this);
        this.f16619g.setOnClickListener(this);
        this.f16621i.setOnClickListener(this);
        this.f16622j.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16617e) {
            a aVar = this.f16628p;
            if (aVar != null) {
                aVar.mo18196b(this.f16629q);
            }
            this.f16613a.dismiss();
        } else {
            a aVar2 = this.f16628p;
            if (aVar2 != null) {
                aVar2.mo17447a(this, view);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.d$b */
    public static class b implements a {
        @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d.a
        /* renamed from: b */
        public void mo18196b(int i9) {
        }

        @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d.a
        /* renamed from: a */
        public void mo17447a(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
        }
    }
}
