package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import rw.C39620a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.h2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15879h2 {

    /* renamed from: h */
    public static final int f56060h = 0;

    /* renamed from: i */
    public static final int f56061i = 1;

    /* renamed from: a */
    public final Activity f56062a;

    /* renamed from: b */
    public final View f56063b;

    /* renamed from: c */
    public boolean f56064c = false;

    /* renamed from: d */
    public PopupWindow f56065d;

    /* renamed from: e */
    public String f56066e;

    /* renamed from: f */
    public String f56067f;

    /* renamed from: g */
    public e f56068g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.h2$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15879h2.this.f56068g != null) {
                C15879h2.this.f56068g.mo52332b();
            }
            C15879h2.this.m61285c();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.h2$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C15879h2.this.f56068g != null) {
                C15879h2.this.f56068g.mo52333c();
            }
            C15879h2.this.m61285c();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.h2$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C15879h2.this.m61285c();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.h2$d */
    public class d implements PopupWindow.OnDismissListener {
        public d() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C15879h2.this.f56064c = false;
            if (C15879h2.this.f56068g != null) {
                C15879h2.this.f56068g.mo52331a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.h2$e */
    public interface e {
        /* renamed from: a */
        void mo52331a();

        /* renamed from: b */
        void mo52332b();

        /* renamed from: c */
        void mo52333c();
    }

    /* renamed from: c */
    public void m61285c() {
        PopupWindow popupWindow = this.f56065d;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* renamed from: d */
    public boolean m61286d() {
        return this.f56064c;
    }

    /* renamed from: e */
    public void m61287e(e onItemClickListener) {
        this.f56068g = onItemClickListener;
    }

    /* renamed from: f */
    public void m61288f(String title1, String title2) {
        this.f56066e = title1;
        this.f56067f = title2;
    }

    /* renamed from: g */
    public void m61289g(int type) {
        View viewInflate = LayoutInflater.from(this.f56062a).inflate(C8207R.layout.layout_myrelpy_pupwindow, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvReplyMe);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvMyReply);
        if (!TextUtils.isEmpty(this.f56066e)) {
            textView.setText(this.f56066e);
        }
        if (!TextUtils.isEmpty(this.f56067f)) {
            textView2.setText(this.f56067f);
        }
        this.f56065d = new PopupWindow(viewInflate, -1, -1);
        viewInflate.findViewById(C8207R.id.rlMyReply).setOnClickListener(new a());
        viewInflate.findViewById(C8207R.id.rlReplyme).setOnClickListener(new b());
        viewInflate.setOnClickListener(new c());
        View viewFindViewById = viewInflate.findViewById(C8207R.id.ivSelectMyReply);
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.ivSelectReplyme);
        if (type == 1) {
            viewFindViewById.setVisibility(0);
            viewFindViewById2.setVisibility(4);
        } else {
            viewFindViewById.setVisibility(4);
            viewFindViewById2.setVisibility(0);
        }
        this.f56065d.setOnDismissListener(new d());
        this.f56065d.setOutsideTouchable(true);
        this.f56065d.setBackgroundDrawable(new BitmapDrawable());
        this.f56065d.setFocusable(true);
        C39620a.m160854b(this.f56065d, this.f56063b, 0, (int) (-C6514d.m23592a(this.f56062a, 9.0f)));
        C6778g.m24682d().m24684b(this.f56065d);
        this.f56064c = true;
    }

    public C15879h2(Activity context, View parent) {
        this.f56062a = context;
        this.f56063b = parent;
    }
}
