package com.chaoxing.mobile.group.branch;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ax.C2815a;
import com.android.common.utils.NetworkUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.ChapterDiscuss;
import com.chaoxing.libhtmleditor.bean.C7677a;
import com.chaoxing.libhtmleditor.bean.C7678b;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.CreateChatOrAddMemberActivity;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.C10889k;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicHistory;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReplyOrder;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.bean.AdMapBanner;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.ErrorMsgBean;
import com.chaoxing.mobile.group.bean.GroupErrorData;
import com.chaoxing.mobile.group.bean.GroupInTopicCache;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.branch.TopicRootAdapter;
import com.chaoxing.mobile.group.dao.C14150l;
import com.chaoxing.mobile.group.dao.C14151m;
import com.chaoxing.mobile.group.dao.C14152n;
import com.chaoxing.mobile.group.dao.C14154p;
import com.chaoxing.mobile.group.module.TopicOffsetData;
import com.chaoxing.mobile.group.module.TopicOffsetData2;
import com.chaoxing.mobile.group.p230ui.C15935u2;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.group.p230ui.GroupResourceFragmentNew;
import com.chaoxing.mobile.group.p230ui.TopicCreateFolderActivity;
import com.chaoxing.mobile.group.p230ui.TopicDeleteCauseFragment;
import com.chaoxing.mobile.group.p230ui.TopicListInFolderActivity;
import com.chaoxing.mobile.group.p230ui.TopicSubListFragment;
import com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity;
import com.chaoxing.mobile.group.topic.C14531c;
import com.chaoxing.mobile.group.topic.C14536h;
import com.chaoxing.mobile.group.topic.TopicFolderListActivity;
import com.chaoxing.mobile.group.widget.TopicHeadMeunBar;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.login.C16756d;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView;
import com.chaoxing.mobile.study.home.mainpage.view.banner.C22331e;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.MsgLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.ListFooter;
import com.hyphenate.chat.EMClient;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import hk.C33665n;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import jm.C35164d;
import ne.C37914j;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p1017vh.C40740c;
import p1017vh.C40741d;
import p1017vh.C40742e;
import p1017vh.C40743f;
import p1017vh.C40753p;
import p1063wv.C41243d;
import p1122yh.C41638e;
import p1122yh.C41639f;
import p509d9.InterfaceC32467c;
import p571fa.HandlerC33023b;
import p774n2.C37850f;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicRootListFragment extends MainTopicBaseFragment implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: A1 */
    public static String f47945A1 = "load_state";

    /* renamed from: C1 */
    public static final String f47947C1 = "_showReplyByClass";

    /* renamed from: E1 */
    public static final int f47949E1 = 61416;

    /* renamed from: F1 */
    public static final int f47950F1 = 4072;

    /* renamed from: m1 */
    public static final String f47951m1 = "TopicRootListFragment";

    /* renamed from: n1 */
    public static final int f47952n1 = 4065;

    /* renamed from: o1 */
    public static final int f47953o1 = 4066;

    /* renamed from: p1 */
    public static final int f47954p1 = 4067;

    /* renamed from: q1 */
    public static final int f47955q1 = 4068;

    /* renamed from: r1 */
    public static final int f47956r1 = 4069;

    /* renamed from: s1 */
    public static final int f47957s1 = 61473;

    /* renamed from: t1 */
    public static final int f47958t1 = 61474;

    /* renamed from: u1 */
    public static final int f47959u1 = 61475;

    /* renamed from: v1 */
    public static final int f47960v1 = 19;

    /* renamed from: w1 */
    public static final int f47961w1 = 720;

    /* renamed from: x1 */
    public static final int f47962x1 = 20;

    /* renamed from: y1 */
    public static final int f47963y1 = 0;

    /* renamed from: z1 */
    public static final int f47964z1 = 1;

    /* renamed from: A */
    public C16694s1 f47965A;

    /* renamed from: B */
    public ListFooter f47966B;

    /* renamed from: C */
    public long f47967C;

    /* renamed from: C0 */
    public String f47968C0;

    /* renamed from: D */
    public C14151m f47969D;

    /* renamed from: E */
    public C14154p f47970E;

    /* renamed from: G */
    public CourseGroupClassItem f47972G;

    /* renamed from: H */
    public String f47973H;

    /* renamed from: I */
    public int f47974I;

    /* renamed from: J */
    public PopupWindow f47975J;

    /* renamed from: K */
    public boolean f47976K;

    /* renamed from: L */
    public Activity f47977L;

    /* renamed from: P */
    public ChapterDiscuss f47981P;

    /* renamed from: Q */
    public ArrayList<CourseGroupClassItem> f47983Q;

    /* renamed from: R */
    public CustomerDialog f47984R;

    /* renamed from: T */
    public C7678b<Parcelable> f47986T;

    /* renamed from: U */
    public C7677a<Group> f47987U;

    /* renamed from: V */
    public TopicHeadMeunBar f47988V;

    /* renamed from: W */
    public TopicTagsInfo f47990W;

    /* renamed from: X */
    public String f47992X;

    /* renamed from: Y */
    public boolean f47994Y;

    /* renamed from: Z */
    public boolean f47996Z;

    /* renamed from: a0 */
    public boolean f47998a0;

    /* renamed from: b0 */
    public boolean f48000b0;

    /* renamed from: b1 */
    public C21127j f48001b1;

    /* renamed from: e1 */
    public Topic f48005e1;

    /* renamed from: f1 */
    public Topic f48006f1;

    /* renamed from: g */
    public Group f48007g;

    /* renamed from: g1 */
    public InterfaceC14004k0 f48008g1;

    /* renamed from: h */
    public boolean f48009h;

    /* renamed from: h1 */
    public InterfaceC14006l0 f48010h1;

    /* renamed from: j */
    public BannerView f48013j;

    /* renamed from: m */
    public View f48019m;

    /* renamed from: n */
    public Button f48020n;

    /* renamed from: o */
    public TextView f48021o;

    /* renamed from: p */
    public Button f48022p;

    /* renamed from: q */
    public SwipeRecyclerView f48023q;

    /* renamed from: r */
    public View f48024r;

    /* renamed from: s */
    public View f48025s;

    /* renamed from: t */
    public TextView f48026t;

    /* renamed from: u */
    public UserAuth f48027u;

    /* renamed from: z */
    public TopicRootAdapter f48032z;

    /* renamed from: B1 */
    public static Executor f47946B1 = C10881c.m41487g();

    /* renamed from: D1 */
    public static String f47948D1 = "identity_state";

    /* renamed from: i */
    public boolean f48011i = false;

    /* renamed from: k */
    public List<String> f48015k = new ArrayList();

    /* renamed from: l */
    public Handler f48017l = new HandlerC33023b(this);

    /* renamed from: v */
    public List<Topic> f48028v = new ArrayList();

    /* renamed from: w */
    public List<Topic> f48029w = new ArrayList();

    /* renamed from: x */
    public ArrayList<TopicFolder> f48030x = new ArrayList<>();

    /* renamed from: y */
    public ArrayList<Topic> f48031y = new ArrayList<>();

    /* renamed from: F */
    public boolean f47971F = true;

    /* renamed from: M */
    public List<Topic> f47978M = new ArrayList();

    /* renamed from: N */
    public List<TopicFolder> f47979N = new ArrayList();

    /* renamed from: O */
    public List<Group> f47980O = new ArrayList();

    /* renamed from: S */
    public boolean f47985S = false;

    /* renamed from: c0 */
    public boolean f48002c0 = false;

    /* renamed from: P0 */
    public BannerView.InterfaceC22324d f47982P0 = new C14000i0();

    /* renamed from: V0 */
    public C14536h.g f47989V0 = new C14002j0();

    /* renamed from: W0 */
    public C14536h.h f47991W0 = new C13983a();

    /* renamed from: X0 */
    public int f47993X0 = 0;

    /* renamed from: Y0 */
    public TopicReplyOrder f47995Y0 = new TopicReplyOrder();

    /* renamed from: Z0 */
    public TopicRootAdapter.InterfaceC13957c0 f47997Z0 = new C13997h();

    /* renamed from: a1 */
    public TopicHeadMeunBar.InterfaceC15996c f47999a1 = new C13999i();

    /* renamed from: c1 */
    public C16694s1.c f48003c1 = new C14011o();

    /* renamed from: d1 */
    public C14108f0.i f48004d1 = new C14013p();

    /* renamed from: i1 */
    public List<Topic> f48012i1 = new ArrayList();

    /* renamed from: j1 */
    public List<TopicFolder> f48014j1 = new ArrayList();

    /* renamed from: k1 */
    public List<Topic> f48016k1 = new ArrayList();

    /* renamed from: l1 */
    public List<TopicFolder> f48018l1 = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$a */
    public class C13983a implements C14536h.h {
        public C13983a() {
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.h
        /* renamed from: a */
        public void mo53914a(TopicFolder parendFolder) {
            if (parendFolder != null && parendFolder.getId() == 0) {
                TopicRootListFragment.this.m53903lb();
            }
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.h
        /* renamed from: b */
        public void mo53915b(TopicFolder before, TopicFolder folder, Topic topic) {
            if (before == null || folder == null || topic == null) {
                return;
            }
            if (before.getId() == 0) {
                TopicRootListFragment.this.m53772Bb(topic);
            }
            if (folder.getId() == 0) {
                TopicRootListFragment.this.m53903lb();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$a0 */
    public class RunnableC13984a0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Topic val$topic;

        public RunnableC13984a0(final Topic val$topic) {
            this.val$topic = val$topic;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicRootListFragment.this.m53871La(this.val$topic, this.val$topic.getId() + "", this.val$topic.getUuid() + "", this.val$topic.getBbsid());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$b */
    public class C13985b extends ClickableSpan {
        public C13985b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (TopicRootListFragment.this.f48007g.getStatus_join() == 1) {
                TopicRootListFragment.this.f48026t.setEnabled(true);
                if (ServiceAppConfig.getCurConfig().getNoPhone() == 0 && TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPhone())) {
                    C16756d.m64950c(TopicRootListFragment.this.getContext());
                } else if (C16758f.m64957a(TopicRootListFragment.this.getContext(), false)) {
                    TopicRootListFragment.this.m53876Oa();
                } else {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(Color.parseColor("#0099ff"));
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$b0 */
    public class C13986b0 implements Comparator<Topic> {
        public C13986b0() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Topic a11, Topic b11) {
            return String.valueOf(a11.getId()).compareTo(String.valueOf(b11.getId()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$c */
    public class ViewOnClickListenerC13987c implements View.OnClickListener {
        public ViewOnClickListenerC13987c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootListFragment.this.m53903lb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$c0 */
    public class C13988c0 implements Comparator<TopicFolder> {
        public C13988c0() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TopicFolder a11, TopicFolder b11) {
            return String.valueOf(a11.getId()).compareTo(String.valueOf(b11.getId()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$d */
    public class ViewOnClickListenerC13989d implements View.OnClickListener {
        public ViewOnClickListenerC13989d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicRootListFragment.this.m53828mb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$d0 */
    public class RunnableC13990d0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$list;

        public RunnableC13990d0(final List val$list) {
            this.val$list = val$list;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (TopicHistory topicHistory : this.val$list) {
                topicHistory.setIsNormalSave(0);
                C14150l.m54459n(TopicRootListFragment.this.f47977L).m54461B(topicHistory);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$e */
    public class C13991e extends C2815a<Result<TopicList>> {
        public C13991e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$e0 */
    public class C13992e0 extends C2815a<List<TopicTagsInfo>> {
        public C13992e0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$f */
    public class C13993f extends C2815a<Result<TopicOffsetData2>> {
        public C13993f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$f0 */
    public class ViewOnClickListenerC13994f0 implements View.OnClickListener {
        public ViewOnClickListenerC13994f0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View pView) {
            NBSActionInstrumentation.onClickEventEnter(pView);
            TopicRootListFragment.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$g */
    public class RunnableC13995g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13995g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicRootListFragment.this.m53854xb();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$g0 */
    public class C13996g0 extends RecyclerView.OnScrollListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 1) {
                C6414o.m23258P();
            }
            TopicRootListFragment.this.m53854xb();
        }

        public C13996g0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            if (dy2 != 0 && TopicRootListFragment.this.f47975J != null) {
                TopicRootListFragment.this.f47975J.dismiss();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$h */
    public class C13997h implements TopicRootAdapter.InterfaceC13957c0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$h$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ CustomerDialog f48045a;

            public a(final CustomerDialog val$cd) {
                this.f48045a = val$cd;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                this.f48045a.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$h$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ TopicFolder f48047a;

            public b(final TopicFolder val$folder) {
                this.f48047a = val$folder;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                TopicRootListFragment.this.m53862Fa(this.f48047a, 1);
            }
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: s */
        public boolean mo53763s(Topic topic, TopicFolder folder) {
            if (topic != null) {
                if (TopicRootListFragment.this.f47978M != null && TopicRootListFragment.this.f47978M.size() > 0) {
                    for (int i11 = 0; i11 < TopicRootListFragment.this.f47978M.size(); i11++) {
                        if (TopicRootListFragment.this.f47978M.get(i11) != null && (TopicRootListFragment.this.f47978M.get(i11) instanceof Topic) && ((Topic) TopicRootListFragment.this.f47978M.get(i11)).getId() == topic.getId()) {
                            return true;
                        }
                    }
                }
            } else if (TopicRootListFragment.this.f47979N != null && TopicRootListFragment.this.f47979N.size() > 0 && folder != null) {
                for (int i12 = 0; i12 < TopicRootListFragment.this.f47979N.size(); i12++) {
                    if (TopicRootListFragment.this.f47979N.get(i12) != null && (TopicRootListFragment.this.f47979N.get(i12) instanceof TopicFolder) && ((TopicFolder) TopicRootListFragment.this.f47979N.get(i12)).getId() == folder.getId()) {
                        return true;
                    }
                }
            }
            return false;
        }

        public C13997h() {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: a */
        public CourseGroupClassItem mo53745a() {
            return TopicRootListFragment.this.f47972G;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: c */
        public void mo53747c(Topic topic) {
            if (C33960f.m137136l(TopicRootListFragment.this.f47977L)) {
                C14108f0.m54197h().m54223v(TopicRootListFragment.this.getActivity(), topic);
            }
            C35164d.m139658h(6);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: d */
        public boolean mo53748d(Topic item) {
            return TopicRootListFragment.this.f48016k1.contains(item);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: e */
        public boolean mo53749e() {
            TopicRootListFragment topicRootListFragment = TopicRootListFragment.this;
            return topicRootListFragment.m53885Ua(topicRootListFragment.f48007g);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: f */
        public boolean mo53750f() {
            return (TopicRootListFragment.this.f48027u == null || TopicRootListFragment.this.f48027u.getGroupAuth() == null || TopicRootListFragment.this.f48027u.getGroupAuth().getModifyTopicFolder() != 1) ? false : true;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: g */
        public void mo53751g(Topic topic, boolean isTopTopic, View pView) {
            if (TopicRootListFragment.this.f48009h) {
                if (pView.getTag() == null) {
                    return;
                }
                TopicRootAdapter.C13961e0 c13961e0 = (TopicRootAdapter.C13961e0) pView.getTag();
                c13961e0.f47863I.setChecked(!r1.isChecked());
                c13961e0.f47863I.isChecked();
                return;
            }
            if (C33960f.m137133i()) {
                return;
            }
            if (topic.isActiveTopic() && isTopTopic) {
                C41638e.m168611b().m168614d(TopicRootListFragment.this.getActivity(), topic.getAttachment().get(0));
            } else {
                C14108f0.m54197h().m54220s(TopicRootListFragment.this.getActivity(), TopicRootListFragment.this.f48007g, topic, TopicRootListFragment.this.f48030x, TopicRootListFragment.f47956r1, true, 0, TopicRootListFragment.this.f47972G, (ChatCourseInfo) TopicRootListFragment.this.getArguments().getParcelable("clazzData"), TopicRootListFragment.this.m53867Ia(topic));
            }
            if (topic.getAlreadlyRead() == 1) {
                if (isTopTopic) {
                    TopicRootListFragment.this.m53861Ea(topic);
                } else {
                    TopicRootListFragment.this.m53879Pb(topic);
                }
            }
            topic.setAlreadlyRead(0);
            TopicRootListFragment.this.f48032z.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: i */
        public boolean mo53753i(TopicFolder item) {
            return TopicRootListFragment.this.f48018l1.contains(item);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: k */
        public void mo53755k(View contentCover, View attachmentCover, Topic topic, Attachment attachment) {
            TopicRootListFragment.this.m53805Vb(contentCover, attachmentCover, attachmentCover, topic, attachment);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: l */
        public void mo53756l(Topic topic) {
            TopicRootListFragment.this.m53908tb(topic);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: m */
        public void mo53757m(Topic topic) {
            TopicRootListFragment.this.m53853xa(topic.getCreate_puid(), false);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: n */
        public boolean mo53758n(View mItemView, View contentCover, View attachmentCover, Topic topic) {
            if (TopicRootListFragment.this.f48009h) {
                return false;
            }
            return TopicRootListFragment.this.m53805Vb(mItemView, contentCover, attachmentCover, topic, null);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: o */
        public void mo53759o(String userpuId) {
            TopicRootListFragment.this.m53901j8(userpuId);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: p */
        public boolean mo53760p() {
            return (TopicRootListFragment.this.f48027u == null || TopicRootListFragment.this.f48027u.getGroupAuth() == null || TopicRootListFragment.this.f48027u.getGroupAuth().getDelTopicFolder() != 1) ? false : true;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: q */
        public void mo53761q(Topic topic, TopicFolder folder, boolean checked) {
            if (checked) {
                if (topic != null) {
                    TopicRootListFragment.this.f48016k1.add(topic);
                    TopicRootListFragment.this.f47986T.m29039c(topic);
                }
                if (folder != null) {
                    TopicRootListFragment.this.f48018l1.add(folder);
                    TopicRootListFragment.this.f47986T.m29039c(folder);
                }
            } else {
                if (topic != null && TopicRootListFragment.this.f48016k1 != null && TopicRootListFragment.this.f48016k1.size() > 0) {
                    for (int i11 = 0; i11 < TopicRootListFragment.this.f48016k1.size(); i11++) {
                        if (((Topic) TopicRootListFragment.this.f48016k1.get(i11)).getId() == topic.getId()) {
                            Topic topic2 = (Topic) TopicRootListFragment.this.f48016k1.get(i11);
                            TopicRootListFragment.this.f48016k1.remove(topic2);
                            TopicRootListFragment.this.f47986T.m29045j(topic2);
                        }
                    }
                }
                if (folder != null && TopicRootListFragment.this.f48018l1 != null && TopicRootListFragment.this.f48018l1.size() > 0) {
                    for (int i12 = 0; i12 < TopicRootListFragment.this.f48018l1.size(); i12++) {
                        if (((TopicFolder) TopicRootListFragment.this.f48018l1.get(i12)).getId() == folder.getId()) {
                            TopicFolder topicFolder = (TopicFolder) TopicRootListFragment.this.f48018l1.get(i12);
                            TopicRootListFragment.this.f48018l1.remove(topicFolder);
                            TopicRootListFragment.this.f47986T.m29045j(topicFolder);
                        }
                    }
                }
            }
            TopicRootListFragment.this.m53785Ib();
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: r */
        public boolean mo53762r(View itemView, TopicFolder folder) {
            if (TopicRootListFragment.this.f48009h) {
                return true;
            }
            TopicRootListFragment.this.m53849vb();
            return true;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: t */
        public void mo53764t(TopicFolder folder) {
            TopicRootListFragment.this.m53840rb(folder);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: u */
        public void mo53765u(TopicFolder folder, View pView) {
            if (!TopicRootListFragment.this.f48009h) {
                if (C33960f.m137133i()) {
                    return;
                }
                TopicRootListFragment.this.m53902jb(folder);
            } else {
                if (pView.getTag() == null) {
                    return;
                }
                TopicRootAdapter.C13955b0 c13955b0 = (TopicRootAdapter.C13955b0) pView.getTag();
                if (c13955b0.f47834k.isChecked()) {
                    c13955b0.f47834k.setChecked(!r2.isChecked());
                } else {
                    if (C33960f.m137133i()) {
                        return;
                    }
                    TopicRootListFragment.this.m53902jb(folder);
                }
            }
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: v */
        public void mo53766v(TopicFolder folder) throws Resources.NotFoundException {
            if (TopicRootListFragment.this.f48007g == null || TopicRootListFragment.this.f48007g.getGroupAuth() == null || TopicRootListFragment.this.f48007g.getGroupAuth().getAddMem() != 1) {
                TopicRootListFragment.this.m53862Fa(folder, 0);
                return;
            }
            String string = TopicRootListFragment.this.getResources().getString(C8207R.string.comment__delete_message3);
            CustomerDialog customerDialog = new CustomerDialog(TopicRootListFragment.this.getActivity());
            customerDialog.m24858C(string);
            customerDialog.m24864I(TopicRootListFragment.this.getString(C8207R.string.topiclist_code_Cancel), new a(customerDialog));
            customerDialog.m24869N(TopicRootListFragment.this.getString(C8207R.string.topiclist_code_Delete), new b(folder));
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: w */
        public void mo53767w(TopicFolder folder) {
            C14536h.m56045p(TopicRootListFragment.this.getActivity(), TopicRootListFragment.this.f48007g, null, folder, TopicRootListFragment.this.f47972G);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: b */
        public void mo53746b(Topic topic) {
            C14108f0.m54197h().m54221t(TopicRootListFragment.this.getActivity(), TopicRootListFragment.this.f48007g, topic, TopicRootListFragment.this.f48030x, TopicRootListFragment.this.f47972G, 9);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: j */
        public void mo53754j(Topic topic, boolean isTopTopic) {
            Topic topic2;
            if (C33960f.m137133i()) {
                return;
            }
            if (topic.isActiveTopic() && isTopTopic) {
                C41638e.m168611b().m168614d(TopicRootListFragment.this.getActivity(), topic.getAttachment().get(0));
                topic2 = topic;
            } else {
                topic2 = topic;
                C14108f0.m54197h().m54219r(TopicRootListFragment.this.getActivity(), TopicRootListFragment.this.f48007g, topic2, TopicRootListFragment.this.f48030x, 0, true, 0, TopicRootListFragment.this.f47972G, (ChatCourseInfo) TopicRootListFragment.this.getArguments().getParcelable("clazzData"));
            }
            if (topic2.getAlreadlyRead() == 1) {
                if (isTopTopic) {
                    TopicRootListFragment.this.m53861Ea(topic2);
                } else {
                    TopicRootListFragment.this.m53879Pb(topic2);
                }
            }
            topic2.setAlreadlyRead(0);
            TopicRootListFragment.this.f48032z.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: h */
        public void mo53752h(Topic topic) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$h0 */
    public class C13998h0 implements ListFooter.InterfaceC26135b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$h0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$str_json;

            public a(final String val$str_json) {
                this.val$str_json = val$str_json;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicRootListFragment.this.m53913za(this.val$str_json, null, true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$h0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicRootListFragment.this.m53854xb();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C13998h0() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            if (NetworkUtils.isNetworkAvailable(TopicRootListFragment.this.f47977L)) {
                TopicRootListFragment.this.m53828mb();
                return;
            }
            GroupInTopicCache groupInTopicCacheM54557p = TopicRootListFragment.this.f47970E.m54557p(AccountManager.m97946E().m97969F().getPuid(), TopicRootListFragment.this.f48007g.getId(), TopicRootListFragment.this.f47993X0 + "");
            if (groupInTopicCacheM54557p == null) {
                TopicRootListFragment.this.f47966B.setLoadEnable(true);
                TopicRootListFragment.this.f47966B.m107019e();
                TopicRootListFragment.this.f48017l.postDelayed(new b(), 100L);
            } else {
                String cacheContent = groupInTopicCacheM54557p.getCacheContent();
                if (TextUtils.isEmpty(cacheContent)) {
                    return;
                }
                new Handler().postDelayed(new a(cacheContent), 350L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$i */
    public class C13999i implements TopicHeadMeunBar.InterfaceC15996c {
        public C13999i() {
        }

        @Override // com.chaoxing.mobile.group.widget.TopicHeadMeunBar.InterfaceC15996c
        /* renamed from: a */
        public void mo53918a() {
            if (TextUtils.isEmpty(TopicRootListFragment.this.f47992X)) {
                TopicRootListFragment topicRootListFragment = TopicRootListFragment.this;
                topicRootListFragment.m53894ab(topicRootListFragment.f48007g.getGroupChatId());
            } else {
                TopicRootListFragment topicRootListFragment2 = TopicRootListFragment.this;
                topicRootListFragment2.m53894ab(topicRootListFragment2.f47992X);
            }
        }

        @Override // com.chaoxing.mobile.group.widget.TopicHeadMeunBar.InterfaceC15996c
        /* renamed from: b */
        public void mo53919b() {
            Resource resourceM54287b = C14125v.m54287b(TopicRootListFragment.this.f47977L);
            Bundle bundle = new Bundle();
            bundle.putParcelable("group", TopicRootListFragment.this.f48007g);
            bundle.putString("groupId", TopicRootListFragment.this.f48007g.getId());
            bundle.putString("bbsId", TopicRootListFragment.this.f48007g.getBbsid());
            bundle.putParcelable("folder", resourceM54287b);
            bundle.putInt("from", 0);
            bundle.putInt("aboutResourceCount", 1);
            bundle.putInt("isShowTitle", 1);
            C8107h.m31047b(TopicRootListFragment.this.f47977L, GroupResourceFragmentNew.class, bundle, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$i0 */
    public class C14000i0 extends BannerView.C22325e {
        public C14000i0() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView.C22325e, com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView.InterfaceC22324d
        /* renamed from: a */
        public void mo53920a(int position) {
            if (TopicRootListFragment.this.f48015k == null || TopicRootListFragment.this.f48015k.size() == 0) {
                C6335d.m22919d().m23008u().mo22911w(TopicRootListFragment.f47951m1, "onBannerClick linkBannerUrlList isEmpty");
                return;
            }
            String str = (String) TopicRootListFragment.this.f48015k.get(position);
            if (C26117w.m106867s(str)) {
                C6335d.m22919d().m23008u().mo22911w(TopicRootListFragment.f47951m1, "onBannerClick linkUrl isEmpty...");
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(str);
            webViewerParams.setUseClientTool(0);
            webViewerParams.setToolbarType(0);
            Intent intent = new Intent(TopicRootListFragment.this.getContext(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            TopicRootListFragment.this.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$j */
    public class C14001j implements InterfaceC40499d<Void> {
        public C14001j() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            if (!TextUtils.isEmpty(TopicRootListFragment.this.f47992X)) {
                ChattingActivity.m35053bc(TopicRootListFragment.this.f47977L, TopicRootListFragment.this.f47992X);
            } else if (!TopicRootListFragment.this.m53816eb() || TopicRootListFragment.this.f48007g == null) {
                TopicRootListFragment.this.m53803Ub();
            } else {
                ChattingActivity.m35053bc(TopicRootListFragment.this.f47977L, TopicRootListFragment.this.f48007g.getGroupChatId());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$j0 */
    public class C14002j0 implements C14536h.g {
        public C14002j0() {
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.g
        /* renamed from: a */
        public void mo53922a(TopicFolder currentOpenFolder) {
            if (TopicRootListFragment.this.isAdded() && currentOpenFolder.getId() == 0) {
                TopicRootListFragment.this.m53904nb(true);
            }
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.g
        /* renamed from: b */
        public void mo53923b(TopicFolder beforeFolder, TopicFolder nowFolder, TopicFolder folder) {
            if (beforeFolder == null || nowFolder == null || folder == null) {
                return;
            }
            if (beforeFolder.getId() == 0) {
                TopicRootListFragment.this.m53774Cb(folder);
                TopicRootListFragment.this.f48032z.notifyDataSetChanged();
            }
            if (nowFolder.getId() == 0) {
                TopicRootListFragment.this.m53903lb();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$k */
    public class RunnableC14003k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14003k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!TopicRootListFragment.this.f48009h && TopicRootListFragment.this.f48007g != null) {
                TopicRootListFragment.this.m53903lb();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$k0 */
    public interface InterfaceC14004k0 {
        /* renamed from: a */
        void mo53581a(UserAuth userAuth);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$l */
    public class C14005l implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f48054a;

        public C14005l(final String val$chatid) {
            this.f48054a = val$chatid;
        }

        /* renamed from: a */
        public Void m53924a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C8717g0.m33312u0(TopicRootListFragment.this.f47977L).m33358b1(this.f48054a)) {
                try {
                    EMClient.getInstance().groupManager().joinGroup(this.f48054a);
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
            Void voidM53924a = m53924a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM53924a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$l0 */
    public interface InterfaceC14006l0 {
        /* renamed from: a */
        void mo53580a(GroupErrorData errorData);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$m */
    public class DialogInterfaceOnClickListenerC14007m implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14007m() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicRootListFragment.this.m53792Na();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$m0 */
    public class C14008m0 implements DataLoader.OnCompleteListener {
        public C14008m0() {
        }

        public /* synthetic */ C14008m0(TopicRootListFragment topicRootListFragment, RunnableC14003k runnableC14003k) {
            this();
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            if (loaderId == 61473) {
                DataParser.parseObject(TopicRootListFragment.this.getActivity(), result, TopicList.class);
                return;
            }
            if (loaderId == 61474) {
                C41639f.m168617a(TopicRootListFragment.this.getContext(), result, Topic.class);
                TopicOffsetData topicOffsetData = (TopicOffsetData) result.getData();
                List<TopicFolder> folder_list = ((TopicOffsetData) result.getData()).getFolder_list();
                List<Topic> list = topicOffsetData.getList();
                if (list == null) {
                    list = new ArrayList();
                }
                boolean zM53896cb = TopicRootListFragment.this.m53896cb();
                if (zM53896cb && folder_list != null) {
                    for (TopicFolder topicFolder : folder_list) {
                        TopicFolder.LastTopic lastTopic = topicFolder.getLastTopic();
                        if (lastTopic != null && !C26117w.m106852d(lastTopic.getLastUpdateUid(), AccountManager.m97946E().m97969F().getUid()) && topicFolder.getLastUpdateTime() > TopicRootListFragment.this.f47967C) {
                            topicFolder.setUnReadCount(1);
                        }
                    }
                }
                for (Topic topic : list) {
                    topic.setGroup(TopicRootListFragment.this.f48007g);
                    topic.setUserAuth(TopicRootListFragment.this.f48027u);
                    if (zM53896cb && topic.getCreate_time() >= TopicRootListFragment.this.f47967C) {
                        if (!AccountManager.m97946E().m97969F().getUid().equals(topic.getCreaterId() + "")) {
                            topic.setAlreadlyRead(1);
                        }
                    }
                }
                return;
            }
            if (loaderId == 61475) {
                TopicRootListFragment.this.m53851wb(context, result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$n */
    public class C14009n implements C21127j.b {
        public C14009n() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            TopicRootListFragment.this.f48032z.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$n0 */
    public class C14010n0 implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public TopicFolder f48059a;

        public C14010n0() {
        }

        public C14010n0(TopicFolder folder) {
            this.f48059a = folder;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(TopicRootListFragment.this.getActivity(), args);
            dataLoader.setOnCompleteListener(new C14008m0(TopicRootListFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            TopicRootListFragment.this.getLoaderManager().destroyLoader(id2);
            if (id2 != 61473) {
                TopicRootListFragment.this.f48024r.setVisibility(8);
            }
            switch (id2) {
                case 61473:
                    TopicRootListFragment.this.m53878Pa(data);
                    break;
                case 61474:
                    TopicRootListFragment.this.m53880Qa(data);
                    break;
                case 61475:
                    TopicRootListFragment.this.m53882Ra(this.f48059a, data);
                    break;
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$o */
    public class C14011o implements C16694s1.c {
        public C14011o() {
        }

        @Override // com.chaoxing.mobile.live.C16694s1.c
        public void onUpdate() {
            TopicRootListFragment.this.f48032z.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$o0 */
    public final class C14012o0 implements LoaderManager.LoaderCallbacks<TMsg<DynamicDataInfo>> {

        /* renamed from: a */
        public String f48062a;

        /* renamed from: b */
        public Topic f48063b;

        public C14012o0(Topic pTopic1, String id2) {
            this.f48062a = id2;
            this.f48063b = pTopic1;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<DynamicDataInfo>> loader, TMsg<DynamicDataInfo> data) {
            DynamicDataInfo msg;
            Topic topic;
            TopicRootListFragment.this.getLoaderManager().destroyLoader(19);
            if (data.getResult() != 1 || (msg = data.getMsg()) == null) {
                return;
            }
            Topic4Newest topic2 = msg.getTopic();
            if (topic2 != null && ((topic2.getLabel() == null || topic2.getLabel().isEmpty()) && (topic = this.f48063b) != null && topic.getLabel() != null && !this.f48063b.getLabel().isEmpty())) {
                topic2.setLabel(this.f48063b.getLabel());
            }
            TopicRootListFragment.this.m53891Yb(topic2);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<DynamicDataInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 19) {
                return new MsgLoader(TopicRootListFragment.this.getContext(), args, DynamicDataInfo.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<DynamicDataInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$p */
    public class C14013p implements C14108f0.i {
        public C14013p() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: a */
        public void mo53927a() {
            if (TopicRootListFragment.this.f48032z != null) {
                TopicRootListFragment.this.f48032z.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: b */
        public void mo53928b(Topic topic) {
            if (TopicRootListFragment.this.isAdded()) {
                Iterator it = TopicRootListFragment.this.f48028v.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((Topic) it.next()).getId() == topic.getId()) {
                        it.remove();
                        break;
                    }
                }
                Iterator it2 = TopicRootListFragment.this.f48031y.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Topic topic2 = (Topic) it2.next();
                    if (topic2.getId() == topic.getId()) {
                        topic2.setTop(0);
                        break;
                    }
                }
                TopicRootListFragment.this.f48032z.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: c */
        public void mo53929c(String uuid, int status, String errorMsg) {
            if (TopicRootListFragment.this.isAdded()) {
                if (status == 3) {
                    C6518a.m23606k(TopicRootListFragment.this.f47977L, errorMsg).m23623s();
                    return;
                }
                boolean zM53935i = m53935i(TopicRootListFragment.this.f48028v, uuid, status);
                if (zM53935i) {
                    m53935i(TopicRootListFragment.this.f48031y, uuid, status);
                } else {
                    zM53935i = m53935i(TopicRootListFragment.this.f48031y, uuid, status);
                }
                if (zM53935i) {
                    TopicRootListFragment.this.f48032z.notifyDataSetChanged();
                }
            }
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: d */
        public void mo53930d(Topic topic) {
            if (TopicRootListFragment.this.isAdded()) {
                Iterator it = TopicRootListFragment.this.f48028v.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((Topic) it.next()).getId() == topic.getId()) {
                        it.remove();
                        break;
                    }
                }
                Iterator it2 = TopicRootListFragment.this.f48031y.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    } else if (((Topic) it2.next()).getId() == topic.getId()) {
                        it2.remove();
                        break;
                    }
                }
                TopicRootListFragment.this.f48032z.notifyDataSetChanged();
                TopicRootListFragment.this.m53854xb();
            }
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: e */
        public void mo53931e() {
            TopicRootListFragment.this.m53904nb(true);
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: f */
        public void mo53932f(Topic topic) {
            if (TopicRootListFragment.this.isAdded()) {
                TopicRootListFragment.this.f48028v.add(0, topic);
                Iterator it = TopicRootListFragment.this.f48031y.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Topic topic2 = (Topic) it.next();
                    if (topic2.getId() == topic.getId()) {
                        topic2.setTop(1);
                        break;
                    }
                }
                TopicRootListFragment.this.f48032z.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: g */
        public void mo53933g(Topic topic) {
            if (TopicRootListFragment.this.isAdded()) {
                Iterator it = TopicRootListFragment.this.f48028v.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Topic topic2 = (Topic) it.next();
                    if (topic2.getId() == topic.getId()) {
                        topic2.setChoice(topic.getChoice());
                        break;
                    }
                }
                Iterator it2 = TopicRootListFragment.this.f48031y.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Topic topic3 = (Topic) it2.next();
                    if (topic3.getId() == topic.getId()) {
                        topic3.setChoice(topic.getChoice());
                        break;
                    }
                }
                TopicRootListFragment.this.f48032z.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.i
        /* renamed from: h */
        public void mo53934h(Topic topic) {
            boolean z11;
            boolean z12 = true;
            if (TopicRootListFragment.this.f48032z != null) {
                Iterator it = TopicRootListFragment.this.f48031y.iterator();
                while (it.hasNext()) {
                    Topic topic2 = (Topic) it.next();
                    if (topic2.getId() == topic.getId()) {
                        topic2.setTitle(topic.getTitle());
                        topic2.setContent(topic.getContent());
                        topic2.setContent_imgs(topic.getContent_imgs());
                        topic2.setAttachment(topic.getAttachment());
                        topic2.setPhoto(topic.getPhoto());
                        topic2.setLastReply(topic.getLastReply());
                        topic2.setReply_count(topic.getReply_count());
                        z11 = true;
                        break;
                    }
                }
                z11 = false;
            } else {
                z11 = false;
            }
            if (topic.getTop() == 1) {
                for (Topic topic3 : TopicRootListFragment.this.f48028v) {
                    if (topic3.getId() == topic.getId()) {
                        topic3.setTitle(topic.getTitle());
                        topic3.setContent(topic.getContent());
                        topic3.setContent_imgs(topic.getContent_imgs());
                        topic3.setAttachment(topic.getAttachment());
                        topic3.setPhoto(topic.getPhoto());
                        topic3.setLastReply(topic.getLastReply());
                        topic3.setReply_count(topic.getReply_count());
                        break;
                    }
                }
                z12 = z11;
            } else {
                z12 = z11;
            }
            if (topic.getId() > 0) {
                C14183l.m54785a().m54786b();
            }
            if (z12) {
                TopicRootListFragment.this.f48032z.notifyDataSetChanged();
            }
        }

        /* renamed from: i */
        public final boolean m53935i(List<Topic> topicList, String uuid, int status) {
            for (Topic topic : topicList) {
                if (topic.getUuid().equals(uuid) && topic.getIsPraise() != status) {
                    if (topic.getIsPraise() == 0) {
                        topic.setPraise_count(topic.getPraise_count() + 1);
                        topic.addS_praisecount(1);
                    } else {
                        topic.setPraise_count(topic.getPraise_count() - 1);
                        topic.addS_praisecount(-1);
                    }
                    topic.setIsPraise(status);
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$q */
    public class C14014q implements C10889k.b {

        /* renamed from: a */
        public final /* synthetic */ Attachment f48066a;

        /* renamed from: b */
        public final /* synthetic */ Topic f48067b;

        public C14014q(final Attachment val$finalAttachment, final Topic val$topic) {
            this.f48066a = val$finalAttachment;
            this.f48067b = val$topic;
        }

        @Override // com.chaoxing.mobile.common.C10889k.b
        /* renamed from: a */
        public void mo41506a(PopupWindow pw2, String option) throws Resources.NotFoundException {
            pw2.dismiss();
            if (C26117w.m106852d(TopicRootListFragment.this.getString(C8207R.string.forward_copy), option)) {
                if (TopicRootListFragment.this.f47985S) {
                    C17351f.m67369e(TopicRootListFragment.this.f47977L, this.f48066a);
                    return;
                }
                if (this.f48067b.getGroup() == null && TopicRootListFragment.this.f48007g != null) {
                    this.f48067b.setGroup(TopicRootListFragment.this.f48007g);
                }
                if (this.f48067b.getGroup() != null) {
                    C17351f.m67369e(TopicRootListFragment.this.f47977L, C13449m.m51853n(this.f48067b));
                    return;
                }
                return;
            }
            if (C26117w.m106852d(TopicRootListFragment.this.getString(C8207R.string.grouplist_forward), option)) {
                TopicRootListFragment.this.m53799Sb(this.f48066a, this.f48067b);
                return;
            }
            if (C26117w.m106852d(TopicRootListFragment.this.getString(C8207R.string.save_to_cloud), option)) {
                TopicRootListFragment.this.m53779Eb(this.f48066a);
                return;
            }
            if (C26117w.m106852d(TopicRootListFragment.this.getString(C8207R.string.topic_Report), option)) {
                if (TopicRootListFragment.this.f48002c0) {
                    TopicRootListFragment.this.m53777Db("topic", this.f48067b.getId());
                    return;
                } else {
                    C17351f.m67385u(TopicRootListFragment.this.f47977L, this.f48066a);
                    return;
                }
            }
            if (C26117w.m106852d(option, TopicRootListFragment.this.getString(C8207R.string.grouplist_Delete))) {
                TopicRootListFragment.this.m53906qb(this.f48067b);
                return;
            }
            if (C26117w.m106852d(option, TopicRootListFragment.this.getString(C8207R.string.grouplist_Top)) || C26117w.m106852d(option, TopicRootListFragment.this.getString(C8207R.string.grouplist_Unpin))) {
                TopicRootListFragment.this.m53909ub(this.f48067b);
                return;
            }
            if (C26117w.m106852d(option, TopicRootListFragment.this.getString(C8207R.string.grouplist_Move))) {
                TopicRootListFragment.this.m53905ob(this.f48067b);
            } else if (C26117w.m106852d(option, TopicRootListFragment.this.getString(C8207R.string.topiclist_code_Highlight)) || C26117w.m106852d(option, TopicRootListFragment.this.getString(C8207R.string.topiclist_code_Dimmed))) {
                TopicRootListFragment.this.m53907sb(this.f48067b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$r */
    public class C14015r implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f48069a;

        public C14015r(final View val$cover) {
            this.f48069a = val$cover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f48069a.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$s */
    public class C14016s implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f48071a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$s$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(TopicRootListFragment.this.getContext(), message).m23623s();
            }
        }

        public C14016s(final Attachment val$attachment) {
            this.f48071a = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(TopicRootListFragment.this.getContext()).m39680s(TopicRootListFragment.this.getContext(), this.f48071a, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$t */
    public class DialogInterfaceOnClickListenerC14017t implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f48074a;

        public DialogInterfaceOnClickListenerC14017t(final CustomerDialog val$cd) {
            this.f48074a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f48074a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$u */
    public class DialogInterfaceOnClickListenerC14018u implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f48076a;

        public DialogInterfaceOnClickListenerC14018u(final Topic val$topic) {
            this.f48076a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRootListFragment.this.m53864Ga(this.f48076a, "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$v */
    public class DialogInterfaceOnClickListenerC14019v implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f48078a;

        public DialogInterfaceOnClickListenerC14019v(final List val$list) {
            this.f48078a = val$list;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            Topic topicM53860Ca = TopicRootListFragment.this.m53860Ca((TopicHistory) this.f48078a.get(0));
            if (topicM53860Ca == null || topicM53860Ca.getEditorData() == null) {
                return;
            }
            Intent intent = new Intent(TopicRootListFragment.this.getActivity(), (Class<?>) CreateTopicActivityNew.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, TopicRootListFragment.this.f48007g);
            C12265d.m47318b().m47322e("topic", topicM53860Ca);
            bundle.putInt("from", C10883e.f36862j0);
            intent.putExtra("args", bundle);
            TopicRootListFragment.this.startActivityForResult(intent, 65298);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$w */
    public class C14020w implements C14108f0.h {
        public C14020w() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.h
        /* renamed from: a */
        public void mo53936a(Topic topic) {
            TopicRootListFragment.this.f48024r.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.h
        /* renamed from: b */
        public void mo53937b(Topic topic, Result result) {
            if (result.getStatus() == 1) {
                C14108f0.m54197h().m54212g(topic);
                TopicRootListFragment.this.m53858Aa();
            }
            if (TopicRootListFragment.this.getActivity() != null && !TopicRootListFragment.this.getActivity().isFinishing() && TopicRootListFragment.this.isAdded() && !TopicRootListFragment.this.isDetached()) {
                TopicRootListFragment.this.f48024r.setVisibility(8);
                if (result.getStatus() == 0) {
                    C6518a.m23606k(TopicRootListFragment.this.getActivity(), result.getMessage()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$x */
    public class C14021x implements C14108f0.h {
        public C14021x() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.h
        /* renamed from: a */
        public void mo53936a(Topic topic) {
            TopicRootListFragment.this.f48024r.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.h
        /* renamed from: b */
        public void mo53937b(Topic topic, Result result) {
            if (result.getStatus() == 1) {
                if (topic.getTop() == 0) {
                    topic.setTop(1);
                    C14108f0.m54197h().m54205E(topic);
                } else {
                    topic.setTop(0);
                    C14108f0.m54197h().m54209d(topic);
                }
            }
            if (TopicRootListFragment.this.getActivity() != null && !TopicRootListFragment.this.getActivity().isFinishing() && TopicRootListFragment.this.isAdded() && !TopicRootListFragment.this.isDetached()) {
                TopicRootListFragment.this.f48024r.setVisibility(8);
                if (result.getStatus() == 0) {
                    C6518a.m23606k(TopicRootListFragment.this.getActivity(), result.getMessage()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$y */
    public class C14022y implements C14108f0.h {
        public C14022y() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.h
        /* renamed from: a */
        public void mo53936a(Topic topic) {
            TopicRootListFragment.this.f48024r.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.group.branch.C14108f0.h
        /* renamed from: b */
        public void mo53937b(Topic topic, Result result) {
            if (result.getStatus() == 1) {
                if (topic.getChoice() == 0) {
                    topic.setChoice(1);
                    C14108f0.m54197h().m54203C(topic);
                } else {
                    topic.setChoice(0);
                    C14108f0.m54197h().m54203C(topic);
                }
            }
            if (TopicRootListFragment.this.getActivity() != null && !TopicRootListFragment.this.getActivity().isFinishing() && TopicRootListFragment.this.isAdded() && !TopicRootListFragment.this.isDetached()) {
                TopicRootListFragment.this.f48024r.setVisibility(8);
                if (result.getStatus() == 0) {
                    C6518a.m23606k(TopicRootListFragment.this.getActivity(), result.getMessage()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicRootListFragment$z */
    public class DialogInterfaceOnClickListenerC14023z implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f48083a;

        public DialogInterfaceOnClickListenerC14023z(final TopicFolder val$folder) {
            this.f48083a = val$folder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicRootListFragment.this.m53862Fa(this.f48083a, 1);
        }
    }

    /* renamed from: Xa */
    private boolean m53808Xa(Group group) {
        return (group == null || group.getGroupAuth() == null || group.getGroupAuth().getAddDataFolder() != 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: mb */
    public void m53828mb() {
        m53904nb(false);
    }

    /* renamed from: Kb */
    public final void m53870Kb() {
        this.f47993X0 = 0;
        GroupInTopicCache groupInTopicCacheM54557p = this.f47970E.m54557p(AccountManager.m97946E().m97969F().getPuid(), this.f48007g.getId(), this.f47993X0 + "");
        if (groupInTopicCacheM54557p != null) {
            m53913za(groupInTopicCacheM54557p.getCacheContent(), null, true);
        } else {
            C6518a.m23606k(getContext(), "暂无数据").m23623s();
        }
    }

    /* renamed from: Lb */
    public void m53872Lb(CourseGroupClassItem item) {
        if (item == null || !C26117w.m106852d(item.getClassId(), "-1")) {
            Group group = this.f48007g;
            if (group != null && group.getGroupAuth() != null) {
                this.f48007g.getGroupAuth().setShowReplyByClass(C22775j0.m91364c(this.f47977L, AccountManager.m97946E().m97969F().getPuid() + f47947C1, 0));
            }
        } else {
            Group group2 = this.f48007g;
            if (group2 != null && group2.getGroupAuth() != null) {
                this.f48007g.getGroupAuth().setShowReplyByClass(0);
            }
        }
        this.f47972G = item;
        m53903lb();
    }

    /* renamed from: Ua */
    public boolean m53885Ua(Group group) {
        return group != null && group.getDeptId() == 10000;
    }

    /* renamed from: bb */
    public final boolean m53895bb(Group group) {
        return group != null && group.getStatus_join() == 1;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: Ab */
    private List<TopicFolder> m53770Ab(List<TopicFolder> orderList) {
        TreeSet treeSet = new TreeSet(new C13988c0());
        treeSet.addAll(orderList);
        return new ArrayList(treeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Bb */
    public void m53772Bb(Topic topic) {
        if (topic == null) {
            return;
        }
        Iterator<Topic> it = this.f48028v.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().getId() == topic.getId()) {
                it.remove();
                break;
            }
        }
        Iterator<Topic> it2 = this.f48031y.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (it2.next().getId() == topic.getId()) {
                it2.remove();
                break;
            }
        }
        this.f48032z.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cb */
    public void m53774Cb(TopicFolder folder) {
        Iterator<TopicFolder> it = this.f48030x.iterator();
        while (it.hasNext()) {
            TopicFolder next = it.next();
            if (next != null && next.getId() == folder.getId()) {
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Db */
    public void m53777Db(String type, long sourceId) {
        String str;
        Intent intent = new Intent(this.f47977L, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putLong("sourceId", sourceId);
        if (this.f48007g != null) {
            str = "{\"bbsid\":" + this.f48007g.getBbsid() + C37850f.f139769d;
        } else {
            str = "";
        }
        bundle.putString("sourceContent", str);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ib */
    public void m53785Ib() {
        if (this.f48009h) {
            boolean zIsEmpty = this.f47980O.isEmpty();
            List<Topic> list = this.f48012i1;
            if (list != null && list.size() > 0) {
                this.f48016k1.addAll(this.f48012i1);
            }
            List<TopicFolder> list2 = this.f48014j1;
            if (list2 != null && list2.size() > 0) {
                this.f48018l1.addAll(this.f48014j1);
            }
            this.f48016k1 = m53857zb(this.f48016k1);
            this.f48018l1 = m53770Ab(this.f48018l1);
            if (this.f48016k1.isEmpty() && this.f48018l1.isEmpty() && zIsEmpty) {
                this.f48022p.setEnabled(false);
                this.f48022p.setText(getString(C8207R.string.comment_done));
                this.f48022p.setTextColor(-6710887);
            } else {
                int size = this.f48016k1.size() + this.f48018l1.size();
                List<Group> list3 = this.f47980O;
                if (list3 != null && list3.size() > 0) {
                    size += this.f47980O.size();
                }
                this.f48022p.setEnabled(true);
                this.f48022p.setText(getString(C8207R.string.comment_done) + "(" + size + ")");
                this.f48022p.setTextColor(-16737793);
            }
            this.f48022p.setVisibility(0);
        }
    }

    /* renamed from: Ja */
    private List<String> m53787Ja() {
        ArrayList arrayList = new ArrayList();
        Iterator<Topic> it = this.f48031y.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getCreate_puid());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m53792Na() {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f48007g);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(this.f47977L, (Class<?>) CreateChatOrAddMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(C33665n.f128666z, selPersonInfo);
        bundle.putInt("chatCreateFrom", 1);
        intent.putExtras(bundle);
        startActivityForResult(intent, 61416);
    }

    /* renamed from: Rb */
    private void m53797Rb(UserAuth userAuth) {
        this.f48027u = userAuth;
        if (userAuth == null) {
            this.f48027u = new UserAuth();
        }
        if (this.f48027u.getOperationAuth() == null) {
            this.f48027u.setOperationAuth(new OperationAuth());
        }
        if (this.f48027u.getGroupAuth() == null) {
            this.f48027u.setGroupAuth(new GroupAuth());
        }
        if (this.f48027u.getReplyAuth() == null) {
            this.f48027u.setReplyAuth(new ReplyAuth());
        }
        InterfaceC14004k0 interfaceC14004k0 = this.f48008g1;
        if (interfaceC14004k0 != null) {
            interfaceC14004k0.mo53581a(this.f48027u);
        }
    }

    /* renamed from: Ta */
    private void m53801Ta() {
        if (this.f48007g != null) {
            this.f47967C = GroupManager.m53092I(getActivity()).m53115J(getActivity(), AccountManager.m97946E().m97969F().getUid(), this.f48007g.getId());
        }
        if (this.f47967C == 0) {
            this.f47967C = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ub */
    public void m53803Ub() {
        CustomerDialog customerDialog = new CustomerDialog(this.f47977L);
        customerDialog.m24858C(getString(C8207R.string.pcenter_groupsetting_create_group_setting_message));
        customerDialog.m24869N(getString(C8207R.string.pcenter_contents_sure), new DialogInterfaceOnClickListenerC14007m());
        customerDialog.m24864I(getString(C8207R.string.pcenter_contents_cancel), null);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: eb */
    public boolean m53816eb() {
        return !C26117w.m106867s(this.f48007g.getGroupChatId());
    }

    private void initView(View rootView) {
        Group group;
        View viewFindViewById = rootView.findViewById(C8207R.id.viewTitleBar);
        this.f48019m = viewFindViewById;
        if (this.f48009h) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
        Button button = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f48020n = button;
        button.setContentDescription("返回");
        this.f48020n.setOnClickListener(new ViewOnClickListenerC13994f0());
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f48021o = textView;
        Group group2 = this.f48007g;
        if (group2 != null) {
            textView.setText(group2.getName());
        }
        Button button2 = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f48022p = button2;
        button2.setOnClickListener(this);
        m53785Ib();
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) rootView.findViewById(C8207R.id.rv_topic);
        this.f48023q = swipeRecyclerView;
        swipeRecyclerView.setHasFixedSize(true);
        this.f48023q.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f48023q.addOnScrollListener(new C13996g0());
        m53883Sa();
        TopicHeadMeunBar topicHeadMeunBar = new TopicHeadMeunBar(getContext());
        this.f47988V = topicHeadMeunBar;
        topicHeadMeunBar.setOnOperateCallbacks(this.f47999a1);
        if (m53886Va()) {
            this.f48023q.m131410c(this.f47988V);
        } else {
            this.f48023q.m131410c(this.f47988V);
        }
        if (this.f47972G == null) {
            Group group3 = this.f48007g;
            if (group3 == null || group3.getExtendType() != 1) {
                Group group4 = this.f48007g;
                if (group4 == null || group4.getDeptId() != 10000) {
                    Group group5 = this.f48007g;
                    if (group5 == null || group5.getIsShowCircleCloud() != 0) {
                        this.f47988V.m61880i();
                        this.f47998a0 = true;
                    } else {
                        this.f47988V.m61875d();
                        this.f47998a0 = false;
                    }
                } else {
                    this.f47988V.m61875d();
                    this.f47998a0 = false;
                }
            } else {
                this.f47988V.m61875d();
                this.f47998a0 = false;
            }
            Group group6 = this.f48007g;
            if (group6 == null || group6.getIsShowCircleChat() != 0) {
                Group group7 = this.f48007g;
                if ((group7 == null || group7.getDeptId() != 10000) && m53816eb()) {
                    TopicTagsInfo topicTagsInfo = this.f47990W;
                    if ((topicTagsInfo == null || C26117w.m106852d(topicTagsInfo.getUuid(), "-1")) && (group = this.f48007g) != null && group.getIsShowCircleChat() == 1 && this.f48007g.getStatus_join() == 1) {
                        this.f47988V.m61879h();
                        this.f47996Z = true;
                    } else {
                        this.f47988V.m61874c();
                        this.f47996Z = false;
                    }
                } else {
                    this.f47988V.m61874c();
                    this.f47996Z = false;
                }
            } else {
                this.f47988V.m61874c();
                this.f47996Z = false;
            }
            if (this.f47996Z || this.f47998a0) {
                m53892Za(true);
            } else {
                m53892Za(false);
            }
        } else {
            this.f47988V.m61875d();
            this.f47988V.m61874c();
            m53892Za(false);
        }
        TopicRootAdapter topicRootAdapter = new TopicRootAdapter(getActivity(), this.f48028v, this.f48030x, this.f48031y);
        this.f48032z = topicRootAdapter;
        topicRootAdapter.m53721P(this.f47965A);
        this.f48032z.m53711F(this.f48009h);
        this.f48032z.m53717L(this.f48000b0);
        this.f48032z.m53713H(this.f47983Q);
        this.f48032z.m53723R(this.f47997Z0);
        ListFooter listFooter = new ListFooter(getActivity());
        this.f47966B = listFooter;
        listFooter.setOnLoadMoreListener(new C13998h0());
        this.f47966B.setLoadEnable(false);
        this.f48032z.m53737p(this.f47966B);
        this.f48023q.setAdapter(this.f48032z);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.loading_transparent);
        this.f48024r = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f48025s = rootView.findViewById(C8207R.id.reload);
        this.f48026t = (TextView) rootView.findViewById(C8207R.id.tv_prompt_message);
        m53881Qb();
        this.f48026t.setVisibility(8);
    }

    /* renamed from: kb */
    private void m53824kb() {
        if (this.f48001b1 == null) {
            C21127j c21127j = new C21127j(getActivity(), getLoaderManager());
            this.f48001b1 = c21127j;
            c21127j.m83501h(new C14009n());
        }
    }

    /* renamed from: pb */
    public static TopicRootListFragment m53835pb(Bundle args) {
        TopicRootListFragment topicRootListFragment = new TopicRootListFragment();
        topicRootListFragment.setArguments(args);
        return topicRootListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rb */
    public void m53840rb(TopicFolder folder) {
        Intent intent = new Intent(getActivity(), (Class<?>) TopicCreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCreate", false);
        bundle.putInt("from", 61217);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f48007g);
        bundle.putParcelable("courseGroupClassInfo", this.f47972G);
        bundle.putBoolean("isResFolder", false);
        bundle.putParcelable("folder", folder);
        intent.putExtras(bundle);
        startActivityForResult(intent, f47954p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: vb */
    public void m53849vb() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", null);
        bundle.putParcelable("group", this.f48007g);
        if (m53885Ua(this.f48007g)) {
            C12265d.m47318b().m47322e("topicList", this.f48031y);
            bundle.putParcelable("courseGroupClassInfo", this.f47972G);
        } else {
            bundle.putString("batchEditTitle", getString(C8207R.string.folder_management));
            bundle.putInt(BatchEditTopicFolderActivity.f49156Z, 3);
        }
        BatchEditTopicFolderActivity.m55035B6(getActivity(), bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xb */
    public void m53854xb() {
        if (this.f47966B.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f48023q.getLayoutManager();
            if ((this.f48023q.getAdapter().getItemCount() - this.f48032z.m53738s().size()) - this.f48023q.getHeaderCount() > linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                this.f47966B.setLoadEnable(true);
                this.f47966B.m107019e();
                this.f48032z.m53715J(true);
            } else {
                this.f48032z.m53715J(false);
                this.f47966B.setLoadEnable(false);
            }
            this.f48032z.notifyDataSetChanged();
        }
    }

    /* renamed from: zb */
    private List<Topic> m53857zb(List<Topic> orderList) {
        TreeSet treeSet = new TreeSet(new C13986b0());
        treeSet.addAll(orderList);
        return new ArrayList(treeSet);
    }

    /* renamed from: Aa */
    public final void m53858Aa() {
        if (!this.f48030x.isEmpty() || !this.f48031y.isEmpty()) {
            this.f48026t.setVisibility(8);
        } else {
            m53881Qb();
            this.f48026t.setVisibility(0);
        }
    }

    /* renamed from: Ba */
    public final TopicFolder m53859Ba() {
        int iM54473m = C14150l.m54459n(this.f47977L).m54473m(this.f48007g.getId(), this.f48007g.getBbsid());
        if (iM54473m <= 0) {
            return null;
        }
        TopicFolder topicFolder = new TopicFolder();
        topicFolder.setId(-1);
        topicFolder.setCount(iM54473m);
        topicFolder.setName(getString(C8207R.string.comment_draftbox));
        return topicFolder;
    }

    /* renamed from: Ca */
    public final Topic m53860Ca(TopicHistory topicHistory) {
        List<TopicTagsInfo> list;
        Topic topic = new Topic();
        topic.setUuid(topicHistory.getUuid());
        topic.setBbsid(topicHistory.getGroupId());
        topic.setTitle(topicHistory.getTitle());
        Group group = new Group();
        group.setId(topicHistory.getGroupId());
        group.setBbsid(topicHistory.getGroupBBSId());
        topic.setGroup(group);
        topic.setCreate_puid(AccountManager.m97946E().m97969F().getPuid());
        if (!TextUtils.isEmpty(AccountManager.m97946E().m97969F().getUid())) {
            topic.setCreaterId(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
        }
        topic.setPhoto(AccountManager.m97946E().m97969F().getPic());
        topic.setCreate_time(topicHistory.getCreateTime());
        topic.setUpdate_time(topicHistory.getUpdateTime());
        topic.setContent(topicHistory.getContent());
        topic.setCreaterName(AccountManager.m97946E().m97969F().getName());
        if (topicHistory.getIsRtf() == 1) {
            EditorData editorData = new EditorData();
            editorData.setId(topicHistory.getUuid());
            editorData.setContent(topicHistory.getRtfContent());
            editorData.setTitle(topicHistory.getTitle());
            editorData.setNoteContent(topicHistory.getNoteContent());
            topic.setEditorData(editorData);
        }
        String attachments = topicHistory.getAttachments();
        ArrayList<Attachment> arrayListM156011c = !TextUtils.isEmpty(attachments) ? C37914j.m156011c(attachments) : null;
        if (!TextUtils.isEmpty(topicHistory.getNoteContent())) {
            ContentItems contentItems = new ContentItems(this.f47977L);
            contentItems.setContentText(topicHistory.getNoteContent());
            ArrayList<NoteImage> allNoteImages = contentItems.getAllNoteImages();
            if (allNoteImages != null && !allNoteImages.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (NoteImage noteImage : allNoteImages) {
                    TopicImage topicImage = new TopicImage();
                    topicImage.setLocalPath(noteImage.getLocalPath());
                    topicImage.setImgUrl(noteImage.getImgUrl());
                    topicImage.setHeight(noteImage.getHeight());
                    topicImage.setWidth(noteImage.getWidth());
                    topicImage.setCode(noteImage.getCode());
                    topicImage.setPosition(noteImage.getPosition());
                    topicImage.setLitimg(noteImage.getLitimg());
                    topicImage.setLitWidth(noteImage.getLitWidth());
                    topicImage.setLitHeight(noteImage.getLitHeight());
                    topicImage.setUploadOriginal(noteImage.isUploadOriginal());
                    arrayList.add(topicImage);
                }
                topic.setContent_imgs(arrayList);
            }
        }
        topic.setTags(topicHistory.getTags());
        topic.setAttachment(arrayListM156011c);
        topic.setAlreadlyRead(0);
        String label_list = topicHistory.getLabel_list();
        if (!TextUtils.isEmpty(label_list) && (list = (List) C41243d.m166798a().m107936s(label_list, new C13992e0().m2969g())) != null && !list.isEmpty()) {
            topic.setLabel(list);
        }
        return topic;
    }

    /* renamed from: Ea */
    public final void m53861Ea(Topic topTopic) {
        Iterator<Topic> it = this.f48031y.iterator();
        while (it.hasNext()) {
            Topic next = it.next();
            if (topTopic.getId() == next.getId()) {
                next.setAlreadlyRead(0);
                return;
            }
        }
    }

    /* renamed from: Fa */
    public void m53862Fa(TopicFolder folder, int type) {
        if (folder == null) {
            return;
        }
        getLoaderManager().destroyLoader(61475);
        String strM86876T3 = C21883s.m86876T3(this.f48007g.getId(), this.f48007g.getBbsid(), folder.getId() + "", folder.getFolder_uuid(), type);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86876T3);
        getLoaderManager().initLoader(61475, bundle, new C14010n0(folder));
    }

    /* renamed from: Gb */
    public final void m53865Gb(List<AdMapBanner> bannerList) {
        if (this.f48013j == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.f48015k.clear();
        for (AdMapBanner adMapBanner : bannerList) {
            if (adMapBanner != null && !C26117w.m106867s(adMapBanner.getAppUrl())) {
                arrayList.add(adMapBanner.getAppUrl());
                this.f48015k.add(adMapBanner.getCoverUrl());
            }
        }
        this.f48013j.setIndicatorWidth(18.0f);
        int width = (int) ((C6515e.m23596a(requireActivity()).getWidth() - C6514d.m23592a(getContext(), (arrayList.size() * 23) - 5)) / 2.0f);
        BannerView bannerView = this.f48013j;
        bannerView.m88925y(width - bannerView.getPaddingEnd(), 8);
        this.f48013j.m88909A(arrayList);
    }

    /* renamed from: Hb */
    public void m53866Hb(boolean bannerViewVis) {
        this.f48011i = bannerViewVis;
    }

    /* renamed from: Jb */
    public final void m53868Jb(String context, Result result_c, boolean isLocalData) {
        TopicList topicList;
        Group group;
        if (isLocalData) {
            Result result = (Result) C41243d.m166798a().m107936s(context, new C13991e().m2969g());
            topicList = result != null ? (TopicList) result.getData() : null;
        } else {
            topicList = (TopicList) result_c.getData();
            if (!TextUtils.isEmpty(result_c.getRawData()) && (group = this.f48007g) != null) {
                this.f47969D.m54506y(group.getId(), this.f48007g.getId(), 1, AccountManager.m97946E().m97969F().getPuid(), result_c.getRawData());
            }
        }
        m53797Rb(topicList.getUserAuth());
        List<Topic> list = topicList.getList();
        if (list != null) {
            for (Topic topic : list) {
                topic.setGroup(this.f48007g);
                topic.setUserAuth(this.f48027u);
                if (topic.getCreate_time() >= this.f47967C && !C26117w.m106852d(topic.getCreate_puid(), AccountManager.m97946E().m97969F().getPuid())) {
                    if (!AccountManager.m97946E().m97969F().getUid().equals(topic.getCreaterId() + "")) {
                        topic.setAlreadlyRead(1);
                    }
                }
            }
            this.f48029w.clear();
            this.f48029w.addAll(list);
        }
        if (isLocalData) {
            m53870Kb();
        } else {
            m53904nb(true);
        }
    }

    /* renamed from: Ka */
    public ArrayList<Topic> m53869Ka() {
        return this.f48031y;
    }

    /* renamed from: Ma */
    public UserAuth m53873Ma() {
        return this.f48027u;
    }

    /* renamed from: Mb */
    public void m53874Mb(InterfaceC14004k0 onAuthChangedListener) {
        this.f48008g1 = onAuthChangedListener;
    }

    /* renamed from: Nb */
    public void m53875Nb(InterfaceC14006l0 onTopicListListener) {
        this.f48010h1 = onTopicListListener;
    }

    /* renamed from: Oa */
    public final void m53876Oa() {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateTopicActivityNew.class);
        Bundle bundle = new Bundle();
        TopicTagsInfo topicTagsInfo = this.f47990W;
        if (topicTagsInfo != null) {
            bundle.putParcelable("createTopicLable", topicTagsInfo);
        }
        if (!C26117w.m106867s(this.f47968C0)) {
            bundle.putInt("topicType", 15);
            bundle.putString(TopicSubListFragment.f55034H2, this.f47968C0);
        }
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f48007g);
        bundle.putParcelable("courseGroupClassInfo", this.f47972G);
        if (this.f47983Q != null) {
            C12265d.m47318b().m47322e(CreateTopicActivityNew.f51319j1, this.f47983Q);
        }
        bundle.putParcelable(CreateTopicActivityNew.f51322m1, this.f47981P);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65298);
    }

    /* renamed from: Ob */
    public void m53877Ob(boolean showJoinView) {
        this.f47994Y = showJoinView;
    }

    /* renamed from: Pb */
    public final void m53879Pb(Topic topic) {
        for (Topic topic2 : this.f48028v) {
            if (topic2.getId() == topic.getId()) {
                topic2.setAlreadlyRead(0);
                return;
            }
        }
    }

    /* renamed from: Qb */
    public final void m53881Qb() {
        if (this.f48007g == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f47951m1, "setTvPromptMessageText");
        if (m53887Wa()) {
            C6784m.m24777m(this.f48026t, "暂无加精话题");
            return;
        }
        if (!m53895bb(this.f48007g) || !m53911ya(this.f48007g)) {
            this.f48026t.setText("没有话题");
            return;
        }
        String string = getString(C8207R.string.topiclist_nothing);
        String string2 = getString(C8207R.string.topiclist_nothing_wirte);
        int iIndexOf = string.indexOf(string2);
        if (iIndexOf == -1) {
            this.f48026t.setText(string);
            return;
        }
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new C13985b(), iIndexOf, string2.length() + iIndexOf, 33);
        this.f48026t.setText(spannableString);
        this.f48026t.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: Sa */
    public final void m53883Sa() {
        Group group;
        if (!this.f48011i || (group = this.f48007g) == null) {
            return;
        }
        List<AdMapBanner> bannerList = group.getBannerList();
        if (bannerList == null || bannerList.size() == 0) {
            C6335d.m22919d().m23008u().mo22911w(f47951m1, "setAdViewBannerVisibility bannerList isEmpty");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f47951m1, "initAdBannerView..");
        if (this.f48013j == null) {
            this.f48013j = new BannerView(getContext());
            int iM23592a = (int) C6514d.m23592a(getContext(), 15.0f);
            this.f48013j.setPadding(iM23592a, iM23592a, iM23592a, 0);
        }
        this.f48013j.setAspectRatio(2.875f);
        this.f48013j.setIndicatorNormalColor("#66FFFFFF");
        this.f48013j.setIndicatorSelectedColor("#FFFFFFFF");
        this.f48013j.setIndicatorSelectedWidth(18.0f);
        this.f48013j.setIndicatorHeight(4.0f);
        this.f48013j.setIndicatorMargin(5.0f);
        this.f48013j.setImageLoader(new C22331e());
        this.f48013j.setAutoPlay(true);
        BannerView bannerView = this.f48013j;
        bannerView.setCornerRadius((int) C6514d.m23592a(bannerView.getContext(), 4.0f));
        this.f48013j.setCallback(this.f47982P0);
        ViewGroup viewGroup = (ViewGroup) this.f48013j.getParent();
        if (viewGroup != null) {
            C6335d.m22919d().m23008u().mo22909i(f47951m1, "initAdBannerView parent != null");
            viewGroup.removeView(this.f48013j);
        }
        this.f48023q.m131410c(this.f48013j);
        m53865Gb(bannerList);
    }

    /* renamed from: Tb */
    public final void m53884Tb(final TopicFolder folder, String msg) {
        if (folder == null) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.setTitle(C25727R.string.prompt);
        customerDialog.m24858C(msg);
        customerDialog.m24867L(C8207R.string.course_teacher_student_delete, new DialogInterfaceOnClickListenerC14023z(folder)).m24862G(C8207R.string.cancel, null);
        customerDialog.show();
    }

    /* renamed from: Va */
    public final boolean m53886Va() {
        TopicTagsInfo topicTagsInfo = this.f47990W;
        return topicTagsInfo != null && TextUtils.equals(topicTagsInfo.getUuid(), "-1");
    }

    /* renamed from: Wa */
    public final boolean m53887Wa() {
        TopicTagsInfo topicTagsInfo = this.f47990W;
        return topicTagsInfo != null && C26117w.m106852d("choice-topic", topicTagsInfo.getUuid());
    }

    /* renamed from: Wb */
    public final void m53888Wb() {
        CustomerDialog customerDialog = this.f47984R;
        if (customerDialog != null && customerDialog.isShowing()) {
            this.f47984R.dismiss();
        }
        List<TopicHistory> listM54474o = C14150l.m54459n(this.f47977L).m54474o(AccountManager.m97946E().m97969F().getUid(), this.f48007g.getId(), this.f48007g.getBbsid());
        if (listM54474o == null || listM54474o.isEmpty()) {
            return;
        }
        CustomerDialog customerDialog2 = new CustomerDialog(this.f47977L);
        this.f47984R = customerDialog2;
        customerDialog2.m24858C(getString(C8207R.string.topic_list_edit_dialog_message));
        this.f47984R.m24864I(getString(C8207R.string.topic_list_edit_dialog_negative), null).m24869N(getString(C8207R.string.topic_list_edit_dialog_positive), new DialogInterfaceOnClickListenerC14019v(listM54474o));
        this.f47984R.show();
        m53893Zb(listM54474o);
    }

    /* renamed from: Ya */
    public final boolean m53890Ya() {
        UserAuth userAuth = this.f48027u;
        return (userAuth == null || userAuth.getGroupAuth() == null || this.f48027u.getGroupAuth().getAddMem() != 1) ? false : true;
    }

    /* renamed from: Yb */
    public final void m53891Yb(Topic topic) {
        if (topic == null) {
            return;
        }
        Group group = this.f48007g;
        if (group != null) {
            topic.setGroup(group);
        }
        for (int i11 = 0; i11 < this.f48028v.size(); i11++) {
            Topic topic2 = this.f48028v.get(i11);
            if (topic2.getId() == topic.getId()) {
                this.f48028v.remove(i11);
                topic.setAlreadlyRead(topic2.getAlreadlyRead());
                this.f48028v.add(i11, topic);
                this.f48032z.notifyDataSetChanged();
                return;
            }
        }
        for (int i12 = 0; i12 < this.f48031y.size(); i12++) {
            Topic topic3 = this.f48031y.get(i12);
            if (topic3.getId() == topic.getId()) {
                this.f48031y.remove(i12);
                topic.setAlreadlyRead(topic3.getAlreadlyRead());
                this.f48031y.add(i12, topic);
                this.f48032z.notifyDataSetChanged();
                return;
            }
        }
    }

    /* renamed from: Za */
    public final void m53892Za(boolean show) {
        TopicRootAdapter topicRootAdapter = this.f48032z;
        if (topicRootAdapter != null) {
            topicRootAdapter.m53716K(show);
        }
    }

    /* renamed from: Zb */
    public final void m53893Zb(List<TopicHistory> list) {
        f47946B1.execute(new RunnableC13990d0(list));
    }

    /* renamed from: cb */
    public boolean m53896cb() {
        Group group = this.f48007g;
        return group != null && group.getStatus_join() == 1;
    }

    /* renamed from: db */
    public final boolean m53897db() {
        List<TopicTagsInfo> circleLabel;
        Group group = this.f48007g;
        return (group == null || (circleLabel = group.getCircleLabel()) == null || circleLabel.isEmpty()) ? false : true;
    }

    /* renamed from: hb */
    public boolean m53899hb() {
        return ((LinearLayoutManager) this.f48023q.getLayoutManager()).findFirstVisibleItemPosition() == 0;
    }

    /* renamed from: ib */
    public final boolean m53900ib() {
        return this.f48007g.getHasRecs() > 0 || m53808Xa(this.f48007g);
    }

    @Override // com.chaoxing.mobile.group.branch.MainTopicBaseFragment
    /* renamed from: j9 */
    public void mo53338j9() {
        if (this.f47990W != null) {
            C6335d.m22919d().mo22907e("TagName", this.f47990W.getName() + "");
        }
        this.f48017l.postDelayed(new RunnableC14003k(), 50L);
    }

    /* renamed from: lb */
    public void m53903lb() {
        if (!NetworkUtils.isNetworkAvailable(this.f47977L)) {
            GroupInTopicCache groupInTopicCacheM54502p = this.f47969D.m54502p(AccountManager.m97946E().m97969F().getPuid(), this.f48007g.getId());
            if (groupInTopicCacheM54502p != null) {
                m53868Jb(groupInTopicCacheM54502p.getCacheContent(), null, true);
                return;
            }
            return;
        }
        if (isAdded()) {
            if (!C26117w.m106867s(this.f47968C0)) {
                m53904nb(true);
                return;
            }
            getLoaderManager().destroyLoader(61473);
            String strM56036i = C14531c.m56036i(this.f47972G, 1);
            Group group = this.f48007g;
            if (group != null && group.getGroupAuth() != null && this.f48007g.getGroupAuth().getAddMem() == 1 && this.f48007g.getGroupAuth().getAddManager() == 0) {
                strM56036i = C14531c.m56034g(this.f47972G, this.f47983Q);
            }
            String str = strM56036i;
            TopicTagsInfo topicTagsInfo = this.f47990W;
            String strM87343yc = (topicTagsInfo == null || TextUtils.isEmpty(topicTagsInfo.getUuid()) || TextUtils.equals(this.f47990W.getUuid(), "-1")) ? C21883s.m87343yc(this.f48007g.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), "", 720, 0, 0, str, "0") : C21883s.m87313wc(AccountManager.m97946E().m97969F().getPuid(), this.f47990W.getUuid(), this.f48007g.getBbsid(), 720, 0, str);
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", strM87343yc);
            if (this.f47976K) {
                this.f48024r.setVisibility(8);
            } else {
                this.f48024r.setVisibility(0);
            }
            this.f48025s.setVisibility(8);
            getLoaderManager().initLoader(61473, bundle, new C14010n0());
        }
    }

    /* renamed from: nb */
    public void m53904nb(boolean reload) {
        this.f47971F = reload;
        if (reload) {
            this.f47973H = "";
            this.f47993X0 = 0;
        }
        getLoaderManager().destroyLoader(61474);
        String strM56036i = C14531c.m56036i(this.f47972G, 1);
        Group group = this.f48007g;
        if (group != null && group.getGroupAuth() != null && this.f48007g.getGroupAuth().getAddMem() == 1 && this.f48007g.getGroupAuth().getAddManager() == 0) {
            strM56036i = C14531c.m56034g(this.f47972G, this.f47983Q);
        }
        String str = strM56036i;
        TopicTagsInfo topicTagsInfo = this.f47990W;
        String strM86679F8 = (topicTagsInfo == null || TextUtils.isEmpty(topicTagsInfo.getUuid())) ? !C26117w.m106867s(this.f47968C0) ? C21883s.m86679F8(this.f48007g.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), "", 720, this.f47973H, 20, "0", str, this.f47968C0, 15) : C21883s.m86653Dc(this.f48007g.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), "", 720, this.f47973H, 20, "0", str, "0", this.f47995Y0.getOrders(), 0) : !TextUtils.equals(this.f47990W.getUuid(), "-1") ? C21883s.m86638Cc(AccountManager.m97946E().m97969F().getPuid(), this.f47990W.getUuid(), this.f48007g.getBbsid(), 720, this.f47995Y0.getOrders(), this.f47973H, 20, "", str) : C21883s.m86653Dc(this.f48007g.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), "", 720, this.f47973H, 20, "0", str, "0", this.f47995Y0.getOrders(), 0);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86679F8);
        if (C26117w.m106867s(this.f47973H)) {
            if (this.f47976K) {
                this.f48024r.setVisibility(8);
            } else {
                this.f48024r.setVisibility(0);
            }
        }
        this.f48025s.setVisibility(8);
        getLoaderManager().initLoader(61474, bundle, new C14010n0());
    }

    /* renamed from: ob */
    public final void m53905ob(Topic topic) {
        this.f48006f1 = topic;
        Intent intent = new Intent(getActivity(), (Class<?>) TopicFolderListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("topic", topic);
        bundle.putParcelable("courseGroupClassInfo", this.f47972G);
        bundle.putParcelable("group", this.f48007g);
        bundle.putParcelable("mfolder", null);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    @Subscribe
    public void refreshGroupInfoChatView(C40740c type) {
        if (type != null) {
            if (type.f148391a == 0 || C39327a.f143039q) {
                TopicHeadMeunBar topicHeadMeunBar = this.f47988V;
                if (topicHeadMeunBar != null) {
                    topicHeadMeunBar.m61874c();
                    this.f47996Z = false;
                    m53892Za(false);
                    return;
                }
                return;
            }
            this.f47992X = type.f148392b;
            if (this.f47988V != null) {
                TopicTagsInfo topicTagsInfo = this.f47990W;
                if (topicTagsInfo == null || C26117w.m106852d(topicTagsInfo.getUuid(), "-1")) {
                    this.f47988V.m61879h();
                    this.f47996Z = true;
                } else {
                    this.f47988V.m61874c();
                    this.f47996Z = false;
                }
                m53892Za(true);
            }
        }
    }

    @Subscribe
    public void refreshGroupInfoLabelView(C40741d type) {
        Group group = this.f48007g;
        if (group != null && group.getExtendType() == 1) {
            this.f47988V.m61875d();
            m53892Za(false);
            return;
        }
        if (type.f148393a == 0) {
            TopicHeadMeunBar topicHeadMeunBar = this.f47988V;
            if (topicHeadMeunBar != null) {
                topicHeadMeunBar.m61875d();
                m53892Za(false);
                return;
            }
            return;
        }
        TopicHeadMeunBar topicHeadMeunBar2 = this.f47988V;
        if (topicHeadMeunBar2 != null) {
            topicHeadMeunBar2.m61880i();
            m53892Za(true);
        }
    }

    @Subscribe
    public void refreshGroupInfoShowUnit(C40742e type) {
        this.f48007g.setIsShowCompanyValue(type.f148394a);
        ArrayList<Topic> arrayList = this.f48031y;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<Topic> it = this.f48031y.iterator();
            while (it.hasNext()) {
                it.next().setGroup(this.f48007g);
            }
        }
        TopicRootAdapter topicRootAdapter = this.f48032z;
        if (topicRootAdapter != null) {
            topicRootAdapter.notifyDataSetChanged();
        }
    }

    @Subscribe
    public void refreshGroupMangerFlag(C40743f groupMangerFlag) {
        if (groupMangerFlag != null) {
            this.f48007g = groupMangerFlag.f148395a;
        }
        ArrayList<Topic> arrayList = this.f48031y;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<Topic> it = this.f48031y.iterator();
            while (it.hasNext()) {
                it.next().setGroup(this.f48007g);
            }
        }
        TopicRootAdapter topicRootAdapter = this.f48032z;
        if (topicRootAdapter != null) {
            topicRootAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: tb */
    public final void m53908tb(Topic topic) {
        Group group;
        Group group2 = this.f48007g;
        if (group2 != null && group2.getOnlyMgrShareTopic() == 1 && this.f48007g.getGroupAuth() != null && this.f48007g.getGroupAuth().getAddMem() != 1) {
            C6518a.m23606k(getContext(), "本小组只允许管理员转发").m23623s();
            return;
        }
        if (topic.getGroup() == null && (group = this.f48007g) != null) {
            topic.setGroup(group);
        }
        if (topic.getGroup() == null) {
            return;
        }
        C35164d.m139659i(0);
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51853n(topic));
        C13449m.m51830T(getActivity(), sourceData, 300);
    }

    /* renamed from: ya */
    public final boolean m53911ya(Group group) {
        UserAuth userAuth = this.f48027u;
        return (userAuth == null || userAuth.getOperationAuth() == null || this.f48027u.getOperationAuth().getAdd() != 1) ? false : true;
    }

    /* renamed from: yb */
    public void m53912yb(Group pGroup) {
        if (pGroup != null) {
            this.f48007g = pGroup;
            ArrayList<Topic> arrayList = this.f48031y;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<Topic> it = this.f48031y.iterator();
                while (it.hasNext()) {
                    it.next().setGroup(pGroup);
                }
            }
            TopicRootAdapter topicRootAdapter = this.f48032z;
            if (topicRootAdapter != null) {
                topicRootAdapter.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: za */
    public final void m53913za(String strjson, Result result_c, boolean isLocalData) {
        List<TopicFolder> folder_list;
        List<Topic> list;
        TopicOffsetData2 topicOffsetData2;
        Group group;
        TopicFolder topicFolderM53859Ba;
        Group group2;
        this.f48023q.stopScroll();
        GroupManager.m53092I(getActivity()).m53154s(this.f48007g.getId());
        TopicOffsetData topicOffsetData = null;
        if (isLocalData) {
            Result result = (Result) C41243d.m166798a().m107936s(strjson, new C13993f().m2969g());
            if (result == null) {
                return;
            }
            topicOffsetData2 = (TopicOffsetData2) result.getData();
            m53797Rb(topicOffsetData2.getUserAuth());
            folder_list = topicOffsetData2.getFolder_list();
            this.f47974I = topicOffsetData2.getLastPage();
            list = topicOffsetData2.getList();
            if (list != null) {
                for (Topic topic : list) {
                    topic.setGroup(this.f48007g);
                    topic.setUserAuth(this.f48027u);
                    topic.addDataTrackToAttachemt();
                }
            }
        } else {
            TopicOffsetData topicOffsetData3 = (TopicOffsetData) result_c.getData();
            if (!TextUtils.isEmpty(result_c.getRawData()) && (group = this.f48007g) != null) {
                this.f47970E.m54561y(group.getId(), this.f48007g.getId(), this.f47993X0, AccountManager.m97946E().m97969F().getPuid(), result_c.getRawData());
            }
            m53797Rb(topicOffsetData3.getUserAuth());
            folder_list = topicOffsetData3.getFolder_list();
            this.f47974I = topicOffsetData3.getLastPage();
            list = topicOffsetData3.getList();
            if (list != null) {
                Iterator<Topic> it = list.iterator();
                while (it.hasNext()) {
                    it.next().addDataTrackToAttachemt();
                }
            }
            topicOffsetData = topicOffsetData3;
            topicOffsetData2 = null;
        }
        if (folder_list != null && C26117w.m106867s(this.f47968C0)) {
            this.f48030x.clear();
            if (!this.f48009h && (topicFolderM53859Ba = m53859Ba()) != null && (((group2 = this.f48007g) != null && group2.getExtendType() == 1) || m53886Va() || !m53897db())) {
                this.f48030x.add(topicFolderM53859Ba);
            }
            Group group3 = this.f48007g;
            if ((group3 != null && group3.getExtendType() == 1) || m53886Va() || !m53897db()) {
                this.f48030x.addAll(folder_list);
            }
        }
        ArrayList<TopicFolder> arrayList = this.f48030x;
        if (!(arrayList == null || arrayList.isEmpty()) || this.f47996Z || this.f47998a0) {
            m53892Za(true);
        } else {
            m53892Za(false);
        }
        if (this.f48029w != null) {
            this.f48028v.clear();
            this.f48028v.addAll(this.f48029w);
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        if (C26117w.m106867s(this.f47973H)) {
            this.f48031y.clear();
        }
        GroupManager.m53092I(getActivity()).m53151q0(getActivity(), this.f48007g.getId(), System.currentTimeMillis());
        this.f48031y.addAll(list);
        m53910wa(list);
        this.f47993X0++;
        if (isLocalData) {
            this.f47973H = topicOffsetData2.getLastValue();
        } else {
            this.f47973H = topicOffsetData.getLastValue();
        }
        this.f48032z.notifyDataSetChanged();
        m53858Aa();
        m53824kb();
        if (this.f48028v.isEmpty() && this.f48030x.isEmpty() && this.f48031y.isEmpty()) {
            this.f48026t.setVisibility(0);
        } else {
            this.f48026t.setVisibility(8);
        }
        if (this.f48030x.isEmpty() && this.f48031y.isEmpty()) {
            this.f47966B.m107015a();
            return;
        }
        if (this.f47974I != 1) {
            this.f47966B.setLoadEnable(true);
            this.f47966B.m107021g();
            return;
        }
        ArrayList<Topic> arrayList2 = this.f48031y;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            this.f47966B.m107015a();
            return;
        }
        this.f47966B.setLoadEnable(true);
        this.f47966B.m107019e();
        this.f48017l.postDelayed(new RunnableC13995g(), 30L);
    }

    /* renamed from: Da */
    private void m53776Da() {
        C14123t.a aVarM54272d = C14123t.m54263b().m54272d();
        if (aVarM54272d != null) {
            ArrayList arrayList = new ArrayList();
            Group group = this.f48007g;
            if (group != null) {
                arrayList.add(group);
                this.f47987U.m29014c(this.f48007g);
            }
            List<Group> list = this.f47980O;
            if (list != null && list.size() > 0) {
                aVarM54272d.mo34963b(this.f47980O, this.f48016k1, this.f48018l1, arrayList);
            } else {
                aVarM54272d.mo34963b(null, this.f48016k1, this.f48018l1, arrayList);
            }
        }
        getActivity().setResult(-1);
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Eb */
    public void m53779Eb(final Attachment attachment) {
        C10365p.m39541a(getContext(), new C14016s(attachment));
    }

    /* renamed from: Ha */
    private void m53783Ha(List<String> menus, Attachment attachment) {
        int attachmentType = attachment.getAttachmentType();
        if (!C39327a.f143039q) {
            if (attachmentType == 29 || attachmentType == 18 || attachmentType == 38 || attachmentType == 26) {
                menus.add(getString(C8207R.string.save_to_cloud));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sb */
    public void m53799Sb(Attachment attachment, Topic topic) {
        Group group;
        if (topic.getGroup() == null && (group = this.f48007g) != null) {
            topic.setGroup(group);
        }
        if (topic.getGroup() == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(1);
        sourceData.setTopic(topic);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C13449m.m51820J(getActivity(), 1, sourceData, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Vb */
    public boolean m53805Vb(View mItemView, View contentCover, View attachmentCover, final Topic topic, Attachment attachment) {
        OperationAuth operationAuth;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        if (AccountManager.m97946E().m98012c0()) {
            return false;
        }
        if (topic.getUserAuth() != null) {
            operationAuth = topic.getUserAuth().getOperationAuth();
        } else {
            operationAuth = null;
        }
        if (operationAuth == null) {
            operationAuth = new OperationAuth();
        }
        if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), topic.getCreaterId() + "") && operationAuth.getDelete() != 1 && operationAuth.getDelTopicFromFolder() != 1) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (operationAuth.getTopSet() == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (operationAuth.getAddTopicToFolder() == 1 && !topic.isActiveTopic()) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (operationAuth.getAddTopicToFolder() == 1 && !topic.isActiveTopic()) {
            z14 = true;
        } else {
            z14 = false;
        }
        boolean zM53819gb = m53819gb(topic);
        ArrayList arrayList = new ArrayList();
        if (attachment == null) {
            this.f47985S = false;
            arrayList.add(getString(C8207R.string.forward_copy));
            if (z12) {
                if (topic.getTop() == 1) {
                    arrayList.add(getString(C8207R.string.grouplist_Unpin));
                } else {
                    arrayList.add(getString(C8207R.string.grouplist_Top));
                }
            }
            if (z13) {
                arrayList.add(getString(C8207R.string.grouplist_Move));
            }
            if (z14) {
                if (topic.getChoice() == 1) {
                    arrayList.add(getString(C8207R.string.topiclist_code_Dimmed));
                } else {
                    arrayList.add(getString(C8207R.string.topiclist_code_Highlight));
                }
            }
            if (z11) {
                arrayList.add(getString(C8207R.string.grouplist_Delete));
            }
            if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), topic.getCreaterId() + "")) {
                arrayList.add(getString(C8207R.string.topic_Report));
                this.f48002c0 = true;
            }
        } else {
            this.f47985S = true;
            arrayList.add(getString(C8207R.string.forward_copy));
            m53783Ha(arrayList, attachment);
            arrayList.add(getString(C8207R.string.grouplist_forward));
            if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), topic.getCreaterId() + "") && C17351f.m67366b(attachment)) {
                arrayList.add(getString(C8207R.string.topic_Report));
                this.f48002c0 = false;
            }
            contentCover = attachmentCover;
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        if (attachment == null) {
            if (zM53819gb) {
                attachment = topic.getAttachment().get(0);
            } else if (topic.getGroup() != null) {
                attachment = C13449m.m51853n(topic);
            }
        }
        C10889k c10889k = new C10889k();
        c10889k.m41503c(getActivity(), arrayList, new C14014q(attachment, topic));
        PopupWindow popupWindowM41502b = c10889k.m41502b();
        this.f47975J = popupWindowM41502b;
        popupWindowM41502b.setOnDismissListener(new C14015r(contentCover));
        contentCover.setVisibility(0);
        c10889k.m41505e(getActivity(), mItemView);
        return true;
    }

    /* renamed from: gb */
    private boolean m53819gb(Topic topic) {
        boolean z11;
        boolean z12;
        boolean zM106865q = C26117w.m106865q(topic.getTitle());
        boolean zM106865q2 = C26117w.m106865q(topic.getContent());
        if (topic.getContent_imgs() != null && !topic.getContent_imgs().isEmpty()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (topic.getAttachment() != null && !topic.getAttachment().isEmpty()) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (zM106865q && zM106865q2 && z11 && !z12) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wb */
    public void m53851wb(Context context, Result result) {
        Context applicationContext = context.getApplicationContext();
        try {
            SimpleData simpleData = (SimpleData) C41243d.m166798a().m107935r(result.getRawData(), SimpleData.class);
            if (simpleData != null) {
                if (simpleData.getResult() == 1) {
                    result.setStatus(1);
                    result.setMessage(simpleData.getMsg());
                } else if (simpleData.getResult() == -1) {
                    result.setStatus(-1);
                    result.setMessage(simpleData.getErrorMsg());
                } else {
                    result.setStatus(0);
                    result.setMessage(simpleData.getErrorMsg());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xa */
    public void m53853xa(String puid, boolean remove) {
        ValidateFriendActivity.m100023s5(getActivity(), 4065, puid, remove);
    }

    /* renamed from: Fb */
    public void m53863Fb() {
        SwipeRecyclerView swipeRecyclerView;
        if (isAdded() && (swipeRecyclerView = this.f48023q) != null) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) swipeRecyclerView.getLayoutManager();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (linearLayoutManager.findFirstVisibleItemPosition() != 0) {
                if (iFindLastVisibleItemPosition > 10) {
                    this.f48023q.scrollToPosition(10);
                }
                this.f48023q.smoothScrollToPosition(0);
            }
        }
    }

    /* renamed from: Ga */
    public final void m53864Ga(Topic topic, String reason) {
        C14108f0.m54197h().m54211f(getActivity(), this.f48007g, topic, reason, new C14020w());
    }

    /* renamed from: Ia */
    public final String m53867Ia(Topic topic) {
        if (!m53890Ya()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        ArrayList<CourseGroupClassItem> arrayList = this.f47983Q;
        if (arrayList != null && arrayList.size() != 0) {
            String tags = topic.getTags();
            if (C26117w.m106867s(tags)) {
                return "";
            }
            if (tags.contains(C14531c.a.f50189c)) {
                return "全部班级";
            }
            String[] strArrSplit = tags.split(",");
            if (strArrSplit.length == 0) {
                return sb2.toString();
            }
            for (String str : strArrSplit) {
                Iterator<CourseGroupClassItem> it = this.f47983Q.iterator();
                while (true) {
                    if (it.hasNext()) {
                        CourseGroupClassItem next = it.next();
                        if (str.contains(next.getClassId())) {
                            sb2.append(next.getbName());
                            sb2.append("、");
                            break;
                        }
                    }
                }
            }
            if (sb2.length() - 1 < 0) {
                return sb2.toString();
            }
            return sb2.substring(0, sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* renamed from: La */
    public final void m53871La(Topic pTopic, String topic_id, String uuid, String bbsid) {
        if (C26117w.m106867s(topic_id) || !isAdded()) {
            return;
        }
        getLoaderManager().destroyLoader(19);
        String strM86923W8 = C21883s.m86923W8(uuid, topic_id, 200, bbsid);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86923W8);
        getLoaderManager().initLoader(19, bundle, new C14012o0(pTopic, topic_id));
    }

    /* renamed from: Pa */
    public final void m53878Pa(Result result) {
        InterfaceC14006l0 interfaceC14006l0;
        if (result.getStatus() == 1) {
            m53868Jb("", result, false);
            if (this.f48007g.getStatus_join() != 1 && !this.f47994Y) {
                GroupErrorData groupErrorData = new GroupErrorData();
                groupErrorData.setErrorMsg("此小组需要加入后才能查看哦");
                ErrorMsgBean errorMsgBean = new ErrorMsgBean();
                errorMsgBean.setErrorCode(-2);
                groupErrorData.setMsg(errorMsgBean);
                InterfaceC14006l0 interfaceC14006l02 = this.f48010h1;
                if (interfaceC14006l02 != null) {
                    interfaceC14006l02.mo53580a(groupErrorData);
                    return;
                }
                return;
            }
            return;
        }
        GroupErrorData groupErrorData2 = (GroupErrorData) C41243d.m166798a().m107935r(result.getRawData(), GroupErrorData.class);
        if (this.f48007g.getStatus_join() != 1 && (interfaceC14006l0 = this.f48010h1) != null) {
            interfaceC14006l0.mo53580a(groupErrorData2);
        }
        this.f48025s.setVisibility(0);
        this.f48024r.setVisibility(8);
        this.f48025s.setOnClickListener(new ViewOnClickListenerC13987c());
    }

    /* renamed from: Qa */
    public final void m53880Qa(Result result) {
        if (result.getStatus() == 1) {
            m53913za("", result, false);
            return;
        }
        if (C26117w.m106867s(this.f47973H)) {
            this.f48025s.setVisibility(0);
            this.f48025s.setOnClickListener(new ViewOnClickListenerC13989d());
            this.f48024r.setVisibility(8);
        } else {
            this.f47966B.m107021g();
        }
        if (!C26117w.m106867s(result.getMessage())) {
            C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
        }
    }

    /* renamed from: Ra */
    public final void m53882Ra(TopicFolder folder, Result result) {
        if (result.getStatus() == 1) {
            Iterator<TopicFolder> it = this.f48030x.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (folder.getId() == it.next().getId()) {
                    it.remove();
                    this.f48032z.notifyDataSetChanged();
                    break;
                }
            }
            C14152n.m54511k(getActivity(), AccountManager.m97946E().m97969F().getUid()).m54520r(folder.getId() + "");
            m53858Aa();
            C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
            return;
        }
        if (result.getStatus() == 0) {
            C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
        } else if (result.getStatus() == -1) {
            m53884Tb(folder, result.getMessage());
        }
    }

    /* renamed from: Xb */
    public final void m53889Xb() {
        TopicFolder topicFolderM53859Ba = m53859Ba();
        ArrayList<TopicFolder> arrayList = this.f48030x;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i11 = 0;
            while (true) {
                if (i11 < this.f48030x.size()) {
                    if (this.f48030x.get(i11).getId() == -1) {
                        break;
                    } else {
                        i11++;
                    }
                } else {
                    i11 = -1;
                    break;
                }
            }
            if (i11 < 0) {
                if (topicFolderM53859Ba != null) {
                    this.f48030x.add(0, topicFolderM53859Ba);
                    this.f48032z.notifyDataSetChanged();
                    return;
                }
                return;
            }
            if (topicFolderM53859Ba == null) {
                this.f48030x.remove(i11);
                this.f48032z.notifyDataSetChanged();
                return;
            }
            this.f48030x.remove(i11);
            Group group = this.f48007g;
            if ((group != null && group.getExtendType() == 1) || m53886Va() || !m53897db()) {
                this.f48030x.add(i11, topicFolderM53859Ba);
            }
            this.f48032z.notifyDataSetChanged();
            return;
        }
        if (this.f48030x == null) {
            this.f48030x = new ArrayList<>();
        }
        if (topicFolderM53859Ba != null) {
            Group group2 = this.f48007g;
            if ((group2 != null && group2.getExtendType() == 1) || m53886Va() || !m53897db()) {
                this.f48030x.add(topicFolderM53859Ba);
            }
            this.f48032z.notifyDataSetChanged();
        }
    }

    /* renamed from: ab */
    public final void m53894ab(String chatid) {
        if (!TextUtils.isEmpty(chatid)) {
            C40496a.m164887c().mo31222a(new C14005l(chatid)).mo31205b(new C14001j());
        }
    }

    /* renamed from: fb */
    public final boolean m53898fb(Attachment attachment) {
        AttChatCourse att_chat_course;
        if (attachment.getAttachmentType() == 15 && (att_chat_course = attachment.getAtt_chat_course()) != null && att_chat_course.getType() == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: j8 */
    public void m53901j8(String userPuId) {
        Intent intentM101054a = C24702w.m101054a(getContext(), userPuId);
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getArguments().getParcelable("clazzData");
        if (chatCourseInfo != null) {
            intentM101054a.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM101054a.putExtra("clazzData", chatCourseInfo);
        }
        startActivityForResult(intentM101054a, 65027);
    }

    /* renamed from: jb */
    public final void m53902jb(TopicFolder folder) {
        if (folder.getId() == -1) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f48007g);
            C8107h.m31050e(this, TopicDraftListFragment.class, bundle, 4068);
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) TopicListInFolderActivity.class);
        Bundle bundle2 = new Bundle();
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getArguments().getParcelable("clazzData");
        if (chatCourseInfo != null) {
            bundle2.putInt(C10883e.f36845b, C10883e.f36854f0);
            bundle2.putParcelable("clazzData", chatCourseInfo);
        }
        bundle2.putBoolean("group_choiceModel", this.f48009h);
        bundle2.putParcelable(CreateTopicActivityNew.f51311b1, this.f48007g);
        bundle2.putParcelable("folder", folder);
        bundle2.putParcelable("courseGroupClassInfo", this.f47972G);
        if (this.f47983Q != null) {
            C12265d.m47318b().m47322e(CreateTopicActivityNew.f51319j1, this.f47983Q);
        }
        bundle2.putParcelable(CreateTopicActivityNew.f51322m1, this.f47981P);
        bundle2.putLong("groupUndateTime", this.f47967C);
        bundle2.putParcelableArrayList("folderlist", this.f48030x);
        if (this.f48009h) {
            if (this.f47980O == null) {
                this.f47980O = new ArrayList();
            }
            if (this.f48012i1 == null) {
                this.f48012i1 = new ArrayList();
            }
            if (this.f48016k1 == null) {
                this.f48016k1 = new ArrayList();
            }
            if (this.f48018l1 == null) {
                this.f48018l1 = new ArrayList();
            }
            bundle2.putParcelableArrayList("fixedGroupList", (ArrayList) this.f47980O);
            bundle2.putParcelableArrayList("selectTopicList", (ArrayList) this.f48012i1);
            bundle2.putParcelableArrayList("selectTopicFolderList", (ArrayList) this.f48014j1);
            bundle2.putParcelableArrayList("currentTopicList", (ArrayList) this.f48016k1);
            bundle2.putParcelableArrayList("currentFolderList", (ArrayList) this.f48018l1);
        }
        intent.putExtras(bundle2);
        startActivityForResult(intent, 4068);
        folder.setUnReadCount(0);
        this.f48032z.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        EventBus.getDefault().register(this);
        if (this.f48009h) {
            return;
        }
        m53888Wb();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        Bundle extras;
        ArrayList parcelableArrayList;
        TopicFolder topicFolder;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 4065 && requestCode != 65027) {
            if (requestCode == 4066) {
                if (resultCode == -1 && data != null) {
                    Bundle extras2 = data.getExtras();
                    if (((Topic) extras2.getParcelable("needFulsh")) != null) {
                        m53772Bb(this.f48006f1);
                    }
                    ArrayList parcelableArrayList2 = extras2.getParcelableArrayList("folderList");
                    if (parcelableArrayList2 != null && parcelableArrayList2.size() > this.f48030x.size()) {
                        this.f48030x.clear();
                        this.f48030x.addAll(parcelableArrayList2);
                        this.f48032z.notifyDataSetChanged();
                        return;
                    }
                    return;
                }
                return;
            }
            if (requestCode == 4067) {
                if (resultCode == -1 && data != null && data.getIntExtra("folderType", 0) == 1 && (topicFolder = (TopicFolder) data.getParcelableExtra("topicFolder")) != null) {
                    Iterator<TopicFolder> it = this.f48030x.iterator();
                    while (it.hasNext()) {
                        TopicFolder next = it.next();
                        if (next.getId() == topicFolder.getId()) {
                            next.setName(topicFolder.getName());
                            this.f48032z.notifyDataSetChanged();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (requestCode == 4068) {
                if (resultCode == -1) {
                    getActivity().setResult(-1);
                    getActivity().finish();
                    return;
                }
                if (resultCode == 1 && data != null) {
                    Bundle extras3 = data.getExtras();
                    if (extras3 != null) {
                        ArrayList parcelableArrayList3 = extras3.getParcelableArrayList("selectTopicList");
                        ArrayList parcelableArrayList4 = extras3.getParcelableArrayList("selectTopicFolderList");
                        if (parcelableArrayList3 != null && parcelableArrayList3.size() > 0) {
                            List<Topic> list = this.f48012i1;
                            if (list != null && list.size() > 0) {
                                this.f48012i1.clear();
                            }
                            for (int i11 = 0; i11 < parcelableArrayList3.size(); i11++) {
                                long id2 = ((Topic) parcelableArrayList3.get(i11)).getId();
                                List<Topic> list2 = this.f48016k1;
                                if (list2 != null && list2.size() > 0) {
                                    for (int i12 = 0; i12 < this.f48016k1.size(); i12++) {
                                        if (this.f48016k1.get(i12).getId() != id2) {
                                            this.f48012i1.add((Topic) parcelableArrayList3.get(i11));
                                        }
                                    }
                                } else {
                                    this.f48012i1.add((Topic) parcelableArrayList3.get(i11));
                                }
                            }
                        } else {
                            this.f48012i1.clear();
                        }
                        if (parcelableArrayList4 != null && parcelableArrayList4.size() > 0) {
                            List<TopicFolder> list3 = this.f48014j1;
                            if (list3 != null && list3.size() > 0) {
                                this.f48014j1.clear();
                            }
                            for (int i13 = 0; i13 < parcelableArrayList4.size(); i13++) {
                                int id3 = ((TopicFolder) parcelableArrayList4.get(i13)).getId();
                                List<TopicFolder> list4 = this.f48018l1;
                                if (list4 != null && list4.size() > 0) {
                                    for (int i14 = 0; i14 < this.f48018l1.size(); i14++) {
                                        if (this.f48018l1.get(i14).getId() != id3) {
                                            this.f48014j1.add((TopicFolder) parcelableArrayList4.get(i13));
                                        }
                                    }
                                } else {
                                    this.f48014j1.add((TopicFolder) parcelableArrayList4.get(i13));
                                }
                            }
                        } else {
                            this.f48014j1.clear();
                        }
                        m53785Ib();
                        return;
                    }
                    return;
                }
                if (resultCode == 3) {
                    m53889Xb();
                    return;
                } else {
                    if (data != null && (extras = data.getExtras()) != null && (parcelableArrayList = extras.getParcelableArrayList("needFulsh")) != null && !parcelableArrayList.isEmpty()) {
                        m53903lb();
                        return;
                    }
                    return;
                }
            }
            if (requestCode == 65298) {
                if (data != null && data.getLongExtra("TopicId", 0L) > 0) {
                    m53903lb();
                }
                if (resultCode == 0) {
                    m53889Xb();
                    return;
                }
                return;
            }
            if (requestCode == 61416) {
                if (resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("data")) != null) {
                    String string = bundleExtra.getString("groupChatId");
                    if (!C26117w.m106865q(string)) {
                        this.f48007g.setGroupChatId(string);
                        return;
                    }
                    return;
                }
                return;
            }
            if (requestCode == 4072 && resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("reasonName");
                Topic topic = this.f48005e1;
                if (topic != null) {
                    m53864Ga(topic, stringExtra);
                    return;
                }
                return;
            }
            return;
        }
        if (resultCode == -1) {
            this.f48032z.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f47977L = activity;
        this.f47965A = new C16694s1(getActivity(), this.f48003c1);
        this.f47969D = C14151m.m54488n(activity);
        this.f47970E = C14154p.m54542n(activity);
        C14536h.m56046t().m56047A(this.f47991W0);
        C14108f0.m54197h().m54201A(this.f48004d1);
        C14536h.m56046t().m56065z(this.f47989V0);
        this.f47986T = C7678b.m29038g();
        this.f47987U = C7677a.m29013g();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager.getBackStackEntryCount() > 0) {
            fragmentManager.popBackStack();
            return false;
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        if (this.f48009h) {
            List<Topic> list = this.f48012i1;
            if (list != null && list.size() > 0) {
                for (int i11 = 0; i11 < this.f48012i1.size(); i11++) {
                    if (!this.f48016k1.contains(this.f48012i1.get(i11))) {
                        this.f48016k1.add(this.f48012i1.get(i11));
                    }
                }
            }
            List<TopicFolder> list2 = this.f48014j1;
            if (list2 != null && list2.size() > 0) {
                for (int i12 = 0; i12 < this.f48014j1.size(); i12++) {
                    if (!this.f48018l1.contains(this.f48014j1.get(i12))) {
                        this.f48018l1.add(this.f48014j1.get(i12));
                    }
                }
            }
            List<TopicFolder> list3 = this.f48018l1;
            if (list3 != null && list3.size() > 0) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i13 = 0; i13 < this.f48018l1.size(); i13++) {
                    arrayList.add(this.f48007g);
                }
                this.f47987U.m29014c(this.f48007g);
                bundle.putParcelableArrayList("selectGroup", arrayList);
            }
            bundle.putParcelableArrayList("selectTopicList", (ArrayList) this.f48016k1);
            bundle.putParcelableArrayList("selectTopicFolderList", (ArrayList) this.f48018l1);
            intent.putExtras(bundle);
            getActivity().setResult(1, intent);
        }
        getActivity().finish();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View pView) {
        NBSActionInstrumentation.onClickEventEnter(pView);
        if (pView.getId() == C8207R.id.btnRight) {
            this.f48016k1 = m53857zb(this.f48016k1);
            this.f48018l1 = m53770Ab(this.f48018l1);
            List<Topic> list = this.f48016k1;
            if (list != null && list.size() > 0) {
                Collections.reverse(this.f48016k1);
            }
            m53776Da();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Group group;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        C6335d.m22919d().m23008u().mo22909i(f47951m1, "onCreateView");
        Bundle arguments = getArguments();
        Group group2 = (Group) arguments.getParcelable("group");
        this.f48007g = group2;
        if (group2 != null && group2.getGroupAuth() != null) {
            int showReplyByClass = this.f48007g.getGroupAuth().getShowReplyByClass();
            C22775j0.m91369h(this.f47977L, AccountManager.m97946E().m97969F().getPuid() + f47947C1, showReplyByClass);
        }
        this.f48009h = arguments.getBoolean("group_choiceModel", false);
        this.f47976K = arguments.getBoolean(f47945A1);
        this.f48000b0 = arguments.getBoolean(f47948D1);
        this.f47972G = (CourseGroupClassItem) arguments.getParcelable("courseGroupClassInfo");
        this.f47981P = (ChapterDiscuss) arguments.getParcelable(CreateTopicActivityNew.f51322m1);
        this.f47990W = (TopicTagsInfo) arguments.getParcelable("topicTagsInfo");
        Object objM47321d = C12265d.m47318b().m47321d(CreateTopicActivityNew.f51319j1);
        if (objM47321d != null) {
            this.f47983Q = (ArrayList) objM47321d;
            C12265d.m47318b().m47320c(CreateTopicActivityNew.f51319j1);
        }
        this.f47968C0 = arguments.getString(TopicSubListFragment.f55034H2);
        CourseGroupClassItem courseGroupClassItem = this.f47972G;
        if (courseGroupClassItem != null && C26117w.m106852d(courseGroupClassItem.getClassId(), "-1") && (group = this.f48007g) != null && group.getGroupAuth() != null) {
            this.f48007g.getGroupAuth().setShowReplyByClass(0);
        }
        if (this.f48009h) {
            ArrayList parcelableArrayList = arguments.getParcelableArrayList("fixedGroupList");
            this.f47980O = parcelableArrayList;
            if (parcelableArrayList == null) {
                this.f47980O = new ArrayList();
            }
            ArrayList parcelableArrayList2 = arguments.getParcelableArrayList("fixedTopicList");
            ArrayList parcelableArrayList3 = arguments.getParcelableArrayList("fixedTopicFolderList");
            if (parcelableArrayList2 != null && parcelableArrayList2.size() > 0) {
                this.f47978M.clear();
                this.f47978M.addAll(parcelableArrayList2);
                this.f48016k1.addAll(this.f47978M);
            }
            if (parcelableArrayList3 != null && parcelableArrayList3.size() > 0) {
                this.f47979N.clear();
                this.f47979N.addAll(parcelableArrayList3);
                this.f48018l1.addAll(this.f47979N);
            }
        }
        Group group3 = this.f48007g;
        if (group3 != null && group3.getDeptId() < 9000) {
            C20740h.m82046l().m82053g(getActivity(), this.f48007g);
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topic_list2, container, false);
        initView(viewInflate);
        m53801Ta();
        if (this.f48009h) {
            m53904nb(true);
        } else {
            Group group4 = this.f48007g;
            if (group4 != null && group4.getExtendType() == 1) {
                m53903lb();
            }
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C14108f0.m54197h().m54226y(this.f48004d1);
        this.f47965A.m64790p();
        C14536h.m56046t().m56049C(this.f47991W0);
        C14536h.m56046t().m56048B(this.f47989V0);
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.chaoxing.mobile.group.branch.MainTopicBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f47973H = "";
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f47965A.m64791q();
    }

    @Subscribe
    public void onRefreshData(C40753p event) throws Throwable {
        Attachment attachment;
        AttMission att_mission;
        if (isAdded()) {
            if (event.m165598a().equals("all")) {
                this.f47973H = "";
                long jM53115J = GroupManager.m53092I(getActivity()).m53115J(getActivity(), AccountManager.m97946E().m97969F().getUid(), this.f48007g.getId());
                this.f47967C = jM53115J;
                if (jM53115J == 0) {
                    this.f47967C = System.currentTimeMillis();
                }
                if (this.f47990W != null) {
                    if (TextUtils.equals(event.m165599b(), this.f47990W.getUuid()) || (!C26117w.m106852d(event.m165599b(), "-1") && C26117w.m106852d(this.f47990W.getUuid(), "-1"))) {
                        m53903lb();
                        return;
                    }
                    return;
                }
                m53903lb();
                return;
            }
            if (event.m165598a().equals(C40753p.f148409h)) {
                this.f47995Y0.setOrders(event.m165602e());
                m53904nb(true);
                return;
            }
            List<Topic> list = this.f48028v;
            if (list != null && !list.isEmpty()) {
                for (Topic topic : this.f48028v) {
                    if (topic.isActiveTopic() && (attachment = topic.getAttachment().get(0)) != null && (att_mission = attachment.getAtt_mission()) != null && !C26117w.m106867s(att_mission.getAid()) && att_mission.getAid().equals(event.m165598a())) {
                        topic.setAlreadlyRead(0);
                        this.f48032z.notifyDataSetChanged();
                        return;
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f47965A.m64792r();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe
    public void onTopicOpend(C15935u2 shareTopicOpenEvent) {
        boolean zM61564b = shareTopicOpenEvent.m61564b();
        Topic topicM61563a = shareTopicOpenEvent.m61563a();
        if (zM61564b) {
            this.f48017l.postDelayed(new RunnableC13984a0(topicM61563a), 350L);
        } else {
            m53891Yb(topicM61563a);
        }
    }

    /* renamed from: qb */
    public final void m53906qb(final Topic topic) throws Resources.NotFoundException {
        String string;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (this.f48007g.getGroupAuth().getShowDelReason() == 1) {
            if (!TextUtils.equals(puid, topic.getCreate_puid() + "")) {
                this.f48005e1 = (Topic) C22765e0.m91329a(topic);
                Bundle bundle = new Bundle();
                bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f48007g);
                bundle.putBoolean("choiceModel", true);
                C8107h.m31050e(this, TopicDeleteCauseFragment.class, bundle, 4072);
                return;
            }
        }
        Group group = this.f48007g;
        if (group != null && group.getGroupAuth() != null && this.f48007g.getGroupAuth().getAddMem() == 1) {
            string = getResources().getString(C8207R.string.comment__delete_message3);
        } else {
            string = getResources().getString(C8207R.string.common_delete_remind);
        }
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(string);
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14017t(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC14018u(topic));
        customerDialog.show();
    }

    /* renamed from: sb */
    public final void m53907sb(Topic topic) {
        C14108f0.m54197h().m54202B(getActivity(), topic, new C14022y());
    }

    /* renamed from: ub */
    public final void m53909ub(Topic topic) {
        C14108f0.m54197h().m54204D(getActivity(), topic, new C14021x());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updatePage(C40753p event) {
        if (isAdded()) {
            if (event.m165598a().equals(C40753p.f148408g)) {
                m53904nb(true);
            } else if (event.m165598a().equals("Topic_Draft")) {
                m53889Xb();
            }
        }
    }

    /* renamed from: wa */
    public final void m53910wa(final List<Topic> topicList) {
        Iterator<Topic> it = topicList.iterator();
        while (it.hasNext()) {
            this.f47965A.m64782h(it.next().getAttachment());
        }
    }
}
