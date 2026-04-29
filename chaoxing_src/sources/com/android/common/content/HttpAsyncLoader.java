package com.android.common.content;

import android.app.Activity;
import android.content.Context;
import com.android.common.utils.NetworkUtils;
import com.android.common.widget.LoadingView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class HttpAsyncLoader<Param, Progress, Result> extends AsyncLoader<Param, Progress, Result> {
    protected Context context;
    private LoadingView loadingView;

    public abstract void loadSuccess(Result result);

    public void errorNetwork() {
        LoadingView loadingView = this.loadingView;
        if (loadingView != null) {
            loadingView.loadEnd(false, this.context.getString(C8207R.string.error_network));
        }
    }

    public LoadingView getLoadingView() {
        return this.loadingView;
    }

    public void loadErrorData() {
        LoadingView loadingView = this.loadingView;
        if (loadingView != null) {
            loadingView.loadEnd(false, this.context.getString(C8207R.string.error_data));
        }
    }

    @Override // com.android.common.content.AsyncLoader
    public void onPostExecute(Result result) {
        if (result != null) {
            C6335d.m22919d().mo22952m("成功：" + result);
            LoadingView loadingView = this.loadingView;
            if (loadingView != null) {
                loadingView.loadEnd(true, null);
            }
            loadSuccess(result);
            return;
        }
        C6335d.m22919d().mo22952m("失败");
        Context context = this.context;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            C6335d.m22919d().mo22952m("isFinishing()");
        } else if (NetworkUtils.isNetworkAvailable(this.context)) {
            loadErrorData();
        } else {
            errorNetwork();
        }
    }

    @Override // com.android.common.content.AsyncLoader
    public boolean onPreExecute() {
        Context context = this.context;
        if (!(context instanceof Activity)) {
            return true;
        }
        if (((Activity) context).isFinishing()) {
            C6335d.m22919d().mo22952m("isFinishing()");
            return false;
        }
        if (isRunning()) {
            C6335d.m22919d().mo22952m("isRunning");
            return false;
        }
        if (!NetworkUtils.isNetworkAvailable(this.context)) {
            C6335d.m22919d().mo22952m("无网络");
            errorNetwork();
            return false;
        }
        LoadingView loadingView = this.loadingView;
        if (loadingView == null) {
            return true;
        }
        loadingView.loadBegin();
        return true;
    }

    public void setLoadingView(LoadingView loadingView) {
        this.loadingView = loadingView;
    }

    public HttpAsyncLoader(Context context) {
        this.context = context;
    }
}
