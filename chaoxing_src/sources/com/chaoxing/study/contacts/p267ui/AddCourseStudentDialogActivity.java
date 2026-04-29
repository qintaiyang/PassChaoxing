package com.chaoxing.study.contacts.p267ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AddCourseStudentDialogActivity extends BaseActivity {

    /* renamed from: j */
    public static final int f91343j = 65280;

    /* renamed from: a */
    public String f91344a;

    /* renamed from: b */
    public String f91345b;

    /* renamed from: c */
    public boolean f91346c;

    /* renamed from: d */
    public int f91347d;

    /* renamed from: e */
    public View f91348e;

    /* renamed from: f */
    public Button f91349f;

    /* renamed from: g */
    public TextView f91350g;

    /* renamed from: h */
    public EditText f91351h;

    /* renamed from: i */
    public View f91352i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AddCourseStudentDialogActivity$a */
    public class C24208a implements TextWatcher {
        public C24208a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (TextUtils.isEmpty(s11.toString())) {
                AddCourseStudentDialogActivity.this.f91349f.setTextColor(Color.parseColor(WheelView.f45511y));
                AddCourseStudentDialogActivity.this.f91349f.setClickable(false);
            } else {
                AddCourseStudentDialogActivity.this.f91349f.setTextColor(Color.parseColor(WheelView.f45509w));
                AddCourseStudentDialogActivity.this.f91349f.setClickable(true);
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
    /* renamed from: com.chaoxing.study.contacts.ui.AddCourseStudentDialogActivity$b */
    public final class C24209b implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f91354a;

        public C24209b(HashMap<String, String> fieldsMap) {
            this.f91354a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            AddCourseStudentDialogActivity.this.getSupportLoaderManager().destroyLoader(65280);
            AddCourseStudentDialogActivity.this.f91352i.setVisibility(8);
            try {
                JSONObject jSONObject = new JSONObject(data.getRawData());
                if (jSONObject.optInt("result") != 1) {
                    String strOptString = jSONObject.optString("errorMsg");
                    if (C26117w.m106865q(strOptString)) {
                        return;
                    }
                    C6518a.m23606k(AddCourseStudentDialogActivity.this, strOptString).m23623s();
                    return;
                }
                String strOptString2 = jSONObject.optString("msg");
                if (!C26117w.m106865q(strOptString2)) {
                    C6518a.m23606k(AddCourseStudentDialogActivity.this, strOptString2).m23623s();
                }
                AddCourseStudentDialogActivity.this.setResult(-1);
                AddCourseStudentDialogActivity.this.finish();
            } catch (Exception e11) {
                e11.printStackTrace();
                AddCourseStudentDialogActivity addCourseStudentDialogActivity = AddCourseStudentDialogActivity.this;
                C6518a.m23606k(addCourseStudentDialogActivity, C26119y.m106895L(addCourseStudentDialogActivity, e11)).m23623s();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65280) {
                args.putSerializable("fieldsMap", this.f91354a);
                return new DataLoader(AddCourseStudentDialogActivity.this, args);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AddCourseStudentDialogActivity$c */
    public class ViewOnClickListenerC24210c implements View.OnClickListener {
        public ViewOnClickListenerC24210c() {
        }

        public /* synthetic */ ViewOnClickListenerC24210c(AddCourseStudentDialogActivity addCourseStudentDialogActivity, C24208a c24208a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C24133R.id.btnLeft) {
                AddCourseStudentDialogActivity.this.onBackPressed();
            } else if (id2 == C24133R.id.btnRight) {
                AddCourseStudentDialogActivity.this.m98876f5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: X4 */
    private JSONObject m98871X4(ContactPersonInfo person) {
        if (person == null || C26117w.m106865q(person.getPuid())) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", person.getPuid());
            jSONObject.put(C13436b.f46171h, person.getUname());
            jSONObject.put("name", person.getName());
            jSONObject.put("email", person.getEmail());
            jSONObject.put("phone", person.getPhone());
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a5 */
    private void m98872a5() {
        C24208a c24208a = null;
        this.f91348e.setOnClickListener(new ViewOnClickListenerC24210c(this, c24208a));
        this.f91349f.setOnClickListener(new ViewOnClickListenerC24210c(this, c24208a));
        this.f91351h.addTextChangedListener(new C24208a());
    }

    /* renamed from: c5 */
    private void m98874c5() {
        View viewFindViewById = findViewById(C24133R.id.btnLeft);
        this.f91348e = viewFindViewById;
        viewFindViewById.setVisibility(0);
        Button button = (Button) findViewById(C24133R.id.btnRight);
        this.f91349f = button;
        button.setText(C24133R.string.button_send);
        this.f91349f.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f91349f.setClickable(false);
        this.f91349f.setVisibility(0);
        TextView textView = (TextView) findViewById(C24133R.id.tvTitle);
        this.f91350g = textView;
        textView.setText("邀请语");
        this.f91352i = findViewById(C25727R.id.vgWait);
        this.f91351h = (EditText) findViewById(C24133R.id.etMsg);
        String str = "我是" + AccountManager.m97946E().m97969F().getName() + "，邀请你加入我创建的课程";
        this.f91351h.setText(str);
        this.f91351h.setSelection(str.length());
        C26119y.m106951u0(this, this.f91351h);
    }

    /* renamed from: e5 */
    public static void m98875e5(Activity activity, String classId, String courseId, boolean needVerification, int memberType, int requestCode) {
        Bundle bundle = new Bundle();
        bundle.putString("classId", classId);
        bundle.putString("courseId", courseId);
        bundle.putBoolean("needVerification", needVerification);
        bundle.putInt("memberType", memberType);
        Intent intent = new Intent(activity, (Class<?>) AddCourseStudentDialogActivity.class);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m98876f5() {
        String string = this.f91351h.getText().toString();
        ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
        if (arrayListM156580b == null || arrayListM156580b.isEmpty() || TextUtils.isEmpty(this.f91345b) || TextUtils.isEmpty(string)) {
            return;
        }
        getSupportLoaderManager().destroyLoader(65280);
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<ContactPersonInfo> it = arrayListM156580b.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectM98871X4 = m98871X4(it.next());
                if (jSONObjectM98871X4 != null) {
                    jSONArray.put(jSONObjectM98871X4);
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("memberInfo", jSONArray);
            String string2 = jSONObject.toString();
            HashMap map = new HashMap();
            map.put("classId", this.f91344a);
            map.put("courseId", this.f91345b);
            map.put("memberType", this.f91347d + "");
            map.put("needVerification", this.f91346c + "");
            if (this.f91346c) {
                map.put(RemoteMessageConst.MessageBody.MSG_CONTENT, string);
            }
            map.put("memberInfo", string2);
            String strM87060g = this.f91346c ? C21883s.m87060g() : C21883s.m87045f();
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", strM87060g);
            this.f91352i.setVisibility(0);
            getSupportLoaderManager().initLoader(65280, bundle, new C24209b(map));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b5 */
    private boolean m98873b5() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return false;
        }
        this.f91344a = extras.getString("classId");
        this.f91345b = extras.getString("courseId");
        this.f91346c = extras.getBoolean("needVerification");
        this.f91347d = extras.getInt("memberType");
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C24133R.layout.activity_course_invite);
        if (!m98873b5()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            m98874c5();
            m98872a5();
            NBSAppInstrumentation.activityCreateEndIns();
        }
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
