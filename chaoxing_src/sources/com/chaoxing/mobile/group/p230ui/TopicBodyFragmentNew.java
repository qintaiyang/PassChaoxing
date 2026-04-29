package com.chaoxing.mobile.group.p230ui;

import ae.C0133a;
import ai.C0154g;
import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.net.MailTo;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.webkit.WebSettingsCompat;
import ax.C2815a;
import bi.C2978c;
import bi.C2982g;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.NetworkUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.Audio;
import com.chaoxing.android.media.audioplayer.CxAudioPlayer;
import com.chaoxing.android.media.audioplayer.InterfaceC6376m;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.libhtmleditor.bean.OpenImage;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.libhtmleditor.manager.C7694k;
import com.chaoxing.libhtmleditor.p215ui.C7988k0;
import com.chaoxing.libhtmleditor.p215ui.C7997n0;
import com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.SelectPersonFragment;
import com.chaoxing.mobile.course.bean.DiscussionDetail;
import com.chaoxing.mobile.course.persistence.C11559b;
import com.chaoxing.mobile.course.persistence.C11603x;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.editor.bean.PlayVoiceAttachment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardHeader;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14131c0;
import com.chaoxing.mobile.group.C14133d0;
import com.chaoxing.mobile.group.C14173g;
import com.chaoxing.mobile.group.C16018y;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.InterfaceC14165e;
import com.chaoxing.mobile.group.InterfaceC16019z;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.ManagersBean;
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
import com.chaoxing.mobile.group.TopicLabelArray;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.TopicReplyCache;
import com.chaoxing.mobile.group.TopicReplyOrder;
import com.chaoxing.mobile.group.TopicTagsBodyInfo;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.IaskInfo;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.chaoxing.mobile.group.bean.TopicClassItem;
import com.chaoxing.mobile.group.bean.TopicRewardHeader;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.dao.C14140c0;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment;
import com.chaoxing.mobile.group.p230ui.TopicBodyFragmentNew;
import com.chaoxing.mobile.group.topic.C14531c;
import com.chaoxing.mobile.group.topic.TopicFolderListActivity;
import com.chaoxing.mobile.group.viewmodel.GroupModel;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.group.viewmodel.TopicRecycleViewModel;
import com.chaoxing.mobile.group.widget.C16007e;
import com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog;
import com.chaoxing.mobile.group.widget.TopLayoutManager;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.main.Model.CurrentUserAuth;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.bean.NoteHeadInfo;
import com.chaoxing.mobile.note.bean.NoteReplyMoreBean;
import com.chaoxing.mobile.note.manager.C17377s;
import com.chaoxing.mobile.note.p238ui.C18548p;
import com.chaoxing.mobile.note.p238ui.NoteBookSelectorActivity;
import com.chaoxing.mobile.note.util.C18585c;
import com.chaoxing.mobile.note.widget.NoteDetailHeaderView;
import com.chaoxing.mobile.note.widget.NoteDetailWebView;
import com.chaoxing.mobile.notify.NoticeReplyTopResult;
import com.chaoxing.mobile.player.attachment.C20402p;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.view.ScreenCastController;
import com.chaoxing.webkit.layer.AttDomHelper;
import com.chaoxing.webkit.layer.bean.AttDOMRect;
import com.chaoxing.webkit.layer.bean.AttDom;
import com.chaoxing.webkit.layer.data.VideoData;
import com.chaoxing.webkit.layer.video.C25087b;
import com.chaoxing.webkit.layer.view.AttDomView;
import com.chaoxing.webkit.layer.view.AttVideoDomView;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.google.gson.C26861d;
import com.google.gson.Gson;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import dk.C32627y;
import e20.InterfaceC32703g;
import eu.C32903a;
import fj.InterfaceC33090c;
import hk.C33668q;
import i20.InterfaceC33815h;
import ie.C33960f;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm.C35164d;
import kw.C37267a;
import md.AbstractC37734d;
import ml.C37777n;
import ne.C37911g;
import ne.C37923s;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p051bu.C3025h;
import p054c0.C3046g;
import p1017vh.C40747j;
import p1017vh.C40748k;
import p1017vh.C40750m;
import p1017vh.C40751n;
import p1017vh.C40753p;
import p1063wv.C41243d;
import p501d1.InterfaceC32369r;
import p509d9.InterfaceC32467c;
import p514df.C32548f;
import p571fa.HandlerC33023b;
import p584ft.C33147g;
import p664iw.C34976l;
import p664iw.C34979o;
import p740le.C37442g;
import p774n2.C37850f;
import p899qv.C39327a;
import p968ts.C40349c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p995up.C40551a;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicBodyFragmentNew extends BaseFragment2 implements InterfaceC32467c, InterfaceC0165e, InterfaceC8028x1, View.OnClickListener, C7694k.a, BaseReplyEditorFragment.InterfaceC14603t, NoteDetailWebView.InterfaceC18856b {

    /* renamed from: F2 */
    public static final int f54063F2 = 65285;

    /* renamed from: G2 */
    public static final int f54064G2 = 65281;

    /* renamed from: H2 */
    public static final int f54065H2 = 65282;

    /* renamed from: I2 */
    public static final int f54066I2 = 65447;

    /* renamed from: J2 */
    public static final int f54067J2 = 65448;

    /* renamed from: K2 */
    public static final int f54068K2 = 65449;

    /* renamed from: L2 */
    public static final int f54069L2 = 65446;

    /* renamed from: M2 */
    public static final int f54070M2 = 886;

    /* renamed from: N2 */
    public static final int f54071N2 = 65289;

    /* renamed from: O2 */
    public static final int f54072O2 = 36929;

    /* renamed from: P2 */
    public static final int f54073P2 = 123123;

    /* renamed from: Q2 */
    public static final int f54074Q2 = 13;

    /* renamed from: R2 */
    public static final int f54075R2 = 12;

    /* renamed from: S2 */
    public static final int f54076S2 = 10;

    /* renamed from: T2 */
    public static final int f54077T2 = 0;

    /* renamed from: U2 */
    public static final int f54078U2 = 1;

    /* renamed from: V2 */
    public static final int f54079V2 = 2;

    /* renamed from: W2 */
    public static final int f54080W2 = 3;

    /* renamed from: X2 */
    public static final int f54081X2 = 4;

    /* renamed from: Y2 */
    public static final int f54082Y2 = 5;

    /* renamed from: Z2 */
    public static final int f54083Z2 = 6;

    /* renamed from: a3 */
    public static final int f54084a3 = 7;

    /* renamed from: b3 */
    public static final int f54085b3 = 8;

    /* renamed from: c3 */
    public static final int f54086c3 = 9;

    /* renamed from: d3 */
    public static final int f54087d3 = 10;

    /* renamed from: e3 */
    public static final int f54088e3 = 11;

    /* renamed from: f3 */
    public static final int f54089f3 = 14;

    /* renamed from: g3 */
    public static boolean f54090g3 = false;

    /* renamed from: h3 */
    public static String f54091h3 = "排序";

    /* renamed from: i3 */
    public static String f54092i3 = "批量打分";

    /* renamed from: j3 */
    public static final String f54093j3 = "TopicBodyFragmentNew";

    /* renamed from: k3 */
    public static final int f54094k3 = 4072;

    /* renamed from: l3 */
    public static final int f54095l3 = 4073;

    /* renamed from: m3 */
    public static final int f54096m3 = 65286;

    /* renamed from: n3 */
    public static final int f54097n3 = 65287;

    /* renamed from: A */
    public TopicReplyAdapterNew f54098A;

    /* renamed from: A1 */
    public C17377s f54099A1;

    /* renamed from: A2 */
    public TopicReply f54100A2;

    /* renamed from: B */
    public NoteDetailWebView f54101B;

    /* renamed from: B1 */
    public CToolbar f54102B1;

    /* renamed from: B2 */
    public C21127j f54103B2;

    /* renamed from: C */
    public TopicDetailViewModel f54104C;

    /* renamed from: C0 */
    public LoaderManager f54105C0;

    /* renamed from: C1 */
    public ActionView f54106C1;

    /* renamed from: C2 */
    public int f54107C2;

    /* renamed from: D */
    public C7988k0 f54108D;

    /* renamed from: D1 */
    public ActionView f54109D1;

    /* renamed from: E1 */
    public ActionView f54112E1;

    /* renamed from: F */
    public View f54114F;

    /* renamed from: F1 */
    public AppCompatTextView f54115F1;

    /* renamed from: G */
    public Button f54116G;

    /* renamed from: G1 */
    public IaskInfo f54117G1;

    /* renamed from: H */
    public ImageView f54118H;

    /* renamed from: I */
    public Button f54120I;

    /* renamed from: I1 */
    public RelativeLayout f54121I1;

    /* renamed from: J */
    public TextView f54122J;

    /* renamed from: J1 */
    public Button f54123J1;

    /* renamed from: K */
    public Button f54124K;

    /* renamed from: K1 */
    public CircleImageView f54125K1;

    /* renamed from: L */
    public int f54126L;

    /* renamed from: L1 */
    public TextView f54127L1;

    /* renamed from: M */
    public boolean f54128M;

    /* renamed from: M1 */
    public TextView f54129M1;

    /* renamed from: N */
    public boolean f54130N;

    /* renamed from: N1 */
    public TextView f54131N1;

    /* renamed from: O */
    public boolean f54132O;

    /* renamed from: O1 */
    public TextView f54133O1;

    /* renamed from: P */
    public boolean f54134P;

    /* renamed from: P0 */
    public boolean f54135P0;

    /* renamed from: P1 */
    public RelativeLayout f54136P1;

    /* renamed from: Q1 */
    public String f54138Q1;

    /* renamed from: R */
    public TopicReply f54139R;

    /* renamed from: S */
    public TopicReply f54141S;

    /* renamed from: S1 */
    public int f54142S1;

    /* renamed from: T1 */
    public boolean f54144T1;

    /* renamed from: U1 */
    public String f54146U1;

    /* renamed from: V */
    public TextView f54147V;

    /* renamed from: V0 */
    public int f54148V0;

    /* renamed from: V1 */
    public long f54149V1;

    /* renamed from: W */
    public TextView f54150W;

    /* renamed from: W0 */
    public int f54151W0;

    /* renamed from: X */
    public C24207u f54153X;

    /* renamed from: X0 */
    public View f54154X0;

    /* renamed from: X1 */
    public C18585c f54155X1;

    /* renamed from: Y */
    public TopicFolder f54156Y;

    /* renamed from: Y0 */
    public Bundle f54157Y0;

    /* renamed from: Y1 */
    public ArrayList<TopicClassItem> f54158Y1;

    /* renamed from: Z0 */
    public PopupWindow f54160Z0;

    /* renamed from: Z1 */
    public CourseTopicListTitleBarDialog f54161Z1;

    /* renamed from: a1 */
    public View f54163a1;

    /* renamed from: a2 */
    public TopicClassItem f54164a2;

    /* renamed from: b0 */
    public TopicRewardHeader f54165b0;

    /* renamed from: b1 */
    public String f54166b1;

    /* renamed from: b2 */
    public boolean f54167b2;

    /* renamed from: c1 */
    public LoadMoreFooter f54169c1;

    /* renamed from: d1 */
    public PopupWindow f54171d1;

    /* renamed from: e1 */
    public ScreenCastController f54173e1;

    /* renamed from: e2 */
    public CourseGroupClassItem f54174e2;

    /* renamed from: f1 */
    public TopLayoutManager f54175f1;

    /* renamed from: f2 */
    public boolean f54176f2;

    /* renamed from: g2 */
    public long f54178g2;

    /* renamed from: i */
    public int f54181i;

    /* renamed from: i1 */
    public LiveData<TDataList<TopicReply>> f54182i1;

    /* renamed from: i2 */
    public int f54183i2;

    /* renamed from: j */
    public int f54184j;

    /* renamed from: j1 */
    public C7694k f54185j1;

    /* renamed from: j2 */
    public String f54186j2;

    /* renamed from: k1 */
    public TopicReplyEditorFragment f54188k1;

    /* renamed from: k2 */
    public String f54189k2;

    /* renamed from: l */
    public SmartRefreshLayout f54190l;

    /* renamed from: l1 */
    public View f54191l1;

    /* renamed from: m */
    public SwipeRecyclerView f54193m;

    /* renamed from: m1 */
    public View f54194m1;

    /* renamed from: n1 */
    public TextView f54197n1;

    /* renamed from: o1 */
    public int f54200o1;

    /* renamed from: o2 */
    public int f54201o2;

    /* renamed from: p */
    public Group f54202p;

    /* renamed from: p1 */
    public C18548p f54203p1;

    /* renamed from: p2 */
    public long f54204p2;

    /* renamed from: q */
    public Topic f54205q;

    /* renamed from: r */
    public Activity f54208r;

    /* renamed from: s2 */
    public TopicBody f54213s2;

    /* renamed from: t2 */
    public int f54216t2;

    /* renamed from: u1 */
    public GroupModel f54218u1;

    /* renamed from: v1 */
    public TopicRecycleViewModel f54221v1;

    /* renamed from: v2 */
    public AttDomHelper f54222v2;

    /* renamed from: w1 */
    public LiveData<TData<String>> f54224w1;

    /* renamed from: y */
    public C16694s1 f54229y;

    /* renamed from: y1 */
    public NoteDetailHeaderView f54230y1;

    /* renamed from: z1 */
    public NoteHeadInfo f54233z1;

    /* renamed from: k */
    public boolean f54187k = false;

    /* renamed from: n */
    public Intent f54196n = new Intent();

    /* renamed from: o */
    public Intent f54199o = new Intent();

    /* renamed from: s */
    public List<Parcelable> f54211s = new ArrayList();

    /* renamed from: t */
    public List<TopicReply> f54214t = new ArrayList();

    /* renamed from: u */
    public List<TopicReply> f54217u = new ArrayList();

    /* renamed from: v */
    public TopicReplyOrder f54220v = new TopicReplyOrder();

    /* renamed from: w */
    public ArrayList<Topic> f54223w = new ArrayList<>();

    /* renamed from: x */
    public ArrayList<TopicFolder> f54226x = new ArrayList<>();

    /* renamed from: z */
    public C15461j2 f54232z = new C15461j2();

    /* renamed from: E */
    public boolean f54111E = false;

    /* renamed from: Q */
    public boolean f54137Q = false;

    /* renamed from: T */
    public int f54143T = 1080;

    /* renamed from: U */
    public int f54145U = 1080;

    /* renamed from: Z */
    public Handler f54159Z = new HandlerC33023b(this);

    /* renamed from: a0 */
    public HandlerC15477n2 f54162a0 = new HandlerC15477n2(this, null);

    /* renamed from: c0 */
    public String f54168c0 = "";

    /* renamed from: g1 */
    public String f54177g1 = "";

    /* renamed from: h1 */
    public String f54179h1 = "";

    /* renamed from: q1 */
    public String f54206q1 = null;

    /* renamed from: r1 */
    public boolean f54209r1 = false;

    /* renamed from: s1 */
    public boolean f54212s1 = true;

    /* renamed from: t1 */
    public boolean f54215t1 = false;

    /* renamed from: x1 */
    public int f54227x1 = 0;

    /* renamed from: H1 */
    public String f54119H1 = "topic_reply";

    /* renamed from: R1 */
    public boolean f54140R1 = false;

    /* renamed from: W1 */
    public int f54152W1 = 0;

    /* renamed from: c2 */
    public long f54170c2 = 0;

    /* renamed from: d2 */
    public SwipeRecyclerView.InterfaceC32249g f54172d2 = new C15432c1();

    /* renamed from: h2 */
    public boolean f54180h2 = false;

    /* renamed from: l2 */
    public CToolbar.InterfaceC8173c f54192l2 = new C15512y1();

    /* renamed from: m2 */
    public boolean f54195m2 = false;

    /* renamed from: n2 */
    public boolean f54198n2 = false;

    /* renamed from: q2 */
    public DialogInterface.OnDismissListener f54207q2 = new DialogInterfaceOnDismissListenerC15450h();

    /* renamed from: r2 */
    public CourseTopicListTitleBarDialog.InterfaceC15974e<TopicClassItem> f54210r2 = new C15454i();

    /* renamed from: u2 */
    public C8162a.d f54219u2 = new C15495t();

    /* renamed from: w2 */
    public AttDomView.InterfaceC25090c f54225w2 = new C15463k0();

    /* renamed from: x2 */
    public AttVideoDomView.InterfaceC25094c f54228x2 = new C15467l0();

    /* renamed from: y2 */
    public final InterfaceC6376m f54231y2 = new C15471m0();

    /* renamed from: z2 */
    public final InterfaceC6418t f54234z2 = new C15475n0();

    /* renamed from: D2 */
    public boolean f54110D2 = false;

    /* renamed from: E2 */
    public DataLoader.OnCompleteListener f54113E2 = new C15441e2();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$a */
    public class C15422a implements Observer<Clazz> {
        public C15422a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Clazz clazz) {
            if (clazz != null) {
                TopicBodyFragmentNew.this.f54146U1 = clazz.f23564id;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$a0 */
    public class C15423a0 implements InterfaceC33090c {
        public C15423a0() {
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: a */
        public void mo29720a() {
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: b */
        public void mo29721b() {
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: c */
        public void mo29722c() {
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: d */
        public void mo29723d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$a1 */
    public class C15424a1 extends C16007e.e {
        public C15424a1() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_invert;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicBodyFragmentNew.this.m59666Oe(1);
            EventBus.getDefault().post(new C40751n());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$a2 */
    public class C15425a2 implements Observer<TData<String>> {
        public C15425a2() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() != 1) {
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, stringTData.getErrorMsg() + "").m23623s();
                return;
            }
            TopicBodyFragmentNew topicBodyFragmentNew = TopicBodyFragmentNew.this;
            if (topicBodyFragmentNew.m59917ud(topicBodyFragmentNew.f54202p)) {
                EventBus.getDefault().post(new C32548f(1));
            }
            C14108f0.m54197h().m54212g(TopicBodyFragmentNew.this.f54205q);
            EventBus.getDefault().post(new C32627y(TopicBodyFragmentNew.this.f54205q));
            EventBus.getDefault().post(new C40753p(C40753p.f148410i));
            EventBus.getDefault().post(new C40753p("topicCheckList"));
            C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, stringTData.getMsg() + "").m23623s();
            TopicBodyFragmentNew.this.f54208r.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$b */
    public class C15426b implements Observer<TDataList<TopicReply>> {
        public C15426b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataList<TopicReply> topicReplyTDataList) {
            if (topicReplyTDataList == null || topicReplyTDataList.getData() == null || topicReplyTDataList.getResult() != 1) {
                if (TopicBodyFragmentNew.this.f54154X0 != null) {
                    TopicBodyFragmentNew.this.f54154X0.setVisibility(8);
                }
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, (topicReplyTDataList == null || TextUtils.isEmpty(topicReplyTDataList.getErrorMsg())) ? "请求失败,稍后重试" : topicReplyTDataList.getErrorMsg()).m23623s();
                return;
            }
            List<TopicReply> list = topicReplyTDataList.getData().getList();
            TopicBodyFragmentNew.this.f54217u.clear();
            TopicBodyFragmentNew.this.f54217u.addAll(list);
            if (TopicBodyFragmentNew.this.f54217u == null || TopicBodyFragmentNew.this.f54217u.size() <= 0) {
                TopicBodyFragmentNew.this.f54227x1 = 0;
            } else {
                if (TopicBodyFragmentNew.this.f54098A != null) {
                    TopicBodyFragmentNew.this.f54098A.m60387j2(true);
                }
                TopicBodyFragmentNew topicBodyFragmentNew = TopicBodyFragmentNew.this;
                topicBodyFragmentNew.f54227x1 = topicBodyFragmentNew.f54217u.size();
            }
            TopicBodyFragmentNew topicBodyFragmentNew2 = TopicBodyFragmentNew.this;
            topicBodyFragmentNew2.m59764lc(topicBodyFragmentNew2.f54217u);
            TopicBodyFragmentNew.this.m59869Ud();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$b0 */
    public class C15427b0 implements C14173g.c {

        /* renamed from: a */
        public final /* synthetic */ Attachment f54240a;

        public C15427b0(final Attachment val$attachment) {
            this.f54240a = val$attachment;
        }

        @Override // com.chaoxing.mobile.group.C14173g.c
        /* renamed from: a */
        public void mo54633a(String menu) {
            TopicBodyFragmentNew.this.m59910sc(menu, this.f54240a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$b1 */
    public class C15428b1 extends C16007e.e {
        public C15428b1() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_parise;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicBodyFragmentNew.this.m59666Oe(2);
            EventBus.getDefault().post(new C40751n());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$b2 */
    public class DialogInterfaceOnClickListenerC15429b2 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f54243a;

        public DialogInterfaceOnClickListenerC15429b2(final CustomerDialog val$cd) {
            this.f54243a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f54243a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$c */
    public class C15430c implements Observer<TDataList<TopicReply>> {
        public C15430c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataList<TopicReply> topicReplyTDataList) {
            if (topicReplyTDataList.getResult() == 1 && topicReplyTDataList.getData() != null) {
                TList<TopicReply> data = topicReplyTDataList.getData();
                if (C26117w.m106867s(TopicBodyFragmentNew.this.f54177g1)) {
                    TopicBodyFragmentNew.this.f54214t.clear();
                }
                TopicBodyFragmentNew.this.f54177g1 = data.getLastValue();
                int lastPage = data.getLastPage();
                List<TopicReply> list = data.getList();
                if (!C26117w.m106867s(data.getLastAuxValue())) {
                    TopicBodyFragmentNew.this.f54179h1 = data.getLastAuxValue();
                }
                if (lastPage == 1) {
                    TopicBodyFragmentNew.this.f54193m.m131417o(false, false);
                    TopicBodyFragmentNew.this.f54169c1.mo31685g(false, false);
                } else {
                    TopicBodyFragmentNew.this.f54193m.m131417o(false, true);
                    TopicBodyFragmentNew.this.f54169c1.mo31685g(false, true);
                }
                if (TopicBodyFragmentNew.this.f54178g2 != 0) {
                    TopicBodyFragmentNew.this.f54098A.m60392o2(TopicBodyFragmentNew.this.f54178g2);
                }
                if (list != null) {
                    if (!list.isEmpty() && TopicBodyFragmentNew.this.f54098A != null) {
                        TopicBodyFragmentNew.this.f54098A.m60387j2(true);
                    }
                    for (int i11 = 0; i11 < TopicBodyFragmentNew.this.f54214t.size(); i11++) {
                        TopicReply topicReply = (TopicReply) TopicBodyFragmentNew.this.f54214t.get(i11);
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
                    TopicBodyFragmentNew.this.m59764lc(list);
                    if (list.size() > 0) {
                        TopicBodyFragmentNew.this.f54214t.addAll(data.getList());
                    }
                }
                if (TopicBodyFragmentNew.this.f54181i == 14 && TopicBodyFragmentNew.this.f54214t.isEmpty() && SystemClock.elapsedRealtime() - TopicBodyFragmentNew.this.f54149V1 > 3000) {
                    C6518a.m23606k(TopicBodyFragmentNew.this.getActivity(), TopicBodyFragmentNew.this.getString(C8207R.string.topicbody_notopicsearch_text)).m23618n(17, 0, 0).m23623s();
                    TopicBodyFragmentNew.this.f54149V1 = SystemClock.elapsedRealtime();
                }
                TopicBodyFragmentNew.this.m59758jf();
                if (!TopicBodyFragmentNew.this.f54167b2) {
                    TopicBodyFragmentNew.this.m59854Nc();
                    TopicBodyFragmentNew.this.f54162a0.loadComplete();
                    TopicBodyFragmentNew.this.notifyDataSetChanged();
                    TopicBodyFragmentNew.this.m59915te(false);
                } else {
                    TopicBodyFragmentNew.this.f54162a0.loadComplete();
                    int itemCount = TopicBodyFragmentNew.this.f54098A.getItemCount();
                    TopicBodyFragmentNew.this.m59915te(false);
                    int itemCount2 = TopicBodyFragmentNew.this.f54098A.getItemCount();
                    if (itemCount2 < itemCount && TopicBodyFragmentNew.this.f54098A != null) {
                        TopicBodyFragmentNew.this.f54098A.notifyItemRangeRemoved(itemCount2 - (TopicBodyFragmentNew.this.f54098A.m18596g0() + TopicBodyFragmentNew.this.f54098A.m18615q0()), itemCount - itemCount2);
                    }
                    TopicBodyFragmentNew.this.m59885ee();
                    TopicBodyFragmentNew.this.m59854Nc();
                }
                if (TopicBodyFragmentNew.this.f54212s1) {
                    TopicBodyFragmentNew.this.f54212s1 = false;
                    TopicBodyFragmentNew.this.m59835Ee();
                }
            } else if (TopicBodyFragmentNew.this.f54217u != null && TopicBodyFragmentNew.this.f54217u.size() > 0) {
                TopicBodyFragmentNew.this.m59915te(true);
            }
            TopicBodyFragmentNew.this.f54154X0.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$c0 */
    public class C15431c0 implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f54246a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$c0$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(TopicBodyFragmentNew.this.getContext(), message).m23623s();
            }
        }

        public C15431c0(final Attachment val$attachment) {
            this.f54246a = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(TopicBodyFragmentNew.this.getContext()).m39680s(TopicBodyFragmentNew.this.getContext(), this.f54246a, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$c1 */
    public class C15432c1 implements SwipeRecyclerView.InterfaceC32249g {
        public C15432c1() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            TopicBodyFragmentNew.this.f54169c1.mo31684f();
            TopicBodyFragmentNew.this.m59869Ud();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$c2 */
    public class DialogInterfaceOnClickListenerC15433c2 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f54250a;

        public DialogInterfaceOnClickListenerC15433c2(final Topic val$topic) {
            this.f54250a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicBodyFragmentNew.this.m59794re(this.f54250a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$d */
    public class C15434d implements Comparator<TopicReply> {
        public C15434d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TopicReply lhs, TopicReply rhs) {
            if (lhs.getTop() == rhs.getTop()) {
                if (TopicBodyFragmentNew.this.f54220v.getOrders() == 0) {
                    if (lhs.getCreate_time() >= rhs.getCreate_time()) {
                        return 1;
                    }
                    return -1;
                }
                if (TopicBodyFragmentNew.this.f54220v.getOrders() == 2) {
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
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$d0 */
    public class C15435d0 implements ValueCallback<String> {

        /* renamed from: a */
        public final /* synthetic */ ValueCallback f54253a;

        public C15435d0(final ValueCallback val$callback) {
            this.f54253a = val$callback;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String value) {
            TopicBodyFragmentNew.this.m59858Pc();
            ValueCallback valueCallback = this.f54253a;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(value);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$d1 */
    public class C15436d1 implements C21127j.b {
        public C15436d1() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            TopicBodyFragmentNew.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$d2 */
    public class C15437d2 implements Observer<TData<String>> {
        public C15437d2() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() != 1) {
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, stringTData.getErrorMsg() + "").m23623s();
                return;
            }
            TopicBodyFragmentNew topicBodyFragmentNew = TopicBodyFragmentNew.this;
            if (topicBodyFragmentNew.m59917ud(topicBodyFragmentNew.f54202p)) {
                EventBus.getDefault().post(new C32548f(1));
            }
            EventBus.getDefault().post(new C32627y(TopicBodyFragmentNew.this.f54205q));
            EventBus.getDefault().post(new C40753p("all"));
            EventBus.getDefault().post(new C40753p(C40753p.f148410i));
            EventBus.getDefault().post(new C40753p("recycle_recovery_list"));
            EventBus.getDefault().post(new C40753p("topicCheckList"));
            C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, stringTData.getMsg() + "").m23623s();
            TopicBodyFragmentNew.this.f54208r.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$e */
    public class RunnableC15438e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15438e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$e0 */
    public class C15439e0 extends C34979o {

        /* renamed from: d */
        public final /* synthetic */ boolean f54257d;

        public C15439e0(final boolean val$isLocal) {
            this.f54257d = val$isLocal;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (url.startsWith("www.")) {
                url = "http://" + url;
            }
            String scheme = Uri.parse(url).getScheme();
            if (url.startsWith("tel:")) {
                TopicBodyFragmentNew.this.m59895kf(url);
                return true;
            }
            if (url.startsWith(MailTo.MAILTO_SCHEME) || (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme) && !"ftp".equalsIgnoreCase(scheme))) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            C22799v0.m91519a(TopicBodyFragmentNew.this.f54208r, url);
            TopicBodyFragmentNew.this.m59839Gc(url);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            if (TopicBodyFragmentNew.this.f54230y1 != null) {
                TopicBodyFragmentNew.this.f54230y1.getPreloadWebView().m4664J(true);
            }
            if (!C26119y.m106919e0(TopicBodyFragmentNew.this.getContext())) {
                TopicBodyFragmentNew.this.f54215t1 = true;
                if (!NetworkUtils.isNetworkAvailable(TopicBodyFragmentNew.this.f54208r)) {
                    TopicBodyFragmentNew.this.f54154X0.setVisibility(8);
                    TopicBodyFragmentNew.this.m59865Se(null);
                } else {
                    if (!this.f54257d) {
                        TopicBodyFragmentNew.this.m59909rf();
                        return;
                    }
                    if (!TopicBodyFragmentNew.this.f54209r1) {
                        TopicBodyFragmentNew.this.f54154X0.setVisibility(0);
                    } else {
                        TopicBodyFragmentNew.this.f54154X0.getBackground().mutate().setAlpha(0);
                        TopicBodyFragmentNew.this.f54154X0.setVisibility(0);
                    }
                    TopicBodyFragmentNew.this.m59909rf();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$e1 */
    public class RunnableC15440e1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        public RunnableC15440e1(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TopicBodyFragmentNew.this.isAdded() && !TopicBodyFragmentNew.this.isDetached()) {
                if (TopicBodyFragmentNew.this.f54213s2.getIsRtf() == 1) {
                    TopicBodyFragmentNew.this.f54193m.scrollToPosition(this.val$position + 1);
                } else {
                    TopicBodyFragmentNew.this.f54193m.scrollToPosition(this.val$position);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$e2 */
    public class C15441e2 implements DataLoader.OnCompleteListener {
        public C15441e2() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            if (loaderId != 65287 && loaderId != 65286) {
                return;
            }
            DataParser.parseResultStatus(applicationContext, result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$f */
    public class RunnableC15442f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15442f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EventBus.getDefault().post(new C15935u2(TopicBodyFragmentNew.this.f54205q, true));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$f0 */
    public class C15443f0 implements Observer<String> {
        public C15443f0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String s11) {
            TopicBodyFragmentNew.this.f54098A.m60396s2(s11, TopicBodyFragmentNew.this.f54213s2.getPraise_count());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$f1 */
    public class RunnableC15444f1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$location;

        public RunnableC15444f1(final int val$location) {
            this.val$location = val$location;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TopicBodyFragmentNew.this.isAdded() && !TopicBodyFragmentNew.this.isDetached()) {
                if (TopicBodyFragmentNew.this.f54220v.getOrders() == 1) {
                    TopicBodyFragmentNew.this.f54193m.scrollToPosition(this.val$location);
                } else {
                    TopicBodyFragmentNew.this.f54193m.smoothScrollToPosition(this.val$location + 3);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$f2 */
    public class C15445f2 implements Observer<TData<String>> {
        public C15445f2() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                TopicBodyFragmentNew.this.m59887ge();
                Intent intent = new Intent();
                Bundle bundle = new Bundle();
                bundle.putParcelable("topic", TopicBodyFragmentNew.this.f54205q);
                intent.putExtras(bundle);
                TopicBodyFragmentNew.this.getActivity().setResult(-1, intent);
                TopicBodyFragmentNew.this.getActivity().finish();
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$g */
    public class C15446g extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ Topic f54262b;

        public C15446g(final Topic val$topic) {
            this.f54262b = val$topic;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (C26117w.m106867s(result)) {
                return;
            }
            C17267s.m66915i(TopicBodyFragmentNew.this.f54208r, 1, result, new Gson().m107913D(C13449m.m51853n(this.f54262b)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$g0 */
    public class C15447g0 implements InterfaceC33815h {
        public C15447g0() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            TopicBodyFragmentNew.this.f54167b2 = true;
            if (!NetworkUtils.isNetworkAvailable(TopicBodyFragmentNew.this.f54208r) || TopicBodyFragmentNew.this.m59924xd()) {
                TopicBodyFragmentNew.this.m59854Nc();
                return;
            }
            if (TopicBodyFragmentNew.this.f54181i != 14) {
                TopicBodyFragmentNew.this.f54181i = 0;
            }
            TopicBodyFragmentNew.this.f54098A.m60388k2(8);
            TopicBodyFragmentNew.this.m59644Jd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$g1 */
    public class ViewOnClickListenerC15448g1 implements View.OnClickListener {
        public ViewOnClickListenerC15448g1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicBodyFragmentNew.this.m59622Dc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$g2 */
    public class RunnableC15449g2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15449g2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TopicBodyFragmentNew.this.f54188k1 != null && TopicBodyFragmentNew.this.f54188k1.m56366ya() && !TopicBodyFragmentNew.this.m31661k9()) {
                TopicBodyFragmentNew.this.f54188k1.onBackPressed();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$h */
    public class DialogInterfaceOnDismissListenerC15450h implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC15450h() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) throws Resources.NotFoundException {
            TopicBodyFragmentNew.this.m59673Qe(C8207R.drawable.blue_ic_down);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$h0 */
    public class RunnableC15451h0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15451h0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(TopicBodyFragmentNew.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ViewGroup.LayoutParams layoutParams = TopicBodyFragmentNew.this.f54101B.getLayoutParams();
            layoutParams.height = -2;
            TopicBodyFragmentNew.this.f54101B.setLayoutParams(layoutParams);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$h1 */
    public class ViewOnClickListenerC15452h1 implements View.OnClickListener {
        public ViewOnClickListenerC15452h1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicBodyFragmentNew.this.m59735ef();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$h2 */
    public class ViewOnClickListenerC15453h2 implements View.OnClickListener {
        public ViewOnClickListenerC15453h2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicBodyFragmentNew.this.m59710Ze();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$i */
    public class C15454i implements CourseTopicListTitleBarDialog.InterfaceC15974e<TopicClassItem> {
        public C15454i() {
        }

        @Override // com.chaoxing.mobile.group.widget.CourseTopicListTitleBarDialog.InterfaceC15974e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo49479a(TopicClassItem item) throws Resources.NotFoundException {
            TopicBodyFragmentNew.this.f54164a2 = item;
            TopicBodyFragmentNew.this.m59863Re(item.getClassName());
            if (TopicBodyFragmentNew.this.f54161Z1 != null) {
                TopicBodyFragmentNew.this.f54161Z1.dismiss();
            }
            if (TopicBodyFragmentNew.this.f54213s2 != null) {
                TopicBodyFragmentNew.this.f54213s2.setId(TopicBodyFragmentNew.this.f54164a2.getTopicId());
                TopicBodyFragmentNew.this.f54213s2.setUuid(TopicBodyFragmentNew.this.f54164a2.getTopicUUID());
                TopicBodyFragmentNew topicBodyFragmentNew = TopicBodyFragmentNew.this;
                topicBodyFragmentNew.f54168c0 = String.valueOf(topicBodyFragmentNew.f54164a2.getAid());
                if (TopicBodyFragmentNew.this.f54174e2 != null) {
                    TopicBodyFragmentNew.this.f54174e2.setClassId(String.valueOf(TopicBodyFragmentNew.this.f54164a2.getCid()));
                }
                TopicBodyFragmentNew.this.m59644Jd();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$i0 */
    public class C15455i0 implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ TopicBody f54270a;

        /* renamed from: b */
        public final /* synthetic */ ValueCallback f54271b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$i0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$i0$a$a, reason: collision with other inner class name */
            public class C42103a implements ValueCallback<String> {

                /* renamed from: a */
                public final /* synthetic */ String f54273a;

                public C42103a(final String val$finalTitle) {
                    this.f54273a = val$finalTitle;
                }

                @Override // android.webkit.ValueCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String content) {
                    ValueCallback valueCallback;
                    TopicBodyFragmentNew.this.f54108D.m30253R0(content, C15455i0.this.f54271b);
                    if (C26117w.m106867s(content) && (valueCallback = C15455i0.this.f54271b) != null && valueCallback != null) {
                        valueCallback.onReceiveValue(null);
                    }
                    TopicBodyFragmentNew.this.f54108D.m30338t2(this.f54273a + "");
                    C15455i0 c15455i0 = C15455i0.this;
                    TopicBodyFragmentNew.this.m59640Ie(this.f54273a, c15455i0.f54270a.getRtf_content());
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String strReplaceAll;
                NBSRunnableInstrumentation.preRunMethod(this);
                String title = C15455i0.this.f54270a.getTitle();
                if (!C26117w.m106867s(title)) {
                    strReplaceAll = title.replaceAll("\\n", "<br>");
                } else {
                    strReplaceAll = "";
                }
                if (TopicBodyFragmentNew.this.f54108D != null) {
                    String rtf_content = C15455i0.this.f54270a.getRtf_content();
                    C15455i0 c15455i0 = C15455i0.this;
                    TopicBodyFragmentNew.this.m59788qc(TopicBodyFragmentNew.this.m59907rc(c15455i0.f54270a, rtf_content).replaceAll("\\\\n", " ").replaceAll("\n", " ").replaceAll("\\\\r", " ").replaceAll(C3046g.f3414d, " ").replaceAll("\\&quot;", "\\\\&quot;").replaceAll("'", "&apos;"), new C42103a(strReplaceAll));
                }
                TopicBodyFragmentNew.this.f54185j1.m29275j(C15455i0.this.f54270a.getAttachment());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15455i0(final TopicBody val$topicBody, final ValueCallback val$callback) {
            this.f54270a = val$topicBody;
            this.f54271b = val$callback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            TopicBodyFragmentNew.this.f54159Z.postDelayed(new a(), 150L);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$i1 */
    public class ViewOnClickListenerC15456i1 implements View.OnClickListener {
        public ViewOnClickListenerC15456i1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicBodyFragmentNew.this.m59875Wd();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$i2 */
    public class ViewOnClickListenerC15457i2 implements View.OnClickListener {
        public ViewOnClickListenerC15457i2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicBodyFragmentNew.this.f54205q != null && TopicBodyFragmentNew.this.f54205q.getGroup() != null) {
                C14125v.m54295j(TopicBodyFragmentNew.this.f54208r, TopicBodyFragmentNew.this.f54205q.getGroup());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$j */
    public class C15458j implements Observer<C32518b<Result>> {
        public C15458j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) throws Resources.NotFoundException {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Result result = apiResponse.f125855c;
                    if (result != null) {
                        TopicBodyFragmentNew.this.m59744gd(result);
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
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$j0 */
    public class C15459j0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ TopicBody f54278a;

        public C15459j0(final TopicBody val$topicBody) {
            this.f54278a = val$topicBody;
        }

        /* renamed from: a */
        public Void m59942a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C26117w.m106867s(this.f54278a.getRtf_content())) {
                String strM29094h = C7684a.m29093o(TopicBodyFragmentNew.this.getContext()).m29094h(null, this.f54278a.getRtf_content());
                if (!C26117w.m106867s(strM29094h)) {
                    this.f54278a.setRtf_content(strM29094h);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM59942a = m59942a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM59942a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$j1 */
    public class C15460j1 extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$j1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$noteContent;

            public a(final String val$noteContent) {
                this.val$noteContent = val$noteContent;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicBodyFragmentNew.this.m59866Tc(this.val$noteContent);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // md.AbstractC37734d
        /* renamed from: b */
        public boolean mo29677b() {
            return true;
        }

        public C15460j1() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: d */
        public void mo29678d(String... result) {
            if (C26119y.m106919e0(TopicBodyFragmentNew.this.f54208r) || result == null || result.length <= 4) {
                return;
            }
            TopicBodyFragmentNew.this.f54159Z.post(new a(result[4]));
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$j2 */
    public class C15461j2 implements C16694s1.c {
        public C15461j2() {
        }

        @Override // com.chaoxing.mobile.live.C16694s1.c
        public void onUpdate() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$k */
    public class ViewOnClickListenerC15462k implements View.OnClickListener {
        public ViewOnClickListenerC15462k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(TopicBodyFragmentNew.this.f54208r, (Class<?>) TopicBodySearchActivityNew.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, TopicBodyFragmentNew.this.f54202p);
            C12265d.m47318b().m47322e("topic", TopicBodyFragmentNew.this.f54205q);
            C12265d.m47318b().m47322e("topicBody", TopicBodyFragmentNew.this.f54213s2);
            bundle.putInt("orderType", TopicBodyFragmentNew.this.f54220v.getOrders());
            intent.putExtra("args", bundle);
            TopicBodyFragmentNew.this.startActivityForResult(intent, 65448);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$k0 */
    public class C15463k0 implements AttDomView.InterfaceC25090c {
        public C15463k0() {
        }

        @Override // com.chaoxing.webkit.layer.view.AttDomView.InterfaceC25090c
        /* renamed from: a */
        public void mo59943a(AttDomView attDomView, AttDom attDom) {
            if (TopicBodyFragmentNew.this.f54108D == null || attDom == null) {
                return;
            }
            TopicBodyFragmentNew.this.f54108D.m30353y2(attDom.getAttStr(), (int) (C6514d.m23593b(TopicBodyFragmentNew.this.getContext(), (int) attDom.getDomBounds().getY()) - 2.0f));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$k1 */
    public class C15464k1 extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ String f54284b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$k1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C15464k1 c15464k1 = C15464k1.this;
                TopicBodyFragmentNew.this.m59905pf(c15464k1.f54284b);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15464k1(final String val$noteContent) {
            this.f54284b = val$noteContent;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (C26119y.m106919e0(TopicBodyFragmentNew.this.f54208r)) {
                return;
            }
            if (!C26117w.m106867s(result)) {
                try {
                    JSONArray jSONArray = new JSONArray(result);
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i11);
                        if (jSONObject != null) {
                            String strOptString = jSONObject.optString("objectid");
                            String strOptString2 = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_SRC);
                            if ((!C26117w.m106867s(strOptString) || !C26117w.m106867s(strOptString2)) && strOptString2.startsWith("http")) {
                                TopicImage topicImageM59868Uc = TopicBodyFragmentNew.this.m59868Uc(ImageUrlBuilder.m98169l(strOptString2).m98176g().m98171b());
                                if (topicImageM59868Uc != null) {
                                    topicImageM59868Uc.setCode(strOptString);
                                    NoteImage noteImage = new NoteImage();
                                    noteImage.setCode(topicImageM59868Uc.code);
                                    noteImage.setHeight(topicImageM59868Uc.getHeight());
                                    noteImage.setWidth(topicImageM59868Uc.getWidth());
                                    noteImage.setImgUrl(topicImageM59868Uc.getImgUrl());
                                    noteImage.setLitimg(topicImageM59868Uc.getLitimg());
                                    noteImage.setLitWidth(topicImageM59868Uc.getLitWidth());
                                    noteImage.setLitHeight(topicImageM59868Uc.getLitHeight());
                                    C40302u.m163653k(TopicBodyFragmentNew.this.f54208r).m163676y(noteImage);
                                }
                            }
                        }
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            TopicBodyFragmentNew.this.f54159Z.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$k2 */
    public final class C15465k2 implements LoaderManager.LoaderCallbacks<TData<ReplyPosition>> {
        public C15465k2() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<ReplyPosition>> loader, TData<ReplyPosition> data) {
            TopicBodyFragmentNew.this.f54105C0.destroyLoader(12);
            if (data.getResult() != 1) {
                if (data.getResult() != -1) {
                    String errorMsg = data.getErrorMsg();
                    C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, C26117w.m106865q(errorMsg) ? "加载失败" : errorMsg).m23623s();
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("isDelete", true);
                bundle.putLong(C33668q.f128739i, TopicBodyFragmentNew.this.f54178g2);
                bundle.putInt(RemoteMessageConst.MSGID, TopicBodyFragmentNew.this.f54183i2);
                TopicBodyFragmentNew.this.f54199o.putExtras(bundle);
                String errorMsg2 = data.getErrorMsg();
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, C26117w.m106865q(errorMsg2) ? "加载失败" : errorMsg2).m23623s();
                TopicBodyFragmentNew.this.f54208r.onBackPressed();
                return;
            }
            TopicBodyFragmentNew.this.f54126L = data.getData().getRecord();
            TopicBodyFragmentNew.this.f54201o2 = data.getData().getAllCount();
            TopicBodyFragmentNew.this.f54204p2 = data.getData().getRoot_id();
            if (TopicBodyFragmentNew.this.f54126L != 1 && TopicBodyFragmentNew.this.f54201o2 > 5) {
                TopicBodyFragmentNew.this.f54098A.m60388k2(0);
            }
            if (TopicBodyFragmentNew.this.f54204p2 == -1) {
                TopicBodyFragmentNew.this.f54177g1 = String.valueOf((TopicBodyFragmentNew.this.f54178g2 - 1) + "");
            } else {
                TopicBodyFragmentNew.this.f54177g1 = String.valueOf((TopicBodyFragmentNew.this.f54204p2 - 1) + "");
            }
            if (TopicBodyFragmentNew.this.f54201o2 <= 5) {
                TopicBodyFragmentNew.this.f54177g1 = "";
            }
            TopicBodyFragmentNew.this.m59662Nd();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<ReplyPosition>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 12) {
                return new DepDataLoader(TopicBodyFragmentNew.this.f54208r, args, ReplyPosition.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<ReplyPosition>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$l */
    public class C15466l extends C2815a<List<TopicClassItem>> {
        public C15466l() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$l0 */
    public class C15467l0 implements AttVideoDomView.InterfaceC25094c {
        public C15467l0() {
        }

        /* renamed from: c */
        public static /* synthetic */ void m59945c(C15467l0 c15467l0, Attachment attachment, AttVideoDomView.InterfaceC25094c.a aVar, VideoData videoData) {
            String str;
            c15467l0.getClass();
            if (ClassCastScreenManager.m101093h().m101129m() == 1) {
                String hd2 = videoData.getHd();
                String sd2 = videoData.getSd();
                String md2 = videoData.getMd();
                String fileTitle = "";
                if (C33960f.m137127c(hd2)) {
                    if (C33960f.m137127c(sd2)) {
                        if (C33960f.m137127c(md2)) {
                            str = "";
                        } else {
                            str = md2;
                        }
                    } else {
                        str = sd2;
                    }
                } else {
                    str = hd2;
                }
                if (!C33960f.m137127c(str)) {
                    ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
                    Context context = TopicBodyFragmentNew.this.getContext();
                    if (attachment.getAtt_video() != null) {
                        fileTitle = attachment.getAtt_video().getFileTitle();
                    }
                    classCastScreenManagerM101093h.m101115T(context, str, hd2, sd2, md2, fileTitle);
                    return;
                }
                return;
            }
            if (aVar != null) {
                aVar.mo102841a(videoData);
            }
        }

        @Override // com.chaoxing.webkit.layer.view.AttVideoDomView.InterfaceC25094c
        /* renamed from: b */
        public void mo59947b(final Attachment video, final AttVideoDomView.InterfaceC25094c.a callback) {
            C32903a.m133756g().m133761j(video, true).observe(TopicBodyFragmentNew.this, new Observer() { // from class: com.chaoxing.mobile.group.ui.y2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    TopicBodyFragmentNew.C15467l0.m59945c(this.f56787a, video, callback, (VideoData) obj);
                }
            });
        }

        @Override // com.chaoxing.webkit.layer.view.AttVideoDomView.InterfaceC25094c
        /* renamed from: a */
        public void mo59946a(Attachment video) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$l1 */
    public class ViewOnClickListenerC15468l1 implements View.OnClickListener {
        public ViewOnClickListenerC15468l1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicBodyFragmentNew.this.m59701Xe();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$l2 */
    public class C15469l2 implements LoaderManager.LoaderCallbacks<TData<Group>> {
        public C15469l2() {
        }

        public /* synthetic */ C15469l2(TopicBodyFragmentNew topicBodyFragmentNew, ViewOnClickListenerC15462k viewOnClickListenerC15462k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<Group>> loader, TData<Group> data) throws Resources.NotFoundException {
            TopicBodyFragmentNew.this.f54105C0.destroyLoader(10);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "小组信息获取失败";
                }
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, errorMsg).m23623s();
                return;
            }
            TopicBodyFragmentNew.this.f54202p = data.getData();
            if (TopicBodyFragmentNew.this.f54205q != null) {
                TopicBodyFragmentNew.this.f54205q.setGroup(TopicBodyFragmentNew.this.f54202p);
            }
            TopicBodyFragmentNew topicBodyFragmentNew = TopicBodyFragmentNew.this;
            topicBodyFragmentNew.m59863Re(topicBodyFragmentNew.f54202p.getName());
            TopicBodyFragmentNew.this.m59914td();
            if (TopicBodyFragmentNew.this.f54098A != null) {
                TopicBodyFragmentNew.this.f54098A.m60385h2(TopicBodyFragmentNew.this.f54202p);
            }
            EventBus.getDefault().post(new C40747j(1));
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<Group>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 10) {
                return new DepDataLoader(TopicBodyFragmentNew.this.f54208r, args, Group.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<Group>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$m */
    public class C15470m implements Observer<TData<TopicBody>> {
        public C15470m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicBody> topicBodyTData) {
            if (topicBodyTData.getResult() == 1) {
                TopicBodyFragmentNew.this.f54132O = true;
                TopicBodyFragmentNew.this.f54213s2 = topicBodyTData.getData();
                TopicBodyFragmentNew.this.m59902of();
                return;
            }
            TopicBodyFragmentNew.this.m59854Nc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$m0 */
    public class C15471m0 implements InterfaceC6376m {
        public C15471m0() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6376m
        /* renamed from: a */
        public void mo23174a(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio, int position, int duration) {
            ArrayList<Integer> times;
            if (TopicBodyFragmentNew.this.f54108D == null) {
                return;
            }
            Attachment attachment = (Attachment) audio.getObject();
            if (position == duration) {
                TopicBodyFragmentNew.this.f54108D.m30222H1(attachment.getCid(), 0L, duration / 1000);
            } else if (position / 1000 != TopicBodyFragmentNew.this.f54200o1 / 1000) {
                TopicBodyFragmentNew.this.f54108D.m30222H1(attachment.getCid(), TopicBodyFragmentNew.this.f54200o1 / 1000, duration / 1000);
            }
            TopicBodyFragmentNew.this.f54200o1 = position;
            Iterator<PlayVoiceAttachment> it = C37923s.m156062b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    times = null;
                    break;
                }
                PlayVoiceAttachment next = it.next();
                if (C26117w.m106852d(next.getAttachment().getCid(), attachment.getCid())) {
                    times = next.getTimes();
                    break;
                }
            }
            if (times == null || times.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < times.size(); i11++) {
                if (times.get(i11).intValue() == position / 1000) {
                    TopicBodyFragmentNew.this.f54108D.m30328q1(attachment.getCid(), i11);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$m1 */
    public class DialogInterfaceOnClickListenerC15472m1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15472m1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicBodyFragmentNew.this.m59627Ec();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$m2 */
    public final class C15473m2 implements LoaderManager.LoaderCallbacks<TData<PraiseReplyResult>> {

        /* renamed from: a */
        public TopicReply f54294a;

        public C15473m2(TopicReply reply) {
            this.f54294a = reply;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<PraiseReplyResult>> loader, TData<PraiseReplyResult> data) {
            TopicBodyFragmentNew.this.f54105C0.destroyLoader(13);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<PraiseReplyResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 13) {
                return new DepDataLoader(TopicBodyFragmentNew.this.f54208r, args, PraiseReplyResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<PraiseReplyResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$n */
    public class C15474n implements Observer<TData<TopicBody>> {
        public C15474n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicBody> topicBodyTData) {
            if (topicBodyTData.getResult() != 1) {
                TopicBodyFragmentNew.this.m59854Nc();
                return;
            }
            TopicBodyFragmentNew.this.f54213s2 = topicBodyTData.getData();
            TopicBodyFragmentNew.this.m59902of();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$n0 */
    public class C15475n0 implements InterfaceC6418t {
        public C15475n0() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t
        /* renamed from: a */
        public void mo23312a(C6414o client, int state) {
            Audio audioM23057F;
            if (!client.m23289G() && (audioM23057F = client.m23292J().m23057F()) != null) {
                String cid = ((Attachment) audioM23057F.getObject()).getCid();
                if (state == 1) {
                    if (!C26117w.m106867s(TopicBodyFragmentNew.this.f54206q1) && !C26117w.m106852d(TopicBodyFragmentNew.this.f54206q1, cid) && TopicBodyFragmentNew.this.f54108D != null) {
                        TopicBodyFragmentNew.this.f54108D.m30264V(TopicBodyFragmentNew.this.f54206q1);
                        TopicBodyFragmentNew.this.f54108D.m30246P(TopicBodyFragmentNew.this.f54206q1);
                    }
                    if (TopicBodyFragmentNew.this.f54108D != null) {
                        TopicBodyFragmentNew.this.f54108D.m30216F1(cid);
                    }
                    TopicBodyFragmentNew.this.f54206q1 = cid;
                    return;
                }
                if (TopicBodyFragmentNew.this.f54108D != null) {
                    TopicBodyFragmentNew.this.f54108D.m30264V(cid);
                    TopicBodyFragmentNew.this.f54108D.m30246P(cid);
                }
                TopicBodyFragmentNew.this.f54206q1 = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$n1 */
    public class RunnableC15476n1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15476n1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!TopicBodyFragmentNew.this.f54193m.canScrollVertically(-1) && !TopicBodyFragmentNew.this.f54193m.canScrollVertically(1)) {
                TopicBodyFragmentNew.this.f54169c1.m31681c();
            } else {
                TopicBodyFragmentNew.this.f54169c1.m31683e();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$n2 */
    public class HandlerC15477n2 extends Handler {
        public static final int FLAG_TIME_HANDLER = 1;
        private boolean loadding;
        public transient NBSRunnableInspect nbsHandler;
        private boolean running;
        final /* synthetic */ TopicBodyFragmentNew this$0;

        private HandlerC15477n2(final TopicBodyFragmentNew this$0) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = this$0;
            this.running = false;
            this.loadding = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sendMessage() {
            sendEmptyMessageDelayed(1, 1000L);
        }

        public void loadComplete() {
            this.loadding = false;
        }

        public void stop() {
            removeMessages(1);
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
                this.this$0.m59867Td();
                sendMessage();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ HandlerC15477n2(TopicBodyFragmentNew topicBodyFragmentNew, ViewOnClickListenerC15462k viewOnClickListenerC15462k) {
            this(topicBodyFragmentNew);
            this.nbsHandler = new NBSRunnableInspect();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$o */
    public class C15478o implements ValueCallback<String> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$o$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (TopicBodyFragmentNew.this.f54181i != C10883e.f36888w0 && TopicBodyFragmentNew.this.f54181i != C10883e.f36890x0 && !TopicBodyFragmentNew.this.m59924xd()) {
                    TopicBodyFragmentNew.this.m59649Kd();
                    TopicBodyFragmentNew.this.m59806ue();
                    TopicBodyFragmentNew.this.m59867Td();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15478o() {
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String s11) {
            TopicBodyFragmentNew.this.f54159Z.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$o0 */
    public class C15479o0 extends AbstractC22299a {

        /* renamed from: a */
        public final /* synthetic */ Group f54299a;

        public C15479o0(final Group val$group) {
            this.f54299a = val$group;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: f */
        public void mo59953f(String msg) {
            if (!TopicBodyFragmentNew.this.isAdded() || C33960f.m137129e(msg)) {
                return;
            }
            C6518a.m23606k(TopicBodyFragmentNew.this.getContext(), msg).m23623s();
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: g */
        public void mo59954g() {
            if (TopicBodyFragmentNew.this.isAdded()) {
                C6518a.m23606k(TopicBodyFragmentNew.this.getContext(), "欢迎加入" + this.f54299a.getName() + "小组，快去留下你的足迹吧").m23623s();
                TopicBodyFragmentNew.this.f54133O1.setVisibility(8);
                GroupManager.m53092I(TopicBodyFragmentNew.this.getContext()).m53128Y(TopicBodyFragmentNew.this.getContext(), GroupManager.LoadMode.REFRESH);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: h */
        public void mo59955h(String msg) {
            if (TopicBodyFragmentNew.this.isAdded()) {
                if (C33960f.m137127c(msg)) {
                    msg = "请求发送失败";
                }
                C6518a.m23606k(TopicBodyFragmentNew.this.getContext(), msg).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: i */
        public void mo59956i(Group group, String msg) {
            if (TopicBodyFragmentNew.this.isAdded()) {
                if (C33960f.m137127c(msg)) {
                    msg = "您的申请已发送成功";
                }
                C6518a.m23606k(TopicBodyFragmentNew.this.getContext(), msg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$o1 */
    public class C15480o1 implements Observer<C32518b<Result>> {
        public C15480o1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Result result = apiResponse.f125855c;
                    if (result != null) {
                        if (result.getStatus() == 1) {
                            if (TopicBodyFragmentNew.this.f54213s2 != null) {
                                TopicBodyFragmentNew.this.f54213s2.setlockReply(1);
                            }
                            TopicBodyFragmentNew.this.m59806ue();
                            return;
                        }
                        C6518a.m23606k(TopicBodyFragmentNew.this.getContext(), apiResponse.f125855c.getMessage()).m23623s();
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$o2 */
    public final class C15481o2 implements LoaderManager.LoaderCallbacks<TData<NoticeReplyTopResult>> {

        /* renamed from: a */
        public TopicReply f54302a;

        public C15481o2(TopicReply reply) {
            this.f54302a = reply;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<NoticeReplyTopResult>> loader, TData<NoticeReplyTopResult> data) {
            TopicBodyFragmentNew.this.f54105C0.destroyLoader(13);
            if (data.getResult() != 1) {
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, data.getErrorMsg()).m23623s();
            } else if (TopicBodyFragmentNew.this.f54141S == null) {
                TopicBodyFragmentNew.this.m59867Td();
            } else {
                TopicBodyFragmentNew.this.f54141S.setTop(1 - TopicBodyFragmentNew.this.f54141S.getTop());
                if (TopicBodyFragmentNew.this.f54141S.getTop() == 0) {
                    TopicBodyFragmentNew topicBodyFragmentNew = TopicBodyFragmentNew.this;
                    TopicReply topicReplyM59653Lc = topicBodyFragmentNew.m59653Lc(topicBodyFragmentNew.f54141S);
                    if (topicReplyM59653Lc != null) {
                        TopicBodyFragmentNew.this.f54217u.remove(topicReplyM59653Lc);
                    }
                    if (TopicBodyFragmentNew.this.f54227x1 > 0) {
                        TopicBodyFragmentNew.m59823za(TopicBodyFragmentNew.this);
                    }
                    TopicBodyFragmentNew.this.f54209r1 = true;
                    EventBus.getDefault().post(new C40753p());
                    TopicBodyFragmentNew.this.m59915te(true);
                } else {
                    TopicBodyFragmentNew topicBodyFragmentNew2 = TopicBodyFragmentNew.this;
                    TopicReply topicReplyM59648Kc = topicBodyFragmentNew2.m59648Kc(topicBodyFragmentNew2.f54141S);
                    if (topicReplyM59648Kc != null) {
                        TopicBodyFragmentNew.this.f54214t.remove(topicReplyM59648Kc);
                        TopicBodyFragmentNew.this.f54217u.add(TopicBodyFragmentNew.this.f54141S);
                        TopicBodyFragmentNew.m59819ya(TopicBodyFragmentNew.this);
                    }
                    TopicBodyFragmentNew.this.m59758jf();
                    TopicBodyFragmentNew.this.m59912se(0);
                }
            }
            TopicBodyFragmentNew.this.f54141S = null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<NoticeReplyTopResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 13) {
                return new DepDataLoader(TopicBodyFragmentNew.this.f54208r, args, NoticeReplyTopResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<NoticeReplyTopResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$p */
    public class DialogInterfaceOnClickListenerC15482p implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15482p() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicBodyFragmentNew.this.m59618Ce();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$p0 */
    public class C15483p0 implements Observer<TData<PraiseResult>> {
        public C15483p0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<PraiseResult> praiseResultTData) {
            if (praiseResultTData.getResult() == 1) {
                TopicBodyFragmentNew.this.m59904pe();
                TopicBodyFragmentNew.this.m59715af();
            } else {
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, praiseResultTData.getErrorMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$p1 */
    public class C15484p1 implements ScreenCastController.InterfaceC24791e {

        /* renamed from: a */
        public final /* synthetic */ ClassCastScreenManager f54306a;

        /* renamed from: b */
        public final /* synthetic */ String f54307b;

        /* renamed from: c */
        public final /* synthetic */ long f54308c;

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

        public C15484p1(final ClassCastScreenManager val$manager, final String val$uuid, final long val$topicId) {
            this.f54306a = val$manager;
            this.f54307b = val$uuid;
            this.f54308c = val$topicId;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: d */
        public void mo25894d(int clickMode) {
            C40349c.m163836b().m163841g(0);
            this.f54306a.m101111P(this.f54307b, this.f54308c, 0, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: e */
        public void mo25895e(int clickMode) {
            C40349c.m163836b().m163841g(0);
            this.f54306a.m101111P(this.f54307b, this.f54308c, 1, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: t */
        public void mo25896t() {
            C40349c.m163836b().m163841g(0);
            this.f54306a.m101111P(this.f54307b, this.f54308c, -1, 2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$p2 */
    public class C15485p2 implements LoaderManager.LoaderCallbacks<Result> {
        public C15485p2() {
        }

        public /* synthetic */ C15485p2(TopicBodyFragmentNew topicBodyFragmentNew, ViewOnClickListenerC15462k viewOnClickListenerC15462k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        @NonNull
        public Loader<Result> onCreateLoader(int id2, @Nullable Bundle args) {
            DataLoader dataLoader = new DataLoader(TopicBodyFragmentNew.this.f54208r, args);
            dataLoader.setOnCompleteListener(TopicBodyFragmentNew.this.f54113E2);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(@NonNull Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            TopicBodyFragmentNew.this.getLoaderManager().destroyLoader(id2);
            TopicBodyFragmentNew.this.f54154X0.setVisibility(8);
            if (id2 == 65286 || id2 == 65287) {
                TopicBodyFragmentNew.this.m59884ed(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(@NonNull Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$q */
    public class C15486q implements Observer<C32518b<Result>> {
        public C15486q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Result result = apiResponse.f125855c;
                    if (result != null) {
                        TopicBodyFragmentNew.this.m59748hd(result);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$q0 */
    public class C15487q0 implements Observer<TData<PraiseResult>> {
        public C15487q0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<PraiseResult> praiseResultTData) {
            if (praiseResultTData.getResult() == 1) {
                TopicBodyFragmentNew.this.m59904pe();
            } else {
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, praiseResultTData.getErrorMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$q1 */
    public class C15488q1 implements ScreenCastController.InterfaceC24792f {

        /* renamed from: a */
        public final /* synthetic */ ClassCastScreenManager f54313a;

        public C15488q1(final ClassCastScreenManager val$manager) {
            this.f54313a = val$manager;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24792f
        /* renamed from: a */
        public void mo59569a(boolean isOnScreen) {
            if (this.f54313a.m101129m() == 1) {
                TopicBodyFragmentNew.this.m59740fe(isOnScreen);
            } else {
                TopicBodyFragmentNew.this.m59769me();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$r */
    public class C15489r implements Observer<C32518b<Result>> {
        public C15489r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Result result = apiResponse.f125855c;
                    if (result != null) {
                        TopicBodyFragmentNew.this.m59739fd(result);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$r0 */
    public class C15490r0 extends RecyclerView.OnScrollListener {
        public C15490r0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 1) {
                C6414o.m23258P();
            }
            if (TopicBodyFragmentNew.this.f54171d1 != null) {
                TopicBodyFragmentNew.this.f54171d1.dismiss();
            }
            if (newState == 0) {
                TopicBodyFragmentNew.this.m59731de();
            } else if (TopicBodyFragmentNew.this.f54160Z0 != null && TopicBodyFragmentNew.this.f54160Z0.isShowing()) {
                TopicBodyFragmentNew.this.f54160Z0.dismiss();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            TopicBodyFragmentNew.this.f54170c2 = System.currentTimeMillis();
            TopicBodyFragmentNew.this.m59841Ge();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$r1 */
    public class C15491r1 implements C16018y.e {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f54317a;

        public C15491r1(final TopicReply val$reply) {
            this.f54317a = val$reply;
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        /* renamed from: a */
        public void mo59567a(ScoreItem aScore, String msg) {
            if (aScore != null) {
                if (this.f54317a.getScore() != null) {
                    aScore.setScoreRange(this.f54317a.getScore().getScoreRange());
                }
                this.f54317a.setScore(aScore);
                TopicBodyFragmentNew.this.m59885ee();
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, msg).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        public void onError(String msg) {
            C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, msg).m23623s();
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        public void onComplete() {
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$s */
    public class C15492s implements Observer<C32518b<Result>> {
        public C15492s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            DiscussionDetail discussionDetail;
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    Result result = apiResponse.f125855c;
                    if (result != null && (discussionDetail = (DiscussionDetail) result.getData()) != null && discussionDetail.getDetail() != null) {
                        TopicBodyFragmentNew.this.f54216t2 = discussionDetail.getDetail().getStatus();
                        TopicBodyFragmentNew.this.m59806ue();
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$s0 */
    public class C15493s0 implements InterfaceC14165e {
        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: S */
        public View mo54566S() {
            return null;
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: j */
        public void mo54576j(TopicReply reply) {
            if (reply != null) {
                reply.setExpend(true);
            }
            TopicBodyFragmentNew.this.m59912se(1);
            TopicBodyFragmentNew.this.notifyDataSetChanged();
        }

        public C15493s0() {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: F */
        public void mo54565F(PopupWindow popupWindow) {
            TopicBodyFragmentNew.this.f54171d1 = popupWindow;
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: a */
        public void mo54567a(TopicReply reply, int position) {
            TopicBodyFragmentNew.this.m59826ze(reply, position);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: b */
        public void mo54568b(TopicReply reply) {
            TopicBodyFragmentNew.this.m59614Be("reply", reply.getId());
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: c */
        public void mo54569c(TopicReply editReply, TopicReply parentReply) {
            TopicBodyFragmentNew.this.m59825zc(editReply, parentReply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: d */
        public void mo54570d(TopicReply reply) {
            TopicBodyFragmentNew.this.m59923xc(reply, "");
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: e */
        public void mo54571e(TopicReply reply) {
            TopicBodyFragmentNew.this.m59756jc(reply.getCreater_id() + "", false);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: f */
        public void mo54572f(TopicReply reply) {
            if (reply == null) {
                return;
            }
            TopicBodyFragmentNew.this.m59790qe(reply);
            if (reply.getIsPraise() == 0) {
                reply.setIsPraise(1);
                reply.addS_praisecount(1);
            } else {
                reply.setIsPraise(0);
                reply.delS_praisecount(1);
            }
            TopicBodyFragmentNew.this.m59885ee();
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: g */
        public void mo54573g(TopicReply reply, int postion) {
            TopicBodyFragmentNew.this.m59700Xd(reply, postion);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: h */
        public void mo54574h(TopicReply reply) {
            TopicBodyFragmentNew.this.m59821ye(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: i */
        public void mo54575i(TopicReply editReply, TopicReply parentReply, int position) {
            TopicBodyFragmentNew.this.m59609Ac(editReply, parentReply, position);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: l */
        public void mo54578l(String userId, String puid) {
            TopicBodyFragmentNew.this.m59896le(userId, puid);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: n */
        public void mo54580n(TopicReply reply) {
            TopicBodyFragmentNew.this.f54100A2 = (TopicReply) C22765e0.m91329a(reply);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, TopicBodyFragmentNew.this.f54202p);
            bundle.putBoolean("choiceModel", true);
            C8107h.m31048c(TopicBodyFragmentNew.this.f54208r, TopicDeleteCauseFragment.class, bundle, TopicBodyFragmentNew.f54095l3);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: s */
        public void mo54585s(int position, TopicReply item, boolean isSelect) {
            TopicBodyFragmentNew.this.f54098A.m60399v2(item.getId(), isSelect);
            if (isSelect) {
                ClassCastScreenManager.m101093h().m101106K(item.getScreenUrl(), 2);
            } else {
                ClassCastScreenManager.m101093h().m101141y(2, item.getScreenUrl());
            }
            TopicBodyFragmentNew.this.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: m */
        public void mo54579m(TopicReply reply) {
            reply.setAttachmentFold(!reply.isAttachmentFold());
            TopicBodyFragmentNew.this.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: p */
        public void mo54582p(TopicReply reply) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            TopicBodyFragmentNew.this.f54105C0.destroyLoader(13);
            Bundle bundle = new Bundle();
            if (reply.getTop() == 1) {
                bundle.putString("url", C21883s.m86968Zb(AccountManager.m97946E().m97969F().getUid(), reply.getId(), 0, TopicBodyFragmentNew.this.f54202p.getBbsid()));
            } else {
                bundle.putString("url", C21883s.m86968Zb(AccountManager.m97946E().m97969F().getUid(), reply.getId(), 1, TopicBodyFragmentNew.this.f54202p.getBbsid()));
            }
            TopicBodyFragmentNew.this.f54141S = reply;
            TopicBodyFragmentNew.this.f54105C0.initLoader(13, bundle, TopicBodyFragmentNew.this.new C15481o2(reply));
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: k */
        public void mo54577k(TopicReply reply) {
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
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$s1 */
    public class C15494s1 implements C16018y.e {
        public C15494s1() {
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        /* renamed from: a */
        public void mo59567a(ScoreItem aScore, String msg) {
            if (aScore != null) {
                TopicBodyFragmentNew.this.f54098A.m60389l2(aScore.getAvg_score());
                if (TopicBodyFragmentNew.this.f54205q.getScore() != null) {
                    aScore.setScoreRange(TopicBodyFragmentNew.this.f54205q.getScore().getScoreRange());
                }
                TopicBodyFragmentNew.this.f54205q.setScore(aScore);
                TopicBodyFragmentNew.this.f54213s2.setScore(aScore);
                TopicBodyFragmentNew.this.m59885ee();
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, msg).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        public void onError(String msg) {
            C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, msg).m23623s();
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        public void onComplete() {
        }

        @Override // com.chaoxing.mobile.group.C16018y.e
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$t */
    public class C15495t implements C8162a.d {
        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean visible, int i11) {
            if (visible) {
                TopicBodyFragmentNew.this.f54173e1.setVisibility(8);
            } else {
                TopicBodyFragmentNew.this.f54173e1.setVisibility(0);
            }
            return false;
        }

        public C15495t() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$t0 */
    public class C15496t0 implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f54323a;

        public C15496t0(final TopicReply val$reply) {
            this.f54323a = val$reply;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData != null) {
                if (stringTData.getResult() != 1) {
                    C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, stringTData.getErrorMsg() + "").m23623s();
                    return;
                }
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, stringTData.getMsg() + "").m23623s();
                TopicBodyFragmentNew.this.m59925xe(this.f54323a);
                if (TopicBodyFragmentNew.this.f54213s2 != null && TopicBodyFragmentNew.this.f54213s2.getReply_count() > 0) {
                    TopicBodyFragmentNew.this.f54213s2.setReply_count(TopicBodyFragmentNew.this.f54213s2.getReply_count() - 1);
                    TopicBodyFragmentNew.this.f54213s2.addS_replycount(-1);
                    TopicBodyFragmentNew.m59615C9(TopicBodyFragmentNew.this);
                }
                EventBus.getDefault().post(new C40750m());
                EventBus.getDefault().post(new C15935u2(TopicBodyFragmentNew.this.f54205q, true));
                TopicBodyFragmentNew.this.m59731de();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$t1 */
    public class C15497t1 implements C21593y.m {
        public C15497t1() {
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        /* renamed from: a */
        public void mo44122a(Result result) {
            if (TopicBodyFragmentNew.this.isAdded()) {
                C6518a.m23606k(TopicBodyFragmentNew.this.getActivity(), result.getMessage()).m23623s();
                TopicBodyFragmentNew.this.m59806ue();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        public void onStart() {
            TopicBodyFragmentNew.this.f54109D1.setEnabled(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$u */
    public class DialogInterfaceOnClickListenerC15498u implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15498u() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicBodyFragmentNew topicBodyFragmentNew = TopicBodyFragmentNew.this;
            topicBodyFragmentNew.m59805uc(topicBodyFragmentNew.f54205q);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$u0 */
    public class C15499u0 implements Observer<TData<String>> {
        public C15499u0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() != 1) {
                C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, stringTData.getErrorMsg() + "").m23623s();
                return;
            }
            TopicBodyFragmentNew topicBodyFragmentNew = TopicBodyFragmentNew.this;
            if (topicBodyFragmentNew.m59917ud(topicBodyFragmentNew.f54202p)) {
                EventBus.getDefault().post(new C32548f(1));
            }
            C14108f0.m54197h().m54212g(TopicBodyFragmentNew.this.f54205q);
            EventBus.getDefault().post(new C32627y(TopicBodyFragmentNew.this.f54205q));
            C6518a.m23606k(TopicBodyFragmentNew.this.f54208r, stringTData.getMsg() + "").m23623s();
            TopicBodyFragmentNew.this.f54208r.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$u1 */
    public class C15500u1 implements Observer<TData<TopicEditResult>> {

        /* renamed from: a */
        public final /* synthetic */ long f54328a;

        public C15500u1(final long val$finalDeadline) {
            this.f54328a = val$finalDeadline;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TData<TopicEditResult> topicEditResultTData) {
            if (topicEditResultTData.getResult() == 1) {
                TopicBodyFragmentNew.this.f54205q.getQuoteInfo().setDeadline(this.f54328a);
                C6518a.m23606k(TopicBodyFragmentNew.this.getContext(), topicEditResultTData.getMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$v */
    public class C15501v implements InterfaceC16019z {
        public C15501v() {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC16019z
        /* renamed from: d */
        public void mo59968d() {
            if (TopicBodyFragmentNew.this.f54181i != 14) {
                TopicBodyFragmentNew.this.f54181i = 0;
            }
            TopicBodyFragmentNew.this.m59644Jd();
            TopicBodyFragmentNew.this.f54098A.m60388k2(8);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC16019z
        /* renamed from: g */
        public void mo59969g() {
            TopicBodyFragmentNew.this.m59706Yd();
        }

        @Override // com.chaoxing.mobile.group.InterfaceC16019z
        /* renamed from: h */
        public void mo59970h() {
            TopicBodyFragmentNew.this.m59828Ae();
        }

        @Override // com.chaoxing.mobile.group.InterfaceC16019z
        /* renamed from: i */
        public void mo59971i() {
            TopicBodyFragmentNew.this.m59775ne();
        }

        @Override // com.chaoxing.mobile.group.InterfaceC16019z
        /* renamed from: k */
        public void mo59973k(int order) {
            if (TopicBodyFragmentNew.this.isAdded()) {
                if (TopicBodyFragmentNew.this.f54180h2) {
                    TopicBodyFragmentNew.this.m59749hf();
                } else {
                    TopicBodyFragmentNew.this.m59745gf();
                }
            }
        }

        @Override // com.chaoxing.mobile.group.InterfaceC16019z
        /* renamed from: j */
        public void mo59972j() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$v0 */
    public class C15502v0 implements C2978c.c {

        /* renamed from: a */
        public final /* synthetic */ C2978c f54331a;

        public C15502v0(final C2978c val$pwMenu) {
            this.f54331a = val$pwMenu;
        }

        @Override // bi.C2978c.c
        public void onClickItem(String item) {
            this.f54331a.m4401f();
            TopicBodyFragmentNew.this.m59757je(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$v1 */
    public class C15503v1 implements InterfaceC40499d<List<TopicImage>> {

        /* renamed from: a */
        public final /* synthetic */ int f54333a;

        public C15503v1(final int val$pos) {
            this.f54333a = val$pos;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<TopicImage> topicImages) {
            if (topicImages == null || topicImages.isEmpty()) {
                return;
            }
            TopicImageViewerActivity.m60135G5(TopicBodyFragmentNew.this.getContext(), topicImages, this.f54333a, true);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$w */
    public class DialogInterfaceOnClickListenerC15504w implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15504w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicBodyFragmentNew topicBodyFragmentNew = TopicBodyFragmentNew.this;
            topicBodyFragmentNew.m59913tc(topicBodyFragmentNew.f54205q);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$w0 */
    public class C15505w0 extends C16007e.e {
        public C15505w0() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_invert;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicBodyFragmentNew.this.m59666Oe(1);
            EventBus.getDefault().post(new C40751n());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$w1 */
    public class C15506w1 implements InterfaceC40498c<List<TopicImage>> {

        /* renamed from: a */
        public final /* synthetic */ List f54337a;

        /* renamed from: b */
        public final /* synthetic */ int[] f54338b;

        public C15506w1(final List val$list_image, final int[] val$downloadArr) {
            this.f54337a = val$list_image;
            this.f54338b = val$downloadArr;
        }

        /* renamed from: a */
        public List<TopicImage> m59975a() {
            NoteImage noteImageM163669p;
            File file;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f54337a.size(); i11++) {
                String strReplaceFirst = (String) this.f54337a.get(i11);
                if (strReplaceFirst.startsWith("http")) {
                    String strM98171b = ImageUrlBuilder.m98169l(strReplaceFirst).m98176g().m98171b();
                    if (!C26117w.m106867s(strM98171b)) {
                        noteImageM163669p = C40302u.m163653k(TopicBodyFragmentNew.this.getActivity()).m163671r(strM98171b);
                    } else {
                        noteImageM163669p = null;
                    }
                    if (noteImageM163669p == null) {
                        noteImageM163669p = new NoteImage();
                        noteImageM163669p.setImgUrl(strReplaceFirst);
                    }
                } else {
                    if (strReplaceFirst.startsWith("file://")) {
                        strReplaceFirst = strReplaceFirst.replaceFirst("file://", "");
                    }
                    noteImageM163669p = C40302u.m163653k(TopicBodyFragmentNew.this.getContext().getApplicationContext()).m163669p(strReplaceFirst);
                    if (noteImageM163669p == null) {
                        noteImageM163669p = new NoteImage();
                        if (strReplaceFirst.startsWith("/")) {
                            noteImageM163669p.setLocalPath(strReplaceFirst);
                        } else {
                            noteImageM163669p.setImgUrl(strReplaceFirst);
                        }
                    }
                }
                TopicImage topicImage = new TopicImage();
                topicImage.setImgUrl(noteImageM163669p.getImgUrl());
                String localPath = noteImageM163669p.getLocalPath();
                if (!TextUtils.isEmpty(localPath)) {
                    file = new File(localPath);
                } else {
                    file = null;
                }
                if (file != null && file.exists()) {
                    topicImage.setLocalPath(localPath);
                } else {
                    topicImage.setLocalPath(null);
                }
                topicImage.setUploadOriginal(noteImageM163669p.isUploadOriginal());
                topicImage.setCode(noteImageM163669p.getCode());
                topicImage.setPosition(i11);
                arrayList.add(topicImage);
            }
            TopicBodyFragmentNew.this.m59848Je(arrayList, this.f54338b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<TopicImage> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<TopicImage> listM59975a = m59975a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM59975a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$x */
    public class DialogInterfaceOnClickListenerC15507x implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15507x() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicBodyFragmentNew topicBodyFragmentNew = TopicBodyFragmentNew.this;
            topicBodyFragmentNew.m59926yc(topicBodyFragmentNew.f54205q);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$x0 */
    public class C15508x0 extends C16007e.e {
        public C15508x0() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_positive;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicBodyFragmentNew.this.m59666Oe(0);
            EventBus.getDefault().post(new C40751n());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$x1 */
    public class C15509x1 extends C2815a<ArrayList<AlbumItem>> {
        public C15509x1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$y */
    public class DialogInterfaceOnClickListenerC15510y implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15510y() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicBodyFragmentNew.this.m59918vc("");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$y0 */
    public class C15511y0 extends C16007e.e {
        public C15511y0() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_parise;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicBodyFragmentNew.this.m59666Oe(2);
            EventBus.getDefault().post(new C40751n());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$y1 */
    public class C15512y1 implements CToolbar.InterfaceC8173c {
        public C15512y1() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == TopicBodyFragmentNew.this.f54102B1.getLeftAction()) {
                TopicBodyFragmentNew.this.f54208r.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$z */
    public class RunnableC15513z implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;
        final /* synthetic */ int val$y;

        public RunnableC15513z(final int val$y, final Attachment val$attachment) {
            this.val$y = val$y;
            this.val$attachment = val$attachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            AttChatCourse att_chat_course;
            NBSRunnableInstrumentation.preRunMethod(this);
            int scale = (int) (TopicBodyFragmentNew.this.f54101B.getScale() * this.val$y);
            TopicBodyFragmentNew.this.f54101B.getLocationOnScreen(new int[2]);
            int iM23592a = (int) ((scale + r1[1]) - C6514d.m23592a(TopicBodyFragmentNew.this.f54208r, 40.0f));
            if (iM23592a < 0) {
                iM23592a = 0;
            }
            LiveStatus liveStatusMo29564b9 = TopicBodyFragmentNew.this.mo29564b9(this.val$attachment);
            if (liveStatusMo29564b9 != null && (att_chat_course = this.val$attachment.getAtt_chat_course()) != null) {
                att_chat_course.setLiveStatus(liveStatusMo29564b9);
            }
            if (TopicBodyFragmentNew.this.f54208r.isFinishing()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (TopicBodyFragmentNew.this.f54213s2 != null) {
                if (C26117w.m106852d(TopicBodyFragmentNew.this.f54213s2.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                    C17351f.m67364B(this.val$attachment);
                }
            }
            TopicBodyFragmentNew topicBodyFragmentNew = TopicBodyFragmentNew.this;
            topicBodyFragmentNew.f54160Z0 = C17351f.m67377m(topicBodyFragmentNew.f54101B, this.val$attachment, iM23592a, TopicBodyFragmentNew.this.f54208r, TopicBodyFragmentNew.this.mo59873W0());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$z0 */
    public class C15514z0 extends C16007e.e {
        public C15514z0() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.topic_body_order_positive;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicBodyFragmentNew.this.m59666Oe(0);
            EventBus.getDefault().post(new C40751n());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyFragmentNew$z1 */
    public class C15515z1 extends C2815a<List<String>> {
        public C15515z1() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kc */
    public TopicReply m59648Kc(TopicReply editReply) {
        for (int i11 = 0; i11 < this.f54214t.size(); i11++) {
            TopicReply topicReply = this.f54214t.get(i11);
            if (topicReply.getId() == editReply.getId()) {
                return topicReply;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Lc */
    public TopicReply m59653Lc(TopicReply editReply) {
        for (int i11 = 0; i11 < this.f54217u.size(); i11++) {
            TopicReply topicReply = this.f54217u.get(i11);
            if (topicReply.getId() == editReply.getId()) {
                return topicReply;
            }
        }
        return null;
    }

    /* renamed from: dd */
    private void m59730dd(int inputType, boolean replyBody, int position) {
        C35164d.m139658h(5);
        Bundle bundle = new Bundle();
        bundle.putBoolean("replyBody", replyBody);
        C12265d.m47318b().m47322e("topic", this.f54205q);
        bundle.putParcelable("parentReply", this.f54139R);
        bundle.putParcelable("editReply", this.f54141S);
        bundle.putParcelable("group", this.f54202p);
        IaskInfo iaskInfo = this.f54117G1;
        if (iaskInfo != null) {
            bundle.putParcelable("iaskInfo", iaskInfo);
        }
        if (!C26117w.m106867s(this.f54146U1)) {
            bundle.putString("clazzId", this.f54146U1);
        }
        bundle.putInt("resultImageWidth", this.f54145U);
        bundle.putInt(RemoteMessageConst.INPUT_TYPE, inputType);
        bundle.putInt("canChooseOriginalImg", 1);
        bundle.putBoolean("isAnonymousOpen", this.f54198n2);
        bundle.putParcelable("courseGroupClassInfo", this.f54174e2);
        if (this.f54188k1 == null) {
            this.f54188k1 = TopicReplyEditorFragment.m60511jb(bundle);
        }
        this.f54191l1.setVisibility(0);
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(this.f54208r.getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(this.f54208r.getWindow(), Integer.MIN_VALUE, true);
        }
        this.f54188k1.mo56344Ra(this);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_reply, this.f54188k1, this.f54119H1).commitAllowingStateLoss();
        this.f54114F.setVisibility(8);
        if (position >= 0) {
            this.f54159Z.postDelayed(new RunnableC15440e1(position), 530L);
        }
    }

    /* renamed from: ld */
    private void m59765ld() {
        this.f54209r1 = false;
        f54090g3 = false;
        m59644Jd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ye */
    public void m59821ye(TopicReply parent) {
        m59826ze(parent, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zc */
    public void m59825zc(TopicReply reply, TopicReply parentReply) {
        m59609Ac(reply, parentReply, -1);
    }

    /* renamed from: Fe */
    public final void m59838Fe(int location) {
        if (location != -1) {
            this.f54159Z.postDelayed(new RunnableC15444f1(location), 200L);
        }
    }

    /* renamed from: Gd */
    public boolean m59840Gd(Group group) {
        return group != null && group.getShowWordCloud() == 1;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: J8 */
    public void mo29491J8(List<String> imageUrl, int position) {
        m59883df(position, imageUrl, null);
    }

    /* renamed from: Jc */
    public final int m59847Jc(List<Parcelable> replyList) {
        for (int i11 = 0; i11 < replyList.size(); i11++) {
            Parcelable parcelable = replyList.get(i11);
            if (parcelable instanceof TopicReply) {
                TopicReply topicReply = (TopicReply) parcelable;
                if (topicReply.getId() == this.f54178g2) {
                    if (i11 >= 0) {
                        m59826ze(topicReply, i11);
                    }
                    return i11;
                }
            }
        }
        return -1;
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailWebView.InterfaceC18856b
    /* renamed from: M0 */
    public boolean mo59851M0() {
        return true;
    }

    /* renamed from: Mc */
    public final int m59852Mc(List<TopicReply> replyList) {
        for (int i11 = 0; i11 < replyList.size(); i11++) {
            if (replyList.get(i11).getId() == this.f54178g2) {
                return i11;
            }
        }
        return -1;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: ud */
    public boolean m59917ud(Group group) {
        TopicBody topicBody;
        return (group == null || group.getDeptId() != 10000 || (topicBody = this.f54213s2) == null || C26117w.m106867s(topicBody.getUuid()) || !this.f54213s2.getUuid().contains("_topicDiscuss")) ? false : true;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: y8 */
    public int mo29659y8() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ac */
    public void m59609Ac(TopicReply reply, TopicReply parentReply, int posion) {
        this.f54141S = reply;
        this.f54139R = parentReply;
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data == null || img_data.size() <= 0) {
            m59730dd(0, false, posion);
        } else {
            m59730dd(0, false, posion);
        }
    }

    /* renamed from: Bc */
    private void m59613Bc() {
        if (C33147g.m134601b(500L)) {
            return;
        }
        NoteHeadInfo noteHeadInfo = this.f54233z1;
        if (noteHeadInfo == null || noteHeadInfo.getHasEdit() != 1) {
            Intent intent = new Intent(this.f54208r, (Class<?>) CreateTopicActivityNew.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f54202p);
            C12265d.m47318b().m47322e("topic", this.f54205q);
            TopicFolder topicFolder = this.f54156Y;
            if (topicFolder != null) {
                bundle.putParcelable("folder", topicFolder);
            }
            bundle.putInt("maxW", this.f54143T);
            bundle.putParcelable("courseGroupClassInfo", this.f54174e2);
            IaskInfo iaskInfo = this.f54117G1;
            if (iaskInfo != null) {
                bundle.putString("createTopicHeadTitle", iaskInfo.getHeadTitle());
            }
            int i11 = this.f54181i;
            if (i11 == C10883e.f36892y0) {
                bundle.putInt("from", i11);
            }
            intent.putExtra("args", bundle);
            startActivityForResult(intent, 65282);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Be */
    public void m59614Be(String type, long sourceId) {
        String str;
        Intent intent = new Intent(this.f54208r, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putLong("sourceId", sourceId);
        if (this.f54202p != null) {
            str = "{\"bbsid\":" + this.f54202p.getBbsid() + C37850f.f139769d;
        } else {
            str = "";
        }
        bundle.putString("sourceContent", str);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: C9 */
    public static /* synthetic */ int m59615C9(TopicBodyFragmentNew topicBodyFragmentNew) {
        int i11 = topicBodyFragmentNew.f54142S1;
        topicBodyFragmentNew.f54142S1 = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Dc */
    public void m59622Dc() {
        String string = getString(C8207R.string.create_topic_end);
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(string).m24867L(C8207R.string.end_mission, new DialogInterfaceOnClickListenerC15472m1()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ie */
    public void m59640Ie(String title, String content) {
        EditorData editorData = new EditorData();
        editorData.setContent(content);
        editorData.setTitle(title + "");
        editorData.setId(this.f54205q.getUuid() + "");
        this.f54205q.setEditorData(editorData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kd */
    public void m59649Kd() {
        if (C26117w.m106867s(this.f54168c0)) {
            try {
                String transInfo = this.f54213s2.getTransInfo();
                if (!TextUtils.isEmpty(transInfo)) {
                    this.f54168c0 = new JSONObject(transInfo).optString("activeId");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (C26117w.m106867s(this.f54168c0)) {
            return;
        }
        try {
            C11603x.m44687f().m44689c(this.f54168c0).observe(getViewLifecycleOwner(), new C15492s());
        } catch (Exception e12) {
            C6335d.m22919d().m23008u().mo22955z(f54093j3, e12);
        }
        if (this.f54202p.getGroupAuth() != null && this.f54202p.getGroupAuth().getAddMem() == 1 && m59917ud(this.f54202p) && this.f54164a2 == null) {
            m59719bd(this.f54168c0);
        }
    }

    /* renamed from: Ld */
    private void m59654Ld() {
        Object objM47321d;
        int i11 = this.f54181i;
        if (i11 == 2 || i11 == 4 || i11 == 1 || i11 == 5 || i11 == 7 || i11 == 8 || i11 == 6 || i11 == 9 || i11 == 10 || i11 == 11) {
            m59662Nd();
            return;
        }
        if (i11 == 14) {
            this.f54220v.setOrders(this.f54157Y0.getInt("orderType"));
        } else if (i11 == 3) {
            this.f54126L = this.f54157Y0.getInt("record");
            this.f54201o2 = this.f54157Y0.getInt("allCount");
            this.f54204p2 = this.f54157Y0.getLong("root_id");
            m59682Sd();
            return;
        }
        if (this.f54167b2) {
            this.f54154X0.getBackground().mutate().setAlpha(0);
            EventBus.getDefault().post(new C40747j(0));
            return;
        }
        if (this.f54213s2 == null && (objM47321d = C12265d.m47318b().m47321d("topicBody")) != null) {
            this.f54213s2 = (TopicBody) objM47321d;
            C12265d.m47318b().m47320c("topicBody");
        }
        if (!this.f54215t1) {
            m59870Ue(true);
        }
        if (this.f54230y1.getPreloadWebView().m4674x()) {
            this.f54215t1 = true;
            if (NetworkUtils.isNetworkAvailable(this.f54208r)) {
                if (this.f54209r1) {
                    this.f54154X0.getBackground().mutate().setAlpha(0);
                    this.f54154X0.setVisibility(0);
                } else {
                    this.f54154X0.setVisibility(0);
                }
                m59909rf();
            } else {
                this.f54154X0.setVisibility(8);
                m59865Se(null);
            }
        } else {
            this.f54230y1.getPreloadWebView().m4675y();
        }
        TopicBody topicBody = this.f54213s2;
        if (topicBody == null || topicBody.getShowReplyPart() != 0) {
            return;
        }
        this.f54114F.setVisibility(8);
    }

    /* renamed from: Md */
    private void m59658Md() {
        TopicReplyCache topicReplyCacheM54377m = this.f54205q != null ? C14140c0.m54369o(getContext()).m54377m(String.valueOf(this.f54205q.getId())) : null;
        if (topicReplyCacheM54377m == null) {
            String string = getString(C8207R.string.topic_review);
            IaskInfo iaskInfo = this.f54117G1;
            if (iaskInfo != null && !C26117w.m106867s(iaskInfo.getReplyPlaceholder())) {
                string = this.f54117G1.getReplyPlaceholder();
            }
            m59844He(string);
            this.f54150W.setVisibility(8);
            this.f54150W.setText("");
            return;
        }
        String content = topicReplyCacheM54377m.getContent();
        if (TextUtils.isEmpty(content)) {
            String string2 = getString(C8207R.string.topic_review);
            IaskInfo iaskInfo2 = this.f54117G1;
            if (iaskInfo2 != null && !C26117w.m106867s(iaskInfo2.getReplyPlaceholder())) {
                string2 = this.f54117G1.getReplyPlaceholder();
            }
            m59844He(string2);
        } else {
            m59844He(SmileUtils.getSmiledTextByIconSize(getActivity(), content, 20).toString());
        }
        List<AlbumItem> listM59899nc = m59899nc(topicReplyCacheM54377m.getImages());
        int size = !listM59899nc.isEmpty() ? listM59899nc.size() : 0;
        if (size > 0) {
            this.f54150W.setText(size + "");
            this.f54150W.setVisibility(0);
        } else {
            this.f54150W.setVisibility(8);
            this.f54150W.setText("");
        }
        C6335d.m22919d().mo22909i(f54093j3, "loadDrafts end...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Nd */
    public void m59662Nd() {
        this.f54105C0.destroyLoader(10);
        Bundle bundle = new Bundle();
        bundle.putString("url", C26117w.m106867s(this.f54186j2) ? C21883s.m86630C4(this.f54202p.getId(), this.f54202p.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), 256) : C21883s.m87357zb(AccountManager.m97946E().m97969F().getUid(), 256, this.f54186j2));
        this.f54105C0.initLoader(10, bundle, new C15469l2(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oe */
    public void m59666Oe(int orderType) {
        this.f54220v.setOrders(orderType);
        this.f54098A.m60394q2(orderType);
    }

    /* renamed from: Rd */
    private void m59678Rd() {
        if (this.f54103B2 == null) {
            C21127j c21127j = new C21127j(this.f54208r, getLoaderManager());
            this.f54103B2 = c21127j;
            c21127j.m83501h(new C15436d1());
        }
    }

    /* renamed from: Sd */
    private void m59682Sd() {
        if (this.f54126L != 1 && this.f54201o2 > 5) {
            this.f54098A.m60388k2(0);
        }
        if (this.f54204p2 == -1) {
            this.f54177g1 = String.valueOf((this.f54178g2 - 1) + "");
        } else {
            this.f54177g1 = String.valueOf((this.f54204p2 - 1) + "");
        }
        if (this.f54201o2 <= 5) {
            this.f54177g1 = "";
        }
        m59662Nd();
    }

    /* renamed from: Vc */
    private List<String> m59693Vc() {
        Topic topic;
        ArrayList arrayList = new ArrayList();
        arrayList.add(f54091h3);
        if (this.f54213s2.getUserAuth() != null && (topic = this.f54205q) != null && topic.getGroup() != null && this.f54205q.getGroup().getIsShowPrice() == 1 && this.f54213s2.getUserAuth().getOperationAuth().getScoreSet() == 1) {
            arrayList.add(f54092i3);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xd */
    public void m59700Xd(final TopicReply reply, int postion) {
        C16018y c16018y = new C16018y();
        c16018y.m62027k(new C15491r1(reply));
        ScoreItem score = reply.getScore();
        if (score == null) {
            c16018y.m62023g(this.f54208r, this.f54115F1, reply.getId() + "", AccountManager.m97946E().m97969F().getPuid(), 2, -1.0d, this.f54202p.getBbsid(), m59917ud(this.f54202p));
            return;
        }
        double my_score = score.getMy_score();
        ScoreItem.ScoreRange scoreRange = score.getScoreRange();
        if (scoreRange != null) {
            c16018y.m62022f(this.f54208r, this.f54115F1, reply.getId() + "", AccountManager.m97946E().m97969F().getPuid(), 2, my_score, scoreRange.getMaxscore(), scoreRange.getMinscore(), this.f54202p.getBbsid(), m59917ud(this.f54202p));
            return;
        }
        c16018y.m62023g(this.f54208r, this.f54115F1, reply.getId() + "", AccountManager.m97946E().m97969F().getPuid(), 2, my_score, this.f54202p.getBbsid(), m59917ud(this.f54202p));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xe */
    public void m59701Xe() {
        Group group;
        Group group2 = this.f54202p;
        if (group2 != null && group2.getOnlyMgrShareTopic() == 1 && this.f54202p.getGroupAuth() != null && this.f54202p.getGroupAuth().getAddMem() != 1) {
            C6518a.m23606k(getContext(), "本小组只允许管理员转发").m23623s();
            return;
        }
        if (this.f54205q.getGroup() == null && (group = this.f54202p) != null) {
            this.f54205q.setGroup(group);
        }
        if (this.f54205q.getGroup() == null) {
            return;
        }
        C35164d.m139659i(0);
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51853n(this.f54205q));
        C13449m.m51830T(getActivity(), sourceData, 300);
    }

    /* renamed from: Yc */
    private List<String> m59705Yc() {
        ArrayList arrayList = new ArrayList();
        List<TopicReply> list = this.f54214t;
        if (list != null) {
            Iterator<TopicReply> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getCreaterPuid() + "");
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Yd */
    public void m59706Yd() {
        C16018y c16018y = new C16018y();
        c16018y.m62027k(new C15494s1());
        ScoreItem score = this.f54205q.getScore();
        if (score == null) {
            c16018y.m62023g(this.f54208r, this.f54115F1, this.f54205q.getId() + "", AccountManager.m97946E().m97969F().getPuid(), 1, 0.0d, this.f54202p.getBbsid(), m59917ud(this.f54202p));
            return;
        }
        ScoreItem.ScoreRange scoreRange = score.getScoreRange();
        double my_score = this.f54205q.getScore().getMy_score();
        if (scoreRange != null) {
            c16018y.m62022f(this.f54208r, this.f54115F1, this.f54205q.getId() + "", AccountManager.m97946E().m97969F().getPuid(), 1, my_score, scoreRange.getMaxscore(), scoreRange.getMinscore(), this.f54202p.getBbsid(), m59917ud(this.f54202p));
            return;
        }
        c16018y.m62023g(this.f54208r, this.f54115F1, this.f54205q.getId() + "", AccountManager.m97946E().m97969F().getPuid(), 1, my_score, this.f54202p.getBbsid(), m59917ud(this.f54202p));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ze */
    public void m59710Ze() throws Resources.NotFoundException {
        m59673Qe(C8207R.drawable.blue_ic_up);
        CourseTopicListTitleBarDialog courseTopicListTitleBarDialog = new CourseTopicListTitleBarDialog(getActivity(), C8207R.style.StudyTheme_Light_Dialog);
        this.f54161Z1 = courseTopicListTitleBarDialog;
        courseTopicListTitleBarDialog.m61820m(this.f54210r2);
        this.f54161Z1.setCanceledOnTouchOutside(false);
        this.f54161Z1.setOnDismissListener(this.f54207q2);
        this.f54161Z1.m61819l(this.f54158Y1);
        this.f54161Z1.m61818k(this.f54164a2);
        this.f54161Z1.m61821n(36929);
        this.f54161Z1.show();
    }

    /* renamed from: ae */
    private void m59714ae(Topic topic) {
        Intent intent = new Intent(getActivity(), (Class<?>) TopicFolderListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("folder", this.f54226x);
        bundle.putParcelable("topic", topic);
        bundle.putParcelable("group", this.f54202p);
        bundle.putParcelable("mfolder", this.f54156Y);
        bundle.putParcelable("courseGroupClassInfo", this.f54174e2);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65447);
    }

    /* renamed from: be */
    public static TopicBodyFragmentNew m59720be(Bundle args) {
        TopicBodyFragmentNew topicBodyFragmentNew = new TopicBodyFragmentNew();
        topicBodyFragmentNew.setArguments(args);
        return topicBodyFragmentNew;
    }

    /* renamed from: bf */
    private void m59721bf() {
        int i11 = this.f54181i;
        if (i11 == C10883e.f36888w0) {
            new CustomerDialog(getActivity()).m24883z(C8207R.string.topic_delete_remind_).m24862G(C8207R.string.comment_cancle, null).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC15498u()).show();
            return;
        }
        if (i11 == C10883e.f36890x0) {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.m24858C(getString(C8207R.string.common_delete_message));
            customerDialog.m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC15504w()).m24862G(C8207R.string.comment_cancle, null);
            customerDialog.show();
            return;
        }
        if (m59924xd()) {
            CustomerDialog customerDialog2 = new CustomerDialog(getActivity());
            customerDialog2.m24858C(getString(C8207R.string.common_delete_message));
            customerDialog2.m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC15507x()).m24862G(C8207R.string.comment_cancle, null);
            customerDialog2.show();
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (this.f54202p.getGroupAuth().getShowDelReason() == 1) {
            if (!TextUtils.equals(puid, this.f54205q.getCreate_puid() + "")) {
                Bundle bundle = new Bundle();
                bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f54202p);
                bundle.putBoolean("choiceModel", true);
                C8107h.m31048c(this.f54208r, TopicDeleteCauseFragment.class, bundle, 4072);
                return;
            }
        }
        new CustomerDialog(getActivity()).m24883z(C8207R.string.topic_delete_info).m24862G(C8207R.string.comment_cancle, null).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC15510y()).show();
    }

    /* renamed from: cd */
    private void m59725cd() {
        C7988k0 c7988k0;
        if (this.f54205q == null || (c7988k0 = this.f54108D) == null) {
            return;
        }
        c7988k0.m30306j0(new C15460j1());
    }

    /* renamed from: ce */
    private void m59726ce() {
        String strM87295v9 = C21883s.m87295v9(this.f54213s2.getId());
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        if (this.f54110D2 && classCastScreenManagerM101093h.m101129m() == 1) {
            classCastScreenManagerM101093h.m101141y(2, strM87295v9);
            this.f54110D2 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: de */
    public void m59731de() {
        if (this.f54214t.size() <= 0) {
            this.f54169c1.m31681c();
        } else {
            if (this.f54169c1.m31680b()) {
                return;
            }
            this.f54159Z.postDelayed(new RunnableC15476n1(), 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ef */
    public void m59735ef() {
        String string = getString(C8207R.string.restart_topic);
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(string).m24867L(C8207R.string.reissue, new DialogInterfaceOnClickListenerC15482p()).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fe */
    public void m59740fe(boolean isOnScreen) {
        TopicBody topicBody = this.f54213s2;
        if (topicBody == null) {
            C6335d.m22919d().m23008u().mo22911w(f54093j3, "notifyOpenWordCloudWeb mTopicBody isEmpty");
            return;
        }
        ClassCastScreenManager.m101093h().m101106K(C21883s.m87295v9(topicBody.getId()), 2);
        this.f54110D2 = true;
        m59769me();
    }

    /* renamed from: ff */
    private void m59741ff() {
        if (C39327a.f143039q) {
            this.f54112E1.setVisibility(8);
            return;
        }
        this.f54112E1.setVisibility(0);
        this.f54112E1.setText("");
        this.f54112E1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C25727R.drawable.group_shared), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f54112E1.setOnClickListener(new ViewOnClickListenerC15468l1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gf */
    public void m59745gf() {
        C16007e c16007e = new C16007e();
        c16007e.m61922c(this.f54220v.getOrders());
        c16007e.m61921b(new C15505w0()).m61926a(1).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C15508x0()).m61926a(0).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C15511y0()).m61926a(2).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61925f(this.f54208r, this.f54114F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hf */
    public void m59749hf() {
        C16007e c16007e = new C16007e();
        c16007e.m61922c(this.f54220v.getOrders());
        c16007e.m61921b(new C15514z0()).m61926a(0).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C15424a1()).m61926a(1).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61921b(new C15428b1()).m61926a(2).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.chaoxing_blue));
        c16007e.m61925f(this.f54208r, this.f54114F);
    }

    /* renamed from: ic */
    private void m59752ic() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this.f54208r);
        this.f54169c1 = loadMoreFooter;
        this.f54193m.m131409b(loadMoreFooter);
        this.f54193m.setLoadMoreView(this.f54169c1);
        this.f54193m.setAutoLoadMore(true);
        this.f54169c1.mo31679a(this.f54172d2);
        this.f54193m.setLoadMoreListener(this.f54172d2);
        this.f54169c1.getFootView().setBackgroundColor(Color.parseColor("#fafafa"));
        this.f54169c1.m31681c();
    }

    /* renamed from: id */
    private int m59753id() {
        TopicReplyAdapterNew topicReplyAdapterNew = this.f54098A;
        if (topicReplyAdapterNew == null) {
            return -1;
        }
        return topicReplyAdapterNew.m60380c2();
    }

    private void initView(View topicDetailView) throws Resources.NotFoundException {
        View viewFindViewById = topicDetailView.findViewById(C8207R.id.reply_bg);
        this.f54191l1 = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = topicDetailView.findViewById(C8207R.id.reply_viewLoading);
        this.f54194m1 = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        TextView textView = (TextView) this.f54194m1.findViewById(C8207R.id.tvLoading);
        this.f54197n1 = textView;
        textView.setText(C8207R.string.note_repley_isending);
        this.f54191l1.setOnClickListener(this);
        this.f54154X0 = topicDetailView.findViewById(C8207R.id.pbWait);
        if (isAdded()) {
            this.f54154X0.setBackgroundColor(getResources().getColor(C8207R.color.white));
        }
        this.f54190l = (SmartRefreshLayout) topicDetailView.findViewById(C8207R.id.srl_layout);
        this.f54193m = (SwipeRecyclerView) topicDetailView.findViewById(C8207R.id.rv_topic_list);
        this.f54114F = topicDetailView.findViewById(C8207R.id.bottomBar);
        if (NetworkUtils.isNetworkAvailable(this.f54208r)) {
            this.f54114F.setVisibility(0);
        } else {
            this.f54114F.setVisibility(8);
        }
        Button button = (Button) this.f54114F.findViewById(C8207R.id.btn_smilies);
        this.f54116G = button;
        button.setOnClickListener(this);
        ImageView imageView = (ImageView) this.f54114F.findViewById(C8207R.id.btnSelectImage);
        this.f54118H = imageView;
        imageView.setImportantForAccessibility(2);
        this.f54118H.setOnClickListener(this);
        this.f54147V = (TextView) this.f54114F.findViewById(C8207R.id.etReplyText);
        Button button2 = (Button) this.f54114F.findViewById(C8207R.id.btnPraise);
        this.f54120I = button2;
        button2.setContentDescription("点赞");
        this.f54120I.setOnClickListener(this);
        this.f54122J = (TextView) this.f54114F.findViewById(C8207R.id.tv_praise_count);
        Button button3 = (Button) this.f54114F.findViewById(C8207R.id.btnShare);
        this.f54124K = button3;
        button3.setVisibility(8);
        this.f54124K.setOnClickListener(this);
        this.f54150W = (TextView) this.f54114F.findViewById(C8207R.id.tvImageCount);
        this.f54173e1 = (ScreenCastController) topicDetailView.findViewById(C8207R.id.screen_control);
        m59789qd();
        m59903pd();
        m59768md();
        m59908rd(topicDetailView);
        m59911sd(topicDetailView);
        m59761kd();
        m59774nd();
        this.f54155X1 = new C18585c(getActivity(), this.f54152W1);
        int i11 = this.f54181i;
        if (i11 == C10883e.f36888w0 || i11 == C10883e.f36890x0 || m59924xd()) {
            this.f54114F.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc */
    public void m59756jc(String uid, boolean remove) {
        ValidateFriendActivity.m100022q5(this.f54208r, 65446, uid, remove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: je */
    public void m59757je(String item) {
        if (C26117w.m106852d(item, f54091h3)) {
            if (this.f54180h2) {
                m59745gf();
                return;
            } else {
                m59749hf();
                return;
            }
        }
        if (C26117w.m106852d(item, f54092i3)) {
            Intent intent = new Intent(this.f54208r, (Class<?>) TopicReplyBatchScoringActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("mTopTopics", (ArrayList) this.f54217u);
            bundle.putParcelableArrayList("mTopicReplyList", (ArrayList) this.f54214t);
            bundle.putParcelable("mTopic", this.f54205q);
            bundle.putParcelable("mGroupInfo", this.f54202p);
            bundle.putInt(C21091c.f77346c, this.f54220v.getOrders());
            bundle.putString("lastValue", this.f54177g1);
            bundle.putString("lastAuxValue", this.f54179h1);
            intent.putExtras(bundle);
            startActivityForResult(intent, 123123);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jf */
    public void m59758jf() {
        if (this.f54214t == null) {
            return;
        }
        C15434d c15434d = new C15434d();
        Collections.sort(this.f54217u, c15434d);
        Collections.sort(this.f54214t, c15434d);
    }

    /* renamed from: kd */
    private void m59761kd() {
        TopicReplyAdapterNew topicReplyAdapterNew = new TopicReplyAdapterNew(this.f54211s);
        this.f54098A = topicReplyAdapterNew;
        m59900od(topicReplyAdapterNew);
        this.f54098A.m60384g2(this.f54181i);
        this.f54098A.m60383f2(this.f54138Q1);
        this.f54098A.m60386i2(this.f54117G1);
        this.f54098A.m60385h2(this.f54202p);
        this.f54098A.m60402y2(new C15501v());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lc */
    public void m59764lc(final List<TopicReply> topicReplyList) {
        if (topicReplyList != null) {
            Iterator<TopicReply> it = topicReplyList.iterator();
            while (it.hasNext()) {
                this.f54229y.m64782h(it.next().getAttachment());
            }
        }
    }

    /* renamed from: md */
    private void m59768md() {
        this.f54202p = (Group) this.f54157Y0.getParcelable(CreateTopicActivityNew.f51311b1);
        Object objM47321d = C12265d.m47318b().m47321d("topic");
        if (objM47321d != null) {
            this.f54205q = (Topic) objM47321d;
            C12265d.m47318b().m47320c("topic");
        }
        this.f54156Y = (TopicFolder) this.f54157Y0.getParcelable("folder");
        this.f54148V0 = this.f54157Y0.getInt("replyOrder", 0);
        this.f54181i = this.f54157Y0.getInt("from", 0);
        this.f54184j = this.f54157Y0.getInt("sign", 0);
        this.f54138Q1 = this.f54157Y0.getString("topicClazzInfo");
        this.f54226x = this.f54157Y0.getParcelableArrayList("folderlist");
        this.f54152W1 = this.f54157Y0.getInt("enterMarkType", 0);
        CourseGroupClassItem courseGroupClassItem = (CourseGroupClassItem) this.f54157Y0.getParcelable("courseGroupClassItem");
        this.f54174e2 = courseGroupClassItem;
        if (courseGroupClassItem == null) {
            this.f54174e2 = (CourseGroupClassItem) this.f54157Y0.getParcelable("courseGroupClassInfo");
        }
        this.f54151W0 = this.f54157Y0.getInt(C10883e.f36843a);
        this.f54176f2 = this.f54157Y0.getBoolean("showFrom", false);
        int i11 = this.f54181i;
        if (i11 == 3 || i11 == 2 || i11 == 6 || i11 == 10) {
            this.f54178g2 = this.f54157Y0.getLong(C33668q.f128739i);
            this.f54180h2 = true;
            this.f54183i2 = this.f54157Y0.getInt(RemoteMessageConst.MSGID);
        }
        if (this.f54181i == 11) {
            this.f54168c0 = this.f54157Y0.getString("activeId", "");
        }
        this.f54117G1 = (IaskInfo) this.f54157Y0.getParcelable("iaskBean");
        int i12 = this.f54181i;
        if (i12 == 2 || i12 == 3 || i12 == 4 || i12 == 5 || i12 == 6 || i12 == 7 || i12 == 8 || i12 == 9 || i12 == 10 || i12 == 11) {
            String string = this.f54157Y0.getString("groupId", "");
            String string2 = this.f54157Y0.getString(C14164z.f48667f, "");
            String string3 = this.f54157Y0.getString("groupBBSId", "");
            this.f54186j2 = this.f54157Y0.getString("s_circleId", "");
            this.f54189k2 = this.f54157Y0.getString("s_topicId", "");
            long j11 = this.f54157Y0.getLong("topicId");
            String string4 = this.f54157Y0.getString("uuid", "");
            if (this.f54202p == null) {
                Group group = new Group();
                this.f54202p = group;
                group.setId(string);
                this.f54202p.setBbsid(string3);
                this.f54202p.setName(string2);
                this.f54202p.setSign_ban(0);
                m59857Od(string, string3);
            }
            Topic topic = this.f54205q;
            if (topic != null) {
                topic.setGroup(this.f54202p);
            } else {
                Topic topic2 = new Topic();
                this.f54205q = topic2;
                topic2.setId(j11);
                this.f54205q.setUuid(string4);
                this.f54205q.setGroup(this.f54202p);
                this.f54205q.setTags("");
            }
            UserAuth userAuth = new UserAuth();
            userAuth.setGroupAuth(new GroupAuth());
            userAuth.setOperationAuth(new OperationAuth());
            this.f54205q.setUserAuth(userAuth);
            this.f54135P0 = this.f54157Y0.getBoolean("replyMode", false);
        }
        if (this.f54205q == null) {
            C6518a.m23606k(this.f54208r, "获取话题正文失败").m23623s();
            this.f54208r.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: me */
    public void m59769me() {
        TopicBody topicBody = this.f54213s2;
        if (topicBody == null) {
            C6335d.m22919d().m23008u().mo22911w(f54093j3, "openWordCloudWeb mTopicBody isEmpty");
            return;
        }
        String strM87310w9 = C21883s.m87310w9(topicBody.getId());
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(strM87310w9);
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this.f54208r, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65449);
    }

    /* renamed from: mf */
    private Resource m59770mf(Group group, TopicBody topicBody) {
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
            title = getString(C8207R.string.create_topic_unnamed);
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

    /* renamed from: nd */
    private void m59774nd() {
        int i11;
        TopLayoutManager topLayoutManager = new TopLayoutManager(getContext());
        this.f54175f1 = topLayoutManager;
        this.f54193m.setLayoutManager(topLayoutManager);
        this.f54193m.setFocusableInTouchMode(false);
        this.f54193m.setFocusable(false);
        this.f54193m.setHasFixedSize(true);
        this.f54193m.getItemAnimator().setAddDuration(0L);
        this.f54193m.getItemAnimator().setChangeDuration(0L);
        this.f54193m.getItemAnimator().setMoveDuration(0L);
        this.f54193m.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f54193m.getItemAnimator()).setSupportsChangeAnimations(false);
        Topic topic = this.f54205q;
        if (topic != null) {
            this.f54098A.m60403z2(topic.getUserAuth());
        }
        this.f54098A.setHasStableIds(true);
        this.f54193m.setAdapter(this.f54098A);
        if (!m59924xd() && (i11 = this.f54181i) != 14 && i11 != 14 && i11 != C10883e.f36888w0 && i11 != C10883e.f36890x0) {
            this.f54098A.m18517B(this.f54163a1);
        }
        NoteDetailHeaderView noteDetailHeaderView = new NoteDetailHeaderView(this.f54208r);
        this.f54230y1 = noteDetailHeaderView;
        noteDetailHeaderView.m74331b(C3025h.m4680d(getContext()), true);
        NoteDetailWebView noteDetailWebView = (NoteDetailWebView) this.f54230y1.getPreloadWebView().m4671t();
        this.f54101B = noteDetailWebView;
        noteDetailWebView.setFocusableInTouchMode(false);
        m59872Ve(this.f54101B);
        this.f54101B.setOnOperationCallback(this);
        this.f54098A.m18517B(this.f54230y1);
        if (this.f54181i == 14) {
            this.f54098A.m18601i1(this.f54230y1);
            this.f54098A.m60397t2(8);
        }
        m59752ic();
        this.f54190l.mo121848U(new C15447g0());
        this.f54193m.addOnScrollListener(new C15490r0());
    }

    /* renamed from: oc */
    private boolean m59780oc() {
        TopicBody topicBody = this.f54213s2;
        String uuid = topicBody != null ? topicBody.getUuid() : "";
        if (C26117w.m106867s(uuid)) {
            Topic topic = this.f54205q;
            uuid = topic != null ? topic.getUuid() : "";
        }
        if (C26117w.m106867s(uuid)) {
            return false;
        }
        return uuid.endsWith("_topicDiscuss");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qc */
    public void m59788qc(String content, ValueCallback<String> callback) {
        if (this.f54222v2 == null) {
            this.f54222v2 = new AttDomHelper(getContext(), this.f54101B);
        }
        this.f54222v2.m102699k(content, callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: re */
    public void m59794re(Topic topic) {
        Group group = this.f54202p;
        if (group == null) {
            return;
        }
        LiveData<TData<String>> liveDataM61705p = this.f54221v1.m61705p(group.getBbsid(), topic.getdId() + "");
        this.f54224w1 = liveDataM61705p;
        liveDataM61705p.observe(this, new C15437d2());
    }

    /* renamed from: sf */
    private void m59798sf(boolean isEnd) {
        Topic topic;
        if (this.f54202p == null || (topic = this.f54205q) == null || topic.getQuoteInfo() == null) {
            return;
        }
        if (this.f54205q.getQuoteInfo().getDeadline() > 1) {
            HashMap map = new HashMap();
            map.put("bbsid", this.f54202p.getBbsid());
            long jCurrentTimeMillis = isEnd ? System.currentTimeMillis() : 1L;
            map.put("deadline", Long.valueOf(jCurrentTimeMillis));
            this.f54104C.m61646Q(this.f54205q.getUuid(), map, this.f54202p.getBbsid()).observe(this, new C15500u1(jCurrentTimeMillis));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uc */
    public void m59805uc(Topic topic) {
        LiveData<TData<String>> liveDataM61696g = this.f54221v1.m61696g(this.f54202p.getBbsid(), topic.getdId() + "");
        this.f54224w1 = liveDataM61696g;
        liveDataM61696g.observe(this, new C15425a2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ue */
    public void m59806ue() {
        if (this.f54213s2 == null || !isAdded() || C26119y.m106919e0(getActivity())) {
            return;
        }
        Group group = this.f54202p;
        if (group != null && group.getGroupAuth() != null && this.f54202p.getGroupAuth().getAddMem() == 1 && m59917ud(this.f54202p) && this.f54216t2 == 1) {
            this.f54109D1.setVisibility(0);
            this.f54109D1.setEnabled(true);
            this.f54109D1.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f54109D1.setText(getString(C8207R.string.mission_end));
            this.f54109D1.setTextSize(14.0f);
            this.f54109D1.setBackgroundResource(0);
            this.f54109D1.setTextColor(-16737793);
            this.f54109D1.setOnClickListener(new ViewOnClickListenerC15448g1());
            m59741ff();
            return;
        }
        Group group2 = this.f54202p;
        if (group2 != null && group2.getGroupAuth() != null && this.f54202p.getGroupAuth().getAddMem() == 1 && m59917ud(this.f54202p) && this.f54216t2 == 2) {
            this.f54109D1.setVisibility(0);
            this.f54109D1.setMaxWidth(InterfaceC32369r.f125149I0);
            this.f54109D1.setEllipsize(TextUtils.TruncateAt.END);
            this.f54109D1.setEnabled(true);
            this.f54109D1.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f54109D1.setText(getString(C8207R.string.create_topic_Once));
            this.f54109D1.setTextSize(14.0f);
            this.f54109D1.setBackgroundResource(0);
            this.f54109D1.setTextColor(-16737793);
            this.f54109D1.setOnClickListener(new ViewOnClickListenerC15452h1());
            m59741ff();
            return;
        }
        Group group3 = this.f54202p;
        if (group3 != null && group3.getGroupAuth() != null && this.f54202p.getGroupAuth().getAddMem() == 1 && this.f54205q.getQuoteInfo() != null && this.f54205q.getQuoteInfo().getDeadline() > 0) {
            this.f54109D1.setVisibility(0);
            this.f54109D1.setEnabled(true);
            this.f54109D1.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f54109D1.setBackgroundResource(0);
            this.f54109D1.setTextSize(14.0f);
            TopicBody topicBody = this.f54213s2;
            if (topicBody != null) {
                if (topicBody.getlockReply() == 0) {
                    this.f54109D1.setText(getString(C8207R.string.mission_end));
                    this.f54109D1.setTextColor(-16737793);
                    this.f54109D1.setOnClickListener(new ViewOnClickListenerC15456i1());
                } else {
                    this.f54109D1.setText("已结束");
                    this.f54109D1.setTextColor(-5000269);
                }
            }
            m59741ff();
            return;
        }
        if (C26117w.m106852d(this.f54213s2.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid()) || this.f54117G1 != null) {
            this.f54109D1.setVisibility(8);
        }
        m59741ff();
        int i11 = this.f54181i;
        if (i11 == C10883e.f36888w0 || i11 == C10883e.f36890x0 || m59924xd() || (this.f54202p.getGroupAuth() != null && this.f54202p.getGroupAuth().getAddMem() == 1 && m59917ud(this.f54202p))) {
            this.f54112E1.setVisibility(8);
        } else if (C39327a.f143039q) {
            this.f54112E1.setVisibility(8);
        } else {
            this.f54112E1.setVisibility(0);
        }
    }

    /* renamed from: y */
    private void m59817y(Group group) {
        if (group == null) {
            return;
        }
        C15859d2 c15859d2M61111h = C15859d2.m61111h(getActivity(), group, getLoaderManager(), 1);
        C15479o0 c15479o0 = new C15479o0(group);
        c15859d2M61111h.m61116j(c15479o0);
        c15859d2M61111h.m61114f(getView(), c15479o0);
    }

    /* renamed from: ya */
    public static /* synthetic */ int m59819ya(TopicBodyFragmentNew topicBodyFragmentNew) {
        int i11 = topicBodyFragmentNew.f54227x1;
        topicBodyFragmentNew.f54227x1 = i11 + 1;
        return i11;
    }

    /* renamed from: za */
    public static /* synthetic */ int m59823za(TopicBodyFragmentNew topicBodyFragmentNew) {
        int i11 = topicBodyFragmentNew.f54227x1;
        topicBodyFragmentNew.f54227x1 = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ze */
    public void m59826ze(TopicReply parent, int position) {
        this.f54139R = parent;
        m59730dd(0, false, position);
    }

    /* renamed from: Ad */
    public boolean m59827Ad() {
        int i11 = this.f54181i;
        return i11 == 3 || i11 == 10 || i11 == 6;
    }

    /* renamed from: Ae */
    public final void m59828Ae() {
        String str;
        Intent intent = new Intent(this.f54208r, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", "topic");
        bundle.putLong("sourceId", this.f54205q.getId());
        if (this.f54202p != null) {
            str = "{\"bbsid\":" + this.f54202p.getBbsid() + C37850f.f139769d;
        } else {
            str = "";
        }
        bundle.putString("sourceContent", str);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: Bd */
    public boolean m59829Bd() {
        return this.f54111E;
    }

    /* renamed from: Cc */
    public final void m59830Cc(String focusPosition) {
        if (C33147g.m134601b(500L)) {
            return;
        }
        NoteHeadInfo noteHeadInfo = this.f54233z1;
        if (noteHeadInfo == null || noteHeadInfo.getHasEdit() != 1) {
            Intent intent = new Intent(this.f54208r, (Class<?>) CreateTopicActivityNew.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f54202p);
            C12265d.m47318b().m47322e("topic", this.f54205q);
            TopicFolder topicFolder = this.f54156Y;
            if (topicFolder != null) {
                bundle.putParcelable("folder", topicFolder);
            }
            bundle.putInt("maxW", this.f54143T);
            bundle.putString("focusPosition", focusPosition);
            bundle.putParcelable("courseGroupClassInfo", this.f54174e2);
            IaskInfo iaskInfo = this.f54117G1;
            if (iaskInfo != null) {
                bundle.putString("createTopicHeadTitle", iaskInfo.getHeadTitle());
            }
            int i11 = this.f54181i;
            if (i11 == C10883e.f36892y0) {
                bundle.putInt("from", i11);
            }
            intent.putExtra("args", bundle);
            startActivityForResult(intent, 65282);
        }
    }

    /* renamed from: Cd */
    public boolean m59831Cd() {
        Group group = this.f54202p;
        return (group == null || group.getGroupAuth() == null || this.f54202p.getGroupAuth().getAddMem() != 1) ? false : true;
    }

    /* renamed from: Dd */
    public boolean m59832Dd() {
        return this.f54181i != 0;
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailWebView.InterfaceC18856b
    /* renamed from: E0 */
    public void mo59833E0() {
        m59890ie(this.f54205q);
    }

    /* renamed from: Ed */
    public boolean m59834Ed() {
        return this.f54144T1;
    }

    /* renamed from: Ee */
    public final void m59835Ee() {
        if (this.f54178g2 == 0 || this.f54214t.size() <= 0) {
            return;
        }
        int iM59847Jc = m59847Jc(this.f54211s);
        if (iM59847Jc < 0) {
            C6518a.m23606k(this.f54208r, getString(C8207R.string.topiclist_code_ReplyHint)).m23623s();
        } else if (iM59847Jc < this.f54098A.getItemCount()) {
            this.f54159Z.postDelayed(new RunnableC15438e(), 500L);
        }
    }

    /* renamed from: Fc */
    public final void m59836Fc() {
        this.f54211s.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList<TopicReply> arrayList2 = new ArrayList(this.f54217u);
        arrayList2.addAll(this.f54214t);
        m59893kc();
        for (TopicReply topicReply : arrayList2) {
            arrayList.clear();
            arrayList.add(topicReply);
            List<TopicReply> second_data = topicReply.getSecond_data();
            if (second_data == null || second_data.isEmpty()) {
                this.f54211s.addAll(arrayList);
            } else if (topicReply.isExpend() || second_data.size() <= 5) {
                for (TopicReply topicReply2 : topicReply.getSecond_data()) {
                    topicReply2.setParent_id(topicReply.getId());
                    arrayList.add(topicReply2);
                }
                this.f54211s.addAll(arrayList);
            } else if (this.f54181i != 3 || this.f54178g2 == 0 || m59852Mc(second_data) < 5) {
                for (TopicReply topicReply3 : second_data.subList(0, 5)) {
                    topicReply3.setParent_id(topicReply.getId());
                    arrayList.add(topicReply3);
                }
                this.f54211s.addAll(arrayList);
                NoteReplyMoreBean noteReplyMoreBean = new NoteReplyMoreBean();
                noteReplyMoreBean.setTopicReply(topicReply);
                this.f54211s.add(noteReplyMoreBean);
            } else {
                topicReply.setExpend(true);
                for (TopicReply topicReply4 : topicReply.getSecond_data()) {
                    topicReply4.setParent_id(topicReply.getId());
                    arrayList.add(topicReply4);
                }
                this.f54211s.addAll(arrayList);
            }
        }
    }

    /* renamed from: Fd */
    public final boolean m59837Fd() {
        Topic topic;
        Group group = this.f54202p;
        return (group == null || group.getGroupAuth() == null || this.f54202p.getGroupAuth().getShowReplyByClass() != 1 || (topic = this.f54205q) == null || !TextUtils.equals(topic.getTags(), C14531c.a.f50189c)) ? false : true;
    }

    /* renamed from: Gc */
    public final void m59839Gc(String url) {
        TopicBody topicBody = this.f54213s2;
        if ((topicBody != null && topicBody.getIsDataTrack() != 1) || C26117w.m106867s(url) || this.f54218u1 == null) {
            return;
        }
        try {
            this.f54218u1.m61616a(this.f54213s2.getUuid(), url).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.group.ui.x2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    TopicBodyFragmentNew.m59771n9((C32518b) obj);
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f54093j3, e11);
        }
    }

    /* renamed from: Ge */
    public final void m59841Ge() {
        NoteDetailHeaderView noteDetailHeaderView = this.f54230y1;
        if (noteDetailHeaderView == null || this.f54222v2 == null || noteDetailHeaderView.getParent() == null) {
            return;
        }
        this.f54222v2.m102705q().m102763i(((ViewGroup) this.f54230y1.getParent()).getTop());
    }

    /* renamed from: Hc */
    public final void m59842Hc(TopicBody topicBody, ValueCallback<String> callback) {
        if (topicBody == null) {
            return;
        }
        this.f54159Z.postDelayed(new RunnableC15451h0(), 50L);
        C40496a.m164886b().mo31222a(new C15459j0(topicBody)).mo31204a(this, new C15455i0(topicBody, callback));
    }

    /* renamed from: Hd */
    public boolean m59843Hd() {
        return this.f54130N;
    }

    /* renamed from: Ic */
    public final boolean m59845Ic(int attachmentType) {
        return attachmentType == 29 || attachmentType == 18 || attachmentType == 38 || attachmentType == 26;
    }

    /* renamed from: Id */
    public boolean m59846Id() {
        return this.f54132O;
    }

    /* renamed from: Je */
    public final void m59848Je(List<TopicImage> selectedBmp, int[] downloadArr) {
        if (selectedBmp == null || selectedBmp.isEmpty()) {
            return;
        }
        int size = selectedBmp.size();
        boolean z11 = downloadArr != null && downloadArr.length == size;
        for (int i11 = 0; i11 < size; i11++) {
            TopicImage topicImage = selectedBmp.get(i11);
            if (topicImage != null) {
                PreviewConfig config = topicImage.getConfig();
                if (config == null) {
                    config = new PreviewConfig();
                }
                config.setEdit(1);
                config.setReplace(0);
                config.setShowOpt(1);
                if (z11) {
                    config.setDownload(downloadArr[i11]);
                }
                topicImage.setConfig(config);
            }
        }
    }

    /* renamed from: Ke */
    public final void m59849Ke() {
        if (this.f54181i != 3) {
            this.f54178g2 = 0L;
        }
        this.f54177g1 = "";
        this.f54214t.clear();
    }

    /* renamed from: Le */
    public final void m59850Le(NoteHeadInfo headInfo) {
        Group group;
        int manager;
        Topic topic = this.f54205q;
        if (topic == null || (group = topic.getGroup()) == null || group.getShowManager() != 1) {
            return;
        }
        List<ManagersBean> managers = group.getManagers();
        if (managers == null || managers.isEmpty()) {
            manager = 0;
        } else {
            String create_puid = this.f54205q.getCreate_puid();
            for (ManagersBean managersBean : managers) {
                if (TextUtils.equals(create_puid + "", managersBean.getPuid())) {
                    manager = managersBean.getManager();
                    break;
                }
            }
            manager = 0;
        }
        if (manager == 5) {
            headInfo.setManager("5");
        } else if (manager == 1) {
            headInfo.setManager("1");
        }
    }

    /* renamed from: Me */
    public final void m59853Me() {
        List<PraiseUser> praise_users;
        if (!NetworkUtils.isNetworkAvailable(this.f54208r) || (praise_users = this.f54213s2.getPraise_users()) == null || m59924xd()) {
            return;
        }
        try {
            this.f54104C.m61635F(this.f54153X, praise_users).observe(getViewLifecycleOwner(), new C15443f0());
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f54093j3, e11);
        }
        m59855Ne(this.f54213s2.getIsPraise());
        m59893kc();
    }

    /* renamed from: Nc */
    public final void m59854Nc() {
        if (this.f54167b2) {
            this.f54167b2 = false;
            this.f54190l.mo121849V();
        }
    }

    /* renamed from: Oc */
    public Intent m59856Oc() {
        return this.f54196n;
    }

    /* renamed from: Od */
    public final void m59857Od(String groupId, String bBsid) {
        GroupModel groupModel = this.f54218u1;
        if (groupModel == null) {
            C6335d.m22919d().mo22909i(f54093j3, "loadGroup 2args is empty.");
            return;
        }
        try {
            groupModel.m61617b(bBsid, groupId, 256, null).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.group.ui.v2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    TopicBodyFragmentNew.m59781p9(this.f56726a, (C32518b) obj);
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f54093j3, e11);
        }
    }

    /* renamed from: Pc */
    public final void m59858Pc() {
        AttDomHelper attDomHelper = this.f54222v2;
        if (attDomHelper != null) {
            attDomHelper.m102710v();
            if (this.f54222v2.m102706r()) {
                this.f54222v2.m102703o().observe(this, new Observer() { // from class: com.chaoxing.mobile.group.ui.w2
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        TopicBodyFragmentNew.m59777o9(this.f56749a, (List) obj);
                    }
                });
            }
        }
    }

    /* renamed from: Pd */
    public void m59859Pd(String kw2) {
        this.f54166b1 = kw2;
        TopicReplyAdapterNew topicReplyAdapterNew = this.f54098A;
        if (topicReplyAdapterNew != null) {
            topicReplyAdapterNew.m60400w2(kw2);
        }
        m59644Jd();
    }

    /* renamed from: Pe */
    public final void m59860Pe() {
        if (this.f54214t.size() > 0) {
            this.f54098A.m60395r2(true);
        } else {
            this.f54098A.m60395r2(false);
        }
        if (this.f54214t.size() <= 1) {
            this.f54098A.m60381d2(false);
        } else {
            this.f54098A.m60381d2(true);
        }
    }

    /* renamed from: Qc */
    public Intent m59861Qc() {
        Intent intent = new Intent();
        intent.putExtra("canRefresh", this.f54187k);
        return intent;
    }

    /* renamed from: Qd */
    public final void m59862Qd(Map<String, String> topicBodyReplyListparamMap) {
        topicBodyReplyListparamMap.put("lastValue", this.f54177g1);
        String str = this.f54179h1;
        if (str == null) {
            str = "";
        }
        topicBodyReplyListparamMap.put("lastAuxValue", str);
        if (m59837Fd() && this.f54174e2 != null) {
            topicBodyReplyListparamMap.put("tag", "" + C14531c.m56031d(this.f54174e2));
        }
        LiveData<TDataList<TopicReply>> liveData = this.f54182i1;
        if (liveData != null) {
            liveData.removeObservers(this);
        }
        LiveData<TDataList<TopicReply>> liveDataM61639J = this.f54104C.m61639J(this.f54205q, this.f54145U, topicBodyReplyListparamMap, this.f54202p.getBbsid());
        this.f54182i1 = liveDataM61639J;
        try {
            liveDataM61639J.observe(getViewLifecycleOwner(), new C15430c());
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f54093j3, e11);
        }
    }

    /* renamed from: Re */
    public void m59863Re(String title) throws Resources.NotFoundException {
        if (this.f54117G1 != null) {
            this.f54115F1.setText(this.f54117G1.getTitleName() + "");
            m59844He(this.f54117G1.getReplyPlaceholder() + "");
            return;
        }
        if (title == null) {
            title = "";
        }
        String str = "[" + getString(C8207R.string.my_group) + "] ";
        if (m59928zd()) {
            this.f54115F1.setText(getString(C8207R.string.grouplist_list_recommend_tag_topic));
            return;
        }
        if (this.f54164a2 != null && this.f54158Y1.size() >= 1) {
            this.f54115F1.setText(this.f54164a2.getClassName());
            m59673Qe(C8207R.drawable.blue_ic_down);
            this.f54115F1.setOnClickListener(new ViewOnClickListenerC15453h2());
            return;
        }
        Group group = this.f54202p;
        if (group != null && group.getDeptId() != 0) {
            this.f54115F1.setTextSize(18.0f);
            this.f54115F1.setText(title);
            this.f54115F1.setOnClickListener(null);
            return;
        }
        String str2 = str + title;
        this.f54115F1.setTextSize(18.0f);
        SpannableString spannableString = new SpannableString(str2);
        int length = str.length();
        int length2 = str2.length();
        if (length >= length2) {
            this.f54115F1.setText(spannableString);
            return;
        }
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0099ff")), length, length2, 33);
        spannableString.setSpan(new AbsoluteSizeSpan((int) C6514d.m23595d(this.f54208r, 13.0f)), 0, length, 33);
        this.f54115F1.setText(spannableString);
        this.f54115F1.setOnClickListener(new ViewOnClickListenerC15457i2());
    }

    /* renamed from: Sc */
    public ArrayList<TopicFolder> m59864Sc() {
        return this.f54226x;
    }

    /* renamed from: Se */
    public final void m59865Se(ValueCallback<String> callback) {
        if (C26117w.m106867s(this.f54166b1) && this.f54181i == 14) {
            return;
        }
        if (this.f54209r1) {
            if (callback != null) {
                callback.onReceiveValue("");
                return;
            }
            return;
        }
        C7988k0 c7988k0 = this.f54108D;
        if (c7988k0 != null && this.f54213s2 != null) {
            c7988k0.m30299g2(this.f54213s2.getCreaterPuid() + "");
        }
        m59842Hc(this.f54213s2, new C15435d0(callback));
        m59853Me();
    }

    /* renamed from: Tc */
    public final void m59866Tc(String noteContent) {
        this.f54108D.m30336t0(new C15464k1(noteContent));
    }

    /* renamed from: Uc */
    public final TopicImage m59868Uc(String url) {
        List<TopicImage> content_imgs = this.f54205q.getContent_imgs();
        if (content_imgs == null || content_imgs.isEmpty()) {
            return null;
        }
        for (TopicImage topicImage : content_imgs) {
            if (C26117w.m106852d(ImageUrlBuilder.m98169l(url).m98179j(true).m98171b(), ImageUrlBuilder.m98169l(topicImage.getImgUrl()).m98179j(true).m98171b())) {
                return topicImage;
            }
        }
        return null;
    }

    /* renamed from: Ud */
    public final void m59869Ud() {
        HashMap map = new HashMap();
        map.put(C21091c.f77346c, this.f54220v.getOrders() + "");
        if (this.f54181i == 14) {
            map.put("kw", this.f54166b1 + "");
        }
        m59862Qd(map);
    }

    /* renamed from: Ue */
    public final void m59870Ue(boolean isLocal) {
        this.f54101B.setWebViewClient(new C15439e0(isLocal));
    }

    /* renamed from: Vd */
    public final void m59871Vd(int aid) {
        Object objM47321d;
        if (!this.f54167b2) {
            this.f54154X0.setVisibility(0);
        }
        if (aid == 0) {
            this.f54104C.m61638I(String.valueOf(this.f54205q.getId()), this.f54205q.getUuid(), this.f54143T, new HashMap(), this.f54202p.getBbsid()).observe(this, new C15470m());
        } else {
            if (this.f54213s2 == null && (objM47321d = C12265d.m47318b().m47321d("topicBody")) != null) {
                this.f54213s2 = (TopicBody) objM47321d;
                C12265d.m47318b().m47320c("topicBody");
            }
            if (this.f54213s2 != null) {
                m59902of();
            } else {
                this.f54104C.m61638I(String.valueOf(this.f54205q.getId()), this.f54205q.getUuid(), this.f54143T, new HashMap(), this.f54202p.getBbsid()).observe(this, new C15474n());
            }
        }
        TopicBody topicBody = this.f54213s2;
        if (topicBody == null || topicBody.getShowReplyPart() != 0) {
            return;
        }
        this.f54114F.setVisibility(8);
    }

    /* renamed from: Ve */
    public final void m59872Ve(WebView webView) {
        C7988k0 c7988k0 = new C7988k0(webView, m22178i9());
        this.f54108D = c7988k0;
        c7988k0.m30341u2();
        ((C7997n0) this.f54230y1.getPreloadWebView().m4668o()).m30390c(this.f54108D);
        this.f54203p1.m72822l(this.f54193m);
        this.f54203p1.m72823m(this.f54101B);
        this.f54203p1.m72821k(this.f54108D);
        this.f54108D.m30305i2(this);
        C37267a c37267a = new C37267a();
        c37267a.mo153228a(webView, -1);
        WebSettings webSettingsMo153229b = c37267a.mo153229b();
        webSettingsMo153229b.setJavaScriptEnabled(true);
        webSettingsMo153229b.setSavePassword(false);
        webSettingsMo153229b.setAllowFileAccessFromFileURLs(false);
        webSettingsMo153229b.setAllowFileAccess(true);
        webSettingsMo153229b.setBlockNetworkImage(false);
        webSettingsMo153229b.setDomStorageEnabled(true);
        webSettingsMo153229b.setMixedContentMode(0);
        C34976l c34976l = new C34976l(getActivity());
        C17377s c17377s = new C17377s();
        this.f54099A1 = c17377s;
        c17377s.m67643f(c34976l);
        this.f54099A1.m67642e(this.f54193m, webView);
        webView.setWebChromeClient(c34976l);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setVerticalScrollBarEnabled(false);
        m59886gc(webView);
    }

    /* renamed from: Wc */
    public ArrayList<Topic> m59874Wc() {
        return this.f54223w;
    }

    /* renamed from: We */
    public final void m59876We(Attachment attachment) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(1);
        sourceData.setTopic(this.f54205q);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C13449m.m51820J(this.f54208r, 1, sourceData, arrayList);
    }

    /* renamed from: Xc */
    public final String m59877Xc(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: Ye */
    public final void m59878Ye(final View view, final Attachment attachment) {
        if (this.f54205q == null) {
            return;
        }
        C14173g c14173g = new C14173g();
        if (!m59845Ic(attachment.getAttachmentType())) {
            Activity activity = this.f54208r;
            c14173g.m54630b(activity, view, new String[]{activity.getString(C8207R.string.grouplist_forward)}, 32);
        } else if (C39327a.f143039q) {
            Activity activity2 = this.f54208r;
            c14173g.m54630b(activity2, view, new String[]{activity2.getString(C8207R.string.grouplist_forward)}, 32);
        } else {
            Activity activity3 = this.f54208r;
            c14173g.m54630b(activity3, view, new String[]{activity3.getString(C8207R.string.save_to_cloud), this.f54208r.getString(C8207R.string.grouplist_forward)}, 32);
        }
        c14173g.m54631c(new C15427b0(attachment));
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: Z8 */
    public void mo56371Z8(Bundle bundle) {
        Group group;
        TopicBody topicBody;
        if (this.f54188k1 != null) {
            getChildFragmentManager().beginTransaction().remove(this.f54188k1).commitAllowingStateLoss();
        }
        this.f54188k1 = null;
        this.f54191l1.setVisibility(8);
        this.f54198n2 = false;
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(this.f54208r.getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(this.f54208r.getWindow(), -1, true);
        }
        int i11 = this.f54181i;
        if (i11 == C10883e.f36888w0 || i11 == C10883e.f36890x0 || m59924xd() || ((topicBody = this.f54213s2) != null && topicBody.getShowReplyPart() == 0)) {
            this.f54114F.setVisibility(8);
        } else {
            this.f54114F.setVisibility(0);
        }
        if (!m59831Cd() && (group = this.f54202p) != null && group.getReplyNeedCheck() == 1) {
            this.f54141S = null;
            this.f54139R = null;
            return;
        }
        if (bundle != null) {
            TopicReply topicReply = (TopicReply) bundle.getParcelable("reply");
            if (topicReply == null) {
                return;
            }
            m59715af();
            TopicReplyAdapterNew topicReplyAdapterNew = this.f54098A;
            if (topicReplyAdapterNew != null) {
                topicReplyAdapterNew.m60387j2(true);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(topicReply);
            m59764lc(arrayList);
            LastReply lastReply = new LastReply();
            lastReply.setUid(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
            lastReply.setName(AccountManager.m97946E().m97969F().getName());
            lastReply.setNick(AccountManager.m97946E().m97969F().getNick());
            lastReply.setReplyId(topicReply.getId());
            lastReply.setTime(System.currentTimeMillis());
            lastReply.setContent(topicReply.getContentTag());
            this.f54205q.setLastReply(lastReply);
            TopicReply topicReply2 = this.f54141S;
            if (topicReply2 == null) {
                this.f54107C2 = -1;
                if (this.f54139R != null || topicReply.getFloor() == null) {
                    TopicReply topicReply3 = this.f54139R;
                    if (topicReply3 != null) {
                        topicReply3.setExpend(true);
                        this.f54139R.getTop();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.addAll(this.f54217u);
                        arrayList2.addAll(this.f54214t);
                        m59784pc(topicReply, arrayList2);
                    }
                } else {
                    topicReply.setExpend(true);
                    topicReply.setParent_id(-1L);
                    if (this.f54220v.getOrders() == 1) {
                        this.f54214t.add(0, topicReply);
                        m59758jf();
                    } else {
                        this.f54214t.add(topicReply);
                    }
                    TopicBody topicBody2 = this.f54213s2;
                    if (topicBody2 != null) {
                        topicBody2.setReply_count(topicBody2.getReply_count() + 1);
                        this.f54213s2.addS_replycount(1);
                        this.f54142S1++;
                    }
                    EventBus.getDefault().post(new C40750m());
                    if (this.f54220v.getOrders() == 1) {
                        this.f54107C2 = this.f54227x1;
                    } else {
                        this.f54107C2 = this.f54214t.size() - 1;
                    }
                }
            } else {
                topicReply2.setContent(topicReply.getContent());
                this.f54141S.setImg_data(topicReply.getImg_data());
                this.f54141S.setUpdateText(topicReply.getUpdateText());
                this.f54141S.setAtTo(topicReply.getAtTo());
                if (topicReply.getAttachment() != null && topicReply.getAttachment().size() > 0) {
                    this.f54141S.setAttachment(topicReply.getAttachment());
                }
                this.f54141S = null;
            }
            this.f54139R = null;
            m59678Rd();
            m59912se(1);
            if (!m59837Fd()) {
                this.f54159Z.postDelayed(new RunnableC15442f(), 100L);
            }
        } else {
            this.f54141S = null;
            this.f54139R = null;
        }
        int iM101129m = ClassCastScreenManager.m101093h().m101129m();
        if (m59780oc() && iM101129m == 1) {
            this.f54162a0.sendMessage();
        }
        C14108f0.m54197h().m54208H(this.f54205q);
        m59658Md();
    }

    /* renamed from: Zc */
    public Intent m59879Zc() {
        return this.f54199o;
    }

    /* renamed from: Zd */
    public final void m59880Zd(int position) {
        int iFindFirstVisibleItemPosition = this.f54175f1.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.f54175f1.findLastVisibleItemPosition();
        if (position <= iFindFirstVisibleItemPosition) {
            this.f54193m.smoothScrollToPosition(position);
        } else if (position <= iFindLastVisibleItemPosition) {
            this.f54193m.scrollBy(0, this.f54193m.getChildAt(position - iFindFirstVisibleItemPosition).getTop());
        } else {
            this.f54193m.smoothScrollToPosition(position);
            this.f54195m2 = true;
        }
    }

    /* renamed from: ad */
    public Topic m59881ad() {
        return this.f54205q;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b9 */
    public LiveStatus mo29564b9(Attachment attachment) {
        return this.f54185j1.m29273h(attachment.getCid());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: c6 */
    public void mo29566c6(String btnName, String value) {
        if (CommonUtils.isFastClick(1000L)) {
            return;
        }
        btnName.getClass();
        switch (btnName) {
            case "BUTTON_DELETE":
                m59721bf();
                break;
            case "BUTTON_READ_COUNT":
                m59897lf();
                break;
            case "OPEN_FOLDER":
                m59882cf();
                break;
            case "BUTTON_EDIT":
                int i11 = this.f54181i;
                if (i11 != C10883e.f36888w0 || i11 != C10883e.f36890x0) {
                    m59613Bc();
                    break;
                }
                break;
            case "BUTTON_USER":
                if (this.f54213s2.getIsAnonymous() != 1) {
                    int i12 = this.f54181i;
                    if (i12 != C10883e.f36888w0 && i12 != C10883e.f36890x0) {
                        m59896le(this.f54213s2.getCreaterId() + "", this.f54213s2.getCreate_puid() + "");
                        break;
                    } else {
                        m59896le(this.f54213s2.getCreaterId() + "", this.f54213s2.getCreaterPuid() + "");
                        break;
                    }
                }
                break;
            case "BUTTON_RELEASE":
                m59920ve(this.f54205q);
                break;
            case "BUTTON_RESTORE":
                m59898mc(this.f54205q);
                break;
            case "OPEN_TAG_FOLDER_NAME":
                m59894ke(value);
                break;
        }
    }

    /* renamed from: cf */
    public final void m59882cf() {
        PrefixItem.PrefixFolder prefixFolder;
        List<PrefixItem> prefix = this.f54205q.getPrefix();
        if (prefix == null || prefix.isEmpty() || prefix.get(0) == null || prefix.get(0).getPrefixType() != 1 || (prefixFolder = prefix.get(0).getPrefixFolder()) == null || C26117w.m106867s(prefixFolder.folderName)) {
            return;
        }
        C14125v.m54301p(this.f54208r, prefixFolder.circleId, (int) prefixFolder.folderId, prefixFolder.folderName, null);
    }

    /* renamed from: df */
    public void m59883df(int pos, List<String> list_image, int[] downloadArr) {
        if (list_image == null || C26119y.m106919e0(this.f54208r)) {
            return;
        }
        C40496a.m164886b().mo31222a(new C15506w1(list_image, downloadArr)).mo31204a(this, new C15503v1(pos));
    }

    @Override // com.chaoxing.libhtmleditor.manager.C7694k.a
    /* renamed from: e8 */
    public void mo29277e8(String id2, LiveStatus lStatus) {
        String strM107913D;
        if (this.f54108D != null) {
            try {
                strM107913D = C41243d.m166798a().m107913D(lStatus);
            } catch (Exception unused) {
                strM107913D = "";
            }
            if (C26117w.m106867s(strM107913D)) {
                return;
            }
            this.f54108D.m30229J2(id2, strM107913D);
        }
    }

    /* renamed from: ee */
    public final void m59885ee() {
        TopicReplyAdapterNew topicReplyAdapterNew = this.f54098A;
        if (topicReplyAdapterNew != null) {
            topicReplyAdapterNew.notifyItemRangeChanged(0, topicReplyAdapterNew.getItemCount());
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: g */
    public void mo56372g(boolean state) {
        if (state) {
            this.f54198n2 = true;
        } else {
            this.f54198n2 = false;
        }
    }

    /* renamed from: gc */
    public final void m59886gc(WebView webView) {
        if (C2982g.m4431a("FORCE_DARK")) {
            try {
                webView.setBackgroundColor(0);
                if (C22002o.m87784a().m87790f(getContext())) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        WebSettingsCompat.setAlgorithmicDarkeningAllowed(webView.getSettings(), true);
                        return;
                    } else {
                        WebSettingsCompat.setForceDark(webView.getSettings(), 2);
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    WebSettingsCompat.setAlgorithmicDarkeningAllowed(webView.getSettings(), false);
                } else {
                    WebSettingsCompat.setForceDark(webView.getSettings(), 0);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: hc */
    public final void m59888hc(List<AttDomView> attDomViewList) {
        Attachment attachment;
        AttWebPage att_web;
        TopicBody topicBody;
        NoteDetailWebView noteDetailWebView = this.f54101B;
        if (noteDetailWebView != null) {
            noteDetailWebView.removeAllViews();
            this.f54222v2.m102705q().m102755a();
            for (AttDomView attDomView : attDomViewList) {
                if (attDomView.getAttachmentView() instanceof AttVideoDomView) {
                    ((AttVideoDomView) attDomView.getAttachmentView()).setVideoListener(this.f54228x2);
                    this.f54222v2.m102705q().m102762h(attDomView);
                }
                if (attDomView.getAttachmentDom() != null && (attachment = attDomView.getAttachmentDom().getAttachment()) != null && attachment.getAttachmentType() == 25 && (att_web = attachment.getAtt_web()) != null && (topicBody = this.f54213s2) != null) {
                    att_web.setUuid_isDataTrack(topicBody.getUuid());
                    att_web.setIsDataTrack(this.f54213s2.getIsDataTrack());
                }
                AttDOMRect domBounds = attDomView.getAttachmentDom().getDomBounds();
                attDomView.setOnAttLongClickListener(this.f54225w2);
                this.f54101B.addView(attDomView, new AbsoluteLayout.LayoutParams(domBounds.getWidth(), domBounds.getHeight(), (int) domBounds.getX(), (int) domBounds.getY()));
            }
            m59841Ge();
        }
    }

    /* renamed from: ie */
    public final void m59890ie(Topic topic) {
        C7988k0 c7988k0;
        if (topic == null || (c7988k0 = this.f54108D) == null) {
            return;
        }
        c7988k0.m30345w0(new C15446g(topic));
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailWebView.InterfaceC18856b
    /* renamed from: k1 */
    public void mo59892k1() {
        m59614Be("topic", this.f54213s2.getId());
    }

    /* renamed from: kc */
    public final void m59893kc() {
        this.f54165b0.setTopicBody(this.f54213s2);
        m59860Pe();
        if (this.f54211s.contains(this.f54165b0)) {
            return;
        }
        this.f54211s.add(this.f54165b0);
        m59885ee();
    }

    /* renamed from: kf */
    public void m59895kf(String url) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + url));
        intent.addFlags(268435456);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: l7 */
    public void mo56373l7(int visible) {
        this.f54194m1.setVisibility(visible);
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: l9 */
    public void mo29604l9() {
        if (C26119y.m106919e0(this.f54208r)) {
            return;
        }
        this.f54159Z.postDelayed(new RunnableC15449g2(), 150L);
    }

    /* renamed from: lf */
    public final void m59897lf() {
        Intent intent = new Intent(this.f54208r, (Class<?>) TopicReaderFragment.class);
        intent.putExtra("topicId", this.f54205q.getId() + "");
        intent.putExtra("uuid", this.f54205q.getUuid() + "");
        intent.putExtra(C37777n.f139418q, this.f54213s2.getReadPersonCount());
        intent.putExtra("s_readCount", this.f54213s2.getS_readCount2());
        intent.putExtra("bbsid", this.f54202p.getBbsid());
        C37442g.m153804b(this.f54208r, intent);
    }

    /* renamed from: nc */
    public List<AlbumItem> m59899nc(String jsonImages) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(jsonImages)) {
            try {
                ArrayList arrayList2 = (ArrayList) C41243d.m166798a().m107936s(jsonImages, new C15509x1().m2969g());
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                    return arrayList;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                try {
                    List<String> list = (List) C41243d.m166798a().m107936s(jsonImages, new C15515z1().m2969g());
                    if (list != null && !list.isEmpty()) {
                        for (String str : list) {
                            if (!C26117w.m106865q(str)) {
                                AlbumItem albumItem = new AlbumItem();
                                if (C26117w.m106871w(str)) {
                                    albumItem.setFromServer(true);
                                    albumItem.setMediaUrl(str);
                                } else {
                                    albumItem.setMediaPath(str);
                                }
                                arrayList.add(albumItem);
                            }
                        }
                    }
                } catch (Exception unused) {
                    e11.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    public void notifyDataSetChanged() {
        TopicReplyAdapterNew topicReplyAdapterNew = this.f54098A;
        if (topicReplyAdapterNew != null) {
            topicReplyAdapterNew.notifyDataSetChanged();
        }
    }

    /* renamed from: od */
    public final void m59900od(TopicReplyAdapterNew topicReplyAdapterNew) {
        topicReplyAdapterNew.m60393p2(new C15493s0());
    }

    /* renamed from: oe */
    public final void m59901oe() {
        TopicBody topicBody = this.f54213s2;
        if (topicBody == null) {
            C6335d.m22919d().m23008u().mo22911w(f54093j3, "praiseOrCanclePraise mTopicBody isEmpty");
        } else if (topicBody.getIsPraise() == 0) {
            this.f54104C.m61642M(this.f54205q.getUuid(), this.f54202p.getBbsid()).observe(this, new C15483p0());
        } else {
            this.f54104C.m61664j(this.f54205q.getUuid(), this.f54202p.getBbsid()).observe(this, new C15487q0());
        }
    }

    /* renamed from: pd */
    public final void m59903pd() {
        if (this.f54165b0 == null) {
            this.f54165b0 = new TopicRewardHeader();
        }
    }

    /* renamed from: pe */
    public final void m59904pe() {
        List<TopicReply> list;
        TopicBody topicBody = this.f54213s2;
        if (topicBody == null) {
            C6335d.m22919d().m23008u().mo22911w(f54093j3, "praiseOrCancleView mTopicBody isEmpty");
            return;
        }
        if (topicBody.getIsPraise() == 0) {
            this.f54213s2.setIsPraise(1);
            TopicBody topicBody2 = this.f54213s2;
            topicBody2.setPraise_count(topicBody2.getPraise_count() + 1);
            this.f54213s2.addS_praisecount(1);
            PraiseUser praiseUser = new PraiseUser();
            praiseUser.setUid(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
            praiseUser.setUname(AccountManager.m97946E().m97969F().getName());
            List<PraiseUser> praise_users = this.f54213s2.getPraise_users();
            if (praise_users == null) {
                praise_users = new ArrayList<>();
                this.f54213s2.setPraise_users(praise_users);
            }
            praise_users.add(0, praiseUser);
            m59855Ne(1);
            GroupManager.m53092I(this.f54208r).m53131c0(this.f54213s2.getId());
        } else {
            this.f54213s2.setIsPraise(0);
            if (this.f54213s2.getPraise_count() > 0) {
                TopicBody topicBody3 = this.f54213s2;
                topicBody3.setPraise_count(topicBody3.getPraise_count() - 1);
                this.f54213s2.addS_praisecount(-1);
                List<PraiseUser> praise_users2 = this.f54213s2.getPraise_users();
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
            m59855Ne(0);
            GroupManager.m53092I(this.f54208r).m53144n(this.f54213s2.getId());
        }
        if ((this.f54213s2.getPraise_users() == null || this.f54213s2.getPraise_users().isEmpty()) && ((list = this.f54214t) == null || list.isEmpty())) {
            this.f54098A.m60390m2(8);
        }
        m59860Pe();
        TopicRewardHeader topicRewardHeader = this.f54165b0;
        if (topicRewardHeader != null) {
            topicRewardHeader.setTopicBody(this.f54213s2);
        }
        m59885ee();
        C14133d0.m54344a().m54347d(this.f54205q, NotifyFrom.TOPICBODY);
        C14108f0.m54197h().m54206F(this.f54213s2.getUuid(), this.f54213s2.getIsPraise(), "");
        EventBus.getDefault().post(new C15935u2(this.f54205q, false));
    }

    /* renamed from: pf */
    public final void m59905pf(String noteContent) {
        Intent intent = new Intent(this.f54208r, (Class<?>) NoteBookSelectorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isSave", true);
        Topic topic = (Topic) C22765e0.m91329a(this.f54205q);
        topic.setContent(noteContent);
        Attachment attachmentM51853n = C13449m.m51853n(topic);
        if (attachmentM51853n == null) {
            return;
        }
        bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r((LifecycleOwner) this.f54208r, Topic.class).m31239k(topic).m31238j(true).m31237g());
        bundle.putParcelable("attachment", attachmentM51853n);
        bundle.putInt(C10883e.f36843a, C10883e.f36853f);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65289);
    }

    /* renamed from: qf */
    public final void m59906qf() {
        String strM59907rc = m59907rc(this.f54213s2, "");
        if (C26117w.m106865q(strM59907rc)) {
            return;
        }
        this.f54108D.m30256S0(strM59907rc);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0250  */
    /* renamed from: rc */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m59907rc(TopicBody topicBody, String content) {
        PrefixItem.PrefixFolder prefixFolder;
        this.f54233z1 = new NoteHeadInfo();
        if (!TextUtils.isEmpty(topicBody.getTitle())) {
            this.f54233z1.setTitle(topicBody.getTitle());
        }
        this.f54233z1.setWebtype(2);
        this.f54233z1.setPuid(topicBody.getCreaterId() + "");
        NoteHeadInfo noteHeadInfo = this.f54233z1;
        if (content == null) {
            content = "";
        }
        noteHeadInfo.setContent(content);
        this.f54233z1.setCreateName(topicBody.getCreaterName());
        this.f54233z1.setCreateTime(m59877Xc(topicBody.getCreate_time()));
        if (topicBody.getReadPersonCount() > 0) {
            this.f54233z1.setReadCount(topicBody.getReadPersonCount() + "");
            if (!C26117w.m106867s(topicBody.getS_readcount())) {
                this.f54233z1.setS_readcount(topicBody.getS_readcount());
            }
        }
        this.f54233z1.setUpdateText(topicBody.getUpdateText() + "");
        this.f54233z1.setLogo(topicBody.getPhoto() + "");
        int i11 = this.f54181i;
        if (i11 != C10883e.f36888w0 || i11 != C10883e.f36890x0) {
            this.f54233z1.setReplyCount(topicBody.getReply_count());
            if (!C26117w.m106867s(topicBody.getS_replycount())) {
                this.f54233z1.setS_replycount(topicBody.getS_replycount());
            }
        }
        Group group = this.f54202p;
        if (group != null && group.getIsShowCompanyValue() == 1) {
            this.f54233z1.setUnit(topicBody.getCreaterFacility() + "");
        }
        List<PrefixItem> prefix = topicBody.getPrefix();
        if (prefix != null && !prefix.isEmpty() && prefix.get(0) != null && prefix.get(0).getPrefixType() == 1 && (prefixFolder = prefix.get(0).getPrefixFolder()) != null && !C26117w.m106867s(prefixFolder.folderName)) {
            this.f54233z1.setFolderName(prefixFolder.folderName + "");
        }
        List<TopicLabelArray> topicLabelArray = topicBody.getTopicLabelArray();
        if (topicLabelArray != null) {
            this.f54233z1.setTopicTagArray(topicLabelArray);
        }
        if (topicBody.getUserTitles() != null) {
            this.f54233z1.setUserTitle(topicBody.getUserTitles());
        }
        int i12 = this.f54181i;
        if (i12 == C10883e.f36888w0 && i12 == C10883e.f36890x0) {
            this.f54233z1.setHasEdit(1);
        } else {
            if ((AccountManager.m97946E().m97969F().getUid() + "").equals(topicBody.getCreaterId() + "") || this.f54181i == C10883e.f36892y0) {
                this.f54233z1.setHasEdit(0);
            } else {
                this.f54233z1.setHasEdit(1);
            }
        }
        this.f54233z1.setIsSummary(1);
        int i13 = this.f54181i;
        if (i13 == C10883e.f36888w0 || i13 == C10883e.f36890x0) {
            this.f54233z1.setHasReader(1);
        } else {
            this.f54233z1.setHasReader(0);
        }
        if (this.f54181i == C10883e.f36888w0) {
            this.f54233z1.setHasRestore(0);
        } else {
            this.f54233z1.setHasRestore(1);
        }
        if (this.f54181i == C10883e.f36890x0) {
            this.f54233z1.setHasRelease(0);
        } else {
            this.f54233z1.setHasRelease(1);
        }
        UserAuth userAuth = topicBody.getUserAuth();
        if (userAuth != null) {
            OperationAuth operationAuth = userAuth.getOperationAuth();
            if ((operationAuth == null || operationAuth.getDelete() != 1) && !this.f54137Q) {
                if ((AccountManager.m97946E().m97969F().getUid() + "").equals(topicBody.getCreaterId() + "")) {
                    this.f54233z1.setHasDelete(0);
                } else {
                    this.f54233z1.setHasDelete(1);
                }
                if (operationAuth != null) {
                    this.f54233z1.setCanClickReadCount(operationAuth.getCanClickReadCount());
                    this.f54233z1.setCanSeeReadCount(operationAuth.getCanSeeReadCount());
                }
            }
        }
        this.f54233z1.setOpenedState(3);
        List<TopicTagsBodyInfo> label = topicBody.getLabel();
        if (label != null && !label.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i14 = 0; i14 < label.size(); i14++) {
                arrayList.add(label.get(i14).getName());
            }
            this.f54233z1.setLabel(arrayList);
        }
        m59850Le(this.f54233z1);
        String strM107913D = new C26861d().m107980f().m107979e().m107913D(this.f54233z1);
        int i15 = this.f54181i;
        if (i15 == C10883e.f36888w0 || i15 == C10883e.f36890x0 || m59837Fd() || C14108f0.m54200m(this.f54205q) || topicBody.getShowReplyPart() == 0) {
            try {
                JSONObject jSONObject = new JSONObject(strM107913D);
                jSONObject.remove("replyCount");
                jSONObject.remove("s_replycount");
                return jSONObject.toString();
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        } else if (m59924xd() && !TextUtils.isEmpty(strM107913D)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strM107913D);
                jSONObject2.remove(C37777n.f139418q);
                jSONObject2.remove("replyCount");
                return jSONObject2.toString();
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
        return strM107913D;
    }

    /* renamed from: rd */
    public final void m59908rd(View rootView) throws Resources.NotFoundException {
        CToolbar cToolbar = (CToolbar) rootView.findViewById(C8207R.id.viewToolbar);
        this.f54102B1 = cToolbar;
        cToolbar.setOnClickListener(this);
        ActionView leftAction = this.f54102B1.getLeftAction();
        this.f54106C1 = leftAction;
        leftAction.setContentDescription("返回");
        this.f54115F1 = this.f54102B1.getTitleView();
        if (this.f54181i == 14) {
            this.f54102B1.setVisibility(8);
        } else {
            this.f54102B1.setVisibility(0);
        }
        ActionView rightAction = this.f54102B1.getRightAction();
        this.f54109D1 = rightAction;
        rightAction.setVisibility(8);
        ActionView rightAction2 = this.f54102B1.getRightAction2();
        this.f54112E1 = rightAction2;
        rightAction2.setVisibility(4);
        if (isAdded()) {
            this.f54112E1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_shared), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f54112E1.setImportantForAccessibility(2);
        }
        this.f54102B1.setOnActionClickListener(this.f54192l2);
        Group group = this.f54202p;
        if (group != null) {
            m59863Re(group.getName());
        }
    }

    /* renamed from: rf */
    public final void m59909rf() {
        TopicBody topicBody = this.f54213s2;
        if (topicBody == null) {
            C6335d.m22919d().m23008u().mo22911w(f54093j3, "updataTopicUiByTopicData mTopicBody isEmpty");
            return;
        }
        m59776nf(topicBody, this.f54205q);
        m59889he();
        this.f54142S1 = C14108f0.m54198i(this.f54205q);
        int i11 = this.f54181i;
        if (i11 == C10883e.f36888w0 || i11 == C10883e.f36890x0 || m59924xd()) {
            this.f54154X0.setVisibility(8);
        }
        if (!f54090g3) {
            m59865Se(new C15478o());
            return;
        }
        int i12 = this.f54181i;
        if (i12 == C10883e.f36888w0 || i12 == C10883e.f36890x0 || m59924xd()) {
            return;
        }
        m59649Kd();
        m59806ue();
        m59867Td();
    }

    /* renamed from: sc */
    public final void m59910sc(String menu, Attachment attachment) {
        if (C26117w.m106852d(this.f54208r.getString(C8207R.string.save_to_cloud), menu)) {
            m59623De(attachment);
            return;
        }
        if (C26117w.m106852d(this.f54208r.getString(C8207R.string.grouplist_forward), menu)) {
            m59876We(attachment);
            return;
        }
        if (C26117w.m106852d(this.f54208r.getString(C8207R.string.topiclist_code_Edit), menu)) {
            m59613Bc();
            return;
        }
        if (C26117w.m106852d(this.f54208r.getString(C8207R.string.grouplist_Delete), menu)) {
            m59918vc("");
            return;
        }
        if (C26117w.m106852d(this.f54208r.getString(C8207R.string.grouplist_Top), menu) || C26117w.m106852d(this.f54208r.getString(C8207R.string.grouplist_Unpin), menu)) {
            return;
        }
        if (C26117w.m106852d(this.f54208r.getString(C8207R.string.common_move), menu)) {
            m59714ae(this.f54205q);
        } else if (C26117w.m106852d(this.f54208r.getString(C8207R.string.topic_Report), menu)) {
            m59614Be("topic", this.f54213s2.getId());
        }
    }

    /* renamed from: sd */
    public final void m59911sd(View rootView) {
        this.f54121I1 = (RelativeLayout) rootView.findViewById(C8207R.id.ll_cToolbar);
        this.f54123J1 = (Button) rootView.findViewById(C8207R.id.btn_Left);
        this.f54125K1 = (CircleImageView) rootView.findViewById(C8207R.id.iv_logo);
        this.f54127L1 = (TextView) rootView.findViewById(C8207R.id.tv_title);
        this.f54129M1 = (TextView) rootView.findViewById(C8207R.id.tv_num_post);
        this.f54131N1 = (TextView) rootView.findViewById(C8207R.id.tv_num_people);
        this.f54133O1 = (TextView) rootView.findViewById(C8207R.id.tv_addedStatus);
        this.f54136P1 = (RelativeLayout) rootView.findViewById(C8207R.id.rl_bt_shared);
        this.f54123J1.setOnClickListener(this);
        this.f54125K1.setOnClickListener(this);
        this.f54127L1.setOnClickListener(this);
        this.f54129M1.setOnClickListener(this);
        this.f54131N1.setOnClickListener(this);
        this.f54133O1.setOnClickListener(this);
        this.f54136P1.setOnClickListener(this);
    }

    /* renamed from: tc */
    public final void m59913tc(Topic topic) {
        if (topic == null) {
            return;
        }
        this.f54154X0.setVisibility(0);
        getLoaderManager().destroyLoader(65286);
        String strM86862S3 = C21883s.m86862S3(AccountManager.m97946E().m97969F().getPuid(), topic.getUuid(), topic.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86862S3);
        getLoaderManager().initLoader(65286, bundle, new C15485p2(this, null));
    }

    /* renamed from: td */
    public final void m59914td() {
        Topic topic = this.f54205q;
        if (topic == null || topic.getGroup() == null) {
            return;
        }
        if (C26117w.m106867s(this.f54205q.getGroup().getLogo())) {
            this.f54125K1.setImageResource(C25727R.drawable.ic_group_head_item);
        } else {
            C26119y.m106942q(this.f54208r, this.f54205q.getGroup().getLogo(), this.f54125K1, C25727R.drawable.ic_group_head_item);
        }
        this.f54127L1.setText(this.f54205q.getGroup().getName());
        if (this.f54205q.getGroup().isShowTopicCount()) {
            this.f54129M1.setText(this.f54205q.getGroup().getS_topicCount2() + "帖子");
        }
        if (this.f54205q.getGroup().isShowMemberCount()) {
            this.f54131N1.setText(this.f54205q.getGroup().getS_memCount2() + "人");
        }
        if (this.f54205q.getGroup().getStatus_join() == 0) {
            this.f54133O1.setVisibility(0);
            this.f54133O1.setBackgroundResource(C8207R.drawable.topic_title_jion);
        } else if (this.f54205q.getGroup().getStatus_join() == 1) {
            this.f54133O1.setVisibility(8);
        }
    }

    /* renamed from: tf */
    public final void m59916tf(TopicBody pTopicBody, Topic pTopic) {
        if (pTopicBody != null) {
            List<TopicTagsBodyInfo> label = pTopicBody.getLabel();
            if (pTopic == null || label == null || label.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (!arrayList.isEmpty()) {
                arrayList.clear();
            }
            for (int i11 = 0; i11 < label.size(); i11++) {
                TopicTagsBodyInfo topicTagsBodyInfo = label.get(i11);
                if (topicTagsBodyInfo != null) {
                    TopicTagsInfo topicTagsInfo = new TopicTagsInfo();
                    topicTagsInfo.setName(topicTagsBodyInfo.getName());
                    topicTagsInfo.setUuid(topicTagsBodyInfo.getUuid());
                    arrayList.add(topicTagsInfo);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            pTopic.setLabel(arrayList);
        }
    }

    @Subscribe
    public void updateTopicBodyLable(C40748k event) {
        if (event != null) {
            List<TopicTagsInfo> list = event.f148403a;
            if (list == null || list.isEmpty()) {
                this.f54202p.setCircleLabel(new ArrayList());
                return;
            }
            Group group = this.f54202p;
            if (group != null) {
                group.setCircleLabel(list);
            }
        }
    }

    /* renamed from: vc */
    public final void m59918vc(String reason) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(reason)) {
            map.put(C8560b.f28065B, reason);
        }
        this.f54104C.m61674t(this.f54202p.getId(), String.valueOf(this.f54205q.getId()), map, this.f54202p.getBbsid()).observe(this, new C15499u0());
    }

    /* renamed from: vd */
    public boolean m59919vd() {
        return this.f54134P;
    }

    /* renamed from: ve */
    public final void m59920ve(Topic topic) {
        if (topic == null) {
            return;
        }
        this.f54154X0.setVisibility(0);
        getLoaderManager().destroyLoader(65287);
        String strM87128k7 = C21883s.m87128k7(AccountManager.m97946E().m97969F().getPuid(), topic.getUuid(), topic.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87128k7);
        getLoaderManager().initLoader(65287, bundle, new C15485p2(this, null));
    }

    /* renamed from: wc */
    public final void m59921wc(int type, Intent data) {
        String stringExtra = data.getStringExtra("reasonName");
        if (type == 1) {
            m59918vc(stringExtra);
            return;
        }
        TopicReply topicReply = this.f54100A2;
        if (topicReply != null) {
            m59923xc(topicReply, stringExtra);
        }
    }

    /* renamed from: wd */
    public boolean m59922wd() {
        return this.f54128M;
    }

    /* renamed from: xc */
    public final void m59923xc(TopicReply reply, String reason) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(reason)) {
            map.put(C8560b.f28065B, reason);
        }
        this.f54104C.m61675u(Long.valueOf(this.f54205q.getId()), String.valueOf(reply.getId()), map, this.f54202p.getBbsid()).observe(this, new C15496t0(reply));
    }

    /* renamed from: xd */
    public final boolean m59924xd() {
        int i11 = this.f54181i;
        return i11 == C10883e.f36894z0 || i11 == C10883e.f36892y0;
    }

    /* renamed from: yc */
    public final void m59926yc(Topic topic) {
        if (topic == null) {
            return;
        }
        if (this.f54181i == C10883e.f36894z0) {
            this.f54224w1 = this.f54221v1.m61694e("", topic.getUuid() + "");
        } else {
            this.f54224w1 = this.f54221v1.m61693d("", topic.getUuid() + "");
        }
        this.f54224w1.observe(this, new C15445f2());
    }

    /* renamed from: yd */
    public boolean m59927yd() {
        return this.f54181i == 7;
    }

    /* renamed from: zd */
    public boolean m59928zd() {
        return this.f54181i == 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ce */
    public void m59618Ce() {
        C11603x.m44687f().m44693h(this.f54168c0).observe(this, new C15486q());
    }

    /* renamed from: De */
    private void m59623De(final Attachment attachment) {
        C10365p.m39541a(getContext(), new C15431c0(attachment));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ec */
    public void m59627Ec() {
        C11603x.m44687f().m44688b(this.f54168c0).observe(this, new C15489r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jd */
    public void m59644Jd() {
        m59849Ke();
        m59654Ld();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qe */
    public void m59673Qe(int id2) throws Resources.NotFoundException {
        Drawable drawable = getResources().getDrawable(id2);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f54115F1.setCompoundDrawables(null, null, drawable, null);
            this.f54115F1.setCompoundDrawablePadding(20);
        }
    }

    /* renamed from: Rc */
    private void m59677Rc() {
        C11559b.m44301l(getContext()).m44307k(AccountManager.m97946E().m97969F().getPuid(), this.f54202p.getBbsid()).observe(getViewLifecycleOwner(), new C15422a());
    }

    /* renamed from: Te */
    private void m59686Te(String uuid, long topicId) {
        try {
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            try {
                this.f54173e1.setOnOptionListener(new C15484p1(classCastScreenManagerM101093h, uuid, topicId));
                this.f54173e1.setOnWordCloudListener(new C15488q1(classCastScreenManagerM101093h));
                if (classCastScreenManagerM101093h.m101129m() == 1) {
                    this.f54173e1.setShowWord(m59840Gd(this.f54202p));
                } else {
                    this.f54173e1.m101358w(false);
                }
                if (m59917ud(this.f54202p) && this.f54202p.getGroupAuth() != null && this.f54202p.getGroupAuth().getAddMem() != 1 && this.f54167b2) {
                    m59730dd(0, false, -1);
                }
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: bd */
    private void m59719bd(String mActiveId) {
        C11603x.m44687f().m44692g(mActiveId).observe(this, new C15458j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fd */
    public void m59739fd(Result data) {
        if (data.getStatus() == 1) {
            this.f54216t2 = 2;
            EventBus.getDefault().post(new C32548f(this.f54216t2));
            m59806ue();
            m59798sf(true);
            return;
        }
        C6518a.m23606k(getContext(), data.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gd */
    public void m59744gd(Result data) throws Resources.NotFoundException {
        if (data.getStatus() == 1) {
            try {
                ArrayList<TopicClassItem> arrayList = (ArrayList) C41243d.m166798a().m107936s(new JSONObject(data.getRawData()).optJSONObject("data").optString("multiClassesActives"), new C15466l().m2969g());
                this.f54158Y1 = arrayList;
                if (arrayList != null && arrayList.size() > 0) {
                    for (int i11 = 0; i11 < this.f54158Y1.size(); i11++) {
                        TopicClassItem topicClassItem = this.f54158Y1.get(i11);
                        if (topicClassItem != null) {
                            topicClassItem.setbName(topicClassItem.getClassName());
                            topicClassItem.setbId(i11);
                            if (C26117w.m106852d(this.f54168c0, String.valueOf(topicClassItem.getAid()))) {
                                this.f54164a2 = topicClassItem;
                                m59863Re(topicClassItem.getClassName());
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hd */
    public void m59748hd(Result data) {
        if (data.getStatus() == 1) {
            this.f54216t2 = 1;
            EventBus.getDefault().post(new C32548f(this.f54216t2));
            m59806ue();
            m59798sf(false);
            return;
        }
        C6518a.m23606k(getContext(), data.getMessage()).m23623s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n9 */
    public static /* synthetic */ void m59771n9(C32518b c32518b) {
        T t11;
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((TData) t11).getResult() == 1) {
            C6335d.m22919d().mo22909i(f54093j3, "fetchUserStatisticCount success");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ne */
    public void m59775ne() {
        List<String> listM59693Vc = m59693Vc();
        C2978c c2978c = new C2978c();
        c2978c.m4397b(getContext(), listM59693Vc);
        TopicReplyAdapterNew topicReplyAdapterNew = this.f54098A;
        if (topicReplyAdapterNew != null && topicReplyAdapterNew.m60378a2() != null) {
            c2978c.m4409n(this.f54098A.m60378a2(), 8388693, (int) C6514d.m23592a(getContext(), 5.0f), (int) C6514d.m23592a(getContext(), 1.0f));
        }
        c2978c.m4405j(new C15502v0(c2978c));
    }

    /* renamed from: nf */
    private void m59776nf(TopicBody topicBody, Topic topic) {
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
        topic.setIsDataTrack(topicBody.getIsDataTrack());
        topic.addDataTrackToAttachemt();
        topic.setQuoteInfo(topicBody.getQuoteInfo());
        m59916tf(topicBody, topic);
        topic.setMyReplysCount(topicBody.getMyReplysCount());
        topic.setUserTitles(topicBody.getUserTitles());
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m59777o9(TopicBodyFragmentNew topicBodyFragmentNew, List list) {
        topicBodyFragmentNew.m59888hc(list);
        topicBodyFragmentNew.f54222v2.m102709u();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p9 */
    public static /* synthetic */ void m59781p9(TopicBodyFragmentNew topicBodyFragmentNew, C32518b c32518b) {
        T t11;
        Group group;
        TextView textView;
        String string;
        topicBodyFragmentNew.getClass();
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((TData) t11).getResult() == 1 && (group = (Group) ((TData) c32518b.f125855c).getData()) != null && (textView = topicBodyFragmentNew.f54147V) != null && textView.getHint() != null) {
            C6335d.m22919d().mo22909i(f54093j3, "loadGroup 2args group success");
            topicBodyFragmentNew.f54202p = group;
            Topic topic = topicBodyFragmentNew.f54205q;
            if (topic != null) {
                topic.setGroup(group);
            }
            if (C26117w.m106867s(topicBodyFragmentNew.f54147V.getHint().toString())) {
                string = topicBodyFragmentNew.getString(C8207R.string.topic_review);
            } else {
                string = topicBodyFragmentNew.f54147V.getHint().toString();
            }
            topicBodyFragmentNew.m59844He(string);
        }
    }

    /* renamed from: pc */
    private void m59784pc(TopicReply topicReply, List<TopicReply> topicReplies) {
        TopicReply next;
        for (TopicReply topicReply2 : topicReplies) {
            List<TopicReply> second_data = topicReply2.getSecond_data();
            if (topicReply2.getId() != this.f54139R.getId() && second_data != null) {
                Iterator<TopicReply> it = second_data.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next.getId() == this.f54139R.getId()) {
                        topicReply2.setExpend(true);
                        break;
                    }
                }
                next = topicReply2;
            } else {
                next = topicReply2;
            }
            if (next.getId() == this.f54139R.getId()) {
                if (!next.equals(topicReply2)) {
                    TopicReply topicReply3 = new TopicReply();
                    topicReply3.setReplyToUid(this.f54139R.getCreater_id());
                    topicReply3.setReplyToName(this.f54139R.getCreater_name());
                    topicReply3.setReplyToPuid(this.f54139R.getCreaterPuid());
                    topicReply.setReplyTo(topicReply3);
                }
                if (topicReply2.getSecond_data() == null) {
                    topicReply2.setSecond_data(new ArrayList());
                }
                topicReply2.getSecond_data().add(topicReply);
                return;
            }
        }
    }

    /* renamed from: qd */
    private void m59789qd() {
        View viewInflate = View.inflate(getContext(), C25727R.layout.search_bar_normal, null);
        this.f54163a1 = viewInflate;
        viewInflate.setOnClickListener(new ViewOnClickListenerC15462k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qe */
    public void m59790qe(TopicReply reply) {
        String strM86844R;
        if (CommonUtils.isFastClick()) {
            return;
        }
        this.f54105C0.destroyLoader(13);
        if (reply.getIsPraise() == 0) {
            strM86844R = C21883s.m86869Sa(AccountManager.m97946E().m97969F().getPuid(), reply.getUuid(), this.f54202p.getBbsid());
        } else {
            strM86844R = C21883s.m86844R(AccountManager.m97946E().m97969F().getPuid(), reply.getUuid(), this.f54202p.getBbsid());
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86844R);
        this.f54105C0.initLoader(13, bundle, new C15473m2(reply));
    }

    /* renamed from: we */
    private void m59813we(Resource resource) {
        C21593y.m85393s(getActivity(), resource, new C15497t1());
    }

    /* renamed from: He */
    public final void m59844He(String text) {
        Group group;
        C6335d.m22919d().mo22905d(f54093j3, "setBrowseModePanel text=" + text);
        Group group2 = this.f54202p;
        if (group2 != null && group2.getSign_ban() == 1 && !m59831Cd()) {
            this.f54147V.setHint(getString(C8207R.string.pcenter_groupsetting_browseMode_textnotreply));
            this.f54147V.setOnClickListener(null);
            this.f54118H.setOnClickListener(null);
            this.f54120I.setOnClickListener(this);
            this.f54120I.setCompoundDrawablesWithIntrinsicBounds(this.f54208r.getResources().getDrawable(C8207R.drawable.dynamic_prise), (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        if (!m59831Cd() && (group = this.f54202p) != null && group.getReplyNeedCheck() == 1) {
            this.f54147V.setHint("评论由管理员审核可见");
        } else {
            this.f54147V.setHint(text);
        }
        this.f54147V.setOnClickListener(this);
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        if (!TextUtils.isEmpty(keyword)) {
            m59859Pd(keyword);
        }
    }

    /* renamed from: Ne */
    public void m59855Ne(int state) {
        if (isAdded()) {
            if (state == 0) {
                this.f54120I.setCompoundDrawablesWithIntrinsicBounds(this.f54208r.getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                this.f54120I.setCompoundDrawablesWithIntrinsicBounds(this.f54208r.getResources().getDrawable(C8207R.drawable.bar_praised), (Drawable) null, (Drawable) null, (Drawable) null);
            }
            if (!this.f54213s2.isShowPraiseCount()) {
                this.f54122J.setVisibility(8);
            } else {
                this.f54122J.setText(this.f54213s2.getS_praiseCount2());
                this.f54122J.setVisibility(0);
            }
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: S7 */
    public void mo29527S7(List<String> imageUrl, int position, int[] downloadArr) {
        m59883df(position, imageUrl, downloadArr);
    }

    /* renamed from: Td */
    public final void m59867Td() {
        if (!isAdded()) {
            return;
        }
        if (this.f54181i == 14) {
            m59869Ud();
            return;
        }
        HashMap map = new HashMap();
        map.put(C21091c.f77346c, this.f54220v.getOrders() + "");
        if (m59837Fd() && this.f54174e2 != null) {
            map.put("tag", "" + C14531c.m56031d(this.f54174e2));
        }
        try {
            this.f54104C.m61637H(Long.valueOf(this.f54205q.getId()), this.f54205q.getUuid(), this.f54145U, map, this.f54202p.getBbsid()).observe(getViewLifecycleOwner(), new C15426b());
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f54093j3, e11);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: U3 */
    public void mo29537U3(String html, int centerX, int y11) {
        if (System.currentTimeMillis() - this.f54170c2 < 500 || this.f54190l.getState() != RefreshState.None) {
            return;
        }
        int scale = (int) (this.f54101B.getScale() * y11);
        this.f54101B.getLocationOnScreen(new int[2]);
        int iM23592a = (int) ((scale + r0[1]) - C6514d.m23592a(this.f54208r, 40.0f));
        if (iM23592a < 0) {
            iM23592a = 0;
        }
        this.f54160Z0 = C17351f.m67363A(this.f54101B, html, centerX, iM23592a, this.f54208r);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V5 */
    public void mo29544V5(Attachment attachment, int y11, String id2) {
        if (System.currentTimeMillis() - this.f54170c2 < 500 || this.f54190l.getState() == RefreshState.Refreshing) {
            return;
        }
        this.f54159Z.post(new RunnableC15513z(y11, attachment));
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailWebView.InterfaceC18856b
    /* renamed from: W0 */
    public boolean mo59873W0() {
        return !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f54205q.getCreate_puid());
    }

    /* renamed from: Wd */
    public final void m59875Wd() {
        C0154g.m872b().m875d(getContext(), this.f54205q.getUuid(), 1, this.f54202p.getBbsid()).observe(this, new C15480o1());
    }

    /* renamed from: ed */
    public final void m59884ed(Result data) {
        if (data.getStatus() == 1) {
            if (!isAdded()) {
                return;
            }
            m59887ge();
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putParcelable("topic", this.f54205q);
            intent.putExtras(bundle);
            getActivity().setResult(-1, intent);
            getActivity().finish();
        }
        C6518a.m23606k(this.f54208r, data.getMessage()).m23623s();
    }

    /* renamed from: ge */
    public final void m59887ge() {
        EventBus.getDefault().post(new C40753p(this.f54205q, C40753p.f148411j));
        EventBus.getDefault().post(new C40753p());
    }

    /* renamed from: he */
    public final void m59889he() {
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        int iM101129m = classCastScreenManagerM101093h.m101129m();
        if (iM101129m == 1) {
            this.f54173e1.setVisibility(0);
            TopicBody topicBody = this.f54213s2;
            if (topicBody != null) {
                classCastScreenManagerM101093h.m101113R(topicBody.getUuid(), this.f54213s2.getId(), 1);
                m59686Te(this.f54213s2.getUuid(), this.f54213s2.getId());
            }
            C8162a.m31304d(getActivity(), this.f54219u2);
        } else {
            this.f54173e1.setVisibility(8);
        }
        if (m59780oc() && iM101129m == 1) {
            this.f54162a0.beginRunning();
        }
    }

    /* renamed from: jd */
    public final void m59891jd(View topivDetailView) throws Resources.NotFoundException {
        EventBus.getDefault().register(this);
        initView(topivDetailView);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: k6 */
    public void mo29600k6(String html, int y11, String src, int positon) {
        int i11;
        if (System.currentTimeMillis() - this.f54170c2 < 500 || this.f54190l.getState() != RefreshState.None) {
            return;
        }
        int scale = (int) (this.f54101B.getScale() * y11);
        this.f54101B.getLocationOnScreen(new int[2]);
        int iM23592a = (int) ((scale + r11[1]) - C6514d.m23592a(this.f54208r, 40.0f));
        if (iM23592a < 0) {
            i11 = 0;
        } else {
            i11 = iM23592a;
        }
        this.f54160Z0 = C17351f.m67379o(this.f54101B, html, src, i11, false, this.f54208r, new C15423a0());
    }

    /* renamed from: ke */
    public final void m59894ke(String topicLabel) {
        if (!C26115u.m106829l(topicLabel)) {
            TopicLabelArray topicLabelArray = (TopicLabelArray) C0133a.m637b(topicLabel, TopicLabelArray.class);
            C14125v.m54303r(this.f54208r, this.f54202p.getId(), topicLabelArray.getName(), topicLabelArray);
        }
    }

    /* renamed from: le */
    public void m59896le(String userId, String puid) {
        Intent intentM101055b = C24702w.m101055b(getContext(), puid, userId);
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getArguments().getParcelable("clazzData");
        if (chatCourseInfo != null) {
            intentM101055b.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM101055b.putExtra("clazzData", chatCourseInfo);
        }
        startActivityForResult(intentM101055b, 65281);
    }

    @Subscribe
    public void loadBodyData(C40747j event) {
        m59871Vd(event.m165596a());
    }

    @Subscribe
    public void loadJsUiData(C40750m event) {
        m59906qf();
    }

    @Subscribe
    public void loadTopicListData(C40753p event) {
        m59644Jd();
    }

    @Subscribe
    public void loadTopicReplyData(C40751n event) {
        m59849Ke();
        this.f54098A.m60388k2(8);
        m59867Td();
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        super.mo29607m9();
        TopicReplyEditorFragment topicReplyEditorFragment = this.f54188k1;
        if (topicReplyEditorFragment != null) {
            topicReplyEditorFragment.m56329Aa();
        }
    }

    /* renamed from: mc */
    public final void m59898mc(Topic topic) {
        if (isAdded()) {
            CustomerDialog customerDialog = new CustomerDialog(this.f54208r);
            customerDialog.m24858C(getResources().getString(C8207R.string.topic_recover_remind_));
            customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC15429b2(customerDialog));
            customerDialog.m24869N(getString(C8207R.string.common_recovery), new DialogInterfaceOnClickListenerC15433c2(topic));
            customerDialog.show();
        }
    }

    /* renamed from: of */
    public final void m59902of() {
        EventBus.getDefault().post(new C15935u2(this.f54205q, true));
        if (!this.f54215t1) {
            m59870Ue(false);
        }
        if (!this.f54230y1.getPreloadWebView().m4674x()) {
            this.f54230y1.getPreloadWebView().m4675y();
        } else {
            this.f54215t1 = true;
            m59909rf();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        C7988k0 c7988k0;
        Bundle bundleExtra;
        Bundle extras;
        super.onActivityResult(requestCode, resultCode, data);
        if (isAdded()) {
            if (requestCode == 65282) {
                if (resultCode == -1 && data != null) {
                    if (this.f54181i == C10883e.f36892y0) {
                        m59887ge();
                        this.f54208r.finish();
                        return;
                    }
                    Topic topic = (Topic) data.getParcelableExtra("topic");
                    if (topic != null) {
                        this.f54205q = topic;
                        this.f54213s2 = topic.getTopicBody();
                        this.f54187k = true;
                        C14108f0.m54197h().m54208H(this.f54205q);
                        EventBus.getDefault().post(new C15935u2(this.f54205q, true));
                        return;
                    }
                    return;
                }
                return;
            }
            if (requestCode == 65446) {
                m59915te(true);
                return;
            }
            if (requestCode == 65281) {
                m59915te(true);
                return;
            }
            if (requestCode == 65285) {
                if (resultCode == -1 && data != null) {
                    TopicReply topicReply = (TopicReply) data.getParcelableExtra("reply");
                    if (topicReply != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(topicReply);
                        m59764lc(arrayList);
                        LastReply lastReply = new LastReply();
                        lastReply.setUid(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
                        lastReply.setName(AccountManager.m97946E().m97969F().getName());
                        lastReply.setNick(AccountManager.m97946E().m97969F().getNick());
                        lastReply.setReplyId(topicReply.getId());
                        lastReply.setTime(System.currentTimeMillis());
                        lastReply.setContent(topicReply.getContentTag());
                        this.f54205q.setLastReply(lastReply);
                        TopicReply topicReply2 = this.f54141S;
                        if (topicReply2 == null) {
                            this.f54107C2 = -1;
                            TopicReply topicReply3 = this.f54139R;
                            if (topicReply3 == null) {
                                topicReply.setParent_id(-1L);
                                this.f54214t.add(topicReply);
                                TopicBody topicBody = this.f54213s2;
                                if (topicBody != null) {
                                    topicBody.setReply_count(topicBody.getReply_count() + 1);
                                    this.f54213s2.addS_replycount(1);
                                }
                                EventBus.getDefault().post(new C40750m());
                                this.f54107C2 = this.f54214t.size() - 1;
                            } else if (topicReply3.getTop() != 1) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.addAll(this.f54217u);
                                arrayList2.addAll(this.f54214t);
                                m59784pc(topicReply, arrayList2);
                            }
                        } else {
                            topicReply2.setContent(topicReply.getContent());
                            this.f54141S.setImg_data(topicReply.getImg_data());
                            this.f54141S.setUpdateText(topicReply.getUpdateText());
                            this.f54141S.setAtTo(topicReply.getAtTo());
                            if (topicReply.getAttachment() != null && topicReply.getAttachment().size() > 0) {
                                this.f54141S.setAttachment(topicReply.getAttachment());
                            }
                            this.f54141S = null;
                        }
                        this.f54139R = null;
                        m59915te(true);
                        EventBus.getDefault().post(new C15935u2(this.f54205q, true));
                        m59838Fe(this.f54107C2);
                    } else {
                        return;
                    }
                } else {
                    this.f54141S = null;
                    this.f54139R = null;
                }
                int iM101129m = ClassCastScreenManager.m101093h().m101129m();
                if (m59780oc() && iM101129m == 1) {
                    this.f54162a0.sendMessage();
                }
                C14108f0.m54197h().m54208H(this.f54205q);
                return;
            }
            if (requestCode == 65447 && resultCode == -1) {
                if (data != null && (extras = data.getExtras()) != null) {
                    extras.getInt("isNeedFush");
                    Topic topic2 = (Topic) extras.getParcelable("needFulsh");
                    ArrayList parcelableArrayList = extras.getParcelableArrayList("folderList");
                    if (parcelableArrayList != null && parcelableArrayList.size() != this.f54226x.size()) {
                        this.f54226x.clear();
                        this.f54226x.addAll(parcelableArrayList);
                        this.f54111E = true;
                    }
                    if (topic2 != null) {
                        this.f54223w.add(topic2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (requestCode == 65448 && resultCode == -1) {
                if (data != null && (bundleExtra = data.getBundleExtra("args")) != null) {
                    boolean z11 = bundleExtra.getBoolean("isDeleteTopicOnSearch", false);
                    boolean z12 = bundleExtra.getBoolean("isUpdate", false);
                    if (z11) {
                        this.f54208r.onBackPressed();
                    }
                    if (z12) {
                        EventBus.getDefault().post(new C40747j(0));
                        return;
                    }
                    return;
                }
                return;
            }
            if (requestCode == 65449) {
                m59726ce();
                return;
            }
            if (requestCode == 886) {
                if (resultCode == -1 && data != null) {
                    long longExtra = data.getLongExtra("playTime", 0L);
                    String stringExtra = data.getStringExtra("cid");
                    long j11 = longExtra / 1000;
                    if (j11 > 0 && !C26117w.m106867s(stringExtra) && (c7988k0 = this.f54108D) != null) {
                        c7988k0.m30300h0(stringExtra, (int) j11);
                        return;
                    }
                    return;
                }
                return;
            }
            if (requestCode == 65289) {
                if (resultCode == -1) {
                    C6518a.m23606k(this.f54208r, "保存成功").m23623s();
                    return;
                }
                return;
            }
            if (requestCode == 4072) {
                if (resultCode == -1 && data != null) {
                    m59921wc(1, data);
                    return;
                }
                return;
            }
            if (requestCode == 4073) {
                if (resultCode == -1 && data != null) {
                    m59921wc(2, data);
                    return;
                }
                return;
            }
            if (requestCode == 123123 && resultCode == -1) {
                m59849Ke();
                m59867Td();
            }
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context activity) {
        super.onAttach(activity);
        if (getActivity() != null) {
            this.f54208r = getActivity();
        }
        this.f54157Y0 = getArguments();
        C7694k c7694k = new C7694k(activity);
        this.f54185j1 = c7694k;
        c7694k.m29276k(this);
        this.f54203p1 = new C18548p();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (C25087b.m102808a()) {
            return false;
        }
        C17377s c17377s = this.f54099A1;
        if (c17377s != null && !c17377s.m67640c()) {
            return false;
        }
        f54090g3 = true;
        TopicReplyEditorFragment topicReplyEditorFragment = this.f54188k1;
        if (topicReplyEditorFragment == null || !topicReplyEditorFragment.isAdded()) {
            return true;
        }
        return this.f54188k1.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            this.f54208r.onBackPressed();
        } else if (id2 == C8207R.id.btn_smilies) {
            m59730dd(3, false, -1);
        } else if (id2 == C8207R.id.btnSelectImage) {
            m59730dd(1, false, -1);
        } else if (id2 == C8207R.id.btnPraise) {
            C35164d.m139658h(6);
            m59901oe();
        } else if (id2 == C8207R.id.btnShare) {
            m59701Xe();
        } else if (id2 == C8207R.id.etReplyText) {
            m59730dd(0, false, -1);
        } else if (id2 == C8207R.id.reply_bg) {
            TopicReplyEditorFragment topicReplyEditorFragment = this.f54188k1;
            if (topicReplyEditorFragment != null) {
                topicReplyEditorFragment.onBackPressed();
            }
        } else if (id2 == C8207R.id.btnRight2) {
            m59701Xe();
        } else if (id2 == C8207R.id.btn_Left) {
            this.f54208r.onBackPressed();
        } else if (id2 != C8207R.id.iv_logo && id2 != C8207R.id.tv_title && id2 != C8207R.id.tv_num_post && id2 != C8207R.id.tv_num_people) {
            if (id2 == C8207R.id.tv_addedStatus) {
                Topic topic = this.f54205q;
                if (topic != null && topic.getGroup() != null) {
                    if (this.f54205q.getGroup().getStatus_join() == 0) {
                        m59817y(this.f54205q.getGroup());
                    } else {
                        this.f54205q.getGroup().getStatus_join();
                    }
                }
            } else if (id2 == C8207R.id.rl_bt_shared) {
                m59701Xe();
            }
        } else {
            Topic topic2 = this.f54205q;
            if (topic2 != null && topic2.getGroup() != null) {
                C14125v.m54295j(this.f54208r, this.f54205q.getGroup());
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws Resources.NotFoundException {
        CurrentUserAuth currentUserAuthM66321e;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f54229y = new C16694s1(this.f54208r, this.f54232z);
        this.f54105C0 = getLoaderManager();
        this.f54153X = C24207u.m98746M(this.f54208r);
        this.f54104C = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        this.f54221v1 = (TopicRecycleViewModel) new ViewModelProvider(this).get(TopicRecycleViewModel.class);
        this.f54218u1 = (GroupModel) new ViewModelProvider(this).get(GroupModel.class);
        if (this.f54157Y0 == null) {
            C6518a.m23606k(this.f54208r, "获取话题正文失败").m23623s();
            this.f54208r.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        if (isAdded() && (currentUserAuthM66321e = C17116d.m66319d().m66321e()) != null && currentUserAuthM66321e.getRole() == 1) {
            this.f54137Q = true;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topic_body_new, container, false);
        m59891jd(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.f54213s2 != null) {
            int iM59753id = m59753id();
            if (iM59753id != -1) {
                ClassCastScreenManager.m101093h().m101141y(2, C21883s.m86739J8(((TopicReply) this.f54098A.getItem(iM59753id)).getUuid()));
            }
            ClassCastScreenManager.m101093h().m101113R(this.f54213s2.getUuid(), this.f54213s2.getId(), 0);
        }
        HandlerC15477n2 handlerC15477n2 = this.f54162a0;
        if (handlerC15477n2 != null) {
            handlerC15477n2.stop();
        }
        C16694s1 c16694s1 = this.f54229y;
        if (c16694s1 != null) {
            c16694s1.m64790p();
        }
        EventBus.getDefault().unregister(this);
        C7694k c7694k = this.f54185j1;
        if (c7694k != null) {
            c7694k.mo29272c();
            this.f54185j1.m29276k(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        NoteDetailHeaderView noteDetailHeaderView;
        C25087b.m102814i(getContext());
        AttDomHelper attDomHelper = this.f54222v2;
        if (attDomHelper != null) {
            attDomHelper.m102702n();
        }
        NoteDetailHeaderView noteDetailHeaderView2 = this.f54230y1;
        if (noteDetailHeaderView2 != null && noteDetailHeaderView2.getPreloadWebView().m4667n() == getActivity() && (noteDetailHeaderView = this.f54230y1) != null) {
            noteDetailHeaderView.getPreloadWebView().m4666m(getActivity());
        }
        super.onDestroyView();
        C20402p.m80783c().m80784a();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C25087b.m102812g();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        View view;
        NBSFragmentSession.fragmentResumeBegin(this);
        C6335d.m22919d().mo22905d(f54093j3, "onResume");
        super.onResume();
        if (f54090g3 && (view = this.f54154X0) != null && view.getVisibility() == 0) {
            this.f54154X0.setVisibility(8);
        }
        m59658Md();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        Group group;
        super.onViewCreated(view, savedInstanceState);
        if (!C40551a.m164958a(getContext())) {
            C37911g.m155910D(requireContext()).m155927l(getViewLifecycleOwner(), this.f54234z2);
            C37911g.m155910D(requireContext()).m155929n(getViewLifecycleOwner(), this.f54231y2);
        }
        if (this.f54178g2 <= 0 && (group = this.f54202p) != null) {
            m59666Oe(group.getReplyListOrderType());
        }
        m59765ld();
    }

    /* renamed from: se */
    public final void m59912se(int type) {
        boolean z11;
        m59836Fc();
        this.f54098A.m60401x2(this.f54205q);
        TopicReplyAdapterNew topicReplyAdapterNew = this.f54098A;
        if (ClassCastScreenManager.m101093h().m101129m() == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        topicReplyAdapterNew.m60398u2(z11);
        if (this.f54214t.size() > 0) {
            this.f54098A.m60382e2(8);
        } else {
            this.f54098A.m60382e2(0);
        }
        if (type == 1) {
            m59885ee();
        } else {
            notifyDataSetChanged();
        }
        m59731de();
    }

    /* renamed from: te */
    public final void m59915te(boolean isNotifyChanged) {
        m59836Fc();
        this.f54098A.m60401x2(this.f54205q);
        TopicReplyAdapterNew topicReplyAdapterNew = this.f54098A;
        boolean z11 = true;
        if (ClassCastScreenManager.m101093h().m101129m() != 1) {
            z11 = false;
        }
        topicReplyAdapterNew.m60398u2(z11);
        if (this.f54214t.size() > 0) {
            this.f54098A.m60382e2(8);
        } else {
            this.f54098A.m60382e2(0);
        }
        if (!this.f54167b2 && isNotifyChanged) {
            notifyDataSetChanged();
        }
        m59731de();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: u3 */
    public void mo29645u3(String url) {
        m59839Gc(url);
        C22799v0.m91519a(this.f54208r, url);
    }

    @Subscribe
    public void updateValidateMsg(C14131c0 event) {
        event.m54320a();
        if (event.m54321b() == 2) {
            m59662Nd();
        }
    }

    /* renamed from: xe */
    public final void m59925xe(TopicReply reply) {
        if (reply.getTop() == 1) {
            for (int i11 = 0; i11 < this.f54217u.size(); i11++) {
                TopicReply topicReply = this.f54217u.get(i11);
                if (topicReply.getId() == reply.getId()) {
                    this.f54217u.remove(i11);
                    m59915te(true);
                    return;
                }
                List<TopicReply> second_data = topicReply.getSecond_data();
                for (int i12 = 0; second_data != null && i12 < second_data.size(); i12++) {
                    if (topicReply.getSecond_data().get(i12).getId() == reply.getId()) {
                        second_data.remove(i12);
                        m59915te(true);
                        return;
                    }
                }
            }
            return;
        }
        for (int i13 = 0; i13 < this.f54214t.size(); i13++) {
            TopicReply topicReply2 = this.f54214t.get(i13);
            if (topicReply2.getId() == reply.getId()) {
                this.f54214t.remove(i13);
                m59915te(true);
                return;
            }
            List<TopicReply> second_data2 = topicReply2.getSecond_data();
            for (int i14 = 0; second_data2 != null && i14 < second_data2.size(); i14++) {
                if (topicReply2.getSecond_data().get(i14).getId() == reply.getId()) {
                    second_data2.remove(i14);
                    m59915te(true);
                    return;
                }
            }
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z5 */
    public void mo29666z5(String infor) {
        m59830Cc(infor);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: A6 */
    public void mo29457A6(String id2) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F2 */
    public void mo29473F2(AlbumItem albumItem) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F6 */
    public void mo29475F6(String classtime) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: Q6 */
    public void mo29518Q6(String json) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: R5 */
    public void mo29523R5(boolean status) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: S6 */
    public void mo29526S6(String json) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: T */
    public void mo29531T(String type) {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V3 */
    public void mo29543V3(int height) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: X */
    public void mo29549X(boolean hasContent) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b5 */
    public void mo29563b5(String text) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: e6 */
    public void mo29574e6(String json) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: f8 */
    public void mo29580f8(String title) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: j3 */
    public void mo29594j3(String data) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: l4 */
    public void mo29603l4(String data) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: n2 */
    public void mo29612n2(int y11) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: t8 */
    public void mo29640t8(int windowHeight) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z4 */
    public void mo29665z4(Attachment attachment) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: af */
    public void m59715af() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: B8 */
    public void mo29461B8() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: D3 */
    public void mo29467D3() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: N2 */
    public void mo29506N2() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V */
    public void mo29542V() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: a6 */
    public void mo29560a6() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b3 */
    public void mo29562b3() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: s4 */
    public void mo29634s4() {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: u6 */
    public void mo29646u6() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: w4 */
    public void mo29654w4() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F5 */
    public void mo29474F5(int firstY, int lastY) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: H3 */
    public void mo29484H3(ArrayList<OpenImage> images, int position) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: M2 */
    public void mo29502M2(Attachment attachment, String name) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: U5 */
    public void mo29538U5(int cursorPos, int windowHeight) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: g2 */
    public void mo29584g2(List<String> imageUrl, int position) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: j2 */
    public void mo29593j2(String ids, ArrayList<String> idList) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: o7 */
    public void mo29618o7(Attachment attachment, long mills) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z2 */
    public void mo29664z2(String url, String value) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: O */
    public void mo29510O(int time, String cid, String attachmentStr) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: y2 */
    public void mo29658y2(String btnName, String value, String value2) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: L4 */
    public void mo29498L4(String html, int y11, String src, int position, String id2) {
    }
}
