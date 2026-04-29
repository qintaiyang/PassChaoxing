package v20;

import a30.ApplicationC0064a;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.C30454R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v20.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DialogC40619c extends DialogC40617a {

    /* renamed from: c */
    public View f148154c;

    /* renamed from: d */
    public ImageView f148155d;

    /* renamed from: e */
    public TextView f148156e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v20.c$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            DialogC40619c.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v20.c$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ApplicationC0064a.m247b();
            boolean z11 = ApplicationC0064a.f215f;
            ApplicationC0064a.m247b();
            if (z11) {
                ApplicationC0064a.f215f = false;
                DialogC40619c.this.f148155d.setActivated(true);
            } else {
                ApplicationC0064a.f215f = true;
                DialogC40619c.this.f148155d.setActivated(false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: f */
    private void m165272f(View view) {
        this.f148155d = (ImageView) view.findViewById(C30454R.id.check_box);
        this.f148156e = (TextView) view.findViewById(C30454R.id.dialog_ok);
        view.findViewById(C30454R.id.dialog_cancel).setOnClickListener(new a());
        this.f148155d.setOnClickListener(new b());
    }

    /* renamed from: e */
    public void m165273e(View.OnClickListener onClickListener) {
        this.f148156e.setOnClickListener(onClickListener);
    }

    public DialogC40619c(Context context, int i11) {
        super(context, i11);
        View viewInflate = View.inflate(context, C30454R.layout.dialog_doc_warning, null);
        this.f148154c = viewInflate;
        m165272f(viewInflate);
        setCanceledOnTouchOutside(true);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f148154c, new LinearLayout.LayoutParams(-2, -2));
    }

    @Override // v20.DialogC40617a, android.app.Dialog
    public void show() {
        super.show();
    }
}
