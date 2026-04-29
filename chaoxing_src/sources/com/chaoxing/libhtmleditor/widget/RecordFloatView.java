package com.chaoxing.libhtmleditor.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.libhtmleditor.C7662R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RecordFloatView extends RelativeLayout {

    /* renamed from: a */
    public InterfaceC8095d f26323a;

    /* renamed from: b */
    public ImageView f26324b;

    /* renamed from: c */
    public ImageView f26325c;

    /* renamed from: d */
    public ImageView f26326d;

    /* renamed from: e */
    public WindowManager f26327e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.widget.RecordFloatView$a */
    public class ViewOnClickListenerC8092a implements View.OnClickListener {
        public ViewOnClickListenerC8092a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC8095d interfaceC8095d = RecordFloatView.this.f26323a;
            if (interfaceC8095d != null) {
                interfaceC8095d.m30958o();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.widget.RecordFloatView$b */
    public class ViewOnClickListenerC8093b implements View.OnClickListener {
        public ViewOnClickListenerC8093b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC8095d interfaceC8095d = RecordFloatView.this.f26323a;
            if (interfaceC8095d != null) {
                interfaceC8095d.m30956k();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.widget.RecordFloatView$c */
    public class ViewOnClickListenerC8094c implements View.OnClickListener {
        public ViewOnClickListenerC8094c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC8095d interfaceC8095d = RecordFloatView.this.f26323a;
            if (interfaceC8095d != null) {
                interfaceC8095d.m30957n();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.widget.RecordFloatView$d */
    public interface InterfaceC8095d {
        /* renamed from: k */
        void m30956k();

        /* renamed from: n */
        void m30957n();

        /* renamed from: o */
        void m30958o();
    }

    public RecordFloatView(Context context) {
        super(context);
        m30953a();
    }

    /* renamed from: b */
    public void m30954b() {
        this.f26327e.removeView(this);
    }

    public void setOnRecordRecognizeListener(InterfaceC8095d interfaceC8095d) {
        this.f26323a = interfaceC8095d;
    }

    public void setRecognizeDrawable(boolean z11) {
        if (z11) {
            this.f26324b.setImageResource(C7662R.drawable.icon_recognize_end);
        } else {
            this.f26324b.setImageResource(C7662R.drawable.icon_recognize_start);
        }
    }

    public RecordFloatView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m30953a();
    }

    /* renamed from: a */
    public final void m30953a() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C7662R.layout.fra_editor_record_voice, this);
        this.f26324b = (ImageView) viewInflate.findViewById(C7662R.id.iv_recognize);
        this.f26325c = (ImageView) viewInflate.findViewById(C7662R.id.iv_recording_mark);
        this.f26326d = (ImageView) viewInflate.findViewById(C7662R.id.iv_recording_end);
        this.f26324b.setOnClickListener(new ViewOnClickListenerC8092a());
        this.f26325c.setOnClickListener(new ViewOnClickListenerC8093b());
        this.f26326d.setOnClickListener(new ViewOnClickListenerC8094c());
    }

    /* renamed from: c */
    public void m30955c() {
        int i11;
        this.f26327e = (WindowManager) getContext().getSystemService("window");
        int iM23592a = (int) C6514d.m23592a(getContext(), 100.0f);
        if (Build.VERSION.SDK_INT < 26) {
            i11 = 2002;
        } else {
            i11 = 2038;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, iM23592a, i11, 40, 1);
        layoutParams.gravity = 81;
        this.f26327e.addView(this, layoutParams);
    }

    public RecordFloatView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m30953a();
    }
}
