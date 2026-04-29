package com.android.common;

import android.content.Context;
import android.os.Bundle;
import com.android.common.content.HttpAsyncLoader;
import com.android.common.widget.LoadingView;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BaseHttpLoadActivity<Progress, Result> extends com.chaoxing.library.app.BaseActivity implements LoadingView.OnRetryListener {
    protected HttpAsyncLoader<Integer, Progress, Result> loader;
    protected LoadingView loadingView;
    private int pos = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class HttpAsyncLoaders extends HttpAsyncLoader<Integer, Progress, Result> {
        private int pos;

        @Override // com.android.common.content.AsyncLoader
        public /* bridge */ /* synthetic */ Object doInBackground(Object[] params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object objDoInBackground = doInBackground((Integer[]) params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objDoInBackground;
        }

        public HttpAsyncLoaders(Context context) {
            super(context);
        }

        public Result doInBackground(Integer... numArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int iIntValue = numArr[0].intValue();
            this.pos = iIntValue;
            Result result = (Result) BaseHttpLoadActivity.this.doInBackground(iIntValue);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return result;
        }

        @Override // com.android.common.content.HttpAsyncLoader
        public void loadErrorData() {
            if (BaseHttpLoadActivity.this.loadErrorData()) {
                return;
            }
            super.loadErrorData();
        }

        @Override // com.android.common.content.HttpAsyncLoader
        public void loadSuccess(Result result) {
            BaseHttpLoadActivity.this.loadSuccess(this.pos, result);
        }
    }

    public abstract Result doInBackground(int pos);

    public void load() {
        load(true);
    }

    public boolean loadErrorData() {
        return false;
    }

    public abstract void loadSuccess(int pos, Result result);

    public void load(int pos) {
        load(pos, true);
    }

    @Override // com.android.common.widget.LoadingView.OnRetryListener
    public void retry() {
        load(this.pos);
    }

    public void load(boolean showLoadingview) {
        load(0, showLoadingview);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C8121c.m31110c(this).m31129n(false);
    }

    public void load(int pos, boolean showLoadingview) {
        if (this.loader == null) {
            this.loader = new HttpAsyncLoaders(this);
        }
        if (showLoadingview) {
            if (this.loadingView == null) {
                LoadingView loadingView = (LoadingView) findViewById(C8207R.id.loading_view);
                this.loadingView = loadingView;
                loadingView.setOnRetryListener(this);
            }
            this.loader.setLoadingView(this.loadingView);
        } else {
            this.loader.setLoadingView(null);
        }
        this.pos = pos;
        this.loader.execute(Integer.valueOf(pos));
    }
}
