package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.app.Activity;
import android.app.LoaderManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Loader;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.C14247s;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Response;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupCompleteActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupInviteActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: m */
    public static final int f51720m = 65299;

    /* renamed from: a */
    public Button f51721a;

    /* renamed from: b */
    public TextView f51722b;

    /* renamed from: c */
    public Button f51723c;

    /* renamed from: d */
    public EditText f51724d;

    /* renamed from: e */
    public View f51725e;

    /* renamed from: f */
    public Activity f51726f;

    /* renamed from: g */
    public Group f51727g;

    /* renamed from: h */
    public ArrayList<ContactPersonInfo> f51728h;

    /* renamed from: i */
    public ArrayList<ContactsDepartmentInfo> f51729i;

    /* renamed from: j */
    public LoaderManager f51730j;

    /* renamed from: k */
    public int f51731k = 0;

    /* renamed from: l */
    public String f51732l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupInviteActivity$a */
    public class C14869a implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public Context f51733a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupInviteActivity$a$a */
        public class a implements DataLoader.OnCompleteListener {
            public a() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int loaderId, Result result) {
                Response<Group> responseM55024d = C14247s.m55024d(result.getRawData());
                if (responseM55024d == null) {
                    result.setStatus(0);
                    if (C33960f.m137136l(C14869a.this.f51733a)) {
                        result.setMessage(C14869a.this.f51733a.getString(C8207R.string.message_add_user_error));
                        return;
                    } else {
                        result.setMessage(C14869a.this.f51733a.getString(C25727R.string.message_no_network));
                        return;
                    }
                }
                if (responseM55024d.isResult()) {
                    result.setStatus(1);
                    result.setData(responseM55024d.getData());
                    result.setMessage(responseM55024d.getMsg());
                } else {
                    result.setStatus(0);
                    result.setMessage(responseM55024d.getMsg());
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupInviteActivity$a$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                GroupInviteActivity.this.m57502e5();
            }
        }

        public C14869a(Context mContext) {
            this.f51733a = mContext;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            GroupInviteActivity.this.f51730j.destroyLoader(65299);
            GroupInviteActivity.this.f51725e.setVisibility(8);
            if (data == null) {
                C6518a.m23605j(GroupInviteActivity.this.f51726f, C8207R.string.message_add_user_error).m23623s();
                return;
            }
            if (GroupInviteActivity.this.f51731k != 2) {
                C6518a.m23606k(GroupInviteActivity.this.f51726f, data.getMessage()).m23623s();
            }
            if (data.getStatus() != 1) {
                CustomerDialog customerDialog = new CustomerDialog(GroupInviteActivity.this.f51726f);
                customerDialog.setTitle(C25727R.string.prompt);
                customerDialog.m24858C(data.getMessage()).m24869N("重试", new b()).m24864I(GroupInviteActivity.this.getString(C8207R.string.dialog_btn_add_group_cancel), null);
                customerDialog.show();
                return;
            }
            if (GroupInviteActivity.this.f51731k == 2) {
                GroupInviteActivity groupInviteActivity = GroupInviteActivity.this;
                groupInviteActivity.m57505h5(groupInviteActivity.f51727g);
            } else {
                GroupInviteActivity.this.setResult(-1);
                GroupInviteActivity.this.finish();
            }
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(this.f51733a, args);
            dataLoader.setOnCompleteListener(new a());
            return dataLoader;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e5 */
    public void m57502e5() {
        this.f51730j.destroyLoader(65299);
        HashMap<String, String> mapM57504g5 = m57504g5();
        if (mapM57504g5 == null) {
            return;
        }
        ((TextView) this.f51725e.findViewById(C8207R.id.tvLoading)).setText("正在发送请稍候…");
        this.f51725e.setVisibility(0);
        String strM87075h = C21883s.m87075h();
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87075h);
        bundle.putSerializable("fieldsMap", mapM57504g5);
        this.f51730j.initLoader(65299, bundle, new C14869a(this.f51726f));
    }

    /* renamed from: g5 */
    private HashMap<String, String> m57504g5() {
        HashMap<String, String> map = new HashMap<>();
        if (TextUtils.isEmpty(this.f51727g.getBbsid())) {
            map.put("circleId", this.f51727g.getId());
        } else {
            map.put("bbsid", this.f51727g.getBbsid());
        }
        map.put("uid", AccountManager.m97946E().m97969F().getUid());
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        sb3.append("[");
        ArrayList<ContactPersonInfo> arrayList = this.f51728h;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<ContactPersonInfo> it = this.f51728h.iterator();
            while (it.hasNext()) {
                ContactPersonInfo next = it.next();
                int i11 = this.f51731k;
                if (i11 == 2) {
                    sb2.append(next.getUid() + ",");
                } else if (i11 == 1) {
                    sb3.append("{\"data\":\"" + next.getPhone() + "\",\"name\":\"" + next.getName() + "\"},");
                } else {
                    sb2.append(next.getUid() + ",");
                }
            }
        }
        ArrayList<ContactsDepartmentInfo> arrayList2 = this.f51729i;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<ContactsDepartmentInfo> it2 = this.f51729i.iterator();
            while (it2.hasNext()) {
                sb4.append(it2.next().getId() + ",");
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        if (sb4.length() > 0) {
            sb4.deleteCharAt(sb4.length() - 1);
        }
        sb3.deleteCharAt(sb3.length() - 1);
        if (sb3.length() > 0) {
            sb3.append("]");
        }
        map.put("eps_name", sb3.toString());
        map.put("uids", sb2.toString());
        map.put("deptids", sb4.toString());
        map.put("joinDesc", this.f51724d.getText().toString());
        map.put("ids", m57506i5());
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h5 */
    public void m57505h5(Group groupInfo) {
        if (groupInfo == null) {
            return;
        }
        CreateNewGroupCompleteActivity.Params params = new CreateNewGroupCompleteActivity.Params();
        params.group = groupInfo;
        params.from = 1;
        params.groupName = this.f51732l;
        CreateNewGroupCompleteActivity.m56803y5(this, params, 1);
        overridePendingTransition(C6447R.anim.cx_empty, R.anim.fade_out);
        setResult(-1);
        finish();
    }

    private void initView() {
        this.f51721a = (Button) findViewById(C8207R.id.btnLeft);
        this.f51722b = (TextView) findViewById(C8207R.id.tvTitle);
        this.f51723c = (Button) findViewById(C8207R.id.btnRight);
        this.f51724d = (EditText) findViewById(C8207R.id.etMsg);
        this.f51725e = findViewById(C25727R.id.vgWait);
        this.f51721a.setVisibility(0);
        this.f51723c.setVisibility(0);
        this.f51722b.setText("邀请语");
        this.f51723c.setText("发送");
        this.f51724d.setText("我是" + AccountManager.m97946E().m97969F().getName() + "，邀请你加入我创建的小组");
        EditText editText = this.f51724d;
        editText.setSelection(editText.length());
        this.f51721a.setOnClickListener(this);
        this.f51723c.setOnClickListener(this);
    }

    /* renamed from: i5 */
    public final String m57506i5() {
        if (this.f51728h.isEmpty() && this.f51729i.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator<ContactPersonInfo> it = this.f51728h.iterator();
        while (it.hasNext()) {
            sb2.append("{\"type\":\"1\",\"id\":\"" + it.next().getPuid() + "\"}");
            sb2.append(",");
        }
        Iterator<ContactsDepartmentInfo> it2 = this.f51729i.iterator();
        while (it2.hasNext()) {
            ContactsDepartmentInfo next = it2.next();
            sb2.append("{\"type\":\"6\",\"id\":\"" + next.getId() + "\",\"ext\":{\"fid\":\"" + next.getFid() + "\"}}");
            sb2.append(",");
        }
        sb2.deleteCharAt(sb2.length() - 1);
        if (sb2.length() > 0) {
            sb2.append("]");
        }
        return sb2.toString();
    }

    /* renamed from: f5 */
    private void m57503f5() {
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        this.f51728h = new ArrayList<>();
        this.f51729i = new ArrayList<>();
        if (bundleExtra != null) {
            this.f51727g = (Group) bundleExtra.getParcelable(CreateTopicActivityNew.f51311b1);
            ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
            if (arrayListM156580b != null && !arrayListM156580b.isEmpty()) {
                this.f51728h.addAll(arrayListM156580b);
            }
            ArrayList parcelableArrayList = bundleExtra.getParcelableArrayList("selectedDept");
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                this.f51729i.addAll(parcelableArrayList);
            }
            this.f51731k = bundleExtra.getInt("addMemFrom", 0);
            this.f51732l = bundleExtra.getString("topName", "");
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
        if (v11 == this.f51721a) {
            this.f51726f.finish();
        } else if (v11 == this.f51723c) {
            C8162a.m31301a(this.f51724d);
            if (this.f51727g == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m57502e5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_group_invite);
        this.f51726f = this;
        this.f51730j = getLoaderManager();
        m57503f5();
        initView();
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
