package com.chaoxing.mobile.chat.p217ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8709e2;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CreateChatGroupActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public int f32095a = 16;

    /* renamed from: b */
    public TextView f32096b;

    /* renamed from: c */
    public Button f32097c;

    /* renamed from: d */
    public Button f32098d;

    /* renamed from: e */
    public ImageView f32099e;

    /* renamed from: f */
    public EditText f32100f;

    /* renamed from: g */
    public View f32101g;

    /* renamed from: h */
    public InputMethodManager f32102h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateChatGroupActivity$a */
    public class C9615a implements TextWatcher {
        public C9615a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C26115u.m106829l(s11.toString().trim())) {
                CreateChatGroupActivity.this.f32099e.setVisibility(8);
            } else if (CreateChatGroupActivity.this.f32099e.getVisibility() == 8) {
                CreateChatGroupActivity.this.f32099e.setVisibility(0);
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
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateChatGroupActivity$b */
    public class C9616b extends C26058b {
        public C9616b() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            CreateChatGroupActivity.this.f32101g.setVisibility(8);
            CreateChatGroupActivity.this.finish();
        }
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f32096b = textView;
        textView.setText("新建群聊");
        this.f32100f = (EditText) findViewById(C8207R.id.editName);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f32099e = imageView;
        imageView.setOnClickListener(this);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f32097c = button;
        button.setVisibility(0);
        this.f32097c.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f32098d = button2;
        button2.setText(C8207R.string.btn_right_save);
        this.f32098d.setTextColor(getResources().getColor(C8207R.color.user_change_btn));
        this.f32098d.setTextSize(16.0f);
        this.f32098d.setVisibility(0);
        this.f32098d.setOnClickListener(this);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f32101g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f32100f.addTextChangedListener(new C9615a());
    }

    /* renamed from: W4 */
    public void m37065W4() {
        this.f32102h.hideSoftInputFromWindow(this.f32100f.getWindowToken(), 0);
    }

    /* renamed from: X4 */
    public final void m37066X4() {
        if (CommonUtils.isFastClick()) {
            return;
        }
        this.f32101g.setVisibility(0);
        m37065W4();
        new C8709e2(this, new SelPersonInfo(), new C9616b()).m33073K(this.f32100f.getText().toString().trim(), true, 0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f32097c)) {
            m37065W4();
            finish();
        } else if (v11.equals(this.f32098d)) {
            m37066X4();
        } else if (v11.equals(this.f32099e)) {
            this.f32100f.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.fragment_im_group_name_edit);
        initView();
        this.f32102h = (InputMethodManager) getApplicationContext().getSystemService("input_method");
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
