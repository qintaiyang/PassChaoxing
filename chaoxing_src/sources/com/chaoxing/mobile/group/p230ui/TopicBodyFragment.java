package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import bi.C2978c;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.bean.AttGroup;
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.util.C10014f0;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.bean.DiscussionDetail;
import com.chaoxing.mobile.course.persistence.C11603x;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardHeader;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14133d0;
import com.chaoxing.mobile.group.C14166e0;
import com.chaoxing.mobile.group.C14168f0;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.C16018y;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.InterfaceC14165e;
import com.chaoxing.mobile.group.NetWorkChangeReceiver;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.PraiseReplyResult;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.ReplyPosition;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.TopicEditResult;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicInfo;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.TopicReplyCache;
import com.chaoxing.mobile.group.TopicReplyOrder;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.RewardUserInfo;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.bean.TopicClassItem;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.dao.C14140c0;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment;
import com.chaoxing.mobile.group.p230ui.C15859d2;
import com.chaoxing.mobile.group.p230ui.C15864e2;
import com.chaoxing.mobile.group.p230ui.ViewTopicBody;
import com.chaoxing.mobile.group.p230ui.ViewTopicReplyListFooter;
import com.chaoxing.mobile.group.topic.C14531c;
import com.chaoxing.mobile.group.topic.TopicFolderListActivity;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.group.widget.C16007e;
import com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog;
import com.chaoxing.mobile.group.widget.TopicListView;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.main.Model.CurrentUserAuth;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.mobile.note.util.C18585c;
import com.chaoxing.mobile.notify.NoticeReplyTopResult;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.view.ScreenCastController;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshListView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import dk.C32627y;
import hk.C33668q;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jm.C35164d;
import ml.C37773j;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p1017vh.C40750m;
import p1063wv.C41243d;
import p1082xd.C41380a;
import p1122yh.C41636c;
import p501d1.InterfaceC32369r;
import p509d9.InterfaceC32467c;
import p514df.C32548f;
import p514df.C32580v;
import p693js.C35189c;
import p774n2.C37850f;
import p899qv.C39327a;
import p968ts.C40349c;
import p985ud.InterfaceC40499d;
import p995up.C40551a;
import re.C39511a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicBodyFragment extends BaseFragment2 implements InterfaceC32467c, BaseReplyEditorFragment.InterfaceC14603t {

    /* renamed from: A2 */
    public static final int f53817A2 = 6;

    /* renamed from: B2 */
    public static final int f53818B2 = 7;

    /* renamed from: C2 */
    public static final int f53819C2 = 8;

    /* renamed from: D2 */
    public static final int f53820D2 = 9;

    /* renamed from: E2 */
    public static final int f53821E2 = 10;

    /* renamed from: F2 */
    public static final int f53822F2 = 11;

    /* renamed from: G2 */
    public static final int f53823G2 = 12;

    /* renamed from: H2 */
    public static final int f53824H2 = 13;

    /* renamed from: I2 */
    public static final int f53825I2 = 14;

    /* renamed from: J2 */
    public static final int f53826J2 = 15;

    /* renamed from: K2 */
    public static final int f53827K2 = 14;

    /* renamed from: L2 */
    public static final int f53828L2 = 15;

    /* renamed from: M2 */
    public static final int f53829M2 = 1080;

    /* renamed from: N2 */
    public static final int f53830N2 = 0;

    /* renamed from: O2 */
    public static final int f53831O2 = 1;

    /* renamed from: P2 */
    public static final int f53832P2 = 2;

    /* renamed from: Q2 */
    public static final int f53833Q2 = 3;

    /* renamed from: R2 */
    public static final int f53834R2 = 4;

    /* renamed from: S2 */
    public static final int f53835S2 = 5;

    /* renamed from: T2 */
    public static final int f53836T2 = 6;

    /* renamed from: U2 */
    public static final int f53837U2 = 7;

    /* renamed from: V2 */
    public static final int f53838V2 = 8;

    /* renamed from: W2 */
    public static final int f53839W2 = 9;

    /* renamed from: X2 */
    public static final int f53840X2 = 10;

    /* renamed from: Y2 */
    public static final int f53841Y2 = 11;

    /* renamed from: Z2 */
    public static final int f53842Z2 = 0;

    /* renamed from: a3 */
    public static final int f53843a3 = 1;

    /* renamed from: b3 */
    public static final int f53844b3 = 20;

    /* renamed from: c3 */
    public static final int f53845c3 = 1080;

    /* renamed from: d3 */
    public static final int f53846d3 = 1080;

    /* renamed from: e3 */
    public static final String f53847e3 = "TopicBodyFragment";

    /* renamed from: f3 */
    public static String f53848f3 = "排序";

    /* renamed from: g3 */
    public static String f53849g3 = "批量打分";

    /* renamed from: o2 */
    public static final int f53850o2 = 65281;

    /* renamed from: p2 */
    public static final int f53851p2 = 65285;

    /* renamed from: q2 */
    public static final int f53852q2 = 65446;

    /* renamed from: r2 */
    public static final int f53853r2 = 65447;

    /* renamed from: s2 */
    public static final int f53854s2 = 65448;

    /* renamed from: t2 */
    public static final int f53855t2 = 65449;

    /* renamed from: u2 */
    public static final int f53856u2 = 123123;

    /* renamed from: v2 */
    public static final int f53857v2 = 36929;

    /* renamed from: w2 */
    public static final int f53858w2 = 1;

    /* renamed from: x2 */
    public static final int f53859x2 = 3;

    /* renamed from: y2 */
    public static final int f53860y2 = 4;

    /* renamed from: z2 */
    public static final int f53861z2 = 5;

    /* renamed from: A */
    public C15885i3 f53862A;

    /* renamed from: A1 */
    public int f53863A1;

    /* renamed from: B */
    public C41636c f53864B;

    /* renamed from: C */
    public View f53866C;

    /* renamed from: C0 */
    public Button f53867C0;

    /* renamed from: C1 */
    public String f53868C1;

    /* renamed from: D */
    public View f53869D;

    /* renamed from: D1 */
    public String f53870D1;

    /* renamed from: E */
    public View f53871E;

    /* renamed from: E1 */
    public ScreenCastController f53872E1;

    /* renamed from: F */
    public ViewTopicBody f53873F;

    /* renamed from: G */
    public int f53875G;

    /* renamed from: H */
    public long f53877H;

    /* renamed from: H1 */
    public TopicArgsBean f53878H1;

    /* renamed from: I1 */
    public long f53880I1;

    /* renamed from: J */
    public InputMethodManager f53881J;

    /* renamed from: K */
    public TopicReply f53883K;

    /* renamed from: L */
    public boolean f53885L;

    /* renamed from: L1 */
    public LiveData<TDataList<TopicReply>> f53886L1;

    /* renamed from: M */
    public int f53887M;

    /* renamed from: M1 */
    public TopicDetailViewModel f53888M1;

    /* renamed from: N */
    public int f53889N;

    /* renamed from: O */
    public int f53891O;

    /* renamed from: O1 */
    public TopicReplyEditorFragment f53892O1;

    /* renamed from: P */
    public boolean f53893P;

    /* renamed from: P0 */
    public boolean f53894P0;

    /* renamed from: P1 */
    public View f53895P1;

    /* renamed from: Q */
    public TopicReplyOrder f53896Q;

    /* renamed from: Q1 */
    public View f53897Q1;

    /* renamed from: R */
    public LayoutInflater f53898R;

    /* renamed from: R1 */
    public TextView f53899R1;

    /* renamed from: S */
    public boolean f53900S;

    /* renamed from: T */
    public boolean f53902T;

    /* renamed from: U */
    public TopicReply f53904U;

    /* renamed from: U1 */
    public int f53905U1;

    /* renamed from: V */
    public C14140c0 f53906V;

    /* renamed from: V0 */
    public String f53907V0;

    /* renamed from: V1 */
    public long f53908V1;

    /* renamed from: W */
    public RelativeLayout f53909W;

    /* renamed from: X */
    public ImageView f53912X;

    /* renamed from: X0 */
    public boolean f53913X0;

    /* renamed from: X1 */
    public C18585c f53914X1;

    /* renamed from: Y */
    public ImageView f53915Y;

    /* renamed from: Y0 */
    public TopicInfo f53916Y0;

    /* renamed from: Y1 */
    public ArrayList<TopicClassItem> f53917Y1;

    /* renamed from: Z */
    public TextView f53918Z;

    /* renamed from: Z0 */
    public TopicFolder f53919Z0;

    /* renamed from: Z1 */
    public CourseTopicListTitleBarDialog f53920Z1;

    /* renamed from: a0 */
    public TextView f53921a0;

    /* renamed from: a2 */
    public TopicClassItem f53923a2;

    /* renamed from: b0 */
    public Button f53924b0;

    /* renamed from: c0 */
    public TextView f53927c0;

    /* renamed from: c2 */
    public boolean f53929c2;

    /* renamed from: e1 */
    public int f53932e1;

    /* renamed from: g1 */
    public boolean f53936g1;

    /* renamed from: i */
    public Activity f53940i;

    /* renamed from: i1 */
    public C16694s1 f53941i1;

    /* renamed from: i2 */
    public boolean f53942i2;

    /* renamed from: j */
    public LoaderManager f53943j;

    /* renamed from: j2 */
    public boolean f53945j2;

    /* renamed from: k */
    public Bundle f53946k;

    /* renamed from: k2 */
    public boolean f53948k2;

    /* renamed from: l */
    public Group f53949l;

    /* renamed from: m */
    public Topic f53952m;

    /* renamed from: m2 */
    public C21127j f53954m2;

    /* renamed from: n */
    public TopicBody f53955n;

    /* renamed from: n2 */
    public int f53957n2;

    /* renamed from: o */
    public Handler f53958o;

    /* renamed from: o1 */
    public View f53959o1;

    /* renamed from: p */
    public String f53960p;

    /* renamed from: p1 */
    public int f53961p1;

    /* renamed from: q */
    public CToolbar f53962q;

    /* renamed from: q1 */
    public Button f53963q1;

    /* renamed from: r */
    public ActionView f53964r;

    /* renamed from: s */
    public AppCompatTextView f53966s;

    /* renamed from: t */
    public ActionView f53968t;

    /* renamed from: t1 */
    public View f53969t1;

    /* renamed from: u */
    public ActionView f53970u;

    /* renamed from: u1 */
    public NetWorkChangeReceiver f53971u1;

    /* renamed from: v */
    public View f53972v;

    /* renamed from: w */
    public TopicListView f53974w;

    /* renamed from: x */
    public ViewTopicReplyListFooter f53976x;

    /* renamed from: x1 */
    public boolean f53977x1;

    /* renamed from: y1 */
    public CourseGroupClassItem f53979y1;

    /* renamed from: y */
    public List<TopicReply> f53978y = new ArrayList();

    /* renamed from: z */
    public boolean f53980z = false;

    /* renamed from: I */
    public boolean f53879I = false;

    /* renamed from: W0 */
    public int f53910W0 = 0;

    /* renamed from: a1 */
    public ArrayList<TopicFolder> f53922a1 = new ArrayList<>();

    /* renamed from: b1 */
    public boolean f53925b1 = false;

    /* renamed from: c1 */
    public boolean f53928c1 = false;

    /* renamed from: d1 */
    public ArrayList<Topic> f53930d1 = new ArrayList<>();

    /* renamed from: f1 */
    public RewardUserInfo f53934f1 = new RewardUserInfo();

    /* renamed from: h1 */
    public List<TopicReply> f53938h1 = new ArrayList();

    /* renamed from: j1 */
    public C15374h1 f53944j1 = new C15374h1();

    /* renamed from: k1 */
    public boolean f53947k1 = false;

    /* renamed from: l1 */
    public boolean f53950l1 = false;

    /* renamed from: m1 */
    public boolean f53953m1 = false;

    /* renamed from: n1 */
    public boolean f53956n1 = false;

    /* renamed from: r1 */
    public Intent f53965r1 = new Intent();

    /* renamed from: s1 */
    public Intent f53967s1 = new Intent();

    /* renamed from: v1 */
    public boolean f53973v1 = true;

    /* renamed from: w1 */
    public boolean f53975w1 = false;

    /* renamed from: z1 */
    public boolean f53981z1 = false;

    /* renamed from: B1 */
    public String f53865B1 = "";

    /* renamed from: F1 */
    public HandlerC15389m1 f53874F1 = new HandlerC15389m1(this, null);

    /* renamed from: G1 */
    public boolean f53876G1 = true;

    /* renamed from: J1 */
    public String f53882J1 = "";

    /* renamed from: K1 */
    public String f53884K1 = "";

    /* renamed from: N1 */
    public boolean f53890N1 = false;

    /* renamed from: S1 */
    public int f53901S1 = 0;

    /* renamed from: T1 */
    public String f53903T1 = "topic_reply";

    /* renamed from: W1 */
    public int f53911W1 = 0;

    /* renamed from: b2 */
    public CToolbar.InterfaceC8173c f53926b2 = new C15421z0();

    /* renamed from: d2 */
    public C8162a.d f53931d2 = new C15366f();

    /* renamed from: e2 */
    public boolean f53933e2 = false;

    /* renamed from: f2 */
    public InterfaceC14165e f53935f2 = new C15396p();

    /* renamed from: g2 */
    public DialogInterface.OnDismissListener f53937g2 = new DialogInterfaceOnDismissListenerC15418y();

    /* renamed from: h2 */
    public CourseTopicListTitleBarDialog.InterfaceC15974e<TopicClassItem> f53939h2 = new C15420z();

    /* renamed from: l2 */
    public C14166e0 f53951l2 = new C15376i0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$a */
    public class RunnableC15351a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RunnableC15351a runnableC15351a = RunnableC15351a.this;
                TopicBodyFragment.this.m59550od(runnableC15351a.val$position);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC15351a(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TopicBodyFragment.this.isAdded() && !TopicBodyFragment.this.isDetached()) {
                TopicBodyFragment.this.f53974w.setSelection(this.val$position + TopicBodyFragment.this.f53974w.getHeaderViewsCount() + TopicBodyFragment.this.f53864B.m168607b());
                new Handler().postDelayed(new a(), 200L);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$a0 */
    public class C15352a0 implements Observer<C32518b<Result>> {
        public C15352a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) throws Resources.NotFoundException {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Result result = apiResponse.f125855c;
                    if (result != null) {
                        TopicBodyFragment.this.m59475Ec(result);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$a1 */
    public class ViewOnClickListenerC15353a1 implements View.OnClickListener {
        public ViewOnClickListenerC15353a1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicBodyFragment.this.m59508Wd();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$b */
    public class C15354b implements Comparator<TopicReply> {
        public C15354b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TopicReply lhs, TopicReply rhs) {
            if (lhs.getTop() == rhs.getTop()) {
                if (TopicBodyFragment.this.f53896Q.getOrders() == 0) {
                    if (lhs.getCreate_time() >= rhs.getCreate_time()) {
                        return 1;
                    }
                    return -1;
                }
                if (TopicBodyFragment.this.f53896Q.getOrders() == 2) {
                    if (lhs.getPraiseCount() == rhs.getPraiseCount()) {
                        if (lhs.getCreate_time() >= rhs.getCreate_time()) {
                            return 1;
                        }
                        return -1;
                    }
                    if (lhs.getPraiseCount() <= rhs.getPraiseCount()) {
                        return 1;
                    }
                    return -1;
                }
                if (lhs.getCreate_time() < rhs.getCreate_time()) {
                    return 1;
                }
                return -1;
            }
            if (lhs.getTop() <= rhs.getTop()) {
                return 1;
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$b0 */
    public class C15355b0 extends C2815a<List<TopicClassItem>> {
        public C15355b0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$b1 */
    public class ViewOnClickListenerC15356b1 implements View.OnClickListener {
        public ViewOnClickListenerC15356b1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicBodyFragment.this.f53952m != null && TopicBodyFragment.this.f53952m.getGroup() != null) {
                C14125v.m54295j(TopicBodyFragment.this.getActivity(), TopicBodyFragment.this.f53952m.getGroup());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$c */
    public class C15357c implements InterfaceC40499d<TData<PraiseResult>> {
        public C15357c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> data) {
            if (TopicBodyFragment.this.isAdded()) {
                TopicBodyFragment.this.f53924b0.setClickable(true);
                TopicBodyFragment.this.f53981z1 = true;
                if (data.getResult() == 1) {
                    C14183l.m54785a().m54786b();
                    if (TopicBodyFragment.this.f53955n.getIsPraise() == 0) {
                        TopicBodyFragment.this.f53955n.setIsPraise(1);
                        TopicBodyFragment.this.f53952m.setIsPraise(TopicBodyFragment.this.f53955n.getIsPraise());
                        TopicBodyFragment.this.f53955n.setPraise_count(TopicBodyFragment.this.f53955n.getPraise_count() + 1);
                        TopicBodyFragment.this.f53955n.addS_praisecount(1);
                        TopicBodyFragment.this.f53952m.setPraise_count(TopicBodyFragment.this.f53955n.getPraise_count());
                        TopicBodyFragment.this.f53952m.addS_praisecount(1);
                        PraiseUser praiseUser = new PraiseUser();
                        praiseUser.setUid(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
                        praiseUser.setUname(AccountManager.m97946E().m97969F().getName());
                        List<PraiseUser> praise_users = TopicBodyFragment.this.f53955n.getPraise_users();
                        if (praise_users == null) {
                            praise_users = new ArrayList<>();
                            TopicBodyFragment.this.f53955n.setPraise_users(praise_users);
                        }
                        TopicBodyFragment.this.m59510Xd();
                        praise_users.add(0, praiseUser);
                        GroupManager.m53092I(TopicBodyFragment.this.f53940i).m53131c0(TopicBodyFragment.this.f53955n.getId());
                    } else {
                        TopicBodyFragment.this.f53955n.setIsPraise(0);
                        TopicBodyFragment.this.f53952m.setIsPraise(TopicBodyFragment.this.f53955n.getIsPraise());
                        if (TopicBodyFragment.this.f53955n.getPraise_count() > 0) {
                            TopicBodyFragment.this.f53955n.setPraise_count(TopicBodyFragment.this.f53955n.getPraise_count() - 1);
                            TopicBodyFragment.this.f53955n.addS_praisecount(-1);
                            TopicBodyFragment.this.f53952m.setPraise_count(TopicBodyFragment.this.f53955n.getPraise_count());
                            TopicBodyFragment.this.f53952m.setS_praisecount(TopicBodyFragment.this.f53955n.getS_praisecount());
                            List<PraiseUser> praise_users2 = TopicBodyFragment.this.f53955n.getPraise_users();
                            if (praise_users2 != null) {
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= praise_users2.size()) {
                                        break;
                                    }
                                    if ((praise_users2.get(i11).getUid() + "").equals(AccountManager.m97946E().m97969F().getUid())) {
                                        praise_users2.remove(i11);
                                        break;
                                    }
                                    i11++;
                                }
                            }
                        }
                        GroupManager.m53092I(TopicBodyFragment.this.f53940i).m53144n(TopicBodyFragment.this.f53955n.getId());
                    }
                    C14133d0.m54344a().m54347d(TopicBodyFragment.this.f53952m, NotifyFrom.TOPICBODY);
                    TopicBodyFragment.this.f53873F.setPraiseState(TopicBodyFragment.this.f53955n.getIsPraise());
                    TopicBodyFragment.this.f53873F.setPraiseUsers(TopicBodyFragment.this.f53952m);
                    TopicBodyFragment.this.m59497Qd();
                    if (!TopicBodyFragment.this.isAdded()) {
                        return;
                    }
                    TopicBodyFragment.this.m59493Od();
                    TopicBodyFragment.this.f53873F.m61042d0(TopicBodyFragment.this.f53952m.getS_praiseCount2());
                    TopicBodyFragment topicBodyFragment = TopicBodyFragment.this;
                    topicBodyFragment.m59542le(topicBodyFragment.f53955n.getS_praiseCount2());
                    EventBus.getDefault().post(new C15935u2(TopicBodyFragment.this.f53952m, false));
                    C14108f0.m54197h().m54206F(TopicBodyFragment.this.f53955n.getUuid(), TopicBodyFragment.this.f53955n.getIsPraise(), "");
                } else {
                    String errorMsg = data.getErrorMsg();
                    if (C26117w.m106865q(errorMsg)) {
                        errorMsg = TopicBodyFragment.this.f53955n.getIsPraise() == 0 ? "点赞失败了" : "取消点赞失败了";
                    }
                    C6518a.m23606k(TopicBodyFragment.this.f53940i, errorMsg).m23623s();
                }
                TopicBodyFragment.this.f53885L = false;
                C14133d0.m54344a().m54350g(TopicBodyFragment.this.f53885L, NotifyFrom.TOPICBODY, TopicBodyFragment.this.f53952m);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$c0 */
    public class C15358c0 implements C16018y.e {
        public C15358c0() {
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        /* renamed from: a */
        public void mo59567a(ScoreItem aScore, String msg) {
            if (aScore != null) {
                TopicBodyFragment.this.f53873F.setMarkScoreView(aScore.getAvg_score());
                if (TopicBodyFragment.this.f53952m.getScore() != null) {
                    aScore.setScoreRange(TopicBodyFragment.this.f53952m.getScore().getScoreRange());
                }
                TopicBodyFragment.this.f53952m.setScore(aScore);
                TopicBodyFragment.this.f53955n.setScore(aScore);
                C6518a.m23606k(TopicBodyFragment.this.f53940i, msg).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        public void onError(String msg) {
            C6518a.m23606k(TopicBodyFragment.this.f53940i, msg).m23623s();
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        public void onComplete() {
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$c1 */
    public class RunnableC15359c1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15359c1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TopicBodyFragment.this.isAdded() && !TopicBodyFragment.this.isDetached()) {
                if (TopicBodyFragment.this.f53896Q.getOrders() == 1) {
                    TopicBodyFragment.this.f53974w.setSelection(TopicBodyFragment.this.f53961p1);
                } else {
                    TopicBodyFragment.this.f53974w.setSelection(TopicBodyFragment.this.f53961p1 + TopicBodyFragment.this.f53974w.getHeaderViewsCount() + TopicBodyFragment.this.f53864B.m168607b());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$d */
    public class C15360d implements ScreenCastController.InterfaceC24791e {

        /* renamed from: a */
        public final /* synthetic */ ClassCastScreenManager f53989a;

        /* renamed from: b */
        public final /* synthetic */ String f53990b;

        /* renamed from: c */
        public final /* synthetic */ long f53991c;

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: a */
        public void mo25892a(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(1);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: c */
        public void mo25893c(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(2);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        public C15360d(final ClassCastScreenManager val$manager, final String val$uuid, final long val$topicId) {
            this.f53989a = val$manager;
            this.f53990b = val$uuid;
            this.f53991c = val$topicId;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: d */
        public void mo25894d(int clickMode) {
            C40349c.m163836b().m163841g(0);
            int iM59478Gc = TopicBodyFragment.this.m59478Gc();
            if (iM59478Gc != -1) {
                ClassCastScreenManager.m101093h().m101105J(0, 0, "", C21883s.m86739J8(((TopicReply) TopicBodyFragment.this.f53862A.getItem(iM59478Gc)).getUuid()), clickMode);
            } else {
                this.f53989a.m101111P(this.f53990b, this.f53991c, 0, clickMode);
            }
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: e */
        public void mo25895e(int clickMode) {
            C40349c.m163836b().m163841g(0);
            int iM59478Gc = TopicBodyFragment.this.m59478Gc();
            if (iM59478Gc != -1) {
                ClassCastScreenManager.m101093h().m101105J(0, 1, "", C21883s.m86739J8(((TopicReply) TopicBodyFragment.this.f53862A.getItem(iM59478Gc)).getUuid()), clickMode);
            } else {
                this.f53989a.m101111P(this.f53990b, this.f53991c, 1, clickMode);
            }
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: t */
        public void mo25896t() {
            C40349c.m163836b().m163841g(0);
            int iM59478Gc = TopicBodyFragment.this.m59478Gc();
            if (iM59478Gc != -1) {
                ClassCastScreenManager.m101093h().m101105J(0, -1, "", C21883s.m86739J8(((TopicReply) TopicBodyFragment.this.f53862A.getItem(iM59478Gc)).getUuid()), 2);
            } else {
                this.f53989a.m101111P(this.f53990b, this.f53991c, -1, 2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$d0 */
    public class C15361d0 implements C2978c.c {

        /* renamed from: a */
        public final /* synthetic */ C2978c f53993a;

        public C15361d0(final C2978c val$pwMenu) {
            this.f53993a = val$pwMenu;
        }

        @Override // bi.C2978c.c
        public void onClickItem(String item) {
            this.f53993a.m4401f();
            TopicBodyFragment.this.m59452vd(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$d1 */
    public class C15362d1 implements Observer<TDataList<TopicReply>> {
        public C15362d1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataList<TopicReply> topicReplyTDataList) {
            C6784m.m24778n(TopicBodyFragment.this.f53869D, 8);
            if (topicReplyTDataList.getResult() == 1 && topicReplyTDataList.getData() != null) {
                if (C26117w.m106867s(TopicBodyFragment.this.f53882J1)) {
                    TopicBodyFragment.this.f53978y.clear();
                }
                TList<TopicReply> data = topicReplyTDataList.getData();
                int lastPage = data.getLastPage();
                if (!C26117w.m106867s(data.getLastValue())) {
                    TopicBodyFragment.this.f53882J1 = data.getLastValue();
                }
                if (!C26117w.m106867s(data.getLastAuxValue())) {
                    TopicBodyFragment.this.f53884K1 = data.getLastAuxValue();
                }
                List<TopicReply> list = data.getList();
                if (list != null) {
                    if (!list.isEmpty() && TopicBodyFragment.this.f53873F != null && TopicBodyFragment.this.f53952m != null) {
                        TopicBodyFragment.this.f53873F.m61034V(true, TopicBodyFragment.this.f53952m);
                    }
                    for (int i11 = 0; i11 < TopicBodyFragment.this.f53978y.size(); i11++) {
                        TopicReply topicReply = (TopicReply) TopicBodyFragment.this.f53978y.get(i11);
                        int i12 = 0;
                        while (true) {
                            if (i12 < list.size()) {
                                TopicReply topicReply2 = list.get(i12);
                                if (topicReply.getId() == topicReply2.getId()) {
                                    topicReply.setScore(topicReply2.getScore());
                                    topicReply.setSecond_data(topicReply2.getSecond_data());
                                    list.remove(i12);
                                    break;
                                }
                                i12++;
                            }
                        }
                    }
                    TopicBodyFragment.this.m59515ac(list);
                    if (list.size() > 0) {
                        TopicBodyFragment.this.f53978y.addAll(data.getList());
                    }
                }
                if (TopicBodyFragment.this.f53889N == 14 && TopicBodyFragment.this.f53978y.isEmpty() && SystemClock.elapsedRealtime() - TopicBodyFragment.this.f53908V1 > 3000) {
                    C6518a.m23606k(TopicBodyFragment.this.getActivity(), TopicBodyFragment.this.getString(C8207R.string.topicbody_notopicsearch_text)).m23618n(17, 0, 0).m23623s();
                    TopicBodyFragment.this.f53908V1 = SystemClock.elapsedRealtime();
                }
                TopicBodyFragment.this.m59522ce();
                TopicBodyFragment.this.m59407hd();
                TopicBodyFragment.this.m59491Nd();
                TopicBodyFragment.this.m59479Hc();
                if (lastPage == 0) {
                    TopicBodyFragment.this.f53890N1 = true;
                    TopicBodyFragment.this.f53976x.setLoadMoreEnable(true);
                    TopicBodyFragment.this.f53976x.m61083j(TopicBodyFragment.this.getString(C8207R.string.topiclist_code_load_more));
                } else {
                    TopicBodyFragment.this.f53890N1 = false;
                    TopicBodyFragment.this.f53976x.setLoadMoreEnable(false);
                    if (TopicBodyFragment.this.f53978y.size() == 0) {
                        TopicBodyFragment.this.f53976x.m61082i("");
                    } else {
                        TopicBodyFragment.this.f53976x.m61082i(TopicBodyFragment.this.getString(C8207R.string.topiclist_code_thatall));
                    }
                }
                if (TopicBodyFragment.this.f53950l1) {
                    TopicBodyFragment.this.f53950l1 = false;
                    TopicBodyFragment.this.f53974w.m107125i();
                }
                TopicBodyFragment.this.m59497Qd();
                if (TopicBodyFragment.this.f53929c2 && TopicBodyFragment.this.f53978y.size() > 0) {
                    if (TopicBodyFragment.this.f53974w.getCount() > TopicBodyFragment.this.f53974w.getHeaderViewsCount() + TopicBodyFragment.this.f53864B.m168607b()) {
                        TopicBodyFragment.this.f53974w.setSelection(TopicBodyFragment.this.f53974w.getCount() - 1);
                    }
                }
            }
            TopicBodyFragment.this.f53976x.m61080g();
            TopicBodyFragment.this.f53874F1.loadComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$e */
    public class C15363e implements ScreenCastController.InterfaceC24792f {

        /* renamed from: a */
        public final /* synthetic */ ClassCastScreenManager f53996a;

        public C15363e(final ClassCastScreenManager val$manager) {
            this.f53996a = val$manager;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24792f
        /* renamed from: a */
        public void mo59569a(boolean isOnScreen) {
            if (this.f53996a.m101129m() == 1) {
                TopicBodyFragment.this.m59559ud(isOnScreen);
            } else {
                TopicBodyFragment.this.m59473Cd();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$e0 */
    public class RunnableC15364e0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15364e0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TopicBodyFragment.this.isAdded() && !TopicBodyFragment.this.isDetached()) {
                TopicBodyFragment.this.f53974w.smoothScrollToPosition(0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$e1 */
    public final class ViewOnClickListenerC15365e1 implements View.OnClickListener {
        public ViewOnClickListenerC15365e1() {
        }

        public /* synthetic */ ViewOnClickListenerC15365e1(TopicBodyFragment topicBodyFragment, C15381k c15381k) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.viewToolbar || id2 == C8207R.id.to_top) {
                TopicBodyFragment.this.m59408he();
            } else if (id2 == C8207R.id.viewReload) {
                TopicBodyFragment.this.f53871E.setVisibility(8);
                TopicBodyFragment.this.m59536jd();
            } else if (id2 == C8207R.id.btnPraise) {
                TopicBodyFragment.this.m59324Fd();
            } else if (id2 == C8207R.id.rlLoadAll) {
                TopicBodyFragment.this.m59516ad();
            } else if (id2 == C8207R.id.btnShare) {
                TopicBodyFragment.this.m59506Vd();
            } else if (id2 == C8207R.id.etReplyText) {
                TopicBodyFragment.this.m59472Cc(0, false, -1);
            } else if (id2 == C8207R.id.btnSelectImage) {
                TopicBodyFragment.this.m59472Cc(1, false, -1);
            } else if (id2 == C8207R.id.btn_smilies) {
                TopicBodyFragment.this.m59472Cc(3, false, -1);
            } else if (id2 == C8207R.id.reply_bg && TopicBodyFragment.this.f53892O1 != null && TopicBodyFragment.this.f53892O1.isAdded()) {
                TopicBodyFragment.this.f53892O1.onBackPressed();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$f */
    public class C15366f implements C8162a.d {
        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean visible, int i11) {
            if (visible) {
                C6784m.m24778n(TopicBodyFragment.this.f53872E1, 8);
            } else {
                C6784m.m24778n(TopicBodyFragment.this.f53872E1, 0);
            }
            return false;
        }

        public C15366f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$f0 */
    public class RunnableC15367f0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        public RunnableC15367f0(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TopicBodyFragment.this.isAdded() && !TopicBodyFragment.this.isDetached()) {
                TopicBodyFragment.this.f53974w.smoothScrollToPosition(this.val$position + 1 + TopicBodyFragment.this.f53974w.getHeaderViewsCount());
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$f1 */
    public class C15368f1 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public TopicReply f54000a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 6) {
                return new DepDataLoader(TopicBodyFragment.this.f53940i, args, String.class);
            }
            return null;
        }

        public C15368f1(TopicReply reply) {
            this.f54000a = reply;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            TopicBodyFragment.this.f53943j.destroyLoader(6);
            C6784m.m24778n(TopicBodyFragment.this.f53869D, 8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，回复删除失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(TopicBodyFragment.this.f53940i, errorMsg).m23623s();
                return;
            }
            TopicBodyFragment.this.f53981z1 = true;
            EventBus.getDefault().post(new C40750m());
            EventBus.getDefault().post(new C15935u2(TopicBodyFragment.this.f53952m, true));
            C14183l.m54785a().m54786b();
            C6518a.m23606k(TopicBodyFragment.this.f53940i, data.getMsg()).m23623s();
            if (this.f54000a.getTop() != 1) {
                for (int i11 = 0; i11 < TopicBodyFragment.this.f53978y.size(); i11++) {
                    TopicReply topicReply = (TopicReply) TopicBodyFragment.this.f53978y.get(i11);
                    if (topicReply.getId() == this.f54000a.getId()) {
                        TopicBodyFragment.this.f53978y.remove(i11);
                        if (TopicBodyFragment.this.f53955n.getReply_count() > 0) {
                            TopicBodyFragment.this.f53955n.setReply_count(TopicBodyFragment.this.f53955n.getReply_count() - 1);
                            TopicBodyFragment.this.f53955n.addS_replycount(-1);
                            TopicBodyFragment.m59318E9(TopicBodyFragment.this);
                        }
                        TopicBodyFragment.this.f53952m.setReply_count(TopicBodyFragment.this.f53955n.getReply_count());
                        TopicBodyFragment.this.f53952m.setS_replycount(TopicBodyFragment.this.f53955n.getS_replycount());
                        TopicBodyFragment.this.f53873F.m61043e0(TopicBodyFragment.this.f53955n.getS_replyCount2());
                        if (TopicBodyFragment.this.f53978y.size() == 0) {
                            TopicBodyFragment.this.f53976x.m61082i("");
                        }
                        TopicBodyFragment.this.m59479Hc();
                        if (TopicBodyFragment.this.f53978y != null && !TopicBodyFragment.this.f53978y.isEmpty() && TopicBodyFragment.this.f53978y.size() != 1) {
                            TopicBodyFragment.this.f53873F.setReplyOrderEnable(true);
                        }
                        TopicBodyFragment.this.m59497Qd();
                        return;
                    }
                    for (int i12 = 0; topicReply.getSecond_data() != null && i12 < topicReply.getSecond_data().size(); i12++) {
                        if (topicReply.getSecond_data().get(i12).getId() == this.f54000a.getId()) {
                            topicReply.getSecond_data().remove(i12);
                            TopicBodyFragment.this.m59479Hc();
                            return;
                        }
                    }
                }
                return;
            }
            for (int i13 = 0; i13 < TopicBodyFragment.this.f53938h1.size(); i13++) {
                TopicReply topicReply2 = (TopicReply) TopicBodyFragment.this.f53938h1.get(i13);
                if (topicReply2.getId() == this.f54000a.getId()) {
                    TopicBodyFragment.this.f53938h1.remove(i13);
                    if (TopicBodyFragment.this.f53955n.getReply_count() > 0) {
                        TopicBodyFragment.this.f53955n.setReply_count(TopicBodyFragment.this.f53955n.getReply_count() - 1);
                        TopicBodyFragment.this.f53955n.addS_replycount(-1);
                    }
                    TopicBodyFragment.this.f53952m.setReply_count(TopicBodyFragment.this.f53955n.getReply_count());
                    TopicBodyFragment.this.f53952m.setS_replycount(TopicBodyFragment.this.f53955n.getS_replycount());
                    TopicBodyFragment.this.f53873F.m61043e0(TopicBodyFragment.this.f53955n.getS_replyCount2());
                    if (TopicBodyFragment.this.f53978y.size() == 0) {
                        TopicBodyFragment.this.f53976x.m61082i("");
                    }
                    TopicBodyFragment.this.m59479Hc();
                    if (TopicBodyFragment.this.f53978y != null && !TopicBodyFragment.this.f53978y.isEmpty() && TopicBodyFragment.this.f53978y.size() != 1) {
                        TopicBodyFragment.this.f53873F.setReplyOrderEnable(true);
                    }
                    TopicBodyFragment.this.m59497Qd();
                    return;
                }
                List<TopicReply> second_data = topicReply2.getSecond_data();
                for (int i14 = 0; second_data != null && i14 < second_data.size(); i14++) {
                    if (topicReply2.getSecond_data().get(i14).getId() == this.f54000a.getId()) {
                        second_data.remove(i14);
                        if (TopicBodyFragment.this.f53955n.getReply_count() > 0) {
                            TopicBodyFragment.this.f53955n.setReply_count(TopicBodyFragment.this.f53955n.getReply_count() - 1);
                            TopicBodyFragment.this.f53955n.addS_replycount(-1);
                        }
                        TopicBodyFragment.this.f53952m.setReply_count(TopicBodyFragment.this.f53955n.getReply_count());
                        TopicBodyFragment.this.f53952m.setS_replycount(TopicBodyFragment.this.f53955n.getS_replycount());
                        TopicBodyFragment.this.f53873F.m61043e0(TopicBodyFragment.this.f53955n.getS_replyCount2());
                        if (TopicBodyFragment.this.f53978y.size() == 0) {
                            TopicBodyFragment.this.f53976x.m61082i("");
                        }
                        TopicBodyFragment.this.m59479Hc();
                        if (TopicBodyFragment.this.f53978y != null && !TopicBodyFragment.this.f53978y.isEmpty() && TopicBodyFragment.this.f53978y.size() != 1) {
                            TopicBodyFragment.this.f53873F.setReplyOrderEnable(true);
                        }
                        TopicBodyFragment.this.m59497Qd();
                        return;
                    }
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$g */
    public class RunnableC15369g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15369g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6784m.m24778n(TopicBodyFragment.this.f53866C, 8);
            TopicBodyFragment.this.m59527ee();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$g0 */
    public class C15370g0 implements ViewTopicReplyListFooter.InterfaceC15840c {
        public C15370g0() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicReplyListFooter.InterfaceC15840c
        /* renamed from: i */
        public void mo59571i() {
            if (TopicBodyFragment.this.f53889N == 14) {
                TopicBodyFragment.this.m59538kd(false);
            } else if (TextUtils.isEmpty(TopicBodyFragment.this.f53882J1)) {
                TopicBodyFragment.this.m59541ld();
            } else {
                TopicBodyFragment.this.m59538kd(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$g1 */
    public class C15371g1 implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C15371g1() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 5) {
                return new DepDataLoader(TopicBodyFragment.this.f53940i, args, String.class);
            }
            return null;
        }

        public /* synthetic */ C15371g1(TopicBodyFragment topicBodyFragment, C15381k c15381k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            TopicBodyFragment.this.f53943j.destroyLoader(5);
            C6784m.m24778n(TopicBodyFragment.this.f53869D, 8);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，话题删除失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(TopicBodyFragment.this.f53940i, errorMsg).m23623s();
                return;
            }
            C14108f0.m54197h().m54212g(TopicBodyFragment.this.f53952m);
            C14183l.m54785a().m54786b();
            TopicBodyFragment.this.f53893P = true;
            TopicBodyFragment.this.f53981z1 = true;
            C6518a.m23606k(TopicBodyFragment.this.f53940i, data.getMsg()).m23623s();
            TopicBodyFragment.this.f53949l.setTopic_Count(TopicBodyFragment.this.f53949l.getTopic_Count() - 1);
            EventBus.getDefault().post(new C32627y(TopicBodyFragment.this.f53952m));
            if (TopicBodyFragment.this.f53889N != 14) {
                TopicBodyFragment.this.f53940i.onBackPressed();
            } else {
                TopicBodyFragment.this.f53936g1 = true;
                TopicBodyFragment.this.f53940i.onBackPressed();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$h */
    public class ViewTreeObserverOnGlobalLayoutListenerC15372h implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC15372h() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            TopicBodyFragment.this.f53962q.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            TopicBodyFragment.this.f53873F.setMainTitleBarHeight(TopicBodyFragment.this.f53962q.getMeasuredHeight());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$h0 */
    public class RunnableC15373h0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15373h0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TopicBodyFragment.this.isAdded() && !TopicBodyFragment.this.isDetached()) {
                TopicBodyFragment.this.f53974w.setSelection(TopicBodyFragment.this.f53961p1 + TopicBodyFragment.this.f53974w.getHeaderViewsCount() + TopicBodyFragment.this.f53864B.m168607b());
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$h1 */
    public class C15374h1 implements C16694s1.c {
        public C15374h1() {
        }

        @Override // com.chaoxing.mobile.live.C16694s1.c
        public void onUpdate() {
            if (TopicBodyFragment.this.f53873F != null) {
                TopicBodyFragment.this.f53873F.m61031S(TopicBodyFragment.this.f53952m, TopicBodyFragment.this.f53960p, TopicBodyFragment.this.f53949l, TopicBodyFragment.this.f53894P0, TopicBodyFragment.this.f53934f1, TopicBodyFragment.this.f53919Z0, TopicBodyFragment.this.f53941i1, TopicBodyFragment.this.f53889N);
            }
            TopicBodyFragment.this.m59479Hc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$i */
    public class C15375i extends C16007e.e {
        public C15375i() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_positive;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicBodyFragment.this.f53896Q.setOrders(type);
            TopicBodyFragment.this.m59532ge();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$i0 */
    public class C15376i0 extends C14166e0 {
        public C15376i0() {
        }

        @Override // com.chaoxing.mobile.group.C14166e0
        /* renamed from: c */
        public void mo54588c(boolean isPraising, NotifyFrom position) {
            if (position == NotifyFrom.TOPICLIST) {
                TopicBodyFragment.this.f53885L = isPraising;
            }
        }

        @Override // com.chaoxing.mobile.group.C14166e0
        /* renamed from: f */
        public void mo54591f(Topic topic, NotifyFrom position) {
            if (TopicBodyFragment.this.f53955n != null && position == NotifyFrom.TOPICLIST) {
                int i11 = 0;
                if (TopicBodyFragment.this.f53955n.getIsPraise() == 0) {
                    TopicBodyFragment.this.f53955n.setIsPraise(1);
                    TopicBodyFragment.this.f53952m.setIsPraise(TopicBodyFragment.this.f53955n.getIsPraise());
                    TopicBodyFragment.this.f53955n.setPraise_count(TopicBodyFragment.this.f53955n.getPraise_count() + 1);
                    TopicBodyFragment.this.f53955n.addS_praisecount(1);
                    TopicBodyFragment.this.f53952m.setPraise_count(TopicBodyFragment.this.f53955n.getPraise_count());
                    TopicBodyFragment.this.f53952m.setS_praisecount(TopicBodyFragment.this.f53955n.getS_praisecount());
                    PraiseUser praiseUser = new PraiseUser();
                    praiseUser.setUid(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
                    praiseUser.setUname(AccountManager.m97946E().m97969F().getName());
                    List<PraiseUser> praise_users = TopicBodyFragment.this.f53955n.getPraise_users();
                    if (praise_users == null) {
                        praise_users = new ArrayList<>();
                        TopicBodyFragment.this.f53955n.setPraise_users(praise_users);
                    }
                    praise_users.add(0, praiseUser);
                } else {
                    TopicBodyFragment.this.f53955n.setIsPraise(0);
                    TopicBodyFragment.this.f53952m.setIsPraise(TopicBodyFragment.this.f53955n.getIsPraise());
                    TopicBodyFragment.this.f53955n.setPraise_count(TopicBodyFragment.this.f53955n.getPraise_count() - 1);
                    TopicBodyFragment.this.f53955n.addS_praisecount(-1);
                    TopicBodyFragment.this.f53952m.setPraise_count(TopicBodyFragment.this.f53955n.getPraise_count());
                    TopicBodyFragment.this.f53952m.setS_praisecount(TopicBodyFragment.this.f53955n.getS_praisecount());
                    List<PraiseUser> praise_users2 = TopicBodyFragment.this.f53955n.getPraise_users();
                    if (praise_users2 != null) {
                        while (true) {
                            if (i11 >= praise_users2.size()) {
                                break;
                            }
                            if ((praise_users2.get(i11).getUid() + "").equals(AccountManager.m97946E().m97969F().getUid())) {
                                praise_users2.remove(i11);
                                break;
                            }
                            i11++;
                        }
                    }
                }
                if (TopicBodyFragment.this.f53873F == null) {
                    return;
                }
                TopicBodyFragment.this.f53873F.setPraiseState(TopicBodyFragment.this.f53955n.getIsPraise());
                TopicBodyFragment.this.f53873F.setPraiseUsers(TopicBodyFragment.this.f53952m);
                TopicBodyFragment.this.m59497Qd();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$i1 */
    public final class C15377i1 implements LoaderManager.LoaderCallbacks<TData<ReplyPosition>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$i1$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                TopicBodyFragment.this.m59412id();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C15377i1() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<ReplyPosition>> loader, TData<ReplyPosition> data) {
            TopicBodyFragment.this.f53943j.destroyLoader(12);
            C6784m.m24778n(TopicBodyFragment.this.f53866C, 8);
            if (data.getResult() == 1) {
                TopicBodyFragment.this.f53875G = data.getData().getRecord();
                TopicBodyFragment.this.f53932e1 = data.getData().getAllCount();
                TopicBodyFragment.this.f53880I1 = data.getData().getRoot_id();
                TopicBodyFragment.this.m59399ed();
                return;
            }
            if (data.getResult() != -1) {
                TopicBodyFragment.this.f53871E.setVisibility(0);
                TopicBodyFragment.this.f53871E.setOnClickListener(new a());
                String errorMsg = data.getErrorMsg();
                C6518a.m23606k(TopicBodyFragment.this.f53940i, C26117w.m106865q(errorMsg) ? "加载失败" : errorMsg).m23623s();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("isDelete", true);
            bundle.putLong(C33668q.f128739i, TopicBodyFragment.this.f53877H);
            bundle.putInt(RemoteMessageConst.MSGID, TopicBodyFragment.this.f53863A1);
            TopicBodyFragment.this.f53967s1.putExtras(bundle);
            String errorMsg2 = data.getErrorMsg();
            C6518a.m23606k(TopicBodyFragment.this.f53940i, C26117w.m106865q(errorMsg2) ? "加载失败" : errorMsg2).m23623s();
            TopicBodyFragment.this.f53940i.onBackPressed();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<ReplyPosition>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 12) {
                return new DepDataLoader(TopicBodyFragment.this.f53940i, args, ReplyPosition.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<ReplyPosition>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$j */
    public class C15378j extends C16007e.e {
        public C15378j() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_invert;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicBodyFragment.this.f53896Q.setOrders(type);
            TopicBodyFragment.this.m59532ge();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$j0 */
    public class C15379j0 extends C2815a<ArrayList<AlbumItem>> {
        public C15379j0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$j1 */
    public class C15380j1 implements LoaderManager.LoaderCallbacks<TData<Group>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$j1$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                TopicBodyFragment.this.m59399ed();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C15380j1() {
        }

        public /* synthetic */ C15380j1(TopicBodyFragment topicBodyFragment, C15381k c15381k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<Group>> loader, TData<Group> data) throws Throwable {
            TopicBodyFragment.this.f53943j.destroyLoader(10);
            if (data.getResult() != 1) {
                C6784m.m24778n(TopicBodyFragment.this.f53866C, 8);
                C6784m.m24778n(TopicBodyFragment.this.f53871E, 0);
                C6784m.m24775k(TopicBodyFragment.this.f53871E, new a());
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "小组信息获取失败";
                }
                C6518a.m23606k(TopicBodyFragment.this.f53940i, errorMsg).m23623s();
                return;
            }
            TopicBodyFragment.this.f53949l = data.getData();
            TopicBodyFragment.this.f53952m.setGroup(TopicBodyFragment.this.f53949l);
            TopicBodyFragment topicBodyFragment = TopicBodyFragment.this;
            topicBodyFragment.m59500Sd(topicBodyFragment.f53949l.getName());
            if (TopicBodyFragment.this.f53862A != null) {
                TopicBodyFragment.this.f53862A.m61342u(TopicBodyFragment.this.f53949l);
            }
            Object objM47321d = C12265d.m47318b().m47321d("topicBody");
            if (objM47321d != null) {
                TopicBodyFragment.this.f53955n = (TopicBody) objM47321d;
                C12265d.m47318b().m47320c("topicBody");
            }
            if (TopicBodyFragment.this.f53955n == null) {
                TopicBodyFragment.this.m59536jd();
            } else {
                TopicBodyFragment topicBodyFragment2 = TopicBodyFragment.this;
                topicBodyFragment2.m59555rc(topicBodyFragment2.f53955n, 0);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<Group>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 10) {
                return new DepDataLoader(TopicBodyFragment.this.f53940i, args, Group.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<Group>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$k */
    public class C15381k implements PullToRefreshListView.InterfaceC26152c {
        public C15381k() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            TopicBodyFragment.this.f53950l1 = true;
            TopicBodyFragment.this.f53932e1 = 0;
            TopicBodyFragment.this.f53882J1 = "";
            TopicBodyFragment.this.m59536jd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$k0 */
    public class C15382k0 extends C2815a<List<String>> {
        public C15382k0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$k1 */
    public final class C15383k1 implements LoaderManager.LoaderCallbacks<TData<PraiseReplyResult>> {

        /* renamed from: a */
        public TopicReply f54016a;

        public C15383k1(TopicReply reply) {
            this.f54016a = reply;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<PraiseReplyResult>> loader, TData<PraiseReplyResult> data) {
            TopicBodyFragment.this.f53943j.destroyLoader(13);
            if (data.getResult() == 1) {
                if (this.f54016a.getIsPraise() == 0) {
                    this.f54016a.setIsPraise(1);
                    this.f54016a.addS_praisecount(1);
                    TopicBodyFragment.this.m59479Hc();
                } else {
                    this.f54016a.setIsPraise(0);
                    this.f54016a.delS_praisecount(1);
                    TopicBodyFragment.this.m59479Hc();
                }
            }
            C6784m.m24778n(TopicBodyFragment.this.f53869D, 8);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<PraiseReplyResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 13) {
                return new DepDataLoader(TopicBodyFragment.this.f53940i, args, PraiseReplyResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<PraiseReplyResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$l */
    public class C15384l extends C16007e.e {
        public C15384l() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_parise;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicBodyFragment.this.f53896Q.setOrders(type);
            TopicBodyFragment.this.m59532ge();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$l0 */
    public class C15385l0 implements C21127j.b {
        public C15385l0() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            TopicBodyFragment.this.m59479Hc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$l1 */
    public class C15386l1 implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C15386l1() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 7) {
                return new DepDataLoader(TopicBodyFragment.this.f53940i, args, String.class);
            }
            return null;
        }

        public /* synthetic */ C15386l1(TopicBodyFragment topicBodyFragment, C15381k c15381k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            TopicBodyFragment.this.f53943j.destroyLoader(7);
            TopicBodyFragment.this.f53945j2 = false;
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "置顶失败";
                }
                C6518a.m23606k(TopicBodyFragment.this.f53940i, errorMsg).m23623s();
                return;
            }
            TopicBodyFragment.this.f53955n.setTop(1);
            TopicBodyFragment.this.f53952m.setTop(TopicBodyFragment.this.f53955n.getTop());
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = "置顶成功";
            }
            C6518a.m23606k(TopicBodyFragment.this.f53940i, msg).m23623s();
            TopicBodyFragment.this.f53902T = true;
            C14108f0.m54197h().m54205E(TopicBodyFragment.this.f53952m);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$m */
    public class C15387m extends C16007e.e {
        public C15387m() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_invert;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicBodyFragment.this.f53896Q.setOrders(type);
            TopicBodyFragment.this.m59532ge();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$m0 */
    public class C15388m0 implements NetWorkChangeReceiver.InterfaceC13556b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$m0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C33960f.m137142r(TopicBodyFragment.this.f53940i) && !C33960f.m137136l(TopicBodyFragment.this.f53940i)) {
                    C6518a.m23606k(TopicBodyFragment.this.f53940i, TopicBodyFragment.this.getString(C8207R.string.net_connection_closed_message)).m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15388m0() {
        }

        @Override // com.chaoxing.mobile.group.NetWorkChangeReceiver.InterfaceC13556b
        /* renamed from: a */
        public void mo52201a() {
            TopicBodyFragment.this.f53958o.postDelayed(new a(), 1500L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$m1 */
    public class HandlerC15389m1 extends Handler {
        public static final int FLAG_TIME_HANDLER = 1;
        private boolean loadding;
        public transient NBSRunnableInspect nbsHandler;
        private boolean running;
        final /* synthetic */ TopicBodyFragment this$0;

        private HandlerC15389m1(final TopicBodyFragment this$0) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = this$0;
            this.running = false;
            this.loadding = false;
        }

        public void loadComplete() {
            this.loadding = false;
        }

        public void stop() {
            removeMessages(1);
        }

        private void sendMessage() {
            this.this$0.f53874F1.removeMessages(1);
            sendEmptyMessageDelayed(1, 1000L);
        }

        public boolean isRunning() {
            return this.running;
        }

        public void beginRunning() {
            if (isRunning()) {
                return;
            }
            sendMessage();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.running = true;
            if (this.loadding) {
                sendMessage();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                this.loadding = true;
                this.this$0.m59541ld();
                sendMessage();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ HandlerC15389m1(TopicBodyFragment topicBodyFragment, C15381k c15381k) {
            this(topicBodyFragment);
            this.nbsHandler = new NBSRunnableInspect();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$n */
    public class C15390n extends C16007e.e {
        public C15390n() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_positive;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicBodyFragment.this.f53896Q.setOrders(type);
            TopicBodyFragment.this.m59532ge();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$n0 */
    public class C15391n0 implements Comparator<TopicReply> {
        public C15391n0() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TopicReply lhs, TopicReply rhs) {
            return TopicBodyFragment.this.f53896Q.getOrders() == 0 ? 1 : -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$n1 */
    public final class C15392n1 implements LoaderManager.LoaderCallbacks<TData<NoticeReplyTopResult>> {

        /* renamed from: a */
        public TopicReply f54025a;

        public C15392n1(TopicReply reply) {
            this.f54025a = reply;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<NoticeReplyTopResult>> loader, TData<NoticeReplyTopResult> data) {
            TopicBodyFragment.this.f53943j.destroyLoader(13);
            if (data.getResult() != 1) {
                C6518a.m23606k(TopicBodyFragment.this.f53940i, data.getErrorMsg()).m23623s();
            } else if (TopicBodyFragment.this.f53904U == null) {
                TopicBodyFragment.this.m59541ld();
            } else {
                TopicBodyFragment.this.f53904U.setTop(1 - TopicBodyFragment.this.f53904U.getTop());
                if (TopicBodyFragment.this.f53904U.getTop() == 0) {
                    TopicBodyFragment topicBodyFragment = TopicBodyFragment.this;
                    TopicReply topicReplyM59546nc = topicBodyFragment.m59546nc(topicBodyFragment.f53904U);
                    if (topicReplyM59546nc != null) {
                        TopicBodyFragment.this.f53938h1.remove(topicReplyM59546nc);
                    }
                    if (TopicBodyFragment.this.f53901S1 > 0) {
                        TopicBodyFragment.m59460y9(TopicBodyFragment.this);
                    }
                    TopicBodyFragment.this.m59538kd(true);
                } else {
                    TopicBodyFragment topicBodyFragment2 = TopicBodyFragment.this;
                    TopicReply topicReplyM59543mc = topicBodyFragment2.m59543mc(topicBodyFragment2.f53904U);
                    if (topicReplyM59543mc != null) {
                        TopicBodyFragment.this.f53978y.remove(topicReplyM59543mc);
                        TopicBodyFragment.m59456x9(TopicBodyFragment.this);
                        TopicBodyFragment.this.f53938h1.add(TopicBodyFragment.this.f53904U);
                    }
                    TopicBodyFragment.this.m59522ce();
                }
                TopicBodyFragment topicBodyFragment3 = TopicBodyFragment.this;
                topicBodyFragment3.m59515ac(topicBodyFragment3.f53938h1);
                TopicBodyFragment.this.m59479Hc();
            }
            TopicBodyFragment.this.f53866C.setVisibility(8);
            TopicBodyFragment.this.f53904U = null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<NoticeReplyTopResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 13) {
                return new DepDataLoader(TopicBodyFragment.this.f53940i, args, NoticeReplyTopResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<NoticeReplyTopResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$o */
    public class C15393o extends C16007e.e {
        public C15393o() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_parise;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicBodyFragment.this.f53896Q.setOrders(type);
            TopicBodyFragment.this.m59532ge();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$o0 */
    public class ViewOnClickListenerC15394o0 implements View.OnClickListener {
        public ViewOnClickListenerC15394o0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicBodyFragment.this.m59535jc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$o1 */
    public class C15395o1 implements LoaderManager.LoaderCallbacks<TData<TopicBody>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$o1$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                TopicBodyFragment.this.m59536jd();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C15395o1() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<TopicBody>> onCreateLoader(int i11, Bundle args) {
            if (i11 == 1) {
                return new DepDataLoader(TopicBodyFragment.this.f53940i, args, TopicBody.class);
            }
            return null;
        }

        public /* synthetic */ C15395o1(TopicBodyFragment topicBodyFragment, C15381k c15381k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<TopicBody>> tDataLoader, TData<TopicBody> data) throws Throwable {
            TopicBodyFragment.this.f53943j.destroyLoader(1);
            if (data.getResult() == 1) {
                TopicBodyFragment.this.f53955n = data.getData();
                TopicBodyFragment topicBodyFragment = TopicBodyFragment.this;
                topicBodyFragment.m59555rc(topicBodyFragment.f53955n, 0);
            } else if (data.getResult() == -1) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("isDelete", true);
                bundle.putLong(C33668q.f128739i, TopicBodyFragment.this.f53877H);
                bundle.putInt(RemoteMessageConst.MSGID, TopicBodyFragment.this.f53863A1);
                TopicBodyFragment.this.f53967s1.putExtras(bundle);
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败";
                }
                C6518a.m23606k(TopicBodyFragment.this.f53940i, errorMsg).m23623s();
                TopicBodyFragment.this.f53940i.onBackPressed();
            } else {
                C6784m.m24778n(TopicBodyFragment.this.f53866C, 8);
                C6784m.m24778n(TopicBodyFragment.this.f53871E, 0);
                C6784m.m24775k(TopicBodyFragment.this.f53871E, new a());
                String errorMsg2 = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg2)) {
                    errorMsg2 = "话题正文加载失败了";
                }
                C6518a.m23606k(TopicBodyFragment.this.f53940i, errorMsg2).m23623s();
            }
            if (TopicBodyFragment.this.f53950l1) {
                TopicBodyFragment.this.f53953m1 = true;
                if (TopicBodyFragment.this.f53953m1 && TopicBodyFragment.this.f53956n1) {
                    TopicBodyFragment.this.f53950l1 = false;
                    TopicBodyFragment.this.f53953m1 = false;
                    TopicBodyFragment.this.f53956n1 = false;
                    TopicBodyFragment.this.f53974w.m107125i();
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<TopicBody>> tDataLoader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$p */
    public class C15396p implements InterfaceC14165e {
        public C15396p() {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: S */
        public View mo54566S() {
            if (!TopicBodyFragment.this.isAdded() || TopicBodyFragment.this.getView() == null) {
                return null;
            }
            return TopicBodyFragment.this.getView().getRootView();
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: a */
        public void mo54567a(TopicReply reply, int position) {
            TopicBodyFragment.this.m59485Kd(reply, position);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: b */
        public void mo54568b(TopicReply reply) {
            if (reply == null) {
                return;
            }
            TopicBodyFragment.this.m59487Ld("reply", reply.getId());
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: c */
        public void mo54569c(TopicReply reply, TopicReply parentReply) {
            TopicBodyFragment.this.m59530gc(reply, parentReply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: d */
        public void mo54570d(TopicReply reply) {
            TopicBodyFragment.this.m59526ec(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: e */
        public void mo54571e(TopicReply reply) {
            TopicBodyFragment.this.m59386Zb(reply.getCreater_id() + "", false);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: f */
        public void mo54572f(TopicReply reply) {
            if (reply == null) {
                return;
            }
            TopicBodyFragment.this.m59476Ed(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: g */
        public void mo54573g(TopicReply reply, int postion) {
            TopicBodyFragment.this.m59552pd(reply, postion);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: h */
        public void mo54574h(TopicReply parent) {
            TopicBodyFragment.this.m59484Jd(parent);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: i */
        public void mo54575i(TopicReply editReply, TopicReply parentReply, int position) {
            TopicBodyFragment.this.m59533hc(editReply, parentReply, position);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: j */
        public void mo54576j(TopicReply reply) {
            if (reply != null) {
                reply.setExpend(true);
            }
            TopicBodyFragment.this.m59479Hc();
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: l */
        public void mo54578l(String userId, String puid) {
            TopicBodyFragment.this.m59471Bd(userId, puid);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: s */
        public void mo54585s(int position, TopicReply item, boolean isSelect) {
            TopicBodyFragment.this.f53862A.m61316H(item.getId(), isSelect);
            if (isSelect) {
                ClassCastScreenManager.m101093h().m101106K(C21883s.m86739J8(item.getUuid()), 2);
            } else {
                ClassCastScreenManager.m101093h().m101141y(2, C21883s.m86739J8(item.getUuid()));
            }
            TopicBodyFragment.this.m59479Hc();
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: p */
        public void mo54582p(TopicReply reply) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            TopicBodyFragment.this.f53943j.destroyLoader(13);
            C6784m.m24778n(TopicBodyFragment.this.f53866C, 0);
            Bundle bundle = new Bundle();
            if (reply.getTop() == 1) {
                bundle.putString("url", C21883s.m86968Zb(AccountManager.m97946E().m97969F().getUid(), reply.getId(), 0, TopicBodyFragment.this.f53949l.getBbsid()));
            } else {
                bundle.putString("url", C21883s.m86968Zb(AccountManager.m97946E().m97969F().getUid(), reply.getId(), 1, TopicBodyFragment.this.f53949l.getBbsid()));
            }
            TopicBodyFragment.this.f53904U = reply;
            TopicBodyFragment.this.f53943j.initLoader(13, bundle, TopicBodyFragment.this.new C15392n1(reply));
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: F */
        public void mo54565F(PopupWindow popupWindow) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: k */
        public void mo54577k(TopicReply reply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: m */
        public void mo54579m(TopicReply reply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: n */
        public void mo54580n(TopicReply reply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: r */
        public void mo54584r() {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: o */
        public void mo54581o(TopicReply editReply, long parentId) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: q */
        public void mo54583q(TopicReply editReply, long parentId, int position) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$p0 */
    public class ViewOnClickListenerC15397p0 implements View.OnClickListener {
        public ViewOnClickListenerC15397p0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicBodyFragment.this.m59513Yd();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$p1 */
    public final class C15398p1 implements ViewTopicBody.InterfaceC15816l0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$p1$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ CustomerDialog f54034a;

            public a(final CustomerDialog val$cd) {
                this.f54034a = val$cd;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                this.f54034a.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$p1$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                TopicBodyFragment.this.m59402fc();
            }
        }

        public C15398p1() {
        }

        public /* synthetic */ C15398p1(TopicBodyFragment topicBodyFragment, C15381k c15381k) {
            this();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: a */
        public CourseGroupClassItem mo59580a() {
            return TopicBodyFragment.this.f53979y1;
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: b */
        public void mo59581b() {
            TopicBodyFragment.this.m59324Fd();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: c */
        public void mo59582c() {
            if (TopicBodyFragment.this.f53879I) {
                TopicBodyFragment.this.m59390ae();
            } else {
                TopicBodyFragment.this.m59519be();
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: d */
        public void mo59583d() {
            TopicBodyFragment.this.m59516ad();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: e */
        public void mo59584e() {
            TopicBodyFragment.this.m59471Bd(TopicBodyFragment.this.f53955n.getCreaterId() + "", TopicBodyFragment.this.f53955n.getCreate_puid() + "");
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: f */
        public void mo59585f() {
            CustomerDialog customerDialog = new CustomerDialog(TopicBodyFragment.this.f53940i);
            customerDialog.m24858C(TopicBodyFragment.this.getResources().getString(C8207R.string.common_delete_remind));
            customerDialog.m24864I(TopicBodyFragment.this.getString(C8207R.string.topiclist_code_Cancel), new a(customerDialog));
            customerDialog.m24869N(TopicBodyFragment.this.getString(C8207R.string.topiclist_code_Delete), new b());
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: g */
        public void mo59586g() {
            TopicBodyFragment.this.m59554qd();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: i */
        public void mo59588i(boolean editable) {
            if (editable) {
                TopicBodyFragment.this.m59411ic();
            } else {
                TopicBodyFragment.this.f53883K = null;
                TopicBodyFragment.this.m59472Cc(0, true, -1);
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: j */
        public void mo59589j() {
            TopicBodyFragment.this.m59317Dd();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: k */
        public void mo59590k() {
            TopicBodyFragment topicBodyFragment = TopicBodyFragment.this;
            topicBodyFragment.m59556rd(topicBodyFragment.f53952m);
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: l */
        public void mo59591l(String userId, String puid) {
            TopicBodyFragment.this.m59471Bd(userId, puid);
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: m */
        public void mo59592m() {
            TopicBodyFragment.this.m59539ke();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: n */
        public void mo59593n() {
            TopicBodyFragment.this.m59506Vd();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: o */
        public void mo59594o() {
            TopicBodyFragment topicBodyFragment = TopicBodyFragment.this;
            topicBodyFragment.m59487Ld("topic", topicBodyFragment.f53955n.getId());
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: p */
        public void mo59595p() {
            TopicBodyFragment.this.m59411ic();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: q */
        public void mo59596q() {
            TopicBodyFragment.this.m59529fe();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: h */
        public void mo59587h() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicBody.InterfaceC15816l0
        /* renamed from: r */
        public void mo59597r() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$q */
    public class C15399q implements C16018y.e {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f54037a;

        public C15399q(final TopicReply val$reply) {
            this.f54037a = val$reply;
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        /* renamed from: a */
        public void mo59567a(ScoreItem aScore, String msg) {
            if (aScore != null) {
                if (this.f54037a.getScore() != null) {
                    aScore.setScoreRange(this.f54037a.getScore().getScoreRange());
                }
                this.f54037a.setScore(aScore);
                C6518a.m23606k(TopicBodyFragment.this.f53940i, msg).m23623s();
                TopicBodyFragment.this.m59479Hc();
            }
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        public void onError(String msg) {
            C6518a.m23606k(TopicBodyFragment.this.f53940i, msg).m23623s();
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        public void onComplete() {
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$q0 */
    public class DialogInterfaceOnClickListenerC15400q0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15400q0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicBodyFragment.this.m59489Md();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$q1 */
    public class C15401q1 implements LoaderManager.LoaderCallbacks<TDataList<TopicReply>> {
        public C15401q1() {
        }

        public /* synthetic */ C15401q1(TopicBodyFragment topicBodyFragment, C15381k c15381k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<TopicReply>> loader, TDataList<TopicReply> data) {
            TopicBodyFragment.this.f53943j.destroyLoader(15);
            if (data.getResult() == 1) {
                List<TopicReply> list = data.getData().getList();
                if (list != null) {
                    TopicBodyFragment.this.f53938h1.clear();
                    TopicBodyFragment.this.f53938h1.addAll(list);
                    if (TopicBodyFragment.this.f53938h1 != null && TopicBodyFragment.this.f53938h1.size() > 0) {
                        TopicBodyFragment topicBodyFragment = TopicBodyFragment.this;
                        topicBodyFragment.f53901S1 = topicBodyFragment.f53938h1.size();
                        if (TopicBodyFragment.this.f53873F != null && TopicBodyFragment.this.f53952m != null) {
                            TopicBodyFragment.this.f53873F.m61034V(true, TopicBodyFragment.this.f53952m);
                        }
                    }
                }
                TopicBodyFragment.this.m59497Qd();
            }
            TopicBodyFragment.this.m59538kd(false);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<TopicReply>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 15) {
                return new DataListLoader(TopicBodyFragment.this.f53940i, args, TopicReply.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<TopicReply>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$r */
    public class ViewOnClickListenerC15402r implements View.OnClickListener {
        public ViewOnClickListenerC15402r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicBodyFragment.this.f53952m != null && TopicBodyFragment.this.f53952m.getGroup() != null) {
                C14125v.m54295j(TopicBodyFragment.this.getActivity(), TopicBodyFragment.this.f53952m.getGroup());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$r0 */
    public class C15403r0 implements AbsListView.OnScrollListener {

        /* renamed from: a */
        public int f54042a;

        public C15403r0() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            View childAt;
            if (this.f54042a == 0 || !TopicBodyFragment.this.isAdded()) {
                return;
            }
            if (TopicBodyFragment.this.f53975w1 && firstVisibleItem != 0) {
                TopicBodyFragment.this.f53974w.smoothScrollToPosition(0);
            } else if (TopicBodyFragment.this.f53975w1 && firstVisibleItem == 0) {
                TopicBodyFragment.this.f53975w1 = false;
            }
            if (totalItemCount > visibleItemCount) {
                if (TopicBodyFragment.this.f53976x != null) {
                    if (TopicBodyFragment.this.f53978y == null || TopicBodyFragment.this.f53978y.size() <= 0) {
                        TopicBodyFragment.this.f53976x.m61082i("");
                    } else {
                        TopicBodyFragment.this.f53976x.m61082i(TopicBodyFragment.this.getString(C8207R.string.topiclist_code_thatall));
                    }
                }
            } else if (TopicBodyFragment.this.f53976x != null) {
                TopicBodyFragment.this.f53976x.m61082i("");
            }
            TopicBodyFragment.this.f53977x1 = false;
            if (firstVisibleItem + visibleItemCount == totalItemCount && (childAt = TopicBodyFragment.this.f53974w.getChildAt(TopicBodyFragment.this.f53974w.getChildCount() - 1)) != null && childAt.getBottom() == TopicBodyFragment.this.f53974w.getHeight()) {
                TopicBodyFragment.this.f53977x1 = true;
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            this.f54042a = scrollState;
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (scrollState != 0) {
                if (scrollState == 1) {
                    TopicBodyFragment.this.f53929c2 = false;
                    return;
                }
                return;
            }
            if (TopicBodyFragment.this.f53974w.getFirstVisiblePosition() >= 50) {
                TopicBodyFragment.this.f53912X.setVisibility(0);
            } else {
                TopicBodyFragment.this.f53912X.setVisibility(8);
            }
            if (view.getLastVisiblePosition() == view.getCount() - 1) {
                if (TopicBodyFragment.this.f53976x.getState() == 0 && TopicBodyFragment.this.f53976x.m61079f() && TopicBodyFragment.this.f53876G1) {
                    TopicBodyFragment.this.f53976x.m61081h();
                }
                boolean z11 = TopicBodyFragment.this.f53974w.getHeight() >= TopicBodyFragment.this.f53974w.getChildAt(TopicBodyFragment.this.f53974w.getLastVisiblePosition() - TopicBodyFragment.this.f53974w.getFirstVisiblePosition()).getBottom();
                if (TopicBodyFragment.this.f53874F1.isRunning() && z11) {
                    TopicBodyFragment.this.f53929c2 = true;
                } else {
                    TopicBodyFragment.this.f53929c2 = false;
                }
            } else {
                TopicBodyFragment.this.f53929c2 = false;
            }
            try {
                TopicBodyFragment.this.f53972v.getTop();
                TopicBodyFragment.this.f53976x.getBottom();
                TopicBodyFragment.this.f53974w.getMeasuredHeight();
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$r1 */
    public class C15404r1 implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C15404r1() {
        }

        public /* synthetic */ C15404r1(TopicBodyFragment topicBodyFragment, C15381k c15381k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            TopicBodyFragment.this.f53943j.destroyLoader(8);
            TopicBodyFragment.this.f53948k2 = false;
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "取消置顶失败";
                }
                C6518a.m23606k(TopicBodyFragment.this.f53940i, errorMsg).m23623s();
                return;
            }
            TopicBodyFragment.this.f53955n.setTop(0);
            TopicBodyFragment.this.f53952m.setTop(TopicBodyFragment.this.f53955n.getTop());
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = "取消置顶成功";
            }
            C6518a.m23606k(TopicBodyFragment.this.f53940i, msg).m23623s();
            TopicBodyFragment.this.f53902T = true;
            C14108f0.m54197h().m54209d(TopicBodyFragment.this.f53952m);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 8) {
                return new DepDataLoader(TopicBodyFragment.this.f53940i, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$s */
    public class ViewOnClickListenerC15405s implements View.OnClickListener {
        public ViewOnClickListenerC15405s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicBodyFragment.this.f53952m != null && TopicBodyFragment.this.f53952m.getGroup() != null) {
                C14125v.m54295j(TopicBodyFragment.this.getActivity(), TopicBodyFragment.this.f53952m.getGroup());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$s0 */
    public class C15406s0 implements Observer<C32518b<Result>> {
        public C15406s0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) throws Throwable {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Result result = apiResponse.f125855c;
                    if (result != null) {
                        TopicBodyFragment.this.m59477Fc(result);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$s1 */
    public class C15407s1 implements LoaderManager.LoaderCallbacks<TData<UserAuth>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$s1$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                TopicBodyFragment.this.m59547nd();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C15407s1() {
        }

        public /* synthetic */ C15407s1(TopicBodyFragment topicBodyFragment, C15381k c15381k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<UserAuth>> loader, TData<UserAuth> data) {
            TopicBodyFragment.this.f53943j.destroyLoader(11);
            if (data.getResult() == 1) {
                TopicBodyFragment.this.f53952m.setUserAuth(data.getData());
                TopicBodyFragment.this.m59399ed();
                return;
            }
            C6784m.m24778n(TopicBodyFragment.this.f53866C, 8);
            C6784m.m24778n(TopicBodyFragment.this.f53871E, 0);
            C6784m.m24775k(TopicBodyFragment.this.f53871E, new a());
            String errorMsg = data.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "权限获取失败";
            }
            C6518a.m23606k(TopicBodyFragment.this.f53940i, errorMsg).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<UserAuth>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 11) {
                return new DepDataLoader(TopicBodyFragment.this.f53940i, args, UserAuth.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<UserAuth>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$t */
    public class ViewOnClickListenerC15408t implements View.OnClickListener {
        public ViewOnClickListenerC15408t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicBodyFragment.this.f53952m != null && TopicBodyFragment.this.f53952m.getGroup() != null) {
                C14125v.m54295j(TopicBodyFragment.this.getActivity(), TopicBodyFragment.this.f53952m.getGroup());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$t0 */
    public class C15409t0 implements Observer<C32518b<Result>> {
        public C15409t0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) throws Throwable {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Result result = apiResponse.f125855c;
                    if (result != null) {
                        TopicBodyFragment.this.m59474Dc(result);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$u */
    public class ViewOnClickListenerC15410u implements View.OnClickListener {
        public ViewOnClickListenerC15410u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicBodyFragment.this.m59387Zc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$u0 */
    public class C15411u0 implements Observer<C32518b<Result>> {
        public C15411u0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) throws Throwable {
            DiscussionDetail discussionDetail;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Result result = apiResponse.f125855c;
                    if (result != null && (discussionDetail = (DiscussionDetail) result.getData()) != null && discussionDetail.getDetail() != null) {
                        TopicBodyFragment.this.f53957n2 = discussionDetail.getDetail().getStatus();
                        TopicBodyFragment.this.m59328Gd();
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$v */
    public class ViewOnClickListenerC15412v implements View.OnClickListener {
        public ViewOnClickListenerC15412v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(TopicBodyFragment.this.f53940i, (Class<?>) TopicBodySearchActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, TopicBodyFragment.this.f53949l);
            C12265d.m47318b().m47322e("topic", TopicBodyFragment.this.f53952m);
            C12265d.m47318b().m47322e("topicBody", TopicBodyFragment.this.f53955n);
            bundle.putInt("orderType", TopicBodyFragment.this.f53896Q.getOrders());
            intent.putExtra("args", bundle);
            TopicBodyFragment.this.startActivityForResult(intent, 65448);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$v0 */
    public class DialogInterfaceOnClickListenerC15413v0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15413v0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicBodyFragment.this.m59537kc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$w */
    public class C15414w implements C15859d2.b {
        public C15414w() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onFinish() {
            C6784m.m24771g(TopicBodyFragment.this.f53970u, true);
            C6784m.m24778n(TopicBodyFragment.this.f53866C, 8);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onStart() {
            C6784m.m24771g(TopicBodyFragment.this.f53970u, false);
            C6784m.m24778n(TopicBodyFragment.this.f53866C, 0);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onSuccess() throws Resources.NotFoundException {
            TopicBodyFragment.this.f53949l.setStatus_join(1);
            TopicBodyFragment.this.f53949l.setMem_count(TopicBodyFragment.this.f53949l.getMem_count() + 1);
            TopicBodyFragment.this.m59502Td();
            C6518a.m23606k(TopicBodyFragment.this.f53940i, "欢迎加入" + TopicBodyFragment.this.f53949l.getName() + "小组，快去留下你的足迹吧").m23623s();
            GroupManager.m53092I(TopicBodyFragment.this.f53940i).m53128Y((FragmentActivity) TopicBodyFragment.this.f53940i, GroupManager.LoadMode.REFRESH);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        /* renamed from: b */
        public void mo53605b(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "加入小组失败";
            }
            C6518a.m23606k(TopicBodyFragment.this.f53940i, failedMessage).m23623s();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        /* renamed from: a */
        public void mo53604a(TData<String> data) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$w0 */
    public class C15415w0 implements C21593y.m {
        public C15415w0() {
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        /* renamed from: a */
        public void mo44122a(Result result) throws Throwable {
            if (TopicBodyFragment.this.isAdded()) {
                C6518a.m23606k(TopicBodyFragment.this.getActivity(), result.getMessage()).m23623s();
                TopicBodyFragment.this.m59328Gd();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        public void onStart() {
            TopicBodyFragment.this.f53968t.setEnabled(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$x */
    public class C15416x implements C15864e2.e {
        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: d */
        public void mo53608d(Group group, String msg) {
            group.setCheck(0);
            if (C26117w.m106865q(msg)) {
                msg = "您的申请已发送成功";
            }
            C6518a.m23606k(TopicBodyFragment.this.f53940i, msg).m23623s();
        }

        public C15416x() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: e */
        public void mo53609e(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "请求发送失败";
            }
            C6518a.m23606k(TopicBodyFragment.this.f53940i, failedMessage).m23623s();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: a */
        public void mo53606a(TData<String> data) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        /* renamed from: c */
        public void mo53607c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15864e2.e
        public void onRequestStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$x0 */
    public class C15417x0 implements Observer<TData<TopicEditResult>> {

        /* renamed from: a */
        public final /* synthetic */ long f54058a;

        public C15417x0(final long val$finalDeadline) {
            this.f54058a = val$finalDeadline;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TData<TopicEditResult> topicEditResultTData) {
            if (topicEditResultTData.getResult() == 1) {
                TopicBodyFragment.this.f53952m.getQuoteInfo().setDeadline(this.f54058a);
            } else {
                C6518a.m23606k(TopicBodyFragment.this.getContext(), topicEditResultTData.getErrorMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$y */
    public class DialogInterfaceOnDismissListenerC15418y implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC15418y() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) throws Resources.NotFoundException {
            TopicBodyFragment.this.m59499Rd(C8207R.drawable.blue_ic_down);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$y0 */
    public class RunnableC15419y0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15419y0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TopicBodyFragment.this.f53892O1 != null && TopicBodyFragment.this.f53892O1.isAdded() && TopicBodyFragment.this.f53892O1.m56366ya() && !TopicBodyFragment.this.m31661k9()) {
                TopicBodyFragment.this.f53892O1.onBackPressed();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$z */
    public class C15420z implements CourseTopicListTitleBarDialog.InterfaceC15974e<TopicClassItem> {
        public C15420z() {
        }

        @Override // com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog.InterfaceC15974e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo49479a(TopicClassItem item) throws Throwable {
            TopicBodyFragment.this.f53923a2 = item;
            TopicBodyFragment.this.m59500Sd(item.getClassName());
            if (TopicBodyFragment.this.f53920Z1 != null) {
                TopicBodyFragment.this.f53920Z1.dismiss();
            }
            if (TopicBodyFragment.this.f53955n != null) {
                TopicBodyFragment.this.f53955n.setId(TopicBodyFragment.this.f53923a2.getTopicId());
                TopicBodyFragment.this.f53955n.setUuid(TopicBodyFragment.this.f53923a2.getTopicUUID());
                TopicBodyFragment topicBodyFragment = TopicBodyFragment.this;
                topicBodyFragment.f53865B1 = String.valueOf(topicBodyFragment.f53923a2.getAid());
                if (TopicBodyFragment.this.f53979y1 != null) {
                    TopicBodyFragment.this.f53979y1.setClassId(String.valueOf(TopicBodyFragment.this.f53923a2.getCid()));
                }
                TopicBodyFragment.this.m59521cd();
                TopicBodyFragment.this.m59538kd(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragment$z0 */
    public class C15421z0 implements CToolbar.InterfaceC8173c {
        public C15421z0() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == TopicBodyFragment.this.f53962q.getLeftAction()) {
                TopicBodyFragment.this.f53940i.onBackPressed();
            } else if (actionView == TopicBodyFragment.this.f53962q.getRightAction2()) {
                TopicBodyFragment.this.m59506Vd();
            }
        }
    }

    /* renamed from: Jd */
    public final void m59484Jd(TopicReply parent) {
        m59485Kd(parent, -1);
    }

    /* renamed from: Lc */
    public boolean m59486Lc(Group group) {
        return group != null && group.getDeptId() == 10000 && !C26117w.m106867s(this.f53955n.getUuid()) && this.f53955n.getUuid().contains("_topicDiscuss");
    }

    /* renamed from: Wc */
    public boolean m59507Wc(Group group) {
        return group != null && group.getShowWordCloud() == 1;
    }

    /* renamed from: ad */
    public final void m59516ad() {
        this.f53889N = 0;
        this.f53882J1 = "";
        this.f53884K1 = "";
        this.f53875G = 0;
        this.f53877H = 0L;
        this.f53978y.clear();
        m59479Hc();
        this.f53976x.setLoadMoreEnable(true);
        this.f53976x.m61081h();
        this.f53873F.setReplyOrderEnable(true);
        this.f53909W.setVisibility(8);
        this.f53873F.setLoadAllVisibility(8);
    }

    /* renamed from: gc */
    public final void m59530gc(TopicReply reply, TopicReply parentReply) {
        m59533hc(reply, parentReply, -1);
    }

    /* renamed from: ge */
    public final synchronized void m59532ge() {
        this.f53873F.setReplyOrderEnable(false);
        this.f53873F.setReplyOrder(this.f53896Q.getOrders());
        this.f53882J1 = "";
        this.f53884K1 = "";
        this.f53980z = true;
        this.f53976x.setLoadMoreEnable(true);
        this.f53976x.m61081h();
        this.f53873F.setReplyOrderEnable(true);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: mc */
    public final TopicReply m59543mc(TopicReply editReply) {
        for (int i11 = 0; i11 < this.f53978y.size(); i11++) {
            TopicReply topicReply = this.f53978y.get(i11);
            if (topicReply.getId() == editReply.getId()) {
                return topicReply;
            }
        }
        return null;
    }

    /* renamed from: nc */
    public final TopicReply m59546nc(TopicReply editReply) {
        for (int i11 = 0; i11 < this.f53938h1.size(); i11++) {
            TopicReply topicReply = this.f53938h1.get(i11);
            if (topicReply.getId() == editReply.getId()) {
                return topicReply;
            }
        }
        return null;
    }

    /* renamed from: wd */
    public void m59562wd(String data) {
        m59563xd(data, false);
    }

    /* renamed from: Ac */
    public static final Intent m59306Ac(Context context, String groupId, String groupBBSId, String groupName, long topicId, String activeId, String uuid) {
        Bundle bundle = new Bundle();
        bundle.putString("groupId", groupId);
        bundle.putString("groupBBSId", groupBBSId);
        bundle.putString(C14164z.f48667f, groupName);
        bundle.putString("mActiveId", activeId);
        bundle.putString("uuid", uuid);
        bundle.putLong("topicId", topicId);
        bundle.putInt("from", 11);
        Intent intent = new Intent(context, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        return intent;
    }

    /* renamed from: E9 */
    public static /* synthetic */ int m59318E9(TopicBodyFragment topicBodyFragment) {
        int i11 = topicBodyFragment.f53905U1;
        topicBodyFragment.f53905U1 = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fd */
    public void m59324Fd() {
        if (this.f53885L) {
            return;
        }
        String strM86883Ta = this.f53955n.getIsPraise() == 0 ? C21883s.m86883Ta(this.f53955n.getUuid(), AccountManager.m97946E().m97969F().getPuid(), this.f53949l.getBbsid()) : C21883s.m86858S(this.f53955n.getUuid(), AccountManager.m97946E().m97969F().getPuid(), this.f53949l.getBbsid());
        C14168f0 c14168f0 = new C14168f0(getActivity());
        this.f53885L = true;
        C14133d0.m54344a().m54350g(this.f53885L, NotifyFrom.TOPICBODY, this.f53952m);
        this.f53924b0.setClickable(false);
        c14168f0.m54600d((LifecycleOwner) this.f53940i, strM86883Ta, new C15357c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gd */
    public void m59328Gd() throws Throwable {
        if (this.f53955n == null) {
            return;
        }
        C37773j.m155402w(getActivity()).m155420t(AccountManager.m97946E().m97969F().getUid(), "100000020", this.f53955n.getId() + "");
        this.f53968t.setVisibility(0);
        this.f53968t.setEnabled(true);
        if (this.f53949l.getGroupAuth() != null && this.f53949l.getGroupAuth().getAddMem() == 1 && m59486Lc(this.f53949l) && this.f53957n2 == 1) {
            this.f53968t.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f53968t.setText(getString(C8207R.string.mission_end));
            this.f53968t.setTextSize(14.0f);
            this.f53968t.setBackgroundResource(0);
            this.f53968t.setTextColor(-16737793);
            this.f53968t.setOnClickListener(new ViewOnClickListenerC15394o0());
            m59514Zd();
            return;
        }
        if (this.f53949l.getGroupAuth() != null && this.f53949l.getGroupAuth().getAddMem() == 1 && m59486Lc(this.f53949l) && this.f53957n2 == 2) {
            this.f53968t.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f53968t.setText(getString(C8207R.string.create_topic_Once));
            this.f53968t.setMaxWidth(InterfaceC32369r.f125149I0);
            this.f53968t.setEllipsize(TextUtils.TruncateAt.END);
            this.f53968t.setTextSize(14.0f);
            this.f53968t.setBackgroundResource(0);
            this.f53968t.setTextColor(-16737793);
            this.f53968t.setOnClickListener(new ViewOnClickListenerC15397p0());
            m59514Zd();
            return;
        }
        this.f53968t.setVisibility(8);
        if (this.f53889N == C10883e.f36888w0 || (this.f53949l.getGroupAuth() != null && this.f53949l.getGroupAuth().getAddMem() == 1 && m59486Lc(this.f53949l))) {
            this.f53970u.setVisibility(8);
        } else if (C39327a.f143039q) {
            this.f53970u.setVisibility(8);
        } else {
            this.f53970u.setVisibility(0);
        }
    }

    /* renamed from: Kc */
    private void m59341Kc() throws Resources.NotFoundException {
        Group group;
        int i11 = this.f53891O;
        if ((i11 != C10883e.f36891y && i11 != C10883e.f36814A && i11 != C10883e.f36893z) || (group = this.f53949l) == null || C26117w.m106867s(group.getName())) {
            return;
        }
        if (this.f53891O != C10883e.f36814A) {
            this.f53966s.setTextColor(-6710887);
        }
        m59500Sd(this.f53949l.getName());
        this.f53966s.setCompoundDrawablePadding((int) C6514d.m23592a(this.f53940i, 2.0f));
    }

    /* renamed from: Sc */
    private boolean m59366Sc() {
        Topic topic = this.f53952m;
        return (topic == null || topic.getUserAuth() == null || this.f53952m.getUserAuth().getGroupAuth() == null || this.f53952m.getUserAuth().getGroupAuth().getAddMem() != 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Zb */
    public void m59386Zb(String uid, boolean remove) {
        ValidateFriendActivity.m100022q5(this.f53940i, 65446, uid, remove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Zc */
    public void m59387Zc() {
        if (this.f53949l.getStatus_join() != 1) {
            C15859d2 c15859d2M61111h = C15859d2.m61111h(this.f53940i, this.f53949l, this.f53943j, 15);
            c15859d2M61111h.m61116j(new C15414w());
            c15859d2M61111h.m61114f(this.f53969t1, new C15416x());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ae */
    public void m59390ae() {
        C16007e c16007e = new C16007e();
        c16007e.m61922c(this.f53896Q.getOrders());
        c16007e.m61921b(new C15375i()).m61926a(0).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C15378j()).m61926a(1).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C15384l()).m61926a(2).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61925f(this.f53940i, this.f53959o1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ed */
    public void m59399ed() {
        this.f53943j.destroyLoader(10);
        C6784m.m24778n(this.f53871E, 8);
        C15381k c15381k = null;
        C6784m.m24775k(this.f53871E, null);
        C6784m.m24778n(this.f53866C, 0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C26117w.m106867s(this.f53868C1) ? C21883s.m86630C4(this.f53949l.getId(), this.f53949l.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), 256) : C21883s.m87357zb(AccountManager.m97946E().m97969F().getUid(), 256, this.f53868C1));
        this.f53943j.initLoader(10, bundle, new C15380j1(this, c15381k));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fc */
    public void m59402fc() {
        try {
            this.f53943j.destroyLoader(5);
            C6784m.m24778n(this.f53869D, 0);
            String strM87227r1 = C21883s.m87227r1(AccountManager.m97946E().m97969F().getPuid(), this.f53949l.getId(), this.f53949l.getBbsid(), this.f53955n.getUuid(), String.valueOf(this.f53955n.getId()));
            Bundle bundle = new Bundle();
            bundle.putString("url", strM87227r1);
            this.f53943j.initLoader(5, bundle, new C15371g1(this, null));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hd */
    public void m59407hd() {
        if (this.f53954m2 == null) {
            C21127j c21127j = new C21127j(this.f53940i, this.f53943j);
            this.f53954m2 = c21127j;
            c21127j.m83501h(new C15385l0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: he */
    public void m59408he() {
        TopicListView topicListView = this.f53974w;
        if (topicListView != null) {
            int firstVisiblePosition = topicListView.getFirstVisiblePosition();
            int lastVisiblePosition = this.f53974w.getLastVisiblePosition();
            if (firstVisiblePosition == 0 || this.f53864B.getCount() == 0) {
                return;
            }
            this.f53975w1 = true;
            if (lastVisiblePosition > 6) {
                this.f53974w.setAdapter((BaseAdapter) this.f53864B);
                this.f53974w.setSelection(6);
            }
            this.f53974w.postDelayed(new RunnableC15364e0(), 20L);
            if (this.f53912X.getVisibility() == 0) {
                this.f53912X.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ic */
    public void m59411ic() {
        Intent intent = new Intent(this.f53940i, (Class<?>) CreateTopicActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f53949l);
        bundle.putParcelable("topic", this.f53952m);
        TopicFolder topicFolder = this.f53919Z0;
        if (topicFolder != null) {
            bundle.putParcelable("folder", topicFolder);
        }
        bundle.putInt("maxW", 1080);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65298);
    }

    private void initView(View view) throws Resources.NotFoundException {
        View viewFindViewById = view.findViewById(C8207R.id.reply_bg);
        this.f53895P1 = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.reply_viewLoading);
        this.f53897Q1 = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        TextView textView = (TextView) this.f53897Q1.findViewById(C8207R.id.tvLoading);
        this.f53899R1 = textView;
        textView.setText(C8207R.string.note_repley_isending);
        C15381k c15381k = null;
        this.f53895P1.setOnClickListener(new ViewOnClickListenerC15365e1(this, c15381k));
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.to_top);
        this.f53912X = imageView;
        imageView.setOnClickListener(new ViewOnClickListenerC15365e1(this, c15381k));
        this.f53962q = (CToolbar) view.findViewById(C8207R.id.viewToolbar);
        this.f53959o1 = view.findViewById(C8207R.id.bottomBar);
        if (this.f53889N == 14) {
            this.f53962q.setVisibility(8);
        } else {
            this.f53962q.setVisibility(0);
        }
        this.f53969t1 = view.findViewById(C8207R.id.rlContainer);
        this.f53962q.setOnClickListener(new ViewOnClickListenerC15365e1(this, c15381k));
        ActionView leftAction = this.f53962q.getLeftAction();
        this.f53964r = leftAction;
        leftAction.setVisibility(0);
        this.f53964r.setContentDescription("返回按钮");
        AppCompatTextView titleView = this.f53962q.getTitleView();
        this.f53966s = titleView;
        titleView.setMaxLines(2);
        Group group = this.f53949l;
        if (group != null) {
            m59500Sd(group.getName());
        }
        ActionView rightAction = this.f53962q.getRightAction();
        this.f53968t = rightAction;
        rightAction.setVisibility(8);
        ActionView rightAction2 = this.f53962q.getRightAction2();
        this.f53970u = rightAction2;
        rightAction2.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C25727R.drawable.group_shared), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f53970u.setImportantForAccessibility(2);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rlLoadAll);
        this.f53909W = relativeLayout;
        relativeLayout.setOnClickListener(new ViewOnClickListenerC15365e1(this, c15381k));
        TopicListView topicListView = (TopicListView) view.findViewById(C8207R.id.lvTopic);
        this.f53974w = topicListView;
        topicListView.mo107119c();
        this.f53974w.setOnRefreshListener(new C15381k());
        View viewInflate = this.f53898R.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f53972v = viewInflate;
        if (this.f53889N != 14) {
            this.f53974w.addHeaderView(viewInflate);
            this.f53972v.setOnClickListener(new ViewOnClickListenerC15412v());
        }
        ViewTopicReplyListFooter viewTopicReplyListFooter = new ViewTopicReplyListFooter(this.f53940i);
        this.f53976x = viewTopicReplyListFooter;
        viewTopicReplyListFooter.m61083j("");
        this.f53976x.setTopicReplyListFooterListener(new C15370g0());
        this.f53974w.setOnScrollListener(new C15403r0());
        if (this.f53889N == C10883e.f36888w0) {
            this.f53974w.setCanRefresh(false);
            this.f53959o1.setVisibility(8);
        }
        this.f53974w.addFooterView(this.f53976x);
        View viewFindViewById3 = view.findViewById(C8207R.id.viewLoading);
        this.f53866C = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        View viewFindViewById4 = view.findViewById(C8207R.id.viewLoading2);
        this.f53869D = viewFindViewById4;
        C6784m.m24778n(viewFindViewById4, 8);
        View viewFindViewById5 = view.findViewById(C8207R.id.viewReload);
        this.f53871E = viewFindViewById5;
        viewFindViewById5.setVisibility(8);
        this.f53871E.setOnClickListener(new ViewOnClickListenerC15365e1(this, c15381k));
        TextView textView2 = (TextView) this.f53959o1.findViewById(C8207R.id.etReplyText);
        this.f53921a0 = textView2;
        textView2.setHint(getString(C8207R.string.something_xuexitong_reply));
        this.f53921a0.setOnClickListener(new ViewOnClickListenerC15365e1(this, c15381k));
        Button button = (Button) this.f53959o1.findViewById(C8207R.id.btnPraise);
        this.f53924b0 = button;
        button.setOnClickListener(new ViewOnClickListenerC15365e1(this, c15381k));
        this.f53924b0.setContentDescription(getString(C8207R.string.praise_count_tag));
        this.f53927c0 = (TextView) this.f53959o1.findViewById(C8207R.id.tv_praise_count);
        Topic topic = this.f53952m;
        if (topic != null) {
            m59542le(topic.getS_praiseCount2());
        }
        Button button2 = (Button) this.f53959o1.findViewById(C8207R.id.btnShare);
        this.f53867C0 = button2;
        button2.setVisibility(8);
        this.f53867C0.setOnClickListener(new ViewOnClickListenerC15365e1(this, c15381k));
        ImageView imageView2 = (ImageView) this.f53959o1.findViewById(C8207R.id.btnSelectImage);
        this.f53915Y = imageView2;
        imageView2.setOnClickListener(new ViewOnClickListenerC15365e1(this, c15381k));
        this.f53915Y.setImportantForAccessibility(2);
        this.f53918Z = (TextView) this.f53959o1.findViewById(C8207R.id.tvImageCount);
        Button button3 = (Button) this.f53959o1.findViewById(C8207R.id.btn_smilies);
        this.f53963q1 = button3;
        button3.setVisibility(8);
        this.f53963q1.setOnClickListener(new ViewOnClickListenerC15365e1(this, c15381k));
        this.f53872E1 = (ScreenCastController) view.findViewById(C8207R.id.screen_control);
        this.f53962q.setOnActionClickListener(this.f53926b2);
    }

    /* renamed from: je */
    private void m59415je(TopicBody topicBody, Topic topic) {
        if (topicBody == null) {
            return;
        }
        topic.setTopicBody(topicBody);
        topic.setChoice(topicBody.getChoice());
        topic.setContent(topicBody.getText_content());
        topic.setContent_imgs(topicBody.getImg_data());
        topic.setCreaterId(topicBody.getCreaterId());
        topic.setCreaterName(topicBody.getCreaterName());
        topic.setCreate_time(topicBody.getCreate_time());
        topic.setId(topicBody.getId());
        topic.setIsPraise(topicBody.getIsPraise());
        topic.setPhoto(topicBody.getPhoto());
        topic.setPraise_count(topicBody.getPraise_count());
        topic.setS_praisecount(topicBody.getS_praisecount());
        topic.setS_replycount(topicBody.getS_replycount());
        topic.setReply_count(topicBody.getReply_count());
        topic.setTitle(topicBody.getTitle());
        topic.setTop(topicBody.getTop());
        topic.setCreaterFacility(topicBody.getCreaterFacility());
        topic.setIsRepost(topicBody.getIsRepost());
        topic.setType(topicBody.getType());
        topic.setAttachment(topicBody.getAttachment());
        topic.setReadPersonCount(topicBody.getReadPersonCount());
        topic.setS_readcount(topicBody.getS_readcount());
        topic.setShareUrl(topicBody.getShareUrl());
        topic.setUserAuth(topicBody.getUserAuth());
        topic.setScore(topicBody.getScore());
        topic.setUuid(topicBody.getUuid());
        topic.setMyReplysCount(topicBody.getMyReplysCount());
    }

    /* renamed from: sc */
    private List<String> m59440sc() {
        Topic topic;
        ArrayList arrayList = new ArrayList();
        arrayList.add(f53848f3);
        if (this.f53955n.getUserAuth() != null && (topic = this.f53952m) != null && topic.getGroup() != null && this.f53952m.getGroup().getIsShowPrice() == 1 && this.f53955n.getUserAuth().getOperationAuth().getScoreSet() == 1) {
            arrayList.add(f53849g3);
        }
        return arrayList;
    }

    /* renamed from: sd */
    public static TopicBodyFragment m59441sd(Bundle args) {
        TopicBodyFragment topicBodyFragment = new TopicBodyFragment();
        topicBodyFragment.setArguments(args);
        return topicBodyFragment;
    }

    /* renamed from: uc */
    private List<String> m59448uc() {
        ArrayList arrayList = new ArrayList();
        List<TopicReply> list = this.f53978y;
        if (list != null) {
            Iterator<TopicReply> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getCreaterPuid() + "");
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: vd */
    public void m59452vd(String item) {
        if (C26117w.m106852d(item, f53848f3)) {
            if (this.f53879I) {
                m59390ae();
                return;
            } else {
                m59519be();
                return;
            }
        }
        if (C26117w.m106852d(item, f53849g3)) {
            Intent intent = new Intent(this.f53940i, (Class<?>) TopicReplyBatchScoringActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("mTopTopics", (ArrayList) this.f53938h1);
            bundle.putParcelableArrayList("mTopicReplyList", (ArrayList) this.f53978y);
            bundle.putParcelable("mTopic", this.f53952m);
            bundle.putParcelable("mGroupInfo", this.f53949l);
            bundle.putInt(C21091c.f77346c, this.f53896Q.getOrders());
            bundle.putString("lastValue", this.f53882J1);
            bundle.putString("lastAuxValue", this.f53884K1);
            intent.putExtras(bundle);
            startActivityForResult(intent, 123123);
        }
    }

    /* renamed from: x9 */
    public static /* synthetic */ int m59456x9(TopicBodyFragment topicBodyFragment) {
        int i11 = topicBodyFragment.f53901S1;
        topicBodyFragment.f53901S1 = i11 + 1;
        return i11;
    }

    /* renamed from: xc */
    public static final Intent m59459xc(Context context, AttGroup attGroup, AttTopic attTopic, int from) {
        Bundle bundle = new Bundle();
        bundle.putString("groupId", attGroup.getId());
        bundle.putString("groupBBSId", attGroup.getBbsId());
        bundle.putString(C14164z.f48667f, attGroup.getName());
        bundle.putLong("topicId", attTopic.getId());
        bundle.putString("uuid", attTopic.getUuid());
        bundle.putInt("sign", 1);
        bundle.putInt("from", from);
        Intent intent = new Intent(context, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        return intent;
    }

    /* renamed from: y9 */
    public static /* synthetic */ int m59460y9(TopicBodyFragment topicBodyFragment) {
        int i11 = topicBodyFragment.f53901S1;
        topicBodyFragment.f53901S1 = i11 - 1;
        return i11;
    }

    /* renamed from: yc */
    public static final Intent m59463yc(Context context, String groupId, String groupBBSId, String groupName, long topicId) {
        Bundle bundle = new Bundle();
        bundle.putString("groupId", groupId);
        bundle.putString("groupBBSId", groupBBSId);
        bundle.putString(C14164z.f48667f, groupName);
        bundle.putLong("topicId", topicId);
        bundle.putInt("from", 2);
        Intent intent = new Intent(context, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        return intent;
    }

    /* renamed from: yd */
    public static final void m59464yd(Context context, String groupId, long topicId, boolean replyMode) {
        Bundle bundle = new Bundle();
        bundle.putString("groupId", groupId);
        bundle.putLong("topicId", topicId);
        bundle.putInt("from", 2);
        bundle.putBoolean("replyMode", replyMode);
        Intent intent = new Intent(context, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: zc */
    public static final Intent m59468zc(Context context, String groupId, String groupBBSId, String groupName, long topicId, String uuid) {
        Bundle bundle = new Bundle();
        bundle.putString("groupId", groupId);
        bundle.putString("groupBBSId", groupBBSId);
        bundle.putString(C14164z.f48667f, groupName);
        bundle.putLong("topicId", topicId);
        bundle.putString("uuid", uuid);
        bundle.putInt("enterMarkType", 1);
        bundle.putInt("from", 2);
        Intent intent = new Intent(context, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        return intent;
    }

    /* renamed from: Cc */
    public final void m59472Cc(int inputType, boolean replyBody, int position) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("replyBody", replyBody);
        C12265d.m47318b().m47322e("topic", this.f53952m);
        bundle.putParcelable("parentReply", this.f53883K);
        bundle.putParcelable("editReply", this.f53904U);
        bundle.putParcelable("group", this.f53949l);
        bundle.putInt("resultImageWidth", 1080);
        bundle.putInt(RemoteMessageConst.INPUT_TYPE, inputType);
        bundle.putInt("canChooseOriginalImg", 1);
        bundle.putParcelable("courseGroupClassInfo", this.f53979y1);
        if (this.f53892O1 == null) {
            this.f53892O1 = TopicReplyEditorFragment.m60511jb(bundle);
        }
        this.f53895P1.setVisibility(0);
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(this.f53940i.getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(this.f53940i.getWindow(), Integer.MIN_VALUE, true);
        }
        this.f53892O1.mo56344Ra(this);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_reply, this.f53892O1, this.f53903T1).commitAllowingStateLoss();
        this.f53959o1.setVisibility(8);
        if (position >= 0) {
            this.f53958o.postDelayed(new RunnableC15367f0(position), 300L);
        }
    }

    /* renamed from: Cd */
    public final void m59473Cd() {
        TopicBody topicBody = this.f53955n;
        if (topicBody == null) {
            return;
        }
        String strM87310w9 = C21883s.m87310w9(topicBody.getId());
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(strM87310w9);
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this.f53940i, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65449);
    }

    /* renamed from: Gc */
    public final int m59478Gc() {
        C15885i3 c15885i3 = this.f53862A;
        if (c15885i3 == null) {
            return -1;
        }
        return c15885i3.m61332k();
    }

    /* renamed from: Hc */
    public final void m59479Hc() {
        C41636c c41636c = this.f53864B;
        if (c41636c != null) {
            c41636c.notifyDataSetChanged();
        }
    }

    /* renamed from: Hd */
    public final void m59480Hd() {
        NetWorkChangeReceiver netWorkChangeReceiver = new NetWorkChangeReceiver();
        this.f53971u1 = netWorkChangeReceiver;
        netWorkChangeReceiver.m52200a(new C15388m0());
        this.f53940i.registerReceiver(this.f53971u1, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), C41380a.m167629a(getContext()), null);
    }

    /* renamed from: Ic */
    public final void m59481Ic() {
        String tags;
        this.f53949l = (Group) this.f53946k.getParcelable(CreateTopicActivityNew.f51311b1);
        Object objM47321d = C12265d.m47318b().m47321d("topic");
        if (objM47321d != null) {
            this.f53952m = (Topic) objM47321d;
            C12265d.m47318b().m47320c("topic");
        }
        this.f53919Z0 = (TopicFolder) this.f53946k.getParcelable("folder");
        this.f53887M = this.f53946k.getInt("replyOrder", 0);
        this.f53889N = this.f53946k.getInt("from", 0);
        this.f53922a1 = this.f53946k.getParcelableArrayList("folderlist");
        this.f53911W1 = this.f53946k.getInt("enterMarkType", 0);
        CourseGroupClassItem courseGroupClassItem = (CourseGroupClassItem) this.f53946k.getParcelable("courseGroupClassItem");
        this.f53979y1 = courseGroupClassItem;
        if (courseGroupClassItem == null) {
            this.f53979y1 = (CourseGroupClassItem) this.f53946k.getParcelable("courseGroupClassInfo");
        }
        this.f53891O = this.f53946k.getInt(C10883e.f36843a);
        this.f53894P0 = this.f53946k.getBoolean("showFrom", false);
        this.f53907V0 = this.f53946k.getString("topicClazzInfo");
        int i11 = this.f53889N;
        if (i11 == 3 || i11 == 2 || i11 == 6 || i11 == 10) {
            this.f53877H = this.f53946k.getLong(C33668q.f128739i);
            this.f53879I = true;
            this.f53863A1 = this.f53946k.getInt(RemoteMessageConst.MSGID);
        }
        if (this.f53889N == 11) {
            this.f53865B1 = this.f53946k.getString("mActiveId");
        }
        int i12 = this.f53889N;
        if (i12 == 2 || i12 == 3 || i12 == 4 || i12 == 5 || i12 == 6 || i12 == 7 || i12 == 8 || i12 == 9 || i12 == 10 || i12 == 11) {
            String string = this.f53946k.getString("groupId");
            String string2 = this.f53946k.getString(C14164z.f48667f);
            String string3 = this.f53946k.getString("groupBBSId");
            this.f53868C1 = this.f53946k.getString("s_circleId");
            this.f53870D1 = this.f53946k.getString("s_topicId");
            long id2 = this.f53946k.getLong("topicId");
            String string4 = this.f53946k.getString("uuid");
            Group group = this.f53949l;
            if (group != null) {
                string = group.getId();
                string3 = this.f53949l.getBbsid();
                string2 = this.f53949l.getName();
            }
            Topic topic = this.f53952m;
            if (topic != null) {
                id2 = topic.getId();
                string4 = this.f53952m.getUuid();
                tags = this.f53952m.getTags();
            } else {
                tags = "";
            }
            Group group2 = new Group();
            this.f53949l = group2;
            group2.setId(string);
            this.f53949l.setBbsid(string3);
            this.f53949l.setName(string2);
            Topic topic2 = new Topic();
            this.f53952m = topic2;
            topic2.setId(id2);
            this.f53952m.setUuid(string4);
            this.f53952m.setGroup(this.f53949l);
            this.f53952m.setTags(tags);
            UserAuth userAuth = new UserAuth();
            userAuth.setGroupAuth(new GroupAuth());
            userAuth.setOperationAuth(new OperationAuth());
            this.f53952m.setUserAuth(userAuth);
            this.f53913X0 = this.f53946k.getBoolean("replyMode");
        }
        if (this.f53952m == null) {
            C6518a.m23606k(this.f53940i, "获取话题正文失败").m23623s();
            this.f53940i.onBackPressed();
        }
    }

    /* renamed from: Jc */
    public final View m59483Jc() {
        View viewInflate = LayoutInflater.from(this.f53940i).inflate(C8207R.layout.layout_topicbody_notjoin_head, (ViewGroup) null);
        GroupAvatar groupAvatar = (GroupAvatar) viewInflate.findViewById(C8207R.id.gaHeader);
        groupAvatar.mo38551e(4);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvGroupName);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvJoinGroup);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.tvGroupMemeberCount);
        TextView textView4 = (TextView) viewInflate.findViewById(C8207R.id.tvGroupTopicCount);
        if (this.f53949l.getStatus_join() == 1) {
            C6784m.m24778n(textView2, 8);
            viewInflate.setOnClickListener(new ViewOnClickListenerC15402r());
        }
        if (this.f53949l.getLogo_img() != null) {
            groupAvatar.setImage(this.f53949l.getLogo_img().getLitimg());
        } else {
            groupAvatar.setImage(this.f53949l.getPhotoList());
        }
        groupAvatar.setBackgroundColor(Color.parseColor("#f5f5f5"));
        groupAvatar.setOnClickListener(new ViewOnClickListenerC15405s());
        textView.setText(this.f53949l.getName());
        textView.setOnClickListener(new ViewOnClickListenerC15408t());
        if (C26117w.m106867s(this.f53949l.getS_memCount())) {
            C6784m.m24778n(textView3, 8);
        } else {
            C6784m.m24777m(textView3, "成员:" + this.f53949l.getS_memCount());
            C6784m.m24778n(textView3, 0);
        }
        if (C26117w.m106867s(this.f53949l.getS_topicCount())) {
            C6784m.m24778n(textView4, 8);
        } else {
            C6784m.m24777m(textView4, "话题:" + this.f53949l.getS_topicCount());
        }
        C6784m.m24775k(textView2, new ViewOnClickListenerC15410u());
        return viewInflate;
    }

    /* renamed from: Kd */
    public final void m59485Kd(TopicReply parent, int position) {
        this.f53883K = parent;
        m59472Cc(0, false, position);
    }

    /* renamed from: Ld */
    public final void m59487Ld(String type, long sourceId) {
        String str;
        Intent intent = new Intent(this.f53940i, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putLong("sourceId", sourceId);
        if (this.f53949l != null) {
            str = "{\"bbsid\":" + this.f53949l.getBbsid() + C37850f.f139769d;
        } else {
            str = "";
        }
        bundle.putString("sourceContent", str);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: Mc */
    public boolean m59488Mc() {
        return this.f53936g1;
    }

    /* renamed from: Nc */
    public boolean m59490Nc() {
        return this.f53893P;
    }

    /* renamed from: Nd */
    public final void m59491Nd() {
        if (this.f53889N != 3 || this.f53877H == 0 || this.f53978y.size() <= 0 || this.f53942i2) {
            return;
        }
        this.f53942i2 = true;
        int iM59540lc = m59540lc();
        if (iM59540lc < 0) {
            C6518a.m23606k(this.f53940i, "没有找到该评论").m23623s();
        } else if (iM59540lc < this.f53974w.getAdapter().getCount()) {
            m59548ne(iM59540lc);
            this.f53958o.postDelayed(new RunnableC15351a(iM59540lc), 200L);
        }
    }

    /* renamed from: Oc */
    public boolean m59492Oc() {
        return this.f53889N == 7;
    }

    /* renamed from: Od */
    public final void m59493Od() {
        TopicBody topicBody = this.f53955n;
        if (topicBody == null) {
            return;
        }
        if (topicBody.getIsPraise() == 0) {
            this.f53924b0.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.group_unpraise), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f53924b0.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.group_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: Pc */
    public boolean m59494Pc() {
        return this.f53889N == 8;
    }

    /* renamed from: Pd */
    public void m59495Pd(int puid) {
        if (TextUtils.isEmpty(puid + "")) {
            return;
        }
        C35189c.m139842N(this.f53940i).m139873P(puid + "");
    }

    /* renamed from: Qc */
    public boolean m59496Qc() {
        int i11 = this.f53889N;
        return i11 == 3 || i11 == 10 || i11 == 6;
    }

    /* renamed from: Qd */
    public final void m59497Qd() {
        List<TopicReply> list = this.f53978y;
        int size = 0;
        int size2 = (list == null || list.isEmpty()) ? 0 : this.f53978y.size();
        List<TopicReply> list2 = this.f53938h1;
        if (list2 != null && !list2.isEmpty()) {
            size2 += this.f53938h1.size();
        }
        TopicBody topicBody = this.f53955n;
        if (topicBody != null && topicBody.getPraise_users() != null && !this.f53955n.getPraise_users().isEmpty()) {
            size = this.f53955n.getPraise_users().size();
        }
        this.f53873F.m61046t(size, size2);
    }

    /* renamed from: Rc */
    public boolean m59498Rc() {
        return this.f53928c1;
    }

    /* renamed from: Sd */
    public void m59500Sd(String title) throws Resources.NotFoundException {
        if (title == null) {
            title = "";
        }
        String str = "[" + getString(C8207R.string.my_group) + "] ";
        if (m59494Pc()) {
            this.f53966s.setText(getString(C8207R.string.topiclist_item_topic));
            return;
        }
        if (this.f53923a2 != null && this.f53917Y1.size() >= 1) {
            this.f53966s.setText(this.f53923a2.getClassName());
            m59499Rd(C8207R.drawable.blue_ic_down);
            this.f53966s.setOnClickListener(new ViewOnClickListenerC15353a1());
            return;
        }
        Group group = this.f53949l;
        if (group != null && group.getDeptId() != 0) {
            this.f53966s.setTextSize(18.0f);
            this.f53966s.setText(title);
            this.f53966s.setOnClickListener(null);
            return;
        }
        String str2 = str + title;
        this.f53966s.setTextSize(18.0f);
        SpannableString spannableString = new SpannableString(str2);
        int length = str.length();
        int length2 = str2.length();
        if (length >= length2) {
            this.f53966s.setText(spannableString);
            return;
        }
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0099ff")), length, length2, 33);
        spannableString.setSpan(new AbsoluteSizeSpan((int) C6514d.m23595d(this.f53940i, 13.0f)), 0, length, 33);
        this.f53966s.setText(spannableString);
        this.f53966s.setOnClickListener(new ViewOnClickListenerC15356b1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Td */
    public final void m59502Td() throws Resources.NotFoundException {
        this.f53952m.setTitle(this.f53955n.getTitle());
        this.f53952m.setTopicBody(this.f53955n);
        m59500Sd(this.f53949l.getName());
        Object[] objArr = 0;
        if (this.f53950l1) {
            ViewTopicBody viewTopicBody = this.f53873F;
            if (viewTopicBody != null) {
                viewTopicBody.m61031S(this.f53952m, this.f53960p, this.f53949l, this.f53894P0, this.f53934f1, this.f53919Z0, this.f53941i1, this.f53889N);
            }
        } else {
            ViewTopicBody viewTopicBody2 = new ViewTopicBody(this.f53940i);
            this.f53873F = viewTopicBody2;
            viewTopicBody2.setIsSuperMan(this.f53947k1);
            this.f53873F.setReplyOrder(this.f53896Q.getOrders());
            this.f53873F.setTopicBodyListener(new C15398p1(this, objArr == true ? 1 : 0));
            this.f53873F.setTopicClazzText(this.f53907V0);
            this.f53873F.m61031S(this.f53952m, this.f53960p, this.f53949l, this.f53894P0, this.f53934f1, this.f53919Z0, this.f53941i1, this.f53889N);
            this.f53873F.m61023J();
            m59497Qd();
            if (this.f53889N == 14) {
                this.f53873F.m61020F();
            }
        }
        ViewTopicBody viewTopicBody3 = this.f53873F;
        if (viewTopicBody3 != null) {
            viewTopicBody3.m61030R();
        }
        m59493Od();
        this.f53978y = new ArrayList();
        OperationAuth operationAuth = this.f53952m.getUserAuth() != null ? this.f53952m.getUserAuth().getOperationAuth() : null;
        if (operationAuth == null) {
            operationAuth = new OperationAuth();
        }
        C15885i3 c15885i3 = new C15885i3(this.f53940i, this.f53978y, this.f53938h1, operationAuth);
        this.f53862A = c15885i3;
        c15885i3.m61343v(this.f53947k1);
        this.f53862A.m61318J(this.f53960p);
        this.f53862A.m61311C(this.f53877H);
        this.f53862A.m61325Q(this.f53952m);
        this.f53862A.m61342u(this.f53949l);
        this.f53862A.m61315G(ClassCastScreenManager.m101093h().m101129m() == 1);
        this.f53864B = new C41636c(this.f53862A);
        if (m59503Uc() && !m59494Pc() && m59505Vc()) {
            this.f53949l.getDeptId();
        }
        if (this.f53889N != 14) {
            this.f53864B.m168606a(this.f53873F);
        }
        this.f53974w.setAdapter((BaseAdapter) this.f53864B);
        this.f53862A.m61326R(this.f53935f2);
        this.f53958o.post(new RunnableC15369g());
        this.f53962q.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC15372h());
    }

    /* renamed from: Uc */
    public boolean m59503Uc() {
        return this.f53889N != 0;
    }

    /* renamed from: Vc */
    public final boolean m59505Vc() {
        return this.f53949l.getStatus_join() != 1;
    }

    /* renamed from: Vd */
    public final void m59506Vd() {
        Group group;
        if (this.f53952m.getGroup() == null && (group = this.f53949l) != null) {
            this.f53952m.setGroup(group);
        }
        if (this.f53952m.getGroup() == null) {
            return;
        }
        C35164d.m139659i(0);
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51853n(this.f53952m));
        C13449m.m51830T(getActivity(), sourceData, 300);
    }

    /* renamed from: Wd */
    public final void m59508Wd() throws Resources.NotFoundException {
        m59499Rd(C8207R.drawable.blue_ic_up);
        CourseTopicListTitleBarDialog courseTopicListTitleBarDialog = new CourseTopicListTitleBarDialog(getActivity(), C8207R.style.StudyTheme_Light_Dialog);
        this.f53920Z1 = courseTopicListTitleBarDialog;
        courseTopicListTitleBarDialog.m61820m(this.f53939h2);
        this.f53920Z1.setCanceledOnTouchOutside(false);
        this.f53920Z1.setOnDismissListener(this.f53937g2);
        this.f53920Z1.m61819l(this.f53917Y1);
        this.f53920Z1.m61818k(this.f53923a2);
        this.f53920Z1.m61821n(36929);
        this.f53920Z1.show();
    }

    /* renamed from: Xc */
    public boolean m59509Xc() {
        return this.f53902T;
    }

    /* renamed from: Yb */
    public final void m59511Yb(final Topic topic) {
        if (topic != null) {
            this.f53941i1.m64782h(topic.getAttachment());
        }
    }

    /* renamed from: Yc */
    public boolean m59512Yc() {
        return this.f53900S;
    }

    /* renamed from: Yd */
    public final void m59513Yd() {
        String string = getString(C8207R.string.restart_topic);
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(string).m24867L(C8207R.string.reissue, new DialogInterfaceOnClickListenerC15400q0()).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: Z8 */
    public void mo56371Z8(Bundle bundle) {
        TopicBody topicBody;
        Topic topic;
        TopicReplyEditorFragment topicReplyEditorFragment = this.f53892O1;
        if (topicReplyEditorFragment != null && topicReplyEditorFragment.isAdded()) {
            getChildFragmentManager().beginTransaction().remove(this.f53892O1).commitAllowingStateLoss();
        }
        this.f53981z1 = true;
        this.f53892O1 = null;
        C6784m.m24778n(this.f53895P1, 8);
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(this.f53940i.getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(this.f53940i.getWindow(), -1, true);
        }
        C6784m.m24778n(this.f53959o1, 0);
        if (bundle != null) {
            TopicReply topicReply = (TopicReply) bundle.getParcelable("reply");
            if (topicReply == null) {
                return;
            }
            m59510Xd();
            ViewTopicBody viewTopicBody = this.f53873F;
            if (viewTopicBody != null && (topic = this.f53952m) != null) {
                viewTopicBody.m61034V(true, topic);
            }
            if (this.f53904U == null) {
                for (int i11 = 0; i11 < this.f53978y.size(); i11++) {
                    TopicReply topicReply2 = this.f53978y.get(i11);
                    if (topicReply2.getId() == topicReply.getId()) {
                        topicReply2.setContent(topicReply.getContent());
                        topicReply2.setContent(topicReply.getContentTag());
                        return;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(topicReply);
            m59515ac(arrayList);
            TopicReply topicReply3 = this.f53904U;
            if (topicReply3 == null) {
                this.f53961p1 = -1;
                TopicReply topicReply4 = this.f53883K;
                if (topicReply4 == null) {
                    if (ClassCastScreenManager.m101093h().m101129m() != 1) {
                        if (this.f53896Q.getOrders() == 1) {
                            this.f53978y.add(0, topicReply);
                            m59522ce();
                            this.f53961p1 = this.f53901S1;
                        } else if (!this.f53976x.m61079f()) {
                            this.f53978y.add(topicReply);
                            this.f53961p1 = this.f53978y.size() - 1;
                        }
                    }
                } else if (topicReply4.getTop() == 1) {
                    m59523dc(topicReply, this.f53938h1);
                } else {
                    m59523dc(topicReply, this.f53978y);
                }
                if (this.f53883K == null && (topicBody = this.f53955n) != null) {
                    topicBody.setReply_count(topicBody.getReply_count() + 1);
                    this.f53955n.addS_replycount(1);
                    this.f53952m.setReply_count(this.f53955n.getReply_count());
                    this.f53952m.setS_replycount(this.f53955n.getS_replycount());
                    this.f53873F.m61043e0(this.f53955n.getS_replycount());
                    this.f53905U1++;
                }
                m59479Hc();
                boolean zM59501Tc = m59501Tc();
                if (this.f53961p1 != -1 && zM59501Tc) {
                    this.f53958o.postDelayed(new RunnableC15359c1(), 200L);
                }
                this.f53883K = null;
                if (this.f53978y.size() == 0) {
                    this.f53976x.m61082i("");
                }
                m59497Qd();
            } else {
                topicReply3.setContent(topicReply.getContent());
                this.f53904U.setImg_data(topicReply.getImg_data());
                this.f53904U.setUpdateText(topicReply.getUpdateText());
                this.f53904U.setAtTo(topicReply.getAtTo());
                if (topicReply.getAttachment() != null && topicReply.getAttachment().size() > 0) {
                    this.f53904U.setAttachment(topicReply.getAttachment());
                }
                m59479Hc();
                this.f53904U = null;
                this.f53883K = null;
            }
            m59407hd();
            EventBus.getDefault().post(new C15935u2(this.f53952m, true));
        } else {
            this.f53904U = null;
            this.f53883K = null;
        }
        C14108f0.m54197h().m54208H(this.f53952m);
        m59524dd();
    }

    /* renamed from: Zd */
    public final void m59514Zd() {
        this.f53970u.setVisibility(0);
        this.f53970u.setText("");
        this.f53970u.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C25727R.drawable.group_shared), (Drawable) null, (Drawable) null, (Drawable) null);
    }

    /* renamed from: ac */
    public final void m59515ac(final List<TopicReply> topicReplyList) {
        if (topicReplyList != null) {
            Iterator<TopicReply> it = topicReplyList.iterator();
            while (it.hasNext()) {
                this.f53941i1.m64782h(it.next().getAttachment());
            }
        }
    }

    /* renamed from: bc */
    public final int m59517bc() {
        if (this.f53896Q.getOrders() == 0) {
            int i11 = this.f53875G;
            if (i11 - 1 <= 0) {
                return 0;
            }
            return ((i11 - 1) / 20) * 20;
        }
        int i12 = this.f53875G;
        int i13 = i12 + 1;
        int i14 = this.f53932e1;
        if (i13 > i14) {
            return 0;
        }
        return (((i14 - i12) + 1) / 20) * 20;
    }

    /* renamed from: bd */
    public final void m59518bd() {
        if (C26117w.m106867s(this.f53865B1)) {
            try {
                this.f53865B1 = new JSONObject(this.f53955n.getTransInfo()).optString("activeId");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (C26117w.m106867s(this.f53865B1)) {
            return;
        }
        C11603x.m44687f().m44689c(this.f53865B1).observe(getViewLifecycleOwner(), new C15411u0());
        if (this.f53949l.getGroupAuth() != null && this.f53949l.getGroupAuth().getAddMem() == 1 && m59486Lc(this.f53949l) && this.f53923a2 == null) {
            m59470Bc(this.f53865B1);
        }
    }

    /* renamed from: be */
    public final void m59519be() {
        C16007e c16007e = new C16007e();
        c16007e.m61922c(this.f53896Q.getOrders());
        c16007e.m61921b(new C15387m()).m61926a(1).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C15390n()).m61926a(0).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C15393o()).m61926a(2).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61925f(this.f53940i, this.f53959o1);
    }

    /* renamed from: cc */
    public final boolean m59520cc() {
        TopicBody topicBody = this.f53955n;
        String uuid = topicBody != null ? topicBody.getUuid() : "";
        if (C26117w.m106867s(uuid)) {
            Topic topic = this.f53952m;
            uuid = topic != null ? topic.getUuid() : "";
        }
        if (C26117w.m106867s(uuid)) {
            return false;
        }
        return uuid.endsWith("_topicDiscuss");
    }

    /* renamed from: cd */
    public final void m59521cd() throws Throwable {
        TopicBody topicBody;
        Object objM47321d;
        int i11 = this.f53889N;
        if (i11 == 2 || i11 == 4 || i11 == 1 || i11 == 5 || i11 == 7 || i11 == 8 || i11 == 6 || i11 == 9 || i11 == 10 || i11 == 11) {
            m59399ed();
        } else if (i11 == 14) {
            Object objM47321d2 = C12265d.m47318b().m47321d("topicBody");
            if (objM47321d2 != null) {
                this.f53955n = (TopicBody) objM47321d2;
                C12265d.m47318b().m47320c("topicBody");
            }
            this.f53896Q.setOrders(this.f53946k.getInt("orderType"));
            m59502Td();
        } else if (i11 == 3) {
            this.f53875G = this.f53946k.getInt("record");
            this.f53932e1 = this.f53946k.getInt("allCount");
            this.f53880I1 = this.f53946k.getLong("root_id");
            m59412id();
        } else {
            if (this.f53955n == null && (objM47321d = C12265d.m47318b().m47321d("topicBody")) != null) {
                this.f53955n = (TopicBody) objM47321d;
                C12265d.m47318b().m47320c("topicBody");
            }
            m59555rc(this.f53955n, 1);
            m59524dd();
        }
        if (this.f53889N == C10883e.f36890x0 || ((topicBody = this.f53955n) != null && topicBody.getShowReplyPart() == 0)) {
            this.f53959o1.setVisibility(8);
        }
    }

    /* renamed from: ce */
    public final void m59522ce() {
        if (this.f53978y == null) {
            return;
        }
        C15354b c15354b = new C15354b();
        Collections.sort(this.f53938h1, c15354b);
        Collections.sort(this.f53978y, c15354b);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0172  */
    /* renamed from: dd */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m59524dd() {
        int i11;
        Group group = this.f53949l;
        if (group == null || group.getId() == null || this.f53949l.getId().equals("0")) {
            return;
        }
        Topic topic = this.f53952m;
        TopicReplyCache topicReplyCacheM54377m = topic != null ? this.f53906V.m54377m(String.valueOf(topic.getId())) : null;
        if (topicReplyCacheM54377m == null) {
            C6784m.m24772h(this.f53921a0, getString(C8207R.string.topiclist_code_Comments));
            C6784m.m24778n(this.f53918Z, 8);
            C6784m.m24777m(this.f53918Z, "");
            return;
        }
        if (topicReplyCacheM54377m.getTopicId() == this.f53952m.getId() && topicReplyCacheM54377m.getParentId() > 0) {
            TopicReply topicReply = new TopicReply();
            this.f53883K = topicReply;
            topicReply.setId(topicReplyCacheM54377m.getParentId());
            this.f53883K.setCreater_name(topicReplyCacheM54377m.getParentName());
        }
        String content = topicReplyCacheM54377m.getContent();
        if (this.f53883K == null) {
            if (C26117w.m106865q(content)) {
                C6784m.m24772h(this.f53921a0, getString(C8207R.string.topiclist_code_Comments));
            } else {
                C6784m.m24772h(this.f53921a0, SmileUtils.getSmiledText(getActivity(), content, 0));
            }
        } else if (C26117w.m106865q(content)) {
            C6784m.m24772h(this.f53921a0, getString(C8207R.string.topiclist_code_Reply) + this.f53883K.getCreater_name());
        } else {
            C6784m.m24772h(this.f53921a0, SmileUtils.getSmiledText(getActivity(), content, 0));
        }
        String images = topicReplyCacheM54377m.getImages();
        if (!C26117w.m106865q(images)) {
            try {
                ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(images, new C15379j0().m2969g());
                if (arrayList == null || arrayList.isEmpty()) {
                    i11 = 0;
                } else {
                    Iterator it = arrayList.iterator();
                    i11 = 0;
                    while (it.hasNext()) {
                        try {
                            if (((AlbumItem) it.next()) != null) {
                                i11++;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            e.printStackTrace();
                            try {
                                List list = (List) C41243d.m166798a().m107936s(images, new C15382k0().m2969g());
                                if (list != null && !list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (!C26117w.m106865q((String) it2.next())) {
                                            i11++;
                                        }
                                    }
                                }
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                            if (i11 > 0) {
                            }
                        }
                    }
                }
            } catch (Exception e13) {
                e = e13;
                i11 = 0;
            }
        }
        if (i11 > 0) {
            C6784m.m24778n(this.f53918Z, 8);
            C6784m.m24777m(this.f53918Z, "");
            return;
        }
        C6784m.m24778n(this.f53918Z, 0);
        C6784m.m24777m(this.f53918Z, "" + i11);
    }

    /* renamed from: de */
    public final void m59525de(List<TopicReply> replies) {
        if (replies == null || replies.isEmpty()) {
            return;
        }
        Collections.sort(replies, new C15391n0());
    }

    /* renamed from: ec */
    public void m59526ec(TopicReply reply) {
        try {
            this.f53943j.destroyLoader(6);
            C6784m.m24778n(this.f53869D, 0);
            String strM87167n1 = C21883s.m87167n1(this.f53955n.getId(), reply.getId(), AccountManager.m97946E().m97969F().getUid(), this.f53949l.getBbsid());
            Bundle bundle = new Bundle();
            bundle.putString("url", strM87167n1);
            this.f53943j.initLoader(6, bundle, new C15368f1(reply));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ee */
    public final void m59527ee() {
        ViewTopicReplyListFooter viewTopicReplyListFooter = this.f53976x;
        if (viewTopicReplyListFooter != null) {
            viewTopicReplyListFooter.setLoadMoreEnable(true);
            this.f53976x.m61081h();
        }
        ViewTopicBody viewTopicBody = this.f53873F;
        if (viewTopicBody != null) {
            viewTopicBody.setReplyOrderEnable(true);
        }
    }

    /* renamed from: fd */
    public void m59528fd(String kw2) {
        this.f53960p = kw2;
        this.f53882J1 = "";
        this.f53884K1 = "";
        C15885i3 c15885i3 = this.f53862A;
        if (c15885i3 != null) {
            c15885i3.m61318J(kw2);
        }
        this.f53978y.clear();
        C6784m.m24778n(this.f53869D, 0);
        m59527ee();
    }

    /* renamed from: fe */
    public final void m59529fe() {
        if (this.f53945j2) {
            C6518a.m23606k(this.f53940i, "正在置顶中...").m23623s();
            return;
        }
        this.f53945j2 = true;
        this.f53943j.destroyLoader(7);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m87088hc(this.f53955n.getUuid(), this.f53955n.getId()));
        this.f53943j.initLoader(7, bundle, new C15386l1(this, null));
    }

    /* renamed from: gd */
    public final void m59531gd() {
        Topic topic;
        if (this.f53889N == 14 && TextUtils.isEmpty(this.f53960p)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("lastValue", this.f53882J1);
        String str = this.f53884K1;
        if (str == null) {
            str = "";
        }
        map.put("lastAuxValue", str);
        if (ClassCastScreenManager.m101093h().m101129m() == 1 && m59486Lc(this.f53949l)) {
            map.put(C21091c.f77346c, "0");
        } else {
            map.put(C21091c.f77346c, this.f53896Q.getOrders() + "");
        }
        if (!C26117w.m106867s(this.f53960p)) {
            map.put("kw", this.f53960p);
        }
        Group group = this.f53949l;
        if (group != null && group.getGroupAuth() != null && this.f53949l.getGroupAuth().getShowReplyByClass() == 1 && (topic = this.f53952m) != null && TextUtils.equals(topic.getTags(), C14531c.a.f50189c) && this.f53979y1 != null) {
            map.put("tag", "" + C14531c.m56031d(this.f53979y1));
        }
        LiveData<TDataList<TopicReply>> liveData = this.f53886L1;
        if (liveData != null) {
            liveData.removeObservers(this);
        }
        LiveData<TDataList<TopicReply>> liveDataM61639J = this.f53888M1.m61639J(this.f53952m, 1080, map, this.f53949l.getBbsid());
        this.f53886L1 = liveDataM61639J;
        liveDataM61639J.observe(this, new C15362d1());
    }

    /* renamed from: hc */
    public final void m59533hc(TopicReply reply, TopicReply parentReply, int position) {
        this.f53904U = reply;
        this.f53883K = parentReply;
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data == null || img_data.size() <= 0) {
            m59472Cc(0, false, position);
        } else {
            m59472Cc(0, false, position);
        }
    }

    /* renamed from: ie */
    public final Resource m59534ie(Group group, TopicBody topicBody) {
        ResTopic resTopic = new ResTopic();
        resTopic.setCircleId(group.getId());
        resTopic.setBbsid(group.getBbsid());
        resTopic.setCircleName(group.getName());
        resTopic.setId(topicBody.getId() + "");
        resTopic.setUuid(topicBody.getUuid());
        List<TopicImage> img_data = topicBody.getImg_data();
        ArrayList arrayList = new ArrayList();
        if (img_data != null) {
            Iterator<TopicImage> it = img_data.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getLitimg());
            }
        }
        if (arrayList.isEmpty() || arrayList.size() <= 5) {
            resTopic.setImgs(arrayList);
        } else {
            resTopic.setImgs(arrayList.subList(0, 5));
        }
        String title = topicBody.getTitle();
        if (C26117w.m106865q(title)) {
            title = ForwardHeader.m51625Q(topicBody.getText_content());
        }
        if (C26117w.m106865q(title)) {
            title = "未命名话题";
        }
        resTopic.setTitle(title);
        resTopic.setShareUrl(topicBody.getShareUrl());
        resTopic.setCreaterId(topicBody.getCreaterId() + "");
        resTopic.setCreaterName(topicBody.getCreaterName());
        Resource resource = new Resource();
        resource.setKey(topicBody.getId() + "");
        resource.setCataid("100000020");
        resource.setContent(C41243d.m166798a().m107913D(resTopic));
        return resource;
    }

    /* renamed from: jc */
    public final void m59535jc() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C("确认结束此活动？").m24867L(C8207R.string.end_mission, new DialogInterfaceOnClickListenerC15413v0()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: jd */
    public final void m59536jd() {
        this.f53943j.destroyLoader(1);
        String strM86608Ac = C26117w.m106867s(this.f53870D1) ? C21883s.m86608Ac(String.valueOf(this.f53952m.getId()), this.f53952m.getUuid(), AccountManager.m97946E().m97969F().getPuid(), 1080, this.f53949l.getBbsid()) : C21883s.m87358zc(AccountManager.m97946E().m97969F().getPuid(), 1080, this.f53870D1, this.f53949l.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86608Ac);
        C6784m.m24778n(this.f53871E, 8);
        C15381k c15381k = null;
        C6784m.m24775k(this.f53871E, null);
        if (!this.f53950l1) {
            C6784m.m24778n(this.f53866C, 0);
        }
        this.f53943j.initLoader(1, bundle, new C15395o1(this, c15381k));
    }

    /* renamed from: kd */
    public final void m59538kd(boolean refresh) {
        if (this.f53889N != 3) {
            if (refresh) {
                this.f53978y.clear();
                this.f53882J1 = "";
                this.f53884K1 = "";
            }
            m59531gd();
            return;
        }
        if (this.f53875G != 1 && this.f53932e1 > 5) {
            this.f53873F.setLoadAllVisibility(0);
        }
        if (!this.f53890N1) {
            if (TextUtils.isEmpty(this.f53882J1)) {
                if (this.f53880I1 == -1) {
                    this.f53882J1 = String.valueOf((this.f53877H - 1) + "");
                } else {
                    this.f53882J1 = String.valueOf((this.f53880I1 - 1) + "");
                }
            }
            if (this.f53932e1 <= 5) {
                this.f53882J1 = "";
            }
        }
        m59531gd();
    }

    /* renamed from: ke */
    public final void m59539ke() {
        if (this.f53948k2) {
            C6518a.m23606k(this.f53940i, "正在取消置顶中...").m23623s();
            return;
        }
        this.f53948k2 = true;
        this.f53943j.destroyLoader(8);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86713Hc(this.f53955n.getUuid(), this.f53955n.getId()));
        this.f53943j.initLoader(8, bundle, new C15404r1(this, null));
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: l7 */
    public void mo56373l7(int visible) {
        C6784m.m24778n(this.f53897Q1, visible);
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: l9 */
    public void mo29604l9() {
        if (C26119y.m106919e0(this.f53940i)) {
            return;
        }
        this.f53958o.postDelayed(new RunnableC15419y0(), 150L);
    }

    /* renamed from: lc */
    public final int m59540lc() {
        if (this.f53862A == null) {
            return -1;
        }
        for (int i11 = 0; i11 < this.f53862A.getCount(); i11++) {
            Object item = this.f53862A.getItem(i11);
            if (item != null && (item instanceof TopicReply)) {
                TopicReply topicReply = (TopicReply) item;
                if (topicReply.getId() != this.f53877H) {
                    List<TopicReply> second_data = topicReply.getSecond_data();
                    for (int i12 = 0; second_data != null && i12 < second_data.size(); i12++) {
                        TopicReply topicReply2 = second_data.get(i12);
                        if (topicReply2 == null || topicReply2.getId() != this.f53877H) {
                        }
                    }
                }
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: ld */
    public void m59541ld() {
        if (!C26117w.m106867s(this.f53960p)) {
            m59538kd(false);
            return;
        }
        this.f53943j.destroyLoader(15);
        String strM86698Gc = C21883s.m86698Gc(this.f53952m.getUuid(), AccountManager.m97946E().m97969F().getPuid(), 1080, this.f53896Q.getOrders(), C14531c.m56036i(this.f53979y1, 2), this.f53949l.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86698Gc);
        Iterator<TopicReply> it = this.f53938h1.iterator();
        while (it.hasNext()) {
            this.f53978y.remove(it.next());
        }
        this.f53943j.initLoader(15, bundle, new C15401q1(this, null));
    }

    /* renamed from: me */
    public final void m59545me(boolean isEnd) {
        Topic topic;
        if (this.f53949l == null || (topic = this.f53952m) == null || topic.getQuoteInfo() == null) {
            return;
        }
        if (this.f53952m.getQuoteInfo().getDeadline() > 1) {
            HashMap map = new HashMap();
            map.put("bbsid", this.f53949l.getBbsid());
            long jCurrentTimeMillis = isEnd ? System.currentTimeMillis() : 1L;
            map.put("deadline", Long.valueOf(jCurrentTimeMillis));
            this.f53888M1.m61646Q(this.f53952m.getUuid(), map, this.f53949l.getBbsid()).observe(this, new C15417x0(jCurrentTimeMillis));
        }
    }

    /* renamed from: nd */
    public final void m59547nd() {
        this.f53943j.destroyLoader(11);
        C6784m.m24778n(this.f53871E, 8);
        C6784m.m24774j(this.f53871E, null);
        C6784m.m24778n(this.f53866C, 0);
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86683Fc(AccountManager.m97946E().m97969F().getUid(), this.f53949l.getId(), this.f53952m.getId(), this.f53949l.getBbsid()));
        this.f53943j.initLoader(11, bundle, new C15407s1(this, null));
    }

    /* renamed from: ne */
    public final void m59548ne(int position) {
        TopicReply topicReply = (TopicReply) this.f53862A.getItem(position);
        List<TopicReply> second_data = topicReply.getSecond_data();
        if (topicReply.getId() == this.f53877H || second_data == null || second_data.size() <= 5) {
            return;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= second_data.size()) {
                i11 = -1;
                break;
            } else if (second_data.get(i11).getId() == this.f53877H) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 5) {
            topicReply.setExpend(true);
        }
    }

    /* renamed from: oc */
    public Intent m59549oc() {
        return this.f53965r1;
    }

    /* renamed from: od */
    public final void m59550od(int position) {
        TopicReply topicReply = (TopicReply) this.f53862A.getItem(position);
        List<TopicReply> second_data = topicReply.getSecond_data();
        if (topicReply.getId() == this.f53877H || second_data == null || this.f53977x1) {
            return;
        }
        if (!topicReply.isExpend() && second_data.size() > 5) {
            second_data = second_data.subList(0, 5);
        }
        int height = (int) ((C6515e.m23596a(this.f53940i).getHeight() - C6515e.m23599d(this.f53940i)) - C6514d.m23592a(this.f53940i, 92.0f));
        int iM23592a = (int) C6514d.m23592a(this.f53940i, 55.0f);
        C41636c c41636c = this.f53864B;
        View view = c41636c.getView(position + c41636c.m168607b(), null, this.f53974w);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C8207R.id.rlReply);
        viewGroup.measure(0, 0);
        int measuredHeight = iM23592a + viewGroup.getMeasuredHeight();
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(C8207R.id.llSubReplies);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (C6515e.m23596a(this.f53940i).getWidth() - C6514d.m23592a(this.f53940i, 80.0f)), Integer.MIN_VALUE);
        for (int i11 = 0; i11 < second_data.size(); i11++) {
            if (second_data.get(i11).getId() == this.f53877H) {
                int i12 = measuredHeight - (height / 2);
                if (i12 <= height) {
                    this.f53974w.scrollListBy(i12);
                    return;
                }
                int i13 = i12 / height;
                int i14 = i13 + 1;
                for (int i15 = 0; i15 < i14; i15++) {
                    if (i15 == i13) {
                        this.f53974w.scrollListBy(i12);
                    } else {
                        this.f53974w.scrollListBy(height);
                        i12 -= height;
                    }
                }
                return;
            }
            View childAt = viewGroup2.getChildAt(i11);
            childAt.measure(iMakeMeasureSpec, 0);
            measuredHeight += childAt.getMeasuredHeight();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        Bundle extras;
        TopicBody topicBody;
        Topic topic;
        super.onActivityResult(requestCode, resultCode, data);
        if (isAdded()) {
            if (requestCode == 65281) {
                C15885i3 c15885i3 = this.f53862A;
                if (c15885i3 != null) {
                    c15885i3.m61328T(false);
                }
                m59479Hc();
                return;
            }
            if (requestCode == 65298) {
                if (resultCode != -1 || data == null || (topic = (Topic) data.getParcelableExtra("topic")) == null) {
                    return;
                }
                this.f53952m = topic;
                this.f53955n = topic.getTopicBody();
                ViewTopicBody viewTopicBody = this.f53873F;
                if (viewTopicBody != null) {
                    viewTopicBody.m61031S(this.f53952m, this.f53960p, this.f53949l, this.f53894P0, this.f53934f1, this.f53919Z0, this.f53941i1, this.f53889N);
                }
                m59497Qd();
                this.f53900S = true;
                this.f53981z1 = true;
                C14108f0.m54197h().m54208H(this.f53952m);
                EventBus.getDefault().post(new C15935u2(this.f53952m, true));
                return;
            }
            if (requestCode != 65285) {
                if (requestCode == 65446 && resultCode == -1) {
                    m59479Hc();
                    this.f53873F.m61023J();
                    return;
                }
                if (requestCode == 65447 && resultCode == -1) {
                    if (data == null || (extras = data.getExtras()) == null) {
                        return;
                    }
                    extras.getInt("isNeedFush");
                    Topic topic2 = (Topic) extras.getParcelable("needFulsh");
                    ArrayList parcelableArrayList = extras.getParcelableArrayList("folderList");
                    if (parcelableArrayList != null && parcelableArrayList.size() != this.f53922a1.size()) {
                        this.f53922a1.clear();
                        this.f53922a1.addAll(parcelableArrayList);
                        this.f53928c1 = true;
                    }
                    if (topic2 != null) {
                        this.f53930d1.add(topic2);
                        return;
                    }
                    return;
                }
                if (requestCode != 65448 || resultCode != -1) {
                    if (requestCode == 65449) {
                        m59558td();
                        return;
                    } else {
                        if (requestCode == 123123 && resultCode == -1) {
                            m59538kd(true);
                            return;
                        }
                        return;
                    }
                }
                if (data == null || (bundleExtra = data.getBundleExtra("args")) == null) {
                    return;
                }
                boolean z11 = bundleExtra.getBoolean("isDeleteTopicOnSearch");
                boolean z12 = bundleExtra.getBoolean("isUpdate");
                Object objM47321d = C12265d.m47318b().m47321d("topic");
                Topic topic3 = objM47321d != null ? (Topic) objM47321d : null;
                if (z11) {
                    this.f53893P = z11;
                    this.f53940i.onBackPressed();
                }
                if (topic3 == null || !z12) {
                    return;
                }
                this.f53952m = topic3;
                this.f53955n = topic3.getTopicBody();
                ViewTopicBody viewTopicBody2 = this.f53873F;
                if (viewTopicBody2 != null) {
                    viewTopicBody2.m61031S(this.f53952m, this.f53960p, this.f53949l, this.f53894P0, this.f53934f1, this.f53919Z0, this.f53941i1, this.f53889N);
                    return;
                }
                return;
            }
            if (resultCode != -1 || data == null) {
                this.f53904U = null;
                this.f53883K = null;
            } else {
                TopicReply topicReply = (TopicReply) data.getParcelableExtra("reply");
                if (topicReply == null) {
                    return;
                }
                if (this.f53904U == null) {
                    for (int i11 = 0; i11 < this.f53978y.size(); i11++) {
                        TopicReply topicReply2 = this.f53978y.get(i11);
                        if (topicReply2.getId() == topicReply.getId()) {
                            topicReply2.setContent(topicReply.getContent());
                            topicReply2.setContent(topicReply.getContentTag());
                            return;
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(topicReply);
                m59515ac(arrayList);
                TopicReply topicReply3 = this.f53904U;
                if (topicReply3 == null) {
                    this.f53961p1 = -1;
                    TopicReply topicReply4 = this.f53883K;
                    if (topicReply4 == null) {
                        if (ClassCastScreenManager.m101093h().m101129m() != 1) {
                            if (this.f53896Q.getOrders() != 0) {
                                this.f53978y.add(0, topicReply);
                                this.f53961p1 = 1;
                            } else if (!this.f53976x.m61079f()) {
                                this.f53978y.add(topicReply);
                                this.f53961p1 = this.f53978y.size() - 1;
                            }
                        }
                    } else if (topicReply4.getTop() == 1) {
                        m59523dc(topicReply, this.f53938h1);
                    } else {
                        m59523dc(topicReply, this.f53978y);
                    }
                    if (this.f53883K == null && (topicBody = this.f53955n) != null) {
                        topicBody.setReply_count(topicBody.getReply_count() + 1);
                        this.f53955n.addS_replycount(1);
                        this.f53952m.setReply_count(this.f53955n.getReply_count());
                        this.f53952m.setS_replycount(this.f53955n.getS_replycount());
                        this.f53873F.m61043e0(this.f53955n.getS_replyCount2());
                    }
                    m59479Hc();
                    boolean zM59501Tc = m59501Tc();
                    if (this.f53961p1 != -1 && zM59501Tc) {
                        this.f53958o.postDelayed(new RunnableC15373h0(), 200L);
                    }
                    this.f53883K = null;
                    if (this.f53978y.size() == 0) {
                        this.f53976x.m61082i("");
                    }
                    m59497Qd();
                } else {
                    topicReply3.setContent(topicReply.getContent());
                    this.f53904U.setImg_data(topicReply.getImg_data());
                    this.f53904U.setUpdateText(topicReply.getUpdateText());
                    this.f53904U.setAtTo(topicReply.getAtTo());
                    if (topicReply.getAttachment() != null && topicReply.getAttachment().size() > 0) {
                        this.f53904U.setAttachment(topicReply.getAttachment());
                    }
                    m59479Hc();
                    this.f53904U = null;
                    this.f53883K = null;
                }
                m59407hd();
                EventBus.getDefault().post(new C15935u2(this.f53952m, true));
            }
            C14108f0.m54197h().m54208H(this.f53952m);
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        TopicReplyEditorFragment topicReplyEditorFragment = this.f53892O1;
        if (topicReplyEditorFragment == null || !topicReplyEditorFragment.isAdded()) {
            return true;
        }
        return this.f53892O1.onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        if (this.f53955n != null) {
            int iM59478Gc = m59478Gc();
            if (iM59478Gc != -1) {
                ClassCastScreenManager.m101093h().m101141y(2, C21883s.m86739J8(((TopicReply) this.f53862A.getItem(iM59478Gc)).getUuid()));
            }
            ClassCastScreenManager.m101093h().m101113R(this.f53955n.getUuid(), this.f53955n.getId(), 0);
        }
        HandlerC15389m1 handlerC15389m1 = this.f53874F1;
        if (handlerC15389m1 != null) {
            handlerC15389m1.stop();
        }
        super.onDestroy();
        C16694s1 c16694s1 = this.f53941i1;
        if (c16694s1 != null) {
            c16694s1.m64790p();
        }
        NetWorkChangeReceiver netWorkChangeReceiver = this.f53971u1;
        if (netWorkChangeReceiver != null) {
            this.f53940i.unregisterReceiver(netWorkChangeReceiver);
        }
    }

    /* renamed from: pc */
    public Intent m59551pc() {
        Intent intent = new Intent();
        intent.putExtra("canRefresh", this.f53981z1);
        return intent;
    }

    /* renamed from: pd */
    public final void m59552pd(final TopicReply reply, int postion) {
        C16018y c16018y = new C16018y();
        c16018y.m62027k(new C15399q(reply));
        ScoreItem score = reply.getScore();
        if (score == null) {
            c16018y.m62023g(this.f53940i, this.f53966s, reply.getId() + "", AccountManager.m97946E().m97969F().getPuid(), 2, -1.0d, this.f53949l.getBbsid(), m59486Lc(this.f53949l));
            return;
        }
        double my_score = score.getMy_score();
        ScoreItem.ScoreRange scoreRange = score.getScoreRange();
        if (scoreRange != null) {
            c16018y.m62022f(this.f53940i, this.f53966s, reply.getId() + "", AccountManager.m97946E().m97969F().getPuid(), 2, my_score, scoreRange.getMaxscore(), scoreRange.getMinscore(), this.f53949l.getBbsid(), m59486Lc(this.f53949l));
            return;
        }
        c16018y.m62023g(this.f53940i, this.f53966s, reply.getId() + "", AccountManager.m97946E().m97969F().getPuid(), 2, my_score, this.f53949l.getBbsid(), m59486Lc(this.f53949l));
    }

    /* renamed from: qc */
    public ArrayList<TopicFolder> m59553qc() {
        return this.f53922a1;
    }

    /* renamed from: qd */
    public final void m59554qd() {
        C16018y c16018y = new C16018y();
        c16018y.m62027k(new C15358c0());
        ScoreItem score = this.f53952m.getScore();
        if (score == null) {
            c16018y.m62023g(this.f53940i, this.f53966s, this.f53952m.getId() + "", AccountManager.m97946E().m97969F().getPuid(), 1, -1.0d, this.f53949l.getBbsid(), m59486Lc(this.f53949l));
            return;
        }
        ScoreItem.ScoreRange scoreRange = score.getScoreRange();
        double my_score = this.f53952m.getScore().getMy_score();
        if (scoreRange != null) {
            c16018y.m62022f(this.f53940i, this.f53966s, this.f53952m.getId() + "", AccountManager.m97946E().m97969F().getPuid(), 1, my_score, scoreRange.getMaxscore(), scoreRange.getMinscore(), this.f53949l.getBbsid(), m59486Lc(this.f53949l));
            return;
        }
        c16018y.m62023g(this.f53940i, this.f53966s, this.f53952m.getId() + "", AccountManager.m97946E().m97969F().getPuid(), 1, my_score, this.f53949l.getBbsid(), m59486Lc(this.f53949l));
    }

    /* renamed from: rd */
    public final void m59556rd(Topic topic) {
        Intent intent = new Intent(getActivity(), (Class<?>) TopicFolderListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("folder", this.f53922a1);
        bundle.putParcelable("topic", topic);
        bundle.putParcelable("group", this.f53949l);
        bundle.putParcelable("mfolder", this.f53919Z0);
        bundle.putParcelable("courseGroupClassInfo", this.f53979y1);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65447);
    }

    /* renamed from: tc */
    public ArrayList<Topic> m59557tc() {
        return this.f53930d1;
    }

    /* renamed from: td */
    public final void m59558td() {
        TopicBody topicBody = this.f53955n;
        if (topicBody == null) {
            return;
        }
        String strM87295v9 = C21883s.m87295v9(topicBody.getId());
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        if (this.f53933e2 && classCastScreenManagerM101093h.m101129m() == 1) {
            classCastScreenManagerM101093h.m101141y(2, strM87295v9);
            this.f53933e2 = false;
        }
    }

    /* renamed from: ud */
    public final void m59559ud(boolean isOnScreen) {
        TopicBody topicBody = this.f53955n;
        if (topicBody == null) {
            return;
        }
        ClassCastScreenManager.m101093h().m101106K(C21883s.m87295v9(topicBody.getId()), 2);
        this.f53933e2 = true;
        m59473Cd();
    }

    /* renamed from: vc */
    public Intent m59560vc() {
        return this.f53967s1;
    }

    /* renamed from: wc */
    public Topic m59561wc() {
        return this.f53952m;
    }

    /* renamed from: Ad */
    public static final void m59307Ad(Context context, String groupId, String groupBBSId, String groupName, long topicId, String activeId, String uuid) {
        Intent intentM59306Ac = m59306Ac(context, groupId, groupBBSId, groupName, topicId, activeId, uuid);
        if (!Activity.class.isInstance(context)) {
            intentM59306Ac.addFlags(268435456);
        }
        context.startActivity(intentM59306Ac);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Dd */
    public void m59317Dd() {
        List<String> listM59440sc = m59440sc();
        C2978c c2978c = new C2978c();
        c2978c.m4397b(getContext(), listM59440sc);
        c2978c.m4397b(getContext(), listM59440sc);
        ViewTopicBody viewTopicBody = this.f53873F;
        if (viewTopicBody != null && viewTopicBody.getMenuView() != null) {
            c2978c.m4409n(this.f53873F.getMenuView(), 8388693, (int) C6514d.m23592a(getContext(), 5.0f), (int) C6514d.m23592a(getContext(), 1.0f));
        }
        c2978c.m4405j(new C15361d0(c2978c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: id */
    public void m59412id() {
        m59399ed();
    }

    /* renamed from: zd */
    public static final void m59469zd(Context context, String groupId, String groupBBSId, String groupName, long topicId) {
        Intent intentM59463yc = m59463yc(context, groupId, groupBBSId, groupName, topicId);
        if (!Activity.class.isInstance(context)) {
            intentM59463yc.addFlags(268435456);
        }
        context.startActivity(intentM59463yc);
    }

    /* renamed from: Bc */
    public final void m59470Bc(String mActiveId) {
        C11603x.m44687f().m44692g(mActiveId).observe(this, new C15352a0());
    }

    /* renamed from: Bd */
    public void m59471Bd(String userId, String puid) {
        Intent intentM101055b = C24702w.m101055b(getContext(), puid, userId);
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getArguments().getParcelable("clazzData");
        if (chatCourseInfo != null) {
            intentM101055b.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM101055b.putExtra("clazzData", chatCourseInfo);
        }
        startActivityForResult(intentM101055b, 65281);
    }

    /* renamed from: Dc */
    public final void m59474Dc(Result data) throws Throwable {
        if (data.getStatus() == 1) {
            this.f53957n2 = 2;
            EventBus.getDefault().post(new C32548f(this.f53957n2));
            m59328Gd();
            m59545me(true);
            return;
        }
        C6518a.m23606k(getContext(), data.getMessage()).m23623s();
    }

    /* renamed from: Ec */
    public final void m59475Ec(Result data) throws Resources.NotFoundException {
        if (data.getStatus() == 1) {
            try {
                ArrayList<TopicClassItem> arrayList = (ArrayList) C41243d.m166798a().m107936s(new JSONObject(data.getRawData()).optJSONObject("data").optString("multiClassesActives"), new C15355b0().m2969g());
                this.f53917Y1 = arrayList;
                if (arrayList != null && arrayList.size() > 0) {
                    for (int i11 = 0; i11 < this.f53917Y1.size(); i11++) {
                        TopicClassItem topicClassItem = this.f53917Y1.get(i11);
                        if (topicClassItem != null) {
                            topicClassItem.setbName(topicClassItem.getClassName());
                            topicClassItem.setbId(i11);
                            if (C26117w.m106852d(this.f53865B1, String.valueOf(topicClassItem.getAid()))) {
                                this.f53923a2 = topicClassItem;
                                m59500Sd(topicClassItem.getClassName());
                            }
                        }
                    }
                    return;
                }
                return;
            } catch (JSONException e11) {
                throw new RuntimeException(e11);
            }
        }
        C6518a.m23606k(getContext(), data.getMessage()).m23623s();
    }

    /* renamed from: Ed */
    public final void m59476Ed(TopicReply reply) {
        String strM86844R;
        if (CommonUtils.isFastClick()) {
            return;
        }
        this.f53943j.destroyLoader(13);
        if (reply.getIsPraise() == 0) {
            strM86844R = C21883s.m86869Sa(AccountManager.m97946E().m97969F().getPuid(), reply.getUuid(), this.f53949l.getBbsid());
        } else {
            strM86844R = C21883s.m86844R(AccountManager.m97946E().m97969F().getPuid(), reply.getUuid(), this.f53949l.getBbsid());
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86844R);
        this.f53943j.initLoader(13, bundle, new C15383k1(reply));
    }

    /* renamed from: Fc */
    public final void m59477Fc(Result data) throws Throwable {
        if (data.getStatus() == 1) {
            this.f53957n2 = 1;
            EventBus.getDefault().post(new C32548f(this.f53957n2));
            m59328Gd();
            m59545me(false);
            return;
        }
        C6518a.m23606k(getContext(), data.getMessage()).m23623s();
    }

    /* renamed from: Id */
    public final void m59482Id(Resource resource) {
        C21593y.m85393s(getActivity(), resource, new C15415w0());
    }

    /* renamed from: Md */
    public final void m59489Md() {
        C11603x.m44687f().m44693h(this.f53865B1).observe(this, new C15406s0());
    }

    /* renamed from: Rd */
    public final void m59499Rd(int id2) throws Resources.NotFoundException {
        Drawable drawable = getResources().getDrawable(id2);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f53966s.setCompoundDrawables(null, null, drawable, null);
            this.f53966s.setCompoundDrawablePadding(20);
        }
    }

    /* renamed from: Tc */
    public boolean m59501Tc() {
        int height = ((WindowManager) getActivity().getSystemService("window")).getDefaultDisplay().getHeight();
        int height2 = this.f53959o1.getHeight();
        int[] contentHeightOnScreen = this.f53873F.getContentHeightOnScreen();
        if (contentHeightOnScreen[0] + contentHeightOnScreen[1] >= height - height2) {
            return false;
        }
        return true;
    }

    /* renamed from: Ud */
    public final void m59504Ud(String uuid, long topicId) {
        try {
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            try {
                this.f53872E1.setOnOptionListener(new C15360d(classCastScreenManagerM101093h, uuid, topicId));
                this.f53872E1.setOnWordCloudListener(new C15363e(classCastScreenManagerM101093h));
                if (classCastScreenManagerM101093h.m101129m() == 1) {
                    this.f53872E1.setShowWord(m59507Wc(this.f53949l));
                } else {
                    this.f53872E1.m101358w(false);
                }
                if (m59486Lc(this.f53949l) && this.f53949l.getGroupAuth() != null && this.f53949l.getGroupAuth().getAddMem() != 1 && !this.f53950l1 && !C40551a.m164958a(getContext())) {
                    m59472Cc(0, false, -1);
                }
                if (classCastScreenManagerM101093h.m101129m() == 1) {
                    C8162a.m31304d(getActivity(), this.f53931d2);
                }
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: dc */
    public final void m59523dc(TopicReply topicReply, List<TopicReply> topicReplies) {
        TopicReply next;
        for (TopicReply topicReply2 : topicReplies) {
            List<TopicReply> second_data = topicReply2.getSecond_data();
            if (topicReply2.getId() != this.f53883K.getId() && second_data != null) {
                Iterator<TopicReply> it = second_data.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next.getId() == this.f53883K.getId()) {
                        break;
                    }
                }
                next = topicReply2;
            } else {
                next = topicReply2;
            }
            if (next.getId() == this.f53883K.getId()) {
                if (!next.equals(topicReply2)) {
                    TopicReply topicReply3 = new TopicReply();
                    topicReply3.setReplyToUid(this.f53883K.getCreater_id());
                    topicReply3.setReplyToName(this.f53883K.getCreater_name());
                    topicReply3.setReplyToPuid(this.f53883K.getCreaterPuid());
                    topicReply.setReplyTo(topicReply3);
                }
                if (topicReply2.getSecond_data() == null) {
                    topicReply2.setSecond_data(new ArrayList());
                }
                topicReply2.getSecond_data().add(topicReply);
                topicReply2.setExpend(true);
                return;
            }
        }
    }

    /* renamed from: kc */
    public final void m59537kc() {
        C11603x.m44687f().m44688b(this.f53865B1).observe(this, new C15409t0());
    }

    /* renamed from: le */
    public final void m59542le(String count) {
        if (!C26117w.m106867s(count) && !count.equals("0")) {
            C6784m.m24777m(this.f53927c0, count);
            C6784m.m24778n(this.f53927c0, 0);
        } else {
            C6784m.m24778n(this.f53927c0, 8);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        super.mo29607m9();
        TopicReplyEditorFragment topicReplyEditorFragment = this.f53892O1;
        if (topicReplyEditorFragment != null && topicReplyEditorFragment.isAdded()) {
            this.f53892O1.m56329Aa();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f53940i = activity;
        this.f53943j = getLoaderManager();
        this.f53958o = new Handler();
        this.f53946k = getArguments();
        this.f53881J = (InputMethodManager) this.f53940i.getApplicationContext().getSystemService("input_method");
        this.f53898R = LayoutInflater.from(activity);
        C14133d0.m54344a().registerObserver(this.f53951l2);
        new BitmapFactory.Options().inPreferredConfig = Bitmap.Config.RGB_565;
        this.f53941i1 = new C16694s1(this.f53940i, this.f53944j1);
        this.f53888M1 = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        CurrentUserAuth currentUserAuthM66321e;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        if (this.f53946k == null) {
            C6518a.m23606k(this.f53940i, "获取话题正文失败").m23623s();
            this.f53940i.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        m59481Ic();
        if (this.f53952m == null) {
            C6518a.m23606k(this.f53940i, "获取话题正文失败").m23623s();
            this.f53940i.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        if (isAdded() && (currentUserAuthM66321e = C17116d.m66319d().m66321e()) != null && currentUserAuthM66321e.getRole() == 1) {
            this.f53947k1 = true;
        }
        this.f53914X1 = new C18585c(getActivity(), this.f53911W1);
        TopicReplyOrder topicReplyOrder = new TopicReplyOrder();
        this.f53896Q = topicReplyOrder;
        Topic topic = this.f53952m;
        if (topic != null) {
            topicReplyOrder.setId(topic.getId());
        }
        this.f53896Q.setType(0);
        if (this.f53877H > 0) {
            this.f53896Q.setOrders(this.f53887M);
        } else {
            this.f53896Q.setOrders(1);
        }
        this.f53906V = new C14140c0(this.f53940i);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topic_body, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        C14133d0.m54344a().unregisterObserver(this.f53951l2);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        EventBus.getDefault().unregister(this);
        this.f53941i1.m64791q();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m59524dd();
        EventBus.getDefault().register(this);
        if (C39327a.f143035m) {
            m59544md();
        }
        C16694s1 c16694s1 = this.f53941i1;
        if (c16694s1 != null) {
            c16694s1.m64792r();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) throws Throwable {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
        m59341Kc();
        m59521cd();
    }

    @Subscribe
    public void openRedPacket(C39511a event) {
        Context contextM160345a = event.m160345a();
        Activity activity = this.f53940i;
        if (contextM160345a == activity) {
            C10014f0.m38227f(activity, event.m160346b());
        }
    }

    /* renamed from: rc */
    public final void m59555rc(TopicBody mTopicBody, int type) throws Throwable {
        m59328Gd();
        m59415je(mTopicBody, this.f53952m);
        this.f53905U1 = C14108f0.m54198i(this.f53952m);
        m59518bd();
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        classCastScreenManagerM101093h.m101113R(mTopicBody.getUuid(), mTopicBody.getId(), 1);
        m59504Ud(mTopicBody.getUuid(), mTopicBody.getId());
        m59524dd();
        m59511Yb(this.f53952m);
        m59502Td();
        this.f53952m.setReadPersonCount(mTopicBody.getReadPersonCount());
        ViewTopicBody viewTopicBody = this.f53873F;
        if (viewTopicBody != null) {
            viewTopicBody.m61042d0(this.f53952m.getS_praiseCount2());
        }
        m59542le(this.f53952m.getS_praiseCount2());
        if (C39327a.f143035m) {
            m59544md();
        }
        EventBus.getDefault().post(new C15935u2(this.f53952m, false));
        int iM101129m = classCastScreenManagerM101093h.m101129m();
        if (m59520cc() && iM101129m == 1) {
            this.f53874F1.beginRunning();
            this.f53929c2 = true;
            this.f53974w.setCanRefresh(false);
            this.f53876G1 = false;
            this.f53974w.removeFooterView(this.f53976x);
        }
        if (type == 1 && this.f53950l1) {
            this.f53953m1 = true;
            if (this.f53956n1) {
                this.f53950l1 = false;
                this.f53953m1 = false;
                this.f53956n1 = false;
                this.f53974w.m107125i();
            }
        }
    }

    /* renamed from: xd */
    public void m59563xd(String data, boolean interrupted) {
        m59495Pd(((LiveParams) C41243d.m166798a().m107935r(data, LiveParams.class)).getPuid());
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: g */
    public void mo56372g(boolean state) {
    }

    @Subscribe
    public void openLive(C32580v event) {
    }

    /* renamed from: Xd */
    public final void m59510Xd() {
    }

    /* renamed from: md */
    public void m59544md() {
    }
}
