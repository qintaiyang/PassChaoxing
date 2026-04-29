package com.chaoxing.mobile.study.home.mainpage2.weilaitong;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p1128yn.C41678i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FutureTongHeader extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f83316a;

    /* renamed from: b */
    public View f83317b;

    /* renamed from: c */
    public View f83318c;

    /* renamed from: d */
    public View f83319d;

    /* renamed from: e */
    public TextView f83320e;

    /* renamed from: f */
    public TextView f83321f;

    /* renamed from: g */
    public TextView f83322g;

    /* renamed from: h */
    public TextView f83323h;

    /* renamed from: i */
    public ImageView f83324i;

    /* renamed from: j */
    public ImageView f83325j;

    /* renamed from: k */
    public ImageView f83326k;

    /* renamed from: l */
    public ImageView f83327l;

    /* renamed from: m */
    public List<C41678i> f83328m;

    /* renamed from: n */
    public InterfaceC22571a f83329n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureTongHeader$a */
    public interface InterfaceC22571a {
        /* renamed from: a */
        void mo90261a(C41678i func);
    }

    public FutureTongHeader(Context context) {
        this(context, null);
    }

    public FutureTongHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public static GradientDrawable m90267b(Context context, String color) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(C6514d.m23592a(context, 8.0f));
        gradientDrawable.setColor(Color.parseColor(color));
        return gradientDrawable;
    }

    private void setFunc2UI(C41678i func) {
        this.f83321f.setText(func.m168831b());
        this.f83325j.setImageResource(func.m168830a());
    }

    private void setFunc3UI(C41678i func) {
        this.f83322g.setText(func.m168831b());
        this.f83326k.setImageResource(func.m168830a());
    }

    private void setFunc4UI(C41678i func) {
        this.f83323h.setText(func.m168831b());
        this.f83327l.setImageResource(func.m168830a());
    }

    private void setFuncUI(C41678i func) {
        this.f83320e.setText(func.m168831b());
        this.f83324i.setImageResource(func.m168830a());
    }

    /* renamed from: a */
    public final void m90268a(int index) {
        InterfaceC22571a interfaceC22571a;
        if (index < 0 || index >= this.f83328m.size() || (interfaceC22571a = this.f83329n) == null) {
            return;
        }
        interfaceC22571a.mo90261a(this.f83328m.get(index));
    }

    public void setData(List<C41678i> funcList) {
        if (funcList == null || funcList.size() < 4) {
            return;
        }
        this.f83328m.clear();
        this.f83328m.addAll(funcList);
        setFuncUI(this.f83328m.get(0));
        setFunc2UI(this.f83328m.get(1));
        setFunc3UI(this.f83328m.get(2));
        setFunc4UI(this.f83328m.get(3));
    }

    public void setOnFuncClickListener(InterfaceC22571a onFuncClickListener) {
        this.f83329n = onFuncClickListener;
    }

    public FutureTongHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f83328m = new ArrayList();
        m90269c();
    }

    /* renamed from: c */
    public final void m90269c() {
        View.inflate(getContext(), C8207R.layout.view_future_tong_header, this);
        this.f83316a = findViewById(C8207R.id.rl_func);
        this.f83317b = findViewById(C8207R.id.rl_func2);
        this.f83318c = findViewById(C8207R.id.rl_func3);
        this.f83319d = findViewById(C8207R.id.rl_func4);
        this.f83320e = (TextView) findViewById(C8207R.id.tv_func);
        this.f83321f = (TextView) findViewById(C8207R.id.tv_func2);
        this.f83322g = (TextView) findViewById(C8207R.id.tv_func3);
        this.f83323h = (TextView) findViewById(C8207R.id.tv_func4);
        this.f83324i = (ImageView) findViewById(C8207R.id.iv_func);
        this.f83325j = (ImageView) findViewById(C8207R.id.iv_func2);
        this.f83326k = (ImageView) findViewById(C8207R.id.iv_func3);
        this.f83327l = (ImageView) findViewById(C8207R.id.iv_func4);
        this.f83316a.setBackground(m90267b(getContext(), "#FFECED"));
        this.f83317b.setBackground(m90267b(getContext(), "#E0F6FF"));
        this.f83318c.setBackground(m90267b(getContext(), "#E4EEFF"));
        this.f83319d.setBackground(m90267b(getContext(), "#FFF4EA"));
        this.f83316a.setOnClickListener(this);
        this.f83317b.setOnClickListener(this);
        this.f83318c.setOnClickListener(this);
        this.f83319d.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f83316a) {
            m90268a(0);
        } else if (v11 == this.f83317b) {
            m90268a(1);
        } else if (v11 == this.f83318c) {
            m90268a(2);
        } else if (v11 == this.f83319d) {
            m90268a(3);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
