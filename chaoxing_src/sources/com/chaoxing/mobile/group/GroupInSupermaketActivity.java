package com.chaoxing.mobile.group;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.branch.C14122s;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.GroupFolderEditorActivity;
import com.chaoxing.mobile.group.branch.GroupId;
import com.chaoxing.mobile.group.branch.GroupListFragment;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.p230ui.ContainerFragmentActivity;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupActivity;
import com.chaoxing.mobile.group.p230ui.GroupCategoryFragment;
import com.chaoxing.mobile.group.p230ui.NoScrollViewPager;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppGroupSupermaketFragment;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.C26167c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupInSupermaketActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: l */
    public static final int f46484l = 0;

    /* renamed from: m */
    public static final int f46485m = 1;

    /* renamed from: a */
    public RadioGroup f46486a;

    /* renamed from: b */
    public RadioButton f46487b;

    /* renamed from: c */
    public RadioButton f46488c;

    /* renamed from: d */
    public NoScrollViewPager f46489d;

    /* renamed from: e */
    public GroupListFragment f46490e;

    /* renamed from: f */
    public WebAppViewerFragment f46491f;

    /* renamed from: g */
    public List<Fragment> f46492g = new ArrayList();

    /* renamed from: h */
    public WebViewerParams f46493h;

    /* renamed from: i */
    public Button f46494i;

    /* renamed from: j */
    public Button f46495j;

    /* renamed from: k */
    public Group f46496k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupInSupermaketActivity$a */
    public class C13522a implements RadioGroup.OnCheckedChangeListener {
        public C13522a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) throws Resources.NotFoundException {
            if (group.getCheckedRadioButtonId() == C8207R.id.rbtnLeft) {
                GroupInSupermaketActivity.this.f46489d.setCurrentItem(0, false);
                GroupInSupermaketActivity.this.f46495j.setVisibility(0);
                GroupManager.m53092I(GroupInSupermaketActivity.this).m53149p0(GroupInSupermaketActivity.this);
            } else {
                GroupInSupermaketActivity.this.f46489d.setCurrentItem(1, false);
                GroupInSupermaketActivity.this.f46495j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupInSupermaketActivity$b */
    public class C13523b implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f46498a;

        public C13523b(final C26167c val$pwMenu) {
            this.f46498a = val$pwMenu;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) {
            this.f46498a.m107252f();
            if (C26117w.m106852d(item, GroupInSupermaketActivity.this.getString(C8207R.string.menu_group_list_new_folder))) {
                GroupInSupermaketActivity.this.startActivityForResult(GroupFolderEditorActivity.m52717j5(GroupInSupermaketActivity.this, null), 1);
            } else if (C26117w.m106852d(item, GroupInSupermaketActivity.this.getString(C8207R.string.menu_group_list_new_group))) {
                GroupInSupermaketActivity.this.m52104f5();
            } else if (C26117w.m106852d(item, GroupInSupermaketActivity.this.getString(C8207R.string.menu_group_list_join))) {
                GroupInSupermaketActivity.this.m52106g5();
            } else if (C26117w.m106852d(item, GroupInSupermaketActivity.this.getString(C8207R.string.menu_group_list_edit))) {
                GroupInSupermaketActivity.this.m52102c5(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupInSupermaketActivity$c */
    public class C13524c extends FragmentPagerAdapter {
        public C13524c(FragmentManager fm2) {
            super(fm2);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return GroupInSupermaketActivity.this.f46492g.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            return (Fragment) GroupInSupermaketActivity.this.f46492g.get(position);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        if (requestCode != 0) {
            if (requestCode == 1 && resultCode == -1) {
                GroupManager.m53092I(this).m53128Y(this, GroupManager.LoadMode.REFRESH);
                return;
            }
            return;
        }
        if (resultCode != -1 || data == null || (bundleExtra = data.getBundleExtra("result")) == null || !bundleExtra.getBoolean("changed")) {
            return;
        }
        GroupManager.m53092I(this).m53128Y(this, GroupManager.LoadMode.REFRESH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c5 */
    public void m52102c5(int top2) {
        Group groupM53046Za = this.f46490e.m53046Za();
        this.f46496k = groupM53046Za;
        if (groupM53046Za == null) {
            return;
        }
        GroupId groupId = new GroupId();
        groupId.setId(this.f46496k.getId());
        groupId.setBbsId(this.f46496k.getBbsid());
        groupId.setIsFolder(this.f46496k.getIsFolder());
        groupId.setFolderId(this.f46496k.getFolderId());
        C14122s.m54259a(this, groupId, top2, 0);
    }

    /* renamed from: e5 */
    private void m52103e5() {
        this.f46486a.setOnCheckedChangeListener(new C13522a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m52104f5() {
        Intent intent = new Intent(this, (Class<?>) CreateNewGroupActivity.class);
        Group groupM53046Za = this.f46490e.m53046Za();
        this.f46496k = groupM53046Za;
        if (groupM53046Za == null) {
            return;
        }
        intent.putExtra(JoinGroupWithDialogHelper.f46537m, groupM53046Za == null ? "0" : groupM53046Za.getId());
        startActivity(intent);
    }

    /* renamed from: h5 */
    private void m52105h5(View v11) {
        ArrayList arrayList = new ArrayList();
        Group groupM53046Za = this.f46490e.m53046Za();
        this.f46496k = groupM53046Za;
        if (groupM53046Za == null || C14125v.m54288c(groupM53046Za) != 0) {
            arrayList.addAll(Arrays.asList(getResources().getStringArray(C8207R.array.menu_groupfolder_list)));
        } else {
            arrayList.addAll(Arrays.asList(getResources().getStringArray(C8207R.array.menu_group_list)));
        }
        if (!C39327a.f142995A) {
            arrayList.remove(getString(C8207R.string.menu_group_list_new_group));
        }
        C26167c c26167c = new C26167c();
        c26167c.m107249c(this, arrayList);
        c26167c.m107257k(v11, 53);
        c26167c.m107256j(new C13523b(c26167c));
    }

    private void initData() throws Resources.NotFoundException {
        Bundle bundle = new Bundle();
        bundle.putInt(GroupListFragment.f47190V0, GroupListFragment.ToolbarStyle.HIDE.ordinal());
        this.f46490e = GroupListFragment.m53005vb(bundle);
        this.f46493h.setIsOffline(2);
        this.f46493h.setLoadType(0);
        this.f46491f = WebAppGroupSupermaketFragment.m93438qa(this.f46493h);
        this.f46492g.add(this.f46490e);
        this.f46492g.add(this.f46491f);
        this.f46489d.setCurrentItem(1, false);
        this.f46495j.setVisibility(8);
        this.f46489d.setNoScroll(true);
        this.f46489d.setAdapter(new C13524c(getSupportFragmentManager()));
    }

    private void initView() {
        this.f46486a = (RadioGroup) findViewById(C8207R.id.rgContainer);
        this.f46487b = (RadioButton) findViewById(C8207R.id.rbtnLeft);
        this.f46488c = (RadioButton) findViewById(C8207R.id.rbtnRight);
        this.f46489d = (NoScrollViewPager) findViewById(C8207R.id.viewpager);
        this.f46494i = (Button) findViewById(C8207R.id.btnLeft);
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f46495j = button;
        button.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
        this.f46494i.setOnClickListener(this);
        this.f46495j.setOnClickListener(this);
        this.f46495j.setVisibility(0);
    }

    /* renamed from: g5 */
    public final void m52106g5() {
        GroupCate groupCate = new GroupCate();
        groupCate.setCateName("小组");
        groupCate.setIspublic(0);
        Intent intent = new Intent(this, (Class<?>) ContainerFragmentActivity.class);
        intent.putExtra("class", GroupCategoryFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putSerializable("cate", groupCate);
        bundle.putBoolean("isShowTopBar", true);
        intent.putExtra("data", bundle);
        startActivity(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f46489d.getCurrentItem() != 0) {
            super.onBackPressed();
            return;
        }
        GroupListFragment groupListFragment = this.f46490e;
        if (groupListFragment == null || groupListFragment.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            m52105h5(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.groupsupermaket_activity);
        WebViewerParams webViewerParams = (WebViewerParams) getIntent().getExtras().getParcelable("webViewerParams");
        this.f46493h = webViewerParams;
        if (webViewerParams == null) {
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        initView();
        initData();
        m52103e5();
        this.f46489d.setCurrentItem(1, false);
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
