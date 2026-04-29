package com.fanzhou.scholarship.p293ui;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.core.util.C6773b;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.pathserver.AbstractHandlerC23484a;
import com.chaoxing.pathserver.PathRequestActivity;
import com.chaoxing.pathserver.PathResponse;
import com.fanzhou.C25727R;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26112r;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cw.C32307c;
import cw.C32308d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import mm.C37784b;
import p1100xv.C41488a;
import p556ew.C32910b;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SearchChapterActivity extends SearchResultsActivity {

    /* renamed from: x1 */
    public static final int f99537x1 = 43521;

    /* renamed from: t1 */
    public String f99538t1;

    /* renamed from: u1 */
    public AbstractHandlerC23484a f99539u1;

    /* renamed from: v1 */
    public InterfaceC6834g f99540v1;

    /* renamed from: w1 */
    public String f99541w1 = C37784b.m155439e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchChapterActivity$a */
    public class HandlerC25986a extends AbstractHandlerC23484a {
        public HandlerC25986a() {
        }

        @Override // com.chaoxing.pathserver.AbstractHandlerC23484a
        public void processPathResponse(String bookProtocol, PathResponse response) {
        }
    }

    /* renamed from: F5 */
    private boolean m106140F5(String url, int pageNo) throws NumberFormatException {
        try {
            Uri uri = Uri.parse(url);
            String queryParameter = uri.getQueryParameter("ssid");
            int i11 = Integer.parseInt(uri.getQueryParameter("usestyle"));
            if (C6782k.m24737l(queryParameter)) {
                return false;
            }
            if (i11 == 2 && this.f99540v1.isExist(queryParameter)) {
                Activity parent = getParent();
                if (parent == null) {
                    parent = this;
                }
                C6773b.m24663b(parent, "这本书已经存在!");
                return false;
            }
            try {
                Intent intent = new Intent();
                intent.setFlags(1073741824);
                intent.setClass(this, PathRequestActivity.class);
                intent.putExtra("bookProtocal", url);
                String strM131669m = C32307c.m131657h().m131669m();
                intent.putExtra(C41199a.f149530c, strM131669m);
                intent.putExtra("uniqueId", this.f99541w1);
                intent.putExtra("page_type", 6);
                intent.putExtra("readChapter", true);
                intent.putExtra("page_no", pageNo);
                intent.putExtra("extra_user_name", strM131669m);
                intent.putExtra("extra_cloud_svr", "http://cloud.chaoxing.com/chaoxing_cloud");
                startActivityForResult(intent, 43521);
            } catch (ActivityNotFoundException unused) {
            }
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: e5 */
    public ArrayList<Map<String, Object>> mo105914e5() {
        ArrayList<Map<String, Object>> arrayList = new ArrayList<>();
        this.f99632K = C32910b.m133796M(this.f99538t1 + this.f99634M, arrayList);
        return arrayList;
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: u5 */
    public void mo106136u5() {
        C26022m c26022m = new C26022m(this, this.f99627F, C25727R.layout.search_results_journal_list_item);
        this.f99631J = c26022m;
        c26022m.m106261k(this.f99657b);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: y5 */
    public void mo105915y5() {
        this.f99621A.setText(C6929b.f21820f);
        this.f99625D.setVisibility(8);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: j5 */
    public void mo106135j5(SearchResultInfo searchResultInfo) throws NumberFormatException {
        int i11;
        String url = searchResultInfo.getUrl();
        if (searchResultInfo.getPagenum() != null && !searchResultInfo.getPagenum().equals("")) {
            i11 = Integer.parseInt(searchResultInfo.getPagenum());
        } else {
            i11 = 0;
        }
        if (!TextUtils.isEmpty(url)) {
            m106140F5(url + "&usestyle=1", i11);
            HashMap map = new HashMap();
            map.put("title", searchResultInfo.getTitle());
            map.put("author", searchResultInfo.getAuthor());
            map.put("subject", searchResultInfo.getContent());
            C26112r.m106760h0(this, C41488a.m167902b(map));
            return;
        }
        C6518a.m23606k(this, "获取阅读地址出错").m23623s();
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 43521) {
            if (resultCode != -1) {
                this.f99539u1.sendEmptyMessage(resultCode);
            }
        } else if (requestCode == this.f99654a && data != null && data.getBooleanExtra("isFinish", false)) {
            finish();
        }
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f99540v1 = new C6619i(this);
        this.f99538t1 = String.format(C32308d.f124784P, C26107m.m106670c(this.f99688p1, "GBK"));
        this.f99633L = false;
        mo105915y5();
        this.f99539u1 = new HandlerC25986a().setContext(this);
        NBSAppInstrumentation.activityCreateEndIns();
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
}
