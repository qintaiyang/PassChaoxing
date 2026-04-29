package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18995m0 {

    /* renamed from: a */
    public d f69578a;

    /* renamed from: b */
    public View f69579b;

    /* renamed from: c */
    public Context f69580c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.m0$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18995m0.this.f69578a != null) {
                C18995m0.this.f69578a.m74781a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.m0$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18995m0.this.f69578a != null) {
                C18995m0.this.f69578a.m74782b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.m0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69583a;

        public c(final PopupWindow val$pop) {
            this.f69583a = val$pop;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f69583a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.m0$d */
    public interface d {
        /* renamed from: a */
        void m74781a();

        /* renamed from: b */
        void m74782b();
    }

    /* renamed from: c */
    public PopupWindow m74779c(Context context) {
        this.f69580c = context;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.show_voice_popwindow_view, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.container);
        this.f69579b = viewFindViewById;
        TextView textView = (TextView) C6783l.m24761k(viewFindViewById, C8207R.id.tvRecordVoice);
        textView.setText("录视频");
        TextView textView2 = (TextView) C6783l.m24761k(this.f69579b, C8207R.id.tvVoiceFile);
        textView2.setText("视频文件");
        TextView textView3 = (TextView) C6783l.m24761k(this.f69579b, C8207R.id.tvCancel);
        textView.setOnClickListener(new a());
        textView2.setOnClickListener(new b());
        PopupWindow popupWindow = new PopupWindow(-1, -1);
        textView3.setOnClickListener(new c(popupWindow));
        popupWindow.setContentView(viewInflate);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        m74778b();
        return popupWindow;
    }

    /* renamed from: d */
    public void m74780d(d listener) {
        this.f69578a = listener;
    }

    /* renamed from: b */
    public void m74778b() {
    }
}
