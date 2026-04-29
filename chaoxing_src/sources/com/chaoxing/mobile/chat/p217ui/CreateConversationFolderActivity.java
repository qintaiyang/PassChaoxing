package com.chaoxing.mobile.chat.p217ui;

import ae.C0133a;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import ax.C2815a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26119y;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.MobclickAgent;
import java.util.concurrent.Executor;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CreateConversationFolderActivity extends BaseActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: k */
    public static Executor f32115k = C10881c.m41487g();

    /* renamed from: a */
    public ConversationFolder f32116a;

    /* renamed from: b */
    public TextView f32117b;

    /* renamed from: c */
    public Button f32118c;

    /* renamed from: d */
    public EditText f32119d;

    /* renamed from: e */
    public SwitchButton f32120e;

    /* renamed from: f */
    public View f32121f;

    /* renamed from: g */
    public ConversationFolderManager f32122g;

    /* renamed from: h */
    public String f32123h;

    /* renamed from: i */
    public boolean f32124i = false;

    /* renamed from: j */
    public ImageView f32125j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateConversationFolderActivity$a */
    public class C9619a implements InterfaceC40499d<TData<ConversationFolder>> {
        public C9619a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<ConversationFolder> tData) {
            if (C26119y.m106919e0(CreateConversationFolderActivity.this)) {
                return;
            }
            CreateConversationFolderActivity.this.f32121f.setVisibility(8);
            if (tData == null) {
                CreateConversationFolderActivity createConversationFolderActivity = CreateConversationFolderActivity.this;
                C6518a.m23606k(createConversationFolderActivity, createConversationFolderActivity.getString(C8207R.string.message_unknown_error)).m23623s();
            } else {
                if (tData.getResult() == 1) {
                    CreateConversationFolderActivity.this.finish();
                    return;
                }
                String errorMsg = tData.getErrorMsg();
                if (TextUtils.isEmpty(errorMsg)) {
                    errorMsg = CreateConversationFolderActivity.this.getString(C8207R.string.message_unknown_error);
                }
                C6518a.m23606k(CreateConversationFolderActivity.this, errorMsg).m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            CreateConversationFolderActivity.this.f32121f.setVisibility(8);
            C6518a.m23605j(CreateConversationFolderActivity.this, C8207R.string.message_unknown_error).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateConversationFolderActivity$b */
    public class C9620b implements InterfaceC40498c<TData<ConversationFolder>> {

        /* renamed from: a */
        public final /* synthetic */ String f32127a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.CreateConversationFolderActivity$b$a */
        public class a extends C2815a<TData<ConversationFolder>> {
            public a() {
            }
        }

        public C9620b(final String val$url) {
            this.f32127a = val$url;
        }

        /* renamed from: a */
        public TData<ConversationFolder> m37080a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<ConversationFolder> tData = (TData) C0133a.m638c(C33627c.m135959g(this.f32127a), new a().m2969g());
                if (tData != null && tData.getData() != null) {
                    CreateConversationFolderActivity.this.f32122g.m32754O(tData.getData());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<ConversationFolder> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<ConversationFolder> tDataM37080a = m37080a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM37080a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CreateConversationFolderActivity$c */
    public class C9621c implements TextWatcher {

        /* renamed from: d */
        public static final int f32130d = 16;

        /* renamed from: a */
        public int f32131a;

        /* renamed from: b */
        public int f32132b;

        public C9621c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            CreateConversationFolderActivity.this.m37077c5();
            if (C26115u.m106829l(s11.toString().trim())) {
                CreateConversationFolderActivity.this.f32125j.setVisibility(8);
            } else if (CreateConversationFolderActivity.this.f32125j.getVisibility() == 8) {
                CreateConversationFolderActivity.this.f32125j.setVisibility(0);
            }
            String string = s11.toString();
            if (string.length() > 16) {
                int i11 = this.f32131a;
                int i12 = this.f32132b;
                String strSubstring = i11 + i12 < 16 ? string.substring(i11 + i12) : "";
                String strSubstring2 = string.substring(0, 16 - strSubstring.length());
                CreateConversationFolderActivity.this.f32119d.setText(strSubstring2 + strSubstring);
                CreateConversationFolderActivity.this.f32119d.setSelection(strSubstring2.length());
                C6518a.m23606k(CreateConversationFolderActivity.this, "文件夹名称不能超过16个字").m23623s();
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            this.f32131a = start;
            this.f32132b = count;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* renamed from: b5 */
    private void m37076b5() {
        this.f32117b = (TextView) findViewById(C8207R.id.tvTitle);
        this.f32119d = (EditText) findViewById(C8207R.id.editGroupName);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f32121f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f32118c = (Button) findViewById(C8207R.id.btnRight);
        this.f32120e = (SwitchButton) findViewById(C8207R.id.cbNoDisturbing);
        this.f32118c.setText(C8207R.string.btn_right_save);
        this.f32118c.setTextSize(15.0f);
        this.f32118c.setVisibility(0);
        this.f32118c.setOnClickListener(this);
        ((Button) findViewById(C8207R.id.btnLeft)).setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f32125j = imageView;
        imageView.setOnClickListener(this);
        this.f32120e.setOnCheckedChangeListener(this);
        this.f32119d.requestFocus();
        this.f32119d.addTextChangedListener(new C9621c());
        m37077c5();
        ((TextView) findViewById(C8207R.id.tvLoading)).setText(C8207R.string.on_save);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c5 */
    public void m37077c5() {
        this.f32118c.setText(C8207R.string.note_Save);
        if (this.f32119d.getText().length() > 0) {
            this.f32118c.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f32118c.setVisibility(0);
        } else {
            this.f32118c.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f32118c.setVisibility(0);
        }
    }

    /* renamed from: e5 */
    private void m37078e5() {
        String strM87000c;
        String strTrim = this.f32119d.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            C6518a.m23605j(this, C8207R.string.folder_can_not_empty).m23623s();
            return;
        }
        C26119y.m106911a0(this, getCurrentFocus());
        if (this.f32124i) {
            if (this.f32116a.getName().equals(strTrim) && this.f32116a.getIgnored() == this.f32120e.isChecked()) {
                finish();
                return;
            } else {
                if (!this.f32116a.getName().equals(strTrim) && this.f32122g.m32787w(this.f32123h, strTrim)) {
                    C6518a.m23605j(this, C8207R.string.folder_exist).m23623s();
                    return;
                }
                strM87000c = C21883s.m86941Xc(this.f32116a.getId(), strTrim, this.f32120e.isChecked() ? 1 : 0);
            }
        } else {
            if (this.f32122g.m32787w(this.f32123h, strTrim)) {
                C6518a.m23605j(this, C8207R.string.folder_exist).m23623s();
                return;
            }
            strM87000c = C21883s.m87000c(this, strTrim, this.f32123h, this.f32120e.isChecked() ? 1 : 0);
        }
        this.f32121f.setVisibility(0);
        C40496a.m164887c().m31224b(new C9620b(strM87000c), f32115k).mo31205b(new C9619a());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f32121f.getVisibility() != 0) {
            super.onBackPressed();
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
        if (v11.getId() == C8207R.id.btnRight) {
            m37078e5();
            MobclickAgent.onEvent(this, "createFolder");
        } else if (v11.getId() == C8207R.id.iv_delete) {
            this.f32119d.setText("");
        } else if (v11.getId() == C8207R.id.btnLeft) {
            C26119y.m106911a0(this, getCurrentFocus());
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.edit_conversation_folder);
        m37076b5();
        this.f32122g = ConversationFolderManager.m32731F(this);
        this.f32123h = getIntent().getStringExtra("pid");
        ConversationFolder conversationFolder = (ConversationFolder) getIntent().getParcelableExtra("conversationFolder");
        this.f32116a = conversationFolder;
        if (conversationFolder == null) {
            this.f32117b.setText(C8207R.string.menu_group_list_new_folder);
        } else {
            boolean z11 = true;
            this.f32124i = true;
            this.f32117b.setText(getResources().getString(C8207R.string.common_modify));
            this.f32119d.setText(this.f32116a.getName());
            EditText editText = this.f32119d;
            editText.setSelection(editText.getText().length());
            SwitchButton switchButton = this.f32120e;
            if (this.f32116a.getIgnored() != 1) {
                z11 = false;
            }
            switchButton.setChecked(z11);
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
    }
}
