package com.chaoxing.mobile.login.p231ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.C16760h;
import com.chaoxing.mobile.login.ValidInvitationCodeResult;
import com.chaoxing.mobile.login.util.C16861a;
import com.chaoxing.mobile.main.p235ui.C17118f;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24169d;
import com.coremedia.iso.boxes.TrackReferenceTypeBox;
import com.fanzhou.p294to.TMsgNew;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CompleteValueActivity extends DefaultFragmentActivity implements View.OnClickListener {

    /* renamed from: a */
    public InputMethodManager f59843a;

    /* renamed from: b */
    public TextView f59844b;

    /* renamed from: c */
    public Button f59845c;

    /* renamed from: d */
    public EditText f59846d;

    /* renamed from: e */
    public View f59847e;

    /* renamed from: f */
    public String f59848f;

    /* renamed from: g */
    public int f59849g;

    /* renamed from: h */
    public boolean f59850h = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.CompleteValueActivity$a */
    public class C16826a extends C26058b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.login.ui.CompleteValueActivity$a$a */
        public class a implements InterfaceC24070g0 {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24070g0
            /* renamed from: a */
            public boolean mo65079a(Account account) {
                account.setInvitecode(CompleteValueActivity.this.f59848f);
                return true;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.login.ui.CompleteValueActivity$a$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        public C16826a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            CompleteValueActivity.this.f59847e.setVisibility(8);
            TMsgNew tMsgNew = (TMsgNew) obj;
            if (tMsgNew.getResult() == 1) {
                if (C26117w.m106865q(AccountManager.m97946E().m97969F().getInvitecode())) {
                    AccountManager.m97946E().m98006X0(new a());
                }
                CompleteValueActivity.this.finish();
            } else if (tMsgNew.getResult() == 0) {
                if (tMsgNew.getErrorCode() == null) {
                    C6518a.m23606k(CompleteValueActivity.this, tMsgNew.getErrorMsg()).m23623s();
                } else if (C26117w.m106852d(tMsgNew.getErrorCode(), "-3")) {
                    C6518a.m23606k(CompleteValueActivity.this, tMsgNew.getErrorMsg()).m23623s();
                    AccountManager.m97946E().m98044x0();
                    CompleteValueActivity.this.finish();
                } else if (C26117w.m106852d(tMsgNew.getErrorCode(), "-4")) {
                    String errorMsg = tMsgNew.getErrorMsg();
                    if (!C26117w.m106867s(errorMsg)) {
                        new CustomerDialog(CompleteValueActivity.this).m24858C(errorMsg).m24867L(C8207R.string.f26861ok, new b()).show();
                    }
                } else {
                    String errorMsg2 = tMsgNew.getErrorMsg();
                    if (C26115u.m106829l(errorMsg2)) {
                        errorMsg2 = "邀请码验证失败";
                    }
                    C6518a.m23606k(CompleteValueActivity.this, errorMsg2).m23623s();
                }
            } else if (tMsgNew.getResult() == 2) {
                C6518a.m23606k(CompleteValueActivity.this, tMsgNew.getMsgOk()).m23623s();
                Intent intent = new Intent();
                intent.putExtra("refreshTabHost", true);
                CompleteValueActivity.this.m65170e5(-1, intent);
            } else if (tMsgNew.getResult() == 3) {
                CompleteValueActivity.this.m65169c5();
            } else if (tMsgNew.getResult() == 4) {
                CompleteValueActivity.this.m65168b5((ValidInvitationCodeResult) tMsgNew.getMsg());
            }
            CompleteValueActivity.this.f59850h = true;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            CompleteValueActivity.this.f59850h = false;
            ((TextView) CompleteValueActivity.this.f59847e.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.validating);
            CompleteValueActivity.this.f59847e.setVisibility(0);
        }
    }

    /* renamed from: h5 */
    private void m65167h5() {
        this.f59844b = (TextView) findViewById(C8207R.id.tvTitle);
        this.f59846d = (EditText) findViewById(C8207R.id.editGroupName);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f59847e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f59845c = button;
        button.setText(C8207R.string.btn_right_save);
        this.f59845c.setTextColor(getResources().getColor(C8207R.color.user_change_btn));
        this.f59845c.setTextSize(16.0f);
        this.f59845c.setVisibility(0);
        this.f59845c.setOnClickListener(this);
        ((Button) findViewById(C8207R.id.btnLeft)).setOnClickListener(this);
        ((ImageView) findViewById(C8207R.id.iv_delete)).setOnClickListener(this);
    }

    /* renamed from: b5 */
    public final void m65168b5(final ValidInvitationCodeResult validResult) {
        if (validResult != null) {
            String des = validResult.getDes();
            if (C26117w.m106867s(des)) {
                des = "请完善信息";
            }
            String field = validResult.getField();
            Intent intent = new Intent(this, (Class<?>) CompleteValueActivity.class);
            intent.putExtra("title", des);
            intent.putExtra(TrackReferenceTypeBox.TYPE1, field);
            intent.putExtra(InviteCodeManager.f81663c, validResult.getInvitecode());
            intent.putExtra(C40304w.f146840t, this.f59849g);
            startActivityForResult(intent, C17118f.f61101m);
        }
    }

    /* renamed from: f5 */
    public void m65171f5() {
        this.f59843a.hideSoftInputFromWindow(this.f59846d.getWindowToken(), 0);
    }

    /* renamed from: i5 */
    public final void m65173i5() {
        String strTrim = this.f59846d.getText().toString().trim();
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23606k(this, "请输入内容").m23623s();
            return;
        }
        C16760h c16760h = new C16760h(this);
        c16760h.m64964x(new C16826a());
        c16760h.m106456f(this.f59848f, String.valueOf(this.f59849g), strTrim);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f59850h) {
            super.onBackPressed();
        }
    }

    /* renamed from: c5 */
    public final void m65169c5() {
        AccountManager.m97946E().m97988O0();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final void m65170e5(int resultCode, Intent intent) {
        setResult(resultCode, intent);
        finish();
    }

    /* renamed from: g5 */
    public final void m65172g5() {
        this.f59848f = getIntent().getStringExtra(InviteCodeManager.f81663c);
        this.f59849g = getIntent().getIntExtra(C40304w.f146840t, 0);
        this.f59844b.setText(getIntent().getStringExtra("title"));
        this.f59846d.setHint(getIntent().getStringExtra(TrackReferenceTypeBox.TYPE1));
        EditText editText = this.f59846d;
        editText.setSelection(editText.getText().length());
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 884 && resultCode == -1) {
            C16861a.m65272a(this);
            C24169d.m98307S(this).m98365h0(null);
            Intent intent = new Intent();
            intent.putExtra("isSwitchAccount", true);
            m65170e5(-1, intent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnRight) {
            m65173i5();
        } else if (v11.getId() == C8207R.id.iv_delete) {
            this.f59846d.setText("");
        } else if (v11.getId() == C8207R.id.btnLeft) {
            m65171f5();
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f59843a = (InputMethodManager) getApplicationContext().getSystemService("input_method");
        setContentView(C8207R.layout.edite_folder_name);
        m65167h5();
        m65172g5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
