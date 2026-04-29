package com.chaoxing.study.contacts.p267ui;

import android.os.Bundle;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.study.contacts.C24133R;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AddMemberActivity extends BaseActivity {
    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_common_fragment);
        getSupportFragmentManager().beginTransaction().add(C24133R.id.flContainer, AddMemberFragment.m98880L9(getIntent().getBundleExtra("args"))).commit();
    }
}
