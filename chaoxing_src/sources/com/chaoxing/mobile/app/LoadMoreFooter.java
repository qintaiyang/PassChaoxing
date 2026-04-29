package com.chaoxing.mobile.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LoadMoreFooter extends RelativeLayout implements SwipeRecyclerView.InterfaceC32250h, View.OnClickListener {

    /* renamed from: g */
    public static final int f27013g = 0;

    /* renamed from: h */
    public static final int f27014h = 1;

    /* renamed from: a */
    public int f27015a;

    /* renamed from: b */
    public boolean f27016b;

    /* renamed from: c */
    public View f27017c;

    /* renamed from: d */
    public ProgressBar f27018d;

    /* renamed from: e */
    public TextView f27019e;

    /* renamed from: f */
    public SwipeRecyclerView.InterfaceC32249g f27020f;

    public LoadMoreFooter(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public void m31682d() {
        this.f27015a = 0;
        this.f27016b = true;
        this.f27018d.setVisibility(8);
        this.f27019e.setText("加载失败(>_<)~~");
        m31683e();
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32250h
    /* renamed from: f */
    public void mo31684f() {
        this.f27015a = 1;
        this.f27018d.setVisibility(0);
        this.f27019e.setText(C25727R.string.public_list_loading_hint);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32250h
    /* renamed from: g */
    public void mo31685g(boolean dataEmpty, boolean hasMore) {
        this.f27015a = 0;
        this.f27016b = hasMore;
        this.f27018d.setVisibility(8);
        if (!hasMore) {
            this.f27019e.setText(C25727R.string.public_list_no_more_hint);
        } else {
            this.f27019e.setText(C25727R.string.public_list_has_more_hint);
            m31683e();
        }
    }

    public LoadMoreFooter(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32250h
    /* renamed from: a */
    public void mo31679a(SwipeRecyclerView.InterfaceC32249g loadMoreListener) {
        this.f27020f = loadMoreListener;
        this.f27018d.setVisibility(8);
        this.f27019e.setText(C25727R.string.public_list_has_more_hint);
    }

    /* renamed from: b */
    public boolean m31680b() {
        return this.f27016b;
    }

    /* renamed from: c */
    public void m31681c() {
        if (this.f27017c.getVisibility() != 8) {
            this.f27017c.setVisibility(8);
        }
    }

    /* renamed from: e */
    public void m31683e() {
        if (this.f27017c.getVisibility() != 0) {
            this.f27017c.setVisibility(0);
        }
    }

    public View getFootView() {
        return this.f27017c;
    }

    public int getStatus() {
        return this.f27015a;
    }

    public void setContentColor(@ColorInt int color) {
        this.f27017c.setBackgroundColor(color);
    }

    public LoadMoreFooter(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(getContext(), C25727R.layout.footer_load_more, this);
        setOnClickListener(this);
        this.f27017c = findViewById(C25727R.id.content_view);
        ProgressBar progressBar = (ProgressBar) findViewById(C25727R.id.pb_loading);
        this.f27018d = progressBar;
        progressBar.setVisibility(8);
        TextView textView = (TextView) findViewById(C25727R.id.tv_hint);
        this.f27019e = textView;
        textView.setText(C25727R.string.public_list_has_more_hint);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f27020f != null && m31680b()) {
            this.f27020f.mo26576b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32250h
    /* renamed from: h */
    public void mo31686h(int errorCode, String errorMessage) {
    }
}
