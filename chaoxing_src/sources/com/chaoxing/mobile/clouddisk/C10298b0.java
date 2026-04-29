package com.chaoxing.mobile.clouddisk;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10298b0 {

    /* renamed from: a */
    public final Context f34952a;

    /* renamed from: b */
    public final View f34953b;

    /* renamed from: c */
    public VideoProgressView f34954c;

    /* renamed from: d */
    public PopupWindow f34955d;

    /* renamed from: e */
    public d f34956e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.b0$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.b0$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C10298b0.this.f34956e != null) {
                C10298b0.this.f34956e.mo39303a();
            }
            C10298b0.this.m39297b();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.b0$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C10298b0.this.m39297b();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.b0$d */
    public interface d {
        /* renamed from: a */
        void mo39303a();
    }

    /* renamed from: b */
    public void m39297b() {
        PopupWindow popupWindow = this.f34955d;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f34955d.dismiss();
    }

    /* renamed from: c */
    public boolean m39298c() {
        PopupWindow popupWindow = this.f34955d;
        return popupWindow != null && popupWindow.isShowing();
    }

    /* renamed from: d */
    public void m39299d(d onUploadFileProgressWindowLintener) {
        this.f34956e = onUploadFileProgressWindowLintener;
    }

    /* renamed from: e */
    public void m39300e(int progress, int max) {
        PopupWindow popupWindow = this.f34955d;
        if (popupWindow != null && !popupWindow.isShowing()) {
            m39302g();
        }
        this.f34954c.setMax(max);
        this.f34954c.setProgress(progress);
    }

    /* renamed from: f */
    public void m39301f(int progress, int max) {
        this.f34954c.setMax(max);
        this.f34954c.setProgress(progress);
    }

    /* renamed from: g */
    public void m39302g() {
        if (C26119y.m106919e0(this.f34952a)) {
            return;
        }
        View viewInflate = LayoutInflater.from(this.f34952a).inflate(C8207R.layout.upload_cloud_disk_video, (ViewGroup) null);
        this.f34954c = (VideoProgressView) viewInflate.findViewById(C8207R.id.progress_bar);
        viewInflate.setOnClickListener(new a());
        viewInflate.findViewById(C8207R.id.btn_close).setOnClickListener(new b());
        viewInflate.findViewById(C8207R.id.btn_close_background).setOnClickListener(new c());
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        this.f34955d = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f34955d.setBackgroundDrawable(new BitmapDrawable());
        this.f34955d.setFocusable(true);
        this.f34955d.showAtLocation(this.f34953b, 80, 0, 0);
        C6778g.m24682d().m24684b(this.f34955d);
    }

    public C10298b0(Context context, View parentView) {
        this.f34952a = context;
        this.f34953b = parentView;
    }
}
