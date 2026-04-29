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
import java.util.List;
import p564f3.C32954a;
import p595g3.InterfaceC33223a;
import p595g3.InterfaceC33226d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.bigkoo.pickerview.view.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ViewOnClickListenerC5396b<T> extends C5395a implements View.OnClickListener {

    /* renamed from: r */
    public static final String f15558r = "submit";

    /* renamed from: s */
    public static final String f15559s = "cancel";

    /* renamed from: q */
    public C5398d<T> f15560q;

    /* renamed from: G */
    public void m17221G(List<T> list) {
        m17223I(list, null, null);
    }

    /* renamed from: H */
    public void m17222H(List<T> list, List<List<T>> list2) {
        m17223I(list, list2, null);
    }

    public ViewOnClickListenerC5396b(C32954a c32954a) throws Resources.NotFoundException {
        super(c32954a.f127003Q);
        this.f15541e = c32954a;
        m17217C(c32954a.f127003Q);
    }

    /* renamed from: D */
    public final void m17218D() {
        C5398d<T> c5398d = this.f15560q;
        if (c5398d != null) {
            C32954a c32954a = this.f15541e;
            c5398d.m17260n(c32954a.f127031j, c32954a.f127033k, c32954a.f127035l);
        }
    }

    /* renamed from: E */
    public void m17219E() {
        if (this.f15541e.f127013a != null) {
            int[] iArrM17255i = this.f15560q.m17255i();
            this.f15541e.f127013a.m134913a(iArrM17255i[0], iArrM17255i[1], iArrM17255i[2], this.f15549m);
        }
    }

    /* renamed from: F */
    public void m17220F(List<T> list, List<T> list2, List<T> list3) {
        this.f15560q.m17269w(false);
        this.f15560q.m17270x(list, list2, list3);
        m17218D();
    }

    /* renamed from: I */
    public void m17223I(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f15560q.m17272z(list, list2, list3);
        m17218D();
    }

    /* renamed from: J */
    public void m17224J(int i11) {
        this.f15541e.f127031j = i11;
        m17218D();
    }

    /* renamed from: K */
    public void m17225K(int i11, int i12) {
        C32954a c32954a = this.f15541e;
        c32954a.f127031j = i11;
        c32954a.f127033k = i12;
        m17218D();
    }

    /* renamed from: L */
    public void m17226L(int i11, int i12, int i13) {
        C32954a c32954a = this.f15541e;
        c32954a.f127031j = i11;
        c32954a.f127033k = i12;
        c32954a.f127035l = i13;
        m17218D();
    }

    /* renamed from: M */
    public void m17227M(String str) {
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

    /* renamed from: C */
    public final void m17217C(Context context) throws Resources.NotFoundException {
        String string;
        String string2;
        String str;
        m17210t();
        m17206p();
        m17204n();
        m17205o();
        InterfaceC33223a interfaceC33223a = this.f15541e.f127023f;
        if (interfaceC33223a == null) {
            LayoutInflater.from(context).inflate(this.f15541e.f127000N, this.f15538b);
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
        LinearLayout linearLayout = (LinearLayout) m17199i(C5394R.id.optionspicker);
        linearLayout.setBackgroundColor(this.f15541e.f127010X);
        C5398d<T> c5398d = new C5398d<>(linearLayout, this.f15541e.f127045s);
        this.f15560q = c5398d;
        InterfaceC33226d interfaceC33226d = this.f15541e.f127021e;
        if (interfaceC33226d != null) {
            c5398d.m17271y(interfaceC33226d);
        }
        this.f15560q.m17251C(this.f15541e.f127016b0);
        this.f15560q.m17265s(this.f15541e.f127038m0);
        this.f15560q.m17259m(this.f15541e.f127040n0);
        C5398d<T> c5398d2 = this.f15560q;
        C32954a c32954a = this.f15541e;
        c5398d2.m17266t(c32954a.f127025g, c32954a.f127027h, c32954a.f127029i);
        C5398d<T> c5398d3 = this.f15560q;
        C32954a c32954a2 = this.f15541e;
        c5398d3.m17252D(c32954a2.f127037m, c32954a2.f127039n, c32954a2.f127041o);
        C5398d<T> c5398d4 = this.f15560q;
        C32954a c32954a3 = this.f15541e;
        c5398d4.m17262p(c32954a3.f127042p, c32954a3.f127043q, c32954a3.f127044r);
        this.f15560q.m17253E(this.f15541e.f127034k0);
        m17213w(this.f15541e.f127030i0);
        this.f15560q.m17263q(this.f15541e.f127022e0);
        this.f15560q.m17264r(this.f15541e.f127036l0);
        this.f15560q.m17268v(this.f15541e.f127026g0);
        this.f15560q.m17250B(this.f15541e.f127018c0);
        this.f15560q.m17249A(this.f15541e.f127020d0);
        this.f15560q.m17257k(this.f15541e.f127032j0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        NBSActionInstrumentation.onClickEventEnter(view);
        String str = (String) view.getTag();
        if (str.equals("submit")) {
            m17219E();
        } else if (str.equals("cancel") && (onClickListener = this.f15541e.f127017c) != null) {
            onClickListener.onClick(view);
        }
        m17196f();
        NBSActionInstrumentation.onClickEventExit();
    }
}
