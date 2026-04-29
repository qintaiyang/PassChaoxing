package com.chaoxing.study.contacts.p267ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.PersonGroup;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ModifyPersonGroupActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: k */
    public static final int f92110k = 21;

    /* renamed from: l */
    public static final int f92111l = 22;

    /* renamed from: a */
    public TextView f92112a;

    /* renamed from: b */
    public Button f92113b;

    /* renamed from: c */
    public Button f92114c;

    /* renamed from: d */
    public ImageView f92115d;

    /* renamed from: e */
    public EditText f92116e;

    /* renamed from: f */
    public View f92117f;

    /* renamed from: g */
    public InputMethodManager f92118g;

    /* renamed from: h */
    public LoaderManager f92119h;

    /* renamed from: i */
    public PersonGroup f92120i = null;

    /* renamed from: j */
    public C24207u f92121j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ModifyPersonGroupActivity$a */
    public class C24350a implements TextWatcher {

        /* renamed from: a */
        public boolean f92122a = false;

        public C24350a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (this.f92122a) {
                return;
            }
            String strTrim = s11.toString().trim();
            if (C26115u.m106829l(strTrim)) {
                ModifyPersonGroupActivity.this.f92115d.setVisibility(8);
            } else if (ModifyPersonGroupActivity.this.f92115d.getVisibility() == 8) {
                ModifyPersonGroupActivity.this.f92115d.setVisibility(0);
            }
            ModifyPersonGroupActivity.this.m99532b5(strTrim);
            if (strTrim.length() > 16) {
                this.f92122a = true;
                try {
                    C6518a.m23605j(ModifyPersonGroupActivity.this, C24133R.string.persongroup_create).m23623s();
                    int iMin = Math.min(strTrim.length(), s11.length());
                    if (16 <= iMin) {
                        s11.delete(16, iMin);
                    }
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22954v("mEditName afterTextChanged error:" + e11.getMessage());
                } finally {
                    this.f92122a = false;
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ModifyPersonGroupActivity$b */
    public class C24351b implements InterfaceC26057a {
        public C24351b() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ModifyPersonGroupActivity.this.f92117f.setVisibility(8);
            if (obj == null) {
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() == 1) {
                ModifyPersonGroupActivity.this.finish();
                return;
            }
            String errorMsg = tData.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "抱歉，修改分组失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(ModifyPersonGroupActivity.this, errorMsg).m23623s();
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ModifyPersonGroupActivity.this.f92117f.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ModifyPersonGroupActivity$c */
    public class C24352c implements InterfaceC26057a {
        public C24352c() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ModifyPersonGroupActivity.this.f92117f.setVisibility(8);
            if (obj == null) {
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() == 1) {
                ModifyPersonGroupActivity.this.setResult(-1);
                ModifyPersonGroupActivity.this.finish();
            } else {
                String errorMsg = tData.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，获取分组列表失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(ModifyPersonGroupActivity.this, errorMsg).m23623s();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ModifyPersonGroupActivity.this.f92117f.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* renamed from: X4 */
    private void m99531X4() {
        String strTrim = this.f92116e.getText().toString().trim();
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23606k(this, "分组名不能为空").m23623s();
            return;
        }
        PersonGroup personGroup = this.f92120i;
        if (personGroup == null) {
            m99534e5(strTrim);
        } else if (strTrim.equals(personGroup.getName())) {
            C6518a.m23606k(this, "分组名没有变化").m23623s();
        } else {
            m99533c5(strTrim);
        }
    }

    /* renamed from: c5 */
    private void m99533c5(String name) {
        this.f92121j.m98842x0(this.f92120i.getId() + "", name, new C24351b());
    }

    /* renamed from: e5 */
    private void m99534e5(String name) {
        this.f92121j.m98774D(name, new C24352c());
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C24133R.id.tvTitle);
        this.f92112a = textView;
        textView.setText(getString(C25727R.string.message_new_group));
        if (this.f92120i != null) {
            this.f92112a.setText(getString(C25727R.string.note_Rename));
        }
        EditText editText = (EditText) findViewById(C24133R.id.editName);
        this.f92116e = editText;
        editText.setHint(C25727R.string.persongroup_create_hint);
        PersonGroup personGroup = this.f92120i;
        if (personGroup != null && !TextUtils.isEmpty(personGroup.getName())) {
            String name = this.f92120i.getName();
            this.f92116e.setText(name);
            this.f92116e.setSelection(name.length());
        }
        ImageView imageView = (ImageView) findViewById(C24133R.id.iv_delete);
        this.f92115d = imageView;
        imageView.setOnClickListener(this);
        Button button = (Button) findViewById(C24133R.id.btnLeft);
        this.f92113b = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C24133R.id.btnRight);
        this.f92114c = button2;
        button2.setText(getString(C25727R.string.comment_done));
        this.f92114c.setTextSize(16.0f);
        this.f92114c.setVisibility(0);
        this.f92114c.setOnClickListener(this);
        View viewFindViewById = findViewById(C24133R.id.pbWait);
        this.f92117f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f92116e.addTextChangedListener(new C24350a());
        m99532b5(this.f92116e.getText().toString().trim());
    }

    /* renamed from: a5 */
    public void m99535a5() {
        this.f92118g.hideSoftInputFromWindow(this.f92116e.getWindowToken(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b5 */
    public void m99532b5(String editName) {
        if (!TextUtils.isEmpty(editName)) {
            this.f92115d.setVisibility(0);
            this.f92114c.setClickable(true);
            this.f92114c.setTextColor(getResources().getColor(C24133R.color.user_change_btn));
        } else {
            this.f92115d.setVisibility(8);
            this.f92114c.setClickable(false);
            this.f92114c.setTextColor(getResources().getColor(C24133R.color.normal_gray));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f92113b)) {
            m99535a5();
            setResult(0);
            finish();
        } else if (v11.equals(this.f92114c)) {
            m99531X4();
        } else if (v11.equals(this.f92115d)) {
            this.f92116e.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8163b.m31312e(this);
        setContentView(C24133R.layout.fragment_self_dept_edit);
        this.f92120i = (PersonGroup) getIntent().getParcelableExtra("personGroup");
        initView();
        this.f92119h = getSupportLoaderManager();
        this.f92121j = C24207u.m98746M(this);
        this.f92118g = (InputMethodManager) getApplicationContext().getSystemService("input_method");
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
}
