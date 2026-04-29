package v20;

import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.C30454R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: v20.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnClickListenerC40618b extends DialogC40617a implements View.OnClickListener {

    /* renamed from: c */
    public int f148136c;

    /* renamed from: d */
    public WindowManager.LayoutParams f148137d;

    /* renamed from: e */
    public Display f148138e;

    /* renamed from: f */
    public Context f148139f;

    /* renamed from: g */
    public View f148140g;

    /* renamed from: h */
    public TextView f148141h;

    /* renamed from: i */
    public TextView f148142i;

    /* renamed from: j */
    public LinearLayout f148143j;

    /* renamed from: k */
    public View f148144k;

    /* renamed from: l */
    public LinearLayout f148145l;

    /* renamed from: m */
    public TextView f148146m;

    /* renamed from: n */
    public TextView f148147n;

    /* renamed from: o */
    public CharSequence f148148o;

    /* renamed from: p */
    public CharSequence f148149p;

    /* renamed from: q */
    public CharSequence f148150q;

    /* renamed from: r */
    public CharSequence f148151r;

    /* renamed from: s */
    public int f148152s;

    /* renamed from: t */
    public a f148153t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: v20.b$a */
    public interface a {
        /* renamed from: a */
        void mo123639a();
    }

    public ViewOnClickListenerC40618b(Context context) {
        this(context, C30454R.style.dialogTheme);
        this.f148139f = context;
    }

    public ViewOnClickListenerC40618b(Context context, int i11) {
        super(context, i11);
        this.f148136c = 50;
        this.f148137d = getWindow().getAttributes();
        this.f148138e = getWindow().getWindowManager().getDefaultDisplay();
        this.f148152s = -1;
        this.f148139f = context;
        View viewInflate = View.inflate(context, C30454R.layout.dialog_common_layout, null);
        this.f148140g = viewInflate;
        m165262e(viewInflate);
        setCanceledOnTouchOutside(false);
    }

    /* renamed from: d */
    public void m165261d(View.OnClickListener onClickListener) {
        this.f148146m.setOnClickListener(onClickListener);
    }

    /* renamed from: e */
    public final void m165262e(View view) {
        this.f148141h = (TextView) view.findViewById(C30454R.id.dialog_title);
        this.f148142i = (TextView) view.findViewById(C30454R.id.dialog_message);
        this.f148144k = view.findViewById(C30454R.id.body_bottom_divider);
        this.f148145l = (LinearLayout) view.findViewById(C30454R.id.ll_btn_container);
        this.f148146m = (TextView) view.findViewById(C30454R.id.dialog_cancel);
        this.f148147n = (TextView) view.findViewById(C30454R.id.dialog_ok);
        this.f148143j = (LinearLayout) view.findViewById(C30454R.id.subview);
        this.f148146m.setOnClickListener(this);
        this.f148147n.setOnClickListener(this);
    }

    /* renamed from: f */
    public void m165263f(String str) {
        this.f148149p = str;
        TextView textView = this.f148142i;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    /* renamed from: g */
    public void m165264g(a aVar) {
        this.f148153t = aVar;
    }

    /* renamed from: h */
    public void m165265h(int i11) {
        this.f148150q = this.f148139f.getText(i11);
    }

    /* renamed from: i */
    public void m165266i(View.OnClickListener onClickListener) {
        this.f148147n.setOnClickListener(onClickListener);
    }

    /* renamed from: j */
    public void m165267j(View view) {
        this.f148143j.addView(view, new LinearLayout.LayoutParams(-1, -1));
    }

    /* renamed from: k */
    public void m165268k(int i11) {
        this.f148151r = this.f148139f.getText(i11);
    }

    /* renamed from: l */
    public void m165269l(int i11) {
        this.f148145l.setVisibility(i11);
        this.f148144k.setVisibility(i11);
        if (i11 == 8) {
            this.f148136c -= 50;
        }
    }

    /* renamed from: m */
    public void m165270m(int i11) {
        CharSequence text = this.f148139f.getText(i11);
        this.f148149p = text;
        TextView textView = this.f148142i;
        if (text == null) {
            text = "";
        }
        textView.setText(text);
    }

    @Override // android.app.Dialog
    public void setTitle(int i11) {
        this.f148148o = this.f148139f.getText(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.CharSequence] */
    @Override // v20.DialogC40617a, android.app.Dialog
    public void show() {
        TextView textView = this.f148141h;
        CharSequence charSequence = this.f148148o;
        if (charSequence == null) {
            charSequence = "";
        }
        textView.setText(charSequence);
        TextView textView2 = this.f148142i;
        ?? r12 = this.f148149p;
        textView2.setText(r12 != 0 ? r12 : "");
        this.f148141h.setVisibility(this.f148148o == null ? 8 : 0);
        this.f148142i.setVisibility(this.f148149p == null ? 8 : 0);
        TextView textView3 = this.f148146m;
        CharSequence text = this.f148150q;
        if (text == null) {
            text = textView3.getText();
        }
        textView3.setText(text);
        TextView textView4 = this.f148147n;
        CharSequence text2 = this.f148151r;
        if (text2 == null) {
            text2 = textView4.getText();
        }
        textView4.setText(text2);
        this.f148142i.requestLayout();
        super.show();
    }

    @Override // v20.DialogC40617a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        a aVar = this.f148153t;
        if (aVar != null) {
            aVar.mo123639a();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C30454R.id.dialog_cancel || id2 == C30454R.id.dialog_ok) {
            super.dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f148140g);
        int i11 = this.f148152s;
        if (i11 == -1) {
            int width = (int) (this.f148138e.getWidth() * 0.45d);
            int i12 = (int) ((this.f148139f.getResources().getDisplayMetrics().density * 300.0f) + 0.5f);
            WindowManager.LayoutParams layoutParams = this.f148137d;
            if (width <= i12) {
                width = i12;
            }
            layoutParams.width = width;
            return;
        }
        this.f148137d.width = i11;
    }
}
