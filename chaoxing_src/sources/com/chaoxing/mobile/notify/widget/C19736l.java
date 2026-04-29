package com.chaoxing.mobile.notify.widget;

import android.app.Activity;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.notify.p239ui.C19622l;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.widget.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19736l extends PopupWindow {

    /* renamed from: a */
    public Activity f72564a;

    /* renamed from: b */
    public VerifyPwdInputView f72565b;

    /* renamed from: c */
    public TextView f72566c;

    /* renamed from: d */
    public GridView f72567d;

    /* renamed from: e */
    public C19622l f72568e;

    /* renamed from: f */
    public c f72569f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.l$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C19736l.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.l$b */
    public class b implements AdapterView.OnItemClickListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            String string = parent.getItemAtPosition(position).toString();
            if ("".equals(string)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if ("del".equals(string)) {
                C19736l.this.f72565b.m77584e();
            } else {
                if (C19736l.this.f72565b.getInputText().length() >= 6) {
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                C19736l.this.f72565b.m77582c(string);
                C19736l.this.m77743g("请输入权限密码");
                String inputText = C19736l.this.f72565b.getInputText();
                if (C19736l.this.f72569f != null && inputText.length() == 6) {
                    C19736l.this.f72569f.mo75423a(inputText);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.l$c */
    public interface c {
        /* renamed from: a */
        void mo75423a(String value);
    }

    /* renamed from: c */
    public void m77739c() {
        this.f72565b.m77583d();
    }

    /* renamed from: d */
    public final void m77740d() {
        View viewInflate = LayoutInflater.from(this.f72564a).inflate(C8207R.layout.popup_verify_pwd, (ViewGroup) null);
        this.f72565b = (VerifyPwdInputView) viewInflate.findViewById(C8207R.id.view_input);
        this.f72566c = (TextView) viewInflate.findViewById(C8207R.id.tv_show_msg);
        this.f72567d = (GridView) viewInflate.findViewById(C8207R.id.gv_keyboard);
        viewInflate.findViewById(C8207R.id.view_cover).setOnClickListener(new a());
        C19622l c19622l = new C19622l();
        this.f72568e = c19622l;
        this.f72567d.setAdapter((ListAdapter) c19622l);
        this.f72567d.setOnItemClickListener(new b());
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setBackgroundDrawable(new BitmapDrawable());
        setOutsideTouchable(true);
        setFocusable(true);
    }

    /* renamed from: e */
    public void m77741e(c inputListener) {
        this.f72569f = inputListener;
    }

    /* renamed from: f */
    public void m77742f() {
        this.f72566c.setTextColor(this.f72564a.getResources().getColor(C8207R.color.color_f86161));
    }

    /* renamed from: g */
    public void m77743g(String msg) {
        this.f72566c.setText(msg);
        this.f72566c.setTextColor(this.f72564a.getResources().getColor(C8207R.color.color_333333));
    }

    /* renamed from: h */
    public void m77744h() {
        showAtLocation(this.f72564a.getWindow().getDecorView(), 80, 0, 0);
        C6778g.m24682d().m24684b(this);
    }

    public C19736l(Activity activity) {
        super(activity);
        this.f72564a = activity;
        m77740d();
    }
}
