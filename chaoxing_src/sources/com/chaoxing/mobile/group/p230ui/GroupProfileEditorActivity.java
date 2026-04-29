package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8709e2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.p217ui.CreateChatOrAddMemberActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14131c0;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.GroupImage;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.group.GroupViewModel;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.dao.C14147i;
import com.chaoxing.mobile.group.module.MemberData;
import com.chaoxing.mobile.group.p230ui.GroupMembersHorizontalAdapter;
import com.chaoxing.mobile.group.topic.TopicCheckListActivity;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.group.widget.C16007e;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.pickerview.TimePickerView;
import com.chaoxing.pickerview.view.C23499c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.bean.C24155b;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.android.material.imageview.ShapeableImageView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.exceptions.HyphenateException;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import de.C32518b;
import hk.C33665n;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import jm.C35164d;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import p1017vh.C40739b;
import p1017vh.C40740c;
import p1017vh.C40741d;
import p1017vh.C40742e;
import p1017vh.C40743f;
import p1017vh.C40744g;
import p1017vh.C40753p;
import p1017vh.C40754q;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupProfileEditorActivity extends BaseActivity {

    /* renamed from: Q1 */
    public static final String f52179Q1 = "GroupProfileEditorActivity";

    /* renamed from: R1 */
    public static final int f52180R1 = 5;

    /* renamed from: S1 */
    public static final int f52181S1 = 61408;

    /* renamed from: T1 */
    public static final int f52182T1 = 61411;

    /* renamed from: U1 */
    public static final int f52183U1 = 65440;

    /* renamed from: V1 */
    public static final int f52184V1 = 65441;

    /* renamed from: W1 */
    public static final int f52185W1 = 65442;

    /* renamed from: X1 */
    public static final int f52186X1 = 65443;

    /* renamed from: Y1 */
    public static final int f52187Y1 = 65444;

    /* renamed from: Z1 */
    public static final int f52188Z1 = 65445;

    /* renamed from: a2 */
    public static final int f52189a2 = 65446;

    /* renamed from: b2 */
    public static final int f52190b2 = 65464;

    /* renamed from: c2 */
    public static final int f52191c2 = 65465;

    /* renamed from: d2 */
    public static final int f52192d2 = 65466;

    /* renamed from: e2 */
    public static final int f52193e2 = 65467;

    /* renamed from: f2 */
    public static final int f52194f2 = 65468;

    /* renamed from: g2 */
    public static final int f52195g2 = 61416;

    /* renamed from: h2 */
    public static final int f52196h2 = 61417;

    /* renamed from: i2 */
    public static final int f52197i2 = 35200;

    /* renamed from: j2 */
    public static final int f52198j2 = 65077;

    /* renamed from: k2 */
    public static final int f52199k2 = 61218;

    /* renamed from: l2 */
    public static final int f52200l2 = 1047059;

    /* renamed from: m2 */
    public static final int f52201m2 = 1047056;

    /* renamed from: n2 */
    public static final int f52202n2 = 1047057;

    /* renamed from: o2 */
    public static final int f52203o2 = 1047058;

    /* renamed from: p2 */
    public static final int f52204p2 = 1047059;

    /* renamed from: q2 */
    public static final int f52205q2 = 65447;

    /* renamed from: r2 */
    public static final int f52206r2 = 65456;

    /* renamed from: s2 */
    public static final int f52207s2 = 65448;

    /* renamed from: t2 */
    public static final int f52208t2 = 65449;

    /* renamed from: u2 */
    public static final int f52209u2 = 61418;

    /* renamed from: A */
    public View f52210A;

    /* renamed from: A1 */
    public View f52211A1;

    /* renamed from: B */
    public SwitchButton f52212B;

    /* renamed from: B1 */
    public View f52213B1;

    /* renamed from: C */
    public RelativeLayout f52214C;

    /* renamed from: C0 */
    public SwitchButton f52215C0;

    /* renamed from: C1 */
    public View f52216C1;

    /* renamed from: D */
    public SwitchButton f52217D;

    /* renamed from: D1 */
    public View f52218D1;

    /* renamed from: E */
    public RelativeLayout f52219E;

    /* renamed from: E1 */
    public GroupMembersHorizontalAdapter f52220E1;

    /* renamed from: F */
    public RelativeLayout f52221F;

    /* renamed from: F1 */
    public RecyclerView f52222F1;

    /* renamed from: G */
    public RelativeLayout f52223G;

    /* renamed from: H */
    public RelativeLayout f52225H;

    /* renamed from: H1 */
    public String f52226H1;

    /* renamed from: I */
    public RelativeLayout f52227I;

    /* renamed from: I1 */
    public String f52228I1;

    /* renamed from: J */
    public RelativeLayout f52229J;

    /* renamed from: K */
    public TextView f52231K;

    /* renamed from: K1 */
    public boolean f52232K1;

    /* renamed from: L */
    public SwitchButton f52233L;

    /* renamed from: L1 */
    public boolean f52234L1;

    /* renamed from: M */
    public RelativeLayout f52235M;

    /* renamed from: M1 */
    public boolean f52236M1;

    /* renamed from: N */
    public SwitchButton f52237N;

    /* renamed from: O */
    public View f52239O;

    /* renamed from: P */
    public SwitchButton f52241P;

    /* renamed from: P0 */
    public RelativeLayout f52242P0;

    /* renamed from: Q */
    public RelativeLayout f52244Q;

    /* renamed from: R */
    public RelativeLayout f52245R;

    /* renamed from: S */
    public RelativeLayout f52246S;

    /* renamed from: T */
    public TextView f52247T;

    /* renamed from: U */
    public TextView f52248U;

    /* renamed from: V */
    public RelativeLayout f52249V;

    /* renamed from: V0 */
    public TextView f52250V0;

    /* renamed from: W */
    public SwitchButton f52251W;

    /* renamed from: X */
    public TextView f52253X;

    /* renamed from: Y */
    public View f52255Y;

    /* renamed from: Y0 */
    public RelativeLayout f52256Y0;

    /* renamed from: Z */
    public TextView f52257Z;

    /* renamed from: Z0 */
    public SwitchButton f52258Z0;

    /* renamed from: a */
    public LoaderManager f52259a;

    /* renamed from: a0 */
    public RelativeLayout f52260a0;

    /* renamed from: a1 */
    public RelativeLayout f52261a1;

    /* renamed from: b */
    public Group f52262b;

    /* renamed from: b0 */
    public RelativeLayout f52263b0;

    /* renamed from: b1 */
    public SwitchButton f52264b1;

    /* renamed from: c */
    public GroupAuth f52265c;

    /* renamed from: c0 */
    public RelativeLayout f52266c0;

    /* renamed from: c1 */
    public RelativeLayout f52267c1;

    /* renamed from: d */
    public GroupViewModel f52268d;

    /* renamed from: d1 */
    public SwitchButton f52269d1;

    /* renamed from: e */
    public TopicDetailViewModel f52270e;

    /* renamed from: e1 */
    public RelativeLayout f52271e1;

    /* renamed from: f */
    public Button f52272f;

    /* renamed from: f1 */
    public SwitchButton f52273f1;

    /* renamed from: g */
    public Button f52274g;

    /* renamed from: g1 */
    public RelativeLayout f52275g1;

    /* renamed from: h */
    public TextView f52276h;

    /* renamed from: h1 */
    public SwitchButton f52277h1;

    /* renamed from: i */
    public View f52278i;

    /* renamed from: i1 */
    public RelativeLayout f52279i1;

    /* renamed from: j */
    public TextView f52280j;

    /* renamed from: j1 */
    public RelativeLayout f52281j1;

    /* renamed from: k */
    public View f52282k;

    /* renamed from: k1 */
    public RelativeLayout f52283k1;

    /* renamed from: l */
    public SwitchButton f52284l;

    /* renamed from: l1 */
    public SwitchButton f52285l1;

    /* renamed from: m */
    public View f52286m;

    /* renamed from: m1 */
    public RelativeLayout f52287m1;

    /* renamed from: n */
    public SwitchButton f52288n;

    /* renamed from: n1 */
    public RelativeLayout f52289n1;

    /* renamed from: o */
    public View f52290o;

    /* renamed from: o1 */
    public SwitchButton f52291o1;

    /* renamed from: p */
    public View f52292p;

    /* renamed from: q */
    public ShapeableImageView f52294q;

    /* renamed from: q1 */
    public RelativeLayout f52295q1;

    /* renamed from: r */
    public TextView f52296r;

    /* renamed from: r1 */
    public RelativeLayout f52297r1;

    /* renamed from: s */
    public TextView f52298s;

    /* renamed from: s1 */
    public RelativeLayout f52299s1;

    /* renamed from: t */
    public TextView f52300t;

    /* renamed from: t1 */
    public TextView f52301t1;

    /* renamed from: u */
    public TextView f52302u;

    /* renamed from: u1 */
    public TextView f52303u1;

    /* renamed from: v */
    public TextView f52304v;

    /* renamed from: v1 */
    public View f52305v1;

    /* renamed from: w */
    public TextView f52306w;

    /* renamed from: w1 */
    public SwitchButton f52307w1;

    /* renamed from: x */
    public boolean f52308x;

    /* renamed from: x1 */
    public TextView f52309x1;

    /* renamed from: y */
    public boolean f52310y;

    /* renamed from: y1 */
    public View f52311y1;

    /* renamed from: z */
    public C14147i f52312z;

    /* renamed from: z1 */
    public TextView f52313z1;

    /* renamed from: W0 */
    public SimpleDateFormat f52252W0 = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    /* renamed from: X0 */
    public TimePickerView f52254X0 = null;

    /* renamed from: p1 */
    public boolean f52293p1 = false;

    /* renamed from: G1 */
    public int f52224G1 = 5;

    /* renamed from: J1 */
    public List<GroupMember> f52230J1 = new ArrayList();

    /* renamed from: N1 */
    public float f52238N1 = 18.5f;

    /* renamed from: O1 */
    public DataLoader.OnCompleteListener f52240O1 = new C14991l();

    /* renamed from: P1 */
    public int f52243P1 = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$a */
    public class C14958a implements TextView.OnEditorActionListener {
        public C14958a() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$a0 */
    public class C14959a0 implements GroupManager.InterfaceC13817p {
        public C14959a0() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13817p
        /* renamed from: a */
        public boolean mo53089a(Group dull, Group edge) {
            if (dull == null) {
                return false;
            }
            dull.setName(edge.getName());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$a1 */
    public class ViewOnClickListenerC14960a1 implements View.OnClickListener {
        public ViewOnClickListenerC14960a1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupProfileEditorActivity.this.m58077e7();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$b */
    public class C14961b implements CompoundButton.OnCheckedChangeListener {
        public C14961b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.m57923A8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$b0 */
    public class C14962b0 implements TextView.OnEditorActionListener {
        public C14962b0() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$b1 */
    public class C14963b1 implements TextView.OnEditorActionListener {
        public C14963b1() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$c */
    public class C14964c implements TextView.OnEditorActionListener {
        public C14964c() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$c0 */
    public class C14965c0 implements CompoundButton.OnCheckedChangeListener {
        public C14965c0() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.m58098r9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$c1 */
    public class ViewOnClickListenerC14966c1 implements View.OnClickListener {
        public ViewOnClickListenerC14966c1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C6335d.m22919d().m23008u().mo22909i(GroupProfileEditorActivity.f52179Q1, "onClick rl_moduleSetup...");
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, GroupProfileEditorActivity.this.f52262b);
            CommunityModuleSetupActivity.m56593f5(GroupProfileEditorActivity.this, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$d */
    public class C14967d implements CompoundButton.OnCheckedChangeListener {
        public C14967d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.f52310y = true;
            GroupProfileEditorActivity.this.m57927C8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$d0 */
    public class C14968d0 implements TextView.OnEditorActionListener {
        public C14968d0() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$d1 */
    public class C14969d1 implements CompoundButton.OnCheckedChangeListener {
        public C14969d1() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            GroupProfileEditorActivity.this.f52250V0.setText(GroupProfileEditorActivity.this.f52252W0.format(Long.valueOf(jCurrentTimeMillis)));
            int i11 = 0;
            if (isChecked) {
                GroupProfileEditorActivity.this.f52242P0.setVisibility(0);
            } else {
                GroupProfileEditorActivity.this.f52242P0.setVisibility(8);
            }
            if (GroupProfileEditorActivity.this.f52262b.getSign_ban() != 1) {
                i11 = 1;
            }
            GroupProfileEditorActivity.this.f52310y = true;
            GroupProfileEditorActivity.this.m57983c9(jCurrentTimeMillis, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$e */
    public class ViewOnClickListenerC14970e implements View.OnClickListener {
        public ViewOnClickListenerC14970e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupProfileEditorActivity.this.m58052N8();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$e0 */
    public class C14971e0 implements CompoundButton.OnCheckedChangeListener {
        public C14971e0() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.m58100s9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$e1 */
    public class C14972e1 implements C23499c.e {
        public C14972e1() {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: a */
        public void mo56616a(int month) {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: b */
        public void mo56617b(int year) {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: c */
        public void mo56618c(int day) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$f */
    public class ViewOnClickListenerC14973f implements View.OnClickListener {
        public ViewOnClickListenerC14973f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupProfileEditorActivity.this.m57965U8();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$f0 */
    public class C14974f0 implements TextView.OnEditorActionListener {
        public C14974f0() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$f1 */
    public class C14975f1 implements TimePickerView.InterfaceC23491b {
        public C14975f1() {
        }

        @Override // com.chaoxing.pickerview.TimePickerView.InterfaceC23491b
        /* renamed from: M */
        public void mo56619M(Date date, View v11) {
            if (date.getTime() < System.currentTimeMillis()) {
                GroupProfileEditorActivity groupProfileEditorActivity = GroupProfileEditorActivity.this;
                C6518a.m23606k(groupProfileEditorActivity, groupProfileEditorActivity.getString(C8207R.string.pcenter_groupsetting_browseModestartTime)).m23623s();
            } else {
                GroupProfileEditorActivity groupProfileEditorActivity2 = GroupProfileEditorActivity.this;
                groupProfileEditorActivity2.m57992g7(date, groupProfileEditorActivity2.f52250V0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$g */
    public class C14976g extends C16007e.e {
        public C14976g() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_positive;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            GroupProfileEditorActivity.this.f52248U.setText(C8207R.string.topic_body_order_positive);
            GroupProfileEditorActivity.this.m58078e8(type);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$g0 */
    public class ViewOnClickListenerC14977g0 implements View.OnClickListener {
        public ViewOnClickListenerC14977g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, GroupProfileEditorActivity.this.f52262b);
            C8107h.m31046a(GroupProfileEditorActivity.this, TopicTagsInfoFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$g1 */
    public class ViewOnClickListenerC14978g1 implements View.OnClickListener {
        public ViewOnClickListenerC14978g1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (GroupProfileEditorActivity.this.f52232K1) {
                GroupProfileEditorActivity.this.f52232K1 = false;
                GroupProfileEditorActivity groupProfileEditorActivity = GroupProfileEditorActivity.this;
                groupProfileEditorActivity.m58048I8(C8207R.drawable.mission_group_open, groupProfileEditorActivity.f52309x1);
                GroupProfileEditorActivity groupProfileEditorActivity2 = GroupProfileEditorActivity.this;
                groupProfileEditorActivity2.m58057Q7(groupProfileEditorActivity2.f52309x1, 66, 0, 0);
                GroupProfileEditorActivity.this.f52311y1.setVisibility(8);
            } else {
                GroupProfileEditorActivity.this.f52232K1 = true;
                GroupProfileEditorActivity groupProfileEditorActivity3 = GroupProfileEditorActivity.this;
                groupProfileEditorActivity3.m58048I8(C8207R.drawable.mission_group_close, groupProfileEditorActivity3.f52309x1);
                GroupProfileEditorActivity groupProfileEditorActivity4 = GroupProfileEditorActivity.this;
                groupProfileEditorActivity4.m58057Q7(groupProfileEditorActivity4.f52309x1, 50, 15, 0);
                GroupProfileEditorActivity.this.f52311y1.setVisibility(0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$h */
    public class C14979h extends C16007e.e {
        public C14979h() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_invert;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            GroupProfileEditorActivity.this.f52248U.setText(C8207R.string.topic_body_order_invert);
            GroupProfileEditorActivity.this.m58078e8(type);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$h0 */
    public class C14980h0 implements CompoundButton.OnCheckedChangeListener {
        public C14980h0() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.f52310y = true;
            GroupProfileEditorActivity.this.m58013o9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$h1 */
    public class ViewOnClickListenerC14981h1 implements View.OnClickListener {
        public ViewOnClickListenerC14981h1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (GroupProfileEditorActivity.this.f52236M1) {
                GroupProfileEditorActivity.this.f52236M1 = false;
                GroupProfileEditorActivity groupProfileEditorActivity = GroupProfileEditorActivity.this;
                groupProfileEditorActivity.m58048I8(C8207R.drawable.mission_group_open, groupProfileEditorActivity.f52313z1);
                GroupProfileEditorActivity groupProfileEditorActivity2 = GroupProfileEditorActivity.this;
                groupProfileEditorActivity2.m58057Q7(groupProfileEditorActivity2.f52313z1, 66, 0, 0);
                GroupProfileEditorActivity.this.f52211A1.setVisibility(8);
            } else {
                GroupProfileEditorActivity.this.f52236M1 = true;
                GroupProfileEditorActivity groupProfileEditorActivity3 = GroupProfileEditorActivity.this;
                groupProfileEditorActivity3.m58048I8(C8207R.drawable.mission_group_close, groupProfileEditorActivity3.f52313z1);
                GroupProfileEditorActivity groupProfileEditorActivity4 = GroupProfileEditorActivity.this;
                groupProfileEditorActivity4.m58057Q7(groupProfileEditorActivity4.f52313z1, 50, 15, 0);
                GroupProfileEditorActivity.this.f52211A1.setVisibility(0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$i */
    public class C14982i extends C16007e.e {
        public C14982i() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_parise;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            GroupProfileEditorActivity.this.f52248U.setText(C8207R.string.topic_body_order_parise);
            GroupProfileEditorActivity.this.m58078e8(type);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$i0 */
    public class C14983i0 implements CompoundButton.OnCheckedChangeListener {
        public C14983i0() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.f52310y = true;
            GroupProfileEditorActivity.this.m58096q9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$i1 */
    public class ViewOnClickListenerC14984i1 implements View.OnClickListener {
        public ViewOnClickListenerC14984i1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C6335d.m22919d().m23008u().mo22909i(GroupProfileEditorActivity.f52179Q1, "onClickPermissionSet...");
            Intent intent = new Intent(GroupProfileEditorActivity.this, (Class<?>) GroupPermissionActivity.class);
            intent.putExtra("group", GroupProfileEditorActivity.this.f52262b);
            GroupProfileEditorActivity.this.startActivityForResult(intent, 61218);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$j */
    public class DialogInterfaceOnClickListenerC14985j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14985j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupProfileEditorActivity.this.m58062S6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$j0 */
    public class C14986j0 implements TextView.OnEditorActionListener {
        public C14986j0() {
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$j1 */
    public class ViewOnClickListenerC14987j1 implements View.OnClickListener {
        public ViewOnClickListenerC14987j1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View pView) {
            NBSActionInstrumentation.onClickEventEnter(pView);
            GroupProfileEditorActivity.this.m58028u9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$k */
    public class ViewOnClickListenerC14988k implements View.OnClickListener {
        public ViewOnClickListenerC14988k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View pView) {
            NBSActionInstrumentation.onClickEventEnter(pView);
            Bundle bundle = new Bundle();
            bundle.putInt("from", 9);
            bundle.putParcelable("group", GroupProfileEditorActivity.this.f52262b);
            C8107h.m31048c(GroupProfileEditorActivity.this, GroupProfileFragment.class, bundle, 35200);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$k0 */
    public class C14989k0 implements CompoundButton.OnCheckedChangeListener {
        public C14989k0() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.f52310y = true;
            GroupProfileEditorActivity.this.m58010n9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$k1 */
    public class C14990k1 implements LoaderManager.LoaderCallbacks<Result> {
        public C14990k1() {
        }

        public /* synthetic */ C14990k1(GroupProfileEditorActivity groupProfileEditorActivity, ViewOnClickListenerC14988k viewOnClickListenerC14988k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            GroupProfileEditorActivity.this.f52290o.setVisibility(8);
            GroupProfileEditorActivity.this.f52259a.destroyLoader(id2);
            if (id2 == 65468) {
                GroupProfileEditorActivity.this.m58080f7(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65468) {
                DataLoader dataLoader = new DataLoader(GroupProfileEditorActivity.this, args);
                dataLoader.setOnCompleteListener(GroupProfileEditorActivity.this.f52240O1);
                return dataLoader;
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$l */
    public class C14991l implements DataLoader.OnCompleteListener {
        public C14991l() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            if (loaderId == 65468) {
                DataParser.parseResultStatus(applicationContext, result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$l0 */
    public class ViewOnClickListenerC14992l0 implements View.OnClickListener {
        public ViewOnClickListenerC14992l0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupProfileEditorActivity.this.m58059R6();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$l1 */
    public class C14993l1 implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C14993l1() {
        }

        public /* synthetic */ C14993l1(GroupProfileEditorActivity groupProfileEditorActivity, ViewOnClickListenerC14988k viewOnClickListenerC14988k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            GroupProfileEditorActivity.this.f52259a.destroyLoader(65443);
            GroupProfileEditorActivity.this.f52290o.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = GroupProfileEditorActivity.this.getString(C8207R.string.message_dismiss_group_error);
                }
                C6518a.m23606k(GroupProfileEditorActivity.this, errorMsg).m23623s();
                return;
            }
            GroupManager groupManagerM53092I = GroupManager.m53092I(GroupProfileEditorActivity.this);
            GroupProfileEditorActivity groupProfileEditorActivity = GroupProfileEditorActivity.this;
            groupManagerM53092I.m53155t(groupProfileEditorActivity, groupProfileEditorActivity.f52262b);
            GroupProfileEditorActivity.this.f52262b.setStatus_join(1);
            GroupProfileEditorActivity.this.f52262b.setMem_count(GroupProfileEditorActivity.this.f52262b.getMem_count() - 1);
            C6518a.m23606k(GroupProfileEditorActivity.this, data.getMsg()).m23623s();
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isQuit", true);
            intent.putExtra("data", bundle);
            GroupProfileEditorActivity.this.setResult(-1, intent);
            GroupProfileEditorActivity.this.finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65443) {
                return new DepDataLoader(GroupProfileEditorActivity.this, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$m */
    public class C14994m implements TextView.OnEditorActionListener {
        public C14994m() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$m0 */
    public class C14995m0 extends C26058b {
        public C14995m0() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            GroupProfileEditorActivity.this.f52290o.setVisibility(8);
            if (((Integer) obj).intValue() == 1) {
                C6518a.m23606k(GroupProfileEditorActivity.this, "同步成功").m23623s();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            GroupProfileEditorActivity.this.f52290o.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$m1 */
    public class C14996m1 implements LoaderManager.LoaderCallbacks<TData<Group>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$m1$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                GroupProfileEditorActivity.this.m58000j7();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C14996m1() {
        }

        public /* synthetic */ C14996m1(GroupProfileEditorActivity groupProfileEditorActivity, ViewOnClickListenerC14988k viewOnClickListenerC14988k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<Group>> loader, TData<Group> data) {
            GroupProfileEditorActivity.this.f52290o.setVisibility(8);
            GroupProfileEditorActivity.this.f52290o.setVisibility(8);
            GroupProfileEditorActivity.this.f52259a.destroyLoader(65440);
            if (data.getResult() != 1) {
                GroupProfileEditorActivity.this.f52292p.setVisibility(0);
                GroupProfileEditorActivity.this.f52292p.setOnClickListener(new a());
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "小组信息获取失败";
                }
                C6518a.m23606k(GroupProfileEditorActivity.this, errorMsg).m23623s();
                return;
            }
            GroupProfileEditorActivity.this.f52262b = data.getData();
            GroupProfileEditorActivity groupProfileEditorActivity = GroupProfileEditorActivity.this;
            groupProfileEditorActivity.f52265c = groupProfileEditorActivity.f52262b.getGroupAuth();
            if (GroupProfileEditorActivity.this.f52265c == null) {
                GroupProfileEditorActivity.this.f52265c = new GroupAuth();
                GroupProfileEditorActivity.this.f52262b.setGroupAuth(GroupProfileEditorActivity.this.f52265c);
            }
            GroupProfileEditorActivity.this.f52308x = false;
            GroupProfileEditorActivity.this.f52293p1 = true;
            GroupProfileEditorActivity.this.m57947K8();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<Group>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65440) {
                return new DepDataLoader(GroupProfileEditorActivity.this, args, Group.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<Group>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$n */
    public class C14997n implements CompoundButton.OnCheckedChangeListener {
        public C14997n() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.f52310y = true;
            GroupProfileEditorActivity.this.m58085h9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$n0 */
    public class C14998n0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f52355a;

        public C14998n0(final String val$uid) {
            this.f52355a = val$uid;
        }

        /* renamed from: a */
        public Void m58109a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C8717g0.m33312u0(GroupProfileEditorActivity.this.getApplicationContext()).m33358b1(this.f52355a)) {
                try {
                    EMClient.getInstance().groupManager().joinGroup(this.f52355a);
                } catch (HyphenateException e11) {
                    e11.printStackTrace();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM58109a = m58109a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM58109a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$n1 */
    public class C14999n1 implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C14999n1() {
        }

        public /* synthetic */ C14999n1(GroupProfileEditorActivity groupProfileEditorActivity, ViewOnClickListenerC14988k viewOnClickListenerC14988k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            GroupProfileEditorActivity.this.f52259a.destroyLoader(65442);
            GroupProfileEditorActivity.this.f52290o.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = GroupProfileEditorActivity.this.getString(C8207R.string.message_quit_group_error);
                }
                C6518a.m23606k(GroupProfileEditorActivity.this, errorMsg).m23623s();
                return;
            }
            GroupManager groupManagerM53092I = GroupManager.m53092I(GroupProfileEditorActivity.this);
            GroupProfileEditorActivity groupProfileEditorActivity = GroupProfileEditorActivity.this;
            groupManagerM53092I.m53155t(groupProfileEditorActivity, groupProfileEditorActivity.f52262b);
            EventBus.getDefault().post(new C14131c0("", 2));
            GroupProfileEditorActivity.this.f52262b.setStatus_join(0);
            GroupProfileEditorActivity.this.f52262b.setMem_count(GroupProfileEditorActivity.this.f52262b.getMem_count() - 1);
            C6518a.m23606k(GroupProfileEditorActivity.this, data.getMsg()).m23623s();
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isQuit", true);
            intent.putExtra("data", bundle);
            GroupProfileEditorActivity.this.setResult(-1, intent);
            GroupProfileEditorActivity.this.finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65442) {
                return new DepDataLoader(GroupProfileEditorActivity.this, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$o */
    public class C15000o implements TextView.OnEditorActionListener {
        public C15000o() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$o0 */
    public class C15001o0 implements TextView.OnEditorActionListener {
        public C15001o0() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$o1 */
    public class C15002o1 implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public int f52360a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$o1$a */
        public class a implements GroupManager.InterfaceC13817p {
            public a() {
            }

            @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13817p
            /* renamed from: a */
            public boolean mo53089a(Group dull, Group edge) {
                if (dull == null) {
                    return false;
                }
                dull.setLogo_img(edge.getLogo_img());
                return true;
            }
        }

        public C15002o1(int loaderId) {
            this.f52360a = loaderId;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            GroupProfileEditorActivity.this.f52259a.destroyLoader(this.f52360a);
            if (C26117w.m106865q(data.getRawData())) {
                C6518a.m23606k(GroupProfileEditorActivity.this, data.getMessage()).m23623s();
                GroupProfileEditorActivity.this.f52290o.setVisibility(8);
                GroupProfileEditorActivity.this.m57947K8();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(data.getRawData());
                if (jSONObject.optInt("result") != 1) {
                    C6518a.m23606k(GroupProfileEditorActivity.this, jSONObject.optString("errorMsg")).m23623s();
                    GroupProfileEditorActivity.this.f52290o.setVisibility(8);
                    GroupProfileEditorActivity.this.m57947K8();
                    return;
                }
                GroupProfileEditorActivity.this.f52308x = true;
                C6518a.m23606k(GroupProfileEditorActivity.this, jSONObject.optString("msg")).m23623s();
                GroupProfileEditorActivity.this.m58000j7();
                GroupProfileEditorActivity.this.f52290o.setVisibility(8);
                if (loader.getId() == 65465) {
                    if (GroupProfileEditorActivity.this.f52262b.getAttention() == 1) {
                        GroupManager.m53092I(GroupProfileEditorActivity.this).m53134f0(GroupProfileEditorActivity.this.f52262b.getId());
                    } else {
                        GroupManager.m53092I(GroupProfileEditorActivity.this).m53126W();
                    }
                }
                if (this.f52360a != 65456) {
                    return;
                }
                GroupImage groupImageM58103x7 = GroupProfileEditorActivity.this.m58103x7(jSONObject.optJSONObject("data").getString("logo"));
                if (groupImageM58103x7 != null) {
                    GroupProfileEditorActivity.this.f52262b.setLogo_img(groupImageM58103x7);
                    GroupManager groupManagerM53092I = GroupManager.m53092I(GroupProfileEditorActivity.this);
                    GroupProfileEditorActivity groupProfileEditorActivity = GroupProfileEditorActivity.this;
                    groupManagerM53092I.m53153r0(groupProfileEditorActivity, groupProfileEditorActivity.f52262b, new a());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                GroupProfileEditorActivity.this.f52290o.setVisibility(8);
                GroupProfileEditorActivity.this.m57947K8();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65447) {
                return new DataLoader(GroupProfileEditorActivity.this, args);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$p */
    public class C15003p implements CompoundButton.OnCheckedChangeListener {
        public C15003p() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.f52310y = true;
            GroupProfileEditorActivity.this.m58073b9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$p0 */
    public class C15004p0 implements CompoundButton.OnCheckedChangeListener {
        public C15004p0() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.m58079e9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$p1 */
    public class C15005p1 implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public int f52365a;

        public C15005p1(int loaderId) {
            this.f52365a = loaderId;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            GroupProfileEditorActivity.this.f52259a.destroyLoader(this.f52365a);
            if (C26117w.m106865q(data.getRawData())) {
                C6518a.m23606k(GroupProfileEditorActivity.this, data.getMessage()).m23623s();
                GroupProfileEditorActivity.this.f52290o.setVisibility(8);
                GroupProfileEditorActivity.this.m57947K8();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(data.getRawData());
                if (jSONObject.optInt("result") != 1) {
                    C6518a.m23606k(GroupProfileEditorActivity.this, jSONObject.optString("errorMsg")).m23623s();
                    GroupProfileEditorActivity.this.f52290o.setVisibility(8);
                    GroupProfileEditorActivity.this.m57947K8();
                    return;
                }
                GroupProfileEditorActivity.this.f52308x = true;
                C6518a.m23606k(GroupProfileEditorActivity.this, jSONObject.optString("msg")).m23623s();
                if (loader.getId() == 65464) {
                    C14108f0.m54197h().m54210e(GroupProfileEditorActivity.this.f52262b.getId(), GroupProfileEditorActivity.this.f52262b.getShowPic() == 0 ? 1 : 0);
                } else if (loader.getId() == 65466) {
                    EventBus.getDefault().post(new C40739b(GroupProfileEditorActivity.this.f52262b.getShowChatRoom() == 0 ? 1 : 0));
                } else if (loader.getId() == 1047056) {
                    EventBus.getDefault().post(new C40742e(GroupProfileEditorActivity.this.f52262b.getIsShowCompanyValue() == 0 ? 1 : 0));
                } else if (loader.getId() == 1047057) {
                    EventBus.getDefault().post(new C40741d(GroupProfileEditorActivity.this.f52262b.getIsShowCircleCloud() == 0 ? 1 : 0));
                } else if (loader.getId() == 1047058) {
                    if (GroupProfileEditorActivity.this.f52262b.getIsShowCircleChat() == 0 && TextUtils.isEmpty(GroupProfileEditorActivity.this.f52262b.getGroupChatId())) {
                        GroupProfileEditorActivity.this.m57976Z6();
                    } else {
                        EventBus.getDefault().post(new C40740c(GroupProfileEditorActivity.this.f52262b.getIsShowCircleChat() == 0 ? 1 : 0));
                    }
                } else if (loader.getId() == 1047059) {
                    EventBus.getDefault().post(new C40741d(GroupProfileEditorActivity.this.f52262b.getIsShowPrice() == 0 ? 1 : 0));
                } else if (loader.getId() == 61417) {
                    EventBus.getDefault().post(new C40754q(GroupProfileEditorActivity.this.f52262b.getTopicNeedCheck() == 0 ? 1 : 0));
                }
                if (loader.getId() == 65465) {
                    if (GroupProfileEditorActivity.this.f52262b.getAttention() == 1) {
                        GroupManager.m53092I(GroupProfileEditorActivity.this).m53134f0(GroupProfileEditorActivity.this.f52262b.getId());
                    } else {
                        GroupManager.m53092I(GroupProfileEditorActivity.this).m53126W();
                    }
                }
                GroupProfileEditorActivity.this.m58000j7();
                loader.getId();
            } catch (Exception e11) {
                e11.printStackTrace();
                GroupProfileEditorActivity.this.f52290o.setVisibility(8);
                GroupProfileEditorActivity.this.m57947K8();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 65441 && id2 != 65444 && id2 != 65445 && id2 != 65446 && id2 != 65464 && id2 != 65465 && id2 != 65466 && id2 != 65467 && id2 != 61417 && id2 != 65448 && id2 != 65449 && id2 != 1047056 && id2 != 1047057 && id2 != 1047058 && id2 != 1047059 && id2 != 1047059) {
                return null;
            }
            return new DataLoader(GroupProfileEditorActivity.this, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$q */
    public class C15006q implements TextView.OnEditorActionListener {
        public C15006q() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$q0 */
    public class C15007q0 implements TextView.OnEditorActionListener {
        public C15007q0() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$r */
    public class C15008r implements CompoundButton.OnCheckedChangeListener {
        public C15008r() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.f52310y = true;
            GroupProfileEditorActivity.this.m58092m9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$r0 */
    public class ViewOnClickListenerC15009r0 implements View.OnClickListener {
        public ViewOnClickListenerC15009r0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, GroupProfileEditorActivity.this.f52262b);
            C8107h.m31046a(GroupProfileEditorActivity.this, ReviewReminderSettingsFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$s */
    public class ViewOnClickListenerC15010s implements View.OnClickListener {
        public ViewOnClickListenerC15010s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupProfileEditorActivity.this.m58065U6();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$s0 */
    public class C15011s0 implements CompoundButton.OnCheckedChangeListener {
        public C15011s0() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.m58015p9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$t */
    public class C15012t implements TextView.OnEditorActionListener {
        public C15012t() {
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$t0 */
    public class ViewOnClickListenerC15013t0 implements View.OnClickListener {
        public ViewOnClickListenerC15013t0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, GroupProfileEditorActivity.this.f52262b);
            C8107h.m31046a(GroupProfileEditorActivity.this, TopicDeleteCauseFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$u */
    public class C15014u implements CompoundButton.OnCheckedChangeListener {
        public C15014u() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.m58024t9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$u0 */
    public class C15015u0 implements TextView.OnEditorActionListener {
        public C15015u0() {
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$v */
    public class ViewOnClickListenerC15016v implements View.OnClickListener {
        public ViewOnClickListenerC15016v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View pView) {
            NBSActionInstrumentation.onClickEventEnter(pView);
            GroupProfileEditorActivity.this.m57950L8(new Date(GroupProfileEditorActivity.this.f52262b.getSign_ban_startTime()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$v0 */
    public class C15017v0 implements CompoundButton.OnCheckedChangeListener {
        public C15017v0() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.m57974Y8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$w */
    public class C15018w implements TextView.OnEditorActionListener {
        public C15018w() {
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$w0 */
    public class ViewOnClickListenerC15019w0 implements View.OnClickListener {
        public ViewOnClickListenerC15019w0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupProfileEditorActivity.this.m57959S8();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$x */
    public class C15020x implements CompoundButton.OnCheckedChangeListener {
        public C15020x() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            GroupProfileEditorActivity.this.m58003k9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$x0 */
    public class C15021x0 implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ long f52382a;

        /* renamed from: b */
        public final /* synthetic */ DialogC15930t1 f52383b;

        public C15021x0(final long val$time, final DialogC15930t1 val$v) {
            this.f52382a = val$time;
            this.f52383b = val$v;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            String str;
            C6784m.m24779o(GroupProfileEditorActivity.this.f52290o, false);
            if (stringTData == null) {
                return;
            }
            if (stringTData.getResult() != 1) {
                C6518a.m23606k(GroupProfileEditorActivity.this, stringTData.getErrorMsg()).m23623s();
                return;
            }
            boolean zEquals = Locale.getDefault().getLanguage().equals(SocializeProtocolConstants.PROTOCOL_KEY_EN);
            if (DateUtils.isThisTime(new Date(this.f52382a), C17202j.f61501f)) {
                str = new SimpleDateFormat(zEquals ? "MM.dd" : "MM月dd日", Locale.getDefault()).format(new Date(this.f52382a));
            } else {
                str = new SimpleDateFormat(zEquals ? "yyyy.MM.dd" : "yyyy年MM月dd日", Locale.getDefault()).format(new Date(this.f52382a));
            }
            DialogC15930t1 dialogC15930t1 = this.f52383b;
            if (dialogC15930t1 != null) {
                dialogC15930t1.m61522m(GroupProfileEditorActivity.this.getString(C8207R.string.invitation_code_valid_before, str));
            }
            if (GroupProfileEditorActivity.this.f52262b != null) {
                GroupProfileEditorActivity.this.f52262b.setExpireTime(this.f52382a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$y */
    public class ViewOnClickListenerC15022y implements View.OnClickListener {
        public ViewOnClickListenerC15022y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (GroupProfileEditorActivity.this.m58083h7()) {
                GroupProfileEditorActivity.this.m57976Z6();
            } else {
                GroupProfileEditorActivity.this.m58056P8();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$y0 */
    public class DialogInterfaceOnClickListenerC15023y0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15023y0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            GroupProfileEditorActivity.this.m58005l9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$z */
    public class DialogInterfaceOnClickListenerC15024z implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15024z() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupProfileEditorActivity.this.m57976Z6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileEditorActivity$z0 */
    public class DialogInterfaceOnClickListenerC15025z0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15025z0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            GroupProfileEditorActivity.this.m57947K8();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:3:0x0001, B:5:0x0016, B:7:0x001b, B:9:0x001f, B:11:0x0026, B:16:0x0031, B:18:0x0039, B:22:0x003f, B:26:0x0049, B:28:0x0051, B:30:0x0060, B:29:0x005b), top: B:35:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005b A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:3:0x0001, B:5:0x0016, B:7:0x001b, B:9:0x001f, B:11:0x0026, B:16:0x0031, B:18:0x0039, B:22:0x003f, B:26:0x0049, B:28:0x0051, B:30:0x0060, B:29:0x005b), top: B:35:0x0001 }] */
    /* renamed from: K7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void m57946K7() {
        boolean z11;
        int i11;
        try {
            C6335d.m22919d().m23008u().mo22909i(f52179Q1, "setDataNotify...");
            if (this.f52220E1 != null) {
                GroupAuth groupAuth = this.f52265c;
                if (groupAuth == null || this.f52262b == null) {
                    z11 = false;
                    ArrayList arrayList = new ArrayList();
                    i11 = !z11 ? 4 : 5;
                    if (this.f52230J1.size() <= i11) {
                        arrayList.addAll(this.f52230J1.subList(0, i11));
                    } else {
                        arrayList.addAll(this.f52230J1);
                    }
                    this.f52220E1.m57748C(arrayList, z11);
                } else {
                    z11 = true;
                    if (groupAuth.getModifyName() == 1 || this.f52265c.getAddMem() == 1) {
                        if (this.f52262b.getLimitAddMember() == 1 || C39327a.f143039q) {
                        }
                        ArrayList arrayList2 = new ArrayList();
                        if (!z11) {
                        }
                        if (this.f52230J1.size() <= i11) {
                        }
                        this.f52220E1.m57748C(arrayList2, z11);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: Y6 */
    private long m57973Y6(int day) {
        return day * 86400000;
    }

    private void initView() {
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "initView...");
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f52272f = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupProfileEditorActivity.m57990g5(this.f56408a, view);
            }
        });
        m58081f8();
        this.f52222F1 = (RecyclerView) findViewById(C8207R.id.recyclerView);
        this.f52244Q = (RelativeLayout) findViewById(C8207R.id.parentView);
        this.f52276h = (TextView) findViewById(C8207R.id.tvTitle);
        GroupAuth groupAuth = this.f52265c;
        if (groupAuth == null || !(groupAuth.getModifyName() == 1 || this.f52265c.getAddMem() == 1)) {
            this.f52276h.setText(getResources().getString(C8207R.string.pcenter_notes_group_topic_groupinfo));
        } else {
            this.f52276h.setText(getResources().getString(C8207R.string.grouplist_list_manage_setting));
        }
        m58067V6();
        this.f52278i = findViewById(C8207R.id.rlName);
        this.f52280j = (TextView) findViewById(C8207R.id.tvName);
        this.f52282k = findViewById(C8207R.id.rlValidate);
        this.f52284l = (SwitchButton) findViewById(C8207R.id.cbValidateSwitch);
        this.f52290o = findViewById(C8207R.id.viewLoading);
        this.f52292p = findViewById(C8207R.id.viewReload);
        this.f52296r = (TextView) findViewById(C8207R.id.btnQuit);
        Group group = this.f52262b;
        if (group != null && group.getLimitQuiteCircle() == 1) {
            this.f52296r.setVisibility(8);
        }
        this.f52286m = findViewById(C8207R.id.rlPublic);
        this.f52288n = (SwitchButton) findViewById(C8207R.id.cbPublicSwitch);
        this.f52227I = (RelativeLayout) findViewById(C8207R.id.rlQRCodeSlide);
        this.f52294q = (ShapeableImageView) findViewById(C8207R.id.ivAvatar);
        this.f52304v = (TextView) findViewById(C8207R.id.tvNameArrow);
        this.f52213B1 = findViewById(C8207R.id.ll_permission_settings);
        this.f52216C1 = findViewById(C8207R.id.ll_basicSetup);
        View viewFindViewById = findViewById(C8207R.id.ll_member_title);
        this.f52218D1 = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupProfileEditorActivity.m57970X4(this.f56431a, view);
            }
        });
        this.f52301t1 = (TextView) findViewById(C8207R.id.tv_speakers_content);
        this.f52303u1 = (TextView) findViewById(C8207R.id.tv_speaker_no);
        this.f52298s = (TextView) findViewById(C8207R.id.tv_member_count);
        this.f52306w = (TextView) findViewById(C8207R.id.tvGroupIntroduct_admin);
        this.f52231K = (TextView) findViewById(C8207R.id.tvSlideQRCodeText);
        this.f52229J = (RelativeLayout) findViewById(C8207R.id.rl_permission_set);
        this.f52302u = (TextView) findViewById(C8207R.id.tv_permission_content);
        this.f52300t = (TextView) findViewById(C8207R.id.tv_permission_no);
        this.f52223G = (RelativeLayout) findViewById(C8207R.id.rlGroupSetting_tj);
        this.f52225H = (RelativeLayout) findViewById(C8207R.id.rlGroupSetting_hd);
        this.f52210A = findViewById(C8207R.id.rlQRCodeVisible);
        this.f52212B = (SwitchButton) findViewById(C8207R.id.cbQRCodeVisible);
        this.f52214C = (RelativeLayout) findViewById(C8207R.id.rlShowGroupDynamic);
        this.f52217D = (SwitchButton) findViewById(C8207R.id.cbShowGroupDynamic);
        this.f52219E = (RelativeLayout) findViewById(C8207R.id.rlGroupChating);
        this.f52221F = (RelativeLayout) findViewById(C8207R.id.rlGroupChatRoomSetting);
        this.f52233L = (SwitchButton) findViewById(C8207R.id.cbGroupChatRoomVisible);
        this.f52235M = (RelativeLayout) findViewById(C8207R.id.rlDeleteNotCompanyMember);
        this.f52237N = (SwitchButton) findViewById(C8207R.id.cbDeleteNotCompanyMember);
        this.f52245R = (RelativeLayout) findViewById(C8207R.id.rlTopicDefaultSort);
        this.f52246S = (RelativeLayout) findViewById(C8207R.id.rlReplyDefaultSort);
        this.f52247T = (TextView) findViewById(C8207R.id.tv_text_TopicDefaultSort);
        this.f52248U = (TextView) findViewById(C8207R.id.tv_text_ReplyDefaultSort);
        this.f52239O = findViewById(C8207R.id.rlCheckTopic);
        this.f52241P = (SwitchButton) findViewById(C8207R.id.cbCheckTopic);
        this.f52305v1 = findViewById(C8207R.id.rlCheckTopicReply);
        this.f52307w1 = (SwitchButton) findViewById(C8207R.id.cbCheckTopicReply);
        this.f52249V = (RelativeLayout) findViewById(C8207R.id.rlQRCodeSwitch);
        this.f52251W = (SwitchButton) findViewById(C8207R.id.cbQRCodeSwitch);
        this.f52253X = (TextView) findViewById(C8207R.id.tvSwitchQRCodeText);
        this.f52255Y = findViewById(C8207R.id.rlTopicCheck);
        this.f52257Z = (TextView) findViewById(C8207R.id.tv_topic_check_count);
        this.f52260a0 = (RelativeLayout) findViewById(C8207R.id.rlGroupChating_notify);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rlGroup_zr);
        this.f52263b0 = relativeLayout;
        relativeLayout.setOnClickListener(new ViewOnClickListenerC14988k());
        this.f52266c0 = (RelativeLayout) findViewById(C8207R.id.rlCheckTopic_browseMode);
        this.f52215C0 = (SwitchButton) findViewById(C8207R.id.cbCheckTopic_browseMode);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(C8207R.id.rlCheckTopic_browseModeTime);
        this.f52242P0 = relativeLayout2;
        relativeLayout2.setOnClickListener(new ViewOnClickListenerC15016v());
        this.f52250V0 = (TextView) findViewById(C8207R.id.tv_text_browseMode_time);
        RelativeLayout relativeLayout3 = (RelativeLayout) findViewById(C8207R.id.rlHeadimgV_tag);
        this.f52256Y0 = relativeLayout3;
        relativeLayout3.setVisibility(8);
        this.f52258Z0 = (SwitchButton) findViewById(C8207R.id.cbHeadImgVisible_tag);
        this.f52261a1 = (RelativeLayout) findViewById(C8207R.id.rlHeadUnitVisible);
        this.f52264b1 = (SwitchButton) findViewById(C8207R.id.cbHeadUnitVisible);
        this.f52267c1 = (RelativeLayout) findViewById(C8207R.id.rl_group_cloudstorage);
        this.f52269d1 = (SwitchButton) findViewById(C8207R.id.cbCheckTopic_cloudstorage);
        this.f52271e1 = (RelativeLayout) findViewById(C8207R.id.rl_group_rating);
        this.f52273f1 = (SwitchButton) findViewById(C8207R.id.cbCheckTopic_rating);
        this.f52275g1 = (RelativeLayout) findViewById(C8207R.id.rl_group_groupchat);
        this.f52277h1 = (SwitchButton) findViewById(C8207R.id.cbCheckTopic_groupchat);
        RelativeLayout relativeLayout4 = (RelativeLayout) findViewById(C8207R.id.rl_group_groupchat_hint);
        this.f52279i1 = relativeLayout4;
        relativeLayout4.setVisibility(8);
        RelativeLayout relativeLayout5 = (RelativeLayout) findViewById(C8207R.id.rl_group_tag_manage);
        this.f52281j1 = relativeLayout5;
        relativeLayout5.setVisibility(8);
        this.f52281j1.setOnClickListener(new ViewOnClickListenerC14977g0());
        this.f52283k1 = (RelativeLayout) findViewById(C8207R.id.rl_needdelreasonsets);
        this.f52285l1 = (SwitchButton) findViewById(C8207R.id.cbCheckTopic_delete_cause);
        this.f52287m1 = (RelativeLayout) findViewById(C8207R.id.rlCheckTopic_delete_cause);
        this.f52289n1 = (RelativeLayout) findViewById(C8207R.id.rlCheckTopic_administrators);
        this.f52291o1 = (SwitchButton) findViewById(C8207R.id.cbCheckTopic_administrators);
        this.f52289n1.setVisibility(0);
        RelativeLayout relativeLayout6 = (RelativeLayout) findViewById(C8207R.id.rl_Remindset);
        this.f52295q1 = relativeLayout6;
        relativeLayout6.setOnClickListener(new ViewOnClickListenerC15009r0());
        this.f52297r1 = (RelativeLayout) findViewById(C8207R.id.rl_moduleSetup);
        Group group2 = this.f52262b;
        if (group2 == null || group2.getExtendType() != 1 || this.f52262b.getGroupAuth() == null || this.f52262b.getGroupAuth().getAddManager() != 1) {
            this.f52297r1.setVisibility(8);
        } else {
            this.f52297r1.setVisibility(0);
        }
        m58060R7();
        this.f52297r1.setOnClickListener(new ViewOnClickListenerC14966c1());
        this.f52299s1 = (RelativeLayout) findViewById(C8207R.id.rl_speakers_set);
        this.f52222F1.setLayoutManager(new GridLayoutManager(this, 5));
        GroupMembersHorizontalAdapter groupMembersHorizontalAdapter = new GroupMembersHorizontalAdapter(this);
        this.f52220E1 = groupMembersHorizontalAdapter;
        groupMembersHorizontalAdapter.m57750E(5);
        this.f52222F1.setAdapter(this.f52220E1);
        this.f52220E1.m57749D(new GroupMembersHorizontalAdapter.InterfaceC14907a() { // from class: com.chaoxing.mobile.group.ui.o1
            @Override // com.chaoxing.mobile.group.p230ui.GroupMembersHorizontalAdapter.InterfaceC14907a
            /* renamed from: a */
            public final void mo57754a(View view, int i11, GroupMember groupMember) {
                GroupProfileEditorActivity.m57995i5(this.f56434a, view, i11, groupMember);
            }
        });
    }

    /* renamed from: T8 */
    public final void m58064T8() {
        C35164d.m139658h(2);
        final CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.topiclist_quite);
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.p1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                customerDialog.dismiss();
            }
        });
        customerDialog.m24869N(getString(C8207R.string.grouplist_Quit), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.q1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                GroupProfileEditorActivity.m58020s5(this.f56524a, customerDialog, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: V6 */
    public final void m58067V6() {
        this.f52232K1 = true;
        this.f52234L1 = true;
        this.f52236M1 = true;
        this.f52309x1 = (TextView) findViewById(C8207R.id.tv_basicSetup);
        this.f52311y1 = findViewById(C8207R.id.ll_basicSetup_Layout);
        this.f52309x1.setOnClickListener(new ViewOnClickListenerC14978g1());
        this.f52313z1 = (TextView) findViewById(C8207R.id.tv_permissionSetting);
        this.f52211A1 = findViewById(C8207R.id.ll_permissionSetting_Layout);
        this.f52313z1.setOnClickListener(new ViewOnClickListenerC14981h1());
        this.f52311y1.setVisibility(0);
        this.f52211A1.setVisibility(0);
    }

    /* renamed from: r7 */
    public final void m58097r7() {
        C35164d.m139660j(1);
        String rankUrl = this.f52262b.getRankUrl();
        if (C26117w.m106867s(rankUrl)) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(rankUrl);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A8 */
    public void m57923A8() {
        int i11 = this.f52262b.getTopicNeedCheck() == 1 ? 0 : 1;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            m57947K8();
            C6518a.m23605j(this, C8207R.string.puid_null).m23623s();
            return;
        }
        String strM86694G8 = C21883s.m86694G8(puid, this.f52262b.getId(), this.f52262b.getBbsid(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86694G8);
        this.f52259a.destroyLoader(61417);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(61417, bundle, new C15005p1(61417));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C8 */
    public void m57927C8() {
        int i11 = this.f52262b.getReplyNeedCheck() == 1 ? 0 : 1;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            m57947K8();
            C6518a.m23605j(this, C8207R.string.puid_null).m23623s();
            return;
        }
        String strM86724I8 = C21883s.m86724I8(puid, this.f52262b.getBbsid(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86724I8);
        this.f52259a.destroyLoader(65449);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65449, bundle, new C15005p1(65449));
    }

    /* renamed from: D8 */
    private void m57930D8() {
        int i11 = this.f52262b.getMemberShowRank() == 1 ? 0 : 1;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            m57947K8();
            C6518a.m23605j(this, C8207R.string.puid_null).m23623s();
            return;
        }
        String strM86843Qc = C21883s.m86843Qc(puid, this.f52262b.getId(), this.f52262b.getBbsid(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86843Qc);
        this.f52259a.destroyLoader(61417);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(61417, bundle, new C15005p1(61417));
    }

    /* renamed from: E7 */
    private void m57933E7() {
        this.f52266c0.setOnClickListener(null);
        this.f52215C0.setOnCheckedChangeListener(null);
        if (this.f52265c.getShowSignbanSet() == 0) {
            this.f52266c0.setVisibility(8);
            this.f52242P0.setVisibility(8);
            return;
        }
        if (this.f52262b.getSign_ban() == 0) {
            this.f52215C0.setChecked(false);
            this.f52242P0.setVisibility(8);
        } else {
            this.f52215C0.setChecked(true);
            this.f52242P0.setVisibility(0);
        }
        this.f52215C0.setOnEditorActionListener(new C14963b1());
        this.f52215C0.setOnCheckedChangeListener(new C14969d1());
        this.f52250V0.setText(this.f52252W0.format(Long.valueOf(this.f52262b.getSign_ban_startTime())));
        this.f52266c0.setVisibility(0);
    }

    /* renamed from: G7 */
    private void m57938G7() {
        this.f52241P.setOnCheckedChangeListener(null);
        this.f52239O.setOnClickListener(null);
        if (this.f52265c.getShowTopicNeedCheck() == 0) {
            this.f52239O.setVisibility(8);
            this.f52295q1.setVisibility(8);
            return;
        }
        this.f52241P.setChecked(this.f52262b.getTopicNeedCheck() == 1);
        this.f52241P.setOnEditorActionListener(new C14958a());
        this.f52241P.setOnCheckedChangeListener(new C14961b());
        this.f52239O.setVisibility(0);
        if (this.f52262b.getTopicNeedCheck() == 1) {
            this.f52295q1.setVisibility(0);
        } else {
            this.f52295q1.setVisibility(8);
        }
    }

    /* renamed from: S7 */
    private void m57958S7() {
        Group group = this.f52262b;
        if (group != null) {
            if (!group.isShowMemberCount()) {
                C6784m.m24778n(this.f52298s, 8);
                return;
            }
            C6784m.m24777m(this.f52298s, this.f52262b.getS_memCount2() + "人");
            C6784m.m24778n(this.f52298s, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S8 */
    public void m57959S8() {
        if (C26117w.m106865q(this.f52262b.getQrcode_img())) {
            return;
        }
        final DialogC15930t1 dialogC15930t1 = new DialogC15930t1(this);
        dialogC15930t1.m61518i(this.f52262b);
        GroupAuth groupAuth = this.f52265c;
        if (groupAuth != null && (groupAuth.getModifyName() == 1 || this.f52265c.getAddMem() == 1)) {
            dialogC15930t1.m61521l(true, new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.y0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupProfileEditorActivity.m57960T4(this.f56775a, dialogC15930t1, view);
                }
            });
        }
        if (dialogC15930t1.isShowing()) {
            return;
        }
        dialogC15930t1.show();
    }

    /* renamed from: T6 */
    private void m57962T6() {
        this.f52259a.destroyLoader(65443);
        this.f52290o.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87287v1(AccountManager.m97946E().m97969F().getUid(), this.f52262b.getId()));
        this.f52259a.initLoader(65443, bundle, new C14993l1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U8 */
    public void m57965U8() {
        C16007e c16007e = new C16007e();
        c16007e.m61922c(this.f52262b.getReplyListOrderType());
        c16007e.m61921b(new C14976g()).m61926a(0).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C14979h()).m61926a(1).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C14982i()).m61926a(2).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61925f(this, this.f52244Q);
    }

    /* renamed from: W6 */
    private void m57969W6() {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(7);
        sourceData.setGroup(this.f52262b);
        C13449m.m51823M(this, sourceData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y8 */
    public void m57974Y8() {
        if (this.f52262b.getShowQrcode() == 0) {
            m58005l9();
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.topiclist_turnoffcode) + "\n" + getString(C8207R.string.topiclist_code_enable) + "\n" + getString(C8207R.string.topiclist_code_noRepler));
        customerDialog.setCancelable(false);
        customerDialog.m24869N(getString(C8207R.string.comment_closed), new DialogInterfaceOnClickListenerC15023y0());
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC15025z0());
        customerDialog.show();
    }

    /* renamed from: d9 */
    private void m57985d9() {
        int i11 = this.f52262b.getOnlyMgrScore() == 1 ? 0 : 1;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            m57947K8();
            C6518a.m23605j(this, C8207R.string.puid_null).m23623s();
            return;
        }
        String strM86829Pc = C21883s.m86829Pc(puid, this.f52262b.getId(), this.f52262b.getBbsid(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86829Pc);
        this.f52259a.destroyLoader(65448);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65448, bundle, new C15005p1(65448));
    }

    /* renamed from: f9 */
    private void m57989f9() {
        int i11 = this.f52262b.getOnlyManagerReply() == 1 ? 0 : 1;
        Group group = this.f52262b;
        String strM86743Jc = C21883s.m86743Jc((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52262b.getBbsid(), this.f52262b.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86743Jc);
        this.f52259a.destroyLoader(65445);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65445, bundle, new C15005p1(65446));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g7 */
    public void m57992g7(Date date, TextView textView) {
        textView.setText(this.f52252W0.format(date));
        m57983c9(date.getTime(), this.f52262b.getSign_ban());
    }

    /* renamed from: g9 */
    private void m57993g9() {
        int i11 = this.f52262b.getLockAdd() == 1 ? 0 : 1;
        Group group = this.f52262b;
        String strM86758Kc = C21883s.m86758Kc((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52262b.getBbsid(), this.f52262b.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86758Kc);
        this.f52259a.destroyLoader(65445);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65445, bundle, new C15005p1(65446));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j7 */
    public void m58000j7() {
        this.f52259a.destroyLoader(65440);
        this.f52292p.setVisibility(8);
        this.f52292p.setOnClickListener(null);
        this.f52290o.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86630C4(this.f52262b.getId(), this.f52262b.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), 256));
        this.f52259a.initLoader(65440, bundle, new C14996m1(this, null));
    }

    /* renamed from: k7 */
    private void m58002k7() {
        if (this.f52262b != null) {
            C6335d.m22919d().m23008u().mo22909i(f52179Q1, "loadMember...");
            int size = (this.f52230J1.size() / this.f52224G1) + 1;
            if (size == 1) {
                this.f52226H1 = "";
                this.f52228I1 = "";
            }
            this.f52268d.m52149b(this.f52262b.getId(), this.f52262b.getBbsid(), this.f52228I1, this.f52226H1, size, this.f52224G1).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.ui.a1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    GroupProfileEditorActivity.m57998j5(this.f55708a, (C32518b) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k9 */
    public void m58003k9() {
        int i11 = this.f52262b.getIsShow() == 0 ? 1 : 0;
        Group group = this.f52262b;
        String strM87119jd = C21883s.m87119jd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52262b.getBbsid(), this.f52262b.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87119jd);
        this.f52259a.destroyLoader(65441);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65441, bundle, new C15005p1(65444));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l9 */
    public void m58005l9() {
        int i11 = this.f52262b.getShowQrcode() == 1 ? 0 : 1;
        Group group = this.f52262b;
        String strM87134kd = C21883s.m87134kd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52262b.getBbsid(), this.f52262b.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87134kd);
        this.f52259a.destroyLoader(65447);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65447, bundle, new C15002o1(65447));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n9 */
    public void m58010n9() {
        int i11 = this.f52262b.getIsShowCircleChat() == 1 ? 0 : 1;
        Group group = this.f52262b;
        String strM87029dd = C21883s.m87029dd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52262b.getBbsid(), this.f52262b.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87029dd);
        this.f52259a.destroyLoader(f52203o2);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(f52203o2, bundle, new C15005p1(f52203o2));
    }

    /* renamed from: o7 */
    private void m58012o7() {
        Group group = this.f52262b;
        if (group == null || group.getClickMemberCount() != 1) {
            C6518a.m23606k(this, "当前功能正在维护中，暂不开放使用").m23623s();
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "onClickMemberList...");
        Intent intent = new Intent(this, (Class<?>) GroupInfoActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f52262b);
        bundle.putInt("from", GroupProfileFragment.f52392R);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 61411);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o9 */
    public void m58013o9() {
        int i11 = this.f52262b.getIsShowCircleCloud() == 1 ? 0 : 1;
        Group group = this.f52262b;
        String strM87044ed = C21883s.m87044ed((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52262b.getBbsid(), this.f52262b.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87044ed);
        this.f52259a.destroyLoader(f52202n2);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(f52202n2, bundle, new C15005p1(f52202n2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p9 */
    public void m58015p9() {
        GroupAuth groupAuth = this.f52265c;
        int i11 = 1;
        if (groupAuth != null && groupAuth.getShowDelReason() == 1) {
            i11 = 0;
        }
        Group group = this.f52262b;
        String strM87074gd = C21883s.m87074gd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52262b.getBbsid(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87074gd);
        this.f52259a.destroyLoader(65448);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65448, bundle, new C15005p1(65448));
    }

    /* renamed from: r8 */
    private void m58019r8() {
        if (this.f52265c.getModifyName() == 1 || this.f52265c.getAddMem() != 1 || this.f52262b.getShowQrcode() == 0) {
            this.f52227I.setVisibility(8);
        } else {
            this.f52249V.setVisibility(8);
            this.f52227I.setVisibility(0);
            this.f52231K.setText(this.f52262b.getInviteCode());
            this.f52227I.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.k1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupProfileEditorActivity.m57986e5(this.f56336a, view);
                }
            });
        }
        m58060R7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t9 */
    public void m58024t9() {
        int i11 = this.f52262b.getIsCheck() == 1 ? 0 : 1;
        Group group = this.f52262b;
        String strM87209pd = C21883s.m87209pd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52262b.getBbsid(), this.f52262b.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87209pd);
        this.f52259a.destroyLoader(65441);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65441, bundle, new C15005p1(65441));
    }

    /* renamed from: u7 */
    private void m58027u7() {
        this.f52296r.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupProfileEditorActivity.m57963U4(this.f56284a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m58028u9() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f52262b);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(this, (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra(C33665n.f128666z, selPersonInfo);
        intent.putExtra("canChangeReceiver", false);
        intent.putExtra(C10883e.f36843a, C10883e.f36833Q);
        intent.putExtra("tag", "circleId" + this.f52262b.getId());
        startActivityForResult(intent, 61418);
    }

    /* renamed from: z8 */
    private void m58041z8() {
        if (this.f52293p1) {
            EventBus.getDefault().post(new C40743f(this.f52262b));
            this.f52293p1 = false;
        }
        GroupAuth groupAuth = this.f52265c;
        if (groupAuth == null || groupAuth.getShowNeedDelReasonSet() != 0) {
            GroupAuth groupAuth2 = this.f52265c;
            if (groupAuth2 == null || groupAuth2.getShowDelReason() != 0) {
                this.f52285l1.setChecked(true);
                this.f52287m1.setVisibility(0);
            } else {
                this.f52285l1.setChecked(false);
                this.f52287m1.setVisibility(8);
            }
        } else {
            this.f52287m1.setVisibility(8);
        }
        this.f52285l1.setOnEditorActionListener(new C15007q0());
        this.f52285l1.setOnCheckedChangeListener(new C15011s0());
        this.f52287m1.setOnClickListener(new ViewOnClickListenerC15013t0());
    }

    /* renamed from: B8 */
    public final void m58042B8() {
        this.f52273f1.setOnCheckedChangeListener(null);
        if (this.f52265c.getIsShowPriceButton() == 0) {
            this.f52271e1.setVisibility(8);
        } else {
            if (this.f52262b.getIsShowPrice() == 0) {
                this.f52273f1.setChecked(false);
            } else {
                this.f52273f1.setChecked(true);
            }
            this.f52273f1.setOnCheckedChangeListener(new C14983i0());
            this.f52271e1.setVisibility(0);
        }
        m58060R7();
    }

    /* renamed from: E8 */
    public final void m58043E8() {
        this.f52258Z0.setOnCheckedChangeListener(null);
        if (this.f52265c.getShowBarcode() == 0) {
            this.f52256Y0.setVisibility(8);
            return;
        }
        if (this.f52262b.getShowQrcode() == 0) {
            this.f52258Z0.setChecked(false);
        } else {
            this.f52258Z0.setChecked(true);
        }
        this.f52258Z0.setOnEditorActionListener(new C14962b0());
        this.f52258Z0.setOnCheckedChangeListener(new C14965c0());
        this.f52256Y0.setVisibility(0);
    }

    /* renamed from: F7 */
    public final void m58044F7() {
        this.f52288n.setOnCheckedChangeListener(null);
        if (this.f52265c.getShowGroupSquareSet() == 0) {
            this.f52286m.setVisibility(8);
        } else {
            if (this.f52262b.getIsShow() == 1) {
                this.f52288n.setChecked(true);
            } else {
                this.f52288n.setChecked(false);
            }
            this.f52288n.setOnEditorActionListener(new C15018w());
            this.f52288n.setOnCheckedChangeListener(new C15020x());
            this.f52286m.setVisibility(0);
        }
        m58060R7();
    }

    /* renamed from: H8 */
    public final void m58046H8() {
        this.f52284l.setOnCheckedChangeListener(null);
        if (this.f52265c.getModifyExpose() == 0) {
            this.f52282k.setVisibility(8);
            return;
        }
        if (this.f52262b.getIsCheck() == 0) {
            this.f52284l.setChecked(false);
        } else {
            this.f52284l.setChecked(true);
        }
        this.f52284l.setOnEditorActionListener(new C15012t());
        this.f52284l.setOnCheckedChangeListener(new C15014u());
        if (C39327a.f143039q) {
            this.f52282k.setVisibility(8);
        } else {
            this.f52282k.setVisibility(0);
        }
    }

    /* renamed from: I7 */
    public final void m58047I7() {
        this.f52305v1.setOnClickListener(null);
        this.f52307w1.setOnCheckedChangeListener(null);
        if (this.f52265c.getShowReplyNeedCheck() == 0) {
            this.f52305v1.setVisibility(8);
            return;
        }
        this.f52307w1.setChecked(this.f52262b.getReplyNeedCheck() == 1);
        this.f52307w1.setOnEditorActionListener(new C14964c());
        this.f52307w1.setOnCheckedChangeListener(new C14967d());
        this.f52305v1.setVisibility(0);
    }

    /* renamed from: J8 */
    public final void m58049J8() {
        GroupAuth groupAuth = this.f52265c;
        if (groupAuth != null) {
            if (groupAuth.getShowSpeechSet() == 1) {
                this.f52299s1.setVisibility(0);
                this.f52299s1.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.l1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GroupProfileEditorActivity.m58004l5(this.f56393a, view);
                    }
                });
                StringBuilder sb2 = new StringBuilder();
                if (this.f52262b.getLeastTopicWord() > 0) {
                    sb2.append(getString(C8207R.string.single_topic_least_num_words, Integer.valueOf(this.f52262b.getLeastTopicWord())));
                    sb2.append(",");
                }
                if (this.f52262b.getAddTopicNumber() > 0) {
                    sb2.append(getString(C8207R.string.number_topics_allowed_resources, Integer.valueOf(this.f52262b.getAddTopicNumber())));
                    sb2.append(",");
                }
                if (this.f52262b.getAddTopicNumberOfDay() > 0) {
                    sb2.append(getString(C8207R.string.number_topics_allowed_resources_day, Integer.valueOf(this.f52262b.getAddTopicNumberOfDay())));
                    sb2.append(",");
                }
                if (this.f52262b.getReplyInvitationWord() > 0) {
                    sb2.append(getString(C8207R.string.reply_words_least_word, Integer.valueOf(this.f52262b.getReplyInvitationWord())));
                    sb2.append(",");
                }
                if (this.f52262b.getReplyTopicNumber() > 0) {
                    sb2.append(getString(C8207R.string.replies_allowed_single_topic_strip, Integer.valueOf(this.f52262b.getReplyTopicNumber())));
                    sb2.append(",");
                }
                String string = sb2.toString();
                if (string.endsWith("，")) {
                    string = string.substring(0, string.length() - 1);
                }
                C6784m.m24779o(this.f52301t1, string.length() > 0);
                C6784m.m24777m(this.f52301t1, string);
                C6784m.m24777m(this.f52303u1, string.length() > 0 ? "" : getString(C8207R.string.schedule_unset));
                return;
            }
        }
        this.f52299s1.setVisibility(8);
    }

    /* renamed from: L7 */
    public final void m58050L7() {
        this.f52237N.setOnCheckedChangeListener(null);
        this.f52235M.setOnClickListener(null);
        if (this.f52265c.getShowAutoClearStatus() == 0) {
            this.f52235M.setVisibility(8);
        } else {
            if (this.f52262b.getAutoClearStatus() == 0) {
                this.f52237N.setChecked(false);
            } else {
                this.f52237N.setChecked(true);
            }
            this.f52235M.setOnClickListener(new ViewOnClickListenerC14970e());
            this.f52235M.setVisibility(0);
        }
        m58060R7();
    }

    /* renamed from: N7 */
    public final void m58051N7() {
        this.f52233L.setOnCheckedChangeListener(null);
        if (this.f52265c.getShowChatRoomSet() == 0) {
            this.f52221F.setVisibility(8);
            return;
        }
        if (this.f52262b.getShowChatRoom() == 0) {
            this.f52233L.setChecked(false);
        } else {
            this.f52233L.setChecked(true);
        }
        this.f52233L.setOnEditorActionListener(new C14994m());
        this.f52233L.setOnCheckedChangeListener(new C14997n());
        this.f52221F.setVisibility(0);
    }

    /* renamed from: N8 */
    public final void m58052N8() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.pcenter_groupsetting_deletenotcompanymember_dialog_message);
        customerDialog.m24867L(C8207R.string.clean_btn, new DialogInterfaceOnClickListenerC14985j()).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* renamed from: O7 */
    public final void m58053O7() {
        if (this.f52265c.getGroupChat() != 1 || !C39327a.f143047y) {
            this.f52219E.setVisibility(8);
        } else {
            this.f52219E.setOnClickListener(new ViewOnClickListenerC15022y());
            this.f52219E.setVisibility(8);
        }
    }

    /* renamed from: P7 */
    public final void m58055P7() {
        this.f52217D.setOnCheckedChangeListener(null);
        if (this.f52265c.getShowActivitySet() == 0) {
            this.f52214C.setVisibility(8);
            return;
        }
        if (this.f52262b.getShowActivity() == 1) {
            this.f52217D.setChecked(true);
        } else {
            this.f52217D.setChecked(false);
        }
        this.f52217D.setOnEditorActionListener(new C15000o());
        this.f52217D.setOnCheckedChangeListener(new C15003p());
    }

    /* renamed from: P8 */
    public final void m58056P8() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.pcenter_groupsetting_create_group_setting_message));
        customerDialog.m24869N(getString(C8207R.string.pcenter_contents_sure), new DialogInterfaceOnClickListenerC15024z());
        customerDialog.m24864I(getString(C8207R.string.pcenter_contents_cancel), null);
        customerDialog.show();
    }

    /* renamed from: Q7 */
    public final void m58057Q7(TextView textView, int height, int topHeight, int marginsTop) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) C6514d.m23592a(this, height));
        layoutParams.setMargins(0, (int) C6514d.m23592a(this, marginsTop), 0, 0);
        textView.setPadding((int) C6514d.m23592a(this, 15.0f), (int) C6514d.m23592a(this, topHeight), (int) C6514d.m23592a(this, this.f52238N1), 0);
        textView.setLayoutParams(layoutParams);
    }

    /* renamed from: Q8 */
    public final void m58058Q8() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("你是当前小组唯一成员，退出后该小组将解散，小组内容将无法找回");
        customerDialog.setCancelable(false);
        customerDialog.m24869N(getString(C8207R.string.exit), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.e1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                GroupProfileEditorActivity.m58022t5(this.f55831a, dialogInterface, i11);
            }
        });
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.f1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                dialogInterface.dismiss();
            }
        });
        customerDialog.show();
    }

    /* renamed from: R6 */
    public final void m58059R6() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f52262b);
        selPersonInfo.list_group.addAll(arrayList);
        new C8709e2(this, selPersonInfo, new C14995m0()).m33091b("", "0");
    }

    /* renamed from: R7 */
    public final void m58060R7() {
        if (this.f52249V.getVisibility() == 0 || this.f52267c1.getVisibility() == 0 || this.f52271e1.getVisibility() == 0 || this.f52275g1.getVisibility() == 0 || this.f52279i1.getVisibility() == 0 || this.f52286m.getVisibility() == 0 || this.f52289n1.getVisibility() == 0 || this.f52261a1.getVisibility() == 0 || this.f52297r1.getVisibility() == 0 || this.f52235M.getVisibility() == 0 || this.f52245R.getVisibility() == 0 || this.f52246S.getVisibility() == 0) {
            this.f52216C1.setVisibility(0);
        } else {
            this.f52216C1.setVisibility(8);
        }
    }

    /* renamed from: R8 */
    public final boolean m58061R8() {
        GroupAuth groupAuth = this.f52265c;
        if (groupAuth == null || this.f52262b == null) {
            return false;
        }
        if (groupAuth.getModifyName() == 1 || this.f52265c.getAddMem() == 1) {
            return this.f52265c.getMemberShowRankSet() == 1 || this.f52265c.getShowOnlyManagerReplySet() == 1 || this.f52265c.getOnlyMgrScoreSet() == 1 || this.f52265c.getShowLockAddSet() == 1;
        }
        return false;
    }

    /* renamed from: S6 */
    public final void m58062S6() {
        this.f52259a.destroyLoader(f52194f2);
        String strM87107j1 = C21883s.m87107j1(AccountManager.m97946E().m97969F().getPuid(), this.f52262b.getId(), this.f52262b.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87107j1);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(f52194f2, bundle, new C14990k1(this, null));
    }

    /* renamed from: T7 */
    public final void m58063T7() {
        Group group = this.f52262b;
        if (group != null) {
            this.f52280j.setText(group.getName());
            C6784m.m24777m(this.f52306w, this.f52262b.getIntroduce());
            C6784m.m24779o(this.f52306w, !C26117w.m106867s(this.f52262b.getIntroduce()));
            if (this.f52262b.getLogo_img() != null) {
                C26119y.m106942q(this, ImageUrlBuilder.m98169l(this.f52262b.getLogo_img().getLitimg()).m98180k(120).m98171b(), this.f52294q, C25727R.drawable.ic_group_head_item);
            }
            if (this.f52262b.getLimitUpdateCircleName() != 1 && this.f52265c.getModifyName() == 1) {
                C6784m.m24775k(this.f52278i, new ViewOnClickListenerC15010s());
                C6784m.m24778n(this.f52304v, 0);
            } else {
                C6784m.m24778n(this.f52304v, 8);
                C6784m.m24775k(this.f52280j, null);
                C6784m.m24775k(this.f52294q, new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.g1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GroupProfileEditorActivity.m57979b5(this.f56001a, view);
                    }
                });
            }
        }
    }

    /* renamed from: U6 */
    public final void m58065U6() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f52262b);
        Intent intent = new Intent(this, (Class<?>) GroupNameEditActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 61408);
    }

    /* renamed from: U7 */
    public final void m58066U7() {
        GroupAuth groupAuth = this.f52265c;
        if (groupAuth == null || groupAuth.getShowActivityManage() != 1) {
            this.f52260a0.setVisibility(8);
        } else {
            this.f52260a0.setVisibility(0);
        }
        this.f52260a0.setOnClickListener(new ViewOnClickListenerC14987j1());
    }

    /* renamed from: V7 */
    public final void m58068V7(Group groupInfo, long time, DialogC15930t1 v11) {
        HashMap map = new HashMap();
        map.put("bbsid", groupInfo.getBbsid());
        map.put("expireTime", time + "");
        C6784m.m24779o(this.f52290o, true);
        this.f52270e.m61649T(map, groupInfo.getBbsid()).observe(this, new C15021x0(time, v11));
    }

    /* renamed from: V8 */
    public final void m58069V8(final DialogC15930t1 v11) {
        final DialogC15911o2 dialogC15911o2 = new DialogC15911o2(this);
        dialogC15911o2.m61418d(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.b1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupProfileEditorActivity.m57981c5(this.f55746a, dialogC15911o2, v11, view);
            }
        }).m61416b(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupProfileEditorActivity.m58008n5(this.f55767a, dialogC15911o2, v11, view);
            }
        }).m61417c(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupProfileEditorActivity.m58025u5(this.f55782a, dialogC15911o2, v11, view);
            }
        });
        dialogC15911o2.m61419e(this.f52243P1);
    }

    /* renamed from: X6 */
    public final ArrayList<ContactPersonInfo> m58070X6(List<GroupMember> mTotalMembers) {
        ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
        for (GroupMember groupMember : mTotalMembers) {
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setPuid(groupMember.getPuid());
            arrayList.add(contactPersonInfo);
        }
        return arrayList;
    }

    /* renamed from: X7 */
    public final void m58071X7() {
        this.f52251W.setOnCheckedChangeListener(null);
        this.f52249V.setOnClickListener(null);
        if (this.f52265c.getShowBarcode() == 0) {
            this.f52249V.setVisibility(8);
        } else {
            if (this.f52262b.getShowQrcode() == 0) {
                this.f52251W.setChecked(false);
                this.f52253X.setVisibility(8);
            } else {
                this.f52253X.setText(this.f52262b.getInviteCode());
                this.f52253X.setVisibility(0);
                this.f52251W.setChecked(true);
            }
            this.f52251W.setOnEditorActionListener(new C15015u0());
            this.f52251W.setOnCheckedChangeListener(new C15017v0());
            this.f52249V.setOnClickListener(new ViewOnClickListenerC15019w0());
            this.f52249V.setVisibility(0);
            this.f52227I.setVisibility(8);
        }
        m58060R7();
    }

    /* renamed from: Z7 */
    public final void m58072Z7() {
        this.f52212B.setOnCheckedChangeListener(null);
        if (this.f52265c.getModifyVisibleState() == 0) {
            this.f52210A.setVisibility(8);
            return;
        }
        if (this.f52262b.getMemberVisible() == 0) {
            this.f52212B.setChecked(false);
        } else {
            this.f52212B.setChecked(true);
        }
        this.f52212B.setOnEditorActionListener(new C15006q());
        this.f52212B.setOnCheckedChangeListener(new C15008r());
        this.f52210A.setVisibility(8);
    }

    /* renamed from: b9 */
    public final void m58073b9() {
        String strM86983ac = C21883s.m86983ac(this.f52262b.getId(), AccountManager.m97946E().m97969F().getUid(), this.f52262b.getShowActivity() == 1 ? 0 : 1);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86983ac);
        this.f52259a.destroyLoader(65465);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65465, bundle, new C15005p1(65465));
    }

    /* renamed from: d8 */
    public final void m58076d8() {
        this.f52246S.setOnClickListener(null);
        if (this.f52265c.getShowReplyListOrderType() == 0) {
            this.f52246S.setVisibility(8);
        } else {
            if (this.f52262b.getReplyListOrderType() == 0) {
                this.f52248U.setText(C8207R.string.topic_body_order_positive);
            } else if (this.f52262b.getReplyListOrderType() == 1) {
                this.f52248U.setText(C8207R.string.topic_body_order_invert);
            } else if (this.f52262b.getReplyListOrderType() == 2) {
                this.f52248U.setText(C8207R.string.topic_body_order_parise);
            }
            this.f52246S.setOnClickListener(new ViewOnClickListenerC14973f());
            this.f52246S.setVisibility(0);
        }
        m58060R7();
    }

    /* renamed from: e7 */
    public final void m58077e7() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f52262b);
        TopicCheckListActivity.m55481T4(this, bundle);
    }

    /* renamed from: e9 */
    public final void m58079e9() {
        int i11 = this.f52262b.getGroupAuth().getShowManager() == 1 ? 0 : 1;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            m57947K8();
            C6518a.m23605j(this, C8207R.string.puid_null).m23623s();
            return;
        }
        String strM86857Rc = C21883s.m86857Rc(puid, this.f52262b.getId(), this.f52262b.getBbsid(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86857Rc);
        this.f52259a.destroyLoader(1047059);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(1047059, bundle, new C15005p1(1047059));
    }

    /* renamed from: f8 */
    public final void m58081f8() {
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f52274g = button;
        button.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_group_share_blue, 0, 0, 0);
        this.f52274g.setVisibility(0);
        this.f52274g.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupProfileEditorActivity.m57994h5(this.f56059a, view);
            }
        });
    }

    /* renamed from: g8 */
    public final void m58082g8() {
        GroupAuth groupAuth;
        if (this.f52262b == null || (groupAuth = this.f52265c) == null) {
            return;
        }
        if (groupAuth.getShowBarcode() == 0 && this.f52265c.getIsShowCircleCloudButton() == 0 && this.f52265c.getIsShowPriceButton() == 0 && this.f52265c.getIsShowCircleChatButton() == 0 && this.f52262b.getIsShowCircleChat() == 0 && this.f52265c.getShowGroupSquareSet() == 0 && this.f52265c.getShowManagerIdentitySet() == 0 && this.f52265c.getIsShowCompanyButton() == 0 && this.f52262b.getExtendType() == 0 && this.f52265c.getShowAutoClearStatus() == 0) {
            this.f52309x1.setVisibility(8);
        } else {
            C6335d.m22919d().m23008u().mo22909i(f52179Q1, "ll_basicSetup show");
            this.f52309x1.setVisibility(0);
        }
        m58060R7();
        if (this.f52265c.getModifyExpose() == 0 && this.f52265c.getShowTopicNeedCheck() == 0 && this.f52265c.getShowReplyNeedCheck() == 0 && this.f52265c.getShowNeedDelReasonSet() == 0 && this.f52265c.getShowSignbanSet() == 0 && !m58061R8() && this.f52265c.getShowSpeechSet() == 0) {
            this.f52313z1.setVisibility(8);
            this.f52213B1.setVisibility(8);
        } else {
            C6335d.m22919d().m23008u().mo22909i(f52179Q1, "ll_permission_settings show");
            this.f52313z1.setVisibility(0);
            this.f52213B1.setVisibility(0);
        }
    }

    /* renamed from: h7 */
    public final boolean m58083h7() {
        return !C26117w.m106867s(this.f52262b.getGroupChatId());
    }

    /* renamed from: h8 */
    public final void m58084h8() {
        Group group = this.f52262b;
        if (group == null || group.getGroupAuth() == null || this.f52262b.getGroupAuth().getAddManager() != 1) {
            this.f52225H.setVisibility(8);
            this.f52225H.setOnClickListener(null);
        } else {
            this.f52225H.setVisibility(0);
            this.f52225H.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.z0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupProfileEditorActivity.m58016q5(this.f56792a, view);
                }
            });
        }
    }

    /* renamed from: h9 */
    public final void m58085h9() {
        int i11 = this.f52262b.getShowChatRoom() == 1 ? 0 : 1;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            m57947K8();
            C6518a.m23605j(this, C8207R.string.puid_null).m23623s();
            return;
        }
        String strM86600A4 = C21883s.m86600A4(puid, this.f52262b.getId(), this.f52262b.getBbsid(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86600A4);
        this.f52259a.destroyLoader(f52192d2);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(f52192d2, bundle, new C15005p1(f52192d2));
    }

    /* renamed from: i8 */
    public final void m58086i8() {
        GroupAuth groupAuth = this.f52265c;
        if (groupAuth == null || groupAuth.getShowManagerIdentitySet() != 1) {
            this.f52289n1.setVisibility(8);
        } else {
            this.f52289n1.setVisibility(0);
        }
        m58060R7();
    }

    /* renamed from: i9 */
    public final void m58087i9() {
        String strM86969Zc = C21883s.m86969Zc(AccountManager.m97946E().m97969F().getPuid(), this.f52262b.getId(), this.f52262b.getBbsid(), this.f52262b.getAutoClearStatus() == 1 ? 0 : 1);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86969Zc);
        this.f52259a.destroyLoader(f52193e2);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(f52193e2, bundle, new C15005p1(f52193e2));
    }

    /* renamed from: j9 */
    public final void m58088j9() {
        int i11 = this.f52262b.getShowPic() == 1 ? 0 : 1;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            m57947K8();
            C6518a.m23605j(this, C8207R.string.puid_null).m23623s();
            return;
        }
        String strM87159m8 = C21883s.m87159m8(puid, this.f52262b.getId(), this.f52262b.getBbsid(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87159m8);
        this.f52259a.destroyLoader(65464);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65464, bundle, new C15005p1(65464));
    }

    /* renamed from: k8 */
    public final void m58089k8() {
        GroupAuth groupAuth = this.f52265c;
        if (groupAuth == null || groupAuth.getShowNeedDelReasonSet() != 1) {
            this.f52283k1.setVisibility(8);
        } else {
            this.f52283k1.setVisibility(0);
        }
    }

    /* renamed from: l8 */
    public final void m58090l8() {
        GroupAuth groupAuth = this.f52265c;
        if (groupAuth != null) {
            groupAuth.getShowOnlyManagerReplySet();
        }
    }

    /* renamed from: m8 */
    public final void m58091m8() {
        if (this.f52265c == null || !m58061R8()) {
            this.f52229J.setVisibility(8);
            return;
        }
        this.f52229J.setVisibility(0);
        this.f52229J.setOnClickListener(new ViewOnClickListenerC14984i1());
        StringBuilder sb2 = new StringBuilder();
        if (this.f52262b.getLockAdd() == 1) {
            sb2.append(getString(C8207R.string.admin_can_post_topic));
            sb2.append("、");
        }
        if (this.f52262b.getOnlyManagerReply() == 1) {
            sb2.append(getString(C8207R.string.admin_can_comments));
            sb2.append("、");
        }
        if (this.f52262b.getOnlyMgrScore() == 1) {
            sb2.append(getString(C8207R.string.admin_can_rate));
            sb2.append("、");
        }
        if (this.f52262b.getOnlyMgrDeleteTopic() == 1) {
            sb2.append(getString(C8207R.string.admin_can_delect_topic));
            sb2.append("、");
        }
        if (this.f52262b.getMemberShowRank() == 0) {
            sb2.append(getString(C8207R.string.admin_can_view_statistics));
        }
        String string = sb2.toString();
        if (string.endsWith("、")) {
            string = string.substring(0, string.length() - 1);
        }
        C6784m.m24779o(this.f52302u, string.length() > 0);
        C6784m.m24777m(this.f52302u, getString(C8207R.string.only_admin_can) + string);
        C6784m.m24777m(this.f52300t, string.length() > 0 ? "" : getString(C8207R.string.schedule_unset));
    }

    /* renamed from: m9 */
    public final void m58092m9() {
        int i11 = this.f52262b.getMemberVisible() == 1 ? 0 : 1;
        Group group = this.f52262b;
        String strM87149ld = C21883s.m87149ld((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52262b.getBbsid(), this.f52262b.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87149ld);
        this.f52259a.destroyLoader(65445);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65445, bundle, new C15005p1(65445));
    }

    /* renamed from: o8 */
    public final void m58093o8() {
        GroupAuth groupAuth = this.f52265c;
        if (groupAuth == null || groupAuth.getShowRank2() != 1) {
            this.f52223G.setVisibility(8);
        } else {
            this.f52223G.setVisibility(0);
            this.f52223G.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.i1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupProfileEditorActivity.m57977a5(this.f56078a, view);
                }
            });
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f52262b);
        bundle.putBoolean("reloadStatus", this.f52308x);
        bundle.putBoolean("dataChanged", this.f52310y);
        intent.putExtra("data", bundle);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: p8 */
    public final void m58095p8() {
        GroupAuth groupAuth;
        Group group = this.f52262b;
        if ((group == null || group.getLimitTransferCircle() != 1) && ((groupAuth = this.f52265c) == null || groupAuth.getShowTransferSet() == 1)) {
            this.f52263b0.setVisibility(0);
        } else {
            this.f52263b0.setVisibility(8);
        }
    }

    /* renamed from: q9 */
    public final void m58096q9() {
        int i11 = this.f52262b.getIsShowPrice() == 1 ? 0 : 1;
        Group group = this.f52262b;
        String strM87164md = C21883s.m87164md((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52262b.getBbsid(), this.f52262b.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87164md);
        this.f52259a.destroyLoader(1047059);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(1047059, bundle, new C15005p1(1047059));
    }

    /* renamed from: r9 */
    public final void m58098r9() {
        int i11 = this.f52262b.getShowQrcode() == 1 ? 0 : 1;
        Group group = this.f52262b;
        String strM86758Kc = C21883s.m86758Kc((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52262b.getBbsid(), this.f52262b.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86758Kc);
        this.f52259a.destroyLoader(65445);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65445, bundle, new C15005p1(65446));
    }

    /* renamed from: s8 */
    public final void m58099s8() {
        if (this.f52262b.getGroupAuth().getShowManager() == 0) {
            this.f52291o1.setChecked(false);
        } else {
            this.f52291o1.setChecked(true);
        }
        if (this.f52293p1) {
            EventBus.getDefault().post(new C40743f(this.f52262b));
        }
        this.f52291o1.setOnEditorActionListener(new C15001o0());
        this.f52291o1.setOnCheckedChangeListener(new C15004p0());
    }

    /* renamed from: s9 */
    public final void m58100s9() {
        int i11 = this.f52262b.getIsShowCompanyValue() == 1 ? 0 : 1;
        Group group = this.f52262b;
        String strM86624Bd = C21883s.m86624Bd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52262b.getBbsid(), this.f52262b.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86624Bd);
        this.f52259a.destroyLoader(f52201m2);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(f52201m2, bundle, new C15005p1(f52201m2));
    }

    /* renamed from: t8 */
    public final void m58101t8() {
        this.f52264b1.setOnCheckedChangeListener(null);
        if (this.f52265c.getIsShowCompanyButton() == 0) {
            this.f52261a1.setVisibility(8);
        } else {
            if (this.f52262b.getIsShowCompanyValue() == 0) {
                this.f52264b1.setChecked(false);
            } else {
                this.f52264b1.setChecked(true);
            }
            this.f52264b1.setOnEditorActionListener(new C14968d0());
            this.f52264b1.setOnCheckedChangeListener(new C14971e0());
            this.f52261a1.setVisibility(0);
        }
        m58060R7();
    }

    /* renamed from: v8 */
    public final void m58102v8() {
        if (this.f52265c.getShowTopicCheck() != 1) {
            this.f52255Y.setVisibility(8);
            return;
        }
        this.f52255Y.setVisibility(8);
        this.f52257Z.setText(this.f52262b.getTopicNeedCheckCount() + "");
        this.f52255Y.setOnClickListener(new ViewOnClickListenerC14960a1());
    }

    /* renamed from: x8 */
    public final void m58104x8() {
        this.f52277h1.setOnCheckedChangeListener(null);
        if (this.f52265c.getIsShowCircleChatButton() == 0 || C39327a.f143039q) {
            this.f52275g1.setVisibility(8);
            this.f52279i1.setVisibility(8);
        } else {
            if (this.f52262b.getIsShowCircleChat() == 0) {
                this.f52277h1.setChecked(false);
                this.f52279i1.setVisibility(8);
            } else {
                this.f52277h1.setChecked(true);
                this.f52279i1.setVisibility(0);
            }
            this.f52277h1.setOnEditorActionListener(new C14986j0());
            this.f52277h1.setOnCheckedChangeListener(new C14989k0());
            this.f52275g1.setVisibility(0);
            this.f52279i1.setOnClickListener(new ViewOnClickListenerC14992l0());
        }
        m58060R7();
    }

    /* renamed from: y8 */
    public final void m58105y8() {
        this.f52269d1.setOnCheckedChangeListener(null);
        if (this.f52265c.getIsShowCircleCloudButton() == 0) {
            this.f52267c1.setVisibility(8);
        } else {
            if (this.f52262b.getIsShowCircleCloud() == 0) {
                this.f52269d1.setChecked(false);
            } else {
                this.f52269d1.setChecked(true);
            }
            this.f52269d1.setOnEditorActionListener(new C14974f0());
            this.f52269d1.setOnCheckedChangeListener(new C14980h0());
            Group group = this.f52262b;
            if (group == null || group.getExtendType() != 1) {
                this.f52267c1.setVisibility(0);
            } else {
                this.f52267c1.setVisibility(8);
            }
        }
        m58060R7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K8 */
    public void m57947K8() {
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "setup...");
        m57958S7();
        m58091m8();
        m58082g8();
        m58063T7();
        m58044F7();
        m58046H8();
        m58075c8();
        m58072Z7();
        m58027u7();
        m58051N7();
        m58050L7();
        m57938G7();
        m58019r8();
        m58071X7();
        m58066U7();
        m57933E7();
        m58101t8();
        m58105y8();
        m58042B8();
        m58104x8();
        m58041z8();
        m58099s8();
        m58095p8();
        m58086i8();
        m58090l8();
        m58089k8();
        m58049J8();
        m58047I7();
        m58093o8();
        m58084h8();
        m58076d8();
        GroupAuth groupAuth = this.f52265c;
        if (groupAuth != null && groupAuth.getModifyName() == 0 && this.f52265c.getAddMem() == 0) {
            C6784m.m24779o(this.f52216C1, false);
            C6784m.m24779o(this.f52213B1, false);
            C6335d.m22919d().m23008u().mo22909i(f52179Q1, "gone all set");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L8 */
    public void m57950L8(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date());
        TimePickerView timePickerViewM94380M = new TimePickerView.C23490a(this, new C14975f1()).m94382O(true).m94397d0(calendar2, null).m94389V(calendar).m94383P(false).m94384Q(false).m94381N(17).m94407n0(getResources().getString(C8207R.string.pcenter_groupsetting_browseMode_time)).m94405l0(getResources().getColor(C8207R.color.color_333333)).m94408o0(TimePickerView.Type.YEAR_MONTH_DAY_HOUR_MIN).m94386S(getResources().getColor(C8207R.color.chaoxing_blue)).m94400g0(getResources().getColor(C8207R.color.chaoxing_blue)).m94395b0(new C14972e1()).m94380M();
        this.f52254X0 = timePickerViewM94380M;
        timePickerViewM94380M.m94443t();
    }

    /* renamed from: Q6 */
    private void m57956Q6() {
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "clearMemberData...");
        this.f52228I1 = "";
        this.f52226H1 = "";
        this.f52230J1.clear();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m57960T4(GroupProfileEditorActivity groupProfileEditorActivity, DialogC15930t1 dialogC15930t1, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        groupProfileEditorActivity.m58069V8(dialogC15930t1);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m57963U4(GroupProfileEditorActivity groupProfileEditorActivity, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        List<GroupMember> list = groupProfileEditorActivity.f52230J1;
        if (list != null && list.size() > 1) {
            groupProfileEditorActivity.m58064T8();
        } else {
            groupProfileEditorActivity.m58058Q8();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m57970X4(GroupProfileEditorActivity groupProfileEditorActivity, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        groupProfileEditorActivity.m58012o7();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z6 */
    public void m57976Z6() {
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "gotoCreateGroupChartActivity");
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f52262b);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(this, (Class<?>) CreateChatOrAddMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(C33665n.f128666z, selPersonInfo);
        bundle.putInt("chatCreateFrom", 1);
        bundle.putInt("groupSetting", 2);
        intent.putExtras(bundle);
        startActivityForResult(intent, 61416);
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m57977a5(GroupProfileEditorActivity groupProfileEditorActivity, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        groupProfileEditorActivity.m58097r7();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m57979b5(GroupProfileEditorActivity groupProfileEditorActivity, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (groupProfileEditorActivity.f52262b.getLogo_img() != null) {
            String litimg = groupProfileEditorActivity.f52262b.getLogo_img().getLitimg();
            ArrayList arrayList = new ArrayList();
            if (!C26117w.m106865q(litimg)) {
                arrayList.add(litimg);
            }
            TopicImageViewerActivity.m60132C5(groupProfileEditorActivity, arrayList, 0);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m57981c5(GroupProfileEditorActivity groupProfileEditorActivity, DialogC15911o2 dialogC15911o2, DialogC15930t1 dialogC15930t1, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        dialogC15911o2.dismiss();
        groupProfileEditorActivity.m58094p7(0, 90, dialogC15930t1);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c9 */
    public void m57983c9(long time, int status) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            m57947K8();
            C6518a.m23605j(this, C8207R.string.puid_null).m23623s();
            return;
        }
        String strM86773Lc = C21883s.m86773Lc(puid, this.f52262b.getId(), this.f52262b.getBbsid(), status, time);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86773Lc);
        this.f52259a.destroyLoader(65449);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65449, bundle, new C15005p1(65449));
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m57986e5(GroupProfileEditorActivity groupProfileEditorActivity, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        groupProfileEditorActivity.m57959S8();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m57990g5(GroupProfileEditorActivity groupProfileEditorActivity, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        groupProfileEditorActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: h5 */
    public static /* synthetic */ void m57994h5(GroupProfileEditorActivity groupProfileEditorActivity, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        groupProfileEditorActivity.m57969W6();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m57995i5(GroupProfileEditorActivity groupProfileEditorActivity, View view, int i11, GroupMember groupMember) {
        groupProfileEditorActivity.getClass();
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "onItemViewClick =" + i11 + " ; object = " + groupMember);
        if (groupMember != null) {
            groupProfileEditorActivity.m58007m7(groupMember.getPuid(), groupMember.getUid());
        } else {
            groupProfileEditorActivity.m58054P6();
        }
    }

    /* renamed from: i7 */
    private void m57997i7() {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        C40496a.m164887c().mo31222a(new C14998n0(uid)).execute();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j5 */
    public static /* synthetic */ void m57998j5(GroupProfileEditorActivity groupProfileEditorActivity, C32518b c32518b) {
        TData tData;
        groupProfileEditorActivity.getClass();
        if (c32518b.m132376g() && (tData = (TData) c32518b.f125855c) != null && tData.getData() != null) {
            MemberData memberData = (MemberData) tData.getData();
            groupProfileEditorActivity.f52226H1 = memberData.getLastId();
            groupProfileEditorActivity.f52228I1 = memberData.getLastJoinTime();
            if (memberData.getList() != null) {
                groupProfileEditorActivity.f52230J1.addAll(memberData.getList());
            }
            groupProfileEditorActivity.m57946K7();
        }
    }

    /* renamed from: l5 */
    public static /* synthetic */ void m58004l5(GroupProfileEditorActivity groupProfileEditorActivity, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "onClickSpeakSet...");
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, groupProfileEditorActivity.f52262b);
        GroupSpeaksSettingActivity.m58588b5(groupProfileEditorActivity, bundle, 65077);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: m7 */
    private void m58007m7(String puid, String uid) {
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "onClickMember..");
        startActivity(C24702w.m101055b(this, puid, uid));
    }

    /* renamed from: n5 */
    public static /* synthetic */ void m58008n5(GroupProfileEditorActivity groupProfileEditorActivity, DialogC15911o2 dialogC15911o2, DialogC15930t1 dialogC15930t1, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        dialogC15911o2.dismiss();
        groupProfileEditorActivity.m58094p7(1, 180, dialogC15930t1);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: q5 */
    public static /* synthetic */ void m58016q5(GroupProfileEditorActivity groupProfileEditorActivity, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        groupProfileEditorActivity.m58074c7();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: s5 */
    public static /* synthetic */ void m58020s5(GroupProfileEditorActivity groupProfileEditorActivity, CustomerDialog customerDialog, DialogInterface dialogInterface, int i11) {
        groupProfileEditorActivity.getClass();
        customerDialog.dismiss();
        groupProfileEditorActivity.m58031v7();
    }

    /* renamed from: t5 */
    public static /* synthetic */ void m58022t5(GroupProfileEditorActivity groupProfileEditorActivity, DialogInterface dialogInterface, int i11) {
        groupProfileEditorActivity.getClass();
        dialogInterface.dismiss();
        groupProfileEditorActivity.m58031v7();
    }

    /* renamed from: u5 */
    public static /* synthetic */ void m58025u5(GroupProfileEditorActivity groupProfileEditorActivity, DialogC15911o2 dialogC15911o2, DialogC15930t1 dialogC15930t1, View view) {
        groupProfileEditorActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        dialogC15911o2.dismiss();
        groupProfileEditorActivity.m58094p7(2, 365, dialogC15930t1);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: v7 */
    private void m58031v7() {
        String strM86982ab;
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "quitGroup...");
        this.f52259a.destroyLoader(65442);
        this.f52290o.setVisibility(0);
        Bundle bundle = new Bundle();
        GroupAuth groupAuth = this.f52262b.getGroupAuth();
        if (groupAuth != null && groupAuth.getDismiss() == 1) {
            strM86982ab = C21883s.m86967Za(AccountManager.m97946E().m97969F().getPuid(), this.f52262b.getId());
        } else {
            strM86982ab = C21883s.m86982ab(AccountManager.m97946E().m97969F().getUid(), this.f52262b.getId(), this.f52262b.getBbsid());
        }
        bundle.putString("url", strM86982ab);
        this.f52259a.initLoader(65442, bundle, new C14999n1(this, null));
    }

    /* renamed from: I8 */
    public final void m58048I8(int id2, TextView textView) throws Resources.NotFoundException {
        Drawable drawable = getResources().getDrawable(id2);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            textView.setCompoundDrawables(null, null, drawable, null);
            textView.setCompoundDrawablePadding(0);
        }
    }

    /* renamed from: P6 */
    public void m58054P6() {
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "addRootContacts...");
        C35164d.m139660j(3);
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putBoolean("choiceModel", true);
        bundle.putBoolean("onlyChoicePerson", !C24155b.f90806k);
        bundle.putBoolean("showTeam", C24155b.f90802g);
        bundle.putInt("fromNotice", 1);
        bundle.putInt("fromType", 0);
        bundle.putInt("fromAddGroupMember", 1);
        bundle.putParcelable("group", this.f52262b);
        C8107h.m31048c(this, AllContactNewFragment2.class, bundle, 61411);
    }

    /* renamed from: c7 */
    public final void m58074c7() {
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "gotoHDManagerPage...");
        Intent intent = new Intent(this, (Class<?>) GroupHDManagerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("bbsid", this.f52262b.getBbsid());
        intent.putExtras(bundle);
        startActivity(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e8 */
    public final void m58078e8(int num) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            m57947K8();
            C6518a.m23605j(this, C8207R.string.puid_null).m23623s();
            return;
        }
        String strM87299vd = C21883s.m87299vd(puid, this.f52262b.getId(), this.f52262b.getBbsid(), num);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87299vd);
        this.f52259a.destroyLoader(65449);
        this.f52290o.setVisibility(0);
        this.f52259a.initLoader(65449, bundle, new C15005p1(65449));
    }

    /* renamed from: f7 */
    public final void m58080f7(Result data) {
        if (data.getStatus() == 1) {
            EventBus.getDefault().post(new C40744g());
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        Group group;
        super.onActivityResult(requestCode, resultCode, data);
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "onActivityResult = " + resultCode + "; resultCode = " + resultCode);
        if (requestCode == 61408) {
            if (resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("data")) != null && (group = (Group) bundleExtra.getParcelable("group")) != null) {
                this.f52310y = true;
                GroupManager.m53092I(this).m53153r0(this, group, new C14959a0());
                this.f52262b.setName(group.getName());
                this.f52262b.setIntroduce(group.getIntroduce());
                this.f52262b.setLogo_img(group.getLogo_img());
                m57947K8();
                return;
            }
            return;
        }
        if (requestCode == 61416) {
            if (resultCode == -1) {
                this.f52310y = true;
                if (data != null) {
                    Bundle bundleExtra2 = data.getBundleExtra("data");
                    if (bundleExtra2 != null) {
                        String string = bundleExtra2.getString("groupChatId");
                        if (!C26117w.m106865q(string)) {
                            this.f52262b.setGroupChatId(string);
                            EventBus.getDefault().post(new C40740c(1, string));
                            return;
                        } else {
                            EventBus.getDefault().post(new C40740c(0));
                            return;
                        }
                    }
                    return;
                }
                EventBus.getDefault().post(new C40740c(0));
                return;
            }
            return;
        }
        if (requestCode == 61418) {
            if (resultCode == -1) {
                this.f52310y = true;
                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                bundle.putBoolean("dataChanged", true);
                bundle.putParcelable("group", this.f52262b);
                intent.putExtra("data", bundle);
                setResult(-1, intent);
                finish();
                return;
            }
            return;
        }
        if (requestCode == 35200) {
            if (resultCode == -1) {
                Intent intent2 = new Intent();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("group", this.f52262b);
                intent2.putExtra("data", bundle2);
                this.f52310y = true;
                setResult(-1, intent2);
                finish();
                return;
            }
            return;
        }
        if (requestCode == 65077) {
            if (resultCode == -1) {
                Group group2 = (Group) data.getParcelableExtra(CreateTopicActivityNew.f51311b1);
                if (group2 != null) {
                    this.f52262b = group2;
                }
                this.f52310y = true;
                m58000j7();
                return;
            }
            return;
        }
        if (requestCode == 61411 && resultCode == -1) {
            m57956Q6();
            m58002k7();
        } else if (requestCode == 61218 && resultCode == -1) {
            this.f52310y = true;
            m58000j7();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_group_profile_editor);
        EventBus.getDefault().register(this);
        Group group = (Group) getIntent().getExtras().getParcelable("group");
        this.f52262b = group;
        GroupAuth groupAuth = group.getGroupAuth();
        this.f52265c = groupAuth;
        if (groupAuth == null) {
            this.f52265c = new GroupAuth();
        }
        this.f52259a = getSupportLoaderManager();
        this.f52268d = (GroupViewModel) new ViewModelProvider(this).get(GroupViewModel.class);
        this.f52270e = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        initView();
        m57947K8();
        m58002k7();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Subscribe
    public void onRefreshData(C40753p event) {
        m58000j7();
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

    /* renamed from: p7 */
    public final void m58094p7(int order, int day, DialogC15930t1 v11) {
        C6335d.m22919d().m23008u().mo22909i(f52179Q1, "onClickPopItem = " + order);
        Group group = this.f52262b;
        if (group != null) {
            this.f52243P1 = order;
            m58068V7(this.f52262b, group.getNowTime() + m57973Y6(day), v11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* renamed from: x7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final GroupImage m58103x7(String logoUrl) throws NumberFormatException {
        int i11;
        String[] strArrSplit;
        String[] strArrSplit2;
        if (C26117w.m106865q(logoUrl)) {
            return null;
        }
        GroupImage groupImage = new GroupImage();
        String[] strArrSplit3 = logoUrl.substring(logoUrl.lastIndexOf("?")).split("&");
        if (strArrSplit3.length > 0 && (strArrSplit2 = strArrSplit3[0].split("=")) != null && strArrSplit2.length > 1) {
            String str = strArrSplit2[1];
            if (!C26117w.m106865q(str)) {
                i11 = Integer.parseInt(str);
            }
        } else {
            i11 = 1024;
        }
        if (strArrSplit3.length > 1 && (strArrSplit = strArrSplit3[1].split("=")) != null && strArrSplit.length > 1) {
            String str2 = strArrSplit[1];
            if (!C26117w.m106865q(str2)) {
                i11 = Integer.parseInt(str2);
            }
        }
        groupImage.setImgUrl(logoUrl);
        groupImage.setWidth(i11);
        groupImage.setHeight(1024);
        groupImage.setLitimg(logoUrl);
        groupImage.setLitWidth(i11);
        groupImage.setLitHeight(1024);
        return groupImage;
    }

    /* renamed from: D7 */
    private void m57929D7() {
    }

    /* renamed from: J7 */
    private void m57943J7() {
    }

    /* renamed from: M7 */
    private void m57952M7() {
    }

    /* renamed from: y7 */
    private void m58038y7() {
    }

    /* renamed from: F8 */
    public final void m58045F8() {
    }

    /* renamed from: c8 */
    public final void m58075c8() {
    }
}
