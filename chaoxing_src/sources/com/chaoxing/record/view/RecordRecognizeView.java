package com.chaoxing.record.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.libhtmleditor.C7662R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordRecognizeView extends RelativeLayout implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: a */
    public ImageView f90083a;

    /* renamed from: b */
    public boolean f90084b;

    /* renamed from: c */
    public InterfaceC23931b f90085c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.view.RecordRecognizeView$a */
    public class ViewOnTouchListenerC23930a implements View.OnTouchListener {
        public ViewOnTouchListenerC23930a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return RecordRecognizeView.this.m97632e(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.view.RecordRecognizeView$b */
    public interface InterfaceC23931b {
        /* renamed from: I3 */
        void mo29489I3();

        /* renamed from: X5 */
        void mo29551X5();

        /* renamed from: k */
        void mo29598k();
    }

    public RecordRecognizeView(Context context) {
        this(context, null);
    }

    public RecordRecognizeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f90084b = false;
        m97630c();
    }

    /* renamed from: b */
    public final void m97629b() {
        this.f90083a = (ImageView) findViewById(C7662R.id.iv_sign);
    }

    /* renamed from: d */
    public boolean m97631d() {
        return this.f90084b;
    }

    /* renamed from: f */
    public void m97633f(int i11) {
        if (i11 == 0) {
            this.f90083a.setImageResource(C7662R.drawable.icon_voice_longclick_recorgnize);
        } else if (i11 == 1) {
            this.f90083a.setImageResource(C7662R.drawable.icon_voice_sign_recorgnize);
        } else if (i11 == 2) {
            this.f90083a.setImageResource(C7662R.drawable.icon_voice_recorgnizing);
        }
    }

    public void setOnRecognizerListener(InterfaceC23931b interfaceC23931b) {
        this.f90085c = interfaceC23931b;
    }

    /* renamed from: c */
    public final void m97630c() {
        LayoutInflater.from(getContext()).inflate(C7662R.layout.layout_record_recognize, this);
        m97629b();
        this.f90083a.setOnTouchListener(new ViewOnTouchListenerC23930a());
        this.f90083a.setOnClickListener(this);
        this.f90083a.setOnLongClickListener(this);
    }

    /* renamed from: e */
    public final boolean m97632e(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 3 && this.f90084b) {
                this.f90084b = false;
                InterfaceC23931b interfaceC23931b = this.f90085c;
                if (interfaceC23931b != null) {
                    interfaceC23931b.mo29551X5();
                }
                return true;
            }
        } else if (this.f90084b) {
            this.f90084b = false;
            InterfaceC23931b interfaceC23931b2 = this.f90085c;
            if (interfaceC23931b2 != null) {
                interfaceC23931b2.mo29551X5();
            }
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC23931b interfaceC23931b;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f90083a && (interfaceC23931b = this.f90085c) != null) {
            interfaceC23931b.mo29598k();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        NBSActionInstrumentation.onLongClickEventEnter(view);
        this.f90084b = true;
        InterfaceC23931b interfaceC23931b = this.f90085c;
        if (interfaceC23931b != null) {
            interfaceC23931b.mo29489I3();
        }
        this.f90083a.setImageResource(C7662R.drawable.icon_voice_recorgnizing);
        NBSActionInstrumentation.onLongClickEventExit();
        return false;
    }
}
