package com.chaoxing.mobile.fanya.p229ui;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.p229ui.AddStudentFragment;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.ui.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13162a1 implements AddStudentFragment.InterfaceC12321e {

    /* renamed from: a */
    public AddStudentFragment f45097a;

    /* renamed from: b */
    public e f45098b;

    /* renamed from: c */
    public PopupWindow f45099c;

    /* renamed from: d */
    public RelativeLayout f45100d;

    /* renamed from: e */
    public ProgressBar f45101e;

    /* renamed from: f */
    public Button f45102f;

    /* renamed from: g */
    public EditText f45103g;

    /* renamed from: h */
    public Context f45104h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.a1$a */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.a1$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C13162a1 c13162a1 = C13162a1.this;
            c13162a1.m50739f(c13162a1.f45103g);
            C13162a1.this.f45099c.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.a1$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13162a1.this.f45099c != null && C13162a1.this.f45099c.isShowing()) {
                C13162a1.this.m50740g();
                C13162a1.this.f45099c.dismiss();
            }
            C13162a1 c13162a1 = C13162a1.this;
            c13162a1.m50742i(c13162a1.f45103g.getText().toString().trim());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.a1$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13162a1.this.f45099c != null && C13162a1.this.f45099c.isShowing()) {
                C13162a1.this.m50740g();
                C13162a1.this.f45099c.dismiss();
            }
            C13162a1 c13162a1 = C13162a1.this;
            c13162a1.m50742i(c13162a1.f45103g.getText().toString().trim());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.a1$e */
    public interface e {
        /* renamed from: c */
        void mo47648c();

        /* renamed from: d */
        void mo47649d(String content);
    }

    public C13162a1(AddStudentFragment fragment) {
        this.f45097a = fragment;
        this.f45104h = fragment.getContext();
        this.f45097a.m47640da(this);
    }

    /* renamed from: k */
    public void m50744k(View parentView, final e requestListener) {
        m50745l(parentView, requestListener, null);
    }

    /* renamed from: e */
    public void m50738e() {
        EditText editText = this.f45103g;
        if (editText == null || this.f45099c == null) {
            return;
        }
        m50739f(editText);
        this.f45099c.dismiss();
    }

    /* renamed from: f */
    public final void m50739f(View view) {
        ((InputMethodManager) this.f45104h.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: g */
    public final void m50740g() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f45103g.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.f45103g.getWindowToken(), 0);
        }
    }

    /* renamed from: h */
    public void m50741h() {
        m50742i(this.f45103g.getText().toString().trim());
    }

    /* renamed from: i */
    public void m50742i(String content) {
        this.f45101e.setVisibility(0);
        this.f45100d.setEnabled(false);
        this.f45102f.setEnabled(false);
        this.f45102f.setTextColor(Color.parseColor("#FF666666"));
        this.f45098b.mo47649d(content);
    }

    /* renamed from: j */
    public void m50743j(e requestListener) {
        this.f45098b = requestListener;
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.AddStudentFragment.InterfaceC12321e
    public void onComplete() {
        this.f45101e.setVisibility(4);
        this.f45100d.setEnabled(true);
        this.f45102f.setEnabled(true);
        this.f45102f.setTextColor(Color.parseColor("#FF0099FF"));
    }

    /* renamed from: l */
    public void m50745l(View parentView, final e requestListener, String content) {
        m50743j(requestListener);
        View viewInflate = LayoutInflater.from(this.f45104h).inflate(C8207R.layout.pw_join_group_request, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f45099c = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f45104h.getResources().getColor(R.color.transparent)));
        this.f45099c.setOutsideTouchable(true);
        this.f45099c.setInputMethodMode(1);
        this.f45099c.setSoftInputMode(16);
        this.f45099c.setOnDismissListener(new a());
        this.f45103g = (EditText) viewInflate.findViewById(C8207R.id.etContent);
        if (!C26117w.m106867s(content)) {
            this.f45103g.setText(content);
        }
        ((TextView) viewInflate.findViewById(C8207R.id.joinTip)).setVisibility(8);
        ((Button) viewInflate.findViewById(C8207R.id.btnNegative)).setOnClickListener(new b());
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlPositive);
        this.f45100d = relativeLayout;
        relativeLayout.setOnClickListener(new c());
        this.f45101e = (ProgressBar) viewInflate.findViewById(C8207R.id.pbLoading);
        Button button = (Button) viewInflate.findViewById(C8207R.id.btnPositive);
        this.f45102f = button;
        button.setText(C8207R.string.sure);
        this.f45102f.setOnClickListener(new d());
        this.f45099c.showAtLocation(parentView, 17, 0, 0);
        C6778g.m24682d().m24684b(this.f45099c);
    }

    public C13162a1(Context mContext) {
        this.f45104h = mContext;
    }
}
