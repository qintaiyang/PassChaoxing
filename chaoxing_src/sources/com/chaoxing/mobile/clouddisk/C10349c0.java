package com.chaoxing.mobile.clouddisk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.noties.markwon.image.C34306j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10349c0 {

    /* renamed from: a */
    public final Context f34968a;

    /* renamed from: b */
    public final View f34969b;

    /* renamed from: c */
    public ProgressBar f34970c;

    /* renamed from: d */
    public PopupWindow f34971d;

    /* renamed from: e */
    public TextView f34972e;

    /* renamed from: f */
    public View f34973f;

    /* renamed from: g */
    public View f34974g;

    /* renamed from: h */
    public View f34975h;

    /* renamed from: i */
    public TextView f34976i;

    /* renamed from: j */
    public TextView f34977j;

    /* renamed from: k */
    public TextView f34978k;

    /* renamed from: l */
    public c f34979l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.c0$a */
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
    /* renamed from: com.chaoxing.mobile.clouddisk.c0$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C10349c0.this.f34979l != null) {
                C10349c0.this.f34979l.mo39411a();
            }
            C10349c0.this.f34971d.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.c0$c */
    public interface c {
        /* renamed from: a */
        void mo39411a();

        /* renamed from: b */
        void mo39412b();
    }

    /* renamed from: c */
    public void m39404c() {
        this.f34971d.dismiss();
    }

    /* renamed from: d */
    public void m39405d(c onUploadFileProgressWindowLintener) {
        this.f34979l = onUploadFileProgressWindowLintener;
    }

    /* renamed from: e */
    public void m39406e(int progress, int max) {
        if (!this.f34971d.isShowing()) {
            m39408g();
        }
        this.f34970c.setMax(max);
        this.f34970c.setProgress(progress);
        int i11 = (int) (((progress * 1.0d) / max) * 100.0d);
        this.f34972e.setText(i11 + C34306j.f129810a);
        if (i11 == 100) {
            this.f34977j.setVisibility(8);
            this.f34978k.setText("正在转码");
        } else {
            this.f34977j.setVisibility(0);
            this.f34978k.setText("正在上传");
        }
    }

    /* renamed from: f */
    public void m39407f() {
        this.f34974g.setVisibility(8);
        this.f34973f.setVisibility(8);
        this.f34975h.setVisibility(0);
    }

    /* renamed from: g */
    public void m39408g() {
        m39409h(Color.parseColor("#666666"));
    }

    /* renamed from: h */
    public void m39409h(int backgroundColor) {
        View viewInflate = LayoutInflater.from(this.f34968a).inflate(C8207R.layout.upload_cloud_disk, (ViewGroup) null);
        viewInflate.setBackgroundColor(backgroundColor);
        this.f34970c = (ProgressBar) viewInflate.findViewById(C8207R.id.progress_bar);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rl_upload);
        this.f34973f = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.f34974g = viewInflate.findViewById(C8207R.id.rl_upload_success);
        this.f34975h = viewInflate.findViewById(C8207R.id.rl_upload_fail);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_fail_reload);
        this.f34976i = textView;
        textView.setText("上传失败");
        this.f34975h.setVisibility(8);
        this.f34977j = (TextView) viewInflate.findViewById(C8207R.id.btn_close);
        this.f34978k = (TextView) viewInflate.findViewById(C8207R.id.tv_upload);
        viewInflate.setOnClickListener(new a());
        this.f34977j.setOnClickListener(new b());
        this.f34972e = (TextView) viewInflate.findViewById(C8207R.id.tv_progress);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        this.f34971d = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f34971d.setBackgroundDrawable(new BitmapDrawable());
        this.f34971d.setFocusable(true);
        this.f34971d.showAtLocation(this.f34969b, 80, 0, 0);
        C6778g.m24682d().m24684b(this.f34971d);
    }

    /* renamed from: i */
    public void m39410i() {
        this.f34975h.setVisibility(8);
        this.f34973f.setVisibility(8);
        this.f34974g.setVisibility(0);
    }

    public C10349c0(Context context, View parentView) {
        this.f34968a = context;
        this.f34969b = parentView;
    }
}
