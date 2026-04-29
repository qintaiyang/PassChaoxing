package com.chaoxing.mobile.search.p249ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.chaoxing.mobile.search.p249ui.SearchHistoryFragment;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BaseSearchActivity2 extends BaseSearchActivity implements View.OnClickListener, SearchHistoryFragment.InterfaceC21900c, TextView.OnEditorActionListener {

    /* renamed from: o */
    public Button f80858o;

    @Override // com.chaoxing.mobile.search.p249ui.BaseSearchActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0, getIntent());
        super.onBackPressed();
    }

    @Override // com.chaoxing.mobile.search.p249ui.BaseSearchActivity
    /* renamed from: g5 */
    public void mo87423g5() {
        setContentView(C25727R.layout.activity_search2);
    }

    /* renamed from: t5 */
    public Button m87428t5() {
        return this.f80858o;
    }

    @Override // com.chaoxing.mobile.search.p249ui.BaseSearchActivity
    /* renamed from: e5 */
    public void mo87422e5() {
        super.mo87422e5();
        this.f80858o = (Button) findViewById(C25727R.id.btnSubmit);
    }

    @Override // com.chaoxing.mobile.search.p249ui.BaseSearchActivity
    /* renamed from: h5 */
    public void mo87424h5() {
        super.mo87424h5();
        this.f80858o.setOnClickListener(this);
    }

    @Override // com.chaoxing.mobile.search.p249ui.BaseSearchActivity, android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.btnSubmit) {
            m87429u5();
        } else if (id2 == C25727R.id.btnBack) {
            m87421c5(this.f80843a);
            onBackPressed();
        } else {
            super.onClick(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.search.p249ui.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    /* renamed from: u5 */
    public void m87429u5() {
    }
}
