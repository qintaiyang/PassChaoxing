package com.yanzhenjie.recyclerview.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import com.yanzhenjie.recyclerview.p494x.C32265R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DefaultLoadMoreView extends LinearLayout implements SwipeRecyclerView.InterfaceC32250h, View.OnClickListener {

    /* renamed from: a */
    public ProgressBar f124483a;

    /* renamed from: b */
    public TextView f124484b;

    /* renamed from: c */
    public SwipeRecyclerView.InterfaceC32249g f124485c;

    public DefaultLoadMoreView(Context context) {
        this(context, null);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32250h
    /* renamed from: f */
    public void mo31684f() {
        setVisibility(0);
        this.f124483a.setVisibility(0);
        this.f124484b.setVisibility(0);
        this.f124484b.setText(C32265R.string.x_recycler_load_more_message);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32250h
    /* renamed from: h */
    public void mo31686h(int i11, String str) {
        setVisibility(0);
        this.f124483a.setVisibility(8);
        this.f124484b.setVisibility(0);
        TextView textView = this.f124484b;
        if (TextUtils.isEmpty(str)) {
            str = getContext().getString(C32265R.string.x_recycler_load_error);
        }
        textView.setText(str);
    }

    public DefaultLoadMoreView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setGravity(17);
        setVisibility(8);
        setMinimumHeight((int) ((getResources().getDisplayMetrics().density * 60.0f) + 0.5d));
        View.inflate(getContext(), C32265R.layout.x_recycler_view_load_more, this);
        this.f124483a = (ProgressBar) findViewById(C32265R.id.progress_bar);
        this.f124484b = (TextView) findViewById(C32265R.id.tv_load_more_message);
        setOnClickListener(this);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32250h
    /* renamed from: a */
    public void mo31679a(SwipeRecyclerView.InterfaceC32249g interfaceC32249g) {
        this.f124485c = interfaceC32249g;
        setVisibility(0);
        this.f124483a.setVisibility(8);
        this.f124484b.setVisibility(0);
        this.f124484b.setText(C32265R.string.x_recycler_click_load_more);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32250h
    /* renamed from: g */
    public void mo31685g(boolean z11, boolean z12) {
        if (z12) {
            setVisibility(4);
            return;
        }
        setVisibility(0);
        if (z11) {
            this.f124483a.setVisibility(8);
            this.f124484b.setVisibility(0);
            this.f124484b.setText(C32265R.string.x_recycler_data_empty);
        } else {
            this.f124483a.setVisibility(8);
            this.f124484b.setVisibility(0);
            this.f124484b.setText(C32265R.string.x_recycler_more_not);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        SwipeRecyclerView.InterfaceC32249g interfaceC32249g = this.f124485c;
        if (interfaceC32249g != null) {
            interfaceC32249g.mo26576b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
