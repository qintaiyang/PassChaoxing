package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class StatisticsHeaderView extends RelativeLayout {

    /* renamed from: a */
    public TextView f74330a;

    /* renamed from: b */
    public TextView f74331b;

    /* renamed from: c */
    public TextView f74332c;

    /* renamed from: d */
    public InterfaceC20175a f74333d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.StatisticsHeaderView$a */
    public interface InterfaceC20175a {
        /* renamed from: a */
        void m79961a();

        /* renamed from: b */
        void m79962b();
    }

    public StatisticsHeaderView(Context context) {
        super(context);
        m79953c();
    }

    /* renamed from: d */
    public StatisticsHeaderView m79954d(CharSequence summary1) {
        this.f74331b.setText(summary1);
        return this;
    }

    /* renamed from: e */
    public StatisticsHeaderView m79955e(CharSequence summary2) {
        this.f74332c.setText(summary2);
        return this;
    }

    /* renamed from: f */
    public StatisticsHeaderView m79956f(int resId) {
        this.f74330a.setText(resId);
        return this;
    }

    /* renamed from: g */
    public StatisticsHeaderView m79957g(CharSequence title) {
        this.f74330a.setText(title);
        return this;
    }

    /* renamed from: h */
    public StatisticsHeaderView m79958h(int colorId) {
        this.f74330a.setTextColor(getContext().getResources().getColor(colorId));
        return this;
    }

    /* renamed from: i */
    public StatisticsHeaderView m79959i(float size) {
        this.f74330a.setTextSize(size);
        return this;
    }

    /* renamed from: j */
    public void m79960j(boolean visible) {
        this.f74332c.setVisibility(visible ? 0 : 8);
    }

    public void setOnStatisticsHeaderListener(InterfaceC20175a onStatisticsHeaderListener) {
        this.f74333d = onStatisticsHeaderListener;
    }

    public StatisticsHeaderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m79953c();
    }

    /* renamed from: a */
    public static /* synthetic */ void m79951a(StatisticsHeaderView statisticsHeaderView, View view) {
        statisticsHeaderView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC20175a interfaceC20175a = statisticsHeaderView.f74333d;
        if (interfaceC20175a != null) {
            interfaceC20175a.m79962b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b */
    public static /* synthetic */ void m79952b(StatisticsHeaderView statisticsHeaderView, View view) {
        statisticsHeaderView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC20175a interfaceC20175a = statisticsHeaderView.f74333d;
        if (interfaceC20175a != null) {
            interfaceC20175a.m79961a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public final void m79953c() {
        View.inflate(getContext(), C8207R.layout.view_statistics_header, this);
        setBackgroundColor(getContext().getResources().getColor(C8207R.color.out_bg));
        setPadding((int) C6514d.m23592a(getContext(), 16.0f), (int) C6514d.m23592a(getContext(), 8.0f), (int) C6514d.m23592a(getContext(), 11.0f), (int) C6514d.m23592a(getContext(), 8.0f));
        this.f74330a = (TextView) findViewById(C8207R.id.left_text);
        TextView textView = (TextView) findViewById(C8207R.id.summary1);
        this.f74331b = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StatisticsHeaderView.m79952b(this.f74542a, view);
            }
        });
        TextView textView2 = (TextView) findViewById(C8207R.id.summary2);
        this.f74332c = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StatisticsHeaderView.m79951a(this.f74544a, view);
            }
        });
    }

    public StatisticsHeaderView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m79953c();
    }
}
