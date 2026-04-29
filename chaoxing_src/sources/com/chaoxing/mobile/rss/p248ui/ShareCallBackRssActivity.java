package com.chaoxing.mobile.rss.p248ui;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentTransaction;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssCloudService;
import com.chaoxing.mobile.rss.p248ui.NewRssArticleFragment;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1161zl.C41950c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ShareCallBackRssActivity extends DefaultFragmentActivity implements ServiceConnection, NewRssArticleFragment.OnAddRssSubscriptionListener {

    /* renamed from: c */
    public static final String f80731c = "goethe";

    /* renamed from: d */
    public static final String f80732d = "id";

    /* renamed from: a */
    public final RssArticleFragment f80733a = null;

    /* renamed from: b */
    public RssCloudService.BinderC21835c f80734b;

    @Override // android.app.Activity
    public void finish() {
        setResult(-1);
        super.finish();
    }

    @Override // com.chaoxing.mobile.rss.ui.NewRssArticleFragment.OnAddRssSubscriptionListener
    public int getOnItemClickPosition() {
        return 0;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        this.f80734b = null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.f80734b != null) {
            unbindService(this);
        }
        super.onDestroy();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.f80734b = (RssCloudService.BinderC21835c) service;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.rss.ui.NewRssArticleFragment.OnAddRssSubscriptionListener
    public void onAddChannel(RssChannelInfo channelInfo, String cataId, int position, long folderId) {
        C41950c.m169864r(this, System.currentTimeMillis());
        RssCloudService.BinderC21835c binderC21835c = this.f80734b;
        if (binderC21835c != null) {
            binderC21835c.m86338b(cataId, channelInfo.getUuid(), channelInfo.getChannel(), channelInfo.getResourceType());
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        try {
            setContentView(C25727R.layout.activity_fragment_container);
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra("id");
            int intExtra = intent.getIntExtra("type", -1);
            String stringExtra2 = intent.getStringExtra("chnlUuid");
            String stringExtra3 = intent.getStringExtra("cataId");
            String stringExtra4 = intent.getStringExtra("source");
            if (!C26115u.m106829l(stringExtra)) {
                RssChannelItemInfo rssChannelItemInfo = new RssChannelItemInfo();
                rssChannelItemInfo.setId(stringExtra);
                rssChannelItemInfo.setResourceType(intExtra);
                rssChannelItemInfo.setChnlUuid(stringExtra2);
                rssChannelItemInfo.setSource(stringExtra4);
                rssChannelItemInfo.setVersion(1);
                NewRssArticleFragment newRssArticleFragmentM86421P9 = NewRssArticleFragment.m86421P9(stringExtra, 0, rssChannelItemInfo, stringExtra3);
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(C8207R.id.fl_container, newRssArticleFragmentM86421P9);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                bindService(new Intent(this, (Class<?>) RssCloudService.class), this, 0);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
