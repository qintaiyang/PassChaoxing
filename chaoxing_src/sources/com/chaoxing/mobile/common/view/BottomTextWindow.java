package com.chaoxing.mobile.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BottomTextWindow extends ConstraintLayout {

    /* renamed from: a */
    public InterfaceC10897g f36910a;

    /* renamed from: b */
    public View f36911b;

    /* renamed from: c */
    public TextView f36912c;

    /* renamed from: d */
    public TextView f36913d;

    /* renamed from: e */
    public TextView f36914e;

    /* renamed from: f */
    public TextView f36915f;

    /* renamed from: g */
    public RelativeLayout f36916g;

    /* renamed from: h */
    public RelativeLayout f36917h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.view.BottomTextWindow$a */
    public class ViewOnClickListenerC10891a implements View.OnClickListener {
        public ViewOnClickListenerC10891a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BottomTextWindow.this.m41514c();
            if (BottomTextWindow.this.f36910a != null) {
                BottomTextWindow.this.f36910a.mo41518a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.view.BottomTextWindow$b */
    public class ViewOnClickListenerC10892b implements View.OnClickListener {
        public ViewOnClickListenerC10892b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BottomTextWindow.this.m41514c();
            if (BottomTextWindow.this.f36910a != null) {
                BottomTextWindow.this.f36910a.mo41518a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.view.BottomTextWindow$c */
    public class ViewOnClickListenerC10893c implements View.OnClickListener {
        public ViewOnClickListenerC10893c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BottomTextWindow.this.m41514c();
            if (BottomTextWindow.this.f36910a != null) {
                BottomTextWindow.this.f36910a.mo41519b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.view.BottomTextWindow$d */
    public class ViewOnClickListenerC10894d implements View.OnClickListener {
        public ViewOnClickListenerC10894d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BottomTextWindow.this.m41514c();
            if (BottomTextWindow.this.f36910a != null) {
                BottomTextWindow.this.f36910a.mo41519b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.view.BottomTextWindow$e */
    public class ViewOnClickListenerC10895e implements View.OnClickListener {
        public ViewOnClickListenerC10895e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BottomTextWindow.this.m41514c();
            if (BottomTextWindow.this.f36910a != null) {
                BottomTextWindow.this.f36910a.onClose();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.view.BottomTextWindow$f */
    public interface InterfaceC10896f {
        /* renamed from: a */
        void m41516a(String title, int left);

        /* renamed from: b */
        void m41517b(String title, int right);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.view.BottomTextWindow$g */
    public interface InterfaceC10897g {
        /* renamed from: a */
        void mo41518a();

        /* renamed from: b */
        void mo41519b();

        void onClose();
    }

    public BottomTextWindow(Context context) {
        this(context, null);
    }

    public BottomTextWindow(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public void m41513b(Context context) {
        View viewInflate = View.inflate(context, C8207R.layout.dialog_ocr_result_bootomsheet, this);
        this.f36911b = viewInflate;
        this.f36912c = (TextView) viewInflate.findViewById(C8207R.id.result_text);
        TextView textView = (TextView) this.f36911b.findViewById(C8207R.id.tv_tips);
        this.f36913d = textView;
        textView.setVisibility(8);
        this.f36916g = (RelativeLayout) this.f36911b.findViewById(C8207R.id.ll_bottom);
        this.f36917h = (RelativeLayout) this.f36911b.findViewById(C8207R.id.ll_bottom_reCapture);
        TextView textView2 = (TextView) this.f36911b.findViewById(C8207R.id.reCapture);
        this.f36914e = (TextView) this.f36911b.findViewById(C8207R.id.write_note);
        this.f36915f = (TextView) this.f36911b.findViewById(C8207R.id.write_note_next);
        TextView textView3 = (TextView) this.f36911b.findViewById(C8207R.id.reCapture_ocr);
        this.f36914e.setOnClickListener(new ViewOnClickListenerC10891a());
        this.f36915f.setOnClickListener(new ViewOnClickListenerC10892b());
        textView2.setOnClickListener(new ViewOnClickListenerC10893c());
        textView3.setOnClickListener(new ViewOnClickListenerC10894d());
        this.f36911b.findViewById(C8207R.id.button_close).setOnClickListener(new ViewOnClickListenerC10895e());
    }

    /* renamed from: c */
    public void m41514c() {
        View view = this.f36911b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: d */
    public void m41515d() {
        this.f36911b.setVisibility(0);
    }

    public String getText() {
        TextView textView = this.f36912c;
        return textView != null ? textView.getText().toString() : "";
    }

    public void setOnOptionsClickedListener(InterfaceC10897g onOptionsClickedListener) {
        this.f36910a = onOptionsClickedListener;
    }

    public void setText(String result) {
        this.f36913d.setVisibility(8);
        this.f36912c.setVisibility(0);
        TextView textView = this.f36912c;
        if (textView != null) {
            textView.setText(result);
        }
    }

    public void setTips(String s11) {
        this.f36913d.setText(s11);
        this.f36913d.setVisibility(0);
        this.f36912c.setText("");
        this.f36912c.setVisibility(8);
    }

    public void setVisibilityOrGone(int i11) {
        if (i11 == 0) {
            this.f36916g.setVisibility(8);
            return;
        }
        if (i11 == 1) {
            this.f36916g.setVisibility(8);
            this.f36917h.setVisibility(0);
        } else {
            if (i11 == 2) {
                this.f36916g.setVisibility(0);
                this.f36914e.setVisibility(8);
                this.f36917h.setVisibility(8);
                this.f36915f.setVisibility(0);
                return;
            }
            this.f36916g.setVisibility(0);
            this.f36914e.setVisibility(0);
            this.f36917h.setVisibility(8);
            this.f36915f.setVisibility(8);
        }
    }

    public BottomTextWindow(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m41513b(context);
    }
}
