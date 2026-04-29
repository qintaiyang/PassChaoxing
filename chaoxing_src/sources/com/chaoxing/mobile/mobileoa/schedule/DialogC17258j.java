package com.chaoxing.mobile.mobileoa.schedule;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC17258j extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public Context f61647a;

    /* renamed from: b */
    public TextView f61648b;

    /* renamed from: c */
    public TextView f61649c;

    /* renamed from: d */
    public EditText f61650d;

    /* renamed from: e */
    public b f61651e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.j$a */
    public class a implements InterfaceC17251c {
        public a() {
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.InterfaceC17251c
        /* renamed from: b */
        public void mo66780b(int sid) {
        }

        @Override // com.chaoxing.mobile.mobileoa.schedule.InterfaceC17251c
        /* renamed from: a */
        public void mo66779a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.j$b */
    public interface b {
        /* renamed from: b */
        void mo66853b(ScheduleLabelInfo info, boolean isHas);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.j$c */
    public class c implements TextWatcher {
        public c() {
        }

        public /* synthetic */ c(DialogC17258j dialogC17258j, a aVar) {
            this();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11.toString().length() > 16) {
                Context context = DialogC17258j.this.f61647a;
                C6518a.m23606k(context, context.getResources().getString(C8207R.string.schedule_max_length_tip)).m23623s();
                s11.delete(16, s11.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    public DialogC17258j(Context context) {
        this(context, C8207R.style.schedule_common_dialog_style);
    }

    public DialogC17258j(Context context, int themeResId) {
        super(context, themeResId);
        this.f61647a = context;
        View viewInflate = getLayoutInflater().inflate(C8207R.layout.dialog_scheduel_add_label_layout, (ViewGroup) null);
        requestWindowFeature(1);
        m66850b();
        m66851c(viewInflate);
        setContentView(viewInflate);
    }

    /* renamed from: a */
    public static void m66849a(EditText mEditText, Context mContext) {
        ((InputMethodManager) mContext.getSystemService("input_method")).hideSoftInputFromWindow(mEditText.getWindowToken(), 0);
    }

    /* renamed from: c */
    public void m66851c(View view) {
        this.f61648b = (TextView) view.findViewById(C8207R.id.add_label_cancle);
        this.f61649c = (TextView) view.findViewById(C8207R.id.add_label_ok);
        EditText editText = (EditText) view.findViewById(C8207R.id.add_label_content);
        this.f61650d = editText;
        editText.addTextChangedListener(new c(this, null));
        this.f61648b.setOnClickListener(this);
        this.f61649c.setOnClickListener(this);
    }

    /* renamed from: d */
    public void m66852d(b addLabelListener) {
        this.f61651e = addLabelListener;
    }

    /* renamed from: b */
    public void m66850b() {
        Window window = getWindow();
        window.setGravity(17);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Throwable {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.add_label_cancle) {
            dismiss();
        } else if (id2 == C8207R.id.add_label_ok) {
            if (C26117w.m106865q(this.f61650d.getText().toString().trim())) {
                Context context = this.f61647a;
                C6518a.m23606k(context, context.getResources().getString(C8207R.string.schedule_empty_label)).m23623s();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            ScheduleLabelInfo scheduleLabelInfoM66837s = C17255g.m66790i(getContext()).m66837s(this.f61650d.getText().toString(), AccountManager.m97946E().m97969F().getUid());
            if (scheduleLabelInfoM66837s == null) {
                ScheduleLabelInfo scheduleLabelInfo = new ScheduleLabelInfo(this.f61650d.getText().toString());
                scheduleLabelInfo.setAccount(AccountManager.m97946E().m97969F().getUid());
                scheduleLabelInfo.setCreattime(System.currentTimeMillis());
                int iM66802L = C17255g.m66790i(getContext()).m66802L(scheduleLabelInfo);
                if (iM66802L == -1) {
                    C6335d.m22919d().mo22909i("scheduleLabel", "标签插入失败");
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else {
                    scheduleLabelInfo.setCid(iM66802L);
                    if (C33960f.m137136l(this.f61647a)) {
                        C17265q.m66889a(getContext(), scheduleLabelInfo, new a());
                    }
                    this.f61651e.mo66853b(scheduleLabelInfo, false);
                }
            } else {
                int iM66832n = C17255g.m66790i(getContext()).m66832n(scheduleLabelInfoM66837s.getCid());
                if (iM66832n == 3 && scheduleLabelInfoM66837s.getSid() != 0) {
                    C17255g.m66790i(getContext()).m66809S(scheduleLabelInfoM66837s.getCid(), 0);
                } else if (iM66832n == 3 && scheduleLabelInfoM66837s.getSid() == 0) {
                    C17255g.m66790i(getContext()).m66809S(scheduleLabelInfoM66837s.getCid(), 1);
                }
                this.f61651e.mo66853b(scheduleLabelInfoM66837s, true);
            }
            m66849a(this.f61650d, this.f61647a);
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
