package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupCompleteActivity;
import com.chaoxing.mobile.group.p230ui.GroupMembersAddAdapter;
import com.chaoxing.mobile.group.viewmodel.CreateGroupViewModel;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.bean.C24155b;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import jm.C35164d;
import p1119yd.C41628a;
import p584ft.C33147g;
import p790ns.C38006a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreateNewGroupSettingActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: A */
    public static final String f51084A = "CreateNewGroupSettingActivity";

    /* renamed from: B */
    public static final String f51085B = "params";

    /* renamed from: C */
    public static final int f51086C = 255;

    /* renamed from: D */
    public static final int f51087D = 61412;

    /* renamed from: a */
    public CToolbar f51088a;

    /* renamed from: b */
    public TopicDetailViewModel f51089b;

    /* renamed from: c */
    public View f51090c;

    /* renamed from: d */
    public ImageView f51091d;

    /* renamed from: f */
    public RecyclerView f51093f;

    /* renamed from: g */
    public GroupMembersAddAdapter f51094g;

    /* renamed from: h */
    public SwitchButton f51095h;

    /* renamed from: i */
    public SwitchButton f51096i;

    /* renamed from: j */
    public SwitchButton f51097j;

    /* renamed from: k */
    public SwitchButton f51098k;

    /* renamed from: l */
    public boolean f51099l;

    /* renamed from: n */
    public boolean f51101n;

    /* renamed from: p */
    public CreateGroupViewModel f51103p;

    /* renamed from: q */
    public View f51104q;

    /* renamed from: u */
    public LinearLayout f51108u;

    /* renamed from: v */
    public RelativeLayout f51109v;

    /* renamed from: e */
    public String f51092e = "";

    /* renamed from: m */
    public boolean f51100m = true;

    /* renamed from: o */
    public boolean f51102o = true;

    /* renamed from: r */
    public String f51105r = "";

    /* renamed from: s */
    public String f51106s = "";

    /* renamed from: t */
    public String f51107t = "";

    /* renamed from: w */
    public ArrayList<ContactsDepartmentInfo> f51110w = new ArrayList<>();

    /* renamed from: x */
    public List f51111x = new ArrayList();

    /* renamed from: y */
    public CToolbar.InterfaceC8173c f51112y = new C14739e();

    /* renamed from: z */
    public SelPersonInfo f51113z = new SelPersonInfo();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C14734a();
        public String folderId;
        public int from;
        public String groupAvterPath;
        public String groupIntroduction;
        public String groupName;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$Params$a */
        public class C14734a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel source) {
                return new Params(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.from = in2.readInt();
            this.groupName = in2.readString();
            this.groupIntroduction = in2.readString();
            this.folderId = in2.readString();
            this.groupAvterPath = in2.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.from);
            dest.writeString(this.groupName);
            dest.writeString(this.groupIntroduction);
            dest.writeString(this.folderId);
            dest.writeString(this.groupAvterPath);
        }

        public void readFromParcel(Parcel source) {
            this.from = source.readInt();
            this.groupName = source.readString();
            this.groupIntroduction = source.readString();
            this.folderId = source.readString();
            this.groupAvterPath = source.readString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$a */
    public class C14735a implements CompoundButton.OnCheckedChangeListener {
        public C14735a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CreateNewGroupSettingActivity.this.m56839x5("onCheckedChanged:" + isChecked + "");
            CreateNewGroupSettingActivity.this.f51101n = isChecked;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$b */
    public class C14736b implements TextView.OnEditorActionListener {
        public C14736b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$c */
    public class C14737c implements CompoundButton.OnCheckedChangeListener {
        public C14737c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CreateNewGroupSettingActivity.this.m56839x5("onCheckedChanged:" + isChecked + "");
            CreateNewGroupSettingActivity.this.f51102o = isChecked;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$d */
    public class C14738d implements Comparator<ContactPersonInfo> {
        public C14738d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo o12, ContactPersonInfo o22) {
            if (o12 == null || TextUtils.isEmpty(o12.getPuid()) || o22 == null || TextUtils.isEmpty(o22.getPuid())) {
                return 0;
            }
            return o12.getPuid().compareTo(o22.getPuid());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$e */
    public class C14739e implements CToolbar.InterfaceC8173c {
        public C14739e() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CreateNewGroupSettingActivity.this.f51088a.getLeftAction()) {
                CreateNewGroupSettingActivity.this.onBackPressed();
            } else {
                if (actionView != CreateNewGroupSettingActivity.this.f51088a.getRightAction() || C33147g.m134601b(500L)) {
                    return;
                }
                CreateNewGroupSettingActivity.this.m56842C5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$f */
    public class DialogInterfaceOnClickListenerC14740f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14740f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            CreateNewGroupSettingActivity.this.setResult(-1);
            CreateNewGroupSettingActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$g */
    public class C14741g implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ Group f51120a;

        public C14741g(final Group val$groupInfo) {
            this.f51120a = val$groupInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            CreateNewGroupSettingActivity.this.f51104q.setVisibility(8);
            ArrayList<ContactPersonInfo> personList = CreateNewGroupSettingActivity.this.f51113z.getPersonList(0);
            if (personList == null || personList.isEmpty()) {
                CreateNewGroupSettingActivity.this.m56838w5(this.f51120a);
            } else {
                CreateNewGroupSettingActivity.this.m56851y5(this.f51120a, personList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$h */
    public class C14742h implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ Group f51122a;

        public C14742h(final Group val$groupInfo) {
            this.f51122a = val$groupInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            CreateNewGroupSettingActivity.this.f51104q.setVisibility(8);
            if (stringTData == null || stringTData.getResult() != 1) {
                return;
            }
            CreateNewGroupSettingActivity.this.m56845I5(this.f51122a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$i */
    public class C14743i implements TextView.OnEditorActionListener {
        public C14743i() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$j */
    public class C14744j implements CompoundButton.OnCheckedChangeListener {
        public C14744j() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CreateNewGroupSettingActivity.this.m56839x5("onCheckedChanged:" + isChecked + "");
            CreateNewGroupSettingActivity.this.f51099l = isChecked;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$k */
    public class C14745k implements TextView.OnEditorActionListener {
        public C14745k() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$l */
    public class C14746l implements CompoundButton.OnCheckedChangeListener {
        public C14746l() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CreateNewGroupSettingActivity.this.m56839x5("onCheckedChanged:" + isChecked + "");
            CreateNewGroupSettingActivity.this.f51100m = isChecked;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewGroupSettingActivity$m */
    public class C14747m implements TextView.OnEditorActionListener {
        public C14747m() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: E5 */
    private void m56817E5() {
        if (this.f51094g != null) {
            List list = this.f51111x;
            if (list != null) {
                list.clear();
            }
            this.f51111x.addAll(this.f51113z.getPersonList(0));
            GroupMembersAddAdapter groupMembersAddAdapter = this.f51094g;
            List<ContactPersonInfo> list2 = this.f51111x;
            groupMembersAddAdapter.m57740C(list2, m56847K5(list2));
        }
    }

    /* renamed from: G5 */
    public static void m56818G5(Intent intent, Params params) {
        intent.putExtra("params", params);
    }

    private void init() {
        if (TextUtils.isEmpty(this.f51092e)) {
            this.f51088a.getTitleView().setText("设置");
        } else {
            this.f51088a.getTitleView().setText(this.f51092e);
        }
        this.f51088a.getRightAction().setVisibility(0);
        this.f51088a.setOnActionClickListener(this.f51112y);
        this.f51088a.getRightAction().setText(getResources().getString(C8207R.string.ok_button));
        m56840z5(true);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f51088a = cToolbar;
        cToolbar.getTitleView().setGravity(3);
        View viewFindViewById = findViewById(C8207R.id.rlAddMember);
        this.f51090c = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f51091d = (ImageView) findViewById(C8207R.id.tvAddMemberIcon);
        this.f51109v = (RelativeLayout) findViewById(C8207R.id.rl_group_groupchat);
        this.f51095h = (SwitchButton) findViewById(C8207R.id.cbCheckTopic_groupchat);
        SwitchButton switchButton = (SwitchButton) findViewById(C8207R.id.cbCheckTopic_cloudstorage);
        this.f51096i = switchButton;
        switchButton.setChecked(true);
        this.f51097j = (SwitchButton) findViewById(C8207R.id.cbpublic_group);
        this.f51098k = (SwitchButton) findViewById(C8207R.id.cbValidateSwitch);
        this.f51108u = (LinearLayout) findViewById(C8207R.id.ll_invite);
        View viewFindViewById2 = findViewById(C8207R.id.pbWait);
        this.f51104q = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        C6784m.m24774j(this.f51108u, this);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rvMembers);
        this.f51093f = recyclerView;
        recyclerView.setVisibility(8);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.f51093f.setLayoutManager(linearLayoutManager);
        GroupMembersAddAdapter groupMembersAddAdapter = new GroupMembersAddAdapter(this);
        this.f51094g = groupMembersAddAdapter;
        this.f51093f.setAdapter(groupMembersAddAdapter);
        this.f51094g.m57741D(new GroupMembersAddAdapter.InterfaceC14906a() { // from class: com.chaoxing.mobile.group.ui.m
            @Override // com.chaoxing.mobile.group.p230ui.GroupMembersAddAdapter.InterfaceC14906a
            /* renamed from: a */
            public final void mo57745a(View view, int i11, ContactPersonInfo contactPersonInfo) {
                CreateNewGroupSettingActivity.m56820U4(this.f56406a, view, i11, contactPersonInfo);
            }
        });
        if (C39327a.f143039q) {
            this.f51090c.setVisibility(8);
        }
    }

    /* renamed from: q5 */
    private void m56833q5(String str, int i11, int i12) {
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        this.f51103p.m61597b(C21883s.m86614B3(str, i11, this.f51107t, this.f51106s, i12, this.f51100m ? 1 : 0, this.f51099l ? 1 : 0, 1), sb2.toString(), sb3.toString(), sb4.toString(), this.f51105r).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.ui.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CreateNewGroupSettingActivity.m56819T4(this.f56430a, (C32518b) obj);
            }
        });
    }

    /* renamed from: t5 */
    private void m56835t5(Result<Group> result) {
        this.f51104q.setVisibility(8);
        if (result != null) {
            if (result.getStatus() != 1) {
                if (result.getErrorCode() == 100001) {
                    m56848L5(result.getMessage());
                    return;
                } else {
                    C6518a.m23606k(this, result.getMessage()).m23623s();
                    return;
                }
            }
            GroupManager.m53092I(this).m53128Y(this, GroupManager.LoadMode.REFRESH);
            Group data = result.getData();
            Intent intent = new Intent();
            intent.putExtra("createGropuSuccess", true);
            setResult(-1, intent);
            data.setCreaterId(AccountManager.m97946E().m97969F().getUid());
            data.setMem_count(1);
            data.setStatus_join(0);
            data.setCreateRealName(AccountManager.m97946E().m97969F().getName());
            ArrayList<ContactPersonInfo> personList = this.f51113z.getPersonList(0);
            if (personList == null || personList.isEmpty()) {
                m56838w5(data);
            } else {
                m56851y5(data, personList);
            }
        }
    }

    /* renamed from: u5 */
    private void m56836u5() {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
    }

    /* renamed from: v5 */
    public static void m56837v5(Activity context, Params params, int requestCode) {
        Intent intent = new Intent(context, (Class<?>) CreateNewGroupSettingActivity.class);
        intent.putExtra("params", params);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivityForResult(intent, requestCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m56838w5(Group groupInfo) {
        if (groupInfo == null) {
            return;
        }
        CreateNewGroupCompleteActivity.Params params = new CreateNewGroupCompleteActivity.Params();
        params.group = groupInfo;
        params.from = 1;
        params.groupName = this.f51092e;
        CreateNewGroupCompleteActivity.m56803y5(this, params, 1);
        overridePendingTransition(C6447R.anim.cx_empty, R.anim.fade_out);
        setResult(-1);
        finish();
    }

    /* renamed from: z5 */
    private void m56840z5(boolean isUpload) {
        if (isUpload) {
            this.f51088a.getRightAction().setEnabled(true);
            this.f51088a.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        } else {
            this.f51088a.getRightAction().setEnabled(false);
            this.f51088a.getRightAction().setTextColor(getResources().getColor(C25727R.color.color_999999));
        }
    }

    /* renamed from: A5 */
    public final List<ContactPersonInfo> m56841A5(List<ContactPersonInfo> orderList) {
        TreeSet treeSet = new TreeSet(new C14738d());
        treeSet.addAll(orderList);
        return new ArrayList(treeSet);
    }

    /* renamed from: C5 */
    public final void m56842C5() {
        m56834s5(this.f51092e);
    }

    /* renamed from: H5 */
    public final void m56844H5(Group groupInfo) {
        HashMap map = new HashMap();
        map.put("bbsid", groupInfo.getBbsid());
        if (this.f51099l) {
            map.put("isShowCircleChat", "1");
        } else {
            map.put("isShowCircleChat", "0");
        }
        if (this.f51100m) {
            map.put("isShowCircleCloud", "1");
        } else {
            map.put("isShowCircleCloud", "0");
        }
    }

    /* renamed from: I5 */
    public final void m56845I5(Group groupInfo) {
        HashMap map = new HashMap();
        map.put("bbsid", groupInfo.getBbsid());
        map.put("showQrcode", "1");
        this.f51104q.setVisibility(0);
        this.f51089b.m61649T(map, groupInfo.getBbsid()).observe(this, new C14741g(groupInfo));
    }

    /* renamed from: J5 */
    public final void m56846J5() {
        if (C39327a.f143039q || !C39327a.f143047y) {
            this.f51109v.setVisibility(8);
        } else {
            this.f51109v.setVisibility(0);
        }
        this.f51095h.setOnEditorActionListener(new C14743i());
        this.f51095h.setOnCheckedChangeListener(new C14744j());
        this.f51096i.setOnEditorActionListener(new C14745k());
        this.f51096i.setOnCheckedChangeListener(new C14746l());
        this.f51097j.setOnEditorActionListener(new C14747m());
        this.f51097j.setOnCheckedChangeListener(new C14735a());
        this.f51098k.setChecked(true);
        this.f51098k.setOnEditorActionListener(new C14736b());
        this.f51098k.setOnCheckedChangeListener(new C14737c());
    }

    /* renamed from: L5 */
    public final void m56848L5(String msg) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        if (!C33960f.m137129e(msg)) {
            customerDialog.m24858C(msg);
        }
        customerDialog.m24864I(getResources().getString(C8207R.string.grouplist_root_move_text_finish), new DialogInterfaceOnClickListenerC14740f());
        customerDialog.show();
    }

    /* renamed from: O5 */
    public final void m56849O5(Map<String, Object> paramMap, Group groupInfo) {
        this.f51104q.setVisibility(0);
        this.f51089b.m61644O(paramMap, groupInfo.getBbsid()).observe(this, new C14742h(groupInfo));
    }

    /* renamed from: n5 */
    public void m56850n5() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putBoolean("choiceModel", true);
        C38006a.m156581c(this.f51113z.list_person);
        bundle.putParcelableArrayList("selectedItems", this.f51113z.list_person);
        bundle.putParcelableArrayList("selectedDeptItems", this.f51110w);
        bundle.putBoolean("onlyChoicePerson", !C24155b.f90806k);
        bundle.putInt("fromType", 0);
        bundle.putInt("fromAddGroupMember", 1);
        bundle.putInt("fromAddGroupMemberMode", 1);
        C8107h.m31048c(this, AllContactNewFragment2.class, bundle, 61412);
    }

    /* renamed from: y5 */
    public final void m56851y5(Group mGroup, ArrayList<ContactPersonInfo> list) {
        Intent intent = new Intent(this, (Class<?>) GroupInviteActivity.class);
        Bundle bundle = new Bundle();
        C38006a.m156582d(list, 10000);
        ArrayList<ContactsDepartmentInfo> arrayList = this.f51110w;
        if (arrayList != null && arrayList.size() > 0) {
            bundle.putParcelableArrayList("selectedDept", this.f51110w);
        }
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, mGroup);
        bundle.putInt("addMemFrom", 2);
        bundle.putString("topName", this.f51092e);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 255);
        setResult(-1);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T4 */
    public static /* synthetic */ void m56819T4(CreateNewGroupSettingActivity createNewGroupSettingActivity, C32518b c32518b) {
        createNewGroupSettingActivity.getClass();
        if (c32518b.m132375f()) {
            createNewGroupSettingActivity.f51104q.setVisibility(0);
        } else if (c32518b.m132376g()) {
            createNewGroupSettingActivity.m56835t5((Result) c32518b.f125855c);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(createNewGroupSettingActivity, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m56820U4(CreateNewGroupSettingActivity createNewGroupSettingActivity, View view, int i11, ContactPersonInfo contactPersonInfo) {
        createNewGroupSettingActivity.getClass();
        createNewGroupSettingActivity.m56839x5("onItemViewClick =" + i11 + " ; object = " + contactPersonInfo);
        if (contactPersonInfo != null) {
            return;
        }
        createNewGroupSettingActivity.m56850n5();
    }

    private void initData() {
        m56846J5();
    }

    /* renamed from: s5 */
    private void m56834s5(String str) {
        if (CommonUtils.isFastClick()) {
            return;
        }
        boolean z11 = this.f51101n;
        boolean z12 = this.f51102o;
        m56833q5(str, z12 ? 1 : 0, z11 ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m56839x5(String log) {
        C6335d.m22919d().m23008u().mo22909i(getClass().getSimpleName(), log);
    }

    /* renamed from: F5 */
    public void m56843F5(EditText editText) {
        Editable text = editText.getText();
        if (C0264s.m968a(text)) {
            Selection.setSelection(text, text.length());
        }
    }

    /* renamed from: K5 */
    public final boolean m56847K5(List data) {
        C6335d.m22919d().m23008u().mo22909i(f51084A, "showAdapterAdd data = " + data.size());
        int measuredWidth = (int) (((float) this.f51093f.getRootView().getMeasuredWidth()) / C6514d.m23592a(this, 55.0f));
        C6335d.m22919d().m23008u().mo22909i(f51084A, "count = " + measuredWidth);
        if (data.size() > measuredWidth - 1) {
            C6335d.m22919d().m23008u().mo22909i(f51084A, "count = true");
            C6784m.m24779o(this.f51108u, true);
            this.f51093f.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 1.0f));
            return false;
        }
        this.f51093f.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 0.0f));
        C6784m.m24779o(this.f51108u, false);
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61412 && resultCode == -1 && data != null) {
            ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
            ArrayList<ContactsDepartmentInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedDept");
            this.f51110w = parcelableArrayListExtra;
            if (arrayListM156580b == null && parcelableArrayListExtra == null) {
                C6335d.m22919d().m23008u().mo22911w(f51084A, "onActivityResult 11 nodata,return");
                return;
            }
            this.f51093f.setVisibility(0);
            this.f51091d.setVisibility(8);
            this.f51090c.setOnClickListener(null);
            if (arrayListM156580b != null && !arrayListM156580b.isEmpty()) {
                this.f51113z.clear();
                this.f51113z.setPersonList(m56841A5(arrayListM156580b), 0);
            }
            ArrayList<ContactsDepartmentInfo> arrayList = this.f51110w;
            if (arrayList != null && !arrayList.isEmpty()) {
                C6335d.m22919d().m23008u().mo22909i(f51084A, "onActivityResult 11=" + this.f51113z.getSize() + ",selAllDept=" + this.f51110w.size());
            }
            m56817E5();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.rlAddMember || id2 == C8207R.id.ll_invite) {
            C35164d.m139655e(2);
            m56850n5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_create_newgroupsetting);
        this.f51103p = (CreateGroupViewModel) new ViewModelProvider(this).get(CreateGroupViewModel.class);
        initView();
        Params params = (Params) getIntent().getParcelableExtra("params");
        if (params != null) {
            this.f51092e = params.groupName;
            this.f51105r = params.groupAvterPath;
            this.f51106s = params.groupIntroduction;
            this.f51107t = params.folderId;
        }
        this.f51089b = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        init();
        initData();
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
