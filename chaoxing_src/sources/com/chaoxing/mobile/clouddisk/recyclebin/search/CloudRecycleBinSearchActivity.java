package com.chaoxing.mobile.clouddisk.recyclebin.search;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.app.BaseSearchActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudRecycleBinSearchActivity extends BaseSearchActivity {

    /* renamed from: q */
    public CloudRecycleBinSearchFragment f35112q;

    @Override // com.chaoxing.mobile.app.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        m31673i5(false);
        super.onCreate(savedInstanceState);
    }

    /* renamed from: n5 */
    public static void m39645n5(Context context) {
        context.startActivity(new Intent(context, (Class<?>) CloudRecycleBinSearchActivity.class));
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: e5 */
    public Fragment mo26016e5() {
        if (this.f35112q == null) {
            this.f35112q = CloudRecycleBinSearchFragment.m39648l9();
        }
        return this.f35112q;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: g5 */
    public void mo26017g5(String keyword) {
        CloudRecycleBinSearchFragment cloudRecycleBinSearchFragment = this.f35112q;
        if (cloudRecycleBinSearchFragment == null || !cloudRecycleBinSearchFragment.isAdded()) {
            return;
        }
        this.f35112q.m39652o9(keyword);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
