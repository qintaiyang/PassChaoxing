package com.chaoxing.mobile.chat.p217ui;

import af.C0134a;
import af.C0139f;
import android.R;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import bw.C3030c;
import com.alibaba.android.arouter.launcher.C3731a;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.camera.JCameraView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.libhtmleditor.bean.C7677a;
import com.chaoxing.libhtmleditor.bean.C7678b;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.AttShareTeacherScreenData;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttChatMessage;
import com.chaoxing.mobile.attachment.model.AttShareTeacherScreen;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.chat.C8559a;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.C8623i;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ChatLiveInfo2;
import com.chaoxing.mobile.chat.ChatLiveList;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.InterfaceC8612c;
import com.chaoxing.mobile.chat.PopupItemButton;
import com.chaoxing.mobile.chat.bean.AnswerInfoBean;
import com.chaoxing.mobile.chat.bean.ChatAppBean;
import com.chaoxing.mobile.chat.bean.ChatGroupPublicBean;
import com.chaoxing.mobile.chat.bean.ChatMessageBody;
import com.chaoxing.mobile.chat.bean.ChatMsgBody;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.bean.EmMessage;
import com.chaoxing.mobile.chat.bean.ExpressionInfo;
import com.chaoxing.mobile.chat.bean.GroupChatInfo;
import com.chaoxing.mobile.chat.bean.MessageForwardInfo;
import com.chaoxing.mobile.chat.bean.MsgMarkInfo;
import com.chaoxing.mobile.chat.bean.MsgReadUsers;
import com.chaoxing.mobile.chat.bean.VoiceToTextCacheBean;
import com.chaoxing.mobile.chat.bean.VoiceToTextResult;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8715f3;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8722h0;
import com.chaoxing.mobile.chat.manager.C8744l2;
import com.chaoxing.mobile.chat.manager.C8750m3;
import com.chaoxing.mobile.chat.manager.C8754n2;
import com.chaoxing.mobile.chat.manager.C8761p;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8773r1;
import com.chaoxing.mobile.chat.manager.C8775r3;
import com.chaoxing.mobile.chat.manager.C8784t2;
import com.chaoxing.mobile.chat.manager.C8794v2;
import com.chaoxing.mobile.chat.manager.C8799w2;
import com.chaoxing.mobile.chat.manager.C8815z3;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.C9874d4;
import com.chaoxing.mobile.chat.p217ui.ChatFooterFragment;
import com.chaoxing.mobile.chat.p217ui.ChattingFragment;
import com.chaoxing.mobile.chat.util.C10006b0;
import com.chaoxing.mobile.chat.util.C10007c;
import com.chaoxing.mobile.chat.util.C10008c0;
import com.chaoxing.mobile.chat.util.C10009d;
import com.chaoxing.mobile.chat.util.C10010d0;
import com.chaoxing.mobile.chat.util.C10011e;
import com.chaoxing.mobile.chat.util.C10013f;
import com.chaoxing.mobile.chat.util.C10014f0;
import com.chaoxing.mobile.chat.util.C10026l0;
import com.chaoxing.mobile.chat.util.C10030o;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.chat.util.LogcatUtils;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.chat.viewmodel.ChattingViewModel;
import com.chaoxing.mobile.chat.widget.C10209f;
import com.chaoxing.mobile.chat.widget.C10217h;
import com.chaoxing.mobile.chat.widget.C10234p0;
import com.chaoxing.mobile.chat.widget.C10236q0;
import com.chaoxing.mobile.chat.widget.ChatRecordListView;
import com.chaoxing.mobile.chat.widget.GroupPublicDialog;
import com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10202c;
import com.chaoxing.mobile.chat.widget.VoiceRcdWindow;
import com.chaoxing.mobile.chat.widget.textview.C10245a;
import com.chaoxing.mobile.chat.widget.textview.SelectTextEvent;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardActivity;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.live.C16621d3;
import com.chaoxing.mobile.live.C16622e;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.live.LiveException;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.login.model.AttentionState;
import com.chaoxing.mobile.login.personalInfo.C16823a;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.main.branch.model.UserUnit;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.meeting.C17143j;
import com.chaoxing.mobile.meeting.InterfaceC17139f;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.MyClassListFragment;
import com.chaoxing.mobile.note.util.C18585c;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.notify.p239ui.TopicDiscussionActivity;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.rklive.C21727k1;
import com.chaoxing.mobile.study.util.C22672a;
import com.chaoxing.mobile.util.C22758b;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.AutoSizeTextView;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.record.C23912c;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24199o;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.chaoxing.study.screencast.view.ScreenCastController;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMMessageListener;
import com.hyphenate.chat.EMChatManager;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMFileMessageBody;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessageBody;
import com.hyphenate.chat.EMMessagePinInfo;
import com.hyphenate.chat.EMNormalFileMessageBody;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.chat.EMVoiceMessageBody;
import com.hyphenate.chat.EmConversationCache;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import de.C32518b;
import de.C32535s;
import hk.C33665n;
import ie.C33959e;
import ie.C33960f;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import l30.C37316a;
import ne.C37913i;
import ne.C37914j;
import ne.InterfaceC37924t;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a4.InterfaceC0070f;
import p006a5.C0096f;
import p010a9.InterfaceC0113c;
import p047bk.C2986a;
import p1028vv.C40808a;
import p1028vv.C40809b;
import p1028vv.C40810c;
import p1063wv.C41243d;
import p1082xd.C41380a;
import p1144z3.AbstractC41861n;
import p1156zg.C41939h;
import p20.C38875b;
import p20.C38876c;
import p514df.C32542c;
import p514df.C32544d;
import p514df.C32545d0;
import p514df.C32553h0;
import p514df.C32557j0;
import p514df.C32559k0;
import p514df.C32561l0;
import p514df.C32564n;
import p514df.C32568p;
import p514df.C32569p0;
import p514df.C32576t;
import p514df.C32580v;
import p514df.C32581v0;
import p514df.C32586y;
import p514df.C32587y0;
import p514df.C32588z;
import p540e9.C32778a;
import p584ft.C33147g;
import p624he.C33627c;
import p629hj.C33643f;
import p638hy.C33720e;
import p693js.C35189c;
import p716kf.C35305a;
import p723ks.C37263h;
import p740le.C37442g;
import p744lj.InterfaceC37470d;
import p878q9.C39258a;
import p878q9.C39260c;
import p878q9.C39261d;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p987uf.C40506e;
import r40.InterfaceC39432g;
import re.C39511a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import tf.C40279a;
import tg.C40304w;
import tj.C40307a;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChattingFragment extends BaseFragment2 implements View.OnClickListener, InterfaceC9915k3, EMCallBack, InterfaceC9993y3, AbsListView.OnScrollListener, C8775r3.m, ChatFooterFragment.InterfaceC8843n, SensorEventListener, C8799w2.g, InterfaceC8612c {

    /* renamed from: B1 */
    public static final String f30529B1 = "ChattingFragment";

    /* renamed from: C1 */
    public static final int f30530C1 = 65313;

    /* renamed from: D1 */
    public static final int f30531D1 = 65314;

    /* renamed from: E1 */
    public static final int f30532E1 = 65315;

    /* renamed from: F1 */
    public static final int f30533F1 = 65316;

    /* renamed from: G1 */
    public static final int f30534G1 = 65317;

    /* renamed from: H1 */
    public static final int f30535H1 = 65318;

    /* renamed from: I1 */
    public static final int f30536I1 = 65319;

    /* renamed from: J1 */
    public static final int f30537J1 = 65320;

    /* renamed from: K1 */
    public static final int f30538K1 = 65321;

    /* renamed from: L1 */
    public static final int f30539L1 = 65328;

    /* renamed from: M1 */
    public static final int f30540M1 = 65337;

    /* renamed from: N1 */
    public static final int f30541N1 = 65346;

    /* renamed from: O1 */
    public static final int f30542O1 = 65348;

    /* renamed from: P1 */
    public static final int f30543P1 = 65350;

    /* renamed from: Q1 */
    public static final int f30544Q1 = 65353;

    /* renamed from: R1 */
    public static final int f30545R1 = 65360;

    /* renamed from: S1 */
    public static final int f30546S1 = 65361;

    /* renamed from: T1 */
    public static final int f30547T1 = 65331;

    /* renamed from: U1 */
    public static final int f30548U1 = 65362;

    /* renamed from: V1 */
    public static final int f30549V1 = 65363;

    /* renamed from: W1 */
    public static final int f30550W1 = 65364;

    /* renamed from: X1 */
    public static final int f30551X1 = 65365;

    /* renamed from: Y1 */
    public static final int f30552Y1 = 65366;

    /* renamed from: Z1 */
    public static final int f30553Z1 = 65367;

    /* renamed from: a2 */
    public static boolean f30554a2 = false;

    /* renamed from: b2 */
    public static final int f30555b2 = 21;

    /* renamed from: c2 */
    public static final int f30556c2 = 360;

    /* renamed from: d2 */
    public static Executor f30557d2 = C10881c.m41487g();

    /* renamed from: e2 */
    public static final String f30558e2 = "sp_live_imgroup_id";

    /* renamed from: f2 */
    public static final String f30559f2 = "sp_live_anchor_id";

    /* renamed from: g2 */
    public static final String f30560g2 = "sp_live_chat_id";

    /* renamed from: h2 */
    public static final String f30561h2 = "sp_live_info";

    /* renamed from: i2 */
    public static final String f30562i2 = "sp_live_course_info";

    /* renamed from: j2 */
    public static final String f30563j2 = "voiceToTextShowIfValid";

    /* renamed from: k2 */
    public static final String f30564k2 = "NO_VALID";

    /* renamed from: l2 */
    public static final String f30565l2 = "RESET";

    /* renamed from: m2 */
    public static final int f30566m2 = 65284;

    /* renamed from: n2 */
    public static final int f30567n2 = 65285;

    /* renamed from: o2 */
    public static final int f30568o2 = 16529;

    /* renamed from: B */
    public C23912c f30571B;

    /* renamed from: C */
    public Button f30572C;

    /* renamed from: D */
    public Button f30574D;

    /* renamed from: E */
    public View f30575E;

    /* renamed from: F */
    public View f30576F;

    /* renamed from: G */
    public TextView f30577G;

    /* renamed from: H */
    public SharedPreferences f30578H;

    /* renamed from: I */
    public C9874d4 f30579I;

    /* renamed from: J */
    public View f30580J;

    /* renamed from: K */
    public View f30581K;

    /* renamed from: L */
    public C10234p0 f30582L;

    /* renamed from: M */
    public C10236q0 f30583M;

    /* renamed from: O */
    public C35189c f30585O;

    /* renamed from: P */
    public C22758b f30586P;

    /* renamed from: P0 */
    public ChatRecordManager f30587P0;

    /* renamed from: Q */
    public C8754n2 f30588Q;

    /* renamed from: R */
    public List<String> f30589R;

    /* renamed from: S */
    public List<String> f30590S;

    /* renamed from: T */
    public C8768q1 f30591T;

    /* renamed from: U */
    public boolean f30592U;

    /* renamed from: W0 */
    public C8744l2 f30596W0;

    /* renamed from: X */
    public int f30597X;

    /* renamed from: X0 */
    public C10217h f30598X0;

    /* renamed from: Y0 */
    public EmConversationCache f30600Y0;

    /* renamed from: Z */
    public C8784t2 f30601Z;

    /* renamed from: Z0 */
    public AudioManager f30602Z0;

    /* renamed from: a0 */
    public C8717g0 f30603a0;

    /* renamed from: a1 */
    public SensorManager f30604a1;

    /* renamed from: b1 */
    public Sensor f30606b1;

    /* renamed from: e1 */
    public boolean f30610e1;

    /* renamed from: f1 */
    public ViewGroup f30611f1;

    /* renamed from: g1 */
    public TextView f30612g1;

    /* renamed from: h1 */
    public TextView f30613h1;

    /* renamed from: i1 */
    public TextView f30615i1;

    /* renamed from: j */
    public View f30616j;

    /* renamed from: j1 */
    public ScreenCastController f30617j1;

    /* renamed from: k */
    public TextView f30618k;

    /* renamed from: k1 */
    public C38876c f30619k1;

    /* renamed from: l */
    public AutoSizeTextView f30620l;

    /* renamed from: l1 */
    public ViewGroup f30621l1;

    /* renamed from: m */
    public TextView f30622m;

    /* renamed from: m1 */
    public ViewGroup f30623m1;

    /* renamed from: n */
    public ChatRecordListView f30624n;

    /* renamed from: n1 */
    public TextView f30625n1;

    /* renamed from: o */
    public TextView f30626o;

    /* renamed from: o1 */
    public TextView f30627o1;

    /* renamed from: p */
    public TextView f30628p;

    /* renamed from: p1 */
    public String f30629p1;

    /* renamed from: q1 */
    public View f30631q1;

    /* renamed from: r */
    public ViewGroup f30632r;

    /* renamed from: r1 */
    public String f30633r1;

    /* renamed from: s */
    public Button f30634s;

    /* renamed from: s1 */
    public boolean f30635s1;

    /* renamed from: t */
    public ContactPersonInfo f30636t;

    /* renamed from: t1 */
    public boolean f30637t1;

    /* renamed from: u */
    public C0139f f30638u;

    /* renamed from: u1 */
    public boolean f30639u1;

    /* renamed from: v */
    public String f30640v;

    /* renamed from: v1 */
    public ChattingViewModel f30641v1;

    /* renamed from: w */
    public C9927n f30642w;

    /* renamed from: w1 */
    public InterfaceC9144k3 f30643w1;

    /* renamed from: x */
    public EMConversation f30644x;

    /* renamed from: y */
    public VoiceRcdWindow f30646y;

    /* renamed from: i */
    public boolean f30614i = false;

    /* renamed from: q */
    public ChatFooterFragment f30630q = new ChatFooterFragment();

    /* renamed from: z */
    public int f30648z = 0;

    /* renamed from: A */
    public int f30569A = 0;

    /* renamed from: N */
    public Handler f30584N = new Handler();

    /* renamed from: V */
    public Handler f30593V = new HandlerC9203z();

    /* renamed from: W */
    public Handler f30595W = new HandlerC9154m3(this, null);

    /* renamed from: Y */
    public ExecutorService f30599Y = Executors.newFixedThreadPool(3);

    /* renamed from: b0 */
    public boolean f30605b0 = true;

    /* renamed from: c0 */
    public boolean f30607c0 = false;

    /* renamed from: C0 */
    public boolean f30573C0 = false;

    /* renamed from: V0 */
    public List<C8559a> f30594V0 = new ArrayList();

    /* renamed from: c1 */
    public long f30608c1 = System.currentTimeMillis();

    /* renamed from: d1 */
    public int f30609d1 = 0;

    /* renamed from: x1 */
    public EMMessageListener f30645x1 = new C9200y0();

    /* renamed from: y1 */
    public C21592x.a f30647y1 = new C9092a1();

    /* renamed from: z1 */
    public C14123t.a f30649z1 = new C9097b1();

    /* renamed from: A1 */
    public BroadcastReceiver f30570A1 = new C9145l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$a */
    public class C9090a implements InterfaceC39432g<Boolean> {
        public C9090a() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean aBoolean) throws Exception {
            if (aBoolean.booleanValue()) {
                try {
                    ChattingFragment.this.f30602Z0.requestAudioFocus(null, 3, 2);
                    C23912c c23912c = ChattingFragment.this.f30571B;
                    ChattingFragment chattingFragment = ChattingFragment.this;
                    c23912c.m97454k(null, chattingFragment.f30640v, chattingFragment.getContext(), 3, 1, 8000, 64);
                    return;
                } catch (Exception unused) {
                    ChattingFragment.this.f30646y.setCancelRecord(true);
                    ChattingFragment.this.m35430Hb();
                    C6518a.m23606k(ChattingFragment.this.getContext(), "请检查是否开启录音权限!").m23623s();
                    return;
                }
            }
            C6518a.m23606k(ChattingFragment.this.getContext(), ChattingFragment.this.getResources().getString(C25727R.string.public_permission_record_audio)).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$a0 */
    public class C9091a0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f30651a;

        /* renamed from: b */
        public final /* synthetic */ String f30652b;

        /* renamed from: c */
        public final /* synthetic */ String f30653c;

        public C9091a0(final String val$name, final String val$imUsername, final String val$avatarUrl) {
            this.f30651a = val$name;
            this.f30652b = val$imUsername;
            this.f30653c = val$avatarUrl;
        }

        /* renamed from: a */
        public Void m35698a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingFragment.this.f30585O.m139921w0(this.f30651a, this.f30652b, this.f30653c);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35698a = m35698a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35698a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$a1 */
    public class C9092a1 implements C21592x.a {
        public C9092a1() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            ChattingFragment.this.m35545je(selectedResource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$a2 */
    public class ViewOnClickListenerC9093a2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30656a;

        public ViewOnClickListenerC9093a2(final EMMessage val$emMessage) {
            this.f30656a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            boolean zMo35620Lc = ChattingFragment.this.mo35620Lc();
            if (!ChattingFragment.this.f30614i || this.f30656a.direct() == EMMessage.Direct.SEND) {
                ChattingFragment.this.m35530ff(this.f30656a);
                ChattingFragment.this.f30587P0.m32692h1();
            } else if (zMo35620Lc || ChattingFragment.this.m35495Va(this.f30656a)) {
                ChattingFragment.this.m35446Ke(this.f30656a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$a3 */
    public class C9094a3 implements InterfaceC40499d<File> {
        public C9094a3() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            ChattingFragment.this.f30575E.setVisibility(8);
            if (file == null || !file.isFile()) {
                C6518a.m23606k(ChattingFragment.this.getContext(), "保存失败！").m23623s();
            } else {
                ChattingFragment.this.m35459Nd(file);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChattingFragment.this.f30575E.setVisibility(8);
            C6518a.m23606k(ChattingFragment.this.getContext(), "保存失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$b */
    public class RunnableC9095b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9095b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingFragment.this.f30630q.m34533ha();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$b0 */
    public class ViewOnTouchListenerC9096b0 implements View.OnTouchListener {
        public ViewOnTouchListenerC9096b0() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0) {
                ChattingFragment.this.f30630q.m34520R9();
                C10245a.m39087b().m39088a(new SelectTextEvent("dismissAllIns"));
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$b1 */
    public class C9097b1 implements C14123t.a {
        public C9097b1() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedGroup);
            selectedGroup.clear();
            ChattingFragment.this.m35501Xd(arrayList);
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            C7677a c7677aM29013g;
            C7678b c7678bM29038g = C7678b.m29038g();
            if (c7678bM29038g != null && c7678bM29038g.m29048m() > 0) {
                for (int i11 = 0; i11 < c7678bM29038g.m29048m(); i11++) {
                    Parcelable parcelable = (Parcelable) c7678bM29038g.m29042f(i11);
                    if (parcelable instanceof Group) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((Group) parcelable);
                        selectedGroup.clear();
                        ChattingFragment.this.m35501Xd(arrayList);
                    }
                    if ((parcelable instanceof TopicFolder) && (c7677aM29013g = C7677a.m29013g()) != null && c7677aM29013g.m29023m() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i12 = 0; i12 < c7677aM29013g.m29023m(); i12++) {
                            arrayList2.add((Group) c7677aM29013g.m29017f(i12));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((TopicFolder) parcelable);
                        selectedFolder.clear();
                        ChattingFragment.this.m35416Ec(arrayList3, arrayList2);
                    }
                    if (parcelable instanceof Topic) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add((Topic) parcelable);
                        selectedTopic.clear();
                        ChattingFragment.this.m35422Fc(arrayList4);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$b2 */
    public class ViewOnClickListenerC9098b2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30661a;

        public ViewOnClickListenerC9098b2(final EMMessage val$emMessage) {
            this.f30661a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingFragment.this.mo32481Y7(this.f30661a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$b3 */
    public class C9099b3 implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30663a;

        public C9099b3(final EMMessage val$emMessage) {
            this.f30663a = val$emMessage;
        }

        /* renamed from: a */
        public File m35700a() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) this.f30663a.getBody();
            if (TextUtils.isEmpty(eMImageMessageBody.getLocalUrl())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            File file = new File(eMImageMessageBody.getLocalUrl());
            if (file.isFile()) {
                File fileM35405Cd = ChattingFragment.this.m35405Cd(file);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return fileM35405Cd;
            }
            String remoteUrl = eMImageMessageBody.getRemoteUrl();
            File file2 = new File(C3030c.m4697f(remoteUrl));
            if (file2.isFile()) {
                File fileM35405Cd2 = ChattingFragment.this.m35405Cd(file2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return fileM35405Cd2;
            }
            try {
                File file3 = ComponentCallbacks2C5403c.m17354E(ChattingFragment.this.getContext()).load(remoteUrl).m17534a1(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                if (file3 != null && file3.isFile()) {
                    if (file3.renameTo(file2)) {
                        File fileM35405Cd3 = ChattingFragment.this.m35405Cd(file2);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return fileM35405Cd3;
                    }
                    File fileM35405Cd4 = ChattingFragment.this.m35405Cd(file3);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return fileM35405Cd4;
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            } catch (ExecutionException e12) {
                e12.printStackTrace();
            }
            File fileM35405Cd5 = ChattingFragment.this.m35405Cd(new File(eMImageMessageBody.thumbnailLocalPath()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM35405Cd5;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM35700a = m35700a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM35700a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$c */
    public class DialogInterfaceOnClickListenerC9100c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9100c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$c0 */
    public class C9101c0 implements ChatRecordListView.InterfaceC10091a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$c0$a */
        public class a implements InterfaceC40499d<Boolean> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(Boolean aBoolean) {
                ChattingFragment.this.f30624n.m38501j();
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$c0$b */
        public class b implements InterfaceC40498c<Boolean> {
            public b() {
            }

            /* renamed from: a */
            public Boolean m35702a() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!ChattingFragment.this.f30587P0.m32680a0(false)) {
                    Boolean bool = Boolean.FALSE;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return bool;
                }
                SystemClock.sleep(200L);
                ChattingFragment.this.f30587P0.m32678Z0();
                ChattingFragment.this.f30587P0.m32681a1();
                SystemClock.sleep(500L);
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ Boolean doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Boolean boolM35702a = m35702a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolM35702a;
            }
        }

        public C9101c0() {
        }

        @Override // com.chaoxing.mobile.chat.widget.ChatRecordListView.InterfaceC10091a
        public void onRefresh() {
            C40496a.m164887c().m31224b(new b(), ChattingFragment.this.f30599Y).mo31205b(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$c1 */
    public class C9102c1 implements InterfaceC0113c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f30669a;

        /* renamed from: b */
        public final /* synthetic */ boolean f30670b;

        public C9102c1(final boolean val$isMyAttent, final boolean val$isAttentMe) {
            this.f30669a = val$isMyAttent;
            this.f30670b = val$isAttentMe;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "startVoiceCall..onFailed = " + msg);
            ChattingFragment.this.m35593wd(this.f30669a, this.f30670b);
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean data) {
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "startVoiceCall..onSuccess = " + data);
            if (!data.booleanValue()) {
                ChattingFragment.this.m35593wd(this.f30669a, this.f30670b);
                return;
            }
            Context context = ChattingFragment.this.getContext();
            ChattingFragment chattingFragment = ChattingFragment.this;
            C10007c.m38182a(context, chattingFragment.f30640v, chattingFragment.f30636t);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$c2 */
    public class ViewOnClickListenerC9103c2 implements View.OnClickListener {
        public ViewOnClickListenerC9103c2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingFragment.this.f30583M.f34656a.setVisibility(8);
            ChattingFragment.this.f30639u1 = true;
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$c3 */
    public class C9104c3 implements InterfaceC40499d<File> {
        public C9104c3() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            ChattingFragment.this.f30575E.setVisibility(8);
            if (file == null || !file.isFile()) {
                C6518a.m23606k(ChattingFragment.this.getContext(), "保存失败！").m23623s();
            } else {
                ChattingFragment.this.m35459Nd(file);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChattingFragment.this.f30575E.setVisibility(8);
            C6518a.m23606k(ChattingFragment.this.getContext(), "保存失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$d */
    public class C9105d implements InterfaceC40499d<Void> {
        public C9105d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            if (C26119y.m106919e0(ChattingFragment.this.getContext())) {
                return;
            }
            ChattingFragment.this.f30575E.setVisibility(8);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChattingFragment.this.f30575E.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$d0 */
    public class RunnableC9106d0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9106d0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingFragment.this.f30624n.setOnPause(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$d1 */
    public class C9107d1 implements InterfaceC0113c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ int f30675a;

        /* renamed from: b */
        public final /* synthetic */ int f30676b;

        /* renamed from: c */
        public final /* synthetic */ boolean f30677c;

        /* renamed from: d */
        public final /* synthetic */ boolean f30678d;

        public C9107d1(final int val$tipMsg, final int val$btnMsg, final boolean val$isMyAttent, final boolean val$isAttentMe) {
            this.f30675a = val$tipMsg;
            this.f30676b = val$btnMsg;
            this.f30677c = val$isMyAttent;
            this.f30678d = val$isAttentMe;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().m23008u().mo22907e(ChattingFragment.f30529B1, "code = " + code + "; msg = " + msg);
            ChattingFragment.this.m35603ye(this.f30675a, this.f30676b, this.f30677c, this.f30678d);
            C6784m.m24779o(ChattingFragment.this.f30575E, false);
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean data) {
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "postCallToAttentionState..onSuccess = " + data);
            if (!data.booleanValue()) {
                ChattingFragment.this.m35603ye(this.f30675a, this.f30676b, this.f30677c, false);
            } else {
                Context context = ChattingFragment.this.getContext();
                ChattingFragment chattingFragment = ChattingFragment.this;
                C10007c.m38182a(context, chattingFragment.f30640v, chattingFragment.f30636t);
            }
            C6784m.m24779o(ChattingFragment.this.f30575E, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$d2 */
    public class ViewOnClickListenerC9108d2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30680a;

        public ViewOnClickListenerC9108d2(final EMMessage val$emMessage) {
            this.f30680a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingFragment.this.mo32496u8(this.f30680a, true, false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$d3 */
    public class C9109d3 implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30682a;

        public C9109d3(final EMMessage val$emMessage) {
            this.f30682a = val$emMessage;
        }

        /* renamed from: a */
        public File m35707a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) this.f30682a.getBody();
            if (this.f30682a.direct() == EMMessage.Direct.SEND) {
                File fileM35411Dd = ChattingFragment.this.m35411Dd(new File(eMVoiceMessageBody.getLocalUrl()));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return fileM35411Dd;
            }
            if (this.f30682a.status() == EMMessage.Status.SUCCESS) {
                File file = new File(eMVoiceMessageBody.getLocalUrl());
                if (file.exists() && file.isFile()) {
                    File fileM35411Dd2 = ChattingFragment.this.m35411Dd(new File(eMVoiceMessageBody.getLocalUrl()));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return fileM35411Dd2;
                }
                System.err.println("file not exist");
            } else {
                if (this.f30682a.status() == EMMessage.Status.FAIL) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            C10209f.m38994b(this.f30682a);
            File file2 = new File(eMVoiceMessageBody.getLocalUrl());
            if (file2.exists() && file2.isFile()) {
                File fileM35411Dd3 = ChattingFragment.this.m35411Dd(new File(eMVoiceMessageBody.getLocalUrl()));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return fileM35411Dd3;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM35707a = m35707a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM35707a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$e */
    public class C9110e implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30684a;

        /* renamed from: b */
        public final /* synthetic */ boolean f30685b;

        /* renamed from: c */
        public final /* synthetic */ boolean f30686c;

        public C9110e(final EMMessage val$curMessage, final boolean val$edit, final boolean val$isReplay) {
            this.f30684a = val$curMessage;
            this.f30685b = val$edit;
            this.f30686c = val$isReplay;
        }

        /* renamed from: a */
        public Void m35708a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingFragment.this.f30587P0.m32654Q1(this.f30684a, this.f30685b, this.f30686c);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35708a = m35708a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35708a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$e0 */
    public class C9111e0 implements Observer<C32518b<TData<ChatGroupPublicBean>>> {
        public C9111e0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<ChatGroupPublicBean>> apiResponse) {
            TData<ChatGroupPublicBean> tData;
            if (apiResponse.m132376g() && (tData = apiResponse.f125855c) != null && tData.getResult() == 1) {
                ChattingFragment.this.m35418Ee(tData.getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$e1 */
    public class C9112e1 implements Observer<C32518b<ResponseResult<UserUnit>>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0113c f30689a;

        public C9112e1(final InterfaceC0113c val$callback) {
            this.f30689a = val$callback;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult<UserUnit>> apiResponse) {
            UserUnit data;
            if (apiResponse.m132376g()) {
                boolean zM35640We = false;
                C6784m.m24779o(ChattingFragment.this.f30575E, false);
                ResponseResult<UserUnit> responseResult = apiResponse.f125855c;
                if (responseResult != null && responseResult.getResult() == 1 && (data = responseResult.getData()) != null && data.getFidList() != null) {
                    zM35640We = ChattingFragment.this.m35640We(data.getFidList());
                }
                this.f30689a.onSuccess(Boolean.valueOf(zM35640We));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$e2 */
    public class ViewOnClickListenerC9113e2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30691a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30692b;

        public ViewOnClickListenerC9113e2(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30691a = val$emMessage;
            this.f30692b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingFragment.this.m35544jd(this.f30691a, this.f30692b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$e3 */
    public class C9114e3 implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ File f30694a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$e3$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(ChattingFragment.this.getContext(), message).m23623s();
            }
        }

        public C9114e3(final File val$file) {
            this.f30694a = val$file;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(ChattingFragment.this.getContext()).m39687z(ChattingFragment.this.getContext(), Uri.fromFile(this.f30694a), chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$f */
    public class C9115f implements Observer<C32518b<TDataList<GroupChatInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ GroupChatInfo f30697a;

        public C9115f(final GroupChatInfo val$localGroupChatInfo) {
            this.f30697a = val$localGroupChatInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<GroupChatInfo>> response) {
            if (!response.m132375f()) {
                if (response.m132376g()) {
                    TDataList<GroupChatInfo> tDataList = response.f125855c;
                    if (tDataList != null) {
                        if (tDataList.getResult() == 1) {
                            String msg = tDataList.getMsg();
                            if (tDataList.getData() != null && tDataList.getData().getList() != null && tDataList.getData().getList() != null) {
                                for (GroupChatInfo groupChatInfo : tDataList.getData().getList()) {
                                    if (TextUtils.equals(groupChatInfo.getLcGroupChatType(), "6")) {
                                        ChattingFragment.this.m35427Ge();
                                        ChattingFragment.this.m35423Fe(groupChatInfo);
                                        C8744l2.m33520e(ChattingFragment.this.getContext()).m33521c(groupChatInfo.getCircleId() + "");
                                        C8744l2.m33520e(ChattingFragment.this.getContext()).m33527j(groupChatInfo.getCircleId() + "", groupChatInfo.getCircleName(), "6");
                                        return;
                                    }
                                }
                            } else {
                                C6335d.m22919d().m23008u().mo22907e(ChattingFragment.f30529B1, "msg = " + msg);
                            }
                        } else {
                            C6335d.m22919d().m23008u().mo22907e(ChattingFragment.f30529B1, "error  = " + tDataList.getErrorMsg());
                        }
                    }
                    ChattingFragment.this.m35401Be(this.f30697a);
                    return;
                }
                if (response.m132373d()) {
                    C6335d.m22919d().m23008u().mo22907e(ChattingFragment.f30529B1, "isError = ");
                    ChattingFragment.this.m35401Be(this.f30697a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$f0 */
    public class C9116f0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f30699a;

        public C9116f0(final String val$msgId) {
            this.f30699a = val$msgId;
        }

        /* renamed from: a */
        public Void m35712a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(this.f30699a)) {
                ChattingFragment.this.f30587P0.m32657R1();
            } else {
                ChattingFragment.this.f30587P0.m32659S1(this.f30699a);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35712a = m35712a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35712a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$f1 */
    public class DialogInterfaceOnClickListenerC9117f1 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f30701a;

        public DialogInterfaceOnClickListenerC9117f1(final boolean val$isAttentMe) {
            this.f30701a = val$isAttentMe;
        }

        /* renamed from: a */
        public final void m35713a() {
            if (this.f30701a) {
                return;
            }
            ChattingFragment.this.m35493Ud();
            ChattingFragment chattingFragment = ChattingFragment.this;
            chattingFragment.m35471Qa(chattingFragment.f30636t.getUid(), ChattingFragment.this.f30636t.getPuid(), true, 65285);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            m35713a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$f2 */
    public class ViewOnClickListenerC9118f2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30703a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30704b;

        public ViewOnClickListenerC9118f2(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30703a = val$emMessage;
            this.f30704b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingFragment.this.m35550ld(this.f30703a, this.f30704b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$f3 */
    public class C9119f3 implements InterfaceC40499d<Attachment> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30706a;

        public C9119f3(final EMMessage val$emMessage) {
            this.f30706a = val$emMessage;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Attachment attachment) {
            if (C26119y.m106919e0(ChattingFragment.this.getContext())) {
                return;
            }
            if (attachment != null) {
                ChattingFragment.this.m35476Rb(this.f30706a, attachment);
            } else {
                ChattingFragment.this.f30575E.setVisibility(8);
                C6518a.m23606k(ChattingFragment.this.getContext(), "转发失败！").m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            if (C26119y.m106919e0(ChattingFragment.this.getContext())) {
                return;
            }
            ChattingFragment.this.f30575E.setVisibility(8);
            C6518a.m23606k(ChattingFragment.this.getContext(), "转发失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$g */
    public class C9120g implements C40279a.h {
        public C9120g() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, ChattingFragment.this.getResources().getString(C8207R.string.pupop_window_local_file))) {
                ChattingFragment.this.m35570rd();
            } else if (C26117w.m106852d(item, ChattingFragment.this.getResources().getString(C8207R.string.pc_file))) {
                ChattingFragment.this.m35559oc();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$g0 */
    public class C9121g0 implements ViewOnClickListenerC10202c.a {
        public C9121g0() {
        }

        @Override // com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10202c.a
        /* renamed from: a */
        public void mo35384a() {
            ChattingFragment.this.m35516bd(false);
        }

        @Override // com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10202c.a
        /* renamed from: b */
        public void mo35385b() {
            ChattingFragment.this.m35516bd(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$g1 */
    public class C9122g1 implements C9874d4.b {
        public C9122g1() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9874d4.b
        /* renamed from: a */
        public void mo29809a(String imagePath) {
            ChattingFragment.this.m35646Zd(ChattingFragment.this.m35609Bb(imagePath));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$g2 */
    public class ViewOnClickListenerC9123g2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30711a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30712b;

        public ViewOnClickListenerC9123g2(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30711a = val$emMessage;
            this.f30712b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingFragment.this.m35553md(this.f30711a, this.f30712b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$g3 */
    public class C9124g3 implements InterfaceC40498c<Attachment> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30714a;

        public C9124g3(final EMMessage val$emMessage) {
            this.f30714a = val$emMessage;
        }

        /* renamed from: a */
        public Attachment m35715a() {
            File fileM35411Dd;
            String name;
            NBSRunnableInstrumentation.preRunMethod(this);
            EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) this.f30714a.getBody();
            ContactPersonInfo contactPersonInfoM139874Q = null;
            if (this.f30714a.direct() == EMMessage.Direct.SEND) {
                fileM35411Dd = ChattingFragment.this.m35411Dd(new File(eMVoiceMessageBody.getLocalUrl()));
            } else {
                boolean z11 = true;
                if (this.f30714a.status() == EMMessage.Status.SUCCESS) {
                    File file = new File(eMVoiceMessageBody.getLocalUrl());
                    if (file.exists() && file.isFile()) {
                        fileM35411Dd = ChattingFragment.this.m35411Dd(new File(eMVoiceMessageBody.getLocalUrl()));
                        z11 = false;
                    } else {
                        System.err.println("file not exist");
                        fileM35411Dd = null;
                    }
                } else {
                    if (this.f30714a.status() != EMMessage.Status.FAIL) {
                        fileM35411Dd = null;
                        z11 = false;
                    }
                    fileM35411Dd = null;
                }
                if (z11) {
                    C10209f.m38994b(this.f30714a);
                    File file2 = new File(eMVoiceMessageBody.getLocalUrl());
                    if (file2.exists() && file2.isFile()) {
                        fileM35411Dd = ChattingFragment.this.m35411Dd(new File(eMVoiceMessageBody.getLocalUrl()));
                    }
                }
            }
            if (fileM35411Dd != null) {
                try {
                    contactPersonInfoM139874Q = C35189c.m139842N(ChattingFragment.this.getContext()).m139874Q(this.f30714a.getFrom());
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                if (contactPersonInfoM139874Q != null) {
                    name = contactPersonInfoM139874Q.getName();
                } else {
                    name = "未命名";
                }
                Attachment attachmentM34234k = C8799w2.m34224r().m34234k(fileM35411Dd, eMVoiceMessageBody.getLength(), name + "的语音消息");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return attachmentM34234k;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Attachment doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Attachment attachmentM35715a = m35715a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return attachmentM35715a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$h */
    public class C9125h implements InterfaceC17139f {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attMeeting;

            public a(final Attachment val$attMeeting) {
                this.val$attMeeting = val$attMeeting;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26119y.m106919e0(ChattingFragment.this.getContext())) {
                    ChattingFragment.this.f30575E.setVisibility(8);
                }
                ChattingFragment.this.m35625Pd(this.val$attMeeting);
                C17143j.m66416b(ChattingFragment.this.getContext(), this.val$attMeeting.getAtt_meeting().getMeetingID());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$h$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$errMsg;

            public b(final String val$errMsg) {
                this.val$errMsg = val$errMsg;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(ChattingFragment.this.getContext())) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ChattingFragment.this.f30575E.setVisibility(8);
                if (!TextUtils.isEmpty(this.val$errMsg)) {
                    C6518a.m23606k(ChattingFragment.this.getContext(), this.val$errMsg).m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9125h() {
        }

        @Override // com.chaoxing.mobile.meeting.InterfaceC17139f
        /* renamed from: a */
        public void mo35374a(final String errMsg) {
            ChattingFragment.this.f30584N.post(new b(errMsg));
        }

        @Override // com.chaoxing.mobile.meeting.InterfaceC17139f
        /* renamed from: b */
        public void mo35375b(final Attachment attMeeting) {
            ChattingFragment.this.f30584N.post(new a(attMeeting));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$h0 */
    public class C9126h0 implements C8799w2.f {
        public C9126h0() {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8799w2.f
        /* renamed from: a */
        public void mo34252a(List<Attachment> list) {
            if (C26119y.m106919e0(ChattingFragment.this.getContext())) {
                return;
            }
            ChattingFragment.this.f30575E.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.chat.manager.C8799w2.f
        /* renamed from: b */
        public void mo34253b(String errorMsg) {
            if (C26119y.m106919e0(ChattingFragment.this.getContext())) {
                return;
            }
            ChattingFragment.this.f30575E.setVisibility(8);
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "操作失败";
            }
            C6518a.m23606k(ChattingFragment.this.getContext(), errorMsg).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$h1 */
    public class DialogInterfaceOnClickListenerC9127h1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9127h1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$h2 */
    public class ViewOnClickListenerC9128h2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f30719a;

        public ViewOnClickListenerC9128h2(final Attachment val$attachment) {
            this.f30719a = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C17351f.m67385u(ChattingFragment.this.getContext(), this.f30719a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$h3 */
    public class C9129h3 implements InterfaceC37924t {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30721a;

        public C9129h3(final EMMessage val$emMessage) {
            this.f30721a = val$emMessage;
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: e0 */
        public void mo29573e0(UploadAttachment uAttachment) {
            if (C26119y.m106919e0(ChattingFragment.this.getContext())) {
                return;
            }
            ChattingFragment.this.f30575E.setVisibility(8);
            C6518a.m23606k(ChattingFragment.this.getContext(), "转发失败！").m23623s();
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: n1 */
        public void mo29611n1(UploadAttachment uAttachment) {
            if (C26119y.m106919e0(ChattingFragment.this.getContext())) {
                return;
            }
            ChattingFragment.this.f30575E.setVisibility(8);
            ChattingFragment.this.m35444Kb(this.f30721a, uAttachment.getAttachment());
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: t1 */
        public void mo29639t1(UploadAttachment uAttachment) {
            if (C26119y.m106919e0(ChattingFragment.this.getContext())) {
                return;
            }
            ChattingFragment.this.f30575E.setVisibility(8);
            C6518a.m23606k(ChattingFragment.this.getContext(), "转发失败！").m23623s();
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: v1 */
        public void mo29650v1(UploadAttachment uAttachment) {
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: l0 */
        public void mo29602l0(UploadAttachment uAttachment, int upload, int total) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$i */
    public class C9130i implements Observer<List<Object>> {
        public C9130i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((CloudDiskFile1) obj);
                        ChattingFragment.this.m35481Sd(arrayList);
                    } else if (obj instanceof Resource) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add((Resource) obj);
                        ChattingFragment.this.m35545je(arrayList2);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$i0 */
    public class DialogInterfaceOnClickListenerC9131i0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9131i0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChattingFragment.this.m35513ad();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$i1 */
    public class DialogInterfaceOnClickListenerC9132i1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9132i1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C22672a.m90861f(ChattingFragment.this, 10500);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$i2 */
    public class C9133i2 implements InterfaceC40499d<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30726a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30727b;

        public C9133i2(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30726a = val$emMessage;
            this.f30727b = val$attachment;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ContactPersonInfo contactPersonInfo) {
            if (ChattingFragment.this.f30636t == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "onSelectReplyPerson onComplete");
            Intent intent = new Intent();
            intent.putExtra("imUsername", ChattingFragment.this.f30636t.getUid());
            intent.putExtra("showUsername", ChattingFragment.this.f30636t.getShowName());
            intent.putExtra(C40304w.f146837q, ChattingFragment.this.f30636t.getPic());
            intent.putExtra("replyContent", C41243d.m166798a().m107913D(ChattingFragment.this.m35525ec(this.f30726a, this.f30727b)));
            intent.putExtra("showKeyboard", true);
            ChattingFragment.m35460Ne(ChattingFragment.this.getContext(), intent);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22908e(ChattingFragment.f30529B1, "onSelectReplyPerson error = ", throwable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$i3 */
    public class C9134i3 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f30729a;

        public C9134i3(final String val$url) {
            this.f30729a = val$url;
        }

        /* renamed from: a */
        public Void m35718a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C33627c.m135959g(this.f30729a);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35718a = m35718a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35718a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$j */
    public class C9135j implements InterfaceC39432g<Boolean> {
        public C9135j() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean aBoolean) throws Exception {
            if (aBoolean.booleanValue()) {
                ChattingFragment.this.f30630q.m34503Ha();
            } else {
                C6518a.m23606k(ChattingFragment.this.getContext(), ChattingFragment.this.getResources().getString(C25727R.string.public_permission_record_audio)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$j0 */
    public class C9136j0 implements InterfaceC40499d<InterfaceC0113c> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30732a;

        /* renamed from: b */
        public final /* synthetic */ ChatMsgReply f30733b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC24110v f30734c;

        public C9136j0(final EMMessage val$message, final ChatMsgReply val$chatMsgReply, final InterfaceC24110v val$operable) {
            this.f30732a = val$message;
            this.f30733b = val$chatMsgReply;
            this.f30734c = val$operable;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(InterfaceC0113c callback) {
            InterfaceC24110v interfaceC24110v;
            ChattingFragment.this.m35594we(this.f30732a, this.f30733b);
            ChattingFragment.this.m35685rc();
            if (!ChattingFragment.this.m35650be(this.f30732a, callback) || (interfaceC24110v = this.f30734c) == null) {
                return;
            }
            interfaceC24110v.mo30046a();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$j1 */
    public class DialogInterfaceOnClickListenerC9137j1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9137j1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (!C22672a.m90858c(ChattingFragment.this.getContext())) {
                C6518a.m23606k(ChattingFragment.this.getContext(), "开启位置信息服务失败").m23623s();
            } else {
                C6518a.m23606k(ChattingFragment.this.getContext(), "未开启高精度位置信息服务").m23623s();
                ChattingFragment.this.m35659fb();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$j2 */
    public class C9138j2 implements InterfaceC40498c<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30737a;

        public C9138j2(final EMMessage val$emMessage) {
            this.f30737a = val$emMessage;
        }

        /* renamed from: a */
        public ContactPersonInfo m35721a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "onSelectReplyPerson doInBackground");
            ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(ChattingFragment.this.getContext()).m139874Q(this.f30737a.getFrom());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return contactPersonInfoM139874Q;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ContactPersonInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactPersonInfo contactPersonInfoM35721a = m35721a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return contactPersonInfoM35721a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$j3 */
    public class RunnableC9139j3 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ArrayList val$finalImSendImgs;
        final /* synthetic */ String val$finalImSendText;
        final /* synthetic */ String val$finalLiveData;
        final /* synthetic */ boolean val$finalShowKeyboard;
        final /* synthetic */ String val$reply;
        final /* synthetic */ String val$text;

        public RunnableC9139j3(final String val$finalImSendText, final String val$reply, final String val$text, final boolean val$finalShowKeyboard, final ArrayList val$finalImSendImgs, final String val$finalLiveData) {
            this.val$finalImSendText = val$finalImSendText;
            this.val$reply = val$reply;
            this.val$text = val$text;
            this.val$finalShowKeyboard = val$finalShowKeyboard;
            this.val$finalImSendImgs = val$finalImSendImgs;
            this.val$finalLiveData = val$finalLiveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatMsgReply chatMsgReply = null;
            if (!TextUtils.isEmpty(this.val$finalImSendText)) {
                ChattingFragment.this.m35669ke(this.val$finalImSendText, null, null);
            } else {
                if (!TextUtils.isEmpty(this.val$reply)) {
                    chatMsgReply = (ChatMsgReply) C41243d.m166798a().m107935r(this.val$reply, ChatMsgReply.class);
                }
                ChattingFragment chattingFragment = ChattingFragment.this;
                chattingFragment.f30630q.m34541pa(this.val$text, chatMsgReply, chattingFragment.f30614i);
                if (this.val$finalShowKeyboard) {
                    ChattingFragment.this.f30630q.m34501Fa();
                }
            }
            ArrayList arrayList = this.val$finalImSendImgs;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator it = this.val$finalImSendImgs.iterator();
                while (it.hasNext()) {
                    ChattingFragment.this.m35646Zd((String) it.next());
                }
            }
            ChattingFragment.this.f30587P0.m32693i1();
            if (!TextUtils.isEmpty(this.val$finalLiveData)) {
                ChattingFragment.this.m35680pd(this.val$finalLiveData);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$k */
    public class RunnableC9140k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$attachmentList;
        final /* synthetic */ Bundle val$intent;

        public RunnableC9140k(final List val$attachmentList, final Bundle val$intent) {
            this.val$attachmentList = val$attachmentList;
            this.val$intent = val$intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            ContactPersonInfo contactPersonInfo;
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = this.val$attachmentList.iterator();
            while (it.hasNext()) {
                ChattingFragment.this.m35625Pd((Attachment) it.next());
            }
            ConversationInfo conversationInfoM33880h0 = (ConversationInfo) this.val$intent.getParcelable("conversationInfo");
            if (conversationInfoM33880h0 == null) {
                ChattingFragment chattingFragment = ChattingFragment.this;
                boolean z11 = chattingFragment.f30614i;
                if (z11 && chattingFragment.f30638u != null) {
                    conversationInfoM33880h0 = new ConversationInfo();
                    ChattingFragment chattingFragment2 = ChattingFragment.this;
                    conversationInfoM33880h0.setListPic(chattingFragment2.f30591T.m33813I0(chattingFragment2.f30638u, new ArrayList()));
                    ChattingFragment chattingFragment3 = ChattingFragment.this;
                    conversationInfoM33880h0.setTitle(chattingFragment3.f30591T.m33799E0(chattingFragment3.f30638u));
                    conversationInfoM33880h0.setId(ChattingFragment.this.f30640v);
                    conversationInfoM33880h0.setType(2);
                } else if (!z11 && (contactPersonInfo = chattingFragment.f30636t) != null) {
                    conversationInfoM33880h0 = chattingFragment.f30591T.m33880h0(contactPersonInfo);
                }
            }
            if (conversationInfoM33880h0 != null) {
                new C15932u().m61537e(ChattingFragment.this.getContext(), conversationInfoM33880h0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$k0 */
    public class ViewOnClickListenerC9141k0 implements View.OnClickListener {
        public ViewOnClickListenerC9141k0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33147g.m134602c(v11)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            ChattingFragment chattingFragment = ChattingFragment.this;
            if (chattingFragment.f30614i && chattingFragment.f30638u != null) {
                C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "btnRight onClick isGoupChat");
                Intent intent = new Intent(ChattingFragment.this.getContext(), (Class<?>) ConversationGroupDetailActivity.class);
                intent.putExtra("imGroupName", ChattingFragment.this.f30638u.m693e());
                ChattingFragment.this.startActivityForResult(intent, 65316);
            } else if (chattingFragment.f30636t != null) {
                C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "btnRight onClick personInfo");
                Intent intent2 = new Intent(ChattingFragment.this.getContext(), (Class<?>) ConversationPersonDetailActivity.class);
                intent2.putExtra("personInfo", ChattingFragment.this.f30636t);
                ChattingFragment.this.startActivity(intent2);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$k1 */
    public class DialogInterfaceOnClickListenerC9142k1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9142k1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChattingFragment.this.m35574sd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$k2 */
    public class ViewOnClickListenerC9143k2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f30741a;

        public ViewOnClickListenerC9143k2(final String val$text) {
            this.f30741a = val$text;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingFragment.this.m35602yb(this.f30741a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$k3 */
    public interface InterfaceC9144k3 {
        /* renamed from: a */
        void mo35722a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$l */
    public class C9145l extends BroadcastReceiver {
        public C9145l() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                ChattingFragment.this.m35567qc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$l0 */
    public class C9146l0 implements InterfaceC40498c<InterfaceC0113c> {

        /* renamed from: a */
        public final /* synthetic */ String f30744a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f30745b;

        /* renamed from: c */
        public final /* synthetic */ AnswerInfoBean.AnswerItemBean f30746c;

        public C9146l0(final String val$contentStr, final EMMessage val$message, final AnswerInfoBean.AnswerItemBean val$bean) {
            this.f30744a = val$contentStr;
            this.f30745b = val$message;
            this.f30746c = val$bean;
        }

        /* renamed from: a */
        public InterfaceC0113c m35723a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingFragment chattingFragment = ChattingFragment.this;
            C9149l3 c9149l3 = null;
            if (chattingFragment.f30614i) {
                List<AtToInfo> listM33699c = chattingFragment.f30588Q.m33699c(this.f30744a);
                C6335d.m22919d().m23008u().mo22905d(ChattingFragment.f30529B1, "sendText contentStr = " + this.f30744a);
                if (listM33699c != null && !listM33699c.isEmpty()) {
                    try {
                        this.f30745b.setAttribute("atToInfo", new JSONArray(C41243d.m166798a().m107913D(listM33699c)));
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    ChattingFragment chattingFragment2 = ChattingFragment.this;
                    String strM35641Xb = chattingFragment2.m35641Xb(chattingFragment2.f30638u, listM33699c);
                    if (!TextUtils.isEmpty(strM35641Xb)) {
                        C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "sendText currentCustomerServiceID = " + strM35641Xb);
                        ChattingFragment chattingFragment3 = ChattingFragment.this;
                        c9149l3 = chattingFragment3.new C9149l3(chattingFragment3.f30588Q.f29073g, strM35641Xb, this.f30746c);
                    } else {
                        C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "sendText no currentCustomerServiceID");
                    }
                } else {
                    C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "sendText atToInfo list null");
                }
            } else {
                ContactPersonInfo contactPersonInfo = chattingFragment.f30636t;
                if (contactPersonInfo != null && contactPersonInfo.isSmartService()) {
                    ChattingFragment chattingFragment4 = ChattingFragment.this;
                    c9149l3 = chattingFragment4.new C9149l3(this.f30744a, chattingFragment4.f30636t.getPuid(), this.f30746c);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c9149l3;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ InterfaceC0113c doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC0113c interfaceC0113cM35723a = m35723a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC0113cM35723a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$l1 */
    public class DialogInterfaceOnClickListenerC9147l1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9147l1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C6518a.m23605j(ChattingFragment.this.getContext(), C8207R.string.request_permission_location_failed).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$l2 */
    public class ViewOnClickListenerC9148l2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30749a;

        public ViewOnClickListenerC9148l2(final EMMessage val$emMessage) {
            this.f30749a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingFragment.this.mo32481Y7(this.f30749a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$l3 */
    public class C9149l3 implements InterfaceC0113c {

        /* renamed from: a */
        public String f30751a;

        /* renamed from: b */
        public String f30752b;

        /* renamed from: c */
        public AnswerInfoBean.AnswerItemBean f30753c;

        /* renamed from: d */
        public String f30754d = "";

        public C9149l3(String content, String mCustomerServiceID, AnswerInfoBean.AnswerItemBean bean) {
            this.f30752b = mCustomerServiceID;
            this.f30751a = content;
            this.f30753c = bean;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "MySmartCallBack onFailed msg = " + msg);
        }

        @Override // p010a9.InterfaceC0113c
        public void onSuccess(Object data) {
            String string;
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "MySmartCallBack onSuccess data = " + data);
            try {
                JSONObject jSONObject = new JSONObject();
                AnswerInfoBean.AnswerItemBean answerItemBean = this.f30753c;
                if (answerItemBean != null) {
                    jSONObject.put("content", answerItemBean.getContent());
                    jSONObject.put("id", this.f30753c.getId());
                    if (this.f30753c.getRobot() == null) {
                        string = "";
                    } else {
                        string = this.f30753c.getRobot().toString();
                    }
                    jSONObject.put("robot", string);
                } else {
                    jSONObject.put("content", this.f30751a);
                }
                this.f30754d = jSONObject.toString();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            ChattingFragment.this.m35695yd(this.f30754d, this.f30752b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$m */
    public class C9150m implements Observer<TData<File>> {
        public C9150m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<File> fileTData) {
            if (fileTData.getResult() == -5) {
                ChattingFragment.this.f30575E.setVisibility(0);
                return;
            }
            ChattingFragment.this.f30575E.setVisibility(8);
            File data = fileTData.getData();
            if (data != null && data.isFile()) {
                ChattingFragment.this.m35643Yd(data, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$m0 */
    public class C9151m0 implements Observer<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30757a;

        /* renamed from: b */
        public final /* synthetic */ AnswerInfoBean.AnswerItemBean f30758b;

        public C9151m0(final EMMessage val$emMessage, final AnswerInfoBean.AnswerItemBean val$bean) {
            this.f30757a = val$emMessage;
            this.f30758b = val$bean;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ContactPersonInfo person) {
            String content;
            if (ChattingFragment.this.f30614i) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("@");
                sb2.append(person == null ? this.f30757a.getFrom() : person.getName());
                sb2.append("：");
                content = sb2.toString() + this.f30758b.getContent();
            } else {
                content = this.f30758b.getContent();
            }
            ChattingFragment.this.m35671le(content, null, null, this.f30758b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$m1 */
    public class C9152m1 implements C8750m3.n {

        /* renamed from: a */
        public final /* synthetic */ Intent f30760a;

        public C9152m1(final Intent val$data) {
            this.f30760a = val$data;
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: a */
        public void mo32713a(boolean isLimite, String msg) {
            if (!isLimite || TextUtils.isEmpty(msg)) {
                return;
            }
            C6518a.m23606k(ChattingFragment.this.getContext(), msg).m23618n(17, 0, 0).m23623s();
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: c */
        public void mo32715c(boolean isLimite, int canSendCount, String msg) {
            if (isLimite) {
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                C6518a.m23606k(ChattingFragment.this.getContext(), msg).m23618n(17, 0, 0).m23623s();
            } else {
                final AlbumResult albumResultM27595e = AlbumSelector.m27595e(this.f30760a);
                if (albumResultM27595e == null || albumResultM27595e.getSelectedList() == null) {
                    return;
                }
                UriFile.factory().mo22841d().mo22829b(ChattingFragment.this.getContext(), albumResultM27595e.getSelectedList()).observe(ChattingFragment.this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.n1
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        ChattingFragment.C9152m1.m35727e(this.f33188a, albumResultM27595e, (List) obj);
                    }
                });
            }
        }

        /* renamed from: d */
        public static /* synthetic */ void m35726d(C9152m1 c9152m1, List list, AlbumResult albumResult, List list2, Boolean bool) {
            c9152m1.getClass();
            if (bool == Boolean.TRUE) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!TextUtils.isEmpty(str)) {
                        ChattingFragment.this.m35643Yd(new File(str), albumResult.isChooseOriginal());
                    }
                }
            }
            if (!C33960f.m137131g(list2)) {
                C8775r3.m33954v(ChattingFragment.this.getContext()).m33960F(ChattingFragment.this.getActivity(), list2);
            }
        }

        /* renamed from: e */
        public static /* synthetic */ void m35727e(final C9152m1 c9152m1, final AlbumResult albumResult, List list) {
            c9152m1.getClass();
            if (list == null) {
                return;
            }
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            final ArrayList arrayList3 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                UriFile uriFile = (UriFile) it.next();
                if (uriFile.getUri() != null) {
                    if (C39260c.m159722o(C39260c.m159710c(uriFile.getName()))) {
                        arrayList.add(uriFile.getUri());
                    } else {
                        String strM38217a = C10013f.m38217a(ChattingFragment.this.f30644x, uriFile.getUri().getPath());
                        if (!TextUtils.isEmpty(strM38217a)) {
                            arrayList2.add(uriFile.getUri());
                            arrayList3.add(strM38217a);
                        }
                    }
                }
            }
            C40506e.m164892a(ChattingFragment.this.getContext(), arrayList2, arrayList3).observe(ChattingFragment.this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.m1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ChattingFragment.C9152m1.m35726d(this.f33162a, arrayList3, albumResult, arrayList, (Boolean) obj);
                }
            });
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: b */
        public void mo32714b(boolean isLimite, String msg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$m2 */
    public class DialogInterfaceOnClickListenerC9153m2 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30762a;

        public DialogInterfaceOnClickListenerC9153m2(final EMMessage val$emMessage) {
            this.f30762a = val$emMessage;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChattingFragment.this.m35415Eb(this.f30762a);
            ChattingFragment.this.f30587P0.m32692h1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$m3 */
    public class HandlerC9154m3 extends Handler {
        public static final int HANDLER_DISTANCE_END_RECORD = 10;
        public static final int HANDLER_END_RECORD = 9;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private HandlerC9154m3() {
        }

        public /* synthetic */ HandlerC9154m3(ChattingFragment chattingFragment, HandlerC9203z handlerC9203z) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws IllegalStateException, Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 == 9) {
                if (ChattingFragment.this.f30630q.m34532fa()) {
                    ChattingFragment.this.m35430Hb();
                }
            } else if (i11 == 10) {
                ChattingFragment.this.f30646y.m38933a(msg.arg1);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$n */
    public class C9155n implements Observer<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ Bundle f30764a;

        /* renamed from: b */
        public final /* synthetic */ String f30765b;

        /* renamed from: c */
        public final /* synthetic */ Intent f30766c;

        public C9155n(final Bundle val$args, final String val$type, final Intent val$intent) {
            this.f30764a = val$args;
            this.f30765b = val$type;
            this.f30766c = val$intent;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ContactPersonInfo contactPersonInfo) {
            if (contactPersonInfo != null) {
                this.f30764a.putLong("sourceId", Long.valueOf(contactPersonInfo.getPuid()).longValue());
            }
            ChattingFragment.this.m35482Se(this.f30765b, this.f30764a, this.f30766c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$n0 */
    public class C9156n0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f30768a;

        /* renamed from: b */
        public final /* synthetic */ HashMap f30769b;

        public C9156n0(final String val$url, final HashMap val$hashMap) {
            this.f30768a = val$url;
            this.f30769b = val$hashMap;
        }

        /* renamed from: a */
        public Void m35729a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C33627c.m135960h(this.f30768a, this.f30769b);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35729a = m35729a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35729a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$n1 */
    public class RunnableC9157n1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ChatLiveInfo2 val$chatLiveInfo;

        public RunnableC9157n1(final ChatLiveInfo2 val$chatLiveInfo) {
            this.val$chatLiveInfo = val$chatLiveInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingFragment.this.m35678od(this.val$chatLiveInfo);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$n2 */
    public class C9158n2 implements InterfaceC40499d<Boolean> {
        public C9158n2() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean value) {
            if (value.booleanValue()) {
                ChattingFragment.this.f30587P0.m32693i1();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$o */
    public class C9159o implements InterfaceC39534f<String> {
        public C9159o() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "questionToCustomerService onFailure" + t11.toString());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "questionToCustomerService onResponse" + response.m160418h());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$o0 */
    public class C9160o0 implements C8750m3.n {
        public C9160o0() {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: a */
        public void mo32713a(boolean isLimite, String msg) {
            if (!isLimite || TextUtils.isEmpty(msg)) {
                return;
            }
            C6518a.m23606k(ChattingFragment.this.getContext(), msg).m23618n(17, 0, 0).m23623s();
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: c */
        public void mo32715c(boolean isLimite, int canSendCount, String msg) {
            if (!isLimite) {
                ChattingFragment.this.m35499Xa();
            } else {
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                C6518a.m23606k(ChattingFragment.this.getContext(), msg).m23618n(17, 0, 0).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: b */
        public void mo32714b(boolean isLimite, String msg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$o1 */
    public class C9161o1 implements C8750m3.n {

        /* renamed from: a */
        public final /* synthetic */ Uri f30773a;

        public C9161o1(final Uri val$uri) {
            this.f30773a = val$uri;
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: a */
        public void mo32713a(boolean isLimite, String msg) {
            if (!isLimite || TextUtils.isEmpty(msg)) {
                return;
            }
            C6518a.m23606k(ChattingFragment.this.getContext(), msg).m23618n(17, 0, 0).m23623s();
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: c */
        public void mo32715c(boolean isLimite, int canSendCount, String msg) {
            if (!isLimite) {
                ChattingFragment.this.f30575E.setVisibility(8);
                C8775r3.m33954v(ChattingFragment.this.getContext()).m33959E(ChattingFragment.this.getActivity(), this.f30773a, null);
            } else {
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                C6518a.m23606k(ChattingFragment.this.getContext(), msg).m23618n(17, 0, 0).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: b */
        public void mo32714b(boolean isLimite, String msg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$o2 */
    public class DialogInterfaceOnClickListenerC9162o2 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30775a;

        public DialogInterfaceOnClickListenerC9162o2(final EMMessage val$emMessage) {
            this.f30775a = val$emMessage;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChattingFragment.this.m35530ff(this.f30775a);
            ChattingFragment.this.f30587P0.m32692h1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$p0 */
    public class C9164p0 implements C8750m3.n {
        public C9164p0() {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: a */
        public void mo32713a(boolean isLimite, String msg) {
            if (!isLimite || TextUtils.isEmpty(msg)) {
                return;
            }
            C6518a.m23606k(ChattingFragment.this.getContext(), msg).m23618n(17, 0, 0).m23623s();
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: c */
        public void mo32715c(boolean isLimite, int canSendCount, String msg) {
            if (!isLimite) {
                ChattingFragment.this.m35632Ue();
            } else {
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                C6518a.m23606k(ChattingFragment.this.getContext(), msg).m23618n(17, 0, 0).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: b */
        public void mo32714b(boolean isLimite, String msg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$p1 */
    public class C9165p1 implements Observer<Bitmap> {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f30780a;

        /* renamed from: b */
        public final /* synthetic */ AttVideo f30781b;

        /* renamed from: c */
        public final /* synthetic */ List f30782c;

        public C9165p1(final CountDownLatch val$countDownLatch, final AttVideo val$attVideo, final List val$attachmenList) {
            this.f30780a = val$countDownLatch;
            this.f30781b = val$attVideo;
            this.f30782c = val$attachmenList;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Bitmap bitmap) {
            this.f30780a.countDown();
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f30781b.setVideoWidth(bitmap.getWidth());
                this.f30781b.setVideoHeight(bitmap.getHeight());
            }
            if (this.f30780a.getCount() == 0) {
                ChattingFragment.this.m35630Rd(this.f30782c);
                if (C26119y.m106919e0(ChattingFragment.this.getContext())) {
                    return;
                }
                ChattingFragment.this.f30575E.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$p2 */
    public class C9166p2 implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30784a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f30785b;

        /* renamed from: c */
        public final /* synthetic */ boolean f30786c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$p2$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChattingFragment.this.m35696zd();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$p2$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6518a.m23606k(ChattingFragment.this.getContext(), "撤回失败").m23623s();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9166p2(final EMMessage val$emMessage, final EMMessage val$cmdMsg, final boolean val$isMyGourp) {
            this.f30784a = val$emMessage;
            this.f30785b = val$cmdMsg;
            this.f30786c = val$isMyGourp;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            ChattingFragment.this.f30584N.post(new b());
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            ChattingFragment.this.m35415Eb(this.f30784a);
            ChattingFragment.this.f30587P0.m32692h1();
            ChattingFragment.m35599xd(ChattingFragment.this.getContext(), this.f30785b);
            C8794v2.m34189q(ChattingFragment.this.getContext()).m34199t(this.f30784a);
            if ((this.f30786c || ChattingFragment.this.m35495Va(this.f30784a)) && this.f30784a.direct() != EMMessage.Direct.SEND) {
                C10011e.m38206j(this.f30784a, ChattingFragment.this.getString(C8207R.string.withdrew_a_member_message), this.f30784a.getMsgTime() + 1);
            } else {
                ChatMessageTip chatMessageTip = new ChatMessageTip();
                chatMessageTip.setType(6);
                if (this.f30784a.getType() == EMMessage.Type.TXT) {
                    String message = ((EMTextMessageBody) this.f30784a.getBody()).getMessage();
                    if (!TextUtils.isEmpty(this.f30784a.getStringAttribute("attachment", null)) || !TextUtils.isEmpty(this.f30784a.getStringAttribute("expression_id", null))) {
                        message = null;
                    }
                    chatMessageTip.setDescription(message);
                }
                chatMessageTip.setTime(System.currentTimeMillis());
                EMMessage eMMessageM38198b = C10011e.m38198b(this.f30785b, chatMessageTip);
                eMMessageM38198b.setMsgTime(this.f30784a.getMsgTime());
                eMMessageM38198b.setLocalTime(this.f30784a.localTime());
                C8717g0.m33237I0(eMMessageM38198b);
            }
            ChattingFragment.this.f30584N.post(new a());
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$q */
    public class C9167q implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ int f30788a;

        public C9167q(final int val$unReadMsgCount) {
            this.f30788a = val$unReadMsgCount;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String firstUnReadMsgId) {
            String str;
            if (!TextUtils.isEmpty(firstUnReadMsgId)) {
                ChattingFragment.this.f30577G.setVisibility(0);
                int i11 = this.f30788a;
                if (i11 > 999) {
                    str = "999+条未读消息";
                } else {
                    str = String.format("%d条未读消息", Integer.valueOf(i11));
                }
                ChattingFragment.this.f30577G.setText(str);
                ChattingFragment.this.f30577G.setOnClickListener(ChattingFragment.this);
                ChattingFragment.this.f30587P0.m32692h1();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$q0 */
    public class C9168q0 implements C16753a.c {
        public C9168q0() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            ChattingFragment.this.m35654db();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$q1 */
    public class C9169q1 extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ File f30791d;

        /* renamed from: e */
        public final /* synthetic */ MutableLiveData f30792e;

        public C9169q1(final File val$filePath, final MutableLiveData val$liveData) {
            this.f30791d = val$filePath;
            this.f30792e = val$liveData;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) throws IOException {
            if (!this.f30791d.isFile()) {
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.f30791d));
                    resource.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            EventBus.getDefault().post(new C32559k0());
            this.f30792e.postValue(resource);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            super.mo5114o(errorDrawable);
            this.f30792e.postValue(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$q2 */
    public class C9170q2 extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ String f30794a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f30795b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$q2$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C9927n c9927n = ChattingFragment.this.f30642w;
                if (c9927n == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    c9927n.notifyDataSetChanged();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public C9170q2(final String val$msgId, final EMMessage val$emMessage) {
            this.f30794a = val$msgId;
            this.f30795b = val$emMessage;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            C10026l0.m38287g().m153794f(this.f30794a);
            if (!C26119y.m106919e0(ChattingFragment.this.getContext())) {
                if (obj != null) {
                    TData tData = (TData) obj;
                    String msgId = this.f30795b.getMsgId();
                    VoiceToTextCacheBean voiceToTextCacheBean = new VoiceToTextCacheBean();
                    voiceToTextCacheBean.setId(msgId);
                    if (tData.getResult() == 1) {
                        VoiceToTextResult voiceToTextResult = (VoiceToTextResult) tData.getData();
                        voiceToTextCacheBean.setText(voiceToTextResult.getResult());
                        voiceToTextCacheBean.setShowStatus(1);
                        this.f30795b.setAttribute("voiceToTextShowIfValid", "RESET");
                        this.f30795b.setAttribute("voiceToTextShow", voiceToTextResult.getResult());
                        if (this.f30795b.direct() == EMMessage.Direct.RECEIVE && !this.f30795b.isListened()) {
                            try {
                                EMClient.getInstance().chatManager().ackMessageRead(ChattingFragment.this.f30640v, msgId);
                                ChatRecordManager.m32622u1(ChattingFragment.this.getContext(), this.f30795b);
                                this.f30795b.setListened(true);
                            } catch (HyphenateException e11) {
                                e11.printStackTrace();
                            }
                        }
                        EMClient.getInstance().chatManager().updateMessage(this.f30795b);
                    } else {
                        voiceToTextCacheBean.setShowStatus(1);
                        this.f30795b.setAttribute("voiceToTextShowIfValid", "NO_VALID");
                        C6518a.m23606k(ChattingFragment.this.getContext(), tData.getErrorMsg()).m23623s();
                    }
                    C10026l0.m38287g().mo38185a(msgId, voiceToTextCacheBean);
                }
                if (ChattingFragment.this.getActivity() == null) {
                    return;
                }
                ChattingFragment.this.getActivity().runOnUiThread(new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$r */
    public class C9171r implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ String f30797a;

        /* renamed from: b */
        public final /* synthetic */ int f30798b;

        public C9171r(final String val$initLastMsgId, final int val$unReadMsgCount) {
            this.f30797a = val$initLastMsgId;
            this.f30798b = val$unReadMsgCount;
        }

        /* renamed from: a */
        public String m35734a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SystemClock.sleep(200L);
            String strM32644I0 = ChattingFragment.this.f30587P0.m32644I0(this.f30797a, this.f30798b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM32644I0;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM35734a = m35734a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM35734a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$r0 */
    public class ViewOnTouchListenerC9172r0 implements View.OnTouchListener {
        public ViewOnTouchListenerC9172r0() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) throws IllegalStateException, Resources.NotFoundException {
            if (!ChattingFragment.this.f30630q.m34532fa()) {
                return false;
            }
            if (event.getAction() == 2) {
                if (ChattingFragment.this.f30646y.getVisibility() == 8) {
                    return true;
                }
                if (ChattingFragment.this.m35622Mc((int) event.getY())) {
                    ChattingFragment.this.f30646y.setCancelRecord(false);
                } else {
                    ChattingFragment.this.f30646y.setCancelRecord(true);
                }
            } else if (event.getAction() == 1 || event.getAction() == 3) {
                ChattingFragment.this.m35430Hb();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$r1 */
    public class ViewOnClickListenerC9173r1 implements View.OnClickListener {
        public ViewOnClickListenerC9173r1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingFragment.this.m35417Ed("user");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$r2 */
    public class C9174r2 implements InterfaceC40499d<Void> {
        public C9174r2() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            EventBus.getDefault().post(new C32559k0());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$s */
    public class C9175s extends C26058b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$s$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ChatLiveList f30804a;

            public a(final ChatLiveList val$chatLiveList) {
                this.f30804a = val$chatLiveList;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (this.f30804a.getLiveList().size() == 1) {
                    ChattingFragment.this.m35678od(this.f30804a.getLiveList().get(0));
                } else {
                    Intent intent = new Intent(ChattingFragment.this.getContext(), (Class<?>) ChatLiveListFragment.class);
                    intent.putExtra("chatLiveList", this.f30804a);
                    intent.putExtra("title", ChattingFragment.this.f30629p1);
                    C37442g.m153806d(ChattingFragment.this, intent, 65337);
                }
                ChattingFragment.this.f30582L.f34652a.setVisibility(8);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$s$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ChattingFragment.this.f30582L.f34652a.setVisibility(8);
                C10010d0.f33492a.add(ChattingFragment.this.f30640v);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$s$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChattingFragment.this.f30582L.f34652a.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9175s() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null || C26119y.m106919e0(ChattingFragment.this.getContext())) {
                return;
            }
            ChatLiveList chatLiveList = (ChatLiveList) obj;
            if (chatLiveList.getLiveList() == null || chatLiveList.getLiveList().isEmpty()) {
                return;
            }
            ChattingFragment.this.f30582L.f34652a.setVisibility(0);
            ChattingFragment.this.f30582L.f34653b.setText(String.format("有%d个直播正在进行，点击查看", Integer.valueOf(chatLiveList.getLiveList().size())));
            ChattingFragment.this.f30582L.f34652a.setOnClickListener(new a(chatLiveList));
            ChattingFragment.this.f30582L.f34654c.setOnClickListener(new b());
            ChattingFragment.this.f30584N.postDelayed(new c(), 10000L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$s0 */
    public class RunnableC9176s0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9176s0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingFragment chattingFragment = ChattingFragment.this;
            chattingFragment.f30579I.showAsDropDown(chattingFragment.f30624n, (int) (-C6514d.m23592a(chattingFragment.getContext(), 12.0f)), (int) (-C6514d.m23592a(ChattingFragment.this.getContext(), 136.0f)), GravityCompat.END);
            C6778g.m24682d().m24684b(ChattingFragment.this.f30579I);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$s1 */
    public class C9177s1 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ List f30807a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$s1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public a(final Attachment val$attachment) {
                this.val$attachment = val$attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChattingFragment.this.m35625Pd(this.val$attachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9177s1(final List val$list) {
            this.f30807a = val$list;
        }

        /* renamed from: a */
        public Void m35736a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "sendAttachmentList list" + this.f30807a);
            for (Attachment attachment : this.f30807a) {
                SystemClock.sleep(180L);
                ChattingFragment.this.getActivity().runOnUiThread(new a(attachment));
                SystemClock.sleep(180L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35736a = m35736a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35736a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$s2 */
    public class C9178s2 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30809a;

        public C9178s2(final EMMessage val$emMessage) {
            this.f30809a = val$emMessage;
        }

        /* renamed from: a */
        public Void m35737a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C10209f.m38994b(this.f30809a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35737a = m35737a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35737a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$t */
    public class RunnableC9179t implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9179t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingFragment.this.f30607c0 = false;
            EMGroup group = EMClient.getInstance().groupManager().getGroup(ChattingFragment.this.f30638u.m693e());
            if (group != null) {
                ChattingFragment.this.f30638u = new C0139f(group);
                C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "silentTalk isUpdateSilentByCmd ");
                ChattingFragment.this.m35623Me(C8717g0.m33290k1(group), 10L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$t0 */
    public class RunnableC9180t0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9180t0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ChattingFragment.this.f30579I.dismiss();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$t1 */
    public class C9181t1 implements Observer<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ ChatCourseInfo f30811a;

        public C9181t1(final ChatCourseInfo val$chatCourseInfo) {
            this.f30811a = val$chatCourseInfo;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0083  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(@Nullable ContactPersonInfo personInfo) {
            String str;
            if (personInfo != null) {
                ChattingFragment.this.f30629p1 = personInfo.getShowName();
            }
            ChatCourseInfo chatCourseInfo = this.f30811a;
            if (chatCourseInfo != null) {
                String coursename = chatCourseInfo.getCoursename();
                String clazzName = this.f30811a.getClazzName();
                if (!TextUtils.isEmpty(coursename) && !TextUtils.isEmpty(clazzName)) {
                    str = ChattingFragment.this.getString(C8207R.string.message_tag_from) + coursename + Constants.ACCEPT_TIME_SEPARATOR_SERVER + clazzName;
                } else if (!TextUtils.isEmpty(coursename)) {
                    str = ChattingFragment.this.getString(C8207R.string.message_tag_from) + coursename;
                } else if (TextUtils.isEmpty(clazzName)) {
                    str = null;
                } else {
                    str = ChattingFragment.this.getString(C8207R.string.message_tag_from) + clazzName;
                }
            }
            if (TextUtils.isEmpty(str)) {
                ChattingFragment.this.f30618k.setVisibility(8);
                ChattingFragment.this.f30620l.setVisibility(0);
                ChattingFragment.this.f30621l1.setVisibility(0);
                ChattingFragment.this.f30623m1.setVisibility(8);
                ChattingFragment.this.f30620l.setOnClickListener(null);
                ChattingFragment chattingFragment = ChattingFragment.this;
                chattingFragment.f30620l.setText(chattingFragment.f30629p1);
            } else {
                ChattingFragment.this.f30621l1.setVisibility(8);
                ChattingFragment.this.f30623m1.setVisibility(0);
                ChattingFragment chattingFragment2 = ChattingFragment.this;
                chattingFragment2.f30625n1.setText(chattingFragment2.f30629p1);
                ChattingFragment.this.f30627o1.setText(str);
            }
            if (ChattingFragment.this.f30639u1 || personInfo == null || !C8750m3.m33574y(ChattingFragment.this.getContext()).m33588p(personInfo.getFid())) {
                ChattingFragment.this.f30583M.f34656a.setVisibility(8);
                return;
            }
            if (personInfo.getFid() != null && TextUtils.equals(personInfo.getFid(), "0")) {
                ChattingFragment chattingFragment3 = ChattingFragment.this;
                chattingFragment3.f30583M.m39065a(chattingFragment3.getString(C8207R.string.message_dialog_fraud_head_tips_0fid));
            }
            ChattingFragment.this.f30583M.f34656a.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$t2 */
    public class C9182t2 implements InterfaceC40499d<File> {
        public C9182t2() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            ChattingFragment.this.f30575E.setVisibility(8);
            if (file == null) {
                C6518a.m23606k(ChattingFragment.this.getContext(), "图片复制失败").m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChattingFragment.this.f30575E.setVisibility(8);
            C6518a.m23606k(ChattingFragment.this.getContext(), "图片复制失败").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$u */
    public class C9183u extends C26058b {
        public C9183u() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (((Boolean) obj).booleanValue()) {
                EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
                eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
                eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28066C));
                eMMessageCreateSendMessage.setTo(ChattingFragment.this.f30638u.m693e());
                eMMessageCreateSendMessage.setAttribute(NoticeSettingsActivity.f70937C0, -1);
                EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
                EMMessage eMMessageCreateSendMessage2 = EMMessage.createSendMessage(EMMessage.Type.TXT);
                EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
                ChatMessageTip chatMessageTip = new ChatMessageTip();
                chatMessageTip.setMsg("群聊人数超过200，已关闭显示消息已读功能");
                eMMessageCreateSendMessage2.setAttribute(C8560b.f28090a, C41243d.m166798a().m107913D(chatMessageTip));
                eMMessageCreateSendMessage2.addBody(eMTextMessageBody);
                eMMessageCreateSendMessage2.setFrom(eMMessageCreateSendMessage.getFrom());
                eMMessageCreateSendMessage2.setTo(eMMessageCreateSendMessage.getTo());
                eMMessageCreateSendMessage2.setChatType(eMMessageCreateSendMessage.getChatType());
                eMMessageCreateSendMessage2.setMsgTime(eMMessageCreateSendMessage.getMsgTime());
                C8717g0.m33237I0(eMMessageCreateSendMessage2);
                ChattingFragment.this.m35696zd();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$u0 */
    public class RunnableC9184u0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9184u0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingFragment chattingFragment = ChattingFragment.this;
            chattingFragment.f30587P0.m32634C1(chattingFragment.f30644x, false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$u1 */
    public class C9185u1 extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24199o f30815a;

        public C9185u1(final InterfaceC24199o val$loadPersonListener) {
            this.f30815a = val$loadPersonListener;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            InterfaceC24199o interfaceC24199o;
            List list = (List) obj;
            if (list == null || list.isEmpty() || (interfaceC24199o = this.f30815a) == null) {
                return;
            }
            interfaceC24199o.mo33706b((ContactPersonInfo) list.get(0));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$u2 */
    public class C9186u2 implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30817a;

        /* renamed from: b */
        public final /* synthetic */ boolean f30818b;

        public C9186u2(final EMMessage val$emMessage, final boolean val$isBatch) {
            this.f30817a = val$emMessage;
            this.f30818b = val$isBatch;
        }

        /* renamed from: a */
        public File m35740a() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) this.f30817a.getBody();
            if (TextUtils.isEmpty(eMImageMessageBody.getLocalUrl())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            File file = new File(eMImageMessageBody.getLocalUrl());
            if (file.isFile()) {
                ChattingFragment.this.m35575se(file.getAbsolutePath(), this.f30818b);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return file;
            }
            String remoteUrl = eMImageMessageBody.getRemoteUrl();
            File file2 = new File(C10013f.m38218b(ChattingFragment.this.f30644x, remoteUrl));
            if (file2.isFile()) {
                ChattingFragment.this.m35575se(file2.getAbsolutePath(), this.f30818b);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return file2;
            }
            ChattingFragment.this.f30633r1 = eMImageMessageBody.thumbnailLocalPath();
            ChattingFragment chattingFragment = ChattingFragment.this;
            chattingFragment.m35575se(chattingFragment.f30633r1, this.f30818b);
            try {
                File file3 = ComponentCallbacks2C5403c.m17354E(ChattingFragment.this.getContext()).load(remoteUrl).m17534a1(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                if (file3 != null && file3.exists() && file3.isFile()) {
                    C22784o.m91408h(file3, file2);
                    if (!file2.isFile()) {
                        file2 = file3;
                    }
                    if (TextUtils.equals(ChattingFragment.this.f30633r1, ChattingFragment.this.m35491Ub())) {
                        ChattingFragment.this.m35575se(file2.getAbsolutePath(), this.f30818b);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return file2;
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            } catch (ExecutionException e12) {
                e12.printStackTrace();
            }
            File file4 = new File(eMImageMessageBody.thumbnailLocalPath());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return file4;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM35740a = m35740a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM35740a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$v */
    public class C9187v implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f30820a;

        public C9187v(final EMGroup val$group) {
            this.f30820a = val$group;
        }

        /* renamed from: a */
        public Void m35741a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingFragment.this.f30588Q.m33703g(this.f30820a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35741a = m35741a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35741a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$v0 */
    public class RunnableC9188v0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9188v0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingFragment.this.f30624n.setDisableSelection(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$v1 */
    public class ViewOnClickListenerC9189v1 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30822a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30823b;

        public ViewOnClickListenerC9189v1(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30822a = val$emMessage;
            this.f30823b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f30822a.getType() == EMMessage.Type.IMAGE) {
                ChattingFragment.this.m35606zb(this.f30822a);
            } else if (this.f30823b == null) {
                ChattingFragment.this.m35592wb(this.f30822a);
            } else {
                C17351f.m67367c(ChattingFragment.this.getContext(), this.f30823b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$v2 */
    public class RunnableC9190v2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$imagePath;
        final /* synthetic */ boolean val$isBatch;

        public RunnableC9190v2(final String val$imagePath, final boolean val$isBatch) {
            this.val$imagePath = val$imagePath;
            this.val$isBatch = val$isBatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$imagePath == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                C17351f.m67372h(ChattingFragment.this.getContext(), this.val$imagePath, this.val$isBatch);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$w */
    public class C9191w implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ int[] f30825a;

        /* renamed from: b */
        public final /* synthetic */ String f30826b;

        public C9191w(final int[] val$errorCode, final String val$groupId) {
            this.f30825a = val$errorCode;
            this.f30826b = val$groupId;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            if (C26119y.m106919e0(ChattingFragment.this.getContext())) {
                return;
            }
            ChattingFragment.this.mo35648af(emGroup);
            if (emGroup != null) {
                ChattingFragment.this.m35618Je();
                return;
            }
            int i11 = this.f30825a[0];
            if (i11 == 606 || i11 == 602 || i11 == 600) {
                if (i11 == 602) {
                    C6518a.m23606k(ChattingFragment.this.getContext(), "你已不在该群聊").m23623s();
                } else {
                    C6518a.m23606k(ChattingFragment.this.getContext(), "群聊已解散").m23623s();
                }
                C6335d.m22919d().m23008u().mo22907e(ChattingFragment.f30529B1, this.f30826b + " = 群聊错误deleteConversation = " + this.f30825a[0]);
                EMClient.getInstance().chatManager().deleteConversation(this.f30826b, true);
                EventBus.getDefault().post(new C32564n(this.f30826b));
                new C15932u().m61548p(ChattingFragment.this.getContext(), ChattingFragment.this.f30640v);
                ChattingFragment.this.m35663gd();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "loadGroupDetail e.." + throwable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$w0 */
    public class RunnableC9192w0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9192w0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "deleteConversation onError GROUP_NOT_JOINED");
            C8717g0.m33263a0(ChattingFragment.this.getContext(), ChattingFragment.this.f30640v);
            C6518a.m23606k(ChattingFragment.this.getContext(), "您已不在该群组").m23623s();
            new C15932u().m61548p(ChattingFragment.this.getContext(), ChattingFragment.this.f30640v);
            ChattingFragment.this.m35663gd();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$w1 */
    public class ViewOnClickListenerC9193w1 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30828a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30829b;

        public ViewOnClickListenerC9193w1(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30828a = val$emMessage;
            this.f30829b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingFragment.this.m35584ud(this.f30828a, this.f30829b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$w2 */
    public class C9194w2 implements InterfaceC40499d<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30831a;

        public C9194w2(final EMMessage val$emMessage) {
            this.f30831a = val$emMessage;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            ChattingFragment.this.f30575E.setVisibility(8);
            if (file != null && file.exists() && file.isFile()) {
                new EMImageMessageBody(file).setSendOriginalImage(true);
                ((EMImageMessageBody) this.f30831a.getBody()).getRemoteUrl();
                ChattingFragment.this.m35453Mb(file.getPath(), "");
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChattingFragment.this.f30575E.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$x */
    public class C9195x implements InterfaceC40498c<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String f30833a;

        /* renamed from: b */
        public final /* synthetic */ boolean f30834b;

        /* renamed from: c */
        public final /* synthetic */ int[] f30835c;

        public C9195x(final String val$groupId, final boolean val$refreshMember, final int[] val$errorCode) {
            this.f30833a = val$groupId;
            this.f30834b = val$refreshMember;
            this.f30835c = val$errorCode;
        }

        /* renamed from: a */
        public EMGroup m35744a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMGroup eMGroupM33303p0 = C8717g0.m33303p0(this.f30833a, this.f30834b);
                C8717g0.m33259Y(eMGroupM33303p0);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return eMGroupM33303p0;
            } catch (HyphenateException e11) {
                this.f30835c[0] = e11.getErrorCode();
                C6335d.m22919d().m23008u().mo22907e(ChattingFragment.f30529B1, this.f30833a + " = loadGroupDetail error = " + this.f30835c[0]);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM35744a = m35744a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM35744a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$x0 */
    public class RunnableC9196x0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9196x0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ChattingFragment.this.f30598X0 != null && ChattingFragment.this.f30598X0.isShowing()) {
                ChattingFragment.this.f30598X0.dismiss();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$x1 */
    public class ViewOnClickListenerC9197x1 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30837a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30838b;

        public ViewOnClickListenerC9197x1(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30837a = val$emMessage;
            this.f30838b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingFragment.this.m35454Md(this.f30837a, this.f30838b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$x2 */
    public class C9198x2 implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30840a;

        public C9198x2(final EMMessage val$emMessage) {
            this.f30840a = val$emMessage;
        }

        /* renamed from: a */
        public File m35745a() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) this.f30840a.getBody();
            if (TextUtils.isEmpty(eMImageMessageBody.getLocalUrl())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            File file = new File(eMImageMessageBody.getLocalUrl());
            if (file.exists() && file.isFile()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return file;
            }
            String remoteUrl = eMImageMessageBody.getRemoteUrl();
            File file2 = new File(C10013f.m38218b(ChattingFragment.this.f30644x, remoteUrl));
            if (file.exists() && file2.isFile()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return file2;
            }
            try {
                File file3 = ComponentCallbacks2C5403c.m17354E(ChattingFragment.this.getContext()).load(remoteUrl).m17534a1(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                if (file3 != null && file3.exists() && file3.isFile()) {
                    if (C33959e.m137120a(file3, file2)) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return file2;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return file3;
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(ChattingFragment.f30529B1, "onForwardEmMessage e", e11);
            }
            File file4 = new File(eMImageMessageBody.thumbnailLocalPath());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return file4;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM35745a = m35745a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM35745a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$y */
    public class C9199y implements Observer<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ Bundle f30842a;

        /* renamed from: b */
        public final /* synthetic */ String f30843b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$y$a */
        public class a implements InterfaceC24199o {
            public a() {
            }

            @Override // com.chaoxing.study.contacts.InterfaceC24199o
            /* renamed from: b */
            public void mo33706b(ContactPersonInfo person) {
                if (person == null || !TextUtils.equals(ChattingFragment.this.f30636t.getUid(), person.getUid())) {
                    return;
                }
                ChattingFragment chattingFragment = ChattingFragment.this;
                chattingFragment.f30636t = person;
                chattingFragment.f30572C.setVisibility(0);
                ChattingFragment.this.updateTitle();
            }

            @Override // com.chaoxing.study.contacts.InterfaceC24199o
            /* renamed from: a */
            public void mo33705a() {
            }
        }

        public C9199y(final Bundle val$intent, final String val$imUsername) {
            this.f30842a = val$intent;
            this.f30843b = val$imUsername;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ContactPersonInfo contactPersonInfo) {
            ChattingFragment chattingFragment = ChattingFragment.this;
            chattingFragment.f30636t = contactPersonInfo;
            if (contactPersonInfo != null) {
                chattingFragment.f30572C.setVisibility(0);
                return;
            }
            String string = this.f30842a.getString("showUsername");
            ChattingFragment.this.f30636t = new ContactPersonInfo();
            ChattingFragment.this.f30636t.setUid(this.f30843b);
            if (TextUtils.isEmpty(string)) {
                string = this.f30843b;
            } else {
                String string2 = this.f30842a.getString(C40304w.f146837q);
                if (!TextUtils.isEmpty(string2)) {
                    ChattingFragment.this.f30636t.setPic(string2);
                }
                ChattingFragment chattingFragment2 = ChattingFragment.this;
                chattingFragment2.m35614Gd(string, this.f30843b, chattingFragment2.f30636t.getPic());
            }
            ChattingFragment.this.f30636t.setName(string);
            HashSet hashSet = new HashSet();
            hashSet.add(ChattingFragment.this.f30636t.getUid());
            ChattingFragment.this.m35638Wc(hashSet, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$y0 */
    public class C9200y0 implements EMMessageListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$y0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChattingFragment.this.updateTitle();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$y0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$list;

            public b(final List val$list) {
                this.val$list = val$list;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Iterator it = this.val$list.iterator();
                while (it.hasNext()) {
                    ChattingFragment.this.mo35687sc((EMMessage) it.next());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9200y0() {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onCmdMessageReceived(final List<EMMessage> list) {
            ChattingFragment.this.f30584N.postDelayed(new b(list), 100L);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onGroupMessageRead(List list) {
            C33720e.m136574b(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessageContentChanged(EMMessage eMMessage, String str, long j11) {
            C33720e.m136576d(this, eMMessage, str, j11);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessagePinChanged(String str, String str2, EMMessagePinInfo.PinOperation pinOperation, EMMessagePinInfo eMMessagePinInfo) {
            C33720e.m136578f(this, str, str2, pinOperation, eMMessagePinInfo);
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageRead(List<EMMessage> list) {
            boolean z11 = false;
            for (EMMessage eMMessage : list) {
                if (eMMessage != null && eMMessage.getTo().equals(ChattingFragment.this.f30640v)) {
                    z11 = true;
                }
            }
            if (z11) {
                ChattingFragment.this.f30587P0.m32692h1();
            }
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessageRecalledWithExt(List list) {
            C33720e.m136581i(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageReceived(List<EMMessage> list) {
            boolean z11 = false;
            for (EMMessage eMMessage : list) {
                if (ChattingFragment.this.m35619Kc(eMMessage)) {
                    if (eMMessage.direct() == EMMessage.Direct.RECEIVE) {
                        ChattingFragment.m35428H9(ChattingFragment.this);
                    }
                    eMMessage.setUnread(false);
                    if (EMClient.getInstance().chatManager().getMessage(eMMessage.getMsgId()) != null) {
                        EMClient.getInstance().chatManager().updateMessage(eMMessage);
                    }
                    ChattingFragment chattingFragment = ChattingFragment.this;
                    if (chattingFragment.f30597X == C10883e.f36829M && chattingFragment.f30587P0.m32656R0()) {
                        ChattingFragment.this.f30600Y0.removeMessageInCache(eMMessage.getMsgId());
                    } else {
                        z11 = true;
                    }
                    if (!TextUtils.isEmpty(eMMessage.getStringAttribute("classInfo", null))) {
                        ChattingFragment.this.f30584N.post(new a());
                    }
                }
            }
            if (z11) {
                ChattingFragment.this.m35696zd();
            }
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onReactionChanged(List list) {
            C33720e.m136582j(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onReadAckForGroupMessageUpdated() {
            C33720e.m136583k(this);
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageDelivered(List<EMMessage> list) {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageRecalled(List<EMMessage> list) {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageChanged(EMMessage emMessage, Object o11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$y1 */
    public class ViewOnClickListenerC9201y1 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f30847a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f30848b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f30849c;

        public ViewOnClickListenerC9201y1(final boolean val$finalIsTextMixings, final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30847a = val$finalIsTextMixings;
            this.f30848b = val$emMessage;
            this.f30849c = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f30847a) {
                ChattingFragment.this.m35463Ob(this.f30848b);
            } else {
                ChattingFragment.this.m35537hd(this.f30848b, this.f30849c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$y2 */
    public class C9202y2 implements InterfaceC40498c<Boolean> {
        public C9202y2() {
        }

        /* renamed from: a */
        public Boolean m35747a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(ChattingFragment.f30529B1, "init markMessagesAsRead");
            ChattingFragment chattingFragment = ChattingFragment.this;
            chattingFragment.f30591T.m33850T1(chattingFragment.f30644x);
            EventBus.getDefault().post(new C32561l0());
            EventBus.getDefault().post(new C32586y(ChattingFragment.this.f30640v));
            Boolean boolValueOf = Boolean.valueOf(ChattingFragment.this.m35486Tc());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM35747a = m35747a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM35747a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$z */
    public class HandlerC9203z extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC9203z() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingFragment.this.f30646y.setVoiceLevel(msg.what / 2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$z0 */
    public class RunnableC9204z0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$silent;

        public RunnableC9204z0(final boolean val$silent) {
            this.val$silent = val$silent;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            boolean z12;
            ChatMsgReply chatMsgReply;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ChattingFragment.this.isAdded()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            String uid = AccountManager.m97946E().m97969F().getUid();
            C0139f c0139f = ChattingFragment.this.f30638u;
            if (c0139f != null && C8717g0.m33264a1(c0139f.m692d(), uid)) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (this.val$silent && !z11) {
                z12 = true;
            } else {
                z12 = false;
            }
            ChattingFragment.this.f30573C0 = z12;
            if (z12) {
                ChattingFragment.this.m35560oe();
                ChattingFragment.this.f30580J.setVisibility(0);
                ChattingFragment.this.f30630q.m34520R9();
                ChattingFragment.this.f30630q.m34518P9();
                ChattingFragment.this.f30630q.m34521S9(true);
            } else {
                String strM35480Sb = ChattingFragment.this.m35480Sb();
                String strM35485Tb = ChattingFragment.this.m35485Tb();
                if (!TextUtils.isEmpty(strM35480Sb) || !TextUtils.isEmpty(strM35485Tb)) {
                    if (!TextUtils.isEmpty(strM35485Tb)) {
                        chatMsgReply = (ChatMsgReply) C41243d.m166798a().m107935r(strM35485Tb, ChatMsgReply.class);
                    } else {
                        chatMsgReply = null;
                    }
                    ChattingFragment chattingFragment = ChattingFragment.this;
                    chattingFragment.f30630q.m34541pa(strM35480Sb, chatMsgReply, chattingFragment.f30614i);
                }
                ChattingFragment.this.f30630q.m34521S9(false);
                ChattingFragment.this.f30580J.setVisibility(8);
                if (this.val$silent) {
                    ChattingFragment chattingFragment2 = ChattingFragment.this;
                    chattingFragment2.f30630q.m34542qa(chattingFragment2.m35660fc());
                } else {
                    ChattingFragment.this.f30630q.m34542qa("");
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$z1 */
    public class ViewOnClickListenerC9205z1 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30852a;

        public ViewOnClickListenerC9205z1(final EMMessage val$emMessage) {
            this.f30852a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingFragment.this.m35406Ce(this.f30852a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$z2 */
    public class C9206z2 implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f30854a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$z2$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                if (ChattingFragment.this.getContext() == null) {
                    return;
                }
                C6518a.m23606k(ChattingFragment.this.getContext(), message).m23623s();
            }
        }

        public C9206z2(final Attachment val$attachment) {
            this.f30854a = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            if (ChattingFragment.this.getContext() == null) {
                return;
            }
            C10400s.m39658n(ChattingFragment.this.getContext()).m39680s(ChattingFragment.this.getContext(), this.f30854a, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* renamed from: Ic */
    public static boolean m35437Ic(C0139f emGroup) {
        if (emGroup != null && !"".equals(emGroup.m694f())) {
            if (!emGroup.m694f().endsWith("_" + emGroup.m693e())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: Oc */
    private void m35464Oc() {
        m35469Pc(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jd */
    public void m35544jd(EMMessage emMessage, Attachment attachment) {
        m35509Ze(true);
        C8799w2.m34224r().m34226c(this.f30644x, emMessage, attachment);
        mo34254H1(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wb */
    public void m35592wb(EMMessage emMessage) {
        m35597xb(emMessage, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zb */
    public void m35606zb(EMMessage emMessage) {
        m35394Ab(emMessage, false);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: I6 */
    public boolean mo32473I6(final EMMessage message, boolean original) {
        return mo35653ce(message, null, original);
    }

    /* renamed from: ae */
    public boolean m35647ae(final EMMessage message) {
        return mo32473I6(message, false);
    }

    /* renamed from: be */
    public boolean m35650be(final EMMessage message, InterfaceC0113c callBack) {
        return m35655de(message, null, false, callBack);
    }

    /* renamed from: ce */
    public boolean mo35653ce(EMMessage message, Attachment attachment, boolean original) {
        return m35655de(message, null, original, null);
    }

    /* renamed from: ke */
    public void m35669ke(CharSequence content, ChatMsgReply chatMsgReply, InterfaceC24110v operable) {
        m35671le(content, chatMsgReply, operable, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        Attachment attachment;
        ArrayList parcelableArrayListExtra;
        Parcelable[] parcelableArrayExtra;
        Attachment attachment2;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        JCameraResult jCameraResult;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65313) {
            m35690ue(System.currentTimeMillis());
            if (resultCode != -1 || data == null || (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) == null) {
                return;
            }
            int optMode = jCameraResult.getOptMode();
            if (optMode != 1) {
                if (optMode == 2) {
                    m35656df(jCameraResult.getVideoUri());
                    return;
                }
                return;
            }
            List<Uri> imageUris = jCameraResult.getImageUris();
            if (imageUris == null || imageUris.isEmpty()) {
                return;
            }
            Iterator<Uri> it = imageUris.iterator();
            while (it.hasNext()) {
                m35646Zd(m35609Bb(it.next().getSchemeSpecificPart()));
            }
            String ocrResult = jCameraResult.getOcrResult();
            if (!TextUtils.isEmpty(ocrResult)) {
                ocrResult = ((Object) Html.fromHtml(ocrResult)) + "";
            }
            if (TextUtils.isEmpty(ocrResult)) {
                return;
            }
            m35669ke(ocrResult, null, null);
            return;
        }
        if (requestCode == 65316) {
            if (resultCode != 1 && resultCode == 2) {
                getActivity().setResult(2);
                m35663gd();
                return;
            }
            return;
        }
        if (requestCode == 65314) {
            if (resultCode != -1 || data == null) {
                return;
            }
            C8750m3.m33574y(getContext()).m33586n(this.f30640v, new C9152m1(data));
            return;
        }
        if (requestCode == 65317) {
            if (resultCode != -1 || data == null) {
                return;
            }
            String stringExtra2 = data.getStringExtra("_note_data_holder_id");
            ArrayList arrayList = new ArrayList();
            if (!C26117w.m106867s(stringExtra2) && (dataHolderM31229e = DataHolder.m31229e(stringExtra2, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                arrayList.addAll(selectNoteData);
            }
            if (arrayList.size() > 10) {
                C6518a.m23606k(getContext(), "选择笔记数最多为10").m23623s();
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Parcelable parcelable = (Parcelable) it2.next();
                    if (parcelable instanceof NoteBook) {
                        List<Attachment> listM54310f = C14130c.m54310f(getContext(), (NoteBook) parcelable);
                        if (listM54310f != null && !listM54310f.isEmpty()) {
                            arrayList2.addAll(listM54310f);
                        }
                    } else if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                        Attachment attachmentM51837a = C13449m.m51837a(getContext(), (Note) parcelable, AccountManager.m97946E().m97969F());
                        if (attachmentM51837a != null) {
                            arrayList2.add(attachmentM51837a);
                        }
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            m35630Rd(arrayList2);
            return;
        }
        if (requestCode == 65363) {
            if (resultCode != -1 || data == null || (attachment2 = (Attachment) data.getParcelableExtra("noteAttachment")) == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(attachment2);
            m35630Rd(arrayList3);
            return;
        }
        if (requestCode == 65318 || requestCode == 65320 || requestCode == 65321 || requestCode == 65328 || requestCode == 65360 || requestCode == 65362) {
            if (resultCode != -1 || data == null) {
                return;
            }
            m35630Rd(data.getParcelableArrayListExtra("attachmentList"));
            return;
        }
        if (requestCode == 65337) {
            if (resultCode != -1 || data == null) {
                return;
            }
            this.f30584N.postDelayed(new RunnableC9157n1((ChatLiveInfo2) data.getParcelableExtra("chatLiveInfo")), 100L);
            return;
        }
        if (requestCode == 65346) {
            if (resultCode != -1 || data == null) {
                return;
            }
            m35625Pd((Attachment) data.getParcelableExtra("attachment"));
            return;
        }
        if (requestCode == 65350 && data != null) {
            if (resultCode == -1) {
                ArrayList<ConversationInfo> parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedItems");
                if ((parcelableArrayListExtra2 != null ? parcelableArrayListExtra2.size() : 0) > 10) {
                    C6518a.m23606k(getContext(), "选择群聊数最多为10").m23623s();
                    return;
                } else {
                    if (parcelableArrayListExtra2 != null) {
                        m35487Td(parcelableArrayListExtra2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (requestCode == 65331) {
            if (resultCode != -1 || data == null) {
                return;
            }
            m35656df(data.getData());
            return;
        }
        if (requestCode == 65332) {
            if (resultCode != -1 || data == null) {
                return;
            }
            m35656df(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
            return;
        }
        if (requestCode == 65353) {
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "REQUEST_CODE_SELECT_SDCARD_FILE");
            if (resultCode != -1 || data == null || (parcelableArrayExtra = data.getParcelableArrayExtra("files")) == null || parcelableArrayExtra.length <= 0) {
                return;
            }
            CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
            ArrayList arrayList4 = new ArrayList();
            int length = cxFileArr.length;
            while (i < length) {
                arrayList4.add(cxFileArr[i].uri());
                i++;
            }
            UploadParams uploadParams = new UploadParams();
            uploadParams.setDestination("/Upload-Files");
            uploadParams.setMode(2);
            startActivityForResult(C10363n.m39540a(getContext(), arrayList4, uploadParams), 65367);
            return;
        }
        if (requestCode == 65367) {
            if (resultCode != -1 || data == null || (parcelableArrayListExtra = data.getParcelableArrayListExtra("data")) == null || parcelableArrayListExtra.isEmpty()) {
                return;
            }
            m35630Rd(C10355f0.m39484i(parcelableArrayListExtra));
            return;
        }
        if (requestCode == 65361) {
            if (resultCode != -1 || data == null || (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) == null) {
                return;
            }
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(attachment);
            m35630Rd(arrayList5);
            return;
        }
        if (requestCode == 65364) {
            if (resultCode == -1) {
                m35509Ze(false);
                return;
            }
            return;
        }
        if (requestCode == 65284) {
            if (resultCode == -1) {
                this.f30635s1 = true;
                C10007c.m38182a(getContext(), this.f30640v, this.f30636t);
                return;
            }
            return;
        }
        if (requestCode == 10500) {
            if (C22672a.m90856a(getContext())) {
                m35659fb();
                return;
            } else if (!C22672a.m90858c(getContext())) {
                C6518a.m23606k(getContext(), "开启位置信息服务失败").m23623s();
                return;
            } else {
                C6518a.m23606k(getContext(), "未开启高精度位置信息服务").m23623s();
                m35659fb();
                return;
            }
        }
        if (requestCode == 16529) {
            m35488Te();
            return;
        }
        if (requestCode == 10501) {
            if (C22672a.m90859d(getContext())) {
                m35659fb();
                return;
            } else {
                C6518a.m23605j(getContext(), C8207R.string.public_permission_get_location_failed).m23623s();
                return;
            }
        }
        if (requestCode != 65366 || resultCode != -1 || data == null || (stringExtra = data.getStringExtra("filePath")) == null) {
            return;
        }
        m35643Yd(new File(stringExtra), true);
    }

    /* renamed from: pd */
    public void m35680pd(String data) {
        m35682qd(data, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingFragment$p */
    public static /* synthetic */ class C9163p {

        /* renamed from: a */
        public static final /* synthetic */ int[] f30777a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f30778b;

        static {
            int[] iArr = new int[PopupItemButton.values().length];
            f30778b = iArr;
            try {
                iArr[PopupItemButton.BUTTON_COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30778b[PopupItemButton.BUTTON_TODO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30778b[PopupItemButton.BUTTON_SAVE_TO_CLOUD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30778b[PopupItemButton.BUTTON_FORWARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30778b[PopupItemButton.BUTTON_DELETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30778b[PopupItemButton.BUTTON_WITHDRAW.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f30778b[PopupItemButton.BUTTON_TO_TEXT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f30778b[PopupItemButton.BUTTON_EDIT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f30778b[PopupItemButton.BUTTON_MULTI_SELECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f30778b[PopupItemButton.BUTTON_REPLY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f30778b[PopupItemButton.BUTTON_REPLY_PERSON.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f30778b[PopupItemButton.BUTTON_REPORT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr2 = new int[EMMessage.Type.values().length];
            f30777a = iArr2;
            try {
                iArr2[EMMessage.Type.TXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f30777a[EMMessage.Type.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f30777a[EMMessage.Type.VOICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f30777a[EMMessage.Type.CMD.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* renamed from: Ab */
    private void m35394Ab(EMMessage emMessage, boolean isBatch) {
        this.f30575E.setVisibility(0);
        C40496a.m164887c().m31224b(new C9186u2(emMessage, isBatch), this.f30599Y).mo31205b(new C9182t2());
    }

    /* renamed from: Ac */
    private boolean m35395Ac() {
        List<String> listM33365s0 = this.f30603a0.m33365s0(this.f30640v);
        this.f30590S = listM33365s0;
        if (listM33365s0 == null || listM33365s0.isEmpty()) {
            return false;
        }
        this.f30603a0.m33353W(this.f30640v);
        this.f30628p.setVisibility(0);
        this.f30628p.setOnClickListener(this);
        this.f30577G.setVisibility(8);
        this.f30626o.setVisibility(8);
        this.f30628p.setText(getString(C8207R.string.chat_new_group_public, Integer.valueOf(this.f30590S.size())));
        return true;
    }

    /* renamed from: Ae */
    private void m35397Ae() {
        ViewOnClickListenerC10202c viewOnClickListenerC10202c = new ViewOnClickListenerC10202c(getContext());
        viewOnClickListenerC10202c.m38958b(new C9121g0());
        viewOnClickListenerC10202c.showAtLocation(this.f30618k, 80, 0, 0);
    }

    /* renamed from: Bd */
    private void m35400Bd() {
        getActivity().registerReceiver(this.f30570A1, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"), C41380a.m167629a(getContext()), null);
    }

    /* renamed from: Cc */
    private void m35404Cc() {
        int unreadMsgCount = this.f30644x.getUnreadMsgCount();
        if (unreadMsgCount >= 20) {
            C40496a.m164887c().m31224b(new C9171r(this.f30644x.getLastMessage().getMsgId(), unreadMsgCount), this.f30599Y).mo31205b(new C9167q(unreadMsgCount));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cd */
    public File m35405Cd(File file) {
        if (file == null || !file.isFile()) {
            return null;
        }
        File directory = C39258a.m159705g(getContext(), C39258a.f142641e, new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        File file2 = new File(directory, C0096f.f297g + new SimpleDateFormat(C37316a.f137891a).format(new Date()) + C19747o.f72588d);
        C26119y.m106922g(file, file2);
        return file2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ce */
    public void m35406Ce(final EMMessage emMessage) {
        new CustomerDialog(getContext()).m24883z(C8207R.string.del_chat_message_tip).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC9153m2(emMessage)).m24862G(C8207R.string.cancel, null).show();
    }

    /* renamed from: Db */
    private void m35409Db(boolean isBatch, String text) {
        if (isBatch) {
            m35611Cb(text);
        } else {
            m35602yb(text);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Dd */
    public File m35411Dd(File file) {
        if (file == null || !file.isFile()) {
            return null;
        }
        File directory = C39258a.m159705g(getContext(), C39258a.f142641e, new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        File file2 = new File(directory, "语音" + new SimpleDateFormat(C37316a.f137891a).format(new Date()) + C23912c.f89897h);
        C26119y.m106922g(file, file2);
        return file2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Eb */
    public void m35415Eb(EMMessage emMessage) {
        this.f30644x.removeMessage(emMessage.getMsgId());
        if (this.f30614i && this.f30644x.getAllMsgCount() <= 1) {
            EMMessage lastMessage = this.f30644x.getLastMessage();
            long msgTime = emMessage.getMsgTime();
            if (lastMessage != null) {
                if (!C10041z.m38348c(lastMessage)) {
                    return;
                }
                C6335d.m22919d().m23008u().mo22909i(f30529B1, "deleteConversation delMessage");
                C8717g0.m33263a0(getContext(), this.f30640v);
            }
            EMMessage eMMessageM38346a = C10041z.m38346a();
            eMMessageM38346a.setMsgTime(msgTime);
            eMMessageM38346a.setFrom(AccountManager.m97946E().m97969F().getUid());
            eMMessageM38346a.setTo(this.f30640v);
            C8717g0.m33237I0(eMMessageM38346a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ec */
    public void m35416Ec(ArrayList<TopicFolder> listSelected, List<Group> otherGroup) {
        Attachment attachmentMo63293e;
        if (listSelected == null || listSelected.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<TopicFolder> it = listSelected.iterator();
        Group group = null;
        while (it.hasNext()) {
            TopicFolder next = it.next();
            if (otherGroup != null && otherGroup.size() > 0) {
                for (int i11 = 0; i11 < otherGroup.size(); i11++) {
                    if (otherGroup.get(i11).getId().equals(String.valueOf(next.getCircleId()))) {
                        group = otherGroup.get(i11);
                    }
                }
            }
            if (group != null && (attachmentMo63293e = C40307a.m163716j().mo63293e(next, group)) != null) {
                arrayList.add(attachmentMo63293e);
            }
        }
        m35630Rd(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ed */
    public void m35417Ed(String type) {
        Intent intent = new Intent(getContext(), (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        if (TextUtils.isEmpty(this.f30640v)) {
            m35482Se(type, bundle, intent);
        } else {
            this.f30641v1.m38353d(this.f30640v).observe(this, new C9155n(bundle, type, intent));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ee */
    public void m35418Ee(ChatGroupPublicBean bean) {
        if (bean == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "showGroupPublicDialog..");
        new GroupPublicDialog(getContext(), bean).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fc */
    public void m35422Fc(ArrayList<Topic> listSelected) {
        if (listSelected == null || listSelected.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Topic> it = listSelected.iterator();
        while (it.hasNext()) {
            Attachment attachmentMo63290b = C40307a.m163716j().mo63290b(it.next());
            if (attachmentMo63290b != null) {
                arrayList.add(attachmentMo63290b);
            }
        }
        m35630Rd(arrayList);
    }

    /* renamed from: H9 */
    public static /* synthetic */ int m35428H9(ChattingFragment chattingFragment) {
        int i11 = chattingFragment.f30609d1;
        chattingFragment.f30609d1 = i11 + 1;
        return i11;
    }

    /* renamed from: Hc */
    private boolean m35431Hc() {
        AudioManager audioManager = this.f30602Z0;
        if (audioManager != null) {
            return audioManager.isWiredHeadsetOn();
        }
        return false;
    }

    /* renamed from: He */
    private void m35433He() {
        AlbumItem albumItemM91292e;
        C22758b c22758b = this.f30586P;
        if (c22758b == null || (albumItemM91292e = c22758b.m91292e(getActivity())) == null) {
            return;
        }
        if (albumItemM91292e.getTokenTime() > m35652cc() && System.currentTimeMillis() - albumItemM91292e.getTokenTime() <= 600000) {
            m35690ue(albumItemM91292e.getTokenTime());
            String mediaPath = albumItemM91292e.getMediaPath();
            if (C26117w.m106867s(mediaPath)) {
                mediaPath = albumItemM91292e.getMediaPath();
            }
            if (C26117w.m106867s(mediaPath)) {
                return;
            }
            ComponentCallbacks2C5403c.m17356G(this).load(mediaPath).m17547m1(this.f30579I.f33024a);
            this.f30579I.m37962c(mediaPath);
            this.f30584N.postDelayed(new RunnableC9176s0(), 300L);
            this.f30584N.postDelayed(new RunnableC9180t0(), 5300L);
        }
    }

    /* renamed from: Ib */
    private void m35436Ib(List<PopupItemButton> listPopupBtn) {
        PopupItemButton popupItemButton = PopupItemButton.BUTTON_FORWARD;
        if (listPopupBtn.contains(popupItemButton)) {
            PopupItemButton popupItemButton2 = PopupItemButton.BUTTON_WITHDRAW;
            if (listPopupBtn.contains(popupItemButton2)) {
                boolean zRemove = listPopupBtn.remove(popupItemButton2);
                int iIndexOf = listPopupBtn.indexOf(popupItemButton);
                if (zRemove) {
                    listPopupBtn.add(iIndexOf, popupItemButton2);
                }
            }
        }
    }

    /* renamed from: Id */
    private void m35438Id(final EMMessage emMessage) {
        this.f30575E.setVisibility(0);
        C40496a.m164887c().m31224b(new C9099b3(emMessage), this.f30599Y).mo31205b(new C9094a3());
    }

    /* renamed from: Ie */
    private void m35439Ie() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24883z(C8207R.string.request_permission_location);
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterfaceOnClickListenerC9142k1());
        customerDialog.m24862G(R.string.cancel, new DialogInterfaceOnClickListenerC9147l1());
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kb */
    public void m35444Kb(EMMessage emMessage, Attachment attachment) {
        LiveStatus liveStatus;
        if (attachment != null && attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course.getType() == 4 && ((liveStatus = (LiveStatus) att_chat_course.getLiveStatus(LiveStatus.class)) == null || liveStatus.getForward() == 0)) {
                C6518a.m23606k(getContext(), "该直播不允许转发").m23623s();
                return;
            }
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(attachment);
        Account account = new Account();
        account.setUid(emMessage.getFrom());
        sourceData.setUser(account);
        C13449m.m51828R(this, sourceData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ke */
    public void m35446Ke(final EMMessage emMessage) {
        new CustomerDialog(getContext()).m24883z(C8207R.string.withdraw_chat_message_tip).m24867L(C8207R.string.message_notice_recall, new DialogInterfaceOnClickListenerC9162o2(emMessage)).m24862G(C8207R.string.cancel, null).show();
    }

    /* renamed from: Lb */
    private void m35449Lb(EMMessage.Type type, EMMessageBody messageBody) {
        ChatMessageBody chatMessageBody = new ChatMessageBody();
        chatMessageBody.setType(type);
        chatMessageBody.setMessageBody(messageBody);
        m35624Pb(chatMessageBody);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Mb */
    public void m35453Mb(String filePath, String url) {
        ArrayList arrayList = new ArrayList();
        ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
        forwardPictureInfo.setLocalPath(filePath);
        forwardPictureInfo.setImgUrl(url);
        arrayList.add(forwardPictureInfo);
        SourceData sourceData = new SourceData();
        sourceData.setPictureInfoList(arrayList);
        m35615Jb(2, sourceData, null, 16539);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Md */
    public void m35454Md(EMMessage emMessage, Attachment attachment) {
        if (attachment != null) {
            m35445Kd(attachment);
        } else {
            m35450Ld(emMessage);
        }
    }

    /* renamed from: Nb */
    private void m35457Nb(String message) {
        SourceData sourceData = new SourceData();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SourceData.ContentInfo(message));
        sourceData.setTextContent(arrayList);
        m35615Jb(4, sourceData, null, 65365);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ob */
    public void m35463Ob(EMMessage emMessage) {
        SourceData sourceData = new SourceData();
        ArrayList arrayList = new ArrayList();
        SourceData.ContentInfo contentInfo = new SourceData.ContentInfo("");
        if (emMessage.getType() == EMMessage.Type.TXT) {
            contentInfo.setTextContent(((EMTextMessageBody) emMessage.getBody()).getMessage());
        }
        contentInfo.setTextMixings(emMessage.getStringAttribute(C8560b.f28125r0, ""));
        arrayList.add(contentInfo);
        sourceData.setTextContent(arrayList);
        m35615Jb(5, sourceData, null, 65365);
    }

    /* renamed from: Od */
    private void m35465Od(final EMMessage emMessage) {
        this.f30575E.setVisibility(0);
        C40496a.m164887c().m31224b(new C9109d3(emMessage), this.f30599Y).mo31205b(new C9104c3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qa */
    public void m35471Qa(String uid, String puid, boolean add, int requestCode) {
        ValidateFriendActivity.m100025u5(this, requestCode, uid, puid, !add);
    }

    /* renamed from: Qb */
    private void m35472Qb(final EMMessage emMessage) {
        this.f30575E.setVisibility(0);
        C40496a.m164887c().m31224b(new C9124g3(emMessage), this.f30599Y).mo31205b(new C9119f3(emMessage));
    }

    /* renamed from: Ra */
    private void m35475Ra(EMMessage emMessage, List<PopupItemButton> listPopupBtn) {
        if (emMessage.getBooleanAttribute(C8560b.f28094c, false)) {
            return;
        }
        PopupItemButton popupItemButton = PopupItemButton.BUTTON_FORWARD;
        if (listPopupBtn.contains(popupItemButton)) {
            listPopupBtn.add(listPopupBtn.indexOf(popupItemButton), PopupItemButton.BUTTON_REPLY);
        } else {
            listPopupBtn.add(PopupItemButton.BUTTON_REPLY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rb */
    public void m35476Rb(EMMessage emMessage, Attachment attachment) {
        UploadAttachment uploadAttachment = new UploadAttachment();
        uploadAttachment.setAttachment(attachment);
        uploadAttachment.setAttachmentType(26);
        uploadAttachment.setFrom(C10883e.f36879s);
        uploadAttachment.setId(this.f30640v);
        C8700c4.m33018k(getContext()).m33023h(uploadAttachment, new C9129h3(emMessage));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sb */
    public String m35480Sb() {
        String string = this.f30578H.getString("message_" + this.f30640v, "");
        return (string == null || string.length() <= 10000) ? string : string.substring(0, 10000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sd */
    public void m35481Sd(final List<CloudDiskFile1> listSelected) {
        if (listSelected == null || listSelected.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (CloudDiskFile1 cloudDiskFile1 : listSelected) {
            Attachment attachmentM39506t = C10355f0.m39506t(cloudDiskFile1);
            if (attachmentM39506t != null) {
                if (attachmentM39506t.getAtt_video() != null) {
                    arrayList2.add(attachmentM39506t.getAtt_video());
                }
                arrayList.add(attachmentM39506t);
            } else {
                arrayList.add(C13449m.m51851l(cloudDiskFile1));
            }
        }
        if (arrayList2.isEmpty()) {
            m35630Rd(arrayList);
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(arrayList2.size());
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            AttVideo attVideo = (AttVideo) arrayList2.get(i11);
            String coverUrl = attVideo.getCoverUrl();
            String strM4697f = C3030c.m4697f(coverUrl);
            File file = new File(strM4697f);
            if (file.isFile()) {
                countDownLatch.countDown();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                NBSBitmapFactoryInstrumentation.decodeFile(strM4697f, options);
                attVideo.setVideoWidth(options.outWidth);
                attVideo.setVideoHeight(options.outHeight);
            } else {
                this.f30575E.setVisibility(0);
                m35612Fd(file, coverUrl).observeForever(new C9165p1(countDownLatch, attVideo, arrayList));
            }
            if (countDownLatch.getCount() == 0) {
                m35630Rd(arrayList);
            }
        }
    }

    /* renamed from: Ta */
    private boolean m35484Ta(EMMessage emMessage, Attachment attachment) {
        if (attachment == null) {
            return false;
        }
        int attachmentType = attachment.getAttachmentType();
        return attachmentType == 8 || attachmentType == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Tb */
    public String m35485Tb() {
        String string = this.f30578H.getString("message_reply_" + this.f30640v, "");
        return (string == null || string.length() <= 10000) ? string : string.substring(0, 10000);
    }

    /* renamed from: Td */
    private void m35487Td(final ArrayList<ConversationInfo> listSelectedChatGroup) {
        if (listSelectedChatGroup == null || listSelectedChatGroup.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationInfo> it = listSelectedChatGroup.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51850k = C13449m.m51850k(it.next());
            if (attachmentM51850k != null) {
                arrayList.add(attachmentM51850k);
            }
        }
        m35630Rd(arrayList);
    }

    /* renamed from: Te */
    private void m35488Te() {
        this.f30619k1.m158745s("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.k1
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ChattingFragment.m35595x9(this.f33145a, (C38875b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ud */
    public void m35493Ud() {
        if (C26117w.m106865q(this.f30636t.getUid())) {
            return;
        }
        m35669ke(getString(C8207R.string.send_attention_chat_msg), null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Va */
    public boolean m35495Va(EMMessage emMessage) {
        C0139f c0139f = this.f30638u;
        if (c0139f != null && emMessage != null) {
            String strM698j = c0139f.m698j();
            List<String> listM689a = this.f30638u.m689a();
            String from = emMessage.getFrom();
            String uid = AccountManager.m97946E().m97969F().getUid();
            if (!TextUtils.equals(strM698j, from) && listM689a != null && !listM689a.isEmpty()) {
                Iterator<String> it = listM689a.iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next(), from)) {
                        return false;
                    }
                }
                Iterator<String> it2 = listM689a.iterator();
                while (it2.hasNext()) {
                    if (TextUtils.equals(it2.next(), uid)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: Vb */
    private EMConversation m35496Vb() {
        ChatRecordManager chatRecordManager;
        if (this.f30644x == null && (chatRecordManager = this.f30587P0) != null) {
            this.f30644x = chatRecordManager.m32704u0();
        }
        if (this.f30644x == null && !TextUtils.isEmpty(this.f30640v)) {
            this.f30644x = EMClient.getInstance().chatManager().getConversation(this.f30640v);
        }
        return this.f30644x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xd */
    public void m35501Xd(final ArrayList<Group> listSelectedGroup) {
        if (listSelectedGroup == null || listSelectedGroup.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = listSelectedGroup.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51852m = C13449m.m51852m(it.next());
            if (attachmentM51852m != null) {
                arrayList.add(attachmentM51852m);
            }
        }
        m35630Rd(arrayList);
    }

    /* renamed from: Xe */
    private void m35502Xe() {
        this.f30619k1.m158744r("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.f1
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ChattingFragment.m35590w9(this.f33044a, (C38875b) obj);
            }
        });
    }

    /* renamed from: Zb */
    private String m35507Zb() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("chatId", this.f30638u.m693e());
            jSONObject.put("chatName", C8717g0.m33258X0(this.f30638u) ? "未命名" : this.f30638u.m694f());
            ContactPersonInfo contactPersonInfoM139874Q = this.f30585O.m139874Q(this.f30638u.m698j());
            if (contactPersonInfoM139874Q != null) {
                jSONObject.put("groupOwner", contactPersonInfoM139874Q.getShowName());
                jSONObject.put("groupOwnerPuid", contactPersonInfoM139874Q.getPuid());
            }
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: Ze */
    private void m35509Ze(boolean choiceModel) {
        this.f30610e1 = choiceModel;
        if (choiceModel) {
            this.f30630q.m34529aa();
            this.f30630q.m34531ca();
            this.f30611f1.setVisibility(0);
            this.f30572C.setVisibility(8);
            this.f30632r.setVisibility(8);
        } else {
            this.f30611f1.setVisibility(8);
            m35618Je();
            this.f30632r.setVisibility(0);
            C8799w2.m34224r().m34228e();
        }
        this.f30642w.m38013d(choiceModel);
        this.f30642w.notifyDataSetChanged();
    }

    /* renamed from: ab */
    private void m35511ab() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(getContext(), m35515bc());
        c40279a.m163576z(this.f30618k);
        c40279a.m163574x(new C9120g());
    }

    /* renamed from: bc */
    private List<String> m35515bc() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bd */
    public void m35516bd(boolean combine) {
        String str;
        if (this.f30614i) {
            str = "群聊的聊天记录";
        } else {
            str = this.f30629p1 + "和" + AccountManager.m97946E().m97969F().getName() + "的聊天记录";
        }
        String str2 = str;
        this.f30575E.setVisibility(0);
        C8799w2.m34224r().m34229f(getContext(), combine, this.f30644x, str2, 9, 65364, new C9126h0());
    }

    /* renamed from: cd */
    private void m35519cd() {
        if (this.f30589R.isEmpty()) {
            this.f30626o.setVisibility(8);
            return;
        }
        String strRemove = this.f30589R.remove(r0.size() - 1);
        if (this.f30589R.isEmpty()) {
            this.f30626o.setVisibility(8);
        }
        m35396Ad(strRemove);
    }

    /* renamed from: cf */
    private void m35520cf() {
        JSONObject jSONObject;
        if (C8717g0.m33229C0(this.f30638u.m692d()) != 1 || C8717g0.m33286j0(this.f30638u) <= 200) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "updateShowRead..");
        String strM691c = this.f30638u.m691c();
        if (TextUtils.isEmpty(strM691c)) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(strM691c);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put(NoticeSettingsActivity.f70937C0, -1);
            C8768q1.m33733O0(getContext()).m33891l0(this.f30638u.m693e(), jSONObject, new C9183u());
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: dc */
    private ArrayList<ContactPersonInfo> m35522dc() {
        List<String> arrayList = new ArrayList<>();
        if (this.f30614i) {
            C0139f c0139f = this.f30638u;
            boolean z11 = false;
            if (c0139f != null) {
                arrayList = c0139f.m697i();
                arrayList.addAll(this.f30638u.m689a());
                if (!arrayList.isEmpty()) {
                    arrayList.add(this.f30638u.m698j());
                    z11 = true;
                }
            }
            if (!z11) {
                C6518a.m23606k(getContext(), "获取群聊信息失败！请稍后重试！").m23623s();
                return null;
            }
        } else {
            arrayList.add(AccountManager.m97946E().m97969F().getUid());
            arrayList.add(this.f30640v);
        }
        ArrayList<ContactPersonInfo> arrayList2 = new ArrayList<>();
        for (String str : arrayList) {
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setUid(str);
            arrayList2.add(contactPersonInfo);
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ec */
    public ChatMsgReply m35525ec(EMMessage emMessage, Attachment attachment) {
        ChatMsgReply chatMsgReply = new ChatMsgReply();
        chatMsgReply.setUid(emMessage.getFrom());
        ContactPersonInfo contactPersonInfoM139874Q = this.f30585O.m139874Q(emMessage.getFrom());
        if (contactPersonInfoM139874Q != null) {
            chatMsgReply.setName(contactPersonInfoM139874Q.getShowName());
        }
        chatMsgReply.setTimestamp(emMessage.getMsgTime());
        chatMsgReply.setMessageId(emMessage.getMsgId());
        chatMsgReply.setMessageFrom(emMessage.getFrom());
        chatMsgReply.setMessageTo(emMessage.getTo());
        chatMsgReply.setGroup(this.f30614i);
        if (this.f30614i) {
            chatMsgReply.setMessageGroupId(this.f30640v);
        }
        ChatMsgBody chatMsgBody = new ChatMsgBody();
        String strM31747b = attachment != null ? C8280a.m31747b(attachment) : "";
        if (TextUtils.isEmpty(strM31747b)) {
            strM31747b = this.f30591T.m33843R0(emMessage, new ArrayList(), false).toString();
        }
        chatMsgBody.setContent(strM31747b);
        if (emMessage.getType() == EMMessage.Type.IMAGE) {
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) emMessage.getBody();
            if (eMImageMessageBody != null) {
                chatMsgBody.setRemotePath(eMImageMessageBody.getRemoteUrl());
            }
        } else if (emMessage.getType() == EMMessage.Type.TXT && TextUtils.isEmpty(emMessage.getStringAttribute("attachment", null))) {
            chatMsgBody.setText(true);
        }
        chatMsgReply.setBody(chatMsgBody);
        return chatMsgReply;
    }

    /* renamed from: ed */
    private void m35526ed(GroupChatInfo groupChatInfo) {
        if (groupChatInfo == null) {
            return;
        }
        C14125v.m54296k(getContext(), groupChatInfo.getCircleId() + "", null, groupChatInfo.getCircleName());
    }

    /* renamed from: fe */
    private void m35529fe(Note note) {
        if (note == null) {
            return;
        }
        ArrayList<Note> arrayList = new ArrayList<>();
        arrayList.add(note);
        m35533ge(arrayList);
    }

    /* renamed from: gb */
    private void m35532gb() {
        this.f30575E.setVisibility(0);
        C17143j.m66415a(getContext(), this.f30640v, 1, new C9125h());
    }

    /* renamed from: ge */
    private void m35533ge(final ArrayList<Note> listSelectedNote) {
        if (listSelectedNote == null || listSelectedNote.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Note> it = listSelectedNote.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51837a = C13449m.m51837a(getContext(), it.next(), AccountManager.m97946E().m97969F());
            if (attachmentM51837a != null) {
                arrayList.add(attachmentM51837a);
            }
        }
        m35630Rd(arrayList);
    }

    /* renamed from: hb */
    private void m35535hb() {
        Intent intent = new Intent(getContext(), (Class<?>) MyClassListFragment.class);
        intent.putExtra("choiceModel", true);
        intent.putExtra("mSelectedFixedItemList", new ArrayList());
        intent.putExtra("selectedItems", new ArrayList());
        C37442g.m153806d(this, intent, 65362);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hd */
    public void m35537hd(EMMessage emMessage, Attachment attachment) {
        if (attachment != null) {
            m35444Kb(emMessage, attachment);
        } else {
            m35541id(emMessage);
        }
    }

    /* renamed from: he */
    private void m35538he(String data) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        if (this.f30614i) {
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        } else {
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        }
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28100f));
        eMMessageCreateSendMessage.setTo(this.f30640v);
        try {
            eMMessageCreateSendMessage.setAttribute("data", new JSONObject(data));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: ic */
    private int[] m35540ic(boolean isMyAttent, boolean isAttentMe) {
        int i11;
        int i12;
        if (!isAttentMe) {
            i11 = C8207R.string.attention_each_tip;
            i12 = C8207R.string.attention_ask;
        } else if (isMyAttent || !isAttentMe) {
            i11 = 0;
            i12 = 0;
        } else {
            i11 = C8207R.string.attention_other_tip;
            i12 = C8207R.string.attention_other_btn;
        }
        return new int[]{i11, i12};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: je */
    public void m35545je(final List<Resource> listSelected) {
        if (listSelected == null || listSelected.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = listSelected.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51860u = C13449m.m51860u(it.next(), AccountManager.m97946E().m97969F());
            if (attachmentM51860u != null) {
                arrayList.add(attachmentM51860u);
            }
        }
        m35630Rd(arrayList);
    }

    /* renamed from: kc */
    private JSONArray m35547kc() {
        List<String> arrayList = new ArrayList<>();
        if (this.f30614i) {
            C0139f c0139f = this.f30638u;
            boolean z11 = false;
            if (c0139f != null) {
                C0139f c0139f2 = new C0139f(c0139f.m692d());
                this.f30638u = c0139f2;
                arrayList = c0139f2.m697i();
                arrayList.addAll(this.f30638u.m689a());
                arrayList.add(this.f30638u.m698j());
                if (this.f30638u.m696h() > arrayList.size()) {
                    C8717g0.m33301o1(this.f30638u.m693e(), true, null);
                } else {
                    z11 = true;
                }
            }
            if (!z11) {
                C6518a.m23606k(getContext(), "获取群聊信息失败！请稍后重试！").m23623s();
                return null;
            }
        } else {
            arrayList.add(AccountManager.m97946E().m97969F().getUid());
            arrayList.add(this.f30640v);
        }
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(m35549lc(it.next()));
            }
            return jSONArray;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: lc */
    private JSONObject m35549lc(String uid) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uid", uid);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ld */
    public void m35550ld(final EMMessage emMessage, final Attachment attachment) {
        this.f30584N.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.i1
            @Override // java.lang.Runnable
            public final void run() {
                ChattingFragment.m35571s9(this.f33109a, emMessage, attachment);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: md */
    public void m35553md(EMMessage emMessage, Attachment attachment) {
        if (this.f30614i) {
            C40496a.m164886b().mo31222a(new C9138j2(emMessage)).mo31205b(new C9133i2(emMessage, attachment));
        } else {
            m35642Yc();
        }
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m35557o9(ChattingFragment chattingFragment) {
        chattingFragment.f30644x.markAllMessagesAsRead();
        chattingFragment.f30591T.m33864Z1(chattingFragment.f30644x, chattingFragment.f30609d1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oc */
    public void m35559oc() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oe */
    public void m35560oe() {
        String strM34527Y9 = this.f30630q.m34527Y9();
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "setCacheMessage..." + strM34527Y9);
        ChatMsgReply chatMsgReplyM34528Z9 = this.f30630q.m34528Z9();
        String strM107913D = chatMsgReplyM34528Z9 != null ? C41243d.m166798a().m107913D(chatMsgReplyM34528Z9) : null;
        m35580te(!TextUtils.isEmpty(strM34527Y9));
        if (TextUtils.isEmpty(strM34527Y9) && TextUtils.isEmpty(strM107913D)) {
            m35583ub();
        } else {
            m35564pe(strM34527Y9, strM107913D);
        }
    }

    /* renamed from: p9 */
    public static /* synthetic */ void m35561p9(ChattingFragment chattingFragment, EMConversation eMConversation) {
        chattingFragment.f30591T.m33864Z1(eMConversation, chattingFragment.f30609d1);
        eMConversation.markAllMessagesAsRead();
    }

    /* renamed from: pc */
    private void m35563pc() {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(20);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setResourceFolderSelectable(true);
        cloudSelectRules.setChooseSuKe(1);
        cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
        if (getActivity() instanceof AppCompatActivity) {
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l((AppCompatActivity) getActivity(), cloudSelectRules).observe(this, new C9130i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rd */
    public void m35570rd() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(requireContext(), (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, 65353);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sd */
    public void m35574sd() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", getActivity().getPackageName(), null));
            startActivityForResult(intent, 16529);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: se */
    public void m35575se(String imagePath, boolean isBatch) {
        this.f30584N.post(new RunnableC9190v2(imagePath, isBatch));
    }

    /* renamed from: tc */
    private void m35578tc() {
        List<String> listM33357b0 = this.f30603a0.m33357b0(this.f30640v);
        this.f30589R = listM33357b0;
        if (listM33357b0 == null || listM33357b0.isEmpty()) {
            return;
        }
        this.f30603a0.m33350V(this.f30640v);
        this.f30626o.setVisibility(0);
        this.f30626o.setOnClickListener(this);
        this.f30577G.setVisibility(8);
        this.f30628p.setVisibility(8);
        this.f30626o.setText(getString(C8207R.string.n_at_me, Integer.valueOf(this.f30589R.size())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ud */
    public void m35584ud(EMMessage emMessage, Attachment attachment1) {
        String message;
        if (attachment1 != null) {
            m35579td(attachment1);
            return;
        }
        if (emMessage.getType() == EMMessage.Type.VOICE) {
            message = emMessage.getStringAttribute("voiceToText", null);
        } else {
            message = ((EMTextMessageBody) emMessage.getBody()).getMessage();
            String stringAttribute = emMessage.getStringAttribute(C10217h.f34604p, "");
            if (!TextUtils.isEmpty(stringAttribute)) {
                message = stringAttribute;
            }
        }
        AttChatMessage attChatMessage = new AttChatMessage();
        attChatMessage.setConversationId(this.f30640v);
        attChatMessage.setConversationType(this.f30614i ? 2 : 1);
        attChatMessage.setConversationName(mo35637Wb());
        attChatMessage.setConversationOwner(AccountManager.m97946E().m97969F().getUid());
        attChatMessage.setMessageId(emMessage.getMsgId());
        attChatMessage.setMessageContent(message);
        attChatMessage.setMessageSender(emMessage.getFrom());
        attChatMessage.setMessageTime(emMessage.getMsgTime());
        Attachment attachment = new Attachment();
        attachment.setAtt_chat_message(attChatMessage);
        m35579td(attachment);
    }

    /* renamed from: v9 */
    public static /* synthetic */ void m35585v9(ChattingFragment chattingFragment, List list) {
        chattingFragment.f30594V0.clear();
        if (list != null) {
            chattingFragment.f30594V0.addAll(list);
        }
        chattingFragment.notifyDataSetChanged();
        chattingFragment.mo32498z1(chattingFragment.f30594V0.isEmpty());
    }

    /* renamed from: ve */
    private void m35589ve() {
        this.f30572C.setOnClickListener(new ViewOnClickListenerC9141k0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: we */
    public void m35594we(EMMessage message, ChatMsgReply chatMsgReply) {
        if (chatMsgReply == null) {
            return;
        }
        try {
            message.setAttribute("replyInfo", new JSONObject(C41243d.m166798a().m107913D(chatMsgReply)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: xd */
    public static void m35599xd(final Context context, EMMessage emMessage) {
        HashMap map = new HashMap();
        int i11 = C9163p.f30777a[emMessage.getType().ordinal()];
        int i12 = 2;
        if (i11 == 1) {
            EMTextMessageBody eMTextMessageBody = (EMTextMessageBody) emMessage.getBody();
            if (!TextUtils.isEmpty(eMTextMessageBody.getMessage())) {
                map.put("content", eMTextMessageBody.getMessage());
            }
        } else if (i11 == 2) {
            String strM35512ac = m35512ac(emMessage);
            if (!TextUtils.isEmpty(strM35512ac)) {
                map.put("imgUrl", strM35512ac);
            }
        } else if (i11 == 3) {
            String strM35512ac2 = m35512ac(emMessage);
            if (!TextUtils.isEmpty(strM35512ac2)) {
                map.put("voiceUrl", strM35512ac2);
            }
        } else if (i11 == 4) {
            EMCmdMessageBody eMCmdMessageBody = (EMCmdMessageBody) emMessage.getBody();
            if (!TextUtils.isEmpty(eMCmdMessageBody.action())) {
                map.put("action", eMCmdMessageBody.action());
            }
        }
        String strM35505Yb = m35505Yb(emMessage);
        if (!TextUtils.isEmpty(strM35505Yb)) {
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, strM35505Yb);
        }
        EMMessage.ChatType chatType = emMessage.getChatType();
        if (chatType != EMMessage.ChatType.GroupChat) {
            if (chatType == EMMessage.ChatType.Chat) {
                i12 = 1;
            } else if (chatType != EMMessage.ChatType.ChatRoom) {
            }
            C40496a.m164887c().m31224b(new C9156n0(C21883s.m87090i(i12, emMessage.getTo(), emMessage.getMsgId(), strM646d), map), f30557d2).execute();
            m35432Hd(context, emMessage);
        }
        C0134a c0134aM38195g = C10009d.m38194h().m38195g(emMessage.getTo());
        strM646d = c0134aM38195g != null ? c0134aM38195g.m646d() : null;
        C8768q1 c8768q1M33733O0 = C8768q1.m33733O0(context);
        C0139f c0139fM33295m0 = C8717g0.m33295m0(emMessage.getTo());
        map.put("chatName", c8768q1M33733O0.m33799E0(c0139fM33295m0));
        List<String> listM33813I0 = c8768q1M33733O0.m33813I0(c0139fM33295m0, new ArrayList());
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = listM33813I0.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(";");
        }
        map.put("chatIco", sb2.toString());
        i12 = 0;
        C40496a.m164887c().m31224b(new C9156n0(C21883s.m87090i(i12, emMessage.getTo(), emMessage.getMsgId(), strM646d), map), f30557d2).execute();
        m35432Hd(context, emMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ye */
    public void m35603ye(int msg, int positiveBtn, boolean isMyAttent, boolean isAttentMe) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24883z(msg);
        customerDialog.m24867L(positiveBtn, new DialogInterfaceOnClickListenerC9117f1(isAttentMe));
        customerDialog.m24862G(C8207R.string.comment_cancle, new DialogInterfaceOnClickListenerC9127h1());
        customerDialog.show();
    }

    /* renamed from: ze */
    private void m35608ze() {
        new CustomerDialog(getContext()).m24883z(C8207R.string.history_file_delete_dialog).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC9131i0()).m24862G(C8207R.string.cancel, null).show();
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: B5 */
    public void mo32470B5(String msgId) {
        List<String> list = this.f30590S;
        if (list == null || list.isEmpty()) {
            mo32485c3(msgId);
            return;
        }
        if (this.f30590S.contains(msgId)) {
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "checkPublicMsgId.remove." + msgId);
            this.f30590S.remove(msgId);
        }
        if (this.f30590S.isEmpty()) {
            this.f30628p.setVisibility(8);
            this.f30590S = null;
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "checkPublicMsgId.isEmpty.");
            mo32485c3(msgId);
            return;
        }
        this.f30628p.setText(getString(C8207R.string.chat_new_group_public, Integer.valueOf(this.f30590S.size())));
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "checkPublicMsgId.show." + this.f30590S.size());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: D4 */
    public C9922m mo29751D4() {
        return new C9922m(PageType.CHAT_FRAGMENT, null);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: F1 */
    public void mo29754F1(int operation) {
        if (operation == C8207R.string.attach_video) {
            C22784o.m91418r(this);
        }
        if (operation == -1) {
            m35661fd();
            return;
        }
        if (operation == C8207R.string.attach_take_pic) {
            m35502Xe();
            return;
        }
        if (operation == C8207R.string.album_title) {
            m35657eb();
            return;
        }
        if (operation == C8207R.string.attach_red_packet) {
            m35665ie();
            return;
        }
        if (operation == C8207R.string.attach_note) {
            m35664ib();
            return;
        }
        if (operation == C8207R.string.attach_vote) {
            m35688tb();
            return;
        }
        if (operation == C8207R.string.attach_my) {
            m35672mb();
            return;
        }
        if (operation == C8207R.string.attach_yun_pan) {
            m35563pc();
            return;
        }
        if (operation == C8207R.string.attach_qa) {
            m35670lb();
            return;
        }
        if (operation == C8207R.string.attach_topic) {
            m35684rb();
            return;
        }
        if (operation == C8207R.string.attach_live) {
            C8750m3.m33574y(getContext()).m33586n(this.f30640v, new C9160o0());
            return;
        }
        if (operation == C8207R.string.attach_sign_in) {
            m35677ob();
            return;
        }
        if (operation == C8207R.string.attach_preemptive_answer) {
            m35667kb();
            return;
        }
        if (operation == C8207R.string.attach_sel_person) {
            m35674nb();
            return;
        }
        if (operation == C8207R.string.attach_sync_ppt) {
            m35679pb();
            return;
        }
        if (operation == C8207R.string.attach_thesis) {
            m35681qb();
            return;
        }
        if (operation == C8207R.string.attach_grade) {
            m35649bb();
            return;
        }
        if (operation == C8207R.string.attach_group) {
            m35651cb();
            return;
        }
        if (operation == C8207R.string.attach_chat_group) {
            m35645Za();
            return;
        }
        if (operation == C8207R.string.attach_voice_call) {
            C8750m3.m33574y(getContext()).m33586n(this.f30640v, new C9164p0());
            return;
        }
        if (operation == C8207R.string.attach_location) {
            m35488Te();
            return;
        }
        if (operation == C8207R.string.attach_local_file) {
            m35511ab();
            return;
        }
        if (operation == C8207R.string.attach_meeting) {
            m35532gb();
            return;
        }
        if (operation == C8207R.string.attach_note_discuss) {
            m35666jb();
            return;
        }
        if (operation == C8207R.string.attach_microcourse) {
            m35535hb();
        } else if (operation == C8207R.string.attach_voice_input) {
            m35573sb();
        } else if (operation == C8207R.string.chat_operation_group_solitaire) {
            mo32482Z2(0, "", "");
        }
    }

    /* renamed from: Fd */
    public LiveData<Bitmap> m35612Fd(final File filePath, String url) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ComponentCallbacks2C5403c.m17354E(getContext()).mo17592t().load(url).m17544j1(new C9169q1(filePath, mutableLiveData));
        return mutableLiveData;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: G2 */
    public HashMap<String, String> mo32472G2(EMMessage emMessage, String url) {
        return C8717g0.m33315w0(this.f30638u, emMessage, url);
    }

    @Override // com.chaoxing.mobile.chat.manager.C8799w2.g
    /* renamed from: H1 */
    public void mo34254H1(int count) {
        if (count == 0) {
            this.f30611f1.setBackgroundColor(Color.parseColor("#BCD8F4"));
            this.f30612g1.setClickable(false);
            this.f30613h1.setClickable(false);
            this.f30615i1.setClickable(false);
            return;
        }
        this.f30611f1.setBackgroundColor(Color.parseColor(WheelView.f45509w));
        this.f30612g1.setClickable(true);
        this.f30615i1.setClickable(true);
        this.f30613h1.setClickable(true);
    }

    /* renamed from: Jb */
    public void m35615Jb(int forwardMode, SourceData data, ArrayList<Attachment> attachmentList, int requestCode) {
        Intent intent = new Intent(getContext(), (Class<?>) ForwardActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(ForwardActivity.f45700A1, data);
        bundle.putInt(ForwardActivity.f45753z1, forwardMode);
        bundle.putParcelableArrayList("attachments", attachmentList);
        intent.putExtras(bundle);
        startActivityForResult(intent, requestCode);
    }

    /* renamed from: Jc */
    public boolean m35616Jc() {
        return this.f30614i;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: K */
    public void mo29763K() {
        for (int i11 = 51; i11 < 60; i11++) {
            Message message = new Message();
            message.what = 10;
            message.arg1 = 60 - i11;
            this.f30595W.sendMessageDelayed(message, i11 * 1000);
        }
        this.f30595W.sendEmptyMessageDelayed(9, 60200L);
    }

    /* renamed from: Lc */
    public boolean mo35620Lc() {
        C0139f c0139f = this.f30638u;
        if (c0139f == null) {
            return false;
        }
        return c0139f.m698j().equals(AccountManager.m97946E().m97969F().getUid());
    }

    /* renamed from: Le */
    public void m35621Le(final boolean silent) {
        m35623Me(silent, 500L);
    }

    /* renamed from: Mc */
    public boolean m35622Mc(int y11) {
        return y11 >= this.f30648z - this.f30569A;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: N3 */
    public void mo29768N3(SmileUtils.C10002a smileData) {
        this.f30630q.m34512N3(smileData);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: O6 */
    public void mo34570O6(int operation, Object o11) {
        if (!(o11 instanceof C8623i)) {
            if (o11 instanceof ChatAppBean) {
                C6335d.m22919d().m23008u().mo22909i(f30529B1, "------ChatAppBean-----");
                C37913i.m155997r(getContext(), C37914j.m156009a(((ChatAppBean) o11).getAttachment()));
                return;
            }
            return;
        }
        if (operation == C8207R.string.topic_job_hunt) {
            m35552mc();
        } else if (operation == C8207R.string.topic_study_community) {
            m35556nc();
        } else if (operation == C8207R.string.tag_community_chat) {
            m35526ed(this.f30596W0.m33522d(this.f30640v));
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: O8 */
    public void mo34571O8(int status) {
        if (status == 0) {
            this.f30631q1.setVisibility(8);
        } else {
            this.f30631q1.setVisibility(0);
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: P4 */
    public void mo32475P4(ContactPersonInfo personInfo) {
        if (this.f30614i) {
            if (!C8717g0.m33290k1(this.f30638u.m692d()) || mo35620Lc()) {
                this.f30630q.m34517P4(personInfo);
            }
        }
    }

    /* renamed from: Pb */
    public void m35624Pb(ChatMessageBody chatMessageBody) {
        Intent intent = new Intent(getContext(), (Class<?>) SelectChatFragment.class);
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36861j);
        bundle.putInt(C10883e.f36845b, C10883e.f36861j);
        bundle.putInt(C10883e.f36847c, C10883e.f36844a0);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(chatMessageBody);
        bundle.putParcelableArrayList("chatMessageBodyList", arrayList);
        bundle.putParcelable("EMMessageBody", chatMessageBody);
        bundle.putBoolean("choiceModel", false);
        intent.putExtras(bundle);
        C37442g.m153804b(getContext(), intent);
    }

    /* renamed from: Pd */
    public void m35625Pd(Attachment attachment) {
        EMMessage eMMessageM33442c;
        if (attachment == null) {
            return;
        }
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course == null) {
                return;
            }
            if (att_chat_course.getMsgStatus() == 1) {
                if (att_chat_course.getType() == 2) {
                    String title = att_chat_course.getTitle();
                    if (!TextUtils.isEmpty(att_chat_course.getSubTitle())) {
                        title = title + "\n" + att_chat_course.getSubTitle();
                    }
                    eMMessageM33442c = C8722h0.m33441b(this.f30640v, title);
                } else {
                    eMMessageM33442c = C8722h0.m33442c(this.f30640v, attachment);
                    eMMessageM33442c.setChatType(this.f30614i ? EMMessage.ChatType.GroupChat : EMMessage.ChatType.Chat);
                }
                this.f30644x.appendMessage(eMMessageM33442c);
                C8717g0.m33237I0(eMMessageM33442c);
                m35696zd();
                return;
            }
        }
        if (attachment.getAttachmentType() == 19) {
            C40496a.m164887c().m31224b(new C9134i3(C21883s.m86809O6(C8280a.m31746a(attachment))), this.f30599Y).execute();
        }
        m35627Qd(attachment, C41243d.m166798a().m107913D(attachment), C8280a.m31748c(attachment));
    }

    /* renamed from: Rd */
    public void m35630Rd(final List<Attachment> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C40496a.m164887c().mo31222a(new C9177s1(list)).execute();
    }

    /* renamed from: Vd */
    public void m35634Vd(ExpressionInfo expressionInfo) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody("[" + expressionInfo.getDescription() + "]");
        eMMessageCreateSendMessage.setAttribute("expression_id", expressionInfo.getResName());
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        m35647ae(eMMessageCreateSendMessage);
    }

    /* renamed from: Wb */
    public String mo35637Wb() {
        return this.f30614i ? C8768q1.m33733O0(getContext()).m33799E0(this.f30638u) : this.f30629p1;
    }

    /* renamed from: Wc */
    public void m35638Wc(Set<String> set_peron_id, final InterfaceC24199o loadPersonListener) {
        if (set_peron_id == null || set_peron_id.isEmpty()) {
            return;
        }
        C24197p.m98584k(getContext()).m98593r(set_peron_id, new C9185u1(loadPersonListener));
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: Y4 */
    public void mo32480Y4(Object data) {
        if (data instanceof String) {
            m35669ke((String) data, null, null);
            return;
        }
        if (data instanceof ExpressionInfo) {
            mo29784i3((ExpressionInfo) data);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "data = " + data);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: Y7 */
    public void mo32481Y7(final EMMessage emMessage) {
        if (emMessage == null) {
            return;
        }
        String msgId = emMessage.getMsgId();
        VoiceToTextCacheBean voiceToTextCacheBeanM153793e = C10026l0.m38287g().m153793e(msgId);
        if (voiceToTextCacheBeanM153793e != null) {
            voiceToTextCacheBeanM153793e.setShowStatus(voiceToTextCacheBeanM153793e.getShowStatus() == 1 ? 0 : 1);
            this.f30642w.notifyDataSetChanged();
            return;
        }
        String stringAttribute = emMessage.getStringAttribute("voiceToTextShow", null);
        if (TextUtils.isEmpty(stringAttribute)) {
            m35473Qc(emMessage);
            return;
        }
        VoiceToTextCacheBean voiceToTextCacheBean = new VoiceToTextCacheBean();
        voiceToTextCacheBean.setId(msgId);
        voiceToTextCacheBean.setText(stringAttribute);
        voiceToTextCacheBean.setShowStatus(1);
        C10026l0.m38287g().mo38185a(msgId, voiceToTextCacheBean);
        emMessage.setAttribute("voiceToTextShowIfValid", "RESET");
        this.f30642w.notifyDataSetChanged();
    }

    /* renamed from: Yc */
    public void m35642Yc() {
        if (this.f30610e1) {
            m35509Ze(false);
            return;
        }
        if (((Boolean) C22775j0.m91366e(getContext(), C22784o.f84163e, Boolean.FALSE)).booleanValue()) {
            C22784o.m91400F(getContext(), this.f30618k);
        } else if (this.f30597X == C10883e.f36857h) {
            startActivity(new Intent(getContext(), (Class<?>) MainTabActivity.class));
        } else {
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "onBackPressed onCloseClick");
            m35663gd();
        }
    }

    /* renamed from: Ye */
    public boolean m35644Ye() {
        GroupChatInfo groupChatInfoM33522d = this.f30596W0.m33522d(this.f30640v);
        if (groupChatInfoM33522d == null) {
            return false;
        }
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "groupChatInfo = " + groupChatInfoM33522d.toString());
        if (!TextUtils.equals(groupChatInfoM33522d.getLcGroupChatType(), "6")) {
            m35492Uc(groupChatInfoM33522d);
            return true;
        }
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "getLcGroupChatType equ 6");
        m35427Ge();
        m35423Fe(groupChatInfoM33522d);
        return true;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: Z2 */
    public void mo32482Z2(int type, String messageDragonId, String dragonPreviewUrl) {
        if (this.f30614i) {
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "toSolitaire: ");
            if (TextUtils.isEmpty(dragonPreviewUrl)) {
                dragonPreviewUrl = String.format("https://fe.chaoxing.com/front/groupchain/pages/app.html#/index?type=%s&chatId=%s&messageDragonId=%s", Integer.valueOf(type), this.f30640v, messageDragonId);
            }
            C22799v0.m91519a(getContext(), dragonPreviewUrl);
        }
    }

    /* renamed from: Za */
    public void m35645Za() {
        Intent intent = new Intent(getContext(), (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36879s);
        intent.putExtra("choiceModel", true);
        startActivityForResult(intent, 65350);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: b4 */
    public void mo32484b4(Uri uri, EMMessage message, boolean isOriginal) {
        if (message == null || this.f30587P0 == null) {
            C6335d.m22919d().m23008u().mo22907e(f30529B1, "reSendMedia error");
            return;
        }
        if (message.getType() == EMMessage.Type.IMAGE) {
            this.f30587P0.m32655R(message, isOriginal);
        } else {
            this.f30587P0.m32679Z1(uri, message);
        }
        this.f30587P0.m32692h1();
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: c3 */
    public void mo32485c3(String msgId) {
        List<String> list = this.f30589R;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.f30589R.contains(msgId)) {
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "checkAtMeMsgId..remove" + msgId);
            this.f30589R.remove(msgId);
        }
        if (this.f30589R.isEmpty()) {
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "checkAtMeMsgId..isEmpty");
            this.f30626o.setVisibility(8);
            this.f30589R = null;
        } else {
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "checkAtMeMsgId.show." + this.f30589R.size());
            this.f30626o.setText(getString(C8207R.string.n_at_me, Integer.valueOf(this.f30589R.size())));
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: d2 */
    public void mo34572d2(int recordMode, File recordFile, String result, long soundLength) {
        if (recordMode == 0) {
            m35673me(recordFile, (soundLength / 1000) + "", result);
            return;
        }
        if (recordMode != 1) {
            m35669ke(result, null, null);
            return;
        }
        m35673me(recordFile, (soundLength / 1000) + "", null);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: e3 */
    public String mo32486e3() {
        return this.f30587P0.m32707x0();
    }

    /* renamed from: fb */
    public void m35659fb() {
        Intent intent = new Intent(getContext(), (Class<?>) MyLocationMapActivity.class);
        intent.putExtra("hasPermission", true);
        startActivityForResult(intent, 65360);
    }

    /* renamed from: fc */
    public String m35660fc() {
        return getString(C8207R.string.message_group_has_silent);
    }

    /* renamed from: fd */
    public void m35661fd() {
        this.f30619k1.m158743q("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.c1
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ChattingFragment.m35554n9(this.f32979a, (Boolean) obj);
            }
        });
    }

    /* renamed from: gc */
    public HashMap<String, String> mo35662gc(JSONArray uids) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uids", uids);
            jSONObject.put(CameraActivity.f86722A, 0);
            jSONObject.put(ChatTableChatsProperty.CHAT_ID, this.f30640v);
            linkedHashMap.put("data", jSONObject.toString());
            return linkedHashMap;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return linkedHashMap;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void handleSelector(SelectTextEvent event) {
        if ("dismissOperatePop".equals(event.getType())) {
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "handleSelector..dismissOperatePop");
            mo32474M5();
        }
    }

    /* renamed from: ib */
    public void m35664ib() {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        C18599q.m73210N(getActivity(), null, 65363, 65317, null, 0, 10);
    }

    /* renamed from: ie */
    public void m35665ie() {
        Intent intent = new Intent(getContext(), (Class<?>) CreateRedPacketFragment.class);
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype(this.f30614i ? "1" : "2");
        redPaperParam.setSid(this.f30640v);
        redPaperParam.setName(this.f30629p1);
        intent.putExtra("attachs", redPaperParam);
        if (this.f30614i) {
            intent.putExtra("emGroupId", this.f30640v);
        } else {
            intent.putExtra("personId", this.f30640v);
        }
        C37442g.m153808f(this, intent, 65346);
    }

    /* renamed from: kd */
    public boolean m35668kd(int what, Bundle message) {
        if (what == 14720) {
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "onReceiveMessage WEB_EXTRA_INFO_ID");
            if (message != null) {
                ArrayList<CloudDiskFile1> arrayListM39480g = C10355f0.m39480g(message.getString("value"), AccountManager.m97946E().m97969F());
                if ((arrayListM39480g == null ? 0 : arrayListM39480g.size()) > 10) {
                    C6518a.m23606k(getContext(), "选择电脑文件数最多为10").m23623s();
                    return true;
                }
                if (arrayListM39480g != null) {
                    m35481Sd(arrayListM39480g);
                }
            }
        }
        return true;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: l2 */
    public void mo34573l2() {
        if (this.f30646y.getVisibility() == 8) {
            m35635Ve();
            this.f30646y.setVisibility(0);
            this.f30619k1.m158743q("android.permission.RECORD_AUDIO").subscribe(new C9090a());
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        if (this.f30630q != null) {
            this.f30584N.postDelayed(new RunnableC9095b(), 50L);
        }
        if (!this.f30587P0.m32656R0() || System.currentTimeMillis() - this.f30608c1 <= 1500) {
            return;
        }
        this.f30587P0.m32641G1(false);
        this.f30587P0.m32694j1();
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: n4 */
    public void mo32489n4() {
        new C18585c(getActivity(), 10).m73060i(System.currentTimeMillis());
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: n8 */
    public void mo32490n8(String uid) {
        this.f30588Q.m33704h(uid);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: o5 */
    public ChatRecordManager mo32492o5() {
        return this.f30587P0;
    }

    /* renamed from: od */
    public void m35678od(ChatLiveInfo2 chatLiveInfo) {
        LiveParams liveParams = new LiveParams();
        liveParams.setPuid(Integer.parseInt(chatLiveInfo.getPuid()));
        liveParams.setStreamName(chatLiveInfo.getStreamName());
        liveParams.setVdoid(chatLiveInfo.getVdoid());
        liveParams.setPushUrl(chatLiveInfo.getPushUrl());
        liveParams.setViewerName(chatLiveInfo.getViewerName());
        liveParams.setPullUrl(chatLiveInfo.getPullUrl());
        liveParams.setChatRoomId(chatLiveInfo.getChatRoomId());
        liveParams.setLiveTitle(chatLiveInfo.getLiveTitle());
        liveParams.setLiveIntroduce(chatLiveInfo.getLiveIntroduce());
        liveParams.setIconUrl(chatLiveInfo.getIconUrl());
        liveParams.setUserName(chatLiveInfo.getUserName());
        String strM107913D = C41243d.m166798a().m107913D(liveParams);
        if (!C16689r1.m64771c()) {
            m35682qd(strM107913D, null);
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setName(chatLiveInfo.getUserName());
            contactPersonInfo.setPic(chatLiveInfo.getIconUrl());
            return;
        }
        if (C16689r1.m64770b() != 1) {
            C16689r1.m64774f(getContext());
            return;
        }
        if (liveParams.equals(C16622e.m64612a().m64616c().getLiveParams())) {
            CustomerDialog customerDialog = new CustomerDialog(getContext());
            customerDialog.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC9100c());
            customerDialog.show();
        } else {
            try {
                C16622e.m64612a().m64616c().m63987C(liveParams, liveParams.getLiveTitle());
            } catch (LiveException e11) {
                C6335d.m22919d().m23008u().mo22908e(C16669n1.f59435a, (String) null, e11);
            }
        }
    }

    @Subscribe
    public void onChatInputTextViewChangedEvent(C32542c event) {
        this.f30587P0.m32693i1();
    }

    @Override // com.hyphenate.EMCallBack
    public void onError(int code, String message) {
        if (code == 21) {
            this.f30603a0.m33364r1(this);
        } else if (code == 602) {
            this.f30584N.post(new RunnableC9192w0());
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (this.f30597X != C10883e.f36829M || System.currentTimeMillis() - this.f30608c1 <= 1500 || (totalItemCount - firstVisibleItem) - visibleItemCount >= 5) {
            return;
        }
        this.f30587P0.m32672X0();
        if (this.f30624n.getTranscriptMode() == 0) {
            this.f30624n.setTranscriptMode(1);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        C10217h c10217h = this.f30598X0;
        if (c10217h != null) {
            c10217h.dismiss();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        if (this.f30606b1 == null || this.f30602Z0 == null || m35431Hc() || m35426Gc() || VoiceCallManager.m32820i0() || LessonOnlineManager.m41792q5()) {
            return;
        }
        if (event.values[0] == this.f30606b1.getMaximumRange()) {
            if (this.f30602Z0.getMode() != 0) {
                this.f30602Z0.setMode(0);
                this.f30602Z0.setSpeakerphoneOn(true);
                return;
            }
            return;
        }
        if (C8815z3.m34335t() && this.f30602Z0.getMode() != 3) {
            this.f30602Z0.setMode(3);
            this.f30602Z0.setSpeakerphoneOn(false);
            AudioManager audioManager = this.f30602Z0;
            audioManager.setStreamVolume(0, audioManager.getStreamMaxVolume(0), 0);
        }
    }

    @Subscribe
    public void onSilentTalk(C32544d event) {
        if (this.f30640v.equals(event.m132445a())) {
            m35621Le(event.m132446b());
        }
    }

    @Subscribe
    public void onUpdatePersonInfo(C37263h event) {
        C9927n c9927n = this.f30642w;
        if (c9927n != null) {
            c9927n.m38019j(event.m153218a());
        }
    }

    @Subscribe
    public void playNextVoice(C32587y0 event) {
        this.f30587P0.m32691g1(event.m132488a());
    }

    /* renamed from: qd */
    public void m35682qd(String data, String subTitle) {
        try {
            LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(data).toString(), LiveParams.class);
            if (liveParams == null) {
                return;
            }
            if (liveParams.getIsYunShi() == 1) {
                C21727k1.m86033i(getContext(), liveParams, liveParams.getLiveTitle());
            } else {
                C16651j3.m64722p(getContext(), data, subTitle);
                m35613Gb();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: qe */
    public void m35683qe(InterfaceC9144k3 chatFragmentListener) {
        this.f30643w1 = chatFragmentListener;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: r4 */
    public EMConversation mo32493r4() {
        return this.f30644x;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: t4 */
    public String mo32494t4(EMMessage emMessage) {
        if (this.f30638u == null) {
            return "";
        }
        MsgReadUsers msgReadUsersM38187j = C10008c0.m38184i().m38187j(emMessage);
        return getString(C8207R.string.has_read) + msgReadUsersM38187j.getReadUserCount() + "/" + msgReadUsersM38187j.size();
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: u8 */
    public void mo32496u8(final EMMessage curMessage, boolean edit, boolean isReplay) {
        this.f30575E.setVisibility(0);
        C40496a.m164887c().m31224b(new C9110e(curMessage, edit, isReplay), this.f30599Y).mo31205b(new C9105d());
        this.f30592U = true;
    }

    /* renamed from: uc */
    public void m35689uc() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "initDatas...");
        this.f30609d1 = 0;
        C8799w2.m34224r().m34228e();
        this.f30572C.setVisibility(8);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f30597X = arguments.getInt(C10883e.f36843a, 0);
        }
        if (this.f30597X == C10883e.f36829M) {
            this.f30624n.setTranscriptMode(0);
        }
        this.f30587P0.m32639F1(this.f30597X);
        m35588vc();
        if (m35607zc()) {
            try {
                boolean z11 = true;
                this.f30644x = EMClient.getInstance().chatManager().getConversation(this.f30640v, this.f30614i ? EMConversation.EMConversationType.GroupChat : EMConversation.EMConversationType.Chat, true);
                EMLog.m113212i(f30529B1, "createIfNotExists initDatas = " + this.f30640v + " ;isGoupChat = " + this.f30614i);
                if (this.f30644x == null) {
                    m35496Vb();
                }
                C6335d.m22919d().m23008u().mo22909i(f30529B1, this.f30644x.conversationId() + " = chatid = " + this.f30640v + " ;isGoupChat = " + this.f30614i);
                this.f30600Y0 = new EmConversationCache(this.f30644x);
                this.f30587P0.m32634C1(this.f30644x, true);
                if (this.f30597X != C10883e.f36829M) {
                    this.f30603a0.m33355X(this.f30640v);
                    if (this.f30614i && !m35395Ac()) {
                        m35578tc();
                    }
                    List<String> list = this.f30589R;
                    boolean z12 = list == null || list.isEmpty();
                    List<String> list2 = this.f30590S;
                    if (list2 != null && !list2.isEmpty()) {
                        z11 = false;
                    }
                    if (z12 && z11) {
                        m35404Cc();
                    }
                } else {
                    this.f30624n.setDisableSelection(true);
                    this.f30584N.postDelayed(new RunnableC9188v0(), 2500L);
                }
                m35598xc();
                this.f30642w.m38016g(AccountManager.m97946E().m97969F().getPic());
                if (!this.f30642w.isEmpty()) {
                    mo32498z1(false);
                }
                int height = C6515e.m23596a(requireActivity()).getHeight();
                this.f30648z = height;
                this.f30569A = height / 6;
                this.f30571B = new C23912c(this.f30593V);
                this.f30579I.m37963d(new C9122g1());
                this.f30572C.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.toolbar_menu_chat, 0);
                if (this.f30597X != C10883e.f36829M) {
                    m35527ee();
                }
                mo35694yc();
                C8773r1.m33936c(getContext()).m33938b(this.f30640v);
                this.f30583M.f34658c.setOnClickListener(new ViewOnClickListenerC9173r1());
                this.f30583M.f34657b.setOnClickListener(new ViewOnClickListenerC9103c2());
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(f30529B1, "error chatid = " + this.f30640v + " ;isGoupChat = " + this.f30614i, e11);
                C6518a.m23606k(getContext(), "会话异常,请稍后再试").m23623s();
                LogcatUtils.m38119t().m38139w();
                m35663gd();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateChatList(C32559k0 event) {
        this.f30642w.notifyDataSetChanged();
    }

    public void updateTitle() {
        String strM694f;
        if (!this.f30614i) {
            if (TextUtils.isEmpty(this.f30640v)) {
                return;
            }
            ChatCourseInfo chatCourseInfoM33717a = C8761p.m33716b(getContext()).m33717a(this.f30640v);
            String str = this.f30640v;
            this.f30629p1 = str;
            this.f30641v1.m38353d(str).observe(this, new C9181t1(chatCourseInfoM33717a));
            return;
        }
        this.f30621l1.setVisibility(0);
        this.f30623m1.setVisibility(8);
        this.f30583M.f34656a.setVisibility(8);
        this.f30630q.m34526X9();
        if (m35644Ye()) {
            return;
        }
        this.f30618k.setVisibility(8);
        this.f30620l.setVisibility(0);
        C0139f c0139f = this.f30638u;
        if (c0139f == null) {
            this.f30629p1 = "未命名";
            this.f30620l.setText("未命名");
            return;
        }
        if (m35437Ic(c0139f)) {
            strM694f = "群聊(" + C8717g0.m33286j0(this.f30638u) + ")";
        } else {
            strM694f = this.f30638u.m694f();
        }
        this.f30629p1 = strM694f;
        this.f30620l.setText(strM694f);
    }

    /* renamed from: wc */
    public void m35692wc() {
        this.f30630q.m34544sa(new C9150m());
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: x4 */
    public void mo32497x4(View anchor, EMMessage emMessage, final String text) {
        C10217h c10217h = new C10217h(getContext());
        c10217h.m39036c(C8207R.string.topiclist_code_Copy, new ViewOnClickListenerC9143k2(text));
        c10217h.m39036c(C8207R.string.convert_to_text_hide, new ViewOnClickListenerC9148l2(emMessage));
        c10217h.m39046m();
        c10217h.m39043j(anchor, emMessage.direct() == EMMessage.Direct.RECEIVE);
        C6778g.m24682d().m24684b(c10217h);
    }

    /* renamed from: xe */
    public final void m35693xe(Configuration newConfig) {
        if (newConfig == null) {
            return;
        }
        C6335d.m22919d().mo22909i(f30529B1, "setRootViewBackground = " + newConfig.orientation);
        View view = this.f30616j;
        if (view != null) {
            if (newConfig.orientation == 2) {
                view.setBackground(getResources().getDrawable(C8207R.drawable.radius_ffffff_bl_tl_10dp));
            } else {
                view.setBackground(getResources().getDrawable(C8207R.drawable.radius_ffffff_tl_tr_10dp));
            }
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9993y3, com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: z1 */
    public void mo32498z1(boolean show) {
        if (show) {
            this.f30622m.setVisibility(0);
        } else {
            this.f30622m.setVisibility(8);
        }
    }

    /* renamed from: Ad */
    private void m35396Ad(String msgId) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "refreshUnReadItem.." + msgId);
        C40496a.m164887c().mo31222a(new C9116f0(msgId)).execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Be */
    public void m35401Be(GroupChatInfo groupChatInfo) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "showCommonGroupTitle...");
        if (groupChatInfo == null) {
            return;
        }
        this.f30620l.setText(groupChatInfo.getCircleName());
        m35412De();
    }

    /* renamed from: Dc */
    private void m35410Dc(View view) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "injectViews..");
        this.f30616j = m35658ef(view, C8207R.id.soft_keyboard_status_layout);
        this.f30621l1 = (ViewGroup) m35658ef(view, C8207R.id.vgTitle1);
        this.f30623m1 = (ViewGroup) m35658ef(view, C8207R.id.vgTitle2);
        this.f30618k = (TextView) m35658ef(view, C8207R.id.tvTitle);
        this.f30620l = (AutoSizeTextView) m35658ef(view, C8207R.id.tvTitle2);
        this.f30625n1 = (TextView) m35658ef(view, C8207R.id.tvTitle3);
        this.f30627o1 = (TextView) m35658ef(view, C8207R.id.tvTitle4);
        this.f30618k.setTextSize(1, 16.0f);
        this.f30625n1.setTextSize(1, 16.0f);
        Button button = (Button) m35658ef(view, C8207R.id.btnRight);
        this.f30572C = button;
        button.setContentDescription("菜单按钮");
        this.f30574D = (Button) m35658ef(view, C8207R.id.btnRight2);
        this.f30620l.setAutoSizeEnable(true);
        this.f30577G = (TextView) m35658ef(view, C8207R.id.tvNewMsgCount);
        this.f30622m = (TextView) m35658ef(view, C8207R.id.tv_no_message_tip);
        this.f30626o = (TextView) m35658ef(view, C8207R.id.tvAtMe);
        this.f30628p = (TextView) m35658ef(view, C8207R.id.tvPublic);
        this.f30624n = (ChatRecordListView) m35658ef(view, C8207R.id.lv_chat_his);
        Button button2 = (Button) m35658ef(view, C8207R.id.btnLeft);
        this.f30634s = button2;
        button2.setContentDescription("返回按钮");
        this.f30646y = (VoiceRcdWindow) m35658ef(view, C8207R.id.window_voice_rcd);
        this.f30580J = m35658ef(view, C8207R.id.vMask);
        this.f30611f1 = (ViewGroup) view.findViewById(C8207R.id.vgBatchEdit);
        this.f30612g1 = (TextView) view.findViewById(C8207R.id.btnForward);
        this.f30613h1 = (TextView) view.findViewById(C8207R.id.btnDelete);
        this.f30615i1 = (TextView) view.findViewById(C8207R.id.btnCopy);
        this.f30632r = (ViewGroup) view.findViewById(C8207R.id.fl_footer);
        ScreenCastController screenCastController = (ScreenCastController) view.findViewById(C8207R.id.screen_control);
        this.f30617j1 = screenCastController;
        screenCastController.setVisibility(8);
        this.f30634s.setVisibility(0);
        this.f30634s.setOnClickListener(this);
        this.f30612g1.setOnClickListener(this);
        this.f30613h1.setOnClickListener(this);
        this.f30615i1.setOnClickListener(this);
        this.f30624n.setOnTouchListener(new ViewOnTouchListenerC9096b0());
        this.f30624n.m38492a();
        this.f30624n.setOnRefreshListener(new C9101c0());
        View view2 = new View(getContext());
        view2.setLayoutParams(new AbsListView.LayoutParams(-1, (int) C6514d.m23592a(getContext(), 10.0f)));
        this.f30624n.addFooterView(view2);
        this.f30579I = new C9874d4(getContext());
        View viewFindViewById = view.findViewById(C8207R.id.vLiveHeader);
        View viewFindViewById2 = view.findViewById(C8207R.id.vNotLogin);
        this.f30581K = viewFindViewById2;
        viewFindViewById2.findViewById(C8207R.id.tv_reLogin).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                ChattingFragment.m35581u9(this.f33094a, view3);
            }
        });
        m35636Wa();
        this.f30582L = new C10234p0(viewFindViewById);
        C10236q0 c10236q0 = new C10236q0(view.findViewById(C8207R.id.vRiskHeader));
        this.f30583M = c10236q0;
        c10236q0.f34656a.setVisibility(8);
        this.f30575E = view.findViewById(C8207R.id.viewLoading);
        this.f30576F = view.findViewById(C8207R.id.viewLoading2);
        View viewFindViewById3 = view.findViewById(C8207R.id.view_voice_cover);
        this.f30631q1 = viewFindViewById3;
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ChattingFragment.m35568r9(this.f33102a, view3);
            }
        });
    }

    /* renamed from: De */
    private void m35412De() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "showJobHuntView...");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8623i(C8207R.string.tag_community_chat, C8207R.drawable.ic_chat_footer_type_group));
        ChatFooterFragment chatFooterFragment = this.f30630q;
        if (chatFooterFragment != null) {
            chatFooterFragment.m34550ya(arrayList);
        }
    }

    /* renamed from: Fb */
    private void m35421Fb() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "dismissPW..");
        C10217h c10217h = this.f30598X0;
        if (c10217h != null && c10217h.isShowing()) {
            this.f30598X0.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fe */
    public void m35423Fe(GroupChatInfo groupChatInfo) {
        String circleName;
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "showJobHuntGroupTitle...");
        this.f30618k.setVisibility(8);
        this.f30620l.setVisibility(0);
        if (groupChatInfo == null) {
            circleName = "";
        } else {
            circleName = groupChatInfo.getCircleName();
        }
        this.f30629p1 = circleName;
        this.f30620l.setText(circleName);
        this.f30620l.setOnClickListener(null);
    }

    /* renamed from: Gc */
    private boolean m35426Gc() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null && 2 == defaultAdapter.getProfileConnectionState(1)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ge */
    public void m35427Ge() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "showJobHuntView...");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8623i(C8207R.string.topic_job_hunt, C8207R.drawable.ic_topic_job_hunt));
        arrayList.add(new C8623i(C8207R.string.topic_study_community, C8207R.drawable.ic_topic_study_community));
        ChatFooterFragment chatFooterFragment = this.f30630q;
        if (chatFooterFragment != null) {
            chatFooterFragment.m34550ya(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Hb */
    public void m35430Hb() throws IllegalStateException, Resources.NotFoundException {
        int iM97455l;
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "endRecord..");
        this.f30602Z0.abandonAudioFocus(null);
        this.f30595W.removeMessages(9);
        this.f30595W.removeMessages(10);
        this.f30646y.setVisibility(8);
        this.f30630q.m34523U9();
        if (this.f30646y.m38934b()) {
            this.f30571B.m97448c();
        } else {
            try {
                iM97455l = this.f30571B.m97455l();
            } catch (Exception e11) {
                e11.printStackTrace();
                iM97455l = 0;
            }
            String string = getResources().getString(C8207R.string.recording_without_permission);
            String string2 = getResources().getString(C8207R.string.the_recording_time_is_too_short);
            getResources().getString(C8207R.string.send_failure_please);
            if (iM97455l > 0) {
                m35676ne(this.f30571B.m97450g(getContext()), Integer.toString(iM97455l));
            } else if (iM97455l == 401) {
                C6518a.m23606k(getContext(), string).m23623s();
            } else {
                C6518a.m23606k(getContext(), string2).m23623s();
            }
        }
        this.f30646y.setCancelRecord(false);
    }

    /* renamed from: Hd */
    public static void m35432Hd(Context context, EMMessage emMessage) {
        if (emMessage.getChatType() != EMMessage.ChatType.GroupChat) {
            return;
        }
        C8794v2.m34189q(context).m34200u(emMessage);
    }

    /* renamed from: Kd */
    private void m35445Kd(final Attachment attachment) {
        C10365p.m39541a(getContext(), new C9206z2(attachment));
    }

    /* renamed from: Ld */
    private void m35450Ld(EMMessage emMessage) {
        if (emMessage.getType() == EMMessage.Type.IMAGE) {
            m35438Id(emMessage);
        } else if (emMessage.getType() == EMMessage.Type.VOICE) {
            m35465Od(emMessage);
        }
    }

    /* renamed from: Nc */
    private boolean m35458Nc(EMMessage emMessage) {
        if (emMessage.getType() != EMMessage.Type.VOICE || emMessage.getStringAttribute("voiceToText", null) == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Nd */
    public void m35459Nd(final File file) {
        C10365p.m39541a(getContext(), new C9114e3(file));
    }

    /* renamed from: Ne */
    public static void m35460Ne(Context context, Intent args) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "start Intent ");
        Intent intent = new Intent(context, (Class<?>) ChattingFragment.class);
        intent.putExtras(args);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: Oe */
    public static boolean m35466Oe(Context context, String chatId) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "start chatId = " + chatId);
        Intent intent = new Intent(context, (Class<?>) ChattingFragment.class);
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(chatId);
        if (conversation != null) {
            if (conversation.getType() == EMConversation.EMConversationType.GroupChat) {
                intent.putExtra("imGroupName", chatId);
            } else {
                intent.putExtra("imUsername", chatId);
            }
        } else if (EMClient.getInstance().groupManager().getGroup(chatId) != null) {
            intent.putExtra("imGroupName", chatId);
        } else {
            return false;
        }
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        return true;
    }

    /* renamed from: Pc */
    private void m35469Pc(final InterfaceC0113c callBack) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "loadAttentState..");
        ContactPersonInfo contactPersonInfo = this.f30636t;
        if (contactPersonInfo != null && !TextUtils.isEmpty(contactPersonInfo.getUid())) {
            Account account = new Account();
            account.setUid(this.f30636t.getUid());
            new C16823a().m65151a(this, account, new C16823a.b() { // from class: com.chaoxing.mobile.chat.ui.j1
                @Override // com.chaoxing.mobile.login.personalInfo.C16823a.b
                /* renamed from: a */
                public final void mo37986a(ResponseResult responseResult) {
                    ChattingFragment.m35576t9(this.f33117a, callBack, responseResult);
                }
            });
        } else if (callBack != null) {
            callBack.mo575a(-1, "personInfo is null");
        }
    }

    /* renamed from: Qc */
    private void m35473Qc(final EMMessage emMessage) {
        String localUrl = ((EMVoiceMessageBody) emMessage.getBody()).getLocalUrl();
        File file = new File(localUrl);
        if (file.exists() && file.isFile()) {
            String msgId = emMessage.getMsgId();
            VoiceToTextCacheBean voiceToTextCacheBean = new VoiceToTextCacheBean();
            voiceToTextCacheBean.setId(msgId);
            voiceToTextCacheBean.setShowStatus(2);
            this.f30642w.notifyDataSetChanged();
            C10026l0.m38287g().mo38185a(msgId, voiceToTextCacheBean);
            C8815z3.m34330o(this, getContext(), localUrl, new C9170q2(msgId, emMessage));
            return;
        }
        C6518a.m23606k(getContext(), "操作失败,请稍候重试").m23623s();
        C40496a.m164887c().m31224b(new C9178s2(emMessage), this.f30599Y).mo31205b(new C9174r2());
    }

    /* renamed from: Re */
    public static void m35477Re(Context context, String chatId) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "startGroupChat chatId = " + chatId);
        Intent intent = new Intent(context, (Class<?>) ChattingFragment.class);
        intent.putExtra("imGroupName", chatId);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: Sa */
    private boolean m35479Sa(EMMessage emMessage, Attachment attachment) {
        AttShareTeacherScreenData data;
        AttWebPage att_web;
        EMMessage.Type type = emMessage.getType();
        if (type == EMMessage.Type.IMAGE) {
            return true;
        }
        if (type != EMMessage.Type.TXT || attachment == null || attachment.getAttachmentType() == 19) {
            return false;
        }
        if (attachment.getAttachmentType() == 25 && (att_web = attachment.getAtt_web()) != null && att_web.getType() == 1) {
            return false;
        }
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course == null || ((att_chat_course.getType() != 4 && att_chat_course.getAtype() != 14) || att_chat_course.getAtype() == 14)) {
                return false;
            }
            if (att_chat_course.getType() == 4) {
                return true;
            }
        }
        if (attachment.getAtt_notice() != null && "homework".equals(attachment.getAtt_notice().getTag())) {
            return false;
        }
        if (attachment.getAttachmentType() != 46) {
            return true;
        }
        AttShareTeacherScreen att_shareTeacherScreen = attachment.getAtt_shareTeacherScreen();
        if (att_shareTeacherScreen != null && (data = att_shareTeacherScreen.getData()) != null && data.getScreenShareType() != 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Se */
    public void m35482Se(String type, Bundle args, Intent intent) {
        args.putString("uid", AccountManager.m97946E().m97969F().getUid());
        args.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        args.putString("type", type);
        intent.putExtra("args", args);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Tc */
    public boolean m35486Tc() {
        int size;
        String string;
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "loadInitData..from = " + this.f30597X);
        if (this.f30597X == C10883e.f36829M) {
            Bundle arguments = getArguments();
            long j11 = 0;
            if (arguments != null) {
                j11 = arguments.getLong("firstMsgTime", 0L);
            }
            this.f30587P0.m32641G1(true);
            this.f30644x.clear();
            List<EMMessage> listSearchMsgFromDB = this.f30644x.searchMsgFromDB(j11 - 1, 30, EMConversation.EMSearchDirection.DOWN);
            Iterator<EMMessage> it = listSearchMsgFromDB.iterator();
            while (it.hasNext()) {
                this.f30644x.insertMessage(it.next());
            }
            if (listSearchMsgFromDB.size() < 30) {
                this.f30587P0.m32641G1(false);
            }
            if (arguments != null) {
                string = arguments.getString("kw");
            } else {
                string = null;
            }
            if (!C33960f.m137131g(listSearchMsgFromDB) && !TextUtils.isEmpty(string)) {
                MsgMarkInfo msgMarkInfo = new MsgMarkInfo();
                msgMarkInfo.setKeyword(string);
                msgMarkInfo.setMsgId(listSearchMsgFromDB.get(0).getMsgId());
                this.f30642w.m38015f(msgMarkInfo);
            }
            this.f30587P0.m32692h1();
        } else {
            EMConversation eMConversation = this.f30644x;
            if (eMConversation != null && eMConversation.getAllMessages() != null) {
                size = this.f30644x.getAllMessages().size();
            } else {
                size = 0;
            }
            if (this.f30594V0.size() <= 10 && size < 20) {
                this.f30587P0.m32678Z0();
                return true;
            }
        }
        return false;
    }

    /* renamed from: Ua */
    private boolean m35490Ua(EMMessage emMessage, Attachment attachment) {
        AttShareTeacherScreenData data;
        AttWebPage att_web;
        EMMessage.Type type = emMessage.getType();
        if (type == EMMessage.Type.IMAGE || type == EMMessage.Type.VOICE) {
            return true;
        }
        if (type != EMMessage.Type.TXT) {
            return false;
        }
        if (attachment == null) {
            return true;
        }
        if (attachment.getAttachmentType() == 19) {
            return false;
        }
        if (attachment.getAttachmentType() == 25 && (att_web = attachment.getAtt_web()) != null && att_web.getType() == 1) {
            return false;
        }
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course == null || (att_chat_course.getType() != 4 && att_chat_course.getAtype() != 14)) {
                return false;
            }
            if (att_chat_course.getAtype() == 14 && (C8768q1.m33765o1(this.f30638u) || C8768q1.m33755k1(this.f30638u) || C8768q1.m33773s1(this.f30638u))) {
                return false;
            }
            if (att_chat_course.getType() == 4) {
                return true;
            }
        }
        if (attachment.getAtt_notice() != null && "homework".equals(attachment.getAtt_notice().getTag())) {
            return false;
        }
        if (attachment.getAttachmentType() != 46) {
            return true;
        }
        AttShareTeacherScreen att_shareTeacherScreen = attachment.getAtt_shareTeacherScreen();
        if (att_shareTeacherScreen != null && (data = att_shareTeacherScreen.getData()) != null && data.getScreenShareType() != 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ub */
    public String m35491Ub() {
        ClipData clipDataM133246d = C32778a.m133243c(getContext()).m133246d();
        if (clipDataM133246d != null && clipDataM133246d.getItemCount() > 0) {
            ClipData.Item itemAt = clipDataM133246d.getItemAt(0);
            C40808a c40808aM165761e = C40809b.m165757d().m165761e();
            if (itemAt != null && c40808aM165761e != null && c40808aM165761e.m165753d() > 0 && clipDataM133246d.getDescription() != null && TextUtils.equals(clipDataM133246d.getDescription().getLabel(), "image") && TextUtils.equals(c40808aM165761e.m165754e(), "image")) {
                return ((C40810c) c40808aM165761e.m165752c(0)).m165767b();
            }
            return null;
        }
        return null;
    }

    /* renamed from: Uc */
    private void m35492Uc(GroupChatInfo localGroupChatInfo) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "loadJobHuntData...");
        ((InterfaceC41629a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41629a.class)).m168585m(AccountManager.m97946E().m97969F().getPuid(), this.f30640v).observe(this, new C9115f(localGroupChatInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xa */
    public void m35499Xa() {
        C16753a.m64942c(getContext(), new C9168q0());
    }

    /* renamed from: Xc */
    private void m35500Xc() {
        final EMConversation eMConversationM35496Vb = m35496Vb();
        if (eMConversationM35496Vb != null) {
            this.f30609d1 += eMConversationM35496Vb.getUnreadMsgCount();
            C6335d.m22919d().m23008u().mo22909i(f30529B1, this.f30609d1 + "；markAllMsgRead  = " + eMConversationM35496Vb.getUnreadMsgCount());
            new Thread(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.b1
                @Override // java.lang.Runnable
                public final void run() {
                    ChattingFragment.m35561p9(this.f32970a, eMConversationM35496Vb);
                }
            }).start();
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "markAllMsgRead mark end  = " + eMConversationM35496Vb.getUnreadMsgCount());
            this.f30609d1 = 0;
            EventBus.getDefault().post(new C32561l0());
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "markAllMsgRead err conversation1 is null");
    }

    /* renamed from: Ya */
    private boolean m35504Ya() {
        return C16758f.m64957a(getContext(), false);
    }

    /* renamed from: Yb */
    private static String m35505Yb(EMMessage emMessage) {
        Map<String, Object> mapExt = emMessage.ext();
        if (mapExt != null && !mapExt.isEmpty()) {
            return C41243d.m166798a().m107913D(mapExt);
        }
        return null;
    }

    /* renamed from: Zc */
    private void m35508Zc() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "onBatchCopy..");
        List<MessageForwardInfo> listM34242t = C8799w2.m34224r().m34242t();
        if (listM34242t != null) {
            C40809b.m165757d().m165759b();
            Iterator<MessageForwardInfo> it = listM34242t.iterator();
            while (it.hasNext()) {
                EMMessage message = this.f30644x.getMessage(it.next().getMsgId(), true);
                if (message.getType() == EMMessage.Type.IMAGE) {
                    C6335d.m22919d().m23008u().mo22909i(f30529B1, "copyImage..");
                    m35394Ab(message, true);
                } else {
                    Attachment attachmentM32614r0 = ChatRecordManager.m32614r0(new EmMessage(message));
                    if (attachmentM32614r0 != null) {
                        C6335d.m22919d().m23008u().mo22909i(f30529B1, "copyAtta..");
                        C17351f.m67368d(getContext(), attachmentM32614r0, true);
                    } else {
                        C6335d.m22919d().m23008u().mo22909i(f30529B1, "copyOther..");
                        m35597xb(message, true);
                    }
                }
            }
        }
    }

    /* renamed from: ac */
    private static String m35512ac(EMMessage emMessage) {
        EMMessageBody body = emMessage.getBody();
        if (body instanceof EMFileMessageBody) {
            return ((EMFileMessageBody) body).getRemoteUrl();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ad */
    public void m35513ad() {
        List<MessageForwardInfo> listM34242t = C8799w2.m34224r().m34242t();
        if (listM34242t == null) {
            return;
        }
        Iterator<MessageForwardInfo> it = listM34242t.iterator();
        while (it.hasNext()) {
            this.f30644x.removeMessage(it.next().getMsgId());
        }
        listM34242t.clear();
        m35696zd();
        mo34254H1(0);
        m35642Yc();
    }

    /* renamed from: bf */
    private void m35517bf(final EMGroup group) {
        C40496a.m164887c().m31224b(new C9187v(group), this.f30599Y).execute();
    }

    /* renamed from: dd */
    private void m35523dd() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "onClickBtnPublic..");
        List<String> list = this.f30590S;
        if (list != null && !list.isEmpty()) {
            String strRemove = this.f30590S.remove(r0.size() - 1);
            if (this.f30590S.isEmpty()) {
                this.f30628p.setVisibility(8);
            }
            m35396Ad(strRemove);
            return;
        }
        this.f30628p.setVisibility(8);
    }

    /* renamed from: ee */
    private void m35527ee() {
        String string;
        ArrayList<String> stringArrayList;
        String string2;
        String str;
        boolean z11;
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "sendMessageOnInit..");
        Bundle arguments = getArguments();
        String strM35480Sb = m35480Sb();
        if (arguments != null) {
            String string3 = arguments.getString("liveData");
            string2 = arguments.getString("imSendText");
            stringArrayList = arguments.getStringArrayList("imSendImgs");
            str = string3;
            string = arguments.getString("replyContent");
            z11 = arguments.getBoolean("showKeyboard", false);
        } else {
            string = "";
            stringArrayList = null;
            string2 = "";
            str = string2;
            z11 = false;
        }
        ArrayList<String> arrayList = stringArrayList;
        if (!TextUtils.isEmpty(string)) {
            m35564pe(strM35480Sb, string);
        }
        this.f30584N.postDelayed(new RunnableC9139j3(string2, m35485Tb(), strM35480Sb, z11, arrayList, str), 300L);
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("attachmentList");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            this.f30584N.postDelayed(new RunnableC9140k(parcelableArrayList, arguments), 350L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ff */
    public void m35530ff(final EMMessage emMessage) {
        boolean zMo35620Lc = mo35620Lc();
        if (!zMo35620Lc && emMessage.direct() == EMMessage.Direct.SEND) {
            if (System.currentTimeMillis() - emMessage.getMsgTime() > 86400000) {
                C6518a.m23606k(getContext(), getString(C8207R.string.can_recall_messages)).m23623s();
                return;
            }
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        if (this.f30614i) {
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        }
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28098e));
        eMMessageCreateSendMessage.setTo(this.f30640v);
        eMMessageCreateSendMessage.setAttribute(RemoteMessageConst.MSGID, emMessage.getMsgId());
        if ((zMo35620Lc || m35495Va(emMessage)) && emMessage.direct() != EMMessage.Direct.SEND) {
            eMMessageCreateSendMessage.setAttribute("msgId_from", emMessage.getFrom());
            eMMessageCreateSendMessage.setAttribute("msgId_time", emMessage.getMsgTime());
        }
        eMMessageCreateSendMessage.setMessageStatusCallback(new C9166p2(emMessage, eMMessageCreateSendMessage, zMo35620Lc));
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: hc */
    private void m35536hc() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "getPublicDialogRes..");
        ((InterfaceC41629a) C32535s.m132434f("https://im.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168562Y(AccountManager.m97946E().m97969F().getPuid(), this.f30640v).observe(this, new C9111e0());
    }

    /* renamed from: id */
    private void m35541id(final EMMessage emMessage) {
        if (emMessage.getType() == EMMessage.Type.VOICE) {
            m35472Qb(emMessage);
            return;
        }
        if (emMessage.getType() == EMMessage.Type.IMAGE) {
            this.f30575E.setVisibility(0);
            C40496a.m164887c().m31224b(new C9198x2(emMessage), this.f30599Y).mo31205b(new C9194w2(emMessage));
        } else if (emMessage.getType() == EMMessage.Type.TXT) {
            m35457Nb(emMessage.getStringAttribute(C10217h.f34604p, ((EMTextMessageBody) emMessage.getBody()).getMessage()));
        } else {
            m35449Lb(emMessage.getType(), emMessage.getBody());
        }
    }

    /* renamed from: jc */
    private int m35543jc(String msgId) {
        VoiceToTextCacheBean voiceToTextCacheBeanM153793e = C10026l0.m38287g().m153793e(msgId);
        if (voiceToTextCacheBeanM153793e != null) {
            return voiceToTextCacheBeanM153793e.getShowStatus();
        }
        return 0;
    }

    /* renamed from: mc */
    private void m35552mc() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "gotoJobHunt..");
        C22799v0.m91521c(getContext(), getString(C8207R.string.topic_job_hunt), "https://appcd.chaoxing.com/job/v2", 0);
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m35554n9(ChattingFragment chattingFragment, Boolean bool) {
        chattingFragment.getClass();
        if (bool.booleanValue()) {
            chattingFragment.m35433He();
        } else {
            C6518a.m23605j(chattingFragment.getContext(), C8207R.string.public_permission_external_storage_failed).m23623s();
        }
    }

    /* renamed from: nc */
    private void m35556nc() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "gotoStudyCommunity..");
        m35526ed(this.f30596W0.m33522d(this.f30640v));
    }

    /* renamed from: pe */
    private void m35564pe(String text, String reply) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "setCacheMessage..");
        if (!TextUtils.isEmpty(text.trim()) || !TextUtils.isEmpty(reply)) {
            String strM35480Sb = m35480Sb();
            String strM35485Tb = m35485Tb();
            if (TextUtils.equals(strM35480Sb, text) && TextUtils.equals(strM35485Tb, reply)) {
                return;
            }
            SharedPreferences.Editor editorEdit = this.f30578H.edit();
            editorEdit.putString("message_" + this.f30640v, text);
            editorEdit.putString("message_reply_" + this.f30640v, reply);
            editorEdit.putLong("message_time_" + this.f30640v, System.currentTimeMillis());
            editorEdit.commit();
        }
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m35565q9(ChattingFragment chattingFragment, String str) {
        if (C26119y.m106919e0(chattingFragment.getContext())) {
            return;
        }
        chattingFragment.m35396Ad(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qc */
    public void m35567qc() {
        C8815z3.m34313D(getContext());
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m35568r9(ChattingFragment chattingFragment, View view) {
        chattingFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        chattingFragment.f30630q.m34520R9();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m35571s9(ChattingFragment chattingFragment, EMMessage eMMessage, Attachment attachment) {
        if (!C26119y.m106919e0(chattingFragment.getContext())) {
            if (chattingFragment.f30614i && C8717g0.m33290k1(chattingFragment.f30638u.m692d()) && !chattingFragment.mo35620Lc()) {
                return;
            }
            chattingFragment.f30630q.m34516Oa(chattingFragment.m35525ec(eMMessage, attachment), chattingFragment.f30614i);
        }
    }

    /* renamed from: sb */
    private void m35573sb() {
        if (C16621d3.m64609c()) {
            C6518a.m23606k(getContext(), "正在直播请稍后再试").m23623s();
        } else {
            this.f30619k1.m158743q("android.permission.RECORD_AUDIO").subscribe(new C9135j());
        }
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m35576t9(ChattingFragment chattingFragment, InterfaceC0113c interfaceC0113c, ResponseResult responseResult) {
        chattingFragment.getClass();
        if (responseResult.getResult() == 1) {
            try {
                AttentionState attentionState = (AttentionState) responseResult.getData();
                chattingFragment.f30635s1 = attentionState.isFollower();
                chattingFragment.f30637t1 = attentionState.isFollowed();
                if (interfaceC0113c != null) {
                    interfaceC0113c.onSuccess(Boolean.valueOf(attentionState.isFollowed()));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                if (interfaceC0113c != null) {
                    interfaceC0113c.mo575a(-1, e11.toString());
                }
            }
        }
    }

    /* renamed from: td */
    private void m35579td(Attachment attachment) {
        C17267s.m66914h(getContext(), 1, C41243d.m166798a().m107913D(attachment));
    }

    /* renamed from: te */
    private void m35580te(boolean hasDraft) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "setInitMessage..hasDraft = " + hasDraft);
        if (!this.f30614i) {
            if (hasDraft) {
                if (this.f30644x.getAllMsgCount() <= 0) {
                    EMMessage eMMessageM38347b = C10041z.m38347b();
                    eMMessageM38347b.setMsgTime(System.currentTimeMillis());
                    eMMessageM38347b.setFrom(AccountManager.m97946E().m97969F().getUid());
                    eMMessageM38347b.setTo(this.f30640v);
                    C8717g0.m33237I0(eMMessageM38347b);
                    return;
                }
                return;
            }
            if (this.f30644x.getAllMsgCount() == 1 && C10041z.m38348c(this.f30644x.getLastMessage())) {
                EMConversation eMConversation = this.f30644x;
                eMConversation.removeMessage(eMConversation.getLastMessage().getMsgId());
                C6335d.m22919d().m23008u().mo22909i(f30529B1, "deleteConversation setInitMessage");
                C8717g0.m33263a0(getContext(), this.f30640v);
            }
        }
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m35581u9(ChattingFragment chattingFragment, View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        chattingFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C8717g0.m33312u0(chattingFragment.getContext()).m33371w1();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: ub */
    private void m35583ub() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "clearCacheMessage..");
        SharedPreferences.Editor editorEdit = this.f30578H.edit();
        editorEdit.remove("message_" + this.f30640v);
        editorEdit.remove("message_reply_" + this.f30640v);
        editorEdit.remove("message_time_" + this.f30640v);
        editorEdit.commit();
    }

    /* renamed from: vb */
    private void m35587vb(boolean isMyAttent, boolean isAttentMe) {
        if (!C33960f.m137136l(getContext())) {
            C6518a.m23605j(getContext(), C8207R.string.net_connection_closed_message).m23623s();
        } else if (isAttentMe) {
            C10007c.m38182a(getContext(), this.f30640v, this.f30636t);
        } else {
            m35633Vc(this.f30636t, new C9102c1(isMyAttent, isAttentMe));
        }
    }

    /* renamed from: vc */
    private void m35588vc() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "initGroup..");
        String string = getArguments().getString("imGroupName");
        if (!TextUtils.isEmpty(string)) {
            this.f30614i = true;
            EMGroup eMGroupM33298n0 = C8717g0.m33298n0(string);
            if (eMGroupM33298n0 != null) {
                mo35648af(eMGroupM33298n0);
                m35618Je();
                return;
            } else {
                this.f30640v = string;
                mo35629Rc(string);
                return;
            }
        }
        this.f30614i = false;
    }

    /* renamed from: w9 */
    public static /* synthetic */ void m35590w9(ChattingFragment chattingFragment, C38875b c38875b) {
        chattingFragment.getClass();
        if (c38875b.f141759b) {
            JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
            c13697b.m52633h(9).m52632g(10100);
            if (VoiceCallManager.m32820i0()) {
                c13697b.m52641p(257);
                c13697b.m52640o("正在语音通话，请稍后再试");
            }
            c13697b.m52639n(JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR.ordinal());
            JCameraActivity.m58701k6(chattingFragment, c13697b.m52626a(), 65313);
            return;
        }
        C6518a.m23605j(chattingFragment.getContext(), C8207R.string.public_permission_camera).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wd */
    public void m35593wd(boolean isMyAttent, boolean isAttentMe) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "postCallToAttentionState = " + isMyAttent + "_" + isAttentMe);
        int[] iArrM35540ic = m35540ic(isMyAttent, isAttentMe);
        int i11 = iArrM35540ic[0];
        int i12 = iArrM35540ic[1];
        C6784m.m24779o(this.f30575E, true);
        m35469Pc(new C9107d1(i11, i12, isMyAttent, isAttentMe));
    }

    /* renamed from: x9 */
    public static /* synthetic */ void m35595x9(ChattingFragment chattingFragment, C38875b c38875b) {
        chattingFragment.getClass();
        if (c38875b.f141759b) {
            if (C22672a.m90856a(chattingFragment.getContext())) {
                chattingFragment.m35659fb();
                return;
            }
            if (C22672a.m90858c(chattingFragment.getContext())) {
                C6518a.m23606k(chattingFragment.getContext(), "建议开启高精度位置信息服务").m23623s();
                chattingFragment.m35659fb();
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(chattingFragment.getContext());
            customerDialog.m24858C("请开启位置信息服务，开启后如果依然无法定位，请检查位置信息服务为高精度模式后重试");
            customerDialog.m24867L(R.string.ok, chattingFragment.new DialogInterfaceOnClickListenerC9132i1());
            customerDialog.m24862G(R.string.cancel, chattingFragment.new DialogInterfaceOnClickListenerC9137j1());
            customerDialog.setCanceledOnTouchOutside(false);
            customerDialog.setCancelable(false);
            customerDialog.show();
            return;
        }
        if (c38875b.f141760c) {
            chattingFragment.m35439Ie();
        } else {
            chattingFragment.m35439Ie();
        }
    }

    /* renamed from: xb */
    private void m35597xb(EMMessage emMessage, boolean isBatch) {
        String message;
        EMMessage.Type type = emMessage.getType();
        if (type == EMMessage.Type.VOICE) {
            m35409Db(isBatch, emMessage.getStringAttribute("voiceToText", null));
            return;
        }
        if (type == EMMessage.Type.TXT) {
            message = ((EMTextMessageBody) emMessage.getBody()).getMessage();
        } else {
            message = "";
        }
        m35409Db(isBatch, emMessage.getStringAttribute(C10217h.f34604p, message));
    }

    /* renamed from: xc */
    private void m35598xc() {
        C40496a.m164887c().m31224b(new C9202y2(), this.f30599Y).mo31205b(new C9158n2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yb */
    public void m35602yb(String text) {
        C40809b c40809bM165757d = C40809b.m165757d();
        c40809bM165757d.m165759b();
        c40809bM165757d.m165758a();
        C32778a.m133243c(getContext()).m133251i(ClipData.newPlainText(null, text));
        C6518a.m23605j(getContext(), C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: zc */
    private boolean m35607zc() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "initPersonInfo..");
        if (this.f30614i) {
            return true;
        }
        m35621Le(false);
        Bundle arguments = getArguments();
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) arguments.getParcelable("personInfo");
        this.f30636t = contactPersonInfo;
        if (contactPersonInfo == null) {
            String string = arguments.getString("imUsername");
            if (TextUtils.isEmpty(string)) {
                C6518a.m23606k(getContext(), "获取好友账号失败！").m23623s();
                m35663gd();
                return false;
            }
            this.f30641v1.m38353d(string).observe(this, new C9199y(arguments, string));
            this.f30640v = string;
        } else {
            this.f30572C.setVisibility(0);
            this.f30640v = this.f30636t.getUid();
        }
        m35464Oc();
        updateTitle();
        return true;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: A7 */
    public boolean mo32469A7() {
        C0134a c0134aM38195g = C10009d.m38194h().m38195g(this.f30640v);
        if (c0134aM38195g == null) {
            return false;
        }
        return c0134aM38195g.m653k();
    }

    /* renamed from: Bb */
    public String m35609Bb(String filePath) {
        String strM38217a = "";
        if (TextUtils.isEmpty(filePath)) {
            return "";
        }
        try {
            strM38217a = C10013f.m38217a(this.f30644x, filePath);
            C39261d.m159727d(new File(filePath), new File(strM38217a));
            return strM38217a;
        } catch (Exception e11) {
            e11.printStackTrace();
            return strM38217a;
        }
    }

    /* renamed from: Bc */
    public void m35610Bc() {
        getView().setOnTouchListener(new ViewOnTouchListenerC9172r0());
    }

    /* renamed from: Cb */
    public C40808a m35611Cb(String text) {
        C32778a.m133243c(C8104e.m30969l().m30979m()).m133251i(ClipData.newPlainText("text", text));
        C40809b c40809bM165757d = C40809b.m165757d();
        C40808a c40808aM165749h = C40808a.m165749h(text);
        c40808aM165749h.m165755i("text");
        c40809bM165757d.m165766j(c40808aM165749h);
        C6518a.m23605j(getContext(), C8207R.string.copy_success_tip).m23623s();
        return c40808aM165749h;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: D2 */
    public void mo32471D2(View anchor, final EMMessage emMessage, final Attachment attachment) {
        boolean z11;
        boolean booleanAttribute;
        int i11;
        String stringAttribute;
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "popupToobar..");
        if (this.f30610e1) {
            return;
        }
        C10217h c10217h = this.f30598X0;
        if (c10217h != null && c10217h.isShowing() && TextUtils.equals(emMessage.getMsgId(), this.f30598X0.m39037d())) {
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "popupToobar..isShow");
            return;
        }
        this.f30630q.m34529aa();
        C10217h c10217h2 = new C10217h(getContext());
        m35421Fb();
        this.f30598X0 = c10217h2;
        c10217h2.m39042i(emMessage);
        c10217h2.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent)));
        boolean z12 = true;
        c10217h2.setOutsideTouchable(true);
        c10217h2.setFocusable(false);
        EMMessage.Type type = emMessage.getType();
        ArrayList arrayList = new ArrayList();
        Object obj = emMessage.ext().get(C8560b.f28125r0);
        if (obj != null && !TextUtils.isEmpty(obj.toString())) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ((attachment != null && (attachment.getAtt_clouddisk() != null || attachment.getAtt_cloudFolder() != null || attachment.getAtt_video() != null || attachment.getAtt_voice() != null)) || type == EMMessage.Type.IMAGE || type == EMMessage.Type.VOICE) {
            arrayList.add(PopupItemButton.BUTTON_SAVE_TO_CLOUD);
        }
        int iM35543jc = m35543jc(emMessage.getMsgId());
        if (type == EMMessage.Type.VOICE && emMessage.status() == EMMessage.Status.SUCCESS) {
            EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) emMessage.getBody();
            if (iM35543jc == 0 && !m35458Nc(emMessage) && eMVoiceMessageBody.getLength() <= 60) {
                arrayList.add(PopupItemButton.BUTTON_TO_TEXT);
            }
        }
        if (type == EMMessage.Type.TXT && attachment == null) {
            try {
                stringAttribute = emMessage.getStringAttribute("expression_id");
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                stringAttribute = null;
            }
            booleanAttribute = emMessage.getBooleanAttribute(C8560b.f28094c, false);
            if (TextUtils.isEmpty(stringAttribute) && !booleanAttribute) {
                arrayList.add(PopupItemButton.BUTTON_COPY);
                if (!z11) {
                    arrayList.add(PopupItemButton.BUTTON_TODO);
                }
                arrayList.add(PopupItemButton.BUTTON_FORWARD);
            }
        } else {
            if (m35458Nc(emMessage)) {
                arrayList.add(PopupItemButton.BUTTON_COPY);
                arrayList.add(PopupItemButton.BUTTON_TODO);
                arrayList.add(PopupItemButton.BUTTON_FORWARD);
            } else {
                if (m35479Sa(emMessage, attachment)) {
                    arrayList.add(PopupItemButton.BUTTON_COPY);
                }
                if (m35484Ta(emMessage, attachment) && !z11) {
                    arrayList.add(PopupItemButton.BUTTON_TODO);
                }
                if (m35490Ua(emMessage, attachment)) {
                    arrayList.add(PopupItemButton.BUTTON_FORWARD);
                }
            }
            booleanAttribute = false;
        }
        m35475Ra(emMessage, arrayList);
        if ((emMessage.direct() == EMMessage.Direct.SEND || mo35620Lc() || m35495Va(emMessage)) && !booleanAttribute && emMessage.status() == EMMessage.Status.SUCCESS && (attachment == null || attachment.getAttachmentType() != 19)) {
            arrayList.add(PopupItemButton.BUTTON_WITHDRAW);
        }
        m35436Ib(arrayList);
        arrayList.add(PopupItemButton.BUTTON_DELETE);
        if (type == EMMessage.Type.IMAGE && emMessage.getLongAttribute("gifFileSize", 0L) <= 0) {
            arrayList.add(PopupItemButton.BUTTON_EDIT);
        }
        if (arrayList.contains(PopupItemButton.BUTTON_FORWARD)) {
            arrayList.add(PopupItemButton.BUTTON_MULTI_SELECT);
        }
        if (this.f30614i && !TextUtils.equals(emMessage.getFrom(), AccountManager.m97946E().m97969F().getUid())) {
            arrayList.add(PopupItemButton.BUTTON_REPLY_PERSON);
        }
        if (emMessage.direct() == EMMessage.Direct.RECEIVE && C17351f.m67366b(attachment)) {
            arrayList.add(PopupItemButton.BUTTON_REPORT);
        }
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            switch (C9163p.f30778b[arrayList.get(i12).ordinal()]) {
                case 1:
                    c10217h2.m39036c(C8207R.string.topiclist_code_Copy, new ViewOnClickListenerC9189v1(emMessage, attachment));
                    break;
                case 2:
                    c10217h2.m39036c(C8207R.string.message_to_do, new ViewOnClickListenerC9193w1(emMessage, attachment));
                    break;
                case 3:
                    c10217h2.m39036c(C8207R.string.save_to_cloud_short, new ViewOnClickListenerC9197x1(emMessage, attachment));
                    break;
                case 4:
                    c10217h2.m39036c(C8207R.string.grouplist_forward, new ViewOnClickListenerC9201y1(z11, emMessage, attachment));
                    break;
                case 5:
                    c10217h2.m39036c(C8207R.string.common_menu_delete, new ViewOnClickListenerC9205z1(emMessage));
                    break;
                case 6:
                    c10217h2.m39036c(C8207R.string.message_notice_recall, new ViewOnClickListenerC9093a2(emMessage));
                    break;
                case 7:
                    if (iM35543jc == 1) {
                        i11 = C8207R.string.convert_to_text_hide;
                    } else {
                        i11 = C8207R.string.convert_to_text;
                    }
                    c10217h2.m39036c(i11, new ViewOnClickListenerC9098b2(emMessage));
                    break;
                case 8:
                    c10217h2.m39036c(C8207R.string.edit, new ViewOnClickListenerC9108d2(emMessage));
                    break;
                case 9:
                    c10217h2.m39036c(C8207R.string.multi_select, new ViewOnClickListenerC9113e2(emMessage, attachment));
                    break;
                case 10:
                    c10217h2.m39036c(C8207R.string.pcenter_letter_reply, new ViewOnClickListenerC9118f2(emMessage, attachment));
                    break;
                case 11:
                    c10217h2.m39036c(C8207R.string.message_tip_reply_person, new ViewOnClickListenerC9123g2(emMessage, attachment));
                    break;
                case 12:
                    c10217h2.m39036c(C8207R.string.topic_Report, new ViewOnClickListenerC9128h2(attachment));
                    break;
            }
        }
        c10217h2.m39046m();
        if (emMessage.direct() != EMMessage.Direct.RECEIVE) {
            z12 = false;
        }
        c10217h2.m39043j(anchor, z12);
        C6778g.m24682d().m24684b(c10217h2);
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: G8 */
    public void mo32722G8(C8775r3.n videoInfo) {
        if (TextUtils.isEmpty(videoInfo.m33997g())) {
            EMMessage eMMessageCreateTxtSendMessage = EMMessage.createTxtSendMessage("[视频]", this.f30640v);
            eMMessageCreateTxtSendMessage.setAttribute("temp_video_path", videoInfo.m33996f());
            eMMessageCreateTxtSendMessage.setAttribute("to_chat", this.f30640v);
            C8717g0.m33237I0(eMMessageCreateTxtSendMessage);
            videoInfo.m34009s(eMMessageCreateTxtSendMessage.getMsgId());
            this.f30587P0.m32693i1();
        }
    }

    /* renamed from: Gb */
    public void m35613Gb() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C22775j0.m91372k(getContext(), "sp_live_imgroup_id");
        C22775j0.m91372k(getContext(), "sp_live_chat_id");
        C22775j0.m91372k(getContext(), "sp_live_info");
        C22775j0.m91372k(getContext(), "sp_live_anchor_id");
        C22775j0.m91372k(getContext(), "sp_live_course_info");
    }

    /* renamed from: Gd */
    public void m35614Gd(final String name, final String imUsername, final String avatarUrl) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "saveContactPerson..");
        C40496a.m164887c().m31224b(new C9091a0(name, imUsername, avatarUrl), this.f30599Y).execute();
    }

    /* renamed from: Jd */
    public void mo35617Jd(String data) {
        if (m35616Jc()) {
            C22775j0.m91371j(getContext(), "sp_live_imgroup_id", this.f30640v);
        } else {
            C22775j0.m91371j(getContext(), "sp_live_chat_id", this.f30640v);
        }
        C22775j0.m91371j(getContext(), "sp_live_info", data);
    }

    /* renamed from: Je */
    public void m35618Je() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "showRightBtn..");
        this.f30572C.setVisibility(0);
    }

    /* renamed from: Kc */
    public boolean m35619Kc(EMMessage emMessage) {
        if (TextUtils.equals(this.f30640v, C8717g0.m33271e0(emMessage))) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: M5 */
    public void mo32474M5() {
        m35421Fb();
    }

    /* renamed from: Me */
    public void m35623Me(final boolean silent, long delayedTime) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "silentTalk...= " + silent);
        this.f30584N.postDelayed(new RunnableC9204z0(silent), delayedTime);
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: N5 */
    public void mo32723N5(C8775r3.n videoInfo, String errorMsg) {
        if (!C26119y.m106919e0(getContext()) && !TextUtils.isEmpty(errorMsg)) {
            C6518a.m23606k(getContext(), errorMsg).m23623s();
        }
    }

    /* renamed from: Pe */
    public void m35626Pe(Intent intent) throws ClassNotFoundException {
        try {
            C8107h.m31046a(getContext(), Class.forName(intent.getComponent().getClassName()), intent.getExtras());
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: Q5 */
    public boolean mo32476Q5() {
        return mo35620Lc();
    }

    /* renamed from: Qd */
    public void m35627Qd(Attachment attachment, String attachmentStr, String attType) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "sendAttachment...");
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody("[" + attType + "]"));
        try {
            eMMessageCreateSendMessage.setAttribute("attachment", new JSONObject(attachmentStr));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        mo35653ce(eMMessageCreateSendMessage, attachment, false);
    }

    /* renamed from: Qe */
    public void m35628Qe(Intent intent, int requestCode) {
        try {
            C8107h.m31050e(this, Class.forName(intent.getComponent().getClassName()), intent.getExtras(), requestCode);
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: R1 */
    public void mo32477R1(final String msgId) {
        if (EMClient.getInstance().chatManager().getMessage(msgId) == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity2) {
            ((BaseActivity2) activity).m31657U4();
        }
        this.f30584N.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.d1
            @Override // java.lang.Runnable
            public final void run() {
                ChattingFragment.m35565q9(this.f33019a, msgId);
            }
        }, 100L);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: R4 */
    public void mo32478R4() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "hiddenToUnReadView..");
        this.f30577G.setVisibility(8);
    }

    /* renamed from: Rc */
    public void mo35629Rc(final String groupId) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "loadGroupDetail.." + groupId);
        m35631Sc(groupId, false);
    }

    /* renamed from: Sc */
    public void m35631Sc(final String groupId, boolean refreshMember) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "loadGroupDetail.." + groupId + ";refreshMember = " + refreshMember);
        int[] iArr = {0};
        C40496a.m164887c().m31224b(new C9195x(groupId, refreshMember, iArr), this.f30599Y).mo31205b(new C9191w(iArr, groupId));
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: T2 */
    public Activity mo32479T2() {
        return getActivity();
    }

    /* renamed from: Ue */
    public void m35632Ue() {
        if (TextUtils.equals(AccountManager.m97946E().m97969F().getFid(), this.f30636t.getFid())) {
            C10007c.m38182a(getContext(), this.f30640v, this.f30636t);
            return;
        }
        if (!TextUtils.equals(AccountManager.m97946E().m97969F().getFid(), this.f30636t.getFid()) && this.f30637t1) {
            C10007c.m38182a(getContext(), this.f30640v, this.f30636t);
        } else if (!TextUtils.equals(AccountManager.m97946E().m97969F().getFid(), this.f30636t.getFid())) {
            m35587vb(this.f30635s1, this.f30637t1);
        }
    }

    /* renamed from: Vc */
    public void m35633Vc(ContactPersonInfo personalInfo, InterfaceC0113c<Boolean> callback) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "loadUnitConfigList..");
        if (personalInfo == null) {
            callback.mo575a(-1, "personalInfo is null");
            return;
        }
        C6784m.m24779o(this.f30575E, true);
        ((InterfaceC37470d) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153991k(personalInfo.getPuid(), AccountManager.m97946E().m97969F().getPuid()).observe(this, new C9112e1(callback));
    }

    /* renamed from: Ve */
    public void m35635Ve() {
        C8815z3.m34313D(getContext());
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: W3 */
    public void mo32724W3(C8775r3.n videoInfo, Attachment attachment) {
        if (!TextUtils.isEmpty(videoInfo.m33997g())) {
            EMMessage message = this.f30644x.getMessage(videoInfo.m33997g(), true);
            if (message != null) {
                String stringAttribute = message.getStringAttribute("to_chat", null);
                if (TextUtils.isEmpty(stringAttribute) || !TextUtils.equals(stringAttribute, this.f30640v)) {
                    return;
                }
                message.setAttribute("to_chat", "");
                message.setAttribute("temp_video_path", "");
                try {
                    message.setAttribute("attachment", new JSONObject(C41243d.m166798a().m107913D(attachment)));
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                mo35653ce(message, attachment, false);
            }
        }
    }

    /* renamed from: Wa */
    public void m35636Wa() {
        if (C8717g0.m33312u0(getContext()).m33351V0()) {
            C6784m.m24778n(this.f30581K, 0);
        } else {
            C6784m.m24778n(this.f30581K, 8);
        }
    }

    /* renamed from: Wd */
    public void m35639Wd(File file) {
        if (!file.exists()) {
            return;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.FILE);
        eMMessageCreateSendMessage.setTo(this.f30640v);
        eMMessageCreateSendMessage.addBody(new EMNormalFileMessageBody(file));
        m35647ae(eMMessageCreateSendMessage);
    }

    /* renamed from: We */
    public boolean m35640We(List<Integer> unitList) {
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitList != null && unitConfigInfos != null) {
            for (Integer num : unitList) {
                num.intValue();
                Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
                while (it.hasNext()) {
                    if (Integer.valueOf(it.next().getFid()).equals(num)) {
                        return true;
                    }
                }
            }
            return false;
        }
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "takeIntersectionUnits = null");
        return false;
    }

    /* renamed from: Xb */
    public final String m35641Xb(C0139f emGroup, List<AtToInfo> data) {
        ContactPersonInfo contactPersonInfoM139874Q;
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "getCurrentCustomerService");
        if (emGroup != null) {
            for (AtToInfo atToInfo : data) {
                if (atToInfo != null && (contactPersonInfoM139874Q = C35189c.m139842N(getContext()).m139874Q(atToInfo.getUid())) != null && contactPersonInfoM139874Q.isSmartService()) {
                    return contactPersonInfoM139874Q.getPuid();
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: Yd */
    public void m35643Yd(File file, boolean original) {
        if (!file.exists()) {
            return;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.IMAGE);
        eMMessageCreateSendMessage.setTo(this.f30640v);
        eMMessageCreateSendMessage.addBody(new EMImageMessageBody(file));
        mo32473I6(eMMessageCreateSendMessage, original);
    }

    /* renamed from: Zd */
    public void m35646Zd(String filePath) {
        if (TextUtils.isEmpty(filePath)) {
            return;
        }
        m35643Yd(new File(filePath), false);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: a8 */
    public void mo32483a8(String uid, InterfaceC24199o loadPersonListener) {
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(uid);
        m35638Wc(hashSet, loadPersonListener);
    }

    @Subscribe
    public void addLiveAttachment(C33643f event) {
        m35630Rd(event.m136009a());
    }

    /* renamed from: af */
    public void mo35648af(EMGroup group) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "updateImGroup...");
        if (group != null) {
            this.f30638u = new C0139f(group);
            if (this.f30614i) {
                this.f30630q.m34507Ka(getContext(), group, mo35620Lc());
            }
            m35517bf(group);
            String strM693e = this.f30638u.m693e();
            this.f30640v = strM693e;
            C8768q1.f29109H.add(strM693e);
            updateTitle();
            m35520cf();
            if (this.f30607c0) {
                this.f30584N.postDelayed(new RunnableC9179t(), 5000L);
            } else {
                C6335d.m22919d().m23008u().mo22909i(f30529B1, "silentTalk not ByCmd ");
                m35623Me(C8717g0.m33290k1(group), 500L);
            }
        }
    }

    /* renamed from: bb */
    public void m35649bb() {
        JSONArray jSONArrayM35547kc = m35547kc();
        if (jSONArrayM35547kc != null && jSONArrayM35547kc.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m87271u0(getContext()));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35662gc(jSONArrayM35547kc));
            Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65320);
        }
    }

    /* renamed from: cb */
    public void m35651cb() {
        C14123t.m54263b().m54276n(this.f30649z1);
        C14123t.m54264f(getContext());
    }

    /* renamed from: cc */
    public long m35652cc() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "getLastRecentImageTime");
        return getActivity().getSharedPreferences("recent_picture", 0).getLong("last_picture_time", 0L);
    }

    /* renamed from: db */
    public void m35654db() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(getContext());
        } else if (VoiceCallManager.m32820i0()) {
            C6518a.m23606k(getContext(), "正在语音通话，请稍后再试").m23623s();
        } else {
            C16651j3.m64724r(getContext(), "0", "1", this.f30640v, true, 65320);
        }
    }

    /* renamed from: de */
    public boolean m35655de(EMMessage message, Attachment attachment, boolean original, InterfaceC0113c callBack) {
        if (!m35504Ya()) {
            return false;
        }
        if (this.f30614i) {
            message.setChatType(EMMessage.ChatType.GroupChat);
        }
        message.setTo(this.f30640v);
        this.f30587P0.m32710y1(message, attachment, original, callBack);
        MobclickAgent.onEvent(getContext(), "sendMessage");
        return true;
    }

    /* renamed from: df */
    public void m35656df(Uri uri) {
        C8750m3.m33574y(getContext()).m33586n(this.f30640v, new C9161o1(uri));
    }

    /* renamed from: eb */
    public void m35657eb() {
        AlbumSelector.m27593c().m27601d(2).m27604g(20).m27605h(true).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(this, 65314);
        C41939h.m169691c().m169698j();
    }

    /* renamed from: ef */
    public <T extends View> T m35658ef(View view, int i11) {
        return (T) C6783l.m24761k(view, i11);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: f6 */
    public void mo29781f6(CharSequence text, ChatMsgReply chatMsgReply, InterfaceC24110v operable) {
        m35583ub();
        m35669ke(text, chatMsgReply, operable);
    }

    /* renamed from: gd */
    public final void m35663gd() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "onFinishFragment");
        InterfaceC9144k3 interfaceC9144k3 = this.f30643w1;
        if (interfaceC9144k3 != null) {
            interfaceC9144k3.mo35722a();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void getPublic(C32576t event) {
        if (TextUtils.equals(event.m132477a(), this.f30640v)) {
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "getPublic..");
            m35536hc();
        }
    }

    @Override // com.chaoxing.mobile.chat.manager.C8799w2.g
    /* renamed from: h6 */
    public void mo34255h6(int maxCount) {
        C6518a.m23605j(getContext(), C8207R.string.more_than_maximum_limit).m23623s();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: i3 */
    public void mo29784i3(ExpressionInfo expressionInfo) {
        if (C8715f3.m33214c(getContext()).m33216b()) {
            if (C33147g.m134601b(500L)) {
                return;
            }
            C6518a.m23606k(getContext(), getString(C8207R.string.tip_message_send_limit)).m23623s();
            return;
        }
        m35634Vd(expressionInfo);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: j8 */
    public void mo32488j8(String userId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, userId);
        if (!this.f30614i) {
            intentM101055b.putExtra(C10883e.f36843a, C10883e.f36859i);
        }
        if (this.f30614i && this.f30638u != null) {
            intentM101055b.putExtra("extroInfo", m35507Zb());
        }
        startActivity(intentM101055b);
    }

    /* renamed from: jb */
    public void m35666jb() {
        C18599q.m73234w(getContext(), null, 8, null, null, false, false, false, false, false, null, true, 65361);
    }

    /* renamed from: kb */
    public void m35667kb() {
        JSONArray jSONArrayM35547kc = m35547kc();
        if (jSONArrayM35547kc != null && jSONArrayM35547kc.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m87346z0(getContext(), 1));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35662gc(jSONArrayM35547kc));
            Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65320);
        }
    }

    /* renamed from: lb */
    public void m35670lb() {
        JSONArray jSONArrayM35547kc = m35547kc();
        if (jSONArrayM35547kc != null && jSONArrayM35547kc.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86596A0(getContext(), 1));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35662gc(jSONArrayM35547kc));
            Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65320);
        }
    }

    /* renamed from: le */
    public void m35671le(CharSequence content, ChatMsgReply chatMsgReply, InterfaceC24110v operable, AnswerInfoBean.AnswerItemBean bean) {
        String string = content.toString();
        if (TextUtils.isEmpty(string.trim())) {
            C6518a.m23606k(getContext(), "不能发送空白消息").m23623s();
            return;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody(string));
        C40496a.m164886b().mo31222a(new C9146l0(string, eMMessageCreateSendMessage, bean)).mo31205b(new C9136j0(eMMessageCreateSendMessage, chatMsgReply, operable));
    }

    /* renamed from: mb */
    public void m35672mb() {
        Intent intentM84911qa = ResourceSelectorFragment.m84911qa(getContext());
        if (intentM84911qa != null) {
            startActivityForResult(intentM84911qa, 65319);
        }
        C21592x.m85366d().m85374i(this.f30647y1);
    }

    /* renamed from: me */
    public void m35673me(File file, String length, String text) {
        if (!file.exists()) {
            return;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.VOICE);
        eMMessageCreateSendMessage.setTo(this.f30640v);
        eMMessageCreateSendMessage.addBody(new EMVoiceMessageBody(file, Integer.parseInt(length)));
        if (text != null) {
            eMMessageCreateSendMessage.setAttribute("voiceToText", text);
        }
        m35647ae(eMMessageCreateSendMessage);
    }

    /* renamed from: nb */
    public void m35674nb() {
        JSONArray jSONArrayM35547kc = m35547kc();
        if (jSONArrayM35547kc != null && jSONArrayM35547kc.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86641D0(getContext(), 1));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35662gc(jSONArrayM35547kc));
            Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65320);
        }
    }

    /* renamed from: ne */
    public void m35676ne(String filePath, String length) {
        if (TextUtils.isEmpty(filePath)) {
            return;
        }
        m35673me(new File(filePath), length, null);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    public void notifyDataSetChanged() {
        if (C26119y.m106919e0(getContext())) {
            return;
        }
        this.f30576F.setVisibility(8);
        this.f30642w.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: o3 */
    public void mo32491o3(final List<C8559a> tempListMessage) {
        getActivity().runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.e1
            @Override // java.lang.Runnable
            public final void run() {
                ChattingFragment.m35585v9(this.f33030a, tempListMessage);
            }
        });
    }

    /* renamed from: ob */
    public void m35677ob() {
        JSONArray jSONArrayM35547kc = m35547kc();
        if (jSONArrayM35547kc != null && jSONArrayM35547kc.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86671F0(getContext(), 1));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35662gc(jSONArrayM35547kc));
            Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65320);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f30641v1 = (ChattingViewModel) new ViewModelProvider(this).get(ChattingViewModel.class);
        mo35686re();
        this.f30601Z = C8784t2.m34122d(getContext());
        this.f30603a0 = C8717g0.m33312u0(getContext());
        ChatRecordManager chatRecordManager = new ChatRecordManager(getActivity(), this.f30594V0);
        this.f30587P0 = chatRecordManager;
        chatRecordManager.m32646K1(true);
        this.f30587P0.m32632B1(this);
        this.f30587P0.m32636D1(this);
        this.f30591T = C8768q1.m33733O0(getContext());
        this.f30585O = C35189c.m139842N(getContext());
        this.f30578H = getActivity().getSharedPreferences("chat_info", 0);
        this.f30588Q = new C8754n2(getContext());
        this.f30596W0 = C8744l2.m33520e(getContext());
        C8799w2.m34224r().m34225A(this);
        EventBus.getDefault().register(this);
        m35692wc();
        getActivity().getSupportFragmentManager().beginTransaction().replace(C8207R.id.fl_footer, this.f30630q).commitAllowingStateLoss();
        C9927n c9927n = new C9927n(getActivity(), this.f30594V0);
        this.f30642w = c9927n;
        c9927n.m38012c(this);
        this.f30624n.setAdapter((BaseAdapter) this.f30642w);
        this.f30587P0.m32645J1(this.f30624n);
        C8750m3.m33574y(getContext()).m33593u();
        m35689uc();
        this.f30624n.setOnScrollListener(this);
        m35589ve();
        m35610Bc();
        C8775r3.m33954v(getContext()).m33971m(this);
        this.f30630q.m34540oa(this);
        this.f30630q.m34546ua(this);
        this.f30630q.m34543ra(this.f30588Q);
        this.f30602Z0 = (AudioManager) getActivity().getSystemService("audio");
        SensorManager sensorManager = (SensorManager) getActivity().getSystemService(C30777bt.f117979ac);
        this.f30604a1 = sensorManager;
        this.f30606b1 = sensorManager.getDefaultSensor(8);
        C8794v2.m34189q(getContext()).m34190j();
        this.f30619k1 = new C38876c(this);
        m35400Bd();
    }

    @Subscribe
    public void onChattingActivityOpened(C32588z event) {
        if (C26119y.m106919e0(getContext()) || event.m132489a() == getContext()) {
            return;
        }
        m35663gd();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f30634s) {
            m35642Yc();
        } else if (v11 == this.f30626o) {
            m35519cd();
        } else if (v11 == this.f30628p) {
            m35523dd();
        } else {
            TextView textView = this.f30577G;
            if (v11 == textView) {
                textView.setVisibility(8);
                m35396Ad(null);
            } else if (v11 == this.f30612g1) {
                m35397Ae();
            } else if (v11 == this.f30613h1) {
                m35608ze();
            } else if (v11 == this.f30615i1) {
                m35508Zc();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        m35693xe(newConfig);
        mo32474M5();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_chatting, (ViewGroup) null);
        m35410Dc(viewInflate);
        m35693xe(getActivity().getResources().getConfiguration());
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C14123t.m54263b().m54274l();
        this.f30601Z.m34134n();
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        this.f30588Q.m33701e();
        this.f30599Y.shutdownNow();
        C10006b0.m38164f().m38167c();
        C8775r3.m33954v(getContext()).m33962H(this);
        C10026l0.m38287g().mo29272c();
        if (this.f30644x == null) {
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "onDestroy..conversation is null");
            m35496Vb();
        }
        if (this.f30644x != null) {
            if (this.f30587P0.m32656R0()) {
                this.f30644x.clear();
                this.f30644x.loadMoreMsgFromDB(null, 20);
            } else {
                List<EMMessage> allMessages = this.f30644x.getAllMessages();
                if (allMessages != null && allMessages.size() > 50) {
                    this.f30644x.clear();
                }
            }
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "onDestroy..markAllMessagesAsRead() = " + this.f30644x.conversationId());
            new Thread(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.l1
                @Override // java.lang.Runnable
                public final void run() {
                    ChattingFragment.m35557o9(this.f33150a);
                }
            }).start();
            C6335d.m22919d().m23008u().mo22909i(f30529B1, "onDestroy..unRaedCount = " + this.f30644x.getUnreadMsgCount() + ";conversation = " + this.f30644x);
        }
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "onDestroy..end");
        C8799w2.m34224r().m34228e();
        C8799w2.m34224r().m34225A(null);
        getActivity().unregisterReceiver(this.f30570A1);
        if (this.f30614i) {
            C8768q1.f29109H.remove(this.f30640v);
        }
        ChatRecordManager chatRecordManager = this.f30587P0;
        if (chatRecordManager != null) {
            chatRecordManager.m32689f0();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onLoginAnotherDevice(C32568p event) {
        m35636Wa();
        if (!event.f125925a) {
            m35598xc();
        }
        m35696zd();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f30603a0.m33355X(this.f30640v);
        if (this.f30614i) {
            this.f30603a0.m33353W(this.f30640v);
            this.f30603a0.m33350V(this.f30640v);
        }
        C10245a.m39087b().m39088a(new SelectTextEvent("dismissAllIns"));
        m35500Xc();
        this.f30624n.setOnPause(true);
        this.f30630q.m34531ca();
        this.f30586P.m91288a();
        this.f30586P = null;
        this.f30601Z.m34132l();
        this.f30604a1.unregisterListener(this);
        EMClient.getInstance().chatManager().removeMessageListener(this.f30645x1);
        C10030o.m38296b(getContext()).m38308m(null);
        if (!this.f30592U) {
            m35635Ve();
        }
        if (this.f30602Z0 != null && !VoiceCallManager.m32820i0() && !LessonOnlineManager.m41792q5() && this.f30602Z0.getMode() != 0) {
            this.f30602Z0.setMode(0);
        }
    }

    @Subscribe
    public void onReEditText(C32557j0 event) {
        if (event.m132461a() == getContext() && !this.f30573C0) {
            this.f30630q.m34545ta(0);
            this.f30630q.m34506K9(event.m132462b());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f30584N.post(new RunnableC9106d0());
        if (this.f30605b0) {
            this.f30605b0 = false;
        } else {
            m35696zd();
            m35500Xc();
            if (this.f30614i) {
                EMGroup eMGroupM33298n0 = C8717g0.m33298n0(this.f30640v);
                mo35648af(eMGroupM33298n0);
                this.f30630q.m34505Ja(getContext(), eMGroupM33298n0, mo35620Lc());
            }
            updateTitle();
        }
        this.f30586P = new C22758b(getContext());
        this.f30601Z.m34133m();
        this.f30604a1.registerListener(this, this.f30606b1, 3);
        EMClient.getInstance().chatManager().addMessageListener(this.f30645x1);
        C10030o.m38296b(getContext()).m38308m(this.f30640v);
        this.f30592U = false;
        if (this.f30614i) {
            m35536hc();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("toChatUsername", this.f30640v);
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
        m35560oe();
    }

    @Override // com.hyphenate.EMCallBack
    public void onSuccess() {
        EMConversation.EMConversationType eMConversationType;
        try {
            EMClient.getInstance().chatManager().loadAllConversations();
            EMClient.getInstance().groupManager().loadAllGroups();
            EMChatManager eMChatManagerChatManager = EMClient.getInstance().chatManager();
            String str = this.f30640v;
            if (this.f30614i) {
                eMConversationType = EMConversation.EMConversationType.GroupChat;
            } else {
                eMConversationType = EMConversation.EMConversationType.Chat;
            }
            this.f30644x = eMChatManagerChatManager.getConversation(str, eMConversationType, true);
            EMLog.m113212i(f30529B1, "createIfNotExists onSuccess = " + this.f30640v + ", isGoupChat = " + this.f30614i);
            this.f30600Y0 = new EmConversationCache(this.f30644x);
            this.f30584N.post(new RunnableC9184u0());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Subscribe
    public void onUpdateGroupChat(C32569p0 event) {
        m35644Ye();
    }

    @Subscribe
    public void onVoiceCallAgain(C32581v0 event) {
        m35632Ue();
    }

    @Subscribe
    public void openLive(C32580v event) {
        if (event.m132483b() == getContext()) {
            m35682qd(event.m132484c(), event.m132482a().getSubTitle());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void openRedPacket(C39511a event) {
        int i11;
        if (event.m160345a() == getContext()) {
            Context context = getContext();
            String strM160346b = event.m160346b();
            if (this.f30614i) {
                i11 = C10883e.f36879s;
            } else {
                i11 = C10883e.f36859i;
            }
            C10014f0.m38228g(context, strM160346b, i11);
        }
    }

    /* renamed from: qb */
    public void m35681qb() {
        JSONArray jSONArrayM35547kc = m35547kc();
        if (jSONArrayM35547kc != null && jSONArrayM35547kc.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86716I0(getContext(), 1));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35662gc(jSONArrayM35547kc));
            Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65320);
        }
    }

    /* renamed from: rb */
    public void m35684rb() {
        ArrayList<ContactPersonInfo> arrayListM35522dc = m35522dc();
        if (arrayListM35522dc != null && !arrayListM35522dc.isEmpty()) {
            Intent intent = new Intent(getContext(), (Class<?>) TopicDiscussionActivity.class);
            SelPersonInfo selPersonInfo = new SelPersonInfo();
            selPersonInfo.list_person.addAll(arrayListM35522dc);
            intent.putExtra(C33665n.f128666z, selPersonInfo);
            startActivityForResult(intent, 65321);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshChatList(C32545d0 event) {
        if (TextUtils.equals(event.m132447a(), this.f30640v)) {
            m35696zd();
        }
    }

    /* renamed from: sc */
    public void mo35687sc(EMMessage message) {
        String strAction = ((EMCmdMessageBody) message.getBody()).action();
        if (C8560b.f28096d.equals(strAction)) {
            if (this.f30614i && message.getChatType() == EMMessage.ChatType.GroupChat) {
                try {
                    String to2 = message.getTo();
                    int intAttribute = message.getIntAttribute(NotificationCompat.GROUP_KEY_SILENT);
                    if (to2.equals(this.f30640v)) {
                        boolean z11 = true;
                        this.f30607c0 = true;
                        if (intAttribute != 1) {
                            z11 = false;
                        }
                        m35621Le(z11);
                        return;
                    }
                    return;
                } catch (HyphenateException e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            return;
        }
        if (!C8560b.f28098e.equals(strAction)) {
            if (C8560b.f28100f.equals(strAction)) {
                String to3 = message.getTo();
                if (!this.f30614i) {
                    to3 = message.getFrom();
                }
                if (to3.equals(this.f30640v)) {
                    m35696zd();
                    return;
                }
                return;
            }
            String to4 = message.getTo();
            if (!this.f30614i) {
                to4 = message.getFrom();
            }
            if (to4.equals(this.f30640v)) {
                m35696zd();
            }
        }
    }

    @Subscribe
    public void startCall(C32553h0 event) {
        if (event.m132455a() == getContext() && !this.f30614i) {
            m35632Ue();
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: t7 */
    public void mo32495t7(EMMessage emMessage, AnswerInfoBean.AnswerItemBean bean) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "onClickAnswer...");
        if (emMessage != null && bean != null) {
            if (!TextUtils.isEmpty(bean.getUrl())) {
                C6335d.m22919d().m23008u().mo22909i(f30529B1, "open url");
                C22799v0.m91520b(getContext(), bean.getContent(), bean.getUrl());
            } else {
                this.f30641v1.m38353d(emMessage.getFrom()).observe(this, new C9151m0(emMessage, bean));
            }
        }
    }

    /* renamed from: tb */
    public void m35688tb() {
        JSONArray jSONArrayM35547kc = m35547kc();
        if (jSONArrayM35547kc != null && jSONArrayM35547kc.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86731J0(getContext(), 1));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35662gc(jSONArrayM35547kc));
            Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65318);
        }
    }

    /* renamed from: ue */
    public void m35690ue(long time) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "setLastRecentImageTime..time = " + time);
        SharedPreferences.Editor editorEdit = getActivity().getSharedPreferences("recent_picture", 0).edit();
        editorEdit.putLong("last_picture_time", time);
        editorEdit.commit();
    }

    /* renamed from: vd */
    public void m35691vd(String url, String title, int requestCode) {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "openUrl..");
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        if (!TextUtils.isEmpty(title)) {
            webViewerParams.setTitle(title);
        }
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, requestCode);
    }

    /* renamed from: yc */
    public void mo35694yc() {
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "initLiveData..");
        this.f30582L.f34652a.setVisibility(8);
        String str = this.f30640v;
        if (!this.f30614i || C10010d0.f33492a.contains(str)) {
            return;
        }
        this.f30601Z.m34129i(str, new C9175s());
    }

    /* renamed from: yd */
    public void m35695yd(String question, String robotUid) {
        String str;
        C6335d.m22919d().m23008u().mo22909i(f30529B1, "questionToCustomerService...");
        if (!TextUtils.isEmpty(question) && !TextUtils.isEmpty(robotUid)) {
            String uid = AccountManager.m97946E().m97969F().getUid();
            String puid = AccountManager.m97946E().m97969F().getPuid();
            String name = AccountManager.m97946E().m97969F().getName();
            String string = "";
            if (!this.f30614i) {
                str = "";
            } else {
                str = this.f30640v;
            }
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new AtToInfo(uid, name, puid));
                string = new JSONArray(C41243d.m166798a().m107913D(arrayList)).toString();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            ((InterfaceC41629a) C32535s.m132430b().m135168c("https://im.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168581i0(question, puid, str, name, string, robotUid, "").mo160392i(new C9159o());
            return;
        }
        C6335d.m22919d().m23008u().mo22907e(f30529B1, "question || robotUid is null");
    }

    /* renamed from: zd */
    public void m35696zd() {
        if (C26119y.m106919e0(getContext())) {
            return;
        }
        if (this.f30624n.m38498g()) {
            this.f30584N.post(new RunnableC9196x0());
        }
        this.f30587P0.m32692h1();
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: a9 */
    public void mo32725a9(C8775r3.n videoInfo) {
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: g4 */
    public void mo32487g4() {
    }

    /* renamed from: nd */
    public void mo35675nd() {
    }

    /* renamed from: pb */
    public void m35679pb() {
    }

    /* renamed from: rc */
    public void m35685rc() {
    }

    /* renamed from: re */
    public void mo35686re() {
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override // com.hyphenate.EMCallBack
    public void onProgress(int i11, String s11) {
    }
}
