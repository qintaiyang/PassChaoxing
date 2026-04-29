package p356t8;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.event.AiCheckEvent;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: t8.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnClickListenerC7304l implements View.OnClickListener {

    /* renamed from: a */
    public View f22837a;

    /* renamed from: b */
    public View f22838b;

    /* renamed from: c */
    public View f22839c;

    /* renamed from: d */
    public View f22840d;

    /* renamed from: e */
    public View f22841e;

    /* renamed from: f */
    public View f22842f;

    /* renamed from: g */
    public TextView f22843g;

    /* renamed from: h */
    public a f22844h;

    /* renamed from: i */
    public PopupWindow f22845i;

    /* renamed from: j */
    public View f22846j;

    /* renamed from: k */
    public Context f22847k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t8.l$a */
    public interface a {
        /* renamed from: a */
        void m24491a(View view);
    }

    /* renamed from: d */
    public void m24483d() {
        PopupWindow popupWindow = this.f22845i;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f22845i.dismiss();
    }

    /* renamed from: e */
    public int m24484e() {
        View view = this.f22846j;
        if (view == null) {
            return 0;
        }
        view.measure(0, 0);
        return this.f22846j.getMeasuredHeight();
    }

    /* renamed from: f */
    public final void m24485f() {
        View viewInflate = LayoutInflater.from(this.f22847k).inflate(C5421R.layout.cxai_panel_share, (ViewGroup) null);
        this.f22846j = viewInflate;
        viewInflate.measure(0, 0);
        this.f22846j.getMeasuredHeight();
        PopupWindow popupWindow = new PopupWindow(this.f22846j, -1, -2);
        this.f22845i = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.f22845i.setOutsideTouchable(false);
        this.f22845i.setFocusable(true);
        this.f22845i.setAnimationStyle(C5421R.style.PopupAnimationBottom);
        this.f22846j.findViewById(C5421R.id.view_share_tag);
        this.f22837a = this.f22846j.findViewById(C5421R.id.view_share_tag);
        this.f22838b = this.f22846j.findViewById(C5421R.id.ll_share_study);
        this.f22839c = this.f22846j.findViewById(C5421R.id.ll_share_wechat);
        this.f22840d = this.f22846j.findViewById(C5421R.id.ll_share_qq);
        View viewFindViewById = this.f22846j.findViewById(C5421R.id.ll_share_image);
        this.f22841e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f22842f = this.f22846j.findViewById(C5421R.id.ll_share_more);
        this.f22843g = (TextView) this.f22846j.findViewById(C5421R.id.tv_cancel);
        this.f22838b.setOnClickListener(this);
        this.f22839c.setOnClickListener(this);
        this.f22840d.setOnClickListener(this);
        this.f22841e.setOnClickListener(this);
        this.f22842f.setOnClickListener(this);
        this.f22843g.setOnClickListener(this);
        this.f22845i.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: t8.k
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                ViewOnClickListenerC7304l.m24480a();
            }
        });
    }

    /* renamed from: g */
    public boolean m24486g() {
        PopupWindow popupWindow = this.f22845i;
        return popupWindow != null && popupWindow.isShowing();
    }

    /* renamed from: h */
    public void m24487h(a aVar) {
        this.f22844h = aVar;
    }

    /* renamed from: j */
    public final void m24489j(View view) {
        a aVar = this.f22844h;
        if (aVar != null) {
            aVar.m24491a(view);
        }
    }

    /* renamed from: k */
    public void m24490k() {
        PopupWindow popupWindow = this.f22845i;
        if (popupWindow == null || popupWindow.isShowing()) {
            return;
        }
        Context context = this.f22847k;
        View viewFindViewById = context instanceof Activity ? ((Activity) context).getWindow().getDecorView().findViewById(R.id.content) : null;
        if (viewFindViewById != null) {
            this.f22845i.showAtLocation(viewFindViewById, 80, 0, 0);
        }
    }

    public ViewOnClickListenerC7304l(Context context) {
        this.f22847k = context;
        m24485f();
    }

    /* renamed from: b */
    public void m24481b() {
        m24483d();
    }

    /* renamed from: c */
    public void m24482c() {
        m24490k();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f22843g) {
            EventBus.getDefault().post(AiCheckEvent.m16998a());
            m24483d();
        } else {
            m24489j(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: a */
    public static /* synthetic */ void m24480a() {
    }

    /* renamed from: i */
    public void m24488i() {
    }
}
