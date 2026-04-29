package com.chaoxing.mobile.chat.p217ui;

import af.C0134a;
import af.C0139f;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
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
import android.os.PersistableBundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.Html;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.view.GravityCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import bw.C3030c;
import cg.C3189b;
import com.alibaba.android.arouter.launcher.C3731a;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.AbstractC6346o;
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
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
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
import com.chaoxing.mobile.chat.bean.HxMessage;
import com.chaoxing.mobile.chat.bean.MessageForwardInfo;
import com.chaoxing.mobile.chat.bean.MsgMarkInfo;
import com.chaoxing.mobile.chat.bean.MsgReadUsers;
import com.chaoxing.mobile.chat.bean.VoiceToTextCacheBean;
import com.chaoxing.mobile.chat.bean.VoiceToTextResult;
import com.chaoxing.mobile.chat.manager.C8683a;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8715f3;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8722h0;
import com.chaoxing.mobile.chat.manager.C8734j2;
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
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.util.C10006b0;
import com.chaoxing.mobile.chat.util.C10007c;
import com.chaoxing.mobile.chat.util.C10008c0;
import com.chaoxing.mobile.chat.util.C10009d;
import com.chaoxing.mobile.chat.util.C10010d0;
import com.chaoxing.mobile.chat.util.C10011e;
import com.chaoxing.mobile.chat.util.C10013f;
import com.chaoxing.mobile.chat.util.C10014f0;
import com.chaoxing.mobile.chat.util.C10019i;
import com.chaoxing.mobile.chat.util.C10021j;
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
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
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
import com.chaoxing.mobile.main.branch.C16961r;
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
import com.hyphenate.EMConnectionListener;
import com.hyphenate.EMConversationListener;
import com.hyphenate.EMMessageListener;
import com.hyphenate.chat.EMChatManager;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMFileMessageBody;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMLoginExtensionInfo;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessageBody;
import com.hyphenate.chat.EMMessagePinInfo;
import com.hyphenate.chat.EMNormalFileMessageBody;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.chat.EMVoiceMessageBody;
import com.hyphenate.chat.EmConversationCache;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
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
import p514df.C32574s;
import p514df.C32576t;
import p514df.C32577t0;
import p514df.C32580v;
import p514df.C32581v0;
import p514df.C32586y;
import p514df.C32587y0;
import p514df.C32588z;
import p540e9.C32778a;
import p584ft.C33147g;
import p624he.C33627c;
import p629hj.C33643f;
import p638hy.C33718c;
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
import tf.C40279a;
import tg.C40304w;
import tj.C40307a;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChattingActivity extends BaseActivity2 implements View.OnClickListener, InterfaceC9915k3, EMCallBack, InterfaceC9993y3, AbsListView.OnScrollListener, C8775r3.m, ChatFooterFragment.InterfaceC8843n, SensorEventListener, C8799w2.g, InterfaceC8612c {

    /* renamed from: E1 */
    public static final String f30180E1 = "ChattingActivity";

    /* renamed from: F1 */
    public static final String f30181F1 = "voiceToTextShowIfValid";

    /* renamed from: G1 */
    public static final String f30182G1 = "NO_VALID";

    /* renamed from: H1 */
    public static final String f30183H1 = "RESET";

    /* renamed from: I1 */
    public static final int f30184I1 = 65313;

    /* renamed from: J1 */
    public static final int f30185J1 = 65314;

    /* renamed from: K1 */
    public static final int f30186K1 = 65315;

    /* renamed from: L1 */
    public static final int f30187L1 = 65316;

    /* renamed from: M1 */
    public static final int f30188M1 = 65317;

    /* renamed from: N1 */
    public static final int f30189N1 = 65318;

    /* renamed from: O1 */
    public static final int f30190O1 = 65319;

    /* renamed from: P1 */
    public static final int f30191P1 = 65320;

    /* renamed from: Q1 */
    public static final int f30192Q1 = 65321;

    /* renamed from: R1 */
    public static final int f30193R1 = 65328;

    /* renamed from: S1 */
    public static final int f30194S1 = 65337;

    /* renamed from: T1 */
    public static final int f30195T1 = 65346;

    /* renamed from: U1 */
    public static final int f30196U1 = 65348;

    /* renamed from: V1 */
    public static final int f30197V1 = 65350;

    /* renamed from: W1 */
    public static final int f30198W1 = 65353;

    /* renamed from: X1 */
    public static final int f30199X1 = 65360;

    /* renamed from: Y1 */
    public static final int f30200Y1 = 65361;

    /* renamed from: Z1 */
    public static final int f30201Z1 = 65331;

    /* renamed from: a2 */
    public static final int f30202a2 = 65362;

    /* renamed from: b2 */
    public static final int f30203b2 = 65363;

    /* renamed from: c2 */
    public static final int f30204c2 = 65364;

    /* renamed from: d2 */
    public static final int f30205d2 = 65365;

    /* renamed from: e2 */
    public static final int f30206e2 = 65366;

    /* renamed from: f2 */
    public static final int f30207f2 = 65367;

    /* renamed from: g2 */
    public static final int f30208g2 = 65368;

    /* renamed from: h2 */
    public static boolean f30209h2 = false;

    /* renamed from: i2 */
    public static final int f30210i2 = 21;

    /* renamed from: j2 */
    public static final int f30211j2 = 360;

    /* renamed from: k2 */
    public static Executor f30212k2 = C10881c.m41487g();

    /* renamed from: l2 */
    public static final String f30213l2 = "sp_live_imgroup_id";

    /* renamed from: m2 */
    public static final String f30214m2 = "sp_live_anchor_id";

    /* renamed from: n2 */
    public static final String f30215n2 = "sp_live_chat_id";

    /* renamed from: o2 */
    public static final String f30216o2 = "sp_live_info";

    /* renamed from: p2 */
    public static final String f30217p2 = "sp_live_course_info";

    /* renamed from: q2 */
    public static final int f30218q2 = 65284;

    /* renamed from: r2 */
    public static final int f30219r2 = 65285;

    /* renamed from: s2 */
    public static final int f30220s2 = 16529;

    /* renamed from: t2 */
    public static PowerManager.WakeLock f30221t2;

    /* renamed from: A */
    public TextView f30222A;

    /* renamed from: B */
    public SharedPreferences f30224B;

    /* renamed from: C */
    public C9874d4 f30226C;

    /* renamed from: C0 */
    public AudioManager f30227C0;

    /* renamed from: D */
    public View f30229D;

    /* renamed from: E */
    public View f30231E;

    /* renamed from: F */
    public C10234p0 f30232F;

    /* renamed from: G */
    public C10236q0 f30233G;

    /* renamed from: I */
    public C35189c f30235I;

    /* renamed from: J */
    public C22758b f30236J;

    /* renamed from: K */
    public C8754n2 f30237K;

    /* renamed from: L */
    public List<String> f30238L;

    /* renamed from: M */
    public List<String> f30239M;

    /* renamed from: N */
    public C8768q1 f30240N;

    /* renamed from: O */
    public boolean f30241O;

    /* renamed from: P0 */
    public SensorManager f30243P0;

    /* renamed from: R */
    public int f30245R;

    /* renamed from: T */
    public C8784t2 f30247T;

    /* renamed from: U */
    public C8717g0 f30248U;

    /* renamed from: V0 */
    public Sensor f30250V0;

    /* renamed from: Y */
    public ChatRecordManager f30255Y;

    /* renamed from: Y0 */
    public boolean f30256Y0;

    /* renamed from: Z0 */
    public ViewGroup f30258Z0;

    /* renamed from: a0 */
    public C8744l2 f30259a0;

    /* renamed from: a1 */
    public TextView f30260a1;

    /* renamed from: b0 */
    public C10217h f30261b0;

    /* renamed from: b1 */
    public TextView f30262b1;

    /* renamed from: c0 */
    public EmConversationCache f30264c0;

    /* renamed from: c1 */
    public TextView f30265c1;

    /* renamed from: d */
    public TextView f30266d;

    /* renamed from: d1 */
    public ScreenCastController f30267d1;

    /* renamed from: e */
    public AutoSizeTextView f30268e;

    /* renamed from: e1 */
    public C38876c f30269e1;

    /* renamed from: f */
    public TextView f30270f;

    /* renamed from: f1 */
    public ViewGroup f30271f1;

    /* renamed from: g */
    public ChatRecordListView f30272g;

    /* renamed from: g1 */
    public ViewGroup f30273g1;

    /* renamed from: h */
    public TextView f30274h;

    /* renamed from: h1 */
    public TextView f30275h1;

    /* renamed from: i */
    public TextView f30276i;

    /* renamed from: i1 */
    public TextView f30277i1;

    /* renamed from: j1 */
    public String f30279j1;

    /* renamed from: k */
    public ViewGroup f30280k;

    /* renamed from: k1 */
    public View f30281k1;

    /* renamed from: l */
    public Button f30282l;

    /* renamed from: l1 */
    public String f30283l1;

    /* renamed from: m */
    public TextView f30284m;

    /* renamed from: m1 */
    public boolean f30285m1;

    /* renamed from: n */
    public ContactPersonInfo f30286n;

    /* renamed from: n1 */
    public boolean f30287n1;

    /* renamed from: o */
    public C0139f f30288o;

    /* renamed from: o1 */
    public boolean f30289o1;

    /* renamed from: p */
    public String f30290p;

    /* renamed from: p1 */
    public ChattingViewModel f30291p1;

    /* renamed from: q */
    public C9927n f30292q;

    /* renamed from: q1 */
    public long f30293q1;

    /* renamed from: r */
    public EMConversation f30294r;

    /* renamed from: r1 */
    public View f30295r1;

    /* renamed from: s */
    public VoiceRcdWindow f30296s;

    /* renamed from: s1 */
    public int f30297s1;

    /* renamed from: t1 */
    public boolean f30299t1;

    /* renamed from: u1 */
    public boolean f30301u1;

    /* renamed from: v */
    public C23912c f30302v;

    /* renamed from: v1 */
    public boolean f30303v1;

    /* renamed from: w */
    public Button f30304w;

    /* renamed from: x */
    public Button f30306x;

    /* renamed from: y */
    public View f30308y;

    /* renamed from: z */
    public View f30310z;

    /* renamed from: c */
    public boolean f30263c = false;

    /* renamed from: j */
    public ChatFooterFragment f30278j = new ChatFooterFragment();

    /* renamed from: t */
    public int f30298t = 0;

    /* renamed from: u */
    public int f30300u = 0;

    /* renamed from: H */
    public Handler f30234H = new Handler();

    /* renamed from: P */
    public Handler f30242P = new HandlerC9006i0();

    /* renamed from: Q */
    public Handler f30244Q = new HandlerC9069u3(this, null);

    /* renamed from: S */
    public ExecutorService f30246S = Executors.newFixedThreadPool(3);

    /* renamed from: V */
    public boolean f30249V = true;

    /* renamed from: W */
    public boolean f30251W = false;

    /* renamed from: X */
    public boolean f30253X = false;

    /* renamed from: Z */
    public List<C8559a> f30257Z = new ArrayList();

    /* renamed from: W0 */
    public long f30252W0 = System.currentTimeMillis();

    /* renamed from: X0 */
    public int f30254X0 = 0;

    /* renamed from: w1 */
    public EMConversationListener f30305w1 = new C9027m1();

    /* renamed from: x1 */
    public EMConnectionListener f30307x1 = new C9032n1();

    /* renamed from: y1 */
    public EMMessageListener f30309y1 = new C9037o1();

    /* renamed from: z1 */
    public C21592x.a f30311z1 = new C9052r1();

    /* renamed from: A1 */
    public C14123t.a f30223A1 = new C9057s1();

    /* renamed from: B1 */
    public View.OnClickListener f30225B1 = new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.f0
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChattingActivity.m35071h5(this.f33043a, view);
        }
    };

    /* renamed from: C1 */
    public boolean f30228C1 = false;

    /* renamed from: D1 */
    public BroadcastReceiver f30230D1 = new C9074w();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$a */
    public class C8965a implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f30312a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$a$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(ChattingActivity.this, message).m23623s();
            }
        }

        public C8965a(final Attachment val$attachment) {
            this.f30312a = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(ChattingActivity.this).m39680s(ChattingActivity.this, this.f30312a, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$a0 */
    public class C8966a0 implements InterfaceC40499d<String> {
        public C8966a0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String firstUnReadMsgId) {
            String str;
            if (!TextUtils.isEmpty(firstUnReadMsgId)) {
                ChattingActivity chattingActivity = ChattingActivity.this;
                if (chattingActivity.f30297s1 > 0) {
                    chattingActivity.f30222A.setVisibility(0);
                    int i11 = ChattingActivity.this.f30297s1;
                    if (i11 > 999) {
                        str = "999+条未读消息";
                    } else {
                        str = String.format("%d条未读消息", Integer.valueOf(i11));
                    }
                    ChattingActivity.this.f30222A.setText(str);
                    ChattingActivity.this.f30222A.setOnClickListener(ChattingActivity.this);
                    ChattingActivity.this.f30255Y.m32692h1();
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$a1 */
    public class C8967a1 implements Observer<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30316a;

        /* renamed from: b */
        public final /* synthetic */ AnswerInfoBean.AnswerItemBean f30317b;

        public C8967a1(final EMMessage val$emMessage, final AnswerInfoBean.AnswerItemBean val$bean) {
            this.f30316a = val$emMessage;
            this.f30317b = val$bean;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ContactPersonInfo person) {
            String content;
            if (ChattingActivity.this.f30263c) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("@");
                sb2.append(person == null ? this.f30316a.getFrom() : person.getName());
                sb2.append("：");
                content = sb2.toString() + this.f30317b.getContent();
            } else {
                content = this.f30317b.getContent();
            }
            ChattingActivity.this.m35309ub(content, null, null, this.f30317b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$a2 */
    public class C8968a2 implements C9874d4.b {
        public C8968a2() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9874d4.b
        /* renamed from: a */
        public void mo29809a(String imagePath) {
            ChattingActivity.this.m35245gb(ChattingActivity.this.m35301s8(imagePath));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$a3 */
    public class ViewOnClickListenerC8969a3 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30320a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30321b;

        public ViewOnClickListenerC8969a3(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30320a = val$emMessage;
            this.f30321b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingActivity.this.m35299ra(this.f30320a, this.f30321b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$b */
    public class C8970b implements InterfaceC40499d<File> {
        public C8970b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            ChattingActivity.this.f30308y.setVisibility(8);
            if (file == null || !file.isFile()) {
                C6518a.m23606k(ChattingActivity.this, "保存失败！").m23623s();
            } else {
                ChattingActivity.this.m35201Ua(file);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChattingActivity.this.f30308y.setVisibility(8);
            C6518a.m23606k(ChattingActivity.this, "保存失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$b0 */
    public class C8971b0 implements InterfaceC40498c<String> {
        public C8971b0() {
        }

        /* renamed from: a */
        public String m35333a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity chattingActivity = ChattingActivity.this;
            chattingActivity.f30297s1 = chattingActivity.f30294r.getUnreadMsgCount();
            ChattingActivity chattingActivity2 = ChattingActivity.this;
            if (chattingActivity2.f30297s1 >= 20) {
                String msgId = chattingActivity2.f30294r.getLastMessage().getMsgId();
                SystemClock.sleep(200L);
                ChattingActivity chattingActivity3 = ChattingActivity.this;
                String strM32644I0 = chattingActivity3.f30255Y.m32644I0(msgId, chattingActivity3.f30297s1);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return strM32644I0;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM35333a = m35333a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM35333a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$b1 */
    public class C8972b1 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f30325a;

        /* renamed from: b */
        public final /* synthetic */ HashMap f30326b;

        public C8972b1(final String val$url, final HashMap val$hashMap) {
            this.f30325a = val$url;
            this.f30326b = val$hashMap;
        }

        /* renamed from: a */
        public Void m35334a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C33627c.m135960h(this.f30325a, this.f30326b);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35334a = m35334a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35334a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$b2 */
    public class DialogInterfaceOnClickListenerC8973b2 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8973b2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChattingActivity.this.m35109ya();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$b3 */
    public class ViewOnClickListenerC8974b3 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f30328a;

        public ViewOnClickListenerC8974b3(final Attachment val$attachment) {
            this.f30328a = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C17351f.m67385u(ChattingActivity.this, this.f30328a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$c */
    public class C8975c implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30330a;

        public C8975c(final EMMessage val$emMessage) {
            this.f30330a = val$emMessage;
        }

        /* renamed from: a */
        public File m35335a() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) this.f30330a.getBody();
            if (TextUtils.isEmpty(eMImageMessageBody.getLocalUrl())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            File file = new File(eMImageMessageBody.getLocalUrl());
            if (file.isFile()) {
                File fileM35146Ia = ChattingActivity.this.m35146Ia(file);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return fileM35146Ia;
            }
            String remoteUrl = eMImageMessageBody.getRemoteUrl();
            File file2 = new File(C3030c.m4697f(remoteUrl));
            if (file2.isFile()) {
                File fileM35146Ia2 = ChattingActivity.this.m35146Ia(file2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return fileM35146Ia2;
            }
            try {
                File file3 = ComponentCallbacks2C5403c.m17354E(ChattingActivity.this.getApplicationContext()).load(remoteUrl).m17534a1(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                if (file3 != null && file3.isFile()) {
                    if (file3.renameTo(file2)) {
                        File fileM35146Ia3 = ChattingActivity.this.m35146Ia(file2);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return fileM35146Ia3;
                    }
                    File fileM35146Ia4 = ChattingActivity.this.m35146Ia(file3);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return fileM35146Ia4;
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            } catch (ExecutionException e12) {
                e12.printStackTrace();
            }
            File fileM35146Ia5 = ChattingActivity.this.m35146Ia(new File(eMImageMessageBody.thumbnailLocalPath()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM35146Ia5;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM35335a = m35335a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM35335a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$c0 */
    public class C8976c0 extends C26058b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$c0$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ChatLiveList f30333a;

            public a(final ChatLiveList val$chatLiveList) {
                this.f30333a = val$chatLiveList;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (this.f30333a.getLiveList().size() == 1) {
                    ChattingActivity.this.m35308ua(this.f30333a.getLiveList().get(0));
                } else {
                    Intent intent = new Intent(ChattingActivity.this, (Class<?>) ChatLiveListFragment.class);
                    intent.putExtra("chatLiveList", this.f30333a);
                    intent.putExtra("title", ChattingActivity.this.f30279j1);
                    C37442g.m153805c(ChattingActivity.this, intent, 65337);
                }
                ChattingActivity.this.f30232F.f34652a.setVisibility(8);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$c0$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                ChattingActivity.this.f30232F.f34652a.setVisibility(8);
                C10010d0.f33492a.add(ChattingActivity.this.f30290p);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$c0$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChattingActivity.this.f30232F.f34652a.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8976c0() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null || C26119y.m106919e0(ChattingActivity.this)) {
                return;
            }
            ChatLiveList chatLiveList = (ChatLiveList) obj;
            if (chatLiveList.getLiveList() == null || chatLiveList.getLiveList().isEmpty()) {
                return;
            }
            ChattingActivity.this.f30232F.f34652a.setVisibility(0);
            ChattingActivity.this.f30232F.f34653b.setText(String.format("有%d个直播正在进行，点击查看", Integer.valueOf(chatLiveList.getLiveList().size())));
            ChattingActivity.this.f30232F.f34652a.setOnClickListener(new a(chatLiveList));
            ChattingActivity.this.f30232F.f34654c.setOnClickListener(new b());
            ChattingActivity.this.f30234H.postDelayed(new c(), 10000L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$c1 */
    public class C8977c1 implements C8750m3.n {
        public C8977c1() {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: a */
        public void mo32713a(boolean isLimite, String msg) {
            if (!isLimite || TextUtils.isEmpty(msg)) {
                return;
            }
            C6518a.m23606k(ChattingActivity.this, msg).m23618n(17, 0, 0).m23623s();
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: c */
        public void mo32715c(boolean isLimite, int canSendCount, String msg) {
            if (!isLimite) {
                ChattingActivity.this.m35006E7();
            } else {
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                C6518a.m23606k(ChattingActivity.this, msg).m23618n(17, 0, 0).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: b */
        public void mo32714b(boolean isLimite, String msg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$c2 */
    public class DialogInterfaceOnClickListenerC8978c2 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8978c2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C6518a.m23605j(ChattingActivity.this, C8207R.string.request_permission_location_failed).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$c3 */
    public class C8979c3 implements InterfaceC40499d<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30338a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30339b;

        public C8979c3(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30338a = val$emMessage;
            this.f30339b = val$attachment;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ContactPersonInfo personInfo) {
            if (personInfo == null) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onSelectReplyPerson onComplete");
            Intent intent = new Intent();
            intent.putExtra("imUsername", personInfo.getUid());
            intent.putExtra("showUsername", personInfo.getShowName());
            intent.putExtra(C40304w.f146837q, personInfo.getPic());
            intent.putExtra("replyContent", C41243d.m166798a().m107913D(ChattingActivity.this.m35257j9(this.f30338a, this.f30339b)));
            intent.putExtra("showKeyboard", true);
            ChattingActivity.m35047Zb(ChattingActivity.this, intent);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22908e("ChattingActivity", "onSelectReplyPerson error = ", throwable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$d */
    public class C8980d implements InterfaceC40499d<File> {
        public C8980d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            ChattingActivity.this.f30308y.setVisibility(8);
            if (file == null || !file.isFile()) {
                C6518a.m23606k(ChattingActivity.this, "保存失败！").m23623s();
            } else {
                ChattingActivity.this.m35201Ua(file);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChattingActivity.this.f30308y.setVisibility(8);
            C6518a.m23606k(ChattingActivity.this, "保存失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$d0 */
    public class RunnableC8981d0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8981d0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity.this.f30251W = false;
            EMGroup group = EMClient.getInstance().groupManager().getGroup(ChattingActivity.this.f30288o.m693e());
            if (group != null) {
                ChattingActivity.this.f30288o = new C0139f(group);
                C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "silentTalk isUpdateSilentByCmd ");
                ChattingActivity.this.m35218Yb(C8717g0.m33290k1(group), 10L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$d1 */
    public class C8982d1 implements C8750m3.n {
        public C8982d1() {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: a */
        public void mo32713a(boolean isLimite, String msg) {
            if (!isLimite || TextUtils.isEmpty(msg)) {
                return;
            }
            C6518a.m23606k(ChattingActivity.this, msg).m23618n(17, 0, 0).m23623s();
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: c */
        public void mo32715c(boolean isLimite, int canSendCount, String msg) {
            if (!isLimite) {
                ChattingActivity.this.m35239ec();
            } else {
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                C6518a.m23606k(ChattingActivity.this, msg).m23618n(17, 0, 0).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: b */
        public void mo32714b(boolean isLimite, String msg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$d2 */
    public class C8983d2 implements C8750m3.n {

        /* renamed from: a */
        public final /* synthetic */ Intent f30343a;

        public C8983d2(final Intent val$data) {
            this.f30343a = val$data;
        }

        /* renamed from: d */
        public static /* synthetic */ void m35338d(C8983d2 c8983d2, AlbumResult albumResult, List list) {
            if (list == null) {
                c8983d2.getClass();
            } else {
                ChattingActivity.this.m35289pa(albumResult.isChooseOriginal(), list);
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: a */
        public void mo32713a(boolean isLimite, String msg) {
            if (!isLimite || TextUtils.isEmpty(msg)) {
                return;
            }
            C6518a.m23606k(ChattingActivity.this, msg).m23618n(17, 0, 0).m23623s();
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: c */
        public void mo32715c(boolean isLimite, int canSendCount, String msg) {
            if (isLimite) {
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                C6518a.m23606k(ChattingActivity.this, msg).m23618n(17, 0, 0).m23623s();
            } else {
                final AlbumResult albumResultM27595e = AlbumSelector.m27595e(this.f30343a);
                if (albumResultM27595e == null || albumResultM27595e.getSelectedList() == null) {
                    return;
                }
                UriFile.factory().mo22841d().mo22829b(ChattingActivity.this, albumResultM27595e.getSelectedList()).observe(ChattingActivity.this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.w0
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        ChattingActivity.C8983d2.m35338d(this.f33367a, albumResultM27595e, (List) obj);
                    }
                });
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: b */
        public void mo32714b(boolean isLimite, String msg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$d3 */
    public class C8984d3 implements InterfaceC40498c<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30345a;

        public C8984d3(final EMMessage val$emMessage) {
            this.f30345a = val$emMessage;
        }

        /* renamed from: a */
        public ContactPersonInfo m35339a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onSelectReplyPerson doInBackground");
            ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(ChattingActivity.this).m139874Q(this.f30345a.getFrom());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return contactPersonInfoM139874Q;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ContactPersonInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContactPersonInfo contactPersonInfoM35339a = m35339a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return contactPersonInfoM35339a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$e */
    public class C8985e implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30347a;

        public C8985e(final EMMessage val$emMessage) {
            this.f30347a = val$emMessage;
        }

        /* renamed from: a */
        public File m35340a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) this.f30347a.getBody();
            if (this.f30347a.direct() == EMMessage.Direct.SEND) {
                File fileM35151Ja = ChattingActivity.this.m35151Ja(new File(eMVoiceMessageBody.getLocalUrl()));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return fileM35151Ja;
            }
            if (this.f30347a.status() == EMMessage.Status.SUCCESS) {
                File file = new File(eMVoiceMessageBody.getLocalUrl());
                if (file.exists() && file.isFile()) {
                    File fileM35151Ja2 = ChattingActivity.this.m35151Ja(new File(eMVoiceMessageBody.getLocalUrl()));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return fileM35151Ja2;
                }
                System.err.println("file not exist");
            } else {
                if (this.f30347a.status() == EMMessage.Status.FAIL) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            C10209f.m38994b(this.f30347a);
            File file2 = new File(eMVoiceMessageBody.getLocalUrl());
            if (file2.exists() && file2.isFile()) {
                File fileM35151Ja3 = ChattingActivity.this.m35151Ja(new File(eMVoiceMessageBody.getLocalUrl()));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return fileM35151Ja3;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM35340a = m35340a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM35340a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$e0 */
    public class C8986e0 extends C26058b {
        public C8986e0() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (((Boolean) obj).booleanValue()) {
                EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
                eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
                eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28066C));
                eMMessageCreateSendMessage.setTo(ChattingActivity.this.f30288o.m693e());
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
                ChattingActivity.this.m35133Fa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$e1 */
    public class ViewOnClickListenerC8987e1 implements View.OnClickListener {
        public ViewOnClickListenerC8987e1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!C33147g.m134602c(v11)) {
                ChattingActivity.this.m35096ta();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$e2 */
    public class RunnableC8988e2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ChatLiveInfo2 val$chatLiveInfo;

        public RunnableC8988e2(final ChatLiveInfo2 val$chatLiveInfo) {
            this.val$chatLiveInfo = val$chatLiveInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity.this.m35308ua(this.val$chatLiveInfo);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$e3 */
    public class ViewOnClickListenerC8989e3 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f30351a;

        public ViewOnClickListenerC8989e3(final String val$text) {
            this.f30351a = val$text;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingActivity.this.m35281o8(this.f30351a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$f */
    public class C8990f implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ File f30353a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$f$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(ChattingActivity.this, message).m23623s();
            }
        }

        public C8990f(final File val$file) {
            this.f30353a = val$file;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(ChattingActivity.this).m39687z(ChattingActivity.this, Uri.fromFile(this.f30353a), chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$f0 */
    public class C8991f0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f30356a;

        public C8991f0(final EMGroup val$group) {
            this.f30356a = val$group;
        }

        /* renamed from: a */
        public Void m35341a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity.this.f30237K.m33703g(this.f30356a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35341a = m35341a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35341a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$f1 */
    public class C8992f1 implements InterfaceC0113c {
        public C8992f1() {
        }

        @Override // p010a9.InterfaceC0113c
        public void onSuccess(Object data) {
            ChattingActivity.this.m35207Vb(50L);
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "sendShake onError: " + code + " " + msg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$f2 */
    public class C8993f2 implements InterfaceC0113c<Long> {

        /* renamed from: a */
        public final /* synthetic */ List f30359a;

        /* renamed from: b */
        public final /* synthetic */ List f30360b;

        /* renamed from: c */
        public final /* synthetic */ boolean f30361c;

        /* renamed from: d */
        public final /* synthetic */ List f30362d;

        public C8993f2(final List val$imageUriList, final List val$destImageList, final boolean val$isChooseOriginal, final List val$uriFiles) {
            this.f30359a = val$imageUriList;
            this.f30360b = val$destImageList;
            this.f30361c = val$isChooseOriginal;
            this.f30362d = val$uriFiles;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            LiveData<Boolean> liveDataM164892a = C40506e.m164892a(ChattingActivity.this, this.f30359a, this.f30360b);
            ChattingActivity chattingActivity = ChattingActivity.this;
            final boolean z11 = this.f30361c;
            final List list = this.f30362d;
            liveDataM164892a.observe(chattingActivity, new Observer() { // from class: com.chaoxing.mobile.chat.ui.x0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ChattingActivity.this.f30255Y.m32684c0(z11, list, (Boolean) obj);
                }
            });
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Long data) {
            LiveData<Boolean> liveDataM164892a = C40506e.m164892a(ChattingActivity.this, this.f30359a, this.f30360b);
            ChattingActivity chattingActivity = ChattingActivity.this;
            final boolean z11 = this.f30361c;
            final List list = this.f30362d;
            liveDataM164892a.observe(chattingActivity, new Observer() { // from class: com.chaoxing.mobile.chat.ui.y0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ChattingActivity.this.f30255Y.m32684c0(z11, list, (Boolean) obj);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$f3 */
    public class ViewOnClickListenerC8994f3 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30364a;

        public ViewOnClickListenerC8994f3(final EMMessage val$emMessage) {
            this.f30364a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingActivity.this.mo32481Y7(this.f30364a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$g */
    public class C8995g implements InterfaceC40499d<Attachment> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30366a;

        public C8995g(final EMMessage val$emMessage) {
            this.f30366a = val$emMessage;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Attachment attachment) {
            if (C26119y.m106919e0(ChattingActivity.this)) {
                return;
            }
            if (attachment != null) {
                ChattingActivity.this.m35189S8(this.f30366a, attachment);
            } else {
                ChattingActivity.this.f30308y.setVisibility(8);
                C6518a.m23606k(ChattingActivity.this, "转发失败！").m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            if (C26119y.m106919e0(ChattingActivity.this)) {
                return;
            }
            ChattingActivity.this.f30308y.setVisibility(8);
            C6518a.m23606k(ChattingActivity.this, "转发失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$g0 */
    public class C8996g0 implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ int[] f30368a;

        /* renamed from: b */
        public final /* synthetic */ String f30369b;

        public C8996g0(final int[] val$errorCode, final String val$groupId) {
            this.f30368a = val$errorCode;
            this.f30369b = val$groupId;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            if (C26119y.m106919e0(ChattingActivity.this)) {
                return;
            }
            ChattingActivity.this.mo35270lc(emGroup);
            if (emGroup != null) {
                ChattingActivity.this.m35192Sb();
                return;
            }
            int i11 = this.f30368a[0];
            if (i11 == 606 || i11 == 602 || i11 == 600) {
                if (i11 == 602) {
                    C6518a.m23606k(ChattingActivity.this, "你已不在该群聊").m23623s();
                } else {
                    C6518a.m23606k(ChattingActivity.this, "群聊已解散").m23623s();
                }
                C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "deleteConversation dismissGroup GROUP_NOT_JOINED");
                EMClient.getInstance().chatManager().deleteConversation(this.f30369b, true);
                EventBus.getDefault().post(new C32564n(this.f30369b));
                C15932u c15932u = new C15932u();
                ChattingActivity chattingActivity = ChattingActivity.this;
                c15932u.m61548p(chattingActivity, chattingActivity.f30290p);
                ChattingActivity.this.finish();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "loadGroupDetail e.." + throwable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$g1 */
    public class C8997g1 implements C16753a.c {
        public C8997g1() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            ChattingActivity.this.m35166N7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$g2 */
    public class C8998g2 implements InterfaceC40499d<Long> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0113c f30372a;

        public C8998g2(final InterfaceC0113c val$callback) {
            this.f30372a = val$callback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onComplete(final Long totalFileSize) {
            if (C33960f.m137142r(ChattingActivity.this) || !C33960f.m137136l(ChattingActivity.this) || totalFileSize.longValue() <= C28841g.f108548g) {
                InterfaceC0113c interfaceC0113c = this.f30372a;
                if (interfaceC0113c != null) {
                    interfaceC0113c.onSuccess(totalFileSize);
                    return;
                }
                return;
            }
            DialogC8106g dialogC8106gM31017B = new DialogC8106g(ChattingActivity.this).m31017B(String.format(ChattingActivity.this.getString(C8207R.string.cloud_upload_consumption_flow), C10849w.m41364a(totalFileSize.longValue())));
            int i11 = C8207R.string.continuation;
            final InterfaceC0113c interfaceC0113c2 = this.f30372a;
            DialogC8106g dialogC8106gM31026K = dialogC8106gM31017B.m31026K(i11, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.z0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i12) {
                    ChattingActivity.C8998g2.m35348a(interfaceC0113c2, totalFileSize, dialogInterface, i12);
                }
            });
            int i12 = C8207R.string.cancel;
            final InterfaceC0113c interfaceC0113c3 = this.f30372a;
            dialogC8106gM31026K.m31021F(i12, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.a1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i13) {
                    ChattingActivity.C8998g2.m35349b(interfaceC0113c3, dialogInterface, i13);
                }
            }).show();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC0113c interfaceC0113c = this.f30372a;
            if (interfaceC0113c != null) {
                interfaceC0113c.onSuccess(-1L);
            }
        }

        /* renamed from: a */
        public static /* synthetic */ void m35348a(InterfaceC0113c interfaceC0113c, Long l11, DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            if (interfaceC0113c != null) {
                interfaceC0113c.onSuccess(l11);
            }
        }

        /* renamed from: b */
        public static /* synthetic */ void m35349b(InterfaceC0113c interfaceC0113c, DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            if (interfaceC0113c != null) {
                interfaceC0113c.mo575a(-1, EditorForHtmlFragment.f41743O1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$g3 */
    public class DialogInterfaceOnClickListenerC8999g3 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30374a;

        public DialogInterfaceOnClickListenerC8999g3(final EMMessage val$emMessage) {
            this.f30374a = val$emMessage;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChattingActivity.this.m35112A8(this.f30374a);
            ChattingActivity.this.f30255Y.m32692h1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$h */
    public class C9000h implements InterfaceC40498c<Attachment> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30376a;

        public C9000h(final EMMessage val$emMessage) {
            this.f30376a = val$emMessage;
        }

        /* renamed from: a */
        public Attachment m35351a() {
            File fileM35151Ja;
            String name;
            NBSRunnableInstrumentation.preRunMethod(this);
            EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) this.f30376a.getBody();
            ContactPersonInfo contactPersonInfoM139874Q = null;
            if (this.f30376a.direct() == EMMessage.Direct.SEND) {
                fileM35151Ja = ChattingActivity.this.m35151Ja(new File(eMVoiceMessageBody.getLocalUrl()));
            } else {
                boolean z11 = true;
                if (this.f30376a.status() == EMMessage.Status.SUCCESS) {
                    File file = new File(eMVoiceMessageBody.getLocalUrl());
                    if (file.exists() && file.isFile()) {
                        fileM35151Ja = ChattingActivity.this.m35151Ja(new File(eMVoiceMessageBody.getLocalUrl()));
                        z11 = false;
                    } else {
                        System.err.println("file not exist");
                        fileM35151Ja = null;
                    }
                } else {
                    if (this.f30376a.status() != EMMessage.Status.FAIL) {
                        fileM35151Ja = null;
                        z11 = false;
                    }
                    fileM35151Ja = null;
                }
                if (z11) {
                    C10209f.m38994b(this.f30376a);
                    File file2 = new File(eMVoiceMessageBody.getLocalUrl());
                    if (file2.exists() && file2.isFile()) {
                        fileM35151Ja = ChattingActivity.this.m35151Ja(new File(eMVoiceMessageBody.getLocalUrl()));
                    }
                }
            }
            if (fileM35151Ja != null) {
                try {
                    contactPersonInfoM139874Q = C35189c.m139842N(ChattingActivity.this.getApplicationContext()).m139874Q(this.f30376a.getFrom());
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                if (contactPersonInfoM139874Q != null) {
                    name = contactPersonInfoM139874Q.getName();
                } else {
                    name = "未命名";
                }
                Attachment attachmentM34234k = C8799w2.m34224r().m34234k(fileM35151Ja, eMVoiceMessageBody.getLength(), name + "的语音消息");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return attachmentM34234k;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Attachment doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Attachment attachmentM35351a = m35351a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return attachmentM35351a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$h0 */
    public class C9001h0 implements InterfaceC40498c<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String f30378a;

        /* renamed from: b */
        public final /* synthetic */ boolean f30379b;

        /* renamed from: c */
        public final /* synthetic */ int[] f30380c;

        public C9001h0(final String val$groupId, final boolean val$refreshMember, final int[] val$errorCode) {
            this.f30378a = val$groupId;
            this.f30379b = val$refreshMember;
            this.f30380c = val$errorCode;
        }

        /* renamed from: a */
        public EMGroup m35352a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMGroup eMGroupM33303p0 = C8717g0.m33303p0(this.f30378a, this.f30379b);
                C8717g0.m33259Y(eMGroupM33303p0);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return eMGroupM33303p0;
            } catch (HyphenateException e11) {
                C6335d.m22919d().m23008u().mo22908e("ChattingActivity", "loadGroupDetail error", e11);
                this.f30380c[0] = e11.getErrorCode();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM35352a = m35352a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM35352a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$h1 */
    public class RunnableC9002h1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9002h1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity chattingActivity = ChattingActivity.this;
            chattingActivity.f30226C.showAsDropDown(chattingActivity.f30272g, (int) (-C6514d.m23592a(chattingActivity, 12.0f)), (int) (-C6514d.m23592a(ChattingActivity.this, 136.0f)), GravityCompat.END);
            C6778g.m24682d().m24684b(ChattingActivity.this.f30226C);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$h2 */
    public class C9003h2 implements InterfaceC40498c<Long> {

        /* renamed from: a */
        public final /* synthetic */ List f30382a;

        public C9003h2(final List val$uriList) {
            this.f30382a = val$uriList;
        }

        /* renamed from: a */
        public Long m35353a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lValueOf = Long.valueOf(C8775r3.m33954v(ChattingActivity.this).m33961G(ChattingActivity.this, this.f30382a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Long doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lM35353a = m35353a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lM35353a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$h3 */
    public class C9004h3 implements InterfaceC40499d<Boolean> {
        public C9004h3() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean value) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "loadInitData onComplete = " + value);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22903b("ChattingActivity", "loadInitData onError,", throwable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$i */
    public class C9005i implements InterfaceC37924t {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30385a;

        public C9005i(final EMMessage val$emMessage) {
            this.f30385a = val$emMessage;
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: e0 */
        public void mo29573e0(UploadAttachment uAttachment) {
            if (C26119y.m106919e0(ChattingActivity.this)) {
                return;
            }
            ChattingActivity.this.f30308y.setVisibility(8);
            C6518a.m23606k(ChattingActivity.this, "转发失败！").m23623s();
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: n1 */
        public void mo29611n1(UploadAttachment uAttachment) {
            if (C26119y.m106919e0(ChattingActivity.this)) {
                return;
            }
            ChattingActivity.this.f30308y.setVisibility(8);
            ChattingActivity.this.m35149J8(this.f30385a, uAttachment.getAttachment());
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: t1 */
        public void mo29639t1(UploadAttachment uAttachment) {
            if (C26119y.m106919e0(ChattingActivity.this)) {
                return;
            }
            ChattingActivity.this.f30308y.setVisibility(8);
            C6518a.m23606k(ChattingActivity.this, "转发失败！").m23623s();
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$i0 */
    public class HandlerC9006i0 extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC9006i0() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity.this.f30296s.setVoiceLevel(msg.what / 2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$i1 */
    public class RunnableC9007i1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9007i1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ChattingActivity.this.f30226C.dismiss();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$i2 */
    public class C9008i2 implements C8750m3.n {

        /* renamed from: a */
        public final /* synthetic */ Uri f30387a;

        public C9008i2(final Uri val$uri) {
            this.f30387a = val$uri;
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: a */
        public void mo32713a(boolean isLimite, String msg) {
            if (!isLimite || TextUtils.isEmpty(msg)) {
                return;
            }
            C6518a.m23606k(ChattingActivity.this, msg).m23618n(17, 0, 0).m23623s();
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: c */
        public void mo32715c(boolean isLimite, int canSendCount, String msg) {
            if (!isLimite) {
                ChattingActivity.this.f30308y.setVisibility(8);
                C8775r3.m33954v(ChattingActivity.this).m33959E(ChattingActivity.this, this.f30387a, null);
            } else {
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                C6518a.m23606k(ChattingActivity.this, msg).m23618n(17, 0, 0).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: b */
        public void mo32714b(boolean isLimite, String msg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$i3 */
    public class DialogInterfaceOnClickListenerC9009i3 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30389a;

        public DialogInterfaceOnClickListenerC9009i3(final EMMessage val$emMessage) {
            this.f30389a = val$emMessage;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChattingActivity.this.m35295qc(this.f30389a);
            ChattingActivity.this.f30255Y.m32692h1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$j */
    public class C9010j implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f30391a;

        public C9010j(final String val$url) {
            this.f30391a = val$url;
        }

        /* renamed from: a */
        public Void m35355a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C33627c.m135959g(this.f30391a);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35355a = m35355a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35355a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$j0 */
    public class C9011j0 implements Observer<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ Intent f30393a;

        /* renamed from: b */
        public final /* synthetic */ String f30394b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$j0$a */
        public class a implements InterfaceC24199o {
            public a() {
            }

            @Override // com.chaoxing.study.contacts.InterfaceC24199o
            /* renamed from: b */
            public void mo33706b(ContactPersonInfo person) {
                if (person == null || !TextUtils.equals(ChattingActivity.this.f30286n.getUid(), person.getUid())) {
                    return;
                }
                ChattingActivity chattingActivity = ChattingActivity.this;
                chattingActivity.f30286n = person;
                chattingActivity.m35192Sb();
                ChattingActivity.this.mo35285oc();
            }

            @Override // com.chaoxing.study.contacts.InterfaceC24199o
            /* renamed from: a */
            public void mo33705a() {
            }
        }

        public C9011j0(final Intent val$intent, final String val$imUsername) {
            this.f30393a = val$intent;
            this.f30394b = val$imUsername;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ContactPersonInfo contactPersonInfo) {
            ChattingActivity chattingActivity = ChattingActivity.this;
            chattingActivity.f30286n = contactPersonInfo;
            if (contactPersonInfo != null) {
                chattingActivity.m35192Sb();
                return;
            }
            String stringExtra = this.f30393a.getStringExtra("showUsername");
            ChattingActivity.this.f30286n = new ContactPersonInfo();
            ChattingActivity.this.f30286n.setUid(this.f30394b);
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = this.f30394b;
            } else {
                String stringExtra2 = this.f30393a.getStringExtra(C40304w.f146837q);
                if (!TextUtils.isEmpty(stringExtra2)) {
                    ChattingActivity.this.f30286n.setPic(stringExtra2);
                }
                ChattingActivity chattingActivity2 = ChattingActivity.this;
                chattingActivity2.m35168Na(stringExtra, this.f30394b, chattingActivity2.f30286n.getPic());
            }
            ChattingActivity.this.f30286n.setName(stringExtra);
            HashSet hashSet = new HashSet();
            hashSet.add(ChattingActivity.this.f30286n.getUid());
            ChattingActivity.this.m35229ca(hashSet, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$j1 */
    public class RunnableC9012j1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9012j1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity chattingActivity = ChattingActivity.this;
            chattingActivity.f30255Y.m32634C1(chattingActivity.f30294r, false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$j2 */
    public class C9013j2 implements Observer<Bitmap> {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f30397a;

        /* renamed from: b */
        public final /* synthetic */ AttVideo f30398b;

        /* renamed from: c */
        public final /* synthetic */ List f30399c;

        public C9013j2(final CountDownLatch val$countDownLatch, final AttVideo val$attVideo, final List val$attachmenList) {
            this.f30397a = val$countDownLatch;
            this.f30398b = val$attVideo;
            this.f30399c = val$attachmenList;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Bitmap bitmap) {
            this.f30397a.countDown();
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f30398b.setVideoWidth(bitmap.getWidth());
                this.f30398b.setVideoHeight(bitmap.getHeight());
            }
            if (this.f30397a.getCount() == 0) {
                ChattingActivity.this.m35217Ya(this.f30399c);
                if (C26119y.m106919e0(ChattingActivity.this)) {
                    return;
                }
                ChattingActivity.this.f30308y.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$j3 */
    public class C9014j3 implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30401a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f30402b;

        /* renamed from: c */
        public final /* synthetic */ boolean f30403c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$j3$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChattingActivity.this.m35133Fa();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$j3$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6518a.m23606k(ChattingActivity.this, "撤回失败").m23623s();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9014j3(final EMMessage val$emMessage, final EMMessage val$cmdMsg, final boolean val$isMyGourp) {
            this.f30401a = val$emMessage;
            this.f30402b = val$cmdMsg;
            this.f30403c = val$isMyGourp;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            ChattingActivity.this.f30234H.post(new b());
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            ChattingActivity.this.m35112A8(this.f30401a);
            ChattingActivity.this.f30255Y.m32692h1();
            ChattingActivity.m35007Ea(ChattingActivity.this, this.f30402b);
            C8794v2.m34189q(ChattingActivity.this).m34199t(this.f30401a);
            if ((this.f30403c || ChattingActivity.this.m35322y7(this.f30401a)) && this.f30401a.direct() != EMMessage.Direct.SEND) {
                C10011e.m38206j(this.f30401a, ChattingActivity.this.getString(C8207R.string.withdrew_a_member_message), this.f30401a.getMsgTime() + 1);
            } else {
                ChatMessageTip chatMessageTip = new ChatMessageTip();
                chatMessageTip.setType(6);
                if (this.f30401a.getType() == EMMessage.Type.TXT) {
                    String message = ((EMTextMessageBody) this.f30401a.getBody()).getMessage();
                    if (!TextUtils.isEmpty(this.f30401a.getStringAttribute("attachment", null)) || !TextUtils.isEmpty(this.f30401a.getStringAttribute("expression_id", null))) {
                        message = null;
                    }
                    chatMessageTip.setDescription(message);
                }
                chatMessageTip.setTime(System.currentTimeMillis());
                EMMessage eMMessageM38198b = C10011e.m38198b(this.f30402b, chatMessageTip);
                eMMessageM38198b.setMsgTime(this.f30401a.getMsgTime());
                eMMessageM38198b.setLocalTime(this.f30401a.localTime());
                C8717g0.m33237I0(eMMessageM38198b);
            }
            ChattingActivity.this.f30234H.post(new a());
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$k */
    public class RunnableC9015k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ArrayList val$imSendImgs;
        final /* synthetic */ String val$imSendText;
        final /* synthetic */ String val$liveData;
        final /* synthetic */ String val$reply;
        final /* synthetic */ boolean val$showKeyboard;
        final /* synthetic */ String val$text;

        public RunnableC9015k(final String val$imSendText, final String val$reply, final String val$text, final boolean val$showKeyboard, final ArrayList val$imSendImgs, final String val$liveData) {
            this.val$imSendText = val$imSendText;
            this.val$reply = val$reply;
            this.val$text = val$text;
            this.val$showKeyboard = val$showKeyboard;
            this.val$imSendImgs = val$imSendImgs;
            this.val$liveData = val$liveData;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatMsgReply chatMsgReply = null;
            if (!TextUtils.isEmpty(this.val$imSendText)) {
                ChattingActivity.this.m35306tb(this.val$imSendText, null, null);
            } else {
                if (!TextUtils.isEmpty(this.val$reply)) {
                    chatMsgReply = (ChatMsgReply) C41243d.m166798a().m107935r(this.val$reply, ChatMsgReply.class);
                }
                ChattingActivity chattingActivity = ChattingActivity.this;
                chattingActivity.f30278j.m34541pa(this.val$text, chatMsgReply, chattingActivity.f30263c);
                if (this.val$showKeyboard) {
                    ChattingActivity.this.f30278j.m34501Fa();
                }
            }
            ArrayList arrayList = this.val$imSendImgs;
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator it = this.val$imSendImgs.iterator();
                while (it.hasNext()) {
                    ChattingActivity.this.m35245gb((String) it.next());
                }
            }
            if (!TextUtils.isEmpty(this.val$liveData)) {
                ChattingActivity.this.m35313va(this.val$liveData);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$k0 */
    public class C9016k0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f30405a;

        /* renamed from: b */
        public final /* synthetic */ String f30406b;

        /* renamed from: c */
        public final /* synthetic */ String f30407c;

        public C9016k0(final String val$name, final String val$imUsername, final String val$avatarUrl) {
            this.f30405a = val$name;
            this.f30406b = val$imUsername;
            this.f30407c = val$avatarUrl;
        }

        /* renamed from: a */
        public Void m35358a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity.this.f30235I.m139921w0(this.f30405a, this.f30406b, this.f30407c);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35358a = m35358a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35358a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$k1 */
    public class RunnableC9017k1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9017k1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "deleteConversation onError GROUP_NOT_JOINED");
            ChattingActivity chattingActivity = ChattingActivity.this;
            C8717g0.m33263a0(chattingActivity, chattingActivity.f30290p);
            C6518a.m23606k(ChattingActivity.this, "您已不在该群组").m23623s();
            C15932u c15932u = new C15932u();
            ChattingActivity chattingActivity2 = ChattingActivity.this;
            c15932u.m61548p(chattingActivity2, chattingActivity2.f30290p);
            ChattingActivity.this.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$k2 */
    public class C9018k2 extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ File f30409d;

        /* renamed from: e */
        public final /* synthetic */ MutableLiveData f30410e;

        public C9018k2(final File val$filePath, final MutableLiveData val$liveData) {
            this.f30409d = val$filePath;
            this.f30410e = val$liveData;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) throws IOException {
            if (!this.f30409d.isFile()) {
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.f30409d));
                    resource.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            EventBus.getDefault().post(new C32559k0());
            this.f30410e.postValue(resource);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            super.mo5114o(errorDrawable);
            this.f30410e.postValue(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$k3 */
    public class C9019k3 extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ String f30412a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f30413b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$k3$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C9927n c9927n = ChattingActivity.this.f30292q;
                if (c9927n == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    c9927n.notifyDataSetChanged();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public C9019k3(final String val$msgId, final EMMessage val$emMessage) {
            this.f30412a = val$msgId;
            this.f30413b = val$emMessage;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            C10026l0.m38287g().m153794f(this.f30412a);
            if (C26119y.m106919e0(ChattingActivity.this)) {
                return;
            }
            if (obj != null) {
                TData tData = (TData) obj;
                String msgId = this.f30413b.getMsgId();
                VoiceToTextCacheBean voiceToTextCacheBean = new VoiceToTextCacheBean();
                voiceToTextCacheBean.setId(msgId);
                if (tData.getResult() == 1) {
                    VoiceToTextResult voiceToTextResult = (VoiceToTextResult) tData.getData();
                    voiceToTextCacheBean.setText(voiceToTextResult.getResult());
                    voiceToTextCacheBean.setShowStatus(1);
                    this.f30413b.setAttribute("voiceToTextShowIfValid", "RESET");
                    this.f30413b.setAttribute("voiceToTextShow", voiceToTextResult.getResult());
                    if (this.f30413b.direct() == EMMessage.Direct.RECEIVE && !this.f30413b.isListened()) {
                        try {
                            EMClient.getInstance().chatManager().ackMessageRead(ChattingActivity.this.f30290p, msgId);
                            ChatRecordManager.m32622u1(ChattingActivity.this, this.f30413b);
                            this.f30413b.setListened(true);
                        } catch (HyphenateException e11) {
                            e11.printStackTrace();
                        }
                    }
                    EMClient.getInstance().chatManager().updateMessage(this.f30413b);
                } else {
                    voiceToTextCacheBean.setShowStatus(1);
                    this.f30413b.setAttribute("voiceToTextShowIfValid", "NO_VALID");
                    C6518a.m23606k(ChattingActivity.this, tData.getErrorMsg()).m23623s();
                }
                C10026l0.m38287g().mo38185a(msgId, voiceToTextCacheBean);
            }
            ChattingActivity.this.runOnUiThread(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$l */
    public class C9020l implements InterfaceC39432g<Boolean> {
        public C9020l() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean aBoolean) throws Exception {
            if (aBoolean.booleanValue()) {
                try {
                    ChattingActivity.this.f30227C0.requestAudioFocus(null, 3, 2);
                    C23912c c23912c = ChattingActivity.this.f30302v;
                    ChattingActivity chattingActivity = ChattingActivity.this;
                    c23912c.m97454k(null, chattingActivity.f30290p, chattingActivity.getApplicationContext(), 3, 1, 8000, 64);
                    return;
                } catch (Exception unused) {
                    ChattingActivity.this.f30296s.setCancelRecord(true);
                    ChattingActivity.this.m35131F8();
                    C6518a.m23606k(ChattingActivity.this, "请检查是否开启录音权限!").m23623s();
                    return;
                }
            }
            ChattingActivity chattingActivity2 = ChattingActivity.this;
            C6518a.m23606k(chattingActivity2, chattingActivity2.getResources().getString(C25727R.string.public_permission_record_audio)).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$l0 */
    public class ViewOnTouchListenerC9021l0 implements View.OnTouchListener {
        public ViewOnTouchListenerC9021l0() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0) {
                ChattingActivity.this.f30278j.m34520R9();
                C10245a.m39087b().m39088a(new SelectTextEvent("dismissAllIns"));
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$l1 */
    public class RunnableC9022l1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9022l1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ChattingActivity.this.f30261b0 != null && ChattingActivity.this.f30261b0.isShowing()) {
                ChattingActivity.this.f30261b0.dismiss();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$l2 */
    public class ViewOnClickListenerC9023l2 implements View.OnClickListener {
        public ViewOnClickListenerC9023l2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingActivity.this.m35155Ka("user");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$l3 */
    public class C9024l3 implements InterfaceC40499d<Void> {
        public C9024l3() {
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$m */
    public class RunnableC9025m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9025m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity.this.f30278j.m34533ha();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$m0 */
    public class C9026m0 implements ChatRecordListView.InterfaceC10091a {
        public C9026m0() {
        }

        @Override // com.chaoxing.mobile.chat.widget.ChatRecordListView.InterfaceC10091a
        public void onRefresh() {
            ChattingActivity.this.m35119C8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$m1 */
    public class C9027m1 implements EMConversationListener {
        public C9027m1() {
        }

        @Override // com.hyphenate.EMConversationListener
        public void onConversationRead(String from, String to2) {
            ChatRecordManager chatRecordManager;
            ChattingActivity chattingActivity = ChattingActivity.this;
            if (chattingActivity.f30263c || !TextUtils.equals(from, chattingActivity.f30290p) || (chatRecordManager = ChattingActivity.this.f30255Y) == null) {
                return;
            }
            chatRecordManager.m32692h1();
        }

        @Override // com.hyphenate.EMConversationListener
        public void onConversationUpdate() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$m2 */
    public class C9028m2 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ List f30421a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$m2$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public a(final Attachment val$attachment) {
                this.val$attachment = val$attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChattingActivity.this.m35209Wa(this.val$attachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9028m2(final List val$list) {
            this.f30421a = val$list;
        }

        /* renamed from: a */
        public Void m35362a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (Attachment attachment : this.f30421a) {
                SystemClock.sleep(180L);
                ChattingActivity.this.runOnUiThread(new a(attachment));
                SystemClock.sleep(180L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35362a = m35362a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35362a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$m3 */
    public class C9029m3 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30423a;

        public C9029m3(final EMMessage val$emMessage) {
            this.f30423a = val$emMessage;
        }

        /* renamed from: a */
        public Void m35363a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C10209f.m38994b(this.f30423a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35363a = m35363a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35363a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$n */
    public class DialogInterfaceOnClickListenerC9030n implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9030n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$n0 */
    public class C9031n0 implements InterfaceC40499d<Boolean> {
        public C9031n0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onRefresh..." + aBoolean);
            ChattingActivity.this.f30272g.m38501j();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22903b("ChattingActivity", "onRefresh...onError = ", throwable);
            ChattingActivity.this.f30272g.m38501j();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$n1 */
    public class C9032n1 implements EMConnectionListener {
        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onLogout(int i11) {
            C33718c.m136562a(this, i11);
        }

        public C9032n1() {
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onLogout(int i11, EMLoginExtensionInfo eMLoginExtensionInfo) {
            C33718c.m136563b(this, i11, eMLoginExtensionInfo);
        }

        @Override // com.hyphenate.EMConnectionListener
        public void onConnected() {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onConnected...");
            ChattingActivity.this.m35215Y8();
        }

        @Override // com.hyphenate.EMConnectionListener
        public void onDisconnected(int errorCode) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onDisconnected = " + errorCode);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onLogout(int i11, String str) {
            C33718c.m136564c(this, i11, str);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onOfflineMessageSyncFinish() {
            C33718c.m136565d(this);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onOfflineMessageSyncStart() {
            C33718c.m136566e(this);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onTokenExpired() {
            C33718c.m136567f(this);
        }

        @Override // com.hyphenate.EMConnectionListener
        public /* synthetic */ void onTokenWillExpire() {
            C33718c.m136568g(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$n2 */
    public class C9033n2 implements Observer<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ ChatCourseInfo f30428a;

        public C9033n2(final ChatCourseInfo val$chatCourseInfo) {
            this.f30428a = val$chatCourseInfo;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x008e  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(@Nullable ContactPersonInfo personInfo) {
            String str;
            ViewGroup viewGroup;
            if (personInfo != null) {
                ChattingActivity.this.f30279j1 = C8768q1.m33759m0(personInfo);
            }
            ChatCourseInfo chatCourseInfo = this.f30428a;
            if (chatCourseInfo != null) {
                String coursename = chatCourseInfo.getCoursename();
                String clazzName = this.f30428a.getClazzName();
                if (!TextUtils.isEmpty(coursename) && !TextUtils.isEmpty(clazzName)) {
                    str = ChattingActivity.this.getString(C8207R.string.message_tag_from) + " " + coursename + Constants.ACCEPT_TIME_SEPARATOR_SERVER + clazzName;
                } else if (!TextUtils.isEmpty(coursename)) {
                    str = ChattingActivity.this.getString(C8207R.string.message_tag_from) + " " + coursename;
                } else if (TextUtils.isEmpty(clazzName)) {
                    str = null;
                } else {
                    str = ChattingActivity.this.getString(C8207R.string.message_tag_from) + " " + clazzName;
                }
            }
            if (TextUtils.isEmpty(str)) {
                ChattingActivity.this.f30266d.setVisibility(8);
                ChattingActivity.this.f30268e.setVisibility(0);
                ChattingActivity.this.f30271f1.setVisibility(0);
                ChattingActivity chattingActivity = ChattingActivity.this;
                viewGroup = chattingActivity.f30271f1;
                chattingActivity.f30273g1.setVisibility(8);
                ChattingActivity chattingActivity2 = ChattingActivity.this;
                chattingActivity2.f30268e.setText(chattingActivity2.f30279j1);
            } else {
                ChattingActivity.this.f30271f1.setVisibility(8);
                ChattingActivity.this.f30273g1.setVisibility(0);
                ChattingActivity chattingActivity3 = ChattingActivity.this;
                ViewGroup viewGroup2 = chattingActivity3.f30273g1;
                chattingActivity3.f30275h1.setText(chattingActivity3.f30279j1);
                ChattingActivity.this.f30277i1.setText(str);
                viewGroup = viewGroup2;
            }
            C6784m.m24775k(viewGroup, ChattingActivity.this.f30225B1);
            if (ChattingActivity.this.f30289o1 || personInfo == null || !C8750m3.m33574y(ChattingActivity.this).m33588p(personInfo.getFid())) {
                ChattingActivity.this.f30233G.f34656a.setVisibility(8);
                return;
            }
            if (personInfo.getFid() != null && TextUtils.equals(personInfo.getFid(), "0")) {
                ChattingActivity chattingActivity4 = ChattingActivity.this;
                chattingActivity4.f30233G.m39065a(chattingActivity4.getString(C8207R.string.message_dialog_fraud_head_tips_0fid));
            }
            ChattingActivity.this.f30233G.f34656a.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$n3 */
    public class C9034n3 implements InterfaceC40499d<File> {
        public C9034n3() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            ChattingActivity.this.f30308y.setVisibility(8);
            if (file == null) {
                C6518a.m23606k(ChattingActivity.this, "图片复制失败").m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChattingActivity.this.f30308y.setVisibility(8);
            C6518a.m23606k(ChattingActivity.this, "图片复制失败").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$o */
    public class C9035o implements InterfaceC40499d<Void> {
        public C9035o() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            if (C26119y.m106919e0(ChattingActivity.this)) {
                return;
            }
            ChattingActivity.this.f30308y.setVisibility(8);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChattingActivity.this.f30308y.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$o0 */
    public class C9036o0 implements InterfaceC40498c<Boolean> {
        public C9036o0() {
        }

        /* renamed from: a */
        public Boolean m35368a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ChattingActivity.this.f30255Y.m32680a0(false)) {
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            int i11 = C10883e.f36829M;
            ChattingActivity chattingActivity = ChattingActivity.this;
            if (i11 == chattingActivity.f30245R) {
                chattingActivity.f30272g.setDisableSelection(false);
            }
            SystemClock.sleep(200L);
            ChattingActivity.this.f30255Y.m32678Z0();
            ChattingActivity.this.f30255Y.m32681a1();
            SystemClock.sleep(500L);
            Boolean bool2 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM35368a = m35368a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM35368a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$o1 */
    public class C9037o1 implements EMMessageListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$o1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChattingActivity.this.mo35285oc();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$o1$b */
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
                    ChattingActivity.this.mo35324y9((EMMessage) it.next());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9037o1() {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onCmdMessageReceived(final List<EMMessage> list) {
            ChattingActivity.this.f30234H.postDelayed(new b(list), 100L);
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
                if (eMMessage != null && eMMessage.getTo().equals(ChattingActivity.this.f30290p)) {
                    z11 = true;
                }
            }
            if (z11) {
                ChattingActivity.this.f30255Y.m32692h1();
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
                String uid = AccountManager.m97946E().m97969F().getUid();
                ChattingActivity chattingActivity = ChattingActivity.this;
                if (!chattingActivity.f30263c && chattingActivity.f30255Y != null && TextUtils.equals(eMMessage.getFrom(), uid) && TextUtils.equals(eMMessage.getTo(), uid)) {
                    ChattingActivity.this.f30255Y.m32658S(eMMessage);
                }
                if (ChattingActivity.this.m35175P9(eMMessage)) {
                    ChattingActivity.this.m35215Y8();
                    EMConversation eMConversation = ChattingActivity.this.f30294r;
                    if (eMConversation != null) {
                        eMConversation.markMessageAsRead(eMMessage.getMsgId());
                    }
                    if (eMMessage.direct() == EMMessage.Direct.RECEIVE) {
                        ChattingActivity.m35033T5(ChattingActivity.this);
                    }
                    eMMessage.setUnread(false);
                    if (EMClient.getInstance().chatManager().getMessage(eMMessage.getMsgId()) != null) {
                        EMClient.getInstance().chatManager().updateMessage(eMMessage);
                    }
                    ChattingActivity chattingActivity2 = ChattingActivity.this;
                    if (chattingActivity2.f30245R == C10883e.f36829M && chattingActivity2.f30255Y.m32656R0()) {
                        ChattingActivity.this.f30264c0.removeMessageInCache(eMMessage.getMsgId());
                    } else {
                        z11 = true;
                    }
                    if (!TextUtils.isEmpty(eMMessage.getStringAttribute("classInfo", null))) {
                        ChattingActivity.this.f30234H.post(new a());
                    }
                    if (C8717g0.m33296m1(eMMessage)) {
                        ChattingActivity.this.m35207Vb(600L);
                    }
                }
            }
            if (z11) {
                ChattingActivity.this.m35133Fa();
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
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$o2 */
    public class C9038o2 extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24199o f30434a;

        public C9038o2(final InterfaceC24199o val$loadPersonListener) {
            this.f30434a = val$loadPersonListener;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            InterfaceC24199o interfaceC24199o;
            List list = (List) obj;
            if (list == null || list.isEmpty() || (interfaceC24199o = this.f30434a) == null) {
                return;
            }
            interfaceC24199o.mo33706b((ContactPersonInfo) list.get(0));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$o3 */
    public class C9039o3 implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30436a;

        /* renamed from: b */
        public final /* synthetic */ boolean f30437b;

        public C9039o3(final EMMessage val$emMessage, final boolean val$isBatch) {
            this.f30436a = val$emMessage;
            this.f30437b = val$isBatch;
        }

        /* renamed from: a */
        public File m35369a() throws ExecutionException, InterruptedException {
            File file;
            NBSRunnableInstrumentation.preRunMethod(this);
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) this.f30436a.getBody();
            if (TextUtils.isEmpty(eMImageMessageBody.getLocalUrl())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            File file2 = new File(eMImageMessageBody.getLocalUrl());
            if (file2.isFile()) {
                ChattingActivity.this.m35115Ab(file2.getAbsolutePath(), this.f30437b);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return file2;
            }
            String remoteUrl = eMImageMessageBody.getRemoteUrl();
            File file3 = new File(C10013f.m38218b(ChattingActivity.this.f30294r, remoteUrl));
            if (file3.isFile()) {
                ChattingActivity.this.m35115Ab(file3.getAbsolutePath(), this.f30437b);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return file3;
            }
            ChattingActivity.this.f30283l1 = eMImageMessageBody.thumbnailLocalPath();
            try {
                file = ComponentCallbacks2C5403c.m17354E(ChattingActivity.this.getApplicationContext()).load(remoteUrl).m17534a1(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
            } catch (Exception e11) {
                e11.printStackTrace();
                ChattingActivity chattingActivity = ChattingActivity.this;
                chattingActivity.m35115Ab(chattingActivity.f30283l1, this.f30437b);
            }
            if (file != null && file.exists() && file.isFile()) {
                C39261d.m159727d(file, file3);
                if (file3.isFile()) {
                    ChattingActivity.this.m35115Ab(file3.getAbsolutePath(), this.f30437b);
                } else {
                    file3 = file;
                }
                if (TextUtils.equals(ChattingActivity.this.f30283l1, ChattingActivity.this.m35204V8())) {
                    ChattingActivity.this.m35115Ab(file3.getAbsolutePath(), this.f30437b);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return file3;
            }
            ChattingActivity chattingActivity2 = ChattingActivity.this;
            chattingActivity2.m35115Ab(chattingActivity2.f30283l1, this.f30437b);
            File file4 = new File(eMImageMessageBody.thumbnailLocalPath());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return file4;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM35369a = m35369a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM35369a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$p */
    public class C9040p implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30439a;

        /* renamed from: b */
        public final /* synthetic */ boolean f30440b;

        /* renamed from: c */
        public final /* synthetic */ boolean f30441c;

        public C9040p(final EMMessage val$curMessage, final boolean val$edit, final boolean val$isReplay) {
            this.f30439a = val$curMessage;
            this.f30440b = val$edit;
            this.f30441c = val$isReplay;
        }

        /* renamed from: a */
        public Void m35370a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity.this.f30255Y.m32654Q1(this.f30439a, this.f30440b, this.f30441c);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35370a = m35370a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35370a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$p0 */
    public class C9041p0 extends AnimatorListenerAdapter {
        public C9041p0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            C8717g0.m33249Q1(ChattingActivity.this.f30290p, false);
            ChattingActivity.this.f30301u1 = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$p1 */
    public class RunnableC9042p1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9042p1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity.this.f30272g.setDisableSelection(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$p2 */
    public class ViewOnClickListenerC9043p2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30444a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30445b;

        public ViewOnClickListenerC9043p2(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30444a = val$emMessage;
            this.f30445b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f30444a.getType() == EMMessage.Type.IMAGE) {
                ChattingActivity.this.m35287p8(this.f30444a);
            } else {
                Attachment attachment = this.f30445b;
                if (attachment == null) {
                    ChattingActivity.this.m35266l8(this.f30444a);
                } else {
                    C17351f.m67367c(ChattingActivity.this, attachment);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$p3 */
    public class RunnableC9044p3 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$imagePath;
        final /* synthetic */ boolean val$isBatch;

        public RunnableC9044p3(final String val$imagePath, final boolean val$isBatch) {
            this.val$imagePath = val$imagePath;
            this.val$isBatch = val$isBatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = this.val$imagePath;
            if (str == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                C17351f.m67372h(ChattingActivity.this, str, this.val$isBatch);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$q */
    public class C9045q implements Observer<C32518b<TDataList<GroupChatInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ GroupChatInfo f30447a;

        public C9045q(final GroupChatInfo val$localGroupChatInfo) {
            this.f30447a = val$localGroupChatInfo;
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
                                        ChattingActivity.this.m35177Pb();
                                        ChattingActivity.this.m35172Ob(groupChatInfo);
                                        C8744l2.m33520e(ChattingActivity.this).m33521c(groupChatInfo.getCircleId() + "");
                                        C8744l2.m33520e(ChattingActivity.this).m33527j(groupChatInfo.getCircleId() + "", groupChatInfo.getCircleName(), "6");
                                        return;
                                    }
                                }
                            } else {
                                C6335d.m22919d().m23008u().mo22907e("ChattingActivity", "msg = " + msg);
                            }
                        } else {
                            C6335d.m22919d().m23008u().mo22907e("ChattingActivity", "error  = " + tDataList.getErrorMsg());
                        }
                    }
                    ChattingActivity.this.m35152Jb(this.f30447a);
                    return;
                }
                if (response.m132373d()) {
                    C6335d.m22919d().m23008u().mo22907e("ChattingActivity", "isError = ");
                    ChattingActivity.this.m35152Jb(this.f30447a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$q0 */
    public class RunnableC9046q0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9046q0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ChattingActivity.this.m35202Ub();
            } catch (Exception unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$q1 */
    public class RunnableC9047q1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$silent;

        public RunnableC9047q1(final boolean val$silent) {
            this.val$silent = val$silent;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            boolean z12;
            ChatMsgReply chatMsgReply;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ChattingActivity.this.isFinishing()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            String uid = AccountManager.m97946E().m97969F().getUid();
            C0139f c0139f = ChattingActivity.this.f30288o;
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
            ChattingActivity.this.f30253X = z12;
            if (z12) {
                ChattingActivity.this.m35321xb();
                ChattingActivity.this.f30229D.setVisibility(0);
                ChattingActivity.this.f30278j.m34520R9();
                ChattingActivity.this.f30278j.m34521S9(true);
            } else {
                String strM35194T8 = ChattingActivity.this.m35194T8();
                String strM35199U8 = ChattingActivity.this.m35199U8();
                if (!TextUtils.isEmpty(strM35194T8) || !TextUtils.isEmpty(strM35199U8)) {
                    if (!TextUtils.isEmpty(strM35199U8)) {
                        chatMsgReply = (ChatMsgReply) C41243d.m166798a().m107935r(strM35199U8, ChatMsgReply.class);
                    } else {
                        chatMsgReply = null;
                    }
                    ChattingActivity chattingActivity = ChattingActivity.this;
                    chattingActivity.f30278j.m34541pa(strM35194T8, chatMsgReply, chattingActivity.f30263c);
                }
                ChattingActivity.this.f30278j.m34521S9(false);
                ChattingActivity.this.f30229D.setVisibility(8);
                if (this.val$silent) {
                    ChattingActivity chattingActivity2 = ChattingActivity.this;
                    chattingActivity2.f30278j.m34542qa(chattingActivity2.m35262k9());
                } else {
                    ChattingActivity.this.f30278j.m34542qa("");
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$q2 */
    public class ViewOnClickListenerC9048q2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30449a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30450b;

        public ViewOnClickListenerC9048q2(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30449a = val$emMessage;
            this.f30450b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingActivity.this.m35114Aa(this.f30449a, this.f30450b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$q3 */
    public class C9049q3 implements InterfaceC40499d<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30452a;

        public C9049q3(final EMMessage val$emMessage) {
            this.f30452a = val$emMessage;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            ChattingActivity.this.f30308y.setVisibility(8);
            if (file != null && file.exists() && file.isFile()) {
                new EMImageMessageBody(file).setSendOriginalImage(true);
                ((EMImageMessageBody) this.f30452a.getBody()).getRemoteUrl();
                ChattingActivity.this.m35158L8(file.getPath(), "");
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChattingActivity.this.f30308y.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$r */
    public class C9050r implements C40279a.h {
        public C9050r() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, ChattingActivity.this.getResources().getString(C8207R.string.pupop_window_local_file))) {
                ChattingActivity.this.m35106xa();
            } else if (C26117w.m106852d(item, ChattingActivity.this.getResources().getString(C8207R.string.pc_file))) {
                ChattingActivity.this.m35095t9();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$r0 */
    public class RunnableC9051r0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9051r0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity.this.f30272g.setOnPause(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$r1 */
    public class C9052r1 implements C21592x.a {
        public C9052r1() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            ChattingActivity.this.m35300rb(selectedResource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$r2 */
    public class ViewOnClickListenerC9053r2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30456a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30457b;

        public ViewOnClickListenerC9053r2(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30456a = val$emMessage;
            this.f30457b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingActivity.this.m35196Ta(this.f30456a, this.f30457b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$r3 */
    public class C9054r3 implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30459a;

        public C9054r3(final EMMessage val$emMessage) {
            this.f30459a = val$emMessage;
        }

        /* renamed from: a */
        public File m35373a() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) this.f30459a.getBody();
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
            File file2 = new File(C10013f.m38218b(ChattingActivity.this.f30294r, remoteUrl));
            if (file.exists() && file2.isFile()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return file2;
            }
            try {
                File file3 = ComponentCallbacks2C5403c.m17354E(ChattingActivity.this.getApplicationContext()).load(remoteUrl).m17534a1(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                if (file3 != null && file3.exists() && file3.isFile()) {
                    if (C33959e.m137120a(file3, file2)) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return file2;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return file3;
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e("ChattingActivity", "onForwardEmMessage e", e11);
            }
            File file4 = new File(eMImageMessageBody.thumbnailLocalPath());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return file4;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM35373a = m35373a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM35373a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$s */
    public class C9055s implements InterfaceC17139f {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$s$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attMeeting;

            public a(final Attachment val$attMeeting) {
                this.val$attMeeting = val$attMeeting;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26119y.m106919e0(ChattingActivity.this)) {
                    ChattingActivity.this.f30308y.setVisibility(8);
                }
                ChattingActivity.this.m35209Wa(this.val$attMeeting);
                C17143j.m66416b(ChattingActivity.this, this.val$attMeeting.getAtt_meeting().getMeetingID());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$s$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$errMsg;

            public b(final String val$errMsg) {
                this.val$errMsg = val$errMsg;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(ChattingActivity.this)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ChattingActivity.this.f30308y.setVisibility(8);
                if (!TextUtils.isEmpty(this.val$errMsg)) {
                    C6518a.m23606k(ChattingActivity.this, this.val$errMsg).m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9055s() {
        }

        @Override // com.chaoxing.mobile.meeting.InterfaceC17139f
        /* renamed from: a */
        public void mo35374a(final String errMsg) {
            ChattingActivity.this.f30234H.post(new b(errMsg));
        }

        @Override // com.chaoxing.mobile.meeting.InterfaceC17139f
        /* renamed from: b */
        public void mo35375b(final Attachment attMeeting) {
            ChattingActivity.this.f30234H.post(new a(attMeeting));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$s0 */
    public class C9056s0 implements Observer<C32518b<TData<ChatGroupPublicBean>>> {
        public C9056s0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<ChatGroupPublicBean>> apiResponse) {
            TData<ChatGroupPublicBean> tData;
            if (!ChattingActivity.this.isFinishing() && apiResponse.m132376g() && (tData = apiResponse.f125855c) != null && tData.getResult() == 1) {
                ChattingActivity.this.m35169Nb(tData.getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$s1 */
    public class C9057s1 implements C14123t.a {
        public C9057s1() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedGroup);
            selectedGroup.clear();
            ChattingActivity.this.m35238eb(arrayList);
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
                        ChattingActivity.this.m35238eb(arrayList);
                    }
                    if ((parcelable instanceof TopicFolder) && (c7677aM29013g = C7677a.m29013g()) != null && c7677aM29013g.m29023m() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i12 = 0; i12 < c7677aM29013g.m29023m(); i12++) {
                            arrayList2.add((Group) c7677aM29013g.m29017f(i12));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((TopicFolder) parcelable);
                        selectedFolder.clear();
                        ChattingActivity.this.m35145I9(arrayList3, arrayList2);
                    }
                    if (parcelable instanceof Topic) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add((Topic) parcelable);
                        selectedTopic.clear();
                        ChattingActivity.this.m35150J9(arrayList4);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$s2 */
    public class ViewOnClickListenerC9058s2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f30464a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f30465b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f30466c;

        public ViewOnClickListenerC9058s2(final boolean val$finalIsTextMixings, final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30464a = val$finalIsTextMixings;
            this.f30465b = val$emMessage;
            this.f30466c = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f30464a) {
                ChattingActivity.this.m35174P8(this.f30465b);
            } else {
                ChattingActivity.this.m35273ma(this.f30465b, this.f30466c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$s3 */
    public class C9059s3 implements InterfaceC40498c<Boolean> {
        public C9059s3() {
        }

        /* renamed from: a */
        public Boolean m35377a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zM35220Z9 = ChattingActivity.this.m35220Z9();
            ChattingActivity.this.m35197Tb("initListData...doInBackground = " + zM35220Z9);
            if (zM35220Z9) {
                ChattingActivity.this.f30255Y.m32693i1();
            }
            ChattingActivity chattingActivity = ChattingActivity.this;
            chattingActivity.f30240N.m33850T1(chattingActivity.f30294r);
            EventBus.getDefault().post(new C32561l0());
            EventBus.getDefault().post(new C32586y(ChattingActivity.this.f30290p));
            Boolean boolValueOf = Boolean.valueOf(zM35220Z9);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM35377a = m35377a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM35377a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$t */
    public class C9060t implements Observer<List<Object>> {
        public C9060t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((CloudDiskFile1) obj);
                        ChattingActivity.this.m35221Za(arrayList);
                    } else if (obj instanceof Resource) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add((Resource) obj);
                        ChattingActivity.this.m35300rb(arrayList2);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$t0 */
    public class DialogInterfaceOnClickListenerC9061t0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9061t0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChattingActivity.this.startActivity(new Intent(ChattingActivity.this, (Class<?>) AntiFraudTipsActivity.class));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$t1 */
    public class C9062t1 implements InterfaceC0113c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f30471a;

        /* renamed from: b */
        public final /* synthetic */ boolean f30472b;

        public C9062t1(final boolean val$isMyAttent, final boolean val$isAttentMe) {
            this.f30471a = val$isMyAttent;
            this.f30472b = val$isAttentMe;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "startVoiceCall..onFailed = " + msg);
            ChattingActivity.this.m35126Da(this.f30471a, this.f30472b);
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean data) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "startVoiceCall..onSuccess = " + data);
            if (!data.booleanValue()) {
                ChattingActivity.this.m35126Da(this.f30471a, this.f30472b);
            } else {
                ChattingActivity chattingActivity = ChattingActivity.this;
                C10007c.m38182a(chattingActivity, chattingActivity.f30290p, chattingActivity.f30286n);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$t2 */
    public class ViewOnClickListenerC9063t2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30474a;

        public ViewOnClickListenerC9063t2(final EMMessage val$emMessage) {
            this.f30474a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingActivity.this.m35156Kb(this.f30474a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$t3 */
    public class C9064t3 implements InterfaceC0113c<EMMessage> {

        /* renamed from: a */
        public String f30476a;

        /* renamed from: b */
        public String f30477b;

        /* renamed from: c */
        public String f30478c;

        /* renamed from: d */
        public AnswerInfoBean.AnswerItemBean f30479d;

        /* renamed from: e */
        public String f30480e = "";

        public C9064t3(String content, String robotPuid, String robotUid, AnswerInfoBean.AnswerItemBean bean) {
            this.f30477b = robotPuid;
            this.f30478c = robotUid;
            this.f30476a = content;
            this.f30479d = bean;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "MySmartCallBack onFailed msg = " + msg);
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(EMMessage data) {
            String string;
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "MySmartCallBack onSuccess data = " + data);
            try {
                JSONObject jSONObject = new JSONObject();
                AnswerInfoBean.AnswerItemBean answerItemBean = this.f30479d;
                if (answerItemBean != null) {
                    jSONObject.put("content", answerItemBean.getContent());
                    jSONObject.put("id", this.f30479d.getId());
                    if (this.f30479d.getRobot() == null) {
                        string = "";
                    } else {
                        string = this.f30479d.getRobot().toString();
                    }
                    jSONObject.put("robot", string);
                } else {
                    jSONObject.put("content", this.f30476a);
                }
                this.f30480e = jSONObject.toString();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            ChattingActivity.this.m35160La(data, this.f30477b, this.f30478c, this.f30476a, this.f30480e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$u */
    public class C9065u implements InterfaceC39432g<Boolean> {
        public C9065u() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean aBoolean) throws Exception {
            if (aBoolean.booleanValue()) {
                ChattingActivity.this.f30278j.m34503Ha();
            } else {
                ChattingActivity chattingActivity = ChattingActivity.this;
                C6518a.m23606k(chattingActivity, chattingActivity.getResources().getString(C25727R.string.public_permission_record_audio)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$u0 */
    public class C9066u0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f30483a;

        public C9066u0(final String val$msgId) {
            this.f30483a = val$msgId;
        }

        /* renamed from: a */
        public Void m35382a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(this.f30483a)) {
                ChattingActivity.this.f30255Y.m32657R1();
            } else {
                ChattingActivity.this.f30255Y.m32659S1(this.f30483a);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35382a = m35382a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35382a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$u1 */
    public class C9067u1 implements InterfaceC0113c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ int f30485a;

        /* renamed from: b */
        public final /* synthetic */ int f30486b;

        /* renamed from: c */
        public final /* synthetic */ boolean f30487c;

        /* renamed from: d */
        public final /* synthetic */ boolean f30488d;

        public C9067u1(final int val$tipMsg, final int val$btnMsg, final boolean val$isMyAttent, final boolean val$isAttentMe) {
            this.f30485a = val$tipMsg;
            this.f30486b = val$btnMsg;
            this.f30487c = val$isMyAttent;
            this.f30488d = val$isAttentMe;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().m23008u().mo22907e("ChattingActivity", "code = " + code + "; msg = " + msg);
            ChattingActivity.this.m35138Gb(this.f30485a, this.f30486b, this.f30487c, this.f30488d);
            C6784m.m24779o(ChattingActivity.this.f30308y, false);
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean data) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "postCallToAttentionState..onSuccess = " + data);
            if (!data.booleanValue()) {
                ChattingActivity.this.m35138Gb(this.f30485a, this.f30486b, this.f30487c, false);
            } else {
                ChattingActivity chattingActivity = ChattingActivity.this;
                C10007c.m38182a(chattingActivity, chattingActivity.f30290p, chattingActivity.f30286n);
            }
            C6784m.m24779o(ChattingActivity.this.f30308y, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$u2 */
    public class ViewOnClickListenerC9068u2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30490a;

        public ViewOnClickListenerC9068u2(final EMMessage val$emMessage) {
            this.f30490a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            boolean zMo35180Q9 = ChattingActivity.this.mo35180Q9();
            if (!ChattingActivity.this.f30263c || this.f30490a.direct() == EMMessage.Direct.SEND) {
                ChattingActivity.this.m35295qc(this.f30490a);
                ChattingActivity.this.f30255Y.m32692h1();
            } else if (zMo35180Q9 || ChattingActivity.this.m35322y7(this.f30490a)) {
                ChattingActivity.this.m35210Wb(this.f30490a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$u3 */
    public class HandlerC9069u3 extends Handler {
        public static final int HANDLER_DISTANCE_END_RECORD = 10;
        public static final int HANDLER_END_RECORD = 9;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private HandlerC9069u3() {
        }

        public /* synthetic */ HandlerC9069u3(ChattingActivity chattingActivity, HandlerC9006i0 handlerC9006i0) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws IllegalStateException, Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 == 9) {
                if (ChattingActivity.this.f30278j.m34532fa()) {
                    ChattingActivity.this.m35131F8();
                }
            } else if (i11 == 10) {
                ChattingActivity.this.f30296s.m38933a(msg.arg1);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$v */
    public class RunnableC9070v implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$attachmentList;

        public RunnableC9070v(final List val$attachmentList) {
            this.val$attachmentList = val$attachmentList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ContactPersonInfo contactPersonInfo;
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = this.val$attachmentList.iterator();
            while (it.hasNext()) {
                ChattingActivity.this.m35209Wa((Attachment) it.next());
            }
            ConversationInfo conversationInfoM33880h0 = (ConversationInfo) ChattingActivity.this.getIntent().getParcelableExtra("conversationInfo");
            if (conversationInfoM33880h0 == null) {
                ChattingActivity chattingActivity = ChattingActivity.this;
                boolean z11 = chattingActivity.f30263c;
                if (z11 && chattingActivity.f30288o != null) {
                    conversationInfoM33880h0 = new ConversationInfo();
                    ChattingActivity chattingActivity2 = ChattingActivity.this;
                    conversationInfoM33880h0.setListPic(chattingActivity2.f30240N.m33813I0(chattingActivity2.f30288o, new ArrayList()));
                    ChattingActivity chattingActivity3 = ChattingActivity.this;
                    conversationInfoM33880h0.setTitle(chattingActivity3.f30240N.m33799E0(chattingActivity3.f30288o));
                    conversationInfoM33880h0.setId(ChattingActivity.this.f30290p);
                    conversationInfoM33880h0.setType(2);
                } else if (!z11 && (contactPersonInfo = chattingActivity.f30286n) != null) {
                    conversationInfoM33880h0 = chattingActivity.f30240N.m33880h0(contactPersonInfo);
                }
            }
            if (conversationInfoM33880h0 != null) {
                new C15932u().m61537e(ChattingActivity.this, conversationInfoM33880h0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$v0 */
    public class C9071v0 implements ViewOnClickListenerC10202c.a {
        public C9071v0() {
        }

        @Override // com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10202c.a
        /* renamed from: a */
        public void mo35384a() {
            ChattingActivity.this.m35244ga(false);
        }

        @Override // com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10202c.a
        /* renamed from: b */
        public void mo35385b() {
            ChattingActivity.this.m35244ga(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$v1 */
    public class C9072v1 implements Observer<C32518b<ResponseResult<UserUnit>>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0113c f30493a;

        public C9072v1(final InterfaceC0113c val$callback) {
            this.f30493a = val$callback;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult<UserUnit>> apiResponse) {
            UserUnit data;
            if (apiResponse.m132376g()) {
                boolean zM35246gc = false;
                C6784m.m24779o(ChattingActivity.this.f30308y, false);
                ResponseResult<UserUnit> responseResult = apiResponse.f125855c;
                if (responseResult != null && responseResult.getResult() == 1 && (data = responseResult.getData()) != null && data.getFidList() != null) {
                    zM35246gc = ChattingActivity.this.m35246gc(data.getFidList());
                }
                this.f30493a.onSuccess(Boolean.valueOf(zM35246gc));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$v2 */
    public class ViewOnClickListenerC9073v2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30495a;

        public ViewOnClickListenerC9073v2(final EMMessage val$emMessage) {
            this.f30495a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingActivity.this.mo32481Y7(this.f30495a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$w */
    public class C9074w extends BroadcastReceiver {
        public C9074w() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                ChattingActivity.this.m35315w9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$w0 */
    public class C9075w0 implements C8799w2.f {
        public C9075w0() {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8799w2.f
        /* renamed from: a */
        public void mo34252a(List<Attachment> list) {
            if (C26119y.m106919e0(ChattingActivity.this)) {
                return;
            }
            ChattingActivity.this.f30308y.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.chat.manager.C8799w2.f
        /* renamed from: b */
        public void mo34253b(String errorMsg) {
            if (C26119y.m106919e0(ChattingActivity.this)) {
                return;
            }
            ChattingActivity.this.f30308y.setVisibility(8);
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "操作失败";
            }
            C6518a.m23606k(ChattingActivity.this, errorMsg).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$w1 */
    public class DialogInterfaceOnClickListenerC9076w1 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f30499a;

        public DialogInterfaceOnClickListenerC9076w1(final boolean val$isAttentMe) {
            this.f30499a = val$isAttentMe;
        }

        /* renamed from: a */
        public final void m35387a() {
            if (this.f30499a) {
                return;
            }
            ChattingActivity.this.m35226bb();
            ChattingActivity chattingActivity = ChattingActivity.this;
            chattingActivity.m35280o7(chattingActivity.f30286n.getUid(), ChattingActivity.this.f30286n.getPuid(), true, 65285);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            m35387a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$w2 */
    public class ViewOnClickListenerC9077w2 implements View.OnClickListener {
        public ViewOnClickListenerC9077w2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingActivity.this.f30233G.f34656a.setVisibility(8);
            ChattingActivity.this.f30289o1 = true;
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$x */
    public class C9078x implements Observer<TData<File>> {
        public C9078x() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<File> fileTData) {
            if (fileTData.getResult() == -5) {
                ChattingActivity.this.f30308y.setVisibility(0);
                return;
            }
            ChattingActivity.this.f30308y.setVisibility(8);
            File data = fileTData.getData();
            if (data != null && data.isFile()) {
                ChattingActivity.this.m35242fb(data, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$x0 */
    public class DialogInterfaceOnClickListenerC9079x0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9079x0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChattingActivity.this.m35241fa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$x1 */
    public class DialogInterfaceOnClickListenerC9080x1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9080x1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$x2 */
    public class ViewOnClickListenerC9081x2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30505a;

        public ViewOnClickListenerC9081x2(final EMMessage val$emMessage) {
            this.f30505a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingActivity.this.mo32496u8(this.f30505a, true, false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$y */
    public class C9082y implements Observer<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ Bundle f30507a;

        /* renamed from: b */
        public final /* synthetic */ String f30508b;

        /* renamed from: c */
        public final /* synthetic */ Intent f30509c;

        public C9082y(final Bundle val$args, final String val$type, final Intent val$intent) {
            this.f30507a = val$args;
            this.f30508b = val$type;
            this.f30509c = val$intent;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ContactPersonInfo contactPersonInfo) {
            if (contactPersonInfo != null) {
                this.f30507a.putLong("sourceId", Long.valueOf(contactPersonInfo.getPuid()).longValue());
            }
            ChattingActivity.this.m35231cc(this.f30508b, this.f30507a, this.f30509c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$y0 */
    public class C9083y0 implements InterfaceC40499d<InterfaceC0113c> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30511a;

        /* renamed from: b */
        public final /* synthetic */ ChatMsgReply f30512b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC24110v f30513c;

        public C9083y0(final EMMessage val$message, final ChatMsgReply val$chatMsgReply, final InterfaceC24110v val$operable) {
            this.f30511a = val$message;
            this.f30512b = val$chatMsgReply;
            this.f30513c = val$operable;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(InterfaceC0113c callback) {
            InterfaceC24110v interfaceC24110v;
            ChattingActivity.this.m35134Fb(this.f30511a, this.f30512b);
            ChattingActivity.this.m35320x9();
            if (!ChattingActivity.this.m35255ib(this.f30511a, callback) || (interfaceC24110v = this.f30513c) == null) {
                return;
            }
            interfaceC24110v.mo30046a();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$y1 */
    public class DialogInterfaceOnClickListenerC9084y1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9084y1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C22672a.m90860e(ChattingActivity.this, 10500);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$y2 */
    public class ViewOnClickListenerC9085y2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30516a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30517b;

        public ViewOnClickListenerC9085y2(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30516a = val$emMessage;
            this.f30517b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingActivity.this.m35283oa(this.f30516a, this.f30517b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$z0 */
    public class C9087z0 implements InterfaceC40498c<InterfaceC0113c> {

        /* renamed from: a */
        public final /* synthetic */ String f30521a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f30522b;

        /* renamed from: c */
        public final /* synthetic */ AnswerInfoBean.AnswerItemBean f30523c;

        public C9087z0(final String val$contentStr, final EMMessage val$message, final AnswerInfoBean.AnswerItemBean val$bean) {
            this.f30521a = val$contentStr;
            this.f30522b = val$message;
            this.f30523c = val$bean;
        }

        /* renamed from: a */
        public InterfaceC0113c m35391a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChattingActivity chattingActivity = ChattingActivity.this;
            C9064t3 c9064t3 = null;
            if (chattingActivity.f30263c) {
                List<AtToInfo> listM33699c = chattingActivity.f30237K.m33699c(this.f30521a);
                C6335d.m22919d().m23008u().mo22905d("ChattingActivity", "sendText contentStr = " + this.f30521a);
                if (listM33699c != null && !listM33699c.isEmpty()) {
                    try {
                        this.f30522b.setAttribute("atToInfo", new JSONArray(C41243d.m166798a().m107913D(listM33699c)));
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    ChattingActivity chattingActivity2 = ChattingActivity.this;
                    ContactPersonInfo contactPersonInfoM35228c9 = chattingActivity2.m35228c9(chattingActivity2.f30288o, listM33699c);
                    if (contactPersonInfoM35228c9 != null) {
                        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "sendText currentCustomerServiceID = " + contactPersonInfoM35228c9.getPuid());
                        ChattingActivity chattingActivity3 = ChattingActivity.this;
                        c9064t3 = chattingActivity3.new C9064t3(chattingActivity3.f30237K.f29073g, contactPersonInfoM35228c9.getPuid(), contactPersonInfoM35228c9.getUid(), this.f30523c);
                    } else {
                        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "sendText no currentCustomerServiceID");
                    }
                } else {
                    C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "sendText atToInfo list null");
                }
            } else {
                ContactPersonInfo contactPersonInfo = chattingActivity.f30286n;
                if (contactPersonInfo != null && contactPersonInfo.isSmartService()) {
                    ChattingActivity chattingActivity4 = ChattingActivity.this;
                    c9064t3 = chattingActivity4.new C9064t3(this.f30521a, chattingActivity4.f30286n.getPuid(), ChattingActivity.this.f30286n.getUid(), this.f30523c);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c9064t3;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ InterfaceC0113c doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC0113c interfaceC0113cM35391a = m35391a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC0113cM35391a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$z1 */
    public class DialogInterfaceOnClickListenerC9088z1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9088z1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (!C22672a.m90858c(ChattingActivity.this)) {
                C6518a.m23606k(ChattingActivity.this, "开启位置信息服务失败").m23623s();
            } else {
                C6518a.m23606k(ChattingActivity.this, "未开启高精度位置信息服务").m23623s();
                ChattingActivity.this.m35173P7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$z2 */
    public class ViewOnClickListenerC9089z2 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30526a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30527b;

        public ViewOnClickListenerC9089z2(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30526a = val$emMessage;
            this.f30527b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChattingActivity.this.m35293qa(this.f30526a, this.f30527b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: N9 */
    public static boolean m35024N9(C0139f emGroup) {
        if (emGroup != null && !"".equals(emGroup.m694f())) {
            if (!emGroup.m694f().endsWith("_" + emGroup.m693e())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: F7 */
    public final boolean m35130F7() {
        return C16758f.m64957a(this, false);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: I6 */
    public boolean mo32473I6(final EMMessage message, boolean original) {
        return mo35259jb(message, null, original);
    }

    /* renamed from: T7 */
    public void m35193T7() {
        C18599q.m73234w(this, null, 8, null, null, false, false, false, false, false, null, true, 65361);
    }

    /* renamed from: U9 */
    public final void m35200U9() {
        m35205V9(null);
    }

    /* renamed from: Ub */
    public final synchronized void m35202Ub() {
        if (!C16961r.f60299d) {
            C8717g0.m33249Q1(this.f30290p, false);
            return;
        }
        if (!this.f30301u1 && this.f30295r1 != null && !isFinishing()) {
            this.f30301u1 = true;
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f30295r1, "translationX", 0.0f, -80.0f, 0.0f, 0.0f, -80.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(800L);
            animatorSet.playTogether(objectAnimatorOfFloat);
            animatorSet.addListener(new C9041p0());
            animatorSet.start();
        }
    }

    /* renamed from: hb */
    public boolean m35250hb(final EMMessage message) {
        return mo32473I6(message, false);
    }

    /* renamed from: ib */
    public boolean m35255ib(final EMMessage message, InterfaceC0113c callBack) {
        return m35264kb(message, null, false, callBack);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: j8 */
    public void mo32488j8(String userId) {
        Intent intentM101055b = C24702w.m101055b(this, null, userId);
        if (!this.f30263c) {
            intentM101055b.putExtra(C10883e.f36843a, C10883e.f36859i);
        }
        if (this.f30263c && this.f30288o != null) {
            intentM101055b.putExtra("extroInfo", m35062e9());
        }
        startActivityForResult(intentM101055b, 65368);
    }

    /* renamed from: jb */
    public boolean mo35259jb(EMMessage message, Attachment attachment, boolean original) {
        return m35264kb(message, attachment, original, null);
    }

    /* renamed from: l8 */
    public final void m35266l8(EMMessage emMessage) {
        m35271m8(emMessage, false);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        Attachment attachment;
        ArrayList parcelableArrayListExtra;
        Parcelable[] parcelableArrayExtra;
        Note note;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        JCameraResult jCameraResult;
        Uri videoUri;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65313) {
            m35122Cb(System.currentTimeMillis());
            if (resultCode != -1 || data == null || (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) == null) {
                return;
            }
            int optMode = jCameraResult.getOptMode();
            if (optMode != 1) {
                if (optMode != 2 || (videoUri = jCameraResult.getVideoUri()) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(videoUri);
                UriFile.factory().mo22841d().mo22829b(this, arrayList).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.t0
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        ChattingActivity.m35048a5(this.f33325a, (List) obj);
                    }
                });
                return;
            }
            List<Uri> imageUris = jCameraResult.getImageUris();
            if (imageUris == null || imageUris.isEmpty()) {
                return;
            }
            Iterator<Uri> it = imageUris.iterator();
            while (it.hasNext()) {
                m35245gb(m35301s8(it.next().getSchemeSpecificPart()));
            }
            String ocrResult = jCameraResult.getOcrResult();
            if (!TextUtils.isEmpty(ocrResult)) {
                ocrResult = ((Object) Html.fromHtml(ocrResult)) + "";
            }
            if (TextUtils.isEmpty(ocrResult)) {
                return;
            }
            m35306tb(ocrResult, null, null);
            return;
        }
        if (requestCode == 65316) {
            if (resultCode != 1 && resultCode == 2) {
                setResult(2);
                finish();
                return;
            }
            return;
        }
        if (requestCode == 65314) {
            if (resultCode != -1 || data == null) {
                return;
            }
            C8750m3.m33574y(this).m33586n(this.f30290p, new C8983d2(data));
            return;
        }
        if (requestCode == 65317) {
            if (resultCode != -1 || data == null) {
                return;
            }
            String stringExtra2 = data.getStringExtra("_note_data_holder_id");
            ArrayList arrayList2 = new ArrayList();
            if (!C26117w.m106867s(stringExtra2) && (dataHolderM31229e = DataHolder.m31229e(stringExtra2, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                arrayList2.addAll(selectNoteData);
            }
            if (arrayList2.size() > 10) {
                C6518a.m23606k(this, "选择笔记数最多为10").m23623s();
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            if (!arrayList2.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Parcelable parcelable = (Parcelable) it2.next();
                    if (parcelable instanceof NoteBook) {
                        List<Attachment> listM54310f = C14130c.m54310f(this, (NoteBook) parcelable);
                        if (listM54310f != null && !listM54310f.isEmpty()) {
                            arrayList3.addAll(listM54310f);
                        }
                    } else if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                        Attachment attachmentM51837a = C13449m.m51837a(this, (Note) parcelable, AccountManager.m97946E().m97969F());
                        if (attachmentM51837a != null) {
                            arrayList3.add(attachmentM51837a);
                        }
                    }
                }
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            m35217Ya(arrayList3);
            return;
        }
        if (requestCode == 65363) {
            if (resultCode != -1 || data == null || (note = (Note) data.getParcelableExtra("note")) == null) {
                return;
            }
            m35274mb(note);
            return;
        }
        if (requestCode == 65318 || requestCode == 65320 || requestCode == 65321 || requestCode == 65328 || requestCode == 65360 || requestCode == 65362) {
            if (resultCode != -1 || data == null) {
                return;
            }
            m35217Ya(data.getParcelableArrayListExtra("attachmentList"));
            return;
        }
        if (requestCode == 65337) {
            if (resultCode != -1 || data == null) {
                return;
            }
            this.f30234H.postDelayed(new RunnableC8988e2((ChatLiveInfo2) data.getParcelableExtra("chatLiveInfo")), 100L);
            return;
        }
        if (requestCode == 65346) {
            if (resultCode != -1 || data == null) {
                return;
            }
            m35209Wa((Attachment) data.getParcelableExtra("attachment"));
            return;
        }
        if (requestCode == 65350 && data != null) {
            if (resultCode == -1) {
                ArrayList<ConversationInfo> parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedItems");
                if ((parcelableArrayListExtra2 != null ? parcelableArrayListExtra2.size() : 0) > 10) {
                    C6518a.m23606k(this, "选择群聊数最多为10").m23623s();
                    return;
                } else {
                    if (parcelableArrayListExtra2 != null) {
                        m35223ab(parcelableArrayListExtra2);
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
            m35291pc(data.getData());
            return;
        }
        if (requestCode == 65332) {
            if (resultCode != -1 || data == null) {
                return;
            }
            m35291pc(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
            return;
        }
        if (requestCode == 65353) {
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
            startActivityForResult(C10363n.m39540a(this, arrayList4, uploadParams), 65367);
            return;
        }
        if (requestCode == 65367) {
            if (resultCode != -1 || data == null || (parcelableArrayListExtra = data.getParcelableArrayListExtra("data")) == null || parcelableArrayListExtra.isEmpty()) {
                return;
            }
            m35217Ya(C10355f0.m39484i(parcelableArrayListExtra));
            return;
        }
        if (requestCode == 65361) {
            if (resultCode != -1 || data == null || (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) == null) {
                return;
            }
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(attachment);
            m35217Ya(arrayList5);
            return;
        }
        if (requestCode == 65364) {
            if (resultCode == -1) {
                m35265kc(false);
                return;
            }
            return;
        }
        if (requestCode == 65284) {
            if (resultCode == -1) {
                this.f30285m1 = true;
                C10007c.m38182a(this, this.f30290p, this.f30286n);
                return;
            }
            return;
        }
        if (requestCode == 10500) {
            if (C22672a.m90856a(this)) {
                m35173P7();
                return;
            } else if (!C22672a.m90858c(this)) {
                C6518a.m23606k(this, "开启位置信息服务失败").m23623s();
                return;
            } else {
                C6518a.m23606k(this, "未开启高精度位置信息服务").m23623s();
                m35173P7();
                return;
            }
        }
        if (requestCode == 16529) {
            m35235dc();
            return;
        }
        if (requestCode == 10501) {
            if (C22672a.m90859d(this)) {
                m35173P7();
                return;
            } else {
                C6518a.m23605j(this, C8207R.string.public_permission_get_location_failed).m23623s();
                return;
            }
        }
        if (requestCode == 65366) {
            if (resultCode != -1 || data == null || (stringExtra = data.getStringExtra("filePath")) == null) {
                return;
            }
            m35242fb(new File(stringExtra), true);
            return;
        }
        if (requestCode != 65368 || data == null) {
            return;
        }
        String stringExtra3 = data.getStringExtra("name");
        if (this.f30263c || TextUtils.isEmpty(stringExtra3) || TextUtils.equals(stringExtra3, this.f30279j1)) {
            return;
        }
        try {
            this.f30235I.m139871N0(Integer.parseInt(this.f30286n.getPuid()), stringExtra3);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e("ChattingActivity", "REQUEST_OPEN_PERSON_INFO ex" + e11);
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
    }

    /* renamed from: p8 */
    public final void m35287p8(EMMessage emMessage) {
        m35297r8(emMessage, false);
    }

    /* renamed from: tb */
    public void m35306tb(CharSequence content, ChatMsgReply chatMsgReply, InterfaceC24110v operable) {
        m35309ub(content, chatMsgReply, operable, null);
    }

    /* renamed from: va */
    public void m35313va(String data) {
        m35316wa(data, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChattingActivity$z */
    public static /* synthetic */ class C9086z {

        /* renamed from: a */
        public static final /* synthetic */ int[] f30519a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f30520b;

        static {
            int[] iArr = new int[PopupItemButton.values().length];
            f30520b = iArr;
            try {
                iArr[PopupItemButton.BUTTON_COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30520b[PopupItemButton.BUTTON_TODO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30520b[PopupItemButton.BUTTON_SAVE_TO_CLOUD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30520b[PopupItemButton.BUTTON_FORWARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30520b[PopupItemButton.BUTTON_DELETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30520b[PopupItemButton.BUTTON_WITHDRAW.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f30520b[PopupItemButton.BUTTON_TO_TEXT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f30520b[PopupItemButton.BUTTON_EDIT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f30520b[PopupItemButton.BUTTON_MULTI_SELECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f30520b[PopupItemButton.BUTTON_REPLY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f30520b[PopupItemButton.BUTTON_REPLY_PERSON.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f30520b[PopupItemButton.BUTTON_REPORT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr2 = new int[EMMessage.Type.values().length];
            f30519a = iArr2;
            try {
                iArr2[EMMessage.Type.TXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f30519a[EMMessage.Type.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f30519a[EMMessage.Type.VOICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f30519a[EMMessage.Type.CMD.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E7 */
    public void m35006E7() {
        C16753a.m64942c(this, new C8997g1());
    }

    /* renamed from: Ea */
    public static void m35007Ea(final Context context, EMMessage emMessage) {
        HashMap map = new HashMap();
        int i11 = C9086z.f30519a[emMessage.getType().ordinal()];
        int i12 = 2;
        if (i11 == 1) {
            EMTextMessageBody eMTextMessageBody = (EMTextMessageBody) emMessage.getBody();
            if (!TextUtils.isEmpty(eMTextMessageBody.getMessage())) {
                map.put("content", eMTextMessageBody.getMessage());
            }
        } else if (i11 == 2) {
            String strM35065f9 = m35065f9(emMessage);
            if (!TextUtils.isEmpty(strM35065f9)) {
                map.put("imgUrl", strM35065f9);
            }
        } else if (i11 == 3) {
            String strM35065f92 = m35065f9(emMessage);
            if (!TextUtils.isEmpty(strM35065f92)) {
                map.put("voiceUrl", strM35065f92);
            }
        } else if (i11 == 4) {
            EMCmdMessageBody eMCmdMessageBody = (EMCmdMessageBody) emMessage.getBody();
            if (!TextUtils.isEmpty(eMCmdMessageBody.action())) {
                map.put("action", eMCmdMessageBody.action());
            }
        }
        String strM35058d9 = m35058d9(emMessage);
        if (!TextUtils.isEmpty(strM35058d9)) {
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, strM35058d9);
        }
        EMMessage.ChatType chatType = emMessage.getChatType();
        if (chatType != EMMessage.ChatType.GroupChat) {
            if (chatType == EMMessage.ChatType.Chat) {
                i12 = 1;
            } else if (chatType != EMMessage.ChatType.ChatRoom) {
            }
            C40496a.m164887c().m31224b(new C8972b1(C21883s.m87090i(i12, emMessage.getTo(), emMessage.getMsgId(), strM646d), map), f30212k2).execute();
            m35026Oa(context, emMessage);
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
        C40496a.m164887c().m31224b(new C8972b1(C21883s.m87090i(i12, emMessage.getTo(), emMessage.getMsgId(), strM646d), map), f30212k2).execute();
        m35026Oa(context, emMessage);
    }

    /* renamed from: Eb */
    private void m35008Eb() {
        this.f30304w.setOnClickListener(new ViewOnClickListenerC8987e1());
    }

    /* renamed from: K7 */
    private void m35019K7() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this, m35070g9());
        c40279a.m163576z(this.f30266d);
        c40279a.m163574x(new C9050r());
    }

    /* renamed from: T5 */
    public static /* synthetic */ int m35033T5(ChattingActivity chattingActivity) {
        int i11 = chattingActivity.f30254X0;
        chattingActivity.f30254X0 = i11 + 1;
        return i11;
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m35048a5(ChattingActivity chattingActivity, List list) {
        if (list == null) {
            chattingActivity.getClass();
        } else {
            chattingActivity.m35289pa(true, list);
        }
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m35051b5(ChattingActivity chattingActivity, int i11) {
        if (i11 <= 0) {
            chattingActivity.f30284m.setVisibility(8);
            return;
        }
        chattingActivity.f30284m.setVisibility(0);
        int iM23592a = (int) C6514d.m23592a(chattingActivity, 5.5f);
        int iM23592a2 = (int) C6514d.m23592a(chattingActivity, 5.0f);
        if (i11 > 99) {
            chattingActivity.f30284m.setText("99+");
            chattingActivity.f30284m.setPadding(iM23592a2, 0, iM23592a, 0);
            return;
        }
        if (i11 > 9) {
            chattingActivity.f30284m.setPadding(iM23592a2, 0, iM23592a, 0);
        } else {
            chattingActivity.f30284m.setPadding(iM23592a2, 0, iM23592a2, 0);
        }
        chattingActivity.f30284m.setText("" + i11);
    }

    /* renamed from: e9 */
    private String m35062e9() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("chatId", this.f30288o.m693e());
            jSONObject.put("chatName", C8717g0.m33258X0(this.f30288o) ? "未命名" : this.f30288o.m694f());
            ContactPersonInfo contactPersonInfoM139874Q = this.f30235I.m139874Q(this.f30288o.m698j());
            if (contactPersonInfoM139874Q != null) {
                jSONObject.put("groupOwner", contactPersonInfoM139874Q.getShowName());
                jSONObject.put("groupOwnerPuid", contactPersonInfoM139874Q.getPuid());
            }
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: g9 */
    private List<String> m35070g9() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* renamed from: s5 */
    public static /* synthetic */ Object m35091s5(ChattingActivity chattingActivity, boolean z11) {
        if (z11) {
            if (chattingActivity.f30294r.getAllMsgCount() > 0) {
                return null;
            }
            EMMessage eMMessageM38347b = C10041z.m38347b();
            eMMessageM38347b.setMsgTime(System.currentTimeMillis());
            eMMessageM38347b.setFrom(AccountManager.m97946E().m97969F().getUid());
            eMMessageM38347b.setTo(chattingActivity.f30290p);
            C8717g0.m33237I0(eMMessageM38347b);
            return null;
        }
        if (chattingActivity.f30294r.getAllMsgCount() != 1 || !C10041z.m38348c(chattingActivity.f30294r.getLastMessage())) {
            return null;
        }
        EMConversation eMConversation = chattingActivity.f30294r;
        eMConversation.removeMessage(eMConversation.getLastMessage().getMsgId());
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "deleteConversation setInitMessage");
        C8717g0.m33263a0(chattingActivity, chattingActivity.f30290p);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t9 */
    public void m35095t9() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ta */
    public void m35096ta() {
        if (this.f30263c && this.f30288o != null) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "btnRight onClick isGoupChat");
            Intent intent = new Intent(this, (Class<?>) ConversationGroupDetailActivity.class);
            intent.putExtra("imGroupName", this.f30288o.m693e());
            startActivityForResult(intent, 65316);
            return;
        }
        if (this.f30286n != null) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "btnRight onClick personInfo");
            Intent intent2 = new Intent(this, (Class<?>) ConversationPersonDetailActivity.class);
            intent2.putExtra("personInfo", this.f30286n);
            startActivity(intent2);
        }
    }

    /* renamed from: x5 */
    public static /* synthetic */ void m35104x5(ChattingActivity chattingActivity, List list) {
        chattingActivity.f30257Z.clear();
        if (list != null) {
            chattingActivity.f30257Z.addAll(list);
        }
        chattingActivity.notifyDataSetChanged();
        chattingActivity.mo32498z1(chattingActivity.f30257Z.isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xa */
    public void m35106xa() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(this, (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, 65353);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public void m35109ya() {
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", getPackageName(), null));
            startActivityForResult(intent, 16529);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: A8 */
    public final void m35112A8(EMMessage emMessage) {
        EMConversation eMConversation = this.f30294r;
        if (eMConversation == null) {
            return;
        }
        eMConversation.removeMessage(emMessage.getMsgId());
        if (this.f30263c && this.f30294r.getAllMsgCount() <= 1) {
            EMMessage lastMessage = this.f30294r.getLastMessage();
            long msgTime = emMessage.getMsgTime();
            if (lastMessage != null) {
                if (!C10041z.m38348c(lastMessage)) {
                    return;
                }
                C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "deleteConversation delMessage isInitMessage");
                C8717g0.m33263a0(this, this.f30290p);
            }
            EMMessage eMMessageM38346a = C10041z.m38346a();
            eMMessageM38346a.setMsgTime(msgTime);
            eMMessageM38346a.setFrom(AccountManager.m97946E().m97969F().getUid());
            eMMessageM38346a.setTo(this.f30290p);
            C8717g0.m33237I0(eMMessageM38346a);
        }
    }

    /* renamed from: A9 */
    public void mo35113A9() {
        mo35329zb();
        boolean z11 = true;
        this.f30249V = true;
        List<C8559a> list = this.f30257Z;
        if (list != null) {
            list.clear();
        }
        this.f30251W = false;
        this.f30253X = false;
        this.f30254X0 = 0;
        C8799w2.m34224r().m34228e();
        this.f30304w.setVisibility(8);
        int intExtra = getIntent().getIntExtra(C10883e.f36843a, 0);
        this.f30245R = intExtra;
        if (intExtra == C10883e.f36829M) {
            this.f30272g.setTranscriptMode(0);
        }
        this.f30255Y.m32639F1(this.f30245R);
        m35000B9();
        if (m35132F9()) {
            try {
                this.f30294r = EMClient.getInstance().chatManager().getConversation(this.f30290p, this.f30263c ? EMConversation.EMConversationType.GroupChat : EMConversation.EMConversationType.Chat, true);
                EMLog.m113212i("ChattingActivity", "createIfNotExists initDatas = " + this.f30290p + " ;isGoupChat = " + this.f30263c);
                if (this.f30294r == null) {
                    m35215Y8();
                }
                C6335d.m22919d().m23008u().mo22909i("ChattingActivity", this.f30294r.conversationId() + " = chatid = " + this.f30290p + " ;isGoupChat = " + this.f30263c);
                this.f30264c0 = new EmConversationCache(this.f30294r);
                this.f30255Y.m32634C1(this.f30294r, true);
                if (this.f30245R != C10883e.f36829M) {
                    this.f30248U.m33355X(this.f30290p);
                    if (this.f30263c && !m35136G9()) {
                        m35327z9();
                    }
                    List<String> list2 = this.f30238L;
                    boolean z12 = list2 == null || list2.isEmpty();
                    List<String> list3 = this.f30239M;
                    if (list3 != null && !list3.isEmpty()) {
                        z11 = false;
                    }
                    if (z12 && z11) {
                        m35140H9();
                    }
                } else {
                    this.f30272g.setDisableSelection(true);
                    this.f30234H.postDelayed(new RunnableC9042p1(), 2500L);
                }
                m35125D9();
                this.f30292q.m38016g(AccountManager.m97946E().m97969F().getPic());
                if (!this.f30292q.isEmpty()) {
                    mo32498z1(false);
                }
                int height = C6515e.m23596a(this).getHeight();
                this.f30298t = height;
                this.f30300u = height / 6;
                this.f30302v = new C23912c(this.f30242P);
                this.f30226C.m37963d(new C8968a2());
                this.f30304w.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.toolbar_menu, 0);
                if (this.f30245R != C10883e.f36829M) {
                    m35269lb();
                }
                mo35129E9();
                C8773r1.m33936c(this).m33938b(this.f30290p);
                this.f30233G.f34658c.setOnClickListener(new ViewOnClickListenerC9023l2());
                this.f30233G.f34657b.setOnClickListener(new ViewOnClickListenerC9077w2());
                m35318x7();
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e("ChattingActivity", "error chatid = " + this.f30290p + " ;isGoupChat = " + this.f30263c, e11);
                C6518a.m23606k(this, "会话异常,请稍后再试").m23623s();
                LogcatUtils.m38119t().m38139w();
                finish();
            }
        }
    }

    /* renamed from: Aa */
    public final void m35114Aa(EMMessage emMessage, Attachment attachment1) {
        String message;
        if (attachment1 != null) {
            m35328za(attachment1);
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
        attChatMessage.setConversationId(this.f30290p);
        attChatMessage.setConversationType(this.f30263c ? 2 : 1);
        attChatMessage.setConversationName(mo35224b9());
        attChatMessage.setConversationOwner(AccountManager.m97946E().m97969F().getUid());
        attChatMessage.setMessageId(emMessage.getMsgId());
        attChatMessage.setMessageContent(message);
        attChatMessage.setMessageSender(emMessage.getFrom());
        attChatMessage.setMessageTime(emMessage.getMsgTime());
        Attachment attachment = new Attachment();
        attachment.setAtt_chat_message(attChatMessage);
        m35328za(attachment);
    }

    /* renamed from: Ab */
    public final void m35115Ab(String imagePath, boolean isBatch) {
        this.f30234H.post(new RunnableC9044p3(imagePath, isBatch));
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: B5 */
    public void mo32470B5(String msgId) {
        List<String> list = this.f30239M;
        if (list == null || list.isEmpty()) {
            mo32485c3(msgId);
            return;
        }
        if (this.f30239M.contains(msgId)) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "checkPublicMsgId.remove." + msgId);
            this.f30239M.remove(msgId);
        }
        if (this.f30239M.isEmpty()) {
            this.f30276i.setVisibility(8);
            this.f30239M = null;
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "checkPublicMsgId.isEmpty.");
            mo32485c3(msgId);
            return;
        }
        this.f30276i.setText(getString(C8207R.string.chat_new_group_public, Integer.valueOf(this.f30239M.size())));
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "checkPublicMsgId.show." + this.f30239M.size());
    }

    /* renamed from: B8 */
    public final void m35116B8() {
        C10217h c10217h = this.f30261b0;
        if (c10217h == null || !c10217h.isShowing()) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "dismissPW..");
        this.f30261b0.dismiss();
    }

    /* renamed from: C9 */
    public void m35120C9() {
        this.f30278j.m34544sa(new C9078x());
    }

    /* renamed from: Ca */
    public final void m35121Ca() {
        EMMessage eMMessageCreateTextSendMessage = EMMessage.createTextSendMessage("给我评价，我会继续努力做的更好", this.f30290p);
        eMMessageCreateTextSendMessage.setAttribute(C8560b.f28121p0, true);
        eMMessageCreateTextSendMessage.setChatType(EMMessage.ChatType.Chat);
        this.f30255Y.m32712z1(eMMessageCreateTextSendMessage, false);
    }

    /* renamed from: D8 */
    public final void m35124D8(CloudDiskFile1 cloudDiskFile) {
        if (this.f30255Y == null || cloudDiskFile == null || TextUtils.isEmpty(cloudDiskFile.getPreviewUrl())) {
            return;
        }
        String previewUrl = cloudDiskFile.getPreviewUrl();
        this.f30255Y.m32699n0(previewUrl, C10013f.m38218b(this.f30294r, previewUrl)).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.j0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChattingActivity.m35081l5(this.f33116a, (File) obj);
            }
        });
    }

    /* renamed from: D9 */
    public final void m35125D9() {
        m35197Tb("initListData...");
        C40496a.m164887c().mo31222a(new C9059s3()).mo31205b(new C9004h3());
    }

    /* renamed from: Db */
    public final void m35127Db(final int count) {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.q0
            @Override // java.lang.Runnable
            public final void run() {
                ChattingActivity.m35051b5(this.f33275a, count);
            }
        });
    }

    /* renamed from: E8 */
    public void m35128E8() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C22775j0.m91372k(this, "sp_live_imgroup_id");
        C22775j0.m91372k(this, "sp_live_chat_id");
        C22775j0.m91372k(this, "sp_live_info");
        C22775j0.m91372k(this, "sp_live_anchor_id");
        C22775j0.m91372k(this, "sp_live_course_info");
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: F1 */
    public void mo29754F1(int operation) {
        if (operation == C8207R.string.attach_video) {
            C22784o.m91417q(this);
        }
        if (operation == -1) {
            m35263ka();
            return;
        }
        if (operation == C8207R.string.attach_take_pic) {
            m35251hc();
            return;
        }
        if (operation == C8207R.string.album_title) {
            m35170O7();
            return;
        }
        if (operation == C8207R.string.attach_red_packet) {
            m35294qb();
            return;
        }
        if (operation == C8207R.string.attach_note) {
            m35188S7();
            return;
        }
        if (operation == C8207R.string.attach_vote) {
            m35247h8();
            return;
        }
        if (operation == C8207R.string.attach_my) {
            m35211X7();
            return;
        }
        if (operation == C8207R.string.attach_yun_pan) {
            m35099u9();
            return;
        }
        if (operation == C8207R.string.attach_qa) {
            m35203V7();
            return;
        }
        if (operation == C8207R.string.attach_topic) {
            m35240f8();
            return;
        }
        if (operation == C8207R.string.attach_live) {
            C8750m3.m33574y(this).m33586n(this.f30290p, new C8977c1());
            return;
        }
        if (operation == C8207R.string.attach_sign_in) {
            m35227c8();
            return;
        }
        if (operation == C8207R.string.attach_preemptive_answer) {
            m35198U7();
            return;
        }
        if (operation == C8207R.string.attach_sel_person) {
            m35219Z7();
            return;
        }
        if (operation == C8207R.string.attach_sync_ppt) {
            m35232d8();
            return;
        }
        if (operation == C8207R.string.attach_thesis) {
            m35236e8();
            return;
        }
        if (operation == C8207R.string.attach_grade) {
            m35157L7();
            return;
        }
        if (operation == C8207R.string.attach_group) {
            m35162M7();
            return;
        }
        if (operation == C8207R.string.attach_chat_group) {
            m35148J7();
            return;
        }
        if (operation == C8207R.string.attach_voice_call) {
            C8750m3.m33574y(this).m33586n(this.f30290p, new C8982d1());
            return;
        }
        if (operation == C8207R.string.attach_location) {
            m35235dc();
            return;
        }
        if (operation == C8207R.string.attach_local_file) {
            this.f30303v1 = true;
            m35019K7();
            return;
        }
        if (operation == C8207R.string.attach_meeting) {
            m35178Q7();
            return;
        }
        if (operation == C8207R.string.attach_note_discuss) {
            m35193T7();
            return;
        }
        if (operation == C8207R.string.attach_microcourse) {
            m35183R7();
            return;
        }
        if (operation == C8207R.string.attach_voice_input) {
            m35069g8();
            return;
        }
        if (operation == C8207R.string.attach_positive_feedback) {
            m35121Ca();
            return;
        }
        if (operation == C8207R.string.chat_operation_shake) {
            m35304sb();
        } else if (operation == C8207R.string.chat_operation_group_call) {
            m35256ic();
        } else if (operation == C8207R.string.chat_operation_group_solitaire) {
            mo32482Z2(0, "", "");
        }
    }

    /* renamed from: Fb */
    public final void m35134Fb(EMMessage message, ChatMsgReply chatMsgReply) {
        if (chatMsgReply == null) {
            return;
        }
        try {
            message.setAttribute("replyInfo", new JSONObject(C41243d.m166798a().m107913D(chatMsgReply)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: G2 */
    public HashMap<String, String> mo32472G2(EMMessage emMessage, String url) {
        return C8717g0.m33315w0(this.f30288o, emMessage, url);
    }

    /* renamed from: G7 */
    public void m35135G7() {
        C8717g0.m33257W0(this.f30290p).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChattingActivity.m35084n5(this.f33108a, (Boolean) obj);
            }
        });
    }

    /* renamed from: G9 */
    public final boolean m35136G9() {
        List<String> listM33365s0 = this.f30248U.m33365s0(this.f30290p);
        this.f30239M = listM33365s0;
        if (listM33365s0 == null || listM33365s0.isEmpty()) {
            return false;
        }
        this.f30248U.m33353W(this.f30290p);
        this.f30276i.setVisibility(0);
        this.f30276i.setOnClickListener(this);
        this.f30222A.setVisibility(8);
        this.f30274h.setVisibility(8);
        this.f30276i.setText(getString(C8207R.string.chat_new_group_public, Integer.valueOf(this.f30239M.size())));
        return true;
    }

    /* renamed from: Gb */
    public final void m35138Gb(int msg, int positiveBtn, boolean isMyAttent, boolean isAttentMe) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(msg);
        customerDialog.m24867L(positiveBtn, new DialogInterfaceOnClickListenerC9076w1(isAttentMe));
        customerDialog.m24862G(C8207R.string.comment_cancle, new DialogInterfaceOnClickListenerC9080x1());
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.chat.manager.C8799w2.g
    /* renamed from: H1 */
    public void mo34254H1(int count) {
        if (count == 0) {
            this.f30258Z0.setBackgroundColor(Color.parseColor("#BCD8F4"));
            this.f30260a1.setClickable(false);
            this.f30262b1.setClickable(false);
            this.f30265c1.setClickable(false);
            return;
        }
        this.f30258Z0.setBackgroundColor(Color.parseColor(WheelView.f45509w));
        this.f30260a1.setClickable(true);
        this.f30265c1.setClickable(true);
        this.f30262b1.setClickable(true);
    }

    /* renamed from: H8 */
    public final void m35139H8(List<PopupItemButton> listPopupBtn) {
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

    /* renamed from: Ha */
    public final void m35141Ha() {
        registerReceiver(this.f30230D1, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"), C41380a.m167629a(this), null);
    }

    /* renamed from: Hb */
    public final void m35142Hb() {
        new CustomerDialog(this).m24883z(C8207R.string.history_file_delete_dialog).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC9079x0()).m24862G(C8207R.string.cancel, null).show();
    }

    /* renamed from: I7 */
    public void m35143I7(List<Uri> uriList, InterfaceC0113c<Long> callback) {
        if (uriList == null || uriList.size() == 0) {
            callback.mo575a(-1, "");
        } else {
            C40496a.m164887c().mo31222a(new C9003h2(uriList)).mo31204a(this, new C8998g2(callback));
        }
    }

    /* renamed from: I8 */
    public void m35144I8(int forwardMode, SourceData data, ArrayList<Attachment> attachmentList, int requestCode) {
        Intent intent = new Intent(this, (Class<?>) ForwardActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(ForwardActivity.f45700A1, data);
        bundle.putInt(ForwardActivity.f45753z1, forwardMode);
        bundle.putParcelableArrayList("attachments", attachmentList);
        intent.putExtras(bundle);
        startActivityForResult(intent, requestCode);
    }

    /* renamed from: I9 */
    public final void m35145I9(ArrayList<TopicFolder> listSelected, List<Group> otherGroup) {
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
        m35217Ya(arrayList);
    }

    /* renamed from: Ia */
    public final File m35146Ia(File file) {
        if (file == null || !file.isFile()) {
            return null;
        }
        File directory = C39258a.m159705g(this, C39258a.f142641e, new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        File file2 = new File(directory, C0096f.f297g + new SimpleDateFormat(C37316a.f137891a).format(new Date()) + C19747o.f72588d);
        C26119y.m106922g(file, file2);
        return file2;
    }

    /* renamed from: Ib */
    public final void m35147Ib() {
        ViewOnClickListenerC10202c viewOnClickListenerC10202c = new ViewOnClickListenerC10202c(this);
        viewOnClickListenerC10202c.m38958b(new C9071v0());
        viewOnClickListenerC10202c.showAtLocation(this.f30266d, 80, 0, 0);
    }

    /* renamed from: J7 */
    public void m35148J7() {
        Intent intent = new Intent(this, (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36879s);
        intent.putExtra("choiceModel", true);
        startActivityForResult(intent, 65350);
    }

    /* renamed from: J8 */
    public final void m35149J8(EMMessage emMessage, Attachment attachment) {
        LiveStatus liveStatus;
        if (attachment != null && attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course.getType() == 4 && ((liveStatus = (LiveStatus) att_chat_course.getLiveStatus(LiveStatus.class)) == null || liveStatus.getForward() == 0)) {
                C6518a.m23606k(this, "该直播不允许转发").m23623s();
                return;
            }
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(attachment);
        Account account = new Account();
        account.setUid(emMessage.getFrom());
        sourceData.setUser(account);
        C13449m.m51823M(this, sourceData);
    }

    /* renamed from: J9 */
    public final void m35150J9(ArrayList<Topic> listSelected) {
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
        m35217Ya(arrayList);
    }

    /* renamed from: Ja */
    public final File m35151Ja(File file) {
        if (file == null || !file.isFile()) {
            return null;
        }
        File directory = C39258a.m159705g(this, C39258a.f142641e, new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        File file2 = new File(directory, "语音" + new SimpleDateFormat(C37316a.f137891a).format(new Date()) + C23912c.f89897h);
        C26119y.m106922g(file, file2);
        return file2;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: K */
    public void mo29763K() {
        for (int i11 = 51; i11 < 60; i11++) {
            Message message = new Message();
            message.what = 10;
            message.arg1 = 60 - i11;
            this.f30244Q.sendMessageDelayed(message, i11 * 1000);
        }
        this.f30244Q.sendEmptyMessageDelayed(9, 60200L);
    }

    /* renamed from: K8 */
    public final void m35153K8(EMMessage.Type type, EMMessageBody messageBody) {
        ChatMessageBody chatMessageBody = new ChatMessageBody();
        chatMessageBody.setType(type);
        chatMessageBody.setMessageBody(messageBody);
        m35179Q8(chatMessageBody);
    }

    /* renamed from: K9 */
    public final boolean m35154K9() {
        return TextUtils.equals(this.f30290p, C8683a.f28432e);
    }

    /* renamed from: Ka */
    public final void m35155Ka(String type) {
        Intent intent = new Intent(this, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        if (TextUtils.isEmpty(this.f30290p)) {
            m35231cc(type, bundle, intent);
        } else {
            this.f30291p1.m38353d(this.f30290p).observe(this, new C9082y(bundle, type, intent));
        }
    }

    /* renamed from: Kb */
    public final void m35156Kb(final EMMessage emMessage) {
        new CustomerDialog(this).m24883z(C8207R.string.del_chat_message_tip).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC8999g3(emMessage)).m24862G(C8207R.string.cancel, null).show();
    }

    /* renamed from: L8 */
    public final void m35158L8(String filePath, String url) {
        ArrayList arrayList = new ArrayList();
        ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
        forwardPictureInfo.setLocalPath(filePath);
        forwardPictureInfo.setImgUrl(url);
        arrayList.add(forwardPictureInfo);
        SourceData sourceData = new SourceData();
        sourceData.setPictureInfoList(arrayList);
        m35144I8(2, sourceData, null, 16539);
    }

    /* renamed from: La */
    public final void m35160La(EMMessage msg, String robotPuid, String robotUid, String question, String contentStr) {
        C0139f c0139f = this.f30288o;
        this.f30255Y.m32698m1(this.f30294r, c0139f == null ? null : c0139f.m692d(), msg, robotPuid, robotUid, question, contentStr);
    }

    /* renamed from: Lb */
    public final void m35161Lb() {
        new CustomerDialog(this).m24883z(C8207R.string.message_dialog_fraud_tips).m24867L(C8207R.string.message_dialog_fraud_button, new DialogInterfaceOnClickListenerC9061t0()).show();
    }

    /* renamed from: M9 */
    public final boolean m35163M9() {
        AudioManager audioManager = this.f30227C0;
        if (audioManager != null) {
            return audioManager.isWiredHeadsetOn();
        }
        return false;
    }

    /* renamed from: Ma */
    public LiveData<Bitmap> m35164Ma(final File filePath, String url) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ComponentCallbacks2C5403c.m17354E(getApplicationContext()).mo17592t().load(url).m17544j1(new C9018k2(filePath, mutableLiveData));
        return mutableLiveData;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: N3 */
    public void mo29768N3(SmileUtils.C10002a smileData) {
        this.f30278j.m34512N3(smileData);
    }

    /* renamed from: N8 */
    public final void m35167N8(String message) {
        SourceData sourceData = new SourceData();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SourceData.ContentInfo(message));
        sourceData.setTextContent(arrayList);
        m35144I8(4, sourceData, null, 65365);
    }

    /* renamed from: Nb */
    public final void m35169Nb(ChatGroupPublicBean bean) {
        if (bean == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "showGroupPublicDialog..");
        new GroupPublicDialog(this, bean).show();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: O6 */
    public void mo34570O6(int operation, Object o11) {
        if (!(o11 instanceof C8623i)) {
            if (o11 instanceof ChatAppBean) {
                C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "------ChatAppBean-----");
                C37913i.m155997r(this, C37914j.m156009a(((ChatAppBean) o11).getAttachment()));
                return;
            }
            return;
        }
        if (operation == C8207R.string.topic_job_hunt) {
            m35298r9();
        } else if (operation == C8207R.string.topic_study_community) {
            m35302s9();
        } else if (operation == C8207R.string.tag_community_chat) {
            m35258ja(this.f30259a0.m33522d(this.f30290p));
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: O8 */
    public void mo34571O8(int status) {
        if (status == 0) {
            this.f30281k1.setVisibility(8);
        } else {
            this.f30281k1.setVisibility(0);
        }
    }

    /* renamed from: O9 */
    public boolean m35171O9() {
        return this.f30263c;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: P4 */
    public void mo32475P4(ContactPersonInfo personInfo) {
        if (this.f30263c) {
            if (!C8717g0.m33290k1(this.f30288o.m692d()) || mo35180Q9()) {
                this.f30278j.m34517P4(personInfo);
            }
        }
    }

    /* renamed from: P7 */
    public void m35173P7() {
        Intent intent = new Intent(this, (Class<?>) MyLocationMapActivity.class);
        intent.putExtra("hasPermission", true);
        startActivityForResult(intent, 65360);
    }

    /* renamed from: P8 */
    public final void m35174P8(EMMessage emMessage) {
        SourceData sourceData = new SourceData();
        ArrayList arrayList = new ArrayList();
        SourceData.ContentInfo contentInfo = new SourceData.ContentInfo("");
        if (emMessage.getType() == EMMessage.Type.TXT) {
            contentInfo.setTextContent(((EMTextMessageBody) emMessage.getBody()).getMessage());
        }
        contentInfo.setTextMixings(emMessage.getStringAttribute(C8560b.f28125r0, ""));
        arrayList.add(contentInfo);
        sourceData.setTextContent(arrayList);
        m35144I8(5, sourceData, null, 65365);
    }

    /* renamed from: Pa */
    public final void m35176Pa(final EMMessage emMessage) {
        this.f30308y.setVisibility(0);
        C40496a.m164887c().m31224b(new C8975c(emMessage), this.f30246S).mo31205b(new C8970b());
    }

    /* renamed from: Q7 */
    public final void m35178Q7() {
        this.f30308y.setVisibility(0);
        C17143j.m66415a(this, this.f30290p, 1, new C9055s());
    }

    /* renamed from: Q8 */
    public void m35179Q8(ChatMessageBody chatMessageBody) {
        Intent intent = new Intent(this, (Class<?>) SelectChatFragment.class);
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
        C37442g.m153804b(this, intent);
    }

    /* renamed from: Q9 */
    public boolean mo35180Q9() {
        C0139f c0139f = this.f30288o;
        if (c0139f == null) {
            return false;
        }
        return TextUtils.equals(c0139f.m698j(), AccountManager.m97946E().m97969F().getUid());
    }

    /* renamed from: Qb */
    public final void m35182Qb() {
        AlbumItem albumItemM91292e;
        C22758b c22758b = this.f30236J;
        if (c22758b == null || (albumItemM91292e = c22758b.m91292e(this)) == null) {
            return;
        }
        if (albumItemM91292e.getTokenTime() > m35248h9() && System.currentTimeMillis() - albumItemM91292e.getTokenTime() <= 600000) {
            m35122Cb(albumItemM91292e.getTokenTime());
            String mediaPath = albumItemM91292e.getMediaPath();
            if (C26117w.m106867s(mediaPath)) {
                mediaPath = albumItemM91292e.getMediaPath();
            }
            if (C26117w.m106867s(mediaPath)) {
                return;
            }
            ComponentCallbacks2C5403c.m17357H(this).load(mediaPath).m17547m1(this.f30226C.f33024a);
            this.f30226C.m37962c(mediaPath);
            this.f30234H.postDelayed(new RunnableC9002h1(), 300L);
            this.f30234H.postDelayed(new RunnableC9007i1(), 5300L);
        }
    }

    /* renamed from: R7 */
    public final void m35183R7() {
        Intent intent = new Intent(this, (Class<?>) MyClassListFragment.class);
        intent.putExtra("choiceModel", true);
        intent.putExtra("mSelectedFixedItemList", new ArrayList());
        intent.putExtra("selectedItems", new ArrayList());
        C37442g.m153805c(this, intent, 65362);
    }

    /* renamed from: R8 */
    public final void m35184R8(final EMMessage emMessage) {
        this.f30308y.setVisibility(0);
        C40496a.m164887c().m31224b(new C9000h(emMessage), this.f30246S).mo31205b(new C8995g(emMessage));
    }

    /* renamed from: R9 */
    public final boolean m35185R9() {
        boolean z11;
        try {
            if (this.f30288o.m692d() != null) {
                EMGroup eMGroupM692d = this.f30288o.m692d();
                z11 = C8717g0.m33289k0(eMGroupM692d) > 200;
                if (z11) {
                    C8717g0.m33238I1("ChattingActivity", eMGroupM692d);
                }
                return z11;
            }
            boolean z12 = this.f30288o.m697i() == null;
            z11 = this.f30288o.m696h() > 200;
            if (!z11) {
                return z11;
            }
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f30288o.m696h());
            sb2.append(" = updateShowRead isNull = ");
            Object objValueOf = "null";
            sb2.append(z12 ? "null" : Integer.valueOf(this.f30288o.m697i().size()));
            abstractC6346oM23008u.mo22909i("ChattingActivity", sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f30288o.m696h());
            sb3.append(" = updateShowRead isNull = ");
            if (!z12) {
                objValueOf = Integer.valueOf(this.f30288o.m697i().size());
            }
            sb3.append(objValueOf);
            EMLog.m113212i("ChattingActivity", sb3.toString());
            return z11;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e("ChattingActivity", "isOverLimit error", e11);
            return false;
        }
    }

    /* renamed from: Ra */
    public final void m35186Ra(final Attachment attachment) {
        C10365p.m39541a(this, new C8965a(attachment));
    }

    /* renamed from: Rb */
    public final void m35187Rb() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24878u(C8207R.string.request_permission);
        customerDialog.m24883z(C8207R.string.request_permission_location);
        customerDialog.m24867L(C8207R.string.go_settings, new DialogInterfaceOnClickListenerC8973b2());
        customerDialog.m24862G(R.string.cancel, new DialogInterfaceOnClickListenerC8978c2());
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: S7 */
    public void m35188S7() {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        C18599q.m73210N(this, null, 65363, 65317, null, 0, 10);
    }

    /* renamed from: S8 */
    public final void m35189S8(EMMessage emMessage, Attachment attachment) {
        UploadAttachment uploadAttachment = new UploadAttachment();
        uploadAttachment.setAttachment(attachment);
        uploadAttachment.setAttachmentType(26);
        uploadAttachment.setFrom(C10883e.f36879s);
        uploadAttachment.setId(this.f30290p);
        C8700c4.m33018k(this).m33023h(uploadAttachment, new C9005i(emMessage));
    }

    /* renamed from: S9 */
    public boolean m35190S9(int y11) {
        return y11 >= this.f30298t - this.f30300u;
    }

    /* renamed from: T8 */
    public final String m35194T8() {
        String string = this.f30224B.getString("message_" + this.f30290p, "");
        return (string == null || string.length() <= 10000) ? string : string.substring(0, 10000);
    }

    /* renamed from: Ta */
    public final void m35196Ta(EMMessage emMessage, Attachment attachment) {
        if (attachment != null) {
            m35186Ra(attachment);
        } else {
            m35191Sa(emMessage);
        }
    }

    /* renamed from: U8 */
    public final String m35199U8() {
        String string = this.f30224B.getString("message_reply_" + this.f30290p, "");
        return (string == null || string.length() <= 10000) ? string : string.substring(0, 10000);
    }

    /* renamed from: Ua */
    public final void m35201Ua(final File file) {
        C10365p.m39541a(this, new C8990f(file));
    }

    /* renamed from: Va */
    public final void m35206Va(final EMMessage emMessage) {
        this.f30308y.setVisibility(0);
        C40496a.m164887c().m31224b(new C8985e(emMessage), this.f30246S).mo31205b(new C8980d());
    }

    /* renamed from: Vb */
    public final void m35207Vb(long time) {
        Handler handler = this.f30234H;
        if (handler == null) {
            return;
        }
        handler.postDelayed(new RunnableC9046q0(), time);
    }

    /* renamed from: Wa */
    public void m35209Wa(Attachment attachment) {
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
                    eMMessageM33442c = C8722h0.m33441b(this.f30290p, title);
                } else {
                    eMMessageM33442c = C8722h0.m33442c(this.f30290p, attachment);
                    eMMessageM33442c.setChatType(this.f30263c ? EMMessage.ChatType.GroupChat : EMMessage.ChatType.Chat);
                }
                EMConversation eMConversation = this.f30294r;
                if (eMConversation == null) {
                    return;
                }
                eMConversation.appendMessage(eMMessageM33442c);
                C8717g0.m33237I0(eMMessageM33442c);
                m35133Fa();
                return;
            }
        }
        if (attachment.getAttachmentType() == 19) {
            C40496a.m164887c().m31224b(new C9010j(C21883s.m86809O6(C8280a.m31746a(attachment))), this.f30246S).execute();
        }
        m35213Xa(attachment, C41243d.m166798a().m107913D(attachment), C8280a.m31748c(attachment));
    }

    /* renamed from: Wb */
    public final void m35210Wb(final EMMessage emMessage) {
        new CustomerDialog(this).m24883z(C8207R.string.withdraw_chat_message_tip).m24867L(C8207R.string.message_notice_recall, new DialogInterfaceOnClickListenerC9009i3(emMessage)).m24862G(C8207R.string.cancel, null).show();
    }

    /* renamed from: Xa */
    public void m35213Xa(Attachment attachment, String attachmentStr, String attType) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody("[" + attType + "]"));
        try {
            eMMessageCreateSendMessage.setAttribute("attachment", new JSONObject(attachmentStr));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        mo35259jb(eMMessageCreateSendMessage, attachment, false);
    }

    /* renamed from: Xb */
    public void m35214Xb(final boolean silent) {
        m35218Yb(silent, 500L);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: Y4 */
    public void mo32480Y4(Object data) {
        if (data instanceof String) {
            m35306tb((String) data, null, null);
            return;
        }
        if (data instanceof ExpressionInfo) {
            mo29784i3((ExpressionInfo) data);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "data = " + data);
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
            this.f30292q.notifyDataSetChanged();
            return;
        }
        String stringAttribute = emMessage.getStringAttribute("voiceToTextShow", null);
        if (TextUtils.isEmpty(stringAttribute)) {
            m35208W9(emMessage);
            return;
        }
        VoiceToTextCacheBean voiceToTextCacheBean = new VoiceToTextCacheBean();
        voiceToTextCacheBean.setId(msgId);
        voiceToTextCacheBean.setText(stringAttribute);
        voiceToTextCacheBean.setShowStatus(1);
        emMessage.setAttribute("voiceToTextShowIfValid", "RESET");
        C10026l0.m38287g().mo38185a(msgId, voiceToTextCacheBean);
        this.f30292q.notifyDataSetChanged();
    }

    /* renamed from: Ya */
    public void m35217Ya(final List<Attachment> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C40496a.m164887c().mo31222a(new C9028m2(list)).execute();
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: Z2 */
    public void mo32482Z2(int type, String messageDragonId, String dragonPreviewUrl) {
        if (this.f30263c) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "toSolitaire: ");
            if (TextUtils.isEmpty(dragonPreviewUrl)) {
                dragonPreviewUrl = String.format("https://fe.chaoxing.com/front/groupchain/pages/app.html#/index?type=%s&chatId=%s&messageDragonId=%s", Integer.valueOf(type), this.f30290p, messageDragonId);
            }
            C22799v0.m91519a(this, dragonPreviewUrl);
        }
    }

    /* renamed from: Za */
    public final void m35221Za(final List<CloudDiskFile1> listSelected) {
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
            m35217Ya(arrayList);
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
                this.f30308y.setVisibility(0);
                m35164Ma(file, coverUrl).observeForever(new C9013j2(countDownLatch, attVideo, arrayList));
            }
            if (countDownLatch.getCount() == 0) {
                m35217Ya(arrayList);
            }
        }
    }

    /* renamed from: ab */
    public final void m35223ab(final ArrayList<ConversationInfo> listSelectedChatGroup) {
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
        m35217Ya(arrayList);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: b4 */
    public void mo32484b4(Uri uri, EMMessage message, boolean isOriginal) {
        if (message == null || this.f30255Y == null) {
            C6335d.m22919d().m23008u().mo22907e("ChattingActivity", "reSendMedia error");
            return;
        }
        if (message.getType() == EMMessage.Type.IMAGE) {
            this.f30255Y.m32655R(message, isOriginal);
        } else {
            this.f30255Y.m32679Z1(uri, message);
        }
        this.f30255Y.m32692h1();
    }

    /* renamed from: b9 */
    public String mo35224b9() {
        return this.f30263c ? C8768q1.m33733O0(this).m33799E0(this.f30288o) : this.f30279j1;
    }

    /* renamed from: bb */
    public final void m35226bb() {
        if (C26117w.m106865q(this.f30286n.getUid())) {
            return;
        }
        m35306tb(getString(C8207R.string.send_attention_chat_msg), null, null);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: c3 */
    public void mo32485c3(String msgId) {
        List<String> list = this.f30238L;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.f30238L.contains(msgId)) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "checkAtMeMsgId..remove" + msgId);
            this.f30238L.remove(msgId);
        }
        if (this.f30238L.isEmpty()) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "checkAtMeMsgId..isEmpty");
            this.f30274h.setVisibility(8);
            this.f30238L = null;
        } else {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "checkAtMeMsgId.show." + this.f30238L.size());
            this.f30274h.setText(getString(C8207R.string.n_at_me, Integer.valueOf(this.f30238L.size())));
        }
    }

    /* renamed from: ca */
    public void m35229ca(Set<String> set_peron_id, final InterfaceC24199o loadPersonListener) {
        if (set_peron_id == null || set_peron_id.isEmpty()) {
            return;
        }
        C24197p.m98584k(this).m98593r(set_peron_id, new C9038o2(loadPersonListener));
    }

    /* renamed from: cb */
    public void m35230cb(ExpressionInfo expressionInfo) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody("[" + expressionInfo.getDescription() + "]");
        eMMessageCreateSendMessage.setAttribute("expression_id", expressionInfo.getResName());
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        m35250hb(eMMessageCreateSendMessage);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: d2 */
    public void mo34572d2(int recordMode, File recordFile, String result, long soundLength) {
        if (recordMode == 0) {
            m35314vb(recordFile, (soundLength / 1000) + "", result);
            return;
        }
        if (recordMode != 1) {
            m35306tb(result, null, null);
            return;
        }
        m35314vb(recordFile, (soundLength / 1000) + "", null);
    }

    /* renamed from: dc */
    public final void m35235dc() {
        this.f30269e1.m158745s("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.l0
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ChattingActivity.m35054c5(this.f33149a, (C38875b) obj);
            }
        });
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: e3 */
    public String mo32486e3() {
        return this.f30255Y.m32707x0();
    }

    /* renamed from: eb */
    public final void m35238eb(final ArrayList<Group> listSelectedGroup) {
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
        m35217Ya(arrayList);
    }

    /* renamed from: ga */
    public final void m35244ga(boolean combine) {
        String str;
        if (this.f30263c) {
            str = "群聊的聊天记录";
        } else {
            str = this.f30279j1 + "和" + AccountManager.m97946E().m97969F().getName() + "的聊天记录";
        }
        String str2 = str;
        this.f30308y.setVisibility(0);
        C8799w2.m34224r().m34229f(this, combine, this.f30294r, str2, 9, 65364, new C9075w0());
    }

    @Override // com.chaoxing.mobile.chat.manager.C8799w2.g
    /* renamed from: h6 */
    public void mo34255h6(int maxCount) {
        C6518a.m23605j(this, C8207R.string.more_than_maximum_limit).m23623s();
    }

    /* renamed from: ha */
    public final void m35249ha() {
        List<String> list = this.f30238L;
        if (list == null || list.isEmpty()) {
            this.f30274h.setVisibility(8);
            return;
        }
        String strRemove = this.f30238L.remove(r0.size() - 1);
        if (this.f30238L.isEmpty()) {
            this.f30274h.setVisibility(8);
        }
        m35137Ga(strRemove);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void handleSelector(SelectTextEvent event) {
        if ("dismissOperatePop".equals(event.getType())) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "handleSelector..dismissOperatePop");
            mo32474M5();
        }
    }

    /* renamed from: hc */
    public final void m35251hc() {
        this.f30269e1.m158744r("android.permission.CAMERA").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.k0
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ChattingActivity.m35059e5(this.f33144a, (C38875b) obj);
            }
        });
    }

    /* renamed from: i9 */
    public final ArrayList<ContactPersonInfo> m35253i9() {
        List<String> arrayList = new ArrayList<>();
        if (this.f30263c) {
            C0139f c0139f = this.f30288o;
            boolean z11 = false;
            if (c0139f != null) {
                arrayList = c0139f.m697i();
                arrayList.addAll(this.f30288o.m689a());
                if (!arrayList.isEmpty()) {
                    arrayList.add(this.f30288o.m698j());
                    z11 = true;
                }
            }
            if (!z11) {
                C6518a.m23606k(this, "获取群聊信息失败！请稍后重试！").m23623s();
                return null;
            }
        } else {
            arrayList.add(AccountManager.m97946E().m97969F().getUid());
            arrayList.add(this.f30290p);
        }
        ArrayList<ContactPersonInfo> arrayList2 = new ArrayList<>();
        for (String str : arrayList) {
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setUid(str);
            arrayList2.add(contactPersonInfo);
        }
        return arrayList2;
    }

    /* renamed from: ic */
    public final void m35256ic() {
        if (this.f30263c) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "toGroupCall: ");
            try {
                String strM38258c = C10021j.m38258c(C10021j.f33517b, this.f30290p);
                C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "toGroupCall: chatId=1" + strM38258c);
                C22799v0.m91519a(this, "https://k.chaoxing.com/pc/meet/create?fixedWindowSize=true&windowWidth=375&windowHeight=667&windowTitle=%E5%8F%91%E8%B5%B7&fromType=voiceCall&chatId=" + strM38258c + "&v=v2");
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e("ChattingActivity", "toGroupCall: ", e11);
            }
        }
    }

    /* renamed from: j9 */
    public final ChatMsgReply m35257j9(EMMessage emMessage, Attachment attachment) {
        ChatMsgReply chatMsgReply = new ChatMsgReply();
        chatMsgReply.setUid(emMessage.getFrom());
        ContactPersonInfo contactPersonInfoM139874Q = this.f30235I.m139874Q(emMessage.getFrom());
        if (contactPersonInfoM139874Q != null) {
            chatMsgReply.setName(contactPersonInfoM139874Q.getShowName());
        }
        chatMsgReply.setTimestamp(emMessage.getMsgTime());
        chatMsgReply.setMessageId(emMessage.getMsgId());
        chatMsgReply.setMessageFrom(emMessage.getFrom());
        chatMsgReply.setMessageTo(emMessage.getTo());
        chatMsgReply.setGroup(this.f30263c);
        chatMsgReply.setJump_flag("msgType" + emMessage.getMsgId());
        if (this.f30263c) {
            chatMsgReply.setMessageGroupId(this.f30290p);
        }
        ChatMsgBody chatMsgBody = new ChatMsgBody();
        String strM31747b = attachment != null ? C8280a.m31747b(attachment) : "";
        if (TextUtils.isEmpty(strM31747b)) {
            strM31747b = this.f30240N.m33843R0(emMessage, new ArrayList(), false).toString();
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

    /* renamed from: ja */
    public final void m35258ja(GroupChatInfo groupChatInfo) {
        if (groupChatInfo == null) {
            return;
        }
        C14125v.m54296k(this, groupChatInfo.getCircleId() + "", null, groupChatInfo.getCircleName());
    }

    /* renamed from: jc */
    public boolean m35260jc() {
        GroupChatInfo groupChatInfoM33522d = this.f30259a0.m33522d(this.f30290p);
        if (groupChatInfoM33522d == null) {
            return false;
        }
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "groupChatInfo = " + groupChatInfoM33522d.toString());
        if (!TextUtils.equals(groupChatInfoM33522d.getLcGroupChatType(), "6")) {
            m35222aa(groupChatInfoM33522d);
            return true;
        }
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "getLcGroupChatType equ 6");
        m35177Pb();
        m35172Ob(groupChatInfoM33522d);
        return true;
    }

    /* renamed from: k9 */
    public String m35262k9() {
        return getString(C8207R.string.message_group_has_silent);
    }

    /* renamed from: ka */
    public void m35263ka() {
        this.f30269e1.m158743q("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.v0
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ChattingActivity.m35100v5(this.f33347a, (Boolean) obj);
            }
        });
    }

    /* renamed from: kb */
    public boolean m35264kb(EMMessage message, Attachment attachment, boolean original, InterfaceC0113c callBack) {
        if (this.f30253X || !m35130F7()) {
            return false;
        }
        if (this.f30263c) {
            message.setChatType(EMMessage.ChatType.GroupChat);
        }
        message.setTo(this.f30290p);
        this.f30255Y.m32710y1(message, attachment, original, callBack);
        MobclickAgent.onEvent(this, "sendMessage");
        return true;
    }

    /* renamed from: kc */
    public final void m35265kc(boolean choiceModel) {
        this.f30256Y0 = choiceModel;
        if (choiceModel) {
            this.f30278j.m34529aa();
            this.f30278j.m34531ca();
            this.f30258Z0.setVisibility(0);
            this.f30304w.setVisibility(8);
            this.f30280k.setVisibility(8);
        } else {
            this.f30258Z0.setVisibility(8);
            m35192Sb();
            this.f30280k.setVisibility(0);
            C8799w2.m34224r().m34228e();
        }
        this.f30292q.m38013d(choiceModel);
        this.f30292q.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: l2 */
    public void mo34573l2() {
        if (this.f30296s.getVisibility() == 8) {
            m35243fc();
            this.f30296s.setVisibility(0);
            this.f30269e1.m158743q("android.permission.RECORD_AUDIO").subscribe(new C9020l());
        }
    }

    /* renamed from: l9 */
    public HashMap<String, String> mo35267l9(JSONArray uids) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uids", uids);
            jSONObject.put(CameraActivity.f86722A, 0);
            jSONObject.put(ChatTableChatsProperty.CHAT_ID, this.f30290p);
            linkedHashMap.put("data", jSONObject.toString());
            return linkedHashMap;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return linkedHashMap;
        }
    }

    /* renamed from: la */
    public final void m35268la() {
        if (this.f30263c) {
            m35096ta();
        } else {
            mo32488j8(this.f30290p);
        }
    }

    /* renamed from: ma */
    public final void m35273ma(EMMessage emMessage, Attachment attachment) {
        if (attachment != null) {
            m35149J8(emMessage, attachment);
        } else {
            m35277na(emMessage);
        }
    }

    /* renamed from: mb */
    public final void m35274mb(Note note) {
        if (note == null) {
            return;
        }
        ArrayList<Note> arrayList = new ArrayList<>();
        arrayList.add(note);
        m35284ob(arrayList);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: n4 */
    public void mo32489n4() {
        new C18585c(this, 10).m73060i(System.currentTimeMillis());
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: n8 */
    public void mo32490n8(String uid) {
        this.f30237K.m33704h(uid);
    }

    /* renamed from: n9 */
    public final int[] m35276n9(boolean isMyAttent, boolean isAttentMe) {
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

    /* renamed from: nb */
    public final void m35278nb(final ArrayList<NoteBook> listSelectedNoteBook) {
        if (listSelectedNoteBook == null || listSelectedNoteBook.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<NoteBook> it = listSelectedNoteBook.iterator();
        while (it.hasNext()) {
            List<Attachment> listM54310f = C14130c.m54310f(this, it.next());
            if (listM54310f != null && !listM54310f.isEmpty()) {
                arrayList.addAll(listM54310f);
            }
        }
        m35217Ya(arrayList);
    }

    /* renamed from: nc */
    public final void m35279nc() {
        JSONObject jSONObject;
        C0139f c0139f = this.f30288o;
        if (c0139f != null && !this.f30299t1 && C8717g0.m33229C0(c0139f.m692d()) == 1 && m35185R9()) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "updateShowRead..");
            this.f30299t1 = true;
            String strM691c = this.f30288o.m691c();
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
                C8768q1.m33733O0(this).m33891l0(this.f30288o.m693e(), jSONObject, new C8986e0());
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: o3 */
    public void mo32491o3(final List<C8559a> tempListMessage) {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.h0
            @Override // java.lang.Runnable
            public final void run() {
                ChattingActivity.m35104x5(this.f33100a, tempListMessage);
            }
        });
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: o5 */
    public ChatRecordManager mo32492o5() {
        return this.f30255Y;
    }

    /* renamed from: o7 */
    public final void m35280o7(String uid, String puid, boolean add, int requestCode) {
        ValidateFriendActivity.m100024t5(this, requestCode, uid, puid, !add);
    }

    /* renamed from: oa */
    public final void m35283oa(EMMessage emMessage, Attachment attachment) {
        this.f30272g.setDisableSelection(true);
        m35265kc(true);
        C8799w2.m34224r().m34226c(this.f30294r, emMessage, attachment);
        mo34254H1(1);
    }

    /* renamed from: ob */
    public final void m35284ob(final ArrayList<Note> listSelectedNote) {
        if (listSelectedNote == null || listSelectedNote.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Note> it = listSelectedNote.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51837a = C13449m.m51837a(this, it.next(), AccountManager.m97946E().m97969F());
            if (attachmentM51837a != null) {
                arrayList.add(attachmentM51837a);
            }
        }
        m35217Ya(arrayList);
    }

    /* renamed from: oc */
    public void mo35285oc() {
        String strM694f;
        if (!this.f30263c) {
            if (TextUtils.isEmpty(this.f30290p)) {
                return;
            }
            ChatCourseInfo chatCourseInfoM33717a = C8761p.m33716b(this).m33717a(this.f30290p);
            String str = this.f30290p;
            this.f30279j1 = str;
            this.f30291p1.m38353d(str).observe(this, new C9033n2(chatCourseInfoM33717a));
            return;
        }
        this.f30271f1.setVisibility(0);
        this.f30273g1.setVisibility(8);
        C6784m.m24775k(this.f30271f1, this.f30225B1);
        this.f30233G.f34656a.setVisibility(8);
        this.f30278j.m34526X9();
        if (m35260jc()) {
            return;
        }
        this.f30266d.setVisibility(8);
        this.f30268e.setVisibility(0);
        C0139f c0139f = this.f30288o;
        if (c0139f == null) {
            this.f30279j1 = "未命名";
            this.f30268e.setText("未命名");
            return;
        }
        int iM33286j0 = C8717g0.m33286j0(c0139f);
        if (m35024N9(this.f30288o)) {
            strM694f = "群聊(" + iM33286j0 + ")";
        } else {
            strM694f = this.f30288o.m694f();
        }
        this.f30279j1 = strM694f;
        this.f30268e.setText(strM694f);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f30256Y0) {
            m35265kc(false);
            this.f30234H.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.e0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f33029a.f30272g.setDisableSelection(false);
                }
            }, 300L);
        } else if (((Boolean) C22775j0.m91366e(this, C22784o.f84163e, Boolean.FALSE)).booleanValue()) {
            C22784o.m91400F(this, this.f30266d);
        } else if (this.f30245R == C10883e.f36857h) {
            startActivity(new Intent(this, (Class<?>) MainTabActivity.class));
        } else {
            super.onBackPressed();
        }
    }

    @Subscribe
    public void onChatInputTextViewChangedEvent(C32542c event) {
        this.f30255Y.m32693i1();
    }

    @Override // com.hyphenate.EMCallBack
    public void onError(int code, String message) {
        if (code == 21) {
            this.f30248U.m33364r1(this);
        } else if (code == 602) {
            this.f30234H.post(new RunnableC9017k1());
        }
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2
    public void onKeyboardShow() {
        if (this.f30278j != null) {
            this.f30234H.postDelayed(new RunnableC9025m(), 50L);
        }
        if (!this.f30255Y.m32656R0() || System.currentTimeMillis() - this.f30252W0 <= 1500) {
            return;
        }
        this.f30255Y.m32641G1(false);
        this.f30255Y.m32694j1();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        if (what == 14720 && message != null) {
            ArrayList<CloudDiskFile1> arrayListM39480g = C10355f0.m39480g(message.getString("value"), AccountManager.m97946E().m97969F());
            if ((arrayListM39480g == null ? 0 : arrayListM39480g.size()) > 10) {
                C6518a.m23606k(this, "选择电脑文件数最多为10").m23623s();
                return true;
            }
            if (arrayListM39480g != null) {
                m35221Za(arrayListM39480g);
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState, PersistableBundle persistentState) {
        super.onRestoreInstanceState(savedInstanceState, persistentState);
        this.f30290p = savedInstanceState.getString("toChatUsername");
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        super.onSaveInstanceState(outState, outPersistentState);
        outState.putString("toChatUsername", this.f30290p);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (this.f30245R != C10883e.f36829M || System.currentTimeMillis() - this.f30252W0 <= 1500 || (totalItemCount - firstVisibleItem) - visibleItemCount >= 5) {
            return;
        }
        this.f30255Y.m32672X0();
        if (this.f30272g.getTranscriptMode() == 0) {
            this.f30272g.setTranscriptMode(1);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        C10217h c10217h = this.f30261b0;
        if (c10217h != null) {
            c10217h.dismiss();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        if (this.f30250V0 == null || this.f30227C0 == null || m35163M9() || m35159L9() || VoiceCallManager.m32820i0() || LessonOnlineManager.m41792q5()) {
            return;
        }
        if (event.values[0] == this.f30250V0.getMaximumRange()) {
            if (this.f30227C0.getMode() != 0) {
                PowerManager.WakeLock wakeLock = f30221t2;
                if (wakeLock != null && wakeLock.isHeld()) {
                    f30221t2.release();
                }
                this.f30227C0.setMode(0);
            }
            this.f30227C0.setSpeakerphoneOn(true);
            return;
        }
        if (C8815z3.m34335t() && this.f30227C0.getMode() != 3) {
            PowerManager.WakeLock wakeLock2 = f30221t2;
            if (wakeLock2 != null && !wakeLock2.isHeld()) {
                f30221t2.acquire();
            }
            this.f30227C0.setMode(3);
            this.f30227C0.setSpeakerphoneOn(false);
            AudioManager audioManager = this.f30227C0;
            audioManager.setStreamVolume(0, audioManager.getStreamMaxVolume(0), 0);
        }
    }

    @Subscribe
    public void onSilentTalk(C32544d event) {
        if (this.f30290p.equals(event.m132445a())) {
            m35214Xb(event.m132446b());
        }
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        if (this.f30226C.isShowing()) {
            try {
                this.f30226C.dismiss();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return super.onTouchEvent(event);
    }

    @Subscribe
    public void onUpdatePersonInfo(C37263h event) {
        if (event == null || event.m153218a() == null || TextUtils.isEmpty(event.m153218a().getUid())) {
            return;
        }
        C9927n c9927n = this.f30292q;
        if (c9927n != null) {
            c9927n.m38019j(event.m153218a());
        }
        String uid = event.m153218a().getUid();
        ContactPersonInfo contactPersonInfo = this.f30286n;
        if (contactPersonInfo == null || !TextUtils.equals(contactPersonInfo.getUid(), uid)) {
            return;
        }
        this.f30286n = event.m153218a();
    }

    /* renamed from: p7 */
    public final void m35286p7(EMMessage emMessage, List<PopupItemButton> listPopupBtn) {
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

    /* renamed from: p9 */
    public final JSONArray m35288p9() {
        List<String> arrayList = new ArrayList<>();
        if (this.f30263c) {
            C0139f c0139f = this.f30288o;
            boolean z11 = false;
            if (c0139f != null) {
                C0139f c0139f2 = new C0139f(c0139f.m692d());
                this.f30288o = c0139f2;
                arrayList = c0139f2.m697i();
                arrayList.addAll(this.f30288o.m689a());
                arrayList.add(this.f30288o.m698j());
                if (this.f30288o.m696h() > arrayList.size()) {
                    C8717g0.m33301o1(this.f30288o.m693e(), true, null);
                } else {
                    z11 = true;
                }
            }
            if (!z11) {
                C6518a.m23606k(this, "获取群聊信息失败！请稍后重试！").m23623s();
                return null;
            }
        } else {
            arrayList.add(AccountManager.m97946E().m97969F().getUid());
            arrayList.add(this.f30290p);
        }
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(m35292q9(it.next()));
            }
            return jSONArray;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: pa */
    public final void m35289pa(boolean isChooseOriginal, List<UriFile> uriFiles) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (UriFile uriFile : uriFiles) {
            if (uriFile.getUri() != null) {
                if (C39260c.m159722o(C39260c.m159710c(uriFile.getName()))) {
                    arrayList.add(uriFile.getUri());
                } else {
                    String strM38217a = C10013f.m38217a(this.f30294r, uriFile.getUri().getPath());
                    if (!TextUtils.isEmpty(strM38217a)) {
                        arrayList2.add(uriFile.getUri());
                        arrayList3.add(strM38217a);
                    }
                }
            }
        }
        m35143I7(arrayList, new C8993f2(arrayList2, arrayList3, isChooseOriginal, uriFiles));
    }

    /* renamed from: pb */
    public final void m35290pb(String data) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        if (this.f30263c) {
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        } else {
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        }
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28100f));
        eMMessageCreateSendMessage.setTo(this.f30290p);
        try {
            eMMessageCreateSendMessage.setAttribute("data", new JSONObject(data));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    @Subscribe
    public void playNextVoice(C32587y0 event) {
        this.f30255Y.m32691g1(event.m132488a());
    }

    /* renamed from: q9 */
    public final JSONObject m35292q9(String uid) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uid", uid);
        return jSONObject;
    }

    /* renamed from: qa */
    public final void m35293qa(final EMMessage emMessage, final Attachment attachment) {
        this.f30234H.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.s0
            @Override // java.lang.Runnable
            public final void run() {
                ChattingActivity.m35073i5(this.f33296a, emMessage, attachment);
            }
        }, 100L);
    }

    /* renamed from: qb */
    public void m35294qb() {
        Intent intent = new Intent(this, (Class<?>) CreateRedPacketFragment.class);
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype(this.f30263c ? "1" : "2");
        redPaperParam.setSid(this.f30290p);
        redPaperParam.setName(this.f30279j1);
        intent.putExtra("attachs", redPaperParam);
        if (this.f30263c) {
            intent.putExtra("emGroupId", this.f30290p);
        } else {
            intent.putExtra("personId", this.f30290p);
        }
        C37442g.m153807e(this, intent, 65346);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: r4 */
    public EMConversation mo32493r4() {
        return this.f30294r;
    }

    /* renamed from: r8 */
    public final void m35297r8(EMMessage emMessage, boolean isBatch) {
        this.f30308y.setVisibility(0);
        C40496a.m164887c().m31224b(new C9039o3(emMessage, isBatch), this.f30246S).mo31205b(new C9034n3());
    }

    /* renamed from: ra */
    public final void m35299ra(EMMessage emMessage, Attachment attachment) {
        if (this.f30263c) {
            C40496a.m164886b().mo31222a(new C8984d3(emMessage)).mo31205b(new C8979c3(emMessage, attachment));
        } else {
            onBackPressed();
        }
    }

    /* renamed from: rb */
    public final void m35300rb(final List<Resource> listSelected) {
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
        m35217Ya(arrayList);
    }

    /* renamed from: sb */
    public final void m35304sb() {
        if (this.f30263c || this.f30255Y == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - C10019i.m38247g(this.f30290p) < 15000) {
            C6518a.m23606k(this, "发送抖一抖消息过于频繁，请稍后重试").m23623s();
            return;
        }
        C10019i.m38251k(this.f30290p, jCurrentTimeMillis);
        String string = getString(C8207R.string.chat_operation_shake);
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.setTo(this.f30290p);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody("[" + string + "]"));
        eMMessageCreateSendMessage.setAttribute(C8560b.f28123q0, true);
        this.f30255Y.m32710y1(eMMessageCreateSendMessage, null, false, new C8992f1());
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: t4 */
    public String mo32494t4(EMMessage emMessage) {
        if (this.f30288o == null) {
            return "";
        }
        MsgReadUsers msgReadUsersM38187j = C10008c0.m38184i().m38187j(emMessage);
        return getString(C8207R.string.has_read) + msgReadUsersM38187j.getReadUserCount() + "/" + msgReadUsersM38187j.size();
    }

    /* renamed from: u7 */
    public final boolean m35307u7(EMMessage emMessage, Attachment attachment) {
        if (attachment == null) {
            return false;
        }
        int attachmentType = attachment.getAttachmentType();
        return attachmentType == 8 || attachmentType == 2;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: u8 */
    public void mo32496u8(final EMMessage curMessage, boolean edit, boolean isReplay) {
        this.f30308y.setVisibility(0);
        C40496a.m164887c().m31224b(new C9040p(curMessage, edit, isReplay), this.f30246S).mo31205b(new C9035o());
        this.f30241O = true;
    }

    /* renamed from: ua */
    public void m35308ua(ChatLiveInfo2 chatLiveInfo) {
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
            m35316wa(strM107913D, null);
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setName(chatLiveInfo.getUserName());
            contactPersonInfo.setPic(chatLiveInfo.getIconUrl());
            return;
        }
        if (C16689r1.m64770b() != 1) {
            C16689r1.m64774f(this);
            return;
        }
        if (liveParams.equals(C16622e.m64612a().m64616c().getLiveParams())) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC9030n());
            customerDialog.show();
        } else {
            try {
                C16622e.m64612a().m64616c().m63987C(liveParams, liveParams.getLiveTitle());
            } catch (LiveException e11) {
                C6335d.m22919d().m23008u().mo22908e(C16669n1.f59435a, (String) null, e11);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateChatList(C32559k0 event) {
        this.f30292q.notifyDataSetChanged();
    }

    @Subscribe(threadMode = ThreadMode.POSTING)
    public void updateUnReadMsgCount(final C32577t0 event) {
        if (event == null) {
            return;
        }
        m35215Y8();
        EMConversation eMConversation = this.f30294r;
        int unreadMsgCount = eMConversation == null ? 0 : eMConversation.getUnreadMsgCount();
        int iM33876f1 = unreadMsgCount == 0 ? C8768q1.m33732N0().m33876f1(this.f30290p) : 0;
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "updateUnRead = " + event.m132480b() + " ;con = " + unreadMsgCount + "=" + iM33876f1);
        m35127Db((event.m132480b() - unreadMsgCount) - iM33876f1);
    }

    /* renamed from: v8 */
    public final EMMessage m35311v8(String text) {
        ChatMessageTip chatMessageTip = new ChatMessageTip();
        chatMessageTip.setMsg(text);
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
        try {
            eMMessageCreateSendMessage.setAttribute(C8560b.f28090a, new JSONObject(C41243d.m166798a().m107913D(chatMessageTip)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        eMMessageCreateSendMessage.setFrom(AccountManager.m97946E().m97969F().getUid());
        eMMessageCreateSendMessage.setTo(this.f30290p);
        eMMessageCreateSendMessage.setChatType(this.f30263c ? EMMessage.ChatType.GroupChat : EMMessage.ChatType.Chat);
        eMMessageCreateSendMessage.setMsgTime(System.currentTimeMillis());
        return eMMessageCreateSendMessage;
    }

    /* renamed from: wa */
    public void m35316wa(String data, String subTitle) {
        try {
            LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(data).toString(), LiveParams.class);
            if (liveParams == null) {
                return;
            }
            if (liveParams.getIsYunShi() == 1) {
                C21727k1.m86033i(this, liveParams, liveParams.getLiveTitle());
            } else {
                C16651j3.m64722p(this, data, subTitle);
                m35128E8();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: x4 */
    public void mo32497x4(View anchor, EMMessage emMessage, final String text) {
        C10217h c10217h = new C10217h(this);
        c10217h.m39036c(C8207R.string.topiclist_code_Copy, new ViewOnClickListenerC8989e3(text));
        c10217h.m39036c(C8207R.string.convert_to_text_hide, new ViewOnClickListenerC8994f3(emMessage));
        c10217h.m39046m();
        c10217h.m39043j(anchor, emMessage.direct() == EMMessage.Direct.RECEIVE);
        C6778g.m24682d().m24684b(c10217h);
    }

    /* renamed from: x7 */
    public final void m35318x7() {
        if (this.f30278j != null && m35154K9()) {
            this.f30278j.m34536ka();
            C6784m.m24779o(this.f30304w, false);
        }
    }

    /* renamed from: xb */
    public final void m35321xb() {
        String strM34527Y9 = this.f30278j.m34527Y9();
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "setCacheMessage..." + strM34527Y9);
        ChatMsgReply chatMsgReplyM34528Z9 = this.f30278j.m34528Z9();
        String strM107913D = chatMsgReplyM34528Z9 != null ? C41243d.m166798a().m107913D(chatMsgReplyM34528Z9) : null;
        m35118Bb(!TextUtils.isEmpty(strM34527Y9));
        if (TextUtils.isEmpty(strM34527Y9) && TextUtils.isEmpty(strM107913D)) {
            m35252i8();
        } else {
            m35325yb(strM34527Y9, strM107913D);
        }
    }

    /* renamed from: y7 */
    public final boolean m35322y7(EMMessage emMessage) {
        C0139f c0139f = this.f30288o;
        if (c0139f != null && emMessage != null) {
            String strM698j = c0139f.m698j();
            List<String> listM689a = this.f30288o.m689a();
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

    /* renamed from: y8 */
    public final EMMessage m35323y8(Attachment attachment) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody("欢迎使用");
        try {
            eMMessageCreateSendMessage.setAttribute("attachment", new JSONObject(C41243d.m166798a().m107913D(attachment)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        eMMessageCreateSendMessage.setFrom(AccountManager.m97946E().m97969F().getUid());
        eMMessageCreateSendMessage.setTo(this.f30290p);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        eMMessageCreateSendMessage.setMsgTime(System.currentTimeMillis());
        return eMMessageCreateSendMessage;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9993y3, com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: z1 */
    public void mo32498z1(boolean show) {
        if (show) {
            this.f30270f.setVisibility(0);
        } else {
            this.f30270f.setVisibility(8);
        }
    }

    /* renamed from: z8 */
    public final void m35326z8(boolean isBatch, String text) {
        if (isBatch) {
            m35305t8(text);
        } else {
            m35281o8(text);
        }
    }

    /* renamed from: z9 */
    public final void m35327z9() {
        List<String> listM33357b0 = this.f30248U.m33357b0(this.f30290p);
        this.f30238L = listM33357b0;
        if (listM33357b0 == null || listM33357b0.isEmpty()) {
            return;
        }
        this.f30248U.m33350V(this.f30290p);
        this.f30274h.setVisibility(0);
        this.f30274h.setOnClickListener(this);
        this.f30222A.setVisibility(8);
        this.f30276i.setVisibility(8);
        this.f30274h.setText(getString(C8207R.string.n_at_me, Integer.valueOf(this.f30238L.size())));
    }

    /* renamed from: B9 */
    private void m35000B9() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "initGroup..");
        String stringExtra = getIntent().getStringExtra("imGroupName");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f30263c = true;
            EMGroup eMGroupM33298n0 = C8717g0.m33298n0(stringExtra);
            if (eMGroupM33298n0 != null) {
                mo35270lc(eMGroupM33298n0);
                m35192Sb();
                return;
            } else {
                this.f30290p = stringExtra;
                mo35212X9(stringExtra);
                return;
            }
        }
        this.f30263c = false;
    }

    /* renamed from: Oa */
    public static void m35026Oa(Context context, EMMessage emMessage) {
        if (emMessage.getChatType() != EMMessage.ChatType.GroupChat) {
            return;
        }
        C8794v2.m34189q(context).m34200u(emMessage);
    }

    /* renamed from: Zb */
    public static void m35047Zb(Context context, Intent args) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "start Intent ");
        C8104e.m30969l().m30977j(ChattingActivity.class);
        Intent intent = new Intent(context, (Class<?>) ChattingActivity.class);
        intent.putExtras(args);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: ac */
    public static boolean m35050ac(Context context, String chatId) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "start chatId = " + chatId);
        Intent intent = new Intent(context, (Class<?>) ChattingActivity.class);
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

    /* renamed from: bc */
    public static void m35053bc(Context context, String chatId) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "startGroupChat chatId = " + chatId);
        Intent intent = new Intent(context, (Class<?>) ChattingActivity.class);
        intent.putExtra("imGroupName", chatId);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m35054c5(ChattingActivity chattingActivity, C38875b c38875b) {
        chattingActivity.getClass();
        if (c38875b.f141759b) {
            if (C22672a.m90856a(chattingActivity)) {
                chattingActivity.m35173P7();
                return;
            }
            if (C22672a.m90858c(chattingActivity)) {
                C6518a.m23606k(chattingActivity, "建议开启高精度位置信息服务").m23623s();
                chattingActivity.m35173P7();
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(chattingActivity);
            customerDialog.m24858C("请开启位置信息服务，开启后如果依然无法定位，请检查位置信息服务为高精度模式后重试");
            customerDialog.m24867L(R.string.ok, chattingActivity.new DialogInterfaceOnClickListenerC9084y1());
            customerDialog.m24862G(R.string.cancel, chattingActivity.new DialogInterfaceOnClickListenerC9088z1());
            customerDialog.setCanceledOnTouchOutside(false);
            customerDialog.setCancelable(false);
            customerDialog.show();
            return;
        }
        if (c38875b.f141760c) {
            chattingActivity.m35187Rb();
        } else {
            chattingActivity.m35187Rb();
        }
    }

    /* renamed from: d9 */
    public static String m35058d9(EMMessage emMessage) {
        Map<String, Object> mapExt = emMessage.ext();
        if (mapExt != null && !mapExt.isEmpty()) {
            return C41243d.m166798a().m107913D(mapExt);
        }
        return null;
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m35059e5(ChattingActivity chattingActivity, C38875b c38875b) {
        chattingActivity.getClass();
        if (c38875b.f141759b) {
            JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
            c13697b.m52633h(9).m52632g(10100);
            if (VoiceCallManager.m32820i0()) {
                c13697b.m52641p(257);
                c13697b.m52640o("正在语音通话，请稍后再试");
            }
            if (chattingActivity.m35154K9()) {
                c13697b.m52641p(257);
            }
            c13697b.m52639n(JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR.ordinal());
            JCameraActivity.m58700j6(chattingActivity, c13697b.m52626a(), 65313);
            return;
        }
        C6518a.m23605j(chattingActivity, C8207R.string.public_permission_camera).m23623s();
    }

    /* renamed from: f5 */
    public static /* synthetic */ void m35063f5(ChattingActivity chattingActivity, InterfaceC0113c interfaceC0113c, ResponseResult responseResult) {
        chattingActivity.getClass();
        if (responseResult.getResult() == 1) {
            try {
                AttentionState attentionState = (AttentionState) responseResult.getData();
                chattingActivity.f30285m1 = attentionState.isFollower();
                chattingActivity.f30287n1 = attentionState.isFollowed();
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

    /* renamed from: f9 */
    public static String m35065f9(EMMessage emMessage) {
        EMMessageBody body = emMessage.getBody();
        if (body instanceof EMFileMessageBody) {
            return ((EMFileMessageBody) body).getRemoteUrl();
        }
        return null;
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m35066g5(ChattingActivity chattingActivity, View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        chattingActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C8717g0.m33312u0(chattingActivity).m33371w1();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: g8 */
    private void m35069g8() {
        if (C16621d3.m64609c()) {
            C6518a.m23606k(this, "正在直播请稍后再试").m23623s();
        } else {
            this.f30269e1.m158743q("android.permission.RECORD_AUDIO").subscribe(new C9065u());
        }
    }

    /* renamed from: h5 */
    public static /* synthetic */ void m35071h5(ChattingActivity chattingActivity, View view) {
        chattingActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (C33147g.m134602c(view)) {
            NBSActionInstrumentation.onClickEventExit();
        } else {
            chattingActivity.m35268la();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m35073i5(ChattingActivity chattingActivity, EMMessage eMMessage, Attachment attachment) {
        chattingActivity.getClass();
        if (!C26119y.m106919e0(chattingActivity)) {
            if (chattingActivity.f30263c && C8717g0.m33290k1(chattingActivity.f30288o.m692d()) && !chattingActivity.mo35180Q9()) {
                return;
            }
            chattingActivity.f30278j.m34516Oa(chattingActivity.m35257j9(eMMessage, attachment), chattingActivity.f30263c);
        }
    }

    private void injectViews() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "injectViews..");
        this.f30271f1 = (ViewGroup) view(C8207R.id.vgTitle1);
        this.f30295r1 = view(C8207R.id.soft_keyboard_status_layout);
        this.f30273g1 = (ViewGroup) view(C8207R.id.vgTitle2);
        this.f30266d = (TextView) view(C8207R.id.tvTitle);
        this.f30268e = (AutoSizeTextView) view(C8207R.id.tvTitle2);
        this.f30275h1 = (TextView) view(C8207R.id.tvTitle3);
        this.f30277i1 = (TextView) view(C8207R.id.tvTitle4);
        Button button = (Button) view(C8207R.id.btnRight);
        this.f30304w = button;
        button.setContentDescription("菜单按钮");
        this.f30306x = (Button) view(C8207R.id.btnRight2);
        this.f30268e.setAutoSizeEnable(true);
        this.f30222A = (TextView) view(C8207R.id.tvNewMsgCount);
        this.f30270f = (TextView) view(C8207R.id.tv_no_message_tip);
        this.f30274h = (TextView) view(C8207R.id.tvAtMe);
        this.f30276i = (TextView) view(C8207R.id.tvPublic);
        this.f30272g = (ChatRecordListView) view(C8207R.id.lv_chat_his);
        this.f30282l = (Button) view(C8207R.id.btnLeft);
        this.f30284m = (TextView) view(C8207R.id.tvLeftCount);
        this.f30282l.setContentDescription("返回按钮");
        this.f30296s = (VoiceRcdWindow) view(C8207R.id.window_voice_rcd);
        this.f30229D = view(C8207R.id.vMask);
        this.f30258Z0 = (ViewGroup) findViewById(C8207R.id.vgBatchEdit);
        this.f30260a1 = (TextView) findViewById(C8207R.id.btnForward);
        this.f30262b1 = (TextView) findViewById(C8207R.id.btnDelete);
        this.f30265c1 = (TextView) findViewById(C8207R.id.btnCopy);
        this.f30280k = (ViewGroup) findViewById(C8207R.id.fl_footer);
        ScreenCastController screenCastController = (ScreenCastController) findViewById(C8207R.id.screen_control);
        this.f30267d1 = screenCastController;
        screenCastController.setVisibility(8);
        this.f30282l.setVisibility(0);
        this.f30282l.setOnClickListener(this);
        this.f30260a1.setOnClickListener(this);
        this.f30262b1.setOnClickListener(this);
        this.f30265c1.setOnClickListener(this);
        this.f30272g.setOnTouchListener(new ViewOnTouchListenerC9021l0());
        this.f30272g.m38492a();
        this.f30272g.setOnRefreshListener(new C9026m0());
        View view = new View(this);
        view.setLayoutParams(new AbsListView.LayoutParams(-1, (int) C6514d.m23592a(this, 10.0f)));
        this.f30272g.addFooterView(view);
        this.f30226C = new C9874d4(this);
        View viewFindViewById = findViewById(C8207R.id.vLiveHeader);
        View viewFindViewById2 = findViewById(C8207R.id.vNotLogin);
        this.f30231E = viewFindViewById2;
        viewFindViewById2.findViewById(C8207R.id.tv_reLogin).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                ChattingActivity.m35066g5(this.f33187a, view2);
            }
        });
        m35123D7();
        this.f30232F = new C10234p0(viewFindViewById);
        C10236q0 c10236q0 = new C10236q0(findViewById(C8207R.id.vRiskHeader));
        this.f30233G = c10236q0;
        c10236q0.f34656a.setVisibility(8);
        this.f30308y = findViewById(C8207R.id.viewLoading);
        this.f30310z = findViewById(C8207R.id.viewLoading2);
        View viewFindViewById3 = findViewById(C8207R.id.view_voice_cover);
        this.f30281k1 = viewFindViewById3;
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChattingActivity.m35088q5(this.f33199a, view2);
            }
        });
    }

    /* renamed from: j5 */
    public static /* synthetic */ void m35076j5(ChattingActivity chattingActivity, String str) {
        chattingActivity.getClass();
        if (C26119y.m106919e0(chattingActivity)) {
            return;
        }
        chattingActivity.m35137Ga(str);
    }

    /* renamed from: l5 */
    public static /* synthetic */ void m35081l5(ChattingActivity chattingActivity, File file) {
        chattingActivity.getClass();
        if (file != null) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "gotoYunPanSelectImg finish");
            chattingActivity.m35242fb(file, true);
        } else {
            C6335d.m22919d().m23008u().mo22907e("ChattingActivity", "gotoYunPanSelectImg error");
        }
    }

    /* renamed from: n5 */
    public static /* synthetic */ void m35084n5(ChattingActivity chattingActivity, Boolean bool) {
        chattingActivity.getClass();
        try {
            if (bool.booleanValue()) {
                C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "checkShake...");
                chattingActivity.m35207Vb(1000L);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: q5 */
    public static /* synthetic */ void m35088q5(ChattingActivity chattingActivity, View view) {
        chattingActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        chattingActivity.f30278j.m34520R9();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: t5 */
    public static /* synthetic */ Object m35093t5(ChattingActivity chattingActivity, EMConversation eMConversation) {
        chattingActivity.getClass();
        int unreadMsgCount = eMConversation.getUnreadMsgCount();
        chattingActivity.f30254X0 += unreadMsgCount;
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", chattingActivity.f30254X0 + "；markAllMsgRead  = " + unreadMsgCount);
        chattingActivity.f30240N.m33864Z1(eMConversation, chattingActivity.f30254X0);
        if (unreadMsgCount > 0) {
            eMConversation.markAllMessagesAsRead();
        }
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", eMConversation.conversationId() + " onPause = markAllMessagesAsRead = " + eMConversation.getUnreadMsgCount() + "; con = " + chattingActivity.f30294r);
        chattingActivity.f30254X0 = 0;
        C8768q1.m33732N0().m33809H(eMConversation.conversationId(), false);
        EventBus.getDefault().post(new C32561l0());
        return null;
    }

    /* renamed from: u5 */
    public static /* synthetic */ void m35097u5(ChattingActivity chattingActivity, List list) {
        chattingActivity.getClass();
        if (list != null) {
            for (Object obj : list) {
                if (obj instanceof CloudDiskFile1) {
                    chattingActivity.m35124D8((CloudDiskFile1) obj);
                }
            }
        }
    }

    /* renamed from: u9 */
    private void m35099u9() {
        if (m35154K9()) {
            m35312v9();
            return;
        }
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(20);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setResourceFolderSelectable(true);
        cloudSelectRules.setChooseSuKe(1);
        cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C9060t());
    }

    /* renamed from: v5 */
    public static /* synthetic */ void m35100v5(ChattingActivity chattingActivity, Boolean bool) {
        chattingActivity.getClass();
        if (bool.booleanValue()) {
            chattingActivity.m35182Qb();
        } else {
            C6518a.m23605j(chattingActivity, C8207R.string.public_permission_external_storage_failed).m23623s();
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: A7 */
    public boolean mo32469A7() {
        C0134a c0134aM38195g = C10009d.m38194h().m38195g(this.f30290p);
        if (c0134aM38195g == null) {
            return false;
        }
        return c0134aM38195g.m653k();
    }

    /* renamed from: Ba */
    public void m35117Ba(String url, String title, int requestCode) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "openUrl..");
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        if (!TextUtils.isEmpty(title)) {
            webViewerParams.setTitle(title);
        }
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, requestCode);
    }

    /* renamed from: Bb */
    public final void m35118Bb(final boolean hasDraft) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "setInitMessage..hasDraft = " + hasDraft);
        if (!this.f30263c && this.f30294r != null) {
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.ui.g0
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return ChattingActivity.m35091s5(this.f33092a, hasDraft);
                }
            }).execute();
        }
    }

    /* renamed from: C8 */
    public final void m35119C8() {
        C40496a.m164887c().m31224b(new C9036o0(), this.f30246S).mo31205b(new C9031n0());
    }

    /* renamed from: Cb */
    public void m35122Cb(long time) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "setLastRecentImageTime..time = " + time);
        SharedPreferences.Editor editorEdit = getSharedPreferences("recent_picture", 0).edit();
        editorEdit.putLong("last_picture_time", time);
        editorEdit.commit();
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: D2 */
    public void mo32471D2(View anchor, final EMMessage emMessage, final Attachment attachment) {
        boolean z11;
        boolean booleanAttribute;
        int i11;
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "popupToobar..");
        if (this.f30256Y0) {
            return;
        }
        C10217h c10217h = this.f30261b0;
        if (c10217h != null && c10217h.isShowing() && TextUtils.equals(emMessage.getMsgId(), this.f30261b0.m39037d())) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "popupToobar..isShow");
            return;
        }
        this.f30278j.m34529aa();
        C10217h c10217h2 = new C10217h(this);
        m35116B8();
        this.f30261b0 = c10217h2;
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
        if (!C39327a.f143039q) {
            if ((attachment != null && (attachment.getAtt_clouddisk() != null || attachment.getAtt_cloudFolder() != null || attachment.getAtt_video() != null || attachment.getAtt_voice() != null)) || type == EMMessage.Type.IMAGE || type == EMMessage.Type.VOICE) {
                arrayList.add(PopupItemButton.BUTTON_SAVE_TO_CLOUD);
            }
        } else if (type == EMMessage.Type.IMAGE) {
            arrayList.add(PopupItemButton.BUTTON_SAVE_TO_CLOUD);
        }
        int iM35282o9 = m35282o9(emMessage.getMsgId());
        if (type == EMMessage.Type.VOICE && emMessage.status() == EMMessage.Status.SUCCESS) {
            EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) emMessage.getBody();
            if (iM35282o9 == 0 && !m35195T9(emMessage) && eMVoiceMessageBody.getLength() <= 60) {
                arrayList.add(PopupItemButton.BUTTON_TO_TEXT);
            }
        }
        if (type == EMMessage.Type.TXT && attachment == null) {
            String stringAttribute = emMessage.getStringAttribute("expression_id", "");
            booleanAttribute = emMessage.getBooleanAttribute(C8560b.f28094c, false);
            if (TextUtils.isEmpty(stringAttribute) && !booleanAttribute) {
                arrayList.add(PopupItemButton.BUTTON_COPY);
                if (!z11) {
                    arrayList.add(PopupItemButton.BUTTON_TODO);
                }
                arrayList.add(PopupItemButton.BUTTON_FORWARD);
            }
        } else {
            if (m35195T9(emMessage)) {
                arrayList.add(PopupItemButton.BUTTON_COPY);
                arrayList.add(PopupItemButton.BUTTON_TODO);
                arrayList.add(PopupItemButton.BUTTON_FORWARD);
            } else {
                if (m35296r7(emMessage, attachment)) {
                    arrayList.add(PopupItemButton.BUTTON_COPY);
                }
                if (m35307u7(emMessage, attachment) && !z11) {
                    arrayList.add(PopupItemButton.BUTTON_TODO);
                }
                if (m35310v7(emMessage, attachment)) {
                    arrayList.add(PopupItemButton.BUTTON_FORWARD);
                }
            }
            booleanAttribute = false;
        }
        m35286p7(emMessage, arrayList);
        if ((emMessage.direct() == EMMessage.Direct.SEND || mo35180Q9() || m35322y7(emMessage)) && !booleanAttribute && emMessage.status() == EMMessage.Status.SUCCESS && (attachment == null || attachment.getAttachmentType() != 19)) {
            arrayList.add(PopupItemButton.BUTTON_WITHDRAW);
        }
        m35139H8(arrayList);
        arrayList.add(PopupItemButton.BUTTON_DELETE);
        if (type == EMMessage.Type.IMAGE && emMessage.getLongAttribute("gifFileSize", 0L) <= 0) {
            arrayList.add(PopupItemButton.BUTTON_EDIT);
        }
        if (arrayList.contains(PopupItemButton.BUTTON_FORWARD)) {
            arrayList.add(PopupItemButton.BUTTON_MULTI_SELECT);
        }
        if (this.f30263c && !TextUtils.equals(emMessage.getFrom(), AccountManager.m97946E().m97969F().getUid()) && !z11) {
            arrayList.add(PopupItemButton.BUTTON_REPLY_PERSON);
        }
        if (emMessage.direct() == EMMessage.Direct.RECEIVE && C17351f.m67366b(attachment)) {
            arrayList.add(PopupItemButton.BUTTON_REPORT);
        }
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            switch (C9086z.f30520b[arrayList.get(i12).ordinal()]) {
                case 1:
                    c10217h2.m39036c(C8207R.string.topiclist_code_Copy, new ViewOnClickListenerC9043p2(emMessage, attachment));
                    break;
                case 2:
                    c10217h2.m39036c(C8207R.string.message_to_do, new ViewOnClickListenerC9048q2(emMessage, attachment));
                    break;
                case 3:
                    c10217h2.m39036c(C8207R.string.save_to_cloud_short, new ViewOnClickListenerC9053r2(emMessage, attachment));
                    break;
                case 4:
                    c10217h2.m39036c(C8207R.string.grouplist_forward, new ViewOnClickListenerC9058s2(z11, emMessage, attachment));
                    break;
                case 5:
                    c10217h2.m39036c(C8207R.string.common_menu_delete, new ViewOnClickListenerC9063t2(emMessage));
                    break;
                case 6:
                    c10217h2.m39036c(C8207R.string.message_notice_recall, new ViewOnClickListenerC9068u2(emMessage));
                    break;
                case 7:
                    if (iM35282o9 == 1) {
                        i11 = C8207R.string.convert_to_text_hide;
                    } else {
                        i11 = C8207R.string.convert_to_text;
                    }
                    c10217h2.m39036c(i11, new ViewOnClickListenerC9073v2(emMessage));
                    break;
                case 8:
                    c10217h2.m39036c(C8207R.string.edit, new ViewOnClickListenerC9081x2(emMessage));
                    break;
                case 9:
                    c10217h2.m39036c(C8207R.string.multi_select, new ViewOnClickListenerC9085y2(emMessage, attachment));
                    break;
                case 10:
                    c10217h2.m39036c(C8207R.string.pcenter_letter_reply, new ViewOnClickListenerC9089z2(emMessage, attachment));
                    break;
                case 11:
                    c10217h2.m39036c(C8207R.string.message_tip_reply_person, new ViewOnClickListenerC8969a3(emMessage, attachment));
                    break;
                case 12:
                    c10217h2.m39036c(C8207R.string.topic_Report, new ViewOnClickListenerC8974b3(attachment));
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

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: D4 */
    public C9922m mo29751D4() {
        if (m35154K9()) {
            return new C9922m(PageType.CHAT_AI, null);
        }
        return new C9922m(PageType.CHAT_ACTIVITY, null);
    }

    /* renamed from: D7 */
    public void m35123D7() {
        if (C8717g0.m33312u0(this).m33351V0()) {
            C6784m.m24778n(this.f30231E, 0);
        } else {
            C6784m.m24778n(this.f30231E, 8);
        }
    }

    /* renamed from: Da */
    public final void m35126Da(boolean isMyAttent, boolean isAttentMe) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "postCallToAttentionState = " + isMyAttent + "_" + isAttentMe);
        int[] iArrM35276n9 = m35276n9(isMyAttent, isAttentMe);
        int i11 = iArrM35276n9[0];
        int i12 = iArrM35276n9[1];
        C6784m.m24779o(this.f30308y, true);
        m35205V9(new C9067u1(i11, i12, isMyAttent, isAttentMe));
    }

    /* renamed from: E9 */
    public void mo35129E9() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "initLiveData..");
        this.f30232F.f34652a.setVisibility(8);
        String str = this.f30290p;
        if (!this.f30263c || C10010d0.f33492a.contains(str)) {
            return;
        }
        this.f30247T.m34129i(str, new C8976c0());
    }

    /* renamed from: F8 */
    public final void m35131F8() throws IllegalStateException, Resources.NotFoundException {
        int iM97455l;
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "endRecord..");
        this.f30227C0.abandonAudioFocus(null);
        this.f30244Q.removeMessages(9);
        this.f30244Q.removeMessages(10);
        this.f30296s.setVisibility(8);
        this.f30278j.m34523U9();
        if (this.f30296s.m38934b()) {
            this.f30302v.m97448c();
        } else {
            try {
                iM97455l = this.f30302v.m97455l();
            } catch (Exception e11) {
                e11.printStackTrace();
                iM97455l = 0;
            }
            String string = getResources().getString(C8207R.string.recording_without_permission);
            String string2 = getResources().getString(C8207R.string.the_recording_time_is_too_short);
            getResources().getString(C8207R.string.send_failure_please);
            if (iM97455l > 0) {
                m35317wb(this.f30302v.m97450g(this), Integer.toString(iM97455l));
            } else if (iM97455l == 401) {
                C6518a.m23606k(getApplicationContext(), string).m23623s();
            } else {
                C6518a.m23606k(getApplicationContext(), string2).m23623s();
            }
        }
        this.f30296s.setCancelRecord(false);
    }

    /* renamed from: F9 */
    public final boolean m35132F9() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "initPersonInfo..");
        if (this.f30263c) {
            return true;
        }
        m35214Xb(false);
        Intent intent = getIntent();
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) intent.getParcelableExtra("personInfo");
        this.f30286n = contactPersonInfo;
        if (contactPersonInfo == null) {
            String stringExtra = intent.getStringExtra("imUsername");
            if (TextUtils.isEmpty(stringExtra)) {
                C6518a.m23606k(getApplicationContext(), "获取好友账号失败！").m23623s();
                finish();
                return false;
            }
            this.f30291p1.m38353d(stringExtra).observe(this, new C9011j0(intent, stringExtra));
            this.f30290p = stringExtra;
        } else {
            m35192Sb();
            this.f30290p = this.f30286n.getUid();
        }
        m35200U9();
        mo35285oc();
        return true;
    }

    /* renamed from: Fa */
    public void m35133Fa() {
        if (C26119y.m106919e0(this)) {
            return;
        }
        if (this.f30272g.m38498g()) {
            this.f30234H.post(new RunnableC9022l1());
        }
        this.f30255Y.m32692h1();
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: G8 */
    public void mo32722G8(C8775r3.n videoInfo) {
        if (TextUtils.isEmpty(videoInfo.m33997g())) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onUploadStart...");
            EMMessage eMMessageCreateTxtSendMessage = EMMessage.createTxtSendMessage("[视频]", this.f30290p);
            eMMessageCreateTxtSendMessage.setAttribute("temp_video_path", videoInfo.m33996f());
            eMMessageCreateTxtSendMessage.setAttribute("to_chat", this.f30290p);
            C8717g0.m33237I0(eMMessageCreateTxtSendMessage);
            videoInfo.m34009s(eMMessageCreateTxtSendMessage.getMsgId());
            this.f30255Y.m32693i1();
        }
    }

    /* renamed from: Ga */
    public final void m35137Ga(String msgId) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "refreshUnReadItem.." + msgId);
        C40496a.m164887c().mo31222a(new C9066u0(msgId)).execute();
    }

    /* renamed from: H9 */
    public final void m35140H9() {
        C40496a.m164887c().m31224b(new C8971b0(), this.f30246S).mo31205b(new C8966a0());
    }

    /* renamed from: Jb */
    public final void m35152Jb(GroupChatInfo groupChatInfo) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "showCommonGroupTitle...");
        if (groupChatInfo == null) {
            return;
        }
        this.f30268e.setText(groupChatInfo.getCircleName());
        m35165Mb();
    }

    /* renamed from: L7 */
    public void m35157L7() {
        JSONArray jSONArrayM35288p9 = m35288p9();
        if (jSONArrayM35288p9 != null && jSONArrayM35288p9.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m87271u0(this));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35267l9(jSONArrayM35288p9));
            Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65320);
        }
    }

    /* renamed from: L9 */
    public final boolean m35159L9() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null && 2 == defaultAdapter.getProfileConnectionState(1)) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: M5 */
    public void mo32474M5() {
        m35116B8();
    }

    /* renamed from: M7 */
    public void m35162M7() {
        C14123t.m54263b().m54276n(this.f30223A1);
        C14123t.m54264f(this);
    }

    /* renamed from: Mb */
    public final void m35165Mb() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "showJobHuntView...");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8623i(C8207R.string.tag_community_chat, C8207R.drawable.ic_chat_footer_type_group));
        ChatFooterFragment chatFooterFragment = this.f30278j;
        if (chatFooterFragment != null) {
            chatFooterFragment.m34550ya(arrayList);
        }
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: N5 */
    public void mo32723N5(C8775r3.n videoInfo, String errorMsg) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onUploadFail...");
        if (!C26119y.m106919e0(this) && !TextUtils.isEmpty(errorMsg)) {
            C6518a.m23606k(this, errorMsg).m23623s();
        }
    }

    /* renamed from: N7 */
    public void m35166N7() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this);
        } else if (VoiceCallManager.m32820i0()) {
            C6518a.m23606k(this, "正在语音通话，请稍后再试").m23623s();
        } else {
            C16651j3.m64724r(this, "0", "1", this.f30290p, true, 65320);
        }
    }

    /* renamed from: Na */
    public void m35168Na(final String name, final String imUsername, final String avatarUrl) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "saveContactPerson..");
        C40496a.m164887c().m31224b(new C9016k0(name, imUsername, avatarUrl), this.f30246S).execute();
    }

    /* renamed from: O7 */
    public void m35170O7() {
        int i11;
        int i12;
        AlbumSelector.C7438b c7438bM27593c = AlbumSelector.m27593c();
        if (m35154K9()) {
            i11 = 0;
        } else {
            i11 = 2;
        }
        AlbumSelector.C7438b c7438bM27601d = c7438bM27593c.m27601d(i11);
        if (m35154K9()) {
            i12 = 1;
        } else {
            i12 = 20;
        }
        c7438bM27601d.m27604g(i12).m27605h(true).m27606i(AlbumSelector.UriMode.MEDIA).m27609l(this, 65314);
        C41939h.m169691c().m169698j();
    }

    /* renamed from: Ob */
    public final void m35172Ob(GroupChatInfo groupChatInfo) {
        String circleName;
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "showJobHuntGroupTitle...");
        this.f30266d.setVisibility(8);
        this.f30268e.setVisibility(0);
        if (groupChatInfo == null) {
            circleName = "";
        } else {
            circleName = groupChatInfo.getCircleName();
        }
        this.f30279j1 = circleName;
        this.f30268e.setText(circleName);
    }

    /* renamed from: P9 */
    public boolean m35175P9(EMMessage emMessage) {
        if (TextUtils.equals(this.f30290p, C8717g0.m33271e0(emMessage))) {
            return true;
        }
        return false;
    }

    /* renamed from: Pb */
    public final void m35177Pb() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "showJobHuntView...");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8623i(C8207R.string.topic_job_hunt, C8207R.drawable.ic_topic_job_hunt));
        arrayList.add(new C8623i(C8207R.string.topic_study_community, C8207R.drawable.ic_topic_study_community));
        ChatFooterFragment chatFooterFragment = this.f30278j;
        if (chatFooterFragment != null) {
            chatFooterFragment.m34550ya(arrayList);
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: Q5 */
    public boolean mo32476Q5() {
        return mo35180Q9();
    }

    /* renamed from: Qa */
    public void mo35181Qa(String data) {
        if (m35171O9()) {
            C22775j0.m91371j(this, "sp_live_imgroup_id", this.f30290p);
        } else {
            C22775j0.m91371j(this, "sp_live_chat_id", this.f30290p);
        }
        C22775j0.m91371j(this, "sp_live_info", data);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: R1 */
    public void mo32477R1(final String msgId) {
        if (EMClient.getInstance().chatManager().getMessage(msgId) == null) {
            return;
        }
        m31657U4();
        this.f30234H.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.r0
            @Override // java.lang.Runnable
            public final void run() {
                ChattingActivity.m35076j5(this.f33281a, msgId);
            }
        }, 100L);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: R4 */
    public void mo32478R4() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "hiddenToUnReadView..");
        this.f30222A.setVisibility(8);
    }

    /* renamed from: Sa */
    public final void m35191Sa(EMMessage emMessage) {
        if (emMessage.getType() == EMMessage.Type.IMAGE) {
            m35176Pa(emMessage);
        } else if (emMessage.getType() == EMMessage.Type.VOICE) {
            m35206Va(emMessage);
        }
    }

    /* renamed from: Sb */
    public void m35192Sb() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "showRightBtn..");
        if (m35154K9()) {
            C6784m.m24779o(this.f30304w, false);
        } else {
            this.f30304w.setVisibility(0);
        }
    }

    /* renamed from: T9 */
    public final boolean m35195T9(EMMessage emMessage) {
        if (emMessage.getType() != EMMessage.Type.VOICE || emMessage.getStringAttribute("voiceToText", null) == null) {
            return false;
        }
        return true;
    }

    /* renamed from: Tb */
    public final void m35197Tb(String pos) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", pos + " = nowTime = " + (System.currentTimeMillis() - this.f30293q1));
    }

    /* renamed from: U7 */
    public void m35198U7() {
        JSONArray jSONArrayM35288p9 = m35288p9();
        if (jSONArrayM35288p9 != null && jSONArrayM35288p9.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m87346z0(this, 1));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35267l9(jSONArrayM35288p9));
            Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65320);
        }
    }

    /* renamed from: V7 */
    public void m35203V7() {
        JSONArray jSONArrayM35288p9 = m35288p9();
        if (jSONArrayM35288p9 != null && jSONArrayM35288p9.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86596A0(this, 1));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35267l9(jSONArrayM35288p9));
            Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65320);
        }
    }

    /* renamed from: V8 */
    public final String m35204V8() {
        ClipData clipDataM133246d = C32778a.m133243c(this).m133246d();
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

    /* renamed from: V9 */
    public final void m35205V9(final InterfaceC0113c callBack) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "loadAttentState..");
        ContactPersonInfo contactPersonInfo = this.f30286n;
        if (contactPersonInfo != null && !TextUtils.isEmpty(contactPersonInfo.getUid())) {
            Account account = new Account();
            account.setUid(this.f30286n.getUid());
            new C16823a().m65151a(this, account, new C16823a.b() { // from class: com.chaoxing.mobile.chat.ui.p0
                @Override // com.chaoxing.mobile.login.personalInfo.C16823a.b
                /* renamed from: a */
                public final void mo37986a(ResponseResult responseResult) {
                    ChattingActivity.m35063f5(this.f33227a, callBack, responseResult);
                }
            });
        } else if (callBack != null) {
            callBack.mo575a(-1, "personInfo is null");
        }
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: W3 */
    public void mo32724W3(C8775r3.n videoInfo, Attachment attachment) {
        TextUtils.isEmpty(videoInfo.m33997g());
    }

    /* renamed from: W9 */
    public final void m35208W9(final EMMessage emMessage) {
        String localUrl = ((EMVoiceMessageBody) emMessage.getBody()).getLocalUrl();
        File file = new File(localUrl);
        if (file.exists() && file.isFile()) {
            String msgId = emMessage.getMsgId();
            VoiceToTextCacheBean voiceToTextCacheBean = new VoiceToTextCacheBean();
            voiceToTextCacheBean.setId(msgId);
            voiceToTextCacheBean.setShowStatus(2);
            this.f30292q.notifyDataSetChanged();
            C10026l0.m38287g().mo38185a(msgId, voiceToTextCacheBean);
            C8815z3.m34330o(this, this, localUrl, new C9019k3(msgId, emMessage));
            return;
        }
        C6518a.m23606k(this, "操作失败,请稍候重试").m23623s();
        C40496a.m164887c().m31224b(new C9029m3(emMessage), this.f30246S).mo31205b(new C9024l3());
    }

    /* renamed from: X7 */
    public void m35211X7() {
        Intent intentM84911qa = ResourceSelectorFragment.m84911qa(this);
        if (intentM84911qa != null) {
            startActivityForResult(intentM84911qa, 65319);
        }
        C21592x.m85366d().m85374i(this.f30311z1);
    }

    /* renamed from: X9 */
    public void mo35212X9(final String groupId) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "loadGroupDetail.." + groupId);
        m35216Y9(groupId, false);
    }

    /* renamed from: Y8 */
    public final EMConversation m35215Y8() {
        if (EMClient.getInstance().isSdkInited()) {
            this.f30294r = EMClient.getInstance().chatManager().getConversation(this.f30290p);
        }
        return this.f30294r;
    }

    /* renamed from: Y9 */
    public void m35216Y9(final String groupId, boolean refreshMember) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "loadGroupDetail.." + groupId + ";refreshMember = " + refreshMember);
        int[] iArr = {0};
        C40496a.m164887c().m31224b(new C9001h0(groupId, refreshMember, iArr), this.f30246S).mo31205b(new C8996g0(iArr, groupId));
    }

    /* renamed from: Yb */
    public void m35218Yb(final boolean silent, long delayedTime) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "silentTalk...= " + silent);
        this.f30234H.postDelayed(new RunnableC9047q1(silent), delayedTime);
    }

    /* renamed from: Z7 */
    public void m35219Z7() {
        JSONArray jSONArrayM35288p9 = m35288p9();
        if (jSONArrayM35288p9 != null && jSONArrayM35288p9.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86641D0(this, 1));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35267l9(jSONArrayM35288p9));
            Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65320);
        }
    }

    /* renamed from: Z9 */
    public final boolean m35220Z9() {
        boolean z11;
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "loadInitData..from = " + this.f30245R);
        int size = 0;
        if (this.f30245R == C10883e.f36829M) {
            long longExtra = getIntent().getLongExtra("firstMsgTime", 0L);
            this.f30255Y.m32641G1(true);
            this.f30294r.clear();
            List<EMMessage> listSearchMsgFromDB = this.f30294r.searchMsgFromDB(longExtra - 1, 30, EMConversation.EMSearchDirection.DOWN);
            if (listSearchMsgFromDB.size() == 1 && TextUtils.equals(this.f30294r.getLastMessage().getMsgId(), listSearchMsgFromDB.get(0).getMsgId())) {
                listSearchMsgFromDB.addAll(0, this.f30294r.searchMsgFromDB(longExtra, 20, EMConversation.EMSearchDirection.UP));
                this.f30272g.setDisableSelection(false);
                z11 = true;
            } else {
                z11 = false;
            }
            Iterator<EMMessage> it = listSearchMsgFromDB.iterator();
            while (it.hasNext()) {
                this.f30294r.insertMessage(it.next());
            }
            if (listSearchMsgFromDB.size() < 30) {
                this.f30255Y.m32641G1(false);
            }
            String stringExtra = getIntent().getStringExtra("kw");
            if (!C33960f.m137131g(listSearchMsgFromDB) && !TextUtils.isEmpty(stringExtra)) {
                MsgMarkInfo msgMarkInfo = new MsgMarkInfo();
                msgMarkInfo.setKeyword(stringExtra);
                msgMarkInfo.setMsgId(listSearchMsgFromDB.get(0).getMsgId());
                this.f30292q.m38015f(msgMarkInfo);
            }
            this.f30255Y.m32692h1();
            return z11;
        }
        EMConversation eMConversation = this.f30294r;
        if (eMConversation != null && eMConversation.getAllMessages() != null) {
            size = this.f30294r.getAllMessages().size();
        }
        if (this.f30257Z.size() <= 10 && size < 20) {
            this.f30255Y.m32678Z0();
        }
        return true;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: a8 */
    public void mo32483a8(String uid, InterfaceC24199o loadPersonListener) {
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(uid);
        m35229ca(hashSet, loadPersonListener);
    }

    /* renamed from: aa */
    public final void m35222aa(GroupChatInfo localGroupChatInfo) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "loadJobHuntData...");
        ((InterfaceC41629a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41629a.class)).m168585m(AccountManager.m97946E().m97969F().getPuid(), this.f30290p).observe(this, new C9045q(localGroupChatInfo));
    }

    @Subscribe
    public void addLiveAttachment(C33643f event) {
        m35217Ya(event.m136009a());
    }

    /* renamed from: ba */
    public void m35225ba(ContactPersonInfo personalInfo, InterfaceC0113c<Boolean> callback) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "loadUnitConfigList..");
        if (personalInfo == null) {
            callback.mo575a(-1, "personalInfo is null");
            return;
        }
        C6784m.m24779o(this.f30308y, true);
        ((InterfaceC37470d) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153991k(personalInfo.getPuid(), AccountManager.m97946E().m97969F().getPuid()).observe(this, new C9072v1(callback));
    }

    /* renamed from: c8 */
    public void m35227c8() {
        JSONArray jSONArrayM35288p9 = m35288p9();
        if (jSONArrayM35288p9 != null && jSONArrayM35288p9.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86671F0(this, 1));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35267l9(jSONArrayM35288p9));
            Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65320);
        }
    }

    /* renamed from: c9 */
    public final ContactPersonInfo m35228c9(C0139f emGroup, List<AtToInfo> data) {
        ContactPersonInfo contactPersonInfoM139874Q;
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "getCurrentCustomerService");
        if (emGroup != null) {
            for (AtToInfo atToInfo : data) {
                if (atToInfo != null && (contactPersonInfoM139874Q = C35189c.m139842N(this).m139874Q(atToInfo.getUid())) != null && contactPersonInfoM139874Q.isSmartService()) {
                    return contactPersonInfoM139874Q;
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: cc */
    public final void m35231cc(String type, Bundle args, Intent intent) {
        args.putString("uid", AccountManager.m97946E().m97969F().getUid());
        args.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        args.putString("type", type);
        intent.putExtra("args", args);
        startActivity(intent);
    }

    /* renamed from: da */
    public final void m35233da() {
        final EMConversation eMConversationM35215Y8 = m35215Y8();
        if (eMConversationM35215Y8 != null) {
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.ui.m0
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return ChattingActivity.m35093t5(this.f33160a, eMConversationM35215Y8);
                }
            }).execute();
        } else {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "markAllMsgRead err conversation1 is null");
        }
    }

    /* renamed from: db */
    public void m35234db(File file) {
        if (!file.exists()) {
            return;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.FILE);
        eMMessageCreateSendMessage.setTo(this.f30290p);
        eMMessageCreateSendMessage.addBody(new EMNormalFileMessageBody(file));
        m35250hb(eMMessageCreateSendMessage);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) throws IllegalStateException, Resources.NotFoundException {
        NBSGestureInstrument.dispatchTouchEvent(ev2);
        if (this.f30278j.m34532fa()) {
            if (ev2.getAction() == 2) {
                if (this.f30296s.getVisibility() == 8) {
                    return true;
                }
                if (m35190S9((int) ev2.getY())) {
                    this.f30296s.setCancelRecord(false);
                } else {
                    this.f30296s.setCancelRecord(true);
                }
            } else if (ev2.getAction() == 1 || ev2.getAction() == 3) {
                m35131F8();
            }
            return true;
        }
        return super.dispatchTouchEvent(ev2);
    }

    /* renamed from: e8 */
    public void m35236e8() {
        JSONArray jSONArrayM35288p9 = m35288p9();
        if (jSONArrayM35288p9 != null && jSONArrayM35288p9.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86716I0(this, 1));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35267l9(jSONArrayM35288p9));
            Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65320);
        }
    }

    /* renamed from: ea */
    public final void m35237ea() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onBatchCopy..");
        List<MessageForwardInfo> listM34242t = C8799w2.m34224r().m34242t();
        if (listM34242t != null && this.f30294r != null) {
            C40809b.m165757d().m165759b();
            Iterator<MessageForwardInfo> it = listM34242t.iterator();
            while (it.hasNext()) {
                EMMessage message = this.f30294r.getMessage(it.next().getMsgId(), true);
                if (message.getType() == EMMessage.Type.IMAGE) {
                    C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "copyImage..");
                    m35297r8(message, true);
                } else {
                    Attachment attachmentM32614r0 = ChatRecordManager.m32614r0(new EmMessage(message));
                    if (attachmentM32614r0 != null) {
                        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "copyAtta..");
                        C17351f.m67368d(this, attachmentM32614r0, true);
                    } else {
                        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "copyOther..");
                        m35271m8(message, true);
                    }
                }
            }
        }
    }

    /* renamed from: ec */
    public void m35239ec() {
        if (TextUtils.equals(AccountManager.m97946E().m97969F().getFid(), this.f30286n.getFid())) {
            C10007c.m38182a(this, this.f30290p, this.f30286n);
            return;
        }
        if (!TextUtils.equals(AccountManager.m97946E().m97969F().getFid(), this.f30286n.getFid()) && this.f30287n1) {
            C10007c.m38182a(this, this.f30290p, this.f30286n);
        } else if (!TextUtils.equals(AccountManager.m97946E().m97969F().getFid(), this.f30286n.getFid())) {
            m35261k8(this.f30285m1, this.f30287n1);
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: f6 */
    public void mo29781f6(CharSequence text, ChatMsgReply chatMsgReply, InterfaceC24110v operable) {
        m35252i8();
        m35306tb(text, chatMsgReply, operable);
    }

    /* renamed from: f8 */
    public void m35240f8() {
        ArrayList<ContactPersonInfo> arrayListM35253i9 = m35253i9();
        if (arrayListM35253i9 != null && !arrayListM35253i9.isEmpty()) {
            Intent intent = new Intent(this, (Class<?>) TopicDiscussionActivity.class);
            SelPersonInfo selPersonInfo = new SelPersonInfo();
            selPersonInfo.list_person.addAll(arrayListM35253i9);
            intent.putExtra(C33665n.f128666z, selPersonInfo);
            startActivityForResult(intent, 65321);
        }
    }

    /* renamed from: fa */
    public final void m35241fa() {
        List<MessageForwardInfo> listM34242t = C8799w2.m34224r().m34242t();
        if (listM34242t != null && this.f30294r != null) {
            Iterator<MessageForwardInfo> it = listM34242t.iterator();
            while (it.hasNext()) {
                this.f30294r.removeMessage(it.next().getMsgId());
            }
            listM34242t.clear();
            m35133Fa();
            mo34254H1(0);
            onBackPressed();
        }
    }

    /* renamed from: fb */
    public void m35242fb(File file, boolean original) {
        if (!file.exists()) {
            return;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.IMAGE);
        eMMessageCreateSendMessage.setTo(this.f30290p);
        eMMessageCreateSendMessage.addBody(new EMImageMessageBody(file));
        mo32473I6(eMMessageCreateSendMessage, original);
    }

    /* renamed from: fc */
    public void m35243fc() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "stopVoice..");
        C8815z3.m34313D(this);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: g4 */
    public void mo32487g4() {
        if (mo32476Q5()) {
            Intent intent = new Intent(this, (Class<?>) GroupNameEditActivity.class);
            intent.putExtra("imGroupId", this.f30290p);
            intent.putExtra("imGroupName", this.f30288o.m694f());
            intent.putExtra("classChat", C8768q1.m33755k1(this.f30288o));
            intent.putExtra("pageTitle", "修改群聊名称");
            startActivityForResult(intent, 21);
        }
    }

    /* renamed from: gb */
    public void m35245gb(String filePath) {
        if (TextUtils.isEmpty(filePath)) {
            return;
        }
        m35242fb(new File(filePath), false);
    }

    /* renamed from: gc */
    public boolean m35246gc(List<Integer> unitList) {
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
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "takeIntersectionUnits = null");
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void getPublic(C32576t event) {
        if (TextUtils.equals(event.m132477a(), this.f30290p)) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "getPublic..");
            m35272m9();
        }
    }

    /* renamed from: h8 */
    public void m35247h8() {
        JSONArray jSONArrayM35288p9 = m35288p9();
        if (jSONArrayM35288p9 != null && jSONArrayM35288p9.length() != 0) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86731J0(this, 1));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(mo35267l9(jSONArrayM35288p9));
            Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65318);
        }
    }

    /* renamed from: h9 */
    public long m35248h9() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "getLastRecentImageTime");
        return getSharedPreferences("recent_picture", 0).getLong("last_picture_time", 0L);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: i3 */
    public void mo29784i3(ExpressionInfo expressionInfo) {
        if (C8715f3.m33214c(this).m33216b()) {
            if (C33147g.m134601b(500L)) {
                return;
            }
            C6518a.m23606k(this, getString(C8207R.string.tip_message_send_limit)).m23623s();
            return;
        }
        m35230cb(expressionInfo);
    }

    /* renamed from: i8 */
    public final void m35252i8() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "clearCacheMessage..");
        SharedPreferences.Editor editorEdit = this.f30224B.edit();
        editorEdit.remove("message_" + this.f30290p);
        editorEdit.remove("message_reply_" + this.f30290p);
        editorEdit.remove("message_time_" + this.f30290p);
        editorEdit.commit();
    }

    /* renamed from: ia */
    public final void m35254ia() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onClickBtnPublic..");
        List<String> list = this.f30239M;
        if (list != null && !list.isEmpty()) {
            String strRemove = this.f30239M.remove(r0.size() - 1);
            if (this.f30239M.isEmpty()) {
                this.f30276i.setVisibility(8);
            }
            m35137Ga(strRemove);
            return;
        }
        this.f30276i.setVisibility(8);
    }

    /* renamed from: k8 */
    public final void m35261k8(boolean isMyAttent, boolean isAttentMe) {
        if (!C33960f.m137136l(this)) {
            C6518a.m23605j(this, C8207R.string.net_connection_closed_message).m23623s();
        } else if (isAttentMe) {
            C10007c.m38182a(this, this.f30290p, this.f30286n);
        } else {
            m35225ba(this.f30286n, new C9062t1(isMyAttent, isAttentMe));
        }
    }

    /* renamed from: lb */
    public final void m35269lb() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "sendMessageOnInit..");
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("liveData");
        String stringExtra2 = intent.getStringExtra("imSendText");
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("imSendImgs");
        String strM35194T8 = m35194T8();
        String stringExtra3 = getIntent().getStringExtra("replyContent");
        boolean booleanExtra = getIntent().getBooleanExtra("showKeyboard", false);
        if (!TextUtils.isEmpty(stringExtra3)) {
            m35325yb(strM35194T8, stringExtra3);
        }
        this.f30234H.postDelayed(new RunnableC9015k(stringExtra2, m35199U8(), strM35194T8, booleanExtra, stringArrayListExtra, stringExtra), 300L);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("attachmentList");
        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
            this.f30234H.postDelayed(new RunnableC9070v(parcelableArrayListExtra), 350L);
        }
    }

    /* renamed from: lc */
    public void mo35270lc(EMGroup group) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "updateImGroup...");
        if (group != null) {
            this.f30288o = new C0139f(group);
            if (this.f30263c) {
                this.f30278j.m34507Ka(this, group, mo35180Q9());
            }
            m35275mc(group);
            String strM693e = this.f30288o.m693e();
            this.f30290p = strM693e;
            C8768q1.f29109H.add(strM693e);
            mo35285oc();
            m35279nc();
            if (this.f30251W) {
                this.f30234H.postDelayed(new RunnableC8981d0(), 5000L);
            } else {
                C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "silentTalk not ByCmd ");
                m35218Yb(C8717g0.m33290k1(group), 500L);
            }
        }
    }

    /* renamed from: m8 */
    public final void m35271m8(EMMessage emMessage, boolean isBatch) {
        String message;
        EMMessage.Type type = emMessage.getType();
        if (type == EMMessage.Type.VOICE) {
            m35326z8(isBatch, emMessage.getStringAttribute("voiceToText", null));
            return;
        }
        if (type == EMMessage.Type.TXT) {
            message = ((EMTextMessageBody) emMessage.getBody()).getMessage();
        } else {
            message = "";
        }
        m35326z8(isBatch, emMessage.getStringAttribute(C10217h.f34604p, message));
    }

    /* renamed from: m9 */
    public final void m35272m9() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "getPublicDialogRes..");
        ((InterfaceC41629a) C32535s.m132434f("https://im.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168562Y(AccountManager.m97946E().m97969F().getPuid(), this.f30290p).observe(this, new C9056s0());
    }

    /* renamed from: mc */
    public final void m35275mc(final EMGroup group) {
        C40496a.m164887c().m31224b(new C8991f0(group), this.f30246S).execute();
    }

    /* renamed from: na */
    public final void m35277na(final EMMessage emMessage) {
        if (emMessage.getType() == EMMessage.Type.VOICE) {
            m35184R8(emMessage);
            return;
        }
        if (emMessage.getType() == EMMessage.Type.IMAGE) {
            this.f30308y.setVisibility(0);
            C40496a.m164887c().m31224b(new C9054r3(emMessage), this.f30246S).mo31205b(new C9049q3(emMessage));
        } else if (emMessage.getType() == EMMessage.Type.TXT) {
            m35167N8(emMessage.getStringAttribute(C10217h.f34604p, ((EMTextMessageBody) emMessage.getBody()).getMessage()));
        } else {
            m35153K8(emMessage.getType(), emMessage.getBody());
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    public void notifyDataSetChanged() {
        if (C26119y.m106919e0(this)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "notifyDataSetChanged vis =" + this.f30310z.getVisibility());
        m35197Tb("notifyDataSetChanged");
        this.f30310z.setVisibility(8);
        this.f30292q.notifyDataSetChanged();
    }

    /* renamed from: o8 */
    public final void m35281o8(String text) {
        C40809b c40809bM165757d = C40809b.m165757d();
        c40809bM165757d.m165759b();
        c40809bM165757d.m165758a();
        C32778a.m133243c(this).m133251i(ClipData.newPlainText(null, text));
        C6518a.m23605j(this, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: o9 */
    public final int m35282o9(String msgId) {
        VoiceToTextCacheBean voiceToTextCacheBeanM153793e = C10026l0.m38287g().m153793e(msgId);
        if (voiceToTextCacheBeanM153793e != null) {
            return voiceToTextCacheBeanM153793e.getShowStatus();
        }
        return 0;
    }

    @Subscribe
    public void onChattingActivityOpened(C32588z event) {
        if (C26119y.m106919e0(this) || event.m132489a() == this) {
            return;
        }
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f30282l) {
            onBackPressed();
        } else if (v11 == this.f30274h) {
            m35249ha();
        } else if (v11 == this.f30276i) {
            m35254ia();
        } else {
            TextView textView = this.f30222A;
            if (v11 == textView) {
                textView.setVisibility(8);
                m35137Ga(null);
            } else if (v11 == this.f30260a1) {
                m35147Ib();
            } else if (v11 == this.f30262b1) {
                m35142Hb();
            } else if (v11 == this.f30265c1) {
                m35237ea();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f30293q1 = System.currentTimeMillis();
        setContentView(C8207R.layout.activity_chatting);
        this.f30291p1 = (ChattingViewModel) new ViewModelProvider(this).get(ChattingViewModel.class);
        mo35329zb();
        this.f30247T = C8784t2.m34122d(this);
        this.f30248U = C8717g0.m33312u0(getApplicationContext());
        ChatRecordManager chatRecordManager = new ChatRecordManager(this, this.f30257Z);
        this.f30255Y = chatRecordManager;
        chatRecordManager.m32648N1(this.f30293q1);
        this.f30255Y.m32646K1(true);
        this.f30255Y.m32632B1(this);
        this.f30255Y.m32636D1(this);
        this.f30240N = C8768q1.m33733O0(this);
        this.f30235I = C35189c.m139842N(this);
        this.f30224B = getSharedPreferences("chat_info", 0);
        this.f30237K = new C8754n2(this);
        this.f30259a0 = C8744l2.m33520e(this);
        C8799w2.m34224r().m34225A(this);
        EventBus.getDefault().register(this);
        injectViews();
        m35120C9();
        Bundle bundle = new Bundle();
        bundle.putString("from", "chat");
        this.f30278j.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.fl_footer, this.f30278j).commitAllowingStateLoss();
        C9927n c9927n = new C9927n(this, this.f30257Z);
        this.f30292q = c9927n;
        c9927n.m38017h(this.f30293q1);
        this.f30292q.m38012c(this);
        this.f30272g.setAdapter((BaseAdapter) this.f30292q);
        this.f30255Y.m32645J1(this.f30272g);
        C8750m3.m33574y(this).m33593u();
        m35197Tb("onCreate2");
        mo35113A9();
        this.f30272g.setOnScrollListener(this);
        m35008Eb();
        C8775r3.m33954v(this).m33971m(this);
        this.f30278j.m34540oa(this);
        this.f30278j.m34543ra(this.f30237K);
        this.f30227C0 = (AudioManager) getSystemService("audio");
        SensorManager sensorManager = (SensorManager) getSystemService(C30777bt.f117979ac);
        this.f30243P0 = sensorManager;
        this.f30250V0 = sensorManager.getDefaultSensor(8);
        C8794v2.m34189q(this).m34190j();
        this.f30269e1 = new C38876c(this);
        m35141Ha();
        if (f30221t2 == null) {
            f30221t2 = ((PowerManager) getSystemService("power")).newWakeLock(32, "chaoxing:playMessageVoice");
        }
        m35197Tb("onCreate end");
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onDeleteConversation(C32564n event) {
        if (!C26119y.m106919e0(this) && event != null && TextUtils.equals(event.m132465a(), this.f30290p)) {
            finish();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C14123t.m54263b().m54274l();
        ChatRecordManager chatRecordManager = this.f30255Y;
        if (chatRecordManager != null) {
            chatRecordManager.m32670W1();
        }
        this.f30247T.m34134n();
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        this.f30237K.m33701e();
        this.f30246S.shutdownNow();
        C10006b0.m38164f().m38167c();
        C8775r3.m33954v(this).m33962H(this);
        C10026l0.m38287g().mo29272c();
        if (this.f30294r == null) {
            C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onDestroy..conversation is null");
            m35215Y8();
        }
        if (this.f30294r != null) {
            if (this.f30255Y.m32656R0()) {
                this.f30294r.clear();
                this.f30294r.loadMoreMsgFromDB(null, 20);
            } else {
                List<EMMessage> allMessages = this.f30294r.getAllMessages();
                if (allMessages != null && allMessages.size() > 50) {
                    this.f30294r.clear();
                }
            }
        }
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onDestroy..end");
        C8799w2.m34224r().m34228e();
        C8799w2.m34224r().m34225A(null);
        unregisterReceiver(this.f30230D1);
        PowerManager.WakeLock wakeLock = f30221t2;
        if (wakeLock != null) {
            if (wakeLock.isHeld()) {
                f30221t2.release();
            }
            f30221t2 = null;
        }
        if (this.f30263c) {
            C8768q1.f29109H.remove(this.f30290p);
        }
        ChatRecordManager chatRecordManager2 = this.f30255Y;
        if (chatRecordManager2 != null) {
            chatRecordManager2.m32689f0();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFetchEMMessageEvent(C32574s event) {
        if (TextUtils.equals(event.m132476a(), this.f30290p)) {
            C6335d.m22919d().m23008u().mo22909i(C8734j2.f28900a, "onFetchEMMessageEvent... = " + event.m132476a());
            m35119C8();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onLoginAnotherDevice(C32568p event) {
        m35123D7();
        if (!event.f125925a) {
            m35125D9();
        }
        m35133Fa();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onNewIntent..");
        if (!C3189b.m5486a(this)) {
            startActivity(intent);
            finish();
        } else {
            m35233da();
            setIntent(intent);
            mo35113A9();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f30248U.m33355X(this.f30290p);
        if (this.f30263c) {
            this.f30248U.m33353W(this.f30290p);
            this.f30248U.m33350V(this.f30290p);
        }
        C10245a.m39087b().m39088a(new SelectTextEvent("dismissAllIns"));
        m35233da();
        this.f30272g.setOnPause(true);
        this.f30278j.m34531ca();
        this.f30236J.m91288a();
        this.f30236J = null;
        this.f30247T.m34132l();
        this.f30243P0.unregisterListener(this);
        EMClient.getInstance().chatManager().removeMessageListener(this.f30309y1);
        EMClient.getInstance().removeConnectionListener(this.f30307x1);
        EMClient.getInstance().chatManager().removeConversationListener(this.f30305w1);
        C10030o.m38296b(this).m38308m(null);
        if (!this.f30241O) {
            m35243fc();
        }
        if (this.f30227C0 != null && !VoiceCallManager.m32820i0() && !LessonOnlineManager.m41792q5() && this.f30227C0.getMode() != 0) {
            this.f30227C0.setMode(0);
        }
    }

    @Subscribe
    public void onReEditText(C32557j0 event) {
        if (event.m132461a() == this && !this.f30253X) {
            this.f30278j.m34545ta(0);
            this.f30278j.m34506K9(event.m132462b());
        }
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
        m35135G7();
        this.f30234H.post(new RunnableC9051r0());
        if (this.f30249V) {
            this.f30249V = false;
        } else {
            m35133Fa();
            m35233da();
            if (this.f30263c) {
                EMGroup eMGroupM33298n0 = C8717g0.m33298n0(this.f30290p);
                mo35270lc(eMGroupM33298n0);
                this.f30278j.m34505Ja(this, eMGroupM33298n0, mo35180Q9());
            }
            mo35285oc();
        }
        this.f30236J = new C22758b(getApplicationContext());
        this.f30247T.m34133m();
        this.f30243P0.registerListener(this, this.f30250V0, 3);
        EMClient.getInstance().addConnectionListener(this.f30307x1);
        EMClient.getInstance().chatManager().addMessageListener(this.f30309y1);
        EMClient.getInstance().chatManager().addConversationListener(this.f30305w1);
        C10030o.m38296b(this).m38308m(this.f30290p);
        this.f30241O = false;
        if (this.f30263c) {
            m35272m9();
        }
        C8717g0.m33252S1(this.f30294r, false);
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
        m35321xb();
        C8717g0.m33255T1(this.f30290p, false);
        C8717g0.m33249Q1(this.f30290p, false);
        getWindow().clearFlags(128);
    }

    @Override // com.hyphenate.EMCallBack
    public void onSuccess() {
        EMConversation.EMConversationType eMConversationType;
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onSuccess:1");
        try {
            EMClient.getInstance().chatManager().loadAllConversations();
            EMClient.getInstance().groupManager().loadAllGroups();
            EMChatManager eMChatManagerChatManager = EMClient.getInstance().chatManager();
            String str = this.f30290p;
            if (this.f30263c) {
                eMConversationType = EMConversation.EMConversationType.GroupChat;
            } else {
                eMConversationType = EMConversation.EMConversationType.Chat;
            }
            this.f30294r = eMChatManagerChatManager.getConversation(str, eMConversationType, true);
            EMLog.m113212i("ChattingActivity", "createIfNotExists onSuccess = " + this.f30290p + " isGroupChat = " + this.f30263c);
            this.f30264c0 = new EmConversationCache(this.f30294r);
            this.f30234H.post(new RunnableC9012j1());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Subscribe
    public void onUpdateGroupChat(C32569p0 event) {
        m35260jc();
    }

    @Subscribe
    public void onVoiceCallAgain(C32581v0 event) {
        m35239ec();
    }

    @Subscribe
    public void openLive(C32580v event) {
        if (event.m132483b() == this) {
            m35316wa(event.m132484c(), event.m132482a().getSubTitle());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void openRedPacket(C39511a event) {
        int i11;
        if (event.m160345a() == this) {
            String strM160346b = event.m160346b();
            if (this.f30263c) {
                i11 = C10883e.f36879s;
            } else {
                i11 = C10883e.f36859i;
            }
            C10014f0.m38228g(this, strM160346b, i11);
        }
    }

    /* renamed from: pc */
    public void m35291pc(Uri uri) {
        C8750m3.m33574y(this).m33586n(this.f30290p, new C9008i2(uri));
    }

    /* renamed from: qc */
    public final void m35295qc(final EMMessage emMessage) {
        boolean zMo35180Q9 = mo35180Q9();
        if (!zMo35180Q9 && emMessage.direct() == EMMessage.Direct.SEND) {
            if (System.currentTimeMillis() - emMessage.getMsgTime() > 86400000) {
                C6518a.m23606k(this, getString(C8207R.string.can_recall_messages)).m23623s();
                return;
            }
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        if (this.f30263c) {
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        }
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28098e));
        eMMessageCreateSendMessage.setTo(this.f30290p);
        eMMessageCreateSendMessage.setAttribute(RemoteMessageConst.MSGID, emMessage.getMsgId());
        if ((zMo35180Q9 || m35322y7(emMessage)) && emMessage.direct() != EMMessage.Direct.SEND) {
            eMMessageCreateSendMessage.setAttribute("msgId_from", emMessage.getFrom());
            eMMessageCreateSendMessage.setAttribute("msgId_time", emMessage.getMsgTime());
        }
        eMMessageCreateSendMessage.setMessageStatusCallback(new C9014j3(emMessage, eMMessageCreateSendMessage, zMo35180Q9));
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: r7 */
    public final boolean m35296r7(EMMessage emMessage, Attachment attachment) {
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

    /* renamed from: r9 */
    public final void m35298r9() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "gotoJobHunt..");
        C22799v0.m91521c(this, getString(C8207R.string.topic_job_hunt), "https://appcd.chaoxing.com/job/v2", 0);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshChatList(C32545d0 event) {
        if (TextUtils.equals(event.m132447a(), this.f30290p)) {
            m35133Fa();
        }
    }

    /* renamed from: s8 */
    public String m35301s8(String filePath) {
        String strM38217a = "";
        if (TextUtils.isEmpty(filePath)) {
            return "";
        }
        try {
            strM38217a = C10013f.m38217a(this.f30294r, filePath);
            File file = new File(strM38217a);
            C26119y.m106922g(new File(filePath), file);
            C39261d.m159727d(new File(filePath), file);
            return strM38217a;
        } catch (Exception e11) {
            e11.printStackTrace();
            return strM38217a;
        }
    }

    /* renamed from: s9 */
    public final void m35302s9() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "gotoStudyCommunity..");
        m35258ja(this.f30259a0.m33522d(this.f30290p));
    }

    @Subscribe
    public void startCall(C32553h0 event) {
        if (event.m132455a() == this && !this.f30263c) {
            m35239ec();
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: t7 */
    public void mo32495t7(EMMessage emMessage, AnswerInfoBean.AnswerItemBean bean) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "onClickAnswer...");
        if (emMessage != null && bean != null) {
            if (!TextUtils.isEmpty(bean.getUrl())) {
                C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "open url");
                C22799v0.m91520b(this, bean.getContent(), bean.getUrl());
            } else {
                this.f30291p1.m38353d(emMessage.getFrom()).observe(this, new C8967a1(emMessage, bean));
            }
        }
    }

    /* renamed from: t8 */
    public C40808a m35305t8(String text) {
        C32778a.m133243c(C8104e.m30969l().m30979m()).m133251i(ClipData.newPlainText("text", text));
        C40809b c40809bM165757d = C40809b.m165757d();
        C40808a c40808aM165749h = C40808a.m165749h(text);
        c40808aM165749h.m165755i("text");
        c40809bM165757d.m165766j(c40808aM165749h);
        C6518a.m23605j(this, C8207R.string.copy_success_tip).m23623s();
        return c40808aM165749h;
    }

    /* renamed from: ub */
    public void m35309ub(CharSequence content, ChatMsgReply chatMsgReply, InterfaceC24110v operable, AnswerInfoBean.AnswerItemBean bean) {
        String string = content.toString();
        if (TextUtils.isEmpty(string.trim())) {
            C6518a.m23606k(this, "不能发送空白消息").m23623s();
            return;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody(string));
        C40496a.m164886b().mo31222a(new C9087z0(string, eMMessageCreateSendMessage, bean)).mo31205b(new C9083y0(eMMessageCreateSendMessage, chatMsgReply, operable));
    }

    /* renamed from: v7 */
    public final boolean m35310v7(EMMessage emMessage, Attachment attachment) {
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
            if (att_chat_course.getAtype() == 14 && (C8768q1.m33765o1(this.f30288o) || C8768q1.m33755k1(this.f30288o) || C8768q1.m33773s1(this.f30288o))) {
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

    /* renamed from: v9 */
    public final void m35312v9() {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "gotoYunPanSelectImg...");
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setMaxCount(1);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setSubscribeSupportExp(new ArrayList());
        cloudSelectRules.setFilterType(CloudFragment.Category.image.name());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39766k(this, cloudSelectRules).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChattingActivity.m35097u5(this.f33339a, (List) obj);
            }
        });
    }

    /* renamed from: vb */
    public void m35314vb(File file, String length, String text) {
        if (!file.exists()) {
            return;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.VOICE);
        eMMessageCreateSendMessage.setTo(this.f30290p);
        eMMessageCreateSendMessage.addBody(new EMVoiceMessageBody(file, Integer.parseInt(length)));
        if (text != null) {
            eMMessageCreateSendMessage.setAttribute("voiceToText", text);
        }
        m35250hb(eMMessageCreateSendMessage);
    }

    public <T extends View> T view(int i11) {
        return (T) C6783l.m24760j(this, i11);
    }

    /* renamed from: w9 */
    public final void m35315w9() {
        C8815z3.m34313D(this);
    }

    /* renamed from: wb */
    public void m35317wb(String filePath, String length) {
        if (TextUtils.isEmpty(filePath)) {
            return;
        }
        m35314vb(new File(filePath), length, null);
    }

    /* renamed from: x8 */
    public final EMMessage m35319x8(HxMessage hxMessage) {
        EMMessage eMMessageCreateSendMessage;
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (TextUtils.isEmpty(hxMessage.getImg_url()) && TextUtils.isEmpty(hxMessage.getVoice_url())) {
            if (TextUtils.equals(uid, hxMessage.getTuid() + "")) {
                eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
                eMMessageCreateSendMessage.setTo(this.f30290p);
            } else {
                EMMessage eMMessageCreateReceiveMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
                if (this.f30263c) {
                    eMMessageCreateReceiveMessage.setTo(this.f30290p);
                } else {
                    eMMessageCreateReceiveMessage.setTo(uid);
                }
                eMMessageCreateSendMessage = eMMessageCreateReceiveMessage;
            }
            if (this.f30263c) {
                eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
            } else {
                eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
            }
            eMMessageCreateSendMessage.setFrom(hxMessage.getTuid() + "");
            eMMessageCreateSendMessage.setMsgId(hxMessage.getHx_msg_id());
            eMMessageCreateSendMessage.setMsgTime(hxMessage.getMsg_time());
            eMMessageCreateSendMessage.setAcked(true);
            eMMessageCreateSendMessage.setUnread(false);
            EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(hxMessage.getContent());
            if (!TextUtils.isEmpty(hxMessage.getExt())) {
                try {
                    JSONObject jSONObject = new JSONObject(hxMessage.getExt());
                    Iterator itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String str = (String) itKeys.next();
                        try {
                            try {
                                try {
                                    eMMessageCreateSendMessage.setAttribute(str, jSONObject.getBoolean(str));
                                } catch (JSONException unused) {
                                    eMMessageCreateSendMessage.setAttribute(str, jSONObject.getString(str));
                                }
                            } catch (JSONException unused2) {
                            }
                        } catch (JSONException unused3) {
                            eMMessageCreateSendMessage.setAttribute(str, jSONObject.getLong(str));
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            eMMessageCreateSendMessage.addBody(eMTextMessageBody);
            this.f30294r.insertMessage(eMMessageCreateSendMessage);
            return eMMessageCreateSendMessage;
        }
        return null;
    }

    /* renamed from: y9 */
    public void mo35324y9(EMMessage message) {
        String strAction = ((EMCmdMessageBody) message.getBody()).action();
        if (C8560b.f28096d.equals(strAction)) {
            if (this.f30263c && message.getChatType() == EMMessage.ChatType.GroupChat) {
                try {
                    String to2 = message.getTo();
                    int intAttribute = message.getIntAttribute(NotificationCompat.GROUP_KEY_SILENT);
                    if (to2.equals(this.f30290p)) {
                        boolean z11 = true;
                        this.f30251W = true;
                        if (intAttribute != 1) {
                            z11 = false;
                        }
                        m35214Xb(z11);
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
                if (!this.f30263c) {
                    to3 = message.getFrom();
                }
                if (to3.equals(this.f30290p)) {
                    m35133Fa();
                    return;
                }
                return;
            }
            String to4 = message.getTo();
            if (!this.f30263c) {
                to4 = message.getFrom();
            }
            if (to4.equals(this.f30290p)) {
                m35133Fa();
            }
        }
    }

    /* renamed from: yb */
    public final void m35325yb(String text, String reply) {
        C6335d.m22919d().m23008u().mo22909i("ChattingActivity", "setCacheMessage..");
        if (!TextUtils.isEmpty(text.trim()) || !TextUtils.isEmpty(reply)) {
            String strM35194T8 = m35194T8();
            String strM35199U8 = m35199U8();
            if (TextUtils.equals(strM35194T8, text) && TextUtils.equals(strM35199U8, reply)) {
                return;
            }
            SharedPreferences.Editor editorEdit = this.f30224B.edit();
            editorEdit.putString("message_" + this.f30290p, text);
            editorEdit.putString("message_reply_" + this.f30290p, reply);
            editorEdit.putLong("message_time_" + this.f30290p, System.currentTimeMillis());
            editorEdit.commit();
        }
    }

    /* renamed from: za */
    public final void m35328za(Attachment attachment) {
        C17267s.m66914h(this, 1, C41243d.m166798a().m107913D(attachment));
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: a9 */
    public void mo32725a9(C8775r3.n videoInfo) {
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: T2 */
    public Activity mo32479T2() {
        return this;
    }

    /* renamed from: d8 */
    public void m35232d8() {
    }

    /* renamed from: sa */
    public void mo35303sa() {
    }

    /* renamed from: x9 */
    public void m35320x9() {
    }

    /* renamed from: zb */
    public void mo35329zb() {
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    @Override // com.hyphenate.EMCallBack
    public void onProgress(int i11, String s11) {
    }
}
