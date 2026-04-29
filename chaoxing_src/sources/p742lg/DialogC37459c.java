package p742lg;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lg.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC37459c extends Dialog {

    /* renamed from: a */
    public Context f138294a;

    /* renamed from: b */
    public ImageView f138295b;

    /* renamed from: c */
    public EditText f138296c;

    /* renamed from: d */
    public Button f138297d;

    /* renamed from: e */
    public TextView f138298e;

    /* renamed from: f */
    public c f138299f;

    /* renamed from: g */
    public boolean f138300g;

    /* renamed from: h */
    public View.OnClickListener f138301h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lg.c$a */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11 == null || s11.length() <= 0) {
                return;
            }
            DialogC37459c.this.m153924h(true);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: lg.c$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == DialogC37459c.this.f138295b) {
                DialogC37459c.this.dismiss();
            } else if (v11 == DialogC37459c.this.f138297d && DialogC37459c.this.f138299f != null) {
                DialogC37459c.this.f138299f.mo26823a(DialogC37459c.this.f138296c.getText().toString());
                DialogC37459c.this.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lg.c$c */
    public interface c {
        /* renamed from: a */
        void mo26823a(String position);
    }

    public DialogC37459c(Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f138300g = false;
        this.f138301h = new b();
        this.f138294a = context;
        m153922f();
    }

    /* renamed from: f */
    public final void m153922f() {
        super.setContentView(C8207R.layout.dialog_curriculum_online_url_view);
        this.f138295b = (ImageView) findViewById(C8207R.id.iv_close);
        this.f138296c = (EditText) findViewById(C8207R.id.et_position);
        this.f138297d = (Button) findViewById(C8207R.id.btn_positive);
        this.f138298e = (TextView) findViewById(C8207R.id.tv_title);
        this.f138295b.setOnClickListener(this.f138301h);
        this.f138297d.setOnClickListener(this.f138301h);
        this.f138296c.addTextChangedListener(new a());
        m153924h(false);
    }

    /* renamed from: g */
    public void m153923g(c onOptionListener) {
        this.f138299f = onOptionListener;
    }

    /* renamed from: h */
    public final void m153924h(boolean enable) {
        if (enable) {
            this.f138297d.setBackgroundResource(C8207R.drawable.cloud_file_btn_down);
            this.f138297d.setClickable(true);
        } else {
            this.f138297d.setClickable(false);
            this.f138297d.setBackgroundResource(C8207R.drawable.cloud_file_ziping);
        }
    }

    /* renamed from: i */
    public void m153925i(String title, String hint) {
        this.f138298e.setText(title);
        this.f138296c.setHint(hint);
    }
}
