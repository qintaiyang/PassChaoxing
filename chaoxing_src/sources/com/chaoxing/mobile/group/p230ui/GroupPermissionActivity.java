package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.GroupViewModel;
import com.chaoxing.mobile.group.p230ui.GroupManageActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.Hashtable;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;
import p1017vh.C40754q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupPermissionActivity extends BaseActivity2 {

    /* renamed from: u */
    public static final String f52142u = "GroupPermissionActivity";

    /* renamed from: c */
    public Group f52143c;

    /* renamed from: d */
    public GroupAuth f52144d;

    /* renamed from: e */
    public SwitchButton f52145e;

    /* renamed from: f */
    public SwitchButton f52146f;

    /* renamed from: g */
    public SwitchButton f52147g;

    /* renamed from: h */
    public SwitchButton f52148h;

    /* renamed from: i */
    public SwitchButton f52149i;

    /* renamed from: j */
    public SwitchButton f52150j;

    /* renamed from: k */
    public RelativeLayout f52151k;

    /* renamed from: l */
    public RelativeLayout f52152l;

    /* renamed from: m */
    public RelativeLayout f52153m;

    /* renamed from: n */
    public RelativeLayout f52154n;

    /* renamed from: o */
    public RelativeLayout f52155o;

    /* renamed from: p */
    public RelativeLayout f52156p;

    /* renamed from: q */
    public View f52157q;

    /* renamed from: r */
    public CToolbar f52158r;

    /* renamed from: s */
    public GroupViewModel f52159s;

    /* renamed from: t */
    public boolean f52160t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$a */
    public class C14940a implements TextView.OnEditorActionListener {
        public C14940a() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$b */
    public class C14941b implements CompoundButton.OnCheckedChangeListener {
        public C14941b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupPermissionActivity.this.m57909C5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$c */
    public class C14942c extends GroupManageActivity.MyUpdateCircleExtendObserver {
        public C14942c(String funName, View mViewLoading) {
            super(funName, mViewLoading);
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(GroupPermissionActivity.f52142u, "switchAdminBanDelectVisible onSuccess");
            GroupPermissionActivity.this.f52160t = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$d */
    public class C14943d implements TextView.OnEditorActionListener {
        public C14943d() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$e */
    public class C14944e implements CompoundButton.OnCheckedChangeListener {
        public C14944e() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupPermissionActivity.this.m57910E5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$f */
    public class C14945f extends GroupManageActivity.MyUpdateCircleExtendObserver {
        public C14945f(String funName, View mViewLoading) {
            super(funName, mViewLoading);
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(GroupPermissionActivity.f52142u, "switchAdminBanShareVisible onSuccess");
            GroupPermissionActivity.this.f52160t = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$g */
    public class C14946g extends GroupManageActivity.MyUpdateCircleExtendObserver {
        public C14946g(String funName, View mViewLoading) {
            super(funName, mViewLoading);
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(GroupPermissionActivity.f52142u, "switchAdminBanCommentsVisible onSuccess");
            GroupPermissionActivity.this.f52160t = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$h */
    public class C14947h extends GroupManageActivity.MyUpdateCircleExtendObserver {
        public C14947h(String funName, View mViewLoading) {
            super(funName, mViewLoading);
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(GroupPermissionActivity.f52142u, "swicthUpdateCircleExtend onSuccess");
            GroupPermissionActivity.this.f52160t = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$i */
    public class C14948i extends GroupManageActivity.MyUpdateCircleExtendObserver {
        public C14948i(String funName, View mViewLoading) {
            super(funName, mViewLoading);
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            int i11;
            C6335d.m22919d().m23008u().mo22909i(GroupPermissionActivity.f52142u, "setTopicStatisticsCheck onSuccess");
            EventBus eventBus = EventBus.getDefault();
            if (GroupPermissionActivity.this.f52143c.getTopicNeedCheck() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            eventBus.post(new C40754q(i11));
            GroupPermissionActivity.this.f52160t = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$j */
    public class C14949j implements TextView.OnEditorActionListener {
        public C14949j() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$k */
    public class C14950k implements CompoundButton.OnCheckedChangeListener {
        public C14950k() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupPermissionActivity.this.m57919x5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$l */
    public class C14951l implements TextView.OnEditorActionListener {
        public C14951l() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$m */
    public class C14952m implements CompoundButton.OnCheckedChangeListener {
        public C14952m() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupPermissionActivity.this.m57908A5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$n */
    public class C14953n implements TextView.OnEditorActionListener {
        public C14953n() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$o */
    public class C14954o implements CompoundButton.OnCheckedChangeListener {
        public C14954o() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupPermissionActivity.this.m57920z5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$p */
    public class C14955p implements TextView.OnEditorActionListener {
        public C14955p() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$q */
    public class C14956q implements CompoundButton.OnCheckedChangeListener {
        public C14956q() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupPermissionActivity.this.m57911F5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupPermissionActivity$r */
    public class C14957r extends GroupManageActivity.MyUpdateCircleExtendObserver {
        public C14957r(String funName, View mViewLoading) {
            super(funName, mViewLoading);
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(GroupPermissionActivity.f52142u, "switchAdminBanVisible onSuccess");
            GroupPermissionActivity.this.f52160t = true;
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m57897a5(GroupPermissionActivity groupPermissionActivity, CToolbar cToolbar, View view) {
        if (view == groupPermissionActivity.f52158r.getLeftAction()) {
            groupPermissionActivity.m57912n5();
            groupPermissionActivity.finish();
        }
    }

    /* renamed from: l5 */
    private Map m57906l5() {
        Hashtable hashtable = new Hashtable();
        Group group = this.f52143c;
        if (group != null) {
            if (C26117w.m106867s(group.getBbsid())) {
                hashtable.put("circleId", this.f52143c.getId());
            } else {
                hashtable.put("bbsid", this.f52143c.getBbsid());
            }
            hashtable.put("puid", AccountManager.m97946E().m97969F().getPuid());
        }
        return hashtable;
    }

    /* renamed from: n5 */
    public final void m57912n5() {
        if (this.f52160t) {
            new Intent().putExtra(CreateTopicActivityNew.f51311b1, this.f52143c);
            setResult(-1);
        }
    }

    /* renamed from: q5 */
    public final void m57913q5() {
        this.f52156p.setOnClickListener(null);
        this.f52147g.setOnCheckedChangeListener(null);
        if (this.f52144d.getShowOnlyManagerReplySet() == 0) {
            this.f52156p.setVisibility(8);
            return;
        }
        if (this.f52143c.getOnlyManagerReply() == 0) {
            this.f52147g.setChecked(false);
        } else {
            this.f52147g.setChecked(true);
        }
        this.f52147g.setOnEditorActionListener(new C14951l());
        this.f52147g.setOnCheckedChangeListener(new C14952m());
        this.f52156p.setVisibility(0);
    }

    /* renamed from: s5 */
    public final void m57914s5() {
        this.f52146f.setOnCheckedChangeListener(null);
        if (this.f52144d.getShowOnlyMgrDeleteTopicSet() == 0) {
            this.f52155o.setVisibility(8);
            return;
        }
        if (this.f52143c.getOnlyMgrDeleteTopic() == 0) {
            this.f52146f.setChecked(false);
        } else {
            this.f52146f.setChecked(true);
        }
        this.f52146f.setOnEditorActionListener(new C14940a());
        this.f52146f.setOnCheckedChangeListener(new C14941b());
        this.f52155o.setVisibility(0);
    }

    /* renamed from: t5 */
    public final void m57915t5() {
        this.f52149i.setOnCheckedChangeListener(null);
        if (this.f52144d.getShowOnlyMgrShareTopicSet() == 0) {
            this.f52153m.setVisibility(8);
            return;
        }
        if (this.f52143c.getOnlyMgrShareTopic() == 0) {
            this.f52149i.setChecked(false);
        } else {
            this.f52149i.setChecked(true);
        }
        this.f52149i.setOnEditorActionListener(new C14943d());
        this.f52149i.setOnCheckedChangeListener(new C14944e());
        this.f52153m.setVisibility(0);
    }

    /* renamed from: u5 */
    public final void m57916u5() {
        this.f52145e.setOnCheckedChangeListener(null);
        if (this.f52144d.getShowLockAddSet() == 0) {
            this.f52154n.setVisibility(8);
            return;
        }
        if (this.f52143c.getLockAdd() == 0) {
            this.f52145e.setChecked(false);
        } else {
            this.f52145e.setChecked(true);
        }
        this.f52145e.setOnEditorActionListener(new C14955p());
        this.f52145e.setOnCheckedChangeListener(new C14956q());
        this.f52154n.setVisibility(0);
    }

    /* renamed from: v5 */
    public final void m57917v5() {
        this.f52150j.setOnCheckedChangeListener(null);
        this.f52151k.setOnClickListener(null);
        if (this.f52144d.getMemberShowRankSet() == 0) {
            this.f52151k.setVisibility(8);
            return;
        }
        this.f52150j.setChecked(this.f52143c.getMemberShowRank() == 0);
        this.f52150j.setOnEditorActionListener(new C14949j());
        this.f52150j.setOnCheckedChangeListener(new C14950k());
        this.f52151k.setVisibility(0);
    }

    /* renamed from: w5 */
    public final void m57918w5() {
        this.f52152l.setOnClickListener(null);
        this.f52148h.setOnCheckedChangeListener(null);
        GroupAuth groupAuth = this.f52144d;
        if (groupAuth != null && groupAuth.getOnlyMgrScoreSet() == 0) {
            this.f52152l.setVisibility(8);
            return;
        }
        if (this.f52143c.getOnlyMgrScore() == 0) {
            this.f52148h.setChecked(false);
        } else {
            this.f52148h.setChecked(true);
        }
        this.f52148h.setOnEditorActionListener(new C14953n());
        this.f52148h.setOnCheckedChangeListener(new C14954o());
        this.f52152l.setVisibility(0);
    }

    private void initData() {
        Intent intent = getIntent();
        if (intent != null) {
            Group group = (Group) intent.getParcelableExtra("group");
            this.f52143c = group;
            GroupAuth groupAuth = group.getGroupAuth();
            this.f52144d = groupAuth;
            if (groupAuth == null) {
                this.f52144d = new GroupAuth();
            }
        }
        this.f52158r.setTitle(getString(C8207R.string.pcenter_groupsetting_permission_set));
        this.f52158r.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.group.ui.x0
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar, View view) {
                GroupPermissionActivity.m57897a5(this.f56761a, cToolbar, view);
            }
        });
    }

    private void initView() {
        C6335d.m22919d().m23008u().mo22909i(f52142u, "initView");
        this.f52158r = (CToolbar) findViewById(C8207R.id.toolbar);
        View viewFindViewById = findViewById(C8207R.id.viewLoading);
        this.f52157q = viewFindViewById;
        viewFindViewById.setBackgroundColor(getResources().getColor(C25727R.color.DividerColor));
        this.f52156p = (RelativeLayout) findViewById(C8207R.id.rlAdminBanComments);
        this.f52147g = (SwitchButton) findViewById(C8207R.id.cbAdminBanComments);
        this.f52154n = (RelativeLayout) findViewById(C8207R.id.rlAdminBan);
        this.f52145e = (SwitchButton) findViewById(C8207R.id.cbAdminBan);
        this.f52155o = (RelativeLayout) findViewById(C8207R.id.rlAdminBanDelect);
        this.f52146f = (SwitchButton) findViewById(C8207R.id.cbAdminBanDelect);
        this.f52152l = (RelativeLayout) findViewById(C8207R.id.rlAdminBan_pf);
        this.f52148h = (SwitchButton) findViewById(C8207R.id.cbAdminBan_pf);
        this.f52153m = (RelativeLayout) findViewById(C8207R.id.rlAdminBan_share);
        this.f52149i = (SwitchButton) findViewById(C8207R.id.cbAdminBan_share);
        this.f52150j = (SwitchButton) findViewById(C8207R.id.cbCheckTopic_statistics);
        this.f52151k = (RelativeLayout) findViewById(C8207R.id.rlCheckTopic_statistics);
    }

    /* renamed from: y5 */
    private void m57907y5() {
        C6335d.m22919d().m23008u().mo22909i(f52142u, "setup");
        m57917v5();
        m57918w5();
        m57913q5();
        m57916u5();
        m57914s5();
        m57915t5();
    }

    /* renamed from: A5 */
    public final void m57908A5() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f52142u, "switchAdminBanCommentsVisible");
        Group group = this.f52143c;
        if (group != null && this.f52159s != null) {
            if (group.getOnlyManagerReply() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM57906l5 = m57906l5();
            mapM57906l5.put("onlyManagerReply", String.valueOf(i11));
            this.f52159s.m52153f(mapM57906l5, this.f52143c.getBbsid()).observe(this, new C14946g("switchAdminBanCommentsVisible", this.f52157q));
        }
    }

    /* renamed from: C5 */
    public final void m57909C5() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f52142u, "switchAdminBanDelectVisible");
        Group group = this.f52143c;
        if (group != null && this.f52159s != null) {
            if (group.getOnlyMgrDeleteTopic() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM57906l5 = m57906l5();
            mapM57906l5.put("onlyMgrDeleteTopic", String.valueOf(i11));
            this.f52159s.m52153f(mapM57906l5, this.f52143c.getBbsid()).observe(this, new C14942c("switchAdminBanDelectVisible", this.f52157q));
        }
    }

    /* renamed from: E5 */
    public final void m57910E5() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f52142u, "switchAdminBanDelectVisible");
        Group group = this.f52143c;
        if (group != null && this.f52159s != null) {
            if (group.getOnlyMgrShareTopic() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM57906l5 = m57906l5();
            mapM57906l5.put("onlyMgrShareTopic", String.valueOf(i11));
            this.f52159s.m52153f(mapM57906l5, this.f52143c.getBbsid()).observe(this, new C14945f("switchAdminBanShareVisible", this.f52157q));
        }
    }

    /* renamed from: F5 */
    public final void m57911F5() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f52142u, "switchAdminBanVisible");
        Group group = this.f52143c;
        if (group != null && this.f52159s != null) {
            if (group.getLockAdd() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM57906l5 = m57906l5();
            mapM57906l5.put("lock_add", String.valueOf(i11));
            this.f52159s.m52152e(mapM57906l5, this.f52143c.getBbsid()).observe(this, new C14957r("switchAdminBanVisible", this.f52157q));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m57912n5();
        super.onBackPressed();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_group_permission);
        this.f52159s = (GroupViewModel) new ViewModelProvider(this).get(GroupViewModel.class);
        initView();
        initData();
        m57907y5();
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

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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

    /* renamed from: x5 */
    public final void m57919x5() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f52142u, "switchQRCodeStatus");
        Group group = this.f52143c;
        if (group != null && this.f52159s != null) {
            if (group.getMemberShowRank() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM57906l5 = m57906l5();
            mapM57906l5.put("memberShowRank", String.valueOf(i11));
            this.f52159s.m52153f(mapM57906l5, this.f52143c.getBbsid()).observe(this, new C14948i("setTopicStatisticsCheck", this.f52157q));
        }
    }

    /* renamed from: z5 */
    public final void m57920z5() {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f52142u, "swicthUpdateCircleExtend");
        Group group = this.f52143c;
        if (group != null && this.f52159s != null) {
            if (group.getOnlyMgrScore() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            Map<String, Object> mapM57906l5 = m57906l5();
            mapM57906l5.put("onlyMgrScore", String.valueOf(i11));
            this.f52159s.m52153f(mapM57906l5, this.f52143c.getBbsid()).observe(this, new C14947h("swicthUpdateCircleExtend", this.f52157q));
        }
    }
}
