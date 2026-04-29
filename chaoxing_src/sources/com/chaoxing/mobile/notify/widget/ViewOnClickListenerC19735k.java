package com.chaoxing.mobile.notify.widget;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.notify.IssuingArray;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.notify.widget.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC19735k extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public TextView f72552a;

    /* renamed from: b */
    public TextView f72553b;

    /* renamed from: c */
    public ScrollView f72554c;

    /* renamed from: d */
    public ViewGroup f72555d;

    /* renamed from: e */
    public final LayoutInflater f72556e;

    /* renamed from: f */
    public Context f72557f;

    /* renamed from: g */
    public List<IssuingArray> f72558g;

    /* renamed from: h */
    public List<View> f72559h = new ArrayList();

    /* renamed from: i */
    public List<View> f72560i = new ArrayList();

    /* renamed from: j */
    public IssuingArray f72561j;

    /* renamed from: k */
    public b f72562k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.k$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            String str;
            int i11;
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIndexOfChild = ViewOnClickListenerC19735k.this.f72555d.indexOfChild(v11);
            ViewOnClickListenerC19735k viewOnClickListenerC19735k = ViewOnClickListenerC19735k.this;
            viewOnClickListenerC19735k.f72561j = (IssuingArray) viewOnClickListenerC19735k.f72558g.get(iIndexOfChild);
            for (int i12 = 0; i12 < ViewOnClickListenerC19735k.this.f72560i.size(); i12++) {
                View view = (View) ViewOnClickListenerC19735k.this.f72560i.get(i12);
                if (i12 == iIndexOfChild) {
                    str = "#FFF9FAFC";
                } else {
                    str = "#FFFFFFFF";
                }
                view.setBackgroundColor(Color.parseColor(str));
                View view2 = (View) ViewOnClickListenerC19735k.this.f72559h.get(i12);
                if (i12 == iIndexOfChild) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                view2.setVisibility(i11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.k$b */
    public interface b {
        /* renamed from: a */
        void m77736a(IssuingArray info);
    }

    /* renamed from: f */
    public final void m77733f(View view) {
        this.f72552a = (TextView) view.findViewById(C8207R.id.tv_cancel);
        this.f72553b = (TextView) view.findViewById(C8207R.id.tv_send);
        this.f72554c = (ScrollView) view.findViewById(C8207R.id.scrollView);
        this.f72555d = (ViewGroup) view.findViewById(C8207R.id.ll_container);
        this.f72552a.setOnClickListener(this);
        this.f72553b.setOnClickListener(this);
        m77734g();
    }

    /* renamed from: g */
    public final void m77734g() {
        if (this.f72558g != null) {
            ViewGroup.LayoutParams layoutParams = this.f72554c.getLayoutParams();
            int height = (int) (((C6515e.m23597b(C6515e.m23600e(this.f72557f)).getHeight() / 2) - C6515e.m23599d(this.f72557f)) - C6514d.m23592a(this.f72557f, 136.0f));
            int size = (int) (this.f72558g.size() * (C6514d.m23592a(this.f72557f, 56.0f) + 1.0f));
            if (size < height) {
                layoutParams.height = size;
            } else {
                layoutParams.height = height;
            }
            this.f72554c.setLayoutParams(layoutParams);
            for (IssuingArray issuingArray : this.f72558g) {
                View viewInflate = this.f72556e.inflate(C8207R.layout.item_select_func_dept, (ViewGroup) null);
                ((TextView) viewInflate.findViewById(C8207R.id.tv_name)).setText(issuingArray.getName());
                ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.iv_select);
                if (issuingArray.getCheck() == 1) {
                    viewInflate.setBackgroundColor(Color.parseColor("#FFF9FAFC"));
                    imageView.setVisibility(0);
                    this.f72561j = issuingArray;
                }
                this.f72560i.add(viewInflate);
                this.f72559h.add(imageView);
                viewInflate.setOnClickListener(new a());
                this.f72555d.addView(viewInflate);
            }
        }
    }

    /* renamed from: h */
    public void m77735h(b onItemClickListener) {
        this.f72562k = onItemClickListener;
    }

    public ViewOnClickListenerC19735k(Context context, List<IssuingArray> itemList) {
        this.f72556e = LayoutInflater.from(context);
        this.f72557f = context;
        this.f72558g = itemList;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.layout_select_func_dept_popup, (ViewGroup) null);
        m77733f(viewInflate);
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f72552a)) {
            dismiss();
        } else if (v11.equals(this.f72553b)) {
            dismiss();
            b bVar = this.f72562k;
            if (bVar != null) {
                bVar.m77736a(this.f72561j);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
