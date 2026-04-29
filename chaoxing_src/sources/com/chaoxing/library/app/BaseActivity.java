package com.chaoxing.library.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.Window;
import android.view.WindowInsets;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import be.C2947a;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.app.swipeback.InterfaceC8120b;
import com.chaoxing.library.app.swipeback.InterfaceC8124f;
import com.chaoxing.library.helper.AbstractHandlerC8164c;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.helper.C8163b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p1153zd.C41925a;
import td.C40276a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BaseActivity extends AppCompatActivity implements InterfaceC8120b, InterfaceC8124f, InterfaceC8100a {
    private List<InterfaceC8101b> mMessageReceiverList = new CopyOnWriteArrayList();
    private AbstractHandlerC8164c<Activity> mWeakHandler;
    private WindowInsets windowInsets;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.BaseActivity$a */
    public class HandlerC8097a extends AbstractHandlerC8164c<Activity> {
        public HandlerC8097a(Activity referent) {
            super(referent);
        }

        @Override // com.chaoxing.library.helper.AbstractHandlerC8164c
        public void handleMessage(Activity referent, Message msg) {
            BaseActivity.this.handleMessage(msg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.BaseActivity$b */
    public class C8098b implements Observer<Boolean> {
        public C8098b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean protectedMode) {
            if (Build.VERSION.SDK_INT >= 23) {
                BaseActivity.this.setStatusBarColor();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.library.app.BaseActivity$c */
    public class RunnableC8099c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Bundle val$message;
        final /* synthetic */ int val$what;

        public RunnableC8099c(final int val$what, final Bundle val$message) {
            this.val$what = val$what;
            this.val$message = val$message;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            BaseActivity baseActivity = BaseActivity.this;
            baseActivity.m30960Q4(baseActivity, this.val$what, this.val$message);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public boolean onReceiveMessage(int what, Bundle message) {
        return false;
    }

    @Override // com.chaoxing.library.app.InterfaceC8100a
    public void clearMessageReceiver() {
        this.mMessageReceiverList.clear();
    }

    public AbstractHandlerC8164c<Activity> getWeakHandler() {
        return this.mWeakHandler;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        AbstractHandlerC8164c<Activity> abstractHandlerC8164c = this.mWeakHandler;
        if (abstractHandlerC8164c != null) {
            abstractHandlerC8164c.removeCallbacksAndMessages(null);
        }
        clearMessageReceiver();
        C8121c.m31113f(this);
        super.onDestroy();
    }

    @Override // com.chaoxing.library.app.InterfaceC8100a
    public void removeMessageReceiver(InterfaceC8101b dataReceiver) {
        this.mMessageReceiverList.remove(dataReceiver);
    }

    /* renamed from: O4 */
    public final boolean m30959O4() {
        if ((getResources().getConfiguration().uiMode & 48) != 32) {
            return true;
        }
        return false;
    }

    /* renamed from: Q4 */
    public final void m30960Q4(Activity activity, int what, Bundle message) {
        try {
            if (!onReceiveMessage(what, message)) {
                Iterator<InterfaceC8101b> it = this.mMessageReceiverList.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().mo27068J3(activity, what, message);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    @Override // com.chaoxing.library.app.InterfaceC8100a
    public void addMessageReceiver(InterfaceC8101b dataReceiver) {
        if (!isFinishing() && !this.mMessageReceiverList.contains(dataReceiver)) {
            this.mMessageReceiverList.add(dataReceiver);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context base) {
        super.attachBaseContext(C41925a.m169632d().m169634b(base));
    }

    @Override // android.app.Activity
    public void finish() {
        C8162a.m31301a(getCurrentFocus());
        super.finish();
    }

    public int getBaseStatusBarColor() {
        return getResources().getColor(C8096R.color.cl_lightStatusBarColor);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = super.getResources();
        C41925a.m169632d().m169639h(this, resources);
        C41925a.m169632d().m169638g(this, resources);
        return resources;
    }

    @Override // com.chaoxing.library.app.swipeback.InterfaceC8120b
    public void injectSwipeBackLayout() {
        C8121c.m31112e(this);
        C8121c.m31110c(this).m31129n(true).m31134s(1.0f).m31132q(true).m31133r(0).m31116a(this);
    }

    public void observeProtectionMode() {
        C2947a.m4224h(C8104e.m30969l().m30984r(), Boolean.class).observe(this, new C8098b());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Iterator<Fragment> it = getSupportFragmentManager().getFragments().iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (newConfig.locale != null) {
            C8111l.m31063b();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mWeakHandler = new HandlerC8097a(this);
        setStatusBarColor();
        injectSwipeBackLayout();
        observeProtectionMode();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C40276a.m163544b(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        C8121c.m31114g(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C40276a.m163545c(this);
    }

    @Override // com.chaoxing.library.app.InterfaceC8100a
    public Activity previousActivity() {
        return C8104e.m30969l().m30981o(this);
    }

    @Override // com.chaoxing.library.app.InterfaceC8100a
    public void sendMessage(int what, Bundle message) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m30960Q4(this, what, message);
        } else {
            getWeakHandler().post(new RunnableC8099c(what, message));
        }
    }

    public void setStatusBarColor() {
        int baseStatusBarColor = getBaseStatusBarColor();
        boolean z11 = true;
        if (C8104e.m30969l().m30986t()) {
            Window window = getWindow();
            int iM30982p = C8104e.m30969l().m30982p();
            if (baseStatusBarColor != 0 && baseStatusBarColor != -1) {
                z11 = false;
            }
            C8163b.m31316i(window, iM30982p, baseStatusBarColor, z11);
            return;
        }
        Window window2 = getWindow();
        if (baseStatusBarColor != 0 && baseStatusBarColor != -1) {
            z11 = false;
        }
        C8163b.m31317j(window2, baseStatusBarColor, z11);
    }

    @MainThread
    public void handleMessage(Message msg) {
    }

    @Override // com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onEdgeTouch() {
    }

    @Override // com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeBegin() {
    }

    public void onSwipeToCloseBefore() {
    }

    @Override // com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipe(float percent, int px2) {
    }
}
