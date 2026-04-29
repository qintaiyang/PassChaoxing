package com.chaoxing.libhtmleditor.p215ui;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.libhtmleditor.C7662R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.ui.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8034z1 {

    /* renamed from: a */
    public Context f26108a;

    /* renamed from: b */
    public View f26109b;

    /* renamed from: c */
    public e f26110c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.z1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f26111a;

        public a(PopupWindow popupWindow) {
            this.f26111a = popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C8034z1.this.f26110c != null) {
                C8034z1.this.f26110c.m30650b();
                this.f26111a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.z1$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f26113a;

        public b(PopupWindow popupWindow) {
            this.f26113a = popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C8034z1.this.f26110c != null) {
                C8034z1.this.f26110c.m30649a();
                this.f26113a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.z1$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f26115a;

        public c(PopupWindow popupWindow) {
            this.f26115a = popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C8034z1.this.f26110c != null) {
                C8034z1.this.f26110c.onCancel();
                this.f26115a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.z1$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f26117a;

        public d(PopupWindow popupWindow) {
            this.f26117a = popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C8034z1.this.f26110c != null) {
                C8034z1.this.f26110c.onCancel();
                this.f26117a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.z1$e */
    public interface e {
        /* renamed from: a */
        void m30649a();

        /* renamed from: b */
        void m30650b();

        void onCancel();
    }

    /* renamed from: b */
    public void m30647b(e eVar) {
        this.f26110c = eVar;
    }

    /* renamed from: c */
    public void m30648c() {
        View viewInflate = LayoutInflater.from(this.f26108a).inflate(C7662R.layout.mission_popwindow_view, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        TextView textView = (TextView) viewInflate.findViewById(C7662R.id.tv_save);
        TextView textView2 = (TextView) viewInflate.findViewById(C7662R.id.tv_cancel);
        TextView textView3 = (TextView) viewInflate.findViewById(C7662R.id.tv_submit);
        View viewFindViewById = viewInflate.findViewById(C7662R.id.rlpop);
        textView.setOnClickListener(new a(popupWindow));
        textView3.setOnClickListener(new b(popupWindow));
        textView2.setOnClickListener(new c(popupWindow));
        viewFindViewById.setOnClickListener(new d(popupWindow));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(this.f26109b, 80, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }

    public C8034z1(Context context, View view) {
        this.f26108a = context;
        this.f26109b = view;
    }
}
