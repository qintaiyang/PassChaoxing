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
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.viewmodel.BuildDeptViewModel;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import p1063wv.C41243d;
import p584ft.C33147g;
import p693js.C35198l;
import p740le.C37443h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BuildNewDeptActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: n */
    public static final int f91629n = 21;

    /* renamed from: o */
    public static boolean f91630o;

    /* renamed from: b */
    public TextView f91632b;

    /* renamed from: c */
    public Button f91633c;

    /* renamed from: d */
    public Button f91634d;

    /* renamed from: e */
    public ImageView f91635e;

    /* renamed from: f */
    public EditText f91636f;

    /* renamed from: g */
    public View f91637g;

    /* renamed from: h */
    public InputMethodManager f91638h;

    /* renamed from: i */
    public String f91639i;

    /* renamed from: k */
    public ContactsDepartmentInfo f91641k;

    /* renamed from: m */
    public BuildDeptViewModel f91643m;

    /* renamed from: a */
    public int f91631a = 16;

    /* renamed from: j */
    public int f91640j = 0;

    /* renamed from: l */
    public String f91642l = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.BuildNewDeptActivity$a */
    public class C24265a implements TextWatcher {
        public C24265a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            if (C26115u.m106829l(strTrim)) {
                BuildNewDeptActivity.this.f91635e.setVisibility(8);
                BuildNewDeptActivity.this.f91634d.setTextColor(-5000269);
                BuildNewDeptActivity.this.f91634d.setClickable(false);
            } else {
                if (BuildNewDeptActivity.this.f91635e.getVisibility() == 8) {
                    BuildNewDeptActivity.this.f91635e.setVisibility(0);
                }
                BuildNewDeptActivity.this.f91634d.setTextColor(-16737793);
                BuildNewDeptActivity.this.f91634d.setClickable(true);
                if (BuildNewDeptActivity.this.f91641k != null) {
                    if (BuildNewDeptActivity.this.f91641k.getName().equals(strTrim)) {
                        BuildNewDeptActivity.this.f91634d.setTextColor(-5000269);
                        BuildNewDeptActivity.this.f91634d.setClickable(false);
                    } else {
                        BuildNewDeptActivity.this.f91634d.setTextColor(-16737793);
                        BuildNewDeptActivity.this.f91634d.setClickable(true);
                    }
                }
            }
            if (strTrim.length() > BuildNewDeptActivity.this.f91631a) {
                BuildNewDeptActivity buildNewDeptActivity = BuildNewDeptActivity.this;
                C6518a.m23606k(buildNewDeptActivity, buildNewDeptActivity.getResources().getString(C24133R.string.department_create)).m23623s();
                s11.delete(BuildNewDeptActivity.this.f91631a, strTrim.length());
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
    /* renamed from: com.chaoxing.study.contacts.ui.BuildNewDeptActivity$b */
    public class RunnableC24266b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24266b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            BuildNewDeptActivity buildNewDeptActivity = BuildNewDeptActivity.this;
            buildNewDeptActivity.showSoftInput(buildNewDeptActivity.f91636f);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.BuildNewDeptActivity$c */
    public class C24267c implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ int f91645a;

        public C24267c(final int val$isEdit) {
            this.f91645a = val$isEdit;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> pStringTData) {
            BuildNewDeptActivity.this.f91637g.setVisibility(8);
            BuildNewDeptActivity.this.m99147h5();
            BuildNewDeptActivity.this.m99149l5(this.f91645a);
        }
    }

    /* renamed from: i5 */
    private boolean m99144i5(char codePoint) {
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

    private void initView() {
        TextView textView = (TextView) findViewById(C24133R.id.tvTitle);
        this.f91632b = textView;
        textView.setText(C25727R.string.pcenter_contents_team);
        EditText editText = (EditText) findViewById(C24133R.id.editName);
        this.f91636f = editText;
        editText.requestFocus();
        ImageView imageView = (ImageView) findViewById(C24133R.id.iv_delete);
        this.f91635e = imageView;
        imageView.setVisibility(8);
        this.f91635e.setOnClickListener(this);
        Button button = (Button) findViewById(C24133R.id.btnLeft);
        this.f91633c = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(C24133R.id.btnRight);
        this.f91634d = button2;
        button2.setTextColor(-16737793);
        this.f91634d.setTextSize(15.0f);
        this.f91634d.setVisibility(0);
        this.f91634d.setText(getString(C24133R.string.ok_button));
        this.f91634d.setOnClickListener(this);
        View viewFindViewById = findViewById(C24133R.id.pbWait);
        this.f91637g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f91636f.addTextChangedListener(new C24265a());
        this.f91636f.postDelayed(new RunnableC24266b(), 100L);
    }

    /* renamed from: h5 */
    public void m99147h5() {
        this.f91638h.hideSoftInputFromWindow(this.f91636f.getWindowToken(), 0);
    }

    /* renamed from: l5 */
    public final void m99149l5(int isEdit) {
        TData<String> value = this.f91643m.m100180d().getValue();
        if (value.getResult() != 1) {
            String errorMsg = value.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = isEdit == 0 ? "抱歉，创建部门失败~~(>_<)~~，请稍后再试" : "抱歉，部门重命名失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(this, errorMsg).m23623s();
            return;
        }
        if (this.f91640j == 2) {
            m99148j5(value.getData());
            f91630o = true;
            finish();
        } else {
            f91630o = true;
            finish();
            if (this.f91641k != null) {
                BuildTeamDeptQRCodeFragment.f91689J = this.f91642l;
            }
        }
    }

    /* renamed from: n5 */
    public final void m99150n5() throws UnsupportedEncodingException {
        String strTrim = this.f91636f.getText().toString().trim();
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23606k(this, "部门名不能为空").m23623s();
            return;
        }
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91641k;
        if (contactsDepartmentInfo == null) {
            m99145f5(0, strTrim, this.f91639i, "");
        } else if (strTrim.equals(contactsDepartmentInfo.getName())) {
            finish();
        } else {
            m99145f5(1, strTrim, "", this.f91641k.getId());
        }
    }

    /* renamed from: e5 */
    private boolean m99143e5(String source) {
        int length = source.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!m99144i5(source.charAt(i11))) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f5 */
    public final void m99145f5(int isEdit, String name, String pid, String deptid) throws UnsupportedEncodingException {
        String str;
        if (m99143e5(name)) {
            C6518a.m23606k(this, "部门名称不能包含表情字符").m23623s();
            return;
        }
        this.f91637g.setVisibility(0);
        HashMap map = new HashMap();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (isEdit == 0) {
            map.put("pid", pid);
            map.put("uid", puid);
            str = "createDept4Server";
        } else {
            this.f91642l = name;
            map.put("puid", puid);
            map.put(C35198l.f133005g, deptid);
            str = "updateDept";
        }
        try {
            name = URLEncoder.encode(name, "utf-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        this.f91643m.m100177a(this, str, name, map);
        this.f91643m.m100180d().observe(this, new C24267c(isEdit));
    }

    /* renamed from: g5 */
    public final ContactsDepartmentInfo m99146g5(String json) {
        return (ContactsDepartmentInfo) C41243d.m166798a().m107935r(json, ContactsDepartmentInfo.class);
    }

    /* renamed from: j5 */
    public final void m99148j5(String json) {
        if (!TextUtils.isEmpty(json)) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("dept", m99146g5(json));
            bundle.putString("deptJsonData", json);
            bundle.putInt("TeamCode", 2);
            bundle.putBoolean("showDeptList", true);
            bundle.putBoolean("showSearchHeader", true);
            bundle.putInt(C10883e.f36847c, C10883e.f36889x);
            BuildPersonActivity.f91653I = false;
            C8107h.m31048c(this, BuildTeamDeptQRCodeFragment.class, bundle, 21);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws UnsupportedEncodingException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f91633c)) {
            m99147h5();
            finish();
        } else if (v11.equals(this.f91634d)) {
            if (C33147g.m134601b(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m99150n5();
        } else if (v11.equals(this.f91635e)) {
            this.f91636f.setText("");
            if (TextUtils.isEmpty(this.f91636f.getText().toString().trim())) {
                this.f91634d.setTextColor(-5000269);
                this.f91634d.setClickable(false);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C24133R.layout.fragment_self_dept_edit);
        this.f91643m = (BuildDeptViewModel) new ViewModelProvider(this).get(BuildDeptViewModel.class);
        C8163b.m31312e(this);
        initView();
        this.f91638h = (InputMethodManager) getApplicationContext().getSystemService("input_method");
        this.f91639i = getIntent().getStringExtra("pid");
        this.f91640j = getIntent().getIntExtra("newTeamDept", 0);
        if (this.f91639i == null) {
            this.f91639i = "";
        }
        ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) getIntent().getParcelableExtra("dept");
        this.f91641k = contactsDepartmentInfo;
        if (contactsDepartmentInfo != null) {
            this.f91632b.setText(getString(C25727R.string.common_rename));
            this.f91636f.setText(this.f91641k.getName());
            this.f91636f.setSelection(this.f91641k.getName().length());
        }
        this.f91634d.setTextColor(-5000269);
        this.f91634d.setClickable(false);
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
