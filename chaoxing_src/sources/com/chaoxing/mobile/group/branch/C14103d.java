package com.chaoxing.mobile.group.branch;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.branch.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14103d {

    /* renamed from: a */
    public final Context f48392a;

    /* renamed from: b */
    public View f48393b;

    /* renamed from: c */
    public f f48394c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.d$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48395a;

        public a(final PopupWindow val$popupWindow) {
            this.f48395a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f48395a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.d$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48397a;

        public b(final PopupWindow val$popupWindow) {
            this.f48397a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C14103d.this.f48394c != null) {
                C14103d.this.f48394c.mo51393a();
                this.f48397a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.d$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48399a;

        public c(final PopupWindow val$popupWindow) {
            this.f48399a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C14103d.this.f48394c != null) {
                C14103d.this.f48394c.mo51394b();
                this.f48399a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.d$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f48401a;

        public d(final PopupWindow val$popupWindow) {
            this.f48401a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C14103d.this.f48394c != null && C14103d.this.f48394c != null) {
                this.f48401a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.d$e */
    public class e implements PopupWindow.OnDismissListener {
        public e() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C14103d.this.f48394c != null) {
                C14103d.this.f48394c.onDismiss();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.d$f */
    public interface f {
        /* renamed from: a */
        void mo51393a();

        /* renamed from: b */
        void mo51394b();

        void onDismiss();
    }

    /* renamed from: b */
    public void m54186b(f onItemClickListener) {
        this.f48394c = onItemClickListener;
    }

    /* renamed from: c */
    public void m54187c() {
        View viewInflate = LayoutInflater.from(this.f48392a).inflate(C8207R.layout.layout_forward_select_res_group, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvResource);
        viewInflate.findViewById(C8207R.id.rlContainer).setOnClickListener(new a(popupWindow));
        textView.setOnClickListener(new b(popupWindow));
        viewInflate.findViewById(C8207R.id.tvTopic).setOnClickListener(new c(popupWindow));
        viewInflate.findViewById(C8207R.id.tvCancel).setOnClickListener(new d(popupWindow));
        popupWindow.setOnDismissListener(new e());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(this.f48393b, 80, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }

    public C14103d(View parentView, Context context) {
        this.f48393b = parentView;
        this.f48392a = context;
    }
}
