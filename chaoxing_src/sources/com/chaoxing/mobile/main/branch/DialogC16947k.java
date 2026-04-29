package com.chaoxing.mobile.main.branch;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.pickerview.lib.WheelView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import iq.C34949a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.branch.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC16947k extends Dialog {

    /* renamed from: a */
    public View.OnClickListener f60266a;

    /* renamed from: b */
    public View.OnClickListener f60267b;

    /* renamed from: c */
    public List<String> f60268c;

    /* renamed from: d */
    public String f60269d;

    /* renamed from: e */
    public WheelView f60270e;

    /* renamed from: f */
    public int f60271f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.k$b */
    public static class b {

        /* renamed from: a */
        public Context f60272a;

        /* renamed from: b */
        public String f60273b;

        /* renamed from: c */
        public int f60274c;

        /* renamed from: d */
        public View.OnClickListener f60275d;

        /* renamed from: e */
        public View.OnClickListener f60276e;

        /* renamed from: f */
        public List<String> f60277f;

        /* renamed from: f */
        public DialogC16947k m65622f() {
            return new DialogC16947k(this.f60272a, this);
        }

        /* renamed from: g */
        public b m65623g(int position) {
            this.f60274c = position;
            return this;
        }

        /* renamed from: h */
        public b m65624h(String message) {
            this.f60273b = message;
            return this;
        }

        /* renamed from: i */
        public b m65625i(List<String> minArray) {
            this.f60277f = minArray;
            return this;
        }

        /* renamed from: j */
        public b m65626j(View.OnClickListener onClickListener) {
            this.f60276e = onClickListener;
            return this;
        }

        /* renamed from: k */
        public b m65627k(View.OnClickListener onClickListener) {
            this.f60275d = onClickListener;
            return this;
        }

        public b(Context context) {
            this.f60272a = context;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.k$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnSubmit) {
                if (DialogC16947k.this.f60266a != null) {
                    DialogC16947k.this.f60266a.onClick(v11);
                }
                DialogC16947k.this.dismiss();
            } else if (id2 == C8207R.id.btnCancel) {
                if (DialogC16947k.this.f60267b != null) {
                    DialogC16947k.this.f60267b.onClick(v11);
                }
                DialogC16947k.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public DialogC16947k(@NonNull Context context, b builder) {
        super(context, C8207R.style.bottom_dialog_style);
        this.f60266a = builder.f60275d;
        this.f60267b = builder.f60276e;
        this.f60268c = builder.f60277f;
        this.f60271f = builder.f60274c;
        this.f60269d = builder.f60273b;
    }

    /* renamed from: c */
    public int m65613c() {
        return this.f60270e.getCurrentItem();
    }

    /* renamed from: d */
    public final void m65614d() {
        Button button = (Button) findViewById(C8207R.id.btnCancel);
        Button button2 = (Button) findViewById(C8207R.id.btnSubmit);
        button.setOnClickListener(new c());
        button2.setOnClickListener(new c());
        ((TextView) findViewById(C8207R.id.tvTitle)).setText(this.f60269d);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
        }
        WheelView wheelView = (WheelView) findViewById(C8207R.id.min);
        this.f60270e = wheelView;
        m65616f(wheelView, this.f60268c);
        this.f60270e.setCurrentItem(this.f60271f);
    }

    /* renamed from: e */
    public void m65615e(int position) {
        this.f60270e.setCurrentItem(position);
    }

    /* renamed from: f */
    public final void m65616f(WheelView wheelView, List<String> datas) {
        if (wheelView == null || datas == null || datas.isEmpty()) {
            return;
        }
        wheelView.setAdapter(new C34949a(datas, datas.size()));
        wheelView.setCyclic(false);
        wheelView.setGravity(17);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.timepicker_bottom_view);
        m65614d();
    }
}
