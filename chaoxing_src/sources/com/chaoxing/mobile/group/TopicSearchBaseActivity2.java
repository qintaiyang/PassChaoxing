package com.chaoxing.mobile.group;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SearchHistoryFragment;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicSearchBaseActivity2 extends TopicSearchBaseActivity implements View.OnClickListener, SearchHistoryFragment.InterfaceC8270d, TextView.OnEditorActionListener, InterfaceC10884f {

    /* renamed from: p */
    public Button f46796p;

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0, getIntent());
        super.onBackPressed();
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity
    /* renamed from: g5 */
    public void mo52479g5() {
        setContentView(C25727R.layout.activity_search2);
    }

    /* renamed from: t5 */
    public Button m52487t5() {
        return this.f46796p;
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity
    /* renamed from: e5 */
    public void mo52478e5() {
        super.mo52478e5();
        this.f46796p = (Button) findViewById(C8207R.id.btnSubmit);
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity
    /* renamed from: h5 */
    public void mo52480h5() {
        super.mo52480h5();
        this.f46796p.setOnClickListener(this);
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity, android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnSubmit) {
            mo52488u5();
        } else if (id2 == C8207R.id.btnBack) {
            m52477c5(this.f46780a);
            onBackPressed();
        } else {
            super.onClick(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.group.TopicSearchBaseActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    /* renamed from: u5 */
    public void mo52488u5() {
    }
}
