package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0165e;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity;
import com.chaoxing.mobile.editor.C12153f;
import com.chaoxing.mobile.note.p238ui.ShareDynamicListFragmentNew;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.List;
import ne.InterfaceC37917m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicSearchActivity extends SwipeBackSearchForChoiceModelActivity implements ShareDynamicListFragmentNew.InterfaceC18163f1, InterfaceC37917m {

    /* renamed from: r */
    public ShareDynamicListFragmentNew f65553r;

    /* renamed from: s */
    public boolean f65554s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicSearchActivity$a */
    public class ViewOnClickListenerC18208a implements View.OnClickListener {
        public ViewOnClickListenerC18208a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareDynamicSearchActivity.this.m71314l5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // ne.InterfaceC37917m
    /* renamed from: e4 */
    public boolean mo60523e4() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m71314l5() {
        ShareDynamicListFragmentNew shareDynamicListFragmentNew = this.f65553r;
        if (shareDynamicListFragmentNew != null) {
            shareDynamicListFragmentNew.m71276mc(true);
            this.f27064e.setVisibility(8);
        }
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, com.chaoxing.mobile.common.InterfaceC10884f
    /* renamed from: D5 */
    public String mo31697D5() {
        List<String> listM71285vb;
        StringBuilder sb2 = new StringBuilder();
        ShareDynamicListFragmentNew shareDynamicListFragmentNew = this.f65553r;
        if (shareDynamicListFragmentNew != null && (listM71285vb = shareDynamicListFragmentNew.m71285vb()) != null) {
            Iterator<String> it = listM71285vb.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(",");
            }
        }
        String string = sb2.toString();
        return C26117w.m106867s(string) ? super.mo31697D5() : string;
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity
    /* renamed from: b5 */
    public InterfaceC0165e mo31736b5() {
        ShareDynamicListFragmentNew shareDynamicListFragmentNew = new ShareDynamicListFragmentNew();
        this.f65553r = shareDynamicListFragmentNew;
        shareDynamicListFragmentNew.m71281qc(this);
        return this.f65553r;
    }

    @Override // com.chaoxing.mobile.note.p238ui.ShareDynamicListFragmentNew.InterfaceC18163f1
    /* renamed from: e */
    public void mo71292e(boolean has) {
        this.f65554s = has;
        ShareDynamicListFragmentNew shareDynamicListFragmentNew = this.f65553r;
        if (shareDynamicListFragmentNew == null || shareDynamicListFragmentNew.m71246Fb()) {
            return;
        }
        if (has) {
            this.f27064e.setVisibility(0);
        } else {
            this.f27064e.setVisibility(8);
        }
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ShareDynamicListFragmentNew shareDynamicListFragmentNew = this.f65553r;
        if (shareDynamicListFragmentNew != null && shareDynamicListFragmentNew.m71244Eb()) {
            super.onBackPressed();
            return;
        }
        ShareDynamicListFragmentNew shareDynamicListFragmentNew2 = this.f65553r;
        if (shareDynamicListFragmentNew2 == null || !shareDynamicListFragmentNew2.m71246Fb() || !this.f65554s) {
            super.onBackPressed();
        } else {
            this.f65553r.m71276mc(false);
            this.f27064e.setVisibility(0);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity
    /* renamed from: e5 */
    public void mo31738e5(String keyword) {
        super.mo31738e5(keyword);
        if ("editorTest".equals(keyword)) {
            C12153f.m46850k().m46854m(this);
        }
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        this.f27060a = 21;
        m31740g5(true);
        super.onCreate(savedInstanceState);
        this.f27064e.setVisibility(8);
        this.f27064e.setTextColor(getResources().getColor(C8207R.color.normal_blue));
        this.f27064e.setText(C8207R.string.pcenter_notes_my_reorder);
        this.f27064e.setOnClickListener(new ViewOnClickListenerC18208a());
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // com.chaoxing.mobile.note.p238ui.ShareDynamicListFragmentNew.InterfaceC18163f1
    /* renamed from: z2 */
    public void mo71293z2() {
        m71314l5();
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, am.InterfaceC0162b
    /* renamed from: k4 */
    public void mo913k4(int selCount) {
    }
}
