package com.chaoxing.mobile.group.p230ui;

import am.InterfaceC0161a;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.mobile.group.widget.SwipeBackSearchForGroupModelActivity;
import com.fanzhou.util.C26117w;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.List;
import ne.InterfaceC37917m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicSearchActivity extends SwipeBackSearchForGroupModelActivity implements InterfaceC37917m {

    /* renamed from: v */
    public static final int f54877v = 65315;

    /* renamed from: u */
    public TopicSubListFragment f54878u;

    @Override // ne.InterfaceC37917m
    /* renamed from: e4 */
    public boolean mo60523e4() {
        return true;
    }

    @Override // com.chaoxing.mobile.group.widget.SwipeBackSearchForGroupModelActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(TopicSearchActivity.class, this, savedInstanceState, 47);
    }

    @Override // com.chaoxing.mobile.group.widget.SwipeBackSearchForGroupModelActivity, com.chaoxing.mobile.common.InterfaceC10884f
    /* renamed from: D5 */
    public String mo31697D5() {
        List<String> listM60811kc;
        StringBuilder sb2 = new StringBuilder();
        TopicSubListFragment topicSubListFragment = this.f54878u;
        if (topicSubListFragment != null && (listM60811kc = topicSubListFragment.m60811kc()) != null) {
            Iterator<String> it = listM60811kc.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(",");
            }
        }
        String string = sb2.toString();
        return C26117w.m106867s(string) ? super.mo31697D5() : string;
    }

    @Override // com.chaoxing.mobile.group.widget.SwipeBackSearchForGroupModelActivity
    /* renamed from: c5 */
    public InterfaceC0161a mo60522c5() {
        TopicSubListFragment topicSubListFragment = new TopicSubListFragment();
        this.f54878u = topicSubListFragment;
        return topicSubListFragment;
    }

    @Override // com.chaoxing.mobile.group.widget.SwipeBackSearchForGroupModelActivity, com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        if (this.f54878u != null) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putSerializable("changedTopicList", this.f54878u.m60795ac());
            bundle.putSerializable("deletedTopicList", this.f54878u.m60797bc());
            intent.putExtra("args", bundle);
            setResult(-1, intent);
        }
        super.finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65315) {
            setResult(-1, data);
            finish();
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
