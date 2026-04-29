package com.fanzhou.scholarship.p293ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.scholarship.widget.MySpinner;
import com.fanzhou.util.C26107m;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cw.C32307c;
import cw.C32308d;
import java.util.ArrayList;
import java.util.Map;
import p501d1.InterfaceC32369r;
import p556ew.C32910b;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SearchJournalActivity extends SearchResultsActivity {

    /* renamed from: t1 */
    public String f99575t1;

    /* renamed from: u1 */
    public Intent f99576u1;

    /* renamed from: v1 */
    public final String f99577v1 = SearchJournalActivity.class.getSimpleName();

    /* renamed from: w1 */
    public MySpinner.InterfaceC26037b f99578w1 = new C25988a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.SearchJournalActivity$a */
    public class C25988a implements MySpinner.InterfaceC26037b {
        public C25988a() {
        }

        @Override // com.fanzhou.scholarship.widget.MySpinner.InterfaceC26037b
        /* renamed from: a */
        public void mo106139a(View view, int postion) {
            if (view.equals(SearchJournalActivity.this.f99650Y)) {
                SearchJournalActivity searchJournalActivity = SearchJournalActivity.this;
                searchJournalActivity.f99683n = searchJournalActivity.f99679l;
                if (searchJournalActivity.f99624C0 == postion) {
                    return;
                }
                searchJournalActivity.f99624C0 = postion;
                searchJournalActivity.m106177b5();
                return;
            }
            if (view.equals(SearchJournalActivity.this.f99652Z)) {
                SearchJournalActivity searchJournalActivity2 = SearchJournalActivity.this;
                searchJournalActivity2.f99683n = searchJournalActivity2.f99673i;
                if (searchJournalActivity2.f99638P0 == postion) {
                    return;
                }
                searchJournalActivity2.f99638P0 = postion;
                searchJournalActivity2.m106177b5();
                return;
            }
            if (view.equals(SearchJournalActivity.this.f99655a0)) {
                SearchJournalActivity searchJournalActivity3 = SearchJournalActivity.this;
                searchJournalActivity3.f99683n = searchJournalActivity3.f99681m;
                if (searchJournalActivity3.f99645V0 == postion) {
                    return;
                }
                if (postion == 0) {
                    searchJournalActivity3.m106187w5(searchJournalActivity3.f99650Y, C25727R.array.all_field_journalch);
                } else {
                    searchJournalActivity3.m106187w5(searchJournalActivity3.f99650Y, C25727R.array.all_field_journalen);
                }
                SearchJournalActivity searchJournalActivity4 = SearchJournalActivity.this;
                searchJournalActivity4.f99645V0 = postion;
                searchJournalActivity4.f99624C0 = 0;
                searchJournalActivity4.f99650Y.setSelection(0);
                SearchJournalActivity.this.m106177b5();
            }
        }
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(SearchJournalActivity.class, this, savedInstanceState, Integer.valueOf(InterfaceC32369r.f125189b1));
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: e5 */
    public ArrayList<Map<String, Object>> mo105914e5() {
        ArrayList<Map<String, Object>> arrayList = new ArrayList<>();
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.f99645V0;
        if (i11 == 0) {
            sb2.append(new String(String.format(C32308d.f124844y0, Integer.valueOf(C32307c.m131657h().m131666j()))));
        } else if (i11 == 1) {
            sb2.append(C32308d.f124846z0);
        }
        if (this.f99683n != this.f99677k) {
            sb2.append("&sw=" + C26107m.m106670c(this.f99688p1, "GBK"));
            sb2.append("&Pages=" + this.f99634M);
            sb2.append("&Field=");
            int i12 = this.f99624C0;
            if (i12 == 0) {
                sb2.append("all");
            } else if (this.f99645V0 != 0 || (i12 != 4 && i12 != 5)) {
                sb2.append("" + this.f99624C0);
            } else if (i12 == 4) {
                sb2.append("6");
            } else if (i12 == 5) {
                sb2.append("4");
            }
            if (this.f99638P0 == 1) {
                sb2.append("&isort=1");
            } else if (this.f99645V0 == 0) {
                sb2.append("&isort=0");
            } else {
                sb2.append("&Sort=0");
            }
        } else {
            sb2.append("&sw=" + this.f99642T);
            sb2.append("&allsw=" + m106186t5(this.f99688p1));
            sb2.append("&bCon=y");
            sb2.append("&Pages=" + this.f99634M);
            sb2.append("&Field=all");
            if (this.f99645V0 == 0) {
                sb2.append("&isort=0");
            } else {
                sb2.append("&Sort=0");
            }
        }
        this.f99575t1 = sb2.toString();
        C6335d.m22919d().mo22905d("wsg", "期刊搜索地址 >>>>>>> " + this.f99575t1);
        this.f99632K = C32910b.m133795L(this.f99575t1, arrayList);
        String strM106670c = C26107m.m106670c(this.f99688p1, "GBK");
        C26107m.m106675h(String.format(C32308d.f124811i, C32308d.f124801d, 12, strM106670c, strM106670c) + this.f99632K);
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
    /* renamed from: j5 */
    public void mo106135j5(SearchResultInfo searchResultInfo) {
        Intent intent = new Intent(this, (Class<?>) JournalDetailActivity.class);
        String from = searchResultInfo.getFrom();
        intent.putExtra("searchResultInfo", searchResultInfo);
        intent.putExtra(C40304w.f146842v, from);
        intent.putExtra(JournalDetailActivity.f99328c, this.f99645V0 == 0);
        startActivity(intent);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: u5 */
    public void mo106136u5() {
        C26022m c26022m = new C26022m(this, this.f99627F, C25727R.layout.search_results_journal_list_item);
        this.f99631J = c26022m;
        c26022m.m106261k(this.f99663d);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: x5 */
    public void mo106137x5() {
        m106187w5(this.f99650Y, C25727R.array.all_field_journalch);
        m106187w5(this.f99652Z, C25727R.array.by_relation);
        m106187w5(this.f99655a0, C25727R.array.by_language);
        this.f99650Y.setOnItemSelectedListener(this.f99578w1);
        this.f99652Z.setOnItemSelectedListener(this.f99578w1);
        this.f99655a0.setOnItemSelectedListener(this.f99578w1);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity
    /* renamed from: y5 */
    public void mo105915y5() {
        if (this.f99636O) {
            this.f99621A.setText("期刊");
            return;
        }
        this.f99621A.setText(this.f99576u1.getStringExtra("title"));
        this.f99625D.setVisibility(8);
        this.f99626E.setVisibility(8);
    }

    @Override // com.fanzhou.scholarship.p293ui.SearchResultsActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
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
