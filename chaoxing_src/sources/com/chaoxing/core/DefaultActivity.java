package com.chaoxing.core;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.core.util.C6774c;
import com.chaoxing.core.util.C6775d;
import com.chaoxing.core.util.C6780i;
import com.chaoxing.core.util.C6783l;
import com.umeng.analytics.MobclickAgent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DefaultActivity extends DefaultFragmentActivity {
    private C6775d appRunningInBackground;

    @Override // com.chaoxing.core.DefaultFragmentActivity
    public <T extends View> T view(int i11) {
        return (T) C6783l.m24760j(this, i11);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity
    public <T extends View> T view(View view, int i11) {
        return (T) C6783l.m24761k(view, i11);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity
    public <T extends View> T create(int i11) {
        return (T) LayoutInflater.from(this).inflate(i11, (ViewGroup) null, false);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C6775d c6775dM24675a = C6775d.m24675a(getApplicationContext());
        this.appRunningInBackground = c6775dM24675a;
        c6775dM24675a.m24678d();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        MobclickAgent.onResume(this);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.appRunningInBackground.m24679e();
        float fM24673a = C6774c.m24673a(this);
        if (fM24673a >= 0.0f) {
            C6780i.m24698c(this, fM24673a);
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.appRunningInBackground.m24680f();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int requestCode) {
        super.startActivityForResult(intent, requestCode);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity
    public void startFragment(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            intent.setClassName(component.getPackageName(), FragmentContainerActivity.class.getName());
            intent.putExtra(com.chaoxing.library.app.FragmentContainerActivity.f26332b, component.getClassName());
            startActivity(intent);
            return;
        }
        throw new IllegalArgumentException("intent must has a ComponentName with class is instance of Fragment");
    }
}
