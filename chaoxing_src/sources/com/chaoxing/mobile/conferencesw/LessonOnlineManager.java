package com.chaoxing.mobile.conferencesw;

import af.C0139f;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import ax.C2815a;
import bw.C3030c;
import cg.C3190c;
import cg.InterfaceC3188a;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerCountDownDialog;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.chat.widget.FloatOnlineCourseView;
import com.chaoxing.mobile.chat.widget.FloatOnlineShareView;
import com.chaoxing.mobile.chat.widget.FloatWisdomView;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10807b;
import com.chaoxing.mobile.clouddisk.upload.CloudUploadConfig;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.service.CommonNotificationService;
import com.chaoxing.mobile.conferencehx.LessonMember;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.bean.AutoRecordTime;
import com.chaoxing.mobile.conferencesw.bean.C11277c;
import com.chaoxing.mobile.conferencesw.bean.CloudDiskScreenFile;
import com.chaoxing.mobile.conferencesw.bean.GroupMemberCount;
import com.chaoxing.mobile.conferencesw.bean.GroupSettingBean;
import com.chaoxing.mobile.conferencesw.bean.HelpMessage;
import com.chaoxing.mobile.conferencesw.bean.LessonGroup;
import com.chaoxing.mobile.conferencesw.bean.LessonGroupData;
import com.chaoxing.mobile.conferencesw.bean.LessonGroupMember;
import com.chaoxing.mobile.conferencesw.bean.MeetAuth;
import com.chaoxing.mobile.conferencesw.bean.MeetClass;
import com.chaoxing.mobile.conferencesw.bean.MeetExtend;
import com.chaoxing.mobile.conferencesw.bean.MeetForward;
import com.chaoxing.mobile.conferencesw.bean.MeetGroupInfo;
import com.chaoxing.mobile.conferencesw.bean.MeetGroupSetting;
import com.chaoxing.mobile.conferencesw.bean.MeetRecordData;
import com.chaoxing.mobile.conferencesw.bean.MeetRole;
import com.chaoxing.mobile.conferencesw.bean.MeetRoomBgData;
import com.chaoxing.mobile.conferencesw.bean.MeetingBean;
import com.chaoxing.mobile.conferencesw.bean.RaiseHandsPerson;
import com.chaoxing.mobile.conferencesw.bean.RecordData;
import com.chaoxing.mobile.conferencesw.bean.SnapShotImage;
import com.chaoxing.mobile.conferencesw.bean.TokenInfo;
import com.chaoxing.mobile.conferencesw.bean.ViolationPerson;
import com.chaoxing.mobile.conferencesw.view.FloatOnlineCourseMiniumVideoView;
import com.chaoxing.mobile.conferencesw.view.LessonOnlineControlDialog;
import com.chaoxing.mobile.conferencesw.viewmodel.ScreenMirroringStopActivity;
import com.chaoxing.mobile.conferenceys.C11442b;
import com.chaoxing.mobile.course.persistence.C11559b;
import com.chaoxing.mobile.course.screenRecorder.C11621e;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22794t;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26100f;
import com.fanzhou.util.C26103i;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.gson.C26863f;
import com.google.gson.C26941k;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack;
import com.rkcloud.data.AudioSpeakModel;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import de.C32518b;
import de.C32535s;
import eg.C32813c;
import eg.InterfaceC32814d;
import ga.C33328b;
import ge.AbstractC33340c;
import ie.C33960f;
import io.agora.rtc2.Constants;
import io.agora.rtc2.IRtcEngineEventHandler;
import io.agora.rtc2.video.SegmentationProperty;
import io.agora.rtc2.video.VirtualBackgroundSource;
import io.agora.rtm.ErrorInfo;
import io.agora.rtm.ResultCallback;
import io.agora.rtm.RtmChannelAttribute;
import io.agora.rtm.RtmChannelListener;
import io.agora.rtm.RtmChannelMember;
import io.agora.rtm.RtmChannelMemberCount;
import io.agora.rtm.RtmFileMessage;
import io.agora.rtm.RtmImageMessage;
import io.agora.rtm.RtmMessage;
import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.InterfaceC0113c;
import p1063wv.C41243d;
import p1084xf.C41385d;
import p1084xf.C41387f;
import p1084xf.C41388g;
import p1084xf.C41389h;
import p1084xf.C41390i;
import p1084xf.C41391j;
import p1084xf.C41393l;
import p1084xf.C41396o;
import p1084xf.C41397p;
import p1084xf.C41400s;
import p1084xf.C41401t;
import p1084xf.C41402u;
import p1084xf.C41403v;
import p1119yd.C41628a;
import p1136yw.C41784a;
import p1155zf.InterfaceC41931a;
import p514df.C32586y;
import p515dg.C32589a;
import p624he.C33627c;
import p638hy.C33716a;
import p678j9.C35095f;
import p678j9.C35109t;
import p684jg.C35147f;
import p693js.C35189c;
import p740le.C37446k;
import p808ob.InterfaceC38124a;
import p878q9.C39258a;
import p963tb.C40267b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import wf.C41201c;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LessonOnlineManager {

    /* renamed from: A2 */
    public static final int f37115A2 = 0;

    /* renamed from: B2 */
    public static final int f37116B2 = 1;

    /* renamed from: C2 */
    public static final String f37117C2 = "add";

    /* renamed from: D2 */
    public static final String f37118D2 = "del";

    /* renamed from: E2 */
    public static final int f37119E2 = 1;

    /* renamed from: F2 */
    public static final int f37120F2 = -1;

    /* renamed from: G2 */
    public static final int f37121G2 = 0;

    /* renamed from: H2 */
    public static final int f37122H2 = 1;

    /* renamed from: I1 */
    public static final String f37123I1 = "LessonOnlineManager";

    /* renamed from: I2 */
    public static final int f37124I2 = 2;

    /* renamed from: J1 */
    public static LessonOnlineManager f37125J1 = null;

    /* renamed from: J2 */
    public static final String f37126J2 = "KEY_FEEDBACK_TIP";

    /* renamed from: K1 */
    public static boolean f37127K1 = false;

    /* renamed from: L1 */
    public static int f37128L1 = 2000;

    /* renamed from: M1 */
    public static int f37129M1 = 3000;

    /* renamed from: N1 */
    public static int f37130N1 = 5000;

    /* renamed from: O1 */
    public static int f37131O1 = 3001;

    /* renamed from: P1 */
    public static int f37132P1 = 4001;

    /* renamed from: Q1 */
    public static int f37133Q1 = 5001;

    /* renamed from: R1 */
    public static int f37134R1 = 6001;

    /* renamed from: S1 */
    public static int f37135S1 = 7001;

    /* renamed from: T1 */
    public static final int f37136T1 = -1008;

    /* renamed from: U1 */
    public static final int f37137U1 = -2008;

    /* renamed from: V1 */
    public static final int f37138V1 = 1001;

    /* renamed from: W1 */
    public static final int f37139W1 = 10000;

    /* renamed from: X1 */
    public static final int f37140X1 = 10001;

    /* renamed from: Y1 */
    public static int f37141Y1 = 0;

    /* renamed from: Z1 */
    public static int f37142Z1 = 1;

    /* renamed from: a2 */
    public static int f37143a2 = 0;

    /* renamed from: b2 */
    public static int f37144b2 = 1;

    /* renamed from: c2 */
    public static int f37145c2 = 2;

    /* renamed from: d2 */
    public static int f37146d2 = 0;

    /* renamed from: e2 */
    public static int f37147e2 = 1;

    /* renamed from: f2 */
    public static int f37148f2 = 2;

    /* renamed from: g2 */
    public static int f37149g2 = 3;

    /* renamed from: h2 */
    public static int f37150h2 = 4;

    /* renamed from: i2 */
    public static int f37151i2 = 1;

    /* renamed from: j2 */
    public static final String f37152j2 = "sideScreen";

    /* renamed from: k2 */
    public static final String f37153k2 = "mainScreen";

    /* renamed from: l2 */
    public static PowerManager.WakeLock f37154l2 = null;

    /* renamed from: m2 */
    public static boolean f37155m2 = false;

    /* renamed from: n2 */
    public static String f37156n2 = "https://k.chaoxing.com/app/meetCompare/resultPage?uuid=%s";

    /* renamed from: o2 */
    public static String f37157o2 = "https://k.chaoxing.com/app/meetCompare/historyPage?uuid=%s";

    /* renamed from: p2 */
    public static String f37158p2 = "https://k.chaoxing.com/res/appeal/appeal.html?violationIdStr=%s";

    /* renamed from: q2 */
    public static boolean f37159q2 = false;

    /* renamed from: r2 */
    public static String f37160r2 = "ONLINE_COURSE_VIRTURE_BG";

    /* renamed from: s2 */
    public static String f37161s2 = "ONLINE_COURSE_MIRROR_MODE";

    /* renamed from: t2 */
    public static String f37162t2 = "ONLINE_COURSE_SCREEN_AUDIO";

    /* renamed from: u2 */
    public static boolean f37163u2 = false;

    /* renamed from: v2 */
    public static long f37164v2 = 0;

    /* renamed from: w2 */
    public static long f37165w2 = 0;

    /* renamed from: x2 */
    public static final long f37166x2 = 300000;

    /* renamed from: y2 */
    public static final String f37167y2 = "audio";

    /* renamed from: z2 */
    public static final String f37168z2 = "video";

    /* renamed from: A1 */
    public String f37171A1;

    /* renamed from: B */
    public AudioManager f37172B;

    /* renamed from: B0 */
    public CountDownTimer f37173B0;

    /* renamed from: B1 */
    public String f37174B1;

    /* renamed from: C0 */
    public ViolationPerson f37176C0;

    /* renamed from: C1 */
    public String f37177C1;

    /* renamed from: D0 */
    public MeetGroupSetting f37179D0;

    /* renamed from: E0 */
    public String f37182E0;

    /* renamed from: F0 */
    public CloudDiskScreenFile f37185F0;

    /* renamed from: F1 */
    public PopupWindow f37186F1;

    /* renamed from: G0 */
    public CloudDiskFile1 f37188G0;

    /* renamed from: H0 */
    public WebClient f37191H0;

    /* renamed from: J */
    public CustomerDialog f37195J;

    /* renamed from: K */
    public CustomerDialog f37197K;

    /* renamed from: O */
    public LessonGroupData f37205O;

    /* renamed from: Q */
    public TokenInfo f37209Q;

    /* renamed from: R */
    public MeetingBean f37211R;

    /* renamed from: T0 */
    public InterfaceC41931a f37216T0;

    /* renamed from: V */
    public TelephonyManager f37219V;

    /* renamed from: W */
    public MeetRecordData f37221W;

    /* renamed from: W0 */
    public String f37222W0;

    /* renamed from: Z */
    public MeetRecordData f37227Z;

    /* renamed from: a */
    public Context f37229a;

    /* renamed from: a1 */
    public String f37231a1;

    /* renamed from: c1 */
    public CountDownTimer f37237c1;

    /* renamed from: d */
    public FloatOnlineCourseView f37238d;

    /* renamed from: d0 */
    public C11282d f37239d0;

    /* renamed from: e */
    public FloatWisdomView f37241e;

    /* renamed from: e0 */
    public C11335n1 f37242e0;

    /* renamed from: f */
    public WindowManager f37244f;

    /* renamed from: g */
    public WindowManager.LayoutParams f37247g;

    /* renamed from: h */
    public UserStatusData f37250h;

    /* renamed from: h1 */
    public C10936a5 f37252h1;

    /* renamed from: l */
    public String f37262l;

    /* renamed from: m */
    public String f37265m;

    /* renamed from: m1 */
    public CustomerCountDownDialog f37267m1;

    /* renamed from: n */
    public String f37268n;

    /* renamed from: o */
    public String f37271o;

    /* renamed from: o0 */
    public String f37272o0;

    /* renamed from: p */
    public String f37274p;

    /* renamed from: p0 */
    public Timer f37275p0;

    /* renamed from: p1 */
    public CustomerDialog f37276p1;

    /* renamed from: q */
    public String f37277q;

    /* renamed from: r */
    public String f37280r;

    /* renamed from: r0 */
    public CustomerDialog f37281r0;

    /* renamed from: r1 */
    public FloatOnlineShareView f37282r1;

    /* renamed from: s1 */
    public boolean f37285s1;

    /* renamed from: t */
    public String f37286t;

    /* renamed from: t0 */
    public CountDownTimer f37287t0;

    /* renamed from: t1 */
    public boolean f37288t1;

    /* renamed from: u */
    public int f37289u;

    /* renamed from: v */
    public int f37292v;

    /* renamed from: v0 */
    public FloatOnlineCourseMiniumVideoView f37293v0;

    /* renamed from: w */
    public int f37295w;

    /* renamed from: w0 */
    public WindowManager.LayoutParams f37296w0;

    /* renamed from: x */
    public String f37298x;

    /* renamed from: x1 */
    public String f37300x1;

    /* renamed from: y1 */
    public String f37303y1;

    /* renamed from: z1 */
    public String f37306z1;

    /* renamed from: b */
    public List<InterfaceC10943b5> f37232b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public List<HelpMessage> f37235c = new ArrayList();

    /* renamed from: i */
    public FloatOnlineShareView.C10154d f37253i = new FloatOnlineShareView.C10154d(90, 160);

    /* renamed from: j */
    public int f37256j = -1;

    /* renamed from: k */
    public int f37259k = -1;

    /* renamed from: s */
    public int f37283s = f37146d2;

    /* renamed from: y */
    public int f37301y = -1;

    /* renamed from: z */
    public float f37304z = 1.0f;

    /* renamed from: A */
    public HandlerC10950c5 f37169A = new HandlerC10950c5(Looper.getMainLooper());

    /* renamed from: C */
    public List<RaiseHandsPerson> f37175C = Collections.synchronizedList(new ArrayList());

    /* renamed from: D */
    public List<RaiseHandsPerson> f37178D = Collections.synchronizedList(new ArrayList());

    /* renamed from: E */
    public List<RaiseHandsPerson> f37181E = Collections.synchronizedList(new ArrayList());

    /* renamed from: F */
    public MediatorLiveData<List<RaiseHandsPerson>> f37184F = new MediatorLiveData<>();

    /* renamed from: G */
    public MediatorLiveData<List<RaiseHandsPerson>> f37187G = new MediatorLiveData<>();

    /* renamed from: H */
    public MediatorLiveData<List<RaiseHandsPerson>> f37190H = new MediatorLiveData<>();

    /* renamed from: I */
    public boolean f37193I = false;

    /* renamed from: L */
    public int f37199L = 60;

    /* renamed from: M */
    public boolean f37201M = false;

    /* renamed from: N */
    public int f37203N = -1;

    /* renamed from: P */
    public MediatorLiveData<LessonGroupData> f37207P = new MediatorLiveData<>();

    /* renamed from: S */
    public boolean f37213S = false;

    /* renamed from: T */
    public AudioRoute f37215T = AudioRoute.AUDIO_ROUTE_SPEAKERPHONE;

    /* renamed from: U */
    public List<String> f37217U = Collections.synchronizedList(new ArrayList());

    /* renamed from: X */
    public final Map<Integer, Integer> f37223X = new ConcurrentHashMap();

    /* renamed from: Y */
    public int f37225Y = 0;

    /* renamed from: a0 */
    public int f37230a0 = 0;

    /* renamed from: b0 */
    public int f37233b0 = 0;

    /* renamed from: c0 */
    public int f37236c0 = 0;

    /* renamed from: f0 */
    public boolean f37245f0 = false;

    /* renamed from: g0 */
    public boolean f37248g0 = false;

    /* renamed from: h0 */
    public boolean f37251h0 = false;

    /* renamed from: i0 */
    public boolean f37254i0 = false;

    /* renamed from: j0 */
    public boolean f37257j0 = false;

    /* renamed from: k0 */
    public boolean f37260k0 = false;

    /* renamed from: l0 */
    public boolean f37263l0 = false;

    /* renamed from: m0 */
    public boolean f37266m0 = false;

    /* renamed from: n0 */
    public boolean f37269n0 = false;

    /* renamed from: q0 */
    public long f37278q0 = 0;

    /* renamed from: s0 */
    public int f37284s0 = 0;

    /* renamed from: u0 */
    public long f37290u0 = 0;

    /* renamed from: x0 */
    public int f37299x0 = -1;

    /* renamed from: y0 */
    public int f37302y0 = -1;

    /* renamed from: z0 */
    public boolean f37305z0 = false;

    /* renamed from: A0 */
    public List<SnapShotImage> f37170A0 = new ArrayList();

    /* renamed from: I0 */
    public MediatorLiveData<ViolationPerson> f37194I0 = new MediatorLiveData<>();

    /* renamed from: J0 */
    public boolean f37196J0 = false;

    /* renamed from: K0 */
    public String f37198K0 = null;

    /* renamed from: L0 */
    public String f37200L0 = null;

    /* renamed from: M0 */
    public String f37202M0 = null;

    /* renamed from: N0 */
    public String f37204N0 = null;

    /* renamed from: O0 */
    public boolean f37206O0 = false;

    /* renamed from: P0 */
    public boolean f37208P0 = false;

    /* renamed from: Q0 */
    public boolean f37210Q0 = false;

    /* renamed from: R0 */
    public int f37212R0 = 0;

    /* renamed from: S0 */
    public int f37214S0 = 0;

    /* renamed from: U0 */
    public String f37218U0 = "";

    /* renamed from: V0 */
    public final Handler f37220V0 = new HandlerC10930a(Looper.getMainLooper());

    /* renamed from: X0 */
    public ConcurrentHashMap<String, GroupSettingBean> f37224X0 = new ConcurrentHashMap<>();

    /* renamed from: Y0 */
    public volatile boolean f37226Y0 = false;

    /* renamed from: Z0 */
    public boolean f37228Z0 = false;

    /* renamed from: b1 */
    public BlockingQueue<Integer> f37234b1 = new ArrayBlockingQueue(10);

    /* renamed from: d1 */
    public volatile boolean f37240d1 = false;

    /* renamed from: e1 */
    public C11277c f37243e1 = new C11051t2();

    /* renamed from: f1 */
    public boolean f37246f1 = false;

    /* renamed from: g1 */
    public boolean f37249g1 = false;

    /* renamed from: i1 */
    public PhoneStateListener f37255i1 = new C10996k1();

    /* renamed from: j1 */
    public boolean f37258j1 = true;

    /* renamed from: k1 */
    public boolean f37261k1 = true;

    /* renamed from: l1 */
    public boolean f37264l1 = false;

    /* renamed from: n1 */
    public CustomerDialog f37270n1 = null;

    /* renamed from: o1 */
    public Map<Integer, Map<String, Integer>> f37273o1 = new HashMap();

    /* renamed from: q1 */
    public boolean f37279q1 = false;

    /* renamed from: u1 */
    public InterfaceC8103d f37291u1 = new C10965f0();

    /* renamed from: v1 */
    public boolean f37294v1 = false;

    /* renamed from: w1 */
    public boolean f37297w1 = false;

    /* renamed from: D1 */
    public Map<String, ContactPersonInfo> f37180D1 = new HashMap();

    /* renamed from: E1 */
    public boolean f37183E1 = false;

    /* renamed from: G1 */
    public boolean f37189G1 = false;

    /* renamed from: H1 */
    public long f37192H1 = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AudioRoute {
        AUDIO_ROUTE_HEADSET,
        AUDIO_ROUTE_BLUETOOTH,
        AUDIO_ROUTE_EARPIECE,
        AUDIO_ROUTE_SPEAKERPHONE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum NetWorkQuality {
        QUALITY_GOOD,
        QUALITY_POOR,
        QUALITY_BAD
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$a */
    public class HandlerC10930a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$a$a */
        public class a implements RKConfRequestCallBack {
            public a() {
            }

            @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
            public void onFailed(RKConfErrorCode rkConfErrorCode) {
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendCallStatus2 0 onFailed cnt:" + LessonOnlineManager.this.f37214S0);
            }

            @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
            public void onSuccess(Object o11) {
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendCallStatus2 0 success cnt:" + LessonOnlineManager.this.f37214S0);
                LessonOnlineManager.this.f37220V0.removeMessages(10000);
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                lessonOnlineManager.f37214S0 = 0;
                lessonOnlineManager.f37218U0 = "";
            }
        }

        public HandlerC10930a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i11;
            NBSRunnableInstrumentation.preRunMethod(this);
            int i12 = msg.what;
            if (i12 == 10001 && (i11 = msg.arg1) > 0) {
                C11350s1.m43545A().m43605q0(i11, 8);
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onRemoteAudioStateChanged handleMessage remove phone calling");
            }
            if (i12 == 10000) {
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                if (lessonOnlineManager.f37214S0 < 2) {
                    lessonOnlineManager.m41963R7(0, lessonOnlineManager.f37218U0, new a());
                    LessonOnlineManager lessonOnlineManager2 = LessonOnlineManager.this;
                    lessonOnlineManager2.f37214S0++;
                    lessonOnlineManager2.f37220V0.sendEmptyMessageDelayed(10000, C23470c.f86893b);
                    C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendCallStatus off cnt:" + LessonOnlineManager.this.f37214S0);
                } else {
                    lessonOnlineManager.f37214S0 = 0;
                }
            }
            if (i12 == LessonOnlineManager.f37129M1) {
                LessonOnlineManager.this.m42103ha(0, 0);
                LessonOnlineManager.this.f37220V0.sendEmptyMessageDelayed(LessonOnlineManager.f37129M1, LessonOnlineManager.this.m41904K4() * 1000);
            } else if (i12 == LessonOnlineManager.f37128L1) {
                C6335d.m22919d().mo22905d("AudioVolumeInfo", "-----myMaxVolumeInTenSeconds----" + C11350s1.f38504t);
                if (C11350s1.f38504t > LessonOnlineManager.this.m41847D3()) {
                    LessonOnlineManager.this.m42112ia(C11350s1.f38504t);
                }
                C11350s1.f38504t = 0;
                LessonOnlineManager.this.f37220V0.sendEmptyMessageDelayed(LessonOnlineManager.f37128L1, LessonOnlineManager.this.m41920M4() * 1000);
            } else if (i12 == LessonOnlineManager.f37131O1) {
                LessonOnlineManager.this.m42032Z9(0);
                LessonOnlineManager.this.f37220V0.sendEmptyMessageDelayed(LessonOnlineManager.f37131O1, LessonOnlineManager.this.m41880H4() * 1000);
            } else if (i12 == LessonOnlineManager.f37132P1) {
                LessonOnlineManager.this.m42218ua();
            } else if (i12 == LessonOnlineManager.f37130N1) {
                LessonOnlineManager.this.m41822A4();
            } else if (i12 == LessonOnlineManager.f37133Q1) {
                String strM4696e = C3030c.m4696e("video_" + AccountManager.m97946E().m97969F().getPuid() + "_" + System.currentTimeMillis());
                LessonOnlineManager lessonOnlineManager3 = LessonOnlineManager.this;
                lessonOnlineManager3.m42156na(lessonOnlineManager3.f37280r, C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid()), strM4696e.concat(C19747o.f72588d));
                if (LessonOnlineManager.this.m42204t5()) {
                    LessonOnlineManager.this.f37220V0.sendEmptyMessageDelayed(LessonOnlineManager.f37133Q1, LessonOnlineManager.this.m41983U3() * 1000);
                }
            } else if (i12 == LessonOnlineManager.f37134R1) {
                int iM106649t = C11350s1.f38502r + C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid());
                String strM4696e2 = C3030c.m4696e("share_" + iM106649t + "_" + System.currentTimeMillis());
                LessonOnlineManager lessonOnlineManager4 = LessonOnlineManager.this;
                lessonOnlineManager4.m42156na(lessonOnlineManager4.f37280r, iM106649t, strM4696e2.concat(C19747o.f72588d));
                if (LessonOnlineManager.this.m42204t5()) {
                    LessonOnlineManager.this.f37220V0.sendEmptyMessageDelayed(LessonOnlineManager.f37134R1, LessonOnlineManager.this.m41983U3() * 1000);
                }
            } else if (i12 == LessonOnlineManager.f37135S1) {
                LessonOnlineManager lessonOnlineManager5 = LessonOnlineManager.this;
                if (lessonOnlineManager5.f37209Q == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                HelpMessage helpMessageM41943P3 = lessonOnlineManager5.m41943P3(LessonOnlineManager.this.f37209Q.getGroupid() + "");
                if (helpMessageM41943P3 != null) {
                    LessonOnlineManager.this.f37235c.remove(helpMessageM41943P3);
                }
                Iterator it = LessonOnlineManager.this.f37232b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC10943b5) it.next()).mo33200k5();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$a0 */
    public class RunnableC10931a0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$uid;

        public RunnableC10931a0(final int val$uid) {
            this.val$uid = val$uid;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextureView textureViewM43184s;
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------addRemoteVideo------------uid====" + this.val$uid);
            UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(this.val$uid);
            if (userStatusDataM43570I != null && userStatusDataM43570I.mView != null) {
                if (!userStatusDataM43570I.containStatus(1)) {
                    if (LessonOnlineManager.this.f37242e0 != null) {
                        LessonOnlineManager.this.f37242e0.m43513l(userStatusDataM43570I, true, userStatusDataM43570I.mView);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    if (LessonOnlineManager.this.f37242e0 != null) {
                        LessonOnlineManager.this.f37242e0.m43513l(userStatusDataM43570I, true, userStatusDataM43570I.mView);
                    }
                    C11350s1.m43545A().m43597l0();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            if (userStatusDataM43570I == null) {
                userStatusDataM43570I = new UserStatusData();
                userStatusDataM43570I.setUid(this.val$uid);
                userStatusDataM43570I.mView = new RelativeLayout(LessonOnlineManager.this.f37229a);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(13);
                userStatusDataM43570I.mView.setLayoutParams(layoutParams);
                C11350s1.m43545A().m43590g(userStatusDataM43570I);
            }
            ViewGroup viewGroup = userStatusDataM43570I.mView;
            if (viewGroup == null) {
                userStatusDataM43570I.mView = new RelativeLayout(LessonOnlineManager.this.f37229a);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(13);
                userStatusDataM43570I.mView.setLayoutParams(layoutParams2);
            } else {
                viewGroup.removeAllViews();
            }
            if (LessonOnlineManager.this.f37239d0 != null && (textureViewM43184s = LessonOnlineManager.this.f37239d0.m43184s(LessonOnlineManager.this.f37229a)) != null) {
                LessonOnlineManager.this.f37239d0.m43146a1(textureViewM43184s, 2, this.val$uid);
                userStatusDataM43570I.mView.addView(textureViewM43184s);
            }
            if (LessonOnlineManager.this.f37242e0 != null) {
                LessonOnlineManager.this.f37242e0.m43513l(userStatusDataM43570I, true, userStatusDataM43570I.mView);
            }
            C11350s1.m43545A().m43597l0();
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------addRemoteVideo------------");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$a1 */
    public class C10932a1 implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ String f37308a;

        public C10932a1(final String val$messagePuid) {
            this.f37308a = val$messagePuid;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            C6335d.m22919d().mo22907e(LessonOnlineManager.f37123I1, "sendHelpOperateMsg: sendCustomMessageEx发送失败，puid=" + this.f37308a + ", error=" + rkConfErrorCode);
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            C6335d.m22919d().mo22909i(LessonOnlineManager.f37123I1, "sendHelpOperateMsg: sendCustomMessageEx发送成功，puid=" + this.f37308a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$a2 */
    public class C10933a2 implements ResultCallback {

        /* renamed from: a */
        public final /* synthetic */ int f37310a;

        public C10933a2(final int val$result) {
            this.f37310a = val$result;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            if (errorInfo == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "sendHandupVideoOperateMessage--error = " + errorInfo);
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendHandupVideoOperateMessage..onSuccess." + this.f37310a);
            if (LessonOnlineManager.this.f37178D != null) {
                LessonOnlineManager.this.f37178D.clear();
            }
            LessonOnlineManager.this.f37187G.postValue(LessonOnlineManager.this.f37178D);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$a3 */
    public class RunnableC10934a3 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ JSONObject val$joOperate;

        public RunnableC10934a3(final JSONObject val$joOperate) {
            this.val$joOperate = val$joOperate;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONObject jSONObject = this.val$joOperate;
            if (jSONObject != null) {
                LessonOnlineManager.this.f37251h0 = false;
                int iOptInt = jSONObject.optInt("result");
                if (iOptInt == 1) {
                    LessonOnlineManager.this.m41869F9();
                } else if (iOptInt == 2) {
                    C6518a.m23606k(LessonOnlineManager.this.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_screen_share_refuse_by_teacher)).m23618n(17, 0, 0).m23623s();
                    Iterator it = LessonOnlineManager.this.f37232b.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC10943b5) it.next()).mo33202n7();
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$a4 */
    public class DialogInterfaceOnClickListenerC10935a4 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10935a4() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(api = 31)
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$a5 */
    public class C10936a5 extends TelephonyCallback implements TelephonyCallback.CallStateListener {
        public C10936a5() {
        }

        public /* synthetic */ C10936a5(LessonOnlineManager lessonOnlineManager, HandlerC10930a handlerC10930a) {
            this();
        }

        @Override // android.telephony.TelephonyCallback.CallStateListener
        public void onCallStateChanged(int state) {
            LessonOnlineManager.this.m41942P2(state);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$b */
    public class C10937b implements Observer<C32518b<TData<MeetRecordData>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$b$a */
        public class a extends C2815a<RecordData> {
            public a() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$b$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ TData val$data;

            public b(final TData val$data) {
                this.val$data = val$data;
            }

            @Override // java.lang.Runnable
            public void run() {
                String errorMsg;
                NBSRunnableInstrumentation.preRunMethod(this);
                TData tData = this.val$data;
                String str = "开启录制失败，请重试";
                if (tData == null) {
                    errorMsg = "开启录制失败，请重试";
                } else {
                    errorMsg = tData.getErrorMsg();
                }
                if (!TextUtils.isEmpty(errorMsg)) {
                    str = errorMsg;
                }
                C6518a.m23606k(LessonOnlineManager.this.f37229a, str).m23623s();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C10937b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<MeetRecordData>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<MeetRecordData> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1 && tData.getData() != null && !TextUtils.isEmpty(tData.getData().recordData)) {
                    MeetRecordData data = tData.getData();
                    data.mRecordData = (RecordData) C41243d.m166798a().m107936s(tData.getData().recordData, new a().m2969g());
                    LessonOnlineManager.this.m41929N5(data);
                    return;
                }
                LessonOnlineManager.this.f37220V0.post(new b(tData));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$b0 */
    public class ViewOnClickListenerC10938b0 implements View.OnClickListener {
        public ViewOnClickListenerC10938b0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            boolean z11;
            NBSActionInstrumentation.onClickEventEnter(v11);
            UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
            int iM41960R4 = LessonOnlineManager.this.m41960R4();
            if ((userStatusDataM43569G != null && C11350s1.m43559c0(userStatusDataM43569G.mUid)) || iM41960R4 == 8) {
                if (LessonOnlineManager.m41729V3().f37266m0) {
                    LessonOnlineManager.this.m42061d3();
                    LessonOnlineManager.this.m42067da();
                    LessonOnlineManager.m41729V3().f37266m0 = false;
                    LessonOnlineManager.this.m42197s7();
                    C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "fxa removeFloatView0 type:" + iM41960R4);
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                z11 = true;
            } else {
                z11 = false;
            }
            if ((iM41960R4 == 5 || iM41960R4 == 8) && z11) {
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "fxa removeFloatView1 type:" + iM41960R4);
                LessonOnlineManager.this.m42197s7();
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                if (!lessonOnlineManager.f37269n0) {
                    C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "fxa removeFloatView1 type:" + iM41960R4 + "isGoBackMeetBtn false,return");
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                lessonOnlineManager.f37269n0 = false;
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "fxa removeFloatView1 type:" + iM41960R4 + " isGoBackMeetBtn true,join meet");
            }
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "fxa removeFloatView2 type:" + iM41960R4);
            Activity activityM30980n = C8104e.m30969l().m30980n();
            if (activityM30980n != null && !activityM30980n.isFinishing()) {
                C11442b.m43900g(activityM30980n);
            } else {
                C11442b.m43901h(C8104e.m30969l().m30979m());
            }
            LessonOnlineManager.this.m42197s7();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$b1 */
    public class C10939b1 implements InterfaceC39534f<TData<String>> {
        public C10939b1() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<TData<String>> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22908e(LessonOnlineManager.f37123I1, "endLive onFailure = ", t11);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<TData<String>> call, C39533e0<TData<String>> response) {
            if (response.m160417g()) {
                if (response.m160413a().getResult() == 1) {
                    C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "endLive.success..");
                    return;
                }
                C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "endLive = " + response.m160413a().getErrorMsg());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$b2 */
    public class C10940b2 implements ResultCallback {

        /* renamed from: a */
        public final /* synthetic */ int f37318a;

        public C10940b2(final int val$result) {
            this.f37318a = val$result;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            if (errorInfo == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "sendHandupScreenShareOperateMessage--error = " + errorInfo);
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendHandupScreenShareOperateMessage..onSuccess." + this.f37318a);
            if (LessonOnlineManager.this.f37181E != null) {
                LessonOnlineManager.this.f37181E.clear();
            }
            LessonOnlineManager.this.f37190H.postValue(LessonOnlineManager.this.f37181E);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$b3 */
    public class RunnableC10941b3 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ JSONObject val$joOperate;

        public RunnableC10941b3(final JSONObject val$joOperate) {
            this.val$joOperate = val$joOperate;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONObject jSONObject = this.val$joOperate;
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("puid");
                this.val$joOperate.optString("name");
                int iOptInt = this.val$joOperate.optInt("result");
                LessonOnlineManager.this.m41834B7(strOptString);
                LessonOnlineManager.this.f37187G.postValue(LessonOnlineManager.this.f37178D);
                if (TextUtils.equals(AccountManager.m97946E().m97969F().getPuid(), strOptString)) {
                    if (iOptInt == 1) {
                        LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                        lessonOnlineManager.f37257j0 = true;
                        lessonOnlineManager.f37248g0 = false;
                        Iterator it = lessonOnlineManager.f37232b.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC10943b5) it.next()).mo33190S5();
                        }
                        LessonOnlineManager.this.m42244x9();
                    } else if (iOptInt == 2) {
                        LessonOnlineManager lessonOnlineManager2 = LessonOnlineManager.this;
                        lessonOnlineManager2.f37248g0 = false;
                        C6518a.m23606k(lessonOnlineManager2.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_video_refuse_by_teacher)).m23618n(17, 0, 0).m23623s();
                        Iterator it2 = LessonOnlineManager.this.f37232b.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC10943b5) it2.next()).mo33190S5();
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$b4 */
    public class DialogInterfaceOnDismissListenerC10942b4 implements DialogInterface.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ int f37320a;

        /* renamed from: b */
        public final /* synthetic */ Activity f37321b;

        public DialogInterfaceOnDismissListenerC10942b4(final int val$kickType, final Activity val$activity) {
            this.f37320a = val$kickType;
            this.f37321b = val$activity;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            LessonOnlineManager.this.m42148n2(this.f37320a, this.f37321b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$b5 */
    public interface InterfaceC10943b5 {
        /* renamed from: B2 */
        void mo33182B2();

        /* renamed from: H7 */
        void mo33183H7();

        /* renamed from: J6 */
        void mo33184J6();

        /* renamed from: M8 */
        void mo33185M8();

        /* renamed from: N4 */
        void mo33186N4();

        /* renamed from: O3 */
        void mo33187O3();

        /* renamed from: Q2 */
        void mo33188Q2(int uid);

        /* renamed from: S4 */
        void mo33189S4();

        /* renamed from: S5 */
        void mo33190S5();

        /* renamed from: V4 */
        void mo33191V4(int action);

        /* renamed from: W */
        void mo33192W();

        /* renamed from: W8 */
        void mo33193W8();

        /* renamed from: X8 */
        void mo33194X8();

        /* renamed from: Z4 */
        void mo33195Z4();

        /* renamed from: b7 */
        void mo33196b7();

        /* renamed from: b8 */
        void mo33197b8();

        /* renamed from: d3 */
        void mo33198d3(String time);

        /* renamed from: d7 */
        void mo33199d7();

        /* renamed from: k5 */
        void mo33200k5();

        /* renamed from: l6 */
        void mo33201l6();

        /* renamed from: n7 */
        void mo33202n7();

        void onAudioVolumeIndication(IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfos, int i11);

        void onMemberCountUpdated(int count);

        /* renamed from: p5 */
        void mo33203p5();

        /* renamed from: q7 */
        void mo33204q7(String id2);

        /* renamed from: q8 */
        void mo33205q8(int state, boolean isSelf);

        /* renamed from: r5 */
        void mo33206r5();

        /* renamed from: u2 */
        void mo33207u2();

        /* renamed from: u4 */
        void mo33208u4();

        /* renamed from: v2 */
        void mo33209v2();

        /* renamed from: w7 */
        void mo33210w7(int role, TokenInfo tokenInfo, LessonGroupData lessonGroupData);

        /* renamed from: z3 */
        void mo33211z3(String id2);

        /* renamed from: z7 */
        void mo33212z7();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$c */
    public class C10944c implements Observer<C32518b<TData<String>>> {
        public C10944c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            TData<String> tData;
            if (tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1) {
                LessonOnlineManager.this.m42144m7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$c0 */
    public class ViewOnClickListenerC10945c0 implements View.OnClickListener {
        public ViewOnClickListenerC10945c0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TextUtils.equals((LessonOnlineManager.this.f37301y - C11350s1.f38502r) + "", AccountManager.m97946E().m97969F().getPuid())) {
                LessonOnlineManager.this.m42061d3();
                Context context = v11.getContext();
                if (context == null) {
                    C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "mOnlineWisdomView onClick context null");
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else {
                    try {
                        Intent intent = new Intent(context, (Class<?>) ScreenMirroringStopActivity.class);
                        intent.setFlags(268435456);
                        context.startActivity(intent);
                    } catch (Exception unused) {
                        C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "mOnlineWisdomView onClick err");
                    }
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$c1 */
    public class C10946c1 implements ResultCallback<Void> {
        public C10946c1() {
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void unused) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "joinLiveChannel onSuccess");
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "joinLiveChannel errorInfo = " + errorInfo.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$c2 */
    public class C10947c2 implements ResultCallback {

        /* renamed from: a */
        public final /* synthetic */ String f37326a;

        public C10947c2(final String val$handPuid) {
            this.f37326a = val$handPuid;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            if (errorInfo == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------sendHandupOperateMessage---onFailure----handPuid==" + this.f37326a + "----" + errorInfo);
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            LessonOnlineManager.this.m42260z7(this.f37326a);
            LessonOnlineManager.this.f37184F.postValue(LessonOnlineManager.this.f37175C);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$c3 */
    public class RunnableC10948c3 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ JSONObject val$joOperate;

        public RunnableC10948c3(final JSONObject val$joOperate) {
            this.val$joOperate = val$joOperate;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONObject jSONObject = this.val$joOperate;
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("puid");
                this.val$joOperate.optString("name");
                this.val$joOperate.optInt("newVersion");
                int iOptInt = this.val$joOperate.optInt("result");
                if (iOptInt == 1) {
                    LessonOnlineManager.this.m41825A7(strOptString);
                    LessonOnlineManager.this.f37190H.postValue(LessonOnlineManager.this.f37181E);
                    if (TextUtils.equals(AccountManager.m97946E().m97969F().getPuid(), strOptString)) {
                        LessonOnlineManager.this.m42174pa();
                        LessonOnlineManager.this.m41869F9();
                    } else {
                        LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                        lessonOnlineManager.f37251h0 = false;
                        Iterator it = lessonOnlineManager.f37232b.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC10943b5) it.next()).mo33202n7();
                        }
                    }
                } else if (iOptInt == 2) {
                    LessonOnlineManager.this.m41825A7(strOptString);
                    LessonOnlineManager.this.f37190H.postValue(LessonOnlineManager.this.f37181E);
                    if (TextUtils.equals(AccountManager.m97946E().m97969F().getPuid(), strOptString)) {
                        LessonOnlineManager lessonOnlineManager2 = LessonOnlineManager.this;
                        lessonOnlineManager2.f37251h0 = false;
                        C6518a.m23606k(lessonOnlineManager2.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_screen_share_refuse_by_teacher)).m23618n(17, 0, 0).m23623s();
                        Iterator it2 = LessonOnlineManager.this.f37232b.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC10943b5) it2.next()).mo33202n7();
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$c4 */
    public class DialogInterfaceOnClickListenerC10949c4 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10949c4() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$c5 */
    public class HandlerC10950c5 extends Handler {
        private final int MSG_TIMER;
        private DateFormat dateFormat;
        private DateFormat dateFormat2;
        int errCnt;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        public volatile boolean start;
        public long startTime;

        public void reStartTimer() {
            stopTime(true);
            startTime(true);
            LessonOnlineManager.this.f37226Y0 = false;
            new C10957d5(LessonOnlineManager.this, null).start();
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "TimeHandler reStartTime");
        }

        public void startTime(boolean restart) {
            this.errCnt = 0;
            if (restart) {
                if (!this.start) {
                    this.startTime = SystemClock.elapsedRealtime();
                    sendEmptyMessageDelayed(0, 1000L);
                    this.start = true;
                    C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler startTime 22222-> start false");
                } else if (LessonOnlineManager.this.f37240d1) {
                    C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler counter running");
                } else {
                    sendEmptyMessage(0);
                    C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler startTime 3333-> start true");
                }
            } else if (!this.start || !hasMessages(0)) {
                this.startTime = SystemClock.elapsedRealtime();
                sendEmptyMessageDelayed(0, 1000L);
                C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler startTime 11111-> start false");
                this.start = true;
            }
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "TimeHandler startTime = " + restart);
        }

        public void stopTime() {
            stopTime(false);
        }

        public HandlerC10950c5(Looper looper) {
            super(looper);
            this.MSG_TIMER = 0;
            this.startTime = 0L;
            this.start = false;
            this.errCnt = 0;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
            this.dateFormat = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("mm:ss");
            this.dateFormat2 = simpleDateFormat2;
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
        }

        public String formatTime(long time) {
            return ((time / 1000) / 60) / 60 > 0 ? this.dateFormat.format(Long.valueOf(time)) : this.dateFormat2.format(Long.valueOf(time));
        }

        public void stopTime(boolean restart) {
            removeMessages(0);
            LessonOnlineManager.this.m42094ga();
            if (restart) {
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "TimeHandler stopTime by restart");
                return;
            }
            this.start = false;
            this.startTime = 0L;
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "TimeHandler stopTime real");
            C3190c.m5487a(LessonOnlineManager.f37123I1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 0) {
                try {
                    LessonOnlineManager.this.f37234b1.add(1);
                } catch (Exception unused) {
                }
                String time = formatTime(SystemClock.elapsedRealtime() - this.startTime);
                if ("00:00".equals(time)) {
                    int i11 = this.errCnt + 1;
                    this.errCnt = i11;
                    if (i11 == 5) {
                        C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "TimeHandler time error 00:00");
                        this.start = false;
                        removeMessages(0);
                        reStartTimer();
                        this.errCnt = 0;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
                Iterator it = LessonOnlineManager.this.f37232b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC10943b5) it.next()).mo33198d3(time);
                }
                LessonOnlineManager.this.m41949P9();
                sendEmptyMessageDelayed(0, 1000L);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            super.handleMessage(msg);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void startTime() {
            startTime(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$d */
    public class C10951d implements Observer<C32518b<TData<String>>> {
        public C10951d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            TData<String> tData;
            if (tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1) {
                LessonOnlineManager.this.m42144m7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$d0 */
    public class C10952d0 implements InterfaceC39534f<String> {
        public C10952d0() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "questionToCustomerService onFailure" + t11.toString());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "questionToCustomerService onResponse" + response.m160418h());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$d1 */
    public class C10953d1 implements C24197p.h {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f37331a;

        /* renamed from: b */
        public final /* synthetic */ String f37332b;

        public C10953d1(final ContactPersonInfo val$personByPuid, final String val$puid) {
            this.f37331a = val$personByPuid;
            this.f37332b = val$puid;
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: a */
        public void mo40633a() {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onLinkLiveHost loadFail ");
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: b */
        public void mo40634b(ContactPersonInfo personInfo) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onLinkLiveHost loadSuccess ");
            if (personInfo != null) {
                this.f37331a.setCata(0);
                personInfo.setStatus(0);
                LessonOnlineManager.this.f37180D1.put(this.f37332b, personInfo);
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                lessonOnlineManager.f37297w1 = true;
                Iterator it = lessonOnlineManager.f37232b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC10943b5) it.next()).mo33204q7(this.f37332b);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$d2 */
    public class C10954d2 implements ResultCallback {

        /* renamed from: a */
        public final /* synthetic */ String f37334a;

        public C10954d2(final String val$handPuid) {
            this.f37334a = val$handPuid;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            if (errorInfo == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------sendHandupVideoOperateMessage---onFailure----handPuid==" + this.f37334a + "----" + errorInfo);
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------sendHandupVideoOperateMessage---onSuccess----handPuid==" + this.f37334a);
            LessonOnlineManager.this.m41834B7(this.f37334a);
            LessonOnlineManager.this.f37187G.postValue(LessonOnlineManager.this.f37178D);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$d3 */
    public class DialogInterfaceOnClickListenerC10955d3 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f37336a;

        public DialogInterfaceOnClickListenerC10955d3(final Activity val$activity) {
            this.f37336a = val$activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LessonOnlineManager.this.m41997V9((FragmentActivity) this.f37336a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$d4 */
    public class DialogInterfaceOnDismissListenerC10956d4 implements DialogInterface.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ int f37338a;

        /* renamed from: b */
        public final /* synthetic */ Activity f37339b;

        public DialogInterfaceOnDismissListenerC10956d4(final int val$kickType, final Activity val$activity) {
            this.f37338a = val$kickType;
            this.f37339b = val$activity;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            LessonOnlineManager.this.m42148n2(this.f37338a, this.f37339b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$d5 */
    public class C10957d5 extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$d5$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!TextUtils.isEmpty(LessonOnlineManager.this.f37231a1) && !"00:00".equals(LessonOnlineManager.this.f37231a1)) {
                    C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler handler recv msg,success");
                } else {
                    C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler handler recv msg,but text error,start planB");
                    LessonOnlineManager.this.m42023Y9();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private C10957d5() {
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            super.start();
            LessonOnlineManager.this.f37226Y0 = true;
        }

        public /* synthetic */ C10957d5(LessonOnlineManager lessonOnlineManager, HandlerC10930a handlerC10930a) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (LessonOnlineManager.this.f37226Y0 && LessonOnlineManager.this.f37169A.start) {
                try {
                    try {
                        if (((Integer) LessonOnlineManager.this.f37234b1.poll(6L, TimeUnit.SECONDS)) == null) {
                            C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler handler not receive msg,start planB");
                            LessonOnlineManager.this.m42023Y9();
                        } else {
                            C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler handler recv msg");
                            LessonOnlineManager.this.f37169A.postDelayed(new a(), 3000L);
                        }
                        LessonOnlineManager.this.f37234b1.clear();
                    } catch (InterruptedException unused) {
                        C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler TimeMonitorThread InterruptedException !!!");
                        try {
                            LessonOnlineManager.this.f37234b1.clear();
                        } catch (Exception unused2) {
                            C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler mTimeHandlerMsgQueue clear excep!!!");
                        }
                    }
                    LessonOnlineManager.this.f37226Y0 = false;
                } catch (Throwable th2) {
                    try {
                        LessonOnlineManager.this.f37234b1.clear();
                    } catch (Exception unused3) {
                        C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler mTimeHandlerMsgQueue clear excep!!!");
                    }
                    LessonOnlineManager.this.f37226Y0 = false;
                    throw th2;
                }
            }
            C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler TimeMonitorThread stoped!!!");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$e */
    public class DialogInterfaceOnClickListenerC10958e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DialogInterface.OnClickListener f37341a;

        public DialogInterfaceOnClickListenerC10958e(final DialogInterface.OnClickListener val$clickListener) {
            this.f37341a = val$clickListener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DialogInterface.OnClickListener onClickListener = this.f37341a;
            if (onClickListener != null) {
                onClickListener.onClick(dialog, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$e0 */
    public class ViewOnClickListenerC10959e0 implements View.OnClickListener {
        public ViewOnClickListenerC10959e0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C11350s1.m43545A().m43613u0(!C11350s1.m43545A().m43587e0());
            EventBus.getDefault().post(new C41389h(0));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$e1 */
    public class RunnableC10960e1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$from;

        public RunnableC10960e1(final int val$from) {
            this.val$from = val$from;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LessonOnlineManager.this.f37186F1.dismiss();
            LessonOnlineManager.this.f37186F1 = null;
            C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "NetStatus screenShareNetResumeTip 1 from:" + this.val$from);
            LessonOnlineManager.this.f37189G1 = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$e2 */
    public class C10961e2 implements ResultCallback {

        /* renamed from: a */
        public final /* synthetic */ int f37344a;

        /* renamed from: b */
        public final /* synthetic */ String f37345b;

        public C10961e2(final int val$result, final String val$handPuid) {
            this.f37344a = val$result;
            this.f37345b = val$handPuid;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            if (errorInfo == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------sendHandupScreenShareOperateMessage-------handPuid==" + this.f37345b + "----" + errorInfo);
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            if (this.f37344a == 1) {
                LessonOnlineManager.this.f37181E.clear();
            } else {
                LessonOnlineManager.this.m41825A7(this.f37345b);
            }
            LessonOnlineManager.this.f37190H.postValue(LessonOnlineManager.this.f37181E);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$e3 */
    public class RunnableC10962e3 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC10962e3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = LessonOnlineManager.this.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).mo33202n7();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$e4 */
    public class DialogInterfaceOnClickListenerC10963e4 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10963e4() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
            lessonOnlineManager.f37254i0 = true;
            lessonOnlineManager.f37245f0 = false;
            Iterator it = lessonOnlineManager.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).mo33183H7();
            }
            LessonOnlineManager.this.m42090g6(false, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$f */
    public class DialogInterfaceOnClickListenerC10964f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DialogInterface.OnClickListener f37348a;

        public DialogInterfaceOnClickListenerC10964f(final DialogInterface.OnClickListener val$clickListener) {
            this.f37348a = val$clickListener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DialogInterface.OnClickListener onClickListener = this.f37348a;
            if (onClickListener != null) {
                onClickListener.onClick(dialog, 1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$f0 */
    public class C10965f0 extends C8115p {
        public C10965f0() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            LessonOnlineManager.this.m41990V1(1);
            if (activity != null) {
                CommonNotificationService.m41508c(activity);
            }
            LessonOnlineManager.this.m42077f2();
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            LessonOnlineManager.this.m41990V1(0);
            UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
            if (LessonOnlineManager.this.f37211R != null && LessonOnlineManager.this.f37211R.type == 8 && userStatusDataM43569G == null) {
                return;
            }
            if (TextUtils.equals("sideScreen", LessonOnlineManager.this.f37298x) || TextUtils.equals("mainScreen", LessonOnlineManager.this.f37298x)) {
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onAppBackground wisdom screen");
            } else if ((LessonOnlineManager.this.f37239d0 != null || LessonOnlineManager.this.f37242e0 != null) && activity != null) {
                Intent intent = new Intent(LessonOnlineManager.this.f37229a, (Class<?>) LesssonOnlineActivitySw.class);
                intent.putExtra("fromPop", true);
                intent.addFlags(131072);
                CommonNotificationService.m41507b(activity, activity.getString(C8207R.string.app_name_study), LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_operating), null, PendingIntent.getActivity(LessonOnlineManager.this.f37229a, 0, intent, 33554432));
                LessonOnlineManager.this.m42111i9();
            }
            if (LessonOnlineManager.f37154l2 == null || !LessonOnlineManager.f37154l2.isHeld()) {
                return;
            }
            LessonOnlineManager.f37154l2.release();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$f1 */
    public class RunnableC10966f1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$from;

        public RunnableC10966f1(final int val$from) {
            this.val$from = val$from;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (Build.VERSION.SDK_INT < 30) {
                C6518a.m23606k(LessonOnlineManager.this.f37229a.getApplicationContext(), LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_net_reconn)).m23618n(17, 0, 0).m23623s();
                C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "NetStatus screenShareNetResumeTip 2 from:" + this.val$from);
            } else {
                Toast toastMakeText = Toast.makeText(LessonOnlineManager.this.f37229a.getApplicationContext(), LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_net_reconn), 1);
                toastMakeText.setGravity(17, 0, 0);
                toastMakeText.show();
                C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "NetStatus screenShareNetResumeTip 3 from:" + this.val$from);
            }
            LessonOnlineManager.this.f37189G1 = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$f2 */
    public class C10967f2 implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ ResultCallback f37351a;

        public C10967f2(final ResultCallback val$callback) {
            this.f37351a = val$callback;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            ErrorInfo errorInfo = rkConfErrorCode != null ? new ErrorInfo(rkConfErrorCode.getCode(), rkConfErrorCode.getDescription()) : null;
            ResultCallback resultCallback = this.f37351a;
            if (resultCallback != null) {
                resultCallback.onFailure(errorInfo);
            }
            C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "stop course faild");
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            ResultCallback resultCallback = this.f37351a;
            if (resultCallback != null) {
                resultCallback.onSuccess(o11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$f3 */
    public class DialogInterfaceOnClickListenerC10968f3 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10968f3() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LessonOnlineManager.this.m42117j6(false, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$f4 */
    public class DialogInterfaceOnClickListenerC10969f4 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f37354a;

        public DialogInterfaceOnClickListenerC10969f4(final String val$s) {
            this.f37354a = val$s;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            LessonOnlineManager.this.m42163o8(C26103i.m106649t(this.f37354a), "audio");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$g */
    public class DialogInterfaceOnClickListenerC10970g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f37356a;

        public DialogInterfaceOnClickListenerC10970g(final boolean val$self) {
            this.f37356a = val$self;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (this.f37356a) {
                LessonOnlineManager.this.m42034a3();
            } else {
                LessonOnlineManager.this.m42016Y2();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$g0 */
    public class C10971g0 implements Observer<C32518b<TData<String>>> {
        public C10971g0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$g1 */
    public class RunnableC10972g1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$myself;
        final /* synthetic */ int val$uid;

        public RunnableC10972g1(final boolean val$myself, final int val$uid) {
            this.val$myself = val$myself;
            this.val$uid = val$uid;
        }

        @Override // java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis;
            LessonOnlineManager lessonOnlineManager;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                jCurrentTimeMillis = System.currentTimeMillis();
                lessonOnlineManager = LessonOnlineManager.this;
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(LessonOnlineManager.f37123I1, "NetStatus networkQualityBad", e11);
            }
            if (jCurrentTimeMillis - lessonOnlineManager.f37192H1 < 20000) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            lessonOnlineManager.f37192H1 = System.currentTimeMillis();
            if (LessonOnlineManager.this.f37229a == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            String strM41968S4 = "";
            if (!this.val$myself) {
                int iM43549F = C11350s1.m43549F(this.val$uid);
                strM41968S4 = LessonOnlineManager.this.m41968S4(iM43549F + "");
                LessonOnlineManager.this.f37223X.put(Integer.valueOf(this.val$uid), 0);
                C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "NetStatus networkQualityBad quality5CountMap clear count:" + this.val$uid);
            }
            boolean zM30985s = C8104e.m30969l().m30985s();
            if (Build.VERSION.SDK_INT < 30 || !zM30985s) {
                C6518a.m23606k(LessonOnlineManager.this.f37229a.getApplicationContext(), this.val$myself ? LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_weak_net_notice) : String.format(LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_screen_share_on_weak_net), strM41968S4)).m23618n(17, 0, 0).m23623s();
                C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "NetStatus networkQualityBad toast show foreground,myself:" + this.val$myself + " uid:" + this.val$uid);
            } else {
                Toast toastMakeText = Toast.makeText(LessonOnlineManager.this.f37229a.getApplicationContext(), this.val$myself ? LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_weak_net_notice) : String.format(LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_screen_share_on_weak_net), strM41968S4), 1);
                toastMakeText.setGravity(17, 0, 0);
                toastMakeText.show();
                C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "NetStatus networkQualityBad toast show background,myself:" + this.val$myself + " uid:" + this.val$uid);
            }
            if (this.val$myself) {
                C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "NetStatus mySelfNetBadCnt clear");
                LessonOnlineManager.this.f37225Y = 0;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$g2 */
    public class C10973g2 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f37359a;

        /* renamed from: b */
        public final /* synthetic */ boolean f37360b;

        public C10973g2(final boolean val$muteAll, final boolean val$isAllowUnMuteSelf) {
            this.f37359a = val$muteAll;
            this.f37360b = val$isAllowUnMuteSelf;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> c32518b) {
            if (c32518b.m132376g()) {
                TData<String> tData = c32518b.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        if (this.f37359a) {
                            LessonOnlineManager.this.m42028Z5();
                            LessonOnlineManager.this.m42101h8(C41201c.f149589h);
                            C11330m.m43465o(1);
                            C6518a.m23606k(LessonOnlineManager.this.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_all_video_muted)).m23618n(17, 0, 0).m23623s();
                        } else {
                            C11330m.m43465o(0);
                            LessonOnlineManager.this.m42101h8(C41201c.f149590i);
                        }
                        C11330m.m43464n(this.f37360b ? 1 : 0);
                        EventBus.getDefault().post(new C41391j());
                        LessonOnlineManager.this.m42172p8();
                        return;
                    }
                    C6518a.m23606k(C6759c.m24570a(), c32518b.f125855c.getErrorMsg()).m23623s();
                    return;
                }
                C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "muteAllVoice data error");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$g3 */
    public class DialogInterfaceOnDismissListenerC10974g3 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC10974g3() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$g4 */
    public class DialogInterfaceOnDismissListenerC10975g4 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC10975g4() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$h */
    public class DialogInterfaceOnDismissListenerC10976h implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC10976h() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$h0 */
    public class C10977h0 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ SnapShotImage f37365a;

        public C10977h0(final SnapShotImage val$snapShotImage) {
            this.f37365a = val$snapShotImage;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            String data;
            if (tDataApiResponse.m132375f()) {
                return;
            }
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("superDunCheckImg==");
            TData<String> tData = tDataApiResponse.f125855c;
            if (tData != null) {
                data = tData.getData();
            } else {
                data = "";
            }
            sb2.append(data);
            abstractC6346oM22919d.mo22909i("SnapShot", sb2.toString());
            LessonOnlineManager.this.f37170A0.remove(this.f37365a);
            if (LessonOnlineManager.this.f37170A0.isEmpty()) {
                LessonOnlineManager.this.f37305z0 = false;
            } else {
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                lessonOnlineManager.m42263za((SnapShotImage) lessonOnlineManager.f37170A0.get(0));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$h1 */
    public class C10978h1 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ String f37367a;

        public C10978h1(final String val$qrcode) {
            this.f37367a = val$qrcode;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse == null || tDataApiResponse.m132375f() || !tDataApiResponse.m132376g()) {
                return;
            }
            C6335d.m22919d().m23008u().mo22952m("requestRetainMeeting success qrcode->" + this.f37367a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$h2 */
    public class RunnableC10979h2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC10979h2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (LessonOnlineManager.this.f37240d1 && LessonOnlineManager.this.f37237c1 != null) {
                LessonOnlineManager.this.f37240d1 = false;
                LessonOnlineManager.this.f37237c1.cancel();
                C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler stopTimer 111!!!");
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$h3 */
    public class RunnableC10980h3 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ JSONObject val$joOperate;

        public RunnableC10980h3(final JSONObject val$joOperate) {
            this.val$joOperate = val$joOperate;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONObject jSONObject = this.val$joOperate;
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("handPuid");
                this.val$joOperate.optString("handName");
                int iOptInt = this.val$joOperate.optInt("result");
                LessonOnlineManager.this.m42260z7(strOptString);
                LessonOnlineManager.this.f37184F.postValue(LessonOnlineManager.this.f37175C);
                if (TextUtils.equals(AccountManager.m97946E().m97969F().getPuid(), strOptString)) {
                    if (iOptInt == 1) {
                        LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                        lessonOnlineManager.f37254i0 = true;
                        lessonOnlineManager.m42174pa();
                        LessonOnlineManager lessonOnlineManager2 = LessonOnlineManager.this;
                        lessonOnlineManager2.f37245f0 = false;
                        for (InterfaceC10943b5 interfaceC10943b5 : lessonOnlineManager2.f37232b) {
                            interfaceC10943b5.mo33203p5();
                            interfaceC10943b5.mo33183H7();
                        }
                        LessonOnlineManager.this.m42226v9();
                    } else if (iOptInt == 2) {
                        LessonOnlineManager lessonOnlineManager3 = LessonOnlineManager.this;
                        lessonOnlineManager3.f37245f0 = false;
                        C6518a.m23606k(lessonOnlineManager3.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_call_canceled_handup_tip)).m23618n(17, 0, 0).m23623s();
                        Iterator it = LessonOnlineManager.this.f37232b.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC10943b5) it.next()).mo33203p5();
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$h4 */
    public class DialogInterfaceOnClickListenerC10981h4 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10981h4() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
            lessonOnlineManager.f37257j0 = true;
            lessonOnlineManager.f37248g0 = false;
            lessonOnlineManager.m42117j6(false, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$i */
    public class DialogInterfaceOnClickListenerC10982i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10982i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$i0 */
    public class RunnableC10983i0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ JSONObject val$joOperate;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$i0$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                try {
                    dialog.dismiss();
                } catch (Exception unused) {
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$i0$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ Activity f37372a;

            /* renamed from: b */
            public final /* synthetic */ int f37373b;

            public b(final Activity val$activity, final int val$type) {
                this.f37372a = val$activity;
                this.f37373b = val$type;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                LessonOnlineManager.this.f37246f1 = true;
                try {
                    LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                    Activity activity = this.f37372a;
                    String str = "";
                    String str2 = lessonOnlineManager.f37211R.qrcode == null ? "" : LessonOnlineManager.this.f37211R.qrcode;
                    if (LessonOnlineManager.this.f37211R.uuid != null) {
                        str = LessonOnlineManager.this.f37211R.uuid;
                    }
                    lessonOnlineManager.m41899J7(activity, str2, str, this.f37373b);
                    dialog.dismiss();
                } catch (Exception unused) {
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$i0$c */
        public class c implements DialogInterface.OnDismissListener {
            public c() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialog) {
                try {
                    if (!LessonOnlineManager.this.f37246f1) {
                        LessonOnlineManager.this.m41823A5();
                        EventBus.getDefault().post(new C41393l(true));
                    }
                    LessonOnlineManager.this.f37246f1 = false;
                } catch (Exception unused) {
                }
            }
        }

        public RunnableC10983i0(final JSONObject val$joOperate) {
            this.val$joOperate = val$joOperate;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                LessonOnlineManager.this.f37246f1 = false;
                C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "showDelayEndMeetingPromptCommon");
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22953q(LessonOnlineManager.f37123I1, e11);
            }
            if (!C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid())) && this.val$joOperate != null) {
                Activity activityM30980n = C8104e.m30969l().m30980n();
                if (activityM30980n != null) {
                    if (!activityM30980n.isFinishing() && !activityM30980n.isDestroyed()) {
                        long jOptLong = this.val$joOperate.optLong("delay", 0L);
                        String strOptString = this.val$joOperate.optString("promptEn", "");
                        String strOptString2 = this.val$joOperate.optString("promptCn", "");
                        int iOptInt = this.val$joOperate.optInt("type");
                        long j11 = jOptLong / 60;
                        if (j11 <= 0) {
                            C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "showDelayEndMeetingPromptCommon time zero,return");
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        Locale localeM153818e = C37446k.m153818e(LessonOnlineManager.this.f37229a);
                        boolean z11 = localeM153818e != null && TextUtils.equals(SocializeProtocolConstants.PROTOCOL_KEY_EN, localeM153818e.getLanguage());
                        String str2 = z11 ? "hours" : "小时";
                        String str3 = z11 ? "minutes" : "分钟";
                        String string = activityM30980n.getString(C8207R.string.course_online_teacher_leave_delay_tip);
                        if (j11 >= 60) {
                            str = String.format(string, (j11 / 60) + str2 + (j11 % 60) + str3);
                        } else {
                            str = String.format(string, j11 + str3);
                        }
                        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                            strOptString = str;
                        } else if (!z11) {
                            strOptString = strOptString2;
                        }
                        CustomerCountDownDialog customerCountDownDialog = new CustomerCountDownDialog(activityM30980n);
                        customerCountDownDialog.m24813B(strOptString);
                        customerCountDownDialog.m24819H(activityM30980n.getString(C8207R.string.course_continue_dialog_leave), 0, new a(), 60, 1);
                        customerCountDownDialog.m24824M(C8207R.string.course_continue_dialog_continue, new b(activityM30980n, iOptInt));
                        customerCountDownDialog.setOnDismissListener(new c());
                        TextView textView = (TextView) customerCountDownDialog.findViewById(C8207R.id.btnCancel);
                        if (textView != null) {
                            textView.setTextColor(Color.parseColor("#F54D45"));
                        }
                        customerCountDownDialog.show();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                EventBus.getDefault().post(new C41393l(true));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "showDelayEndMeetingPromptCommon isTeacher || joOperate null return");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$i1 */
    public class RunnableC10984i1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ JSONObject val$joOperate;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$i1$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$i1$b */
        public class b implements DialogInterface.OnDismissListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialog) {
            }
        }

        public RunnableC10984i1(final JSONObject val$joOperate) {
            this.val$joOperate = val$joOperate;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject;
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid())) && (jSONObject = this.val$joOperate) != null) {
                long jOptLong = jSONObject.optLong("delayTime", 0L);
                String strOptString = this.val$joOperate.optString("promptEn", "");
                String strOptString2 = this.val$joOperate.optString("promptCn", "");
                long j11 = (jOptLong / 1000) / 60;
                if (j11 <= 0) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (j11 >= 60) {
                    str = String.format("教师已离开，课堂将在%s后自动结束", (j11 / 60) + "小时" + (j11 % 60) + "分钟");
                } else {
                    str = String.format("教师已离开，课堂将在%s后自动结束", j11 + "分钟");
                }
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    Locale localeM153818e = C37446k.m153818e(LessonOnlineManager.this.f37229a);
                    if (localeM153818e == null || !TextUtils.equals(SocializeProtocolConstants.PROTOCOL_KEY_EN, localeM153818e.getLanguage())) {
                        strOptString = strOptString2;
                    }
                } else {
                    strOptString = str;
                }
                Activity activityM30980n = C8104e.m30969l().m30980n();
                if (activityM30980n != null) {
                    CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
                    customerDialog.m24858C(strOptString);
                    customerDialog.m24867L(C8207R.string.common_dialog_know, new a());
                    customerDialog.setOnDismissListener(new b());
                    customerDialog.show();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$i2 */
    public class C10985i2 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f37378a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC24110v f37379b;

        public C10985i2(final boolean val$isAllowUnMuteSelf, final InterfaceC24110v val$operable) {
            this.f37378a = val$isAllowUnMuteSelf;
            this.f37379b = val$operable;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> c32518b) {
            if (c32518b.m132376g()) {
                TData<String> tData = c32518b.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        C11330m.m43464n(this.f37378a ? 1 : 0);
                        EventBus.getDefault().post(new C41391j());
                        LessonOnlineManager.this.m42172p8();
                        InterfaceC24110v interfaceC24110v = this.f37379b;
                        if (interfaceC24110v != null) {
                            interfaceC24110v.mo30046a();
                            return;
                        }
                        return;
                    }
                    C6518a.m23606k(C6759c.m24570a(), c32518b.f125855c.getErrorMsg()).m23623s();
                    return;
                }
                C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "muteAllVoice data error");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$i3 */
    public class DialogInterfaceOnClickListenerC10986i3 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10986i3() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LessonOnlineManager.this.m42090g6(false, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$i4 */
    public class DialogInterfaceOnClickListenerC10987i4 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f37382a;

        public DialogInterfaceOnClickListenerC10987i4(final String val$s) {
            this.f37382a = val$s;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            LessonOnlineManager.this.m42163o8(C26103i.m106649t(this.f37382a), "video");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$j */
    public class DialogInterfaceOnDismissListenerC10988j implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC10988j() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            EventBus.getDefault().post(new C41393l());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$j0 */
    public class C10989j0 implements Observer<C32518b<TData<ContactPersonInfo>>> {
        public C10989j0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<ContactPersonInfo>> tDataApiResponse) {
            TData<ContactPersonInfo> tData;
            if (tDataApiResponse.m132376g() && AccountManager.m97946E().m98013d0() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 0) {
                String errorMsg = tData.getErrorMsg();
                if (!TextUtils.isEmpty(errorMsg)) {
                    C6518a.m23606k(LessonOnlineManager.this.f37229a, errorMsg).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$j1 */
    public class C10990j1 implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f37386a;

        public C10990j1(final JSONObject val$joOperate) {
            this.f37386a = val$joOperate;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean o11) {
            if (o11.booleanValue()) {
                C11350s1.m43545A().m43597l0();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22908e(LessonOnlineManager.f37123I1, this.f37386a + " = updateUserNameByPUid = ", tr2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$j2 */
    public class C10991j2 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f37388a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC24110v f37389b;

        public C10991j2(final boolean val$isAllowStudentHandsUpVideo, final InterfaceC24110v val$operable) {
            this.f37388a = val$isAllowStudentHandsUpVideo;
            this.f37389b = val$operable;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> c32518b) {
            if (c32518b.m132376g()) {
                TData<String> tData = c32518b.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        C11330m.m43462l(this.f37388a ? 1 : 0);
                        EventBus.getDefault().post(new C41391j());
                        LessonOnlineManager.this.m42172p8();
                        InterfaceC24110v interfaceC24110v = this.f37389b;
                        if (interfaceC24110v != null) {
                            interfaceC24110v.mo30046a();
                            return;
                        }
                        return;
                    }
                    C6518a.m23606k(C6759c.m24570a(), c32518b.f125855c.getErrorMsg()).m23623s();
                    return;
                }
                C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "isAllowStudentHandsUpVideo data error");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$j3 */
    public class DialogInterfaceOnDismissListenerC10992j3 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC10992j3() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$j4 */
    public class DialogInterfaceOnDismissListenerC10993j4 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC10993j4() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$k */
    public class DialogInterfaceOnClickListenerC10994k implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f37393a;

        public DialogInterfaceOnClickListenerC10994k(final InterfaceC24110v val$operable) {
            this.f37393a = val$operable;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            InterfaceC24110v interfaceC24110v = this.f37393a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$k0 */
    public class C10995k0 implements Observer<TData<String>> {
        public C10995k0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (AccountManager.m97946E().m98013d0() && data != null && data.getResult() == 0) {
                String errorMsg = data.getErrorMsg();
                if (!TextUtils.isEmpty(errorMsg)) {
                    C6518a.m23606k(LessonOnlineManager.this.f37229a, errorMsg).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$k1 */
    public class C10996k1 extends PhoneStateListener {
        public C10996k1() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int state, String incomingNumber) {
            super.onCallStateChanged(state, incomingNumber);
            LessonOnlineManager.this.m41942P2(state);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$k2 */
    public class C10997k2 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f37397a;

        /* renamed from: b */
        public final /* synthetic */ boolean f37398b;

        /* renamed from: c */
        public final /* synthetic */ C26941k f37399c;

        public C10997k2(final boolean val$muteAll, final boolean val$isAllowUnMuteSelf, final C26941k val$setAllowUnmuteSelf) {
            this.f37397a = val$muteAll;
            this.f37398b = val$isAllowUnMuteSelf;
            this.f37399c = val$setAllowUnmuteSelf;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> c32518b) {
            if (c32518b.m132376g()) {
                TData<String> tData = c32518b.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        if (this.f37397a) {
                            LessonOnlineManager.this.m42010X5();
                            LessonOnlineManager.this.m42101h8(C41201c.f149587f);
                            C11330m.m43467q(1);
                            C6518a.m23606k(LessonOnlineManager.this.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_all_voice_muted)).m23618n(17, 0, 0).m23623s();
                        } else {
                            C11330m.m43467q(0);
                            LessonOnlineManager.this.m42101h8(C41201c.f149588g);
                        }
                        C11330m.m43463m(this.f37398b ? 1 : 0);
                        EventBus.getDefault().post(new C41390i());
                        LessonOnlineManager.this.m42083f8(this.f37399c.toString());
                        LessonOnlineManager.this.m42172p8();
                        return;
                    }
                    C6518a.m23606k(C6759c.m24570a(), c32518b.f125855c.getErrorMsg()).m23623s();
                    return;
                }
                C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "muteAllVoice data error");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$k3 */
    public class DialogInterfaceOnClickListenerC10998k3 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10998k3() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$k4 */
    public class C10999k4 implements Observer<C32518b<TData<String>>> {
        public C10999k4() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$l */
    public class DialogInterfaceOnClickListenerC11000l implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11000l() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            try {
                dialog.dismiss();
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "showReconnectTimeOutDialog clk e:" + e11.getMessage());
            }
            EventBus.getDefault().post(new C41393l());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$l0 */
    public class C11001l0 implements Observer<C32518b<TData<LessonGroupData>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f37404a;

        /* renamed from: b */
        public final /* synthetic */ int f37405b;

        /* renamed from: c */
        public final /* synthetic */ long f37406c;

        /* renamed from: d */
        public final /* synthetic */ int f37407d;

        public C11001l0(final boolean val$toGroupAction, final int val$action, final long val$groupid, final int val$moveAction) {
            this.f37404a = val$toGroupAction;
            this.f37405b = val$action;
            this.f37406c = val$groupid;
            this.f37407d = val$moveAction;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<LessonGroupData>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<LessonGroupData> tData = tDataApiResponse.f125855c;
                C6335d.m22919d().m23008u().mo22909i("entergroup", "-------loadGroupData-------");
                if (tData.getResult() == 1) {
                    LessonOnlineManager.this.f37205O = tData.getData();
                    if (C11350s1.m43557a0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
                        LessonOnlineManager.this.m42218ua();
                    }
                    LessonOnlineManager.this.m42170p6();
                    if (this.f37404a) {
                        LessonOnlineManager.this.m41897J5(this.f37405b, this.f37406c, this.f37407d);
                        return;
                    }
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d()) {
                C6335d.m22919d().m23008u().mo22908e(LessonOnlineManager.f37123I1, "queryDetailGroup error", tDataApiResponse.f125856d);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$l1 */
    public class C11002l1 implements RKConfRequestCallBack {
        public C11002l1() {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendCallStatus1 0 failed");
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendCallStatus1 0 success");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$l2 */
    public class C11003l2 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f37410a;

        /* renamed from: b */
        public final /* synthetic */ C26941k f37411b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC24110v f37412c;

        public C11003l2(final boolean val$isAllowUnMuteSelf, final C26941k val$setAllowUnmuteSelf, final InterfaceC24110v val$operable) {
            this.f37410a = val$isAllowUnMuteSelf;
            this.f37411b = val$setAllowUnmuteSelf;
            this.f37412c = val$operable;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> c32518b) {
            if (c32518b.m132376g()) {
                TData<String> tData = c32518b.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        C11330m.m43463m(this.f37410a ? 1 : 0);
                        EventBus.getDefault().post(new C41390i());
                        LessonOnlineManager.this.m42065d8(this.f37411b.toString());
                        LessonOnlineManager.this.m42172p8();
                        InterfaceC24110v interfaceC24110v = this.f37412c;
                        if (interfaceC24110v != null) {
                            interfaceC24110v.mo30046a();
                            return;
                        }
                        return;
                    }
                    C6518a.m23606k(C6759c.m24570a(), c32518b.f125855c.getErrorMsg()).m23623s();
                    return;
                }
                C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "muteAllVoice data error");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$l3 */
    public class DialogInterfaceOnDismissListenerC11004l3 implements DialogInterface.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ int f37414a;

        public DialogInterfaceOnDismissListenerC11004l3(final int val$moveAction) {
            this.f37414a = val$moveAction;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            if (this.f37414a == 1) {
                LessonOnlineManager.this.m42069e3();
                return;
            }
            LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
            lessonOnlineManager.f37205O = null;
            lessonOnlineManager.f37209Q = null;
            lessonOnlineManager.m42109i7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$l4 */
    public class C11005l4 extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$l4$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41823A5();
                LessonOnlineManager.this.m42262z9();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C11005l4() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LessonOnlineManager.m41678E1(LessonOnlineManager.this);
            if (LessonOnlineManager.this.f37278q0 == 20) {
                LessonOnlineManager.this.f37220V0.post(new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$m */
    public class DialogInterfaceOnDismissListenerC11006m implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC11006m() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            LessonOnlineManager.this.f37196J0 = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$m0 */
    public class C11007m0 implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ String f37417a;

        public C11007m0(final String val$chatId) {
            this.f37417a = val$chatId;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, this.f37417a + " = joinChatGroup onError = " + code + " = " + error);
        }

        @Override // com.hyphenate.EMCallBack
        public /* synthetic */ void onProgress(int i11, String str) {
            C33716a.m136556a(this, i11, str);
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "joinChatGroup onSuccess = " + this.f37417a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$m1 */
    public class RunnableC11008m1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$m1$a */
        public class a extends CountDownTimer {

            /* renamed from: a */
            public final /* synthetic */ long f37419a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long millisInFuture, long countDownInterval, final long val$finalStartTime) {
                super(millisInFuture, countDownInterval);
                this.f37419a = val$finalStartTime;
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                if (LessonOnlineManager.this.f37240d1) {
                    String time = LessonOnlineManager.this.f37169A.formatTime(SystemClock.elapsedRealtime() - this.f37419a);
                    Iterator it = LessonOnlineManager.this.f37232b.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC10943b5) it.next()).mo33198d3(time);
                    }
                }
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
            }
        }

        public RunnableC11008m1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!LessonOnlineManager.this.f37240d1) {
                LessonOnlineManager.this.f37240d1 = true;
                LessonOnlineManager.this.f37169A.removeMessages(0);
                long jElapsedRealtime = LessonOnlineManager.this.f37169A.startTime;
                if (jElapsedRealtime == 0) {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    LessonOnlineManager.this.f37169A.startTime = jElapsedRealtime;
                    C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler startTimer run reset startTime");
                }
                LessonOnlineManager.this.f37237c1 = new a(Long.MAX_VALUE, 1000L, jElapsedRealtime).start();
            } else {
                C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "TimeHandler startTimer countDownTimer already running!!!");
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$m2 */
    public class C11009m2 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f37421a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC24110v f37422b;

        public C11009m2(final boolean val$isAllowStudentHandsUpSpeak, final InterfaceC24110v val$operable) {
            this.f37421a = val$isAllowStudentHandsUpSpeak;
            this.f37422b = val$operable;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> c32518b) {
            if (c32518b.m132376g()) {
                TData<String> tData = c32518b.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        C11330m.m43461k(this.f37421a ? 1 : 0);
                        EventBus.getDefault().post(new C41390i());
                        LessonOnlineManager.this.m42172p8();
                        InterfaceC24110v interfaceC24110v = this.f37422b;
                        if (interfaceC24110v != null) {
                            interfaceC24110v.mo30046a();
                            return;
                        }
                        return;
                    }
                    C6518a.m23606k(C6759c.m24570a(), c32518b.f125855c.getErrorMsg()).m23623s();
                    return;
                }
                C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "muteAllVoice data error");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$m3 */
    public class DialogInterfaceOnClickListenerC11010m3 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11010m3() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$m4 */
    public class DialogInterfaceOnClickListenerC11011m4 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11011m4() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$n */
    public class DialogInterfaceOnClickListenerC11012n implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11012n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$n0 */
    public class C11013n0 implements Observer<C32518b<TData<String>>> {
        public C11013n0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "managerGroup---isSuccessful----");
                return;
            }
            if (tDataApiResponse.m132373d()) {
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "managerGroup---isError = " + C41628a.m168537a(tDataApiResponse.f125856d));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$n1 */
    public class C11014n1 implements RKConfRequestCallBack {
        public C11014n1() {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendCallStatus 1 failed");
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendCallStatus 1 success");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$n2 */
    public class C11015n2 implements Observer<C32518b<TDataListNew<String>>> {
        public C11015n2() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataListNew<String>> tDataApiResponse) {
            TDataListNew<String> tDataListNew;
            if (tDataApiResponse.m132376g() && (tDataListNew = tDataApiResponse.f125855c) != null && tDataListNew.getResult() == 1 && tDataListNew.getData() != null) {
                C11330m.f38444p.clear();
                C11330m.f38444p.addAll(tDataListNew.getData());
                EventBus.getDefault().post(new C41402u());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$n3 */
    public class DialogInterfaceOnDismissListenerC11016n3 implements DialogInterface.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ int f37430a;

        /* renamed from: b */
        public final /* synthetic */ long f37431b;

        public DialogInterfaceOnDismissListenerC11016n3(final int val$groupType, final long val$groupId) {
            this.f37430a = val$groupType;
            this.f37431b = val$groupId;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            int i11 = this.f37430a;
            if (i11 == 0 || i11 == 1) {
                LessonOnlineManager.this.m42069e3();
            } else if (i11 == 2) {
                if (this.f37431b > 0) {
                    LessonOnlineManager.this.m42069e3();
                } else {
                    LessonOnlineManager.this.m41947P7();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$n4 */
    public class DialogInterfaceOnClickListenerC11017n4 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11017n4() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LessonOnlineManager.this.m41955Q7(true, true, System.currentTimeMillis());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$o */
    public class DialogInterfaceOnDismissListenerC11018o implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC11018o() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$o0 */
    public class C11019o0 implements Observer<C32518b<TData<MeetRoomBgData>>> {
        public C11019o0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<MeetRoomBgData>> tDataApiResponse) {
            TData<MeetRoomBgData> tData;
            if (!tDataApiResponse.m132375f() && tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1) {
                tData.getData();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$o1 */
    public class C11020o1 implements ResultCallback {

        /* renamed from: a */
        public final /* synthetic */ RKConfRequestCallBack f37436a;

        public C11020o1(final RKConfRequestCallBack val$requestCallBack) {
            this.f37436a = val$requestCallBack;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            this.f37436a.onFailed(RKConfErrorCode.FAILURE_NO_REASON);
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            this.f37436a.onSuccess(o11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$o2 */
    public class C11021o2 implements Observer<C32518b<TData<String>>> {
        public C11021o2() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            tDataApiResponse.m132376g();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$o3 */
    public class CountDownTimerC11022o3 extends CountDownTimer {
        public CountDownTimerC11022o3(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            C6335d.m22919d().mo22909i("violationPerson", "------onFinish------");
            LessonOnlineManager.this.f37176C0 = null;
            if (LessonOnlineManager.this.f37194I0 != null) {
                LessonOnlineManager.this.f37194I0.postValue(LessonOnlineManager.this.f37176C0);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            C6335d.m22919d().mo22909i("violationPerson", "------onTick------millisUntilFinished==" + millisUntilFinished);
            if (LessonOnlineManager.this.f37176C0 != null) {
                LessonOnlineManager.this.f37176C0.setViolationCountTime(millisUntilFinished);
            }
            if (LessonOnlineManager.this.f37194I0 != null) {
                LessonOnlineManager.this.f37194I0.postValue(LessonOnlineManager.this.f37176C0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$o4 */
    public class DialogInterfaceOnClickListenerC11023o4 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11023o4() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$p */
    public class RunnableC11024p implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ JSONObject val$joOperate;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$p$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                try {
                    dialog.dismiss();
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "showRemindDialog clk e:" + e11.getMessage());
                }
            }
        }

        public RunnableC11024p(final JSONObject val$joOperate) {
            this.val$joOperate = val$joOperate;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "showRemindDialog");
                Activity activityM30980n = C8104e.m30969l().m30980n();
                if (activityM30980n != null) {
                    if (!activityM30980n.isFinishing() && !activityM30980n.isDestroyed()) {
                        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
                        boolean z11 = false;
                        int iOptInt = this.val$joOperate.optInt("tipUser", 0);
                        if (iOptInt == 1 || ((iOptInt == 2 && userStatusDataM43568B != null && C11350s1.m43558b0(userStatusDataM43568B.getPuid())) || (iOptInt == 3 && userStatusDataM43568B != null && !C11350s1.m43558b0(userStatusDataM43568B.getPuid())))) {
                            String strOptString = this.val$joOperate.optString("promptEn", "");
                            String strOptString2 = this.val$joOperate.optString("promptCn", "");
                            String strOptString3 = this.val$joOperate.optString("btnText", "");
                            Locale localeM153818e = C37446k.m153818e(LessonOnlineManager.this.f37229a);
                            if (localeM153818e != null && TextUtils.equals(SocializeProtocolConstants.PROTOCOL_KEY_EN, localeM153818e.getLanguage())) {
                                z11 = true;
                            }
                            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                                strOptString = null;
                            } else if (!z11) {
                                strOptString = strOptString2;
                            }
                            if (!TextUtils.isEmpty(strOptString)) {
                                LessonOnlineManager.this.f37276p1 = new CustomerDialog(activityM30980n);
                                LessonOnlineManager.this.f37276p1.m24858C(strOptString);
                                if (TextUtils.isEmpty(strOptString3)) {
                                    strOptString3 = LessonOnlineManager.this.f37229a.getString(C8207R.string.common_dialog_know);
                                }
                                LessonOnlineManager.this.f37276p1.m24869N(strOptString3, new a());
                                CustomerDialog customerDialog = LessonOnlineManager.this.f37276p1;
                                if (customerDialog != null) {
                                    customerDialog.show();
                                }
                            }
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22953q(LessonOnlineManager.f37123I1, e11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$p0 */
    public class C11025p0 implements ResultCallback<List<RtmChannelMemberCount>> {

        /* renamed from: a */
        public final /* synthetic */ long f37442a;

        public C11025p0(final long val$current) {
            this.f37442a = val$current;
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<RtmChannelMemberCount> rtmChannelMemberCounts) {
            ArrayList<LessonGroup> groups;
            TokenInfo tokenInfoM41911L3;
            LessonGroupData lessonGroupData = LessonOnlineManager.this.f37205O;
            if (lessonGroupData != null && (groups = lessonGroupData.getGroups()) != null && !groups.isEmpty() && rtmChannelMemberCounts != null && !rtmChannelMemberCounts.isEmpty()) {
                HashMap map = new HashMap();
                for (RtmChannelMemberCount rtmChannelMemberCount : rtmChannelMemberCounts) {
                    if (rtmChannelMemberCount != null) {
                        map.put(rtmChannelMemberCount.getChannelID(), Integer.valueOf(rtmChannelMemberCount.getMemberCount()));
                    }
                }
                Iterator<LessonGroup> it = groups.iterator();
                while (it.hasNext()) {
                    LessonGroup next = it.next();
                    if (next != null && (tokenInfoM41911L3 = LessonOnlineManager.this.m41911L3(next.getGroupId())) != null) {
                        next.setStuNum(((Integer) map.get(tokenInfoM41911L3.getChannelId())).intValue());
                    }
                }
            }
            LessonOnlineManager.this.m41833B6(this.f37442a);
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "---updateLessonGroupCount----onFailure----" + errorInfo.toString());
            LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
            lessonOnlineManager.m41824A6(lessonOnlineManager.f37217U, this.f37442a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$p1 */
    public class C11026p1 implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ RKConfRequestCallBack f37444a;

        public C11026p1(final RKConfRequestCallBack val$requestCallBack) {
            this.f37444a = val$requestCallBack;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            this.f37444a.onFailed(rkConfErrorCode);
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            this.f37444a.onSuccess(o11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$p2 */
    public class C11027p2 implements ResultCallback<Void> {

        /* renamed from: a */
        public final /* synthetic */ int f37446a;

        /* renamed from: b */
        public final /* synthetic */ int f37447b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$p2$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11027p2 c11027p2 = C11027p2.this;
                if (c11027p2.f37446a == c11027p2.f37447b) {
                    C6518a.m23606k(LessonOnlineManager.this.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_open_others_voice)).m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C11027p2(final int val$id, final int val$uid) {
            this.f37446a = val$id;
            this.f37447b = val$uid;
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void aVoid) {
            LessonOnlineManager.this.f37220V0.post(new a());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$p3 */
    public class C11028p3 implements ResultCallback {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$p3$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41828Aa();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C11028p3() {
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            LessonOnlineManager.this.f37220V0.post(new a());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$p4 */
    public class DialogInterfaceOnDismissListenerC11029p4 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC11029p4() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            EventBus.getDefault().post(new C41393l());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$q */
    public class C11030q implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ Activity f37451a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$q$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$q$b */
        public class b implements DialogInterface.OnDismissListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialog) {
                LessonOnlineManager.this.f37279q1 = false;
                EventBus.getDefault().post(new C41393l(true));
            }
        }

        public C11030q(final Activity val$activity) {
            this.f37451a = val$activity;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            Activity activity = this.f37451a;
            if (activity == null || activity.isFinishing() || this.f37451a.isDestroyed()) {
                return;
            }
            CustomerCountDownDialog customerCountDownDialog = new CustomerCountDownDialog(this.f37451a);
            customerCountDownDialog.m24813B(s11);
            customerCountDownDialog.m24825N(C8207R.string.common_dialog_know, new a(), 3, 1);
            customerCountDownDialog.setOnDismissListener(new b());
            customerCountDownDialog.show();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            EventBus.getDefault().post(new C41393l(true));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$q0 */
    public class C11031q0 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ long f37455a;

        /* renamed from: b */
        public final /* synthetic */ List f37456b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$q0$a */
        public class a extends C2815a<List<GroupMemberCount>> {
            public a() {
            }
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataApiResponse) {
            TokenInfo tokenInfoM41911L3;
            if (tDataApiResponse.m132375f()) {
                return;
            }
            if (!tDataApiResponse.m132376g()) {
                LessonOnlineManager.this.m41824A6(this.f37456b, this.f37455a);
                return;
            }
            TData<String> tData = tDataApiResponse.f125855c;
            if (tData == null) {
                return;
            }
            if (tData.getResult() != 1) {
                LessonOnlineManager.this.m41824A6(this.f37456b, this.f37455a);
                return;
            }
            String data = tData.getData();
            C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "notifyRongkeUser result->" + data);
            if (TextUtils.isEmpty(data)) {
                return;
            }
            List<GroupMemberCount> list = (List) C41243d.m166798a().m107936s(data, new a().m2969g());
            LessonGroupData lessonGroupData = LessonOnlineManager.this.f37205O;
            if (lessonGroupData != null) {
                ArrayList<LessonGroup> groups = lessonGroupData.getGroups();
                if (groups != null && (list == null || list.isEmpty())) {
                    Iterator<LessonGroup> it = groups.iterator();
                    while (it.hasNext()) {
                        it.next().setStuNum(0);
                    }
                }
                if (groups != null && !groups.isEmpty() && list != null && !list.isEmpty()) {
                    HashMap map = new HashMap();
                    GroupMemberCount groupMemberCount = null;
                    for (GroupMemberCount groupMemberCount2 : list) {
                        if (groupMemberCount2 != null) {
                            if ("activity_noGroup".equals(groupMemberCount2.channelCode)) {
                                groupMemberCount = groupMemberCount2;
                            }
                            map.put(groupMemberCount2.channelCode, Integer.valueOf(groupMemberCount2.memberCount));
                        }
                    }
                    Iterator<LessonGroup> it2 = groups.iterator();
                    while (it2.hasNext()) {
                        LessonGroup next = it2.next();
                        if (next != null && (tokenInfoM41911L3 = LessonOnlineManager.this.m41911L3(next.getGroupId())) != null) {
                            if (Build.VERSION.SDK_INT >= 24) {
                                if ("未分组".equals(next.getGroupName())) {
                                    next.setStuNum(((Integer) map.getOrDefault("activity_noGroup", 0)).intValue());
                                    if (groupMemberCount != null) {
                                        next.puids = groupMemberCount.puids;
                                    }
                                } else {
                                    next.setStuNum(((Integer) map.getOrDefault(tokenInfoM41911L3.getChannelId(), 0)).intValue());
                                }
                            } else if (map.containsKey(tokenInfoM41911L3.getChannelId())) {
                                next.setStuNum(((Integer) map.get(tokenInfoM41911L3.getChannelId())).intValue());
                            } else {
                                next.setStuNum(0);
                            }
                        }
                    }
                }
            }
            LessonOnlineManager.this.m41833B6(this.f37455a);
        }

        public C11031q0(final long val$current, final List val$channels) {
            this.f37455a = val$current;
            this.f37456b = val$channels;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$q1 */
    public class DialogInterfaceOnClickListenerC11032q1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11032q1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$q2 */
    public class C11033q2 implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ int f37460a;

        /* renamed from: b */
        public final /* synthetic */ int f37461b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$q2$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11033q2 c11033q2 = C11033q2.this;
                if (c11033q2.f37460a == c11033q2.f37461b) {
                    C6518a.m23606k(LessonOnlineManager.this.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_open_others_voice)).m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C11033q2(final int val$id, final int val$uid) {
            this.f37460a = val$id;
            this.f37461b = val$uid;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            LessonOnlineManager.this.f37220V0.post(new a());
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$q3 */
    public class RunnableC11034q3 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11034q3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LessonOnlineManager.this.m41901J9();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$q4 */
    public class DialogInterfaceOnClickListenerC11035q4 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11035q4() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$r */
    public class C11036r implements InterfaceC40498c<Void> {
        public C11036r() {
        }

        /* renamed from: a */
        public Void m42290a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C33627c.m135954b(LessonOnlineManager.this.m42008X3());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM42290a = m42290a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM42290a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$r0 */
    public class RunnableC11037r0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11037r0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LessonOnlineManager.this.m42170p6();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$r1 */
    public class DialogInterfaceOnClickListenerC11038r1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11038r1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LessonOnlineManager.this.m42108i6(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$r2 */
    public class DialogInterfaceOnClickListenerC11039r2 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f37466a;

        public DialogInterfaceOnClickListenerC11039r2(final int val$uid) {
            this.f37466a = val$uid;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (C11350s1.m43545A().m43581Y(this.f37466a)) {
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                lessonOnlineManager.m42258z5(this.f37466a, 1, lessonOnlineManager.f37229a.getString(C8207R.string.course_online_close_screen_share_dialog_tip), 1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$r3 */
    public class RunnableC11040r3 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11040r3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LessonOnlineManager.this.m41893I9();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$r4 */
    public class DialogInterfaceOnDismissListenerC11041r4 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC11041r4() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            EventBus.getDefault().post(new C41393l());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$s */
    public class DialogInterfaceOnClickListenerC11042s implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11042s() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$s0 */
    public class RunnableC11043s0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11043s0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LessonOnlineManager.this.m42191ra();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$s1 */
    public class DialogInterfaceOnClickListenerC11044s1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11044s1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LessonOnlineManager.this.m42119j8(true, true, System.currentTimeMillis());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$s2 */
    public class C11045s2 extends C26058b {
        public C11045s2() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj != null && (obj instanceof EMGroup)) {
                LessonOnlineManager.f37155m2 = C8768q1.m33775t1((EMGroup) obj);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$s3 */
    public class DialogInterfaceOnClickListenerC11046s3 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11046s3() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$s4 */
    public class DialogInterfaceOnClickListenerC11047s4 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11047s4() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (LessonOnlineManager.this.f37230a0 != 0) {
                C6335d.m22919d().mo22905d(LessonOnlineManager.f37123I1, "startRecordDialog onClick return, mRecordingStatus zero");
                C6518a.m23606k(LessonOnlineManager.this.f37229a, "仅开启录制人能结束当前录制").m23618n(17, 0, 0).m23623s();
            } else {
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "startRecordDialog onClick");
                LessonOnlineManager.this.m41965R9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t */
    public class C11048t implements Observer<C32518b<TData<String>>> {
        public C11048t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            TData<String> tData;
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "click pauseRecord...");
            if (!tDataApiResponse.m132376g() || (tData = tDataApiResponse.f125855c) == null) {
                return;
            }
            if (tData.getResult() != 1) {
                C6335d.m22919d().m23008u().mo22911w(LessonOnlineManager.f37123I1, "pauseRecord" + tData.getErrorMsg());
                return;
            }
            LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
            lessonOnlineManager.f37230a0 = 2;
            lessonOnlineManager.m42137l8(2);
            Iterator it = LessonOnlineManager.this.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).mo33212z7();
            }
            LessonOnlineManager.this.f37220V0.removeMessages(LessonOnlineManager.f37130N1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t0 */
    public class RunnableC11049t0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ JSONObject val$joOperate;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t0$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                try {
                    dialog.dismiss();
                } catch (Exception unused) {
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t0$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ Activity f37476a;

            public b(final Activity val$activity) {
                this.f37476a = val$activity;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                LessonOnlineManager.this.f37246f1 = true;
                try {
                    LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                    Activity activity = this.f37476a;
                    String str = "";
                    String str2 = lessonOnlineManager.f37211R.qrcode == null ? "" : LessonOnlineManager.this.f37211R.qrcode;
                    if (LessonOnlineManager.this.f37211R.uuid != null) {
                        str = LessonOnlineManager.this.f37211R.uuid;
                    }
                    lessonOnlineManager.m41899J7(activity, str2, str, 1);
                    dialog.dismiss();
                } catch (Exception unused) {
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t0$c */
        public class c implements DialogInterface.OnDismissListener {
            public c() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialog) {
                try {
                    if (!LessonOnlineManager.this.f37246f1) {
                        LessonOnlineManager.this.m41823A5();
                        EventBus.getDefault().post(new C41393l(true));
                    }
                    LessonOnlineManager.this.f37246f1 = false;
                } catch (Exception unused) {
                }
            }
        }

        public RunnableC11049t0(final JSONObject val$joOperate) {
            this.val$joOperate = val$joOperate;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                LessonOnlineManager.this.f37246f1 = false;
                C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "showDelayEndMeetingPrompt");
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22953q(LessonOnlineManager.f37123I1, e11);
            }
            if (!C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid())) && this.val$joOperate != null) {
                Activity activityM30980n = C8104e.m30969l().m30980n();
                if (activityM30980n != null) {
                    if (!activityM30980n.isFinishing() && !activityM30980n.isDestroyed()) {
                        long jOptLong = this.val$joOperate.optLong("delay", 0L);
                        String strOptString = this.val$joOperate.optString("promptEn", "");
                        String strOptString2 = this.val$joOperate.optString("promptCn", "");
                        long j11 = jOptLong / 60;
                        if (j11 <= 0) {
                            C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "showDelayEndMeetingPrompt time zero,return");
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        Locale localeM153818e = C37446k.m153818e(LessonOnlineManager.this.f37229a);
                        boolean z11 = localeM153818e != null && TextUtils.equals(SocializeProtocolConstants.PROTOCOL_KEY_EN, localeM153818e.getLanguage());
                        String str2 = z11 ? "hours" : "小时";
                        String str3 = z11 ? "minutes" : "分钟";
                        String string = activityM30980n.getString(C8207R.string.course_online_teacher_leave_delay_tip);
                        if (j11 >= 60) {
                            str = String.format(string, (j11 / 60) + str2 + (j11 % 60) + str3);
                        } else {
                            str = String.format(string, j11 + str3);
                        }
                        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                            strOptString = str;
                        } else if (!z11) {
                            strOptString = strOptString2;
                        }
                        CustomerCountDownDialog customerCountDownDialog = new CustomerCountDownDialog(activityM30980n);
                        customerCountDownDialog.m24813B(strOptString);
                        customerCountDownDialog.m24819H(activityM30980n.getString(C8207R.string.course_continue_dialog_leave), 0, new a(), 60, 1);
                        customerCountDownDialog.m24824M(C8207R.string.course_continue_dialog_continue, new b(activityM30980n));
                        customerCountDownDialog.setOnDismissListener(new c());
                        TextView textView = (TextView) customerCountDownDialog.findViewById(C8207R.id.btnCancel);
                        if (textView != null) {
                            textView.setTextColor(Color.parseColor("#F54D45"));
                        }
                        customerCountDownDialog.show();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                EventBus.getDefault().post(new C41393l(true));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "showDelayEndMeetingPrompt isTeacher || joOperate null return");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t1 */
    public class C11050t1 implements ResultCallback {

        /* renamed from: a */
        public final /* synthetic */ boolean f37479a;

        /* renamed from: b */
        public final /* synthetic */ boolean f37480b;

        /* renamed from: c */
        public final /* synthetic */ LessonGroupMember f37481c;

        /* renamed from: d */
        public final /* synthetic */ String f37482d;

        /* renamed from: e */
        public final /* synthetic */ String f37483e;

        /* renamed from: f */
        public final /* synthetic */ long f37484f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String taskGroupName;
                NBSRunnableInstrumentation.preRunMethod(this);
                C11050t1 c11050t1 = C11050t1.this;
                if (c11050t1.f37479a && c11050t1.f37480b) {
                    C6518a.m23606k(LessonOnlineManager.this.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_video_handup_tip)).m23618n(17, 0, 0).m23623s();
                }
                C11050t1 c11050t12 = C11050t1.this;
                LessonOnlineManager.this.f37248g0 = c11050t12.f37479a;
                LessonGroupMember lessonGroupMember = c11050t12.f37481c;
                if (lessonGroupMember == null) {
                    taskGroupName = "";
                } else {
                    taskGroupName = lessonGroupMember.getTaskGroupName();
                }
                String str = taskGroupName;
                C11050t1 c11050t13 = C11050t1.this;
                RaiseHandsPerson raiseHandsPerson = new RaiseHandsPerson(c11050t13.f37482d, c11050t13.f37483e, str, c11050t13.f37484f);
                C11050t1 c11050t14 = C11050t1.this;
                if (c11050t14.f37479a) {
                    if (!LessonOnlineManager.this.f37178D.contains(raiseHandsPerson)) {
                        LessonOnlineManager.this.f37178D.add(raiseHandsPerson);
                        LessonOnlineManager.f37163u2 = false;
                        C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendOpenVideoMessage...add");
                    }
                } else {
                    LessonOnlineManager.this.f37178D.remove(raiseHandsPerson);
                    C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendOpenVideoMessage...remove");
                }
                LessonOnlineManager.this.f37187G.postValue(LessonOnlineManager.this.f37178D);
                Iterator it = LessonOnlineManager.this.f37232b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC10943b5) it.next()).mo33190S5();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C11050t1(final boolean val$handup, final boolean val$showHandupToast, final LessonGroupMember val$lessonGroupMember, final String val$puid, final String val$name, final long val$videoApplyTime) {
            this.f37479a = val$handup;
            this.f37480b = val$showHandupToast;
            this.f37481c = val$lessonGroupMember;
            this.f37482d = val$puid;
            this.f37483e = val$name;
            this.f37484f = val$videoApplyTime;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            if (errorInfo == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------sendOpenVideoMessage-------" + errorInfo);
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            LessonOnlineManager.this.f37220V0.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2 */
    public class C11051t2 extends C11277c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$msgText;
            final /* synthetic */ int val$uid;

            public a(final String val$msgText, final int val$uid) {
                this.val$msgText = val$msgText;
                this.val$uid = val$uid;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41846D2(this.val$msgText, this.val$uid);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$a0 */
        public class a0 implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a0() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41909K9();
                LessonOnlineManager.this.m42117j6(true, true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$msgText;

            public b(final String val$msgText) {
                this.val$msgText = val$msgText;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41870G2(this.val$msgText);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$b0 */
        public class b0 implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$userId;

            public b0(final int val$userId) {
                this.val$userId = val$userId;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m42084f9(this.val$userId + "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$c */
        public class c implements DialogInterface.OnClickListener {
            public c() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$c0 */
        public class c0 implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONObject val$finalJoOperate;

            public c0(final JSONObject val$finalJoOperate) {
                this.val$finalJoOperate = val$finalJoOperate;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41838C2(this.val$finalJoOperate);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$d */
        public class d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ RtmMessage val$rtmMessage;

            public d(final RtmMessage val$rtmMessage) {
                this.val$rtmMessage = val$rtmMessage;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11051t2.this.m42298E(this.val$rtmMessage.getText());
                LessonOnlineManager.m41732W3(LessonOnlineManager.this.f37229a).m42025Z2();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$d0 */
        public class d0 implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$msgText;

            public d0(final String val$msgText) {
                this.val$msgText = val$msgText;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41894J2(this.val$msgText);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$e */
        public class e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ RtmMessage val$rtmMessage;

            public e(final RtmMessage val$rtmMessage) {
                this.val$rtmMessage = val$rtmMessage;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z11;
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(new JSONObject(this.val$rtmMessage.getText()).optString("text")).optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        if (jSONObjectOptJSONObject.optInt("type") == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        LessonOnlineManager.this.m42143m6(!z11);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$e0 */
        public class e0 implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$msgText;

            public e0(final String val$msgText) {
                this.val$msgText = val$msgText;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41878H2(this.val$msgText);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$f */
        public class f implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ RtmMessage val$rtmMessage;
            final /* synthetic */ String val$s;

            public f(final RtmMessage val$rtmMessage, final String val$s) {
                this.val$rtmMessage = val$rtmMessage;
                this.val$s = val$s;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m42054c5(this.val$rtmMessage.getText(), this.val$s);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$g */
        public class g implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ RtmMessage val$rtmMessage;
            final /* synthetic */ String val$s;

            public g(final RtmMessage val$rtmMessage, final String val$s) {
                this.val$rtmMessage = val$rtmMessage;
                this.val$s = val$s;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m42045b5(this.val$rtmMessage.getText(), this.val$s);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$h */
        public class h implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ RtmMessage val$rtmMessage;

            public h(final RtmMessage val$rtmMessage) {
                this.val$rtmMessage = val$rtmMessage;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41854E2(this.val$rtmMessage.getText());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$i */
        public class i implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public i() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41909K9();
                LessonOnlineManager.this.m42117j6(true, true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$j */
        public class j implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$s;

            public j(final String val$s) {
                this.val$s = val$s;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m42217u9(this.val$s);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$k */
        public class k implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ RtmChannelMember val$rtmChannelMember;

            public k(final RtmChannelMember val$rtmChannelMember) {
                this.val$rtmChannelMember = val$rtmChannelMember;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                int iM106649t = C26103i.m106649t(this.val$rtmChannelMember.getUserId());
                LessonOnlineManager.this.m42084f9(iM106649t + "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$l */
        public class l implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$s;

            public l(final String val$s) {
                this.val$s = val$s;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m42235w9(this.val$s);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$m */
        public class m implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public m() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m42155n9();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$n */
        public class n implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$action;
            final /* synthetic */ String val$groupid;

            public n(final String val$groupid, final int val$action) {
                this.val$groupid = val$groupid;
                this.val$action = val$action;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41993V5(Long.parseLong(this.val$groupid), this.val$action);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$o */
        public class o implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ RtmMessage val$rtmMessage;

            public o(final RtmMessage val$rtmMessage) {
                this.val$rtmMessage = val$rtmMessage;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41902K2(this.val$rtmMessage.getText());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$p */
        public class p implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public p() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m42183r2();
                if (!C33960f.m137136l(LessonOnlineManager.this.f37229a)) {
                    Iterator it = LessonOnlineManager.this.f37232b.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC10943b5) it.next()).mo33196b7();
                    }
                    LessonOnlineManager.this.m41931N7(1);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$q */
        public class q implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public q() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41934O2();
                LessonOnlineManager.this.m41861E9();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$r */
        public class r implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public r() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41934O2();
                LessonOnlineManager.this.m42188r7();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$s */
        public class s implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public s() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                lessonOnlineManager.m42263za((SnapShotImage) lessonOnlineManager.f37170A0.get(0));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$t */
        public class t implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public t() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (TextUtils.equals("sideScreen", LessonOnlineManager.this.f37298x) || TextUtils.equals("mainScreen", LessonOnlineManager.this.f37298x)) {
                    LessonOnlineManager.this.m42049b9();
                    LessonOnlineManager.this.m41962R6();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$u */
        public class u implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public u() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m42067da();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$v */
        public class v implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONObject val$joOperate;

            public v(final JSONObject val$joOperate) {
                this.val$joOperate = val$joOperate;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m41910L2(this.val$joOperate);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$w */
        public class w implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public w() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str;
                NBSRunnableInstrumentation.preRunMethod(this);
                String str2 = "";
                if (C11350s1.m43545A().m43569G() != null) {
                    str2 = C11350s1.m43545A().m43569G().mUid + "";
                }
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                if (TextUtils.isEmpty(str2)) {
                    str = "0";
                } else {
                    str = "1";
                }
                lessonOnlineManager.m42227va(str2, str);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$x */
        public class x implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public x() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String str;
                NBSRunnableInstrumentation.preRunMethod(this);
                String str2 = "";
                if (C11350s1.m43545A().m43569G() != null) {
                    str2 = C11350s1.m43545A().m43569G().mUid + "";
                }
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                if (TextUtils.isEmpty(str2)) {
                    str = "0";
                } else {
                    str = "1";
                }
                lessonOnlineManager.m42227va(str2, str);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$y */
        public class y implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ RtmMessage val$rtmMessage;

            public y(final RtmMessage val$rtmMessage) {
                this.val$rtmMessage = val$rtmMessage;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11051t2.this.m42298E(this.val$rtmMessage.getText());
                LessonOnlineManager.m41732W3(LessonOnlineManager.this.f37229a).m42025Z2();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t2$z */
        public class z implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public z() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonOnlineManager.this.m42208t9();
                LessonOnlineManager.this.m42090g6(true, true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: e */
        public void mo42302e(int upload, int total) {
            String strM42296C = m42296C(upload, total, false);
            if (TextUtils.isEmpty(strM42296C) || LessonOnlineManager.this.f37191H0 == null || LessonOnlineManager.this.f37191H0.m106541k() == null || C26119y.m106919e0(LessonOnlineManager.this.f37191H0.m106541k().getContext())) {
                return;
            }
            LessonOnlineManager.this.f37191H0.m106555y("CLIENT_UPLOAD_MEDIA_PROGRESS", strM42296C);
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0027  */
        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c, io.agora.rtm.RtmChannelListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onMessageReceived(RtmMessage rtmMessage, RtmChannelMember rtmChannelMember) {
            if (rtmChannelMember != null) {
                if (TextUtils.equals(rtmChannelMember.getUserId(), C11350s1.m43545A().f38513i + "")) {
                    if (rtmMessage == null || !rtmMessage.getText().contains(C8560b.f28111k0)) {
                        return;
                    }
                }
            }
            if (rtmMessage == null || TextUtils.isEmpty(rtmMessage.getText())) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onMessageReceived:" + rtmChannelMember.getUserId() + ";" + rtmMessage.getText());
            if (!TextUtils.isEmpty(rtmChannelMember.getChannelId()) && rtmChannelMember.getChannelId().endsWith("waitRoom")) {
                try {
                    if (TextUtils.equals(rtmMessage.getText(), C41201c.f149583b)) {
                        LessonOnlineManager.this.f37220V0.post(new k(rtmChannelMember));
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(rtmMessage.getText());
                    if (TextUtils.equals(jSONObject.optString(C41201c.f149584c), C41201c.f149584c)) {
                        C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onMessageReceived setMeet to getMeetingSetting");
                        LessonOnlineManager.this.f37220V0.post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.g0
                            @Override // java.lang.Runnable
                            public final void run() {
                                LessonOnlineManager.this.m42168p4(true);
                            }
                        });
                        return;
                    } else {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C41201c.f149585d);
                        if (jSONObjectOptJSONObject != null) {
                            LessonOnlineManager.this.f37220V0.post(new v(jSONObjectOptJSONObject));
                            return;
                        }
                        return;
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            if (rtmMessage.getText().contains(C8560b.f28111k0)) {
                LessonOnlineManager.this.f37220V0.post(new y(rtmMessage));
            }
            if (!TextUtils.isEmpty(rtmChannelMember.getChannelId()) && rtmChannelMember.getChannelId().endsWith("middlePage")) {
                if (TextUtils.equals(rtmMessage.getText(), C41201c.f149586e)) {
                    EventBus.getDefault().post(new C41401t());
                    return;
                }
                return;
            }
            String text = rtmMessage.getText();
            int i11 = C11350s1.m43545A().f38513i;
            int iM106649t = C26103i.m106649t(rtmChannelMember.getUserId());
            if (TextUtils.equals(text, C41201c.f149587f) && C11350s1.m43564l(iM106649t, i11)) {
                C11330m.m43467q(1);
                EventBus.getDefault().post(new C41390i());
                LessonOnlineManager.this.f37220V0.post(new z());
                return;
            }
            if (TextUtils.equals(text, C41201c.f149589h) && C11350s1.m43564l(iM106649t, i11)) {
                C11330m.m43465o(1);
                EventBus.getDefault().post(new C41391j());
                LessonOnlineManager.this.f37220V0.post(new a0());
                return;
            }
            if (TextUtils.equals(text, C41201c.f149583b)) {
                LessonOnlineManager.this.f37220V0.post(new b0(iM106649t));
                return;
            }
            if (TextUtils.equals(text, C41201c.f149588g)) {
                EventBus.getDefault().post(new C41390i());
                return;
            }
            if (TextUtils.equals(text, C41201c.f149590i)) {
                EventBus.getDefault().post(new C41391j());
                return;
            }
            int iM106650u = C26103i.m106650u(rtmChannelMember.getUserId(), -1);
            if (iM106650u < 0) {
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(text);
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject(C41201c.f149591j);
                if (jSONObjectOptJSONObject2 != null) {
                    LessonOnlineManager.this.m41886I2(jSONObjectOptJSONObject2);
                    return;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject(C41201c.f149592k);
                if (jSONObjectOptJSONObject3 != null) {
                    LessonOnlineManager.this.m41862F2(iM106650u, jSONObjectOptJSONObject3);
                    return;
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject(C41201c.f149593l);
                if (jSONObjectOptJSONObject4 != null) {
                    LessonOnlineManager.this.m42075e9(iM106650u, jSONObjectOptJSONObject4);
                    return;
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObject2.optJSONObject(C41201c.f149594m);
                if (jSONObjectOptJSONObject5 != null) {
                    LessonOnlineManager.this.m42058c9(jSONObjectOptJSONObject5);
                    return;
                }
                JSONObject jSONObjectOptJSONObject6 = jSONObject2.optJSONObject(C41201c.f149595n);
                if (jSONObjectOptJSONObject6 != null) {
                    LessonOnlineManager.this.m42066d9(jSONObjectOptJSONObject6);
                    return;
                }
                JSONObject jSONObjectOptJSONObject7 = jSONObject2.optJSONObject(C41201c.f149582a);
                if (jSONObjectOptJSONObject7 != null) {
                    LessonOnlineManager.this.m41853D9(jSONObjectOptJSONObject7);
                    return;
                }
                JSONObject jSONObjectOptJSONObject8 = jSONObject2.optJSONObject(C41201c.f149596o);
                if (jSONObjectOptJSONObject8 != null) {
                    LessonOnlineManager.this.m41890I6(iM106650u, jSONObjectOptJSONObject8);
                    return;
                }
                JSONObject jSONObjectOptJSONObject9 = jSONObject2.optJSONObject(C41201c.f149597p);
                if (jSONObjectOptJSONObject9 != null) {
                    LessonOnlineManager.this.m41906K6(iM106650u, jSONObjectOptJSONObject9);
                    return;
                }
                JSONObject jSONObjectOptJSONObject10 = jSONObject2.optJSONObject(C41201c.f149598q);
                if (jSONObjectOptJSONObject10 != null) {
                    LessonOnlineManager.this.m41882H6(iM106650u, jSONObjectOptJSONObject10);
                    return;
                }
                JSONObject jSONObjectOptJSONObject11 = jSONObject2.optJSONObject(C41201c.f149599r);
                if (jSONObjectOptJSONObject11 != null) {
                    LessonOnlineManager.this.m41898J6(iM106650u, jSONObjectOptJSONObject11);
                    return;
                }
                JSONObject jSONObjectOptJSONObject12 = jSONObject2.optJSONObject(C41201c.f149600s);
                if (jSONObjectOptJSONObject12 != null) {
                    LessonOnlineManager.this.m41874G6(iM106650u, jSONObjectOptJSONObject12);
                    return;
                }
                JSONObject jSONObjectOptJSONObject13 = jSONObject2.optJSONObject(C41201c.f149601t);
                if (jSONObjectOptJSONObject13 != null) {
                    LessonOnlineManager.this.m41922M6(iM106650u, jSONObjectOptJSONObject13);
                    return;
                }
                JSONObject jSONObjectOptJSONObject14 = jSONObject2.optJSONObject(C41201c.f149602u);
                if (jSONObjectOptJSONObject14 != null) {
                    LessonOnlineManager.this.m41914L6(iM106650u, jSONObjectOptJSONObject14);
                    return;
                }
                JSONObject jSONObjectOptJSONObject15 = jSONObject2.optJSONObject(C41201c.f149603v);
                if (jSONObjectOptJSONObject15 != null) {
                    LessonOnlineManager.this.m42118j7(iM106650u, jSONObjectOptJSONObject15);
                    return;
                }
                JSONObject jSONObjectOptJSONObject16 = jSONObject2.optJSONObject(C41201c.f149604w);
                if (jSONObjectOptJSONObject16 != null) {
                    LessonOnlineManager.this.m42136l7(iM106650u, jSONObjectOptJSONObject16);
                    return;
                }
                JSONObject jSONObjectOptJSONObject17 = jSONObject2.optJSONObject("updateUserInfo");
                if (jSONObjectOptJSONObject17 != null) {
                    LessonOnlineManager.this.m42245xa(iM106650u, jSONObjectOptJSONObject17);
                    return;
                }
                JSONObject jSONObjectOptJSONObject18 = jSONObject2.optJSONObject(C41201c.f149606y);
                if (jSONObjectOptJSONObject18 != null) {
                    LessonOnlineManager.this.m42127k7(iM106650u, jSONObjectOptJSONObject18);
                    return;
                }
                JSONObject jSONObjectOptJSONObject19 = jSONObject2.optJSONObject(C41201c.f149607z);
                if (jSONObjectOptJSONObject19 != null) {
                    LessonOnlineManager.this.f37220V0.post(new c0(jSONObjectOptJSONObject19));
                    return;
                }
                if (jSONObject2.optJSONObject(C41201c.f149571A) != null) {
                    LessonOnlineManager.this.f37220V0.post(new d0(text));
                    return;
                }
                if (jSONObject2.optJSONObject(C41201c.f149572B) != null) {
                    LessonOnlineManager.this.f37220V0.post(new e0(text));
                    return;
                }
                if (jSONObject2.optJSONObject(C41201c.f149573C) != null) {
                    LessonOnlineManager.this.f37220V0.post(new a(text, iM106650u));
                    return;
                }
                if (jSONObject2.optJSONObject(C41201c.f149574D) != null) {
                    LessonOnlineManager.this.f37220V0.post(new b(text));
                    return;
                }
                if (TextUtils.equals(jSONObject2.optString(C41201c.f149584c), C41201c.f149584c)) {
                    C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onMessageReceived setMeet to getMeetingSetting");
                    LessonOnlineManager.this.f37220V0.post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.h0
                        @Override // java.lang.Runnable
                        public final void run() {
                            LessonOnlineManager.this.m42168p4(true);
                        }
                    });
                    return;
                }
                JSONObject jSONObjectOptJSONObject20 = jSONObject2.optJSONObject(C41201c.f149575E);
                if (jSONObjectOptJSONObject20 != null) {
                    LessonOnlineManager.this.m41829B2(jSONObjectOptJSONObject20);
                    return;
                }
                if (jSONObject2.optJSONObject(C41201c.f149576F) == null) {
                    if (text.contains(C41201c.f149577G) || text.contains(C41201c.f149578H) || text.contains(C41201c.f149579I) || text.contains(C41201c.f149580J) || !text.contains(C41201c.f149581K)) {
                        return;
                    }
                    m42297D(text);
                    return;
                }
                UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(iM106650u);
                C11350s1.m43545A().m43584c(iM106650u + "");
                if (userStatusDataM43570I != null) {
                    userStatusDataM43570I.setRole(C11350s1.m43547D(iM106650u + ""));
                }
                C11350s1.m43545A().m43597l0();
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }

        public C11051t2() {
        }

        /* renamed from: z */
        public static /* synthetic */ void m42295z(C11051t2 c11051t2) {
            LessonOnlineManager.this.m42208t9();
            LessonOnlineManager.this.m42090g6(true, true);
        }

        /* renamed from: C */
        public final String m42296C(long upload, long total, boolean isError) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", 4);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            if (isError) {
                jSONObject.put("status", 0);
                return jSONObject.toString();
            }
            jSONObject.put("currentSize", upload);
            jSONObject.put("totalSize", total);
            jSONObject.put("status", 1);
            return jSONObject.toString();
        }

        /* renamed from: D */
        public final void m42297D(String msgText) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(msgText).optJSONObject(C41201c.f149581K);
                int iOptInt = jSONObjectOptJSONObject.optInt("status", 0);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("uid", 0);
                String strOptString = jSONObjectOptJSONObject.optString("tip", "");
                UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
                if (userStatusDataM43569G == null || C11350s1.m43549F(userStatusDataM43569G.getUid()) != iOptInt2) {
                    return;
                }
                if (iOptInt != 1) {
                    userStatusDataM43569G.removeStatus(16);
                } else {
                    userStatusDataM43569G.appendStatus(16);
                    userStatusDataM43569G.setSharePauseTip(strOptString);
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22903b(LessonOnlineManager.f37123I1, "pauseSharing:", e11);
            }
        }

        /* renamed from: E */
        public final void m42298E(String text) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(text).optJSONObject(C8560b.f28111k0);
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
                Locale localeM153818e = C37446k.m153818e(LessonOnlineManager.this.f37229a);
                boolean z11 = localeM153818e != null && TextUtils.equals(SocializeProtocolConstants.PROTOCOL_KEY_EN, localeM153818e.getLanguage());
                String strOptString = jSONObjectOptJSONObject.optString(z11 ? "msgEn" : "msgCn", "");
                String strOptString2 = jSONObjectOptJSONObject.optString(z11 ? "btnTextEn" : "btnTextCn", "");
                if (TextUtils.isEmpty(strOptString2)) {
                    strOptString2 = LessonOnlineManager.this.f37229a.getString(C8207R.string.common_dialog_know);
                }
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                if (C8104e.m30969l().m30985s()) {
                    Toast.makeText(LessonOnlineManager.this.f37229a.getApplicationContext(), strOptString, 1).show();
                    return;
                }
                Activity activityM30980n = C8104e.m30969l().m30980n();
                if (activityM30980n == null || activityM30980n.isDestroyed() || activityM30980n.isFinishing()) {
                    Toast.makeText(LessonOnlineManager.this.f37229a.getApplicationContext(), strOptString, 1).show();
                    return;
                }
                CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
                customerDialog.m24858C(strOptString);
                customerDialog.m24869N(strOptString2, new c());
                customerDialog.setCancelable(false);
                customerDialog.show();
            } catch (Exception unused) {
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: a */
        public void mo42299a() {
            Iterator it = LessonOnlineManager.this.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).mo33203p5();
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: b */
        public void mo42300b() {
            Iterator it = LessonOnlineManager.this.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).mo33190S5();
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: d */
        public void mo42301d(CloudDiskFile1 cloudDiskFile1) {
            if (cloudDiskFile1 == null) {
                if (LessonOnlineManager.this.f37191H0 == null || LessonOnlineManager.this.f37191H0.m106541k() == null || C26119y.m106919e0(LessonOnlineManager.this.f37191H0.m106541k().getContext())) {
                    return;
                }
                LessonOnlineManager.this.f37191H0.m106555y("CLIENT_CLOUD_KETANG_RESULT", null);
                return;
            }
            if (LessonOnlineManager.this.f37191H0 == null || LessonOnlineManager.this.f37191H0.m106541k() == null || C26119y.m106919e0(LessonOnlineManager.this.f37191H0.m106541k().getContext())) {
                if (LessonOnlineManager.m41792q5()) {
                    LessonOnlineManager.m41732W3(LessonOnlineManager.this.f37229a).m41844C8(cloudDiskFile1);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("audiodump", new JSONObject(C41243d.m166798a().m107913D(cloudDiskFile1)));
                    LessonOnlineManager.this.f37191H0.m106555y("CLIENT_CLOUD_KETANG_RESULT", jSONObject.toString());
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: f */
        public void mo42303f() {
            Iterator it = LessonOnlineManager.this.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).mo33183H7();
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: g */
        public void mo42304g(AudioRoute routing) {
            LessonOnlineManager.this.m42252y8(routing);
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "----onAudioRouteChanged----routing==" + routing);
            LessonOnlineManager.this.m42205t6(routing);
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: h */
        public void mo42305h(IRtcEngineEventHandler.AudioVolumeInfo[] audioVolumeInfos, int totalVolume, String tchannel) {
            Iterator it = LessonOnlineManager.this.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).onAudioVolumeIndication(audioVolumeInfos, totalVolume);
            }
            boolean z11 = true;
            if (audioVolumeInfos != null && audioVolumeInfos.length > 0) {
                TokenInfo tokenInfo = LessonOnlineManager.this.f37209Q;
                if (tokenInfo != null && !TextUtils.equals(tokenInfo.getChannelId(), tchannel)) {
                    z11 = false;
                }
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                if (lessonOnlineManager.f37209Q == null && !TextUtils.equals(lessonOnlineManager.f37280r, tchannel)) {
                    z11 = false;
                }
            }
            C11350s1.m43545A().m43617w0(audioVolumeInfos, z11);
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: i */
        public void mo42306i() {
            Iterator it = LessonOnlineManager.this.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).mo33195Z4();
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: j */
        public void mo42307j(int errorCode) {
            LessonOnlineManager.this.m42146m9(errorCode, "");
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: k */
        public void mo42308k(int errorCode, String msg) {
            LessonOnlineManager.this.m42146m9(errorCode, msg);
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: l */
        public void mo42309l() {
            Iterator it = LessonOnlineManager.this.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).mo33193W8();
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: n */
        public void mo42311n() {
            LessonOnlineManager.this.m41823A5();
            EventBus.getDefault().post(new C41393l());
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: o */
        public void mo42312o() {
            for (InterfaceC10943b5 interfaceC10943b5 : LessonOnlineManager.this.f37232b) {
                interfaceC10943b5.mo33209v2();
                interfaceC10943b5.mo33195Z4();
            }
            C11350s1.m43545A().m43611t0(null);
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c, io.agora.rtm.RtmChannelListener
        public void onMemberCountUpdated(int i11) {
            Iterator it = LessonOnlineManager.this.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).onMemberCountUpdated(i11);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onRemoteVideoStats(IRtcEngineEventHandler.RemoteVideoStats remoteVideoStats) {
            UserStatusData userStatusDataM43570I;
            if (C11350s1.m43560d0(remoteVideoStats.uid)) {
                LessonOnlineManager.this.m42004W8(remoteVideoStats);
                return;
            }
            if (remoteVideoStats.width <= 0 || remoteVideoStats.height <= 0 || (userStatusDataM43570I = C11350s1.m43545A().m43570I(remoteVideoStats.uid)) == null) {
                return;
            }
            if ((userStatusDataM43570I.mView == null || userStatusDataM43570I.containStatus(1)) && System.currentTimeMillis() - userStatusDataM43570I.getVideoStopTime() > C23470c.f86893b) {
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------onRemoteVideoStats--------uid===" + remoteVideoStats.uid + "----width=" + remoteVideoStats.width + "---height=" + remoteVideoStats.height + "---receivedBitrate=" + remoteVideoStats.receivedBitrate + "---decoderOutputFrameRate=" + remoteVideoStats.decoderOutputFrameRate + "---rendererOutputFrameRate=" + remoteVideoStats.rendererOutputFrameRate + "---frozenRate=" + remoteVideoStats.frozenRate + "---packetLossRate=" + remoteVideoStats.packetLossRate + "---rxStreamType=" + remoteVideoStats.rxStreamType + "---totalFrozenTime=" + remoteVideoStats.totalFrozenTime);
                LessonOnlineManager.this.m42024Z1(remoteVideoStats.uid);
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: x */
        public void mo42319x(TokenInfo mTokenInfo) {
            if (mTokenInfo != null) {
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                lessonOnlineManager.f37209Q = mTokenInfo;
                lessonOnlineManager.f37286t = mTokenInfo.getChatId();
                LessonOnlineManager lessonOnlineManager2 = LessonOnlineManager.this;
                lessonOnlineManager2.m42098h5(lessonOnlineManager2.f37286t);
                EventBus.getDefault().post(new C32586y(LessonOnlineManager.this.f37286t));
                return;
            }
            LessonOnlineManager lessonOnlineManager3 = LessonOnlineManager.this;
            lessonOnlineManager3.f37209Q = null;
            lessonOnlineManager3.f37286t = lessonOnlineManager3.m42158o3();
            LessonOnlineManager lessonOnlineManager4 = LessonOnlineManager.this;
            lessonOnlineManager4.m42098h5(lessonOnlineManager4.f37286t);
            EventBus.getDefault().post(new C32586y(LessonOnlineManager.this.f37286t));
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: m */
        public void mo42310m() {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onJoinSuccess manager");
            Iterator it = LessonOnlineManager.this.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).mo33197b8();
            }
            LessonOnlineManager.this.m42103ha(1, 0);
            if (LessonOnlineManager.this.m41904K4() > 0) {
                LessonOnlineManager.this.f37220V0.sendEmptyMessageDelayed(LessonOnlineManager.f37129M1, LessonOnlineManager.this.m41904K4() * 1000);
            }
            LessonOnlineManager.this.f37169A.startTime();
            LessonOnlineManager.this.m42015Y1();
            LessonOnlineManager.this.m41949P9();
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onConnectionStateChanged(int state, int reason) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "-----onConnectionStateChanged----state:" + state + ";reason====" + reason);
            if (state == 4) {
                LessonOnlineManager.this.f37220V0.post(new p());
                return;
            }
            if (reason == 8) {
                LessonOnlineManager.this.f37220V0.post(new q());
            } else if (state == 1) {
                C6335d.m22919d().mo22909i(LessonOnlineManager.f37123I1, "onConnectionStateChanged state 1,return");
            } else {
                LessonOnlineManager.this.f37220V0.post(new r());
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onJoinChannelSuccess(String channel, int uid, int elapsed) {
            UserStatusData userStatusDataM43568B;
            super.onJoinChannelSuccess(channel, uid, elapsed);
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, LessonOnlineManager.this.m42149n3() + " =onJoinChannelSuccess uid= " + uid + " =elapsed= " + elapsed + " =channel= " + channel);
            TokenInfo tokenInfo = LessonOnlineManager.this.f37209Q;
            if (tokenInfo != null && TextUtils.equals(tokenInfo.getChannelId(), channel) && (userStatusDataM43568B = C11350s1.m43545A().m43568B()) != null && C11350s1.m43557a0(userStatusDataM43568B.getRole())) {
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                lessonOnlineManager.m42090g6(lessonOnlineManager.f37261k1, false);
                LessonOnlineManager lessonOnlineManager2 = LessonOnlineManager.this;
                lessonOnlineManager2.m42108i6(lessonOnlineManager2.f37258j1);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onLocalVideoStateChanged(Constants.VideoSourceType source, int state, int error) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onLocalVideoStateChanged: source " + source + " state " + state + " error " + error);
            if (source == Constants.VideoSourceType.VIDEO_SOURCE_SCREEN_PRIMARY) {
                if (state == 2) {
                    if (error == 0) {
                        LessonOnlineManager.this.m42121ja(C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid()) + C11350s1.f38502r, false);
                        LessonOnlineManager.this.f37220V0.post(new t());
                        return;
                    }
                    return;
                }
                if ((state == 3 && error == 2) || state == 0) {
                    LessonOnlineManager.this.m41950Q2(C26103i.m106649t(AccountManager.m97946E().m97969F().getPuid()) + C11350s1.f38502r, LessonOnlineManager.f37145c2);
                    LessonOnlineManager.this.f37220V0.post(new u());
                    return;
                }
                return;
            }
            Constants.VideoSourceType videoSourceType = Constants.VideoSourceType.VIDEO_SOURCE_CAMERA_PRIMARY;
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onNetworkQuality(int uid, int txQuality, int rxQuality) {
            int i11;
            int iIntValue;
            C6335d.m22919d().mo22905d(LessonOnlineManager.f37123I1, "onNetWorkQuality------txQuality====" + txQuality + "-----rxQuality===" + rxQuality + " uid:" + uid);
            if (LessonOnlineManager.this.f37239d0 != null) {
                if (uid != 0 && uid != C11350s1.m43545A().f38513i) {
                    if (C11350s1.m43545A().m43581Y(uid) && !C11350s1.m43559c0(uid)) {
                        if (txQuality == 4 || txQuality == 5) {
                            Iterator it = LessonOnlineManager.this.f37232b.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC10943b5) it.next()).mo33205q8(NetWorkQuality.QUALITY_POOR.ordinal(), false);
                            }
                            LessonOnlineManager.this.m42152n6(false, uid);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (txQuality != 6 && rxQuality != 6) {
                    if (rxQuality != 4 && rxQuality != 5) {
                        Iterator it2 = LessonOnlineManager.this.f37232b.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC10943b5) it2.next()).mo33205q8(NetWorkQuality.QUALITY_GOOD.ordinal(), true);
                        }
                        LessonOnlineManager.this.m41939O7(4);
                        return;
                    }
                    Iterator it3 = LessonOnlineManager.this.f37232b.iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC10943b5) it3.next()).mo33205q8(NetWorkQuality.QUALITY_POOR.ordinal(), true);
                    }
                    LessonOnlineManager.this.m42152n6(true, uid);
                    LessonOnlineManager.this.m41939O7(3);
                    return;
                }
                Iterator it4 = LessonOnlineManager.this.f37232b.iterator();
                while (it4.hasNext()) {
                    ((InterfaceC10943b5) it4.next()).mo33205q8(NetWorkQuality.QUALITY_BAD.ordinal(), true);
                }
                LessonOnlineManager.this.m41931N7(3);
                return;
            }
            if (LessonOnlineManager.this.f37242e0 != null) {
                if (uid != 0 && uid != C11350s1.m43545A().f38513i) {
                    if (C11350s1.m43545A().m43582Z(uid) && !C11350s1.m43559c0(uid)) {
                        if (txQuality != 5 && txQuality != 6) {
                            LessonOnlineManager.this.f37223X.put(Integer.valueOf(uid), 0);
                            return;
                        }
                        if (LessonOnlineManager.this.f37223X.containsKey(Integer.valueOf(uid))) {
                            Integer num = (Integer) LessonOnlineManager.this.f37223X.get(Integer.valueOf(uid));
                            if (num == null) {
                                iIntValue = 0;
                            } else {
                                iIntValue = num.intValue();
                            }
                            i11 = iIntValue + 1;
                        } else {
                            i11 = 0;
                        }
                        LessonOnlineManager.this.f37223X.put(Integer.valueOf(uid), Integer.valueOf(i11));
                        C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "NetStatus quality5CountMap add count:" + i11 + " uid:" + uid);
                        if (i11 >= 2) {
                            Iterator it5 = LessonOnlineManager.this.f37232b.iterator();
                            while (it5.hasNext()) {
                                ((InterfaceC10943b5) it5.next()).mo33205q8(NetWorkQuality.QUALITY_POOR.ordinal(), false);
                            }
                            LessonOnlineManager.this.m42152n6(false, uid);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (txQuality != 5 && txQuality != 6) {
                    LessonOnlineManager.this.f37225Y = 0;
                } else {
                    LessonOnlineManager.m41807v1(LessonOnlineManager.this);
                    if (LessonOnlineManager.this.f37225Y >= 2) {
                        C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "NetStatus mySelfNetBadCnt:" + LessonOnlineManager.this.f37225Y);
                        LessonOnlineManager.m41729V3().m42152n6(true, uid);
                    }
                }
                if (rxQuality != 4 && rxQuality != 5) {
                    Iterator it6 = LessonOnlineManager.this.f37232b.iterator();
                    while (it6.hasNext()) {
                        ((InterfaceC10943b5) it6.next()).mo33205q8(NetWorkQuality.QUALITY_GOOD.ordinal(), true);
                    }
                    LessonOnlineManager.this.m41939O7(2);
                    return;
                }
                Iterator it7 = LessonOnlineManager.this.f37232b.iterator();
                while (it7.hasNext()) {
                    ((InterfaceC10943b5) it7.next()).mo33205q8(NetWorkQuality.QUALITY_POOR.ordinal(), true);
                }
                LessonOnlineManager.this.m41939O7(1);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onRemoteAudioStateChanged(int uid, int state, int reason, int elapsed) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onRemoteAudioStateChanged:" + uid + ";" + reason);
            if (!C11350s1.m43560d0(uid)) {
                if (reason == 5) {
                    C11350s1.m43545A().m43595k(uid, 2);
                    return;
                }
                if (reason == 6) {
                    C11350s1.m43545A().m43605q0(uid, 2);
                    try {
                        UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(uid);
                        if (userStatusDataM43570I != null && userStatusDataM43570I.containStatus(8)) {
                            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onRemoteAudioStateChanged open misc uid:" + uid);
                            LessonOnlineManager.this.f37220V0.removeMessages(10001);
                            Message messageObtainMessage = LessonOnlineManager.this.f37220V0.obtainMessage(10001);
                            messageObtainMessage.arg1 = uid;
                            LessonOnlineManager.this.f37220V0.sendMessageDelayed(messageObtainMessage, C23470c.f86893b);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler
        public void onUserOffline(int uid, int reason) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onUserOffline====uid" + uid + "----reason===" + reason);
            if (C11350s1.m43560d0(uid)) {
                LessonOnlineManager.this.m41950Q2(uid, LessonOnlineManager.f37145c2);
            } else if (reason != 2) {
                C11350s1.m43545A().m43599n0(uid);
                C11350s1.m43545A().m43597l0();
                Iterator it = LessonOnlineManager.this.f37232b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC10943b5) it.next()).mo33200k5();
                }
            }
            LessonOnlineManager.this.m41858E6(String.valueOf(uid));
            LessonOnlineManager.this.m41851D7(uid);
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c, io.agora.rtc2.IRtcEngineEventHandler
        public void onVideoSizeChanged(Constants.VideoSourceType source, int uid, int width, int height, int rotation) {
            UserStatusData userStatusDataM43570I;
            C6335d.m22919d().mo22909i(LessonOnlineManager.f37123I1, LessonOnlineManager.this.m42149n3() + " = onVideoSizeChanged = " + uid + " =width= " + width + " =height= " + height + " = rotation= " + rotation);
            if (C11350s1.m43560d0(uid)) {
                userStatusDataM43570I = C11350s1.m43545A().m43569G();
            } else {
                userStatusDataM43570I = C11350s1.m43545A().m43570I(uid);
            }
            if (userStatusDataM43570I != null) {
                userStatusDataM43570I.setScreenSize(width, height);
                return;
            }
            C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "onVideoSizeChanged e = " + uid);
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: p */
        public void mo42313p(RtmChannelMember rtmChannelMember, String myChannel) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onMemberJoined====" + rtmChannelMember.getUserId() + "----" + rtmChannelMember.getChannelId());
            String channelId = rtmChannelMember.getChannelId();
            int iM106650u = C26103i.m106650u(rtmChannelMember.getUserId(), -1);
            if (iM106650u >= 0) {
                if (!TextUtils.isEmpty(channelId) && channelId.endsWith("waitRoom")) {
                    C11350s1.m43545A().m43593j(rtmChannelMember);
                    C11350s1.m43545A().m43622z0();
                    return;
                }
                if ((TextUtils.isEmpty(channelId) || !channelId.endsWith("middlePage") || !C11350s1.m43558b0(String.valueOf(iM106650u))) && TextUtils.equals(rtmChannelMember.getChannelId(), myChannel)) {
                    if (!TextUtils.isEmpty(channelId) && channelId.endsWith("group")) {
                        Iterator it = LessonOnlineManager.this.f37232b.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC10943b5) it.next()).mo33200k5();
                        }
                        return;
                    }
                    if (C11350s1.m43563i0(C11350s1.m43546C(iM106650u))) {
                        LessonOnlineManager.this.f37235c.clear();
                    }
                    if (C11350s1.m43558b0(String.valueOf(iM106650u))) {
                        LessonOnlineManager.this.m41938O6();
                    }
                    if (!C11350s1.m43560d0(iM106650u)) {
                        if (TextUtils.equals(myChannel, LessonOnlineManager.this.m42070e4())) {
                            LessonOnlineManager.this.m41946P6(iM106650u);
                        }
                        if (LessonOnlineManager.this.m42202t3() == 3) {
                            LessonOnlineManager.this.m41971S7(iM106650u);
                        }
                        if (LessonOnlineManager.this.f37221W != null) {
                            LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                            lessonOnlineManager.m42154n8(lessonOnlineManager.f37230a0, iM106650u);
                        }
                    }
                    C11350s1.m43545A().m43591h(rtmChannelMember);
                    C11350s1.m43545A().m43597l0();
                    Iterator it2 = LessonOnlineManager.this.f37232b.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC10943b5) it2.next()).mo33200k5();
                    }
                }
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: q */
        public void mo42314q(RtmChannelMember rtmChannelMember, String myChannel) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onMemberLeft====" + rtmChannelMember.getUserId() + "----" + rtmChannelMember.getChannelId());
            String channelId = rtmChannelMember.getChannelId();
            int iM106650u = C26103i.m106650u(rtmChannelMember.getUserId(), -1);
            int i11 = C11350s1.f38502r;
            if (iM106650u > i11) {
                iM106650u -= i11;
            }
            if (iM106650u >= 0) {
                if (!TextUtils.isEmpty(channelId) && channelId.endsWith("waitRoom")) {
                    C11350s1.m43545A().m43607r0(rtmChannelMember);
                    C11350s1.m43545A().m43622z0();
                    return;
                }
                if (TextUtils.equals(rtmChannelMember.getChannelId(), myChannel)) {
                    if (!TextUtils.isEmpty(channelId) && channelId.endsWith("group")) {
                        Iterator it = LessonOnlineManager.this.f37232b.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC10943b5) it.next()).mo33200k5();
                        }
                        return;
                    }
                    if (C11350s1.m43563i0(C11350s1.m43546C(iM106650u))) {
                        LessonOnlineManager.this.f37235c.clear();
                    }
                    C11350s1.m43545A().m43599n0(iM106650u);
                    C11350s1.m43545A().m43597l0();
                    Iterator it2 = LessonOnlineManager.this.f37232b.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC10943b5) it2.next()).mo33200k5();
                    }
                }
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: s */
        public void mo42315s(int uid, int state, int reason, int elapsed, int screenShare) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------onRemoteVideoStateChanged--------uid===" + uid + "----state===" + state + "---reason===" + reason + " ---screenShare=== " + screenShare);
            boolean zM43560d0 = C11350s1.m43560d0(uid);
            if (state != 2 && state != 1) {
                if (state == 0 && reason != 3) {
                    if (zM43560d0) {
                        LessonOnlineManager.this.m41950Q2(uid, screenShare);
                    } else {
                        UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(uid);
                        if (LessonOnlineManager.this.f37242e0 != null && userStatusDataM43570I != null) {
                            LessonOnlineManager.this.f37242e0.m43513l(userStatusDataM43570I, false, null);
                        }
                        C11350s1.m43545A().m43595k(uid, 1);
                    }
                }
            } else {
                if (zM43560d0) {
                    LessonOnlineManager.this.m41996V8(uid, screenShare);
                }
                if (zM43560d0) {
                    if (C11350s1.m43559c0(uid)) {
                        LessonOnlineManager.this.m42051c2();
                        if (LessonOnlineManager.this.f37239d0 != null) {
                            LessonOnlineManager.this.f37239d0.m43161i0(uid, true);
                        }
                    }
                    C11350s1.m43545A().m43595k(C11350s1.m43549F(uid), 4);
                } else {
                    C11350s1.m43545A().m43605q0(uid, 1);
                    if (reason == 4 || reason == 2) {
                        Iterator it = LessonOnlineManager.this.f37232b.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC10943b5) it.next()).mo33188Q2(uid);
                        }
                    }
                }
                if (LessonOnlineManager.this.f37221W != null && LessonOnlineManager.this.f37221W.mRecordData != null) {
                    LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                    if (lessonOnlineManager.f37209Q == null) {
                        int iM42203t4 = lessonOnlineManager.m42203t4();
                        LessonOnlineManager lessonOnlineManager2 = LessonOnlineManager.this;
                        if (lessonOnlineManager2.f37284s0 != iM42203t4) {
                            lessonOnlineManager2.f37284s0 = iM42203t4;
                            lessonOnlineManager2.f37220V0.post(new w());
                        }
                    }
                }
            }
            if (LessonOnlineManager.this.f37221W != null && LessonOnlineManager.this.f37221W.mRecordData != null) {
                LessonOnlineManager lessonOnlineManager3 = LessonOnlineManager.this;
                if (lessonOnlineManager3.f37209Q == null) {
                    int iM42203t42 = lessonOnlineManager3.m42203t4();
                    LessonOnlineManager lessonOnlineManager4 = LessonOnlineManager.this;
                    if (lessonOnlineManager4.f37284s0 != iM42203t42) {
                        lessonOnlineManager4.f37284s0 = iM42203t42;
                        lessonOnlineManager4.f37220V0.post(new x());
                    }
                }
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: t */
        public void mo42316t(String channel, int uid, String filePath, int width, int height, int errCode) {
            C6335d.m22919d().mo22905d("SnapShot", "channel==" + channel + "uid==" + uid + "errCode==" + errCode);
            if (!TextUtils.isEmpty(filePath) && errCode >= 0) {
                LessonOnlineManager.this.f37170A0.add(new SnapShotImage(channel, uid, filePath, width, height, LessonOnlineManager.this.m42176q3()));
                if (!LessonOnlineManager.this.f37305z0) {
                    LessonOnlineManager.this.f37220V0.post(new s());
                }
            }
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: v */
        public void mo42317v(String channel, int uid, boolean enabled) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "onUserEnableLocalVideo====uid" + uid + "----enabled===" + enabled);
            if (enabled) {
                if (C11350s1.m43560d0(uid)) {
                    LessonOnlineManager.this.m42121ja(uid, false);
                    return;
                }
                if (TextUtils.equals(channel, LessonOnlineManager.this.m42070e4())) {
                    LessonOnlineManager.this.m42024Z1(uid);
                    return;
                }
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, channel + "=onUserEnableLocalVideo= not main =" + LessonOnlineManager.this.m42070e4());
                return;
            }
            if (C11350s1.m43545A().m43581Y(uid)) {
                LessonOnlineManager.this.m41950Q2(uid, LessonOnlineManager.f37145c2);
                return;
            }
            UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(uid);
            if (LessonOnlineManager.this.f37242e0 != null && userStatusDataM43570I != null) {
                LessonOnlineManager.this.f37242e0.m43513l(userStatusDataM43570I, false, null);
            }
            C11350s1.m43545A().m43595k(uid, 1);
        }

        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c
        /* renamed from: w */
        public void mo42318w(final int uid, int elapsed, String channel) {
            boolean z11;
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, LessonOnlineManager.this.m42149n3() + " =onUserJoined uid= " + uid + " =elapsed= " + elapsed + " =channel= " + channel);
            if (!C11350s1.m43560d0(uid)) {
                if (TextUtils.equals(channel, LessonOnlineManager.this.m42070e4())) {
                    LessonOnlineManager.this.m41946P6(uid);
                }
                TokenInfo tokenInfo = LessonOnlineManager.this.f37209Q;
                boolean z12 = true;
                if (tokenInfo != null && TextUtils.equals(tokenInfo.getChannelId(), channel)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                if (lessonOnlineManager.f37209Q != null || !TextUtils.equals(channel, lessonOnlineManager.m42070e4())) {
                    z12 = false;
                }
                if (z11 || z12) {
                    C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, LessonOnlineManager.this.m42070e4() + " =onUserJoined group= " + z11 + " =main= " + z12);
                    C11350s1.m43545A().m43586e(uid, false);
                    C11350s1.m43545A().m43597l0();
                    Iterator it = LessonOnlineManager.this.f37232b.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC10943b5) it.next()).mo33200k5();
                    }
                }
            }
            if (!TextUtils.isEmpty(channel) && channel.endsWith("waitRoom")) {
                C11350s1.m43545A().m43592i(uid);
                C11350s1.m43545A().m43622z0();
            }
            if (!TextUtils.isEmpty(channel) && channel.endsWith("middlePage")) {
                C11350s1.m43558b0(String.valueOf(uid));
            }
            LessonOnlineManager.this.m41850D6(String.valueOf(uid));
            if (C11350s1.m43545A().f38514j == uid) {
                LessonOnlineManager.this.m42033a2(uid);
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onAudioRouteChanged(int routing) {
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0029  */
        @Override // com.chaoxing.mobile.conferencesw.bean.C11277c, io.agora.rtm.RtmClientListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onMessageReceived(RtmMessage rtmMessage, String s11) {
            int iOptInt;
            if (rtmMessage != null) {
                if (TextUtils.equals(s11, C11350s1.m43545A().f38513i + "")) {
                    if (rtmMessage == null || !rtmMessage.getText().contains(C8560b.f28111k0)) {
                        return;
                    }
                }
            }
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "peer_onMessageReceived:" + s11 + ";" + rtmMessage.getText());
            if (rtmMessage.getText().contains("userDevStatus")) {
                LessonOnlineManager.this.m42236wa(rtmMessage.getText(), s11);
            }
            if (rtmMessage.getText().contains(C8560b.f28111k0)) {
                LessonOnlineManager.this.f37220V0.post(new d(rtmMessage));
            }
            if (rtmMessage.getText().contains("setPutScreenSoundOpen")) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(rtmMessage.getText()).optJSONObject("setPutScreenSoundOpen");
                    if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("type", -1)) != -1) {
                        LessonOnlineManager lessonOnlineManagerM41732W3 = LessonOnlineManager.m41732W3(LessonOnlineManager.this.f37229a);
                        boolean z11 = true;
                        if (iOptInt != 1) {
                            z11 = false;
                        }
                        lessonOnlineManagerM41732W3.m42091g7(z11);
                    }
                } catch (Exception unused) {
                }
            }
            if (rtmMessage.getText().contains("setScreenSoundOpen")) {
                LessonOnlineManager.this.f37220V0.post(new e(rtmMessage));
            }
            if (rtmMessage.getText().contains("handleWaitRoomIO")) {
                LessonOnlineManager.this.f37220V0.post(new f(rtmMessage, s11));
            }
            if (rtmMessage.getText().contains("handleMoveToWaitRoom")) {
                LessonOnlineManager.this.f37220V0.post(new g(rtmMessage, s11));
            }
            if (rtmMessage.getText().contains("kickMember")) {
                LessonOnlineManager.this.f37220V0.post(new h(rtmMessage));
            }
            if (rtmMessage.getText().contains(C41201c.f149581K)) {
                m42297D(rtmMessage.getText());
            }
            if (TextUtils.equals(rtmMessage.getText(), "muteVideoPeer")) {
                LessonOnlineManager.this.f37220V0.post(new i());
                LessonOnlineManager.this.f37288t1 = false;
            }
            if (TextUtils.equals(rtmMessage.getText(), "unmuteAudioPeer")) {
                LessonOnlineManager.this.f37220V0.post(new j(s11));
            }
            if (rtmMessage.getText().contains("refuseUnmutePeer")) {
                LessonOnlineManager.this.m41845C9(rtmMessage.getText());
            }
            if (TextUtils.equals(rtmMessage.getText(), "unmuteVideoPeer")) {
                LessonOnlineManager.this.f37220V0.post(new l(s11));
            }
            if (rtmMessage.getText().contains(C41201c.f149576F)) {
                UserStatusData userStatusDataM43571J = C11350s1.m43545A().m43571J(s11);
                C11350s1.m43545A().m43584c(s11);
                if (userStatusDataM43571J != null) {
                    userStatusDataM43571J.setRole(C11350s1.m43546C(userStatusDataM43571J.mUid));
                }
                C11350s1.m43545A().m43597l0();
            }
            if (TextUtils.equals(rtmMessage.getText(), "muteAudioPeer")) {
                LessonOnlineManager.this.f37220V0.post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        LessonOnlineManager.C11051t2.m42295z(this.f38199a);
                    }
                });
            }
            if (TextUtils.equals(rtmMessage.getText(), "kickPeer")) {
                LessonOnlineManager.this.f37220V0.post(new m());
            }
            if (rtmMessage.getText().contains("groupManagerDiscussToPeer") && C11350s1.m43547D(s11) != MeetRole.SPECTATOR) {
                try {
                    JSONObject jSONObjectOptJSONObject2 = new JSONObject(rtmMessage.getText()).optJSONObject("groupManagerDiscussToPeer");
                    if (jSONObjectOptJSONObject2 != null) {
                        int iOptInt2 = jSONObjectOptJSONObject2.optInt("action");
                        String strOptString = jSONObjectOptJSONObject2.optString("groupId");
                        jSONObjectOptJSONObject2.optString("activityTitle");
                        jSONObjectOptJSONObject2.optLong("activityId");
                        if (!TextUtils.isEmpty(strOptString)) {
                            LessonOnlineManager.this.f37220V0.post(new n(strOptString, iOptInt2));
                        }
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            if (rtmMessage.getText().contains("groupToPeer")) {
                try {
                    JSONObject jSONObjectOptJSONObject3 = new JSONObject(rtmMessage.getText()).optJSONObject("groupToPeer");
                    if (jSONObjectOptJSONObject3 != null) {
                        LessonOnlineManager.this.m42200sa(jSONObjectOptJSONObject3.optString("action"), jSONObjectOptJSONObject3.optString("activityId"), jSONObjectOptJSONObject3.optLong("groupId"), jSONObjectOptJSONObject3.optLong("targetGroupId"), jSONObjectOptJSONObject3.optLong("puid") + "");
                    }
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
            }
            if (rtmMessage.getText().contains("violationWarning")) {
                LessonOnlineManager.this.f37220V0.post(new o(rtmMessage));
            }
        }

        @Override // io.agora.rtc2.IRtcEngineEventHandler, io.agora.rtc2.IAgoraEventHandler
        public void onVideoSubscribeStateChanged(String channel, int uid, int oldState, int newState, int elapseSinceLastState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t3 */
    public class DialogInterfaceOnClickListenerC11052t3 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11052t3() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LessonOnlineManager.this.m41849D5();
            LessonOnlineManager.this.m42060d2();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$t4 */
    public class DialogInterfaceOnDismissListenerC11053t4 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC11053t4() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$u */
    public class C11054u implements Observer<C32518b<TData<MeetRecordData>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$u$a */
        public class a extends C2815a<RecordData> {
            public a() {
            }
        }

        public C11054u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<MeetRecordData>> tDataApiResponse) {
            TData<MeetRecordData> tData;
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "click continueRecord...");
            if (tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null) {
                if (tData.getResult() != 1) {
                    C6335d.m22919d().m23008u().mo22911w(LessonOnlineManager.f37123I1, "continueRecord" + tData.getErrorMsg());
                    return;
                }
                if (tData.getData() != null && !TextUtils.isEmpty(tData.getData().recordData)) {
                    MeetRecordData data = tData.getData();
                    RecordData recordData = (RecordData) C41243d.m166798a().m107936s(data.recordData, new a().m2969g());
                    data.mRecordData = recordData;
                    if (recordData != null && TextUtils.equals(recordData.recordPuid, AccountManager.m97946E().m97969F().getPuid())) {
                        LessonOnlineManager.this.f37221W = data;
                    }
                    LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                    lessonOnlineManager.f37230a0 = 3;
                    lessonOnlineManager.m42137l8(3);
                    Iterator it = LessonOnlineManager.this.f37232b.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC10943b5) it.next()).mo33212z7();
                    }
                    LessonOnlineManager.this.f37220V0.sendEmptyMessageDelayed(LessonOnlineManager.f37130N1, LessonOnlineManager.this.f37199L * 1000);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$u0 */
    public class RunnableC11055u0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11055u0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LessonOnlineManager.this.m42191ra();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$u1 */
    public class C11056u1 implements ResultCallback {

        /* renamed from: a */
        public final /* synthetic */ boolean f37492a;

        /* renamed from: b */
        public final /* synthetic */ boolean f37493b;

        /* renamed from: c */
        public final /* synthetic */ LessonGroupMember f37494c;

        /* renamed from: d */
        public final /* synthetic */ String f37495d;

        /* renamed from: e */
        public final /* synthetic */ String f37496e;

        /* renamed from: f */
        public final /* synthetic */ long f37497f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$u1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String taskGroupName;
                NBSRunnableInstrumentation.preRunMethod(this);
                C11056u1 c11056u1 = C11056u1.this;
                if (c11056u1.f37492a && c11056u1.f37493b) {
                    C6518a.m23606k(LessonOnlineManager.this.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_screen_share_handup_tip)).m23618n(17, 0, 0).m23623s();
                }
                C11056u1 c11056u12 = C11056u1.this;
                LessonOnlineManager.this.f37251h0 = c11056u12.f37492a;
                LessonGroupMember lessonGroupMember = c11056u12.f37494c;
                if (lessonGroupMember == null) {
                    taskGroupName = "";
                } else {
                    taskGroupName = lessonGroupMember.getTaskGroupName();
                }
                String str = taskGroupName;
                C11056u1 c11056u13 = C11056u1.this;
                RaiseHandsPerson raiseHandsPerson = new RaiseHandsPerson(c11056u13.f37495d, c11056u13.f37496e, str, c11056u13.f37497f);
                C11056u1 c11056u14 = C11056u1.this;
                if (c11056u14.f37492a) {
                    if (!LessonOnlineManager.this.f37181E.contains(raiseHandsPerson)) {
                        LessonOnlineManager.this.f37181E.add(raiseHandsPerson);
                        LessonOnlineManager.f37163u2 = false;
                        C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendApplyScreenShareMessage...add");
                    }
                } else {
                    LessonOnlineManager.this.f37181E.remove(raiseHandsPerson);
                    C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendApplyScreenShareMessage...remove");
                }
                LessonOnlineManager.this.f37190H.postValue(LessonOnlineManager.this.f37181E);
                Iterator it = LessonOnlineManager.this.f37232b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC10943b5) it.next()).mo33202n7();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C11056u1(final boolean val$handup, final boolean val$showHandupToast, final LessonGroupMember val$lessonGroupMember, final String val$puid, final String val$name, final long val$shareApplyTime) {
            this.f37492a = val$handup;
            this.f37493b = val$showHandupToast;
            this.f37494c = val$lessonGroupMember;
            this.f37495d = val$puid;
            this.f37496e = val$name;
            this.f37497f = val$shareApplyTime;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            if (errorInfo == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------sendApplyScreenShareMessage-------" + errorInfo.toString());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            LessonOnlineManager.this.f37220V0.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$u2 */
    public class DialogInterfaceOnClickListenerC11057u2 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f37499a;

        /* renamed from: b */
        public final /* synthetic */ CheckBox f37500b;

        public DialogInterfaceOnClickListenerC11057u2(final int val$uid, final CheckBox val$cb) {
            this.f37499a = val$uid;
            this.f37500b = val$cb;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            LessonOnlineManager.this.m41918M2(this.f37499a, this.f37500b.isChecked() ? 1 : 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$u3 */
    public class DialogInterfaceOnClickListenerC11058u3 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11058u3() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            Iterator it = LessonOnlineManager.this.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).mo33184J6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$u4 */
    public class C11059u4 implements Observer<C32518b<TData<String>>> {
        public C11059u4() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            TData<String> tData;
            if (!tDataApiResponse.m132375f()) {
                if (tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1) {
                    LessonOnlineManager.this.f37236c0 = 0;
                    LessonOnlineManager.this.m42137l8(1);
                    LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                    if (lessonOnlineManager.f37230a0 != 1) {
                        lessonOnlineManager.f37230a0 = 1;
                        if (lessonOnlineManager.f37211R != null) {
                            LessonOnlineManager.this.f37211R.autoRecordTime = null;
                        }
                        Iterator it = LessonOnlineManager.this.f37232b.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC10943b5) it.next()).mo33212z7();
                        }
                        return;
                    }
                    return;
                }
                LessonOnlineManager.this.f37236c0++;
                if (LessonOnlineManager.this.f37236c0 > 3) {
                    LessonOnlineManager.this.f37236c0 = 0;
                    LessonOnlineManager.this.f37220V0.removeMessages(LessonOnlineManager.f37130N1);
                    LessonOnlineManager.this.m42034a3();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$v */
    public class C11060v implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ int f37504a;

        public C11060v(final int val$uid) {
            this.f37504a = val$uid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    TData<String> tData = apiResponse.f125855c;
                    if (tData != null && tData.getResult() == 1) {
                        LessonOnlineManager.this.m42249y5(this.f37504a);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$v0 */
    public class C11061v0 implements Observer<C32518b<TData<String>>> {
        public C11061v0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            TData<String> tData;
            if (tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null) {
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "stopGroupActivity = " + tData.getResult() + " = " + tData.getMsg());
                if (tData.getResult() == 1) {
                    LessonOnlineManager.this.m42189r8(null);
                    LessonOnlineManager.this.f37235c.clear();
                    LessonOnlineManager.this.m41849D5();
                    Iterator it = LessonOnlineManager.this.f37232b.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC10943b5) it.next()).mo33192W();
                    }
                    return;
                }
                C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "stopGroupActivity = error = " + tData.getErrorMsg());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$v1 */
    public class DialogInterfaceOnClickListenerC11062v1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11062v1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$v2 */
    public class C11063v2 implements ResultCallback<Void> {

        /* renamed from: a */
        public final /* synthetic */ int f37508a;

        /* renamed from: b */
        public final /* synthetic */ int f37509b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$v2$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11063v2 c11063v2 = C11063v2.this;
                if (c11063v2.f37508a == c11063v2.f37509b) {
                    C6518a.m23606k(LessonOnlineManager.this.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_open_others_video)).m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C11063v2(final int val$id, final int val$uid) {
            this.f37508a = val$id;
            this.f37509b = val$uid;
        }

        @Override // io.agora.rtm.ResultCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void aVoid) {
            LessonOnlineManager.this.f37220V0.post(new a());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$v3 */
    public class CountDownTimerC11064v3 extends CountDownTimer {
        public CountDownTimerC11064v3(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            CustomerDialog customerDialog = LessonOnlineManager.this.f37270n1;
            if (customerDialog != null) {
                customerDialog.dismiss();
            }
            LessonOnlineManager.this.m41849D5();
            LessonOnlineManager.this.m42060d2();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            long j11 = millisUntilFinished / 1000;
            LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
            if (j11 != lessonOnlineManager.f37290u0 / 1000) {
                lessonOnlineManager.f37290u0 = millisUntilFinished;
                CustomerDialog customerDialog = lessonOnlineManager.f37270n1;
                if (customerDialog != null) {
                    if (j11 > 0) {
                        customerDialog.m24872n().setText(((Object) LessonOnlineManager.this.f37229a.getText(C8207R.string.course_online_back_to_class)) + "(" + j11 + "s)");
                    } else {
                        customerDialog.m24872n().setText(LessonOnlineManager.this.f37229a.getText(C8207R.string.course_online_back_to_class));
                    }
                }
                CustomerDialog customerDialog2 = LessonOnlineManager.this.f37270n1;
                if (customerDialog2 == null || !customerDialog2.isShowing()) {
                    Iterator it = LessonOnlineManager.this.f37232b.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC10943b5) it.next()).mo33184J6();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$v4 */
    public class C11065v4 implements Observer<C32518b<TData<String>>> {
        public C11065v4() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$w */
    public class C11066w implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ SnapShotImage f37513a;

        public C11066w(final SnapShotImage val$snapShotImage) {
            this.f37513a = val$snapShotImage;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            if (result.getStatus() == 1) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (cloudDiskFile1 != null && !C33960f.m137127c(cloudDiskFile1.getObjectId()) && C33960f.m137137m(cloudDiskFile1.getPreviewUrl())) {
                    String str = String.format(cloudDiskFile1.getPreviewUrl() + "?rw=%d&rh=%d&_fileSize=%s&_orientation=1", Integer.valueOf(this.f37513a.getWidth()), Integer.valueOf(this.f37513a.getHeight()), cloudDiskFile1.getSize());
                    C6335d.m22919d().mo22909i("SnapShot", str);
                    this.f37513a.setImgUrl(str);
                    LessonOnlineManager.this.m42130ka(this.f37513a);
                    return;
                }
            } else {
                C6518a.m23606k(LessonOnlineManager.this.f37229a, result.getMessage()).m23623s();
            }
            LessonOnlineManager.this.f37170A0.remove(this.f37513a);
            if (LessonOnlineManager.this.f37170A0.isEmpty()) {
                LessonOnlineManager.this.f37305z0 = false;
            } else {
                LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                lessonOnlineManager.m42263za((SnapShotImage) lessonOnlineManager.f37170A0.get(0));
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int upload, int total) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$w0 */
    public class C11067w0 implements RKConfRequestCallBack {
        public C11067w0() {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            C6335d.m22919d().mo22909i(LessonOnlineManager.f37123I1, "onSuccess---sendStopGroupActivityMsg...1 rkConfErrorCode:" + rkConfErrorCode.getCode() + " " + rkConfErrorCode.getDescription());
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            C6335d.m22919d().mo22909i(LessonOnlineManager.f37123I1, "onSuccess---sendStopGroupActivityMsg...1");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$w1 */
    public class DialogInterfaceOnClickListenerC11068w1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11068w1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$w2 */
    public class C11069w2 implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ int f37517a;

        /* renamed from: b */
        public final /* synthetic */ int f37518b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$w2$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C11069w2 c11069w2 = C11069w2.this;
                if (c11069w2.f37517a == c11069w2.f37518b) {
                    C6518a.m23606k(LessonOnlineManager.this.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_open_others_video)).m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C11069w2(final int val$id, final int val$uid) {
            this.f37517a = val$id;
            this.f37518b = val$uid;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            LessonOnlineManager.this.f37220V0.post(new a());
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$w3 */
    public class RunnableC11070w3 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$memberPuid;
        final /* synthetic */ int val$op;
        final /* synthetic */ String val$operator;

        public RunnableC11070w3(final String val$memberPuid, final int val$op, final String val$operator) {
            this.val$memberPuid = val$memberPuid;
            this.val$op = val$op;
            this.val$operator = val$operator;
        }

        @Override // java.lang.Runnable
        public void run() {
            MeetRole meetRole;
            MeetRole meetRole2;
            NBSRunnableInstrumentation.preRunMethod(this);
            C11350s1 c11350s1M43545A = C11350s1.m43545A();
            String str = this.val$memberPuid;
            if (this.val$op == 1) {
                if (C11350s1.m43547D(str) == MeetRole.SPECTATOR) {
                    meetRole = MeetRole.ASS_SPECTATOR;
                } else {
                    meetRole = MeetRole.ASSISTANT;
                }
            } else if (C11350s1.m43547D(str) == MeetRole.ASS_SPECTATOR) {
                meetRole = MeetRole.SPECTATOR;
            } else {
                meetRole = MeetRole.STUDENT;
            }
            c11350s1M43545A.m43620y0(str, meetRole);
            if (TextUtils.equals(this.val$memberPuid, AccountManager.m97946E().m97969F().getPuid())) {
                if (this.val$op != 1) {
                    LessonOnlineManager.this.m42214u6(this.val$memberPuid);
                } else {
                    ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(LessonOnlineManager.this.f37229a).m139873P(this.val$operator);
                    String showName = this.val$memberPuid;
                    if (contactPersonInfoM139873P != null) {
                        showName = contactPersonInfoM139873P.getShowName();
                    }
                    LessonOnlineManager.this.m41885H9(showName + LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_has_been_set_assistant));
                    LessonOnlineManager.this.m42241x6(this.val$memberPuid);
                }
                for (InterfaceC10943b5 interfaceC10943b5 : LessonOnlineManager.this.f37232b) {
                    int i11 = this.val$op;
                    LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                    interfaceC10943b5.mo33210w7(i11, lessonOnlineManager.f37209Q, lessonOnlineManager.f37205O);
                }
                if (!C11350s1.m43558b0(this.val$memberPuid) && C11330m.f38452x == 0) {
                    C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "joinWaitingRoom joinWaitingTeacherInRoomChannel");
                } else {
                    LessonOnlineManager.this.m41881H5();
                }
                if (C11350s1.m43558b0(this.val$memberPuid) && C11330m.f38446r == 1) {
                    LessonOnlineManager.this.m42231w5();
                    C6335d.m22919d().m23008u().mo22905d(LessonOnlineManager.f37123I1, "joinWaitingRoom joinWaitingRoomChannel");
                } else {
                    LessonOnlineManager.this.m41865F5();
                }
            }
            Iterator it = LessonOnlineManager.this.f37232b.iterator();
            while (it.hasNext()) {
                ((InterfaceC10943b5) it.next()).mo33183H7();
            }
            LessonOnlineManager.this.m42182qa();
            if (TextUtils.equals(this.val$memberPuid, AccountManager.m97946E().m97969F().getPuid())) {
                EventBus eventBus = EventBus.getDefault();
                if (this.val$op == 1) {
                    if (C11350s1.m43547D(this.val$memberPuid) == MeetRole.SPECTATOR) {
                        meetRole2 = MeetRole.ASS_SPECTATOR;
                    } else {
                        meetRole2 = MeetRole.ASSISTANT;
                    }
                } else if (C11350s1.m43547D(this.val$memberPuid) == MeetRole.ASS_SPECTATOR) {
                    meetRole2 = MeetRole.SPECTATOR;
                } else {
                    meetRole2 = MeetRole.STUDENT;
                }
                eventBus.post(new C41385d(meetRole2, LessonOnlineManager.this.f37286t, this.val$memberPuid));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$w4 */
    public static class C11071w4 implements RKConfRequestCallBack {

        /* renamed from: a */
        public ResultCallback f37520a;

        /* renamed from: b */
        public boolean f37521b;

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            ErrorInfo errorInfo = rkConfErrorCode != null ? new ErrorInfo(rkConfErrorCode.getCode(), rkConfErrorCode.getDescription()) : null;
            ResultCallback resultCallback = this.f37520a;
            if (resultCallback != null) {
                resultCallback.onFailure(errorInfo);
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            ResultCallback resultCallback = this.f37520a;
            if (resultCallback != null) {
                resultCallback.onSuccess(o11);
            }
        }

        public C11071w4(ResultCallback callback, boolean isWaintting) {
            this.f37520a = callback;
            this.f37521b = isWaintting;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$x */
    public class C11072x implements RKConfRequestCallBack {
        public C11072x() {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            C6335d.m22919d().mo22909i(LessonOnlineManager.f37123I1, "send teacherIsCome failed:" + rkConfErrorCode);
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            C6335d.m22919d().mo22909i(LessonOnlineManager.f37123I1, "send teacherIsCome success");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$x0 */
    public class C11073x0 implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ ResultCallback f37523a;

        public C11073x0(final ResultCallback val$callback) {
            this.f37523a = val$callback;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            C6335d.m22919d().mo22909i(LessonOnlineManager.f37123I1, "onFailed---sendStopGroupActivityMsg...");
            ResultCallback resultCallback = this.f37523a;
            if (resultCallback != null) {
                resultCallback.onFailure(new ErrorInfo(rkConfErrorCode.getCode(), rkConfErrorCode.getDescription()));
            }
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            C6335d.m22919d().mo22909i(LessonOnlineManager.f37123I1, "onSuccess---sendStopGroupActivityMsg...");
            ResultCallback resultCallback = this.f37523a;
            if (resultCallback != null) {
                resultCallback.onSuccess(o11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$x1 */
    public class DialogInterfaceOnClickListenerC11074x1 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f37525a;

        public DialogInterfaceOnClickListenerC11074x1(final boolean val$mute) {
            this.f37525a = val$mute;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            LessonOnlineManager.this.m42056c7(this.f37525a, LessonOnlineManager.this.m42029Z6(this.f37525a));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$x2 */
    public class C11075x2 implements ResultCallback {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f37527a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$x2$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendMessageByVirtual onSuccess");
                LessonOnlineManager.this.m42050ba();
                LessonOnlineManager.this.m41832B5(true, -1);
                InterfaceC24110v interfaceC24110v = C11075x2.this.f37527a;
                if (interfaceC24110v != null) {
                    interfaceC24110v.mo30046a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$x2$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ErrorInfo val$errorInfo;

            public b(final ErrorInfo val$errorInfo) {
                this.val$errorInfo = val$errorInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendMessageByVirtual onFailure :" + this.val$errorInfo);
                LessonOnlineManager.this.m41832B5(true, -1);
                InterfaceC24110v interfaceC24110v = C11075x2.this.f37527a;
                if (interfaceC24110v != null) {
                    interfaceC24110v.mo30046a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C11075x2(final InterfaceC24110v val$operable) {
            this.f37527a = val$operable;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            LessonOnlineManager.this.f37220V0.post(new b(errorInfo));
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            LessonOnlineManager.this.f37220V0.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$x3 */
    public class C11076x3 implements Observer<C32518b<Clazz>> {
        public C11076x3() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Clazz> apiResponse) {
            Clazz clazz;
            Clazz clazz2;
            Course course;
            if (apiResponse.m132376g() && (clazz = apiResponse.f125855c) != null && (course = (clazz2 = clazz).course) != null && !TextUtils.isEmpty(course.f23564id)) {
                C11559b.m44301l(LessonOnlineManager.this.f37229a).m44308m(clazz2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$x4 */
    public static class C11077x4 implements Comparator<UserStatusData> {

        /* renamed from: a */
        public List<String> f37530a;

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(UserStatusData o12, UserStatusData o22) {
            if (o12 == null) {
                return 1;
            }
            if (o22 == null || o12.getUid() == C11350s1.m43545A().f38513i) {
                return -1;
            }
            if (o22.getUid() == C11350s1.m43545A().f38513i) {
                return 1;
            }
            if (m42328b(o12.getUid() + "")) {
                if (!m42328b(o22.getUid() + "")) {
                    return -1;
                }
            }
            if (!m42328b(o12.getUid() + "")) {
                if (m42328b(o22.getUid() + "")) {
                    return 1;
                }
            }
            boolean zContainStatus = o12.containStatus(1);
            if ((!zContainStatus) != (!o22.containStatus(1))) {
                return !zContainStatus ? -1 : 1;
            }
            if (zContainStatus) {
                if (o22.getRole() != o12.getRole()) {
                    return Integer.compare(o12.getRole().value, o22.getRole().value);
                }
                boolean zContainStatus2 = o12.containStatus(4);
                if (zContainStatus2 != o22.containStatus(4)) {
                    return zContainStatus2 ? -1 : 1;
                }
                boolean zContainStatus3 = o12.containStatus(2);
                return (zContainStatus3 ^ true) != (o22.containStatus(2) ^ true) ? !zContainStatus3 ? -1 : 1 : !zContainStatus3 ? Long.compare(o12.getStatusChangeTime(2, false), o22.getStatusChangeTime(2, false)) : Long.compare(o12.getJoinTime(), o22.getJoinTime());
            }
            if (o22.getRole() != o12.getRole()) {
                return Integer.compare(o12.getRole().value, o22.getRole().value);
            }
            boolean zContainStatus4 = o12.containStatus(4);
            if (zContainStatus4 != o22.containStatus(4)) {
                return zContainStatus4 ? -1 : 1;
            }
            boolean zContainStatus5 = o12.containStatus(2);
            if ((!zContainStatus5) != (!o22.containStatus(2))) {
                return !zContainStatus5 ? -1 : 1;
            }
            long statusChangeTime = o12.getStatusChangeTime(2, false);
            long statusChangeTime2 = o22.getStatusChangeTime(2, false);
            if (statusChangeTime != statusChangeTime2) {
                return Long.compare(statusChangeTime, statusChangeTime2);
            }
            long statusChangeTime3 = o12.getStatusChangeTime(1, false);
            long statusChangeTime4 = o22.getStatusChangeTime(1, false);
            return statusChangeTime3 != statusChangeTime4 ? Long.compare(statusChangeTime3, statusChangeTime4) : Long.compare(o12.getJoinTime(), o22.getJoinTime());
        }

        /* renamed from: b */
        public final boolean m42328b(String puid) {
            List<String> list = this.f37530a;
            return list != null && list.contains(puid);
        }

        public C11077x4(List<String> speekPuids) {
            if (speekPuids != null) {
                this.f37530a = Collections.synchronizedList(speekPuids);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$y */
    public class RunnableC11078y implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$screenShare;
        final /* synthetic */ int val$uid;

        public RunnableC11078y(final int val$uid, final int val$screenShare) {
            this.val$uid = val$uid;
            this.val$screenShare = val$screenShare;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------setupRemoteScreenView------------uid===" + this.val$uid + "  screenShare= " + this.val$screenShare);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22955z(LessonOnlineManager.f37123I1, e11);
            }
            if (C11350s1.m43545A().m43569G() == null) {
                LessonOnlineManager.this.m42013X8(this.val$uid, this.val$screenShare);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------setupRemoteScreenView------------1111");
            if (C11350s1.m43545A().m43575N() != null) {
                String str = this.val$uid + com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR + this.val$screenShare;
                if (!C11350s1.m43545A().m43575N().contains(str)) {
                    C11350s1.m43545A().m43575N().add(str);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$y0 */
    public class C11079y0 implements RKConfRequestCallBack {
        public C11079y0() {
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            C6335d.m22919d().mo22907e(LessonOnlineManager.f37123I1, "sendHelpMsg: sendCustomMessageEx发送失败: " + rkConfErrorCode);
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            C6335d.m22919d().mo22909i(LessonOnlineManager.f37123I1, "sendHelpMsg: sendCustomMessageEx发送成功");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$y1 */
    public class C11080y1 implements ResultCallback {

        /* renamed from: a */
        public final /* synthetic */ boolean f37532a;

        /* renamed from: b */
        public final /* synthetic */ boolean f37533b;

        /* renamed from: c */
        public final /* synthetic */ LessonGroupMember f37534c;

        /* renamed from: d */
        public final /* synthetic */ String f37535d;

        /* renamed from: e */
        public final /* synthetic */ String f37536e;

        /* renamed from: f */
        public final /* synthetic */ long f37537f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$y1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String taskGroupName;
                NBSRunnableInstrumentation.preRunMethod(this);
                C11080y1 c11080y1 = C11080y1.this;
                if (c11080y1.f37532a && c11080y1.f37533b) {
                    C6518a.m23606k(LessonOnlineManager.this.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_voice_handup_tip)).m23618n(17, 0, 0).m23623s();
                }
                C11080y1 c11080y12 = C11080y1.this;
                LessonOnlineManager.this.f37245f0 = c11080y12.f37532a;
                LessonGroupMember lessonGroupMember = c11080y12.f37534c;
                if (lessonGroupMember == null) {
                    taskGroupName = "";
                } else {
                    taskGroupName = lessonGroupMember.getTaskGroupName();
                }
                String str = taskGroupName;
                C11080y1 c11080y13 = C11080y1.this;
                RaiseHandsPerson raiseHandsPerson = new RaiseHandsPerson(c11080y13.f37535d, c11080y13.f37536e, str, c11080y13.f37537f);
                C11080y1 c11080y14 = C11080y1.this;
                if (c11080y14.f37532a) {
                    if (!LessonOnlineManager.this.f37175C.contains(raiseHandsPerson)) {
                        LessonOnlineManager.this.f37175C.add(raiseHandsPerson);
                        LessonOnlineManager.f37163u2 = false;
                        C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendHandupMessage...add");
                    }
                } else {
                    LessonOnlineManager.this.f37175C.remove(raiseHandsPerson);
                    C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendHandupMessage...remove");
                }
                LessonOnlineManager.this.f37184F.postValue(LessonOnlineManager.this.f37175C);
                Iterator it = LessonOnlineManager.this.f37232b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC10943b5) it.next()).mo33203p5();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C11080y1(final boolean val$handup, final boolean val$showHandupToast, final LessonGroupMember val$lessonGroupMember, final String val$puid, final String val$name, final long val$time) {
            this.f37532a = val$handup;
            this.f37533b = val$showHandupToast;
            this.f37534c = val$lessonGroupMember;
            this.f37535d = val$puid;
            this.f37536e = val$name;
            this.f37537f = val$time;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            if (errorInfo == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------sendHandupMessage-------" + errorInfo.toString());
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            LessonOnlineManager.this.f37220V0.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$y2 */
    public class RunnableC11081y2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ JSONObject val$joOperate;

        public RunnableC11081y2(final JSONObject val$joOperate) {
            this.val$joOperate = val$joOperate;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONObject jSONObject = this.val$joOperate;
            if (jSONObject != null) {
                LessonOnlineManager.this.f37245f0 = false;
                int iOptInt = jSONObject.optInt("result");
                if (iOptInt == 1) {
                    LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                    lessonOnlineManager.f37254i0 = true;
                    for (InterfaceC10943b5 interfaceC10943b5 : lessonOnlineManager.f37232b) {
                        interfaceC10943b5.mo33203p5();
                        interfaceC10943b5.mo33183H7();
                    }
                    LessonOnlineManager.this.m42226v9();
                } else if (iOptInt == 2) {
                    C6518a.m23606k(LessonOnlineManager.this.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_voice_refuse_by_teacher)).m23618n(17, 0, 0).m23623s();
                    Iterator it = LessonOnlineManager.this.f37232b.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC10943b5) it.next()).mo33203p5();
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$y3 */
    public class C11082y3 extends AbstractC33340c<Clazz> {
        public C11082y3() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Clazz mo879a(ResponseBody responseBody) throws IOException {
            return LessonOnlineManager.m41751d7(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$y4 */
    public class C11083y4 implements RtmChannelListener {
        public C11083y4() {
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onMemberJoined(RtmChannelMember rtmChannelMember) {
            if (rtmChannelMember == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "Live onMemberJoined====");
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onMessageReceived(RtmMessage rtmMessage, RtmChannelMember rtmChannelMember) {
            if (rtmChannelMember == null || rtmMessage == null) {
                return;
            }
            String text = rtmMessage.getText();
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "Live onMessageReceived:" + rtmChannelMember.getUserId() + ";" + text);
            if (text.contains("linkLiveHost")) {
                LessonOnlineManager.this.m41842C6(rtmMessage.getText());
            }
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onAttributesUpdated(List<RtmChannelAttribute> list) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "Live onAttributesUpdated====");
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onFileMessageReceived(RtmFileMessage rtmFileMessage, RtmChannelMember rtmChannelMember) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "Live onFileMessageReceived====");
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onImageMessageReceived(RtmImageMessage rtmImageMessage, RtmChannelMember rtmChannelMember) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "Live onImageMessageReceived====");
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onMemberCountUpdated(int i11) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "Live onMemberCountUpdated====" + i11);
        }

        @Override // io.agora.rtm.RtmChannelListener
        public void onMemberLeft(RtmChannelMember rtmChannelMember) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "Live onMemberLeft====");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$z */
    public class RunnableC11084z implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$screenShare;
        final /* synthetic */ int val$uid;

        public RunnableC11084z(final int val$uid, final int val$screenShare) {
            this.val$uid = val$uid;
            this.val$screenShare = val$screenShare;
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb2;
            int iM43549F;
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------doRemoveRemoteUi--------uid===" + this.val$uid + " screenShare= " + this.val$screenShare);
            if (C11350s1.m43560d0(this.val$uid)) {
                C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "------doRemoveRemoteUi------------00000");
                if (LessonOnlineManager.this.f37242e0 != null) {
                    C11335n1 c11335n1 = LessonOnlineManager.this.f37242e0;
                    if (this.val$screenShare == LessonOnlineManager.f37144b2) {
                        sb2 = new StringBuilder();
                        iM43549F = this.val$uid;
                    } else {
                        sb2 = new StringBuilder();
                        iM43549F = C11350s1.m43549F(this.val$uid);
                    }
                    sb2.append(iM43549F);
                    sb2.append("");
                    c11335n1.m43512k(sb2.toString(), false, null);
                }
                LessonOnlineManager.this.m42227va(this.val$uid + "", "0");
                C11350s1.m43545A().m43603p0(this.val$uid);
                C11350s1.m43545A().m43605q0(C11350s1.m43549F(this.val$uid), 4);
                if (this.val$uid == C11350s1.m43545A().f38514j) {
                    Iterator it = LessonOnlineManager.this.f37232b.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC10943b5) it.next()).mo33209v2();
                    }
                    if (LessonOnlineManager.f37127K1) {
                        LessonOnlineManager.this.m42067da();
                    }
                } else {
                    Iterator it2 = LessonOnlineManager.this.f37232b.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC10943b5) it2.next()).mo33185M8();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (C11350s1.m43545A().m43570I(this.val$uid) == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C11350s1.m43545A().m43599n0(this.val$uid);
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "doRemoveRemoteUi====uid" + this.val$uid + "---size====" + C11350s1.m43545A().m43573L().size());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$z0 */
    public class C11085z0 implements RKConfRequestCallBack {

        /* renamed from: a */
        public final /* synthetic */ String f37541a;

        public C11085z0(final String val$puid) {
            this.f37541a = val$puid;
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onFailed(RKConfErrorCode rkConfErrorCode) {
            C6335d.m22919d().mo22907e(LessonOnlineManager.f37123I1, "sendHelpOperateMsg: sendCustomMessageEx发送失败，puid=" + this.f37541a + ", error=" + rkConfErrorCode);
        }

        @Override // com.rkcloud.conferenceengine.interfaces.RKConfRequestCallBack
        public void onSuccess(Object o11) {
            C6335d.m22919d().mo22909i(LessonOnlineManager.f37123I1, "sendHelpOperateMsg: sendCustomMessageEx发送成功，puid=" + this.f37541a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$z1 */
    public class C11086z1 implements ResultCallback {

        /* renamed from: a */
        public final /* synthetic */ int f37543a;

        public C11086z1(final int val$result) {
            this.f37543a = val$result;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            if (errorInfo == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22907e(LessonOnlineManager.f37123I1, "sendAgreeAllHandUpOperateMessage--error = " + errorInfo);
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendAgreeAllHandUpOperateMessage..onSuccess." + this.f37543a);
            if (LessonOnlineManager.this.f37175C != null) {
                LessonOnlineManager.this.f37175C.clear();
            }
            LessonOnlineManager.this.f37184F.postValue(LessonOnlineManager.this.f37175C);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$z2 */
    public class RunnableC11087z2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ JSONObject val$joOperate;

        public RunnableC11087z2(final JSONObject val$joOperate) {
            this.val$joOperate = val$joOperate;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONObject jSONObject = this.val$joOperate;
            if (jSONObject != null) {
                LessonOnlineManager.this.f37248g0 = false;
                int iOptInt = jSONObject.optInt("result");
                if (iOptInt == 1) {
                    LessonOnlineManager lessonOnlineManager = LessonOnlineManager.this;
                    lessonOnlineManager.f37257j0 = true;
                    Iterator it = lessonOnlineManager.f37232b.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC10943b5) it.next()).mo33190S5();
                    }
                    LessonOnlineManager.this.m42244x9();
                } else if (iOptInt == 2) {
                    C6518a.m23606k(LessonOnlineManager.this.f37229a, LessonOnlineManager.this.f37229a.getString(C8207R.string.course_online_video_refuse_by_teacher)).m23618n(17, 0, 0).m23623s();
                    Iterator it2 = LessonOnlineManager.this.f37232b.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC10943b5) it2.next()).mo33190S5();
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$z3 */
    public class C11088z3 extends C2815a<List<Course>> {
    }

    /* renamed from: d */
    public static /* synthetic */ void m41748d(LessonOnlineManager lessonOnlineManager) {
        lessonOnlineManager.m42206t7(true);
        lessonOnlineManager.m41875G7(true);
        lessonOnlineManager.m41859E7();
        lessonOnlineManager.m42233w7();
    }

    /* renamed from: m3 */
    public static boolean m41779m3(ContentResolver contentResolver) {
        try {
            return Settings.System.getInt(contentResolver, "accelerometer_rotation") == 1;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "无法获取屏幕锁定开关 =  " + e11);
            return false;
        }
    }

    /* renamed from: A2 */
    public void m41820A2(int type) {
        f37159q2 = false;
        if (type == f37142Z1) {
            C11335n1 c11335n1 = new C11335n1(this.f37229a);
            this.f37242e0 = c11335n1;
            c11335n1.m43500a0(this.f37243e1);
            this.f37242e0.m43520s(this.f37280r, m42202t3(), this.f37277q, this.f37289u, this.f37292v, this.f37295w, this.f37220V0, this.f37271o, 0);
            this.f37242e0.m43525x(this.f37280r, this.f37271o);
            return;
        }
        C11282d c11282d = new C11282d(this.f37229a, this.f37220V0);
        this.f37239d0 = c11282d;
        c11282d.m43134U0(this.f37243e1);
        this.f37239d0.m43117M(this.f37262l, this.f37280r, m42202t3(), this.f37265m, this.f37268n, this.f37274p, this.f37289u, this.f37292v, this.f37295w, m41967S3(), this.f37298x, this.f37301y);
        this.f37239d0.m43193w(this.f37229a);
    }

    /* renamed from: A5 */
    public void m41823A5() {
        m41832B5(false, -1);
    }

    /* renamed from: A7 */
    public void m41825A7(String puid) {
        for (int i11 = 0; i11 < this.f37181E.size(); i11++) {
            if (TextUtils.equals(puid, this.f37181E.get(i11).getHandPuid())) {
                this.f37181E.remove(i11);
                return;
            }
        }
    }

    /* renamed from: Aa */
    public void m41828Aa() {
        this.f37205O = null;
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean != null) {
            meetingBean.groupInfo = null;
        }
        this.f37207P.setValue(null);
        this.f37217U.clear();
        this.f37213S = false;
        this.f37220V0.removeMessages(f37132P1);
        EventBus.getDefault().post(new C41388g());
        m42188r7();
        m42060d2();
        f37159q2 = false;
        m41823A5();
        EventBus.getDefault().post(new C41393l());
    }

    /* renamed from: B5 */
    public void m41832B5(boolean isEnd, int exitClassChat) {
        m41841C5(isEnd, exitClassChat, 0);
    }

    /* renamed from: B7 */
    public void m41834B7(String puid) {
        for (int i11 = 0; i11 < this.f37178D.size(); i11++) {
            if (TextUtils.equals(puid, this.f37178D.get(i11).getHandPuid())) {
                this.f37178D.remove(i11);
                return;
            }
        }
    }

    /* renamed from: Ba */
    public void m41837Ba() {
        this.f37176C0 = null;
        CountDownTimer countDownTimer = this.f37173B0;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f37173B0 = null;
        }
    }

    /* renamed from: D5 */
    public void m41849D5() {
        this.f37205O = null;
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean != null) {
            meetingBean.groupInfo = null;
        }
        List<InterfaceC10943b5> list = this.f37232b;
        if (list != null) {
            Iterator<InterfaceC10943b5> it = list.iterator();
            while (it.hasNext()) {
                it.next().mo33201l6();
            }
        }
        this.f37207P.setValue(null);
        this.f37228Z0 = false;
        this.f37217U.clear();
        this.f37213S = false;
        this.f37220V0.removeMessages(f37132P1);
        EventBus.getDefault().post(new C41388g());
        m42188r7();
        m42060d2();
        m41837Ba();
        if (this.f37209Q != null) {
            m42109i7();
        }
    }

    /* renamed from: E7 */
    public void m41859E7() {
        this.f37285s1 = false;
        FloatOnlineShareView floatOnlineShareView = this.f37282r1;
        if (floatOnlineShareView != null) {
            floatOnlineShareView.m38742v();
            this.f37282r1 = null;
        }
    }

    /* renamed from: E9 */
    public final void m41861E9() {
        m41841C5(false, 1, 1);
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n == null) {
            EventBus.getDefault().post(new C41393l());
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
        customerDialog.m24858C(activityM30980n.getString(C8207R.string.course_online_devices_conflict_tip));
        customerDialog.m24867L(C8207R.string.common_dialog_know, new DialogInterfaceOnClickListenerC11023o4());
        customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC11029p4());
        customerDialog.show();
    }

    /* renamed from: F9 */
    public final void m41869F9() {
        m42128k8(1);
        this.f37260k0 = true;
        this.f37251h0 = false;
        Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
        while (it.hasNext()) {
            it.next().mo33202n7();
        }
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n == null || !(activityM30980n instanceof FragmentActivity)) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
        customerDialog.m24858C(this.f37229a.getString(C8207R.string.course_online_screen_share_allow_by_teacher));
        customerDialog.m24867L(C8207R.string.course_online_start_screen_share, new DialogInterfaceOnClickListenerC10955d3(activityM30980n));
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.show();
    }

    /* renamed from: G5 */
    public void m41873G5() {
        this.f37206O0 = false;
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "leaveWaitingRoomAndRelease");
        m42059ca(this.f37303y1);
        this.f37220V0.removeMessages(f37130N1);
        this.f37220V0.removeMessages(f37129M1);
        this.f37220V0.removeMessages(f37128L1);
        this.f37220V0.removeMessages(f37132P1);
        m41843C7();
        m42188r7();
        this.f37235c.clear();
        f37159q2 = false;
        this.f37288t1 = false;
        this.f37175C.clear();
        this.f37178D.clear();
        this.f37181E.clear();
        this.f37245f0 = false;
        this.f37248g0 = false;
        this.f37251h0 = false;
        this.f37254i0 = false;
        this.f37260k0 = false;
        this.f37257j0 = false;
        m42051c2();
        m42060d2();
        m42206t7(true);
        m41875G7(true);
        C11330m.m43454d();
        this.f37193I = false;
        if (this.f37172B.getMode() != 0) {
            this.f37172B.setMode(0);
        }
        CommonNotificationService.m41508c(this.f37229a);
        this.f37230a0 = 0;
        this.f37236c0 = 0;
        this.f37256j = -1;
        this.f37259k = -1;
        HandlerC10950c5 handlerC10950c5 = this.f37169A;
        if (handlerC10950c5 != null) {
            handlerC10950c5.stopTime();
        }
        m42131l2();
        m41915L7();
        m41932N8(1);
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43137W();
            this.f37239d0 = null;
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43526y();
            this.f37242e0 = null;
        }
        this.f37305z0 = false;
        this.f37170A0.clear();
        C8104e.m30969l().m30988v(this.f37291u1);
        C11350s1.m43545A().m43602p();
        this.f37289u = 0;
        this.f37292v = 0;
        PowerManager.WakeLock wakeLock = f37154l2;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        f37154l2.release();
    }

    /* renamed from: M5 */
    public void m41921M5(int action, long groupid, int moveAction) {
        m41913L5(true, action, groupid, moveAction);
    }

    /* renamed from: N5 */
    public void m41929N5(MeetRecordData meetRecordData) {
        LessonOnlineManager lessonOnlineManager;
        RecordData recordData;
        this.f37230a0 = 1;
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean != null) {
            meetingBean.autoRecordTime = null;
        }
        if (meetRecordData == null || (recordData = meetRecordData.mRecordData) == null) {
            lessonOnlineManager = this;
            m42137l8(1);
        } else {
            if (TextUtils.equals(recordData.recordPuid, AccountManager.m97946E().m97969F().getPuid())) {
                this.f37221W = meetRecordData;
            } else {
                this.f37227Z = meetRecordData;
            }
            RecordData recordData2 = meetRecordData.mRecordData;
            String str = recordData2.recordPuid;
            this.f37198K0 = str;
            lessonOnlineManager = this;
            lessonOnlineManager.m42145m8(1, str, meetRecordData.idStr, recordData2.sid, recordData2.resourceId);
        }
        lessonOnlineManager.f37220V0.sendEmptyMessageDelayed(f37130N1, lessonOnlineManager.f37199L * 1000);
        Iterator<InterfaceC10943b5> it = lessonOnlineManager.f37232b.iterator();
        while (it.hasNext()) {
            it.next().mo33212z7();
        }
    }

    /* renamed from: O5 */
    public void m41937O5(MeetRecordData meetRecordData) {
        RecordData recordData;
        this.f37230a0 = 2;
        if (meetRecordData != null && (recordData = meetRecordData.mRecordData) != null && TextUtils.equals(recordData.recordPuid, AccountManager.m97946E().m97969F().getPuid())) {
            this.f37221W = meetRecordData;
            m42137l8(2);
            this.f37220V0.removeMessages(f37130N1);
        }
        Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
        while (it.hasNext()) {
            it.next().mo33212z7();
        }
    }

    /* renamed from: R9 */
    public void m41965R9() {
        m41973S9(false);
    }

    /* renamed from: S2 */
    public RKConfErrorCode m41966S2(boolean isShare, Intent intent) {
        return m41974T2(isShare, intent, true);
    }

    /* renamed from: V5 */
    public final void m41993V5(long groupid, int moveAction) {
        m41921M5(1, groupid, moveAction);
    }

    /* renamed from: c2 */
    public void m42051c2() {
        this.f37260k0 = false;
        this.f37251h0 = false;
        this.f37220V0.post(new RunnableC10962e3());
    }

    /* renamed from: e5 */
    public void m42071e5(String rtc_appid, String rtc_token, String rtm_token, String rtc_screen_token, String rongke_token, String channel, int audioStatus, int videoStatus, int screenStatus, String ext, String type, int uid, String rongke_wait_token) {
        this.f37262l = rtc_appid;
        this.f37265m = rtc_token;
        this.f37268n = rtm_token;
        this.f37277q = rongke_token;
        this.f37280r = channel;
        this.f37274p = rtc_screen_token;
        this.f37289u = audioStatus;
        this.f37292v = videoStatus;
        this.f37295w = screenStatus;
        this.f37272o0 = ext;
        this.f37298x = type;
        this.f37301y = uid;
        this.f37271o = rongke_wait_token;
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "[课堂初始化] initData enter: rtc_appid=" + rtc_appid + ", rtc_token=" + rtc_token + ", rtm_token=" + rtm_token + ", rtc_screen_token=" + rtc_screen_token + ", rongke_token=" + rongke_token + ", channel=" + channel + ", audioStatus=" + audioStatus + ", videoStatus=" + videoStatus + ", screenStatus=" + screenStatus + ", ext=" + ext + ", type=" + type + ", uid=" + uid + ", rongke_wait_token=" + rongke_wait_token);
    }

    /* renamed from: f3 */
    public void m42078f3(long groupid) {
        TokenInfo tokenInfoM41911L3;
        this.f37228Z0 = false;
        if (groupid < 0) {
            groupid = m41871G3();
            if (groupid < 0) {
                return;
            }
        }
        int iM42087g3 = m42087g3();
        LessonGroup lessonGroupM42026Z3 = m42026Z3(groupid);
        if ((iM42087g3 != 2 && lessonGroupM42026Z3 != null && lessonGroupM42026Z3.getMoocGroupId() <= -1) || (tokenInfoM41911L3 = m41911L3(groupid)) == null || tokenInfoM41911L3.equals(this.f37209Q) || f37159q2) {
            return;
        }
        m41930N6(tokenInfoM41911L3);
        m42188r7();
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B != null && C11350s1.m43557a0(userStatusDataM43568B.getRole())) {
            this.f37258j1 = userStatusDataM43568B.containStatus(1);
            this.f37261k1 = userStatusDataM43568B.containStatus(2);
        }
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43099D(tokenInfoM41911L3);
        } else {
            C11335n1 c11335n1 = this.f37242e0;
            if (c11335n1 != null) {
                c11335n1.m43514m(tokenInfoM41911L3);
            }
        }
        C11330m.m43452b();
    }

    /* renamed from: f8 */
    public void m42083f8(String msg) {
        m42092g8(msg, null);
    }

    /* renamed from: i6 */
    public boolean m42108i6(boolean mute) {
        return m42117j6(mute, false);
    }

    /* renamed from: i7 */
    public void m42109i7() {
        f37159q2 = false;
        m42188r7();
        Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
        while (it.hasNext()) {
            it.next().mo33184J6();
        }
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43182r0();
            return;
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43485L();
        }
    }

    /* renamed from: m2 */
    public void m42140m2() {
        this.f37185F0 = null;
        this.f37188G0 = null;
        if (C11621e.m44782z().m44812y() == C10883e.f36872o0) {
            C11621e.m44782z().m44808u();
        }
    }

    /* renamed from: n2 */
    public final void m42148n2(int kickType, Activity activity) {
        if (kickType != 1) {
            EventBus.getDefault().post(new C41393l());
            return;
        }
        FloatOnlineCourseView floatOnlineCourseView = this.f37238d;
        if (floatOnlineCourseView != null && floatOnlineCourseView.isShown()) {
            if (activity == null || activity.isFinishing()) {
                C11442b.m43901h(C8104e.m30969l().m30979m());
            } else {
                C11442b.m43900g(activity);
            }
        }
        m42197s7();
    }

    /* renamed from: n9 */
    public final void m42155n9() {
        m41841C5(false, -1, 2);
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n == null) {
            EventBus.getDefault().post(new C41393l());
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
        customerDialog.m24858C(activityM30980n.getString(C8207R.string.course_online_has_been_removed_from_class));
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC10982i());
        customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC10988j());
        customerDialog.show();
    }

    /* renamed from: oa */
    public void m42165oa() {
        C11330m.m43467q(0);
        m42083f8(C41201c.f149588g);
        EventBus.getDefault().post(new C41390i());
        C32813c.m133426p(AccountManager.m97946E().m97969F().getPuid(), m41976T4(), "setMuteAll", 0, new C11021o2());
    }

    /* renamed from: p4 */
    public synchronized void m42168p4(final boolean doNext) {
        if (this.f37264l1) {
            return;
        }
        this.f37264l1 = true;
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "getMeetingSetting..." + doNext);
        C32589a.m132490f().m132501k(AccountManager.m97946E().m97969F().getPuid(), m41976T4(), m42096h3()).observeForever(new Observer() { // from class: com.chaoxing.mobile.conferencesw.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Throwable {
                LessonOnlineManager.m41755f(this.f38548a, doNext, (C32518b) obj);
            }
        });
    }

    /* renamed from: p5 */
    public synchronized boolean m42169p5(EMMessage emMessage) {
        try {
            if (!this.f37183E1 && m41792q5()) {
                if (emMessage.getBody() instanceof EMTextMessageBody) {
                    C6335d.m22919d().mo22909i(f37123I1, emMessage.getTo() + " =isMeetingChatFeedback .." + m41729V3().m42167p3());
                    if (TextUtils.equals(m41729V3().m42167p3(), emMessage.getTo())) {
                        String message = ((EMTextMessageBody) emMessage.getBody()).getMessage();
                        if (message != null) {
                            if (!message.contains("黑屏")) {
                                if (!message.contains("闪退")) {
                                    if (!message.contains("回声")) {
                                        if (!message.contains("看不到")) {
                                            if (!message.contains("看不见")) {
                                                if (!message.contains("听不到")) {
                                                    if (!message.contains("听不见")) {
                                                        if (!message.contains("退出")) {
                                                            if (!message.contains("卡顿")) {
                                                                if (!message.contains("卡退")) {
                                                                    if (message.contains("模糊")) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            m41923M7(emMessage);
                            this.f37183E1 = true;
                            return true;
                        }
                    }
                }
                return false;
            }
            return false;
        } finally {
        }
    }

    /* renamed from: r5 */
    public boolean m42186r5() {
        try {
            Object objM91366e = C22775j0.m91366e(this.f37229a, f37162t2 + "_" + AccountManager.m97946E().m97969F().getPuid(), Boolean.TRUE);
            if (objM91366e instanceof Boolean) {
                return ((Boolean) objM91366e).booleanValue();
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: s2 */
    public void m42192s2(int sdkType) {
        m42201t2(0, sdkType);
    }

    /* renamed from: t2 */
    public void m42201t2(int bType, int sdkType) {
        f37159q2 = false;
        this.f37182E0 = UUID.randomUUID().toString();
        if (sdkType == f37142Z1) {
            C11335n1 c11335n1 = new C11335n1(this.f37229a);
            this.f37242e0 = c11335n1;
            c11335n1.m43500a0(this.f37243e1);
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "[课堂初始化] createRtcInstance SDK_RONGKE init: channel=" + this.f37280r + ", rongke_token=" + this.f37277q + ", audioStatus=" + this.f37289u + ", videoStatus=" + this.f37292v + ", screenStatus=" + this.f37295w + ", rongke_wait_token=" + this.f37271o + ", bType=" + bType);
            this.f37242e0.m43520s(this.f37280r, m42202t3(), this.f37277q, this.f37289u, this.f37292v, this.f37295w, this.f37220V0, this.f37271o, bType);
            this.f37242e0.m43521t();
        } else {
            if (this.f37239d0 == null) {
                this.f37239d0 = new C11282d(this.f37229a, this.f37220V0);
            }
            this.f37239d0.m43134U0(this.f37243e1);
            this.f37239d0.m43117M(this.f37262l, this.f37280r, m42202t3(), this.f37265m, this.f37268n, this.f37274p, this.f37289u, this.f37292v, this.f37295w, m41967S3(), this.f37298x, this.f37301y);
            this.f37239d0.m43187t(this.f37229a);
        }
        C8104e.m30969l().m30971d(this.f37291u1);
    }

    /* renamed from: u2 */
    public void m42210u2(int type) {
        f37159q2 = false;
        this.f37182E0 = UUID.randomUUID().toString();
        if (type == f37142Z1) {
            C11335n1 c11335n1 = new C11335n1(this.f37229a);
            this.f37242e0 = c11335n1;
            c11335n1.m43500a0(this.f37243e1);
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "[课堂初始化] createRtcInstanceForShowScreen SDK_RONGKE init: channel=" + this.f37280r + ", rongke_token=" + this.f37277q + ", audioStatus=" + this.f37289u + ", videoStatus=" + this.f37292v + ", screenStatus=" + this.f37295w + ", rongke_wait_token=" + this.f37271o + ", bType=5");
            this.f37242e0.m43520s(this.f37280r, m42202t3(), this.f37277q, this.f37289u, this.f37292v, this.f37295w, this.f37220V0, this.f37271o, 5);
            C11335n1 c11335n12 = this.f37242e0;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f37301y);
            sb2.append("");
            c11335n12.m43522u(sb2.toString(), AccountManager.m97946E().m97969F().getName());
        } else {
            if (this.f37239d0 == null) {
                this.f37239d0 = new C11282d(this.f37229a, this.f37220V0);
            }
            this.f37239d0.m43134U0(this.f37243e1);
            this.f37239d0.m43117M(this.f37262l, this.f37280r, m42202t3(), this.f37265m, this.f37268n, this.f37274p, this.f37289u, this.f37292v, this.f37295w, m41967S3(), this.f37298x, this.f37301y);
            this.f37239d0.m43187t(this.f37229a);
        }
        C8104e.m30969l().m30971d(this.f37291u1);
    }

    /* renamed from: w2 */
    public void m42228w2(int type, String puid) {
        m42237x2(type, puid, null);
    }

    /* renamed from: z2 */
    public void m42255z2(int type) {
        f37159q2 = false;
        if (type == f37142Z1) {
            C11335n1 c11335n1 = new C11335n1(this.f37229a);
            this.f37242e0 = c11335n1;
            c11335n1.m43500a0(this.f37243e1);
            this.f37242e0.m43520s(this.f37280r, m42202t3(), this.f37277q, this.f37289u, this.f37292v, this.f37295w, this.f37220V0, this.f37271o, 0);
            this.f37242e0.m43524w(this.f37280r, this.f37271o);
        } else {
            C11282d c11282d = new C11282d(this.f37229a, this.f37220V0);
            this.f37239d0 = c11282d;
            c11282d.m43134U0(this.f37243e1);
            this.f37239d0.m43117M(this.f37262l, this.f37280r, m42202t3(), this.f37265m, this.f37268n, this.f37274p, this.f37289u, this.f37292v, this.f37295w, m41967S3(), this.f37298x, this.f37301y);
            this.f37239d0.m43191v(this.f37229a);
        }
        this.f37206O0 = true;
    }

    /* renamed from: z7 */
    public void m42260z7(String puid) {
        for (int i11 = 0; i11 < this.f37175C.size(); i11++) {
            if (TextUtils.equals(puid, this.f37175C.get(i11).getHandPuid())) {
                this.f37175C.remove(i11);
                return;
            }
        }
    }

    /* renamed from: za */
    public void m42263za(SnapShotImage snapShotImage) {
        this.f37305z0 = true;
        CloudUploadConfig cloudUploadConfig = new CloudUploadConfig();
        cloudUploadConfig.putRequestParams("uploadtype", C39258a.f142641e);
        C6335d.m22919d().mo22909i("SnapShot", snapShotImage.getFilePath());
        File file = new File(snapShotImage.getFilePath());
        if (file.exists()) {
            C10807b.m41066p().m41068B(Uri.fromFile(file), cloudUploadConfig, new C11066w(snapShotImage));
            return;
        }
        this.f37170A0.remove(snapShotImage);
        if (this.f37170A0.isEmpty()) {
            this.f37305z0 = false;
        } else {
            m42263za(this.f37170A0.get(0));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LessonOnlineManager$z4 */
    public static class C11089z4 implements ResultCallback {

        /* renamed from: a */
        public InterfaceC0113c f37545a;

        public C11089z4(InterfaceC0113c callback) {
            this.f37545a = callback;
        }

        @Override // io.agora.rtm.ResultCallback
        public void onFailure(ErrorInfo errorInfo) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendLiveMessage agroManager onFailure");
            InterfaceC0113c interfaceC0113c = this.f37545a;
            if (interfaceC0113c != null) {
                if (errorInfo != null) {
                    interfaceC0113c.mo575a(errorInfo.getErrorCode(), errorInfo.toString());
                } else {
                    interfaceC0113c.mo575a(-100, "未知错误");
                }
            }
        }

        @Override // io.agora.rtm.ResultCallback
        public void onSuccess(Object o11) {
            C6335d.m22919d().m23008u().mo22909i(LessonOnlineManager.f37123I1, "sendLiveMessage agroManager suceess");
            InterfaceC0113c interfaceC0113c = this.f37545a;
            if (interfaceC0113c != null) {
                interfaceC0113c.onSuccess(o11);
            }
        }
    }

    /* renamed from: E1 */
    public static /* synthetic */ long m41678E1(LessonOnlineManager lessonOnlineManager) {
        long j11 = lessonOnlineManager.f37278q0;
        lessonOnlineManager.f37278q0 = 1 + j11;
        return j11;
    }

    /* renamed from: V3 */
    public static synchronized LessonOnlineManager m41729V3() {
        LessonOnlineManager lessonOnlineManager = f37125J1;
        if (lessonOnlineManager != null) {
            return lessonOnlineManager;
        }
        return m41732W3(C6759c.m24570a());
    }

    /* renamed from: W3 */
    public static synchronized LessonOnlineManager m41732W3(Context mContext) {
        try {
            if (f37125J1 == null) {
                f37125J1 = new LessonOnlineManager(mContext.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f37125J1;
    }

    /* renamed from: d7 */
    public static Clazz m41751d7(String ss2) {
        List list;
        Clazz clazz = null;
        if (TextUtils.isEmpty(ss2)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0);
            Clazz clazz2 = new Clazz();
            try {
                clazz2.f23564id = jSONObject.optString("id");
                clazz2.chatid = jSONObject.optString(ChatTableChatsProperty.CHAT_ID);
                clazz2.bbsid = jSONObject.optString("bbsid");
                clazz2.name = jSONObject.optString("name");
                clazz2.isfiled = jSONObject.optInt("isfiled");
                int iOptInt = jSONObject.optInt("isteacher");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("course");
                if (jSONObjectOptJSONObject != null && (list = (List) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optString("data"), new C11088z3().m2969g())) != null && list.size() > 0) {
                    Course course = (Course) list.get(0);
                    clazz2.course = course;
                    if (course != null) {
                        course.role = iOptInt;
                        return clazz2;
                    }
                }
                return clazz2;
            } catch (JSONException e11) {
                e = e11;
                clazz = clazz2;
                e.printStackTrace();
                return clazz;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e3 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:74:0x012e, B:76:0x0133, B:79:0x0145, B:81:0x0155, B:83:0x0159, B:84:0x016d, B:86:0x017f, B:88:0x0184, B:90:0x0189, B:91:0x0190, B:93:0x01a2, B:95:0x01a7, B:96:0x01b3, B:98:0x01ba, B:101:0x01c1, B:103:0x01c7, B:105:0x01dc, B:107:0x01e3, B:110:0x01ea, B:112:0x01f0, B:115:0x0206, B:117:0x020b, B:121:0x0223, B:123:0x023a, B:118:0x0215, B:120:0x0219, B:114:0x01fc, B:104:0x01d2, B:127:0x0245), top: B:138:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01fc A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:74:0x012e, B:76:0x0133, B:79:0x0145, B:81:0x0155, B:83:0x0159, B:84:0x016d, B:86:0x017f, B:88:0x0184, B:90:0x0189, B:91:0x0190, B:93:0x01a2, B:95:0x01a7, B:96:0x01b3, B:98:0x01ba, B:101:0x01c1, B:103:0x01c7, B:105:0x01dc, B:107:0x01e3, B:110:0x01ea, B:112:0x01f0, B:115:0x0206, B:117:0x020b, B:121:0x0223, B:123:0x023a, B:118:0x0215, B:120:0x0219, B:114:0x01fc, B:104:0x01d2, B:127:0x0245), top: B:138:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x020b A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:74:0x012e, B:76:0x0133, B:79:0x0145, B:81:0x0155, B:83:0x0159, B:84:0x016d, B:86:0x017f, B:88:0x0184, B:90:0x0189, B:91:0x0190, B:93:0x01a2, B:95:0x01a7, B:96:0x01b3, B:98:0x01ba, B:101:0x01c1, B:103:0x01c7, B:105:0x01dc, B:107:0x01e3, B:110:0x01ea, B:112:0x01f0, B:115:0x0206, B:117:0x020b, B:121:0x0223, B:123:0x023a, B:118:0x0215, B:120:0x0219, B:114:0x01fc, B:104:0x01d2, B:127:0x0245), top: B:138:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0215 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:74:0x012e, B:76:0x0133, B:79:0x0145, B:81:0x0155, B:83:0x0159, B:84:0x016d, B:86:0x017f, B:88:0x0184, B:90:0x0189, B:91:0x0190, B:93:0x01a2, B:95:0x01a7, B:96:0x01b3, B:98:0x01ba, B:101:0x01c1, B:103:0x01c7, B:105:0x01dc, B:107:0x01e3, B:110:0x01ea, B:112:0x01f0, B:115:0x0206, B:117:0x020b, B:121:0x0223, B:123:0x023a, B:118:0x0215, B:120:0x0219, B:114:0x01fc, B:104:0x01d2, B:127:0x0245), top: B:138:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x023a A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:74:0x012e, B:76:0x0133, B:79:0x0145, B:81:0x0155, B:83:0x0159, B:84:0x016d, B:86:0x017f, B:88:0x0184, B:90:0x0189, B:91:0x0190, B:93:0x01a2, B:95:0x01a7, B:96:0x01b3, B:98:0x01ba, B:101:0x01c1, B:103:0x01c7, B:105:0x01dc, B:107:0x01e3, B:110:0x01ea, B:112:0x01f0, B:115:0x0206, B:117:0x020b, B:121:0x0223, B:123:0x023a, B:118:0x0215, B:120:0x0219, B:114:0x01fc, B:104:0x01d2, B:127:0x0245), top: B:138:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0133 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:74:0x012e, B:76:0x0133, B:79:0x0145, B:81:0x0155, B:83:0x0159, B:84:0x016d, B:86:0x017f, B:88:0x0184, B:90:0x0189, B:91:0x0190, B:93:0x01a2, B:95:0x01a7, B:96:0x01b3, B:98:0x01ba, B:101:0x01c1, B:103:0x01c7, B:105:0x01dc, B:107:0x01e3, B:110:0x01ea, B:112:0x01f0, B:115:0x0206, B:117:0x020b, B:121:0x0223, B:123:0x023a, B:118:0x0215, B:120:0x0219, B:114:0x01fc, B:104:0x01d2, B:127:0x0245), top: B:138:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0155 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:74:0x012e, B:76:0x0133, B:79:0x0145, B:81:0x0155, B:83:0x0159, B:84:0x016d, B:86:0x017f, B:88:0x0184, B:90:0x0189, B:91:0x0190, B:93:0x01a2, B:95:0x01a7, B:96:0x01b3, B:98:0x01ba, B:101:0x01c1, B:103:0x01c7, B:105:0x01dc, B:107:0x01e3, B:110:0x01ea, B:112:0x01f0, B:115:0x0206, B:117:0x020b, B:121:0x0223, B:123:0x023a, B:118:0x0215, B:120:0x0219, B:114:0x01fc, B:104:0x01d2, B:127:0x0245), top: B:138:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0184 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:74:0x012e, B:76:0x0133, B:79:0x0145, B:81:0x0155, B:83:0x0159, B:84:0x016d, B:86:0x017f, B:88:0x0184, B:90:0x0189, B:91:0x0190, B:93:0x01a2, B:95:0x01a7, B:96:0x01b3, B:98:0x01ba, B:101:0x01c1, B:103:0x01c7, B:105:0x01dc, B:107:0x01e3, B:110:0x01ea, B:112:0x01f0, B:115:0x0206, B:117:0x020b, B:121:0x0223, B:123:0x023a, B:118:0x0215, B:120:0x0219, B:114:0x01fc, B:104:0x01d2, B:127:0x0245), top: B:138:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a7 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:74:0x012e, B:76:0x0133, B:79:0x0145, B:81:0x0155, B:83:0x0159, B:84:0x016d, B:86:0x017f, B:88:0x0184, B:90:0x0189, B:91:0x0190, B:93:0x01a2, B:95:0x01a7, B:96:0x01b3, B:98:0x01ba, B:101:0x01c1, B:103:0x01c7, B:105:0x01dc, B:107:0x01e3, B:110:0x01ea, B:112:0x01f0, B:115:0x0206, B:117:0x020b, B:121:0x0223, B:123:0x023a, B:118:0x0215, B:120:0x0219, B:114:0x01fc, B:104:0x01d2, B:127:0x0245), top: B:138:0x001e }] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m41755f(LessonOnlineManager lessonOnlineManager, boolean z11, C32518b c32518b) throws Throwable {
        String str;
        String str2;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        lessonOnlineManager.getClass();
        if (!c32518b.m132376g()) {
            if (c32518b.m132373d()) {
                lessonOnlineManager.f37264l1 = false;
                C6335d.m22919d().m23008u().mo22907e(f37123I1, "getMeetingSetting error" + c32518b.f125856d);
                return;
            }
            return;
        }
        try {
            T t11 = c32518b.f125855c;
            if (t11 != 0) {
                try {
                    try {
                        if (((TData) t11).getResult() == 1) {
                            MeetExtend meetExtend = (MeetExtend) ((TData) c32518b.f125855c).getData();
                            if (meetExtend != null) {
                                int i11 = meetExtend.isAllowToLeave;
                                int i12 = meetExtend.isAllowUnmuteSelf;
                                int i13 = meetExtend.isLockMeet;
                                int i14 = meetExtend.isMuteAll;
                                int i15 = meetExtend.isAllowExitChat;
                                int i16 = meetExtend.isCloseVideoAll;
                                int i17 = meetExtend.waterMark;
                                int i18 = meetExtend.dynamicWaterMark;
                                String str3 = meetExtend.customWaterMarkText;
                                int i19 = meetExtend.customWaterMarkSwitch;
                                String str4 = meetExtend.customWaterMarkImgUrl;
                                String str5 = meetExtend.roomBgNowForMobile;
                                boolean z17 = i12 != C11330m.m43457g();
                                boolean z18 = i14 != C11330m.m43460j();
                                boolean z19 = i16 != C11330m.m43459i();
                                boolean zEquals = TextUtils.equals(str5, C11330m.f38445q);
                                if (i17 == C11330m.f38439k && i18 == C11330m.f38440l && TextUtils.equals(str3, C11330m.f38441m) && TextUtils.equals(str4, C11330m.f38443o)) {
                                    if (i19 == C11330m.f38442n) {
                                        z12 = false;
                                    }
                                    int i21 = meetExtend.onWaitRoom;
                                    if (i21 == C11330m.f38446r) {
                                    }
                                    int i22 = meetExtend.isAllowStudentJoinBeforeTeacher;
                                    if (i22 == C11330m.f38452x) {
                                    }
                                    int i23 = meetExtend.isAllowStudentHandsUpSpeak;
                                    if (i23 == C11330m.f38448t) {
                                    }
                                    int i24 = meetExtend.setAllowShowMembers;
                                    z15 = z12;
                                    if (i24 == C11330m.f38454z) {
                                    }
                                    int i25 = meetExtend.isAllowStudentShare;
                                    if (i25 == C11330m.f38447s) {
                                    }
                                    int i26 = meetExtend.isAllowStudentHandsUpShare;
                                    boolean z21 = z;
                                    if (i26 == C11330m.f38450v) {
                                    }
                                    if (!z17) {
                                        lessonOnlineManager.f37263l0 = false;
                                        boolean z22 = z18;
                                        boolean z23 = z19;
                                        str2 = "getMeetingSetting info = ";
                                        C11330m.m43466p(i11, i12, i13, i14, i15, i16, meetExtend.isAllowVideoSelf, meetExtend.isCloseScreenAll, meetExtend.isAllowScreenSelf, i17, i18, str5, i21, i23, meetExtend.isAllowStudentHandsUpVideo, i26, i25, meetExtend.memberIntoMute, i22, meetExtend.isAllowTeacherEndMeet, meetExtend.customWaterMarkText, meetExtend.customWaterMarkSwitch, meetExtend.customWaterMarkImgUrl, i24);
                                        if (z15) {
                                        }
                                        lessonOnlineManager.m41860E8(meetExtend.groupSetting);
                                        lessonOnlineManager.m41998W1(MeetingBean.getGroupSettingMap(meetExtend.groupSetting));
                                        if (z13) {
                                        }
                                        if (z14) {
                                        }
                                        if (!zEquals) {
                                        }
                                        if (C11330m.m43457g() != 1) {
                                            lessonOnlineManager.f37175C.clear();
                                            lessonOnlineManager.f37254i0 = false;
                                            lessonOnlineManager.f37245f0 = false;
                                            if (C11330m.m43458h() == 1) {
                                                lessonOnlineManager.f37178D.clear();
                                                z16 = false;
                                                lessonOnlineManager.f37257j0 = false;
                                                lessonOnlineManager.f37248g0 = false;
                                                if (C11330m.f38447s != 1) {
                                                }
                                                lessonOnlineManager.f37184F.postValue(lessonOnlineManager.f37175C);
                                                lessonOnlineManager.f37187G.postValue(lessonOnlineManager.f37178D);
                                                lessonOnlineManager.f37190H.postValue(lessonOnlineManager.f37181E);
                                                if (z11) {
                                                }
                                            }
                                        } else {
                                            lessonOnlineManager.f37175C.clear();
                                            lessonOnlineManager.f37254i0 = false;
                                            lessonOnlineManager.f37245f0 = false;
                                            if (C11330m.m43458h() == 1) {
                                            }
                                        }
                                    }
                                } else {
                                    z12 = true;
                                    int i212 = meetExtend.onWaitRoom;
                                    z13 = i212 == C11330m.f38446r;
                                    int i222 = meetExtend.isAllowStudentJoinBeforeTeacher;
                                    z14 = i222 == C11330m.f38452x;
                                    int i232 = meetExtend.isAllowStudentHandsUpSpeak;
                                    boolean z24 = i232 == C11330m.f38448t;
                                    int i242 = meetExtend.setAllowShowMembers;
                                    z15 = z12;
                                    boolean z25 = i242 == C11330m.f38454z;
                                    int i252 = meetExtend.isAllowStudentShare;
                                    boolean z26 = i252 == C11330m.f38447s;
                                    int i262 = meetExtend.isAllowStudentHandsUpShare;
                                    boolean z212 = z26;
                                    boolean z27 = i262 == C11330m.f38450v;
                                    if (!z17 || z24 || z212 || z27) {
                                        lessonOnlineManager.f37263l0 = false;
                                    }
                                    boolean z222 = z18;
                                    boolean z232 = z19;
                                    str2 = "getMeetingSetting info = ";
                                    C11330m.m43466p(i11, i12, i13, i14, i15, i16, meetExtend.isAllowVideoSelf, meetExtend.isCloseScreenAll, meetExtend.isAllowScreenSelf, i17, i18, str5, i212, i232, meetExtend.isAllowStudentHandsUpVideo, i262, i252, meetExtend.memberIntoMute, i222, meetExtend.isAllowTeacherEndMeet, meetExtend.customWaterMarkText, meetExtend.customWaterMarkSwitch, meetExtend.customWaterMarkImgUrl, i242);
                                    if (z15) {
                                        EventBus.getDefault().post(new C41402u());
                                    }
                                    lessonOnlineManager.m41860E8(meetExtend.groupSetting);
                                    lessonOnlineManager.m41998W1(MeetingBean.getGroupSettingMap(meetExtend.groupSetting));
                                    if (z13) {
                                        if (C11330m.f38446r == 0) {
                                            lessonOnlineManager.m41969S5(1);
                                            lessonOnlineManager.m41865F5();
                                            EventBus.getDefault().post(new C41400s(true));
                                        } else if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                                            lessonOnlineManager.m42231w5();
                                        }
                                    }
                                    if (z14) {
                                        if (C11330m.f38452x == 1) {
                                            lessonOnlineManager.m42198s8();
                                            lessonOnlineManager.m41881H5();
                                        } else if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                                            lessonOnlineManager.m42240x5();
                                        }
                                    }
                                    if (!zEquals) {
                                        EventBus.getDefault().post(new C41397p());
                                    }
                                    if (C11330m.m43457g() != 1 || C11330m.m43460j() == 0 || C11330m.m43455e() == 0) {
                                        lessonOnlineManager.f37175C.clear();
                                        lessonOnlineManager.f37254i0 = false;
                                        lessonOnlineManager.f37245f0 = false;
                                    }
                                    if (C11330m.m43458h() == 1 || C11330m.m43459i() == 0) {
                                        lessonOnlineManager.f37178D.clear();
                                        z16 = false;
                                        lessonOnlineManager.f37257j0 = false;
                                        lessonOnlineManager.f37248g0 = false;
                                    } else {
                                        if (C11330m.m43456f() == 0) {
                                            lessonOnlineManager.f37178D.clear();
                                            lessonOnlineManager.f37257j0 = false;
                                            lessonOnlineManager.f37248g0 = false;
                                        }
                                        z16 = false;
                                    }
                                    if (C11330m.f38447s != 1) {
                                        lessonOnlineManager.f37181E.clear();
                                        lessonOnlineManager.f37260k0 = z16;
                                        lessonOnlineManager.f37251h0 = z16;
                                    } else if (C11330m.f38450v == 0) {
                                        lessonOnlineManager.f37181E.clear();
                                        lessonOnlineManager.f37260k0 = false;
                                        lessonOnlineManager.f37251h0 = false;
                                    }
                                    lessonOnlineManager.f37184F.postValue(lessonOnlineManager.f37175C);
                                    lessonOnlineManager.f37187G.postValue(lessonOnlineManager.f37178D);
                                    lessonOnlineManager.f37190H.postValue(lessonOnlineManager.f37181E);
                                    if (z11) {
                                        lessonOnlineManager.m41866F6(z222, z25, z232, z24);
                                    }
                                }
                            } else {
                                str2 = "getMeetingSetting info = ";
                            }
                        } else {
                            str2 = "getMeetingSetting info = ";
                            C6335d.m22919d().m23008u().mo22909i(f37123I1, "getMeetingSetting getErrorMsg" + ((TData) c32518b.f125855c).getErrorMsg());
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = "getMeetingSetting info = ";
                        lessonOnlineManager.f37264l1 = false;
                        C6335d.m22919d().m23008u().mo22909i(f37123I1, str + lessonOnlineManager.m41895J3());
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            lessonOnlineManager.f37264l1 = false;
            C6335d.m22919d().m23008u().mo22909i(f37123I1, str2 + lessonOnlineManager.m41895J3());
        } catch (Throwable th4) {
            th = th4;
            str = "getMeetingSetting info = ";
        }
    }

    /* renamed from: i */
    public static /* synthetic */ void m41764i(LessonOnlineManager lessonOnlineManager, int i11) {
        PopupWindow popupWindow = lessonOnlineManager.f37186F1;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        lessonOnlineManager.f37186F1.dismiss();
        lessonOnlineManager.f37186F1 = null;
        C6335d.m22919d().m23008u().mo22905d(f37123I1, "NetStatus screenShareNetDisConnTip timeout remove popupWindow from:" + i11);
    }

    /* renamed from: m */
    public static /* synthetic */ int m41776m(ContactPersonInfo contactPersonInfo, ContactPersonInfo contactPersonInfo2) {
        if (contactPersonInfo == null) {
            return 1;
        }
        if (contactPersonInfo2 == null) {
            return -1;
        }
        return contactPersonInfo2.getStatus() - contactPersonInfo.getStatus();
    }

    /* renamed from: q5 */
    public static boolean m41792q5() {
        LessonOnlineManager lessonOnlineManager = f37125J1;
        return lessonOnlineManager != null && lessonOnlineManager.m42142m5();
    }

    /* renamed from: v1 */
    public static /* synthetic */ int m41807v1(LessonOnlineManager lessonOnlineManager) {
        int i11 = lessonOnlineManager.f37225Y;
        lessonOnlineManager.f37225Y = i11 + 1;
        return i11;
    }

    /* renamed from: A3 */
    public CloudDiskFile1 m41821A3() {
        return this.f37188G0;
    }

    /* renamed from: A4 */
    public final void m41822A4() {
        MeetRecordData meetRecordData = this.f37221W;
        if (meetRecordData == null || meetRecordData.mRecordData == null) {
            this.f37236c0 = 0;
            this.f37220V0.removeMessages(f37130N1);
            return;
        }
        C32589a c32589aM132490f = C32589a.m132490f();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM41976T4 = m41976T4();
        MeetRecordData meetRecordData2 = this.f37221W;
        String str = meetRecordData2.idStr;
        RecordData recordData = meetRecordData2.mRecordData;
        c32589aM132490f.m132505o(puid, strM41976T4, str, recordData.resourceId, recordData.sid, m41856E4(), m42221v4(), m42212u4(), 1).observeForever(new C11059u4());
        this.f37220V0.sendEmptyMessageDelayed(f37130N1, this.f37199L * 1000);
    }

    /* renamed from: A8 */
    public void m41826A8() {
        IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo;
        ArrayList arrayList = new ArrayList(C11350s1.m43545A().m43573L());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            UserStatusData userStatusData = (UserStatusData) arrayList.get(i11);
            if (userStatusData != null && !userStatusData.containStatus(2) && (audioVolumeInfo = userStatusData.getAudioVolumeInfo()) != null && audioVolumeInfo.volume >= m41732W3(C6759c.m24570a()).m41847D3()) {
                IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo2 = new IRtcEngineEventHandler.AudioVolumeInfo();
                audioVolumeInfo2.volume = 0;
                audioVolumeInfo2.uid = audioVolumeInfo.uid;
                audioVolumeInfo2.vad = audioVolumeInfo.vad;
                audioVolumeInfo2.voicePitch = audioVolumeInfo.voicePitch;
                userStatusData.setAudioVolumeInfo(audioVolumeInfo2);
            }
        }
    }

    /* renamed from: B2 */
    public final void m41829B2(JSONObject joOperate) {
        UserStatusData userStatusDataM43570I;
        Map<String, Integer> map;
        try {
            int iOptInt = joOperate.optInt("op");
            int iM106650u = C26103i.m106650u(joOperate.optString("memberPuid"), -1);
            if (iM106650u >= 0 && (userStatusDataM43570I = C11350s1.m43545A().m43570I(iM106650u)) != null) {
                String strOptString = joOperate.optString("callID", "");
                if (TextUtils.isEmpty(strOptString)) {
                    if (iOptInt == 0 && userStatusDataM43570I.containStatus(8)) {
                        userStatusDataM43570I.removeStatus(8);
                        return;
                    } else {
                        if (iOptInt != 1 || userStatusDataM43570I.containStatus(8)) {
                            return;
                        }
                        userStatusDataM43570I.appendStatus(8);
                        return;
                    }
                }
                C6335d.m22919d().mo22905d(f37123I1, "fxa dealCallStatus callId:" + strOptString);
                boolean z11 = false;
                if (this.f37273o1.containsKey(Integer.valueOf(iM106650u))) {
                    C6335d.m22919d().mo22905d(f37123I1, "fxa dealCallStatus containsKey userId:" + iM106650u);
                    map = this.f37273o1.get(Integer.valueOf(iM106650u));
                    if (map != null) {
                        C6335d.m22919d().mo22905d(f37123I1, "fxa dealCallStatus containsKey userId:" + iM106650u);
                        if (map.containsKey(strOptString)) {
                            C6335d.m22919d().mo22905d(f37123I1, "fxa dealCallStatus containsKey callId:" + strOptString);
                            Integer num = map.get(strOptString);
                            if (num != null && num.intValue() == 1) {
                                map.put(strOptString, Integer.valueOf(iOptInt));
                                C6335d.m22919d().mo22905d(f37123I1, "fxa dealCallStatus containsKey update opCached:" + num + " to op:" + iOptInt);
                            }
                        } else {
                            C6335d.m22919d().mo22905d(f37123I1, "fxa dealCallStatus not containsKey callId:" + strOptString);
                            map.put(strOptString, Integer.valueOf(iOptInt));
                        }
                        z11 = true;
                    }
                } else {
                    map = null;
                }
                if (!z11) {
                    C6335d.m22919d().mo22905d(f37123I1, "fxa dealCallStatus mapExists false init and save callId:" + strOptString + " op:" + iOptInt);
                    map = new HashMap<>();
                    map.put(strOptString, Integer.valueOf(iOptInt));
                }
                if (map.containsValue(1)) {
                    C6335d.m22919d().mo22905d(f37123I1, "fxa dealCallStatus mCallStateRecord containsValue 1");
                    if (!userStatusDataM43570I.containStatus(8)) {
                        C6335d.m22919d().mo22905d(f37123I1, "fxa dealCallStatus appendStatus PHONE_CALLING");
                        userStatusDataM43570I.appendStatus(8);
                    }
                } else {
                    C6335d.m22919d().mo22905d(f37123I1, "fxa dealCallStatus mCallStateRecord not containsValue 1");
                    if (userStatusDataM43570I.containStatus(8)) {
                        C6335d.m22919d().mo22905d(f37123I1, "fxa dealCallStatus removeStatus PHONE_CALLING");
                        userStatusDataM43570I.removeStatus(8);
                    }
                }
                this.f37273o1.put(Integer.valueOf(iM106650u), map);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22903b(f37123I1, "dealCallStatus--e = ", e11);
        }
    }

    /* renamed from: B3 */
    public long m41830B3() {
        MeetGroupSetting meetGroupSetting = this.f37179D0;
        if (meetGroupSetting == null || TextUtils.isEmpty(meetGroupSetting.getExpirationTime())) {
            return 0L;
        }
        try {
            return Long.parseLong(this.f37179D0.getExpirationTime());
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* renamed from: B4 */
    public int m41831B4() {
        return this.f37230a0;
    }

    /* renamed from: B6 */
    public final void m41833B6(long current) {
        this.f37220V0.post(new RunnableC11037r0());
        if (System.currentTimeMillis() - current < 1000) {
            SystemClock.sleep(System.currentTimeMillis() - current);
        }
        this.f37213S = false;
        if (this.f37205O == null) {
            this.f37217U.clear();
            this.f37220V0.removeMessages(f37132P1);
        } else if (!this.f37217U.isEmpty()) {
            this.f37220V0.post(new RunnableC11043s0());
        } else {
            this.f37220V0.removeMessages(f37132P1);
            this.f37220V0.sendEmptyMessageDelayed(f37132P1, 5000L);
        }
    }

    /* renamed from: B8 */
    public void m41835B8(String currentChatGroupId) {
        this.f37286t = currentChatGroupId;
    }

    /* renamed from: C3 */
    public String m41839C3() {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            return null;
        }
        return meetingBean.feedbackUrl;
    }

    /* renamed from: C4 */
    public C11335n1 m41840C4() {
        return this.f37242e0;
    }

    /* renamed from: C8 */
    public void m41844C8(CloudDiskFile1 dumpCloudFile) {
        this.f37188G0 = dumpCloudFile;
    }

    /* renamed from: C9 */
    public final void m41845C9(final String msg) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(msg).optJSONObject("refuseUnmutePeer");
            final String strOptString = jSONObjectOptJSONObject.optString("name", "");
            final String strOptString2 = jSONObjectOptJSONObject.optString("type", "");
            this.f37220V0.post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.y
                @Override // java.lang.Runnable
                public final void run() {
                    LessonOnlineManager.m41752e(this.f38944a, strOptString2, strOptString);
                }
            });
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f37123I1, "showRefuseUnmutePeerToash" + msg, e11);
        }
    }

    /* renamed from: D3 */
    public int m41847D3() {
        if (this.f37242e0 != null) {
            MeetingBean meetingBean = this.f37211R;
            if (meetingBean == null) {
                return 130;
            }
            return meetingBean.filterVolume;
        }
        MeetingBean meetingBean2 = this.f37211R;
        if (meetingBean2 == null) {
            return 20;
        }
        return meetingBean2.filterVolume;
    }

    /* renamed from: D4 */
    public CloudDiskScreenFile m41848D4() {
        return this.f37185F0;
    }

    /* renamed from: D6 */
    public final void m41850D6(String id2) {
        if (!this.f37294v1 || TextUtils.isEmpty(id2) || this.f37180D1 == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "onLiveJoinMeet = " + id2 + "; isLiveOpen = " + this.f37294v1);
        ContactPersonInfo contactPersonInfo = this.f37180D1.get(id2);
        if (contactPersonInfo != null) {
            contactPersonInfo.setStatus(2);
            this.f37180D1.put(id2, contactPersonInfo);
            Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
            while (it.hasNext()) {
                it.next().mo33211z3(id2);
            }
        }
    }

    /* renamed from: D7 */
    public final void m41851D7(int uid) {
        if (this.f37239d0 == null || !this.f37294v1) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "removeUserToLiveTranscoding.. isLiveOpen = " + this.f37294v1);
        this.f37239d0.m43188t0(uid);
    }

    /* renamed from: D8 */
    public void m41852D8(MeetGroupSetting groupSetting) {
        this.f37179D0 = groupSetting;
    }

    /* renamed from: D9 */
    public final void m41853D9(JSONObject joOperate) {
        this.f37220V0.post(new RunnableC11024p(joOperate));
    }

    /* renamed from: E3 */
    public final int m41855E3() {
        Context context = this.f37229a;
        if (context == null) {
            return 0;
        }
        return f37151i2 == 2 ? context.getResources().getInteger(C8207R.integer.lesson_float_view_weight) : context.getResources().getInteger(C8207R.integer.lesson_float_view_height);
    }

    /* renamed from: E5 */
    public void m41857E5() {
        List<InterfaceC10943b5> list = this.f37232b;
        if (list != null) {
            Iterator<InterfaceC10943b5> it = list.iterator();
            while (it.hasNext()) {
                it.next().mo33201l6();
            }
        }
        this.f37228Z0 = false;
        this.f37213S = false;
        EventBus.getDefault().post(new C41388g());
        m42188r7();
        m42060d2();
        m41837Ba();
        if (this.f37209Q != null) {
            m42109i7();
        }
    }

    /* renamed from: E6 */
    public final void m41858E6(String id2) {
        if (!this.f37294v1 || TextUtils.isEmpty(id2) || this.f37180D1 == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "onLiveLeftMeet = " + id2 + "; isLiveOpen = " + this.f37294v1);
        if (this.f37180D1.get(id2) != null) {
            this.f37180D1.remove(id2);
            Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
            while (it.hasNext()) {
                it.next().mo33211z3(id2);
            }
        }
    }

    /* renamed from: E8 */
    public void m41860E8(String groupSettingStr) {
        this.f37222W0 = groupSettingStr;
    }

    /* renamed from: F2 */
    public final void m41862F2(int uid, JSONObject jo2) {
        try {
            int i11 = jo2.getInt("op");
            String string = jo2.getString("type");
            if (TextUtils.equals(string, "audio")) {
                if (i11 == 0) {
                    C11350s1.m43545A().m43595k(uid, 2);
                    return;
                } else {
                    C11350s1.m43545A().m43605q0(uid, 2);
                    return;
                }
            }
            if (TextUtils.equals(string, "video")) {
                if (i11 == 0) {
                    m41851D7(uid);
                } else {
                    m42033a2(uid);
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: F3 */
    public final int m41863F3() {
        Context context = this.f37229a;
        if (context == null) {
            return 0;
        }
        return f37151i2 == 2 ? context.getResources().getInteger(C8207R.integer.lesson_float_view_height) : context.getResources().getInteger(C8207R.integer.lesson_float_view_weight);
    }

    /* renamed from: F4 */
    public float m41864F4() {
        return this.f37304z;
    }

    /* renamed from: F5 */
    public void m41865F5() {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43145a0();
        }
    }

    /* renamed from: F8 */
    public void m41868F8(boolean handup) {
        this.f37245f0 = handup;
    }

    /* renamed from: G2 */
    public final void m41870G2(String msgText) {
        if (TextUtils.isEmpty(msgText)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(msgText).optJSONObject(C41201c.f149574D);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("action");
                String strOptString2 = jSONObjectOptJSONObject.optString("groupId");
                String strOptString3 = jSONObjectOptJSONObject.optString("helpPuid");
                if (TextUtils.equals(strOptString, "2") && TextUtils.equals(strOptString3, AccountManager.m97946E().m97969F().getPuid())) {
                    Context context = this.f37229a;
                    C6518a.m23606k(context, context.getString(C8207R.string.course_online_teacher_busy_tip)).m23618n(17, 0, 0).m23623s();
                }
                m42224v7(strOptString2);
                if (this.f37209Q != null) {
                    if (TextUtils.equals(strOptString2, this.f37209Q.getGroupid() + "")) {
                        this.f37220V0.removeMessages(f37135S1);
                    }
                }
                if (TextUtils.equals(strOptString, "1")) {
                    Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
                    while (it.hasNext()) {
                        it.next().mo33201l6();
                    }
                } else if (TextUtils.equals(strOptString, "2")) {
                    Iterator<InterfaceC10943b5> it2 = this.f37232b.iterator();
                    while (it2.hasNext()) {
                        it2.next().mo33195Z4();
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: G3 */
    public long m41871G3() {
        ArrayList<LessonGroupMember> groupMembers;
        LessonGroupData lessonGroupData = this.f37205O;
        if (lessonGroupData == null || (groupMembers = lessonGroupData.getGroupMembers()) == null || groupMembers.isEmpty()) {
            return -1L;
        }
        Iterator<LessonGroupMember> it = groupMembers.iterator();
        while (it.hasNext()) {
            LessonGroupMember next = it.next();
            if (TextUtils.equals(next.getUid(), AccountManager.m97946E().m97969F().getPuid())) {
                return next.getGroupId();
            }
        }
        return -1L;
    }

    /* renamed from: G4 */
    public int m41872G4() {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            return 0;
        }
        return meetingBean.sdkType;
    }

    /* renamed from: G6 */
    public final void m41874G6(int uid, JSONObject joOperate) {
        List<RaiseHandsPerson> list = this.f37175C;
        if (list != null) {
            list.clear();
        }
        MediatorLiveData<List<RaiseHandsPerson>> mediatorLiveData = this.f37184F;
        if (mediatorLiveData != null) {
            mediatorLiveData.postValue(this.f37175C);
        }
        if (this.f37245f0) {
            this.f37220V0.post(new RunnableC11081y2(joOperate));
        }
    }

    /* renamed from: G7 */
    public void m41875G7(boolean isDirectClose) {
        if (!isDirectClose) {
            if (TextUtils.equals((this.f37301y - C11350s1.f38502r) + "", AccountManager.m97946E().m97969F().getPuid())) {
                return;
            }
        }
        FloatWisdomView floatWisdomView = this.f37241e;
        if (floatWisdomView != null) {
            WindowManager.LayoutParams layoutParams = this.f37247g;
            if (layoutParams != null) {
                this.f37256j = layoutParams.x;
                this.f37259k = layoutParams.y;
            } else {
                this.f37256j = -1;
                this.f37259k = -1;
            }
            try {
                this.f37244f.removeViewImmediate(floatWisdomView);
                this.f37241e = null;
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(f37123I1, " failed to remove wisdom float view " + e11);
            }
        }
    }

    /* renamed from: G8 */
    public void m41876G8(int recordStatus) {
        this.f37233b0 = recordStatus;
    }

    /* renamed from: H2 */
    public final void m41878H2(String text) {
        if (TextUtils.isEmpty(text)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "fxa dealRecordStatusMsg in");
        try {
            JSONObject jSONObject = new JSONObject(text);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C41201c.f149572B);
            if (jSONObjectOptJSONObject == null) {
                C6335d.m22919d().m23008u().mo22909i(f37123I1, "fxa dealRecordStatusMsg joOperate null");
                return;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("status");
            String strOptString = jSONObjectOptJSONObject.optString("recordUid");
            String strOptString2 = jSONObjectOptJSONObject.optString("operateUid");
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "fxa dealRecordStatusMsg status:" + iOptInt);
            if (iOptInt == 1) {
                if (this.f37200L0 == null) {
                    this.f37200L0 = jSONObjectOptJSONObject.optString("recodingId", null);
                }
                if (this.f37202M0 == null) {
                    this.f37202M0 = jSONObjectOptJSONObject.optString("sid", null);
                }
                if (this.f37204N0 == null) {
                    this.f37204N0 = jSONObjectOptJSONObject.optString("resourceId", null);
                }
                if (this.f37198K0 == null) {
                    this.f37198K0 = jSONObjectOptJSONObject.optString("recordUid", null);
                }
                if (!TextUtils.equals(strOptString, AccountManager.m97946E().m97969F().getPuid())) {
                    if (this.f37227Z == null) {
                        this.f37227Z = new MeetRecordData();
                    }
                    MeetRecordData meetRecordData = this.f37227Z;
                    if (meetRecordData.mRecordData == null) {
                        meetRecordData.mRecordData = new RecordData();
                    }
                    MeetRecordData meetRecordData2 = this.f37227Z;
                    String str = this.f37200L0;
                    meetRecordData2.idStr = str;
                    RecordData recordData = meetRecordData2.mRecordData;
                    recordData.recordPuid = strOptString;
                    recordData.sid = this.f37202M0;
                    recordData.resourceId = this.f37204N0;
                    recordData.recoding_id = str;
                    recordData.recordPuid = strOptString;
                }
                if (this.f37230a0 == 1) {
                    return;
                }
                this.f37230a0 = 1;
                MeetingBean meetingBean = this.f37211R;
                if (meetingBean != null) {
                    meetingBean.autoRecordTime = null;
                }
            } else if (iOptInt == 2) {
                this.f37230a0 = 2;
            } else if (iOptInt == 3) {
                this.f37230a0 = 3;
                if (this.f37233b0 == 2 && !TextUtils.equals(strOptString, AccountManager.m97946E().m97969F().getPuid())) {
                    this.f37233b0 = 0;
                }
            } else {
                m42153n7(strOptString2, jSONObject.optString("operateUserName"));
            }
            Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
            while (it.hasNext()) {
                it.next().mo33212z7();
            }
            if (iOptInt != 0) {
                EventBus.getDefault().post(new C41396o());
            }
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "fxa dealRecordStatusMsg err:" + e11.getMessage());
            e11.printStackTrace();
        }
    }

    /* renamed from: H3 */
    public long m41879H3() {
        TokenInfo tokenInfo = this.f37209Q;
        if (tokenInfo != null) {
            return tokenInfo.getGroupid();
        }
        return 0L;
    }

    /* renamed from: H4 */
    public int m41880H4() {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            return 5;
        }
        return meetingBean.sharePointerInterval;
    }

    /* renamed from: H5 */
    public void m41881H5() {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43147b0();
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43527z();
        }
    }

    /* renamed from: I2 */
    public final void m41886I2(JSONObject setTeacher) {
        try {
            int i11 = setTeacher.getInt("op");
            this.f37220V0.post(new RunnableC11070w3(setTeacher.getString("memberPuid"), i11, setTeacher.getString("operator")));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: I3 */
    public MeetGroupSetting m41887I3() {
        return this.f37179D0;
    }

    /* renamed from: I4 */
    public String m41888I4() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.sharePointerURL;
    }

    /* renamed from: I6 */
    public final void m41890I6(int uid, JSONObject joOperate) {
        this.f37220V0.post(new RunnableC10980h3(joOperate));
    }

    /* renamed from: I8 */
    public int m41892I8(int renderMode, int mirrorMode) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            return c11282d.m43128R0(renderMode, mirrorMode);
        }
        return -1;
    }

    /* renamed from: I9 */
    public final void m41893I9() {
        MeetGroupSetting meetGroupSetting = this.f37179D0;
        if (meetGroupSetting == null || TextUtils.isEmpty(meetGroupSetting.getAutoLeaveSecond()) || C26103i.m106649t(this.f37179D0.getAutoLeaveSecond()) <= 0) {
            m41849D5();
            return;
        }
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null && (activityM30980n instanceof FragmentActivity)) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            this.f37270n1 = customerDialog;
            customerDialog.m24858C(String.format(this.f37229a.getString(C8207R.string.course_online_student_leave_group_tip), this.f37179D0.getAutoLeaveSecond()));
            this.f37270n1.m24867L(C8207R.string.course_online_back_to_class, new DialogInterfaceOnClickListenerC11052t3());
            this.f37270n1.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC11058u3());
        }
        CountDownTimerC11064v3 countDownTimerC11064v3 = new CountDownTimerC11064v3((C26103i.m106649t(this.f37179D0.getAutoLeaveSecond()) * 1000) + 600, 1000L);
        this.f37287t0 = countDownTimerC11064v3;
        countDownTimerC11064v3.start();
        CustomerDialog customerDialog2 = this.f37270n1;
        if (customerDialog2 != null) {
            customerDialog2.show();
        }
    }

    /* renamed from: J2 */
    public final void m41894J2(String msgText) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(msgText).optJSONObject(C41201c.f149571A);
            if (jSONObjectOptJSONObject != null) {
                m41837Ba();
                ViolationPerson violationPerson = new ViolationPerson(jSONObjectOptJSONObject.optString("puid"), 5000L);
                this.f37176C0 = violationPerson;
                this.f37194I0.postValue(violationPerson);
                try {
                    CountDownTimerC11022o3 countDownTimerC11022o3 = new CountDownTimerC11022o3(5500L, 1000L);
                    this.f37173B0 = countDownTimerC11022o3;
                    countDownTimerC11022o3.start();
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException unused2) {
        }
    }

    /* renamed from: J3 */
    public ConcurrentHashMap<String, GroupSettingBean> m41895J3() {
        return this.f37224X0;
    }

    /* renamed from: J4 */
    public String m41896J4() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.shortLink;
    }

    /* renamed from: J5 */
    public final void m41897J5(int action, long lessonGroupByGroupId, int moveAction) {
        if (this.f37205O != null) {
            Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
            while (it.hasNext()) {
                it.next().mo33191V4(action);
            }
        }
        m41957Q9(action, lessonGroupByGroupId, moveAction);
    }

    /* renamed from: J6 */
    public final void m41898J6(int uid, JSONObject joOperate) {
        this.f37220V0.post(new RunnableC10948c3(joOperate));
    }

    /* renamed from: J7 */
    public final void m41899J7(Context context, String qrcode, String uuid, int type) {
        C32813c.m133429s(context, qrcode, uuid, type, new C10978h1(qrcode));
    }

    /* renamed from: J8 */
    public void m41900J8(int markX) {
        this.f37256j = markX;
    }

    /* renamed from: K3 */
    public TokenInfo m41903K3(String channel) {
        ArrayList<TokenInfo> tokenInfos;
        LessonGroupData lessonGroupData = this.f37205O;
        if (lessonGroupData == null || (tokenInfos = lessonGroupData.getTokenInfos()) == null || tokenInfos.isEmpty()) {
            return null;
        }
        Iterator<TokenInfo> it = tokenInfos.iterator();
        while (it.hasNext()) {
            TokenInfo next = it.next();
            if (TextUtils.equals(channel, next.getChannelId())) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: K4 */
    public int m41904K4() {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            return 60;
        }
        return meetingBean.statInterval;
    }

    /* renamed from: K5 */
    public void m41905K5() {
        m41913L5(false, -1, -1L, -1);
    }

    /* renamed from: K6 */
    public final void m41906K6(int uid, JSONObject joOperate) {
        this.f37220V0.post(new RunnableC10941b3(joOperate));
    }

    /* renamed from: K7 */
    public void m41907K7() {
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43508h(c11335n1.m43517p());
        }
    }

    /* renamed from: K8 */
    public void m41908K8(int markY) {
        this.f37259k = markY;
    }

    /* renamed from: L3 */
    public TokenInfo m41911L3(long groupId) {
        ArrayList<TokenInfo> tokenInfos;
        LessonGroupData lessonGroupData = this.f37205O;
        if (lessonGroupData == null || (tokenInfos = lessonGroupData.getTokenInfos()) == null || tokenInfos.isEmpty()) {
            return null;
        }
        Iterator<TokenInfo> it = tokenInfos.iterator();
        while (it.hasNext()) {
            TokenInfo next = it.next();
            if (next.getGroupid() == groupId) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: L4 */
    public String m41912L4() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.statPointerURL;
    }

    /* renamed from: L6 */
    public final void m41914L6(int uid, JSONObject joOperate) {
        List<RaiseHandsPerson> list = this.f37181E;
        if (list != null) {
            list.clear();
        }
        MediatorLiveData<List<RaiseHandsPerson>> mediatorLiveData = this.f37190H;
        if (mediatorLiveData != null) {
            mediatorLiveData.postValue(this.f37181E);
        }
        if (this.f37251h0) {
            this.f37220V0.post(new RunnableC10934a3(joOperate));
        }
    }

    /* renamed from: L7 */
    public final void m41915L7() {
        this.f37262l = "";
        this.f37265m = "";
        this.f37268n = "";
        this.f37280r = "";
        this.f37274p = "";
        this.f37286t = "";
        f37155m2 = false;
        this.f37205O = null;
        this.f37209Q = null;
        this.f37211R = null;
        this.f37179D0 = null;
        this.f37221W = null;
        this.f37298x = null;
        this.f37217U.clear();
        this.f37213S = false;
        this.f37264l1 = false;
        this.f37201M = false;
        this.f37183E1 = false;
        this.f37249g1 = false;
        this.f37279q1 = false;
        this.f37224X0.clear();
        this.f37253i = new FloatOnlineShareView.C10154d(90, 160);
        f37164v2 = 0L;
        f37165w2 = 0L;
    }

    /* renamed from: L8 */
    public void m41916L8(MeetingBean meetingBean) {
        this.f37211R = meetingBean;
    }

    /* renamed from: M2 */
    public final void m41918M2(int uid, int isBan) {
        C32813c.m133415e(m41976T4(), uid + "", m42184r3(), isBan, new C11060v(uid));
    }

    /* renamed from: M3 */
    public List<RaiseHandsPerson> m41919M3() {
        return this.f37175C;
    }

    /* renamed from: M4 */
    public int m41920M4() {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            return 10;
        }
        return meetingBean.statTalkInterval;
    }

    /* renamed from: M6 */
    public final void m41922M6(int uid, JSONObject joOperate) {
        List<RaiseHandsPerson> list = this.f37178D;
        if (list != null) {
            list.clear();
        }
        MediatorLiveData<List<RaiseHandsPerson>> mediatorLiveData = this.f37187G;
        if (mediatorLiveData != null) {
            mediatorLiveData.postValue(this.f37178D);
        }
        if (this.f37248g0) {
            this.f37220V0.post(new RunnableC11087z2(joOperate));
        }
    }

    /* renamed from: M8 */
    public void m41924M8(CloudDiskScreenFile screenFile) {
        this.f37185F0 = screenFile;
    }

    /* renamed from: N2 */
    public final void m41926N2() {
        CustomerDialog customerDialog = this.f37270n1;
        if (customerDialog == null || !customerDialog.isShowing()) {
            return;
        }
        this.f37270n1.dismiss();
    }

    /* renamed from: N3 */
    public List<RaiseHandsPerson> m41927N3() {
        return this.f37181E;
    }

    /* renamed from: N4 */
    public String m41928N4() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.statTalkPointerURL;
    }

    /* renamed from: N7 */
    public void m41931N7(final int from) {
        if (this.f37189G1) {
            return;
        }
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null && !C8104e.m30969l().m30985s()) {
            if ("LesssonOnlineActivitySw".equals(activityM30980n.getClass().getSimpleName())) {
                return;
            }
            PopupWindow popupWindow = new PopupWindow(LayoutInflater.from(activityM30980n).inflate(C8207R.layout.lesson_circle_bar_with_text_center_parent, (ViewGroup) null), -1, -1, true);
            this.f37186F1 = popupWindow;
            popupWindow.setOutsideTouchable(true);
            this.f37186F1.setFocusable(true);
            this.f37186F1.showAtLocation(activityM30980n.getWindow().getDecorView(), 17, 0, 0);
            C6335d.m22919d().m23008u().mo22905d(f37123I1, "NetStatus screenShareNetDisConnTip window show from:" + from);
            this.f37189G1 = true;
            new Handler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.w
                @Override // java.lang.Runnable
                public final void run() {
                    LessonOnlineManager.m41764i(this.f38938a, from);
                }
            }, 20000L);
            return;
        }
        if (Build.VERSION.SDK_INT < 30) {
            C6518a.m23606k(this.f37229a.getApplicationContext(), this.f37229a.getString(C8207R.string.course_online_net_down)).m23618n(17, 0, 0).m23623s();
            C6335d.m22919d().m23008u().mo22905d(f37123I1, "NetStatus screenShareNetDisConnTip toast 1 from:" + from);
        } else {
            Toast toastMakeText = Toast.makeText(this.f37229a.getApplicationContext(), this.f37229a.getString(C8207R.string.course_online_net_down), 1);
            toastMakeText.setGravity(17, 0, 0);
            toastMakeText.show();
            C6335d.m22919d().m23008u().mo22905d(f37123I1, "NetStatus screenShareNetDisConnTip toast 2 from:" + from);
        }
        this.f37189G1 = true;
    }

    /* renamed from: N8 */
    public void m41932N8(int oritation) {
        f37151i2 = oritation;
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43174o1(oritation);
        }
    }

    /* renamed from: O2 */
    public final void m41934O2() {
        CustomerDialog customerDialog = this.f37281r0;
        if (customerDialog != null) {
            customerDialog.dismiss();
            this.f37281r0 = null;
            C3190c.m5487a("LessonOnlineManager_dismissReconnectDialog");
        }
    }

    /* renamed from: O3 */
    public List<RaiseHandsPerson> m41935O3() {
        return this.f37178D;
    }

    /* renamed from: O4 */
    public String m41936O4() {
        MeetGroupInfo meetGroupInfo;
        MeetingBean meetingBean = this.f37211R;
        return (meetingBean == null || (meetGroupInfo = meetingBean.groupInfo) == null) ? "" : meetGroupInfo.activityTitle;
    }

    /* renamed from: O7 */
    public void m41939O7(int from) {
        if (this.f37189G1) {
            if (this.f37186F1 != null) {
                try {
                    this.f37220V0.post(new RunnableC10960e1(from));
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22906d(f37123I1, "NetStatus screenShareNetResumeTip ..", e11);
                }
            }
            if (C8104e.m30969l().m30980n() == null || C8104e.m30969l().m30985s() || this.f37186F1 == null) {
                this.f37220V0.post(new RunnableC10966f1(from));
            }
        }
    }

    /* renamed from: O8 */
    public void m41940O8(boolean enabled) {
        try {
            C22775j0.m91370i(this.f37229a, f37162t2 + "_" + AccountManager.m97946E().m97969F().getPuid(), Boolean.valueOf(enabled));
        } catch (Exception unused) {
        }
    }

    /* renamed from: O9 */
    public final void m41941O9() {
        if (this.f37229a == null || !AccountManager.m97946E().m98013d0()) {
            return;
        }
        this.f37285s1 = true;
        FloatOnlineShareView floatOnlineShareView = this.f37282r1;
        if (floatOnlineShareView == null || !floatOnlineShareView.isShown()) {
            if (this.f37282r1 == null) {
                this.f37282r1 = new FloatOnlineShareView(this.f37229a);
            }
            this.f37282r1.m38740t();
        }
    }

    /* renamed from: P3 */
    public final HelpMessage m41943P3(String groupid) {
        List<HelpMessage> list = this.f37235c;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (HelpMessage helpMessage : this.f37235c) {
            if (TextUtils.equals(groupid, helpMessage.getGroupId())) {
                return helpMessage;
            }
        }
        return null;
    }

    /* renamed from: P4 */
    public String m41944P4() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.title;
    }

    /* renamed from: P8 */
    public void m41948P8(float screenShareViewScale) {
        this.f37304z = screenShareViewScale;
    }

    /* renamed from: P9 */
    public final void m41949P9() {
        AutoRecordTime autoRecordTime;
        try {
            if (this.f37230a0 != 0) {
                C6335d.m22919d().m23008u().mo22909i(f37123I1, "startAutoRecord already recording");
                return;
            }
            UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
            if (userStatusDataM43568B == null) {
                C6335d.m22919d().m23008u().mo22909i(f37123I1, "startAutoRecord my UserStatusData null");
                return;
            }
            if (!C11350s1.m43558b0(userStatusDataM43568B.getPuid())) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (jUptimeMillis - f37164v2 > 300000) {
                    C6335d.m22919d().m23008u().mo22909i(f37123I1, "startAutoRecord not ManagerRole");
                    f37164v2 = jUptimeMillis;
                    return;
                }
                return;
            }
            MeetingBean meetingBean = this.f37211R;
            if (meetingBean == null || (autoRecordTime = meetingBean.autoRecordTime) == null) {
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                if (jUptimeMillis2 - f37165w2 > 300000) {
                    C6335d.m22919d().m23008u().mo22909i(f37123I1, "startAutoRecord meetingBean err");
                    f37165w2 = jUptimeMillis2;
                    return;
                }
                return;
            }
            if (autoRecordTime.autoRecordType == 1) {
                m41973S9(true);
                C6335d.m22919d().m23008u().mo22905d(f37123I1, "startAutoRecord forced by type==1");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            AutoRecordTime autoRecordTime2 = this.f37211R.autoRecordTime;
            if (jCurrentTimeMillis < autoRecordTime2.autoRecordStartTime || jCurrentTimeMillis > autoRecordTime2.autoRecordEndTime) {
                C6335d.m22919d().m23008u().mo22905d(f37123I1, "startAutoRecord failed,time not match");
            } else {
                m41973S9(true);
                C6335d.m22919d().m23008u().mo22905d(f37123I1, "startAutoRecord succ");
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "startAutoRecord exception:" + e11.getMessage());
        }
    }

    /* renamed from: Q2 */
    public final void m41950Q2(int uid, int screenShare) {
        this.f37220V0.post(new RunnableC11084z(uid, screenShare));
    }

    /* renamed from: Q3 */
    public final HelpMessage m41951Q3(String puid) {
        List<HelpMessage> list = this.f37235c;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (HelpMessage helpMessage : this.f37235c) {
            String puid2 = helpMessage.getPuid();
            if (!TextUtils.isEmpty(puid2)) {
                if (puid2.contains(",")) {
                    String[] strArrSplit = puid2.split(",");
                    if (strArrSplit != null && strArrSplit.length > 0) {
                        for (String str : strArrSplit) {
                            if (TextUtils.equals(str, puid)) {
                                return helpMessage;
                            }
                        }
                    }
                } else if (TextUtils.equals(puid2, puid)) {
                    return helpMessage;
                }
            }
        }
        return null;
    }

    /* renamed from: Q4 */
    public String m41952Q4() {
        TokenInfo tokenInfo = this.f37209Q;
        return (tokenInfo == null || TextUtils.isEmpty(tokenInfo.getChatId())) ? "" : this.f37209Q.getChatId();
    }

    /* renamed from: Q8 */
    public void m41956Q8(String puid, int op2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("op", op2);
            jSONObject.put("memberPuid", puid);
            jSONObject.put("operator", AccountManager.m97946E().m97969F().getPuid());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C41201c.f149591j, jSONObject);
            m42083f8(jSONObject2.toString());
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22908e(f37123I1, puid + " = setTeacher = " + op2, e11);
        }
    }

    /* renamed from: R2 */
    public void m41958R2() {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43199z();
        }
    }

    /* renamed from: R3 */
    public List<HelpMessage> m41959R3() {
        return this.f37235c;
    }

    /* renamed from: R4 */
    public int m41960R4() {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            return 0;
        }
        return meetingBean.type;
    }

    /* renamed from: R5 */
    public void m41961R5(long groupid, int opt) {
        ArrayList<LessonGroupMember> groupMembers;
        long j11;
        String userAttendId;
        LessonGroupData lessonGroupData = this.f37205O;
        if (lessonGroupData == null || (groupMembers = lessonGroupData.getGroupMembers()) == null) {
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        Iterator<LessonGroupMember> it = groupMembers.iterator();
        while (true) {
            if (!it.hasNext()) {
                j11 = groupid;
                userAttendId = "";
                break;
            }
            LessonGroupMember next = it.next();
            if (TextUtils.equals(next.getUid(), puid)) {
                userAttendId = next.getUserAttendId();
                if (groupid <= 0) {
                    groupid = next.getGroupId();
                }
                j11 = groupid;
            }
        }
        if (TextUtils.isEmpty(userAttendId)) {
            C6335d.m22919d().m23008u().mo22909i(f37123I1, opt + " = managerGroup groupid userAttendIds isEmpty " + j11);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, opt + " = managerGroup groupid = " + j11);
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(userAttendId);
            C32813c.m133425o(m41976T4(), j11, m42096h3() + "", jSONArray.toString(), opt).observeForever(new C11013n0());
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "managerGroup e" + e11);
        }
    }

    /* renamed from: R6 */
    public void m41962R6() {
        WebClient webClient = this.f37191H0;
        if (webClient == null || webClient.m106541k() == null || C26119y.m106919e0(this.f37191H0.m106541k().getContext())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C8560b.f28101f0, 1);
            jSONObject.put("type", this.f37298x);
            jSONObject.put("channelCode", this.f37280r);
            this.f37191H0.m106555y("CLIENT_START_WISDOM_SCREEN", jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: R7 */
    public void m41963R7(int status, String callID, @NonNull RKConfRequestCallBack requestCallBack) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43192v0(status, callID, new C11020o1(requestCallBack));
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43487N(status, callID, new C11026p1(requestCallBack));
        }
    }

    /* renamed from: R8 */
    public void m41964R8(String activityTitle) {
        MeetGroupInfo meetGroupInfo;
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null || (meetGroupInfo = meetingBean.groupInfo) == null) {
            return;
        }
        meetGroupInfo.activityTitle = activityTitle;
    }

    /* renamed from: S3 */
    public int m41967S3() {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            return 10000;
        }
        return meetingBean.hosterLimit;
    }

    /* renamed from: S5 */
    public void m41969S5(int action) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", action);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C41201c.f149585d, jSONObject);
            C11282d c11282d = this.f37239d0;
            if (c11282d != null) {
                c11282d.m43110I0(jSONObject2.toString());
            }
            C11335n1 c11335n1 = this.f37242e0;
            if (c11335n1 != null) {
                c11335n1.m43498Y(jSONObject2.toString());
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: S6 */
    public final void m41970S6(Activity activity, String url, String title, boolean needEventOnFinish) {
        if (activity == null) {
            activity = C8104e.m30969l().m30980n();
        }
        if (!C26117w.m106865q(url) && !C26117w.m106871w(url)) {
            url = "http://" + url;
        }
        Intent intent = new Intent(activity, (Class<?>) MeetingFeedBackWebViewActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(title);
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.putExtra("needEventOnFinish", needEventOnFinish);
        intent.addFlags(131072);
        activity.startActivity(intent);
    }

    /* renamed from: S7 */
    public void m41971S7(int uid) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43194w0(uid);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43488O(uid);
        }
    }

    /* renamed from: S8 */
    public void m41972S8(boolean enabled, VirtualBackgroundSource backgroundSource) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43097C(enabled, backgroundSource, new SegmentationProperty());
        }
    }

    /* renamed from: T2 */
    public RKConfErrorCode m41974T2(boolean isShare, Intent intent, boolean publishAudio) {
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            return c11335n1.m43482I(isShare, intent, publishAudio);
        }
        return null;
    }

    /* renamed from: T3 */
    public String m41975T3() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.idCode;
    }

    /* renamed from: T4 */
    public String m41976T4() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.uuid;
    }

    /* renamed from: T5 */
    public void m41977T5(int puid) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("puid", puid + "");
            jSONObject.put("operator", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put("operatorName", AccountManager.m97946E().m97969F().getName());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("handleMoveToWaitRoom", jSONObject);
            if (this.f37239d0 != null) {
                m42110i8(puid, jSONObject2.toString());
            }
            C11335n1 c11335n1 = this.f37242e0;
            if (c11335n1 != null) {
                c11335n1.m43491R(puid + "", jSONObject2.toString());
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: T6 */
    public void m41978T6(boolean enabled) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43169m0(enabled);
        }
    }

    /* renamed from: T8 */
    public void m41980T8(WebClient mWebClient) {
        this.f37191H0 = mWebClient;
    }

    /* renamed from: U3 */
    public int m41983U3() {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            return 10;
        }
        return meetingBean.imgCheckHZ;
    }

    /* renamed from: U4 */
    public ViolationPerson m41984U4() {
        return this.f37176C0;
    }

    /* renamed from: U5 */
    public void m41985U5(int puid, String name, int action) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("puid", puid + "");
            jSONObject.put("name", name);
            jSONObject.put("operator", AccountManager.m97946E().m97969F().getPuid());
            jSONObject.put("operatorName", AccountManager.m97946E().m97969F().getName());
            jSONObject.put("type", action);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("handleWaitRoomIO", jSONObject);
            C11282d c11282d = this.f37239d0;
            if (c11282d != null) {
                c11282d.m43114K0(puid, jSONObject2.toString());
            }
            C11335n1 c11335n1 = this.f37242e0;
            if (c11335n1 != null) {
                c11335n1.m43474A(puid + "", jSONObject2.toString());
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: U6 */
    public void m41986U6(int uid) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43116L0(uid, "unmuteVideoPeer", new C11063v2(uid, uid));
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43492S(uid + "", "unmuteVideoPeer", new C11069w2(uid, uid));
        }
    }

    /* renamed from: U8 */
    public void m41988U8(int uid, TextureView ssV, int renderMode) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43142Y0(ssV, renderMode, uid);
        }
    }

    /* renamed from: V2 */
    public final void m41991V2() {
        if (this.f37294v1) {
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "endLive...");
            ((InterfaceC32814d) C32535s.m132434f("https://k.chaoxing.com/").m160426g(InterfaceC32814d.class)).m133461a(AccountManager.m97946E().m97969F().getPuid(), this.f37174B1).mo160392i(new C10939b1());
        }
    }

    /* renamed from: V4 */
    public MediatorLiveData<ViolationPerson> m41992V4() {
        return this.f37194I0;
    }

    /* renamed from: V6 */
    public void m41994V6(int uid) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43116L0(uid, "unmuteAudioPeer", new C11027p2(uid, uid));
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43492S(uid + "", "unmuteAudioPeer", new C11033q2(uid, uid));
        }
    }

    /* renamed from: V7 */
    public void m41995V7(String handPuid, String handName, int result) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", result);
            jSONObject2.put("handPuid", handPuid);
            jSONObject2.put("handName", handName);
            jSONObject2.put("operator", AccountManager.m97946E().m97969F().getPuid());
            jSONObject2.put("operatorName", AccountManager.m97946E().m97969F().getName());
            jSONObject.put(C41201c.f149596o, jSONObject2);
            m42092g8(jSONObject.toString(), new C10947c2(handPuid));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: V8 */
    public final void m41996V8(int uid, int screenShare) {
        this.f37220V0.post(new RunnableC11078y(uid, screenShare));
    }

    /* renamed from: W1 */
    public void m41998W1(Map<String, GroupSettingBean> map) {
        if (map != null) {
            this.f37224X0.putAll(map);
        }
    }

    /* renamed from: W4 */
    public void m42000W4() {
        AudioManager audioManager = this.f37172B;
        if (audioManager != null) {
            int streamVolume = audioManager.getStreamVolume(1);
            int streamVolume2 = this.f37172B.getStreamVolume(3);
            int streamVolume3 = this.f37172B.getStreamVolume(0);
            C6335d.m22919d().mo22909i("audioManager", "systemVolum===" + streamVolume + "-----musicVolum===" + streamVolume2 + "------" + streamVolume3);
        }
    }

    /* renamed from: W6 */
    public boolean m42002W6() {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43171n0();
        }
        C11335n1 c11335n1 = this.f37242e0;
        boolean zM43508h = c11335n1 != null ? c11335n1.m43508h(AudioSpeakModel.SPEAKER) : true;
        m41954Q6();
        return zM43508h;
    }

    /* renamed from: W7 */
    public void m42003W7(String handPuid, String handName, int result) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", result);
            jSONObject2.put("puid", handPuid);
            jSONObject2.put("name", handName);
            jSONObject2.put("operator", AccountManager.m97946E().m97969F().getPuid());
            jSONObject2.put("operatorName", AccountManager.m97946E().m97969F().getName());
            jSONObject.put(C41201c.f149599r, jSONObject2);
            m42092g8(jSONObject.toString(), new C10961e2(result, handPuid));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: W8 */
    public final void m42004W8(IRtcEngineEventHandler.RemoteVideoStats videoStats) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43144Z0(videoStats);
        }
    }

    /* renamed from: W9 */
    public void m42005W9(Activity activity) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43156f1(this.f37209Q, activity);
        }
        if (this.f37242e0 != null) {
            if (TextUtils.equals("sideScreen", this.f37298x) || TextUtils.equals("mainScreen", this.f37298x)) {
                this.f37242e0.m43502c0(activity);
            } else {
                this.f37242e0.m43501b0(activity);
            }
        }
    }

    /* renamed from: X1 */
    public void m42006X1(InterfaceC10943b5 onlineListener) {
        this.f37232b.add(onlineListener);
    }

    /* renamed from: X2 */
    public final void m42007X2(int endStatus, int exitClassChat, int exitReason) {
        final HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("uuid", m41976T4());
        map.put("endStatus", endStatus + "");
        map.put("classId", m42184r3());
        if (exitClassChat >= 0) {
            map.put("exitClassChat", exitClassChat + "");
        }
        map.put("exitReason", exitReason + "");
        this.f37220V0.post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.d0
            @Override // java.lang.Runnable
            public final void run() {
                C32813c.m133416f(map, null);
            }
        });
    }

    /* renamed from: X3 */
    public String m42008X3() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.jobUrl;
    }

    /* renamed from: X7 */
    public void m42012X7(String handPuid, String handName, int result) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", result);
            jSONObject2.put("puid", handPuid);
            jSONObject2.put("name", handName);
            jSONObject2.put("operator", AccountManager.m97946E().m97969F().getPuid());
            jSONObject2.put("operatorName", AccountManager.m97946E().m97969F().getName());
            jSONObject.put(C41201c.f149597p, jSONObject2);
            m42092g8(jSONObject.toString(), new C10954d2(handPuid));
        } catch (JSONException e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "------sendHandupVideoOperateMessage-------handPuid==" + handPuid + "----" + e11);
        }
    }

    /* renamed from: X8 */
    public void m42013X8(int uid, int screenShare) {
        StringBuilder sb2;
        try {
            ViewGroup relativeLayout = new RelativeLayout(this.f37229a);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            relativeLayout.setLayoutParams(layoutParams);
            C11282d c11282d = this.f37239d0;
            if (c11282d != null) {
                TextureView textureViewM43184s = c11282d.m43184s(this.f37229a);
                if (textureViewM43184s == null) {
                    return;
                }
                this.f37239d0.m43146a1(textureViewM43184s, 2, uid);
                relativeLayout.addView(textureViewM43184s);
            }
            C11335n1 c11335n1 = this.f37242e0;
            if (c11335n1 != null) {
                if (screenShare == f37144b2) {
                    sb2 = new StringBuilder();
                    sb2.append(uid);
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(C11350s1.m43549F(uid));
                }
                sb2.append("");
                c11335n1.m43512k(sb2.toString(), true, relativeLayout);
            }
            UserStatusData userStatusData = new UserStatusData(uid, relativeLayout);
            m42227va(uid + "", "1");
            C11350s1.m43545A().m43611t0(userStatusData);
            C11350s1.m43545A().m43597l0();
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "------setupRemoteScreenView------------");
            if (uid != C11350s1.m43545A().f38514j) {
                Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
                while (it.hasNext()) {
                    it.next().mo33187O3();
                }
                return;
            }
            Iterator<InterfaceC10943b5> it2 = this.f37232b.iterator();
            while (it2.hasNext()) {
                it2.next().mo33182B2();
            }
            if (f37127K1) {
                m42014X9();
            }
            if (m42186r5()) {
                return;
            }
            int iM42143m6 = m42143m6(true);
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "onStartScreenShareSuccess: enforce screen audio off, code=" + iM42143m6);
            if (iM42143m6 == 0) {
                m41940O8(false);
                InterfaceC41931a interfaceC41931a = this.f37216T0;
                if (interfaceC41931a != null) {
                    interfaceC41931a.onChange();
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f37123I1, e11);
        }
    }

    /* renamed from: X9 */
    public void m42014X9() {
        this.f37220V0.sendEmptyMessage(f37131O1);
        this.f37220V0.removeMessages(f37134R1);
        if (m42204t5()) {
            this.f37220V0.sendEmptyMessage(f37134R1);
        }
    }

    /* renamed from: Y1 */
    public void m42015Y1() {
        try {
            if (this.f37249g1) {
                return;
            }
            TelephonyManager telephonyManager = (TelephonyManager) this.f37229a.getSystemService("phone");
            this.f37219V = telephonyManager;
            if (Build.VERSION.SDK_INT >= 31) {
                this.f37252h1 = new C10936a5(this, null);
                this.f37219V.registerTelephonyCallback(this.f37229a.getMainExecutor(), this.f37252h1);
            } else {
                telephonyManager.listen(this.f37255i1, 32);
            }
            this.f37249g1 = true;
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "addPhoneStatusListener");
        } catch (Exception e11) {
            this.f37249g1 = false;
            C6335d.m22919d().m23008u().mo22907e(f37123I1, "addPhoneStatusListener e = " + e11);
        }
    }

    /* renamed from: Y2 */
    public void m42016Y2() {
        MeetRecordData meetRecordData = this.f37227Z;
        if (meetRecordData == null || meetRecordData.mRecordData == null) {
            return;
        }
        C32589a c32589aM132490f = C32589a.m132490f();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM41976T4 = m41976T4();
        MeetRecordData meetRecordData2 = this.f37227Z;
        String str = meetRecordData2.idStr;
        RecordData recordData = meetRecordData2.mRecordData;
        c32589aM132490f.m132499e(puid, strM41976T4, str, recordData.resourceId, recordData.sid).observeForever(new C10944c());
    }

    /* renamed from: Y3 */
    public int m42017Y3() {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            return 0;
        }
        return meetingBean.f38093id;
    }

    /* renamed from: Y5 */
    public int m42019Y5(boolean mute) {
        C11282d c11282d = this.f37239d0;
        int iM43153e0 = c11282d != null ? c11282d.m43153e0(mute) : -1;
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            iM43153e0 = c11335n1.m43476C(mute);
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, iM43153e0 + " = muteAllRemoteAudioStreams = " + mute);
        return iM43153e0;
    }

    /* renamed from: Y7 */
    public void m42021Y7() {
        if (this.f37209Q != null) {
            m42030Z7(m42096h3() + "", this.f37209Q.getGroupid() + "");
        }
    }

    /* renamed from: Y8 */
    public void m42022Y8(int uid, TextureView ssV, int renderMode) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43146a1(ssV, renderMode, uid);
        }
    }

    /* renamed from: Y9 */
    public final void m42023Y9() {
        this.f37169A.post(new RunnableC11008m1());
    }

    /* renamed from: Z3 */
    public LessonGroup m42026Z3(long groupId) {
        ArrayList<LessonGroup> groups;
        LessonGroupData lessonGroupData = this.f37205O;
        if (lessonGroupData == null || (groups = lessonGroupData.getGroups()) == null || groups.isEmpty()) {
            return null;
        }
        Iterator<LessonGroup> it = groups.iterator();
        while (it.hasNext()) {
            LessonGroup next = it.next();
            if (next.getGroupId() == groupId) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: Z6 */
    public int m42029Z6(boolean mute) {
        C11282d c11282d = this.f37239d0;
        int iM43155f0 = c11282d != null ? c11282d.m43155f0(mute) : -1;
        C11335n1 c11335n1 = this.f37242e0;
        return c11335n1 != null ? c11335n1.m43477D(mute) : iM43155f0;
    }

    /* renamed from: Z7 */
    public void m42030Z7(String activityId, String groupId) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43198y0(activityId, groupId);
        }
        if (this.f37242e0 != null && m41872G4() == f37142Z1) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("activityId", activityId);
                jSONObject2.put("groupId", groupId);
                jSONObject.put(C41201c.f149573C, jSONObject2);
                if (C11312j1.m43298M(this.f37229a).f38298s) {
                    C6335d.m22919d().mo22909i(f37123I1, "sendHelpMsg: 分组讨论模式，使用sendCustomMessageEx发送help消息");
                    this.f37242e0.m43493T(jSONObject.toString(), new C11079y0());
                } else {
                    C6335d.m22919d().mo22909i(f37123I1, "sendHelpMsg: 主频道模式，使用sendCustomMessage发送help消息");
                    this.f37242e0.m43489P(jSONObject.toString());
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        HelpMessage helpMessageM41943P3 = m41943P3(groupId);
        if (helpMessageM41943P3 == null) {
            this.f37235c.add(new HelpMessage(activityId, groupId, AccountManager.m97946E().m97969F().getPuid()));
        } else {
            helpMessageM41943P3.setPuid(helpMessageM41943P3.getPuid().concat("," + AccountManager.m97946E().m97969F().getPuid()));
        }
        Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
        while (it.hasNext()) {
            it.next().mo33200k5();
        }
        this.f37220V0.removeMessages(f37135S1);
        this.f37220V0.sendEmptyMessageDelayed(f37135S1, 15000L);
    }

    /* renamed from: Z8 */
    public void m42031Z8(boolean isHandupScreenShare) {
        if (isHandupScreenShare) {
            m41955Q7(true, false, System.currentTimeMillis());
            return;
        }
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            customerDialog.m24858C(activityM30980n.getString(C8207R.string.course_online_apply_screen_share_tip));
            customerDialog.m24862G(C25727R.string.cancel, null);
            customerDialog.m24867L(C8207R.string.course_online_apply_screen_share, new DialogInterfaceOnClickListenerC11017n4());
            customerDialog.show();
        }
    }

    /* renamed from: a3 */
    public void m42034a3() {
        MeetRecordData meetRecordData = this.f37221W;
        if (meetRecordData == null || meetRecordData.mRecordData == null) {
            return;
        }
        C32589a c32589aM132490f = C32589a.m132490f();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM41976T4 = m41976T4();
        MeetRecordData meetRecordData2 = this.f37221W;
        String str = meetRecordData2.idStr;
        RecordData recordData = meetRecordData2.mRecordData;
        c32589aM132490f.m132499e(puid, strM41976T4, str, recordData.resourceId, recordData.sid).observeForever(new C10951d());
    }

    /* renamed from: a4 */
    public LessonGroup m42035a4(String groupId) {
        ArrayList<LessonGroup> groups;
        LessonGroupData lessonGroupData = this.f37205O;
        if (lessonGroupData == null || (groups = lessonGroupData.getGroups()) == null || groups.isEmpty()) {
            return null;
        }
        Iterator<LessonGroup> it = groups.iterator();
        while (it.hasNext()) {
            LessonGroup next = it.next();
            if (TextUtils.equals(groupId, next.getGroupId() + "")) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: a7 */
    public int m42038a7(boolean mute) {
        int iM43157g0;
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            iM43157g0 = c11282d.m43157g0(mute);
            if (this.f37294v1) {
                this.f37239d0.m43167l0(!mute);
                if (!mute) {
                    this.f37239d0.m43154e1(this.f37303y1);
                }
            }
        } else {
            iM43157g0 = -1;
        }
        if (this.f37242e0 == null) {
            return iM43157g0;
        }
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B == null) {
            userStatusDataM43568B = new UserStatusData();
            RelativeLayout relativeLayout = new RelativeLayout(this.f37229a);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            relativeLayout.setLayoutParams(layoutParams);
            userStatusDataM43568B.mUid = C11350s1.m43545A().f38513i;
            userStatusDataM43568B.mView = relativeLayout;
        } else if (userStatusDataM43568B.mView == null) {
            RelativeLayout relativeLayout2 = new RelativeLayout(this.f37229a);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(13);
            relativeLayout2.setLayoutParams(layoutParams2);
            userStatusDataM43568B.mView = relativeLayout2;
        }
        return this.f37242e0.m43478E(mute, userStatusDataM43568B.mView);
    }

    /* renamed from: a8 */
    public void m42039a8(int action, HelpMessage message) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43200z0(action, message);
        }
        if (this.f37242e0 == null || m41872G4() != f37142Z1 || message == null) {
            return;
        }
        String puid = message.getPuid();
        if (TextUtils.isEmpty(puid)) {
            return;
        }
        try {
            if (!puid.contains(",")) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("action", action + "");
                jSONObject2.put("activityId", message.getActivityId());
                jSONObject2.put("groupId", message.getGroupId());
                jSONObject2.put("helpPuid", puid);
                jSONObject.put(C41201c.f149574D, jSONObject2);
                if (f37159q2) {
                    C6335d.m22919d().mo22909i(f37123I1, "sendHelpOperateMsg: 分组讨论模式，使用sendCustomMessageEx发送回复消息，puid=" + puid);
                    this.f37242e0.m43493T(jSONObject.toString(), new C10932a1(puid));
                    return;
                }
                C6335d.m22919d().mo22909i(f37123I1, "sendHelpOperateMsg: 主频道模式，使用sendCustomMessage发送回复消息，puid=" + puid);
                this.f37242e0.m43489P(jSONObject.toString());
                return;
            }
            String[] strArrSplit = puid.split(",");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return;
            }
            int length = strArrSplit.length;
            int i11 = 0;
            while (i11 < length) {
                String str = strArrSplit[i11];
                JSONObject jSONObject3 = new JSONObject();
                String[] strArr = strArrSplit;
                JSONObject jSONObject4 = new JSONObject();
                int i12 = length;
                jSONObject4.put("action", action + "");
                jSONObject4.put("activityId", message.getActivityId());
                jSONObject4.put("groupId", message.getGroupId());
                jSONObject4.put("helpPuid", str);
                jSONObject3.put(C41201c.f149574D, jSONObject4);
                if (f37159q2) {
                    C6335d.m22919d().mo22909i(f37123I1, "sendHelpOperateMsg: 分组讨论模式，使用sendCustomMessageEx发送回复消息，puid=" + str);
                    this.f37242e0.m43493T(jSONObject3.toString(), new C11085z0(str));
                } else {
                    C6335d.m22919d().mo22909i(f37123I1, "sendHelpOperateMsg: 主频道模式，使用sendCustomMessage发送回复消息，puid=" + str);
                    this.f37242e0.m43489P(jSONObject3.toString());
                }
                i11++;
                strArrSplit = strArr;
                length = i12;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: aa */
    public void m42041aa() {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43160h1();
        }
    }

    /* renamed from: b2 */
    public void m42042b2(int state) {
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43506g(state);
        }
    }

    /* renamed from: b3 */
    public void m42043b3(FragmentActivity activity, boolean self) {
        MeetRecordData meetRecordData;
        RecordData recordData;
        CustomerDialog customerDialog = new CustomerDialog(activity);
        if (self || (meetRecordData = this.f37227Z) == null || (recordData = meetRecordData.mRecordData) == null || recordData.recordPuid == null) {
            customerDialog.m24858C(activity.getString(C8207R.string.course_online_endrecord_tip_self));
        } else {
            String strM41968S4 = m41732W3(activity).m41968S4(this.f37227Z.mRecordData.recordPuid);
            if (TextUtils.isEmpty(strM41968S4)) {
                strM41968S4 = this.f37227Z.mRecordData.recordPuid;
            }
            customerDialog.m24858C(String.format(activity.getString(C8207R.string.course_online_endrecord_tip), strM41968S4));
        }
        TextView textView = (TextView) customerDialog.findViewById(C8207R.id.tvTitle);
        if (textView != null) {
            textView.setGravity(8388627);
        }
        customerDialog.m24867L(C8207R.string.course_online_endrecord, new DialogInterfaceOnClickListenerC10970g(self));
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC10976h());
        customerDialog.show();
    }

    /* renamed from: b4 */
    public LiveData<LessonGroupData> m42044b4() {
        return this.f37207P;
    }

    /* renamed from: b7 */
    public void m42047b7(boolean mute, int result) {
        boolean z11 = this.f37257j0;
        if (z11 && mute && result >= 0) {
            this.f37257j0 = !z11;
            Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
            while (it.hasNext()) {
                it.next().mo33190S5();
            }
        }
    }

    /* renamed from: b8 */
    public void m42048b8(String msg, InterfaceC0113c callback) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43094A0(msg, new C11089z4(callback));
        }
    }

    /* renamed from: c3 */
    public void m42052c3(Context context, DialogInterface.OnClickListener clickListener) {
        if (context == null) {
            context = C8104e.m30969l().m30979m();
        }
        if (context == null) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.m24858C(context.getString(C8207R.string.dialog_confirm_end_share));
        customerDialog.m24867L(C8207R.string.ys_end, new DialogInterfaceOnClickListenerC10958e(clickListener));
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC10964f(clickListener));
        customerDialog.show();
    }

    /* renamed from: c4 */
    public final LessonGroupMember m42053c4(String puid) {
        ArrayList<LessonGroupMember> groupMembers;
        LessonGroupData lessonGroupData = this.f37205O;
        if (lessonGroupData == null || (groupMembers = lessonGroupData.getGroupMembers()) == null || groupMembers.isEmpty()) {
            return null;
        }
        Iterator<LessonGroupMember> it = groupMembers.iterator();
        while (it.hasNext()) {
            LessonGroupMember next = it.next();
            if (TextUtils.equals(next.getUid(), puid)) {
                return next;
            }
        }
        return null;
    }

    /* renamed from: c7 */
    public void m42056c7(boolean mute, int result) {
        boolean z11 = this.f37254i0;
        if (z11 && mute && result >= 0) {
            this.f37254i0 = !z11;
            for (InterfaceC10943b5 interfaceC10943b5 : this.f37232b) {
                interfaceC10943b5.mo33203p5();
                interfaceC10943b5.mo33183H7();
            }
        }
    }

    /* renamed from: c8 */
    public void m42057c8(int uid, String msg, InterfaceC0113c callback) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43116L0(uid, msg, new C11089z4(callback));
        }
    }

    /* renamed from: c9 */
    public void m42058c9(JSONObject joOperate) {
        this.f37220V0.post(new RunnableC11049t0(joOperate));
    }

    /* renamed from: ca */
    public void m42059ca(String pushUrl) {
        if (this.f37294v1) {
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "------stopLive-------");
            C11282d c11282d = this.f37239d0;
            if (c11282d != null) {
                c11282d.m43162i1(pushUrl);
            }
            m42113j2();
            m41991V2();
            m42122k2();
        }
    }

    /* renamed from: d2 */
    public void m42060d2() {
        this.f37290u0 = 0L;
        CountDownTimer countDownTimer = this.f37287t0;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f37287t0 = null;
        }
    }

    /* renamed from: d4 */
    public List<ContactPersonInfo> m42062d4() {
        if (this.f37180D1 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.f37180D1.values());
        Collections.sort(arrayList, new Comparator() { // from class: com.chaoxing.mobile.conferencesw.r
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return LessonOnlineManager.m41776m((ContactPersonInfo) obj, (ContactPersonInfo) obj2);
            }
        });
        return arrayList;
    }

    /* renamed from: d5 */
    public boolean m42063d5() {
        if (this.f37209Q == null) {
            return false;
        }
        String str = this.f37209Q.getGroupid() + "";
        List<HelpMessage> list = this.f37235c;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<HelpMessage> it = this.f37235c.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(str, it.next().getGroupId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d8 */
    public void m42065d8(String msg) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43098C0(msg);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43489P(msg);
        }
    }

    /* renamed from: d9 */
    public void m42066d9(JSONObject joOperate) {
        this.f37220V0.post(new RunnableC10983i0(joOperate));
    }

    /* renamed from: e2 */
    public boolean m42068e2(AudioSpeakModel speakModel) {
        C11335n1 c11335n1 = this.f37242e0;
        boolean zM43508h = c11335n1 != null ? c11335n1.m43508h(speakModel) : true;
        m41954Q6();
        return zM43508h;
    }

    /* renamed from: e3 */
    public void m42069e3() {
        m42078f3(-1L);
    }

    /* renamed from: e4 */
    public String m42070e4() {
        TokenInfo tokenInfo = this.f37209Q;
        return tokenInfo != null ? tokenInfo.getChannelId() : this.f37280r;
    }

    /* renamed from: e7 */
    public void m42073e7() {
        MeetRecordData meetRecordData = this.f37221W;
        if (meetRecordData == null || meetRecordData.mRecordData == null) {
            return;
        }
        C32589a c32589aM132490f = C32589a.m132490f();
        String strM41976T4 = m41976T4();
        MeetRecordData meetRecordData2 = this.f37221W;
        String str = meetRecordData2.idStr;
        RecordData recordData = meetRecordData2.mRecordData;
        c32589aM132490f.m132504n(strM41976T4, str, recordData.resourceId, recordData.sid).observeForever(new C11048t());
    }

    /* renamed from: e8 */
    public void m42074e8(String msg, ResultCallback callback) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43100D0(msg, callback);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43490Q(msg, new C10967f2(callback));
        }
    }

    /* renamed from: e9 */
    public final void m42075e9(int uid, JSONObject joOperate) {
        this.f37220V0.post(new RunnableC10984i1(joOperate));
    }

    /* renamed from: f4 */
    public int m42079f4() {
        return this.f37256j;
    }

    /* renamed from: f5 */
    public void m42080f5(String meet_uuid, String meet_classId, long activityId, long meet_activityId, int type, String theme) {
        m42089g5(meet_uuid, meet_classId, activityId, meet_activityId, type, theme, false, -1, -1L, -1);
    }

    /* renamed from: f7 */
    public void m42082f7(boolean start, View view, int uid) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43173o0(start, view, uid);
        }
    }

    /* renamed from: f9 */
    public final void m42084f9(String puid) {
        if (this.f37279q1) {
            return;
        }
        m41883H7();
        m41823A5();
        this.f37279q1 = true;
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            C11350s1.m43567x(activityM30980n.getString(C8207R.string.course_online_has_finished), puid, new C11030q(activityM30980n));
        } else {
            EventBus.getDefault().post(new C41393l(true));
        }
    }

    /* renamed from: fa */
    public void m42085fa() {
        this.f37220V0.removeMessages(f37131O1);
        this.f37220V0.removeMessages(f37134R1);
        this.f37220V0.post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f38949a.m42032Z9(1);
            }
        });
    }

    /* renamed from: g2 */
    public void m42086g2() {
        if (this.f37206O0) {
            return;
        }
        this.f37169A.reStartTimer();
    }

    /* renamed from: g3 */
    public int m42087g3() {
        MeetGroupInfo meetGroupInfo;
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null || (meetGroupInfo = meetingBean.groupInfo) == null) {
            return -1;
        }
        return meetGroupInfo.activityGroupType;
    }

    /* renamed from: g4 */
    public int m42088g4() {
        return this.f37259k;
    }

    /* renamed from: g5 */
    public void m42089g5(String meet_uuid, String meet_classId, long activityId, long meet_activityId, int type, String theme, boolean toGroupAction, int action, long groupid, int moveAction) {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean != null) {
            meetingBean.uuid = meet_uuid;
            MeetClass meetClass = meetingBean.meetClass;
            if (meetClass != null) {
                meetClass.classId = meet_classId;
            }
            MeetGroupInfo meetGroupInfo = meetingBean.groupInfo;
            if (meetGroupInfo != null) {
                meetGroupInfo.activityId = activityId;
                meetGroupInfo.meet_activityId = meet_activityId;
                meetGroupInfo.activityGroupType = type;
                meetGroupInfo.activityTitle = theme;
            } else {
                meetingBean.groupInfo = new MeetGroupInfo(activityId, theme, meet_activityId, type);
            }
        }
        m41913L5(toGroupAction, action, groupid, moveAction);
    }

    /* renamed from: g7 */
    public void m42091g7(boolean enable) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43176p0(enable);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43483J(enable);
        }
    }

    /* renamed from: h3 */
    public long m42096h3() {
        MeetGroupInfo meetGroupInfo;
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null || (meetGroupInfo = meetingBean.groupInfo) == null) {
            return 0L;
        }
        return meetGroupInfo.activityId;
    }

    /* renamed from: h4 */
    public MediatorLiveData<List<RaiseHandsPerson>> m42097h4() {
        return this.f37184F;
    }

    /* renamed from: h7 */
    public void m42100h7(ResultCallback<List<RtmChannelMember>> callback) {
        LessonGroupData lessonGroupData = this.f37205O;
        if (lessonGroupData == null) {
            if (callback != null) {
                callback.onFailure(null);
                return;
            }
            return;
        }
        ArrayList<LessonGroupMember> groupMembers = lessonGroupData.getGroupMembers();
        if (groupMembers == null || groupMembers.isEmpty()) {
            if (callback != null) {
                callback.onFailure(null);
                return;
            }
            return;
        }
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43179q0(callback);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43484K(callback);
        }
    }

    /* renamed from: h8 */
    public void m42101h8(String msg) {
        if (this.f37209Q != null) {
            m42065d8(msg);
        } else {
            m42083f8(msg);
        }
    }

    /* renamed from: h9 */
    public void m42102h9(long groupId) {
        if (groupId < 0) {
            return;
        }
        int iM42087g3 = m42087g3();
        LessonGroup lessonGroupM42026Z3 = m42026Z3(groupId);
        if (iM42087g3 == 2 || lessonGroupM42026Z3 == null || lessonGroupM42026Z3.getMoocGroupId() > -1) {
            m41926N2();
            Activity activityM30980n = C8104e.m30969l().m30980n();
            if (activityM30980n != null) {
                CustomerCountDownDialog customerCountDownDialog = new CustomerCountDownDialog(activityM30980n);
                this.f37267m1 = customerCountDownDialog;
                customerCountDownDialog.m24813B(activityM30980n.getString(C8207R.string.course_online_join_group_tip));
                this.f37267m1.m24825N(C8207R.string.course_online_join_immediate, new DialogInterfaceOnClickListenerC11010m3(), 3, 1);
                this.f37267m1.setOnDismissListener(new DialogInterfaceOnDismissListenerC11016n3(iM42087g3, groupId));
                this.f37267m1.show();
                return;
            }
            if (iM42087g3 == 0 || iM42087g3 == 1) {
                m42069e3();
            } else if (iM42087g3 == 2) {
                if (groupId > 0) {
                    m42069e3();
                } else {
                    m41947P7();
                }
            }
        }
    }

    /* renamed from: i3 */
    public C11282d m42105i3() {
        return this.f37239d0;
    }

    /* renamed from: i4 */
    public MediatorLiveData<List<RaiseHandsPerson>> m42106i4() {
        return this.f37190H;
    }

    /* renamed from: i5 */
    public boolean m42107i5() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean != null && meetingBean.bind == 1;
    }

    /* renamed from: i8 */
    public void m42110i8(int uid, String msg) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43114K0(uid, msg);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43491R(uid + "", msg);
        }
    }

    /* renamed from: i9 */
    public void m42111i9() {
        if (!C33328b.m135101a(this.f37229a)) {
            if (C8104e.m30969l().m30985s()) {
                return;
            }
            m41891I7();
            return;
        }
        UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
        boolean z11 = userStatusDataM43569G != null && C11350s1.m43559c0(userStatusDataM43569G.mUid);
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "showFloatWindow..." + z11);
        if (!z11) {
            m42206t7(true);
            m41875G7(true);
            m41941O9();
        } else if (TextUtils.equals("sideScreen", this.f37298x) || TextUtils.equals("mainScreen", this.f37298x)) {
            m42049b9();
        } else {
            m42040a9();
        }
    }

    /* renamed from: j2 */
    public void m42113j2() {
        Map<String, ContactPersonInfo> map = this.f37180D1;
        if (map == null) {
            return;
        }
        map.clear();
    }

    /* renamed from: j3 */
    public AttWebPage m42114j3() {
        MeetForward meetForward;
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null || (meetForward = meetingBean.forwardCon) == null || TextUtils.isEmpty(meetForward.resUrl)) {
            return null;
        }
        AttWebPage attWebPage = new AttWebPage();
        attWebPage.setShowContent(this.f37211R.forwardCon.showContent);
        attWebPage.setLogo(this.f37211R.forwardCon.resLogo);
        attWebPage.setUrl(this.f37211R.forwardCon.resUrl);
        attWebPage.setTitle(this.f37211R.forwardCon.resTitle);
        attWebPage.setContent(this.f37211R.forwardCon.resContent);
        SourceConfig sourceConfig = new SourceConfig();
        sourceConfig.setCataid(this.f37211R.forwardCon.cataid);
        attWebPage.setSourceConfig(sourceConfig);
        return attWebPage;
    }

    /* renamed from: j4 */
    public MediatorLiveData<List<RaiseHandsPerson>> m42115j4() {
        return this.f37187G;
    }

    /* renamed from: j5 */
    public boolean m42116j5() {
        if (this.f37239d0 != null) {
            return C22794t.m91462c();
        }
        if (this.f37242e0 != null) {
            return C22794t.m91462c();
        }
        return false;
    }

    /* renamed from: j7 */
    public final void m42118j7(int uid, JSONObject joOperate) {
        if (joOperate != null) {
            String strOptString = joOperate.optString("handPuid");
            String strOptString2 = joOperate.optString("handName");
            String strOptString3 = joOperate.optString(C14164z.f48667f);
            long jOptLong = joOperate.optLong("raiseHandsTime");
            int iOptInt = joOperate.optInt("action");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            RaiseHandsPerson raiseHandsPerson = new RaiseHandsPerson(strOptString, strOptString2, strOptString3, jOptLong);
            if (iOptInt == 1) {
                if (this.f37175C.contains(raiseHandsPerson)) {
                    return;
                }
                this.f37175C.add(raiseHandsPerson);
                f37163u2 = false;
                this.f37184F.postValue(this.f37175C);
                return;
            }
            if (iOptInt == 2 && this.f37175C.contains(raiseHandsPerson)) {
                this.f37175C.remove(raiseHandsPerson);
                this.f37184F.postValue(this.f37175C);
            }
        }
    }

    /* renamed from: j9 */
    public void m42120j9(UserStatusData statusData, int orientation) {
        if (!C33328b.m135101a(this.f37229a)) {
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "showFloatWindow4MiniumVideo...checkPermission");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "showFloatWindow4MiniumVideo = " + orientation);
        if (this.f37285s1) {
            m42215u7();
            return;
        }
        if (this.f37238d != null) {
            return;
        }
        if (this.f37293v0 == null) {
            FloatOnlineCourseMiniumVideoView floatOnlineCourseMiniumVideoView = new FloatOnlineCourseMiniumVideoView(this.f37229a);
            this.f37293v0 = floatOnlineCourseMiniumVideoView;
            floatOnlineCourseMiniumVideoView.setOnClickListener(new ViewOnClickListenerC10959e0());
            this.f37244f = (WindowManager) this.f37229a.getSystemService("window");
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.f37296w0 = layoutParams;
            layoutParams.type = 2038;
            if (Build.VERSION.SDK_INT < 26) {
                layoutParams.type = 2002;
            }
            layoutParams.format = 1;
            layoutParams.flags = 40;
            layoutParams.gravity = 51;
            if (this.f37299x0 < 0 && this.f37302y0 < 0) {
                this.f37299x0 = C35147f.m139471n(this.f37229a, m41863F3() + 15);
                this.f37302y0 = C35147f.m139472o(this.f37229a, 140, true);
            }
            WindowManager.LayoutParams layoutParams2 = this.f37296w0;
            layoutParams2.x = this.f37299x0;
            layoutParams2.y = this.f37302y0;
            layoutParams2.width = (int) C6514d.m23592a(this.f37229a, m41863F3());
            this.f37296w0.height = (int) C6514d.m23592a(this.f37229a, m41855E3());
            FloatOnlineCourseMiniumVideoView floatOnlineCourseMiniumVideoView2 = this.f37293v0;
            WindowManager.LayoutParams layoutParams3 = this.f37296w0;
            floatOnlineCourseMiniumVideoView2.m43633a(layoutParams3.width, layoutParams3.height);
            this.f37293v0.setWindowManagerParams(this.f37296w0);
            this.f37244f.addView(this.f37293v0, this.f37296w0);
        }
        this.f37293v0.setStatusData(statusData);
    }

    /* renamed from: ja */
    public void m42121ja(int uid, boolean mute) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43163j0(uid, mute);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43479F(uid, mute);
        }
    }

    /* renamed from: k3 */
    public Attachment m42123k3() {
        if (TextUtils.isEmpty(this.f37300x1)) {
            return null;
        }
        try {
            return C13449m.m51865z(this.f37300x1, new JSONObject(this.f37300x1).optString("liveIntroduce"));
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f37123I1, "getAttWebPageLive e = ", e11);
            return null;
        }
    }

    /* renamed from: k4 */
    public String m42124k4() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.meetNoteCid;
    }

    /* renamed from: k5 */
    public boolean m42125k5() {
        if (this.f37239d0 != null) {
            return C22794t.m91464e();
        }
        if (this.f37242e0 != null) {
            return C22794t.m91464e();
        }
        return false;
    }

    /* renamed from: k7 */
    public final void m42127k7(int uid, JSONObject joOperate) {
        if (joOperate != null) {
            String strOptString = joOperate.optString("puid");
            String strOptString2 = joOperate.optString("name");
            String strOptString3 = joOperate.optString(C14164z.f48667f);
            long jOptLong = joOperate.optLong("shareApplyTime");
            int iOptInt = joOperate.optInt("action");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            RaiseHandsPerson raiseHandsPerson = new RaiseHandsPerson(strOptString, strOptString2, strOptString3, jOptLong);
            if (iOptInt == 1) {
                if (this.f37181E.contains(raiseHandsPerson)) {
                    return;
                }
                this.f37181E.add(raiseHandsPerson);
                f37163u2 = false;
                this.f37190H.postValue(this.f37181E);
                return;
            }
            if (iOptInt == 2 && this.f37181E.contains(raiseHandsPerson)) {
                this.f37181E.remove(raiseHandsPerson);
                this.f37190H.postValue(this.f37181E);
            }
        }
    }

    /* renamed from: k9 */
    public final void m42129k9(Context context, boolean handup) {
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.m24858C(context.getString(C8207R.string.course_online_open_video_mute_allowed_tip));
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.course_online_apply_open_video, new DialogInterfaceOnClickListenerC11044s1());
        customerDialog.show();
    }

    /* renamed from: l3 */
    public AudioRoute m42132l3() {
        C11335n1 c11335n1 = this.f37242e0;
        return c11335n1 != null ? c11335n1.m43519r() : this.f37215T;
    }

    /* renamed from: l4 */
    public MeetRecordData m42133l4() {
        return this.f37221W;
    }

    /* renamed from: l5 */
    public boolean m42134l5() {
        return this.f37245f0;
    }

    /* renamed from: l7 */
    public final void m42136l7(int uid, JSONObject joOperate) {
        if (joOperate != null) {
            String strOptString = joOperate.optString("puid");
            String strOptString2 = joOperate.optString("name");
            String strOptString3 = joOperate.optString(C14164z.f48667f);
            long jOptLong = joOperate.optLong("videoApplyTime");
            int iOptInt = joOperate.optInt("action");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            RaiseHandsPerson raiseHandsPerson = new RaiseHandsPerson(strOptString, strOptString2, strOptString3, jOptLong);
            if (iOptInt == 1) {
                if (this.f37178D.contains(raiseHandsPerson)) {
                    return;
                }
                this.f37178D.add(raiseHandsPerson);
                f37163u2 = false;
                this.f37187G.postValue(this.f37178D);
                return;
            }
            if (iOptInt == 2 && this.f37178D.contains(raiseHandsPerson)) {
                this.f37178D.remove(raiseHandsPerson);
                this.f37187G.postValue(this.f37178D);
            }
        }
    }

    /* renamed from: l8 */
    public void m42137l8(int recordStatus) {
        m42145m8(recordStatus, this.f37198K0, null, null, null);
    }

    /* renamed from: la */
    public void m42139la() {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43170m1();
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43504e0();
        }
    }

    /* renamed from: m4 */
    public String m42141m4() {
        return this.f37182E0;
    }

    /* renamed from: m5 */
    public boolean m42142m5() {
        return (this.f37239d0 == null && this.f37242e0 == null) ? false : true;
    }

    /* renamed from: m6 */
    public int m42143m6(boolean mute) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            return c11282d.m43176p0(!mute);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            return c11335n1.m43483J(!mute);
        }
        return -1;
    }

    /* renamed from: m7 */
    public void m42144m7() {
        m42145m8(0, this.f37198K0, this.f37200L0, this.f37202M0, this.f37204N0);
        m42153n7(null, null);
    }

    /* renamed from: m8 */
    public void m42145m8(int recordStatus, String recordPuid, String recodingId, String sid, String resourceId) {
        int i11;
        String str;
        String str2;
        String str3;
        String str4;
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43118M0(recordStatus, recordPuid, recodingId, sid, resourceId);
            str4 = resourceId;
            str3 = sid;
            str2 = recodingId;
            str = recordPuid;
            i11 = recordStatus;
        } else {
            i11 = recordStatus;
            str = recordPuid;
            str2 = recodingId;
            str3 = sid;
            str4 = resourceId;
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43494U(i11, str, str2, str3, str4);
        }
    }

    /* renamed from: ma */
    public void m42147ma(boolean mute, int result) {
        UserStatusData userStatusDataM43568B;
        if (mute && (userStatusDataM43568B = C11350s1.m43545A().m43568B()) != null && userStatusDataM43568B.containStatus(4) && m42186r5() && result == 0) {
            if (m42143m6(true) == 0) {
                m41940O8(false);
                if (m41729V3().f37216T0 != null) {
                    m41729V3().f37216T0.onChange();
                }
                C6335d.m22919d().m23008u().mo22909i(f37123I1, "syncCloseScreenAudio success");
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "syncCloseScreenAudio muteScreenShareAudio failed,isScreenShareAudio:" + m42186r5());
        }
    }

    /* renamed from: n3 */
    public String m42149n3() {
        return this.f37280r;
    }

    /* renamed from: n4 */
    public long m42150n4() {
        MeetGroupInfo meetGroupInfo;
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null || (meetGroupInfo = meetingBean.groupInfo) == null) {
            return 0L;
        }
        return meetGroupInfo.meet_activityId;
    }

    /* renamed from: n6 */
    public void m42152n6(boolean myself, int uid) {
        this.f37220V0.post(new RunnableC10972g1(myself, uid));
    }

    /* renamed from: n7 */
    public void m42153n7(String operateUid, String operateUserName) {
        if (this.f37230a0 == 0) {
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (operateUid == null) {
            Context context = this.f37229a;
            C6518a.m23606k(context, context.getString(C8207R.string.course_online_endrecord_toast)).m23618n(17, 0, 0).m23623s();
        } else if (TextUtils.equals(this.f37198K0, operateUid) || !TextUtils.equals(this.f37198K0, puid) || TextUtils.equals(operateUid, puid)) {
            Context context2 = this.f37229a;
            C6518a.m23606k(context2, context2.getString(C8207R.string.course_online_endrecord_toast)).m23618n(17, 0, 0).m23623s();
        } else {
            if (TextUtils.isEmpty(operateUserName)) {
                operateUserName = m41968S4(operateUid);
            }
            Context context3 = this.f37229a;
            String string = context3.getString(C8207R.string.course_online_endrecord_operate_tip);
            if (!TextUtils.isEmpty(operateUserName)) {
                operateUid = operateUserName;
            }
            C6518a.m23606k(context3, String.format(string, operateUid)).m23618n(17, 0, 0).m23623s();
        }
        this.f37221W = null;
        this.f37227Z = null;
        this.f37230a0 = 0;
        this.f37202M0 = null;
        this.f37198K0 = null;
        this.f37200L0 = null;
        this.f37204N0 = null;
        this.f37236c0 = 0;
        this.f37220V0.removeMessages(f37130N1);
        Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
        while (it.hasNext()) {
            it.next().mo33212z7();
        }
    }

    /* renamed from: na */
    public void m42156na(String channel, int uid, String filePath) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43172n1(channel, uid, filePath);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43505f0(channel, uid, filePath);
        }
    }

    /* renamed from: o3 */
    public String m42158o3() {
        MeetClass meetClass;
        MeetingBean meetingBean = this.f37211R;
        return (meetingBean == null || (meetClass = meetingBean.meetClass) == null) ? "" : meetClass.chatId;
    }

    /* renamed from: o4 */
    public MeetingBean m42159o4() {
        return this.f37211R;
    }

    /* renamed from: p2 */
    public boolean m42166p2() {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43181r();
        }
        C11335n1 c11335n1 = this.f37242e0;
        boolean zM43508h = c11335n1 != null ? c11335n1.m43508h(AudioSpeakModel.PHONE) : true;
        m41954Q6();
        return zM43508h;
    }

    /* renamed from: p6 */
    public void m42170p6() {
        this.f37207P.postValue(this.f37205O);
    }

    /* renamed from: p8 */
    public final void m42172p8() {
        C26941k c26941k = new C26941k();
        c26941k.m108260G(C41201c.f149584c, C41201c.f149584c);
        m42083f8(c26941k.toString());
    }

    /* renamed from: p9 */
    public void m42173p9(Context activity, View view, DialogInterface.OnDismissListener listener) {
        LessonOnlineControlDialog lessonOnlineControlDialog = new LessonOnlineControlDialog(activity);
        lessonOnlineControlDialog.m43646g(1);
        Window window = lessonOnlineControlDialog.getWindow();
        window.setDimAmount(0.0f);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 51;
        attributes.x = (int) C6514d.m23592a(this.f37229a, 15.0f);
        attributes.y = m42256z3(view, window);
        window.setAttributes(attributes);
        lessonOnlineControlDialog.setCanceledOnTouchOutside(true);
        lessonOnlineControlDialog.setOnDismissListener(listener);
        lessonOnlineControlDialog.show();
    }

    /* renamed from: q2 */
    public void m42175q2() {
        MeetRecordData meetRecordData = this.f37221W;
        if (meetRecordData == null || meetRecordData.mRecordData == null) {
            return;
        }
        C32589a.m132490f().m132497c(C11350s1.m43545A().m43569G() != null ? C11350s1.m43545A().m43569G().mUid : 0, m41976T4(), this.f37221W.idStr, m42221v4(), m42212u4(), 1).observeForever(new C11054u());
    }

    /* renamed from: q3 */
    public String m42176q3() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.checkConUuid;
    }

    /* renamed from: q4 */
    public final String m42177q4(String puid) {
        try {
            ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(this.f37229a).m139873P(puid);
            if (contactPersonInfoM139873P == null) {
                contactPersonInfoM139873P = new ContactPersonInfo();
                contactPersonInfoM139873P.setPuid(puid);
            }
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObjectM42185r4 = m42185r4(contactPersonInfoM139873P);
            if (jSONObjectM42185r4 != null) {
                jSONArray.put(jSONObjectM42185r4);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("memberInfo", jSONArray);
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: q6 */
    public final void m42178q6(List<String> list, List<String> channels, long current) {
        if (list == null || list.isEmpty() || this.f37229a == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(",");
        }
        String string = sb2.toString();
        C6335d.m22919d().m23008u().mo22905d(f37123I1, "notifyRongkeUser cids->" + string);
        C32813c.m133417g(this.f37229a, string, String.valueOf(m42096h3()), new C11031q0(current, channels));
    }

    /* renamed from: q8 */
    public void m42180q8(int uid) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43122O0(uid);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43496W(uid);
        }
    }

    /* renamed from: qa */
    public final void m42182qa() {
        ((InterfaceC38124a) C32535s.m132429a().m135176k(new C11082y3()).m135168c(C40267b.f146614d).m160426g(InterfaceC38124a.class)).m156933e(C21883s.m86791N2(this.f37229a, m42184r3())).observeForever(new C11076x3());
    }

    /* renamed from: r2 */
    public final void m42183r2() {
        if (this.f37275p0 != null) {
            return;
        }
        Timer timer = new Timer();
        this.f37275p0 = timer;
        this.f37278q0 = 0L;
        timer.schedule(new C11005l4(), 1000L, 1000L);
    }

    /* renamed from: r3 */
    public String m42184r3() {
        MeetClass meetClass;
        MeetingBean meetingBean = this.f37211R;
        return (meetingBean == null || (meetClass = meetingBean.meetClass) == null) ? "" : meetClass.classId;
    }

    /* renamed from: r4 */
    public final JSONObject m42185r4(ContactPersonInfo person) {
        if (person == null || C26117w.m106865q(person.getPuid())) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", person.getPuid());
            jSONObject.put(C13436b.f46171h, person.getUname());
            jSONObject.put("name", person.getName());
            jSONObject.put("email", person.getEmail());
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: r6 */
    public void m42187r6(ContactPersonInfo info) {
        Map<String, ContactPersonInfo> map = this.f37180D1;
        if (map == null || info == null) {
            return;
        }
        map.put(info.getPuid(), info);
    }

    /* renamed from: r7 */
    public void m42188r7() {
        Timer timer = this.f37275p0;
        if (timer != null) {
            timer.cancel();
            this.f37275p0 = null;
        }
        this.f37278q0 = 0L;
    }

    /* renamed from: r8 */
    public final void m42189r8(ResultCallback callback) {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43124P0(m42096h3() + "", callback);
            return;
        }
        if (this.f37242e0 != null) {
            C6335d.m22919d().mo22909i(f37123I1, "rongke---sendStopGroupActivityMsg...");
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("action", 0);
                jSONObject2.put("activityId", m42096h3());
                jSONObject.put(C41201c.f149607z, jSONObject2);
                this.f37242e0.m43497X(m42096h3() + "", new C11067w0());
                this.f37242e0.m43490Q(jSONObject.toString(), new C11073x0(callback));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: r9 */
    public void m42190r9(Context activity, View view, DialogInterface.OnDismissListener listener) {
        LessonOnlineControlDialog lessonOnlineControlDialog = new LessonOnlineControlDialog(activity);
        lessonOnlineControlDialog.m43646g(2);
        Window window = lessonOnlineControlDialog.getWindow();
        window.setDimAmount(0.0f);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 53;
        attributes.x = (int) C6514d.m23592a(this.f37229a, 15.0f);
        attributes.y = m42256z3(view, window);
        window.setAttributes(attributes);
        lessonOnlineControlDialog.setCanceledOnTouchOutside(true);
        lessonOnlineControlDialog.setOnDismissListener(listener);
        lessonOnlineControlDialog.show();
    }

    /* renamed from: ra */
    public final void m42191ra() {
        if (this.f37213S) {
            return;
        }
        this.f37220V0.removeMessages(f37132P1);
        this.f37213S = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f37217U.isEmpty()) {
            this.f37213S = false;
            if (this.f37205O != null) {
                this.f37220V0.removeMessages(f37132P1);
                this.f37220V0.sendEmptyMessageDelayed(f37132P1, 5000L);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (this.f37217U.size() > 0) {
            arrayList.add(this.f37217U.remove(0));
            if (arrayList.size() == 32) {
                break;
            }
        }
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43105G(arrayList, new C11025p0(jCurrentTimeMillis));
        } else if (this.f37242e0 != null) {
            m42178q6(arrayList, this.f37217U, jCurrentTimeMillis);
        }
    }

    /* renamed from: s3 */
    public String m42193s3() {
        MeetClass meetClass;
        MeetingBean meetingBean = this.f37211R;
        return (meetingBean == null || (meetClass = meetingBean.meetClass) == null) ? "" : meetClass.className;
    }

    /* renamed from: s4 */
    public void m42194s4() {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43111J();
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43518q();
        }
    }

    /* renamed from: s5 */
    public boolean m42195s5() {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            return false;
        }
        return TextUtils.equals(meetingBean.showQrcode, "1");
    }

    /* renamed from: s8 */
    public void m42198s8() {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43112J0(C41201c.f149586e);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43489P(C41201c.f149586e);
            this.f37242e0.m43499Z(C41201c.f149586e, new C11072x());
        }
        C6335d.m22919d().mo22909i(f37123I1, "send teacherIsCome");
    }

    /* renamed from: sa */
    public void m42200sa(String action, String activityId, long groupId, long targetGroupId, String puid) {
        LessonGroupMember lessonGroupMemberM42053c4;
        if (this.f37205O == null || !TextUtils.equals(action, "1") || (lessonGroupMemberM42053c4 = m42053c4(puid)) == null) {
            return;
        }
        LessonGroup lessonGroupM42026Z3 = m42026Z3(groupId);
        LessonGroup lessonGroupM42026Z32 = m42026Z3(targetGroupId);
        if (lessonGroupM42026Z32 != null) {
            lessonGroupMemberM42053c4.setGroupId(targetGroupId);
            lessonGroupMemberM42053c4.setTaskGroupName(lessonGroupM42026Z32.getGroupName());
            lessonGroupM42026Z32.setStuNum(lessonGroupM42026Z32.getStuNum() + 1);
        }
        if (lessonGroupM42026Z3 == null || lessonGroupM42026Z3.getStuNum() <= 1) {
            return;
        }
        lessonGroupM42026Z3.setStuNum(lessonGroupM42026Z3.getStuNum() - 1);
    }

    /* renamed from: t3 */
    public int m42202t3() {
        MeetClass meetClass;
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null || (meetClass = meetingBean.meetClass) == null) {
            return 0;
        }
        return meetClass.clazzMemberRole;
    }

    /* renamed from: t5 */
    public boolean m42204t5() {
        MeetAuth meetAuth;
        MeetingBean meetingBean = this.f37211R;
        return (meetingBean == null || (meetAuth = meetingBean.meetAuth) == null || meetAuth.violationCheck != 1) ? false : true;
    }

    /* renamed from: t6 */
    public void m42205t6(AudioRoute routing) {
        if (routing == AudioRoute.AUDIO_ROUTE_HEADSET) {
            Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
            while (it.hasNext()) {
                it.next().mo33207u2();
            }
            return;
        }
        if (routing == AudioRoute.AUDIO_ROUTE_EARPIECE) {
            Iterator<InterfaceC10943b5> it2 = this.f37232b.iterator();
            while (it2.hasNext()) {
                it2.next().mo33208u4();
            }
            return;
        }
        if (routing == AudioRoute.AUDIO_ROUTE_SPEAKERPHONE) {
            Iterator<InterfaceC10943b5> it3 = this.f37232b.iterator();
            while (it3.hasNext()) {
                it3.next().mo33194X8();
            }
            return;
        }
        if (routing != AudioRoute.AUDIO_ROUTE_BLUETOOTH) {
            C6335d.m22919d().m23008u().mo22907e(f37123I1, "onAudioRouteChangedListener- error ==" + routing);
            return;
        }
        if (m42125k5()) {
            Iterator<InterfaceC10943b5> it4 = this.f37232b.iterator();
            while (it4.hasNext()) {
                it4.next().mo33207u2();
            }
        } else {
            Iterator<InterfaceC10943b5> it5 = this.f37232b.iterator();
            while (it5.hasNext()) {
                it5.next().mo33199d7();
            }
        }
    }

    /* renamed from: t7 */
    public void m42206t7(boolean isDirectClose) {
        FloatOnlineCourseView floatOnlineCourseView;
        UserStatusData userStatusDataM43569G;
        if ((isDirectClose || (userStatusDataM43569G = C11350s1.m43545A().m43569G()) == null || !C11350s1.m43559c0(userStatusDataM43569G.mUid)) && (floatOnlineCourseView = this.f37238d) != null) {
            WindowManager.LayoutParams layoutParams = this.f37247g;
            if (layoutParams != null) {
                this.f37256j = layoutParams.x;
                this.f37259k = layoutParams.y;
            } else {
                this.f37256j = -1;
                this.f37259k = -1;
            }
            try {
                this.f37244f.removeViewImmediate(floatOnlineCourseView);
                this.f37238d = null;
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(f37123I1, " failed to remove float view " + e11);
            }
        }
    }

    /* renamed from: t8 */
    public final void m42207t8(ResultCallback resultCallback) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("puid", AccountManager.m97946E().m97969F().getPuid());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C41201c.f149571A, jSONObject);
            m42074e8(jSONObject2.toString(), resultCallback);
        } catch (JSONException unused) {
        }
    }

    /* renamed from: u3 */
    public int m42211u3() {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            return 500;
        }
        return meetingBean.compareChosenMemLimit;
    }

    /* renamed from: u4 */
    public String m42212u4() {
        StringBuilder sb2 = new StringBuilder();
        for (UserStatusData userStatusData : C11350s1.m43545A().m43573L()) {
            if (userStatusData != null && !userStatusData.containStatus(2)) {
                sb2.append(userStatusData.mUid + "");
                sb2.append(",");
            }
        }
        return sb2.length() > 1 ? sb2.substring(0, sb2.length() - 1) : sb2.toString();
    }

    /* renamed from: u7 */
    public void m42215u7() {
        FloatOnlineCourseMiniumVideoView floatOnlineCourseMiniumVideoView = this.f37293v0;
        if (floatOnlineCourseMiniumVideoView != null) {
            floatOnlineCourseMiniumVideoView.setStatusData(null);
            WindowManager.LayoutParams layoutParams = this.f37296w0;
            if (layoutParams != null) {
                this.f37299x0 = layoutParams.x;
                this.f37302y0 = layoutParams.y;
            } else {
                this.f37299x0 = -1;
                this.f37302y0 = -1;
            }
            try {
                this.f37244f.removeViewImmediate(this.f37293v0);
                this.f37293v0 = null;
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(f37123I1, "removeFloatView4Video", e11);
            }
        }
    }

    /* renamed from: ua */
    public final void m42218ua() {
        ArrayList<TokenInfo> tokenInfos;
        LessonGroupData lessonGroupData = this.f37205O;
        if (lessonGroupData == null || (tokenInfos = lessonGroupData.getTokenInfos()) == null || tokenInfos.isEmpty()) {
            return;
        }
        for (TokenInfo tokenInfo : tokenInfos) {
            if (!this.f37217U.contains(tokenInfo.getChannelId())) {
                this.f37217U.add(tokenInfo.getChannelId());
            }
        }
        if (this.f37217U.isEmpty()) {
            return;
        }
        m42191ra();
    }

    /* renamed from: v2 */
    public void m42219v2(int type) {
        m42228w2(type, C11350s1.m43545A().f38513i + "");
    }

    /* renamed from: v3 */
    public int m42220v3() {
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            return 500;
        }
        return meetingBean.compareMemLimit;
    }

    /* renamed from: v4 */
    public String m42221v4() {
        StringBuilder sb2 = new StringBuilder();
        for (UserStatusData userStatusData : C11350s1.m43545A().m43573L()) {
            if (userStatusData != null && !userStatusData.containStatus(1)) {
                sb2.append(userStatusData.mUid + "");
                sb2.append(",");
            }
        }
        return sb2.length() > 1 ? sb2.substring(0, sb2.length() - 1) : sb2.toString();
    }

    /* renamed from: v5 */
    public void m42222v5() {
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 == null) {
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "joinRoomSingle rongkeSdkManager null");
        } else {
            c11335n1.m43523v();
        }
    }

    /* renamed from: v6 */
    public final void m42223v6() {
        if (this.f37205O == null || this.f37209Q != null) {
            return;
        }
        int iM42087g3 = m42087g3();
        long jM41871G3 = m41871G3();
        if (iM42087g3 == 0) {
            if (jM41871G3 == 0 && this.f37205O.getGroups() != null && this.f37205O.getGroups().size() > 0 && this.f37205O.getGroups().get(0) != null) {
                jM41871G3 = this.f37205O.getGroups().get(0).getGroupId();
            }
            m41961R5(jM41871G3, 1);
            m41957Q9(0, 0L, 0);
            return;
        }
        if (iM42087g3 != 1) {
            if (iM42087g3 == 2) {
                m42102h9(0L);
            }
        } else {
            if (this.f37205O.getGroups() != null && this.f37205O.getGroups().size() > 0 && this.f37205O.getGroups().get(0) != null) {
                jM41871G3 = this.f37205O.getGroups().get(0).getGroupId();
            }
            m41961R5(jM41871G3, 1);
            m41957Q9(0, 0L, 0);
        }
    }

    /* renamed from: v7 */
    public final void m42224v7(String groupid) {
        List<HelpMessage> list = this.f37235c;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f37235c.size(); i11++) {
            if (TextUtils.equals(groupid, this.f37235c.get(i11).getGroupId())) {
                this.f37235c.remove(i11);
                return;
            }
        }
    }

    /* renamed from: v8 */
    public void m42225v8(int activityGroupType) {
        MeetGroupInfo meetGroupInfo;
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null || (meetGroupInfo = meetingBean.groupInfo) == null) {
            return;
        }
        meetGroupInfo.activityGroupType = activityGroupType;
    }

    /* renamed from: va */
    public final void m42227va(String viewMaxUid, String viewMaxState) {
        MeetRecordData meetRecordData = this.f37221W;
        if (meetRecordData == null || meetRecordData.mRecordData == null || this.f37209Q != null) {
            return;
        }
        C32589a c32589aM132490f = C32589a.m132490f();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM41976T4 = m41976T4();
        MeetRecordData meetRecordData2 = this.f37221W;
        String str = meetRecordData2.idStr;
        RecordData recordData = meetRecordData2.mRecordData;
        c32589aM132490f.m132509t(puid, strM41976T4, str, recordData.resourceId, recordData.sid, viewMaxUid, viewMaxState, m42221v4(), m42212u4(), 1).observeForever(new C11065v4());
    }

    /* renamed from: w3 */
    public String m42229w3() {
        MeetClass meetClass;
        MeetingBean meetingBean = this.f37211R;
        return (meetingBean == null || (meetClass = meetingBean.meetClass) == null) ? "" : meetClass.courseId;
    }

    /* renamed from: w4 */
    public MeetRecordData m42230w4() {
        return this.f37227Z;
    }

    /* renamed from: w5 */
    public void m42231w5() {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43133U(this.f37280r);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43524w(this.f37280r, this.f37271o);
        }
    }

    /* renamed from: w6 */
    public final void m42232w6() {
        TokenInfo tokenInfo;
        if (this.f37205O == null || (tokenInfo = this.f37209Q) == null) {
            return;
        }
        m41961R5(tokenInfo.getGroupid(), -1);
        m42109i7();
    }

    /* renamed from: w7 */
    public final void m42233w7() {
        PopupWindow popupWindow = this.f37186F1;
        if (popupWindow != null) {
            try {
                popupWindow.dismiss();
                this.f37186F1 = null;
                C6335d.m22919d().m23008u().mo22905d(f37123I1, "NetStatus removeNetErrView suc");
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22906d(f37123I1, "NetStatus removeNetErrView ..", e11);
            }
        }
    }

    /* renamed from: w8 */
    public long m42234w8() {
        MeetGroupInfo meetGroupInfo;
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null || (meetGroupInfo = meetingBean.groupInfo) == null) {
            return 0L;
        }
        return meetGroupInfo.activityId;
    }

    /* renamed from: wa */
    public final void m42236wa(String msg, String sid) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(msg).optJSONObject("userDevStatus");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            jSONObjectOptJSONObject.optInt("videoStatus");
            int iOptInt = jSONObjectOptJSONObject.optInt("audioStatus");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(C41201c.f149575E);
            int iOptInt2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("op", 0) : 0;
            int iM106650u = C26103i.m106650u(sid, -1);
            if (iM106650u < 0) {
                return;
            }
            UserStatusData userStatusDataM43586e = C11350s1.m43545A().m43586e(iM106650u, false);
            C6335d.m22919d().m23008u().mo22909i(f37123I1, m42149n3() + " =updateStatus userId= " + iM106650u);
            if (userStatusDataM43586e != null) {
                if (iOptInt == 1) {
                    userStatusDataM43586e.removeStatus(2);
                } else {
                    userStatusDataM43586e.appendStatus(2);
                }
                if (iOptInt2 == 1) {
                    userStatusDataM43586e.appendStatus(8);
                } else {
                    userStatusDataM43586e.removeStatus(8);
                }
            }
            C11350s1.m43545A().m43598m0(1000L);
        } catch (JSONException e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22908e(f37123I1, "updateStatus e = ", e11);
        }
    }

    /* renamed from: x2 */
    public void m42237x2(int type, String puid, InterfaceC3188a<Boolean> callback) {
        f37159q2 = false;
        this.f37182E0 = UUID.randomUUID().toString();
        if (type == f37142Z1) {
            C11335n1 c11335n1 = new C11335n1(this.f37229a);
            this.f37242e0 = c11335n1;
            c11335n1.m43500a0(this.f37243e1);
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "[课堂初始化] createRtmInstance SDK_RONGKE init: channel=" + this.f37280r + ", rongke_token=" + this.f37277q + ", audioStatus=" + this.f37289u + ", videoStatus=" + this.f37292v + ", screenStatus=" + this.f37295w + ", rongke_wait_token=" + this.f37271o + ", bType=0");
            this.f37242e0.m43520s(this.f37280r, m42202t3(), this.f37277q, this.f37289u, this.f37292v, this.f37295w, this.f37220V0, this.f37271o, 0);
            this.f37242e0.m43521t();
        } else {
            C11282d c11282d = new C11282d(this.f37229a, this.f37220V0);
            this.f37239d0 = c11282d;
            c11282d.m43134U0(this.f37243e1);
            this.f37239d0.m43117M(this.f37262l, this.f37280r, m42202t3(), this.f37265m, this.f37268n, this.f37274p, this.f37289u, this.f37292v, this.f37295w, m41967S3(), this.f37298x, this.f37301y);
            this.f37239d0.m43189u(this.f37229a, puid, callback);
        }
        C8104e.m30969l().m30971d(this.f37291u1);
    }

    /* renamed from: x3 */
    public String m42238x3() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.createrName;
    }

    /* renamed from: x4 */
    public String m42239x4() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.qrcode;
    }

    /* renamed from: x5 */
    public void m42240x5() {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43135V(this.f37280r);
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43525x(this.f37280r, this.f37271o);
        }
    }

    /* renamed from: x7 */
    public void m42242x7(InterfaceC10943b5 onlineListener) {
        this.f37232b.remove(onlineListener);
    }

    /* renamed from: x8 */
    public void m42243x8(int uid) {
        IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo;
        ArrayList arrayList = new ArrayList(C11350s1.m43545A().m43573L());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            UserStatusData userStatusData = (UserStatusData) arrayList.get(i11);
            if (userStatusData != null && (audioVolumeInfo = userStatusData.getAudioVolumeInfo()) != null && uid == audioVolumeInfo.uid) {
                IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo2 = new IRtcEngineEventHandler.AudioVolumeInfo();
                audioVolumeInfo2.volume = 0;
                audioVolumeInfo2.uid = audioVolumeInfo.uid;
                audioVolumeInfo2.vad = audioVolumeInfo.vad;
                audioVolumeInfo2.voicePitch = audioVolumeInfo.voicePitch;
                userStatusData.setAudioVolumeInfo(audioVolumeInfo2);
            }
        }
    }

    /* renamed from: xa */
    public final void m42245xa(final int puid, JSONObject joOperate) {
        try {
            final String strOptString = joOperate.optString("name");
            C6335d.m22919d().m23008u().mo22909i(f37123I1, puid + " = updateUserInfo = " + strOptString);
            m42254ya(strOptString, C11350s1.m43545A().m43570I(puid));
            m42254ya(strOptString, C11350s1.m43545A().m43572K(puid));
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.conferencesw.c0
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return Boolean.valueOf(C35189c.m139842N(this.f38110a.f37229a).m139871N0(puid, strOptString));
                }
            }).mo31205b(new C10990j1(joOperate));
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f37123I1, joOperate + " = updateUserInfo = ", e11);
        }
    }

    /* renamed from: y2 */
    public TextureView m42246y2() {
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            return c11282d.m43184s(this.f37229a);
        }
        return null;
    }

    /* renamed from: y3 */
    public AudioSpeakModel m42247y3() {
        AudioSpeakModel audioSpeakModel = AudioSpeakModel.SPEAKER;
        C11335n1 c11335n1 = this.f37242e0;
        return c11335n1 != null ? c11335n1.m43517p() : audioSpeakModel;
    }

    /* renamed from: y4 */
    public String m42248y4() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.qrcode_url;
    }

    /* renamed from: y5 */
    public void m42249y5(int uid) {
        m42110i8(uid, "kickPeer");
    }

    /* renamed from: y8 */
    public final void m42252y8(AudioRoute routing) {
        this.f37215T = routing;
    }

    /* renamed from: ya */
    public final void m42254ya(String name, UserStatusData userStatusData) {
        if (userStatusData == null || userStatusData.getLessonMember() == null) {
            return;
        }
        LessonMember lessonMember = userStatusData.getLessonMember();
        lessonMember.setName(name);
        lessonMember.setUsername(name);
        userStatusData.setLessonMember(lessonMember);
    }

    /* renamed from: z4 */
    public String m42257z4() {
        MeetingBean meetingBean = this.f37211R;
        return meetingBean == null ? "" : meetingBean.realCourseId;
    }

    /* renamed from: z5 */
    public final void m42258z5(int uid, int kickType, String tip, int tipType) {
        int i11 = C11350s1.f38502r;
        int i12 = uid > i11 ? uid - i11 : uid;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("kickType", kickType);
            jSONObject.put("memberPuid", uid);
            jSONObject.put("tipType", tipType);
            jSONObject.put("tip", tip);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("kickMember", jSONObject);
            m42110i8(i12, jSONObject2.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: z6 */
    public void m42259z6(String puid) {
        Map<String, ContactPersonInfo> map = this.f37180D1;
        if (map == null) {
            return;
        }
        map.remove(puid);
    }

    public LessonOnlineManager(Context mContext) {
        this.f37229a = mContext;
        this.f37172B = (AudioManager) mContext.getSystemService("audio");
        if (f37154l2 == null) {
            f37154l2 = ((PowerManager) mContext.getSystemService("power")).newWakeLock(32, "chaoxing:ketang");
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m41752e(LessonOnlineManager lessonOnlineManager, String str, String str2) {
        String str3;
        lessonOnlineManager.getClass();
        String str4 = "";
        if (!TextUtils.equals("audio", str)) {
            str3 = "";
        } else {
            str3 = "解除静音请求";
        }
        if (TextUtils.isEmpty(str3)) {
            if (TextUtils.equals("video", str)) {
                str4 = "开启视频请求";
            }
            str3 = str4;
        }
        C6518a.m23606k(lessonOnlineManager.f37229a, str2 + "拒绝了您的" + str3).m23623s();
    }

    /* renamed from: g */
    public static /* synthetic */ void m41758g(LessonOnlineManager lessonOnlineManager, String str, String str2, C35109t c35109t) {
        MeetRole meetRole;
        MeetRole meetRole2;
        lessonOnlineManager.getClass();
        try {
            if (c35109t.isSuccessful()) {
                ResponseData2 responseData2 = (ResponseData2) c35109t.m139286g();
                if (responseData2.getResult() == 1) {
                    if (TextUtils.equals("del", str)) {
                        lessonOnlineManager.m41956Q8(str2, 0);
                        C11350s1 c11350s1M43545A = C11350s1.m43545A();
                        if (C11350s1.m43547D(str2) == MeetRole.ASS_SPECTATOR) {
                            meetRole2 = MeetRole.SPECTATOR;
                        } else {
                            meetRole2 = MeetRole.STUDENT;
                        }
                        c11350s1M43545A.m43620y0(str2, meetRole2);
                        return;
                    }
                    lessonOnlineManager.m41956Q8(str2, 1);
                    C11350s1 c11350s1M43545A2 = C11350s1.m43545A();
                    if (C11350s1.m43547D(str2) == MeetRole.SPECTATOR) {
                        meetRole = MeetRole.ASS_SPECTATOR;
                    } else {
                        meetRole = MeetRole.ASSISTANT;
                    }
                    c11350s1M43545A2.m43620y0(str2, meetRole);
                    return;
                }
                C6335d.m22919d().m23008u().mo22907e(f37123I1, "" + responseData2.getErrorMsg());
                return;
            }
            C6335d.m22919d().m23008u().mo22907e(f37123I1, str + " = updateMeetTeacher response= " + c35109t);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f37123I1, str + " = updateMeetTeacher = " + str2, e11);
        }
    }

    /* renamed from: A6 */
    public final void m41824A6(List<String> channels, long current) {
        if (System.currentTimeMillis() - current < 1000) {
            SystemClock.sleep(System.currentTimeMillis() - current);
        }
        this.f37213S = false;
        if (this.f37205O == null) {
            channels.clear();
            this.f37220V0.removeMessages(f37132P1);
        } else if (!channels.isEmpty()) {
            this.f37220V0.post(new RunnableC11055u0());
        } else {
            this.f37220V0.removeMessages(f37132P1);
            this.f37220V0.sendEmptyMessageDelayed(f37132P1, 5000L);
        }
    }

    /* renamed from: A9 */
    public void m41827A9() {
        if (C11350s1.m43557a0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
            m41981T9();
        } else {
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "showRecordDialog false, not ManagerRole");
        }
    }

    /* renamed from: B9 */
    public void m41836B9(int action, InterfaceC24110v operable) {
        String str;
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            String string = this.f37229a.getString(C8207R.string.course_online_record_tip_by_action);
            if (action == 1) {
                str = String.format(string, this.f37229a.getString(C8207R.string.course_online_audio));
            } else if (action == 2) {
                str = String.format(string, this.f37229a.getString(C8207R.string.course_online_video));
            } else if (action == 3) {
                str = String.format(string, this.f37229a.getString(C8207R.string.course_online_open_share));
            } else {
                return;
            }
            customerDialog.m24858C(str);
            customerDialog.m24867L(C8207R.string.course_online_open, new DialogInterfaceOnClickListenerC10994k(operable));
            customerDialog.m24862G(C8207R.string.cancel, null);
            customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC11006m());
            customerDialog.show();
            return;
        }
        if (operable != null) {
            operable.mo30046a();
        }
    }

    /* renamed from: C2 */
    public final void m41838C2(JSONObject joOperate) {
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (m42202t3() != 3 || userStatusDataM43568B == null || C11350s1.m43557a0(userStatusDataM43568B.getRole())) {
            int iOptInt = joOperate.optInt("action");
            C6335d.m22919d().m23008u().mo22909i("entergroup", "-------dealGroupDiscussOperateMsg-------joOperate===" + joOperate);
            if (iOptInt == 1) {
                long jOptLong = joOperate.optLong("activityId");
                String strOptString = joOperate.optString("activityTitle");
                int iM106650u = C26103i.m106650u(joOperate.optString("grouptype"), -1);
                this.f37179D0 = new MeetGroupSetting(joOperate.optInt("endOper"), joOperate.optInt("allowMember"), joOperate.optString("autoLeaveSecond"), joOperate.optString("expirationTime"));
                if (iM106650u >= 0) {
                    if (this.f37209Q != null) {
                        m41849D5();
                    }
                    m42089g5(m41976T4(), m42184r3(), jOptLong, m42150n4(), iM106650u, strOptString, true, 0, -1L, 1);
                    return;
                }
                return;
            }
            if (iOptInt == 0) {
                m41982U2();
            }
        }
    }

    /* renamed from: C5 */
    public void m41841C5(boolean isEnd, int exitClassChat, int exitReason) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, isEnd + " isEnd leaveChannel--exitClassChat = " + exitClassChat + " exitReason = " + exitReason);
        m42188r7();
        m42076ea();
        m42059ca(this.f37303y1);
        this.f37220V0.removeMessages(f37130N1);
        this.f37220V0.removeMessages(f37129M1);
        this.f37220V0.removeMessages(f37128L1);
        this.f37220V0.removeMessages(f37132P1);
        this.f37220V0.removeMessages(10000);
        C7685b.m29117f(this.f37229a).m29135s();
        m41843C7();
        m42041aa();
        C8104e.m30969l().m30988v(this.f37291u1);
        this.f37235c.clear();
        this.f37284s0 = 0;
        f37159q2 = false;
        this.f37288t1 = false;
        this.f37228Z0 = false;
        this.f37215T = AudioRoute.AUDIO_ROUTE_SPEAKERPHONE;
        this.f37175C.clear();
        this.f37178D.clear();
        this.f37181E.clear();
        m42140m2();
        this.f37245f0 = false;
        this.f37254i0 = false;
        this.f37248g0 = false;
        this.f37251h0 = false;
        this.f37260k0 = false;
        this.f37257j0 = false;
        this.f37263l0 = false;
        m41837Ba();
        m42051c2();
        this.f37220V0.post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.u
            @Override // java.lang.Runnable
            public final void run() {
                LessonOnlineManager.m41748d(this.f38536a);
            }
        });
        m42085fa();
        m42103ha(0, 1);
        this.f37193I = false;
        if (this.f37172B.getMode() != 0) {
            this.f37172B.setMode(0);
        }
        CommonNotificationService.m41508c(this.f37229a);
        if (isEnd) {
            m42007X2(-1, exitClassChat, exitReason);
        } else {
            m42007X2(0, exitClassChat, exitReason);
        }
        this.f37230a0 = 0;
        this.f37236c0 = 0;
        this.f37256j = -1;
        this.f37259k = -1;
        HandlerC10950c5 handlerC10950c5 = this.f37169A;
        if (handlerC10950c5 != null) {
            handlerC10950c5.stopTime();
        }
        m42131l2();
        m41915L7();
        m41932N8(1);
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43137W();
            this.f37239d0 = null;
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43526y();
            this.f37242e0 = null;
        }
        C11350s1.m43545A().m43602p();
        this.f37289u = 0;
        this.f37292v = 0;
        f37127K1 = false;
        PowerManager.WakeLock wakeLock = f37154l2;
        if (wakeLock != null && wakeLock.isHeld()) {
            f37154l2.release();
        }
        this.f37230a0 = 0;
        this.f37202M0 = null;
        this.f37198K0 = null;
        this.f37200L0 = null;
        this.f37223X.clear();
        this.f37225Y = 0;
        this.f37273o1.clear();
        this.f37218U0 = "";
        try {
            CustomerDialog customerDialog = this.f37276p1;
            if (customerDialog != null) {
                customerDialog.dismiss();
            }
            this.f37276p1 = null;
        } catch (Exception unused) {
        }
    }

    /* renamed from: C6 */
    public void m41842C6(String text) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "onLinkLiveHost..." + text);
        try {
            String strOptString = new JSONObject(text).optJSONObject("linkLiveHost").optString("puid");
            ContactPersonInfo contactPersonInfo = this.f37180D1.get(strOptString);
            if (contactPersonInfo != null) {
                contactPersonInfo.setStatus(0);
                contactPersonInfo.setCata(0);
                this.f37180D1.put(strOptString, contactPersonInfo);
                this.f37297w1 = true;
                Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
                while (it.hasNext()) {
                    it.next().mo33204q7(strOptString);
                }
                return;
            }
            ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(this.f37229a).m139873P(strOptString);
            if (contactPersonInfoM139873P != null) {
                contactPersonInfoM139873P.setStatus(0);
                contactPersonInfoM139873P.setCata(0);
                this.f37180D1.put(strOptString, contactPersonInfoM139873P);
                this.f37297w1 = true;
                Iterator<InterfaceC10943b5> it2 = this.f37232b.iterator();
                while (it2.hasNext()) {
                    it2.next().mo33204q7(strOptString);
                }
                return;
            }
            C24197p.m98584k(this.f37229a).m98590o(strOptString, new C10953d1(contactPersonInfoM139873P, strOptString));
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22908e(f37123I1, (String) null, e11);
        }
    }

    /* renamed from: C7 */
    public final void m41843C7() {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "removeTelephonyListener");
        TelephonyManager telephonyManager = this.f37219V;
        if (telephonyManager != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                C10936a5 c10936a5 = this.f37252h1;
                if (c10936a5 != null) {
                    telephonyManager.unregisterTelephonyCallback(c10936a5);
                    this.f37249g1 = false;
                    return;
                }
                return;
            }
            PhoneStateListener phoneStateListener = this.f37255i1;
            if (phoneStateListener != null) {
                telephonyManager.listen(phoneStateListener, 0);
                this.f37249g1 = false;
            }
        }
    }

    /* renamed from: D2 */
    public final void m41846D2(String msgText, int uid) {
        if (!TextUtils.isEmpty(msgText)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(msgText).optJSONObject(C41201c.f149573C);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("activityId");
                    String strOptString2 = jSONObjectOptJSONObject.optString("groupId");
                    HelpMessage helpMessageM41943P3 = m41943P3(strOptString2);
                    if (helpMessageM41943P3 == null) {
                        this.f37235c.add(new HelpMessage(strOptString, strOptString2, uid + ""));
                    } else {
                        if (!helpMessageM41943P3.getPuid().contains(uid + "")) {
                            helpMessageM41943P3.setPuid(helpMessageM41943P3.getPuid().concat("," + uid));
                        }
                    }
                    Iterator<InterfaceC10943b5> it = this.f37232b.iterator();
                    while (it.hasNext()) {
                        it.next().mo33200k5();
                    }
                    if (!C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid())) && this.f37209Q != null) {
                        if (TextUtils.equals(strOptString2, this.f37209Q.getGroupid() + "")) {
                            this.f37220V0.removeMessages(f37135S1);
                            this.f37220V0.sendEmptyMessageDelayed(f37135S1, 15000L);
                        }
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: E2 */
    public final void m41854E2(String text) {
        if (!TextUtils.isEmpty(text)) {
            try {
                JSONObject jSONObject = new JSONObject(text).getJSONObject("kickMember");
                if (jSONObject != null) {
                    int iOptInt = jSONObject.optInt("kickType");
                    String strOptString = jSONObject.optString("tip");
                    int iOptInt2 = jSONObject.optInt("memberPuid");
                    int iOptInt3 = jSONObject.optInt("tipType");
                    if (iOptInt2 > C11350s1.f38502r && C11350s1.m43545A().m43581Y(iOptInt2)) {
                        m42067da();
                    } else {
                        m41823A5();
                    }
                    if (iOptInt3 == 1) {
                        Activity activityM30980n = C8104e.m30969l().m30980n();
                        if (activityM30980n != null) {
                            CustomerCountDownDialog customerCountDownDialog = new CustomerCountDownDialog(activityM30980n);
                            customerCountDownDialog.m24813B(strOptString);
                            customerCountDownDialog.m24825N(C8207R.string.common_dialog_know, new DialogInterfaceOnClickListenerC10935a4(), 3, 1);
                            customerCountDownDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC10942b4(iOptInt, activityM30980n));
                            customerCountDownDialog.show();
                            return;
                        }
                        m42148n2(iOptInt, activityM30980n);
                        return;
                    }
                    if (iOptInt3 == 2) {
                        Activity activityM30980n2 = C8104e.m30969l().m30980n();
                        if (activityM30980n2 != null) {
                            CustomerDialog customerDialog = new CustomerDialog(activityM30980n2);
                            customerDialog.m24858C(strOptString);
                            customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC10949c4());
                            customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC10956d4(iOptInt, activityM30980n2));
                            customerDialog.show();
                            return;
                        }
                        m42148n2(iOptInt, activityM30980n2);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: E4 */
    public String m41856E4() {
        if (C11350s1.m43545A().m43569G() == null) {
            return "";
        }
        return C11350s1.m43545A().m43569G().mUid + "";
    }

    /* renamed from: F6 */
    public void m41866F6(boolean isMuteAllChange, boolean isSetAllowShowMembersChange, boolean isCloseVideoAllChange, boolean isAllowStudentHandsUpSpeakChange) {
        C6335d.m22919d().mo22909i(f37123I1, "onMeetingSettingChange");
        EventBus.getDefault().post(new C41387f());
        EventBus.getDefault().post(new C41390i());
        EventBus.getDefault().post(new C41391j());
        for (InterfaceC10943b5 interfaceC10943b5 : this.f37232b) {
            interfaceC10943b5.mo33183H7();
            interfaceC10943b5.mo33203p5();
            interfaceC10943b5.mo33190S5();
            interfaceC10943b5.mo33202n7();
            if (isSetAllowShowMembersChange) {
                interfaceC10943b5.mo33189S4();
            }
        }
        if (C11350s1.m43545A().m43568B() == null) {
            C6335d.m22919d().m23008u().mo22905d(f37123I1, "onMeetingSettingChange getMyUserStatusData is null");
            return;
        }
        if (C11350s1.m43554W(String.valueOf(C11350s1.m43545A().f38513i))) {
            if (isMuteAllChange && C11330m.m43460j() == 1 && !C11350s1.m43545A().m43568B().containStatus(2)) {
                m42090g6(true, true);
            }
            if (isCloseVideoAllChange && C11330m.m43459i() == 1 && !C11350s1.m43545A().m43568B().containStatus(1)) {
                m41909K9();
                m42117j6(true, true);
            }
        }
    }

    /* renamed from: F7 */
    public void m41867F7() {
        m41859E7();
        m41875G7(false);
    }

    /* renamed from: G9 */
    public boolean m41877G9(Activity activity) {
        UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
        if (userStatusDataM43569G != null && !C11350s1.m43559c0(userStatusDataM43569G.mUid)) {
            String puid = userStatusDataM43569G.getPuid();
            LessonMember lessonMember = userStatusDataM43569G.getLessonMember();
            if (lessonMember != null && !TextUtils.isEmpty(lessonMember.getUsername())) {
                puid = lessonMember.getUsername();
            }
            String str = puid + this.f37229a.getString(C8207R.string.course_online_sharing_conflict);
            if (C11330m.f38447s == 0 && C11350s1.m43554W(String.valueOf(C11350s1.m43545A().f38513i))) {
                if (this.f37251h0) {
                    m41955Q7(true, false, System.currentTimeMillis());
                    return true;
                }
                str = puid + this.f37229a.getString(C8207R.string.course_online_sharing_conflict2);
            }
            C6518a.m23606k(this.f37229a, str).m23618n(17, 0, 0).m23623s();
            return true;
        }
        if (C11330m.f38447s != 0 || !C11350s1.m43554W(String.valueOf(C11350s1.m43545A().f38513i))) {
            return false;
        }
        if (C11330m.f38450v == 1) {
            if (this.f37260k0) {
                return false;
            }
            if (this.f37263l0) {
                m42005W9(activity);
            } else {
                m42031Z8(this.f37251h0);
            }
        } else {
            m41933N9();
        }
        return true;
    }

    /* renamed from: H7 */
    public final void m41883H7() {
        if (TextUtils.isEmpty(m42008X3())) {
            return;
        }
        C40496a.m164887c().mo31222a(new C11036r()).execute();
    }

    /* renamed from: H8 */
    public void m41884H8(String pushUrl, String liveId, String qrcode, String liveUrl, String liveQrcodeUrl, String liveAttachStr) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "------startLive-------");
        this.f37174B1 = liveId;
        this.f37177C1 = qrcode;
        this.f37306z1 = liveUrl;
        this.f37303y1 = pushUrl;
        this.f37171A1 = liveQrcodeUrl;
        this.f37300x1 = liveAttachStr;
        this.f37294v1 = true;
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43123P(qrcode, new C10946c1(), new C11083y4());
        }
    }

    /* renamed from: H9 */
    public final void m41885H9(String msg) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = this.f37195J;
            if (customerDialog != null && customerDialog.isShowing()) {
                this.f37195J.dismiss();
                this.f37195J = null;
            }
            CustomerDialog customerDialog2 = new CustomerDialog(activityM30980n);
            this.f37195J = customerDialog2;
            customerDialog2.m24858C(msg);
            this.f37195J.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC11042s());
            this.f37195J.show();
        }
    }

    /* renamed from: I5 */
    public void m41889I5() {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "leaveWaitingTeacherRoomAndRelease");
        m42059ca(this.f37303y1);
        this.f37220V0.removeMessages(f37130N1);
        this.f37220V0.removeMessages(f37129M1);
        this.f37220V0.removeMessages(f37128L1);
        this.f37220V0.removeMessages(f37132P1);
        m41843C7();
        m42188r7();
        this.f37235c.clear();
        f37159q2 = false;
        this.f37288t1 = false;
        this.f37175C.clear();
        this.f37178D.clear();
        this.f37181E.clear();
        this.f37245f0 = false;
        this.f37248g0 = false;
        this.f37251h0 = false;
        this.f37254i0 = false;
        this.f37260k0 = false;
        this.f37257j0 = false;
        m42051c2();
        m42206t7(true);
        m41875G7(true);
        C11330m.m43454d();
        this.f37193I = false;
        if (this.f37172B.getMode() != 0) {
            this.f37172B.setMode(0);
        }
        CommonNotificationService.m41508c(this.f37229a);
        this.f37230a0 = 0;
        this.f37236c0 = 0;
        this.f37256j = -1;
        this.f37259k = -1;
        HandlerC10950c5 handlerC10950c5 = this.f37169A;
        if (handlerC10950c5 != null) {
            handlerC10950c5.stopTime();
        }
        m42131l2();
        m41915L7();
        m41932N8(1);
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43137W();
            this.f37239d0 = null;
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43526y();
            this.f37242e0 = null;
        }
        C8104e.m30969l().m30988v(this.f37291u1);
        C11350s1.m43545A().m43602p();
        this.f37289u = 0;
        this.f37292v = 0;
        PowerManager.WakeLock wakeLock = f37154l2;
        if (wakeLock != null && wakeLock.isHeld()) {
            f37154l2.release();
        }
    }

    /* renamed from: I7 */
    public void m41891I7() {
        final Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            customerDialog.m24883z(C8207R.string.alert_message_float_window_permission_lesson).m24867L(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.t
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    Activity activity = activityM30980n;
                    activity.startActivityForResult(C33328b.m135102b(activity), 1002);
                }
            }).m24862G(C8207R.string.alert_cancel_float_window_permission_lesson, null).setCancelable(false);
            customerDialog.show();
        }
    }

    /* renamed from: J9 */
    public final void m41901J9() {
        m41849D5();
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            customerDialog.m24858C(activityM30980n.getString(C8207R.string.course_online_group_finish_tip));
            customerDialog.m24867L(C8207R.string.common_dialog_know, new DialogInterfaceOnClickListenerC11046s3());
            customerDialog.show();
        }
    }

    /* renamed from: K2 */
    public final void m41902K2(String warningText) {
        if (!TextUtils.isEmpty(warningText)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(warningText).optJSONObject("violationWarning");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("violationIdStr");
                    int iOptInt = jSONObjectOptJSONObject.optInt("type");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("checkType");
                    if (!TextUtils.equals(jSONObjectOptJSONObject.optString("checkConUuid"), m42176q3())) {
                        m42216u8(strOptString);
                        return;
                    }
                    if (iOptInt == 1) {
                        m42036a5(strOptString);
                        m41828Aa();
                    } else if (iOptInt >= 2) {
                        if (iOptInt2 == 1) {
                            m41828Aa();
                        } else if (C11350s1.m43545A().m43569G() != null && C11350s1.m43559c0(C11350s1.m43545A().m43569G().mUid)) {
                            m42207t8(new C11028p3());
                        } else {
                            m41828Aa();
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
    }

    /* renamed from: K9 */
    public final void m41909K9() {
        Activity activityM30980n;
        C6335d.m22919d().mo22909i(f37123I1, "showTeacherMuteVideoDialog..");
        UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(C11350s1.m43545A().f38513i);
        if (userStatusDataM43570I != null && !userStatusDataM43570I.containStatus(1) && (activityM30980n = C8104e.m30969l().m30980n()) != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            customerDialog.m24858C(activityM30980n.getString(C8207R.string.course_online_video_been_muted));
            customerDialog.m24867L(C8207R.string.common_dialog_know, null);
            customerDialog.show();
        }
    }

    /* renamed from: L2 */
    public final void m41910L2(JSONObject joOperate) {
        if (!C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid()) && joOperate != null) {
            int iOptInt = joOperate.optInt("type");
            if (iOptInt == 0) {
                m41873G5();
                EventBus.getDefault().post(new C41400s(false));
                return;
            }
            if (iOptInt == 1) {
                if (this.f37242e0 != null && this.f37229a != null && !m42151n5()) {
                    boolean zM43355T = C11312j1.m43298M(this.f37229a).m43355T();
                    boolean zM43354S = C11312j1.m43298M(this.f37229a).m43354S();
                    C6335d.m22919d().m23008u().mo22909i(f37123I1, "dealWaitRoomAllMsg inWaitingChannel:" + zM43355T + " isInClassChannel:" + zM43354S);
                    if (zM43355T) {
                        try {
                            this.f37242e0.m43527z();
                        } catch (Exception e11) {
                            C6335d.m22919d().m23008u().mo22955z(f37123I1, e11);
                            return;
                        }
                    }
                    if (!zM43354S) {
                        m42222v5();
                        return;
                    }
                    return;
                }
                m41873G5();
                EventBus.getDefault().post(new C41400s(true));
            }
        }
    }

    /* renamed from: L5 */
    public void m41913L5(boolean toGroupAction, int action, long groupid, int moveAction) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, action + " = loadGroupData = " + toGroupAction);
        C32813c.m133428r(m41976T4(), m42184r3(), m42096h3() + "", m42087g3(), new C11001l0(toGroupAction, action, groupid, moveAction));
    }

    /* renamed from: L9 */
    public void m41917L9() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            DialogC8106g dialogC8106g = new DialogC8106g(activityM30980n);
            dialogC8106g.m31044y(C8207R.string.course_online_teacher_unallow_open_all_video);
            dialogC8106g.m31026K(C8207R.string.common_dialog_know, new DialogInterfaceOnClickListenerC11032q1());
            dialogC8106g.show();
        }
    }

    /* renamed from: M7 */
    public final void m41923M7(EMMessage emMessage) {
        C6335d.m22919d().mo22909i(f37123I1, "saveMeetFeedBackMessage ..");
        ChatMessageTip chatMessageTip = new ChatMessageTip();
        chatMessageTip.setMsg("使用过程中出现问题？点击反馈");
        chatMessageTip.setType(22);
        ChatRecordManager.m32576M0(emMessage, chatMessageTip);
    }

    /* renamed from: M9 */
    public void m41925M9() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            customerDialog.m24883z(C8207R.string.course_online_teacher_close_student_open_voice);
            customerDialog.m24867L(C8207R.string.common_dialog_know, new DialogInterfaceOnClickListenerC11062v1());
            customerDialog.show();
        }
    }

    /* renamed from: N6 */
    public void m41930N6(TokenInfo tokenInfo) {
        String chatId;
        if (!C11350s1.m43563i0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
            return;
        }
        if (tokenInfo == null) {
            chatId = "";
        } else {
            chatId = tokenInfo.getChatId();
        }
        m42213u5(chatId);
    }

    /* renamed from: N9 */
    public void m41933N9() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            customerDialog.m24858C(activityM30980n.getString(C8207R.string.course_online_cant_screen_share));
            customerDialog.m24867L(C8207R.string.common_dialog_know, new DialogInterfaceOnClickListenerC11011m4());
            customerDialog.show();
        }
    }

    /* renamed from: O6 */
    public final void m41938O6() {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "onTeacherJoin...");
        if (this.f37245f0) {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            Iterator<RaiseHandsPerson> it = this.f37175C.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                RaiseHandsPerson next = it.next();
                if (next != null && TextUtils.equals(puid, next.getHandPuid())) {
                    m41979T7(false, this.f37245f0, next.getRaiseHandsTime());
                    break;
                }
            }
        }
        if (this.f37248g0) {
            String puid2 = AccountManager.m97946E().m97969F().getPuid();
            for (RaiseHandsPerson raiseHandsPerson : this.f37178D) {
                if (raiseHandsPerson != null && TextUtils.equals(puid2, raiseHandsPerson.getHandPuid())) {
                    m42119j8(false, this.f37248g0, raiseHandsPerson.getRaiseHandsTime());
                    return;
                }
            }
        }
    }

    /* renamed from: P2 */
    public void m41942P2(int i11) {
        int iM42143m6;
        m42042b2(i11);
        boolean z11 = true;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    this.f37220V0.removeMessages(10000);
                    if (TextUtils.isEmpty(this.f37218U0)) {
                        String string = UUID.randomUUID().toString();
                        this.f37218U0 = string;
                        if (!TextUtils.isEmpty(string)) {
                            this.f37218U0 = this.f37218U0.replace(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                        }
                    }
                    m41963R7(1, this.f37218U0, new C11014n1());
                    UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
                    if (userStatusDataM43568B != null) {
                        this.f37201M = !userStatusDataM43568B.containStatus(2);
                    } else {
                        this.f37201M = false;
                    }
                    C6335d.m22919d().m23008u().mo22909i(f37123I1, "CALL_STATE_OFFHOOK preAudioStatus = " + this.f37201M);
                    if (this.f37201M) {
                        m42090g6(true, false);
                    }
                    m42019Y5(true);
                    if (userStatusDataM43568B != null && userStatusDataM43568B.containStatus(4)) {
                        C6335d.m22919d().m23008u().mo22905d(f37123I1, "doCallStateChange CALL_STATE_OFFHOOK DESK_SHARE");
                        boolean zM42186r5 = m41729V3().m42186r5();
                        this.f37203N = !zM42186r5 ? 1 : 0;
                        if (zM42186r5 && (iM42143m6 = m41729V3().m42143m6(true)) == 0) {
                            m41729V3().m41940O8(false);
                            InterfaceC41931a interfaceC41931a = this.f37216T0;
                            if (interfaceC41931a != null) {
                                interfaceC41931a.onChange();
                            }
                            C6335d.m22919d().m23008u().mo22905d(f37123I1, "doCallStateChange muteScreenShareAudio CALL_STATE_OFFHOOK code->" + iM42143m6 + " enable:false");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "CALL_STATE_RINGING");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "CALL_STATE_IDLE  preAudioStatus = " + this.f37201M);
        boolean z12 = this.f37201M;
        if (z12) {
            m42090g6(!z12, false);
            try {
                if (this.f37172B != null) {
                    C6335d.m22919d().m23008u().mo22909i(f37123I1, "doCallStateChange  setMicrophoneMute false");
                    this.f37172B.setMicrophoneMute(false);
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22909i(f37123I1, "doCallStateChange setMicrophoneMute e->" + e11.getMessage());
            }
        }
        m42019Y5(false);
        UserStatusData userStatusDataM43568B2 = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B2 != null && userStatusDataM43568B2.containStatus(4)) {
            C6335d.m22919d().m23008u().mo22905d(f37123I1, "doCallStateChange CALL_STATE_IDLE DESK_SHARE");
            int i12 = this.f37203N;
            if (i12 != -1) {
                if (i12 != 0) {
                    z11 = false;
                }
                int iM42143m62 = m41729V3().m42143m6(!z11);
                if (iM42143m62 == 0) {
                    m41729V3().m41940O8(z11);
                    InterfaceC41931a interfaceC41931a2 = this.f37216T0;
                    if (interfaceC41931a2 != null) {
                        interfaceC41931a2.onChange();
                    }
                    this.f37203N = -1;
                    C6335d.m22919d().m23008u().mo22905d(f37123I1, "doCallStateChange muteScreenShareAudio CALL_STATE_IDLE code->" + iM42143m62 + " enable:" + z11);
                }
            }
        }
        if (userStatusDataM43568B2 != null && userStatusDataM43568B2.containStatus(8)) {
            this.f37220V0.sendEmptyMessageDelayed(10000, 1000L);
        } else {
            m41963R7(0, this.f37218U0, new C11002l1());
            this.f37218U0 = "";
        }
    }

    /* renamed from: P5 */
    public void m41945P5() {
        C32589a.m132490f().m132500j(AccountManager.m97946E().m97969F().getPuid(), m41976T4()).observeForever(new C11019o0());
    }

    /* renamed from: P6 */
    public final void m41946P6(int uid) {
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B != null) {
            boolean zContainStatus = userStatusDataM43568B.containStatus(1);
            boolean zContainStatus2 = userStatusDataM43568B.containStatus(2);
            boolean zContainStatus3 = userStatusDataM43568B.containStatus(8);
            if (zContainStatus && zContainStatus2 && !zContainStatus3) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "onUserJoined sendStatusToPeer... = " + uid);
            m42180q8(uid);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "onUserJoinedSendLocalStatus... = " + uid);
        m42180q8(uid);
    }

    /* renamed from: P7 */
    public final void m41947P7() {
        if (m42096h3() == 0) {
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "selectGroup getActivityId = 0");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "selectGroup");
        m42011X6(String.format("https://k.chaoxing.com/res/app/meet/group/chooseGroup.html?uuid=%s&activityId=%s&classId=%s", m41976T4(), m42096h3() + "", m42184r3()), this.f37229a.getString(C8207R.string.course_online_group_talk));
    }

    /* renamed from: Q5 */
    public void m41953Q5(int mode) {
        UserStatusData userStatusDataM43568B;
        long groupid;
        C6335d.m22919d().m23008u().mo22909i(f37123I1, mode + "=managerAccGroup...=");
        if (mode == 0 && (userStatusDataM43568B = C11350s1.m43545A().m43568B()) != null) {
            if (C11350s1.m43551S(userStatusDataM43568B.getRole()) || C11350s1.m43563i0(userStatusDataM43568B.getRole())) {
                TokenInfo tokenInfo = this.f37209Q;
                if (tokenInfo == null) {
                    groupid = -1;
                } else {
                    groupid = tokenInfo.getGroupid();
                }
                m41961R5(groupid, -1);
            }
        }
    }

    /* renamed from: Q6 */
    public void m41954Q6() {
        m42077f2();
    }

    /* renamed from: Q7 */
    public void m41955Q7(boolean showHandupToast, boolean handup, long shareApplyTime) {
        JSONException jSONException;
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "sendApplyScreenShareMessage...");
        try {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            String name = AccountManager.m97946E().m97969F().getName();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (handup) {
                i11 = 1;
            } else {
                i11 = 2;
            }
            jSONObject2.put("action", i11);
            jSONObject2.put("puid", puid);
            jSONObject2.put("name", name);
            LessonGroupMember lessonGroupMemberM42053c4 = m42053c4(puid);
            if (lessonGroupMemberM42053c4 != null) {
                try {
                    jSONObject2.put(C14164z.f48667f, lessonGroupMemberM42053c4.getTaskGroupName());
                } catch (JSONException e11) {
                    jSONException = e11;
                    jSONException.printStackTrace();
                }
            }
            jSONObject2.put("shareApplyTime", shareApplyTime);
            jSONObject.put(C41201c.f149606y, jSONObject2);
            try {
                m42092g8(jSONObject.toString(), new C11056u1(handup, showHandupToast, lessonGroupMemberM42053c4, puid, name, shareApplyTime));
            } catch (JSONException e12) {
                e = e12;
                jSONException = e;
                jSONException.printStackTrace();
            }
        } catch (JSONException e13) {
            e = e13;
        }
    }

    /* renamed from: Q9 */
    public final void m41957Q9(int action, long lessonGroupByGroupId, int moveAction) {
        String groupName;
        if ((C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()) != MeetRole.SPECTATOR && !C11350s1.m43557a0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) || action == 1) {
            C6335d.m22919d().m23008u().mo22909i("entergroup", "-------loadGroupByAction-------action===" + action);
            if (action == 0) {
                m42093g9();
                return;
            }
            if (action == 1) {
                LessonGroup lessonGroupM42026Z3 = m42026Z3(lessonGroupByGroupId);
                if (lessonGroupM42026Z3 == null) {
                    groupName = "";
                } else {
                    groupName = lessonGroupM42026Z3.getGroupName();
                }
                m42164o9(groupName, moveAction);
            }
        }
    }

    /* renamed from: S4 */
    public String m41968S4(String puid) {
        UserStatusData userStatusDataM43571J;
        String username;
        if (!TextUtils.isEmpty(puid) && (userStatusDataM43571J = C11350s1.m43545A().m43571J(puid)) != null && userStatusDataM43571J.getLessonMember() != null && (username = userStatusDataM43571J.getLessonMember().getUsername()) != null) {
            return username;
        }
        return "";
    }

    /* renamed from: S9 */
    public void m41973S9(boolean z11) {
        C32589a.m132490f().m132507r(AccountManager.m97946E().m97969F().getPuid(), m41976T4(), m41856E4(), m42221v4(), m42212u4(), 1, z11 ? 1 : 0).observeForever(new C10937b());
    }

    /* renamed from: T7 */
    public void m41979T7(boolean showHandupToast, boolean handup, long time) {
        JSONException jSONException;
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "sendHandupMessage...");
        try {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            String name = AccountManager.m97946E().m97969F().getName();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (handup) {
                i11 = 1;
            } else {
                i11 = 2;
            }
            jSONObject2.put("action", i11);
            jSONObject2.put("handPuid", puid);
            jSONObject2.put("handName", name);
            LessonGroupMember lessonGroupMemberM42053c4 = m42053c4(puid);
            if (lessonGroupMemberM42053c4 != null) {
                try {
                    jSONObject2.put(C14164z.f48667f, lessonGroupMemberM42053c4.getTaskGroupName());
                } catch (JSONException e11) {
                    jSONException = e11;
                    jSONException.printStackTrace();
                }
            }
            jSONObject2.put("raiseHandsTime", time);
            jSONObject.put(C41201c.f149603v, jSONObject2);
            try {
                m42092g8(jSONObject.toString(), new C11080y1(handup, showHandupToast, lessonGroupMemberM42053c4, puid, name, time));
            } catch (JSONException e12) {
                e = e12;
                jSONException = e;
                jSONException.printStackTrace();
            }
        } catch (JSONException e13) {
            e = e13;
        }
    }

    /* renamed from: T9 */
    public final void m41981T9() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            customerDialog.m24858C(activityM30980n.getString(C8207R.string.course_online_startrecord_tip));
            customerDialog.m24867L(C8207R.string.course_online_startrecord, new DialogInterfaceOnClickListenerC11047s4());
            customerDialog.m24862G(C8207R.string.cancel, null);
            customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC11053t4());
            customerDialog.show();
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "showRecordDialog false, act null");
    }

    /* renamed from: U2 */
    public final void m41982U2() {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "endGroup...");
        if (m42087g3() == 2) {
            C8104e.m30969l().m30977j(MeetingWebViewActivity.class);
        }
        CustomerCountDownDialog customerCountDownDialog = this.f37267m1;
        if (customerCountDownDialog != null && customerCountDownDialog.isShowing()) {
            this.f37267m1.dismiss();
            m41849D5();
            this.f37205O = null;
            this.f37209Q = null;
            Context context = this.f37229a;
            C6518a.m23606k(context, context.getText(C8207R.string.course_online_discussion_has_been_concluded)).m23623s();
        }
        if (!this.f37228Z0) {
            this.f37228Z0 = true;
            if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                if (this.f37205O != null) {
                    this.f37220V0.post(new RunnableC11034q3());
                }
            } else {
                if (this.f37209Q == null) {
                    return;
                }
                this.f37220V0.post(new RunnableC11040r3());
            }
        }
    }

    /* renamed from: U7 */
    public void m41987U7(int result) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "sendAgreeAllHandUpOperateMessage..." + result);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("operator", AccountManager.m97946E().m97969F().getPuid());
            jSONObject2.put("operatorName", AccountManager.m97946E().m97969F().getName());
            jSONObject2.put("result", result);
            jSONObject.put(C41201c.f149600s, jSONObject2);
            m42092g8(jSONObject.toString(), new C11086z1(result));
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22903b(f37123I1, "sendAgreeAllHandUpOperateMessage...catch = ", e11);
        }
    }

    /* renamed from: U9 */
    public void m41989U9(String pushUrl, InterfaceC0113c callback) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "startRtmpStreamWithTranscoding..");
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43152d1(pushUrl, callback);
        }
    }

    /* renamed from: V1 */
    public void m41990V1(int type) {
        String strM41975T3 = m41975T3();
        if (!TextUtils.isEmpty(strM41975T3)) {
            C32589a.m132490f().m132495a(AccountManager.m97946E().m97969F().getPuid(), strM41975T3, type).observeForever(new C10971g0());
        }
    }

    /* renamed from: V9 */
    public void m41997V9(Activity activity) {
        if (C26119y.m106919e0(activity) || m41732W3(this.f37229a).m41877G9(activity)) {
            return;
        }
        m42005W9(activity);
    }

    /* renamed from: W2 */
    public void m41999W2(InterfaceC24110v operable) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "-------endMeeting---------");
        if (m42095h2()) {
            m42092g8(C41201c.f149583b, new C11075x2(operable));
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "endMeeting leaveChannel");
        m41832B5(true, -1);
        if (operable != null) {
            operable.mo30046a();
        }
    }

    /* renamed from: W5 */
    public final void m42001W5() {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "moveToWaitingRoom");
        m42059ca(this.f37303y1);
        this.f37220V0.removeMessages(f37130N1);
        this.f37220V0.removeMessages(f37129M1);
        this.f37220V0.removeMessages(f37128L1);
        this.f37220V0.removeMessages(f37132P1);
        m41843C7();
        m42188r7();
        this.f37235c.clear();
        f37159q2 = false;
        this.f37288t1 = false;
        this.f37175C.clear();
        this.f37245f0 = false;
        this.f37248g0 = false;
        this.f37254i0 = false;
        this.f37257j0 = false;
        m42206t7(true);
        m41875G7(true);
        m42085fa();
        m42103ha(0, 1);
        C11330m.m43454d();
        this.f37193I = false;
        if (this.f37172B.getMode() != 0) {
            this.f37172B.setMode(0);
        }
        CommonNotificationService.m41508c(this.f37229a);
        m42007X2(0, -1, 0);
        this.f37230a0 = 0;
        this.f37236c0 = 0;
        this.f37256j = -1;
        this.f37259k = -1;
        HandlerC10950c5 handlerC10950c5 = this.f37169A;
        if (handlerC10950c5 != null) {
            handlerC10950c5.stopTime();
        }
        m42131l2();
        m41932N8(1);
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43137W();
            this.f37239d0 = null;
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43526y();
            this.f37242e0 = null;
        }
        C8104e.m30969l().m30988v(this.f37291u1);
        C11350s1.m43545A().m43602p();
        this.f37289u = 0;
        this.f37292v = 0;
        PowerManager.WakeLock wakeLock = f37154l2;
        if (wakeLock != null && wakeLock.isHeld()) {
            f37154l2.release();
        }
    }

    /* renamed from: X4 */
    public void m42009X4() {
        C32813c.m133424n(m41976T4(), AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getName(), AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getSchoolname(), AccountManager.m97946E().m97969F().getPhone(), AccountManager.m97946E().m97969F().getUname(), new C11015n2());
    }

    /* renamed from: X5 */
    public final void m42010X5() {
        C11350s1.m43545A().m43594j0();
    }

    /* renamed from: X6 */
    public final void m42011X6(String url, String title) {
        if (!C26117w.m106865q(url) && !C26117w.m106871w(url)) {
            url = "http://" + url;
        }
        Intent intent = new Intent(this.f37229a, (Class<?>) MeetingWebViewActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(title);
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        intent.putExtra("webViewerParams", webViewerParams);
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            intent.addFlags(131072);
            activityM30980n.startActivity(intent);
        } else {
            intent.addFlags(268435456);
            this.f37229a.startActivity(intent);
        }
    }

    /* renamed from: Y4 */
    public void m42018Y4(Activity activity, boolean needEventOnFinish) {
        String strConcat;
        String strM41839C3 = m41839C3();
        if (!TextUtils.isEmpty(strM41839C3)) {
            if (strM41839C3.contains("?")) {
                strConcat = strM41839C3.concat("&qrcode=").concat(m42149n3()).concat("&meetViewUuid=").concat(m42141m4());
            } else {
                strConcat = strM41839C3.concat("?qrcode=").concat(m42149n3()).concat("&meetViewUuid=").concat(m42141m4());
            }
            m41970S6(activity, strConcat, "问题反馈", needEventOnFinish);
        }
    }

    /* renamed from: Y6 */
    public void m42020Y6(Context context) {
        if (C11330m.m43458h() == 0 && C11330m.m43459i() == 1 && C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid())) {
            if (C11330m.m43456f() != 1) {
                m41917L9();
                return;
            } else if (!this.f37257j0) {
                boolean z11 = this.f37248g0;
                if (z11) {
                    m42119j8(true, !z11, System.currentTimeMillis());
                    return;
                } else {
                    m42129k9(context, !z11);
                    return;
                }
            }
        }
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.m24858C(context.getString(C8207R.string.course_online_open_video_tip));
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC11038r1());
        customerDialog.show();
    }

    /* renamed from: Z1 */
    public final void m42024Z1(int uid) {
        UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(uid);
        if (userStatusDataM43570I != null) {
            userStatusDataM43570I.removeStatus(1);
            C11350s1.m43545A().m43597l0();
        }
        this.f37220V0.post(new RunnableC10931a0(uid));
    }

    /* renamed from: Z2 */
    public void m42025Z2() {
        EventBus.getDefault().post(new C41403v());
        m42061d3();
        m42067da();
    }

    /* renamed from: Z4 */
    public void m42027Z4() {
        m42011X6(String.format("https://k.chaoxing.com/res/app/meet/group/manageActivity.html?uuid=%s&activityId=%s&meet_activityId=%s&type=all&classId=%s", m41976T4(), m42096h3() + "", m42150n4() + "", m42184r3()), C6759c.m24570a().getString(C8207R.string.course_online_group_manage));
    }

    /* renamed from: Z5 */
    public final void m42028Z5() {
        C11350s1.m43545A().m43596k0();
    }

    /* renamed from: Z9 */
    public final void m42032Z9(int isEnd) {
        String str;
        String str2;
        if (AccountManager.m97946E().m98013d0() && !TextUtils.isEmpty(m41976T4())) {
            if (this.f37209Q == null) {
                str = "";
                str2 = str;
            } else {
                str = this.f37209Q.getGroupid() + "";
                str2 = m42096h3() + "";
            }
            if (TextUtils.isEmpty(m41888I4())) {
                C32813c.m133431u(C11350s1.m43545A().f38514j + "", m41976T4(), isEnd, this.f37280r, m42221v4(), 1, str, str2, new C10989j0());
                return;
            }
            C26100f.m106618a(String.format(m41888I4() + "?shareUid=%s&uuid=%s&isEnd=%d&channelId=%s&groupId=%s&activityId=%s", C11350s1.m43545A().f38514j + "", m41976T4(), Integer.valueOf(isEnd), this.f37280r, str, str2)).observeForever(new C10995k0());
        }
    }

    /* renamed from: a2 */
    public final void m42033a2(int uid) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "addUserToLiveTranscoding..");
        C11282d c11282d = this.f37239d0;
        if (c11282d != null && this.f37294v1) {
            c11282d.m43175p(uid);
        }
    }

    /* renamed from: a5 */
    public final void m42036a5(String violationIdStr) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            Intent intent = new Intent(activityM30980n, (Class<?>) ViolationWarnActivity.class);
            intent.putExtra("violationUrl", String.format(f37158p2, violationIdStr));
            activityM30980n.startActivity(intent);
        } else {
            Intent intent2 = new Intent(activityM30980n, (Class<?>) ViolationWarnActivity.class);
            intent2.putExtra("violationUrl", String.format(f37158p2, violationIdStr));
            intent2.addFlags(268435456);
            C8104e.m30969l().m30979m().startActivity(intent2);
        }
    }

    /* renamed from: a6 */
    public void m42037a6(boolean isAllowUnMuteSelf, boolean muteAll) {
        String str;
        C6335d.m22919d().mo22909i(f37123I1, "muteAllVideo = " + isAllowUnMuteSelf + " " + muteAll);
        C26941k c26941k = new C26941k();
        c26941k.m108260G("type", "setAllowVideoSelf");
        String str2 = "0";
        if (!isAllowUnMuteSelf) {
            str = "0";
        } else {
            str = "1";
        }
        c26941k.m108260G("value", str);
        C26941k c26941k2 = new C26941k();
        c26941k2.m108260G("type", "setCloseVideoAll");
        if (muteAll) {
            str2 = "1";
        }
        c26941k2.m108260G("value", str2);
        C26863f c26863f = new C26863f();
        c26863f.m108001B(c26941k);
        c26863f.m108001B(c26941k2);
        C32813c.m133427q(AccountManager.m97946E().m97969F().getPuid(), m41976T4(), c26863f.toString(), m42096h3(), m41879H3(), new C10973g2(muteAll, isAllowUnMuteSelf));
    }

    /* renamed from: a9 */
    public void m42040a9() {
        m42197s7();
        FloatOnlineCourseView floatOnlineCourseView = this.f37238d;
        if ((floatOnlineCourseView != null && floatOnlineCourseView.isShown()) || !AccountManager.m97946E().m98013d0()) {
            return;
        }
        if (this.f37238d == null) {
            this.f37238d = new FloatOnlineCourseView(this.f37229a);
        }
        this.f37238d.setOnClickListener(new ViewOnClickListenerC10938b0());
        this.f37244f = (WindowManager) this.f37229a.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f37247g = layoutParams;
        layoutParams.type = 2038;
        if (Build.VERSION.SDK_INT < 26) {
            layoutParams.type = 2002;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.gravity = 51;
        if (this.f37256j < 0 && this.f37259k < 0) {
            this.f37256j = C35147f.m139471n(this.f37229a, 76);
            this.f37259k = C35147f.m139472o(this.f37229a, 140, true);
        }
        WindowManager.LayoutParams layoutParams2 = this.f37247g;
        layoutParams2.x = this.f37256j;
        layoutParams2.y = this.f37259k;
        layoutParams2.width = (int) C6514d.m23592a(this.f37229a, 60.0f);
        this.f37247g.height = (int) C6514d.m23592a(this.f37229a, 60.0f);
        this.f37238d.setWindowManagerParams(this.f37247g);
        this.f37244f.addView(this.f37238d, this.f37247g);
    }

    /* renamed from: b5 */
    public final void m42045b5(String text, String s11) {
        if (!C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(text).optJSONObject("handleMoveToWaitRoom");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("puid");
                    jSONObjectOptJSONObject.optString("operator");
                    jSONObjectOptJSONObject.optString("operatorName");
                    if (TextUtils.equals(strOptString, AccountManager.m97946E().m97969F().getPuid())) {
                        m42001W5();
                        EventBus.getDefault().post(new C41393l());
                        Activity activityM30980n = C8104e.m30969l().m30980n();
                        if (activityM30980n != null && !activityM30980n.isFinishing()) {
                            LesssonOnlineWaitingRoomActivitySw.m42767y5(activityM30980n, m41976T4(), m42149n3(), m42184r3(), this.f37272o0);
                            return;
                        }
                        LesssonOnlineWaitingRoomActivitySw.m42768z5(C8104e.m30969l().m30979m(), m41976T4(), m42149n3(), m42184r3(), this.f37272o0);
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: b6 */
    public void m42046b6(boolean isAllowStudentHandsUpVideo, InterfaceC24110v operable) {
        String str;
        C6335d.m22919d().mo22909i(f37123I1, "muteAllVideoApply = " + isAllowStudentHandsUpVideo);
        C26941k c26941k = new C26941k();
        c26941k.m108260G("type", "setAllowStudentHandsUpVideo");
        if (isAllowStudentHandsUpVideo) {
            str = "1";
        } else {
            str = "0";
        }
        c26941k.m108260G("value", str);
        C26863f c26863f = new C26863f();
        c26863f.m108001B(c26941k);
        C32813c.m133427q(AccountManager.m97946E().m97969F().getPuid(), m41976T4(), c26863f.toString(), m42096h3(), m41879H3(), new C10991j2(isAllowStudentHandsUpVideo, operable));
    }

    /* renamed from: b9 */
    public void m42049b9() {
        m41867F7();
        FloatWisdomView floatWisdomView = this.f37241e;
        if (floatWisdomView != null && floatWisdomView.isShown()) {
            return;
        }
        if (this.f37241e == null) {
            this.f37241e = new FloatWisdomView(this.f37229a);
        }
        this.f37241e.setOnClickListener(new ViewOnClickListenerC10945c0());
        this.f37244f = (WindowManager) this.f37229a.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f37247g = layoutParams;
        layoutParams.type = 2038;
        if (Build.VERSION.SDK_INT < 26) {
            layoutParams.type = 2002;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.gravity = 51;
        if (this.f37256j < 0 && this.f37259k < 0) {
            this.f37256j = C35147f.m139471n(this.f37229a, 76);
            this.f37259k = C35147f.m139472o(this.f37229a, 140, true);
        }
        WindowManager.LayoutParams layoutParams2 = this.f37247g;
        layoutParams2.x = this.f37256j;
        layoutParams2.y = this.f37259k;
        layoutParams2.width = (int) C6514d.m23592a(this.f37229a, 60.0f);
        this.f37247g.height = (int) C6514d.m23592a(this.f37229a, 60.0f);
        this.f37241e.setWindowManagerParams(this.f37247g);
        this.f37244f.addView(this.f37241e, this.f37247g);
    }

    /* renamed from: ba */
    public void m42050ba() {
        C32813c.m133433w(m41976T4(), m42184r3(), m42096h3() + "", new C11061v0());
    }

    /* renamed from: c5 */
    public final void m42054c5(String text, String s11) {
        if (!C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(text).optJSONObject("handleWaitRoomIO");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("type");
                    String strOptString = jSONObjectOptJSONObject.optString("puid");
                    jSONObjectOptJSONObject.optString("name");
                    jSONObjectOptJSONObject.optString("operator");
                    jSONObjectOptJSONObject.optString("operatorName");
                    if (iOptInt == 1) {
                        if (TextUtils.equals(strOptString, AccountManager.m97946E().m97969F().getPuid())) {
                            m41873G5();
                            EventBus.getDefault().post(new C41400s(true));
                            return;
                        }
                        return;
                    }
                    if (TextUtils.equals(strOptString, AccountManager.m97946E().m97969F().getPuid())) {
                        m41873G5();
                        EventBus.getDefault().post(new C41400s(false));
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: c6 */
    public void m42055c6(boolean isAllowUnMuteSelf, InterfaceC24110v operable) {
        String str;
        C6335d.m22919d().mo22909i(f37123I1, "muteAllVideo = " + isAllowUnMuteSelf);
        C26941k c26941k = new C26941k();
        c26941k.m108260G("type", "setAllowVideoSelf");
        if (isAllowUnMuteSelf) {
            str = "1";
        } else {
            str = "0";
        }
        c26941k.m108260G("value", str);
        C26863f c26863f = new C26863f();
        c26863f.m108001B(c26941k);
        C32813c.m133427q(AccountManager.m97946E().m97969F().getPuid(), m41976T4(), c26863f.toString(), m42096h3(), m41879H3(), new C10985i2(isAllowUnMuteSelf, operable));
    }

    /* renamed from: d3 */
    public final void m42061d3() {
        ((InterfaceC41629a) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168597y(AccountManager.m97946E().m97969F().getPuid(), m41976T4(), this.f37280r).mo160392i(new C10952d0());
    }

    /* renamed from: d6 */
    public void m42064d6(boolean isAllowUnMuteSelf, boolean muteAll) {
        String str;
        C6335d.m22919d().mo22909i(f37123I1, "muteAllVoice = " + isAllowUnMuteSelf + " " + muteAll);
        C26941k c26941k = new C26941k();
        c26941k.m108260G("type", C41201c.f149579I);
        String str2 = "0";
        if (!isAllowUnMuteSelf) {
            str = "0";
        } else {
            str = "1";
        }
        c26941k.m108260G("value", str);
        C26941k c26941k2 = new C26941k();
        c26941k2.m108260G("type", "setMuteAll");
        if (muteAll) {
            str2 = "1";
        }
        c26941k2.m108260G("value", str2);
        C26863f c26863f = new C26863f();
        c26863f.m108001B(c26941k);
        c26863f.m108001B(c26941k2);
        C32813c.m133427q(AccountManager.m97946E().m97969F().getPuid(), m41976T4(), c26863f.toString(), m42096h3(), m41879H3(), new C10997k2(muteAll, isAllowUnMuteSelf, c26941k));
    }

    /* renamed from: da */
    public void m42067da() {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "stopScreenShot...");
        m42085fa();
        m42227va(C11350s1.m43545A().f38514j + "", "0");
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43166k1();
        }
        if (this.f37242e0 != null) {
            Activity activityM30980n = C8104e.m30969l().m30980n();
            if (activityM30980n != null) {
                this.f37242e0.m43503d0(activityM30980n);
            } else {
                this.f37242e0.m43503d0(this.f37229a);
            }
        }
        if (m41960R4() == 8 && m41729V3().f37266m0) {
            m41823A5();
            EventBus.getDefault().post(new C41393l());
        }
        if (m41960R4() != 5 && !TextUtils.equals("sideScreen", this.f37298x) && !TextUtils.equals("mainScreen", this.f37298x)) {
            return;
        }
        m41823A5();
        EventBus.getDefault().post(new C41393l());
    }

    /* renamed from: e6 */
    public void m42072e6(boolean isAllowStudentHandsUpSpeak, InterfaceC24110v operable) {
        String str;
        C6335d.m22919d().mo22909i(f37123I1, "muteAllVoice = " + isAllowStudentHandsUpSpeak);
        C26941k c26941k = new C26941k();
        c26941k.m108260G("type", "setAllowStudentHandsUpSpeak");
        if (isAllowStudentHandsUpSpeak) {
            str = "1";
        } else {
            str = "0";
        }
        c26941k.m108260G("value", str);
        C26863f c26863f = new C26863f();
        c26863f.m108001B(c26941k);
        C32813c.m133427q(AccountManager.m97946E().m97969F().getPuid(), m41976T4(), c26863f.toString(), m42096h3(), m41879H3(), new C11009m2(isAllowStudentHandsUpSpeak, operable));
    }

    /* renamed from: ea */
    public void m42076ea() {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "stopScreenShot...");
        try {
            m42085fa();
            m42227va(C11350s1.m43545A().f38514j + "", "0");
            C11282d c11282d = this.f37239d0;
            if (c11282d != null) {
                c11282d.m43166k1();
            }
            if (this.f37242e0 != null) {
                Activity activityM30980n = C8104e.m30969l().m30980n();
                if (activityM30980n != null) {
                    this.f37242e0.m43503d0(activityM30980n);
                } else {
                    this.f37242e0.m43503d0(this.f37229a);
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22905d(f37123I1, "stopScreenShotNoLeave->" + e11.getMessage());
        }
    }

    /* renamed from: f2 */
    public void m42077f2() {
        if (m42142m5() && !C22794t.m91463d() && !this.f37172B.isSpeakerphoneOn()) {
            PowerManager.WakeLock wakeLock = f37154l2;
            if (wakeLock != null && !wakeLock.isHeld()) {
                f37154l2.acquire();
                return;
            }
            return;
        }
        PowerManager.WakeLock wakeLock2 = f37154l2;
        if (wakeLock2 != null && wakeLock2.isHeld()) {
            f37154l2.release();
        }
    }

    /* renamed from: f6 */
    public void m42081f6(boolean isAllowUnMuteSelf, InterfaceC24110v operable) {
        String str;
        C6335d.m22919d().mo22909i(f37123I1, "muteAllVoice = " + isAllowUnMuteSelf);
        C26941k c26941k = new C26941k();
        c26941k.m108260G("type", C41201c.f149579I);
        if (isAllowUnMuteSelf) {
            str = "1";
        } else {
            str = "0";
        }
        c26941k.m108260G("value", str);
        C26863f c26863f = new C26863f();
        c26863f.m108001B(c26941k);
        C32813c.m133427q(AccountManager.m97946E().m97969F().getPuid(), m41976T4(), c26863f.toString(), m42096h3(), m41879H3(), new C11003l2(isAllowUnMuteSelf, c26941k, operable));
    }

    /* renamed from: g6 */
    public boolean m42090g6(boolean mute, boolean isTeacherControl) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "muteLocalAudioStream.." + mute + " " + isTeacherControl);
        if (!isTeacherControl && !mute && C11330m.m43457g() == 0 && C11330m.m43460j() == 1 && C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid()) && !m41732W3(this.f37229a).f37254i0) {
            if (C11330m.m43455e() != 1) {
                m41925M9();
                return false;
            }
            Context context = this.f37229a;
            C6518a.m23606k(context, context.getString(C8207R.string.course_online_teacher_limited_voice)).m23618n(17, 0, 0).m23623s();
            return false;
        }
        int iM42029Z6 = m42029Z6(mute);
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "muteLocalAudioStream...result=" + iM42029Z6);
        m42056c7(mute, iM42029Z6);
        m42147ma(mute, iM42029Z6);
        if (iM42029Z6 >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: g8 */
    public void m42092g8(String msg, ResultCallback callback) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "sendMessageByVirtual = " + msg);
        C11282d c11282d = this.f37239d0;
        if (c11282d != null) {
            c11282d.m43108H0(msg, callback);
            this.f37239d0.m43110I0(msg);
            return;
        }
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43499Z(msg, new C11071w4(callback, true));
            this.f37242e0.m43490Q(msg, new C11071w4(callback, false));
            if (C41201c.f149583b.equals(msg)) {
                this.f37242e0.m43493T(msg, new C11071w4(callback, false));
                return;
            }
            return;
        }
        if (callback != null) {
            callback.onFailure(new ErrorInfo(-1, ""));
        }
    }

    /* renamed from: g9 */
    public void m42093g9() {
        m42102h9(m41871G3());
    }

    /* renamed from: ga */
    public final void m42094ga() {
        C6335d.m22919d().m23008u().mo22905d(f37123I1, "TimeHandler stopTimer 000!!!");
        this.f37169A.post(new RunnableC10979h2());
    }

    /* renamed from: h2 */
    public boolean m42095h2() {
        boolean z11;
        boolean zM43555X = C11350s1.m43555X(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()));
        boolean zM43557a0 = C11350s1.m43557a0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()));
        boolean z12 = false;
        if (C11330m.f38453y == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ((!z11 && zM43555X) || (z11 && zM43557a0)) {
            z12 = true;
        }
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "checkEndByAllowTeacherEnd isCreator:" + zM43555X + " isManager:" + zM43557a0 + " allowTeacherEnd:" + z11 + " canEnd:" + z12);
        return z12;
    }

    /* renamed from: h5 */
    public void m42098h5(String chatId) {
        C0139f c0139fM33295m0 = C8717g0.m33295m0(chatId);
        if (c0139fM33295m0 != null) {
            f37155m2 = C8768q1.m33773s1(c0139fM33295m0);
        } else {
            C8717g0.m33301o1(chatId, false, new C11045s2());
        }
    }

    /* renamed from: h6 */
    public void m42099h6(boolean mute, boolean isTeacherControl) {
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B != null && !mute && userStatusDataM43568B.containStatus(8)) {
            Context context = this.f37229a;
            C6518a.m23606k(context, context.getString(C8207R.string.meet_call_on_voice_tip)).m23618n(17, 0, 0).m23623s();
            return;
        }
        boolean zM43554W = C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid());
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "muteLocalAudioStream.." + mute + " teacher = " + isTeacherControl + " controlledRole = " + zM43554W + " isRaiseOperatorHands = " + this.f37254i0);
        if (!isTeacherControl && !mute && C11330m.m43457g() == 0 && C11330m.m43460j() == 1 && zM43554W && !this.f37254i0) {
            if (C11330m.m43455e() != 1) {
                m41925M9();
                return;
            } else if (!this.f37263l0) {
                Context context2 = this.f37229a;
                C6518a.m23606k(context2, context2.getString(C8207R.string.course_online_teacher_limited_voice)).m23618n(17, 0, 0).m23623s();
                return;
            }
        }
        if (C11330m.m43460j() == 1 && C11330m.m43457g() != 1 && C11330m.m43455e() != 0 && zM43554W && this.f37254i0 && mute && !isTeacherControl) {
            if (this.f37263l0) {
                this.f37245f0 = false;
                m42056c7(mute, m42029Z6(mute));
                return;
            } else {
                C6335d.m22919d().m23008u().mo22905d(f37123I1, "isApplyResult true, skip exit voice confirm");
                m42253y9(mute);
                return;
            }
        }
        int iM42029Z6 = m42029Z6(mute);
        m42056c7(mute, iM42029Z6);
        m42147ma(mute, iM42029Z6);
    }

    /* renamed from: ha */
    public final void m42103ha(final int join, final int out) {
        final String str;
        C6335d.m22919d().mo22905d(f37123I1, "------strikeMeetingTime--------join===" + join + "------out====" + out);
        if (!AccountManager.m97946E().m98013d0()) {
            return;
        }
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean == null) {
            str = "";
        } else {
            str = meetingBean.puid;
        }
        if (TextUtils.isEmpty(m41912L4())) {
            this.f37220V0.post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.a0
                @Override // java.lang.Runnable
                public final void run() {
                    LessonOnlineManager lessonOnlineManager = this.f38032a;
                    C32813c.m133430t(lessonOnlineManager.f37280r, lessonOnlineManager.m42017Y3(), str, join, out);
                }
            });
            return;
        }
        C26100f.m106618a(String.format(m41912L4() + "?puid=%s&meetcode=%s&meetid=%s&createid=%s&join=%d&out=%d", AccountManager.m97946E().m97969F().getPuid(), this.f37280r, Integer.valueOf(m42017Y3()), str, Integer.valueOf(join), Integer.valueOf(out)));
    }

    /* renamed from: i2 */
    public void m42104i2() {
        if (m42160o5()) {
            C6335d.m22919d().m23008u().mo22905d(f37123I1, "checkOrShowFloatWindow isInWaitTeacherPage,return");
            return;
        }
        if (m42151n5()) {
            C6335d.m22919d().m23008u().mo22905d(f37123I1, "checkOrShowFloatWindow isInWaitRoomPage,return");
            return;
        }
        if (!m41792q5()) {
            C6335d.m22919d().m23008u().mo22905d(f37123I1, "checkOrShowFloatWindow isRunning false,return");
            return;
        }
        if (this.f37285s1) {
            C6335d.m22919d().m23008u().mo22905d(f37123I1, "checkOrShowFloatWindow shown,return");
            return;
        }
        FloatWisdomView floatWisdomView = this.f37241e;
        if (floatWisdomView != null && floatWisdomView.isShown()) {
            C6335d.m22919d().m23008u().mo22905d(f37123I1, "checkOrShowFloatWindow mOnlineWisdomView shown,return");
            return;
        }
        FloatOnlineCourseView floatOnlineCourseView = this.f37238d;
        if ((floatOnlineCourseView != null && floatOnlineCourseView.isShown()) || !AccountManager.m97946E().m98013d0()) {
            C6335d.m22919d().m23008u().mo22905d(f37123I1, "checkOrShowFloatWindow onlineCourseView shown,return");
        } else {
            m42111i9();
        }
    }

    /* renamed from: ia */
    public final void m42112ia(int leavel) {
        C6335d.m22919d().mo22905d(f37123I1, "------strikeVoiceTime--------leavel===" + leavel);
        if (!AccountManager.m97946E().m98013d0()) {
            return;
        }
        if (TextUtils.isEmpty(m41928N4())) {
            C32813c.m133432v(this.f37280r, m42017Y3(), leavel);
            return;
        }
        C26100f.m106618a(String.format(m41928N4() + "?meetid=%d&meetcode=%s&puid=%s&level=%d", Integer.valueOf(m42017Y3()), this.f37280r, AccountManager.m97946E().m97969F().getPuid(), Integer.valueOf(leavel)));
    }

    /* renamed from: j6 */
    public boolean m42117j6(boolean mute, boolean isTeacherControl) {
        int iM42203t4;
        String str;
        C6335d.m22919d().mo22909i(f37123I1, "muteLocalVideo.." + mute + " " + isTeacherControl);
        if (!isTeacherControl && !mute && C11330m.m43458h() == 0 && C11330m.m43459i() == 1 && C11350s1.m43554W(AccountManager.m97946E().m97969F().getPuid()) && !m41732W3(this.f37229a).f37257j0) {
            if (C11330m.m43456f() != 1) {
                m41917L9();
                return false;
            }
            Context context = this.f37229a;
            C6518a.m23606k(context, context.getString(C8207R.string.course_online_teacher_unallow_open_all_video)).m23618n(17, 0, 0).m23623s();
            return false;
        }
        int iM42038a7 = m42038a7(mute);
        m42047b7(mute, iM42038a7);
        MeetRecordData meetRecordData = this.f37221W;
        if (meetRecordData != null && meetRecordData.mRecordData != null && this.f37209Q == null && this.f37284s0 != (iM42203t4 = m42203t4())) {
            this.f37284s0 = iM42203t4;
            String str2 = "";
            if (C11350s1.m43545A().m43569G() != null) {
                str2 = C11350s1.m43545A().m43569G().mUid + "";
            }
            if (TextUtils.isEmpty(str2)) {
                str = "0";
            } else {
                str = "1";
            }
            m42227va(str2, str);
        }
        if (iM42038a7 >= 0 && !mute) {
            this.f37220V0.removeMessages(f37133Q1);
            if (m42204t5()) {
                this.f37220V0.sendEmptyMessage(f37133Q1);
            }
        } else {
            this.f37220V0.removeMessages(f37133Q1);
        }
        if (iM42038a7 >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: j8 */
    public void m42119j8(boolean showHandupToast, boolean handup, long videoApplyTime) {
        JSONException jSONException;
        int i11;
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "sendOpenVideoMessage...");
        try {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            String name = AccountManager.m97946E().m97969F().getName();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (handup) {
                i11 = 1;
            } else {
                i11 = 2;
            }
            jSONObject2.put("action", i11);
            jSONObject2.put("puid", puid);
            jSONObject2.put("name", name);
            LessonGroupMember lessonGroupMemberM42053c4 = m42053c4(puid);
            if (lessonGroupMemberM42053c4 != null) {
                try {
                    jSONObject2.put(C14164z.f48667f, lessonGroupMemberM42053c4.getTaskGroupName());
                } catch (JSONException e11) {
                    jSONException = e11;
                    jSONException.printStackTrace();
                }
            }
            jSONObject2.put("videoApplyTime", videoApplyTime);
            jSONObject.put(C41201c.f149604w, jSONObject2);
            try {
                m42092g8(jSONObject.toString(), new C11050t1(handup, showHandupToast, lessonGroupMemberM42053c4, puid, name, videoApplyTime));
            } catch (JSONException e12) {
                e = e12;
                jSONException = e;
                jSONException.printStackTrace();
            }
        } catch (JSONException e13) {
            e = e13;
        }
    }

    /* renamed from: k2 */
    public final void m42122k2() {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "cleanLiveInfo...");
        this.f37177C1 = null;
        this.f37174B1 = null;
        this.f37303y1 = null;
        this.f37294v1 = false;
        this.f37297w1 = false;
        this.f37306z1 = null;
        this.f37171A1 = null;
        this.f37300x1 = null;
    }

    /* renamed from: k6 */
    public void m42126k6(final int uid) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(activityM30980n).m139873P(String.valueOf(uid));
            String name = "" + uid;
            if (contactPersonInfoM139873P != null) {
                name = contactPersonInfoM139873P.getName();
            }
            customerDialog.m24858C(String.format(activityM30980n.getString(C8207R.string.course_online_close_per_video), name));
            customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.s
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    this.f38495a.m42110i8(uid, "muteVideoPeer");
                }
            });
            customerDialog.m24862G(C8207R.string.cancel, null);
            customerDialog.show();
        }
    }

    /* renamed from: ka */
    public void m42130ka(SnapShotImage snapShotImage) {
        int i11;
        C32589a c32589aM132490f = C32589a.m132490f();
        String imgUrl = snapShotImage.getImgUrl();
        String checkUuid = snapShotImage.getCheckUuid();
        String strM41976T4 = m41976T4();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (snapShotImage.getUid() > C11350s1.f38502r) {
            i11 = 2;
        } else {
            i11 = 1;
        }
        c32589aM132490f.m132508s(imgUrl, checkUuid, strM41976T4, puid, i11).observeForever(new C10977h0(snapShotImage));
    }

    /* renamed from: l2 */
    public void m42131l2() {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "clearCourseOnLineListener");
        C3190c.m5487a("LessonOnlineManager_clearCourseOnLineListener");
        this.f37232b.clear();
        this.f37212R0 = 0;
    }

    /* renamed from: l6 */
    public void m42135l6(final int uid) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(activityM30980n).m139873P(String.valueOf(uid));
            String name = "" + uid;
            if (contactPersonInfoM139873P != null) {
                name = contactPersonInfoM139873P.getName();
            }
            customerDialog.m24858C(String.format(activityM30980n.getString(C8207R.string.course_online_close_per_mic), name));
            customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.x
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    this.f38941a.m42110i8(uid, "muteAudioPeer");
                }
            });
            customerDialog.m24862G(C8207R.string.cancel, null);
            customerDialog.show();
        }
    }

    /* renamed from: l9 */
    public void m42138l9() throws Resources.NotFoundException {
        int i11;
        MeetingBean meetingBeanM42159o4 = m41729V3().m42159o4();
        if (meetingBeanM42159o4 != null) {
            int i12 = meetingBeanM42159o4.type;
            if (i12 != 5) {
                if (i12 != 7) {
                    if (i12 != 8) {
                        i11 = C8207R.string.course_online_join_tip4;
                    } else {
                        i11 = C8207R.string.course_online_join_tip2;
                    }
                } else {
                    i11 = C8207R.string.course_online_join_tip3;
                }
            } else {
                i11 = C8207R.string.course_online_join_tip1;
            }
        } else {
            i11 = C8207R.string.course_online_join_tip4;
        }
        if (Build.VERSION.SDK_INT < 30) {
            C6518a.m23605j(this.f37229a.getApplicationContext(), i11).m23618n(17, 0, 0).m23623s();
            return;
        }
        Toast toastMakeText = Toast.makeText(this.f37229a.getApplicationContext(), i11, 1);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.show();
    }

    /* renamed from: m9 */
    public final void m42146m9(int errorCode, String msg) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, errorCode + " = showInitError = " + msg);
        m41823A5();
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            if (TextUtils.isEmpty(msg)) {
                customerDialog.m24858C(activityM30980n.getString(C8207R.string.course_online_init_failed) + "[" + errorCode + "]");
            } else {
                customerDialog.m24858C(msg + "[" + errorCode + "]");
            }
            customerDialog.m24867L(C8207R.string.close, new DialogInterfaceOnClickListenerC11035q4());
            customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC11041r4());
            customerDialog.show();
            return;
        }
        EventBus.getDefault().post(new C41393l());
    }

    /* renamed from: n5 */
    public final boolean m42151n5() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        boolean z11 = activityM30980n instanceof LesssonOnlineWaitingRoomActivitySw;
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "isInWaitRoomPage = " + z11 + "  isInLessonPage = " + (activityM30980n instanceof LesssonOnlineActivitySw));
        return z11;
    }

    /* renamed from: o2 */
    public void m42157o2(int uid) {
        int i11;
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = this.f37197K;
            if (customerDialog != null && customerDialog.isShowing()) {
                this.f37197K.dismiss();
                this.f37197K = null;
            }
            this.f37197K = new CustomerDialog(activityM30980n);
            int i12 = C11350s1.f38502r;
            if (uid > i12) {
                i11 = uid - i12;
            } else {
                i11 = uid;
            }
            ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(activityM30980n).m139873P(String.valueOf(i11));
            String name = "" + i11;
            if (contactPersonInfoM139873P != null) {
                name = contactPersonInfoM139873P.getName();
            }
            this.f37197K.m24858C(String.format(this.f37229a.getString(C8207R.string.course_online_close_per_share_screen), name));
            this.f37197K.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC11039r2(uid));
            this.f37197K.m24862G(C8207R.string.cancel, null);
            this.f37197K.show();
        }
    }

    /* renamed from: o5 */
    public final boolean m42160o5() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        boolean z11 = activityM30980n instanceof LesssonOnlineWaitingTeacherActivitySw;
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "isInWaitTeacherPage = " + z11 + "  isInLessonPage = " + (activityM30980n instanceof LesssonOnlineActivitySw));
        return z11;
    }

    /* renamed from: o6 */
    public boolean m42161o6() {
        MeetingBean meetingBeanM42159o4 = m41729V3().m42159o4();
        if (meetingBeanM42159o4 == null) {
            return false;
        }
        int i11 = meetingBeanM42159o4.type;
        if (i11 != 7 && i11 != 5 && i11 != 8) {
            return false;
        }
        return true;
    }

    /* renamed from: o7 */
    public void m42162o7(int result) {
        m41987U7(result);
    }

    /* renamed from: o8 */
    public void m42163o8(int uid, String type) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, uid + " = sendRefuseUnmutePeer..." + type);
        try {
            String name = AccountManager.m97946E().m97969F().getName();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", name);
            jSONObject2.put("type", type);
            jSONObject.put("refuseUnmutePeer", jSONObject2);
            m42110i8(uid, jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: o9 */
    public void m42164o9(String groupName, int moveAction) {
        int i11;
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerCountDownDialog customerCountDownDialog = new CustomerCountDownDialog(activityM30980n);
            if (moveAction == 1) {
                i11 = C8207R.string.course_online_join_immediate;
                customerCountDownDialog.m24813B(String.format(activityM30980n.getString(C8207R.string.course_online_move_group_tip), groupName));
            } else {
                i11 = C8207R.string.common_know;
                customerCountDownDialog.m24813B(String.format(activityM30980n.getString(C8207R.string.course_online_remove_group_tip), groupName));
            }
            customerCountDownDialog.m24825N(i11, new DialogInterfaceOnClickListenerC10998k3(), 3, 1);
            customerCountDownDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC11004l3(moveAction));
            customerCountDownDialog.show();
            return;
        }
        if (moveAction == 1) {
            m42069e3();
            return;
        }
        this.f37205O = null;
        this.f37209Q = null;
        m42109i7();
    }

    /* renamed from: p3 */
    public String m42167p3() {
        if (TextUtils.isEmpty(m41952Q4())) {
            return m42158o3();
        }
        return m41952Q4();
    }

    /* renamed from: p7 */
    public void m42171p7(int result) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "sendHandupScreenShareOperateMessage..." + result);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("operator", AccountManager.m97946E().m97969F().getPuid());
            jSONObject2.put("operatorName", AccountManager.m97946E().m97969F().getName());
            jSONObject2.put("result", result);
            jSONObject.put(C41201c.f149602u, jSONObject2);
            m42092g8(jSONObject.toString(), new C10940b2(result));
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22903b(f37123I1, "sendHandupScreenShareOperateMessage...catch = ", e11);
        }
    }

    /* renamed from: pa */
    public final void m42174pa() {
        int i11;
        MeetExtend meetExtend;
        int size = C11350s1.m43545A().m43573L().size();
        MeetingBean meetingBean = this.f37211R;
        if (meetingBean != null && (meetExtend = meetingBean.meetExtend) != null) {
            i11 = meetExtend.autoOpenRequestNum;
        } else {
            i11 = 500;
        }
        if (size >= i11) {
            this.f37263l0 = true;
        }
    }

    /* renamed from: q7 */
    public void m42179q7(int result) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "sendHandupVideoOperateMessage..." + result);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("operator", AccountManager.m97946E().m97969F().getPuid());
            jSONObject2.put("operatorName", AccountManager.m97946E().m97969F().getName());
            jSONObject2.put("result", result);
            jSONObject.put(C41201c.f149601t, jSONObject2);
            m42092g8(jSONObject.toString(), new C10933a2(result));
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22903b(f37123I1, "sendHandupVideoOperateMessage...catch = ", e11);
        }
    }

    /* renamed from: q9 */
    public void m42181q9(Context activity, View view, DialogInterface.OnDismissListener listener) {
        if (C11330m.m43459i() == 1) {
            m42190r9(activity, view, listener);
        }
    }

    /* renamed from: s6 */
    public void m42196s6(ContactPersonInfo info, InterfaceC0113c callback) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "onAgreeLinkLiveHost...");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", info.getShowName());
            jSONObject.put("qrcode", m42239x4());
            jSONObject.put("puid", info.getPuid());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("agreelinkLiveHost", jSONObject);
            m42048b8(jSONObject2.toString(), callback);
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22908e(f37123I1, (String) null, e11);
        }
    }

    /* renamed from: s7 */
    public void m42197s7() {
        try {
            m42215u7();
        } catch (Exception unused) {
        }
        m41859E7();
        m42206t7(false);
    }

    /* renamed from: s9 */
    public void m42199s9(Context activity, View view, DialogInterface.OnDismissListener listener) {
        C6335d.m22919d().mo22909i(f37123I1, "showMuteAllVoice = " + C11330m.m43460j());
        if (C11330m.m43460j() == 1) {
            m42173p9(activity, view, listener);
        }
    }

    /* renamed from: t4 */
    public final int m42203t4() {
        UserStatusData next;
        Iterator<UserStatusData> it = C11350s1.m43545A().m43573L().iterator();
        char c11 = 0;
        int i11 = 0;
        while (it.hasNext() && ((next = it.next()) == null || next.containStatus(1) || (i11 = i11 + 1) != 2)) {
        }
        if (C11350s1.m43545A().m43569G() != null) {
            c11 = 1;
        }
        if (i11 == 0 && c11 == 0) {
            return 1;
        }
        if (i11 == 0 && c11 > 0) {
            return 2;
        }
        if (i11 == 1 && c11 == 0) {
            return 3;
        }
        if (i11 > 0 && c11 > 0) {
            return 4;
        }
        if (i11 <= 1 || c11 != 0) {
            return 1;
        }
        return 5;
    }

    /* renamed from: t9 */
    public final void m42208t9() {
        Activity activityM30980n;
        UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(C11350s1.m43545A().f38513i);
        if (userStatusDataM43570I != null && !userStatusDataM43570I.containStatus(2) && (activityM30980n = C8104e.m30969l().m30980n()) != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            customerDialog.m24858C(activityM30980n.getString(C8207R.string.course_online_voice_been_muted));
            customerDialog.m24867L(C8207R.string.common_dialog_know, new DialogInterfaceOnClickListenerC11012n());
            customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC11018o());
            customerDialog.show();
        }
    }

    /* renamed from: ta */
    public void m42209ta(final String puid, final String action) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, action + " = updateMeetTeacher = " + puid);
        ((InterfaceC32814d) C35095f.m139223e("https://k.chaoxing.com/").m140461n(C32535s.a.f125887b).m140462o(InterfaceC32814d.class)).m133479s(m41976T4(), AccountManager.m97946E().m97969F().getPuid(), puid, action).observeForever(new Observer() { // from class: com.chaoxing.mobile.conferencesw.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LessonOnlineManager.m41758g(this.f38039a, action, puid, (C35109t) obj);
            }
        });
    }

    /* renamed from: u5 */
    public void m42213u5(String chatId) {
        if (TextUtils.isEmpty(chatId)) {
            return;
        }
        if (C8717g0.m33312u0(this.f37229a).m33358b1(chatId)) {
            C6335d.m22919d().m23008u().mo22909i(f37123I1, "joinChatGroup inGroup = " + chatId);
            return;
        }
        EMClient.getInstance().groupManager().asyncJoinGroup(chatId, new C11007m0(chatId));
    }

    /* renamed from: u6 */
    public final void m42214u6(String memberPuid) {
        MeetRole meetRoleM43547D = C11350s1.m43547D(memberPuid);
        if (meetRoleM43547D == MeetRole.SPECTATOR) {
            m42232w6();
            return;
        }
        if (meetRoleM43547D == MeetRole.STUDENT) {
            m42223v6();
            return;
        }
        C6335d.m22919d().m23008u().mo22907e(f37123I1, "onCancelAssistantRole error = " + memberPuid);
    }

    /* renamed from: u8 */
    public final void m42216u8(String violationIdStr) {
        C32589a.m132490f().m132506p(AccountManager.m97946E().m97969F().getPuid(), violationIdStr).observeForever(new C10999k4());
    }

    /* renamed from: u9 */
    public final void m42217u9(final String s11) {
        String showName;
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(this.f37229a).m139873P(s11);
            if (contactPersonInfoM139873P != null) {
                showName = contactPersonInfoM139873P.getShowName();
            } else {
                showName = s11;
            }
            customerDialog.m24858C(showName.concat(this.f37229a.getString(C8207R.string.course_online_teacher_open_voice_tip)));
            customerDialog.m24867L(C8207R.string.validate_listview_Accept, new DialogInterfaceOnClickListenerC10963e4());
            customerDialog.m24862G(C8207R.string.validate_listview_Refuse, new DialogInterfaceOnClickListenerC10969f4(s11));
            customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC10975g4());
            customerDialog.show();
        }
    }

    /* renamed from: v9 */
    public final void m42226v9() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            customerDialog.m24858C(this.f37229a.getString(C8207R.string.course_online_voice_allow_by_teacher));
            customerDialog.m24867L(C8207R.string.course_online_unmute_voice, new DialogInterfaceOnClickListenerC10986i3());
            customerDialog.m24862G(C8207R.string.cancel, null);
            customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC10992j3());
            customerDialog.show();
        }
    }

    /* renamed from: w9 */
    public final void m42235w9(String s11) {
        String showName;
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(this.f37229a).m139873P(s11);
            if (contactPersonInfoM139873P != null) {
                showName = contactPersonInfoM139873P.getShowName();
            } else {
                showName = s11;
            }
            customerDialog.m24858C(showName.concat(this.f37229a.getString(C8207R.string.course_online_teacher_open_video_tip)));
            customerDialog.m24867L(C8207R.string.validate_listview_Accept, new DialogInterfaceOnClickListenerC10981h4());
            customerDialog.m24862G(C8207R.string.validate_listview_Refuse, new DialogInterfaceOnClickListenerC10987i4(s11));
            customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC10993j4());
            customerDialog.show();
        }
    }

    /* renamed from: x6 */
    public final void m42241x6(String memberPuid) {
        if (m42202t3() == 3) {
            m41913L5(true, 0, -1L, -1);
        }
    }

    /* renamed from: x9 */
    public final void m42244x9() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            customerDialog.m24858C(this.f37229a.getString(C8207R.string.course_online_video_allow_by_teacher));
            customerDialog.m24867L(C8207R.string.course_online_open_video, new DialogInterfaceOnClickListenerC10968f3());
            customerDialog.m24862G(C8207R.string.cancel, null);
            customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC10974g3());
            customerDialog.show();
        }
    }

    /* renamed from: y6 */
    public void m42250y6(ContactPersonInfo info, InterfaceC0113c callback) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "endLinkLive...");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", info.getShowName());
            jSONObject.put("qrcode", m42239x4());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("endLinkLive", jSONObject);
            m42057c8(Integer.valueOf(info.getPuid()).intValue(), jSONObject2.toString(), callback);
        } catch (Exception e11) {
            e11.printStackTrace();
            C6335d.m22919d().m23008u().mo22908e(f37123I1, (String) null, e11);
        }
    }

    /* renamed from: y7 */
    public void m42251y7(int uid) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            String showName = uid + "";
            ContactPersonInfo contactPersonInfoM139873P = C35189c.m139842N(this.f37229a).m139873P(showName);
            if (contactPersonInfoM139873P != null) {
                showName = contactPersonInfoM139873P.getShowName();
            }
            customerDialog.m24858C(String.format(this.f37229a.getString(C8207R.string.course_online_remove_people_tip), showName));
            View viewInflate = LayoutInflater.from(activityM30980n).inflate(C8207R.layout.layout_checkbox_textview, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C8207R.id.tvTips)).setText(C8207R.string.course_online_kick_member_dialog_tip);
            CheckBox checkBox = (CheckBox) viewInflate.findViewById(C8207R.id.f26735cb);
            customerDialog.m24870i(viewInflate);
            customerDialog.m24867L(C8207R.string.course_online_remove_class, new DialogInterfaceOnClickListenerC11057u2(uid, checkBox));
            customerDialog.m24862G(C8207R.string.cancel, null);
            customerDialog.show();
        }
    }

    /* renamed from: y9 */
    public final void m42253y9(boolean mute) {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            customerDialog.m24858C(this.f37229a.getString(C8207R.string.course_online_exit_voice_tip));
            customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC11068w1());
            customerDialog.m24867L(C8207R.string.course_online_exit_voice, new DialogInterfaceOnClickListenerC11074x1(mute)).show();
        }
    }

    /* renamed from: z3 */
    public final int m42256z3(View view, Window window) {
        View decorView = window.getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = decorView.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return (iArr[1] - measuredHeight) - C6515e.m23599d(this.f37229a);
    }

    /* renamed from: z8 */
    public void m42261z8(AudioSpeakModel model) {
        C6335d.m22919d().m23008u().mo22909i(f37123I1, "setAudioSpeakModel...");
        C11335n1 c11335n1 = this.f37242e0;
        if (c11335n1 != null) {
            c11335n1.m43508h(model);
        }
    }

    /* renamed from: z9 */
    public final void m42262z9() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            m41934O2();
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            this.f37281r0 = customerDialog;
            customerDialog.setCancelable(false);
            this.f37281r0.setCanceledOnTouchOutside(false);
            this.f37281r0.m24858C(this.f37229a.getString(C8207R.string.course_online_reconnect_timeout_tip));
            this.f37281r0.m24867L(C8207R.string.common_dialog_know, new DialogInterfaceOnClickListenerC11000l());
            PopupWindow popupWindow = this.f37186F1;
            if (popupWindow != null) {
                try {
                    popupWindow.dismiss();
                    this.f37186F1 = null;
                } catch (Exception unused) {
                }
            }
            this.f37281r0.show();
            return;
        }
        m41823A5();
        EventBus.getDefault().post(new C41393l());
    }

    /* renamed from: k8 */
    public void m42128k8(int result) {
    }

    /* renamed from: H6 */
    public final void m41882H6(int uid, JSONObject joOperate) {
    }

    /* renamed from: n8 */
    public void m42154n8(int recordStatus, int uid) {
    }
}
