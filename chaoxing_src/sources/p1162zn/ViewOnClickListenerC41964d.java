package p1162zn;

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
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.p434rd.animation.type.C29916b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: zn.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewOnClickListenerC41964d implements View.OnClickListener {

    /* renamed from: a */
    public PopupWindow f152453a;

    /* renamed from: b */
    public View f152454b;

    /* renamed from: c */
    public View f152455c;

    /* renamed from: d */
    public View f152456d;

    /* renamed from: e */
    public View f152457e;

    /* renamed from: f */
    public View f152458f;

    /* renamed from: g */
    public ImageView f152459g;

    /* renamed from: h */
    public ImageView f152460h;

    /* renamed from: i */
    public ResourceLog f152461i;

    /* renamed from: j */
    public a f152462j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zn.d$a */
    public interface a {
        /* renamed from: c8 */
        void mo89248c8(ResourceLog resourceLog);

        /* renamed from: v5 */
        void mo89249v5(ResourceLog resourceLog);
    }

    /* renamed from: b */
    public void m169937b(float dimAmount, Context context) {
        if (context instanceof Activity) {
            ViewGroup viewGroup = (ViewGroup) ((Activity) context).getWindow().getDecorView().getRootView();
            ColorDrawable colorDrawable = new ColorDrawable(-16777216);
            colorDrawable.setBounds(0, 0, viewGroup.getWidth(), viewGroup.getHeight());
            colorDrawable.setAlpha((int) (dimAmount * 255.0f));
            viewGroup.getOverlay().add(colorDrawable);
        }
    }

    /* renamed from: d */
    public final void m169939d(Context context) {
        if (context instanceof Activity) {
            ((ViewGroup) ((Activity) context).getWindow().getDecorView().getRootView()).getOverlay().clear();
        }
    }

    /* renamed from: e */
    public final Drawable m169940e(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C6514d.m23592a(context, 8.0f));
        gradientDrawable.setColor(Color.parseColor(C29916b.f113391i));
        return gradientDrawable;
    }

    /* renamed from: g */
    public final void m169942g(final Context context) {
        PopupWindow popupWindow = new PopupWindow(context);
        this.f152453a = popupWindow;
        popupWindow.setContentView(this.f152454b);
        this.f152453a.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#00000000")));
        this.f152453a.setFocusable(true);
        this.f152453a.setOutsideTouchable(true);
        int width = (int) (C6515e.m23597b(C6515e.m23600e(context)).getWidth() - C6514d.m23592a(context, 30.0f));
        int iM23592a = (int) C6514d.m23592a(context, 144.0f);
        this.f152453a.setWidth(width);
        this.f152453a.setHeight(iM23592a);
        this.f152453a.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: zn.c
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.f152451a.m169939d(context);
            }
        });
    }

    /* renamed from: h */
    public void m169943h(a onUninterestedListener) {
        this.f152462j = onUninterestedListener;
    }

    /* renamed from: i */
    public void m169944i(View anchorView, ResourceLog resourceLog) {
        this.f152461i = resourceLog;
        View view = this.f152456d;
        if (view != null) {
            view.setVisibility(0);
        }
        int[] iArr = new int[2];
        anchorView.getLocationInWindow(iArr);
        int[] iArrM169938c = m169938c(anchorView.getContext(), anchorView.getMeasuredHeight(), iArr);
        this.f152453a.showAtLocation(anchorView, 8388659, iArrM169938c[0], iArrM169938c[1]);
        m169937b(0.3f, anchorView.getContext());
    }

    public ViewOnClickListenerC41964d(Context context) {
        m169941f(context);
        m169942g(context);
    }

    /* renamed from: c */
    public final int[] m169938c(Context context, int anchorHeight, int[] anchorLocation) {
        int iM23592a;
        int i11;
        int dimension = (int) context.getResources().getDimension(C8207R.dimen.home_item_margin_right);
        boolean z11 = true;
        int iMax = (int) Math.max(C6514d.m23592a(context, 117.0f) - anchorHeight, anchorLocation[1]);
        int iM23592a2 = (int) ((anchorHeight + iMax) - C6514d.m23592a(context, 3.0f));
        int i12 = 0;
        if (C6515e.m23597b(C6515e.m23600e(context)).getHeight() - iMax < this.f152453a.getHeight()) {
            iM23592a = (int) ((iMax - this.f152453a.getHeight()) - C6514d.m23592a(context, 8.0f));
            z11 = false;
        } else {
            iM23592a = (int) (iM23592a2 + C6514d.m23592a(context, 12.0f));
        }
        ImageView imageView = this.f152459g;
        if (z11) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView.setVisibility(i11);
        ImageView imageView2 = this.f152460h;
        if (z11) {
            i12 = 8;
        }
        imageView2.setVisibility(i12);
        return new int[]{dimension, iM23592a};
    }

    /* renamed from: f */
    public final void m169941f(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_main_recommend_uninterested, (ViewGroup) null);
        this.f152454b = viewInflate;
        this.f152455c = viewInflate.findViewById(C8207R.id.rl_container);
        this.f152456d = this.f152454b.findViewById(C8207R.id.ll_layout1);
        this.f152457e = this.f152454b.findViewById(C8207R.id.rl_uninterested);
        this.f152458f = this.f152454b.findViewById(C8207R.id.rl_report);
        this.f152459g = (ImageView) this.f152454b.findViewById(C8207R.id.iv_arrow);
        this.f152460h = (ImageView) this.f152454b.findViewById(C8207R.id.iv_arrow2);
        this.f152457e.setOnClickListener(this);
        this.f152458f.setOnClickListener(this);
        this.f152455c.setBackground(m169940e(context));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f152458f) {
            a aVar = this.f152462j;
            if (aVar != null) {
                aVar.mo89248c8(this.f152461i);
            }
            this.f152453a.dismiss();
        } else if (v11 == this.f152457e) {
            a aVar2 = this.f152462j;
            if (aVar2 != null) {
                aVar2.mo89249v5(this.f152461i);
            }
            this.f152453a.dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
