package com.chaoxing.mobile.resource;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.resource.bean.SubjectResponse;
import com.chaoxing.mobile.resource.viewmodel.SubjectFolderCreateViewModel;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import java.net.URLEncoder;
import okhttp3.MultipartBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectFolderCreatorActivity extends BaseActivity {

    /* renamed from: l */
    public static final int f77254l = 16;

    /* renamed from: a */
    public CToolbar f77255a;

    /* renamed from: b */
    public EditText f77256b;

    /* renamed from: c */
    public ImageButton f77257c;

    /* renamed from: d */
    public View f77258d;

    /* renamed from: e */
    public int f77259e;

    /* renamed from: f */
    public String f77260f;

    /* renamed from: g */
    public long f77261g;

    /* renamed from: h */
    public String f77262h;

    /* renamed from: i */
    public long f77263i;

    /* renamed from: j */
    public SubjectFolderCreateViewModel f77264j;

    /* renamed from: k */
    public View.OnClickListener f77265k = new ViewOnClickListenerC21058d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectFolderCreatorActivity$a */
    public class C21055a implements CToolbar.InterfaceC8173c {
        public C21055a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                SubjectFolderCreatorActivity.this.onBackPressed();
            } else if (view == cToolbar.getRightAction()) {
                C8162a.m31301a(SubjectFolderCreatorActivity.this.getCurrentFocus());
                SubjectFolderCreatorActivity.this.m83063t5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectFolderCreatorActivity$b */
    public class C21056b implements TextWatcher {
        public C21056b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            SubjectFolderCreatorActivity.this.m83062s5();
            String string = s11.toString();
            if (string.length() > 16) {
                SubjectFolderCreatorActivity.this.f77256b.setText(string.substring(0, 16));
                SubjectFolderCreatorActivity.this.f77256b.setSelection(16);
                SubjectFolderCreatorActivity subjectFolderCreatorActivity = SubjectFolderCreatorActivity.this;
                C6518a.m23606k(subjectFolderCreatorActivity, subjectFolderCreatorActivity.getString(C8207R.string.folder_name_len_tip, 16)).m23623s();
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
    /* renamed from: com.chaoxing.mobile.resource.SubjectFolderCreatorActivity$c */
    public class C21057c implements Observer<SubjectResponse> {
        public C21057c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable SubjectResponse response) {
            SubjectFolderCreatorActivity.this.f77258d.setVisibility(8);
            if (response != null) {
                if (SubjectFolderCreatorActivity.this.m83059j5()) {
                    SubjectFolderCreatorActivity.this.m83066h5(response);
                } else if (SubjectFolderCreatorActivity.this.m83060l5()) {
                    SubjectFolderCreatorActivity.this.m83067i5(response);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.SubjectFolderCreatorActivity$d */
    public class ViewOnClickListenerC21058d implements View.OnClickListener {
        public ViewOnClickListenerC21058d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.ibtn_clear) {
                SubjectFolderCreatorActivity.this.f77256b.setText("");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void initView() {
        this.f77255a = (CToolbar) findViewById(C8207R.id.toolbar);
        if (m83059j5()) {
            this.f77255a.setTitle(C8207R.string.create_folder);
        } else if (m83060l5()) {
            this.f77255a.setTitle(C8207R.string.common_rename);
        }
        this.f77255a.setOnActionClickListener(new C21055a());
        EditText editText = (EditText) findViewById(C8207R.id.et_name);
        this.f77256b = editText;
        editText.requestFocus();
        this.f77256b.addTextChangedListener(new C21056b());
        if (m83060l5()) {
            this.f77256b.setText(this.f77262h);
            EditText editText2 = this.f77256b;
            editText2.setSelection(editText2.length());
        }
        ImageButton imageButton = (ImageButton) findViewById(C8207R.id.ibtn_clear);
        this.f77257c = imageButton;
        imageButton.setOnClickListener(this.f77265k);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f77258d = viewFindViewById;
        viewFindViewById.setVisibility(8);
        m83062s5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public boolean m83059j5() {
        return this.f77259e == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public boolean m83060l5() {
        return this.f77259e == 1;
    }

    /* renamed from: q5 */
    public static void m83061q5(Activity activity, long parentFolderId, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) SubjectFolderCreatorActivity.class);
        intent.putExtra("parentFolderId", parentFolderId);
        intent.putExtra("operation", 0);
        activity.startActivityForResult(intent, requestCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m83063t5() {
        String strTrim = this.f77256b.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            return;
        }
        if (m83059j5()) {
            m83064f5(strTrim);
        } else if (m83060l5()) {
            m83065g5(strTrim);
        }
    }

    /* renamed from: f5 */
    public final void m83064f5(String name) {
        try {
            this.f77258d.setVisibility(0);
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            type.addFormDataPart("folderName", URLEncoder.encode(name, "UTF-8"));
            type.addFormDataPart(NoticeSettingsActivity.f70939V0, AccountManager.m97946E().m97969F().getPuid());
            type.addFormDataPart("cfid", this.f77263i + "");
            this.f77264j.m85335d(this, type.build());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        C26119y.m106911a0(this, this.f77256b);
        super.finish();
    }

    /* renamed from: g5 */
    public final void m83065g5(String name) {
        try {
            this.f77258d.setVisibility(0);
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            type.addFormDataPart("id", this.f77261g + "");
            type.addFormDataPart("folderName", URLEncoder.encode(name, "UTF-8"));
            type.addFormDataPart(NoticeSettingsActivity.f70939V0, AccountManager.m97946E().m97969F().getPuid());
            type.addFormDataPart("cfid", this.f77263i + "");
            this.f77264j.m85335d(this, type.build());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: n5 */
    public final void m83068n5() {
        this.f77264j.m85336e().observe(this, new C21057c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m83062s5() {
        boolean z11;
        if (!m83060l5() || !C26117w.m106852d(this.f77256b.getText().toString().trim(), this.f77262h)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f77256b.getText().toString().trim().length() > 0 && z11) {
            this.f77255a.getRightAction().setText(getString(C8207R.string.commen_done));
            this.f77255a.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f77255a.getRightAction().setEnabled(true);
            this.f77255a.getRightAction().setVisibility(0);
            return;
        }
        this.f77255a.getRightAction().setText(getString(C8207R.string.commen_done));
        this.f77255a.getRightAction().setTextColor(Color.parseColor("#999999"));
        this.f77255a.getRightAction().setEnabled(false);
        this.f77255a.getRightAction().setVisibility(0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m83066h5(SubjectResponse result) {
        if (result.getResult() == 1) {
            C21092c0.m83175u().m83197v(this, false);
            setResult(-1);
            finish();
            return;
        }
        C6518a.m23606k(this, result.getErrorMsg()).m23623s();
    }

    /* renamed from: i5 */
    public final void m83067i5(SubjectResponse result) {
        if (result.getResult() == 1) {
            Intent intent = new Intent();
            intent.putExtra("folderKey", this.f77260f);
            intent.putExtra("folderName", this.f77256b.getText().toString().trim());
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, result.getErrorMsg()).m23623s();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        MobclickAgent.onEvent(this, "createFolder");
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_subject_folder_creator);
        this.f77264j = (SubjectFolderCreateViewModel) new ViewModelProvider(this).get(SubjectFolderCreateViewModel.class);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f77259e = extras.getInt("operation");
            this.f77260f = extras.getString("folderKey");
            this.f77261g = extras.getLong("folderId");
            this.f77262h = extras.getString("folderName");
            this.f77263i = extras.getLong("parentFolderId");
        }
        initView();
        m83068n5();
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
