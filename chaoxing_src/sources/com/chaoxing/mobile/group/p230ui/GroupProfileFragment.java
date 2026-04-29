package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import bw.C3029b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.p217ui.CreateChatOrAddMemberActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C15957v;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAddMemberActivity;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.GroupImage;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.module.MemberData;
import com.chaoxing.mobile.group.p230ui.C15917q0;
import com.chaoxing.mobile.group.p230ui.FooterGroupProfile;
import com.chaoxing.mobile.group.p230ui.HeaderGroupProfile;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.group.topic.C14536h;
import com.chaoxing.mobile.group.topic.TopicCheckListActivity;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppGroupSupermaketFragment;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.bean.C24155b;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.C26167c;
import com.fanzhou.widget.SlideListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import hk.C33665n;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jm.C35164d;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;
import p010a9.C0112b;
import p1017vh.C40744g;
import p1017vh.C40745h;
import p1017vh.C40753p;
import p1063wv.C41240a;
import p1122yh.C41634a;
import p1135yv.C41774a;
import p1135yv.C41783j;
import p790ns.C38006a;
import p899qv.C39327a;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupProfileFragment extends BaseFragment {

    /* renamed from: C0 */
    public static final int f52389C0 = 65457;

    /* renamed from: P0 */
    public static final int f52390P0 = 61365;

    /* renamed from: Q */
    public static final String f52391Q = "GroupProfileFragment";

    /* renamed from: R */
    public static final int f52392R = 43681;

    /* renamed from: S */
    public static final int f52393S = 65440;

    /* renamed from: T */
    public static final int f52394T = 65441;

    /* renamed from: U */
    public static final int f52395U = 65442;

    /* renamed from: V */
    public static final int f52396V = 65443;

    /* renamed from: V0 */
    public static final int f52397V0 = 65462;

    /* renamed from: W */
    public static final int f52398W = 65444;

    /* renamed from: W0 */
    public static final int f52399W0 = 65463;

    /* renamed from: X */
    public static final int f52400X = 65445;

    /* renamed from: X0 */
    public static final int f52401X0 = 65464;

    /* renamed from: Y */
    public static final int f52402Y = 65446;

    /* renamed from: Y0 */
    public static final int f52403Y0 = 65465;

    /* renamed from: Z */
    public static final int f52404Z = 65447;

    /* renamed from: Z0 */
    public static final int f52405Z0 = 61408;

    /* renamed from: a0 */
    public static final int f52406a0 = 65448;

    /* renamed from: a1 */
    public static final int f52407a1 = 61409;

    /* renamed from: b0 */
    public static final int f52408b0 = 65449;

    /* renamed from: b1 */
    public static final int f52409b1 = 61410;

    /* renamed from: c0 */
    public static final int f52410c0 = 65456;

    /* renamed from: c1 */
    public static final int f52411c1 = 61411;

    /* renamed from: d1 */
    public static final int f52412d1 = 61412;

    /* renamed from: e1 */
    public static final int f52413e1 = 61413;

    /* renamed from: f1 */
    public static final int f52414f1 = 61414;

    /* renamed from: g1 */
    public static final int f52415g1 = 61415;

    /* renamed from: h1 */
    public static final int f52416h1 = 61416;

    /* renamed from: i1 */
    public static final int f52417i1 = 61417;

    /* renamed from: j1 */
    public static final int f52418j1 = 61418;

    /* renamed from: k1 */
    public static final int f52419k1 = 61419;

    /* renamed from: l1 */
    public static final int f52420l1 = 61425;

    /* renamed from: m1 */
    public static final int f52421m1 = 100000;

    /* renamed from: n1 */
    public static String f52422n1 = "小组管理";

    /* renamed from: o1 */
    public static String f52423o1 = "添加成员";

    /* renamed from: p1 */
    public static String f52424p1 = "解散小组";

    /* renamed from: q1 */
    public static final int f52425q1 = 1024;

    /* renamed from: r1 */
    public static final int f52426r1 = 180;

    /* renamed from: s1 */
    public static final int f52427s1 = 1;

    /* renamed from: t1 */
    public static final int f52428t1 = 45054;

    /* renamed from: u1 */
    public static final int f52429u1 = 1;

    /* renamed from: v1 */
    public static final int f52430v1 = 0;

    /* renamed from: A */
    public boolean f52431A;

    /* renamed from: C */
    public File f52433C;

    /* renamed from: D */
    public File f52434D;

    /* renamed from: E */
    public String f52435E;

    /* renamed from: F */
    public C24183b f52436F;

    /* renamed from: G */
    public String f52437G;

    /* renamed from: H */
    public String f52438H;

    /* renamed from: I */
    public int f52439I;

    /* renamed from: J */
    public RelativeLayout f52440J;

    /* renamed from: K */
    public int f52441K;

    /* renamed from: L */
    public View f52442L;

    /* renamed from: M */
    public TextView f52443M;

    /* renamed from: P */
    public C21127j f52446P;

    /* renamed from: f */
    public int f52448f;

    /* renamed from: g */
    public int f52449g;

    /* renamed from: h */
    public Activity f52450h;

    /* renamed from: i */
    public Group f52451i;

    /* renamed from: j */
    public GroupAuth f52452j;

    /* renamed from: k */
    public FooterGroupProfile f52453k;

    /* renamed from: l */
    public View f52454l;

    /* renamed from: m */
    public Button f52455m;

    /* renamed from: n */
    public TextView f52456n;

    /* renamed from: o */
    public Button f52457o;

    /* renamed from: p */
    public SlideListView f52458p;

    /* renamed from: q */
    public ViewTopicListFooter f52459q;

    /* renamed from: r */
    public View f52460r;

    /* renamed from: s */
    public View f52461s;

    /* renamed from: t */
    public View f52462t;

    /* renamed from: u */
    public LoaderManager f52463u;

    /* renamed from: w */
    public C15917q0 f52465w;

    /* renamed from: x */
    public boolean f52466x;

    /* renamed from: y */
    public int f52467y;

    /* renamed from: z */
    public String f52468z;

    /* renamed from: e */
    public int f52447e = 20;

    /* renamed from: v */
    public List<GroupMember> f52464v = new ArrayList();

    /* renamed from: B */
    public C25836a f52432B = C25836a.m105597h();

    /* renamed from: N */
    public SelPersonInfo f52444N = new SelPersonInfo();

    /* renamed from: O */
    public DataLoader.OnCompleteListener f52445O = new C15061y();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$a */
    public class ViewOnClickListenerC15026a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52469a;

        public ViewOnClickListenerC15026a(final PopupWindow val$pw) {
            this.f52469a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f52469a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$a0 */
    public class C15027a0 implements HeaderGroupProfile.InterfaceC15179f0 {
        public C15027a0() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: a */
        public void mo58259a(long millis) {
            GroupProfileFragment.this.m58247Wb(millis);
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: b */
        public void mo58260b() {
            GroupProfileFragment.this.m58191jb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: c */
        public void mo58261c() {
            GroupProfileFragment.this.m58129Fb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: d */
        public void mo58262d() {
            GroupProfileFragment.this.m58194kb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: e */
        public void mo58263e() {
            GroupProfileFragment.this.m58258zb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: f */
        public void mo58264f() {
            GroupProfileFragment.this.m58159Tb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: g */
        public void mo58265g(boolean isChecked) {
            GroupProfileFragment.this.m58139Jb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: h */
        public void mo58266h() {
            GroupProfileFragment.this.m58237La();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: i */
        public void mo58267i(boolean isChecked) {
            GroupProfileFragment.this.m58126Eb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: j */
        public void mo58268j(boolean isChecked) {
            GroupProfileFragment.this.m58238Lb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: k */
        public void mo58269k() {
            GroupProfileFragment.this.m58176bb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: l */
        public void mo58270l() {
            GroupProfileFragment.this.startActivity(new Intent(GroupProfileFragment.this.f52450h, (Class<?>) GroupScanInstructionsActivity.class));
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: m */
        public void mo58271m() {
            GroupProfileFragment.this.m58120Cb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: n */
        public void mo58272n(boolean isChecked) {
            GroupProfileFragment.this.m58154Rb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: o */
        public void mo58273o(boolean isChecked) {
            GroupProfileFragment.this.m58234Ib();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: p */
        public void mo58274p() {
            GroupProfileFragment.this.m58245Ta();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: q */
        public void mo58275q() {
            GroupProfileFragment.this.m58174ab();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: r */
        public void mo58276r(boolean isChecked) {
            GroupProfileFragment.this.m58148Ob();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: s */
        public void mo58277s() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("group", GroupProfileFragment.this.f52451i);
            Intent intent = new Intent(GroupProfileFragment.this.f52450h, (Class<?>) GroupNameEditActivity.class);
            intent.putExtra("args", bundle);
            GroupProfileFragment.this.startActivityForResult(intent, 61408);
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: t */
        public void mo58278t() {
            C8107h.m31046a(GroupProfileFragment.this.f52450h, TopicTagsInfoFragment.class, new Bundle());
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: v */
        public void mo58280v(boolean isChecked) {
            GroupProfileFragment.this.m58152Qb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: w */
        public void mo58281w(boolean isChecked) {
            GroupProfileFragment.this.m58145Nb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: x */
        public void mo58282x() {
            SelPersonInfo selPersonInfo = new SelPersonInfo();
            ArrayList arrayList = new ArrayList();
            arrayList.add(GroupProfileFragment.this.f52451i);
            selPersonInfo.list_group.addAll(arrayList);
            Intent intent = new Intent(GroupProfileFragment.this.f52450h, (Class<?>) CreateNoticeEditorActivity.class);
            intent.putExtra(C33665n.f128666z, selPersonInfo);
            intent.putExtra("canChangeReceiver", false);
            intent.putExtra(C10883e.f36843a, C10883e.f36833Q);
            intent.putExtra("tag", "circleId" + GroupProfileFragment.this.f52451i.getId());
            GroupProfileFragment.this.startActivityForResult(intent, 61418);
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: y */
        public void mo58283y(boolean isChecked) {
            GroupProfileFragment.this.m58240Mb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.HeaderGroupProfile.InterfaceC15179f0
        /* renamed from: u */
        public void mo58279u() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$b */
    public class ViewOnClickListenerC15028b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52472a;

        public ViewOnClickListenerC15028b(final PopupWindow val$pw) {
            this.f52472a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f52472a.dismiss();
            GroupProfileFragment.this.m58157Sb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$b0 */
    public class ViewOnClickListenerC15029b0 implements View.OnClickListener {
        public ViewOnClickListenerC15029b0() {
        }

        public /* synthetic */ ViewOnClickListenerC15029b0(GroupProfileFragment groupProfileFragment, C15046k c15046k) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                GroupProfileFragment.this.f52450h.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                GroupProfileFragment.this.m58162Ub();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$c */
    public class ViewOnClickListenerC15030c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52475a;

        public ViewOnClickListenerC15030c(final PopupWindow val$pw) {
            this.f52475a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f52475a.dismiss();
            GroupProfileFragment.this.m58217tb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$c0 */
    public class C15031c0 implements LoaderManager.LoaderCallbacks<TData<C15957v>> {

        /* renamed from: a */
        public GroupMember f52477a;

        public /* synthetic */ C15031c0(GroupProfileFragment groupProfileFragment, GroupMember groupMember, C15046k c15046k) {
            this(groupMember);
        }

        public C15031c0(GroupMember member) {
            this.f52477a = member;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<C15957v>> loader, TData<C15957v> data) {
            GroupProfileFragment.this.f52461s.setVisibility(8);
            GroupProfileFragment.this.f52463u.destroyLoader(65446);
            if (data.getResult() != 1) {
                C6518a.m23606k(GroupProfileFragment.this.f52450h, data.getErrorMsg()).m23623s();
            } else {
                GroupProfileFragment groupProfileFragment = GroupProfileFragment.this;
                groupProfileFragment.f52431A = true;
                groupProfileFragment.f52458p.m107173l();
                GroupProfileFragment.this.m58244Ra(this.f52477a);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<C15957v>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65446) {
                return new DepDataLoader(GroupProfileFragment.this.f52450h, args, C15957v.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<C15957v>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$d */
    public class ViewOnClickListenerC15032d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52479a;

        public ViewOnClickListenerC15032d(final PopupWindow val$pw) {
            this.f52479a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f52479a.dismiss();
            GroupProfileFragment.this.m58248Xb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$d0 */
    public class C15033d0 implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C15033d0() {
        }

        public /* synthetic */ C15033d0(GroupProfileFragment groupProfileFragment, C15046k c15046k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            GroupProfileFragment.this.f52463u.destroyLoader(65444);
            GroupProfileFragment.this.f52461s.setVisibility(8);
            GroupProfileFragment.this.f52457o.setEnabled(true);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = GroupProfileFragment.this.f52450h.getString(C8207R.string.message_dismiss_group_error);
                }
                C6518a.m23606k(GroupProfileFragment.this.f52450h, errorMsg).m23623s();
                return;
            }
            GroupProfileFragment.this.m58220ub();
            GroupProfileFragment.this.m58223vb();
            GroupProfileFragment.this.f52466x = true;
            GroupManager.m53092I(GroupProfileFragment.this.f52450h).m53155t(GroupProfileFragment.this.f52450h, GroupProfileFragment.this.f52451i);
            GroupProfileFragment.this.f52451i.setStatus_join(1);
            GroupProfileFragment.this.f52451i.setMem_count(GroupProfileFragment.this.f52451i.getMem_count() - 1);
            C6518a.m23606k(GroupProfileFragment.this.f52450h, data.getMsg()).m23623s();
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isQuit", true);
            intent.putExtra("data", bundle);
            GroupProfileFragment.this.getActivity().setResult(-1, intent);
            GroupProfileFragment.this.getActivity().finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65444) {
                return new DepDataLoader(GroupProfileFragment.this.f52450h, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$e */
    public class ViewOnClickListenerC15034e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f52482a;

        public ViewOnClickListenerC15034e(final PopupWindow val$pw) {
            this.f52482a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f52482a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$e0 */
    public class C15035e0 implements LoaderManager.LoaderCallbacks<Result> {
        public C15035e0() {
        }

        public /* synthetic */ C15035e0(GroupProfileFragment groupProfileFragment, C15046k c15046k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            GroupProfileFragment.this.f52463u.destroyLoader(65441);
            if (GroupProfileFragment.this.f52459q != null) {
                GroupProfileFragment.this.f52459q.m61058g();
            }
            if (data.getStatus() != 1) {
                C6518a.m23606k(GroupProfileFragment.this.f52450h, data.getMessage()).m23623s();
                GroupProfileFragment.this.f52453k.m57285h(0);
                return;
            }
            MemberData memberData = (MemberData) data.getData();
            if (memberData == null) {
                memberData = new MemberData();
            }
            if (C26117w.m106867s(GroupProfileFragment.this.f52437G) && C26117w.m106867s(GroupProfileFragment.this.f52438H)) {
                GroupProfileFragment.this.f52464v.clear();
                if (GroupProfileFragment.this.f52449g != 9) {
                    GroupProfileFragment.this.m58235Ja(memberData.getList());
                }
            }
            if (GroupProfileFragment.this.f52449g == 9 || GroupProfileFragment.this.f52441K == 3) {
                ArrayList arrayList = new ArrayList();
                List list = memberData.getList();
                if (list != null) {
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (((GroupMember) list.get(i11)).getManager() != 5) {
                            arrayList.add((GroupMember) list.get(i11));
                        }
                    }
                }
                GroupProfileFragment.this.f52464v.addAll(arrayList);
            } else {
                GroupProfileFragment.this.f52464v.addAll(memberData.getList());
            }
            GroupProfileFragment.this.f52437G = memberData.getLastId();
            GroupProfileFragment.this.f52439I = memberData.getLastPage();
            GroupProfileFragment.this.f52438H = memberData.getLastJoinTime();
            if (GroupProfileFragment.this.f52449g == 1) {
                if (GroupProfileFragment.this.f52464v.size() <= 0) {
                    if (GroupProfileFragment.this.f52453k != null) {
                        GroupProfileFragment.this.f52458p.removeFooterView(GroupProfileFragment.this.f52453k);
                    }
                    GroupProfileFragment.this.f52440J.setVisibility(0);
                    return;
                }
                GroupProfileFragment.this.f52440J.setVisibility(8);
            } else if (GroupProfileFragment.this.f52449g == 9 || GroupProfileFragment.this.f52441K == 3) {
                if (GroupProfileFragment.this.f52464v.size() <= 0) {
                    if (GroupProfileFragment.this.f52442L != null && GroupProfileFragment.this.f52458p != null) {
                        GroupProfileFragment.this.f52458p.removeHeaderView(GroupProfileFragment.this.f52442L);
                    }
                    if (GroupProfileFragment.this.f52453k != null) {
                        GroupProfileFragment.this.f52458p.removeFooterView(GroupProfileFragment.this.f52453k);
                    }
                    GroupProfileFragment.this.f52440J.setVisibility(0);
                    GroupProfileFragment.this.f52443M.setText(GroupProfileFragment.this.getString(C8207R.string.no_share_person_tip));
                    return;
                }
                GroupProfileFragment.this.f52440J.setVisibility(8);
            }
            GroupProfileFragment.this.m58205ob();
            GroupProfileFragment.this.m58253qb();
            GroupProfileFragment.this.f52447e = 20;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65441) {
                DataLoader dataLoader = new DataLoader(GroupProfileFragment.this.f52450h, args);
                dataLoader.setOnCompleteListener(GroupProfileFragment.this.f52445O);
                return dataLoader;
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$f */
    public class DialogInterfaceOnClickListenerC15036f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15036f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            GroupProfileFragment.this.m58150Pb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$f0 */
    public class C15037f0 implements LoaderManager.LoaderCallbacks<TData<Group>> {

        /* renamed from: a */
        public boolean f52486a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$f0$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                C15037f0 c15037f0 = C15037f0.this;
                GroupProfileFragment.this.m58250fb(c15037f0.f52486a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C15037f0(boolean refreshSelf) {
            this.f52486a = refreshSelf;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<Group>> loader, TData<Group> data) {
            GroupProfileFragment.this.f52460r.setVisibility(8);
            GroupProfileFragment.this.f52461s.setVisibility(8);
            GroupProfileFragment.this.f52463u.destroyLoader(65440);
            if (data.getResult() == 1) {
                GroupProfileFragment.this.f52451i = data.getData();
                GroupProfileFragment.this.m58256xb(this.f52486a);
            } else {
                GroupProfileFragment.this.f52462t.setVisibility(0);
                GroupProfileFragment.this.f52462t.setOnClickListener(new a());
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "小组信息获取失败";
                }
                C6518a.m23606k(GroupProfileFragment.this.f52450h, errorMsg).m23623s();
            }
            GroupProfileFragment.this.m58249cb();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<Group>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65440) {
                return new DepDataLoader(GroupProfileFragment.this.f52450h, args, Group.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<Group>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$g */
    public class DialogInterfaceOnClickListenerC15038g implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15038g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            GroupProfileFragment.this.m58252pb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$g0 */
    public class C15039g0 implements C15917q0.g {
        public C15039g0() {
        }

        public /* synthetic */ C15039g0(GroupProfileFragment groupProfileFragment, C15046k c15046k) {
            this();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: b */
        public void mo58288b() {
            GroupProfileFragment.this.m58191jb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: c */
        public void mo58289c(GroupMember member) {
            GroupProfileFragment.this.m58141Ka(member.getUid(), true);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: d */
        public void mo58290d(GroupMember member) {
            GroupProfileFragment.this.m58232Ab(member);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: e */
        public void mo58291e(GroupMember member) {
            GroupProfileFragment.this.m58233Bb(member, 0);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: f */
        public void mo58292f(GroupMember member) {
            if (member == null) {
                return;
            }
            if (GroupProfileFragment.this.f52458p != null) {
                GroupProfileFragment.this.f52458p.m107173l();
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, GroupProfileFragment.this.f52451i);
            bundle.putString("puid", member.getPuid());
            GroupManagePowerAllotActivity.m57611z5(GroupProfileFragment.this.f52450h, bundle);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: g */
        public void mo58293g(GroupMember member) {
            GroupProfileFragment.this.m58141Ka(member.getUid(), false);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: h */
        public void mo58294h(GroupMember member) {
            GroupProfileFragment.this.m58233Bb(member, 1);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15917q0.g
        /* renamed from: i */
        public UserFlower mo58295i(GroupMember member) {
            String puid = member.getPuid();
            if (!C26117w.m106865q(puid)) {
                return GroupProfileFragment.this.m58172Za(puid);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$h */
    public class C15040h implements FooterGroupProfile.InterfaceC14828d {
        public C15040h() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.FooterGroupProfile.InterfaceC14828d
        /* renamed from: b */
        public void mo57286b() {
            GroupProfileFragment.this.m58184gb();
        }

        @Override // com.chaoxing.mobile.group.p230ui.FooterGroupProfile.InterfaceC14828d
        /* renamed from: c */
        public void mo57287c() {
            GroupProfileFragment.this.m58123Db();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$h0 */
    public class C15041h0 implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C15041h0() {
        }

        public /* synthetic */ C15041h0(GroupProfileFragment groupProfileFragment, C15046k c15046k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            GroupProfileFragment.this.f52463u.destroyLoader(65443);
            GroupProfileFragment.this.f52461s.setVisibility(8);
            GroupProfileFragment.this.f52457o.setEnabled(true);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = GroupProfileFragment.this.f52450h.getString(C8207R.string.message_quit_group_error);
                }
                C6518a.m23606k(GroupProfileFragment.this.f52450h, errorMsg).m23623s();
                return;
            }
            GroupProfileFragment.this.m58220ub();
            GroupProfileFragment.this.m58223vb();
            GroupProfileFragment.this.f52466x = true;
            GroupManager.m53092I(GroupProfileFragment.this.f52450h).m53155t(GroupProfileFragment.this.f52450h, GroupProfileFragment.this.f52451i);
            EventBus.getDefault().post(new C40745h(GroupProfileFragment.this.f52451i));
            GroupManager.m53092I(GroupProfileFragment.this.getActivity()).m53128Y(GroupProfileFragment.this.getActivity(), GroupManager.LoadMode.REFRESH);
            GroupProfileFragment.this.f52451i.setStatus_join(0);
            GroupProfileFragment.this.f52451i.setMem_count(GroupProfileFragment.this.f52451i.getMem_count() - 1);
            C6518a.m23606k(GroupProfileFragment.this.f52450h, data.getMsg()).m23623s();
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isQuit", true);
            intent.putExtra("data", bundle);
            GroupProfileFragment.this.getActivity().setResult(-1, intent);
            GroupProfileFragment.this.getActivity().finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65443) {
                return new DepDataLoader(GroupProfileFragment.this.f52450h, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$i */
    public class DialogInterfaceOnClickListenerC15042i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f52493a;

        public DialogInterfaceOnClickListenerC15042i(final CustomerDialog val$cd) {
            this.f52493a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f52493a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$i0 */
    public class C15043i0 implements LoaderManager.LoaderCallbacks<TData<GroupMember>> {

        /* renamed from: a */
        public GroupMember f52495a;

        /* renamed from: b */
        public int f52496b;

        public C15043i0(GroupMember member, int type) {
            this.f52495a = member;
            this.f52496b = type;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<GroupMember>> loader, TData<GroupMember> data) {
            GroupProfileFragment.this.f52460r.setVisibility(8);
            GroupProfileFragment.this.f52463u.destroyLoader(65445);
            if (data.getResult() != 1) {
                C6518a.m23606k(GroupProfileFragment.this.f52450h, data.getErrorMsg()).m23623s();
                return;
            }
            GroupProfileFragment groupProfileFragment = GroupProfileFragment.this;
            groupProfileFragment.f52431A = true;
            groupProfileFragment.f52458p.m107173l();
            for (GroupMember groupMember : GroupProfileFragment.this.f52464v) {
                if (C26117w.m106852d(groupMember.getUid(), this.f52495a.getUid())) {
                    if (this.f52496b == 1) {
                        this.f52495a.setManager(1);
                        groupMember.setManager(1);
                    } else {
                        this.f52495a.setManager(0);
                        groupMember.setManager(0);
                    }
                    GroupProfileFragment.this.m58132Gb();
                    GroupProfileFragment.this.m58205ob();
                    return;
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<GroupMember>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65445) {
                return new DepDataLoader(GroupProfileFragment.this.f52450h, args, GroupMember.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<GroupMember>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$j */
    public class DialogInterfaceOnClickListenerC15044j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15044j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (GroupProfileFragment.this.f52452j == null || GroupProfileFragment.this.f52452j.getDismiss() != 1) {
                GroupProfileFragment.this.m58202nb();
            } else {
                GroupProfileFragment.this.m58156Sa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$j0 */
    public class C15045j0 implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public int f52499a;

        /* renamed from: b */
        public HashMap<String, File> f52500b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$j0$a */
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

        public C15045j0(int loaderId) {
            this.f52499a = loaderId;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            GroupProfileFragment.this.f52463u.destroyLoader(this.f52499a);
            if (C26117w.m106865q(data.getRawData())) {
                C6518a.m23606k(GroupProfileFragment.this.f52450h, data.getMessage()).m23623s();
                GroupProfileFragment.this.f52461s.setVisibility(8);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(data.getRawData());
                if (jSONObject.optInt("result") != 1) {
                    C6518a.m23606k(GroupProfileFragment.this.f52450h, jSONObject.optString("errorMsg")).m23623s();
                    GroupProfileFragment.this.f52461s.setVisibility(8);
                    return;
                }
                C6518a.m23606k(GroupProfileFragment.this.f52450h, jSONObject.optString("msg")).m23623s();
                if (loader.getId() == 61365) {
                    if (GroupProfileFragment.this.f52451i.getAttention() == 1) {
                        GroupManager.m53092I(GroupProfileFragment.this.f52450h).m53134f0(GroupProfileFragment.this.f52451i.getId());
                    } else {
                        GroupManager.m53092I(GroupProfileFragment.this.f52450h).m53126W();
                    }
                }
                if (this.f52499a != 65456) {
                    GroupProfileFragment.this.m58250fb(true);
                    return;
                }
                GroupProfileFragment.this.f52461s.setVisibility(8);
                GroupImage groupImageM58214sb = GroupProfileFragment.this.m58214sb(jSONObject.optJSONObject("data").getString("logo"));
                if (groupImageM58214sb != null) {
                    GroupProfileFragment.this.f52451i.setLogo_img(groupImageM58214sb);
                    GroupManager.m53092I(GroupProfileFragment.this.f52450h).m53153r0(GroupProfileFragment.this.f52450h, GroupProfileFragment.this.f52451i, new a());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                GroupProfileFragment.this.f52461s.setVisibility(8);
            }
        }

        public C15045j0(int loaderId, HashMap<String, File> filesMap) {
            this.f52499a = loaderId;
            this.f52500b = filesMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 65447 && id2 != 65448 && id2 != 65449 && id2 != 65457 && id2 != 61365 && id2 != 61425 && id2 != 65463 && id2 != 65462 && id2 != 65464 && id2 != 65465) {
                if (id2 == 65456) {
                    args.putSerializable("filesMap", this.f52500b);
                    return new DataLoader(GroupProfileFragment.this.f52450h, args);
                }
                return null;
            }
            return new DataLoader(GroupProfileFragment.this.f52450h, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$k */
    public class C15046k implements ViewTopicListFooter.InterfaceC15833c {
        public C15046k() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            GroupProfileFragment.this.m58184gb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$k0 */
    public class C15047k0 implements LoaderManager.LoaderCallbacks<TData<GroupMember>> {
        public C15047k0() {
        }

        public /* synthetic */ C15047k0(GroupProfileFragment groupProfileFragment, C15046k c15046k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<GroupMember>> loader, TData<GroupMember> data) {
            GroupProfileFragment.this.f52463u.destroyLoader(45054);
            GroupProfileFragment.this.f52461s.setVisibility(8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "小组信息获取失败";
                }
                C6518a.m23606k(GroupProfileFragment.this.f52450h, errorMsg).m23623s();
                return;
            }
            C6518a.m23606k(GroupProfileFragment.this.f52450h, data.getMsg()).m23623s();
            TopicFolder topicFolder = new TopicFolder();
            topicFolder.setId(0);
            C14536h.m56046t().m56062w(topicFolder);
            GroupProfileFragment.this.getActivity().setResult(-1);
            GroupProfileFragment.this.getActivity().finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<GroupMember>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 45054) {
                return new DepDataLoader(GroupProfileFragment.this.f52450h, args, GroupMember.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<GroupMember>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$l */
    public class C15048l implements C21127j.b {
        public C15048l() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            GroupProfileFragment.this.f52465w.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$m */
    public class C15049m implements GroupManager.InterfaceC13817p {
        public C15049m() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$n */
    public class C15050n extends C41783j {
        public C15050n() {
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View arg1, Bitmap bitmap) {
            if (bitmap != null) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int i11 = 1024;
                if (width < 1024 || height < 1024) {
                    if (width > height) {
                        width = height;
                    }
                    i11 = 180;
                    if (width >= 180) {
                        i11 = width;
                    }
                }
                bitmap.recycle();
                GroupProfileFragment.this.m58147Oa(imageUri, i11, 61414);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$o */
    public class C15051o implements GroupManager.InterfaceC13817p {
        public C15051o() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13817p
        /* renamed from: a */
        public boolean mo53089a(Group dull, Group edge) {
            if (dull == null) {
                return false;
            }
            dull.setIntroduce(edge.getIntroduce());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$p */
    public class DialogInterfaceOnClickListenerC15052p implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f52509a;

        public DialogInterfaceOnClickListenerC15052p(final CustomerDialog val$cd) {
            this.f52509a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupProfileFragment.this.f52458p.m107173l();
            this.f52509a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$q */
    public class DialogInterfaceOnClickListenerC15053q implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f52511a;

        /* renamed from: b */
        public final /* synthetic */ int f52512b;

        public DialogInterfaceOnClickListenerC15053q(final GroupMember val$member, final int val$operaType) {
            this.f52511a = val$member;
            this.f52512b = val$operaType;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupProfileFragment.this.m58257yb(this.f52511a, this.f52512b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$r */
    public class DialogInterfaceOnClickListenerC15054r implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f52514a;

        public DialogInterfaceOnClickListenerC15054r(final CustomerDialog val$cd) {
            this.f52514a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f52514a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$s */
    public class DialogInterfaceOnClickListenerC15055s implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ GroupMember f52516a;

        public DialogInterfaceOnClickListenerC15055s(final GroupMember val$member) {
            this.f52516a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupProfileFragment.this.m58243Qa(this.f52516a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$t */
    public class C15056t implements AbsListView.OnScrollListener {
        public C15056t() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (GroupProfileFragment.this.f52459q.m61057f()) {
                return;
            }
            if (totalItemCount > visibleItemCount) {
                GroupProfileFragment.this.f52459q.m61059h(false, true);
            } else {
                GroupProfileFragment.this.f52459q.m61059h(false, false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && GroupProfileFragment.this.f52459q.getState() == 0 && GroupProfileFragment.this.f52459q.m61057f()) {
                GroupProfileFragment.this.f52459q.m61060i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$u */
    public class ViewOnClickListenerC15057u implements View.OnClickListener {
        public ViewOnClickListenerC15057u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intent = new Intent(GroupProfileFragment.this.getActivity(), (Class<?>) GroupMemberSearchActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("group", GroupProfileFragment.this.f52451i);
            if (GroupProfileFragment.this.f52449g == 9) {
                bundle.putInt("fromType", 3);
            }
            bundle.putInt("from", 1);
            intent.putExtra("args", bundle);
            GroupProfileFragment.this.startActivityForResult(intent, 61415);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$v */
    public class C15058v implements AdapterView.OnItemClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$v$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ GroupMember f52521a;

            public a(final GroupMember val$member) {
                this.f52521a = val$member;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                GroupProfileFragment groupProfileFragment = GroupProfileFragment.this;
                groupProfileFragment.m58255wb(groupProfileFragment.f52451i.getBbsid(), this.f52521a.getPuid());
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$v$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        public C15058v() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            GroupMember groupMember = (GroupMember) parent.getItemAtPosition(position);
            if (groupMember == null) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (groupMember.getMemberType() != 0) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (GroupProfileFragment.this.f52449g != 9 && GroupProfileFragment.this.f52441K != 3) {
                GroupProfileFragment.this.m58251lb(groupMember.getUid(), groupMember.getPuid());
            } else {
                String string = GroupProfileFragment.this.getString(C8207R.string.sure_choose_new_created, groupMember.getName());
                CustomerDialog customerDialog = new CustomerDialog(GroupProfileFragment.this.getActivity());
                customerDialog.m24858C(string);
                customerDialog.m24869N(GroupProfileFragment.this.getString(C8207R.string.comment_ok), new a(groupMember));
                customerDialog.m24864I(GroupProfileFragment.this.getString(C8207R.string.comment_cancle), new b());
                customerDialog.show();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$w */
    public class C15059w implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f52524a;

        public C15059w(final C26167c val$pwMenu) {
            this.f52524a = val$pwMenu;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) {
            this.f52524a.m107252f();
            if (C26117w.m106852d(item, GroupProfileFragment.f52424p1)) {
                GroupProfileFragment.this.m58123Db();
                return;
            }
            if (!C26117w.m106852d(item, GroupProfileFragment.f52422n1)) {
                if (C26117w.m106852d(item, GroupProfileFragment.f52423o1)) {
                    GroupProfileFragment.this.m58137Ia();
                }
            } else {
                Intent intent = new Intent(GroupProfileFragment.this.f52450h, (Class<?>) GroupProfileEditorActivity.class);
                Bundle bundle = new Bundle();
                bundle.putParcelable("group", GroupProfileFragment.this.f52451i);
                intent.putExtras(bundle);
                GroupProfileFragment.this.startActivityForResult(intent, 61410);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$x */
    public class C15060x implements GroupManager.InterfaceC13817p {
        public C15060x() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13817p
        /* renamed from: a */
        public boolean mo53089a(Group dull, Group edge) {
            if (dull == null) {
                return false;
            }
            dull.setShowActivity(edge.getShowActivity());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$y */
    public class C15061y implements DataLoader.OnCompleteListener {
        public C15061y() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            if (loaderId == 65441) {
                C41634a.m168602a(applicationContext, result, GroupMember.class);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupProfileFragment$z */
    public class C15062z implements Comparator<GroupMember> {
        public C15062z() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(GroupMember o12, GroupMember o22) {
            if (Objects.equals(o12, o22)) {
                return 0;
            }
            if (o12 == null && o22 != null) {
                return 1;
            }
            if (o12 != null && o22 == null) {
                return -1;
            }
            int iCompare = Integer.compare(o22.getManager(), o12.getManager());
            if (iCompare == 0) {
                return Long.compare(o22.getJoinTime(), o12.getJoinTime());
            }
            return iCompare;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Db */
    public void m58123Db() {
        C35164d.m139658h(2);
        CustomerDialog customerDialog = new CustomerDialog(this.f52450h);
        customerDialog.m24883z(C8207R.string.topiclist_quite);
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC15042i(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.grouplist_Quit), new DialogInterfaceOnClickListenerC15044j());
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jb */
    public void m58191jb() {
        C35164d.m139660j(1);
        String rankUrl = this.f52451i.getRankUrl();
        if (C26117w.m106867s(rankUrl)) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(rankUrl);
        webViewerParams.setUseClientTool(0);
        Intent intent = new Intent(this.f52450h, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f52450h.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: kb */
    public void m58194kb() {
        C35164d.m139660j(2);
        Intent intent = new Intent(this.f52450h, (Class<?>) GroupProfileEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f52451i);
        intent.putExtras(bundle);
        startActivityForResult(intent, 61410);
    }

    /* renamed from: La */
    public void m58237La() {
        C35164d.m139660j(3);
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putBoolean("choiceModel", true);
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(this.f52444N.list_person);
        bundle.putParcelableArrayList("selectedDeptItems", this.f52444N.getDepartmentList(true));
        bundle.putBoolean("onlyChoicePerson", !C24155b.f90806k);
        bundle.putInt("fromNotice", 1);
        bundle.putInt("fromType", 0);
        bundle.putInt("fromAddGroupMember", 1);
        bundle.putParcelable("group", this.f52451i);
        bundle.putParcelableArrayList("groupPuidList", m58168Xa(this.f52464v));
        C8107h.m31050e(this, AllContactNewFragment2.class, bundle, 61411);
    }

    @Subscribe
    public void onRefreshData(C40753p event) {
        m58250fb(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cb */
    public void m58120Cb() {
        if (C26117w.m106865q(this.f52451i.getQrcode_img())) {
            return;
        }
        DialogC15930t1 dialogC15930t1 = new DialogC15930t1(this.f52450h);
        dialogC15930t1.m61518i(this.f52451i);
        if (dialogC15930t1.isShowing()) {
            return;
        }
        dialogC15930t1.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Eb */
    public void m58126Eb() {
        if (this.f52451i.getShowQrcode() == 0) {
            m58150Pb();
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f52450h);
        customerDialog.m24858C(getString(C8207R.string.topiclist_turnoffcode) + "\n" + getString(C8207R.string.topiclist_code_enable) + "\n" + getString(C8207R.string.topiclist_code_noRepler));
        customerDialog.setCancelable(false);
        customerDialog.m24869N(getString(C8207R.string.comment_closed), new DialogInterfaceOnClickListenerC15036f());
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC15038g());
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fb */
    public void m58129Fb() {
        if (this.f52452j.getModifyName() != 1) {
            m58248Xb();
            return;
        }
        View viewInflate = LayoutInflater.from(this.f52450h).inflate(C8207R.layout.pw_group_avatar_options, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(C8207R.color.transparent)));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        viewInflate.findViewById(C8207R.id.viewContainer).setOnClickListener(new ViewOnClickListenerC15026a(popupWindow));
        popupWindow.showAtLocation(this.f52454l, 17, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
        ((TextView) viewInflate.findViewById(C8207R.id.btnTakePhoto)).setOnClickListener(new ViewOnClickListenerC15028b(popupWindow));
        ((TextView) viewInflate.findViewById(C8207R.id.btnSelectImage)).setOnClickListener(new ViewOnClickListenerC15030c(popupWindow));
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llPreview);
        if (this.f52451i.getLogo_img() == null) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            ((TextView) linearLayout.findViewById(C8207R.id.btnPreview)).setOnClickListener(new ViewOnClickListenerC15032d(popupWindow));
        }
        ((TextView) viewInflate.findViewById(C8207R.id.btnCancel)).setOnClickListener(new ViewOnClickListenerC15034e(popupWindow));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gb */
    public void m58132Gb() {
        Collections.sort(this.f52464v, new C15062z());
    }

    /* renamed from: Hb */
    private void m58135Hb() {
        String strM86983ac = C21883s.m86983ac(this.f52451i.getId(), AccountManager.m97946E().m97969F().getUid(), this.f52451i.getShowActivity() == 1 ? 0 : 1);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86983ac);
        this.f52463u.destroyLoader(f52390P0);
        this.f52461s.setVisibility(0);
        this.f52463u.initLoader(f52390P0, bundle, new C15045j0(f52390P0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ia */
    public void m58137Ia() {
        Intent intent = new Intent(this.f52450h, (Class<?>) GroupAddMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 2);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f52451i);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 61411);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jb */
    public void m58139Jb() {
        int i11 = this.f52451i.getLockAdd() == 1 ? 0 : 1;
        Group group = this.f52451i;
        String strM86758Kc = C21883s.m86758Kc((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52451i.getBbsid(), this.f52451i.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86758Kc);
        this.f52463u.destroyLoader(f52399W0);
        this.f52461s.setVisibility(0);
        this.f52463u.initLoader(f52399W0, bundle, new C15045j0(f52399W0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ka */
    public void m58141Ka(String uid, boolean remove) {
        ValidateFriendActivity.m100022q5(this.f52450h, 61409, uid, remove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Nb */
    public void m58145Nb() {
        int i11 = this.f52451i.getShowPic() == 1 ? 0 : 1;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            C6518a.m23605j(this.f52450h, C8207R.string.puid_null).m23623s();
            return;
        }
        String strM87159m8 = C21883s.m87159m8(puid, this.f52451i.getId(), this.f52451i.getBbsid(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87159m8);
        this.f52463u.destroyLoader(65464);
        this.f52461s.setVisibility(0);
        this.f52463u.initLoader(65464, bundle, new C15045j0(65464));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ob */
    public void m58148Ob() {
        int i11 = this.f52451i.getIsShow() == 0 ? 1 : 0;
        Group group = this.f52451i;
        String strM87119jd = C21883s.m87119jd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52451i.getBbsid(), this.f52451i.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87119jd);
        this.f52463u.destroyLoader(f52397V0);
        this.f52461s.setVisibility(0);
        this.f52463u.initLoader(f52397V0, bundle, new C15045j0(f52397V0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pb */
    public void m58150Pb() {
        int i11 = this.f52451i.getShowQrcode() == 1 ? 0 : 1;
        Group group = this.f52451i;
        String strM87134kd = C21883s.m87134kd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52451i.getBbsid(), this.f52451i.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87134kd);
        this.f52463u.destroyLoader(65447);
        this.f52461s.setVisibility(0);
        this.f52463u.initLoader(65447, bundle, new C15045j0(65447));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qb */
    public void m58152Qb() {
        int i11 = this.f52451i.getMemberVisible() == 1 ? 0 : 1;
        Group group = this.f52451i;
        String strM87149ld = C21883s.m87149ld((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52451i.getBbsid(), this.f52451i.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87149ld);
        this.f52463u.destroyLoader(65448);
        this.f52461s.setVisibility(0);
        this.f52463u.initLoader(65448, bundle, new C15045j0(65448));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rb */
    public void m58154Rb() {
        int i11 = this.f52451i.getIsCheck() == 1 ? 0 : 1;
        Group group = this.f52451i;
        String strM87209pd = C21883s.m87209pd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52451i.getBbsid(), this.f52451i.getId(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87209pd);
        this.f52463u.destroyLoader(65449);
        this.f52461s.setVisibility(0);
        this.f52463u.initLoader(65449, bundle, new C15045j0(65449));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sa */
    public void m58156Sa() {
        this.f52463u.destroyLoader(65444);
        this.f52461s.setVisibility(0);
        this.f52457o.setEnabled(false);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86967Za(AccountManager.m97946E().m97969F().getPuid(), this.f52451i.getId()));
        this.f52463u.initLoader(65444, bundle, new C15033d0(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sb */
    public void m58157Sb() {
        if (ContextCompat.checkSelfPermission(this.f52450h, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this.f52450h, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this.f52450h, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
            return;
        }
        File file = new File(C15916q.m61442h(), System.currentTimeMillis() + C19747o.f72588d);
        this.f52433C = file;
        if (!file.getParentFile().exists()) {
            this.f52433C.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(getContext(), C0112b.m560a() + ".appFileProvider", this.f52433C);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 61412);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Tb */
    public void m58159Tb() {
        Intent intent = new Intent(this.f52450h, (Class<?>) GroupTopicSettingActivity.class);
        intent.putExtra("group", this.f52451i);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ub */
    public void m58162Ub() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f52451i);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra(C33665n.f128666z, selPersonInfo);
        intent.putExtra("canChangeReceiver", false);
        intent.putExtra(C10883e.f36843a, C10883e.f36833Q);
        intent.putExtra("tag", "circleId" + this.f52451i.getId());
        startActivityForResult(intent, 61418);
    }

    /* renamed from: Vb */
    private void m58164Vb() {
        this.f52463u.destroyLoader(65456);
        this.f52461s.setVisibility(0);
        Group group = this.f52451i;
        String strM87014cd = C21883s.m87014cd((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52451i.getBbsid(), this.f52451i.getId());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87014cd);
        HashMap map = new HashMap();
        map.put("file", new File(this.f52435E));
        this.f52463u.initLoader(65456, bundle, new C15045j0(65456, map));
    }

    /* renamed from: Wa */
    private List<String> m58166Wa() {
        ArrayList arrayList = new ArrayList();
        if (this.f52452j.getAddMem() == 1) {
            arrayList.add(f52423o1);
        }
        if (this.f52452j.getDismiss() == 1) {
            arrayList.add(f52424p1);
        }
        return arrayList;
    }

    /* renamed from: Xa */
    private ArrayList<ContactPersonInfo> m58168Xa(List<GroupMember> mTotalMembers) {
        ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
        for (GroupMember groupMember : mTotalMembers) {
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setPuid(groupMember.getPuid());
            arrayList.add(contactPersonInfo);
        }
        return arrayList;
    }

    /* renamed from: Ya */
    private List<String> m58170Ya() {
        ArrayList arrayList = new ArrayList();
        Iterator<GroupMember> it = this.f52464v.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getPuid());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Za */
    public UserFlower m58172Za(String puid) {
        C21127j c21127j = this.f52446P;
        if (c21127j == null) {
            return null;
        }
        return c21127j.m83497d(puid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ab */
    public void m58174ab() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f52451i);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(this.f52450h, (Class<?>) CreateChatOrAddMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(C33665n.f128666z, selPersonInfo);
        bundle.putInt("chatCreateFrom", 1);
        intent.putExtras(bundle);
        startActivityForResult(intent, 61416);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bb */
    public void m58176bb() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f52451i);
        TopicCheckListActivity.m55481T4(this.f52450h, bundle);
    }

    /* renamed from: db */
    private void m58179db() {
        this.f52459q.setTopicListFooterListener(new C15046k());
        this.f52458p.setOnScrollListener(new C15056t());
    }

    /* renamed from: eb */
    private void m58181eb() {
        f52424p1 = getString(C8207R.string.topiclist_code_dismissGroup);
        f52422n1 = getString(C8207R.string.topiclist_code_Groupinfo);
        f52423o1 = getString(C8207R.string.pcenter_notes_group_new_member);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gb */
    public void m58184gb() {
        this.f52463u.destroyLoader(65441);
        int size = (this.f52464v.size() / this.f52447e) + 1;
        if (size == 1) {
            this.f52437G = "";
            this.f52438H = "";
        }
        String strM86682Fb = this.f52449g == 1 ? C21883s.m86682Fb(this.f52451i.getId(), this.f52451i.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), this.f52468z, this.f52438H, this.f52437G, size, this.f52447e) : C21883s.m86680F9(this.f52451i.getId(), this.f52451i.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), this.f52438H, this.f52437G, size, this.f52447e);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86682Fb);
        this.f52463u.initLoader(65441, bundle, new C15035e0(this, null));
    }

    /* renamed from: hb */
    private void m58186hb() {
        if (this.f52446P == null) {
            C21127j c21127j = new C21127j(this.f52450h, this.f52463u);
            this.f52446P = c21127j;
            c21127j.m83501h(new C15048l());
        }
    }

    /* renamed from: ib */
    public static GroupProfileFragment m58188ib(Bundle args) {
        GroupProfileFragment groupProfileFragment = new GroupProfileFragment();
        groupProfileFragment.setArguments(args);
        return groupProfileFragment;
    }

    private void initView(View view) {
        this.f52454l = view.findViewById(C8207R.id.viewContainer);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f52455m = button;
        C15046k c15046k = null;
        button.setOnClickListener(new ViewOnClickListenerC15029b0(this, c15046k));
        this.f52456n = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f52440J = (RelativeLayout) view.findViewById(C8207R.id.rl_no_list_tip);
        this.f52443M = (TextView) view.findViewById(C8207R.id.tv_no_data_tip);
        GroupAuth groupAuth = this.f52451i.getGroupAuth();
        int i11 = this.f52449g;
        if (i11 == 9) {
            this.f52456n.setText(C8207R.string.pcenter_title_group_topic_groupzr);
        } else if (i11 == 43681) {
            this.f52447e = 20;
            this.f52456n.setText(C8207R.string.grouplist_list_member);
        } else if (groupAuth == null || groupAuth.getAddMem() != 1) {
            this.f52456n.setText(C8207R.string.pcenter_notes_group_topic_groupinfo);
        } else {
            this.f52456n.setText(getActivity().getResources().getString(C8207R.string.pcenter_notes_groupinfo));
        }
        if (this.f52449g == 1) {
            view.findViewById(C8207R.id.viewTitleBar).setVisibility(8);
        }
        this.f52457o = (Button) view.findViewById(C8207R.id.btnRight);
        m58249cb();
        this.f52458p = (SlideListView) view.findViewById(C8207R.id.lvGroupProfile);
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(getActivity());
        this.f52459q = viewTopicListFooter;
        viewTopicListFooter.m61059h(false, false);
        int i12 = this.f52449g;
        if (i12 == 0 || i12 == 9 || i12 == 43681) {
            View viewInflate = LayoutInflater.from(this.f52450h).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
            this.f52442L = viewInflate;
            viewInflate.setOnClickListener(new ViewOnClickListenerC15057u());
            View view2 = this.f52442L;
            if ((view2 instanceof SearchBar) && this.f52449g == 43681) {
                ((SearchBar) view2).setSearchText("搜索成员");
            }
            this.f52458p.addHeaderView(this.f52442L);
        }
        if (this.f52449g == 9) {
            this.f52458p.m107166e(SwipeListView.f100639C0);
        } else {
            this.f52458p.m107166e(SwipeListView.f100641V0);
        }
        this.f52460r = view.findViewById(C8207R.id.viewLoading);
        this.f52461s = view.findViewById(C8207R.id.viewLoading2);
        this.f52462t = view.findViewById(C8207R.id.viewReload);
        FooterGroupProfile footerGroupProfileM58239Ma = m58239Ma();
        this.f52453k = footerGroupProfileM58239Ma;
        int i13 = this.f52449g;
        if (i13 != 43681 && i13 != 1) {
            this.f52458p.addFooterView(footerGroupProfileM58239Ma);
        }
        C15917q0 c15917q0 = new C15917q0(this.f52450h, this.f52464v, this.f52452j);
        this.f52465w = c15917q0;
        c15917q0.m61451d(this.f52436F);
        this.f52465w.m61455h(new C15039g0(this, c15046k));
        this.f52465w.m61453f(this.f52451i);
        int i14 = this.f52449g;
        if (i14 == 43681 || i14 == 1) {
            this.f52459q.m61055d(this.f52450h.getResources().getString(C8207R.string.list_end));
            this.f52458p.addFooterView(this.f52459q);
        }
        this.f52458p.setAdapter((ListAdapter) this.f52465w);
        this.f52458p.setOnItemClickListener(new C15058v());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nb */
    public void m58202nb() {
        this.f52463u.destroyLoader(65443);
        this.f52461s.setVisibility(0);
        this.f52457o.setEnabled(false);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86982ab(AccountManager.m97946E().m97969F().getUid(), this.f52451i.getId(), this.f52451i.getBbsid()));
        this.f52463u.initLoader(65443, bundle, new C15041h0(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ob */
    public void m58205ob() {
        this.f52465w.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tb */
    public void m58217tb() {
        startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), 61413);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ub */
    public void m58220ub() {
        Intent intent = new Intent();
        intent.setAction(WebAppGroupSupermaketFragment.f85992h1);
        LocalBroadcastManager.getInstance(getContext()).sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: vb */
    public void m58223vb() {
        Intent intent = new Intent();
        intent.setAction(WebAppViewerActivity.f85997q);
        LocalBroadcastManager.getInstance(getContext()).sendBroadcast(intent);
    }

    /* renamed from: Ab */
    public final void m58232Ab(final GroupMember member) {
        CustomerDialog customerDialog = new CustomerDialog(this.f52450h);
        String name = member.getName();
        if (C26117w.m106865q(name)) {
            name = member.getNick();
        }
        customerDialog.m24858C(String.format(getString(C8207R.string.group_info_delte_memeber), name));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC15054r(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.grouplist_Delete), new DialogInterfaceOnClickListenerC15055s(member));
        customerDialog.show();
    }

    /* renamed from: Bb */
    public final void m58233Bb(final GroupMember member, final int operaType) {
        CustomerDialog customerDialog = new CustomerDialog(this.f52450h);
        String name = member.getName();
        if (C26117w.m106865q(name)) {
            name = member.getNick();
        }
        if (operaType == 1) {
            customerDialog.m24858C(getString(C8207R.string.topiclist_code_isSet) + " " + name + " " + getString(C8207R.string.topiclist_code_asadmin));
        } else if (operaType == 0) {
            customerDialog.m24858C(getString(C8207R.string.topiclist_code_isdisSet) + " " + name + " " + getString(C8207R.string.topiclist_code_notasadmin));
        }
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC15052p(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Sure), new DialogInterfaceOnClickListenerC15053q(member, operaType));
        customerDialog.show();
    }

    /* renamed from: Ja */
    public final void m58235Ja(List<GroupMember> members) {
        int i11 = this.f52449g;
        if (i11 == 43681 || i11 == 1 || members.isEmpty()) {
            return;
        }
        GroupMember groupMember = new GroupMember();
        groupMember.setMemberType(2);
        if (this.f52451i.isShowMemberCount()) {
            groupMember.setName(this.f52450h.getString(C8207R.string.pcenter_contents_member) + "(" + this.f52451i.getS_memCount2() + "" + getString(C8207R.string.topiclist_code_people) + ")");
        } else {
            groupMember.setName("");
        }
        if (this.f52451i.isShowTopicCount()) {
            groupMember.setTopicCount(getString(C8207R.string.topiclist_code_Topics) + "(" + this.f52451i.getS_topicCount2() + ")");
        } else {
            groupMember.setTopicCount("");
        }
        this.f52464v.add(groupMember);
    }

    /* renamed from: Lb */
    public final void m58238Lb() {
        int i11 = this.f52451i.getAttention() == 1 ? 0 : 1;
        this.f52463u.destroyLoader(61425);
        String strM86930X1 = C21883s.m86930X1(this.f52451i.getId(), AccountManager.m97946E().m97969F().getUid(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86930X1);
        this.f52463u.destroyLoader(61425);
        this.f52461s.setVisibility(0);
        this.f52463u.initLoader(61425, bundle, new C15045j0(61425));
    }

    /* renamed from: Ma */
    public final FooterGroupProfile m58239Ma() {
        FooterGroupProfile footerGroupProfile = new FooterGroupProfile(this.f52450h);
        footerGroupProfile.setOptionListener(new C15040h());
        int i11 = this.f52449g;
        if (i11 != 1 && i11 != 9) {
            return footerGroupProfile;
        }
        footerGroupProfile.m57280c();
        return footerGroupProfile;
    }

    /* renamed from: Mb */
    public final void m58240Mb() {
        int i11 = this.f52451i.getShowGroupChat() == 1 ? 0 : 1;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            C6518a.m23605j(this.f52450h, C8207R.string.puid_null).m23623s();
            return;
        }
        String strM86615B4 = C21883s.m86615B4(puid, this.f52451i.getId(), this.f52451i.getBbsid(), i11);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86615B4);
        this.f52463u.destroyLoader(65465);
        this.f52461s.setVisibility(0);
        this.f52463u.initLoader(65465, bundle, new C15045j0(65465));
    }

    /* renamed from: Na */
    public final HeaderGroupProfile m58241Na() {
        HeaderGroupProfile headerGroupProfile = new HeaderGroupProfile(this.f52450h);
        headerGroupProfile.setOnChangedListener(new C15027a0());
        return headerGroupProfile;
    }

    /* renamed from: Pa */
    public boolean m58242Pa() {
        return this.f52431A;
    }

    /* renamed from: Qa */
    public final void m58243Qa(GroupMember member) {
        this.f52463u.destroyLoader(65446);
        this.f52461s.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86775M0(this.f52451i.getId(), AccountManager.m97946E().m97969F().getUid(), member.getUid()));
        this.f52463u.initLoader(65446, bundle, new C15031c0(this, member, null));
    }

    /* renamed from: Ra */
    public final void m58244Ra(GroupMember deleteMember) {
        Iterator<GroupMember> it = this.f52464v.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (C26117w.m106852d(it.next().getUid(), deleteMember.getUid())) {
                it.remove();
                this.f52448f--;
                this.f52451i.addS_memcount(-1);
                break;
            }
        }
        m58205ob();
        m58253qb();
    }

    /* renamed from: Ta */
    public final void m58245Ta() {
        Intent intent = new Intent(this.f52450h, (Class<?>) GroupModifyIntroduceActivey.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f52451i);
        intent.putExtras(bundle);
        startActivityForResult(intent, 61417);
    }

    /* renamed from: Va */
    public Group m58246Va() {
        return this.f52451i;
    }

    /* renamed from: Wb */
    public final void m58247Wb(long millis) {
        Group group = this.f52451i;
        String strM87194od = C21883s.m87194od((group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f52451i.getBbsid(), this.f52451i.getId(), millis);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87194od);
        this.f52463u.destroyLoader(65457);
        this.f52461s.setVisibility(0);
        this.f52463u.initLoader(65457, bundle, new C15045j0(65457));
    }

    /* renamed from: Xb */
    public final void m58248Xb() {
        if (this.f52451i.getLogo_img() == null) {
            return;
        }
        Intent intent = new Intent(this.f52450h, (Class<?>) UserAvatarViewerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("imageUrl", this.f52451i.getLogo_img().getLitimg());
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: cb */
    public final void m58249cb() {
        Group group;
        GroupAuth groupAuth;
        if (this.f52449g != 43681 || (group = this.f52451i) == null || group.getLimitAddMember() == 1 || C39327a.f143039q || (groupAuth = this.f52452j) == null) {
            return;
        }
        if (groupAuth.getModifyName() == 1 || this.f52452j.getAddMem() == 1) {
            this.f52457o.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_toolbar_plus_24dp, 0, 0, 0);
            this.f52457o.setVisibility(0);
            this.f52457o.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.group.ui.r1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GroupProfileFragment.m58189j9(this.f56574a, view);
                }
            });
        }
    }

    /* renamed from: fb */
    public void m58250fb(boolean refreshSelf) {
        this.f52463u.destroyLoader(65440);
        this.f52462t.setVisibility(8);
        this.f52462t.setOnClickListener(null);
        if (refreshSelf) {
            this.f52461s.setVisibility(0);
        } else {
            this.f52460r.setVisibility(0);
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86630C4(this.f52451i.getId(), this.f52451i.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), 256));
        this.f52463u.initLoader(65440, bundle, new C15037f0(refreshSelf));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C24183b c24183b = this.f52436F;
        if (c24183b != null) {
            c24183b.m98438q();
        }
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    /* renamed from: pb */
    public final void m58252pb() {
        this.f52453k.m57283f(this.f52451i, this.f52449g);
        GroupAuth groupAuth = this.f52452j;
        if (groupAuth != null) {
            groupAuth.getShowActivityManage();
        }
    }

    /* renamed from: qb */
    public final void m58253qb() {
        int i11 = this.f52449g;
        if (i11 == 43681 || i11 == 1) {
            if (this.f52439I == 1) {
                this.f52459q.m61059h(false, false);
                return;
            } else {
                this.f52459q.m61059h(true, false);
                return;
            }
        }
        if (this.f52439I != 1) {
            this.f52453k.m57285h(0);
        } else if (this.f52464v.isEmpty()) {
            this.f52453k.m57285h(2);
        } else {
            this.f52453k.m57285h(3);
        }
    }

    /* renamed from: rb */
    public final void m58254rb() {
        this.f52438H = "";
        this.f52437G = "";
        this.f52464v.clear();
        this.f52465w.notifyDataSetChanged();
        this.f52453k.m57284g();
    }

    /* renamed from: wb */
    public void m58255wb(String bbsid, String newCreaterPuid) {
        this.f52463u.destroyLoader(45054);
        this.f52461s.setVisibility(0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86856Rb(bbsid, newCreaterPuid));
        this.f52463u.initLoader(45054, bundle, new C15047k0(this, null));
    }

    /* renamed from: xb */
    public final void m58256xb(boolean refreshSelf) {
        GroupAuth groupAuth = this.f52451i.getGroupAuth();
        this.f52452j = groupAuth;
        if (groupAuth == null) {
            GroupAuth groupAuth2 = new GroupAuth();
            this.f52452j = groupAuth2;
            this.f52451i.setGroupAuth(groupAuth2);
        }
        this.f52465w.m61454g(this.f52451i.getGroupAuth());
        this.f52448f = this.f52451i.getMem_count();
        m58252pb();
        if (refreshSelf) {
            GroupManager.m53092I(this.f52450h).m53153r0(this.f52450h, this.f52451i, new C15060x());
        } else {
            this.f52453k.m57284g();
        }
        m58249cb();
    }

    /* renamed from: yb */
    public void m58257yb(GroupMember member, int setType) {
        this.f52463u.destroyLoader(65445);
        this.f52460r.setVisibility(0);
        this.f52460r.getBackground().mutate().setAlpha(12);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86870Sb(this.f52451i.getId(), AccountManager.m97946E().m97969F().getUid(), member.getUid(), setType));
        this.f52463u.initLoader(65445, bundle, new C15043i0(member, setType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m58147Oa(String imageUri, int targetPx, int requestCode) {
        String strM58161Ua = m58161Ua();
        if (strM58161Ua == null) {
            C6518a.m23606k(this.f52450h, getString(C8207R.string.no_sdcard)).m23623s();
            return;
        }
        this.f52434D = new File(strM58161Ua, System.currentTimeMillis() + C19747o.f72588d);
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(Uri.parse(imageUri), "image/*");
        intent.putExtra(C41240a.f149741d, C40111a.f146200j);
        intent.putExtra(C41240a.f149743f, 1);
        intent.putExtra(C41240a.f149744g, 1);
        intent.putExtra("outputX", targetPx);
        intent.putExtra("outputY", targetPx);
        intent.putExtra("scale", true);
        intent.putExtra("return-data", false);
        intent.putExtra("output", Uri.fromFile(this.f52434D));
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        startActivityForResult(intent, requestCode);
    }

    /* renamed from: Ua */
    private String m58161Ua() {
        File fileM4686e = C3029b.m4691j().m4686e("images");
        if (!fileM4686e.exists()) {
            fileM4686e.mkdirs();
        }
        return fileM4686e.toString();
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m58189j9(GroupProfileFragment groupProfileFragment, View view) {
        groupProfileFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        groupProfileFragment.m58237La();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: mb */
    private void m58199mb() {
        List<String> listM58166Wa = m58166Wa();
        C26167c c26167c = new C26167c();
        c26167c.m107249c(this.f52450h, listM58166Wa);
        c26167c.m107257k(this.f52457o, 53);
        c26167c.m107256j(new C15059w(c26167c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* renamed from: sb */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GroupImage m58214sb(String logoUrl) throws NumberFormatException {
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

    /* renamed from: Ib */
    public final void m58234Ib() {
        m58135Hb();
    }

    /* renamed from: Kb */
    public final void m58236Kb() {
        if (m58166Wa().isEmpty()) {
            this.f52457o.setVisibility(8);
        } else {
            this.f52457o.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.home_menu_left), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f52457o.setVisibility(8);
        }
    }

    /* renamed from: lb */
    public void m58251lb(String uId, String puId) {
        startActivityForResult(C24702w.m101055b(getContext(), puId, uId), 61419);
    }

    @Subscribe
    public void notifyReload(C40744g event) {
        if (!isAdded()) {
            return;
        }
        this.f52447e = 20;
        this.f52438H = "";
        this.f52437G = "";
        this.f52464v.clear();
        this.f52465w.notifyDataSetChanged();
        m58250fb(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        Bundle bundleExtra;
        Group group;
        Bundle bundleExtra2;
        Bundle bundleExtra3;
        Uri data2;
        Uri uriFromFile;
        Bundle bundleExtra4;
        Group group2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61408) {
            if (resultCode == -1 && data != null && (bundleExtra4 = data.getBundleExtra("data")) != null && (group2 = (Group) bundleExtra4.getParcelable("group")) != null) {
                this.f52431A = true;
                GroupManager.m53092I(this.f52450h).m53153r0(this.f52450h, group2, new C15049m());
                this.f52451i.setName(group2.getName());
                this.f52451i.setIntroduce(group2.getIntroduce());
                this.f52451i.setLogo_img(group2.getLogo_img());
                return;
            }
            return;
        }
        if (requestCode == 61409) {
            if (resultCode == -1) {
                this.f52465w.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 61410) {
            if (resultCode == -1 && data != null) {
                Bundle bundleExtra5 = data.getBundleExtra("data");
                if (bundleExtra5 != null) {
                    boolean z11 = bundleExtra5.getBoolean("reloadStatus");
                    Group group3 = (Group) bundleExtra5.getParcelable("group");
                    if (group3 != null) {
                        this.f52451i = group3;
                    }
                    if (z11) {
                        m58250fb(true);
                        return;
                    } else {
                        m58252pb();
                        return;
                    }
                }
                return;
            }
            if (resultCode == -1) {
                m58250fb(false);
                return;
            }
            return;
        }
        if (requestCode == 61411) {
            if (resultCode == -1) {
                m58254rb();
                return;
            }
            return;
        }
        if (requestCode == 61412) {
            File file = this.f52433C;
            if (file != null && file.exists()) {
                m58147Oa(Uri.fromFile(this.f52433C).toString(), 1024, 61414);
                return;
            }
            return;
        }
        if (requestCode == 61414) {
            if (data != null && (uriFromFile = Uri.fromFile(this.f52434D)) != null) {
                String string = uriFromFile.toString();
                if (string.startsWith(CommonUtility.PREFIX_URI)) {
                    String[] strArr = {"_data"};
                    Cursor cursorQuery = this.f52450h.getContentResolver().query(Uri.parse(string), strArr, null, null, null);
                    if (cursorQuery != null) {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                            cursorQuery.moveToFirst();
                            string = cursorQuery.getString(columnIndexOrThrow);
                        }
                        cursorQuery.close();
                    }
                } else if (string.startsWith("file://")) {
                    string = string.substring(7);
                }
                if (string != null && !string.trim().equals("")) {
                    this.f52435E = string;
                    new File(this.f52435E);
                    m58164Vb();
                    return;
                } else {
                    Activity activity = this.f52450h;
                    C6518a.m23606k(activity, activity.getString(C8207R.string.message_upload_group_photo_error)).m23623s();
                    return;
                }
            }
            return;
        }
        if (requestCode == 61413) {
            if (data != null && (data2 = data.getData()) != null) {
                this.f52432B.m105604i(data2.toString(), new C41774a.b().m169018m(false).m169019n(false).m169017l(), new C15050n());
                return;
            }
            return;
        }
        if (requestCode == 61415) {
            if (resultCode == -1 && data != null && (bundleExtra3 = data.getBundleExtra("data")) != null) {
                if (bundleExtra3.getBoolean("dataChanged")) {
                    m58254rb();
                    return;
                } else {
                    this.f52465w.notifyDataSetChanged();
                    return;
                }
            }
            return;
        }
        if (requestCode == 61416) {
            if (resultCode == -1 && (bundleExtra2 = data.getBundleExtra("data")) != null) {
                String string2 = bundleExtra2.getString("groupChatId");
                if (!C26117w.m106865q(string2)) {
                    this.f52451i.setGroupChatId(string2);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 61417) {
            if (resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("data")) != null && (group = (Group) bundleExtra.getParcelable("group")) != null) {
                GroupManager.m53092I(this.f52450h).m53153r0(this.f52450h, group, new C15051o());
                this.f52451i.setIntroduce(group.getIntroduce());
                return;
            }
            return;
        }
        if (requestCode == 61418) {
            if (resultCode == -1) {
                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                bundle.putBoolean("dataChanged", true);
                bundle.putParcelable("group", this.f52451i);
                intent.putExtra("data", bundle);
                getActivity().setResult(-1, intent);
                getActivity().finish();
                return;
            }
            return;
        }
        if (requestCode == 61419) {
            this.f52465w.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f52450h = getActivity();
        this.f52463u = getLoaderManager();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Bundle arguments = getArguments();
        m58181eb();
        if (arguments == null) {
            C6518a.m23606k(this.f52450h, "获取小组信息失败").m23623s();
            this.f52450h.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        this.f52449g = arguments.getInt("from");
        this.f52441K = arguments.getInt("fromType", 0);
        this.f52468z = arguments.getString("searchContent", "");
        this.f52451i = (Group) arguments.getParcelable("group");
        C6335d.m22919d().m23008u().mo22909i(f52391Q, "mFrom = " + this.f52449g + " , mFromType = " + this.f52441K);
        Group group = this.f52451i;
        if (group == null) {
            C6518a.m23606k(this.f52450h, "获取小组信息失败").m23623s();
            this.f52450h.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        int i11 = this.f52449g;
        if (i11 == 1) {
            this.f52452j = group.getGroupAuth();
            this.f52447e = 20;
        } else if (i11 == 9) {
            this.f52447e = 20;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_group_profile, container, false);
        this.f52436F = new C24183b(this.f52450h);
        initView(viewInflate);
        EventBus.getDefault().register(this);
        if (this.f52449g == 1) {
            this.f52453k.m57284g();
        } else if (this.f52451i == null) {
            m58250fb(false);
        } else {
            m58256xb(false);
        }
        m58179db();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: zb */
    public final void m58258zb() {
        if (isAdded()) {
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(7);
            sourceData.setGroup(this.f52451i);
            C13449m.m51823M(this.f52450h, sourceData);
        }
    }
}
