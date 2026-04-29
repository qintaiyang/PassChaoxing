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
import com.bigkoo.pickerview.C5394R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.ParseException;
import java.util.Calendar;
import p564f3.C32954a;
import p595g3.InterfaceC33223a;
import p595g3.InterfaceC33224b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.bigkoo.pickerview.view.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnClickListenerC5397c extends C5395a implements View.OnClickListener {

    /* renamed from: r */
    public static final String f15561r = "submit";

    /* renamed from: s */
    public static final String f15562s = "cancel";

    /* renamed from: q */
    public C5399e f15563q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.c$a */
    public class a implements InterfaceC33224b {
        public a() {
        }

        @Override // p595g3.InterfaceC33224b
        /* renamed from: a */
        public void mo17240a() throws ParseException {
            try {
                ViewOnClickListenerC5397c.this.f15541e.f127019d.m134914a(C5399e.f15583t.parse(ViewOnClickListenerC5397c.this.f15563q.m17305q()));
            } catch (ParseException e11) {
                e11.printStackTrace();
            }
        }
    }

    public ViewOnClickListenerC5397c(C32954a c32954a) throws Resources.NotFoundException {
        super(c32954a.f127003Q);
        this.f15541e = c32954a;
        m17229E(c32954a.f127003Q);
    }

    /* renamed from: D */
    public final void m17230D() {
        C32954a c32954a = this.f15541e;
        Calendar calendar = c32954a.f127048v;
        if (calendar == null || c32954a.f127049w == null) {
            if (calendar != null) {
                c32954a.f127047u = calendar;
                return;
            }
            Calendar calendar2 = c32954a.f127049w;
            if (calendar2 != null) {
                c32954a.f127047u = calendar2;
                return;
            }
            return;
        }
        Calendar calendar3 = c32954a.f127047u;
        if (calendar3 == null || calendar3.getTimeInMillis() < this.f15541e.f127048v.getTimeInMillis() || this.f15541e.f127047u.getTimeInMillis() > this.f15541e.f127049w.getTimeInMillis()) {
            C32954a c32954a2 = this.f15541e;
            c32954a2.f127047u = c32954a2.f127048v;
        }
    }

    /* renamed from: F */
    public final void m17231F(LinearLayout linearLayout) {
        int i11;
        C32954a c32954a = this.f15541e;
        C5399e c5399e = new C5399e(linearLayout, c32954a.f127046t, c32954a.f127002P, c32954a.f127016b0);
        this.f15563q = c5399e;
        if (this.f15541e.f127019d != null) {
            c5399e.m17296K(new a());
        }
        this.f15563q.m17291F(this.f15541e.f126987A);
        C32954a c32954a2 = this.f15541e;
        int i12 = c32954a2.f127050x;
        if (i12 != 0 && (i11 = c32954a2.f127051y) != 0 && i12 <= i11) {
            m17237L();
        }
        C32954a c32954a3 = this.f15541e;
        Calendar calendar = c32954a3.f127048v;
        if (calendar == null || c32954a3.f127049w == null) {
            if (calendar == null) {
                Calendar calendar2 = c32954a3.f127049w;
                if (calendar2 != null && calendar2.get(1) > 2100) {
                    throw new IllegalArgumentException("The endDate should not be later than 2100");
                }
                m17236K();
            } else {
                if (calendar.get(1) < 1900) {
                    throw new IllegalArgumentException("The startDate can not as early as 1900");
                }
                m17236K();
            }
        } else {
            if (calendar.getTimeInMillis() > this.f15541e.f127049w.getTimeInMillis()) {
                throw new IllegalArgumentException("startDate can't be later than endDate");
            }
            m17236K();
        }
        m17238M();
        C5399e c5399e2 = this.f15563q;
        C32954a c32954a4 = this.f15541e;
        c5399e2.m17288C(c32954a4.f126988B, c32954a4.f126989C, c32954a4.f126990D, c32954a4.f126991E, c32954a4.f126992F, c32954a4.f126993G);
        C5399e c5399e3 = this.f15563q;
        C32954a c32954a5 = this.f15541e;
        c5399e3.m17301P(c32954a5.f126994H, c32954a5.f126995I, c32954a5.f126996J, c32954a5.f126997K, c32954a5.f126998L, c32954a5.f126999M);
        this.f15563q.m17287B(this.f15541e.f127038m0);
        this.f15563q.m17309u(this.f15541e.f127040n0);
        m17213w(this.f15541e.f127030i0);
        this.f15563q.m17312x(this.f15541e.f127052z);
        this.f15563q.m17313y(this.f15541e.f127022e0);
        this.f15563q.m17314z(this.f15541e.f127036l0);
        this.f15563q.m17289D(this.f15541e.f127026g0);
        this.f15563q.m17300O(this.f15541e.f127018c0);
        this.f15563q.m17299N(this.f15541e.f127020d0);
        this.f15563q.m17307s(this.f15541e.f127032j0);
    }

    /* renamed from: G */
    public boolean m17232G() {
        return this.f15563q.m17308t();
    }

    /* renamed from: H */
    public void m17233H() throws ParseException {
        if (this.f15541e.f127015b != null) {
            try {
                this.f15541e.f127015b.m134915M(C5399e.f15583t.parse(this.f15563q.m17305q()), this.f15549m);
            } catch (ParseException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: I */
    public void m17234I(Calendar calendar) {
        this.f15541e.f127047u = calendar;
        m17238M();
    }

    /* renamed from: J */
    public void m17235J(boolean z11) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(C5399e.f15583t.parse(this.f15563q.m17305q()));
            int i11 = calendar.get(1);
            int i12 = calendar.get(2);
            int i13 = calendar.get(5);
            int i14 = calendar.get(11);
            int i15 = calendar.get(12);
            int i16 = calendar.get(13);
            this.f15563q.m17291F(z11);
            C5399e c5399e = this.f15563q;
            C32954a c32954a = this.f15541e;
            c5399e.m17288C(c32954a.f126988B, c32954a.f126989C, c32954a.f126990D, c32954a.f126991E, c32954a.f126992F, c32954a.f126993G);
            this.f15563q.m17293H(i11, i12, i13, i14, i15, i16);
        } catch (ParseException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: K */
    public final void m17236K() {
        C5399e c5399e = this.f15563q;
        C32954a c32954a = this.f15541e;
        c5399e.m17294I(c32954a.f127048v, c32954a.f127049w);
        m17230D();
    }

    /* renamed from: L */
    public final void m17237L() {
        this.f15563q.m17298M(this.f15541e.f127050x);
        this.f15563q.m17286A(this.f15541e.f127051y);
    }

    /* renamed from: N */
    public void m17239N(String str) {
        TextView textView = (TextView) m17199i(C5394R.id.tvTitle);
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // com.bigkoo.pickerview.view.C5395a
    /* renamed from: q */
    public boolean mo17207q() {
        return this.f15541e.f127028h0;
    }

    /* renamed from: E */
    private void m17229E(Context context) throws Resources.NotFoundException {
        String string;
        String string2;
        String str;
        m17210t();
        m17206p();
        m17204n();
        InterfaceC33223a interfaceC33223a = this.f15541e.f127023f;
        if (interfaceC33223a == null) {
            LayoutInflater.from(context).inflate(C5394R.layout.pickerview_time, this.f15538b);
            TextView textView = (TextView) m17199i(C5394R.id.tvTitle);
            RelativeLayout relativeLayout = (RelativeLayout) m17199i(C5394R.id.rv_topbar);
            Button button = (Button) m17199i(C5394R.id.btnSubmit);
            Button button2 = (Button) m17199i(C5394R.id.btnCancel);
            button.setTag("submit");
            button2.setTag("cancel");
            button.setOnClickListener(this);
            button2.setOnClickListener(this);
            if (TextUtils.isEmpty(this.f15541e.f127004R)) {
                string = context.getResources().getString(C5394R.string.pickerview_submit);
            } else {
                string = this.f15541e.f127004R;
            }
            button.setText(string);
            if (TextUtils.isEmpty(this.f15541e.f127005S)) {
                string2 = context.getResources().getString(C5394R.string.pickerview_cancel);
            } else {
                string2 = this.f15541e.f127005S;
            }
            button2.setText(string2);
            if (TextUtils.isEmpty(this.f15541e.f127006T)) {
                str = "";
            } else {
                str = this.f15541e.f127006T;
            }
            textView.setText(str);
            button.setTextColor(this.f15541e.f127007U);
            button2.setTextColor(this.f15541e.f127008V);
            textView.setTextColor(this.f15541e.f127009W);
            relativeLayout.setBackgroundColor(this.f15541e.f127011Y);
            button.setTextSize(this.f15541e.f127012Z);
            button2.setTextSize(this.f15541e.f127012Z);
            textView.setTextSize(this.f15541e.f127014a0);
        } else {
            interfaceC33223a.m134910a(LayoutInflater.from(context).inflate(this.f15541e.f127000N, this.f15538b));
        }
        LinearLayout linearLayout = (LinearLayout) m17199i(C5394R.id.timepicker);
        linearLayout.setBackgroundColor(this.f15541e.f127010X);
        m17231F(linearLayout);
    }

    /* renamed from: M */
    public final void m17238M() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = this.f15541e.f127047u;
        if (calendar2 == null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
            i11 = calendar.get(1);
            i12 = calendar.get(2);
            i13 = calendar.get(5);
            i14 = calendar.get(11);
            i15 = calendar.get(12);
            i16 = calendar.get(13);
        } else {
            i11 = calendar2.get(1);
            i12 = this.f15541e.f127047u.get(2);
            i13 = this.f15541e.f127047u.get(5);
            i14 = this.f15541e.f127047u.get(11);
            i15 = this.f15541e.f127047u.get(12);
            i16 = this.f15541e.f127047u.get(13);
        }
        this.f15563q.m17293H(i11, i12, i13, i14, i15, i16);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ParseException {
        View.OnClickListener onClickListener;
        NBSActionInstrumentation.onClickEventEnter(view);
        String str = (String) view.getTag();
        if (str.equals("submit")) {
            m17233H();
        } else if (str.equals("cancel") && (onClickListener = this.f15541e.f127017c) != null) {
            onClickListener.onClick(view);
        }
        m17196f();
        NBSActionInstrumentation.onClickEventExit();
    }
}
