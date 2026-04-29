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
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.Curriculum;
import com.chaoxing.mobile.course.curriculum.bean.ChaoXingClass;
import com.chaoxing.mobile.util.C22806z;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lg.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC37457a extends Dialog {

    /* renamed from: a */
    public Context f138255a;

    /* renamed from: b */
    public Curriculum f138256b;

    /* renamed from: c */
    public ImageView f138257c;

    /* renamed from: d */
    public EditText f138258d;

    /* renamed from: e */
    public ImageView f138259e;

    /* renamed from: f */
    public EditText f138260f;

    /* renamed from: g */
    public View f138261g;

    /* renamed from: h */
    public ImageView f138262h;

    /* renamed from: i */
    public Button f138263i;

    /* renamed from: j */
    public TextView f138264j;

    /* renamed from: k */
    public TextView f138265k;

    /* renamed from: l */
    public d f138266l;

    /* renamed from: m */
    public boolean f138267m;

    /* renamed from: n */
    public View.OnClickListener f138268n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lg.a$a */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11 == null || s11.length() <= 0) {
                DialogC37457a.this.f138264j.setVisibility(8);
                DialogC37457a.this.f138262h.setImageResource(C8207R.drawable.ic_right_arrow_gray);
                DialogC37457a.this.m153893o();
                DialogC37457a.this.m153903y();
                return;
            }
            if (DialogC37457a.this.f138267m) {
                DialogC37457a.this.m153896r();
                DialogC37457a.this.m153902x(true);
            } else {
                StringBuilder sb2 = new StringBuilder();
                String string = s11.toString();
                if (!string.startsWith("http") || !string.startsWith("https") || !string.startsWith("ftp")) {
                    sb2.append("http://");
                    sb2.append(string);
                }
                boolean zM91572b = C22806z.m91572b(sb2.toString());
                if (zM91572b) {
                    DialogC37457a.this.f138264j.setVisibility(8);
                } else {
                    DialogC37457a.this.f138264j.setVisibility(0);
                }
                DialogC37457a.this.m153902x(zM91572b);
                DialogC37457a.this.m153893o();
            }
            DialogC37457a.this.f138260f.setHint("");
            DialogC37457a.this.f138262h.setImageResource(C8207R.drawable.ic_curriculum_dialog_close);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
            DialogC37457a.this.f138260f.setHint("");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lg.a$b */
    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11 == null || s11.length() <= 0) {
                return;
            }
            DialogC37457a.this.m153902x(true);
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
    /* renamed from: lg.a$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == DialogC37457a.this.f138257c) {
                DialogC37457a.this.dismiss();
            } else if (v11 == DialogC37457a.this.f138259e) {
                if (DialogC37457a.this.f138266l != null) {
                    DialogC37457a.this.f138266l.mo26820c();
                }
            } else if (v11 != DialogC37457a.this.f138262h && v11 != DialogC37457a.this.f138260f && v11 != DialogC37457a.this.f138261g) {
                if (v11 == DialogC37457a.this.f138263i && DialogC37457a.this.f138266l != null) {
                    DialogC37457a.this.f138266l.mo26819b(DialogC37457a.this.f138258d.getText().toString(), DialogC37457a.this.f138260f.getText().toString());
                    DialogC37457a.this.dismiss();
                }
            } else if (DialogC37457a.this.f138267m) {
                DialogC37457a.this.f138260f.setFocusable(false);
                if (DialogC37457a.this.f138266l != null) {
                    if (C33960f.m137137m(DialogC37457a.this.f138260f.getText().toString())) {
                        DialogC37457a.this.f138260f.setText("");
                        DialogC37457a.this.f138262h.setImageResource(C8207R.drawable.ic_right_arrow_gray);
                    } else {
                        DialogC37457a.this.f138266l.mo26818a();
                        DialogC37457a.this.dismiss();
                    }
                }
            } else {
                DialogC37457a.this.f138260f.setFocusable(true);
                DialogC37457a.this.f138260f.requestFocus();
                C8162a.m31305e(DialogC37457a.this.f138260f);
                if (C33960f.m137137m(DialogC37457a.this.f138260f.getText().toString())) {
                    DialogC37457a.this.f138260f.setText("");
                    DialogC37457a.this.f138262h.setImageResource(C8207R.drawable.ic_right_arrow_gray);
                } else {
                    DialogC37457a.this.f138260f.setSelection(DialogC37457a.this.f138260f.getText().length());
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: lg.a$d */
    public interface d {
        /* renamed from: a */
        void mo26818a();

        /* renamed from: b */
        void mo26819b(String position, String onlinePosition);

        /* renamed from: c */
        void mo26820c();
    }

    public DialogC37457a(Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f138267m = false;
        this.f138268n = new c();
        this.f138255a = context;
        m153892n();
    }

    /* renamed from: n */
    public final void m153892n() {
        super.setContentView(C8207R.layout.dialog_curriculum_view);
        this.f138257c = (ImageView) findViewById(C8207R.id.iv_close);
        this.f138258d = (EditText) findViewById(C8207R.id.et_position);
        this.f138259e = (ImageView) findViewById(C8207R.id.iv_position);
        this.f138260f = (EditText) findViewById(C8207R.id.et_online);
        this.f138262h = (ImageView) findViewById(C8207R.id.iv_online);
        this.f138263i = (Button) findViewById(C8207R.id.btn_positive);
        this.f138265k = (TextView) findViewById(C8207R.id.tv_title);
        TextView textView = (TextView) findViewById(C8207R.id.tips);
        this.f138264j = textView;
        textView.setVisibility(8);
        this.f138257c.setOnClickListener(this.f138268n);
        this.f138259e.setOnClickListener(this.f138268n);
        this.f138263i.setOnClickListener(this.f138268n);
        this.f138260f.setOnClickListener(this.f138268n);
        this.f138262h.setOnClickListener(this.f138268n);
        View viewFindViewById = findViewById(C8207R.id.rl_online);
        this.f138261g = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f138268n);
        this.f138260f.addTextChangedListener(new a());
        this.f138258d.addTextChangedListener(new b());
        m153903y();
        m153902x(false);
    }

    /* renamed from: o */
    public final void m153893o() {
        this.f138260f.setBackground(null);
        m153898t(0, 0);
    }

    /* renamed from: p */
    public void m153894p(ChaoXingClass chaoXingClass) {
        if (chaoXingClass == null) {
            this.f138262h.setImageResource(C8207R.drawable.ic_right_arrow_gray);
            return;
        }
        this.f138260f.setText("泛雅课堂(" + chaoXingClass.getQrcode() + ")");
        m153896r();
        this.f138262h.setImageResource(C8207R.drawable.ic_curriculum_dialog_close);
    }

    /* renamed from: q */
    public void m153895q(Curriculum curriculum) {
        this.f138256b = curriculum;
    }

    /* renamed from: r */
    public final void m153896r() {
        this.f138260f.setBackgroundResource(C8207R.drawable.bg_home_channel_f5f6f7);
        m153898t(10, 10);
    }

    /* renamed from: s */
    public void m153897s(boolean isTeacher) {
        this.f138267m = isTeacher;
        m153903y();
    }

    /* renamed from: t */
    public final void m153898t(int left, int right) {
        this.f138260f.setPadding((int) C6514d.m23592a(getContext(), left), (int) C6514d.m23592a(getContext(), 5.0f), (int) C6514d.m23592a(getContext(), right), (int) C6514d.m23592a(getContext(), 5.0f));
    }

    /* renamed from: v */
    public void m153900v(d onOptionListener) {
        this.f138266l = onOptionListener;
    }

    /* renamed from: x */
    public final void m153902x(boolean enable) {
        if (enable) {
            this.f138263i.setBackgroundResource(C8207R.drawable.cloud_file_btn_down);
            this.f138263i.setClickable(true);
        } else {
            this.f138263i.setClickable(false);
            this.f138263i.setBackgroundResource(C8207R.drawable.cloud_file_ziping);
        }
    }

    /* renamed from: y */
    public void m153903y() {
        Curriculum curriculum = this.f138256b;
        if (curriculum != null) {
            if (curriculum.getHasLocationHistory() == 1) {
                this.f138259e.setVisibility(0);
            } else {
                this.f138259e.setVisibility(8);
            }
            if (C33960f.m137137m(this.f138256b.getLocation())) {
                this.f138258d.setText(this.f138256b.getLocation());
            }
        }
        if (this.f138267m) {
            this.f138260f.setHint("选择线上教学方式");
            this.f138260f.setFocusable(false);
            this.f138262h.setVisibility(0);
        } else {
            this.f138260f.setFocusable(true);
            this.f138260f.setHint("输入线上学习地址");
            this.f138262h.setVisibility(8);
        }
    }

    /* renamed from: u */
    public void m153899u(String meeting) {
        if (C33960f.m137137m(meeting)) {
            this.f138260f.setText(meeting);
            m153896r();
            this.f138262h.setImageResource(C8207R.drawable.ic_curriculum_dialog_close);
            return;
        }
        this.f138262h.setImageResource(C8207R.drawable.ic_right_arrow_gray);
    }

    /* renamed from: w */
    public void m153901w(String title) {
        if (C33960f.m137137m(title)) {
            this.f138260f.setText(title);
            m153896r();
            this.f138262h.setImageResource(C8207R.drawable.ic_curriculum_dialog_close);
            return;
        }
        this.f138262h.setImageResource(C8207R.drawable.ic_right_arrow_gray);
    }
}
