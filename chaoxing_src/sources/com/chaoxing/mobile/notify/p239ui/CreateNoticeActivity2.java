package com.chaoxing.mobile.notify.p239ui;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import bw.C3030c;
import com.alibaba.android.arouter.launcher.C3731a;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.StringUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Card;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.CourseList;
import com.chaoxing.mobile.attachment.bean.ForwardCourse;
import com.chaoxing.mobile.attachment.bean.ForwardSetting;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.attachment.model.AttRemind;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.bean.ExpressionInfo;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.C9874d4;
import com.chaoxing.mobile.chat.p217ui.C9922m;
import com.chaoxing.mobile.chat.p217ui.CreateRedPacketFragment;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.chat.p217ui.MyLocationMapActivity;
import com.chaoxing.mobile.chat.p217ui.PageType;
import com.chaoxing.mobile.chat.p217ui.VoiceInputFragment;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.upload.C10816k;
import com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.p229ui.SelClazzReceiverActivity;
import com.chaoxing.mobile.fanya.p229ui.SelTeacherReceiverActivity;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.p230ui.AlbumActivity;
import com.chaoxing.mobile.group.p230ui.AlbumGalleryActivity;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.group.widget.TopicGridView;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.note.C17300b;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.MyClassListFragment;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.C19066f;
import com.chaoxing.mobile.notify.InterfaceC19019a;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.NotifyHistory;
import com.chaoxing.mobile.notify.bean.EditorDiscussionResult;
import com.chaoxing.mobile.notify.bean.ExtendParam;
import com.chaoxing.mobile.notify.bean.NoticeRemindInfo;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.notify.widget.C19736l;
import com.chaoxing.mobile.notify.widget.CreateNoticeListView;
import com.chaoxing.mobile.notify.widget.ViewNoticeReceiver;
import com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19730f;
import com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19731g;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.util.C22758b;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.util.C22798v;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.p264ui.RecordVoiceFragment;
import com.chaoxing.reminder.activity.AddRemindActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.Mirror;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelDataInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26097c;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;
import com.p434rd.animation.type.C29916b;
import com.taobao.accs.common.Constants;
import com.tencent.open.SocialConstants;
import com.umeng.analytics.MobclickAgent;
import de.C32518b;
import de.C32535s;
import fj.InterfaceC33092e;
import hk.C33653b;
import hk.C33654c;
import hk.C33658g;
import hk.C33665n;
import hk.C33668q;
import ie.C33960f;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import junit.framework.C35212b;
import nr.C38004i;
import okhttp3.MultipartBody;
import org.android.agoo.message.MessageService;
import org.apache.http.entity.mime.content.ContentBody;
import org.apache.http.entity.mime.content.StringBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41240a;
import p1063wv.C41243d;
import p514df.C32548f;
import p658ik.C33983e;
import p658ik.C33987i;
import p658ik.C33988j;
import p658ik.C33989k;
import p688jk.C35159e;
import p716kf.C35305a;
import p740le.C37443h;
import p878q9.C39258a;
import p899qv.C39327a;
import p961t9.C40262a;
import p963tb.C40267b;
import tf.C40279a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateNoticeActivity2 extends BaseActivity2 implements View.OnClickListener, InterfaceC9915k3, RecordVoiceFragment.InterfaceC23926j {

    /* renamed from: H1 */
    public static final int f69835H1 = 65299;

    /* renamed from: I1 */
    public static final int f69836I1 = 65367;

    /* renamed from: J1 */
    public static final int f69837J1 = 65300;

    /* renamed from: K1 */
    public static final int f69838K1 = 65320;

    /* renamed from: L1 */
    public static final int f69839L1 = 62247;

    /* renamed from: M1 */
    public static final int f69840M1 = 101;

    /* renamed from: N1 */
    public static final int f69841N1 = 1;

    /* renamed from: O1 */
    public static final int f69842O1 = 1;

    /* renamed from: P1 */
    public static final int f69843P1 = 65313;

    /* renamed from: Q1 */
    public static final int f69844Q1 = 65314;

    /* renamed from: R1 */
    public static final int f69845R1 = 65315;

    /* renamed from: S1 */
    public static final int f69846S1 = 65317;

    /* renamed from: T1 */
    public static final int f69847T1 = 65318;

    /* renamed from: U1 */
    public static final int f69848U1 = 65319;

    /* renamed from: V1 */
    public static final int f69849V1 = 65320;

    /* renamed from: W1 */
    public static final int f69850W1 = 65346;

    /* renamed from: X1 */
    public static final int f69851X1 = 61222;

    /* renamed from: Y1 */
    public static final int f69852Y1 = 61252;

    /* renamed from: Z1 */
    public static final int f69853Z1 = 65366;

    /* renamed from: a2 */
    public static final int f69854a2 = 65376;

    /* renamed from: b2 */
    public static final int f69855b2 = 65381;

    /* renamed from: c2 */
    public static final int f69856c2 = 61224;

    /* renamed from: d2 */
    public static final int f69857d2 = 61225;

    /* renamed from: e2 */
    public static int f69858e2 = 0;

    /* renamed from: f2 */
    public static final int f69859f2 = 6;

    /* renamed from: g2 */
    public static final int f69860g2 = 1080;

    /* renamed from: h2 */
    public static final int f69861h2 = 100;

    /* renamed from: i2 */
    public static final int f69862i2 = 101;

    /* renamed from: j2 */
    public static String f69863j2 = "voice";

    /* renamed from: k2 */
    public static final int f69864k2 = 65348;

    /* renamed from: l2 */
    public static final int f69865l2 = 65360;

    /* renamed from: m2 */
    public static final int f69866m2 = 65361;

    /* renamed from: A1 */
    public View f69868A1;

    /* renamed from: B */
    public String f69869B;

    /* renamed from: B1 */
    public NoticeViewModel f69870B1;

    /* renamed from: C0 */
    public ArrayList<ForwardPictureInfo> f69872C0;

    /* renamed from: C1 */
    public int f69873C1;

    /* renamed from: D */
    public C33653b f69874D;

    /* renamed from: E */
    public NoticeInfo f69876E;

    /* renamed from: F */
    public LoaderManager f69878F;

    /* renamed from: G */
    public Context f69880G;

    /* renamed from: K */
    public ImageView f69885K;

    /* renamed from: L */
    public C17300b f69886L;

    /* renamed from: M */
    public String f69887M;

    /* renamed from: P0 */
    public TextView f69891P0;

    /* renamed from: Q */
    public RelativeLayout f69892Q;

    /* renamed from: S */
    public FrameLayout f69894S;

    /* renamed from: V */
    public NoticeRemindInfo f69897V;

    /* renamed from: V0 */
    public String f69898V0;

    /* renamed from: W */
    public RelativeLayout f69899W;

    /* renamed from: W0 */
    public View f69900W0;

    /* renamed from: X */
    public ImageView f69901X;

    /* renamed from: X0 */
    public CreateNoticeListView f69902X0;

    /* renamed from: Y */
    public C22758b f69903Y;

    /* renamed from: Y0 */
    public ArrayList<NoticeInfo> f69904Y0;

    /* renamed from: Z */
    public C9874d4 f69905Z;

    /* renamed from: Z0 */
    public C19628n f69906Z0;

    /* renamed from: a1 */
    public int f69908a1;

    /* renamed from: b0 */
    public AlbumItem f69909b0;

    /* renamed from: b1 */
    public int f69910b1;

    /* renamed from: c */
    public TopicGridView f69911c;

    /* renamed from: c0 */
    public UUID f69912c0;

    /* renamed from: c1 */
    public NoticeInfo f69913c1;

    /* renamed from: d */
    public TextView f69914d;

    /* renamed from: d1 */
    public int f69915d1;

    /* renamed from: e */
    public TextView f69916e;

    /* renamed from: f */
    public TextView f69918f;

    /* renamed from: f1 */
    public String f69919f1;

    /* renamed from: g */
    public EditText f69920g;

    /* renamed from: g1 */
    public C33658g f69921g1;

    /* renamed from: h */
    public EditText f69922h;

    /* renamed from: h1 */
    public ViewOnClickListenerC19730f f69923h1;

    /* renamed from: i1 */
    public ViewOnClickListenerC19731g f69925i1;

    /* renamed from: j1 */
    public int f69927j1;

    /* renamed from: k */
    public Bundle f69928k;

    /* renamed from: l */
    public View f69930l;

    /* renamed from: l1 */
    public int f69931l1;

    /* renamed from: m */
    public TextView f69932m;

    /* renamed from: m1 */
    public int f69933m1;

    /* renamed from: n */
    public SharedPreferences f69934n;

    /* renamed from: n1 */
    public boolean f69935n1;

    /* renamed from: o1 */
    public ViewNoticeReceiver f69937o1;

    /* renamed from: p */
    public List<AlbumItem> f69938p;

    /* renamed from: p1 */
    public int f69939p1;

    /* renamed from: q */
    public List<AlbumItem> f69940q;

    /* renamed from: q1 */
    public int f69941q1;

    /* renamed from: r */
    public View f69942r;

    /* renamed from: r1 */
    public boolean f69943r1;

    /* renamed from: s1 */
    public Timer f69945s1;

    /* renamed from: t1 */
    public String f69947t1;

    /* renamed from: u1 */
    public String f69949u1;

    /* renamed from: v1 */
    public String f69951v1;

    /* renamed from: w */
    public int f69952w;

    /* renamed from: w1 */
    public NoticeInfo f69953w1;

    /* renamed from: x */
    public int f69954x;

    /* renamed from: x1 */
    public long f69955x1;

    /* renamed from: y */
    public TextView f69956y;

    /* renamed from: y1 */
    public String f69957y1;

    /* renamed from: z */
    public AttachmentViewLayout f69958z;

    /* renamed from: z1 */
    public String f69959z1;

    /* renamed from: i */
    public boolean f69924i = false;

    /* renamed from: j */
    public boolean f69926j = false;

    /* renamed from: o */
    public boolean f69936o = true;

    /* renamed from: s */
    public int f69944s = 20;

    /* renamed from: t */
    public Handler f69946t = new Handler(Looper.getMainLooper());

    /* renamed from: u */
    public SelPersonInfo f69948u = new SelPersonInfo();

    /* renamed from: v */
    public SelPersonInfo f69950v = new SelPersonInfo();

    /* renamed from: A */
    public String f69867A = "";

    /* renamed from: C */
    public boolean f69871C = true;

    /* renamed from: H */
    public ExecutorService f69882H = Executors.newSingleThreadExecutor();

    /* renamed from: I */
    public Executor f69883I = C10881c.m41488h(2);

    /* renamed from: J */
    public ArrayList<Attachment> f69884J = new ArrayList<>();

    /* renamed from: N */
    public int f69888N = 0;

    /* renamed from: O */
    public List<ContactPersonInfo> f69889O = new ArrayList();

    /* renamed from: P */
    public List<Clazz> f69890P = new ArrayList();

    /* renamed from: R */
    public int f69893R = 100;

    /* renamed from: T */
    public boolean f69895T = false;

    /* renamed from: U */
    public boolean f69896U = false;

    /* renamed from: a0 */
    public Handler f69907a0 = new Handler(Looper.getMainLooper());

    /* renamed from: e1 */
    public int f69917e1 = 0;

    /* renamed from: k1 */
    public String f69929k1 = "1";

    /* renamed from: D1 */
    public C21592x.a f69875D1 = new C19090c();

    /* renamed from: E1 */
    public VoiceInputFragment.InterfaceC9849g f69877E1 = new C19093d();

    /* renamed from: F1 */
    public List<String> f69879F1 = new ArrayList();

    /* renamed from: G1 */
    public C14123t.a f69881G1 = new C19112j0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class FanyaNoticeMissionItemModle implements Serializable {
        private String cid;
        private String stuid;

        public FanyaNoticeMissionItemModle(String cid, String stuid) {
            this.cid = cid;
            this.stuid = stuid;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$a */
    public class C19084a implements TextWatcher {

        /* renamed from: a */
        public int f69960a = 0;

        public C19084a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11 != null) {
                String string = s11.toString();
                if (string.length() > 10000) {
                    CreateNoticeActivity2.this.f69920g.setText(string.substring(0, 10000));
                    CreateNoticeActivity2.this.f69920g.setSelection(10000);
                    C6518a.m23606k(CreateNoticeActivity2.this, "最多10000个字哦").m23623s();
                }
                int length = s11.toString().length();
                int i11 = this.f69960a;
                if ((i11 != 0 || length <= 0) && ((i11 <= 0 || length != 0) && (i11 <= 0 || length <= 0))) {
                    return;
                }
                CreateNoticeActivity2.this.m75318x7();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
            this.f69960a = s11.toString().length();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$a0 */
    public class RunnableC19085a0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$autoExit;

        public RunnableC19085a0(final boolean val$autoExit) {
            this.val$autoExit = val$autoExit;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoticeActivity2.this.m75388i9(this.val$autoExit);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$a1 */
    public class C19086a1 implements C17300b.b<Attachment> {
        public C19086a1() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Attachment> mo51565a() {
            return Attachment.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Attachment attachment) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$b */
    public class ViewOnClickListenerC19087b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69963a;

        /* renamed from: b */
        public final /* synthetic */ int f69964b;

        public ViewOnClickListenerC19087b(final PopupWindow val$pw, final int val$position) {
            this.f69963a = val$pw;
            this.f69964b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f69963a.isShowing()) {
                this.f69963a.dismiss();
            }
            CreateNoticeActivity2.this.f69938p.remove(this.f69964b);
            CreateNoticeActivity2.f69858e2--;
            CreateNoticeActivity2.this.f69911c.m61871d();
            CreateNoticeActivity2.this.m75318x7();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$b0 */
    public class RunnableC19088b0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$autoExit;
        final /* synthetic */ NoticeInfo val$noticeInfo2;

        public RunnableC19088b0(final boolean val$autoExit, final NoticeInfo val$noticeInfo2) {
            this.val$autoExit = val$autoExit;
            this.val$noticeInfo2 = val$noticeInfo2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EventBus.getDefault().post(new C33987i());
            if (this.val$autoExit) {
                if (CreateNoticeActivity2.this.f69945s1 != null) {
                    CreateNoticeActivity2.this.f69945s1.cancel();
                }
                C19066f.m74974E(CreateNoticeActivity2.this).m75017c0(this.val$noticeInfo2.getUu_id());
                CreateNoticeActivity2.this.finish();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$b1 */
    public class C19089b1 implements C40279a.h {
        public C19089b1() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, CreateNoticeActivity2.this.getResources().getString(C8207R.string.pupop_window_local_file))) {
                CreateNoticeActivity2.this.m75272b9();
            } else if (C26117w.m106852d(item, CreateNoticeActivity2.this.getResources().getString(C8207R.string.pc_file))) {
                CreateNoticeActivity2.this.m75226B8();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$c */
    public class C19090c implements C21592x.a {
        public C19090c() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> listSelected) {
            if (listSelected == null || listSelected.isEmpty()) {
                return;
            }
            CreateNoticeActivity2.this.m75369Z6(listSelected);
            CreateNoticeActivity2.this.m75347Q6();
            CreateNoticeActivity2.this.m75224A9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$c0 */
    public class DialogInterfaceOnClickListenerC19091c0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19091c0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (CreateNoticeActivity2.this.f69954x == C10883e.f36848c0) {
                CreateNoticeActivity2.this.m75414z8();
            } else {
                CreateNoticeActivity2.this.m75325A8();
            }
            CreateNoticeActivity2.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$c1 */
    public class RunnableC19092c1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19092c1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoticeActivity2.this.f69937o1.f72398c.f72449j.setFocusable(true);
            C37443h.m153811b(CreateNoticeActivity2.this.f69937o1.f72398c.f72449j);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$d */
    public class C19093d implements VoiceInputFragment.InterfaceC9849g {
        public C19093d() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: B */
        public void mo34557B() {
            CreateNoticeActivity2.this.f69895T = true;
            CreateNoticeActivity2.this.f69896U = false;
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: G0 */
        public void mo34559G0() {
            C8162a.m31301a(CreateNoticeActivity2.this.f69920g);
            CreateNoticeActivity2.this.m75267Z7();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: I */
        public void mo34560I(boolean show) {
            CreateNoticeActivity2.this.m75403s9(!show);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: Y */
        public void mo34565Y() {
            CreateNoticeActivity2.this.f69895T = false;
            CreateNoticeActivity2.this.f69896U = true;
            CreateNoticeActivity2.this.m75236F8();
            CreateNoticeActivity2.this.m75403s9(true);
            C8162a.m31305e(CreateNoticeActivity2.this.f69920g);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: v */
        public void mo34567v() {
            CreateNoticeActivity2.this.f69895T = false;
            CreateNoticeActivity2.this.f69896U = true;
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: R1 */
        public void mo34562R1(Attachment attachment, String recognizeResult) {
            if (!TextUtils.isEmpty(recognizeResult)) {
                CreateNoticeActivity2.this.f69920g.getText().append((CharSequence) recognizeResult);
            }
            if (attachment != null) {
                CreateNoticeActivity2.this.m75304r7(attachment);
                CreateNoticeActivity2.this.m75224A9();
            }
            CreateNoticeActivity2.this.f69895T = false;
            CreateNoticeActivity2.this.f69896U = true;
            CreateNoticeActivity2.this.m75236F8();
            CreateNoticeActivity2.this.m75403s9(true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: Q1 */
        public void mo34561Q1(boolean remove) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: A */
        public void mo34556A() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: C */
        public void mo34558C() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: S0 */
        public void mo34563S0() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: j1 */
        public void mo34566j1() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: S1 */
        public void mo34564S1(int recordMode, File recordFile, String result, long soundLength) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$d0 */
    public class RunnableC19094d0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19094d0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoticeActivity2 createNoticeActivity2 = CreateNoticeActivity2.this;
            C26119y.m106951u0(createNoticeActivity2.f69880G, createNoticeActivity2.f69937o1.f72398c.f72449j);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$d1 */
    public class C19095d1 implements Observer<List<Object>> {
        public C19095d1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((CloudDiskFile1) obj);
                        CreateNoticeActivity2.this.m75364W6(arrayList);
                    } else if (obj instanceof Resource) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add((Resource) obj);
                        CreateNoticeActivity2.this.m75369Z6(arrayList2);
                    }
                }
                CreateNoticeActivity2.this.m75347Q6();
                CreateNoticeActivity2.this.m75224A9();
                CreateNoticeActivity2.this.m75318x7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$e */
    public class C19096e implements InterfaceC33092e {
        public C19096e() {
        }

        @Override // fj.InterfaceC33092e
        /* renamed from: a */
        public void mo29672a(Course course, ArrayList<Knowledge> chapterList) {
            ArrayList arrayList = new ArrayList();
            Iterator<Knowledge> it = chapterList.iterator();
            while (it.hasNext()) {
                Knowledge next = it.next();
                if (next.layer != 1) {
                    arrayList.add(CreateNoticeActivity2.this.m75299p8(course, next));
                }
            }
            CreateNoticeActivity2.this.m75390k7(arrayList);
            CreateNoticeActivity2.this.m75347Q6();
            CreateNoticeActivity2.this.m75224A9();
            CreateNoticeActivity2.this.m75318x7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$e0 */
    public class RunnableC19097e0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19097e0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoticeActivity2 createNoticeActivity2 = CreateNoticeActivity2.this;
            C26119y.m106951u0(createNoticeActivity2.f69880G, createNoticeActivity2.f69937o1.f72399d.f72449j);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$e1 */
    public class RunnableC19098e1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19098e1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoticeActivity2.this.f69894S.setVisibility(0);
            CreateNoticeActivity2.this.f69892Q.setVisibility(0);
            CreateNoticeActivity2.this.f69885K.setImageResource(C8207R.drawable.note_panel_close);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$f */
    public class C19099f implements C16753a.c {
        public C19099f() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            CreateNoticeActivity2.this.m75344M7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$f0 */
    public class C19100f0 implements C17300b.b<Attachment> {
        public C19100f0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Attachment> mo51565a() {
            return Attachment.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Attachment attachment) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$f1 */
    public class DialogInterfaceOnClickListenerC19101f1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19101f1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateNoticeActivity2.this.mo29777Y();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$g */
    public class RunnableC19102g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19102g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoticeActivity2.this.m75332E9();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$g0 */
    public class C19103g0 implements C9874d4.b {
        public C19103g0() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9874d4.b
        /* renamed from: a */
        public void mo29809a(String imagePath) {
            if (CreateNoticeActivity2.this.f69909b0 != null) {
                if (CreateNoticeActivity2.f69858e2 >= CreateNoticeActivity2.this.f69944s) {
                    C6518a.m23606k(CreateNoticeActivity2.this, String.format(CreateNoticeActivity2.this.getString(C8207R.string.choose_pic_max_count), Integer.valueOf(CreateNoticeActivity2.this.f69944s))).m23623s();
                } else {
                    CreateNoticeActivity2.this.m75291m9(imagePath);
                    CreateNoticeActivity2.this.m75318x7();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$g1 */
    public class DialogInterfaceOnClickListenerC19104g1 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Runnable f69976a;

        public DialogInterfaceOnClickListenerC19104g1(final Runnable val$runnable) {
            this.f69976a = val$runnable;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateNoticeActivity2.this.f69895T = false;
            C23913a.m97464F0();
            this.f69976a.run();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$h */
    public class C19105h implements Observer<C32518b<TData<NoticeInfo>>> {
        public C19105h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            if (response.m132376g()) {
                CreateNoticeActivity2.this.f69924i = false;
                CreateNoticeActivity2.this.m75328D8(response.f125855c);
            } else if (response.m132373d()) {
                CreateNoticeActivity2.this.f69924i = false;
                CreateNoticeActivity2.this.f69930l.setVisibility(8);
                CreateNoticeActivity2.this.m75405t9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$h0 */
    public class C19106h0 implements C17300b.b<Attachment> {
        public C19106h0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Attachment> mo51565a() {
            return Attachment.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Attachment attachment) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$h1 */
    public class RunnableC19107h1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19107h1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoticeActivity2.this.f69942r.setVisibility(0);
            CreateNoticeActivity2.this.m75236F8();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$i */
    public class C19108i implements Observer<C32518b<TData<NoticeInfo>>> {
        public C19108i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            if (response.m132376g()) {
                CreateNoticeActivity2.this.f69924i = false;
                CreateNoticeActivity2.this.m75328D8(response.f125855c);
            } else if (response.m132373d()) {
                CreateNoticeActivity2.this.f69924i = false;
                CreateNoticeActivity2.this.f69930l.setVisibility(8);
                CreateNoticeActivity2.this.m75405t9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$i0 */
    public class C19109i0 implements C17300b.b<ConversationInfo> {
        public C19109i0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<ConversationInfo> mo51565a() {
            return ConversationInfo.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(ConversationInfo conversationInfo) {
            Attachment attachmentM51850k = C13449m.m51850k(conversationInfo);
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachmentM51850k);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$i1 */
    public class C19110i1 implements TopicGridView.InterfaceC15992d {
        public C19110i1() {
        }

        @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15992d
        /* renamed from: a */
        public void mo49206a(View v11, int position) {
            Intent intent = new Intent();
            if (position == CreateNoticeActivity2.this.f69938p.size()) {
                CreateNoticeActivity2 createNoticeActivity2 = CreateNoticeActivity2.this;
                C26119y.m106911a0(createNoticeActivity2, createNoticeActivity2.f69911c);
                CreateNoticeActivity2.this.m75236F8();
            } else {
                intent.setClass(CreateNoticeActivity2.this, AlbumGalleryActivity.class);
                CreateNoticeActivity2.this.m75300p9();
                intent.putExtra(C41240a.f149751n, (Serializable) CreateNoticeActivity2.this.f69938p);
                intent.putExtra("position", position);
                CreateNoticeActivity2.this.startActivityForResult(intent, 65315);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$j */
    public class C19111j implements C19736l.c {

        /* renamed from: a */
        public final /* synthetic */ C19736l f69983a;

        public C19111j(final C19736l val$verifyPwdPopup) {
            this.f69983a = val$verifyPwdPopup;
        }

        @Override // com.chaoxing.mobile.notify.widget.C19736l.c
        /* renamed from: a */
        public void mo75423a(String value) {
            CreateNoticeActivity2.this.f69867A = value;
            CreateNoticeActivity2.this.m75332E9();
            this.f69983a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$j0 */
    public class C19112j0 implements C14123t.a {
        public C19112j0() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            CreateNoticeActivity2.this.m75358U6(selectedGroup);
            CreateNoticeActivity2.this.m75347Q6();
            CreateNoticeActivity2.this.m75224A9();
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup != null && selectedGroup.size() > 0) {
                CreateNoticeActivity2.this.m75358U6(selectedGroup);
                CreateNoticeActivity2.this.m75347Q6();
                CreateNoticeActivity2.this.m75224A9();
            }
            if (selectedFolder != null && selectedFolder.size() > 0) {
                if (otherGroup == null) {
                    return;
                }
                CreateNoticeActivity2.this.m75397o7(selectedFolder, otherGroup);
                CreateNoticeActivity2.this.m75347Q6();
                CreateNoticeActivity2.this.m75224A9();
            }
            if (selectedTopic == null || selectedTopic.size() <= 0) {
                return;
            }
            CreateNoticeActivity2.this.m75395m7(selectedTopic);
            CreateNoticeActivity2.this.m75347Q6();
            CreateNoticeActivity2.this.m75224A9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$j1 */
    public class C19113j1 implements TopicGridView.InterfaceC15993e {
        public C19113j1() {
        }

        @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15993e
        /* renamed from: m */
        public boolean mo57052m(View view, int position) {
            if (position == CreateNoticeActivity2.this.f69938p.size()) {
                return false;
            }
            CreateNoticeActivity2.this.m75275c9(view, position);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$k */
    public class C19114k extends C2815a<ArrayList<TopicImage>> {
        public C19114k() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$k0 */
    public class C19115k0 implements C17300b.b<Group> {
        public C19115k0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Group> mo51565a() {
            return Group.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Group group) {
            Attachment attachmentM51852m = C13449m.m51852m(group);
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachmentM51852m);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$k1 */
    public class C19116k1 implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (firstVisibleItem == 1) {
                CreateNoticeActivity2 createNoticeActivity2 = CreateNoticeActivity2.this;
                C26119y.m106911a0(createNoticeActivity2, createNoticeActivity2.getCurrentFocus());
            }
        }

        public C19116k1() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$l */
    public class C19117l implements PopupWindow.OnDismissListener {
        public C19117l() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            CreateNoticeActivity2.this.f69867A = "";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$l0 */
    public class C19118l0 implements C17300b.b<Topic> {
        public C19118l0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Topic> mo51565a() {
            return Topic.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Topic group) {
            Attachment attachmentM51853n = C13449m.m51853n(group);
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachmentM51853n);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$l1 */
    public class C19119l1 implements TextWatcher {

        /* renamed from: a */
        public int f69992a = 0;

        public C19119l1() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11 != null) {
                String string = s11.toString();
                if (string.length() > 128) {
                    CreateNoticeActivity2.this.f69922h.setText(string.substring(0, 128));
                    CreateNoticeActivity2.this.f69922h.setSelection(128);
                    C6518a.m23606k(CreateNoticeActivity2.this, "最多128个字哦").m23623s();
                }
                int length = s11.toString().length();
                int i11 = this.f69992a;
                if ((i11 != 0 || length <= 0) && ((i11 <= 0 || length != 0) && (i11 <= 0 || length <= 0))) {
                    return;
                }
                CreateNoticeActivity2.this.m75318x7();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
            this.f69992a = s11.toString().length();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$m */
    public class C19120m implements Observer<C32518b<Result<String>>> {
        public C19120m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<String>> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$m0 */
    public class C19121m0 implements C17300b.b<TopicFolder> {

        /* renamed from: a */
        public final /* synthetic */ List f69995a;

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(TopicFolder pTopicFolder) {
            Group group = null;
            for (int i11 = 0; i11 < this.f69995a.size(); i11++) {
                if (((Group) this.f69995a.get(i11)).getId().equals(String.valueOf(pTopicFolder.getCircleId()))) {
                    group = (Group) this.f69995a.get(i11);
                }
            }
            if (group == null) {
                return null;
            }
            Attachment attachmentM51854o = C13449m.m51854o(pTopicFolder, group);
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachmentM51854o);
            return arrayList;
        }

        public C19121m0(final List val$pGroups) {
            this.f69995a = val$pGroups;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<TopicFolder> mo51565a() {
            return TopicFolder.class;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$m1 */
    public class C19122m1 implements TopicGridView.InterfaceC15991c {

        /* renamed from: a */
        public LayoutInflater f69997a;

        /* renamed from: b */
        public DisplayImageOptions f69998b;

        /* renamed from: c */
        public ImageLoader f69999c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$m1$a */
        public class a {

            /* renamed from: a */
            public ImageView f70001a;

            public a() {
            }
        }

        public /* synthetic */ C19122m1(CreateNoticeActivity2 createNoticeActivity2, Context context, C19114k c19114k) {
            this(context);
        }

        @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15991c
        /* renamed from: a */
        public View mo50708a(View contentView, int position) {
            View viewInflate;
            a aVar;
            String strM4697f;
            String mediaPath;
            if (contentView == null) {
                aVar = new a();
                viewInflate = this.f69997a.inflate(C8207R.layout.item_noticeimg_grid, (ViewGroup) null, false);
                aVar.f70001a = (ImageView) viewInflate.findViewById(C8207R.id.item_grid_image);
                viewInflate.setTag(aVar);
            } else {
                a aVar2 = (a) contentView.getTag();
                if (CreateNoticeActivity2.this.f69936o && position == 0) {
                    aVar2.f70001a.setImageBitmap(null);
                    CreateNoticeActivity2.this.f69936o = false;
                }
                viewInflate = contentView;
                aVar = aVar2;
            }
            if (position == CreateNoticeActivity2.f69858e2) {
                aVar.f70001a.setImageResource(C8207R.drawable.topic_img_add);
                aVar.f70001a.setBackgroundResource(0);
                if (position == 9) {
                    aVar.f70001a.setVisibility(8);
                    return viewInflate;
                }
            } else if (position < CreateNoticeActivity2.this.f69938p.size()) {
                AlbumItem albumItem = (AlbumItem) CreateNoticeActivity2.this.f69938p.get(position);
                if (albumItem.isFromServer()) {
                    strM4697f = C3030c.m4697f(albumItem.getMediaPath());
                    if (!C26115u.m106829l(strM4697f)) {
                        if (new File(strM4697f).exists()) {
                            mediaPath = "file://" + strM4697f;
                        } else {
                            mediaPath = albumItem.getMediaPath();
                        }
                        strM4697f = mediaPath;
                    }
                } else {
                    String thumbPath = albumItem.getThumbPath();
                    if (C26115u.m106829l(thumbPath) || !new File(thumbPath).exists()) {
                        thumbPath = albumItem.getMediaPath();
                    }
                    strM4697f = "file://" + thumbPath;
                }
                this.f69999c.displayImage(strM4697f, aVar.f70001a, this.f69998b);
                aVar.f70001a.setBackgroundResource(C8207R.drawable.ic_topic_image_border);
            }
            return viewInflate;
        }

        public C19122m1(Context context) {
            this.f69997a = LayoutInflater.from(context);
            this.f69999c = ImageLoader.getInstance();
            m75428b();
        }

        /* renamed from: b */
        public final void m75428b() {
            this.f69998b = new DisplayImageOptions.Builder().imageScaleType(ImageScaleType.EXACTLY).bitmapConfig(Bitmap.Config.RGB_565).cacheInMemory(false).cacheOnDisk(false).build();
        }

        @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15991c
        public int getCount() {
            return CreateNoticeActivity2.f69858e2 == CreateNoticeActivity2.this.f69944s ? CreateNoticeActivity2.this.f69944s : CreateNoticeActivity2.f69858e2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$n */
    public class DialogInterfaceOnClickListenerC19123n implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19123n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateNoticeActivity2.this.m75363V8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$n0 */
    public class C19124n0 implements C22784o.j {
        public C19124n0() {
        }

        @Override // com.chaoxing.mobile.util.C22784o.j
        /* renamed from: a */
        public void mo46806a(String errorMsg) {
            CreateNoticeActivity2.this.f69930l.setVisibility(8);
            if (TextUtils.isEmpty(errorMsg)) {
                return;
            }
            C6518a.m23606k(CreateNoticeActivity2.this, errorMsg).m23623s();
        }

        @Override // com.chaoxing.mobile.util.C22784o.j
        /* renamed from: x */
        public void mo46807x(Attachment attachment) {
            CreateNoticeActivity2.this.f69930l.setVisibility(8);
            CreateNoticeActivity2.this.m75298p7(attachment);
            CreateNoticeActivity2.this.m75347Q6();
            CreateNoticeActivity2.this.m75224A9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$n1 */
    public final class C19125n1 implements LoaderManager.LoaderCallbacks<TData<NoticeInfo>> {

        /* renamed from: a */
        public NoticeInfo f70005a;

        public /* synthetic */ C19125n1(CreateNoticeActivity2 createNoticeActivity2, NoticeInfo noticeInfo, C19114k c19114k) {
            this(noticeInfo);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<NoticeInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 != 6) {
                return null;
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map.put("uid", AccountManager.m97946E().m97969F().getUid());
            map.put(C33668q.f128738h, this.f70005a.getId() + "");
            map.put("sid", this.f70005a.getIdCode());
            String string = CreateNoticeActivity2.this.f69922h.getText().toString();
            if (TextUtils.isEmpty(string)) {
                map.put("title", "");
            } else {
                map.put("title", string);
            }
            String string2 = CreateNoticeActivity2.this.f69920g.getText().toString();
            if (TextUtils.isEmpty(string2)) {
                map.put("content", "");
            } else {
                map.put("content", string2);
            }
            if (CreateNoticeActivity2.this.f69897V != null) {
                if (!C26115u.m106829l(CreateNoticeActivity2.this.f69897V.getSend_msg_email() + "")) {
                    map.put("send_msg_email", CreateNoticeActivity2.this.f69897V.getSend_msg_email() + "");
                }
                if (!C26115u.m106829l(CreateNoticeActivity2.this.f69897V.getSend_msg_sms() + "")) {
                    map.put("send_msg_sms", CreateNoticeActivity2.this.f69897V.getSend_msg_sms() + "");
                }
                if (!C26115u.m106829l(CreateNoticeActivity2.this.f69897V.getSend_msg_time() + "")) {
                    map.put("send_msg_time", CreateNoticeActivity2.this.f69897V.getSend_msg_time() + "");
                }
                if (!C26115u.m106829l(CreateNoticeActivity2.this.f69897V.getSend_email_time() + "")) {
                    map.put("send_email_time", CreateNoticeActivity2.this.f69897V.getSend_email_time() + "");
                }
                if (!C26115u.m106829l(CreateNoticeActivity2.this.f69897V.getSend_msg_voice() + "")) {
                    map.put("send_msg_voice", CreateNoticeActivity2.this.f69897V.getSend_msg_voice() + "");
                }
                if (!C26115u.m106829l(CreateNoticeActivity2.this.f69897V.getSend_voice_time() + "")) {
                    map.put("send_voice_time", CreateNoticeActivity2.this.f69897V.getSend_voice_time() + "");
                }
                if (!C26115u.m106829l(CreateNoticeActivity2.this.f69897V.getSend_app_time() + "")) {
                    map.put("send_app_time", CreateNoticeActivity2.this.f69897V.getSend_app_time() + "");
                }
                if (!C26115u.m106829l(CreateNoticeActivity2.this.f69897V.getSend_msg_app() + "")) {
                    map.put("send_msg_app", CreateNoticeActivity2.this.f69897V.getSend_msg_app() + "");
                }
                if (!C26115u.m106829l(CreateNoticeActivity2.this.f69897V.getSend_msg_wx() + "")) {
                    map.put("send_msg_wx", CreateNoticeActivity2.this.f69897V.getSend_msg_wx() + "");
                }
                if (!C26115u.m106829l(CreateNoticeActivity2.this.f69897V.getSend_wx_time() + "")) {
                    map.put("send_wx_time", CreateNoticeActivity2.this.f69897V.getSend_wx_time() + "");
                }
            }
            map.put("letter_mode", CreateNoticeActivity2.this.f69929k1);
            map.put("allow_comments", CreateNoticeActivity2.this.f69931l1 + "");
            if (CreateNoticeActivity2.this.f69933m1 != 1) {
                map.put(NoticeSettingsActivity.f70937C0, CreateNoticeActivity2.this.f69933m1 + "");
            }
            int size = CreateNoticeActivity2.this.f69938p.size();
            ArrayList<AlbumItem> arrayList = new ArrayList();
            String str = "";
            for (int i11 = 0; i11 < size; i11++) {
                AlbumItem albumItem = (AlbumItem) CreateNoticeActivity2.this.f69938p.get(i11);
                if (albumItem.isFromServer()) {
                    str = str + albumItem.getMediaUrl() + ";";
                } else {
                    arrayList.add((AlbumItem) CreateNoticeActivity2.this.f69938p.get(i11));
                }
            }
            if (arrayList.size() > 0) {
                for (AlbumItem albumItem2 : arrayList) {
                    if (albumItem2.isUploadOriginal()) {
                        map2.put("files", new File(albumItem2.getMediaPath()));
                    } else {
                        File fileM75407v7 = CreateNoticeActivity2.this.m75407v7(albumItem2.getMediaPath());
                        if (fileM75407v7 != null) {
                            map2.put("files", fileM75407v7);
                        }
                    }
                }
            }
            if (str.length() == 0) {
                str = ";";
            }
            if (TextUtils.isEmpty(str)) {
                map.put("files_url", "");
            } else {
                map.put("files_url", str);
            }
            ArrayList<Attachment> arrayListM66991e = CreateNoticeActivity2.this.f69886L.m66991e();
            if (arrayListM66991e != null) {
                String strM107913D = C41243d.m166798a().m107913D(arrayListM66991e);
                if (!C26115u.m106829l(strM107913D)) {
                    map.put("attachment", strM107913D);
                }
            }
            args.putSerializable("fieldsMap", map);
            args.putSerializable("filesMap", map2);
            return new DepDataLoader(CreateNoticeActivity2.this.f69880G, args, NoticeInfo.class);
        }

        public C19125n1(NoticeInfo mNotice) {
            this.f70005a = mNotice;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<NoticeInfo>> loader, TData<NoticeInfo> data) {
            CreateNoticeActivity2.this.f69878F.destroyLoader(6);
            CreateNoticeActivity2.this.f69930l.setVisibility(8);
            CreateNoticeActivity2.this.f69926j = false;
            if (data.getResult() != 1) {
                C6518a.m23606k(CreateNoticeActivity2.this.f69880G, data.getErrorMsg()).m23623s();
                CreateNoticeActivity2.this.m75405t9();
                return;
            }
            if (CreateNoticeActivity2.this.f69945s1 != null) {
                CreateNoticeActivity2.this.f69945s1.cancel();
            }
            if (CreateNoticeActivity2.this.f69954x == C10883e.f36850d0 || (CreateNoticeActivity2.this.f69876E != null && "1".equals(CreateNoticeActivity2.this.f69876E.getType_notice()))) {
                NoticeInfo noticeInfoM136072m = CreateNoticeActivity2.this.f69876E != null ? CreateNoticeActivity2.this.f69921g1.m136072m(String.valueOf(CreateNoticeActivity2.this.f69876E.getId())) : null;
                if (noticeInfoM136072m != null) {
                    CreateNoticeActivity2.this.f69921g1.delete(noticeInfoM136072m.getUu_id());
                    C19066f.m74974E(CreateNoticeActivity2.this).m75017c0(noticeInfoM136072m.getUu_id());
                }
                EventBus.getDefault().post(new C33987i());
            }
            Intent intent = new Intent();
            C12265d.m47318b().m47322e("noticeInfo", data.getData());
            CreateNoticeActivity2.this.setResult(-1, intent);
            CreateNoticeActivity2.this.finish();
            C6518a.m23606k(CreateNoticeActivity2.this.f69880G, data.getMsg()).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<NoticeInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$o */
    public class DialogInterfaceOnClickListenerC19126o implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19126o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateNoticeActivity2.this.m75382g9(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$o0 */
    public class C19127o0 implements C17300b.b<Attachment> {
        public C19127o0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Attachment> mo51565a() {
            return Attachment.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Attachment attachment) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$p */
    public class C19128p implements Observer<C32518b<TMsg<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ int f70009a;

        /* renamed from: b */
        public final /* synthetic */ List f70010b;

        /* renamed from: c */
        public final /* synthetic */ String f70011c;

        /* renamed from: d */
        public final /* synthetic */ String f70012d;

        public C19128p(final int val$id, final List val$attachmentReminds, final String val$sid, final String val$noticeUUID) {
            this.f70009a = val$id;
            this.f70010b = val$attachmentReminds;
            this.f70011c = val$sid;
            this.f70012d = val$noticeUUID;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<NoticeInfo>> response) {
            if (response.m132376g()) {
                TMsg<NoticeInfo> tMsg = response.f125855c;
                if (tMsg != null) {
                    if (tMsg.getResult() == 1) {
                        CreateNoticeActivity2.this.m75373d9(this.f70009a);
                        NoticeInfo msg = tMsg.getMsg();
                        if (!this.f70010b.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            String strM107913D = null;
                            for (Attachment attachment : this.f70010b) {
                                if (strM107913D == null) {
                                    strM107913D = C41243d.m166798a().m107913D(C13449m.m51856q(msg));
                                }
                                AttRemind att_remind = attachment.getAtt_remind();
                                if (att_remind != null) {
                                    if (att_remind.getRemindId() == 0) {
                                        if (att_remind.getRemindBean() != null) {
                                            this.f70010b.add(attachment);
                                            arrayList.add(att_remind.getRemindBean());
                                        }
                                    } else {
                                        C38004i.m156559j(CreateNoticeActivity2.this, Long.valueOf(attachment.getAtt_remind().getCreatTime()), strM107913D);
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                List<RemindBean> listM156558i = C38004i.m156558i(CreateNoticeActivity2.this, arrayList, strM107913D);
                                Iterator it = this.f70010b.iterator();
                                while (it.hasNext()) {
                                    AttRemind att_remind2 = ((Attachment) it.next()).getAtt_remind();
                                    for (RemindBean remindBean : listM156558i) {
                                        if (remindBean == att_remind2.getRemindBean()) {
                                            att_remind2.setRemindId(remindBean.getId());
                                            att_remind2.setRemindBean(null);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    CreateNoticeActivity2.this.mo75368Y8(this.f70009a, this.f70011c, this.f70012d);
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                CreateNoticeActivity2.this.m75405t9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$p0 */
    public class C19129p0 implements C17300b.b<Attachment> {
        public C19129p0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Attachment> mo51565a() {
            return Attachment.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Attachment attachment) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$q */
    public class C19130q implements Observer<C32518b<Result<String>>> {
        public C19130q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<String>> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$q0 */
    public class C19131q0 implements C17300b.b<Attachment> {
        public C19131q0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Attachment> mo51565a() {
            return Attachment.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Attachment attachment) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$r */
    public class C19132r implements InterfaceC10812g {
        public C19132r() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$r0 */
    public class C19133r0 implements ViewNoticeReceiver.InterfaceC19714c {
        public C19133r0() {
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeReceiver.InterfaceC19714c
        /* renamed from: a */
        public void mo75435a(ContactPersonInfo personInfo) {
            CreateNoticeActivity2.this.m75379f9(personInfo);
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeReceiver.InterfaceC19714c
        /* renamed from: b */
        public void mo75436b(Clazz clazz) {
            CreateNoticeActivity2.this.f69890P.remove(clazz);
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeReceiver.InterfaceC19714c
        /* renamed from: c */
        public void mo75437c() {
            CreateNoticeActivity2.this.m75318x7();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeReceiver.InterfaceC19714c
        /* renamed from: d */
        public void mo75438d(int offset) {
            CreateNoticeActivity2.this.f69902X0.scrollListBy(offset);
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewNoticeReceiver.InterfaceC19714c
        /* renamed from: e */
        public void mo75439e(boolean receiver) {
            if (receiver) {
                CreateNoticeActivity2.this.m75380g7();
            } else {
                CreateNoticeActivity2.this.m75383h7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$s */
    public class C19134s implements C22798v.m {
        public C19134s() {
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: a */
        public void mo29108a(String errorMsg) {
            CreateNoticeActivity2.this.f69930l.setVisibility(8);
            C6518a.m23606k(CreateNoticeActivity2.this, "发送失败，请稍后重试").m23623s();
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: b */
        public void mo29109b(List<String> listUrl) {
            CreateNoticeActivity2.this.f69930l.setVisibility(8);
            Iterator<String> it = listUrl.iterator();
            while (it.hasNext()) {
                CreateNoticeActivity2.this.f69879F1.add(it.next());
            }
            EditorDiscussionResult editorDiscussionResult = new EditorDiscussionResult();
            String string = CreateNoticeActivity2.this.f69922h.getText().toString();
            String string2 = CreateNoticeActivity2.this.f69920g.getText().toString();
            editorDiscussionResult.title = string;
            editorDiscussionResult.detail = string2;
            editorDiscussionResult.images = CreateNoticeActivity2.this.f69879F1;
            Intent intent = new Intent();
            intent.putExtra("EDResult", editorDiscussionResult);
            CreateNoticeActivity2.this.setResult(-1, intent);
            CreateNoticeActivity2.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$s0 */
    public class C19135s0 implements C17300b.b<Attachment> {
        public C19135s0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Attachment> mo51565a() {
            return Attachment.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Attachment attachment) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$t */
    public class RunnableC19136t implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19136t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(CreateNoticeActivity2.this)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int height = (int) (CreateNoticeActivity2.this.f69942r.getHeight() + C6514d.m23592a(CreateNoticeActivity2.this, 135.0f));
            CreateNoticeActivity2 createNoticeActivity2 = CreateNoticeActivity2.this;
            createNoticeActivity2.f69905Z.showAsDropDown(createNoticeActivity2.f69942r, (int) C6514d.m23592a(CreateNoticeActivity2.this, 12.0f), -height, 83);
            C6778g.m24682d().m24684b(CreateNoticeActivity2.this.f69905Z);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$t0 */
    public class C19137t0 implements C17300b.b<CloudDiskFile1> {

        /* renamed from: a */
        public final /* synthetic */ List f70021a;

        public C19137t0(final List val$listSelected) {
            this.f70021a = val$listSelected;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<CloudDiskFile1> mo51565a() {
            return CloudDiskFile1.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(CloudDiskFile1 attachment) {
            return (ArrayList) C10355f0.m39484i(this.f70021a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$u */
    public class RunnableC19138u implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19138u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(CreateNoticeActivity2.this)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                CreateNoticeActivity2.this.f69905Z.dismiss();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$u0 */
    public class C19139u0 implements C17300b.b<Attachment> {
        public C19139u0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Attachment> mo51565a() {
            return Attachment.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Attachment attachment) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$v */
    public class RunnableC19140v implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19140v() {
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CreateNoticeActivity2.this.f69876E == null) {
                CreateNoticeActivity2 createNoticeActivity2 = CreateNoticeActivity2.this;
                if (createNoticeActivity2.f69913c1 == null && createNoticeActivity2.f69871C) {
                    if (CreateNoticeActivity2.this.f69952w == 1) {
                        CreateNoticeActivity2.this.f69920g.requestFocus();
                        C37443h.m153811b(CreateNoticeActivity2.this.f69937o1.f72398c.f72449j);
                    } else {
                        CreateNoticeActivity2 createNoticeActivity22 = CreateNoticeActivity2.this;
                        if (createNoticeActivity22.f69888N == C10883e.f36830N) {
                            C26119y.m106951u0(createNoticeActivity22.f69880G, createNoticeActivity22.f69920g);
                        } else {
                            createNoticeActivity22.f69937o1.f72398c.f72449j.setFocusable(true);
                            C37443h.m153811b(CreateNoticeActivity2.this.f69937o1.f72398c.f72449j);
                        }
                    }
                } else {
                    CreateNoticeActivity2 createNoticeActivity23 = CreateNoticeActivity2.this;
                    C26119y.m106951u0(createNoticeActivity23.f69880G, createNoticeActivity23.f69920g);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$v0 */
    public class C19141v0 implements C17300b.b<Resource> {
        public C19141v0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Resource> mo51565a() {
            return Resource.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Resource resource) {
            Attachment attachmentM51860u = C13449m.m51860u(resource, AccountManager.m97946E().m97969F());
            ArrayList arrayList = new ArrayList();
            if (attachmentM51860u != null) {
                arrayList.add(attachmentM51860u);
            }
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$w */
    public class RunnableC19142w implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19142w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoticeActivity2.this.m75354S8();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$w0 */
    public class C19143w0 implements C17300b.b<Note> {
        public C19143w0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Note> mo51565a() {
            return Note.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Note note) {
            return C14130c.m54308d(CreateNoticeActivity2.this, note, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$x */
    public class C19144x implements ViewOnClickListenerC19731g.a {
        public C19144x() {
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19731g.a
        /* renamed from: b */
        public void mo75446b() {
            CreateNoticeActivity2.this.m75382g9(true);
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19731g.a
        /* renamed from: c */
        public void mo75447c() {
            CreateNoticeActivity2.this.m75414z8();
            CreateNoticeActivity2.this.finish();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19731g.a
        /* renamed from: a */
        public void mo75445a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$x0 */
    public class C19145x0 implements C17300b.b<NoteBook> {
        public C19145x0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<NoteBook> mo51565a() {
            return NoteBook.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(NoteBook noteBook) {
            Attachment attachmentM51855p = C13449m.m51855p(noteBook);
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachmentM51855p);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$y */
    public class C19146y implements ViewOnClickListenerC19730f.a {
        public C19146y() {
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19730f.a
        /* renamed from: b */
        public void mo57226b() {
            CreateNoticeActivity2.this.m75382g9(true);
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19730f.a
        /* renamed from: c */
        public void mo57227c() {
            CreateNoticeActivity2.this.m75325A8();
            CreateNoticeActivity2.this.finish();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19730f.a
        /* renamed from: a */
        public void mo57225a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$y0 */
    public class C19147y0 implements C17300b.d {
        public C19147y0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.d
        /* renamed from: a */
        public void mo67001a() {
            CreateNoticeActivity2.this.m75318x7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$z */
    public class C19148z extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$z$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00e9  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (CreateNoticeActivity2.this.f69955x1 > 0 && System.currentTimeMillis() - CreateNoticeActivity2.this.f69955x1 > 35000) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (CreateNoticeActivity2.this.f69948u.getSize() <= 0 && CreateNoticeActivity2.this.f69950v.getSize() <= 0) {
                    CreateNoticeActivity2 createNoticeActivity2 = CreateNoticeActivity2.this;
                    if (createNoticeActivity2.m75412y7(createNoticeActivity2.f69922h.getText().toString())) {
                        CreateNoticeActivity2 createNoticeActivity22 = CreateNoticeActivity2.this;
                        if (!createNoticeActivity22.m75412y7(createNoticeActivity22.f69920g.getText().toString()) || CreateNoticeActivity2.this.f69938p.size() > 0 || CreateNoticeActivity2.this.f69886L.m66991e().size() > 0) {
                        }
                    }
                } else if (!TextUtils.equals(CreateNoticeActivity2.this.f69949u1, CreateNoticeActivity2.this.f69922h.getText().toString()) || !TextUtils.equals(CreateNoticeActivity2.this.f69951v1, CreateNoticeActivity2.this.f69920g.getText().toString())) {
                    CreateNoticeActivity2.this.m75382g9(false);
                } else {
                    CreateNoticeActivity2 createNoticeActivity23 = CreateNoticeActivity2.this;
                    if (!createNoticeActivity23.m75372d8(createNoticeActivity23.f69938p, CreateNoticeActivity2.this.f69940q) || CreateNoticeActivity2.this.f69886L.m66995i()) {
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19148z() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            CreateNoticeActivity2.this.f69946t.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeActivity2$z0 */
    public class C19149z0 implements C17300b.b<Attachment> {
        public C19149z0() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Attachment> mo51565a() {
            return Attachment.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Attachment attachment) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachment);
            return arrayList;
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: B */
    public void mo29747B() {
        this.f69895T = true;
        this.f69896U = false;
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        f69858e2 = 0;
        this.f69938p.clear();
        this.f69940q.clear();
        this.f69948u.clear();
        this.f69950v.clear();
        C23913a.m97466G0(this.f69957y1);
        this.f69882H.shutdownNow();
        C14123t.m54263b().m54274l();
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f69924i || this.f69926j) {
            return;
        }
        if (((Boolean) C22775j0.m91366e(this, C22784o.f84163e, Boolean.FALSE)).booleanValue()) {
            C22784o.m91400F(this, this.f69916e);
            return;
        }
        if (this.f69895T && !this.f69896U) {
            new CustomerDialog(this).m24858C("录音未完成，确定要退出编辑吗？").m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC19091c0()).show();
            return;
        }
        NoticeInfo noticeInfo = this.f69876E;
        if (noticeInfo == null) {
            int i11 = this.f69954x;
            if (i11 == C10883e.f36839W || i11 == C10883e.f36840X || i11 == C10883e.f36842Z) {
                if (!m75412y7(this.f69920g.getText().toString()) || this.f69938p.size() != 0 || this.f69886L.m66991e().size() != 0 || !m75333F7()) {
                    m75385h9();
                    return;
                } else {
                    m75325A8();
                    finish();
                    return;
                }
            }
            if (!m75412y7(this.f69922h.getText().toString()) || !m75412y7(this.f69920g.getText().toString()) || this.f69938p.size() != 0 || this.f69886L.m66991e().size() != 0 || !m75333F7()) {
                m75385h9();
                return;
            } else {
                m75325A8();
                finish();
                return;
            }
        }
        if (TextUtils.isEmpty(noticeInfo.getTitle())) {
            this.f69876E.setTitle("");
        }
        if (TextUtils.isEmpty(this.f69876E.getContent())) {
            this.f69876E.setContent("");
        }
        if (this.f69954x != C10883e.f36848c0) {
            if (this.f69935n1) {
                m75385h9();
                return;
            }
            if (this.f69876E.getSourceType() != 0 && this.f69876E.getSourceType() != 1000 && this.f69876E.getSourceType() != 14) {
                if (!m75412y7(this.f69922h.getText().toString()) || !m75412y7(this.f69920g.getText().toString()) || this.f69938p.size() != 0 || this.f69886L.m66991e().size() != 0 || !m75333F7()) {
                    m75385h9();
                    return;
                } else {
                    m75325A8();
                    finish();
                    return;
                }
            }
            if (!this.f69922h.getText().toString().equals(this.f69876E.getTitle()) || !this.f69920g.getText().toString().equals(this.f69876E.getContent()) || !m75372d8(this.f69938p, this.f69940q) || this.f69886L.m66995i() || ((this.f69876E.getLetterMode() != null && !this.f69929k1.equals(this.f69876E.getLetterMode())) || !m75333F7())) {
                m75385h9();
                return;
            } else {
                m75325A8();
                finish();
                return;
            }
        }
        SelPersonInfo selPersonInfo = (SelPersonInfo) C40262a.m163448a(this.f69876E.getSelPersonInfo(), SelPersonInfo.class);
        SelPersonInfo selPersonInfo2 = (SelPersonInfo) C40262a.m163448a(this.f69876E.getSelPersonInfoCs(), SelPersonInfo.class);
        if (m75412y7(this.f69922h.getText().toString()) && m75412y7(this.f69920g.getText().toString()) && this.f69938p.size() == 0 && this.f69886L.m66991e().size() == 0 && m75333F7()) {
            m75414z8();
            finish();
            return;
        }
        if (this.f69922h.getText().toString().equals(this.f69876E.getTitle()) && this.f69920g.getText().toString().equals(this.f69876E.getContent()) && m75372d8(this.f69938p, this.f69940q) && !this.f69886L.m66995i() && ((this.f69876E.getLetterMode() == null || this.f69929k1.equals(this.f69876E.getLetterMode())) && m75333F7() && !m75331E8(selPersonInfo, this.f69948u) && !m75331E8(selPersonInfo2, this.f69950v))) {
            m75414z8();
            finish();
            return;
        }
        if (this.f69922h.getText().toString().equals(this.f69876E.getTitle()) && this.f69920g.getText().toString().equals(this.f69876E.getContent()) && m75372d8(this.f69938p, this.f69940q) && !this.f69886L.m66995i() && ((this.f69876E.getLetterMode() == null || this.f69929k1.equals(this.f69876E.getLetterMode())) && m75333F7() && (m75331E8(selPersonInfo, this.f69948u) || m75331E8(selPersonInfo2, this.f69950v)))) {
            m75382g9(true);
        } else {
            m75381g8();
        }
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NoticeInfo noticeInfo;
        ArrayList<ForwardPictureInfo> arrayList;
        NoticeInfo noticeInfo2;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f69957y1 = UUID.randomUUID().toString();
        C8121c.m31110c(this).m31129n(false);
        this.f69880G = this;
        this.f69870B1 = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        this.f69904Y0 = new ArrayList<>();
        this.f69948u.clear();
        this.f69950v.clear();
        this.f69878F = getSupportLoaderManager();
        this.f69921g1 = C33658g.m136067o(this);
        this.f69900W0 = getLayoutInflater().inflate(C8207R.layout.create_notify_view2_header, (ViewGroup) null);
        this.f69874D = new C33653b(this);
        setContentView(C8207R.layout.create_notify_view2);
        this.f69934n = getSharedPreferences("notice_info", 0);
        Intent intent = getIntent();
        SelPersonInfo selPersonInfo = (SelPersonInfo) intent.getParcelableExtra(C33665n.f128666z);
        SelPersonInfo selPersonInfo2 = (SelPersonInfo) intent.getParcelableExtra(C33665n.f128625A);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("selSubjectItems");
        this.f69871C = intent.getBooleanExtra("canChangeReceiver", true);
        this.f69910b1 = intent.getIntExtra("from_common", 0);
        this.f69927j1 = intent.getIntExtra(Constants.KEY_SEND_TYPE, -1);
        this.f69915d1 = intent.getIntExtra("isShowCs", 0);
        this.f69935n1 = intent.getBooleanExtra("isRetracement", false);
        this.f69887M = intent.getStringExtra("tag");
        this.f69888N = intent.getIntExtra(C10883e.f36849d, 0);
        this.f69873C1 = intent.getIntExtra("camera", 260);
        NoticeInfo noticeInfo3 = (NoticeInfo) C12265d.m47318b().m47321d("replyNotice");
        this.f69913c1 = noticeInfo3;
        if (noticeInfo3 != null) {
            C12265d.m47318b().m47320c("replyNotice");
        }
        NoticeInfo noticeInfo4 = this.f69913c1;
        if (noticeInfo4 != null) {
            if (noticeInfo4.getSourceType() == 4001 || this.f69913c1.getSourceType() == 4002) {
                String content = this.f69913c1.getContent();
                String str = content.split("\n")[0];
                if (str.equals("同意") || str.equals("拒绝")) {
                    this.f69913c1.setContent(this.f69913c1.getCreaterName() + "的审批意见: " + content);
                }
            }
            this.f69904Y0.add(this.f69913c1);
            if (this.f69913c1.getReply() != null) {
                this.f69904Y0.addAll(this.f69913c1.getReply());
                this.f69913c1.setReply(null);
            }
        }
        if (selPersonInfo != null) {
            this.f69948u = selPersonInfo;
        }
        if (selPersonInfo2 != null) {
            this.f69950v = selPersonInfo2;
        }
        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
            this.f69948u.addPersonList(parcelableArrayListExtra, 10);
        }
        this.f69954x = intent.getIntExtra(C10883e.f36843a, 0);
        this.f69928k = intent.getBundleExtra("args");
        NoticeInfo noticeInfo5 = (NoticeInfo) C12265d.m47318b().m47321d("notice");
        this.f69876E = noticeInfo5;
        if (noticeInfo5 != null) {
            C12265d.m47318b().m47320c("notice");
        }
        if (this.f69954x == C10883e.f36850d0 && (noticeInfo2 = this.f69876E) != null && noticeInfo2.getReply() != null && this.f69876E.getReply().size() > 0) {
            this.f69913c1 = this.f69876E.getReply().get(0);
            this.f69904Y0.addAll(this.f69876E.getReply());
        }
        this.f69938p = new ArrayList();
        this.f69940q = new ArrayList();
        this.f69905Z = new C9874d4(this);
        if (this.f69954x == C10883e.f36848c0) {
            NoticeInfo noticeInfo6 = (NoticeInfo) C12265d.m47318b().m47321d("noticeInfo");
            this.f69876E = noticeInfo6;
            if (noticeInfo6 != null) {
                C12265d.m47318b().m47320c("noticeInfo");
            }
            NoticeInfo noticeInfo7 = this.f69876E;
            if (noticeInfo7 != null) {
                this.f69953w1 = (NoticeInfo) C22765e0.m91329a(noticeInfo7);
                this.f69876E.setImgs((ArrayList) C41243d.m166798a().m107936s(this.f69876E.getImgStr(), new C19114k().m2969g()));
                NoticeInfo noticeInfo8 = (NoticeInfo) C41243d.m166798a().m107935r(this.f69876E.getReplyStr(), NoticeInfo.class);
                this.f69913c1 = noticeInfo8;
                if (noticeInfo8 != null) {
                    this.f69904Y0.add(noticeInfo8);
                    if (this.f69913c1.getReply() != null) {
                        this.f69904Y0.addAll(this.f69913c1.getReply());
                        this.f69913c1.setReply(null);
                    }
                }
                SelPersonInfo selPersonInfo3 = (SelPersonInfo) C40262a.m163448a(this.f69876E.getSelPersonInfo(), SelPersonInfo.class);
                SelPersonInfo selPersonInfo4 = (SelPersonInfo) C40262a.m163448a(this.f69876E.getSelPersonInfoCs(), SelPersonInfo.class);
                if (selPersonInfo3 != null) {
                    this.f69948u = selPersonInfo3;
                }
                if (selPersonInfo4 != null) {
                    this.f69950v = selPersonInfo4;
                }
                if (this.f69876E.getSourceType() == 0) {
                    this.f69910b1 = 1;
                }
                if (!TextUtils.isEmpty(this.f69876E.getTag())) {
                    this.f69887M = this.f69876E.getTag();
                }
                NoticeRemindInfo noticeRemindInfo = (NoticeRemindInfo) C40262a.m163448a(this.f69876E.getRemindInfo(), NoticeRemindInfo.class);
                if (noticeRemindInfo != null) {
                    this.f69897V = noticeRemindInfo;
                }
            }
        }
        initView();
        this.f69907a0.postDelayed(new RunnableC19140v(), 300L);
        this.f69886L = new C17300b(this);
        Bundle bundle = this.f69928k;
        if (bundle != null) {
            int i11 = bundle.getInt("mFrom");
            this.f69952w = i11;
            if (i11 == 1) {
                Course course = (Course) C12265d.m47318b().m47320c("course");
                if (course != null) {
                    this.f69869B = course.f23564id;
                    this.f69917e1 = course.isMirror;
                    this.f69919f1 = course.fid;
                    this.f69959z1 = course.name;
                    ArrayList<Clazz> arrayList2 = course.clazzList;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        Iterator<Clazz> it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Clazz next = it.next();
                            if (next != null && TextUtils.isEmpty(next.name)) {
                                next.name = "默认班级";
                            }
                        }
                    }
                    if (arrayList2 != null) {
                        if (this.f69954x != C10883e.f36850d0) {
                            this.f69948u.list_clazz.addAll(arrayList2);
                        }
                        this.f69890P.addAll(arrayList2);
                    }
                }
                this.f69922h.setText("《" + this.f69959z1 + "》");
                m75318x7();
            }
        }
        this.f69905Z.m37963d(new C19103g0());
        this.f69886L.m66997k(this.f69958z);
        if (this.f69876E != null) {
            initData();
        }
        C22775j0.m91371j(this.f69880G, "ds", this.f69952w == 1 ? "1" : null);
        m75345N8();
        if (this.f69954x == C10883e.f36861j) {
            m75336H8();
        }
        if (this.f69954x == C10883e.f36842Z) {
            m75338I8();
        }
        if (this.f69954x == C10883e.f36839W) {
            m75339J8();
        }
        if (this.f69954x == C10883e.f36840X) {
            m75341K8();
        }
        NoticeInfo noticeInfo9 = this.f69876E;
        if (noticeInfo9 != null) {
            this.f69884J = noticeInfo9.getList_attachment();
        }
        if (this.f69876E == null && (arrayList = this.f69872C0) != null && !arrayList.isEmpty()) {
            for (int i12 = 0; i12 < this.f69872C0.size(); i12++) {
                ForwardPictureInfo forwardPictureInfo = this.f69872C0.get(i12);
                if (!TextUtils.isEmpty(forwardPictureInfo.getLocalPath())) {
                    m75291m9(forwardPictureInfo.getLocalPath());
                }
            }
        }
        ArrayList<Attachment> arrayList3 = this.f69884J;
        if (arrayList3 != null) {
            m75349R6(arrayList3);
            m75224A9();
        }
        m75318x7();
        this.f69937o1.m77658u(!TextUtils.isEmpty(this.f69869B) || ((noticeInfo = this.f69876E) != null && noticeInfo.getSourceType() == 14), (this.f69871C || this.f69935n1) ? false : true, this.f69950v.getSize() == 0);
        this.f69937o1.setReceiverListener(new C19133r0());
        this.f69922h.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.notify.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateNoticeActivity2.m75268a5(this.f71888a, view);
            }
        });
        this.f69920g.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.notify.ui.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateNoticeActivity2.m75270b5(this.f71893a, view);
            }
        });
        m75343L8();
        EventBus.getDefault().register(this);
        this.f69949u1 = this.f69922h.getText().toString();
        this.f69951v1 = this.f69920g.getText().toString();
        if (this.f69888N != C10883e.f36830N) {
            m75406u7();
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0483  */
    /* renamed from: r9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MultipartBody.Builder mo75401r9() {
        String tag;
        ArrayList<Attachment> arrayListM66991e;
        String str;
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        this.f69948u.updateData(true);
        this.f69950v.updateData(true);
        Set<String> setM75391k8 = m75391k8();
        Set<String> setM75387i8 = m75387i8();
        Iterator<String> it = setM75391k8.iterator();
        String strSubstring = "";
        while (it.hasNext()) {
            strSubstring = strSubstring + it.next() + ",";
        }
        if (strSubstring.length() > 0) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        type.addFormDataPart("touids", strSubstring);
        Iterator<String> it2 = setM75387i8.iterator();
        String strSubstring2 = "";
        while (it2.hasNext()) {
            strSubstring2 = strSubstring2 + it2.next() + ",";
        }
        if (strSubstring2.length() > 0) {
            strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
        }
        type.addFormDataPart("topuids", strSubstring2);
        Iterator<Group> it3 = this.f69948u.list_group.iterator();
        String strSubstring3 = "";
        String strSubstring4 = strSubstring3;
        while (it3.hasNext()) {
            Group next = it3.next();
            if (this.f69952w == 1) {
                strSubstring3 = strSubstring3 + next.getBbsid() + ",";
            } else {
                strSubstring4 = strSubstring4 + next.getId() + ",";
            }
        }
        if (strSubstring3.length() > 0) {
            strSubstring3 = strSubstring3.substring(0, strSubstring3.length() - 1);
        }
        type.addFormDataPart("tobbsids", strSubstring3);
        if (strSubstring4.length() > 0) {
            strSubstring4 = strSubstring4.substring(0, strSubstring4.length() - 1);
        }
        type.addFormDataPart("tocircles", strSubstring4);
        if (this.f69954x == C10883e.f36833Q) {
            type.addFormDataPart("circleId", strSubstring4);
            type.addFormDataPart("transfer", "1");
        }
        Iterator it4 = new HashSet(this.f69948u.list_clazz).iterator();
        String strSubstring5 = "";
        while (it4.hasNext()) {
            strSubstring5 = strSubstring5 + ((Clazz) it4.next()).f23564id + ",";
        }
        if (strSubstring5.length() > 0) {
            strSubstring5 = strSubstring5.substring(0, strSubstring5.length() - 1);
        }
        type.addFormDataPart("toclazzids", strSubstring5);
        type.addFormDataPart("todeptids", C35159e.m139529b(this.f69948u));
        type.addFormDataPart("tozhuantiids", C35159e.m139531d(this.f69948u));
        type.addFormDataPart("uid", AccountManager.m97946E().m97969F().getUid());
        type.addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid());
        type.addFormDataPart("title", this.f69922h.getText().toString());
        type.addFormDataPart("content", this.f69920g.getText().toString());
        type.addFormDataPart("pcode", this.f69867A);
        ArrayList arrayList = new ArrayList();
        Iterator<NoticeInfo> it5 = this.f69904Y0.iterator();
        while (it5.hasNext()) {
            arrayList.add(it5.next().getId() + "");
        }
        Collections.reverse(arrayList);
        Iterator it6 = arrayList.iterator();
        String strSubstring6 = "";
        while (it6.hasNext()) {
            strSubstring6 = strSubstring6 + ((String) it6.next()) + ",";
        }
        if (strSubstring6.length() > 0) {
            strSubstring6 = strSubstring6.substring(0, strSubstring6.length() - 1);
        }
        if (this.f69954x != C10883e.f36833Q) {
            type.addFormDataPart("replyFloor", strSubstring6);
        }
        if (!C33960f.m137131g(arrayList)) {
            type.addFormDataPart("replyNoticeId", ((String) arrayList.get(0)) + "");
        }
        if (this.f69897V != null) {
            type.addFormDataPart("send_msg_sms", this.f69897V.getSend_msg_sms() + "");
            type.addFormDataPart("send_msg_time", this.f69897V.getSend_msg_time() + "");
            type.addFormDataPart("send_msg_email", this.f69897V.getSend_msg_email() + "");
            type.addFormDataPart("send_email_time", this.f69897V.getSend_email_time() + "");
            type.addFormDataPart("send_msg_voice", this.f69897V.getSend_msg_voice() + "");
            type.addFormDataPart("send_voice_time", this.f69897V.getSend_voice_time() + "");
            type.addFormDataPart("send_msg_app", this.f69897V.getSend_msg_app() + "");
            type.addFormDataPart("send_app_time", this.f69897V.getSend_app_time() + "");
            type.addFormDataPart("send_msg_wx", this.f69897V.getSend_msg_wx() + "");
            type.addFormDataPart("send_wx_time", this.f69897V.getSend_wx_time() + "");
        }
        if (this.f69954x != C10883e.f36833Q) {
            type.addFormDataPart("users", C35159e.m139532e(this.f69948u));
        }
        type.addFormDataPart("tochatids", C35159e.m139528a(this.f69948u));
        type.addFormDataPart("tocc", C35159e.m139534g(this.f69950v));
        if (this.f69952w == 1 && this.f69954x != C10883e.f36833Q) {
            type.addFormDataPart("flag", "course_activity");
            type.addFormDataPart("noticeTarget", C35159e.m139530c(this.f69948u));
        }
        String str2 = this.f69908a1 + "";
        if (this.f69876E != null) {
            str2 = this.f69876E.getSourceType() + "";
            tag = TextUtils.isEmpty(this.f69876E.getTag()) ? "" : this.f69876E.getTag();
            if (TextUtils.isEmpty(this.f69869B)) {
                if (this.f69917e1 == 1) {
                    str = "fyjxcourseId" + this.f69869B;
                } else {
                    str = "courseId" + this.f69869B;
                }
                tag = str;
                str2 = "14";
            } else if (!TextUtils.isEmpty(this.f69887M)) {
                tag = this.f69887M;
                if (tag.contains("circleId")) {
                    str2 = this.f69908a1 + "";
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                type.addFormDataPart(C33654c.a.f128542f, str2);
            }
            if (!TextUtils.isEmpty(tag)) {
                type.addFormDataPart("tag", tag);
            }
            Mirror mirrorM32294a = C8528c.m32294a(this.f69919f1);
            String moocDomain = mirrorM32294a == null ? mirrorM32294a.getMoocDomain() : "";
            if (this.f69917e1 == 1) {
                type.addFormDataPart("moocUrl", moocDomain);
            }
            arrayListM66991e = this.f69886L.m66991e();
            if (!C33960f.m137131g(arrayListM66991e)) {
                type.addFormDataPart("attachment", C41243d.m166798a().m107913D(arrayListM66991e));
            }
            if (this.f69954x != C10883e.f36833Q) {
                type.addFormDataPart("letter_mode", this.f69929k1);
                type.addFormDataPart("orderly_receive", C35159e.m139537j(this.f69948u));
                if (!this.f69948u.list_common.isEmpty()) {
                    type.addFormDataPart("togen", C41243d.m166798a().m107913D(this.f69948u.list_common));
                }
            }
            type.addFormDataPart("allow_comments", this.f69931l1 + "");
            type.addFormDataPart(NoticeSettingsActivity.f70937C0, this.f69933m1 + "");
            m75361V6(type, this.f69938p);
            return type;
        }
        if (!this.f69935n1 && this.f69910b1 != 1) {
            str2 = com.tencent.connect.common.Constants.DEFAULT_UIN;
        }
        if (TextUtils.isEmpty(this.f69869B)) {
        }
        if (!TextUtils.isEmpty(str2)) {
        }
        if (!TextUtils.isEmpty(tag)) {
        }
        Mirror mirrorM32294a2 = C8528c.m32294a(this.f69919f1);
        if (mirrorM32294a2 == null) {
        }
        if (this.f69917e1 == 1) {
        }
        arrayListM66991e = this.f69886L.m66991e();
        if (!C33960f.m137131g(arrayListM66991e)) {
        }
        if (this.f69954x != C10883e.f36833Q) {
        }
        type.addFormDataPart("allow_comments", this.f69931l1 + "");
        type.addFormDataPart(NoticeSettingsActivity.f70937C0, this.f69933m1 + "");
        m75361V6(type, this.f69938p);
        return type;
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: v */
    public void mo29800v() {
        this.f69895T = false;
        this.f69930l.setVisibility(8);
    }

    /* renamed from: v7 */
    public final File m75407v7(String filePath) {
        try {
            Bitmap bitmapM75392k9 = m75392k9(m75378f8(filePath));
            if (bitmapM75392k9 == null) {
                return null;
            }
            File file = new File(C39258a.m159704f(this).getDirectory(), "image");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file.getAbsolutePath() + File.separator + System.currentTimeMillis() + C19747o.f72588d);
            try {
                bitmapM75392k9.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            bitmapM75392k9.recycle();
            return file2;
        } catch (OutOfMemoryError unused) {
            C6335d.m22919d().mo22907e("TopicUploadTask", "out of memory");
            System.gc();
            return null;
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: w2 */
    public void mo29803w2() {
        this.f69896U = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A9 */
    public void m75224A9() {
        this.f69886L.m66999m(new C19147y0());
        m75318x7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B8 */
    public void m75226B8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: C8 */
    private void m75229C8() {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(20);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setResourceFolderSelectable(true);
        cloudSelectRules.setChooseSuKe(1);
        cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C19095d1());
    }

    /* renamed from: D7 */
    private void m75231D7() {
        C16753a.m64942c(this, new C19099f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F8 */
    public void m75236F8() {
        this.f69894S.setVisibility(8);
        this.f69892Q.setVisibility(8);
        this.f69885K.setImageResource(C8207R.drawable.note_panel_open);
        this.f69893R = 100;
        this.f69891P0.setVisibility(8);
        if (this.f69895T && this.f69896U) {
            this.f69891P0.setVisibility(0);
        }
    }

    /* renamed from: G9 */
    private void m75239G9() {
        if (this.f69938p.size() >= this.f69944s) {
            C6518a.m23606k(this, getResources().getString(C8207R.string.notice_picture_restriction)).m23623s();
            return;
        }
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(this.f69944s);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        c13697b.m52641p(this.f69873C1);
        JCameraActivity.m58700j6(this, c13697b.m52626a(), 65313);
    }

    @RequiresApi(api = 19)
    /* renamed from: H9 */
    private void m75242H9(Uri uri) throws IllegalArgumentException {
        this.f69930l.setVisibility(8);
        C22784o.m91395A(this, uri, new C19124n0(), this.f69916e, true);
    }

    /* renamed from: J7 */
    private void m75245J7() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this, m75296o8());
        c40279a.m163576z(this.f69918f);
        c40279a.m163574x(new C19089b1());
    }

    /* renamed from: N7 */
    private void m75252N7() {
        Intent intent = new Intent();
        intent.setClass(this, AlbumActivity.class);
        intent.putExtra(C41240a.f149751n, (Serializable) this.f69938p);
        intent.putExtra(C41240a.f149738a, 1);
        intent.putExtra("imgMaxSize", this.f69944s);
        startActivityForResult(intent, 65314);
    }

    /* renamed from: O7 */
    private void m75254O7() {
        Intent intent = new Intent(this, (Class<?>) MyClassListFragment.class);
        intent.putExtra("choiceModel", true);
        intent.putExtra("mSelectedFixedItemList", new ArrayList());
        intent.putExtra("selectedItems", new ArrayList());
        startFragmentForResult(intent, 65361);
    }

    /* renamed from: P7 */
    private void m75256P7() {
        C18599q.m73207K(this, 65376, 65317, this.f69886L.m66994h());
    }

    /* renamed from: P8 */
    private void m75257P8(SelPersonInfo selPersonInfo) {
        this.f69937o1.m77659v(true, selPersonInfo);
    }

    /* renamed from: Q8 */
    private void m75258Q8(SelPersonInfo selPersonInfoCs) {
        this.f69937o1.m77659v(false, selPersonInfoCs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z7 */
    public void m75267Z7() {
        VoiceInputFragment voiceInputFragment = new VoiceInputFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        bundle.putString("record_uuid", this.f69957y1);
        voiceInputFragment.setArguments(bundle);
        voiceInputFragment.m37936E9(this.f69877E1);
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.fl_footer_panel, voiceInputFragment).commitAllowingStateLoss();
        this.f69895T = false;
        this.f69896U = true;
        m75311u9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b9 */
    public void m75272b9() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(this, (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, f69852Y1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c9 */
    public void m75275c9(View parentView, final int position) {
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.pw_toolbar_1, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(getString(C25727R.string.common_delete));
        button.setOnClickListener(new ViewOnClickListenerC19087b(popupWindow, position));
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        popupWindow.showAsDropDown(parentView, parentView.getWidth() > measuredWidth ? (parentView.getWidth() - measuredWidth) / 2 : 0, (-viewInflate.getMeasuredHeight()) - parentView.getHeight());
        C6778g.m24682d().m24684b(popupWindow);
    }

    private void initData() {
        NoticeInfo noticeInfo = this.f69876E;
        if (noticeInfo != null) {
            String title = noticeInfo.getTitle();
            String content = this.f69876E.getContent();
            if (!C26115u.m106829l(title)) {
                this.f69922h.setText(title);
                this.f69922h.setSelection(title.length());
            }
            if (!C26115u.m106829l(content)) {
                this.f69920g.setText(content);
                this.f69920g.setSelection(content.length());
            }
            List<TopicImage> imgs = this.f69876E.getImgs();
            if (imgs == null || imgs.isEmpty()) {
                this.f69942r.setVisibility(0);
                return;
            }
            for (int i11 = 0; i11 < imgs.size(); i11++) {
                AlbumItem albumItem = new AlbumItem();
                TopicImage topicImage = imgs.get(i11);
                albumItem.setMediaUrl(topicImage.getImgUrl());
                albumItem.setMediaPath(topicImage.getLitimg());
                if (!TextUtils.isEmpty(topicImage.getImgUrl()) || (!TextUtils.isEmpty(topicImage.getLitimg()) && topicImage.getLitimg().startsWith("http"))) {
                    albumItem.setFromServer(true);
                }
                this.f69938p.add(albumItem);
                this.f69940q.add(albumItem);
            }
            f69858e2 = imgs.size();
            this.f69911c.m61871d();
        }
    }

    private void initView() throws Resources.NotFoundException {
        this.f69868A1 = findViewById(C8207R.id.view_cover);
        this.f69902X0 = (CreateNoticeListView) findViewById(C8207R.id.listView);
        this.f69922h = (EditText) this.f69900W0.findViewById(C8207R.id.etTitle);
        this.f69920g = (EditText) this.f69900W0.findViewById(C8207R.id.etContent);
        SpannableString spannableString = new SpannableString("正文");
        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(14, true);
        this.f69920g.setHintTextColor(Color.parseColor(WheelView.f45512z));
        spannableString.setSpan(absoluteSizeSpan, 0, spannableString.length(), 33);
        this.f69920g.setHint(new SpannedString(spannableString));
        this.f69914d = (TextView) findViewById(C8207R.id.tvCanncel);
        this.f69916e = (TextView) findViewById(C8207R.id.tvSend);
        this.f69911c = (TopicGridView) this.f69900W0.findViewById(C8207R.id.imgGridView);
        this.f69942r = findViewById(C8207R.id.llImgChooseTip);
        this.f69885K = (ImageView) findViewById(C8207R.id.iv_operation);
        this.f69956y = (TextView) this.f69900W0.findViewById(C8207R.id.tv_notice_title);
        this.f69937o1 = (ViewNoticeReceiver) this.f69900W0.findViewById(C8207R.id.view_receiver);
        this.f69918f = (TextView) findViewById(C8207R.id.tvTitle);
        AttachmentViewLayout attachmentViewLayout = (AttachmentViewLayout) this.f69900W0.findViewById(C8207R.id.ll_add_attachment);
        this.f69958z = attachmentViewLayout;
        attachmentViewLayout.setEditMode(true);
        this.f69958z.setShowTailView(false);
        this.f69892Q = (RelativeLayout) findViewById(C8207R.id.rlOperaPanel);
        this.f69894S = (FrameLayout) findViewById(C8207R.id.fl_footer_panel);
        this.f69899W = (RelativeLayout) findViewById(C8207R.id.rl_reply_mode);
        ((ImageView) findViewById(C8207R.id.iv_reply_mode)).setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_remind);
        this.f69901X = imageView;
        imageView.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tv_unread_count);
        this.f69891P0 = textView;
        textView.setVisibility(8);
        if (this.f69888N == C10883e.f36830N) {
            this.f69901X.setBackgroundResource(C8207R.drawable.note_pic_camera);
            this.f69920g.setHint(getResources().getString(C8207R.string.topic_content_hint));
            this.f69916e.setText(getResources().getString(C8207R.string.pcenter_notes_edit_finish));
            this.f69922h.setHint(getResources().getString(C8207R.string.note_attach_linker_title));
        } else {
            this.f69901X.setBackgroundResource(C8207R.drawable.icon_remind);
            this.f69901X.setVisibility(8);
            if (this.f69915d1 == 1) {
                this.f69916e.setText(C8207R.string.commen_done);
                this.f69920g.requestFocus();
            } else {
                this.f69916e.setText(C8207R.string.button_send);
            }
        }
        this.f69911c.setAdpter(new C19122m1(this, this, null));
        this.f69911c.setOnItemClickListener(new C19110i1());
        this.f69911c.setOnItemLongClickListener(new C19113j1());
        this.f69914d.setOnClickListener(this);
        this.f69916e.setOnClickListener(this);
        if (this.f69876E != null) {
            if (this.f69915d1 == 1) {
                this.f69916e.setText(C8207R.string.commen_done);
            } else {
                this.f69916e.setText(C8207R.string.button_send);
            }
            if ("1".equals(this.f69876E.getType_notice())) {
                this.f69916e.setText(C8207R.string.commen_done);
                this.f69871C = false;
            }
            this.f69916e.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
            this.f69916e.setClickable(true);
            this.f69916e.setVisibility(0);
        }
        if (this.f69954x == C10883e.f36848c0) {
            this.f69920g.requestFocus();
        }
        this.f69885K.setOnClickListener(this);
        this.f69930l = findViewById(C8207R.id.loading_view);
        this.f69932m = (TextView) findViewById(C8207R.id.tvLoading);
        this.f69902X0.addHeaderView(this.f69900W0);
        this.f69902X0.setDivider(null);
        this.f69902X0.setBackgroundColor(Color.parseColor(C29916b.f113391i));
        m75346P6(this.f69904Y0, this.f69880G);
        this.f69902X0.setAdapter((ListAdapter) this.f69906Z0);
        this.f69902X0.setOnScrollListener(new C19116k1());
        this.f69922h.addTextChangedListener(new C19119l1());
        this.f69920g.addTextChangedListener(new C19084a());
        this.f69902X0.setDropListener(new CreateNoticeListView.InterfaceC19663a() { // from class: com.chaoxing.mobile.notify.ui.a
            @Override // com.chaoxing.mobile.notify.widget.CreateNoticeListView.InterfaceC19663a
            /* renamed from: U */
            public final void mo77392U(int i11, int i12) {
                CreateNoticeActivity2 createNoticeActivity2 = this.f71883a;
                createNoticeActivity2.f69937o1.m77660w(i11, i12, createNoticeActivity2.f69939p1, createNoticeActivity2.f69941q1);
            }
        });
        m75355T6();
    }

    /* renamed from: j9 */
    private void m75287j9() {
        this.f69880G.getSharedPreferences("recent_picture", 0).edit().putLong("last_picture_time", this.f69909b0.getTokenTime()).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m9 */
    public void m75291m9(String filePath) {
        AlbumItem albumItem = new AlbumItem();
        albumItem.setMediaPath(filePath);
        this.f69938p.add(albumItem);
        f69858e2 = this.f69938p.size();
        this.f69911c.m61871d();
    }

    /* renamed from: n9 */
    private void m75294n9() {
        startActivityForResult(new Intent(this, (Class<?>) MyLocationMapActivity.class), 65360);
    }

    /* renamed from: o8 */
    private List<String> m75296o8() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p7 */
    public void m75298p7(Attachment attachmentVideo) {
        if (attachmentVideo == null) {
            return;
        }
        this.f69886L.m66988b(attachmentVideo, new C19127o0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p8 */
    public Attachment m75299p8(Course course, Knowledge knowledge) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p9 */
    public void m75300p9() {
        List<AlbumItem> list = this.f69938p;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (AlbumItem albumItem : this.f69938p) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r7 */
    public void m75304r7(Attachment attachmentVoice) {
        if (attachmentVoice == null) {
            return;
        }
        this.f69886L.m66988b(attachmentVoice, new C19131q0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x7 */
    public void m75318x7() {
        List<AlbumItem> list;
        List<AlbumItem> list2;
        if (this.f69888N == C10883e.f36830N) {
            if (this.f69922h.getText().toString().length() > 0) {
                this.f69916e.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
                this.f69916e.setClickable(true);
                return;
            }
            if (this.f69920g.getText().toString().length() > 0) {
                this.f69916e.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
                this.f69916e.setClickable(true);
                return;
            }
            List<AlbumItem> list3 = this.f69938p;
            if (list3 != null && list3.size() > 0) {
                this.f69916e.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
                this.f69916e.setClickable(true);
                return;
            } else {
                this.f69916e.setTextColor(getResources().getColor(C8207R.color.gray_999999));
                this.f69916e.setClickable(false);
                this.f69942r.setVisibility(0);
                return;
            }
        }
        NoticeInfo noticeInfo = this.f69876E;
        if (noticeInfo == null || this.f69935n1) {
            if ((this.f69922h.getText().toString().length() > 0 || this.f69920g.getText().toString().length() > 0 || this.f69958z.getChildCount() > 0 || !((list = this.f69938p) == null || list.isEmpty())) && this.f69948u.getSize() > 0) {
                this.f69916e.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
                this.f69916e.setClickable(true);
                return;
            } else {
                this.f69916e.setTextColor(getResources().getColor(C8207R.color.gray_999999));
                this.f69916e.setClickable(false);
                this.f69942r.setVisibility(0);
                return;
            }
        }
        if (TextUtils.isEmpty(noticeInfo.getTitle())) {
            this.f69876E.setTitle("");
        }
        if (TextUtils.isEmpty(this.f69876E.getContent())) {
            this.f69876E.setContent("");
        }
        if (this.f69954x == C10883e.f36848c0) {
            if ((this.f69922h.getText().toString().length() > 0 || this.f69920g.getText().toString().length() > 0 || this.f69958z.getChildCount() > 0 || !((list2 = this.f69938p) == null || list2.isEmpty())) && this.f69948u.getSize() > 0) {
                this.f69916e.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
                this.f69916e.setClickable(true);
                return;
            } else {
                this.f69916e.setTextColor(getResources().getColor(C8207R.color.gray_999999));
                this.f69916e.setClickable(false);
                this.f69942r.setVisibility(0);
                return;
            }
        }
        if (!this.f69922h.getText().toString().equals(this.f69876E.getTitle()) || !this.f69920g.getText().toString().equals(this.f69876E.getContent()) || !m75372d8(this.f69938p, this.f69940q) || this.f69886L.m66995i() || ((this.f69876E.getLetterMode() != null && !this.f69929k1.equals(this.f69876E.getLetterMode())) || this.f69876E.getAllowComments() != this.f69931l1 || !m75333F7())) {
            this.f69916e.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
            this.f69916e.setClickable(true);
        } else {
            this.f69916e.setTextColor(getResources().getColor(C8207R.color.gray_999999));
            this.f69916e.setClickable(false);
            this.f69942r.setVisibility(0);
        }
    }

    /* renamed from: x9 */
    private void m75319x9() {
        startActivityForResult(new Intent(this, (Class<?>) NoteLinkerActivity.class), 61224);
    }

    /* renamed from: A8 */
    public final void m75325A8() {
        Timer timer = this.f69945s1;
        if (timer != null) {
            timer.cancel();
        }
        this.f69921g1.delete(this.f69947t1);
        C19066f.m74974E(this).m75017c0(this.f69947t1);
        EventBus.getDefault().post(new C33987i());
    }

    /* renamed from: B9 */
    public final void m75326B9(SelPersonInfo selPersonInfo) {
        int i11 = !MessageService.MSG_DB_COMPLETE.equals(C22775j0.m91367f(this, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE)) ? 1 : 0;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        SelPersonInfo.ArrayListObj<Group> arrayListObj = selPersonInfo.list_group;
        SelPersonInfo.ArrayListObj<Clazz> arrayListObj2 = selPersonInfo.list_clazz;
        SelPersonInfo.ArrayListObj<ContactsDepartmentInfo> arrayListObj3 = selPersonInfo.list_dept;
        SelPersonInfo.ArrayListObj<ContactPersonInfo> arrayListObj4 = selPersonInfo.list_person;
        SelPersonInfo.ArrayListObj<AttChatGroup> arrayListObj5 = selPersonInfo.list_chat_group;
        ArrayList arrayList = new ArrayList();
        if (arrayListObj != null) {
            Iterator<Group> it = arrayListObj.iterator();
            while (it.hasNext()) {
                Group next = it.next();
                if (next != null) {
                    NotifyHistory notifyHistory = new NotifyHistory();
                    notifyHistory.setId(next.getId());
                    notifyHistory.setTargetType(2);
                    notifyHistory.setJson(C41243d.m166798a().m107913D(next));
                    notifyHistory.setUpdateTime(System.currentTimeMillis());
                    arrayList.add(notifyHistory);
                }
            }
        }
        if (arrayListObj2 != null) {
            Iterator<Clazz> it2 = arrayListObj2.iterator();
            while (it2.hasNext()) {
                Clazz next2 = it2.next();
                if (next2 != null) {
                    NotifyHistory notifyHistory2 = new NotifyHistory();
                    notifyHistory2.setId(next2.f23564id);
                    notifyHistory2.setTargetType(4);
                    notifyHistory2.setJson(C41243d.m166798a().m107913D(next2));
                    notifyHistory2.setUpdateTime(System.currentTimeMillis());
                    arrayList.add(notifyHistory2);
                }
            }
        }
        if (arrayListObj3 != null) {
            Iterator<ContactsDepartmentInfo> it3 = arrayListObj3.iterator();
            while (it3.hasNext()) {
                ContactsDepartmentInfo next3 = it3.next();
                if (next3 != null) {
                    NotifyHistory notifyHistory3 = new NotifyHistory();
                    notifyHistory3.setId(next3.getId());
                    notifyHistory3.setTargetType(3);
                    notifyHistory3.setJson(C41243d.m166798a().m107913D(next3));
                    notifyHistory3.setUpdateTime(System.currentTimeMillis());
                    arrayList.add(notifyHistory3);
                }
            }
        }
        if (arrayListObj4 != null) {
            Iterator<ContactPersonInfo> it4 = arrayListObj4.iterator();
            while (it4.hasNext()) {
                ContactPersonInfo next4 = it4.next();
                if (next4 != null) {
                    NotifyHistory notifyHistory4 = new NotifyHistory();
                    notifyHistory4.setId(next4.getPuid());
                    notifyHistory4.setTargetType(1);
                    notifyHistory4.setJson(C41243d.m166798a().m107913D(next4));
                    notifyHistory4.setUpdateTime(System.currentTimeMillis());
                    arrayList.add(notifyHistory4);
                }
            }
        }
        if (arrayListObj4 != null) {
            Iterator<AttChatGroup> it5 = arrayListObj5.iterator();
            while (it5.hasNext()) {
                AttChatGroup next5 = it5.next();
                if (next5 != null) {
                    NotifyHistory notifyHistory5 = new NotifyHistory();
                    notifyHistory5.setId(next5.getGroupId());
                    notifyHistory5.setTargetType(6);
                    notifyHistory5.setJson(C41243d.m166798a().m107913D(next5));
                    notifyHistory5.setUpdateTime(System.currentTimeMillis());
                    arrayList.add(notifyHistory5);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1 && m75330E7(puid, (NotifyHistory) arrayList.get(0))) {
            this.f69874D.m136025g((NotifyHistory) arrayList.get(0));
        }
        m75376e9(i11);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: C */
    public void mo29749C() {
        this.f69930l.setVisibility(0);
        this.f69932m.setText("录音上传中.....");
    }

    /* renamed from: C9 */
    public final void m75327C9(String id2) {
        ArrayList arrayListM66993g = this.f69886L.m66993g(Attachment.class, 19);
        if (arrayListM66993g == null || arrayListM66993g.isEmpty()) {
            return;
        }
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setSid(id2);
        redPaperParam.setName(m75413y8());
        redPaperParam.setStype("5");
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = arrayListM66993g.iterator();
            while (it.hasNext()) {
                AttRedPacket att_red_packet = ((Attachment) it.next()).getAtt_red_packet();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", att_red_packet.getId());
                jSONObject.put("attachs", C41243d.m166798a().m107913D(redPaperParam));
                jSONArray.put(jSONObject);
            }
            if (jSONArray.length() > 0) {
                String strM87284ud = C21883s.m87284ud();
                HashMap map = new HashMap();
                map.put("redpacketAttach", jSONArray.toString());
                C18593k.m73108e(this, strM87284ud, map, null);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: D4 */
    public C9922m mo29751D4() {
        return new C9922m(PageType.DEFAULT, null);
    }

    /* renamed from: D9 */
    public final void m75329D9(MultipartBody body) {
        ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74844l(body).observe(this, new C19105h());
    }

    /* renamed from: E7 */
    public final boolean m75330E7(String puid, NotifyHistory notifyHistory) {
        return (this.f69874D.m136026h(notifyHistory).booleanValue() && this.f69874D.m136023e(puid, notifyHistory.getId(), notifyHistory.getUuid(), notifyHistory.getSourceType()).getTop() == 1) ? false : true;
    }

    /* renamed from: E9 */
    public final void m75332E9() {
        NoticeInfo noticeInfo;
        int i11;
        NoticeInfo noticeInfo2;
        if (this.f69895T) {
            m75409v9(new RunnableC19102g());
            return;
        }
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        if (((this.f69876E == null && TextUtils.isEmpty(this.f69887M) && TextUtils.isEmpty(this.f69869B)) || ((noticeInfo = this.f69876E) != null && TextUtils.isEmpty(noticeInfo.getTag()) && this.f69876E.getSourceType() != 14)) && (i11 = this.f69954x) != C10883e.f36839W && i11 != C10883e.f36840X && i11 != C10883e.f36842Z && ((noticeInfo2 = this.f69876E) == null || !"2".equals(noticeInfo2.getType_notice()))) {
            m75326B9(this.f69948u);
            m75326B9(this.f69950v);
        }
        if (!C33960f.m137136l(this)) {
            C6518a.m23605j(this, C25727R.string.message_no_network).m23623s();
            this.f69943r1 = true;
            m75382g9(true);
            return;
        }
        this.f69924i = true;
        this.f69930l.setVisibility(0);
        if (this.f69954x == C10883e.f36833Q) {
            this.f69932m.setText("发布中.....");
        } else {
            this.f69932m.setText(getString(C8207R.string.notice_tip_sending));
        }
        MultipartBody multipartBodyBuild = mo75401r9().build();
        if (this.f69954x == C10883e.f36833Q) {
            m75329D9(multipartBodyBuild);
        } else {
            m75334F9(multipartBodyBuild);
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: F1 */
    public void mo29754F1(int operation) {
        boolean zBooleanValue = ((Boolean) C22775j0.m91366e(this, C22784o.f84163e, Boolean.FALSE)).booleanValue();
        if (operation == C8207R.string.attach_video) {
            if (zBooleanValue) {
                C22784o.m91400F(this, this.f69916e);
                return;
            } else {
                C22784o.m91417q(this);
                return;
            }
        }
        if (zBooleanValue) {
            C6518a.m23606k(this, "视频上传中,请稍后...").m23623s();
            return;
        }
        if (operation == C8207R.string.attach_take_pic) {
            m75239G9();
            return;
        }
        if (operation == C8207R.string.attach_picture) {
            m75252N7();
            return;
        }
        if (operation == C8207R.string.attach_note) {
            m75256P7();
            return;
        }
        if (operation == C8207R.string.attach_vote) {
            m75371c8();
            return;
        }
        if (operation == C8207R.string.attach_my) {
            m75356T7();
            return;
        }
        if (operation == C8207R.string.attach_yun_pan) {
            m75229C8();
            return;
        }
        if (operation == C8207R.string.attach_qa) {
            m75350R7();
            return;
        }
        if (operation == C8207R.string.attach_sign_in) {
            m75362V7();
            return;
        }
        if (operation == C8207R.string.attach_preemptive_answer) {
            m75348Q7();
            return;
        }
        if (operation == C8207R.string.attach_sel_person) {
            m75359U7();
            return;
        }
        if (operation == C8207R.string.attach_red_packet) {
            m75398o9();
            return;
        }
        if (operation == C8207R.string.attach_live) {
            m75231D7();
            return;
        }
        if (operation == C8207R.string.attach_remind) {
            m75353S7();
            return;
        }
        if (operation == C8207R.string.attach_voice) {
            m75366X7();
            return;
        }
        if (operation == C8207R.string.attach_group) {
            m75342L7();
            return;
        }
        if (operation == C8207R.string.attach_chat_group) {
            m75337I7();
            return;
        }
        if (operation == C8207R.string.attach_local_file) {
            m75245J7();
            return;
        }
        if (operation == C8207R.string.attach_location) {
            m75294n9();
            return;
        }
        if (operation == C8207R.string.attach_microcourse) {
            m75254O7();
            return;
        }
        if (operation == C8207R.string.attach_grade) {
            m75340K7();
            return;
        }
        if (operation == C8207R.string.attach_linker) {
            m75319x9();
        } else if (operation == C8207R.string.attach_select_chapter) {
            m75335G7();
        } else if (operation == C8207R.string.attach_voice_input) {
            m75267Z7();
        }
    }

    /* renamed from: F7 */
    public final boolean m75333F7() {
        NoticeRemindInfo noticeRemindInfo = this.f69897V;
        if (noticeRemindInfo != null) {
            return noticeRemindInfo.getSend_email_time() - System.currentTimeMillis() <= 0 && this.f69897V.getSend_msg_time() - System.currentTimeMillis() <= 0 && this.f69897V.getSend_voice_time() - System.currentTimeMillis() <= 0 && this.f69897V.getSend_app_time() - System.currentTimeMillis() <= 0 && this.f69897V.getSend_wx_time() - System.currentTimeMillis() <= 0;
        }
        return true;
    }

    /* renamed from: F9 */
    public final void m75334F9(MultipartBody body) {
        ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74829X(body).observe(this, new C19108i());
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: G0 */
    public void mo29756G0() {
        if (this.f69893R == 100) {
            m75311u9();
        }
    }

    /* renamed from: G7 */
    public final void m75335G7() {
        C40307a.m163709c().mo63218e(this, null, this.f69869B, "", new Bundle(), new C19096e());
    }

    /* renamed from: I7 */
    public void m75337I7() {
        Intent intent = new Intent(this, (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36879s);
        intent.putExtra("choiceModel", true);
        startActivityForResult(intent, 65348);
    }

    /* renamed from: K7 */
    public void m75340K7() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("https://mobilelearn.chaoxing.com/newGrade/createGrade?&appType=2");
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* renamed from: L8 */
    public final void m75343L8() {
        NoticeInfo noticeInfo;
        String strM91367f = C22775j0.m91367f(this.f69880G, "sendCandidate_xr", "0");
        this.f69899W.setVisibility(0);
        if (strM91367f.equals(MessageService.MSG_DB_COMPLETE)) {
            this.f69929k1 = "1";
        } else if (strM91367f.equals("0")) {
            this.f69929k1 = "0";
        }
        NoticeInfo noticeInfo2 = this.f69876E;
        if (noticeInfo2 != null) {
            if (!TextUtils.isEmpty(noticeInfo2.getLetterMode())) {
                this.f69929k1 = this.f69876E.getLetterMode();
            }
            this.f69931l1 = this.f69876E.getAllowComments();
            if (this.f69876E.getExtendParam() != null) {
                this.f69933m1 = this.f69876E.getExtendParam().getShowRead();
            }
        }
        if (this.f69954x == C10883e.f36848c0 && (noticeInfo = this.f69876E) != null && !"0".equals(noticeInfo.getType_notice())) {
            this.f69899W.setVisibility(8);
        }
        int i11 = this.f69954x;
        if (i11 == C10883e.f36842Z || i11 == C10883e.f36839W || i11 == C10883e.f36840X) {
            this.f69899W.setVisibility(8);
        }
    }

    /* renamed from: N8 */
    public final void m75345N8() {
        if (this.f69910b1 == 1) {
            this.f69918f.setText(C8207R.string.pcenter_contents_sendNotice);
            C22775j0.m91371j(this.f69880G, "sendCandidate_xr", "0");
        } else if (this.f69952w == 1) {
            this.f69918f.setText(C8207R.string.pcenter_contents_sendNotice);
            this.f69920g.setHint("");
            C22775j0.m91371j(this.f69880G, "sendCandidate_xr", "0");
        } else if (this.f69954x == C10883e.f36861j) {
            C22775j0.m91371j(this.f69880G, "sendCandidate_xr", "0");
        } else if (this.f69888N == C10883e.f36830N) {
            this.f69956y.setVisibility(8);
        } else {
            this.f69918f.setText(C8207R.string.pcenter_notify_letter);
            this.f69920g.setHint("");
            C22775j0.m91371j(this.f69880G, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE);
        }
        int i11 = this.f69927j1;
        if (i11 != -1) {
            if (i11 == 0) {
                this.f69918f.setText(C8207R.string.pcenter_notify_letter);
                this.f69920g.setHint("");
                C22775j0.m91371j(this.f69880G, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE);
                this.f69910b1 = 0;
            } else {
                this.f69918f.setText(C8207R.string.pcenter_contents_sendNotice);
                C22775j0.m91371j(this.f69880G, "sendCandidate_xr", "0");
                this.f69910b1 = 1;
            }
        }
        if (this.f69887M != null) {
            this.f69918f.setText(C8207R.string.pcenter_contents_sendNotice);
            this.f69920g.setHint("");
            C22775j0.m91371j(this.f69880G, "sendCandidate_xr", "0");
        }
        NoticeInfo noticeInfo = this.f69876E;
        if (noticeInfo != null) {
            if (noticeInfo.getSourceType() == 0) {
                this.f69918f.setText(C8207R.string.pcenter_contents_sendNotice);
                this.f69920g.setHint("");
                C22775j0.m91371j(this.f69880G, "sendCandidate_xr", "0");
            } else if (this.f69876E.getSourceType() == 1000) {
                this.f69918f.setText(C8207R.string.pcenter_notify_letter);
                this.f69920g.setHint("");
                C22775j0.m91371j(this.f69880G, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE);
            } else if (this.f69876E.getTag() != null) {
                this.f69918f.setText(C8207R.string.pcenter_contents_sendNotice);
                this.f69920g.setHint("");
                C22775j0.m91371j(this.f69880G, "sendCandidate_xr", "0");
            }
        }
    }

    /* renamed from: P6 */
    public void m75346P6(List<NoticeInfo> list, Context context) {
        this.f69906Z0 = new C19628n(list, context);
    }

    /* renamed from: Q6 */
    public final void m75347Q6() {
        this.f69902X0.m77503c(1, this.f69902X0.getHeight());
    }

    /* renamed from: Q7 */
    public void m75348Q7() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87346z0(this, 2));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m75404t8());
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* renamed from: R6 */
    public final void m75349R6(List<Attachment> lists) {
        if (lists == null) {
            return;
        }
        this.f69886L.m66989c(lists, new C19149z0());
        this.f69886L.m66998l(false);
    }

    /* renamed from: R7 */
    public void m75350R7() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86611B0(this, 2));
        webViewerParams.setPostFields(m75404t8());
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* renamed from: R8 */
    public final void m75351R8(final int id2, String sid, String noticeUUID, final List<Attachment> attachmentReminds) {
        this.f69930l.setVisibility(0);
        NoticeViewModel noticeViewModel = this.f69870B1;
        NoticeInfo noticeInfo = this.f69876E;
        noticeViewModel.m77479n(noticeInfo == null ? 0 : noticeInfo.getSendTag(), id2 + "", sid, noticeUUID, null, "1").observe(this, new C19128p(id2, attachmentReminds, sid, noticeUUID));
    }

    /* renamed from: S6 */
    public final void m75352S6(List<ConversationInfo> list) {
        if (list == null) {
            return;
        }
        this.f69886L.m67000n(list, new C19109i0());
    }

    /* renamed from: S7 */
    public void m75353S7() {
        Intent intent = new Intent(this, (Class<?>) AddRemindActivity.class);
        intent.putExtra("fromFlag", 1);
        startActivityForResult(intent, 62247);
    }

    /* renamed from: S8 */
    public final void m75354S8() {
        if (this.f69895T) {
            m75409v9(new RunnableC19142w());
            return;
        }
        if (!C33960f.m137136l(this)) {
            C6518a.m23605j(this, C25727R.string.message_no_network).m23623s();
            this.f69943r1 = true;
            m75382g9(true);
        } else {
            if (AccountManager.m97946E().m98012c0()) {
                AccountManager.m97946E().m97988O0();
                return;
            }
            try {
                this.f69878F.destroyLoader(6);
                this.f69926j = true;
                this.f69930l.setVisibility(0);
                this.f69932m.setText("正在更新...");
                String strM87239rd = C21883s.m87239rd(this.f69880G);
                Bundle bundle = new Bundle();
                bundle.putString("url", strM87239rd);
                this.f69878F.initLoader(6, bundle, new C19125n1(this, this.f69876E, null));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: T6 */
    public final void m75355T6() {
        View view = new View(this.f69880G);
        view.setLayoutParams(new AbsListView.LayoutParams(-1, 1));
        this.f69902X0.addFooterView(view);
    }

    /* renamed from: T8 */
    public final void m75357T8(Intent data) {
        String stringExtra = data.getStringExtra("title");
        String stringExtra2 = data.getStringExtra("text");
        String stringExtra3 = data.getStringExtra(SocialConstants.PARAM_IMG_URL);
        String stringExtra4 = data.getStringExtra("linker_url");
        AttWebPage attWebPage = new AttWebPage();
        attWebPage.setTitle(stringExtra);
        attWebPage.setContent(stringExtra2);
        attWebPage.setLogo(stringExtra3);
        attWebPage.setUrl(stringExtra4);
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(25);
        attachment.setAtt_web(attWebPage);
        m75298p7(attachment);
        m75347Q6();
        m75224A9();
    }

    /* renamed from: U6 */
    public final void m75358U6(List<Group> list) {
        this.f69886L.m66989c(list, new C19115k0());
    }

    /* renamed from: U7 */
    public void m75359U7() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86656E0(this, 2));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m75404t8());
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* renamed from: U8 */
    public void m75360U8() {
        AlbumItem albumItemM91292e = this.f69903Y.m91292e(this);
        this.f69909b0 = albumItemM91292e;
        if (albumItemM91292e == null) {
            return;
        }
        if (this.f69909b0.getTokenTime() > m75400r8() && System.currentTimeMillis() - this.f69909b0.getTokenTime() <= 600000) {
            m75399q9(this.f69909b0.getTokenTime());
            String mediaPath = this.f69909b0.getMediaPath();
            if (TextUtils.isEmpty(mediaPath)) {
                mediaPath = this.f69909b0.getMediaPath();
            }
            if (TextUtils.isEmpty(mediaPath)) {
                return;
            }
            ComponentCallbacks2C5403c.m17357H(this).load(mediaPath).m17547m1(this.f69905Z.f33024a);
            this.f69905Z.m37962c(mediaPath);
            m75287j9();
            this.f69907a0.postDelayed(new RunnableC19136t(), 300L);
            this.f69907a0.postDelayed(new RunnableC19138u(), 5300L);
        }
    }

    /* renamed from: V6 */
    public final void m75361V6(MultipartBody.Builder builder, List<AlbumItem> selectedImages) {
        if (selectedImages == null || selectedImages.size() <= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (AlbumItem albumItem : selectedImages) {
            if (albumItem.isFromServer()) {
                sb2.append(albumItem.getMediaUrl());
                sb2.append(";");
            } else if (!TextUtils.isEmpty(albumItem.getMediaPath())) {
                File file = new File(albumItem.getMediaPath());
                if (!albumItem.isUploadOriginal() && albumItem.getSize() > 200) {
                    file = m75407v7(albumItem.getMediaPath());
                }
                if (file != null && file.exists()) {
                    builder.addFormDataPart("files", file.getName(), new C10816k(file, new C19132r()));
                }
            }
        }
        if (sb2.length() > 0) {
            builder.addFormDataPart("files_url", sb2.toString());
        }
    }

    /* renamed from: V7 */
    public void m75362V7() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86671F0(this, 2));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m75404t8());
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* renamed from: V8 */
    public final void m75363V8() {
        MobclickAgent.onEvent(this, "sendMail");
        if (((Boolean) C22775j0.m91366e(this, C22784o.f84163e, Boolean.FALSE)).booleanValue()) {
            C22784o.m91400F(this, this.f69916e);
            return;
        }
        C26119y.m106911a0(this, this.f69916e);
        NoticeInfo noticeInfo = this.f69876E;
        if (noticeInfo == null) {
            if (this.f69888N == C10883e.f36830N) {
                m75384h8(this.f69938p);
                return;
            } else {
                if (this.f69924i) {
                    return;
                }
                m75332E9();
                return;
            }
        }
        if (TextUtils.isEmpty(noticeInfo.getTitle())) {
            this.f69876E.setTitle("");
        }
        if (TextUtils.isEmpty(this.f69876E.getContent())) {
            this.f69876E.setContent("");
        }
        if (this.f69926j) {
            return;
        }
        if (this.f69954x == C10883e.f36848c0) {
            if ("1".equals(this.f69876E.getType_notice())) {
                m75354S8();
                return;
            } else {
                m75332E9();
                return;
            }
        }
        if (this.f69935n1) {
            m75332E9();
        } else {
            m75354S8();
        }
    }

    /* renamed from: W6 */
    public final void m75364W6(final List<CloudDiskFile1> listSelected) {
        if (listSelected == null) {
            return;
        }
        this.f69886L.m66989c(listSelected, new C19137t0(listSelected));
    }

    /* renamed from: X6 */
    public final void m75365X6(ArrayList<Note> listSelected) {
        this.f69886L.m67000n(listSelected, new C19143w0());
    }

    /* renamed from: Y6 */
    public final void m75367Y6(ArrayList<NoteBook> listSelected) {
        this.f69886L.m67000n(listSelected, new C19145x0());
    }

    /* renamed from: Y8 */
    public void mo75368Y8(int id2, String sid, String noticeUUID) {
        String uu_id;
        NoticeInfo noticeInfo = this.f69913c1;
        EventBus.getDefault().post(new C33988j(noticeInfo != null ? noticeInfo.getId() : 0));
        Timer timer = this.f69945s1;
        if (timer != null) {
            timer.cancel();
        }
        if (TextUtils.isEmpty(this.f69947t1)) {
            NoticeInfo noticeInfo2 = this.f69876E;
            if (noticeInfo2 == null || TextUtils.isEmpty(noticeInfo2.getUu_id())) {
                uu_id = "";
            } else {
                this.f69921g1.delete(this.f69876E.getUu_id());
                uu_id = this.f69876E.getUu_id();
            }
        } else {
            this.f69921g1.delete(this.f69947t1);
            uu_id = this.f69947t1;
        }
        C19066f.m74974E(this).m75017c0(uu_id);
        EventBus.getDefault().post(new C33987i());
        EventBus.getDefault().post(new C33989k("1"));
        setResult(-1);
        finish();
    }

    /* renamed from: Z6 */
    public final void m75369Z6(List<Resource> listSelected) {
        this.f69886L.m66989c(listSelected, new C19141v0());
    }

    /* renamed from: c7 */
    public final void m75370c7(ArrayList<Attachment> listSelected) {
        if (listSelected == null) {
            return;
        }
        this.f69886L.m66989c(listSelected, new C19086a1());
    }

    /* renamed from: c8 */
    public void m75371c8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86731J0(this, 2));
        webViewerParams.setUseClientTool(2);
        webViewerParams.setPostFields(m75404t8());
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65318);
    }

    /* renamed from: e7 */
    public final void m75374e7(Attachment attachmentLocation) {
        if (attachmentLocation == null) {
            return;
        }
        this.f69886L.m66988b(attachmentLocation, new C19100f0());
    }

    /* renamed from: e8 */
    public final ByteArrayOutputStream m75375e8(Bitmap photoBM) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        photoBM.compress(Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        return byteArrayOutputStream;
    }

    /* renamed from: f7 */
    public final void m75377f7(Attachment attachmentMicroCourse) {
        if (attachmentMicroCourse == null) {
            return;
        }
        this.f69886L.m66988b(attachmentMicroCourse, new C19106h0());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: f8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap m75378f8(String path) {
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i13 < i12) {
            i11 = i13 > 1080 ? i13 / 1080 : 1;
        } else if (i12 > 1080) {
            i11 = i12 / 1080;
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i11;
        options.inPurgeable = true;
        options.inInputShareable = true;
        return NBSBitmapFactoryInstrumentation.decodeFile(path, options);
    }

    /* renamed from: f9 */
    public final void m75379f9(ContactPersonInfo info) {
        if (this.f69952w != 1) {
            return;
        }
        for (int i11 = 0; i11 < this.f69889O.size(); i11++) {
            ContactPersonInfo contactPersonInfo = this.f69889O.get(i11);
            if (contactPersonInfo.equals(info.getPuid())) {
                this.f69889O.remove(contactPersonInfo);
                return;
            }
        }
    }

    /* renamed from: g7 */
    public final void m75380g7() {
        if (this.f69952w != 1) {
            Intent intent = new Intent(this, (Class<?>) SelReceiverActivity.class);
            intent.putExtra(C33665n.f128666z, this.f69948u);
            startActivityForResult(intent, 65299);
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) SelClazzReceiverActivity.class);
        intent2.putExtra("selectedClazzItems", this.f69948u.list_clazz);
        intent2.putExtra("courseId", this.f69869B);
        Bundle bundle = this.f69928k;
        intent2.putExtra("clazzId", bundle == null ? "" : bundle.getString("clazzId"));
        intent2.putExtra(C10883e.f36843a, C10883e.f36822F);
        intent2.putParcelableArrayListExtra("selectedItems", this.f69948u.getPersonList(7));
        startActivityForResult(intent2, 65300);
    }

    /* renamed from: g8 */
    public final void m75381g8() {
        if (this.f69925i1 == null) {
            ViewOnClickListenerC19731g viewOnClickListenerC19731g = new ViewOnClickListenerC19731g(this);
            this.f69925i1 = viewOnClickListenerC19731g;
            viewOnClickListenerC19731g.m77716b(new C19144x());
        }
        this.f69925i1.showAtLocation(this.f69900W0, 80, 0, 0);
    }

    /* renamed from: g9 */
    public final void m75382g9(boolean autoExit) {
        this.f69883I.execute(new RunnableC19085a0(autoExit));
    }

    /* renamed from: h7 */
    public final void m75383h7() {
        if (this.f69952w != 1) {
            Intent intent = new Intent(this, (Class<?>) SelReceiverScActivity.class);
            intent.putExtra(C33665n.f128625A, this.f69950v);
            startActivityForResult(intent, 65367);
        } else {
            Intent intent2 = new Intent(this, (Class<?>) SelTeacherReceiverActivity.class);
            intent2.putExtra("courseId", this.f69869B);
            intent2.putParcelableArrayListExtra("selectedItems", this.f69950v.getPersonList(7));
            startActivityForResult(intent2, 65366);
        }
    }

    /* renamed from: h8 */
    public final void m75384h8(List<AlbumItem> selectedBmpss) {
        this.f69930l.setVisibility(0);
        C22798v.m91506w(this, selectedBmpss, new C19134s());
    }

    /* renamed from: h9 */
    public final void m75385h9() {
        if (this.f69923h1 == null) {
            ViewOnClickListenerC19730f viewOnClickListenerC19730f = new ViewOnClickListenerC19730f(this);
            this.f69923h1 = viewOnClickListenerC19730f;
            viewOnClickListenerC19730f.m77714a(new C19146y());
        }
        this.f69923h1.showAtLocation(this.f69900W0, 80, 0, 0);
    }

    /* renamed from: i7 */
    public final void m75386i7(Attachment attachmentRedPacket) {
        if (attachmentRedPacket == null) {
            return;
        }
        this.f69886L.m66988b(attachmentRedPacket, new C19139u0());
    }

    /* renamed from: i8 */
    public final Set<String> m75387i8() {
        HashSet hashSet = new HashSet();
        Iterator<ContactPersonInfo> it = this.f69948u.getList_person_all().iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (!StringUtils.isEmpty(next.getPuid())) {
                hashSet.add(next.getPuid());
            }
        }
        return hashSet;
    }

    /* renamed from: i9 */
    public final void m75388i9(boolean z11) {
        NoticeInfo noticeInfoM136072m;
        NoticeInfo noticeInfo = new NoticeInfo();
        noticeInfo.setTitle(this.f69922h.getText().toString());
        noticeInfo.setContent(this.f69920g.getText().toString());
        noticeInfo.setAttachment(C41243d.m166798a().m107913D(this.f69886L.m66991e()));
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < f69858e2; i11++) {
            AlbumItem albumItem = this.f69938p.get(i11);
            TopicImage topicImage = new TopicImage();
            topicImage.setConfig(albumItem.getConfig());
            topicImage.setHeight(albumItem.getHeight());
            topicImage.setImgUrl(albumItem.getMediaUrl());
            topicImage.setLitimg(albumItem.getMediaPath());
            topicImage.setWidth(albumItem.getWidth());
            arrayList.add(topicImage);
        }
        noticeInfo.setImgStr(C41243d.m166798a().m107913D(arrayList));
        noticeInfo.setCreaterName(AccountManager.m97946E().m97969F().getName());
        noticeInfo.setCreaterPuid(Integer.parseInt(AccountManager.m97946E().m97969F().getPuid()));
        if (!TextUtils.isEmpty(this.f69887M)) {
            noticeInfo.setTag(this.f69887M);
        } else if (TextUtils.isEmpty(this.f69869B)) {
            NoticeInfo noticeInfo2 = this.f69876E;
            if (noticeInfo2 != null) {
                noticeInfo.setTag(noticeInfo2.getTag());
            }
        } else if (this.f69917e1 == 1) {
            noticeInfo.setTag("fyjxcourseId" + this.f69869B);
        } else {
            noticeInfo.setTag("courseId" + this.f69869B);
        }
        if (!TextUtils.isEmpty(this.f69959z1)) {
            noticeInfo.setCourse_name(this.f69959z1);
        }
        NoticeRemindInfo noticeRemindInfo = this.f69897V;
        if (noticeRemindInfo != null) {
            noticeInfo.setRemindInfo(C40262a.m163454g(noticeRemindInfo));
        }
        NoticeInfo noticeInfo3 = this.f69876E;
        if (noticeInfo3 != null) {
            if (this.f69954x == C10883e.f36848c0) {
                noticeInfo.setUu_id(noticeInfo3.getUu_id());
            } else if (noticeInfo3.getId() != 0 && (noticeInfoM136072m = this.f69921g1.m136072m(String.valueOf(this.f69876E.getId()))) != null) {
                noticeInfo.setUu_id(noticeInfoM136072m.getUu_id());
            }
            if (!this.f69935n1) {
                noticeInfo.setId(this.f69876E.getId());
                noticeInfo.setIdCode(this.f69876E.getIdCode());
            }
        }
        if (TextUtils.isEmpty(noticeInfo.getUu_id())) {
            if (TextUtils.isEmpty(this.f69947t1)) {
                this.f69947t1 = C19066f.m74974E(this).m74994F(UUID.randomUUID().toString());
            }
            noticeInfo.setUu_id(this.f69947t1);
        }
        int i12 = this.f69954x;
        if (i12 == C10883e.f36848c0) {
            NoticeInfo noticeInfo4 = this.f69876E;
            if (noticeInfo4 != null) {
                noticeInfo.setType_notice(noticeInfo4.getType_notice());
            }
        } else if (i12 == C10883e.f36861j) {
            noticeInfo.setType_notice("3");
        } else if (i12 == C10883e.f36839W || i12 == C10883e.f36840X || i12 == C10883e.f36842Z) {
            noticeInfo.setType_notice("2");
        } else if (i12 != C10883e.f36850d0 || this.f69935n1) {
            noticeInfo.setType_notice("0");
        } else {
            noticeInfo.setType_notice("1");
        }
        String strM91367f = C22775j0.m91367f(this, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE);
        NoticeInfo noticeInfo5 = this.f69876E;
        if (noticeInfo5 != null) {
            noticeInfo.setSourceType(noticeInfo5.getSourceType());
        } else if (MessageService.MSG_DB_COMPLETE.equals(strM91367f)) {
            noticeInfo.setSourceType(1000);
        } else if (this.f69910b1 == 1) {
            noticeInfo.setSourceType(0);
        } else {
            noticeInfo.setSourceType(14);
        }
        noticeInfo.setToNameStr(m75411x8(this.f69948u.getSelDataInfo()));
        noticeInfo.setInsertTime(System.currentTimeMillis());
        noticeInfo.setSelPersonInfo(C40262a.m163454g(this.f69948u));
        noticeInfo.setSelPersonInfoCs(C40262a.m163454g(this.f69950v));
        if (this.f69913c1 != null && this.f69904Y0.size() > 0) {
            ArrayList<NoticeInfo> arrayList2 = new ArrayList<>(this.f69904Y0);
            arrayList2.remove(0);
            NoticeInfo noticeInfo6 = (NoticeInfo) C22765e0.m91329a(this.f69913c1);
            noticeInfo6.setReply(arrayList2);
            noticeInfo.setReplyStr(C41243d.m166798a().m107913D(noticeInfo6));
        }
        noticeInfo.setLetterMode(this.f69929k1);
        noticeInfo.setAllowComments(this.f69931l1);
        ExtendParam extendParam = noticeInfo.getExtendParam();
        if (extendParam == null) {
            extendParam = new ExtendParam();
        }
        int i13 = this.f69933m1;
        if (i13 != 1) {
            extendParam.setShowRead(i13);
        }
        noticeInfo.setExtendParam(extendParam);
        noticeInfo.setDraft_type(this.f69943r1 ? 1 : 0);
        noticeInfo.setIsNormalSave(!z11 ? 1 : 0);
        this.f69921g1.m136078t(noticeInfo);
        runOnUiThread(new RunnableC19088b0(z11, noticeInfo));
    }

    /* renamed from: j7 */
    public final void m75389j7(List<Attachment> lists) {
        this.f69886L.m66989c(lists, new C19129p0());
    }

    /* renamed from: k7 */
    public final void m75390k7(List<Attachment> list) {
        this.f69886L.m66989c(list, new C19135s0());
    }

    /* renamed from: k8 */
    public final Set<String> m75391k8() {
        HashSet hashSet = new HashSet();
        Iterator<ContactPersonInfo> it = this.f69948u.getList_person_all().iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (!StringUtils.isEmpty(next.getUid()) && StringUtils.isEmpty(next.getPuid())) {
                hashSet.add(next.getUid());
            }
        }
        return hashSet;
    }

    /* renamed from: l8 */
    public final ArrayList<Attachment> m75393l8() {
        return this.f69886L.m66993g(Attachment.class, 15);
    }

    /* renamed from: m7 */
    public final void m75395m7(List<Topic> list) {
        this.f69886L.m66989c(list, new C19118l0());
    }

    /* renamed from: m8 */
    public final String m75396m8(String data) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; this.f69889O.size() > i11; i11++) {
            ContactPersonInfo contactPersonInfo = this.f69889O.get(i11);
            String classId = contactPersonInfo.getClassId();
            if (!TextUtils.isEmpty(classId)) {
                if (map.containsKey(classId)) {
                    map.put(classId, ((String) map.get(classId)) + "," + contactPersonInfo.getPuid());
                } else {
                    map.put(classId, contactPersonInfo.getPuid());
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new FanyaNoticeMissionItemModle((String) entry.getKey(), (String) entry.getValue()));
        }
        Iterator<Clazz> it = this.f69890P.iterator();
        while (it.hasNext()) {
            arrayList.add(new FanyaNoticeMissionItemModle(it.next().f23564id, ""));
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("classes", new JSONArray(C41243d.m166798a().m107913D(arrayList)));
            jSONObject.put("message", new JSONObject(data));
            return jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: o7 */
    public final void m75397o7(List<TopicFolder> pTopicFolderList, List<Group> pGroups) {
        this.f69886L.m66989c(pTopicFolderList, new C19121m0(pGroups));
    }

    /* renamed from: o9 */
    public void m75398o9() {
        Intent intent = new Intent(this, (Class<?>) CreateRedPacketFragment.class);
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("5");
        intent.putExtra("attachs", redPaperParam);
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        startFragmentForResult(intent, 65346);
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2
    public void onKeyboardShow() {
        this.f69894S.setVisibility(8);
        this.f69942r.setVisibility(8);
        super.onKeyboardShow();
        this.f69946t.postDelayed(new RunnableC19107h1(), 30L);
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        ArrayList<CloudDiskFile1> arrayListM39480g;
        if (message == null || (arrayListM39480g = C10355f0.m39480g(message.getString("value"), AccountManager.m97946E().m97969F())) == null) {
            return super.onReceiveMessage(what, message);
        }
        m75364W6(arrayListM39480g);
        m75347Q6();
        m75224A9();
        m75318x7();
        return true;
    }

    /* renamed from: q9 */
    public void m75399q9(long time) {
        this.f69934n.edit().putLong("last_picture_time", time).apply();
    }

    /* renamed from: r8 */
    public long m75400r8() {
        return this.f69934n.getLong("last_picture_time", 0L);
    }

    /* renamed from: s8 */
    public final List<Attachment> m75402s8() {
        ArrayList<Attachment> arrayListM66993g = this.f69886L.m66993g(Attachment.class, 27);
        ArrayList arrayList = new ArrayList();
        if (arrayListM66993g != null && !arrayListM66993g.isEmpty()) {
            for (Attachment attachment : arrayListM66993g) {
                AttRemind att_remind = attachment.getAtt_remind();
                if (att_remind != null && att_remind.getRemindId() == 0 && att_remind.getRemindBean() != null) {
                    arrayList.add(attachment);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: s9 */
    public final void m75403s9(boolean show) {
        this.f69942r.setVisibility(show ? 0 : 8);
        this.f69868A1.setVisibility(show ? 8 : 0);
    }

    /* renamed from: t8 */
    public HashMap<String, String> m75404t8() {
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

    /* renamed from: t9 */
    public final void m75405t9() {
        new CustomerDialog(this).m24858C("发送失败").m24864I(getString(C8207R.string.save_note_draft), new DialogInterfaceOnClickListenerC19126o()).m24869N(getString(C8207R.string.retry), new DialogInterfaceOnClickListenerC19123n()).show();
    }

    /* renamed from: u7 */
    public void m75406u7() {
        Timer timer = new Timer();
        this.f69945s1 = timer;
        timer.schedule(new C19148z(), 1000L, 3000L);
    }

    /* renamed from: v9 */
    public void m75409v9(final Runnable runnable) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("录音还未上传，决定放弃录音发布吗？");
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC19104g1(runnable));
        customerDialog.show();
    }

    /* renamed from: w9 */
    public void m75410w9() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        if (this.f69896U) {
            customerDialog.m24858C("录音未上传，是否放弃上传？");
        } else {
            customerDialog.m24883z(C7662R.string.recode_not_finish_message);
        }
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC19101f1());
        customerDialog.show();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: x */
    public void mo29805x(Attachment attachment) {
        if (attachment != null) {
            m75304r7(attachment);
            m75224A9();
        }
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(f69863j2);
        if (fragmentFindFragmentByTag != null) {
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag);
        }
        this.f69895T = false;
        this.f69930l.setVisibility(8);
        m75236F8();
    }

    /* renamed from: x8 */
    public final String m75411x8(SelDataInfo selDataInfo) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < selDataInfo.size(); i11++) {
            Parcelable obj = selDataInfo.get(i11).getObj();
            if (obj instanceof ContactPersonInfo) {
                sb2.append(((ContactPersonInfo) obj).getName());
                sb2.append("、");
            } else if (obj instanceof Group) {
                sb2.append(((Group) obj).getName());
                sb2.append("、");
            } else if (obj instanceof ContactsDepartmentInfo) {
                sb2.append(((ContactsDepartmentInfo) obj).getName());
                sb2.append("、");
            } else if (obj instanceof Clazz) {
                sb2.append(((Clazz) obj).name);
                sb2.append("、");
            } else if (obj instanceof AttChatGroup) {
                sb2.append(((AttChatGroup) obj).getGroupName());
                sb2.append("、");
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* renamed from: y8 */
    public final String m75413y8() {
        String string = this.f69922h.getText().toString();
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String string2 = this.f69920g.getText().toString();
        if (!TextUtils.isEmpty(string2)) {
            if (string2.length() <= 30) {
                return string2;
            }
            return string2.substring(0, 28) + C35212b.f133044f;
        }
        if (f69858e2 > 0) {
            return "[图片]";
        }
        ArrayList<Attachment> arrayListM66991e = this.f69886L.m66991e();
        if (arrayListM66991e == null || arrayListM66991e.isEmpty()) {
            return "通知";
        }
        Iterator<Attachment> it = arrayListM66991e.iterator();
        while (it.hasNext()) {
            if (it.next().getAtt_red_packet() == null) {
                return "[附件]";
            }
        }
        return "[红包]";
    }

    /* renamed from: z8 */
    public final void m75414z8() {
        Timer timer = this.f69945s1;
        if (timer != null) {
            timer.cancel();
        }
        this.f69953w1.setIsNormalSave(0);
        this.f69921g1.m136078t(this.f69953w1);
    }

    /* renamed from: z9 */
    public final ContentBody m75415z9(String str) {
        try {
            return new StringBody(str, Charset.forName("UTF-8"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m75268a5(CreateNoticeActivity2 createNoticeActivity2, View view) {
        createNoticeActivity2.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        createNoticeActivity2.f69937o1.m77651n();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m75270b5(CreateNoticeActivity2 createNoticeActivity2, View view) {
        createNoticeActivity2.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        createNoticeActivity2.f69937o1.m77651n();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: u9 */
    private void m75311u9() {
        C26119y.m106911a0(this, getCurrentFocus());
        this.f69946t.postDelayed(new RunnableC19098e1(), 200L);
        this.f69893R = 101;
        this.f69891P0.setVisibility(8);
    }

    /* renamed from: y9 */
    private void m75322y9() {
        if (VoiceCallManager.m32820i0()) {
            C6518a.m23606k(this, "正在语音通话，请稍后再试").m23623s();
            return;
        }
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(f69863j2);
        if (fragmentFindFragmentByTag != null) {
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag);
        }
        RecordVoiceFragment recordVoiceFragment = new RecordVoiceFragment();
        Bundle bundle = new Bundle();
        bundle.putString("record_uuid", this.f69957y1);
        recordVoiceFragment.setArguments(bundle);
        recordVoiceFragment.m97603p9(this);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_footer_panel, recordVoiceFragment, f69863j2).commitAllowingStateLoss();
        this.f69895T = false;
        this.f69896U = false;
        m75311u9();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ab  */
    /* renamed from: D8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m75328D8(TData<NoticeInfo> tData) {
        NoticeInfo noticeInfo;
        if (C26119y.m106919e0(this)) {
            return;
        }
        this.f69930l.setVisibility(8);
        if (tData != null) {
            int result = tData.getResult();
            boolean z11 = true;
            if (result == 1) {
                NoticeInfo data = tData.getData();
                int id2 = data.getId();
                String idCode = data.getIdCode();
                String uuid = data.getUuid();
                m75327C9(id2 + "");
                if (this.f69954x == C10883e.f36848c0 && (noticeInfo = this.f69876E) != null) {
                    this.f69921g1.delete(noticeInfo.getUu_id());
                }
                int i11 = this.f69954x;
                if (i11 != C10883e.f36839W && i11 != C10883e.f36840X) {
                    if (i11 == C10883e.f36842Z) {
                        C6518a.m23606k(this, "转发成功").m23623s();
                    }
                } else {
                    C6518a.m23606k(this, "发送成功").m23623s();
                }
                if (this.f69954x != C10883e.f36833Q) {
                    if (this.f69952w == 1) {
                        m75394l9(C41243d.m166798a().m107913D(data));
                    }
                    if (id2 == 0 || (this.f69948u.list_clazz.isEmpty() && this.f69950v.list_clazz.isEmpty() && m75393l8().isEmpty())) {
                    }
                } else {
                    z11 = false;
                }
                List<Attachment> listM75402s8 = m75402s8();
                if (!z11 && listM75402s8.isEmpty()) {
                    mo75368Y8(id2, idCode, uuid);
                    return;
                } else {
                    m75351R8(id2, idCode, uuid, listM75402s8);
                    return;
                }
            }
            String errorMsg = tData.getErrorMsg();
            if (result != -1 && result != -2) {
                C6518a.m23606k(this, errorMsg).m23623s();
                m75405t9();
                return;
            }
            C19736l c19736l = new C19736l(this);
            c19736l.m77739c();
            c19736l.m77743g(errorMsg);
            if (result == -2) {
                c19736l.m77742f();
            }
            c19736l.m77741e(new C19111j(c19736l));
            c19736l.setOnDismissListener(new C19117l());
            c19736l.m77744h();
            return;
        }
        m75405t9();
    }

    /* renamed from: E8 */
    public final boolean m75331E8(SelPersonInfo oldPersonInfo, SelPersonInfo newPersonInfo) {
        SelDataInfo selDataInfo = oldPersonInfo.getSelDataInfo();
        SelDataInfo selDataInfo2 = newPersonInfo.getSelDataInfo();
        if (selDataInfo.size() != selDataInfo2.size()) {
            return true;
        }
        for (int i11 = 0; i11 < selDataInfo.size(); i11++) {
            if (!selDataInfo.get(i11).equals(selDataInfo2.get(i11))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: H8 */
    public final void m75336H8() {
        this.f69884J = getIntent().getParcelableArrayListExtra("attachmentList");
        this.f69872C0 = getIntent().getParcelableArrayListExtra("pictureList");
        this.f69908a1 = getIntent().getIntExtra("sourceType", 0);
        this.f69954x = getIntent().getIntExtra(C10883e.f36843a, 0);
        if (this.f69908a1 == 0) {
            this.f69918f.setText(C8207R.string.pcenter_contents_sendNotice);
            C22775j0.m91371j(this.f69880G, "sendCandidate_xr", "0");
            this.f69910b1 = 1;
        } else {
            this.f69918f.setText(C8207R.string.pcenter_notify_letter);
            C22775j0.m91371j(this.f69880G, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE);
        }
    }

    /* renamed from: I8 */
    public void m75338I8() {
        this.f69871C = getIntent().getBooleanExtra("canChangeReceiver", true);
        this.f69898V0 = getIntent().getStringExtra("title");
        SelPersonInfo selPersonInfo = (SelPersonInfo) getIntent().getParcelableExtra("selPersonInfo2");
        String stringExtra = getIntent().getStringExtra("remark");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f69920g.setText(stringExtra);
            this.f69920g.requestFocus();
        }
        this.f69922h.setText(this.f69898V0);
        if (selPersonInfo != null) {
            this.f69950v = selPersonInfo;
        }
        this.f69907a0.postDelayed(new RunnableC19092c1(), 300L);
        this.f69918f.setText(ResourceSelectorFragment.f79085W0);
    }

    /* renamed from: J8 */
    public final void m75339J8() {
        this.f69884J = getIntent().getParcelableArrayListExtra("attachmentList");
        this.f69871C = getIntent().getBooleanExtra("canChangeReceiver", true);
        SelPersonInfo selPersonInfo = (SelPersonInfo) getIntent().getParcelableExtra(C33665n.f128666z);
        SelPersonInfo selPersonInfo2 = (SelPersonInfo) getIntent().getParcelableExtra("selPersonInfo2");
        this.f69898V0 = getIntent().getStringExtra("title");
        this.f69908a1 = getIntent().getIntExtra("sourceType", 0);
        if (TextUtils.isEmpty(this.f69898V0)) {
            this.f69922h.setText("Re:");
        } else {
            this.f69922h.setText("Re:" + this.f69898V0);
        }
        this.f69918f.setText("回复");
        if (selPersonInfo != null) {
            this.f69948u = selPersonInfo;
        }
        if (selPersonInfo2 != null) {
            this.f69950v = selPersonInfo2;
        }
        NoticeInfo noticeInfo = this.f69913c1;
        if (noticeInfo != null && noticeInfo.getSourceType() == 4000) {
            if (!TextUtils.isEmpty(this.f69898V0)) {
                this.f69922h.setText(this.f69898V0);
            }
            SpannableString spannableString = new SpannableString(getString(C8207R.string.common_approval_comments));
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(14, true);
            this.f69920g.setHintTextColor(Color.parseColor(WheelView.f45512z));
            spannableString.setSpan(absoluteSizeSpan, 0, spannableString.length(), 33);
            this.f69920g.setHint(new SpannedString(spannableString));
        }
        this.f69920g.requestFocus();
    }

    /* renamed from: K8 */
    public final void m75341K8() {
        this.f69884J = getIntent().getParcelableArrayListExtra("attachmentList");
        this.f69871C = getIntent().getBooleanExtra("canChangeReceiver", true);
        this.f69898V0 = getIntent().getStringExtra("title");
        this.f69908a1 = getIntent().getIntExtra("sourceType", 0);
        if (TextUtils.isEmpty(this.f69898V0)) {
            this.f69922h.setText("Re:");
        } else {
            this.f69922h.setText("Re:" + this.f69898V0);
        }
        this.f69918f.setText("回复全部");
        SelPersonInfo selPersonInfo = (SelPersonInfo) getIntent().getParcelableExtra(C33665n.f128666z);
        SelPersonInfo selPersonInfo2 = (SelPersonInfo) getIntent().getParcelableExtra("selPersonInfo2");
        if (selPersonInfo != null) {
            this.f69948u = selPersonInfo;
        }
        if (selPersonInfo2 != null) {
            this.f69950v = selPersonInfo2;
        }
        NoticeInfo noticeInfo = this.f69913c1;
        if (noticeInfo != null && noticeInfo.getSourceType() == 4000) {
            if (!TextUtils.isEmpty(this.f69898V0)) {
                this.f69922h.setText(this.f69898V0);
            }
            SpannableString spannableString = new SpannableString(getString(C8207R.string.common_approval_comments));
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(14, true);
            this.f69920g.setHintTextColor(Color.parseColor(WheelView.f45512z));
            spannableString.setSpan(absoluteSizeSpan, 0, spannableString.length(), 33);
            this.f69920g.setHint(new SpannedString(spannableString));
        }
        this.f69920g.requestFocus();
    }

    /* renamed from: L7 */
    public void m75342L7() {
        C14123t.m54263b().m54276n(this.f69881G1);
        C14123t.m54264f(this);
    }

    /* renamed from: M7 */
    public void m75344M7() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this.f69880G);
            return;
        }
        if (VoiceCallManager.m32820i0()) {
            C6518a.m23606k(this, "正在语音通话，请稍后再试").m23623s();
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87331y0(this, 2));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* renamed from: T7 */
    public void m75356T7() {
        Intent intentM84911qa = ResourceSelectorFragment.m84911qa(this);
        if (intentM84911qa != null) {
            startActivityForResult(intentM84911qa, 65319);
        }
        C21592x.m85366d().m85374i(this.f69875D1);
    }

    /* renamed from: X7 */
    public void m75366X7() {
        m75322y9();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Y */
    public void mo29777Y() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(f69863j2);
        if (fragmentFindFragmentByTag != null) {
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag);
        }
        this.f69895T = false;
        C23913a.m97466G0(this.f69957y1);
        m75236F8();
    }

    /* renamed from: d8 */
    public boolean m75372d8(List<AlbumItem> a11, List<AlbumItem> b11) {
        if (a11.size() != b11.size()) {
            return false;
        }
        Boolean boolValueOf = Boolean.TRUE;
        for (int i11 = 0; i11 < a11.size(); i11++) {
            String mediaUrl = a11.get(i11).getMediaUrl();
            Boolean bool = Boolean.FALSE;
            int i12 = 0;
            while (true) {
                if (i12 >= b11.size()) {
                    break;
                }
                if (TextUtils.equals(mediaUrl, b11.get(i12).getMediaUrl())) {
                    bool = Boolean.TRUE;
                    break;
                }
                i12++;
            }
            boolValueOf = Boolean.valueOf(boolValueOf.booleanValue() & bool.booleanValue());
        }
        return boolValueOf.booleanValue();
    }

    /* renamed from: d9 */
    public final void m75373d9(int noticeId) {
        String strM75408v8 = m75408v8(noticeId);
        if (strM75408v8 != null) {
            this.f69870B1.m77453F(strM75408v8).observe(this, new C19130q());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e9 */
    public final void m75376e9(int notifyType) {
        List<NotifyHistory> listM136021c = this.f69874D.m136021c(AccountManager.m97946E().m97969F().getUid(), notifyType);
        ArrayList arrayList = new ArrayList();
        for (NotifyHistory notifyHistory : listM136021c) {
            if (notifyHistory.getTop() != 1) {
                arrayList.add(notifyHistory);
            }
        }
        if (arrayList.size() > 30) {
            int size = arrayList.size() - 30;
            for (int i11 = 0; i11 < size; i11++) {
                NotifyHistory notifyHistory2 = (NotifyHistory) arrayList.get(i11);
                if (notifyHistory2 != null) {
                    this.f69874D.m136020b(notifyHistory2.getPuid(), notifyHistory2.getId(), notifyHistory2.getUuid(), notifyHistory2.getSourceType());
                }
            }
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: j1 */
    public void mo29785j1() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(f69863j2);
        if (fragmentFindFragmentByTag != null) {
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag);
        }
        this.f69895T = false;
        m75236F8();
    }

    /* renamed from: k9 */
    public final Bitmap m75392k9(Bitmap photoBM) {
        int width = photoBM.getWidth();
        int height = photoBM.getHeight();
        if (height < width) {
            if (height > 1080) {
                return C26097c.m106592r(photoBM, 1080);
            }
            return photoBM;
        }
        if (width > 1080) {
            return C26097c.m106594t(photoBM, 1080);
        }
        return photoBM;
    }

    /* renamed from: l9 */
    public final void m75394l9(String data) {
        if (!TextUtils.isEmpty(data)) {
            EventBus.getDefault().post(new C32548f(-4));
            String strM75396m8 = m75396m8(data);
            if (strM75396m8 != null) {
                this.f69870B1.m77459L(strM75396m8).observe(this, new C19120m());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x04b1  */
    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @RequiresApi(api = 19)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        Attachment attachment;
        ArrayList parcelableArrayListExtra;
        ArrayList parcelableArrayListExtra2;
        ArrayList parcelableArrayListExtra3;
        Parcelable[] parcelableArrayExtra;
        RemindBean remindBean;
        List<Attachment> parcelableArrayListExtra4;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        JCameraResult jCameraResult;
        super.onActivityResult(requestCode, resultCode, data);
        boolean z11 = true;
        if (requestCode == 65313) {
            if (resultCode == -1 && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null) {
                int optMode = jCameraResult.getOptMode();
                if (optMode == 1) {
                    List<Uri> imageUris = jCameraResult.getImageUris();
                    if (imageUris != null && !imageUris.isEmpty()) {
                        Iterator<Uri> it = imageUris.iterator();
                        while (it.hasNext()) {
                            String schemeSpecificPart = it.next().getSchemeSpecificPart();
                            AlbumItem albumItem = new AlbumItem();
                            albumItem.setMediaPath(schemeSpecificPart);
                            this.f69938p.add(albumItem);
                        }
                        new File(imageUris.get(imageUris.size() - 1).getSchemeSpecificPart());
                        f69858e2++;
                        m75318x7();
                    } else {
                        return;
                    }
                } else {
                    if (optMode == 2) {
                        m75242H9(jCameraResult.getVideoUri());
                    }
                    z11 = false;
                }
            } else {
                z11 = false;
            }
        } else if (requestCode == 65314) {
            if (resultCode == -1) {
                this.f69938p = (List) data.getSerializableExtra(C41240a.f149751n);
                m75318x7();
                f69858e2 = this.f69938p.size();
            }
        } else if (requestCode == 65315) {
            if (resultCode == -1) {
                this.f69938p = (List) data.getSerializableExtra(C41240a.f149751n);
                m75318x7();
                f69858e2 = this.f69938p.size();
            }
        } else {
            if (requestCode == 65300 && data != null) {
                if (resultCode == -1) {
                    ArrayList parcelableArrayListExtra5 = data.getParcelableArrayListExtra("selectedItems");
                    ArrayList parcelableArrayListExtra6 = data.getParcelableArrayListExtra("selectedClazzItems");
                    if (parcelableArrayListExtra6 != null) {
                        this.f69948u.list_clazz.clear();
                        this.f69948u.list_clazz.addAll(parcelableArrayListExtra6);
                        this.f69890P.clear();
                        this.f69890P.addAll(parcelableArrayListExtra6);
                    }
                    if (parcelableArrayListExtra5 != null) {
                        this.f69948u.setPersonList(parcelableArrayListExtra5, 7);
                        this.f69889O.clear();
                        this.f69889O.addAll(parcelableArrayListExtra5);
                    }
                }
            } else if (requestCode == 65366 && data != null) {
                if (resultCode == -1) {
                    ArrayList parcelableArrayListExtra7 = data.getParcelableArrayListExtra("selectedItems");
                    ArrayList parcelableArrayListExtra8 = data.getParcelableArrayListExtra("selectedClazzItems");
                    if (parcelableArrayListExtra8 != null) {
                        this.f69950v.list_clazz.clear();
                        this.f69950v.list_clazz.addAll(parcelableArrayListExtra8);
                        this.f69890P.clear();
                        this.f69890P.addAll(parcelableArrayListExtra8);
                    }
                    if (parcelableArrayListExtra7 != null) {
                        this.f69950v.setPersonList(parcelableArrayListExtra7, 7);
                        this.f69889O.clear();
                        this.f69889O.addAll(parcelableArrayListExtra7);
                    }
                }
            } else if (requestCode == 65317 && data != null) {
                if (resultCode == -1) {
                    String stringExtra = data.getStringExtra("_note_data_holder_id");
                    ArrayList arrayList = new ArrayList();
                    if (!TextUtils.isEmpty(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                        arrayList.addAll(selectNoteData);
                    }
                    if (!arrayList.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Parcelable parcelable = (Parcelable) it2.next();
                            if (parcelable instanceof NoteBook) {
                                Attachment attachmentM54309e = C14130c.m54309e((NoteBook) parcelable);
                                if (attachmentM54309e != null) {
                                    arrayList2.add(attachmentM54309e);
                                }
                            } else if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                                arrayList2.add(C13449m.m51837a(this, (Note) parcelable, AccountManager.m97946E().m97969F()));
                            }
                        }
                        m75390k7(arrayList2);
                        m75347Q6();
                        m75224A9();
                        m75318x7();
                    } else {
                        return;
                    }
                }
            } else if (requestCode == 65348 && data != null) {
                if (resultCode == -1) {
                    List<ConversationInfo> parcelableArrayListExtra9 = data.getParcelableArrayListExtra("selectedItems");
                    if (parcelableArrayListExtra9 != null) {
                        m75352S6(parcelableArrayListExtra9);
                    }
                    m75347Q6();
                    m75224A9();
                }
            } else if (requestCode == 65320 && data != null) {
                ArrayList<Attachment> parcelableArrayListExtra10 = data.getParcelableArrayListExtra("attachmentList");
                if (parcelableArrayListExtra10 != null) {
                    m75370c7(parcelableArrayListExtra10);
                    m75347Q6();
                    m75224A9();
                    m75318x7();
                }
            } else if (requestCode == 65346) {
                if (resultCode == -1 && data != null) {
                    m75386i7((Attachment) data.getParcelableExtra("attachment"));
                    m75347Q6();
                    m75224A9();
                    m75318x7();
                }
            } else if (requestCode == 65320) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra4 = data.getParcelableArrayListExtra("attachmentList")) != null) {
                    m75390k7(parcelableArrayListExtra4);
                    m75347Q6();
                    m75224A9();
                }
            } else if (requestCode == 62247) {
                if (resultCode == -1 && data != null && (remindBean = (RemindBean) data.getParcelableExtra("reminder")) != null) {
                    AttRemind attRemind = new AttRemind();
                    attRemind.setHappenTime(remindBean.happenTime.longValue());
                    attRemind.setRemindContent(remindBean.remindContent);
                    attRemind.setCreatTime(remindBean.getCreatTime().longValue());
                    attRemind.setRemindId(remindBean.getId());
                    attRemind.setRemindTime(remindBean.getRemindTime().longValue());
                    attRemind.setRemindBean(remindBean);
                    Attachment attachment2 = new Attachment();
                    attachment2.setAttachmentType(27);
                    attachment2.setAtt_remind(attRemind);
                    m75304r7(attachment2);
                    m75224A9();
                }
            } else if (requestCode == 1) {
                if (resultCode == 101) {
                    NoticeRemindInfo noticeRemindInfo = (NoticeRemindInfo) data.getParcelableExtra("noticeRemindInfo");
                    this.f69897V = noticeRemindInfo;
                    if (noticeRemindInfo != null) {
                        m75318x7();
                    }
                }
            } else if (requestCode == 61222 && resultCode == -1) {
                if (f69858e2 >= this.f69944s) {
                    C6518a.m23606k(this, String.format(getString(C8207R.string.choose_pic_max_count), Integer.valueOf(this.f69944s))).m23623s();
                    return;
                }
                ArrayList arrayList3 = (ArrayList) data.getSerializableExtra("selectedImages");
                if (arrayList3 != null) {
                    this.f69938p.clear();
                    this.f69938p.addAll(arrayList3);
                    if (this.f69938p.size() > 9) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList3.addAll(arrayList3.subList(0, 9));
                        this.f69938p.clear();
                        this.f69938p.addAll(arrayList4);
                    }
                    f69858e2 = this.f69938p.size();
                } else {
                    z11 = false;
                }
                m75347Q6();
            } else if (requestCode == 65331) {
                if (resultCode == -1) {
                    m75242H9(data.getData());
                    m75347Q6();
                }
            } else if (requestCode == 65332) {
                if (resultCode == -1) {
                    m75242H9(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
                }
            } else if (requestCode == 61252) {
                if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                    CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                    ArrayList arrayList5 = new ArrayList();
                    for (CxFile cxFile : cxFileArr) {
                        arrayList5.add(cxFile.uri());
                    }
                    UploadParams uploadParams = new UploadParams();
                    uploadParams.setDestination("/Upload-Files");
                    uploadParams.setMode(2);
                    startActivityForResult(C10363n.m39540a(this, arrayList5, uploadParams), 61225);
                }
            } else if (requestCode == 61225) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra3 = data.getParcelableArrayListExtra("data")) != null && !parcelableArrayListExtra3.isEmpty()) {
                    m75389j7(C10355f0.m39484i(parcelableArrayListExtra3));
                    m75347Q6();
                    m75224A9();
                }
            } else if (requestCode == 65299) {
                if (resultCode == -1 && data != null) {
                    Parcelable parcelableExtra = data.getParcelableExtra(C33665n.f128666z);
                    if (parcelableExtra instanceof SelPersonInfo) {
                        SelPersonInfo selPersonInfo = (SelPersonInfo) parcelableExtra;
                        this.f69948u = selPersonInfo;
                        m75257P8(selPersonInfo);
                    }
                }
                this.f69907a0.postDelayed(new RunnableC19094d0(), 200L);
            } else if (requestCode == 65367) {
                if (resultCode == -1 && data != null) {
                    Parcelable parcelableExtra2 = data.getParcelableExtra(C33665n.f128625A);
                    if (parcelableExtra2 instanceof SelPersonInfo) {
                        SelPersonInfo selPersonInfo2 = (SelPersonInfo) parcelableExtra2;
                        this.f69950v = selPersonInfo2;
                        m75258Q8(selPersonInfo2);
                    }
                }
                this.f69907a0.postDelayed(new RunnableC19097e0(), 200L);
            } else if (requestCode == 65360) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra2 = data.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra2.isEmpty()) {
                    Iterator it3 = parcelableArrayListExtra2.iterator();
                    while (it3.hasNext()) {
                        m75374e7((Attachment) it3.next());
                        m75347Q6();
                        m75224A9();
                    }
                }
            } else if (requestCode == 65361) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra.isEmpty()) {
                    Iterator it4 = parcelableArrayListExtra.iterator();
                    while (it4.hasNext()) {
                        m75377f7((Attachment) it4.next());
                        m75347Q6();
                        m75224A9();
                    }
                }
            } else if (requestCode == 65376 && data != null) {
                if (resultCode == -1 && (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(attachment);
                    m75390k7(arrayList6);
                    m75224A9();
                }
            } else if (requestCode == 65381) {
                if (resultCode == -1) {
                    this.f69929k1 = data.getStringExtra("replyMode");
                    this.f69931l1 = data.getIntExtra("allowComments", 0);
                    this.f69933m1 = data.getIntExtra(NoticeSettingsActivity.f70937C0, 0);
                    this.f69897V = (NoticeRemindInfo) data.getParcelableExtra("noticeRemindInfo");
                    m75318x7();
                }
            } else if (requestCode == 61224 && resultCode == -1 && data != null) {
                m75357T8(data);
            }
            z11 = false;
        }
        if (z11) {
            this.f69911c.m61871d();
            m75318x7();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick(500L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        TextView textView = this.f69914d;
        if (v11 == textView) {
            C26119y.m106911a0(this, textView);
            onBackPressed();
        } else if (v11 == this.f69916e) {
            m75363V8();
        } else if (v11.getId() == C8207R.id.iv_operation) {
            m75360U8();
            if (this.f69895T) {
                int i11 = this.f69893R;
                if (i11 == 100) {
                    m75311u9();
                } else if (i11 == 101) {
                    m75410w9();
                }
            } else {
                int i12 = this.f69893R;
                if (i12 == 100) {
                    NoticeOperationFragment noticeOperationFragment = new NoticeOperationFragment();
                    Bundle bundle = new Bundle();
                    bundle.putInt("UI_FLAG", this.f69888N);
                    bundle.putInt("mFrom", this.f69952w);
                    noticeOperationFragment.setArguments(bundle);
                    noticeOperationFragment.m76197n9(this);
                    getSupportFragmentManager().beginTransaction().replace(C8207R.id.fl_footer_panel, noticeOperationFragment).commitAllowingStateLoss();
                    m75311u9();
                } else if (i12 == 101) {
                    m75236F8();
                    onKeyboardHiden();
                }
            }
        } else if (v11.getId() == C8207R.id.iv_remind) {
            if (this.f69888N == C10883e.f36830N) {
                m75239G9();
                m75236F8();
            } else {
                Intent intent = new Intent(this, (Class<?>) NoticeUnreadRemindActivity.class);
                intent.putExtra("noticeRemindInfo", this.f69897V);
                startActivityForResult(intent, 1);
            }
        } else if (v11.getId() == C8207R.id.iv_reply_mode) {
            Intent intent2 = new Intent(this, (Class<?>) NoticeSettingsActivity.class);
            intent2.putExtra("isLetter", MessageService.MSG_DB_COMPLETE.equals(C22775j0.m91367f(this.f69880G, "sendCandidate_xr", "0")));
            intent2.putExtra("replyMode", this.f69929k1);
            intent2.putExtra("allowComments", this.f69931l1);
            intent2.putExtra(NoticeSettingsActivity.f70937C0, this.f69933m1);
            intent2.putExtra("noticeRemindInfo", this.f69897V);
            intent2.putExtra("isRtf", false);
            startActivityForResult(intent2, f69855b2);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Timer timer = this.f69945s1;
        if (timer != null) {
            timer.cancel();
        }
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f69955x1 = System.currentTimeMillis();
        this.f69903Y.m91288a();
        this.f69903Y = null;
        C26119y.m106911a0(this, getCurrentFocus());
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
        this.f69955x1 = 0L;
        this.f69903Y = new C22758b(getApplicationContext());
        m75257P8(this.f69948u);
        m75258Q8(this.f69950v);
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Subscribe
    public void onStartDragReveiver(C33983e event) {
        if (event.m137265a() == this) {
            this.f69939p1 = event.m137268d();
            int iM137267c = event.m137267c();
            this.f69941q1 = iM137267c;
            this.f69902X0.m77504d(event.m137266b(), this.f69937o1.m77655r(this.f69939p1, iM137267c));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: v8 */
    public final String m75408v8(int noticeId) {
        ArrayList<Attachment> arrayListM75393l8 = m75393l8();
        if (arrayListM75393l8.isEmpty()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("noticeid", noticeId + "");
            JSONArray jSONArray = new JSONArray();
            Iterator<Attachment> it = arrayListM75393l8.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("activeid", C8280a.m31746a(next));
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("activeids", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: y7 */
    public final boolean m75412y7(String target) {
        if (target.length() == 0) {
            return true;
        }
        return !Pattern.compile("\\S").matcher(target).find();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: N3 */
    public void mo29768N3(SmileUtils.C10002a smileData) {
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Q1 */
    public void mo29772Q1(boolean remove) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: i3 */
    public void mo29784i3(ExpressionInfo expressionInfo) {
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: A */
    public void mo29745A() {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: K */
    public void mo29763K() {
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: S0 */
    public void mo29775S0() {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: f6 */
    public void mo29781f6(CharSequence text, ChatMsgReply chatMsgReply, InterfaceC24110v operable) {
    }
}
