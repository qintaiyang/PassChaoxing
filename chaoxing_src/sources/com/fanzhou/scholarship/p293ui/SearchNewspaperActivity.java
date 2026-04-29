package com.fanzhou.scholarship.p293ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.fanzhou.C25727R;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.scholarship.widget.MySpinner;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26109o;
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
import p1100xv.C41488a;
import p1161zl.C41948a;
import p556ew.C32910b;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SearchNewspaperActivity extends SearchResultsActivity {

    /* renamed from: D1 */
    public static final int f99582D1 = 0;

    /* renamed from: E1 */
    public static final int f99583E1 = 1;

    /* renamed from: F1 */
    public static final int f99584F1 = 2;

    /* renamed from: G1 */
    public static final int f99585G1 = 4;

    /* renamed from: H1 */
    public static final int f99586H1 = 5;

    /* renamed from: A1 */
    public boolean f99587A1;

    /* renamed from: B1 */
    public C26023n f99588B1;

    /* renamed from: C1 */
    public MySpinner.InterfaceC26037b f99589C1 = new C25989a();

    /* renamed from: t1 */
    public String f99590t1;

    /* renamed from: u1 */
    public String f99591u1;

    /* renamed from: v1 */
    public String f99592v1;

    /* renamed from: w1 */
    public int[] f99593w1;

    /* renamed from: x1 */
    public int[] f99594x1;

    /* renamed from: y1 */
    public int f99595y1;

    /* renamed from: z1 */
    public int f99596z1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchNewspaperActivity$a */
    public class C25989a implements MySpinner.InterfaceC26037b {
        public C25989a() {
        }

        @Override // com.fanzhou.scholarship.widget.MySpinner.InterfaceC26037b
        /* renamed from: a */
        public void mo106139a(View view, int position) {
            if (view.equals(SearchNewspaperActivity.this.f99650Y)) {
                SearchNewspaperActivity searchNewspaperActivity = SearchNewspaperActivity.this;
                searchNewspaperActivity.f99683n = searchNewspaperActivity.f99679l;
                if (position < 0 || position >= searchNewspaperActivity.f99593w1.length || SearchNewspaperActivity.this.f99595y1 == SearchNewspaperActivity.this.f99593w1[position]) {
                    return;
                }
                SearchNewspaperActivity searchNewspaperActivity2 = SearchNewspaperActivity.this;
                searchNewspaperActivity2.f99595y1 = searchNewspaperActivity2.f99593w1[position];
                SearchNewspaperActivity.this.m106177b5();
                return;
            }
            if (!view.equals(SearchNewspaperActivity.this.f99652Z)) {
                if (view.equals(SearchNewspaperActivity.this.f99655a0)) {
                    SearchNewspaperActivity searchNewspaperActivity3 = SearchNewspaperActivity.this;
                    searchNewspaperActivity3.f99683n = searchNewspaperActivity3.f99681m;
                    return;
                }
                return;
            }
            SearchNewspaperActivity searchNewspaperActivity4 = SearchNewspaperActivity.this;
            searchNewspaperActivity4.f99683n = searchNewspaperActivity4.f99673i;
            if (position < 0 || position >= searchNewspaperActivity4.f99593w1.length || SearchNewspaperActivity.this.f99596z1 == SearchNewspaperActivity.this.f99594x1[position]) {
                return;
            }
            SearchNewspaperActivity searchNewspaperActivity5 = SearchNewspaperActivity.this;
            searchNewspaperActivity5.f99596z1 = searchNewspaperActivity5.f99594x1[position];
            SearchNewspaperActivity.this.m106177b5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchNewspaperActivity$b */
    public class DialogInterfaceOnClickListenerC25990b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f99598a;

        /* renamed from: b */
        public final /* synthetic */ String f99599b;

        public DialogInterfaceOnClickListenerC25990b(final EditText val$etEmail, final String val$url) {
            this.f99598a = val$etEmail;
            this.f99599b = val$url;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            String strM106265b = SearchNewspaperActivity.this.f99588B1.m106265b();
            String string = this.f99598a.getText().toString();
            if (!C26109o.m106681a(string)) {
                C6518a.m23605j(SearchNewspaperActivity.this, C25727R.string.please_input_your_email_correctly).m23623s();
            } else if (TextUtils.isEmpty(strM106265b)) {
                C6518a.m23606k(SearchNewspaperActivity.this, "请输入验证码").m23623s();
            } else {
                SearchNewspaperActivity.this.m106158R5(this.f99599b, string, strM106265b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchNewspaperActivity$c */
    public class C25991c extends Thread {
        final /* synthetic */ String val$email;
        final /* synthetic */ String val$transferUrl;
        final /* synthetic */ String val$verifyCode;

        public C25991c(final String val$transferUrl, final String val$email, final String val$verifyCode) {
            this.val$transferUrl = val$transferUrl;
            this.val$email = val$email;
            this.val$verifyCode = val$verifyCode;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SearchNewspaperActivity.this.m106175E5(this.val$transferUrl, this.val$email, SearchNewspaperActivity.this.f99590t1 + (SearchNewspaperActivity.this.m106179f5() + 1) + "&jpagesize=1", this.val$verifyCode);
        }
    }

    /* renamed from: P5 */
    private void m106157P5(final String url) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.document_transfer, (ViewGroup) null);
        EditText editText = (EditText) viewInflate.findViewById(C25727R.id.etEmail);
        C26023n c26023n = new C26023n();
        this.f99588B1 = c26023n;
        c26023n.m106269f(viewInflate);
        C32307c c32307cM131657h = C32307c.m131657h();
        if (!TextUtils.isEmpty(c32307cM131657h.m131664g())) {
            editText.setText(c32307cM131657h.m131664g());
            editText.setFocusable(false);
        }
        if (this.f99587A1) {
            editText.setEnabled(false);
        }
        customerDialog.m24870i(viewInflate);
        customerDialog.m24867L(C25727R.string.submit, new DialogInterfaceOnClickListenerC25990b(editText, url)).m24862G(C25727R.string.cancel, null);
        customerDialog.show();
        this.f99588B1.m106266c();
    }

    /* renamed from: R5 */
    public void m106158R5(final String transferUrl, final String email, final String verifyCode) {
        this.f99635N.setMessage(getString(C25727R.string.transmiting));
        this.f99635N.show();
        C6778g.m24682d().m24683a(this.f99635N);
        new C25991c(transferUrl, email, verifyCode).start();
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: e5 */
    public ArrayList<Map<String, Object>> mo105914e5() {
        ArrayList<Map<String, Object>> arrayList = new ArrayList<>();
        if (!C6782k.m24737l(this.f99591u1)) {
            this.f99590t1 = this.f99591u1;
        } else if (this.f99683n == this.f99677k) {
            this.f99590t1 = String.format(C32308d.f124790V, this.f99642T, m106186t5(this.f99688p1), 0, Integer.valueOf(this.f99673i), "y");
        } else {
            this.f99590t1 = String.format(C32308d.f124790V, C26107m.m106670c(this.f99688p1, "GBK"), "", Integer.valueOf(this.f99595y1), Integer.valueOf(this.f99596z1), "");
        }
        this.f99632K = C32910b.m133796M(this.f99590t1 + this.f99634M, arrayList);
        String strM106670c = C26107m.m106670c(this.f99688p1, "GBK");
        C26107m.m106675h(String.format(C32308d.f124811i, C32308d.f124803e, 24, strM106670c, strM106670c) + this.f99632K);
        return arrayList;
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: i5 */
    public void mo106134i5() {
        this.f99680l1.put(Integer.valueOf(C25727R.array.all_field_journalch), m106180g5(C25727R.array.all_field_journalch));
        this.f99680l1.put(Integer.valueOf(C25727R.array.all_field_journalen), m106180g5(C25727R.array.all_field_journalen));
        this.f99680l1.put(Integer.valueOf(C25727R.array.by_relation), m106180g5(C25727R.array.by_relation));
        this.f99680l1.put(Integer.valueOf(C25727R.array.by_language), m106180g5(C25727R.array.by_language));
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: u5 */
    public void mo106136u5() {
        C26022m c26022m = new C26022m(this, this.f99627F, C25727R.layout.search_results_journal_list_item);
        this.f99631J = c26022m;
        c26022m.m106261k(this.f99665e);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: x5 */
    public void mo106137x5() {
        m106187w5(this.f99650Y, C25727R.array.all_field_newspaper);
        m106187w5(this.f99652Z, C25727R.array.by_relation);
        m106187w5(this.f99655a0, C25727R.array.by_language);
        this.f99650Y.setOnItemSelectedListener(this.f99589C1);
        this.f99652Z.setOnItemSelectedListener(this.f99589C1);
        this.f99655a0.setOnItemSelectedListener(this.f99589C1);
        this.f99648X.setVisibility(8);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: y5 */
    public void mo105915y5() {
        if (C6782k.m24737l(this.f99592v1)) {
            this.f99621A.setText("报纸");
        } else {
            this.f99621A.setText(this.f99592v1);
            this.f99626E.setVisibility(8);
        }
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: j5 */
    public void mo106135j5(final SearchResultInfo searchResultInfo) {
        String dxid = searchResultInfo.getDxid();
        if (!C6782k.m24737l(searchResultInfo.getReaderUrl())) {
            Intent intent = new Intent(this, (Class<?>) NewsPaperWebViewer.class);
            intent.putExtra("url", searchResultInfo.getReaderUrl());
            intent.putExtra("title", searchResultInfo.getTitle());
            intent.putExtra("durl", searchResultInfo.getUrl());
            if (C6782k.m24737l(dxid)) {
                dxid = C41488a.m167905e(searchResultInfo.getReaderUrl(), C41948a.c.f152355i, "");
            }
            intent.putExtra(C41948a.c.f152355i, dxid);
            intent.putExtra("from", searchResultInfo.getFrom());
            startActivity(intent);
            HashMap map = new HashMap();
            map.put("dxNumber", dxid);
            map.put("d", C41488a.m167905e(searchResultInfo.getUrl(), "d", ""));
            C26112r.m106768l0(this, C41488a.m167902b(map));
            return;
        }
        if (C6782k.m24737l(searchResultInfo.getFirsturl()) && !searchResultInfo.isHasFirst()) {
            this.f99629H.obtainMessage(8).sendToTarget();
        } else {
            this.f99587A1 = !C6782k.m24737l(C32307c.m131657h().m131664g());
            m106157P5(searchResultInfo.getFirsturl());
        }
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        this.f99673i = 2;
        this.f99677k = 5;
        this.f99593w1 = new int[]{0, 1, 2, 5, 4};
        this.f99594x1 = new int[]{2, this.f99675j};
        this.f99595y1 = 0;
        this.f99596z1 = 2;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        this.f99591u1 = intent.getStringExtra(C40097a.c.f146145g);
        this.f99592v1 = intent.getStringExtra("title");
        this.f99633L = false;
        if (this.f99688p1 == null) {
            this.f99625D.setVisibility(8);
        }
        mo105915y5();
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
