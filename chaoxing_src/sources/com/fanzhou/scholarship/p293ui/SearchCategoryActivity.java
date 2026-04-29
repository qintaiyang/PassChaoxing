package com.fanzhou.scholarship.p293ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import anet.channel.util.HttpConstant;
import com.chaoxing.core.util.C6782k;
import com.fanzhou.document.SearchResultInfo;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cw.C32308d;
import java.util.ArrayList;
import java.util.Map;
import p1100xv.C41488a;
import p1161zl.C41948a;
import p501d1.InterfaceC32369r;
import p556ew.C32910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SearchCategoryActivity extends SearchResultsActivity {

    /* renamed from: t1 */
    public String f99535t1;

    /* renamed from: u1 */
    public String f99536u1;

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(SearchCategoryActivity.class, this, savedInstanceState, Integer.valueOf(InterfaceC32369r.f125183Z0));
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: e5 */
    public ArrayList<Map<String, Object>> mo105914e5() {
        ArrayList<Map<String, Object>> arrayList = new ArrayList<>();
        String str = String.format(C32308d.f124841x, this.f99535t1, Integer.valueOf(this.f99634M));
        this.f99536u1 = str;
        this.f99632K = C32910b.m133796M(str, arrayList);
        return arrayList;
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: u5 */
    public void mo106136u5() {
        C26022m c26022m = new C26022m(this, this.f99627F);
        this.f99631J = c26022m;
        c26022m.m106261k(this.f99660c);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: j5 */
    public void mo106135j5(SearchResultInfo searchResultInfo) {
        String dxid = searchResultInfo.getDxid();
        String strM167905e = "";
        if (!C6782k.m24737l(searchResultInfo.getUrl())) {
            if (C6782k.m24737l(dxid)) {
                dxid = C41488a.m167905e(searchResultInfo.getUrl(), "dxNumber", "");
                if (C6782k.m24737l(dxid)) {
                    dxid = C41488a.m167905e(searchResultInfo.getUrl(), C41948a.c.f152355i, "");
                }
            }
            String url = searchResultInfo.getUrl();
            if (url != null) {
                if (!url.contains(HttpConstant.SCHEME_SPLIT)) {
                    url = "https://" + url;
                }
                strM167905e = C41488a.m167905e(url, "d", "");
            }
        }
        Intent intent = new Intent(this, (Class<?>) BookDetailActivity.class);
        intent.putExtra("type", 0);
        intent.putExtra("searchResultInfo", searchResultInfo);
        intent.putExtra("dxNumberUrl", dxid);
        intent.putExtra("d", strM167905e);
        intent.putExtra("language", true);
        startActivity(intent);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: y5 */
    public void mo105915y5() {
        String stringExtra = getIntent().getStringExtra("title");
        if (C6782k.m24737l(stringExtra)) {
            stringExtra = "图书";
        }
        this.f99621A.setText(stringExtra);
        this.f99625D.setVisibility(8);
    }
}
