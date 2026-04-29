package com.chaoxing.mobile.group;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.core.widget.HorizontalListView;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8766q;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.GroupInviteActivity;
import com.chaoxing.mobile.notify.p239ui.SelGroupReceiverActivity;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.AddGroupMemberActivity;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment;
import com.chaoxing.study.contacts.p267ui.AllPersonSearchActivity;
import com.chaoxing.study.contacts.p267ui.C24473g0;
import com.chaoxing.study.contacts.p267ui.SystemContactsActivity;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import jm.C35164d;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupAddMemberActivity extends BaseActivity {

    /* renamed from: A */
    public static final int f46448A = 65283;

    /* renamed from: B */
    public static final int f46449B = 65284;

    /* renamed from: C */
    public static final int f46450C = 65285;

    /* renamed from: D */
    public static final String f46451D = "addGroupMember";

    /* renamed from: E */
    public static final String f46452E = "createGropuSuccess";

    /* renamed from: v */
    public static final int f46453v = 1;

    /* renamed from: w */
    public static final int f46454w = 2;

    /* renamed from: x */
    public static final int f46455x = 65280;

    /* renamed from: y */
    public static final int f46456y = 65281;

    /* renamed from: z */
    public static final int f46457z = 65282;

    /* renamed from: a */
    public Group f46458a;

    /* renamed from: b */
    public int f46459b;

    /* renamed from: c */
    public String f46460c;

    /* renamed from: d */
    public int f46461d;

    /* renamed from: e */
    public String f46462e;

    /* renamed from: f */
    public SearchBar f46463f;

    /* renamed from: g */
    public TextView f46464g;

    /* renamed from: h */
    public View f46465h;

    /* renamed from: i */
    public TextView f46466i;

    /* renamed from: j */
    public Button f46467j;

    /* renamed from: k */
    public Button f46468k;

    /* renamed from: l */
    public TextView f46469l;

    /* renamed from: m */
    public View f46470m;

    /* renamed from: n */
    public HorizontalListView f46471n;

    /* renamed from: o */
    public View f46472o;

    /* renamed from: p */
    public View f46473p;

    /* renamed from: q */
    public View f46474q;

    /* renamed from: r */
    public View f46475r;

    /* renamed from: s */
    public TextView f46476s;

    /* renamed from: t */
    public SelPersonInfo f46477t = new SelPersonInfo();

    /* renamed from: u */
    public C24473g0 f46478u;

    /* renamed from: g5 */
    public void m52079g5() {
        C35164d.m139655e(3);
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(this.f46477t.list_person);
        bundle.putParcelableArrayList("selectedDeptItems", this.f46477t.getDepartmentList(true));
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putInt("fromNotice", 1);
        bundle.putInt("fromType", 0);
        C8107h.m31048c(this, AllContactNewFragment.class, bundle, 65285);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList<ContactPersonInfo> parcelableArrayListExtra;
        if (resultCode != -1) {
            return;
        }
        if (requestCode == 65280 || requestCode == 65282) {
            if (resultCode == -1) {
                parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                data.getParcelableArrayListExtra("selectedDeptItems");
            } else {
                parcelableArrayListExtra = null;
            }
        } else {
            if (requestCode == 65281) {
                if (resultCode == -1) {
                    setResult(-1);
                    finish();
                    return;
                }
                return;
            }
            if (requestCode == 65283 || requestCode == 65285) {
                if (resultCode == -1 && data != null) {
                    parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                    if (parcelableArrayListExtra == null) {
                        parcelableArrayListExtra = C38006a.m156580b(true);
                    }
                }
            } else if (requestCode == 65284 && resultCode == -1 && data != null) {
                parcelableArrayListExtra = C8766q.m33719a(data.getExtras());
            }
        }
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList<>();
        }
        if (parcelableArrayListExtra.isEmpty()) {
            this.f46471n.setVisibility(8);
        } else {
            this.f46477t.setPersonList(parcelableArrayListExtra, 11);
            this.f46478u.notifyDataSetChanged();
            this.f46471n.setVisibility(0);
        }
        m52074h5();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.GroupAddMemberActivity$b */
    public class ViewOnClickListenerC13516b implements View.OnClickListener {
        public ViewOnClickListenerC13516b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (GroupAddMemberActivity.this.f46463f == v11) {
                GroupAddMemberActivity.this.m52084q5();
            } else if (id2 == C8207R.id.btnLeft) {
                GroupAddMemberActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                if (GroupAddMemberActivity.this.f46459b == 2) {
                    GroupAddMemberActivity groupAddMemberActivity = GroupAddMemberActivity.this;
                    groupAddMemberActivity.m52083n5(groupAddMemberActivity.f46477t.getPersonList(11), null, 0);
                }
            } else if (id2 == C8207R.id.addPhoneMember) {
                GroupAddMemberActivity.this.m52081j5();
            } else if (id2 == C8207R.id.addGroupMemebr) {
                GroupAddMemberActivity.this.m52082l5();
            } else if (id2 == C8207R.id.addChatMember) {
                GroupAddMemberActivity.this.m52078f5();
            } else if (id2 == C8207R.id.addOrganizationMember) {
                GroupAddMemberActivity.this.m52079g5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: h5 */
    private void m52074h5() {
        SelPersonInfo selPersonInfo = this.f46477t;
        if (selPersonInfo == null || selPersonInfo.getSize() == 0) {
            this.f46468k.setTextColor(getResources().getColor(C8207R.color.gray_999999));
            this.f46468k.setClickable(false);
            this.f46468k.setText(C7649b.f24733I);
            return;
        }
        this.f46468k.setTextColor(getResources().getColor(C8207R.color.normal_blue));
        this.f46468k.setClickable(true);
        this.f46468k.setText("确定(" + this.f46477t.getPersonList(11).size() + ")");
    }

    private void initData() {
        int i11 = this.f46459b;
        if (i11 == 1) {
            this.f46468k.setVisibility(8);
        } else if (i11 == 2) {
            this.f46468k.setText(getString(C8207R.string.commen_done) + "(0)");
            this.f46468k.setVisibility(0);
        }
        C24473g0 c24473g0 = new C24473g0(this, this.f46477t);
        this.f46478u = c24473g0;
        this.f46471n.setAdapter((ListAdapter) c24473g0);
    }

    /* renamed from: s5 */
    private void m52075s5() {
        View currentFocus;
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager == null || (currentFocus = getCurrentFocus()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    /* renamed from: t5 */
    private void m52076t5() {
        this.f46463f.setOnClickListener(new ViewOnClickListenerC13516b());
        this.f46467j.setOnClickListener(new ViewOnClickListenerC13516b());
        this.f46468k.setOnClickListener(new ViewOnClickListenerC13516b());
        this.f46472o.setOnClickListener(new ViewOnClickListenerC13516b());
        this.f46473p.setOnClickListener(new ViewOnClickListenerC13516b());
        this.f46474q.setOnClickListener(new ViewOnClickListenerC13516b());
        this.f46475r.setOnClickListener(new ViewOnClickListenerC13516b());
    }

    /* renamed from: v5 */
    private void m52077v5() {
        SearchBar searchBar = (SearchBar) findViewById(C8207R.id.searchBar);
        this.f46463f = searchBar;
        searchBar.setSearchText(getString(C24133R.string.chaoxing_finding_hint));
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f46464g = textView;
        textView.setText(getResources().getString(C8207R.string.pcenter_notes_group_new_member));
        this.f46465h = findViewById(C8207R.id.pbWait);
        this.f46466i = (TextView) findViewById(C8207R.id.tvLoading);
        this.f46465h.setVisibility(8);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f46467j = button;
        button.setVisibility(0);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f46468k = button2;
        button2.setTextColor(getResources().getColor(C8207R.color.normal_blue));
        HorizontalListView horizontalListView = (HorizontalListView) findViewById(C24133R.id.lv_search_person);
        this.f46471n = horizontalListView;
        horizontalListView.setVisibility(8);
        this.f46472o = findViewById(C8207R.id.addOrganizationMember);
        this.f46473p = findViewById(C8207R.id.addGroupMemebr);
        this.f46474q = findViewById(C8207R.id.addChatMember);
        this.f46475r = findViewById(C8207R.id.addPhoneMember);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_text_contact);
        this.f46476s = textView2;
        textView2.setText(getResources().getString(C8207R.string.pcenter_message_root_contacts));
        m52074h5();
    }

    /* renamed from: l5 */
    public final void m52082l5() {
        Intent intent = new Intent(this, (Class<?>) SelGroupReceiverActivity.class);
        Bundle extras = getIntent().getExtras();
        extras.putParcelableArrayList("selectedItems", this.f46477t.list_person);
        extras.putBoolean("onlyChoicePerson", true);
        Group group = this.f46458a;
        if (group != null) {
            extras.putString("choiceGroupId", group.getId());
        }
        intent.putExtras(extras);
        startActivityForResult(intent, 65283);
    }

    /* renamed from: n5 */
    public final void m52083n5(ArrayList<ContactPersonInfo> personList, ArrayList<ContactsDepartmentInfo> deptList, int addMemFromSysContact) {
        if ((personList == null || personList.isEmpty()) && (deptList == null || deptList.isEmpty())) {
            return;
        }
        C35164d.m139655e(4);
        Intent intent = new Intent(this, (Class<?>) GroupInviteActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f46458a);
        C38006a.m156582d(personList, 10000);
        bundle.putParcelableArrayList("selectedDept", deptList);
        bundle.putInt("addMemFrom", addMemFromSysContact);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65281);
    }

    /* renamed from: q5 */
    public final void m52084q5() {
        Intent intent = new Intent(this, (Class<?>) AllPersonSearchActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("showContacts", true);
        bundle.putBoolean("choiceModel", true);
        if (this.f46459b == 2) {
            ArrayList<ContactPersonInfo> personList = this.f46477t.getPersonList(11);
            bundle.putInt("selCount", personList.size());
            bundle.putParcelableArrayList("selectedItems", personList);
        }
        intent.putExtras(bundle);
        startActivityForResult(intent, 65280);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: f5 */
    public final void m52078f5() {
        m52075s5();
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putInt(C10883e.f36843a, C10883e.f36853f);
        extras.putBoolean("choiceModel", true);
        extras.putBoolean("onlyChoicePerson", true);
        extras.putParcelableArrayList("selectedPersonItems", this.f46477t.list_person);
        C8107h.m31048c(this, MyChatGroupsFragment.class, extras, 65284);
    }

    /* renamed from: i5 */
    public final void m52080i5() {
        m52075s5();
        Bundle bundle = new Bundle();
        Intent intent = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f46477t.list_person);
        bundle.putParcelableArrayList("selectedDeptItems", this.f46477t.getDepartmentList(true));
        bundle.putBoolean("selUserInDept", false);
        bundle.putBoolean("onlyChoicePerson", true);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65285);
        overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
    }

    /* renamed from: j5 */
    public final void m52081j5() {
        m52075s5();
        Bundle bundle = new Bundle();
        Intent intent = new Intent(this, (Class<?>) SystemContactsActivity.class);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f46477t.list_person);
        bundle.putBoolean("choiceModel", true);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65282);
        overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_group_add_memeber);
        if (!m52085u5()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            m52077v5();
            initData();
            m52076t5();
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

    /* renamed from: u5 */
    public final boolean m52085u5() {
        Intent intent = getIntent();
        Bundle bundleExtra = intent.getBundleExtra("args");
        if (bundleExtra == null) {
            return false;
        }
        this.f46458a = (Group) bundleExtra.get(CreateTopicActivityNew.f51311b1);
        this.f46459b = bundleExtra.getInt("from");
        this.f46460c = intent.getStringExtra("name");
        this.f46461d = intent.getIntExtra("groupType", 1);
        this.f46462e = intent.getStringExtra("groupAvterPath");
        return true;
    }
}
