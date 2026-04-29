package com.chaoxing.reminder.view;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.reminder.C23932R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reminder.view.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23984a extends PopupWindow {

    /* renamed from: a */
    public Button f90369a;

    /* renamed from: b */
    public TextView f90370b;

    /* renamed from: c */
    public TextView f90371c;

    /* renamed from: d */
    public View f90372d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reminder.view.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C23984a.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public C23984a(Activity activity, View.OnClickListener onClickListener, String str, String str2) {
        super(activity);
        View viewInflate = ((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(C23932R.layout.pop_img_long_click, (ViewGroup) null);
        this.f90372d = viewInflate;
        this.f90371c = (TextView) viewInflate.findViewById(C23932R.id.btn_up);
        this.f90370b = (TextView) this.f90372d.findViewById(C23932R.id.btn_down);
        this.f90369a = (Button) this.f90372d.findViewById(C23932R.id.btn_cancel);
        this.f90370b.setText(str);
        this.f90371c.setText(str2);
        setContentView(this.f90372d);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(-1342177280));
        this.f90371c.setOnClickListener(onClickListener);
        this.f90370b.setOnClickListener(onClickListener);
        this.f90369a.setOnClickListener(new a());
    }
}
