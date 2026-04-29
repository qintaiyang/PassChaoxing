package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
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
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.study.contacts.C24133R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import org.greenrobot.eventbus.EventBus;
import p1017vh.C40752o;
import p584ft.C33147g;
import p740le.C37443h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class BuildNewTagActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: b */
    public TextView f50650b;

    /* renamed from: c */
    public Button f50651c;

    /* renamed from: d */
    public Button f50652d;

    /* renamed from: e */
    public ImageView f50653e;

    /* renamed from: f */
    public EditText f50654f;

    /* renamed from: g */
    public View f50655g;

    /* renamed from: h */
    public InputMethodManager f50656h;

    /* renamed from: j */
    public TopicDetailViewModel f50658j;

    /* renamed from: k */
    public TopicTagsInfo f50659k;

    /* renamed from: l */
    public String f50660l;

    /* renamed from: m */
    public Group f50661m;

    /* renamed from: n */
    public int f50662n;

    /* renamed from: a */
    public int f50649a = 16;

    /* renamed from: i */
    public int f50657i = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BuildNewTagActivity$a */
    public class C14621a implements TextWatcher {
        public C14621a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            if (C26115u.m106829l(strTrim)) {
                BuildNewTagActivity.this.f50653e.setVisibility(8);
                BuildNewTagActivity.this.f50652d.setTextColor(-5000269);
                BuildNewTagActivity.this.f50652d.setClickable(false);
            } else {
                if (BuildNewTagActivity.this.f50653e.getVisibility() == 8) {
                    BuildNewTagActivity.this.f50653e.setVisibility(0);
                }
                BuildNewTagActivity.this.f50652d.setTextColor(-16737793);
                BuildNewTagActivity.this.f50652d.setClickable(true);
            }
            if (strTrim.length() > BuildNewTagActivity.this.f50649a) {
                BuildNewTagActivity buildNewTagActivity = BuildNewTagActivity.this;
                C6518a.m23606k(buildNewTagActivity, buildNewTagActivity.getResources().getString(C8207R.string.pcenter_topic_no_tag_result_restrict)).m23623s();
                s11.delete(BuildNewTagActivity.this.f50649a, strTrim.length());
                s11.toString().getClass();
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.BuildNewTagActivity$b */
    public class RunnableC14622b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14622b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            BuildNewTagActivity buildNewTagActivity = BuildNewTagActivity.this;
            buildNewTagActivity.showSoftInput(buildNewTagActivity.f50654f);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BuildNewTagActivity$c */
    public class C14623c implements Observer<TData<TopicTagsInfo>> {

        /* renamed from: a */
        public final /* synthetic */ int f50664a;

        public C14623c(final int val$isEdit) {
            this.f50664a = val$isEdit;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicTagsInfo> pStringTData) {
            BuildNewTagActivity.this.f50655g.setVisibility(8);
            if (pStringTData.getResult() != 1) {
                if (TextUtils.isEmpty(pStringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(BuildNewTagActivity.this, pStringTData.getErrorMsg()).m23623s();
                return;
            }
            if (BuildNewTagActivity.this.f50662n != 1) {
                EventBus.getDefault().post(new C40752o(1));
            }
            C6518a.m23606k(BuildNewTagActivity.this, pStringTData.getMsg()).m23623s();
            if (this.f50664a == 0) {
                TopicTagsInfo data = pStringTData.getData();
                if (data != null) {
                    Intent intent = new Intent();
                    intent.putExtra("addLableRes", data);
                    BuildNewTagActivity.this.setResult(-1, intent);
                }
            } else {
                BuildNewTagActivity.this.setResult(-1);
            }
            BuildNewTagActivity.this.finish();
        }
    }

    private void initView() {
        this.f50650b = (TextView) findViewById(C8207R.id.tvTitle);
        this.f50654f = (EditText) findViewById(C8207R.id.editName);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_delete);
        this.f50653e = imageView;
        imageView.setVisibility(8);
        this.f50653e.setOnClickListener(this);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f50651c = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f50652d = button2;
        button2.setTextColor(-16737793);
        this.f50652d.setTextSize(15.0f);
        this.f50652d.setVisibility(0);
        this.f50652d.setText(getString(C8207R.string.create_group_complete));
        this.f50652d.setOnClickListener(this);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f50655g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        if (this.f50662n == 1) {
            this.f50650b.setText(getString(C8207R.string.topic_deleteCause));
            this.f50654f.setHint(getString(C8207R.string.topic_inputDeleteCause));
        } else {
            Group group = this.f50661m;
            if (group == null || group.getDeptId() != 10000) {
                this.f50650b.setText(getString(C8207R.string.pcenter_topic_no_tag_result_add));
                this.f50654f.setHint(getString(C8207R.string.enter_laber_name));
            } else {
                this.f50650b.setText(getString(C8207R.string.pcenter_topic_no_tag_result_addclass));
                this.f50654f.setHint(getString(C8207R.string.pcenter_topic_no_tag_result_addclasshint));
            }
        }
        this.f50654f.addTextChangedListener(new C14621a());
        this.f50654f.postDelayed(new RunnableC14622b(), 100L);
    }

    /* renamed from: f5 */
    public void m56473f5() {
        this.f50656h.hideSoftInputFromWindow(this.f50654f.getWindowToken(), 0);
    }

    /* renamed from: g5 */
    public final boolean m56474g5(char codePoint) {
        if (codePoint == 0 || codePoint == '\t' || codePoint == '\n' || codePoint == '\r') {
            return true;
        }
        if (codePoint >= ' ' && codePoint <= 55295) {
            return true;
        }
        if (codePoint < 57344 || codePoint > 65533) {
            return codePoint >= 0 && codePoint <= 65535;
        }
        return true;
    }

    /* renamed from: h5 */
    public final void m56475h5() {
        String strTrim = this.f50654f.getText().toString().trim();
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23606k(this, "标签不能为空").m23623s();
        } else {
            m56471c5(this.f50657i, strTrim);
        }
    }

    /* renamed from: c5 */
    public final void m56471c5(int isEdit, String name) {
        LiveData<TData<TopicTagsInfo>> liveDataM61651V;
        if (m56472e5(name)) {
            C6518a.m23606k(this, "不能包含表情字符").m23623s();
            return;
        }
        this.f50655g.setVisibility(0);
        HashMap map = new HashMap();
        map.put("bbsid", this.f50660l);
        map.put("name", name);
        if (isEdit == 0) {
            liveDataM61651V = this.f50658j.m61658d(map, this.f50660l);
        } else if (this.f50662n == 1) {
            map.put("reasonUuids", this.f50659k.getUuid());
            liveDataM61651V = this.f50658j.m61653X(map, this.f50660l);
        } else {
            map.put("labelUuid", this.f50659k.getUuid());
            liveDataM61651V = this.f50658j.m61651V(map, this.f50660l);
        }
        liveDataM61651V.observe(this, new C14623c(isEdit));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final boolean m56472e5(String source) {
        int length = source.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!m56474g5(source.charAt(i11))) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f50651c)) {
            m56473f5();
            finish();
        } else if (v11.equals(this.f50652d)) {
            if (C33147g.m134601b(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m56475h5();
        } else if (v11.equals(this.f50653e)) {
            this.f50654f.setText("");
            if (TextUtils.isEmpty(this.f50654f.getText().toString().trim())) {
                this.f50652d.setTextColor(-5000269);
                this.f50652d.setClickable(false);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C24133R.layout.fragment_self_dept_edit);
        this.f50658j = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        C8163b.m31312e(this);
        this.f50656h = (InputMethodManager) getApplicationContext().getSystemService("input_method");
        this.f50659k = (TopicTagsInfo) getIntent().getParcelableExtra("folder");
        this.f50661m = (Group) getIntent().getParcelableExtra(CreateTopicActivityNew.f51311b1);
        this.f50660l = getIntent().getStringExtra("bbsid");
        this.f50662n = getIntent().getIntExtra("deleteCause", 0);
        initView();
        TopicTagsInfo topicTagsInfo = this.f50659k;
        if (topicTagsInfo != null) {
            this.f50657i = 1;
            String name = topicTagsInfo.getName();
            this.f50654f.setText(name);
            this.f50654f.setSelection(name.length());
        }
        this.f50652d.setTextColor(-5000269);
        this.f50652d.setClickable(false);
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

    public void showSoftInput(View view) {
        if (isFinishing()) {
            return;
        }
        C37443h.m153811b(view);
    }
}
