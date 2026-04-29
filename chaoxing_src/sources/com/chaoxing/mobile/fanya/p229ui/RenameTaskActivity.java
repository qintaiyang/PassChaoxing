package com.chaoxing.mobile.fanya.p229ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.viewmodel.EditTaskViewModel;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.Objects;
import org.greenrobot.eventbus.EventBus;
import p514df.C32548f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RenameTaskActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f44474a;

    /* renamed from: b */
    public EditText f44475b;

    /* renamed from: c */
    public ImageView f44476c;

    /* renamed from: d */
    public EditTaskViewModel f44477d;

    /* renamed from: e */
    public View f44478e;

    /* renamed from: f */
    public ClassTask f44479f;

    /* renamed from: g */
    public TextWatcher f44480g = new C12960a();

    /* renamed from: h */
    public View.OnClickListener f44481h = new ViewOnClickListenerC12961b();

    /* renamed from: i */
    public CToolbar.InterfaceC8173c f44482i = new C12962c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.RenameTaskActivity$a */
    public class C12960a implements TextWatcher {
        public C12960a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            RenameTaskActivity.this.m50054c5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.RenameTaskActivity$b */
    public class ViewOnClickListenerC12961b implements View.OnClickListener {
        public ViewOnClickListenerC12961b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.iv_delete) {
                RenameTaskActivity.this.f44475b.setText("");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.RenameTaskActivity$c */
    public class C12962c implements CToolbar.InterfaceC8173c {
        public C12962c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getRightAction()) {
                RenameTaskActivity.this.f44477d.m51104c(RenameTaskActivity.this.f44479f.getAid(), RenameTaskActivity.this.f44475b.getText().toString().trim());
                RenameTaskActivity.this.f44478e.setVisibility(0);
            } else if (view == cToolbar.getLeftAction()) {
                RenameTaskActivity.this.onBackPressed();
            }
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m50048T4(RenameTaskActivity renameTaskActivity, CourseBaseResponse courseBaseResponse) {
        renameTaskActivity.f44478e.setVisibility(8);
        if (courseBaseResponse.getResult() != 1) {
            C6518a.m23606k(renameTaskActivity, courseBaseResponse.getMsg()).m23623s();
            return;
        }
        C6518a.m23606k(renameTaskActivity, courseBaseResponse.getMsg()).m23623s();
        EventBus.getDefault().post(new C32548f(0));
        renameTaskActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c5 */
    public void m50054c5() {
        this.f44474a.getRightAction().setText(C8207R.string.oprate_ok);
        if (Objects.equals(this.f44475b.getText().toString().trim(), this.f44479f.getTitle()) || C33960f.m137127c(this.f44475b.getText().toString())) {
            this.f44474a.getRightAction().setTextColor(ContextCompat.getColor(this, C25727R.color.color_999999));
            this.f44474a.getRightAction().setClickable(false);
        } else {
            this.f44474a.getRightAction().setTextColor(ContextCompat.getColor(this, C8207R.color.chaoxing_blue));
            this.f44474a.getRightAction().setClickable(true);
        }
        this.f44474a.getRightAction().setVisibility(0);
    }

    /* renamed from: e5 */
    private void m50055e5() {
        this.f44477d.m51103b().observe(this, new Observer() { // from class: com.chaoxing.mobile.fanya.ui.e1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RenameTaskActivity.m50048T4(this.f45177a, (CourseBaseResponse) obj);
            }
        });
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f44474a = cToolbar;
        cToolbar.setTitle(getResources().getString(C8207R.string.common_rename));
        this.f44474a.getRightAction().setText(getResources().getString(C8207R.string.positive));
        this.f44474a.getRightAction().setTextColor(ContextCompat.getColor(this, C8207R.color.chaoxing_blue));
        this.f44474a.getRightAction().setVisibility(0);
        EditText editText = (EditText) findViewById(C8207R.id.et_task);
        this.f44475b = editText;
        editText.requestFocus();
        this.f44476c = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f44474a.setOnActionClickListener(this.f44482i);
        this.f44476c.setOnClickListener(this.f44481h);
        this.f44475b.setHint("请输入活动名");
        this.f44475b.setText(this.f44479f.getTypeTitle());
        EditText editText2 = this.f44475b;
        editText2.setSelection(editText2.getText().length());
        this.f44475b.addTextChangedListener(this.f44480g);
        View viewFindViewById = findViewById(C8207R.id.loadingView);
        this.f44478e = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_rename_task);
        this.f44477d = (EditTaskViewModel) new ViewModelProvider(this).get(EditTaskViewModel.class);
        ClassTask classTask = (ClassTask) getIntent().getParcelableExtra(C6929b.f21816b);
        this.f44479f = classTask;
        if (classTask == null) {
            C6518a.m23606k(this, "参数错误").m23623s();
            finish();
        }
        initView();
        m50055e5();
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
