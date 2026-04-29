package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DSLoadMoreFooter extends RelativeLayout implements SwipeRecyclerView.InterfaceC32250h, View.OnClickListener {

    /* renamed from: g */
    public static final int f74085g = 0;

    /* renamed from: h */
    public static final int f74086h = 1;

    /* renamed from: a */
    public int f74087a;

    /* renamed from: b */
    public boolean f74088b;

    /* renamed from: c */
    public final View f74089c;

    /* renamed from: d */
    public final ProgressBar f74090d;

    /* renamed from: e */
    public final TextView f74091e;

    /* renamed from: f */
    public SwipeRecyclerView.InterfaceC32249g f74092f;

    public DSLoadMoreFooter(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public void m79688d() {
        this.f74087a = 0;
        this.f74088b = true;
        this.f74090d.setVisibility(8);
        this.f74091e.setText(C8207R.string.srl_footer_failed);
        m79690i();
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32250h
    /* renamed from: f */
    public void mo31684f() {
        this.f74087a = 1;
        this.f74090d.setVisibility(0);
        this.f74091e.setText(C8207R.string.srl_footer_loading);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32250h
    /* renamed from: g */
    public void mo31685g(boolean dataEmpty, boolean hasMore) {
        this.f74087a = 0;
        this.f74088b = hasMore;
        this.f74090d.setVisibility(8);
        if (!hasMore) {
            this.f74091e.setText(C8207R.string.public_list_load_finish_hint);
        } else {
            this.f74091e.setText(C8207R.string.srl_footer_loading);
            m79690i();
        }
    }

    public DSLoadMoreFooter(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32250h
    /* renamed from: a */
    public void mo31679a(SwipeRecyclerView.InterfaceC32249g loadMoreListener) {
        this.f74092f = loadMoreListener;
        this.f74090d.setVisibility(8);
        this.f74091e.setText(C8207R.string.load_more_footer_more);
    }

    /* renamed from: b */
    public boolean m79686b() {
        return this.f74088b;
    }

    /* renamed from: c */
    public void m79687c() {
        if (this.f74089c.getVisibility() != 8) {
            this.f74089c.setVisibility(8);
        }
    }

    /* renamed from: e */
    public void m79689e() {
        if (this.f74092f == null || !m79686b()) {
            return;
        }
        this.f74092f.mo26576b();
    }

    public View getFootView() {
        return this.f74089c;
    }

    public int getStatus() {
        return this.f74087a;
    }

    /* renamed from: i */
    public void m79690i() {
        if (this.f74089c.getVisibility() != 0) {
            this.f74089c.setVisibility(0);
        }
    }

    public void setContentColor(@ColorInt int color) {
        this.f74089c.setBackgroundColor(color);
    }

    public DSLoadMoreFooter(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View.inflate(getContext(), C8207R.layout.ds_footer_load_more, this);
        setOnClickListener(this);
        this.f74089c = findViewById(C8207R.id.content_view);
        ProgressBar progressBar = (ProgressBar) findViewById(C8207R.id.pb_loading);
        this.f74090d = progressBar;
        progressBar.setVisibility(8);
        TextView textView = (TextView) findViewById(C8207R.id.tv_hint);
        this.f74091e = textView;
        textView.setText(C8207R.string.load_more_footer_more);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f74092f != null && m79686b()) {
            this.f74092f.mo26576b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32250h
    /* renamed from: h */
    public void mo31686h(int errorCode, String errorMessage) {
    }
}
