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
import java.text.ParseException;
import java.util.Calendar;
import p204f3.C5838a;
import p215g3.InterfaceC5892a;
import p215g3.InterfaceC5893b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.bigkoo.pickerview.view.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnClickListenerC4871c extends C4869a implements View.OnClickListener {

    /* renamed from: r */
    public static final String f13834r = "submit";

    /* renamed from: s */
    public static final String f13835s = "cancel";

    /* renamed from: q */
    public C4873e f13836q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.c$a */
    public class a implements InterfaceC5893b {
        public a() {
        }

        @Override // p215g3.InterfaceC5893b
        /* renamed from: a */
        public void mo13959a() throws ParseException {
            try {
                ViewOnClickListenerC4871c.this.f13814e.f18371d.m19903a(C4873e.f13856t.parse(ViewOnClickListenerC4871c.this.f13836q.m14030q()));
            } catch (ParseException e10) {
                e10.printStackTrace();
            }
        }
    }

    public ViewOnClickListenerC4871c(C5838a c5838a) throws Resources.NotFoundException {
        super(c5838a.f18355Q);
        this.f13814e = c5838a;
        m13948E(c5838a.f18355Q);
    }

    /* renamed from: D */
    public final void m13949D() {
        C5838a c5838a = this.f13814e;
        Calendar calendar = c5838a.f18400v;
        if (calendar == null || c5838a.f18401w == null) {
            if (calendar != null) {
                c5838a.f18399u = calendar;
                return;
            }
            Calendar calendar2 = c5838a.f18401w;
            if (calendar2 != null) {
                c5838a.f18399u = calendar2;
                return;
            }
            return;
        }
        Calendar calendar3 = c5838a.f18399u;
        if (calendar3 == null || calendar3.getTimeInMillis() < this.f13814e.f18400v.getTimeInMillis() || this.f13814e.f18399u.getTimeInMillis() > this.f13814e.f18401w.getTimeInMillis()) {
            C5838a c5838a2 = this.f13814e;
            c5838a2.f18399u = c5838a2.f18400v;
        }
    }

    /* renamed from: F */
    public final void m13950F(LinearLayout linearLayout) {
        int i9;
        C5838a c5838a = this.f13814e;
        C4873e c4873e = new C4873e(linearLayout, c5838a.f18398t, c5838a.f18354P, c5838a.f18368b0);
        this.f13836q = c4873e;
        if (this.f13814e.f18371d != null) {
            c4873e.m14021K(new a());
        }
        this.f13836q.m14016F(this.f13814e.f18339A);
        C5838a c5838a2 = this.f13814e;
        int i10 = c5838a2.f18402x;
        if (i10 != 0 && (i9 = c5838a2.f18403y) != 0 && i10 <= i9) {
            m13956L();
        }
        C5838a c5838a3 = this.f13814e;
        Calendar calendar = c5838a3.f18400v;
        if (calendar == null || c5838a3.f18401w == null) {
            if (calendar == null) {
                Calendar calendar2 = c5838a3.f18401w;
                if (calendar2 != null && calendar2.get(1) > 2100) {
                    throw new IllegalArgumentException("The endDate should not be later than 2100");
                }
                m13955K();
            } else {
                if (calendar.get(1) < 1900) {
                    throw new IllegalArgumentException("The startDate can not as early as 1900");
                }
                m13955K();
            }
        } else {
            if (calendar.getTimeInMillis() > this.f13814e.f18401w.getTimeInMillis()) {
                throw new IllegalArgumentException("startDate can't be later than endDate");
            }
            m13955K();
        }
        m13957M();
        C4873e c4873e2 = this.f13836q;
        C5838a c5838a4 = this.f13814e;
        c4873e2.m14013C(c5838a4.f18340B, c5838a4.f18341C, c5838a4.f18342D, c5838a4.f18343E, c5838a4.f18344F, c5838a4.f18345G);
        C4873e c4873e3 = this.f13836q;
        C5838a c5838a5 = this.f13814e;
        c4873e3.m14026P(c5838a5.f18346H, c5838a5.f18347I, c5838a5.f18348J, c5838a5.f18349K, c5838a5.f18350L, c5838a5.f18351M);
        this.f13836q.m14012B(this.f13814e.f18390m0);
        this.f13836q.m14034u(this.f13814e.f18392n0);
        m13932w(this.f13814e.f18382i0);
        this.f13836q.m14037x(this.f13814e.f18404z);
        this.f13836q.m14038y(this.f13814e.f18374e0);
        this.f13836q.m14039z(this.f13814e.f18388l0);
        this.f13836q.m14014D(this.f13814e.f18378g0);
        this.f13836q.m14025O(this.f13814e.f18370c0);
        this.f13836q.m14024N(this.f13814e.f18372d0);
        this.f13836q.m14032s(this.f13814e.f18384j0);
    }

    /* renamed from: G */
    public boolean m13951G() {
        return this.f13836q.m14033t();
    }

    /* renamed from: H */
    public void m13952H() throws ParseException {
        if (this.f13814e.f18367b != null) {
            try {
                this.f13814e.f18367b.m19904M(C4873e.f13856t.parse(this.f13836q.m14030q()), this.f13822m);
            } catch (ParseException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* renamed from: I */
    public void m13953I(Calendar calendar) {
        this.f13814e.f18399u = calendar;
        m13957M();
    }

    /* renamed from: J */
    public void m13954J(boolean z9) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(C4873e.f13856t.parse(this.f13836q.m14030q()));
            int i9 = calendar.get(1);
            int i10 = calendar.get(2);
            int i11 = calendar.get(5);
            int i12 = calendar.get(11);
            int i13 = calendar.get(12);
            int i14 = calendar.get(13);
            this.f13836q.m14016F(z9);
            C4873e c4873e = this.f13836q;
            C5838a c5838a = this.f13814e;
            c4873e.m14013C(c5838a.f18340B, c5838a.f18341C, c5838a.f18342D, c5838a.f18343E, c5838a.f18344F, c5838a.f18345G);
            this.f13836q.m14018H(i9, i10, i11, i12, i13, i14);
        } catch (ParseException e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: K */
    public final void m13955K() {
        C4873e c4873e = this.f13836q;
        C5838a c5838a = this.f13814e;
        c4873e.m14019I(c5838a.f18400v, c5838a.f18401w);
        m13949D();
    }

    /* renamed from: L */
    public final void m13956L() {
        this.f13836q.m14023M(this.f13814e.f18402x);
        this.f13836q.m14011A(this.f13814e.f18403y);
    }

    /* renamed from: N */
    public void m13958N(String str) {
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

    /* renamed from: E */
    private void m13948E(Context context) throws Resources.NotFoundException {
        String string;
        String string2;
        String str;
        m13929t();
        m13925p();
        m13923n();
        InterfaceC5892a interfaceC5892a = this.f13814e.f18375f;
        if (interfaceC5892a == null) {
            LayoutInflater.from(context).inflate(C4868R.layout.pickerview_time, this.f13811b);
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
        LinearLayout linearLayout = (LinearLayout) m13918i(C4868R.id.timepicker);
        linearLayout.setBackgroundColor(this.f13814e.f18362X);
        m13950F(linearLayout);
    }

    /* renamed from: M */
    public final void m13957M() {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = this.f13814e.f18399u;
        if (calendar2 == null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
            i9 = calendar.get(1);
            i10 = calendar.get(2);
            i11 = calendar.get(5);
            i12 = calendar.get(11);
            i13 = calendar.get(12);
            i14 = calendar.get(13);
        } else {
            i9 = calendar2.get(1);
            i10 = this.f13814e.f18399u.get(2);
            i11 = this.f13814e.f18399u.get(5);
            i12 = this.f13814e.f18399u.get(11);
            i13 = this.f13814e.f18399u.get(12);
            i14 = this.f13814e.f18399u.get(13);
        }
        this.f13836q.m14018H(i9, i10, i11, i12, i13, i14);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ParseException {
        View.OnClickListener onClickListener;
        NBSActionInstrumentation.onClickEventEnter(view);
        String str = (String) view.getTag();
        if (str.equals("submit")) {
            m13952H();
        } else if (str.equals("cancel") && (onClickListener = this.f13814e.f18369c) != null) {
            onClickListener.onClick(view);
        }
        m13915f();
        NBSActionInstrumentation.onClickEventExit();
    }
}
