package com.chaoxing.mobile.clouddisk;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10353e0 {

    /* renamed from: a */
    public g f34998a;

    /* renamed from: b */
    public View f34999b;

    /* renamed from: c */
    public Context f35000c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.e0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f35001a;

        public a(final PopupWindow val$popupWindow) {
            this.f35001a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f35001a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.e0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f35003a;

        public b(final PopupWindow val$popupWindow) {
            this.f35003a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C10353e0.this.f34998a != null) {
                C10353e0.this.f34998a.mo39429e();
                this.f35003a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.e0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f35005a;

        public c(final PopupWindow val$popupWindow) {
            this.f35005a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C10353e0.this.f34998a != null) {
                C10353e0.this.f34998a.mo39430f();
                this.f35005a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.e0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f35007a;

        public d(final PopupWindow val$popupWindow) {
            this.f35007a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C10353e0.this.f34998a != null) {
                C10353e0.this.f34998a.mo39432h();
                this.f35007a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.e0$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f35009a;

        public e(final PopupWindow val$popupWindow) {
            this.f35009a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C10353e0.this.f34998a != null) {
                C10353e0.this.f34998a.mo39428d();
                this.f35009a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.e0$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f35011a;

        public f(final PopupWindow val$popupWindow) {
            this.f35011a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C10353e0.this.f34998a != null) {
                C10353e0.this.f34998a.mo39431g();
                this.f35011a.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.e0$g */
    public interface g {
        /* renamed from: d */
        void mo39428d();

        /* renamed from: e */
        void mo39429e();

        /* renamed from: f */
        void mo39430f();

        /* renamed from: g */
        void mo39431g();

        /* renamed from: h */
        void mo39432h();
    }

    /* renamed from: b */
    public void m39426b(g optionListener) {
        this.f34998a = optionListener;
    }

    /* renamed from: c */
    public void m39427c() {
        View viewInflate = LayoutInflater.from(this.f35000c).inflate(C8207R.layout.cloud_file_type_view, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.close);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.all);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.picture);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.music);
        TextView textView4 = (TextView) viewInflate.findViewById(C8207R.id.video);
        TextView textView5 = (TextView) viewInflate.findViewById(C8207R.id.document);
        imageView.setOnClickListener(new a(popupWindow));
        textView.setOnClickListener(new b(popupWindow));
        textView2.setOnClickListener(new c(popupWindow));
        textView3.setOnClickListener(new d(popupWindow));
        textView4.setOnClickListener(new e(popupWindow));
        textView5.setOnClickListener(new f(popupWindow));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(this.f34999b, 80, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }

    public C10353e0(Context context, View parentView) {
        this.f34999b = parentView;
        this.f35000c = context;
    }
}
