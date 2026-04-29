package com.chaoxing.mobile.chat.p217ui;

import af.C0139f;
import am.C0164d;
import am.InterfaceC0162b;
import am.InterfaceC0166f;
import android.app.NotificationManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import bf.C2961n;
import cg.C3189b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CircleProgressBar;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.MessageSpecies;
import com.chaoxing.mobile.chat.bean.ChatMessageBody;
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.chaoxing.mobile.chat.bean.DeviceInfo;
import com.chaoxing.mobile.chat.bean.MessageSearchResult;
import com.chaoxing.mobile.chat.bean.SearchResultLabel;
import com.chaoxing.mobile.chat.manager.C8683a;
import com.chaoxing.mobile.chat.manager.C8692b2;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8719g2;
import com.chaoxing.mobile.chat.manager.C8739k2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.ConversationAdapter;
import com.chaoxing.mobile.chat.util.C10019i;
import com.chaoxing.mobile.chat.viewmodel.MessageSearchViewModel;
import com.chaoxing.mobile.chat.widget.ConversationNotificationHeaderView;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.p229ui.ExamListFragment;
import com.chaoxing.mobile.fanya.p229ui.HomeworkListActivity;
import com.chaoxing.mobile.fanya.p229ui.HomeworkListFragment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ShareToChatActivity;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.ReplyMeAndMyReplyFragment;
import com.chaoxing.mobile.group.p230ui.AtMeActivity;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.group.p230ui.CommentValidateMsgActivity;
import com.chaoxing.mobile.group.p230ui.CommentValudateMsgFragment;
import com.chaoxing.mobile.group.p230ui.GroupMessageActivity;
import com.chaoxing.mobile.group.p230ui.ReplyMeAndMyReplyActivity;
import com.chaoxing.mobile.login.p231ui.InvitationCodeActivity;
import com.chaoxing.mobile.login.p231ui.InvitationCodeFragment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.mobileoa.approval.ApprovalFragment;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.notify.C19064d;
import com.chaoxing.mobile.notify.C19073m;
import com.chaoxing.mobile.notify.InterfaceC19019a;
import com.chaoxing.mobile.notify.InterfaceC19020b;
import com.chaoxing.mobile.notify.IssuingArray;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.ExtendParam;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.notify.bean.NoticeOperInfo;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.p239ui.MoveNoticeFolderActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListFragment;
import com.chaoxing.mobile.notify.persistence.C19075a;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.C21247q;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.util.C22761c0;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.reminder.activity.RemindBoxActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.manager.C24190i;
import com.chaoxing.study.contacts.p267ui.ContactsFragment;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26103i;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.FragmentTabHost;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeListView;
import com.fanzhou.widget.SwipeListView2;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.MobclickAgent;
import de.C32518b;
import de.C32535s;
import hk.C33655d;
import hk.C33659h;
import hk.C33660i;
import hk.C33668q;
import ie.C33960f;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import p045b9.InterfaceC2922e;
import p045b9.InterfaceC2923f;
import p047bk.C2986a;
import p065ce.C3185a;
import p1063wv.C41240a;
import p514df.C32558k;
import p514df.C32561l0;
import p514df.C32563m0;
import p514df.C32564n;
import p514df.C32566o;
import p514df.C32577t0;
import p514df.C32582w;
import p658ik.C33982d;
import p688jk.C35157c;
import p693js.C35189c;
import p740le.C37442g;
import p899qv.C39327a;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p995up.C40551a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import tj.C40308b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationListFragment extends BaseFragment implements View.OnClickListener, ConversationAdapter.InterfaceC9209c, FragmentTabHost.InterfaceC26127c, C16970h.a, InterfaceC0166f {

    /* renamed from: A1 */
    public static final int f31164A1 = 30;

    /* renamed from: B1 */
    public static final String f31165B1 = "from";

    /* renamed from: C1 */
    public static final int f31166C1 = 1;

    /* renamed from: D1 */
    public static final int f31167D1 = 65299;

    /* renamed from: E1 */
    public static final int f31168E1 = 58;

    /* renamed from: F1 */
    public static final String f31169F1 = "sp_key_displayed_notification_tip";

    /* renamed from: m1 */
    public static final String f31170m1 = "ConversationListFragment";

    /* renamed from: n1 */
    public static final int f31171n1 = 79;

    /* renamed from: o1 */
    public static final int f31172o1 = 3;

    /* renamed from: p1 */
    public static final int f31173p1 = 4;

    /* renamed from: q1 */
    public static final int f31174q1 = 20;

    /* renamed from: r1 */
    public static int f31175r1 = 2;

    /* renamed from: s1 */
    public static final int f31176s1 = 20;

    /* renamed from: t1 */
    public static final int f31177t1 = 22;

    /* renamed from: x1 */
    public static final int f31181x1 = 1;

    /* renamed from: y1 */
    public static final int f31182y1 = 2;

    /* renamed from: A */
    public SearchBar f31184A;

    /* renamed from: B */
    public List<ConversationInfo> f31185B;

    /* renamed from: C */
    public List<ConversationInfo> f31186C;

    /* renamed from: C0 */
    public MessageSearchViewModel f31187C0;

    /* renamed from: D */
    public List<ConversationInfo> f31188D;

    /* renamed from: E */
    public List<ConversationInfo> f31189E;

    /* renamed from: F */
    public C35189c f31190F;

    /* renamed from: G */
    public C8768q1 f31191G;

    /* renamed from: H */
    public C8814z2 f31192H;

    /* renamed from: I */
    public ConversationFolderManager f31193I;

    /* renamed from: N */
    public int f31198N;

    /* renamed from: O */
    public Handler f31199O;

    /* renamed from: T */
    public View f31205T;

    /* renamed from: U */
    public ConversationInfo f31206U;

    /* renamed from: W */
    public InterfaceC0162b f31209W;

    /* renamed from: W0 */
    public InterfaceC40497b<List<ConversationInfo>> f31210W0;

    /* renamed from: Y */
    public FragmentActivity f31213Y;

    /* renamed from: Y0 */
    public int f31214Y0;

    /* renamed from: Z */
    public C24183b f31215Z;

    /* renamed from: Z0 */
    public boolean f31216Z0;

    /* renamed from: a1 */
    public boolean f31218a1;

    /* renamed from: b0 */
    public View f31219b0;

    /* renamed from: b1 */
    public boolean f31220b1;

    /* renamed from: c0 */
    public ViewGroup f31221c0;

    /* renamed from: c1 */
    public int f31222c1;

    /* renamed from: d1 */
    public int f31223d1;

    /* renamed from: e */
    public SwipeListView2 f31224e;

    /* renamed from: f */
    public TextView f31226f;

    /* renamed from: g */
    public ActionView f31228g;

    /* renamed from: g1 */
    public ConversationNotificationHeaderView f31229g1;

    /* renamed from: h */
    public ActionView f31230h;

    /* renamed from: i */
    public ActionView f31232i;

    /* renamed from: j */
    public ViewGroup f31234j;

    /* renamed from: k */
    public TextView f31236k;

    /* renamed from: l */
    public TextView f31238l;

    /* renamed from: m */
    public CircleProgressBar f31240m;

    /* renamed from: n */
    public ConversationAdapter f31241n;

    /* renamed from: o */
    public LoaderManager f31242o;

    /* renamed from: p */
    public View f31243p;

    /* renamed from: q */
    public View f31244q;

    /* renamed from: r */
    public TextView f31245r;

    /* renamed from: s */
    public CToolbar f31246s;

    /* renamed from: t */
    public ImageView f31247t;

    /* renamed from: u */
    public String f31248u;

    /* renamed from: v */
    public C33659h f31249v;

    /* renamed from: w */
    public C33655d f31250w;

    /* renamed from: x */
    public C33660i f31251x;

    /* renamed from: y */
    public C19073m f31252y;

    /* renamed from: z */
    public NoticeViewModel f31253z;

    /* renamed from: u1 */
    public static Executor f31178u1 = C10881c.m41482b(3, 3, 6);

    /* renamed from: v1 */
    public static Executor f31179v1 = C10881c.m41487g();

    /* renamed from: w1 */
    public static Executor f31180w1 = C10881c.m41488h(16);

    /* renamed from: z1 */
    public static boolean f31183z1 = false;

    /* renamed from: J */
    public List<ContactPersonInfo> f31194J = Collections.synchronizedList(new ArrayList());

    /* renamed from: K */
    public List<ContactPersonInfo> f31195K = Collections.synchronizedList(new ArrayList());

    /* renamed from: L */
    public List<ConversationInfo> f31196L = Collections.synchronizedList(new ArrayList());

    /* renamed from: M */
    public List<ConversationInfo> f31197M = Collections.synchronizedList(new ArrayList());

    /* renamed from: P */
    public boolean f31200P = false;

    /* renamed from: Q */
    public boolean f31202Q = false;

    /* renamed from: R */
    public boolean f31203R = false;

    /* renamed from: S */
    public long f31204S = 0;

    /* renamed from: V */
    public boolean f31207V = true;

    /* renamed from: X */
    public boolean f31211X = false;

    /* renamed from: a0 */
    public boolean f31217a0 = false;

    /* renamed from: P0 */
    public List<Parcelable> f31201P0 = Collections.synchronizedList(new ArrayList());

    /* renamed from: V0 */
    public List<MessageSearchResult> f31208V0 = Collections.synchronizedList(new ArrayList());

    /* renamed from: X0 */
    public Observer<Boolean> f31212X0 = new C9314k();

    /* renamed from: e1 */
    public List<ConversationInfo> f31225e1 = Collections.synchronizedList(new ArrayList());

    /* renamed from: f1 */
    public boolean f31227f1 = false;

    /* renamed from: h1 */
    public Comparator<MessageSearchResult> f31231h1 = new C9322n();

    /* renamed from: i1 */
    public CToolbar.InterfaceC8173c f31233i1 = new C9336u();

    /* renamed from: j1 */
    public ConversationAdapter.InterfaceC9213g f31235j1 = new C9306h0();

    /* renamed from: k1 */
    public ConversationAdapter.InterfaceC9211e f31237k1 = new C9339v0();

    /* renamed from: l1 */
    public InterfaceC24057a f31239l1 = new C9304g1();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$a */
    public class DialogInterfaceOnClickListenerC9284a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f31254a;

        public DialogInterfaceOnClickListenerC9284a(final CustomerDialog val$cd) {
            this.f31254a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f31254a.dismiss();
            ConversationListFragment conversationListFragment = ConversationListFragment.this;
            conversationListFragment.m36011Ca(conversationListFragment.f31225e1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$a0 */
    public class C9285a0 implements InterfaceC24110v {
        public C9285a0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ConversationListFragment.this.f31191G.m33848T();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$a1 */
    public class C9286a1 extends Thread {
        final /* synthetic */ NoticeInfo val$noticeInfo;

        public C9286a1(final NoticeInfo val$noticeInfo) {
            this.val$noticeInfo = val$noticeInfo;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ConversationListFragment.this.f31249v.m136090B0(this.val$noticeInfo, 1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$b */
    public class C9287b extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f31257a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f31257a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(ConversationListFragment.this.f31213Y, (ConversationInfo) it.next());
                }
                FragmentActivity fragmentActivity = ConversationListFragment.this.f31213Y;
                C6518a.m23606k(fragmentActivity, fragmentActivity.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                FragmentActivity fragmentActivity2 = ConversationListFragment.this.f31213Y;
                C6518a.m23606k(fragmentActivity2, fragmentActivity2.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(ConversationListFragment.this.f31213Y, "该群聊已禁言").m23623s();
            }
            ConversationListFragment.this.f31213Y.setResult(-1);
            ConversationListFragment.this.f31213Y.finish();
        }

        public C9287b(final List val$list_selected) {
            this.f31257a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$b0 */
    public class DialogInterfaceOnClickListenerC9288b0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9288b0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationListFragment.this.f31191G.m33848T();
            EventBus.getDefault().post(new C32561l0());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$b1 */
    public class C9289b1 implements Observer<C32518b<TMsg<String>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f31260a;

        public C9289b1(final NoticeInfo val$noticeInfo) {
            this.f31260a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<String>> response) {
            if (response.m132373d()) {
                ConversationListFragment.this.m36057qb(this.f31260a, 2);
                return;
            }
            if (response.m132376g()) {
                TMsg<String> tMsg = response.f125855c;
                if (tMsg == null || tMsg.getResult() != 1) {
                    ConversationListFragment.this.m36057qb(this.f31260a, 2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$c */
    public class C9290c extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f31262a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f31262a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(ConversationListFragment.this.f31213Y, (ConversationInfo) it.next());
                }
                FragmentActivity fragmentActivity = ConversationListFragment.this.f31213Y;
                C6518a.m23606k(fragmentActivity, fragmentActivity.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                FragmentActivity fragmentActivity2 = ConversationListFragment.this.f31213Y;
                C6518a.m23606k(fragmentActivity2, fragmentActivity2.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(ConversationListFragment.this.f31213Y, "该群聊已禁言").m23623s();
            }
            ConversationListFragment.this.f31213Y.setResult(-1);
            ConversationListFragment.this.f31213Y.finish();
        }

        public C9290c(final List val$list_selected) {
            this.f31262a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$c0 */
    public class DialogInterfaceOnClickListenerC9291c0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f31264a;

        public DialogInterfaceOnClickListenerC9291c0(final InterfaceC24110v val$operable) {
            this.f31264a = val$operable;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            InterfaceC24110v interfaceC24110v = this.f31264a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$c1 */
    public class C9292c1 implements AdapterView.OnItemClickListener {
        public C9292c1() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            InterfaceC0162b interfaceC0162b;
            Intent intent;
            InterfaceC0162b interfaceC0162b2;
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick(500L)) {
                C6335d.m22919d().m23008u().mo22911w(ConversationListFragment.f31170m1, "listView onItemClick isFastClick...return");
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (ConversationListFragment.this.f31223d1 == C10883e.f36861j) {
                C6335d.m22919d().m23008u().mo22909i(ConversationListFragment.f31170m1, "listView onItemClick FROM_FORWARD...");
                if (itemAtPosition != null && (itemAtPosition instanceof ConversationInfo)) {
                    ConversationListFragment.this.m36147va((ConversationInfo) itemAtPosition);
                }
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (itemAtPosition instanceof ConversationInfo) {
                C6335d.m22919d().m23008u().mo22905d(ConversationListFragment.f31170m1, "onItemClick objectinstanceof ConversationInfo");
                ConversationListFragment.this.m36109Xa((ConversationInfo) itemAtPosition);
            } else if (itemAtPosition instanceof MessageSearchResult) {
                C6335d.m22919d().m23008u().mo22905d(ConversationListFragment.f31170m1, "onItemClick objectinstanceof MessageSearchResult");
                if (!TextUtils.isEmpty(ConversationListFragment.this.f31248u) && (interfaceC0162b2 = ConversationListFragment.this.f31209W) != null) {
                    interfaceC0162b2.mo914w8();
                }
                MessageSearchResult messageSearchResult = (MessageSearchResult) itemAtPosition;
                if (messageSearchResult.getListMsg().size() > 1) {
                    Intent intent2 = new Intent(ConversationListFragment.this.f31213Y, (Class<?>) MsgRecordSearchResultActivity.class);
                    intent2.putExtra("kw", ConversationListFragment.this.f31248u);
                    intent2.putExtra("messageSearchResult", messageSearchResult);
                    ConversationListFragment.this.startActivity(intent2);
                } else {
                    int conversationType = messageSearchResult.getConversationType();
                    ChatCourseInfo chatCourseInfo = messageSearchResult.getChatCourseInfo();
                    if (chatCourseInfo != null) {
                        intent = new Intent(ConversationListFragment.this.f31213Y, (Class<?>) CourseChatForSearchActivity.class);
                        intent.putExtra("chatCourseInfo", chatCourseInfo);
                    } else {
                        intent = new Intent(ConversationListFragment.this.f31213Y, (Class<?>) ChattingForSearchActivity.class);
                    }
                    if (conversationType != 1 && conversationType != 2) {
                        intent.putExtra("imUsername", messageSearchResult.getId());
                    } else {
                        intent.putExtra("imGroupName", messageSearchResult.getId());
                    }
                    intent.putExtra("firstMsgTime", messageSearchResult.getLastMsgTime());
                    intent.putExtra("kw", ConversationListFragment.this.f31248u);
                    intent.putExtra(C10883e.f36843a, C10883e.f36829M);
                    ConversationListFragment.this.startActivity(intent);
                }
            } else if (itemAtPosition instanceof NoticeInfo) {
                C6335d.m22919d().m23008u().mo22905d(ConversationListFragment.f31170m1, "onItemClick objectinstanceof NoticeInfo");
                if (!TextUtils.isEmpty(ConversationListFragment.this.f31248u) && (interfaceC0162b = ConversationListFragment.this.f31209W) != null) {
                    interfaceC0162b.mo914w8();
                }
                NoticeInfo noticeInfo = (NoticeInfo) itemAtPosition;
                if (!TextUtils.isEmpty(noticeInfo.getSourceUrl())) {
                    if (noticeInfo.getIsread() == 0) {
                        noticeInfo.setIsread(1);
                        noticeInfo.setCount_read(noticeInfo.getCount_read() + 1);
                        ConversationListFragment.this.m36084Ka(noticeInfo);
                        C8814z2.m34267t(ConversationListFragment.this.f31213Y).m34276J(3);
                    } else if (noticeInfo.getReadStatus() == 1) {
                        noticeInfo.setReadStatus(0);
                        ConversationListFragment.this.m36084Ka(noticeInfo);
                        C8814z2.m34267t(ConversationListFragment.this.f31213Y).m34278L(1, false);
                    }
                    Intent intent3 = new Intent(ConversationListFragment.this.f31213Y, (Class<?>) WebAppViewerActivity.class);
                    WebViewerParams webViewerParams = new WebViewerParams();
                    webViewerParams.setTitle("");
                    webViewerParams.setUseClientTool(1);
                    webViewerParams.setUrl(noticeInfo.getSourceUrl());
                    intent3.putExtra("webViewerParams", webViewerParams);
                    ConversationListFragment.this.startActivity(intent3);
                } else {
                    Intent intent4 = new Intent(ConversationListFragment.this.f31213Y, (Class<?>) NoticeBodyActivity.class);
                    Bundle bundle = new Bundle();
                    bundle.putInt("sendTag", noticeInfo.getSendTag());
                    bundle.putInt(C33668q.f128738h, noticeInfo.getId());
                    bundle.putInt("folderId", noticeInfo.getFolderId());
                    bundle.putInt("sourceType", noticeInfo.getSourceType());
                    bundle.putString("noticeUUID", noticeInfo.getUuid());
                    bundle.putString("idCode", noticeInfo.getIdCode());
                    intent4.putExtras(bundle);
                    ConversationListFragment.this.startActivityForResult(intent4, 20);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$d */
    public class C9293d extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f31267a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                for (ConversationInfo conversationInfo : this.f31267a) {
                    if (conversationInfo.getType() == 11) {
                        conversationInfo.setTitle(conversationInfo.getTitle() + "(" + (TextUtils.isEmpty(conversationInfo.getContent()) ? "默认班级" : conversationInfo.getContent().toString()) + ")");
                    }
                    c15932u.m61537e(ConversationListFragment.this.f31213Y, conversationInfo);
                }
                FragmentActivity fragmentActivity = ConversationListFragment.this.f31213Y;
                C6518a.m23606k(fragmentActivity, fragmentActivity.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                FragmentActivity fragmentActivity2 = ConversationListFragment.this.f31213Y;
                C6518a.m23606k(fragmentActivity2, fragmentActivity2.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(ConversationListFragment.this.f31213Y, "该群聊已禁言").m23623s();
            } else if (obj.equals(7)) {
                C6518a.m23606k(ConversationListFragment.this.f31213Y, "不能跟自己聊天").m23623s();
            }
            ConversationListFragment.this.f31213Y.setResult(-1);
            ConversationListFragment.this.f31213Y.finish();
        }

        public C9293d(final List val$list_selected) {
            this.f31267a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$d0 */
    public class DialogInterfaceOnClickListenerC9294d0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9294d0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            EventBus.getDefault().post(new C32561l0());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$d1 */
    public class C9295d1 extends Thread {
        final /* synthetic */ NoticeOperInfo val$operInfo;

        public C9295d1(final NoticeOperInfo val$operInfo) {
            this.val$operInfo = val$operInfo;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ConversationListFragment.this.f31251x.m136166n(this.val$operInfo);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$e */
    public class C9296e extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f31270a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f31270a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(ConversationListFragment.this.f31213Y, (ConversationInfo) it.next());
                }
                FragmentActivity fragmentActivity = ConversationListFragment.this.f31213Y;
                C6518a.m23606k(fragmentActivity, fragmentActivity.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                FragmentActivity fragmentActivity2 = ConversationListFragment.this.f31213Y;
                C6518a.m23606k(fragmentActivity2, fragmentActivity2.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(ConversationListFragment.this.f31213Y, "该群聊已禁言").m23623s();
            } else if (obj.equals(7)) {
                C6518a.m23606k(ConversationListFragment.this.f31213Y, "不能跟自己聊天").m23623s();
            }
            ConversationListFragment.this.f31213Y.setResult(-1);
            ConversationListFragment.this.f31213Y.finish();
        }

        public C9296e(final List val$list_selected) {
            this.f31270a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$e0 */
    public class DialogInterfaceOnClickListenerC9297e0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f31272a;

        public DialogInterfaceOnClickListenerC9297e0(final InterfaceC24110v val$operable) {
            this.f31272a = val$operable;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            InterfaceC24110v interfaceC24110v = this.f31272a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$e1 */
    public class C9298e1 implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f31274a;

        public C9298e1(final NoticeInfo val$noticeInfo) {
            this.f31274a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            TData<NoticeInfo> tData;
            if (response.m132376g() && (tData = response.f125855c) != null) {
                if (tData.getResult() == 1) {
                    NoticeInfo data = tData.getData();
                    this.f31274a.setStatus(1);
                    if (!TextUtils.isEmpty(data.getLogo())) {
                        this.f31274a.setLogo(data.getLogo());
                    }
                    ConversationListFragment.this.f31241n.notifyDataSetChanged();
                    ConversationListFragment.this.m36084Ka(this.f31274a);
                    C6518a.m23606k(ConversationListFragment.this.f31213Y, tData.getMsg()).m23623s();
                    return;
                }
                C6518a.m23606k(ConversationListFragment.this.f31213Y, tData.getErrorMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$f */
    public class C9299f implements InterfaceC39534f<ResponseBody> {
        public C9299f() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseBody> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22905d(ConversationListFragment.f31170m1, t11.toString());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseBody> call, C39533e0<ResponseBody> response) {
            ResponseBody responseBodyM160413a = response.m160413a();
            if (responseBodyM160413a == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(responseBodyM160413a.string()).getJSONObject("data");
                int i11 = jSONObject.getInt("mode");
                if (jSONObject.getInt("sessionSwitch") == 1) {
                    C22775j0.m91369h(ConversationListFragment.this.f31213Y, "notice_session_mode" + AccountManager.m97946E().m97969F().getUid(), i11);
                    return;
                }
                C22775j0.m91369h(ConversationListFragment.this.f31213Y, "notice_session_mode" + AccountManager.m97946E().m97969F().getUid(), 0);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$f0 */
    public class DialogInterfaceOnClickListenerC9300f0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f31277a;

        public DialogInterfaceOnClickListenerC9300f0(final InterfaceC24110v val$operable) {
            this.f31277a = val$operable;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            InterfaceC24110v interfaceC24110v = this.f31277a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$f1 */
    public class C9301f1 implements InterfaceC40498c<Void> {
        public C9301f1() {
        }

        /* renamed from: a */
        public Void m36158a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C2961n.m4346m(ConversationListFragment.this.f31213Y).m4350g();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM36158a = m36158a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM36158a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$g */
    public class C9302g implements InterfaceC24110v {
        public C9302g() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            C17267s.m66911e(ConversationListFragment.this.getContext());
            C24204b.m98704Z();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$g0 */
    public class RunnableC9303g0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9303g0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ConversationListFragment.this.isAdded()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                ConversationListFragment.this.mo36105Ub();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$g1 */
    public class C9304g1 extends C24062c0 {
        public C9304g1() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            ConversationFolderManager.m32731F(ConversationListFragment.this.getContext()).m32752M(true);
            EventBus.getDefault().post(new C32561l0());
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            super.mo25593b();
            ConversationListFragment conversationListFragment = ConversationListFragment.this;
            List<ConversationInfo> list = conversationListFragment.f31185B;
            if (list != null && conversationListFragment.f31241n != null) {
                list.clear();
                ConversationListFragment.this.f31241n.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$h */
    public class ViewOnClickListenerC9305h implements View.OnClickListener {
        public ViewOnClickListenerC9305h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            try {
                C22761c0.m91312b(ConversationListFragment.this.getContext());
            } catch (Exception unused) {
            }
            ConversationListFragment conversationListFragment = ConversationListFragment.this;
            conversationListFragment.f31224e.removeHeaderView(conversationListFragment.f31229g1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$h0 */
    public class C9306h0 implements ConversationAdapter.InterfaceC9213g {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$h0$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ConversationInfo f31284a;

            public a(final ConversationInfo val$conversationInfo) {
                this.f31284a = val$conversationInfo;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                ConversationListFragment.this.m36154za(this.f31284a);
            }
        }

        public C9306h0() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9213g
        /* renamed from: a */
        public void mo35793a(MessageSearchResult messageSearchResult) {
            ConversationInfo conversationInfo = messageSearchResult.getConversationInfo();
            Intent intent = new Intent(ConversationListFragment.this.f31213Y, (Class<?>) MoveConversationFolderActivity.class);
            intent.putExtra("conversationInfo", conversationInfo);
            String strM32744D = ConversationListFragment.this.f31193I.m32744D(conversationInfo);
            if (TextUtils.isEmpty(strM32744D)) {
                strM32744D = "0";
            }
            intent.putExtra("curFolderId", strM32744D);
            ConversationListFragment.this.startActivity(intent);
            ConversationListFragment.this.f31224e.m107233N();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9213g
        /* renamed from: b */
        public void mo35794b(MessageSearchResult messageSearchResult) {
            new CustomerDialog(ConversationListFragment.this.f31213Y).m24883z(C8207R.string.conversation_delete).m24864I(ConversationListFragment.this.getString(C8207R.string.comment_cancle), null).m24869N(ConversationListFragment.this.getString(C25727R.string.common_delete), new a(messageSearchResult.getConversationInfo())).show();
            ConversationListFragment.this.f31224e.m107233N();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9213g
        /* renamed from: c */
        public void mo35795c(MessageSearchResult messageSearchResult) {
            ConversationInfo conversationInfo = messageSearchResult.getConversationInfo();
            ConversationListFragment.this.f31224e.m107233N();
            ConversationListFragment.this.f31191G.m33835P(conversationInfo);
            ConversationListFragment conversationListFragment = ConversationListFragment.this;
            conversationListFragment.f31191G.m33918z2(conversationListFragment.f31185B, true);
            ConversationListFragment.this.f31241n.notifyDataSetChanged();
            ConversationListFragment.this.m36144tb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$h1 */
    public class C9307h1 implements AdapterView.OnItemLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ AdapterView.OnItemLongClickListener f31286a;

        public C9307h1(final AdapterView.OnItemLongClickListener val$oldOnItemLongClickListener) {
            this.f31286a = val$oldOnItemLongClickListener;
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            ConversationInfo conversationInfo = (ConversationInfo) parent.getItemAtPosition(position);
            if (conversationInfo != null) {
                if (ConversationListFragment.this.mo36113Za(conversationInfo)) {
                    return true;
                }
                if (conversationInfo.getTop() >= 0) {
                    ConversationListFragment.this.m36096Pb();
                    return true;
                }
                AdapterView.OnItemLongClickListener onItemLongClickListener = this.f31286a;
                if (onItemLongClickListener != null) {
                    return onItemLongClickListener.onItemLongClick(parent, view, position, id2);
                }
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$i */
    public class ViewOnClickListenerC9308i implements View.OnClickListener {
        public ViewOnClickListenerC9308i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationListFragment conversationListFragment = ConversationListFragment.this;
            conversationListFragment.f31224e.removeHeaderView(conversationListFragment.f31229g1);
            C22775j0.m91370i(ConversationListFragment.this.getContext(), ConversationListFragment.f31169F1, Boolean.TRUE);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$i0 */
    public class DialogInterfaceOnClickListenerC9309i0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f31289a;

        public DialogInterfaceOnClickListenerC9309i0(final ConversationInfo val$conversationInfo) {
            this.f31289a = val$conversationInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationListFragment.this.m36154za(this.f31289a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$i1 */
    public class C9310i1 implements AbsListView.OnScrollListener {
        public C9310i1() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            ConversationListFragment conversationListFragment = ConversationListFragment.this;
            if (conversationListFragment.f31209W != null) {
                return;
            }
            if (firstVisibleItem > 30) {
                conversationListFragment.f31247t.setVisibility(0);
            } else {
                conversationListFragment.f31247t.setVisibility(8);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            ConversationListFragment conversationListFragment = ConversationListFragment.this;
            if (conversationListFragment.f31209W != null && scrollState == 1 && C8162a.m31302b(conversationListFragment.f31213Y)) {
                C8162a.m31301a(ConversationListFragment.this.f31213Y.getCurrentFocus());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$j */
    public class C9311j implements PullToRefreshAndLoadListView.InterfaceC26141b {

        /* renamed from: a */
        public final /* synthetic */ String f31292a;

        public C9311j(final String val$kw) {
            this.f31292a = val$kw;
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            ConversationListFragment.this.m36030Ra(this.f31292a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$j0 */
    public class DialogInterfaceOnClickListenerC9312j0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f31294a;

        public DialogInterfaceOnClickListenerC9312j0(final ConversationInfo val$conversationInfo) {
            this.f31294a = val$conversationInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationListFragment.this.m36154za(this.f31294a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$j1 */
    public class ViewOnClickListenerC9313j1 implements View.OnClickListener {
        public ViewOnClickListenerC9313j1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationListFragment.this.f31224e.smoothScrollToPosition(0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$k */
    public class C9314k implements Observer<Boolean> {
        public C9314k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean value) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$k0 */
    public class C9315k0 implements InterfaceC24110v {
        public C9315k0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ConversationListFragment.this.f31192H.m34283l();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$k1 */
    public class DialogInterfaceOnClickListenerC9316k1 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f31299a;

        public DialogInterfaceOnClickListenerC9316k1(final CustomerDialog val$cd) {
            this.f31299a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f31299a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$l */
    public class C9317l implements InterfaceC40498c<List<ConversationInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f31301a;

        /* renamed from: b */
        public final /* synthetic */ long f31302b;

        public C9317l(final String val$kw, final long val$start) {
            this.f31301a = val$kw;
            this.f31302b = val$start;
        }

        /* renamed from: a */
        public List<ConversationInfo> m36160a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Thread.currentThread().setName("conversation_list");
            ConversationListFragment.this.f31186C = Collections.synchronizedList(new ArrayList());
            try {
                ConversationListFragment conversationListFragment = ConversationListFragment.this;
                conversationListFragment.f31191G.m33912x2(conversationListFragment.f31210W0);
                ConversationListFragment.this.m36108Wb(this.f31301a);
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                UUID uuidRandomUUID = UUID.randomUUID();
                ConversationListFragment conversationListFragment2 = ConversationListFragment.this;
                if (conversationListFragment2.f31209W != null) {
                    conversationListFragment2.f31188D = Collections.synchronizedList(new ArrayList());
                    ConversationListFragment.this.f31189E = Collections.synchronizedList(new ArrayList());
                    ConversationListFragment conversationListFragment3 = ConversationListFragment.this;
                    conversationListFragment3.f31191G.m33819J2(copyOnWriteArrayList, conversationListFragment3.f31188D, conversationListFragment3.f31189E, this.f31301a, false);
                    ConversationListFragment conversationListFragment4 = ConversationListFragment.this;
                    conversationListFragment4.f31188D.addAll(conversationListFragment4.f31186C);
                } else {
                    conversationListFragment2.f31191G.m33811H2(conversationListFragment2.f31186C, this.f31301a, false, uuidRandomUUID.toString());
                }
                ConversationListFragment.this.f31186C.addAll(copyOnWriteArrayList);
                C6335d.m22919d().m23008u().mo22909i(ConversationListFragment.f31170m1, "updateMessage.. updateChatMessageWithCourse finish = " + ConversationListFragment.this.f31186C.size() + " uuid = " + uuidRandomUUID);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22903b(ConversationListFragment.f31170m1, "updateMessage.. error finish", e11);
            }
            if (ConversationListFragment.this.f31210W0.isCanceled()) {
                List<ConversationInfo> list = ConversationListFragment.this.f31186C;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return list;
            }
            ConversationListFragment conversationListFragment5 = ConversationListFragment.this;
            InterfaceC0162b interfaceC0162b = conversationListFragment5.f31209W;
            if (interfaceC0162b != null) {
                conversationListFragment5.f31191G.m33918z2(conversationListFragment5.f31188D, true);
                ConversationListFragment conversationListFragment6 = ConversationListFragment.this;
                conversationListFragment6.f31191G.m33918z2(conversationListFragment6.f31189E, true);
            } else {
                conversationListFragment5.f31191G.m33918z2(conversationListFragment5.f31186C, interfaceC0162b != null);
            }
            ConversationListFragment conversationListFragment7 = ConversationListFragment.this;
            if (conversationListFragment7.f31209W != null) {
                List<ConversationInfo> listM36149wa = ConversationListFragment.this.m36149wa(new ArrayList(ConversationListFragment.this.f31194J), true);
                ConversationListFragment.this.f31191G.m33798D2(listM36149wa, this.f31301a);
                ConversationListFragment.this.f31188D.addAll(listM36149wa);
                C6335d.m22919d().m23008u().mo22909i(ConversationListFragment.f31170m1, (System.currentTimeMillis() - this.f31302b) + " = list_conversation_temp.. = " + ConversationListFragment.this.f31186C.size());
            } else {
                int iM33897p0 = conversationListFragment7.f31191G.m33897p0(conversationListFragment7.f31186C, true);
                if (iM33897p0 > 0) {
                    C6335d.m22919d().m23008u().mo22909i(ConversationListFragment.f31170m1, "conversationInfo is all=" + iM33897p0);
                }
                EventBus.getDefault().post(new C32577t0(iM33897p0, ConversationListFragment.f31170m1));
            }
            ConversationListFragment conversationListFragment8 = ConversationListFragment.this;
            if (conversationListFragment8.f31209W == null) {
                C10019i.m38250j(conversationListFragment8.f31186C);
            }
            List<ConversationInfo> list2 = ConversationListFragment.this.f31186C;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return list2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ConversationInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ConversationInfo> listM36160a = m36160a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM36160a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$l0 */
    public class C9318l0 extends C26058b {
        public C9318l0() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(ConversationListFragment.this.f31213Y)) {
                return;
            }
            ConversationListFragment.this.f31244q.setVisibility(8);
            TData tData = (TData) obj;
            if (tData == null || tData.getResult() != 1) {
                C6518a.m23606k(ConversationListFragment.this.f31213Y, (tData == null || TextUtils.isEmpty(tData.getErrorMsg())) ? ConversationListFragment.this.getString(C8207R.string.message_unknown_error) : tData.getErrorMsg()).m23623s();
            } else {
                ConversationListFragment.this.f31224e.m107233N();
                ConversationListFragment.this.mo36105Ub();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ConversationListFragment.this.f31244q.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$l1 */
    public final class C9319l1 implements LoaderManager.LoaderCallbacks<TDataList<ContactPersonInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$l1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(ConversationListFragment.this.getActivity())) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    ConversationListFragment.this.f31224e.m107075z(true, null);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public C9319l1() {
        }

        public /* synthetic */ C9319l1(ConversationListFragment conversationListFragment, C9314k c9314k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<ContactPersonInfo>> loader, TDataList<ContactPersonInfo> data) {
            ConversationListFragment.this.f31242o.destroyLoader(79);
            ConversationListFragment.this.f31211X = false;
            if (data.getResult() == 1) {
                ConversationListFragment.this.f31198N = data.getData().getAllCount();
                C6335d.m22919d().m23008u().mo22909i(ConversationListFragment.f31170m1, ConversationListFragment.this.f31248u + " = SearchPersonList = " + data.getData().getList());
                ConversationListFragment.this.m36048la(data.getData().getList());
                ConversationListFragment.this.mo36105Ub();
                if (ConversationListFragment.this.f31195K.size() < ConversationListFragment.this.f31198N) {
                    ConversationListFragment.this.f31224e.setHasMoreData(true);
                    return;
                }
                ConversationListFragment.this.f31224e.setHasMoreData(false);
            } else {
                ConversationListFragment.this.f31224e.setHasMoreData(false);
                ConversationListFragment.this.f31199O.postDelayed(new a(), 50L);
            }
            ConversationListFragment.this.m36144tb();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<ContactPersonInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 79) {
                return new DataListLoader(ConversationListFragment.this.f31213Y, args, ContactPersonInfo.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<ContactPersonInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$m */
    public class C9320m implements InterfaceC40499d<List<ConversationInfo>> {

        /* renamed from: a */
        public final /* synthetic */ long f31306a;

        /* renamed from: b */
        public final /* synthetic */ String f31307b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$m$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(ConversationListFragment.this.getContext())) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ConversationListFragment.this.f31224e.m107075z(true, null);
                C6335d.m22919d().m23008u().mo22909i(ConversationListFragment.f31170m1, (System.currentTimeMillis() - C9320m.this.f31306a) + " = add all sessions finish = " + ConversationListFragment.this.f31185B.size());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9320m(final long val$start, final String val$kw) {
            this.f31306a = val$start;
            this.f31307b = val$kw;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ConversationInfo> conversationInfos) {
            if (ConversationListFragment.this.isAdded()) {
                ConversationListFragment conversationListFragment = ConversationListFragment.this;
                conversationListFragment.f31203R = false;
                conversationListFragment.f31204S = System.currentTimeMillis();
                if (C26119y.m106919e0(ConversationListFragment.this.getActivity())) {
                    return;
                }
                ConversationListFragment conversationListFragment2 = ConversationListFragment.this;
                if (conversationListFragment2.f31209W == null) {
                    conversationListFragment2.f31224e.m107125i();
                }
                ConversationListFragment.this.f31243p.setVisibility(8);
                ConversationListFragment conversationListFragment3 = ConversationListFragment.this;
                conversationListFragment3.f31226f.setText(conversationListFragment3.getString(C8207R.string.message_communication));
                ConversationListFragment.this.f31240m.setVisibility(8);
                ConversationListFragment.this.f31185B.clear();
                ConversationListFragment conversationListFragment4 = ConversationListFragment.this;
                if (conversationListFragment4.f31209W != null) {
                    if (conversationListFragment4.f31216Z0 || ConversationListFragment.this.f31188D.size() <= 6) {
                        C6335d.m22919d().m23008u().mo22909i(ConversationListFragment.f31170m1, "add all  single");
                        ConversationListFragment conversationListFragment5 = ConversationListFragment.this;
                        conversationListFragment5.f31185B.addAll(conversationListFragment5.f31188D);
                    } else {
                        C6335d.m22919d().m23008u().mo22909i(ConversationListFragment.f31170m1, "add 6 single");
                        ConversationListFragment conversationListFragment6 = ConversationListFragment.this;
                        conversationListFragment6.f31185B.addAll(conversationListFragment6.f31188D.subList(0, 6));
                        List<ConversationInfo> list = ConversationListFragment.this.f31188D;
                        List<ConversationInfo> listSubList = list.subList(6, list.size());
                        ConversationListFragment.this.f31196L.clear();
                        ConversationListFragment.this.f31196L.addAll(listSubList);
                        ConversationInfo conversationInfo = new ConversationInfo();
                        conversationInfo.setType(30);
                        ConversationListFragment.this.f31185B.add(conversationInfo);
                    }
                    if (ConversationListFragment.this.f31189E.size() > 0) {
                        ConversationListFragment conversationListFragment7 = ConversationListFragment.this;
                        conversationListFragment7.f31185B.add(conversationListFragment7.m36075Fa(31, "群聊"));
                        if (ConversationListFragment.this.f31222c1 == 70 || ConversationListFragment.this.f31222c1 == 71) {
                            ConversationListFragment conversationListFragment8 = ConversationListFragment.this;
                            conversationListFragment8.f31185B.addAll(conversationListFragment8.f31189E);
                        } else if (ConversationListFragment.this.f31218a1 || ConversationListFragment.this.f31189E.size() <= 6) {
                            ConversationListFragment conversationListFragment9 = ConversationListFragment.this;
                            conversationListFragment9.f31185B.addAll(conversationListFragment9.f31189E);
                        } else {
                            ConversationListFragment conversationListFragment10 = ConversationListFragment.this;
                            conversationListFragment10.f31185B.addAll(conversationListFragment10.f31189E.subList(0, 6));
                            List<ConversationInfo> list2 = ConversationListFragment.this.f31189E;
                            List<ConversationInfo> listSubList2 = list2.subList(6, list2.size());
                            ConversationListFragment.this.f31197M.clear();
                            ConversationListFragment.this.f31197M.addAll(listSubList2);
                            ConversationInfo conversationInfo2 = new ConversationInfo();
                            conversationInfo2.setType(301);
                            ConversationListFragment.this.f31185B.add(conversationInfo2);
                        }
                    }
                } else {
                    conversationListFragment4.f31185B.addAll(conversationListFragment4.f31186C);
                }
                ConversationListFragment conversationListFragment11 = ConversationListFragment.this;
                conversationListFragment11.f31241n.m35759l(conversationListFragment11.f31248u);
                ConversationListFragment.this.f31241n.notifyDataSetChanged();
                ConversationListFragment.this.f31199O.postDelayed(new a(), 50L);
                ConversationListFragment conversationListFragment12 = ConversationListFragment.this;
                if (conversationListFragment12.f31209W != null) {
                    conversationListFragment12.m36110Xb(this.f31307b);
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            if (C26119y.m106919e0(ConversationListFragment.this.getActivity())) {
                return;
            }
            C6335d.m22919d().m23008u().mo22908e(ConversationListFragment.f31170m1, "conversation_list...", throwable);
            ConversationListFragment conversationListFragment = ConversationListFragment.this;
            conversationListFragment.f31203R = false;
            conversationListFragment.f31204S = System.currentTimeMillis();
            ConversationListFragment.this.f31243p.setVisibility(8);
            ConversationListFragment conversationListFragment2 = ConversationListFragment.this;
            conversationListFragment2.f31226f.setText(conversationListFragment2.getString(C8207R.string.message_communication));
            ConversationListFragment.this.f31240m.setVisibility(8);
            ConversationListFragment conversationListFragment3 = ConversationListFragment.this;
            if (conversationListFragment3.f31209W != null) {
                conversationListFragment3.m36110Xb(this.f31307b);
            } else {
                conversationListFragment3.f31224e.m107125i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$m0 */
    public class C9321m0 implements InterfaceC40499d<Void> {
        public C9321m0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            EventBus.getDefault().post(new C32561l0());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$n */
    public class C9322n implements Comparator<MessageSearchResult> {
        public C9322n() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MessageSearchResult o12, MessageSearchResult o22) {
            ConversationInfo conversationInfo = o12.getConversationInfo();
            ConversationInfo conversationInfo2 = o22.getConversationInfo();
            if (conversationInfo.getTop() != conversationInfo2.getTop()) {
                if (conversationInfo.getTop() > conversationInfo2.getTop()) {
                    return -1;
                }
                return 1;
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$n0 */
    public class C9323n0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ ConversationFolderManager.FolderCache f31311a;

        public C9323n0(final ConversationFolderManager.FolderCache val$folderCache) {
            this.f31311a = val$folderCache;
        }

        /* renamed from: a */
        public Void m36165a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            Iterator<ConversationInfo> it = this.f31311a.conversionInfoList.iterator();
            while (it.hasNext()) {
                ConversationInfo next = it.next();
                arrayList.add(next.getId());
                EMConversation conversation = EMClient.getInstance().chatManager().getConversation(next.getId());
                if (conversation != null) {
                    if (ConversationListFragment.this.f31191G.m33849T0(next.getId())) {
                        ConversationListFragment.this.f31191G.m33809H(next.getId(), false);
                    }
                    ConversationListFragment.this.f31191G.m33850T1(conversation);
                }
            }
            ConversationListFragment.this.f31191G.m33842R(this.f31311a.conversionInfoList);
            ConversationListFragment.this.f31192H.m34282k(arrayList);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM36165a = m36165a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM36165a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$o */
    public class C9324o implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C9324o() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            boolean z11 = ConversationListFragment.this.f31201P0 == null;
            ConversationListFragment conversationListFragment = ConversationListFragment.this;
            conversationListFragment.m36146ub(conversationListFragment.f31248u, z11 ? 0 : conversationListFragment.f31201P0.size());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$o0 */
    public class C9325o0 implements InterfaceC40499d<List<String>> {
        public C9325o0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<String> list) {
            if (ConversationListFragment.this.isAdded()) {
                ConversationListFragment.this.f31192H.m34282k(list);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$p */
    public class C9326p implements InterfaceC40499d<List<NoticeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f31315a;

        /* renamed from: b */
        public final /* synthetic */ int f31316b;

        public C9326p(final String val$kw, final int val$offset) {
            this.f31315a = val$kw;
            this.f31316b = val$offset;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoticeInfo> noticeInfos) {
            if (TextUtils.equals(this.f31315a, ConversationListFragment.this.f31248u)) {
                if (C33960f.m137131g(noticeInfos)) {
                    ConversationListFragment.this.f31224e.setHasMoreData(false);
                } else {
                    if (this.f31316b == 0) {
                        SearchResultLabel searchResultLabel = new SearchResultLabel();
                        searchResultLabel.setLabel(ConversationListFragment.this.f31213Y.getString(C8207R.string.in_box));
                        ConversationListFragment.this.f31201P0.add(searchResultLabel);
                    }
                    ConversationListFragment.this.f31201P0.addAll(noticeInfos);
                    ConversationListFragment.this.f31224e.setHasMoreData(true);
                }
                ConversationListFragment conversationListFragment = ConversationListFragment.this;
                conversationListFragment.m36110Xb(conversationListFragment.f31248u);
                ConversationListFragment.this.f31241n.notifyDataSetChanged();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22909i(ConversationListFragment.f31170m1, "  ERROR: " + tr2.getMessage());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$p0 */
    public class C9327p0 implements InterfaceC40498c<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ ConversationFolderManager.FolderCache f31318a;

        public C9327p0(final ConversationFolderManager.FolderCache val$folderCache) {
            this.f31318a = val$folderCache;
        }

        /* renamed from: a */
        public List<String> m36168a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            Iterator<ConversationInfo> it = this.f31318a.conversionInfoList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getId());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listM36168a = m36168a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM36168a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$q */
    public class C9328q implements InterfaceC40498c<List<NoticeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f31320a;

        /* renamed from: b */
        public final /* synthetic */ int f31321b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$q$a */
        public class a extends C2815a<ArrayList<String>> {
            public a() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$q$b */
        public class b extends C2815a<ExtendParam> {
            public b() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$q$c */
        public class c extends C2815a<ArrayList<IssuingArray>> {
            public c() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$q$d */
        public class d extends C2815a<ArrayList<NoticePersonnelInfo>> {
            public d() {
            }
        }

        public C9328q(final String val$kw, final int val$offset) {
            this.f31320a = val$kw;
            this.f31321b = val$offset;
        }

        /* renamed from: a */
        public List<NoticeInfo> m36169a() {
            int size;
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> listM136098J = ConversationListFragment.this.f31249v.m136098J(this.f31320a, 0, 0, null, this.f31321b);
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f31320a);
            sb2.append(" = searchNoticeInfo.通知. = ");
            if (listM136098J == null) {
                size = 0;
            } else {
                size = listM136098J.size();
            }
            sb2.append(size);
            abstractC6346oM23008u.mo22909i(ConversationListFragment.f31170m1, sb2.toString());
            if (!C33960f.m137131g(listM136098J)) {
                for (NoticeInfo noticeInfo : listM136098J) {
                    if (noticeInfo != null) {
                        noticeInfo.setToNames((List) C40262a.m163449b(noticeInfo.getToNameStr(), new a().m2969g()));
                        noticeInfo.setExtendParam((ExtendParam) C40262a.m163449b(noticeInfo.getExtendParamStr(), new b().m2969g()));
                        noticeInfo.setIssuingArray((List) C40262a.m163449b(noticeInfo.getIssuingArrayStr(), new c().m2969g()));
                        noticeInfo.setReceiverArray((ArrayList) C40262a.m163449b(noticeInfo.getReceiverArrayStr(), new d().m2969g()));
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM136098J;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoticeInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> listM36169a = m36169a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM36169a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$q0 */
    public class C9329q0 implements C3185a.c {
        public C9329q0() {
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String item) {
            if (!CommonUtils.isFastClick()) {
                if (TextUtils.equals(item, ConversationListFragment.this.getString(C8207R.string.pcenter_message_conversation))) {
                    ConversationListFragment.this.m36152ya();
                    return;
                }
                if (TextUtils.equals(item, ConversationListFragment.this.getString(C8207R.string.pcenter_message_add_friends))) {
                    ConversationListFragment.this.m36085Kb();
                    return;
                }
                if (TextUtils.equals(item, ConversationListFragment.this.getString(C8207R.string.public_new_folder))) {
                    Intent intent = new Intent(ConversationListFragment.this.f31213Y, (Class<?>) CreateConversationFolderActivity.class);
                    intent.putExtra(C10883e.f36843a, C10883e.f36883u);
                    ConversationListFragment.this.startActivity(intent);
                    C24204b.m98735p();
                    return;
                }
                if (TextUtils.equals(item, ConversationListFragment.this.getString(C8207R.string.common_batch_edit))) {
                    Bundle bundle = new Bundle();
                    bundle.putInt(C10883e.f36843a, C10883e.f36883u);
                    C8107h.m31046a(ConversationListFragment.this.getContext(), ConversationListEditFragment.class, bundle);
                    C24204b.m98731n();
                    return;
                }
                if (TextUtils.equals(item, ConversationListFragment.this.getString(C8207R.string.create_class_title))) {
                    ConversationListFragment.this.m36065xa();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$r */
    public class RunnableC9330r implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9330r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(ConversationListFragment.this.getActivity())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                ConversationListFragment.this.f31224e.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$r0 */
    public class ViewOnClickListenerC9331r0 implements View.OnClickListener {
        public ViewOnClickListenerC9331r0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationListFragment.this.m36116cb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$s */
    public class C9332s implements PullToRefreshListView.InterfaceC26152c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$s$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ConversationListFragment conversationListFragment = ConversationListFragment.this;
                conversationListFragment.mo36093Oa(conversationListFragment.f31248u);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9332s() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            C8698c2.m32992l(ConversationListFragment.this.f31213Y).m33010t();
            C8692b2.m32942s(ConversationListFragment.this.f31213Y).m32965z();
            C8719g2.m33401f().m33414r();
            ConversationListFragment.this.f31199O.postDelayed(new a(), 500L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$s0 */
    public class C9333s0 implements InterfaceC40499d<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f31330a;

        public C9333s0(final String val$kw) {
            this.f31330a = val$kw;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ContactPersonInfo> list) {
            if (TextUtils.equals(this.f31330a, ConversationListFragment.this.f31248u)) {
                ConversationListFragment.this.f31194J.clear();
                ConversationListFragment.this.f31194J.addAll(list);
                ConversationListFragment.this.mo36105Ub();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22907e(ConversationListFragment.f31170m1, "updateKw e= " + throwable);
            if (!TextUtils.equals(this.f31330a, ConversationListFragment.this.f31248u)) {
                return;
            }
            ConversationListFragment.this.f31194J.clear();
            ConversationListFragment.this.mo36105Ub();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$t */
    public class ViewOnClickListenerC9334t implements View.OnClickListener {
        public ViewOnClickListenerC9334t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
            } else {
                ConversationListFragment.this.mo929d1(60);
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$t0 */
    public class C9335t0 implements InterfaceC40498c<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f31333a;

        public C9335t0(final String val$kw) {
            this.f31333a = val$kw;
        }

        /* renamed from: a */
        public List<ContactPersonInfo> m36171a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!TextUtils.equals(this.f31333a, ConversationListFragment.this.f31248u)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            ConversationListFragment.this.f31194J.clear();
            ConversationListFragment.this.f31195K.clear();
            List<ContactPersonInfo> listM36100Sa = ConversationListFragment.this.m36100Sa(this.f31333a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM36100Sa;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactPersonInfo> listM36171a = m36171a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM36171a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$u */
    public class C9336u implements CToolbar.InterfaceC8173c {
        public C9336u() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == ConversationListFragment.this.f31246s.getLeftAction()) {
                ConversationListFragment.this.f31213Y.onBackPressed();
            } else if (actionView == ConversationListFragment.this.f31246s.getRightAction2()) {
                ConversationListFragment.this.mo36080Hb(actionView);
            } else if (actionView == ConversationListFragment.this.f31246s.getRightAction()) {
                ConversationListFragment.this.mo36141sa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$u0 */
    public class C9337u0 implements Observer<C32518b<TData<Folders>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f31336a;

        public C9337u0(final NoticeInfo val$noticeInfo) {
            this.f31336a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Folders>> response) {
            if (response.m132373d()) {
                ConversationListFragment.this.m36057qb(this.f31336a, 1);
                return;
            }
            if (response.m132376g()) {
                TData<Folders> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    ConversationListFragment.this.m36057qb(this.f31336a, 1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$v */
    public class HandlerC9338v extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC9338v() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ConversationListFragment.this.isAdded()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = msg.what;
            if (i11 == 1) {
                ConversationListFragment.this.mo36105Ub();
            } else if (i11 == 2) {
                ConversationListFragment.this.m36103Tb();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$v0 */
    public class C9339v0 implements ConversationAdapter.InterfaceC9211e {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$v0$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeInfo f31339a;

            public a(final NoticeInfo val$noticeInfo) {
                this.f31339a = val$noticeInfo;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                ConversationListFragment.this.m36008Aa(this.f31339a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$v0$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeInfo f31341a;

            public b(final NoticeInfo val$noticeInfo) {
                this.f31341a = val$noticeInfo;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                ConversationListFragment.this.m36055pb(this.f31341a);
            }
        }

        public C9339v0() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9211e
        /* renamed from: A1 */
        public void mo35782A1(NoticeInfo noticeInfo) {
            CustomerDialog customerDialog = new CustomerDialog(ConversationListFragment.this.getActivity());
            customerDialog.m24858C(ConversationListFragment.this.getString(C8207R.string.message_notice_recall_message)).m24869N(ConversationListFragment.this.getString(C8207R.string.message_notice_recall), new b(noticeInfo)).m24864I(ConversationListFragment.this.getString(C8207R.string.comment_cancle), null);
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9211e
        /* renamed from: H0 */
        public void mo35783H0(NoticeInfo noticeInfo) {
            new CustomerDialog(ConversationListFragment.this.f31213Y).m24858C(ConversationListFragment.this.getString(C8207R.string.notice_trash_delete_tip)).m24864I(ConversationListFragment.this.getString(C8207R.string.comment_cancle), null).m24869N(ConversationListFragment.this.getString(C8207R.string.delete_resource), new a(noticeInfo)).show();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9211e
        /* renamed from: b1 */
        public void mo35784b1(NoticeInfo noticeInfo) {
            ConversationListFragment.this.f31224e.m107233N();
            noticeInfo.setTop(0);
            ConversationListFragment.this.m36144tb();
            ConversationListFragment.this.f31241n.notifyDataSetChanged();
            ConversationListFragment.this.m36084Ka(noticeInfo);
            if (C33960f.m137136l(ConversationListFragment.this.f31213Y)) {
                ConversationListFragment.this.m36135na(noticeInfo);
            } else {
                ConversationListFragment.this.m36057qb(noticeInfo, 1);
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9211e
        /* renamed from: i0 */
        public void mo35785i0(NoticeInfo noticeInfo) {
            ConversationListFragment.this.f31224e.m107233N();
            noticeInfo.setTop(1);
            ConversationListFragment.this.f31201P0.remove(noticeInfo);
            int i11 = 0;
            while (true) {
                if (i11 >= ConversationListFragment.this.f31201P0.size()) {
                    break;
                }
                if (((Parcelable) ConversationListFragment.this.f31201P0.get(i11)) instanceof NoticeInfo) {
                    ConversationListFragment.this.f31201P0.add(i11, noticeInfo);
                    break;
                }
                i11++;
            }
            ConversationListFragment.this.f31241n.notifyDataSetChanged();
            ConversationListFragment.this.m36084Ka(noticeInfo);
            if (C33960f.m137136l(ConversationListFragment.this.f31213Y)) {
                ConversationListFragment.this.m36150wb(noticeInfo);
            } else {
                ConversationListFragment.this.m36057qb(noticeInfo, 1);
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9211e
        /* renamed from: l1 */
        public void mo35786l1(NoticeInfo noticeInfo) {
            ConversationListFragment.this.f31224e.m107233N();
            if (noticeInfo.getIsread() == 0) {
                noticeInfo.setIsread(1);
            } else {
                noticeInfo.setIsread(0);
            }
            ConversationListFragment.this.m36084Ka(noticeInfo);
            C35157c.m139515a(ConversationListFragment.this.f31213Y.getApplicationContext(), "===onReadNotice===" + noticeInfo.getId() + "---" + noticeInfo.getIsread());
            C35157c.m139515a(ConversationListFragment.this.getContext(), "===onReadNotice===" + noticeInfo.getId() + "---" + noticeInfo.getIsread());
            ConversationListFragment.this.f31241n.notifyDataSetChanged();
            ConversationListFragment.this.f31192H.m34278L(1, noticeInfo.getIsread() == 0);
            if (C33960f.m137136l(ConversationListFragment.this.f31213Y)) {
                ConversationListFragment.this.m36151xb(noticeInfo);
            } else {
                ConversationListFragment.this.m36057qb(noticeInfo, 1);
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9211e
        /* renamed from: w0 */
        public void mo35787w0(NoticeInfo noticeInfo) {
            Intent intent = new Intent(ConversationListFragment.this.f31213Y, (Class<?>) MoveNoticeFolderActivity.class);
            C12265d.m47318b().m47322e("noticeInfo", C22765e0.m91329a(noticeInfo));
            intent.putExtra("folderId", noticeInfo.getFolderId());
            ConversationListFragment.this.startActivityForResult(intent, 22);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$w */
    public class C9340w implements InterfaceC24110v {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$w$a */
        public class a implements InterfaceC24110v {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                ConversationListFragment.this.f31191G.m33845S();
            }
        }

        public C9340w() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ConversationListFragment conversationListFragment = ConversationListFragment.this;
            conversationListFragment.m36155zb(conversationListFragment.getString(C8207R.string.message_tip_clear_year_notice_unread), new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$w0 */
    public class C9341w0 extends Thread {
        final /* synthetic */ NoticeInfo val$noticeInfo;

        public C9341w0(final NoticeInfo val$noticeInfo) {
            this.val$noticeInfo = val$noticeInfo;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ConversationListFragment.this.f31249v.m136144s0(this.val$noticeInfo, AccountManager.m97946E().m97969F().getPuid());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$x */
    public class C9342x implements InterfaceC24110v {
        public C9342x() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ConversationListFragment.this.f31191G.m33845S();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$x0 */
    public class C9343x0 implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f31346a;

        public C9343x0(final NoticeInfo val$noticeInfo) {
            this.f31346a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            if (response.m132373d()) {
                ConversationListFragment.this.m36057qb(this.f31346a, 1);
                return;
            }
            if (response.m132376g()) {
                TData<NoticeInfo> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    ConversationListFragment.this.m36057qb(this.f31346a, 1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$y */
    public class C9344y implements InterfaceC24110v {
        public C9344y() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ConversationListFragment.this.f31192H.m34283l();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$y0 */
    public class C9345y0 implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f31349a;

        public C9345y0(final NoticeInfo val$noticeInfo) {
            this.f31349a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            if (response.m132373d()) {
                ConversationListFragment.this.m36057qb(this.f31349a, 1);
                return;
            }
            if (response.m132376g()) {
                TData<NoticeInfo> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    ConversationListFragment.this.m36057qb(this.f31349a, 1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$z */
    public class C9346z implements InterfaceC24110v {
        public C9346z() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ConversationListFragment.this.f31191G.m33848T();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListFragment$z0 */
    public class RunnableC9347z0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoticeInfo val$info;

        public RunnableC9347z0(final NoticeInfo val$info) {
            this.val$info = val$info;
        }

        @Override // java.lang.Runnable
        public void run() {
            TData<String> tDataM160413a;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39533e0<TData<String>> c39533e0Execute = ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74863e(AccountManager.m97946E().m97969F().getPuid(), this.val$info.getIdCode(), this.val$info.getUuid()).execute();
                if (!c39533e0Execute.m160417g() || (tDataM160413a = c39533e0Execute.m160413a()) == null || tDataM160413a.getResult() != 1) {
                    ConversationListFragment.this.m36057qb(this.val$info, 1);
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: Ga */
    public final int m36077Ga() {
        for (int i11 = 0; i11 < this.f31224e.getHeaderViewsCount(); i11++) {
            if (this.f31224e.getChildAt(i11) == this.f31184A) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: L5 */
    public void mo36086L5() {
        this.f31200P = false;
    }

    /* renamed from: La */
    public boolean mo36087La() {
        return false;
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: h8 */
    public void mo36123h8() {
        this.f31200P = true;
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* renamed from: sb */
    public final void m36142sb(final String kw2) {
        this.f31202Q = true;
        this.f31224e.setHasMoreData(true);
        m36030Ra(kw2);
        this.f31224e.m107075z(false, null);
        this.f31224e.setLoadNextPageListener(new C9311j(kw2));
    }

    @Subscribe(priority = 10, threadMode = ThreadMode.POSTING)
    public void updateConversation(C32558k updateConversationEvent) {
        updateConversation(new C32561l0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public void m36008Aa(final NoticeInfo noticeInfo) {
        this.f31224e.m107233N();
        new C9286a1(noticeInfo).start();
        if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
            this.f31192H.m34278L(1, false);
        }
        if (noticeInfo.getFolderId() != 0) {
            new Thread(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.b2
                @Override // java.lang.Runnable
                public final void run() {
                    ConversationListFragment.m36056q9(this.f32972a, noticeInfo);
                }
            }).start();
        }
        if (!C33960f.m137131g(this.f31201P0)) {
            Iterator<Parcelable> it = this.f31201P0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Parcelable next = it.next();
                if (next instanceof NoticeInfo) {
                    NoticeInfo noticeInfo2 = (NoticeInfo) next;
                    if (noticeInfo2.getId() == noticeInfo.getId()) {
                        this.f31201P0.remove(noticeInfo2);
                        this.f31241n.notifyDataSetChanged();
                        break;
                    }
                }
            }
        }
        if (!C33960f.m137136l(this.f31213Y)) {
            m36057qb(noticeInfo, 2);
            return;
        }
        this.f31253z.m77474i(noticeInfo.getId() + "", noticeInfo.getSendTag() + "", noticeInfo.getIdCode()).observe(this, new C9289b1(noticeInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ca */
    public void m36011Ca(final List<ConversationInfo> list_selected) {
        this.f31244q.setVisibility(0);
        this.f31245r.setText(getString(C8207R.string.common_please_wait));
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("chatMessageBodyList");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            C8739k2 c8739k2 = new C8739k2(this.f31213Y);
            c8739k2.m33499e(list_selected);
            c8739k2.m33507m(parcelableArrayList, new C9287b(list_selected));
        }
        ArrayList parcelableArrayList2 = arguments.getParcelableArrayList("attachmentList");
        if (parcelableArrayList2 == null || parcelableArrayList2.isEmpty()) {
            return;
        }
        C8739k2 c8739k22 = new C8739k2(this.f31213Y);
        c8739k22.m33499e(list_selected);
        c8739k22.m33503i(parcelableArrayList2, new C9290c(list_selected));
    }

    /* renamed from: Da */
    private void m36013Da(final List<ConversationInfo> list_selected, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
        this.f31244q.setVisibility(0);
        this.f31245r.setText(getString(C8207R.string.common_please_wait));
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("attachmentList");
        ArrayList arrayList = new ArrayList();
        if (content != null && !content.isEmpty()) {
            Iterator<SourceData.ContentInfo> it = content.iterator();
            while (it.hasNext()) {
                arrayList.add(C13449m.m51819I(it.next()));
            }
        }
        if (listPic != null && !listPic.isEmpty()) {
            Iterator<AlbumItem> it2 = listPic.iterator();
            while (it2.hasNext()) {
                ChatMessageBody chatMessageBodyM51817G = C13449m.m51817G(it2.next());
                if (chatMessageBodyM51817G != null) {
                    arrayList.add(chatMessageBodyM51817G);
                }
            }
        }
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            C8739k2 c8739k2 = new C8739k2(this.f31213Y);
            c8739k2.m33499e(list_selected);
            c8739k2.m33504j(parcelableArrayList, arrayList, new C9293d(list_selected));
        } else {
            if (arrayList.isEmpty()) {
                return;
            }
            C8739k2 c8739k22 = new C8739k2(this.f31213Y);
            c8739k22.m33499e(list_selected);
            c8739k22.m33507m(arrayList, new C9296e(list_selected));
        }
    }

    /* renamed from: Ja */
    private void m36020Ja(View view) {
        CToolbar cToolbar = (CToolbar) m36112Yb(view, C8207R.id.f152666top);
        this.f31246s = cToolbar;
        cToolbar.setOnActionClickListener(this.f31233i1);
        m36128ja();
        AppCompatTextView titleView = this.f31246s.getTitleView();
        this.f31226f = titleView;
        titleView.setText(this.f31213Y.getResources().getString(C8207R.string.message_communication));
        this.f31224e = (SwipeListView2) m36112Yb(view, C8207R.id.lvMessage);
        this.f31234j = (ViewGroup) m36112Yb(view, C8207R.id.vg_no_list_tip);
        this.f31236k = (TextView) m36112Yb(view, C8207R.id.v_no_data_arrow);
        this.f31238l = (TextView) m36112Yb(view, C8207R.id.tv_no_data_tip);
        this.f31205T = m36112Yb(view, C8207R.id.contaier);
        this.f31224e.m107225F(SwipeListView.f100641V0);
        this.f31243p = view.findViewById(C8207R.id.viewLoading);
        this.f31244q = view.findViewById(C8207R.id.viewLoading2);
        this.f31247t = (ImageView) m36112Yb(view, C8207R.id.to_top);
        this.f31245r = (TextView) m36112Yb(this.f31244q, C8207R.id.tvLoading);
        ActionView leftAction = this.f31246s.getLeftAction();
        this.f31228g = leftAction;
        leftAction.setVisibility(8);
        this.f31230h = this.f31246s.getRightAction2();
        ActionView rightAction = this.f31246s.getRightAction();
        this.f31232i = rightAction;
        rightAction.setContentDescription("一键清除未读消息按钮");
        this.f31230h.setContentDescription("添加按钮");
        if (ServiceAppConfig.getCurConfig().getNoMessageOptions() != 1) {
            this.f31230h.setVisibility(0);
        }
        this.f31232i.setVisibility(0);
        if (this.f31209W == null) {
            this.f31224e.mo107119c();
            this.f31224e.setOnRefreshListener(new C9332s());
        }
        this.f31184A.setOnClickListener(new ViewOnClickListenerC9334t());
        this.f31247t.setOnClickListener(this);
        m36136oa();
        C16970h.m65788k(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ra */
    public void m36030Ra(String kw2) {
        if (this.f31211X) {
            return;
        }
        if (!C40308b.m163733a().m163734b(kw2)) {
            mo36105Ub();
            this.f31224e.setHasMoreData(false);
            m36144tb();
        } else {
            this.f31211X = true;
            this.f31242o.destroyLoader(79);
            String strM86727Ib = C21883s.m86727Ib(kw2, (this.f31195K.size() / 20) + 1, 20);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86727Ib);
            this.f31242o.initLoader(79, bundle, new C9319l1(this, null));
        }
    }

    /* renamed from: Va */
    public static ConversationListFragment m36035Va(Bundle args) {
        ConversationListFragment conversationListFragment = new ConversationListFragment();
        conversationListFragment.setArguments(args);
        return conversationListFragment;
    }

    /* renamed from: fa */
    private void m36044fa(List<ConversationInfo> list, ConversationInfo conversationInfo, String kw2) {
        if (conversationInfo != null && m36024Ma(conversationInfo, kw2)) {
            list.add(conversationInfo);
        }
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m36046k9(ConversationListFragment conversationListFragment, List list) {
        Collections.sort(list, conversationListFragment.f31231h1);
        ArrayList arrayList = new ArrayList();
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(conversationListFragment.f31248u);
        sb2.append(" = searchMessageRecord.聊天记录. = ");
        sb2.append(list == null ? 0 : list.size());
        abstractC6346oM23008u.mo22909i(f31170m1, sb2.toString());
        if (!C33960f.m137131g(list)) {
            SearchResultLabel searchResultLabel = new SearchResultLabel();
            searchResultLabel.setLabel(conversationListFragment.f31213Y.getString(C8207R.string.message_chat_history));
            arrayList.add(searchResultLabel);
            if (conversationListFragment.f31220b1 || list.size() <= 6) {
                arrayList.addAll(list);
            } else {
                arrayList.addAll(list.subList(0, 6));
                List listSubList = list.subList(6, list.size());
                conversationListFragment.f31208V0.clear();
                conversationListFragment.f31208V0.addAll(listSubList);
                arrayList.add(new SearchResultLabel());
            }
        }
        conversationListFragment.f31201P0.clear();
        conversationListFragment.f31201P0.addAll(arrayList);
        conversationListFragment.m36110Xb(conversationListFragment.f31248u);
        conversationListFragment.f31241n.m35760m(conversationListFragment.f31201P0);
        conversationListFragment.f31241n.m35759l(conversationListFragment.f31248u);
        conversationListFragment.f31241n.notifyDataSetChanged();
        conversationListFragment.f31224e.setLoadNextPageListener(conversationListFragment.new C9324o());
        conversationListFragment.m36146ub(conversationListFragment.f31248u, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m36048la(List<ContactPersonInfo> list) {
        this.f31195K.addAll(list);
        for (ContactPersonInfo contactPersonInfo : list) {
            Iterator<ContactPersonInfo> it = this.f31194J.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (contactPersonInfo.getUid().equals(it.next().getUid())) {
                        break;
                    }
                } else {
                    contactPersonInfo.setType(11);
                    this.f31194J.add(contactPersonInfo);
                    break;
                }
            }
        }
    }

    /* renamed from: nb */
    private void m36051nb() {
        Bundle arguments;
        if (this.f31225e1 == null || (arguments = getArguments()) == null) {
            return;
        }
        ArrayList<? extends Parcelable> parcelableArrayList = arguments.getParcelableArrayList("attachmentList");
        ArrayList<? extends Parcelable> parcelableArrayList2 = arguments.getParcelableArrayList("pictureList");
        ArrayList<? extends Parcelable> parcelableArrayList3 = arguments.getParcelableArrayList("textContent");
        if (parcelableArrayList != null || parcelableArrayList2 != null || parcelableArrayList3 != null) {
            Intent intent = new Intent(this.f31213Y, (Class<?>) ShareToChatActivity.class);
            if (this.f31225e1.size() == 1) {
                intent.putExtra("title", getString(C8207R.string.comment_send_to) + this.f31225e1.get(0).getTitle());
                intent.putExtra("conversationInfo", this.f31225e1.get(0));
            } else {
                intent.putExtra("title", "发送");
            }
            intent.putParcelableArrayListExtra("attachment", parcelableArrayList);
            intent.putParcelableArrayListExtra("pictureList", parcelableArrayList2);
            intent.putParcelableArrayListExtra("textContent", parcelableArrayList3);
            startActivityForResult(intent, 58);
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f31213Y);
        if (this.f31225e1.size() == 1) {
            ConversationInfo conversationInfo = this.f31225e1.get(0);
            String title = conversationInfo.getTitle();
            if (conversationInfo.getType() == 2) {
                EMGroup group = EMClient.getInstance().groupManager().getGroup(conversationInfo.getId());
                int iM33289k0 = C8717g0.m33289k0(group);
                if (group == null || iM33289k0 <= 0) {
                    title = title + "(群聊)";
                } else {
                    title = title + "(" + iM33289k0 + "人)";
                }
            }
            customerDialog.m24858C("确定转发给：\n\n" + title);
        } else {
            customerDialog.m24858C("发送");
        }
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9316k1(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9284a(customerDialog));
        customerDialog.show();
    }

    /* renamed from: ob */
    private void m36053ob(ConversationInfo conversationInfo) {
        if (this.f31225e1 == null) {
            this.f31225e1 = Collections.synchronizedList(new ArrayList());
        }
        this.f31225e1.clear();
        this.f31225e1.add(conversationInfo);
        m36051nb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pb */
    public void m36055pb(NoticeInfo noticeInfo) {
        this.f31224e.m107233N();
        if (!C33960f.m137136l(this.f31213Y)) {
            C6518a.m23605j(this.f31213Y, C25727R.string.message_no_network).m23623s();
            return;
        }
        this.f31253z.m77455H(noticeInfo.getId() + "", noticeInfo.getUuid(), noticeInfo.getIdCode()).observe(this, new C9298e1(noticeInfo));
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m36056q9(ConversationListFragment conversationListFragment, NoticeInfo noticeInfo) {
        Folders foldersM136035n = conversationListFragment.f31250w.m136035n(noticeInfo.getFolderId() + "");
        if (foldersM136035n != null) {
            foldersM136035n.setNoticeCount(foldersM136035n.getNoticeCount() - 1);
            if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
                foldersM136035n.setNoReadCount(foldersM136035n.getNoReadCount() - 1);
            }
            conversationListFragment.f31250w.m136038q(foldersM136035n);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qb */
    public void m36057qb(NoticeInfo noticeInfo, int status) {
        NoticeOperInfo noticeOperInfoM75105w = this.f31252y.m75105w(noticeInfo, status);
        if (noticeOperInfoM75105w != null) {
            new C9295d1(noticeOperInfoM75105w).start();
            C35157c.m139515a(this.f31213Y.getApplicationContext(), "===insertUnreadRecord===" + noticeOperInfoM75105w.getId() + "---" + noticeOperInfoM75105w.getIsread());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xa */
    public void m36065xa() {
        Intent intent = new Intent(this.f31213Y, (Class<?>) GroupNameEditActivity.class);
        intent.putExtra("classChat", true);
        startActivity(intent);
    }

    /* renamed from: Ab */
    public void m36068Ab(String msg, InterfaceC24110v operable) {
        CustomerDialog customerDialog = new CustomerDialog(this.f31213Y);
        customerDialog.m24858C(msg);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.message_btn_no_clear, new DialogInterfaceOnClickListenerC9294d0());
        customerDialog.m24867L(C8207R.string.message_btn_clear, new DialogInterfaceOnClickListenerC9297e0(operable));
        customerDialog.show();
    }

    /* renamed from: Ba */
    public final void m36069Ba(ConversationInfo info) {
        Intent intent = new Intent(getActivity(), (Class<?>) CommentValidateMsgActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 1);
        bundle.putInt("unReadAttachCount", info.getUnReadCount());
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65299);
        if (info.getUnReadCount() > 0) {
            this.f31192H.m34286o(ConversationInfo.convertToMessageSpeciesType(info.getType()));
        }
    }

    /* renamed from: Bb */
    public void m36070Bb(String msg, InterfaceC24110v operable) {
        CustomerDialog customerDialog = new CustomerDialog(this.f31213Y);
        customerDialog.m24858C(msg);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.message_btn_clear, new DialogInterfaceOnClickListenerC9300f0(operable));
        customerDialog.show();
    }

    /* renamed from: Cb */
    public final void m36071Cb() {
        Intent intent = new Intent(this.f31213Y, (Class<?>) HomeworkListActivity.class);
        intent.putExtra("type", ExamListFragment.f43995u);
        startActivity(intent);
    }

    /* renamed from: Ea */
    public final ConversationInfo m36073Ea() {
        if (this.f31206U == null) {
            ConversationInfo conversationInfo = new ConversationInfo();
            this.f31206U = conversationInfo;
            conversationInfo.setType(13);
            try {
                this.f31206U.setTitle(getString(C8207R.string.pcenter_message_Contacts));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f31206U.setImageResourse(C8207R.drawable.ic_contact);
        }
        return this.f31206U;
    }

    /* renamed from: Eb */
    public final void m36074Eb(ConversationInfo item) {
        Bundle bundle = new Bundle();
        bundle.putString("messageSpeciesId", item.getId());
        bundle.putString("title", item.getTitle());
        Intent intent = new Intent(this.f31213Y, (Class<?>) MessageListFragment.class);
        intent.putExtras(bundle);
        C37442g.m153804b(getContext(), intent);
    }

    /* renamed from: Fa */
    public final ConversationInfo m36075Fa(int type, String title) {
        ConversationInfo conversationInfo = new ConversationInfo();
        conversationInfo.setType(type);
        conversationInfo.setTitle(title);
        return conversationInfo;
    }

    /* renamed from: Ha */
    public final void m36079Ha(ConversationInfo info) {
        if (info == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "gotoReplyMe....");
        C24204b.m98738s();
        if (this.f31192H != null && info.getUnReadCount() > 0) {
            this.f31192H.m34286o(ConversationInfo.convertToMessageSpeciesType(info.getType()));
        }
        FragmentActivity fragmentActivity = this.f31213Y;
        if (!(fragmentActivity instanceof InterfaceC2923f) || !(fragmentActivity instanceof InterfaceC2922e) || C3189b.m5486a(getContext())) {
            Intent intent = new Intent(this.f31213Y, (Class<?>) ReplyMeAndMyReplyActivity.class);
            intent.putExtra("isShowTopBar", true);
            startActivity(intent);
        } else {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isShowTopBar", true);
            ((InterfaceC2923f) this.f31213Y).mo4108a1().m22179j9(ReplyMeAndMyReplyFragment.m52325t9(bundle));
        }
    }

    /* renamed from: Hb */
    public void mo36080Hb(View v11) {
        ArrayList arrayList = new ArrayList();
        if (C39327a.f143047y) {
            arrayList.add(getString(C8207R.string.pcenter_message_conversation));
            arrayList.add(getString(C8207R.string.create_class_title));
        }
        arrayList.add(getString(C8207R.string.pcenter_message_add_friends));
        arrayList.add(getString(C8207R.string.public_new_folder));
        arrayList.add(getString(C8207R.string.common_batch_edit));
        this.f31246s.m31338d(v11, arrayList, new C9329q0());
    }

    /* renamed from: Ia */
    public void mo36081Ia() {
        ConversationFolderManager conversationFolderManagerM32731F = ConversationFolderManager.m32731F(this.f31213Y);
        this.f31193I = conversationFolderManagerM32731F;
        conversationFolderManagerM32731F.m32756Q();
    }

    /* renamed from: Ib */
    public final void m36082Ib() {
        startActivity(new Intent(this.f31213Y, (Class<?>) CourseMissionListActivity.class));
    }

    /* renamed from: Jb */
    public final void m36083Jb() {
        Intent intent = new Intent(this.f31213Y, (Class<?>) HomeworkListActivity.class);
        intent.putExtra("type", HomeworkListFragment.f44050t);
        startActivity(intent);
    }

    /* renamed from: Ka */
    public final void m36084Ka(NoticeInfo noticeInfo) {
        if (noticeInfo == null) {
            return;
        }
        new C9341w0(noticeInfo).start();
    }

    /* renamed from: Kb */
    public void m36085Kb() {
        startActivity(new Intent(getActivity(), (Class<?>) AddFriendActivity.class));
    }

    /* renamed from: Lb */
    public final void m36088Lb(String imUsername) {
        Intent intent = new Intent(this.f31213Y, (Class<?>) ChattingActivity.class);
        intent.putExtra("imUsername", imUsername);
        intent.putExtra(C10883e.f36843a, C10883e.f36883u);
        startActivity(intent);
    }

    /* renamed from: Mb */
    public final void m36089Mb() {
        C0139f c0139fM33295m0;
        if (this.f31185B.isEmpty()) {
            return;
        }
        int headerViewsCount = this.f31224e.getHeaderViewsCount();
        int firstVisiblePosition = this.f31224e.getFirstVisiblePosition() - 1;
        while (true) {
            if (firstVisiblePosition >= this.f31185B.size()) {
                firstVisiblePosition = -1;
                break;
            }
            if (firstVisiblePosition >= 0) {
                ConversationInfo conversationInfo = this.f31185B.get(firstVisiblePosition);
                if (this.f31191G.m33871d1(conversationInfo) > 0) {
                    int type = conversationInfo.getType();
                    if (type != 2 && type != 1 && type != 11) {
                        break;
                    }
                    if (!C8768q1.m33782w1(type != 1, conversationInfo.getId()) && (type != 2 || ((c0139fM33295m0 = C8717g0.m33295m0(conversationInfo.getId())) != null && !C8768q1.m33773s1(c0139fM33295m0)))) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            firstVisiblePosition++;
        }
        if (firstVisiblePosition < 0) {
            this.f31224e.setSelection(0);
        } else {
            this.f31224e.setSelection(firstVisiblePosition + headerViewsCount);
        }
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(final String kw2) {
        this.f31248u = kw2;
        this.f31216Z0 = false;
        this.f31218a1 = false;
        this.f31220b1 = false;
        this.f31202Q = false;
        this.f31224e.setLoadNextPageListener(null);
        this.f31224e.setHasMoreData(false);
        this.f31238l.setVisibility(8);
        this.f31234j.setVisibility(8);
        m36101Sb();
    }

    /* renamed from: Na */
    public final void m36090Na(String currentTabTag) {
        if (TextUtils.equals(currentTabTag, MainTabActivity.f60736U) && !mo36087La()) {
            if (this.f31209W == null) {
                C10019i.m38249i().observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.v1
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        ConversationListFragment.m36049m9(this.f33348a, (List) obj);
                    }
                });
                return;
            }
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "not message page return = " + currentTabTag + " = " + mo36087La());
    }

    /* renamed from: Ob */
    public final void m36094Ob() {
        KeyEventDispatcher.Component component = this.f31213Y;
        if (!(component instanceof InterfaceC2923f) || !(component instanceof InterfaceC2922e)) {
            m36091Nb("! instanceof");
            return;
        }
        HubFragment hubFragmentMo4108a1 = ((InterfaceC2923f) component).mo4108a1();
        if (hubFragmentMo4108a1 == null) {
            m36091Nb("hubFragment == null");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "toNoticeFragment...");
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36883u);
        hubFragmentMo4108a1.m22179j9(NoticeListFragment.m76026Wb(bundle));
    }

    /* renamed from: Pb */
    public final void m36096Pb() {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (ConversationInfo conversationInfo : new ArrayList(this.f31185B)) {
            if (conversationInfo.getTop() >= 0) {
                arrayList.add(conversationInfo);
            }
        }
        Intent intent = new Intent(this.f31213Y, (Class<?>) ConversationTopSortFragment.class);
        intent.putParcelableArrayListExtra("listSortConversation", arrayList);
        C37442g.m153804b(getContext(), intent);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: Q3 */
    public void mo35769Q3(ConversationInfo conversationInfo) {
        this.f31224e.m107233N();
        this.f31191G.m33835P(conversationInfo);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f31185B.size(); i11++) {
            ConversationInfo conversationInfo2 = this.f31185B.get(i11);
            if (conversationInfo2.getType() != 17) {
                arrayList.add(conversationInfo2);
            }
        }
        this.f31191G.m33918z2(arrayList, this.f31209W != null);
        if (this.f31209W != null) {
            m36144tb();
        }
        this.f31185B.clear();
        this.f31185B.addAll(arrayList);
        this.f31241n.notifyDataSetChanged();
    }

    /* renamed from: Qa */
    public void m36097Qa(boolean getNoticeNoReadCount) {
        this.f31192H.m34269B(getNoticeNoReadCount);
    }

    /* renamed from: Qb */
    public void m36098Qb() {
        Intent intent = new Intent(getActivity(), (Class<?>) InvitationCodeActivity.class);
        intent.putExtra("fromWhere", InvitationCodeFragment.f59880r);
        startActivity(intent);
    }

    /* renamed from: Sa */
    public final List<ContactPersonInfo> m36100Sa(String kw2) {
        if (this.f31222c1 == 71) {
            return new ArrayList();
        }
        List<ContactPersonInfo> listM139892h0 = this.f31190F.m139892h0(kw2);
        List<ContactPersonInfo> listM98508g = C24190i.m98503i(this.f31213Y).m98508g(listM139892h0);
        int size = listM139892h0 == null ? -1 : listM139892h0.size();
        C6335d.m22919d().m23008u().mo22909i(f31170m1, kw2 + " loadSearchContact=" + size + "," + listM98508g.size());
        ArrayList arrayList = new ArrayList();
        if (listM98508g.size() > 500) {
            arrayList.addAll(listM98508g);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(listM98508g);
        List<ContactPersonInfo> listM98793N = C24207u.m98746M(getContext()).m98793N(1);
        ArrayList arrayList3 = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : listM98793N) {
            if (contactPersonInfo.isSearchResult(kw2)) {
                contactPersonInfo.setType(14);
                int iIndexOf = arrayList2.indexOf(contactPersonInfo);
                if (iIndexOf < 0) {
                    arrayList3.add(contactPersonInfo);
                } else {
                    arrayList2.remove(iIndexOf);
                }
            }
        }
        C6335d.m22919d().m23008u().mo22909i(f31170m1, kw2 + " 11loadSearchContact=" + listM98793N.size() + "," + arrayList3.size() + "," + listM98508g.size());
        arrayList.addAll(listM98508g);
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    /* renamed from: Sb */
    public void m36101Sb() {
        String str = this.f31248u;
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "updateKw = " + this.f31248u);
        if (!TextUtils.isEmpty(str)) {
            this.f31243p.setVisibility(0);
            C40496a.m164887c().m31224b(new C9335t0(str), f31180w1).mo31205b(new C9333s0(str));
            return;
        }
        this.f31243p.setVisibility(8);
        this.f31194J.clear();
        this.f31195K.clear();
        this.f31185B.clear();
        this.f31201P0.clear();
        this.f31224e.setHasMoreData(true);
        this.f31224e.m107074y();
        this.f31241n.notifyDataSetChanged();
    }

    /* renamed from: Tb */
    public final void m36103Tb() {
        ConversationAdapter conversationAdapter = this.f31241n;
        if (conversationAdapter != null) {
            conversationAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: Ua */
    public final void m36104Ua(Folders folders, NoticeInfo noticeInfo) {
        if (!C33960f.m137136l(this.f31213Y)) {
            m36057qb(noticeInfo, 1);
            return;
        }
        C19075a.m75128q().m75154d(this, folders == null ? null : folders.getUuid(), noticeInfo.getId() + "", noticeInfo.getIdCode(), new C9337u0(noticeInfo));
    }

    /* renamed from: Ub */
    public void mo36105Ub() {
        m36106Vb(this.f31248u);
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f31209W = listener;
    }

    /* renamed from: Wa */
    public final void m36107Wa() {
        m36088Lb(C8683a.f28432e);
    }

    /* renamed from: Wb */
    public final void m36108Wb(String kw2) {
        List<ConversationInfo> listM33869c1 = this.f31191G.m33869c1();
        if (listM33869c1.isEmpty()) {
            return;
        }
        ConversationInfo conversationInfoM32747H = this.f31193I.m32747H(listM33869c1, this.f31209W == null);
        if (conversationInfoM32747H != null) {
            listM33869c1.add(conversationInfoM32747H);
        }
        Iterator<ConversationInfo> it = listM33869c1.iterator();
        while (it.hasNext()) {
            m36044fa(this.f31186C, it.next(), kw2);
        }
    }

    /* renamed from: Xa */
    public void m36109Xa(ConversationInfo item) {
        if (!TextUtils.isEmpty(this.f31248u)) {
            InterfaceC0162b interfaceC0162b = this.f31209W;
            if (interfaceC0162b != null) {
                interfaceC0162b.mo914w8();
            }
            mo36105Ub();
        }
        if (item.getType() == 3) {
            ((InterfaceC19019a) C32535s.m132430b().m135168c(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74822Q(C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid())).mo160392i(new C9299f());
            m36076Fb();
            mo36105Ub();
            return;
        }
        if (item.getType() == 1 || item.getType() == 17) {
            C8768q1.m33732N0().m33809H(item.getId(), false);
            C6335d.m22919d().m23008u().mo22909i(f31170m1, "open chat single = " + item.getId());
            Intent intent = new Intent(this.f31213Y, (Class<?>) ChattingActivity.class);
            intent.putExtra("imUsername", item.getId());
            intent.putExtra(C10883e.f36843a, C10883e.f36883u);
            startActivity(intent);
            return;
        }
        if (item.getType() == 2) {
            C8768q1.m33732N0().m33809H(item.getId(), false);
            C6335d.m22919d().m23008u().mo22909i(f31170m1, "open chat group = " + item.getId());
            if (C8768q1.m33773s1(C8717g0.m33295m0(item.getId()))) {
                m36122gb(item);
                return;
            }
            Intent intent2 = new Intent(this.f31213Y, (Class<?>) ChattingActivity.class);
            intent2.putExtra("imGroupName", item.getId());
            intent2.putExtra(C10883e.f36843a, C10883e.f36883u);
            startActivity(intent2);
            return;
        }
        if (item.getType() == 4) {
            m36083Jb();
            mo36105Ub();
            return;
        }
        if (item.getType() == 6) {
            m36071Cb();
            mo36105Ub();
            return;
        }
        if (item.getType() == 7) {
            m36127ib();
            mo36105Ub();
            return;
        }
        if (item.getType() == 8 || item.getType() == 16 || item.getType() == 27 || item.getType() == 28 || item.getType() == 29) {
            C6335d.m22919d().m23008u().mo22909i(f31170m1, "showPersonInfoPage...abc-" + item.getType());
            m36078Gb(item.getId());
            mo36105Ub();
            return;
        }
        if (item.getType() == 9) {
            m36115bb(item);
            mo36105Ub();
            return;
        }
        if (item.getType() == 10) {
            m36074Eb(item);
            mo36105Ub();
            return;
        }
        if (item.getType() == 11) {
            C8768q1.m33732N0().m33809H(item.getId(), false);
            m36122gb(item);
            mo36105Ub();
            return;
        }
        if (item.getType() == 12) {
            m36079Ha(item);
            mo36105Ub();
            return;
        }
        if (item.getType() == 13) {
            m36116cb();
            return;
        }
        if (item.getType() == 14) {
            m36125hb(item);
            mo36105Ub();
            return;
        }
        if (item.getType() == 15) {
            m36072Db();
            mo36105Ub();
            return;
        }
        if (item.getType() == 18) {
            m36134mb(item, 0);
            mo36105Ub();
            return;
        }
        if (item.getType() == 33) {
            m36134mb(item, 2);
            mo36105Ub();
            return;
        }
        if (item.getType() == 20) {
            m36131kb(item);
            mo36105Ub();
            return;
        }
        if (item.getType() == 21) {
            if (item.getTagObj() instanceof ConversationFolderManager.FolderCache) {
                m36129jb(((ConversationFolderManager.FolderCache) item.getTagObj()).folder);
                return;
            }
            return;
        }
        if (item.getType() == 22) {
            startActivity(new Intent(this.f31213Y, (Class<?>) RemindBoxActivity.class));
            mo36105Ub();
            return;
        }
        if (item.getType() == 23) {
            m36082Ib();
            mo36105Ub();
            return;
        }
        if (item.getType() == 24) {
            m36069Ba(item);
            mo36105Ub();
        } else if (item.getType() == 25) {
            m36114ab(item);
            mo36105Ub();
        } else if (item.getType() == 26) {
            m36132lb();
            mo36105Ub();
        }
    }

    /* renamed from: Xb */
    public final void m36110Xb(String kw2) {
        if (this.f31202Q) {
            this.f31199O.postDelayed(new RunnableC9330r(), 50L);
            if (!this.f31224e.m107071v() && this.f31194J.isEmpty() && this.f31185B.isEmpty() && C33960f.m137131g(this.f31201P0)) {
                this.f31234j.setVisibility(0);
                this.f31236k.setVisibility(8);
                this.f31238l.setText(C25727R.string.common_no_search_result);
                this.f31238l.setVisibility(0);
            } else {
                this.f31238l.setVisibility(8);
            }
        } else {
            this.f31224e.m107075z(false, null);
            m36142sb(kw2);
        }
        this.f31241n.notifyDataSetChanged();
    }

    /* renamed from: Ya */
    public void m36111Ya(boolean hasFocus) {
        if (hasFocus) {
            mo36093Oa(this.f31248u);
            C8719g2.m33401f().m33414r();
        }
    }

    /* renamed from: Za */
    public boolean mo36113Za(ConversationInfo conversationInfo) {
        Intent intent = new Intent(this.f31213Y, (Class<?>) ConversationListEditFragment.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36883u);
        if (conversationInfo != null) {
            intent.putExtra("selected_conversation_info", conversationInfo);
        }
        C37442g.m153804b(getContext(), intent);
        return true;
    }

    /* renamed from: ab */
    public final void m36114ab(ConversationInfo info) {
        C37442g.m153804b(getContext(), new Intent(this.f31213Y, (Class<?>) ApprovalFragment.class));
    }

    /* renamed from: bb */
    public final void m36115bb(ConversationInfo message) {
        startActivity(new Intent(this.f31213Y, (Class<?>) AtMeActivity.class));
        this.f31192H.m34273G(message.getId());
    }

    /* renamed from: cb */
    public final void m36116cb() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36883u);
        C8107h.m31046a(getContext(), ContactsFragment.class, bundle);
        C24204b.m98733o();
    }

    /* renamed from: ea */
    public void mo36118ea(View itemContact) {
        this.f31224e.addHeaderView(itemContact);
    }

    /* renamed from: eb */
    public final void m36119eb(ChatCourseInfo chatCourseInfo) {
        Intent intent = new Intent(this.f31213Y, (Class<?>) CourseChatActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36883u);
        intent.putExtra("chatCourseInfo", chatCourseInfo);
        intent.putExtra("imGroupName", chatCourseInfo.getChatid() + "");
        startActivity(intent);
    }

    /* renamed from: fb */
    public final void m36120fb(ConversationInfo item) {
        Intent intent = new Intent(this.f31213Y, (Class<?>) CourseChatActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36883u);
        intent.putExtra("imGroupName", C8717g0.m33295m0(item.getId()).m693e() + "");
        startActivity(intent);
    }

    /* renamed from: ga */
    public void mo36121ga(ConversationInfo conversationInfo) {
        this.f31186C.add(0, conversationInfo);
    }

    /* renamed from: ha */
    public final void m36124ha() {
        SwipeListView2 swipeListView2 = this.f31224e;
        if (swipeListView2 == null) {
            return;
        }
        ConversationNotificationHeaderView conversationNotificationHeaderView = this.f31229g1;
        if (conversationNotificationHeaderView == null) {
            this.f31229g1 = new ConversationNotificationHeaderView(getContext());
        } else {
            swipeListView2.removeHeaderView(conversationNotificationHeaderView);
        }
        this.f31224e.addHeaderView(this.f31229g1);
        this.f31217a0 = true;
        ViewGroup viewGroup = this.f31221c0;
        if (viewGroup != null) {
            this.f31224e.removeHeaderView(viewGroup);
            mo36118ea(this.f31221c0);
        }
        this.f31229g1.f34007a.setOnClickListener(new ViewOnClickListenerC9305h());
        this.f31229g1.f34008b.setOnClickListener(new ViewOnClickListenerC9308i());
    }

    /* renamed from: hb */
    public final void m36125hb(ConversationInfo info) {
        Intent intent = new Intent(this.f31213Y, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("useClientTool", 1);
        intent.putExtra("title", " ");
        intent.putExtra("url", C21883s.m87290v4());
        startActivity(intent);
        if (info.getUnReadCount() > 0) {
            this.f31192H.m34286o(ConversationInfo.convertToMessageSpeciesType(info.getType()));
        }
    }

    /* renamed from: ia */
    public final void m36126ia() {
        try {
            final View viewInflate = LayoutInflater.from(this.f31213Y).inflate(C8207R.layout.header_pc_login_status, (ViewGroup) null);
            this.f31221c0.addView(viewInflate, 0);
            final TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_login_status);
            MutableLiveData<List<DeviceInfo>> mutableLiveDataM33409h = C8719g2.m33401f().m33409h();
            m36148vb(mutableLiveDataM33409h.getValue(), viewInflate, textView);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.z1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ConversationListFragment.m36047l9(this.f33419a, view);
                }
            });
            mutableLiveDataM33409h.observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.chat.ui.a2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f32960a.m36148vb((List) obj, viewInflate, textView);
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f31170m1, "addPCStatusHeaderView e = " + e11);
        }
    }

    /* renamed from: ib */
    public final void m36127ib() {
        startActivity(new Intent(this.f31213Y, (Class<?>) GroupMessageActivity.class));
    }

    /* renamed from: ja */
    public final void m36128ja() {
        CircleProgressBar circleProgressBar = new CircleProgressBar(this.f31213Y);
        this.f31240m = circleProgressBar;
        circleProgressBar.setVisibility(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) C6514d.m23592a(this.f31213Y, 18.0f), (int) C6514d.m23592a(this.f31213Y, 18.0f));
        layoutParams.gravity = 16;
        layoutParams.rightMargin = (int) C6514d.m23592a(this.f31213Y, 6.0f);
        this.f31246s.getTitleLayout().addView(this.f31240m, 0, layoutParams);
    }

    /* renamed from: ka */
    public final void m36130ka(Resource resource) {
        if (resource != null) {
            C6335d.m22919d().m23008u().mo22909i(f31170m1, "addResource2RecentUse = " + resource.getKey());
            C20740h.m82046l().m82057k(getContext(), resource);
        }
    }

    /* renamed from: ma */
    public void m36133ma() {
        this.f31184A.setSearchText(getString(C8207R.string.pcenter_message_search));
        this.f31224e.addHeaderView(this.f31184A);
    }

    /* renamed from: mb */
    public final void m36134mb(ConversationInfo info, int fromCode) {
        if (info == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "openValidatePage." + fromCode);
        C24204b.m98739t();
        if (this.f31192H != null && info.getUnReadCount() > 0) {
            this.f31192H.m34286o(ConversationInfo.convertToMessageSpeciesType(info.getType()));
        }
        FragmentActivity fragmentActivity = this.f31213Y;
        if ((fragmentActivity instanceof InterfaceC2923f) && (fragmentActivity instanceof InterfaceC2922e) && !C3189b.m5486a(getContext())) {
            Bundle bundle = new Bundle();
            bundle.putInt(CommentValudateMsgFragment.f50712K, fromCode);
            ((InterfaceC2923f) this.f31213Y).mo4108a1().m22179j9(CommentValudateMsgFragment.m56535sa(bundle));
            return;
        }
        Intent intent = new Intent(this.f31213Y, (Class<?>) CommentValidateMsgActivity.class);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(CommentValudateMsgFragment.f50712K, fromCode);
        intent.putExtra("args", bundle2);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: n6 */
    public void mo35772n6(ConversationInfo conversationInfo, boolean isMark) {
        this.f31224e.m107233N();
        if (conversationInfo == null || TextUtils.isEmpty(conversationInfo.getId())) {
            return;
        }
        this.f31191G.m33809H(conversationInfo.getId(), isMark);
        if (!isMark && conversationInfo.getEmConversation() != null && conversationInfo.getEmConversation().m682b() != null) {
            this.f31191G.m33850T1(conversationInfo.getEmConversation().m682b());
        }
        mo36105Ub();
    }

    /* renamed from: na */
    public final void m36135na(NoticeInfo noticeInfo) {
        this.f31253z.m77472g(noticeInfo.getId() + "", noticeInfo.getIdCode(), noticeInfo.getUuid()).observe(this, new C9345y0(noticeInfo));
    }

    /* renamed from: oa */
    public final void m36136oa() {
        this.f31230h.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_toolbar_plus_24dp, 0, 0, 0);
        this.f31232i.setCompoundDrawablesWithIntrinsicBounds(C16970h.m65785g(this.f31213Y, C8207R.drawable.icon_clear_unread), 0, 0, 0);
        this.f31184A.m87451a(C16970h.m65784f());
        this.f31205T.setBackgroundResource(C16970h.m65785g(this.f31213Y, C8207R.color.background));
        this.f31243p.setBackgroundResource(C16970h.m65785g(this.f31213Y, C8207R.color.background));
        this.f31226f.setTextColor(C16970h.m65782d(this.f31213Y, C8207R.color.CommentTextColor));
        this.f31224e.setThemeMode(C16970h.m65784f());
    }

    @Subscribe
    public void onDeleteConversationEvent(C32564n event) {
        if (TextUtils.isEmpty(this.f31248u)) {
            return;
        }
        m36144tb();
    }

    /* renamed from: qa */
    public void mo36138qa() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f31209W != null) {
            return;
        }
        if (C22761c0.m91313c(getContext())) {
            m36140rb();
        } else {
            if (((Boolean) C22775j0.m91366e(getContext(), f31169F1, Boolean.FALSE)).booleanValue() || this.f31217a0) {
                return;
            }
            m36124ha();
        }
    }

    /* renamed from: sa */
    public void mo36141sa() {
        int iM136149w = C33659h.m136085t(this.f31213Y).m136149w();
        List<ConversationInfo> list = this.f31185B;
        int unReadCount = 0;
        if (list != null) {
            for (ConversationInfo conversationInfo : list) {
                if (conversationInfo.getType() != 3 && conversationInfo.getType() != 2 && conversationInfo.getType() != 1 && (unReadCount = conversationInfo.getUnReadCount()) > 0) {
                    break;
                }
            }
        }
        int i11 = this.f31214Y0;
        if (i11 <= 0 && unReadCount <= 0) {
            C6518a.m23606k(this.f31213Y, getString(C8207R.string.message_tip_no_unread)).m23623s();
            return;
        }
        if (i11 <= 0) {
            if (i11 > 0 || unReadCount <= 0) {
                return;
            }
            m36070Bb(getString(C8207R.string.message_tip_clear_all_unread), new C9285a0());
            return;
        }
        if (iM136149w > 0 && i11 > iM136149w) {
            m36070Bb(getString(C8207R.string.message_tip_clear_all_unread), new C9340w());
            return;
        }
        if (unReadCount > 0 && i11 == iM136149w) {
            m36070Bb(getString(C8207R.string.message_tip_clear_notice_unread), new C9342x());
        } else if (i11 != iM136149w || unReadCount > 0) {
            m36070Bb(getString(C8207R.string.message_tip_clear_all_unread), new C9346z());
        } else {
            m36070Bb(getString(C8207R.string.message_tip_clear_notice_unread), new C9344y());
        }
    }

    /* renamed from: ta */
    public void m36143ta(final ConversationFolderManager.FolderCache folderCache) {
        ArrayList<ConversationInfo> arrayList;
        if (folderCache == null || (arrayList = folderCache.conversionInfoList) == null || arrayList.isEmpty()) {
            return;
        }
        C40496a.m164887c().m31224b(new C9323n0(folderCache), f31178u1).mo31205b(new C9321m0());
    }

    /* renamed from: tb */
    public final void m36144tb() {
        int i11 = this.f31222c1;
        if (i11 == 70 || i11 == 71) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "searchMessageRecord.聊天记录.");
        this.f31187C0.m38365k(this, this.f31248u).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.y1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ConversationListFragment.m36046k9(this.f33414a, (List) obj);
            }
        });
    }

    /* renamed from: ua */
    public void m36145ua(final ConversationFolderManager.FolderCache folderCache) {
        ArrayList<ConversationInfo> arrayList;
        if (folderCache == null || (arrayList = folderCache.conversionInfoList) == null || arrayList.isEmpty()) {
            return;
        }
        C40496a.m164887c().m31224b(new C9327p0(folderCache), f31178u1).mo31205b(new C9325o0());
    }

    @Subscribe(priority = 10, threadMode = ThreadMode.POSTING)
    public void updateConversation(C32561l0 updateConversationEvent) {
        this.f31199O.post(new RunnableC9303g0());
        if (this.f31209W == null) {
            try {
                EventBus.getDefault().cancelEventDelivery(updateConversationEvent);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateConversationInfo(C32563m0 event) {
        this.f31199O.removeMessages(2);
        this.f31199O.sendEmptyMessageDelayed(2, 500L);
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.MAIN)
    public void updateUnReadMsgCount(final C32577t0 event) {
        if (this.f31209W == null) {
            this.f31214Y0 = event.m132480b();
        }
    }

    /* renamed from: vb */
    public final void m36148vb(List<DeviceInfo> deviceList, View headerPCLoginStatusView, TextView tv2) {
        if (deviceList == null || deviceList.isEmpty()) {
            C6784m.m24779o(headerPCLoginStatusView, false);
            return;
        }
        String strM33404j = C8719g2.m33404j(deviceList);
        C6784m.m24779o(headerPCLoginStatusView, !TextUtils.isEmpty(strM33404j));
        C6784m.m24777m(tv2, strM33404j);
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "登录设备状态更新: " + strM33404j);
    }

    /* renamed from: wa */
    public final List<ConversationInfo> m36149wa(List<ContactPersonInfo> listPersonInfo, boolean fromSearch) {
        ConversationInfo conversationInfoM33883i0;
        ArrayList arrayList = new ArrayList();
        List<ConversationInfo> list = this.f31186C;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(this.f31186C);
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                ConversationInfo conversationInfo = (ConversationInfo) arrayList2.get(i11);
                if (conversationInfo.getType() == 1) {
                    arrayList.add(conversationInfo.getId());
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (listPersonInfo != null && listPersonInfo.size() > 0) {
            for (int i12 = 0; i12 < listPersonInfo.size(); i12++) {
                ContactPersonInfo contactPersonInfo = listPersonInfo.get(i12);
                if (!arrayList.contains(contactPersonInfo.getUid()) && (conversationInfoM33883i0 = this.f31191G.m33883i0(contactPersonInfo, fromSearch)) != null) {
                    arrayList3.add(conversationInfoM33883i0);
                }
            }
        }
        return arrayList3;
    }

    /* renamed from: wb */
    public final void m36150wb(NoticeInfo noticeInfo) {
        this.f31253z.m77463P(noticeInfo.getId() + "", noticeInfo.getUuid(), noticeInfo.getIdCode()).observe(this, new C9343x0(noticeInfo));
    }

    /* renamed from: xb */
    public void m36151xb(NoticeInfo info) {
        f31178u1.execute(new RunnableC9347z0(info));
    }

    /* renamed from: ya */
    public void m36152ya() {
        startActivity(new Intent(this.f31213Y, (Class<?>) GroupNameEditActivity.class));
        C24204b.m98736q();
    }

    /* renamed from: zb */
    public void m36155zb(String msg, InterfaceC24110v operable) {
        CustomerDialog customerDialog = new CustomerDialog(this.f31213Y);
        customerDialog.m24858C(msg);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.message_btn_no_clear, new DialogInterfaceOnClickListenerC9288b0());
        customerDialog.m24867L(C8207R.string.message_btn_clear, new DialogInterfaceOnClickListenerC9291c0(operable));
        customerDialog.show();
    }

    /* renamed from: Ma */
    private boolean m36024Ma(ConversationInfo conversationInfo, String kw2) {
        if (!TextUtils.isEmpty(kw2)) {
            if (conversationInfo.getTitle() == null || !conversationInfo.getTitle().contains(kw2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m36045j9(ConversationListFragment conversationListFragment, View view) {
        conversationListFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        conversationListFragment.m36107Wa();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m36047l9(ConversationListFragment conversationListFragment, View view) {
        conversationListFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        conversationListFragment.f31227f1 = true;
        C8719g2.m33407q(conversationListFragment.getContext());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m36049m9(ConversationListFragment conversationListFragment, List list) {
        conversationListFragment.getClass();
        if (list != null && !list.isEmpty()) {
            if (conversationListFragment.f31185B == null) {
                conversationListFragment.f31185B = Collections.synchronizedList(new ArrayList());
            }
            if (conversationListFragment.f31185B.size() > 10) {
                C6335d.m22919d().m23008u().mo22909i(f31170m1, "loadCacheList... return = " + conversationListFragment.f31185B.size());
                return;
            }
            C6784m.m24779o(conversationListFragment.f31243p, false);
            C6784m.m24779o(conversationListFragment.f31240m, false);
            conversationListFragment.f31226f.setText(conversationListFragment.getString(C8207R.string.message_communication));
            conversationListFragment.f31185B.addAll(list);
            conversationListFragment.f31241n.notifyDataSetChanged();
            conversationListFragment.f31224e.m107125i();
            C6335d.m22919d().m23008u().mo22909i(f31170m1, "loadCacheList finish" + conversationListFragment.f31185B.size());
        }
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m36050n9(ConversationListFragment conversationListFragment, NoticeInfo noticeInfo, Folders folders) {
        conversationListFragment.getClass();
        if (noticeInfo.getFolderId() != 0) {
            Folders foldersM136035n = conversationListFragment.f31250w.m136035n(noticeInfo.getFolderId() + "");
            if (foldersM136035n != null) {
                foldersM136035n.setNoticeCount(foldersM136035n.getNoticeCount() - 1);
                if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
                    foldersM136035n.setNoReadCount(foldersM136035n.getNoReadCount() - 1);
                }
                conversationListFragment.f31250w.m136038q(foldersM136035n);
            }
        }
        if (folders != null) {
            folders.setNoticeCount(folders.getNoticeCount() + 1);
            if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
                folders.setNoReadCount(folders.getNoReadCount() + 1);
            }
            conversationListFragment.f31250w.m136038q(folders);
        }
    }

    /* renamed from: p9 */
    public static /* synthetic */ void m36054p9(ConversationListFragment conversationListFragment, View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        conversationListFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C8717g0.m33312u0(conversationListFragment.getContext()).m33371w1();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: A2 */
    public void mo35765A2(ConversationFolder folder) {
        m36129jb(folder);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: E7 */
    public void mo35767E7(final ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 21) {
            ConversationFolderManager.FolderCache folderCache = (ConversationFolderManager.FolderCache) conversationInfo.getTagObj();
            if (folderCache != null) {
                Intent intent = new Intent(this.f31213Y, (Class<?>) CreateConversationFolderActivity.class);
                intent.putExtra("conversationFolder", folderCache.folder);
                startActivity(intent);
            }
            this.f31224e.m107233N();
            return;
        }
        Intent intent2 = new Intent(this.f31213Y, (Class<?>) MoveConversationFolderActivity.class);
        intent2.putExtra("conversationInfo", conversationInfo);
        Parcelable tagObj = conversationInfo.getTagObj();
        if (tagObj instanceof ConversationFolder) {
            intent2.putExtra("curFolderId", ((ConversationFolder) tagObj).getId());
        } else {
            intent2.putExtra("curFolderId", "0");
        }
        startActivity(intent2);
        this.f31224e.m107233N();
    }

    /* renamed from: Fb */
    public final void m36076Fb() {
        if (!C40551a.m164958a(getContext()) && !C3189b.m5486a(getContext())) {
            m36094Ob();
        } else {
            m36091Nb("showNotice");
        }
        C24204b.m98737r();
        m36130ka(C21247q.m83926h());
    }

    /* renamed from: Gb */
    public final void m36078Gb(String uid) {
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "showPersonInfoPage...");
        String uid2 = AccountManager.m97946E().m97969F().getUid();
        if (!TextUtils.isEmpty(uid2)) {
            if (uid.contains(uid2 + "/")) {
                uid = uid2;
            }
        }
        startActivity(C24702w.m101055b(getContext(), null, uid));
    }

    @Override // am.InterfaceC0166f
    /* renamed from: I1 */
    public void mo928I1(final String kw2, final int range) {
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "range = " + range);
        mo925N8(kw2);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: L3 */
    public void mo35768L3(Parcelable parcelable) {
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "onClickExpand..");
        if (parcelable instanceof ConversationInfo) {
            ConversationInfo conversationInfo = (ConversationInfo) parcelable;
            if (!C33960f.m137131g(this.f31185B)) {
                for (int i11 = 0; i11 < this.f31185B.size(); i11++) {
                    ConversationInfo conversationInfo2 = this.f31185B.get(i11);
                    if (conversationInfo2 instanceof ConversationInfo) {
                        ConversationInfo conversationInfo3 = conversationInfo2;
                        if (conversationInfo3.getType() != conversationInfo.getType()) {
                            continue;
                        } else {
                            if (conversationInfo3.getType() == 30 && !C33960f.m137131g(this.f31196L)) {
                                this.f31216Z0 = true;
                                C6335d.m22919d().m23008u().mo22909i(f31170m1, "TYPE_SEARCH_EXPAND.. = " + this.f31196L.size());
                                this.f31185B.remove(parcelable);
                                this.f31185B.addAll(i11, this.f31196L);
                                this.f31196L.clear();
                                this.f31241n.notifyDataSetChanged();
                                return;
                            }
                            if (conversationInfo3.getType() == 301 && !C33960f.m137131g(this.f31197M)) {
                                C6335d.m22919d().m23008u().mo22909i(f31170m1, "TYPE_SEARCH_EXPAND_GROUP.. = " + this.f31197M.size());
                                this.f31218a1 = true;
                                this.f31185B.remove(parcelable);
                                this.f31185B.addAll(i11, this.f31197M);
                                this.f31197M.clear();
                                this.f31241n.notifyDataSetChanged();
                                return;
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        if (parcelable instanceof SearchResultLabel) {
            this.f31220b1 = true;
            if (!C33960f.m137131g(this.f31201P0) && !C33960f.m137131g(this.f31208V0)) {
                for (int i12 = 0; i12 < this.f31201P0.size(); i12++) {
                    Parcelable parcelable2 = this.f31201P0.get(i12);
                    if ((parcelable2 instanceof SearchResultLabel) && TextUtils.isEmpty(((SearchResultLabel) parcelable2).getLabel())) {
                        this.f31201P0.remove(parcelable);
                        this.f31201P0.addAll(i12, this.f31208V0);
                        this.f31208V0.clear();
                        this.f31241n.notifyDataSetChanged();
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: Nb */
    public final void m36091Nb(String tag) {
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "toNoticeActivity..." + tag);
        Intent intent = new Intent(this.f31213Y, (Class<?>) NoticeListActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36883u);
        intent.addFlags(268435456);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.main.C16970h.a
    /* renamed from: O1 */
    public void mo36092O1() {
        m36136oa();
        ConversationAdapter conversationAdapter = this.f31241n;
        if (conversationAdapter != null) {
            conversationAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: Oa */
    public void mo36093Oa(final String kw2) {
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "loadDatas....");
        f31183z1 = false;
        C8717g0.m33312u0(this.f31213Y).m33363q1();
        if (this.f31209W != null && this.f31207V) {
            this.f31224e.m107073x(false);
        }
        m36097Qa(true);
        this.f31192H.m34271D();
        if (ConversationFolderManager.f28306h == null) {
            ConversationFolderManager conversationFolderManagerM32731F = ConversationFolderManager.m32731F(this.f31213Y);
            this.f31193I = conversationFolderManagerM32731F;
            conversationFolderManagerM32731F.m32756Q();
        }
        m36106Vb(kw2);
        if (this.f31207V) {
            this.f31207V = false;
            m36077Ga();
        }
    }

    /* renamed from: Rb */
    public final void m36099Rb() {
        C40496a.m164887c().m31224b(new C9301f1(), f31178u1).execute();
    }

    /* renamed from: Vb */
    public void m36106Vb(final String kw2) {
        if (!C26119y.m106919e0(getContext())) {
            if (C8104e.m30969l().m30985s()) {
                C6335d.m22919d().m23008u().mo22909i(f31170m1, "updateMessage...appBackground");
                return;
            }
            if (this.f31224e != null) {
                if (!this.f31203R && System.currentTimeMillis() - this.f31204S >= 300) {
                    if (this.f31209W != null && TextUtils.isEmpty(kw2)) {
                        return;
                    }
                    this.f31203R = true;
                    m36137pa();
                    C6335d.m22919d().m23008u().mo22905d(f31170m1, "startLoad...");
                    if (!TextUtils.isEmpty(kw2) && !this.f31202Q) {
                        this.f31224e.m107074y();
                    }
                    InterfaceC40497b<List<ConversationInfo>> interfaceC40497b = this.f31210W0;
                    if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
                        this.f31210W0.cancel();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    InterfaceC40497b<List<ConversationInfo>> interfaceC40497bM31224b = C40496a.m164887c().m31224b(new C9317l(kw2, jCurrentTimeMillis), f31179v1);
                    this.f31210W0 = interfaceC40497bM31224b;
                    interfaceC40497bM31224b.mo31205b(new C9320m(jCurrentTimeMillis, kw2));
                    return;
                }
                this.f31199O.removeMessages(1);
                this.f31199O.sendEmptyMessageDelayed(1, 200L);
            }
        }
    }

    /* renamed from: Yb */
    public <T extends View> T m36112Yb(View view, int i11) {
        return (T) C6783l.m24761k(view, i11);
    }

    @Override // am.InterfaceC0166f
    /* renamed from: d1 */
    public void mo929d1(int range) {
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "onSelectRange = " + range);
        FragmentActivity fragmentActivity = this.f31213Y;
        if ((fragmentActivity instanceof InterfaceC2923f) && (fragmentActivity instanceof InterfaceC2922e) && !C3189b.m5486a(getContext())) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            ConversationSearchMainFragment conversationSearchMainFragment = new ConversationSearchMainFragment();
            arguments.putInt(C0164d.f693a, range);
            conversationSearchMainFragment.setArguments(arguments);
            ((InterfaceC2923f) this.f31213Y).mo4108a1().m22179j9(conversationSearchMainFragment);
            return;
        }
        Intent intent = new Intent(this.f31213Y, (Class<?>) ConversationSearchActivity.class);
        intent.putExtra(C0164d.f693a, range);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: d6 */
    public void mo35770d6(final ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 21) {
            new CustomerDialog(this.f31213Y).m24858C(getString(C8207R.string.comment_delete_folder_message)).m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC9309i0(conversationInfo)).show();
        } else {
            new CustomerDialog(this.f31213Y).m24883z(C8207R.string.conversation_delete).m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC9312j0(conversationInfo)).show();
        }
    }

    /* renamed from: db */
    public final void m36117db(ConversationInfo item) {
        ChatCourseInfo chatCourseInfo = item.getChatCourseInfo();
        if (chatCourseInfo == null) {
            return;
        }
        if (TextUtils.isEmpty(chatCourseInfo.getChatid())) {
            Intent intent = new Intent(this.f31213Y, (Class<?>) LargeCourseMessageActivity.class);
            intent.putExtra("chatCourseInfo", chatCourseInfo);
            startActivity(intent);
            return;
        }
        m36119eb(chatCourseInfo);
    }

    /* renamed from: gb */
    public final void m36122gb(ConversationInfo item) {
        if (TextUtils.isEmpty(C8717g0.m33295m0(item.getId()).m693e())) {
            startActivity(new Intent(this.f31213Y, (Class<?>) LargeCourseMessageActivity.class));
        } else {
            m36120fb(item);
        }
    }

    /* renamed from: jb */
    public final void m36129jb(ConversationFolder folder) {
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "openListInFolder...");
        MobclickAgent.onEvent(getContext(), "openMessageFolder");
        FragmentActivity fragmentActivity = this.f31213Y;
        if ((fragmentActivity instanceof InterfaceC2923f) && (fragmentActivity instanceof InterfaceC2922e)) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("folder", folder);
            ConversationListInFolderFragment conversationListInFolderFragment = new ConversationListInFolderFragment();
            conversationListInFolderFragment.setArguments(bundle);
            ((InterfaceC2923f) this.f31213Y).mo4108a1().m22179j9(conversationListInFolderFragment);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("folder", folder);
        Intent intent = new Intent(this.f31213Y, (Class<?>) ConversationListInFolderActivity.class);
        intent.putExtras(bundle2);
        startActivity(intent);
    }

    /* renamed from: kb */
    public final void m36131kb(ConversationInfo message) {
        MessageSpecies messageSpecies = (MessageSpecies) message.getTagObj2();
        if (messageSpecies == null) {
            return;
        }
        messageSpecies.setNoRead(0);
        Intent intent = new Intent(this.f31213Y, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("useClientTool", messageSpecies.getToolbarType());
        intent.putExtra("title", "");
        intent.putExtra("url", messageSpecies.getMessageListUrl());
        startActivity(intent);
    }

    /* renamed from: lb */
    public final void m36132lb() {
        AccountManager.m97946E().m98008Y0(this, new C9302g());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: m2 */
    public void mo35771m2(ConversationInfo conversationInfo) {
        m36096Pb();
        this.f31224e.m107233N();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f31185B = Collections.synchronizedList(new ArrayList());
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f31222c1 = arguments.getInt(C0164d.f697c, 0);
            this.f31223d1 = arguments.getInt(C10883e.f36843a);
            ArrayList parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
            if (parcelableArrayList != null) {
                if (this.f31225e1 == null) {
                    this.f31225e1 = Collections.synchronizedList(new ArrayList());
                }
                this.f31225e1.clear();
                this.f31225e1.addAll(parcelableArrayList);
            }
            this.f31246s.setVisibility(8);
        }
        if (this.f31209W == null) {
            m36133ma();
            LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this.f31213Y).inflate(C8207R.layout.header_common_use2, (ViewGroup) null);
            this.f31221c0 = linearLayout;
            ((TextView) linearLayout.findViewById(C8207R.id.tv_content)).setText(getString(C8207R.string.message_contact));
            ((CircleImageView) this.f31221c0.findViewById(C8207R.id.iv_icon)).setImageResource(C8207R.drawable.ic_message_contact);
            this.f31221c0.setOnClickListener(new ViewOnClickListenerC9331r0());
            mo36118ea(this.f31221c0);
            View viewInflate = LayoutInflater.from(this.f31213Y).inflate(C8207R.layout.header_message_not_login, (ViewGroup) null);
            this.f31219b0 = viewInflate;
            viewInflate.findViewById(C8207R.id.tv_reLogin).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.u1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    ConversationListFragment.m36054p9(this.f33340a, view);
                }
            });
            this.f31221c0.addView(this.f31219b0, 0);
            m36126ia();
            m36137pa();
        }
        ConversationAdapter conversationAdapter = new ConversationAdapter(this.f31213Y, this.f31185B);
        this.f31241n = conversationAdapter;
        conversationAdapter.m35758k(this);
        this.f31241n.m35762o(this.f31235j1);
        this.f31241n.m35761n(this.f31237k1);
        this.f31241n.m35757j(this.f31215Z);
        if (this.f31209W != null) {
            this.f31241n.m35763p(true);
        }
        this.f31224e.setAdapter((BaseAdapter) this.f31241n);
        this.f31224e.setOnItemClickListener(new C9292c1());
        AdapterView.OnItemLongClickListener onItemLongClickListener = this.f31224e.getOnItemLongClickListener();
        if (this.f31209W == null) {
            this.f31224e.setOnItemLongClickListener(new C9307h1(onItemLongClickListener));
            this.f31224e.setOpenLongClickMod(true);
            this.f31224e.m107075z(true, null);
        } else {
            C24169d.m98307S(getContext()).m98376t0(this, this.f31212X0);
        }
        this.f31224e.setOnScrollListener(new C9310i1());
        this.f31246s.setOnClickListener(new ViewOnClickListenerC9313j1());
        if (this.f31209W == null) {
            this.f31243p.setVisibility(0);
        }
        EventBus.getDefault().register(this);
        this.f31226f.setText(C8207R.string.message_receive_data_message);
        if (C19064d.m74961a().m74963c() && (getActivity() instanceof MainTabActivity)) {
            C19064d.m74961a().m74964d(0);
            m36094Ob();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        NoticeInfo noticeInfo;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3) {
            if (resultCode == -1) {
                this.f31241n.notifyDataSetChanged();
                return;
            }
            return;
        }
        int id2 = 0;
        if (requestCode == 4) {
            if (resultCode == -1 && data != null) {
                ConversationInfo conversationInfo = (ConversationInfo) data.getParcelableExtra("conversationInfo");
                boolean booleanExtra = data.getBooleanExtra("in", false);
                if (conversationInfo != null) {
                    if (booleanExtra) {
                        this.f31193I.m32763X(conversationInfo);
                        mo36105Ub();
                        return;
                    } else {
                        this.f31193I.m32759T(conversationInfo);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (requestCode == 20) {
            if (resultCode == -1 && data != null && (noticeInfo = (NoticeInfo) C12265d.m47318b().m47321d("notice")) != null) {
                C12265d.m47318b().m47320c("notice");
                if (this.f31201P0 != null) {
                    while (id2 < this.f31201P0.size()) {
                        Parcelable parcelable = this.f31201P0.get(id2);
                        if ((parcelable instanceof NoticeInfo) && ((NoticeInfo) parcelable).equals(noticeInfo)) {
                            this.f31201P0.remove(id2);
                            this.f31201P0.add(id2, noticeInfo);
                            this.f31241n.notifyDataSetChanged();
                            return;
                        }
                        id2++;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 22) {
            if (resultCode == -1) {
                final NoticeInfo noticeInfo2 = (NoticeInfo) C12265d.m47318b().m47321d("noticeInfo");
                if (noticeInfo2 != null) {
                    C12265d.m47318b().m47320c("noticeInfo");
                }
                final Folders folders = (Folders) data.getParcelableExtra("folder");
                if (noticeInfo2 != null) {
                    new Thread(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.w1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ConversationListFragment.m36050n9(this.f33369a, noticeInfo2, folders);
                        }
                    }).start();
                    if (folders != null) {
                        id2 = folders.getId();
                    }
                    noticeInfo2.setFolderId(id2);
                    m36084Ka(noticeInfo2);
                    m36104Ua(folders, noticeInfo2);
                    C6518a.m23606k(this.f31213Y, "操作成功").m23623s();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 58 && resultCode == -1 && data != null) {
            m36013Da(this.f31225e1, data.getParcelableArrayListExtra("content"), data.getParcelableArrayListExtra(C41240a.f149751n));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnRight) {
            mo36080Hb(v11);
        } else if (v11 == this.f31228g) {
            this.f31213Y.onBackPressed();
        } else if (v11 == this.f31247t) {
            this.f31224e.setSelection(0);
        } else if (v11.getId() == C8207R.id.btnRight2) {
            mo36141sa();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "onCreate");
        this.f31213Y = getActivity();
        this.f31242o = getLoaderManager();
        this.f31190F = C35189c.m139842N(this.f31213Y);
        this.f31191G = C8768q1.m33733O0(this.f31213Y);
        this.f31192H = new C8814z2(this.f31213Y);
        this.f31215Z = new C24183b(getContext());
        this.f31249v = C33659h.m136085t(this.f31213Y);
        this.f31250w = C33655d.m136028m(this.f31213Y);
        this.f31251x = C33660i.m136161l(this.f31213Y);
        this.f31252y = C19073m.m75081t(this.f31213Y);
        this.f31253z = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        mo36081Ia();
        ((NotificationManager) this.f31213Y.getSystemService("notification")).cancelAll();
        this.f31199O = new HandlerC9338v();
        m36099Rb();
        this.f31187C0 = (MessageSearchViewModel) new ViewModelProvider(this).get(MessageSearchViewModel.class);
        AccountManager.m97946E().m98021l(this, this.f31239l1);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_message_merge, (ViewGroup) null);
        SearchBar searchBar = (SearchBar) inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f31184A = searchBar;
        searchBar.setMode(C16970h.m65784f());
        m36020Ja(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C16970h.m65790m(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        AccountManager.m97946E().m97972G0(this.f31239l1);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f31199O.removeCallbacksAndMessages(null);
        this.f31191G.m33912x2(null);
        EventBus.getDefault().unregister(this);
        this.f31215Z.m98438q();
    }

    @Subscribe
    public void onDoubleClickMessageIcon(C32566o event) {
        if (getUserVisibleHint()) {
            m36089Mb();
        }
    }

    @Subscribe
    public void onLoadPersonFinished(C32582w event) {
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "onLoadPersonFinished");
        this.f31199O.removeMessages(1);
        this.f31199O.sendEmptyMessage(1);
    }

    @Subscribe
    public void onNoticeOper(C33982d noticeOperEvent) {
        NoticeInfo noticeInfoM137261a = noticeOperEvent.m137261a();
        if (noticeOperEvent.m137262b() == 1) {
            List<Parcelable> list = this.f31201P0;
            if (list != null) {
                for (Parcelable parcelable : list) {
                    if (parcelable instanceof NoticeInfo) {
                        NoticeInfo noticeInfo = (NoticeInfo) parcelable;
                        if (noticeInfo.getId() == noticeInfoM137261a.getId()) {
                            this.f31201P0.remove(noticeInfo);
                            this.f31241n.notifyDataSetChanged();
                            return;
                        }
                    }
                }
                return;
            }
            return;
        }
        if (noticeOperEvent.m137262b() == 2 && this.f31201P0 != null) {
            for (int i11 = 0; i11 < this.f31201P0.size(); i11++) {
                Parcelable parcelable2 = this.f31201P0.get(i11);
                if ((parcelable2 instanceof NoticeInfo) && ((NoticeInfo) parcelable2).getId() == noticeInfoM137261a.getId()) {
                    this.f31201P0.remove(i11);
                    this.f31201P0.add(i11, noticeInfoM137261a);
                    this.f31241n.notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f31200P = true;
        this.f31224e.m107233N();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String strM66065R5;
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "onResume");
        if (getActivity() instanceof MainTabActivity) {
            strM66065R5 = ((MainTabActivity) getActivity()).m66065R5();
        } else {
            strM66065R5 = "";
        }
        m36090Na(strM66065R5);
        if (Objects.equals(strM66065R5, MainTabActivity.f60736U) || TextUtils.isEmpty(strM66065R5)) {
            this.f31200P = false;
            mo36093Oa(this.f31248u);
            mo36138qa();
        }
        if (isVisible()) {
            C8719g2.m33401f().m33416t(this.f31227f1);
            this.f31227f1 = false;
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    /* renamed from: pa */
    public void m36137pa() {
        if (C8717g0.m33312u0(getContext()).m33351V0()) {
            C6784m.m24778n(this.f31219b0, 0);
        } else {
            C6784m.m24778n(this.f31219b0, 8);
        }
    }

    /* renamed from: ra */
    public final void m36139ra(String toChatUsername) {
        try {
            C6335d.m22919d().m23008u().mo22909i(f31170m1, "clearCacheMessage..");
            SharedPreferences.Editor editorEdit = getContext().getSharedPreferences("chat_info", 0).edit();
            editorEdit.remove("message_" + toChatUsername);
            editorEdit.remove("message_reply_" + toChatUsername);
            editorEdit.remove("message_time_" + toChatUsername);
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: rb */
    public final void m36140rb() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C22775j0.m91370i(getContext(), f31169F1, Boolean.FALSE);
        this.f31217a0 = false;
        SwipeListView2 swipeListView2 = this.f31224e;
        if (swipeListView2 != null) {
            swipeListView2.removeHeaderView(this.f31229g1);
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: t3 */
    public void mo35773t3(ConversationInfo conversationInfo) {
        C6335d.m22919d().m23008u().mo22909i(f31170m1, "onClickIcon...");
        m36078Gb(conversationInfo.getId());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: t6 */
    public void mo35774t6(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 21) {
            ConversationFolderManager.FolderCache folderCache = (ConversationFolderManager.FolderCache) conversationInfo.getTagObj();
            if (ConversationFolderManager.f28309k.equals(conversationInfo.getId())) {
                m36145ua(folderCache);
                return;
            } else {
                m36143ta(folderCache);
                return;
            }
        }
        if (conversationInfo.getType() == 3) {
            m36068Ab(getString(C8207R.string.message_tip_clear_notice_unread), new C9315k0());
            return;
        }
        if (conversationInfo.getType() == 20) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(conversationInfo.getId());
            this.f31192H.m34282k(arrayList);
            return;
        }
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(conversationInfo.getId());
        if (conversation != null) {
            if (this.f31191G.m33849T0(conversationInfo.getId())) {
                this.f31191G.m33809H(conversationInfo.getId(), false);
            }
            this.f31191G.m33850T1(conversation);
            mo36105Ub();
        }
    }

    /* renamed from: ub */
    public final void m36146ub(final String kw2, final int offset) {
        if (TextUtils.isEmpty(kw2)) {
            return;
        }
        C40496a.m164886b().mo31222a(new C9328q(kw2, offset)).mo31205b(new C9326p(kw2, offset));
    }

    /* renamed from: va */
    public final void m36147va(ConversationInfo item) {
        m36053ob(item);
    }

    /* renamed from: yb */
    public final void m36153yb() {
        if (!mo36087La() && C8683a.m32906a()) {
            C6335d.m22919d().m23008u().mo22909i(f31170m1, "showAI...");
            ActionView leftAction2 = this.f31246s.getLeftAction2();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.width = (int) C6514d.m23592a(getContext(), 40.0f);
            layoutParams.height = (int) C6514d.m23592a(getContext(), 40.0f);
            leftAction2.setLayoutParams(layoutParams);
            int iM23592a = (int) C6514d.m23592a(getContext(), 10.0f);
            int iM23592a2 = (int) C6514d.m23592a(getContext(), 8.0f);
            leftAction2.setPadding(iM23592a, iM23592a2, iM23592a2, iM23592a2);
            leftAction2.setActionIcon(C8207R.drawable.ic_message_ai_manager);
            leftAction2.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.x1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ConversationListFragment.m36045j9(this.f33406a, view);
                }
            });
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: z6 */
    public void mo35775z6(ConversationInfo conversationInfo, boolean add) {
        ValidateFriendActivity.m100022q5(getActivity(), 3, conversationInfo.getId(), !add);
    }

    /* renamed from: za */
    public void m36154za(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() != 1 && conversationInfo.getType() != 2 && conversationInfo.getType() != 11) {
            if (conversationInfo.getType() == 21) {
                this.f31193I.m32786v(conversationInfo.getId(), new C9318l0());
                return;
            }
        } else {
            C6335d.m22919d().m23008u().mo22909i(f31170m1, "deleteConversation delConversation");
            C8717g0.m33263a0(getContext(), conversationInfo.getId());
            m36139ra(conversationInfo.getId());
            EventBus.getDefault().post(new C32564n(conversationInfo.getId()));
        }
        this.f31224e.m107233N();
        mo36105Ub();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: A5 */
    public void mo35766A5(ConversationInfo conversationInfo) {
    }

    /* renamed from: Db */
    public void m36072Db() {
    }

    /* renamed from: Pa */
    public void m36095Pa() {
    }

    /* renamed from: Ta */
    public final void m36102Ta() {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
