package com.chaoxing.mobile.group.p230ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.chat.p217ui.CreateChatOrAddMemberActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.group.GroupViewModel;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.module.MemberData;
import com.chaoxing.mobile.group.p230ui.GroupMembersHorizontalAdapter;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppGroupSupermaketFragment;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import hk.C33665n;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import jm.C35164d;
import org.greenrobot.eventbus.EventBus;
import p1017vh.C40740c;
import p1017vh.C40741d;
import p1017vh.C40745h;
import p1017vh.C40754q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupManageActivity extends BaseActivity2 implements View.OnClickListener {

    /* renamed from: C0 */
    public static final int f51737C0 = 61408;

    /* renamed from: P0 */
    public static final int f51738P0 = 35200;

    /* renamed from: V0 */
    public static final int f51739V0 = 61419;

    /* renamed from: W0 */
    public static final int f51740W0 = 61416;

    /* renamed from: X0 */
    public static final int f51741X0 = 65077;

    /* renamed from: a0 */
    public static final String f51742a0 = "GroupManageActivity";

    /* renamed from: b0 */
    public static final int f51743b0 = 61411;

    /* renamed from: c0 */
    public static final int f51744c0 = 61218;

    /* renamed from: A */
    public SwitchButton f51745A;

    /* renamed from: B */
    public TextView f51746B;

    /* renamed from: C */
    public LinearLayout f51747C;

    /* renamed from: D */
    public LinearLayout f51748D;

    /* renamed from: E */
    public LinearLayout f51749E;

    /* renamed from: F */
    public LinearLayout f51750F;

    /* renamed from: G */
    public ImageView f51751G;

    /* renamed from: H */
    public TextView f51752H;

    /* renamed from: I */
    public TextView f51753I;

    /* renamed from: J */
    public TextView f51754J;

    /* renamed from: K */
    public TextView f51755K;

    /* renamed from: L */
    public TextView f51756L;

    /* renamed from: M */
    public TextView f51757M;

    /* renamed from: N */
    public TextView f51758N;

    /* renamed from: O */
    public TextView f51759O;

    /* renamed from: P */
    public TextView f51760P;

    /* renamed from: Q */
    public TextView f51761Q;

    /* renamed from: R */
    public TextView f51762R;

    /* renamed from: S */
    public TextView f51763S;

    /* renamed from: T */
    public TextView f51764T;

    /* renamed from: V */
    public GroupMembersHorizontalAdapter f51766V;

    /* renamed from: X */
    public String f51768X;

    /* renamed from: Y */
    public String f51769Y;

    /* renamed from: c */
    public RecyclerView f51771c;

    /* renamed from: d */
    public CToolbar f51772d;

    /* renamed from: e */
    public GroupViewModel f51773e;

    /* renamed from: f */
    public View f51774f;

    /* renamed from: g */
    public Group f51775g;

    /* renamed from: h */
    public GroupAuth f51776h;

    /* renamed from: i */
    public RelativeLayout f51777i;

    /* renamed from: j */
    public RelativeLayout f51778j;

    /* renamed from: k */
    public RelativeLayout f51779k;

    /* renamed from: l */
    public RelativeLayout f51780l;

    /* renamed from: m */
    public RelativeLayout f51781m;

    /* renamed from: n */
    public RelativeLayout f51782n;

    /* renamed from: o */
    public RelativeLayout f51783o;

    /* renamed from: p */
    public RelativeLayout f51784p;

    /* renamed from: q */
    public GroupAvatar f51785q;

    /* renamed from: r */
    public RelativeLayout f51786r;

    /* renamed from: s */
    public RelativeLayout f51787s;

    /* renamed from: t */
    public SwitchButton f51788t;

    /* renamed from: u */
    public SwitchButton f51789u;

    /* renamed from: v */
    public SwitchButton f51790v;

    /* renamed from: w */
    public SwitchButton f51791w;

    /* renamed from: x */
    public SwitchButton f51792x;

    /* renamed from: y */
    public SwitchButton f51793y;

    /* renamed from: z */
    public SwitchButton f51794z;

    /* renamed from: U */
    public CompoundButton.OnCheckedChangeListener f51765U = new C14871b();

    /* renamed from: W */
    public int f51767W = 5;

    /* renamed from: Z */
    public List<GroupMember> f51770Z = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class MyUpdateCircleExtendObserver implements Observer<C32518b<TData>> {

        /* renamed from: a */
        public String f51795a;

        /* renamed from: b */
        public View f51796b;

        /* renamed from: b */
        public abstract void mo57583b(C32518b<TData> response);

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData> response) {
            try {
                if (response.m132376g()) {
                    C6784m.m24778n(this.f51796b, 8);
                    C6518a.m23606k(C6759c.m24570a(), response.f125855c.getMsg()).m23623s();
                    mo57583b(response);
                } else if (!response.m132373d()) {
                    if (response.m132375f()) {
                        C6784m.m24778n(this.f51796b, 0);
                    }
                } else {
                    C6784m.m24778n(this.f51796b, 8);
                    C6335d.m22919d().m23008u().mo22909i(GroupManageActivity.f51742a0, this.f51795a + response.toString());
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(GroupManageActivity.f51742a0, "MyUpdateCircleExtendObserver e = ", e11);
            }
        }

        public MyUpdateCircleExtendObserver(String funName, View mViewLoading) {
            this.f51795a = funName;
            this.f51796b = mViewLoading;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManageActivity$a */
    public class C14870a extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f51797c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14870a(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f51797c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(GroupManageActivity.f51742a0, "setTopicReplyNeedCheck onSuccess");
            GroupManageActivity.this.f51775g.setReplyNeedCheck(this.f51797c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManageActivity$b */
    public class C14871b implements CompoundButton.OnCheckedChangeListener {
        public C14871b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (buttonView == GroupManageActivity.this.f51788t) {
                GroupManageActivity.this.m57544A6();
                return;
            }
            if (buttonView == GroupManageActivity.this.f51789u) {
                GroupManageActivity.this.m57549F6();
                return;
            }
            if (buttonView == GroupManageActivity.this.f51790v) {
                GroupManageActivity.this.m57548E6();
                return;
            }
            if (buttonView == GroupManageActivity.this.f51791w) {
                GroupManageActivity.this.m57546C6();
                return;
            }
            if (buttonView == GroupManageActivity.this.f51793y) {
                GroupManageActivity.this.m57579x6();
                return;
            }
            if (buttonView == GroupManageActivity.this.f51792x) {
                GroupManageActivity.this.m57551H6();
            } else if (buttonView == GroupManageActivity.this.f51794z) {
                GroupManageActivity.this.m57580y6();
            } else if (buttonView == GroupManageActivity.this.f51745A) {
                GroupManageActivity.this.m57550G6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManageActivity$c */
    public class C14872c extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f51800c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14872c(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f51800c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(GroupManageActivity.f51742a0, "switchValidate isSuccessful");
            GroupManageActivity.this.f51775g.setCheck(this.f51800c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManageActivity$d */
    public class C14873d extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f51802c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14873d(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f51802c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(GroupManageActivity.f51742a0, "switchPublic isSuccessful");
            GroupManageActivity.this.f51775g.setIsShow(this.f51802c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManageActivity$e */
    public class C14874e extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f51804c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14874e(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f51804c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            int i11;
            C6335d.m22919d().m23008u().mo22909i(GroupManageActivity.f51742a0, "switchTopicCircleChat isSuccessful");
            if (GroupManageActivity.this.f51775g.getIsShowCircleChat() == 0 && TextUtils.isEmpty(GroupManageActivity.this.f51775g.getGroupChatId())) {
                GroupManageActivity.this.m57560X5();
            } else {
                EventBus eventBus = EventBus.getDefault();
                if (GroupManageActivity.this.f51775g.getIsShowCircleChat() == 0) {
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                eventBus.post(new C40740c(i11));
            }
            GroupManageActivity.this.f51775g.setIsShowCircleChat(this.f51804c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManageActivity$f */
    public class C14875f extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f51806c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14875f(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f51806c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            int i11;
            C6335d.m22919d().m23008u().mo22909i(GroupManageActivity.f51742a0, "switchTopicCircleCloud isSuccessful");
            EventBus eventBus = EventBus.getDefault();
            if (GroupManageActivity.this.f51775g.getIsShowCircleCloud() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            eventBus.post(new C40741d(i11));
            GroupManageActivity.this.f51775g.setIsShowCircleCloud(this.f51806c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManageActivity$g */
    public class C14876g implements Observer<C32518b<Result>> {
        public C14876g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132376g()) {
                C6784m.m24778n(GroupManageActivity.this.f51774f, 8);
                C6518a.m23606k(C6759c.m24570a(), response.f125855c.getMessage()).m23623s();
                C6335d.m22919d().m23008u().mo22909i(GroupManageActivity.f51742a0, "quitGroup isSuccessful");
                if (response.f125855c.getResult() == 1) {
                    GroupManageActivity.this.m57573r6();
                    GroupManageActivity.this.m57574s6();
                    GroupManager groupManagerM53092I = GroupManager.m53092I(GroupManageActivity.this);
                    GroupManageActivity groupManageActivity = GroupManageActivity.this;
                    groupManagerM53092I.m53155t(groupManageActivity, groupManageActivity.f51775g);
                    EventBus.getDefault().post(new C40745h(GroupManageActivity.this.f51775g));
                    GroupManager.m53092I(GroupManageActivity.this).m53128Y(GroupManageActivity.this, GroupManager.LoadMode.REFRESH);
                    GroupManageActivity.this.f51775g.setStatus_join(0);
                    GroupManageActivity.this.f51775g.setMem_count(GroupManageActivity.this.f51775g.getMem_count() - 1);
                    GroupManageActivity.this.f51775g.addS_memcount(-1);
                    Intent intent = new Intent();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isQuit", true);
                    intent.putExtra("data", bundle);
                    GroupManageActivity.this.setResult(-1, intent);
                    GroupManageActivity.this.finish();
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                C6784m.m24778n(GroupManageActivity.this.f51774f, 8);
                C6335d.m22919d().m23008u().mo22909i(GroupManageActivity.f51742a0, "loadGroup e=" + response.toString());
                C6518a.m23606k(C6759c.m24570a(), response.f125855c.getMessage()).m23623s();
                return;
            }
            if (response.m132375f()) {
                C6784m.m24778n(GroupManageActivity.this.f51774f, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManageActivity$h */
    public class C14877h extends MyUpdateCircleExtendObserver {
        public C14877h(String funName, View mViewLoading) {
            super(funName, mViewLoading);
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(GroupManageActivity.f51742a0, "switchQRCodeStatus onSuccess");
            GroupManageActivity.this.m57563d6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManageActivity$i */
    public class C14878i extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f51810c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14878i(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f51810c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            C6335d.m22919d().m23008u().mo22909i(GroupManageActivity.f51742a0, "switchTopicDeleteCause onSuccess");
            GroupAuth groupAuth = GroupManageActivity.this.f51775g.getGroupAuth();
            if (groupAuth != null) {
                groupAuth.setShowDelReason(this.f51810c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManageActivity$j */
    public class C14879j extends MyUpdateCircleExtendObserver {

        /* renamed from: c */
        public final /* synthetic */ int f51812c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14879j(String funName, View mViewLoading, final int val$status) {
            super(funName, mViewLoading);
            this.f51812c = val$status;
        }

        @Override // com.chaoxing.mobile.group.ui.GroupManageActivity.MyUpdateCircleExtendObserver
        /* renamed from: b */
        public void mo57583b(C32518b<TData> response) {
            int i11;
            C6335d.m22919d().m23008u().mo22909i(GroupManageActivity.f51742a0, "setTopicNeedCheck onSuccess");
            EventBus eventBus = EventBus.getDefault();
            if (GroupManageActivity.this.f51775g.getTopicNeedCheck() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            eventBus.post(new C40754q(i11));
            GroupManageActivity.this.f51775g.setTopicNeedCheck(this.f51812c);
        }
    }

    /* renamed from: O5 */
    public void m57553O5() {
        C35164d.m139660j(3);
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putBoolean("choiceModel", true);
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putInt("fromNotice", 1);
        bundle.putInt("fromType", 0);
        bundle.putInt("fromAddGroupMember", 1);
        bundle.putParcelable("group", this.f51775g);
        C8107h.m31048c(this, AllContactNewFragment2.class, bundle, 61411);
    }

    /* renamed from: Y5 */
    public final void m57561Y5() {
        C35164d.m139660j(1);
        String rankUrl = this.f51775g.getRankUrl();
        if (C26117w.m106867s(rankUrl)) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(rankUrl);
        webViewerParams.setUseClientTool(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: t6 */
    public final synchronized void m57575t6() {
        try {
            if (this.f51766V != null) {
                ArrayList arrayList = new ArrayList();
                if (this.f51770Z.size() > 4) {
                    arrayList.addAll(this.f51770Z.subList(0, 4));
                } else {
                    arrayList.addAll(this.f51770Z);
                }
                this.f51766V.m57748C(arrayList, true);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: L6 */
    private void m57519L6() {
        Bundle bundle = new Bundle();
        bundle.putInt("from", 9);
        bundle.putParcelable("group", this.f51775g);
        C8107h.m31048c(this, GroupProfileFragment.class, bundle, 35200);
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m57522b5(GroupManageActivity groupManageActivity, CToolbar cToolbar, View view) {
        if (view == groupManageActivity.f51772d.getRightAction()) {
            groupManageActivity.m57557U5();
        } else if (view == groupManageActivity.f51772d.getLeftAction()) {
            groupManageActivity.finish();
        }
    }

    private void initView() {
        this.f51772d = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f51774f = findViewById(C8207R.id.viewLoading);
        this.f51777i = (RelativeLayout) findViewById(C8207R.id.rlName);
        this.f51752H = (TextView) findViewById(C8207R.id.tvName);
        this.f51756L = (TextView) findViewById(C8207R.id.tv_member_count);
        this.f51750F = (LinearLayout) findViewById(C8207R.id.ll_member_title);
        this.f51778j = (RelativeLayout) findViewById(C8207R.id.rlGroup_zr);
        this.f51771c = (RecyclerView) findViewById(C8207R.id.recyclerView);
        this.f51783o = (RelativeLayout) findViewById(C8207R.id.rlQRCodeSwitch);
        this.f51758N = (TextView) findViewById(C8207R.id.tv_speakers_content);
        this.f51762R = (TextView) findViewById(C8207R.id.tv_permission_no);
        this.f51760P = (TextView) findViewById(C8207R.id.tv_permission_set);
        this.f51782n = (RelativeLayout) findViewById(C8207R.id.rl_permission_set);
        this.f51759O = (TextView) findViewById(C8207R.id.tv_speaker_no);
        this.f51785q = (GroupAvatar) findViewById(C8207R.id.ivAvatar);
        this.f51791w = (SwitchButton) findViewById(C8207R.id.cbPublicSwitch);
        this.f51780l = (RelativeLayout) findViewById(C8207R.id.rl_group_cloudstorage);
        this.f51789u = (SwitchButton) findViewById(C8207R.id.cbCheckTopic_cloudstorage);
        this.f51788t = (SwitchButton) findViewById(C8207R.id.cbQRCodeSwitch);
        this.f51764T = (TextView) findViewById(C8207R.id.tvSlideQRCodeText);
        this.f51784p = (RelativeLayout) findViewById(C8207R.id.rlQRCodeSlide);
        this.f51763S = (TextView) findViewById(C8207R.id.tvLabQRCodeSlide);
        this.f51781m = (RelativeLayout) findViewById(C8207R.id.rl_speakers_set);
        this.f51794z = (SwitchButton) findViewById(C8207R.id.cbCheckTopicReply);
        this.f51790v = (SwitchButton) findViewById(C8207R.id.cbCheckTopic_groupchat);
        this.f51779k = (RelativeLayout) findViewById(C8207R.id.rlGroupSetting);
        this.f51747C = (LinearLayout) findViewById(C8207R.id.ll_group_setting_content);
        this.f51748D = (LinearLayout) findViewById(C8207R.id.ll_permission_setting);
        this.f51749E = (LinearLayout) findViewById(C8207R.id.ll_permission_setting_content);
        this.f51751G = (ImageView) findViewById(C8207R.id.iv_permission_setting);
        this.f51755K = (TextView) findViewById(C8207R.id.tvGroupSetting);
        this.f51753I = (TextView) findViewById(C8207R.id.tvGroupIntroduct_admin);
        this.f51754J = (TextView) findViewById(C8207R.id.tvNameArrow);
        this.f51757M = (TextView) findViewById(C8207R.id.tvSwitchQRCodeText);
        this.f51792x = (SwitchButton) findViewById(C8207R.id.cbValidateSwitch);
        this.f51745A = (SwitchButton) findViewById(C8207R.id.cbCheckTopic_delete_cause);
        this.f51786r = (RelativeLayout) findViewById(C8207R.id.rlGroupChating_notify);
        this.f51793y = (SwitchButton) findViewById(C8207R.id.cbCheckTopic);
        this.f51787s = (RelativeLayout) findViewById(C8207R.id.rlGroupSetting_tj);
        this.f51761Q = (TextView) findViewById(C8207R.id.tv_permission_content);
        this.f51746B = (TextView) findViewById(C8207R.id.btnQuit);
    }

    /* renamed from: j5 */
    public static /* synthetic */ boolean m57531j5(Group group, Group group2) {
        if (group == null) {
            return false;
        }
        group.setName(group2.getName());
        return true;
    }

    /* renamed from: p6 */
    private void m57534p6() {
        GroupAuth groupAuth = this.f51776h;
        if (groupAuth == null || groupAuth.getDismiss() != 1) {
            m57572q6();
        } else {
            m57556T5();
        }
    }

    /* renamed from: A6 */
    public final void m57544A6() {
        if (this.f51788t.isChecked()) {
            m57547D6();
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.topiclist_turnoffcode) + "\n" + getString(C8207R.string.topiclist_code_enable) + "\n" + getString(C8207R.string.topiclist_code_noRepler));
        customerDialog.setCancelable(false);
        customerDialog.m24869N(getString(C8207R.string.comment_closed), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.m0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                GroupManageActivity.m57527f5(this.f56407a, dialogInterface, i11);
            }
        });
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.n0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                dialogInterface.dismiss();
            }
        });
        customerDialog.show();
    }

    /* renamed from: B6 */
    public final void m57545B6() {
        GroupAuth groupAuth = this.f51776h;
        if (groupAuth != null && groupAuth.getAddMem() == 1) {
            C6784m.m24779o(this.f51787s, true);
            C6784m.m24779o(this.f51778j, true);
            C6784m.m24779o(this.f51786r, true);
            C6784m.m24779o(this.f51779k, true);
            return;
        }
        GroupAuth groupAuth2 = this.f51776h;
        if (groupAuth2 == null || groupAuth2.getModifyName() != 1) {
            return;
        }
        C6784m.m24779o(this.f51787s, true);
        C6784m.m24779o(this.f51786r, true);
    }

    /* renamed from: K6 */
    public final void m57552K6() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f51775g);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(this, (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra(C33665n.f128666z, selPersonInfo);
        intent.putExtra("canChangeReceiver", false);
        intent.putExtra(C10883e.f36843a, C10883e.f36833Q);
        intent.putExtra("tag", "circleId" + this.f51775g.getId());
        startActivity(intent);
    }

    /* renamed from: P5 */
    public final void m57554P5() {
        C6784m.m24779o(this.f51757M, this.f51775g.getShowQrcode() == 1);
    }

    /* renamed from: U5 */
    public final void m57557U5() {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(7);
        sourceData.setGroup(this.f51775g);
        C13449m.m51823M(this, sourceData);
    }

    /* renamed from: V5 */
    public final Map m57558V5() {
        Hashtable hashtable = new Hashtable();
        Group group = this.f51775g;
        if (group != null) {
            if (C26117w.m106867s(group.getBbsid())) {
                hashtable.put("circleId", this.f51775g.getId());
            } else {
                hashtable.put("bbsid", this.f51775g.getBbsid());
            }
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106867s(puid)) {
            hashtable.put("uid", AccountManager.m97946E().m97969F().getUid());
            return hashtable;
        }
        hashtable.put("puid", puid);
        return hashtable;
    }

    /* renamed from: W5 */
    public final Map m57559W5() {
        Hashtable hashtable = new Hashtable();
        Group group = this.f51775g;
        if (group != null) {
            if (C26117w.m106867s(group.getBbsid())) {
                hashtable.put("circleId", this.f51775g.getId());
            } else {
                hashtable.put("bbsid", this.f51775g.getBbsid());
            }
            hashtable.put("puid", AccountManager.m97946E().m97969F().getPuid());
        }
        return hashtable;
    }

    /* renamed from: X5 */
    public final void m57560X5() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f51775g);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(this, (Class<?>) CreateChatOrAddMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(C33665n.f128666z, selPersonInfo);
        bundle.putInt("chatCreateFrom", 1);
        intent.putExtras(bundle);
        startActivityForResult(intent, 61416);
    }

    /* renamed from: e6 */
    public final void m57564e6() {
        if (this.f51775g != null) {
            C6335d.m22919d().m23008u().mo22909i(f51742a0, "loadMember...");
            int size = (this.f51770Z.size() / this.f51767W) + 1;
            if (size == 1) {
                this.f51768X = "";
                this.f51769Y = "";
            }
            this.f51773e.m52149b(this.f51775g.getId(), this.f51775g.getBbsid(), this.f51769Y, this.f51768X, size, this.f51767W).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.ui.g0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    GroupManageActivity.m57529h5(this.f56000a, (C32518b) obj);
                }
            });
        }
    }

    /* renamed from: g6 */
    public final void m57565g6() {
        if (this.f51747C.getVisibility() == 0) {
            C6784m.m24779o(this.f51747C, false);
            this.f51755K.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.mission_group_open, 0, 0, 0);
        } else {
            C6784m.m24779o(this.f51747C, true);
            this.f51755K.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.mission_group_close, 0, 0, 0);
        }
    }

    /* renamed from: m6 */
    public final void m57569m6() {
        if (this.f51749E.getVisibility() == 0) {
            C6784m.m24779o(this.f51749E, false);
            this.f51751G.setImageResource(C8207R.drawable.mission_group_open);
        } else {
            C6784m.m24779o(this.f51749E, true);
            this.f51751G.setImageResource(C8207R.drawable.mission_group_close);
        }
    }

    /* renamed from: r6 */
    public final void m57573r6() {
        Intent intent = new Intent();
        intent.setAction(WebAppGroupSupermaketFragment.f85992h1);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* renamed from: s6 */
    public final void m57574s6() {
        Intent intent = new Intent();
        intent.setAction(WebAppViewerActivity.f85997q);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* renamed from: u6 */
    public final void m57576u6() {
        Group group = this.f51775g;
        if (group == null) {
            this.f51776h = new GroupAuth();
            return;
        }
        this.f51776h = group.getGroupAuth();
        if (this.f51775g.getLogo_img() != null) {
            this.f51785q.setImage(this.f51775g.getLogo_img().getLitimg());
        } else {
            this.f51785q.setImage(this.f51775g.getPhotoList());
        }
        this.f51752H.setText(this.f51775g.getName());
        GroupAuth groupAuth = this.f51775g.getGroupAuth();
        if (groupAuth.getModifyName() == 1) {
            this.f51777i.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.h0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupManageActivity.m57530i5(this.f56058a, view);
                }
            });
            this.f51754J.setVisibility(0);
        } else {
            this.f51752H.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f51754J.setVisibility(8);
        }
        this.f51753I.setVisibility(8);
        String introduce = this.f51775g.getIntroduce();
        if (groupAuth.getAddMem() == 1 && !C26117w.m106867s(introduce)) {
            this.f51753I.setText(this.f51775g.getIntroduce());
            this.f51753I.setVisibility(0);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f51775g.getLockAdd() == 1) {
            sb2.append("发帖、");
        }
        if (this.f51775g.getOnlyManagerReply() == 1) {
            sb2.append("评论、");
        }
        if (this.f51775g.getOnlyMgrScore() == 1) {
            sb2.append("评分、");
        }
        if (this.f51775g.getMemberShowRank() == 1) {
            sb2.append("查看小组统计");
        }
        String string = sb2.toString();
        if (string.endsWith("、")) {
            string = string.substring(0, string.length() - 1);
        }
        C6784m.m24779o(this.f51761Q, string.length() > 0);
        C6784m.m24777m(this.f51761Q, "只允许管理员" + string);
        C6784m.m24777m(this.f51762R, string.length() > 0 ? "" : "未设置");
        StringBuilder sb3 = new StringBuilder();
        if (this.f51775g.getLeastTopicWord() > 0) {
            sb3.append(getString(C8207R.string.single_topic_least_num_words, Integer.valueOf(this.f51775g.getLeastTopicWord())));
            sb3.append(",");
        }
        if (this.f51775g.getAddTopicNumber() > 0) {
            sb3.append(getString(C8207R.string.number_topics_allowed_resources, Integer.valueOf(this.f51775g.getAddTopicNumber())));
            sb3.append(",");
        }
        if (this.f51775g.getReplyInvitationWord() > 0) {
            sb3.append(getString(C8207R.string.reply_words_least_word, Integer.valueOf(this.f51775g.getReplyInvitationWord())));
            sb3.append(",");
        }
        if (this.f51775g.getReplyTopicNumber() > 0) {
            sb3.append(getString(C8207R.string.replies_allowed_single_topic_strip, Integer.valueOf(this.f51775g.getReplyTopicNumber())));
            sb3.append(",");
        }
        String string2 = sb3.toString();
        if (string2.endsWith("，")) {
            string2 = string2.substring(0, string2.length() - 1);
        }
        C6784m.m24779o(this.f51758N, string2.length() > 0);
        C6784m.m24777m(this.f51758N, string2);
        C6784m.m24777m(this.f51759O, string2.length() <= 0 ? getString(C8207R.string.schedule_unset) : "");
    }

    /* renamed from: v6 */
    public final void m57577v6() {
        C6784m.m24777m(this.f51756L, this.f51770Z.size() + "人");
        C6784m.m24779o(this.f51756L, this.f51770Z.size() > 0);
    }

    /* renamed from: w6 */
    public final void m57578w6() {
        GroupAuth groupAuth = this.f51776h;
        if (groupAuth == null || groupAuth.getModifyName() == 1 || this.f51776h.getAddMem() != 1 || this.f51775g.getShowQrcode() == 0) {
            this.f51784p.setVisibility(8);
            C6784m.m24774j(this.f51757M, this);
        } else {
            C6784m.m24778n(this.f51783o, 8);
            C6784m.m24778n(this.f51784p, 0);
            C6784m.m24777m(this.f51784p, this.f51775g.getInviteCode());
            C6784m.m24774j(this.f51784p, this);
        }
    }

    /* renamed from: z6 */
    public final void m57581z6() {
        if (C26117w.m106865q(this.f51775g.getQrcode_img())) {
            return;
        }
        DialogC15930t1 dialogC15930t1 = new DialogC15930t1(this);
        dialogC15930t1.m61518i(this.f51775g);
        if (dialogC15930t1.isShowing()) {
            return;
        }
        dialogC15930t1.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a5 */
    public static /* synthetic */ void m57520a5(GroupManageActivity groupManageActivity, C32518b c32518b) {
        groupManageActivity.getClass();
        if (c32518b.m132376g()) {
            C6784m.m24778n(groupManageActivity.f51774f, 8);
            Group group = (Group) ((TData) c32518b.f125855c).getData();
            if (group != null) {
                groupManageActivity.f51775g = group;
                groupManageActivity.f51776h = group.getGroupAuth();
            }
            groupManageActivity.m57521a6();
            return;
        }
        if (c32518b.m132373d()) {
            C6784m.m24778n(groupManageActivity.f51774f, 8);
            C6335d.m22919d().m23008u().mo22909i(f51742a0, "loadGroup e=" + c32518b.f125856d.toString());
            return;
        }
        if (c32518b.m132375f()) {
            C6784m.m24778n(groupManageActivity.f51774f, 0);
        }
    }

    /* renamed from: a6 */
    private void m57521a6() {
        m57576u6();
        m57545B6();
        m57562Z5();
        GroupAuth groupAuth = this.f51776h;
        if (groupAuth != null && groupAuth.getDismiss() == 1) {
            this.f51746B.setText(getString(C8207R.string.something_xuexitong_disgroups));
        } else {
            this.f51746B.setText(getString(C8207R.string.something_xuexitong_quitgroups));
        }
    }

    /* renamed from: b6 */
    private void m57523b6() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "initListener...");
        C6784m.m24774j(this.f51787s, this);
        C6784m.m24774j(this.f51750F, this);
        C6784m.m24774j(this.f51778j, this);
        C6784m.m24774j(this.f51786r, this);
        C6784m.m24774j(this.f51779k, this);
        C6784m.m24774j(this.f51748D, this);
        C6784m.m24774j(this.f51746B, this);
        C6784m.m24774j(this.f51781m, this);
        C6784m.m24774j(this.f51782n, this);
        this.f51766V.m57749D(new GroupMembersHorizontalAdapter.InterfaceC14907a() { // from class: com.chaoxing.mobile.group.ui.k0
            @Override // com.chaoxing.mobile.group.p230ui.GroupMembersHorizontalAdapter.InterfaceC14907a
            /* renamed from: a */
            public final void mo57754a(View view, int i11, GroupMember groupMember) {
                GroupManageActivity.m57526e5(this.f56335a, view, i11, groupMember);
            }
        });
    }

    /* renamed from: c6 */
    private void m57525c6() {
        m57564e6();
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m57526e5(GroupManageActivity groupManageActivity, View view, int i11, GroupMember groupMember) {
        groupManageActivity.getClass();
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "onItemViewClick =" + i11 + " ; object = " + groupMember);
        if (C0264s.m968a(groupMember)) {
            groupManageActivity.m57566i6(groupMember.getPuid(), groupMember.getUid());
        } else {
            groupManageActivity.m57553O5();
        }
    }

    /* renamed from: f5 */
    public static /* synthetic */ void m57527f5(GroupManageActivity groupManageActivity, DialogInterface dialogInterface, int i11) {
        groupManageActivity.getClass();
        dialogInterface.dismiss();
        groupManageActivity.m57547D6();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g5 */
    public static /* synthetic */ void m57528g5(GroupManageActivity groupManageActivity, C32518b c32518b) {
        groupManageActivity.getClass();
        if (c32518b.m132376g()) {
            C6335d.m22919d().m23008u().mo22909i(f51742a0, "dismissGroup isSuccessful");
            C6784m.m24778n(groupManageActivity.f51774f, 8);
            C6518a.m23606k(C6759c.m24570a(), ((Result) c32518b.f125855c).getMessage()).m23623s();
            if (((Result) c32518b.f125855c).getResult() == 1) {
                groupManageActivity.m57573r6();
                groupManageActivity.m57574s6();
                GroupManager.m53092I(groupManageActivity).m53155t(groupManageActivity, groupManageActivity.f51775g);
                groupManageActivity.f51775g.setStatus_join(1);
                Group group = groupManageActivity.f51775g;
                group.setMem_count(group.getMem_count() - 1);
                groupManageActivity.f51775g.addS_memcount(-1);
                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                bundle.putBoolean("isQuit", true);
                intent.putExtra("data", bundle);
                groupManageActivity.setResult(-1, intent);
                groupManageActivity.finish();
                return;
            }
            return;
        }
        if (c32518b.m132373d()) {
            C6784m.m24778n(groupManageActivity.f51774f, 8);
            C6335d.m22919d().m23008u().mo22909i(f51742a0, "loadGroup e=" + c32518b.toString());
            C6518a.m23606k(C6759c.m24570a(), ((Result) c32518b.f125855c).getMessage()).m23623s();
            return;
        }
        if (c32518b.m132375f()) {
            C6784m.m24778n(groupManageActivity.f51774f, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h5 */
    public static /* synthetic */ void m57529h5(GroupManageActivity groupManageActivity, C32518b c32518b) {
        TData tData;
        groupManageActivity.getClass();
        if (c32518b.m132376g() && (tData = (TData) c32518b.f125855c) != null && tData.getData() != null) {
            MemberData memberData = (MemberData) tData.getData();
            groupManageActivity.f51768X = memberData.getLastId();
            groupManageActivity.f51769Y = memberData.getLastJoinTime();
            if (memberData.getList() != null) {
                groupManageActivity.f51770Z.addAll(memberData.getList());
            }
            groupManageActivity.m57577v6();
            groupManageActivity.m57575t6();
        }
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m57530i5(GroupManageActivity groupManageActivity, View view) {
        groupManageActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        groupManageActivity.m57571o6();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void initData() {
        Intent intent = getIntent();
        if (intent == null) {
            C6518a.m23606k(this, "获取小组信息失败").m23623s();
            finish();
        }
        this.f51772d.setTitle("小组管理");
        this.f51772d.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.group.ui.j0
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar, View view) {
                GroupManageActivity.m57522b5(this.f56283a, cToolbar, view);
            }
        });
        this.f51772d.getRightAction().setActionIcon(C8207R.drawable.ic_group_share_blue);
        this.f51775g = (Group) intent.getParcelableExtra("group");
        this.f51771c.setLayoutManager(new GridLayoutManager(this, 5));
        GroupMembersHorizontalAdapter groupMembersHorizontalAdapter = new GroupMembersHorizontalAdapter(this);
        this.f51766V = groupMembersHorizontalAdapter;
        this.f51771c.setAdapter(groupMembersHorizontalAdapter);
        m57563d6();
    }

    /* renamed from: C6 */
    public final void m57546C6() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "switchPublic");
        Group group = this.f51775g;
        if (group != null && this.f51773e != null) {
            int i11 = 1;
            if (group.getIsShow() == 1) {
                i11 = 0;
            }
            Map<String, Object> mapM57559W5 = m57559W5();
            mapM57559W5.put("isShow", String.valueOf(i11));
            this.f51773e.m52152e(mapM57559W5, this.f51775g.getBbsid()).observe(this, new C14873d("switchPublic", this.f51774f, i11));
        }
    }

    /* renamed from: D6 */
    public final void m57547D6() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "switchQRCodeStatus");
        if (this.f51775g != null && this.f51773e != null) {
            boolean zIsChecked = this.f51788t.isChecked();
            Map<String, Object> mapM57559W5 = m57559W5();
            mapM57559W5.put("showQrcode", String.valueOf(zIsChecked ? 1 : 0));
            this.f51773e.m52152e(mapM57559W5, this.f51775g.getBbsid()).observe(this, new C14877h("switchQRCodeStatus", this.f51774f));
        }
    }

    /* renamed from: E6 */
    public final void m57548E6() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "switchTopicCircleChat");
        Group group = this.f51775g;
        if (group != null && this.f51773e != null) {
            int i11 = 1;
            if (group.getIsShowCircleChat() == 1) {
                i11 = 0;
            }
            Map<String, Object> mapM57559W5 = m57559W5();
            mapM57559W5.put("isShowCircleChat", String.valueOf(i11));
            this.f51773e.m52153f(mapM57559W5, this.f51775g.getBbsid()).observe(this, new C14874e("switchTopicCircleChat", this.f51774f, i11));
        }
    }

    /* renamed from: F6 */
    public final void m57549F6() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "switchTopicCircleCloud");
        Group group = this.f51775g;
        if (group != null && this.f51773e != null) {
            int i11 = 1;
            if (group.getIsShowCircleCloud() == 1) {
                i11 = 0;
            }
            Map<String, Object> mapM57559W5 = m57559W5();
            mapM57559W5.put("isShowCircleCloud", String.valueOf(i11));
            this.f51773e.m52153f(mapM57559W5, this.f51775g.getBbsid()).observe(this, new C14875f("switchTopicCircleCloud", this.f51774f, i11));
        }
    }

    /* renamed from: G6 */
    public final void m57550G6() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "switchTopicDeleteCause");
        GroupAuth groupAuth = this.f51776h;
        if (groupAuth != null && this.f51773e != null) {
            int i11 = 1;
            if (groupAuth.getShowDelReason() == 1) {
                i11 = 0;
            }
            Map<String, Object> mapM57559W5 = m57559W5();
            mapM57559W5.put("showDelReason", String.valueOf(i11));
            this.f51773e.m52153f(mapM57559W5, this.f51775g.getBbsid()).observe(this, new C14878i("switchTopicDeleteCause", this.f51774f, i11));
        }
    }

    /* renamed from: H6 */
    public final void m57551H6() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "switchValidate");
        Group group = this.f51775g;
        if (group != null && this.f51773e != null) {
            int i11 = 1;
            if (group.getIsCheck() == 1) {
                i11 = 0;
            }
            Map<String, Object> mapM57559W5 = m57559W5();
            mapM57559W5.put("check", String.valueOf(i11));
            this.f51773e.m52152e(mapM57559W5, this.f51775g.getBbsid()).observe(this, new C14872c("switchValidate", this.f51774f, i11));
        }
    }

    /* renamed from: R5 */
    public final void m57555R5() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "clearMemberData...");
        this.f51769Y = "";
        this.f51768X = "";
        this.f51770Z.clear();
    }

    /* renamed from: T5 */
    public final void m57556T5() {
        GroupViewModel groupViewModel;
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "dismissGroup");
        Group group = this.f51775g;
        if (group != null && (groupViewModel = this.f51773e) != null) {
            groupViewModel.m52151d(group.getId()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.ui.f0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    GroupManageActivity.m57528g5(this.f55855a, (C32518b) obj);
                }
            });
        }
    }

    /* renamed from: Z5 */
    public final void m57562Z5() {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "initCBStatus...");
        if (this.f51775g != null) {
            GroupAuth groupAuth = this.f51776h;
            if (groupAuth != null && groupAuth.getShowBarcode() == 0) {
                C6335d.m22919d().m23008u().mo22909i(f51742a0, "rlQRCodeSwitch...GONE");
                this.f51783o.setVisibility(8);
            }
            m57578w6();
            this.f51788t.setOnCheckedChangeListener(null);
            m57554P5();
            C6784m.m24777m(this.f51757M, this.f51775g.getInviteCode());
            SwitchButton switchButton = this.f51788t;
            boolean z18 = false;
            if (this.f51775g.getShowQrcode() == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            C6784m.m24769e(switchButton, z11);
            this.f51788t.setOnCheckedChangeListener(this.f51765U);
            this.f51789u.setOnCheckedChangeListener(null);
            SwitchButton switchButton2 = this.f51789u;
            if (this.f51775g.getIsShowCircleCloud() == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            C6784m.m24769e(switchButton2, z12);
            this.f51789u.setOnCheckedChangeListener(this.f51765U);
            this.f51790v.setOnCheckedChangeListener(null);
            SwitchButton switchButton3 = this.f51790v;
            if (this.f51775g.getIsShowCircleChat() == 1) {
                z13 = true;
            } else {
                z13 = false;
            }
            C6784m.m24769e(switchButton3, z13);
            this.f51790v.setOnCheckedChangeListener(this.f51765U);
            this.f51791w.setOnCheckedChangeListener(null);
            SwitchButton switchButton4 = this.f51791w;
            if (this.f51775g.getIsShow() == 1) {
                z14 = true;
            } else {
                z14 = false;
            }
            C6784m.m24769e(switchButton4, z14);
            this.f51791w.setOnCheckedChangeListener(this.f51765U);
            this.f51792x.setOnCheckedChangeListener(null);
            SwitchButton switchButton5 = this.f51792x;
            if (this.f51775g.getIsCheck() == 1) {
                z15 = true;
            } else {
                z15 = false;
            }
            C6784m.m24769e(switchButton5, z15);
            this.f51792x.setOnCheckedChangeListener(this.f51765U);
            this.f51793y.setOnCheckedChangeListener(null);
            SwitchButton switchButton6 = this.f51793y;
            if (this.f51775g.getTopicNeedCheck() == 1) {
                z16 = true;
            } else {
                z16 = false;
            }
            C6784m.m24769e(switchButton6, z16);
            this.f51793y.setOnCheckedChangeListener(this.f51765U);
            this.f51794z.setOnCheckedChangeListener(null);
            SwitchButton switchButton7 = this.f51794z;
            if (this.f51775g.getReplyNeedCheck() == 1) {
                z17 = true;
            } else {
                z17 = false;
            }
            C6784m.m24769e(switchButton7, z17);
            this.f51794z.setOnCheckedChangeListener(this.f51765U);
            this.f51745A.setOnCheckedChangeListener(null);
            GroupAuth groupAuth2 = this.f51776h;
            if (groupAuth2 != null) {
                SwitchButton switchButton8 = this.f51745A;
                if (groupAuth2.getShowDelReason() == 1) {
                    z18 = true;
                }
                C6784m.m24769e(switchButton8, z18);
            }
            this.f51745A.setOnCheckedChangeListener(this.f51765U);
        }
    }

    /* renamed from: d6 */
    public void m57563d6() {
        GroupViewModel groupViewModel;
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "loadGroup");
        Group group = this.f51775g;
        if (group != null && (groupViewModel = this.f51773e) != null) {
            groupViewModel.m52148a(group.getBbsid(), AccountManager.m97946E().m97969F().getPuid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.ui.i0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    GroupManageActivity.m57520a5(this.f56077a, (C32518b) obj);
                }
            });
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i6 */
    public final void m57566i6(String puid, String uid) {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "onClickMember..");
        startActivityForResult(C24702w.m101055b(this, puid, uid), 61419);
    }

    /* renamed from: j6 */
    public final void m57567j6() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "onClickMemberList...");
        Intent intent = new Intent(this, (Class<?>) GroupInfoActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f51775g);
        bundle.putInt("from", GroupProfileFragment.f52392R);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 61411);
    }

    /* renamed from: k6 */
    public final void m57568k6() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "onClickPermissionSet...");
        Intent intent = new Intent(this, (Class<?>) GroupPermissionActivity.class);
        intent.putExtra("group", this.f51775g);
        startActivityForResult(intent, 61218);
    }

    /* renamed from: n6 */
    public final void m57570n6() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "onClickSpeakSet...");
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f51775g);
        GroupSpeaksSettingActivity.m58588b5(this, bundle, 65077);
    }

    /* renamed from: o6 */
    public void m57571o6() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "onNameEdit...");
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f51775g);
        Intent intent = new Intent(this, (Class<?>) GroupNameEditActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 61408);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Group group;
        Bundle bundleExtra;
        Bundle bundleExtra2;
        Group group2;
        super.onActivityResult(requestCode, resultCode, data);
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "onActivityResult = " + resultCode + "; resultCode = " + resultCode);
        if (requestCode == 61411 && resultCode == -1) {
            m57555R5();
            m57564e6();
            return;
        }
        if (requestCode == 61408) {
            if (resultCode == -1 && data != null && (bundleExtra2 = data.getBundleExtra("data")) != null && (group2 = (Group) bundleExtra2.getParcelable("group")) != null) {
                GroupManager.m53092I(this).m53153r0(this, group2, new GroupManager.InterfaceC13817p() { // from class: com.chaoxing.mobile.group.ui.l0
                    @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13817p
                    /* renamed from: a */
                    public final boolean mo53089a(Group group3, Group group4) {
                        return GroupManageActivity.m57531j5(group3, group4);
                    }
                });
                this.f51775g.setName(group2.getName());
                this.f51775g.setIntroduce(group2.getIntroduce());
                this.f51775g.setLogo_img(group2.getLogo_img());
                m57576u6();
                return;
            }
            return;
        }
        if (requestCode == 35200 && resultCode == -1) {
            setResult(-1);
            finish();
            return;
        }
        if (requestCode == 61419) {
            m57575t6();
            return;
        }
        if (requestCode == 61416) {
            if (resultCode == -1 && (bundleExtra = data.getBundleExtra("data")) != null) {
                String string = bundleExtra.getString("groupChatId");
                if (!C26117w.m106865q(string)) {
                    this.f51775g.setGroupChatId(string);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65077 && data != null) {
            if (resultCode == -1 && (group = (Group) data.getParcelableExtra(CreateTopicActivityNew.f51311b1)) != null) {
                this.f51775g = group;
                m57563d6();
                return;
            }
            return;
        }
        if (requestCode == 61218 && resultCode == -1) {
            m57563d6();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.rlGroupSetting_tj) {
            m57561Y5();
        } else if (id2 == C8207R.id.rlGroupSetting) {
            m57565g6();
        } else if (id2 == C8207R.id.rlGroup_zr) {
            m57519L6();
        } else if (id2 == C8207R.id.rlGroupChating_notify) {
            m57552K6();
        } else if (id2 == C8207R.id.ll_permission_setting) {
            m57569m6();
        } else if (id2 == C8207R.id.rl_speakers_set) {
            m57570n6();
        } else if (id2 == C8207R.id.btnQuit) {
            m57534p6();
        } else if (id2 == C8207R.id.rl_permission_set) {
            m57568k6();
        } else if (id2 == C8207R.id.ll_member_title) {
            m57567j6();
        } else if (id2 == C8207R.id.rlQRCodeSlide || id2 == C8207R.id.tvSwitchQRCodeText) {
            m57581z6();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_group_manage);
        this.f51773e = (GroupViewModel) new ViewModelProvider(this).get(GroupViewModel.class);
        initView();
        initData();
        m57523b6();
        m57525c6();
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

    /* renamed from: q6 */
    public final void m57572q6() {
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "quitGroup");
        if (this.f51775g != null && this.f51773e != null) {
            this.f51773e.m52150c(m57558V5(), this.f51775g.getBbsid()).observe(this, new C14876g());
        }
    }

    /* renamed from: x6 */
    public final void m57579x6() {
        if (C26117w.m106865q(AccountManager.m97946E().m97969F().getPuid())) {
            C6518a.m23605j(this, C8207R.string.puid_null).m23623s();
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "setTopicNeedCheck");
        Group group = this.f51775g;
        if (group != null && this.f51773e != null) {
            int i11 = 1;
            if (group.getTopicNeedCheck() == 1) {
                i11 = 0;
            }
            Map<String, Object> mapM57559W5 = m57559W5();
            mapM57559W5.put("topicNeedCheck", String.valueOf(i11));
            this.f51773e.m52153f(mapM57559W5, this.f51775g.getBbsid()).observe(this, new C14879j("topicNeedCheck", this.f51774f, i11));
        }
    }

    /* renamed from: y6 */
    public final void m57580y6() {
        if (C26117w.m106865q(AccountManager.m97946E().m97969F().getPuid())) {
            C6518a.m23605j(this, C8207R.string.puid_null).m23623s();
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f51742a0, "setTopicReplyNeedCheck");
        Group group = this.f51775g;
        if (group != null && this.f51773e != null) {
            int i11 = 1;
            if (group.getReplyNeedCheck() == 1) {
                i11 = 0;
            }
            Map<String, Object> mapM57559W5 = m57559W5();
            mapM57559W5.put("replyNeedCheck", String.valueOf(i11));
            this.f51773e.m52153f(mapM57559W5, this.f51775g.getBbsid()).observe(this, new C14870a("setTopicReplyNeedCheck", this.f51774f, i11));
        }
    }
}
