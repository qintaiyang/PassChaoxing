package com.chaoxing.mobile.course.p225ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.bean.CourseChat;
import com.chaoxing.mobile.course.persistence.p224db.ClazzCacheDatabase;
import com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11569a;
import com.chaoxing.mobile.course.viewmodel.OneKeyChatViewModel;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import org.greenrobot.eventbus.EventBus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OnKeyChatActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public CToolbar f40449a;

    /* renamed from: b */
    public EditText f40450b;

    /* renamed from: c */
    public ImageView f40451c;

    /* renamed from: d */
    public View f40452d;

    /* renamed from: e */
    public Course f40453e;

    /* renamed from: f */
    public Clazz f40454f;

    /* renamed from: g */
    public OneKeyChatViewModel f40455g;

    /* renamed from: h */
    public InterfaceC11569a f40456h;

    /* renamed from: i */
    public TextWatcher f40457i = new C11792a();

    /* renamed from: j */
    public CToolbar.InterfaceC8173c f40458j = new C11793b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.OnKeyChatActivity$a */
    public class C11792a implements TextWatcher {
        public C11792a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C26117w.m106865q(s11.toString())) {
                OnKeyChatActivity.this.f40451c.setVisibility(8);
            } else {
                OnKeyChatActivity.this.f40451c.setVisibility(0);
            }
            OnKeyChatActivity.this.m45538f5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.OnKeyChatActivity$b */
    public class C11793b implements CToolbar.InterfaceC8173c {
        public C11793b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == OnKeyChatActivity.this.f40449a.getLeftAction()) {
                OnKeyChatActivity.this.finish();
            } else if (view == OnKeyChatActivity.this.f40449a.getRightAction()) {
                C8162a.m31301a(OnKeyChatActivity.this.getCurrentFocus());
                OnKeyChatActivity.this.m45539c5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.OnKeyChatActivity$c */
    public class C11794c implements Observer<C32518b<DataModel<CourseChat>>> {
        public C11794c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseChat>> apiResponse) {
            if (apiResponse.m132375f()) {
                OnKeyChatActivity.this.f40452d.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                DataModel<CourseChat> dataModel = apiResponse.f125855c;
                if (dataModel != null) {
                    if (dataModel.getResult() == 1) {
                        OnKeyChatActivity.this.m45540e5(apiResponse.f125855c.getData());
                    } else {
                        C6518a.m23606k(OnKeyChatActivity.this, apiResponse.f125855c.getErrorMsg()).m23623s();
                    }
                }
                OnKeyChatActivity.this.f40452d.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                OnKeyChatActivity.this.f40452d.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m45538f5() {
        if (this.f40450b.getText().length() > 0) {
            this.f40449a.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f40449a.getRightAction().setEnabled(true);
        } else {
            this.f40449a.getRightAction().setTextColor(Color.parseColor("#999999"));
            this.f40449a.getRightAction().setEnabled(false);
        }
    }

    private void initData() {
        this.f40455g.m46092d(this.f40454f.f23564id);
        this.f40455g.m46094f(this.f40453e.f23564id);
        this.f40455g.m46093e(this.f40454f.name);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.topBar);
        this.f40449a = cToolbar;
        cToolbar.getRightAction().setVisibility(0);
        this.f40449a.setOnActionClickListener(this.f40458j);
        EditText editText = (EditText) findViewById(C8207R.id.et_class_name);
        this.f40450b = editText;
        editText.requestFocus();
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f40451c = imageView;
        imageView.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f40452d = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f40449a.getTitleView().setText(C8207R.string.course_new_group_chat);
        this.f40449a.getRightAction().setText(C8207R.string.course_teacher_new_class_ok);
        this.f40451c.setOnClickListener(this);
        this.f40450b.setHint(C8207R.string.course_chat_name);
        this.f40450b.setText(this.f40454f.name);
        EditText editText2 = this.f40450b;
        editText2.setSelection(editText2.getText().length());
        this.f40450b.addTextChangedListener(this.f40457i);
        m45538f5();
    }

    /* renamed from: c5 */
    public final void m45539c5() {
        String strTrim = this.f40450b.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            C6518a.m23606k(this, getResources().getString(C8207R.string.course_chat_name)).m23623s();
        } else {
            this.f40455g.m46089a(strTrim).observe(this, new C11794c());
        }
    }

    /* renamed from: e5 */
    public final void m45540e5(CourseChat courseChat) {
        if (courseChat != null) {
            this.f40454f.chatid = courseChat.getGroupid();
            EventBus.getDefault().post(new C11923c(this.f40454f));
            Intent intent = new Intent(this, (Class<?>) CourseChatActivity.class);
            ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(this).m33903s0(this.f40454f, true);
            intent.putExtra("chatCourseInfo", chatCourseInfoM33903s0);
            intent.putExtra("imGroupName", chatCourseInfoM33903s0.getChatid());
            intent.putExtra(C10883e.f36843a, C10883e.f36873p);
            CourseChatActivity.m36568Zb(this, intent);
            finish();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f40451c) {
            this.f40450b.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_one_key_chat);
        this.f40455g = (OneKeyChatViewModel) new ViewModelProvider(this).get(OneKeyChatViewModel.class);
        this.f40456h = ClazzCacheDatabase.m44398i(this).mo44399h();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f40453e = (Course) extras.getParcelable("course");
            this.f40454f = (Clazz) extras.getParcelable("clazz");
        }
        if (this.f40453e == null || this.f40454f == null) {
            finish();
        }
        initData();
        initView();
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
}
