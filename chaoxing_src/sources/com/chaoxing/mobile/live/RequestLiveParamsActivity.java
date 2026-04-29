package com.chaoxing.mobile.live;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rklive.C21727k1;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RequestLiveParamsActivity extends BaseActivity {

    /* renamed from: b */
    public static final String f59278b = "streamName";

    /* renamed from: c */
    public static final String f59279c = "vdoid";

    /* renamed from: d */
    public static final int f59280d = 769;

    /* renamed from: a */
    public DataLoader.OnCompleteListener f59281a = new C16595a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.RequestLiveParamsActivity$a */
    public class C16595a implements DataLoader.OnCompleteListener {
        public C16595a() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            if (loaderId == 769) {
                try {
                    String strOptString = new JSONObject(result.getRawData()).getJSONObject("data").optString("description");
                    if (C26117w.m106865q(strOptString)) {
                        return;
                    }
                    result.setStatus(1);
                    result.setData(strOptString);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.RequestLiveParamsActivity$b */
    public class C16596b implements LoaderManager.LoaderCallbacks<Result> {
        public C16596b() {
        }

        public /* synthetic */ C16596b(RequestLiveParamsActivity requestLiveParamsActivity, C16595a c16595a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            RequestLiveParamsActivity.this.getSupportLoaderManager().destroyLoader(loader.getId());
            if (loader.getId() == 769) {
                if (data.getStatus() == 1) {
                    try {
                        LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject((String) data.getData()).toString(), LiveParams.class);
                        if (liveParams == null) {
                            return;
                        }
                        if (liveParams.getIsYunShi() == 1) {
                            C21727k1.m86033i(RequestLiveParamsActivity.this, liveParams, liveParams.getLiveTitle());
                        } else if (liveParams.getLivestatus() == 4) {
                            C16651j3.m64717k(RequestLiveParamsActivity.this, (String) data.getData(), TextUtils.isEmpty(liveParams.getLiveTitle()) ? liveParams.getViewerName() : liveParams.getLiveTitle());
                        } else {
                            C16651j3.m64722p(RequestLiveParamsActivity.this, (String) data.getData(), TextUtils.isEmpty(liveParams.getLiveTitle()) ? liveParams.getViewerName() : liveParams.getLiveTitle());
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                RequestLiveParamsActivity.this.finish();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 769) {
                return null;
            }
            DataLoader dataLoader = new DataLoader(RequestLiveParamsActivity.this, args);
            dataLoader.setOnCompleteListener(RequestLiveParamsActivity.this.f59281a);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: U4 */
    public final void m64553U4(String streamName, String vdoid) {
        getSupportLoaderManager().destroyLoader(f59280d);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m87297vb(streamName, vdoid));
        getSupportLoaderManager().initLoader(f59280d, bundle, new C16596b(this, null));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_request_live_params);
        C8121c.m31110c(this).m31129n(false);
        String stringExtra = getIntent().getStringExtra(f59278b);
        String stringExtra2 = getIntent().getStringExtra(f59279c);
        if (!C26117w.m106865q(stringExtra) && !C26117w.m106865q(stringExtra2)) {
            m64553U4(stringExtra, stringExtra2);
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
