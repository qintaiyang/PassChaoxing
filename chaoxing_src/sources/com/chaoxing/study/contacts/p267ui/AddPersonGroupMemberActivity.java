package com.chaoxing.study.contacts.p267ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AddPersonGroupMemberActivity extends BuildPersonActivity {

    /* renamed from: P */
    public static final int f91393P = 1000;

    /* renamed from: Q */
    public static Executor f91394Q = C10881c.m41487g();

    /* renamed from: L */
    public C24207u f91395L;

    /* renamed from: M */
    public int f91396M = 0;

    /* renamed from: N */
    public boolean f91397N = false;

    /* renamed from: O */
    public String f91398O;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AddPersonGroupMemberActivity$a */
    public class C24214a implements InterfaceC26057a {
        public C24214a() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            AddPersonGroupMemberActivity.this.f91668k.setVisibility(8);
            if (obj == null) {
                return;
            }
            TDataList tDataList = (TDataList) obj;
            if (tDataList.getResult() == 1) {
                AddPersonGroupMemberActivity.this.setResult(-1);
                AddPersonGroupMemberActivity.this.finish();
            } else {
                String errorMsg = tDataList.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，添加个人失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(AddPersonGroupMemberActivity.this, errorMsg).m23623s();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            AddPersonGroupMemberActivity.this.f91668k.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.BuildPersonActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(AddPersonGroupMemberActivity.class, this, savedInstanceState, 140);
    }

    @Override // com.chaoxing.study.contacts.p267ui.BuildPersonActivity
    /* renamed from: l5 */
    public void mo98910l5(List<ContactPersonInfo> list_person) {
        if (this.f91397N) {
            C38006a.m156581c((ArrayList) list_person);
            setResult(-1);
            finish();
        } else {
            this.f91395L.m98841x(this.f91656A.getName(), this.f91656A.getId() + "", list_person, new C24214a());
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.BuildPersonActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.study.contacts.p267ui.BuildPersonActivity
    public void initView() {
        super.initView();
    }

    @Override // com.chaoxing.study.contacts.p267ui.BuildPersonActivity, android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        super.onClick(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.study.contacts.p267ui.BuildPersonActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.study.contacts.p267ui.BuildPersonActivity, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.study.contacts.p267ui.BuildPersonActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.study.contacts.p267ui.BuildPersonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.study.contacts.p267ui.BuildPersonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
