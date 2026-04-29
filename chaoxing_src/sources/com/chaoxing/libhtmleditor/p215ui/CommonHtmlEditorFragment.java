package com.chaoxing.libhtmleditor.p215ui;

import ae.C0133a;
import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.JsResult;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.webkit.WebSettingsCompat;
import androidx.webkit.WebViewFeature;
import ax.C2815a;
import bw.C3030c;
import ca.C3168a;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.camera.JCameraView;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Card;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.VideoConfig;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.libhtmleditor.bean.C7677a;
import com.chaoxing.libhtmleditor.bean.C7678b;
import com.chaoxing.libhtmleditor.bean.CreatePptActiveResponse;
import com.chaoxing.libhtmleditor.bean.OpenImage;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.libhtmleditor.manager.C7687d;
import com.chaoxing.libhtmleditor.manager.C7690g;
import com.chaoxing.libhtmleditor.manager.C7692i;
import com.chaoxing.libhtmleditor.manager.C7693j;
import com.chaoxing.libhtmleditor.manager.C7694k;
import com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment;
import com.chaoxing.libhtmleditor.widget.EditorWebView;
import com.chaoxing.libhtmleditor.widget.RecordBarView;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.libspeechrecognizer.C8186j;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.bean.CourseList;
import com.chaoxing.mobile.attachment.bean.ForwardCourse;
import com.chaoxing.mobile.attachment.bean.ForwardSetting;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.RedPacketForPay;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.UserToken;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.downloadspecial.DialogC12073b;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.editor.bean.PlayVoiceAttachment;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupActivity;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22800w;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.panel.C23150c;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.view.MarkRecordView;
import com.chaoxing.record.view.MarkVideoView;
import com.chaoxing.record.view.RecordRecognizeView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.gson.C26861d;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechError;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.tencent.open.SocialConstants;
import de.C32518b;
import dk.C32608f;
import fj.InterfaceC33088a;
import fj.InterfaceC33090c;
import fj.InterfaceC33091d;
import fj.InterfaceC33092e;
import fj.InterfaceC33093f;
import fj.InterfaceC33094g;
import ie.C33960f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kw.C37267a;
import md.AbstractC37734d;
import md.C37732b;
import md.C37735e;
import ne.C37914j;
import ne.InterfaceC37920p;
import ne.InterfaceC37924t;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a4.InterfaceC0070f;
import p054c0.C3046g;
import p1063wv.C41240a;
import p1063wv.C41243d;
import p1144z3.AbstractC41861n;
import p571fa.HandlerC33023b;
import p624he.C33627c;
import p664iw.C34976l;
import p664iw.C34979o;
import p810od.C38137d;
import p810od.C38138e;
import p858pd.C38979a;
import p881qd.C39277c;
import p881qd.C39278d;
import p921rh.C39569b;
import p951t.C40111a;
import p963tb.C40267b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import q50.InterfaceC39210l;
import tg.C40302u;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CommonHtmlEditorFragment extends BaseFragment2 implements InterfaceC37924t, InterfaceC8028x1, EditorOperationBottomFragment.InterfaceC7829m, C7694k.a, View.OnClickListener, RecordRecognizeView.InterfaceC23931b, InterfaceC37920p, C7693j.a {

    /* renamed from: A3 */
    public static final String f25067A3 = "child_notebook";

    /* renamed from: B2 */
    public static final int f25068B2 = 1080;

    /* renamed from: B3 */
    public static final String f25069B3 = "createrPuid";

    /* renamed from: C2 */
    public static final String f25070C2 = "listAttachment";

    /* renamed from: C3 */
    public static final String f25071C3 = "proIdStr";

    /* renamed from: D2 */
    public static final String f25072D2 = "noteBook";

    /* renamed from: D3 */
    public static final String f25073D3 = "needupload";

    /* renamed from: E2 */
    public static final String f25074E2 = "showNoteDetail";

    /* renamed from: E3 */
    public static final String f25075E3 = "needGetRecentNotebook";

    /* renamed from: F2 */
    public static final String f25076F2 = "releateId";

    /* renamed from: F3 */
    public static final int f25077F3 = 65360;

    /* renamed from: G2 */
    public static final String f25078G2 = "canChangeFolder";

    /* renamed from: H2 */
    public static final String f25080H2 = "isSaveDraft";

    /* renamed from: H3 */
    public static final int f25081H3 = 65361;

    /* renamed from: I2 */
    public static final String f25082I2 = "isShowSaveDraftPmt";

    /* renamed from: J2 */
    public static final String f25083J2 = "isReadNoteDraft";

    /* renamed from: K2 */
    public static final String f25084K2 = "needReturnData";

    /* renamed from: L2 */
    public static final String f25085L2 = "useNewEditor";

    /* renamed from: M2 */
    public static final String f25086M2 = "courseId";

    /* renamed from: N2 */
    public static final String f25087N2 = "classId";

    /* renamed from: O2 */
    public static final String f25088O2 = "extension";

    /* renamed from: P2 */
    public static final String f25089P2 = "pictureList";

    /* renamed from: Q2 */
    public static final String f25090Q2 = "title";

    /* renamed from: R2 */
    public static final String f25091R2 = "content";

    /* renamed from: S1 */
    public static final String f25092S1 = "previewMode";

    /* renamed from: S2 */
    public static final String f25093S2 = "noteId";

    /* renamed from: T1 */
    public static final String f25094T1 = "imgMaxSize";

    /* renamed from: T2 */
    public static final String f25095T2 = "editorData";

    /* renamed from: U1 */
    public static final String f25096U1 = "_editorData_holder_id";

    /* renamed from: U2 */
    public static final String f25097U2 = "contentPlaceholder";

    /* renamed from: V1 */
    public static final int f25098V1 = 1;

    /* renamed from: V2 */
    public static final String f25099V2 = "titleplaceholder";

    /* renamed from: W1 */
    public static final int f25100W1 = 2;

    /* renamed from: W2 */
    public static final String f25101W2 = "titleDiv";

    /* renamed from: X1 */
    public static final int f25102X1 = 1;

    /* renamed from: X2 */
    public static final String f25103X2 = "role";

    /* renamed from: Y1 */
    public static final String f25104Y1 = "textFileUri";

    /* renamed from: Y2 */
    public static final String f25105Y2 = "isMirror";

    /* renamed from: Z2 */
    public static final String f25107Z2 = "teachPlanId";

    /* renamed from: a3 */
    public static final String f25109a3 = "folderId";

    /* renamed from: b3 */
    public static final String f25111b3 = "other";

    /* renamed from: c2 */
    public static final int f25112c2 = 62246;

    /* renamed from: c3 */
    public static final String f25113c3 = "classtime";

    /* renamed from: d2 */
    public static final int f25114d2 = 1;

    /* renamed from: d3 */
    public static final String f25115d3 = "action";

    /* renamed from: e2 */
    public static final int f25116e2 = 65317;

    /* renamed from: e3 */
    public static final String f25117e3 = "list_tools";

    /* renamed from: f2 */
    public static final int f25118f2 = 65318;

    /* renamed from: f3 */
    public static final String f25119f3 = "listImg";

    /* renamed from: g2 */
    public static final int f25120g2 = 62241;

    /* renamed from: g3 */
    public static final String f25121g3 = "focusPosition";

    /* renamed from: h2 */
    public static final int f25122h2 = 62242;

    /* renamed from: h3 */
    public static final String f25123h3 = "tempAttachment";

    /* renamed from: i2 */
    public static final int f25124i2 = 65320;

    /* renamed from: i3 */
    public static final String f25125i3 = "isFromFloatView";

    /* renamed from: j2 */
    public static final int f25126j2 = 65319;

    /* renamed from: j3 */
    public static final String f25127j3 = "templateType";

    /* renamed from: k2 */
    public static final int f25128k2 = 62246;

    /* renamed from: k3 */
    public static final String f25129k3 = "canRecord";

    /* renamed from: l2 */
    public static final int f25130l2 = 62247;

    /* renamed from: l3 */
    public static final String f25131l3 = "showRecord";

    /* renamed from: m2 */
    public static final int f25132m2 = 62244;

    /* renamed from: m3 */
    public static final String f25133m3 = "isCooperateNote";

    /* renamed from: n2 */
    public static final int f25134n2 = 62245;

    /* renamed from: n3 */
    public static final String f25135n3 = "isLiveNote";

    /* renamed from: o2 */
    public static final int f25136o2 = 65346;

    /* renamed from: o3 */
    public static final String f25137o3 = "cancelFloatView";

    /* renamed from: p2 */
    public static final int f25138p2 = 65348;

    /* renamed from: p3 */
    public static final String f25139p3 = "replyNotice";

    /* renamed from: q2 */
    public static final int f25140q2 = 65315;

    /* renamed from: q3 */
    public static final String f25141q3 = "resourcesType";

    /* renamed from: r2 */
    public static final int f25142r2 = 61217;

    /* renamed from: r3 */
    public static final String f25143r3 = "resourcesId";

    /* renamed from: s2 */
    public static final int f25144s2 = 65332;

    /* renamed from: s3 */
    public static final String f25145s3 = "editorName";

    /* renamed from: t2 */
    public static final int f25146t2 = 65368;

    /* renamed from: t3 */
    public static final String f25147t3 = "teachPlanVersion";

    /* renamed from: u2 */
    public static final int f25148u2 = 65369;

    /* renamed from: u3 */
    public static final String f25149u3 = "folder";

    /* renamed from: v2 */
    public static final int f25150v2 = 65078;

    /* renamed from: v3 */
    public static final String f25151v3 = "isFromMenu";

    /* renamed from: w2 */
    public static final int f25152w2 = 65079;

    /* renamed from: w3 */
    public static final String f25153w3 = "loadType";

    /* renamed from: x2 */
    public static final int f25154x2 = 99999;

    /* renamed from: x3 */
    public static final String f25155x3 = "noteSyncUrl";

    /* renamed from: y2 */
    public static final int f25156y2 = 0;

    /* renamed from: y3 */
    public static final String f25157y3 = "ocr_text";

    /* renamed from: z2 */
    public static final int f25158z2 = 13107;

    /* renamed from: z3 */
    public static final String f25159z3 = "heji_notebook";

    /* renamed from: A */
    public String f25160A;

    /* renamed from: A1 */
    public int f25161A1;

    /* renamed from: B1 */
    public InterfaceC7761p2 f25163B1;

    /* renamed from: C */
    public String f25164C;

    /* renamed from: C1 */
    public String f25166C1;

    /* renamed from: D */
    public String f25167D;

    /* renamed from: E */
    public int f25169E;

    /* renamed from: E1 */
    public boolean f25170E1;

    /* renamed from: F */
    public boolean f25171F;

    /* renamed from: F1 */
    public boolean f25172F1;

    /* renamed from: G */
    public int f25173G;

    /* renamed from: H */
    public String f25175H;

    /* renamed from: H1 */
    public InterfaceC7745l2 f25176H1;

    /* renamed from: I */
    public Long f25177I;

    /* renamed from: J */
    public int[] f25179J;

    /* renamed from: K */
    public Attachment f25181K;

    /* renamed from: L */
    public RecordBarView f25183L;

    /* renamed from: M */
    public C7997n0 f25185M;

    /* renamed from: O */
    public RecordRecognizeView f25189O;

    /* renamed from: P */
    public AnimationDrawable f25191P;

    /* renamed from: Q */
    public RelativeLayout f25194Q;

    /* renamed from: Q1 */
    public InterfaceC7765q2 f25195Q1;

    /* renamed from: T */
    public String f25199T;

    /* renamed from: U */
    public int f25200U;

    /* renamed from: V */
    public String f25201V;

    /* renamed from: W0 */
    public View f25204W0;

    /* renamed from: X */
    public boolean f25205X;

    /* renamed from: X0 */
    public View f25206X0;

    /* renamed from: Y */
    public int f25207Y;

    /* renamed from: Y0 */
    public boolean f25208Y0;

    /* renamed from: a0 */
    public int f25211a0;

    /* renamed from: b0 */
    public MarkRecordView f25213b0;

    /* renamed from: c0 */
    public MarkVideoView f25215c0;

    /* renamed from: d1 */
    public float f25217d1;

    /* renamed from: e1 */
    public float f25218e1;

    /* renamed from: f1 */
    public float f25219f1;

    /* renamed from: g1 */
    public float f25220g1;

    /* renamed from: h1 */
    public String f25221h1;

    /* renamed from: i */
    public EditorWebView f25222i;

    /* renamed from: j */
    public View f25224j;

    /* renamed from: k */
    public C7988k0 f25226k;

    /* renamed from: k1 */
    public String f25227k1;

    /* renamed from: l */
    public EditorOperationBottomFragment f25228l;

    /* renamed from: l1 */
    public String f25229l1;

    /* renamed from: m */
    public EditorData f25230m;

    /* renamed from: n */
    public InterfaceC7749m2 f25232n;

    /* renamed from: o1 */
    public boolean f25235o1;

    /* renamed from: p1 */
    public boolean f25237p1;

    /* renamed from: q1 */
    public boolean f25239q1;

    /* renamed from: r */
    public TextView f25240r;

    /* renamed from: r1 */
    public String f25241r1;

    /* renamed from: s1 */
    public int[][] f25243s1;

    /* renamed from: t */
    public View f25244t;

    /* renamed from: t1 */
    public String f25245t1;

    /* renamed from: u */
    public LinearLayout f25246u;

    /* renamed from: u1 */
    public String f25247u1;

    /* renamed from: v */
    public C7694k f25248v;

    /* renamed from: v1 */
    public String f25249v1;

    /* renamed from: w */
    public List<? extends TopicImage> f25250w;

    /* renamed from: w1 */
    public Group f25251w1;

    /* renamed from: x */
    public CustomerDialog f25252x;

    /* renamed from: y1 */
    public TextView f25255y1;

    /* renamed from: z1 */
    public PopupWindow f25257z1;

    /* renamed from: Z1 */
    public static Executor f25106Z1 = C10881c.m41487g();

    /* renamed from: a2 */
    public static Executor f25108a2 = C10881c.m41487g();

    /* renamed from: b2 */
    public static String f25110b2 = null;

    /* renamed from: A2 */
    public static int f25066A2 = 20;

    /* renamed from: G3 */
    public static int f25079G3 = CreateNewGroupActivity.f51002U;

    /* renamed from: o */
    public boolean f25234o = false;

    /* renamed from: p */
    public int f25236p = 65080;

    /* renamed from: q */
    public int f25238q = C23150c.f85391U;

    /* renamed from: s */
    public int f25242s = 0;

    /* renamed from: y */
    public ArrayList<ForwardPictureInfo> f25254y = null;

    /* renamed from: z */
    public ArrayList<Attachment> f25256z = null;

    /* renamed from: B */
    public String f25162B = null;

    /* renamed from: N */
    public SimpleDateFormat f25187N = new SimpleDateFormat("H:mm:ss");

    /* renamed from: R */
    public int f25196R = -1;

    /* renamed from: S */
    public boolean f25198S = false;

    /* renamed from: W */
    public boolean f25203W = true;

    /* renamed from: Z */
    public String f25209Z = "";

    /* renamed from: C0 */
    public WindowManager f25165C0 = null;

    /* renamed from: P0 */
    public WindowManager.LayoutParams f25192P0 = null;

    /* renamed from: V0 */
    public WindowManager.LayoutParams f25202V0 = null;

    /* renamed from: Z0 */
    public int f25210Z0 = -1;

    /* renamed from: a1 */
    public int f25212a1 = -1;

    /* renamed from: b1 */
    public int f25214b1 = -1;

    /* renamed from: c1 */
    public int f25216c1 = -1;

    /* renamed from: i1 */
    public boolean f25223i1 = true;

    /* renamed from: j1 */
    public boolean f25225j1 = true;

    /* renamed from: m1 */
    public boolean f25231m1 = false;

    /* renamed from: n1 */
    public ArrayList<Object> f25233n1 = new ArrayList<>();

    /* renamed from: x1 */
    public long f25253x1 = 0;

    /* renamed from: D1 */
    public String f25168D1 = "";

    /* renamed from: G1 */
    public Handler f25174G1 = new HandlerC7738k(this);

    /* renamed from: I1 */
    public InterfaceC33088a f25178I1 = new C7708c1();

    /* renamed from: J1 */
    public InterfaceC33091d f25180J1 = new C7752n1();

    /* renamed from: K1 */
    public boolean f25182K1 = true;

    /* renamed from: L1 */
    public InterfaceC33094g f25184L1 = new C7730i();

    /* renamed from: M1 */
    public InterfaceC33093f f25186M1 = new C7734j();

    /* renamed from: N1 */
    public InterfaceC7757o2 f25188N1 = new C7746m();

    /* renamed from: O1 */
    public int f25190O1 = -1;

    /* renamed from: P1 */
    public boolean f25193P1 = false;

    /* renamed from: R1 */
    public InterfaceC8101b f25197R1 = new C7733i2();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a */
    public class C7698a implements InterfaceC33094g {
        public C7698a() {
        }

        @Override // fj.InterfaceC33094g
        /* renamed from: a */
        public void mo29668a(List<Resource> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            CommonHtmlEditorFragment.this.m29596jd(list, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a0 */
    public class C7699a0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f25259a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC7757o2 f25260b;

        /* renamed from: c */
        public final /* synthetic */ String f25261c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public a(Attachment attachment) {
                this.val$attachment = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.m29547Wc(this.val$attachment);
                InterfaceC7757o2 interfaceC7757o2 = C7699a0.this.f25260b;
                if (interfaceC7757o2 != null) {
                    interfaceC7757o2.mo29689a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public b(Attachment attachment) {
                this.val$attachment = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.m29547Wc(this.val$attachment);
                InterfaceC7757o2 interfaceC7757o2 = C7699a0.this.f25260b;
                if (interfaceC7757o2 != null) {
                    interfaceC7757o2.mo29689a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a0$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public c(Attachment attachment) {
                this.val$attachment = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.m29547Wc(this.val$attachment);
                InterfaceC7757o2 interfaceC7757o2 = C7699a0.this.f25260b;
                if (interfaceC7757o2 != null) {
                    interfaceC7757o2.mo29689a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a0$d */
        public class d implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;
            final /* synthetic */ String val$cover;
            final /* synthetic */ long val$finalDuration;

            public d(Attachment attachment, long j11, String str) {
                this.val$attachment = attachment;
                this.val$finalDuration = j11;
                this.val$cover = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.m29656xc(this.val$attachment, this.val$finalDuration, this.val$cover);
                InterfaceC7757o2 interfaceC7757o2 = C7699a0.this.f25260b;
                if (interfaceC7757o2 != null) {
                    interfaceC7757o2.mo29689a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a0$e */
        public class e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONArray val$jsonArrayHeight;
            final /* synthetic */ JSONArray val$jsonArrayWidth;
            final /* synthetic */ JSONArray val$jsonCode;
            final /* synthetic */ JSONArray val$jsonPath;

            public e(JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, JSONArray jSONArray4) {
                this.val$jsonPath = jSONArray;
                this.val$jsonCode = jSONArray2;
                this.val$jsonArrayWidth = jSONArray3;
                this.val$jsonArrayHeight = jSONArray4;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.f25226k.m30250Q0(this.val$jsonPath.toString(), this.val$jsonCode.toString(), this.val$jsonArrayWidth.toString(), this.val$jsonArrayHeight.toString(), 50);
                InterfaceC7757o2 interfaceC7757o2 = C7699a0.this.f25260b;
                if (interfaceC7757o2 != null) {
                    interfaceC7757o2.mo29689a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a0$f */
        public class f implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public f(Attachment attachment) {
                this.val$attachment = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.m29547Wc(this.val$attachment);
                InterfaceC7757o2 interfaceC7757o2 = C7699a0.this.f25260b;
                if (interfaceC7757o2 != null) {
                    interfaceC7757o2.mo29689a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a0$g */
        public class g implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public g(Attachment attachment) {
                this.val$attachment = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.m29547Wc(this.val$attachment);
                InterfaceC7757o2 interfaceC7757o2 = C7699a0.this.f25260b;
                if (interfaceC7757o2 != null) {
                    interfaceC7757o2.mo29689a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a0$h */
        public class h implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public h(Attachment attachment) {
                this.val$attachment = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.m29547Wc(this.val$attachment);
                InterfaceC7757o2 interfaceC7757o2 = C7699a0.this.f25260b;
                if (interfaceC7757o2 != null) {
                    interfaceC7757o2.mo29689a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7699a0(ArrayList arrayList, InterfaceC7757o2 interfaceC7757o2, String str) {
            this.f25259a = arrayList;
            this.f25260b = interfaceC7757o2;
            this.f25261c = str;
        }

        /* renamed from: a */
        public Void m29669a() throws NumberFormatException {
            Attachment attachment;
            int i11;
            int i12;
            NBSRunnableInstrumentation.preRunMethod(this);
            int i13 = 0;
            while (true) {
                String strM135959g = null;
                if (i13 >= this.f25259a.size()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                Attachment attachment2 = (Attachment) this.f25259a.get(i13);
                if (attachment2.getAttachmentType() != 18) {
                    Handler handler = CommonHtmlEditorFragment.this.f25174G1;
                    if (handler != null) {
                        handler.post(new a(attachment2));
                    }
                } else if (C40307a.m163711e().mo63259h(attachment2.getAtt_clouddisk()) || C40307a.m163711e().mo63267p(attachment2.getAtt_clouddisk())) {
                    try {
                        strM135959g = C33627c.m135959g(C21883s.m86917W2(attachment2.getAtt_clouddisk().getResid(), this.f25261c));
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    if (C26117w.m106867s(strM135959g)) {
                        Handler handler2 = CommonHtmlEditorFragment.this.f25174G1;
                        if (handler2 != null) {
                            handler2.post(new b(attachment2));
                        }
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject(strM135959g);
                            if (jSONObject.optBoolean("result")) {
                                String strOptString = jSONObject.optString("data");
                                if (!C26117w.m106867s(strOptString)) {
                                    JSONArray jSONArray = new JSONArray(strOptString);
                                    if (jSONArray.length() <= 0) {
                                        Handler handler3 = CommonHtmlEditorFragment.this.f25174G1;
                                        if (handler3 != null) {
                                            handler3.post(new c(attachment2));
                                        }
                                    } else {
                                        int i14 = 0;
                                        while (i14 < jSONArray.length()) {
                                            JSONObject jSONObject2 = new JSONObject(jSONArray.getString(i14));
                                            if (C40307a.m163711e().mo63267p(attachment2.getAtt_clouddisk())) {
                                                long jOptLong = jSONObject2.optLong("duration");
                                                if (jOptLong == 0 && attachment2.getAtt_clouddisk().getDuration() > 0) {
                                                    jOptLong = attachment2.getAtt_clouddisk().getDuration();
                                                }
                                                String strOptString2 = jSONObject2.optString("screenshot");
                                                Handler handler4 = CommonHtmlEditorFragment.this.f25174G1;
                                                if (handler4 != null) {
                                                    Attachment attachment3 = attachment2;
                                                    attachment = attachment3;
                                                    handler4.post(new d(attachment3, jOptLong, strOptString2));
                                                } else {
                                                    attachment = attachment2;
                                                }
                                            } else {
                                                attachment = attachment2;
                                                if (C40307a.m163711e().mo63259h(attachment.getAtt_clouddisk())) {
                                                    String strOptString3 = jSONObject2.optString("http");
                                                    String strOptString4 = jSONObject2.optString("size");
                                                    if (C26117w.m106867s(strOptString4) || !strOptString4.contains("x")) {
                                                        i11 = 0;
                                                        i12 = 0;
                                                    } else {
                                                        String[] strArrSplit = strOptString4.split("x");
                                                        i12 = Integer.parseInt(strArrSplit[0]);
                                                        i11 = Integer.parseInt(strArrSplit[1]);
                                                    }
                                                    NoteImage noteImageM163671r = C40302u.m163653k(CommonHtmlEditorFragment.this.f26984e).m163671r(strOptString3);
                                                    if (noteImageM163671r == null) {
                                                        noteImageM163671r = new NoteImage();
                                                        noteImageM163671r.setImgUrl(strOptString3);
                                                        noteImageM163671r.setWidth(i12);
                                                        noteImageM163671r.setCode(UUID.randomUUID().toString());
                                                        noteImageM163671r.setHeight(i11);
                                                        C40302u.m163653k(CommonHtmlEditorFragment.this.getContext()).m163676y(noteImageM163671r);
                                                    }
                                                    JSONArray jSONArray2 = new JSONArray();
                                                    JSONArray jSONArray3 = new JSONArray();
                                                    NoteImage noteImage = noteImageM163671r;
                                                    JSONArray jSONArray4 = new JSONArray();
                                                    JSONArray jSONArray5 = new JSONArray();
                                                    if (C26117w.m106867s(noteImage.getLocalPath())) {
                                                        jSONArray2.put(noteImage.getImgUrl());
                                                    } else {
                                                        File file = new File(noteImage.getLocalPath());
                                                        if (file.isFile()) {
                                                            jSONArray2.put(Uri.fromFile(file).toString());
                                                        } else {
                                                            jSONArray2.put(noteImage.getImgUrl());
                                                        }
                                                    }
                                                    jSONArray3.put(noteImage.getCode());
                                                    jSONArray4.put(noteImage.getWidth());
                                                    jSONArray5.put(noteImage.getHeight());
                                                    Handler handler5 = CommonHtmlEditorFragment.this.f25174G1;
                                                    if (handler5 != null) {
                                                        handler5.post(new e(jSONArray2, jSONArray3, jSONArray4, jSONArray5));
                                                    }
                                                } else {
                                                    Handler handler6 = CommonHtmlEditorFragment.this.f25174G1;
                                                    if (handler6 != null) {
                                                        handler6.post(new f(attachment));
                                                    }
                                                }
                                            }
                                            i14++;
                                            attachment2 = attachment;
                                        }
                                    }
                                }
                            } else {
                                Handler handler7 = CommonHtmlEditorFragment.this.f25174G1;
                                if (handler7 != null) {
                                    handler7.post(new g(attachment2));
                                }
                            }
                        } catch (JSONException e12) {
                            e12.printStackTrace();
                        }
                    }
                } else {
                    Handler handler8 = CommonHtmlEditorFragment.this.f25174G1;
                    if (handler8 != null) {
                        handler8.post(new h(attachment2));
                    }
                }
                i13++;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws NumberFormatException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM29669a = m29669a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM29669a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a1 */
    public class C7700a1 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ List f25263a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$action;

            public a(String str) {
                this.val$action = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.f25226k.m30288d0(this.val$action);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7700a1(List list) {
            this.f25263a = list;
        }

        /* renamed from: a */
        public Void m29670a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (String str : this.f25263a) {
                if (C26119y.m106919e0(CommonHtmlEditorFragment.this.f26984e)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                CommonHtmlEditorFragment.this.f26984e.runOnUiThread(new a(str));
                SystemClock.sleep(50L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM29670a = m29670a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM29670a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$a2 */
    public class C7701a2 implements Observer<C32518b<TData<NoteInfo>>> {
        public C7701a2() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteInfo>> c32518b) {
            TData<NoteInfo> tData;
            EditorData editorData;
            if (c32518b.m132376g() && (tData = c32518b.f125855c) != null && tData.getResult() == 1 && tData.getData() != null && (editorData = tData.getData().getEditorData()) != null) {
                CommonHtmlEditorFragment.this.m29630qe(editorData);
                CommonHtmlEditorFragment.this.m29572de(editorData, null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$b */
    public class C7702b implements InterfaceC33092e {
        public C7702b() {
        }

        @Override // fj.InterfaceC33092e
        /* renamed from: a */
        public void mo29672a(Course course, ArrayList<Knowledge> arrayList) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<Knowledge> it = arrayList.iterator();
            while (it.hasNext()) {
                Knowledge next = it.next();
                if (next.layer != 1) {
                    arrayList2.add(CommonHtmlEditorFragment.this.m29486Hc(course, next));
                    CommonHtmlEditorFragment.this.m29555Yc(arrayList2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$b0 */
    public class C7703b0 implements Observer<C32518b<UserToken>> {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f25267a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC7757o2 f25268b;

        public C7703b0(ArrayList arrayList, InterfaceC7757o2 interfaceC7757o2) {
            this.f25267a = arrayList;
            this.f25268b = interfaceC7757o2;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<UserToken> c32518b) {
            if (!c32518b.m132375f()) {
                if (c32518b.m132376g()) {
                    UserToken userToken = c32518b.f125855c;
                    if (userToken != null) {
                        CommonHtmlEditorFragment.this.m29641tc(this.f25267a, userToken.get_token(), this.f25268b);
                        return;
                    } else {
                        CommonHtmlEditorFragment.this.m29641tc(this.f25267a, null, this.f25268b);
                        return;
                    }
                }
                if (c32518b.m132373d()) {
                    CommonHtmlEditorFragment.this.m29641tc(this.f25267a, null, this.f25268b);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$b1 */
    public class RunnableC7704b1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7704b1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(CommonHtmlEditorFragment.this.f26984e)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C6335d.m22919d().mo22909i("console", "-------onShowRecordHeader()------");
            C7988k0 c7988k0 = CommonHtmlEditorFragment.this.f25226k;
            if (c7988k0 != null) {
                c7988k0.m30272X1();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$b2 */
    public class DialogInterfaceOnClickListenerC7705b2 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC7705b2() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            CommonHtmlEditorFragment.this.m29541Ud();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$c */
    public class C7706c implements Observer<String> {

        /* renamed from: a */
        public final /* synthetic */ String f25271a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$c$a */
        public class a extends C2815a<ArrayList<String>> {
            public a() {
            }
        }

        public C7706c(String str) {
            this.f25271a = str;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String str) {
            int size;
            if (!C26117w.m106867s(str)) {
                ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(str, new a().m2969g());
                if (arrayList == null) {
                    size = 0;
                } else {
                    size = arrayList.size();
                }
                if (size < CommonHtmlEditorFragment.f25066A2) {
                    CommonHtmlEditorFragment.this.m29374ae(this.f25271a);
                } else {
                    C6518a.m23605j(CommonHtmlEditorFragment.this.f26984e, C7662R.string.choose_pic_max_count_tip).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$c0 */
    public class RunnableC7707c0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7707c0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
            C7988k0 c7988k0 = commonHtmlEditorFragment.f25226k;
            if (c7988k0 != null) {
                c7988k0.m30262U0(commonHtmlEditorFragment.f25221h1);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$c1 */
    public class C7708c1 implements InterfaceC33088a {
        public C7708c1() {
        }

        @Override // fj.InterfaceC33088a
        /* renamed from: a */
        public void mo29675a(Attachment attachment, int i11, int i12) {
            ArrayList<Integer> times;
            CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
            C7988k0 c7988k0 = commonHtmlEditorFragment.f25226k;
            if (c7988k0 == null) {
                return;
            }
            if (i11 == i12) {
                c7988k0.m30222H1(attachment.getCid(), 0L, i12 / 1000);
            } else {
                int i13 = i11 / 1000;
                if (i13 != commonHtmlEditorFragment.f25211a0 / 1000) {
                    CommonHtmlEditorFragment.this.f25226k.m30222H1(attachment.getCid(), i13, i12 / 1000);
                }
            }
            CommonHtmlEditorFragment.this.f25211a0 = i11;
            List<PlayVoiceAttachment> listMo63177k = C40307a.m163728v().mo63177k();
            if (listMo63177k == null || listMo63177k.isEmpty()) {
                times = null;
            } else {
                for (PlayVoiceAttachment playVoiceAttachment : listMo63177k) {
                    if (C26117w.m106852d(playVoiceAttachment.getAttachment().getCid(), attachment.getCid())) {
                        times = playVoiceAttachment.getTimes();
                        break;
                    }
                }
                times = null;
            }
            if (times == null || times.isEmpty()) {
                return;
            }
            for (int i14 = 0; i14 < times.size(); i14++) {
                if (times.get(i14).intValue() == i11 / 1000) {
                    CommonHtmlEditorFragment.this.f25226k.m30328q1(attachment.getCid(), i14);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$c2 */
    public class DialogInterfaceOnClickListenerC7709c2 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f25275a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f25276b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$c2$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$content;

            public a(String str) {
                this.val$content = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                DialogInterfaceOnClickListenerC7709c2 dialogInterfaceOnClickListenerC7709c2 = DialogInterfaceOnClickListenerC7709c2.this;
                CommonHtmlEditorFragment.this.f25226k.m30255S(this.val$content, dialogInterfaceOnClickListenerC7709c2.f25276b.getCid());
                CommonHtmlEditorFragment.this.m29541Ud();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public DialogInterfaceOnClickListenerC7709c2(String str, Attachment attachment) {
            this.f25275a = str;
            this.f25276b = attachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            String strM24873o = CommonHtmlEditorFragment.this.f25252x.m24873o();
            if (C26117w.m106852d(strM24873o, this.f25275a)) {
                CommonHtmlEditorFragment.this.m29541Ud();
            } else {
                Handler handler = CommonHtmlEditorFragment.this.f25174G1;
                if (handler != null) {
                    handler.post(new a(strM24873o));
                }
            }
            CommonHtmlEditorFragment.this.f25252x.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$d */
    public class RunnableC7710d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$d$a */
        public class a extends AbstractC37734d {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$d$a$a, reason: collision with other inner class name */
            public class RunnableC42065a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                final /* synthetic */ String val$result;

                public RunnableC42065a(String str) {
                    this.val$result = str;
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C26117w.m106867s(this.val$result)) {
                        C6518a.m23606k(CommonHtmlEditorFragment.this.f26984e, "录音插入失败,请重新试试").m23623s();
                        CommonHtmlEditorFragment.this.mo29627q0(true);
                        CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
                        commonHtmlEditorFragment.f25228l.f25494t = true;
                        commonHtmlEditorFragment.mo29579f1();
                        if (CommonHtmlEditorFragment.this.f25232n != null) {
                            CommonHtmlEditorFragment.this.f25232n.mo29703f0(true);
                        }
                    } else if (C37914j.m156009a(this.val$result) == null) {
                        C6518a.m23606k(CommonHtmlEditorFragment.this.f26984e, "录音插入失败,请重新试试").m23623s();
                        CommonHtmlEditorFragment commonHtmlEditorFragment2 = CommonHtmlEditorFragment.this;
                        commonHtmlEditorFragment2.f25228l.f25494t = true;
                        commonHtmlEditorFragment2.mo29627q0(true);
                        CommonHtmlEditorFragment.this.mo29579f1();
                        if (CommonHtmlEditorFragment.this.f25232n != null) {
                            CommonHtmlEditorFragment.this.f25232n.mo29703f0(true);
                        }
                    } else {
                        CommonHtmlEditorFragment.this.f25228l.f25494t = false;
                        C23913a.m97464F0();
                        CommonHtmlEditorFragment.this.mo29627q0(false);
                        if (CommonHtmlEditorFragment.this.f25232n != null) {
                            CommonHtmlEditorFragment.this.f25232n.mo29704g0(RunnableC7710d.this.val$uploadAttachment);
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a() {
            }

            @Override // md.AbstractC37734d
            /* renamed from: c */
            public void mo29676c(String str) {
                Handler handler = CommonHtmlEditorFragment.this.f25174G1;
                if (handler != null) {
                    handler.post(new RunnableC42065a(str));
                }
            }
        }

        public RunnableC7710d(Attachment attachment, UploadAttachment uploadAttachment) {
            this.val$attachment = attachment;
            this.val$uploadAttachment = uploadAttachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Attachment attachment = this.val$attachment;
            if (attachment == null) {
                C23913a.m97464F0();
                CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
                commonHtmlEditorFragment.f25228l.f25494t = false;
                commonHtmlEditorFragment.mo29627q0(false);
                if (CommonHtmlEditorFragment.this.f25232n != null) {
                    CommonHtmlEditorFragment.this.f25232n.mo29704g0(this.val$uploadAttachment);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            CommonHtmlEditorFragment.this.f25226k.m30318n0(attachment.getCid(), new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$d0 */
    public class RunnableC7711d0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7711d0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
            C7988k0 c7988k0 = commonHtmlEditorFragment.f25226k;
            if (c7988k0 != null) {
                c7988k0.m30265V0(commonHtmlEditorFragment.f25168D1);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$d1 */
    public class RunnableC7712d1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7712d1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26117w.m106852d(CommonHtmlEditorFragment.this.f25209Z, "voice")) {
                EditorOperationBottomFragment editorOperationBottomFragment = CommonHtmlEditorFragment.this.f25228l;
                if (editorOperationBottomFragment != null) {
                    editorOperationBottomFragment.m29790o9();
                }
                CommonHtmlEditorFragment.this.f25209Z = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$d2 */
    public class C7713d2 implements TextWatcher {

        /* renamed from: d */
        public static final int f25279d = 16;

        /* renamed from: a */
        public int f25280a;

        /* renamed from: b */
        public int f25281b;

        public C7713d2() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            this.f25280a = i11;
            this.f25281b = i13;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String strSubstring;
            String string = editable.toString();
            if (!C26117w.m106867s(editable.toString())) {
                CommonHtmlEditorFragment.this.f25252x.m24872n().setClickable(true);
                CommonHtmlEditorFragment.this.f25252x.m24872n().setTextColor(CommonHtmlEditorFragment.this.getResources().getColor(C25727R.color.normal_blue));
                if (string.length() > 16) {
                    int i11 = this.f25280a;
                    int i12 = this.f25281b;
                    if (i11 + i12 < 16) {
                        strSubstring = string.substring(i11 + i12);
                    } else {
                        strSubstring = "";
                    }
                    String strSubstring2 = string.substring(0, 16 - strSubstring.length());
                    CommonHtmlEditorFragment.this.f25252x.m24874p().setText(strSubstring2 + strSubstring);
                    CommonHtmlEditorFragment.this.f25252x.m24874p().setSelection(strSubstring2.length());
                    C6518a.m23606k(CommonHtmlEditorFragment.this.getContext(), "最多输入16个字").m23618n(17, 0, 0).m23623s();
                    return;
                }
                return;
            }
            CommonHtmlEditorFragment.this.f25252x.m24872n().setClickable(false);
            CommonHtmlEditorFragment.this.f25252x.m24872n().setTextColor(CommonHtmlEditorFragment.this.getResources().getColor(C25727R.color.normal_gray));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$e */
    public class RunnableC7714e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7714e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
            if (!commonHtmlEditorFragment.f25182K1) {
                commonHtmlEditorFragment.f25226k.m30257S1();
            }
            CommonHtmlEditorFragment.this.mo29550X0();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$e0 */
    public class RunnableC7715e0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$insertMethod;

        public RunnableC7715e0(String str) {
            this.val$insertMethod = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0 c7988k0 = CommonHtmlEditorFragment.this.f25226k;
            if (c7988k0 != null) {
                c7988k0.m30288d0(this.val$insertMethod);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$e1 */
    public class ViewOnTouchListenerC7716e1 implements View.OnTouchListener {
        public ViewOnTouchListenerC7716e1() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            CommonHtmlEditorFragment.this.f25217d1 = motionEvent.getRawX();
            CommonHtmlEditorFragment.this.f25218e1 = motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action == 0) {
                CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
                commonHtmlEditorFragment.f25219f1 = commonHtmlEditorFragment.f25217d1;
                CommonHtmlEditorFragment commonHtmlEditorFragment2 = CommonHtmlEditorFragment.this;
                commonHtmlEditorFragment2.f25220g1 = commonHtmlEditorFragment2.f25218e1;
                CommonHtmlEditorFragment.this.f25203W = false;
                CommonHtmlEditorFragment.this.m29513Od();
            } else if (action == 1) {
                C6335d.m22919d().mo22907e("EditorDragTouchHelper", "onTouch----event:" + motionEvent.getAction());
                if (CommonHtmlEditorFragment.this.f25218e1 - CommonHtmlEditorFragment.this.f25220g1 > 0.0f && CommonHtmlEditorFragment.this.f25218e1 - CommonHtmlEditorFragment.this.f25220g1 > Math.abs(CommonHtmlEditorFragment.this.f25217d1 - CommonHtmlEditorFragment.this.f25219f1) && !CommonHtmlEditorFragment.this.f25222i.canScrollVertically(-1)) {
                    return true;
                }
                if (Math.abs(CommonHtmlEditorFragment.this.f25217d1 - CommonHtmlEditorFragment.this.f25219f1) >= 5.0f || Math.abs(CommonHtmlEditorFragment.this.f25218e1 - CommonHtmlEditorFragment.this.f25220g1) >= 5.0f) {
                    CommonHtmlEditorFragment.this.f25253x1 = System.currentTimeMillis();
                } else if (CommonHtmlEditorFragment.this.f25198S) {
                    CommonHtmlEditorFragment.this.f25203W = false;
                    Handler handler = CommonHtmlEditorFragment.this.f25174G1;
                    if (handler != null) {
                        handler.removeMessages(65368);
                    }
                    CommonHtmlEditorFragment.this.mo29616o();
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$e2 */
    public class RunnableC7717e2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7717e2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CommonHtmlEditorFragment.this.f25252x != null && !C26119y.m106919e0(CommonHtmlEditorFragment.this.f26984e)) {
                CommonHtmlEditorFragment.this.f25252x.m24874p().requestFocus();
                if (!CommonHtmlEditorFragment.this.m31661k9()) {
                    C8162a.m31305e(CommonHtmlEditorFragment.this.f25252x.m24874p());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$f */
    public class C7718f extends AbstractC37734d {
        @Override // md.AbstractC37734d
        /* renamed from: b */
        public boolean mo29677b() {
            return true;
        }

        @Override // md.AbstractC37734d
        /* renamed from: d */
        public void mo29678d(String... strArr) {
            if (strArr == null || (C26117w.m106867s(strArr[0]) && C26117w.m106867s(strArr[1]))) {
                CommonHtmlEditorFragment.this.f25232n.mo29703f0(false);
            } else {
                CommonHtmlEditorFragment.this.f25232n.mo29703f0(true);
            }
        }

        public C7718f() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$f0 */
    public class C7719f0 extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$f0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26117w.m106867s(CommonHtmlEditorFragment.this.f25245t1)) {
                    CommonHtmlEditorFragment.this.f25245t1 = "classBefore";
                }
                CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
                commonHtmlEditorFragment.mo29475F6(commonHtmlEditorFragment.f25245t1);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7719f0() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            C6335d.m22919d().mo22935D("------sendPanelStatus-------onGetJsResult===" + str);
            if (!C26117w.m106867s(str)) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    if (jSONArray.length() > 0) {
                        CommonHtmlEditorFragment.this.f25243s1 = new int[jSONArray.length()][];
                        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                            JSONArray jSONArray2 = jSONArray.getJSONArray(i11);
                            if (jSONArray2 != null && jSONArray2.length() > 0) {
                                CommonHtmlEditorFragment.this.f25243s1[i11] = new int[jSONArray2.length()];
                                for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                                    CommonHtmlEditorFragment.this.f25243s1[i11][i12] = jSONArray2.optInt(i12);
                                }
                            }
                        }
                        Handler handler = CommonHtmlEditorFragment.this.f25174G1;
                        if (handler != null) {
                            handler.post(new a());
                        }
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$f1 */
    public class C7720f1 extends C34979o {
        public C7720f1() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (CommonHtmlEditorFragment.this.f25230m != null) {
                CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
                commonHtmlEditorFragment.m29577ee(commonHtmlEditorFragment.f25230m, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$f2 */
    public class RunnableC7721f2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$f2$a */
        public class a extends AbstractC37734d {
            public a() {
            }

            @Override // md.AbstractC37734d
            /* renamed from: c */
            public void mo29676c(String str) throws Throwable {
                C7684a.m29093o(CommonHtmlEditorFragment.this.getContext()).m29097k(null, str);
            }
        }

        public RunnableC7721f2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment.this.f25226k.m30327q0(new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$g */
    public class AsyncTaskC7722g extends AsyncTask<Void, Void, Void> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Void doInBackground(Void[] voidArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidDoInBackground2 = doInBackground2(voidArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidDoInBackground2;
        }

        public AsyncTaskC7722g() {
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Void doInBackground2(Void[] voidArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = 0;
            while (true) {
                if (i11 >= 20) {
                    SystemClock.sleep(100L);
                    publishProgress(new Void[0]);
                    break;
                }
                SystemClock.sleep(100L);
                if (!CommonHtmlEditorFragment.this.m31661k9()) {
                    SystemClock.sleep(200L);
                    publishProgress(new Void[0]);
                    break;
                }
                i11++;
            }
            SystemClock.sleep(50L);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Void r32) {
            C6335d.m22919d().mo22909i("console", "-------onPanelShow------");
            CommonHtmlEditorFragment.this.f25226k.m30272X1();
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(Void[] voidArr) {
            CommonHtmlEditorFragment.this.m29464Be();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$g0 */
    public class C7723g0 extends C34979o {

        /* renamed from: d */
        public final /* synthetic */ EditorData f25288d;

        public C7723g0(EditorData editorData) {
            this.f25288d = editorData;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (CommonHtmlEditorFragment.this.f25232n != null) {
                CommonHtmlEditorFragment.this.f25232n.mo29702e0();
            }
            CommonHtmlEditorFragment.this.mo29661yd();
            EditorData editorData = this.f25288d;
            if (editorData != null) {
                CommonHtmlEditorFragment.this.m29647uc(editorData);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$g1 */
    public class C7724g1 implements Observer<UriFile> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$g1$a */
        public class a implements InterfaceC40499d<UploadAttachment> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(UploadAttachment uploadAttachment) {
                CommonHtmlEditorFragment.this.m29529Sc(uploadAttachment);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable th2) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$g1$b */
        public class b implements InterfaceC40498c<UploadAttachment> {

            /* renamed from: a */
            public final /* synthetic */ UriFile f25292a;

            public b(UriFile uriFile) {
                this.f25292a = uriFile;
            }

            /* renamed from: a */
            public UploadAttachment m29681a() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                UploadAttachment uploadAttachmentM159848c = C39277c.m159848c(CommonHtmlEditorFragment.this.getContext(), this.f25292a, CommonHtmlEditorFragment.this.f25230m.getId(), C10883e.f36841Y);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return uploadAttachmentM159848c;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ UploadAttachment doInBackground() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                UploadAttachment uploadAttachmentM29681a = m29681a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return uploadAttachmentM29681a;
            }
        }

        public C7724g1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            C40496a.m164886b().mo31222a(new b(uriFile)).mo31204a(CommonHtmlEditorFragment.this, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$g2 */
    public class RunnableC7725g2 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$g2$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                CommonHtmlEditorFragment.this.m29648ud(C23913a.m97488e0());
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public RunnableC7725g2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(CommonHtmlEditorFragment.this.f26984e)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            CommonHtmlEditorFragment.this.m29530Sd();
            CommonHtmlEditorFragment.this.f25213b0 = new MarkRecordView(CommonHtmlEditorFragment.this.f26984e);
            CommonHtmlEditorFragment.this.f25213b0.setOnClickListener(new a());
            if (CommonHtmlEditorFragment.this.f25165C0 == null) {
                CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
                commonHtmlEditorFragment.f25165C0 = (WindowManager) commonHtmlEditorFragment.f26984e.getSystemService("window");
            }
            CommonHtmlEditorFragment.this.f25192P0 = new WindowManager.LayoutParams();
            CommonHtmlEditorFragment.this.f25192P0.type = 1000;
            CommonHtmlEditorFragment.this.f25192P0.format = 1;
            CommonHtmlEditorFragment.this.f25192P0.flags = 40;
            CommonHtmlEditorFragment.this.f25192P0.gravity = 51;
            if (CommonHtmlEditorFragment.this.f25210Z0 < 0 && CommonHtmlEditorFragment.this.f25212a1 < 0) {
                CommonHtmlEditorFragment.this.f25210Z0 = (int) (C6515e.m23596a(r0.f26984e).getWidth() - C6514d.m23592a(CommonHtmlEditorFragment.this.f26984e, 60.0f));
                if (CommonHtmlEditorFragment.this.m31661k9()) {
                    CommonHtmlEditorFragment.this.f25212a1 = (int) (((r0.f25206X0.getHeight() + C6515e.m23599d(CommonHtmlEditorFragment.this.f26984e)) - C6514d.m23592a(CommonHtmlEditorFragment.this.f26984e, 45.0f)) - C6514d.m23592a(CommonHtmlEditorFragment.this.f26984e, 40.0f));
                } else {
                    CommonHtmlEditorFragment.this.f25212a1 = (int) ((((r0.f25206X0.getHeight() + C6515e.m23599d(CommonHtmlEditorFragment.this.f26984e)) - C6514d.m23592a(CommonHtmlEditorFragment.this.f26984e, 45.0f)) - CommonHtmlEditorFragment.this.f26987h) - C6514d.m23592a(CommonHtmlEditorFragment.this.f26984e, 40.0f));
                }
            }
            CommonHtmlEditorFragment.this.f25192P0.x = CommonHtmlEditorFragment.this.f25210Z0;
            CommonHtmlEditorFragment.this.f25192P0.y = CommonHtmlEditorFragment.this.f25212a1;
            CommonHtmlEditorFragment.this.f25192P0.width = (int) C6514d.m23592a(CommonHtmlEditorFragment.this.f26984e, 50.0f);
            CommonHtmlEditorFragment.this.f25192P0.height = (int) C6514d.m23592a(CommonHtmlEditorFragment.this.f26984e, 50.0f);
            CommonHtmlEditorFragment.this.f25213b0.setWindowManagerParams(CommonHtmlEditorFragment.this.f25192P0);
            CommonHtmlEditorFragment.this.f25165C0.addView(CommonHtmlEditorFragment.this.f25213b0, CommonHtmlEditorFragment.this.f25192P0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$h */
    public class C7726h extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ int f25295b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$result;

            public a(String str) {
                this.val$result = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C7726h c7726h = C7726h.this;
                CommonHtmlEditorFragment.this.m29453zc(c7726h.f25295b, !C26117w.m106867s(this.val$result));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7726h(int i11) {
            this.f25295b = i11;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            Handler handler = CommonHtmlEditorFragment.this.f25174G1;
            if (handler != null) {
                handler.post(new a(str));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$h0 */
    public class C7727h0 implements ValueCallback<String> {

        /* renamed from: a */
        public final /* synthetic */ boolean f25297a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$h0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C7727h0 c7727h0 = C7727h0.this;
                CommonHtmlEditorFragment.this.m29615ne(c7727h0.f25297a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7727h0(boolean z11) {
            this.f25297a = z11;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            Handler handler = CommonHtmlEditorFragment.this.f25174G1;
            if (handler != null) {
                handler.postDelayed(new a(), 100L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$h1 */
    public class C7728h1 implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f25299a;

        public C7728h1(MutableLiveData mutableLiveData) {
            this.f25299a = mutableLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            this.f25299a.postValue(uriFile);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$h2 */
    public class ViewOnClickListenerC7729h2 implements View.OnClickListener {
        public ViewOnClickListenerC7729h2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (CommonHtmlEditorFragment.this.f25163B1 != null) {
                CommonHtmlEditorFragment.this.f25163B1.mo29712F0();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$i */
    public class C7730i implements InterfaceC33094g {
        public C7730i() {
        }

        @Override // fj.InterfaceC33094g
        /* renamed from: a */
        public void mo29668a(List<Resource> list) {
            if ((list == null ? 0 : list.size()) > 10) {
                C6518a.m23606k(CommonHtmlEditorFragment.this.getContext(), "选择数量最多为10").m23623s();
            } else {
                CommonHtmlEditorFragment.this.m29596jd(list, null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$i0 */
    public class RunnableC7731i0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7731i0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26117w.m106867s(CommonHtmlEditorFragment.this.f25199T)) {
                CommonHtmlEditorFragment.this.f25226k.m30303i0("");
            } else {
                CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
                commonHtmlEditorFragment.f25226k.m30303i0(commonHtmlEditorFragment.f25199T);
            }
            C8162a.m31305e(CommonHtmlEditorFragment.this.f25222i);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$i1 */
    public class DialogInterfaceOnClickListenerC7732i1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC7732i1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$i2 */
    public class C7733i2 implements InterfaceC8101b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$i2$a */
        public class a extends C2815a<ArrayList<Attachment>> {
            public a() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$i2$b */
        public class b extends C2815a<ArrayList<Resource>> {
            public b() {
            }
        }

        public C7733i2() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int i11, Bundle bundle) {
            ArrayList parcelableArrayList;
            List list;
            if (bundle != null) {
                if (i11 != 14720) {
                    if (i11 != 65369 || (parcelableArrayList = bundle.getParcelableArrayList("list")) == null) {
                        return;
                    }
                    Iterator it = parcelableArrayList.iterator();
                    while (it.hasNext()) {
                        CommonHtmlEditorFragment.this.f25226k.m30230K0((Attachment) it.next(), false);
                    }
                    return;
                }
                String string = bundle.getString("value");
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    String strOptString = jSONObject.optString("typeflag");
                    String strOptString2 = jSONObject.optString(C39569b.a.f143600m);
                    if (C26117w.m106852d(strOptString, C23252g.f85766s)) {
                        ArrayList arrayList = (ArrayList) C0133a.m638c(strOptString2, new a().m2969g());
                        if (arrayList != null) {
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                CommonHtmlEditorFragment.this.f25226k.m30230K0((Attachment) it2.next(), false);
                            }
                            return;
                        }
                        return;
                    }
                    if (C26117w.m106852d(strOptString, C23252g.f85767t)) {
                        String strOptString3 = new JSONObject(strOptString2).optString("classId");
                        if (C26117w.m106867s(strOptString3)) {
                            return;
                        }
                        CommonHtmlEditorFragment.this.f25175H = strOptString3;
                        CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
                        commonHtmlEditorFragment.f25226k.m30287c2(commonHtmlEditorFragment.f25175H);
                        return;
                    }
                    if (C26117w.m106852d(strOptString, C23252g.f85759l)) {
                        CommonHtmlEditorFragment.this.m29565bd(C40307a.m163711e().mo63255d(string, AccountManager.m97946E().m97969F()), null);
                        return;
                    }
                    if (C26117w.m106852d(strOptString, C23252g.f85764q)) {
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            new JSONArray(jSONObject.getString(C39569b.a.f143600m));
                            if (!C26117w.m106867s(strOptString2) && (list = (List) C0133a.m638c(strOptString2, new b().m2969g())) != null && !list.isEmpty()) {
                                Iterator it3 = list.iterator();
                                while (it3.hasNext()) {
                                    Attachment attachmentMo63268q = C40307a.m163711e().mo63268q((Resource) it3.next(), AccountManager.m97946E().m97969F());
                                    if (attachmentMo63268q != null) {
                                        arrayList2.add(attachmentMo63268q);
                                    }
                                }
                            }
                            CommonHtmlEditorFragment.this.m29555Yc(arrayList2);
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$j */
    public class C7734j implements InterfaceC33093f {
        public C7734j() {
        }

        @Override // fj.InterfaceC33093f
        /* renamed from: a */
        public void mo29684a(List<Group> list) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            list.clear();
            EditorOperationBottomFragment editorOperationBottomFragment = CommonHtmlEditorFragment.this.f25228l;
            if (editorOperationBottomFragment != null) {
                editorOperationBottomFragment.m29797t9();
            }
            CommonHtmlEditorFragment.this.m29568cd(arrayList);
        }

        @Override // fj.InterfaceC33093f
        /* renamed from: b */
        public void mo29685b(List<Group> list, List<Topic> list2, List<TopicFolder> list3, List<Group> list4) {
            C7677a c7677aM29013g;
            C7678b c7678bM29038g = C7678b.m29038g();
            if (c7678bM29038g != null && c7678bM29038g.m29048m() > 0) {
                EditorOperationBottomFragment editorOperationBottomFragment = CommonHtmlEditorFragment.this.f25228l;
                if (editorOperationBottomFragment != null) {
                    editorOperationBottomFragment.m29797t9();
                }
                for (int i11 = 0; i11 < c7678bM29038g.m29048m(); i11++) {
                    Parcelable parcelable = (Parcelable) c7678bM29038g.m29042f(i11);
                    if (parcelable instanceof Group) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((Group) parcelable);
                        list.clear();
                        CommonHtmlEditorFragment.this.m29568cd(arrayList);
                    }
                    if ((parcelable instanceof TopicFolder) && (c7677aM29013g = C7677a.m29013g()) != null && c7677aM29013g.m29023m() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i12 = 0; i12 < c7677aM29013g.m29023m(); i12++) {
                            arrayList2.add((Group) c7677aM29013g.m29017f(i12));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((TopicFolder) parcelable);
                        list3.clear();
                        CommonHtmlEditorFragment.this.m29400kd(arrayList3, arrayList2);
                    }
                    if (parcelable instanceof Topic) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add((Topic) parcelable);
                        list2.clear();
                        CommonHtmlEditorFragment.this.m29403ld(arrayList4);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$j0 */
    public class RunnableC7735j0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7735j0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment.this.f25226k.m30272X1();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$j1 */
    public class DialogInterfaceOnClickListenerC7736j1 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UploadAttachment f25308a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$j1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C40307a.m163711e().mo63263l(DialogInterfaceOnClickListenerC7736j1.this.f25308a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public DialogInterfaceOnClickListenerC7736j1(UploadAttachment uploadAttachment) {
            this.f25308a = uploadAttachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            CommonHtmlEditorFragment.this.m29547Wc(this.f25308a.getAttachment());
            Handler handler = CommonHtmlEditorFragment.this.f25174G1;
            if (handler != null) {
                handler.postDelayed(new a(), 500L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$j2 */
    public class C7737j2 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EditorData f25310a;

        public C7737j2(EditorData editorData) {
            this.f25310a = editorData;
        }

        /* renamed from: a */
        public Void m29686a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f25310a != null) {
                String strM29096j = C7684a.m29093o(CommonHtmlEditorFragment.this.getContext()).m29096j(this.f25310a);
                if (!C26117w.m106867s(strM29096j)) {
                    this.f25310a.setContent(strM29096j);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM29686a = m29686a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM29686a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$k */
    public class HandlerC7738k extends HandlerC33023b {
        public HandlerC7738k(LifecycleOwner lifecycleOwner) {
            super(lifecycleOwner);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 65368) {
                return;
            }
            CommonHtmlEditorFragment.this.f25203W = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$k0 */
    public class RunnableC7739k0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7739k0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment.this.m29495Kc();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$k1 */
    public class RunnableC7740k1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        public RunnableC7740k1(UploadAttachment uploadAttachment) {
            this.val$uploadAttachment = uploadAttachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C40307a.m163711e().mo63263l(this.val$uploadAttachment);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$k2 */
    public class C7741k2 extends C34976l {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$k2$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ JsResult f25313a;

            public a(JsResult jsResult) {
                this.f25313a = jsResult;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                this.f25313a.confirm();
                dialogInterface.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$k2$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ JsResult f25315a;

            public b(JsResult jsResult) {
                this.f25315a = jsResult;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                this.f25315a.cancel();
                dialogInterface.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$k2$c */
        public class c implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ JsResult f25317a;

            public c(JsResult jsResult) {
                this.f25317a = jsResult;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                this.f25317a.confirm();
                dialogInterface.dismiss();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
        @Override // p664iw.C34976l, android.webkit.WebChromeClient
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            String string;
            String string2 = null;
            try {
                JSONObject jSONObject = new JSONObject(str2);
                str2 = jSONObject.optString("message");
                string = jSONObject.optString("btnOk");
                try {
                    string2 = jSONObject.optString("btnCancel");
                } catch (JSONException e11) {
                    e = e11;
                    e.printStackTrace();
                    if (C26117w.m106865q(string)) {
                    }
                    if (C26117w.m106865q(string2)) {
                    }
                    CustomerDialog customerDialog = new CustomerDialog(CommonHtmlEditorFragment.this.getContext());
                    customerDialog.m24858C(str2).m24869N(string, new c(jsResult)).m24864I(string2, new b(jsResult)).show();
                    customerDialog.setCanceledOnTouchOutside(false);
                    return true;
                }
            } catch (JSONException e12) {
                e = e12;
                string = null;
            }
            if (C26117w.m106865q(string)) {
                string = CommonHtmlEditorFragment.this.getString(C25727R.string.ok_button);
            }
            if (C26117w.m106865q(string2)) {
                string2 = CommonHtmlEditorFragment.this.getString(C25727R.string.cancel);
            }
            CustomerDialog customerDialog2 = new CustomerDialog(CommonHtmlEditorFragment.this.getContext());
            customerDialog2.m24858C(str2).m24869N(string, new c(jsResult)).m24864I(string2, new b(jsResult)).show();
            customerDialog2.setCanceledOnTouchOutside(false);
            return true;
        }

        public C7741k2(Activity activity) {
            super(activity);
        }

        @Override // p664iw.C34976l, android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            CustomerDialog customerDialog = new CustomerDialog(CommonHtmlEditorFragment.this.getContext());
            customerDialog.m24858C(str2).m24867L(C25727R.string.ok_button, new a(jsResult)).show();
            customerDialog.setCanceledOnTouchOutside(false);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$l */
    public class C7742l implements Observer<List<Object>> {
        public C7742l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> list) {
            if (list != null) {
                CommonHtmlEditorFragment.this.m29614nd(list);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$l0 */
    public class RunnableC7743l0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7743l0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment.this.m29492Jb();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$l1 */
    public class C7744l1 implements RecognizerListener {
        public C7744l1() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onError(SpeechError speechError) {
            if (!CommonHtmlEditorFragment.this.f25198S) {
                CommonHtmlEditorFragment.this.m29517Pd(speechError);
                return;
            }
            if (speechError.getErrorCode() == 11201) {
                CommonHtmlEditorFragment.this.m29517Pd(speechError);
                C6518a.m23606k(CommonHtmlEditorFragment.this.f26984e, "使用次数已达上限，暂时无法识别").m23623s();
            } else {
                C8186j.m31385a().m31388d();
                CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
                commonHtmlEditorFragment.m29657xe(commonHtmlEditorFragment.f25196R);
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onResult(RecognizerResult recognizerResult, boolean z11) {
            if (recognizerResult == null) {
                return;
            }
            C7988k0 c7988k0 = CommonHtmlEditorFragment.this.f25226k;
            if (c7988k0 != null) {
                c7988k0.m30244O0(recognizerResult.getResultString());
                CommonHtmlEditorFragment.this.f25226k.m30205B2();
            }
            if (z11) {
                if (!CommonHtmlEditorFragment.this.f25198S) {
                    CommonHtmlEditorFragment.this.m29520Qd();
                    return;
                }
                C8186j.m31385a().m31388d();
                CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
                commonHtmlEditorFragment.m29657xe(commonHtmlEditorFragment.f25196R);
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onBeginOfSpeech() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEndOfSpeech() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onVolumeChanged(int i11, byte[] bArr) {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onEvent(int i11, int i12, int i13, Bundle bundle) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$l2 */
    public interface InterfaceC7745l2 {
        /* renamed from: a */
        void mo29688a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$m */
    public class C7746m implements InterfaceC7757o2 {
        public C7746m() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7757o2
        /* renamed from: a */
        public void mo29689a() {
            if (CommonHtmlEditorFragment.this.f25233n1 == null || CommonHtmlEditorFragment.this.f25233n1.isEmpty()) {
                return;
            }
            CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
            commonHtmlEditorFragment.m29608md(commonHtmlEditorFragment.f25233n1.remove(0), CommonHtmlEditorFragment.this.f25188N1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$m0 */
    public class RunnableC7747m0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ UploadAttachment val$uploadAttachment;

        public RunnableC7747m0(UploadAttachment uploadAttachment) {
            this.val$uploadAttachment = uploadAttachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C40307a.m163711e().mo63271t(this.val$uploadAttachment);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$m1 */
    public class C7748m1 implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f25322a;

        /* renamed from: b */
        public final /* synthetic */ String f25323b;

        public C7748m1(NoteImage noteImage, String str) {
            this.f25322a = noteImage;
            this.f25323b = str;
        }

        /* renamed from: a */
        public String m29690a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteImage noteImageM163666m = C40302u.m163653k(CommonHtmlEditorFragment.this.f26984e).m163666m(this.f25322a.getCode());
            if (noteImageM163666m == null) {
                noteImageM163666m = this.f25322a;
            }
            noteImageM163666m.setImgUrl(this.f25323b);
            C40302u.m163653k(CommonHtmlEditorFragment.this.f26984e).m163676y(noteImageM163666m);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return "";
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM29690a = m29690a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM29690a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$m2 */
    public interface InterfaceC7749m2 {
        /* renamed from: K */
        void mo29691K();

        /* renamed from: O */
        void mo29692O(int i11, String str, String str2);

        /* renamed from: T */
        void mo29693T(String str);

        /* renamed from: V */
        void mo29694V();

        /* renamed from: X */
        void mo29695X(boolean z11);

        /* renamed from: Y */
        void mo29696Y(EditorData editorData, boolean z11, int i11);

        /* renamed from: Z */
        void mo29697Z();

        /* renamed from: a0 */
        void mo29698a0(boolean z11, int i11);

        /* renamed from: b0 */
        void mo29699b0();

        /* renamed from: c0 */
        boolean mo29700c0();

        /* renamed from: d0 */
        void mo29701d0();

        /* renamed from: e0 */
        void mo29702e0();

        /* renamed from: f0 */
        void mo29703f0(boolean z11);

        /* renamed from: g0 */
        void mo29704g0(UploadAttachment uploadAttachment);

        /* renamed from: q */
        void mo29705q();

        /* renamed from: z */
        void mo29706z(Attachment attachment);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$n */
    public class C7750n extends C2815a<ArrayList<Attachment>> {
        public C7750n() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$n0 */
    public class RunnableC7751n0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7751n0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment.this.m29494Kb();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$n1 */
    public class C7752n1 implements InterfaceC33091d {
        public C7752n1() {
        }

        @Override // fj.InterfaceC33091d
        public void onChanged() {
            CommonHtmlEditorFragment.this.m29312De();
        }

        @Override // fj.InterfaceC33091d
        /* renamed from: a */
        public void mo29707a(int i11, int i12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$n2 */
    public interface InterfaceC7753n2 {
        /* renamed from: a */
        void mo29708a(boolean z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$o */
    public class C7754o implements Observer<List<AlbumItem>> {

        /* renamed from: a */
        public final /* synthetic */ String f25327a;

        public C7754o(String str) {
            this.f25327a = str;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AlbumItem> list) {
            CommonHtmlEditorFragment.this.mo29598k();
            CommonHtmlEditorFragment.this.m29548Wd(list, this.f25327a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$o0 */
    public class C7755o0 implements Observer<String> {

        /* renamed from: a */
        public final /* synthetic */ List f25329a;

        /* renamed from: b */
        public final /* synthetic */ String f25330b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$o0$a */
        public class a extends C2815a<ArrayList<String>> {
            public a() {
            }
        }

        public C7755o0(List list, String str) {
            this.f25329a = list;
            this.f25330b = str;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String str) {
            int size;
            if (!C26117w.m106867s(str)) {
                ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(str, new a().m2969g());
                if (arrayList == null) {
                    size = 0;
                } else {
                    size = arrayList.size();
                }
                if (this.f25329a.size() + size > CommonHtmlEditorFragment.f25066A2) {
                    C6518a.m23605j(CommonHtmlEditorFragment.this.f26984e, C7662R.string.choose_pic_max_count_tip).m23623s();
                    int i11 = CommonHtmlEditorFragment.f25066A2 - size;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i12 = 0; i12 < i11; i12++) {
                        arrayList2.add((AlbumItem) this.f25329a.get(i12));
                    }
                    if (!C26117w.m106867s(this.f25330b)) {
                        CommonHtmlEditorFragment.this.m29515Pb(arrayList2, false, this.f25330b);
                        return;
                    } else {
                        CommonHtmlEditorFragment.this.m29511Ob(arrayList2, false);
                        return;
                    }
                }
                if (!C26117w.m106867s(this.f25330b)) {
                    CommonHtmlEditorFragment.this.m29515Pb(this.f25329a, false, this.f25330b);
                } else {
                    CommonHtmlEditorFragment.this.m29511Ob(this.f25329a, false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$o1 */
    public class RunnableC7756o1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7756o1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment.this.m29494Kb();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$o2 */
    public interface InterfaceC7757o2 {
        /* renamed from: a */
        void mo29689a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$p */
    public class C7758p implements Observer<List<AlbumItem>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$p$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                dialogInterface.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$p$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ List f25335a;

            public b(List list) {
                this.f25335a = list;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                CommonHtmlEditorFragment.this.m29548Wd(this.f25335a, null);
            }
        }

        public C7758p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AlbumItem> list) {
            if (C33960f.m137142r(CommonHtmlEditorFragment.this.getContext()) || !C33960f.m137136l(CommonHtmlEditorFragment.this.getContext())) {
                CommonHtmlEditorFragment.this.m29548Wd(list, null);
                return;
            }
            long jM29524Rb = CommonHtmlEditorFragment.this.m29524Rb(list, 540);
            if (jM29524Rb <= C28841g.f108548g) {
                CommonHtmlEditorFragment.this.m29548Wd(list, null);
                return;
            }
            String str = "正在使用非WiFi环境，将消耗" + CommonHtmlEditorFragment.this.m29465Cc(jM29524Rb) + "流量，是否继续";
            DialogC12073b dialogC12073b = new DialogC12073b(CommonHtmlEditorFragment.this.getContext());
            dialogC12073b.setCanceledOnTouchOutside(false);
            dialogC12073b.m46576p(str).m46566A(CommonHtmlEditorFragment.this.getString(C8279R.string.lib_attachment_continuation), new b(list)).m46582v(CommonHtmlEditorFragment.this.getString(R.string.cancel), new a()).show();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$p0 */
    public class C7759p0 extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$p0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment2;

            public a(Attachment attachment) {
                this.val$attachment2 = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.m29485Hb(this.val$attachment2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$p0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$uploadAttachment;

            public b(UploadAttachment uploadAttachment) {
                this.val$uploadAttachment = uploadAttachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C40307a.m163711e().mo63271t(this.val$uploadAttachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7759p0() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            Attachment attachment;
            try {
                ArrayList<Attachment> arrayListM156011c = C37914j.m156011c("[" + str + "]");
                if (arrayListM156011c != null && !arrayListM156011c.isEmpty()) {
                    for (int size = CommonHtmlEditorFragment.this.f25256z.size(); size > 0; size--) {
                        Attachment attachment2 = (Attachment) CommonHtmlEditorFragment.this.f25256z.get(size - 1);
                        if (attachment2 != null) {
                            Iterator<Attachment> it = arrayListM156011c.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (attachment2.compareTo(it.next())) {
                                        CommonHtmlEditorFragment.this.f25256z.remove(attachment2);
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                    for (Attachment attachment3 : arrayListM156011c) {
                        if (attachment3 != null) {
                            if (attachment3.getAttachmentType() == 29 && attachment3.getAtt_video() != null && C26117w.m106867s(attachment3.getAtt_video().getObjectId2()) && C26117w.m106867s(attachment3.getAtt_video().getObjectId2())) {
                                Handler handler = CommonHtmlEditorFragment.this.f25174G1;
                                if (handler != null) {
                                    handler.post(new a(attachment3));
                                }
                            } else if (attachment3.getAttachmentType() == 26 && attachment3.getAtt_voice() != null && C26117w.m106867s(attachment3.getAtt_voice().getObjectId2()) && C26117w.m106867s(attachment3.getAtt_voice().getObjectId2())) {
                                UploadAttachment uploadAttachmentM29423rc = CommonHtmlEditorFragment.this.m29423rc(attachment3);
                                Handler handler2 = CommonHtmlEditorFragment.this.f25174G1;
                                if (handler2 != null) {
                                    handler2.post(new b(uploadAttachmentM29423rc));
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
            if (CommonHtmlEditorFragment.this.f25256z == null || CommonHtmlEditorFragment.this.f25256z.isEmpty()) {
                return;
            }
            if (CommonHtmlEditorFragment.this.f25256z.size() == 1 && (attachment = (Attachment) CommonHtmlEditorFragment.this.f25256z.get(0)) != null && attachment.getAtt_course_video() != null) {
                C7988k0 c7988k0 = CommonHtmlEditorFragment.this.f25226k;
                if (c7988k0 != null) {
                    c7988k0.m30240N0(attachment, -1.0d);
                }
                CommonHtmlEditorFragment.this.f25256z.clear();
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = CommonHtmlEditorFragment.this.f25256z.iterator();
            while (it2.hasNext()) {
                Attachment attachment4 = (Attachment) it2.next();
                if (attachment4 != null) {
                    attachment4.getCid();
                    arrayList.add(attachment4.getCid());
                    if (attachment4.getAttachmentType() == 29 && attachment4.getAtt_video() != null && C26117w.m106867s(attachment4.getAtt_video().getObjectId()) && C26117w.m106867s(attachment4.getAtt_video().getObjectId2())) {
                        CommonHtmlEditorFragment.this.m29485Hb(attachment4);
                    }
                }
            }
            String strM107913D = new C26861d().m107980f().m107979e().m107913D(CommonHtmlEditorFragment.this.f25256z);
            String strM107913D2 = new C26861d().m107980f().m107979e().m107913D(arrayList);
            C7988k0 c7988k02 = CommonHtmlEditorFragment.this.f25226k;
            if (c7988k02 != null) {
                c7988k02.m30227J0(strM107913D2, strM107913D);
            }
            CommonHtmlEditorFragment.this.f25248v.m29275j(CommonHtmlEditorFragment.this.f25256z);
            CommonHtmlEditorFragment.this.f25256z.clear();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$p1 */
    public class RunnableC7760p1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$status;

        public RunnableC7760p1(boolean z11) {
            this.val$status = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment.this.f25228l.m29773Q9(this.val$status);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$p2 */
    public interface InterfaceC7761p2 {
        /* renamed from: F0 */
        void mo29712F0();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$q */
    public class C7762q extends C2815a<ArrayList<String>> {
        public C7762q() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$q0 */
    public class C7763q0 extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$q0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment2;

            public a(Attachment attachment) {
                this.val$attachment2 = attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.m29485Hb(this.val$attachment2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$q0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$uploadAttachment;

            public b(UploadAttachment uploadAttachment) {
                this.val$uploadAttachment = uploadAttachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C40307a.m163711e().mo63271t(this.val$uploadAttachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7763q0() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            try {
                ArrayList<Attachment> arrayListM156011c = C37914j.m156011c("[" + str + "]");
                if (arrayListM156011c == null || arrayListM156011c.isEmpty()) {
                    return;
                }
                for (Attachment attachment : arrayListM156011c) {
                    if (attachment != null) {
                        if (attachment.getAttachmentType() == 29 && attachment.getAtt_video() != null && C26117w.m106867s(attachment.getAtt_video().getObjectId2()) && C26117w.m106867s(attachment.getAtt_video().getObjectId2())) {
                            CommonHtmlEditorFragment.this.f25174G1.post(new a(attachment));
                        } else if (attachment.getAttachmentType() == 26 && attachment.getAtt_voice() != null && C26117w.m106867s(attachment.getAtt_voice().getObjectId2()) && C26117w.m106867s(attachment.getAtt_voice().getObjectId2())) {
                            CommonHtmlEditorFragment.this.f25174G1.post(new b(CommonHtmlEditorFragment.this.m29423rc(attachment)));
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$q1 */
    public class RunnableC7764q1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;

        public RunnableC7764q1(Attachment attachment) {
            this.val$attachment = attachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$attachment.getAttachmentType() == 29) {
                C40307a.m163711e().mo63269r(this.val$attachment, CommonHtmlEditorFragment.this.f25230m.getId(), C10883e.f36841Y);
            } else if (this.val$attachment.getAttachmentType() == 26) {
                C40307a.m163711e().mo63270s(this.val$attachment, CommonHtmlEditorFragment.this.f25230m.getId(), C10883e.f36841Y);
            }
            CommonHtmlEditorFragment.this.m29541Ud();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$q2 */
    public interface InterfaceC7765q2 {
        /* renamed from: g */
        void mo29713g(boolean z11);

        /* renamed from: h */
        boolean mo29714h();

        /* renamed from: i */
        boolean mo29715i();

        /* renamed from: j */
        boolean mo29716j();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$r */
    public class C7766r implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f25340a;

        public C7766r(NoteImage noteImage) {
            this.f25340a = noteImage;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C40302u.m163653k(CommonHtmlEditorFragment.this.getContext()).m163676y(this.f25340a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$r0 */
    public class C7767r0 implements EditorOperationBottomFragment.InterfaceC7830n {
        public C7767r0() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7830n
        /* renamed from: a */
        public void mo29717a() {
            InterfaceC7745l2 interfaceC7745l2 = CommonHtmlEditorFragment.this.f25176H1;
            if (interfaceC7745l2 != null) {
                interfaceC7745l2.mo29688a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$r1 */
    public class RunnableC7768r1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$cid;
        final /* synthetic */ String val$cover;
        final /* synthetic */ int val$finalTime;
        final /* synthetic */ int val$page;

        public RunnableC7768r1(String str, int i11, String str2, int i12) {
            this.val$cid = str;
            this.val$finalTime = i11;
            this.val$cover = str2;
            this.val$page = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            int i12;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CommonHtmlEditorFragment.this.f25203W && !CommonHtmlEditorFragment.this.m31661k9() && ((i12 = CommonHtmlEditorFragment.this.f25228l.f25490p) == 0 || i12 == 4)) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            C7988k0 c7988k0 = CommonHtmlEditorFragment.this.f25226k;
            if (c7988k0 != null) {
                c7988k0.m30286c1(this.val$cid, this.val$finalTime, this.val$cover, this.val$page, i11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$s */
    public class C7769s extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ List f25343b;

        /* renamed from: c */
        public final /* synthetic */ boolean f25344c;

        /* renamed from: d */
        public final /* synthetic */ String f25345d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$s$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$result;

            public a(String str) {
                this.val$result = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
                boolean zM106852d = C26117w.m106852d(this.val$result, C40111a.f146200j);
                C7769s c7769s = C7769s.this;
                commonHtmlEditorFragment.m29503Mb(zM106852d, c7769s.f25343b, c7769s.f25344c, c7769s.f25345d);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7769s(List list, boolean z11, String str) {
            this.f25343b = list;
            this.f25344c = z11;
            this.f25345d = str;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            Handler handler = CommonHtmlEditorFragment.this.f25174G1;
            if (handler != null) {
                handler.post(new a(str));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$s0 */
    public class C7770s0 implements InterfaceC7753n2 {

        /* renamed from: a */
        public final /* synthetic */ int f25347a;

        public C7770s0(int i11) {
            this.f25347a = i11;
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7753n2
        /* renamed from: a */
        public void mo29708a(boolean z11) {
            if (z11) {
                CommonHtmlEditorFragment.this.m29470Ec(this.f25347a);
                return;
            }
            int i11 = this.f25347a;
            if (i11 == 1 || i11 == 4) {
                CommonHtmlEditorFragment.this.m29470Ec(i11);
            } else {
                if (i11 == 2 || CommonHtmlEditorFragment.this.f25232n == null) {
                    return;
                }
                CommonHtmlEditorFragment.this.f25232n.mo29698a0(true, this.f25347a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$s1 */
    public class RunnableC7771s1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$data;

        public RunnableC7771s1(String str) {
            this.val$data = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(this.val$data)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            Attachment attachmentM156009a = C37914j.m156009a(this.val$data);
            if (attachmentM156009a == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (attachmentM156009a.getAttachmentType() == 26) {
                C40307a.m163728v().mo63167a(attachmentM156009a);
                if (C26117w.m106852d(attachmentM156009a.getCid(), C23913a.m97488e0())) {
                    C23913a.m97464F0();
                    CommonHtmlEditorFragment.this.f25228l.mo29777Y();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$t */
    public class C7772t implements Observer<List<AlbumItem>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f25349a;

        public C7772t(boolean z11) {
            this.f25349a = z11;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AlbumItem> list) {
            CommonHtmlEditorFragment.this.m29511Ob(list, this.f25349a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$t0 */
    public class C7773t0 extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC7753n2 f25351b;

        public C7773t0(InterfaceC7753n2 interfaceC7753n2) {
            this.f25351b = interfaceC7753n2;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            CommonHtmlEditorFragment.this.m29559Zd("------isContentChange--------result===" + str);
            if (!C26117w.m106852d(str, C40111a.f146200j) || CommonHtmlEditorFragment.this.f25228l.f25494t) {
                InterfaceC7753n2 interfaceC7753n2 = this.f25351b;
                if (interfaceC7753n2 != null) {
                    interfaceC7753n2.mo29708a(true);
                    return;
                }
                return;
            }
            InterfaceC7753n2 interfaceC7753n22 = this.f25351b;
            if (interfaceC7753n22 != null) {
                interfaceC7753n22.mo29708a(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$t1 */
    public class RunnableC7774t1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$id;

        public RunnableC7774t1(String str) {
            this.val$id = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment.this.m29648ud(this.val$id);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$u */
    public class C7775u implements InterfaceC40499d<List<Parcelable>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f25353a;

        /* renamed from: b */
        public final /* synthetic */ boolean f25354b;

        /* renamed from: c */
        public final /* synthetic */ String f25355c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$u$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$uploadAttachment;

            public a(UploadAttachment uploadAttachment) {
                this.val$uploadAttachment = uploadAttachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C40307a.m163711e().mo63263l(this.val$uploadAttachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$u$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26117w.m106867s(C7775u.this.f25355c)) {
                    C7775u c7775u = C7775u.this;
                    CommonHtmlEditorFragment.this.f25226k.m30244O0(c7775u.f25355c);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$u$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.f25226k.m30272X1();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7775u(boolean z11, boolean z12, String str) {
            this.f25353a = z11;
            this.f25354b = z12;
            this.f25355c = str;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Parcelable> list) {
            String string;
            if (list == null || list.isEmpty()) {
                return;
            }
            for (Parcelable parcelable : list) {
                if (parcelable instanceof NoteImage) {
                    NoteImage noteImage = (NoteImage) parcelable;
                    if (C26117w.m106867s(noteImage.getLocalPath())) {
                        string = noteImage.getImgUrl();
                    } else {
                        String localPath = noteImage.getLocalPath();
                        string = (new File(localPath).isFile() || C26117w.m106867s(noteImage.getImgUrl())) ? Uri.fromFile(new File(localPath)).toString() : noteImage.getImgUrl();
                    }
                    if (this.f25353a) {
                        CommonHtmlEditorFragment.this.f25226k.m30259T0(string, noteImage.getCode(), noteImage.getWidth() + "", noteImage.getHeight() + "");
                    } else if (this.f25354b) {
                        CommonHtmlEditorFragment.this.f25226k.m30247P0(string, noteImage.getCode(), noteImage.getWidth(), noteImage.getHeight());
                    } else {
                        CommonHtmlEditorFragment.this.f25226k.m30259T0(string, noteImage.getCode(), noteImage.getWidth() + "", noteImage.getHeight() + "");
                    }
                    if (CommonHtmlEditorFragment.this.f25237p1) {
                        if (C26117w.m106867s(noteImage.getImgUrl())) {
                            C40307a.m163719m().mo63322b(noteImage);
                        } else {
                            CommonHtmlEditorFragment.this.f25226k.m30223H2(noteImage.getImgUrl(), noteImage.getCode());
                        }
                    }
                } else if (parcelable instanceof UploadAttachment) {
                    UploadAttachment uploadAttachment = (UploadAttachment) parcelable;
                    CommonHtmlEditorFragment.this.m29547Wc(uploadAttachment.getAttachment());
                    Handler handler = CommonHtmlEditorFragment.this.f25174G1;
                    if (handler != null) {
                        handler.postDelayed(new a(uploadAttachment), 500L);
                    }
                }
                SystemClock.sleep(50L);
            }
            Handler handler2 = CommonHtmlEditorFragment.this.f25174G1;
            if (handler2 != null) {
                handler2.postDelayed(new b(), 100L);
                CommonHtmlEditorFragment.this.f25174G1.postDelayed(new c(), 200L);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$u0 */
    public class C7776u0 extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ int f25357b;

        @Override // md.AbstractC37734d
        /* renamed from: b */
        public boolean mo29677b() {
            return true;
        }

        public C7776u0(int i11) {
            this.f25357b = i11;
        }

        @Override // md.AbstractC37734d
        /* renamed from: d */
        public void mo29678d(String... strArr) {
            if (strArr == null) {
                CommonHtmlEditorFragment.this.m29430te();
                return;
            }
            CommonHtmlEditorFragment.this.m29559Zd("------getAllData--------result===" + strArr.toString());
            C6335d.m22919d().mo22905d("CommonHtmlEditor", "getContents:" + strArr[0] + "          " + strArr[1]);
            CommonHtmlEditorFragment.this.f25230m.setTitle(strArr[0]);
            CommonHtmlEditorFragment.this.f25230m.setContent(strArr[1]);
            CommonHtmlEditorFragment.this.f25230m.setDescribe(strArr[2]);
            if (C26117w.m106867s(strArr[3])) {
                CommonHtmlEditorFragment.this.f25230m.setAttachmentListStr(null);
                CommonHtmlEditorFragment.this.f25230m.setAttachTitles("");
            } else {
                CommonHtmlEditorFragment.this.f25230m.setAttachmentListStr("[" + strArr[3] + "]");
                ArrayList<Attachment> attachmentList = CommonHtmlEditorFragment.this.f25230m.getAttachmentList();
                if (attachmentList != null && !attachmentList.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<Attachment> it = attachmentList.iterator();
                    while (it.hasNext()) {
                        Attachment next = it.next();
                        if (next != null) {
                            String strMo63295g = C40307a.m163716j().mo63295g(next);
                            if (!C26117w.m106867s(strMo63295g)) {
                                jSONArray.put(strMo63295g);
                            }
                        }
                    }
                    if (jSONArray.length() > 0) {
                        CommonHtmlEditorFragment.this.f25230m.setAttachTitles(jSONArray.toString());
                    }
                }
            }
            CommonHtmlEditorFragment.this.f25230m.setNoteContent(strArr[4]);
            if (strArr.length >= 6) {
                CommonHtmlEditorFragment.this.f25230m.setText(strArr[5]);
            }
            if (CommonHtmlEditorFragment.this.f25232n != null) {
                CommonHtmlEditorFragment.this.f25232n.mo29696Y(CommonHtmlEditorFragment.this.f25230m, CommonHtmlEditorFragment.this.f25228l.f25494t, this.f25357b);
            }
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            C6335d.m22919d().mo22905d("CommonHtmlEditor", "getContent:" + str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$u1 */
    public class C7777u1 implements InterfaceC33090c {

        /* renamed from: a */
        public final /* synthetic */ int f25359a;

        /* renamed from: b */
        public final /* synthetic */ String f25360b;

        public C7777u1(int i11, String str) {
            this.f25359a = i11;
            this.f25360b = str;
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: c */
        public void mo29722c() {
            CommonHtmlEditorFragment.this.m29637se(this.f25359a);
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: d */
        public void mo29723d() {
            CommonHtmlEditorFragment.this.m29512Oc(this.f25360b, this.f25359a);
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: a */
        public void mo29720a() {
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: b */
        public void mo29721b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$v */
    public class ViewOnTouchListenerC7778v implements View.OnTouchListener {
        public ViewOnTouchListenerC7778v() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            CommonHtmlEditorFragment.this.f25217d1 = motionEvent.getRawX();
            CommonHtmlEditorFragment.this.f25218e1 = motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action == 0) {
                CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
                commonHtmlEditorFragment.f25219f1 = commonHtmlEditorFragment.f25217d1;
                CommonHtmlEditorFragment commonHtmlEditorFragment2 = CommonHtmlEditorFragment.this;
                commonHtmlEditorFragment2.f25220g1 = commonHtmlEditorFragment2.f25218e1;
                CommonHtmlEditorFragment.this.f25203W = false;
                CommonHtmlEditorFragment.this.m29513Od();
            } else if (action == 1) {
                C6335d.m22919d().mo22907e("EditorDragTouchHelper", "onTouch----event:" + motionEvent.getAction());
                if (CommonHtmlEditorFragment.this.f25218e1 - CommonHtmlEditorFragment.this.f25220g1 > 0.0f && CommonHtmlEditorFragment.this.f25218e1 - CommonHtmlEditorFragment.this.f25220g1 > Math.abs(CommonHtmlEditorFragment.this.f25217d1 - CommonHtmlEditorFragment.this.f25219f1) && !CommonHtmlEditorFragment.this.f25222i.canScrollVertically(-1)) {
                    return true;
                }
                if (Math.abs(CommonHtmlEditorFragment.this.f25217d1 - CommonHtmlEditorFragment.this.f25219f1) >= 5.0f || Math.abs(CommonHtmlEditorFragment.this.f25218e1 - CommonHtmlEditorFragment.this.f25220g1) >= 5.0f) {
                    CommonHtmlEditorFragment.this.f25253x1 = System.currentTimeMillis();
                } else if (CommonHtmlEditorFragment.this.f25198S) {
                    CommonHtmlEditorFragment.this.f25203W = false;
                    Handler handler = CommonHtmlEditorFragment.this.f25174G1;
                    if (handler != null) {
                        handler.removeMessages(65368);
                    }
                    CommonHtmlEditorFragment.this.mo29616o();
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$v0 */
    public class DialogInterfaceOnClickListenerC7779v0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC7779v0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            CommonHtmlEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$v1 */
    public class DialogInterfaceOnClickListenerC7780v1 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f25364a;

        public DialogInterfaceOnClickListenerC7780v1(int i11) {
            this.f25364a = i11;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            C7988k0 c7988k0 = CommonHtmlEditorFragment.this.f25226k;
            if (c7988k0 != null) {
                c7988k0.m30245O1(this.f25364a);
            }
            dialogInterface.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$w */
    public class C7781w implements InterfaceC40498c<List<Parcelable>> {

        /* renamed from: a */
        public final /* synthetic */ List f25366a;

        public C7781w(List list) {
            this.f25366a = list;
        }

        /* renamed from: a */
        public List<Parcelable> m29724a() {
            UploadAttachment uploadAttachmentM29509Nd;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (AlbumItem albumItem : this.f25366a) {
                if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal()) {
                    NoteImage noteImageM29505Md = CommonHtmlEditorFragment.this.m29505Md(albumItem);
                    if (noteImageM29505Md != null) {
                        arrayList.add(noteImageM29505Md);
                    }
                } else if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal() && (uploadAttachmentM29509Nd = CommonHtmlEditorFragment.this.m29509Nd(albumItem)) != null) {
                    arrayList.add(uploadAttachmentM29509Nd);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Parcelable> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Parcelable> listM29724a = m29724a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM29724a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$w0 */
    public class RunnableC7782w0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7782w0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment.this.m29636sd();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$w1 */
    public class C7783w1 implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ int f25368a;

        public C7783w1(int i11) {
            this.f25368a = i11;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String str) {
            CommonHtmlEditorFragment.this.f25255y1.setVisibility(8);
            if (C26117w.m106867s(str)) {
                return;
            }
            CommonHtmlEditorFragment.this.m29516Pc(str, this.f25368a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
            CommonHtmlEditorFragment.this.f25255y1.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$x */
    public class C7784x implements Observer<C32518b<CreatePptActiveResponse>> {

        /* renamed from: a */
        public final /* synthetic */ List f25370a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC7757o2 f25371b;

        public C7784x(List list, InterfaceC7757o2 interfaceC7757o2) {
            this.f25370a = list;
            this.f25371b = interfaceC7757o2;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CreatePptActiveResponse> c32518b) {
            if (!c32518b.m132375f()) {
                if (c32518b.m132376g()) {
                    CreatePptActiveResponse createPptActiveResponse = c32518b.f125855c;
                    if (createPptActiveResponse != null) {
                        CommonHtmlEditorFragment.this.m29525Rc(createPptActiveResponse, this.f25370a, this.f25371b);
                        return;
                    }
                    return;
                }
                if (c32518b.m132373d()) {
                    CommonHtmlEditorFragment.this.m29589hd(this.f25370a, this.f25371b);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$x0 */
    public class RunnableC7785x0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7785x0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment.this.m29620oe(CommonHtmlEditorFragment.this.f26987h);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$x1 */
    public class C7786x1 implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ String f25373a;

        public C7786x1(String str) {
            this.f25373a = str;
        }

        /* renamed from: a */
        public String m29727a() throws NoSuchAlgorithmException {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = this.f25373a;
            Matcher matcher = Pattern.compile("^data:image/(\\w{3,4});base64,").matcher(str);
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                String strSubstring = str.substring(matcher.end());
                String strM4696e = C3030c.m4696e(C26104j.m106658d(str) + C3734b.f7400h + strGroup);
                if (!C26117w.m106867s(strM4696e)) {
                    if (new File(strM4696e).exists() || C22802x.m91539d(strSubstring, strM4696e)) {
                        str = strM4696e;
                    } else {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return str;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() throws NoSuchAlgorithmException {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM29727a = m29727a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM29727a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$y */
    public class C7787y extends AbstractC37734d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$y$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ StringBuilder val$aids;

            public a(StringBuilder sb2) {
                this.val$aids = sb2;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CommonHtmlEditorFragment.this.m29500Lc(this.val$aids.toString());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7787y() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            AttChatCourse att_chat_course;
            if (!C26117w.m106867s(str)) {
                try {
                    ArrayList<Attachment> arrayListM156011c = C37914j.m156011c("[" + str + "]");
                    if (arrayListM156011c != null && !arrayListM156011c.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder();
                        for (Attachment attachment : arrayListM156011c) {
                            if (attachment != null && attachment.getAttachmentType() == 15 && (att_chat_course = attachment.getAtt_chat_course()) != null && att_chat_course.getAtype() == 41) {
                                sb2.append(att_chat_course.getAid() + "");
                                sb2.append(",");
                            }
                        }
                        Handler handler = CommonHtmlEditorFragment.this.f25174G1;
                        if (handler != null) {
                            handler.post(new a(sb2));
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$y0 */
    public class RunnableC7788y0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7788y0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment.this.f25228l.m29797t9();
            CommonHtmlEditorFragment.this.f25228l.m29804w9(true);
            CommonHtmlEditorFragment.this.m29460Ae();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$y1 */
    public class C7789y1 implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ EditorData f25376a;

        public C7789y1(EditorData editorData) {
            this.f25376a = editorData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void r32) {
            EditorData editorData = this.f25376a;
            if (editorData != null) {
                CommonHtmlEditorFragment.this.m29577ee(editorData, false);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$z */
    public class C7790z implements Observer<C32518b<TData<String>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$z$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONArray val$pptActiveData;

            public a(JSONArray jSONArray) {
                this.val$pptActiveData = jSONArray;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C7988k0 c7988k0 = CommonHtmlEditorFragment.this.f25226k;
                if (c7988k0 != null) {
                    c7988k0.m30252R(this.val$pptActiveData.toString());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7790z() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> c32518b) {
            TData<String> tData;
            Handler handler;
            if (c32518b.m132376g() && !C26119y.m106919e0(CommonHtmlEditorFragment.this.f26984e) && (tData = c32518b.f125855c) != null && tData.getResult() == 1) {
                String data = tData.getData();
                if (!C26117w.m106867s(data)) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(data).optJSONArray("pptActiveData");
                        if (jSONArrayOptJSONArray != null && (handler = CommonHtmlEditorFragment.this.f25174G1) != null) {
                            handler.postDelayed(new a(jSONArrayOptJSONArray), 500L);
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
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$z0 */
    public class RunnableC7791z0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7791z0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CommonHtmlEditorFragment.this.m29462Bc();
            C6335d.m22919d().mo22909i("console", "-------onKeyboardShow()------");
            CommonHtmlEditorFragment commonHtmlEditorFragment = CommonHtmlEditorFragment.this;
            if (commonHtmlEditorFragment.f25193P1) {
                commonHtmlEditorFragment.f25193P1 = false;
            } else {
                if (commonHtmlEditorFragment.f26984e != null && CommonHtmlEditorFragment.this.f26984e.getCurrentFocus() == null) {
                    CommonHtmlEditorFragment.this.f25222i.requestFocus();
                }
                CommonHtmlEditorFragment.this.f25226k.m30272X1();
                if (CommonHtmlEditorFragment.this.f25198S) {
                    C8162a.m31301a(CommonHtmlEditorFragment.this.f25222i);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$z1 */
    public class C7792z1 extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f25379d;

        /* renamed from: e */
        public final /* synthetic */ int f25380e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.CommonHtmlEditorFragment$z1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$resource;

            public a(Bitmap bitmap) {
                this.val$resource = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C26119y.m106935m0(this.val$resource, C7792z1.this.f25379d);
                C7792z1 c7792z1 = C7792z1.this;
                CommonHtmlEditorFragment.this.m29516Pc(c7792z1.f25379d, c7792z1.f25380e);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7792z1(String str, int i11) {
            this.f25379d = str;
            this.f25380e = i11;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap bitmap, InterfaceC0070f<? super Bitmap> interfaceC0070f) {
            CommonHtmlEditorFragment.this.f25255y1.setVisibility(8);
            new Thread(new a(bitmap)).start();
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(Drawable drawable) {
            CommonHtmlEditorFragment.this.f25255y1.setText("正在下载图片,请稍等...");
            CommonHtmlEditorFragment.this.f25255y1.setVisibility(0);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable drawable) {
            CommonHtmlEditorFragment.this.f25255y1.setVisibility(8);
            C6518a.m23606k(CommonHtmlEditorFragment.this.f26984e, "图片下载失败，请稍后再试").m23623s();
        }
    }

    public CommonHtmlEditorFragment() {
    }

    /* renamed from: Ob */
    public void m29511Ob(List<AlbumItem> list, boolean z11) {
        m29515Pb(list, z11, null);
    }

    /* renamed from: Pd */
    public final void m29517Pd(SpeechError speechError) {
        this.f25198S = false;
        m29513Od();
        this.f25228l.m29753E9(false);
        if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            this.f25183L.setRecordStatus(1001);
        }
        m29662ye();
        m29472Ee();
    }

    /* renamed from: Qd */
    public final void m29520Qd() {
        this.f25198S = false;
        m29513Od();
        this.f25228l.m29753E9(false);
        if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            this.f25183L.setRecordStatus(1001);
        }
        m29662ye();
        m29472Ee();
    }

    @Override // com.chaoxing.record.view.RecordRecognizeView.InterfaceC23931b
    /* renamed from: X5 */
    public void mo29551X5() {
        this.f25198S = false;
        this.f25228l.m29753E9(false);
        if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            this.f25183L.setRecordStatus(1001);
        }
        m29662ye();
        m29472Ee();
    }

    /* renamed from: Xd */
    public void m29552Xd(int i11) {
        m29556Yd(i11, false);
    }

    /* renamed from: Yc */
    public void m29555Yc(List<Attachment> list) {
        m29558Zc(list, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        int i13;
        int i14;
        Attachment attachment;
        C7988k0 c7988k0;
        ArrayList parcelableArrayListExtra;
        ArrayList parcelableArrayListExtra2;
        List<ConversationInfo> parcelableArrayListExtra3;
        Attachment attachment2;
        ArrayList parcelableArrayListExtra4;
        Parcelable[] parcelableArrayExtra;
        Bundle bundleExtra;
        new ArrayList();
        if (i11 == 62241 || i11 == 62242) {
            if (i11 == 62241) {
                if (i12 == -1) {
                    m29311Dd((JCameraResult) intent.getParcelableExtra("data"));
                }
            } else if (i11 == 62242 && i12 == -1) {
                m29306Cd(AlbumSelector.m27595e(intent));
            }
        } else if (i11 != 62244) {
            if (i11 == 62247) {
                if (i12 == -1 && intent != null && (parcelableArrayExtra = intent.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                    CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                    ArrayList<Uri> arrayList = new ArrayList<>();
                    for (CxFile cxFile : cxFileArr) {
                        arrayList.add(cxFile.uri());
                    }
                    startActivityForResult(C40307a.m163709c().mo63215b(getContext(), arrayList), 65079);
                }
            } else if (i11 == 65079) {
                if (i12 == -1 && intent != null && (parcelableArrayListExtra4 = intent.getParcelableArrayListExtra("data")) != null && !parcelableArrayListExtra4.isEmpty()) {
                    m29565bd(parcelableArrayListExtra4, null);
                }
            } else if (i11 == 65317) {
                if (i12 == -1 && intent != null) {
                    ArrayList<Parcelable> arrayList2 = (ArrayList) C40307a.m163713g().mo63281a(intent);
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        return;
                    } else {
                        m29581fd(arrayList2);
                    }
                }
            } else if (i11 == 65320) {
                if (i12 == -1 && intent != null) {
                    m29555Yc(intent.getParcelableArrayListExtra("attachmentList"));
                }
            } else if (i11 == 65346) {
                if (i12 == -1 && intent != null && (attachment2 = (Attachment) intent.getParcelableExtra("attachment")) != null) {
                    AttRedPacket att_red_packet = attachment2.getAtt_red_packet();
                    if (att_red_packet != null && (att_red_packet instanceof RedPacketForPay)) {
                        RedPacketForPay redPacketForPay = (RedPacketForPay) att_red_packet;
                        try {
                            redPacketForPay.setParams(URLDecoder.decode(redPacketForPay.getParams(), "UTF-8"));
                        } catch (UnsupportedEncodingException e11) {
                            e11.printStackTrace();
                        }
                    }
                    m29547Wc(attachment2);
                }
            } else if (i11 != 65348 || intent == null) {
                if (i11 == 65331) {
                    if (i12 == -1) {
                        m29321Gb(intent.getData());
                    }
                } else if (i11 == 65332) {
                    if (i12 == -1) {
                        m29321Gb(Uri.fromFile(new File(intent.getStringExtra("video_uri"))));
                    }
                } else if (i11 == 62246) {
                    if (i12 == -1 && intent != null) {
                        m29547Wc((Attachment) intent.getParcelableExtra("attachment"));
                    }
                } else if (i11 == 65360) {
                    if (i12 == -1 && intent != null && (parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra2.isEmpty()) {
                        Iterator it = parcelableArrayListExtra2.iterator();
                        while (it.hasNext()) {
                            m29547Wc((Attachment) it.next());
                        }
                    }
                } else if (i11 == f25079G3) {
                    if (i12 == -1 && intent != null) {
                        m29446xd(intent);
                    }
                } else if (i11 == 65361) {
                    if (i12 == -1 && intent != null && (parcelableArrayListExtra = intent.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra.isEmpty()) {
                        Iterator it2 = parcelableArrayListExtra.iterator();
                        while (it2.hasNext()) {
                            m29547Wc((Attachment) it2.next());
                        }
                    }
                } else if (i11 == 65315) {
                    if (i12 == -1 && intent != null) {
                        List<AlbumItem> list = (List) intent.getSerializableExtra(C41240a.f149751n);
                        if (list != null && !list.isEmpty()) {
                            m29307Ce(list);
                        }
                        String stringExtra = intent.getStringExtra("ocrText");
                        if (!C26117w.m106867s(stringExtra) && (c7988k0 = this.f25226k) != null) {
                            c7988k0.m30244O0(stringExtra);
                        }
                    }
                } else if (i11 != 65318 || intent == null) {
                    if (i11 == 61217) {
                        if (i12 == -1 && intent != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(intent.getStringExtra("value"));
                                if (C26117w.m106852d(jSONObject.optString("typeflag"), C23252g.f85766s)) {
                                    List<Attachment> list2 = (ArrayList) C0133a.m638c(jSONObject.optString(C39569b.a.f143600m), new C7750n().m2969g());
                                    if (list2 != null) {
                                        m29555Yc(list2);
                                    }
                                }
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                        }
                    } else if (i11 == this.f25238q && i12 == -1 && intent != null) {
                        String strMo63320e = C40307a.m163718l().mo63320e(intent);
                        if (this.f25226k != null && !C26117w.m106867s(strMo63320e)) {
                            String string = UUID.randomUUID().toString();
                            NoteImage noteImage = new NoteImage();
                            noteImage.setCode(string);
                            noteImage.setLocalPath(strMo63320e);
                            Uri uriFromFile = Uri.fromFile(new File(strMo63320e));
                            int[] iArrM91549n = C22802x.m91549n(strMo63320e);
                            int iM91545j = C22802x.m91545j(strMo63320e);
                            if (iM91545j == 90 || iM91545j == 270) {
                                i13 = iArrM91549n[1];
                                i14 = iArrM91549n[0];
                            } else {
                                i13 = iArrM91549n[0];
                                i14 = iArrM91549n[1];
                            }
                            int i15 = i13;
                            int i16 = i14;
                            noteImage.setWidth(i15);
                            noteImage.setHeight(i16);
                            m29571dd(noteImage);
                            noteImage.setPosition(this.f25161A1);
                            this.f25226k.m30217F2(uriFromFile.toString(), noteImage.getCode(), this.f25161A1, i15, i16);
                        }
                    }
                } else if (i12 == -1 && (attachment = (Attachment) intent.getParcelableExtra("noteAttachment")) != null) {
                    this.f25228l.m29797t9();
                    m29547Wc(attachment);
                }
            } else if (i12 == -1 && (parcelableArrayListExtra3 = intent.getParcelableArrayListExtra("selectedItems")) != null) {
                m29326Ib(parcelableArrayListExtra3);
            }
        } else if (i12 == -1 && intent != null && (bundleExtra = intent.getBundleExtra("data")) != null) {
            m29565bd(bundleExtra.getParcelableArrayList("selectedCloudList"), null);
        }
        m29495Kc();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: p0 */
    public void mo29621p0() {
        this.f25198S = false;
        m29513Od();
        this.f25228l.m29753E9(false);
        m29530Sd();
        m29472Ee();
        this.f25183L.m30952b();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: y8 */
    public int mo29659y8() {
        return 0;
    }

    /* renamed from: Ce */
    private void m29307Ce(List<AlbumItem> list) {
        int i11;
        int i12;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            AlbumItem albumItem = list.get(size);
            if (albumItem.getResult() != null) {
                if (albumItem.getResult().getOpt() == 1) {
                    C7988k0 c7988k0 = this.f25226k;
                    if (c7988k0 != null) {
                        c7988k0.m30245O1(albumItem.getResult().getPosition());
                    }
                    C6335d.m22919d().mo22909i("HtmlEditor", "已删除的图片：" + albumItem.getResult().getPosition() + "，" + albumItem.getResult().getUrl());
                } else if (albumItem.getResult().getOpt() == 2) {
                    String mediaPath = albumItem.getMediaPath();
                    if (!C26117w.m106865q(mediaPath)) {
                        if (this.f25226k != null) {
                            String string = UUID.randomUUID().toString();
                            NoteImage noteImage = new NoteImage();
                            noteImage.setCode(string);
                            noteImage.setLocalPath(mediaPath);
                            m29571dd(noteImage);
                            Uri uriFromFile = Uri.fromFile(new File(mediaPath));
                            int[] iArrM91549n = C22802x.m91549n(mediaPath);
                            int iM91545j = C22802x.m91545j(mediaPath);
                            if (iM91545j == 90 || iM91545j == 270) {
                                i11 = iArrM91549n[1];
                                i12 = iArrM91549n[0];
                            } else {
                                i11 = iArrM91549n[0];
                                i12 = iArrM91549n[1];
                            }
                            this.f25226k.m30217F2(uriFromFile.toString(), noteImage.getCode(), albumItem.getResult().getPosition(), i11, i12);
                            if (this.f25237p1) {
                                C40307a.m163719m().mo63322b(noteImage);
                            }
                        }
                        C6335d.m22919d().mo22909i("HtmlEditor", "已替换的图片：" + albumItem.getResult().getPosition() + "，" + mediaPath);
                    }
                }
            }
        }
    }

    /* renamed from: Dd */
    private void m29311Dd(JCameraResult jCameraResult) {
        if (jCameraResult == null) {
            return;
        }
        int optMode = jCameraResult.getOptMode();
        if (optMode != 1) {
            if (optMode == 2) {
                Uri videoUri = jCameraResult.getVideoUri();
                mo29598k();
                m29321Gb(videoUri);
                return;
            }
            return;
        }
        List<Uri> imageUris = jCameraResult.getImageUris();
        if (imageUris == null || imageUris.isEmpty()) {
            return;
        }
        m29437vc(imageUris, false).observe(this, new C7754o(jCameraResult.getOcrResult()));
    }

    /* renamed from: Gb */
    private void m29321Gb(Uri uri) {
        if (uri == null) {
            return;
        }
        m29441wc(uri).observe(this, new C7724g1());
    }

    /* renamed from: Ib */
    private void m29326Ib(List<ConversationInfo> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationInfo> it = list.iterator();
        while (it.hasNext()) {
            Attachment attachmentMo63294f = C40307a.m163716j().mo63294f(it.next());
            if (attachmentMo63294f != null) {
                arrayList.add(attachmentMo63294f);
            }
        }
        m29555Yc(arrayList);
    }

    /* renamed from: Id */
    private void m29327Id() {
        if (C26117w.m106867s(this.f25164C) && C26117w.m106867s(this.f25175H)) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86748K2(this.f25164C, this.f25175H, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setToolbarType(2);
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    /* renamed from: Jd */
    private void m29330Jd() {
        Bundle bundle = new Bundle();
        bundle.putString("teachPlanId", this.f25167D);
        C40307a.m163709c().mo63229p(getActivity(), this, this.f25164C, this.f25175H, bundle, 61217);
    }

    /* renamed from: Ld */
    private void m29335Ld() {
        Bundle bundle = new Bundle();
        bundle.putString("url_append", "&isTeachingCalendar=1");
        C40307a.m163709c().mo63235v(getActivity(), this, this.f25164C, this.f25175H, bundle, 65320);
    }

    /* renamed from: Vb */
    private void m29358Vb() {
        Bundle bundle = new Bundle();
        bundle.putInt("isMirror", this.f25173G);
        C40307a.m163709c().mo63218e(getActivity(), this, this.f25164C, this.f25175H, bundle, new C7702b());
    }

    /* renamed from: Vc */
    private void m29359Vc(View view) {
        this.f25194Q = (RelativeLayout) view.findViewById(C7662R.id.rl_web);
        this.f25206X0 = view.findViewById(C7662R.id.rl_container);
        this.f25222i = (EditorWebView) view.findViewById(C7662R.id.wv_editor);
        this.f25224j = view.findViewById(C7662R.id.viewLoading);
        this.f25240r = (TextView) view.findViewById(C7662R.id.tvUploading);
        TextView textView = (TextView) view.findViewById(C7662R.id.tvImageDownloading);
        this.f25255y1 = textView;
        textView.setVisibility(8);
        this.f25246u = (LinearLayout) view.findViewById(C7662R.id.ll_container);
        this.f25240r.setVisibility(8);
        RecordBarView recordBarView = (RecordBarView) view.findViewById(C7662R.id.rl_recordheader);
        this.f25183L = recordBarView;
        recordBarView.setVisibility(8);
        this.f25183L.f26320d.setOnClickListener(this);
        this.f25183L.setOnClickListener(this);
        this.f25183L.f26322f.setOnClickListener(this);
        this.f25204W0 = view.findViewById(C7662R.id.fl_footer);
        this.f25189O = (RecordRecognizeView) view.findViewById(C7662R.id.ll_sign);
    }

    /* renamed from: Xb */
    private void m29364Xb() {
        if (C26117w.m106867s(this.f25164C) && C26117w.m106867s(this.f25175H)) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86763L2(this.f25164C, this.f25175H).concat("&isTeachingCalendar=1"));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(2);
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    /* renamed from: Xc */
    private void m29365Xc(Attachment attachment, boolean z11) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30257S1();
        }
        if (attachment != null) {
            this.f25248v.m29274i(attachment);
            this.f25226k.m30230K0(attachment, z11);
        }
        m29541Ud();
    }

    /* renamed from: ac */
    private void m29373ac() {
        Bundle bundle = new Bundle();
        if (!C26117w.m106867s(this.f25164C)) {
            Course course = new Course();
            course.f23564id = this.f25164C;
            bundle.putParcelable("course", course);
        }
        if (!C26117w.m106867s(this.f25175H)) {
            Clazz clazz = new Clazz();
            clazz.f23564id = this.f25175H;
            bundle.putParcelable("curClazz", clazz);
        }
        bundle.putInt("from", 13107);
        C40307a.m163709c().mo63224k(getActivity(), this, this.f25164C, this.f25175H, bundle, 65320);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ae */
    public void m29374ae(String str) {
        AlbumItem albumItem = new AlbumItem();
        albumItem.setMediaPath(str);
        albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
        ArrayList arrayList = new ArrayList();
        arrayList.add(albumItem);
        m29511Ob(arrayList, true);
    }

    /* renamed from: bc */
    private void m29377bc() {
        if (C26117w.m106867s(this.f25164C) && C26117w.m106867s(this.f25175H)) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format("https://mobilelearn.chaoxing.com/pptTestPaper/preAddQuestion2quiz?courseId=%s&classId=%s&uid=%s&appType=15&source=1&showSaveBtn=0&hideBeginButton=1&isTeachingCalendar=1", this.f25164C, this.f25175H, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    /* renamed from: fc */
    private void m29387fc() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putParcelableArrayList("mSelectedFixedItemList", new ArrayList<>());
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C40307a.m163712f().mo63275a(getActivity(), this, bundle, 65361);
    }

    /* renamed from: ic */
    private void m29394ic() {
        if (C26117w.m106867s(this.f25164C) && C26117w.m106867s(this.f25175H)) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format("https://mobilelearn.chaoxing.com/pptAnswer/createTaskAnswer?courseId=%s&classId=%s&puid=%s&source=1&isTeachingCalendar=1", this.f25164C, this.f25175H, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setUseClientTool(1);
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    /* renamed from: kc */
    private void m29399kc() {
        Bundle bundle = new Bundle();
        bundle.putString("url_append", "&isTeachingCalendar=1");
        C40307a.m163709c().mo63216c(getActivity(), this, this.f25164C, this.f25175H, bundle, 65320);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: kd */
    public void m29400kd(ArrayList<TopicFolder> arrayList, List<Group> list) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<TopicFolder> it = arrayList.iterator();
        Group group = null;
        while (it.hasNext()) {
            TopicFolder next = it.next();
            if (list != null && list.size() > 0) {
                for (int i11 = 0; i11 < list.size(); i11++) {
                    if (list.get(i11).getId().equals(String.valueOf(next.getCircleId()))) {
                        group = list.get(i11);
                    }
                }
            }
            if (group != null) {
                m29547Wc(C40307a.m163716j().mo63293e(next, group));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ld */
    public void m29403ld(ArrayList<Topic> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<Topic> it = arrayList.iterator();
        while (it.hasNext()) {
            m29547Wc(C40307a.m163716j().mo63290b(it.next()));
        }
    }

    /* renamed from: mc */
    private void m29406mc() {
        Bundle bundle = new Bundle();
        bundle.putString("url_append", "&isTeachingCalendar=1");
        C40307a.m163709c().mo63234u(getActivity(), this, this.f25164C, this.f25175H, bundle, 65320);
    }

    /* renamed from: n9 */
    public static /* synthetic */ List m29407n9(boolean z11, List list) {
        AlbumItem albumItem;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UriFile uriFile = (UriFile) it.next();
            if (C39278d.m159851a(uriFile)) {
                albumItem = new AlbumItem();
                albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                albumItem.setUploadOriginal(z11);
                albumItem.setMediaPath(uriFile.getUri().toString());
            } else if (C39278d.m159852b(uriFile)) {
                albumItem = new AlbumItem();
                albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal());
                albumItem.setUploadOriginal(z11);
                albumItem.setMediaPath(uriFile.getUri().toString());
            } else {
                albumItem = null;
            }
            if (albumItem != null) {
                arrayList.add(albumItem);
            }
        }
        return arrayList;
    }

    /* renamed from: oc */
    private void m29413oc() {
        Bundle bundle = new Bundle();
        bundle.putString("url_append", "&isTeachingCalendar=1");
        C40307a.m163709c().mo63227n(getActivity(), this, this.f25164C, this.f25175H, bundle, 65320);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rc */
    public UploadAttachment m29423rc(Attachment attachment) {
        UploadAttachment uploadAttachment = new UploadAttachment();
        uploadAttachment.setAttachment(attachment);
        uploadAttachment.setId(this.f25230m.getId());
        uploadAttachment.setFrom(C10883e.f36841Y);
        uploadAttachment.setAttachmentType(26);
        return uploadAttachment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: te */
    public void m29430te() {
        CustomerDialog customerDialog = new CustomerDialog(this.f26984e);
        customerDialog.m24858C("出现未知错误，需要关闭页面，请前往草稿箱中找到此内容继续编辑");
        customerDialog.m24867L(C25727R.string.comment_ok, new DialogInterfaceOnClickListenerC7779v0());
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.show();
    }

    /* renamed from: vc */
    private LiveData<List<AlbumItem>> m29437vc(List<Uri> list, final boolean z11) {
        if (list != null && !list.isEmpty() && !C26119y.m106919e0(getContext())) {
            return Transformations.map(UriFile.factory().mo22841d().mo22829b(getContext(), list), new InterfaceC39210l() { // from class: com.chaoxing.libhtmleditor.ui.b
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return CommonHtmlEditorFragment.m29407n9(z11, (List) obj);
                }
            });
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.postValue(new ArrayList());
        return mutableLiveData;
    }

    /* renamed from: wc */
    private LiveData<UriFile> m29441wc(Uri uri) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (uri == null) {
            mutableLiveData.postValue(null);
            return mutableLiveData;
        }
        UriFile.factory().mo22841d().mo22828a(getContext(), uri).observe((LifecycleOwner) getContext(), new C7728h1(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: xd */
    private void m29446xd(Intent intent) {
        String stringExtra = intent.getStringExtra("title");
        String stringExtra2 = intent.getStringExtra("text");
        String stringExtra3 = intent.getStringExtra(SocialConstants.PARAM_IMG_URL);
        String stringExtra4 = intent.getStringExtra("linker_url");
        AttWebPage attWebPage = new AttWebPage();
        attWebPage.setTitle(stringExtra);
        attWebPage.setContent(stringExtra2);
        attWebPage.setLogo(stringExtra3);
        attWebPage.setUrl(stringExtra4);
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(25);
        attachment.setAtt_web(attWebPage);
        m29547Wc(attachment);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: A */
    public void mo29455A() {
        InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
        if (interfaceC7749m2 != null) {
            interfaceC7749m2.mo29699b0();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: A6 */
    public void mo29457A6(String str) {
        Handler handler = this.f25174G1;
        if (handler != null) {
            handler.post(new RunnableC7774t1(str));
        }
    }

    /* renamed from: Ac */
    public void m29458Ac() {
        if (C26117w.m106852d(this.f25228l.f25468S, C23913a.m97504q0())) {
            C23913a.m97464F0();
        }
    }

    /* renamed from: Ad */
    public void m29459Ad(String str, int i11) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30328q1(str, i11);
        }
    }

    /* renamed from: Ae */
    public final void m29460Ae() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25246u.getLayoutParams();
        marginLayoutParams.height = -1;
        this.f25246u.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: Bd */
    public void m29463Bd(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f25160A = extras.getString("content", null);
        this.f25247u1 = extras.getString("ocr_text", null);
        this.f25241r1 = extras.getString("other", null);
        this.f25256z = extras.getParcelableArrayList("listAttachment");
        this.f25254y = extras.getParcelableArrayList("pictureList");
        if (this.f25226k != null) {
            m29576ed();
        }
    }

    /* renamed from: Be */
    public final void m29464Be() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f25194Q.getLayoutParams();
        layoutParams.height = 0;
        layoutParams.weight = 1.0f;
        this.f25194Q.setLayoutParams(layoutParams);
    }

    /* renamed from: Cc */
    public String m29465Cc(long j11) {
        long j12 = j11 / 1024;
        if (j12 <= 0) {
            return "" + j11 + NBSSpanMetricUnit.Byte;
        }
        long j13 = j11 / 1048576;
        if (j13 > 0) {
            return "" + j13 + C3734b.f7400h + (((j11 % 1048576) * 10) / 1048576) + NBSSpanMetricUnit.Megabytes;
        }
        return "" + j12 + C3734b.f7400h + (((j11 % 1024) * 10) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: D3 */
    public void mo29467D3() {
        Handler handler = this.f25174G1;
        if (handler != null) {
            handler.post(new RunnableC7721f2());
        }
    }

    /* renamed from: Ec */
    public void m29470Ec(int i11) {
        this.f25226k.m30306j0(new C7776u0(i11));
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F2 */
    public void mo29473F2(AlbumItem albumItem) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(albumItem);
        m29503Mb(true, arrayList, false, null);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F6 */
    public void mo29475F6(String str) {
        int[][] iArr;
        if (C26117w.m106852d(str, "classBefore")) {
            int[][] iArr2 = this.f25243s1;
            if (iArr2 == null || iArr2.length <= 0) {
                return;
            }
            this.f25228l.m29758H9(iArr2[0]);
            return;
        }
        if (C26117w.m106852d(str, "classCenter")) {
            int[][] iArr3 = this.f25243s1;
            if (iArr3 == null || iArr3.length <= 1) {
                return;
            }
            this.f25228l.m29758H9(iArr3[1]);
            return;
        }
        if (!C26117w.m106852d(str, "classAfter") || (iArr = this.f25243s1) == null || iArr.length <= 2) {
            return;
        }
        this.f25228l.m29758H9(iArr[2]);
    }

    /* renamed from: Fb */
    public final void m29476Fb() {
        try {
            if (WebViewFeature.isFeatureSupported("FORCE_DARK")) {
                this.f25222i.setBackgroundColor(0);
                if (C40307a.m163707a().mo63182a(getContext())) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        WebSettingsCompat.setAlgorithmicDarkeningAllowed(this.f25222i.getSettings(), true);
                        return;
                    } else {
                        WebSettingsCompat.setForceDark(this.f25222i.getSettings(), 2);
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    WebSettingsCompat.setAlgorithmicDarkeningAllowed(this.f25222i.getSettings(), false);
                } else {
                    WebSettingsCompat.setForceDark(this.f25222i.getSettings(), 0);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Fc */
    public void m29477Fc(String str, AbstractC37734d abstractC37734d) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30315m0(str, abstractC37734d);
        }
    }

    /* renamed from: Fd */
    public final void m29478Fd(String str, int i11, int i12) {
        int i13 = (i11 * 100) / i12;
        if (this.f25190O1 == i13) {
            return;
        }
        this.f25190O1 = i13;
        this.f25226k.m30232K2(str, i13, 100, 1, i12);
    }

    @Override // ne.InterfaceC37920p
    /* renamed from: G6 */
    public void mo29479G6(NoteImage noteImage) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30226I2(noteImage.getCode(), 0L, 1L, 0);
        }
    }

    /* renamed from: Gc */
    public String mo29480Gc() {
        return this.f25231m1 ? C7690g.m29186T(getContext()).m29225Q() : C7690g.m29186T(getContext()).m29224P();
    }

    /* renamed from: Ge */
    public void m29482Ge(String str, long j11, int i11) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30238M2(str, j11, i11);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: H */
    public void mo29483H(boolean z11) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30288d0("zss_editor.setUnorderedList()");
        }
    }

    /* renamed from: Hb */
    public final void m29485Hb(Attachment attachment) {
        if (attachment == null) {
            return;
        }
        UploadAttachment uploadAttachment = new UploadAttachment();
        uploadAttachment.setAttachment(attachment);
        uploadAttachment.setAttachmentType(attachment.getAttachmentType());
        uploadAttachment.setId(this.f25230m.getId());
        uploadAttachment.setFrom(C10883e.f36841Y);
        m29529Sc(uploadAttachment);
    }

    /* renamed from: Hc */
    public Attachment m29486Hc(Course course, Knowledge knowledge) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(17);
        ForwardCourse forwardCourse = new ForwardCourse();
        forwardCourse.setId(course.f23564id);
        forwardCourse.setName(course.name);
        forwardCourse.setImageurl(course.imageurl);
        forwardCourse.setTeacherfactor(course.teacherfactor);
        ArrayList arrayList = new ArrayList();
        arrayList.add(forwardCourse);
        CourseList courseList = new CourseList();
        courseList.setData(arrayList);
        ForwardSetting forwardSetting = new ForwardSetting();
        forwardSetting.setCourse(courseList);
        forwardSetting.setChapterid(knowledge.f23564id);
        AttCourse attCourse = new AttCourse();
        attCourse.setforwardCourse(forwardSetting);
        attCourse.setKnowledgeId(knowledge.f23564id);
        attCourse.setKnowledgeLogo(course.imageurl);
        attCourse.setKnowledgeLabel(knowledge.label + knowledge.name);
        List<Card> list = knowledge.cardList;
        if (list != null && !list.isEmpty()) {
            attCourse.setCardId(knowledge.cardList.get(0).f23564id);
        }
        attCourse.setKnowledgeUrl(String.format(C40267b.f146614d + "phone/nodedetailcontroller/visitnodedetail?courseId=%s&knowledgeId=%s", course.f23564id, knowledge.f23564id));
        attCourse.setCourseName(course.name);
        attachment.setAtt_course(attCourse);
        return attachment;
    }

    /* renamed from: Hd */
    public final void m29487Hd() {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("url", C21883s.m87248s7(this.f25164C, ""));
            bundle.putInt("useClientTool", 1);
            C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65078);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ic */
    public void m29490Ic(AbstractC37734d abstractC37734d) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30339u0(abstractC37734d);
        }
    }

    @Override // com.chaoxing.libhtmleditor.manager.C7693j.a
    /* renamed from: K4 */
    public void mo29270K4(ArrayList<ForwardPictureInfo> arrayList, ArrayList<Attachment> arrayList2) {
        this.f25254y.addAll(arrayList);
        this.f25256z.addAll(arrayList2);
        ArrayList<ForwardPictureInfo> arrayList3 = this.f25254y;
        if (arrayList3 == null || arrayList3.isEmpty()) {
            m29494Kb();
            return;
        }
        m29499Lb("");
        Handler handler = this.f25174G1;
        if (handler != null) {
            handler.postDelayed(new RunnableC7756o1(), 100L);
        }
    }

    /* renamed from: Kb */
    public final void m29494Kb() {
        ArrayList<Attachment> arrayList = this.f25256z;
        if (arrayList == null || arrayList.isEmpty()) {
            C7988k0 c7988k0 = this.f25226k;
            if (c7988k0 != null) {
                c7988k0.m30321o0(new C7763q0());
                return;
            }
            return;
        }
        C7988k0 c7988k02 = this.f25226k;
        if (c7988k02 != null) {
            c7988k02.m30321o0(new C7759p0());
        }
    }

    /* renamed from: Kc */
    public final void m29495Kc() {
        C7988k0 c7988k0;
        int i11 = this.f25200U;
        if ((i11 == C10883e.f36856g0 || i11 == C10883e.f36860i0) && (c7988k0 = this.f25226k) != null) {
            c7988k0.m30321o0(new C7787y());
        }
    }

    /* renamed from: Kd */
    public final void m29496Kd() {
        Bundle bundle = new Bundle();
        bundle.putString("url_append", "&isTeachingCalendar=1");
        C40307a.m163709c().mo63214a(getActivity(), this, this.f25164C, this.f25175H, bundle, 65320);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: L */
    public void mo29497L(boolean z11) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30288d0("zss_editor.setOrderedList()");
        }
    }

    /* renamed from: Lb */
    public final void m29499Lb(String str) {
        ArrayList arrayList = new ArrayList();
        if (this.f25254y != null) {
            for (int i11 = 0; i11 < this.f25254y.size(); i11++) {
                ForwardPictureInfo forwardPictureInfo = this.f25254y.get(i11);
                if (!TextUtils.isEmpty(forwardPictureInfo.getLocalPath())) {
                    String localPath = forwardPictureInfo.getLocalPath();
                    AlbumItem albumItem = new AlbumItem();
                    albumItem.setMediaPath(localPath);
                    albumItem.setUploadOriginal(false);
                    albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                    arrayList.add(albumItem);
                }
            }
        }
        if (this.f25205X) {
            this.f25226k.m30312l0().observe(this, new C7755o0(arrayList, str));
        } else if (C26117w.m106867s(str)) {
            m29511Ob(arrayList, false);
        } else {
            m29515Pb(arrayList, false, str);
        }
        this.f25254y.clear();
    }

    /* renamed from: Mc */
    public HashMap<String, String> m29504Mc() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CameraActivity.f86722A, 0);
            linkedHashMap.put("data", jSONObject.toString());
            return linkedHashMap;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return linkedHashMap;
        }
    }

    /* renamed from: Nb */
    public void m29507Nb(Uri uri, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(uri);
        m29437vc(arrayList, false).observe(this, new C7772t(z11));
    }

    /* renamed from: Nc */
    public EditorWebView m29508Nc() {
        return this.f25222i;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: O */
    public void mo29510O(int i11, String str, String str2) {
        InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
        if (interfaceC7749m2 != null) {
            interfaceC7749m2.mo29692O(i11, str, str2);
        }
    }

    /* renamed from: Od */
    public final void m29513Od() {
        Handler handler = this.f25174G1;
        if (handler != null) {
            handler.removeMessages(65368);
            this.f25174G1.sendEmptyMessageDelayed(65368, 10000L);
        }
    }

    @Override // ne.InterfaceC37920p
    /* renamed from: P2 */
    public void mo29514P2(NoteImage noteImage, long j11, long j12) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30226I2(noteImage.getCode(), j11, j12, 1);
        }
    }

    /* renamed from: Pb */
    public void m29515Pb(List<AlbumItem> list, boolean z11, String str) {
        this.f25228l.m29797t9();
        if (list == null || list.isEmpty()) {
            return;
        }
        if (z11 || list.size() > 1 || !C26117w.m106867s(str)) {
            m29503Mb(true, list, z11, str);
        } else if (list.get(0).getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
            m29503Mb(true, list, z11, str);
        } else {
            this.f25226k.m30209D0(new C7769s(list, z11, str));
        }
    }

    /* renamed from: Pc */
    public final void m29516Pc(String str, int i11) {
        this.f25161A1 = i11;
        C40307a.m163718l().mo63318c(this.f26984e, this, str, 1, i11, this.f25238q);
    }

    /* renamed from: Qb */
    public void m29519Qb() {
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("4");
        Bundle bundle = new Bundle();
        bundle.putParcelable("attachs", redPaperParam);
        bundle.putInt(C10883e.f36843a, C10883e.f36851e);
        C40307a.m163709c().mo63223j(this.f26984e, this, bundle, 65346);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: R */
    public void mo29521R(String str) {
        if (this.f25205X) {
            this.f25226k.m30312l0().observe(this, new C7706c(str));
        } else {
            m29374ae(str);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: R0 */
    public void mo29522R0(long j11) {
        this.f25183L.f26317a.setText(m29454ze(j11));
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: R5 */
    public void mo29523R5(boolean z11) {
        Handler handler = this.f25174G1;
        if (handler != null) {
            handler.post(new RunnableC7760p1(z11));
        }
    }

    /* renamed from: Rc */
    public final void m29525Rc(CreatePptActiveResponse createPptActiveResponse, List<Attachment> list, InterfaceC7757o2 interfaceC7757o2) {
        if (createPptActiveResponse == null || createPptActiveResponse.getResult() != 1) {
            if (interfaceC7757o2 != null) {
                interfaceC7757o2.mo29689a();
            }
            if (createPptActiveResponse == null || C26117w.m106867s(createPptActiveResponse.getErrorMsg())) {
                return;
            }
            C6518a.m23606k(getContext(), createPptActiveResponse.getErrorMsg()).m23623s();
            return;
        }
        if (createPptActiveResponse.getData() != null) {
            List<Attachment> message = createPptActiveResponse.getData().getMessage();
            if (message != null) {
                list.addAll(message);
            }
            m29589hd(list, interfaceC7757o2);
        }
    }

    /* renamed from: Sc */
    public final void m29529Sc(UploadAttachment uploadAttachment) {
        if (uploadAttachment == null || uploadAttachment.getAttachmentType() != 29) {
            C6518a.m23606k(this.f26984e, "无效视频文件").m23623s();
            return;
        }
        String file_path = uploadAttachment.getAttachment().getAtt_video().getFile_path();
        long fileLength = uploadAttachment.getAttachment().getAtt_video().getFileLength();
        if (!C26117w.m106867s(file_path)) {
            fileLength = C39277c.m159847b(this.f26984e, Uri.parse(file_path), 540, fileLength);
        }
        if (C33960f.m137142r(this.f26984e) || !C33960f.m137136l(this.f26984e) || fileLength <= C28841g.f108548g) {
            m29547Wc(uploadAttachment.getAttachment());
            Handler handler = this.f25174G1;
            if (handler != null) {
                handler.postDelayed(new RunnableC7740k1(uploadAttachment), 500L);
                return;
            }
            return;
        }
        String str = "正在使用非WiFi环境，将消耗" + m29465Cc(fileLength) + "流量，是否继续";
        DialogC12073b dialogC12073b = new DialogC12073b(this.f26984e);
        dialogC12073b.setCanceledOnTouchOutside(false);
        dialogC12073b.m46576p(str).m46566A(this.f26984e.getString(C8279R.string.lib_attachment_continuation), new DialogInterfaceOnClickListenerC7736j1(uploadAttachment)).m46582v(this.f26984e.getString(R.string.cancel), new DialogInterfaceOnClickListenerC7732i1()).show();
    }

    /* renamed from: Sd */
    public void m29530Sd() {
        MarkRecordView markRecordView = this.f25213b0;
        if (markRecordView != null) {
            WindowManager.LayoutParams layoutParams = this.f25192P0;
            if (layoutParams != null) {
                this.f25210Z0 = layoutParams.x;
                this.f25212a1 = layoutParams.y;
            }
            this.f25165C0.removeView(markRecordView);
            this.f25213b0 = null;
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: T */
    public void mo29531T(String str) {
        InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
        if (interfaceC7749m2 != null) {
            interfaceC7749m2.mo29693T(str);
        }
    }

    @Override // ne.InterfaceC37920p
    /* renamed from: T6 */
    public void mo29532T6(NoteImage noteImage) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30226I2(noteImage.getCode(), 0L, 1L, 1);
        }
    }

    /* renamed from: Tb */
    public final void m29533Tb(List<Attachment> list, InterfaceC7757o2 interfaceC7757o2) {
        ArrayList arrayList = new ArrayList();
        Iterator<Attachment> it = list.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            if (next.getAttachmentType() == 18 && C40307a.m163711e().mo63258g(next)) {
                arrayList.add(next);
                it.remove();
            }
        }
        m29469Dc(arrayList, list, interfaceC7757o2);
    }

    /* renamed from: Tc */
    public void m29534Tc() {
        EditorOperationBottomFragment editorOperationBottomFragment = this.f25228l;
        if (editorOperationBottomFragment != null) {
            editorOperationBottomFragment.m29797t9();
        }
    }

    /* renamed from: Td */
    public void m29535Td() {
        MarkVideoView markVideoView = this.f25215c0;
        if (markVideoView != null) {
            WindowManager.LayoutParams layoutParams = this.f25202V0;
            if (layoutParams != null) {
                this.f25214b1 = layoutParams.x;
                this.f25216c1 = layoutParams.y;
            }
            this.f25165C0.removeView(markVideoView);
            this.f25215c0 = null;
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: U1 */
    public void mo29536U1() {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30234L1();
        }
    }

    /* renamed from: Ub */
    public final void m29539Ub(Attachment attachment, UploadAttachment uploadAttachment) {
        if (attachment != null && !C26117w.m106867s(attachment.getCid())) {
            Handler handler = this.f25174G1;
            if (handler != null) {
                handler.postDelayed(new RunnableC7710d(attachment, uploadAttachment), 200L);
                return;
            }
            return;
        }
        C23913a.m97464F0();
        this.f25228l.f25494t = false;
        mo29627q0(false);
        InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
        if (interfaceC7749m2 != null) {
            interfaceC7749m2.mo29704g0(uploadAttachment);
        }
    }

    /* renamed from: Uc */
    public void mo29540Uc() {
        EditorOperationBottomFragment editorOperationBottomFragment = new EditorOperationBottomFragment();
        this.f25228l = editorOperationBottomFragment;
        editorOperationBottomFragment.m29755F9(new C7767r0());
    }

    /* renamed from: Ud */
    public void m29541Ud() {
        Handler handler;
        if (this.f25198S || (handler = this.f25174G1) == null) {
            return;
        }
        handler.postDelayed(new RunnableC7714e(), 100L);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V */
    public void mo29542V() {
        InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
        if (interfaceC7749m2 != null) {
            interfaceC7749m2.mo29694V();
        }
    }

    /* renamed from: Wb */
    public void m29546Wb() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36879s);
        bundle.putBoolean("choiceModel", true);
        C40307a.m163710d().mo63243d(getActivity(), this, bundle, 65348);
    }

    /* renamed from: Wc */
    public void m29547Wc(Attachment attachment) {
        if (this.f25200U != C10883e.f36860i0) {
            m29365Xc(attachment, false);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        m29533Tb(arrayList, null);
    }

    /* renamed from: Wd */
    public final void m29548Wd(final List<AlbumItem> list, final String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.f25205X) {
            this.f25226k.m30312l0().observe(this, new Observer() { // from class: com.chaoxing.libhtmleditor.ui.a
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CommonHtmlEditorFragment.m29410o9(this.f25907a, list, str, (String) obj);
                }
            });
        } else {
            m29515Pb(list, false, str);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: X */
    public void mo29549X(boolean z11) {
        InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
        if (interfaceC7749m2 != null) {
            interfaceC7749m2.mo29695X(z11 || this.f25228l.f25494t);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: X0 */
    public void mo29550X0() {
        if (this.f25198S) {
            return;
        }
        C8162a.m31305e(this.f25222i);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: Y1 */
    public void mo29553Y1() {
        this.f25226k.m30276Z();
    }

    /* renamed from: Yb */
    public void m29554Yb() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format("https://mobilelearn.chaoxing.com/widget/quickvote/goQVote?courseId=%s&classId=%s&hideBeginButton=1&isTeachingCalendar=1", this.f25164C, this.f25175H));
        webViewerParams.setUseClientTool(1);
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    /* renamed from: Yd */
    public void m29556Yd(int i11, boolean z11) {
        m29619od(new C7770s0(i11));
    }

    /* renamed from: Zc */
    public final void m29558Zc(List<Attachment> list, boolean z11) {
        if (this.f25200U == C10883e.f36860i0) {
            if (list == null || list.isEmpty()) {
                return;
            }
            m29533Tb(list, null);
            return;
        }
        this.f25226k.m30257S1();
        if (list != null && !list.isEmpty()) {
            for (Attachment attachment : list) {
                this.f25248v.m29274i(attachment);
                this.f25226k.m30230K0(attachment, z11);
            }
        }
        m29541Ud();
    }

    /* renamed from: ad */
    public final void m29561ad(CloudDiskFile1 cloudDiskFile1, InterfaceC7757o2 interfaceC7757o2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cloudDiskFile1);
        m29565bd(arrayList, interfaceC7757o2);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b5 */
    public void mo29563b5(String str) {
        C6518a.m23606k(this.f26984e, str).m23623s();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b9 */
    public LiveStatus mo29564b9(Attachment attachment) {
        return this.f25248v.m29273h(attachment.getCid());
    }

    /* renamed from: bd */
    public final void m29565bd(List<CloudDiskFile1> list, InterfaceC7757o2 interfaceC7757o2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList<Attachment> arrayList = new ArrayList<>();
        Iterator<CloudDiskFile1> it = list.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            Attachment attachmentMo63299k = C40307a.m163716j().mo63299k(it.next());
            if (!z11 && attachmentMo63299k.getAtt_clouddisk() != null && (C40307a.m163711e().mo63259h(attachmentMo63299k.getAtt_clouddisk()) || C40307a.m163711e().mo63267p(attachmentMo63299k.getAtt_clouddisk()))) {
                z11 = true;
            }
            arrayList.add(attachmentMo63299k);
        }
        if (z11) {
            m29632rd(this.f26984e, arrayList, interfaceC7757o2);
        } else {
            m29641tc(arrayList, null, interfaceC7757o2);
        }
    }

    /* renamed from: cd */
    public final void m29568cd(ArrayList<Group> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<Group> it = arrayList.iterator();
        while (it.hasNext()) {
            m29547Wc(C40307a.m163716j().mo63302n(it.next()));
        }
    }

    /* renamed from: ce */
    public void m29569ce(boolean z11) {
        this.f25172F1 = z11;
    }

    /* renamed from: dd */
    public final void m29571dd(NoteImage noteImage) {
        if (noteImage == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new C7766r(noteImage)).execute();
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: e0 */
    public void mo29573e0(UploadAttachment uploadAttachment) {
        if (this.f25230m == null || !C26117w.m106852d(uploadAttachment.getId(), this.f25230m.getId())) {
            return;
        }
        this.f25226k.m30232K2(uploadAttachment.getAttachment().getCid(), 0, 1, 0, uploadAttachment.getAttachment().getAtt_video() != null ? uploadAttachment.getAttachment().getAtt_video().getFileLength() : uploadAttachment.getAttachment().getAtt_voice() != null ? uploadAttachment.getAttachment().getAtt_voice().getFileLength() : 0L);
    }

    /* renamed from: ed */
    public final void m29576ed() {
        C7988k0 c7988k0;
        if (!C26117w.m106867s(this.f25160A) && (c7988k0 = this.f25226k) != null) {
            c7988k0.m30244O0(this.f25160A);
            this.f25160A = null;
        }
        ArrayList<ForwardPictureInfo> arrayList = this.f25254y;
        if (arrayList == null || arrayList.isEmpty()) {
            m29494Kb();
            return;
        }
        m29499Lb(this.f25247u1);
        Handler handler = this.f25174G1;
        if (handler != null) {
            handler.postDelayed(new RunnableC7751n0(), 100L);
        }
    }

    /* renamed from: ee */
    public void m29577ee(EditorData editorData, boolean z11) {
        this.f25230m = editorData;
        if (!C26117w.m106867s(this.f25249v1)) {
            this.f25226k.m30317m2(this.f25249v1, null);
        }
        if (this.f25200U == C10883e.f36860i0) {
            this.f25226k.m30284b2(new C7719f0());
        }
        this.f25226k.m30329q2(this.f25227k1, this.f25229l1);
        m29630qe(editorData);
        m29572de(editorData, new C7727h0(z11));
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: f0 */
    public void mo29578f0(int i11) {
        this.f25240r.setVisibility(i11);
    }

    /* renamed from: fd */
    public final void m29581fd(ArrayList<Parcelable> arrayList) {
        this.f25228l.m29797t9();
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<Parcelable> it = arrayList.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                m29547Wc(C40307a.m163716j().mo63306r((NoteBook) next));
            } else if ((next instanceof Note) || (next instanceof NoteInfo)) {
                m29547Wc(C40307a.m163716j().mo63300l(getActivity(), (Note) next, AccountManager.m97946E().m97969F()));
            }
        }
    }

    /* renamed from: fe */
    public void m29582fe(InterfaceC7745l2 interfaceC7745l2) {
        this.f25176H1 = interfaceC7745l2;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: g */
    public void mo29583g(boolean z11) {
        InterfaceC7765q2 interfaceC7765q2 = this.f25195Q1;
        if (interfaceC7765q2 != null) {
            interfaceC7765q2.mo29713g(z11);
        }
    }

    /* renamed from: gd */
    public final void m29586gd(ArrayList<NoteBook> arrayList, ArrayList<Note> arrayList2) {
        this.f25228l.m29797t9();
        if ((arrayList == null || arrayList.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty())) {
            return;
        }
        if (arrayList != null) {
            Iterator<NoteBook> it = arrayList.iterator();
            while (it.hasNext()) {
                m29547Wc(C40307a.m163716j().mo63306r(it.next()));
            }
        }
        if (arrayList2 != null) {
            Account accountM97969F = AccountManager.m97946E().m97969F();
            Iterator<Note> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                m29547Wc(C40307a.m163716j().mo63300l(getActivity(), it2.next(), accountM97969F));
            }
        }
    }

    /* renamed from: ge */
    public void m29587ge(String str, String str2, boolean z11) {
        if (this.f25226k != null) {
            if (C26117w.m106867s(str2)) {
                str2 = "";
            }
            this.f25226k.m30311k2(str, str2, z11);
        }
    }

    /* renamed from: hd */
    public final void m29589hd(List<Attachment> list, InterfaceC7757o2 interfaceC7757o2) {
        this.f25226k.m30257S1();
        Iterator<Attachment> it = list.iterator();
        while (it.hasNext()) {
            this.f25226k.m30230K0(it.next(), false);
            if (interfaceC7757o2 != null) {
                interfaceC7757o2.mo29689a();
            }
        }
        m29541Ud();
    }

    /* renamed from: he */
    public void m29590he(ArrayList<String> arrayList) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30314l2(arrayList);
        }
    }

    /* renamed from: id */
    public final void m29591id(Resource resource, InterfaceC7757o2 interfaceC7757o2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        m29596jd(arrayList, interfaceC7757o2);
    }

    /* renamed from: ie */
    public void m29592ie(InterfaceC7749m2 interfaceC7749m2) {
        this.f25232n = interfaceC7749m2;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: j3 */
    public void mo29594j3(String str) {
        Handler handler = this.f25174G1;
        if (handler != null) {
            handler.post(new RunnableC7771s1(str));
        }
    }

    /* renamed from: jc */
    public void m29595jc() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86596A0(this.f26984e, 5));
        webViewerParams.setUseClientTool(1);
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    /* renamed from: jd */
    public final void m29596jd(List<Resource> list, InterfaceC7757o2 interfaceC7757o2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = list.iterator();
        while (it.hasNext()) {
            Attachment attachmentMo63308t = C40307a.m163716j().mo63308t(it.next(), AccountManager.m97946E().m97969F());
            if (attachmentMo63308t != null) {
                arrayList.add(attachmentMo63308t);
            }
        }
        if (this.f25200U == C10883e.f36860i0) {
            m29533Tb(arrayList, interfaceC7757o2);
            return;
        }
        m29555Yc(arrayList);
        if (interfaceC7757o2 != null) {
            interfaceC7757o2.mo29689a();
        }
    }

    /* renamed from: je */
    public final void m29597je(List<AlbumItem> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (AlbumItem albumItem : list) {
            if (albumItem != null) {
                PreviewConfig config = albumItem.getConfig();
                if (config == null) {
                    config = new PreviewConfig();
                }
                config.setEdit(1);
                config.setReplace(1);
                config.setShowOpt(1);
                albumItem.setConfig(config);
            }
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: k0 */
    public void mo29599k0() {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30202A2();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: k6 */
    public void mo29600k6(String str, int i11, String str2, int i12) {
        if (!C26119y.m106919e0(this.f26984e) && System.currentTimeMillis() - this.f25253x1 >= 500) {
            this.f25193P1 = true;
            int scale = (int) (this.f25222i.getScale() * i11);
            this.f25222i.getLocationOnScreen(new int[2]);
            int iM23592a = (int) ((scale + r1[1]) - C6514d.m23592a(this.f26984e, 40.0f));
            this.f25257z1 = C40307a.m163718l().mo63317b(this.f25222i, str, str2, iM23592a < 0 ? 0 : iM23592a, true, this.f26984e, new C7777u1(i12, str2));
        }
    }

    /* renamed from: ke */
    public void m29601ke(String str, AbstractC37734d abstractC37734d) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30317m2(str, abstractC37734d);
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: l0 */
    public void mo29602l0(UploadAttachment uploadAttachment, int i11, int i12) {
        if (this.f25230m == null || !C26117w.m106852d(uploadAttachment.getId(), this.f25230m.getId())) {
            return;
        }
        m29478Fd(uploadAttachment.getAttachment().getCid(), i11, i12);
    }

    /* renamed from: le */
    public void m29606le(InterfaceC7761p2 interfaceC7761p2) {
        this.f25163B1 = interfaceC7761p2;
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        Handler handler = this.f25174G1;
        if (handler != null) {
            handler.postDelayed(new RunnableC7785x0(), 20L);
            this.f25174G1.postDelayed(new RunnableC7788y0(), 50L);
            this.f25174G1.postDelayed(new RunnableC7791z0(), 200L);
        }
    }

    /* renamed from: md */
    public final void m29608md(Object obj, InterfaceC7757o2 interfaceC7757o2) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CloudDiskFile1) {
            m29561ad((CloudDiskFile1) obj, interfaceC7757o2);
        } else if (obj instanceof Resource) {
            m29591id((Resource) obj, interfaceC7757o2);
        }
    }

    /* renamed from: me */
    public void m29609me(InterfaceC7765q2 interfaceC7765q2) {
        this.f25195Q1 = interfaceC7765q2;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: n */
    public void mo29610n() {
        EditorOperationBottomFragment editorOperationBottomFragment = this.f25228l;
        if (editorOperationBottomFragment != null) {
            editorOperationBottomFragment.m29793r9();
        }
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: n1 */
    public void mo29611n1(UploadAttachment uploadAttachment) {
        if (this.f25230m == null || !C26117w.m106852d(uploadAttachment.getId(), this.f25230m.getId())) {
            return;
        }
        long fileLength = uploadAttachment.getAttachment().getAtt_video() != null ? uploadAttachment.getAttachment().getAtt_video().getFileLength() : uploadAttachment.getAttachment().getAtt_voice() != null ? uploadAttachment.getAttachment().getAtt_voice().getFileLength() : 0L;
        if (fileLength == 0) {
            fileLength = 1;
        }
        int i11 = (int) fileLength;
        mo29602l0(uploadAttachment, i11, i11);
        Attachment attachment = uploadAttachment.getAttachment();
        if (attachment != null) {
            String strM107913D = null;
            if (attachment.getAttachmentType() == 26) {
                if (attachment.getAtt_voice() != null) {
                    attachment.getAtt_voice().setLocal_Path(null);
                }
            } else if (attachment.getAttachmentType() == 29 && attachment.getAtt_video() != null) {
                attachment.getAtt_video().setFile_path(null);
            }
            try {
                strM107913D = C41243d.m166798a().m107913D(attachment);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (C26117w.m106867s(strM107913D)) {
                return;
            }
            this.f25226k.m30248P1(strM107913D, uploadAttachment.getAttachment().getCid());
            if (uploadAttachment.getAttachment().getAttachmentType() == 29) {
                this.f25226k.m30251Q1(strM107913D, uploadAttachment.getAttachment().getCid());
            }
        }
    }

    /* renamed from: nc */
    public void m29613nc() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format("https://mobilelearn.chaoxing.com/pptSign/gotasksign?courseId=%s&classId=%s&puid=%s&source=1&showSaveBtn=0&hideBeginButton=1&isTeachingCalendar=1", this.f25164C, this.f25175H, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m29504Mc());
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    /* renamed from: nd */
    public final void m29614nd(List<Object> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f25233n1.addAll(list);
        if (this.f25233n1.size() == list.size()) {
            m29608md(this.f25233n1.remove(0), this.f25188N1);
        }
    }

    /* renamed from: ne */
    public final void m29615ne(boolean z11) {
        Handler handler;
        InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
        if (interfaceC7749m2 != null) {
            interfaceC7749m2.mo29697Z();
        }
        if (this.f25182K1 || z11) {
            if (this.f25200U == C10883e.f36860i0 && C26117w.m106867s(this.f25230m.getTitle()) && C26117w.m106867s(this.f25230m.getContent())) {
                this.f25182K1 = false;
                this.f25226k.m30332r2();
            } else if (this.f25226k != null && (handler = this.f25174G1) != null) {
                handler.postDelayed(new RunnableC7731i0(), 100L);
                this.f25174G1.postDelayed(new RunnableC7735j0(), 150L);
            }
            m29625pe();
            mo29667zd();
            this.f25182K1 = false;
        }
        Handler handler2 = this.f25174G1;
        if (handler2 != null) {
            handler2.postDelayed(new RunnableC7739k0(), 300L);
            if (!z11) {
                this.f25174G1.postDelayed(new RunnableC7743l0(), 200L);
            }
        }
        if (!z11) {
            if (this.f25239q1) {
                C7693j.m29267a().m29269c(this);
            }
            EditorOperationBottomFragment editorOperationBottomFragment = this.f25228l;
            if (editorOperationBottomFragment != null && this.f25200U == C10883e.f36854f0) {
                editorOperationBottomFragment.m29771P9();
            }
        }
        if (this.f25226k != null && this.f25200U == C10883e.f36854f0) {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (!C26117w.m106867s(puid)) {
                this.f25226k.m30355z1(this.f25175H, puid);
            }
        }
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null && this.f25237p1) {
            c7988k0.m30201A1(this.f25230m.getId(), AccountManager.m97946E().m97969F().getPuid());
        }
        this.f25248v.m29275j(this.f25230m.getAttachmentList());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: o */
    public void mo29616o() {
        if (this.f25198S) {
            m29520Qd();
        } else {
            mo29489I3();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: o1 */
    public void mo29617o1(Attachment attachment) {
        this.f25240r.setVisibility(8);
        UploadAttachment uploadAttachment = new UploadAttachment();
        uploadAttachment.setAttachment(attachment);
        uploadAttachment.setAttachmentType(26);
        uploadAttachment.setId(this.f25230m.getId());
        uploadAttachment.setFrom(C10883e.f36841Y);
        mo29627q0(false);
        if (attachment != null) {
            ArrayList<Attachment> arrayList = new ArrayList<>();
            arrayList.add(attachment);
            this.f25230m.setAttachmentList(arrayList);
            m29547Wc(attachment);
        }
        m29539Ub(attachment, uploadAttachment);
    }

    /* renamed from: od */
    public void m29619od(InterfaceC7753n2 interfaceC7753n2) {
        this.f25226k.m30271X0(new C7773t0(interfaceC7753n2));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Attachment attachmentMo63168b;
        C26119y.m106911a0(this.f26984e, this.f25222i);
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null && c7988k0.m30268W0() && (attachmentMo63168b = C40307a.m163728v().mo63168b()) != null) {
            C40307a.m163728v().mo63167a(attachmentMo63168b);
        }
        if (this.f25237p1) {
            C40307a.m163719m().release();
        }
        m29535Td();
        m29530Sd();
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f25242s = i14 - i12;
        super.onLayoutChange(view, i11, i12, i13, i14, i15, i16, i17, i18);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: p1 */
    public void mo29622p1(boolean z11) {
        InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
        if (interfaceC7749m2 != null) {
            interfaceC7749m2.mo29703f0(z11);
        }
    }

    /* renamed from: pc */
    public final void m29623pc() {
        Bundle bundle = new Bundle();
        bundle.putInt("isMirror", this.f25173G);
        C40307a.m163709c().mo63221h(getActivity(), this, this.f25164C, this.f25175H, bundle, new C7698a());
    }

    /* renamed from: pd */
    public boolean m29624pd() {
        EditorOperationBottomFragment editorOperationBottomFragment = this.f25228l;
        if (editorOperationBottomFragment == null) {
            return false;
        }
        return C26117w.m106852d(editorOperationBottomFragment.f25468S, C23913a.m97504q0());
    }

    /* renamed from: pe */
    public final void m29625pe() {
        Handler handler;
        Handler handler2;
        if (!C26117w.m106867s(this.f25221h1) && (handler2 = this.f25174G1) != null) {
            handler2.postDelayed(new RunnableC7707c0(), 50L);
        }
        if (!C26117w.m106867s(this.f25168D1) && !this.f25170E1 && (handler = this.f25174G1) != null) {
            handler.postDelayed(new RunnableC7711d0(), 50L);
        }
        if (C26117w.m106867s(this.f25241r1)) {
            return;
        }
        try {
            String strOptString = new JSONObject(this.f25241r1).optString("insertMethod");
            Handler handler3 = this.f25174G1;
            if (handler3 != null) {
                handler3.postDelayed(new RunnableC7715e0(strOptString), 50L);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: q */
    public void mo29626q() {
        InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
        if (interfaceC7749m2 != null) {
            interfaceC7749m2.mo29705q();
            C7988k0 c7988k0 = this.f25226k;
            if (c7988k0 != null) {
                c7988k0.m30306j0(new C7718f());
            }
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: q0 */
    public void mo29627q0(boolean z11) {
        Handler handler;
        if (C26119y.m106919e0(this.f26984e)) {
            return;
        }
        if (!m31661k9()) {
            m29460Ae();
        }
        this.f25183L.f26319c.setVisibility(8);
        if (!z11) {
            this.f25183L.setVisibility(8);
            this.f25183L.f26321e.m97634a();
            EditorOperationBottomFragment editorOperationBottomFragment = this.f25228l;
            if (editorOperationBottomFragment != null) {
                editorOperationBottomFragment.m29760I9(C7662R.drawable.note_richtext_pic_voice);
                return;
            }
            return;
        }
        if (this.f25183L.getVisibility() == 8 && (handler = this.f25174G1) != null) {
            handler.postDelayed(new RunnableC7704b1(), 500L);
        }
        if (C23913a.m97492h0() == null) {
            this.f25183L.setVisibility(8);
            this.f25183L.f26321e.m97634a();
            EditorOperationBottomFragment editorOperationBottomFragment2 = this.f25228l;
            if (editorOperationBottomFragment2 != null) {
                editorOperationBottomFragment2.m29760I9(C7662R.drawable.note_richtext_pic_voice);
                return;
            }
            return;
        }
        int iM97565n0 = C23913a.m97492h0().m97565n0();
        if (iM97565n0 == 1) {
            this.f25183L.f26319c.setVisibility(8);
            this.f25183L.f26321e.setVisibility(0);
        } else if (iM97565n0 == 4) {
            this.f25183L.f26319c.setVisibility(0);
            this.f25183L.f26321e.setVisibility(8);
        }
        EditorOperationBottomFragment editorOperationBottomFragment3 = this.f25228l;
        if (editorOperationBottomFragment3 != null) {
            editorOperationBottomFragment3.m29760I9(C7662R.drawable.note_richtext_pic_voice_gray);
        }
        this.f25183L.setVisibility(0);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: r1 */
    public void mo29631r1(int i11, boolean z11) {
        if (i11 == C7662R.string.attach_take_pic) {
            m29318Fe();
            return;
        }
        if (i11 == C7662R.string.attach_picture) {
            m29588hc(0);
            return;
        }
        if (i11 == C7662R.string.attach_note) {
            m29585gc();
            return;
        }
        if (i11 == C7662R.string.attach_grouplist) {
            m29570dc();
            return;
        }
        if (i11 == C7662R.string.attach_video) {
            m29628qc();
            return;
        }
        if (i11 == C7662R.string.attach_qa) {
            m29595jc();
            return;
        }
        if (i11 == C7662R.string.attach_my) {
            m29605lc();
            return;
        }
        if (i11 == C7662R.string.attach_red_packet) {
            m29519Qb();
            return;
        }
        if (i11 == C7662R.string.attach_chat_group) {
            m29546Wb();
            return;
        }
        if (i11 == C25727R.string.attach_yun_pan) {
            m29346Qc();
            return;
        }
        if (i11 == C7662R.string.attach_file) {
            m29370Zb();
            return;
        }
        if (i11 == C7662R.string.attach_live) {
            m29575ec();
            return;
        }
        if (i11 == C7662R.string.attach_location) {
            m29378be();
            return;
        }
        if (i11 == C7662R.string.attach_linker) {
            m29442we();
            return;
        }
        if (i11 == C7662R.string.attach_microcourse) {
            m29387fc();
            return;
        }
        if (i11 == C7662R.string.attach_grade) {
            m29567cc();
            return;
        }
        if (i11 == C7662R.string.attach_examination) {
            InterfaceC7765q2 interfaceC7765q2 = this.f25195Q1;
            if (interfaceC7765q2 == null || !interfaceC7765q2.mo29716j()) {
                m29377bc();
                return;
            }
            return;
        }
        if (i11 == C7662R.string.attach_vote) {
            m29554Yb();
            return;
        }
        if (i11 == C7662R.string.attach_sign_in) {
            InterfaceC7765q2 interfaceC7765q22 = this.f25195Q1;
            if (interfaceC7765q22 == null || !interfaceC7765q22.mo29714h()) {
                m29613nc();
                return;
            }
            return;
        }
        if (i11 == C7662R.string.attach_punchcard) {
            InterfaceC7765q2 interfaceC7765q23 = this.f25195Q1;
            if (interfaceC7765q23 != null) {
                interfaceC7765q23.mo29715i();
                return;
            }
            return;
        }
        if (i11 == C7662R.string.attach_preemptive_answer) {
            m29394ic();
            return;
        }
        if (i11 == C25727R.string.attach_student_feed_back) {
            m29327Id();
            return;
        }
        if (i11 == C25727R.string.att_class_task_timer) {
            m29364Xb();
            return;
        }
        if (i11 == C7662R.string.attach_sel_person) {
            m29406mc();
            return;
        }
        if (i11 == C7662R.string.attach_discuss_mission) {
            m29373ac();
            return;
        }
        if (i11 == C7662R.string.attach_vote_question) {
            m29399kc();
            return;
        }
        if (i11 == C7662R.string.attach_missions) {
            m29413oc();
            return;
        }
        if (i11 == C7662R.string.attach_select_chapter) {
            m29358Vb();
            return;
        }
        if (i11 == C7662R.string.attach_datum) {
            m29623pc();
            return;
        }
        if (i11 == C7662R.string.attach_homework) {
            m29330Jd();
            return;
        }
        if (i11 == C7662R.string.attach_white_board) {
            m29335Ld();
            return;
        }
        if (i11 == C7662R.string.attach_notice) {
            m29481Gd();
            return;
        }
        if (i11 == C7662R.string.attach_aubum) {
            m29588hc(2);
        } else if (i11 == C7662R.string.course_teach_res_lib) {
            m29487Hd();
        } else if (i11 == C7662R.string.attach_test_mission) {
            m29496Kd();
        }
    }

    /* renamed from: re */
    public final void m29633re() {
        C37267a c37267a = new C37267a();
        c37267a.mo153228a(this.f25222i, -1);
        WebSettings webSettingsMo153229b = c37267a.mo153229b();
        webSettingsMo153229b.setJavaScriptEnabled(true);
        webSettingsMo153229b.setSavePassword(false);
        webSettingsMo153229b.setAllowFileAccessFromFileURLs(false);
        webSettingsMo153229b.setDomStorageEnabled(true);
        this.f25222i.setWebChromeClient(new C7741k2(getActivity()));
        m29476Fb();
    }

    /* renamed from: sc */
    public final void m29635sc(String str, int i11) {
        this.f25255y1.setText("正在保存图片,请稍等...");
        this.f25255y1.setVisibility(0);
        C40496a.m164886b().mo31222a(new C7786x1(str)).mo31204a(this, new C7783w1(i11));
    }

    /* renamed from: sd */
    public final void m29636sd() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25246u.getLayoutParams();
        int height = this.f25244t.getHeight();
        if (this.f25246u.getHeight() < height) {
            marginLayoutParams.height = height;
        } else {
            marginLayoutParams.height = this.f25246u.getHeight();
        }
        if (this.f25228l != null && this.f25183L.getVisibility() == 0) {
            marginLayoutParams.height = (int) (marginLayoutParams.height - C6514d.m23592a(this.f26984e, 35.0f));
        }
        this.f25246u.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: se */
    public final void m29637se(int i11) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24883z(C7662R.string.richtext_delete_image_tip).m24867L(C25727R.string.ok_button, new DialogInterfaceOnClickListenerC7780v1(i11)).m24862G(R.string.cancel, null).show();
        customerDialog.setCanceledOnTouchOutside(true);
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: t1 */
    public void mo29639t1(UploadAttachment uploadAttachment) {
        if (this.f25230m == null || !C26117w.m106852d(uploadAttachment.getId(), this.f25230m.getId())) {
            return;
        }
        this.f25226k.m30232K2(uploadAttachment.getAttachment().getCid(), 0, 1, 2, uploadAttachment.getAttachment().getAtt_video() != null ? uploadAttachment.getAttachment().getAtt_video().getFileLength() : uploadAttachment.getAttachment().getAtt_voice() != null ? uploadAttachment.getAttachment().getAtt_voice().getFileLength() : 0L);
    }

    /* renamed from: tc */
    public final void m29641tc(ArrayList<Attachment> arrayList, String str, InterfaceC7757o2 interfaceC7757o2) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (this.f25200U == C10883e.f36860i0) {
            m29533Tb(arrayList, interfaceC7757o2);
        } else {
            C40496a.m164886b().mo31222a(new C7699a0(arrayList, interfaceC7757o2, str)).execute();
        }
    }

    /* renamed from: td */
    public final void m29642td() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f25194Q.getLayoutParams();
        layoutParams.height = this.f25194Q.getHeight();
        layoutParams.weight = 0.0f;
        this.f25194Q.setLayoutParams(layoutParams);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: u */
    public void mo29643u(int i11) {
        this.f25226k.m30351y0(new C7726h(i11));
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: u0 */
    public void mo29644u0() {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30295f1();
        }
        InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
        if (interfaceC7749m2 != null) {
            interfaceC7749m2.mo29691K();
        }
        this.f25183L.setRecordStatus(1001);
        m29660yc();
        mo29627q0(true);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: u3 */
    public void mo29645u3(String str) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(str);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setCanLandscape(false);
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63345a(this.f26984e, this, bundle, 0);
    }

    /* renamed from: ud */
    public void m29648ud(String str) {
        if (this.f25226k == null || C23913a.m97492h0() == null || C23913a.m97492h0().m97565n0() != 1) {
            return;
        }
        this.f25226k.m30283b1(str, C23913a.m97492h0().m97553f0() / 1000);
    }

    /* renamed from: ue */
    public void m29649ue(int i11, List<String> list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < list.size(); i12++) {
            String str = list.get(i12);
            AlbumItem albumItem = new AlbumItem();
            albumItem.setMediaUrl(str);
            albumItem.setMediaPath("");
            if (TextUtils.isEmpty("")) {
                albumItem.setFromServer(true);
            }
            albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
            albumItem.setUploadOriginal(true);
            arrayList.add(albumItem);
        }
        if (i11 < 0) {
            i11 = 0;
        }
        m29597je(arrayList);
        Bundle bundle = new Bundle();
        bundle.putSerializable(C41240a.f149751n, arrayList);
        bundle.putInt("position", i11);
        bundle.putInt(C10883e.f36843a, C10883e.f36841Y);
        bundle.putInt("previewMode", 1);
        C40307a.m163718l().mo63316a(this.f26984e, this, bundle, 65315);
        C8162a.m31301a(getActivity().getCurrentFocus());
    }

    @Override // ne.InterfaceC37924t
    /* renamed from: v1 */
    public void mo29650v1(UploadAttachment uploadAttachment) {
        if (this.f25230m == null || !C26117w.m106852d(uploadAttachment.getId(), this.f25230m.getId())) {
            return;
        }
        long fileLength = uploadAttachment.getAttachment().getAtt_video() != null ? uploadAttachment.getAttachment().getAtt_video().getFileLength() : uploadAttachment.getAttachment().getAtt_voice() != null ? uploadAttachment.getAttachment().getAtt_voice().getFileLength() : 0L;
        if (fileLength == 0) {
            fileLength = 1;
        }
        mo29602l0(uploadAttachment, 0, (int) fileLength);
    }

    /* renamed from: vd */
    public void m29651vd(Attachment attachment, double d11) {
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30240N0(attachment, d11);
        }
    }

    /* renamed from: ve */
    public void m29652ve() {
        if (C26119y.m106919e0(this.f26984e)) {
            return;
        }
        MarkVideoView markVideoView = this.f25215c0;
        if (markVideoView == null || !markVideoView.isShown()) {
            MarkVideoView markVideoView2 = new MarkVideoView(this.f26984e);
            this.f25215c0 = markVideoView2;
            markVideoView2.setOnClickListener(new ViewOnClickListenerC7729h2());
            if (this.f25165C0 == null) {
                this.f25165C0 = (WindowManager) this.f26984e.getSystemService("window");
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.f25202V0 = layoutParams;
            layoutParams.type = 1000;
            layoutParams.format = 1;
            layoutParams.flags = 40;
            layoutParams.gravity = 51;
            if (this.f25214b1 < 0 && this.f25216c1 < 0) {
                this.f25214b1 = (int) (C6515e.m23596a(this.f26984e).getWidth() - C6514d.m23592a(this.f26984e, 73.0f));
                this.f25206X0.getLocationOnScreen(new int[2]);
                this.f25216c1 = (int) (r0[1] + C6514d.m23592a(this.f26984e, 25.0f));
            }
            WindowManager.LayoutParams layoutParams2 = this.f25202V0;
            layoutParams2.x = this.f25214b1;
            layoutParams2.y = this.f25216c1;
            layoutParams2.width = (int) C6514d.m23592a(this.f26984e, 55.0f);
            this.f25202V0.height = (int) C6514d.m23592a(this.f26984e, 55.0f);
            this.f25215c0.setWindowManagerParams(this.f25202V0);
            this.f25165C0.addView(this.f25215c0, this.f25202V0);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: w */
    public void mo29653w(byte[] bArr, double d11) {
        this.f25183L.setVisibility(0);
        this.f25183L.f26321e.m97636c(d11);
        if (bArr.length > 0 && this.f25198S) {
            C8186j.m31385a().m31389e(bArr);
        }
    }

    /* renamed from: wd */
    public final void m29655wd(Attachment attachment, String str) {
        String string;
        String str2;
        if (attachment == null) {
            return;
        }
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 26) {
            str2 = attachment.getAtt_voice().getTitleEdited() != 0 ? str : "";
            string = getString(C25727R.string.voiceattachment_update_title);
        } else if (attachmentType == 29) {
            str2 = attachment.getAtt_video().getTitleEdited() != 0 ? str : "";
            string = getString(C25727R.string.videoattachment_update_title);
        } else {
            string = null;
            str2 = str;
        }
        if (this.f25252x == null) {
            this.f25252x = new CustomerDialog(getContext());
        }
        this.f25252x.m24882y(false);
        this.f25252x.m24879v(string).m24880w(str2).m24867L(C25727R.string.ok_button, new DialogInterfaceOnClickListenerC7709c2(str, attachment)).m24862G(R.string.cancel, new DialogInterfaceOnClickListenerC7705b2());
        if (attachmentType == 26) {
            if (attachment.getAtt_voice().getTitleEdited() == 0) {
                this.f25252x.m24872n().setClickable(false);
                this.f25252x.m24872n().setTextColor(getResources().getColor(C25727R.color.normal_gray));
            }
        } else if (attachmentType == 29 && attachment.getAtt_video().getTitleEdited() == 0) {
            this.f25252x.m24872n().setClickable(false);
            this.f25252x.m24872n().setTextColor(getResources().getColor(C25727R.color.normal_gray));
        }
        this.f25252x.m24874p().addTextChangedListener(new C7713d2());
        this.f25252x.show();
        Handler handler = this.f25174G1;
        if (handler != null) {
            handler.postDelayed(new RunnableC7717e2(), 200L);
        }
    }

    /* renamed from: xc */
    public final void m29656xc(Attachment attachment, long j11, String str) {
        Attachment attachment2 = new Attachment();
        attachment2.setAttachmentType(29);
        AttVideo attVideo = new AttVideo();
        AttCloudDiskFile att_clouddisk = attachment.getAtt_clouddisk();
        attVideo.setResid(att_clouddisk.getResid());
        attVideo.setObjectId2(att_clouddisk.getFileId());
        attVideo.setFileTitle(att_clouddisk.getName());
        attVideo.setType(att_clouddisk.getSuffix());
        if (!C26117w.m106867s(att_clouddisk.getSize())) {
            attVideo.setFileLength(Long.parseLong(att_clouddisk.getSize()));
        }
        attVideo.setCoverUrl(str);
        attVideo.setVideoLength(j11);
        attachment2.setAtt_video(attVideo);
        m29547Wc(attachment2);
    }

    /* renamed from: yc */
    public void m29660yc() {
        Handler handler;
        if (this.f25235o1 || C23913a.m97492h0() == null || C23913a.m97492h0().m97565n0() != 1 || !C26117w.m106852d(this.f25228l.f25468S, C23913a.m97504q0()) || (handler = this.f25174G1) == null) {
            return;
        }
        handler.postDelayed(new RunnableC7725g2(), 500L);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: z */
    public void mo29663z(Attachment attachment) {
        InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
        if (interfaceC7749m2 != null) {
            interfaceC7749m2.mo29706z(attachment);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z4 */
    public void mo29665z4(Attachment attachment) {
        Handler handler;
        if (attachment == null || (handler = this.f25174G1) == null) {
            return;
        }
        handler.post(new RunnableC7764q1(attachment));
    }

    /* renamed from: Cd */
    private void m29306Cd(AlbumResult albumResult) {
        m29437vc(albumResult.getSelectedList(), albumResult.isChooseOriginal()).observe(this, new C7758p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: De */
    public void m29312De() {
        C7988k0 c7988k0;
        if (isResumed()) {
            if (C40307a.m163728v().mo63169c()) {
                String str = this.f25162B;
                if (str != null) {
                    C7988k0 c7988k02 = this.f25226k;
                    if (c7988k02 != null) {
                        c7988k02.m30264V(str);
                        this.f25226k.m30246P(this.f25162B);
                    }
                    this.f25162B = null;
                    return;
                }
                return;
            }
            Attachment attachmentMo63168b = C40307a.m163728v().mo63168b();
            if (attachmentMo63168b == null) {
                return;
            }
            String cid = attachmentMo63168b.getCid();
            if (C40307a.m163728v().mo63173g(attachmentMo63168b) == 1) {
                if (!C26117w.m106867s(this.f25162B) && !C26117w.m106852d(this.f25162B, cid) && (c7988k0 = this.f25226k) != null) {
                    c7988k0.m30264V(this.f25162B);
                    this.f25226k.m30246P(this.f25162B);
                }
                C7988k0 c7988k03 = this.f25226k;
                if (c7988k03 != null) {
                    c7988k03.m30216F1(cid);
                }
                this.f25162B = cid;
                return;
            }
            C7988k0 c7988k04 = this.f25226k;
            if (c7988k04 != null) {
                c7988k04.m30264V(cid);
                this.f25226k.m30246P(cid);
            }
            this.f25162B = null;
        }
    }

    /* renamed from: Fe */
    private void m29318Fe() {
        C8162a.m31301a(getActivity().getCurrentFocus());
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(9);
        c13697b.m52642q(true);
        if (C40307a.m163710d().mo63242c()) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        c13697b.m52629d(2);
        c13697b.m52635j(1);
        c13697b.m52639n(JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_MULTI_IMAGES.ordinal());
        C40307a.m163709c().mo63233t(this.f26984e, this, c13697b.m52626a(), 62241);
    }

    /* renamed from: Qc */
    private void m29346Qc() {
        C40307a.m163709c().mo63226m(this, new C7742l());
    }

    /* renamed from: Rd */
    private void m29349Rd() {
        C6335d.m22919d().m23008u().mo22907e(getClass().getSimpleName(), "---reloadWebView()---webview被销毁后重新加载");
        this.f25222i = new EditorWebView(getContext());
        EditorWebView editorWebView = new EditorWebView(getContext());
        this.f25194Q.removeView(this.f25222i);
        this.f25194Q.addView(editorWebView, 0, new RelativeLayout.LayoutParams(-1, -1));
        this.f25222i = editorWebView;
        editorWebView.setOnTouchListener(new ViewOnTouchListenerC7716e1());
        m29633re();
        C7997n0 c7997n0 = new C7997n0(requireActivity(), "javaJs");
        this.f25185M = c7997n0;
        this.f25222i.addJavascriptInterface(c7997n0, "javaJs");
        C7988k0 c7988k0 = new C7988k0(this.f25222i, m22178i9());
        this.f25226k = c7988k0;
        c7988k0.m30341u2();
        this.f25226k.m30305i2(this);
        this.f25226k.m30302h2(true);
        this.f25185M.m30390c(this.f25226k);
        this.f25226k.m30287c2(this.f25175H);
        this.f25226k.m30296f2(this.f25164C);
        this.f25226k.m30344v2(this.f25169E);
        this.f25226k.m30299g2(this.f25166C1);
        m29528Sb();
        this.f25222i.setWebViewClient(new C7720f1());
        EditorWebView editorWebView2 = this.f25222i;
        String strMo29480Gc = mo29480Gc();
        if (!C0264s.m968a(editorWebView2)) {
            editorWebView2.loadUrl(strMo29480Gc);
        } else {
            NBSWebLoadInstrument.loadUrl((View) editorWebView2, strMo29480Gc);
        }
        Group group = this.f25251w1;
        if (group != null) {
            int prohibitTopicPasting = group.getProhibitTopicPasting();
            EditorWebView editorWebView3 = this.f25222i;
            if (editorWebView3 != null) {
                editorWebView3.setProhibitTopicPasting(prohibitTopicPasting);
                this.f25222i.setUserRole(this.f25171F);
            }
        }
    }

    /* renamed from: Zb */
    private void m29370Zb() {
        C40307a.m163709c().mo63217d(this.f26984e, this, this.f25222i.getRootView(), 62247, 62245);
    }

    /* renamed from: be */
    private void m29378be() {
        C40307a.m163709c().mo63219f(this.f26984e, this, null, 65360);
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m29410o9(CommonHtmlEditorFragment commonHtmlEditorFragment, List list, String str, String str2) {
        int size;
        commonHtmlEditorFragment.getClass();
        if (C26117w.m106867s(str2)) {
            return;
        }
        ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(str2, commonHtmlEditorFragment.new C7762q().m2969g());
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            AlbumItem albumItem = (AlbumItem) it.next();
            if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
                arrayList2.add(albumItem);
            } else {
                if (size + i11 < f25066A2) {
                    arrayList2.add(albumItem);
                }
                i11++;
            }
        }
        if (size + i11 > f25066A2) {
            C6518a.m23605j(commonHtmlEditorFragment.getContext(), C7662R.string.choose_pic_max_count_tip).m23623s();
            commonHtmlEditorFragment.m29515Pb(arrayList2, false, str);
        } else {
            commonHtmlEditorFragment.m29515Pb(arrayList2, false, str);
        }
    }

    /* renamed from: we */
    private void m29442we() {
        C40307a.m163709c().mo63220g(this.f26984e, this, null, f25079G3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zc */
    public void m29453zc(int i11, boolean z11) {
        String strM29176o;
        C7687d c7687dM29162c = C7687d.m29162c(getContext());
        if (c7687dM29162c.m29166e() == null) {
            this.f25226k.m30276Z();
            return;
        }
        if (i11 == C7662R.string.note_richtext_bold) {
            strM29176o = c7687dM29162c.m29168g(!r1.isBold());
        } else if (i11 == C7662R.string.note_richtext_underline) {
            strM29176o = c7687dM29162c.m29177p(!r1.isUnderline());
        } else if (i11 == C7662R.string.note_richtext_italic) {
            strM29176o = c7687dM29162c.m29172k(!r1.isItalic());
        } else if (i11 == C7662R.string.note_richtext_line_middleline) {
            strM29176o = c7687dM29162c.m29175n(!r1.isStrikeThrough());
        } else if (i11 == C7662R.string.note_richtext_highlight) {
            strM29176o = c7687dM29162c.m29171j(!r1.isHighlight());
        } else {
            if (i11 == C7662R.string.note_richtext_checkbox) {
                this.f25226k.m30288d0("zss_editor.todo()");
            } else if (i11 == C7662R.string.note_richtext_toleft) {
                c7687dM29162c.m29173l(0);
                this.f25226k.m30288d0("zss_editor.setJustifyLeft()");
            } else if (i11 == C7662R.string.note_richtext_middle) {
                c7687dM29162c.m29173l(1);
                this.f25226k.m30288d0("zss_editor.setJustifyCenter()");
            } else if (i11 == C7662R.string.note_richtext_toright) {
                c7687dM29162c.m29173l(2);
                this.f25226k.m30288d0("zss_editor.setJustifyRight()");
            } else if (i11 == C7662R.string.note_richtext_line_toright) {
                this.f25226k.m30288d0("zss_editor.setIndent()");
            } else if (i11 == C7662R.string.note_richtext_line_toleft) {
                this.f25226k.m30288d0("zss_editor.setOutdent()");
            } else if (i11 == C7662R.string.note_richtext_font_a1) {
                strM29176o = c7687dM29162c.m29170i(0);
            } else if (i11 == C7662R.string.note_richtext_font_a2) {
                strM29176o = c7687dM29162c.m29170i(1);
            } else if (i11 == C7662R.string.note_richtext_font_a3) {
                strM29176o = c7687dM29162c.m29170i(2);
            } else if (i11 == C7662R.string.note_richtext_font_a4) {
                strM29176o = c7687dM29162c.m29170i(3);
            } else if (i11 == C7662R.string.note_richtext_red) {
                strM29176o = c7687dM29162c.m29176o(1);
            } else if (i11 == C7662R.string.note_richtext_yellow) {
                strM29176o = c7687dM29162c.m29176o(2);
            } else if (i11 == C7662R.string.note_richtext_green) {
                strM29176o = c7687dM29162c.m29176o(3);
            } else if (i11 == C7662R.string.note_richtext_purple) {
                strM29176o = c7687dM29162c.m29176o(4);
            } else if (i11 == C7662R.string.note_richtext_gray) {
                strM29176o = c7687dM29162c.m29176o(5);
            } else if (i11 == C7662R.string.note_richtext_black) {
                strM29176o = c7687dM29162c.m29176o(0);
            } else if (i11 == C7662R.string.note_richtext_redo) {
                this.f25226k.m30234L1();
            } else if (i11 == C7662R.string.note_richtext_undo) {
                this.f25226k.m30202A2();
            } else if (i11 == C7662R.string.note_richtext_no_order) {
                mo29483H(true);
            }
            strM29176o = null;
        }
        if (z11 && !C26117w.m106867s(strM29176o)) {
            this.f25226k.m30288d0(strM29176o);
        }
        EditorOperationBottomFragment editorOperationBottomFragment = this.f25228l;
        if (editorOperationBottomFragment != null) {
            editorOperationBottomFragment.m29774R9();
        }
    }

    /* renamed from: ze */
    private String m29454ze(long j11) {
        if (j11 >= 3600000) {
            this.f25187N.applyPattern("H:mm:ss");
            return this.f25187N.format(Long.valueOf(j11));
        }
        this.f25187N.applyPattern("mm:ss");
        return this.f25187N.format(Long.valueOf(j11));
    }

    /* renamed from: Bc */
    public final void m29462Bc() {
        List<String> listM29165d = C7687d.m29162c(getContext()).m29165d();
        if (listM29165d != null && !listM29165d.isEmpty()) {
            C40496a.m164886b().mo31222a(new C7700a1(listM29165d)).execute();
            C7687d.m29162c(getContext()).m29174m(null);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: D */
    public void mo29466D() {
        if (!m31661k9()) {
            EditorOperationBottomFragment editorOperationBottomFragment = this.f25228l;
            if (editorOperationBottomFragment.f25490p == 0) {
                editorOperationBottomFragment.m29746A9(false);
                m29513Od();
                return;
            }
        }
        this.f25228l.m29746A9(true);
    }

    @Override // ne.InterfaceC37920p
    /* renamed from: D6 */
    public void mo29468D6(NoteImage noteImage, String str) {
        if (!C26117w.m106867s(str) && !C26117w.m106867s(noteImage.getCode())) {
            m29471Ed(noteImage, str);
            C7988k0 c7988k0 = this.f25226k;
            if (c7988k0 != null) {
                c7988k0.m30223H2(str, noteImage.getCode());
            }
        }
    }

    /* renamed from: Dc */
    public final void m29469Dc(List<Attachment> list, List<Attachment> list2, InterfaceC7757o2 interfaceC7757o2) {
        String str;
        String str2;
        if (!list.isEmpty()) {
            String strM107913D = C41243d.m166798a().m107913D(C40307a.m163711e().mo63253b(list));
            HashMap map = new HashMap();
            if (C26117w.m106867s(this.f25164C)) {
                str = "";
            } else {
                str = this.f25164C;
            }
            map.put("courseId", str);
            if (C26117w.m106867s(this.f25175H)) {
                str2 = "";
            } else {
                str2 = this.f25175H;
            }
            map.put("classId", str2);
            map.put("pptData", strM107913D);
            map.put("fid", AccountManager.m97946E().m97969F().getFid());
            map.put("parentFolderId", this.f25177I + "");
            map.put("isTeachingCalendar", "1");
            map.put("hiddenTeachPlan", "1");
            C38979a.m158959d().m158962c(map).observe(this, new C7784x(list2, interfaceC7757o2));
            return;
        }
        m29589hd(list2, interfaceC7757o2);
    }

    /* renamed from: Ed */
    public void m29471Ed(NoteImage noteImage, String str) {
        if (!C26117w.m106867s(str) && !C26117w.m106867s(noteImage.getCode())) {
            C40496a.m164886b().mo31222a(new C7748m1(noteImage, str)).execute();
        }
    }

    /* renamed from: Ee */
    public final void m29472Ee() {
        C8186j.m31385a().m31388d();
    }

    /* renamed from: Gd */
    public final void m29481Gd() {
        C40307a.m163709c().mo63225l(getActivity(), this, this.f25164C, this.f25175H);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: I */
    public void mo29488I(boolean z11) {
        C26119y.m106911a0(getActivity(), this.f25222i);
        if (m31661k9() && !z11) {
            m29642td();
            new AsyncTaskC7722g().executeOnExecutor(f25108a2, new Void[0]);
        }
    }

    @Override // com.chaoxing.record.view.RecordRecognizeView.InterfaceC23931b
    /* renamed from: I3 */
    public void mo29489I3() {
        EditorOperationBottomFragment editorOperationBottomFragment;
        if (C23913a.m97492h0() != null && (editorOperationBottomFragment = this.f25228l) != null && !C26117w.m106852d(editorOperationBottomFragment.f25468S, C23913a.m97504q0())) {
            C6518a.m23606k(this.f26984e, "有其他录音正在进行").m23623s();
        } else if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            m29657xe(1);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: J8 */
    public void mo29491J8(List<String> list, int i11) {
        m29649ue(i11, list);
    }

    /* renamed from: Jb */
    public final void m29492Jb() {
        m29576ed();
        Attachment attachment = this.f25181K;
        if (attachment != null && attachment.getAttachmentType() == 26) {
            this.f25181K.getCid();
            this.f25226k.m30230K0(this.f25181K, false);
            UploadAttachment uploadAttachmentM29423rc = m29423rc(this.f25181K);
            Handler handler = this.f25174G1;
            if (handler != null) {
                handler.postDelayed(new RunnableC7747m0(uploadAttachmentM29423rc), 500L);
            }
        }
    }

    /* renamed from: Jc */
    public final void m29493Jc() {
        C40307a.m163722p().mo63336e(this.f26984e, 1080, this.f25230m.getId(), 1, new C7701a2());
    }

    /* renamed from: Lc */
    public final void m29500Lc(String str) {
        if (C26117w.m106867s(str)) {
            return;
        }
        C7692i.m29265a(this.f26984e, str, new C7790z());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: M */
    public void mo29501M() {
        if (m31661k9()) {
            FragmentActivity fragmentActivity = this.f26984e;
            if (fragmentActivity != null && fragmentActivity.getCurrentFocus() == null) {
                this.f25222i.requestFocus();
            }
            FragmentActivity fragmentActivity2 = this.f26984e;
            if (fragmentActivity2 != null) {
                C8162a.m31301a(fragmentActivity2.getCurrentFocus());
                return;
            }
            return;
        }
        EditorOperationBottomFragment editorOperationBottomFragment = this.f25228l;
        if (editorOperationBottomFragment.f25490p == 0) {
            C8162a.m31305e(this.f25222i);
        } else {
            editorOperationBottomFragment.m29797t9();
            this.f25228l.m29804w9(false);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: M2 */
    public void mo29502M2(Attachment attachment, String str) {
        m29655wd(attachment, str);
    }

    /* renamed from: Mb */
    public final void m29503Mb(boolean z11, List<AlbumItem> list, boolean z12, String str) {
        C40496a.m164886b().mo31222a(new C7781w(list)).mo31204a(this, new C7775u(z12, z11, str));
    }

    /* renamed from: Md */
    public final NoteImage m29505Md(AlbumItem albumItem) {
        Uri uriFromFile;
        String strM91531f;
        String mediaPath = albumItem.getMediaPath();
        if (!C26117w.m106867s(mediaPath)) {
            File file = new File(mediaPath);
            if (file.exists()) {
                uriFromFile = Uri.fromFile(file);
            } else {
                uriFromFile = Uri.parse(mediaPath);
            }
            UriFile uriFileMo22838a = UriFile.factory().mo22838a(getContext(), uriFromFile);
            if (uriFileMo22838a == null) {
                return null;
            }
            if (albumItem.isUploadOriginal() || uriFileMo22838a.length() < 204800) {
                strM91531f = C22800w.m91531f(getContext(), uriFileMo22838a);
            } else {
                strM91531f = C22800w.m91527b(getContext(), uriFileMo22838a);
            }
            if (C33960f.m137139o(strM91531f)) {
                NoteImage noteImageM163669p = C40302u.m163653k(getContext()).m163669p(strM91531f);
                File file2 = new File(Uri.parse(strM91531f).toString());
                if (noteImageM163669p == null) {
                    noteImageM163669p = new NoteImage();
                    noteImageM163669p.setCode(UUID.randomUUID().toString());
                    noteImageM163669p.setLocalPath(strM91531f);
                    C40302u.m163653k(getContext()).m163676y(noteImageM163669p);
                }
                if ((noteImageM163669p.getWidth() == 0 || noteImageM163669p.getHeight() == 0) && file2.isFile()) {
                    int[] iArrM91549n = C22802x.m91549n(strM91531f);
                    noteImageM163669p.setWidth(iArrM91549n[0]);
                    noteImageM163669p.setHeight(iArrM91549n[1]);
                    C40302u.m163653k(getContext()).m163676y(noteImageM163669p);
                }
                return noteImageM163669p;
            }
        } else if (C33960f.m137139o(albumItem.getMediaUrl())) {
            NoteImage noteImageM163671r = C40302u.m163653k(getContext()).m163671r(albumItem.getMediaUrl());
            if (noteImageM163671r == null) {
                NoteImage noteImage = new NoteImage();
                noteImage.setCode(UUID.randomUUID().toString());
                noteImage.setImgUrl(albumItem.getMediaUrl());
                noteImage.setWidth(albumItem.getWidth());
                noteImage.setHeight(albumItem.getHeight());
                C40302u.m163653k(getContext()).m163676y(noteImage);
                return noteImage;
            }
            return noteImageM163671r;
        }
        return null;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: N2 */
    public void mo29506N2() {
        m29493Jc();
    }

    /* renamed from: Nd */
    public final UploadAttachment m29509Nd(AlbumItem albumItem) {
        Uri uriFromFile;
        String mediaPath = albumItem.getMediaPath();
        if (C26117w.m106867s(mediaPath)) {
            return null;
        }
        File file = new File(mediaPath);
        if (file.exists()) {
            uriFromFile = Uri.fromFile(file);
        } else {
            uriFromFile = Uri.parse(mediaPath);
        }
        UriFile uriFileMo22838a = UriFile.factory().mo22838a(getContext(), uriFromFile);
        if (uriFileMo22838a == null) {
            return null;
        }
        return C39277c.m159848c(getContext(), uriFileMo22838a, this.f25230m.getId(), C10883e.f36841Y);
    }

    /* renamed from: Oc */
    public final void m29512Oc(String str, int i11) {
        if (!C26117w.m106867s(str)) {
            if (str.startsWith("http")) {
                m29629qd(str, i11);
                return;
            }
            if (!str.startsWith("file") && !str.startsWith("/")) {
                if (str.contains("base64")) {
                    m29635sc(str, i11);
                    return;
                }
                return;
            }
            m29516Pc(str, i11);
        }
    }

    /* renamed from: Rb */
    public long m29524Rb(List<AlbumItem> list, int i11) {
        long jM5384c = 0;
        for (AlbumItem albumItem : list) {
            if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal()) {
                try {
                    jM5384c += C3168a.m5384c(getContext().getApplicationContext(), Uri.parse(albumItem.getMediaPath()), i11);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
        return jM5384c;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: S7 */
    public void mo29527S7(List<String> list, int i11, int[] iArr) {
        m29649ue(i11, list);
    }

    /* renamed from: Sb */
    public void m29528Sb() {
        if (C23913a.m97492h0() != null && !C26117w.m106867s(C23913a.m97494i0()) && C26117w.m106852d(C23913a.m97494i0(), this.f25230m.getId())) {
            this.f25183L.setVisibility(0);
            this.f25183L.f26317a.setText(m29454ze(C23913a.m97492h0().m97553f0()));
            if (C23913a.m97492h0().m97565n0() == 1) {
                this.f25183L.setRecordStatus(1001);
                return;
            } else {
                if (C23913a.m97492h0().m97565n0() == 4) {
                    this.f25183L.m30952b();
                    return;
                }
                return;
            }
        }
        this.f25183L.setVisibility(8);
    }

    /* renamed from: Vd */
    public void m29545Vd(EditorData editorData) {
        this.f25230m = (EditorData) C22765e0.m91329a(editorData);
        f25110b2 = editorData.getId();
        this.f25208Y0 = false;
        C7988k0 c7988k0 = this.f25226k;
        if (c7988k0 != null) {
            c7988k0.m30293e2();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: a6 */
    public void mo29560a6() {
        if (isResumed()) {
            m29541Ud();
        }
    }

    /* renamed from: cc */
    public void m29567cc() {
        C40307a.m163709c().mo63236w(getActivity(), this, this.f25164C, this.f25175H, null, 65320);
    }

    /* renamed from: dc */
    public void m29570dc() {
        C40307a.m163709c().mo63231r(this.f26984e, this.f25186M1);
    }

    /* renamed from: de */
    public final void m29572de(EditorData editorData, ValueCallback<String> valueCallback) {
        String strReplaceAll;
        String strM107913D = "";
        if (C26117w.m106865q(editorData.getContent())) {
            strReplaceAll = "";
        } else {
            strReplaceAll = editorData.getContent().replaceAll("\\\\n", " ").replaceAll("\n", " ").replaceAll("\\\\r", " ").replaceAll(C3046g.f3414d, " ").replaceAll("\\&quot;", "\\\\&quot;").replaceAll("'", "&apos;");
        }
        List<? extends TopicImage> list = this.f25250w;
        if (list != null && !list.isEmpty()) {
            try {
                strM107913D = C41243d.m166798a().m107913D(this.f25250w);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (C26117w.m106867s(strReplaceAll) && C26117w.m106867s(this.f25201V)) {
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
                return;
            }
            return;
        }
        this.f25226k.m30290d2(strReplaceAll, strM107913D, this.f25201V, valueCallback);
    }

    @Override // com.chaoxing.libhtmleditor.manager.C7694k.a
    /* renamed from: e8 */
    public void mo29277e8(String str, LiveStatus liveStatus) {
        String strM107913D;
        try {
            strM107913D = C41243d.m166798a().m107913D(liveStatus);
        } catch (Exception e11) {
            e11.printStackTrace();
            strM107913D = "";
        }
        if (!C26117w.m106867s(strM107913D)) {
            this.f25226k.m30229J2(str, strM107913D);
        }
    }

    /* renamed from: ec */
    public void m29575ec() {
        if (C40307a.m163720n().mo63327d(true)) {
            return;
        }
        if (C40307a.m163710d().mo63242c()) {
            C6518a.m23606k(getContext(), "正在语音通话，请稍后再试").m23623s();
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87331y0(this.f26984e, 2));
        webViewerParams.setUseClientTool(1);
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    @Subscribe
    public void existCopy(C32608f c32608f) {
        if (isResumed()) {
            m29541Ud();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: g2 */
    public void mo29584g2(List<String> list, int i11) {
        m29649ue(i11, list);
    }

    /* renamed from: gc */
    public void m29585gc() {
        C40307a.m163709c().mo63232s(this.f26984e, this, 65318, 65317, null, 0, 0);
    }

    /* renamed from: hc */
    public void m29588hc(int i11) {
        AlbumSelector.C7438b c7438bM27606i = AlbumSelector.m27593c().m27601d(i11).m27604g(20).m27605h(true).m27608k(VideoConfig.create(true).setMaxLimitSize(1073741824L)).m27606i(AlbumSelector.UriMode.MEDIA);
        if (this.f25205X && i11 == 2) {
            c7438bM27606i.m27602e(f25066A2 - this.f25207Y);
            c7438bM27606i.m27600c(new C37735e());
        }
        c7438bM27606i.m27610m(this, 62242);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m, com.chaoxing.record.view.RecordRecognizeView.InterfaceC23931b
    /* renamed from: k */
    public void mo29598k() {
        m29648ud(C23913a.m97488e0());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: l4 */
    public void mo29603l4(String str) {
        int iM97553f0;
        if (!C26117w.m106867s(str) && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1 && C26117w.m106852d(this.f25228l.f25468S, C23913a.m97504q0())) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("cover");
                jSONObject.optInt("classId");
                jSONObject.optString("name");
                int iOptInt = jSONObject.optInt("page");
                jSONObject.optString("suffix");
                jSONObject.optString("objectId");
                String strM97488e0 = C23913a.m97488e0();
                if (C23913a.m97492h0() != null) {
                    iM97553f0 = (int) (C23913a.m97492h0().m97553f0() / 1000);
                } else {
                    iM97553f0 = 0;
                }
                Handler handler = this.f25174G1;
                if (handler != null) {
                    handler.post(new RunnableC7768r1(strM97488e0, iM97553f0, strOptString, iOptInt));
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: l9 */
    public void mo29604l9() {
        super.mo29604l9();
        InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
        if (interfaceC7749m2 != null) {
            interfaceC7749m2.mo29701d0();
        }
        this.f25228l.m29804w9(false);
        m29513Od();
        Handler handler = this.f25174G1;
        if (handler != null) {
            handler.postDelayed(new RunnableC7782w0(), 300L);
        }
    }

    /* renamed from: lc */
    public void m29605lc() {
        C40307a.m163709c().mo63230q(this.f26984e, this, 65319, this.f25184L1);
    }

    /* renamed from: oe */
    public final void m29620oe(int i11) {
        int iM23592a = (int) C6514d.m23592a(getContext(), 213.0f);
        int iM23592a2 = (int) C6514d.m23592a(getContext(), 310.0f);
        if (i11 < iM23592a) {
            i11 = iM23592a;
        } else if (i11 > iM23592a2) {
            i11 = iM23592a2;
        }
        this.f25228l.m29752D9(i11);
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        EditorData editorData;
        DataHolder dataHolderM31229e;
        super.onActivityCreated(bundle);
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f25197R1);
        }
        this.f25222i.setOnTouchListener(new ViewOnTouchListenerC7778v());
        m29633re();
        C7997n0 c7997n0 = new C7997n0(requireActivity(), "javaJs");
        this.f25185M = c7997n0;
        this.f25222i.addJavascriptInterface(c7997n0, "javaJs");
        C7988k0 c7988k0 = new C7988k0(this.f25222i, m22178i9());
        this.f25226k = c7988k0;
        c7988k0.m30341u2();
        this.f25226k.m30305i2(this);
        this.f25226k.m30302h2(true);
        this.f25185M.m30390c(this.f25226k);
        this.f25187N.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        Bundle arguments = getArguments();
        EditorData editorData2 = null;
        if (arguments != null) {
            String string = arguments.getString(f25096U1);
            if (!C26117w.m106867s(string) && (dataHolderM31229e = DataHolder.m31229e(string, EditorData.class)) != null) {
                editorData = (EditorData) dataHolderM31229e.m31236f();
                this.f25230m = editorData;
            } else {
                editorData = null;
            }
            if (this.f25230m == null) {
                EditorData editorData3 = new EditorData();
                this.f25230m = editorData3;
                editorData3.setId(UUID.randomUUID().toString());
            }
            this.f25168D1 = arguments.getString("proIdStr", "");
            this.f25170E1 = arguments.getBoolean(C14138b0.f48542x, false);
            this.f25227k1 = arguments.getString("titleplaceholder", "");
            this.f25229l1 = arguments.getString("contentPlaceholder", "");
            this.f25231m1 = arguments.getBoolean("titleDiv", false);
            this.f25256z = arguments.getParcelableArrayList("listAttachment");
            this.f25254y = arguments.getParcelableArrayList("pictureList");
            this.f25160A = arguments.getString("content");
            this.f25247u1 = arguments.getString("ocr_text");
            this.f25164C = arguments.getString("courseId");
            this.f25166C1 = arguments.getString("createrPuid", AccountManager.m97946E().m97969F().getPuid());
            this.f25249v1 = arguments.getString("labelTag");
            this.f25169E = arguments.getInt("role");
            this.f25171F = arguments.getBoolean("isStudent", false);
            this.f25173G = arguments.getInt("isMirror");
            this.f25175H = arguments.getString("classId");
            this.f25167D = arguments.getString("teachPlanId");
            this.f25177I = Long.valueOf(arguments.getLong("folderId"));
            this.f25241r1 = arguments.getString("other", null);
            this.f25245t1 = arguments.getString("classtime", "");
            this.f25226k.m30287c2(this.f25175H);
            this.f25226k.m30296f2(this.f25164C);
            this.f25226k.m30344v2(this.f25169E);
            this.f25226k.m30299g2(this.f25166C1);
            this.f25179J = arguments.getIntArray("list_tools");
            this.f25251w1 = (Group) arguments.getParcelable(CreateTopicActivityNew.f51311b1);
            this.f25250w = arguments.getParcelableArrayList("listImg");
            this.f25199T = arguments.getString("focusPosition");
            this.f25209Z = arguments.getString("action");
            this.f25181K = (Attachment) arguments.getParcelable("tempAttachment");
            this.f25208Y0 = arguments.getBoolean("isFromFloatView", false);
            this.f25221h1 = arguments.getString("templateType");
            this.f25200U = arguments.getInt(C10883e.f36843a);
            this.f25223i1 = arguments.getBoolean("canRecord", true);
            this.f25225j1 = arguments.getBoolean(f25131l3, true);
            this.f25201V = (String) C37732b.m155205b().m155208d("replyNotice");
            this.f25237p1 = arguments.getBoolean(f25133m3, false);
            this.f25239q1 = arguments.getBoolean("isLiveNote", false);
            if (this.f25201V != null) {
                C37732b.m155205b().m155207c("replyNotice");
            }
            this.f25235o1 = arguments.getBoolean("cancelFloatView", false);
            editorData2 = editorData;
        } else {
            this.f25170E1 = false;
            this.f25230m = new EditorData();
            String puid = AccountManager.m97946E().m97969F().getPuid();
            this.f25166C1 = puid;
            this.f25226k.m30299g2(puid);
            this.f25230m.setId(UUID.randomUUID().toString());
        }
        m29528Sb();
        f25110b2 = this.f25230m.getId();
        mo29540Uc();
        Bundle bundle2 = new Bundle();
        bundle2.putIntArray("list_tools", this.f25179J);
        bundle2.putBoolean("isFromFloatView", this.f25208Y0);
        bundle2.putBoolean("canRecord", this.f25223i1);
        bundle2.putBoolean(f25131l3, this.f25225j1);
        bundle2.putInt(C10883e.f36843a, this.f25200U);
        bundle2.putParcelable(CreateTopicActivityNew.f51311b1, this.f25251w1);
        this.f25228l.setArguments(bundle2);
        this.f25228l.m29750C9(this);
        getChildFragmentManager().beginTransaction().add(C7662R.id.fl_footer, this.f25228l).commitAllowingStateLoss();
        this.f25228l.m29807y9(f25110b2);
        this.f25222i.setWebViewClient(new C7723g0(editorData2));
        EditorWebView editorWebView = this.f25222i;
        String strMo29480Gc = mo29480Gc();
        if (!C0264s.m968a(editorWebView)) {
            editorWebView.loadUrl(strMo29480Gc);
        } else {
            NBSWebLoadInstrument.loadUrl((View) editorWebView, strMo29480Gc);
        }
        C40307a.m163711e().mo63264m(this);
        C40307a.m163711e().mo63272u(this);
        C40307a.m163728v().mo63178l(this.f25180J1);
        C40307a.m163719m().mo63321a(this);
        this.f25180J1.onChanged();
        C40307a.m163728v().mo63170d(this, this.f25178I1);
        Group group = this.f25251w1;
        if (group != null) {
            int prohibitTopicPasting = group.getProhibitTopicPasting();
            EditorWebView editorWebView2 = this.f25222i;
            if (editorWebView2 != null) {
                editorWebView2.setProhibitTopicPasting(prohibitTopicPasting);
                this.f25222i.setUserRole(this.f25171F);
            }
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        C7694k c7694k = new C7694k(context);
        this.f25248v = c7694k;
        c7694k.m29276k(this);
        EventBus.getDefault().register(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        EditorOperationBottomFragment editorOperationBottomFragment;
        NBSActionInstrumentation.onClickEventEnter(view);
        RecordBarView recordBarView = this.f25183L;
        if (view == recordBarView) {
            if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                C23913a.m97492h0().m97520D0();
            } else if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 4 && (editorOperationBottomFragment = this.f25228l) != null) {
                editorOperationBottomFragment.m29771P9();
            }
        } else if (view == recordBarView.f26322f) {
            mo29616o();
        } else if (view == recordBarView.f26320d) {
            mo29610n();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7662R.layout.fragment_common_html_editor, (ViewGroup) null);
        this.f25244t = viewInflate;
        m29359Vc(viewInflate);
        View view = this.f25244t;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if ((getActivity() instanceof InterfaceC8100a) && this.f25197R1 != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f25197R1);
        }
        this.f25185M.mo30389b();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        C40307a.m163711e().mo63254c(this);
        C40307a.m163711e().mo63265n(this);
        C40307a.m163719m().mo63321a(null);
        C40307a.m163719m().release();
        C40307a.m163728v().mo63172f(this.f25180J1);
        C40307a.m163728v().mo63171e(this.f25178I1);
        f25110b2 = null;
        this.f25248v.mo29272c();
        this.f25248v.m29276k(null);
        if (this.f25239q1) {
            C7693j.m29267a().m29269c(null);
        }
        C7687d.m29162c(getContext()).m29163a();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m29530Sd();
        C8162a.m31301a(getActivity().getCurrentFocus());
        this.f25203W = false;
        Handler handler = this.f25174G1;
        if (handler != null) {
            handler.removeMessages(65368);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m29660yc();
        EditorWebView editorWebView = this.f25222i;
        if (editorWebView != null && !editorWebView.m30946h()) {
            InterfaceC7749m2 interfaceC7749m2 = this.f25232n;
            if (interfaceC7749m2 != null && interfaceC7749m2.mo29700c0()) {
                if (!this.f25172F1) {
                    m29541Ud();
                } else {
                    this.f25172F1 = false;
                }
            }
        } else {
            m29349Rd();
        }
        m29513Od();
        Handler handler = this.f25174G1;
        if (handler != null) {
            handler.postDelayed(new RunnableC7712d1(), 500L);
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUpdateImageCode(C38137d c38137d) {
        NoteImage noteImageM157008a = c38137d.m157008a();
        if (noteImageM157008a == null) {
            return;
        }
        this.f25226k.m30220G2(noteImageM157008a.getImgUrl(), noteImageM157008a.getCode());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUpdateImageFailed(C38138e c38138e) {
        String code;
        NoteImage noteImageM157009a = c38138e.m157009a();
        int iM157010b = c38138e.m157010b();
        if (noteImageM157009a != null) {
            code = noteImageM157009a.getCode();
        } else {
            code = "";
        }
        this.f25226k.m30211D2(code, iM157010b);
    }

    /* renamed from: qc */
    public void m29628qc() {
        C40307a.m163709c().mo63228o(this.f26984e, this, null, 65332);
    }

    /* renamed from: qd */
    public final void m29629qd(String str, int i11) {
        String strM4697f = C3030c.m4697f(str);
        if (!C26117w.m106867s(strM4697f) && new File(strM4697f).exists()) {
            m29516Pc(strM4697f, i11);
        } else {
            ComponentCallbacks2C5403c.m17357H(this.f26984e).mo17592t().load(str).m17544j1(new C7792z1(strM4697f, i11));
        }
    }

    /* renamed from: qe */
    public final void m29630qe(EditorData editorData) {
        String title = editorData.getTitle();
        if (!C26117w.m106867s(title)) {
            this.f25226k.m30338t2(title.replaceAll("\\n", "<br>"));
        }
    }

    /* renamed from: rd */
    public final void m29632rd(Context context, ArrayList<Attachment> arrayList, InterfaceC7757o2 interfaceC7757o2) {
        C40307a.m163711e().mo63261j(context, new C7703b0(arrayList, interfaceC7757o2));
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: t */
    public void mo29638t(Throwable th2) {
        m29472Ee();
    }

    /* renamed from: uc */
    public final void m29647uc(EditorData editorData) {
        C40496a.m164886b().mo31222a(new C7737j2(editorData)).mo31204a(this, new C7789y1(editorData));
    }

    /* renamed from: xe */
    public final void m29657xe(int i11) {
        if (!C26119y.m106919e0(getContext())) {
            this.f25196R = i11;
            this.f25198S = true;
            this.f25228l.m29753E9(true);
            this.f25183L.setRecordStatus(1000);
            C26119y.m106911a0(getActivity(), this.f25222i);
            C8186j.m31385a().m31387c(getContext(), new C7744l1());
            EditorOperationBottomFragment editorOperationBottomFragment = this.f25228l;
            if (editorOperationBottomFragment != null) {
                editorOperationBottomFragment.m29770O9();
            }
        }
    }

    /* renamed from: ye */
    public void m29662ye() {
        m29513Od();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: A0 */
    public void mo29456A0(boolean z11) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: Q6 */
    public void mo29518Q6(String str) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: S6 */
    public void mo29526S6(String str) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V3 */
    public void mo29543V3(int i11) {
    }

    @Override // ne.InterfaceC37920p
    /* renamed from: Z1 */
    public void mo29557Z1(NoteImage noteImage) {
    }

    /* renamed from: Zd */
    public void m29559Zd(String str) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: e6 */
    public void mo29574e6(String str) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: f8 */
    public void mo29580f8(String str) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: n2 */
    public void mo29612n2(int i11) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: t8 */
    public void mo29640t8(int i11) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z5 */
    public void mo29666z5(String str) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: B8 */
    public void mo29461B8() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b3 */
    public void mo29562b3() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorOperationBottomFragment.InterfaceC7829m
    /* renamed from: f1 */
    public void mo29579f1() {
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

    /* renamed from: yd */
    public void mo29661yd() {
    }

    /* renamed from: zd */
    public void mo29667zd() {
    }

    @SuppressLint({"ValidFragment"})
    public CommonHtmlEditorFragment(Bundle bundle) {
        setArguments(bundle == null ? new Bundle() : bundle);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F5 */
    public void mo29474F5(int i11, int i12) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: H3 */
    public void mo29484H3(ArrayList<OpenImage> arrayList, int i11) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: U5 */
    public void mo29538U5(int i11, int i12) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: c6 */
    public void mo29566c6(String str, String str2) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: j2 */
    public void mo29593j2(String str, ArrayList<String> arrayList) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: o7 */
    public void mo29618o7(Attachment attachment, long j11) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z2 */
    public void mo29664z2(String str, String str2) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: U3 */
    public void mo29537U3(String str, int i11, int i12) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V5 */
    public void mo29544V5(Attachment attachment, int i11, String str) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: y2 */
    public void mo29658y2(String str, String str2, String str3) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: L4 */
    public void mo29498L4(String str, int i11, String str2, int i12, String str3) {
    }
}
