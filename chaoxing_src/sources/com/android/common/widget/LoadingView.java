package com.android.common.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.common.utils.ResourcesUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LoadingView extends RelativeLayout implements View.OnClickListener {
    private TextView errorInfoTextView;
    private boolean isLoading;
    public OnRetryListener listener;
    private View loading;
    private TextView loadingInfoTextView;
    private View retryView;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnRetryListener {
        void retry();
    }

    public void loadBegin() {
        loadBegin(null);
    }

    public void loadEnd(boolean success, String info) {
        boolean z11;
        View view;
        this.isLoading = false;
        View view2 = this.loading;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        if (this.errorInfoTextView == null || TextUtils.isEmpty(info)) {
            this.errorInfoTextView.setVisibility(4);
            z11 = true;
        } else {
            this.errorInfoTextView.setVisibility(0);
            this.errorInfoTextView.setText(info);
            z11 = false;
        }
        if (!success && (view = this.retryView) != null) {
            view.setVisibility(0);
            z11 = false;
        }
        if (z11) {
            setVisibility(4);
        } else {
            setVisibility(0);
        }
    }

    private void init() {
        this.loading = findViewById(getIdentifier("loading", "id"));
        this.errorInfoTextView = (TextView) findViewById(getIdentifier(C39569b.a.f143600m, "id"));
        this.retryView = findViewById(getIdentifier("retry", "id"));
        this.loadingInfoTextView = (TextView) findViewById(getIdentifier("loading_info", "id"));
        View view = this.retryView;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    public boolean isLoading() {
        return this.isLoading;
    }

    public void loadBegin(String info) {
        this.isLoading = true;
        setVisibility(0);
        View view = this.loading;
        if (view != null) {
            view.setVisibility(0);
        }
        TextView textView = this.errorInfoTextView;
        if (textView != null) {
            textView.setVisibility(4);
        }
        View view2 = this.retryView;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    public void setOnRetryListener(OnRetryListener listener) {
        this.listener = listener;
    }

    public LoadingView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.isLoading = false;
    }

    private int getIdentifier(String name, String type) {
        return ResourcesUtils.getIdentifier(getContext(), name, type);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        OnRetryListener onRetryListener;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.retryView && (onRetryListener = this.listener) != null) {
            onRetryListener.retry();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        init();
    }
}
