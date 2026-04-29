package com.tencent.p447mm.opensdk.diffdev.p449a;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import com.tencent.p447mm.opensdk.diffdev.IDiffDevOAuth;
import com.tencent.p447mm.opensdk.diffdev.OAuthListener;
import com.tencent.p447mm.opensdk.utils.Log;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.mm.opensdk.diffdev.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30354a implements IDiffDevOAuth {

    /* renamed from: d */
    private AsyncTaskC30357d f115568d;
    private Handler handler = null;

    /* renamed from: c */
    private List<OAuthListener> f115567c = new ArrayList();

    /* renamed from: e */
    private OAuthListener f115569e = new C30355b(this);

    /* renamed from: c */
    public static /* synthetic */ AsyncTaskC30357d m122968c(C30354a c30354a) {
        c30354a.f115568d = null;
        return null;
    }

    @Override // com.tencent.p447mm.opensdk.diffdev.IDiffDevOAuth
    public final void addListener(OAuthListener oAuthListener) {
        if (this.f115567c.contains(oAuthListener)) {
            return;
        }
        this.f115567c.add(oAuthListener);
    }

    @Override // com.tencent.p447mm.opensdk.diffdev.IDiffDevOAuth
    public final void detach() {
        Log.m122980i("MicroMsg.SDK.DiffDevOAuth", "detach");
        this.f115567c.clear();
        stopAuth();
    }

    @Override // com.tencent.p447mm.opensdk.diffdev.IDiffDevOAuth
    public final void removeAllListeners() {
        this.f115567c.clear();
    }

    @Override // com.tencent.p447mm.opensdk.diffdev.IDiffDevOAuth
    public final void removeListener(OAuthListener oAuthListener) {
        this.f115567c.remove(oAuthListener);
    }

    @Override // com.tencent.p447mm.opensdk.diffdev.IDiffDevOAuth
    public final boolean auth(String str, String str2, String str3, String str4, String str5, OAuthListener oAuthListener) {
        Log.m122980i("MicroMsg.SDK.DiffDevOAuth", "start auth, appId = ".concat(String.valueOf(str)));
        if (str != null && str.length() > 0 && str2 != null && str2.length() > 0) {
            if (this.handler == null) {
                this.handler = new Handler(Looper.getMainLooper());
            }
            addListener(oAuthListener);
            if (this.f115568d != null) {
                Log.m122978d("MicroMsg.SDK.DiffDevOAuth", "auth, already running, no need to start auth again");
                return true;
            }
            AsyncTaskC30357d asyncTaskC30357d = new AsyncTaskC30357d(str, str2, str3, str4, str5, this.f115569e);
            this.f115568d = asyncTaskC30357d;
            asyncTaskC30357d.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            return true;
        }
        Log.m122978d("MicroMsg.SDK.DiffDevOAuth", String.format("auth fail, invalid argument, appId = %s, scope = %s", str, str2));
        return false;
    }

    @Override // com.tencent.p447mm.opensdk.diffdev.IDiffDevOAuth
    public final boolean stopAuth() {
        boolean zM122969a;
        Log.m122980i("MicroMsg.SDK.DiffDevOAuth", "stopAuth");
        try {
            AsyncTaskC30357d asyncTaskC30357d = this.f115568d;
            if (asyncTaskC30357d == null) {
                zM122969a = true;
            } else {
                zM122969a = asyncTaskC30357d.m122969a();
            }
        } catch (Exception e11) {
            Log.m122982w("MicroMsg.SDK.DiffDevOAuth", "stopAuth fail, ex = " + e11.getMessage());
            zM122969a = false;
        }
        this.f115568d = null;
        return zM122969a;
    }
}
