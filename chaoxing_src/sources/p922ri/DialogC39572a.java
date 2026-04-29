package p922ri;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.C16265b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ri.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC39572a extends Dialog {

    /* renamed from: i */
    public static final String f143609i = "a";

    /* renamed from: a */
    public Context f143610a;

    /* renamed from: b */
    public EditText f143611b;

    /* renamed from: c */
    public String f143612c;

    /* renamed from: d */
    public Button f143613d;

    /* renamed from: e */
    public Button f143614e;

    /* renamed from: f */
    public View.OnClickListener f143615f;

    /* renamed from: g */
    public View.OnClickListener f143616g;

    /* renamed from: h */
    public TextWatcher f143617h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ri.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            View.OnClickListener onClickListener = DialogC39572a.this.f143616g;
            if (onClickListener != null) {
                onClickListener.onClick(v11);
            }
            DialogC39572a.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ri.a$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            View.OnClickListener onClickListener = DialogC39572a.this.f143615f;
            if (onClickListener != null) {
                onClickListener.onClick(v11);
            }
            DialogC39572a.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ri.a$c */
    public class c implements TextWatcher {
        public c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            s11.length();
            s11.toString();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* renamed from: a */
    public String m160542a() {
        return this.f143611b.getText().toString();
    }

    /* renamed from: b */
    public final void m160543b() {
        this.f143611b = (EditText) findViewById(C8207R.id.input_edit);
        this.f143613d = (Button) findViewById(C8207R.id.btn_cancel);
        this.f143614e = (Button) findViewById(C8207R.id.btn_confirm);
        this.f143611b.addTextChangedListener(this.f143617h);
        this.f143613d.setOnClickListener(new a());
        this.f143614e.setOnClickListener(new b());
    }

    /* renamed from: c */
    public void m160544c() {
        EditText editText = this.f143611b;
        if (editText == null) {
            return;
        }
        C16265b.m62930j(editText);
    }

    /* renamed from: d */
    public void m160545d(View.OnClickListener listener) {
        this.f143616g = listener;
    }

    /* renamed from: e */
    public void m160546e(View.OnClickListener listener) {
        this.f143615f = listener;
    }

    public DialogC39572a(Context context) {
        super(context);
        this.f143612c = null;
        this.f143617h = new c();
        this.f143610a = context;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.input_view_layout);
        setCanceledOnTouchOutside(false);
        m160543b();
    }
}
