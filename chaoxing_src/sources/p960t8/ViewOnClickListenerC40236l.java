package p960t8;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.event.AiCheckEvent;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: t8.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnClickListenerC40236l implements View.OnClickListener {

    /* renamed from: a */
    public View f146552a;

    /* renamed from: b */
    public View f146553b;

    /* renamed from: c */
    public View f146554c;

    /* renamed from: d */
    public View f146555d;

    /* renamed from: e */
    public View f146556e;

    /* renamed from: f */
    public View f146557f;

    /* renamed from: g */
    public TextView f146558g;

    /* renamed from: h */
    public a f146559h;

    /* renamed from: i */
    public PopupWindow f146560i;

    /* renamed from: j */
    public View f146561j;

    /* renamed from: k */
    public Context f146562k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t8.l$a */
    public interface a {
        /* renamed from: a */
        void m163447a(View view);
    }

    /* renamed from: d */
    public void m163439d() {
        PopupWindow popupWindow = this.f146560i;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f146560i.dismiss();
    }

    /* renamed from: e */
    public int m163440e() {
        View view = this.f146561j;
        if (view == null) {
            return 0;
        }
        view.measure(0, 0);
        return this.f146561j.getMeasuredHeight();
    }

    /* renamed from: f */
    public final void m163441f() {
        View viewInflate = LayoutInflater.from(this.f146562k).inflate(C5947R.layout.cxai_panel_share, (ViewGroup) null);
        this.f146561j = viewInflate;
        viewInflate.measure(0, 0);
        this.f146561j.getMeasuredHeight();
        PopupWindow popupWindow = new PopupWindow(this.f146561j, -1, -2);
        this.f146560i = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.f146560i.setOutsideTouchable(false);
        this.f146560i.setFocusable(true);
        this.f146560i.setAnimationStyle(C5947R.style.PopupAnimationBottom);
        this.f146561j.findViewById(C5947R.id.view_share_tag);
        this.f146552a = this.f146561j.findViewById(C5947R.id.view_share_tag);
        this.f146553b = this.f146561j.findViewById(C5947R.id.ll_share_study);
        this.f146554c = this.f146561j.findViewById(C5947R.id.ll_share_wechat);
        this.f146555d = this.f146561j.findViewById(C5947R.id.ll_share_qq);
        View viewFindViewById = this.f146561j.findViewById(C5947R.id.ll_share_image);
        this.f146556e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f146557f = this.f146561j.findViewById(C5947R.id.ll_share_more);
        this.f146558g = (TextView) this.f146561j.findViewById(C5947R.id.tv_cancel);
        this.f146553b.setOnClickListener(this);
        this.f146554c.setOnClickListener(this);
        this.f146555d.setOnClickListener(this);
        this.f146556e.setOnClickListener(this);
        this.f146557f.setOnClickListener(this);
        this.f146558g.setOnClickListener(this);
        this.f146560i.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: t8.k
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                ViewOnClickListenerC40236l.m163436a();
            }
        });
    }

    /* renamed from: g */
    public boolean m163442g() {
        PopupWindow popupWindow = this.f146560i;
        return popupWindow != null && popupWindow.isShowing();
    }

    /* renamed from: h */
    public void m163443h(a aVar) {
        this.f146559h = aVar;
    }

    /* renamed from: j */
    public final void m163445j(View view) {
        a aVar = this.f146559h;
        if (aVar != null) {
            aVar.m163447a(view);
        }
    }

    /* renamed from: k */
    public void m163446k() {
        PopupWindow popupWindow = this.f146560i;
        if (popupWindow == null || popupWindow.isShowing()) {
            return;
        }
        Context context = this.f146562k;
        View viewFindViewById = context instanceof Activity ? ((Activity) context).getWindow().getDecorView().findViewById(R.id.content) : null;
        if (viewFindViewById != null) {
            this.f146560i.showAtLocation(viewFindViewById, 80, 0, 0);
        }
    }

    public ViewOnClickListenerC40236l(Context context) {
        this.f146562k = context;
        m163441f();
    }

    /* renamed from: b */
    public void m163437b() {
        m163439d();
    }

    /* renamed from: c */
    public void m163438c() {
        m163446k();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f146558g) {
            EventBus.getDefault().post(AiCheckEvent.m20257a());
            m163439d();
        } else {
            m163445j(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: a */
    public static /* synthetic */ void m163436a() {
    }

    /* renamed from: i */
    public void m163444i() {
    }
}
