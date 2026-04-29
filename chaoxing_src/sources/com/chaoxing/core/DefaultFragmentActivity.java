package com.chaoxing.core;

import android.R;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import be.C2947a;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.util.C6774c;
import com.chaoxing.core.util.C6775d;
import com.chaoxing.core.util.C6780i;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8163b;
import com.umeng.analytics.MobclickAgent;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DefaultFragmentActivity extends AppCompatActivity implements View.OnLayoutChangeListener {
    public static final int RESULT_TO_MAIN_PAGE = -3;
    private C6775d appRunningInBackground = null;
    protected int keyHeight = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.DefaultFragmentActivity$a */
    public class C6756a implements Observer<Boolean> {
        public C6756a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean protectedMode) {
            if (Build.VERSION.SDK_INT >= 23) {
                DefaultFragmentActivity.this.setStatusBarColor();
            }
        }
    }

    public int getBaseStatusBarColor() {
        return -1;
    }

    public <T extends View> T view(int i11) {
        return (T) C6783l.m24760j(this, i11);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v11, int left, int top2, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        if (oldBottom != 0 && bottom != 0 && oldBottom - bottom > this.keyHeight) {
            onKeyboardShow();
        } else {
            if (oldBottom == 0 || bottom == 0 || bottom - oldBottom <= this.keyHeight) {
                return;
            }
            onKeyboardHiden();
        }
    }

    public void showKeyboard(View view) {
        ((InputMethodManager) getSystemService("input_method")).showSoftInput(view, 1);
    }

    public <T extends View> T view(View view, int i11) {
        return (T) C6783l.m24761k(view, i11);
    }

    /* renamed from: O4 */
    private View m24556O4() {
        return ((ViewGroup) findViewById(R.id.content)).getChildAt(0);
    }

    public <T extends View> T create(int i11) {
        return (T) LayoutInflater.from(this).inflate(i11, (ViewGroup) null, false);
    }

    public void hideKeyboard() {
        if (getCurrentFocus() != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        }
    }

    public void observeProtectionMode() {
        C2947a.m4224h(C8104e.m30969l().m30984r(), Boolean.class).observe(this, new C6756a());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        if (fragments != null) {
            for (Fragment fragment : fragments) {
                if (fragment != null) {
                    fragment.onActivityResult(requestCode, resultCode, data);
                }
            }
        }
        if (resultCode == -3) {
            if (!(getPackageName() + ".main.ui.MainTabActivity").equals(getClass().getName())) {
                setResult(resultCode, data);
                finish();
            } else if (data != null) {
                String stringExtra = data.getStringExtra("tag");
                if (!TextUtils.isEmpty(stringExtra)) {
                    setCurTab(stringExtra);
                }
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        if (fragments != null) {
            for (Fragment fragment : fragments) {
                if (fragment != null && (fragment instanceof DefaultFragment)) {
                    DefaultFragment defaultFragment = (DefaultFragment) fragment;
                    if (defaultFragment.mo24544i9()) {
                        defaultFragment.mo24536n9();
                    }
                }
            }
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStatusBarColor();
        observeProtectionMode();
        C6775d c6775dM24675a = C6775d.m24675a(getApplicationContext());
        this.appRunningInBackground = c6775dM24675a;
        c6775dM24675a.m24678d();
        this.keyHeight = C6515e.m23596a(this).getHeight() / 4;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        hideKeyboard();
        MobclickAgent.onPause(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        MobclickAgent.onResume(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        float fM24673a = C6774c.m24673a(this);
        if (fM24673a >= 0.0f) {
            C6780i.m24698c(this, fM24673a);
        }
        this.appRunningInBackground.m24679e();
        View viewM24556O4 = m24556O4();
        if (viewM24556O4 != null) {
            viewM24556O4.addOnLayoutChangeListener(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.appRunningInBackground.m24680f();
    }

    public void setStatusBarColor() {
        int baseStatusBarColor = getBaseStatusBarColor();
        boolean z11 = true;
        if (C8104e.m30969l().m30986t()) {
            Window window = getWindow();
            int iM30982p = C8104e.m30969l().m30982p();
            if (baseStatusBarColor != 0 && baseStatusBarColor != -1) {
                z11 = false;
            }
            C8163b.m31316i(window, iM30982p, baseStatusBarColor, z11);
            return;
        }
        Window window2 = getWindow();
        if (baseStatusBarColor != 0 && baseStatusBarColor != -1) {
            z11 = false;
        }
        C8163b.m31317j(window2, baseStatusBarColor, z11);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int requestCode) {
        super.startActivityForResult(intent, requestCode);
    }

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

    public void startFragmentForResult(Intent intent, int requestCode) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            intent.setClassName(component.getPackageName(), FragmentContainerActivity.class.getName());
            intent.putExtra(com.chaoxing.library.app.FragmentContainerActivity.f26332b, component.getClassName());
            startActivityForResult(intent, requestCode);
            return;
        }
        throw new IllegalArgumentException("intent must has a ComponentName with class is instance of Fragment");
    }

    public void setCurTab(String tag) {
    }

    public void onKeyboardHiden() {
    }

    public void onKeyboardShow() {
    }
}
