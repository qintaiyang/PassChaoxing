package p883qf;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qf.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39281b {

    /* renamed from: a */
    public final Context f142774a;

    /* renamed from: b */
    public Dialog f142775b;

    /* renamed from: c */
    public int f142776c;

    /* renamed from: d */
    public TextView f142777d;

    /* renamed from: e */
    public TextView f142778e;

    /* renamed from: f */
    public TextView f142779f;

    /* renamed from: g */
    public e f142780g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: qf.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C39281b.this.m159857b();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: qf.b$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C39281b.this.m159857b();
            if (C39281b.this.f142780g != null) {
                C39281b.this.f142780g.mo39804a(1, "");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: qf.b$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C39281b.this.m159857b();
            if (C39281b.this.f142780g != null) {
                C39281b.this.f142780g.mo39804a(0, "");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: qf.b$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C39281b.this.m159857b();
            if (C39281b.this.f142780g != null) {
                C39281b.this.f142780g.mo39804a(2, "");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qf.b$e */
    public interface e {
        /* renamed from: a */
        void mo39804a(int authorStatus, String item);

        void onDismiss();
    }

    /* renamed from: b */
    public void m159857b() {
        Dialog dialog = this.f142775b;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* renamed from: c */
    public final void m159858c() {
        View viewInflate = LayoutInflater.from(this.f142774a).inflate(C8207R.layout.dialog_change_authority, (ViewGroup) null);
        Dialog dialog = new Dialog(this.f142774a, C8207R.style.NoBoundDialog);
        this.f142775b = dialog;
        Window window = dialog.getWindow();
        this.f142775b.setContentView(viewInflate);
        this.f142775b.setCanceledOnTouchOutside(true);
        if (window != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        viewInflate.findViewById(C8207R.id.tv_cancel).setOnClickListener(new a());
        this.f142777d = (TextView) viewInflate.findViewById(C8207R.id.tv_allow);
        this.f142778e = (TextView) viewInflate.findViewById(C8207R.id.tv_not_allow);
        this.f142779f = (TextView) viewInflate.findViewById(C8207R.id.tv_need_apply);
        this.f142777d.setOnClickListener(new b());
        this.f142778e.setOnClickListener(new c());
        this.f142779f.setOnClickListener(new d());
    }

    /* renamed from: d */
    public void m159859d(int authorStatus) {
        this.f142776c = authorStatus;
        if (authorStatus == 0) {
            this.f142778e.setTextColor(this.f142774a.getResources().getColor(C8207R.color.blue_0099ff));
        } else if (authorStatus == 1) {
            this.f142777d.setTextColor(this.f142774a.getResources().getColor(C8207R.color.blue_0099ff));
        } else if (authorStatus == 2) {
            this.f142779f.setTextColor(this.f142774a.getResources().getColor(C8207R.color.blue_0099ff));
        }
    }

    /* renamed from: e */
    public void m159860e(e onChangeSelectListener) {
        this.f142780g = onChangeSelectListener;
    }

    /* renamed from: f */
    public void m159861f() {
        Dialog dialog = this.f142775b;
        if (dialog != null) {
            dialog.show();
        }
    }

    public C39281b(@NonNull Context context) {
        this.f142774a = context;
        m159858c();
    }
}
