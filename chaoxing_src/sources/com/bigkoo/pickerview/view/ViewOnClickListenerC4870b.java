package com.bigkoo.pickerview.view;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bigkoo.pickerview.C4868R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p204f3.C5838a;
import p215g3.InterfaceC5892a;
import p215g3.InterfaceC5895d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.bigkoo.pickerview.view.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnClickListenerC4870b<T> extends C4869a implements View.OnClickListener {

    /* renamed from: r */
    public static final String f13831r = "submit";

    /* renamed from: s */
    public static final String f13832s = "cancel";

    /* renamed from: q */
    public C4872d<T> f13833q;

    /* renamed from: G */
    public void m13940G(List<T> list) {
        m13942I(list, null, null);
    }

    /* renamed from: H */
    public void m13941H(List<T> list, List<List<T>> list2) {
        m13942I(list, list2, null);
    }

    public ViewOnClickListenerC4870b(C5838a c5838a) throws Resources.NotFoundException {
        super(c5838a.f18355Q);
        this.f13814e = c5838a;
        m13936C(c5838a.f18355Q);
    }

    /* renamed from: D */
    public final void m13937D() {
        C4872d<T> c4872d = this.f13833q;
        if (c4872d != null) {
            C5838a c5838a = this.f13814e;
            c4872d.m13979n(c5838a.f18383j, c5838a.f18385k, c5838a.f18387l);
        }
    }

    /* renamed from: E */
    public void m13938E() {
        if (this.f13814e.f18365a != null) {
            int[] iArrM13974i = this.f13833q.m13974i();
            this.f13814e.f18365a.m19902a(iArrM13974i[0], iArrM13974i[1], iArrM13974i[2], this.f13822m);
        }
    }

    /* renamed from: F */
    public void m13939F(List<T> list, List<T> list2, List<T> list3) {
        this.f13833q.m13988w(false);
        this.f13833q.m13989x(list, list2, list3);
        m13937D();
    }

    /* renamed from: I */
    public void m13942I(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f13833q.m13991z(list, list2, list3);
        m13937D();
    }

    /* renamed from: J */
    public void m13943J(int i9) {
        this.f13814e.f18383j = i9;
        m13937D();
    }

    /* renamed from: K */
    public void m13944K(int i9, int i10) {
        C5838a c5838a = this.f13814e;
        c5838a.f18383j = i9;
        c5838a.f18385k = i10;
        m13937D();
    }

    /* renamed from: L */
    public void m13945L(int i9, int i10, int i11) {
        C5838a c5838a = this.f13814e;
        c5838a.f18383j = i9;
        c5838a.f18385k = i10;
        c5838a.f18387l = i11;
        m13937D();
    }

    /* renamed from: M */
    public void m13946M(String str) {
        TextView textView = (TextView) m13918i(C4868R.id.tvTitle);
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // com.bigkoo.pickerview.view.C4869a
    /* renamed from: q */
    public boolean mo13926q() {
        return this.f13814e.f18380h0;
    }

    /* renamed from: C */
    public final void m13936C(Context context) throws Resources.NotFoundException {
        String string;
        String string2;
        String str;
        m13929t();
        m13925p();
        m13923n();
        m13924o();
        InterfaceC5892a interfaceC5892a = this.f13814e.f18375f;
        if (interfaceC5892a == null) {
            LayoutInflater.from(context).inflate(this.f13814e.f18352N, this.f13811b);
            TextView textView = (TextView) m13918i(C4868R.id.tvTitle);
            RelativeLayout relativeLayout = (RelativeLayout) m13918i(C4868R.id.rv_topbar);
            Button button = (Button) m13918i(C4868R.id.btnSubmit);
            Button button2 = (Button) m13918i(C4868R.id.btnCancel);
            button.setTag("submit");
            button2.setTag("cancel");
            button.setOnClickListener(this);
            button2.setOnClickListener(this);
            if (TextUtils.isEmpty(this.f13814e.f18356R)) {
                string = context.getResources().getString(C4868R.string.pickerview_submit);
            } else {
                string = this.f13814e.f18356R;
            }
            button.setText(string);
            if (TextUtils.isEmpty(this.f13814e.f18357S)) {
                string2 = context.getResources().getString(C4868R.string.pickerview_cancel);
            } else {
                string2 = this.f13814e.f18357S;
            }
            button2.setText(string2);
            if (TextUtils.isEmpty(this.f13814e.f18358T)) {
                str = "";
            } else {
                str = this.f13814e.f18358T;
            }
            textView.setText(str);
            button.setTextColor(this.f13814e.f18359U);
            button2.setTextColor(this.f13814e.f18360V);
            textView.setTextColor(this.f13814e.f18361W);
            relativeLayout.setBackgroundColor(this.f13814e.f18363Y);
            button.setTextSize(this.f13814e.f18364Z);
            button2.setTextSize(this.f13814e.f18364Z);
            textView.setTextSize(this.f13814e.f18366a0);
        } else {
            interfaceC5892a.m19899a(LayoutInflater.from(context).inflate(this.f13814e.f18352N, this.f13811b));
        }
        LinearLayout linearLayout = (LinearLayout) m13918i(C4868R.id.optionspicker);
        linearLayout.setBackgroundColor(this.f13814e.f18362X);
        C4872d<T> c4872d = new C4872d<>(linearLayout, this.f13814e.f18397s);
        this.f13833q = c4872d;
        InterfaceC5895d interfaceC5895d = this.f13814e.f18373e;
        if (interfaceC5895d != null) {
            c4872d.m13990y(interfaceC5895d);
        }
        this.f13833q.m13970C(this.f13814e.f18368b0);
        this.f13833q.m13984s(this.f13814e.f18390m0);
        this.f13833q.m13978m(this.f13814e.f18392n0);
        C4872d<T> c4872d2 = this.f13833q;
        C5838a c5838a = this.f13814e;
        c4872d2.m13985t(c5838a.f18377g, c5838a.f18379h, c5838a.f18381i);
        C4872d<T> c4872d3 = this.f13833q;
        C5838a c5838a2 = this.f13814e;
        c4872d3.m13971D(c5838a2.f18389m, c5838a2.f18391n, c5838a2.f18393o);
        C4872d<T> c4872d4 = this.f13833q;
        C5838a c5838a3 = this.f13814e;
        c4872d4.m13981p(c5838a3.f18394p, c5838a3.f18395q, c5838a3.f18396r);
        this.f13833q.m13972E(this.f13814e.f18386k0);
        m13932w(this.f13814e.f18382i0);
        this.f13833q.m13982q(this.f13814e.f18374e0);
        this.f13833q.m13983r(this.f13814e.f18388l0);
        this.f13833q.m13987v(this.f13814e.f18378g0);
        this.f13833q.m13969B(this.f13814e.f18370c0);
        this.f13833q.m13968A(this.f13814e.f18372d0);
        this.f13833q.m13976k(this.f13814e.f18384j0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        NBSActionInstrumentation.onClickEventEnter(view);
        String str = (String) view.getTag();
        if (str.equals("submit")) {
            m13938E();
        } else if (str.equals("cancel") && (onClickListener = this.f13814e.f18369c) != null) {
            onClickListener.onClick(view);
        }
        m13915f();
        NBSActionInstrumentation.onClickEventExit();
    }
}
