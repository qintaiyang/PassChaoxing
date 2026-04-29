package com.chaoxing.study.contacts.p267ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONObject;
import p740le.C37442g;
import p790ns.C38006a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BuildPersonActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: C */
    public static final String f91647C = "addGroupMember";

    /* renamed from: D */
    public static final int f91648D = 22;

    /* renamed from: E */
    public static final int f91649E = 1;

    /* renamed from: F */
    public static final int f91650F = 3;

    /* renamed from: G */
    public static final int f91651G = 4;

    /* renamed from: H */
    public static boolean f91652H = false;

    /* renamed from: I */
    public static boolean f91653I = false;

    /* renamed from: J */
    public static final int f91654J = 5;

    /* renamed from: K */
    public static final int f91655K = 1;

    /* renamed from: A */
    public PersonGroup f91656A;

    /* renamed from: b */
    public TextView f91659b;

    /* renamed from: c */
    public Button f91660c;

    /* renamed from: d */
    public Button f91661d;

    /* renamed from: e */
    public TextView f91662e;

    /* renamed from: f */
    public EditText f91663f;

    /* renamed from: g */
    public EditText f91664g;

    /* renamed from: h */
    public EditText f91665h;

    /* renamed from: i */
    public View f91666i;

    /* renamed from: j */
    public View f91667j;

    /* renamed from: k */
    public View f91668k;

    /* renamed from: l */
    public InputMethodManager f91669l;

    /* renamed from: m */
    public LoaderManager f91670m;

    /* renamed from: p */
    public String f91673p;

    /* renamed from: q */
    public RelativeLayout f91674q;

    /* renamed from: r */
    public RelativeLayout f91675r;

    /* renamed from: s */
    public RelativeLayout f91676s;

    /* renamed from: t */
    public RelativeLayout f91677t;

    /* renamed from: u */
    public RelativeLayout f91678u;

    /* renamed from: v */
    public RelativeLayout f91679v;

    /* renamed from: w */
    public RelativeLayout f91680w;

    /* renamed from: x */
    public RelativeLayout f91681x;

    /* renamed from: y */
    public View f91682y;

    /* renamed from: a */
    public int f91658a = 16;

    /* renamed from: n */
    public Pattern f91671n = Pattern.compile("^1(3|5|7|8)[0-9]{9}$");

    /* renamed from: o */
    public Pattern f91672o = Pattern.compile("\\w+([-+.]\\w+)*@\\w+([-.]\\w+)*\\.\\w+([-.]\\w+)*");

    /* renamed from: z */
    public ArrayList<ContactPersonInfo> f91683z = new ArrayList<>();

    /* renamed from: B */
    public boolean f91657B = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.BuildPersonActivity$b */
    public class C24269b implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C24269b() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            BuildPersonActivity.this.f91670m.destroyLoader(22);
            BuildPersonActivity.this.f91668k.setVisibility(8);
            if (data.getResult() == 1) {
                BuildPersonActivity.f91652H = true;
                BuildPersonActivity.this.finish();
                return;
            }
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = data.getErrorMsg();
            }
            if (C26117w.m106865q(msg)) {
                msg = "抱歉，添加联系人失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(BuildPersonActivity.this, msg).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 22) {
                return new DepDataLoader(BuildPersonActivity.this, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* renamed from: W4 */
    private void m99153W4() {
        Intent intent = new Intent(this, (Class<?>) AttentionMemberFragment.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36853f);
        intent.putExtra("choiceModel", true);
        intent.putExtra("isfollower", 0);
        intent.putParcelableArrayListExtra("selectedItems", new ArrayList<>());
        C37442g.m153805c(this, intent, 3);
    }

    /* renamed from: e5 */
    private void m99154e5() {
        Intent intent = new Intent(this, (Class<?>) MyAttentionMember2OneFragment.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36853f);
        intent.putExtra("choiceModel", true);
        intent.putExtra("isfollower", 1);
        intent.putParcelableArrayListExtra("selectedItems", new ArrayList<>());
        intent.putParcelableArrayListExtra("list_person", this.f91683z);
        C37442g.m153805c(this, intent, 4);
    }

    /* renamed from: f5 */
    private void m99155f5() {
        Intent intent = new Intent(this, (Class<?>) PersonGroupFragment.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36853f);
        intent.putExtra("isAddMember", true);
        intent.putExtra("showSearchHeader", true);
        intent.putParcelableArrayListExtra("selectedItems", new ArrayList<>());
        C37442g.m153805c(this, intent, 3);
    }

    /* renamed from: U4 */
    public final void m99156U4() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36853f);
        bundle.putBoolean("choiceModel", true);
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C40307a.m163710d().mo63243d(this, null, bundle, 5);
    }

    /* renamed from: X4 */
    public final void m99157X4() {
        Intent intent = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("from", "addGroupMember");
        bundle.putInt(C10883e.f36843a, C10883e.f36863k);
        bundle.putInt(C10883e.f36847c, C10883e.f36885v);
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        intent.putExtras(bundle);
        startActivityForResult(intent, 3);
    }

    /* renamed from: c5 */
    public final void m99160c5() {
        Intent intent = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("from", "addGroupMember");
        bundle.putInt(C10883e.f36843a, C10883e.f36863k);
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        intent.putExtras(bundle);
        startActivityForResult(intent, 3);
    }

    /* renamed from: g5 */
    public void m99161g5() {
        Intent intent = new Intent(this, (Class<?>) AllContactNewFragment2.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("pid", this.f91673p);
        bundle.putString("from", "addGroupMember");
        bundle.putInt(C10883e.f36843a, C10883e.f36863k);
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        bundle.putParcelable("personGroup", this.f91656A);
        bundle.putBoolean("addPerson", this.f91657B);
        C38006a.m156581c(new ArrayList());
        intent.putExtras(bundle);
        C37442g.m153805c(this, intent, 3);
    }

    /* renamed from: h5 */
    public final void m99162h5() {
        startActivityForResult(new Intent(this, (Class<?>) SystemContactsActivity.class), 1);
    }

    /* renamed from: i5 */
    public void m99163i5() {
        this.f91669l.hideSoftInputFromWindow(this.f91663f.getWindowToken(), 0);
    }

    public void initView() {
        TextView textView = (TextView) findViewById(C24133R.id.tvTitle);
        this.f91659b = textView;
        textView.setText(getString(C24133R.string.myfriend_addmember));
        this.f91663f = (EditText) findViewById(C24133R.id.et_name);
        this.f91664g = (EditText) findViewById(C24133R.id.et_mobile);
        this.f91665h = (EditText) findViewById(C24133R.id.et_email);
        this.f91662e = (TextView) findViewById(C24133R.id.tv_add);
        this.f91666i = findViewById(C24133R.id.v_from_contacts);
        this.f91667j = findViewById(C24133R.id.v_from_sys_contacts);
        Button button = (Button) findViewById(C24133R.id.btnLeft);
        this.f91660c = button;
        button.setVisibility(0);
        this.f91660c.setOnClickListener(this);
        Button button2 = (Button) findViewById(C24133R.id.btnRight);
        this.f91661d = button2;
        button2.setText(getString(C25727R.string.yes));
        this.f91661d.setTextColor(getResources().getColor(C24133R.color.user_change_btn));
        this.f91661d.setTextSize(16.0f);
        this.f91661d.setOnClickListener(this);
        this.f91662e.setOnClickListener(this);
        this.f91666i.setOnClickListener(this);
        this.f91667j.setOnClickListener(this);
        View viewFindViewById = findViewById(C24133R.id.pbWait);
        this.f91668k = viewFindViewById;
        viewFindViewById.setVisibility(8);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C24133R.id.v_from_friend);
        this.f91674q = relativeLayout;
        relativeLayout.setOnClickListener(this);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(C24133R.id.v_from_self_contacts);
        this.f91675r = relativeLayout2;
        relativeLayout2.setOnClickListener(this);
        RelativeLayout relativeLayout3 = (RelativeLayout) findViewById(C24133R.id.v_from_group);
        this.f91676s = relativeLayout3;
        relativeLayout3.setOnClickListener(this);
        RelativeLayout relativeLayout4 = (RelativeLayout) findViewById(C24133R.id.v_from_Person_group);
        this.f91677t = relativeLayout4;
        relativeLayout4.setVisibility(8);
        this.f91677t.setOnClickListener(this);
        RelativeLayout relativeLayout5 = (RelativeLayout) findViewById(C24133R.id.v_from_my_attention);
        this.f91678u = relativeLayout5;
        relativeLayout5.setOnClickListener(this);
        RelativeLayout relativeLayout6 = (RelativeLayout) findViewById(C24133R.id.v_from_attention_my);
        this.f91679v = relativeLayout6;
        relativeLayout6.setOnClickListener(this);
        RelativeLayout relativeLayout7 = (RelativeLayout) findViewById(C24133R.id.v_from_group_chat);
        this.f91680w = relativeLayout7;
        relativeLayout7.setOnClickListener(this);
        RelativeLayout relativeLayout8 = (RelativeLayout) findViewById(C24133R.id.v_from_root_contacts);
        this.f91681x = relativeLayout8;
        relativeLayout8.setOnClickListener(this);
        View viewFindViewById2 = findViewById(C24133R.id.searchBar);
        this.f91682y = viewFindViewById2;
        viewFindViewById2.setVisibility(0);
        this.f91682y.setOnClickListener(this);
    }

    /* renamed from: j5 */
    public final void m99164j5() {
        String strTrim = this.f91663f.getText().toString().trim();
        String strTrim2 = this.f91664g.getText().toString().trim();
        String strTrim3 = this.f91665h.getText().toString().trim();
        if (C26115u.m106829l(strTrim)) {
            C6518a.m23606k(this, "姓名不能为空").m23623s();
            return;
        }
        if (C26115u.m106829l(strTrim2) && C26115u.m106829l(strTrim3)) {
            C6518a.m23606k(this, "手机和邮件不能同时为空").m23623s();
            return;
        }
        if (!C26115u.m106829l(strTrim2) && !this.f91671n.matcher(strTrim2).find()) {
            C6518a.m23606k(this, "手机号码格式不正确").m23623s();
            return;
        }
        if (!C26115u.m106829l(strTrim3) && !this.f91672o.matcher(strTrim3).find()) {
            C6518a.m23606k(this, "邮箱格式不正确").m23623s();
            return;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setName(strTrim);
        contactPersonInfo.setPhone(strTrim2);
        contactPersonInfo.setEmail(strTrim3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(contactPersonInfo);
        mo98910l5(arrayList);
    }

    /* renamed from: l5 */
    public void mo98910l5(List<ContactPersonInfo> list_person) {
        this.f91670m.destroyLoader(22);
        this.f91668k.setVisibility(0);
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (ContactPersonInfo contactPersonInfo : list_person) {
            new JSONObject();
            if (contactPersonInfo.getType() != 4) {
                sb2.append(contactPersonInfo.getUid());
                sb2.append(",");
            }
            sb3.append(contactPersonInfo.getPuid());
            sb3.append(",");
        }
        String strSubstring = sb2.length() > 0 ? sb2.toString().substring(0, sb2.length() - 1) : "";
        String strSubstring2 = sb3.length() > 0 ? sb3.toString().substring(0, sb3.length() - 1) : "";
        map.put("uids", strSubstring);
        map.put("puids", strSubstring2);
        if (this.f91673p == null) {
            this.f91673p = "";
        }
        bundle.putString("url", C21883s.m86595A(this.f91673p));
        bundle.putSerializable("fieldsMap", map);
        this.f91670m.initLoader(22, bundle, new C24269b());
    }

    /* renamed from: b5 */
    public final void m99159b5() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putParcelableArrayList("selectedItems", new ArrayList<>());
        extras.putBoolean("onlyChoicePerson", true);
        C40307a.m163717k().mo63312a(this, null, extras, 3);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList<ContactPersonInfo> arrayListMo63250k;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == 11) {
            finish();
            return;
        }
        if (resultCode == -1) {
            f91653I = true;
            if (requestCode == 1 && data != null) {
                arrayListMo63250k = data.getParcelableArrayListExtra("selectedItems");
            } else if (requestCode == 3) {
                if (data != null) {
                    arrayListMo63250k = data.getParcelableArrayListExtra("selectedItems");
                } else {
                    arrayListMo63250k = null;
                }
                if (arrayListMo63250k == null) {
                    arrayListMo63250k = C38006a.m156580b(true);
                }
            } else if (requestCode == 4 && data != null) {
                arrayListMo63250k = C38006a.m156580b(true);
            } else if (requestCode == 1 && data != null) {
                arrayListMo63250k = data.getParcelableArrayListExtra("selectedItems");
            } else if (requestCode == 5 && data != null) {
                arrayListMo63250k = C40307a.m163710d().mo63250k(data.getExtras());
            } else {
                arrayListMo63250k = null;
            }
            if (arrayListMo63250k != null && !arrayListMo63250k.isEmpty()) {
                mo98910l5(arrayListMo63250k);
            }
        }
    }

    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f91660c)) {
            m99163i5();
            finish();
        } else if (!v11.equals(this.f91661d) && this.f91662e != v11) {
            if (v11 == this.f91667j) {
                m99162h5();
            } else if (v11 == this.f91666i) {
                m99157X4();
            } else if (v11 == this.f91675r) {
                m99160c5();
            } else if (v11 == this.f91674q) {
                m99158a5();
            } else if (v11 == this.f91676s) {
                m99159b5();
            } else if (v11 == this.f91677t) {
                m99155f5();
            } else if (v11 == this.f91678u) {
                m99154e5();
            } else if (v11 == this.f91679v) {
                m99153W4();
            } else if (v11 == this.f91680w) {
                m99156U4();
            } else if (v11 == this.f91682y) {
                Intent intent = new Intent(this, (Class<?>) AllPersonSearchActivity.class);
                Bundle bundle = new Bundle();
                bundle.putBoolean("showContacts", true);
                bundle.putBoolean("choiceModel", true);
                intent.putExtras(bundle);
                startActivityForResult(intent, 1);
            } else if (v11 == this.f91681x) {
                m99161g5();
            }
        } else {
            m99164j5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C24133R.layout.fragment_self_person_edit);
        f91653I = false;
        initView();
        this.f91670m = getSupportLoaderManager();
        this.f91669l = (InputMethodManager) getApplicationContext().getSystemService("input_method");
        this.f91673p = getIntent().getStringExtra("pid");
        this.f91656A = (PersonGroup) getIntent().getParcelableExtra("personGroup");
        this.f91683z = getIntent().getParcelableArrayListExtra("list_person");
        this.f91657B = getIntent().getBooleanExtra("addPerson", false);
        m99161g5();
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

    /* renamed from: a5 */
    public final void m99158a5() {
    }
}
