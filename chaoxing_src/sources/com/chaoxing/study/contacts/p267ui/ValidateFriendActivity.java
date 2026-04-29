package com.chaoxing.study.contacts.p267ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.widget.DialogC23402c;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.widget.MaxHeightListView;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ValidateFriendActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: q */
    public static Executor f92749q = C10881c.m41487g();

    /* renamed from: a */
    public View f92750a;

    /* renamed from: b */
    public View f92751b;

    /* renamed from: c */
    public EditText f92752c;

    /* renamed from: d */
    public Button f92753d;

    /* renamed from: e */
    public TextView f92754e;

    /* renamed from: f */
    public Button f92755f;

    /* renamed from: g */
    public String f92756g;

    /* renamed from: h */
    public String f92757h;

    /* renamed from: j */
    public List<PersonGroup> f92759j;

    /* renamed from: k */
    public LayoutInflater f92760k;

    /* renamed from: l */
    public C24459h f92761l;

    /* renamed from: i */
    public boolean f92758i = false;

    /* renamed from: m */
    public int f92762m = 0;

    /* renamed from: n */
    public List<String> f92763n = new ArrayList();

    /* renamed from: o */
    public int f92764o = 0;

    /* renamed from: p */
    public int f92765p = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$a */
    public class C24452a extends C26058b {
        public C24452a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ValidateFriendActivity.this.f92759j = C24207u.m98747O();
            ValidateFriendActivity.this.f92761l.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$b */
    public class ViewOnClickListenerC24453b implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$b$a */
        public class a implements InterfaceC26057a {
            public a() {
            }

            @Override // com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                ValidateFriendActivity.this.f92751b.setVisibility(8);
                if (obj == null) {
                    return;
                }
                TData tData = (TData) obj;
                if (tData.getResult() != 1) {
                    String errorMsg = tData.getErrorMsg();
                    if (C26117w.m106865q(errorMsg)) {
                        errorMsg = "抱歉，创建分组失败~~(>_<)~~，请稍后再试";
                    }
                    C6518a.m23606k(ValidateFriendActivity.this, errorMsg).m23623s();
                    return;
                }
                PersonGroup personGroup = (PersonGroup) tData.getData();
                if (personGroup != null) {
                    ValidateFriendActivity.this.f92759j.add(personGroup);
                    Collections.reverse(ValidateFriendActivity.this.f92759j);
                    ValidateFriendActivity.this.f92761l.notifyDataSetChanged();
                }
            }

            @Override // com.fanzhou.task.InterfaceC26057a
            public void onPreExecute() {
                ValidateFriendActivity.this.f92751b.setVisibility(0);
            }

            @Override // com.fanzhou.task.InterfaceC26057a
            public void onUpdateProgress(Object obj) {
            }
        }

        public ViewOnClickListenerC24453b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C24207u.m98746M(ValidateFriendActivity.this).m98781G0(new a());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$c */
    public class DialogInterfaceOnClickListenerC24454c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24454c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            String string;
            ValidateFriendActivity.this.f92762m = 1;
            if (ValidateFriendActivity.this.f92763n == null || ValidateFriendActivity.this.f92763n.isEmpty()) {
                string = "";
            } else {
                StringBuilder sb2 = new StringBuilder();
                for (int i11 = 0; i11 < ValidateFriendActivity.this.f92763n.size(); i11++) {
                    sb2.append((String) ValidateFriendActivity.this.f92763n.get(i11));
                    sb2.append(",");
                }
                string = sb2.toString();
            }
            ValidateFriendActivity.this.m100028x5(string);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$d */
    public class DialogInterfaceOnDismissListenerC24455d implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC24455d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (ValidateFriendActivity.this.f92762m == 0) {
                ValidateFriendActivity.this.finish();
                ValidateFriendActivity.this.overridePendingTransition(0, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$e */
    public class C24456e implements InterfaceC26057a {
        public C24456e() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) throws Resources.NotFoundException {
            ValidateFriendActivity.this.f92762m = 0;
            ValidateFriendActivity.this.f92751b.setVisibility(8);
            if (obj == null) {
                return;
            }
            TDataList tDataList = (TDataList) obj;
            if (tDataList.getResult() == 1) {
                String msg = tDataList.getMsg();
                if (TextUtils.isEmpty(msg)) {
                    msg = "关注成功";
                }
                C6518a.m23606k(ValidateFriendActivity.this, "" + msg).m23623s();
                ValidateFriendActivity.this.setResult(-1);
            } else {
                String errorMsg = tDataList.getErrorMsg();
                if (TextUtils.isEmpty(errorMsg)) {
                    errorMsg = ValidateFriendActivity.this.getResources().getString(C24133R.string.message_unknown_error);
                }
                C6518a.m23606k(ValidateFriendActivity.this, errorMsg).m23623s();
            }
            ValidateFriendActivity.this.finish();
            ValidateFriendActivity.this.overridePendingTransition(0, 0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ValidateFriendActivity.this.f92751b.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$f */
    public class DialogInterfaceOnClickListenerC24457f implements DialogInterface.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$f$a */
        public class a implements InterfaceC26057a {
            public a() {
            }

            @Override // com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) throws Resources.NotFoundException {
                ValidateFriendActivity.this.f92762m = 0;
                ValidateFriendActivity.this.f92751b.setVisibility(8);
                if (obj == null) {
                    return;
                }
                TData tData = (TData) obj;
                if (tData.getResult() == 1) {
                    String msg = tData.getMsg();
                    if (TextUtils.isEmpty(msg)) {
                        msg = "取消关注成功";
                    }
                    C6518a.m23606k(ValidateFriendActivity.this, "" + msg).m23623s();
                    ValidateFriendActivity.this.setResult(-1);
                } else {
                    String errorMsg = tData.getErrorMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = ValidateFriendActivity.this.getResources().getString(C24133R.string.message_unknown_error);
                    }
                    C6518a.m23606k(ValidateFriendActivity.this, errorMsg).m23623s();
                }
                ValidateFriendActivity.this.finish();
                ValidateFriendActivity.this.overridePendingTransition(0, 0);
            }

            @Override // com.fanzhou.task.InterfaceC26057a
            public void onPreExecute() {
                ValidateFriendActivity.this.f92751b.setVisibility(0);
            }

            @Override // com.fanzhou.task.InterfaceC26057a
            public void onUpdateProgress(Object obj) {
            }
        }

        public DialogInterfaceOnClickListenerC24457f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ValidateFriendActivity.this.f92762m = 1;
            C24207u.m98746M(ValidateFriendActivity.this).m98778F(ValidateFriendActivity.this.f92756g, ValidateFriendActivity.this.f92757h, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$g */
    public class DialogInterfaceOnDismissListenerC24458g implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC24458g() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (ValidateFriendActivity.this.f92762m == 0) {
                ValidateFriendActivity.this.setResult(0);
                ValidateFriendActivity.this.finish();
                ValidateFriendActivity.this.overridePendingTransition(0, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$h */
    public class C24459h extends BaseAdapter {

        /* renamed from: a */
        public LayoutInflater f92775a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$h$a */
        public class a implements CompoundButton.OnCheckedChangeListener {

            /* renamed from: a */
            public final /* synthetic */ PersonGroup f92777a;

            public a(final PersonGroup val$mPersonGroup) {
                this.f92777a = val$mPersonGroup;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (!isChecked) {
                    ValidateFriendActivity.this.f92765p = -1;
                    ValidateFriendActivity.this.f92764o = this.f92777a.getId();
                    ValidateFriendActivity.this.f92763n.remove(ValidateFriendActivity.this.f92764o + "");
                    return;
                }
                if (ValidateFriendActivity.this.f92765p != -1) {
                    ValidateFriendActivity validateFriendActivity = ValidateFriendActivity.this;
                    CheckBox checkBox = (CheckBox) validateFriendActivity.findViewById(validateFriendActivity.f92765p);
                    if (checkBox != null) {
                        checkBox.setChecked(false);
                    }
                }
                ValidateFriendActivity.this.f92764o = this.f92777a.getId();
                ValidateFriendActivity.this.f92765p = buttonView.getId();
                ValidateFriendActivity.this.f92763n.add(ValidateFriendActivity.this.f92764o + "");
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$h$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ c f92779a;

            public b(final c val$mViewHolder) {
                this.f92779a = val$mViewHolder;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                this.f92779a.f92783c.toggle();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.ui.ValidateFriendActivity$h$c */
        public class c {

            /* renamed from: a */
            public RelativeLayout f92781a;

            /* renamed from: b */
            public TextView f92782b;

            /* renamed from: c */
            public CheckBox f92783c;

            public c(View contentView) {
                this.f92781a = (RelativeLayout) contentView.findViewById(C25727R.id.rl_content_layout);
                this.f92782b = (TextView) contentView.findViewById(C25727R.id.tv_left_name);
                this.f92783c = (CheckBox) contentView.findViewById(C25727R.id.cb_check_select);
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        public C24459h(Context mContext) {
            this.f92775a = LayoutInflater.from(mContext);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ValidateFriendActivity.this.f92759j.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i11) {
            return ValidateFriendActivity.this.f92759j.get(i11);
        }

        @Override // android.widget.Adapter
        public View getView(final int i11, View contentView, ViewGroup viewGroup) {
            c cVar;
            if (contentView == null) {
                contentView = this.f92775a.inflate(C25727R.layout.dialog_grouping_items, (ViewGroup) null);
                cVar = new c(contentView);
                contentView.setTag(cVar);
            } else {
                cVar = (c) contentView.getTag();
            }
            PersonGroup personGroup = (PersonGroup) getItem(i11);
            cVar.f92782b.setText("" + personGroup.getName());
            cVar.f92783c.setId(i11);
            cVar.f92783c.setOnCheckedChangeListener(new a(personGroup));
            if (i11 == ValidateFriendActivity.this.f92765p) {
                cVar.f92783c.setChecked(true);
            } else {
                cVar.f92783c.setChecked(false);
            }
            cVar.f92781a.setOnClickListener(new b(cVar));
            return contentView;
        }
    }

    private void initView() {
        this.f92750a = findViewById(C24133R.id.vg_validate);
        View viewFindViewById = findViewById(C24133R.id.pbWait);
        this.f92751b = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f92752c = (EditText) findViewById(C24133R.id.et_msg);
        this.f92753d = (Button) findViewById(C24133R.id.btnLeft);
        this.f92755f = (Button) findViewById(C24133R.id.btnRight);
        this.f92754e = (TextView) findViewById(C24133R.id.tvTitle);
        this.f92753d.setVisibility(0);
        this.f92755f.setVisibility(0);
    }

    /* renamed from: n5 */
    public static void m100021n5(Activity mActivity, int requestCode, String account, String name, boolean remove) {
        Intent intent = new Intent(mActivity, (Class<?>) ValidateFriendActivity.class);
        intent.putExtra("account", account);
        intent.putExtra("name", name);
        intent.putExtra("removeFriend", remove);
        mActivity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: q5 */
    public static void m100022q5(Activity mActivity, int requestCode, String uid, boolean remove) {
        Intent intent = new Intent(mActivity, (Class<?>) ValidateFriendActivity.class);
        intent.putExtra("friendid", uid);
        intent.putExtra("removeFriend", remove);
        mActivity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: s5 */
    public static void m100023s5(Activity mActivity, int requestCode, String puid, boolean remove) {
        Intent intent = new Intent(mActivity, (Class<?>) ValidateFriendActivity.class);
        intent.putExtra("friendPid", puid);
        intent.putExtra("removeFriend", remove);
        mActivity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: t5 */
    public static void m100024t5(Activity mActivity, int requestCode, String uid, String puid, boolean remove) {
        Intent intent = new Intent(mActivity, (Class<?>) ValidateFriendActivity.class);
        intent.putExtra("friendid", uid);
        intent.putExtra("friendPid", puid);
        intent.putExtra("removeFriend", remove);
        mActivity.startActivityForResult(intent, requestCode);
        mActivity.overridePendingTransition(0, 0);
    }

    /* renamed from: u5 */
    public static void m100025u5(Fragment fragment, int requestCode, String uid, String puid, boolean remove) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) ValidateFriendActivity.class);
        intent.putExtra("friendid", uid);
        intent.putExtra("friendPid", puid);
        intent.putExtra("removeFriend", remove);
        fragment.startActivityForResult(intent, requestCode);
        fragment.getActivity().overridePendingTransition(0, 0);
    }

    /* renamed from: w5 */
    public final void m100027w5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C24133R.string.comment_remove_follow));
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.m24864I(getString(C25727R.string.cancel), null);
        customerDialog.m24869N(getString(C24133R.string.pcenter_contents_sure), new DialogInterfaceOnClickListenerC24457f());
        customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC24458g());
        customerDialog.getWindow().setFlags(67108864, 67108864);
        customerDialog.getWindow().setFlags(134217728, 134217728);
        customerDialog.show();
    }

    private void initData() {
        Intent intent = getIntent();
        this.f92756g = intent.getStringExtra("friendid");
        this.f92757h = intent.getStringExtra("friendPid");
        this.f92758i = intent.getBooleanExtra("removeFriend", false);
        this.f92754e.setText(getString(C24133R.string.pcenter_message_addfirend_FriendVerification));
        this.f92755f.setText(getString(C24133R.string.button_send));
        this.f92753d.setOnClickListener(this);
        this.f92755f.setOnClickListener(this);
        this.f92751b.setVisibility(8);
    }

    private void setSystemUI() {
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.getDecorView().setSystemUiVisibility(1808);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f92753d) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setSystemUI();
        setContentView(C24133R.layout.activity_validate_friend);
        initView();
        initData();
        if (!this.f92758i) {
            m100028x5("");
        } else {
            m100027w5();
        }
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

    /* renamed from: v5 */
    public final void m100026v5() {
        List<PersonGroup> listM98747O = C24207u.m98747O();
        this.f92759j = listM98747O;
        if (listM98747O.isEmpty()) {
            C24207u.m98746M(this).m98833s0(new C24452a());
        }
        LayoutInflater layoutInflater = (LayoutInflater) getSystemService("layout_inflater");
        this.f92760k = layoutInflater;
        View viewInflate = layoutInflater.inflate(C24133R.layout.dialog_selsect_checkfz, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C24133R.id.tv_new_fz);
        MaxHeightListView maxHeightListView = (MaxHeightListView) viewInflate.findViewById(C24133R.id.lv_select_lview);
        maxHeightListView.setMaxHeight((int) C6514d.m23592a(this, 160.0f));
        textView.setOnClickListener(new ViewOnClickListenerC24453b());
        DialogC23402c dialogC23402c = new DialogC23402c(this);
        dialogC23402c.setCanceledOnTouchOutside(true);
        dialogC23402c.m93861h(viewInflate);
        List<String> list = this.f92763n;
        if (list != null && list.size() > 0) {
            this.f92763n.clear();
        }
        C24459h c24459h = new C24459h(this);
        this.f92761l = c24459h;
        maxHeightListView.setAdapter((ListAdapter) c24459h);
        dialogC23402c.m93860E(getResources().getString(C24133R.string.pcenter_contents_sure), new DialogInterfaceOnClickListenerC24454c()).m93879z(getResources().getString(C24133R.string.btn_no), null);
        dialogC23402c.setOnDismissListener(new DialogInterfaceOnDismissListenerC24455d());
        dialogC23402c.show();
    }

    /* renamed from: x5 */
    public final void m100028x5(String ids) {
        C24207u.m98746M(this).m98768A(this.f92756g, this.f92757h, ids, new C24456e());
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public void setStatusBarColor() {
    }
}
