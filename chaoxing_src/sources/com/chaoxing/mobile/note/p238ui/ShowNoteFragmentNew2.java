package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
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
import androidx.fragment.app.FragmentActivity;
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
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.libhtmleditor.manager.C7692i;
import com.chaoxing.libhtmleditor.manager.C7694k;
import com.chaoxing.libhtmleditor.p215ui.C7988k0;
import com.chaoxing.libhtmleditor.p215ui.C7997n0;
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
import com.chaoxing.mobile.group.InterfaceC14165e;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.PraiseReplyResult;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.ReplyAuth;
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
import com.chaoxing.mobile.note.bean.LessonPlan;
import com.chaoxing.mobile.note.bean.NoteHeadInfo;
import com.chaoxing.mobile.note.bean.NoteReplyMoreBean;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.bean.TeachPlan;
import com.chaoxing.mobile.note.bean.TeachPlanData;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.manager.C17377s;
import com.chaoxing.mobile.note.p238ui.C18553q0;
import com.chaoxing.mobile.note.p238ui.NoteDetailAdapter;
import com.chaoxing.mobile.note.p238ui.ShowNoteFragmentNew2;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18541n0;
import com.chaoxing.mobile.note.util.C18585c;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.note.util.C18597o;
import com.chaoxing.mobile.note.views.NoteVoicePlayView;
import com.chaoxing.mobile.note.widget.C18970a;
import com.chaoxing.mobile.note.widget.C18971a0;
import com.chaoxing.mobile.note.widget.C18983g0;
import com.chaoxing.mobile.note.widget.NoteDetailHeaderView;
import com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout;
import com.chaoxing.mobile.note.widget.NoteDetailWebView;
import com.chaoxing.mobile.note.widget.PowerfulRecyclerView;
import com.chaoxing.mobile.note.widget.ViewNoteBody;
import com.chaoxing.mobile.notify.InterfaceC19063c;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.player.attachment.AttachmentVideoView;
import com.chaoxing.mobile.player.attachment.C20397k;
import com.chaoxing.mobile.player.course.CoursePlayerWithNoteActivity;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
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
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26100f;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.gson.C26861d;
import com.google.gson.Gson;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.MobclickAgent;
import de.C32518b;
import de.C32535s;
import dk.C32610h;
import dk.C32615m;
import dk.C32620r;
import dk.C32621s;
import dk.C32625w;
import dk.C32626x;
import eu.C32903a;
import fj.InterfaceC33090c;
import ga.C33328b;
import hk.C33668q;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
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
import p051bu.C3025h;
import p054c0.C3046g;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p509d9.InterfaceC32467c;
import p514df.C32580v;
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
public class ShowNoteFragmentNew2 extends BaseFragment2 implements InterfaceC32467c, NoteDetailAdapter.InterfaceC17917a, InterfaceC8028x1, C7694k.a, InterfaceC37924t, BaseQuickAdapter.InterfaceC5637m, NoteDetailRefreshLayout.InterfaceC18850i, BaseReplyEditorFragment.InterfaceC14603t, NoteDetailWebView.InterfaceC18856b {

    /* renamed from: A3 */
    public static final int f66016A3 = 65283;

    /* renamed from: B3 */
    public static final int f66017B3 = 65284;

    /* renamed from: C3 */
    public static final int f66018C3 = 65446;

    /* renamed from: D3 */
    public static final int f66019D3 = 65286;

    /* renamed from: E3 */
    public static final int f66020E3 = 886;

    /* renamed from: F3 */
    public static final int f66021F3 = 65288;

    /* renamed from: G3 */
    public static final int f66022G3 = 65289;

    /* renamed from: H3 */
    public static final int f66023H3 = 65296;

    /* renamed from: I3 */
    public static final int f66024I3 = 65298;

    /* renamed from: J3 */
    public static final int f66025J3 = 65300;

    /* renamed from: K3 */
    public static final int f66026K3 = 1;

    /* renamed from: L3 */
    public static final int f66027L3 = 2;

    /* renamed from: M3 */
    public static final int f66028M3 = 6;

    /* renamed from: N3 */
    public static final int f66029N3 = 13;

    /* renamed from: O3 */
    public static final int f66030O3 = 65285;

    /* renamed from: P3 */
    public static final int f66031P3 = 14;

    /* renamed from: Q3 */
    public static final int f66032Q3 = 12;

    /* renamed from: R3 */
    public static final int f66033R3 = 15;

    /* renamed from: S3 */
    public static final int f66034S3 = 1;

    /* renamed from: T3 */
    public static final int f66035T3 = 3;

    /* renamed from: U3 */
    public static final int f66036U3 = 3;

    /* renamed from: V3 */
    public static final int f66037V3 = 65301;

    /* renamed from: W3 */
    public static final int f66038W3 = 2000;

    /* renamed from: X3 */
    public static final long f66039X3 = 30000;

    /* renamed from: Y3 */
    public static final int f66040Y3 = 20;

    /* renamed from: Z3 */
    public static final int f66041Z3 = 1080;

    /* renamed from: a4 */
    public static final int f66042a4 = 720;

    /* renamed from: b4 */
    public static final int f66043b4 = 65315;

    /* renamed from: c4 */
    public static ArrayList<RecommendNote> f66044c4 = new ArrayList<>();

    /* renamed from: d4 */
    public static final String f66045d4 = "_Note";

    /* renamed from: w3 */
    public static final String f66046w3 = "openNote";

    /* renamed from: x3 */
    public static final String f66047x3 = "openNote2";

    /* renamed from: y3 */
    public static final int f66048y3 = 65281;

    /* renamed from: z3 */
    public static final int f66049z3 = 65282;

    /* renamed from: A */
    public boolean f66050A;

    /* renamed from: A1 */
    public int[] f66051A1;

    /* renamed from: A2 */
    public String f66052A2;

    /* renamed from: B */
    public int f66053B;

    /* renamed from: B1 */
    public PowerfulRecyclerView f66054B1;

    /* renamed from: B2 */
    public String f66055B2;

    /* renamed from: C */
    public int f66056C;

    /* renamed from: C0 */
    public int f66057C0;

    /* renamed from: C1 */
    public NoteDetailAdapter f66058C1;

    /* renamed from: C2 */
    public String f66059C2;

    /* renamed from: D */
    public boolean f66060D;

    /* renamed from: D1 */
    public NoteDetailHeaderView f66061D1;

    /* renamed from: D2 */
    public int f66062D2;

    /* renamed from: E */
    public boolean f66063E;

    /* renamed from: E1 */
    public NoteDetailWebView f66064E1;

    /* renamed from: F */
    public NoteReplyOrder f66066F;

    /* renamed from: F1 */
    public NoteDetailRefreshLayout f66067F1;

    /* renamed from: G1 */
    public C18970a f66070G1;

    /* renamed from: H */
    public boolean f66072H;

    /* renamed from: H1 */
    public PopupWindow f66073H1;

    /* renamed from: H2 */
    public NoteVoicePlayView f66074H2;

    /* renamed from: I */
    public boolean f66075I;

    /* renamed from: I2 */
    public WindowManager f66077I2;

    /* renamed from: J */
    public TopicReply f66078J;

    /* renamed from: J1 */
    public String f66079J1;

    /* renamed from: J2 */
    public WindowManager.LayoutParams f66080J2;

    /* renamed from: K */
    public boolean f66081K;

    /* renamed from: K1 */
    public C18548p f66082K1;

    /* renamed from: L */
    public boolean f66084L;

    /* renamed from: L1 */
    public int f66085L1;

    /* renamed from: M */
    public C17337i f66087M;

    /* renamed from: M1 */
    public String f66088M1;

    /* renamed from: M2 */
    public ViewOnClickListenerC18541n0 f66089M2;

    /* renamed from: N */
    public C17334f f66090N;

    /* renamed from: O */
    public View f66093O;

    /* renamed from: O1 */
    public CToolbar f66094O1;

    /* renamed from: P */
    public TextView f66096P;

    /* renamed from: P1 */
    public ActionView f66098P1;

    /* renamed from: Q */
    public Button f66100Q;

    /* renamed from: Q1 */
    public ActionView f66101Q1;

    /* renamed from: Q2 */
    public ArrayList<NoteInfo> f66102Q2;

    /* renamed from: R */
    public Button f66103R;

    /* renamed from: R1 */
    public ActionView f66104R1;

    /* renamed from: R2 */
    public int f66105R2;

    /* renamed from: S */
    public ImageView f66106S;

    /* renamed from: S1 */
    public AppCompatTextView f66107S1;

    /* renamed from: T */
    public TextView f66109T;

    /* renamed from: T1 */
    public String f66110T1;

    /* renamed from: U */
    public C14146h f66112U;

    /* renamed from: U1 */
    public LessonPlan f66113U1;

    /* renamed from: U2 */
    public C17381o f66114U2;

    /* renamed from: V */
    public String f66115V;

    /* renamed from: V1 */
    public RelativeLayout f66117V1;

    /* renamed from: V2 */
    public C18553q0.c f66118V2;

    /* renamed from: W */
    public String f66119W;

    /* renamed from: W1 */
    public TextView f66121W1;

    /* renamed from: W2 */
    public C18585c f66122W2;

    /* renamed from: X1 */
    public View f66125X1;

    /* renamed from: Y */
    public TextView f66127Y;

    /* renamed from: Y0 */
    public ImageView f66128Y0;

    /* renamed from: Y1 */
    public View f66129Y1;

    /* renamed from: Z0 */
    public String f66132Z0;

    /* renamed from: Z1 */
    public NoteReplyEditorFragment f66133Z1;

    /* renamed from: a0 */
    public C8784t2 f66135a0;

    /* renamed from: a1 */
    public String f66136a1;

    /* renamed from: a2 */
    public View f66137a2;

    /* renamed from: b0 */
    public int f66139b0;

    /* renamed from: b1 */
    public C16694s1 f66140b1;

    /* renamed from: b2 */
    public TextView f66141b2;

    /* renamed from: c0 */
    public long f66143c0;

    /* renamed from: c2 */
    public int f66145c2;

    /* renamed from: c3 */
    public boolean f66146c3;

    /* renamed from: d1 */
    public Button f66147d1;

    /* renamed from: d2 */
    public FrameLayout f66148d2;

    /* renamed from: d3 */
    public boolean f66149d3;

    /* renamed from: e2 */
    public float f66151e2;

    /* renamed from: e3 */
    public boolean f66152e3;

    /* renamed from: f2 */
    public float f66154f2;

    /* renamed from: f3 */
    public AttDomHelper f66155f3;

    /* renamed from: g2 */
    public float f66157g2;

    /* renamed from: h2 */
    public float f66160h2;

    /* renamed from: i */
    public Activity f66162i;

    /* renamed from: i2 */
    public AttachmentVideoView f66164i2;

    /* renamed from: j */
    public LoaderManager f66166j;

    /* renamed from: j1 */
    public String f66167j1;

    /* renamed from: j2 */
    public boolean f66168j2;

    /* renamed from: j3 */
    public C21127j f66169j3;

    /* renamed from: k */
    public Bundle f66170k;

    /* renamed from: k2 */
    public Attachment f66172k2;

    /* renamed from: l */
    public NoteInfo f66174l;

    /* renamed from: l2 */
    public TextView f66176l2;

    /* renamed from: m */
    public String f66178m;

    /* renamed from: n */
    public String f66182n;

    /* renamed from: n1 */
    public ScreenCastController f66183n1;

    /* renamed from: n2 */
    public NoteHeadInfo f66184n2;

    /* renamed from: o1 */
    public C7988k0 f66187o1;

    /* renamed from: o2 */
    public View f66188o2;

    /* renamed from: p */
    public List<Parcelable> f66190p;

    /* renamed from: p2 */
    public View f66192p2;

    /* renamed from: q */
    public List<TopicReply> f66194q;

    /* renamed from: q1 */
    public C7694k f66195q1;

    /* renamed from: r */
    public View f66198r;

    /* renamed from: r2 */
    public RecommendData4Note f66200r2;

    /* renamed from: s */
    public View f66202s;

    /* renamed from: s2 */
    public boolean f66204s2;

    /* renamed from: t */
    public TextView f66206t;

    /* renamed from: t1 */
    public String f66207t1;

    /* renamed from: t2 */
    public C17377s f66208t2;

    /* renamed from: u */
    public View f66210u;

    /* renamed from: u1 */
    public String f66211u1;

    /* renamed from: v */
    public RelativeLayout f66214v;

    /* renamed from: v1 */
    public int f66215v1;

    /* renamed from: v2 */
    public int f66216v2;

    /* renamed from: w */
    public int f66218w;

    /* renamed from: w1 */
    public int f66219w1;

    /* renamed from: w2 */
    public int f66220w2;

    /* renamed from: x */
    public InputMethodManager f66221x;

    /* renamed from: x1 */
    public String f66222x1;

    /* renamed from: x2 */
    public int f66223x2;

    /* renamed from: y */
    public TopicReply f66224y;

    /* renamed from: y1 */
    public String f66225y1;

    /* renamed from: y2 */
    public String f66226y2;

    /* renamed from: z */
    public String f66227z;

    /* renamed from: z1 */
    public TeachPlanData f66228z1;

    /* renamed from: z2 */
    public String f66229z2;

    /* renamed from: o */
    public Handler f66186o = new HandlerC33023b(this);

    /* renamed from: G */
    public ArrayList<AlbumItem> f66069G = new ArrayList<>();

    /* renamed from: X */
    public boolean f66123X = false;

    /* renamed from: Z */
    public ViewOnClickListenerC18351c3 f66131Z = new ViewOnClickListenerC18351c3(this, null);

    /* renamed from: P0 */
    public boolean f66097P0 = false;

    /* renamed from: V0 */
    public boolean f66116V0 = false;

    /* renamed from: W0 */
    public boolean f66120W0 = false;

    /* renamed from: X0 */
    public boolean f66124X0 = false;

    /* renamed from: c1 */
    public C18366f3 f66144c1 = new C18366f3();

    /* renamed from: e1 */
    public boolean f66150e1 = false;

    /* renamed from: f1 */
    public Intent f66153f1 = new Intent();

    /* renamed from: g1 */
    public boolean f66156g1 = false;

    /* renamed from: h1 */
    public boolean f66159h1 = true;

    /* renamed from: i1 */
    public int f66163i1 = 0;

    /* renamed from: k1 */
    public boolean f66171k1 = false;

    /* renamed from: l1 */
    public int f66175l1 = 1;

    /* renamed from: m1 */
    public boolean f66179m1 = false;

    /* renamed from: p1 */
    public boolean f66191p1 = false;

    /* renamed from: r1 */
    public String f66199r1 = null;

    /* renamed from: s1 */
    public long f66203s1 = 0;

    /* renamed from: I1 */
    public int f66076I1 = 0;

    /* renamed from: N1 */
    public boolean f66091N1 = true;

    /* renamed from: m2 */
    public ArrayList<Long> f66180m2 = new ArrayList<>();

    /* renamed from: q2 */
    public int f66196q2 = 0;

    /* renamed from: u2 */
    public String f66212u2 = "";

    /* renamed from: E2 */
    public String f66065E2 = "note_reply";

    /* renamed from: F2 */
    public boolean f66068F2 = false;

    /* renamed from: G2 */
    public String f66071G2 = "";

    /* renamed from: K2 */
    public int f66083K2 = -1;

    /* renamed from: L2 */
    public int f66086L2 = -1;

    /* renamed from: N2 */
    public boolean f66092N2 = false;

    /* renamed from: O2 */
    public boolean f66095O2 = false;

    /* renamed from: P2 */
    public boolean f66099P2 = false;

    /* renamed from: S2 */
    public boolean f66108S2 = true;

    /* renamed from: T2 */
    public boolean f66111T2 = true;

    /* renamed from: X2 */
    public String f66126X2 = "";

    /* renamed from: Y2 */
    public C8162a.d f66130Y2 = new C18384j1();

    /* renamed from: Z2 */
    public CToolbar.InterfaceC8173c f66134Z2 = new C18429u1();

    /* renamed from: a3 */
    public final InterfaceC6376m f66138a3 = new C18423t();

    /* renamed from: b3 */
    public final InterfaceC6418t f66142b3 = new C18427u();

    /* renamed from: g3 */
    public AttDomView.InterfaceC25091d f66158g3 = new C18359e1();

    /* renamed from: h3 */
    public AttDomView.InterfaceC25090c f66161h3 = new C18364f1();

    /* renamed from: i3 */
    public AttVideoDomView.InterfaceC25094c f66165i3 = new C18369g1();

    /* renamed from: k3 */
    public boolean f66173k3 = false;

    /* renamed from: l3 */
    public boolean f66177l3 = true;

    /* renamed from: m3 */
    public int f66181m3 = -1;

    /* renamed from: n3 */
    public ViewTreeObserver.OnGlobalLayoutListener f66185n3 = new ViewTreeObserverOnGlobalLayoutListenerC18385j2();

    /* renamed from: o3 */
    public C17356k f66189o3 = new C18410p2();

    /* renamed from: p3 */
    public boolean f66193p3 = false;

    /* renamed from: q3 */
    public boolean f66197q3 = false;

    /* renamed from: r3 */
    public boolean f66201r3 = false;

    /* renamed from: s3 */
    public InterfaceC8101b f66205s3 = new C18347c();

    /* renamed from: t3 */
    public InterfaceC24745b f66209t3 = new C18352d();

    /* renamed from: u3 */
    public long f66213u3 = -1;

    /* renamed from: v3 */
    public AttachmentVideoView.InterfaceC20386i f66217v3 = new C18362f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$a */
    public class C18337a implements InterfaceC40498c<List<TopicImage>> {

        /* renamed from: a */
        public final /* synthetic */ List f66230a;

        public C18337a(final List val$list_image) {
            this.f66230a = val$list_image;
        }

        /* renamed from: a */
        public List<TopicImage> m72272a() {
            NoteImage noteImageM163669p;
            File file;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f66230a.size(); i11++) {
                String strReplaceFirst = (String) this.f66230a.get(i11);
                if (!C26117w.m106867s(strReplaceFirst)) {
                    if (strReplaceFirst.startsWith("http")) {
                        String strM98171b = ImageUrlBuilder.m98169l(strReplaceFirst).m98176g().m98171b();
                        if (!C26117w.m106867s(strM98171b)) {
                            noteImageM163669p = C40302u.m163653k(ShowNoteFragmentNew2.this.getActivity()).m163671r(strM98171b);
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
                        noteImageM163669p = C40302u.m163653k(ShowNoteFragmentNew2.this.getActivity()).m163669p(strReplaceFirst);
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
            ShowNoteFragmentNew2.this.m72130zf(arrayList);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<TopicImage> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<TopicImage> listM72272a = m72272a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM72272a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$a0 */
    public class C18338a0 implements Observer<C32518b<RecommendResponse4Note>> {
        public C18338a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<RecommendResponse4Note> tDataListApiResponse) {
            RecommendResponse4Note recommendResponse4Note;
            RecommendData4Note data;
            if (tDataListApiResponse.m132376g() && (recommendResponse4Note = tDataListApiResponse.f125855c) != null && recommendResponse4Note.isStatus() && recommendResponse4Note.getData() != null && (data = recommendResponse4Note.getData()) != null) {
                ShowNoteFragmentNew2.this.f66200r2 = data;
                ShowNoteFragmentNew2.this.m72170Rc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$a1 */
    public class C18339a1 implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ boolean f66233a;

        /* renamed from: b */
        public final /* synthetic */ boolean f66234b;

        /* renamed from: c */
        public final /* synthetic */ NoteInfo f66235c;

        public C18339a1(final boolean val$isLocal, final boolean val$isPreload, final NoteInfo val$note) {
            this.f66233a = val$isLocal;
            this.f66234b = val$isPreload;
            this.f66235c = val$note;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            if (C26119y.m106919e0(ShowNoteFragmentNew2.this.getContext()) || ShowNoteFragmentNew2.this.f66064E1 == null) {
                return;
            }
            ShowNoteFragmentNew2.this.f66171k1 = this.f66233a;
            ShowNoteFragmentNew2.this.f66068F2 = this.f66234b;
            if (!this.f66233a) {
                ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
                showNoteFragmentNew2.m72207df(showNoteFragmentNew2.f66092N2);
            }
            ShowNoteFragmentNew2.this.m72246qf("----------setNoteBody()---------onComplete===");
            ShowNoteFragmentNew2 showNoteFragmentNew22 = ShowNoteFragmentNew2.this;
            showNoteFragmentNew22.m72193Yd(showNoteFragmentNew22.f66171k1, true, this.f66234b);
            if (this.f66234b) {
                ShowNoteFragmentNew2.this.m72136Cd(this.f66235c.getVersion());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$a2 */
    public class RunnableC18340a2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18340a2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ShowNoteFragmentNew2.this.f66054B1.canScrollVertically(1) && !ShowNoteFragmentNew2.this.f66054B1.canScrollVertically(-1)) {
                ShowNoteFragmentNew2.this.f66058C1.m18563Q0(true);
            } else {
                ShowNoteFragmentNew2.this.f66058C1.m18563Q0(false);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$a3 */
    public class C18341a3 implements InterfaceC40499d<List<TopicImage>> {

        /* renamed from: a */
        public final /* synthetic */ int f66237a;

        public C18341a3(final int val$pos) {
            this.f66237a = val$pos;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<TopicImage> topicImages) {
            if (topicImages == null || topicImages.isEmpty()) {
                return;
            }
            TopicImageViewerActivity.m60138J5(ShowNoteFragmentNew2.this, topicImages, this.f66237a, true, 65315);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$b */
    public class C18342b implements Observer<Note> {
        public C18342b() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$b0 */
    public class C18343b0 implements Observer<TData<NoteInfo>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<NoteInfo> data) {
            if (data == null || data.getResult() != 1 || data.getData() == null) {
                ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
                showNoteFragmentNew2.m72225jf(showNoteFragmentNew2.f66178m, false);
                ShowNoteFragmentNew2.this.m72136Cd(0);
            } else {
                ShowNoteFragmentNew2 showNoteFragmentNew22 = ShowNoteFragmentNew2.this;
                showNoteFragmentNew22.m72225jf(showNoteFragmentNew22.f66178m, true);
                ShowNoteFragmentNew2.this.m72200ae(data, true, false);
            }
        }

        public C18343b0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$b1 */
    public class C18344b1 implements InterfaceC40498c<Void> {
        public C18344b1() {
        }

        /* renamed from: a */
        public Void m72278a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ShowNoteFragmentNew2.this.f66174l == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            if (ShowNoteFragmentNew2.this.f66228z1 == null && ShowNoteFragmentNew2.this.f66113U1 == null) {
                if (!C26117w.m106852d(ShowNoteFragmentNew2.this.f66174l.getCreaterId(), AccountManager.m97946E().m97969F().getUid()) && !C26117w.m106852d(ShowNoteFragmentNew2.this.f66174l.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                    if (ShowNoteFragmentNew2.this.f66174l.getEditorData() != null) {
                        String strM29094h = C7684a.m29093o(ShowNoteFragmentNew2.this.getContext()).m29094h(ShowNoteFragmentNew2.this.f66174l.getEditorData(), ShowNoteFragmentNew2.this.f66174l.getEditorData().getContent());
                        if (!C26117w.m106867s(strM29094h)) {
                            ShowNoteFragmentNew2.this.f66174l.getEditorData().setContent(strM29094h);
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                if (ShowNoteFragmentNew2.this.f66174l.getEditorData() != null) {
                    String strM29096j = C7684a.m29093o(ShowNoteFragmentNew2.this.getContext()).m29096j(ShowNoteFragmentNew2.this.f66174l.getEditorData());
                    if (!C26117w.m106867s(strM29096j)) {
                        ShowNoteFragmentNew2.this.f66174l.getEditorData().setContent(strM29096j);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM72278a = m72278a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM72278a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$b2 */
    public class RunnableC18345b2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        public RunnableC18345b2(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoteFragmentNew2.this.f66054B1.scrollToPosition(this.val$position + 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$b3 */
    public class C18346b3 extends RecyclerView.OnScrollListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (scrollState != 0) {
                if (ShowNoteFragmentNew2.this.f66073H1 == null || !ShowNoteFragmentNew2.this.f66073H1.isShowing()) {
                    return;
                }
                ShowNoteFragmentNew2.this.f66073H1.dismiss();
                return;
            }
            RecyclerView.LayoutManager layoutManager = ShowNoteFragmentNew2.this.f66054B1.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() : layoutManager instanceof StaggeredGridLayoutManager ? ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(null)[0] : 0) >= 50) {
                ShowNoteFragmentNew2.this.f66128Y0.setVisibility(0);
            } else {
                ShowNoteFragmentNew2.this.f66128Y0.setVisibility(8);
            }
        }

        public C18346b3() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView view, int dx2, int dy2) {
            ShowNoteFragmentNew2.this.f66203s1 = System.currentTimeMillis();
            ShowNoteFragmentNew2.this.f66076I1 += dy2;
            ShowNoteFragmentNew2.this.m72094sf();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$c */
    public class C18347c implements InterfaceC8101b {
        public C18347c() {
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
                    if (!ShowNoteFragmentNew2.this.f66201r3) {
                        ShowNoteFragmentNew2.this.f66197q3 = true;
                    }
                    String strOptString = jSONObject2.optString("classId");
                    if (!ShowNoteFragmentNew2.this.f66201r3) {
                        ShowNoteFragmentNew2.this.f66177l3 = true;
                        if (ShowNoteFragmentNew2.this.f66197q3) {
                            ShowNoteFragmentNew2.this.f66173k3 = true;
                            ShowNoteFragmentNew2.this.f66177l3 = false;
                        }
                    }
                    if (!C26117w.m106867s(strOptString)) {
                        ShowNoteFragmentNew2.this.f66211u1 = strOptString;
                        ShowNoteFragmentNew2.this.f66187o1.m30287c2(ShowNoteFragmentNew2.this.f66211u1);
                    }
                    if (ShowNoteFragmentNew2.this.f66201r3) {
                        ShowNoteFragmentNew2.this.m72089rf();
                        ShowNoteFragmentNew2.this.f66201r3 = false;
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$c0 */
    public class C18348c0 implements InterfaceC40498c<Note> {
        public C18348c0() {
        }

        /* renamed from: a */
        public Note m72279a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26117w.m106867s(ShowNoteFragmentNew2.this.f66225y1) && C26117w.m106867s(ShowNoteFragmentNew2.this.f66110T1) && C26117w.m106867s(ShowNoteFragmentNew2.this.f66229z2)) {
                Note noteM67335w = ShowNoteFragmentNew2.this.f66087M.m67335w(ShowNoteFragmentNew2.this.f66178m);
                if (noteM67335w != null && noteM67335w.getEditStatus() != 2) {
                    ShowNoteFragmentNew2.this.f66150e1 = true;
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
            Note noteM72279a = m72279a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM72279a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$c1 */
    public class C18349c1 extends C34979o {

        /* renamed from: d */
        public final /* synthetic */ boolean f66245d;

        public C18349c1(final boolean val$isLocal) {
            this.f66245d = val$isLocal;
        }

        @Override // android.webkit.WebViewClient
        @Nullable
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            WebResourceResponse webResourceResponseM138918j = C34978n.m138918j(ShowNoteFragmentNew2.this, view, request);
            return webResourceResponseM138918j != null ? webResourceResponseM138918j : super.shouldInterceptRequest(view, request);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            if (ShowNoteFragmentNew2.this.f66061D1 != null) {
                ShowNoteFragmentNew2.this.f66061D1.getPreloadWebView().m4664J(true);
            }
            ShowNoteFragmentNew2.this.m72246qf("----------onPageFinished---------isLocal===" + this.f66245d + "--------isPreload===" + ShowNoteFragmentNew2.this.f66068F2);
            C16351k.m63142c("openNote", "html模板加载完成");
            ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
            showNoteFragmentNew2.m72212fe(this.f66245d, true, showNoteFragmentNew2.f66068F2);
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

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (C26117w.m106867s(url)) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            if (url.startsWith("www.")) {
                url = "http://" + url;
            }
            String scheme = Uri.parse(url).getScheme();
            if (url.startsWith("tel:")) {
                ShowNoteFragmentNew2.this.m72210eg(url);
                return true;
            }
            if (url.startsWith(MailTo.MAILTO_SCHEME) || (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme) && !"ftp".equalsIgnoreCase(scheme))) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            C22799v0.m91519a(ShowNoteFragmentNew2.this.f66162i, url);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$c2 */
    public class C18350c2 implements Observer<C32518b<TData<CloudDiskFile1>>> {
        public C18350c2() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<CloudDiskFile1>> apiResponse) {
            if (C26119y.m106919e0(ShowNoteFragmentNew2.this.f66162i)) {
                return;
            }
            if (apiResponse.m132375f()) {
                ShowNoteFragmentNew2.this.f66198r.setVisibility(0);
                return;
            }
            if (!apiResponse.m132376g()) {
                if (apiResponse.m132373d()) {
                    ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
                    C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, "导出失败").m23623s();
                    return;
                }
                return;
            }
            ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
            TData<CloudDiskFile1> tData = apiResponse.f125855c;
            if (tData == null) {
                C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, "导出失败").m23623s();
                return;
            }
            if (tData.getResult() != 1) {
                C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, tData.getErrorMsg()).m23623s();
                return;
            }
            CloudDiskFile1 data = tData.getData();
            if (data == null) {
                C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, "导出失败").m23623s();
                return;
            }
            if (C26117w.m106852d(data.getPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                data.setPuid("");
            }
            ShowNoteFragmentNew2.this.m72172Sd(data);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$c3 */
    public final class ViewOnClickListenerC18351c3 implements View.OnClickListener {
        public ViewOnClickListenerC18351c3() {
        }

        public /* synthetic */ ViewOnClickListenerC18351c3(ShowNoteFragmentNew2 showNoteFragmentNew2, C18415r c18415r) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                ShowNoteFragmentNew2.this.f66162i.onBackPressed();
            } else if (id2 == C8207R.id.viewReload) {
                ShowNoteFragmentNew2.this.f66202s.setVisibility(8);
                ShowNoteFragmentNew2.this.m72250se();
            } else if (id2 != C8207R.id.btnPraise && v11 != ShowNoteFragmentNew2.this.f66100Q) {
                if (id2 == C8207R.id.rlTakePhoto) {
                    ShowNoteFragmentNew2.this.m72047ig();
                } else if (v11 == ShowNoteFragmentNew2.this.f66103R) {
                    ShowNoteFragmentNew2.this.m72160Mf();
                } else if (v11 == ShowNoteFragmentNew2.this.f66096P) {
                    ShowNoteFragmentNew2.this.m72176Td(-1);
                } else if (id2 == C8207R.id.btnSelectImage) {
                    ShowNoteFragmentNew2.this.m72179Ud(1, -1);
                } else if (id2 == C8207R.id.rlLoadAll) {
                    ShowNoteFragmentNew2.this.m72070oe();
                } else if (v11 == ShowNoteFragmentNew2.this.f66107S1) {
                    if (ShowNoteFragmentNew2.this.f66053B != C10883e.f36858h0 && ShowNoteFragmentNew2.this.f66053B != C10883e.f36856g0 && ShowNoteFragmentNew2.this.f66053B != C10883e.f36860i0 && ShowNoteFragmentNew2.this.f66053B != C10883e.f36891y) {
                        if (ShowNoteFragmentNew2.this.f66099P2) {
                            if (ShowNoteFragmentNew2.this.f66174l != null && ShowNoteFragmentNew2.this.f66174l.getParent() != null && ShowNoteFragmentNew2.this.f66174l.getParent().getCategory() == 5) {
                                ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
                                showNoteFragmentNew2.m72161Ne(showNoteFragmentNew2.f66174l.getParent());
                                NBSActionInstrumentation.onClickEventExit();
                                return;
                            }
                            ShowNoteFragmentNew2 showNoteFragmentNew22 = ShowNoteFragmentNew2.this;
                            showNoteFragmentNew22.m72173Se(showNoteFragmentNew22.f66115V, ShowNoteFragmentNew2.this.f66119W);
                        }
                    } else {
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                } else if (v11 == ShowNoteFragmentNew2.this.f66147d1) {
                    ShowNoteFragmentNew2.this.m72179Ud(3, -1);
                } else if (id2 == C8207R.id.mission_control) {
                    if (ShowNoteFragmentNew2.this.f66181m3 == 1) {
                        ShowNoteFragmentNew2.this.f66201r3 = false;
                        ShowNoteFragmentNew2.this.m71970Pf();
                    } else {
                        ShowNoteFragmentNew2.this.m72089rf();
                    }
                } else if (id2 == C8207R.id.reply_bg) {
                    ShowNoteFragmentNew2.this.m72204cd();
                }
            } else {
                ShowNoteFragmentNew2.this.m72194Ye();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$d */
    public class C18352d implements InterfaceC24745b {
        public C18352d() {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24745b
        /* renamed from: a */
        public void mo25595a(int state) {
            ShowNoteFragmentNew2.this.f66181m3 = state;
            ShowNoteFragmentNew2.this.m72017bf();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$d0 */
    public class C18353d0 implements Observer<C32518b<TData<LessonPlan>>> {
        public C18353d0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<LessonPlan>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    if (!C26119y.m106919e0(ShowNoteFragmentNew2.this.f66162i)) {
                        if (ShowNoteFragmentNew2.this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                            ShowNoteFragmentNew2.this.f66067F1.m74360p();
                        }
                        ShowNoteFragmentNew2.this.f66058C1.m18557O0();
                        TData<LessonPlan> tData = apiResponse.f125855c;
                        String str = "教案加载失败了";
                        if (tData != null) {
                            if (tData.getResult() == 1) {
                                ShowNoteFragmentNew2.this.f66113U1 = tData.getData();
                                ShowNoteFragmentNew2.this.m72138Cf(null, false, false);
                                return;
                            }
                            ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
                            ShowNoteFragmentNew2.this.f66202s.setVisibility(0);
                            String errorMsg = tData.getErrorMsg();
                            if (!C26117w.m106865q(errorMsg)) {
                                str = errorMsg;
                            }
                            C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, str).m23623s();
                            if (ShowNoteFragmentNew2.this.f66097P0) {
                                ShowNoteFragmentNew2.this.f66097P0 = false;
                                return;
                            }
                            return;
                        }
                        C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, "教案加载失败了").m23623s();
                        if (ShowNoteFragmentNew2.this.f66097P0) {
                            ShowNoteFragmentNew2.this.f66097P0 = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (apiResponse.m132373d()) {
                    if (ShowNoteFragmentNew2.this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                        ShowNoteFragmentNew2.this.f66067F1.m74360p();
                    }
                    ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
                    ShowNoteFragmentNew2.this.f66058C1.m18557O0();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$d1 */
    public class C18354d1 implements ValueCallback<String> {

        /* renamed from: a */
        public final /* synthetic */ boolean f66251a;

        /* renamed from: b */
        public final /* synthetic */ boolean f66252b;

        /* renamed from: c */
        public final /* synthetic */ boolean f66253c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$d1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C18354d1 c18354d1 = C18354d1.this;
                ShowNoteFragmentNew2.this.m72141Df(c18354d1.f66253c, c18354d1.f66252b);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18354d1(final boolean val$updateContent, final boolean val$isPreload, final boolean val$isLocal) {
            this.f66251a = val$updateContent;
            this.f66252b = val$isPreload;
            this.f66253c = val$isLocal;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String s11) {
            if (this.f66251a) {
                ShowNoteFragmentNew2.this.m72124yd();
            }
            if (this.f66252b) {
                ShowNoteFragmentNew2.this.m72246qf("----------insertNoteContent---------笔记正文插入完成");
                C16351k.m63142c("openNote", "笔记正文插入完成");
                C16351k.m63143d("openNote");
            }
            ShowNoteFragmentNew2.this.f66186o.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$d2 */
    public class DialogInterfaceOnClickListenerC18355d2 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18355d2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew2.this.f66177l3 = true;
            ShowNoteFragmentNew2.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$d3 */
    public class C18356d3 implements LoaderManager.LoaderCallbacks<TData<NoteInfo>> {
        public C18356d3() {
        }

        public /* synthetic */ C18356d3(ShowNoteFragmentNew2 showNoteFragmentNew2, C18415r c18415r) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<NoteInfo>> tDataLoader, TData<NoteInfo> data) {
            ShowNoteFragmentNew2.this.f66166j.destroyLoader(15);
            ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
            if (C26119y.m106919e0(ShowNoteFragmentNew2.this.f66162i)) {
                return;
            }
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106867s(errorMsg)) {
                    errorMsg = "删除失败,请稍后重试！";
                }
                C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, errorMsg).m23623s();
                return;
            }
            if (C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), ShowNoteFragmentNew2.this.f66174l.getCreaterId()) || C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), ShowNoteFragmentNew2.this.f66174l.getCreaterPuid())) {
                C17337i.m67293t(ShowNoteFragmentNew2.this.getContext()).m67307R(ShowNoteFragmentNew2.this.f66174l);
            }
            ShowNoteFragmentNew2.this.m72223jd();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<NoteInfo>> onCreateLoader(int i11, Bundle args) {
            if (i11 == 15) {
                return new NoteLoader(ShowNoteFragmentNew2.this.f66162i, args, NoteInfo.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<NoteInfo>> tDataLoader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$e */
    public class C18357e implements C20397k.f {

        /* renamed from: a */
        public final /* synthetic */ AttNoteVideo f66257a;

        public C18357e(final AttNoteVideo val$noteVideo) {
            this.f66257a = val$noteVideo;
        }

        @Override // com.chaoxing.mobile.player.attachment.C20397k.f
        /* renamed from: a */
        public void mo71855a(String path, CloudObject cloudFile) {
            if (cloudFile == null) {
                return;
            }
            cloudFile.setScreenshot(this.f66257a.getCoverUrl());
            ShowNoteFragmentNew2.this.f66164i2.setVisibility(0);
            ShowNoteFragmentNew2.this.f66164i2.setVideoListener(ShowNoteFragmentNew2.this.f66217v3);
            ShowNoteFragmentNew2.this.f66164i2.m80725o(ShowNoteFragmentNew2.this.getActivity(), cloudFile, this.f66257a.getFileTitle());
        }

        @Override // com.chaoxing.mobile.player.attachment.C20397k.f
        public void onError() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$e0 */
    public class C18358e0 implements InterfaceC40499d<TData<TeachPlanData>> {
        public C18358e0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<TeachPlanData> data) {
            if (C26119y.m106919e0(ShowNoteFragmentNew2.this.f66162i)) {
                return;
            }
            if (ShowNoteFragmentNew2.this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                ShowNoteFragmentNew2.this.f66067F1.m74360p();
            }
            ShowNoteFragmentNew2.this.f66058C1.m18557O0();
            if (data == null) {
                ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
                return;
            }
            if (data.getResult() == 1) {
                ShowNoteFragmentNew2.this.f66228z1 = data.getData();
                ShowNoteFragmentNew2.this.m72138Cf(null, false, false);
                return;
            }
            ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
            ShowNoteFragmentNew2.this.f66202s.setVisibility(0);
            String errorMsg = data.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "教案加载失败了";
            }
            C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, errorMsg).m23623s();
            if (ShowNoteFragmentNew2.this.f66097P0) {
                ShowNoteFragmentNew2.this.f66097P0 = false;
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            if (C26119y.m106919e0(ShowNoteFragmentNew2.this.f66162i)) {
                return;
            }
            if (ShowNoteFragmentNew2.this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                ShowNoteFragmentNew2.this.f66067F1.m74360p();
            }
            ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
            ShowNoteFragmentNew2.this.f66202s.setVisibility(0);
            String message = throwable.getMessage();
            if (C26117w.m106865q(message)) {
                message = "教案加载失败了";
            }
            C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, message).m23623s();
            if (ShowNoteFragmentNew2.this.f66097P0) {
                ShowNoteFragmentNew2.this.f66097P0 = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$e1 */
    public class C18359e1 implements AttDomView.InterfaceC25091d {
        public C18359e1() {
        }

        @Override // com.chaoxing.webkit.layer.view.AttDomView.InterfaceC25091d
        /* renamed from: a */
        public boolean mo71864a(Attachment attachment) {
            return ShowNoteFragmentNew2.this.m72190Xd(attachment);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$e2 */
    public class DialogInterfaceOnClickListenerC18360e2 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18360e2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew2.this.f66177l3 = true;
            ShowNoteFragmentNew2.this.f66173k3 = false;
            ShowNoteFragmentNew2.this.m72159Me();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$e3 */
    public class C18361e3 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public TopicReply f66262a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 6) {
                return new DepDataLoader(ShowNoteFragmentNew2.this.f66162i, args, String.class);
            }
            return null;
        }

        public C18361e3(TopicReply reply) {
            this.f66262a = reply;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            ShowNoteFragmentNew2.this.f66166j.destroyLoader(6);
            ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，回复删除失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, errorMsg).m23623s();
                return;
            }
            C14183l.m54785a().m54786b();
            C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, data.getMsg()).m23623s();
            for (int i11 = 0; i11 < ShowNoteFragmentNew2.this.f66194q.size() + ShowNoteFragmentNew2.this.m71991Uc(); i11++) {
                TopicReply topicReply = (TopicReply) ShowNoteFragmentNew2.this.f66194q.get(i11);
                if (topicReply.getId() == this.f66262a.getId()) {
                    ShowNoteFragmentNew2.this.f66194q.remove(i11);
                    if (ShowNoteFragmentNew2.this.f66174l != null && ShowNoteFragmentNew2.this.f66174l.getReply_count() > 0) {
                        ShowNoteFragmentNew2.this.f66174l.setReply_count(ShowNoteFragmentNew2.this.f66174l.getReply_count() - 1);
                        ShowNoteFragmentNew2.this.f66174l.delS_replycount(1);
                    }
                    ShowNoteFragmentNew2.m72016bc(ShowNoteFragmentNew2.this);
                    ShowNoteFragmentNew2.this.m72262wg();
                    EventBus.getDefault().post(new C32626x(ShowNoteFragmentNew2.this.f66174l, true));
                    return;
                }
                for (int i12 = 0; topicReply.getSecond_data() != null && i12 < topicReply.getSecond_data().size(); i12++) {
                    if (topicReply.getSecond_data().get(i12).getId() == this.f66262a.getId()) {
                        topicReply.getSecond_data().remove(i12);
                        ShowNoteFragmentNew2.this.m72262wg();
                        EventBus.getDefault().post(new C32626x(ShowNoteFragmentNew2.this.f66174l, true));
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
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$f */
    public class C18362f implements AttachmentVideoView.InterfaceC20386i {
        public C18362f() {
        }

        @Override // com.chaoxing.mobile.player.attachment.AttachmentVideoView.InterfaceC20386i
        /* renamed from: a */
        public void mo71862a() {
            ArrayList<Attachment> attachment;
            if (ShowNoteFragmentNew2.this.f66174l == null || (attachment = ShowNoteFragmentNew2.this.f66174l.getAttachment()) == null || attachment.isEmpty()) {
                return;
            }
            for (int size = attachment.size(); size > 0; size--) {
                Attachment attachment2 = attachment.get(size - 1);
                if (attachment2.getAttachmentType() == 51) {
                    ShowNoteFragmentNew2.this.m72184Ve(attachment2);
                }
            }
        }

        @Override // com.chaoxing.mobile.player.attachment.AttachmentVideoView.InterfaceC20386i
        public void onProgress(long curTime, long duration) {
            ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
            long j11 = curTime / 1000;
            if (showNoteFragmentNew2.f66213u3 == j11) {
                return;
            }
            showNoteFragmentNew2.f66213u3 = j11;
            if (showNoteFragmentNew2.f66180m2 == null || ShowNoteFragmentNew2.this.f66180m2.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < ShowNoteFragmentNew2.this.f66180m2.size(); i11++) {
                ShowNoteFragmentNew2 showNoteFragmentNew22 = ShowNoteFragmentNew2.this;
                if (showNoteFragmentNew22.f66213u3 == ((Long) showNoteFragmentNew22.f66180m2.get(i11)).longValue() && ShowNoteFragmentNew2.this.f66187o1 != null && ShowNoteFragmentNew2.this.f66172k2 != null) {
                    ShowNoteFragmentNew2.this.f66187o1.m30328q1(ShowNoteFragmentNew2.this.f66172k2.getCid(), i11);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$f0 */
    public class C18363f0 implements InterfaceC40498c<TData<TeachPlanData>> {

        /* renamed from: a */
        public final /* synthetic */ String f66265a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$f0$a */
        public class a extends C2815a<TData<TeachPlanData>> {
            public a() {
            }
        }

        public C18363f0(final String val$url) {
            this.f66265a = val$url;
        }

        /* renamed from: a */
        public TData<TeachPlanData> m72286a() {
            TData<TeachPlanData> tData;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                tData = (TData) C41243d.m166798a().m107936s(C33627c.m135959g(this.f66265a), new a().m2969g());
            } catch (Exception e11) {
                e11.printStackTrace();
                tData = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tData;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<TeachPlanData> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<TeachPlanData> tDataM72286a = m72286a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM72286a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$f1 */
    public class C18364f1 implements AttDomView.InterfaceC25090c {
        public C18364f1() {
        }

        @Override // com.chaoxing.webkit.layer.view.AttDomView.InterfaceC25090c
        /* renamed from: a */
        public void mo59943a(AttDomView attDomView, AttDom attDom) {
            if (ShowNoteFragmentNew2.this.f66187o1 == null || attDom == null) {
                return;
            }
            ShowNoteFragmentNew2.this.f66187o1.m30353y2(attDom.getAttStr(), (int) (C6514d.m23593b(ShowNoteFragmentNew2.this.getContext(), (int) attDom.getDomBounds().getY()) - 2.0f));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$f2 */
    public class ViewOnClickListenerC18365f2 implements View.OnClickListener {
        public ViewOnClickListenerC18365f2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShowNoteFragmentNew2.this.m72054kg();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$f3 */
    public class C18366f3 implements C16694s1.c {
        public C18366f3() {
        }

        @Override // com.chaoxing.mobile.live.C16694s1.c
        public void onUpdate() {
            if (ShowNoteFragmentNew2.this.f66058C1 != null) {
                ShowNoteFragmentNew2.this.f66058C1.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$g */
    public class RunnableC18367g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18367g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ShowNoteFragmentNew2.this.f66133Z1 != null && ShowNoteFragmentNew2.this.f66133Z1.m56366ya() && !ShowNoteFragmentNew2.this.m31661k9()) {
                ShowNoteFragmentNew2.this.f66133Z1.onBackPressed();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$g0 */
    public class C18368g0 implements Observer<C32518b<TDataList<TopicReply>>> {
        public C18368g0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<TopicReply>> tDataListApiResponse) {
            String errorMsg;
            String str = "评论加载失败";
            if (tDataListApiResponse.m132376g()) {
                TDataList<TopicReply> tDataList = tDataListApiResponse.f125855c;
                ShowNoteFragmentNew2.this.f66058C1.m18557O0();
                ShowNoteFragmentNew2.this.f66120W0 = true;
                ShowNoteFragmentNew2.this.f66091N1 = false;
                if (tDataList != null && tDataList.getData() != null && tDataList.getResult() == 1) {
                    ShowNoteFragmentNew2.this.f66175l1 = tDataList.getData().getPage();
                    ShowNoteFragmentNew2.this.f66212u2 = tDataList.getData().getLastValue();
                    ShowNoteFragmentNew2.this.f66216v2 = tDataList.getData().getLastPage();
                    if (ShowNoteFragmentNew2.this.f66056C == C10883e.f36823G && ShowNoteFragmentNew2.this.f66058C1 != null) {
                        if (ShowNoteFragmentNew2.this.f66220w2 == 0) {
                            ShowNoteFragmentNew2.this.f66058C1.m70084e2(8);
                        } else {
                            ShowNoteFragmentNew2.this.f66058C1.m70090k2(tDataList.getData().getAllCount());
                            ShowNoteFragmentNew2.this.f66058C1.m70084e2(0);
                        }
                    }
                    List<TopicReply> list = tDataList.getData().getList();
                    if (list != null) {
                        if (ShowNoteFragmentNew2.this.f66124X0) {
                            ShowNoteFragmentNew2.this.f66124X0 = false;
                            ShowNoteFragmentNew2.this.f66194q.clear();
                        }
                        if (ShowNoteFragmentNew2.this.f66194q.isEmpty()) {
                            ShowNoteFragmentNew2.this.f66218w = tDataList.getData().getAllCount();
                        }
                        for (int i11 = 0; i11 < ShowNoteFragmentNew2.this.f66194q.size(); i11++) {
                            TopicReply topicReply = (TopicReply) ShowNoteFragmentNew2.this.f66194q.get(i11);
                            int i12 = 0;
                            while (true) {
                                if (i12 < list.size()) {
                                    if (topicReply.getId() == list.get(i12).getId()) {
                                        list.remove(i12);
                                        break;
                                    }
                                    i12++;
                                }
                            }
                        }
                        ShowNoteFragmentNew2.this.m71984Sc(list);
                        ShowNoteFragmentNew2.this.f66194q.addAll(list);
                        if (ShowNoteFragmentNew2.this.f66216v2 == 1) {
                            ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
                            showNoteFragmentNew2.f66218w = showNoteFragmentNew2.f66194q.size();
                        }
                    }
                    ShowNoteFragmentNew2.this.m72022cg();
                    ShowNoteFragmentNew2.this.m72262wg();
                    ShowNoteFragmentNew2.this.f66175l1++;
                } else {
                    if (ShowNoteFragmentNew2.this.f66124X0) {
                        ShowNoteFragmentNew2.this.f66124X0 = false;
                        ShowNoteFragmentNew2.this.m72206cf(false);
                    }
                    if (tDataList != null && !C26117w.m106867s(tDataList.getErrorMsg())) {
                        errorMsg = tDataList.getErrorMsg();
                    } else {
                        errorMsg = "";
                    }
                    if (!C26117w.m106865q(errorMsg)) {
                        str = errorMsg;
                    }
                    ShowNoteFragmentNew2.this.m72018bg(str);
                    ShowNoteFragmentNew2.this.f66058C1.m18557O0();
                    ShowNoteFragmentNew2.this.f66058C1.m18566R0();
                }
                if (ShowNoteFragmentNew2.this.f66097P0) {
                    ShowNoteFragmentNew2.this.f66120W0 = true;
                    if (ShowNoteFragmentNew2.this.f66116V0 && ShowNoteFragmentNew2.this.f66120W0) {
                        ShowNoteFragmentNew2.this.f66097P0 = false;
                        ShowNoteFragmentNew2.this.f66116V0 = false;
                        ShowNoteFragmentNew2.this.f66120W0 = false;
                        if (ShowNoteFragmentNew2.this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                            ShowNoteFragmentNew2.this.f66067F1.m74360p();
                        }
                    }
                }
                if (ShowNoteFragmentNew2.this.f66084L) {
                    int itemCount = ShowNoteFragmentNew2.this.f66058C1.getItemCount() - ShowNoteFragmentNew2.this.m72182Vc();
                    if (itemCount > 0) {
                        ShowNoteFragmentNew2.this.f66054B1.scrollToPosition(itemCount);
                    }
                    ShowNoteFragmentNew2.this.f66084L = false;
                    return;
                }
                return;
            }
            if (tDataListApiResponse.m132373d()) {
                ShowNoteFragmentNew2.this.f66058C1.m18557O0();
                ShowNoteFragmentNew2.this.f66120W0 = true;
                ShowNoteFragmentNew2.this.f66091N1 = false;
                String strM168537a = C41628a.m168537a(tDataListApiResponse.f125856d);
                if (!C26117w.m106865q(strM168537a)) {
                    str = strM168537a;
                }
                ShowNoteFragmentNew2.this.m72018bg(str);
                ShowNoteFragmentNew2.this.f66058C1.m18557O0();
                ShowNoteFragmentNew2.this.f66058C1.m18566R0();
                if (ShowNoteFragmentNew2.this.f66097P0) {
                    ShowNoteFragmentNew2.this.f66120W0 = true;
                    if (ShowNoteFragmentNew2.this.f66116V0 && ShowNoteFragmentNew2.this.f66120W0) {
                        ShowNoteFragmentNew2.this.f66097P0 = false;
                        ShowNoteFragmentNew2.this.f66116V0 = false;
                        ShowNoteFragmentNew2.this.f66120W0 = false;
                        if (ShowNoteFragmentNew2.this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                            ShowNoteFragmentNew2.this.f66067F1.m74360p();
                        }
                    }
                }
                if (ShowNoteFragmentNew2.this.f66084L) {
                    int itemCount2 = ShowNoteFragmentNew2.this.f66058C1.getItemCount() - ShowNoteFragmentNew2.this.m72182Vc();
                    if (itemCount2 > 0) {
                        ShowNoteFragmentNew2.this.f66054B1.scrollToPosition(itemCount2);
                    }
                    ShowNoteFragmentNew2.this.f66084L = false;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$g1 */
    public class C18369g1 implements AttVideoDomView.InterfaceC25094c {
        public C18369g1() {
        }

        @Override // com.chaoxing.webkit.layer.view.AttVideoDomView.InterfaceC25094c
        /* renamed from: a */
        public void mo59946a(Attachment video) {
            ShowNoteFragmentNew2.this.mo29665z4(video);
        }

        /* renamed from: c */
        public static /* synthetic */ void m72288c(C18369g1 c18369g1, Attachment attachment, AttVideoDomView.InterfaceC25094c.a aVar, VideoData videoData) {
            String str;
            c18369g1.getClass();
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
                    Context context = ShowNoteFragmentNew2.this.getContext();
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
            C32903a.m133756g().m133761j(video, true).observe(ShowNoteFragmentNew2.this, new Observer() { // from class: com.chaoxing.mobile.note.ui.h2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ShowNoteFragmentNew2.C18369g1.m72288c(this.f66877a, video, callback, (VideoData) obj);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$g2 */
    public class DialogInterfaceOnClickListenerC18370g2 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18370g2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew2.this.m72088re(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$g3 */
    public final class C18371g3 implements LoaderManager.LoaderCallbacks<TData<ReplyPosition>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$g3$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                ShowNoteFragmentNew2.this.m72111ve();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C18371g3() {
        }

        public /* synthetic */ C18371g3(ShowNoteFragmentNew2 showNoteFragmentNew2, C18415r c18415r) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<ReplyPosition>> loader, TData<ReplyPosition> data) {
            ShowNoteFragmentNew2.this.f66166j.destroyLoader(12);
            ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
            if (data != null && data.getResult() == 1 && data.getData() != null) {
                ReplyPosition data2 = data.getData();
                ShowNoteFragmentNew2.this.f66139b0 = data2.getRecord();
                ShowNoteFragmentNew2.this.f66057C0 = data2.getAllCount();
                ShowNoteFragmentNew2.this.f66212u2 = data2.getLastValue();
                ShowNoteFragmentNew2.this.f66220w2 = data2.getHasPreviousReply();
                ShowNoteFragmentNew2.this.f66223x2 = 1;
                ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
                showNoteFragmentNew2.f66175l1 = ((showNoteFragmentNew2.f66194q.size() + ShowNoteFragmentNew2.this.m71991Uc()) / 20) + 1;
                ShowNoteFragmentNew2.this.m72250se();
                return;
            }
            if (data == null || data.getResult() != -1) {
                ShowNoteFragmentNew2.this.f66202s.setVisibility(0);
                ShowNoteFragmentNew2.this.f66202s.setOnClickListener(new a());
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                String str = C26117w.m106865q(errorMsg) ? "加载失败" : errorMsg;
                ShowNoteFragmentNew2.this.f66139b0 = 0;
                ShowNoteFragmentNew2.this.m72250se();
                C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, str).m23623s();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("isDelete", true);
            bundle.putLong(C33668q.f128739i, ShowNoteFragmentNew2.this.f66143c0);
            bundle.putString(RemoteMessageConst.MSGID, ShowNoteFragmentNew2.this.f66167j1);
            ShowNoteFragmentNew2.this.f66153f1.putExtras(bundle);
            String errorMsg2 = data.getErrorMsg();
            C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, C26117w.m106865q(errorMsg2) ? "加载失败" : errorMsg2).m23623s();
            ShowNoteFragmentNew2.this.f66162i.onBackPressed();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<ReplyPosition>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 12) {
                return new DepDataLoader(ShowNoteFragmentNew2.this.f66162i, args, ReplyPosition.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<ReplyPosition>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$h */
    public class ViewOnClickListenerC18372h implements View.OnClickListener {
        public ViewOnClickListenerC18372h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ShowNoteFragmentNew2.this.m72195Yf(view);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$h0 */
    public class C18373h0 implements InterfaceC40499d<TData<PraiseResult>> {
        public C18373h0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData.getResult() == 1) {
                C14183l.m54785a().m54786b();
                C17355j.m67430a().m67433d(ShowNoteFragmentNew2.this.f66174l, NotifyFrom.TOPICBODY);
                EventBus.getDefault().post(new C32626x(ShowNoteFragmentNew2.this.f66174l, false));
            }
            ShowNoteFragmentNew2.this.f66050A = false;
            C17355j.m67430a().m67436g(ShowNoteFragmentNew2.this.f66050A, NotifyFrom.TOPICBODY, ShowNoteFragmentNew2.this.f66174l);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$h1 */
    public class C18374h1 extends C17328d {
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

        public C18374h1() {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: i */
        public void mo67090i(NoteImage noteImage, int position) {
            ShowNoteFragmentNew2.this.m72202bd(position);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: j */
        public void mo67091j(NoteText noteText, int position) {
            ShowNoteFragmentNew2.this.m72202bd(position - 1);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: l */
        public void mo67093l(RecommendNote recommendNote) {
            ShowNoteFragmentNew2.this.m72226jg(recommendNote);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: p */
        public void mo67097p(NoteImage noteImage, int position) {
            ShowNoteFragmentNew2.this.m72185Vf((position - 1) / 2, noteImage);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$h2 */
    public class C18375h2 implements InterfaceC24744a {

        /* renamed from: a */
        public final /* synthetic */ boolean f66279a;

        public C18375h2(final boolean val$checkStatus) {
            this.f66279a = val$checkStatus;
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: a */
        public void mo33693a(int state) {
            ShowNoteFragmentNew2.this.m72009Zd(state, this.f66279a);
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
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$h3 */
    public final class C18376h3 implements ViewNoteBody.InterfaceC18969u {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$h3$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                ShowNoteFragmentNew2.this.m72218hd();
            }
        }

        public C18376h3() {
        }

        public /* synthetic */ C18376h3(ShowNoteFragmentNew2 showNoteFragmentNew2, C18415r c18415r) {
            this();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: a */
        public void mo71865a(int pos) {
            ShowNoteFragmentNew2.this.f66079J1 = null;
            ShowNoteFragmentNew2.this.m72238nd(pos, "");
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: b */
        public void mo71866b() {
            ShowNoteFragmentNew2.this.m72194Ye();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: c */
        public void mo71867c() {
            ShowNoteFragmentNew2.this.m72043hg();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: d */
        public void mo71868d() {
            ShowNoteFragmentNew2.this.m72070oe();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: e */
        public void mo71869e() {
            ShowNoteFragmentNew2.this.m72203be();
            if (ShowNoteFragmentNew2.this.f66228z1 != null) {
                ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
                showNoteFragmentNew2.m72180Ue(null, showNoteFragmentNew2.f66228z1.getPlan().getPuid());
                return;
            }
            if (ShowNoteFragmentNew2.this.f66113U1 == null) {
                if (ShowNoteFragmentNew2.this.f66174l != null) {
                    ShowNoteFragmentNew2 showNoteFragmentNew22 = ShowNoteFragmentNew2.this;
                    showNoteFragmentNew22.m72180Ue(showNoteFragmentNew22.f66174l.getCreaterId(), ShowNoteFragmentNew2.this.f66174l.getCreaterPuid());
                    return;
                }
                return;
            }
            ShowNoteFragmentNew2.this.m72180Ue(null, ShowNoteFragmentNew2.this.f66113U1.getCreateUid() + "");
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: f */
        public void mo71870f() {
            if (ShowNoteFragmentNew2.this.f66056C == C10883e.f36858h0) {
                return;
            }
            new CustomerDialog(ShowNoteFragmentNew2.this.getActivity()).m24883z(C8207R.string.note_deletenoteinfo).m24862G(C8207R.string.comment_cancle, null).m24867L(C25727R.string.common_delete, new a()).show();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: g */
        public void mo71871g() {
            ShowNoteFragmentNew2.this.m72242of();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: h */
        public void mo71872h() {
            ShowNoteFragmentNew2.this.m72203be();
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: i */
        public void mo71873i(NoteInfo mNote) {
            if (mNote == null) {
                return;
            }
            ShowNoteFragmentNew2.this.m72232lf("note", 0L, mNote.getCid());
        }

        @Override // com.chaoxing.mobile.note.widget.ViewNoteBody.InterfaceC18969u
        /* renamed from: j */
        public void mo71874j(int rewardCount) {
            ShowNoteFragmentNew2.this.m72177Te(rewardCount);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$i */
    public class ViewOnClickListenerC18377i implements View.OnClickListener {
        public ViewOnClickListenerC18377i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ShowNoteFragmentNew2.this.m72160Mf();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$i0 */
    public class RunnableC18378i0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18378i0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ShowNoteFragmentNew2.this.f66054B1.canScrollVertically(1) && !ShowNoteFragmentNew2.this.f66054B1.canScrollVertically(-1)) {
                C6335d.m22919d().mo22909i("aaaaaaaaa", "-------1111111111------");
                ShowNoteFragmentNew2.this.f66058C1.m18563Q0(true);
            } else {
                C6335d.m22919d().mo22909i("aaaaaaaaa", "-------22222222------");
                ShowNoteFragmentNew2.this.f66070G1.m136884i(false);
                ShowNoteFragmentNew2.this.f66058C1.m18563Q0(false);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$i1 */
    public class C18379i1 implements InterfaceC14165e {
        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: S */
        public View mo54566S() {
            return null;
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: j */
        public void mo54576j(TopicReply reply) {
            reply.setExpend(true);
            ShowNoteFragmentNew2.this.m72271zg();
            ShowNoteFragmentNew2.this.f66058C1.notifyDataSetChanged();
        }

        public C18379i1() {
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: F */
        public void mo54565F(PopupWindow popupWindow) {
            ShowNoteFragmentNew2.this.f66073H1 = popupWindow;
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: a */
        public void mo54567a(TopicReply reply, int position) {
            ShowNoteFragmentNew2.this.m72154Je(reply, position);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: b */
        public void mo54568b(TopicReply reply) {
            if (reply == null) {
                return;
            }
            ShowNoteFragmentNew2.this.m72232lf("commonReply", reply.getId(), "");
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: c */
        public void mo54569c(TopicReply editReply, TopicReply parentReply) {
            ShowNoteFragmentNew2.this.m72076pd(editReply, parentReply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: d */
        public void mo54570d(TopicReply reply) {
            ShowNoteFragmentNew2.this.m72227kd(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: e */
        public void mo54571e(TopicReply reply) {
            ShowNoteFragmentNew2.this.m72168Qc(reply.getCreater_id() + "", reply.getCreaterPuid() + "", false);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: f */
        public void mo54572f(TopicReply reply) {
            ShowNoteFragmentNew2.this.m72002Xe(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: h */
        public void mo54574h(TopicReply reply) {
            ShowNoteFragmentNew2.this.m72152Ie(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: i */
        public void mo54575i(TopicReply editReply, TopicReply parentReply, int position) {
            ShowNoteFragmentNew2.this.m72082qd(editReply, parentReply, position);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: k */
        public void mo54577k(TopicReply reply) {
            ShowNoteFragmentNew2.this.m72257vf(reply);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: l */
        public void mo54578l(String userId, String puid) {
            ShowNoteFragmentNew2.this.m72203be();
            ShowNoteFragmentNew2.this.m72180Ue(userId, puid);
        }

        @Override // com.chaoxing.mobile.group.InterfaceC14165e
        /* renamed from: p */
        public void mo54582p(TopicReply reply) {
            ShowNoteFragmentNew2.this.m72153If(reply);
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
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$i2 */
    public class RunnableC18380i2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$position;

        public RunnableC18380i2(final int val$position) {
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ShowNoteFragmentNew2.this.f66191p1) {
                ShowNoteFragmentNew2.this.f66054B1.smoothScrollToPosition(this.val$position + 1);
            } else {
                ShowNoteFragmentNew2.this.f66054B1.smoothScrollToPosition(this.val$position);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$i3 */
    public final class C18381i3 implements LoaderManager.LoaderCallbacks<TData<PraiseReplyResult>> {

        /* renamed from: a */
        public TopicReply f66285a;

        public C18381i3(TopicReply reply) {
            this.f66285a = reply;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<PraiseReplyResult>> loader, TData<PraiseReplyResult> data) {
            ShowNoteFragmentNew2.this.f66166j.destroyLoader(13);
            if (data.getResult() == 1) {
                if (this.f66285a.getIsPraise() == 0) {
                    this.f66285a.setIsPraise(1);
                    this.f66285a.addS_praisecount(1);
                    if (ShowNoteFragmentNew2.this.f66058C1 != null) {
                        ShowNoteFragmentNew2.this.f66058C1.notifyDataSetChanged();
                    }
                } else {
                    this.f66285a.setIsPraise(0);
                    this.f66285a.delS_praisecount(1);
                    if (ShowNoteFragmentNew2.this.f66058C1 != null) {
                        ShowNoteFragmentNew2.this.f66058C1.notifyDataSetChanged();
                    }
                }
            }
            ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<PraiseReplyResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 13) {
                return new DepDataLoader(ShowNoteFragmentNew2.this.f66162i, args, PraiseReplyResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<PraiseReplyResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$j */
    public class C18382j implements ViewOnClickListenerC18541n0.a {
        public C18382j() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18541n0.a
        /* renamed from: b */
        public void mo71880b() {
            ShowNoteFragmentNew2.this.m72183Vd();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18541n0.a
        public void onDelete() {
            ShowNoteFragmentNew2.this.m72178Tf();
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
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$j0 */
    public class C18383j0 extends AbstractC37734d {
        public C18383j0() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (C26117w.m106867s(result)) {
                return;
            }
            C17267s.m66915i(ShowNoteFragmentNew2.this.f66162i, 1, result, new Gson().m107913D(C13449m.m51839b(ShowNoteFragmentNew2.this.f66162i, ShowNoteFragmentNew2.this.f66174l)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$j1 */
    public class C18384j1 implements C8162a.d {
        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean visible, int i11) {
            if (visible) {
                ShowNoteFragmentNew2.this.f66183n1.setVisibility(8);
            } else {
                ShowNoteFragmentNew2.this.f66183n1.setVisibility(0);
            }
            return false;
        }

        public C18384j1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$j2 */
    public class ViewTreeObserverOnGlobalLayoutListenerC18385j2 implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC18385j2() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ShowNoteFragmentNew2.this.f66148d2 != null) {
                int measuredHeight = ShowNoteFragmentNew2.this.f66148d2.getMeasuredHeight();
                if (ShowNoteFragmentNew2.this.f66114U2 != null) {
                    ShowNoteFragmentNew2.this.f66114U2.mo67678e(ShowNoteFragmentNew2.this.m71904Bd(), measuredHeight);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$j3 */
    public class C18386j3 implements LoaderManager.LoaderCallbacks<TData<NoteInfo>> {
        public C18386j3() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<NoteInfo>> onCreateLoader(int i11, Bundle args) {
            if (i11 == 1) {
                return new NoteLoader(ShowNoteFragmentNew2.this.f66162i, args, NoteInfo.class);
            }
            return null;
        }

        public /* synthetic */ C18386j3(ShowNoteFragmentNew2 showNoteFragmentNew2, C18415r c18415r) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<NoteInfo>> tDataLoader, TData<NoteInfo> data) {
            ShowNoteFragmentNew2.this.m72200ae(data, false, false);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<NoteInfo>> tDataLoader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$k */
    public class ViewOnClickListenerC18387k implements View.OnClickListener {
        public ViewOnClickListenerC18387k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShowNoteFragmentNew2.this.m72213ff();
            ShowNoteFragmentNew2.this.m71998We();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$k0 */
    public class C18388k0 implements Observer<C32518b<TData<String>>> {
        public C18388k0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$k1 */
    public class C18389k1 implements Observer<C32518b<TData<String>>> {
        public C18389k1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    ShowNoteFragmentNew2.this.m72070oe();
                    if (!C26117w.m106867s(tData.getMsg())) {
                        C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, tData.getMsg()).m23623s();
                        return;
                    }
                    return;
                }
                if (tData != null && tData.getResult() == 0 && !C26117w.m106867s(tData.getErrorMsg())) {
                    C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d()) {
                C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, C41628a.m168537a(tDataApiResponse.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$k2 */
    public class RunnableC18390k2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18390k2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!ShowNoteFragmentNew2.this.f66054B1.canScrollVertically(1) && !ShowNoteFragmentNew2.this.f66054B1.canScrollVertically(-1)) {
                ShowNoteFragmentNew2.this.f66058C1.m18563Q0(true);
            } else {
                ShowNoteFragmentNew2.this.f66070G1.m136884i(false);
                ShowNoteFragmentNew2.this.f66058C1.m18563Q0(false);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$l */
    public class C18391l implements InterfaceC6378o {
        public C18391l() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6378o
        /* renamed from: a */
        public void mo23176a(@NonNull CxAudioPlayer player) {
            ShowNoteFragmentNew2.this.m72181Uf();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$l0 */
    public class C18392l0 implements Observer<C32518b<TData<String>>> {
        public C18392l0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$l1 */
    public class RunnableC18393l1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18393l1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoteFragmentNew2.this.f66162i.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$l2 */
    public class C18394l2 extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$l2$a */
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

        @Override // md.AbstractC37734d
        /* renamed from: b */
        public boolean mo29677b() {
            return true;
        }

        public C18394l2() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: d */
        public void mo29678d(String... result) {
            if (result == null || ShowNoteFragmentNew2.this.f66174l == null) {
                return;
            }
            ShowNoteFragmentNew2.this.f66174l.setContent(result[4]);
            ShowNoteFragmentNew2.this.f66174l.getEditorData().setNoteContent(result[4]);
            ShowNoteFragmentNew2.this.f66174l.getEditorData().setContent(result[1]);
            ShowNoteFragmentNew2.this.f66174l.setEditStatus(1);
            C40307a.m163722p().mo63334c(ShowNoteFragmentNew2.this.f66174l);
            NoteInfo noteInfo = (NoteInfo) C22765e0.m91329a(ShowNoteFragmentNew2.this.f66174l);
            ContentItems contentItems = new ContentItems(ShowNoteFragmentNew2.this.f66162i);
            contentItems.setContentText(noteInfo.getContent());
            noteInfo.setContent(contentItems.getTxtContentText());
            noteInfo.setImgs(contentItems.getNoteImages());
            ShowNoteFragmentNew2.this.f66186o.post(new a(noteInfo));
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$m */
    public class C18395m implements C18983g0.l {
        public C18395m() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: c */
        public void mo70059c() {
            ShowNoteFragmentNew2.this.m72178Tf();
        }

        @Override // com.chaoxing.mobile.note.widget.C18983g0.l
        /* renamed from: g */
        public void mo70063g() {
            ShowNoteFragmentNew2.this.m72149Ge();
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
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$m0 */
    public class DialogInterfaceOnClickListenerC18396m0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18396m0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew2.this.m72197Ze();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$m1 */
    public class C18397m1 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66300a;

        public C18397m1(final TopicReply val$reply) {
            this.f66300a = val$reply;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    TopicReply topicReply = this.f66300a;
                    topicReply.setTop(1 - topicReply.getTop());
                    ShowNoteFragmentNew2.this.m72271zg();
                    ShowNoteFragmentNew2.this.f66058C1.notifyDataSetChanged();
                    if (!C26117w.m106867s(tData.getMsg())) {
                        C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, tData.getMsg()).m23623s();
                        return;
                    }
                    return;
                }
                if (tData != null && tData.getResult() == 0 && !C26117w.m106867s(tData.getErrorMsg())) {
                    C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d()) {
                C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, C41628a.m168537a(tDataApiResponse.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$m2 */
    public class C18398m2 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f66302a;

        public C18398m2(final NoteImage val$editorImgData) {
            this.f66302a = val$editorImgData;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f66302a == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            C40302u.m163653k(ShowNoteFragmentNew2.this.getContext().getApplicationContext()).m163676y(this.f66302a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$n */
    public class C18399n implements Observer<C32518b<TData<String>>> {
        public C18399n() {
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
                            intent.putExtra("noteCid", ShowNoteFragmentNew2.this.f66174l.getCid());
                            ShowNoteFragmentNew2.this.f66162i.setResult(-1, intent);
                            ShowNoteFragmentNew2.this.f66162i.finish();
                            return;
                        }
                        String errorMsg = tData.getErrorMsg();
                        if (!TextUtils.isEmpty(errorMsg)) {
                            str = errorMsg;
                        }
                        C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, str).m23623s();
                        return;
                    }
                    C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, "删除失败,请稍后重试").m23623s();
                    return;
                }
                if (apiResponse.m132373d()) {
                    C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, "删除失败,请稍后重试").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$n0 */
    public class C18400n0 implements InterfaceC40499d<Boolean> {
        public C18400n0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aboolean) {
            ShowNoteFragmentNew2.this.m72027de();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$n1 */
    public class C18401n1 extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$n1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$attachments;

            public a(final List val$attachments) {
                this.val$attachments = val$attachments;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ShowNoteFragmentNew2.this.f66195q1.m29275j(this.val$attachments);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18401n1() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (!C26117w.m106867s(result)) {
                try {
                    ArrayList<Attachment> arrayListM156011c = C37914j.m156011c("[" + result + "]");
                    if (arrayListM156011c != null && !arrayListM156011c.isEmpty()) {
                        ShowNoteFragmentNew2.this.f66186o.post(new a(arrayListM156011c));
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$n2 */
    public class C18402n2 extends C2815a<ArrayList<AlbumItem>> {
        public C18402n2() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$o */
    public class DialogInterfaceOnClickListenerC18403o implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18403o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew2.this.m72039gd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$o0 */
    public class DialogInterfaceOnDismissListenerC18404o0 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC18404o0() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$o1 */
    public class RunnableC18405o1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18405o1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
            showNoteFragmentNew2.m72143Ee(showNoteFragmentNew2.f66172k2.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$o2 */
    public class C18406o2 extends C2815a<List<String>> {
        public C18406o2() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$p */
    public class C18407p implements ScreenCastController.InterfaceC24791e {

        /* renamed from: a */
        public final /* synthetic */ ClassCastScreenManager f66311a;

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

        public C18407p(final ClassCastScreenManager val$manager) {
            this.f66311a = val$manager;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: d */
        public void mo25894d(int clickMode) {
            C40349c.m163836b().m163841g(0);
            if (ShowNoteFragmentNew2.this.f66053B == C10883e.f36860i0) {
                this.f66311a.m101109N(ShowNoteFragmentNew2.this.f66113U1.getId() + "", 0, clickMode);
                return;
            }
            this.f66311a.m101098C(ShowNoteFragmentNew2.this.f66178m, 0, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: e */
        public void mo25895e(int clickMode) {
            C40349c.m163836b().m163841g(0);
            if (ShowNoteFragmentNew2.this.f66053B == C10883e.f36860i0) {
                this.f66311a.m101109N(ShowNoteFragmentNew2.this.f66113U1.getId() + "", 1, clickMode);
                return;
            }
            this.f66311a.m101098C(ShowNoteFragmentNew2.this.f66178m, 1, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: t */
        public void mo25896t() {
            C40349c.m163836b().m163841g(0);
            if (ShowNoteFragmentNew2.this.f66053B == C10883e.f36860i0) {
                this.f66311a.m101109N(ShowNoteFragmentNew2.this.f66113U1.getId() + "", -1, 2);
                return;
            }
            this.f66311a.m101098C(ShowNoteFragmentNew2.this.f66178m, -1, 2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$p0 */
    public class C18408p0 implements Observer<C32518b<TData<String>>> {
        public C18408p0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            if (apiResponse.m132376g()) {
                TData<String> tData = apiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, "撤回成功").m23623s();
                    ShowNoteFragmentNew2.this.f66162i.setResult(-1);
                    ShowNoteFragmentNew2.this.f66162i.finish();
                    return;
                }
                return;
            }
            apiResponse.m132373d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$p1 */
    public class C18409p1 extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$p1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ StringBuilder val$aids;

            public a(final StringBuilder val$aids) {
                this.val$aids = val$aids;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ShowNoteFragmentNew2.this.m71935Id(this.val$aids.toString());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18409p1() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            AttChatCourse att_chat_course;
            if (!C26117w.m106867s(result)) {
                try {
                    ArrayList<Attachment> arrayListM156011c = C37914j.m156011c("[" + result + "]");
                    if (arrayListM156011c != null && !arrayListM156011c.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder();
                        for (Attachment attachment : arrayListM156011c) {
                            if (attachment.getAttachmentType() == 15 && (att_chat_course = attachment.getAtt_chat_course()) != null && att_chat_course.getAtype() == 41) {
                                sb2.append(att_chat_course.getAid() + "");
                                sb2.append(",");
                            }
                        }
                        ShowNoteFragmentNew2.this.f66186o.post(new a(sb2));
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$p2 */
    public class C18410p2 extends C17356k {
        public C18410p2() {
        }

        @Override // com.chaoxing.mobile.note.C17356k
        /* renamed from: b */
        public void mo67438b(NoteInfo noteInfo, NotifyFrom position) {
            List<PraiseUser> praise_users;
            if (position != NotifyFrom.TOPICLIST || ShowNoteFragmentNew2.this.f66174l == null) {
                return;
            }
            int i11 = 0;
            if (ShowNoteFragmentNew2.this.f66174l.getIsPraise() == 0) {
                ShowNoteFragmentNew2.this.f66174l.setIsPraise(1);
                ShowNoteFragmentNew2.this.f66174l.setPraise_count(ShowNoteFragmentNew2.this.f66174l.getPraise_count() + 1);
                ShowNoteFragmentNew2.this.f66174l.addS_praisecount(1);
                PraiseUser praiseUser = new PraiseUser();
                praiseUser.setUid(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
                praiseUser.setUname(AccountManager.m97946E().m97969F().getName());
                if (ShowNoteFragmentNew2.this.f66174l != null) {
                    List<PraiseUser> praise_users2 = ShowNoteFragmentNew2.this.f66174l.getPraise_users();
                    if (praise_users2 == null) {
                        praise_users2 = new ArrayList<>();
                        ShowNoteFragmentNew2.this.f66174l.setPraise_users(praise_users2);
                    }
                    praise_users2.add(0, praiseUser);
                }
            } else {
                ShowNoteFragmentNew2.this.f66174l.setIsPraise(0);
                ShowNoteFragmentNew2.this.f66174l.setPraise_count(ShowNoteFragmentNew2.this.f66174l.getPraise_count() - 1);
                ShowNoteFragmentNew2.this.f66174l.delS_praisecount(1);
                if (ShowNoteFragmentNew2.this.f66174l != null && (praise_users = ShowNoteFragmentNew2.this.f66174l.getPraise_users()) != null) {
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
            if (ShowNoteFragmentNew2.this.f66058C1 == null) {
                return;
            }
            ShowNoteFragmentNew2.this.f66058C1.m70086g2(ShowNoteFragmentNew2.this.f66174l);
            ShowNoteFragmentNew2.this.f66058C1.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.note.C17356k
        /* renamed from: e */
        public void mo67441e(boolean isPraising, NotifyFrom position) {
            if (position == NotifyFrom.TOPICLIST) {
                ShowNoteFragmentNew2.this.f66050A = isPraising;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$q */
    public class RunnableC18411q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18411q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShowNoteFragmentNew2.this.f66054B1.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$q0 */
    public class C18412q0 implements Observer<C32518b<TData<String>>> {
        public C18412q0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            if (apiResponse.m132376g()) {
                TData<String> tData = apiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    ShowNoteFragmentNew2.this.f66162i.finish();
                    return;
                }
                return;
            }
            apiResponse.m132373d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$q1 */
    public class C18413q1 implements Observer<C32518b<TData<String>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$q1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONArray val$pptActiveData;

            public a(final JSONArray val$pptActiveData) {
                this.val$pptActiveData = val$pptActiveData;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ShowNoteFragmentNew2.this.f66187o1 != null) {
                    ShowNoteFragmentNew2.this.f66187o1.m30252R(this.val$pptActiveData.toString());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18413q1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            TData<String> tData;
            if (apiResponse.m132376g() && !C26119y.m106919e0(ShowNoteFragmentNew2.this.f66162i) && (tData = apiResponse.f125855c) != null && tData.getResult() == 1) {
                String data = tData.getData();
                if (!C26117w.m106867s(data)) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(data).optJSONArray("pptActiveData");
                        if (jSONArrayOptJSONArray != null) {
                            ShowNoteFragmentNew2.this.f66186o.postDelayed(new a(jSONArrayOptJSONArray), 500L);
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$q2 */
    public class ViewOnClickListenerC18414q2 implements View.OnClickListener {
        public ViewOnClickListenerC18414q2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShowNoteFragmentNew2.this.m72054kg();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$r */
    public class C18415r implements InterfaceC40499d<Note> {
        public C18415r() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            if (C26117w.m106867s(ShowNoteFragmentNew2.this.f66225y1) && C26117w.m106867s(ShowNoteFragmentNew2.this.f66110T1) && C26117w.m106867s(ShowNoteFragmentNew2.this.f66229z2)) {
                if (note == null || !(note.getEditStatus() == 3 || note.getEditStatus() == 1 || note.getEditStatus() == 4)) {
                    ShowNoteFragmentNew2.this.m72144Ef();
                    ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
                    if (ShowNoteFragmentNew2.this.m72215ge()) {
                        classCastScreenManagerM101093h.m101099D(ShowNoteFragmentNew2.this.f66178m, 1);
                    }
                    ShowNoteFragmentNew2.this.f66183n1.setVisibility(0);
                    C8162a.m31304d(ShowNoteFragmentNew2.this.getActivity(), ShowNoteFragmentNew2.this.f66130Y2);
                } else {
                    ShowNoteFragmentNew2.this.f66183n1.setVisibility(8);
                }
                ShowNoteFragmentNew2.this.m72247qg(note);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$r0 */
    public class C18416r0 implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ int f66320a;

        public C18416r0(final int val$pos) {
            this.f66320a = val$pos;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note != null) {
                ShowNoteFragmentNew2.this.m72252tf(this.f66320a);
            } else {
                ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
                showNoteFragmentNew2.m72241od(this.f66320a, showNoteFragmentNew2.f66174l, false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$r1 */
    public class C18417r1 extends C2815a<ArrayList<NoticePersonnelInfo>> {
        public C18417r1() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$r2 */
    public class ViewOnClickListenerC18418r2 implements View.OnClickListener {
        public ViewOnClickListenerC18418r2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShowNoteFragmentNew2.this.m72183Vd();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$s */
    public class ViewTreeObserverOnGlobalLayoutListenerC18419s implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC18419s() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ShowNoteFragmentNew2.this.f66210u.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ShowNoteFragmentNew2.this.m72207df(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$s0 */
    public class DialogInterfaceOnClickListenerC18420s0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f66325a;

        public DialogInterfaceOnClickListenerC18420s0(final int val$pos) {
            this.f66325a = val$pos;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
            showNoteFragmentNew2.m72241od(this.f66325a, showNoteFragmentNew2.f66174l, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$s1 */
    public class C18421s1 implements Observer<C32518b<TData<HashMap<String, Integer>>>> {
        public C18421s1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<HashMap<String, Integer>>> tDataApiResponse) {
            TData<HashMap<String, Integer>> tData;
            if (tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1) {
                if (ShowNoteFragmentNew2.this.f66184n2 != null) {
                    HashMap<String, Integer> data = tData.getData();
                    if (data != null && data.containsValue(1)) {
                        ShowNoteFragmentNew2.this.f66184n2.setHasEdit(0);
                    } else {
                        ShowNoteFragmentNew2.this.f66184n2.setHasEdit(1);
                    }
                    NoteHeadInfo noteHeadInfo = (NoteHeadInfo) C22765e0.m91329a(ShowNoteFragmentNew2.this.f66184n2);
                    noteHeadInfo.setContent("");
                    String strM107913D = C41243d.m166798a().m107913D(noteHeadInfo);
                    if (!C26117w.m106867s(strM107913D)) {
                        ShowNoteFragmentNew2.this.f66187o1.m30256S0(strM107913D);
                    }
                }
                if (ShowNoteFragmentNew2.this.f66174l != null && ShowNoteFragmentNew2.this.f66174l.getCategory() == 1 && !C26117w.m106867s(ShowNoteFragmentNew2.this.f66174l.getDraftCid())) {
                    ShowNoteFragmentNew2.this.f66188o2.setVisibility(0);
                } else {
                    ShowNoteFragmentNew2.this.f66188o2.setVisibility(8);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$s2 */
    public class C18422s2 implements InterfaceC40499d<Note> {
        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            if (note != null && (note.getEditStatus() == 3 || note.getEditStatus() == 1 || note.getEditStatus() == 4)) {
                ShowNoteFragmentNew2.this.f66183n1.setVisibility(8);
                return;
            }
            ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
            showNoteFragmentNew2.m72136Cd(showNoteFragmentNew2.f66174l.getVersion());
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            if (ShowNoteFragmentNew2.this.m72215ge()) {
                classCastScreenManagerM101093h.m101099D(ShowNoteFragmentNew2.this.f66178m, 1);
            }
            ShowNoteFragmentNew2.this.f66183n1.setVisibility(0);
        }

        public C18422s2() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$t */
    public class C18423t implements InterfaceC6376m {
        public C18423t() {
        }

        @Override // com.chaoxing.android.media.audioplayer.InterfaceC6376m
        /* renamed from: a */
        public void mo23174a(@NonNull CxAudioPlayer player, int index, @NonNull Audio audio, int position, int duration) {
            ArrayList<Integer> times;
            if (ShowNoteFragmentNew2.this.f66187o1 == null) {
                return;
            }
            Attachment attachment = (Attachment) audio.getObject();
            if (position == duration) {
                ShowNoteFragmentNew2.this.f66187o1.m30222H1(attachment.getCid(), 0L, duration / 1000);
            } else {
                int i11 = position / 1000;
                if (i11 != ShowNoteFragmentNew2.this.f66145c2 / 1000) {
                    ShowNoteFragmentNew2.this.f66187o1.m30222H1(attachment.getCid(), i11, duration / 1000);
                }
            }
            ShowNoteFragmentNew2.this.f66145c2 = position;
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
                    ShowNoteFragmentNew2.this.f66187o1.m30328q1(attachment.getCid(), i12);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$t0 */
    public class DialogInterfaceOnClickListenerC18424t0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f66330a;

        public DialogInterfaceOnClickListenerC18424t0(final int val$pos) {
            this.f66330a = val$pos;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
            showNoteFragmentNew2.m72241od(this.f66330a, showNoteFragmentNew2.f66174l, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$t1 */
    public class C18425t1 extends AbstractC37734d {
        public C18425t1() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (!C26117w.m106867s(result)) {
                try {
                    long[] jArr = (long[]) C41243d.m166798a().m107935r(result, long[].class);
                    if (jArr != null && jArr.length > 0) {
                        for (long j11 : jArr) {
                            ShowNoteFragmentNew2.this.f66180m2.add(Long.valueOf(j11));
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$t2 */
    public class C18426t2 implements InterfaceC40498c<Note> {
        public C18426t2() {
        }

        /* renamed from: a */
        public Note m72306a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM67335w = ShowNoteFragmentNew2.this.f66087M.m67335w(ShowNoteFragmentNew2.this.f66178m);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM67335w;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM72306a = m72306a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM72306a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$u */
    public class C18427u implements InterfaceC6418t {
        public C18427u() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t
        /* renamed from: a */
        public void mo23312a(C6414o client, int state) {
            ShowNoteFragmentNew2.this.m72101tg();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$u0 */
    public class C18428u0 implements InterfaceC40499d<Note> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f66335a;

        public C18428u0(final MediatorLiveData val$liveData) {
            this.f66335a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Note note) {
            MediatorLiveData mediatorLiveData = this.f66335a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(note);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            MediatorLiveData mediatorLiveData = this.f66335a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$u1 */
    public class C18429u1 implements CToolbar.InterfaceC8173c {
        public C18429u1() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == ShowNoteFragmentNew2.this.f66094O1.getLeftAction()) {
                ShowNoteFragmentNew2.this.f66162i.onBackPressed();
                return;
            }
            if (actionView == ShowNoteFragmentNew2.this.f66094O1.getRightAction2()) {
                if (ShowNoteFragmentNew2.this.f66053B != C10883e.f36858h0) {
                    ShowNoteFragmentNew2.this.m72160Mf();
                    return;
                } else {
                    ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
                    showNoteFragmentNew2.m72195Yf(showNoteFragmentNew2.f66104R1);
                    return;
                }
            }
            if (actionView != ShowNoteFragmentNew2.this.f66094O1.getTitleView() || ShowNoteFragmentNew2.this.f66053B == C10883e.f36858h0 || ShowNoteFragmentNew2.this.f66053B == C10883e.f36856g0 || ShowNoteFragmentNew2.this.f66053B == C10883e.f36860i0 || ShowNoteFragmentNew2.this.f66053B == C10883e.f36891y || !ShowNoteFragmentNew2.this.f66099P2) {
                return;
            }
            if (ShowNoteFragmentNew2.this.f66174l == null || ShowNoteFragmentNew2.this.f66174l.getParent() == null || ShowNoteFragmentNew2.this.f66174l.getParent().getCategory() != 5) {
                ShowNoteFragmentNew2 showNoteFragmentNew22 = ShowNoteFragmentNew2.this;
                showNoteFragmentNew22.m72173Se(showNoteFragmentNew22.f66115V, ShowNoteFragmentNew2.this.f66119W);
            } else {
                ShowNoteFragmentNew2 showNoteFragmentNew23 = ShowNoteFragmentNew2.this;
                showNoteFragmentNew23.m72161Ne(showNoteFragmentNew23.f66174l.getParent());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$u2 */
    public class DialogInterfaceOnClickListenerC18430u2 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18430u2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew2.this.m72218hd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$v */
    public class DialogInterfaceOnClickListenerC18431v implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18431v() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShowNoteFragmentNew2.this.m72162Nf();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$v0 */
    public class C18432v0 implements InterfaceC40498c<Note> {

        /* renamed from: a */
        public final /* synthetic */ Note f66340a;

        public C18432v0(final Note val$note) {
            this.f66340a = val$note;
        }

        /* renamed from: a */
        public Note m72308a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM67271v = C17335g.m67238p(ShowNoteFragmentNew2.this.getContext()).m67271v(this.f66340a.getCid());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM67271v;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Note doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Note noteM72308a = m72308a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteM72308a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$v1 */
    public class C18433v1 extends ClickableSpan {
        public C18433v1() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-13421773);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$v2 */
    public class RunnableC18434v2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;
        final /* synthetic */ int val$y;

        public RunnableC18434v2(final int val$y, final Attachment val$attachment) {
            this.val$y = val$y;
            this.val$attachment = val$attachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            AttChatCourse att_chat_course;
            NBSRunnableInstrumentation.preRunMethod(this);
            int scale = (int) (ShowNoteFragmentNew2.this.f66064E1.getScale() * this.val$y);
            ShowNoteFragmentNew2.this.f66064E1.getLocationOnScreen(new int[2]);
            int iM23592a = (int) ((scale + r1[1]) - C6514d.m23592a(ShowNoteFragmentNew2.this.f66162i, 40.0f));
            if (iM23592a < 0) {
                iM23592a = 0;
            }
            LiveStatus liveStatusMo29564b9 = ShowNoteFragmentNew2.this.mo29564b9(this.val$attachment);
            if (liveStatusMo29564b9 != null && (att_chat_course = this.val$attachment.getAtt_chat_course()) != null) {
                att_chat_course.setLiveStatus(liveStatusMo29564b9);
            }
            if (ShowNoteFragmentNew2.this.f66174l != null && C26117w.m106852d(ShowNoteFragmentNew2.this.f66174l.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                C17351f.m67364B(this.val$attachment);
            }
            ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
            showNoteFragmentNew2.f66073H1 = C17351f.m67377m(showNoteFragmentNew2.f66064E1, this.val$attachment, iM23592a, ShowNoteFragmentNew2.this.f66162i, ShowNoteFragmentNew2.this.mo59873W0());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$w */
    public class C18435w implements Observer<C32518b<TData<NoteInfo>>> {
        public C18435w() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteInfo>> apiResponse) {
            if (apiResponse.m132375f()) {
                if (!ShowNoteFragmentNew2.this.f66097P0) {
                    ShowNoteFragmentNew2.this.f66198r.setVisibility(0);
                    return;
                }
                return;
            }
            String str = "加载失败,请稍后重试";
            if (apiResponse.m132376g()) {
                if (ShowNoteFragmentNew2.this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                    ShowNoteFragmentNew2.this.f66067F1.m74360p();
                }
                TData<NoteInfo> tData = apiResponse.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        ShowNoteFragmentNew2.this.f66202s.setVisibility(8);
                        ShowNoteFragmentNew2.this.f66174l = tData.getData();
                        ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
                        showNoteFragmentNew2.m72138Cf(showNoteFragmentNew2.f66174l, true, false);
                        return;
                    }
                    ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
                    ShowNoteFragmentNew2.this.f66202s.setVisibility(0);
                    String errorMsg = tData.getErrorMsg();
                    if (!TextUtils.isEmpty(errorMsg)) {
                        str = errorMsg;
                    }
                    C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, str).m23623s();
                    return;
                }
                C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, "加载失败,请稍后重试").m23623s();
                return;
            }
            if (apiResponse.m132373d()) {
                if (ShowNoteFragmentNew2.this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                    ShowNoteFragmentNew2.this.f66067F1.m74360p();
                }
                ShowNoteFragmentNew2.this.f66198r.setVisibility(8);
                ShowNoteFragmentNew2.this.f66202s.setVisibility(0);
                C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, "加载失败,请稍后重试").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$w0 */
    public class C18436w0 implements Observer<C32518b<TData<NoteInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ int f66344a;

        public C18436w0(final int val$pos) {
            this.f66344a = val$pos;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteInfo>> tDataApiResponse) {
            String errorMsg = "获取协作笔记草稿失败";
            if (tDataApiResponse.m132376g()) {
                TData<NoteInfo> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1 && tData.getData() != null) {
                    NoteInfo data = tData.getData();
                    Note note = (Note) C22765e0.m91329a(ShowNoteFragmentNew2.this.f66174l);
                    if (data.getEditorData() != null && !C26117w.m106867s(data.getEditorData().getContent())) {
                        note.getEditorData().setContent(data.getEditorData().getContent());
                        note.setContent(data.getContent());
                    }
                    ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
                    showNoteFragmentNew2.m72174Sf(this.f66344a, showNoteFragmentNew2.f66174l);
                    return;
                }
                if (tData != null && !C26117w.m106867s(tData.getErrorMsg())) {
                    errorMsg = tData.getErrorMsg();
                }
                C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, errorMsg).m23623s();
                return;
            }
            if (tDataApiResponse.m132373d()) {
                C6518a.m23606k(ShowNoteFragmentNew2.this.f66162i, "获取协作笔记草稿失败").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$w1 */
    public class C18437w1 implements ValueCallback<String> {

        /* renamed from: a */
        public final /* synthetic */ ValueCallback f66346a;

        public C18437w1(final ValueCallback val$valueCallback) {
            this.f66346a = val$valueCallback;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String content) {
            ShowNoteFragmentNew2.this.m72246qf("----------insertContent---------视频附件处理完成====");
            ShowNoteFragmentNew2.this.f66187o1.m30253R0(content, this.f66346a);
            ShowNoteFragmentNew2.this.f66186o.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.note.ui.i2
                @Override // java.lang.Runnable
                public final void run() {
                    ShowNoteFragmentNew2.this.m72101tg();
                }
            }, 500L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$w2 */
    public class C18438w2 implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f66348a;

        public C18438w2(final String val$value) {
            this.f66348a = val$value;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            if (ShowNoteFragmentNew2.this.f66187o1 == null || ShowNoteFragmentNew2.this.f66064E1 == null) {
                return;
            }
            ShowNoteFragmentNew2.this.f66187o1.m30288d0(this.f66348a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$x */
    public class C18439x implements InterfaceC40499d<NoteInfo> {
        public C18439x() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteInfo noteInfo) {
            ShowNoteFragmentNew2.this.m72175Tc(noteInfo);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$x0 */
    public class C18440x0 implements Observer<C32518b<TMsg<NoteInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ int f66351a;

        public C18440x0(final int val$pos) {
            this.f66351a = val$pos;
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
                NoteInfo noteInfo = (NoteInfo) C22765e0.m91329a(ShowNoteFragmentNew2.this.f66174l);
                if (msg.getEditorData() != null && !C26117w.m106867s(msg.getEditorData().getContent())) {
                    noteInfo.getEditorData().setContent(msg.getEditorData().getContent());
                    noteInfo.setContent(msg.getContent());
                }
                msg.setIsSync(1);
                C17335g.m67238p(ShowNoteFragmentNew2.this.f66162i).m67243F(msg);
            }
            ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
            showNoteFragmentNew2.m72174Sf(this.f66351a, showNoteFragmentNew2.f66174l);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$x1 */
    public class C18441x1 implements C21127j.b {
        public C18441x1() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            if (ShowNoteFragmentNew2.this.f66058C1 != null) {
                ShowNoteFragmentNew2.this.f66058C1.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$x2 */
    public class C18442x2 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f66354a;

        public C18442x2(final String val$url) {
            this.f66354a = val$url;
        }

        /* renamed from: a */
        public Void m72316a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C33627c.m135959g(this.f66354a);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM72316a = m72316a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM72316a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$y */
    public class C18443y implements InterfaceC40498c<NoteInfo> {
        public C18443y() {
        }

        /* renamed from: a */
        public NoteInfo m72317a() {
            NoteBook noteBookM67176C;
            NoteBook noteBookM67176C2;
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteInfo noteInfoM72208ed = null;
            if (C26117w.m106867s(ShowNoteFragmentNew2.this.f66178m)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            Note noteM67335w = ShowNoteFragmentNew2.this.f66087M.m67335w(ShowNoteFragmentNew2.this.f66178m);
            if (noteM67335w != null) {
                noteInfoM72208ed = ShowNoteFragmentNew2.this.m72208ed(noteM67335w);
                if (!TextUtils.isEmpty(noteM67335w.getNotebookCid()) && (noteBookM67176C = C17334f.m67173u(ShowNoteFragmentNew2.this.getContext()).m67176C(noteM67335w.getNotebookCid())) != null && noteBookM67176C.getCategory() == 6 && !TextUtils.isEmpty(noteBookM67176C.getPcid()) && (noteBookM67176C2 = C17334f.m67173u(ShowNoteFragmentNew2.this.getContext()).m67176C(noteBookM67176C.getPcid())) != null && noteBookM67176C2.getCategory() == 5) {
                    noteInfoM72208ed.setParent(noteBookM67176C2);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteInfoM72208ed;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteInfo noteInfoM72317a = m72317a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteInfoM72317a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$y0 */
    public class C18444y0 implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Note f66357a;

        public C18444y0(final Note val$mLocalNote) {
            this.f66357a = val$mLocalNote;
        }

        /* renamed from: a */
        public Boolean m72318a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26117w.m106867s(ShowNoteFragmentNew2.this.f66225y1) && C26117w.m106867s(ShowNoteFragmentNew2.this.f66110T1) && C26117w.m106867s(ShowNoteFragmentNew2.this.f66229z2) && this.f66357a != null && (C26117w.m106867s(ShowNoteFragmentNew2.this.f66119W) || C26117w.m106867s(ShowNoteFragmentNew2.this.f66115V))) {
                NoteBook noteBookM67176C = ShowNoteFragmentNew2.this.f66090N.m67176C(this.f66357a.getNotebookCid());
                if (noteBookM67176C != null) {
                    ShowNoteFragmentNew2.this.f66119W = noteBookM67176C.getName();
                    ShowNoteFragmentNew2.this.f66115V = noteBookM67176C.getCid();
                }
                if (C26117w.m106867s(ShowNoteFragmentNew2.this.f66115V)) {
                    ShowNoteFragmentNew2.this.f66119W = "根目录";
                }
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
            showNoteFragmentNew2.m72269yg(showNoteFragmentNew2.f66115V, ShowNoteFragmentNew2.this.f66132Z0, ShowNoteFragmentNew2.this.f66136a1);
            Boolean bool2 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM72318a = m72318a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM72318a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$y1 */
    public class C18445y1 implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ String f66359a;

        /* renamed from: b */
        public final /* synthetic */ String f66360b;

        public C18445y1(final String val$notebookCid, final String val$finalNotebookName) {
            this.f66359a = val$notebookCid;
            this.f66360b = val$finalNotebookName;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            if (noteBook != null || C26117w.m106867s(this.f66359a)) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("noteBook", noteBook);
                C8107h.m31046a(ShowNoteFragmentNew2.this.f66162i, NoteListResultFragment.class, bundle);
            } else {
                if (C26117w.m106867s(this.f66359a)) {
                    return;
                }
                String str = this.f66360b;
                Intent intent = new Intent(ShowNoteFragmentNew2.this.f66162i, (Class<?>) ShareNoteListActivity.class);
                intent.putExtra("noteBookCid", this.f66359a);
                if (ShowNoteFragmentNew2.this.f66174l != null) {
                    str = str + "(" + ShowNoteFragmentNew2.this.f66174l.getCreaterName() + ")";
                }
                intent.putExtra("noteBookName", str);
                ShowNoteFragmentNew2.this.startActivity(intent);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$y2 */
    public class RunnableC18446y2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$y;

        public RunnableC18446y2(final int val$y) {
            this.val$y = val$y;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ShowNoteFragmentNew2.this.f66054B1 != null && ShowNoteFragmentNew2.this.f66054B1.canScrollVertically(2) && ShowNoteFragmentNew2.this.f66064E1 != null) {
                int scale = (int) (this.val$y * ShowNoteFragmentNew2.this.f66064E1.getScale());
                View view = (View) ShowNoteFragmentNew2.this.f66061D1.getParent();
                if (scale < (-view.getTop()) || scale > (-view.getTop()) + ShowNoteFragmentNew2.this.f66054B1.getHeight()) {
                    ShowNoteFragmentNew2.this.f66054B1.scrollBy(0, (scale + view.getTop()) - (ShowNoteFragmentNew2.this.f66054B1.getHeight() / 2));
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$z */
    public class C18447z implements Observer<C32518b<String>> {
        public C18447z() {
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
                            ShowNoteFragmentNew2.this.f66071G2 = jSONObject.optString("data");
                            if (!C26117w.m106867s(ShowNoteFragmentNew2.this.f66071G2)) {
                                if (C33328b.m135101a(ShowNoteFragmentNew2.this.getActivity())) {
                                    ShowNoteFragmentNew2.this.m72181Uf();
                                } else {
                                    ShowNoteFragmentNew2 showNoteFragmentNew2 = ShowNoteFragmentNew2.this;
                                    showNoteFragmentNew2.m72236mf(showNoteFragmentNew2.getActivity());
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
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$z0 */
    public class C18448z0 implements Observer<Object> {
        public C18448z0() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object object) {
            if (ShowNoteFragmentNew2.this.f66171k1) {
                ShowNoteFragmentNew2.this.m72223jd();
                return;
            }
            if (!C33960f.m137136l(ShowNoteFragmentNew2.this.f66162i)) {
                ShowNoteFragmentNew2.this.m72223jd();
                return;
            }
            ShowNoteFragmentNew2.this.f66166j.destroyLoader(15);
            String strM86789N0 = C21883s.m86789N0(ShowNoteFragmentNew2.this.getActivity(), ShowNoteFragmentNew2.this.f66178m);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86789N0);
            ShowNoteFragmentNew2.this.f66202s.setVisibility(8);
            if (!ShowNoteFragmentNew2.this.f66097P0) {
                ShowNoteFragmentNew2.this.f66198r.setVisibility(0);
            }
            ShowNoteFragmentNew2.this.f66166j.initLoader(15, bundle, new C18356d3(ShowNoteFragmentNew2.this, null));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$z1 */
    public class C18449z1 implements Comparator<TopicReply> {
        public C18449z1() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TopicReply lhs, TopicReply rhs) {
            if (lhs.getTop() == rhs.getTop()) {
                if (lhs.getChoice() == rhs.getChoice()) {
                    if (ShowNoteFragmentNew2.this.f66066F.getOrders() == 2) {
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
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteFragmentNew2$z2 */
    public class C18450z2 implements InterfaceC33090c {
        public C18450z2() {
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: a */
        public void mo29720a() {
            if (ShowNoteFragmentNew2.this.f66187o1 != null) {
                ShowNoteFragmentNew2.this.f66187o1.m30275Y1();
            }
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Zd */
    public void m72009Zd(int status, boolean refresh) {
        if (status != 2) {
            this.f66181m3 = status;
            ClassCastScreenManager.m101093h().m101121Z(this.f66181m3);
        } else if (!refresh) {
            m71980Re();
        }
        m72017bf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hg */
    public synchronized void m72043hg() {
        try {
            this.f66058C1.m70094o2(false);
            this.f66104R1.setEnabled(false);
            NoteReplyOrder noteReplyOrder = this.f66066F;
            noteReplyOrder.setOrders(noteReplyOrder.getOrders() == 2 ? 3 : 2);
            this.f66058C1.m70093n2(this.f66066F.getOrders());
            List<TopicReply> list = this.f66194q;
            if (list == null || list.isEmpty() || (this.f66194q.size() + m71991Uc() != this.f66218w && this.f66216v2 != 1)) {
                this.f66194q.clear();
                this.f66218w = 0;
                this.f66212u2 = "";
                this.f66175l1 = 1;
                this.f66216v2 = 0;
                this.f66124X0 = true;
                this.f66223x2 = 0;
                this.f66058C1.m70094o2(true);
                this.f66104R1.setEnabled(true);
                m72264xe();
                return;
            }
            this.f66058C1.m70094o2(true);
            this.f66104R1.setEnabled(true);
            m72271zg();
            this.f66058C1.notifyDataSetChanged();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void initView(View view) {
        AttachmentVideoView attachmentVideoView = (AttachmentVideoView) view.findViewById(C8207R.id.attachmentVideo);
        this.f66164i2 = attachmentVideoView;
        attachmentVideoView.setVisibility(8);
        View viewFindViewById = this.f66192p2.findViewById(C8207R.id.ll_draft_notice);
        this.f66188o2 = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f66067F1 = (NoteDetailRefreshLayout) view.findViewById(C8207R.id.refresh_layout);
        this.f66148d2 = (FrameLayout) view.findViewById(C8207R.id.fl_reply);
        View viewFindViewById2 = view.findViewById(C8207R.id.reply_bg);
        this.f66129Y1 = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        View viewFindViewById3 = view.findViewById(C8207R.id.reply_viewLoading);
        this.f66137a2 = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        TextView textView = (TextView) this.f66137a2.findViewById(C8207R.id.tvLoading);
        this.f66141b2 = textView;
        textView.setText(C8207R.string.note_repley_isending);
        this.f66129Y1.setOnClickListener(this.f66131Z);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rl_cast);
        this.f66117V1 = relativeLayout;
        relativeLayout.setVisibility(8);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.mission_control);
        this.f66121W1 = textView2;
        textView2.setOnClickListener(this.f66131Z);
        this.f66125X1 = view.findViewById(C8207R.id.bottom);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f66094O1 = cToolbar;
        AppCompatTextView titleView = cToolbar.getTitleView();
        this.f66107S1 = titleView;
        titleView.setOnClickListener(this.f66131Z);
        TextView textView3 = (TextView) view.findViewById(C8207R.id.tvDeleteTip);
        this.f66176l2 = textView3;
        textView3.setVisibility(8);
        this.f66098P1 = this.f66094O1.getLeftAction();
        this.f66101Q1 = this.f66094O1.getRightAction();
        this.f66094O1.setVisibility(this.f66108S2 ? 0 : 8);
        this.f66101Q1.setTextSize(13.0f);
        ViewGroup.LayoutParams layoutParams = this.f66101Q1.getLayoutParams();
        layoutParams.width = (int) C6514d.m23592a(getContext(), 44.0f);
        layoutParams.height = (int) C6514d.m23592a(getContext(), 22.0f);
        this.f66101Q1.setVisibility(8);
        ActionView rightAction2 = this.f66094O1.getRightAction2();
        this.f66104R1 = rightAction2;
        rightAction2.setVisibility(0);
        this.f66094O1.setOnActionClickListener(this.f66134Z2);
        this.f66054B1 = (PowerfulRecyclerView) view.findViewById(C8207R.id.rv_comment);
        this.f66054B1.setLayoutManager(new LinearLayoutManager(this.f66162i, 1, false));
        this.f66054B1.setFocusableInTouchMode(false);
        this.f66054B1.setFocusable(false);
        this.f66054B1.setHasFixedSize(true);
        this.f66054B1.getItemAnimator().setAddDuration(0L);
        this.f66054B1.getItemAnimator().setChangeDuration(0L);
        this.f66054B1.getItemAnimator().setMoveDuration(0L);
        this.f66054B1.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f66054B1.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f66070G1 = new C18970a();
        this.f66067F1.setDelegate(this);
        C18971a0 c18971a0 = new C18971a0(this.f66162i, false);
        c18971a0.m74672u(R.color.white);
        c18971a0.m74639A(this.f66162i.getString(C25727R.string.pull_to_refresh_pull_label));
        c18971a0.m74641C(this.f66162i.getString(C25727R.string.pull_to_refresh_release_label2));
        c18971a0.m74640B(this.f66162i.getString(C25727R.string.pull_to_refresh_refreshing_label2));
        this.f66067F1.setRefreshViewHolder(c18971a0);
        this.f66067F1.m74350H(this.f66054B1);
        if (this.f66053B == C10883e.f36858h0) {
            this.f66067F1.setPullDownRefreshEnable(false);
        }
        NoteDetailHeaderView noteDetailHeaderView = new NoteDetailHeaderView(this.f66162i);
        this.f66061D1 = noteDetailHeaderView;
        noteDetailHeaderView.m74330a(C3025h.m4678b(getContext()));
        NoteDetailWebView noteDetailWebView = (NoteDetailWebView) this.f66061D1.getPreloadWebView().m4671t();
        this.f66064E1 = noteDetailWebView;
        noteDetailWebView.setFocusableInTouchMode(false);
        NoteDetailAdapter noteDetailAdapter = new NoteDetailAdapter(this.f66190p);
        this.f66058C1 = noteDetailAdapter;
        noteDetailAdapter.setHasStableIds(true);
        this.f66058C1.m18517B(this.f66192p2);
        this.f66058C1.m18517B(this.f66061D1);
        this.f66058C1.m18522C1(this.f66070G1);
        this.f66070G1.m74634p(8);
        this.f66054B1.setAdapter(this.f66058C1);
        m71952Lf();
        this.f66064E1.setOnOperationCallback(this);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.to_top);
        this.f66128Y0 = imageView;
        imageView.setOnClickListener(new ViewOnClickListenerC18365f2());
        view.findViewById(C8207R.id.toolbar).setOnClickListener(new ViewOnClickListenerC18414q2());
        this.f66210u = view.findViewById(C8207R.id.myLayout);
        C18415r c18415r = null;
        if (C26117w.m106867s(this.f66110T1) && C26117w.m106867s(this.f66225y1) && C26117w.m106867s(this.f66229z2)) {
            this.f66107S1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_detail_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if (C26117w.m106867s(this.f66225y1) && C26117w.m106867s(this.f66110T1) && C26117w.m106867s(this.f66229z2)) {
            this.f66107S1.setText(this.f66162i.getString(C8207R.string.tab_note));
        } else if (!C26117w.m106867s(this.f66225y1)) {
            this.f66107S1.setText(this.f66222x1);
            this.f66107S1.setOnClickListener(null);
        } else if (!C26117w.m106867s(this.f66110T1)) {
            this.f66107S1.setText("教案");
            this.f66107S1.setOnClickListener(null);
        } else if (!C26117w.m106867s(this.f66229z2)) {
            this.f66107S1.setText("总结");
            this.f66107S1.setOnClickListener(null);
        }
        if (this.f66053B == C10883e.f36858h0) {
            this.f66104R1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.home_menu_left), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f66104R1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_shared), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        this.f66104R1.setEnabled(false);
        this.f66104R1.setClickable(false);
        this.f66104R1.setVisibility(8);
        View viewFindViewById4 = view.findViewById(C8207R.id.bottomBar);
        this.f66093O = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
        this.f66096P = (TextView) view.findViewById(C8207R.id.etReplyText);
        if (C26117w.m106867s(this.f66229z2)) {
            this.f66096P.setHint(getString(C8207R.string.reply_note_hint));
        } else {
            this.f66096P.setHint(getString(C8207R.string.pcenter_letter_reply));
        }
        this.f66096P.setFocusable(false);
        this.f66096P.setClickable(true);
        this.f66127Y = (TextView) view.findViewById(C8207R.id.tv_praise_count);
        this.f66103R = (Button) view.findViewById(C8207R.id.btnShare);
        this.f66100Q = (Button) view.findViewById(C8207R.id.btnPraise);
        this.f66103R.setVisibility(8);
        this.f66096P.setOnClickListener(this.f66131Z);
        this.f66100Q.setOnClickListener(this.f66131Z);
        this.f66103R.setOnClickListener(this.f66131Z);
        this.f66054B1.addOnScrollListener(new C18346b3());
        this.f66054B1.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.mobile.note.ui.f2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return ShowNoteFragmentNew2.m72078q9(this.f66782a, view2, motionEvent);
            }
        });
        View viewFindViewById5 = view.findViewById(C8207R.id.viewLoading);
        this.f66198r = viewFindViewById5;
        viewFindViewById5.setVisibility(8);
        this.f66198r.setBackgroundColor(getResources().getColor(C8207R.color.white));
        View viewFindViewById6 = view.findViewById(C8207R.id.viewReload);
        this.f66202s = viewFindViewById6;
        viewFindViewById6.setVisibility(8);
        this.f66202s.setOnClickListener(this.f66131Z);
        this.f66206t = (TextView) view.findViewById(C8207R.id.tv_to_edit);
        this.f66109T = (TextView) view.findViewById(C8207R.id.tvImageCount);
        int i11 = C10883e.f36861j;
        if (this.f66056C == C10883e.f36823G) {
            this.f66179m1 = true;
            this.f66143c0 = this.f66162i.getIntent().getLongExtra(C33668q.f128739i, 0L);
            this.f66167j1 = this.f66162i.getIntent().getStringExtra(RemoteMessageConst.MSGID);
            this.f66066F.setOrders(2);
        }
        ImageView imageView2 = (ImageView) view.findViewById(C8207R.id.btnSelectImage);
        this.f66106S = imageView2;
        imageView2.setOnClickListener(this.f66131Z);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(C8207R.id.rlLoadAll);
        this.f66214v = relativeLayout2;
        relativeLayout2.setOnClickListener(this.f66131Z);
        Button button = (Button) this.f66093O.findViewById(C8207R.id.btn_smilies);
        this.f66147d1 = button;
        button.setVisibility(8);
        this.f66147d1.setOnClickListener(new ViewOnClickListenerC18351c3(this, c18415r));
        this.f66183n1 = (ScreenCastController) view.findViewById(C8207R.id.screen_control);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oe */
    public void m72070oe() {
        this.f66139b0 = 0;
        this.f66143c0 = 0L;
        this.f66175l1 = 1;
        this.f66124X0 = true;
        this.f66212u2 = "";
        this.f66056C = 0;
        this.f66220w2 = 0;
        this.f66194q.clear();
        this.f66223x2 = 0;
        m72264xe();
        this.f66058C1.m70094o2(true);
        this.f66214v.setVisibility(8);
        this.f66058C1.m70084e2(8);
        NoteDetailAdapter noteDetailAdapter = this.f66058C1;
        if (noteDetailAdapter != null) {
            noteDetailAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pd */
    public void m72076pd(TopicReply reply, TopicReply parentReply) {
        m72082qd(reply, parentReply, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qd */
    public void m72082qd(TopicReply reply, TopicReply parentReply, int position) {
        m72265xf(true);
        this.f66078J = reply;
        this.f66224y = parentReply;
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data == null || img_data.size() <= 0) {
            m72179Ud(0, position);
        } else {
            m72179Ud(1, position);
        }
    }

    /* renamed from: td */
    private int m72099td(List<Parcelable> replyList) {
        for (int i11 = 0; i11 < replyList.size(); i11++) {
            Parcelable parcelable = replyList.get(i11);
            if (parcelable instanceof TopicReply) {
                TopicReply topicReply = (TopicReply) parcelable;
                if (topicReply.getId() == this.f66143c0) {
                    m72154Je(topicReply, i11);
                    return i11;
                }
            }
        }
        return -1;
    }

    /* renamed from: ud */
    private int m72106ud(List<TopicReply> replyList) {
        for (int i11 = 0; i11 < replyList.size(); i11++) {
            if (replyList.get(i11).getId() == this.f66143c0) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: Ie */
    public final void m72152Ie(TopicReply parent) {
        m72154Je(parent, -1);
    }

    /* renamed from: Od */
    public final String m72163Od() {
        OperationAuth operationAuth;
        int i11;
        this.f66184n2 = new NoteHeadInfo();
        if (C26117w.m106867s(this.f66229z2)) {
            this.f66184n2.setIsSummary(1);
        } else {
            this.f66184n2.setIsSummary(0);
            this.f66184n2.setReceiveParams(m72156Ld(this.f66052A2));
            this.f66184n2.setCcParams(m72156Ld(this.f66055B2));
        }
        this.f66184n2.setWebtype(1);
        TeachPlanData teachPlanData = this.f66228z1;
        String strM107913D = "";
        if (teachPlanData != null) {
            OperationAuth operation = teachPlanData.getOperation();
            TeachPlan plan = this.f66228z1.getPlan();
            if (plan != null) {
                this.f66184n2.setPuid(plan.getPuid());
                this.f66184n2.setCid(this.f66225y1);
                this.f66184n2.setContent("");
                this.f66184n2.setCreateName(plan.getCreateName());
                this.f66184n2.setCreateTime(m71940Jd(plan.getInsertTime()));
                this.f66184n2.setTitle(plan.getTitle());
                this.f66184n2.setReadCount("0");
                this.f66184n2.setUpdateText("");
                this.f66184n2.setOpenedState(3);
                this.f66184n2.setUpdateTime(m71940Jd(plan.getUpdateTime()));
                if (operation.getDelete() == 1) {
                    this.f66184n2.setHasDelete(1);
                } else {
                    this.f66184n2.setHasDelete(0);
                }
                this.f66184n2.setHasRecall(1);
                if (operation.getUpdate() == 0) {
                    this.f66184n2.setHasEdit(1);
                } else {
                    this.f66184n2.setHasEdit(0);
                }
                this.f66184n2.setHasReader(1);
                this.f66184n2.setCanSeeReadCount(0);
                this.f66184n2.setCanClickReadCount(0);
            }
        } else {
            LessonPlan lessonPlan = this.f66113U1;
            if (lessonPlan == null) {
                this.f66184n2.setPuid(this.f66174l.getCreaterPuid());
                this.f66184n2.setCid(this.f66174l.getCid());
                this.f66184n2.setContent("");
                this.f66184n2.setTitle(this.f66174l.getTitle());
                this.f66184n2.setCreateName(this.f66174l.getCreaterName());
                this.f66184n2.setCreateTime(m71940Jd(this.f66174l.getCreateTime()));
                this.f66184n2.setReadCount(this.f66174l.getReadPersonCount() + "");
                if (!C26117w.m106867s(this.f66174l.getS_readcount())) {
                    this.f66184n2.setS_readcount(this.f66174l.getS_readcount());
                }
                this.f66184n2.setUpdateText("");
                this.f66184n2.setTransInfo(this.f66174l.getTransInfo());
                if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f66174l.getCreaterPuid()) || C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), this.f66174l.getUserId())) {
                    m72220hf();
                    NoteInfo noteInfo = this.f66174l;
                    if (noteInfo == null || noteInfo.getEditStatus() == 2) {
                        this.f66184n2.setHasDelete(1);
                        this.f66184n2.setHasEdit(1);
                    } else {
                        this.f66184n2.setHasDelete(0);
                        this.f66184n2.setHasEdit(0);
                    }
                } else {
                    this.f66184n2.setHasDelete(1);
                    this.f66184n2.setHasEdit(1);
                }
                this.f66184n2.setHasReader(0);
                this.f66184n2.setCanSeeReadCount(this.f66174l.getShowRead());
                this.f66184n2.setCanClickReadCount(this.f66174l.getCanClickReadCount());
                if (C26117w.m106867s(this.f66059C2) || !C26117w.m106852d(this.f66059C2, "1") || this.f66062D2 == -1) {
                    this.f66184n2.setHasRecall(1);
                } else {
                    this.f66184n2.setHasRecall(0);
                }
                UserAuth userAuth = this.f66174l.getUserAuth();
                if (userAuth != null && (operationAuth = userAuth.getOperationAuth()) != null && operationAuth.getDelete() == 1) {
                    this.f66184n2.setHasDelete(0);
                }
                if (this.f66053B == C10883e.f36858h0) {
                    this.f66184n2.setHasDelete(1);
                    this.f66184n2.setHasEdit(1);
                    this.f66184n2.setHasReader(1);
                    this.f66184n2.setCanSeeReadCount(0);
                    this.f66184n2.setCanClickReadCount(0);
                }
                this.f66184n2.setOpenedState(this.f66174l.getOpenedState());
                if (!C26117w.m106867s(this.f66229z2)) {
                    this.f66184n2.setHasDelete(1);
                    this.f66184n2.setOpenedState(3);
                }
                this.f66184n2.setUpdateTime(m71940Jd(this.f66174l.getUpdateTime()));
                this.f66184n2.setReadStatisticUrl(m72259wd(this.f66174l.getReadStatisticUrl()));
            } else if (lessonPlan != null) {
                this.f66184n2.setPuid(this.f66113U1.getCreateUid() + "");
                this.f66184n2.setCid(this.f66113U1.getId() + "");
                this.f66184n2.setContent("");
                this.f66184n2.setCreateName(this.f66113U1.getCreateName());
                this.f66184n2.setCreateTime(m71940Jd(this.f66113U1.getCreateTime()));
                this.f66184n2.setReadCount("0");
                this.f66184n2.setUpdateText("");
                this.f66184n2.setOpenedState(3);
                this.f66184n2.setUpdateTime(m71940Jd(this.f66113U1.getUpdateTime()));
                this.f66184n2.setHasDelete(1);
                this.f66184n2.setHasRecall(1);
                if (C26117w.m106852d(this.f66113U1.getCreateUid() + "", AccountManager.m97946E().m97969F().getPuid()) || (i11 = this.f66215v1) == 1 || i11 == 2) {
                    this.f66184n2.setHasEdit(0);
                } else {
                    this.f66184n2.setHasEdit(1);
                }
                this.f66184n2.setHasReader(1);
                this.f66184n2.setCanSeeReadCount(0);
                this.f66184n2.setCanClickReadCount(0);
            }
        }
        try {
            NoteHeadInfo noteHeadInfo = (NoteHeadInfo) C22765e0.m91329a(this.f66184n2);
            if (this.f66092N2) {
                noteHeadInfo.setHasDelete(1);
            }
            strM107913D = C41243d.m166798a().m107913D(noteHeadInfo);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        m72207df(this.f66092N2);
        return strM107913D;
    }

    /* renamed from: Oe */
    public void m72164Oe(String data) {
        m72167Pe(data, false);
    }

    /* renamed from: Tc */
    public final void m72175Tc(NoteInfo note) {
        if (note != null) {
            if (note.getEditStatus() == 5 || note.getEditStatus() == 2) {
                this.f66198r.setVisibility(8);
                return;
            }
            if (note.getEditStatus() == 3 || note.getEditStatus() == 1 || note.getEditStatus() == 4) {
                if (this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                    this.f66067F1.m74360p();
                }
                C17373o.m67576n(this.f66162i).m67579j(note.getCid(), null);
                m72169Qe(note, true);
                return;
            }
            this.f66136a1 = note.getCreaterPuid();
            this.f66132Z0 = note.getCreaterId();
        }
        if (!this.f66097P0 && C33960f.m137137m(this.f66178m) && !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f66136a1) && !C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), this.f66132Z0)) {
            m72145Fd();
            return;
        }
        if (this.f66097P0 || note == null) {
            m72136Cd(0);
            return;
        }
        TData<NoteInfo> tData = new TData<>();
        tData.setResult(1);
        tData.setData(note);
        m72200ae(tData, true, true);
    }

    /* renamed from: Td */
    public void m72176Td(int position) {
        m72179Ud(0, position);
    }

    /* renamed from: bd */
    public void m72202bd(int pos) {
        this.f66079J1 = null;
        if (this.f66150e1) {
            m72238nd(pos, "");
        } else {
            m72203be();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return false;
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout.InterfaceC18850i
    /* renamed from: r2 */
    public boolean mo71811r2(NoteDetailRefreshLayout refreshLayout) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Bd */
    public String m71904Bd() {
        String str = C26117w.m106867s(this.f66182n) ? this.f66178m : this.f66182n;
        return (this.f66174l == null || !C26117w.m106867s(str)) ? str : this.f66174l.getCid();
    }

    /* renamed from: Hd */
    private void m71929Hd() {
        C7988k0 c7988k0;
        int i11 = this.f66053B;
        if ((i11 == C10883e.f36856g0 || i11 == C10883e.f36860i0) && (c7988k0 = this.f66187o1) != null) {
            c7988k0.m30321o0(new C18409p1());
        }
    }

    /* renamed from: Hf */
    private void m71930Hf() {
        View view = this.f66210u;
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC18419s());
        }
    }

    /* renamed from: Jd */
    private String m71940Jd(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: Kd */
    private List<String> m71945Kd() {
        ArrayList arrayList = new ArrayList();
        List<TopicReply> list = this.f66194q;
        if (list != null) {
            Iterator<TopicReply> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getCreaterPuid() + "");
            }
        }
        return arrayList;
    }

    /* renamed from: Ke */
    private void m71946Ke(String attchmentId, int upload, int total) {
        C7988k0 c7988k0 = this.f66187o1;
        if (c7988k0 != null) {
            c7988k0.m30232K2(attchmentId, upload, total, 1, total);
        }
        m72244pg(attchmentId, upload, total, 1, total);
    }

    /* renamed from: Kf */
    private void m71947Kf(boolean isLocal) {
        NoteDetailWebView noteDetailWebView = this.f66064E1;
        if (noteDetailWebView == null) {
            return;
        }
        noteDetailWebView.setWebViewClient(new C18349c1(isLocal));
    }

    /* renamed from: Lf */
    private void m71952Lf() {
        C37267a c37267a = new C37267a();
        c37267a.mo153228a(this.f66064E1, -1);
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
        this.f66208t2 = c17377s;
        c17377s.m67643f(c34976l);
        this.f66208t2.m67642e(this.f66054B1, this.f66064E1);
        this.f66064E1.setWebChromeClient(c34976l);
        this.f66064E1.setHorizontalScrollBarEnabled(false);
        this.f66064E1.setVerticalScrollBarEnabled(false);
        m71965Oc();
    }

    /* renamed from: Oc */
    private void m71965Oc() {
        if (C2982g.m4431a("FORCE_DARK")) {
            try {
                this.f66064E1.setBackgroundColor(0);
                if (C22002o.m87784a().m87790f(getContext())) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        WebSettingsCompat.setAlgorithmicDarkeningAllowed(this.f66064E1.getSettings(), true);
                        return;
                    } else {
                        WebSettingsCompat.setForceDark(this.f66064E1.getSettings(), 2);
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    WebSettingsCompat.setAlgorithmicDarkeningAllowed(this.f66064E1.getSettings(), false);
                } else {
                    WebSettingsCompat.setForceDark(this.f66064E1.getSettings(), 0);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Pc */
    private void m71969Pc(List<AttDomView> attDomViewList) {
        NoteDetailWebView noteDetailWebView = this.f66064E1;
        if (noteDetailWebView != null) {
            noteDetailWebView.removeAllViews();
            this.f66155f3.m102705q().m102755a();
            for (AttDomView attDomView : attDomViewList) {
                if (attDomView.getAttachmentView() instanceof AttVideoDomView) {
                    ((AttVideoDomView) attDomView.getAttachmentView()).setVideoListener(this.f66165i3);
                    this.f66155f3.m102705q().m102762h(attDomView);
                }
                AttDOMRect domBounds = attDomView.getAttachmentDom().getDomBounds();
                attDomView.setOnAttPreClickListener(this.f66158g3);
                attDomView.setOnAttLongClickListener(this.f66161h3);
                this.f66064E1.addView(attDomView, new AbsoluteLayout.LayoutParams(domBounds.getWidth(), domBounds.getHeight(), (int) domBounds.getX(), (int) domBounds.getY()));
            }
            m72094sf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pf */
    public void m71970Pf() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getResources().getString(C8207R.string.close_ppt)).m24869N(getResources().getString(C8207R.string.screen_cast_status), new DialogInterfaceOnClickListenerC18370g2()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: Qd */
    private long m71974Qd(File file) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        int duration;
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(file.getPath());
            mediaPlayer.prepare();
            duration = mediaPlayer.getDuration() / 1000;
        } catch (IOException e11) {
            e11.printStackTrace();
            duration = 0;
        }
        return duration;
    }

    /* renamed from: Rd */
    private void m71979Rd() {
        if (C26117w.m106867s(this.f66071G2)) {
            try {
                C18593k.m73095B("MOBILE", C26117w.m106865q(this.f66182n) ? this.f66178m : this.f66182n, System.currentTimeMillis()).observe(getViewLifecycleOwner(), new C18447z());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Re */
    private void m71980Re() {
        WebViewerParams webViewerParams = new WebViewerParams();
        if (C26117w.m106867s(this.f66211u1)) {
            webViewerParams.setUrl(C21883s.m86631C5(this.f66207t1));
        } else {
            webViewerParams.setUrl(C21883s.m86616B5(this.f66211u1));
        }
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sc */
    public void m71984Sc(final List<TopicReply> topicReplyList) {
        if (topicReplyList != null) {
            Iterator<TopicReply> it = topicReplyList.iterator();
            while (it.hasNext()) {
                this.f66140b1.m64782h(it.next().getAttachment());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Uc */
    public int m71991Uc() {
        int i11 = this.f66139b0;
        if (i11 - 1 <= 0) {
            return 0;
        }
        return ((i11 - 1) / 20) * 20;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: We */
    public void m71998We() {
        Audio audio = new Audio();
        audio.setId(C26117w.m106865q(this.f66182n) ? this.f66178m : this.f66182n);
        audio.setTitle(C26117w.m106867s(this.f66174l.getTitle()) ? "无标题" : this.f66174l.getTitle());
        audio.setData(Uri.parse(this.f66071G2));
        ArrayList arrayList = new ArrayList();
        arrayList.add(audio);
        C37919o.m156025q(requireContext()).m156032n(getActivity(), arrayList, 0, 0);
        if (C37919o.m156025q(requireContext()).m156026f().m23289G()) {
            return;
        }
        try {
            C37919o.m156025q(requireContext()).m156026f().m23292J().m23109v(getViewLifecycleOwner(), new C18391l());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: af */
    private void m72013af() {
        m72246qf("----------refresh---------");
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo != null && ((noteInfo.getEditStatus() == 3 || this.f66174l.getEditStatus() == 1 || this.f66174l.getEditStatus() == 4) && C26117w.m106852d(this.f66174l.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()))) {
            if (this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                this.f66067F1.m74360p();
                return;
            }
            return;
        }
        this.f66097P0 = true;
        this.f66124X0 = true;
        this.f66212u2 = "";
        this.f66175l1 = 1;
        this.f66216v2 = 0;
        this.f66223x2 = 0;
        this.f66091N1 = true;
        this.f66194q.clear();
        m72250se();
    }

    /* renamed from: bc */
    public static /* synthetic */ int m72016bc(ShowNoteFragmentNew2 showNoteFragmentNew2) {
        int i11 = showNoteFragmentNew2.f66218w;
        showNoteFragmentNew2.f66218w = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cg */
    public void m72022cg() {
        if (this.f66194q == null) {
            return;
        }
        Collections.sort(this.f66194q, new C18449z1());
    }

    /* renamed from: dd */
    private void m72026dd(String content, ValueCallback<String> callback) {
        int i11 = this.f66053B;
        if (i11 == C10883e.f36860i0 || i11 == C10883e.f36856g0) {
            if (callback != null) {
                callback.onReceiveValue(content);
            }
        } else {
            if (this.f66155f3 == null) {
                this.f66155f3 = new AttDomHelper(getContext(), this.f66064E1);
            }
            this.f66155f3.m102699k(content, callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: de */
    public void m72027de() {
        int i11 = this.f66053B;
        if ((i11 != C10883e.f36891y || i11 == C10883e.f36814A || i11 == C10883e.f36893z) && C26117w.m106867s(this.f66110T1) && C26117w.m106867s(this.f66225y1) && C26117w.m106867s(this.f66229z2)) {
            NoteInfo noteInfo = this.f66174l;
            if (noteInfo != null && noteInfo.getParent() != null && this.f66174l.getParent().getCategory() == 5) {
                this.f66107S1.setTextColor(-13421773);
                this.f66107S1.setText(this.f66174l.getParent().getName());
                this.f66107S1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_subject_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            NoteInfo noteInfo2 = this.f66174l;
            if (noteInfo2 == null || noteInfo2.getOpenedState() <= 0) {
                this.f66107S1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_detail_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                this.f66107S1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_detail_title_public_icon), (Drawable) null, (Drawable) null, (Drawable) null);
            }
            if (!C26117w.m106867s(this.f66119W)) {
                this.f66107S1.setTextColor(-16737793);
                this.f66107S1.setText(this.f66119W);
                if (this.f66053B == C10883e.f36858h0 || !this.f66099P2) {
                    this.f66107S1.setTextColor(-13421773);
                    return;
                }
                return;
            }
            this.f66107S1.setTextColor(-16737793);
            this.f66107S1.setText(getString(C8207R.string.comment_root_folder));
            int i12 = this.f66053B;
            if (i12 == C10883e.f36858h0 || i12 == C10883e.f36891y || !this.f66099P2) {
                this.f66107S1.setTextColor(-13421773);
            }
        }
    }

    /* renamed from: dg */
    private void m72028dg() {
        this.f66058C1.m70094o2(true);
    }

    /* renamed from: ef */
    private void m72032ef() {
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null) {
            return;
        }
        if (C26117w.m106852d(noteInfo.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            this.f66101Q1.setVisibility(8);
            this.f66104R1.setVisibility(0);
            this.f66104R1.setClickable(true);
            this.f66104R1.setEnabled(true);
            return;
        }
        this.f66101Q1.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f66101Q1.setText(C8207R.string.save);
        this.f66101Q1.setTextColor(-16737793);
        this.f66101Q1.setBackgroundResource(C8096R.drawable.cl_toolbar_action_background_border_blue);
        this.f66101Q1.setPadding(1, 1, 1, 1);
        this.f66101Q1.setOnClickListener(new ViewOnClickListenerC18418r2());
        this.f66101Q1.setVisibility(0);
        this.f66101Q1.setEnabled(true);
        this.f66104R1.setVisibility(0);
        this.f66104R1.setClickable(true);
        this.f66104R1.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gd */
    public void m72039gd() {
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null) {
            return;
        }
        C18597o.m73184a(this.f66162i, noteInfo.getCid(), false, new C18399n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ig */
    public void m72047ig() {
        if (this.f66224y == null) {
            if (this.f66069G.size() >= 9) {
                C6518a.m23606k(this.f66162i, "评论最多只能添加9张图片").m23623s();
                return;
            }
        } else if (this.f66069G.size() >= 3) {
            C6518a.m23606k(this.f66162i, "回复评论最多只能添加3张图片").m23623s();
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: kg */
    public void m72054kg() {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        PowerfulRecyclerView powerfulRecyclerView = this.f66054B1;
        if (powerfulRecyclerView == null || powerfulRecyclerView.getVisibility() != 0) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.f66054B1.getLayoutManager();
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
            this.f66054B1.scrollToPosition(10);
        }
        this.f66054B1.postDelayed(new RunnableC18411q(), 20L);
        this.f66128Y0.setVisibility(8);
    }

    /* renamed from: og */
    private void m72071og(List<TopicImage> pSelectedImgs) {
        int i11;
        int i12;
        if (pSelectedImgs == null || pSelectedImgs.isEmpty()) {
            return;
        }
        for (int size = pSelectedImgs.size() - 1; size >= 0; size--) {
            TopicImage topicImage = pSelectedImgs.get(size);
            String localPath = topicImage.getLocalPath();
            if (!C26117w.m106865q(localPath)) {
                if (this.f66187o1 != null) {
                    String string = UUID.randomUUID().toString();
                    NoteImage noteImage = new NoteImage();
                    noteImage.setCode(string);
                    noteImage.setLocalPath(localPath);
                    m72243pf(noteImage);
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
                    this.f66187o1.m30217F2(uriFromFile.toString(), noteImage.getCode(), topicImage.getPosition(), i14, i13);
                }
                C6335d.m22919d().mo22909i("HtmlEditor", "已替换的图片：" + topicImage.getPosition() + "，" + localPath);
            }
        }
        this.f66187o1.m30306j0(new C18394l2());
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ff  */
    /* renamed from: pe */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m72077pe() {
        int i11;
        Map<String, String> mapM54417h = this.f66112U.m54417h("note_" + this.f66178m);
        if (mapM54417h != null) {
            String str = mapM54417h.get("replyContent");
            if (!C26117w.m106867s(str)) {
                this.f66096P.setHint(SmileUtils.getSmiledTextByIconSize(getContext(), str, 20));
            } else if (C26117w.m106867s(this.f66229z2)) {
                this.f66096P.setHint(getString(C8207R.string.reply_note_hint));
            } else {
                this.f66096P.setHint(getString(C8207R.string.pcenter_letter_reply));
            }
            String str2 = mapM54417h.get("images");
            if (!C26117w.m106865q(str2)) {
                try {
                    ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(str2, new C18402n2().m2969g());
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
                                    List list = (List) C41243d.m166798a().m107936s(str2, new C18406o2().m2969g());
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
                                m72151He();
                            }
                        }
                    }
                } catch (Exception e13) {
                    e = e13;
                    i11 = 0;
                }
                if (i11 <= 0) {
                    this.f66109T.setText(i11 + "");
                    this.f66109T.setVisibility(0);
                } else {
                    this.f66109T.setVisibility(8);
                    this.f66109T.setText("");
                }
            }
        } else {
            if (C26117w.m106867s(this.f66229z2)) {
                this.f66096P.setHint(getString(C8207R.string.reply_note_hint));
            } else {
                this.f66096P.setHint(getString(C8207R.string.pcenter_letter_reply));
            }
            this.f66109T.setVisibility(8);
            this.f66109T.setText("");
        }
        m72151He();
    }

    /* renamed from: rd */
    private void m72087rd() {
        List<TopicReply> list = this.f66194q;
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (TopicReply topicReply : this.f66194q) {
            arrayList.clear();
            arrayList.add(topicReply);
            List<TopicReply> second_data = topicReply.getSecond_data();
            if (second_data == null || second_data.isEmpty()) {
                this.f66190p.addAll(arrayList);
            } else if (topicReply.isExpend() || second_data.size() <= 5) {
                arrayList.addAll(second_data);
                this.f66190p.addAll(arrayList);
            } else if (this.f66056C != C10883e.f36823G || this.f66143c0 == 0 || this.f66123X || m72106ud(second_data) < 5) {
                arrayList.addAll(second_data.subList(0, 5));
                this.f66190p.addAll(arrayList);
                NoteReplyMoreBean noteReplyMoreBean = new NoteReplyMoreBean();
                noteReplyMoreBean.setTopicReply(topicReply);
                this.f66190p.add(noteReplyMoreBean);
            } else {
                topicReply.setExpend(true);
                arrayList.addAll(second_data);
                this.f66190p.addAll(arrayList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rf */
    public void m72089rf() {
        if (!C33960f.m137127c(this.f66211u1)) {
            m72088re(false);
        } else {
            this.f66201r3 = true;
            m72157Le();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sf */
    public void m72094sf() {
        NoteDetailHeaderView noteDetailHeaderView = this.f66061D1;
        if (noteDetailHeaderView == null || this.f66155f3 == null) {
            return;
        }
        this.f66155f3.m102705q().m102763i(((ViewGroup) noteDetailHeaderView.getParent()).getTop());
    }

    /* renamed from: te */
    private void m72100te() {
        if (this.f66169j3 == null) {
            C21127j c21127j = new C21127j(this.f66162i, this.f66166j);
            this.f66169j3 = c21127j;
            c21127j.m83501h(new C18441x1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ve */
    public void m72111ve() {
        this.f66166j.destroyLoader(12);
        this.f66202s.setVisibility(8);
        this.f66198r.setVisibility(0);
        NoteInfo noteInfo = this.f66174l;
        String strM87252sb = C21883s.m87252sb(AccountManager.m97946E().m97969F().getPuid(), this.f66143c0, "", noteInfo == null ? this.f66178m : noteInfo.getCid());
        Bundle bundle = new Bundle();
        bundle.putString("url", strM87252sb);
        this.f66166j.initLoader(12, bundle, new C18371g3(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yd */
    public void m72124yd() {
        AttDomHelper attDomHelper = this.f66155f3;
        if (attDomHelper != null) {
            attDomHelper.m102710v();
            if (this.f66155f3.m102706r()) {
                this.f66155f3.m102703o().observe(this, new Observer() { // from class: com.chaoxing.mobile.note.ui.g2
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        ShowNoteFragmentNew2.m72061n9(this.f66850a, (List) obj);
                    }
                });
            }
        }
    }

    /* renamed from: ze */
    public static ShowNoteFragmentNew2 m72129ze(Bundle args) {
        ShowNoteFragmentNew2 showNoteFragmentNew2 = new ShowNoteFragmentNew2();
        showNoteFragmentNew2.setArguments(args);
        return showNoteFragmentNew2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zf */
    public void m72130zf(List<TopicImage> selectedBmp) {
        if (selectedBmp == null || selectedBmp.isEmpty()) {
            return;
        }
        NoteInfo noteInfo = this.f66174l;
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

    /* renamed from: Ad */
    public NoteInfo m72131Ad() {
        return this.f66174l;
    }

    /* renamed from: Ae */
    public final Resource m72132Ae(NoteInfo noteInfo) {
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
        String noteTitle = noteInfo.getNoteTitle(this.f66162i);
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

    /* renamed from: Af */
    public final void m72133Af() {
        String str = "[教案] " + this.f66113U1.getCourseName();
        int iIndexOf = str.indexOf("[教案]");
        this.f66107S1.setTextColor(-16737793);
        if (iIndexOf >= 0) {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new C18433v1(), iIndexOf, iIndexOf + 4, 33);
            this.f66107S1.setText(spannableString);
        }
    }

    /* renamed from: Be */
    public final void m72134Be() {
        if (this.f66053B == C10883e.f36860i0) {
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            HashMap<String, String> map = new HashMap<>();
            map.put("courseId", this.f66207t1);
            if (C33960f.m137137m(this.f66211u1)) {
                map.put("classId", this.f66211u1);
            }
            map.put("teachingPlanId", this.f66110T1);
            map.put("uid", AccountManager.m97946E().m97969F().getPuid());
            map.put("opt", "0");
            classCastScreenManagerM101093h.m101110O(map);
        }
    }

    /* renamed from: Bf */
    public final void m72135Bf(boolean isLocal, boolean updateContent, boolean isPreload, ValueCallback<String> callback) {
        m72246qf("----------setNewEditBodyData---------isLocal====" + isLocal + "-----updateContent====" + updateContent + "----isPreload===" + isPreload);
        this.f66184n2 = new NoteHeadInfo();
        TeachPlanData teachPlanData = this.f66228z1;
        if (teachPlanData != null) {
            TeachPlan plan = teachPlanData.getPlan();
            String title = plan.getTitle();
            if (!C26117w.m106867s(title)) {
                title = title.replaceAll("\\n", "<br>").replaceAll("'", "&apos;");
            }
            m72163Od();
            if (this.f66187o1 != null) {
                String content = plan.getContent();
                this.f66184n2.setTitle(title);
                this.f66184n2.setContent(content);
                m72209ee(this.f66184n2, isLocal, isPreload, callback);
                return;
            }
            return;
        }
        LessonPlan lessonPlan = this.f66113U1;
        if (lessonPlan != null) {
            String name = lessonPlan.getName();
            if (!C26117w.m106867s(name)) {
                name = name.replaceAll("\\n", "<br>").replaceAll("'", "&apos;");
            }
            m72163Od();
            if (this.f66187o1 != null) {
                String teachPlanContent = this.f66113U1.getTeachPlanContent();
                this.f66184n2.setTitle(name);
                this.f66184n2.setContent(teachPlanContent);
                m72209ee(this.f66184n2, isLocal, isPreload, callback);
                return;
            }
            return;
        }
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null || noteInfo.getEditorData() == null) {
            return;
        }
        String title2 = this.f66174l.getEditorData().getTitle();
        if (C26117w.m106867s(title2) && !C26117w.m106867s(this.f66174l.getTitle())) {
            title2 = this.f66174l.getTitle();
        }
        if (!C26117w.m106867s(title2)) {
            title2 = title2.replaceAll("\\n", "<br>").replaceAll("'", "&apos;");
        }
        m72163Od();
        String content2 = this.f66174l.getEditorData().getContent();
        this.f66184n2.setTitle(title2);
        this.f66184n2.setContent(content2);
        this.f66184n2.setParent(this.f66174l.getParent());
        if (this.f66187o1 != null) {
            if (updateContent) {
                m72209ee(this.f66184n2, isLocal, isPreload, callback);
            } else {
                NoteHeadInfo noteHeadInfo = (NoteHeadInfo) C22765e0.m91329a(this.f66184n2);
                noteHeadInfo.setContent("");
                String strM107913D = C41243d.m166798a().m107913D(noteHeadInfo);
                if (!C26117w.m106867s(strM107913D)) {
                    this.f66187o1.m30256S0(strM107913D);
                }
                if (callback != null) {
                    callback.onReceiveValue(null);
                }
            }
        }
        if (this.f66174l.getCategory() == 1) {
            if (!C26117w.m106852d(this.f66174l.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                m72192Yc();
                return;
            }
            NoteInfo noteInfo2 = this.f66174l;
            if (noteInfo2 == null || noteInfo2.getCategory() != 1 || C26117w.m106867s(this.f66174l.getDraftCid())) {
                this.f66188o2.setVisibility(8);
            } else {
                this.f66188o2.setVisibility(0);
            }
        }
    }

    /* renamed from: Cd */
    public final void m72136Cd(int preloadNoteVersion) {
        int i11;
        String strM86663E7;
        int i12 = this.f66196q2;
        if ((i12 == 1 || i12 == 2) && this.f66204s2) {
            m72253ue();
        }
        this.f66166j.destroyLoader(1);
        if (C26117w.m106865q(this.f66182n)) {
            i11 = preloadNoteVersion;
            strM86663E7 = C21883s.m86722I6(getActivity(), this.f66178m, this.f66196q2, 0, i11, 1080);
        } else {
            i11 = preloadNoteVersion;
            strM86663E7 = C21883s.m86663E7(getActivity(), this.f66182n, this.f66196q2, 1080);
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86663E7);
        if (C33960f.m137137m(this.f66178m)) {
            bundle.putString("noteId", this.f66178m);
            bundle.putInt("preloadNoteVersion", i11);
        }
        this.f66202s.setVisibility(8);
        if (!this.f66097P0) {
            this.f66198r.setVisibility(0);
        }
        this.f66166j.initLoader(1, bundle, new C18386j3(this, null));
    }

    /* renamed from: Ce */
    public final void m72137Ce() {
        if (this.f66053B == C10883e.f36860i0) {
            m72144Ef();
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            HashMap<String, String> map = new HashMap<>();
            map.put("courseId", this.f66207t1);
            if (C33960f.m137137m(this.f66211u1)) {
                map.put("classId", this.f66211u1);
            }
            map.put("teachingPlanId", this.f66110T1);
            map.put("uid", AccountManager.m97946E().m97969F().getPuid());
            map.put("opt", "1");
            classCastScreenManagerM101093h.m101110O(map);
            this.f66183n1.m101356u();
            C8162a.m31304d(getActivity(), this.f66130Y2);
        }
    }

    /* renamed from: Cf */
    public final void m72138Cf(NoteInfo note, boolean isLocal, boolean isPreload) {
        m72246qf("----------setNoteBody()---------isLocal===" + isLocal + "-----isPreload====" + isPreload);
        if (isPreload) {
            C16351k.m63141b("openNote", "开始处理笔记正文");
        }
        if (this.f66053B == C10883e.f36858h0) {
            this.f66174l = note;
        } else if (note != null) {
            if (!this.f66097P0 && this.f66174l != null && note.getVersion() == this.f66174l.getVersion()) {
                m72246qf("----------setNoteBody()---------copySomeData===");
                m72211fd(note);
                this.f66171k1 = isLocal;
                this.f66068F2 = isPreload;
                if (!isLocal) {
                    m72207df(this.f66092N2);
                }
                m72193Yd(isLocal, false, isPreload);
                if (isPreload) {
                    m72136Cd(note.getVersion());
                    return;
                }
                return;
            }
            this.f66174l = note;
        }
        C40496a.m164886b().mo31222a(new C18344b1()).mo31204a(this, new C18339a1(isLocal, isPreload, note));
    }

    /* renamed from: Dd */
    public final void m72139Dd(int pos) {
        C18593k.m73127x(this.f66162i, 1080, this.f66174l.getCid(), this.f66174l.getCategory(), new C18436w0(pos));
    }

    /* renamed from: Df */
    public final void m72141Df(boolean isLocal, boolean isPreload) {
        m72246qf("----------setNoteData---------isLocal===" + isLocal + "----isPreload===" + isPreload + "---firstIn===" + this.f66091N1);
        if (C26119y.m106919e0(this.f66162i)) {
            return;
        }
        if (this.f66228z1 != null || this.f66113U1 != null) {
            this.f66091N1 = false;
            m71929Hd();
            this.f66125X1.setVisibility(0);
            this.f66093O.setVisibility(8);
            m72207df(this.f66092N2);
            if (this.f66113U1 != null && this.f66187o1.m30280a1()) {
                this.f66117V1.setVisibility(0);
                m72017bf();
            }
            this.f66198r.setBackgroundColor(getResources().getColor(C8207R.color.transparent));
            this.f66198r.setVisibility(8);
            m72251sg();
            return;
        }
        this.f66195q1.m29275j(this.f66174l.getAttachment());
        if (isLocal) {
            this.f66125X1.setVisibility(8);
            this.f66093O.setVisibility(8);
        } else {
            if (this.f66091N1) {
                m72264xe();
            }
            this.f66125X1.setVisibility(0);
            m72254uf();
        }
        m72207df(this.f66092N2);
        C18415r c18415r = null;
        if (this.f66174l.getIsPraise() == 0) {
            this.f66100Q.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f66100Q.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.bar_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        m72258vg(this.f66174l);
        C17381o c17381o = this.f66114U2;
        if (c17381o != null) {
            c17381o.mo67677d(this.f66174l);
        }
        this.f66190p.clear();
        if (!this.f66191p1) {
            this.f66058C1.m18601i1(this.f66061D1);
        }
        m72155Jf();
        this.f66070G1.m74636r("");
        this.f66058C1.m18555N1(this, this.f66054B1);
        this.f66058C1.m70086g2(this.f66174l);
        this.f66058C1.m70098s2(this.f66174l.getUserAuth());
        this.f66058C1.m70085f2(isLocal);
        this.f66058C1.m70092m2(this.f66143c0);
        this.f66058C1.m70096q2(this.f66159h1);
        this.f66058C1.m70093n2(this.f66066F.getOrders());
        this.f66058C1.m70087h2(new C18376h3(this, c18415r));
        this.f66058C1.m70088i2(this.f66118V2);
        this.f66058C1.m70082c2(new C18374h1());
        if (C26117w.m106867s(this.f66229z2)) {
            if (this.f66174l.getParent() == null || this.f66174l.getParent().getCategory() != 5) {
                NoteInfo noteInfo = this.f66174l;
                if (noteInfo == null || noteInfo.getOpenedState() <= 0) {
                    this.f66107S1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_detail_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
                } else {
                    this.f66107S1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_detail_title_public_icon), (Drawable) null, (Drawable) null, (Drawable) null);
                }
            } else {
                this.f66107S1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.note_subject_title_icon), (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
        this.f66058C1.m70097r2(this);
        this.f66058C1.m70091l2(new C18379i1());
        if (isLocal || !C33960f.m137136l(this.f66162i)) {
            this.f66058C1.m18616q1(false);
        } else {
            this.f66058C1.m18616q1(true);
        }
        this.f66058C1.m70083d2(this.f66053B);
        if (!isLocal) {
            m72028dg();
            this.f66104R1.setEnabled(true);
        }
        m72206cf(isLocal);
        this.f66198r.setBackgroundColor(getResources().getColor(C8207R.color.transparent));
        this.f66198r.setVisibility(8);
        if (!this.f66081K || isLocal) {
            return;
        }
        m72176Td(-1);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailWebView.InterfaceC18856b
    /* renamed from: E0 */
    public void mo59833E0() {
        C7988k0 c7988k0;
        if (this.f66174l == null || (c7988k0 = this.f66187o1) == null) {
            return;
        }
        c7988k0.m30345w0(new C18383j0());
    }

    /* renamed from: Ed */
    public final DataHolder m72142Ed() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(m72256vd()).m31238j(true);
    }

    /* renamed from: Ee */
    public void m72143Ee(String cid) {
        C7988k0 c7988k0 = this.f66187o1;
        if (c7988k0 != null) {
            c7988k0.m30315m0(cid, new C18425t1());
        }
    }

    /* renamed from: Fe */
    public final void m72146Fe(NoteInfo noteInfo) {
        if (noteInfo == null) {
            return;
        }
        C17267s.m66914h(this.f66162i, 1, new Gson().m107913D(C13449m.m51839b(this.f66162i, noteInfo)));
    }

    /* renamed from: Ff */
    public void m72147Ff(C18553q0.c onHeJiControlListener) {
        this.f66118V2 = onHeJiControlListener;
    }

    /* renamed from: Gd */
    public final NoticeBody m72148Gd(int tabPosition) {
        TeachPlanBody.TeachPlanType teachPlanType = TeachPlanBody.TeachPlanType.CHANGE_TAB;
        return new NoticeBody(NoticeBody.MsgType.TEACH_PLAN.ordinal(), new TeachPlanBody(teachPlanType, new TeachPlanBody.TeachPlanData(tabPosition, this.f66113U1.getId() + "", teachPlanType.name())));
    }

    /* renamed from: Ge */
    public final void m72149Ge() {
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null) {
            return;
        }
        C18597o.m73187d(this.f66162i, noteInfo.getCid(), new Observer() { // from class: com.chaoxing.mobile.note.ui.e2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShowNoteFragmentNew2.m72083r9(this.f66732a, (C32518b) obj);
            }
        });
    }

    /* renamed from: Gf */
    public void m72150Gf(C17381o onNoteHeJiUiRefreshListener) {
        this.f66114U2 = onNoteHeJiUiRefreshListener;
    }

    /* renamed from: He */
    public void m72151He() {
        C17381o c17381o;
        if (this.f66109T == null || this.f66096P == null || (c17381o = this.f66114U2) == null) {
            return;
        }
        c17381o.mo67679f(m71904Bd(), this.f66109T.getVisibility() == 0 ? this.f66109T.getText() : null, this.f66096P.getHint());
    }

    /* renamed from: If */
    public final void m72153If(TopicReply reply) {
        if (this.f66174l == null) {
            return;
        }
        C18593k.m73100G(getActivity(), reply.getTop() == 1 ? 0 : 1, reply.getUuid(), this.f66174l.getCid(), new C18397m1(reply));
    }

    /* renamed from: Je */
    public final void m72154Je(TopicReply parent, int position) {
        this.f66224y = parent;
        this.f66096P.setHint(getString(C8207R.string.topic_review) + " " + parent.getCreater_name());
        m72151He();
        if (this.f66063E) {
            m72265xf(false);
            this.f66227z = null;
            this.f66078J = null;
        }
        this.f66227z = null;
        m72176Td(position);
    }

    /* renamed from: Jf */
    public final void m72155Jf() {
        ArrayList<Attachment> attachment = this.f66174l.getAttachment();
        if (attachment == null || attachment.isEmpty()) {
            return;
        }
        for (int size = attachment.size(); size > 0; size--) {
            Attachment attachment2 = attachment.get(size - 1);
            if (attachment2.getAttachmentType() == 51) {
                this.f66172k2 = attachment2;
                this.f66186o.postDelayed(new RunnableC18405o1(), 200L);
                m72267ye(attachment2);
                this.f66168j2 = true;
                return;
            }
        }
    }

    /* renamed from: Ld */
    public final ArrayList<NoticePersonnelInfo> m72156Ld(String receiveParams) {
        return !C26117w.m106867s(receiveParams) ? (ArrayList) C41243d.m166798a().m107936s(receiveParams, new C18417r1().m2969g()) : new ArrayList<>();
    }

    /* renamed from: Le */
    public final void m72157Le() {
        String strM139393r = C35143b.m139393r(this.f66207t1, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getFid(), 6);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(strM139393r);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this.f66162i, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65296);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailWebView.InterfaceC18856b
    /* renamed from: M0 */
    public boolean mo59851M0() {
        return this.f66174l != null;
    }

    /* renamed from: Md */
    public final void m72158Md() {
        C18597o.m73185b(this.f66162i, 1080, this.f66178m, new C18435w());
    }

    /* renamed from: Mf */
    public void m72160Mf() {
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null) {
            return;
        }
        if (C26117w.m106852d(noteInfo.getCreaterId(), AccountManager.m97946E().m97969F().getUid()) || !(this.f66174l.getOpenedState() == 0 || this.f66174l.getOpenedState() == 2)) {
            m72162Nf();
        } else {
            m72165Of();
        }
    }

    /* renamed from: Ne */
    public final void m72161Ne(NoteBook noteBook) {
        Intent intent = new Intent(getContext(), (Class<?>) NoteHeJiInfoActivity.class);
        intent.putExtra("noteBook", noteBook);
        startActivityForResult(intent, 65300);
    }

    /* renamed from: Nf */
    public final void m72162Nf() {
        if (this.f66174l == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(2);
        sourceData.setChatAttachment(C13449m.m51839b(this.f66162i, this.f66174l));
        C13449m.m51823M(this.f66162i, sourceData);
    }

    /* renamed from: Of */
    public final void m72165Of() {
        if (this.f66174l == null) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f66162i);
        if (this.f66174l.getOpenedState() == 0) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_private_message));
        } else if (this.f66174l.getOpenedState() == 2) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_limit_message));
        }
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC18431v());
        customerDialog.show();
    }

    /* renamed from: Pd */
    public final UserFlower m72166Pd(int puid) {
        C21127j c21127j = this.f66169j3;
        if (c21127j == null) {
            return null;
        }
        return c21127j.m83497d(puid + "");
    }

    /* renamed from: Qc */
    public final void m72168Qc(String uid, String puid, boolean remove) {
        ValidateFriendActivity.m100024t5(this.f66162i, 65446, uid, puid, remove);
    }

    /* renamed from: Qe */
    public final void m72169Qe(NoteInfo note, boolean isLocal) {
        this.f66202s.setVisibility(8);
        m72065nf(note.getAttachment(), note);
        m72138Cf(note, isLocal, false);
    }

    /* renamed from: Rc */
    public final void m72170Rc() {
        if (this.f66171k1) {
            return;
        }
        List<Parcelable> list = this.f66190p;
        if (list != null && !list.isEmpty()) {
            for (int size = this.f66190p.size() - 1; size >= 0; size--) {
                Parcelable parcelable = this.f66190p.get(size);
                if (parcelable instanceof TopicReply) {
                    this.f66190p.remove(size);
                } else if (parcelable instanceof RecommendNote) {
                    this.f66190p.remove(size);
                } else if (parcelable instanceof NoteReplyMoreBean) {
                    this.f66190p.remove(size);
                } else if (parcelable instanceof Banner) {
                    this.f66190p.remove(size);
                } else if ((parcelable instanceof NoteDetailHeader) && ((NoteDetailHeader) parcelable).getNumber() == 1) {
                    this.f66190p.remove(size);
                }
            }
        }
        RecommendData4Note recommendData4Note = this.f66200r2;
        if (recommendData4Note != null) {
            List<RecommendNote> data = recommendData4Note.getData();
            if (this.f66200r2 != null && data != null && !data.isEmpty()) {
                Banner banner = this.f66200r2.getBanner();
                if (banner == null) {
                    banner = new Banner();
                }
                this.f66190p.add(banner);
                data.get(data.size() - 1).setEnd(true);
                this.f66190p.addAll(data);
            }
        }
        NoteDetailHeader noteDetailHeader = new NoteDetailHeader(1);
        noteDetailHeader.setmNote(this.f66174l);
        this.f66190p.add(noteDetailHeader);
        m72087rd();
        NoteDetailAdapter noteDetailAdapter = this.f66058C1;
        if (noteDetailAdapter != null) {
            noteDetailAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: Rf */
    public final void m72171Rf() {
        ViewOnClickListenerC18541n0 viewOnClickListenerC18541n0 = new ViewOnClickListenerC18541n0(getContext());
        this.f66089M2 = viewOnClickListenerC18541n0;
        viewOnClickListenerC18541n0.m72801c(new C18382j());
        m72237mg();
        this.f66089M2.showAtLocation(getView(), 80, 0, 0);
        C6778g.m24682d().m24684b(this.f66089M2);
    }

    /* renamed from: Sd */
    public final void m72172Sd(CloudDiskFile1 file) {
        if (C26119y.m106919e0(this.f66162i)) {
            return;
        }
        CloudParams cloudParams = new CloudParams();
        cloudParams.setCloudDiskFile(file);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39769n(this.f66162i, cloudParams);
    }

    /* renamed from: Se */
    public final void m72173Se(String notebookCid, String notebookName) {
        if (this.f66174l != null && (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), this.f66174l.getCreaterId()) || TextUtils.equals(AccountManager.m97946E().m97969F().getPuid(), this.f66174l.getCreaterPuid()))) {
            C32825f.m133578j().m133594m(getContext().getApplicationContext(), notebookCid).observe(this, new C18445y1(notebookCid, notebookName));
            return;
        }
        if (C26117w.m106867s(notebookCid)) {
            return;
        }
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null || noteInfo.getOpenedState() != 0) {
            Intent intent = new Intent(this.f66162i, (Class<?>) ShareNoteListActivity.class);
            intent.putExtra("noteBookCid", notebookCid);
            if (this.f66174l != null) {
                notebookName = notebookName + "(" + this.f66174l.getCreaterName() + ")";
            }
            intent.putExtra("noteBookName", notebookName);
            startActivity(intent);
        }
    }

    /* renamed from: Sf */
    public void m72174Sf(int pos, Note note) {
        if (this.f66174l.isCooperate()) {
            m72241od(pos, this.f66174l, true);
            return;
        }
        try {
            m72189Xc(note).observe(getViewLifecycleOwner(), new C18416r0(pos));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Te */
    public final void m72177Te(int rewardCount) {
        if (this.f66174l == null) {
            return;
        }
        Intent intent = new Intent(this.f66162i, (Class<?>) RewardUserListActivity.class);
        intent.putExtra("id", this.f66178m);
        intent.putExtra("rewardCount", rewardCount);
        intent.putExtra("category", "9");
        intent.putExtra("createid", this.f66174l.getCreaterId());
        startActivity(intent);
    }

    /* renamed from: Tf */
    public void m72178Tf() {
        new CustomerDialog(getActivity()).m24858C(getString(C8207R.string.notebook_without_recyclebin_delete_notice)).m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_delete, new DialogInterfaceOnClickListenerC18403o()).show();
    }

    /* renamed from: Ud */
    public void m72179Ud(int inputType, int position) {
        if (C39327a.f143019Y) {
            NoteInfo noteInfo = this.f66174l;
            if ((noteInfo == null || noteInfo.getShowReplyPart() == 1) && this.f66174l != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("parentReply", this.f66224y);
                bundle.putParcelable("editReply", this.f66078J);
                bundle.putString("noteCid", this.f66174l.getCid());
                bundle.putString("noteTitle", this.f66174l.getNoteTitle(this.f66162i));
                bundle.putInt("resultImageWidth", 720);
                bundle.putInt(RemoteMessageConst.INPUT_TYPE, inputType);
                bundle.putInt("canChooseOriginalImg", 1);
                if (this.f66133Z1 == null) {
                    this.f66133Z1 = NoteReplyEditorFragment.m70964gb(bundle);
                }
                this.f66129Y1.setVisibility(this.f66111T2 ? 0 : 8);
                if (C8104e.m30969l().m30986t()) {
                    C8163b.m31316i(this.f66162i.getWindow(), C8104e.m30969l().m30982p(), -1, true);
                } else {
                    C8163b.m31317j(this.f66162i.getWindow(), Integer.MIN_VALUE, true);
                }
                m72140De();
                this.f66133Z1.mo56344Ra(this);
                this.f66148d2.setVisibility(0);
                getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_reply, this.f66133Z1, this.f66065E2).commitAllowingStateLoss();
                this.f66093O.setVisibility(8);
                C17381o c17381o = this.f66114U2;
                if (c17381o != null) {
                    c17381o.mo67674a(this.f66174l, 8);
                }
                if (position >= 0) {
                    this.f66186o.postDelayed(new RunnableC18380i2(position), 300L);
                }
            }
        }
    }

    /* renamed from: Vc */
    public final int m72182Vc() {
        List<TopicReply> list = this.f66194q;
        int i11 = 0;
        if (list != null && !list.isEmpty()) {
            for (TopicReply topicReply : this.f66194q) {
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

    /* renamed from: Vd */
    public void m72183Vd() {
        if (this.f66174l == null) {
            return;
        }
        Intent intent = new Intent(this.f66162i, (Class<?>) NoteBookSelectorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isSave", true);
        Attachment attachmentM51839b = C13449m.m51839b(this.f66162i, this.f66174l);
        if (attachmentM51839b == null) {
            return;
        }
        bundle.putString(SelectPersonFragment.f36769E, DataHolder.m31235r((LifecycleOwner) this.f66162i, NoteInfo.class).m31239k((NoteInfo) C22765e0.m91329a(this.f66174l)).m31238j(true).m31237g());
        bundle.putParcelable("attachment", attachmentM51839b);
        bundle.putInt(C10883e.f36843a, C10883e.f36851e);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65289);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* renamed from: Vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m72185Vf(int pos, NoteImage noteImage) {
        if (this.f66174l == null) {
            return;
        }
        ContentItems contentItems = new ContentItems(this.f66162i);
        contentItems.setContentText(this.f66174l);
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
        m72130zf(arrayList);
        TopicImageViewerActivity.m60135G5(getContext(), arrayList, pos, true);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailWebView.InterfaceC18856b
    /* renamed from: W0 */
    public boolean mo59873W0() {
        if (this.f66174l == null) {
            return false;
        }
        return !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f66174l.getCreaterPuid());
    }

    /* renamed from: Wc */
    public void m72186Wc(C8123e swipeBackPage) {
        if (this.f66053B == C10883e.f36860i0 && !this.f66177l3 && this.f66173k3) {
            swipeBackPage.m31117b();
            m72201ag();
        }
    }

    /* renamed from: Wd */
    public final void m72187Wd(int pos, NoteInfo mNote) {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra("editMode", true);
        intent.putExtra("editPos", pos);
        if (mNote != null) {
            intent.putExtra("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k((Note) C22765e0.m91329a(mNote)).m31238j(true).m31237g());
        }
        intent.putExtra("sends", this.f66052A2);
        intent.putExtra("toccs", this.f66055B2);
        intent.putExtra("summary_uuid", this.f66229z2);
        intent.putExtra("focusPosition", this.f66079J1);
        intent.putExtra("noteBookCid", mNote.getNotebookCid());
        intent.putExtra(C10883e.f36843a, C10883e.f36870n0);
        startActivityForResult(intent, 65288);
    }

    /* renamed from: Wf */
    public void m72188Wf(int pos, List<String> list_image) {
        if (list_image == null || C26119y.m106919e0(this.f66162i)) {
            return;
        }
        C40496a.m164886b().mo31222a(new C18337a(list_image)).mo31204a(this, new C18341a3(pos));
    }

    /* renamed from: Xc */
    public final LiveData<Note> m72189Xc(Note note) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new C18432v0(note)).mo31205b(new C18428u0(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: Xf */
    public final void m72191Xf() {
        CustomerDialog customerDialog = new CustomerDialog(this.f66162i);
        customerDialog.m24879v(this.f66162i.getString(C8207R.string.summary_recall_notice_tip));
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.message_notice_recall, new DialogInterfaceOnClickListenerC18396m0());
        customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC18404o0());
        customerDialog.show();
    }

    /* renamed from: Yc */
    public final void m72192Yc() {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", this.f66174l.getCid());
            jSONObject.put("resourceType", 0);
            jSONArray.put(jSONObject);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        String string = jSONArray.toString();
        if (C26117w.m106867s(string)) {
            return;
        }
        try {
            C18593k.m73107d(getViewLifecycleOwner(), AccountManager.m97946E().m97969F().getPuid(), string, new C18421s1());
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: Yd */
    public final void m72193Yd(boolean isLocal, boolean isUpdateContent, boolean isPreload) {
        NoteInfo noteInfo;
        m72246qf("----------handleConvertData---------isLocal===" + isLocal + "-----isPreload====" + isPreload + "-----isUpdateContent====" + isUpdateContent);
        NoteDetailHeaderView noteDetailHeaderView = this.f66061D1;
        if (noteDetailHeaderView == null || noteDetailHeaderView.getPreloadWebView() == null || this.f66061D1.getPreloadWebView().m4671t() == null) {
            return;
        }
        if (this.f66228z1 == null && (((noteInfo = this.f66174l) == null || noteInfo.getEditorData() == null) && this.f66113U1 == null)) {
            this.f66198r.setBackgroundColor(getResources().getColor(C8207R.color.transparent));
            this.f66198r.setVisibility(8);
            m72141Df(isLocal, isPreload);
            return;
        }
        this.f66191p1 = true;
        if (this.f66187o1 == null) {
            m71947Kf(isLocal);
            this.f66187o1 = new C7988k0(this.f66064E1, m22178i9());
            ((C7997n0) this.f66061D1.getPreloadWebView().m4668o()).m30390c(this.f66187o1);
            this.f66082K1.m72822l(this.f66054B1);
            this.f66082K1.m72823m(this.f66064E1);
            this.f66082K1.m72821k(this.f66187o1);
            this.f66187o1.m30305i2(this);
            this.f66187o1.m30287c2(this.f66211u1);
            this.f66187o1.m30296f2(this.f66207t1);
            this.f66187o1.m30344v2(this.f66215v1);
        }
        if (isPreload) {
            C16351k.m63142c("openNote", "笔记正文处理完成");
            m72246qf("----------handleConvertData---------笔记正文处理完成---");
        }
        m72229kf();
        if (this.f66061D1.getPreloadWebView().m4674x()) {
            m72246qf("----------handleConvertData---------直接加载正文---");
            m72212fe(isLocal, isUpdateContent, isPreload);
        } else {
            if (this.f66061D1.getPreloadWebView().m4673w()) {
                m72246qf("----------handleConvertData---------正在加载html模板等待回调---");
                return;
            }
            C16351k.m63141b("openNote", "开始加载html模板");
            m72246qf("----------handleConvertData---------开始加载html模板---");
            this.f66061D1.getPreloadWebView().m4675y();
        }
    }

    /* renamed from: Ye */
    public void m72194Ye() {
        NoteInfo noteInfo;
        List<TopicReply> list;
        if (this.f66050A || (noteInfo = this.f66174l) == null) {
            return;
        }
        String strM86827Pa = noteInfo.getIsPraise() == 0 ? C21883s.m86827Pa(getActivity(), this.f66178m) : C21883s.m86830Q(getActivity(), this.f66178m);
        int i11 = 0;
        if (this.f66174l.getIsPraise() == 0) {
            this.f66174l.setIsPraise(1);
            NoteInfo noteInfo2 = this.f66174l;
            noteInfo2.setPraise_count(noteInfo2.getPraise_count() + 1);
            this.f66174l.addS_praisecount(1);
            PraiseUser praiseUser = new PraiseUser();
            praiseUser.setUid(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
            praiseUser.setUname(AccountManager.m97946E().m97969F().getName());
            List<PraiseUser> praise_users = this.f66174l.getPraise_users();
            if (praise_users == null) {
                praise_users = new ArrayList<>();
                this.f66174l.setPraise_users(praise_users);
            }
            praise_users.add(0, praiseUser);
        } else {
            this.f66174l.setIsPraise(0);
            if (this.f66174l.getPraise_count() > 0) {
                NoteInfo noteInfo3 = this.f66174l;
                noteInfo3.setPraise_count(noteInfo3.getPraise_count() - 1);
                this.f66174l.delS_praisecount(1);
                List<PraiseUser> praise_users2 = this.f66174l.getPraise_users();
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
        m72258vg(this.f66174l);
        if ((this.f66174l.getPraise_users() == null || this.f66174l.getPraise_users().isEmpty()) && ((list = this.f66194q) == null || list.isEmpty())) {
            this.f66058C1.m70089j2(8);
        }
        if (this.f66174l.getIsPraise() == 0) {
            this.f66100Q.setCompoundDrawablesWithIntrinsicBounds(this.f66162i.getResources().getDrawable(C8207R.drawable.bar_unpraised), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f66100Q.setCompoundDrawablesWithIntrinsicBounds(this.f66162i.getResources().getDrawable(C8207R.drawable.bar_praised), (Drawable) null, (Drawable) null, (Drawable) null);
            m71975Qf();
        }
        C17381o c17381o = this.f66114U2;
        if (c17381o != null) {
            c17381o.mo67677d(this.f66174l);
        }
        NoteDetailAdapter noteDetailAdapter = this.f66058C1;
        if (noteDetailAdapter != null) {
            noteDetailAdapter.m70086g2(this.f66174l);
            this.f66058C1.notifyDataSetChanged();
        }
        C14168f0 c14168f0 = new C14168f0(getActivity());
        this.f66050A = true;
        C17355j.m67430a().m67436g(this.f66050A, NotifyFrom.TOPICBODY, this.f66174l);
        c14168f0.m54600d(this, strM86827Pa, new C18373h0());
    }

    /* renamed from: Yf */
    public final void m72195Yf(View v11) {
        C18983g0 c18983g0 = new C18983g0();
        c18983g0.m74736n(new C18395m());
        PopupWindow popupWindowM74732j = c18983g0.m74732j(this.f66162i);
        popupWindowM74732j.showAtLocation(v11, 53, (int) C6514d.m23592a(getActivity(), 8.0f), (int) C6514d.m23592a(getActivity(), 64.0f));
        C6778g.m24682d().m24684b(popupWindowM74732j);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[LOOP:0: B:32:0x00af->B:86:?, LOOP_END, SYNTHETIC] */
    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: Z8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo56371Z8(Bundle bundle) {
        TopicReply next;
        if (this.f66133Z1 != null) {
            getChildFragmentManager().beginTransaction().remove(this.f66133Z1).commitAllowingStateLoss();
        }
        this.f66148d2.setVisibility(8);
        m72216gf();
        this.f66133Z1 = null;
        this.f66129Y1.setVisibility(8);
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(this.f66162i.getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(this.f66162i.getWindow(), -1, true);
        }
        m72254uf();
        C17381o c17381o = this.f66114U2;
        if (c17381o != null) {
            c17381o.mo67674a(this.f66174l, 0);
        }
        if (bundle == null) {
            if (C26117w.m106867s(this.f66229z2)) {
                this.f66096P.setHint(getString(C8207R.string.reply_note_hint));
            } else {
                this.f66096P.setHint(getString(C8207R.string.pcenter_letter_reply));
            }
            this.f66078J = null;
            this.f66224y = null;
        } else {
            if (this.f66174l == null) {
                return;
            }
            TopicReply topicReply = (TopicReply) bundle.getParcelable("reply");
            if (topicReply == null) {
                this.f66224y = null;
                return;
            }
            m71975Qf();
            TopicReply topicReply2 = this.f66078J;
            if (topicReply2 == null) {
                TopicReply topicReply3 = this.f66224y;
                if (topicReply3 != null) {
                    if (topicReply3.getParent_id() < 0) {
                        this.f66224y.setExpend(true);
                    }
                    Iterator<TopicReply> it = this.f66194q.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        TopicReply next2 = it.next();
                        List<TopicReply> second_data = next2.getSecond_data();
                        if (next2.getId() == this.f66224y.getId() || second_data == null) {
                            next = next2;
                            if (next.getId() != this.f66224y.getId()) {
                                if (!next.equals(next2)) {
                                    TopicReply topicReply4 = new TopicReply();
                                    topicReply4.setReplyToUid(this.f66224y.getCreater_id());
                                    topicReply4.setReplyToPuid(this.f66224y.getCreaterPuid());
                                    topicReply4.setReplyToName(this.f66224y.getCreater_name());
                                    topicReply.setReplyTo(topicReply4);
                                }
                                if (next2.getSecond_data() == null) {
                                    next2.setSecond_data(new ArrayList());
                                }
                                next2.getSecond_data().add(topicReply);
                            }
                        } else {
                            Iterator<TopicReply> it2 = second_data.iterator();
                            while (it2.hasNext()) {
                                next = it2.next();
                                if (next.getId() == this.f66224y.getId()) {
                                    next2.setExpend(true);
                                    break;
                                }
                            }
                            next = next2;
                            if (next.getId() != this.f66224y.getId()) {
                            }
                        }
                    }
                } else {
                    topicReply.setExpend(true);
                    topicReply.setParent_id(-1L);
                    if (this.f66066F.getOrders() == 2) {
                        this.f66194q.add(topicReply);
                    } else {
                        this.f66194q.add(0, topicReply);
                    }
                }
                if (this.f66224y == null) {
                    this.f66218w++;
                    NoteInfo noteInfo = this.f66174l;
                    noteInfo.setReply_count(noteInfo.getReply_count() + 1);
                    this.f66174l.addS_replycount(1);
                }
                m72022cg();
                m72206cf(false);
                this.f66224y = null;
                if (C26117w.m106867s(this.f66229z2)) {
                    this.f66096P.setHint(getString(C8207R.string.reply_note_hint));
                } else {
                    this.f66096P.setHint(getString(C8207R.string.pcenter_letter_reply));
                }
                NoteDetailAdapter noteDetailAdapter = this.f66058C1;
                if (noteDetailAdapter != null) {
                    noteDetailAdapter.notifyDataSetChanged();
                }
            } else {
                topicReply2.setContent(topicReply.getContent());
                this.f66078J.setImg_data(topicReply.getImg_data());
                this.f66078J.setUpdateText(topicReply.getUpdateText());
                this.f66078J.setAtTo(topicReply.getAtTo());
                if (topicReply.getAttachment() != null && topicReply.getAttachment().size() > 0) {
                    this.f66078J.setAttachment(topicReply.getAttachment());
                }
                NoteDetailAdapter noteDetailAdapter2 = this.f66058C1;
                if (noteDetailAdapter2 != null) {
                    noteDetailAdapter2.notifyDataSetChanged();
                }
                if (C26117w.m106867s(this.f66229z2)) {
                    this.f66096P.setHint(getString(C8207R.string.reply_note_hint));
                } else {
                    this.f66096P.setHint(getString(C8207R.string.pcenter_letter_reply));
                }
                this.f66078J = null;
                this.f66224y = null;
            }
            m72100te();
            EventBus.getDefault().post(new C32626x(this.f66174l, true));
        }
        m72151He();
        m72240ng();
        m72077pe();
    }

    /* renamed from: Zc */
    public final void m72196Zc() {
        List<Parcelable> list = this.f66190p;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int size = this.f66190p.size() - 1; size >= 0; size--) {
            Parcelable parcelable = this.f66190p.get(size);
            if (parcelable instanceof TopicReply) {
                this.f66190p.remove(size);
            } else if (parcelable instanceof NoteReplyMoreBean) {
                this.f66190p.remove(size);
            }
        }
    }

    /* renamed from: Ze */
    public final void m72197Ze() {
        ((InterfaceC19063c) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC19063c.class)).m74959d(AccountManager.m97946E().m97969F().getPuid(), this.f66229z2, this.f66174l.getCid()).observe((LifecycleOwner) this.f66162i, new C18408p0());
    }

    /* renamed from: Zf */
    public final void m72198Zf() {
        if (C26117w.m106867s(this.f66225y1) && C26117w.m106867s(this.f66110T1) && C26117w.m106867s(this.f66229z2)) {
            return;
        }
        C32825f.m133578j().m133593l(getContext().getApplicationContext(), this.f66178m).observe(this, new C18342b());
    }

    /* renamed from: ad */
    public final void m72199ad() {
        NoteDetailHeaderView noteDetailHeaderView;
        if (this.f66193p3 || (noteDetailHeaderView = this.f66061D1) == null) {
            return;
        }
        this.f66193p3 = true;
        if (noteDetailHeaderView.getPreloadWebView().m4667n() == getActivity()) {
            this.f66061D1.getPreloadWebView().m4671t().removeAllViews();
            NoteDetailHeaderView noteDetailHeaderView2 = this.f66061D1;
            if (noteDetailHeaderView2 != null) {
                noteDetailHeaderView2.getPreloadWebView().m4666m(getActivity());
            }
        }
    }

    /* renamed from: ae */
    public final void m72200ae(TData<NoteInfo> data, boolean isPreload, boolean isLocal) {
        int i11;
        if (C26119y.m106919e0(this.f66162i)) {
            return;
        }
        if (this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
            this.f66067F1.m74360p();
        }
        if (!isPreload) {
            this.f66166j.destroyLoader(1);
        }
        this.f66116V0 = true;
        if (data == null || data.getResult() != 1) {
            this.f66198r.setVisibility(8);
            this.f66202s.setVisibility(8);
            String msg = "";
            String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "笔记正文加载失败了";
            }
            if (data != null && !C26117w.m106867s(data.getMsg())) {
                msg = data.getMsg();
            }
            if (!C26117w.m106867s(msg)) {
                try {
                    if (new JSONObject(msg).optInt(LabelVersions.DELETED, 0) == 1) {
                        if (this.f66174l == null) {
                            this.f66174l = new NoteInfo();
                        }
                        this.f66174l.setCid(this.f66178m);
                        m72221id(errorMsg);
                        return;
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
            m72018bg(errorMsg);
            if (this.f66097P0) {
                this.f66116V0 = true;
                if (this.f66120W0) {
                    this.f66097P0 = false;
                    this.f66116V0 = false;
                    this.f66120W0 = false;
                    if (this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                        this.f66067F1.m74360p();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        NoteInfo data2 = data.getData();
        if (data2.getCategory() == 3) {
            m71979Rd();
        }
        this.f66163i1 = data2.getReadPersonCount();
        if (isPreload) {
            C16351k.m63142c("openNote", "笔记正文获取完成");
        }
        if (!isPreload && this.f66196q2 == 3 && !C26117w.m106852d(data2.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) && data2.getOpenedState() == 0 && !this.f66095O2) {
            C6518a.m23605j(this.f66162i, C8207R.string.note_detail_private_preview_tip).m23623s();
            this.f66174l = data2;
            m72223jd();
            return;
        }
        m72138Cf(data2, isLocal, isPreload);
        int i12 = this.f66053B;
        if ((i12 == 0 || (i11 = this.f66056C) == 0 || i12 == C10883e.f36891y || i12 == C10883e.f36814A || i12 == C10883e.f36893z || i11 == C10883e.f36823G) && C26117w.m106867s(this.f66225y1) && C26117w.m106867s(this.f66110T1) && C26117w.m106867s(this.f66229z2)) {
            this.f66119W = data2.getNotebookName();
            this.f66136a1 = data2.getCreaterPuid();
            this.f66132Z0 = data2.getCreaterId();
            this.f66115V = data2.getNotebookCid();
            m72027de();
        }
        if (isPreload) {
            return;
        }
        if (C39327a.f143035m) {
            m72266xg();
        }
        EventBus.getDefault().post(new C32626x(data2, false));
    }

    /* renamed from: ag */
    public final void m72201ag() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getResources().getString(C8207R.string.course_teacher_plan_tips));
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC18355d2());
        customerDialog.m24869N(getResources().getString(C8207R.string.common_go_to), new DialogInterfaceOnClickListenerC18360e2());
        customerDialog.show();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b9 */
    public LiveStatus mo29564b9(Attachment attachment) {
        return this.f66195q1.m29273h(attachment.getCid());
    }

    /* renamed from: cd */
    public void m72204cd() {
        NoteReplyEditorFragment noteReplyEditorFragment = this.f66133Z1;
        if (noteReplyEditorFragment == null || !noteReplyEditorFragment.isAdded()) {
            return;
        }
        this.f66133Z1.onBackPressed();
    }

    /* renamed from: cf */
    public final void m72206cf(boolean isLocal) {
        List<TopicReply> list;
        if (this.f66174l == null) {
            return;
        }
        this.f66190p.clear();
        if (!this.f66191p1) {
            NoteHeadInfo noteHeadInfo = new NoteHeadInfo();
            noteHeadInfo.setPuid(this.f66174l.getCreaterPuid());
            noteHeadInfo.setCreateName(this.f66174l.getCreaterName());
            noteHeadInfo.setCreateTime(this.f66174l.getUpdateTimeStr());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f66174l.getReadCount());
            String strM107913D = "";
            sb2.append("");
            noteHeadInfo.setReadCount(sb2.toString());
            noteHeadInfo.setHasDelete(0);
            noteHeadInfo.setHasEdit(0);
            noteHeadInfo.setOpenedState(this.f66174l.getOpenedState());
            noteHeadInfo.setUpdateTime(this.f66174l.getUpdateTimeStr());
            try {
                strM107913D = C41243d.m166798a().m107913D(noteHeadInfo);
            } catch (Exception unused) {
            }
            C6335d.m22919d().mo22909i("HtmlEditor", "json字符串：:" + strM107913D);
            NoteDetailHeader noteDetailHeader = new NoteDetailHeader(0);
            noteDetailHeader.setmNote(this.f66174l);
            this.f66190p.add(noteDetailHeader);
            ContentItems contentItems = new ContentItems(this.f66162i);
            contentItems.setContentText(this.f66174l);
            if (!contentItems.isEmpty()) {
                Parcelable parcelable = contentItems.get(contentItems.size() - 1);
                if ((parcelable instanceof NoteText) && C26117w.m106867s(((NoteText) parcelable).getText().trim())) {
                    contentItems.remove(parcelable);
                }
            }
            this.f66190p.addAll(contentItems);
            ArrayList<Attachment> attachment = this.f66174l.getAttachment();
            if (attachment != null) {
                AttachmentList attachmentList = new AttachmentList();
                attachmentList.setAttachmentList(attachment);
                this.f66190p.add(attachmentList);
            }
        }
        if (!C26117w.m106867s(this.f66174l.getUpdateText())) {
            NoteDetailHeader noteDetailHeader2 = new NoteDetailHeader(2);
            noteDetailHeader2.setmNote(this.f66174l);
            this.f66190p.add(noteDetailHeader2);
        }
        ArrayList<NoteInfo> arrayList = this.f66102Q2;
        if (arrayList != null && !arrayList.isEmpty()) {
            NoteHeJiControlHeader noteHeJiControlHeader = new NoteHeJiControlHeader();
            noteHeJiControlHeader.setCurrentNote(this.f66174l);
            noteHeJiControlHeader.setHejiNotes(this.f66102Q2);
            this.f66190p.add(noteHeJiControlHeader);
        }
        RecommendData4Note recommendData4Note = this.f66200r2;
        if (recommendData4Note != null && !isLocal) {
            List<RecommendNote> data = recommendData4Note.getData();
            if (this.f66200r2 != null && data != null && !data.isEmpty()) {
                Banner banner = this.f66200r2.getBanner();
                if (banner == null) {
                    banner = new Banner();
                }
                this.f66190p.add(banner);
                data.get(data.size() - 1).setEnd(true);
                this.f66190p.addAll(data);
            }
        }
        if (!isLocal) {
            NoteDetailHeader noteDetailHeader3 = new NoteDetailHeader(1);
            noteDetailHeader3.setmNote(this.f66174l);
            this.f66190p.add(noteDetailHeader3);
        }
        if (!isLocal && (list = this.f66194q) != null && !list.isEmpty()) {
            m72087rd();
        }
        NoteDetailAdapter noteDetailAdapter = this.f66058C1;
        if (noteDetailAdapter != null) {
            noteDetailAdapter.notifyDataSetChanged();
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: e0 */
    public void mo29573e0(UploadAttachment attachment) {
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null || noteInfo.getEditorData() == null || !C26117w.m106852d(attachment.getId(), this.f66174l.getEditorData().getId())) {
            return;
        }
        String cid = attachment.getAttachment().getCid();
        long fileLength = attachment.getAttachment().getAtt_video() != null ? attachment.getAttachment().getAtt_video().getFileLength() : attachment.getAttachment().getAtt_voice() != null ? attachment.getAttachment().getAtt_voice().getFileLength() : 0L;
        C7988k0 c7988k0 = this.f66187o1;
        if (c7988k0 != null) {
            c7988k0.m30232K2(cid, 0, 1, 0, fileLength);
        }
        m72244pg(cid, 0, 1, 0, fileLength);
    }

    @Override // com.chaoxing.libhtmleditor.manager.C7694k.a
    /* renamed from: e8 */
    public void mo29277e8(String id2, LiveStatus lStatus) {
        String strM107913D;
        if (this.f66187o1 != null) {
            try {
                strM107913D = C41243d.m166798a().m107913D(lStatus);
            } catch (Exception unused) {
                strM107913D = "";
            }
            if (C26117w.m106867s(strM107913D)) {
                return;
            }
            this.f66187o1.m30229J2(id2, strM107913D);
        }
    }

    /* renamed from: ee */
    public final void m72209ee(NoteHeadInfo noteHeadInfo, boolean isLocal, boolean isPreload, ValueCallback<String> valueCallback) {
        m72246qf("----------insertContent---------isLocal====" + isLocal + "----isPreload===" + isPreload);
        C7988k0 c7988k0 = this.f66187o1;
        if (c7988k0 != null && this.f66174l != null) {
            c7988k0.m30299g2(this.f66174l.getCreaterPuid() + "");
        }
        if (noteHeadInfo == null) {
            m72141Df(isLocal, isPreload);
            return;
        }
        String strM107913D = new C26861d().m107980f().m107979e().m107913D(noteHeadInfo);
        if (C26117w.m106867s(strM107913D)) {
            m72141Df(isLocal, isPreload);
        } else {
            m72026dd(strM107913D.replaceAll("\\\\n", " ").replaceAll("\n", " ").replaceAll("\\\\r", " ").replaceAll(C3046g.f3414d, " ").replaceAll("\\&quot;", "\\\\&quot;").replaceAll("'", "&apos;").replaceAll("\\u2028", " "), new C18437w1(valueCallback));
        }
    }

    /* renamed from: eg */
    public void m72210eg(String url) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + url));
        intent.addFlags(268435456);
        this.f66162i.startActivity(intent);
    }

    /* renamed from: fe */
    public final void m72212fe(boolean isLocal, boolean updateContent, boolean isPreload) {
        m72246qf("----------insertNoteContent---------isLocal---" + isLocal + "-----updateContent-----" + updateContent + "------isPreload=====" + isPreload);
        if (isPreload) {
            m72246qf("----------insertNoteContent---------开始插入笔记正文");
            C16351k.m63141b("openNote", "开始插入笔记正文");
        }
        m72135Bf(isLocal, updateContent, isPreload, new C18354d1(updateContent, isPreload, isLocal));
    }

    /* renamed from: ff */
    public void m72213ff() {
        NoteVoicePlayView noteVoicePlayView = this.f66074H2;
        if (noteVoicePlayView != null) {
            WindowManager.LayoutParams layoutParams = this.f66080J2;
            if (layoutParams != null) {
                this.f66083K2 = layoutParams.x;
                this.f66086L2 = layoutParams.y;
            } else {
                this.f66083K2 = -1;
                this.f66086L2 = -1;
            }
            try {
                this.f66077I2.removeViewImmediate(noteVoicePlayView);
            } catch (Exception unused) {
            } finally {
                this.f66074H2 = null;
            }
        }
    }

    /* renamed from: fg */
    public final void m72214fg(RecommendNote recommendNote) {
        if (this.f66174l == null || recommendNote == null || !AccountManager.m97946E().m98013d0()) {
            return;
        }
        C18593k.m73101H(this.f66174l.getCid(), recommendNote.getStatId(), new C18388k0());
    }

    /* renamed from: ge */
    public boolean m72215ge() {
        Activity activity = this.f66162i;
        if (activity == null) {
            return false;
        }
        if (!(activity instanceof ShowNoteHeJiActivity)) {
            return true;
        }
        if (this.f66102Q2 != null) {
            int i11 = 0;
            while (i11 < this.f66102Q2.size()) {
                if (C26117w.m106852d(this.f66102Q2.get(i11).getCid(), m71904Bd())) {
                    return this.f66105R2 == i11;
                }
                i11++;
            }
        }
        return false;
    }

    /* renamed from: gg */
    public final void m72217gg() {
        if (this.f66174l == null || f66044c4.isEmpty() || !AccountManager.m97946E().m98013d0()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < f66044c4.size(); i11++) {
            RecommendNote recommendNote = f66044c4.get(i11);
            if (!sb2.toString().contains(recommendNote.getStatId())) {
                if (i11 != 0) {
                    sb2.append(",");
                }
                sb2.append(recommendNote.getStatId());
            }
        }
        f66044c4.clear();
        C18593k.m73102I(this.f66174l.getCid(), sb2.toString(), new C18392l0());
    }

    /* renamed from: hd */
    public final void m72218hd() {
        if (this.f66228z1 != null) {
            return;
        }
        C32825f.m133578j().m133604w(this.f66178m, getContext().getApplicationContext()).observe(this, new C18448z0());
    }

    /* renamed from: he */
    public boolean m72219he() {
        return this.f66060D;
    }

    /* renamed from: hf */
    public final void m72220hf() {
        if (this.f66152e3) {
            return;
        }
        this.f66152e3 = true;
        MobclickAgent.onEvent(getContext(), "openOwnNote");
    }

    /* renamed from: ie */
    public boolean m72222ie() {
        return this.f66179m1;
    }

    /* renamed from: je */
    public boolean m72224je() {
        return !C26117w.m106867s(this.f66229z2);
    }

    /* renamed from: jf */
    public final void m72225jf(String noteId, boolean hit) {
        if (this.f66149d3) {
            return;
        }
        this.f66149d3 = true;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap map = new HashMap();
        map.put("puid", puid);
        map.put("noteId", noteId);
        map.put("puid_noteId", puid + "_" + noteId);
        if (hit) {
            MobclickAgent.onEventObject(getContext(), "preloadNoteHit", map);
        } else {
            MobclickAgent.onEventObject(getContext(), "preloadNoteMiss", map);
        }
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailWebView.InterfaceC18856b
    /* renamed from: k1 */
    public void mo59892k1() {
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null) {
            return;
        }
        m72232lf("note", 0L, noteInfo.getCid());
    }

    /* renamed from: kd */
    public void m72227kd(TopicReply reply) {
        if (this.f66174l == null) {
            return;
        }
        try {
            this.f66166j.destroyLoader(6);
            this.f66198r.setVisibility(0);
            String strM86929X0 = C21883s.m86929X0(reply.getUuid(), this.f66174l.getCid());
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86929X0);
            this.f66166j.initLoader(6, bundle, new C18361e3(reply));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ke */
    public boolean m72228ke() {
        return this.f66171k1;
    }

    /* renamed from: kf */
    public final void m72229kf() {
        if (this.f66146c3) {
            return;
        }
        this.f66146c3 = true;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap map = new HashMap();
        map.put("puid", puid);
        if (this.f66061D1.getPreloadWebView().m4674x()) {
            MobclickAgent.onEventObject(getContext(), "prepareWebViewHit", map);
        } else {
            MobclickAgent.onEventObject(getContext(), "prepareWebViewMiss", map);
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: l0 */
    public void mo29602l0(UploadAttachment attachment, int upload, int total) {
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null || noteInfo.getEditorData() == null || !C26117w.m106852d(attachment.getId(), this.f66174l.getEditorData().getId())) {
            return;
        }
        m71946Ke(attachment.getAttachment().getCid(), upload, total);
    }

    @Override // com.chaoxing.mobile.group.p230ui.BaseReplyEditorFragment.InterfaceC14603t
    /* renamed from: l7 */
    public void mo56373l7(int visible) {
        this.f66137a2.setVisibility(visible);
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: l9 */
    public void mo29604l9() {
        if (C26119y.m106919e0(this.f66162i)) {
            return;
        }
        this.f66186o.postDelayed(new RunnableC18367g(), 150L);
    }

    /* renamed from: ld */
    public final void m72230ld() {
        ((InterfaceC19063c) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC19063c.class)).m74957b(AccountManager.m97946E().m97969F().getPuid(), this.f66229z2, this.f66174l.getCid()).observe((LifecycleOwner) this.f66162i, new C18412q0());
    }

    /* renamed from: le */
    public boolean m72231le() {
        return this.f66075I;
    }

    /* renamed from: lf */
    public final void m72232lf(String type, long sourceId, String cid) {
        Intent intent = new Intent(this.f66162i, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putLong("sourceId", sourceId);
        bundle.putString("sourceIdstr", cid);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: lg */
    public final void m72233lg(String cid, String json, Attachment attachment) {
        if (this.f66155f3 != null) {
            NoteDetailHeaderView noteDetailHeaderView = this.f66061D1;
            this.f66155f3.m102705q().m102764j(cid, json, attachment, noteDetailHeaderView != null ? ((ViewGroup) noteDetailHeaderView.getParent()).getTop() : 0);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.InterfaceC5637m
    /* renamed from: m0 */
    public void mo18647m0() {
        if (this.f66091N1 || !C33960f.m137136l(this.f66162i)) {
            return;
        }
        m72264xe();
    }

    /* renamed from: md */
    public final void m72234md(int pos, Note note) {
        if (note == null || note.getEditStatus() == 2) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoteActivity.class);
        intent.putExtra("editMode", true);
        intent.putExtra("editPos", pos);
        intent.putExtra("noteId", note.getCid());
        intent.putExtra("focusPosition", this.f66079J1);
        intent.putExtra("showNoteDetail", this.f66156g1);
        int i11 = this.f66053B;
        if (i11 == C10883e.f36814A) {
            intent.putExtra(C10883e.f36843a, i11);
        }
        int i12 = this.f66053B;
        if (i12 == C10883e.f36846b0) {
            intent.putExtra(C10883e.f36843a, i12);
            intent.putExtra("proIdStr", this.f66126X2);
            intent.putExtra("noteSyncUrl", this.f66088M1);
        }
        intent.putExtra("loadType", this.f66085L1);
        startActivityForResult(intent, 65284);
    }

    /* renamed from: me */
    public boolean m72235me() {
        int i11 = this.f66215v1;
        return i11 == 1 || i11 == 2 || i11 == 3;
    }

    /* renamed from: mf */
    public final void m72236mf(final Activity activity) {
        DialogC8106g dialogC8106g = new DialogC8106g(activity);
        dialogC8106g.m31017B("听书需要显示悬浮球，请开启悬浮窗权限");
        dialogC8106g.setCancelable(false);
        dialogC8106g.m31028M("去开启", new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.note.ui.c2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                Activity activity2 = activity;
                activity2.startActivityForResult(C33328b.m135102b(activity2), 65298);
            }
        });
        dialogC8106g.m31021F(R.string.cancel, null);
        dialogC8106g.show();
    }

    /* renamed from: mg */
    public final void m72237mg() {
        if (this.f66089M2 != null) {
            NoteHeadInfo noteHeadInfo = this.f66184n2;
            if (noteHeadInfo == null || noteHeadInfo.getHasDelete() != 0) {
                this.f66089M2.m72799a(false);
            } else {
                this.f66089M2.m72799a(true);
            }
            if (this.f66171k1) {
                this.f66089M2.m72800b(false);
            } else {
                this.f66089M2.m72800b(true);
            }
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: n1 */
    public void mo29611n1(UploadAttachment attachment) {
        C7988k0 c7988k0;
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null || noteInfo.getEditorData() == null || !C26117w.m106852d(attachment.getId(), this.f66174l.getEditorData().getId())) {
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
            if (C26117w.m106867s(strM107913D) || (c7988k0 = this.f66187o1) == null) {
                return;
            }
            c7988k0.m30248P1(strM107913D, attachment.getAttachment().getCid());
            if (attachment.getAttachment().getAttachmentType() == 29) {
                this.f66187o1.m30251Q1(strM107913D, attachment.getAttachment().getCid());
            }
            m72233lg(attachment.getAttachment().getCid(), strM107913D, attachment.getAttachment());
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: n2 */
    public void mo29612n2(int y11) {
        this.f66186o.post(new RunnableC18446y2(y11));
    }

    /* renamed from: nd */
    public final void m72238nd(int pos, String value) {
        if (CommonUtils.isFastClick(1000L) || this.f66056C == C10883e.f36858h0) {
            return;
        }
        NoteHeadInfo noteHeadInfo = this.f66184n2;
        if (noteHeadInfo == null || noteHeadInfo.getHasEdit() != 1) {
            C6335d.m22919d().mo22909i("editNote", "location===============Y=" + this.f66064E1.getDistance_Y() + "----X" + this.f66064E1.getDistance_X() + "--ScrollX=" + this.f66064E1.getScrollX() + "--ScrollY=" + this.f66064E1.getScrollY() + "---RecyclerView ScrollY=" + this.f66054B1.getScrollY() + "---" + this.f66054B1.getY());
            if (this.f66228z1 != null) {
                NoteDetailWebView noteDetailWebView = this.f66064E1;
                if (noteDetailWebView == null || !noteDetailWebView.m74388e()) {
                    Intent intent = new Intent(this.f66162i, (Class<?>) CreateNoteActivity.class);
                    intent.putExtra("showNoteDetail", false);
                    intent.putExtra("canChangeFolder", false);
                    intent.putExtra("isSaveDraft", false);
                    intent.putExtra("isShowSaveDraftPmt", false);
                    intent.putExtra("isReadNoteDraft", false);
                    intent.putExtra("needReturnData", false);
                    intent.putExtra("useNewEditor", true);
                    intent.putExtra("courseId", this.f66207t1);
                    intent.putExtra("isMirror", this.f66219w1);
                    intent.putExtra("role", this.f66215v1);
                    intent.putExtra("classId", this.f66211u1);
                    intent.putExtra("editorName", this.f66222x1);
                    intent.putExtra("focusPosition", this.f66079J1);
                    intent.putExtra(C10883e.f36843a, C10883e.f36856g0);
                    int[] iArr = this.f66051A1;
                    if (iArr != null) {
                        intent.putExtra("list_tools", iArr);
                    }
                    TeachPlan plan = this.f66228z1.getPlan();
                    if (!C26117w.m106867s(this.f66225y1) && plan != null) {
                        Note note = new Note();
                        note.setTitle(plan.getTitle());
                        note.setCid(this.f66225y1);
                        EditorData editorData = new EditorData();
                        editorData.setId(this.f66225y1);
                        editorData.setContent(plan.getContent());
                        editorData.setTitle(plan.getTitle());
                        note.setEditorData(editorData);
                        note.setIsRtf(1);
                        intent.putExtra("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(note).m31238j(true).m31237g());
                    }
                    startActivityForResult(intent, 65286);
                    this.f66079J1 = null;
                    return;
                }
                return;
            }
            if (this.f66113U1 == null) {
                if (!C26117w.m106867s(this.f66229z2)) {
                    NoteDetailWebView noteDetailWebView2 = this.f66064E1;
                    if (noteDetailWebView2 == null || !noteDetailWebView2.m74388e()) {
                        m72187Wd(pos, this.f66174l);
                        return;
                    }
                    return;
                }
                if (System.currentTimeMillis() - this.f66203s1 < 500) {
                    return;
                }
                NoteDetailWebView noteDetailWebView3 = this.f66064E1;
                if (noteDetailWebView3 == null || !noteDetailWebView3.m74388e()) {
                    NoteInfo noteInfo = this.f66174l;
                    if (noteInfo == null || !this.f66191p1) {
                        m72234md(pos, noteInfo);
                        return;
                    }
                    boolean zIsCooperateNote = noteInfo.isCooperateNote();
                    if (this.f66174l.getCategory() == 1 && !zIsCooperateNote) {
                        m72139Dd(pos);
                        return;
                    }
                    if (!zIsCooperateNote || this.f66174l.isCooperate()) {
                        m72174Sf(pos, this.f66174l);
                        return;
                    } else if (C26117w.m106867s(this.f66174l.getNoteDraftCid())) {
                        m72174Sf(pos, this.f66174l);
                        return;
                    } else {
                        m72270zd(pos);
                        return;
                    }
                }
                return;
            }
            NoteDetailWebView noteDetailWebView4 = this.f66064E1;
            if (noteDetailWebView4 == null || !noteDetailWebView4.m74388e()) {
                Intent intent2 = new Intent(this.f66162i, (Class<?>) CreateNoteActivity.class);
                intent2.putExtra("showNoteDetail", false);
                intent2.putExtra("canChangeFolder", false);
                intent2.putExtra("isSaveDraft", false);
                intent2.putExtra("isShowSaveDraftPmt", false);
                intent2.putExtra("isReadNoteDraft", false);
                intent2.putExtra("needReturnData", false);
                intent2.putExtra("useNewEditor", true);
                intent2.putExtra("courseId", this.f66207t1);
                intent2.putExtra("role", this.f66215v1);
                intent2.putExtra("isMirror", this.f66219w1);
                intent2.putExtra("classId", this.f66211u1);
                intent2.putExtra("classtime", value);
                intent2.putExtra("editorName", this.f66113U1.getCourseName());
                intent2.putExtra("focusPosition", this.f66079J1);
                intent2.putExtra(C10883e.f36843a, C10883e.f36860i0);
                int[] iArr2 = this.f66051A1;
                if (iArr2 != null) {
                    intent2.putExtra("list_tools", iArr2);
                }
                if (!C26117w.m106867s(this.f66110T1) && this.f66113U1 != null) {
                    intent2.putExtra("teachPlanId", this.f66110T1);
                    intent2.putExtra("teachPlanVersion", this.f66113U1.getVersion());
                    Note note2 = new Note();
                    note2.setTitle(this.f66113U1.getName());
                    note2.setCid(UUID.randomUUID().toString());
                    EditorData editorData2 = new EditorData();
                    editorData2.setId(note2.getCid());
                    editorData2.setContent(this.f66113U1.getTeachPlanContent());
                    editorData2.setTitle(this.f66113U1.getName());
                    note2.setEditorData(editorData2);
                    note2.setIsRtf(1);
                    intent2.putExtra("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k(note2).m31238j(true).m31237g());
                }
                startActivityForResult(intent2, 65286);
            }
        }
    }

    /* renamed from: ne */
    public boolean m72239ne() {
        return this.f66072H;
    }

    /* renamed from: ng */
    public void m72240ng() {
        if (this.f66216v2 == 1) {
            if (this.f66194q.size() != 0) {
                this.f66070G1.m74636r(getString(C8207R.string.topiclist_code_thatall));
                this.f66186o.postDelayed(new RunnableC18378i0(), 200L);
                if (this.f66194q.size() == 1) {
                    this.f66058C1.m70100u2(false);
                    return;
                } else {
                    this.f66058C1.m70100u2(true);
                    return;
                }
            }
            this.f66058C1.m70100u2(false);
            if (this.f66174l.getPraise_users() == null || this.f66174l.getPraise_users().isEmpty()) {
                this.f66058C1.m70089j2(8);
            }
            this.f66070G1.m74636r("");
            this.f66070G1.m136884i(false);
            this.f66058C1.m18563Q0(false);
        }
    }

    /* renamed from: od */
    public final void m72241od(int pos, Note note, boolean isEditDraft) {
        NoteHeadInfo noteHeadInfo = this.f66184n2;
        if (noteHeadInfo == null || noteHeadInfo.getHasEdit() != 1) {
            Intent intent = new Intent(this.f66162i, (Class<?>) CreateNoteActivity.class);
            if (this.f66168j2) {
                intent = new Intent(this.f66162i, (Class<?>) CreateVideoNoteActivity.class);
            }
            intent.putExtra("editMode", true);
            intent.putExtra("editPos", pos);
            intent.putExtra("isEditDraft", isEditDraft);
            boolean zIsCooperateNote = note.isCooperateNote();
            if (zIsCooperateNote) {
                intent.putExtra("noteId", this.f66174l.getCid());
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, zIsCooperateNote);
            } else if (note.getCategory() == 1) {
                intent.putExtra("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k((Note) C22765e0.m91329a(note)).m31238j(true).m31237g());
                intent.putExtra(CommonHtmlEditorFragment.f25133m3, note.getCategory() == 1);
            } else {
                intent.putExtra("noteId", this.f66174l.getCid());
            }
            if (this.f66174l.getCategory() == 1 && !C26117w.m106852d(this.f66174l.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                intent.putExtra("canChangeFolder", false);
                intent.putExtra("editorName", this.f66174l.getNotebookName());
            }
            NoteInfo noteInfo = this.f66174l;
            if (noteInfo != null) {
                intent.putExtra("createrPuid", noteInfo.getCreaterPuid());
            }
            if (this.f66174l.getParent() != null) {
                intent.putExtra(CommonHtmlEditorFragment.f25159z3, this.f66174l.getParent());
                NoteBook noteBook = new NoteBook();
                noteBook.setCid(this.f66174l.getNotebookCid());
                noteBook.setName(this.f66174l.getNotebookName());
                intent.putExtra(CommonHtmlEditorFragment.f25067A3, noteBook);
                intent.putExtra("hejiSort", this.f66174l.getSort());
            }
            intent.putExtra("videoAttachment", this.f66172k2);
            intent.putExtra("focusPosition", this.f66079J1);
            intent.putExtra("useNewEditor", true);
            intent.putExtra("showNoteDetail", this.f66156g1);
            int i11 = this.f66053B;
            if (i11 == C10883e.f36814A) {
                intent.putExtra(C10883e.f36843a, i11);
            }
            int i12 = this.f66053B;
            if (i12 == C10883e.f36846b0) {
                intent.putExtra(C10883e.f36843a, i12);
                intent.putExtra("proIdStr", this.f66126X2);
                intent.putExtra("noteSyncUrl", this.f66088M1);
            }
            intent.putExtra("loadType", this.f66085L1);
            startActivityForResult(intent, 65284);
        }
    }

    /* renamed from: of */
    public final void m72242of() {
        String strM107913D;
        if (this.f66174l == null) {
            return;
        }
        if (this.f66174l.getCreaterId().equals(AccountManager.m97946E().m97969F().getUid())) {
            C6518a.m23605j(this.f66162i, C8207R.string.note_reward_toast).m23623s();
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86757Kb());
        webViewerParams.setTitle(getString(C8207R.string.common_reward));
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("4");
        redPaperParam.setSid(this.f66174l.getCid());
        redPaperParam.setName(this.f66174l.getNoteTitle(this.f66162i));
        redPaperParam.setAttachment(C13449m.m51839b(this.f66162i, this.f66174l));
        try {
            strM107913D = C41243d.m166798a().m107913D(redPaperParam);
        } catch (Exception unused) {
            strM107913D = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("category", "9");
        linkedHashMap.put("sid", this.f66174l.getCid());
        linkedHashMap.put("inUid", this.f66174l.getCreaterId());
        linkedHashMap.put(Constants.SEND_TYPE_RES, strM107913D);
        webViewerParams.setPostFields(linkedHashMap);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setCanPull(true);
        Intent intent = new Intent(this.f66162i, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f66162i.startActivity(intent);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onNoteDel(C32625w event) {
        Note noteM132613a;
        if (C26119y.m106919e0(this.f66162i) || (noteM132613a = event.m132613a()) == null || noteM132613a.getEditStatus() == 5) {
            return;
        }
        if (this.f66162i instanceof ShowNoteActivity) {
            NoteInfo noteInfo = this.f66174l;
            if (noteInfo == null || !C26117w.m106852d(noteInfo.getCid(), noteM132613a.getCid()) || isResumed()) {
                return;
            }
            m72221id(getString(C8207R.string.note_has_been_delete));
            return;
        }
        ArrayList<NoteInfo> arrayList = this.f66102Q2;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f66102Q2.size(); i11++) {
            NoteInfo noteInfo2 = this.f66102Q2.get(i11);
            if (noteInfo2 != null && C26117w.m106852d(noteInfo2.getCid(), noteM132613a.getCid())) {
                this.f66102Q2.remove(i11);
            }
        }
    }

    /* renamed from: pg */
    public final void m72244pg(String cid, int curProgress, int totalProgress, int status, long totalSize) {
        AttDomHelper attDomHelper = this.f66155f3;
        if (attDomHelper != null) {
            attDomHelper.m102705q().m102765k(cid, curProgress, totalProgress, status, totalSize);
        }
    }

    /* renamed from: qg */
    public void m72247qg(Note mLocalNote) {
        if (C26117w.m106867s(this.f66225y1) && C26117w.m106867s(this.f66110T1) && C26117w.m106867s(this.f66229z2)) {
            return;
        }
        C40496a.m164886b().mo31222a(new C18444y0(mLocalNote)).mo31204a(this, new C18400n0());
    }

    /* renamed from: sd */
    public final void m72249sd() {
        C18593k.m73112i(this.f66162i, this.f66174l.getCid(), "word", "1", new C18350c2());
    }

    /* renamed from: se */
    public final void m72250se() {
        C16351k.m63142c("openNote", "页面初始化结束");
        C16351k.m63141b("openNote", "开始获取笔记正文");
        m72246qf("----------loadNoteBody()---------mNoteId===" + this.f66178m);
        if (AccountManager.m97946E().m98012c0()) {
            if (this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
                this.f66067F1.m74360p();
                return;
            }
            return;
        }
        if (this.f66053B == C10883e.f36858h0) {
            m72158Md();
            return;
        }
        if (!C26117w.m106867s(this.f66110T1)) {
            m72245qe();
            return;
        }
        if (!C26117w.m106867s(this.f66225y1)) {
            m72260we();
            return;
        }
        if (C26117w.m106867s(this.f66178m) && C26117w.m106867s(this.f66182n)) {
            C6518a.m23606k(this.f66162i, "缺少笔记id,无法打开笔记").m23623s();
            this.f66162i.finish();
        } else {
            if (!this.f66097P0) {
                this.f66198r.setVisibility(0);
            }
            C40496a.m164886b().mo31222a(new C18443y()).mo31204a(this, new C18439x());
        }
    }

    /* renamed from: sg */
    public final void m72251sg() {
        C7988k0 c7988k0 = this.f66187o1;
        if (c7988k0 != null) {
            c7988k0.m30321o0(new C18401n1());
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: t1 */
    public void mo29639t1(UploadAttachment attachment) {
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null || noteInfo.getEditorData() == null || !C26117w.m106852d(attachment.getId(), this.f66174l.getEditorData().getId())) {
            return;
        }
        String cid = attachment.getAttachment().getCid();
        long fileLength = attachment.getAttachment().getAtt_video() != null ? attachment.getAttachment().getAtt_video().getFileLength() : attachment.getAttachment().getAtt_voice() != null ? attachment.getAttachment().getAtt_voice().getFileLength() : 0L;
        C7988k0 c7988k0 = this.f66187o1;
        if (c7988k0 != null) {
            c7988k0.m30232K2(cid, 0, 1, 2, fileLength);
        }
        m72244pg(cid, 0, 1, 2, fileLength);
    }

    /* renamed from: tf */
    public void m72252tf(int pos) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C("该笔记有保存的草稿，编辑当前笔记原有草稿会被清除，是否继续编辑草稿？");
        customerDialog.m24869N("编辑草稿", new DialogInterfaceOnClickListenerC18420s0(pos));
        customerDialog.m24864I("编辑当前", new DialogInterfaceOnClickListenerC18424t0(pos));
        customerDialog.show();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: u3 */
    public void mo29645u3(String url) {
        C22799v0.m91519a(this.f66162i, url);
    }

    /* renamed from: uf */
    public void m72254uf() {
        if (!C39327a.f143019Y) {
            this.f66093O.setVisibility(8);
            return;
        }
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null || noteInfo.getShowReplyPart() != 1) {
            this.f66093O.setVisibility(8);
        } else {
            this.f66093O.setVisibility(this.f66111T2 ? 0 : 8);
        }
    }

    /* renamed from: ug */
    public final void m72255ug(int count) {
        if (count <= 0) {
            this.f66127Y.setVisibility(8);
        } else {
            this.f66127Y.setText(C2979d.m4411b(count));
            this.f66127Y.setVisibility(0);
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: v1 */
    public void mo29650v1(UploadAttachment attachment) {
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo == null || noteInfo.getEditorData() == null || !C26117w.m106852d(attachment.getId(), this.f66174l.getEditorData().getId())) {
            return;
        }
        long fileLength = attachment.getAttachment().getAtt_video() != null ? attachment.getAttachment().getAtt_video().getFileLength() : attachment.getAttachment().getAtt_voice() != null ? attachment.getAttachment().getAtt_voice().getFileLength() : 0L;
        if (fileLength == 0) {
            fileLength = 1;
        }
        mo29602l0(attachment, 0, (int) fileLength);
    }

    /* renamed from: vd */
    public SelectNoteData m72256vd() {
        SelectNoteData selectNoteData = new SelectNoteData();
        ArrayList arrayList = new ArrayList();
        ArrayList<NoteInfo> arrayList2 = this.f66102Q2;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<NoteInfo> it = this.f66102Q2.iterator();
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

    /* renamed from: vf */
    public final void m72257vf(TopicReply topicReply) {
        if (this.f66174l == null) {
            return;
        }
        C18593k.m73099F(this, topicReply.getChoice() == 1 ? 0 : 1, AccountManager.m97946E().m97969F().getPuid(), topicReply.getUuid(), this.f66174l.getCid(), new C18389k1());
    }

    /* renamed from: vg */
    public final void m72258vg(NoteInfo noteInfo) {
        if (noteInfo == null || !noteInfo.isShowPraiseCount2()) {
            this.f66127Y.setVisibility(8);
        } else {
            this.f66127Y.setText(noteInfo.getShowSpraisecount());
            this.f66127Y.setVisibility(0);
        }
    }

    /* renamed from: wd */
    public final String m72259wd(String url) {
        try {
            if (C26117w.m106867s(url)) {
                return url;
            }
            StringBuilder sb2 = new StringBuilder(url);
            if (C33960f.m137137m(url) && C33960f.m137137m(this.f66226y2)) {
                if (url.contains("?")) {
                    JSONObject jSONObject = new JSONObject(this.f66226y2);
                    Iterator itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String str = (String) itKeys.next();
                        if (C33960f.m137137m(str)) {
                            sb2.append("&" + str + "=" + jSONObject.optString(str));
                        }
                    }
                } else {
                    sb2.append("?");
                    JSONObject jSONObject2 = new JSONObject(this.f66226y2);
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

    /* renamed from: wf */
    public void m72261wf(int currentPosition) {
        NoteInfo noteInfo;
        this.f66105R2 = currentPosition;
        if (isAdded() && m72215ge() && (noteInfo = this.f66174l) != null) {
            if (noteInfo != null && (noteInfo.getEditStatus() == 3 || this.f66174l.getEditStatus() == 1 || this.f66174l.getEditStatus() == 4)) {
                this.f66183n1.setVisibility(8);
            } else {
                ClassCastScreenManager.m101093h().m101100E(this.f66178m, 1, 1);
                this.f66183n1.setVisibility(0);
            }
        }
    }

    /* renamed from: wg */
    public void m72262wg() {
        if (this.f66058C1 == null || this.f66174l == null) {
            return;
        }
        m72271zg();
        if (this.f66216v2 != 1) {
            this.f66058C1.m18557O0();
        } else if (this.f66194q.size() == 0) {
            this.f66070G1.m74636r("");
            this.f66070G1.m136884i(false);
            this.f66058C1.m18563Q0(false);
        } else {
            this.f66070G1.m74636r(getString(C8207R.string.topiclist_code_thatall));
            this.f66058C1.m18563Q0(this.f66070G1.m136883h());
            this.f66186o.postDelayed(new RunnableC18340a2(), 200L);
        }
        m72100te();
        if (this.f66056C == C10883e.f36823G && this.f66143c0 != 0 && this.f66194q.size() > 0 && !this.f66123X) {
            this.f66123X = true;
            int iM72099td = m72099td(this.f66190p);
            if (iM72099td < 0) {
                C6518a.m23606k(this.f66162i, "没有找到该评论").m23623s();
            } else if (this.f66054B1.getAdapter() != null && iM72099td < this.f66058C1.getItemCount()) {
                this.f66186o.postDelayed(new RunnableC18345b2(iM72099td), 500L);
            }
        }
        if (this.f66194q.isEmpty()) {
            this.f66058C1.m70100u2(false);
            if (this.f66174l.getPraise_users() == null || this.f66174l.getPraise_users().isEmpty()) {
                this.f66058C1.m70089j2(8);
            }
        } else {
            if (this.f66194q.size() == 1) {
                this.f66058C1.m70100u2(false);
            } else {
                this.f66058C1.m70100u2(true);
            }
            this.f66058C1.m70093n2(this.f66066F.getOrders());
        }
        this.f66058C1.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.note.widget.NoteDetailRefreshLayout.InterfaceC18850i
    /* renamed from: x8 */
    public void mo71823x8(NoteDetailRefreshLayout refreshLayout) {
        PopupWindow popupWindow = this.f66073H1;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.f66073H1.dismiss();
        }
        m72013af();
    }

    /* renamed from: xd */
    public Intent m72263xd() {
        return this.f66153f1;
    }

    /* renamed from: xe */
    public final void m72264xe() {
        if (this.f66053B == C10883e.f36861j) {
            return;
        }
        this.f66070G1.m74634p(0);
        C18593k.m73114k(getActivity(), this.f66178m, this.f66212u2, this.f66175l1, 20, this.f66066F.getOrders(), 720, this.f66223x2, new C18368g0());
    }

    /* renamed from: xf */
    public final void m72265xf(boolean isEdit) {
        this.f66063E = isEdit;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: y8 */
    public int mo29659y8() {
        return this.f66076I1;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z2 */
    public void mo29664z2(String url, String value) {
        if (!C26119y.m106919e0(this.f66162i) && isResumed() && C33960f.m137136l(this.f66162i)) {
            C40496a.m164887c().mo31222a(new C18442x2(url)).mo31204a(this, new C18438w2(value));
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z4 */
    public void mo29665z4(Attachment attachment) {
        NoteInfo noteInfo;
        if (attachment == null || (noteInfo = this.f66174l) == null || noteInfo.getEditorData() == null) {
            return;
        }
        if (attachment.getAttachmentType() == 29) {
            C8780s3.m34062s(this.f66162i).m34067A(attachment, this.f66174l.getEditorData().getId(), C10883e.f36841Y);
        } else if (attachment.getAttachmentType() == 26) {
            C8700c4.m33018k(this.f66162i).m33029q(attachment, this.f66174l.getEditorData().getId(), C10883e.f36841Y);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z5 */
    public void mo29666z5(String infor) {
        String strOptString;
        this.f66079J1 = infor;
        if (C26117w.m106867s(infor)) {
            strOptString = "";
        } else {
            try {
                strOptString = new JSONObject(infor).optString("status");
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        m72238nd(-1, strOptString);
    }

    /* renamed from: zd */
    public final void m72270zd(int pos) {
        C18593k.m73117n(this.f66162i, this.f66174l.getNoteDraftCid(), 1, new C18440x0(pos));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Id */
    public void m71935Id(String aids) {
        if (C26117w.m106867s(aids)) {
            return;
        }
        C7692i.m29265a(this.f66162i, aids, new C18413q1());
    }

    /* renamed from: Nd */
    private Attachment m71961Nd(Note note) {
        if (!C26117w.m106867s(note.getTempAttachment_str())) {
            Attachment tempAttachment = note.getTempAttachment();
            if (tempAttachment.getAttachmentType() == 26) {
                String local_Path = tempAttachment.getAtt_voice().getLocal_Path();
                if (!C26117w.m106867s(local_Path)) {
                    File file = new File(local_Path);
                    if (file.exists() && file.length() > 0) {
                        tempAttachment.getAtt_voice().setFileLength(file.length());
                        tempAttachment.getAtt_voice().setVoiceLength(m71974Qd(file));
                    }
                }
            }
            return tempAttachment;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xe */
    public void m72002Xe(TopicReply reply) {
        String strM87120k;
        if (!CommonUtils.isFastClick() && this.f66174l != null) {
            this.f66166j.destroyLoader(13);
            this.f66198r.setVisibility(0);
            if (reply.getIsPraise() == 1) {
                strM87120k = C21883s.m86788N(reply.getUuid(), this.f66174l.getCid());
            } else {
                strM87120k = C21883s.m87120k(reply.getUuid(), this.f66174l.getCid());
            }
            Bundle bundle = new Bundle();
            bundle.putString("url", strM87120k);
            this.f66166j.initLoader(13, bundle, new C18381i3(reply));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bf */
    public void m72017bf() {
        this.f66181m3 = ClassCastScreenManager.m101093h().m101129m();
        if (!isAdded()) {
            return;
        }
        if (this.f66181m3 == 1) {
            this.f66121W1.setText(getResources().getString(C8207R.string.mission_control_close));
            this.f66121W1.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_close, 0, 0);
            this.f66121W1.setTextColor(getResources().getColor(C8207R.color.color_screen_close));
            m72137Ce();
            return;
        }
        this.f66183n1.m101356u();
        this.f66121W1.setText(getResources().getString(C8207R.string.mission_control_open));
        this.f66121W1.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_open, 0, 0);
        this.f66121W1.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bg */
    public void m72018bg(String toast) {
        if (isResumed()) {
            C6518a.m23606k(this.f66162i, toast).m23623s();
        }
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m72061n9(ShowNoteFragmentNew2 showNoteFragmentNew2, List list) {
        showNoteFragmentNew2.m71969Pc(list);
        showNoteFragmentNew2.f66155f3.m102709u();
    }

    /* renamed from: nf */
    private void m72065nf(ArrayList<Attachment> list_attachment, Note note) {
        Attachment attachmentM71961Nd = m71961Nd(note);
        if (attachmentM71961Nd != null) {
            if (list_attachment == null) {
                list_attachment = new ArrayList<>();
            }
            list_attachment.add(attachmentM71961Nd);
            note.setTempAttachment_str(null);
            note.setTempAttachment(null);
            note.setAttachment(list_attachment);
            if (C26117w.m106852d(note.getUserId(), AccountManager.m97946E().m97969F().getUid())) {
                C32825f.m133578j().m133600s(note, getContext().getApplicationContext());
            }
        }
    }

    /* renamed from: p9 */
    public static /* synthetic */ void m72072p9(ShowNoteFragmentNew2 showNoteFragmentNew2) {
        showNoteFragmentNew2.getClass();
        new CustomerDialog(showNoteFragmentNew2.getActivity()).m24883z(C8207R.string.note_deletenoteinfo).m24862G(C8207R.string.comment_cancle, null).m24867L(C25727R.string.common_delete, showNoteFragmentNew2.new DialogInterfaceOnClickListenerC18430u2()).show();
    }

    /* renamed from: q9 */
    public static /* synthetic */ boolean m72078q9(ShowNoteFragmentNew2 showNoteFragmentNew2, View view, MotionEvent motionEvent) {
        showNoteFragmentNew2.getClass();
        showNoteFragmentNew2.f66151e2 = motionEvent.getRawX();
        showNoteFragmentNew2.f66154f2 = motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                if (Math.abs(showNoteFragmentNew2.f66151e2 - showNoteFragmentNew2.f66157g2) > 5.0f || Math.abs(showNoteFragmentNew2.f66154f2 - showNoteFragmentNew2.f66160h2) > 5.0f) {
                    showNoteFragmentNew2.f66203s1 = System.currentTimeMillis();
                    return false;
                }
                return false;
            }
            return false;
        }
        showNoteFragmentNew2.f66157g2 = showNoteFragmentNew2.f66151e2;
        showNoteFragmentNew2.f66160h2 = showNoteFragmentNew2.f66154f2;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r9 */
    public static /* synthetic */ void m72083r9(ShowNoteFragmentNew2 showNoteFragmentNew2, C32518b c32518b) {
        showNoteFragmentNew2.getClass();
        if (c32518b.m132375f()) {
            showNoteFragmentNew2.f66198r.setVisibility(0);
            return;
        }
        String str = "还原失败,请稍后重试";
        if (c32518b.m132376g()) {
            showNoteFragmentNew2.f66198r.setVisibility(8);
            TData tData = (TData) c32518b.f125855c;
            if (tData != null) {
                if (tData.getResult() == 1) {
                    C17373o.m67576n(showNoteFragmentNew2.f66162i).m67592x();
                    C17373o.m67576n(showNoteFragmentNew2.f66162i).m67591w();
                    Intent intent = new Intent();
                    intent.putExtra("noteCid", showNoteFragmentNew2.f66174l.getCid());
                    showNoteFragmentNew2.f66162i.setResult(-1, intent);
                    showNoteFragmentNew2.f66162i.finish();
                    return;
                }
                String errorMsg = tData.getErrorMsg();
                if (!TextUtils.isEmpty(errorMsg)) {
                    str = errorMsg;
                }
                C6518a.m23606k(showNoteFragmentNew2.f66162i, str).m23623s();
                return;
            }
            C6518a.m23606k(showNoteFragmentNew2.f66162i, "还原失败,请稍后重试").m23623s();
            return;
        }
        if (c32518b.m132373d()) {
            showNoteFragmentNew2.f66198r.setVisibility(8);
            C6518a.m23606k(showNoteFragmentNew2.f66162i, "还原失败,请稍后重试").m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: re */
    public void m72088re(boolean checkStatus) {
        ClassCastScreenManager.m101093h().m101122a0(getContext(), "", checkStatus, this.f66181m3, new C18375h2(checkStatus));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tg */
    public void m72101tg() {
        Audio audioM23057F;
        C7988k0 c7988k0;
        if (isResumed()) {
            if (C37911g.m155910D(requireContext()).m155932q().m23289G()) {
                String str = this.f66199r1;
                if (str != null) {
                    C7988k0 c7988k02 = this.f66187o1;
                    if (c7988k02 != null) {
                        c7988k02.m30264V(str);
                        this.f66187o1.m30246P(this.f66199r1);
                    }
                    this.f66199r1 = null;
                    return;
                }
                return;
            }
            if (!C37911g.m155910D(requireContext()).m155932q().m23289G() && (audioM23057F = C37911g.m155910D(requireContext()).m155932q().m23292J().m23057F()) != null) {
                String cid = ((Attachment) audioM23057F.getObject()).getCid();
                if (C37911g.m155910D(requireContext()).m155932q().m23292J().m23064M()) {
                    if (!C26117w.m106867s(this.f66199r1) && !C26117w.m106852d(this.f66199r1, cid) && (c7988k0 = this.f66187o1) != null) {
                        c7988k0.m30264V(this.f66199r1);
                        this.f66187o1.m30246P(this.f66199r1);
                    }
                    C7988k0 c7988k03 = this.f66187o1;
                    if (c7988k03 != null) {
                        c7988k03.m30216F1(cid);
                    }
                    this.f66199r1 = cid;
                    return;
                }
                C7988k0 c7988k04 = this.f66187o1;
                if (c7988k04 != null) {
                    c7988k04.m30264V(cid);
                    this.f66187o1.m30246P(cid);
                }
                this.f66199r1 = null;
            }
        }
    }

    /* renamed from: De */
    public void m72140De() {
        if (getActivity() != null && (getActivity() instanceof ShowNoteHeJiActivity)) {
            this.f66148d2.getViewTreeObserver().addOnGlobalLayoutListener(this.f66185n3);
        }
    }

    /* renamed from: Ef */
    public final void m72144Ef() {
        try {
            this.f66183n1.setOnOptionListener(new C18407p(ClassCastScreenManager.m101093h()));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F6 */
    public void mo29475F6(String classtime) {
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        if (this.f66053B == C10883e.f36860i0 && classCastScreenManagerM101093h.m101129m() == 1) {
            if (C26117w.m106852d(classtime, "classBefore")) {
                C40349c.m163836b().m163840f(m72148Gd(0));
            } else if (C26117w.m106852d(classtime, "classCenter")) {
                C40349c.m163836b().m163840f(m72148Gd(1));
            } else if (C26117w.m106852d(classtime, "classAfter")) {
                C40349c.m163836b().m163840f(m72148Gd(2));
            }
        }
    }

    /* renamed from: Fd */
    public final void m72145Fd() {
        C23290c.m93291f().m93296g(this.f66178m).observe(this, new C18343b0());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: J8 */
    public void mo29491J8(List<String> imageUrl, int position) {
        m72188Wf(position, imageUrl);
    }

    /* renamed from: Me */
    public final void m72159Me() {
        ClassTaskActivity.m48702c8(getContext(), this.f66211u1, this.f66207t1, 2);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: O */
    public void mo29510O(int time, String cid, String attachmentStr) {
        Attachment attachmentM156009a;
        if (!C26117w.m106867s(attachmentStr) && this.f66174l != null && (attachmentM156009a = C37914j.m156009a(attachmentStr)) != null && Objects.equals(this.f66174l.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            CoursePlayerWithNoteActivity.m81146X5(getActivity(), attachmentM156009a, time, cid, this.f66174l.getCid());
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: S7 */
    public void mo29527S7(List<String> imageUrl, int position, int[] downloadArr) {
        m72188Wf(position, imageUrl);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: U3 */
    public void mo29537U3(String html, int centerX, int y11) {
        if (System.currentTimeMillis() - this.f66203s1 >= 500 && this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.IDLE && System.currentTimeMillis() - this.f66067F1.getLastRefreshTime() >= 1000) {
            int scale = (int) (this.f66064E1.getScale() * y11);
            this.f66064E1.getLocationOnScreen(new int[2]);
            int iM23592a = (int) ((scale + r0[1]) - C6514d.m23592a(this.f66162i, 40.0f));
            if (iM23592a < 0) {
                iM23592a = 0;
            }
            this.f66073H1 = C17351f.m67363A(this.f66064E1, html, centerX, iM23592a, this.f66162i);
        }
    }

    /* renamed from: Ue */
    public void m72180Ue(String uId, String puid) {
        startActivityForResult(C24702w.m101055b(getContext(), puid, uId), 65281);
    }

    /* renamed from: Uf */
    public void m72181Uf() {
        m72213ff();
        if (this.f66074H2 == null) {
            this.f66074H2 = new NoteVoicePlayView(getContext());
        }
        this.f66074H2.setOnClickListener(new ViewOnClickListenerC18387k());
        this.f66077I2 = (WindowManager) getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f66080J2 = layoutParams;
        layoutParams.type = 2038;
        if (Build.VERSION.SDK_INT < 26) {
            layoutParams.type = 2002;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.gravity = 85;
        this.f66083K2 = (int) C6514d.m23592a(getContext(), 19.0f);
        int iM23592a = (int) C6514d.m23592a(getContext(), 83.0f);
        this.f66086L2 = iM23592a;
        WindowManager.LayoutParams layoutParams2 = this.f66080J2;
        layoutParams2.x = this.f66083K2;
        layoutParams2.y = iM23592a;
        layoutParams2.width = (int) C6514d.m23592a(getContext(), 60.0f);
        this.f66080J2.height = (int) C6514d.m23592a(getContext(), 60.0f);
        this.f66074H2.setWindowManagerParams(this.f66080J2);
        this.f66077I2.addView(this.f66074H2, this.f66080J2);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V3 */
    public void mo29543V3(int height) {
        C6335d.m22919d().mo22905d(ShowNoteFragmentNew.f65635Y3, "onWebContentHeightChanged:" + height);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V5 */
    public void mo29544V5(Attachment attachment, int y11, String id2) {
        if (System.currentTimeMillis() - this.f66203s1 >= 500 && this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.IDLE && System.currentTimeMillis() - this.f66067F1.getLastRefreshTime() >= 1000 && this.f66067F1.getCurrentRefreshStatus() != NoteDetailRefreshLayout.RefreshStatus.REFRESHING) {
            this.f66186o.post(new RunnableC18434v2(y11, attachment));
        }
    }

    /* renamed from: Ve */
    public final void m72184Ve(Attachment attachment) {
        C18520i.m72730a(getActivity(), attachment);
    }

    /* renamed from: Xd */
    public final boolean m72190Xd(Attachment attachment) {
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
                if (att_chat_course.getStatus() == 0 && !m72235me()) {
                    C6518a.m23606k(getContext(), "活动未发放").m23623s();
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("courseId", this.f66207t1);
                    bundle.putString("classId", this.f66211u1);
                    bundle.putString("uuid", this.f66225y1);
                    bundle.putString("aid", att_chat_course.getAid());
                    C40307a.m163712f().mo63276b(getContext(), bundle);
                }
                return true;
            }
            String url = att_chat_course.getUrl();
            if (!this.f66150e1 && !TextUtils.isEmpty(this.f66211u1) && !TextUtils.isEmpty(url)) {
                if (url.contains("classId=&")) {
                    url = url.replace("classId=", "classId=" + this.f66211u1);
                } else if (!url.contains("classId=")) {
                    url = url.concat("&classId=" + this.f66211u1);
                }
            }
            if (!TextUtils.isEmpty(url)) {
                if (url.contains("roleType=")) {
                    url = url.replace("roleType=", "roleType=" + this.f66215v1);
                } else if (!url.contains("roleType=")) {
                    if (!url.contains("?")) {
                        url = url + "?roleType=" + this.f66215v1;
                    } else {
                        url = url + "&roleType=" + this.f66215v1;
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
            case -1477807938:
                if (btnName.equals("BUTTON_RECALL")) {
                    c11 = 2;
                    break;
                }
                break;
            case -961893325:
                if (btnName.equals("BUTTON_READ_COUNT")) {
                    c11 = 3;
                    break;
                }
                break;
            case 422654711:
                if (btnName.equals("BUTTON_EDIT")) {
                    c11 = 4;
                    break;
                }
                break;
            case 423145656:
                if (btnName.equals("BUTTON_USER")) {
                    c11 = 5;
                    break;
                }
                break;
        }
        String strOptString = "";
        switch (c11) {
            case 0:
                if (this.f66056C != C10883e.f36858h0) {
                    this.f66186o.post(new Runnable() { // from class: com.chaoxing.mobile.note.ui.d2
                        @Override // java.lang.Runnable
                        public final void run() {
                            ShowNoteFragmentNew2.m72072p9(this.f66698a);
                        }
                    });
                    break;
                }
                break;
            case 1:
                if (this.f66174l != null) {
                    m72249sd();
                    break;
                }
                break;
            case 2:
                if (this.f66174l != null) {
                    m72191Xf();
                    break;
                }
                break;
            case 3:
                NoteInfo noteInfo = this.f66174l;
                if (noteInfo != null && noteInfo.getCanClickReadCount() == 1) {
                    Bundle bundle = new Bundle();
                    bundle.putString("noteId", this.f66174l.getCid());
                    bundle.putInt(C37777n.f139418q, this.f66174l.getReadPersonCount());
                    bundle.putString("s_readcount", this.f66174l.getS_readcount());
                    C8107h.m31046a(this.f66162i, NoteReaderFragment.class, bundle);
                    break;
                }
                break;
            case 4:
                this.f66079J1 = value;
                if (!C26117w.m106867s(value)) {
                    try {
                        strOptString = new JSONObject(value).optString("status");
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                m72238nd(-1, strOptString);
                if (this.f66174l != null) {
                    C35167g.m139740f();
                    break;
                }
                break;
            case 5:
                m72203be();
                TeachPlanData teachPlanData = this.f66228z1;
                if (teachPlanData != null && teachPlanData.getPlan() != null) {
                    m72180Ue(null, this.f66228z1.getPlan().getPuid());
                    break;
                } else if (this.f66113U1 != null) {
                    m72180Ue("", this.f66113U1.getCreateUid() + "");
                    break;
                } else {
                    NoteInfo noteInfo2 = this.f66174l;
                    if (noteInfo2 != null) {
                        m72180Ue(noteInfo2.getCreaterId(), this.f66174l.getCreaterPuid());
                        break;
                    }
                }
                break;
        }
    }

    /* renamed from: df */
    public void m72207df(boolean isFlat) {
        NoteInfo noteInfo;
        if (!isAdded()) {
            return;
        }
        C17381o c17381o = this.f66114U2;
        if (c17381o != null && (noteInfo = this.f66174l) != null) {
            c17381o.mo67676c(noteInfo, this.f66171k1);
        }
        if (this.f66053B == C10883e.f36858h0) {
            this.f66104R1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.home_menu_left), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f66104R1.setOnClickListener(new ViewOnClickListenerC18372h());
            this.f66104R1.setClickable(true);
            this.f66104R1.setEnabled(true);
            this.f66101Q1.setVisibility(8);
            this.f66104R1.setVisibility(0);
            return;
        }
        this.f66092N2 = isFlat;
        ViewOnClickListenerC18541n0 viewOnClickListenerC18541n0 = this.f66089M2;
        if (viewOnClickListenerC18541n0 != null) {
            viewOnClickListenerC18541n0.dismiss();
        }
        m72032ef();
        this.f66104R1.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_shared), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f66104R1.setOnClickListener(new ViewOnClickListenerC18377i());
        if (this.f66171k1) {
            NoteInfo noteInfo2 = this.f66174l;
            if (noteInfo2 != null && !C26117w.m106852d(noteInfo2.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                this.f66104R1.setVisibility(0);
                this.f66101Q1.setVisibility(0);
            } else {
                this.f66104R1.setVisibility(8);
                this.f66101Q1.setVisibility(8);
            }
        } else {
            if (this.f66113U1 == null && this.f66228z1 == null) {
                this.f66104R1.setVisibility(0);
            } else {
                this.f66104R1.setVisibility(8);
            }
            this.f66101Q1.setVisibility(0);
        }
        ViewGroup.LayoutParams layoutParams = this.f66101Q1.getLayoutParams();
        layoutParams.width = (int) C6514d.m23592a(getContext(), 44.0f);
        layoutParams.height = (int) C6514d.m23592a(getContext(), 22.0f);
    }

    /* renamed from: ed */
    public final NoteInfo m72208ed(Note note) {
        String s_readcount;
        NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(note);
        noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
        noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
        noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
        NoteBook noteBookM67176C = this.f66090N.m67176C(note.getNotebookCid());
        if (noteBookM67176C == null) {
            noteInfoConvertFromNote.setOpenedState(0);
            noteInfoConvertFromNote.setNotebookName(getString(C8207R.string.comment_root_folder));
        } else {
            noteInfoConvertFromNote.setOpenedState(noteBookM67176C.getOpenedState());
            noteInfoConvertFromNote.setNotebookName(noteBookM67176C.getName());
        }
        noteInfoConvertFromNote.setSchoolname(AccountManager.m97946E().m97969F().getSchoolname());
        noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
        UserAuth userAuth = new UserAuth();
        OperationAuth operationAuth = new OperationAuth();
        operationAuth.setDelete(0);
        userAuth.setOperationAuth(operationAuth);
        ReplyAuth replyAuth = new ReplyAuth();
        replyAuth.setDelete(1);
        replyAuth.setAdd(1);
        replyAuth.setTopSet(1);
        replyAuth.setUpdate(0);
        userAuth.setReplyAuth(replyAuth);
        noteInfoConvertFromNote.setUserAuth(userAuth);
        if (this.f66163i1 == 0) {
            this.f66163i1 = 1;
        }
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo != null) {
            s_readcount = noteInfo.getS_readcount();
        } else {
            s_readcount = "";
        }
        if (C26117w.m106867s(s_readcount) || C26117w.m106852d(s_readcount, "0")) {
            s_readcount = "1";
        }
        if (noteInfoConvertFromNote.getVersion() == 0) {
            noteInfoConvertFromNote.setVersion(1);
        }
        noteInfoConvertFromNote.setS_readcount(s_readcount);
        noteInfoConvertFromNote.setReadPersonCount(this.f66163i1);
        return noteInfoConvertFromNote;
    }

    /* renamed from: fd */
    public final void m72211fd(NoteInfo noteInfo) {
        this.f66163i1 = noteInfo.getReadPersonCount();
        this.f66174l.setReadPersonCount(noteInfo.getReadPersonCount());
        this.f66174l.setReadCount(noteInfo.getReadCount());
        this.f66174l.setPraise_count(noteInfo.getPraise_count());
        this.f66174l.setIsPraise(noteInfo.getIsPraise());
        this.f66174l.setUpdateText(noteInfo.getUpdateText());
        this.f66174l.setUpdateTimeStr(noteInfo.getUpdateTimeStr());
        this.f66174l.setPraise_users(noteInfo.getPraise_users());
        this.f66174l.setCategory(noteInfo.getCategory());
        this.f66174l.setUpdateTime(noteInfo.getUpdateTime());
        this.f66174l.setCreateTime(noteInfo.getCreateTime());
        this.f66174l.setShareUrl(noteInfo.getShareUrl());
        this.f66174l.setS_readcount(noteInfo.getS_readcount());
        this.f66174l.setS_praisecount(noteInfo.getS_praisecount());
        this.f66174l.setS_replycount(noteInfo.getS_replycount());
        this.f66174l.setCanClickReadCount(noteInfo.getCanClickReadCount());
        this.f66174l.setShowRead(noteInfo.getShowRead());
        this.f66174l.setShowPraise(noteInfo.getShowPraise());
        this.f66174l.setShowReplyPart(noteInfo.getShowReplyPart());
        this.f66174l.setClickPraise(noteInfo.getClickPraise());
        this.f66174l.setShowFloor(noteInfo.getShowFloor());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void fromNotePraisePage(C32620r praiseCountEvent) {
        if (isAdded() && this.f66174l != null) {
            List<PraiseUser> listM132594b = praiseCountEvent.m132594b();
            String strM132593a = praiseCountEvent.m132593a();
            int iM132596d = praiseCountEvent.m132596d();
            int iM132597e = praiseCountEvent.m132597e();
            if (iM132596d == 2 && C26117w.m106852d(strM132593a, this.f66174l.getCid())) {
                this.f66174l.setPraise_users(listM132594b);
                this.f66174l.setPraise_count(iM132597e);
                this.f66174l.setS_praisecount(praiseCountEvent.m132595c());
                NoteDetailAdapter noteDetailAdapter = this.f66058C1;
                if (noteDetailAdapter != null) {
                    noteDetailAdapter.m70086g2(this.f66174l);
                    this.f66058C1.notifyDataSetChanged();
                }
            }
        }
    }

    /* renamed from: gf */
    public void m72216gf() {
        if (getActivity() != null && (getActivity() instanceof ShowNoteHeJiActivity)) {
            this.f66148d2.getViewTreeObserver().removeOnGlobalLayoutListener(this.f66185n3);
        }
    }

    /* renamed from: id */
    public final void m72221id(String msg) {
        EventBus.getDefault().post(new C32625w(this.f66174l));
        if (this.f66162i instanceof ShowNoteHeJiActivity) {
            m72018bg(msg);
            C17381o c17381o = this.f66114U2;
            if (c17381o != null) {
                c17381o.mo67675b(this.f66174l);
                return;
            }
            return;
        }
        if (!C26117w.m106867s(msg)) {
            this.f66176l2.setText(msg);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f66176l2.getLayoutParams();
        if (marginLayoutParams != null) {
            float height = this.f66094O1.getHeight();
            if (height <= 0.0f) {
                height = C6514d.m23592a(getContext(), 48.0f);
            }
            marginLayoutParams.topMargin = (int) height;
        }
        this.f66202s.setVisibility(8);
        this.f66176l2.setVisibility(0);
        this.f66101Q1.setVisibility(8);
        this.f66104R1.setVisibility(8);
    }

    /* renamed from: jd */
    public final void m72223jd() {
        EventBus.getDefault().post(new C32625w(this.f66174l));
        Activity activity = this.f66162i;
        if (activity instanceof ShowNoteHeJiActivity) {
            C17381o c17381o = this.f66114U2;
            if (c17381o != null) {
                c17381o.mo67675b(this.f66174l);
                return;
            }
            return;
        }
        activity.finish();
    }

    /* renamed from: jg */
    public final void m72226jg(RecommendNote recommendNote) {
        m72214fg(recommendNote);
        Intent intent = new Intent(this.f66162i, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("noteId", recommendNote.getResourceId());
        intent.putExtra("createrPuId", recommendNote.getCreatorPuid());
        intent.putExtra("enterMarkType", this.f66196q2);
        intent.putExtra("isShowRecommend", false);
        this.f66162i.startActivity(intent);
        this.f66186o.postDelayed(new RunnableC18393l1(), 300L);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: k6 */
    public void mo29600k6(String html, int y11, String src, int position) {
        int i11;
        if (System.currentTimeMillis() - this.f66203s1 >= 500 && this.f66067F1.getCurrentRefreshStatus() == NoteDetailRefreshLayout.RefreshStatus.IDLE && System.currentTimeMillis() - this.f66067F1.getLastRefreshTime() >= 1000) {
            int scale = (int) (this.f66064E1.getScale() * y11);
            this.f66064E1.getLocationOnScreen(new int[2]);
            int iM23592a = (int) ((scale + r11[1]) - C6514d.m23592a(this.f66162i, 40.0f));
            if (iM23592a < 0) {
                i11 = 0;
            } else {
                i11 = iM23592a;
            }
            this.f66073H1 = C17351f.m67379o(this.f66064E1, html, src, i11, false, this.f66162i, new C18450z2());
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        super.mo29607m9();
        NoteReplyEditorFragment noteReplyEditorFragment = this.f66133Z1;
        if (noteReplyEditorFragment != null) {
            noteReplyEditorFragment.m56329Aa();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[LOOP:0: B:31:0x0073->B:156:?, LOOP_END, SYNTHETIC] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        C7988k0 c7988k0;
        List<TopicImage> list;
        TopicReply next;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65281) {
            return;
        }
        if (requestCode == 65298) {
            if (resultCode == -1 && data != null) {
                NoteInfo noteInfo = (NoteInfo) data.getParcelableExtra("noteInfo");
                this.f66174l = noteInfo;
                this.f66058C1.m70086g2(noteInfo);
                this.f66058C1.notifyDataSetChanged();
                this.f66072H = true;
                return;
            }
            return;
        }
        if (requestCode == 65285) {
            if (resultCode == -1) {
                if (this.f66174l != null) {
                    TopicReply topicReply = (TopicReply) data.getParcelableExtra("reply");
                    if (topicReply == null) {
                        this.f66224y = null;
                        return;
                    }
                    TopicReply topicReply2 = this.f66078J;
                    if (topicReply2 == null) {
                        if (this.f66224y == null) {
                            topicReply.setParent_id(-1L);
                            if (this.f66066F.getOrders() == 2) {
                                this.f66194q.add(topicReply);
                            } else {
                                this.f66194q.add(0, topicReply);
                            }
                        } else {
                            Iterator<TopicReply> it = this.f66194q.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                TopicReply next2 = it.next();
                                List<TopicReply> second_data = next2.getSecond_data();
                                if (next2.getId() != this.f66224y.getId() && second_data != null) {
                                    Iterator<TopicReply> it2 = second_data.iterator();
                                    while (it2.hasNext()) {
                                        next = it2.next();
                                        if (next.getId() == this.f66224y.getId()) {
                                            break;
                                        }
                                    }
                                    next = next2;
                                    if (next.getId() != this.f66224y.getId()) {
                                    }
                                } else {
                                    next = next2;
                                    if (next.getId() != this.f66224y.getId()) {
                                        if (!next.equals(next2)) {
                                            TopicReply topicReply3 = new TopicReply();
                                            topicReply3.setReplyToUid(this.f66224y.getCreater_id());
                                            topicReply3.setReplyToPuid(this.f66224y.getCreaterPuid());
                                            topicReply3.setReplyToName(this.f66224y.getCreater_name());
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
                        if (this.f66224y == null) {
                            this.f66218w++;
                            NoteInfo noteInfo2 = this.f66174l;
                            noteInfo2.setReply_count(noteInfo2.getReply_count() + 1);
                            this.f66174l.addS_replycount(1);
                        }
                        m72206cf(false);
                        this.f66224y = null;
                        if (!C26117w.m106867s(this.f66229z2)) {
                            this.f66096P.setHint(getString(C8207R.string.pcenter_letter_reply));
                        } else {
                            this.f66096P.setHint(getString(C8207R.string.reply_note_hint));
                        }
                        if (this.f66216v2 == 1) {
                            if (this.f66194q.size() == 0) {
                                this.f66058C1.m70100u2(false);
                                if (this.f66174l.getPraise_users() == null || this.f66174l.getPraise_users().isEmpty()) {
                                    this.f66058C1.m70089j2(8);
                                }
                                this.f66070G1.m74636r("");
                                this.f66070G1.m136884i(false);
                                this.f66058C1.m18563Q0(false);
                            } else {
                                this.f66070G1.m74636r(getString(C8207R.string.topiclist_code_thatall));
                                this.f66186o.postDelayed(new RunnableC18390k2(), 200L);
                                if (this.f66194q.size() == 1) {
                                    this.f66058C1.m70100u2(false);
                                } else {
                                    this.f66058C1.m70100u2(true);
                                }
                            }
                        }
                        NoteDetailAdapter noteDetailAdapter = this.f66058C1;
                        if (noteDetailAdapter != null) {
                            noteDetailAdapter.notifyDataSetChanged();
                        }
                    } else {
                        topicReply2.setContent(topicReply.getContent());
                        this.f66078J.setImg_data(topicReply.getImg_data());
                        this.f66078J.setUpdateText(topicReply.getUpdateText());
                        this.f66078J.setAtTo(topicReply.getAtTo());
                        if (topicReply.getAttachment() != null && topicReply.getAttachment().size() > 0) {
                            this.f66078J.setAttachment(topicReply.getAttachment());
                        }
                        NoteDetailAdapter noteDetailAdapter2 = this.f66058C1;
                        if (noteDetailAdapter2 != null) {
                            noteDetailAdapter2.notifyDataSetChanged();
                        }
                        if (!C26117w.m106867s(this.f66229z2)) {
                            this.f66096P.setHint(getString(C8207R.string.pcenter_letter_reply));
                        } else {
                            this.f66096P.setHint(getString(C8207R.string.reply_note_hint));
                        }
                        this.f66078J = null;
                        this.f66224y = null;
                    }
                    m72100te();
                    EventBus.getDefault().post(new C32626x(this.f66174l, true));
                    return;
                }
                return;
            }
            if (!C26117w.m106867s(this.f66229z2)) {
                this.f66096P.setHint(getString(C8207R.string.pcenter_letter_reply));
            } else {
                this.f66096P.setHint(getString(C8207R.string.reply_note_hint));
            }
            this.f66078J = null;
            this.f66224y = null;
            return;
        }
        if (requestCode == 65446 && resultCode == -1) {
            NoteDetailAdapter noteDetailAdapter3 = this.f66058C1;
            if (noteDetailAdapter3 != null) {
                noteDetailAdapter3.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 65284) {
            if (resultCode == -1) {
                this.f66162i.setResult(-1, data);
            }
            this.f66162i.finish();
            return;
        }
        if (requestCode == 65288) {
            if (resultCode == -1) {
                this.f66162i.setResult(-1);
                this.f66162i.finish();
                return;
            }
            return;
        }
        if (requestCode == 65315) {
            if (resultCode == -1 && data != null && (list = (List) data.getSerializableExtra("editImageList")) != null && !list.isEmpty()) {
                m72071og(list);
                return;
            }
            return;
        }
        if (requestCode == 65286) {
            if (resultCode == -1 && data != null) {
                this.f66162i.setResult(-1, data);
            }
            this.f66162i.finish();
            return;
        }
        if (requestCode == 886) {
            if (resultCode == -1 && data != null) {
                long longExtra = data.getLongExtra("playTime", 0L);
                String stringExtra = data.getStringExtra("cid");
                long j11 = longExtra / 1000;
                if (j11 > 0 && !C26117w.m106867s(stringExtra) && (c7988k0 = this.f66187o1) != null) {
                    c7988k0.m30300h0(stringExtra, (int) j11);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65289) {
            if (resultCode == -1) {
                C6518a.m23606k(this.f66162i, "保存成功").m23623s();
            }
        } else if (requestCode == 65298 && C33328b.m135101a(getActivity())) {
            m72181Uf();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f66162i = activity;
        C7694k c7694k = new C7694k(activity);
        this.f66195q1 = c7694k;
        c7694k.m29276k(this);
        this.f66135a0 = C8784t2.m34122d(activity);
        this.f66087M = C17337i.m67293t(activity);
        this.f66090N = C17334f.m67173u(activity);
        this.f66166j = getLoaderManager();
        this.f66170k = getArguments();
        this.f66221x = (InputMethodManager) this.f66162i.getApplicationContext().getSystemService("input_method");
        C17355j.m67430a().registerObserver(this.f66189o3);
        this.f66112U = C14146h.m54415i(this.f66162i, AccountManager.m97946E().m97969F().getUid());
        this.f66140b1 = new C16694s1(this.f66162i, this.f66144c1);
        this.f66082K1 = new C18548p();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (C25087b.m102808a()) {
            return false;
        }
        C17377s c17377s = this.f66208t2;
        if (c17377s != null && !c17377s.m67640c()) {
            return false;
        }
        if (this.f66053B == C10883e.f36860i0) {
            if (!this.f66177l3 && this.f66173k3) {
                m72201ag();
            }
            return this.f66177l3;
        }
        NoteReplyEditorFragment noteReplyEditorFragment = this.f66133Z1;
        if (noteReplyEditorFragment != null && noteReplyEditorFragment.isAdded()) {
            return this.f66133Z1.onBackPressed();
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        m71930Hf();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int i11;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            this.f66162i.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        Bundle bundle = this.f66170k;
        if (bundle == null) {
            C6518a.m23606k(this.f66162i, "获取笔记正文失败").m23623s();
            this.f66162i.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        this.f66178m = bundle.getString("noteId");
        this.f66126X2 = this.f66170k.getString("proIdStr");
        this.f66110T1 = this.f66170k.getString("teachPlanId");
        this.f66182n = this.f66170k.getString("s_noteId");
        this.f66115V = this.f66170k.getString("notebookCid");
        this.f66119W = this.f66170k.getString("notebookName");
        this.f66132Z0 = this.f66170k.getString("createrId");
        this.f66136a1 = this.f66170k.getString("createrPuId");
        this.f66053B = this.f66170k.getInt(C10883e.f36843a, 0);
        this.f66056C = this.f66170k.getInt("from", 0);
        this.f66108S2 = this.f66170k.getBoolean("showToolBar", true);
        this.f66111T2 = this.f66170k.getBoolean("showBottomBar", true);
        this.f66081K = this.f66170k.getBoolean("edit", false);
        this.f66084L = this.f66170k.getBoolean("isScrollToReply", false);
        this.f66156g1 = this.f66170k.getBoolean("showNoteDetail", false);
        this.f66159h1 = this.f66170k.getBoolean("isShowSign", true);
        this.f66095O2 = this.f66170k.getBoolean("canOpenDirect", false);
        this.f66207t1 = this.f66170k.getString("courseId");
        this.f66215v1 = this.f66170k.getInt("role", 0);
        this.f66219w1 = this.f66170k.getInt("isMirror", 0);
        this.f66211u1 = this.f66170k.getString("classId");
        this.f66222x1 = this.f66170k.getString("editorName");
        this.f66225y1 = this.f66170k.getString("uuid");
        this.f66051A1 = this.f66170k.getIntArray("list_tools");
        this.f66085L1 = this.f66170k.getInt("loadType", 0);
        this.f66088M1 = this.f66170k.getString("noteSyncUrl");
        this.f66196q2 = this.f66170k.getInt("enterMarkType", 0);
        this.f66204s2 = this.f66170k.getBoolean("isShowRecommend", false);
        this.f66099P2 = this.f66170k.getBoolean("canClickTitle", false);
        this.f66226y2 = this.f66170k.getString("analysisExt");
        this.f66059C2 = this.f66170k.getString("sendTag");
        this.f66229z2 = this.f66170k.getString("summary_uuid");
        this.f66052A2 = this.f66170k.getString("receiveParams");
        this.f66055B2 = this.f66170k.getString("ccParams");
        int i12 = this.f66170k.getInt("summaryStatus");
        this.f66122W2 = new C18585c(getActivity(), this.f66196q2);
        m72268yf(this.f66170k.getString("_note_heji_data_holder_id"));
        if (i12 == 1) {
            i11 = -1;
        } else {
            i11 = 0;
        }
        this.f66062D2 = i11;
        if (C26117w.m106865q(this.f66178m) && C26117w.m106867s(this.f66225y1) && C26117w.m106867s(this.f66110T1)) {
            C6518a.m23606k(this.f66162i, "获取笔记正文失败").m23623s();
            this.f66162i.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        NoteReplyOrder noteReplyOrder = new NoteReplyOrder();
        this.f66066F = noteReplyOrder;
        noteReplyOrder.setCid(this.f66178m);
        this.f66066F.setType(0);
        this.f66066F.setOrders(2);
        this.f66190p = new ArrayList();
        this.f66194q = new ArrayList();
        View viewInflate = inflater.inflate(C8207R.layout.fragment_note_body_new2, container, false);
        this.f66192p2 = inflater.inflate(C8207R.layout.fragment_note_body_draft_header, (ViewGroup) null);
        initView(viewInflate);
        m72248rg();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        m72217gg();
        f66044c4.clear();
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        m72134Be();
        m72213ff();
        classCastScreenManagerM101093h.m101099D(this.f66178m, 0);
        classCastScreenManagerM101093h.m101118W(this.f66209t3);
        C8780s3.m34062s(getContext()).m34074z(this);
        C8700c4.m33018k(getContext()).m33028p(this);
        EventBus.getDefault().unregister(this);
        this.f66135a0.m34134n();
        this.f66140b1.m64790p();
        ViewOnClickListenerC18541n0 viewOnClickListenerC18541n0 = this.f66089M2;
        if (viewOnClickListenerC18541n0 != null) {
            viewOnClickListenerC18541n0.dismiss();
        }
        if (this.f66064E1 != null) {
            this.f66064E1 = null;
        }
        NoteInfo noteInfo = this.f66174l;
        if (noteInfo != null && !C26117w.m106867s(noteInfo.getReadStatisticUrl())) {
            C26100f.m106618a(this.f66174l.getReadStatisticUrl() + "&quit=1");
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        C25087b.m102814i(getContext());
        AttDomHelper attDomHelper = this.f66155f3;
        if (attDomHelper != null) {
            attDomHelper.m102702n();
        }
        if ((getActivity() instanceof InterfaceC8100a) && this.f66205s3 != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f66205s3);
        }
        m72198Zf();
        m72216gf();
        m72199ad();
        super.onDestroyView();
        C32903a.m133756g().m133757d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f66195q1.mo29272c();
        C17355j.m67430a().unregisterObserver(this.f66189o3);
        this.f66195q1.m29276k(null);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C25087b.m102812g();
        this.f66135a0.m34132l();
        this.f66140b1.m64791q();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f66135a0.m34133m();
        m72077pe();
        if (C39327a.f143035m) {
            m72266xg();
        }
        this.f66140b1.m64792r();
        ClassCastScreenManager.m101093h().m101123c(this, this.f66209t3);
        if (this.f66091N1) {
            NBSFragmentSession.fragmentResumeEnd(this);
        } else {
            m71929Hd();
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
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f66205s3);
        }
        EventBus.getDefault().register(this);
        if (this.f66056C == C10883e.f36823G) {
            m72111ve();
        } else {
            m72250se();
        }
        m72027de();
        C8780s3.m34062s(getContext()).m34071n(this);
        C8700c4.m33018k(getContext()).m33025j(this);
        if (!C40551a.m164958a(getContext())) {
            try {
                C37911g.m155910D(requireContext()).m155927l(getViewLifecycleOwner(), this.f66142b3);
                C37911g.m155910D(requireContext()).m155929n(getViewLifecycleOwner(), this.f66138a3);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: pf */
    public final void m72243pf(NoteImage editorImgData) {
        C40496a.m164886b().mo31222a(new C18398m2(editorImgData)).execute();
    }

    /* renamed from: qe */
    public final void m72245qe() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        this.f66202s.setVisibility(8);
        if (!this.f66097P0) {
            this.f66198r.setVisibility(0);
        }
        C18593k.m73098E(this.f66162i, this.f66110T1, new C18353d0());
    }

    /* renamed from: qf */
    public void m72246qf(String msg) {
        C6335d.m22919d().mo22909i("openNote", msg);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void refreshDynamicReadCount(C32621s event) {
        NoteInfo noteInfo;
        String strM132604b = event.m132604b();
        int iM132603a = event.m132603a();
        int iM132606d = event.m132606d();
        if (!C26117w.m106867s(strM132604b) && iM132603a > 0 && iM132606d == 2 && (noteInfo = this.f66174l) != null && C26117w.m106852d(noteInfo.getCid(), strM132604b)) {
            this.f66174l.setReadPersonCount(iM132603a);
            this.f66174l.setS_readcount(event.m132605c());
            if (this.f66191p1) {
                if (this.f66174l.getEditorData() != null) {
                    if (this.f66184n2 == null) {
                        m72163Od();
                    }
                    this.f66184n2.setReadCount(iM132603a + "");
                    this.f66184n2.setS_readcount(event.m132605c());
                    NoteHeadInfo noteHeadInfo = (NoteHeadInfo) C22765e0.m91329a(this.f66184n2);
                    noteHeadInfo.setContent("");
                    if (this.f66092N2) {
                        noteHeadInfo.setHasDelete(1);
                    }
                    String strM107913D = C41243d.m166798a().m107913D(noteHeadInfo);
                    if (this.f66187o1 != null && !C26117w.m106867s(strM107913D)) {
                        this.f66187o1.m30256S0(strM107913D);
                        return;
                    }
                    return;
                }
                return;
            }
            m72206cf(this.f66171k1);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshNoteList(C32615m event) {
        if (isResumed()) {
            String strM132579a = event.m132579a();
            NoteInfo noteInfo = this.f66174l;
            if (noteInfo != null && C26117w.m106852d(strM132579a, noteInfo.getCid())) {
                C40496a.m164886b().mo31222a(new C18426t2()).mo31204a(this, new C18422s2());
            }
        }
    }

    /* renamed from: rg */
    public void m72248rg() {
        C40496a.m164886b().mo31222a(new C18348c0()).mo31204a(this, new C18415r());
    }

    /* renamed from: ue */
    public final void m72253ue() {
        String str;
        FragmentActivity activity = getActivity();
        if (C26117w.m106865q(this.f66182n)) {
            str = this.f66178m;
        } else {
            str = this.f66182n;
        }
        C18593k.m73094A(activity, str, RecommendType.InterfaceC22189g.f81785d, C22350b.f82407a, new C18338a0());
    }

    /* renamed from: we */
    public final void m72260we() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        String strM87234r8 = C21883s.m87234r8(this.f66207t1, this.f66225y1);
        this.f66202s.setVisibility(8);
        if (!this.f66097P0) {
            this.f66198r.setVisibility(0);
        }
        C40496a.m164887c().mo31222a(new C18363f0(strM87234r8)).mo31204a(this, new C18358e0());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: y2 */
    public void mo29658y2(String btnName, String value, String value2) {
        if (!C26117w.m106867s(value2)) {
            m72180Ue("", value2);
        }
    }

    /* renamed from: ye */
    public final void m72267ye(Attachment attachment) {
        AttNoteVideo att_noteVideo = attachment.getAtt_noteVideo();
        if (att_noteVideo == null) {
            return;
        }
        C20397k c20397k = new C20397k(getActivity());
        c20397k.m80749u(new C18357e(att_noteVideo));
        c20397k.m80743o(getActivity(), att_noteVideo.getResid(), att_noteVideo.getObjectId2());
    }

    /* renamed from: yf */
    public void m72268yf(String holderId) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        if (!C26117w.m106867s(holderId) && (dataHolderM31229e = DataHolder.m31229e(holderId, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null && !selectNoteData.isEmpty()) {
            this.f66102Q2 = new ArrayList<>();
            Iterator<Parcelable> it = selectNoteData.iterator();
            while (it.hasNext()) {
                Parcelable next = it.next();
                if (next instanceof NoteInfo) {
                    this.f66102Q2.add((NoteInfo) next);
                }
            }
        }
    }

    /* renamed from: yg */
    public final void m72269yg(String noteBookCid, String creatorId, String creatorPuId) {
        if ((TextUtils.equals(creatorId, AccountManager.m97946E().m97969F().getUid()) || TextUtils.equals(creatorPuId, AccountManager.m97946E().m97969F().getPuid())) && !C26117w.m106867s(this.f66115V)) {
            NoteBook noteBookM67176C = C17334f.m67173u(this.f66162i).m67176C(noteBookCid);
            if (noteBookM67176C != null) {
                this.f66119W = noteBookM67176C.getName();
            } else {
                this.f66119W = "根目录";
                this.f66115V = "";
            }
        }
    }

    /* renamed from: zg */
    public final void m72271zg() {
        m72022cg();
        List<Parcelable> list = this.f66190p;
        if (list != null && !list.isEmpty()) {
            for (int size = this.f66190p.size() - 1; size >= 0; size--) {
                Parcelable parcelable = this.f66190p.get(size);
                if (parcelable instanceof TopicReply) {
                    this.f66190p.remove(size);
                } else if (parcelable instanceof NoteReplyMoreBean) {
                    this.f66190p.remove(size);
                }
            }
        }
        m72087rd();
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

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: X */
    public void mo29549X(boolean hasContent) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b5 */
    public void mo29563b5(String text) {
    }

    /* renamed from: ce */
    public void m72205ce(boolean clearFocus) {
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

    @Subscribe
    public void openLive(C32580v event) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: t8 */
    public void mo29640t8(int windowHeight) {
    }

    /* renamed from: Qf */
    private void m71975Qf() {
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

    /* renamed from: be */
    public void m72203be() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: s4 */
    public void mo29634s4() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: u6 */
    public void mo29646u6() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: w4 */
    public void mo29654w4() {
    }

    /* renamed from: xg */
    public final void m72266xg() {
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

    /* renamed from: Pe */
    public void m72167Pe(String data, boolean interrupted) {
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
    /* renamed from: L4 */
    public void mo29498L4(String html, int y11, String src, int position, String id2) {
    }
}
