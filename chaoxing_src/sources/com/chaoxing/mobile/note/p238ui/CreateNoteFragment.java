package com.chaoxing.mobile.note.p238ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.alibaba.android.arouter.launcher.C3731a;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.VideoConfig;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.attachment.model.AttRemind;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.bean.ExpressionInfo;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8780s3;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.C9874d4;
import com.chaoxing.mobile.chat.p217ui.C9922m;
import com.chaoxing.mobile.chat.p217ui.CreateRedPacketFragment;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.chat.p217ui.MyLocationMapActivity;
import com.chaoxing.mobile.chat.p217ui.PageType;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.downloadspecial.DialogC12073b;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.p230ui.AlbumGalleryActivity;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.live.C16621d3;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.login.C16756d;
import com.chaoxing.mobile.main.C16969g;
import com.chaoxing.mobile.note.C17300b;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.NoteText;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.dao.C17329a;
import com.chaoxing.mobile.note.dao.C17333e;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.C18504e;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.note.widget.C18991k0;
import com.chaoxing.mobile.note.widget.ContentTextView;
import com.chaoxing.mobile.note.widget.ContentView;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.robot.p247ui.widget.RobotExpandCollapseView;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.util.C22758b;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.util.C22800w;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.mark.LabelVersions;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.p264ui.RecordVoiceFragment;
import com.chaoxing.reminder.activity.AddRemindActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.gson.C26941k;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import com.umeng.analytics.MobclickAgent;
import de.C32518b;
import dk.C32604b;
import dk.C32605c;
import dk.C32610h;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import ne.C37914j;
import nr.C38004i;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.apache.http.message.BasicNameValuePair;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41240a;
import p1063wv.C41243d;
import p1156zg.C41939h;
import p509d9.InterfaceC32467c;
import p578fh.C33065c;
import p629hj.C33646i;
import p716kf.C35305a;
import p881qd.C39278d;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import q50.InterfaceC39210l;
import tf.C40279a;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateNoteFragment extends BaseFragment2 implements InterfaceC32467c, View.OnClickListener, InterfaceC9915k3, RecordVoiceFragment.InterfaceC23926j, View.OnTouchListener, C16969g.a, ContentTextView.InterfaceC18757h {

    /* renamed from: A2 */
    public static final int f63262A2 = 65346;

    /* renamed from: B2 */
    public static final int f63263B2 = 65348;

    /* renamed from: C2 */
    public static final int f63264C2 = 40976;

    /* renamed from: D2 */
    public static final int f63265D2 = 65321;

    /* renamed from: E2 */
    public static String f63266E2 = "operation";

    /* renamed from: F2 */
    public static String f63267F2 = "voice";

    /* renamed from: G2 */
    public static int f63268G2 = 65335;

    /* renamed from: f2 */
    public static final int f63269f2 = 62226;

    /* renamed from: g2 */
    public static final int f63270g2 = 62241;

    /* renamed from: h2 */
    public static final int f63271h2 = 62242;

    /* renamed from: i2 */
    public static final int f63272i2 = 888;

    /* renamed from: j2 */
    public static final int f63273j2 = 62245;

    /* renamed from: k2 */
    public static final int f63274k2 = 62246;

    /* renamed from: l2 */
    public static final int f63275l2 = 62247;

    /* renamed from: m2 */
    public static final int f63276m2 = 61222;

    /* renamed from: n2 */
    public static final int f63277n2 = 65315;

    /* renamed from: o2 */
    public static final int f63278o2 = 62272;

    /* renamed from: p2 */
    public static final int f63279p2 = 65360;

    /* renamed from: q2 */
    public static final int f63280q2 = 65361;

    /* renamed from: r2 */
    public static int f63281r2 = 65331;

    /* renamed from: s2 */
    public static final int f63282s2 = 65332;

    /* renamed from: t2 */
    public static final int f63283t2 = 99999;

    /* renamed from: u2 */
    public static String f63284u2 = null;

    /* renamed from: v2 */
    public static final int f63285v2 = 0;

    /* renamed from: w2 */
    public static final int f63286w2 = 2;

    /* renamed from: x2 */
    public static final int f63287x2 = 65317;

    /* renamed from: y2 */
    public static final int f63288y2 = 65320;

    /* renamed from: z2 */
    public static final int f63289z2 = 65319;

    /* renamed from: A1 */
    public TextView f63291A1;

    /* renamed from: B */
    public Note f63292B;

    /* renamed from: B1 */
    public TextView f63293B1;

    /* renamed from: C0 */
    public View f63295C0;

    /* renamed from: C1 */
    public boolean f63296C1;

    /* renamed from: D */
    public boolean f63297D;

    /* renamed from: D1 */
    public boolean f63298D1;

    /* renamed from: E */
    public C17337i f63299E;

    /* renamed from: E1 */
    public int f63300E1;

    /* renamed from: F */
    public C17335g f63301F;

    /* renamed from: F1 */
    public RecordVoiceFragment f63302F1;

    /* renamed from: G */
    public C17334f f63303G;

    /* renamed from: H */
    public C40302u f63305H;

    /* renamed from: I */
    public TextView f63307I;

    /* renamed from: J */
    public TextView f63309J;

    /* renamed from: K */
    public TextView f63311K;

    /* renamed from: K1 */
    public C8700c4 f63312K1;

    /* renamed from: L */
    public ViewGroup f63313L;

    /* renamed from: M */
    public ViewGroup f63315M;

    /* renamed from: M1 */
    public ImageView f63316M1;

    /* renamed from: N */
    public ImageView f63317N;

    /* renamed from: O */
    public ImageView f63319O;

    /* renamed from: P */
    public ImageView f63321P;

    /* renamed from: P0 */
    public NoteOperationFragment f63322P0;

    /* renamed from: P1 */
    public View f63323P1;

    /* renamed from: Q */
    public ImageView f63324Q;

    /* renamed from: Q1 */
    public String f63325Q1;

    /* renamed from: R */
    public ImageView f63326R;

    /* renamed from: R1 */
    public PageMark f63327R1;

    /* renamed from: S */
    public ImageView f63328S;

    /* renamed from: S1 */
    public CBook f63329S1;

    /* renamed from: T */
    public NoteBook f63330T;

    /* renamed from: U */
    public ScrollView f63332U;

    /* renamed from: U1 */
    public String f63333U1;

    /* renamed from: V0 */
    public C17300b f63335V0;

    /* renamed from: V1 */
    public String f63336V1;

    /* renamed from: W1 */
    public int f63339W1;

    /* renamed from: X */
    public Note f63340X;

    /* renamed from: X0 */
    public int f63341X0;

    /* renamed from: X1 */
    public String f63342X1;

    /* renamed from: Y */
    public Timer f63343Y;

    /* renamed from: Y0 */
    public C9874d4 f63344Y0;

    /* renamed from: Y1 */
    public String f63345Y1;

    /* renamed from: Z */
    public ImageView f63346Z;

    /* renamed from: Z0 */
    public C22758b f63347Z0;

    /* renamed from: Z1 */
    public String f63348Z1;

    /* renamed from: a0 */
    public ImageView f63349a0;

    /* renamed from: a1 */
    public SharedPreferences f63350a1;

    /* renamed from: b0 */
    public ViewGroup f63352b0;

    /* renamed from: c0 */
    public AttachmentViewLayout f63355c0;

    /* renamed from: d1 */
    public C18991k0 f63358d1;

    /* renamed from: e1 */
    public PopupWindow f63360e1;

    /* renamed from: f1 */
    public PopupWindow f63362f1;

    /* renamed from: g1 */
    public PopupWindow f63363g1;

    /* renamed from: h1 */
    public C17333e f63364h1;

    /* renamed from: i */
    public TextView f63365i;

    /* renamed from: j */
    public TextView f63367j;

    /* renamed from: k */
    public ContentView f63369k;

    /* renamed from: k1 */
    public TextView f63370k1;

    /* renamed from: l */
    public EditText f63371l;

    /* renamed from: m */
    public TextView f63373m;

    /* renamed from: n */
    public View f63375n;

    /* renamed from: n1 */
    public AlbumItem f63376n1;

    /* renamed from: o */
    public TextView f63377o;

    /* renamed from: o1 */
    public View f63378o1;

    /* renamed from: p */
    public PopupWindow f63379p;

    /* renamed from: q */
    public View f63381q;

    /* renamed from: r */
    public File f63383r;

    /* renamed from: s */
    public String f63385s;

    /* renamed from: t */
    public Animation f63387t;

    /* renamed from: t1 */
    public TextView f63388t1;

    /* renamed from: u */
    public Animation f63389u;

    /* renamed from: u1 */
    public String f63390u1;

    /* renamed from: v1 */
    public boolean f63392v1;

    /* renamed from: x */
    public View f63395x;

    /* renamed from: x1 */
    public View f63396x1;

    /* renamed from: y */
    public View f63397y;

    /* renamed from: y1 */
    public ViewOnClickListenerC18493b0 f63398y1;

    /* renamed from: z1 */
    public ViewOnClickListenerC18493b0 f63400z1;

    /* renamed from: v */
    public boolean f63391v = false;

    /* renamed from: w */
    public boolean f63393w = true;

    /* renamed from: z */
    public int f63399z = 32;

    /* renamed from: A */
    public Handler f63290A = new Handler();

    /* renamed from: C */
    public boolean f63294C = true;

    /* renamed from: V */
    public String f63334V = "";

    /* renamed from: W */
    public boolean f63337W = false;

    /* renamed from: W0 */
    public int f63338W0 = 0;

    /* renamed from: b1 */
    public Handler f63353b1 = new Handler();

    /* renamed from: c1 */
    public int f63356c1 = 0;

    /* renamed from: i1 */
    public boolean f63366i1 = false;

    /* renamed from: j1 */
    public boolean f63368j1 = false;

    /* renamed from: l1 */
    public boolean f63372l1 = false;

    /* renamed from: m1 */
    public long f63374m1 = 0;

    /* renamed from: p1 */
    public long f63380p1 = 0;

    /* renamed from: q1 */
    public String f63382q1 = "";

    /* renamed from: r1 */
    public List<String> f63384r1 = new ArrayList();

    /* renamed from: s1 */
    public ArrayList<ForwardPictureInfo> f63386s1 = null;

    /* renamed from: w1 */
    public boolean f63394w1 = true;

    /* renamed from: G1 */
    public boolean f63304G1 = false;

    /* renamed from: H1 */
    public int f63306H1 = 0;

    /* renamed from: I1 */
    public boolean f63308I1 = false;

    /* renamed from: J1 */
    public boolean f63310J1 = true;

    /* renamed from: L1 */
    public int f63314L1 = 0;

    /* renamed from: N1 */
    public int f63318N1 = 0;

    /* renamed from: O1 */
    public boolean f63320O1 = true;

    /* renamed from: T1 */
    public boolean f63331T1 = false;

    /* renamed from: a2 */
    public C14123t.a f63351a2 = new C17616c1();

    /* renamed from: b2 */
    public C14123t.a f63354b2 = new C17646m1();

    /* renamed from: c2 */
    public C17328d f63357c2 = new C17609a0();

    /* renamed from: d2 */
    public C21592x.a f63359d2 = new C17625f1();

    /* renamed from: e2 */
    public InterfaceC8101b f63361e2 = new C17643l1();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$a */
    public class C17608a implements C9874d4.b {
        public C17608a() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9874d4.b
        /* renamed from: a */
        public void mo29809a(String imagePath) {
            if (CreateNoteFragment.this.m68956zc() <= 0) {
                C6518a.m23606k(CreateNoteFragment.this.f26984e, "一篇笔记最多包含99999张图片哦").m23623s();
            } else {
                CreateNoteFragment.this.m68843gd(imagePath);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$a0 */
    public class C17609a0 extends C17328d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$a0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$position;

            public a(final int val$position) {
                this.val$position = val$position;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!CreateNoteFragment.this.m31661k9()) {
                    CreateNoteFragment.this.f63369k.m74107n(this.val$position, false);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$a0$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f63403a;

            public b(final int val$position) {
                this.f63403a = val$position;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                CreateNoteFragment.this.f63369k.m74100g(this.f63403a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$a0$c */
        public class c implements DialogInterface.OnClickListener {
            public c() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
            }
        }

        public C17609a0() {
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
        /* renamed from: C */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m68957C(int pos, NoteImage noteImage) {
            if (noteImage == null) {
                return;
            }
            ArrayList<NoteImage> noteImages = CreateNoteFragment.this.f63369k.getContentItems().getNoteImages();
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
                AlbumItem albumItem = new AlbumItem();
                albumItem.setMediaUrl(noteImage2.getImgUrl());
                File file = !TextUtils.isEmpty(localPath2) ? new File(localPath2) : null;
                if (file == null || !file.exists()) {
                    noteImage2.setLocalPath(null);
                }
                albumItem.setMediaPath(noteImage2.getLocalPath());
                if (TextUtils.isEmpty(noteImage2.getLocalPath())) {
                    albumItem.setFromServer(true);
                }
                albumItem.setUploadOriginal(noteImage2.isUploadOriginal());
                arrayList.add(albumItem);
            }
            if (pos < 0) {
                pos = i11;
            }
            Intent intent = new Intent();
            intent.setClass(CreateNoteFragment.this.f26984e, AlbumGalleryActivity.class);
            CreateNoteFragment.this.m68858ld(arrayList);
            intent.putExtra(C41240a.f149751n, arrayList);
            intent.putExtra("position", pos);
            intent.putExtra("previewMode", 1);
            CreateNoteFragment.this.startActivityForResult(intent, 65315);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: a */
        public void mo67082a(final int position) {
            CreateNoteFragment.this.f63304G1 = false;
            CreateNoteFragment.this.f63306H1 = 0;
            if (CreateNoteFragment.this.f63294C) {
                new CustomerDialog(CreateNoteFragment.this.f26984e).m24858C("删除图片后将无法恢复！\n确认删除？").m24864I(EditorForHtmlFragment.f41743O1, new c()).m24869N("删除", new b(position)).show();
            }
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: i */
        public void mo67090i(NoteImage noteImage, int position) {
            CreateNoteFragment.this.f63304G1 = false;
            CreateNoteFragment.this.f63306H1 = 0;
            if (!CreateNoteFragment.this.f63294C) {
                CreateNoteFragment.this.m68852jd(true);
            }
            CreateNoteFragment.this.f63369k.m74107n(position + 1, false);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: j */
        public void mo67091j(NoteText noteText, final int position) {
            CreateNoteFragment.this.f63304G1 = false;
            CreateNoteFragment.this.f63306H1 = 0;
            if (CreateNoteFragment.this.f63294C) {
                CreateNoteFragment.this.f63353b1.postDelayed(new a(position), 100L);
            } else {
                CreateNoteFragment.this.m68852jd(true);
                CreateNoteFragment.this.f63369k.m74107n(position, true);
            }
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: k */
        public void mo67092k() {
            CreateNoteFragment.this.m68945rc();
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: p */
        public void mo67097p(NoteImage noteImage, int position) {
            m68957C(position / 2, noteImage);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: v */
        public void mo67103v() {
            CreateNoteFragment.this.m68822Zb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$a1 */
    public class C17610a1 implements C17300b.b<Note> {
        public C17610a1() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Note> mo51565a() {
            return Note.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Note note) {
            return C14130c.m54308d(CreateNoteFragment.this.f26984e, note, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$b */
    public class C17611b implements TextWatcher {
        public C17611b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11 != null) {
                String string = s11.toString();
                if (string.length() > 200) {
                    CreateNoteFragment.this.f63371l.setText(string.substring(0, 200));
                    CreateNoteFragment.this.f63371l.setSelection(200);
                    C6518a.m23606k(CreateNoteFragment.this.f26984e, "标题限200字").m23623s();
                }
            }
            CreateNoteFragment.this.f63304G1 = true;
            CreateNoteFragment createNoteFragment = CreateNoteFragment.this;
            createNoteFragment.f63306H1 = createNoteFragment.f63371l.getSelectionEnd();
            CreateNoteFragment.this.m68822Zb();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$b0 */
    public class C17612b0 implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ Note f63408a;

        /* renamed from: b */
        public final /* synthetic */ boolean f63409b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$b0$a */
        public class a implements InterfaceC40499d<TData<String>> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(TData<String> data) {
                CreateNoteFragment.this.m68733Ad(data);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        }

        public C17612b0(final Note val$note, final boolean val$isAutoSave) {
            this.f63408a = val$note;
            this.f63409b = val$isAutoSave;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            if (C26119y.m106919e0(CreateNoteFragment.this.f26984e) || this.f63408a.getEditStatus() == 2) {
                return;
            }
            CreateNoteFragment.this.m68746Dd();
            CreateNoteFragment.this.m68742Cd();
            if (!CreateNoteFragment.this.f63337W) {
                if (this.f63409b) {
                    return;
                }
                CreateNoteFragment.this.m68892vc();
                return;
            }
            C20740h.m82046l().m82054h(CreateNoteFragment.this.f26984e, CreateNoteFragment.this.f63330T);
            CreateNoteFragment.this.f63301F.m67246I((Note) C22765e0.m91329a(this.f63408a));
            CreateNoteFragment.f63284u2 = null;
            if (this.f63408a.getEditStatus() != 0) {
                CreateNoteFragment.this.f63334V = UUID.randomUUID().toString();
                C17373o.m67576n(CreateNoteFragment.this.f26984e).m67579j(this.f63408a.getCid(), new a());
                if (CreateNoteFragment.this.f63372l1 && CreateNoteFragment.this.f63341X0 != C10883e.f36814A) {
                    CreateNoteFragment.this.f63377o.setText(CreateNoteFragment.this.getString(C8207R.string.note_isending));
                    return;
                }
            }
            if (CreateNoteFragment.this.f63372l1) {
                CreateNoteFragment.this.m68877rd();
            }
            if (CreateNoteFragment.this.f63341X0 == C10883e.f36814A) {
                NoteInfo noteInfoM68818Yb = CreateNoteFragment.this.m68818Yb(this.f63408a);
                if (!CreateNoteFragment.this.f63297D) {
                    EventBus.getDefault().post(new C32610h(noteInfoM68818Yb, true));
                } else if (CreateNoteFragment.this.f63341X0 == C10883e.f36814A && CreateNoteFragment.this.f63297D) {
                    EventBus.getDefault().post(new C32610h(noteInfoM68818Yb, false));
                }
            }
            if (CreateNoteFragment.this.f63341X0 == C10883e.f36861j) {
                C6518a.m23605j(CreateNoteFragment.this.f26984e, C8207R.string.forward_successful).m23623s();
            }
            CreateNoteFragment.this.m68832cd(this.f63408a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$b1 */
    public class DialogInterfaceOnClickListenerC17613b1 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17613b1() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateNoteFragment.this.m68948uc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$c */
    public class ViewOnTouchListenerC17614c implements View.OnTouchListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateNoteFragment.this.f63304G1 = true;
                CreateNoteFragment createNoteFragment = CreateNoteFragment.this;
                createNoteFragment.f63306H1 = createNoteFragment.f63371l.getSelectionStart();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public ViewOnTouchListenerC17614c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            CreateNoteFragment.this.f63353b1.postDelayed(new a(), 1L);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$c0 */
    public class C17615c0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ Note f63414a;

        /* renamed from: b */
        public final /* synthetic */ String f63415b;

        public C17615c0(final Note val$note, final String val$threadInfo) {
            this.f63414a = val$note;
            this.f63415b = val$threadInfo;
        }

        /* renamed from: a */
        public Void m68961a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f63414a.getEditStatus() != 2) {
                if (CreateNoteFragment.this.f63337W) {
                    this.f63414a.setRelationId("");
                }
                if (!CreateNoteFragment.this.f63337W) {
                    CreateNoteFragment.this.f63301F.m67244G(this.f63414a, this.f63415b);
                } else {
                    CreateNoteFragment.this.f63299E.m67296G(this.f63414a, this.f63415b);
                }
                if (!CreateNoteFragment.this.f63297D) {
                    NoteBook noteBook = CreateNoteFragment.this.f63330T;
                    if (noteBook == null) {
                        noteBook = new NoteBook();
                        noteBook.setCid("");
                        noteBook.setName("根目录");
                        noteBook.setOpenedState(0);
                        noteBook.setOperable(1);
                        noteBook.setDisplayable(1);
                    }
                    if (CreateNoteFragment.this.f63341X0 != C10883e.f36836T && CreateNoteFragment.this.f63341X0 != C10883e.f36846b0) {
                        new C17329a().m67111d(CreateNoteFragment.this.f26984e, noteBook);
                        new C15932u().m61540h(CreateNoteFragment.this.f26984e, noteBook);
                        if (CreateNoteFragment.this.f63330T != null) {
                            C18504e.m72616j(CreateNoteFragment.this.f26984e, CreateNoteFragment.this.f63330T);
                        } else {
                            C18504e.m72616j(CreateNoteFragment.this.f26984e, null);
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM68961a = m68961a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM68961a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$c1 */
    public class C17616c1 implements C14123t.a {
        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            C18504e.m72608b(CreateNoteFragment.this.f26984e, CreateNoteFragment.this, selectedGroup.get(0));
            CreateNoteFragment.this.f63292B.setEditStatus(5);
            CreateNoteFragment.this.f26984e.finish();
        }

        public C17616c1() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup == null || selectedGroup.size() <= 0) {
                return;
            }
            C18504e.m72608b(CreateNoteFragment.this.f26984e, CreateNoteFragment.this, selectedGroup.get(0));
            CreateNoteFragment.this.f63292B.setEditStatus(5);
            CreateNoteFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$d */
    public class C17617d implements InterfaceC40499d<NoteImage[]> {
        public C17617d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteImage[] noteImages) {
            if (noteImages == null || noteImages.length <= 0) {
                return;
            }
            CreateNoteFragment.this.f63369k.setAddRecentImage(true);
            CreateNoteFragment.this.f63369k.m74097d(noteImages);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$d0 */
    public class RunnableC17618d0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17618d0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ForwardPictureInfo> arrayList = CreateNoteFragment.this.f63386s1;
            if (arrayList != null && !arrayList.isEmpty()) {
                NoteImage[] noteImageArr = new NoteImage[CreateNoteFragment.this.f63386s1.size()];
                for (int i11 = 0; i11 < CreateNoteFragment.this.f63386s1.size(); i11++) {
                    ForwardPictureInfo forwardPictureInfo = CreateNoteFragment.this.f63386s1.get(i11);
                    if (!TextUtils.isEmpty(forwardPictureInfo.getLocalPath())) {
                        String localPath = forwardPictureInfo.getLocalPath();
                        NoteImage noteImage = new NoteImage();
                        noteImage.setLocalPath(localPath);
                        noteImage.setUploadOriginal(false);
                        noteImage.setCode(UUID.randomUUID().toString());
                        CreateNoteFragment.this.m68918Qc(noteImage);
                        noteImageArr[i11] = noteImage;
                    }
                }
                CreateNoteFragment.this.f63369k.m74097d(noteImageArr);
                CreateNoteFragment.this.f63386s1.clear();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$d1 */
    public class RunnableC17619d1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17619d1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoteFragment.this.m68924ad();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$e */
    public class C17620e implements InterfaceC40498c<NoteImage[]> {

        /* renamed from: a */
        public final /* synthetic */ String f63419a;

        public C17620e(final String val$filePath) {
            this.f63419a = val$filePath;
        }

        /* renamed from: a */
        public NoteImage[] m68963a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteImage[] noteImageArr = new NoteImage[1];
            if (CreateNoteFragment.this.f63305H.m163669p(this.f63419a) == null) {
                NoteImage noteImage = new NoteImage();
                noteImage.setLocalPath(this.f63419a);
                noteImage.setCode(UUID.randomUUID().toString());
                CreateNoteFragment.this.f63305H.m163673v(noteImage);
                noteImageArr[0] = noteImage;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteImageArr;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteImage[] doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteImage[] noteImageArrM68963a = m68963a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteImageArrM68963a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$e0 */
    public class RunnableC17621e0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17621e0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            View currentFocus = CreateNoteFragment.this.f26984e.getCurrentFocus();
            if (currentFocus != null) {
                C26119y.m106951u0(CreateNoteFragment.this.f26984e, currentFocus);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$e1 */
    public class RunnableC17622e1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17622e1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C23913a.m97492h0() != null) {
                CreateNoteFragment.this.f63292B.setTempAttachment(C23913a.m97492h0().m97566p0());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$f */
    public class RunnableC17623f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17623f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(CreateNoteFragment.this.f26984e)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int height = (int) (CreateNoteFragment.this.f63315M.getHeight() + C6514d.m23592a(CreateNoteFragment.this.f26984e, 136.0f));
            CreateNoteFragment createNoteFragment = CreateNoteFragment.this;
            createNoteFragment.f63344Y0.showAsDropDown(createNoteFragment.f63315M, 0, -height, 83);
            C6778g.m24682d().m24684b(CreateNoteFragment.this.f63344Y0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$f0 */
    public class RunnableC17624f0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17624f0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoteFragment.this.f63382q1 = "";
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$f1 */
    public class C17625f1 implements C21592x.a {
        public C17625f1() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> listSelected) {
            if (listSelected == null || listSelected.isEmpty()) {
                return;
            }
            CreateNoteFragment.this.m68771Jb(listSelected);
            CreateNoteFragment.this.m68737Bd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$g */
    public class RunnableC17626g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17626g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(CreateNoteFragment.this.f26984e)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                CreateNoteFragment.this.f63344Y0.dismiss();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$g0 */
    public class C17627g0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoteImage f63422a;

        public C17627g0(final NoteImage val$noteImage) {
            this.f63422a = val$noteImage;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteImage noteImage = this.f63422a;
            if (noteImage != null && !TextUtils.isEmpty(noteImage.code)) {
                C40302u.m163653k(CreateNoteFragment.this.getContext().getApplicationContext()).m163673v(this.f63422a);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$g1 */
    public class C17628g1 implements C16753a.c {
        public C17628g1() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            CreateNoteFragment.this.m68931hc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$h */
    public class C17629h implements C17300b.d {
        public C17629h() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.d
        /* renamed from: a */
        public void mo67001a() {
            CreateNoteFragment.this.m68924ad();
            CreateNoteFragment.this.m68822Zb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$h0 */
    public class C17630h0 implements PopupWindow.OnDismissListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$h0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (CreateNoteFragment.this.f63304G1) {
                    CreateNoteFragment.this.f63371l.requestFocus();
                    CreateNoteFragment.this.f63371l.requestFocusFromTouch();
                    CreateNoteFragment.this.f63371l.setSelection(CreateNoteFragment.this.f63306H1);
                    C26119y.m106951u0(CreateNoteFragment.this.f26984e, CreateNoteFragment.this.f63371l);
                } else {
                    CreateNoteFragment.this.f63369k.m74106m(CreateNoteFragment.this.f63369k.f68343i, CreateNoteFragment.this.f63369k.f68345k);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17630h0() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (CreateNoteFragment.this.f63330T == null || CreateNoteFragment.this.f63330T.getOpenedState() <= 0) {
                CreateNoteFragment.this.f63311K.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
            } else {
                CreateNoteFragment.this.f63311K.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
            }
            CreateNoteFragment.this.f63311K.setCompoundDrawablePadding(12);
            CreateNoteFragment.this.f63367j.setText(CreateNoteFragment.this.f26984e.getString(C8207R.string.create_group_complete));
            CreateNoteFragment.this.f63290A.postDelayed(new a(), 50L);
            CreateNoteFragment.this.m68822Zb();
            CreateNoteFragment.this.f63358d1 = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$h1 */
    public class C17631h1 implements C40279a.h {
        public C17631h1() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, CreateNoteFragment.this.getResources().getString(C8207R.string.pupop_window_local_file))) {
                CreateNoteFragment.this.m68815Xc();
            } else if (C26117w.m106852d(item, CreateNoteFragment.this.getResources().getString(C8207R.string.pc_file))) {
                CreateNoteFragment.this.m68764Hc();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$i */
    public class C17632i implements C17300b.b<Group> {
        public C17632i() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$i0 */
    public class DialogInterfaceOnClickListenerC17633i0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17633i0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateNoteFragment.this.mo29777Y();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$i1 */
    public class C17634i1 implements Observer<List<Object>> {
        public C17634i1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList == null || selectedCloudList.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : selectedCloudList) {
                if (obj instanceof CloudDiskFile1) {
                    arrayList.add((CloudDiskFile1) obj);
                } else if (obj instanceof Resource) {
                    arrayList2.add((Resource) obj);
                }
            }
            if (!arrayList.isEmpty()) {
                CreateNoteFragment.this.m68759Gb(arrayList);
            }
            if (!arrayList2.isEmpty()) {
                CreateNoteFragment.this.m68771Jb(arrayList2);
            }
            CreateNoteFragment.this.m68737Bd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$j */
    public class C17635j implements C17300b.b<Topic> {
        public C17635j() {
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<Topic> mo51565a() {
            return Topic.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(Topic pTopic) {
            Attachment attachmentM51853n = C13449m.m51853n(pTopic);
            ArrayList arrayList = new ArrayList();
            arrayList.add(attachmentM51853n);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$j0 */
    public class RunnableC17636j0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17636j0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoteFragment.this.f63322P0.setCurrentItem(0);
            CreateNoteFragment.this.f63352b0.setVisibility(0);
            CreateNoteFragment.this.f63295C0.setVisibility(8);
            CreateNoteFragment.this.f63321P.setVisibility(8);
            CreateNoteFragment.this.f63317N.setVisibility(8);
            CreateNoteFragment.this.f63319O.setVisibility(8);
            CreateNoteFragment.this.f63349a0.setImageResource(C25727R.drawable.icon_note_down);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$j1 */
    public class RunnableC17637j1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17637j1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C26119y.m106911a0(CreateNoteFragment.this.f26984e, CreateNoteFragment.this.f63371l);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$k */
    public class RunnableC17638k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17638k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CreateNoteFragment.this.f63327R1 == null) {
                CreateNoteFragment.this.m68934kd(true, false);
            } else {
                CreateNoteFragment.this.m68934kd(true, true);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$k0 */
    public class RunnableC17639k0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17639k0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CreateNoteFragment.this.f63379p != null && CreateNoteFragment.this.f63379p.isShowing()) {
                CreateNoteFragment.this.f63379p.dismiss();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$k1 */
    public class C17640k1 implements Observer<C32518b<TData<String>>> {
        public C17640k1() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            String message;
            if (tDataApiResponse.m132376g()) {
                if (!C26119y.m106919e0(CreateNoteFragment.this.f26984e)) {
                    CreateNoteFragment.this.f63375n.setVisibility(8);
                    CreateNoteFragment.this.m68923ac(true);
                    TData<String> tData = tDataApiResponse.f125855c;
                    if (tData != null) {
                        if (tData.getResult() == 1) {
                            CreateNoteFragment.this.f26984e.setResult(-1);
                            CreateNoteFragment.this.f26984e.finish();
                            return;
                        } else {
                            C6518a.m23606k(CreateNoteFragment.this.f26984e, tData.getErrorMsg()).m23623s();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d()) {
                CreateNoteFragment.this.f63375n.setVisibility(8);
                CreateNoteFragment.this.m68923ac(true);
                Throwable th2 = tDataApiResponse.f125856d;
                if (th2 != null) {
                    message = th2.getMessage();
                } else {
                    message = "发表失败";
                }
                C6518a.m23606k(CreateNoteFragment.this.f26984e, message).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$l */
    public class C17641l implements C17300b.b<TopicFolder> {

        /* renamed from: a */
        public final /* synthetic */ List f63433a;

        public C17641l(final List val$pGroupList) {
            this.f63433a = val$pGroupList;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<TopicFolder> mo51565a() {
            return TopicFolder.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(TopicFolder pTopicFolder) {
            Group group;
            List list = this.f63433a;
            if (list == null || list.size() <= 0) {
                group = null;
            } else {
                group = null;
                for (int i11 = 0; i11 < this.f63433a.size(); i11++) {
                    if (((Group) this.f63433a.get(i11)).getId().equals(String.valueOf(pTopicFolder.getCircleId()))) {
                        group = (Group) this.f63433a.get(i11);
                    }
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
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$l0 */
    public class C17642l0 extends AnimationAnimationListenerC23400a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$l0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateNoteFragment.this.f63379p.dismiss();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17642l0() {
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation arg0) {
            CreateNoteFragment.this.f63397y.post(new a());
            CreateNoteFragment.this.f63391v = false;
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            CreateNoteFragment.this.f63391v = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$l1 */
    public class C17643l1 implements InterfaceC8101b {
        public C17643l1() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int i11, Bundle bundle) {
            ArrayList<CloudDiskFile1> arrayListM39480g;
            if (i11 != 14720 || bundle == null || (arrayListM39480g = C10355f0.m39480g(bundle.getString("value"), AccountManager.m97946E().m97969F())) == null) {
                return;
            }
            CreateNoteFragment.this.m68759Gb(arrayListM39480g);
            CreateNoteFragment.this.m68737Bd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$m */
    public class C17644m implements C17300b.b<ConversationInfo> {
        public C17644m() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$m0 */
    public class C17645m0 implements ViewOnClickListenerC18493b0.a {
        public C17645m0() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            CreateNoteFragment.this.f63292B.setEditStatus(5);
            CreateNoteFragment.this.f26984e.setResult(-1);
            CreateNoteFragment.this.m68919Tc();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            if (!CreateNoteFragment.this.f63331T1) {
                CreateNoteFragment.this.f63301F.m67249L(CreateNoteFragment.this.f63292B);
                CreateNoteFragment.this.m68892vc();
            } else {
                CreateNoteFragment.this.f63301F.m67249L(CreateNoteFragment.this.f63292B);
                CreateNoteFragment.this.f63301F.m67243F(CreateNoteFragment.this.f63340X);
                CreateNoteFragment.this.m68892vc();
            }
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$m1 */
    public class C17646m1 implements C14123t.a {
        public C17646m1() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            CreateNoteFragment.this.m68749Eb(selectedGroup);
            CreateNoteFragment.this.m68737Bd();
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup != null && selectedGroup.size() > 0) {
                CreateNoteFragment.this.m68749Eb(selectedGroup);
                CreateNoteFragment.this.m68737Bd();
            }
            if (selectedFolder != null && selectedFolder.size() > 0) {
                if (otherGroup == null) {
                    return;
                }
                CreateNoteFragment.this.m68802Tb(selectedFolder, otherGroup);
                CreateNoteFragment.this.m68737Bd();
            }
            if (selectedTopic == null || selectedTopic.size() <= 0) {
                return;
            }
            CreateNoteFragment.this.m68798Sb(selectedTopic);
            CreateNoteFragment.this.m68737Bd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$n */
    public class C17647n implements C17300b.b<NoteBook> {
        public C17647n() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$n0 */
    public class C17648n0 implements ViewOnClickListenerC18493b0.a {
        public C17648n0() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            CreateNoteFragment.this.f63292B.setEditStatus(5);
            CreateNoteFragment.this.f26984e.setResult(-1);
            CreateNoteFragment.this.m68919Tc();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            CreateNoteFragment.this.f63301F.m67249L(CreateNoteFragment.this.f63292B);
            CreateNoteFragment.this.f26984e.finish();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$n1 */
    public class C17649n1 implements InterfaceC40499d<ArrayList<NoteBook>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$n1$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                CreateNoteFragment.this.m68899xd(v11);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$n1$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                CreateNoteFragment.this.m68899xd(v11);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$n1$c */
        public class c implements View.OnClickListener {
            public c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                CreateNoteFragment.this.m68760Gc();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$n1$d */
        public class d implements View.OnClickListener {
            public d() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                CreateNoteFragment.this.m68760Gc();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C17649n1() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<NoteBook> listAllNoteBook) {
            if (C26119y.m106919e0(CreateNoteFragment.this.f26984e) || listAllNoteBook == null || listAllNoteBook.size() <= 0) {
                return;
            }
            if (CreateNoteFragment.this.f63330T == null || CreateNoteFragment.this.f63330T.getOpenedState() <= 0) {
                CreateNoteFragment.this.f63311K.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
            } else {
                CreateNoteFragment.this.f63311K.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
            }
            CreateNoteFragment.this.f63311K.setCompoundDrawablePadding(12);
            if (CreateNoteFragment.this.f63341X0 == C10883e.f36814A) {
                CreateNoteFragment.this.f63309J.setOnClickListener(new a());
                CreateNoteFragment.this.f63311K.setOnClickListener(new b());
            } else {
                CreateNoteFragment.this.f63309J.setOnClickListener(new c());
                CreateNoteFragment.this.f63311K.setOnClickListener(new d());
            }
            C16969g.m65746l().m65766m();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$o */
    public class C17650o implements C17300b.b<Attachment> {
        public C17650o() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$o0 */
    public class DialogInterfaceOnClickListenerC17651o0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17651o0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (CreateNoteFragment.this.f63297D) {
                CreateNoteFragment.this.f63301F.m67249L(CreateNoteFragment.this.f63292B);
                CreateNoteFragment.this.f63301F.m67243F(CreateNoteFragment.this.f63340X);
                CreateNoteFragment.this.m68892vc();
            } else {
                CreateNoteFragment.this.f63301F.m67249L(CreateNoteFragment.this.f63292B);
            }
            CreateNoteFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$o1 */
    public class C17652o1 implements InterfaceC40498c<ArrayList<NoteBook>> {
        public C17652o1() {
        }

        /* renamed from: a */
        public ArrayList<NoteBook> m68973a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<NoteBook> arrayList = new ArrayList<>(CreateNoteFragment.this.f63303G.m67183J());
            if (!arrayList.isEmpty()) {
                NoteBook noteBook = new NoteBook();
                noteBook.setCid("");
                noteBook.setOpenedState(-1);
                noteBook.setName(CreateNoteFragment.this.getString(C8207R.string.comment_root_folder));
                arrayList.add(0, noteBook);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<NoteBook> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<NoteBook> arrayListM68973a = m68973a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM68973a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$p */
    public class C17653p implements C17300b.b<Attachment> {
        public C17653p() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$p0 */
    public class C17654p0 implements Observer<List<AlbumItem>> {
        public C17654p0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AlbumItem> albumItems) {
            CreateNoteFragment.this.m68754Fb(false, albumItems, false, "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$p1 */
    public class C17655p1 extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$p1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (System.currentTimeMillis() - CreateNoteFragment.this.f63380p1 > 3000) {
                    CreateNoteFragment.this.m68928ed(true);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public C17655p1() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            CreateNoteFragment.this.f63290A.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$q */
    public class C17656q implements C17300b.b<Attachment> {
        public C17656q() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$q0 */
    public class C17657q0 implements InterfaceC40499d<List<NoteImage>> {
        public C17657q0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoteImage> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            CreateNoteFragment.this.f63369k.m74097d((NoteImage[]) list.toArray(new NoteImage[list.size()]));
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$r */
    public class C17658r implements C17300b.b<Attachment> {
        public C17658r() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$r0 */
    public class C17659r0 implements InterfaceC40498c<List<NoteImage>> {

        /* renamed from: a */
        public final /* synthetic */ List f63455a;

        public C17659r0(final List val$listImage) {
            this.f63455a = val$listImage;
        }

        /* renamed from: a */
        public List<NoteImage> m68979a() {
            NoteImage noteImageM68819Yc;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (AlbumItem albumItem : this.f63455a) {
                if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal() && (noteImageM68819Yc = CreateNoteFragment.this.m68819Yc(albumItem)) != null) {
                    arrayList.add(noteImageM68819Yc);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoteImage> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoteImage> listM68979a = m68979a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM68979a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$s */
    public class C17660s implements C17300b.b<Attachment> {
        public C17660s() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$s0 */
    public class C17661s0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ Uri f63458a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$s0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$uploadAttachment;

            public a(final UploadAttachment val$uploadAttachment) {
                this.val$uploadAttachment = val$uploadAttachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateNoteFragment.this.m68772Jc(this.val$uploadAttachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17661s0(final Uri val$videoUri) {
            this.f63458a = val$videoUri;
        }

        /* renamed from: a */
        public Void m68981a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8780s3.m34062s(CreateNoteFragment.this.f26984e);
            CreateNoteFragment.this.f63290A.post(new a(C8780s3.m34059p(CreateNoteFragment.this.f26984e, this.f63458a, CreateNoteFragment.this.f63292B.getCid(), C10883e.f36851e)));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM68981a = m68981a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM68981a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$t */
    public class C17662t implements C17300b.b<Attachment> {
        public C17662t() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$t0 */
    public class DialogInterfaceOnClickListenerC17663t0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17663t0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$u */
    public class C17664u implements C17300b.b<Attachment> {
        public C17664u() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$u0 */
    public class DialogInterfaceOnClickListenerC17665u0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UploadAttachment f63463a;

        public DialogInterfaceOnClickListenerC17665u0(final UploadAttachment val$uploadAttachment) {
            this.f63463a = val$uploadAttachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateNoteFragment.this.m68920Vb(this.f63463a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$v */
    public class RunnableC17666v implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17666v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoteFragment.this.m68852jd(true);
            CreateNoteFragment.this.m68911Lc();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$v0 */
    public class RunnableC17667v0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17667v0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoteFragment.this.m68737Bd();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$w */
    public class C17668w implements C18991k0.f {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$w$a */
        public class a implements C18504e.d {
            public a() {
            }

            @Override // com.chaoxing.mobile.note.p238ui.C18504e.d
            /* renamed from: a */
            public void mo57058a(Group group, boolean success) {
                CreateNoteFragment.this.f63360e1.dismiss();
                if (success) {
                    CreateNoteFragment.this.f63292B.setEditStatus(5);
                    CreateNoteFragment.this.f26984e.finish();
                }
            }

            @Override // com.chaoxing.mobile.note.p238ui.C18504e.d
            /* renamed from: b */
            public void mo57059b(NoteBook noteBook, boolean success) {
                if (success) {
                    if ("-1".equals(noteBook.getCid()) || TextUtils.isEmpty(noteBook.getCid())) {
                        CreateNoteFragment.this.f63330T = null;
                    } else {
                        CreateNoteFragment.this.f63330T = noteBook;
                    }
                    if (CreateNoteFragment.this.f63330T != null) {
                        CreateNoteFragment.this.f63292B.setTag(CreateNoteFragment.this.f63330T.getTag());
                        CreateNoteFragment.this.f63292B.setNotebookCid(CreateNoteFragment.this.f63330T.getCid());
                    } else {
                        CreateNoteFragment.this.f63292B.setTag(null);
                        CreateNoteFragment.this.f63292B.setNotebookCid("");
                    }
                    CreateNoteFragment.this.m68751Ed();
                }
                CreateNoteFragment.this.f63360e1.dismiss();
            }
        }

        public C17668w() {
        }

        @Override // com.chaoxing.mobile.note.widget.C18991k0.f
        /* renamed from: a */
        public void mo57055a(final ForwardHistory forwardHistory) {
            C18504e.m72610d(CreateNoteFragment.this.f26984e, CreateNoteFragment.this, forwardHistory, new a(), true);
        }

        @Override // com.chaoxing.mobile.note.widget.C18991k0.f
        /* renamed from: b */
        public void mo57056b() {
            CreateNoteFragment.this.m68760Gc();
        }

        @Override // com.chaoxing.mobile.note.widget.C18991k0.f
        /* renamed from: c */
        public void mo57057c() {
            CreateNoteFragment.this.m68840fd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$w0 */
    public class C17669w0 implements InterfaceC40499d<NoteImage[]> {
        public C17669w0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteImage[] noteImages) {
            if (noteImages == null || noteImages.length <= 0) {
                return;
            }
            CreateNoteFragment.this.f63369k.m74097d(noteImages);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$x */
    public class C17670x implements C17300b.b<Attachment> {
        public C17670x() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$x0 */
    public class C17671x0 implements InterfaceC40498c<NoteImage[]> {

        /* renamed from: a */
        public final /* synthetic */ List f63469a;

        public C17671x0(final List val$selectedBmp) {
            this.f63469a = val$selectedBmp;
        }

        /* renamed from: a */
        public NoteImage[] m68986a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List list = this.f63469a;
            if (list != null && !list.isEmpty()) {
                NoteImage[] noteImageArr = new NoteImage[this.f63469a.size()];
                for (int i11 = 0; i11 < this.f63469a.size(); i11++) {
                    AlbumItem albumItem = (AlbumItem) this.f63469a.get(i11);
                    String mediaPath = albumItem.getMediaPath();
                    NoteImage noteImageM163669p = CreateNoteFragment.this.f63305H.m163669p(mediaPath);
                    if (noteImageM163669p == null) {
                        noteImageM163669p = new NoteImage();
                        noteImageM163669p.setLocalPath(mediaPath);
                        noteImageM163669p.setUploadOriginal(albumItem.isUploadOriginal());
                        noteImageM163669p.setCode(UUID.randomUUID().toString());
                        CreateNoteFragment.this.f63305H.m163673v(noteImageM163669p);
                    }
                    noteImageArr[i11] = noteImageM163669p;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return noteImageArr;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteImage[] doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteImage[] noteImageArrM68986a = m68986a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteImageArrM68986a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$y */
    public class C17672y implements C17300b.b<Attachment> {
        public C17672y() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$y0 */
    public class C17673y0 implements C17300b.b<CloudDiskFile1> {

        /* renamed from: a */
        public final /* synthetic */ List f63472a;

        public C17673y0(final List val$listSelected) {
            this.f63472a = val$listSelected;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: a */
        public Class<CloudDiskFile1> mo51565a() {
            return CloudDiskFile1.class;
        }

        @Override // com.chaoxing.mobile.note.C17300b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Attachment> mo51566b(CloudDiskFile1 attachment) {
            return (ArrayList) C10355f0.m39484i(this.f63472a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$z */
    public class C17674z implements C17300b.b<Attachment> {
        public C17674z() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.CreateNoteFragment$z0 */
    public class C17675z0 implements C17300b.b<Resource> {
        public C17675z0() {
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

    /* renamed from: cc */
    private void m68831cc() {
        this.f63310J1 = false;
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: A */
    public void mo29745A() {
        this.f63314L1 = 0;
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: B */
    public void mo29747B() {
        this.f63366i1 = true;
        this.f63368j1 = false;
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Q1 */
    public void mo29772Q1(boolean remove) {
        if (!remove) {
            if (this.f63338W0 == 0) {
                this.f63388t1.setVisibility(0);
                return;
            } else {
                this.f63388t1.setVisibility(8);
                return;
            }
        }
        this.f63388t1.setVisibility(8);
        this.f63366i1 = false;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(f63267F2);
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: id */
    public void m68932id() {
        m68928ed(true);
        Bundle bundle = new Bundle();
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("4");
        bundle.putParcelable("attachs", redPaperParam);
        bundle.putInt(C10883e.f36843a, C10883e.f36851e);
        C8107h.m31050e(this, CreateRedPacketFragment.class, bundle, 65346);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: j1 */
    public void mo29785j1() {
        this.f63366i1 = false;
        m68910Kc();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: v */
    public void mo29800v() {
        this.f63366i1 = false;
        this.f63369k.setIsEdit(true);
        this.f63370k1.setVisibility(8);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: w2 */
    public void mo29803w2() {
        this.f63368j1 = true;
    }

    @Override // com.chaoxing.mobile.note.widget.ContentTextView.InterfaceC18757h
    /* renamed from: y3 */
    public void mo68954y3(int selection, int position) {
        this.f63304G1 = false;
        this.f63306H1 = 0;
        ContentView contentView = this.f63369k;
        contentView.f68343i = position;
        contentView.f68344j = false;
        contentView.f68345k = selection;
    }

    /* renamed from: Ac */
    private List<String> m68732Ac() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ad */
    public void m68733Ad(Object object) {
        if (!this.f63372l1 || this.f63341X0 == C10883e.f36814A) {
            return;
        }
        this.f63375n.setVisibility(8);
        if (object == null) {
            return;
        }
        TData tData = (TData) object;
        if (isAdded()) {
            if (tData.getResult() != 1) {
                if (TextUtils.isEmpty(tData.getErrorMsg())) {
                    C6518a.m23606k(this.f26984e, "您当前网络状态不佳，请稍后再试").m23623s();
                    return;
                } else {
                    C6518a.m23606k(this.f26984e, tData.getErrorMsg()).m23623s();
                    return;
                }
            }
            if (this.f63341X0 == C10883e.f36846b0) {
                this.f63375n.setVisibility(0);
                m68823Zc();
                return;
            }
            C6518a.m23606k(this.f26984e, getString(C8207R.string.note_endingsuccess)).m23623s();
            if (this.f63372l1) {
                m68877rd();
            }
            if (this.f63341X0 == C10883e.f36861j) {
                C6518a.m23605j(this.f26984e, C8207R.string.forward_successful).m23623s();
            }
            m68832cd(this.f63292B);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Bd */
    public void m68737Bd() {
        this.f63335V0.m66999m(new C17629h());
        m68924ad();
        m68822Zb();
    }

    /* renamed from: Cb */
    private void m68740Cb(List<Attachment> lists) {
        this.f63335V0.m66989c(lists, new C17672y());
    }

    /* renamed from: Cc */
    private Attachment m68741Cc(Note note) {
        return C13449m.m51837a(this.f26984e, note, AccountManager.m97946E().m97969F());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cd */
    public void m68742Cd() {
        ArrayList<Attachment> attachment = this.f63292B.getAttachment();
        if (attachment == null || attachment.isEmpty()) {
            return;
        }
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setSid(this.f63292B.getCid());
        redPaperParam.setName(this.f63292B.getNoteTitle(this.f26984e));
        redPaperParam.setStype("4");
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<Attachment> it = attachment.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 19 && next.getAtt_red_packet() != null) {
                    AttRedPacket att_red_packet = next.getAtt_red_packet();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", att_red_packet.getId());
                    jSONObject.put("attachs", C41243d.m166798a().m107913D(redPaperParam));
                    jSONArray.put(jSONObject);
                }
            }
            if (jSONArray.length() > 0) {
                String strM87284ud = C21883s.m87284ud();
                HashMap map = new HashMap();
                map.put("redpacketAttach", jSONArray.toString());
                C18593k.m73108e(this.f26984e, strM87284ud, map, null);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Db */
    private void m68745Db(List<ConversationInfo> list) {
        this.f63335V0.m67000n(list, new C17644m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Dd */
    public void m68746Dd() {
        if (this.f63292B.getEditStatus() == 5) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<Attachment> attachment = this.f63292B.getAttachment();
        ArrayList arrayList2 = new ArrayList();
        if (attachment == null || attachment.isEmpty()) {
            return;
        }
        String strM107913D = null;
        for (Attachment attachment2 : attachment) {
            if (attachment2.getAttachmentType() == 27) {
                if (strM107913D == null) {
                    NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(this.f63292B);
                    noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                    noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
                    noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                    noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
                    NoteBook noteBook = this.f63330T;
                    if (noteBook != null) {
                        noteInfoConvertFromNote.setNotebookCid(noteBook.getCid());
                        noteInfoConvertFromNote.setNotebookName(this.f63330T.getName());
                    }
                    strM107913D = C41243d.m166798a().m107913D(C13449m.m51839b(this.f26984e, noteInfoConvertFromNote));
                }
                AttRemind att_remind = attachment2.getAtt_remind();
                if (att_remind != null) {
                    if (att_remind.getRemindId() != 0) {
                        C38004i.m156559j(this.f26984e, Long.valueOf(attachment2.getAtt_remind().getCreatTime()), strM107913D);
                    } else if (att_remind.getRemindBean() != null) {
                        arrayList2.add(attachment2);
                        arrayList.add(att_remind.getRemindBean());
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        List<RemindBean> listM156558i = C38004i.m156558i(this.f26984e, arrayList, strM107913D);
        Iterator it = arrayList2.iterator();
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Eb */
    public void m68749Eb(List<Group> list) {
        this.f63335V0.m66989c(list, new C17632i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ed */
    public void m68751Ed() {
        NoteBook noteBook = this.f63330T;
        if (noteBook == null || TextUtils.isEmpty(noteBook.getCid()) || TextUtils.equals(this.f63330T.getCid(), "-1")) {
            this.f63309J.setText("[" + this.f26984e.getString(C8207R.string.tab_note) + "]");
            this.f63311K.setText(getString(C8207R.string.comment_root_folder));
            this.f63307I.setVisibility(8);
        } else {
            if (this.f63330T.getOpenedState() == 1 || this.f63330T.getOpenedState() == 2 || this.f63330T.getOpenedState() != 3) {
                this.f63307I.setVisibility(8);
            } else {
                this.f63307I.setVisibility(8);
            }
            this.f63309J.setText("[" + this.f26984e.getString(C8207R.string.tab_note) + "]");
            this.f63311K.setText(this.f63330T.getName());
        }
        if (this.f63394w1) {
            return;
        }
        this.f63309J.setVisibility(8);
    }

    /* renamed from: Fc */
    private long m68755Fc(File file) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gb */
    public void m68759Gb(final List<CloudDiskFile1> listSelected) {
        if (listSelected == null) {
            return;
        }
        this.f63335V0.m66989c(listSelected, new C17673y0(listSelected));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gc */
    public void m68760Gc() {
        C18504e.m72614h(this.f26984e, this, "");
    }

    /* renamed from: Hb */
    private void m68763Hb(ArrayList<Note> listSelected) {
        this.f63335V0.m67000n(listSelected, new C17610a1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Hc */
    public void m68764Hc() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Ic */
    private void m68768Ic() {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(10);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setResourceFolderSelectable(true);
        cloudSelectRules.setChooseSuKe(1);
        cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(this, cloudSelectRules).observe(this, new C17634i1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jb */
    public void m68771Jb(List<Resource> listSelected) {
        this.f63335V0.m66989c(listSelected, new C17675z0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jc */
    public void m68772Jc(UploadAttachment uploadAttachment) {
        if (uploadAttachment == null || uploadAttachment.getAttachmentType() != 29) {
            return;
        }
        long fileLength = uploadAttachment.getAttachment().getAtt_video().getFileLength();
        if (C33960f.m137142r(this.f26984e) || !C33960f.m137136l(this.f26984e)) {
            m68920Vb(uploadAttachment);
            return;
        }
        String str = "正在使用非WiFi环境，将消耗" + m68953xc(fileLength) + "流量，是否继续";
        DialogC12073b dialogC12073b = new DialogC12073b(this.f26984e);
        dialogC12073b.setCanceledOnTouchOutside(false);
        dialogC12073b.m46576p(str).m46566A(this.f26984e.getString(C8207R.string.continuation), new DialogInterfaceOnClickListenerC17665u0(uploadAttachment)).m46582v(this.f26984e.getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC17663t0()).show();
    }

    /* renamed from: Kb */
    private void m68775Kb(Attachment attachmentLocation) {
        this.f63335V0.m66988b(attachmentLocation, new C17664u());
    }

    /* renamed from: Lb */
    private void m68778Lb(Attachment attachmentMicroCourse) {
        this.f63335V0.m66988b(attachmentMicroCourse, new C17670x());
    }

    /* renamed from: Mc */
    private void m68781Mc() {
        this.f63371l.setText(this.f63292B.getTitle());
        this.f63373m.setText(this.f63292B.getTitle());
        ContentItems contentItems = new ContentItems(this.f26984e);
        contentItems.setContentText(this.f63292B.getContent());
        this.f63369k.setContentItems(contentItems);
        ArrayList<Attachment> attachment = this.f63292B.getAttachment();
        if (attachment != null) {
            m68740Cb(attachment);
            m68737Bd();
        }
        m68852jd(false);
        this.f63399z = getResources().getInteger(C8207R.integer.title_maxLen);
        this.f63344Y0.m37963d(new C17608a());
        this.f63371l.addTextChangedListener(new C17611b());
        this.f63371l.setOnTouchListener(new ViewOnTouchListenerC17614c());
    }

    /* renamed from: Qb */
    private void m68791Qb(List<Attachment> lists) {
        this.f63335V0.m66989c(lists, new C17660s());
    }

    /* renamed from: Rb */
    private void m68794Rb(List<Attachment> list) {
        this.f63335V0.m66989c(list, new C17674z());
    }

    /* renamed from: Rc */
    private boolean m68795Rc() {
        ArrayList<Attachment> arrayListM66991e = this.f63335V0.m66991e();
        if (arrayListM66991e == null || arrayListM66991e.isEmpty()) {
            return false;
        }
        Iterator<Attachment> it = arrayListM66991e.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            if (next.getAttachmentType() == 26) {
                if (next.getAtt_voice() != null && TextUtils.isEmpty(next.getAtt_voice().getObjectId2())) {
                    return true;
                }
            } else if (next.getAttachmentType() == 29 && next.getAtt_video() != null && TextUtils.isEmpty(next.getAtt_video().getObjectId2())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sb */
    public void m68798Sb(List<Topic> list) {
        this.f63335V0.m66989c(list, new C17635j());
    }

    /* renamed from: Sc */
    private void m68799Sc(Intent data) {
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
        m68805Ub(attachment);
        m68737Bd();
        if (TextUtils.isEmpty(stringExtra2)) {
            return;
        }
        ContentItems contentItems = this.f63369k.getContentItems();
        contentItems.setContentText(contentItems.getContentText() + stringExtra2);
        ArrayList<Attachment> arrayListM66991e = this.f63335V0.m66991e();
        this.f63369k.m74105l(contentItems, (arrayListM66991e == null || arrayListM66991e.isEmpty()) ? 0 : arrayListM66991e.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Tb */
    public void m68802Tb(List<TopicFolder> list, List<Group> pGroupList) {
        this.f63335V0.m66989c(list, new C17641l(pGroupList));
    }

    /* renamed from: Ub */
    private void m68805Ub(Attachment attachmentVideo) {
        this.f63335V0.m66988b(attachmentVideo, new C17662t());
    }

    /* renamed from: Uc */
    private void m68806Uc() {
        this.f63292B.getCid();
        if (this.f63366i1) {
            this.f63314L1 = 1;
            EventBus.getDefault().post(new C32605c(true));
            return;
        }
        if (this.f63292B.getEditStatus() == 5) {
            if (!this.f63297D || this.f63331T1) {
                this.f63292B.setEditStatus(3);
            } else {
                this.f63292B.setEditStatus(1);
            }
        }
        if (this.f63331T1 && this.f63301F.m67271v(this.f63292B.getCid()) == null) {
            this.f63292B.setCid(UUID.randomUUID().toString());
        }
        m68951wc(true);
    }

    /* renamed from: Wb */
    private void m68811Wb(Attachment attachmentVoice) {
        this.f63335V0.m66988b(attachmentVoice, new C17653p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xc */
    public void m68815Xc() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(requireContext(), (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, f63278o2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Zb */
    public void m68822Zb() {
        if (!TextUtils.isEmpty(this.f63371l.getText().toString())) {
            m68923ac(true);
            return;
        }
        if (!this.f63369k.getContentItems().isEmpty()) {
            m68923ac(true);
            return;
        }
        if (this.f63366i1) {
            m68923ac(true);
            return;
        }
        ArrayList<Attachment> arrayListM66991e = this.f63335V0.m66991e();
        if (arrayListM66991e == null || arrayListM66991e.isEmpty()) {
            m68923ac(false);
        } else {
            m68923ac(true);
        }
    }

    /* renamed from: Zc */
    private void m68823Zc() {
        ArrayList arrayList = new ArrayList();
        C26941k c26941k = new C26941k();
        if (this.f63297D) {
            c26941k.m108259F("mark", 2);
        } else {
            c26941k.m108259F("mark", 1);
        }
        C26941k c26941k2 = new C26941k();
        c26941k2.m108260G("nId", this.f63292B.getCid());
        c26941k2.m108260G("uId", AccountManager.m97946E().m97969F().getPuid());
        c26941k2.m108260G("nTitle", this.f63292B.getTitle());
        c26941k2.m108260G("uName", AccountManager.m97946E().m97969F().getName());
        c26941k2.m108259F("createdTime", Long.valueOf(this.f63292B.getCreateTime()));
        c26941k2.m108259F(LabelVersions.MODIFY_TIME, Long.valueOf(this.f63292B.getUpdateTime()));
        c26941k.m108256B("note", c26941k2);
        arrayList.add(new BasicNameValuePair("json", c26941k.toString()));
        this.f63375n.setVisibility(0);
        C18593k.m73104a(this, this.f63333U1, RequestBody.create(MediaType.parse("text/plain"), c26941k.toString()), new C17640k1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cd */
    public void m68832cd(Note note) {
        if (!this.f63308I1) {
            this.f26984e.setResult(-1);
            this.f26984e.finish();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("noteAttachment", m68741Cc(note));
        intent.putExtra("noteId", note.getCid());
        PageMark pageMark = this.f63327R1;
        if (pageMark != null) {
            intent.putExtra(CReader.ARGS_PAGE_MARK, pageMark);
        }
        CBook cBook = this.f63329S1;
        if (cBook != null) {
            intent.putExtra(CReader.ARGS_CBOOK, cBook);
        }
        if (!TextUtils.isEmpty(this.f63336V1)) {
            intent.putExtra("other", this.f63336V1);
        }
        this.f26984e.setResult(-1, intent);
        this.f26984e.finish();
    }

    /* renamed from: ec */
    private void m68837ec() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(getActivity(), m68732Ac());
        c40279a.m163576z(this.f63309J);
        c40279a.m163574x(new C17631h1());
    }

    /* renamed from: hd */
    private void m68846hd() {
        startActivityForResult(new Intent(this.f26984e, (Class<?>) MyLocationMapActivity.class), 65360);
    }

    /* renamed from: ic */
    private void m68849ic() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putParcelableArrayList("mSelectedFixedItemList", new ArrayList<>());
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C8107h.m31050e(this, MyClassListFragment.class, bundle, 65361);
    }

    private void initView(View view) throws Resources.NotFoundException {
        this.f63332U = (ScrollView) view.findViewById(C8207R.id.scrollView);
        this.f63369k = (ContentView) view.findViewById(C8207R.id.contentView);
        this.f63313L = (ViewGroup) view.findViewById(C8207R.id.rl_note_body);
        AttachmentViewLayout attachmentViewLayout = (AttachmentViewLayout) view.findViewById(C8207R.id.view_forward_info);
        this.f63355c0 = attachmentViewLayout;
        attachmentViewLayout.setEditMode(true);
        this.f63355c0.setShowTailView(false);
        this.f63365i = (TextView) view.findViewById(C8207R.id.btnLeft);
        this.f63323P1 = view.findViewById(C8207R.id.note_title);
        this.f63307I = (TextView) view.findViewById(C8207R.id.iv_private_falg);
        this.f63309J = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f63311K = (TextView) view.findViewById(C8207R.id.tvTitle2);
        this.f63378o1 = view.findViewById(C8207R.id.viewTitleBar);
        this.f63367j = (TextView) view.findViewById(C8207R.id.btnRight);
        this.f63373m = (TextView) view.findViewById(C8207R.id.tvNoteTitle);
        this.f63371l = (EditText) view.findViewById(C8207R.id.etTitle);
        C16969g.m65746l().m65778y(this);
        this.f63365i.setVisibility(0);
        this.f63365i.setOnClickListener(this);
        this.f63367j.setOnClickListener(this);
        this.f63375n = view.findViewById(C8207R.id.loading_view);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvLoading);
        this.f63377o = textView;
        textView.setText("正在保存...");
        this.f63387t = AnimationUtils.loadAnimation(this.f26984e, C8207R.anim.slide_in_bottom);
        this.f63389u = AnimationUtils.loadAnimation(this.f26984e, C8207R.anim.slide_out_bottom);
        this.f63315M = (ViewGroup) view.findViewById(C8207R.id.vg_bottom);
        this.f63317N = (ImageView) view.findViewById(C8207R.id.iv_camera);
        this.f63321P = (ImageView) view.findViewById(C8207R.id.iv_pic_sel);
        this.f63324Q = (ImageView) view.findViewById(C8207R.id.iv_cloudsync);
        this.f63319O = (ImageView) view.findViewById(C8207R.id.iv_voice);
        this.f63326R = (ImageView) view.findViewById(C8207R.id.iv_delete);
        this.f63328S = (ImageView) view.findViewById(C8207R.id.iv_share);
        this.f63346Z = (ImageView) view.findViewById(C8207R.id.iv_keyboard_hidden);
        this.f63349a0 = (ImageView) view.findViewById(C8207R.id.iv_operation);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.iv_close);
        this.f63316M1 = imageView;
        imageView.setVisibility(8);
        this.f63352b0 = (ViewGroup) view.findViewById(C8207R.id.fl_footer_panel);
        this.f63295C0 = view.findViewById(C8207R.id.llkeyboard);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tvUploading);
        this.f63370k1 = textView2;
        textView2.setVisibility(8);
        TextView textView3 = (TextView) view.findViewById(C8207R.id.tv_unread_count);
        this.f63388t1 = textView3;
        textView3.setVisibility(8);
        this.f63396x1 = view.findViewById(C8207R.id.rlcover);
        this.f63291A1 = (TextView) view.findViewById(C8207R.id.tvTitle3);
        this.f63293B1 = (TextView) view.findViewById(C8207R.id.tvTitle4);
        this.f63396x1.setVisibility(8);
        this.f63396x1.setOnClickListener(this);
        this.f63317N.setOnClickListener(this);
        this.f63319O.setOnClickListener(this);
        this.f63321P.setOnClickListener(this);
        this.f63324Q.setOnClickListener(this);
        this.f63326R.setOnClickListener(this);
        this.f63328S.setOnClickListener(this);
        this.f63346Z.setOnClickListener(this);
        this.f63349a0.setOnClickListener(this);
        this.f63369k.setContentItemListener(this.f63357c2);
        this.f63369k.setOnContentTouchListener(this);
        this.f63373m.setOnClickListener(this);
        this.f63316M1.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jd */
    public void m68852jd(boolean editMode) {
        this.f63294C = editMode;
        this.f63367j.setVisibility(0);
        if (editMode) {
            this.f63304G1 = false;
            this.f63367j.setBackgroundColor(0);
            this.f63367j.setText(getString(C8207R.string.create_group_complete));
            this.f63373m.setVisibility(8);
            this.f63371l.setVisibility(0);
        } else {
            this.f63367j.setText("");
            this.f63373m.setVisibility(0);
            this.f63371l.setVisibility(8);
            this.f63373m.setText(this.f63371l.getText());
            C26119y.m106911a0(this.f26984e, this.f63371l);
        }
        if (editMode) {
            this.f63304G1 = false;
            this.f63306H1 = 0;
        }
        this.f63369k.m74111r(editMode, this.f63382q1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ld */
    public void m68858ld(List<AlbumItem> selectedBmp) {
        if (selectedBmp == null || selectedBmp.isEmpty()) {
            return;
        }
        for (AlbumItem albumItem : selectedBmp) {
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

    /* renamed from: n9 */
    public static /* synthetic */ List m68861n9(boolean z11, List list) {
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

    /* renamed from: pd */
    private void m68870pd(boolean show) {
        if (show && !this.f63379p.isShowing()) {
            this.f63379p.showAtLocation(this.f63395x, 80, 0, 0);
            C6778g.m24682d().m24684b(this.f63379p);
            this.f63397y.startAnimation(this.f63387t);
        } else {
            if (show || !this.f63379p.isShowing() || this.f63391v) {
                return;
            }
            this.f63389u.setAnimationListener(new C17642l0());
            this.f63397y.startAnimation(this.f63389u);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rd */
    public void m68877rd() {
        Intent intent = new Intent(this.f26984e, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("noteId", this.f63292B.getCid());
        NoteBook noteBook = this.f63330T;
        if (noteBook == null) {
            intent.putExtra("notebookCid", "");
            intent.putExtra("notebookName", "根目录");
        } else {
            intent.putExtra("notebookCid", noteBook.getCid());
            intent.putExtra("notebookName", this.f63330T.getName());
        }
        int i11 = this.f63341X0;
        if (i11 == C10883e.f36814A) {
            intent.putExtra(C10883e.f36843a, i11);
        }
        intent.putExtra("canClickTitle", true);
        intent.putExtra("showNoteDetail", this.f63372l1);
        startActivity(intent);
    }

    /* renamed from: sc */
    private void m68881sc() {
        this.f63290A.postDelayed(new RunnableC17639k0(), 210L);
    }

    /* renamed from: tc */
    private LiveData<List<AlbumItem>> m68885tc(List<Uri> uriList, final boolean isUploadOriginal) {
        if (uriList != null && !uriList.isEmpty()) {
            return Transformations.map(UriFile.factory().mo22841d().mo22829b(getContext(), uriList), new InterfaceC39210l() { // from class: com.chaoxing.mobile.note.ui.g
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return CreateNoteFragment.m68861n9(isUploadOriginal, (List) obj);
                }
            });
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.postValue(new ArrayList());
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: vc */
    public void m68892vc() {
        this.f26984e.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xd */
    public void m68899xd(View v11) {
        NoteBook noteBook = this.f63330T;
        if (noteBook == null || noteBook.getOpenedState() <= 0) {
            this.f63311K.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
        } else {
            this.f63311K.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
        }
        this.f63311K.setCompoundDrawablePadding(12);
        C26119y.m106911a0(this.f26984e, this.f63371l);
        m68910Kc();
        if (this.f63358d1 == null) {
            C18991k0 c18991k0 = new C18991k0();
            this.f63358d1 = c18991k0;
            this.f63360e1 = c18991k0.m74770d(this.f26984e);
        }
        this.f63358d1.m74775i(new C17668w());
        C18991k0 c18991k02 = this.f63358d1;
        NoteBook noteBook2 = this.f63330T;
        c18991k02.m74774h(noteBook2 == null ? "" : noteBook2.getCid());
        this.f63360e1.setOutsideTouchable(true);
        this.f63360e1.setOnDismissListener(new C17630h0());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 24 || i11 >= 26) {
            this.f63360e1.showAsDropDown(this.f63378o1);
        } else {
            int[] iArr = new int[2];
            this.f63378o1.getLocationInWindow(iArr);
            this.f63360e1.showAtLocation(this.f26984e.getWindow().getDecorView(), 0, 0, iArr[1] + this.f63378o1.getHeight() + 1);
        }
        this.f63367j.setText(RobotExpandCollapseView.f80426p);
        this.f63367j.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
        C6778g.m24682d().m24684b(this.f63360e1);
    }

    /* renamed from: yd */
    private void m68903yd() {
        startActivityForResult(new Intent(this.f26984e, (Class<?>) NoteLinkerActivity.class), f63268G2);
    }

    /* renamed from: Bc */
    public long m68908Bc() {
        return this.f63350a1.getLong("last_picture_time", 0L);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: C */
    public void mo29749C() {
        this.f63370k1.setVisibility(0);
        this.f63369k.setIsEdit(false);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: D4 */
    public C9922m mo29751D4() {
        return new C9922m(PageType.DEFAULT, null);
    }

    /* renamed from: Dc */
    public HashMap<String, String> m68909Dc() {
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

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: F1 */
    public void mo29754F1(int operation) {
        if (operation == C8207R.string.attach_video) {
            C22784o.m91417q(this.f26984e);
            return;
        }
        if (operation == C8207R.string.attach_take_pic) {
            m68756Fd();
            return;
        }
        if (operation == C8207R.string.attach_picture) {
            m68855kc();
            return;
        }
        if (operation == C8207R.string.attach_note) {
            C18599q.m73207K(this.f26984e, 65321, 65317, this.f63335V0.m66994h());
            return;
        }
        if (operation == C8207R.string.attach_vote) {
            return;
        }
        if (operation == C8207R.string.attach_my) {
            m68938nc();
            return;
        }
        if (operation == C8207R.string.attach_yun_pan) {
            m68768Ic();
            return;
        }
        if (operation == C8207R.string.attach_qa) {
            m68935lc();
            return;
        }
        if (operation == C8207R.string.attach_topic) {
            return;
        }
        if (operation == C8207R.string.attach_live) {
            m68828bc();
            return;
        }
        if (operation == C8207R.string.attach_sign_in) {
            m68940oc();
            return;
        }
        if (operation == C8207R.string.attach_preemptive_answer || operation == C8207R.string.attach_sel_person) {
            return;
        }
        if (operation == C8207R.string.attach_red_packet) {
            m68932id();
            return;
        }
        if (operation == C8207R.string.attach_group) {
            m68930gc();
            return;
        }
        if (operation == C8207R.string.attach_chat_group) {
            m68926dc();
            return;
        }
        if (operation == C8207R.string.attach_voice) {
            m68943qc();
            return;
        }
        if (operation == C8207R.string.attach_remind) {
            m68936mc();
            return;
        }
        if (operation == C8207R.string.attach_linker) {
            m68903yd();
            return;
        }
        if (operation == C8207R.string.attach_local_file) {
            m68837ec();
            return;
        }
        if (operation == C8207R.string.attach_location) {
            m68846hd();
        } else if (operation == C8207R.string.attach_microcourse) {
            m68849ic();
        } else if (operation == C8207R.string.attach_grade) {
            m68929fc();
        }
    }

    /* renamed from: Lc */
    public final void m68911Lc() {
        int i11;
        int i12 = this.f63356c1;
        if (i12 == -2) {
            this.f63371l.setFocusable(true);
            this.f63371l.requestFocusFromTouch();
            EditText editText = this.f63371l;
            editText.setSelection(editText.getText().length());
            this.f63306H1 = this.f63371l.getText().length();
            this.f63304G1 = true;
            return;
        }
        this.f63304G1 = false;
        this.f63306H1 = 0;
        this.f63369k.m74107n(i12, true);
        int childCount = this.f63369k.getChildCount();
        int i13 = this.f63356c1;
        if (i13 == -1 || i13 == (i11 = childCount - 1)) {
            this.f63332U.scrollTo(0, this.f63369k.getHeight());
        } else {
            if (i13 <= 0 || i13 >= i11) {
                return;
            }
            this.f63332U.scrollTo(0, this.f63369k.getChildAt(i13 + 1).getTop());
        }
    }

    /* renamed from: Mb */
    public final void m68912Mb(Attachment attachmentNote) {
        this.f63335V0.m66988b(attachmentNote, new C17656q());
    }

    /* renamed from: Nb */
    public final void m68913Nb(Attachment attachmentNoteBook) {
        this.f63335V0.m66988b(attachmentNoteBook, new C17658r());
    }

    /* renamed from: Nc */
    public final void m68914Nc() {
        if (this.f63394w1) {
            C40496a.m164887c().mo31222a(new C17652o1()).mo31204a(this, new C17649n1());
        }
    }

    /* renamed from: Ob */
    public final void m68915Ob(List<NoteBook> list) {
        this.f63335V0.m67000n(list, new C17647n());
    }

    /* renamed from: Oc */
    public void m68916Oc() {
        this.f63379p = new PopupWindow(this.f26984e);
        View viewInflate = this.f26984e.getLayoutInflater().inflate(C8207R.layout.choosemenuview, (ViewGroup) null);
        this.f63381q = viewInflate;
        this.f63397y = viewInflate.findViewById(C8207R.id.menuBtns);
        this.f63379p.setWidth(-1);
        this.f63379p.setHeight(-2);
        this.f63379p.setBackgroundDrawable(new BitmapDrawable());
        this.f63379p.setFocusable(true);
        this.f63379p.setOutsideTouchable(true);
        this.f63379p.setContentView(this.f63381q);
        Button button = (Button) this.f63381q.findViewById(C8207R.id.choose_camera);
        Button button2 = (Button) this.f63381q.findViewById(C8207R.id.choose_pick);
        Button button3 = (Button) this.f63381q.findViewById(C8207R.id.choose_canncel);
        button.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        this.f63397y.setOnClickListener(this);
        this.f63381q.findViewById(C8207R.id.rlMain).setOnClickListener(this);
    }

    /* renamed from: Pb */
    public final void m68917Pb(Attachment attachmentRedbags) {
        this.f63335V0.m66988b(attachmentRedbags, new C17650o());
    }

    /* renamed from: Tc */
    public final void m68919Tc() {
        if (!this.f63366i1) {
            m68951wc(false);
        } else {
            this.f63314L1 = 2;
            EventBus.getDefault().post(new C32605c(false));
        }
    }

    /* renamed from: Vc */
    public void m68921Vc() {
        AlbumItem albumItemM91292e = this.f63347Z0.m91292e(getActivity());
        this.f63376n1 = albumItemM91292e;
        if (albumItemM91292e == null) {
            return;
        }
        if (this.f63376n1.getTokenTime() > m68908Bc() && System.currentTimeMillis() - this.f63376n1.getTokenTime() <= 600000) {
            m68937md(this.f63376n1.getTokenTime());
            String mediaPath = this.f63376n1.getMediaPath();
            if (C26117w.m106867s(mediaPath)) {
                mediaPath = this.f63376n1.getMediaPath();
            }
            if (C26117w.m106867s(mediaPath)) {
                return;
            }
            ComponentCallbacks2C5403c.m17357H(this.f26984e).load(mediaPath).m17547m1(this.f63344Y0.f33024a);
            this.f63344Y0.m37962c(mediaPath);
            this.f63353b1.postDelayed(new RunnableC17623f(), 300L);
            this.f63353b1.postDelayed(new RunnableC17626g(), 5300L);
        }
    }

    /* renamed from: Xb */
    public void m68922Xb() {
        Timer timer = new Timer();
        this.f63343Y = timer;
        timer.schedule(new C17655p1(), 10000L, 10000L);
    }

    /* renamed from: ac */
    public final void m68923ac(boolean hasContent) {
        if (hasContent) {
            this.f63367j.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
            this.f63367j.setClickable(true);
        } else {
            this.f63367j.setTextColor(getResources().getColor(C8207R.color.gray_999999));
            this.f63367j.setClickable(false);
        }
    }

    /* renamed from: ad */
    public final void m68924ad() {
        int iM23592a = (int) ((((this.f63318N1 - C6514d.m23592a(this.f26984e, 48.0f)) - this.f63323P1.getHeight()) - C6514d.m23592a(this.f26984e, 20.0f)) - C6514d.m23592a(this.f26984e, 48.0f));
        ArrayList<Attachment> arrayListM66991e = this.f63335V0.m66991e();
        int size = arrayListM66991e != null ? arrayListM66991e.size() : 0;
        if (iM23592a > 0) {
            this.f63369k.m74119z(iM23592a, size);
        }
    }

    /* renamed from: dc */
    public void m68926dc() {
        Intent intent = new Intent(getContext(), (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36879s);
        intent.putExtra("choiceModel", true);
        startActivityForResult(intent, 65348);
    }

    /* renamed from: fc */
    public void m68929fc() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("https://mobilelearn.chaoxing.com/newGrade/createGrade?&appType=5");
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f26984e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* renamed from: jc */
    public void m68933jc() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        ArrayList<Parcelable> arrayListM66994h = this.f63335V0.m66994h();
        if (arrayListM66994h != null && !arrayListM66994h.isEmpty()) {
            SelectNoteData selectNoteData = new SelectNoteData();
            selectNoteData.addAll(arrayListM66994h);
            bundle.putString("_note_data_holder_id", DataHolder.m31235r(this, SelectNoteData.class).m31239k(selectNoteData).m31238j(true).m31237g());
        }
        C8107h.m31050e(this, NoteListResultFragment.class, bundle, 65317);
    }

    /* renamed from: kd */
    public final void m68934kd(boolean editMode, boolean curToStart) {
        this.f63294C = editMode;
        this.f63367j.setVisibility(0);
        if (editMode) {
            this.f63304G1 = false;
            this.f63367j.setBackgroundColor(0);
            this.f63367j.setText(getString(C8207R.string.create_group_complete));
            this.f63373m.setVisibility(8);
            this.f63371l.setVisibility(0);
        } else {
            this.f63367j.setText("");
            this.f63373m.setVisibility(0);
            this.f63371l.setVisibility(8);
            this.f63373m.setText(this.f63371l.getText());
            C26119y.m106911a0(this.f26984e, this.f63371l);
        }
        if (editMode) {
            this.f63304G1 = false;
            this.f63306H1 = 0;
        }
        this.f63369k.m74112s(editMode, this.f63382q1, curToStart);
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: l9 */
    public void mo29604l9() {
        this.f63290A.postDelayed(new RunnableC17619d1(), 100L);
    }

    /* renamed from: lc */
    public void m68935lc() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86596A0(this.f26984e, 5));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f26984e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* renamed from: mc */
    public void m68936mc() {
        Intent intent = new Intent(this.f26984e, (Class<?>) AddRemindActivity.class);
        intent.putExtra("fromFlag", 1);
        startActivityForResult(intent, 62247);
    }

    /* renamed from: md */
    public void m68937md(long time) {
        SharedPreferences.Editor editorEdit = this.f63350a1.edit();
        editorEdit.putLong("last_picture_time", time);
        editorEdit.commit();
    }

    /* renamed from: oc */
    public void m68940oc() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86671F0(this.f26984e, 5));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m68909Dc());
        Intent intent = new Intent(this.f26984e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* renamed from: od */
    public void m68941od() {
        if (this.f63299E.m67335w(this.f63292B.getCid()).getEditStatus() != 0) {
            this.f63375n.setVisibility(0);
            return;
        }
        NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(this.f63292B);
        if (noteInfoConvertFromNote != null && TextUtils.isEmpty(noteInfoConvertFromNote.getShareUrl())) {
            noteInfoConvertFromNote.setShareUrl(String.format("https://sharewh.chaoxing.com/share/%s?t=3", noteInfoConvertFromNote.getCid()));
        }
        noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
        noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
        noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
        noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(2);
        sourceData.setNoteInfo(noteInfoConvertFromNote);
        C13449m.m51823M(this.f26984e, sourceData);
    }

    @Override // androidx.fragment.app.Fragment
    @RequiresApi(api = 19)
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        ArrayList parcelableArrayListExtra2;
        ArrayList parcelableArrayListExtra3;
        Parcelable[] parcelableArrayExtra;
        List list;
        RemindBean remindBean;
        ArrayList parcelableArrayListExtra4;
        Attachment attachment;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        List<Attachment> parcelableArrayListExtra5;
        JCameraResult jCameraResult;
        List<AlbumItem> arrayList = new ArrayList<>();
        if (requestCode == 62241) {
            if (resultCode == -1 && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null) {
                int optMode = jCameraResult.getOptMode();
                if (optMode == 1) {
                    List<Uri> imageUris = jCameraResult.getImageUris();
                    if (imageUris == null || imageUris.isEmpty()) {
                        return;
                    }
                    Iterator<Uri> it = imageUris.iterator();
                    while (it.hasNext()) {
                        String path = it.next().getPath();
                        AlbumItem albumItem = new AlbumItem();
                        albumItem.setMediaPath(path);
                        arrayList.add(albumItem);
                    }
                    this.f63383r = new File(imageUris.get(imageUris.size() - 1).getSchemeSpecificPart());
                } else if (optMode == 2) {
                    m68736Bb(jCameraResult.getVideoUri());
                }
            }
        } else if (requestCode == 62242) {
            if (resultCode == -1) {
                m68812Wc(AlbumSelector.m27595e(data));
            }
        } else if (requestCode == 65320) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra5 = data.getParcelableArrayListExtra("attachmentList")) != null) {
                m68794Rb(parcelableArrayListExtra5);
                m68737Bd();
            }
        } else if (requestCode != 65317 || data == null) {
            if (requestCode != 65321 || data == null) {
                if (requestCode == 65346) {
                    if (resultCode == -1 && data != null) {
                        Attachment attachment2 = (Attachment) data.getParcelableExtra("attachment");
                        m68917Pb(attachment2);
                        m68737Bd();
                        this.f63384r1.add(C8280a.m31746a(attachment2));
                    }
                } else if (requestCode != 65348 || data == null) {
                    if (requestCode == 888) {
                        if (resultCode == -1 && data != null && (parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedNotebooks")) != null && !parcelableArrayListExtra4.isEmpty()) {
                            NoteBook noteBook = (NoteBook) parcelableArrayListExtra4.get(0);
                            if (TextUtils.equals("-1", noteBook.getCid()) || TextUtils.isEmpty(noteBook.getCid())) {
                                this.f63330T = null;
                            } else {
                                this.f63330T = noteBook;
                            }
                            NoteBook noteBook2 = this.f63330T;
                            if (noteBook2 == null) {
                                Note note = this.f63292B;
                                if (note != null) {
                                    note.setTag(null);
                                    this.f63292B.setNotebookCid("");
                                }
                            } else if (this.f63292B != null) {
                                if (!TextUtils.isEmpty(noteBook2.getTag())) {
                                    this.f63292B.setTag(this.f63330T.getTag());
                                }
                                this.f63292B.setNotebookCid(this.f63330T.getCid());
                            }
                            NoteBook noteBook3 = this.f63330T;
                            if (noteBook3 == null || noteBook3.getOpenedState() <= 0) {
                                this.f63311K.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
                            } else {
                                this.f63311K.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
                            }
                            this.f63311K.setCompoundDrawablePadding(12);
                            m68751Ed();
                        }
                        PopupWindow popupWindow = this.f63360e1;
                        if (popupWindow != null) {
                            popupWindow.dismiss();
                        }
                    } else if (requestCode == 62246) {
                        if (resultCode == -1 && data != null) {
                            m68811Wb((Attachment) data.getParcelableExtra("attachment"));
                            m68737Bd();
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
                            Attachment attachment3 = new Attachment();
                            attachment3.setAttachmentType(27);
                            attachment3.setAtt_remind(attRemind);
                            m68811Wb(attachment3);
                            m68737Bd();
                        }
                    } else if (requestCode == 62245) {
                        if (resultCode == -1 && data != null && (list = (List) data.getSerializableExtra("attachMents")) != null && !list.isEmpty()) {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                m68811Wb((Attachment) it2.next());
                                m68737Bd();
                            }
                        }
                    } else if (requestCode == 65331) {
                        if (resultCode == -1) {
                            m68736Bb(data.getData());
                        }
                    } else if (requestCode == 65332) {
                        if (resultCode == -1) {
                            m68736Bb(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
                        }
                    } else if (requestCode == 61222 && resultCode == -1) {
                        if (m68956zc() <= 0) {
                            C6518a.m23606k(this.f26984e, "一篇笔记最多包含99999张图片哦").m23623s();
                            return;
                        } else {
                            Collection<? extends AlbumItem> collection = (ArrayList) data.getSerializableExtra("selectedImages");
                            if (collection != null) {
                                arrayList.addAll(collection);
                            }
                        }
                    } else if (requestCode == f63268G2) {
                        if (resultCode == -1 && data != null) {
                            m68799Sc(data);
                        }
                    } else if (requestCode == 65315) {
                        if (resultCode == -1) {
                            List<AlbumItem> list2 = (List) data.getSerializableExtra(C41240a.f149751n);
                            if (list2 == null || list2.isEmpty()) {
                                arrayList.clear();
                            } else {
                                arrayList.clear();
                                arrayList.addAll(list2);
                            }
                            this.f63369k.m74115v(list2);
                            return;
                        }
                    } else if (requestCode == 62272) {
                        if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                            CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                            ArrayList arrayList2 = new ArrayList();
                            for (CxFile cxFile : cxFileArr) {
                                arrayList2.add(cxFile.uri());
                            }
                            UploadParams uploadParams = new UploadParams();
                            uploadParams.setDestination("/Upload-Files");
                            uploadParams.setMode(2);
                            startActivityForResult(C10363n.m39540a(getContext(), arrayList2, uploadParams), 65332);
                        }
                    } else if (requestCode == 65332) {
                        if (resultCode == -1 && data != null && (parcelableArrayListExtra3 = data.getParcelableArrayListExtra("data")) != null && !parcelableArrayListExtra3.isEmpty()) {
                            m68791Qb(C10355f0.m39484i(parcelableArrayListExtra3));
                            m68737Bd();
                        }
                    } else if (requestCode == 40976) {
                        m68907zd();
                    } else if (requestCode == 65360) {
                        if (resultCode == -1 && data != null && (parcelableArrayListExtra2 = data.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra2.isEmpty()) {
                            Iterator it3 = parcelableArrayListExtra2.iterator();
                            while (it3.hasNext()) {
                                m68775Kb((Attachment) it3.next());
                                m68737Bd();
                            }
                        }
                    } else if (requestCode == 65361 && resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra.isEmpty()) {
                        Iterator it4 = parcelableArrayListExtra.iterator();
                        while (it4.hasNext()) {
                            m68778Lb((Attachment) it4.next());
                            m68737Bd();
                        }
                    }
                } else if (resultCode == -1) {
                    List<ConversationInfo> parcelableArrayListExtra6 = data.getParcelableArrayListExtra("selectedItems");
                    if (parcelableArrayListExtra6 != null) {
                        m68745Db(parcelableArrayListExtra6);
                    }
                    m68737Bd();
                }
            } else if (resultCode == -1 && (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                m68912Mb(attachment);
                m68737Bd();
            }
        } else if (resultCode == -1) {
            String stringExtra = data.getStringExtra("_note_data_holder_id");
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                arrayList3.addAll(selectNoteData);
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                Parcelable parcelable = (Parcelable) it5.next();
                if (parcelable instanceof NoteBook) {
                    Attachment attachmentM54309e = C14130c.m54309e((NoteBook) parcelable);
                    if (attachmentM54309e != null) {
                        m68913Nb(attachmentM54309e);
                    }
                } else if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                    m68912Mb(C13449m.m51837a(this.f26984e, (Note) parcelable, AccountManager.m97946E().m97969F()));
                }
            }
            m68737Bd();
        }
        m68939nd(arrayList);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        this.f63292B.setTempAttachment_str(null);
        this.f63292B.setTempAttachment(null);
        if (this.f63341X0 == C10883e.f36846b0) {
            String string = this.f63371l.getText().toString();
            String contentText = this.f63369k.getContentItems().getContentText();
            this.f63292B.setAttachment(this.f63335V0.m66991e());
            if (this.f63297D) {
                if (TextUtils.equals(contentText, this.f63340X.getContent()) && TextUtils.equals(string, this.f63340X.getTitle()) && TextUtils.equals(this.f63292B.getAttachments(), this.f63340X.getAttachments()) && !this.f63366i1) {
                    if (!this.f63331T1) {
                        this.f63301F.m67249L(this.f63292B);
                    }
                    this.f26984e.finish();
                    return true;
                }
            } else if (TextUtils.isEmpty(contentText) && TextUtils.isEmpty(string) && this.f63335V0.m66996j() && !this.f63366i1) {
                this.f63301F.m67249L(this.f63292B);
                this.f26984e.finish();
                return true;
            }
            m68950vd();
            return true;
        }
        if (this.f63297D) {
            String string2 = this.f63371l.getText().toString();
            String contentText2 = this.f63369k.getContentItems().getContentText();
            this.f63292B.setAttachment(this.f63335V0.m66991e());
            if (TextUtils.equals(contentText2, this.f63340X.getContent()) && TextUtils.equals(string2, this.f63340X.getTitle()) && TextUtils.equals(this.f63292B.getAttachments(), this.f63340X.getAttachments()) && !this.f63366i1) {
                if (!this.f63331T1) {
                    this.f63301F.m67249L(this.f63292B);
                }
                this.f26984e.finish();
                return true;
            }
            if (this.f63400z1 == null) {
                ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = new ViewOnClickListenerC18493b0(this.f26984e);
                this.f63400z1 = viewOnClickListenerC18493b0;
                viewOnClickListenerC18493b0.m72525a(getString(C8207R.string.note_undo));
                this.f63400z1.m72528d(getString(C8207R.string.save_note_draft));
                this.f63400z1.m72527c(new C17645m0());
            }
            this.f63400z1.showAtLocation(getView(), 80, 0, 0);
            C6778g.m24682d().m24684b(this.f63400z1);
            return true;
        }
        String strTrim = this.f63371l.getText().toString().trim();
        if (TextUtils.isEmpty(this.f63369k.getContentItems().getContentText().trim()) && TextUtils.isEmpty(strTrim) && this.f63335V0.m66996j() && !this.f63366i1) {
            this.f63301F.m67249L(this.f63292B);
            this.f26984e.finish();
            return true;
        }
        if (this.f63296C1) {
            if (this.f63392v1) {
                if (this.f63398y1 == null) {
                    ViewOnClickListenerC18493b0 viewOnClickListenerC18493b02 = new ViewOnClickListenerC18493b0(this.f26984e);
                    this.f63398y1 = viewOnClickListenerC18493b02;
                    viewOnClickListenerC18493b02.m72527c(new C17648n0());
                }
                this.f63398y1.showAtLocation(getView(), 80, 0, 0);
                C6778g.m24682d().m24684b(this.f63398y1);
                return true;
            }
            this.f63301F.m67249L(this.f63292B);
            this.f26984e.finish();
        } else if (this.f63392v1) {
            this.f63292B.setEditStatus(5);
            this.f26984e.setResult(-1);
            m68919Tc();
        } else {
            this.f63301F.m67249L(this.f63292B);
            this.f26984e.finish();
        }
        return true;
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v11, int left, int top2, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        this.f63318N1 = bottom - top2;
        super.onLayoutChange(v11, left, top2, right, bottom, oldLeft, oldTop, oldRight, oldBottom);
    }

    @Subscribe
    public void onPauseRecordVoice(C33646i event) {
        if (this.f63366i1) {
            m68907zd();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        if (this.f63344Y0.isShowing()) {
            this.f63344Y0.dismiss();
        }
        if (this.f63396x1.getVisibility() != 0) {
            return true;
        }
        this.f63396x1.setVisibility(8);
        C16969g.m65746l().m65770q(this.f26984e);
        return true;
    }

    /* renamed from: qc */
    public void m68943qc() {
        if (this.f63366i1 || !this.f63310J1) {
            m68907zd();
        } else {
            m68831cc();
        }
    }

    /* renamed from: qd */
    public final void m68944qd() {
        new CustomerDialog(this.f26984e).m24858C("您确定要删除笔记？").m24864I(EditorForHtmlFragment.f41743O1, null).m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC17613b1()).show();
    }

    /* renamed from: rc */
    public void m68945rc() {
        if (!this.f63294C) {
            m68852jd(true);
        }
        this.f63369k.m74107n(-1, true);
    }

    /* renamed from: uc */
    public final void m68948uc() {
        if (TextUtils.isEmpty(this.f63292B.getCid())) {
            this.f63292B.setEditStatus(2);
        } else {
            this.f63301F.m67246I(this.f63292B);
            this.f63299E.m67305P(this.f63292B);
            C17373o.m67576n(this.f26984e).m67579j(this.f63292B.getCid(), null);
        }
        m68892vc();
    }

    /* renamed from: vd */
    public void m68950vd() {
        CustomerDialog customerDialog = new CustomerDialog(this.f26984e);
        customerDialog.m24858C("是否放弃编辑？");
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC17651o0());
        customerDialog.show();
    }

    /* renamed from: wc */
    public final void m68951wc(boolean sync) {
        this.f63337W = sync;
        Timer timer = this.f63343Y;
        if (timer != null) {
            timer.cancel();
        }
        m68928ed(false);
    }

    /* renamed from: wd */
    public void m68952wd() {
        CustomerDialog customerDialog = new CustomerDialog(this.f26984e);
        if (this.f63368j1) {
            customerDialog.m24858C("录音未上传，是否放弃上传？");
        } else {
            customerDialog.m24883z(C7662R.string.recode_not_finish_message);
        }
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC17633i0());
        customerDialog.show();
    }

    /* renamed from: xc */
    public String m68953xc(long bytes) {
        long j11 = bytes / 1024;
        if (j11 <= 0) {
            return "" + bytes + NBSSpanMetricUnit.Byte;
        }
        long j12 = bytes / 1048576;
        if (j12 > 0) {
            return "" + j12 + C3734b.f7400h + (((bytes % 1048576) * 10) / 1048576) + NBSSpanMetricUnit.Megabytes;
        }
        return "" + j11 + C3734b.f7400h + (((bytes % 1024) * 10) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    /* renamed from: zc */
    public final int m68956zc() {
        return 99999 - this.f63369k.getContentItems().getNoteImages().size();
    }

    @RequiresApi(api = 19)
    /* renamed from: Bb */
    private void m68736Bb(Uri videoUri) {
        C40496a.m164886b().mo31222a(new C17661s0(videoUri)).execute();
    }

    /* renamed from: Ec */
    private Attachment m68750Ec(Note note) {
        if (!C26117w.m106867s(note.getTempAttachment_str())) {
            Attachment tempAttachment = note.getTempAttachment();
            if (tempAttachment.getAttachmentType() == 26) {
                String local_Path = tempAttachment.getAtt_voice().getLocal_Path();
                if (!C26117w.m106867s(local_Path)) {
                    File file = new File(local_Path);
                    if (file.exists() && file.length() > 0) {
                        tempAttachment.getAtt_voice().setFileLength(file.length());
                        tempAttachment.getAtt_voice().setVoiceLength(m68755Fc(file));
                    }
                }
            }
            return tempAttachment;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fb */
    public void m68754Fb(boolean hasContent, List<AlbumItem> listImage, boolean isRecent, String text) {
        C40496a.m164886b().mo31222a(new C17659r0(listImage)).mo31204a(this, new C17657q0());
    }

    /* renamed from: Fd */
    private void m68756Fd() {
        if (m68956zc() <= 0) {
            C6518a.m23606k(this.f26984e, "一篇笔记最多包含99999张图片哦").m23623s();
            return;
        }
        if (!this.f63294C) {
            m68852jd(true);
        }
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(9);
        c13697b.m52642q(true);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在语音通话，请稍后再试");
        } else if (this.f63366i1) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在录音，请稍后再试");
        }
        JCameraActivity.m58700j6(this.f26984e, c13697b.m52626a(), 62241);
    }

    /* renamed from: Ib */
    private void m68767Ib(ArrayList<NoteBook> listSelected) {
        m68915Ob(listSelected);
    }

    /* renamed from: Pc */
    private void m68788Pc(String title) {
        if (TextUtils.isEmpty(title)) {
            Note note = this.f63292B;
            if (note != null && !TextUtils.isEmpty(note.getNotebookCid())) {
                this.f63330T = this.f63303G.m67176C(this.f63292B.getNotebookCid());
            }
            this.f63309J.setTextColor(-16777216);
            this.f63309J.setTextSize(2, 14.0f);
            this.f63311K.setTextSize(2, 18.0f);
            this.f63311K.setTextColor(-13421773);
            m68751Ed();
        } else {
            this.f63311K.setText(title);
        }
        m68914Nc();
        this.f63309J.setVisibility(8);
    }

    /* renamed from: Wc */
    private void m68812Wc(AlbumResult albumResult) {
        m68885tc(albumResult.getSelectedList(), albumResult.isChooseOriginal()).observe(this, new C17654p0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Yb */
    public NoteInfo m68818Yb(Note note) {
        NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(note);
        ContentItems contentItems = new ContentItems(this.f26984e);
        contentItems.setContentText(note.getContent());
        noteInfoConvertFromNote.setImgs(contentItems.getNoteImages());
        noteInfoConvertFromNote.setContent(contentItems.getTxtContentText());
        noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
        noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
        noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
        NoteBook noteBook = this.f63330T;
        if (noteBook == null) {
            noteInfoConvertFromNote.setOpenedState(0);
            noteInfoConvertFromNote.setNotebookName("根目录");
        } else {
            noteInfoConvertFromNote.setOpenedState(noteBook.getOpenedState());
            noteInfoConvertFromNote.setNotebookName(this.f63330T.getName());
        }
        if (noteInfoConvertFromNote.getReadPersonCount() <= 0) {
            noteInfoConvertFromNote.setReadPersonCount(1);
            noteInfoConvertFromNote.setS_readcount("1");
        }
        noteInfoConvertFromNote.setSchoolname(AccountManager.m97946E().m97969F().getSchoolname());
        noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
        if (!this.f63297D) {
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
        }
        return noteInfoConvertFromNote;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Yc */
    public NoteImage m68819Yc(AlbumItem imageItem) {
        Uri uriFromFile;
        String strM91531f;
        String mediaPath = imageItem.getMediaPath();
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
            if (imageItem.isUploadOriginal() || uriFileMo22838a.length() < 204800) {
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
        } else if (C33960f.m137139o(imageItem.getMediaUrl())) {
            NoteImage noteImageM163671r = C40302u.m163653k(getContext()).m163671r(imageItem.getMediaUrl());
            if (noteImageM163671r == null) {
                NoteImage noteImage = new NoteImage();
                noteImage.setCode(UUID.randomUUID().toString());
                noteImage.setImgUrl(imageItem.getMediaUrl());
                noteImage.setWidth(imageItem.getWidth());
                noteImage.setHeight(imageItem.getHeight());
                C40302u.m163653k(getContext()).m163676y(noteImage);
                return noteImage;
            }
            return noteImageM163671r;
        }
        return null;
    }

    /* renamed from: bc */
    private void m68828bc() {
        C16753a.m64942c(getContext(), new C17628g1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fd */
    public void m68840fd() {
        C14123t.m54263b().m54276n(this.f63351a2);
        C14123t.m54268j(getActivity(), "小组");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gd */
    public void m68843gd(String filePath) {
        C40496a.m164886b().mo31222a(new C17620e(filePath)).mo31204a(this, new C17617d());
    }

    /* renamed from: kc */
    private void m68855kc() {
        if (m68956zc() <= 0) {
            C6518a.m23606k(this.f26984e, "一篇笔记最多包含99999张图片哦").m23623s();
            return;
        }
        if (!this.f63294C) {
            m68852jd(true);
        }
        AlbumSelector.C7438b c7438bM27606i = AlbumSelector.m27593c().m27601d(0).m27605h(true).m27604g(20).m27608k(VideoConfig.create(true).setMaxLimitSize(1073741824L)).m27606i(AlbumSelector.UriMode.MEDIA);
        c7438bM27606i.m27602e(20);
        c7438bM27606i.m27610m(this, 62242);
        C41939h.m169691c().m169698j();
    }

    /* renamed from: zd */
    private void m68907zd() {
        if (C23913a.m97492h0() != null && ((C23913a.m97492h0().m97565n0() == 1 || C23913a.m97492h0().m97565n0() == 4) && !TextUtils.equals(this.f63345Y1, C23913a.m97504q0()))) {
            C6518a.m23606k(this.f26984e, "有其他录音正在进行......").m23623s();
            return;
        }
        if (!this.f63366i1) {
            if (C16621d3.m64609c()) {
                C6518a.m23606k(this.f26984e, "正在直播请稍后再试").m23623s();
                return;
            }
        } else if (C16621d3.m64609c() && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 4) {
            C6518a.m23606k(this.f26984e, "正在直播请稍后再试").m23623s();
            return;
        }
        if (this.f63366i1 && C23913a.m97492h0() != null) {
            C23913a.m97492h0().m97520D0();
            m68947td();
            return;
        }
        if (VoiceCallManager.m32820i0()) {
            C6518a.m23606k(getContext(), "正在语音通话，请稍后再试").m23623s();
            return;
        }
        if (getChildFragmentManager().findFragmentByTag(f63267F2) == null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("imedite", true);
            bundle.putString("record_uuid", this.f63345Y1);
            RecordVoiceFragment recordVoiceFragment = new RecordVoiceFragment();
            this.f63302F1 = recordVoiceFragment;
            recordVoiceFragment.setArguments(bundle);
            this.f63302F1.m97603p9(this);
            this.f63302F1.m97604q9(true);
            this.f63302F1.m97605r9(this.f63292B.getCid());
            getChildFragmentManager().beginTransaction().add(C8207R.id.fl_footer_panel, this.f63302F1, f63267F2).commitAllowingStateLoss();
            getChildFragmentManager().beginTransaction().hide(this.f63302F1).commitAllowingStateLoss();
            this.f63316M1.setVisibility(8);
            this.f63290A.postDelayed(new RunnableC17622e1(), 1000L);
            this.f63366i1 = true;
            this.f63368j1 = false;
            m68923ac(true);
            return;
        }
        getChildFragmentManager().beginTransaction().show(this.f63302F1).commitAllowingStateLoss();
        m68949ud();
        this.f63388t1.setVisibility(8);
        this.f63316M1.setVisibility(8);
        if (this.f63366i1 && !this.f63368j1) {
            EventBus.getDefault().post(new C33065c(true));
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: G0 */
    public void mo29756G0() {
        m68907zd();
    }

    /* renamed from: Kc */
    public void m68910Kc() {
        C6335d.m22919d().mo22909i(CreateNoteFragment.class.getSimpleName(), "hiddenPanel()()---isResetView=" + this.f63320O1 + ", viewHeight=" + this.f63318N1);
        this.f63322P0.setCurrentItem(0);
        this.f63352b0.setVisibility(8);
        this.f63295C0.setVisibility(0);
        this.f63321P.setVisibility(8);
        this.f63317N.setVisibility(0);
        this.f63319O.setVisibility(0);
        this.f63316M1.setVisibility(8);
        this.f63349a0.setImageResource(C8207R.drawable.note_panel_open);
        this.f63388t1.setVisibility(8);
        this.f63338W0 = 0;
        if (this.f63366i1 || this.f63368j1) {
            this.f63388t1.setVisibility(0);
        }
        if (this.f63344Y0.isShowing()) {
            this.f63344Y0.dismiss();
        }
    }

    /* renamed from: Qc */
    public void m68918Qc(NoteImage noteImage) {
        C40496a.m164886b().mo31222a(new C17627g0(noteImage)).execute();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: S0 */
    public void mo29775S0() {
        m68910Kc();
        if (this.f63366i1 && !this.f63368j1) {
            EventBus.getDefault().post(new C33065c(false));
        }
        if (this.f63304G1) {
            this.f63371l.requestFocus();
            this.f63371l.requestFocusFromTouch();
            this.f63371l.setSelection(this.f63306H1);
            C26119y.m106951u0(this.f26984e, this.f63371l);
            return;
        }
        ContentView contentView = this.f63369k;
        if (contentView.f68344j) {
            contentView.m74107n(contentView.f68343i, true);
        } else {
            contentView.m74106m(contentView.f68343i, contentView.f68345k);
        }
    }

    @RequiresApi(api = 19)
    /* renamed from: Vb */
    public final void m68920Vb(UploadAttachment uploadAttachment) {
        m68805Ub(uploadAttachment.getAttachment());
        this.f63290A.postDelayed(new RunnableC17667v0(), 200L);
        C8780s3.m34062s(this.f26984e).m34069l(uploadAttachment);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Y */
    public void mo29777Y() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(f63267F2);
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        RecordVoiceFragment recordVoiceFragment = this.f63302F1;
        if (recordVoiceFragment != null) {
            recordVoiceFragment.m97603p9(null);
        }
        this.f63292B.setTempAttachment_str(null);
        this.f63292B.setTempAttachment(null);
        this.f63366i1 = false;
        this.f63368j1 = false;
        m68822Zb();
        C23913a.m97466G0(this.f63345Y1);
        m68910Kc();
    }

    /* renamed from: bd */
    public final void m68925bd(ArrayList<Attachment> list_attachment, Note note) {
        Attachment attachmentM68750Ec = m68750Ec(note);
        if (attachmentM68750Ec != null) {
            if (list_attachment == null) {
                list_attachment = new ArrayList<>();
            }
            list_attachment.add(attachmentM68750Ec);
            note.setTempAttachment_str(null);
            note.setTempAttachment(null);
            note.setAttachment(list_attachment);
            this.f63301F.m67243F(note);
        }
    }

    /* renamed from: dd */
    public final void m68927dd(final Note note, String viewInfo, final boolean isAutoSave) {
        if (C26119y.m106919e0(getActivity())) {
            return;
        }
        note.setType(0);
        NoteBook noteBook = this.f63330T;
        if (noteBook != null) {
            note.setNotebookCid(noteBook.getCid());
        } else {
            note.setNotebookCid("");
        }
        if (this.f63337W) {
            if (this.f63372l1) {
                this.f63375n.setVisibility(0);
            }
            Timer timer = this.f63343Y;
            if (timer != null) {
                timer.cancel();
            }
        }
        this.f63380p1 = System.currentTimeMillis();
        C40496a.m164887c().mo31222a(new C17615c0(note, new Exception("saveNote\n" + viewInfo).getMessage())).mo31204a(this, new C17612b0(note, isAutoSave));
    }

    /* renamed from: ed */
    public final void m68928ed(boolean isAutoSave) {
        Note note;
        if (!C26119y.m106919e0(getActivity())) {
            if (this.f63374m1 <= 0 || System.currentTimeMillis() - this.f63374m1 <= 35000) {
                String string = this.f63371l.getText().toString();
                String string2 = this.f63369k.toString();
                ContentItems contentItems = this.f63369k.getContentItems();
                String contentText = contentItems.getContentText();
                if (TextUtils.isEmpty(contentText) && TextUtils.isEmpty(string) && this.f63335V0.m66996j() && TextUtils.isEmpty(this.f63292B.getTempAttachment_str())) {
                    if (this.f63337W) {
                        Note note2 = this.f63340X;
                        if (note2 != null) {
                            this.f63292B = note2;
                            m68927dd(note2, string2, isAutoSave);
                            return;
                        } else {
                            m68892vc();
                            return;
                        }
                    }
                    return;
                }
                this.f63292B.setTitle(string);
                this.f63292B.setContent(contentItems.getContentText());
                ArrayList<Attachment> arrayListM66991e = this.f63335V0.m66991e();
                this.f63292B.setAttachment(arrayListM66991e);
                if (arrayListM66991e != null && !arrayListM66991e.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<Attachment> it = arrayListM66991e.iterator();
                    while (it.hasNext()) {
                        String strM31747b = C8280a.m31747b(it.next());
                        if (!TextUtils.isEmpty(strM31747b)) {
                            jSONArray.put(strM31747b);
                        }
                    }
                    if (jSONArray.length() > 0) {
                        this.f63292B.setAttachTitles(jSONArray.toString());
                    }
                }
                if (this.f63297D && (note = this.f63340X) != null && isAutoSave && TextUtils.equals(contentText, note.getContent()) && TextUtils.equals(string, this.f63340X.getTitle()) && TextUtils.equals(this.f63292B.getAttachments(), this.f63340X.getAttachments()) && !this.f63366i1) {
                    return;
                }
                m68927dd(this.f63292B, string2, isAutoSave);
            }
        }
    }

    /* renamed from: gc */
    public void m68930gc() {
        C14123t.m54263b().m54276n(this.f63354b2);
        C14123t.m54264f(getActivity());
    }

    /* renamed from: hc */
    public void m68931hc() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this.f26984e);
            return;
        }
        if (VoiceCallManager.m32820i0()) {
            C6518a.m23606k(getContext(), "正在语音通话，请稍后再试").m23623s();
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87331y0(this.f26984e, 2));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f26984e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    @Override // com.chaoxing.mobile.main.C16969g.a
    /* renamed from: m5 */
    public void mo65780m5() {
        if (C16969g.m65746l().m65755a(this.f26984e) == 0) {
            this.f63290A.postDelayed(new RunnableC17637j1(), 350L);
            this.f63396x1.setVisibility(0);
            this.f63291A1.setText(this.f63309J.getText());
            this.f63291A1.setVisibility(8);
            this.f63293B1.setText(this.f63311K.getText());
            NoteBook noteBook = this.f63330T;
            if (noteBook != null && noteBook.getOpenedState() > 0) {
                this.f63293B1.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_public_icon, 0, C8207R.drawable.blue_ic_down, 0);
                return;
            } else {
                this.f63293B1.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_detail_title_icon, 0, C8207R.drawable.blue_ic_down, 0);
                return;
            }
        }
        this.f63396x1.setVisibility(8);
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        m68924ad();
        m68910Kc();
        if (this.f63366i1 && !this.f63368j1) {
            EventBus.getDefault().post(new C33065c(false));
        }
    }

    /* renamed from: nc */
    public void m68938nc() {
        Intent intentM84913ra = ResourceSelectorFragment.m84913ra(getActivity(), ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal());
        if (intentM84913ra != null) {
            startActivityForResult(intentM84913ra, 65319);
        }
        C21592x.m85366d().m85374i(this.f63359d2);
    }

    /* renamed from: nd */
    public final void m68939nd(List<AlbumItem> selectedBmp) {
        C40496a.m164886b().mo31222a(new C17671x0(selectedBmp)).mo31204a(this, new C17669w0());
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        String string;
        ArrayList<Attachment> parcelableArrayList;
        List<Note> listM67267r;
        DataHolder dataHolderM31229e;
        super.onActivityCreated(savedInstanceState);
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f63361e2);
        }
        EventBus.getDefault().register(this);
        this.f63345Y1 = UUID.randomUUID().toString();
        C17300b c17300b = new C17300b(this.f26984e);
        this.f63335V0 = c17300b;
        c17300b.m66997k(this.f63355c0);
        this.f63303G = C17334f.m67173u(this.f26984e);
        this.f63299E = C17337i.m67293t(this.f26984e);
        this.f63301F = C17335g.m67238p(this.f26984e);
        this.f63305H = C40302u.m163653k(this.f26984e);
        this.f63364h1 = C17333e.m67158m(this.f26984e);
        this.f63350a1 = this.f26984e.getSharedPreferences("recent_picture", 0);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f63294C = arguments.getBoolean("editMode", false);
            this.f63382q1 = arguments.getString("action", "");
            String string2 = arguments.getString("_note_holder_id");
            if (!TextUtils.isEmpty(string2) && (dataHolderM31229e = DataHolder.m31229e(string2, Note.class)) != null) {
                this.f63292B = (Note) dataHolderM31229e.m31236f();
            }
            this.f63390u1 = arguments.getString("releateId", "");
            NoteBook noteBook = (NoteBook) arguments.getParcelable("noteBook");
            this.f63330T = noteBook;
            if (noteBook != null && (TextUtils.equals("-1", noteBook.getCid()) || TextUtils.isEmpty(this.f63330T.getCid()))) {
                this.f63330T = null;
            }
            string = arguments.getString("title");
            this.f63341X0 = arguments.getInt(C10883e.f36843a);
            this.f63372l1 = arguments.getBoolean("showNoteDetail", false);
            this.f63356c1 = arguments.getInt("editPos", -1);
            parcelableArrayList = arguments.getParcelableArrayList("listAttachment");
            this.f63386s1 = arguments.getParcelableArrayList("pictureList");
            this.f63392v1 = arguments.getBoolean("isSaveDraft", false);
            this.f63394w1 = arguments.getBoolean("canChangeFolder", true);
            this.f63296C1 = arguments.getBoolean("isShowSaveDraftPmt", true);
            this.f63298D1 = arguments.getBoolean("isReadNoteDraft", false);
            this.f63300E1 = arguments.getInt("loadType", 0);
            this.f63308I1 = arguments.getBoolean("needReturnData", false);
            this.f63333U1 = arguments.getString("noteSyncUrl");
            this.f63325Q1 = arguments.getString("content", null);
            this.f63327R1 = (PageMark) arguments.getParcelable(CReader.ARGS_PAGE_MARK);
            this.f63329S1 = (CBook) arguments.getParcelable(CReader.ARGS_CBOOK);
            this.f63336V1 = arguments.getString("other", null);
            this.f63339W1 = arguments.getInt("resourcesType");
            this.f63342X1 = arguments.getString("resourcesId");
            String string3 = arguments.getString("noteId");
            this.f63348Z1 = string3;
            if (this.f63292B == null && !TextUtils.isEmpty(string3)) {
                Note noteM67335w = this.f63299E.m67335w(this.f63348Z1);
                this.f63292B = noteM67335w;
                if (noteM67335w == null) {
                    this.f63292B = this.f63301F.m67271v(this.f63348Z1);
                }
            }
        } else {
            string = null;
            parcelableArrayList = null;
        }
        Note note = this.f63292B;
        if (note == null) {
            if (this.f63298D1) {
                listM67267r = this.f63301F.m67267r(5, this.f63390u1);
            } else {
                listM67267r = null;
            }
            if (listM67267r != null && !listM67267r.isEmpty()) {
                this.f63292B = listM67267r.get(0);
            }
            if (this.f63292B == null) {
                this.f63292B = new Note();
                if (TextUtils.isEmpty(this.f63348Z1)) {
                    this.f63292B.setCid(this.f63348Z1);
                } else {
                    this.f63292B.setCid(UUID.randomUUID().toString());
                    this.f63292B.setEditStatus(5);
                }
            }
            this.f63292B.setRelationId(this.f63390u1);
            this.f63297D = false;
            if (parcelableArrayList != null) {
                this.f63292B.setAttachment(parcelableArrayList);
            } else {
                String attachments = this.f63292B.getAttachments();
                if (!TextUtils.isEmpty(attachments)) {
                    this.f63292B.setAttachment(C37914j.m156011c(attachments));
                }
            }
            m68925bd(this.f63292B.getAttachment(), this.f63292B);
            if (!TextUtils.isEmpty(this.f63325Q1)) {
                this.f63292B.setContent(this.f63325Q1);
            }
            this.f63290A.postDelayed(new RunnableC17638k(), 100L);
        } else {
            String cid = note.getCid();
            Note noteM67271v = this.f63301F.m67271v(cid);
            if (noteM67271v != null) {
                m68925bd(noteM67271v.getAttachment(), noteM67271v);
                this.f63292B = noteM67271v;
                this.f63331T1 = true;
            } else {
                this.f63292B = this.f63299E.m67335w(cid);
            }
            this.f63297D = true;
            Note note2 = this.f63292B;
            if (note2 == null) {
                Note note3 = new Note();
                this.f63292B = note3;
                note3.setCid(cid);
                this.f63297D = false;
            } else {
                this.f63340X = (Note) note2.clone();
            }
            this.f63292B.setEditStatus(5);
            if (this.f63294C) {
                this.f63290A.postDelayed(new RunnableC17666v(), 300L);
            }
        }
        f63284u2 = this.f63292B.getCid();
        this.f63355c0.setCurrentId(this.f63292B.getCid());
        this.f63355c0.setCanEdit(true);
        this.f63355c0.setFrom(C10883e.f36851e);
        this.f63312K1 = C8700c4.m33018k(this.f26984e);
        this.f63344Y0 = new C9874d4(this.f26984e);
        m68781Mc();
        m68822Zb();
        m68916Oc();
        if (this.f63292B != null) {
            MobclickAgent.onEvent(this.f26984e, "openNote");
        }
        m68922Xb();
        NoteOperationFragment noteOperationFragment = new NoteOperationFragment();
        this.f63322P0 = noteOperationFragment;
        noteOperationFragment.m70923n9(this);
        m68788Pc(string);
        NoteBook noteBook2 = this.f63330T;
        if (noteBook2 != null) {
            this.f63292B.setTag(noteBook2.getTag());
        } else {
            this.f63292B.setTag(null);
        }
        int i11 = this.f63339W1;
        if (i11 > 0) {
            this.f63292B.setResourcesType(i11);
            this.f63292B.setResourcesId(this.f63342X1);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f63365i) {
            C26119y.m106911a0(this.f26984e, this.f63371l);
            onBackPressed();
        } else if (v11 == this.f63367j) {
            if (CommonUtils.isFastClick(1000L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (this.f63294C) {
                NoteBook noteBook = this.f63330T;
                if (noteBook != null && noteBook.getOpenedState() != 0) {
                    this.f63367j.setEnabled(true);
                    if (ServiceAppConfig.getCurConfig().getNoPhone() == 0 && TextUtils.isEmpty(AccountManager.m97946E().m97969F().getPhone())) {
                        C16756d.m64950c(getContext());
                    } else {
                        this.f63292B.setTempAttachment_str(null);
                        this.f63292B.setTempAttachment(null);
                        m68806Uc();
                    }
                } else {
                    m68806Uc();
                }
            } else {
                m68955yc();
            }
        } else if (v11.getId() == C8207R.id.choose_camera) {
            m68756Fd();
            m68881sc();
        } else if (v11.getId() != C8207R.id.choose_canncel && v11.getId() != C8207R.id.rlMain) {
            if (v11.getId() == C8207R.id.llImgChooseTip) {
                m68870pd(true);
            } else if (v11 == this.f63317N) {
                m68756Fd();
            } else if (v11 == this.f63321P) {
                m68855kc();
            } else if (v11 == this.f63326R) {
                m68944qd();
            } else if (v11 == this.f63369k) {
                if (!this.f63294C) {
                    m68852jd(true);
                }
            } else if (v11 == this.f63324Q) {
                C6518a.m23606k(this.f26984e, "攻城狮正在开发中，敬请期待").m23623s();
            } else if (v11 == this.f63319O) {
                if (!this.f63366i1 && this.f63310J1) {
                    m68831cc();
                } else {
                    m68907zd();
                }
            } else if (v11 == this.f63328S) {
                m68955yc();
            } else if (v11 == this.f63373m) {
                if (!this.f63294C) {
                    m68852jd(true);
                    this.f63371l.requestFocus();
                    this.f63371l.requestFocusFromTouch();
                    EditText editText = this.f63371l;
                    editText.setSelection(editText.getText().length());
                    this.f63306H1 = this.f63371l.getText().length();
                    this.f63304G1 = true;
                    C26119y.m106951u0(this.f26984e, this.f63371l);
                }
            } else if (v11 == this.f63346Z) {
                C26119y.m106911a0(this.f26984e, this.f63371l);
                m68910Kc();
            } else if (v11 == this.f63349a0) {
                if (this.f63338W0 == 0) {
                    m68921Vc();
                }
                if (this.f63366i1) {
                    int i11 = this.f63338W0;
                    if (i11 == 0) {
                        m68946sd();
                    } else if (i11 == 2) {
                        m68910Kc();
                        if (this.f63366i1 && !this.f63368j1) {
                            EventBus.getDefault().post(new C33065c(false));
                        }
                        if (this.f63304G1) {
                            this.f63371l.requestFocus();
                            this.f63371l.requestFocusFromTouch();
                            this.f63371l.setSelection(this.f63306H1);
                            C26119y.m106951u0(this.f26984e, this.f63371l);
                        } else {
                            ContentView contentView = this.f63369k;
                            if (contentView.f68344j) {
                                contentView.m74107n(contentView.f68343i, true);
                            } else {
                                contentView.m74106m(contentView.f68343i, contentView.f68345k);
                            }
                        }
                    }
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                m68946sd();
            } else {
                View view = this.f63396x1;
                if (v11 == view) {
                    view.setVisibility(8);
                    C16969g.m65746l().m65770q(this.f26984e);
                } else if (v11 == this.f63316M1) {
                    m68952wd();
                }
            }
        } else {
            m68870pd(false);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.create_note_view, (ViewGroup) null);
        this.f63395x = viewInflate;
        initView(viewInflate);
        View view = this.f63395x;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C14123t.m54263b().m54274l();
        EventBus.getDefault().unregister(this);
        Timer timer = this.f63343Y;
        if (timer != null) {
            timer.cancel();
        }
        f63284u2 = null;
        this.f63396x1.setVisibility(8);
        C16969g.m65746l().m65770q(this.f26984e);
        C16969g.m65746l().m65778y(null);
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = this.f63398y1;
        if (viewOnClickListenerC18493b0 != null) {
            viewOnClickListenerC18493b0.dismiss();
        }
        C23913a.m97466G0(this.f63345Y1);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if ((getActivity() instanceof InterfaceC8100a) && this.f63361e2 != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f63361e2);
        }
        super.onDestroyView();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f63374m1 = System.currentTimeMillis();
        if (this.f63366i1 && !this.f63368j1) {
            EventBus.getDefault().post(new C33065c(true));
        }
        this.f63347Z0.m91288a();
        this.f63347Z0 = null;
        C26119y.m106911a0(this.f26984e, this.f63371l);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f63290A.postDelayed(new RunnableC17618d0(), 200L);
        this.f63374m1 = 0L;
        if (this.f63366i1 && !this.f63368j1) {
            EventBus.getDefault().post(new C33065c(false));
        }
        this.f63347Z0 = new C22758b(getContext());
        if (TextUtils.isEmpty(this.f63382q1)) {
            this.f63290A.postDelayed(new RunnableC17621e0(), 300L);
        }
        this.f63290A.postDelayed(new RunnableC17624f0(), 100L);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable("mTakePhoto", this.f63383r);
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
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        view.setOnTouchListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        if (this.f63383r == null && savedInstanceState != null) {
            this.f63383r = (File) savedInstanceState.getSerializable("mTakePhoto");
        }
    }

    @Subscribe
    public void refreshNoteList(C32604b event) {
        String strM132547a = event.m132547a();
        Object objM132548b = event.m132548b();
        if (C26117w.m106852d(strM132547a, this.f63292B.getCid()) && this.f63341X0 != C10883e.f36846b0) {
            m68733Ad(objM132548b);
        }
    }

    /* renamed from: sd */
    public final void m68946sd() {
        if (getChildFragmentManager().findFragmentByTag(f63266E2) == null) {
            getChildFragmentManager().beginTransaction().add(C8207R.id.fl_footer_panel, this.f63322P0, f63266E2).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(f63267F2);
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        this.f63388t1.setVisibility(8);
        this.f63316M1.setVisibility(8);
        int i11 = this.f63338W0;
        if (i11 == 0) {
            getChildFragmentManager().beginTransaction().show(this.f63322P0).commitAllowingStateLoss();
            m68949ud();
        } else if (i11 == 2) {
            m68910Kc();
            if (this.f63366i1 || this.f63368j1) {
                this.f63388t1.setVisibility(0);
            }
        }
        if (this.f63366i1 && !this.f63368j1) {
            EventBus.getDefault().post(new C33065c(false));
        }
    }

    /* renamed from: td */
    public final void m68947td() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(f63266E2);
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        getChildFragmentManager().beginTransaction().show(this.f63302F1).commitAllowingStateLoss();
        m68949ud();
        this.f63316M1.setVisibility(8);
        this.f63388t1.setVisibility(8);
        if (this.f63366i1 && !this.f63368j1) {
            EventBus.getDefault().post(new C33065c(true));
        }
    }

    /* renamed from: ud */
    public void m68949ud() {
        C6335d.m22919d().mo22909i(CreateNoteFragment.class.getSimpleName(), "showPanel()()---isResetView=" + this.f63320O1 + ", viewHeight=" + this.f63318N1);
        C26119y.m106911a0(this.f26984e, this.f63371l);
        this.f63338W0 = 2;
        this.f63353b1.postDelayed(new RunnableC17636j0(), 100L);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: x */
    public void mo29805x(final Attachment attachment) {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(f63267F2);
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        this.f63292B.setTempAttachment_str(null);
        this.f63292B.setTempAttachment(null);
        this.f63366i1 = false;
        this.f63368j1 = false;
        this.f63370k1.setVisibility(8);
        this.f63369k.setIsEdit(true);
        m68910Kc();
        UploadAttachment uploadAttachment = new UploadAttachment();
        uploadAttachment.setAttachment(attachment);
        uploadAttachment.setAttachmentType(26);
        uploadAttachment.setId(this.f63292B.getCid());
        uploadAttachment.setFrom(C10883e.f36851e);
        if (this.f63314L1 != 2) {
            this.f63312K1.m33022g(uploadAttachment);
        }
        if (attachment != null) {
            m68811Wb(attachment);
            m68737Bd();
        }
        int i11 = this.f63314L1;
        if (i11 == 1) {
            m68806Uc();
            this.f63314L1 = 0;
        } else if (i11 == 2) {
            this.f63292B.setEditStatus(5);
            this.f26984e.setResult(-1);
            m68919Tc();
            this.f63314L1 = 0;
        }
    }

    /* renamed from: yc */
    public final void m68955yc() {
        m68941od();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: N3 */
    public void mo29768N3(SmileUtils.C10002a smileData) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: i3 */
    public void mo29784i3(ExpressionInfo expressionInfo) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: K */
    public void mo29763K() {
    }

    /* renamed from: pc */
    public final void m68942pc() {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: f6 */
    public void mo29781f6(CharSequence text, ChatMsgReply chatMsgReply, InterfaceC24110v operable) {
    }
}
