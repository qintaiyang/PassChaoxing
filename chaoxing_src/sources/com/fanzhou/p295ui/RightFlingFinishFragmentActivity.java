package com.fanzhou.p295ui;

import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.chaoxing.core.DefaultFragmentActivity;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RightFlingFinishFragmentActivity extends DefaultFragmentActivity {

    /* renamed from: a */
    public GestureDetector f100110a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.ui.RightFlingFinishFragmentActivity$a */
    public class C26068a extends GestureDetectorOnGestureListenerC26105k {
        public C26068a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            RightFlingFinishFragmentActivity.this.finish();
        }
    }

    /* renamed from: Q4 */
    public GestureDetector m106484Q4() {
        return this.f100110a;
    }

    /* renamed from: T4 */
    public void m106485T4(GestureDetector gestureDetector) {
        this.f100110a = gestureDetector;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        if (m106484Q4().onTouchEvent(ev2)) {
            return true;
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m106485T4(new GestureDetector(this, new C26068a(this)));
    }
}
