package com.chaoxing.mobile.app;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import p740le.C37443h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BaseActivity2 extends BaseActivity implements View.OnLayoutChangeListener {

    /* renamed from: a */
    public int f26982a = 0;

    /* renamed from: b */
    public boolean f26983b = false;

    /* renamed from: U4 */
    public void m31657U4() {
        hideSoftInput(null);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v11, int left, int top2, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        int i11;
        if (oldBottom != 0 && bottom != 0 && (i11 = oldBottom - bottom) >= this.f26982a) {
            this.f26983b = true;
            this.f26982a = i11;
            onKeyboardShow();
        } else {
            if (oldBottom == 0 || bottom == 0 || bottom - oldBottom < this.f26982a) {
                return;
            }
            this.f26983b = false;
            onKeyboardHiden();
        }
    }

    /* renamed from: T4 */
    private View m31656T4() {
        return ((ViewGroup) findViewById(R.id.content)).getChildAt(0);
    }

    /* renamed from: W4 */
    public void m31658W4(Intent intent, int requestCode) {
        startFragmentForResult(intent, requestCode);
    }

    /* renamed from: X4 */
    public void m31659X4(Intent intent) {
        startFragment(intent);
    }

    public void hideSoftInput(View view) {
        if (isFinishing()) {
            return;
        }
        if (view == null) {
            view = getCurrentFocus();
            if (view == null) {
                view = getWindow().getDecorView().getRootView();
            }
            if (view == null) {
                view = new View(this);
            }
        }
        C37443h.m153810a(view);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f26982a = C6515e.m23596a(this).getHeight() / 4;
    }

    public void onKeyboardHiden() {
        C37443h.f138178b = System.currentTimeMillis();
    }

    public void onKeyboardShow() {
        C37443h.f138177a = System.currentTimeMillis();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        View viewM31656T4 = m31656T4();
        if (viewM31656T4 != null) {
            viewM31656T4.addOnLayoutChangeListener(this);
        }
    }

    public void showSoftInput(View view) {
        if (isFinishing()) {
            return;
        }
        C37443h.m153811b(view);
    }

    public void startFragment(Intent intent) {
        try {
            C8107h.m31046a(this, Class.forName(intent.getComponent().getClassName()), intent.getExtras());
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
        }
    }

    public void startFragmentForResult(Intent intent, int requestCode) {
        try {
            C8107h.m31048c(this, Class.forName(intent.getComponent().getClassName()), intent.getExtras(), requestCode);
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
        }
    }
}
