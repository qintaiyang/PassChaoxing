package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.FileProvider;
import androidx.core.net.MailTo;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.webkit.WebSettingsCompat;
import ax.C2815a;
import bi.C2979d;
import bi.C2982g;
import com.alibaba.android.arouter.launcher.C3731a;
import com.android.common.utils.CommonUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.Audio;
import com.chaoxing.android.media.audioplayer.CxAudioPlayer;
import com.chaoxing.android.media.audioplayer.InterfaceC6376m;
import com.chaoxing.android.media.audioplayer.InterfaceC6378o;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.PPTActiveController;
import com.chaoxing.libhtmleditor.bean.OpenImage;
import com.chaoxing.libhtmleditor.manager.C7692i;
import com.chaoxing.libhtmleditor.manager.C7694k;
import com.chaoxing.libhtmleditor.p215ui.C8019u1;
import com.chaoxing.libhtmleditor.p215ui.C8025w1;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
import com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.libhtmleditor.p215ui.PastedImageUploadHelper;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.library.app.swipeback.C8123e;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C16351k;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttNoteVideo;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8780s3;
import com.chaoxing.mobile.chat.manager.C8784t2;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.SelectPersonFragment;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.editor.bean.PlayVoiceAttachment;
import com.chaoxing.mobile.fanya.p229ui.ClassTaskActivity;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14168f0;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.CooperateNoteReply;
import com.chaoxing.mobile.group.InterfaceC14132d;
import com.chaoxing.mobile.group.InterfaceC14165e;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.PraiseReplyResult;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.ReplyPosition;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.dao.C14146h;
import com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment;
import com.chaoxing.mobile.group.p230ui.C15916q;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.group.p230ui.RewardUserListActivity;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.C17355j;
import com.chaoxing.mobile.note.C17356k;
import com.chaoxing.mobile.note.C17381o;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteDetailHeader;
import com.chaoxing.mobile.note.NoteHeJiControlHeader;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.NoteLoader;
import com.chaoxing.mobile.note.NoteReplyOrder;
import com.chaoxing.mobile.note.NoteText;
import com.chaoxing.mobile.note.bean.AttachmentList;
import com.chaoxing.mobile.note.bean.CooperateNote;
import com.chaoxing.mobile.note.bean.CooperateResource;
import com.chaoxing.mobile.note.bean.LessonPlan;
import com.chaoxing.mobile.note.bean.NoteHeadInfo;
import com.chaoxing.mobile.note.bean.NotePartReplyContent;
import com.chaoxing.mobile.note.bean.NoteReplyMoreBean;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.bean.TDataPageOffListNew;
import com.chaoxing.mobile.note.bean.TeachPlan;
import com.chaoxing.mobile.note.bean.TeachPlanData;
import com.chaoxing.mobile.note.bean.UserInfo;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.dao.C17346r;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.manager.C17377s;
import com.chaoxing.mobile.note.p238ui.C18553q0;
import com.chaoxing.mobile.note.p238ui.NoteDetailAdapter;
import com.chaoxing.mobile.note.p238ui.ShowNoteFragmentNew;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18541n0;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18545o0;
import com.chaoxing.mobile.note.util.C18585c;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.note.util.C18597o;
import com.chaoxing.mobile.note.views.NoteVoicePlayView;
import com.chaoxing.mobile.note.widget.C18970a;
import com.chaoxing.mobile.note.widget.C18971a0;
import com.chaoxing.mobile.note.widget.C18983g0;
import com.chaoxing.mobile.note.widget.NewNoteDetailHeaderView;
import com.chaoxing.mobile.note.widget.NewNoteDetailWebView;
import com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout;
import com.chaoxing.mobile.note.widget.PowerfulRecyclerView;
import com.chaoxing.mobile.note.widget.ViewNoteBody;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.player.attachment.AttachmentVideoView;
import com.chaoxing.mobile.player.attachment.C20397k;
import com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.mobile.study.home.mainpage.RecommendType;
import com.chaoxing.mobile.study.home.mainpage.bean.Banner;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData4Note;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendNote;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendResponse4Note;
import com.chaoxing.mobile.study.home.mainpage.viewmodel.C22350b;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.preload.bean.PreloadData;
import com.chaoxing.mobile.webapp.preload.persistence.C23290c;
import com.chaoxing.reader.epub.mark.LabelVersions;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.InterfaceC24744a;
import com.chaoxing.study.screencast.InterfaceC24745b;
import com.chaoxing.study.screencast.view.ScreenCastController;
import com.chaoxing.study.screencast.websocket.message.NoticeBody;
import com.chaoxing.study.screencast.websocket.message.TeachPlanBody;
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
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26100f;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.gson.Gson;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.taobao.accs.common.Constants;
import com.tencent.open.SocialConstants;
import com.umeng.analytics.MobclickAgent;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import dk.C32610h;
import dk.C32615m;
import dk.C32620r;
import dk.C32621s;
import dk.C32625w;
import dk.C32626x;
import e20.InterfaceC32703g;
import eu.C32903a;
import fj.InterfaceC33090c;
import ga.C33328b;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import jm.C35167g;
import kw.C37267a;
import md.AbstractC37734d;
import ml.C37777n;
import ne.C37911g;
import ne.C37914j;
import ne.C37919o;
import ne.C37923s;
import ne.InterfaceC37924t;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p047bk.C2986a;
import p051bu.C3025h;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p509d9.InterfaceC32467c;
import p514df.C32580v;
import p540e9.C32778a;
import p548ek.C32825f;
import p571fa.HandlerC33023b;
import p624he.C33627c;
import p664iw.C34976l;
import p664iw.C34978n;
import p664iw.C34979o;
import p684jg.C35143b;
import p899qv.C39327a;
import p921rh.C39569b;
import p968ts.C40349c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p995up.C40551a;
import tg.C40302u;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShowNoteFragmentNew extends BaseFragment2 implements InterfaceC32467c, NoteDetailAdapter.InterfaceC17917a, InterfaceC8028x1, C7694k.a, InterfaceC37924t, BaseQuickAdapter.InterfaceC5637m, NoteDetailRefreshLayout.InterfaceC18850i, BaseReplyEditorFragment.InterfaceC14603t, NewNoteDetailWebView.InterfaceC18792b {

    /* renamed from: A4 */
    public static final int f65629A4 = 20;

    /* renamed from: B4 */
    public static final int f65630B4 = 100;

    /* renamed from: C4 */
    public static final int f65631C4 = 1080;

    /* renamed from: D4 */
    public static final int f65632D4 = 720;

    /* renamed from: E4 */
    public static final int f65633E4 = 65315;

    /* renamed from: F4 */
    public static ArrayList<RecommendNote> f65634F4 = new ArrayList<>();

    /* renamed from: Y3 */
    public static final String f65635Y3 = "ShowNoteFragmentNew";

    /* renamed from: Z3 */
    public static final String f65636Z3 = "openNote";

    /* renamed from: a4 */
    public static final String f65637a4 = "openNote2";

    /* renamed from: b4 */
    public static final int f65638b4 = 65281;

    /* renamed from: c4 */
    public static final int f65639c4 = 65282;

    /* renamed from: d4 */
    public static final int f65640d4 = 65283;

    /* renamed from: e4 */
    public static final int f65641e4 = 65284;

    /* renamed from: f4 */
    public static final int f65642f4 = 65446;

    /* renamed from: g4 */
    public static final int f65643g4 = 65286;

    /* renamed from: h4 */
    public static final int f65644h4 = 886;

    /* renamed from: i4 */
    public static final int f65645i4 = 65288;

    /* renamed from: j4 */
    public static final int f65646j4 = 65289;

    /* renamed from: k4 */
    public static final int f65647k4 = 65296;

    /* renamed from: l4 */
    public static final int f65648l4 = 1;

    /* renamed from: m4 */
    public static final int f65649m4 = 2;

    /* renamed from: n4 */
    public static final int f65650n4 = 6;

    /* renamed from: o4 */
    public static final int f65651o4 = 13;

    /* renamed from: p4 */
    public static final int f65652p4 = 65285;

    /* renamed from: q4 */
    public static final int f65653q4 = 14;

    /* renamed from: r4 */
    public static final int f65654r4 = 12;

    /* renamed from: s4 */
    public static final int f65655s4 = 15;

    /* renamed from: t4 */
    public static final int f65656t4 = 65298;

    /* renamed from: u4 */
    public static final int f65657u4 = 3;

    /* renamed from: v4 */
    public static final int f65658v4 = 65299;

    /* renamed from: w4 */
    public static final int f65659w4 = 65300;

    /* renamed from: x4 */
    public static final int f65660x4 = 65301;

    /* renamed from: y4 */
    public static final int f65661y4 = 2000;

    /* renamed from: z4 */
    public static final long f65662z4 = 30000;

    /* renamed from: A */
    public InputMethodManager f65663A;

    /* renamed from: A1 */
    public String f65664A1;

    /* renamed from: A2 */
    public View f65665A2;

    /* renamed from: B */
    public TopicReply f65667B;

    /* renamed from: B1 */
    public int f65668B1;

    /* renamed from: B2 */
    public TextView f65669B2;

    /* renamed from: C */
    public CooperateNoteReply f65671C;

    /* renamed from: C0 */
    public TextView f65672C0;

    /* renamed from: C1 */
    public int f65673C1;

    /* renamed from: D */
    public String f65676D;

    /* renamed from: D1 */
    public String f65677D1;

    /* renamed from: D2 */
    public RecommendData4Note f65678D2;

    /* renamed from: D3 */
    public boolean f65679D3;

    /* renamed from: E */
    public boolean f65680E;

    /* renamed from: E1 */
    public String f65681E1;

    /* renamed from: E2 */
    public boolean f65682E2;

    /* renamed from: E3 */
    public boolean f65683E3;

    /* renamed from: F */
    public int f65684F;

    /* renamed from: F1 */
    public TeachPlanData f65685F1;

    /* renamed from: F2 */
    public C17377s f65686F2;

    /* renamed from: F3 */
    public boolean f65687F3;

    /* renamed from: G */
    public int f65688G;

    /* renamed from: G1 */
    public int[] f65689G1;

    /* renamed from: G3 */
    public String f65691G3;

    /* renamed from: H */
    public boolean f65692H;

    /* renamed from: H1 */
    public PowerfulRecyclerView f65693H1;

    /* renamed from: H3 */
    public AttDomHelper f65695H3;

    /* renamed from: I */
    public boolean f65696I;

    /* renamed from: I1 */
    public SwipeRecyclerView f65697I1;

    /* renamed from: I2 */
    public int f65698I2;

    /* renamed from: J */
    public NoteReplyOrder f65700J;

    /* renamed from: J1 */
    public ImageView f65701J1;

    /* renamed from: J2 */
    public int f65702J2;

    /* renamed from: K1 */
    public TextView f65705K1;

    /* renamed from: K2 */
    public int f65706K2;

    /* renamed from: L */
    public boolean f65708L;

    /* renamed from: L1 */
    public NoteDetailAdapter f65709L1;

    /* renamed from: L2 */
    public int f65710L2;

    /* renamed from: L3 */
    public C21127j f65711L3;

    /* renamed from: M */
    public boolean f65712M;

    /* renamed from: M1 */
    public NewNoteDetailHeaderView f65713M1;

    /* renamed from: M2 */
    public int f65714M2;

    /* renamed from: N */
    public TopicReply f65716N;

    /* renamed from: N1 */
    public NewNoteDetailWebView f65717N1;

    /* renamed from: N2 */
    public String f65718N2;

    /* renamed from: O */
    public CooperateNoteReply f65720O;

    /* renamed from: O1 */
    public NoteDetailRefreshLayout f65721O1;

    /* renamed from: O2 */
    public String f65722O2;

    /* renamed from: P */
    public boolean f65724P;

    /* renamed from: P2 */
    public String f65727P2;

    /* renamed from: Q */
    public boolean f65729Q;

    /* renamed from: Q1 */
    public SmartRefreshLayout f65730Q1;

    /* renamed from: Q2 */
    public String f65731Q2;

    /* renamed from: R */
    public C17337i f65733R;

    /* renamed from: R1 */
    public C18970a f65734R1;

    /* renamed from: R2 */
    public String f65735R2;

    /* renamed from: S */
    public C17334f f65737S;

    /* renamed from: S1 */
    public PopupWindow f65738S1;

    /* renamed from: S2 */
    public int f65739S2;

    /* renamed from: T */
    public View f65741T;

    /* renamed from: U */
    public TextView f65745U;

    /* renamed from: U1 */
    public String f65746U1;

    /* renamed from: V */
    public Button f65749V;

    /* renamed from: V0 */
    public C8784t2 f65750V0;

    /* renamed from: V1 */
    public C18529k0 f65751V1;

    /* renamed from: V2 */
    public String f65752V2;

    /* renamed from: W */
    public Button f65754W;

    /* renamed from: W0 */
    public int f65755W0;

    /* renamed from: W1 */
    public int f65756W1;

    /* renamed from: W2 */
    public boolean f65757W2;

    /* renamed from: X */
    public ImageView f65759X;

    /* renamed from: X0 */
    public long f65760X0;

    /* renamed from: X1 */
    public String f65761X1;

    /* renamed from: X2 */
    public ViewOnClickListenerC18545o0 f65762X2;

    /* renamed from: Y */
    public TextView f65764Y;

    /* renamed from: Y0 */
    public int f65765Y0;

    /* renamed from: Y2 */
    public String f65767Y2;

    /* renamed from: Z */
    public C14146h f65768Z;

    /* renamed from: Z1 */
    public CToolbar f65770Z1;

    /* renamed from: Z2 */
    public PreloadData f65771Z2;

    /* renamed from: a0 */
    public String f65772a0;

    /* renamed from: a2 */
    public ActionView f65774a2;

    /* renamed from: a3 */
    public NoteDetailPartCommentAdapter f65775a3;

    /* renamed from: b0 */
    public String f65776b0;

    /* renamed from: b2 */
    public ActionView f65778b2;

    /* renamed from: c2 */
    public ActionView f65782c2;

    /* renamed from: c3 */
    public NoteVoicePlayView f65783c3;

    /* renamed from: d1 */
    public ImageView f65784d1;

    /* renamed from: d2 */
    public AppCompatTextView f65785d2;

    /* renamed from: d3 */
    public WindowManager f65786d3;

    /* renamed from: e1 */
    public String f65787e1;

    /* renamed from: e2 */
    public String f65788e2;

    /* renamed from: e3 */
    public WindowManager.LayoutParams f65789e3;

    /* renamed from: f1 */
    public String f65790f1;

    /* renamed from: f2 */
    public LessonPlan f65791f2;

    /* renamed from: g1 */
    public C16694s1 f65793g1;

    /* renamed from: g2 */
    public RelativeLayout f65794g2;

    /* renamed from: h2 */
    public TextView f65797h2;

    /* renamed from: h3 */
    public boolean f65798h3;

    /* renamed from: i */
    public Activity f65799i;

    /* renamed from: i1 */
    public Button f65800i1;

    /* renamed from: i2 */
    public View f65801i2;

    /* renamed from: j */
    public LoaderManager f65803j;

    /* renamed from: j2 */
    public View f65805j2;

    /* renamed from: j3 */
    public ViewOnClickListenerC18541n0 f65806j3;

    /* renamed from: k */
    public Bundle f65807k;

    /* renamed from: k2 */
    public NoteReplyEditorFragment f65809k2;

    /* renamed from: l */
    public NoteInfo f65811l;

    /* renamed from: l2 */
    public View f65813l2;

    /* renamed from: m */
    public String f65815m;

    /* renamed from: m2 */
    public TextView f65817m2;

    /* renamed from: m3 */
    public ArrayList<OpenImage> f65818m3;

    /* renamed from: n */
    public String f65819n;

    /* renamed from: n2 */
    public int f65821n2;

    /* renamed from: n3 */
    public TMsg<CooperateNote> f65822n3;

    /* renamed from: o1 */
    public String f65824o1;

    /* renamed from: o2 */
    public FrameLayout f65825o2;

    /* renamed from: p */
    public List<Parcelable> f65827p;

    /* renamed from: p2 */
    public float f65829p2;

    /* renamed from: p3 */
    public ArrayList<NoteInfo> f65830p3;

    /* renamed from: q */
    public List<TopicReply> f65831q;

    /* renamed from: q2 */
    public float f65833q2;

    /* renamed from: q3 */
    public int f65834q3;

    /* renamed from: r2 */
    public float f65837r2;

    /* renamed from: s2 */
    public float f65841s2;

    /* renamed from: t1 */
    public ScreenCastController f65844t1;

    /* renamed from: t2 */
    public AttachmentVideoView f65845t2;

    /* renamed from: t3 */
    public C18553q0.c f65846t3;

    /* renamed from: u */
    public View f65847u;

    /* renamed from: u1 */
    public C8019u1 f65848u1;

    /* renamed from: u2 */
    public View f65849u2;

    /* renamed from: u3 */
    public C17381o f65850u3;

    /* renamed from: v */
    public View f65851v;

    /* renamed from: v2 */
    public boolean f65853v2;

    /* renamed from: v3 */
    public C18585c f65854v3;

    /* renamed from: w */
    public TextView f65855w;

    /* renamed from: w1 */
    public C7694k f65856w1;

    /* renamed from: w2 */
    public Attachment f65857w2;

    /* renamed from: x */
    public View f65859x;

    /* renamed from: y */
    public RelativeLayout f65863y;

    /* renamed from: y2 */
    public NoteHeadInfo f65865y2;

    /* renamed from: z */
    public int f65867z;

    /* renamed from: z1 */
    public String f65868z1;

    /* renamed from: z2 */
    public View f65869z2;

    /* renamed from: o */
    public Handler f65823o = new HandlerC33023b(this);

    /* renamed from: r */
    public List<CooperateNoteReply> f65835r = new ArrayList();

    /* renamed from: s */
    public List<Parcelable> f65839s = new ArrayList();

    /* renamed from: t */
    public List<NotePartReplyContent> f65843t = Collections.synchronizedList(new ArrayList());

    /* renamed from: K */
    public ArrayList<AlbumItem> f65704K = new ArrayList<>();

    /* renamed from: c0 */
    public boolean f65780c0 = false;

    /* renamed from: P0 */
    public ViewOnClickListenerC18259h3 f65725P0 = new ViewOnClickListenerC18259h3(this, null);

    /* renamed from: Z0 */
    public boolean f65769Z0 = false;

    /* renamed from: a1 */
    public boolean f65773a1 = false;

    /* renamed from: b1 */
    public boolean f65777b1 = false;

    /* renamed from: c1 */
    public boolean f65781c1 = false;

    /* renamed from: h1 */
    public C18274k3 f65796h1 = new C18274k3();

    /* renamed from: j1 */
    public boolean f65804j1 = false;

    /* renamed from: k1 */
    public Intent f65808k1 = new Intent();

    /* renamed from: l1 */
    public boolean f65812l1 = false;

    /* renamed from: m1 */
    public boolean f65816m1 = true;

    /* renamed from: n1 */
    public int f65820n1 = 0;

    /* renamed from: p1 */
    public boolean f65828p1 = false;

    /* renamed from: q1 */
    public int f65832q1 = 1;

    /* renamed from: r1 */
    public int f65836r1 = 1;

    /* renamed from: s1 */
    public boolean f65840s1 = false;

    /* renamed from: v1 */
    public boolean f65852v1 = true;

    /* renamed from: x1 */
    public String f65860x1 = null;

    /* renamed from: y1 */
    public long f65864y1 = 0;

    /* renamed from: P1 */
    public boolean f65726P1 = false;

    /* renamed from: T1 */
    public int f65742T1 = 0;

    /* renamed from: Y1 */
    public boolean f65766Y1 = true;

    /* renamed from: x2 */
    public ArrayList<Long> f65861x2 = new ArrayList<>();

    /* renamed from: C2 */
    public int f65674C2 = 0;

    /* renamed from: G2 */
    public String f65690G2 = "";

    /* renamed from: H2 */
    public String f65694H2 = "";

    /* renamed from: T2 */
    public String f65743T2 = "note_reply";

    /* renamed from: U2 */
    public boolean f65747U2 = false;

    /* renamed from: b3 */
    public String f65779b3 = "";

    /* renamed from: f3 */
    public int f65792f3 = -1;

    /* renamed from: g3 */
    public int f65795g3 = -1;

    /* renamed from: i3 */
    public boolean f65802i3 = false;

    /* renamed from: k3 */
    public boolean f65810k3 = false;

    /* renamed from: l3 */
    public boolean f65814l3 = false;

    /* renamed from: o3 */
    public boolean f65826o3 = false;

    /* renamed from: r3 */
    public boolean f65838r3 = true;

    /* renamed from: s3 */
    public boolean f65842s3 = true;

    /* renamed from: w3 */
    public String f65858w3 = "";

    /* renamed from: x3 */
    public ArrayList<String> f65862x3 = null;

    /* renamed from: y3 */
    public String f65866y3 = "";

    /* renamed from: z3 */
    public C8162a.d f65870z3 = new C18291o1();

    /* renamed from: A3 */
    public CToolbar.InterfaceC8173c f65666A3 = new C18335z1();

    /* renamed from: B3 */
    public final InterfaceC6376m f65670B3 = new C18221a0();

    /* renamed from: C3 */
    public final InterfaceC6418t f65675C3 = new C18226b0();

    /* renamed from: I3 */
    public AttDomView.InterfaceC25091d f65699I3 = new C18277l1();

    /* renamed from: J3 */
    public AttDomView.InterfaceC25090c f65703J3 = new C18282m1();

    /* renamed from: K3 */
    public AttVideoDomView.InterfaceC25094c f65707K3 = new C18287n1();

    /* renamed from: M3 */
    public boolean f65715M3 = false;

    /* renamed from: N3 */
    public boolean f65719N3 = true;

    /* renamed from: O3 */
    public int f65723O3 = -1;

    /* renamed from: P3 */
    public ViewTreeObserver.OnGlobalLayoutListener f65728P3 = new ViewTreeObserverOnGlobalLayoutListenerC18296p2();

    /* renamed from: Q3 */
    public C17356k f65732Q3 = new C18316u2();

    /* renamed from: R3 */
    public boolean f65736R3 = false;

    /* renamed from: S3 */
    public boolean f65740S3 = false;

    /* renamed from: T3 */
    public boolean f65744T3 = false;

    /* renamed from: U3 */
    public InterfaceC8101b f65748U3 = new C18255h();

    /* renamed from: V3 */
    public InterfaceC24745b f65753V3 = new C18260i();

    /* renamed from: W3 */
    public long f65758W3 = -1;

    /* renamed from: X3 */
    public AttachmentVideoView.InterfaceC20386i f65763X3 = new C18275l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$a */
    public class C18220a implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ UploadAttachment f65871a;

        public C18220a(final UploadAttachment val$uploadAttachment) {
            this.f65871a = val$uploadAttachment;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(UriFile uriFile) {
            if (uriFile == null || !uriFile.isFile()) {
                return;
            }
            C40307a.m163711e().mo63271t(this.f65871a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$a0 */
    public class C18221a0 implements InterfaceC6376m {
        public C18221a0() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6376m
        /* renamed from: a */
        public void mo23174a(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio, int position, int duration) {
            ArrayList<Integer> times;
            if (ShowNoteFragmentNew.this.f65848u1 == null) {
                return;
            }
            Attachment attachment = (Attachment) audio.getObject();
            if (position == duration) {
                ShowNoteFragmentNew.this.f65848u1.m30604q2(attachment.getCid(), 0L, duration / 1000);
            } else {
                int i11 = position / 1000;
                if (i11 != ShowNoteFragmentNew.this.f65821n2 / 1000) {
                    ShowNoteFragmentNew.this.f65848u1.m30604q2(attachment.getCid(), i11, duration / 1000);
                }
            }
            ShowNoteFragmentNew.this.f65821n2 = position;
            Iterator<PlayVoiceAttachment> it = C37923s.m156062b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    times = null;
                    break;
                }
                PlayVoiceAttachment next = it.next();
                if (Objects.equals(next.getAttachment().getCid(), attachment.getCid())) {
                    times = next.getTimes();
                    break;
                }
            }
            if (times == null || times.isEmpty()) {
                return;
            }
            for (int i12 = 0; i12 < times.size(); i12++) {
                if (times.get(i12).intValue() == position / 1000) {
                    ShowNoteFragmentNew.this.f65848u1.m30528X1(attachment.getCid(), i12);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$a1 */
    public class C18222a1 implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ int f65874a;

        public C18222a1(final int val$pos) {
            this.f65874a = val$pos;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note != null) {
                ShowNoteFragmentNew.this.m71745Dg(this.f65874a);
            } else {
                ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
                showNoteFragmentNew.m71807pe(this.f65874a, showNoteFragmentNew.f65811l, false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$a2 */
    public class C18223a2 extends AbstractC37734d {
        public C18223a2() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (!C26117w.m106867s(result)) {
                try {
                    long[] jArr = (long[]) C41243d.m166798a().m107935r(result, long[].class);
                    if (jArr != null && jArr.length > 0) {
                        for (long j11 : jArr) {
                            ShowNoteFragmentNew.this.f65861x2.add(Long.valueOf(j11));
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$a3 */
    public class RunnableC18224a3 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;
        final /* synthetic */ int val$y;

        public RunnableC18224a3(final int val$y, final Attachment val$attachment) {
            this.val$y = val$y;
            this.val$attachment = val$attachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            AttChatCourse att_chat_course;
            NBSRunnableInstrumentation.preRunMethod(this);
            int scale = (int) (ShowNoteFragmentNew.this.f65717N1.getScale() * this.val$y);
            ShowNoteFragmentNew.this.f65717N1.getLocationOnScreen(new int[2]);
            int iM23592a = (int) ((scale + r1[1]) - C6514d.m23592a(ShowNoteFragmentNew.this.f65799i, 40.0f));
            if (iM23592a < 0) {
                iM23592a = 0;
            }
            LiveStatus liveStatusMo29564b9 = ShowNoteFragmentNew.this.mo29564b9(this.val$attachment);
            if (liveStatusMo29564b9 != null && (att_chat_course = this.val$attachment.getAtt_chat_course()) != null) {
                att_chat_course.setLiveStatus(liveStatusMo29564b9);
            }
            if (ShowNoteFragmentNew.this.f65811l != null && C26117w.m106852d(ShowNoteFragmentNew.this.f65811l.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                C17351f.m67364B(this.val$attachment);
            }
            ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
            showNoteFragmentNew.f65738S1 = C17351f.m67377m(showNoteFragmentNew.f65717N1, this.val$attachment, iM23592a, ShowNoteFragmentNew.this.f65799i, ShowNoteFragmentNew.this.mo71774W0());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$b */
    public class C18225b implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ Attachment f65877a;

        public C18225b(final Attachment val$attachment) {
            this.f65877a = val$attachment;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(UriFile uriFile) {
            if (uriFile == null || !uriFile.isFile()) {
                return;
            }
            UploadAttachment uploadAttachment = new UploadAttachment();
            uploadAttachment.setAttachment(this.f65877a);
            uploadAttachment.setAttachmentType(this.f65877a.getAttachmentType());
            uploadAttachment.setId(ShowNoteFragmentNew.this.m71445Ie());
            uploadAttachment.setFrom(C10883e.f36841Y);
            C40307a.m163711e().mo63263l(uploadAttachment);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$b0 */
    public class C18226b0 implements InterfaceC6418t {
        public C18226b0() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t
        /* renamed from: a */
        public void mo23312a(C6414o client, int state) {
            ShowNoteFragmentNew.this.m71418Eh();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$b1 */
    public class DialogInterfaceOnClickListenerC18227b1 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f65880a;

        public DialogInterfaceOnClickListenerC18227b1(final int val$pos) {
            this.f65880a = val$pos;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
            showNoteFragmentNew.m71807pe(this.f65880a, showNoteFragmentNew.f65811l, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$b2 */
    public class C18228b2 implements Observer<C32518b<TData<ReplyPosition>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$b2$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                ShowNoteFragmentNew.this.m71446If();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C18228b2() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<ReplyPosition>> tDataApiResponse) {
            String errorMsg;
            if (tDataApiResponse.m132375f()) {
                return;
            }
            ShowNoteFragmentNew.this.f65847u.setVisibility(8);
            TData<ReplyPosition> tData = tDataApiResponse.f125855c;
            if (tData != null && tData.getResult() == 1 && tData.getData() != null) {
                ReplyPosition data = tData.getData();
                if (!ShowNoteFragmentNew.this.f65798h3) {
                    ShowNoteFragmentNew.this.f65755W0 = data.getRecord();
                    ShowNoteFragmentNew.this.f65765Y0 = data.getAllCount();
                    ShowNoteFragmentNew.this.f65690G2 = data.getLastValue();
                    ShowNoteFragmentNew.this.f65706K2 = data.getHasPreviousReply();
                    ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
                    showNoteFragmentNew.f65832q1 = ((showNoteFragmentNew.f65831q.size() + ShowNoteFragmentNew.this.m71542Wd()) / 20) + 1;
                    ShowNoteFragmentNew.this.f65710L2 = 1;
                } else {
                    ShowNoteFragmentNew.this.f65694H2 = data.getLastValue();
                    ShowNoteFragmentNew showNoteFragmentNew2 = ShowNoteFragmentNew.this;
                    showNoteFragmentNew2.f65836r1 = ((showNoteFragmentNew2.f65835r.size() + ShowNoteFragmentNew.this.m71777Xd(data.getRecord())) / 100) + 1;
                    ShowNoteFragmentNew.this.f65714M2 = 1;
                }
                ShowNoteFragmentNew.this.m71417Ef();
                return;
            }
            String str = "加载失败";
            if (tData != null && tData.getResult() == -1) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("isDelete", true);
                bundle.putLong(C33668q.f128739i, ShowNoteFragmentNew.this.f65760X0);
                bundle.putString(RemoteMessageConst.MSGID, ShowNoteFragmentNew.this.f65824o1);
                ShowNoteFragmentNew.this.f65808k1.putExtras(bundle);
                String errorMsg2 = tData.getErrorMsg();
                if (!C26117w.m106865q(errorMsg2)) {
                    str = errorMsg2;
                }
                C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, str).m23623s();
                ShowNoteFragmentNew.this.f65799i.onBackPressed();
                return;
            }
            ShowNoteFragmentNew.this.f65851v.setVisibility(0);
            ShowNoteFragmentNew.this.f65851v.setOnClickListener(new a());
            if (tData != null) {
                errorMsg = tData.getErrorMsg();
            } else {
                errorMsg = "";
            }
            if (!C26117w.m106865q(errorMsg)) {
                str = errorMsg;
            }
            ShowNoteFragmentNew.this.f65755W0 = 0;
            ShowNoteFragmentNew.this.m71417Ef();
            C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, str).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$b3 */
    public class C18229b3 implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f65884a;

        public C18229b3(final String val$value) {
            this.f65884a = val$value;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            if (ShowNoteFragmentNew.this.f65848u1 == null || ShowNoteFragmentNew.this.f65717N1 == null) {
                return;
            }
            ShowNoteFragmentNew.this.f65848u1.m30638z0(this.f65884a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$c */
    public class C18230c implements InterfaceC40499d<List<TopicImage>> {

        /* renamed from: a */
        public final /* synthetic */ int f65886a;

        public C18230c(final int val$pos) {
            this.f65886a = val$pos;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<TopicImage> topicImages) {
            if (topicImages == null || topicImages.isEmpty()) {
                return;
            }
            TopicImageViewerActivity.m60138J5(ShowNoteFragmentNew.this, topicImages, this.f65886a, true, 65315);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$c0 */
    public class DialogInterfaceOnClickListenerC18231c0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18231c0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew.this.m71530Ug();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$c1 */
    public class DialogInterfaceOnClickListenerC18232c1 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f65889a;

        public DialogInterfaceOnClickListenerC18232c1(final int val$pos) {
            this.f65889a = val$pos;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
            showNoteFragmentNew.m71807pe(this.f65889a, showNoteFragmentNew.f65811l, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$c2 */
    public class C18233c2 implements C21127j.b {
        public C18233c2() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            if (ShowNoteFragmentNew.this.f65709L1 != null) {
                ShowNoteFragmentNew.this.f65709L1.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$c3 */
    public class C18234c3 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f65892a;

        public C18234c3(final String val$url) {
            this.f65892a = val$url;
        }

        /* renamed from: a */
        public Void m71837a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C33627c.m135959g(this.f65892a);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM71837a = m71837a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM71837a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$d */
    public class C18235d implements InterfaceC40498c<List<TopicImage>> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f65894a;

        public C18235d(final ArrayList val$openImages) {
            this.f65894a = val$openImages;
        }

        /* renamed from: a */
        public List<TopicImage> m71838a() {
            NoteImage noteImageM163669p;
            File file;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f65894a.size(); i11++) {
                String url = ((OpenImage) this.f65894a.get(i11)).getUrl();
                if (!C26117w.m106867s(url)) {
                    if (url.startsWith("http")) {
                        String strM98171b = ImageUrlBuilder.m98169l(url).m98176g().m98171b();
                        if (!C26117w.m106867s(strM98171b)) {
                            noteImageM163669p = C40302u.m163653k(ShowNoteFragmentNew.this.getActivity()).m163671r(strM98171b);
                        } else {
                            noteImageM163669p = null;
                        }
                        if (noteImageM163669p == null) {
                            noteImageM163669p = new NoteImage();
                            noteImageM163669p.setImgUrl(url);
                        }
                    } else {
                        if (url.startsWith("file://")) {
                            url = url.replaceFirst("file://", "");
                        } else {
                            String strM30139e = PastedImageUploadHelper.m30139e(url);
                            if (!C26117w.m106867s(strM30139e)) {
                                url = strM30139e;
                            }
                        }
                        noteImageM163669p = C40302u.m163653k(ShowNoteFragmentNew.this.getActivity()).m163669p(url);
                        if (noteImageM163669p == null) {
                            noteImageM163669p = new NoteImage();
                            if (url.startsWith("/")) {
                                noteImageM163669p.setLocalPath(url);
                            } else {
                                noteImageM163669p.setImgUrl(url);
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
            }
            ShowNoteFragmentNew.this.m71454Jg(arrayList);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<TopicImage> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<TopicImage> listM71838a = m71838a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM71838a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$d0 */
    public class C18236d0 implements Observer<PreloadData> {
        public C18236d0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable PreloadData data) {
            boolean zM106852d;
            ShowNoteFragmentNew.this.f65771Z2 = data;
            if (data == null) {
                ShowNoteFragmentNew.this.f65767Y2 = null;
            } else {
                ShowNoteFragmentNew.this.f65767Y2 = data.getResult();
                if (data.getNoteInfo() != null) {
                    ShowNoteFragmentNew.this.f65811l = data.getNoteInfo();
                }
            }
            C6335d.m22919d().mo22909i("loadNoteBody", "-------getNotePreloadData--" + ShowNoteFragmentNew.this.f65717N1.toString());
            C6335d.m22919d().mo22909i("console", "-------initYedtior--------111121");
            if (ShowNoteFragmentNew.this.f65713M1.getPreloadWebView().m4637x() && ShowNoteFragmentNew.this.f65848u1 != null) {
                C6335d.m22919d().mo22909i("console", "-------initYedtior--------11122222");
                ShowNoteFragmentNew.this.f65802i3 = true;
                if (data == null || data.getNoteInfo() == null) {
                    zM106852d = false;
                } else {
                    ShowNoteFragmentNew.this.f65811l = data.getNoteInfo();
                    zM106852d = C26117w.m106852d(data.getNoteInfo().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid());
                }
                ShowNoteFragmentNew.this.f65848u1.m30587m1(C26117w.m106867s(ShowNoteFragmentNew.this.f65767Y2) ? "{}" : ShowNoteFragmentNew.this.f65767Y2, ShowNoteFragmentNew.this.m71445Ie(), zM106852d);
                ShowNoteFragmentNew.this.f65713M1.getPreloadWebView().m4624I(true);
                ShowNoteFragmentNew.this.f65828p1 = true;
                ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
                showNoteFragmentNew.m71809pg(showNoteFragmentNew.f65810k3);
            }
            if (ShowNoteFragmentNew.this.f65848u1 != null && ShowNoteFragmentNew.this.f65811l != null) {
                ShowNoteFragmentNew.this.f65848u1.m30545b3(ShowNoteFragmentNew.this.f65811l.getCreaterPuid() + "");
            }
            ShowNoteFragmentNew showNoteFragmentNew2 = ShowNoteFragmentNew.this;
            showNoteFragmentNew2.m71739Ah(showNoteFragmentNew2.f65811l);
            if (ShowNoteFragmentNew.this.f65811l != null && ShowNoteFragmentNew.this.f65811l.getEditStatus() == 2 && C26117w.m106852d(ShowNoteFragmentNew.this.f65811l.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                ShowNoteFragmentNew showNoteFragmentNew3 = ShowNoteFragmentNew.this;
                showNoteFragmentNew3.m71800le(showNoteFragmentNew3.f65811l.getCid());
                ShowNoteFragmentNew showNoteFragmentNew4 = ShowNoteFragmentNew.this;
                showNoteFragmentNew4.m71624je(showNoteFragmentNew4.getString(C8207R.string.note_has_been_delete));
                return;
            }
            if (ShowNoteFragmentNew.this.f65811l == null || !((ShowNoteFragmentNew.this.f65811l.getEditStatus() == 3 || ShowNoteFragmentNew.this.f65811l.getEditStatus() == 1 || ShowNoteFragmentNew.this.f65811l.getEditStatus() == 4) && C26117w.m106852d(ShowNoteFragmentNew.this.f65811l.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()))) {
                ShowNoteFragmentNew.this.m71452Je(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$d1 */
    public class C18237d1 implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Note f65897a;

        public C18237d1(final Note val$mLocalNote) {
            this.f65897a = val$mLocalNote;
        }

        /* renamed from: a */
        public Boolean m71840a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26117w.m106867s(ShowNoteFragmentNew.this.f65681E1) && C26117w.m106867s(ShowNoteFragmentNew.this.f65788e2) && C26117w.m106867s(ShowNoteFragmentNew.this.f65722O2) && this.f65897a != null && (C26117w.m106867s(ShowNoteFragmentNew.this.f65776b0) || C26117w.m106867s(ShowNoteFragmentNew.this.f65772a0))) {
                NoteBook noteBookM67176C = ShowNoteFragmentNew.this.f65737S.m67176C(this.f65897a.getNotebookCid());
                if (noteBookM67176C != null) {
                    ShowNoteFragmentNew.this.f65776b0 = noteBookM67176C.getName();
                    ShowNoteFragmentNew.this.f65772a0 = noteBookM67176C.getCid();
                }
                if (C26117w.m106867s(ShowNoteFragmentNew.this.f65772a0)) {
                    ShowNoteFragmentNew.this.f65776b0 = "根目录";
                }
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
            showNoteFragmentNew.m71455Jh(showNoteFragmentNew.f65772a0, ShowNoteFragmentNew.this.f65787e1, ShowNoteFragmentNew.this.f65790f1);
            Boolean bool2 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM71840a = m71840a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM71840a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$d2 */
    public class C18238d2 implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ String f65899a;

        /* renamed from: b */
        public final /* synthetic */ String f65900b;

        public C18238d2(final String val$notebookCid, final String val$finalNotebookName) {
            this.f65899a = val$notebookCid;
            this.f65900b = val$finalNotebookName;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            if (noteBook != null || C26117w.m106867s(this.f65899a)) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("noteBook", noteBook);
                C8107h.m31046a(ShowNoteFragmentNew.this.f65799i, NoteListResultFragment.class, bundle);
            } else {
                if (C26117w.m106867s(this.f65899a)) {
                    return;
                }
                String str = this.f65900b;
                Intent intent = new Intent(ShowNoteFragmentNew.this.f65799i, (Class<?>) ShareNoteListActivity.class);
                intent.putExtra("noteBookCid", this.f65899a);
                if (ShowNoteFragmentNew.this.f65811l != null) {
                    str = str + "(" + ShowNoteFragmentNew.this.f65811l.getCreaterName() + ")";
                }
                intent.putExtra("noteBookName", str);
                ShowNoteFragmentNew.this.startActivity(intent);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$d3 */
    public class RunnableC18239d3 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$y;

        public RunnableC18239d3(final int val$y) {
            this.val$y = val$y;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ShowNoteFragmentNew.this.f65693H1 != null && ShowNoteFragmentNew.this.f65693H1.canScrollVertically(2) && ShowNoteFragmentNew.this.f65717N1 != null) {
                int scale = (int) (this.val$y * ShowNoteFragmentNew.this.f65717N1.getScale());
                View view = (View) ShowNoteFragmentNew.this.f65713M1.getParent();
                if (scale < (-view.getTop()) || scale > (-view.getTop()) + ShowNoteFragmentNew.this.f65693H1.getHeight()) {
                    ShowNoteFragmentNew.this.f65693H1.scrollBy(0, (scale + view.getTop()) - (ShowNoteFragmentNew.this.f65693H1.getHeight() / 2));
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$e */
    public class C18240e implements InterfaceC40499d<List<TopicImage>> {

        /* renamed from: a */
        public final /* synthetic */ int f65902a;

        public C18240e(final int val$pos) {
            this.f65902a = val$pos;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<TopicImage> topicImages) {
            if (topicImages == null || topicImages.isEmpty()) {
                return;
            }
            TopicImageViewerActivity.m60138J5(ShowNoteFragmentNew.this, topicImages, this.f65902a, true, 65315);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$e0 */
    public class C18241e0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f65904a;

        public C18241e0(final String val$cid) {
            this.f65904a = val$cid;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23290c.m93291f().m93294d(this.f65904a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$e1 */
    public class C18242e1 implements InterfaceC40499d<Note> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f65906a;

        public C18242e1(final MediatorLiveData val$liveData) {
            this.f65906a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            MediatorLiveData mediatorLiveData = this.f65906a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(note);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            MediatorLiveData mediatorLiveData = this.f65906a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$e2 */
    public class C18243e2 implements Comparator<TopicReply> {
        public C18243e2() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TopicReply lhs, TopicReply rhs) {
            if (lhs.getTop() == rhs.getTop()) {
                if (lhs.getChoice() == rhs.getChoice()) {
                    if (ShowNoteFragmentNew.this.f65700J.getOrders() == 2) {
                        return Long.compare(lhs.getCreate_time(), rhs.getCreate_time());
                    }
                    return Long.compare(rhs.getCreate_time(), lhs.getCreate_time());
                }
                return Integer.compare(rhs.getChoice(), lhs.getChoice());
            }
            return Integer.compare(rhs.getTop(), lhs.getTop());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$e3 */
    public class C18244e3 implements InterfaceC33090c {
        public C18244e3() {
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: a */
        public void mo29720a() {
            if (ShowNoteFragmentNew.this.f65848u1 != null) {
                ShowNoteFragmentNew.this.f65848u1.m30504R2();
            }
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: b */
        public void mo29721b() {
            ShowNoteFragmentNew.this.mo71781b2(SocialConstants.PARAM_IMG_URL);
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$f */
    public class C18245f implements InterfaceC40498c<List<TopicImage>> {

        /* renamed from: a */
        public final /* synthetic */ List f65910a;

        public C18245f(final List val$list_image) {
            this.f65910a = val$list_image;
        }

        /* renamed from: a */
        public List<TopicImage> m71845a() {
            NoteImage noteImageM163669p;
            File file;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f65910a.size(); i11++) {
                String strReplaceFirst = (String) this.f65910a.get(i11);
                if (!C26117w.m106867s(strReplaceFirst)) {
                    if (strReplaceFirst.startsWith("http")) {
                        String strM98171b = ImageUrlBuilder.m98169l(strReplaceFirst).m98176g().m98171b();
                        if (!C26117w.m106867s(strM98171b)) {
                            noteImageM163669p = C40302u.m163653k(ShowNoteFragmentNew.this.getActivity()).m163671r(strM98171b);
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
                        } else {
                            String strM30139e = PastedImageUploadHelper.m30139e(strReplaceFirst);
                            if (!C26117w.m106867s(strM30139e)) {
                                strReplaceFirst = strM30139e;
                            }
                        }
                        noteImageM163669p = C40302u.m163653k(ShowNoteFragmentNew.this.getActivity()).m163669p(strReplaceFirst);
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
            }
            ShowNoteFragmentNew.this.m71454Jg(arrayList);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<TopicImage> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<TopicImage> listM71845a = m71845a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM71845a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$f0 */
    public class C18246f0 implements Observer<C32518b<TData<NoteInfo>>> {
        public C18246f0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<NoteInfo>> tDataApiResponse) {
            String strM107913D;
            if (tDataApiResponse.m132375f()) {
                return;
            }
            C6335d.m22919d().mo22909i("loadNoteBody", "-------start--33333--" + System.currentTimeMillis());
            ShowNoteFragmentNew.this.f65847u.setVisibility(8);
            if (ShowNoteFragmentNew.this.f65721O1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                ShowNoteFragmentNew.this.f65721O1.m74360p();
            }
            ShowNoteFragmentNew.this.f65773a1 = true;
            TData<NoteInfo> tData = tDataApiResponse.f125855c;
            if (tData == null) {
                if (C26117w.m106867s(ShowNoteFragmentNew.this.f65767Y2)) {
                    ShowNoteFragmentNew.this.f65851v.setVisibility(0);
                } else {
                    ShowNoteFragmentNew.this.f65851v.setVisibility(8);
                }
                ShowNoteFragmentNew.this.m71638lh(C41628a.m168537a(tDataApiResponse.f125856d));
                return;
            }
            if (tData.getResult() != 1 || tData.getData() == null) {
                if (C26117w.m106867s(ShowNoteFragmentNew.this.f65767Y2)) {
                    ShowNoteFragmentNew.this.f65851v.setVisibility(0);
                } else {
                    ShowNoteFragmentNew.this.f65851v.setVisibility(8);
                }
                String errorMsg = tData.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "笔记正文加载失败了";
                }
                String msg = tData.getMsg();
                if (!C26117w.m106867s(msg)) {
                    try {
                        if (new JSONObject(msg).optInt(LabelVersions.DELETED, 0) == 1) {
                            if (ShowNoteFragmentNew.this.f65811l == null) {
                                ShowNoteFragmentNew.this.f65811l = new NoteInfo();
                            }
                            ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
                            showNoteFragmentNew.m71800le(showNoteFragmentNew.m71445Ie());
                            ShowNoteFragmentNew.this.f65811l.setCid(ShowNoteFragmentNew.this.m71445Ie());
                            ShowNoteFragmentNew.this.m71624je(errorMsg);
                            return;
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                ShowNoteFragmentNew.this.m71638lh(errorMsg);
                return;
            }
            TMsg tMsg = new TMsg();
            tMsg.setResult(tData.getResult());
            tMsg.setErrorMsg(tData.getErrorMsg());
            CooperateNote cooperateNote = new CooperateNote();
            cooperateNote.setCurrentUser(new UserInfo(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getName(), AccountManager.m97946E().m97969F().getPic()));
            cooperateNote.setNote(tData.getData());
            tMsg.setMsg(cooperateNote);
            try {
                strM107913D = C41243d.m166798a().m107913D(tMsg);
                try {
                    ShowNoteFragmentNew.this.f65752V2 = strM107913D;
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                strM107913D = "";
            }
            ShowNoteFragmentNew.this.f65822n3 = tMsg;
            ShowNoteFragmentNew.this.f65811l = tData.getData();
            if (ShowNoteFragmentNew.this.f65811l != null) {
                if (ShowNoteFragmentNew.this.f65848u1 != null && ShowNoteFragmentNew.this.f65811l != null) {
                    ShowNoteFragmentNew.this.f65848u1.m30545b3(ShowNoteFragmentNew.this.f65811l.getCreaterPuid() + "");
                }
                if (ShowNoteFragmentNew.this.f65674C2 == 3 && !C26117w.m106852d(ShowNoteFragmentNew.this.f65811l.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) && ShowNoteFragmentNew.this.f65811l.getOpenedState() == 0 && ShowNoteFragmentNew.this.f65811l.getUserAuth() != null && ShowNoteFragmentNew.this.f65811l.getUserAuth().getOperationAuth() != null && ShowNoteFragmentNew.this.f65811l.getUserAuth().getOperationAuth().getUpdate() == 0 && !ShowNoteFragmentNew.this.f65814l3) {
                    ShowNoteFragmentNew showNoteFragmentNew2 = ShowNoteFragmentNew.this;
                    showNoteFragmentNew2.m71638lh(showNoteFragmentNew2.getString(C8207R.string.note_detail_private_preview_tip));
                    ShowNoteFragmentNew.this.m71631ke();
                    return;
                }
                if (ShowNoteFragmentNew.this.f65811l.getCategory() == 3) {
                    ShowNoteFragmentNew.this.m71562Ze();
                }
                EventBus.getDefault().post(new C32626x(ShowNoteFragmentNew.this.f65811l, false));
                ShowNoteFragmentNew showNoteFragmentNew3 = ShowNoteFragmentNew.this;
                showNoteFragmentNew3.m71754Hh(showNoteFragmentNew3.f65811l, strM107913D);
                ShowNoteFragmentNew showNoteFragmentNew4 = ShowNoteFragmentNew.this;
                showNoteFragmentNew4.f65776b0 = showNoteFragmentNew4.f65811l.getNotebookName();
                ShowNoteFragmentNew showNoteFragmentNew5 = ShowNoteFragmentNew.this;
                showNoteFragmentNew5.f65790f1 = showNoteFragmentNew5.f65811l.getCreaterPuid();
                ShowNoteFragmentNew showNoteFragmentNew6 = ShowNoteFragmentNew.this;
                showNoteFragmentNew6.f65787e1 = showNoteFragmentNew6.f65811l.getCreaterId();
                ShowNoteFragmentNew showNoteFragmentNew7 = ShowNoteFragmentNew.this;
                showNoteFragmentNew7.f65772a0 = showNoteFragmentNew7.f65811l.getNotebookCid();
                if (ShowNoteFragmentNew.this.f65775a3 != null) {
                    ShowNoteFragmentNew.this.f65775a3.m70107s(ShowNoteFragmentNew.this.f65811l.getUserAuth());
                }
                ShowNoteFragmentNew.this.m71556Ye();
                ShowNoteFragmentNew.this.m71672qf();
            }
            ShowNoteFragmentNew.this.m71749Fe();
            C6335d.m22919d().mo22909i("loadNoteBody", "-------handleConvertData--" + ShowNoteFragmentNew.this.f65717N1.toString());
            ShowNoteFragmentNew.this.m71797jf(false, true, false, strM107913D);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$f1 */
    public class C18247f1 implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ Note f65913a;

        public C18247f1(final Note val$note) {
            this.f65913a = val$note;
        }

        /* renamed from: a */
        public Note m71847a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM67271v = C17335g.m67238p(ShowNoteFragmentNew.this.getContext()).m67271v(this.f65913a.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM67271v;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM71847a = m71847a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM71847a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$f2 */
    public class RunnableC18248f2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18248f2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ShowNoteFragmentNew.this.f65693H1.canScrollVertically(1) && !ShowNoteFragmentNew.this.f65693H1.canScrollVertically(-1)) {
                ShowNoteFragmentNew.this.f65709L1.m18563Q0(true);
            } else {
                ShowNoteFragmentNew.this.f65709L1.m18563Q0(false);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$f3 */
    public class C18249f3 extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$f3$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public a(final Attachment val$attachment) {
                this.val$attachment = val$attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ShowNoteFragmentNew.this.m71497Pd(this.val$attachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$f3$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$uploadAttachment;

            public b(final UploadAttachment val$uploadAttachment) {
                this.val$uploadAttachment = val$uploadAttachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ShowNoteFragmentNew.this.m71764Qd(this.val$uploadAttachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$f3$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ StringBuilder val$aids;
            final /* synthetic */ List val$attachments;

            public c(final List val$attachments, final StringBuilder val$aids) {
                this.val$attachments = val$attachments;
                this.val$aids = val$aids;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ShowNoteFragmentNew.this.f65856w1.m29275j(this.val$attachments);
                ShowNoteFragmentNew.this.m71511Re(this.val$aids.toString());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18249f3() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            AttChatCourse att_chat_course;
            if (!C26117w.m106867s(result)) {
                try {
                    ArrayList<Attachment> arrayListM156011c = C37914j.m156011c(result);
                    if (arrayListM156011c != null && !arrayListM156011c.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder();
                        for (Attachment attachment : arrayListM156011c) {
                            if (attachment != null) {
                                if (attachment.getAttachmentType() == 15 && (att_chat_course = attachment.getAtt_chat_course()) != null && att_chat_course.getAtype() == 41) {
                                    sb2.append(att_chat_course.getAid() + "");
                                    sb2.append(",");
                                }
                                if (attachment.getAttachmentType() == 29 && attachment.getAtt_video() != null && C26117w.m106867s(attachment.getAtt_video().getObjectId2()) && C26117w.m106867s(attachment.getAtt_video().getObjectId2())) {
                                    ShowNoteFragmentNew.this.f65823o.post(new a(attachment));
                                } else if (attachment.getAttachmentType() == 26 && attachment.getAtt_voice() != null && C26117w.m106867s(attachment.getAtt_voice().getObjectId2()) && C26117w.m106867s(attachment.getAtt_voice().getObjectId2())) {
                                    ShowNoteFragmentNew.this.f65823o.post(new b(ShowNoteFragmentNew.this.m71597fe(attachment)));
                                }
                            }
                        }
                        ShowNoteFragmentNew.this.f65823o.post(new c(arrayListM156011c, sb2));
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$g */
    public class C18250g implements Observer<Note> {
        public C18250g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note == null || note.getEditStatus() == 3 || note.getEditStatus() == 1 || note.getEditStatus() == 4) {
                return;
            }
            PPTActiveController.m25585e().m25589h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$g0 */
    public class C18251g0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65917a;

        /* renamed from: b */
        public final /* synthetic */ String f65918b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$g0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C17373o.m67576n(ShowNoteFragmentNew.this.getContext()).m67579j(ShowNoteFragmentNew.this.f65811l.getCid(), null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18251g0(final NoteInfo val$note, final String val$data) {
            this.f65917a = val$note;
            this.f65918b = val$data;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23290c.m93291f().m93302m(this.f65917a.getCid(), this.f65918b, this.f65917a.getVersion());
            if (C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), this.f65917a.getCreaterId()) || C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f65917a.getCreaterPuid())) {
                Note noteM67335w = ShowNoteFragmentNew.this.f65733R.m67335w(this.f65917a.getCid());
                if ((noteM67335w == null || this.f65917a.getVersion() <= noteM67335w.getVersion()) && noteM67335w != null && ((!C26117w.m106867s(noteM67335w.getCoopResource()) || C26117w.m106867s(this.f65917a.getCoopResource())) && (noteM67335w.getEditorData() != null || this.f65917a.getEditorData() == null))) {
                    if (noteM67335w.getEditStatus() != 0 && noteM67335w.getEditStatus() != 5) {
                        ShowNoteFragmentNew.this.f65823o.post(new a());
                    }
                } else {
                    ArrayList<Attachment> attachment = this.f65917a.getAttachment();
                    if (attachment != null && !attachment.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<Attachment> it = attachment.iterator();
                        while (it.hasNext()) {
                            String strM31747b = C8280a.m31747b(it.next());
                            if (!C26117w.m106867s(strM31747b)) {
                                jSONArray.put(strM31747b);
                            }
                        }
                        if (jSONArray.length() > 0) {
                            this.f65917a.setAttachTitles(jSONArray.toString());
                        }
                    }
                    ShowNoteFragmentNew.this.f65733R.m67297H(this.f65917a);
                }
                ArrayList<NoteImage> imgs = this.f65917a.getImgs();
                if (imgs != null) {
                    for (NoteImage noteImage : imgs) {
                        NoteImage noteImageM163666m = C40302u.m163653k(ShowNoteFragmentNew.this.getContext()).m163666m(noteImage.getCode());
                        if (noteImageM163666m != null) {
                            noteImage.setLocalPath(noteImageM163666m.getLocalPath());
                            noteImage.setLocalFileTime(noteImageM163666m.getLocalFileTime());
                        }
                        C40302u.m163653k(ShowNoteFragmentNew.this.getContext()).m163676y(noteImage);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$g1 */
    public class C18252g1 implements Observer<C32518b<TData<NoteInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ int f65920a;

        public C18252g1(final int val$pos) {
            this.f65920a = val$pos;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteInfo>> tDataApiResponse) {
            String errorMsg = "获取协作笔记草稿失败";
            if (tDataApiResponse.m132376g()) {
                TData<NoteInfo> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1 && tData.getData() != null) {
                    NoteInfo data = tData.getData();
                    NoteInfo noteInfo = (NoteInfo) C22765e0.m91329a(ShowNoteFragmentNew.this.f65811l);
                    if (data.getEditorData() != null && !C26117w.m106867s(data.getEditorData().getContent())) {
                        noteInfo.getEditorData().setContent(data.getEditorData().getContent());
                        noteInfo.setContent(data.getContent());
                    }
                    ShowNoteFragmentNew.this.m71785ch(this.f65920a, noteInfo);
                    return;
                }
                if (tData != null && !C26117w.m106867s(tData.getErrorMsg())) {
                    errorMsg = tData.getErrorMsg();
                }
                C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, errorMsg).m23623s();
                return;
            }
            if (tDataApiResponse.m132373d()) {
                C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, "获取协作笔记草稿失败").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$g2 */
    public class RunnableC18253g2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        public RunnableC18253g2(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoteFragmentNew.this.f65693H1.scrollToPosition(this.val$position + 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$g3 */
    public class ViewTreeObserverOnGlobalLayoutListenerC18254g3 implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC18254g3() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ShowNoteFragmentNew.this.f65859x.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ShowNoteFragmentNew.this.m71809pg(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$h */
    public class C18255h implements InterfaceC8101b {
        public C18255h() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int what, Bundle message) {
            if (what != 14720 || message == null) {
                return;
            }
            try {
                String string = message.getString("value");
                if (C26117w.m106867s(string)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(string);
                if (C26117w.m106852d(C23252g.f85767t, jSONObject.optString("typeflag"))) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString(C39569b.a.f143600m));
                    if (!ShowNoteFragmentNew.this.f65744T3) {
                        ShowNoteFragmentNew.this.f65740S3 = true;
                    }
                    String strOptString = jSONObject2.optString("classId");
                    if (!ShowNoteFragmentNew.this.f65744T3) {
                        ShowNoteFragmentNew.this.f65719N3 = true;
                        if (ShowNoteFragmentNew.this.f65740S3) {
                            ShowNoteFragmentNew.this.f65715M3 = true;
                            ShowNoteFragmentNew.this.f65719N3 = false;
                        }
                    }
                    if (!C26117w.m106867s(strOptString)) {
                        ShowNoteFragmentNew.this.f65664A1 = strOptString;
                        ShowNoteFragmentNew.this.f65848u1.m30525W2(ShowNoteFragmentNew.this.f65664A1);
                    }
                    if (ShowNoteFragmentNew.this.f65744T3) {
                        ShowNoteFragmentNew.this.m71390Ag();
                        ShowNoteFragmentNew.this.f65744T3 = false;
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$h0 */
    public class C18256h0 implements InterfaceC40498c<Note> {
        public C18256h0() {
        }

        /* renamed from: a */
        public Note m71850a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26117w.m106867s(ShowNoteFragmentNew.this.f65681E1) && C26117w.m106867s(ShowNoteFragmentNew.this.f65788e2) && C26117w.m106867s(ShowNoteFragmentNew.this.f65722O2)) {
                Note noteM67335w = ShowNoteFragmentNew.this.f65733R.m67335w(ShowNoteFragmentNew.this.f65815m);
                if (noteM67335w != null && noteM67335w.getEditStatus() != 2) {
                    ShowNoteFragmentNew.this.f65804j1 = true;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return noteM67335w;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM71850a = m71850a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM71850a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$h1 */
    public class C18257h1 implements Observer<C32518b<TMsg<NoteInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ int f65925a;

        public C18257h1(final int val$pos) {
            this.f65925a = val$pos;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<NoteInfo>> tDataApiResponse) {
            TMsg<NoteInfo> tMsg;
            if (tDataApiResponse.m132375f()) {
                return;
            }
            if (tDataApiResponse.m132376g() && (tMsg = tDataApiResponse.f125855c) != null && tMsg.getResult() == 1 && tMsg.getMsg() != null) {
                NoteInfo msg = tMsg.getMsg();
                NoteInfo noteInfo = (NoteInfo) C22765e0.m91329a(ShowNoteFragmentNew.this.f65811l);
                if (msg.getEditorData() != null && !C26117w.m106867s(msg.getEditorData().getContent())) {
                    noteInfo.getEditorData().setContent(msg.getEditorData().getContent());
                    noteInfo.setContent(msg.getContent());
                }
                msg.setIsSync(1);
                C17335g.m67238p(ShowNoteFragmentNew.this.f65799i).m67243F(msg);
            }
            ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
            showNoteFragmentNew.m71785ch(this.f65925a, showNoteFragmentNew.f65811l);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$h2 */
    public class C18258h2 implements Observer<C32518b<TData<CloudDiskFile1>>> {
        public C18258h2() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<CloudDiskFile1>> apiResponse) {
            if (C26119y.m106919e0(ShowNoteFragmentNew.this.f65799i)) {
                return;
            }
            if (apiResponse.m132375f()) {
                ShowNoteFragmentNew.this.f65847u.setVisibility(0);
                return;
            }
            if (!apiResponse.m132376g()) {
                if (apiResponse.m132373d()) {
                    ShowNoteFragmentNew.this.f65847u.setVisibility(8);
                    C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, "导出失败").m23623s();
                    return;
                }
                return;
            }
            ShowNoteFragmentNew.this.f65847u.setVisibility(8);
            TData<CloudDiskFile1> tData = apiResponse.f125855c;
            if (tData == null) {
                C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, "导出失败").m23623s();
                return;
            }
            if (tData.getResult() != 1) {
                C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, tData.getErrorMsg()).m23623s();
                return;
            }
            CloudDiskFile1 data = tData.getData();
            if (data == null) {
                C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, "导出失败").m23623s();
                return;
            }
            if (C26117w.m106852d(data.getPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                data.setPuid("");
            }
            ShowNoteFragmentNew.this.m71570af(data);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$h3 */
    public final class ViewOnClickListenerC18259h3 implements View.OnClickListener {
        public ViewOnClickListenerC18259h3() {
        }

        public /* synthetic */ ViewOnClickListenerC18259h3(ShowNoteFragmentNew showNoteFragmentNew, C18321w c18321w) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                ShowNoteFragmentNew.this.f65799i.onBackPressed();
            } else if (id2 == C8207R.id.viewReload) {
                ShowNoteFragmentNew.this.f65851v.setVisibility(8);
                ShowNoteFragmentNew.this.m71452Je(0);
            } else if (id2 != C8207R.id.btnPraise && v11 != ShowNoteFragmentNew.this.f65749V) {
                if (id2 == C8207R.id.rlTakePhoto) {
                    ShowNoteFragmentNew.this.m71687sh();
                } else if (v11 == ShowNoteFragmentNew.this.f65754W) {
                    ShowNoteFragmentNew.this.m71770Tg();
                } else if (v11 == ShowNoteFragmentNew.this.f65745U) {
                    ShowNoteFragmentNew.this.m71791ef(-1, false);
                } else if (id2 == C8207R.id.btnSelectImage) {
                    ShowNoteFragmentNew.this.m71782bf(1, -1, false);
                } else if (id2 == C8207R.id.rlLoadAll) {
                    ShowNoteFragmentNew.this.m71396Bf();
                } else if (v11 == ShowNoteFragmentNew.this.f65785d2) {
                    if (ShowNoteFragmentNew.this.f65684F != C10883e.f36858h0 && ShowNoteFragmentNew.this.f65684F != C10883e.f36856g0 && ShowNoteFragmentNew.this.f65684F != C10883e.f36860i0 && ShowNoteFragmentNew.this.f65684F != C10883e.f36891y) {
                        if (ShowNoteFragmentNew.this.f65826o3) {
                            if (ShowNoteFragmentNew.this.f65811l != null && ShowNoteFragmentNew.this.f65811l.getParent() != null && ShowNoteFragmentNew.this.f65811l.getParent().getCategory() == 5) {
                                ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
                                showNoteFragmentNew.m71577bg(showNoteFragmentNew.f65811l.getParent());
                                NBSActionInstrumentation.onClickEventExit();
                                return;
                            }
                            ShowNoteFragmentNew showNoteFragmentNew2 = ShowNoteFragmentNew.this;
                            showNoteFragmentNew2.m71598fg(showNoteFragmentNew2.f65772a0, ShowNoteFragmentNew.this.f65776b0);
                        }
                    } else {
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                } else if (v11 == ShowNoteFragmentNew.this.f65800i1) {
                    ShowNoteFragmentNew.this.m71782bf(3, -1, false);
                } else if (id2 == C8207R.id.mission_control) {
                    if (ShowNoteFragmentNew.this.f65723O3 == 1) {
                        ShowNoteFragmentNew.this.f65744T3 = false;
                        ShowNoteFragmentNew.this.m71557Yg();
                    } else {
                        ShowNoteFragmentNew.this.m71390Ag();
                    }
                } else if (id2 == C8207R.id.reply_bg) {
                    ShowNoteFragmentNew.this.m71790ee();
                } else if (v11 == ShowNoteFragmentNew.this.f65701J1) {
                    ShowNoteFragmentNew.this.f65849u2.setVisibility(8);
                    ShowNoteFragmentNew.this.getActivity().getWindow().setStatusBarColor(Color.parseColor("#FFFFFF"));
                    ShowNoteFragmentNew.this.f65714M2 = 0;
                    ShowNoteFragmentNew.this.f65702J2 = 0;
                    ShowNoteFragmentNew.this.f65694H2 = "";
                    ShowNoteFragmentNew.this.f65836r1 = 1;
                    if (ShowNoteFragmentNew.this.f65798h3) {
                        ShowNoteFragmentNew.this.f65798h3 = false;
                        ShowNoteFragmentNew.this.f65760X0 = 0L;
                        ShowNoteFragmentNew.this.f65688G = 0;
                    }
                    ShowNoteFragmentNew.this.f65705K1.setText(ShowNoteFragmentNew.this.f65799i.getString(C8207R.string.topiclist_code_Reply));
                    ShowNoteFragmentNew.this.f65839s.clear();
                    ShowNoteFragmentNew.this.f65835r.clear();
                    ShowNoteFragmentNew.this.f65775a3.notifyDataSetChanged();
                }
            } else {
                ShowNoteFragmentNew.this.m71802lg();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$i */
    public class C18260i implements InterfaceC24745b {
        public C18260i() {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24745b
        /* renamed from: a */
        public void mo25595a(int state) {
            ShowNoteFragmentNew.this.f65723O3 = state;
            ShowNoteFragmentNew.this.m71652ng();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$i0 */
    public class C18261i0 implements Observer<C32518b<String>> {
        public C18261i0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<String> stringApiResponse) {
            if (!stringApiResponse.m132375f() && stringApiResponse.m132376g()) {
                String str = stringApiResponse.f125855c;
                if (!C26117w.m106867s(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.optBoolean("status")) {
                            ShowNoteFragmentNew.this.f65779b3 = jSONObject.optString("data");
                            if (!C26117w.m106867s(ShowNoteFragmentNew.this.f65779b3)) {
                                if (C33328b.m135101a(ShowNoteFragmentNew.this.getActivity())) {
                                    ShowNoteFragmentNew.this.m71792eh();
                                } else {
                                    ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
                                    showNoteFragmentNew.m71724xg(showNoteFragmentNew.getActivity());
                                }
                            }
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$i1 */
    public class C18262i1 implements Observer<Object> {
        public C18262i1() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object object) {
            if (ShowNoteFragmentNew.this.f65828p1) {
                ShowNoteFragmentNew.this.m71631ke();
                return;
            }
            if (!C33960f.m137136l(ShowNoteFragmentNew.this.f65799i)) {
                ShowNoteFragmentNew.this.m71631ke();
                return;
            }
            ShowNoteFragmentNew.this.f65803j.destroyLoader(15);
            String strM86789N0 = C21883s.m86789N0(ShowNoteFragmentNew.this.getActivity(), ShowNoteFragmentNew.this.f65815m);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86789N0);
            ShowNoteFragmentNew.this.f65851v.setVisibility(8);
            if (!ShowNoteFragmentNew.this.f65769Z0) {
                ShowNoteFragmentNew.this.f65847u.setVisibility(0);
            }
            ShowNoteFragmentNew.this.f65803j.initLoader(15, bundle, new C18264i3(ShowNoteFragmentNew.this, null));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$i2 */
    public class DialogInterfaceOnClickListenerC18263i2 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18263i2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew.this.f65719N3 = true;
            ShowNoteFragmentNew.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$i3 */
    public class C18264i3 implements LoaderManager.LoaderCallbacks<TData<NoteInfo>> {
        public C18264i3() {
        }

        public /* synthetic */ C18264i3(ShowNoteFragmentNew showNoteFragmentNew, C18321w c18321w) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<NoteInfo>> tDataLoader, TData<NoteInfo> data) {
            ShowNoteFragmentNew.this.f65803j.destroyLoader(15);
            ShowNoteFragmentNew.this.f65847u.setVisibility(8);
            if (C26119y.m106919e0(ShowNoteFragmentNew.this.f65799i)) {
                return;
            }
            if (data == null || data.getResult() != 1) {
                String errorMsg = data != null ? data.getErrorMsg() : "";
                if (C26117w.m106867s(errorMsg)) {
                    errorMsg = "删除失败,请稍后重试！";
                }
                C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, errorMsg).m23623s();
                return;
            }
            if (C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), ShowNoteFragmentNew.this.f65811l.getCreaterId()) || C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), ShowNoteFragmentNew.this.f65811l.getCreaterPuid())) {
                C32825f.m133578j().m133579A(ShowNoteFragmentNew.this.f65811l, ShowNoteFragmentNew.this.getContext().getApplicationContext());
            }
            ShowNoteFragmentNew.this.m71631ke();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<NoteInfo>> onCreateLoader(int i11, Bundle args) {
            if (i11 == 15) {
                return new NoteLoader(ShowNoteFragmentNew.this.f65799i, args, NoteInfo.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<NoteInfo>> tDataLoader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$j */
    public class C18265j implements C20397k.f {

        /* renamed from: a */
        public final /* synthetic */ AttNoteVideo f65934a;

        public C18265j(final AttNoteVideo val$noteVideo) {
            this.f65934a = val$noteVideo;
        }

        @Override // com.chaoxing.mobile.player.attachment.C20397k.f
        /* renamed from: a */
        public void mo71855a(String path, CloudObject cloudFile) {
            if (cloudFile == null) {
                return;
            }
            cloudFile.setScreenshot(this.f65934a.getCoverUrl());
            ShowNoteFragmentNew.this.f65845t2.setVisibility(0);
            ShowNoteFragmentNew.this.f65845t2.setVideoListener(ShowNoteFragmentNew.this.f65763X3);
            ShowNoteFragmentNew.this.f65845t2.m80725o(ShowNoteFragmentNew.this.getActivity(), cloudFile, this.f65934a.getFileTitle());
        }

        @Override // com.chaoxing.mobile.player.attachment.C20397k.f
        public void onError() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$j0 */
    public class ViewOnClickListenerC18266j0 implements View.OnClickListener {
        public ViewOnClickListenerC18266j0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShowNoteFragmentNew.this.m71816sg();
            ShowNoteFragmentNew.this.m71625jg();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$j1 */
    public class C18267j1 extends C34979o {

        /* renamed from: d */
        public final /* synthetic */ boolean f65937d;

        public C18267j1(final boolean val$isLocal) {
            this.f65937d = val$isLocal;
        }

        @Override // android.webkit.WebViewClient
        @Nullable
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            WebResourceResponse webResourceResponseM138918j = C34978n.m138918j(ShowNoteFragmentNew.this, view, request);
            return webResourceResponseM138918j != null ? webResourceResponseM138918j : super.shouldInterceptRequest(view, request);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (url.startsWith("www.")) {
                url = "http://" + url;
            }
            String scheme = Uri.parse(url).getScheme();
            if (url.startsWith("tel:")) {
                ShowNoteFragmentNew.this.m71806oh(url);
                return true;
            }
            if (url.startsWith(MailTo.MAILTO_SCHEME) || (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme) && !"ftp".equalsIgnoreCase(scheme))) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            C22799v0.m91519a(ShowNoteFragmentNew.this.f65799i, url);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            C6335d.m22919d().mo22909i("console", "-------onPageFinished--------view.getProgress()===" + view.getProgress());
            if (view.getProgress() == 100) {
                if (ShowNoteFragmentNew.this.f65713M1 != null) {
                    ShowNoteFragmentNew.this.f65713M1.getPreloadWebView().m4626K(true);
                }
                ShowNoteFragmentNew.this.m71830zg("----------onPageFinished---------isLocal===" + this.f65937d + "--------isPreload===" + ShowNoteFragmentNew.this.f65747U2);
                C16351k.m63142c("openNote", "html模板加载完成");
                C6335d.m22919d().mo22909i("console", "-------onPageFinished--------noteStr===" + ShowNoteFragmentNew.this.f65752V2);
                if (!C26117w.m106867s(ShowNoteFragmentNew.this.f65752V2)) {
                    ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
                    showNoteFragmentNew.m71813rf(this.f65937d, true, showNoteFragmentNew.f65747U2, ShowNoteFragmentNew.this.f65752V2);
                }
            }
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
            super.onReceivedHttpError(view, request, errorResponse);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            if (!C0112b.m563d() && !C0112b.m561b()) {
                handler.cancel();
            } else {
                handler.proceed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$j2 */
    public class DialogInterfaceOnClickListenerC18268j2 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18268j2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew.this.f65719N3 = true;
            ShowNoteFragmentNew.this.f65715M3 = false;
            ShowNoteFragmentNew.this.m71571ag();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$j3 */
    public class C18269j3 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public TopicReply f65940a;

        /* renamed from: b */
        public CooperateNoteReply f65941b;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 6) {
                return new DepDataLoader(ShowNoteFragmentNew.this.f65799i, args, String.class);
            }
            return null;
        }

        public C18269j3(TopicReply reply, CooperateNoteReply cooperateNoteReply) {
            this.f65940a = reply;
            this.f65941b = cooperateNoteReply;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            ShowNoteFragmentNew.this.f65803j.destroyLoader(6);
            ShowNoteFragmentNew.this.f65847u.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = data != null ? data.getErrorMsg() : "";
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，回复删除失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, errorMsg).m23623s();
                return;
            }
            C14183l.m54785a().m54786b();
            C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, data.getMsg()).m23623s();
            CooperateNoteReply cooperateNoteReply = this.f65941b;
            int i11 = 0;
            if (cooperateNoteReply == null) {
                for (int i12 = 0; i12 < ShowNoteFragmentNew.this.f65831q.size() + ShowNoteFragmentNew.this.m71542Wd(); i12++) {
                    TopicReply topicReply = (TopicReply) ShowNoteFragmentNew.this.f65831q.get(i12);
                    if (topicReply.getId() == this.f65940a.getId()) {
                        ShowNoteFragmentNew.this.f65831q.remove(i12);
                        if (ShowNoteFragmentNew.this.f65811l != null && ShowNoteFragmentNew.this.f65811l.getReply_count() > 0) {
                            ShowNoteFragmentNew.this.f65811l.setReply_count(ShowNoteFragmentNew.this.f65811l.getReply_count() - 1);
                            ShowNoteFragmentNew.this.f65811l.delS_praisecount(1);
                        }
                        ShowNoteFragmentNew.m71404D9(ShowNoteFragmentNew.this);
                        ShowNoteFragmentNew.this.m71756Ih();
                        EventBus.getDefault().post(new C32626x(ShowNoteFragmentNew.this.f65811l, true));
                        return;
                    }
                    for (int i13 = 0; topicReply.getSecond_data() != null && i13 < topicReply.getSecond_data().size(); i13++) {
                        if (topicReply.getSecond_data().get(i13).getId() == this.f65940a.getId()) {
                            topicReply.getSecond_data().remove(i13);
                            ShowNoteFragmentNew.this.m71756Ih();
                            EventBus.getDefault().post(new C32626x(ShowNoteFragmentNew.this.f65811l, true));
                            return;
                        }
                    }
                }
                return;
            }
            if (cooperateNoteReply != null) {
                if (cooperateNoteReply.getParent_id() == -1 && ShowNoteFragmentNew.this.f65848u1 != null) {
                    ShowNoteFragmentNew.this.f65848u1.m30439B2(this.f65941b.getSid2(), this.f65941b.getUuid());
                }
                Iterator it = ShowNoteFragmentNew.this.f65835r.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    CooperateNoteReply cooperateNoteReply2 = (CooperateNoteReply) it.next();
                    CooperateNoteReply cooperateNoteReply3 = this.f65941b;
                    if (cooperateNoteReply3 != null && cooperateNoteReply3.getParent_id() == -1) {
                        if (C26117w.m106852d(cooperateNoteReply2.getUuid(), this.f65941b.getUuid())) {
                            ShowNoteFragmentNew.this.f65835r.remove(cooperateNoteReply2);
                            break;
                        }
                    } else {
                        CooperateNoteReply cooperateNoteReply4 = this.f65941b;
                        if (cooperateNoteReply4 != null && cooperateNoteReply4.getParent_id() != -1 && this.f65941b.getParent_id() == cooperateNoteReply2.getId()) {
                            List<CooperateNoteReply> second_data = cooperateNoteReply2.getSecond_data();
                            Iterator<CooperateNoteReply> it2 = second_data.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                CooperateNoteReply next = it2.next();
                                if (next != null && C26117w.m106852d(next.getUuid(), this.f65941b.getUuid())) {
                                    second_data.remove(next);
                                    cooperateNoteReply2.setSecond_data(second_data);
                                    break;
                                }
                            }
                        }
                    }
                }
                String sid2 = this.f65941b.getSid2();
                while (true) {
                    if (i11 >= ShowNoteFragmentNew.this.f65839s.size()) {
                        break;
                    }
                    Parcelable parcelable = (Parcelable) ShowNoteFragmentNew.this.f65839s.get(i11);
                    CooperateNoteReply cooperateNoteReply5 = this.f65941b;
                    if (cooperateNoteReply5 != null && cooperateNoteReply5.getParent_id() == -1 && (parcelable instanceof NotePartReplyContent) && C26117w.m106852d(sid2, ((NotePartReplyContent) parcelable).getId())) {
                        ShowNoteFragmentNew.this.f65839s.remove(parcelable);
                        i11--;
                    }
                    if (parcelable instanceof CooperateNoteReply) {
                        CooperateNoteReply cooperateNoteReply6 = (CooperateNoteReply) parcelable;
                        if (this.f65941b != null && C26117w.m106852d(cooperateNoteReply6.getUuid(), this.f65941b.getUuid()) && C26117w.m106852d(cooperateNoteReply6.getUuid(), this.f65941b.getUuid())) {
                            ShowNoteFragmentNew.this.f65839s.remove(parcelable);
                            break;
                        }
                    }
                    i11++;
                }
            }
            if (ShowNoteFragmentNew.this.f65775a3 != null) {
                ShowNoteFragmentNew.this.f65775a3.notifyDataSetChanged();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$k */
    public class ViewOnClickListenerC18270k implements View.OnClickListener {
        public ViewOnClickListenerC18270k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ShowNoteFragmentNew.this.m71619ih(view);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$k0 */
    public class C18271k0 implements InterfaceC6378o {
        public C18271k0() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6378o
        /* renamed from: a */
        public void mo23176a(@NonNull CxAudioPlayer player) {
            ShowNoteFragmentNew.this.m71792eh();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$k1 */
    public class C18272k1 implements ValueCallback<String> {

        /* renamed from: a */
        public final /* synthetic */ boolean f65945a;

        /* renamed from: b */
        public final /* synthetic */ boolean f65946b;

        /* renamed from: c */
        public final /* synthetic */ boolean f65947c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$k1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ShowNoteFragmentNew.this.m71742Ce("");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$k1$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C18272k1 c18272k1 = C18272k1.this;
                ShowNoteFragmentNew.this.m71462Kg(c18272k1.f65946b, c18272k1.f65947c);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18272k1(final boolean val$updateContent, final boolean val$isLocal, final boolean val$isPreload) {
            this.f65945a = val$updateContent;
            this.f65946b = val$isLocal;
            this.f65947c = val$isPreload;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String s11) {
            if (this.f65945a) {
                ShowNoteFragmentNew.this.f65823o.postDelayed(new a(), 0L);
            }
            ShowNoteFragmentNew.this.f65823o.post(new b());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$k2 */
    public class C18273k2 implements ViewOnClickListenerC18545o0.a {
        public C18273k2() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18545o0.a
        /* renamed from: a */
        public void mo71858a() {
            ShowNoteFragmentNew.this.m71770Tg();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18545o0.a
        /* renamed from: c */
        public void mo71859c() {
            ShowNoteFragmentNew.this.m71793ff();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18545o0.a
        /* renamed from: d */
        public void mo71860d() {
            ShowNoteFragmentNew.this.m71550Xg();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18545o0.a
        /* renamed from: e */
        public void mo71861e() {
            ShowNoteFragmentNew.this.m71751Ge();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18545o0.a
        public void onCheckedChanged(boolean check) {
            ShowNoteFragmentNew.this.m71826ye(check);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18545o0.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$k3 */
    public class C18274k3 implements C16694s1.c {
        public C18274k3() {
        }

        @Override // com.chaoxing.mobile.live.C16694s1.c
        public void onUpdate() {
            if (ShowNoteFragmentNew.this.f65709L1 != null) {
                ShowNoteFragmentNew.this.f65709L1.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$l */
    public class C18275l implements AttachmentVideoView.InterfaceC20386i {
        public C18275l() {
        }

        @Override // com.chaoxing.mobile.player.attachment.AttachmentVideoView.InterfaceC20386i
        /* renamed from: a */
        public void mo71862a() {
            ArrayList<Attachment> attachment;
            if (ShowNoteFragmentNew.this.f65811l == null || (attachment = ShowNoteFragmentNew.this.f65811l.getAttachment()) == null || attachment.isEmpty()) {
                return;
            }
            for (int size = attachment.size(); size > 0; size--) {
                Attachment attachment2 = attachment.get(size - 1);
                if (attachment2.getAttachmentType() == 51) {
                    ShowNoteFragmentNew.this.m71618ig(attachment2);
                }
            }
        }

        @Override // com.chaoxing.mobile.player.attachment.AttachmentVideoView.InterfaceC20386i
        public void onProgress(long curTime, long duration) {
            ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
            long j11 = curTime / 1000;
            if (showNoteFragmentNew.f65758W3 == j11) {
                return;
            }
            showNoteFragmentNew.f65758W3 = j11;
            if (showNoteFragmentNew.f65861x2 == null || ShowNoteFragmentNew.this.f65861x2.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < ShowNoteFragmentNew.this.f65861x2.size(); i11++) {
                ShowNoteFragmentNew showNoteFragmentNew2 = ShowNoteFragmentNew.this;
                if (showNoteFragmentNew2.f65758W3 == ((Long) showNoteFragmentNew2.f65861x2.get(i11)).longValue() && ShowNoteFragmentNew.this.f65848u1 != null && ShowNoteFragmentNew.this.f65857w2 != null) {
                    ShowNoteFragmentNew.this.f65848u1.m30528X1(ShowNoteFragmentNew.this.f65857w2.getCid(), i11);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$l0 */
    public class C18276l0 implements Observer<C32518b<TData<CooperateResource>>> {
        public C18276l0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<CooperateResource>> tDataApiResponse) {
            TData<CooperateResource> tData;
            CooperateResource data;
            if (!tDataApiResponse.m132375f() && tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1 && (data = tData.getData()) != null) {
                ShowNoteFragmentNew.this.f65757W2 = data.isOpenInviteSign();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$l1 */
    public class C18277l1 implements AttDomView.InterfaceC25091d {
        public C18277l1() {
        }

        @Override // com.chaoxing.webkit.layer.view.AttDomView.InterfaceC25091d
        /* renamed from: a */
        public boolean mo71864a(Attachment attachment) {
            return ShowNoteFragmentNew.this.m71612hf(attachment);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$l2 */
    public class DialogInterfaceOnClickListenerC18278l2 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18278l2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew.this.m71410Df(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$l3 */
    public final class C18279l3 implements ViewNoteBody.InterfaceC18969u {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$l3$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                ShowNoteFragmentNew.this.m71617ie();
            }
        }

        public C18279l3() {
        }

        public /* synthetic */ C18279l3(ShowNoteFragmentNew showNoteFragmentNew, C18321w c18321w) {
            this();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: a */
        public void mo71865a(int pos) {
            ShowNoteFragmentNew.this.f65746U1 = null;
            ShowNoteFragmentNew.this.m71659oe(pos, "");
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: b */
        public void mo71866b() {
            ShowNoteFragmentNew.this.m71802lg();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: c */
        public void mo71867c() {
            ShowNoteFragmentNew.this.m71680rh();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: d */
        public void mo71868d() {
            ShowNoteFragmentNew.this.m71396Bf();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: e */
        public void mo71869e() {
            ShowNoteFragmentNew.this.m71801lf();
            if (ShowNoteFragmentNew.this.f65685F1 != null) {
                ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
                showNoteFragmentNew.m71795hg(null, showNoteFragmentNew.f65685F1.getPlan().getPuid());
                return;
            }
            if (ShowNoteFragmentNew.this.f65791f2 == null) {
                if (ShowNoteFragmentNew.this.f65811l != null) {
                    ShowNoteFragmentNew showNoteFragmentNew2 = ShowNoteFragmentNew.this;
                    showNoteFragmentNew2.m71795hg(showNoteFragmentNew2.f65811l.getCreaterId(), ShowNoteFragmentNew.this.f65811l.getCreaterPuid());
                    return;
                }
                return;
            }
            ShowNoteFragmentNew.this.m71795hg(null, ShowNoteFragmentNew.this.f65791f2.getCreateUid() + "");
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: f */
        public void mo71870f() {
            if (ShowNoteFragmentNew.this.f65688G == C10883e.f36858h0) {
                return;
            }
            new CustomerDialog(ShowNoteFragmentNew.this.getActivity()).m24883z(C8207R.string.note_deletenoteinfo).m24862G(C8207R.string.comment_cancle, null).m24867L(C25727R.string.common_delete, new a()).show();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: g */
        public void mo71871g() {
            ShowNoteFragmentNew.this.m71730yg();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: h */
        public void mo71872h() {
            ShowNoteFragmentNew.this.m71801lf();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: i */
        public void mo71873i(NoteInfo mNote) {
            if (mNote == null) {
                return;
            }
            ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
            showNoteFragmentNew.m71822wg("note", "", showNoteFragmentNew.m71445Ie());
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: j */
        public void mo71874j(int rewardCount) {
            ShowNoteFragmentNew.this.m71605gg(rewardCount);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$m */
    public class RunnableC18280m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18280m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ShowNoteFragmentNew.this.f65809k2 != null && ShowNoteFragmentNew.this.f65809k2.m56366ya() && !ShowNoteFragmentNew.this.m31661k9()) {
                ShowNoteFragmentNew.this.f65809k2.onBackPressed();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$m0 */
    public class C18281m0 implements Observer<C32518b<TData<CooperateResource>>> {
        public C18281m0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<CooperateResource>> tDataApiResponse) {
            TData<CooperateResource> tData;
            CooperateResource data;
            if (tDataApiResponse.m132375f()) {
                return;
            }
            if (tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1 && (data = tData.getData()) != null) {
                ShowNoteFragmentNew.this.m71603ge(String.format(C2986a.f3177c + "pc/cooperate/inviteCooperator?cid=%s&inviteSign=%s", ShowNoteFragmentNew.this.m71445Ie(), data.getInviteSign()));
                return;
            }
            C6518a.m23605j(ShowNoteFragmentNew.this.f65799i, C8207R.string.copy_fail_tip).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$m1 */
    public class C18282m1 implements AttDomView.InterfaceC25090c {
        public C18282m1() {
        }

        @Override // com.chaoxing.webkit.layer.view.AttDomView.InterfaceC25090c
        /* renamed from: a */
        public void mo59943a(AttDomView attDomView, AttDom attDom) {
            if (ShowNoteFragmentNew.this.f65848u1 == null || attDom == null) {
                return;
            }
            ShowNoteFragmentNew.this.f65848u1.m30637y3(attDom.getAttStr(), (int) (C6514d.m23593b(ShowNoteFragmentNew.this.getContext(), (int) attDom.getDomBounds().getY()) - 2.0f), "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$m2 */
    public class C18283m2 implements InterfaceC24744a {

        /* renamed from: a */
        public final /* synthetic */ boolean f65959a;

        public C18283m2(final boolean val$checkStatus) {
            this.f65959a = val$checkStatus;
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: a */
        public void mo33693a(int state) {
            ShowNoteFragmentNew.this.m71632kf(state, this.f65959a);
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        public void onError(String s11) {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: f */
        public void mo33694f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$m3 */
    public final class C18284m3 implements LoaderManager.LoaderCallbacks<TData<PraiseReplyResult>> {

        /* renamed from: a */
        public TopicReply f65961a;

        /* renamed from: b */
        public CooperateNoteReply f65962b;

        public C18284m3(TopicReply reply, CooperateNoteReply cooperateNoteReply) {
            this.f65961a = reply;
            this.f65962b = cooperateNoteReply;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<PraiseReplyResult>> loader, TData<PraiseReplyResult> data) {
            ShowNoteFragmentNew.this.f65803j.destroyLoader(13);
            ShowNoteFragmentNew.this.f65847u.setVisibility(8);
            if (data.getResult() == 1) {
                if (this.f65962b == null) {
                    if (this.f65961a.getIsPraise() == 0) {
                        this.f65961a.setIsPraise(1);
                        this.f65961a.addS_praisecount(1);
                        if (ShowNoteFragmentNew.this.f65709L1 != null) {
                            ShowNoteFragmentNew.this.f65709L1.notifyDataSetChanged();
                            return;
                        }
                        return;
                    }
                    this.f65961a.setIsPraise(0);
                    this.f65961a.delS_praisecount(1);
                    if (ShowNoteFragmentNew.this.f65709L1 != null) {
                        ShowNoteFragmentNew.this.f65709L1.notifyDataSetChanged();
                        return;
                    }
                    return;
                }
                Iterator it = ShowNoteFragmentNew.this.f65835r.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    CooperateNoteReply cooperateNoteReply = (CooperateNoteReply) it.next();
                    if (cooperateNoteReply != null && C26117w.m106852d(cooperateNoteReply.getUuid(), this.f65962b.getUuid())) {
                        if (cooperateNoteReply.getIsPraise() == 0) {
                            cooperateNoteReply.setIsPraise(1);
                            cooperateNoteReply.setPraiseCount(cooperateNoteReply.getPraiseCount() + 1);
                        } else {
                            cooperateNoteReply.setIsPraise(0);
                            cooperateNoteReply.setPraiseCount(cooperateNoteReply.getPraiseCount() - 1);
                        }
                    }
                }
                if (ShowNoteFragmentNew.this.f65775a3 != null) {
                    ShowNoteFragmentNew.this.f65775a3.notifyDataSetChanged();
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<PraiseReplyResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 13) {
                return new DepDataLoader(ShowNoteFragmentNew.this.f65799i, args, PraiseReplyResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<PraiseReplyResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$n */
    public class ViewOnClickListenerC18285n implements View.OnClickListener {
        public ViewOnClickListenerC18285n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ShowNoteFragmentNew.this.m71770Tg();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$n0 */
    public class C18286n0 implements Observer<C32518b<RecommendResponse4Note>> {
        public C18286n0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<RecommendResponse4Note> tDataListApiResponse) {
            RecommendResponse4Note recommendResponse4Note;
            RecommendData4Note data;
            if (tDataListApiResponse.m132376g() && (recommendResponse4Note = tDataListApiResponse.f125855c) != null && recommendResponse4Note.isStatus() && recommendResponse4Note.getData() != null && (data = recommendResponse4Note.getData()) != null) {
                ShowNoteFragmentNew.this.f65678D2 = data;
                ShowNoteFragmentNew.this.m71529Ud();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$n1 */
    public class C18287n1 implements AttVideoDomView.InterfaceC25094c {
        public C18287n1() {
        }

        @Override // com.chaoxing.webkit.layer.view.AttVideoDomView.InterfaceC25094c
        /* renamed from: a */
        public void mo59946a(Attachment video) {
            ShowNoteFragmentNew.this.mo29665z4(video);
        }

        /* renamed from: c */
        public static /* synthetic */ void m71878c(C18287n1 c18287n1, Attachment attachment, AttVideoDomView.InterfaceC25094c.a aVar, VideoData videoData) {
            String str;
            c18287n1.getClass();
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
                    Context context = ShowNoteFragmentNew.this.getContext();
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
            C32903a.m133756g().m133761j(video, true).observe(ShowNoteFragmentNew.this, new Observer() { // from class: com.chaoxing.mobile.note.ui.b2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ShowNoteFragmentNew.C18287n1.m71878c(this.f66572a, video, callback, (VideoData) obj);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$n2 */
    public class RunnableC18288n2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        public RunnableC18288n2(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoteFragmentNew.this.f65697I1.smoothScrollToPosition(this.val$position);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$o */
    public class C18289o implements C18983g0.l {
        public C18289o() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: c */
        public void mo70059c() {
            ShowNoteFragmentNew.this.m71789dh();
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: g */
        public void mo70063g() {
            ShowNoteFragmentNew.this.m71519Sf();
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: a */
        public void mo70057a() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: b */
        public void mo70058b() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: d */
        public void mo70060d() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: e */
        public void mo70061e() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: f */
        public void mo70062f() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: h */
        public void mo70064h() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: i */
        public void mo70065i() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: j */
        public void mo70066j() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: k */
        public void mo70067k() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: l */
        public void mo70068l() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: m */
        public void mo70069m() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$o0 */
    public class C18290o0 implements Observer<C32518b<TDataPageOffListNew<CooperateNoteReply>>> {
        public C18290o0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TDataPageOffListNew<CooperateNoteReply>> tDataListApiResponse) {
            String str = "评论加载失败";
            if (tDataListApiResponse.m132376g()) {
                TDataPageOffListNew<CooperateNoteReply> tDataPageOffListNew = tDataListApiResponse.f125855c;
                ShowNoteFragmentNew.this.f65709L1.m18557O0();
                ShowNoteFragmentNew.this.f65777b1 = true;
                ShowNoteFragmentNew.this.f65766Y1 = false;
                String errorMsg = "";
                if (tDataPageOffListNew != null && tDataPageOffListNew.getData() != null && tDataPageOffListNew.getResult() == 1) {
                    if (tDataPageOffListNew.getData().getPoff() != null) {
                        ShowNoteFragmentNew.this.f65690G2 = tDataPageOffListNew.getData().getPoff().getLastValue() + "";
                        ShowNoteFragmentNew.this.f65698I2 = tDataPageOffListNew.getData().getPoff().getLastPage();
                    }
                    if (ShowNoteFragmentNew.this.f65688G == C10883e.f36823G && ShowNoteFragmentNew.this.f65709L1 != null && !ShowNoteFragmentNew.this.f65798h3) {
                        if (ShowNoteFragmentNew.this.f65706K2 == 0) {
                            ShowNoteFragmentNew.this.f65709L1.m70084e2(8);
                        } else {
                            ShowNoteFragmentNew.this.f65709L1.m70084e2(0);
                        }
                    }
                    List<CooperateNoteReply> data = tDataPageOffListNew.getData().getData();
                    if (data != null) {
                        if (ShowNoteFragmentNew.this.f65781c1) {
                            ShowNoteFragmentNew.this.f65781c1 = false;
                            ShowNoteFragmentNew.this.f65831q.clear();
                        }
                        for (int i11 = 0; i11 < ShowNoteFragmentNew.this.f65831q.size(); i11++) {
                            TopicReply topicReply = (TopicReply) ShowNoteFragmentNew.this.f65831q.get(i11);
                            int i12 = 0;
                            while (true) {
                                if (i12 < data.size()) {
                                    if (topicReply.getId() == data.get(i12).getId()) {
                                        data.remove(i12);
                                        break;
                                    }
                                    i12++;
                                }
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        Iterator<CooperateNoteReply> it = data.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().converReply());
                        }
                        ShowNoteFragmentNew.this.m71535Vd(arrayList);
                        ShowNoteFragmentNew.this.f65831q.addAll(arrayList);
                        if (ShowNoteFragmentNew.this.f65698I2 == 1) {
                            ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
                            showNoteFragmentNew.f65867z = showNoteFragmentNew.f65831q.size();
                            ShowNoteFragmentNew.this.f65709L1.m18616q1(false);
                        }
                    }
                    ShowNoteFragmentNew.this.m71644mh();
                    ShowNoteFragmentNew.this.m71756Ih();
                    ShowNoteFragmentNew.m71426G9(ShowNoteFragmentNew.this);
                } else {
                    if (ShowNoteFragmentNew.this.f65781c1) {
                        ShowNoteFragmentNew.this.f65781c1 = false;
                        ShowNoteFragmentNew.this.m71660og(false);
                    }
                    if (tDataPageOffListNew != null && !C26117w.m106867s(tDataPageOffListNew.getErrorMsg())) {
                        errorMsg = tDataPageOffListNew.getErrorMsg();
                    }
                    if (!C26117w.m106865q(errorMsg)) {
                        str = errorMsg;
                    }
                    ShowNoteFragmentNew.this.m71638lh(str);
                    ShowNoteFragmentNew.this.f65709L1.m18616q1(false);
                    ShowNoteFragmentNew.this.f65709L1.m18557O0();
                    ShowNoteFragmentNew.this.f65709L1.m18566R0();
                }
                if (ShowNoteFragmentNew.this.f65769Z0) {
                    ShowNoteFragmentNew.this.f65777b1 = true;
                    if (ShowNoteFragmentNew.this.f65773a1 && ShowNoteFragmentNew.this.f65777b1) {
                        ShowNoteFragmentNew.this.f65769Z0 = false;
                        ShowNoteFragmentNew.this.f65773a1 = false;
                        ShowNoteFragmentNew.this.f65777b1 = false;
                        if (ShowNoteFragmentNew.this.f65721O1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                            ShowNoteFragmentNew.this.f65721O1.m74360p();
                        }
                    }
                }
                if (ShowNoteFragmentNew.this.f65729Q) {
                    int itemCount = ShowNoteFragmentNew.this.f65709L1.getItemCount() - ShowNoteFragmentNew.this.m71555Yd();
                    if (itemCount > 0) {
                        ShowNoteFragmentNew.this.f65693H1.scrollToPosition(itemCount);
                    }
                    ShowNoteFragmentNew.this.f65729Q = false;
                    return;
                }
                return;
            }
            if (tDataListApiResponse.m132373d()) {
                ShowNoteFragmentNew.this.f65709L1.m18557O0();
                ShowNoteFragmentNew.this.f65777b1 = true;
                ShowNoteFragmentNew.this.f65766Y1 = false;
                String strM168537a = C41628a.m168537a(tDataListApiResponse.f125856d);
                if (!C26117w.m106865q(strM168537a)) {
                    str = strM168537a;
                }
                ShowNoteFragmentNew.this.m71638lh(str);
                ShowNoteFragmentNew.this.f65709L1.m18557O0();
                ShowNoteFragmentNew.this.f65709L1.m18566R0();
                if (ShowNoteFragmentNew.this.f65769Z0) {
                    ShowNoteFragmentNew.this.f65777b1 = true;
                    if (ShowNoteFragmentNew.this.f65773a1 && ShowNoteFragmentNew.this.f65777b1) {
                        ShowNoteFragmentNew.this.f65769Z0 = false;
                        ShowNoteFragmentNew.this.f65773a1 = false;
                        ShowNoteFragmentNew.this.f65777b1 = false;
                        if (ShowNoteFragmentNew.this.f65721O1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                            ShowNoteFragmentNew.this.f65721O1.m74360p();
                        }
                    }
                }
                if (ShowNoteFragmentNew.this.f65729Q) {
                    int itemCount2 = ShowNoteFragmentNew.this.f65709L1.getItemCount() - ShowNoteFragmentNew.this.m71555Yd();
                    if (itemCount2 > 0) {
                        ShowNoteFragmentNew.this.f65693H1.scrollToPosition(itemCount2);
                    }
                    ShowNoteFragmentNew.this.f65729Q = false;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$o1 */
    public class C18291o1 implements C8162a.d {
        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean visible, int i11) {
            if (visible) {
                ShowNoteFragmentNew.this.f65844t1.setVisibility(8);
            } else {
                ShowNoteFragmentNew.this.f65844t1.setVisibility(0);
            }
            return false;
        }

        public C18291o1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$o2 */
    public class RunnableC18292o2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        public RunnableC18292o2(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ShowNoteFragmentNew.this.f65852v1) {
                ShowNoteFragmentNew.this.f65693H1.smoothScrollToPosition(this.val$position + 1);
            } else {
                ShowNoteFragmentNew.this.f65693H1.smoothScrollToPosition(this.val$position);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$p */
    public class C18293p implements ViewOnClickListenerC18541n0.a {
        public C18293p() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18541n0.a
        /* renamed from: b */
        public void mo71880b() {
            ShowNoteFragmentNew.this.m71793ff();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18541n0.a
        public void onDelete() {
            ShowNoteFragmentNew.this.m71789dh();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18541n0.a
        public void onCancel() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18541n0.a
        /* renamed from: x */
        public void mo71881x() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$p0 */
    public class C18294p0 implements Observer<C32518b<TDataPageOffListNew<CooperateNoteReply>>> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f65971a;

        /* renamed from: b */
        public final /* synthetic */ String f65972b;

        public C18294p0(final ArrayList val$idList, final String val$sid2) {
            this.f65971a = val$idList;
            this.f65972b = val$sid2;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TDataPageOffListNew<CooperateNoteReply>> tDataListApiResponse) {
            TDataPageOffListNew<CooperateNoteReply> tDataPageOffListNew;
            ShowNoteFragmentNew.this.f65730Q1.mo121849V();
            int i11 = 0;
            ShowNoteFragmentNew.this.f65726P1 = false;
            if (!tDataListApiResponse.m132376g() || (tDataPageOffListNew = tDataListApiResponse.f125855c) == null || tDataPageOffListNew.getData() == null || tDataPageOffListNew.getResult() != 1) {
                return;
            }
            ShowNoteFragmentNew.this.f65849u2.setVisibility(0);
            ShowNoteFragmentNew.this.getActivity().getWindow().setStatusBarColor(Color.parseColor("#80000000"));
            C26117w.m106867s(ShowNoteFragmentNew.this.f65694H2);
            if (tDataPageOffListNew.getData().getPoff() != null) {
                ShowNoteFragmentNew.this.f65694H2 = tDataPageOffListNew.getData().getPoff().getLastValue() + "";
                ShowNoteFragmentNew.this.f65702J2 = tDataPageOffListNew.getData().getPoff().getLastPage();
            }
            List<CooperateNoteReply> data = tDataPageOffListNew.getData().getData();
            if (data != null) {
                ArrayList arrayList = this.f65971a;
                if (arrayList != null && !arrayList.isEmpty() && !data.isEmpty()) {
                    while (i11 < data.size()) {
                        CooperateNoteReply cooperateNoteReply = data.get(i11);
                        if (cooperateNoteReply == null) {
                            data.remove(i11);
                        } else if (this.f65971a.contains(cooperateNoteReply.getSid2())) {
                            i11++;
                        } else {
                            data.remove(i11);
                        }
                        i11--;
                        i11++;
                    }
                }
                ShowNoteFragmentNew.this.m71767Td(data);
                ShowNoteFragmentNew.this.f65835r.addAll(data);
                int unused = ShowNoteFragmentNew.this.f65702J2;
                ShowNoteFragmentNew.this.m71744Ch(data, true, this.f65972b);
            }
            ShowNoteFragmentNew.m71422Fc(ShowNoteFragmentNew.this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$p1 */
    public class C18295p1 extends C17328d {
        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: q */
        public boolean mo67098q(NoteImage noteImage, int position) {
            return true;
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: s */
        public boolean mo67100s(NoteImage noteImage, int position) {
            return true;
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: t */
        public boolean mo67101t(NoteText noteText, int position) {
            return true;
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: u */
        public boolean mo67102u() {
            return true;
        }

        public C18295p1() {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: i */
        public void mo67090i(NoteImage noteImage, int position) {
            ShowNoteFragmentNew.this.m71786de(position);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: j */
        public void mo67091j(NoteText noteText, int position) {
            ShowNoteFragmentNew.this.m71786de(position - 1);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: l */
        public void mo67093l(RecommendNote recommendNote) {
            ShowNoteFragmentNew.this.m71694th(recommendNote);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: p */
        public void mo67097p(NoteImage noteImage, int position) {
            ShowNoteFragmentNew.this.m71794fh((position - 1) / 2, noteImage);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$p2 */
    public class ViewTreeObserverOnGlobalLayoutListenerC18296p2 implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC18296p2() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ShowNoteFragmentNew.this.f65825o2 != null) {
                int measuredHeight = ShowNoteFragmentNew.this.f65825o2.getMeasuredHeight();
                if (ShowNoteFragmentNew.this.f65850u3 != null) {
                    ShowNoteFragmentNew.this.f65850u3.mo67678e(ShowNoteFragmentNew.this.m71445Ie(), measuredHeight);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$q */
    public class ViewOnClickListenerC18297q implements View.OnClickListener {
        public ViewOnClickListenerC18297q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShowNoteFragmentNew.this.m71702uh();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$q0 */
    public class C18298q0 extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ boolean f65977b;

        /* renamed from: c */
        public final /* synthetic */ List f65978c;

        /* renamed from: d */
        public final /* synthetic */ String f65979d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$q0$a */
        public class a extends C2815a<ArrayList<NotePartReplyContent>> {
            public a() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$q0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C18298q0 c18298q0 = C18298q0.this;
                if (c18298q0.f65977b) {
                    ShowNoteFragmentNew.this.f65839s.clear();
                }
                for (int i11 = 0; i11 < C18298q0.this.f65978c.size(); i11++) {
                    CooperateNoteReply cooperateNoteReply = (CooperateNoteReply) C18298q0.this.f65978c.get(i11);
                    if (cooperateNoteReply != null) {
                        String sid2 = cooperateNoteReply.getSid2();
                        if (!C26117w.m106867s(sid2)) {
                            NotePartReplyContent notePartReplyContentM71760Ne = ShowNoteFragmentNew.this.m71760Ne(sid2);
                            if (!ShowNoteFragmentNew.this.m71819uf(sid2) && notePartReplyContentM71760Ne != null && !C26117w.m106867s(notePartReplyContentM71760Ne.getContent())) {
                                ShowNoteFragmentNew.this.f65839s.add(notePartReplyContentM71760Ne);
                            }
                            if (notePartReplyContentM71760Ne != null && !C26117w.m106867s(notePartReplyContentM71760Ne.getContent())) {
                                ShowNoteFragmentNew.this.f65839s.add(cooperateNoteReply);
                                if (cooperateNoteReply.getSecond_data() != null && !cooperateNoteReply.getSecond_data().isEmpty()) {
                                    ShowNoteFragmentNew.this.f65839s.addAll(cooperateNoteReply.getSecond_data());
                                }
                            }
                        }
                    }
                }
                ShowNoteFragmentNew.this.f65705K1.setText(ShowNoteFragmentNew.this.f65799i.getString(C8207R.string.topiclist_code_Reply) + ShowNoteFragmentNew.this.m71771Ue());
                if (ShowNoteFragmentNew.this.f65775a3 != null) {
                    ShowNoteFragmentNew.this.f65775a3.notifyDataSetChanged();
                }
                C18298q0 c18298q02 = C18298q0.this;
                ShowNoteFragmentNew.this.m71743Cg(c18298q02.f65979d);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18298q0(final boolean val$isClear, final List val$topicReplyList, final String val$scrollSid2) {
            this.f65977b = val$isClear;
            this.f65978c = val$topicReplyList;
            this.f65979d = val$scrollSid2;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (C26119y.m106919e0(ShowNoteFragmentNew.this.getContext())) {
                return;
            }
            C6335d.m22919d().m23008u().mo22905d("updatePartCooperateNoteReply", "----getPartCommentContentByIds---result---" + result);
            if (C26117w.m106867s(result)) {
                return;
            }
            ShowNoteFragmentNew.this.f65843t = (ArrayList) C41243d.m166798a().m107936s(result, new a().m2969g());
            ShowNoteFragmentNew.this.f65823o.post(new b());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$q1 */
    public class C18299q1 implements InterfaceC14165e {
        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: S */
        public View mo54566S() {
            return null;
        }

        public C18299q1() {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: F */
        public void mo54565F(PopupWindow popupWindow) {
            ShowNoteFragmentNew.this.f65738S1 = popupWindow;
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: a */
        public void mo54567a(TopicReply reply, int position) {
            ShowNoteFragmentNew.this.m71549Xf(reply, position);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: b */
        public void mo54568b(TopicReply reply) {
            if (reply == null) {
                return;
            }
            ShowNoteFragmentNew.this.m71822wg("generalComment", C41243d.m166798a().m107913D(reply), reply.getUuid());
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: c */
        public void mo54569c(TopicReply editReply, TopicReply parentReply) {
            ShowNoteFragmentNew.this.m71686se(editReply, parentReply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: d */
        public void mo54570d(TopicReply reply) {
            ShowNoteFragmentNew.this.m71803me(reply, null);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: e */
        public void mo54571e(TopicReply reply) {
            ShowNoteFragmentNew.this.m71518Sd(reply.getCreaterPuid() + "", false);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: f */
        public void mo54572f(TopicReply reply) {
            ShowNoteFragmentNew.this.m71799kg(reply, null);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: h */
        public void mo54574h(TopicReply reply) {
            ShowNoteFragmentNew.this.m71543Wf(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: i */
        public void mo54575i(TopicReply editReply, TopicReply parentReply, int position) {
            ShowNoteFragmentNew.this.m71693te(editReply, parentReply, position);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: j */
        public void mo54576j(TopicReply reply) {
            if (reply != null) {
                reply.setExpend(true);
            }
            ShowNoteFragmentNew.this.m71463Kh();
            ShowNoteFragmentNew.this.f65709L1.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: k */
        public void mo54577k(TopicReply reply) {
            ShowNoteFragmentNew.this.m71424Fg(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: l */
        public void mo54578l(String userId, String puid) {
            ShowNoteFragmentNew.this.m71801lf();
            ShowNoteFragmentNew.this.m71795hg(userId, puid);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: p */
        public void mo54582p(TopicReply reply) {
            ShowNoteFragmentNew.this.m71499Pg(reply);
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
        /* renamed from: g */
        public void mo54573g(TopicReply reply, int postion) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: o */
        public void mo54581o(TopicReply editReply, long parentReplyId) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: q */
        public void mo54583q(TopicReply editReply, long parentId, int position) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: s */
        public void mo54585s(int position, TopicReply item, boolean isSelect) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$q2 */
    public class RunnableC18300q2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18300q2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ShowNoteFragmentNew.this.f65693H1.canScrollVertically(1) && !ShowNoteFragmentNew.this.f65693H1.canScrollVertically(-1)) {
                ShowNoteFragmentNew.this.f65709L1.m18563Q0(true);
            } else {
                ShowNoteFragmentNew.this.f65734R1.m136884i(false);
                ShowNoteFragmentNew.this.f65709L1.m18563Q0(false);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$r */
    public class ViewOnClickListenerC18301r implements View.OnClickListener {
        public ViewOnClickListenerC18301r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShowNoteFragmentNew.this.m71702uh();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$r0 */
    public class RunnableC18302r0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        public RunnableC18302r0(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoteFragmentNew.this.f65697I1.scrollToPosition(this.val$position);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$r1 */
    public class C18303r1 implements Observer<C32518b<TData<String>>> {
        public C18303r1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    ShowNoteFragmentNew.this.m71396Bf();
                    if (!C26117w.m106867s(tData.getMsg())) {
                        C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, tData.getMsg()).m23623s();
                        return;
                    }
                    return;
                }
                if (tData != null && tData.getResult() == 0 && !C26117w.m106867s(tData.getErrorMsg())) {
                    C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d()) {
                C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, C41628a.m168537a(tDataApiResponse.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$r2 */
    public class C18304r2 implements Observer<String> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$r2$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ NoteInfo val$note;

            public a(final NoteInfo val$note) {
                this.val$note = val$note;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EventBus.getDefault().post(new C32610h(this.val$note, false));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18304r2() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String result) {
            if (!C26117w.m106867s(result) && ShowNoteFragmentNew.this.f65811l != null) {
                C6335d.m22919d().mo22905d("CommonHtmlEditor", "getAllData---result===" + result);
                try {
                    JSONObject jSONObject = new JSONObject(result);
                    jSONObject.optString("draftCid");
                    jSONObject.optString("noteCid");
                    String strOptString = jSONObject.optString("title");
                    String strOptString2 = jSONObject.optString("content");
                    jSONObject.optString("files_url");
                    jSONObject.optString("attachment");
                    String strOptString3 = jSONObject.optString("rtf_content");
                    jSONObject.optInt("isRichText");
                    jSONObject.optInt("isCooperate");
                    jSONObject.optInt("notebookType");
                    jSONObject.optString("notebookCid");
                    String strOptString4 = jSONObject.optString("extension");
                    jSONObject.optInt(C17346r.f61989K);
                    String strOptString5 = jSONObject.optString(C17346r.f61987I);
                    jSONObject.optInt(C17346r.f61990L);
                    ShowNoteFragmentNew.this.f65811l.setContent(strOptString2);
                    ShowNoteFragmentNew.this.f65811l.setTitle(strOptString);
                    ShowNoteFragmentNew.this.f65811l.getEditorData().setNoteContent(strOptString2);
                    ShowNoteFragmentNew.this.f65811l.getEditorData().setTitle(strOptString);
                    ShowNoteFragmentNew.this.f65811l.getEditorData().setContent(strOptString3);
                    ShowNoteFragmentNew.this.f65811l.getEditorData().setCoopResource(strOptString5);
                    ShowNoteFragmentNew.this.f65811l.setCoopResource(strOptString5);
                    ShowNoteFragmentNew.this.f65811l.setEditStatus(1);
                    ShowNoteFragmentNew.this.f65811l.setIsCover(1);
                    ShowNoteFragmentNew.this.f65811l.setIsNewNote(1);
                    ShowNoteFragmentNew.this.f65811l.setExtension(strOptString4);
                    C40307a.m163722p().mo63334c(ShowNoteFragmentNew.this.f65811l);
                    NoteInfo noteInfo = (NoteInfo) C22765e0.m91329a(ShowNoteFragmentNew.this.f65811l);
                    ContentItems contentItems = new ContentItems(ShowNoteFragmentNew.this.f65799i);
                    contentItems.setContentText(noteInfo.getContent());
                    noteInfo.setContent(contentItems.getTxtContentText());
                    noteInfo.setImgs(contentItems.getNoteImages());
                    ShowNoteFragmentNew.this.f65823o.post(new a(noteInfo));
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$s */
    public class C18305s extends RecyclerView.OnScrollListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (scrollState != 0) {
                if (ShowNoteFragmentNew.this.f65738S1 == null || !ShowNoteFragmentNew.this.f65738S1.isShowing()) {
                    return;
                }
                ShowNoteFragmentNew.this.f65738S1.dismiss();
                return;
            }
            RecyclerView.LayoutManager layoutManager = ShowNoteFragmentNew.this.f65693H1.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() : layoutManager instanceof StaggeredGridLayoutManager ? ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(null)[0] : 0) >= 50) {
                ShowNoteFragmentNew.this.f65784d1.setVisibility(0);
            } else {
                ShowNoteFragmentNew.this.f65784d1.setVisibility(8);
            }
        }

        public C18305s() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView view, int dx2, int dy2) {
            ShowNoteFragmentNew.this.f65864y1 = System.currentTimeMillis();
            ShowNoteFragmentNew.this.f65742T1 += dy2;
            ShowNoteFragmentNew.this.m71397Bg();
            if (ShowNoteFragmentNew.this.f65848u1 == null || ShowNoteFragmentNew.this.f65717N1 == null || ShowNoteFragmentNew.this.f65717N1.getScale() == 0.0f) {
                return;
            }
            ShowNoteFragmentNew.this.f65848u1.m30462H1((int) (ShowNoteFragmentNew.this.f65742T1 / ShowNoteFragmentNew.this.f65717N1.getScale()), (int) (ShowNoteFragmentNew.this.f65693H1.getMeasuredHeight() / ShowNoteFragmentNew.this.f65717N1.getScale()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$s0 */
    public class C18306s0 implements InterfaceC40499d<Boolean> {
        public C18306s0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aboolean) {
            ShowNoteFragmentNew.this.m71672qf();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$s1 */
    public class RunnableC18307s1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18307s1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoteFragmentNew.this.f65799i.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$s2 */
    public class C18308s2 extends C2815a<ArrayList<AlbumItem>> {
        public C18308s2() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$t */
    public class C18309t implements InterfaceC14132d {
        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: S */
        public View mo54329S() {
            return null;
        }

        public C18309t() {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: F7 */
        public CooperateNoteReply mo54324F7(long parent_id) {
            return ShowNoteFragmentNew.this.m71747Ee(parent_id);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: J7 */
        public void mo54325J7(CooperateNoteReply reply) {
            ShowNoteFragmentNew.this.m71772Uf(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: M6 */
        public void mo54327M6(CooperateNoteReply reply) {
            if (reply == null) {
                return;
            }
            ShowNoteFragmentNew.this.m71822wg("generalComment", C41243d.m166798a().m107913D(reply), reply.getUuid());
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: T4 */
        public void mo54330T4(CooperateNoteReply reply, int position) {
            ShowNoteFragmentNew.this.m71773Vf(reply, position);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: U6 */
        public void mo54331U6(CooperateNoteReply editReply, CooperateNoteReply parentReply, int position) {
            ShowNoteFragmentNew.this.m71812re(editReply, parentReply, position);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: W4 */
        public void mo54333W4(CooperateNoteReply reply) {
            ShowNoteFragmentNew.this.m71799kg(null, reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: Y3 */
        public void mo54334Y3(CooperateNoteReply reply) {
            ShowNoteFragmentNew.this.m71803me(null, reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: f3 */
        public void mo54336f3(CooperateNoteReply editReply, CooperateNoteReply parentReply) {
            ShowNoteFragmentNew.this.m71810qe(editReply, parentReply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: l */
        public void mo54339l(String userId, String puid) {
            ShowNoteFragmentNew.this.m71801lf();
            ShowNoteFragmentNew.this.m71795hg(userId, puid);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: F */
        public void mo54323F(PopupWindow popupWindow) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: K3 */
        public void mo54326K3(CooperateNoteReply reply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: O2 */
        public void mo54328O2(CooperateNoteReply reply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: f4 */
        public void mo54337f4(CooperateNoteReply reply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: f7 */
        public void mo54338f7(CooperateNoteReply reply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: w6 */
        public void mo54342w6(CooperateNoteReply reply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: x6 */
        public void mo54343x6(CooperateNoteReply reply) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: r */
        public void mo54341r() {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: C5 */
        public void mo54322C5(CooperateNoteReply editReply, long parentId) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: V8 */
        public void mo54332V8(CooperateNoteReply reply, int postion) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: d8 */
        public void mo54335d8(int position, CooperateNoteReply item, boolean isSelect) {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14132d
        /* renamed from: o8 */
        public void mo54340o8(CooperateNoteReply editReply, long parentId, int position) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$t0 */
    public class RunnableC18310t0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        public RunnableC18310t0(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoteFragmentNew.this.f65697I1.scrollToPosition(this.val$position);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$t1 */
    public class C18311t1 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f65990a;

        public C18311t1(final TopicReply val$reply) {
            this.f65990a = val$reply;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    TopicReply topicReply = this.f65990a;
                    topicReply.setTop(1 - topicReply.getTop());
                    ShowNoteFragmentNew.this.m71463Kh();
                    ShowNoteFragmentNew.this.f65709L1.notifyDataSetChanged();
                    if (!C26117w.m106867s(tData.getMsg())) {
                        C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, tData.getMsg()).m23623s();
                        return;
                    }
                    return;
                }
                if (tData != null && tData.getResult() == 0 && !C26117w.m106867s(tData.getErrorMsg())) {
                    C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d()) {
                C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, C41628a.m168537a(tDataApiResponse.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$t2 */
    public class C18312t2 extends C2815a<List<String>> {
        public C18312t2() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$u */
    public class C18313u implements InterfaceC33815h {
        public C18313u() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            if (ShowNoteFragmentNew.this.f65726P1) {
                return;
            }
            ShowNoteFragmentNew.this.f65726P1 = true;
            ShowNoteFragmentNew.this.f65714M2 = 0;
            ShowNoteFragmentNew.this.f65702J2 = 0;
            ShowNoteFragmentNew.this.f65694H2 = "";
            ShowNoteFragmentNew.this.f65836r1 = 1;
            if (ShowNoteFragmentNew.this.f65798h3) {
                ShowNoteFragmentNew.this.f65798h3 = false;
                ShowNoteFragmentNew.this.f65760X0 = 0L;
                ShowNoteFragmentNew.this.f65688G = 0;
            }
            ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
            showNoteFragmentNew.m71750Ff(showNoteFragmentNew.f65858w3, showNoteFragmentNew.f65862x3);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$u0 */
    public class C18314u0 implements InterfaceC40499d<TData<PraiseResult>> {
        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData != null && pPraiseResultTData.getResult() == 1) {
                C14183l.m54785a().m54786b();
                C17355j.m67430a().m67433d(ShowNoteFragmentNew.this.f65811l, NotifyFrom.TOPICBODY);
                EventBus.getDefault().post(new C32626x(ShowNoteFragmentNew.this.f65811l, false));
            }
            ShowNoteFragmentNew.this.f65680E = false;
            C17355j.m67430a().m67436g(ShowNoteFragmentNew.this.f65680E, NotifyFrom.TOPICBODY, ShowNoteFragmentNew.this.f65811l);
        }

        public C18314u0() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$u1 */
    public class C18315u1 extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$u1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$attachments;

            public a(final List val$attachments) {
                this.val$attachments = val$attachments;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ShowNoteFragmentNew.this.f65856w1.m29275j(this.val$attachments);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18315u1() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (!C26117w.m106867s(result)) {
                try {
                    ArrayList<Attachment> arrayListM156011c = C37914j.m156011c(result);
                    if (arrayListM156011c != null && !arrayListM156011c.isEmpty()) {
                        ShowNoteFragmentNew.this.f65823o.post(new a(arrayListM156011c));
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$u2 */
    public class C18316u2 extends C17356k {
        public C18316u2() {
        }

        @Override // com.chaoxing.mobile.note.C17356k
        /* renamed from: b */
        public void mo67438b(NoteInfo noteInfo, NotifyFrom position) {
            List<PraiseUser> praise_users;
            if (position != NotifyFrom.TOPICLIST || ShowNoteFragmentNew.this.f65811l == null) {
                return;
            }
            int i11 = 0;
            if (ShowNoteFragmentNew.this.f65811l.getIsPraise() == 0) {
                ShowNoteFragmentNew.this.f65811l.setIsPraise(1);
                ShowNoteFragmentNew.this.f65811l.setPraise_count(ShowNoteFragmentNew.this.f65811l.getPraise_count() + 1);
                ShowNoteFragmentNew.this.f65811l.addS_praisecount(1);
                PraiseUser praiseUser = new PraiseUser();
                praiseUser.setUid(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
                praiseUser.setUname(AccountManager.m97946E().m97969F().getName());
                if (ShowNoteFragmentNew.this.f65811l != null) {
                    List<PraiseUser> praise_users2 = ShowNoteFragmentNew.this.f65811l.getPraise_users();
                    if (praise_users2 == null) {
                        praise_users2 = new ArrayList<>();
                        ShowNoteFragmentNew.this.f65811l.setPraise_users(praise_users2);
                    }
                    praise_users2.add(0, praiseUser);
                }
            } else {
                ShowNoteFragmentNew.this.f65811l.setIsPraise(0);
                ShowNoteFragmentNew.this.f65811l.setPraise_count(ShowNoteFragmentNew.this.f65811l.getPraise_count() - 1);
                ShowNoteFragmentNew.this.f65811l.delS_praisecount(1);
                if (ShowNoteFragmentNew.this.f65811l != null && (praise_users = ShowNoteFragmentNew.this.f65811l.getPraise_users()) != null) {
                    while (true) {
                        if (i11 >= praise_users.size()) {
                            break;
                        }
                        if ((praise_users.get(i11).getUid() + "").equals(AccountManager.m97946E().m97969F().getUid())) {
                            praise_users.remove(i11);
                            break;
                        }
                        i11++;
                    }
                }
            }
            if (ShowNoteFragmentNew.this.f65709L1 == null) {
                return;
            }
            ShowNoteFragmentNew.this.f65709L1.m70086g2(ShowNoteFragmentNew.this.f65811l);
            ShowNoteFragmentNew.this.f65709L1.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.note.C17356k
        /* renamed from: e */
        public void mo67441e(boolean isPraising, NotifyFrom position) {
            if (position == NotifyFrom.TOPICLIST) {
                ShowNoteFragmentNew.this.f65680E = isPraising;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$v */
    public class C18317v implements Observer<C32518b<TData<String>>> {
        public C18317v() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            if (!apiResponse.m132375f()) {
                String str = "删除失败,请稍后重试";
                if (apiResponse.m132376g()) {
                    TData<String> tData = apiResponse.f125855c;
                    if (tData != null) {
                        if (tData.getResult() == 1) {
                            Intent intent = new Intent();
                            intent.putExtra("noteCid", ShowNoteFragmentNew.this.m71445Ie());
                            ShowNoteFragmentNew.this.f65799i.setResult(-1, intent);
                            ShowNoteFragmentNew.this.f65799i.finish();
                            return;
                        }
                        String errorMsg = tData.getErrorMsg();
                        if (!TextUtils.isEmpty(errorMsg)) {
                            str = errorMsg;
                        }
                        C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, str).m23623s();
                        return;
                    }
                    C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, "删除失败,请稍后重试").m23623s();
                    return;
                }
                if (apiResponse.m132373d()) {
                    C6518a.m23606k(ShowNoteFragmentNew.this.f65799i, "删除失败,请稍后重试").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$v0 */
    public class RunnableC18318v0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18318v0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ShowNoteFragmentNew.this.f65693H1.canScrollVertically(1) && !ShowNoteFragmentNew.this.f65693H1.canScrollVertically(-1)) {
                C6335d.m22919d().mo22909i("aaaaaaaaa", "-------1111111111------");
                ShowNoteFragmentNew.this.f65709L1.m18563Q0(true);
            } else {
                C6335d.m22919d().mo22909i("aaaaaaaaa", "-------22222222------");
                ShowNoteFragmentNew.this.f65734R1.m136884i(false);
                ShowNoteFragmentNew.this.f65709L1.m18563Q0(false);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$v1 */
    public class RunnableC18319v1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18319v1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
            showNoteFragmentNew.m71765Qf(showNoteFragmentNew.f65857w2.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$v2 */
    public class C18320v2 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f65998a;

        public C18320v2(final boolean val$check) {
            this.f65998a = val$check;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132375f()) {
                return;
            }
            String errorMsg = "操作失败";
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    ShowNoteFragmentNew.this.f65757W2 = this.f65998a;
                    return;
                }
                if (ShowNoteFragmentNew.this.f65762X2 != null) {
                    ShowNoteFragmentNew.this.f65762X2.m72809d(ShowNoteFragmentNew.this.f65757W2);
                }
                if (tData != null && !C26117w.m106867s(tData.getErrorMsg())) {
                    errorMsg = tData.getErrorMsg();
                }
                C6518a.m23606k(ShowNoteFragmentNew.this.getContext(), errorMsg).m23623s();
                return;
            }
            if (ShowNoteFragmentNew.this.f65762X2 != null) {
                ShowNoteFragmentNew.this.f65762X2.m72809d(ShowNoteFragmentNew.this.f65757W2);
            }
            C6518a.m23606k(ShowNoteFragmentNew.this.getContext(), "操作失败").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$w */
    public class C18321w implements InterfaceC40499d<Note> {
        public C18321w() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            if (C26117w.m106867s(ShowNoteFragmentNew.this.f65681E1) && C26117w.m106867s(ShowNoteFragmentNew.this.f65788e2) && C26117w.m106867s(ShowNoteFragmentNew.this.f65722O2)) {
                if (note == null || !(note.getEditStatus() == 3 || note.getEditStatus() == 1 || note.getEditStatus() == 4)) {
                    ShowNoteFragmentNew.this.m71471Lg();
                    ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
                    if (ShowNoteFragmentNew.this.m71815sf()) {
                        classCastScreenManagerM101093h.m101099D(ShowNoteFragmentNew.this.f65815m, 1);
                    }
                    ShowNoteFragmentNew.this.f65844t1.setVisibility(0);
                    C8162a.m31304d(ShowNoteFragmentNew.this.getActivity(), ShowNoteFragmentNew.this.f65870z3);
                } else {
                    ShowNoteFragmentNew.this.f65844t1.setVisibility(8);
                }
            }
            ShowNoteFragmentNew.this.m71739Ah(note);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$w0 */
    public class C18322w0 extends AbstractC37734d {
        public C18322w0() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (C26117w.m106867s(result)) {
                return;
            }
            C17267s.m66915i(ShowNoteFragmentNew.this.f65799i, 1, result, new Gson().m107913D(C13449m.m51839b(ShowNoteFragmentNew.this.f65799i, ShowNoteFragmentNew.this.f65811l)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$w1 */
    public class C18323w1 extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$w1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ StringBuilder val$aids;

            public a(final StringBuilder val$aids) {
                this.val$aids = val$aids;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ShowNoteFragmentNew.this.m71511Re(this.val$aids.toString());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18323w1() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            AttChatCourse att_chat_course;
            if (!C26117w.m106867s(result)) {
                try {
                    ArrayList<Attachment> arrayListM156011c = C37914j.m156011c(result);
                    if (arrayListM156011c != null && !arrayListM156011c.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder();
                        for (Attachment attachment : arrayListM156011c) {
                            if (attachment.getAttachmentType() == 15 && (att_chat_course = attachment.getAtt_chat_course()) != null && att_chat_course.getAtype() == 41) {
                                sb2.append(att_chat_course.getAid() + "");
                                sb2.append(",");
                            }
                        }
                        ShowNoteFragmentNew.this.f65823o.post(new a(sb2));
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$w2 */
    public class ViewOnClickListenerC18324w2 implements View.OnClickListener {
        public ViewOnClickListenerC18324w2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShowNoteFragmentNew.this.m71793ff();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$x */
    public class DialogInterfaceOnClickListenerC18325x implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18325x() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew.this.m71611he();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$x0 */
    public class C18326x0 extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$x0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$content;
            final /* synthetic */ String val$posInfo;

            public a(final String val$posInfo, final String val$content) {
                this.val$posInfo = val$posInfo;
                this.val$content = val$content;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
                showNoteFragmentNew.m71787df(0, -1, true, showNoteFragmentNew.f65691G3, this.val$posInfo, this.val$content);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18326x0() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (C26119y.m106919e0(ShowNoteFragmentNew.this.getContext()) || C26117w.m106867s(result)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(result);
                String strOptString = jSONObject.optString("posInfo");
                String string = jSONObject.getString("content");
                if (C26117w.m106867s(strOptString)) {
                    return;
                }
                ShowNoteFragmentNew.this.f65823o.post(new a(strOptString, string));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$x1 */
    public class C18327x1 implements Observer<C32518b<TData<String>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$x1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONArray val$pptActiveData;

            public a(final JSONArray val$pptActiveData) {
                this.val$pptActiveData = val$pptActiveData;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ShowNoteFragmentNew.this.f65848u1 != null) {
                    ShowNoteFragmentNew.this.f65848u1.m30546c0(this.val$pptActiveData.toString());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18327x1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            TData<String> tData;
            if (apiResponse.m132376g() && !C26119y.m106919e0(ShowNoteFragmentNew.this.f65799i) && (tData = apiResponse.f125855c) != null && tData.getResult() == 1) {
                String data = tData.getData();
                if (!C26117w.m106867s(data)) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(data).optJSONArray("pptActiveData");
                        if (jSONArrayOptJSONArray != null) {
                            ShowNoteFragmentNew.this.f65823o.postDelayed(new a(jSONArrayOptJSONArray), 500L);
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$x2 */
    public class C18328x2 implements InterfaceC40499d<Note> {
        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            if (note != null && (note.getEditStatus() == 3 || note.getEditStatus() == 1 || note.getEditStatus() == 4)) {
                ShowNoteFragmentNew.this.f65844t1.setVisibility(8);
                return;
            }
            ShowNoteFragmentNew.this.m71452Je(0);
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            if (ShowNoteFragmentNew.this.m71815sf()) {
                classCastScreenManagerM101093h.m101099D(ShowNoteFragmentNew.this.f65815m, 1);
            }
            ShowNoteFragmentNew.this.f65844t1.setVisibility(0);
        }

        public C18328x2() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$y */
    public class C18329y implements ScreenCastController.InterfaceC24791e {

        /* renamed from: a */
        public final /* synthetic */ ClassCastScreenManager f66008a;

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

        public C18329y(final ClassCastScreenManager val$manager) {
            this.f66008a = val$manager;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: d */
        public void mo25894d(int clickMode) {
            C40349c.m163836b().m163841g(0);
            if (ShowNoteFragmentNew.this.f65684F == C10883e.f36860i0) {
                this.f66008a.m101109N(ShowNoteFragmentNew.this.f65791f2.getId() + "", 0, clickMode);
                return;
            }
            this.f66008a.m101098C(ShowNoteFragmentNew.this.f65815m, 0, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: e */
        public void mo25895e(int clickMode) {
            C40349c.m163836b().m163841g(0);
            if (ShowNoteFragmentNew.this.f65684F == C10883e.f36860i0) {
                this.f66008a.m101109N(ShowNoteFragmentNew.this.f65791f2.getId() + "", 1, clickMode);
                return;
            }
            this.f66008a.m101098C(ShowNoteFragmentNew.this.f65815m, 1, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: t */
        public void mo25896t() {
            C40349c.m163836b().m163841g(0);
            if (ShowNoteFragmentNew.this.f65684F == C10883e.f36860i0) {
                this.f66008a.m101109N(ShowNoteFragmentNew.this.f65791f2.getId() + "", -1, 2);
                return;
            }
            this.f66008a.m101098C(ShowNoteFragmentNew.this.f65815m, -1, 2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$y0 */
    public class C18330y0 implements Observer<C32518b<TData<String>>> {
        public C18330y0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$y1 */
    public class C18331y1 extends C2815a<ArrayList<NoticePersonnelInfo>> {
        public C18331y1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$y2 */
    public class C18332y2 implements InterfaceC40498c<Note> {
        public C18332y2() {
        }

        /* renamed from: a */
        public Note m71894a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM67335w = ShowNoteFragmentNew.this.f65733R.m67335w(ShowNoteFragmentNew.this.f65815m);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM67335w;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM71894a = m71894a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM71894a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$z */
    public class RunnableC18333z implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18333z() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoteFragmentNew.this.f65693H1.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$z0 */
    public class C18334z0 implements Observer<C32518b<TData<String>>> {
        public C18334z0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$z1 */
    public class C18335z1 implements CToolbar.InterfaceC8173c {
        public C18335z1() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == ShowNoteFragmentNew.this.f65770Z1.getLeftAction()) {
                ShowNoteFragmentNew.this.f65799i.onBackPressed();
                return;
            }
            if (actionView == ShowNoteFragmentNew.this.f65770Z1.getRightAction2()) {
                ShowNoteFragmentNew.this.m71776Wg();
                return;
            }
            if (actionView != ShowNoteFragmentNew.this.f65770Z1.getTitleView() || ShowNoteFragmentNew.this.f65684F == C10883e.f36858h0 || ShowNoteFragmentNew.this.f65684F == C10883e.f36856g0 || ShowNoteFragmentNew.this.f65684F == C10883e.f36860i0 || ShowNoteFragmentNew.this.f65684F == C10883e.f36891y || !ShowNoteFragmentNew.this.f65826o3) {
                return;
            }
            if (ShowNoteFragmentNew.this.f65811l == null || ShowNoteFragmentNew.this.f65811l.getParent() == null || ShowNoteFragmentNew.this.f65811l.getParent().getCategory() != 5) {
                ShowNoteFragmentNew showNoteFragmentNew = ShowNoteFragmentNew.this;
                showNoteFragmentNew.m71598fg(showNoteFragmentNew.f65772a0, ShowNoteFragmentNew.this.f65776b0);
            } else {
                ShowNoteFragmentNew showNoteFragmentNew2 = ShowNoteFragmentNew.this;
                showNoteFragmentNew2.m71577bg(showNoteFragmentNew2.f65811l.getParent());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew$z2 */
    public class DialogInterfaceOnClickListenerC18336z2 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18336z2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew.this.m71617ie();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Bf */
    public void m71396Bf() {
        this.f65755W0 = 0;
        this.f65760X0 = 0L;
        this.f65832q1 = 1;
        this.f65781c1 = true;
        this.f65690G2 = "";
        this.f65688G = 0;
        this.f65706K2 = 0;
        this.f65831q.clear();
        this.f65710L2 = 0;
        this.f65714M2 = 0;
        m71453Jf();
        this.f65709L1.m70094o2(true);
        this.f65863y.setVisibility(8);
        this.f65709L1.m70084e2(8);
        NoteDetailAdapter noteDetailAdapter = this.f65709L1;
        if (noteDetailAdapter != null) {
            noteDetailAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wf */
    public void m71543Wf(TopicReply parent) {
        m71549Xf(parent, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ye */
    public String m71556Ye() {
        OperationAuth operationAuth;
        int i11;
        this.f65865y2 = new NoteHeadInfo();
        if (C26117w.m106867s(this.f65722O2)) {
            this.f65865y2.setIsSummary(1);
        } else {
            this.f65865y2.setIsSummary(0);
            this.f65865y2.setReceiveParams(m71548Xe(this.f65727P2));
            this.f65865y2.setCcParams(m71548Xe(this.f65731Q2));
        }
        this.f65865y2.setWebtype(1);
        TeachPlanData teachPlanData = this.f65685F1;
        String strM107913D = "";
        if (teachPlanData != null) {
            OperationAuth operation = teachPlanData.getOperation();
            TeachPlan plan = this.f65685F1.getPlan();
            if (plan != null) {
                this.f65865y2.setPuid(plan.getPuid());
                this.f65865y2.setCid(this.f65681E1);
                this.f65865y2.setContent("");
                this.f65865y2.setCreateName(plan.getCreateName());
                this.f65865y2.setCreateTime(m71536Ve(plan.getInsertTime()));
                this.f65865y2.setTitle(plan.getTitle());
                this.f65865y2.setReadCount("0");
                this.f65865y2.setUpdateText("");
                this.f65865y2.setOpenedState(3);
                this.f65865y2.setUpdateTime(m71536Ve(plan.getUpdateTime()));
                if (operation.getDelete() == 1) {
                    this.f65865y2.setHasDelete(1);
                } else {
                    this.f65865y2.setHasDelete(0);
                }
                this.f65865y2.setHasRecall(1);
                if (operation.getUpdate() == 0) {
                    this.f65865y2.setHasEdit(1);
                } else {
                    this.f65865y2.setHasEdit(0);
                }
                this.f65865y2.setHasReader(1);
                this.f65865y2.setCanSeeReadCount(0);
                this.f65865y2.setCanClickReadCount(0);
            }
        } else {
            LessonPlan lessonPlan = this.f65791f2;
            if (lessonPlan == null) {
                this.f65865y2.setPuid(this.f65811l.getCreaterPuid());
                this.f65865y2.setCid(m71445Ie());
                this.f65865y2.setContent("");
                this.f65865y2.setTitle(this.f65811l.getTitle());
                this.f65865y2.setCreateName(this.f65811l.getCreaterName());
                this.f65865y2.setCreateTime(m71536Ve(this.f65811l.getCreateTime()));
                this.f65865y2.setReadCount(this.f65811l.getReadPersonCount() + "");
                if (!C26117w.m106867s(this.f65811l.getS_readcount())) {
                    this.f65865y2.setS_readcount(this.f65811l.getS_readcount());
                }
                this.f65865y2.setUpdateText("");
                this.f65865y2.setTransInfo(this.f65811l.getTransInfo());
                if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f65811l.getCreaterPuid()) || C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), this.f65811l.getUserId())) {
                    m71701ug();
                    NoteInfo noteInfo = this.f65811l;
                    if (noteInfo == null || noteInfo.getEditStatus() == 2) {
                        this.f65865y2.setHasDelete(1);
                        this.f65865y2.setHasEdit(1);
                    } else {
                        this.f65865y2.setHasDelete(0);
                        this.f65865y2.setHasEdit(0);
                    }
                } else {
                    this.f65865y2.setHasDelete(1);
                    this.f65865y2.setHasEdit(1);
                }
                this.f65865y2.setHasReader(0);
                this.f65865y2.setCanSeeReadCount(this.f65811l.getShowRead());
                this.f65865y2.setCanClickReadCount(this.f65811l.getCanClickReadCount());
                if (C26117w.m106867s(this.f65735R2) || !C26117w.m106852d(this.f65735R2, "1") || this.f65739S2 == -1) {
                    this.f65865y2.setHasRecall(1);
                } else {
                    this.f65865y2.setHasRecall(0);
                }
                UserAuth userAuth = this.f65811l.getUserAuth();
                if (userAuth != null && (operationAuth = userAuth.getOperationAuth()) != null && operationAuth.getDelete() == 1) {
                    this.f65865y2.setHasDelete(0);
                }
                if (this.f65684F == C10883e.f36858h0) {
                    this.f65865y2.setHasDelete(1);
                    this.f65865y2.setHasEdit(1);
                    this.f65865y2.setHasReader(1);
                    this.f65865y2.setCanSeeReadCount(0);
                    this.f65865y2.setCanClickReadCount(0);
                }
                this.f65865y2.setOpenedState(this.f65811l.getOpenedState());
                if (!C26117w.m106867s(this.f65722O2)) {
                    this.f65865y2.setHasDelete(1);
                    this.f65865y2.setOpenedState(3);
                }
                this.f65865y2.setUpdateTime(m71536Ve(this.f65811l.getUpdateTime()));
                this.f65865y2.setReadStatisticUrl(m71389Ae(this.f65811l.getReadStatisticUrl()));
            } else if (lessonPlan != null) {
                this.f65865y2.setPuid(this.f65791f2.getCreateUid() + "");
                this.f65865y2.setCid(this.f65791f2.getId() + "");
                this.f65865y2.setContent("");
                this.f65865y2.setCreateName(this.f65791f2.getCreateName());
                this.f65865y2.setCreateTime(m71536Ve(this.f65791f2.getCreateTime()));
                this.f65865y2.setReadCount("0");
                this.f65865y2.setUpdateText("");
                this.f65865y2.setOpenedState(3);
                this.f65865y2.setUpdateTime(m71536Ve(this.f65791f2.getUpdateTime()));
                this.f65865y2.setHasDelete(1);
                this.f65865y2.setHasRecall(1);
                if (C26117w.m106852d(this.f65791f2.getCreateUid() + "", AccountManager.m97946E().m97969F().getPuid()) || (i11 = this.f65668B1) == 1 || i11 == 2) {
                    this.f65865y2.setHasEdit(0);
                } else {
                    this.f65865y2.setHasEdit(1);
                }
                this.f65865y2.setHasReader(1);
                this.f65865y2.setCanSeeReadCount(0);
                this.f65865y2.setCanClickReadCount(0);
            }
        }
        try {
            NoteHeadInfo noteHeadInfo = (NoteHeadInfo) C22765e0.m91329a(this.f65865y2);
            if (this.f65810k3) {
                noteHeadInfo.setHasDelete(1);
            }
            strM107913D = C41243d.m166798a().m107913D(noteHeadInfo);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C6335d.m22919d().m23008u().mo22909i(f65635Y3, "---getTitleJson---strjson==" + strM107913D);
        return strM107913D;
    }

    private void initView(View view) {
        AttachmentVideoView attachmentVideoView = (AttachmentVideoView) view.findViewById(C8207R.id.attachmentVideo);
        this.f65845t2 = attachmentVideoView;
        attachmentVideoView.setVisibility(8);
        View viewFindViewById = view.findViewById(C8207R.id.partCommentView);
        this.f65849u2 = viewFindViewById;
        this.f65697I1 = (SwipeRecyclerView) viewFindViewById.findViewById(C8207R.id.rv_comment);
        ImageView imageView = (ImageView) this.f65849u2.findViewById(C8207R.id.iv_close);
        this.f65701J1 = imageView;
        imageView.setOnClickListener(this.f65725P0);
        this.f65705K1 = (TextView) this.f65849u2.findViewById(C8207R.id.tvCooperateReply);
        this.f65849u2.setVisibility(8);
        this.f65849u2.setOnClickListener(this.f65725P0);
        View viewFindViewById2 = this.f65665A2.findViewById(C8207R.id.ll_draft_notice);
        this.f65869z2 = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f65721O1 = (NoteDetailRefreshLayout) view.findViewById(C8207R.id.refresh_layout);
        this.f65730Q1 = (SmartRefreshLayout) view.findViewById(C8207R.id.swipeRefresh);
        this.f65825o2 = (FrameLayout) view.findViewById(C8207R.id.fl_reply);
        View viewFindViewById3 = view.findViewById(C8207R.id.reply_bg);
        this.f65805j2 = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        View viewFindViewById4 = view.findViewById(C8207R.id.reply_viewLoading);
        this.f65813l2 = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
        TextView textView = (TextView) this.f65813l2.findViewById(C8207R.id.tvLoading);
        this.f65817m2 = textView;
        textView.setText(C8207R.string.note_repley_isending);
        this.f65805j2.setOnClickListener(this.f65725P0);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rl_cast);
        this.f65794g2 = relativeLayout;
        relativeLayout.setVisibility(8);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.mission_control);
        this.f65797h2 = textView2;
        textView2.setOnClickListener(this.f65725P0);
        this.f65801i2 = view.findViewById(C8207R.id.bottom);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f65770Z1 = cToolbar;
        AppCompatTextView titleView = cToolbar.getTitleView();
        this.f65785d2 = titleView;
        titleView.setOnClickListener(this.f65725P0);
        TextView textView3 = (TextView) view.findViewById(C8207R.id.tvDeleteTip);
        this.f65669B2 = textView3;
        textView3.setVisibility(8);
        this.f65774a2 = this.f65770Z1.getLeftAction();
        ActionView rightAction = this.f65770Z1.getRightAction();
        this.f65778b2 = rightAction;
        rightAction.setTextSize(13.0f);
        this.f65770Z1.setVisibility(this.f65838r3 ? 0 : 8);
        ViewGroup.LayoutParams layoutParams = this.f65778b2.getLayoutParams();
        layoutParams.width = (int) C6514d.m23592a(getContext(), 44.0f);
        layoutParams.height = (int) C6514d.m23592a(getContext(), 22.0f);
        this.f65778b2.setVisibility(8);
        ActionView rightAction2 = this.f65770Z1.getRightAction2();
        this.f65782c2 = rightAction2;
        rightAction2.setVisibility(0);
        this.f65770Z1.setOnActionClickListener(this.f65666A3);
        PowerfulRecyclerView powerfulRecyclerView = (PowerfulRecyclerView) view.findViewById(C8207R.id.rv_comment);
        this.f65693H1 = powerfulRecyclerView;
        m71808pf(powerfulRecyclerView);
        m71808pf(this.f65697I1);
        this.f65734R1 = new C18970a();
        this.f65721O1.setDelegate(this);
        C18971a0 c18971a0 = new C18971a0(this.f65799i, false);
        c18971a0.m74672u(R.color.white);
        c18971a0.m74639A(this.f65799i.getString(C25727R.string.pull_to_refresh_pull_label));
        c18971a0.m74641C(this.f65799i.getString(C25727R.string.pull_to_refresh_release_label2));
        c18971a0.m74640B(this.f65799i.getString(C25727R.string.pull_to_refresh_refreshing_label2));
        this.f65721O1.setRefreshViewHolder(c18971a0);
        this.f65721O1.m74350H(this.f65693H1);
        if (this.f65684F == C10883e.f36858h0) {
            this.f65721O1.setPullDownRefreshEnable(false);
        }
        NewNoteDetailHeaderView newNoteDetailHeaderView = new NewNoteDetailHeaderView(this.f65799i);
        this.f65713M1 = newNoteDetailHeaderView;
        newNoteDetailHeaderView.m74214a(C3025h.m4677a(getContext()));
        NewNoteDetailWebView newNoteDetailWebView = (NewNoteDetailWebView) this.f65713M1.getPreloadWebView().m4633s();
        this.f65717N1 = newNoteDetailWebView;
        newNoteDetailWebView.setFocusableInTouchMode(false);
        this.f65717N1.setHorizontalScrollBarEnabled(false);
        this.f65717N1.setVerticalScrollBarEnabled(false);
        m71651nf();
        m71805of();
        m71520Sg();
        if (this.f65848u1 == null) {
            m71513Rg(false);
            this.f65848u1 = new C8019u1(this.f65717N1, m22178i9());
            ((C8025w1) this.f65713M1.getPreloadWebView().m4630o()).m30645c(this.f65848u1);
            this.f65751V1.m72780l(this.f65693H1);
            this.f65751V1.m72781m(this.f65717N1);
            this.f65751V1.m72779k(this.f65848u1);
            this.f65848u1.m30557e3(this);
            this.f65848u1.m30525W2(this.f65664A1);
            this.f65848u1.m30541a3(this.f65868z1);
            this.f65848u1.m30625v3(this.f65668B1);
        }
        this.f65717N1.setOnOperationCallback(this);
        ImageView imageView2 = (ImageView) view.findViewById(C8207R.id.to_top);
        this.f65784d1 = imageView2;
        imageView2.setOnClickListener(new ViewOnClickListenerC18297q());
        view.findViewById(C8207R.id.toolbar).setOnClickListener(new ViewOnClickListenerC18301r());
        this.f65859x = view.findViewById(C8207R.id.myLayout);
        C18321w c18321w = null;
        if (C26117w.m106867s(this.f65788e2) && C26117w.m106867s(this.f65681E1) && C26117w.m106867s(this.f65722O2)) {
            this.f65785d2.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_detail_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if (C26117w.m106867s(this.f65681E1) && C26117w.m106867s(this.f65788e2) && C26117w.m106867s(this.f65722O2)) {
            this.f65785d2.setText(this.f65799i.getString(C8207R.string.tab_note));
        } else if (!C26117w.m106867s(this.f65681E1)) {
            this.f65785d2.setText(this.f65677D1);
            this.f65785d2.setOnClickListener(null);
        } else if (!C26117w.m106867s(this.f65788e2)) {
            this.f65785d2.setText("教案");
            this.f65785d2.setOnClickListener(null);
        } else if (!C26117w.m106867s(this.f65722O2)) {
            this.f65785d2.setText("总结");
            this.f65785d2.setOnClickListener(null);
        }
        if (this.f65684F == C10883e.f36858h0) {
            this.f65782c2.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.home_menu_left), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f65782c2.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_shared), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        this.f65782c2.setEnabled(false);
        this.f65782c2.setClickable(false);
        this.f65782c2.setVisibility(8);
        View viewFindViewById5 = view.findViewById(C8207R.id.bottomBar);
        this.f65741T = viewFindViewById5;
        viewFindViewById5.setVisibility(8);
        this.f65745U = (TextView) view.findViewById(C8207R.id.etReplyText);
        if (C26117w.m106867s(this.f65722O2)) {
            this.f65745U.setHint(getString(C8207R.string.reply_note_hint));
        } else {
            this.f65745U.setHint(getString(C8207R.string.pcenter_letter_reply));
        }
        this.f65745U.setFocusable(false);
        this.f65745U.setClickable(true);
        this.f65672C0 = (TextView) view.findViewById(C8207R.id.tv_praise_count);
        this.f65754W = (Button) view.findViewById(C8207R.id.btnShare);
        this.f65749V = (Button) view.findViewById(C8207R.id.btnPraise);
        this.f65754W.setVisibility(8);
        this.f65745U.setOnClickListener(this.f65725P0);
        this.f65749V.setOnClickListener(this.f65725P0);
        this.f65754W.setOnClickListener(this.f65725P0);
        this.f65693H1.addOnScrollListener(new C18305s());
        this.f65693H1.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.mobile.note.ui.w1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return ShowNoteFragmentNew.m71661p9(this.f67334a, view2, motionEvent);
            }
        });
        View viewFindViewById6 = view.findViewById(C8207R.id.viewLoading);
        this.f65847u = viewFindViewById6;
        viewFindViewById6.setVisibility(8);
        this.f65847u.setBackgroundColor(getResources().getColor(C8207R.color.white));
        View viewFindViewById7 = view.findViewById(C8207R.id.viewReload);
        this.f65851v = viewFindViewById7;
        viewFindViewById7.setVisibility(8);
        this.f65851v.setOnClickListener(this.f65725P0);
        this.f65855w = (TextView) view.findViewById(C8207R.id.tv_to_edit);
        this.f65764Y = (TextView) view.findViewById(C8207R.id.tvImageCount);
        int i11 = C10883e.f36861j;
        if (this.f65688G == C10883e.f36823G) {
            this.f65840s1 = true;
            this.f65760X0 = this.f65799i.getIntent().getLongExtra(C33668q.f128739i, 0L);
            this.f65824o1 = this.f65799i.getIntent().getStringExtra(RemoteMessageConst.MSGID);
            this.f65700J.setOrders(2);
        }
        ImageView imageView3 = (ImageView) view.findViewById(C8207R.id.btnSelectImage);
        this.f65759X = imageView3;
        imageView3.setOnClickListener(this.f65725P0);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(C8207R.id.rlLoadAll);
        this.f65863y = relativeLayout2;
        relativeLayout2.setOnClickListener(this.f65725P0);
        Button button = (Button) this.f65741T.findViewById(C8207R.id.btn_smilies);
        this.f65800i1 = button;
        button.setVisibility(8);
        this.f65800i1.setOnClickListener(new ViewOnClickListenerC18259h3(this, c18321w));
        this.f65844t1 = (ScreenCastController) view.findViewById(C8207R.id.screen_control);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: kf */
    public void m71632kf(int status, boolean refresh) {
        if (status != 2) {
            this.f65723O3 = status;
            ClassCastScreenManager.m101093h().m101121Z(this.f65723O3);
        } else if (!refresh) {
            m71592eg();
        }
        m71652ng();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rh */
    public synchronized void m71680rh() {
        try {
            this.f65709L1.m70094o2(false);
            this.f65782c2.setEnabled(false);
            NoteReplyOrder noteReplyOrder = this.f65700J;
            noteReplyOrder.setOrders(noteReplyOrder.getOrders() == 2 ? 3 : 2);
            this.f65709L1.m70093n2(this.f65700J.getOrders());
            List<TopicReply> list = this.f65831q;
            if (list == null || list.isEmpty() || (this.f65831q.size() + m71542Wd() != this.f65867z && this.f65698I2 != 1)) {
                this.f65831q.clear();
                this.f65867z = 0;
                this.f65690G2 = "";
                this.f65698I2 = 0;
                this.f65832q1 = 1;
                this.f65781c1 = true;
                this.f65710L2 = 0;
                this.f65709L1.m70094o2(true);
                this.f65782c2.setEnabled(true);
                m71453Jf();
                return;
            }
            this.f65709L1.m70094o2(true);
            this.f65782c2.setEnabled(true);
            m71463Kh();
            this.f65709L1.notifyDataSetChanged();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: se */
    public void m71686se(TopicReply reply, TopicReply parentReply) {
        m71693te(reply, parentReply, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: te */
    public void m71693te(TopicReply reply, TopicReply parentReply, int position) {
        m71439Hg(true);
        this.f65716N = reply;
        this.f65667B = parentReply;
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data == null || img_data.size() <= 0) {
            m71782bf(0, position, false);
        } else {
            m71782bf(1, position, false);
        }
    }

    /* renamed from: we */
    private int m71716we(List<Parcelable> replyList) {
        for (int i11 = 0; i11 < replyList.size(); i11++) {
            Parcelable parcelable = replyList.get(i11);
            if (parcelable instanceof TopicReply) {
                TopicReply topicReply = (TopicReply) parcelable;
                if (topicReply.getId() == this.f65760X0) {
                    m71549Xf(topicReply, i11);
                    return i11;
                }
            }
        }
        return -1;
    }

    /* renamed from: xe */
    private int m71723xe(List<TopicReply> replyList) {
        for (int i11 = 0; i11 < replyList.size(); i11++) {
            if (replyList.get(i11).getId() == this.f65760X0) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteDetailWebView.InterfaceC18792b
    /* renamed from: P3 */
    public boolean mo71762P3() {
        return false;
    }

    /* renamed from: Se */
    public final int m71766Se(long replyId) {
        for (int i11 = 0; i11 < this.f65839s.size(); i11++) {
            Parcelable parcelable = this.f65839s.get(i11);
            if ((parcelable instanceof CooperateNoteReply) && ((CooperateNoteReply) parcelable).getId() == replyId) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: Te */
    public final int m71768Te(String sid2) {
        for (int i11 = 0; i11 < this.f65839s.size(); i11++) {
            Parcelable parcelable = this.f65839s.get(i11);
            if ((parcelable instanceof NotePartReplyContent) && C26117w.m106852d(((NotePartReplyContent) parcelable).getId(), sid2)) {
                return i11;
            }
        }
        return 0;
    }

    /* renamed from: Uf */
    public final void m71772Uf(CooperateNoteReply parent) {
        m71773Vf(parent, -1);
    }

    /* renamed from: cg */
    public void m71784cg(String data) {
        m71788dg(data, false);
    }

    /* renamed from: de */
    public void m71786de(int pos) {
        this.f65746U1 = null;
        if (this.f65804j1) {
            m71659oe(pos, "");
        } else {
            m71801lf();
        }
    }

    /* renamed from: ef */
    public void m71791ef(int position, boolean isPartComment) {
        m71782bf(0, position, isPartComment);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return false;
    }

    /* renamed from: hh */
    public void m71796hh(int pos, List<String> list_image) {
        this.f65818m3 = null;
        if (list_image == null || C26119y.m106919e0(this.f65799i)) {
            return;
        }
        C40496a.m164886b().mo31222a(new C18245f(list_image)).mo31204a(this, new C18240e(pos));
    }

    /* renamed from: qe */
    public final void m71810qe(CooperateNoteReply reply, CooperateNoteReply parentReply) {
        m71812re(reply, parentReply, -1);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout.InterfaceC18850i
    /* renamed from: r2 */
    public boolean mo71811r2(NoteDetailRefreshLayout refreshLayout) {
        return false;
    }

    /* renamed from: re */
    public final void m71812re(CooperateNoteReply reply, CooperateNoteReply parentReply, int position) {
        String sid2;
        NotePartReplyContent notePartReplyContentM71760Ne;
        m71439Hg(true);
        this.f65720O = reply;
        this.f65671C = parentReply;
        String content = "";
        if (parentReply != null) {
            if (parentReply.getParent_id() != -1) {
                CooperateNoteReply cooperateNoteReplyM71747Ee = m71747Ee(parentReply.getParent_id());
                sid2 = cooperateNoteReplyM71747Ee != null ? cooperateNoteReplyM71747Ee.getSid2() : "";
            } else {
                sid2 = parentReply.getSid2();
            }
            if (!C26117w.m106867s(sid2) && (notePartReplyContentM71760Ne = m71760Ne(sid2)) != null) {
                content = notePartReplyContentM71760Ne.getContent();
            }
        }
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data == null || img_data.size() <= 0) {
            m71783cf(0, position, true, content);
        } else {
            m71783cf(1, position, true, content);
        }
    }

    /* renamed from: Ae */
    private String m71389Ae(String url) {
        try {
            if (C26117w.m106867s(url)) {
                return url;
            }
            StringBuilder sb2 = new StringBuilder(url);
            if (C33960f.m137137m(url) && C33960f.m137137m(this.f65718N2)) {
                if (url.contains("?")) {
                    JSONObject jSONObject = new JSONObject(this.f65718N2);
                    Iterator itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String str = (String) itKeys.next();
                        if (C33960f.m137137m(str)) {
                            sb2.append("&" + str + "=" + jSONObject.optString(str));
                        }
                    }
                } else {
                    sb2.append("?");
                    JSONObject jSONObject2 = new JSONObject(this.f65718N2);
                    Iterator itKeys2 = jSONObject2.keys();
                    while (itKeys2.hasNext()) {
                        String str2 = (String) itKeys2.next();
                        if (C33960f.m137137m(str2)) {
                            sb2.append("&" + str2 + "=" + jSONObject2.optString(str2));
                        }
                    }
                }
            }
            return sb2.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return url;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ag */
    public void m71390Ag() {
        if (!C33960f.m137127c(this.f65664A1)) {
            m71410Df(false);
        } else {
            this.f65744T3 = true;
            m71563Zf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Bg */
    public void m71397Bg() {
        NewNoteDetailHeaderView newNoteDetailHeaderView = this.f65713M1;
        if (newNoteDetailHeaderView == null || this.f65695H3 == null) {
            return;
        }
        this.f65695H3.m102705q().m102763i(((ViewGroup) newNoteDetailHeaderView.getParent()).getTop());
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ff  */
    /* renamed from: Cf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m71403Cf() {
        int i11;
        Map<String, String> mapM54417h = this.f65768Z.m54417h("note_" + this.f65815m);
        if (mapM54417h != null) {
            String str = mapM54417h.get("replyContent");
            if (!C26117w.m106867s(str)) {
                this.f65745U.setHint(SmileUtils.getSmiledTextByIconSize(getContext(), str, 20));
            } else if (C26117w.m106867s(this.f65722O2)) {
                this.f65745U.setHint(getString(C8207R.string.reply_note_hint));
            } else {
                this.f65745U.setHint(getString(C8207R.string.pcenter_letter_reply));
            }
            String str2 = mapM54417h.get("images");
            if (!C26117w.m106865q(str2)) {
                try {
                    ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(str2, new C18308s2().m2969g());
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
                                    List list = (List) C41243d.m166798a().m107936s(str2, new C18312t2().m2969g());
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
                                if (i11 <= 0) {
                                }
                                m71769Tf();
                            }
                        }
                    }
                } catch (Exception e13) {
                    e = e13;
                    i11 = 0;
                }
                if (i11 <= 0) {
                    this.f65764Y.setText(i11 + "");
                    this.f65764Y.setVisibility(0);
                } else {
                    this.f65764Y.setVisibility(8);
                    this.f65764Y.setText("");
                }
            }
        } else {
            if (C26117w.m106867s(this.f65722O2)) {
                this.f65745U.setHint(getString(C8207R.string.reply_note_hint));
            } else {
                this.f65745U.setHint(getString(C8207R.string.pcenter_letter_reply));
            }
            this.f65764Y.setVisibility(8);
            this.f65764Y.setText("");
        }
        m71769Tf();
    }

    /* renamed from: D9 */
    public static /* synthetic */ int m71404D9(ShowNoteFragmentNew showNoteFragmentNew) {
        int i11 = showNoteFragmentNew.f65867z;
        showNoteFragmentNew.f65867z = i11 - 1;
        return i11;
    }

    /* renamed from: De */
    private void m71409De(int pos) {
        C18593k.m73117n(this.f65799i, this.f65811l.getNoteDraftCid(), 1, new C18257h1(pos));
    }

    /* renamed from: Dh */
    private void m71411Dh() {
        C8019u1 c8019u1 = this.f65848u1;
        if (c8019u1 != null) {
            c8019u1.m30489O0(new C18315u1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ef */
    public void m71417Ef() {
        C16351k.m63142c("openNote", "页面初始化结束");
        C16351k.m63141b("openNote", "开始获取笔记正文");
        m71830zg("----------loadNoteBody()---------mNoteId===" + this.f65815m);
        if (AccountManager.m97946E().m98012c0()) {
            if (this.f65721O1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                this.f65721O1.m74360p();
                return;
            }
            return;
        }
        if (this.f65684F != C10883e.f36858h0 && C26117w.m106867s(this.f65788e2) && C26117w.m106867s(this.f65681E1)) {
            if (C26117w.m106867s(this.f65815m) && C26117w.m106867s(this.f65819n)) {
                C6518a.m23606k(this.f65799i, "缺少笔记id,无法打开笔记").m23623s();
                this.f65799i.finish();
                return;
            }
            if (!this.f65769Z0) {
                this.f65847u.setVisibility(8);
            }
            C6335d.m22919d().mo22909i("loadNoteBody", "-------start--1111--" + System.currentTimeMillis());
            m71490Oe();
        }
    }

    /* renamed from: Fc */
    public static /* synthetic */ int m71422Fc(ShowNoteFragmentNew showNoteFragmentNew) {
        int i11 = showNoteFragmentNew.f65836r1;
        showNoteFragmentNew.f65836r1 = i11 + 1;
        return i11;
    }

    /* renamed from: Fh */
    private void m71425Fh(int count) {
        if (count <= 0) {
            this.f65672C0.setVisibility(8);
        } else {
            this.f65672C0.setText(C2979d.m4411b(count));
            this.f65672C0.setVisibility(0);
        }
    }

    /* renamed from: G9 */
    public static /* synthetic */ int m71426G9(ShowNoteFragmentNew showNoteFragmentNew) {
        int i11 = showNoteFragmentNew.f65832q1;
        showNoteFragmentNew.f65832q1 = i11 + 1;
        return i11;
    }

    /* renamed from: Gf */
    private void m71431Gf() {
        if (this.f65711L3 == null) {
            C21127j c21127j = new C21127j(this.f65799i, this.f65803j);
            this.f65711L3 = c21127j;
            c21127j.m83501h(new C18233c2());
        }
    }

    /* renamed from: Gh */
    private void m71432Gh(NoteInfo noteInfo) {
        if (noteInfo == null || !noteInfo.isShowPraiseCount2()) {
            this.f65672C0.setVisibility(8);
        } else {
            this.f65672C0.setText(noteInfo.getShowSpraisecount());
            this.f65672C0.setVisibility(0);
        }
    }

    /* renamed from: Hg */
    private void m71439Hg(boolean isEdit) {
        this.f65696I = isEdit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ie */
    public String m71445Ie() {
        String str = C26117w.m106867s(this.f65819n) ? this.f65815m : this.f65819n;
        return (this.f65811l == null || !C26117w.m106867s(str)) ? str : this.f65811l.getCid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: If */
    public void m71446If() {
        this.f65851v.setVisibility(8);
        this.f65847u.setVisibility(0);
        try {
            C18593k.m73097D(AccountManager.m97946E().m97969F().getPuid(), m71445Ie(), this.f65760X0 + "", "").observe(getViewLifecycleOwner(), new C18228b2());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Je */
    public void m71452Je(int version) {
        int i11 = this.f65674C2;
        if ((i11 == 1 || i11 == 2) && this.f65682E2) {
            m71438Hf();
        }
        this.f65851v.setVisibility(8);
        if (!this.f65769Z0) {
            this.f65847u.setVisibility(8);
        }
        C6335d.m22919d().mo22909i("loadNoteBody", "-------start--222222--" + System.currentTimeMillis());
        this.f65752V2 = "";
        try {
            C18593k.m73128y(m71445Ie(), this.f65674C2, 0, version, 1080, 1, 0).observe(getViewLifecycleOwner(), new C18246f0());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Jf */
    private void m71453Jf() {
        if (this.f65684F == C10883e.f36861j) {
            return;
        }
        this.f65734R1.m74634p(0);
        try {
            C18593k.m73115l(m71445Ie(), "", this.f65690G2, this.f65832q1, 20, this.f65700J.getOrders(), 0, "coopnote", 720, this.f65710L2).observe(getViewLifecycleOwner(), new C18290o0());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jg */
    public void m71454Jg(List<TopicImage> selectedBmp) {
        if (selectedBmp == null || selectedBmp.isEmpty()) {
            return;
        }
        NoteInfo noteInfo = this.f65811l;
        boolean z11 = noteInfo != null && C26117w.m106852d(noteInfo.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid());
        for (TopicImage topicImage : selectedBmp) {
            if (topicImage != null) {
                PreviewConfig config = topicImage.getConfig();
                if (config == null) {
                    config = new PreviewConfig();
                }
                config.setEdit(1);
                if (z11) {
                    config.setReplace(1);
                } else {
                    config.setReplace(0);
                }
                config.setShowOpt(1);
                topicImage.setConfig(config);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kg */
    public void m71462Kg(boolean isLocal, boolean isPreload) {
        m71830zg("----------setNoteData---------isLocal===" + isLocal + "----isPreload===" + isPreload + "---firstIn===" + this.f65766Y1);
        if (C26119y.m106919e0(this.f65799i)) {
            return;
        }
        if (this.f65685F1 != null || this.f65791f2 != null) {
            this.f65766Y1 = false;
            m71504Qe();
            this.f65801i2.setVisibility(0);
            this.f65741T.setVisibility(8);
            m71809pg(this.f65810k3);
            if (this.f65791f2 != null && this.f65848u1.m30458G1()) {
                this.f65794g2.setVisibility(0);
                m71652ng();
            }
            this.f65847u.setBackgroundColor(getResources().getColor(C8207R.color.transparent));
            this.f65847u.setVisibility(8);
            m71411Dh();
            return;
        }
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo == null) {
            this.f65847u.setBackgroundColor(getResources().getColor(C8207R.color.transparent));
            this.f65847u.setVisibility(8);
            return;
        }
        this.f65856w1.m29275j(noteInfo.getAttachment());
        if (isLocal) {
            this.f65801i2.setVisibility(8);
            this.f65741T.setVisibility(8);
        } else {
            if (this.f65766Y1 && this.f65769Z0) {
                m71453Jf();
            }
            this.f65801i2.setVisibility(0);
            m71748Eg();
        }
        m71809pg(this.f65810k3);
        NoteInfo noteInfo2 = this.f65811l;
        C18321w c18321w = null;
        if (noteInfo2 == null || noteInfo2.getIsPraise() != 0) {
            this.f65749V.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.bar_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f65749V.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        m71432Gh(this.f65811l);
        C17381o c17381o = this.f65850u3;
        if (c17381o != null) {
            c17381o.mo67677d(this.f65811l);
        }
        this.f65827p.clear();
        if (!this.f65852v1) {
            this.f65709L1.m18601i1(this.f65713M1);
        }
        this.f65734R1.m74636r("");
        this.f65709L1.m18555N1(this, this.f65693H1);
        this.f65709L1.m70086g2(this.f65811l);
        this.f65709L1.m70098s2(this.f65811l.getUserAuth());
        this.f65709L1.m70085f2(isLocal);
        if (!this.f65798h3) {
            this.f65709L1.m70092m2(this.f65760X0);
        }
        this.f65709L1.m70093n2(this.f65700J.getOrders());
        this.f65709L1.m70096q2(this.f65816m1);
        this.f65709L1.m70087h2(new C18279l3(this, c18321w));
        this.f65709L1.m70088i2(this.f65846t3);
        this.f65709L1.m70082c2(new C18295p1());
        if (C26117w.m106867s(this.f65722O2)) {
            if (this.f65811l.getParent() == null || this.f65811l.getParent().getCategory() != 5) {
                NoteInfo noteInfo3 = this.f65811l;
                if (noteInfo3 == null || noteInfo3.getOpenedState() <= 0) {
                    this.f65785d2.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_detail_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
                } else {
                    this.f65785d2.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_detail_title_public_icon), (Drawable) null, (Drawable) null, (Drawable) null);
                }
            } else {
                this.f65785d2.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_subject_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
        this.f65709L1.m70097r2(this);
        this.f65709L1.m70091l2(new C18299q1());
        this.f65709L1.m70083d2(this.f65684F);
        if (!isLocal) {
            m71653nh();
            this.f65782c2.setEnabled(true);
        }
        m71660og(isLocal);
        this.f65847u.setBackgroundColor(getResources().getColor(C8207R.color.transparent));
        this.f65847u.setVisibility(8);
        if (!this.f65724P || isLocal || this.f65798h3) {
            return;
        }
        m71791ef(-1, false);
    }

    /* renamed from: Le */
    private void m71469Le(int pos) {
        C18593k.m73127x(this.f65799i, 1080, m71445Ie(), this.f65811l.getCategory(), new C18252g1(pos));
    }

    /* renamed from: Lf */
    public static ShowNoteFragmentNew m71470Lf(Bundle args) {
        ShowNoteFragmentNew showNoteFragmentNew = new ShowNoteFragmentNew();
        showNoteFragmentNew.setArguments(args);
        return showNoteFragmentNew;
    }

    /* renamed from: Me */
    private DataHolder m71477Me() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(m71828ze()).m31238j(true);
    }

    /* renamed from: Mf */
    private Resource m71478Mf(NoteInfo noteInfo) {
        String strM107913D;
        if (noteInfo == null) {
            return null;
        }
        ResNote resNote = new ResNote();
        resNote.setCreaterId(noteInfo.getCreaterId());
        resNote.setCreaterName(noteInfo.getCreaterName());
        resNote.setCid(noteInfo.getCid());
        ArrayList<NoteImage> imgs = noteInfo.getImgs();
        ArrayList arrayList = new ArrayList();
        if (imgs != null) {
            Iterator<NoteImage> it = imgs.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getLitimg());
            }
        }
        if (arrayList.size() > 5) {
            resNote.setImgs(arrayList.subList(0, 5));
        } else {
            resNote.setImgs(arrayList);
        }
        String noteTitle = noteInfo.getNoteTitle(this.f65799i);
        if (C26117w.m106865q(noteTitle)) {
            noteTitle = "未命名笔记";
        }
        resNote.setTitle(noteTitle);
        resNote.setShareUrl(noteInfo.getShareUrl());
        resNote.setExtension(noteInfo.getExtension());
        Resource resource = new Resource();
        resource.setKey(noteInfo.getCid());
        resource.setCataid("100000021");
        try {
            strM107913D = C41243d.m166798a().m107913D(resNote);
        } catch (Exception unused) {
            strM107913D = "";
        }
        resource.setContent(strM107913D);
        return resource;
    }

    /* renamed from: Nf */
    private void m71484Nf() {
        if (this.f65684F == C10883e.f36860i0) {
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            HashMap<String, String> map = new HashMap<>();
            map.put("courseId", this.f65868z1);
            if (C33960f.m137137m(this.f65664A1)) {
                map.put("classId", this.f65664A1);
            }
            map.put("teachingPlanId", this.f65788e2);
            map.put("uid", AccountManager.m97946E().m97969F().getPuid());
            map.put("opt", "0");
            classCastScreenManagerM101093h.m101110O(map);
        }
    }

    /* renamed from: Od */
    private void m71489Od() {
        if (C2982g.m4431a("FORCE_DARK")) {
            try {
                this.f65717N1.setBackgroundColor(0);
                if (C22002o.m87784a().m87790f(getContext())) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        WebSettingsCompat.setAlgorithmicDarkeningAllowed(this.f65717N1.getSettings(), true);
                        return;
                    } else {
                        WebSettingsCompat.setForceDark(this.f65717N1.getSettings(), 2);
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    WebSettingsCompat.setAlgorithmicDarkeningAllowed(this.f65717N1.getSettings(), false);
                } else {
                    WebSettingsCompat.setForceDark(this.f65717N1.getSettings(), 0);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Of */
    private void m71491Of() {
        if (this.f65684F == C10883e.f36860i0) {
            m71471Lg();
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            HashMap<String, String> map = new HashMap<>();
            map.put("courseId", this.f65868z1);
            if (C33960f.m137137m(this.f65664A1)) {
                map.put("classId", this.f65664A1);
            }
            map.put("teachingPlanId", this.f65788e2);
            map.put("uid", AccountManager.m97946E().m97969F().getPuid());
            map.put("opt", "1");
            classCastScreenManagerM101093h.m101110O(map);
            this.f65844t1.m101356u();
            C8162a.m31304d(getActivity(), this.f65870z3);
        }
    }

    /* renamed from: Og */
    private void m71492Og() {
        View view = this.f65859x;
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC18254g3());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pd */
    public void m71497Pd(Attachment attachment) {
        if (attachment == null || attachment.getAtt_video() == null) {
            return;
        }
        String file_path = attachment.getAtt_video().getFile_path();
        if (C26117w.m106867s(file_path)) {
            return;
        }
        File file = new File(file_path);
        try {
            UriFile.factory().mo22841d().mo22828a(getContext(), file.exists() ? Uri.fromFile(file) : Uri.parse(file_path)).observe(getViewLifecycleOwner(), new C18225b(attachment));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Pe */
    private NoticeBody m71498Pe(int tabPosition) {
        TeachPlanBody.TeachPlanType teachPlanType = TeachPlanBody.TeachPlanType.CHANGE_TAB;
        return new NoticeBody(NoticeBody.MsgType.TEACH_PLAN.ordinal(), new TeachPlanBody(teachPlanType, new TeachPlanBody.TeachPlanData(tabPosition, this.f65791f2.getId() + "", teachPlanType.name())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pg */
    public void m71499Pg(TopicReply reply) {
        if (this.f65811l == null) {
            return;
        }
        C18593k.m73100G(getActivity(), reply.getTop() == 1 ? 0 : 1, reply.getUuid(), m71445Ie(), new C18311t1(reply));
    }

    /* renamed from: Qe */
    private void m71504Qe() {
        C8019u1 c8019u1;
        int i11 = this.f65684F;
        if ((i11 == C10883e.f36856g0 || i11 == C10883e.f36860i0) && (c8019u1 = this.f65848u1) != null) {
            c8019u1.m30489O0(new C18323w1());
        }
    }

    /* renamed from: Qg */
    private void m71505Qg() {
        ArrayList<Attachment> attachment = this.f65811l.getAttachment();
        if (attachment == null || attachment.isEmpty()) {
            return;
        }
        for (int size = attachment.size(); size > 0; size--) {
            Attachment attachment2 = attachment.get(size - 1);
            if (attachment2.getAttachmentType() == 51) {
                this.f65857w2 = attachment2;
                this.f65823o.postDelayed(new RunnableC18319v1(), 200L);
                m71461Kf(attachment2);
                this.f65853v2 = true;
                return;
            }
        }
    }

    /* renamed from: Rd */
    private void m71510Rd(List<AttDomView> attDomViewList) {
        AttDomView attDomViewM102756b;
        if (this.f65717N1 != null) {
            m71814rg(attDomViewList);
            for (AttDomView attDomView : attDomViewList) {
                if (attDomView.getAttachmentDom() == null || (attDomViewM102756b = this.f65695H3.m102705q().m102756b(attDomView.getAttachmentDom().getCId())) == null) {
                    if (attDomView.getAttachmentView() instanceof AttVideoDomView) {
                        ((AttVideoDomView) attDomView.getAttachmentView()).setVideoListener(this.f65707K3);
                        this.f65695H3.m102705q().m102762h(attDomView);
                    }
                    AttDOMRect domBounds = attDomView.getAttachmentDom().getDomBounds();
                    attDomView.setOnAttPreClickListener(this.f65699I3);
                    attDomView.setOnAttLongClickListener(this.f65703J3);
                    this.f65717N1.addView(attDomView, new AbsoluteLayout.LayoutParams(domBounds.getWidth(), domBounds.getHeight(), (int) domBounds.getX(), (int) domBounds.getY()));
                } else {
                    attDomViewM102756b.setAttachmentDom(attDomView.getAttachmentDom());
                    attDomViewM102756b.setAttachmentBounds(attDomView.getAttachmentDom().getDomBounds());
                    AttDOMRect domBounds2 = attDomView.getAttachmentDom().getDomBounds();
                    AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) attDomViewM102756b.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.x = (int) domBounds2.getX();
                        layoutParams.y = (int) domBounds2.getY();
                        attDomViewM102756b.setLayoutParams(layoutParams);
                    }
                }
            }
            m71397Bg();
        }
    }

    /* renamed from: Rf */
    private void m71512Rf(NoteInfo noteInfo) {
        if (noteInfo == null) {
            return;
        }
        C17267s.m66914h(this.f65799i, 1, new Gson().m107913D(C13449m.m51839b(this.f65799i, noteInfo)));
    }

    /* renamed from: Rg */
    private void m71513Rg(boolean isLocal) {
        NewNoteDetailWebView newNoteDetailWebView = this.f65717N1;
        if (newNoteDetailWebView == null) {
            return;
        }
        newNoteDetailWebView.setWebViewClient(new C18267j1(isLocal));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sd */
    public void m71518Sd(String puid, boolean remove) {
        ValidateFriendActivity.m100023s5(this.f65799i, 65446, puid, remove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sf */
    public void m71519Sf() {
        if (this.f65811l == null) {
            return;
        }
        C18597o.m73187d(this.f65799i, m71445Ie(), new Observer() { // from class: com.chaoxing.mobile.note.ui.a2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShowNoteFragmentNew.m71675r9(this.f66557a, (C32518b) obj);
            }
        });
    }

    /* renamed from: Sg */
    private void m71520Sg() {
        C37267a c37267a = new C37267a();
        c37267a.mo153228a(this.f65717N1, -1);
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
        this.f65686F2 = c17377s;
        c17377s.m67643f(c34976l);
        this.f65686F2.m67642e(this.f65693H1, this.f65717N1);
        this.f65717N1.setWebChromeClient(c34976l);
        this.f65717N1.setHorizontalScrollBarEnabled(false);
        this.f65717N1.setVerticalScrollBarEnabled(false);
        m71489Od();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ud */
    public void m71529Ud() {
        if (this.f65828p1) {
            return;
        }
        List<Parcelable> list = this.f65827p;
        if (list != null && !list.isEmpty()) {
            for (int size = this.f65827p.size() - 1; size >= 0; size--) {
                Parcelable parcelable = this.f65827p.get(size);
                if (parcelable instanceof TopicReply) {
                    this.f65827p.remove(size);
                } else if (parcelable instanceof RecommendNote) {
                    this.f65827p.remove(size);
                } else if (parcelable instanceof NoteReplyMoreBean) {
                    this.f65827p.remove(size);
                } else if (parcelable instanceof Banner) {
                    this.f65827p.remove(size);
                } else if ((parcelable instanceof NoteDetailHeader) && ((NoteDetailHeader) parcelable).getNumber() == 1) {
                    this.f65827p.remove(size);
                }
            }
        }
        RecommendData4Note recommendData4Note = this.f65678D2;
        if (recommendData4Note != null) {
            List<RecommendNote> data = recommendData4Note.getData();
            if (this.f65678D2 != null && data != null && !data.isEmpty()) {
                Banner banner = this.f65678D2.getBanner();
                if (banner == null) {
                    banner = new Banner();
                }
                this.f65827p.add(banner);
                data.get(data.size() - 1).setEnd(true);
                this.f65827p.addAll(data);
            }
        }
        NoteDetailHeader noteDetailHeader = new NoteDetailHeader(1);
        noteDetailHeader.setmNote(this.f65811l);
        this.f65827p.add(noteDetailHeader);
        m71700ue();
        NoteDetailAdapter noteDetailAdapter = this.f65709L1;
        if (noteDetailAdapter != null) {
            noteDetailAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ug */
    public void m71530Ug() {
        if (this.f65811l == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(2);
        sourceData.setChatAttachment(C13449m.m51839b(this.f65799i, this.f65811l));
        C13449m.m51823M(this.f65799i, sourceData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Vd */
    public void m71535Vd(List<TopicReply> topicReplyList) {
        if (topicReplyList != null) {
            Iterator<TopicReply> it = topicReplyList.iterator();
            while (it.hasNext()) {
                this.f65793g1.m64782h(it.next().getAttachment());
            }
        }
    }

    /* renamed from: Ve */
    private String m71536Ve(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: Vg */
    private void m71537Vg() {
        if (this.f65811l == null) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f65799i);
        if (this.f65811l.getOpenedState() == 0) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_private_message));
        } else if (this.f65811l.getOpenedState() == 2) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_limit_message));
        }
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC18231c0());
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wd */
    public int m71542Wd() {
        int i11 = this.f65755W0;
        if (i11 - 1 <= 0) {
            return 0;
        }
        return ((i11 - 1) / 20) * 20;
    }

    /* renamed from: Xe */
    private ArrayList<NoticePersonnelInfo> m71548Xe(String receiveParams) {
        return !C26117w.m106867s(receiveParams) ? (ArrayList) C41243d.m166798a().m107936s(receiveParams, new C18331y1().m2969g()) : new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xf */
    public void m71549Xf(TopicReply parent, int position) {
        this.f65667B = parent;
        this.f65745U.setHint(getString(C8207R.string.topic_review) + " " + parent.getCreater_name());
        if (this.f65696I) {
            m71439Hg(false);
            this.f65716N = null;
        }
        this.f65676D = null;
        m71791ef(position, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xg */
    public void m71550Xg() {
        Intent intent = new Intent(getContext(), (Class<?>) AddCooperateNoteMemberActivity.class);
        intent.putExtra("noteCid", m71445Ie());
        NoteInfo noteInfo = this.f65811l;
        intent.putExtra("createrPuid", noteInfo == null ? "" : noteInfo.getCreaterPuid());
        startActivityForResult(intent, 65299);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Yd */
    public int m71555Yd() {
        List<TopicReply> list = this.f65831q;
        int i11 = 0;
        if (list != null && !list.isEmpty()) {
            for (TopicReply topicReply : this.f65831q) {
                int size = i11 + 1;
                List<TopicReply> second_data = topicReply.getSecond_data();
                if (second_data != null && !second_data.isEmpty()) {
                    if (topicReply.isExpend() || second_data.size() <= 5) {
                        size += second_data.size();
                    } else {
                        i11 += 7;
                    }
                }
                i11 = size;
            }
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Yg */
    public void m71557Yg() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getResources().getString(C8207R.string.close_ppt)).m24869N(getResources().getString(C8207R.string.screen_cast_status), new DialogInterfaceOnClickListenerC18278l2()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ze */
    public void m71562Ze() {
        if (C26117w.m106867s(this.f65779b3)) {
            try {
                C18593k.m73095B("MOBILE", m71445Ie(), System.currentTimeMillis()).observe(getViewLifecycleOwner(), new C18261i0());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Zf */
    private void m71563Zf() {
        String strM139393r = C35143b.m139393r(this.f65868z1, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getFid(), 6);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(strM139393r);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this.f65799i, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65296);
    }

    /* renamed from: ae */
    private LiveData<Note> m71569ae(Note note) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18247f1(note)).mo31205b(new C18242e1(mediatorLiveData));
        return mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: af */
    public void m71570af(CloudDiskFile1 file) {
        if (C26119y.m106919e0(this.f65799i)) {
            return;
        }
        CloudParams cloudParams = new CloudParams();
        cloudParams.setCloudDiskFile(file);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39769n(this.f65799i, cloudParams);
    }

    /* renamed from: be */
    private void m71576be() {
        List<Parcelable> list = this.f65827p;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int size = this.f65827p.size() - 1; size >= 0; size--) {
            Parcelable parcelable = this.f65827p.get(size);
            if (parcelable instanceof TopicReply) {
                this.f65827p.remove(size);
            } else if (parcelable instanceof NoteReplyMoreBean) {
                this.f65827p.remove(size);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bg */
    public void m71577bg(NoteBook noteBook) {
        Intent intent = new Intent(getContext(), (Class<?>) NoteHeJiInfoActivity.class);
        intent.putExtra("noteBook", noteBook);
        startActivityForResult(intent, 65300);
    }

    /* renamed from: bh */
    private void m71578bh() {
        ViewOnClickListenerC18541n0 viewOnClickListenerC18541n0 = new ViewOnClickListenerC18541n0(getContext());
        this.f65806j3 = viewOnClickListenerC18541n0;
        viewOnClickListenerC18541n0.m72801c(new C18293p());
        m71717wh();
        this.f65806j3.showAtLocation(getView(), 80, 0, 0);
        C6778g.m24682d().m24684b(this.f65806j3);
    }

    /* renamed from: ce */
    private void m71583ce() {
        NewNoteDetailHeaderView newNoteDetailHeaderView;
        if (this.f65736R3 || (newNoteDetailHeaderView = this.f65713M1) == null) {
            return;
        }
        this.f65736R3 = true;
        if (newNoteDetailHeaderView.getPreloadWebView().m4629n() == getActivity()) {
            this.f65713M1.getPreloadWebView().m4633s().removeAllViews();
            NewNoteDetailHeaderView newNoteDetailHeaderView2 = this.f65713M1;
            if (newNoteDetailHeaderView2 != null) {
                newNoteDetailHeaderView2.getPreloadWebView().m4628m(getActivity());
            }
        }
    }

    /* renamed from: eg */
    private void m71592eg() {
        WebViewerParams webViewerParams = new WebViewerParams();
        if (C26117w.m106867s(this.f65664A1)) {
            webViewerParams.setUrl(C21883s.m86631C5(this.f65868z1));
        } else {
            webViewerParams.setUrl(C21883s.m86616B5(this.f65664A1));
        }
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fe */
    public UploadAttachment m71597fe(Attachment attachment) {
        UploadAttachment uploadAttachment = new UploadAttachment();
        uploadAttachment.setAttachment(attachment);
        uploadAttachment.setId(m71445Ie());
        uploadAttachment.setFrom(C10883e.f36841Y);
        uploadAttachment.setAttachmentType(26);
        return uploadAttachment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fg */
    public void m71598fg(String notebookCid, String notebookName) {
        if (this.f65811l != null && (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), this.f65811l.getCreaterId()) || TextUtils.equals(AccountManager.m97946E().m97969F().getPuid(), this.f65811l.getCreaterPuid()))) {
            C32825f.m133578j().m133594m(getContext().getApplicationContext(), notebookCid).observe(this, new C18238d2(notebookCid, notebookName));
            return;
        }
        if (C26117w.m106867s(notebookCid)) {
            return;
        }
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo == null || noteInfo.getOpenedState() != 0) {
            Intent intent = new Intent(this.f65799i, (Class<?>) ShareNoteListActivity.class);
            intent.putExtra("noteBookCid", notebookCid);
            if (this.f65811l != null) {
                notebookName = notebookName + "(" + this.f65811l.getCreaterName() + ")";
            }
            intent.putExtra("noteBookName", notebookName);
            startActivity(intent);
        }
    }

    /* renamed from: gf */
    private void m71604gf(int pos, NoteInfo mNote) {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra("editMode", true);
        intent.putExtra("editPos", pos);
        if (mNote != null) {
            intent.putExtra("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k((Note) C22765e0.m91329a(mNote)).m31238j(true).m31237g());
        }
        intent.putExtra("sends", this.f65727P2);
        intent.putExtra("toccs", this.f65731Q2);
        intent.putExtra("summary_uuid", this.f65722O2);
        intent.putExtra("focusPosition", this.f65746U1);
        intent.putExtra("noteBookCid", mNote.getNotebookCid());
        intent.putExtra(C10883e.f36843a, C10883e.f36870n0);
        startActivityForResult(intent, 65288);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gg */
    public void m71605gg(int rewardCount) {
        if (this.f65811l == null) {
            return;
        }
        Intent intent = new Intent(this.f65799i, (Class<?>) RewardUserListActivity.class);
        intent.putExtra("id", this.f65815m);
        intent.putExtra("rewardCount", rewardCount);
        intent.putExtra("category", "9");
        intent.putExtra("createid", this.f65811l.getCreaterId());
        startActivity(intent);
    }

    /* renamed from: gh */
    private void m71606gh(int pos, ArrayList<OpenImage> openImages) {
        if (openImages == null || C26119y.m106919e0(this.f65799i)) {
            return;
        }
        this.f65818m3 = openImages;
        C40496a.m164886b().mo31222a(new C18235d(openImages)).mo31204a(this, new C18230c(pos));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: he */
    public void m71611he() {
        if (this.f65811l == null) {
            return;
        }
        C18597o.m73184a(this.f65799i, m71445Ie(), false, new C18317v());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ie */
    public void m71617ie() {
        if (this.f65685F1 != null) {
            return;
        }
        C32825f.m133578j().m133604w(this.f65815m, getContext().getApplicationContext()).observe(this, new C18262i1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public void m71619ih(View v11) {
        C18983g0 c18983g0 = new C18983g0();
        c18983g0.m74736n(new C18289o());
        PopupWindow popupWindowM74732j = c18983g0.m74732j(this.f65799i);
        popupWindowM74732j.showAtLocation(v11, 53, (int) C6514d.m23592a(getActivity(), 8.0f), (int) C6514d.m23592a(getActivity(), 64.0f));
        C6778g.m24682d().m24684b(popupWindowM74732j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jg */
    public void m71625jg() {
        Audio audio = new Audio();
        audio.setId(C26117w.m106865q(this.f65819n) ? this.f65815m : this.f65819n);
        audio.setTitle(C26117w.m106867s(this.f65811l.getTitle()) ? "无标题" : this.f65811l.getTitle());
        audio.setData(Uri.parse(this.f65779b3));
        ArrayList arrayList = new ArrayList();
        arrayList.add(audio);
        C37919o.m156025q(getContext()).m156032n(getActivity(), arrayList, 0, 0);
        if (C37919o.m156025q(requireContext()).m156026f().m23289G()) {
            return;
        }
        try {
            C37919o.m156025q(getContext()).m156026f().m23292J().m23109v(getViewLifecycleOwner(), new C18271k0());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: jh */
    private void m71626jh() {
        if (C26117w.m106867s(this.f65681E1) && C26117w.m106867s(this.f65788e2) && C26117w.m106867s(this.f65722O2)) {
            return;
        }
        C32825f.m133578j().m133593l(getContext().getApplicationContext(), this.f65815m).observe(this, new C18250g());
    }

    /* renamed from: kh */
    private void m71633kh() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getResources().getString(C8207R.string.course_teacher_plan_tips));
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC18263i2());
        customerDialog.m24869N(getResources().getString(C8207R.string.common_go_to), new DialogInterfaceOnClickListenerC18268j2());
        customerDialog.show();
    }

    /* renamed from: mg */
    private void m71643mg() {
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo != null && ((noteInfo.getEditStatus() == 3 || this.f65811l.getEditStatus() == 1 || this.f65811l.getEditStatus() == 4) && C26117w.m106852d(this.f65811l.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()))) {
            if (this.f65721O1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                this.f65721O1.m74360p();
                return;
            }
            return;
        }
        m71830zg("----------refresh---------");
        this.f65769Z0 = true;
        this.f65781c1 = true;
        this.f65690G2 = "";
        this.f65832q1 = 1;
        this.f65698I2 = 0;
        this.f65710L2 = 0;
        this.f65714M2 = 0;
        this.f65766Y1 = true;
        this.f65831q.clear();
        m71452Je(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: mh */
    public void m71644mh() {
        if (this.f65831q == null) {
            return;
        }
        Collections.sort(this.f65831q, new C18243e2());
    }

    /* renamed from: ne */
    private void m71650ne(int pos, Note note) {
        if (note == null || note.getEditStatus() == 2) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoteActivity.class);
        intent.putExtra("editMode", true);
        intent.putExtra("editPos", pos);
        intent.putExtra("noteId", note.getCid());
        intent.putExtra("focusPosition", this.f65746U1);
        intent.putExtra("showNoteDetail", this.f65812l1);
        int i11 = this.f65684F;
        if (i11 == C10883e.f36814A) {
            intent.putExtra(C10883e.f36843a, i11);
        }
        int i12 = this.f65684F;
        if (i12 == C10883e.f36846b0) {
            intent.putExtra(C10883e.f36843a, i12);
            intent.putExtra("proIdStr", this.f65866y3);
            intent.putExtra("noteSyncUrl", this.f65761X1);
        }
        intent.putExtra("loadType", this.f65756W1);
        startActivityForResult(intent, 65284);
    }

    /* renamed from: nf */
    private void m71651nf() {
        NoteDetailAdapter noteDetailAdapter = new NoteDetailAdapter(this.f65827p);
        this.f65709L1 = noteDetailAdapter;
        noteDetailAdapter.setHasStableIds(true);
        this.f65709L1.m18517B(this.f65665A2);
        this.f65709L1.m18517B(this.f65713M1);
        this.f65709L1.m18522C1(this.f65734R1);
        this.f65734R1.m74634p(8);
        this.f65693H1.setAdapter(this.f65709L1);
    }

    /* renamed from: nh */
    private void m71653nh() {
        this.f65709L1.m70094o2(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oe */
    public void m71659oe(int pos, String value) {
        if (CommonUtils.isFastClick(1000L) || this.f65688G == C10883e.f36858h0) {
            return;
        }
        C6335d.m22919d().mo22909i("editNote", "location===============Y=" + this.f65717N1.getDistance_Y() + "----X" + this.f65717N1.getDistance_X() + "--ScrollX=" + this.f65717N1.getScrollX() + "--ScrollY=" + this.f65717N1.getScrollY() + "---RecyclerView ScrollY=" + this.f65693H1.getScrollY() + "---" + this.f65693H1.getY());
        if (this.f65685F1 != null) {
            NewNoteDetailWebView newNoteDetailWebView = this.f65717N1;
            if (newNoteDetailWebView == null || !newNoteDetailWebView.m74221f()) {
                Intent intent = new Intent(this.f65799i, (Class<?>) CreateNoteActivity.class);
                intent.putExtra("showNoteDetail", false);
                intent.putExtra("canChangeFolder", false);
                intent.putExtra("isSaveDraft", false);
                intent.putExtra("isShowSaveDraftPmt", false);
                intent.putExtra("isReadNoteDraft", false);
                intent.putExtra("needReturnData", false);
                intent.putExtra("useNewEditor", true);
                intent.putExtra("courseId", this.f65868z1);
                intent.putExtra("isMirror", this.f65673C1);
                intent.putExtra("role", this.f65668B1);
                intent.putExtra("classId", this.f65664A1);
                intent.putExtra("editorName", this.f65677D1);
                intent.putExtra("focusPosition", this.f65746U1);
                intent.putExtra(C10883e.f36843a, C10883e.f36856g0);
                int[] iArr = this.f65689G1;
                if (iArr != null) {
                    intent.putExtra("list_tools", iArr);
                }
                TeachPlan plan = this.f65685F1.getPlan();
                if (!C26117w.m106867s(this.f65681E1) && plan != null) {
                    Note note = new Note();
                    note.setTitle(plan.getTitle());
                    note.setCid(this.f65681E1);
                    EditorData editorData = new EditorData();
                    editorData.setId(this.f65681E1);
                    editorData.setContent(plan.getContent());
                    editorData.setTitle(plan.getTitle());
                    note.setEditorData(editorData);
                    note.setIsRtf(1);
                    intent.putExtra("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(note).m31238j(true).m31237g());
                }
                startActivityForResult(intent, 65286);
                return;
            }
            return;
        }
        if (this.f65791f2 == null) {
            if (!C26117w.m106867s(this.f65722O2)) {
                NewNoteDetailWebView newNoteDetailWebView2 = this.f65717N1;
                if (newNoteDetailWebView2 == null || !newNoteDetailWebView2.m74221f()) {
                    m71604gf(pos, this.f65811l);
                    return;
                }
                return;
            }
            if (System.currentTimeMillis() - this.f65864y1 < 500) {
                return;
            }
            NewNoteDetailWebView newNoteDetailWebView3 = this.f65717N1;
            if (newNoteDetailWebView3 == null || !newNoteDetailWebView3.m74221f()) {
                NoteInfo noteInfo = this.f65811l;
                if (noteInfo == null || !this.f65852v1) {
                    m71650ne(pos, noteInfo);
                    return;
                }
                boolean zIsCooperateNote = noteInfo.isCooperateNote();
                if (this.f65811l.getCategory() == 1 && !zIsCooperateNote) {
                    m71469Le(pos);
                    return;
                }
                if (!zIsCooperateNote || this.f65811l.isCooperate()) {
                    m71785ch(pos, this.f65811l);
                    return;
                } else if (C26117w.m106867s(this.f65811l.getNoteDraftCid())) {
                    m71785ch(pos, this.f65811l);
                    return;
                } else {
                    m71409De(pos);
                    return;
                }
            }
            return;
        }
        NewNoteDetailWebView newNoteDetailWebView4 = this.f65717N1;
        if (newNoteDetailWebView4 == null || !newNoteDetailWebView4.m74221f()) {
            Intent intent2 = new Intent(this.f65799i, (Class<?>) CreateNoteActivity.class);
            intent2.putExtra("showNoteDetail", false);
            intent2.putExtra("canChangeFolder", false);
            intent2.putExtra("isSaveDraft", false);
            intent2.putExtra("isShowSaveDraftPmt", false);
            intent2.putExtra("isReadNoteDraft", false);
            intent2.putExtra("needReturnData", false);
            intent2.putExtra("useNewEditor", true);
            intent2.putExtra("courseId", this.f65868z1);
            intent2.putExtra("role", this.f65668B1);
            intent2.putExtra("isMirror", this.f65673C1);
            intent2.putExtra("classId", this.f65664A1);
            intent2.putExtra("classtime", value);
            intent2.putExtra("editorName", this.f65791f2.getCourseName());
            intent2.putExtra("focusPosition", this.f65746U1);
            intent2.putExtra(C10883e.f36843a, C10883e.f36860i0);
            int[] iArr2 = this.f65689G1;
            if (iArr2 != null) {
                intent2.putExtra("list_tools", iArr2);
            }
            if (!C26117w.m106867s(this.f65788e2) && this.f65791f2 != null) {
                intent2.putExtra("teachPlanId", this.f65788e2);
                intent2.putExtra("teachPlanVersion", this.f65791f2.getVersion());
                Note note2 = new Note();
                note2.setTitle(this.f65791f2.getName());
                note2.setCid(UUID.randomUUID().toString());
                EditorData editorData2 = new EditorData();
                editorData2.setId(note2.getCid());
                editorData2.setContent(this.f65791f2.getTeachPlanContent());
                editorData2.setTitle(this.f65791f2.getName());
                note2.setEditorData(editorData2);
                note2.setIsRtf(1);
                intent2.putExtra("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(note2).m31238j(true).m31237g());
            }
            startActivityForResult(intent2, 65286);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: og */
    public void m71660og(boolean isLocal) {
        List<TopicReply> list;
        if (this.f65811l == null) {
            return;
        }
        this.f65827p.clear();
        if (!this.f65852v1) {
            NoteHeadInfo noteHeadInfo = new NoteHeadInfo();
            noteHeadInfo.setPuid(this.f65811l.getCreaterPuid());
            noteHeadInfo.setCreateName(this.f65811l.getCreaterName());
            noteHeadInfo.setCreateTime(this.f65811l.getUpdateTimeStr());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f65811l.getReadCount());
            String strM107913D = "";
            sb2.append("");
            noteHeadInfo.setReadCount(sb2.toString());
            noteHeadInfo.setHasDelete(0);
            noteHeadInfo.setHasEdit(0);
            noteHeadInfo.setOpenedState(this.f65811l.getOpenedState());
            noteHeadInfo.setUpdateTime(this.f65811l.getUpdateTimeStr());
            try {
                strM107913D = C41243d.m166798a().m107913D(noteHeadInfo);
            } catch (Exception unused) {
            }
            C6335d.m22919d().mo22909i("HtmlEditor", "json字符串：:" + strM107913D);
            NoteDetailHeader noteDetailHeader = new NoteDetailHeader(0);
            noteDetailHeader.setmNote(this.f65811l);
            this.f65827p.add(noteDetailHeader);
            ContentItems contentItems = new ContentItems(this.f65799i);
            contentItems.setContentText(this.f65811l);
            if (!contentItems.isEmpty()) {
                Parcelable parcelable = contentItems.get(contentItems.size() - 1);
                if ((parcelable instanceof NoteText) && C26117w.m106867s(((NoteText) parcelable).getText().trim())) {
                    contentItems.remove(parcelable);
                }
            }
            this.f65827p.addAll(contentItems);
            ArrayList<Attachment> attachment = this.f65811l.getAttachment();
            if (attachment != null) {
                AttachmentList attachmentList = new AttachmentList();
                attachmentList.setAttachmentList(attachment);
                this.f65827p.add(attachmentList);
            }
        }
        if (!C26117w.m106867s(this.f65811l.getUpdateText())) {
            NoteDetailHeader noteDetailHeader2 = new NoteDetailHeader(2);
            noteDetailHeader2.setmNote(this.f65811l);
            this.f65827p.add(noteDetailHeader2);
        }
        ArrayList<NoteInfo> arrayList = this.f65830p3;
        if (arrayList != null && !arrayList.isEmpty()) {
            NoteHeJiControlHeader noteHeJiControlHeader = new NoteHeJiControlHeader();
            noteHeJiControlHeader.setCurrentNote(this.f65811l);
            noteHeJiControlHeader.setHejiNotes(this.f65830p3);
            this.f65827p.add(noteHeJiControlHeader);
        }
        RecommendData4Note recommendData4Note = this.f65678D2;
        if (recommendData4Note != null && !isLocal) {
            List<RecommendNote> data = recommendData4Note.getData();
            if (this.f65678D2 != null && data != null && !data.isEmpty()) {
                Banner banner = this.f65678D2.getBanner();
                if (banner == null) {
                    banner = new Banner();
                }
                this.f65827p.add(banner);
                data.get(data.size() - 1).setEnd(true);
                this.f65827p.addAll(data);
            }
        }
        if (!isLocal) {
            NoteDetailHeader noteDetailHeader3 = new NoteDetailHeader(1);
            noteDetailHeader3.setmNote(this.f65811l);
            this.f65827p.add(noteDetailHeader3);
        }
        if (!isLocal && (list = this.f65831q) != null && !list.isEmpty()) {
            m71700ue();
        }
        NoteDetailAdapter noteDetailAdapter = this.f65709L1;
        if (noteDetailAdapter != null) {
            noteDetailAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: ph */
    private void m71666ph(RecommendNote recommendNote) {
        if (this.f65811l == null || recommendNote == null || !AccountManager.m97946E().m98013d0()) {
            return;
        }
        C18593k.m73101H(m71445Ie(), recommendNote.getStatId(), new C18330y0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qf */
    public void m71672qf() {
        if (C26117w.m106867s(this.f65788e2) && C26117w.m106867s(this.f65681E1) && C26117w.m106867s(this.f65722O2)) {
            NoteInfo noteInfo = this.f65811l;
            if (noteInfo != null && noteInfo.getParent() != null && this.f65811l.getParent().getCategory() == 5) {
                this.f65785d2.setTextColor(-13421773);
                this.f65785d2.setText(this.f65811l.getParent().getName());
                this.f65785d2.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_subject_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            NoteInfo noteInfo2 = this.f65811l;
            if (noteInfo2 == null || noteInfo2.getOpenedState() <= 0) {
                this.f65785d2.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_detail_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                this.f65785d2.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_detail_title_public_icon), (Drawable) null, (Drawable) null, (Drawable) null);
            }
            if (C26117w.m106867s(this.f65776b0)) {
                this.f65785d2.setTextColor(-16737793);
                this.f65785d2.setText(getString(C8207R.string.comment_root_folder));
                int i11 = this.f65684F;
                if (i11 == C10883e.f36858h0 || i11 == C10883e.f36891y || !this.f65826o3) {
                    this.f65785d2.setTextColor(-13421773);
                    return;
                }
                return;
            }
            this.f65785d2.setTextColor(-16737793);
            this.f65785d2.setText(this.f65776b0);
            int i12 = this.f65684F;
            if (i12 == C10883e.f36858h0 || i12 == C10883e.f36891y || !this.f65826o3) {
                this.f65785d2.setTextColor(-13421773);
            }
        }
    }

    /* renamed from: qg */
    private void m71673qg() {
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo == null) {
            return;
        }
        if (C26117w.m106852d(noteInfo.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            this.f65778b2.setVisibility(8);
            this.f65782c2.setVisibility(0);
            this.f65782c2.setClickable(true);
            this.f65782c2.setEnabled(true);
            return;
        }
        this.f65778b2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f65778b2.setText(C8207R.string.save);
        this.f65778b2.setTextColor(-16737793);
        this.f65778b2.setBackgroundResource(C8096R.drawable.cl_toolbar_action_background_border_blue);
        this.f65778b2.setPadding(1, 1, 1, 1);
        this.f65778b2.setOnClickListener(new ViewOnClickListenerC18324w2());
        this.f65778b2.setVisibility(0);
        this.f65778b2.setEnabled(true);
        this.f65782c2.setVisibility(0);
        this.f65782c2.setClickable(true);
        this.f65782c2.setEnabled(true);
    }

    /* renamed from: qh */
    private void m71674qh() {
        if (this.f65811l == null || f65634F4.isEmpty() || !AccountManager.m97946E().m98013d0()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < f65634F4.size(); i11++) {
            RecommendNote recommendNote = f65634F4.get(i11);
            if (!sb2.toString().contains(recommendNote.getStatId())) {
                if (i11 != 0) {
                    sb2.append(",");
                }
                sb2.append(recommendNote.getStatId());
            }
        }
        f65634F4.clear();
        C18593k.m73102I(m71445Ie(), sb2.toString(), new C18334z0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sh */
    public void m71687sh() {
        if (this.f65667B == null) {
            if (this.f65704K.size() >= 9) {
                C6518a.m23606k(this.f65799i, "评论最多只能添加9张图片").m23623s();
                return;
            }
        } else if (this.f65704K.size() >= 3) {
            C6518a.m23606k(this.f65799i, "回复评论最多只能添加3张图片").m23623s();
            return;
        }
        File file = new File(C15916q.m61442h() + System.currentTimeMillis() + C19747o.f72588d);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(getContext(), C0112b.m560a() + ".appFileProvider", file);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 65283);
    }

    /* renamed from: ue */
    private void m71700ue() {
        List<TopicReply> list = this.f65831q;
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (TopicReply topicReply : this.f65831q) {
            arrayList.clear();
            arrayList.add(topicReply);
            List<TopicReply> second_data = topicReply.getSecond_data();
            if (second_data == null || second_data.isEmpty()) {
                this.f65827p.addAll(arrayList);
            } else if (topicReply.isExpend() || second_data.size() <= 5) {
                arrayList.addAll(second_data);
                this.f65827p.addAll(arrayList);
            } else if (this.f65688G != C10883e.f36823G || this.f65760X0 == 0 || this.f65780c0 || this.f65798h3 || m71723xe(second_data) < 5) {
                arrayList.addAll(second_data.subList(0, 5));
                this.f65827p.addAll(arrayList);
                NoteReplyMoreBean noteReplyMoreBean = new NoteReplyMoreBean();
                noteReplyMoreBean.setTopicReply(topicReply);
                this.f65827p.add(noteReplyMoreBean);
            } else {
                topicReply.setExpend(true);
                arrayList.addAll(second_data);
                this.f65827p.addAll(arrayList);
            }
        }
    }

    /* renamed from: ug */
    private void m71701ug() {
        if (this.f65687F3) {
            return;
        }
        this.f65687F3 = true;
        MobclickAgent.onEvent(getContext(), "openOwnNote");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: uh */
    public void m71702uh() {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        PowerfulRecyclerView powerfulRecyclerView = this.f65693H1;
        if (powerfulRecyclerView == null || powerfulRecyclerView.getVisibility() != 0) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.f65693H1.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int i11 = staggeredGridLayoutManager.findFirstVisibleItemPositions(null)[0];
            iFindLastVisibleItemPosition = staggeredGridLayoutManager.findLastVisibleItemPositions(null)[0];
            iFindFirstVisibleItemPosition = i11;
        } else {
            iFindFirstVisibleItemPosition = 0;
            iFindLastVisibleItemPosition = 0;
        }
        if (iFindFirstVisibleItemPosition == 0) {
            return;
        }
        if (iFindLastVisibleItemPosition > 10) {
            this.f65693H1.scrollToPosition(10);
        }
        this.f65693H1.postDelayed(new RunnableC18333z(), 20L);
        this.f65784d1.setVisibility(8);
    }

    /* renamed from: ve */
    private void m71708ve() {
        C18593k.m73112i(this.f65799i, m71445Ie(), "word", "1", new C18258h2());
    }

    /* renamed from: vg */
    private void m71709vg() {
        if (this.f65679D3) {
            return;
        }
        this.f65679D3 = true;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap map = new HashMap();
        map.put("puid", puid);
        if (this.f65713M1.getPreloadWebView().m4637x()) {
            MobclickAgent.onEventObject(getContext(), "prepareWebViewHit", map);
        } else {
            MobclickAgent.onEventObject(getContext(), "prepareWebViewMiss", map);
        }
    }

    /* renamed from: vh */
    private void m71710vh(String cid, String json, Attachment attachment) {
        if (this.f65695H3 != null) {
            NewNoteDetailHeaderView newNoteDetailHeaderView = this.f65713M1;
            this.f65695H3.m102705q().m102764j(cid, json, attachment, newNoteDetailHeaderView != null ? ((ViewGroup) newNoteDetailHeaderView.getParent()).getTop() : 0);
        }
    }

    /* renamed from: wh */
    private void m71717wh() {
        if (this.f65806j3 != null) {
            NoteHeadInfo noteHeadInfo = this.f65865y2;
            if (noteHeadInfo == null || noteHeadInfo.getHasDelete() != 0) {
                this.f65806j3.m72799a(false);
            } else {
                this.f65806j3.m72799a(true);
            }
            if (this.f65828p1) {
                this.f65806j3.m72800b(false);
            } else {
                this.f65806j3.m72800b(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xg */
    public void m71724xg(final Activity activity) {
        DialogC8106g dialogC8106g = new DialogC8106g(activity);
        dialogC8106g.m31017B("听书需要显示悬浮球，请开启悬浮窗权限");
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31028M("去开启", new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.note.ui.z1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                Activity activity2 = activity;
                activity2.startActivityForResult(C33328b.m135102b(activity2), 65298);
            }
        });
        dialogC8106g.m31021F(R.string.cancel, null);
        dialogC8106g.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yg */
    public void m71730yg() {
        String strM107913D;
        if (this.f65811l == null) {
            return;
        }
        if (this.f65811l.getCreaterId().equals(AccountManager.m97946E().m97969F().getUid())) {
            C6518a.m23605j(this.f65799i, C8207R.string.note_reward_toast).m23623s();
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86757Kb());
        webViewerParams.setTitle(getString(C8207R.string.common_reward));
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("4");
        redPaperParam.setSid(m71445Ie());
        redPaperParam.setName(this.f65811l.getNoteTitle(this.f65799i));
        redPaperParam.setAttachment(C13449m.m51839b(this.f65799i, this.f65811l));
        try {
            strM107913D = C41243d.m166798a().m107913D(redPaperParam);
        } catch (Exception unused) {
            strM107913D = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("category", "9");
        linkedHashMap.put("sid", m71445Ie());
        linkedHashMap.put("inUid", this.f65811l.getCreaterId());
        linkedHashMap.put(Constants.SEND_TYPE_RES, strM107913D);
        webViewerParams.setPostFields(linkedHashMap);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setCanPull(true);
        Intent intent = new Intent(this.f65799i, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f65799i.startActivity(intent);
    }

    /* renamed from: yh */
    private void m71731yh(List<TopicImage> pSelectedImgs) {
        int i11;
        int i12;
        if (pSelectedImgs == null || pSelectedImgs.isEmpty()) {
            return;
        }
        for (int size = pSelectedImgs.size() - 1; size >= 0; size--) {
            TopicImage topicImage = pSelectedImgs.get(size);
            String localPath = topicImage.getLocalPath();
            if (!C26117w.m106865q(localPath)) {
                if (this.f65848u1 != null) {
                    String string = UUID.randomUUID().toString();
                    NoteImage noteImage = new NoteImage();
                    noteImage.setCode(string);
                    noteImage.setLocalPath(localPath);
                    C40302u.m163653k(getContext()).m163676y(noteImage);
                    Uri uriFromFile = Uri.fromFile(new File(localPath));
                    int[] iArrM91549n = C22802x.m91549n(localPath);
                    int iM91545j = C22802x.m91545j(localPath);
                    if (iM91545j == 90 || iM91545j == 270) {
                        i11 = iArrM91549n[1];
                        i12 = iArrM91549n[0];
                    } else {
                        i11 = iArrM91549n[0];
                        i12 = iArrM91549n[1];
                    }
                    int i13 = i12;
                    int i14 = i11;
                    noteImage.setWidth(i14);
                    noteImage.setHeight(i13);
                    noteImage.setPosition(topicImage.getPosition());
                    this.f65848u1.m30447D2((this.f65818m3 == null || topicImage.getPosition() >= this.f65818m3.size()) ? "" : this.f65818m3.get(topicImage.getPosition()).getId(), noteImage.getCode(), uriFromFile.toString(), i14, i13, this.f65811l.isCooperate());
                    if (this.f65811l.isCooperate()) {
                        C40307a.m163719m().mo63322b(noteImage);
                    }
                }
                C6335d.m22919d().mo22909i("HtmlEditor", "已替换的图片：" + topicImage.getPosition() + "，" + localPath);
            }
        }
        try {
            this.f65848u1.m30469J0().observe(getViewLifecycleOwner(), new C18304r2());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: zh */
    private void m71737zh(String cid, int curProgress, int totalProgress, int status, long totalSize) {
        AttDomHelper attDomHelper = this.f65695H3;
        if (attDomHelper != null) {
            attDomHelper.m102705q().m102765k(cid, curProgress, totalProgress, status, totalSize);
        }
    }

    /* renamed from: Af */
    public boolean m71738Af() {
        return this.f65708L;
    }

    /* renamed from: Ah */
    public void m71739Ah(Note mLocalNote) {
        if (C26117w.m106867s(this.f65681E1) && C26117w.m106867s(this.f65788e2) && C26117w.m106867s(this.f65722O2)) {
            return;
        }
        C40496a.m164886b().mo31222a(new C18237d1(mLocalNote)).mo31204a(this, new C18306s0());
    }

    /* renamed from: Be */
    public Intent m71740Be() {
        return this.f65808k1;
    }

    /* renamed from: Ce */
    public final void m71742Ce(String json) {
        if (this.f65695H3 == null) {
            this.f65695H3 = new AttDomHelper(getContext(), this.f65717N1);
        }
        AttDomHelper attDomHelper = this.f65695H3;
        if (attDomHelper != null) {
            attDomHelper.m102710v();
            this.f65695H3.m102704p(json).observe(this, new Observer() { // from class: com.chaoxing.mobile.note.ui.y1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ShowNoteFragmentNew.m71645n9(this.f67369a, (List) obj);
                }
            });
        }
    }

    /* renamed from: Ch */
    public final void m71744Ch(List<CooperateNoteReply> topicReplyList, boolean isClear, String scrollSid2) {
        ArrayList arrayList = new ArrayList();
        Iterator<CooperateNoteReply> it = topicReplyList.iterator();
        while (it.hasNext()) {
            String sid2 = it.next().getSid2();
            if (!C26117w.m106867s(sid2) && !arrayList.contains(sid2)) {
                arrayList.add(sid2);
            }
        }
        C6335d.m22919d().m23008u().mo22905d("updatePartCooperateNoteReply", "----getPartCommentContentByIds---sid2s---" + C41243d.m166798a().m107913D(arrayList));
        C8019u1 c8019u1 = this.f65848u1;
        if (c8019u1 != null) {
            c8019u1.m30523W0(C41243d.m166798a().m107913D(arrayList), new C18298q0(isClear, topicReplyList, scrollSid2));
        }
    }

    /* renamed from: Dg */
    public void m71745Dg(int pos) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C("该笔记有保存的草稿，编辑当前笔记原有草稿会被清除，是否继续编辑草稿？");
        customerDialog.m24869N("编辑草稿", new DialogInterfaceOnClickListenerC18227b1(pos));
        customerDialog.m24864I("编辑当前", new DialogInterfaceOnClickListenerC18232c1(pos));
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteDetailWebView.InterfaceC18792b
    /* renamed from: E0 */
    public void mo71746E0() {
        C8019u1 c8019u1;
        if (this.f65811l == null || (c8019u1 = this.f65848u1) == null) {
            return;
        }
        c8019u1.m30531Y0(new C18322w0());
    }

    /* renamed from: Ee */
    public final CooperateNoteReply m71747Ee(long parent_id) {
        for (CooperateNoteReply cooperateNoteReply : this.f65835r) {
            if (cooperateNoteReply.getId() == parent_id) {
                return cooperateNoteReply;
            }
        }
        return null;
    }

    /* renamed from: Eg */
    public void m71748Eg() {
        if (!C39327a.f143019Y) {
            this.f65741T.setVisibility(8);
            return;
        }
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo == null || noteInfo.getShowReplyPart() != 1) {
            this.f65741T.setVisibility(8);
        } else {
            this.f65741T.setVisibility(this.f65842s3 ? 0 : 8);
        }
    }

    /* renamed from: Ff */
    public final void m71750Ff(String sid2, ArrayList<String> idList) {
        this.f65858w3 = sid2;
        this.f65862x3 = idList;
        try {
            C18593k.m73115l(m71445Ie(), "", this.f65694H2, this.f65836r1, 100, 2, 1, "notepart", 720, this.f65714M2).observe(getViewLifecycleOwner(), new C18294p0(idList, sid2));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Gg */
    public void m71752Gg(int currentPosition) {
        NoteInfo noteInfo;
        this.f65834q3 = currentPosition;
        if (isAdded() && m71815sf() && (noteInfo = this.f65811l) != null) {
            if (noteInfo != null && (noteInfo.getEditStatus() == 3 || this.f65811l.getEditStatus() == 1 || this.f65811l.getEditStatus() == 4)) {
                this.f65844t1.setVisibility(8);
            } else {
                ClassCastScreenManager.m101093h().m101100E(this.f65815m, 1, 1);
                this.f65844t1.setVisibility(0);
            }
        }
    }

    /* renamed from: He */
    public NoteInfo m71753He() {
        return this.f65811l;
    }

    /* renamed from: Hh */
    public final void m71754Hh(NoteInfo note, String data) {
        if (note == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new C18251g0(note, data)).execute();
    }

    /* renamed from: Ih */
    public void m71756Ih() {
        if (this.f65709L1 == null || this.f65811l == null) {
            return;
        }
        m71463Kh();
        if (this.f65698I2 != 1) {
            this.f65709L1.m18557O0();
        } else if (this.f65831q.size() == 0) {
            this.f65734R1.m74636r("");
            this.f65734R1.m136884i(false);
            this.f65709L1.m18563Q0(false);
        } else {
            this.f65734R1.m74636r(getString(C8207R.string.topiclist_code_thatall));
            this.f65709L1.m18563Q0(this.f65734R1.m136883h());
            this.f65823o.postDelayed(new RunnableC18248f2(), 200L);
        }
        m71431Gf();
        if (this.f65688G == C10883e.f36823G && this.f65760X0 != 0 && !this.f65798h3 && this.f65831q.size() > 0 && !this.f65780c0) {
            this.f65780c0 = true;
            int iM71716we = m71716we(this.f65827p);
            if (iM71716we < 0) {
                C6518a.m23606k(this.f65799i, "没有找到该评论").m23623s();
            } else if (this.f65693H1.getAdapter() != null && iM71716we < this.f65709L1.getItemCount()) {
                this.f65823o.postDelayed(new RunnableC18253g2(iM71716we), 500L);
            }
        }
        if (this.f65831q.isEmpty()) {
            this.f65709L1.m70100u2(false);
            if (this.f65811l.getPraise_users() == null || this.f65811l.getPraise_users().isEmpty()) {
                this.f65709L1.m70089j2(8);
            }
        } else {
            if (this.f65831q.size() == 1) {
                this.f65709L1.m70100u2(false);
            } else {
                this.f65709L1.m70100u2(true);
            }
            this.f65709L1.m70093n2(this.f65700J.getOrders());
        }
        this.f65709L1.notifyDataSetChanged();
    }

    /* renamed from: Ke */
    public final void m71757Ke(String data, ValueCallback<String> callback) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", C26117w.m106865q(this.f65819n) ? this.f65815m : this.f65819n);
            jSONObject.put("isPreview", true);
            NoteInfo noteInfo = this.f65811l;
            if (noteInfo != null) {
                jSONObject.put("isCreator", C26117w.m106852d(noteInfo.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()));
            }
            C6335d.m22919d().m23008u().mo22909i(f65635Y3, "---getNoteDetailHandle---jsonObject==" + jSONObject.toString());
            this.f65848u1.m30519V0(data, jSONObject.toString(), callback);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteDetailWebView.InterfaceC18792b
    /* renamed from: M0 */
    public boolean mo71758M0() {
        return this.f65811l != null;
    }

    /* renamed from: Mg */
    public void m71759Mg(C18553q0.c onHeJiControlListener) {
        this.f65846t3 = onHeJiControlListener;
    }

    /* renamed from: Ne */
    public final NotePartReplyContent m71760Ne(String sid2) {
        for (NotePartReplyContent notePartReplyContent : this.f65843t) {
            if (C26117w.m106852d(notePartReplyContent.getId(), sid2)) {
                return notePartReplyContent;
            }
        }
        return null;
    }

    /* renamed from: Ng */
    public void m71761Ng(C17381o onNoteHeJiUiRefreshListener) {
        this.f65850u3 = onNoteHeJiUiRefreshListener;
    }

    /* renamed from: Qd */
    public final void m71764Qd(UploadAttachment uploadAttachment) {
        if (uploadAttachment == null || uploadAttachment.getAttachment() == null || uploadAttachment.getAttachment().getAtt_voice() == null) {
            return;
        }
        String local_Path = uploadAttachment.getAttachment().getAtt_voice().getLocal_Path();
        if (C26117w.m106867s(local_Path)) {
            return;
        }
        File file = new File(local_Path);
        try {
            UriFile.factory().mo22841d().mo22828a(getContext(), file.exists() ? Uri.fromFile(file) : Uri.parse(local_Path)).observe(getViewLifecycleOwner(), new C18220a(uploadAttachment));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Qf */
    public void m71765Qf(String cid) {
        C8019u1 c8019u1 = this.f65848u1;
        if (c8019u1 != null) {
            c8019u1.m30481M0(cid, new C18223a2());
        }
    }

    /* renamed from: Td */
    public final void m71767Td(List<CooperateNoteReply> topicReplyList) {
        if (topicReplyList != null) {
            Iterator<CooperateNoteReply> it = topicReplyList.iterator();
            while (it.hasNext()) {
                this.f65793g1.m64782h(it.next().getAttachment());
            }
        }
    }

    /* renamed from: Tf */
    public void m71769Tf() {
        C17381o c17381o;
        if (this.f65764Y == null || this.f65745U == null || (c17381o = this.f65850u3) == null) {
            return;
        }
        c17381o.mo67679f(m71445Ie(), this.f65764Y.getVisibility() == 0 ? this.f65764Y.getText() : null, this.f65745U.getHint());
    }

    /* renamed from: Tg */
    public void m71770Tg() {
        if (this.f65811l == null) {
            return;
        }
        m71530Ug();
    }

    /* renamed from: Ue */
    public final int m71771Ue() {
        List<Parcelable> list = this.f65839s;
        int i11 = 0;
        if (list != null) {
            for (Parcelable parcelable : list) {
                if ((parcelable instanceof CooperateNoteReply) && ((CooperateNoteReply) parcelable).getParent_id() == -1) {
                    i11++;
                }
            }
        }
        return i11;
    }

    /* renamed from: Vf */
    public final void m71773Vf(CooperateNoteReply parent, int position) {
        String sid2;
        NotePartReplyContent notePartReplyContentM71760Ne;
        this.f65671C = parent;
        this.f65745U.setHint(getString(C8207R.string.topic_review) + " " + parent.getCreater_name());
        m71769Tf();
        if (this.f65696I) {
            m71439Hg(false);
            this.f65720O = null;
        }
        this.f65676D = null;
        String content = "";
        if (parent.getParent_id() != -1) {
            CooperateNoteReply cooperateNoteReplyM71747Ee = m71747Ee(parent.getParent_id());
            sid2 = cooperateNoteReplyM71747Ee != null ? cooperateNoteReplyM71747Ee.getSid2() : "";
        } else {
            sid2 = parent.getSid2();
        }
        if (!C26117w.m106867s(sid2) && (notePartReplyContentM71760Ne = m71760Ne(sid2)) != null) {
            content = notePartReplyContentM71760Ne.getContent();
        }
        m71783cf(0, position, true, content);
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteDetailWebView.InterfaceC18792b
    /* renamed from: W0 */
    public boolean mo71774W0() {
        if (this.f65811l == null) {
            return false;
        }
        return !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f65811l.getCreaterPuid());
    }

    /* renamed from: We */
    public final String m71775We() {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < 8) {
            int iFloor = (int) Math.floor(Math.random() * 36);
            if (iFloor >= 36) {
                iFloor--;
            }
            if (sb2.indexOf(String.valueOf("abcdefghijklmnopqrstuvwxyz0123456789".charAt(iFloor))) == -1) {
                sb2.append("abcdefghijklmnopqrstuvwxyz0123456789".charAt(iFloor));
            } else {
                i11--;
            }
            i11++;
        }
        return sb2.toString();
    }

    /* renamed from: Wg */
    public final void m71776Wg() {
        if (this.f65849u2.getVisibility() == 0) {
            return;
        }
        ViewOnClickListenerC18545o0 viewOnClickListenerC18545o0 = new ViewOnClickListenerC18545o0(getContext());
        this.f65762X2 = viewOnClickListenerC18545o0;
        NoteInfo noteInfo = this.f65811l;
        viewOnClickListenerC18545o0.m72807b(noteInfo == null ? "" : noteInfo.getCreaterPuid());
        this.f65762X2.m72809d(this.f65757W2);
        this.f65762X2.m72808c(new C18273k2());
        this.f65762X2.showAtLocation(getView(), 80, 0, 0);
        C6778g.m24682d().m24684b(this.f65762X2);
    }

    /* renamed from: Xd */
    public final int m71777Xd(int position) {
        int i11 = position - 1;
        if (i11 <= 0) {
            return 0;
        }
        return (i11 / 100) * 100;
    }

    /* renamed from: Yf */
    public final void m71778Yf(Attachment attachment, int upload, int total) {
        C8019u1 c8019u1 = this.f65848u1;
        if (c8019u1 != null) {
            c8019u1.m30484M3(C41243d.m166798a().m107913D(attachment), upload, total, 1);
        }
        m71737zh(attachment.getCid(), upload, total, 1, total);
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[LOOP:3: B:89:0x01c0->B:160:?, LOOP_END, SYNTHETIC] */
    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: Z8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo56371Z8(Bundle bundle) {
        TopicReply next;
        CooperateNoteReply cooperateNoteReply;
        CooperateNoteReply next2;
        if (this.f65809k2 != null) {
            getChildFragmentManager().beginTransaction().remove(this.f65809k2).commitAllowingStateLoss();
        }
        this.f65825o2.setVisibility(8);
        m71818tg();
        this.f65809k2 = null;
        this.f65805j2.setVisibility(8);
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(this.f65799i.getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(this.f65799i.getWindow(), -1, true);
        }
        m71748Eg();
        C17381o c17381o = this.f65850u3;
        if (c17381o != null) {
            c17381o.mo67674a(this.f65811l, 0);
        }
        if (!C26117w.m106867s(this.f65691G3)) {
            if (bundle != null) {
                boolean z11 = bundle.getBoolean("isPartComment");
                CooperateNoteReply cooperateNoteReply2 = (CooperateNoteReply) bundle.getParcelable("cooperateReply");
                if (!z11 || cooperateNoteReply2 == null) {
                    this.f65848u1.m30538a0(this.f65691G3);
                } else {
                    this.f65848u1.m30510T(this.f65691G3, cooperateNoteReply2.getUuid());
                }
            } else {
                this.f65848u1.m30538a0(this.f65691G3);
            }
            this.f65691G3 = "";
            this.f65720O = null;
            this.f65671C = null;
            return;
        }
        if (this.f65849u2.getVisibility() == 0) {
            if (bundle != null && bundle.getBoolean("isPartComment") && (cooperateNoteReply = (CooperateNoteReply) bundle.getParcelable("cooperateReply")) != null) {
                Iterator<CooperateNoteReply> it = this.f65835r.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    CooperateNoteReply next3 = it.next();
                    if (cooperateNoteReply.getParent_id() != -1) {
                        if (this.f65720O != null) {
                            if (cooperateNoteReply.getParent_id() == next3.getId()) {
                                List<CooperateNoteReply> second_data = next3.getSecond_data();
                                if (second_data != null) {
                                    Iterator<CooperateNoteReply> it2 = second_data.iterator();
                                    while (it2.hasNext() && !C26117w.m106852d(it2.next().getUuid(), cooperateNoteReply.getUuid())) {
                                    }
                                }
                            }
                        } else {
                            if (this.f65671C == null) {
                                this.f65835r.add(cooperateNoteReply);
                                break;
                            }
                            List<CooperateNoteReply> second_data2 = next3.getSecond_data();
                            if (next3.getId() == this.f65671C.getId() || second_data2 == null) {
                                next2 = next3;
                                if (next2.getId() != this.f65671C.getId()) {
                                    List<CooperateNoteReply> second_data3 = next3.getSecond_data();
                                    if (second_data3 == null) {
                                        second_data3 = new ArrayList<>();
                                    }
                                    second_data3.add(cooperateNoteReply);
                                    next3.setSecond_data(second_data3);
                                }
                            } else {
                                Iterator<CooperateNoteReply> it3 = second_data2.iterator();
                                while (it3.hasNext()) {
                                    next2 = it3.next();
                                    if (next2.getId() == this.f65671C.getId()) {
                                        break;
                                    }
                                }
                                next2 = next3;
                                if (next2.getId() != this.f65671C.getId()) {
                                }
                            }
                        }
                    }
                }
                m71744Ch(this.f65835r, true, "");
            }
            this.f65720O = null;
            this.f65671C = null;
            return;
        }
        if (bundle == null) {
            if (C26117w.m106867s(this.f65722O2)) {
                this.f65745U.setHint(getString(C8207R.string.reply_note_hint));
            } else {
                this.f65745U.setHint(getString(C8207R.string.pcenter_letter_reply));
            }
            this.f65716N = null;
            this.f65667B = null;
        } else {
            if (this.f65811l == null) {
                return;
            }
            TopicReply topicReply = (TopicReply) bundle.getParcelable("reply");
            if (topicReply == null) {
                this.f65667B = null;
                return;
            }
            m71564Zg();
            TopicReply topicReply2 = this.f65716N;
            if (topicReply2 == null) {
                TopicReply topicReply3 = this.f65667B;
                if (topicReply3 != null) {
                    if (topicReply3.getParent_id() < 0) {
                        this.f65667B.setExpend(true);
                    }
                    Iterator<TopicReply> it4 = this.f65831q.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        TopicReply next4 = it4.next();
                        List<TopicReply> second_data4 = next4.getSecond_data();
                        if (next4.getId() == this.f65667B.getId() || second_data4 == null) {
                            next = next4;
                            if (next.getId() != this.f65667B.getId()) {
                                if (!next.equals(next4)) {
                                    TopicReply topicReply4 = new TopicReply();
                                    topicReply4.setReplyToUid(this.f65667B.getCreater_id());
                                    topicReply4.setReplyToPuid(this.f65667B.getCreaterPuid());
                                    topicReply4.setReplyToName(this.f65667B.getCreater_name());
                                    topicReply.setReplyTo(topicReply4);
                                }
                                if (next4.getSecond_data() == null) {
                                    next4.setSecond_data(new ArrayList());
                                }
                                next4.getSecond_data().add(topicReply);
                            }
                        } else {
                            Iterator<TopicReply> it5 = second_data4.iterator();
                            while (it5.hasNext()) {
                                next = it5.next();
                                if (next.getId() == this.f65667B.getId()) {
                                    next4.setExpend(true);
                                    break;
                                }
                            }
                            next = next4;
                            if (next.getId() != this.f65667B.getId()) {
                            }
                        }
                    }
                } else {
                    topicReply.setExpend(true);
                    topicReply.setParent_id(-1L);
                    if (this.f65700J.getOrders() == 2) {
                        this.f65831q.add(topicReply);
                    } else {
                        this.f65831q.add(0, topicReply);
                    }
                }
                if (this.f65667B == null) {
                    this.f65867z++;
                    NoteInfo noteInfo = this.f65811l;
                    noteInfo.setReply_count(noteInfo.getReply_count() + 1);
                    this.f65811l.addS_replycount(1);
                }
                m71644mh();
                m71660og(false);
                this.f65667B = null;
                if (C26117w.m106867s(this.f65722O2)) {
                    this.f65745U.setHint(getString(C8207R.string.reply_note_hint));
                } else {
                    this.f65745U.setHint(getString(C8207R.string.pcenter_letter_reply));
                }
                NoteDetailAdapter noteDetailAdapter = this.f65709L1;
                if (noteDetailAdapter != null) {
                    noteDetailAdapter.notifyDataSetChanged();
                }
            } else {
                topicReply2.setContent(topicReply.getContent());
                this.f65716N.setImg_data(topicReply.getImg_data());
                this.f65716N.setUpdateText(topicReply.getUpdateText());
                this.f65716N.setAtTo(topicReply.getAtTo());
                if (topicReply.getAttachment() != null && topicReply.getAttachment().size() > 0) {
                    this.f65716N.setAttachment(topicReply.getAttachment());
                }
                NoteDetailAdapter noteDetailAdapter2 = this.f65709L1;
                if (noteDetailAdapter2 != null) {
                    noteDetailAdapter2.notifyDataSetChanged();
                }
                if (C26117w.m106867s(this.f65722O2)) {
                    this.f65745U.setHint(getString(C8207R.string.reply_note_hint));
                } else {
                    this.f65745U.setHint(getString(C8207R.string.pcenter_letter_reply));
                }
                this.f65716N = null;
                this.f65667B = null;
            }
            m71431Gf();
            EventBus.getDefault().post(new C32626x(this.f65811l, true));
        }
        m71769Tf();
        m71825xh();
        m71403Cf();
    }

    /* renamed from: Zd */
    public void m71779Zd(C8123e swipeBackPage) {
        if (this.f65684F == C10883e.f36860i0 && !this.f65719N3 && this.f65715M3) {
            swipeBackPage.m31117b();
            m71633kh();
        }
    }

    /* renamed from: ah */
    public final void m71780ah() {
        Intent intent = new Intent(getContext(), (Class<?>) CooperaterMemberActivity.class);
        intent.putExtra("noteCid", m71445Ie());
        NoteInfo noteInfo = this.f65811l;
        intent.putExtra("createrPuid", noteInfo == null ? "" : noteInfo.getCreaterPuid());
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteDetailWebView.InterfaceC18792b
    /* renamed from: b2 */
    public void mo71781b2(String type) {
        if (this.f65848u1 != null) {
            String strM71775We = m71775We();
            this.f65691G3 = strM71775We;
            this.f65848u1.m30514U(strM71775We, type, new C18326x0());
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b3 */
    public void mo29562b3() {
        NewNoteDetailWebView newNoteDetailWebView;
        C8019u1 c8019u1 = this.f65848u1;
        if (c8019u1 != null) {
            c8019u1.m30489O0(new C18249f3());
            if (this.f65848u1 == null || (newNoteDetailWebView = this.f65717N1) == null || newNoteDetailWebView.getScale() == 0.0f) {
                return;
            }
            this.f65848u1.m30462H1(0, (int) (this.f65693H1.getMeasuredHeight() / this.f65717N1.getScale()));
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b9 */
    public LiveStatus mo29564b9(Attachment attachment) {
        return this.f65856w1.m29273h(attachment.getCid());
    }

    /* renamed from: bf */
    public void m71782bf(int inputType, int position, boolean isPartComment) {
        m71787df(inputType, position, isPartComment, "", "", "");
    }

    /* renamed from: cf */
    public void m71783cf(int inputType, int position, boolean isPartComment, String notePartContent) {
        m71787df(inputType, position, isPartComment, "", "", notePartContent);
    }

    /* renamed from: ch */
    public void m71785ch(int pos, Note note) {
        if (this.f65811l.isCooperate()) {
            m71807pe(pos, this.f65811l, true);
            return;
        }
        try {
            m71569ae(note).observe(getViewLifecycleOwner(), new C18222a1(pos));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: df */
    public void m71787df(int inputType, int position, boolean isPartComment, String sid2, String posInfo, String notePartContent) {
        if (C39327a.f143019Y) {
            NoteInfo noteInfo = this.f65811l;
            if (noteInfo == null || noteInfo.getShowReplyPart() == 1) {
                Bundle bundle = new Bundle();
                if (isPartComment) {
                    bundle.putParcelable("parentCooperateReply", this.f65671C);
                    bundle.putParcelable("editCooperateReply", this.f65720O);
                    bundle.putString("posInfo", posInfo);
                    bundle.putBoolean("isPartComment", true);
                    bundle.putString("sid2", sid2);
                    bundle.putString("notePartContent", notePartContent);
                } else {
                    bundle.putParcelable("parentReply", this.f65667B);
                    bundle.putParcelable("editReply", this.f65716N);
                    bundle.putBoolean("isPartComment", false);
                }
                bundle.putString("noteCid", m71445Ie());
                bundle.putBoolean("isCooperate", true);
                bundle.putInt("resultImageWidth", 720);
                bundle.putInt(RemoteMessageConst.INPUT_TYPE, inputType);
                bundle.putInt("canChooseOriginalImg", 1);
                if (this.f65809k2 == null) {
                    this.f65809k2 = NoteReplyEditorFragment.m70964gb(bundle);
                }
                this.f65805j2.setVisibility(this.f65842s3 ? 0 : 8);
                if (C8104e.m30969l().m30986t()) {
                    C8163b.m31316i(this.f65799i.getWindow(), C8104e.m30969l().m30982p(), -1, true);
                } else {
                    C8163b.m31317j(this.f65799i.getWindow(), Integer.MIN_VALUE, true);
                }
                m71763Pf();
                this.f65809k2.mo56344Ra(this);
                this.f65825o2.setVisibility(0);
                getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_reply, this.f65809k2, this.f65743T2).commitAllowingStateLoss();
                this.f65741T.setVisibility(8);
                C17381o c17381o = this.f65850u3;
                if (c17381o != null) {
                    c17381o.mo67674a(this.f65811l, 8);
                }
                if (isPartComment) {
                    if (position >= 0) {
                        this.f65823o.postDelayed(new RunnableC18288n2(position), 300L);
                    }
                } else if (position >= 0) {
                    this.f65823o.postDelayed(new RunnableC18292o2(position), 300L);
                }
            }
        }
    }

    /* renamed from: dh */
    public void m71789dh() {
        new CustomerDialog(getActivity()).m24858C(getString(C8207R.string.notebook_without_recyclebin_delete_notice)).m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_delete, new DialogInterfaceOnClickListenerC18325x()).show();
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: e0 */
    public void mo29573e0(UploadAttachment attachment) {
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo == null || noteInfo.getEditorData() == null || !C26117w.m106852d(attachment.getId(), this.f65811l.getEditorData().getId())) {
            return;
        }
        String cid = attachment.getAttachment().getCid();
        long fileLength = attachment.getAttachment().getAtt_video() != null ? attachment.getAttachment().getAtt_video().getFileLength() : attachment.getAttachment().getAtt_voice() != null ? attachment.getAttachment().getAtt_voice().getFileLength() : 0L;
        C8019u1 c8019u1 = this.f65848u1;
        if (c8019u1 != null) {
            c8019u1.m30484M3(C41243d.m166798a().m107913D(attachment.getAttachment()), 0, fileLength, 0);
        }
        m71737zh(cid, 0, 1, 0, fileLength);
    }

    @Override // com.chaoxing.libhtmleditor.manager.C7694k.a
    /* renamed from: e8 */
    public void mo29277e8(String id2, LiveStatus lStatus) {
        String strM107913D;
        if (this.f65848u1 != null) {
            try {
                strM107913D = C41243d.m166798a().m107913D(lStatus);
            } catch (Exception unused) {
                strM107913D = "";
            }
            if (C26117w.m106867s(strM107913D)) {
                return;
            }
            this.f65848u1.m30480L3(id2, strM107913D);
        }
    }

    /* renamed from: ee */
    public void m71790ee() {
        NoteReplyEditorFragment noteReplyEditorFragment = this.f65809k2;
        if (noteReplyEditorFragment == null || !noteReplyEditorFragment.isAdded()) {
            return;
        }
        this.f65809k2.onBackPressed();
    }

    /* renamed from: ff */
    public void m71793ff() {
        if (this.f65811l == null) {
            return;
        }
        Intent intent = new Intent(this.f65799i, (Class<?>) NoteBookSelectorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isSave", true);
        Attachment attachmentM51839b = C13449m.m51839b(this.f65799i, this.f65811l);
        if (attachmentM51839b == null) {
            return;
        }
        bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r((LifecycleOwner) this.f65799i, NoteInfo.class).m31239k((NoteInfo) C22765e0.m91329a(this.f65811l)).m31238j(true).m31237g());
        bundle.putParcelable("attachment", attachmentM51839b);
        bundle.putInt(C10883e.f36843a, C10883e.f36851e);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65289);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* renamed from: fh */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m71794fh(int pos, NoteImage noteImage) {
        if (this.f65811l == null) {
            return;
        }
        ContentItems contentItems = new ContentItems(this.f65799i);
        contentItems.setContentText(this.f65811l);
        ArrayList<NoteImage> noteImages = contentItems.getNoteImages();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (int i12 = 0; i12 < noteImages.size(); i12++) {
            NoteImage noteImage2 = noteImages.get(i12);
            noteImage2.setPosition(i12);
            String localPath = noteImage.getLocalPath();
            String localPath2 = noteImage2.getLocalPath();
            if (TextUtils.isEmpty(localPath)) {
                String imgUrl = noteImage.getImgUrl();
                String imgUrl2 = noteImage2.getImgUrl();
                if (!TextUtils.isEmpty(imgUrl) && !TextUtils.isEmpty(imgUrl2) && imgUrl.equals(imgUrl2)) {
                }
            } else if (!TextUtils.isEmpty(localPath2) && localPath.equals(localPath2)) {
                i11 = i12;
            }
            TopicImage topicImage = new TopicImage();
            topicImage.setImgUrl(noteImage2.getImgUrl());
            File file = !TextUtils.isEmpty(localPath2) ? new File(localPath2) : null;
            if (file == null || !file.exists()) {
                topicImage.setLocalPath(null);
            } else {
                topicImage.setLocalPath(localPath2);
            }
            topicImage.setUploadOriginal(noteImage2.isUploadOriginal());
            topicImage.setCode(noteImage2.getCode());
            topicImage.setPosition(i12);
            arrayList.add(topicImage);
        }
        if (pos < 0) {
            pos = i11;
        }
        m71454Jg(arrayList);
        TopicImageViewerActivity.m60135G5(getContext(), arrayList, pos, true);
    }

    /* renamed from: jf */
    public final void m71797jf(boolean isLocal, boolean isUpdateContent, boolean isPreload, String data) {
        NewNoteDetailHeaderView newNoteDetailHeaderView = this.f65713M1;
        if (newNoteDetailHeaderView == null || newNoteDetailHeaderView.getPreloadWebView() == null || this.f65713M1.getPreloadWebView().m4633s() == null) {
            return;
        }
        this.f65852v1 = true;
        this.f65828p1 = isLocal;
        if (this.f65848u1 == null) {
            C6335d.m22919d().mo22909i("console", "-------handleConvertData--------setWebViewClient");
            m71513Rg(isLocal);
            this.f65848u1 = new C8019u1(this.f65717N1, m22178i9());
            ((C8025w1) this.f65713M1.getPreloadWebView().m4630o()).m30645c(this.f65848u1);
            this.f65751V1.m72780l(this.f65693H1);
            this.f65751V1.m72781m(this.f65717N1);
            this.f65751V1.m72779k(this.f65848u1);
            this.f65848u1.m30557e3(this);
            this.f65848u1.m30525W2(this.f65664A1);
            this.f65848u1.m30541a3(this.f65868z1);
            this.f65848u1.m30625v3(this.f65668B1);
        }
        if (isPreload) {
            C16351k.m63142c("openNote", "笔记正文处理完成");
            m71830zg("----------handleConvertData---------笔记正文处理完成---");
        }
        m71709vg();
        if (this.f65713M1.getPreloadWebView().m4637x()) {
            m71830zg("----------handleConvertData---------直接加载正文---");
            C6335d.m22919d().mo22909i("console", "-------handleConvertData--------data==" + data);
            m71813rf(isLocal, isUpdateContent, isPreload, data);
            return;
        }
        if (this.f65713M1.getPreloadWebView().m4636w()) {
            m71830zg("----------handleConvertData---------正在加载html模板等待回调---");
            return;
        }
        C16351k.m63141b("openNote", "开始加载html模板");
        m71830zg("----------handleConvertData---------开始加载html模板---");
        C6335d.m22919d().mo22909i("console", "-------handleConvertData--------loadTemplate()");
        this.f65713M1.getPreloadWebView().m4638y();
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteDetailWebView.InterfaceC18792b
    /* renamed from: k1 */
    public void mo71798k1() {
        if (this.f65811l == null) {
            return;
        }
        m71822wg("note", "", m71445Ie());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: k6 */
    public void mo29600k6(String html, int y11, String src, int position) {
        mo29498L4(html, y11, src, position, "");
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: l0 */
    public void mo29602l0(UploadAttachment attachment, int upload, int total) {
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo == null || noteInfo.getEditorData() == null || !C26117w.m106852d(attachment.getId(), this.f65811l.getEditorData().getId())) {
            return;
        }
        m71778Yf(attachment.getAttachment(), upload, total);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: l7 */
    public void mo56373l7(int visible) {
        this.f65813l2.setVisibility(visible);
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: l9 */
    public void mo29604l9() {
        if (C26119y.m106919e0(this.f65799i)) {
            return;
        }
        this.f65823o.postDelayed(new RunnableC18280m(), 150L);
    }

    /* renamed from: lg */
    public void m71802lg() {
        NoteInfo noteInfo;
        List<TopicReply> list;
        if (this.f65680E || (noteInfo = this.f65811l) == null) {
            return;
        }
        String strM86827Pa = noteInfo.getIsPraise() == 0 ? C21883s.m86827Pa(getActivity(), this.f65815m) : C21883s.m86830Q(getActivity(), this.f65815m);
        int i11 = 0;
        if (this.f65811l.getIsPraise() == 0) {
            this.f65811l.setIsPraise(1);
            NoteInfo noteInfo2 = this.f65811l;
            noteInfo2.setPraise_count(noteInfo2.getPraise_count() + 1);
            this.f65811l.addS_praisecount(1);
            PraiseUser praiseUser = new PraiseUser();
            praiseUser.setUid(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
            praiseUser.setUname(AccountManager.m97946E().m97969F().getName());
            List<PraiseUser> praise_users = this.f65811l.getPraise_users();
            if (praise_users == null) {
                praise_users = new ArrayList<>();
                this.f65811l.setPraise_users(praise_users);
            }
            praise_users.add(0, praiseUser);
        } else {
            this.f65811l.setIsPraise(0);
            if (this.f65811l.getPraise_count() > 0) {
                NoteInfo noteInfo3 = this.f65811l;
                noteInfo3.setPraise_count(noteInfo3.getPraise_count() - 1);
                this.f65811l.delS_praisecount(1);
                List<PraiseUser> praise_users2 = this.f65811l.getPraise_users();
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
        }
        m71432Gh(this.f65811l);
        if ((this.f65811l.getPraise_users() == null || this.f65811l.getPraise_users().isEmpty()) && ((list = this.f65831q) == null || list.isEmpty())) {
            this.f65709L1.m70089j2(8);
        }
        if (this.f65811l.getIsPraise() == 0) {
            this.f65749V.setCompoundDrawablesWithIntrinsicBounds(this.f65799i.getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f65749V.setCompoundDrawablesWithIntrinsicBounds(this.f65799i.getResources().getDrawable(C8207R.drawable.bar_praised), (Drawable) null, (Drawable) null, (Drawable) null);
            m71564Zg();
        }
        C17381o c17381o = this.f65850u3;
        if (c17381o != null) {
            c17381o.mo67677d(this.f65811l);
        }
        NoteDetailAdapter noteDetailAdapter = this.f65709L1;
        if (noteDetailAdapter != null) {
            noteDetailAdapter.m70086g2(this.f65811l);
            this.f65709L1.notifyDataSetChanged();
        }
        C14168f0 c14168f0 = new C14168f0(getActivity());
        this.f65680E = true;
        C17355j.m67430a().m67436g(this.f65680E, NotifyFrom.TOPICBODY, this.f65811l);
        c14168f0.m54600d(this, strM86827Pa, new C18314u0());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.InterfaceC5637m
    /* renamed from: m0 */
    public void mo18647m0() {
        if (this.f65766Y1 || !C33960f.m137136l(this.f65799i)) {
            return;
        }
        m71453Jf();
    }

    /* renamed from: me */
    public void m71803me(TopicReply reply, CooperateNoteReply cooperateNoteReply) {
        try {
            this.f65803j.destroyLoader(6);
            this.f65847u.setVisibility(0);
            String strM86943Y0 = cooperateNoteReply != null ? C21883s.m86943Y0(cooperateNoteReply.getUuid(), m71445Ie(), "coopnote") : C21883s.m86943Y0(reply.getUuid(), m71445Ie(), "coopnote");
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86943Y0);
            this.f65803j.initLoader(6, bundle, new C18269j3(reply, cooperateNoteReply));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: n1 */
    public void mo29611n1(UploadAttachment attachment) {
        C8019u1 c8019u1;
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo == null || noteInfo.getEditorData() == null || !C26117w.m106852d(attachment.getId(), this.f65811l.getEditorData().getId())) {
            return;
        }
        long fileLength = attachment.getAttachment().getAtt_video() != null ? attachment.getAttachment().getAtt_video().getFileLength() : attachment.getAttachment().getAtt_voice() != null ? attachment.getAttachment().getAtt_voice().getFileLength() : 0L;
        if (fileLength == 0) {
            fileLength = 1;
        }
        int i11 = (int) fileLength;
        mo29602l0(attachment, i11, i11);
        Attachment attachment2 = attachment.getAttachment();
        if (attachment2 != null) {
            String strM107913D = null;
            if (attachment2.getAttachmentType() == 26) {
                if (attachment2.getAtt_voice() != null) {
                    attachment2.getAtt_voice().setLocal_Path(null);
                }
            } else if (attachment2.getAttachmentType() == 29 && attachment2.getAtt_video() != null) {
                attachment2.getAtt_video().setFile_path(null);
            }
            try {
                strM107913D = C41243d.m166798a().m107913D(attachment2);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (C26117w.m106867s(strM107913D) || (c8019u1 = this.f65848u1) == null) {
                return;
            }
            c8019u1.m30443C2(strM107913D, attachment.getAttachment().getCid());
            if (attachment.getAttachment().getAttachmentType() == 29) {
                this.f65848u1.m30455F2(strM107913D, attachment.getAttachment().getCid());
            }
            m71710vh(attachment.getAttachment().getCid(), strM107913D, attachment.getAttachment());
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: n2 */
    public void mo29612n2(int y11) {
        this.f65823o.post(new RunnableC18239d3(y11));
    }

    /* renamed from: of */
    public final void m71805of() {
        NoteDetailPartCommentAdapter noteDetailPartCommentAdapter = new NoteDetailPartCommentAdapter(this.f65799i);
        this.f65775a3 = noteDetailPartCommentAdapter;
        noteDetailPartCommentAdapter.m70102n(this.f65839s);
        this.f65775a3.setHasStableIds(true);
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo != null) {
            this.f65775a3.m70107s(noteInfo.getUserAuth());
        }
        this.f65775a3.m70105q(new C18309t());
        this.f65697I1.setAdapter(this.f65775a3);
        this.f65730Q1.mo121848U(new C18313u());
    }

    /* renamed from: oh */
    public void m71806oh(String url) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + url));
        intent.addFlags(268435456);
        this.f65799i.startActivity(intent);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onNoteDel(C32625w event) {
        Note noteM132613a;
        if (C26119y.m106919e0(this.f65799i) || (noteM132613a = event.m132613a()) == null || noteM132613a.getEditStatus() == 5) {
            return;
        }
        if (this.f65799i instanceof ShowNoteActivity) {
            if (this.f65811l == null || !C26117w.m106852d(m71445Ie(), noteM132613a.getCid()) || isResumed()) {
                return;
            }
            m71624je(getString(C8207R.string.note_has_been_delete));
            return;
        }
        ArrayList<NoteInfo> arrayList = this.f65830p3;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f65830p3.size(); i11++) {
            NoteInfo noteInfo = this.f65830p3.get(i11);
            if (noteInfo != null && C26117w.m106852d(noteInfo.getCid(), noteM132613a.getCid())) {
                this.f65830p3.remove(i11);
            }
        }
    }

    /* renamed from: pe */
    public final void m71807pe(int pos, NoteInfo note, boolean isEditDraft) {
        Intent intent = new Intent(this.f65799i, (Class<?>) CreateNoteActivity.class);
        if (this.f65853v2) {
            intent = new Intent(this.f65799i, (Class<?>) CreateVideoNoteActivity.class);
        }
        intent.putExtra("editMode", true);
        intent.putExtra("editPos", pos);
        intent.putExtra("isEditDraft", isEditDraft);
        boolean zIsCooperateNote = note.isCooperateNote();
        if (zIsCooperateNote) {
            if (!note.isCooperate()) {
                intent.putExtra("noteId", m71445Ie());
            } else if (note.isCooperate() && !C33960f.m137136l(this.f65799i) && !C26117w.m106852d(note.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                Activity activity = this.f65799i;
                C6518a.m23606k(activity, activity.getString(C8207R.string.note_cooperate_edit_no_net_tip)).m23623s();
                return;
            } else {
                intent.putExtra(NewCommonHtmlEditorFragment.f25582e2, note.isCooperate());
                note.setResultData(this.f65752V2);
                intent.putExtra("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k((Note) C22765e0.m91329a(note)).m31238j(true).m31237g());
            }
        } else if (note.getCategory() == 1) {
            intent.putExtra("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k((Note) C22765e0.m91329a(note)).m31238j(true).m31237g());
        } else {
            intent.putExtra("noteId", m71445Ie());
        }
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, zIsCooperateNote);
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo != null && !C26117w.m106852d(noteInfo.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            intent.putExtra("canChangeFolder", false);
            intent.putExtra("editorName", this.f65811l.getNotebookName());
        }
        NoteInfo noteInfo2 = this.f65811l;
        if (noteInfo2 != null) {
            intent.putExtra("createrPuid", noteInfo2.getCreaterPuid());
        }
        if (this.f65811l.getParent() != null) {
            intent.putExtra(CommonHtmlEditorFragment.f25159z3, this.f65811l.getParent());
            NoteBook noteBook = new NoteBook();
            noteBook.setCid(this.f65811l.getNotebookCid());
            noteBook.setName(this.f65811l.getNotebookName());
            intent.putExtra(CommonHtmlEditorFragment.f25067A3, noteBook);
            intent.putExtra("hejiSort", this.f65811l.getSort());
        }
        intent.putExtra("videoAttachment", this.f65857w2);
        intent.putExtra("focusPosition", this.f65746U1);
        intent.putExtra("useNewEditor", true);
        intent.putExtra("showNoteDetail", this.f65812l1);
        int i11 = this.f65684F;
        if (i11 == C10883e.f36814A) {
            intent.putExtra(C10883e.f36843a, i11);
        }
        int i12 = this.f65684F;
        if (i12 == C10883e.f36846b0) {
            intent.putExtra(C10883e.f36843a, i12);
            intent.putExtra("proIdStr", this.f65866y3);
            intent.putExtra("noteSyncUrl", this.f65761X1);
        }
        intent.putExtra("loadType", this.f65756W1);
        startActivityForResult(intent, 65284);
    }

    /* renamed from: pf */
    public final void m71808pf(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f65799i, 1, false));
        recyclerView.setFocusableInTouchMode(false);
        recyclerView.setFocusable(false);
        recyclerView.setHasFixedSize(true);
        recyclerView.getItemAnimator().setAddDuration(0L);
        recyclerView.getItemAnimator().setChangeDuration(0L);
        recyclerView.getItemAnimator().setMoveDuration(0L);
        recyclerView.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
    }

    /* renamed from: rf */
    public final void m71813rf(boolean isLocal, boolean updateContent, boolean isPreload, String data) {
        m71830zg("----------insertNoteContent---------isLocal---" + isLocal + "-----updateContent-----" + updateContent + "------isPreload=====" + isPreload);
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("-------insertNoteContent--------data==");
        sb2.append(data);
        abstractC6346oM22919d.mo22909i("console", sb2.toString());
        if (isPreload) {
            m71830zg("----------insertNoteContent---------开始插入笔记正文");
            C16351k.m63141b("openNote", "开始插入笔记正文");
        }
        if (this.f65848u1 != null) {
            if (!this.f65802i3) {
                this.f65802i3 = true;
                C6335d.m22919d().mo22909i("console", "-------initYedtior--------1112333333");
                PreloadData preloadData = this.f65771Z2;
                this.f65848u1.m30587m1(C26117w.m106867s(this.f65767Y2) ? "{}" : this.f65767Y2, m71445Ie(), (preloadData == null || preloadData.getNoteInfo() == null) ? false : C26117w.m106852d(this.f65771Z2.getNoteInfo().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()));
                this.f65713M1.getPreloadWebView().m4624I(true);
            }
            m71757Ke(data, new C18272k1(updateContent, isLocal, isPreload));
        }
    }

    /* renamed from: rg */
    public final void m71814rg(List<AttDomView> attDomViewList) {
        List<AttDomView> listM102758d = this.f65695H3.m102705q().m102758d();
        if (listM102758d == null || listM102758d.isEmpty()) {
            return;
        }
        if (attDomViewList == null || attDomViewList.isEmpty()) {
            this.f65717N1.removeAllViews();
            this.f65695H3.m102705q().m102755a();
            return;
        }
        for (int size = listM102758d.size() - 1; size >= 0; size--) {
            AttDomView attDomView = listM102758d.get(size);
            Iterator<AttDomView> it = attDomViewList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.f65717N1.removeView(attDomView);
                    this.f65695H3.m102705q().m102761g(attDomView);
                    break;
                } else {
                    AttDomView next = it.next();
                    if (next.getAttachmentDom() == null || attDomView.getAttachmentDom() == null || C26117w.m106867s(next.getAttachmentDom().getCId()) || !next.getAttachmentDom().getCId().equalsIgnoreCase(attDomView.getAttachmentDom().getCId())) {
                    }
                }
            }
        }
    }

    /* renamed from: sf */
    public boolean m71815sf() {
        Activity activity = this.f65799i;
        if (activity == null) {
            return false;
        }
        if (!(activity instanceof ShowNoteHeJiActivity)) {
            return true;
        }
        if (this.f65830p3 != null) {
            int i11 = 0;
            while (i11 < this.f65830p3.size()) {
                if (C26117w.m106852d(this.f65830p3.get(i11).getCid(), m71445Ie())) {
                    return this.f65834q3 == i11;
                }
                i11++;
            }
        }
        return false;
    }

    /* renamed from: sg */
    public void m71816sg() {
        NoteVoicePlayView noteVoicePlayView = this.f65783c3;
        if (noteVoicePlayView != null) {
            WindowManager.LayoutParams layoutParams = this.f65789e3;
            if (layoutParams != null) {
                this.f65792f3 = layoutParams.x;
                this.f65795g3 = layoutParams.y;
            } else {
                this.f65792f3 = -1;
                this.f65795g3 = -1;
            }
            try {
                this.f65786d3.removeViewImmediate(noteVoicePlayView);
            } catch (Exception unused) {
            } finally {
                this.f65783c3 = null;
            }
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: t1 */
    public void mo29639t1(UploadAttachment attachment) {
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo == null || noteInfo.getEditorData() == null || !C26117w.m106852d(attachment.getId(), this.f65811l.getEditorData().getId())) {
            return;
        }
        String cid = attachment.getAttachment().getCid();
        long fileLength = attachment.getAttachment().getAtt_video() != null ? attachment.getAttachment().getAtt_video().getFileLength() : attachment.getAttachment().getAtt_voice() != null ? attachment.getAttachment().getAtt_voice().getFileLength() : 0L;
        C8019u1 c8019u1 = this.f65848u1;
        if (c8019u1 != null) {
            c8019u1.m30484M3(C41243d.m166798a().m107913D(attachment.getAttachment()), 0, fileLength, 2);
        }
        m71737zh(cid, 0, 1, 2, fileLength);
    }

    /* renamed from: tf */
    public boolean m71817tf() {
        return this.f65692H;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: u3 */
    public void mo29645u3(String url) {
        C22799v0.m91519a(this.f65799i, url);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: u6 */
    public void mo29646u6() {
        if (this.f65766Y1) {
            m71453Jf();
        }
        if (this.f65798h3) {
            m71750Ff("", null);
        }
    }

    /* renamed from: uf */
    public final boolean m71819uf(String sid2) {
        for (Parcelable parcelable : this.f65839s) {
            if ((parcelable instanceof NotePartReplyContent) && C26117w.m106852d(((NotePartReplyContent) parcelable).getId(), sid2)) {
                return true;
            }
        }
        return false;
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: v1 */
    public void mo29650v1(UploadAttachment attachment) {
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo == null || noteInfo.getEditorData() == null || !C26117w.m106852d(attachment.getId(), this.f65811l.getEditorData().getId())) {
            return;
        }
        long fileLength = attachment.getAttachment().getAtt_video() != null ? attachment.getAttachment().getAtt_video().getFileLength() : attachment.getAttachment().getAtt_voice() != null ? attachment.getAttachment().getAtt_voice().getFileLength() : 0L;
        if (fileLength == 0) {
            fileLength = 1;
        }
        mo29602l0(attachment, 0, (int) fileLength);
    }

    /* renamed from: vf */
    public boolean m71820vf() {
        return this.f65840s1;
    }

    /* renamed from: wf */
    public boolean m71821wf() {
        return !C26117w.m106867s(this.f65722O2);
    }

    /* renamed from: wg */
    public final void m71822wg(String type, String sourceContent, String cid) {
        Intent intent = new Intent(this.f65799i, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        if (!C26117w.m106867s(sourceContent)) {
            bundle.putString("sourceContent_holderId", DataHolder.m31235r(this, String.class).m31239k(sourceContent).m31238j(true).m31237g());
        }
        bundle.putString("sourceIdstr", cid);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout.InterfaceC18850i
    /* renamed from: x8 */
    public void mo71823x8(NoteDetailRefreshLayout refreshLayout) {
        PopupWindow popupWindow = this.f65738S1;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.f65738S1.dismiss();
        }
        m71643mg();
    }

    /* renamed from: xf */
    public boolean m71824xf() {
        return this.f65828p1;
    }

    /* renamed from: xh */
    public void m71825xh() {
        if (this.f65698I2 == 1) {
            if (this.f65831q.size() != 0) {
                this.f65734R1.m74636r(getString(C8207R.string.topiclist_code_thatall));
                this.f65823o.postDelayed(new RunnableC18318v0(), 200L);
                if (this.f65831q.size() == 1) {
                    this.f65709L1.m70100u2(false);
                    return;
                } else {
                    this.f65709L1.m70100u2(true);
                    return;
                }
            }
            this.f65709L1.m70100u2(false);
            if (this.f65811l.getPraise_users() == null || this.f65811l.getPraise_users().isEmpty()) {
                this.f65709L1.m70089j2(8);
            }
            this.f65734R1.m74636r("");
            this.f65734R1.m136884i(false);
            this.f65709L1.m18563Q0(false);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: y8 */
    public int mo29659y8() {
        return this.f65742T1;
    }

    /* renamed from: yf */
    public boolean m71827yf() {
        return this.f65712M;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z2 */
    public void mo29664z2(String url, String value) {
        if (!C26119y.m106919e0(this.f65799i) && isResumed() && C33960f.m137136l(this.f65799i)) {
            C40496a.m164887c().mo31222a(new C18234c3(url)).mo31204a(this, new C18229b3(value));
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z4 */
    public void mo29665z4(Attachment attachment) {
        NoteInfo noteInfo;
        if (attachment == null || (noteInfo = this.f65811l) == null || noteInfo.getEditorData() == null) {
            return;
        }
        if (attachment.getAttachmentType() == 29) {
            C8780s3.m34062s(this.f65799i).m34067A(attachment, this.f65811l.getEditorData().getId(), C10883e.f36841Y);
        } else if (attachment.getAttachmentType() == 26) {
            C8700c4.m33018k(this.f65799i).m33029q(attachment, this.f65811l.getEditorData().getId(), C10883e.f36841Y);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z5 */
    public void mo29666z5(String infor) {
        String strOptString;
        this.f65746U1 = infor;
        if (C26117w.m106867s(infor)) {
            strOptString = "";
        } else {
            try {
                strOptString = new JSONObject(infor).optString("status");
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        m71659oe(-1, strOptString);
    }

    /* renamed from: ze */
    public SelectNoteData m71828ze() {
        SelectNoteData selectNoteData = new SelectNoteData();
        ArrayList arrayList = new ArrayList();
        ArrayList<NoteInfo> arrayList2 = this.f65830p3;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<NoteInfo> it = this.f65830p3.iterator();
            while (it.hasNext()) {
                NoteInfo next = it.next();
                if (next instanceof NoteInfo) {
                    arrayList.add(next);
                } else if (next instanceof Note) {
                    NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(next);
                    noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                    noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                    noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
                    arrayList.add(noteInfoConvertFromNote);
                }
            }
        }
        selectNoteData.addAll(arrayList);
        return selectNoteData;
    }

    /* renamed from: zf */
    public boolean m71829zf() {
        int i11 = this.f65668B1;
        return i11 == 1 || i11 == 2 || i11 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Df */
    public void m71410Df(boolean checkStatus) {
        ClassCastScreenManager.m101093h().m101122a0(getContext(), "", checkStatus, this.f65723O3, new C18283m2(checkStatus));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Eh */
    public void m71418Eh() {
        Audio audioM23057F;
        C8019u1 c8019u1;
        if (isResumed()) {
            if (C37911g.m155910D(requireContext()).m155932q().m23289G()) {
                String str = this.f65860x1;
                if (str != null) {
                    C8019u1 c8019u12 = this.f65848u1;
                    if (c8019u12 != null) {
                        c8019u12.m30578k0(str);
                        this.f65848u1.m30534Z(this.f65860x1);
                    }
                    this.f65860x1 = null;
                    return;
                }
                return;
            }
            if (!C37911g.m155910D(requireContext()).m155932q().m23289G() && (audioM23057F = C37911g.m155910D(requireContext()).m155932q().m23292J().m23057F()) != null) {
                String cid = ((Attachment) audioM23057F.getObject()).getCid();
                if (C37911g.m155910D(requireContext()).m155932q().m23292J().m23064M()) {
                    if (!C26117w.m106867s(this.f65860x1) && !C26117w.m106852d(this.f65860x1, cid) && (c8019u1 = this.f65848u1) != null) {
                        c8019u1.m30578k0(this.f65860x1);
                        this.f65848u1.m30534Z(this.f65860x1);
                    }
                    C8019u1 c8019u13 = this.f65848u1;
                    if (c8019u13 != null) {
                        c8019u13.m30596o2(cid);
                    }
                    this.f65860x1 = cid;
                    return;
                }
                C8019u1 c8019u14 = this.f65848u1;
                if (c8019u14 != null) {
                    c8019u14.m30578k0(cid);
                    this.f65848u1.m30534Z(cid);
                }
                this.f65860x1 = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fg */
    public void m71424Fg(TopicReply topicReply) {
        int i11;
        if (topicReply.getChoice() == 1) {
            i11 = 0;
        } else {
            i11 = 1;
        }
        C18593k.m73099F(this, i11, AccountManager.m97946E().m97969F().getPuid(), topicReply.getUuid(), m71445Ie(), new C18303r1());
    }

    /* renamed from: Hf */
    private void m71438Hf() {
        C18593k.m73094A(getActivity(), m71445Ie(), RecommendType.InterfaceC22189g.f81785d, C22350b.f82407a, new C18286n0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jh */
    public void m71455Jh(String noteBookCid, String creatorId, String creatorPuId) {
        if ((TextUtils.equals(creatorId, AccountManager.m97946E().m97969F().getUid()) || TextUtils.equals(creatorPuId, AccountManager.m97946E().m97969F().getPuid())) && !C26117w.m106867s(this.f65772a0)) {
            NoteBook noteBookM67176C = C17334f.m67173u(this.f65799i).m67176C(noteBookCid);
            if (noteBookM67176C != null) {
                this.f65776b0 = noteBookM67176C.getName();
            } else {
                this.f65776b0 = "根目录";
                this.f65772a0 = "";
            }
        }
    }

    /* renamed from: Kf */
    private void m71461Kf(Attachment attachment) {
        AttNoteVideo att_noteVideo = attachment.getAtt_noteVideo();
        if (att_noteVideo == null) {
            return;
        }
        C20397k c20397k = new C20397k(getActivity());
        c20397k.m80749u(new C18265j(att_noteVideo));
        c20397k.m80743o(getActivity(), att_noteVideo.getResid(), att_noteVideo.getObjectId2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kh */
    public void m71463Kh() {
        m71644mh();
        List<Parcelable> list = this.f65827p;
        if (list != null && !list.isEmpty()) {
            for (int size = this.f65827p.size() - 1; size >= 0; size--) {
                Parcelable parcelable = this.f65827p.get(size);
                if (parcelable instanceof TopicReply) {
                    this.f65827p.remove(size);
                } else if (parcelable instanceof NoteReplyMoreBean) {
                    this.f65827p.remove(size);
                }
            }
        }
        m71700ue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Lg */
    public void m71471Lg() {
        try {
            this.f65844t1.setOnOptionListener(new C18329y(ClassCastScreenManager.m101093h()));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Oe */
    private void m71490Oe() {
        try {
            C23290c.m93291f().m93295e(this.f65815m).observe(getViewLifecycleOwner(), new C18236d0());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Re */
    public void m71511Re(String aids) {
        if (C26117w.m106867s(aids)) {
            return;
        }
        C7692i.m29265a(this.f65799i, aids, new C18327x1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ag */
    public void m71571ag() {
        ClassTaskActivity.m48702c8(getContext(), this.f65664A1, this.f65868z1, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ge */
    public void m71603ge(String text) {
        C32778a.m133243c(getContext()).m133251i(ClipData.newPlainText(null, text));
        C6518a.m23605j(this.f65799i, C8207R.string.copy_success_tip).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hf */
    public boolean m71612hf(Attachment attachment) {
        AttChatCourse att_chat_course;
        if (attachment.getAttachmentType() == 15 && (att_chat_course = attachment.getAtt_chat_course()) != null) {
            if (att_chat_course.getType() == 4) {
                LiveStatus liveStatusMo29564b9 = mo29564b9(attachment);
                if (liveStatusMo29564b9 != null) {
                    if (liveStatusMo29564b9.getLivestatus() == 0 && att_chat_course.getLiveParams(LiveParams.class) != null) {
                        if (TextUtils.equals(((LiveParams) att_chat_course.getLiveParams(LiveParams.class)).getPuid() + "", AccountManager.m97946E().m97969F().getPuid()) && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                            C6518a.m23606k(getContext(), "有录音正在进行，请稍后再试").m23623s();
                            return true;
                        }
                    }
                    att_chat_course.setLiveStatus(liveStatusMo29564b9);
                }
                return false;
            }
            if (att_chat_course.getAtype() == 5) {
                if (att_chat_course.getStatus() == 0 && !m71829zf()) {
                    C6518a.m23606k(getContext(), "活动未发放").m23623s();
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("courseId", this.f65868z1);
                    bundle.putString("classId", this.f65664A1);
                    bundle.putString("uuid", this.f65681E1);
                    bundle.putString("aid", att_chat_course.getAid());
                    C40307a.m163712f().mo63276b(getContext(), bundle);
                }
                return true;
            }
            String url = att_chat_course.getUrl();
            if (!this.f65804j1 && !TextUtils.isEmpty(this.f65664A1) && !TextUtils.isEmpty(url)) {
                if (url.contains("classId=&")) {
                    url = url.replace("classId=", "classId=" + this.f65664A1);
                } else if (!url.contains("classId=")) {
                    url = url.concat("&classId=" + this.f65664A1);
                }
            }
            if (!TextUtils.isEmpty(url)) {
                if (url.contains("roleType=")) {
                    url = url.replace("roleType=", "roleType=" + this.f65668B1);
                } else if (!url.contains("roleType=")) {
                    if (!url.contains("?")) {
                        url = url + "?roleType=" + this.f65668B1;
                    } else {
                        url = url + "&roleType=" + this.f65668B1;
                    }
                }
                if (url.contains("ut=")) {
                    url = url.replace("ut=", "ut=t");
                } else if (!url.contains("ut=")) {
                    if (!url.contains("?")) {
                        url = url + "?ut=t";
                    } else {
                        url = url + "&ut=t";
                    }
                }
            }
            att_chat_course.setUrl(url);
            attachment.setAtt_chat_course(att_chat_course);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ig */
    public void m71618ig(Attachment attachment) {
        C18520i.m72730a(getActivity(), attachment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: je */
    public void m71624je(String msg) {
        EventBus.getDefault().post(new C32625w(this.f65811l));
        if (this.f65799i instanceof ShowNoteHeJiActivity) {
            m71638lh(msg);
            C17381o c17381o = this.f65850u3;
            if (c17381o != null) {
                c17381o.mo67675b(this.f65811l);
                return;
            }
            return;
        }
        if (!C26117w.m106867s(msg)) {
            this.f65669B2.setText(msg);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f65669B2.getLayoutParams();
        if (marginLayoutParams != null) {
            float height = this.f65770Z1.getHeight();
            if (height <= 0.0f) {
                height = C6514d.m23592a(getContext(), 48.0f);
            }
            marginLayoutParams.topMargin = (int) height;
        }
        this.f65851v.setVisibility(8);
        this.f65669B2.setVisibility(0);
        this.f65778b2.setVisibility(8);
        this.f65782c2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ke */
    public void m71631ke() {
        EventBus.getDefault().post(new C32625w(this.f65811l));
        Activity activity = this.f65799i;
        if (activity instanceof ShowNoteHeJiActivity) {
            C17381o c17381o = this.f65850u3;
            if (c17381o != null) {
                c17381o.mo67675b(this.f65811l);
                return;
            }
            return;
        }
        activity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lh */
    public void m71638lh(String toast) {
        if (isResumed() && !C26117w.m106867s(toast)) {
            C6518a.m23606k(this.f65799i, toast).m23623s();
        }
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m71645n9(ShowNoteFragmentNew showNoteFragmentNew, List list) {
        showNoteFragmentNew.m71510Rd(list);
        showNoteFragmentNew.f65695H3.m102709u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ng */
    public void m71652ng() {
        this.f65723O3 = ClassCastScreenManager.m101093h().m101129m();
        if (!isAdded()) {
            return;
        }
        if (this.f65723O3 == 1) {
            this.f65797h2.setText(getResources().getString(C8207R.string.mission_control_close));
            this.f65797h2.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_close, 0, 0);
            this.f65797h2.setTextColor(getResources().getColor(C8207R.color.color_screen_close));
            m71491Of();
            return;
        }
        this.f65844t1.m101356u();
        this.f65797h2.setText(getResources().getString(C8207R.string.mission_control_open));
        this.f65797h2.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_open, 0, 0);
        this.f65797h2.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
    }

    /* renamed from: p9 */
    public static /* synthetic */ boolean m71661p9(ShowNoteFragmentNew showNoteFragmentNew, View view, MotionEvent motionEvent) {
        showNoteFragmentNew.getClass();
        showNoteFragmentNew.f65829p2 = motionEvent.getRawX();
        showNoteFragmentNew.f65833q2 = motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                if (Math.abs(showNoteFragmentNew.f65829p2 - showNoteFragmentNew.f65837r2) > 5.0f || Math.abs(showNoteFragmentNew.f65833q2 - showNoteFragmentNew.f65841s2) > 5.0f) {
                    showNoteFragmentNew.f65864y1 = System.currentTimeMillis();
                    return false;
                }
                return false;
            }
            return false;
        }
        showNoteFragmentNew.f65837r2 = showNoteFragmentNew.f65829p2;
        showNoteFragmentNew.f65841s2 = showNoteFragmentNew.f65833q2;
        return false;
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m71667q9(ShowNoteFragmentNew showNoteFragmentNew) {
        showNoteFragmentNew.getClass();
        new CustomerDialog(showNoteFragmentNew.getActivity()).m24883z(C8207R.string.note_deletenoteinfo).m24862G(C8207R.string.comment_cancle, null).m24867L(C25727R.string.common_delete, showNoteFragmentNew.new DialogInterfaceOnClickListenerC18336z2()).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r9 */
    public static /* synthetic */ void m71675r9(ShowNoteFragmentNew showNoteFragmentNew, C32518b c32518b) {
        showNoteFragmentNew.getClass();
        if (c32518b.m132375f()) {
            showNoteFragmentNew.f65847u.setVisibility(0);
            return;
        }
        String str = "还原失败,请稍后重试";
        if (c32518b.m132376g()) {
            showNoteFragmentNew.f65847u.setVisibility(8);
            TData tData = (TData) c32518b.f125855c;
            if (tData != null) {
                if (tData.getResult() == 1) {
                    C17373o.m67576n(showNoteFragmentNew.f65799i).m67592x();
                    C17373o.m67576n(showNoteFragmentNew.f65799i).m67591w();
                    Intent intent = new Intent();
                    intent.putExtra("noteCid", showNoteFragmentNew.m71445Ie());
                    showNoteFragmentNew.f65799i.setResult(-1, intent);
                    showNoteFragmentNew.f65799i.finish();
                    return;
                }
                String errorMsg = tData.getErrorMsg();
                if (!TextUtils.isEmpty(errorMsg)) {
                    str = errorMsg;
                }
                C6518a.m23606k(showNoteFragmentNew.f65799i, str).m23623s();
                return;
            }
            C6518a.m23606k(showNoteFragmentNew.f65799i, "还原失败,请稍后重试").m23623s();
            return;
        }
        if (c32518b.m132373d()) {
            showNoteFragmentNew.f65847u.setVisibility(8);
            C6518a.m23606k(showNoteFragmentNew.f65799i, "还原失败,请稍后重试").m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: th */
    public void m71694th(RecommendNote recommendNote) {
        m71666ph(recommendNote);
        Intent intent = new Intent(this.f65799i, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("noteId", recommendNote.getResourceId());
        intent.putExtra("createrPuId", recommendNote.getCreatorPuid());
        intent.putExtra("enterMarkType", this.f65674C2);
        intent.putExtra("isShowRecommend", false);
        this.f65799i.startActivity(intent);
        this.f65823o.postDelayed(new RunnableC18307s1(), 300L);
    }

    /* renamed from: Bh */
    public void m71741Bh() {
        C40496a.m164886b().mo31222a(new C18256h0()).mo31204a(this, new C18321w());
    }

    /* renamed from: Cg */
    public final void m71743Cg(String scrollSid2) {
        if (!C26117w.m106867s(scrollSid2)) {
            this.f65823o.postDelayed(new RunnableC18302r0(m71768Te(scrollSid2)), 100L);
            return;
        }
        if (this.f65688G == C10883e.f36823G) {
            long j11 = this.f65760X0;
            if (j11 != 0 && this.f65798h3) {
                int iM71766Se = m71766Se(j11);
                if (iM71766Se < 0) {
                    C6518a.m23605j(this.f65799i, C8207R.string.note_partcomment_content_delete_tip).m23623s();
                } else {
                    this.f65823o.postDelayed(new RunnableC18310t0(iM71766Se), 100L);
                }
            }
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F6 */
    public void mo29475F6(String classtime) {
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        if (this.f65684F == C10883e.f36860i0 && classCastScreenManagerM101093h.m101129m() == 1) {
            if (C26117w.m106852d(classtime, "classBefore")) {
                C40349c.m163836b().m163840f(m71498Pe(0));
            } else if (C26117w.m106852d(classtime, "classCenter")) {
                C40349c.m163836b().m163840f(m71498Pe(1));
            } else if (C26117w.m106852d(classtime, "classAfter")) {
                C40349c.m163836b().m163840f(m71498Pe(2));
            }
        }
    }

    /* renamed from: Fe */
    public final void m71749Fe() {
        try {
            C18593k.m73118o(m71445Ie()).observe(getViewLifecycleOwner(), new C18276l0());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ge */
    public final void m71751Ge() {
        try {
            C18593k.m73119p(m71445Ie(), AccountManager.m97946E().m97969F().getPuid()).observe(getViewLifecycleOwner(), new C18281m0());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: H3 */
    public void mo29484H3(ArrayList<OpenImage> images, int position) {
        m71606gh(position, images);
    }

    /* renamed from: Ig */
    public void m71755Ig(String holderId) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        if (!C26117w.m106867s(holderId) && (dataHolderM31229e = DataHolder.m31229e(holderId, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null && !selectNoteData.isEmpty()) {
            this.f65830p3 = new ArrayList<>();
            Iterator<Parcelable> it = selectNoteData.iterator();
            while (it.hasNext()) {
                Parcelable next = it.next();
                if (next instanceof NoteInfo) {
                    this.f65830p3.add((NoteInfo) next);
                }
            }
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: J8 */
    public void mo29491J8(List<String> imageUrl, int position) {
        m71796hh(position, imageUrl);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: L4 */
    public void mo29498L4(String html, int y11, String src, int position, String id2) {
        int i11;
        if (System.currentTimeMillis() - this.f65864y1 >= 500 && this.f65721O1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.IDLE && System.currentTimeMillis() - this.f65721O1.getLastRefreshTime() >= 1000) {
            int scale = (int) (this.f65717N1.getScale() * y11);
            this.f65717N1.getLocationOnScreen(new int[2]);
            int iM23592a = (int) ((scale + r12[1]) - C6514d.m23592a(this.f65799i, 40.0f));
            if (iM23592a < 0) {
                i11 = 0;
            } else {
                i11 = iM23592a;
            }
            this.f65738S1 = C17351f.m67380p(this.f65717N1, html, src, i11, false, true, this.f65799i, new C18244e3());
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: O */
    public void mo29510O(int time, String cid, String attachmentStr) {
        NoteInfo noteInfo;
        if (!C26117w.m106867s(attachmentStr) && (noteInfo = this.f65811l) != null && Objects.equals(noteInfo.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            CoursePlayerWithNoteActivity.m81146X5(getActivity(), C37914j.m156009a(attachmentStr), time, cid, this.f65811l.getCid());
        }
    }

    /* renamed from: Pf */
    public void m71763Pf() {
        if (getActivity() != null && (getActivity() instanceof ShowNoteHeJiActivity)) {
            this.f65825o2.getViewTreeObserver().addOnGlobalLayoutListener(this.f65728P3);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: Q6 */
    public void mo29518Q6(String json) {
        m71742Ce(json);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: S7 */
    public void mo29527S7(List<String> imageUrl, int position, int[] downloadArr) {
        m71796hh(position, imageUrl);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: U3 */
    public void mo29537U3(String html, int centerX, int y11) {
        if (System.currentTimeMillis() - this.f65864y1 >= 500 && this.f65721O1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.IDLE && System.currentTimeMillis() - this.f65721O1.getLastRefreshTime() >= 1000) {
            int scale = (int) (this.f65717N1.getScale() * y11);
            this.f65717N1.getLocationOnScreen(new int[2]);
            int iM23592a = (int) ((scale + r0[1]) - C6514d.m23592a(this.f65799i, 40.0f));
            if (iM23592a < 0) {
                iM23592a = 0;
            }
            this.f65738S1 = C17351f.m67363A(this.f65717N1, html, centerX, iM23592a, this.f65799i);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V3 */
    public void mo29543V3(int height) {
        C6335d.m22919d().mo22905d(f65635Y3, "onWebContentHeightChanged:" + height);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V5 */
    public void mo29544V5(Attachment attachment, int y11, String id2) {
        if (System.currentTimeMillis() - this.f65864y1 >= 500 && this.f65721O1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.IDLE && System.currentTimeMillis() - this.f65721O1.getLastRefreshTime() >= 1000 && this.f65721O1.getCurrentRefreshStatus() != NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
            this.f65823o.post(new RunnableC18224a3(y11, attachment));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: c6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo29566c6(String btnName, String value) {
        char c11;
        btnName.getClass();
        switch (btnName.hashCode()) {
            case -1878343848:
                if (!btnName.equals("BUTTON_DELETE")) {
                    c11 = 65535;
                    break;
                } else {
                    c11 = 0;
                    break;
                }
            case -1832039071:
                if (btnName.equals("BUTTON_EXPORT")) {
                    c11 = 1;
                    break;
                }
                break;
            case -961893325:
                if (btnName.equals("BUTTON_READ_COUNT")) {
                    c11 = 2;
                    break;
                }
                break;
            case 422654711:
                if (btnName.equals("BUTTON_EDIT")) {
                    c11 = 3;
                    break;
                }
                break;
            case 423145656:
                if (btnName.equals("BUTTON_USER")) {
                    c11 = 4;
                    break;
                }
                break;
        }
        String strOptString = "";
        switch (c11) {
            case 0:
                if (this.f65688G != C10883e.f36858h0) {
                    this.f65823o.post(new Runnable() { // from class: com.chaoxing.mobile.note.ui.x1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ShowNoteFragmentNew.m71667q9(this.f67349a);
                        }
                    });
                    break;
                }
                break;
            case 1:
                m71708ve();
                break;
            case 2:
                NoteInfo noteInfo = this.f65811l;
                if (noteInfo != null && noteInfo.getCanClickReadCount() == 1) {
                    Bundle bundle = new Bundle();
                    bundle.putString("noteId", m71445Ie());
                    bundle.putInt(C37777n.f139418q, this.f65811l.getReadCount());
                    bundle.putString("s_readcount", this.f65811l.getS_readcount());
                    C8107h.m31046a(this.f65799i, NoteReaderFragment.class, bundle);
                    break;
                }
                break;
            case 3:
                this.f65746U1 = value;
                if (!C26117w.m106867s(value)) {
                    try {
                        strOptString = new JSONObject(value).optString("status");
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                m71659oe(-1, strOptString);
                if (this.f65811l != null) {
                    C35167g.m139740f();
                    break;
                }
                break;
            case 4:
                m71801lf();
                TeachPlanData teachPlanData = this.f65685F1;
                if (teachPlanData != null && teachPlanData.getPlan() != null) {
                    m71795hg(null, this.f65685F1.getPlan().getPuid());
                    break;
                } else if (this.f65791f2 != null) {
                    m71795hg("", this.f65791f2.getCreateUid() + "");
                    break;
                } else {
                    NoteInfo noteInfo2 = this.f65811l;
                    if (noteInfo2 != null) {
                        m71795hg(noteInfo2.getCreaterId(), this.f65811l.getCreaterPuid());
                        break;
                    }
                }
                break;
        }
    }

    /* renamed from: eh */
    public void m71792eh() {
        m71816sg();
        if (this.f65783c3 == null) {
            this.f65783c3 = new NoteVoicePlayView(getContext());
        }
        this.f65783c3.setOnClickListener(new ViewOnClickListenerC18266j0());
        this.f65786d3 = (WindowManager) getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f65789e3 = layoutParams;
        layoutParams.type = 2038;
        if (Build.VERSION.SDK_INT < 26) {
            layoutParams.type = 2002;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.gravity = 85;
        this.f65792f3 = (int) C6514d.m23592a(getContext(), 19.0f);
        int iM23592a = (int) C6514d.m23592a(getContext(), 83.0f);
        this.f65795g3 = iM23592a;
        WindowManager.LayoutParams layoutParams2 = this.f65789e3;
        layoutParams2.x = this.f65792f3;
        layoutParams2.y = iM23592a;
        layoutParams2.width = (int) C6514d.m23592a(getContext(), 60.0f);
        this.f65789e3.height = (int) C6514d.m23592a(getContext(), 60.0f);
        this.f65783c3.setWindowManagerParams(this.f65789e3);
        this.f65786d3.addView(this.f65783c3, this.f65789e3);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void fromNotePraisePage(C32620r praiseCountEvent) {
        if (isAdded() && this.f65811l != null) {
            List<PraiseUser> listM132594b = praiseCountEvent.m132594b();
            String strM132593a = praiseCountEvent.m132593a();
            int iM132596d = praiseCountEvent.m132596d();
            int iM132597e = praiseCountEvent.m132597e();
            if (iM132596d == 2 && C26117w.m106852d(strM132593a, m71445Ie())) {
                this.f65811l.setPraise_users(listM132594b);
                this.f65811l.setPraise_count(iM132597e);
                this.f65811l.setS_praisecount(praiseCountEvent.m132595c());
                NoteDetailAdapter noteDetailAdapter = this.f65709L1;
                if (noteDetailAdapter != null) {
                    noteDetailAdapter.m70086g2(this.f65811l);
                    this.f65709L1.notifyDataSetChanged();
                }
            }
        }
    }

    /* renamed from: hg */
    public void m71795hg(String uId, String puid) {
        startActivityForResult(C24702w.m101055b(getContext(), puid, uId), 65281);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: j2 */
    public void mo29593j2(String ids, ArrayList<String> idList) {
        m71750Ff(ids, idList);
    }

    /* renamed from: kg */
    public final void m71799kg(TopicReply reply, CooperateNoteReply cooperateNoteReply) {
        String strM87015d;
        if (CommonUtils.isFastClick()) {
            return;
        }
        this.f65803j.destroyLoader(13);
        this.f65847u.setVisibility(0);
        if (cooperateNoteReply != null) {
            if (cooperateNoteReply.getIsPraise() == 1) {
                strM87015d = C21883s.m86760L(cooperateNoteReply.getUuid(), m71445Ie());
            } else {
                strM87015d = C21883s.m87015d(cooperateNoteReply.getUuid(), m71445Ie());
            }
        } else if (reply.getIsPraise() == 1) {
            strM87015d = C21883s.m86760L(reply.getUuid(), m71445Ie());
        } else {
            strM87015d = C21883s.m87015d(reply.getUuid(), m71445Ie());
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", strM87015d);
        this.f65803j.initLoader(13, bundle, new C18284m3(reply, cooperateNoteReply));
    }

    /* renamed from: le */
    public final void m71800le(String cid) {
        C40496a.m164886b().mo31222a(new C18241e0(cid)).execute();
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        super.mo29607m9();
        NoteReplyEditorFragment noteReplyEditorFragment = this.f65809k2;
        if (noteReplyEditorFragment != null) {
            noteReplyEditorFragment.m56329Aa();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[LOOP:0: B:31:0x0073->B:173:?, LOOP_END, SYNTHETIC] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        C8019u1 c8019u1;
        List<TopicImage> list;
        TopicReply next;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65281) {
            return;
        }
        if (requestCode == 65298) {
            if (resultCode == -1 && data != null) {
                NoteInfo noteInfo = (NoteInfo) data.getParcelableExtra("noteInfo");
                this.f65811l = noteInfo;
                this.f65709L1.m70086g2(noteInfo);
                this.f65709L1.notifyDataSetChanged();
                this.f65708L = true;
                return;
            }
            return;
        }
        if (requestCode == 65285) {
            if (resultCode == -1) {
                if (this.f65811l != null) {
                    TopicReply topicReply = (TopicReply) data.getParcelableExtra("reply");
                    if (topicReply == null) {
                        this.f65667B = null;
                        return;
                    }
                    TopicReply topicReply2 = this.f65716N;
                    if (topicReply2 == null) {
                        if (this.f65667B == null) {
                            topicReply.setParent_id(-1L);
                            if (this.f65700J.getOrders() == 2) {
                                this.f65831q.add(topicReply);
                            } else {
                                this.f65831q.add(0, topicReply);
                            }
                        } else {
                            Iterator<TopicReply> it = this.f65831q.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                TopicReply next2 = it.next();
                                List<TopicReply> second_data = next2.getSecond_data();
                                if (next2.getId() != this.f65667B.getId() && second_data != null) {
                                    Iterator<TopicReply> it2 = second_data.iterator();
                                    while (it2.hasNext()) {
                                        next = it2.next();
                                        if (next.getId() == this.f65667B.getId()) {
                                            break;
                                        }
                                    }
                                    next = next2;
                                    if (next.getId() != this.f65667B.getId()) {
                                    }
                                } else {
                                    next = next2;
                                    if (next.getId() != this.f65667B.getId()) {
                                        if (!next.equals(next2)) {
                                            TopicReply topicReply3 = new TopicReply();
                                            topicReply3.setReplyToUid(this.f65667B.getCreater_id());
                                            topicReply3.setReplyToPuid(this.f65667B.getCreaterPuid());
                                            topicReply3.setReplyToName(this.f65667B.getCreater_name());
                                            topicReply.setReplyTo(topicReply3);
                                        }
                                        if (next2.getSecond_data() == null) {
                                            next2.setSecond_data(new ArrayList());
                                        }
                                        next2.getSecond_data().add(topicReply);
                                    }
                                }
                            }
                        }
                        if (this.f65667B == null) {
                            this.f65867z++;
                            NoteInfo noteInfo2 = this.f65811l;
                            noteInfo2.setReply_count(noteInfo2.getReply_count() + 1);
                            this.f65811l.addS_replycount(1);
                        }
                        m71660og(false);
                        this.f65667B = null;
                        if (!C26117w.m106867s(this.f65722O2)) {
                            this.f65745U.setHint(getString(C8207R.string.pcenter_letter_reply));
                        } else {
                            this.f65745U.setHint(getString(C8207R.string.reply_note_hint));
                        }
                        if (this.f65698I2 == 1) {
                            if (this.f65831q.size() == 0) {
                                this.f65709L1.m70100u2(false);
                                if (this.f65811l.getPraise_users() == null || this.f65811l.getPraise_users().isEmpty()) {
                                    this.f65709L1.m70089j2(8);
                                }
                                this.f65734R1.m74636r("");
                                this.f65734R1.m136884i(false);
                                this.f65709L1.m18563Q0(false);
                            } else {
                                this.f65734R1.m74636r(getString(C8207R.string.topiclist_code_thatall));
                                this.f65823o.postDelayed(new RunnableC18300q2(), 200L);
                                if (this.f65831q.size() == 1) {
                                    this.f65709L1.m70100u2(false);
                                } else {
                                    this.f65709L1.m70100u2(true);
                                }
                            }
                        }
                        NoteDetailAdapter noteDetailAdapter = this.f65709L1;
                        if (noteDetailAdapter != null) {
                            noteDetailAdapter.notifyDataSetChanged();
                        }
                    } else {
                        topicReply2.setContent(topicReply.getContent());
                        this.f65716N.setImg_data(topicReply.getImg_data());
                        this.f65716N.setUpdateText(topicReply.getUpdateText());
                        this.f65716N.setAtTo(topicReply.getAtTo());
                        if (topicReply.getAttachment() != null && topicReply.getAttachment().size() > 0) {
                            this.f65716N.setAttachment(topicReply.getAttachment());
                        }
                        NoteDetailAdapter noteDetailAdapter2 = this.f65709L1;
                        if (noteDetailAdapter2 != null) {
                            noteDetailAdapter2.notifyDataSetChanged();
                        }
                        if (!C26117w.m106867s(this.f65722O2)) {
                            this.f65745U.setHint(getString(C8207R.string.pcenter_letter_reply));
                        } else {
                            this.f65745U.setHint(getString(C8207R.string.reply_note_hint));
                        }
                        this.f65716N = null;
                        this.f65667B = null;
                    }
                    m71431Gf();
                    EventBus.getDefault().post(new C32626x(this.f65811l, true));
                    return;
                }
                return;
            }
            if (!C26117w.m106867s(this.f65722O2)) {
                this.f65745U.setHint(getString(C8207R.string.pcenter_letter_reply));
            } else {
                this.f65745U.setHint(getString(C8207R.string.reply_note_hint));
            }
            this.f65716N = null;
            this.f65667B = null;
            return;
        }
        if (requestCode == 65446 && resultCode == -1) {
            NoteDetailAdapter noteDetailAdapter3 = this.f65709L1;
            if (noteDetailAdapter3 != null) {
                noteDetailAdapter3.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 65284) {
            if (resultCode == -1) {
                this.f65799i.setResult(-1, data);
            }
            this.f65799i.finish();
            return;
        }
        if (requestCode == 65288) {
            if (resultCode == -1) {
                this.f65799i.setResult(-1);
                this.f65799i.finish();
                return;
            }
            return;
        }
        if (requestCode == 65315) {
            if (resultCode == -1 && data != null && (list = (List) data.getSerializableExtra("editImageList")) != null && !list.isEmpty()) {
                m71731yh(list);
                return;
            }
            return;
        }
        if (requestCode == 65286) {
            if (resultCode == -1 && data != null) {
                this.f65799i.setResult(-1, data);
            }
            this.f65799i.finish();
            return;
        }
        if (requestCode == 886) {
            if (resultCode == -1 && data != null) {
                long longExtra = data.getLongExtra("playTime", 0L);
                String stringExtra = data.getStringExtra("cid");
                long j11 = longExtra / 1000;
                if (j11 > 0 && !C26117w.m106867s(stringExtra) && (c8019u1 = this.f65848u1) != null) {
                    c8019u1.m30445D0(stringExtra, (int) j11);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65289) {
            if (resultCode == -1) {
                C6518a.m23606k(this.f65799i, "保存成功").m23623s();
                return;
            }
            return;
        }
        if (requestCode == 65298) {
            if (C33328b.m135101a(getActivity())) {
                m71792eh();
                return;
            }
            return;
        }
        if (requestCode == 65299 && resultCode == -1 && data != null && this.f65811l != null) {
            boolean booleanExtra = data.getBooleanExtra(NewCommonHtmlEditorFragment.f25582e2, false);
            this.f65811l.setCooperate(booleanExtra);
            if (booleanExtra) {
                C8019u1 c8019u12 = this.f65848u1;
                if (c8019u12 != null) {
                    c8019u12.m30598p0();
                    return;
                }
                return;
            }
            C8019u1 c8019u13 = this.f65848u1;
            if (c8019u13 != null) {
                c8019u13.m30574j0();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f65799i = activity;
        C7694k c7694k = new C7694k(activity);
        this.f65856w1 = c7694k;
        c7694k.m29276k(this);
        this.f65750V0 = C8784t2.m34122d(activity);
        this.f65733R = C17337i.m67293t(activity);
        this.f65737S = C17334f.m67173u(activity);
        this.f65803j = getLoaderManager();
        this.f65807k = getArguments();
        this.f65663A = (InputMethodManager) this.f65799i.getApplicationContext().getSystemService("input_method");
        C17355j.m67430a().registerObserver(this.f65732Q3);
        this.f65768Z = C14146h.m54415i(this.f65799i, AccountManager.m97946E().m97969F().getUid());
        this.f65793g1 = new C16694s1(this.f65799i, this.f65796h1);
        this.f65751V1 = new C18529k0();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (C25087b.m102808a()) {
            return false;
        }
        C17377s c17377s = this.f65686F2;
        if (c17377s != null && !c17377s.m67640c()) {
            return false;
        }
        if (this.f65684F == C10883e.f36860i0) {
            if (!this.f65719N3 && this.f65715M3) {
                m71633kh();
            }
            return this.f65719N3;
        }
        NoteReplyEditorFragment noteReplyEditorFragment = this.f65809k2;
        if (noteReplyEditorFragment != null && noteReplyEditorFragment.isAdded()) {
            return this.f65809k2.onBackPressed();
        }
        View view = this.f65849u2;
        if (view != null && view.getVisibility() == 0) {
            this.f65849u2.setVisibility(8);
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        m71492Og();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int i11;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            this.f65799i.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        Bundle bundle = this.f65807k;
        if (bundle == null) {
            C6518a.m23606k(this.f65799i, "获取笔记正文失败").m23623s();
            this.f65799i.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        this.f65815m = bundle.getString("noteId");
        this.f65866y3 = this.f65807k.getString("proIdStr");
        this.f65788e2 = this.f65807k.getString("teachPlanId");
        this.f65819n = this.f65807k.getString("s_noteId");
        this.f65772a0 = this.f65807k.getString("notebookCid");
        this.f65776b0 = this.f65807k.getString("notebookName");
        this.f65787e1 = this.f65807k.getString("createrId");
        this.f65790f1 = this.f65807k.getString("createrPuId");
        this.f65684F = this.f65807k.getInt(C10883e.f36843a, 0);
        this.f65688G = this.f65807k.getInt("from", 0);
        this.f65838r3 = this.f65807k.getBoolean("showToolBar", true);
        this.f65842s3 = this.f65807k.getBoolean("showBottomBar", true);
        this.f65724P = this.f65807k.getBoolean("edit", false);
        this.f65729Q = this.f65807k.getBoolean("isScrollToReply", false);
        this.f65812l1 = this.f65807k.getBoolean("showNoteDetail", false);
        this.f65816m1 = this.f65807k.getBoolean("isShowSign", true);
        this.f65814l3 = this.f65807k.getBoolean("canOpenDirect", false);
        this.f65868z1 = this.f65807k.getString("courseId");
        this.f65668B1 = this.f65807k.getInt("role", 0);
        this.f65673C1 = this.f65807k.getInt("isMirror", 0);
        this.f65664A1 = this.f65807k.getString("classId");
        this.f65677D1 = this.f65807k.getString("editorName");
        this.f65681E1 = this.f65807k.getString("uuid");
        this.f65798h3 = this.f65807k.getBoolean("isPartComment");
        this.f65689G1 = this.f65807k.getIntArray("list_tools");
        this.f65756W1 = this.f65807k.getInt("loadType", 0);
        this.f65761X1 = this.f65807k.getString("noteSyncUrl");
        this.f65674C2 = this.f65807k.getInt("enterMarkType", 0);
        this.f65682E2 = this.f65807k.getBoolean("isShowRecommend", false);
        this.f65826o3 = this.f65807k.getBoolean("canClickTitle", false);
        this.f65718N2 = this.f65807k.getString("analysisExt");
        this.f65735R2 = this.f65807k.getString("sendTag");
        this.f65722O2 = this.f65807k.getString("summary_uuid");
        this.f65727P2 = this.f65807k.getString("receiveParams");
        this.f65731Q2 = this.f65807k.getString("ccParams");
        int i12 = this.f65807k.getInt("summaryStatus");
        this.f65854v3 = new C18585c(getActivity(), this.f65674C2);
        m71755Ig(this.f65807k.getString("_note_heji_data_holder_id"));
        if (i12 == 1) {
            i11 = -1;
        } else {
            i11 = 0;
        }
        this.f65739S2 = i11;
        if (C26117w.m106865q(this.f65815m) && C26117w.m106867s(this.f65681E1) && C26117w.m106867s(this.f65788e2)) {
            C6518a.m23606k(this.f65799i, "获取笔记正文失败").m23623s();
            this.f65799i.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        NoteReplyOrder noteReplyOrder = new NoteReplyOrder();
        this.f65700J = noteReplyOrder;
        noteReplyOrder.setCid(this.f65815m);
        this.f65700J.setType(0);
        this.f65700J.setOrders(2);
        this.f65827p = new ArrayList();
        this.f65831q = new ArrayList();
        View viewInflate = inflater.inflate(C8207R.layout.fragment_note_body_new2, container, false);
        this.f65665A2 = inflater.inflate(C8207R.layout.fragment_note_body_draft_header, (ViewGroup) null);
        initView(viewInflate);
        m71741Bh();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        m71674qh();
        getActivity().getWindow().clearFlags(128);
        f65634F4.clear();
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        m71484Nf();
        classCastScreenManagerM101093h.m101099D(this.f65815m, 0);
        classCastScreenManagerM101093h.m101118W(this.f65753V3);
        C8780s3.m34062s(getContext()).m34074z(this);
        C8700c4.m33018k(getContext()).m33028p(this);
        EventBus.getDefault().unregister(this);
        this.f65750V0.m34134n();
        m71816sg();
        this.f65793g1.m64790p();
        NewNoteDetailWebView newNoteDetailWebView = this.f65717N1;
        if (newNoteDetailWebView != null) {
            newNoteDetailWebView.destroy();
            this.f65717N1 = null;
        }
        NoteInfo noteInfo = this.f65811l;
        if (noteInfo != null && !C26117w.m106867s(noteInfo.getReadStatisticUrl())) {
            C26100f.m106618a(this.f65811l.getReadStatisticUrl() + "&quit=1");
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        C25087b.m102814i(getContext());
        AttDomHelper attDomHelper = this.f65695H3;
        if (attDomHelper != null) {
            attDomHelper.m102702n();
        }
        if ((getActivity() instanceof InterfaceC8100a) && this.f65748U3 != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f65748U3);
        }
        m71626jh();
        m71818tg();
        m71583ce();
        super.onDestroyView();
        C32903a.m133756g().m133757d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f65856w1.mo29272c();
        C17355j.m67430a().unregisterObserver(this.f65732Q3);
        this.f65856w1.m29276k(null);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C25087b.m102812g();
        this.f65750V0.m34132l();
        this.f65793g1.m64791q();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f65750V0.m34133m();
        m71403Cf();
        this.f65793g1.m64792r();
        ClassCastScreenManager.m101093h().m101123c(this, this.f65753V3);
        if (this.f65766Y1) {
            NBSFragmentSession.fragmentResumeEnd(this);
        } else {
            m71504Qe();
            NBSFragmentSession.fragmentResumeEnd(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f65748U3);
        }
        EventBus.getDefault().register(this);
        if (this.f65688G == C10883e.f36823G) {
            m71446If();
        } else {
            m71417Ef();
        }
        if (!C26117w.m106867s(this.f65776b0)) {
            m71672qf();
        }
        C8780s3.m34062s(getContext()).m34071n(this);
        C8700c4.m33018k(getContext()).m33025j(this);
        if (!C40551a.m164958a(getContext())) {
            try {
                C37911g.m155910D(requireContext()).m155927l(getViewLifecycleOwner(), this.f65675C3);
                C37911g.m155910D(requireContext()).m155929n(getViewLifecycleOwner(), this.f65670B3);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: pg */
    public void m71809pg(boolean isFlat) {
        NoteInfo noteInfo;
        if (!isAdded()) {
            return;
        }
        C17381o c17381o = this.f65850u3;
        if (c17381o != null && (noteInfo = this.f65811l) != null) {
            c17381o.mo67676c(noteInfo, this.f65828p1);
        }
        if (this.f65684F == C10883e.f36858h0) {
            this.f65782c2.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.home_menu_left), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f65782c2.setOnClickListener(new ViewOnClickListenerC18270k());
            this.f65782c2.setClickable(true);
            this.f65782c2.setEnabled(true);
            this.f65778b2.setVisibility(8);
            this.f65782c2.setVisibility(0);
            return;
        }
        this.f65810k3 = isFlat;
        ViewOnClickListenerC18541n0 viewOnClickListenerC18541n0 = this.f65806j3;
        if (viewOnClickListenerC18541n0 != null) {
            viewOnClickListenerC18541n0.dismiss();
        }
        m71673qg();
        ViewGroup.LayoutParams layoutParams = this.f65778b2.getLayoutParams();
        layoutParams.width = (int) C6514d.m23592a(getContext(), 44.0f);
        layoutParams.height = (int) C6514d.m23592a(getContext(), 22.0f);
        this.f65782c2.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_shared), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f65782c2.setOnClickListener(new ViewOnClickListenerC18285n());
        if (this.f65828p1) {
            this.f65778b2.setVisibility(8);
            NoteInfo noteInfo2 = this.f65811l;
            if (noteInfo2 != null && !C26117w.m106852d(noteInfo2.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                this.f65782c2.setVisibility(0);
                this.f65778b2.setVisibility(0);
                return;
            } else {
                this.f65782c2.setVisibility(8);
                this.f65778b2.setVisibility(8);
                return;
            }
        }
        if (this.f65791f2 == null && this.f65685F1 == null) {
            this.f65778b2.setVisibility(0);
        } else {
            this.f65778b2.setVisibility(8);
        }
        this.f65782c2.setVisibility(0);
        m71717wh();
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void refreshDynamicReadCount(C32621s event) {
        TMsg<CooperateNote> tMsg;
        String strM132604b = event.m132604b();
        int iM132603a = event.m132603a();
        int iM132606d = event.m132606d();
        if (!C26117w.m106867s(strM132604b) && iM132603a > 0 && iM132606d == 2 && this.f65811l != null && C26117w.m106852d(m71445Ie(), strM132604b)) {
            this.f65811l.setReadPersonCount(iM132603a);
            this.f65811l.setReadCount(iM132603a);
            this.f65811l.setS_readcount(event.m132605c());
            if (this.f65852v1) {
                if (this.f65811l.getEditorData() != null) {
                    if (this.f65865y2 == null) {
                        m71556Ye();
                    }
                    this.f65865y2.setReadCount(iM132603a + "");
                    this.f65865y2.setS_readcount(event.m132605c());
                    NoteHeadInfo noteHeadInfo = (NoteHeadInfo) C22765e0.m91329a(this.f65865y2);
                    noteHeadInfo.setContent("");
                    if (this.f65810k3) {
                        noteHeadInfo.setHasDelete(1);
                    }
                    if (this.f65848u1 != null && (tMsg = this.f65822n3) != null && tMsg.getMsg() != null && this.f65822n3.getMsg().getNote() != null) {
                        this.f65822n3.getMsg().getNote().setReadPersonCount(iM132603a);
                        this.f65822n3.getMsg().getNote().setReadCount(iM132603a);
                        String strM107913D = C41243d.m166798a().m107913D(this.f65822n3);
                        this.f65752V2 = strM107913D;
                        m71757Ke(strM107913D, null);
                        return;
                    }
                    return;
                }
                return;
            }
            m71660og(this.f65828p1);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshNoteList(C32615m event) {
        if (isResumed()) {
            String strM132579a = event.m132579a();
            if (this.f65811l != null && C26117w.m106852d(strM132579a, m71445Ie())) {
                C40496a.m164886b().mo31222a(new C18332y2()).mo31204a(this, new C18328x2());
            }
        }
    }

    /* renamed from: tg */
    public void m71818tg() {
        if (getActivity() != null && (getActivity() instanceof ShowNoteHeJiActivity)) {
            this.f65825o2.getViewTreeObserver().removeOnGlobalLayoutListener(this.f65728P3);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: y2 */
    public void mo29658y2(String btnName, String value, String value2) {
        if (!C26117w.m106867s(value2)) {
            m71795hg("", value2);
        }
    }

    /* renamed from: ye */
    public final void m71826ye(boolean check) {
        String str;
        try {
            String strM71445Ie = m71445Ie();
            if (check) {
                str = "generate";
            } else {
                str = "clean";
            }
            C18593k.m73113j(strM71445Ie, str, AccountManager.m97946E().m97969F().getPuid()).observe(getViewLifecycleOwner(), new C18320v2(check));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: zg */
    public void m71830zg(String msg) {
        C6335d.m22919d().mo22909i("openNote", msg);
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

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: g */
    public void mo56372g(boolean state) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.NoteDetailAdapter.InterfaceC17917a
    /* renamed from: g9 */
    public void mo70101g9(TopicReply reply) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: j3 */
    public void mo29594j3(String data) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: l4 */
    public void mo29603l4(String data) {
    }

    /* renamed from: mf */
    public void m71804mf(boolean clearFocus) {
    }

    @Subscribe
    public void openLive(C32580v event) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: t8 */
    public void mo29640t8(int windowHeight) {
    }

    /* renamed from: Zg */
    private void m71564Zg() {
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

    /* renamed from: lf */
    public void m71801lf() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: s4 */
    public void mo29634s4() {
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
    /* renamed from: M2 */
    public void mo29502M2(Attachment attachment, String name) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: U5 */
    public void mo29538U5(int cursorPos, int windowHeight) {
    }

    /* renamed from: dg */
    public void m71788dg(String data, boolean interrupted) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: g2 */
    public void mo29584g2(List<String> imageUrl, int position) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: o7 */
    public void mo29618o7(Attachment attachment, long mills) {
    }
}
