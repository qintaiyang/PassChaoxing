package com.chaoxing.mobile.group.p230ui;

import android.app.LoaderManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.Loader;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8766q;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.group.C14247s;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Response;
import com.chaoxing.mobile.group.p230ui.C15841a;
import com.chaoxing.mobile.notify.p239ui.SelGroupReceiverActivity;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.AddGroupMemberActivity;
import com.chaoxing.study.contacts.p267ui.AllPersonSearchActivity;
import com.chaoxing.study.contacts.p267ui.AttentionMemberFragment;
import com.chaoxing.study.contacts.p267ui.C24473g0;
import com.chaoxing.study.contacts.p267ui.MyAttentionMember2OneFragment;
import com.chaoxing.study.contacts.p267ui.PersonGroupFragment;
import com.chaoxing.study.contacts.p267ui.SystemContactsActivity;
import com.chaoxing.study.contacts.widget.SelSearchPersonView;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;
import p740le.C37442g;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreateGroupSuccessActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: J */
    public static final int f50911J = 1;

    /* renamed from: K */
    public static final int f50912K = 2;

    /* renamed from: L */
    public static final int f50913L = 3;

    /* renamed from: M */
    public static final int f50914M = 4;

    /* renamed from: N */
    public static final int f50915N = 5;

    /* renamed from: O */
    public static final int f50916O = 6;

    /* renamed from: P */
    public static final int f50917P = 7;

    /* renamed from: Q */
    public static final int f50918Q = 8;

    /* renamed from: R */
    public static final int f50919R = 65299;

    /* renamed from: S */
    public static final int f50920S = 1;

    /* renamed from: T */
    public static final int f50921T = 2;

    /* renamed from: U */
    public static final String f50922U = "createGropuSuccess";

    /* renamed from: V */
    public static final String f50923V = "addGroupMember";

    /* renamed from: W */
    public static final int f50924W = 1;

    /* renamed from: D */
    public int f50928D;

    /* renamed from: E */
    public Group f50929E;

    /* renamed from: F */
    public View f50930F;

    /* renamed from: G */
    public LoaderManager f50931G;

    /* renamed from: H */
    public C24473g0 f50932H;

    /* renamed from: I */
    public SelSearchPersonView f50933I;

    /* renamed from: a */
    public Context f50934a;

    /* renamed from: b */
    public TextView f50935b;

    /* renamed from: c */
    public TextView f50936c;

    /* renamed from: d */
    public Button f50937d;

    /* renamed from: e */
    public Button f50938e;

    /* renamed from: f */
    public View f50939f;

    /* renamed from: g */
    public TextView f50940g;

    /* renamed from: h */
    public String f50941h;

    /* renamed from: i */
    public RelativeLayout f50942i;

    /* renamed from: j */
    public RelativeLayout f50943j;

    /* renamed from: k */
    public RelativeLayout f50944k;

    /* renamed from: l */
    public RelativeLayout f50945l;

    /* renamed from: m */
    public RelativeLayout f50946m;

    /* renamed from: n */
    public CircleImageView f50947n;

    /* renamed from: o */
    public RelativeLayout f50948o;

    /* renamed from: p */
    public RelativeLayout f50949p;

    /* renamed from: q */
    public RelativeLayout f50950q;

    /* renamed from: r */
    public RelativeLayout f50951r;

    /* renamed from: t */
    public int f50953t;

    /* renamed from: u */
    public String f50954u;

    /* renamed from: v */
    public SwipeListView f50955v;

    /* renamed from: w */
    public LinearLayout f50956w;

    /* renamed from: x */
    public EditText f50957x;

    /* renamed from: y */
    public TextView f50958y;

    /* renamed from: z */
    public C15841a f50959z;

    /* renamed from: s */
    public C25836a f50952s = C25836a.m105597h();

    /* renamed from: A */
    public SelPersonInfo f50925A = new SelPersonInfo();

    /* renamed from: B */
    public ArrayList<ContactPersonInfo> f50926B = new ArrayList<>();

    /* renamed from: C */
    public boolean f50927C = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateGroupSuccessActivity$a */
    public class ViewOnClickListenerC14710a implements View.OnClickListener {
        public ViewOnClickListenerC14710a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(CreateGroupSuccessActivity.this, (Class<?>) AllPersonSearchActivity.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean("showContacts", true);
            bundle.putBoolean("choiceModel", true);
            if (CreateGroupSuccessActivity.this.f50928D == 2) {
                ArrayList<ContactPersonInfo> personList = CreateGroupSuccessActivity.this.f50925A.getPersonList(11);
                bundle.putInt("selCount", personList.size());
                bundle.putParcelableArrayList("selectedItems", personList);
            }
            intent.putExtras(bundle);
            CreateGroupSuccessActivity.this.startActivityForResult(intent, 1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateGroupSuccessActivity$b */
    public class C14711b implements C15841a.b {
        public C14711b() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15841a.b
        /* renamed from: a */
        public void mo56715a(ContactPersonInfo item) {
            CreateGroupSuccessActivity.this.f50926B.remove(item);
            if (item.getType() == 1) {
                ArrayList arrayList = new ArrayList();
                Iterator<ContactsDepartmentInfo> it = CreateGroupSuccessActivity.this.f50925A.list_dept.iterator();
                while (it.hasNext()) {
                    ContactsDepartmentInfo next = it.next();
                    if (next.getId().equals(item.getDept())) {
                        arrayList.add(next);
                    }
                }
                CreateGroupSuccessActivity.this.f50925A.list_dept.removeAll(arrayList);
            } else {
                if ("-1".equals(item.getUid())) {
                    CreateGroupSuccessActivity.this.f50925A.list_person.remove(item);
                }
                CreateGroupSuccessActivity.this.f50925A.removeAllPersonByUid(item.getUid());
            }
            if (CreateGroupSuccessActivity.this.f50926B.size() == 0) {
                CreateGroupSuccessActivity.this.f50956w.setVisibility(8);
            }
            CreateGroupSuccessActivity.this.m56714z5();
            CreateGroupSuccessActivity.this.f50955v.m107220N();
            CreateGroupSuccessActivity.this.m56712w5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateGroupSuccessActivity$c */
    public class C14712c implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public Context f50962a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.CreateGroupSuccessActivity$c$a */
        public class a implements DataLoader.OnCompleteListener {
            public a() {
            }

            @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
            public void onCompleteInBackground(int loaderId, Result result) {
                Response<Group> responseM55024d = C14247s.m55024d(result.getRawData());
                if (responseM55024d == null) {
                    result.setStatus(0);
                    if (C33960f.m137136l(C14712c.this.f50962a)) {
                        result.setMessage(C14712c.this.f50962a.getString(C8207R.string.message_add_user_error));
                        return;
                    } else {
                        result.setMessage(C14712c.this.f50962a.getString(C25727R.string.message_no_network));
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
        /* renamed from: com.chaoxing.mobile.group.ui.CreateGroupSuccessActivity$c$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                CreateGroupSuccessActivity.this.m56708j5();
            }
        }

        public C14712c(Context mContext) {
            this.f50962a = mContext;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            CreateGroupSuccessActivity.this.f50931G.destroyLoader(65299);
            CreateGroupSuccessActivity.this.f50939f.setVisibility(8);
            if (data == null) {
                C6518a.m23605j(this.f50962a, C8207R.string.message_add_user_error).m23623s();
                return;
            }
            C6518a.m23606k(this.f50962a, data.getMessage()).m23623s();
            if (data.getStatus() == 1) {
                CreateGroupSuccessActivity.this.setResult(-1);
                CreateGroupSuccessActivity.this.finish();
            } else {
                CustomerDialog customerDialog = new CustomerDialog(this.f50962a);
                customerDialog.setTitle(C25727R.string.prompt);
                customerDialog.m24858C(data.getMessage()).m24869N("重试", new b()).m24864I(EditorForHtmlFragment.f41743O1, null);
                customerDialog.show();
            }
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(this.f50962a, args);
            dataLoader.setOnCompleteListener(new a());
            return dataLoader;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateGroupSuccessActivity$d */
    public class C14713d implements TextWatcher {
        public C14713d() {
        }

        public /* synthetic */ C14713d(CreateGroupSuccessActivity createGroupSuccessActivity, ViewOnClickListenerC14710a viewOnClickListenerC14710a) {
            this();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            if (Pattern.matches("^(1[3|4|5|7|8])[\\d]{9}$", strTrim) || Pattern.matches("^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$", strTrim)) {
                CreateGroupSuccessActivity.this.f50927C = true;
            } else {
                CreateGroupSuccessActivity.this.f50927C = false;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* renamed from: l5 */
    private void m56703l5() {
        SelPersonInfo selPersonInfo = this.f50925A;
        if (selPersonInfo == null || selPersonInfo.getSize() == 0) {
            this.f50937d.setTextColor(getResources().getColor(C8207R.color.gray_999999));
            this.f50937d.setClickable(false);
            this.f50937d.setText(C7649b.f24733I);
            return;
        }
        this.f50937d.setTextColor(getResources().getColor(C8207R.color.normal_blue));
        this.f50937d.setClickable(true);
        this.f50937d.setText("确定(" + this.f50925A.getPersonList(11).size() + ")");
    }

    /* renamed from: s5 */
    private void m56704s5() {
        Intent intent = new Intent(this, (Class<?>) SelGroupReceiverActivity.class);
        Bundle extras = getIntent().getExtras();
        extras.putParcelableArrayList("selectedItems", this.f50925A.list_person);
        extras.putBoolean("onlyChoicePerson", true);
        intent.putExtras(extras);
        startActivityForResult(intent, 5);
        overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
    }

    /* renamed from: t5 */
    private void m56705t5(ArrayList<ContactPersonInfo> personList, ArrayList<ContactsDepartmentInfo> deptList, int addMemFromSysContact) {
        if ((personList == null || personList.isEmpty()) && (deptList == null || deptList.isEmpty())) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) GroupInviteActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f50929E);
        C38006a.m156582d(personList, 10000);
        bundle.putParcelableArrayList("selectedDept", deptList);
        bundle.putInt("addMemFrom", addMemFromSysContact);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 6);
    }

    /* renamed from: u5 */
    private void m56706u5() {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
    }

    /* renamed from: x5 */
    private void m56707x5(File file) {
        if (file == null) {
            return;
        }
        sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
    }

    /* renamed from: j5 */
    public final void m56708j5() {
        if (this.f50929E == null) {
            return;
        }
        this.f50931G.destroyLoader(65299);
        HashMap<String, String> mapM56710q5 = m56710q5();
        if (mapM56710q5 == null) {
            return;
        }
        ((TextView) this.f50939f.findViewById(C8207R.id.tvLoading)).setText("正在发送请稍候…");
        this.f50939f.setVisibility(0);
        String strM87075h = C21883s.m87075h();
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87075h);
        bundle.putSerializable("fieldsMap", mapM56710q5);
        this.f50931G.initLoader(65299, bundle, new C14712c(this.f50934a));
    }

    /* renamed from: v5 */
    public final void m56711v5() {
        this.f50933I = new SelSearchPersonView(this);
        C24473g0 c24473g0 = new C24473g0(this, this.f50925A);
        this.f50932H = c24473g0;
        this.f50933I.f93338a.setAdapter((ListAdapter) c24473g0);
        this.f50933I.f93338a.setVisibility(8);
    }

    /* renamed from: w5 */
    public final void m56712w5() {
        C15841a c15841a = this.f50959z;
        if (c15841a == null || c15841a.getCount() == 0) {
            this.f50937d.setText("暂不添加");
        } else {
            this.f50937d.setText("完成");
        }
    }

    /* renamed from: y5 */
    public final void m56713y5() {
        if (this.f50954u != null) {
            this.f50952s.m105598b(Uri.fromFile(new File(this.f50954u)).toString(), this.f50947n);
        }
    }

    /* renamed from: z5 */
    public final void m56714z5() {
        this.f50925A.updateData(true);
        this.f50926B.clear();
        Iterator<ContactsDepartmentInfo> it = this.f50925A.list_dept.iterator();
        while (it.hasNext()) {
            ContactsDepartmentInfo next = it.next();
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setName(next.getName());
            contactPersonInfo.setType(1);
            contactPersonInfo.setDept(next.getId());
            this.f50926B.add(contactPersonInfo);
        }
        this.f50926B.addAll(this.f50925A.getList_person_all());
    }

    /* renamed from: i5 */
    private void m56702i5() {
        m56706u5();
        Intent intent = new Intent(this, (Class<?>) MyChatGroupsFragment.class);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putInt(C10883e.f36843a, C10883e.f36853f);
        extras.putBoolean("choiceModel", true);
        extras.putBoolean("onlyChoicePerson", true);
        extras.putParcelableArrayList("selectedPersonItems", this.f50925A.list_person);
        intent.putExtras(extras);
        C37442g.m153805c(this, intent, 7);
        overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
    }

    private void initView() {
        ViewOnClickListenerC14710a viewOnClickListenerC14710a = null;
        View viewInflate = getLayoutInflater().inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f50930F = viewInflate;
        ((SearchBar) viewInflate.findViewById(C8207R.id.searchBar)).setSearchText(getString(C24133R.string.chaoxing_finding_hint));
        this.f50930F.setOnClickListener(new ViewOnClickListenerC14710a());
        this.f50936c = (TextView) findViewById(C8207R.id.tvTitle);
        this.f50939f = findViewById(C8207R.id.pbWait);
        this.f50940g = (TextView) findViewById(C8207R.id.tvLoading);
        this.f50939f.setVisibility(8);
        this.f50936c.setText(getResources().getString(C8207R.string.pcenter_notes_group_new_member));
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f50938e = button;
        button.setVisibility(0);
        this.f50938e.setOnClickListener(this);
        SwipeListView swipeListView = (SwipeListView) findViewById(C8207R.id.lvAddMember);
        this.f50955v = swipeListView;
        swipeListView.m107217F(SwipeListView.f100641V0);
        this.f50955v.m107073x(false);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f50937d = button2;
        button2.setText("暂不添加");
        this.f50937d.setTextColor(getResources().getColor(C8207R.color.normal_blue));
        this.f50937d.setVisibility(0);
        this.f50937d.setOnClickListener(this);
        int i11 = this.f50928D;
        if (i11 == 1) {
            this.f50937d.setVisibility(8);
        } else if (i11 == 2) {
            this.f50937d.setText(getString(C8207R.string.add_group_member_sure));
            this.f50937d.setVisibility(0);
            m56703l5();
        }
        View viewInflate2 = LayoutInflater.from(this).inflate(C8207R.layout.creat_group_header, (ViewGroup) null);
        TextView textView = (TextView) viewInflate2.findViewById(C8207R.id.groupName);
        this.f50935b = textView;
        textView.setText(this.f50941h);
        this.f50947n = (CircleImageView) viewInflate2.findViewById(C8207R.id.img_group);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate2.findViewById(C8207R.id.added_PersonGroup_member);
        this.f50949p = relativeLayout;
        relativeLayout.setOnClickListener(this);
        RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate2.findViewById(C8207R.id.add_my_attention);
        this.f50950q = relativeLayout2;
        relativeLayout2.setOnClickListener(this);
        RelativeLayout relativeLayout3 = (RelativeLayout) viewInflate2.findViewById(C8207R.id.add_attention_my);
        this.f50951r = relativeLayout3;
        relativeLayout3.setOnClickListener(this);
        RelativeLayout relativeLayout4 = (RelativeLayout) viewInflate2.findViewById(C8207R.id.add_group_member);
        this.f50942i = relativeLayout4;
        relativeLayout4.setOnClickListener(this);
        RelativeLayout relativeLayout5 = (RelativeLayout) viewInflate2.findViewById(C8207R.id.add_custom_group_member);
        this.f50943j = relativeLayout5;
        relativeLayout5.setOnClickListener(this);
        RelativeLayout relativeLayout6 = (RelativeLayout) viewInflate2.findViewById(C8207R.id.add_my_friend);
        this.f50945l = relativeLayout6;
        relativeLayout6.setOnClickListener(this);
        RelativeLayout relativeLayout7 = (RelativeLayout) viewInflate2.findViewById(C8207R.id.add_sys_group_member);
        this.f50944k = relativeLayout7;
        relativeLayout7.setOnClickListener(this);
        RelativeLayout relativeLayout8 = (RelativeLayout) viewInflate2.findViewById(C8207R.id.added_group);
        this.f50948o = relativeLayout8;
        relativeLayout8.setOnClickListener(this);
        RelativeLayout relativeLayout9 = (RelativeLayout) viewInflate2.findViewById(C8207R.id.added_group_chatting);
        this.f50946m = relativeLayout9;
        relativeLayout9.setOnClickListener(this);
        LinearLayout linearLayout = (LinearLayout) viewInflate2.findViewById(C8207R.id.hasMember);
        this.f50956w = linearLayout;
        linearLayout.setOnTouchListener(null);
        EditText editText = (EditText) viewInflate2.findViewById(C8207R.id.phone_or_email);
        this.f50957x = editText;
        editText.addTextChangedListener(new C14713d(this, viewOnClickListenerC14710a));
        TextView textView2 = (TextView) viewInflate2.findViewById(C8207R.id.tv_add);
        this.f50958y = textView2;
        textView2.setOnClickListener(this);
        viewInflate2.findViewById(C8207R.id.llAddByEmailOrPhoneContainer).setVisibility(8);
        this.f50955v.addHeaderView(this.f50930F);
        m56711v5();
        this.f50955v.addHeaderView(this.f50933I);
        this.f50955v.addHeaderView(viewInflate2);
        C15841a c15841a = new C15841a(this, new ArrayList());
        this.f50959z = c15841a;
        c15841a.m61085b(new C14711b());
        this.f50955v.setAdapter((BaseAdapter) this.f50959z);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: n5 */
    public final void m56709n5(String kw2) {
        if (TextUtils.isEmpty(kw2)) {
            return;
        }
        String str = "";
        if (!Pattern.matches("^(1[3|4|5|7|8])[\\d]{9}$", kw2) && !Pattern.matches("^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$", kw2)) {
            if (kw2.length() == 0) {
                C6518a.m23605j(this.f50934a, C8207R.string.message_create_group_name_null).m23623s();
                return;
            }
            if (Pattern.matches("^[0-9]+$", kw2)) {
                int length = kw2.length();
                if (length < 11) {
                    str = String.format(this.f50934a.getResources().getString(C8207R.string.message_create_group_phone_less), Integer.valueOf(length));
                } else if (length > 11) {
                    str = String.format(this.f50934a.getResources().getString(C8207R.string.message_create_group_phone_more), Integer.valueOf(length));
                } else if (length == 11) {
                    str = "亲，这个手机号不存在哦╯﹏╰";
                }
                C6518a.m23606k(this.f50934a, str).m23623s();
                return;
            }
            C6518a.m23605j(this.f50934a, C8207R.string.message_create_group_email_error).m23623s();
            return;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setName("");
        contactPersonInfo.setUid("-1");
        if (Pattern.matches("^(1[3|4|5|7|8])[\\d]{9}$", kw2)) {
            contactPersonInfo.setType(2);
            contactPersonInfo.setPhone(kw2);
        } else {
            contactPersonInfo.setType(3);
            contactPersonInfo.setEmail(kw2);
        }
        this.f50926B.add(contactPersonInfo);
        m56708j5();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList<ContactPersonInfo> parcelableArrayListExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 6) {
            if (resultCode == -1) {
                setResult(-1);
                finish();
                return;
            }
            return;
        }
        if (resultCode == -1 && data != null) {
            if (requestCode == 5) {
                parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra == null) {
                    parcelableArrayListExtra = C38006a.m156580b(true);
                }
            } else if (requestCode == 8) {
                parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra == null) {
                    parcelableArrayListExtra = C38006a.m156580b(true);
                }
            } else if (requestCode == 7) {
                parcelableArrayListExtra = C8766q.m33719a(data.getExtras());
            } else if (requestCode == 2) {
                parcelableArrayListExtra = C38006a.m156580b(true);
                ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
                String stringExtra = data.getStringExtra("kw");
                if ((parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) && (parcelableArrayListExtra2 == null || parcelableArrayListExtra2.isEmpty())) {
                    m56709n5(stringExtra);
                    return;
                }
            } else {
                parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedDeptItems");
                String stringExtra2 = data.getStringExtra("kw");
                if ((parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) && (parcelableArrayListExtra3 == null || parcelableArrayListExtra3.isEmpty())) {
                    m56709n5(stringExtra2);
                    return;
                }
            }
            this.f50925A.setPersonList(parcelableArrayListExtra, 11);
            if (parcelableArrayListExtra != null && parcelableArrayListExtra.isEmpty()) {
                this.f50933I.f93338a.setVisibility(8);
            } else {
                this.f50933I.f93338a.setVisibility(0);
            }
            this.f50932H.notifyDataSetChanged();
            m56703l5();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnRight) {
            if (this.f50928D == 2) {
                m56705t5(this.f50925A.getPersonList(11), null, 0);
            }
        } else if (id2 == C8207R.id.add_group_member) {
            m56706u5();
            Bundle bundle = new Bundle();
            Intent intent = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
            bundle.putString("from", "addGroupMember");
            bundle.putParcelableArrayList("selectedItems", this.f50925A.list_person);
            bundle.putParcelableArrayList("selectedDeptItems", this.f50925A.getDepartmentList(true));
            bundle.putBoolean("selUserInDept", false);
            bundle.putBoolean("onlyChoicePerson", true);
            intent.putExtras(bundle);
            startActivityForResult(intent, 5);
            overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
            MobclickAgent.onEvent(this, "getIntoContacts");
        } else if (id2 == C8207R.id.add_custom_group_member) {
            m56706u5();
            Bundle bundle2 = new Bundle();
            Intent intent2 = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
            bundle2.putString("from", "addGroupMember");
            bundle2.putInt(C10883e.f36847c, C10883e.f36889x);
            bundle2.putParcelableArrayList("selectedItems", this.f50925A.getPersonList(9));
            bundle2.putParcelableArrayList("selectedDeptItems", this.f50925A.getDepartmentList(false));
            bundle2.putBoolean("selUserInDept", false);
            intent2.putExtras(bundle2);
            startActivityForResult(intent2, 2);
            overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
            MobclickAgent.onEvent(this, "getIntoContacts");
        } else if (id2 != C8207R.id.add_my_friend) {
            if (id2 == C8207R.id.add_sys_group_member) {
                m56706u5();
                Bundle bundle3 = new Bundle();
                Intent intent3 = new Intent(this, (Class<?>) SystemContactsActivity.class);
                bundle3.putString("from", "addGroupMember");
                bundle3.putParcelableArrayList("selectedItems", this.f50925A.list_person);
                bundle3.putBoolean("choiceModel", true);
                intent3.putExtras(bundle3);
                startActivityForResult(intent3, 3);
                overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
            } else if (id2 == C8207R.id.added_PersonGroup_member) {
                m56706u5();
                Intent intent4 = new Intent(this, (Class<?>) PersonGroupFragment.class);
                Bundle bundle4 = new Bundle();
                bundle4.putParcelableArrayList("selectedItems", this.f50925A.getPersonList(13));
                bundle4.putBoolean("isAddMember", true);
                intent4.putExtra("showSearchHeader", true);
                bundle4.putInt(C10883e.f36843a, C10883e.f36853f);
                intent4.putExtras(bundle4);
                C37442g.m153805c(this, intent4, 5);
                overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
            } else if (id2 == C8207R.id.add_my_attention) {
                m56706u5();
                Intent intent5 = new Intent(this, (Class<?>) MyAttentionMember2OneFragment.class);
                Bundle bundle5 = new Bundle();
                bundle5.putBoolean("choiceModel", true);
                bundle5.putInt(C10883e.f36843a, C10883e.f36853f);
                bundle5.putParcelableArrayList("selectedItems", this.f50925A.getPersonList(14));
                bundle5.putInt("isfollower", 1);
                intent5.putExtras(bundle5);
                C37442g.m153805c(this, intent5, 8);
                overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
            } else if (id2 == C8207R.id.add_attention_my) {
                m56706u5();
                Intent intent6 = new Intent(this, (Class<?>) AttentionMemberFragment.class);
                Bundle bundle6 = new Bundle();
                bundle6.putBoolean("choiceModel", true);
                bundle6.putInt(C10883e.f36843a, C10883e.f36853f);
                bundle6.putParcelableArrayList("selectedItems", this.f50925A.getPersonList(15));
                bundle6.putInt("isfollower", 0);
                intent6.putExtras(bundle6);
                C37442g.m153805c(this, intent6, 5);
                overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
            } else if (id2 == C8207R.id.btnLeft) {
                onBackPressed();
            } else if (id2 == C8207R.id.tv_add) {
                String strTrim = this.f50957x.getText().toString().trim();
                String str = "";
                if (this.f50927C) {
                    m56706u5();
                    ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                    contactPersonInfo.setName("");
                    contactPersonInfo.setUid("-1");
                    if (Pattern.matches("^(1[3|4|5|7|8])[\\d]{9}$", strTrim)) {
                        contactPersonInfo.setType(2);
                        contactPersonInfo.setPhone(strTrim);
                    } else {
                        contactPersonInfo.setType(3);
                        contactPersonInfo.setEmail(strTrim);
                    }
                    this.f50926B.add(contactPersonInfo);
                    m56708j5();
                } else if (strTrim.length() == 0) {
                    C6518a.m23605j(this.f50934a, C8207R.string.message_create_group_name_null).m23623s();
                } else if (Pattern.matches("^[0-9]+$", strTrim)) {
                    int length = strTrim.length();
                    if (length < 11) {
                        str = String.format(this.f50934a.getResources().getString(C8207R.string.message_create_group_phone_less), Integer.valueOf(length));
                    } else if (length > 11) {
                        str = String.format(this.f50934a.getResources().getString(C8207R.string.message_create_group_phone_more), Integer.valueOf(length));
                    } else if (length == 11) {
                        str = "亲，这个手机号不存在哦╯﹏╰";
                    }
                    C6518a.m23606k(this.f50934a, str).m23623s();
                } else {
                    C6518a.m23605j(this.f50934a, C8207R.string.message_create_group_email_error).m23623s();
                }
            } else if (id2 == C8207R.id.added_group) {
                m56704s5();
            } else if (id2 == C8207R.id.added_group_chatting) {
                m56702i5();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.creat_group_activity);
        this.f50931G = getLoaderManager();
        this.f50934a = this;
        Intent intent = getIntent();
        Bundle bundleExtra = intent.getBundleExtra("args");
        if (bundleExtra != null) {
            this.f50929E = (Group) bundleExtra.get(CreateTopicActivityNew.f51311b1);
            this.f50928D = bundleExtra.getInt("from");
        }
        this.f50941h = intent.getStringExtra("name");
        this.f50953t = intent.getIntExtra("groupType", 1);
        this.f50954u = intent.getStringExtra("groupAvterPath");
        initView();
        m56713y5();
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

    @NonNull
    /* renamed from: q5 */
    public final HashMap<String, String> m56710q5() {
        String uid = AccountManager.m97946E().m97969F().getUid();
        HashMap<String, String> map = new HashMap<>();
        if (!TextUtils.isEmpty(this.f50929E.getBbsid())) {
            map.put("bbsid", this.f50929E.getBbsid());
        } else {
            map.put("circleId", this.f50929E.getId());
        }
        map.put("uid", uid);
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        sb3.append("[");
        Iterator<ContactPersonInfo> it = this.f50926B.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (next.getType() != 0 && next.getType() != 9 && next.getType() != 12) {
                if (next.getType() == 1) {
                    sb4.append(next.getDept() + ",");
                } else if (next.getType() == 3) {
                    sb3.append("{\"data\":\"" + next.getEmail() + "\",\"name\":\"" + next.getName() + "\"},");
                } else if (next.getPhone() != null) {
                    sb3.append("{\"data\":\"" + next.getPhone() + "\",\"name\":\"" + next.getName() + "\"},");
                } else {
                    sb3.append("{\"data\":\"" + next.getEmail() + "\",\"name\":\"" + next.getName() + "\"},");
                }
            } else {
                sb2.append(next.getUid() + ",");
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
        return map;
    }
}
