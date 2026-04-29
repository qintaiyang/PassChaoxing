package com.chaoxing.mobile.chat.p217ui;

import am.C0164d;
import am.InterfaceC0162b;
import am.InterfaceC0166f;
import android.app.NotificationManager;
import android.content.DialogInterface;
import android.content.Intent;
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
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import bf.C2961n;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.widget.CircleProgressBar;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.MessageSpecies;
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.chaoxing.mobile.chat.bean.MessageSearchResult;
import com.chaoxing.mobile.chat.bean.SearchResultLabel;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.ConversationAdapter;
import com.chaoxing.mobile.chat.viewmodel.MessageSearchViewModel;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.p229ui.ExamListFragment;
import com.chaoxing.mobile.fanya.p229ui.HomeworkListActivity;
import com.chaoxing.mobile.fanya.p229ui.HomeworkListFragment;
import com.chaoxing.mobile.group.p230ui.AtMeActivity;
import com.chaoxing.mobile.group.p230ui.CommentValidateMsgActivity;
import com.chaoxing.mobile.group.p230ui.GroupMessageActivity;
import com.chaoxing.mobile.group.p230ui.ReplyMeAndMyReplyActivity;
import com.chaoxing.mobile.login.p231ui.InvitationCodeActivity;
import com.chaoxing.mobile.login.p231ui.InvitationCodeFragment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.mobileoa.approval.ApprovalFragment;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.notify.C19073m;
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
import com.chaoxing.mobile.notify.persistence.C19075a;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.reminder.activity.RemindBoxActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.manager.C24190i;
import com.chaoxing.study.contacts.p267ui.ContactsFragment;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.FragmentTabHost;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.SwipeListView;
import com.fanzhou.widget.SwipeListView2;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import hk.C33655d;
import hk.C33659h;
import hk.C33660i;
import hk.C33668q;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p047bk.C2986a;
import p514df.C32561l0;
import p514df.C32563m0;
import p514df.C32564n;
import p514df.C32566o;
import p514df.C32582w;
import p658ik.C33982d;
import p688jk.C35157c;
import p693js.C35189c;
import p740le.C37442g;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import tj.C40307a;
import tj.C40308b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationSearchFragment extends BaseFragment implements ConversationAdapter.InterfaceC9209c, FragmentTabHost.InterfaceC26127c, C16970h.a, InterfaceC0166f {

    /* renamed from: C0 */
    public static final String f31531C0 = "ConversationSearchFragment";

    /* renamed from: P0 */
    public static int f31532P0 = 2;

    /* renamed from: V0 */
    public static final int f31533V0 = 20;

    /* renamed from: W0 */
    public static final int f31534W0 = 22;

    /* renamed from: Z */
    public static final int f31537Z = 79;

    /* renamed from: a0 */
    public static final int f31539a0 = 3;

    /* renamed from: a1 */
    public static final int f31540a1 = 1;

    /* renamed from: b0 */
    public static final int f31541b0 = 4;

    /* renamed from: b1 */
    public static final int f31542b1 = 2;

    /* renamed from: c0 */
    public static final int f31543c0 = 20;

    /* renamed from: d1 */
    public static final String f31545d1 = "from";

    /* renamed from: e1 */
    public static final int f31546e1 = 1;

    /* renamed from: f1 */
    public static final int f31547f1 = 65299;

    /* renamed from: g1 */
    public static final int f31548g1 = 23;

    /* renamed from: C */
    public int f31551C;

    /* renamed from: D */
    public Handler f31552D;

    /* renamed from: H */
    public View f31556H;

    /* renamed from: J */
    public InterfaceC0162b f31558J;

    /* renamed from: L */
    public FragmentActivity f31560L;

    /* renamed from: M */
    public C24183b f31561M;

    /* renamed from: N */
    public MessageSearchViewModel f31562N;

    /* renamed from: Q */
    public int f31565Q;

    /* renamed from: R */
    public InterfaceC40497b<List<ConversationInfo>> f31566R;

    /* renamed from: S */
    public boolean f31567S;

    /* renamed from: T */
    public boolean f31568T;

    /* renamed from: U */
    public int f31569U;

    /* renamed from: e */
    public SwipeListView2 f31574e;

    /* renamed from: f */
    public ViewGroup f31575f;

    /* renamed from: g */
    public TextView f31576g;

    /* renamed from: h */
    public TextView f31577h;

    /* renamed from: i */
    public CircleProgressBar f31578i;

    /* renamed from: j */
    public ConversationAdapter f31579j;

    /* renamed from: k */
    public LoaderManager f31580k;

    /* renamed from: l */
    public View f31581l;

    /* renamed from: m */
    public View f31582m;

    /* renamed from: n */
    public String f31583n;

    /* renamed from: o */
    public C33659h f31584o;

    /* renamed from: p */
    public C33655d f31585p;

    /* renamed from: q */
    public C33660i f31586q;

    /* renamed from: r */
    public C19073m f31587r;

    /* renamed from: s */
    public NoticeViewModel f31588s;

    /* renamed from: t */
    public List<ConversationInfo> f31589t;

    /* renamed from: u */
    public List<ConversationInfo> f31590u;

    /* renamed from: v */
    public C35189c f31591v;

    /* renamed from: w */
    public C8768q1 f31592w;

    /* renamed from: x */
    public C8814z2 f31593x;

    /* renamed from: y */
    public ConversationFolderManager f31594y;

    /* renamed from: X0 */
    public static Executor f31535X0 = C10881c.m41482b(3, 3, 6);

    /* renamed from: Y0 */
    public static Executor f31536Y0 = C10881c.m41487g();

    /* renamed from: Z0 */
    public static Executor f31538Z0 = C10881c.m41488h(16);

    /* renamed from: c1 */
    public static boolean f31544c1 = false;

    /* renamed from: z */
    public List<ContactPersonInfo> f31595z = new ArrayList();

    /* renamed from: A */
    public List<ContactPersonInfo> f31549A = new ArrayList();

    /* renamed from: B */
    public List<ConversationInfo> f31550B = new ArrayList();

    /* renamed from: E */
    public boolean f31553E = false;

    /* renamed from: F */
    public boolean f31554F = false;

    /* renamed from: G */
    public long f31555G = 0;

    /* renamed from: I */
    public boolean f31557I = true;

    /* renamed from: K */
    public boolean f31559K = false;

    /* renamed from: O */
    public List<Parcelable> f31563O = new ArrayList();

    /* renamed from: P */
    public List<MessageSearchResult> f31564P = new ArrayList();

    /* renamed from: V */
    public Comparator<MessageSearchResult> f31570V = new C9426j0();

    /* renamed from: W */
    public ConversationAdapter.InterfaceC9213g f31571W = new C9423i();

    /* renamed from: X */
    public int f31572X = 6;

    /* renamed from: Y */
    public ConversationAdapter.InterfaceC9211e f31573Y = new C9440w();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$a */
    public class C9407a implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C9407a() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            ConversationSearchFragment.this.m36358Da();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$a0 */
    public class C9408a0 implements Observer<C32518b<TMsg<String>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f31597a;

        public C9408a0(final NoticeInfo val$noticeInfo) {
            this.f31597a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<String>> response) {
            if (response.m132373d()) {
                ConversationSearchFragment.this.m36353wa(this.f31597a, 2);
                return;
            }
            if (response.m132376g()) {
                TMsg<String> tMsg = response.f125855c;
                if (tMsg == null || tMsg.getResult() != 1) {
                    ConversationSearchFragment.this.m36353wa(this.f31597a, 2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$b */
    public class C9409b extends C2815a<ArrayList<String>> {
        public C9409b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$b0 */
    public class C9410b0 implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f31600a;

        public C9410b0(final NoticeInfo val$noticeInfo) {
            this.f31600a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            TData<NoticeInfo> tData;
            if (response.m132376g() && (tData = response.f125855c) != null) {
                if (tData.getResult() == 1) {
                    NoticeInfo data = tData.getData();
                    this.f31600a.setStatus(1);
                    if (!TextUtils.isEmpty(data.getLogo())) {
                        this.f31600a.setLogo(data.getLogo());
                    }
                    ConversationSearchFragment.this.f31579j.notifyDataSetChanged();
                    ConversationSearchFragment.this.f31584o.m136144s0(this.f31600a, AccountManager.m97946E().m97969F().getPuid());
                    C6518a.m23606k(ConversationSearchFragment.this.f31560L, tData.getMsg()).m23623s();
                    return;
                }
                C6518a.m23606k(ConversationSearchFragment.this.f31560L, tData.getErrorMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$c */
    public class C9411c extends C2815a<ExtendParam> {
        public C9411c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$c0 */
    public class C9412c0 implements InterfaceC40498c<Void> {
        public C9412c0() {
        }

        /* renamed from: a */
        public Void m36386a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C2961n.m4346m(ConversationSearchFragment.this.f31560L).m4350g();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM36386a = m36386a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM36386a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$d */
    public class C9413d extends C2815a<ArrayList<IssuingArray>> {
        public C9413d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$d0 */
    public class C9414d0 implements AdapterView.OnItemClickListener {
        public C9414d0() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            InterfaceC0162b interfaceC0162b;
            Intent intent;
            InterfaceC0162b interfaceC0162b2;
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick(1000L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof ConversationInfo) {
                C6335d.m22919d().m23008u().mo22905d(ConversationSearchFragment.f31531C0, "onItemClick objectinstanceof ConversationInfo");
                ConversationSearchFragment.this.m36378ha((ConversationInfo) itemAtPosition);
            } else if (itemAtPosition instanceof MessageSearchResult) {
                C6335d.m22919d().m23008u().mo22905d(ConversationSearchFragment.f31531C0, "onItemClick objectinstanceof MessageSearchResult");
                if (!TextUtils.isEmpty(ConversationSearchFragment.this.f31583n) && (interfaceC0162b2 = ConversationSearchFragment.this.f31558J) != null) {
                    interfaceC0162b2.mo914w8();
                }
                MessageSearchResult messageSearchResult = (MessageSearchResult) itemAtPosition;
                if (messageSearchResult.getListMsg().size() > 1) {
                    Intent intent2 = new Intent(ConversationSearchFragment.this.f31560L, (Class<?>) MsgRecordSearchResultActivity.class);
                    intent2.putExtra("kw", ConversationSearchFragment.this.f31583n);
                    intent2.putExtra("messageSearchResult", messageSearchResult);
                    ConversationSearchFragment.this.startActivity(intent2);
                } else {
                    int conversationType = messageSearchResult.getConversationType();
                    ChatCourseInfo chatCourseInfo = messageSearchResult.getChatCourseInfo();
                    if (chatCourseInfo != null) {
                        intent = new Intent(ConversationSearchFragment.this.f31560L, (Class<?>) CourseChatForSearchActivity.class);
                        intent.putExtra("chatCourseInfo", chatCourseInfo);
                    } else {
                        intent = new Intent(ConversationSearchFragment.this.f31560L, (Class<?>) ChattingForSearchActivity.class);
                    }
                    if (conversationType != 1 && conversationType != 2) {
                        intent.putExtra("imUsername", messageSearchResult.getId());
                    } else {
                        intent.putExtra("imGroupName", messageSearchResult.getId());
                    }
                    intent.putExtra("firstMsgTime", messageSearchResult.getLastMsgTime());
                    intent.putExtra("kw", ConversationSearchFragment.this.f31583n);
                    intent.putExtra(C10883e.f36843a, C10883e.f36829M);
                    ConversationSearchFragment.this.startActivity(intent);
                }
            } else if (itemAtPosition instanceof NoticeInfo) {
                C6335d.m22919d().m23008u().mo22905d(ConversationSearchFragment.f31531C0, "onItemClick objectinstanceof NoticeInfo");
                if (!TextUtils.isEmpty(ConversationSearchFragment.this.f31583n) && (interfaceC0162b = ConversationSearchFragment.this.f31558J) != null) {
                    interfaceC0162b.mo914w8();
                }
                NoticeInfo noticeInfo = (NoticeInfo) itemAtPosition;
                if (!TextUtils.isEmpty(noticeInfo.getSourceUrl())) {
                    if (noticeInfo.getIsread() == 0) {
                        noticeInfo.setIsread(1);
                        noticeInfo.setCount_read(noticeInfo.getCount_read() + 1);
                        ConversationSearchFragment.this.f31584o.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
                        C8814z2.m34267t(ConversationSearchFragment.this.f31560L).m34276J(3);
                    } else if (noticeInfo.getReadStatus() == 1) {
                        noticeInfo.setReadStatus(0);
                        ConversationSearchFragment.this.f31584o.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
                        C8814z2.m34267t(ConversationSearchFragment.this.f31560L).m34278L(1, false);
                    }
                    Intent intent3 = new Intent(ConversationSearchFragment.this.f31560L, (Class<?>) WebAppViewerActivity.class);
                    WebViewerParams webViewerParams = new WebViewerParams();
                    webViewerParams.setTitle("");
                    webViewerParams.setUseClientTool(1);
                    webViewerParams.setUrl(noticeInfo.getSourceUrl());
                    intent3.putExtra("webViewerParams", webViewerParams);
                    ConversationSearchFragment.this.startActivity(intent3);
                } else {
                    Intent intent4 = new Intent(ConversationSearchFragment.this.f31560L, (Class<?>) NoticeBodyActivity.class);
                    Bundle bundle = new Bundle();
                    bundle.putInt("sendTag", noticeInfo.getSendTag());
                    bundle.putInt(C33668q.f128738h, noticeInfo.getId());
                    bundle.putInt("folderId", noticeInfo.getFolderId());
                    bundle.putInt("sourceType", noticeInfo.getSourceType());
                    bundle.putString("noticeUUID", noticeInfo.getUuid());
                    bundle.putString("idCode", noticeInfo.getIdCode());
                    intent4.putExtras(bundle);
                    ConversationSearchFragment.this.startActivityForResult(intent4, 20);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$e */
    public class C9415e extends C2815a<ArrayList<NoticePersonnelInfo>> {
        public C9415e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$e0 */
    public class C9416e0 implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1 && C8162a.m31302b(ConversationSearchFragment.this.f31560L)) {
                C8162a.m31301a(ConversationSearchFragment.this.f31560L.getCurrentFocus());
            }
        }

        public C9416e0() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$f */
    public class RunnableC9417f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9417f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(ConversationSearchFragment.this.getActivity())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                ConversationSearchFragment.this.f31574e.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$f0 */
    public class C9418f0 implements InterfaceC24110v {
        public C9418f0() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            C17267s.m66911e(ConversationSearchFragment.this.getContext());
            C24204b.m98704Z();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$g */
    public class DialogInterfaceOnClickListenerC9419g implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9419g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            EventBus.getDefault().post(new C32561l0());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$g0 */
    public class C9420g0 implements PullToRefreshAndLoadListView.InterfaceC26141b {

        /* renamed from: a */
        public final /* synthetic */ String f31610a;

        public C9420g0(final String val$kw) {
            this.f31610a = val$kw;
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            ConversationSearchFragment.this.m36324da(this.f31610a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$h */
    public class DialogInterfaceOnClickListenerC9421h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f31612a;

        public DialogInterfaceOnClickListenerC9421h(final InterfaceC24110v val$operable) {
            this.f31612a = val$operable;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            InterfaceC24110v interfaceC24110v = this.f31612a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$h0 */
    public class C9422h0 implements InterfaceC40498c<List<ConversationInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f31614a;

        public C9422h0(final String val$kw) {
            this.f31614a = val$kw;
        }

        /* renamed from: a */
        public List<ConversationInfo> m36387a() {
            boolean z11;
            boolean z12;
            boolean z13;
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            Thread.currentThread().setName("conversation_list");
            ConversationSearchFragment.this.f31590u = Collections.synchronizedList(new ArrayList());
            try {
                ConversationSearchFragment conversationSearchFragment = ConversationSearchFragment.this;
                conversationSearchFragment.f31592w.m33912x2(conversationSearchFragment.f31566R);
                ConversationSearchFragment.this.m36320Xa(this.f31614a);
                ConversationSearchFragment conversationSearchFragment2 = ConversationSearchFragment.this;
                int i11 = conversationSearchFragment2.f31572X;
                if (i11 != 64 && i11 != 63) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (i11 == 61) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (i11 == 62) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (!z11) {
                    conversationSearchFragment2.f31592w.m33815I2(conversationSearchFragment2.f31590u, this.f31614a, false, false, z12, z13);
                }
                AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                if (z11) {
                    str = "不";
                } else {
                    str = "开始搜索会话";
                }
                abstractC6346oM23008u.mo22935D(str);
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
            }
            if (ConversationSearchFragment.this.f31566R.isCanceled()) {
                List<ConversationInfo> list = ConversationSearchFragment.this.f31590u;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return list;
            }
            ConversationSearchFragment conversationSearchFragment3 = ConversationSearchFragment.this;
            conversationSearchFragment3.f31592w.m33918z2(conversationSearchFragment3.f31590u, true);
            List listM36365Q9 = ConversationSearchFragment.this.m36365Q9(new ArrayList(ConversationSearchFragment.this.f31595z));
            ConversationSearchFragment conversationSearchFragment4 = ConversationSearchFragment.this;
            conversationSearchFragment4.f31592w.m33798D2(conversationSearchFragment4.f31590u, this.f31614a);
            ConversationSearchFragment.this.f31590u.addAll(listM36365Q9);
            List<ConversationInfo> list2 = ConversationSearchFragment.this.f31590u;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return list2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ConversationInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ConversationInfo> listM36387a = m36387a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM36387a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$i */
    public class C9423i implements ConversationAdapter.InterfaceC9213g {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$i$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ConversationInfo f31617a;

            public a(final ConversationInfo val$conversationInfo) {
                this.f31617a = val$conversationInfo;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                ConversationSearchFragment.this.m36368T9(this.f31617a);
            }
        }

        public C9423i() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9213g
        /* renamed from: a */
        public void mo35793a(MessageSearchResult messageSearchResult) {
            ConversationInfo conversationInfo = messageSearchResult.getConversationInfo();
            Intent intent = new Intent(ConversationSearchFragment.this.f31560L, (Class<?>) MoveConversationFolderActivity.class);
            intent.putExtra("conversationInfo", conversationInfo);
            String strM32744D = ConversationSearchFragment.this.f31594y.m32744D(conversationInfo);
            if (TextUtils.isEmpty(strM32744D)) {
                strM32744D = "0";
            }
            intent.putExtra("curFolderId", strM32744D);
            ConversationSearchFragment.this.startActivity(intent);
            ConversationSearchFragment.this.f31574e.m107233N();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9213g
        /* renamed from: b */
        public void mo35794b(MessageSearchResult messageSearchResult) {
            new CustomerDialog(ConversationSearchFragment.this.f31560L).m24883z(C8207R.string.conversation_delete).m24864I(ConversationSearchFragment.this.getString(C8207R.string.comment_cancle), null).m24869N(ConversationSearchFragment.this.getString(C25727R.string.common_delete), new a(messageSearchResult.getConversationInfo())).show();
            ConversationSearchFragment.this.f31574e.m107233N();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9213g
        /* renamed from: c */
        public void mo35795c(MessageSearchResult messageSearchResult) {
            ConversationInfo conversationInfo = messageSearchResult.getConversationInfo();
            ConversationSearchFragment.this.f31574e.m107233N();
            ConversationSearchFragment.this.f31592w.m33835P(conversationInfo);
            ConversationSearchFragment conversationSearchFragment = ConversationSearchFragment.this;
            conversationSearchFragment.f31592w.m33918z2(conversationSearchFragment.f31589t, true);
            ConversationSearchFragment.this.f31579j.notifyDataSetChanged();
            ConversationSearchFragment.this.m36293Ca();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$i0 */
    public class C9424i0 implements InterfaceC40499d<List<ConversationInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f31619a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$i0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(ConversationSearchFragment.this.getContext())) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    ConversationSearchFragment.this.f31574e.m107075z(true, null);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public C9424i0(final String val$kw) {
            this.f31619a = val$kw;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ConversationInfo> conversationInfos) {
            ConversationSearchFragment conversationSearchFragment = ConversationSearchFragment.this;
            conversationSearchFragment.f31554F = false;
            conversationSearchFragment.f31555G = System.currentTimeMillis();
            ConversationSearchFragment.this.f31581l.setVisibility(8);
            ConversationSearchFragment.this.f31578i.setVisibility(8);
            ConversationSearchFragment.this.f31589t.clear();
            if (ConversationSearchFragment.this.f31567S || ConversationSearchFragment.this.f31590u.size() <= 6) {
                ConversationSearchFragment conversationSearchFragment2 = ConversationSearchFragment.this;
                conversationSearchFragment2.f31589t.addAll(conversationSearchFragment2.f31590u);
            } else {
                C6335d.m22919d().m23008u().mo22935D("list_conversation 装载 6条 ");
                ConversationSearchFragment conversationSearchFragment3 = ConversationSearchFragment.this;
                conversationSearchFragment3.f31589t.addAll(conversationSearchFragment3.f31590u.subList(0, 6));
                List<ConversationInfo> list = ConversationSearchFragment.this.f31590u;
                List<ConversationInfo> listSubList = list.subList(6, list.size());
                ConversationSearchFragment.this.f31550B.clear();
                ConversationSearchFragment.this.f31550B.addAll(listSubList);
                ConversationInfo conversationInfo = new ConversationInfo();
                conversationInfo.setType(30);
                ConversationSearchFragment.this.f31589t.add(conversationInfo);
            }
            C6335d.m22919d().m23008u().mo22935D("onComplete " + ConversationSearchFragment.this.f31589t.size());
            ConversationSearchFragment.this.f31579j.notifyDataSetChanged();
            ConversationSearchFragment.this.f31552D.postDelayed(new a(), 50L);
            ConversationSearchFragment.this.m36322Ya(this.f31619a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            if (C26119y.m106919e0(ConversationSearchFragment.this.getActivity())) {
                return;
            }
            ConversationSearchFragment conversationSearchFragment = ConversationSearchFragment.this;
            conversationSearchFragment.f31554F = false;
            conversationSearchFragment.f31555G = System.currentTimeMillis();
            ConversationSearchFragment.this.f31581l.setVisibility(8);
            ConversationSearchFragment.this.f31578i.setVisibility(8);
            ConversationSearchFragment.this.m36322Ya(this.f31619a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$j */
    public class DialogInterfaceOnClickListenerC9425j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f31621a;

        public DialogInterfaceOnClickListenerC9425j(final ConversationInfo val$conversationInfo) {
            this.f31621a = val$conversationInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationSearchFragment.this.m36368T9(this.f31621a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$j0 */
    public class C9426j0 implements Comparator<MessageSearchResult> {
        public C9426j0() {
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
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$k */
    public class HandlerC9427k extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC9427k() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ConversationSearchFragment.this.isAdded()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = msg.what;
            if (i11 == 1) {
                ConversationSearchFragment.this.m36370Va();
            } else if (i11 == 2) {
                ConversationSearchFragment.this.m36317Ua();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$k0 */
    public final class C9428k0 implements LoaderManager.LoaderCallbacks<TDataList<ContactPersonInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$k0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(ConversationSearchFragment.this.getActivity())) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    ConversationSearchFragment.this.f31574e.m107075z(true, null);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public C9428k0() {
        }

        public /* synthetic */ C9428k0(ConversationSearchFragment conversationSearchFragment, HandlerC9427k handlerC9427k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<ContactPersonInfo>> loader, TDataList<ContactPersonInfo> data) {
            ConversationSearchFragment.this.f31580k.destroyLoader(79);
            ConversationSearchFragment.this.f31559K = false;
            if (data.getResult() == 1) {
                ConversationSearchFragment.this.f31551C = data.getData().getAllCount();
                ConversationSearchFragment.this.m36305L9(data.getData().getList());
                ConversationSearchFragment.this.m36370Va();
                if (ConversationSearchFragment.this.f31549A.size() < ConversationSearchFragment.this.f31551C) {
                    ConversationSearchFragment.this.f31574e.setHasMoreData(true);
                    return;
                }
                ConversationSearchFragment.this.f31574e.setHasMoreData(false);
            } else {
                ConversationSearchFragment.this.f31574e.setHasMoreData(false);
                ConversationSearchFragment.this.f31552D.postDelayed(new a(), 50L);
            }
            ConversationSearchFragment.this.m36293Ca();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<ContactPersonInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 79) {
                return new DataListLoader(ConversationSearchFragment.this.f31560L, args, ContactPersonInfo.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<ContactPersonInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$l */
    public class DialogInterfaceOnClickListenerC9429l implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f31625a;

        public DialogInterfaceOnClickListenerC9429l(final ConversationInfo val$conversationInfo) {
            this.f31625a = val$conversationInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationSearchFragment.this.m36368T9(this.f31625a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$m */
    public class C9430m implements InterfaceC24110v {
        public C9430m() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ConversationSearchFragment.this.f31593x.m34283l();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$n */
    public class C9431n extends C26058b {
        public C9431n() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(ConversationSearchFragment.this.f31560L)) {
                return;
            }
            ConversationSearchFragment.this.f31582m.setVisibility(8);
            TData tData = (TData) obj;
            if (tData != null && tData.getResult() == 1) {
                ConversationSearchFragment.this.f31574e.m107233N();
                ConversationSearchFragment.this.m36370Va();
            } else {
                String errorMsg = tData.getErrorMsg();
                if (TextUtils.isEmpty(errorMsg)) {
                    errorMsg = ConversationSearchFragment.this.getString(C8207R.string.message_unknown_error);
                }
                C6518a.m23606k(ConversationSearchFragment.this.f31560L, errorMsg).m23623s();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ConversationSearchFragment.this.f31582m.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$o */
    public class C9432o implements InterfaceC40499d<Void> {
        public C9432o() {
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$p */
    public class C9433p implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ ConversationFolderManager.FolderCache f31630a;

        public C9433p(final ConversationFolderManager.FolderCache val$folderCache) {
            this.f31630a = val$folderCache;
        }

        /* renamed from: a */
        public Void m36392a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator<ConversationInfo> it = this.f31630a.conversionInfoList.iterator();
            while (it.hasNext()) {
                EMConversation conversation = EMClient.getInstance().chatManager().getConversation(it.next().getId());
                if (conversation != null) {
                    ConversationSearchFragment.this.f31592w.m33850T1(conversation);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM36392a = m36392a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM36392a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$q */
    public class C9434q implements InterfaceC40499d<List<String>> {
        public C9434q() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<String> list) {
            if (ConversationSearchFragment.this.isAdded()) {
                ConversationSearchFragment.this.f31593x.m34282k(list);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$r */
    public class C9435r implements InterfaceC40498c<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ ConversationFolderManager.FolderCache f31633a;

        public C9435r(final ConversationFolderManager.FolderCache val$folderCache) {
            this.f31633a = val$folderCache;
        }

        /* renamed from: a */
        public List<String> m36394a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            Iterator<ConversationInfo> it = this.f31633a.conversionInfoList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getId());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<String> listM36394a = m36394a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM36394a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$s */
    public class C9436s implements InterfaceC40499d<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f31635a;

        public C9436s(final String val$kw) {
            this.f31635a = val$kw;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ContactPersonInfo> list) {
            if (TextUtils.equals(this.f31635a, ConversationSearchFragment.this.f31583n)) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                ConversationSearchFragment.this.f31595z.clear();
                ConversationSearchFragment.this.f31595z.addAll(list);
                ConversationSearchFragment.this.m36370Va();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$t */
    public class C9437t implements InterfaceC40498c<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f31637a;

        public C9437t(final String val$kw) {
            this.f31637a = val$kw;
        }

        /* renamed from: a */
        public List<ContactPersonInfo> m36396a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!TextUtils.equals(this.f31637a, ConversationSearchFragment.this.f31583n)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            ConversationSearchFragment.this.f31595z.clear();
            ConversationSearchFragment.this.f31549A.clear();
            List<ContactPersonInfo> listM36325ea = ConversationSearchFragment.this.m36325ea(this.f31637a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM36325ea;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactPersonInfo> listM36396a = m36396a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM36396a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$u */
    public class C9438u implements Observer<C32518b<TData<Folders>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f31639a;

        public C9438u(final NoticeInfo val$noticeInfo) {
            this.f31639a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Folders>> response) {
            if (response.m132373d()) {
                ConversationSearchFragment.this.m36353wa(this.f31639a, 1);
                return;
            }
            if (response.m132376g()) {
                TData<Folders> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    ConversationSearchFragment.this.m36353wa(this.f31639a, 1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$v */
    public class RunnableC9439v implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9439v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ConversationSearchFragment.this.m36370Va();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$w */
    public class C9440w implements ConversationAdapter.InterfaceC9211e {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$w$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeInfo f31642a;

            public a(final NoticeInfo val$noticeInfo) {
                this.f31642a = val$noticeInfo;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                ConversationSearchFragment.this.m36316U9(this.f31642a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$w$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoticeInfo f31644a;

            public b(final NoticeInfo val$noticeInfo) {
                this.f31644a = val$noticeInfo;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                ConversationSearchFragment.this.m36351va(this.f31644a);
            }
        }

        public C9440w() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9211e
        /* renamed from: A1 */
        public void mo35782A1(NoticeInfo noticeInfo) {
            CustomerDialog customerDialog = new CustomerDialog(ConversationSearchFragment.this.getActivity());
            customerDialog.m24858C(ConversationSearchFragment.this.getString(C8207R.string.message_notice_recall_message)).m24869N(ConversationSearchFragment.this.getString(C8207R.string.message_notice_recall), new b(noticeInfo)).m24864I(ConversationSearchFragment.this.getString(C8207R.string.comment_cancle), null);
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9211e
        /* renamed from: H0 */
        public void mo35783H0(NoticeInfo noticeInfo) {
            new CustomerDialog(ConversationSearchFragment.this.f31560L).m24858C(ConversationSearchFragment.this.getString(C8207R.string.notice_trash_delete_tip)).m24864I(ConversationSearchFragment.this.getString(C8207R.string.comment_cancle), null).m24869N(ConversationSearchFragment.this.getString(C8207R.string.delete_resource), new a(noticeInfo)).show();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9211e
        /* renamed from: b1 */
        public void mo35784b1(NoticeInfo noticeInfo) {
            ConversationSearchFragment.this.f31574e.m107233N();
            noticeInfo.setTop(0);
            ConversationSearchFragment.this.m36293Ca();
            ConversationSearchFragment.this.f31579j.notifyDataSetChanged();
            ConversationSearchFragment.this.f31584o.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
            if (C33960f.m137136l(ConversationSearchFragment.this.f31560L)) {
                ConversationSearchFragment.this.m36307M9(noticeInfo);
            } else {
                ConversationSearchFragment.this.m36353wa(noticeInfo, 1);
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9211e
        /* renamed from: i0 */
        public void mo35785i0(NoticeInfo noticeInfo) {
            ConversationSearchFragment.this.f31574e.m107233N();
            noticeInfo.setTop(1);
            ConversationSearchFragment.this.f31563O.remove(noticeInfo);
            int i11 = 0;
            while (true) {
                if (i11 >= ConversationSearchFragment.this.f31563O.size()) {
                    break;
                }
                if (((Parcelable) ConversationSearchFragment.this.f31563O.get(i11)) instanceof NoticeInfo) {
                    ConversationSearchFragment.this.f31563O.add(i11, noticeInfo);
                    break;
                }
                i11++;
            }
            ConversationSearchFragment.this.f31579j.notifyDataSetChanged();
            ConversationSearchFragment.this.f31584o.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
            if (C33960f.m137136l(ConversationSearchFragment.this.f31560L)) {
                ConversationSearchFragment.this.m36297Fa(noticeInfo);
            } else {
                ConversationSearchFragment.this.m36353wa(noticeInfo, 1);
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9211e
        /* renamed from: l1 */
        public void mo35786l1(NoticeInfo noticeInfo) {
            ConversationSearchFragment.this.f31574e.m107233N();
            if (noticeInfo.getIsread() == 0) {
                noticeInfo.setIsread(1);
            } else {
                noticeInfo.setIsread(0);
            }
            ConversationSearchFragment.this.f31584o.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
            C35157c.m139515a(ConversationSearchFragment.this.f31560L.getApplicationContext(), "===onReadNotice===" + noticeInfo.getId() + "---" + noticeInfo.getIsread());
            ConversationSearchFragment.this.f31579j.notifyDataSetChanged();
            ConversationSearchFragment.this.f31593x.m34278L(1, noticeInfo.getIsread() == 0);
            if (C33960f.m137136l(ConversationSearchFragment.this.f31560L)) {
                ConversationSearchFragment.this.m36360Ga(noticeInfo);
            } else {
                ConversationSearchFragment.this.m36353wa(noticeInfo, 1);
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9211e
        /* renamed from: w0 */
        public void mo35787w0(NoticeInfo noticeInfo) {
            Intent intent = new Intent(ConversationSearchFragment.this.f31560L, (Class<?>) MoveNoticeFolderActivity.class);
            C12265d.m47318b().m47322e("noticeInfo", C22765e0.m91329a(noticeInfo));
            intent.putExtra("folderId", noticeInfo.getFolderId());
            ConversationSearchFragment.this.startActivityForResult(intent, 22);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$x */
    public class C9441x implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f31646a;

        public C9441x(final NoticeInfo val$noticeInfo) {
            this.f31646a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            if (response.m132373d()) {
                ConversationSearchFragment.this.m36353wa(this.f31646a, 1);
                return;
            }
            if (response.m132376g()) {
                TData<NoticeInfo> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    ConversationSearchFragment.this.m36353wa(this.f31646a, 1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$y */
    public class C9442y implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f31648a;

        public C9442y(final NoticeInfo val$noticeInfo) {
            this.f31648a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            if (response.m132373d()) {
                ConversationSearchFragment.this.m36353wa(this.f31648a, 1);
                return;
            }
            if (response.m132376g()) {
                TData<NoticeInfo> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    ConversationSearchFragment.this.m36353wa(this.f31648a, 1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationSearchFragment$z */
    public class RunnableC9443z implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoticeInfo val$info;

        public RunnableC9443z(final NoticeInfo val$info) {
            this.val$info = val$info;
        }

        @Override // java.lang.Runnable
        public void run() {
            TData<String> tDataM160413a;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39533e0<TData<String>> c39533e0Execute = ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74863e(AccountManager.m97946E().m97969F().getPuid(), this.val$info.getIdCode(), this.val$info.getUuid()).execute();
                if (!c39533e0Execute.m160417g() || (tDataM160413a = c39533e0Execute.m160413a()) == null || tDataM160413a.getResult() != 1) {
                    ConversationSearchFragment.this.m36353wa(this.val$info, 1);
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: Aa */
    private void m36290Aa(final String kw2) {
        this.f31553E = true;
        this.f31574e.setHasMoreData(true);
        m36324da(kw2);
        this.f31574e.m107075z(false, null);
        this.f31574e.setLoadNextPageListener(new C9420g0(kw2));
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fa */
    public void m36297Fa(NoticeInfo noticeInfo) {
        this.f31588s.m77463P(noticeInfo.getId() + "", noticeInfo.getUuid(), noticeInfo.getIdCode()).observe(this, new C9441x(noticeInfo));
    }

    /* renamed from: Ia */
    private void m36301Ia() {
        Intent intent = new Intent(this.f31560L, (Class<?>) HomeworkListActivity.class);
        intent.putExtra("type", ExamListFragment.f43995u);
        startActivity(intent);
    }

    /* renamed from: J9 */
    private void m36302J9(List<ConversationInfo> list, ConversationInfo conversationInfo, String kw2) {
        if (conversationInfo != null && m36323Z9(conversationInfo, kw2)) {
            list.add(conversationInfo);
        }
    }

    /* renamed from: K9 */
    private void m36303K9() {
        CircleProgressBar circleProgressBar = new CircleProgressBar(this.f31560L);
        this.f31578i = circleProgressBar;
        circleProgressBar.setVisibility(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) C6514d.m23592a(this.f31560L, 18.0f), (int) C6514d.m23592a(this.f31560L, 18.0f));
        layoutParams.gravity = 16;
        layoutParams.rightMargin = (int) C6514d.m23592a(this.f31560L, 6.0f);
    }

    /* renamed from: Ka */
    private void m36304Ka(ConversationInfo item) {
        Bundle bundle = new Bundle();
        bundle.putString("messageSpeciesId", item.getId());
        bundle.putString("title", item.getTitle());
        Intent intent = new Intent(this.f31560L, (Class<?>) MessageListFragment.class);
        intent.putExtras(bundle);
        C37442g.m153804b(getContext(), intent);
    }

    /* renamed from: La */
    private void m36306La() {
        Intent intent = new Intent(this.f31560L, (Class<?>) NoticeListActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36883u);
        intent.addFlags(268435456);
        startActivity(intent);
        C24204b.m98737r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m36307M9(NoticeInfo noticeInfo) {
        this.f31588s.m77472g(noticeInfo.getId() + "", noticeInfo.getIdCode(), noticeInfo.getUuid()).observe(this, new C9442y(noticeInfo));
    }

    /* renamed from: N9 */
    private void m36309N9() {
        this.f31556H.setBackgroundResource(C16970h.m65785g(this.f31560L, C8207R.color.background));
        this.f31581l.setBackgroundResource(C16970h.m65785g(this.f31560L, C8207R.color.background));
        this.f31574e.setThemeMode(C16970h.m65784f());
    }

    /* renamed from: Na */
    private void m36310Na() {
        startActivity(new Intent(this.f31560L, (Class<?>) CourseMissionListActivity.class));
    }

    /* renamed from: Oa */
    private void m36311Oa() {
        Intent intent = new Intent(this.f31560L, (Class<?>) HomeworkListActivity.class);
        intent.putExtra("type", HomeworkListFragment.f44050t);
        startActivity(intent);
    }

    /* renamed from: Pa */
    private void m36312Pa() {
        if (this.f31589t.isEmpty()) {
            return;
        }
        int headerViewsCount = this.f31574e.getHeaderViewsCount();
        int firstVisiblePosition = this.f31574e.getFirstVisiblePosition() - 1;
        while (true) {
            if (firstVisiblePosition >= this.f31589t.size()) {
                firstVisiblePosition = -1;
                break;
            }
            if (firstVisiblePosition >= 0) {
                ConversationInfo conversationInfo = this.f31589t.get(firstVisiblePosition);
                if (conversationInfo.getUnReadCount() > 0) {
                    int type = conversationInfo.getType();
                    if (type != 2 && type != 1 && type != 11) {
                        break;
                    }
                    if (!C8768q1.m33782w1(type != 1, conversationInfo.getId())) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            firstVisiblePosition++;
        }
        if (firstVisiblePosition < 0) {
            this.f31574e.setSelection(0);
        } else {
            this.f31574e.setSelection(firstVisiblePosition + headerViewsCount);
        }
    }

    /* renamed from: Qa */
    private void m36313Qa() {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (ConversationInfo conversationInfo : new ArrayList(this.f31589t)) {
            if (conversationInfo.getTop() >= 0) {
                arrayList.add(conversationInfo);
            }
        }
        Intent intent = new Intent(this.f31560L, (Class<?>) ConversationTopSortFragment.class);
        intent.putParcelableArrayListExtra("listSortConversation", arrayList);
        C37442g.m153804b(getContext(), intent);
    }

    /* renamed from: R9 */
    private void m36314R9() {
        Intent intent = new Intent(this.f31560L, (Class<?>) GroupNameEditActivity.class);
        intent.putExtra("classChat", true);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m36316U9(final NoticeInfo noticeInfo) {
        this.f31574e.m107233N();
        this.f31584o.m136090B0(noticeInfo, 1);
        if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
            this.f31593x.m34278L(1, false);
        }
        if (noticeInfo.getFolderId() != 0) {
            Folders foldersM136035n = this.f31585p.m136035n(noticeInfo.getFolderId() + "");
            if (foldersM136035n != null) {
                foldersM136035n.setNoticeCount(foldersM136035n.getNoticeCount() - 1);
                if (noticeInfo.getIsread() == 0 || noticeInfo.getReadStatus() == 1) {
                    foldersM136035n.setNoReadCount(foldersM136035n.getNoReadCount() - 1);
                }
                this.f31585p.m136038q(foldersM136035n);
            }
        }
        if (!C33960f.m137131g(this.f31563O)) {
            Iterator<Parcelable> it = this.f31563O.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Parcelable next = it.next();
                if (next instanceof NoticeInfo) {
                    NoticeInfo noticeInfo2 = (NoticeInfo) next;
                    if (noticeInfo2.getId() == noticeInfo.getId()) {
                        this.f31563O.remove(noticeInfo2);
                        this.f31579j.notifyDataSetChanged();
                        break;
                    }
                }
            }
        }
        if (!C33960f.m137136l(this.f31560L)) {
            m36353wa(noticeInfo, 2);
            return;
        }
        this.f31588s.m77474i(noticeInfo.getId() + "", noticeInfo.getSendTag() + "", noticeInfo.getIdCode()).observe(this, new C9408a0(noticeInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ua */
    public void m36317Ua() {
        ConversationAdapter conversationAdapter = this.f31579j;
        if (conversationAdapter != null) {
            conversationAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: V9 */
    private void m36318V9(ConversationInfo info) {
        Intent intent = new Intent(getActivity(), (Class<?>) CommentValidateMsgActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 1);
        bundle.putInt("unReadAttachCount", info.getUnReadCount());
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65299);
        if (info.getUnReadCount() > 0) {
            this.f31593x.m34286o(ConversationInfo.convertToMessageSpeciesType(info.getType()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ya */
    public void m36322Ya(String kw2) {
        if (this.f31553E) {
            this.f31552D.postDelayed(new RunnableC9417f(), 50L);
            if (!this.f31574e.m107071v() && this.f31595z.isEmpty() && this.f31589t.isEmpty() && C33960f.m137131g(this.f31563O)) {
                this.f31575f.setVisibility(0);
                this.f31576g.setVisibility(8);
                this.f31577h.setText(C25727R.string.common_no_search_result);
                this.f31577h.setVisibility(0);
            } else {
                this.f31577h.setVisibility(8);
            }
        } else {
            this.f31574e.m107075z(false, null);
            m36290Aa(kw2);
        }
        this.f31579j.notifyDataSetChanged();
    }

    /* renamed from: ga */
    private void m36326ga(Folders folders, NoticeInfo noticeInfo) {
        if (!C33960f.m137136l(this.f31560L)) {
            m36353wa(noticeInfo, 1);
            return;
        }
        C19075a.m75128q().m75154d(this, folders == null ? null : folders.getUuid(), noticeInfo.getId() + "", noticeInfo.getIdCode(), new C9438u(noticeInfo));
    }

    /* renamed from: ja */
    private void m36328ja(ConversationInfo info) {
        C37442g.m153804b(getContext(), new Intent(this.f31560L, (Class<?>) ApprovalFragment.class));
    }

    /* renamed from: ka */
    private void m36330ka(ConversationInfo message) {
        startActivity(new Intent(this.f31560L, (Class<?>) AtMeActivity.class));
        this.f31593x.m34273G(message.getId());
    }

    /* renamed from: la */
    private void m36332la() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36883u);
        C8107h.m31046a(getContext(), ContactsFragment.class, bundle);
        C24204b.m98733o();
    }

    /* renamed from: ma */
    private void m36334ma(ConversationInfo item) {
        Intent intent = new Intent(this.f31560L, (Class<?>) CourseChatActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36883u);
        intent.putExtra("imGroupName", C8717g0.m33295m0(item.getId()).m693e() + "");
        startActivity(intent);
    }

    /* renamed from: oa */
    private void m36338oa(ConversationInfo info) {
        Intent intent = new Intent(this.f31560L, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("useClientTool", 1);
        intent.putExtra("title", " ");
        intent.putExtra("url", C21883s.m87290v4());
        startActivity(intent);
        if (info.getUnReadCount() > 0) {
            this.f31593x.m34286o(ConversationInfo.convertToMessageSpeciesType(info.getType()));
        }
    }

    /* renamed from: pa */
    private void m36340pa() {
        startActivity(new Intent(this.f31560L, (Class<?>) GroupMessageActivity.class));
    }

    /* renamed from: qa */
    private void m36342qa(ConversationFolder folder) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", folder);
        Intent intent = new Intent(this.f31560L, (Class<?>) ConversationListInFolderActivity.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: ua */
    private void m36349ua(ConversationInfo conversationInfo) {
        if (conversationInfo == null) {
            return;
        }
        C40307a.m163716j().mo63303o(getActivity(), this, C35189c.m139842N(getContext()).m139874Q(conversationInfo.getId()), getArguments(), 23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: va */
    public void m36351va(NoticeInfo noticeInfo) {
        this.f31574e.m107233N();
        if (!C33960f.m137136l(this.f31560L)) {
            C6518a.m23605j(this.f31560L, C25727R.string.message_no_network).m23623s();
            return;
        }
        this.f31588s.m77455H(noticeInfo.getId() + "", noticeInfo.getUuid(), noticeInfo.getIdCode()).observe(this, new C9410b0(noticeInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wa */
    public void m36353wa(NoticeInfo noticeInfo, int status) {
        NoticeOperInfo noticeOperInfoM75105w = this.f31587r.m75105w(noticeInfo, status);
        if (noticeOperInfoM75105w != null) {
            this.f31586q.m136166n(noticeOperInfoM75105w);
            C35157c.m139515a(this.f31560L.getApplicationContext(), "===insertUnreadRecord===" + noticeOperInfoM75105w.getId() + "---" + noticeOperInfoM75105w.getIsread());
        }
    }

    /* renamed from: Ga */
    public void m36360Ga(NoticeInfo info) {
        f31535X0.execute(new RunnableC9443z(info));
    }

    /* renamed from: Ha */
    public void m36361Ha(String msg, InterfaceC24110v operable) {
        CustomerDialog customerDialog = new CustomerDialog(this.f31560L);
        customerDialog.m24858C(msg);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.message_btn_no_clear, new DialogInterfaceOnClickListenerC9419g());
        customerDialog.m24867L(C8207R.string.message_btn_clear, new DialogInterfaceOnClickListenerC9421h(operable));
        customerDialog.show();
    }

    @Override // am.InterfaceC0166f
    /* renamed from: I1 */
    public void mo928I1(final String kw2, final int range) {
        this.f31583n = kw2;
        this.f31572X = range;
        C6335d.m22919d().mo22935D("range = " + range);
        this.f31567S = true;
        this.f31568T = true;
        this.f31553E = false;
        this.f31574e.setLoadNextPageListener(null);
        this.f31574e.setHasMoreData(false);
        this.f31577h.setVisibility(8);
        this.f31575f.setVisibility(8);
        m36369Ta();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: L3 */
    public void mo35768L3(Parcelable parcelable) {
        int i11 = 0;
        if (parcelable instanceof ConversationInfo) {
            this.f31567S = true;
            if (C33960f.m137131g(this.f31589t) || C33960f.m137131g(this.f31550B)) {
                return;
            }
            while (i11 < this.f31589t.size()) {
                ConversationInfo conversationInfo = this.f31589t.get(i11);
                if ((conversationInfo instanceof ConversationInfo) && conversationInfo.getType() == 30) {
                    this.f31589t.remove(parcelable);
                    this.f31589t.addAll(i11, this.f31550B);
                    this.f31550B.clear();
                    this.f31579j.notifyDataSetChanged();
                    return;
                }
                i11++;
            }
            return;
        }
        if (parcelable instanceof SearchResultLabel) {
            this.f31568T = true;
            if (C33960f.m137131g(this.f31563O) || C33960f.m137131g(this.f31564P)) {
                return;
            }
            while (i11 < this.f31563O.size()) {
                Parcelable parcelable2 = this.f31563O.get(i11);
                if ((parcelable2 instanceof SearchResultLabel) && TextUtils.isEmpty(((SearchResultLabel) parcelable2).getLabel())) {
                    this.f31563O.remove(parcelable);
                    this.f31563O.addAll(i11, this.f31564P);
                    this.f31564P.clear();
                    this.f31579j.notifyDataSetChanged();
                    return;
                }
                i11++;
            }
        }
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(final String kw2) {
        this.f31583n = kw2;
        this.f31567S = false;
        this.f31568T = false;
        this.f31553E = false;
        this.f31574e.setLoadNextPageListener(null);
        this.f31574e.setHasMoreData(false);
        this.f31577h.setVisibility(8);
        this.f31575f.setVisibility(8);
        m36369Ta();
    }

    /* renamed from: O9 */
    public void m36363O9(final ConversationFolderManager.FolderCache folderCache) {
        ArrayList<ConversationInfo> arrayList;
        if (folderCache == null || (arrayList = folderCache.conversionInfoList) == null || arrayList.isEmpty()) {
            return;
        }
        C40496a.m164887c().m31224b(new C9433p(folderCache), f31535X0).mo31205b(new C9432o());
    }

    /* renamed from: P9 */
    public void m36364P9(final ConversationFolderManager.FolderCache folderCache) {
        ArrayList<ConversationInfo> arrayList;
        if (folderCache == null || (arrayList = folderCache.conversionInfoList) == null || arrayList.isEmpty()) {
            return;
        }
        C40496a.m164887c().m31224b(new C9435r(folderCache), f31535X0).mo31205b(new C9434q());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: Q3 */
    public void mo35769Q3(ConversationInfo conversationInfo) {
        this.f31574e.m107233N();
        this.f31592w.m33835P(conversationInfo);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f31589t.size(); i11++) {
            ConversationInfo conversationInfo2 = this.f31589t.get(i11);
            if (conversationInfo2.getType() != 17) {
                arrayList.add(conversationInfo2);
            }
        }
        this.f31592w.m33918z2(arrayList, true);
        m36293Ca();
        this.f31589t.clear();
        this.f31589t.addAll(arrayList);
        this.f31579j.notifyDataSetChanged();
    }

    /* renamed from: Q9 */
    public final List<ConversationInfo> m36365Q9(List<ContactPersonInfo> listPersonInfo) {
        ConversationInfo conversationInfoM33883i0;
        ArrayList arrayList = new ArrayList();
        List<ConversationInfo> list = this.f31590u;
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < this.f31590u.size(); i11++) {
                ConversationInfo conversationInfo = this.f31590u.get(i11);
                if (conversationInfo.getType() == 1) {
                    arrayList.add(conversationInfo.getId());
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (listPersonInfo != null && listPersonInfo.size() > 0) {
            for (int i12 = 0; i12 < listPersonInfo.size(); i12++) {
                ContactPersonInfo contactPersonInfo = listPersonInfo.get(i12);
                if (!arrayList.contains(contactPersonInfo.getUid()) && (conversationInfoM33883i0 = this.f31592w.m33883i0(contactPersonInfo, true)) != null) {
                    arrayList2.add(conversationInfoM33883i0);
                }
            }
        }
        return arrayList2;
    }

    /* renamed from: Ra */
    public void m36366Ra() {
        Intent intent = new Intent(getActivity(), (Class<?>) InvitationCodeActivity.class);
        intent.putExtra("fromWhere", InvitationCodeFragment.f59880r);
        startActivity(intent);
    }

    /* renamed from: S9 */
    public void m36367S9() {
        startActivity(new Intent(this.f31560L, (Class<?>) GroupNameEditActivity.class));
        C24204b.m98736q();
    }

    /* renamed from: Ta */
    public void m36369Ta() {
        String str = this.f31583n;
        if (!TextUtils.isEmpty(str)) {
            this.f31581l.setVisibility(0);
            C40496a.m164887c().m31224b(new C9437t(str), f31538Z0).mo31205b(new C9436s(str));
            return;
        }
        this.f31581l.setVisibility(8);
        this.f31595z.clear();
        this.f31549A.clear();
        this.f31589t.clear();
        this.f31563O.clear();
        this.f31574e.setHasMoreData(true);
        this.f31574e.m107074y();
        this.f31579j.notifyDataSetChanged();
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f31558J = listener;
    }

    /* renamed from: Va */
    public void m36370Va() {
        m36371Wa(this.f31583n);
    }

    /* renamed from: X9 */
    public void m36372X9() {
        ConversationFolderManager conversationFolderManagerM32731F = ConversationFolderManager.m32731F(this.f31560L);
        this.f31594y = conversationFolderManagerM32731F;
        conversationFolderManagerM32731F.m32756Q();
    }

    /* renamed from: ca */
    public void m36376ca(boolean getNoticeNoReadCount) {
        this.f31593x.m34269B(getNoticeNoReadCount);
    }

    /* renamed from: ha */
    public void m36378ha(ConversationInfo item) {
        if (!TextUtils.isEmpty(this.f31583n)) {
            this.f31558J.mo914w8();
            m36370Va();
        }
        if (item.getType() == 3) {
            m36306La();
            m36370Va();
            return;
        }
        if (item.getType() == 1 || item.getType() == 17) {
            if (this.f31569U == C10883e.f36861j && item.getType() == 1) {
                m36349ua(item);
                return;
            }
            Intent intent = new Intent(this.f31560L, (Class<?>) ChattingActivity.class);
            intent.putExtra("imUsername", item.getId());
            intent.putExtra(C10883e.f36843a, C10883e.f36883u);
            startActivity(intent);
            return;
        }
        if (item.getType() == 2) {
            if (C8768q1.m33773s1(C8717g0.m33295m0(item.getId()))) {
                m36336na(item);
                return;
            }
            Intent intent2 = new Intent(this.f31560L, (Class<?>) ChattingActivity.class);
            intent2.putExtra("imGroupName", item.getId());
            intent2.putExtra(C10883e.f36843a, C10883e.f36883u);
            startActivity(intent2);
            return;
        }
        if (item.getType() == 4) {
            m36311Oa();
            m36370Va();
            return;
        }
        if (item.getType() == 6) {
            m36301Ia();
            m36370Va();
            return;
        }
        if (item.getType() == 7) {
            m36340pa();
            m36370Va();
            return;
        }
        if (item.getType() == 8 || item.getType() == 16 || item.getType() == 27 || item.getType() == 28 || item.getType() == 29) {
            if (this.f31569U == C10883e.f36861j) {
                m36349ua(item);
                return;
            } else {
                m36308Ma(item.getId());
                m36370Va();
                return;
            }
        }
        if (item.getType() == 9) {
            m36330ka(item);
            m36370Va();
            return;
        }
        if (item.getType() == 10) {
            m36304Ka(item);
            m36370Va();
            return;
        }
        if (item.getType() == 11) {
            m36336na(item);
            m36370Va();
            return;
        }
        if (item.getType() == 12) {
            m36319W9(item);
            m36370Va();
            return;
        }
        if (item.getType() == 13) {
            m36332la();
            return;
        }
        if (item.getType() == 14) {
            m36338oa(item);
            m36370Va();
            return;
        }
        if (item.getType() == 15) {
            m36362Ja();
            m36370Va();
            return;
        }
        if (item.getType() == 18) {
            m36380ta(item);
            m36370Va();
            return;
        }
        if (item.getType() == 20) {
            m36344ra(item);
            m36370Va();
            return;
        }
        if (item.getType() == 21) {
            m36342qa(((ConversationFolderManager.FolderCache) item.getTagObj()).folder);
            return;
        }
        if (item.getType() == 22) {
            startActivity(new Intent(this.f31560L, (Class<?>) RemindBoxActivity.class));
            m36370Va();
            return;
        }
        if (item.getType() == 23) {
            m36310Na();
            m36370Va();
            return;
        }
        if (item.getType() == 24) {
            m36318V9(item);
            m36370Va();
        } else if (item.getType() == 25) {
            m36328ja(item);
            m36370Va();
        } else if (item.getType() == 26) {
            m36346sa();
            m36370Va();
        }
    }

    /* renamed from: ia */
    public void m36379ia(boolean hasFocus) {
        if (hasFocus) {
            m36374aa(this.f31583n);
        }
    }

    @Subscribe
    public void onDeleteConversationEvent(C32564n event) {
        if (TextUtils.isEmpty(this.f31583n)) {
            return;
        }
        m36293Ca();
    }

    @Subscribe
    public void onLoadPersonFinished(C32582w event) {
        this.f31552D.removeMessages(1);
        this.f31552D.sendEmptyMessage(1);
    }

    @Subscribe(priority = 10, threadMode = ThreadMode.POSTING)
    public void updateConversation(C32561l0 updateConversationEvent) {
        this.f31552D.post(new RunnableC9439v());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateConversationInfo(C32563m0 event) {
        this.f31552D.removeMessages(2);
        this.f31552D.sendEmptyMessageDelayed(2, 500L);
    }

    /* renamed from: xa */
    public final boolean m36381xa() {
        return this.f31572X == 60;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ca */
    public void m36293Ca() {
        C6335d.m22919d().m23008u().mo22935D("searchMessageRecord...");
        this.f31562N.m38365k(this, this.f31583n).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.d2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ConversationSearchFragment.m36327j9(this.f33021a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m36305L9(List<ContactPersonInfo> list) {
        if (m36359Ea()) {
            this.f31549A.addAll(list);
            for (ContactPersonInfo contactPersonInfo : list) {
                Iterator<ContactPersonInfo> it = this.f31595z.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (contactPersonInfo.getUid().equals(it.next().getUid())) {
                            break;
                        }
                    } else {
                        contactPersonInfo.setType(11);
                        this.f31595z.add(contactPersonInfo);
                        break;
                    }
                }
            }
        }
    }

    /* renamed from: Ma */
    private void m36308Ma(String uid) {
        String uid2 = AccountManager.m97946E().m97969F().getUid();
        if (!TextUtils.isEmpty(uid2)) {
            if (uid.contains(uid2 + "/")) {
                uid = uid2;
            }
        }
        startActivity(C24702w.m101055b(getContext(), null, uid));
    }

    /* renamed from: Sa */
    private void m36315Sa() {
        C40496a.m164887c().m31224b(new C9412c0(), f31535X0).execute();
    }

    /* renamed from: W9 */
    private void m36319W9(ConversationInfo info) {
        C24204b.m98738s();
        Intent intent = new Intent(this.f31560L, (Class<?>) ReplyMeAndMyReplyActivity.class);
        intent.putExtra("isShowTopBar", true);
        startActivity(intent);
        if (info.getUnReadCount() > 0) {
            this.f31593x.m34286o(ConversationInfo.convertToMessageSpeciesType(info.getType()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xa */
    public void m36320Xa(String kw2) {
        if (!m36377fa()) {
            C6335d.m22919d().m23008u().mo22935D("不加载特殊条目");
            return;
        }
        List<ConversationInfo> listM33869c1 = this.f31592w.m33869c1();
        if (!listM33869c1.isEmpty()) {
            ConversationInfo conversationInfoM32747H = this.f31594y.m32747H(listM33869c1, false);
            if (conversationInfoM32747H != null) {
                listM33869c1.add(conversationInfoM32747H);
            }
            Iterator<ConversationInfo> it = listM33869c1.iterator();
            while (it.hasNext()) {
                m36302J9(this.f31590u, it.next(), kw2);
            }
        }
    }

    /* renamed from: Y9 */
    private void m36321Y9(View view) {
        m36303K9();
        this.f31574e = (SwipeListView2) m36373Za(view, C8207R.id.lvMessage);
        this.f31575f = (ViewGroup) m36373Za(view, C8207R.id.vg_no_list_tip);
        this.f31576g = (TextView) m36373Za(view, C8207R.id.v_no_data_arrow);
        this.f31577h = (TextView) m36373Za(view, C8207R.id.tv_no_data_tip);
        this.f31556H = m36373Za(view, C8207R.id.contaier);
        this.f31574e.m107225F(SwipeListView.f100641V0);
        this.f31581l = view.findViewById(C8207R.id.viewLoading);
        this.f31582m = view.findViewById(C8207R.id.viewLoading2);
        m36309N9();
        C16970h.m65788k(this);
    }

    /* renamed from: Z9 */
    private boolean m36323Z9(ConversationInfo conversationInfo, String kw2) {
        if (!TextUtils.isEmpty(kw2)) {
            if (conversationInfo.getTitle() == null || !conversationInfo.getTitle().contains(kw2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m36324da(String kw2) {
        C6335d.m22919d().mo22935D("loadPersonList...");
        if (this.f31559K) {
            return;
        }
        if (!C40308b.m163733a().m163734b(kw2)) {
            m36370Va();
            this.f31574e.setHasMoreData(false);
            m36293Ca();
        } else {
            this.f31559K = true;
            this.f31580k.destroyLoader(79);
            String strM86727Ib = C21883s.m86727Ib(kw2, (this.f31549A.size() / 20) + 1, 20);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86727Ib);
            this.f31580k.initLoader(79, bundle, new C9428k0(this, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ea */
    public List<ContactPersonInfo> m36325ea(String kw2) {
        if (!m36359Ea()) {
            C6335d.m22919d().m23008u().mo22935D("不支持搜索人员");
            return new ArrayList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<ContactPersonInfo> listM98509h = C24190i.m98503i(this.f31560L).m98509h(this.f31591v.m139892h0(kw2));
        ArrayList arrayList = new ArrayList();
        C6335d.m22919d().m23008u().mo22909i(f31531C0, "listSearchContact listSearchContact =" + listM98509h.size());
        if (listM98509h.size() > 500) {
            arrayList.addAll(listM98509h);
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C6335d.m22919d().mo22909i("ConversationFragment", "searchTime1:" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(listM98509h);
            List<ContactPersonInfo> listM98793N = C24207u.m98746M(getContext()).m98793N(1);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            C6335d.m22919d().mo22909i("ConversationFragment", "searchTime2:" + (jCurrentTimeMillis3 - jCurrentTimeMillis2));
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
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            C6335d.m22919d().mo22909i("ConversationFragment", "searchTime3:" + (jCurrentTimeMillis4 - jCurrentTimeMillis3));
            arrayList.addAll(listM98509h);
            arrayList.addAll(arrayList3);
        }
        C6335d.m22919d().m23008u().mo22909i(f31531C0, "listSearchContact listAllSeachResult=" + arrayList.size());
        return arrayList;
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m36327j9(ConversationSearchFragment conversationSearchFragment, List list) {
        if (!conversationSearchFragment.m36382ya()) {
            C6335d.m22919d().m23008u().mo22935D("不搜索聊天记录");
            list = new ArrayList();
        } else {
            C6335d.m22919d().m23008u().mo22935D("开始搜索聊天记录");
        }
        Collections.sort(list, conversationSearchFragment.f31570V);
        ArrayList arrayList = new ArrayList();
        if (!C33960f.m137131g(list)) {
            if (conversationSearchFragment.f31572X != 63) {
                SearchResultLabel searchResultLabel = new SearchResultLabel();
                searchResultLabel.setLabel(conversationSearchFragment.f31560L.getString(C8207R.string.message_chat_history));
                arrayList.add(searchResultLabel);
            }
            if (!conversationSearchFragment.f31568T && list.size() > 6) {
                C6335d.m22919d().m23008u().mo22935D("listAllResults 装载 6条 ");
                arrayList.addAll(list.subList(0, 6));
                List listSubList = list.subList(6, list.size());
                conversationSearchFragment.f31564P.clear();
                conversationSearchFragment.f31564P.addAll(listSubList);
                arrayList.add(new SearchResultLabel());
            } else {
                arrayList.addAll(list);
            }
        }
        conversationSearchFragment.f31563O.clear();
        conversationSearchFragment.f31563O.addAll(arrayList);
        conversationSearchFragment.m36322Ya(conversationSearchFragment.f31583n);
        conversationSearchFragment.f31579j.m35760m(conversationSearchFragment.f31563O);
        conversationSearchFragment.f31579j.m35759l(conversationSearchFragment.f31583n);
        conversationSearchFragment.f31579j.notifyDataSetChanged();
        conversationSearchFragment.f31574e.setLoadNextPageListener(conversationSearchFragment.new C9407a());
        conversationSearchFragment.f31565Q = 0;
        conversationSearchFragment.m36358Da();
    }

    /* renamed from: na */
    private void m36336na(ConversationInfo item) {
        if (TextUtils.isEmpty(C8717g0.m33295m0(item.getId()).m693e())) {
            startActivity(new Intent(this.f31560L, (Class<?>) LargeCourseMessageActivity.class));
        } else {
            m36334ma(item);
        }
    }

    /* renamed from: ra */
    private void m36344ra(ConversationInfo message) {
        MessageSpecies messageSpecies = (MessageSpecies) message.getTagObj2();
        if (messageSpecies == null) {
            return;
        }
        Intent intent = new Intent(this.f31560L, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("useClientTool", messageSpecies.getToolbarType());
        intent.putExtra("title", "");
        intent.putExtra("url", messageSpecies.getMessageListUrl());
        startActivity(intent);
    }

    /* renamed from: sa */
    private void m36346sa() {
        AccountManager.m97946E().m98008Y0(this, new C9418f0());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: A2 */
    public void mo35765A2(ConversationFolder folder) {
        m36342qa(folder);
    }

    /* renamed from: Ba */
    public final boolean m36357Ba() {
        if (!m36381xa() && this.f31572X != 64) {
            return false;
        }
        return true;
    }

    /* renamed from: Da */
    public final void m36358Da() {
        List<NoticeInfo> listM136098J;
        if (!m36357Ba()) {
            C6335d.m22919d().m23008u().mo22954v("不支持收搜通知");
            listM136098J = new ArrayList<>();
        } else {
            C6335d.m22919d().m23008u().mo22935D("开始搜索通知");
            listM136098J = this.f31584o.m136098J(this.f31583n, 0, 0, null, this.f31565Q);
        }
        if (!C33960f.m137131g(listM136098J)) {
            for (NoticeInfo noticeInfo : listM136098J) {
                if (noticeInfo != null) {
                    noticeInfo.setToNames((List) C40262a.m163449b(noticeInfo.getToNameStr(), new C9409b().m2969g()));
                    noticeInfo.setExtendParam((ExtendParam) C40262a.m163449b(noticeInfo.getExtendParamStr(), new C9411c().m2969g()));
                    noticeInfo.setIssuingArray((List) C40262a.m163449b(noticeInfo.getIssuingArrayStr(), new C9413d().m2969g()));
                    noticeInfo.setReceiverArray((ArrayList) C40262a.m163449b(noticeInfo.getReceiverArrayStr(), new C9415e().m2969g()));
                }
            }
            if (this.f31565Q == 0 && this.f31572X != 64) {
                SearchResultLabel searchResultLabel = new SearchResultLabel();
                searchResultLabel.setLabel(this.f31560L.getString(C8207R.string.in_box));
                this.f31563O.add(searchResultLabel);
            }
            this.f31563O.addAll(listM136098J);
            this.f31565Q += listM136098J.size();
            this.f31574e.setHasMoreData(true);
        } else {
            this.f31574e.setHasMoreData(false);
        }
        m36322Ya(this.f31583n);
        this.f31579j.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: E7 */
    public void mo35767E7(final ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 21) {
            ConversationFolderManager.FolderCache folderCache = (ConversationFolderManager.FolderCache) conversationInfo.getTagObj();
            if (folderCache != null) {
                Intent intent = new Intent(this.f31560L, (Class<?>) CreateConversationFolderActivity.class);
                intent.putExtra("conversationFolder", folderCache.folder);
                startActivity(intent);
            }
            this.f31574e.m107233N();
            return;
        }
        Intent intent2 = new Intent(this.f31560L, (Class<?>) MoveConversationFolderActivity.class);
        intent2.putExtra("conversationInfo", conversationInfo);
        Parcelable tagObj = conversationInfo.getTagObj();
        if (tagObj instanceof ConversationFolder) {
            intent2.putExtra("curFolderId", ((ConversationFolder) tagObj).getId());
        } else {
            intent2.putExtra("curFolderId", "0");
        }
        startActivity(intent2);
        this.f31574e.m107233N();
    }

    /* renamed from: Ea */
    public final boolean m36359Ea() {
        if (!m36381xa() && this.f31572X != 61) {
            return false;
        }
        return true;
    }

    @Override // com.chaoxing.mobile.main.C16970h.a
    /* renamed from: O1 */
    public void mo36092O1() {
        m36309N9();
        ConversationAdapter conversationAdapter = this.f31579j;
        if (conversationAdapter != null) {
            conversationAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: T9 */
    public void m36368T9(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() != 1 && conversationInfo.getType() != 2 && conversationInfo.getType() != 11) {
            if (conversationInfo.getType() == 21) {
                this.f31594y.m32786v(conversationInfo.getId(), new C9431n());
                return;
            }
        } else {
            C6335d.m22919d().m23008u().mo22909i(f31531C0, "deleteConversation delConversation");
            C8717g0.m33263a0(getContext(), conversationInfo.getId());
        }
        this.f31574e.m107233N();
        m36370Va();
    }

    /* renamed from: Wa */
    public void m36371Wa(final String kw2) {
        if (!C26119y.m106919e0(getContext()) && this.f31574e != null) {
            if (!this.f31554F && System.currentTimeMillis() - this.f31555G >= 300) {
                if (TextUtils.isEmpty(kw2)) {
                    return;
                }
                this.f31554F = true;
                C6335d.m22919d().mo22952m("startLoad...");
                if (!TextUtils.isEmpty(kw2) && !this.f31553E) {
                    this.f31574e.m107074y();
                }
                InterfaceC40497b<List<ConversationInfo>> interfaceC40497bM31224b = C40496a.m164887c().m31224b(new C9422h0(kw2), f31536Y0);
                this.f31566R = interfaceC40497bM31224b;
                interfaceC40497bM31224b.mo31204a(this, new C9424i0(kw2));
                return;
            }
            this.f31552D.removeMessages(1);
            this.f31552D.sendEmptyMessageDelayed(1, 200L);
        }
    }

    /* renamed from: Za */
    public <T extends View> T m36373Za(View view, int i11) {
        return (T) C6783l.m24761k(view, i11);
    }

    /* renamed from: aa */
    public void m36374aa(final String kw2) {
        C6335d.m22919d().m23008u().mo22935D("loadDatas....");
        f31544c1 = false;
        C8717g0.m33312u0(this.f31560L).m33363q1();
        if (this.f31557I) {
            this.f31574e.m107073x(false);
        }
        m36376ca(true);
        this.f31593x.m34271D();
        if (ConversationFolderManager.f28306h == null) {
            ConversationFolderManager conversationFolderManagerM32731F = ConversationFolderManager.m32731F(this.f31560L);
            this.f31594y = conversationFolderManagerM32731F;
            conversationFolderManagerM32731F.m32756Q();
        }
        m36371Wa(kw2);
        if (this.f31557I) {
            this.f31557I = false;
        }
    }

    @Override // am.InterfaceC0166f
    /* renamed from: d1 */
    public void mo929d1(int range) {
        C6335d.m22919d().mo22935D("onSelectRange = " + range);
        Intent intent = new Intent(this.f31560L, (Class<?>) ConversationSearchActivity.class);
        intent.putExtra(C0164d.f693a, range);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: d6 */
    public void mo35770d6(final ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 21) {
            new CustomerDialog(this.f31560L).m24858C(getString(C8207R.string.comment_delete_folder_message)).m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC9425j(conversationInfo)).show();
        } else {
            new CustomerDialog(this.f31560L).m24883z(C8207R.string.conversation_delete).m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC9429l(conversationInfo)).show();
        }
    }

    /* renamed from: fa */
    public final boolean m36377fa() {
        return m36381xa();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: m2 */
    public void mo35771m2(ConversationInfo conversationInfo) {
        m36313Qa();
        this.f31574e.m107233N();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f31569U = arguments.getInt(C10883e.f36843a);
        }
        this.f31589t = new ArrayList();
        ConversationAdapter conversationAdapter = new ConversationAdapter(this.f31560L, this.f31589t);
        this.f31579j = conversationAdapter;
        conversationAdapter.m35758k(this);
        this.f31579j.m35762o(this.f31571W);
        this.f31579j.m35761n(this.f31573Y);
        this.f31579j.m35757j(this.f31561M);
        this.f31579j.m35763p(true);
        this.f31574e.setAdapter((BaseAdapter) this.f31579j);
        this.f31574e.setOnItemClickListener(new C9414d0());
        this.f31574e.setOnScrollListener(new C9416e0());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        NoticeInfo noticeInfo;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3) {
            if (resultCode == -1) {
                this.f31579j.notifyDataSetChanged();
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
                        this.f31594y.m32763X(conversationInfo);
                        m36370Va();
                        return;
                    } else {
                        this.f31594y.m32759T(conversationInfo);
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
                if (this.f31563O != null) {
                    while (id2 < this.f31563O.size()) {
                        Parcelable parcelable = this.f31563O.get(id2);
                        if ((parcelable instanceof NoticeInfo) && ((NoticeInfo) parcelable).getId() == noticeInfo.getId()) {
                            this.f31563O.remove(id2);
                            this.f31563O.add(id2, noticeInfo);
                            this.f31579j.notifyDataSetChanged();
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
                NoticeInfo noticeInfo2 = (NoticeInfo) C12265d.m47318b().m47321d("noticeInfo");
                if (noticeInfo2 != null) {
                    C12265d.m47318b().m47320c("noticeInfo");
                }
                Folders folders = (Folders) data.getParcelableExtra("folder");
                if (noticeInfo2 != null) {
                    if (noticeInfo2.getFolderId() != 0) {
                        Folders foldersM136035n = this.f31585p.m136035n(noticeInfo2.getFolderId() + "");
                        if (foldersM136035n != null) {
                            foldersM136035n.setNoticeCount(foldersM136035n.getNoticeCount() - 1);
                            if (noticeInfo2.getIsread() == 0 || noticeInfo2.getReadStatus() == 1) {
                                foldersM136035n.setNoReadCount(foldersM136035n.getNoReadCount() - 1);
                            }
                            this.f31585p.m136038q(foldersM136035n);
                        }
                    }
                    if (folders != null) {
                        folders.setNoticeCount(folders.getNoticeCount() + 1);
                        if (noticeInfo2.getIsread() == 0 || noticeInfo2.getReadStatus() == 1) {
                            folders.setNoReadCount(folders.getNoReadCount() + 1);
                        }
                        this.f31585p.m136038q(folders);
                    }
                    if (folders != null) {
                        id2 = folders.getId();
                    }
                    noticeInfo2.setFolderId(id2);
                    this.f31584o.m136144s0(noticeInfo2, AccountManager.m97946E().m97969F().getPuid());
                    m36326ga(folders, noticeInfo2);
                    C6518a.m23606k(this.f31560L, "操作成功").m23623s();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 23) {
            if (resultCode == -1) {
                getActivity().setResult(-1, new Intent());
                getActivity().finish();
                return;
            }
            return;
        }
        if (requestCode == 65281) {
            C40307a.m163716j().mo63289a(requestCode, resultCode, data);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f31560L = getActivity();
        this.f31580k = getLoaderManager();
        this.f31591v = C35189c.m139842N(this.f31560L);
        this.f31592w = C8768q1.m33733O0(this.f31560L);
        this.f31593x = new C8814z2(this.f31560L);
        this.f31561M = new C24183b(getContext());
        this.f31584o = C33659h.m136085t(this.f31560L);
        this.f31585p = C33655d.m136028m(this.f31560L);
        this.f31586q = C33660i.m136161l(this.f31560L);
        this.f31587r = C19073m.m75081t(this.f31560L);
        this.f31588s = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        m36372X9();
        ((NotificationManager) this.f31560L.getSystemService("notification")).cancelAll();
        this.f31552D = new HandlerC9427k();
        EventBus.getDefault().register(this);
        m36315Sa();
        this.f31562N = (MessageSearchViewModel) new ViewModelProvider(this).get(MessageSearchViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_conversation_search, (ViewGroup) null);
        m36321Y9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C16970h.m65790m(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f31552D.removeCallbacksAndMessages(null);
        this.f31592w.m33912x2(null);
        EventBus.getDefault().unregister(this);
        this.f31561M.m98438q();
    }

    @Subscribe
    public void onDoubleClickMessageIcon(C32566o event) {
        if (getUserVisibleHint()) {
            m36312Pa();
        }
    }

    @Subscribe
    public void onNoticeOper(C33982d noticeOperEvent) {
        NoticeInfo noticeInfoM137261a = noticeOperEvent.m137261a();
        if (noticeOperEvent.m137262b() == 1) {
            List<Parcelable> list = this.f31563O;
            if (list != null) {
                for (Parcelable parcelable : list) {
                    if (parcelable instanceof NoticeInfo) {
                        NoticeInfo noticeInfo = (NoticeInfo) parcelable;
                        if (noticeInfo.getId() == noticeInfoM137261a.getId()) {
                            this.f31563O.remove(noticeInfo);
                            this.f31579j.notifyDataSetChanged();
                            return;
                        }
                    }
                }
                return;
            }
            return;
        }
        if (noticeOperEvent.m137262b() == 2 && this.f31563O != null) {
            for (int i11 = 0; i11 < this.f31563O.size(); i11++) {
                Parcelable parcelable2 = this.f31563O.get(i11);
                if ((parcelable2 instanceof NoticeInfo) && ((NoticeInfo) parcelable2).getId() == noticeInfoM137261a.getId()) {
                    this.f31563O.remove(i11);
                    this.f31563O.add(i11, noticeInfoM137261a);
                    this.f31579j.notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f31574e.m107233N();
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

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: t3 */
    public void mo35773t3(ConversationInfo conversationInfo) {
        C6335d.m22919d().m23008u().mo22909i(f31531C0, "onClickIcon...");
        m36308Ma(conversationInfo.getId());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: t6 */
    public void mo35774t6(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 21) {
            ConversationFolderManager.FolderCache folderCache = (ConversationFolderManager.FolderCache) conversationInfo.getTagObj();
            if (ConversationFolderManager.f28309k.equals(conversationInfo.getId())) {
                m36364P9(folderCache);
                return;
            } else {
                m36363O9(folderCache);
                return;
            }
        }
        if (conversationInfo.getType() == 3) {
            m36361Ha(getString(C8207R.string.message_tip_clear_notice_unread), new C9430m());
            return;
        }
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(conversationInfo.getId());
        if (conversation != null) {
            this.f31592w.m33850T1(conversation);
            m36370Va();
        }
    }

    /* renamed from: ta */
    public final void m36380ta(ConversationInfo info) {
        C24204b.m98739t();
        startActivity(new Intent(this.f31560L, (Class<?>) CommentValidateMsgActivity.class));
        if (info.getUnReadCount() > 0) {
            this.f31593x.m34286o(ConversationInfo.convertToMessageSpeciesType(info.getType()));
        }
    }

    /* renamed from: ya */
    public final boolean m36382ya() {
        if (!m36381xa() && this.f31572X != 63) {
            return false;
        }
        return true;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: z6 */
    public void mo35775z6(ConversationInfo conversationInfo, boolean add) {
        ValidateFriendActivity.m100022q5(getActivity(), 3, conversationInfo.getId(), !add);
    }

    /* renamed from: za */
    public final boolean m36383za() {
        if (!m36381xa() && this.f31572X != 62) {
            return false;
        }
        return true;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: A5 */
    public void mo35766A5(ConversationInfo conversationInfo) {
    }

    /* renamed from: Ja */
    public void m36362Ja() {
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: L5 */
    public void mo36086L5() {
    }

    /* renamed from: ba */
    public void m36375ba() {
    }

    @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26127c
    /* renamed from: h8 */
    public void mo36123h8() {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: n6 */
    public void mo35772n6(ConversationInfo conversationInfo, boolean isMark) {
    }
}
