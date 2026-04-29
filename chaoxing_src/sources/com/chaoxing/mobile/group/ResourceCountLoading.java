package com.chaoxing.mobile.group;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ResourceCountLoading extends BaseActivity {

    /* renamed from: c */
    public static final int f46696c = 2552;

    /* renamed from: a */
    public Group f46697a;

    /* renamed from: b */
    public DataLoader.OnCompleteListener f46698b = new C13603a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ResourceCountLoading$a */
    public class C13603a implements DataLoader.OnCompleteListener {
        public C13603a() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            if (loaderId != 2552) {
                return;
            }
            DataParser.parseObject(context, result, Group.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ResourceCountLoading$b */
    public final class C13604b implements LoaderManager.LoaderCallbacks<Result> {
        public C13604b() {
        }

        public /* synthetic */ C13604b(ResourceCountLoading resourceCountLoading, C13603a c13603a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 2552) {
                return null;
            }
            DataLoader dataLoader = new DataLoader(ResourceCountLoading.this, args);
            dataLoader.setOnCompleteListener(ResourceCountLoading.this.f46698b);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            ResourceCountLoading.this.getSupportLoaderManager().destroyLoader(id2);
            if (id2 == 2552) {
                ResourceCountLoading.this.m52340W4(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: X4 */
    private void m52341X4() {
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86630C4(this.f46697a.getId(), this.f46697a.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), 256));
        getSupportLoaderManager().destroyLoader(f46696c);
        getSupportLoaderManager().initLoader(f46696c, bundle, new C13604b(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W4 */
    public void m52340W4(Result result) {
        Group group;
        if (result.getStatus() == 1) {
            group = (Group) result.getData();
        } else {
            group = null;
        }
        Intent intent = new Intent();
        if (group != null) {
            intent.putExtra("group", group);
        }
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_resource_count_loading);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f46697a = (Group) extras.getParcelable("group");
        }
        m52341X4();
        NBSAppInstrumentation.activityCreateEndIns();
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
