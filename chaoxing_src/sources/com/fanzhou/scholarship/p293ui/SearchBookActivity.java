package com.fanzhou.scholarship.p293ui;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6773b;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.pathserver.PathRequestActivity;
import com.fanzhou.C25727R;
import com.fanzhou.document.BookDetailUrlInfo;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.scholarship.p293ui.C26022m;
import com.fanzhou.scholarship.widget.MySpinner;
import com.fanzhou.util.C26107m;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cw.C32307c;
import cw.C32308d;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Map;
import mm.C37784b;
import p1100xv.C41488a;
import p1161zl.C41948a;
import p556ew.C32910b;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SearchBookActivity extends SearchResultsActivity {

    /* renamed from: y1 */
    public static final int f99527y1 = 1026561;

    /* renamed from: t1 */
    public String f99528t1;

    /* renamed from: u1 */
    public InterfaceC6834g f99529u1;

    /* renamed from: w1 */
    public SharedPreferences f99531w1;

    /* renamed from: v1 */
    public String f99530v1 = C37784b.m155439e();

    /* renamed from: x1 */
    public MySpinner.InterfaceC26037b f99532x1 = new C25985b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchBookActivity$a */
    public class C25984a implements C26022m.b {
        public C25984a() {
        }

        @Override // com.fanzhou.scholarship.p293ui.C26022m.b
        /* renamed from: a */
        public void mo106138a(String pdfUrl) throws NumberFormatException {
            SearchBookActivity searchBookActivity = SearchBookActivity.this;
            searchBookActivity.m106133G5(searchBookActivity.m106132F5(pdfUrl), 0, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchBookActivity$b */
    public class C25985b implements MySpinner.InterfaceC26037b {
        public C25985b() {
        }

        @Override // com.fanzhou.scholarship.widget.MySpinner.InterfaceC26037b
        /* renamed from: a */
        public void mo106139a(View view, int postion) {
            C6335d.m22919d().mo22909i(SearchBookActivity.this.f99682m1, "on item selected : " + postion);
            if (view.equals(SearchBookActivity.this.f99650Y)) {
                SearchBookActivity searchBookActivity = SearchBookActivity.this;
                searchBookActivity.f99683n = searchBookActivity.f99679l;
                if (searchBookActivity.f99624C0 == postion) {
                    C6335d.m22919d().mo22909i(SearchBookActivity.this.f99682m1, "item all field init");
                    return;
                } else {
                    searchBookActivity.f99624C0 = postion;
                    searchBookActivity.m106177b5();
                    return;
                }
            }
            if (view.equals(SearchBookActivity.this.f99652Z)) {
                SearchBookActivity searchBookActivity2 = SearchBookActivity.this;
                searchBookActivity2.f99683n = searchBookActivity2.f99673i;
                if (searchBookActivity2.f99638P0 == postion) {
                    C6335d.m22919d().mo22909i(SearchBookActivity.this.f99682m1, "item relation init");
                    return;
                } else {
                    searchBookActivity2.f99638P0 = postion;
                    searchBookActivity2.m106177b5();
                    return;
                }
            }
            if (view.equals(SearchBookActivity.this.f99655a0)) {
                SearchBookActivity searchBookActivity3 = SearchBookActivity.this;
                searchBookActivity3.f99683n = searchBookActivity3.f99681m;
                if (searchBookActivity3.f99645V0 == postion) {
                    C6335d.m22919d().mo22909i(SearchBookActivity.this.f99682m1, "item language init");
                    return;
                }
                if (postion == 0) {
                    searchBookActivity3.m106187w5(searchBookActivity3.f99650Y, C25727R.array.all_field_bookch);
                } else {
                    searchBookActivity3.m106187w5(searchBookActivity3.f99650Y, C25727R.array.all_field_booken);
                }
                SearchBookActivity searchBookActivity4 = SearchBookActivity.this;
                searchBookActivity4.f99645V0 = postion;
                searchBookActivity4.f99624C0 = 0;
                searchBookActivity4.f99650Y.setSelection(0);
                SearchBookActivity.this.m106177b5();
            }
        }
    }

    /* renamed from: G5 */
    public boolean m106133G5(String url, int pageType, int pageNo) throws NumberFormatException {
        try {
            Uri uri = Uri.parse(url);
            String queryParameter = uri.getQueryParameter("ssid");
            int i11 = Integer.parseInt(uri.getQueryParameter("usestyle"));
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            if (i11 == 2 && this.f99529u1.isExist(queryParameter)) {
                Activity parent = getParent();
                if (parent == null) {
                    parent = this;
                }
                C6773b.m24663b(parent, "这本书已经存在!");
                return false;
            }
            try {
                C6335d.m22919d().mo22910v("zyl", "--------" + url);
                Intent intent = new Intent();
                intent.setFlags(1073741824);
                intent.setClass(this, PathRequestActivity.class);
                intent.putExtra("bookProtocal", url);
                String strM131669m = C32307c.m131657h().m131669m();
                intent.putExtra(C41199a.f149530c, strM131669m);
                intent.putExtra("uniqueId", this.f99530v1);
                intent.putExtra("page_type", pageType);
                intent.putExtra("page_no", pageNo);
                intent.putExtra("extra_user_name", strM131669m);
                intent.putExtra("extra_cloud_svr", "https://cloud.chaoxing.com/chaoxing_cloud");
                startActivityForResult(intent, 1026561);
                return true;
            } catch (ActivityNotFoundException e11) {
                C6335d.m22919d().mo22909i(this.f99682m1, e11.toString());
                return true;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            return false;
        }
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(SearchBookActivity.class, this, savedInstanceState, 167);
    }

    /* renamed from: F5 */
    public String m106132F5(String downUrl) throws UnsupportedEncodingException {
        String strEncode;
        int iLastIndexOf = downUrl.lastIndexOf("coverurl=");
        if (iLastIndexOf == -1) {
            return downUrl;
        }
        int length = downUrl.length();
        int i11 = iLastIndexOf + 9;
        String strSubstring = downUrl.substring(0, i11);
        String strSubstring2 = downUrl.substring(i11, length);
        StringBuffer stringBuffer = new StringBuffer(strSubstring);
        try {
            strEncode = URLEncoder.encode(strSubstring2, "gb2312");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            strEncode = null;
        }
        stringBuffer.append(strEncode);
        return stringBuffer.toString();
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: e5 */
    public ArrayList<Map<String, Object>> mo105914e5() {
        ArrayList<Map<String, Object>> arrayList = new ArrayList<>();
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.f99645V0;
        if (i11 == 0) {
            sb2.append(C32308d.f124840w0);
        } else if (i11 == 1) {
            sb2.append(C32308d.f124842x0);
        }
        if (this.f99683n != this.f99677k) {
            sb2.append("&sw=" + C26107m.m106670c(this.f99688p1, "GBK"));
            sb2.append("&Pages=" + this.f99634M);
            sb2.append("&Field=");
            if (this.f99624C0 == 0) {
                sb2.append("all");
            } else {
                sb2.append("" + this.f99624C0);
            }
            if (this.f99645V0 == 0) {
                if (this.f99638P0 == 1) {
                    sb2.append("&Sort=3");
                } else {
                    sb2.append("&Sort=0");
                }
            } else if (this.f99638P0 == 1) {
                sb2.append("&Sort=pubyear");
            } else {
                sb2.append("&Sort=");
            }
        } else {
            sb2.append("&sw=" + this.f99642T);
            sb2.append("&allsw=" + m106186t5(this.f99688p1));
            sb2.append("&bCon=y");
            sb2.append("&Pages=" + this.f99634M);
            sb2.append("&Field=all");
            if (this.f99645V0 == 0) {
                sb2.append("&Sort=0");
            } else {
                sb2.append("&Sort=");
            }
        }
        this.f99528t1 = sb2.toString();
        C6335d.m22919d().mo22905d("wsg", "图书搜索地址 >>>>>>> " + this.f99528t1);
        this.f99632K = C32910b.m133796M(this.f99528t1, arrayList);
        String strM106670c = C26107m.m106670c(this.f99688p1, "GBK");
        C26107m.m106675h(String.format(C32308d.f124811i, C32308d.f124813j, 1, strM106670c, strM106670c) + this.f99632K);
        return arrayList;
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: i5 */
    public void mo106134i5() {
        this.f99680l1.put(Integer.valueOf(C25727R.array.all_field_bookch), m106180g5(C25727R.array.all_field_bookch));
        this.f99680l1.put(Integer.valueOf(C25727R.array.all_field_booken), m106180g5(C25727R.array.all_field_booken));
        this.f99680l1.put(Integer.valueOf(C25727R.array.by_relation), m106180g5(C25727R.array.by_relation));
        this.f99680l1.put(Integer.valueOf(C25727R.array.by_language), m106180g5(C25727R.array.by_language));
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: u5 */
    public void mo106136u5() {
        C26022m c26022m = new C26022m(this, this.f99627F);
        this.f99631J = c26022m;
        c26022m.m106261k(this.f99660c);
        this.f99631J.m106256f(new C25984a());
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: x5 */
    public void mo106137x5() {
        m106187w5(this.f99650Y, C25727R.array.all_field_bookch);
        m106187w5(this.f99652Z, C25727R.array.by_relation);
        m106187w5(this.f99655a0, C25727R.array.by_language);
        this.f99650Y.setOnItemSelectedListener(this.f99532x1);
        this.f99652Z.setOnItemSelectedListener(this.f99532x1);
        this.f99655a0.setOnItemSelectedListener(this.f99532x1);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: y5 */
    public void mo105915y5() {
        this.f99621A.setText("图书");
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
            strM167905e = C41488a.m167905e(searchResultInfo.getUrl(), "d", "");
        }
        Intent intent = new Intent(this, (Class<?>) BookDetailActivity.class);
        boolean z11 = false;
        intent.putExtra("type", getIntent().getIntExtra("type", 0));
        intent.putExtra("searchResultInfo", searchResultInfo);
        intent.putExtra("bookDetailUrlInfo", (BookDetailUrlInfo) getIntent().getParcelableExtra("bookDetailUrlInfo"));
        intent.putExtra("dxNumberUrl", dxid);
        intent.putExtra("d", strM167905e);
        if (this.f99645V0 == 0) {
            z11 = true;
        }
        intent.putExtra("language", z11);
        startActivity(intent);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.f99654a && data != null && data.getBooleanExtra("isFinish", false)) {
            finish();
        }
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
