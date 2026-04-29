package com.chaoxing.libhtmleditor.p215ui;

import ae.C0133a;
import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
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
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelProvider;
import androidx.webkit.WebSettingsCompat;
import androidx.webkit.WebViewFeature;
import ax.C2815a;
import bw.C3030c;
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
import com.chaoxing.libhtmleditor.bean.OpenImage;
import com.chaoxing.libhtmleditor.manager.C7690g;
import com.chaoxing.libhtmleditor.manager.C7694k;
import com.chaoxing.libhtmleditor.manager.C7695l;
import com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment;
import com.chaoxing.libhtmleditor.viewmodel.NewCommonHtmlEditorViewModel;
import com.chaoxing.libhtmleditor.widget.EditorWebView;
import com.chaoxing.libhtmleditor.widget.RecordBarView;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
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
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.RedPacketForPay;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.downloadspecial.DialogC12073b;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupActivity;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.panel.C23150c;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.view.MarkRecordView;
import com.chaoxing.record.view.RecordRecognizeView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.iflytek.cloud.RecognizerListener;
import com.iflytek.cloud.RecognizerResult;
import com.iflytek.cloud.SpeechError;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import dk.C32608f;
import fj.InterfaceC33089b;
import fj.InterfaceC33090c;
import fj.InterfaceC33092e;
import fj.InterfaceC33093f;
import fj.InterfaceC33094g;
import ie.C33960f;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kw.C37267a;
import md.C37735e;
import ne.C37914j;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a4.InterfaceC0070f;
import p1063wv.C41240a;
import p1144z3.AbstractC41861n;
import p571fa.HandlerC33023b;
import p664iw.C34976l;
import p664iw.C34979o;
import p810od.C38137d;
import p810od.C38138e;
import p881qd.C39278d;
import p921rh.C39569b;
import p963tb.C40267b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p990uj.InterfaceC40528k;
import q50.InterfaceC39210l;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NewCommonHtmlEditorFragment extends BaseFragment2 implements InterfaceC8028x1, NewEditorOperationBottomFragment.InterfaceC7935m, View.OnClickListener, RecordRecognizeView.InterfaceC23931b {

    /* renamed from: A1 */
    public static final String f25525A1 = "contentPlaceholder";

    /* renamed from: B1 */
    public static final String f25526B1 = "titleplaceholder";

    /* renamed from: C0 */
    public static final int f25527C0 = 62247;

    /* renamed from: C1 */
    public static final String f25528C1 = "titleDiv";

    /* renamed from: D1 */
    public static final String f25529D1 = "role";

    /* renamed from: E1 */
    public static final String f25530E1 = "isMirror";

    /* renamed from: F1 */
    public static final String f25531F1 = "teachPlanId";

    /* renamed from: G1 */
    public static final String f25532G1 = "folderId";

    /* renamed from: H1 */
    public static final String f25533H1 = "other";

    /* renamed from: I1 */
    public static final String f25534I1 = "classtime";

    /* renamed from: J1 */
    public static final String f25535J1 = "action";

    /* renamed from: K1 */
    public static final String f25536K1 = "list_tools";

    /* renamed from: L1 */
    public static final String f25537L1 = "listImg";

    /* renamed from: M1 */
    public static final String f25538M1 = "focusPosition";

    /* renamed from: N1 */
    public static final String f25539N1 = "tempAttachment";

    /* renamed from: O */
    public static final String f25540O = "previewMode";

    /* renamed from: O1 */
    public static final String f25541O1 = "isFromFloatView";

    /* renamed from: P */
    public static final String f25542P = "imgMaxSize";

    /* renamed from: P0 */
    public static final int f25543P0 = 62244;

    /* renamed from: P1 */
    public static final String f25544P1 = "templateType";

    /* renamed from: Q */
    public static final String f25545Q = "_notedata_holder_id";

    /* renamed from: Q1 */
    public static final String f25546Q1 = "canRecord";

    /* renamed from: R */
    public static final int f25547R = 1;

    /* renamed from: R1 */
    public static final String f25548R1 = "isCooperateNoteNew";

    /* renamed from: S */
    public static final int f25549S = 2;

    /* renamed from: S1 */
    public static final String f25550S1 = "isLiveNote";

    /* renamed from: T1 */
    public static final String f25552T1 = "cancelFloatView";

    /* renamed from: U */
    public static final int f25553U = 62246;

    /* renamed from: U1 */
    public static final String f25554U1 = "replyNotice";

    /* renamed from: V */
    public static final int f25555V = 1;

    /* renamed from: V0 */
    public static final int f25556V0 = 62245;

    /* renamed from: V1 */
    public static final String f25557V1 = "resourcesType";

    /* renamed from: W */
    public static final int f25558W = 65317;

    /* renamed from: W0 */
    public static final int f25559W0 = 65346;

    /* renamed from: W1 */
    public static final String f25560W1 = "resourcesId";

    /* renamed from: X */
    public static final int f25561X = 65318;

    /* renamed from: X0 */
    public static final int f25562X0 = 65348;

    /* renamed from: X1 */
    public static final String f25563X1 = "editorName";

    /* renamed from: Y */
    public static final int f25564Y = 62241;

    /* renamed from: Y0 */
    public static final int f25565Y0 = 65315;

    /* renamed from: Y1 */
    public static final String f25566Y1 = "teachPlanVersion";

    /* renamed from: Z */
    public static final int f25567Z = 62242;

    /* renamed from: Z0 */
    public static final int f25568Z0 = 61217;

    /* renamed from: Z1 */
    public static final String f25569Z1 = "folder";

    /* renamed from: a0 */
    public static final int f25570a0 = 65320;

    /* renamed from: a1 */
    public static final int f25571a1 = 65332;

    /* renamed from: a2 */
    public static final String f25572a2 = "isFromMenu";

    /* renamed from: b0 */
    public static final int f25573b0 = 65319;

    /* renamed from: b1 */
    public static final int f25574b1 = 65368;

    /* renamed from: b2 */
    public static final String f25575b2 = "loadType";

    /* renamed from: c0 */
    public static final int f25576c0 = 62246;

    /* renamed from: c1 */
    public static final int f25577c1 = 65369;

    /* renamed from: c2 */
    public static final String f25578c2 = "noteSyncUrl";

    /* renamed from: d1 */
    public static final int f25579d1 = 65078;

    /* renamed from: d2 */
    public static final String f25580d2 = "ocr_text";

    /* renamed from: e1 */
    public static final int f25581e1 = 65079;

    /* renamed from: e2 */
    public static final String f25582e2 = "cooperate";

    /* renamed from: f1 */
    public static final int f25583f1 = 0;

    /* renamed from: f2 */
    public static final String f25584f2 = "titleData";

    /* renamed from: g1 */
    public static final int f25585g1 = 13107;

    /* renamed from: g2 */
    public static final String f25586g2 = "proIdStr";

    /* renamed from: h1 */
    public static final String f25587h1 = "listAttachment";

    /* renamed from: h2 */
    public static final String f25588h2 = "needupload";

    /* renamed from: i1 */
    public static final String f25589i1 = "noteBook";

    /* renamed from: i2 */
    public static final int f25590i2 = 65360;

    /* renamed from: j1 */
    public static final String f25591j1 = "showNoteDetail";

    /* renamed from: k1 */
    public static final String f25593k1 = "releateId";

    /* renamed from: k2 */
    public static final int f25594k2 = 65361;

    /* renamed from: l1 */
    public static final String f25595l1 = "canChangeFolder";

    /* renamed from: m1 */
    public static final String f25596m1 = "isSaveDraft";

    /* renamed from: n1 */
    public static final String f25597n1 = "isShowSaveDraftPmt";

    /* renamed from: o1 */
    public static final String f25598o1 = "isReadNoteDraft";

    /* renamed from: p1 */
    public static final String f25599p1 = "needReturnData";

    /* renamed from: q1 */
    public static final String f25600q1 = "cooperatePuids";

    /* renamed from: r1 */
    public static final String f25601r1 = "useNewEditor";

    /* renamed from: s1 */
    public static final String f25602s1 = "courseId";

    /* renamed from: t1 */
    public static final String f25603t1 = "classId";

    /* renamed from: u1 */
    public static final String f25604u1 = "extension";

    /* renamed from: v1 */
    public static final String f25605v1 = "pictureList";

    /* renamed from: w1 */
    public static final String f25606w1 = "title";

    /* renamed from: x1 */
    public static final String f25607x1 = "content";

    /* renamed from: y1 */
    public static final String f25608y1 = "noteId";

    /* renamed from: z1 */
    public static final String f25609z1 = "editorData";

    /* renamed from: D */
    public NewCommonHtmlEditorViewModel f25613D;

    /* renamed from: E */
    public PopupWindow f25614E;

    /* renamed from: G */
    public InterfaceC7836a1 f25616G;

    /* renamed from: H */
    public InterfaceC7888z0 f25617H;

    /* renamed from: M */
    public InterfaceC7842c1 f25622M;

    /* renamed from: i */
    public EditorWebView f25624i;

    /* renamed from: j */
    public View f25625j;

    /* renamed from: k */
    public NewEditorOperationBottomFragment f25626k;

    /* renamed from: n */
    public TextView f25629n;

    /* renamed from: o */
    public View f25630o;

    /* renamed from: p */
    public LinearLayout f25631p;

    /* renamed from: q */
    public CustomerDialog f25632q;

    /* renamed from: r */
    public RecordBarView f25633r;

    /* renamed from: s */
    public RecordRecognizeView f25634s;

    /* renamed from: t */
    public RelativeLayout f25635t;

    /* renamed from: u */
    public MarkRecordView f25636u;

    /* renamed from: v */
    public View f25637v;

    /* renamed from: w */
    public View f25638w;

    /* renamed from: x */
    public TextView f25639x;

    /* renamed from: y */
    public PopupWindow f25640y;

    /* renamed from: T */
    public static Executor f25551T = C10881c.m41487g();

    /* renamed from: j2 */
    public static int f25592j2 = CreateNewGroupActivity.f51002U;

    /* renamed from: l */
    public int f25627l = 65080;

    /* renamed from: m */
    public int f25628m = C23150c.f85391U;

    /* renamed from: z */
    public WindowManager f25641z = null;

    /* renamed from: A */
    public WindowManager.LayoutParams f25610A = null;

    /* renamed from: B */
    public int f25611B = -1;

    /* renamed from: C */
    public int f25612C = -1;

    /* renamed from: F */
    public Handler f25615F = new HandlerC7857k(this);

    /* renamed from: I */
    public InterfaceC33094g f25618I = new C7853i();

    /* renamed from: J */
    public InterfaceC33093f f25619J = new C7855j();

    /* renamed from: K */
    public InterfaceC7839b1 f25620K = new C7861m();

    /* renamed from: L */
    public boolean f25621L = false;

    /* renamed from: N */
    public InterfaceC8101b f25623N = new C7876t0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$a */
    public class C7834a extends C34979o {
        public C7834a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C6335d.m22919d().m23008u().mo22909i("console", "-----onPageFinished----");
            if (NewCommonHtmlEditorFragment.this.f25624i.getProgress() == 100) {
                if (NewCommonHtmlEditorFragment.this.f25613D.m30771Q1()) {
                    NewCommonHtmlEditorFragment.this.f25613D.m30815a0(NewCommonHtmlEditorViewModel.m30663T0(), NewCommonHtmlEditorFragment.this.getViewLifecycleOwner());
                } else {
                    NewCommonHtmlEditorFragment.this.f25613D.m30820b0(NewCommonHtmlEditorViewModel.m30663T0(), false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$a0 */
    public class C7835a0 extends C34979o {
        public C7835a0() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C6335d.m22919d().m23008u().mo22909i("console", "-----onPageFinished----");
            if (NewCommonHtmlEditorFragment.this.f25624i.getProgress() == 100) {
                if (NewCommonHtmlEditorFragment.this.f25613D.m30771Q1()) {
                    NewCommonHtmlEditorFragment.this.f25613D.m30815a0(NewCommonHtmlEditorViewModel.m30663T0(), NewCommonHtmlEditorFragment.this.getViewLifecycleOwner());
                } else {
                    NewCommonHtmlEditorFragment.this.f25613D.m30820b0(NewCommonHtmlEditorViewModel.m30663T0(), false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$a1 */
    public interface InterfaceC7836a1 {
        /* renamed from: K */
        void mo30028K();

        /* renamed from: O */
        void mo30029O(int i11, String str, String str2);

        /* renamed from: T */
        void mo30030T(String str);

        /* renamed from: V */
        void mo30031V();

        /* renamed from: X */
        void mo30032X(boolean z11);

        /* renamed from: Y */
        void mo30033Y(EditorData editorData, boolean z11, int i11);

        /* renamed from: Z */
        void mo30034Z();

        /* renamed from: a */
        String mo30035a();

        /* renamed from: a0 */
        void mo30036a0(boolean z11, int i11);

        /* renamed from: b */
        void mo30037b(EditorData editorData, boolean z11, int i11, String str, String str2, int i12, int i13, String str3, String str4);

        /* renamed from: b0 */
        void mo30038b0();

        /* renamed from: c0 */
        boolean mo30039c0();

        /* renamed from: d0 */
        void mo30040d0();

        /* renamed from: e0 */
        void mo30041e0();

        /* renamed from: f0 */
        void mo30042f0(boolean z11);

        /* renamed from: g0 */
        void mo30043g0(UploadAttachment uploadAttachment);

        /* renamed from: q */
        void mo30044q();

        /* renamed from: z */
        void mo30045z(Attachment attachment);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$b */
    public class C7837b implements InterfaceC24110v {
        public C7837b() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = NewCommonHtmlEditorFragment.this;
            if (newCommonHtmlEditorFragment.f25626k == null || newCommonHtmlEditorFragment.f25613D.m30700B0() != C10883e.f36854f0) {
                return;
            }
            NewCommonHtmlEditorFragment.this.f25626k.m30103P9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$b0 */
    public class C7838b0 implements RecognizerListener {
        public C7838b0() {
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onError(SpeechError speechError) {
            if (!NewCommonHtmlEditorFragment.this.f25613D.m30804X1()) {
                NewCommonHtmlEditorFragment.this.m29881Xb(speechError);
                return;
            }
            if (speechError.getErrorCode() == 11201) {
                NewCommonHtmlEditorFragment.this.m29881Xb(speechError);
                C6518a.m23606k(NewCommonHtmlEditorFragment.this.f26984e, "使用次数已达上限，暂时无法识别").m23623s();
            } else {
                C8186j.m31385a().m31388d();
                NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = NewCommonHtmlEditorFragment.this;
                newCommonHtmlEditorFragment.m29943yc(newCommonHtmlEditorFragment.f25613D.m30892t0());
            }
        }

        @Override // com.iflytek.cloud.RecognizerListener
        public void onResult(RecognizerResult recognizerResult, boolean z11) {
            if (recognizerResult == null) {
                return;
            }
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
            if (newCommonHtmlEditorViewModel != null && newCommonHtmlEditorViewModel.m30710D0() != null) {
                NewCommonHtmlEditorFragment.this.f25613D.m30710D0().m30615t1(recognizerResult.getResultString());
                NewCommonHtmlEditorFragment.this.f25613D.m30710D0().m30444C3();
            }
            if (z11) {
                if (!NewCommonHtmlEditorFragment.this.f25613D.m30804X1()) {
                    NewCommonHtmlEditorFragment.this.m29883Yb();
                    return;
                }
                C8186j.m31385a().m31388d();
                NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = NewCommonHtmlEditorFragment.this;
                newCommonHtmlEditorFragment.m29943yc(newCommonHtmlEditorFragment.f25613D.m30892t0());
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
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$b1 */
    public interface InterfaceC7839b1 {
        /* renamed from: a */
        void mo30047a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$c */
    public class C7840c implements NewEditorOperationBottomFragment.InterfaceC7936n {
        public C7840c() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7936n
        /* renamed from: a */
        public void mo30048a() {
            InterfaceC7888z0 interfaceC7888z0 = NewCommonHtmlEditorFragment.this.f25617H;
            if (interfaceC7888z0 != null) {
                interfaceC7888z0.m30070a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$c0 */
    public class RunnableC7841c0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$status;

        public RunnableC7841c0(boolean z11) {
            this.val$status = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorFragment.this.f25626k.m30104Q9(this.val$status);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$c1 */
    public interface InterfaceC7842c1 {
        /* renamed from: g */
        void m30049g(boolean z11);

        /* renamed from: h */
        boolean m30050h();

        /* renamed from: i */
        boolean m30051i();

        /* renamed from: j */
        boolean m30052j();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$d */
    public class C7843d implements EditorWebView.InterfaceC8091d {
        public C7843d() {
        }

        @Override // com.chaoxing.libhtmleditor.widget.EditorWebView.InterfaceC8091d
        /* renamed from: a */
        public void mo30053a() {
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
            if (newCommonHtmlEditorViewModel != null) {
                newCommonHtmlEditorViewModel.m30707C2();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$d0 */
    public class RunnableC7844d0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;
        final /* synthetic */ String val$id;
        final /* synthetic */ int val$y;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$d0$a */
        public class a implements InterfaceC33089b {
            public a() {
            }

            @Override // fj.InterfaceC33089b
            /* renamed from: b */
            public void mo30055b(Attachment attachment, String str) {
                NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
                if (newCommonHtmlEditorViewModel != null) {
                    newCommonHtmlEditorViewModel.m30830d0(attachment, str);
                }
            }

            @Override // fj.InterfaceC33089b
            /* renamed from: a */
            public void mo30054a(Attachment attachment) {
            }
        }

        public RunnableC7844d0(int i11, Attachment attachment, String str) {
            this.val$y = i11;
            this.val$attachment = attachment;
            this.val$id = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            boolean zM30800W1;
            AttChatCourse att_chat_course;
            NBSRunnableInstrumentation.preRunMethod(this);
            int scale = (int) (NewCommonHtmlEditorFragment.this.f25624i.getScale() * this.val$y);
            NewCommonHtmlEditorFragment.this.f25624i.getLocationOnScreen(new int[2]);
            int iM23592a = (int) ((scale + r1[1]) - C6514d.m23592a(NewCommonHtmlEditorFragment.this.f26984e, 40.0f));
            if (iM23592a < 0) {
                i11 = 0;
            } else {
                i11 = iM23592a;
            }
            LiveStatus liveStatusMo29564b9 = NewCommonHtmlEditorFragment.this.mo29564b9(this.val$attachment);
            if (liveStatusMo29564b9 != null && (att_chat_course = this.val$attachment.getAtt_chat_course()) != null) {
                att_chat_course.setLiveStatus(liveStatusMo29564b9);
            }
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
            if (newCommonHtmlEditorViewModel == null) {
                zM30800W1 = false;
            } else {
                zM30800W1 = newCommonHtmlEditorViewModel.m30800W1();
            }
            if (zM30800W1) {
                int attachmentType = this.val$attachment.getAttachmentType();
                if (attachmentType == 18 && this.val$attachment.getAtt_clouddisk() != null) {
                    this.val$attachment.getAtt_clouddisk().setForbidDownload(0);
                } else if (attachmentType == 26 && this.val$attachment.getAtt_voice() != null) {
                    this.val$attachment.getAtt_voice().setForbidDownload(0);
                } else if (attachmentType == 29 && this.val$attachment.getAtt_video() != null) {
                    this.val$attachment.getAtt_video().setForbidDownload(0);
                }
            }
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = NewCommonHtmlEditorFragment.this;
            InterfaceC40528k interfaceC40528kM163716j = C40307a.m163716j();
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment2 = NewCommonHtmlEditorFragment.this;
            newCommonHtmlEditorFragment.f25614E = interfaceC40528kM163716j.mo63304p(newCommonHtmlEditorFragment2.f25624i, this.val$attachment, i11, this.val$id, newCommonHtmlEditorFragment2.getContext(), true, new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$e */
    public class C7845e extends C34976l {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$e$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ JsResult f25650a;

            public a(JsResult jsResult) {
                this.f25650a = jsResult;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                this.f25650a.confirm();
                dialogInterface.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$e$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ JsResult f25652a;

            public b(JsResult jsResult) {
                this.f25652a = jsResult;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                this.f25652a.cancel();
                dialogInterface.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$e$c */
        public class c implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ JsResult f25654a;

            public c(JsResult jsResult) {
                this.f25654a = jsResult;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                this.f25654a.confirm();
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
                    CustomerDialog customerDialog = new CustomerDialog(NewCommonHtmlEditorFragment.this.getContext());
                    customerDialog.m24858C(str2).m24869N(string, new c(jsResult)).m24864I(string2, new b(jsResult)).show();
                    customerDialog.setCanceledOnTouchOutside(false);
                    return true;
                }
            } catch (JSONException e12) {
                e = e12;
                string = null;
            }
            if (C26117w.m106865q(string)) {
                string = NewCommonHtmlEditorFragment.this.getString(C25727R.string.ok_button);
            }
            if (C26117w.m106865q(string2)) {
                string2 = NewCommonHtmlEditorFragment.this.getString(C25727R.string.cancel);
            }
            CustomerDialog customerDialog2 = new CustomerDialog(NewCommonHtmlEditorFragment.this.getContext());
            customerDialog2.m24858C(str2).m24869N(string, new c(jsResult)).m24864I(string2, new b(jsResult)).show();
            customerDialog2.setCanceledOnTouchOutside(false);
            return true;
        }

        public C7845e(Activity activity) {
            super(activity);
        }

        @Override // p664iw.C34976l, android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            CustomerDialog customerDialog = new CustomerDialog(NewCommonHtmlEditorFragment.this.getContext());
            customerDialog.m24858C(str2).m24867L(C25727R.string.ok_button, new a(jsResult)).show();
            customerDialog.setCanceledOnTouchOutside(false);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$e0 */
    public class RunnableC7846e0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$cid;
        final /* synthetic */ String val$cover;
        final /* synthetic */ int val$finalTime;
        final /* synthetic */ int val$page;

        public RunnableC7846e0(String str, int i11, String str2, int i12) {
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
            if (NewCommonHtmlEditorFragment.this.f25613D.m30758N1() && !NewCommonHtmlEditorFragment.this.m31661k9() && ((i12 = NewCommonHtmlEditorFragment.this.f25626k.f25834p) == 0 || i12 == 4)) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
            if (newCommonHtmlEditorViewModel != null) {
                newCommonHtmlEditorViewModel.m30832d2(this.val$cid, this.val$finalTime, this.val$cover, this.val$page, i11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$f */
    public class C7847f implements InterfaceC33094g {
        public C7847f() {
        }

        @Override // fj.InterfaceC33094g
        /* renamed from: a */
        public void mo29668a(List<Resource> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            NewCommonHtmlEditorFragment.this.m29952Bb(list, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$f0 */
    public class RunnableC7848f0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$data;

        public RunnableC7848f0(String str) {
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
                    NewCommonHtmlEditorFragment.this.f25626k.mo29777Y();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$g */
    public class C7849g implements InterfaceC33092e {
        public C7849g() {
        }

        @Override // fj.InterfaceC33092e
        /* renamed from: a */
        public void mo29672a(Course course, ArrayList<Knowledge> arrayList) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<Knowledge> it = arrayList.iterator();
            while (it.hasNext()) {
                Knowledge next = it.next();
                if (next.layer != 1) {
                    arrayList2.add(NewCommonHtmlEditorFragment.this.m29997jb(course, next));
                    NewCommonHtmlEditorFragment.this.m29930ub(arrayList2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$g0 */
    public class C7850g0 implements Observer<Boolean> {
        public C7850g0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool != null) {
                if (bool.booleanValue()) {
                    C8162a.m31305e(NewCommonHtmlEditorFragment.this.f25624i);
                } else {
                    C8162a.m31301a(NewCommonHtmlEditorFragment.this.f25624i);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$h */
    public class AsyncTaskC7851h extends AsyncTask<Void, Void, Void> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Void doInBackground(Void[] voidArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidDoInBackground2 = doInBackground2(voidArr);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidDoInBackground2;
        }

        public AsyncTaskC7851h() {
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
                if (!NewCommonHtmlEditorFragment.this.m31661k9()) {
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
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
            if (newCommonHtmlEditorViewModel != null) {
                newCommonHtmlEditorViewModel.m30765P();
            }
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(Void[] voidArr) {
            NewCommonHtmlEditorFragment.this.m29833Dc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$h0 */
    public class RunnableC7852h0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$id;

        public RunnableC7852h0(String str) {
            this.val$id = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
            if (newCommonHtmlEditorViewModel != null) {
                newCommonHtmlEditorViewModel.m30827c2(this.val$id);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$i */
    public class C7853i implements InterfaceC33094g {
        public C7853i() {
        }

        @Override // fj.InterfaceC33094g
        /* renamed from: a */
        public void mo29668a(List<Resource> list) {
            if ((list == null ? 0 : list.size()) > 10) {
                C6518a.m23606k(NewCommonHtmlEditorFragment.this.getContext(), "选择数量最多为10").m23623s();
            } else {
                NewCommonHtmlEditorFragment.this.m29952Bb(list, null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$i0 */
    public class C7854i0 implements InterfaceC33090c {

        /* renamed from: a */
        public final /* synthetic */ int f25660a;

        /* renamed from: b */
        public final /* synthetic */ String f25661b;

        /* renamed from: c */
        public final /* synthetic */ String f25662c;

        public C7854i0(int i11, String str, String str2) {
            this.f25660a = i11;
            this.f25661b = str;
            this.f25662c = str2;
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: c */
        public void mo29722c() {
            NewCommonHtmlEditorFragment.this.m29927tc(this.f25660a);
        }

        @Override // fj.InterfaceC33090c
        /* renamed from: d */
        public void mo29723d() {
            NewCommonHtmlEditorFragment.this.m30004nb(this.f25661b, this.f25660a, this.f25662c);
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
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$j */
    public class C7855j implements InterfaceC33093f {
        public C7855j() {
        }

        @Override // fj.InterfaceC33093f
        /* renamed from: a */
        public void mo29684a(List<Group> list) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            list.clear();
            NewEditorOperationBottomFragment newEditorOperationBottomFragment = NewCommonHtmlEditorFragment.this.f25626k;
            if (newEditorOperationBottomFragment != null) {
                newEditorOperationBottomFragment.m30112t9();
            }
            NewCommonHtmlEditorFragment.this.m29938xb(arrayList);
        }

        @Override // fj.InterfaceC33093f
        /* renamed from: b */
        public void mo29685b(List<Group> list, List<Topic> list2, List<TopicFolder> list3, List<Group> list4) {
            C7677a c7677aM29013g;
            C7678b c7678bM29038g = C7678b.m29038g();
            if (c7678bM29038g != null && c7678bM29038g.m29048m() > 0) {
                NewEditorOperationBottomFragment newEditorOperationBottomFragment = NewCommonHtmlEditorFragment.this.f25626k;
                if (newEditorOperationBottomFragment != null) {
                    newEditorOperationBottomFragment.m30112t9();
                }
                for (int i11 = 0; i11 < c7678bM29038g.m29048m(); i11++) {
                    Parcelable parcelable = (Parcelable) c7678bM29038g.m29042f(i11);
                    if (parcelable instanceof Group) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((Group) parcelable);
                        list.clear();
                        NewCommonHtmlEditorFragment.this.m29938xb(arrayList);
                    }
                    if ((parcelable instanceof TopicFolder) && (c7677aM29013g = C7677a.m29013g()) != null && c7677aM29013g.m29023m() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i12 = 0; i12 < c7677aM29013g.m29023m(); i12++) {
                            arrayList2.add((Group) c7677aM29013g.m29017f(i12));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((TopicFolder) parcelable);
                        list3.clear();
                        NewCommonHtmlEditorFragment.this.m29828Cb(arrayList3, arrayList2);
                    }
                    if (parcelable instanceof Topic) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add((Topic) parcelable);
                        list2.clear();
                        NewCommonHtmlEditorFragment.this.m29832Db(arrayList4);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$j0 */
    public class DialogInterfaceOnClickListenerC7856j0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f25665a;

        public DialogInterfaceOnClickListenerC7856j0(int i11) {
            this.f25665a = i11;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
            if (newCommonHtmlEditorViewModel != null) {
                newCommonHtmlEditorViewModel.m30712D2(this.f25665a);
            }
            dialogInterface.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$k */
    public class HandlerC7857k extends HandlerC33023b {
        public HandlerC7857k(LifecycleOwner lifecycleOwner) {
            super(lifecycleOwner);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel;
            if (message.what == 65368 && (newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D) != null) {
                newCommonHtmlEditorViewModel.m30777R2(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$k0 */
    public class C7858k0 implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ int f25667a;

        /* renamed from: b */
        public final /* synthetic */ String f25668b;

        public C7858k0(int i11, String str) {
            this.f25667a = i11;
            this.f25668b = str;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String str) {
            NewCommonHtmlEditorFragment.this.f25639x.setVisibility(8);
            if (C26117w.m106867s(str)) {
                return;
            }
            NewCommonHtmlEditorFragment.this.m30008ob(str, this.f25667a, this.f25668b);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
            NewCommonHtmlEditorFragment.this.f25639x.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$l */
    public class C7859l implements Observer<List<Object>> {
        public C7859l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> list) {
            if (list != null) {
                NewCommonHtmlEditorFragment.this.m29838Fb(list);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$l0 */
    public class C7860l0 implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ String f25671a;

        public C7860l0(String str) {
            this.f25671a = str;
        }

        /* renamed from: a */
        public String m30059a() throws NoSuchAlgorithmException {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = this.f25671a;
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
            String strM30059a = m30059a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM30059a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$m */
    public class C7861m implements InterfaceC7839b1 {
        public C7861m() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment.InterfaceC7839b1
        /* renamed from: a */
        public void mo30047a() {
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
            if (newCommonHtmlEditorViewModel == null || newCommonHtmlEditorViewModel.m30812Z0() == null || NewCommonHtmlEditorFragment.this.f25613D.m30812Z0().isEmpty()) {
                return;
            }
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = NewCommonHtmlEditorFragment.this;
            newCommonHtmlEditorFragment.m29955Eb(newCommonHtmlEditorFragment.f25613D.m30812Z0().remove(0), NewCommonHtmlEditorFragment.this.f25620K);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$m0 */
    public class C7862m0 extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f25674d;

        /* renamed from: e */
        public final /* synthetic */ int f25675e;

        /* renamed from: f */
        public final /* synthetic */ String f25676f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$m0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$resource;

            public a(Bitmap bitmap) {
                this.val$resource = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C26119y.m106935m0(this.val$resource, C7862m0.this.f25674d);
                C7862m0 c7862m0 = C7862m0.this;
                NewCommonHtmlEditorFragment.this.m30008ob(c7862m0.f25674d, c7862m0.f25675e, c7862m0.f25676f);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7862m0(String str, int i11, String str2) {
            this.f25674d = str;
            this.f25675e = i11;
            this.f25676f = str2;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap bitmap, InterfaceC0070f<? super Bitmap> interfaceC0070f) {
            NewCommonHtmlEditorFragment.this.f25639x.setVisibility(8);
            new Thread(new a(bitmap)).start();
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: i */
        public void mo17502i(Drawable drawable) {
            NewCommonHtmlEditorFragment.this.f25639x.setText("正在下载图片,请稍等...");
            NewCommonHtmlEditorFragment.this.f25639x.setVisibility(0);
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable drawable) {
            NewCommonHtmlEditorFragment.this.f25639x.setVisibility(8);
            C6518a.m23606k(NewCommonHtmlEditorFragment.this.f26984e, "图片下载失败，请稍后再试").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$n */
    public class C7863n extends C2815a<ArrayList<Attachment>> {
        public C7863n() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$n0 */
    public class DialogInterfaceOnClickListenerC7864n0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC7864n0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            NewCommonHtmlEditorFragment.this.m29984cc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$o */
    public class C7865o implements Observer<List<AlbumItem>> {

        /* renamed from: a */
        public final /* synthetic */ String f25680a;

        public C7865o(String str) {
            this.f25680a = str;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AlbumItem> list) {
            NewCommonHtmlEditorFragment.this.mo29598k();
            NewCommonHtmlEditorFragment.this.m29895fc(list, this.f25680a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$o0 */
    public class DialogInterfaceOnClickListenerC7866o0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f25682a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f25683b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$o0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$content;

            public a(String str) {
                this.val$content = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                DialogInterfaceOnClickListenerC7866o0 dialogInterfaceOnClickListenerC7866o0 = DialogInterfaceOnClickListenerC7866o0.this;
                NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
                if (newCommonHtmlEditorViewModel != null) {
                    newCommonHtmlEditorViewModel.m30774R(this.val$content, dialogInterfaceOnClickListenerC7866o0.f25683b.getCid());
                }
                NewCommonHtmlEditorFragment.this.m29984cc();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public DialogInterfaceOnClickListenerC7866o0(String str, Attachment attachment) {
            this.f25682a = str;
            this.f25683b = attachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            String strM24873o = NewCommonHtmlEditorFragment.this.f25632q.m24873o();
            if (C26117w.m106852d(strM24873o, this.f25682a)) {
                NewCommonHtmlEditorFragment.this.m29984cc();
            } else {
                Handler handler = NewCommonHtmlEditorFragment.this.f25615F;
                if (handler != null) {
                    handler.post(new a(strM24873o));
                }
            }
            NewCommonHtmlEditorFragment.this.f25632q.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$p */
    public class C7867p implements Observer<List<AlbumItem>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$p$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                dialogInterface.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$p$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ List f25687a;

            public b(List list) {
                this.f25687a = list;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                NewCommonHtmlEditorFragment.this.m29895fc(this.f25687a, null);
            }
        }

        public C7867p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AlbumItem> list) {
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel;
            if (C33960f.m137142r(NewCommonHtmlEditorFragment.this.getContext()) || !C33960f.m137136l(NewCommonHtmlEditorFragment.this.getContext()) || (newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D) == null) {
                NewCommonHtmlEditorFragment.this.m29895fc(list, null);
                return;
            }
            long jM30760O = newCommonHtmlEditorViewModel.m30760O(list, 540);
            if (jM30760O <= C28841g.f108548g) {
                NewCommonHtmlEditorFragment.this.m29895fc(list, null);
                return;
            }
            String str = "正在使用非WiFi环境，将消耗" + NewCommonHtmlEditorFragment.this.f25613D.m30851i0(jM30760O) + "流量，是否继续";
            DialogC12073b dialogC12073b = new DialogC12073b(NewCommonHtmlEditorFragment.this.getContext());
            dialogC12073b.setCanceledOnTouchOutside(false);
            dialogC12073b.m46576p(str).m46566A(NewCommonHtmlEditorFragment.this.getString(C8279R.string.lib_attachment_continuation), new b(list)).m46582v(NewCommonHtmlEditorFragment.this.getString(R.string.cancel), new a()).show();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$p0 */
    public class C7868p0 implements TextWatcher {

        /* renamed from: d */
        public static final int f25689d = 16;

        /* renamed from: a */
        public int f25690a;

        /* renamed from: b */
        public int f25691b;

        public C7868p0() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            this.f25690a = i11;
            this.f25691b = i13;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String strSubstring;
            String string = editable.toString();
            if (!C26117w.m106867s(editable.toString())) {
                NewCommonHtmlEditorFragment.this.f25632q.m24872n().setClickable(true);
                NewCommonHtmlEditorFragment.this.f25632q.m24872n().setTextColor(NewCommonHtmlEditorFragment.this.getResources().getColor(C25727R.color.normal_blue));
                if (string.length() > 16) {
                    int i11 = this.f25690a;
                    int i12 = this.f25691b;
                    if (i11 + i12 < 16) {
                        strSubstring = string.substring(i11 + i12);
                    } else {
                        strSubstring = "";
                    }
                    String strSubstring2 = string.substring(0, 16 - strSubstring.length());
                    NewCommonHtmlEditorFragment.this.f25632q.m24874p().setText(strSubstring2 + strSubstring);
                    NewCommonHtmlEditorFragment.this.f25632q.m24874p().setSelection(strSubstring2.length());
                    C6518a.m23606k(NewCommonHtmlEditorFragment.this.getContext(), "最多输入16个字").m23618n(17, 0, 0).m23623s();
                    return;
                }
                return;
            }
            NewCommonHtmlEditorFragment.this.f25632q.m24872n().setClickable(false);
            NewCommonHtmlEditorFragment.this.f25632q.m24872n().setTextColor(NewCommonHtmlEditorFragment.this.getResources().getColor(C25727R.color.normal_gray));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$q */
    public class DialogInterfaceOnClickListenerC7869q implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC7869q() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            NewCommonHtmlEditorFragment.this.f26984e.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$q0 */
    public class RunnableC7870q0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7870q0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (NewCommonHtmlEditorFragment.this.f25632q != null && !C26119y.m106919e0(NewCommonHtmlEditorFragment.this.f26984e)) {
                NewCommonHtmlEditorFragment.this.f25632q.m24874p().requestFocus();
                if (!NewCommonHtmlEditorFragment.this.m31661k9()) {
                    C8162a.m31305e(NewCommonHtmlEditorFragment.this.f25632q.m24874p());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$r */
    public class RunnableC7871r implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7871r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorFragment.this.m29848Jb();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$r0 */
    public class C7872r0 implements Observer<String> {
        public C7872r0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            if (!C26117w.m106867s(str)) {
                C6518a.m23606k(NewCommonHtmlEditorFragment.this.getContext(), str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$s */
    public class RunnableC7873s implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7873s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorFragment.this.m29919rc(NewCommonHtmlEditorFragment.this.f26987h);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$s0 */
    public class RunnableC7874s0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$s0$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
                if (newCommonHtmlEditorViewModel != null) {
                    newCommonHtmlEditorViewModel.m30827c2(C23913a.m97488e0());
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public RunnableC7874s0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(NewCommonHtmlEditorFragment.this.f26984e)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NewCommonHtmlEditorFragment.this.m29982bc();
            NewCommonHtmlEditorFragment.this.f25636u = new MarkRecordView(NewCommonHtmlEditorFragment.this.f26984e);
            NewCommonHtmlEditorFragment.this.f25636u.setOnClickListener(new a());
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = NewCommonHtmlEditorFragment.this;
            newCommonHtmlEditorFragment.f25641z = (WindowManager) newCommonHtmlEditorFragment.f26984e.getSystemService("window");
            NewCommonHtmlEditorFragment.this.f25610A = C40307a.m163707a().mo63183b();
            if (NewCommonHtmlEditorFragment.this.f25610A == null) {
                NewCommonHtmlEditorFragment.this.f25610A = new WindowManager.LayoutParams();
            }
            NewCommonHtmlEditorFragment.this.f25610A.type = 2038;
            if (Build.VERSION.SDK_INT < 26) {
                NewCommonHtmlEditorFragment.this.f25610A.type = 2002;
            }
            NewCommonHtmlEditorFragment.this.f25610A.format = 1;
            NewCommonHtmlEditorFragment.this.f25610A.flags = 40;
            NewCommonHtmlEditorFragment.this.f25610A.gravity = 51;
            if (NewCommonHtmlEditorFragment.this.f25611B < 0 && NewCommonHtmlEditorFragment.this.f25612C < 0) {
                NewCommonHtmlEditorFragment.this.f25611B = (int) (C6515e.m23596a(r0.f26984e).getWidth() - C6514d.m23592a(NewCommonHtmlEditorFragment.this.f26984e, 60.0f));
                if (NewCommonHtmlEditorFragment.this.m31661k9()) {
                    NewCommonHtmlEditorFragment.this.f25612C = (int) (((r0.f25638w.getHeight() + C6515e.m23599d(NewCommonHtmlEditorFragment.this.f26984e)) - C6514d.m23592a(NewCommonHtmlEditorFragment.this.f26984e, 45.0f)) - C6514d.m23592a(NewCommonHtmlEditorFragment.this.f26984e, 40.0f));
                } else {
                    NewCommonHtmlEditorFragment.this.f25612C = (int) ((((r0.f25638w.getHeight() + C6515e.m23599d(NewCommonHtmlEditorFragment.this.f26984e)) - C6514d.m23592a(NewCommonHtmlEditorFragment.this.f26984e, 45.0f)) - NewCommonHtmlEditorFragment.this.f26987h) - C6514d.m23592a(NewCommonHtmlEditorFragment.this.f26984e, 40.0f));
                }
            }
            NewCommonHtmlEditorFragment.this.f25610A.x = NewCommonHtmlEditorFragment.this.f25611B;
            NewCommonHtmlEditorFragment.this.f25610A.y = NewCommonHtmlEditorFragment.this.f25612C;
            NewCommonHtmlEditorFragment.this.f25610A.width = (int) C6514d.m23592a(NewCommonHtmlEditorFragment.this.f26984e, 50.0f);
            NewCommonHtmlEditorFragment.this.f25610A.height = (int) C6514d.m23592a(NewCommonHtmlEditorFragment.this.f26984e, 50.0f);
            NewCommonHtmlEditorFragment.this.f25636u.setWindowManagerParams(NewCommonHtmlEditorFragment.this.f25610A);
            NewCommonHtmlEditorFragment.this.f25641z.addView(NewCommonHtmlEditorFragment.this.f25636u, NewCommonHtmlEditorFragment.this.f25610A);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$t */
    public class RunnableC7875t implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7875t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorFragment.this.f25626k.m30112t9();
            NewCommonHtmlEditorFragment.this.f25626k.m30115w9(true);
            NewCommonHtmlEditorFragment.this.m29829Cc();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$t0 */
    public class C7876t0 implements InterfaceC8101b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$t0$a */
        public class a extends C2815a<ArrayList<Attachment>> {
            public a() {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$t0$b */
        public class b extends C2815a<ArrayList<Resource>> {
            public b() {
            }
        }

        public C7876t0() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int i11, Bundle bundle) {
            ArrayList<Attachment> parcelableArrayList;
            List list;
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel;
            if (bundle != null) {
                if (i11 != 14720) {
                    if (i11 != 65369 || (parcelableArrayList = bundle.getParcelableArrayList("list")) == null) {
                        return;
                    }
                    for (Attachment attachment : parcelableArrayList) {
                        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel2 = NewCommonHtmlEditorFragment.this.f25613D;
                        if (newCommonHtmlEditorViewModel2 != null && newCommonHtmlEditorViewModel2.m30710D0() != null) {
                            NewCommonHtmlEditorFragment.this.f25613D.m30710D0().m30599p1(attachment, false);
                        }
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
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                Attachment attachment2 = (Attachment) it.next();
                                NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel3 = NewCommonHtmlEditorFragment.this.f25613D;
                                if (newCommonHtmlEditorViewModel3 != null && newCommonHtmlEditorViewModel3.m30710D0() != null) {
                                    NewCommonHtmlEditorFragment.this.f25613D.m30710D0().m30599p1(attachment2, false);
                                }
                            }
                            return;
                        }
                        return;
                    }
                    if (C26117w.m106852d(strOptString, C23252g.f85767t)) {
                        String strOptString3 = new JSONObject(strOptString2).optString("classId");
                        if (C26117w.m106867s(strOptString3) || (newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D) == null || newCommonHtmlEditorViewModel.m30710D0() == null) {
                            return;
                        }
                        NewCommonHtmlEditorFragment.this.f25613D.m30710D0().m30525W2(strOptString3);
                        return;
                    }
                    if (C26117w.m106852d(strOptString, C23252g.f85759l)) {
                        NewCommonHtmlEditorFragment.this.m30024wb(C40307a.m163711e().mo63255d(string, AccountManager.m97946E().m97969F()), null);
                        return;
                    }
                    if (C26117w.m106852d(strOptString, C23252g.f85764q)) {
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            new JSONArray(jSONObject.getString(C39569b.a.f143600m));
                            if (!C26117w.m106867s(strOptString2) && (list = (List) C0133a.m638c(strOptString2, new b().m2969g())) != null && !list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    Attachment attachmentMo63268q = C40307a.m163711e().mo63268q((Resource) it2.next(), AccountManager.m97946E().m97969F());
                                    if (attachmentMo63268q != null) {
                                        arrayList2.add(attachmentMo63268q);
                                    }
                                }
                            }
                            NewCommonHtmlEditorFragment.this.m29930ub(arrayList2);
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$u */
    public class RunnableC7877u implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7877u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorFragment.this.m29897gb();
            C6335d.m22919d().mo22909i("console", "-------onKeyboardShow()------");
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = NewCommonHtmlEditorFragment.this;
            if (newCommonHtmlEditorFragment.f25621L) {
                newCommonHtmlEditorFragment.f25621L = false;
            } else {
                NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = newCommonHtmlEditorFragment.f25613D;
                if (newCommonHtmlEditorViewModel != null) {
                    newCommonHtmlEditorViewModel.m30765P();
                }
                NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel2 = NewCommonHtmlEditorFragment.this.f25613D;
                if (newCommonHtmlEditorViewModel2 != null && newCommonHtmlEditorViewModel2.m30804X1()) {
                    C8162a.m31301a(NewCommonHtmlEditorFragment.this.f25624i);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$u0 */
    public class C7878u0 implements Observer<String> {
        public C7878u0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = NewCommonHtmlEditorFragment.this;
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = newCommonHtmlEditorFragment.f25613D;
            if (newCommonHtmlEditorViewModel != null) {
                newCommonHtmlEditorViewModel.m30732I(str, newCommonHtmlEditorFragment.f26984e);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$v */
    public class C7879v implements Observer<int[]> {
        public C7879v() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(int[] iArr) throws Resources.NotFoundException {
            NewEditorOperationBottomFragment newEditorOperationBottomFragment = NewCommonHtmlEditorFragment.this.f25626k;
            if (newEditorOperationBottomFragment == null || iArr == null || iArr.length <= 0) {
                return;
            }
            newEditorOperationBottomFragment.m30096H9(iArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$v0 */
    public class C7880v0 implements Observer<String> {
        public C7880v0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = NewCommonHtmlEditorFragment.this;
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = newCommonHtmlEditorFragment.f25613D;
            if (newCommonHtmlEditorViewModel != null) {
                newCommonHtmlEditorViewModel.m30727H(newCommonHtmlEditorFragment.f26984e);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$w */
    public class C7881w implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ List f25702a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$w$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$action;

            public a(String str) {
                this.val$action = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
                if (newCommonHtmlEditorViewModel != null && newCommonHtmlEditorViewModel.m30710D0() != null) {
                    NewCommonHtmlEditorFragment.this.f25613D.m30710D0().m30638z0(this.val$action);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7881w(List list) {
            this.f25702a = list;
        }

        /* renamed from: a */
        public Void m30067a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (String str : this.f25702a) {
                if (C26119y.m106919e0(NewCommonHtmlEditorFragment.this.f26984e)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                NewCommonHtmlEditorFragment.this.f26984e.runOnUiThread(new a(str));
                SystemClock.sleep(50L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM30067a = m30067a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM30067a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$w0 */
    public class C7882w0 implements Observer<String> {
        public C7882w0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            NewCommonHtmlEditorFragment newCommonHtmlEditorFragment = NewCommonHtmlEditorFragment.this;
            if (newCommonHtmlEditorFragment.f25613D == null || !newCommonHtmlEditorFragment.isResumed()) {
                return;
            }
            NewCommonHtmlEditorFragment.this.f25613D.m30834d4();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$x */
    public class RunnableC7883x implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7883x() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(NewCommonHtmlEditorFragment.this.f26984e)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C6335d.m22919d().mo22909i("console", "-------onShowRecordHeader()------");
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
            if (newCommonHtmlEditorViewModel != null) {
                newCommonHtmlEditorViewModel.m30765P();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$x0 */
    public class C7884x0 implements Observer<Boolean> {
        public C7884x0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool == null || NewCommonHtmlEditorFragment.this.f25626k == null) {
                return;
            }
            if (bool.booleanValue()) {
                NewCommonHtmlEditorFragment.this.f25626k.m30099L9();
            } else {
                NewCommonHtmlEditorFragment.this.f25626k.m30112t9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$y */
    public class RunnableC7885y implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7885y() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
            if (newCommonHtmlEditorViewModel != null && C26117w.m106852d(newCommonHtmlEditorViewModel.m30859k0(), "voice")) {
                NewEditorOperationBottomFragment newEditorOperationBottomFragment = NewCommonHtmlEditorFragment.this.f25626k;
                if (newEditorOperationBottomFragment != null) {
                    newEditorOperationBottomFragment.m30107o9();
                }
                NewCommonHtmlEditorFragment.this.f25613D.m30772Q2(null);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$y0 */
    public class ViewOnTouchListenerC7886y0 implements View.OnTouchListener {
        public ViewOnTouchListenerC7886y0() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
            if (newCommonHtmlEditorViewModel != null) {
                newCommonHtmlEditorViewModel.m30783S3(motionEvent.getRawX());
                NewCommonHtmlEditorFragment.this.f25613D.m30787T3(motionEvent.getRawY());
                int action = motionEvent.getAction();
                if (action == 0) {
                    NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel2 = NewCommonHtmlEditorFragment.this.f25613D;
                    newCommonHtmlEditorViewModel2.m30792U3(newCommonHtmlEditorViewModel2.m30874o1());
                    NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel3 = NewCommonHtmlEditorFragment.this.f25613D;
                    newCommonHtmlEditorViewModel3.m30797V3(newCommonHtmlEditorViewModel3.m30878p1());
                    NewCommonHtmlEditorFragment.this.f25613D.m30777R2(false);
                    NewCommonHtmlEditorFragment.this.m29878Wb();
                } else if (action == 1) {
                    if (NewCommonHtmlEditorFragment.this.f25613D.m30878p1() - NewCommonHtmlEditorFragment.this.f25613D.m30885r1() > 0.0f && NewCommonHtmlEditorFragment.this.f25613D.m30878p1() - NewCommonHtmlEditorFragment.this.f25613D.m30885r1() > Math.abs(NewCommonHtmlEditorFragment.this.f25613D.m30874o1() - NewCommonHtmlEditorFragment.this.f25613D.m30881q1()) && !NewCommonHtmlEditorFragment.this.f25624i.canScrollVertically(-1)) {
                        return true;
                    }
                    if (Math.abs(NewCommonHtmlEditorFragment.this.f25613D.m30874o1() - NewCommonHtmlEditorFragment.this.f25613D.m30881q1()) >= 5.0f || Math.abs(NewCommonHtmlEditorFragment.this.f25613D.m30878p1() - NewCommonHtmlEditorFragment.this.f25613D.m30885r1()) >= 5.0f) {
                        NewCommonHtmlEditorFragment.this.f25613D.m30731H3(System.currentTimeMillis());
                    } else if (NewCommonHtmlEditorFragment.this.f25613D.m30804X1()) {
                        NewCommonHtmlEditorFragment.this.f25613D.m30777R2(false);
                        Handler handler = NewCommonHtmlEditorFragment.this.f25615F;
                        if (handler != null) {
                            handler.removeMessages(65368);
                        }
                        NewCommonHtmlEditorFragment.this.mo30006o();
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$z */
    public class ViewOnTouchListenerC7887z implements View.OnTouchListener {
        public ViewOnTouchListenerC7887z() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = NewCommonHtmlEditorFragment.this.f25613D;
            if (newCommonHtmlEditorViewModel != null) {
                newCommonHtmlEditorViewModel.m30783S3(motionEvent.getRawX());
                NewCommonHtmlEditorFragment.this.f25613D.m30787T3(motionEvent.getRawY());
                int action = motionEvent.getAction();
                if (action == 0) {
                    NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel2 = NewCommonHtmlEditorFragment.this.f25613D;
                    newCommonHtmlEditorViewModel2.m30792U3(newCommonHtmlEditorViewModel2.m30874o1());
                    NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel3 = NewCommonHtmlEditorFragment.this.f25613D;
                    newCommonHtmlEditorViewModel3.m30797V3(newCommonHtmlEditorViewModel3.m30878p1());
                    NewCommonHtmlEditorFragment.this.f25613D.m30777R2(false);
                    NewCommonHtmlEditorFragment.this.m29878Wb();
                } else if (action == 1) {
                    if (NewCommonHtmlEditorFragment.this.f25613D.m30878p1() - NewCommonHtmlEditorFragment.this.f25613D.m30885r1() > 0.0f && NewCommonHtmlEditorFragment.this.f25613D.m30878p1() - NewCommonHtmlEditorFragment.this.f25613D.m30885r1() > Math.abs(NewCommonHtmlEditorFragment.this.f25613D.m30874o1() - NewCommonHtmlEditorFragment.this.f25613D.m30881q1()) && !NewCommonHtmlEditorFragment.this.f25624i.canScrollVertically(-1)) {
                        return true;
                    }
                    if (Math.abs(NewCommonHtmlEditorFragment.this.f25613D.m30874o1() - NewCommonHtmlEditorFragment.this.f25613D.m30881q1()) >= 5.0f || Math.abs(NewCommonHtmlEditorFragment.this.f25613D.m30878p1() - NewCommonHtmlEditorFragment.this.f25613D.m30885r1()) >= 5.0f) {
                        NewCommonHtmlEditorFragment.this.f25613D.m30731H3(System.currentTimeMillis());
                    } else if (NewCommonHtmlEditorFragment.this.f25613D.m30804X1()) {
                        NewCommonHtmlEditorFragment.this.f25613D.m30777R2(false);
                        Handler handler = NewCommonHtmlEditorFragment.this.f25615F;
                        if (handler != null) {
                            handler.removeMessages(65368);
                        }
                        NewCommonHtmlEditorFragment.this.mo30006o();
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewCommonHtmlEditorFragment$z0 */
    public interface InterfaceC7888z0 {
        /* renamed from: a */
        void m30070a();
    }

    public NewCommonHtmlEditorFragment() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: u */
    public void mo30019u(int i11) {
        m29893eb(i11, false);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: y8 */
    public int mo29659y8() {
        return 0;
    }

    /* renamed from: Ac */
    private String m29823Ac(long j11) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        return newCommonHtmlEditorViewModel != null ? newCommonHtmlEditorViewModel.m30802W3(j11) : "";
    }

    /* renamed from: Bc */
    private void m29825Bc() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30805X3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cb */
    public void m29828Cb(ArrayList<TopicFolder> arrayList, List<Group> list) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30749L1(arrayList, list, this.f26984e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cc */
    public void m29829Cc() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25631p.getLayoutParams();
        marginLayoutParams.height = -1;
        this.f25631p.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: Da */
    private void m29831Da() {
        if (this.f25613D != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("isMirror", this.f25613D.m30728H0());
            C40307a.m163709c().mo63218e(getActivity(), this, this.f25613D.m30905x0(), this.f25613D.m30894u0(), bundle, new C7849g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Db */
    public void m29832Db(ArrayList<Topic> arrayList) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30753M1(arrayList, this.f26984e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Dc */
    public void m29833Dc() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f25635t.getLayoutParams();
        layoutParams.height = 0;
        layoutParams.weight = 1.0f;
        this.f25635t.setLayoutParams(layoutParams);
    }

    /* renamed from: Ec */
    private void m29835Ec(List<AlbumItem> list) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30819a4(list);
        }
    }

    /* renamed from: Fa */
    private void m29837Fa() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            if (C26117w.m106867s(newCommonHtmlEditorViewModel.m30905x0()) && C26117w.m106867s(this.f25613D.m30894u0())) {
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86763L2(this.f25613D.m30905x0(), this.f25613D.m30894u0()).concat("&isTeachingCalendar=1"));
            webViewerParams.setUseClientTool(0);
            webViewerParams.setToolbarType(2);
            Bundle bundle = new Bundle();
            bundle.putParcelable("webViewerParams", webViewerParams);
            C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fb */
    public void m29838Fb(List<Object> list) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel;
        if (list == null || list.isEmpty() || (newCommonHtmlEditorViewModel = this.f25613D) == null) {
            return;
        }
        newCommonHtmlEditorViewModel.m30812Z0().addAll(list);
        if (this.f25613D.m30812Z0().size() == list.size()) {
            m29955Eb(this.f25613D.m30812Z0().remove(0), this.f25620K);
        }
    }

    /* renamed from: Ia */
    private void m29845Ia() {
        if (this.f25613D != null) {
            Bundle bundle = new Bundle();
            if (!C26117w.m106867s(this.f25613D.m30905x0())) {
                Course course = new Course();
                course.f23564id = this.f25613D.m30905x0();
                bundle.putParcelable("course", course);
            }
            if (!C26117w.m106867s(this.f25613D.m30894u0())) {
                Clazz clazz = new Clazz();
                clazz.f23564id = this.f25613D.m30894u0();
                bundle.putParcelable("curClazz", clazz);
            }
            bundle.putInt("from", 13107);
            C40307a.m163709c().mo63224k(getActivity(), this, this.f25613D.m30905x0(), this.f25613D.m30894u0(), bundle, 65320);
        }
    }

    /* renamed from: Ja */
    private void m29847Ja() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            if (C26117w.m106867s(newCommonHtmlEditorViewModel.m30905x0()) && C26117w.m106867s(this.f25613D.m30894u0())) {
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(String.format("https://mobilelearn.chaoxing.com/pptTestPaper/preAddQuestion2quiz?courseId=%s&classId=%s&uid=%s&appType=15&source=1&showSaveBtn=0&hideBeginButton=1&isTeachingCalendar=1", this.f25613D.m30905x0(), this.f25613D.m30894u0(), AccountManager.m97946E().m97969F().getPuid()));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setToolbarType(2);
            Bundle bundle = new Bundle();
            bundle.putParcelable("webViewerParams", webViewerParams);
            C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jb */
    public void m29848Jb() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25631p.getLayoutParams();
        int height = this.f25630o.getHeight();
        if (this.f25631p.getHeight() < height) {
            marginLayoutParams.height = height;
        } else {
            marginLayoutParams.height = this.f25631p.getHeight();
        }
        if (this.f25626k != null && this.f25633r.getVisibility() == 0) {
            marginLayoutParams.height = (int) (marginLayoutParams.height - C6514d.m23592a(this.f26984e, 35.0f));
        }
        this.f25631p.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: Kb */
    private void m29850Kb() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f25635t.getLayoutParams();
        layoutParams.height = this.f25635t.getHeight();
        layoutParams.weight = 0.0f;
        this.f25635t.setLayoutParams(layoutParams);
    }

    /* renamed from: Lb */
    private void m29852Lb(Attachment attachment, String str) {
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
        if (this.f25632q == null) {
            this.f25632q = new CustomerDialog(getContext());
        }
        this.f25632q.m24882y(false);
        this.f25632q.m24879v(string).m24880w(str2).m24867L(C25727R.string.ok_button, new DialogInterfaceOnClickListenerC7866o0(str, attachment)).m24862G(R.string.cancel, new DialogInterfaceOnClickListenerC7864n0());
        if (attachmentType == 26) {
            if (attachment.getAtt_voice().getTitleEdited() == 0) {
                this.f25632q.m24872n().setClickable(false);
                this.f25632q.m24872n().setTextColor(getResources().getColor(C25727R.color.normal_gray));
            }
        } else if (attachmentType == 29 && attachment.getAtt_video().getTitleEdited() == 0) {
            this.f25632q.m24872n().setClickable(false);
            this.f25632q.m24872n().setTextColor(getResources().getColor(C25727R.color.normal_gray));
        }
        this.f25632q.m24874p().addTextChangedListener(new C7868p0());
        this.f25632q.show();
        Handler handler = this.f25615F;
        if (handler != null) {
            handler.postDelayed(new RunnableC7870q0(), 200L);
        }
    }

    /* renamed from: Mb */
    private void m29854Mb(Intent intent) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30841f2(intent, this.f26984e);
        }
    }

    /* renamed from: Na */
    private void m29856Na() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putParcelableArrayList("mSelectedFixedItemList", new ArrayList<>());
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C40307a.m163712f().mo63275a(getActivity(), this, bundle, 65361);
    }

    /* renamed from: Pb */
    private void m29860Pb(JCameraResult jCameraResult) {
        if (jCameraResult == null) {
            return;
        }
        int optMode = jCameraResult.getOptMode();
        if (optMode != 1) {
            if (optMode == 2) {
                Uri videoUri = jCameraResult.getVideoUri();
                mo29598k();
                m29941ya(videoUri);
                return;
            }
            return;
        }
        List<Uri> imageUris = jCameraResult.getImageUris();
        if (imageUris == null || imageUris.isEmpty()) {
            return;
        }
        m29889bb(imageUris, false).observe(this, new C7865o(jCameraResult.getOcrResult()));
    }

    /* renamed from: Qa */
    private void m29862Qa() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            if (C26117w.m106867s(newCommonHtmlEditorViewModel.m30905x0()) && C26117w.m106867s(this.f25613D.m30894u0())) {
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(String.format("https://mobilelearn.chaoxing.com/pptAnswer/createTaskAnswer?courseId=%s&classId=%s&puid=%s&source=1&isTeachingCalendar=1", this.f25613D.m30905x0(), this.f25613D.m30894u0(), AccountManager.m97946E().m97969F().getPuid()));
            webViewerParams.setUseClientTool(1);
            Bundle bundle = new Bundle();
            bundle.putParcelable("webViewerParams", webViewerParams);
            C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
        }
    }

    /* renamed from: Qb */
    private void m29863Qb() {
        if (this.f25613D != null) {
            C40307a.m163709c().mo63225l(getActivity(), this, this.f25613D.m30905x0(), this.f25613D.m30894u0());
        }
    }

    /* renamed from: Rb */
    private void m29865Rb() {
        if (this.f25613D != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("url", C21883s.m87248s7(this.f25613D.m30905x0(), ""));
                bundle.putInt("useClientTool", 1);
                C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65078);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Sa */
    private void m29867Sa() {
        if (this.f25613D != null) {
            Bundle bundle = new Bundle();
            bundle.putString("url_append", "&isTeachingCalendar=1");
            C40307a.m163709c().mo63216c(getActivity(), this, this.f25613D.m30905x0(), this.f25613D.m30894u0(), bundle, 65320);
        }
    }

    /* renamed from: Sb */
    private void m29868Sb() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            if (C26117w.m106867s(newCommonHtmlEditorViewModel.m30905x0()) && C26117w.m106867s(this.f25613D.m30894u0())) {
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(C21883s.m86748K2(this.f25613D.m30905x0(), this.f25613D.m30894u0(), AccountManager.m97946E().m97969F().getPuid()));
            webViewerParams.setToolbarType(2);
            Bundle bundle = new Bundle();
            bundle.putParcelable("webViewerParams", webViewerParams);
            C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
        }
    }

    /* renamed from: Tb */
    private void m29870Tb() {
        if (this.f25613D != null) {
            Bundle bundle = new Bundle();
            bundle.putString("teachPlanId", this.f25613D.m30831d1());
            C40307a.m163709c().mo63229p(getActivity(), this, this.f25613D.m30905x0(), this.f25613D.m30894u0(), bundle, 61217);
        }
    }

    /* renamed from: Ua */
    private void m29872Ua() {
        if (this.f25613D != null) {
            Bundle bundle = new Bundle();
            bundle.putString("url_append", "&isTeachingCalendar=1");
            C40307a.m163709c().mo63234u(getActivity(), this, this.f25613D.m30905x0(), this.f25613D.m30894u0(), bundle, 65320);
        }
    }

    /* renamed from: Ub */
    private void m29873Ub() {
        if (this.f25613D != null) {
            Bundle bundle = new Bundle();
            bundle.putString("url_append", "&isTeachingCalendar=1");
            C40307a.m163709c().mo63214a(getActivity(), this, this.f25613D.m30905x0(), this.f25613D.m30894u0(), bundle, 65320);
        }
    }

    /* renamed from: Vb */
    private void m29875Vb() {
        if (this.f25613D != null) {
            Bundle bundle = new Bundle();
            bundle.putString("url_append", "&isTeachingCalendar=1");
            C40307a.m163709c().mo63235v(getActivity(), this, this.f25613D.m30905x0(), this.f25613D.m30894u0(), bundle, 65320);
        }
    }

    /* renamed from: Wa */
    private void m29877Wa() {
        if (this.f25613D != null) {
            Bundle bundle = new Bundle();
            bundle.putString("url_append", "&isTeachingCalendar=1");
            C40307a.m163709c().mo63227n(getActivity(), this, this.f25613D.m30905x0(), this.f25613D.m30894u0(), bundle, 65320);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wb */
    public void m29878Wb() {
        Handler handler = this.f25615F;
        if (handler != null) {
            handler.removeMessages(65368);
            this.f25615F.sendEmptyMessageDelayed(65368, 10000L);
        }
    }

    /* renamed from: Xa */
    private void m29880Xa() {
        if (this.f25613D != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("isMirror", this.f25613D.m30728H0());
            C40307a.m163709c().mo63221h(getActivity(), this, this.f25613D.m30905x0(), this.f25613D.m30894u0(), bundle, new C7847f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xb */
    public void m29881Xb(SpeechError speechError) {
        this.f25613D.m30718E3(false);
        m29878Wb();
        this.f25626k.m30094E9(false);
        if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            this.f25633r.setRecordStatus(1001);
        }
        m30027zc();
        m29839Fc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Yb */
    public void m29883Yb() {
        this.f25613D.m30718E3(false);
        m29878Wb();
        this.f25626k.m30094E9(false);
        if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            this.f25633r.setRecordStatus(1001);
        }
        m30027zc();
        m29839Fc();
    }

    /* renamed from: Zb */
    private void m29885Zb() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30698A2(this.f26984e);
        }
    }

    /* renamed from: bb */
    private LiveData<List<AlbumItem>> m29889bb(List<Uri> list, final boolean z11) {
        if (list != null && !list.isEmpty() && !C26119y.m106919e0(getContext())) {
            return Transformations.map(UriFile.factory().mo22841d().mo22829b(getContext(), list), new InterfaceC39210l() { // from class: com.chaoxing.libhtmleditor.ui.p0
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return NewCommonHtmlEditorFragment.m29907n9(z11, (List) obj);
                }
            });
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.postValue(new ArrayList());
        return mutableLiveData;
    }

    /* renamed from: eb */
    private void m29893eb(int i11, boolean z11) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30825c0(i11, z11);
        }
        NewEditorOperationBottomFragment newEditorOperationBottomFragment = this.f25626k;
        if (newEditorOperationBottomFragment != null) {
            newEditorOperationBottomFragment.m30105R9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fc */
    public void m29895fc(List<AlbumItem> list, String str) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30735I2(list, str, this.f26984e);
        }
    }

    /* renamed from: kb */
    private void m29903kb() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30775R0(this.f26984e);
        }
    }

    /* renamed from: lb */
    private void m29905lb() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30794V0(this.f26984e);
        }
    }

    /* renamed from: n9 */
    public static /* synthetic */ List m29907n9(boolean z11, List list) {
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
    private void m29911oc(List<AlbumItem> list) {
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

    /* renamed from: sb */
    private void m29922sb(View view) {
        this.f25635t = (RelativeLayout) view.findViewById(C7662R.id.rl_web);
        this.f25638w = view.findViewById(C7662R.id.rl_container);
        EditorWebView editorWebView = (EditorWebView) view.findViewById(C7662R.id.wv_editor);
        this.f25624i = editorWebView;
        editorWebView.setCooperateEditor(true);
        this.f25625j = view.findViewById(C7662R.id.viewLoading);
        this.f25629n = (TextView) view.findViewById(C7662R.id.tvUploading);
        TextView textView = (TextView) view.findViewById(C7662R.id.tvImageDownloading);
        this.f25639x = textView;
        textView.setVisibility(8);
        this.f25631p = (LinearLayout) view.findViewById(C7662R.id.ll_container);
        this.f25629n.setVisibility(8);
        RecordBarView recordBarView = (RecordBarView) view.findViewById(C7662R.id.rl_recordheader);
        this.f25633r = recordBarView;
        recordBarView.setVisibility(8);
        this.f25633r.f26320d.setOnClickListener(this);
        this.f25633r.setOnClickListener(this);
        this.f25633r.f26322f.setOnClickListener(this);
        this.f25637v = view.findViewById(C7662R.id.fl_footer);
        this.f25634s = (RecordRecognizeView) view.findViewById(C7662R.id.ll_sign);
    }

    /* renamed from: sc */
    private void m29923sc() {
        C37267a c37267a = new C37267a();
        c37267a.mo153228a(this.f25624i, -1);
        WebSettings webSettingsMo153229b = c37267a.mo153229b();
        webSettingsMo153229b.setJavaScriptEnabled(true);
        webSettingsMo153229b.setSavePassword(false);
        webSettingsMo153229b.setAllowFileAccessFromFileURLs(false);
        webSettingsMo153229b.setDomStorageEnabled(true);
        this.f25624i.setOnOperationCallback(new C7843d());
        this.f25624i.setWebChromeClient(new C7845e(getActivity()));
        m29937xa();
    }

    /* renamed from: tb */
    private void m29926tb(Attachment attachment) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30909y1(attachment, this.f26984e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tc */
    public void m29927tc(int i11) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24883z(C7662R.string.richtext_delete_image_tip).m24867L(C25727R.string.ok_button, new DialogInterfaceOnClickListenerC7856j0(i11)).m24862G(R.string.cancel, null).show();
        customerDialog.setCanceledOnTouchOutside(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ub */
    public void m29930ub(List<Attachment> list) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30697A1(list, this.f26984e);
        }
    }

    /* renamed from: uc */
    private void m29931uc() {
        CustomerDialog customerDialog = new CustomerDialog(this.f26984e);
        customerDialog.m24858C("出现未知错误，需要关闭页面，请前往草稿箱中找到此内容继续编辑");
        customerDialog.m24867L(C25727R.string.comment_ok, new DialogInterfaceOnClickListenerC7869q());
        customerDialog.setCanceledOnTouchOutside(false);
        customerDialog.show();
    }

    /* renamed from: xa */
    private void m29937xa() {
        try {
            if (WebViewFeature.isFeatureSupported("FORCE_DARK")) {
                this.f25624i.setBackgroundColor(0);
                if (C40307a.m163707a().mo63182a(getContext())) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        WebSettingsCompat.setAlgorithmicDarkeningAllowed(this.f25624i.getSettings(), true);
                        return;
                    } else {
                        WebSettingsCompat.setForceDark(this.f25624i.getSettings(), 2);
                        return;
                    }
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    WebSettingsCompat.setAlgorithmicDarkeningAllowed(this.f25624i.getSettings(), false);
                } else {
                    WebSettingsCompat.setForceDark(this.f25624i.getSettings(), 0);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xb */
    public void m29938xb(ArrayList<Group> arrayList) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30716E1(arrayList, this.f26984e);
        }
    }

    /* renamed from: ya */
    private void m29941ya(Uri uri) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30704C(uri, this.f26984e);
        }
    }

    /* renamed from: yb */
    private void m29942yb(ArrayList<Parcelable> arrayList) {
        this.f25626k.m30112t9();
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30729H1(arrayList, this.f26984e);
        }
    }

    /* renamed from: za */
    private void m29945za(List<ConversationInfo> list) {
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
        m29930ub(arrayList);
    }

    /* renamed from: zb */
    private void m29946zb(ArrayList<NoteBook> arrayList, ArrayList<Note> arrayList2) {
        this.f25626k.m30112t9();
        if ((arrayList == null || arrayList.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty())) {
            return;
        }
        if (arrayList != null) {
            Iterator<NoteBook> it = arrayList.iterator();
            while (it.hasNext()) {
                m29926tb(C40307a.m163716j().mo63306r(it.next()));
            }
        }
        if (arrayList2 != null) {
            Account accountM97969F = AccountManager.m97946E().m97969F();
            Iterator<Note> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                m29926tb(C40307a.m163716j().mo63300l(getActivity(), it2.next(), accountM97969F));
            }
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: A */
    public void mo29947A() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30868m2();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: A6 */
    public void mo29457A6(String str) {
        Handler handler = this.f25615F;
        if (handler != null) {
            handler.post(new RunnableC7852h0(str));
        }
    }

    /* renamed from: Aa */
    public void m29949Aa() {
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("4");
        Bundle bundle = new Bundle();
        bundle.putParcelable("attachs", redPaperParam);
        bundle.putInt(C10883e.f36843a, C10883e.f36851e);
        C40307a.m163709c().mo63223j(this.f26984e, this, bundle, 65346);
    }

    /* renamed from: Ab */
    public final void m29950Ab(Resource resource, InterfaceC7839b1 interfaceC7839b1) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30739J1(resource, interfaceC7839b1, this.f26984e);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: B8 */
    public void mo29461B8() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30847h0();
        }
    }

    /* renamed from: Bb */
    public final void m29952Bb(List<Resource> list, InterfaceC7839b1 interfaceC7839b1) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30744K1(list, interfaceC7839b1, this.f26984e);
        }
    }

    /* renamed from: Ea */
    public void m29954Ea() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36879s);
        bundle.putBoolean("choiceModel", true);
        C40307a.m163710d().mo63243d(getActivity(), this, bundle, 65348);
    }

    /* renamed from: Eb */
    public final void m29955Eb(Object obj, InterfaceC7839b1 interfaceC7839b1) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CloudDiskFile1) {
            m30021vb((CloudDiskFile1) obj, interfaceC7839b1);
        } else if (obj instanceof Resource) {
            m29950Ab((Resource) obj, interfaceC7839b1);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F2 */
    public void mo29473F2(AlbumItem albumItem) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(albumItem);
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30737J(true, arrayList, false, null, this.f26984e);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F6 */
    public void mo29475F6(String str) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30784T(str);
        }
    }

    /* renamed from: Ga */
    public void m29956Ga() {
        if (this.f25613D != null) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(String.format("https://mobilelearn.chaoxing.com/widget/quickvote/goQVote?courseId=%s&classId=%s&hideBeginButton=1&isTeachingCalendar=1", this.f25613D.m30905x0(), this.f25613D.m30894u0()));
            webViewerParams.setUseClientTool(1);
            Bundle bundle = new Bundle();
            bundle.putParcelable("webViewerParams", webViewerParams);
            C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
        }
    }

    /* renamed from: Gb */
    public boolean m29957Gb() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel == null) {
            return false;
        }
        return newCommonHtmlEditorViewModel.m30771Q1();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: H */
    public void mo29958H(boolean z11) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30879p2(z11);
        }
    }

    /* renamed from: Hb */
    public boolean m29959Hb() {
        NewEditorOperationBottomFragment newEditorOperationBottomFragment = this.f25626k;
        if (newEditorOperationBottomFragment == null) {
            return false;
        }
        return C26117w.m106852d(newEditorOperationBottomFragment.f25812S, C23913a.m97504q0());
    }

    /* renamed from: Ka */
    public void m29962Ka() {
        if (this.f25613D != null) {
            C40307a.m163709c().mo63236w(getActivity(), this, this.f25613D.m30905x0(), this.f25613D.m30894u0(), null, 65320);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: L */
    public void mo29963L(boolean z11) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30882q2(z11);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: N1 */
    public void mo29967N1(int i11) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30857j2(i11);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: O */
    public void mo29510O(int i11, String str, String str2) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30896u2(i11, str, str2);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: R */
    public void mo29971R(String str) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30713D3(str, this.f26984e);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: R0 */
    public void mo29972R0(long j11) {
        this.f25633r.f26317a.setText(m29823Ac(j11));
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: R5 */
    public void mo29523R5(boolean z11) {
        Handler handler = this.f25615F;
        if (handler != null) {
            handler.post(new RunnableC7841c0(z11));
        }
    }

    /* renamed from: Ra */
    public void m29973Ra() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86596A0(this.f26984e, 5));
        webViewerParams.setUseClientTool(1);
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: S6 */
    public void mo29526S6(String str) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30759N2(str, this.f25626k.f25838t);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: T */
    public void mo29531T(String str) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30903w2(str);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: U1 */
    public void mo29975U1() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30875o2();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V */
    public void mo29542V() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30751M();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V5 */
    public void mo29544V5(Attachment attachment, int i11, String str) {
        if (this.f25615F == null || C26119y.m106919e0(this.f26984e)) {
            return;
        }
        this.f25615F.post(new RunnableC7844d0(i11, attachment, str));
    }

    /* renamed from: Va */
    public void m29976Va() {
        if (this.f25613D != null) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(String.format("https://mobilelearn.chaoxing.com/pptSign/gotasksign?courseId=%s&classId=%s&puid=%s&source=1&showSaveBtn=0&hideBeginButton=1&isTeachingCalendar=1", this.f25613D.m30905x0(), this.f25613D.m30894u0(), AccountManager.m97946E().m97969F().getPuid()));
            webViewerParams.setUseClientTool(1);
            webViewerParams.setPostFields(m30001mb());
            Bundle bundle = new Bundle();
            bundle.putParcelable("webViewerParams", webViewerParams);
            C40307a.m163729w().mo63346b(getActivity(), this, bundle, 65320);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: X */
    public void mo29549X(boolean z11) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30785T1(z11 || this.f25626k.f25838t);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: X0 */
    public void mo29977X0() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30899v2();
        }
    }

    @Override // com.chaoxing.record.view.RecordRecognizeView.InterfaceC23931b
    /* renamed from: X5 */
    public void mo29551X5() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30718E3(false);
        }
        this.f25626k.m30094E9(false);
        if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            this.f25633r.setRecordStatus(1001);
        }
        m30027zc();
        m29839Fc();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: Y1 */
    public void mo29978Y1() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30843g0();
        }
    }

    /* renamed from: Za */
    public void m29980Za() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30788U();
        }
    }

    /* renamed from: ab */
    public final void m29981ab(String str, int i11, String str2) {
        this.f25639x.setText("正在保存图片,请稍等...");
        this.f25639x.setVisibility(0);
        C40496a.m164886b().mo31222a(new C7860l0(str)).mo31204a(this, new C7858k0(i11, str2));
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b5 */
    public void mo29563b5(String str) {
        C6518a.m23606k(this.f26984e, str).m23623s();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b9 */
    public LiveStatus mo29564b9(Attachment attachment) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            return newCommonHtmlEditorViewModel.m30757N0(attachment);
        }
        return null;
    }

    /* renamed from: bc */
    public void m29982bc() {
        MarkRecordView markRecordView = this.f25636u;
        if (markRecordView != null) {
            WindowManager.LayoutParams layoutParams = this.f25610A;
            if (layoutParams != null) {
                this.f25611B = layoutParams.x;
                this.f25612C = layoutParams.y;
            }
            this.f25641z.removeView(markRecordView);
            this.f25636u = null;
        }
    }

    /* renamed from: cb */
    public void m29983cb() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30811Z();
        }
    }

    /* renamed from: cc */
    public void m29984cc() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30717E2();
        }
    }

    /* renamed from: db */
    public void m29985db() {
        Handler handler;
        if (this.f25613D.m30767P1() || C23913a.m97492h0() == null || C23913a.m97492h0().m97565n0() != 1 || !C26117w.m106852d(this.f25626k.f25812S, C23913a.m97504q0()) || (handler = this.f25615F) == null) {
            return;
        }
        handler.postDelayed(new RunnableC7874s0(), 500L);
    }

    /* renamed from: dc */
    public void m29986dc() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel;
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel2 = this.f25613D;
        if ((newCommonHtmlEditorViewModel2 == null || !newCommonHtmlEditorViewModel2.m30804X1()) && (newCommonHtmlEditorViewModel = this.f25613D) != null) {
            newCommonHtmlEditorViewModel.m30721F2();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: e6 */
    public void mo29574e6(String str) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30756N(str, this.f25626k.f25838t);
        }
    }

    /* renamed from: ec */
    public void m29987ec(EditorData editorData) {
        if (editorData != null) {
            this.f25613D.m30725G2(editorData);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: f0 */
    public void mo29988f0(int i11) {
        this.f25629n.setVisibility(i11);
    }

    /* renamed from: fb */
    public void m29990fb() {
        if (C26117w.m106852d(this.f25626k.f25812S, C23913a.m97504q0())) {
            C23913a.m97464F0();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: g */
    public void mo29991g(boolean z11) {
        InterfaceC7842c1 interfaceC7842c1 = this.f25622M;
        if (interfaceC7842c1 != null) {
            interfaceC7842c1.m30049g(z11);
        }
    }

    /* renamed from: gc */
    public void m29992gc(int i11) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30750L2(i11, false, this.f25626k.f25838t, this.f26984e);
        }
    }

    /* renamed from: hb */
    public LiveData<String> m29993hb() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        return newCommonHtmlEditorViewModel != null ? newCommonHtmlEditorViewModel.m30877p0() : new MediatorLiveData();
    }

    /* renamed from: hc */
    public void m29994hc(int i11, boolean z11) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30750L2(i11, z11, this.f25626k.f25838t, this.f26984e);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: j3 */
    public void mo29594j3(String str) {
        Handler handler = this.f25615F;
        if (handler != null) {
            handler.post(new RunnableC7848f0(str));
        }
    }

    /* renamed from: jb */
    public Attachment m29997jb(Course course, Knowledge knowledge) {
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

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m, com.chaoxing.record.view.RecordRecognizeView.InterfaceC23931b
    /* renamed from: k */
    public void mo29598k() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30827c2(C23913a.m97488e0());
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: k0 */
    public void mo29998k0() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30890s2();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: k6 */
    public void mo29600k6(String str, int i11, String str2, int i12) {
        mo29498L4(str, i11, str2, i12, "");
    }

    /* renamed from: kc */
    public void m29999kc(boolean z11) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30813Z2(z11);
        }
    }

    /* renamed from: lc */
    public void m30000lc(InterfaceC7888z0 interfaceC7888z0) {
        this.f25617H = interfaceC7888z0;
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        Handler handler = this.f25615F;
        if (handler != null) {
            handler.postDelayed(new RunnableC7873s(), 20L);
            this.f25615F.postDelayed(new RunnableC7875t(), 50L);
            this.f25615F.postDelayed(new RunnableC7877u(), 200L);
        }
    }

    /* renamed from: mb */
    public HashMap<String, String> m30001mb() {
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

    /* renamed from: mc */
    public void m30002mc(String str, String str2, boolean z11) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30865l3(str, str2, z11);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: n */
    public void mo30003n() {
        NewEditorOperationBottomFragment newEditorOperationBottomFragment = this.f25626k;
        if (newEditorOperationBottomFragment != null) {
            newEditorOperationBottomFragment.m30110r9();
        }
    }

    /* renamed from: nc */
    public void m30005nc(InterfaceC7836a1 interfaceC7836a1) {
        this.f25616G = interfaceC7836a1;
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30872n3(interfaceC7836a1);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: o */
    public void mo30006o() {
        if (this.f25613D.m30804X1()) {
            m29883Yb();
        } else {
            mo29489I3();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: o1 */
    public void mo30007o1(Attachment attachment) {
        this.f25629n.setVisibility(8);
        UploadAttachment uploadAttachment = new UploadAttachment();
        uploadAttachment.setAttachment(attachment);
        uploadAttachment.setAttachmentType(26);
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null && newCommonHtmlEditorViewModel.m30911z0() != null) {
            uploadAttachment.setId(this.f25613D.m30911z0().getId());
        }
        uploadAttachment.setFrom(C10883e.f36841Y);
        mo30013q0(false);
        if (attachment != null) {
            ArrayList<Attachment> arrayList = new ArrayList<>();
            arrayList.add(attachment);
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel2 = this.f25613D;
            if (newCommonHtmlEditorViewModel2 != null && newCommonHtmlEditorViewModel2.m30911z0() != null) {
                this.f25613D.m30911z0().setAttachmentList(arrayList);
            }
            m29926tb(attachment);
        }
        m29827Ca(attachment, uploadAttachment);
    }

    /* renamed from: ob */
    public final void m30008ob(String str, int i11, String str2) {
        this.f25613D.m30837e3(str2);
        this.f25613D.m30842f3(i11);
        C40307a.m163718l().mo63318c(this.f26984e, this, str, 1, i11, this.f25628m);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        Attachment attachment;
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel;
        ArrayList parcelableArrayListExtra;
        ArrayList parcelableArrayListExtra2;
        ArrayList parcelableArrayListExtra3;
        Attachment attachment2;
        ArrayList<CloudDiskFile1> parcelableArrayListExtra4;
        Parcelable[] parcelableArrayExtra;
        Bundle bundleExtra;
        new ArrayList();
        if (i11 == 62241 || i11 == 62242) {
            if (i11 == 62241) {
                if (i12 == -1) {
                    m29860Pb((JCameraResult) intent.getParcelableExtra("data"));
                }
            } else if (i11 == 62242 && i12 == -1) {
                m29858Ob(AlbumSelector.m27595e(intent));
            }
        } else if (i11 == 62244) {
            if (i12 == -1 && intent != null && (bundleExtra = intent.getBundleExtra("data")) != null) {
                m30024wb(bundleExtra.getParcelableArrayList("selectedCloudList"), null);
            }
        } else if (i11 == 62247) {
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
                m30024wb(parcelableArrayListExtra4, null);
            }
        } else if (i11 == 65317) {
            if (i12 == -1 && intent != null) {
                ArrayList<Parcelable> arrayList2 = (ArrayList) C40307a.m163713g().mo63281a(intent);
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    return;
                } else {
                    m29942yb(arrayList2);
                }
            }
        } else if (i11 == 65320) {
            if (i12 == -1 && intent != null) {
                m29930ub(intent.getParcelableArrayListExtra("attachmentList"));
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
                m29926tb(attachment2);
            }
        } else if (i11 != 65348 || intent == null) {
            if (i11 == 65331) {
                if (i12 == -1) {
                    m29941ya(intent.getData());
                }
            } else if (i11 == 65332) {
                if (i12 == -1) {
                    m29941ya(Uri.fromFile(new File(intent.getStringExtra("video_uri"))));
                }
            } else if (i11 == 62246) {
                if (i12 == -1 && intent != null) {
                    m29926tb((Attachment) intent.getParcelableExtra("attachment"));
                }
            } else if (i11 == 65360) {
                if (i12 == -1 && intent != null && (parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra2.isEmpty()) {
                    Iterator it = parcelableArrayListExtra2.iterator();
                    while (it.hasNext()) {
                        m29926tb((Attachment) it.next());
                    }
                }
            } else if (i11 == f25592j2) {
                if (i12 == -1 && intent != null) {
                    m29854Mb(intent);
                }
            } else if (i11 == 65361) {
                if (i12 == -1 && intent != null && (parcelableArrayListExtra = intent.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra.isEmpty()) {
                    Iterator it2 = parcelableArrayListExtra.iterator();
                    while (it2.hasNext()) {
                        m29926tb((Attachment) it2.next());
                    }
                }
            } else if (i11 == 65315) {
                if (i12 == -1 && intent != null) {
                    List<AlbumItem> list = (List) intent.getSerializableExtra(C41240a.f149751n);
                    if (list != null && !list.isEmpty()) {
                        m29835Ec(list);
                    }
                    String stringExtra = intent.getStringExtra("ocrText");
                    if (!C26117w.m106867s(stringExtra) && (newCommonHtmlEditorViewModel = this.f25613D) != null && newCommonHtmlEditorViewModel.m30710D0() != null) {
                        this.f25613D.m30710D0().m30449E0();
                        this.f25613D.m30710D0().m30615t1(stringExtra);
                    }
                }
            } else if (i11 != 65318 || intent == null) {
                if (i11 == 61217) {
                    if (i12 == -1 && intent != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(intent.getStringExtra("value"));
                            if (C26117w.m106852d(jSONObject.optString("typeflag"), C23252g.f85766s)) {
                                ArrayList arrayList3 = (ArrayList) C0133a.m638c(jSONObject.optString(C39569b.a.f143600m), new C7863n().m2969g());
                                if (arrayList3 != null) {
                                    m29930ub(arrayList3);
                                }
                            }
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    }
                } else if (i11 == this.f25628m && i12 == -1 && intent != null) {
                    String strMo63320e = C40307a.m163718l().mo63320e(intent);
                    NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel2 = this.f25613D;
                    if (newCommonHtmlEditorViewModel2 != null) {
                        newCommonHtmlEditorViewModel2.m30839f0(strMo63320e);
                    }
                }
            } else if (i12 == -1 && (attachment = (Attachment) intent.getParcelableExtra("noteAttachment")) != null) {
                this.f25626k.m30112t9();
                m29926tb(attachment);
            }
        } else if (i12 == -1 && (parcelableArrayListExtra3 = intent.getParcelableArrayListExtra("selectedItems")) != null) {
            m29945za(parcelableArrayListExtra3);
        }
        m29905lb();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C26119y.m106911a0(this.f26984e, this.f25624i);
        m29825Bc();
        this.f26984e.getWindow().clearFlags(128);
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30702B2();
        }
        m29982bc();
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30773Q3(i14 - i12);
        }
        super.onLayoutChange(view, i11, i12, i13, i14, i15, i16, i17, i18);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: p0 */
    public void mo30009p0() {
        this.f25613D.m30718E3(false);
        m29878Wb();
        this.f25626k.m30094E9(false);
        m29982bc();
        m29839Fc();
        this.f25633r.m30952b();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: p1 */
    public void mo30010p1(boolean z11) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30769Q(z11);
        }
    }

    /* renamed from: pc */
    public void m30011pc(NoteBook noteBook) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30914z3(noteBook, getViewLifecycleOwner());
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: q */
    public void mo30012q() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30871n2(this.f26984e);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: q0 */
    public void mo30013q0(boolean z11) {
        Handler handler;
        if (C26119y.m106919e0(this.f26984e)) {
            return;
        }
        if (!m31661k9()) {
            m29829Cc();
        }
        this.f25633r.f26319c.setVisibility(8);
        if (!z11) {
            this.f25633r.setVisibility(8);
            this.f25633r.f26321e.m97634a();
            NewEditorOperationBottomFragment newEditorOperationBottomFragment = this.f25626k;
            if (newEditorOperationBottomFragment != null) {
                newEditorOperationBottomFragment.m30097I9(C7662R.drawable.note_richtext_pic_voice);
                return;
            }
            return;
        }
        if (this.f25633r.getVisibility() == 8 && (handler = this.f25615F) != null) {
            handler.postDelayed(new RunnableC7883x(), 500L);
        }
        if (C23913a.m97492h0() == null) {
            this.f25633r.setVisibility(8);
            this.f25633r.f26321e.m97634a();
            NewEditorOperationBottomFragment newEditorOperationBottomFragment2 = this.f25626k;
            if (newEditorOperationBottomFragment2 != null) {
                newEditorOperationBottomFragment2.m30097I9(C7662R.drawable.note_richtext_pic_voice);
                return;
            }
            return;
        }
        int iM97565n0 = C23913a.m97492h0().m97565n0();
        if (iM97565n0 == 1) {
            this.f25633r.f26319c.setVisibility(8);
            this.f25633r.f26321e.setVisibility(0);
        } else if (iM97565n0 == 4) {
            this.f25633r.f26319c.setVisibility(0);
            this.f25633r.f26321e.setVisibility(8);
        }
        NewEditorOperationBottomFragment newEditorOperationBottomFragment3 = this.f25626k;
        if (newEditorOperationBottomFragment3 != null) {
            newEditorOperationBottomFragment3.m30097I9(C7662R.drawable.note_richtext_pic_voice_gray);
        }
        this.f25633r.setVisibility(0);
    }

    /* renamed from: qb */
    public void m30014qb() {
        NewEditorOperationBottomFragment newEditorOperationBottomFragment = this.f25626k;
        if (newEditorOperationBottomFragment != null) {
            newEditorOperationBottomFragment.m30112t9();
        }
    }

    /* renamed from: qc */
    public void m30015qc(InterfaceC7842c1 interfaceC7842c1) {
        this.f25622M = interfaceC7842c1;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: r1 */
    public void mo30016r1(int i11, boolean z11) {
        if (i11 == C7662R.string.attach_take_pic) {
            m29841Gc();
            return;
        }
        if (i11 == C7662R.string.attach_picture) {
            m29970Pa(0);
            return;
        }
        if (i11 == C7662R.string.attach_note) {
            m29969Oa();
            return;
        }
        if (i11 == C7662R.string.attach_grouplist) {
            m29964La();
            return;
        }
        if (i11 == C7662R.string.attach_video) {
            m29979Ya();
            return;
        }
        if (i11 == C7662R.string.attach_qa) {
            m29973Ra();
            return;
        }
        if (i11 == C7662R.string.attach_my) {
            m29974Ta();
            return;
        }
        if (i11 == C7662R.string.attach_red_packet) {
            m29949Aa();
            return;
        }
        if (i11 == C7662R.string.attach_chat_group) {
            m29954Ea();
            return;
        }
        if (i11 == C25727R.string.attach_yun_pan) {
            m29914pb();
            return;
        }
        if (i11 == C7662R.string.attach_file) {
            m29843Ha();
            return;
        }
        if (i11 == C7662R.string.attach_live) {
            m29966Ma();
            return;
        }
        if (i11 == C7662R.string.attach_location) {
            m29901jc();
            return;
        }
        if (i11 == C7662R.string.attach_linker) {
            m29939xc();
            return;
        }
        if (i11 == C7662R.string.attach_microcourse) {
            m29856Na();
            return;
        }
        if (i11 == C7662R.string.attach_grade) {
            m29962Ka();
            return;
        }
        if (i11 == C7662R.string.attach_examination) {
            InterfaceC7842c1 interfaceC7842c1 = this.f25622M;
            if (interfaceC7842c1 == null || !interfaceC7842c1.m30052j()) {
                m29847Ja();
                return;
            }
            return;
        }
        if (i11 == C7662R.string.attach_vote) {
            m29956Ga();
            return;
        }
        if (i11 == C7662R.string.attach_sign_in) {
            InterfaceC7842c1 interfaceC7842c12 = this.f25622M;
            if (interfaceC7842c12 == null || !interfaceC7842c12.m30050h()) {
                m29976Va();
                return;
            }
            return;
        }
        if (i11 == C7662R.string.attach_punchcard) {
            InterfaceC7842c1 interfaceC7842c13 = this.f25622M;
            if (interfaceC7842c13 != null) {
                interfaceC7842c13.m30051i();
                return;
            }
            return;
        }
        if (i11 == C7662R.string.attach_preemptive_answer) {
            m29862Qa();
            return;
        }
        if (i11 == C25727R.string.attach_student_feed_back) {
            m29868Sb();
            return;
        }
        if (i11 == C25727R.string.att_class_task_timer) {
            m29837Fa();
            return;
        }
        if (i11 == C7662R.string.attach_sel_person) {
            m29872Ua();
            return;
        }
        if (i11 == C7662R.string.attach_discuss_mission) {
            m29845Ia();
            return;
        }
        if (i11 == C7662R.string.attach_vote_question) {
            m29867Sa();
            return;
        }
        if (i11 == C7662R.string.attach_missions) {
            m29877Wa();
            return;
        }
        if (i11 == C7662R.string.attach_select_chapter) {
            m29831Da();
            return;
        }
        if (i11 == C7662R.string.attach_datum) {
            m29880Xa();
            return;
        }
        if (i11 == C7662R.string.attach_homework) {
            m29870Tb();
            return;
        }
        if (i11 == C7662R.string.attach_white_board) {
            m29875Vb();
            return;
        }
        if (i11 == C7662R.string.attach_notice) {
            m29863Qb();
            return;
        }
        if (i11 == C7662R.string.attach_aubum) {
            m29970Pa(2);
        } else if (i11 == C7662R.string.course_teach_res_lib) {
            m29865Rb();
        } else if (i11 == C7662R.string.attach_test_mission) {
            m29873Ub();
        }
    }

    /* renamed from: rb */
    public void m30017rb() {
        NewEditorOperationBottomFragment newEditorOperationBottomFragment = new NewEditorOperationBottomFragment();
        this.f25626k = newEditorOperationBottomFragment;
        newEditorOperationBottomFragment.m30116x9(this.f25613D.m30776R1());
        this.f25626k.m30095F9(new C7840c());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: u0 */
    public void mo30020u0() {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30836e2();
        }
        if (this.f25613D.m30715E0() != null) {
            this.f25613D.m30715E0().mo30028K();
        }
        this.f25633r.setRecordStatus(1001);
        m29985db();
        mo30013q0(true);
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

    /* renamed from: vb */
    public final void m30021vb(CloudDiskFile1 cloudDiskFile1, InterfaceC7839b1 interfaceC7839b1) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30706C1(cloudDiskFile1, interfaceC7839b1, this.f26984e);
        }
    }

    /* renamed from: vc */
    public void m30022vc(int i11, ArrayList<OpenImage> arrayList) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel;
        if (arrayList == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            OpenImage openImage = arrayList.get(i12);
            AlbumItem albumItem = new AlbumItem();
            albumItem.setId(openImage.getId());
            albumItem.setMediaUrl(openImage.getUrl());
            albumItem.setMediaPath("");
            if (TextUtils.isEmpty("")) {
                albumItem.setFromServer(true);
            }
            if (i11 == i12 && (newCommonHtmlEditorViewModel = this.f25613D) != null) {
                newCommonHtmlEditorViewModel.m30828c3(openImage.getId());
            }
            albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
            albumItem.setUploadOriginal(true);
            arrayList2.add(albumItem);
        }
        if (i11 < 0) {
            i11 = 0;
        }
        m29911oc(arrayList2);
        Bundle bundle = new Bundle();
        bundle.putSerializable(C41240a.f149751n, arrayList2);
        bundle.putInt("position", i11);
        bundle.putInt(C10883e.f36843a, C10883e.f36841Y);
        bundle.putInt("previewMode", 1);
        C40307a.m163718l().mo63316a(this.f26984e, this, bundle, 65315);
        C8162a.m31301a(getActivity().getCurrentFocus());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: w */
    public void mo30023w(byte[] bArr, double d11) {
        this.f25633r.setVisibility(0);
        this.f25633r.f26321e.m97636c(d11);
        if (bArr.length > 0 && this.f25613D.m30804X1()) {
            C8186j.m31385a().m31389e(bArr);
        }
    }

    /* renamed from: wb */
    public final void m30024wb(ArrayList<CloudDiskFile1> arrayList, InterfaceC7839b1 interfaceC7839b1) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30711D1(arrayList, interfaceC7839b1, this.f26984e);
        }
    }

    /* renamed from: wc */
    public void m30025wc(int i11, List<String> list) {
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
        m29911oc(arrayList);
        Bundle bundle = new Bundle();
        bundle.putSerializable(C41240a.f149751n, arrayList);
        bundle.putInt("position", i11);
        bundle.putInt(C10883e.f36843a, C10883e.f36841Y);
        bundle.putInt("previewMode", 1);
        C40307a.m163718l().mo63316a(this.f26984e, this, bundle, 65315);
        C8162a.m31301a(getActivity().getCurrentFocus());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: z */
    public void mo30026z(Attachment attachment) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30886r2(attachment);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: z4 */
    public void mo29665z4(Attachment attachment) {
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30913z2(attachment);
        }
    }

    /* renamed from: Ca */
    private void m29827Ca(Attachment attachment, UploadAttachment uploadAttachment) {
        C23913a.m97464F0();
        this.f25626k.f25838t = false;
        mo30013q0(false);
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null && newCommonHtmlEditorViewModel.m30715E0() != null) {
            this.f25613D.m30715E0().mo30043g0(uploadAttachment);
        }
    }

    /* renamed from: Fc */
    private void m29839Fc() {
        C8186j.m31385a().m31388d();
    }

    /* renamed from: Gc */
    private void m29841Gc() {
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

    /* renamed from: Ha */
    private void m29843Ha() {
        C40307a.m163709c().mo63217d(this.f26984e, this, this.f25624i.getRootView(), 62247, 62245);
    }

    /* renamed from: Ob */
    private void m29858Ob(AlbumResult albumResult) {
        m29889bb(albumResult.getSelectedList(), albumResult.isChooseOriginal()).observe(this, new C7867p());
    }

    /* renamed from: ac */
    private void m29887ac() {
        C6335d.m22919d().m23008u().mo22907e(getClass().getSimpleName(), "---reloadWebView()---webview被销毁后重新加载");
        if (this.f25613D != null) {
            EditorWebView editorWebView = new EditorWebView(getContext());
            this.f25635t.removeView(this.f25624i);
            this.f25635t.addView(editorWebView, 0, new RelativeLayout.LayoutParams(-1, -1));
            this.f25624i = editorWebView;
            editorWebView.setOnTouchListener(new ViewOnTouchListenerC7887z());
            m29923sc();
            if (this.f25613D.m30733I0() == null) {
                this.f25613D.m30887r3(new C8025w1(requireActivity(), "javaJs"));
            }
            this.f25624i.addJavascriptInterface(this.f25613D.m30733I0(), "javaJs");
            if (this.f25613D.m30710D0() == null) {
                this.f25613D.m30869m3(new C8019u1(this.f25624i, m22178i9()));
                this.f25613D.m30710D0().m30621u3();
                this.f25613D.m30710D0().m30557e3(this);
                this.f25613D.m30710D0().m30553d3(true);
                this.f25613D.m30710D0().m30525W2(this.f25613D.m30894u0());
                this.f25613D.m30710D0().m30541a3(this.f25613D.m30905x0());
                this.f25613D.m30710D0().m30625v3(this.f25613D.m30860k1());
                this.f25613D.m30710D0().m30545b3(this.f25613D.m30908y0());
            } else {
                this.f25613D.m30710D0().m30463H2(this.f25624i);
            }
            this.f25613D.m30733I0().m30645c(this.f25613D.m30710D0());
            InterfaceC7836a1 interfaceC7836a1 = this.f25616G;
            if (interfaceC7836a1 != null) {
                String strMo30035a = interfaceC7836a1.mo30035a();
                if (!C26117w.m106867s(strMo30035a)) {
                    this.f25613D.m30911z0().setResultData(strMo30035a);
                }
            }
            m29951Ba();
            this.f25624i.setWebViewClient(new C7835a0());
            EditorWebView editorWebView2 = this.f25624i;
            String strM29995ib = m29995ib();
            if (!C0264s.m968a(editorWebView2)) {
                editorWebView2.loadUrl(strM29995ib);
            } else {
                NBSWebLoadInstrument.loadUrl((View) editorWebView2, strM29995ib);
            }
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
            if (newCommonHtmlEditorViewModel != null && newCommonHtmlEditorViewModel.m30705C0() != null) {
                int prohibitTopicPasting = this.f25613D.m30705C0().getProhibitTopicPasting();
                EditorWebView editorWebView3 = this.f25624i;
                if (editorWebView3 != null) {
                    editorWebView3.setProhibitTopicPasting(prohibitTopicPasting);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gb */
    public void m29897gb() {
        List<String> listM29282d = C7695l.m29279c(getContext()).m29282d();
        if (listM29282d != null && !listM29282d.isEmpty()) {
            C40496a.m164886b().mo31222a(new C7881w(listM29282d)).execute();
            C7695l.m29279c(getContext()).m29292n(null);
        }
    }

    /* renamed from: jc */
    private void m29901jc() {
        C40307a.m163709c().mo63219f(this.f26984e, this, null, 65360);
    }

    /* renamed from: pb */
    private void m29914pb() {
        C40307a.m163709c().mo63226m(this, new C7859l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rc */
    public void m29919rc(int i11) {
        if (!C26119y.m106919e0(getContext())) {
            int iM23592a = (int) C6514d.m23592a(getContext(), 213.0f);
            int iM23592a2 = (int) C6514d.m23592a(getContext(), 310.0f);
            if (i11 < iM23592a) {
                i11 = iM23592a;
            } else if (i11 > iM23592a2) {
                i11 = iM23592a2;
            }
            NewEditorOperationBottomFragment newEditorOperationBottomFragment = this.f25626k;
            if (newEditorOperationBottomFragment != null) {
                newEditorOperationBottomFragment.m30093D9(i11);
            }
        }
    }

    /* renamed from: xc */
    private void m29939xc() {
        C40307a.m163709c().mo63220g(this.f26984e, this, null, f25592j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yc */
    public void m29943yc(int i11) {
        if (!C26119y.m106919e0(getContext())) {
            this.f25613D.m30782S2(i11);
            this.f25613D.m30718E3(true);
            this.f25626k.m30094E9(true);
            this.f25633r.setRecordStatus(1000);
            C26119y.m106911a0(getActivity(), this.f25624i);
            C8186j.m31385a().m31387c(getContext(), new C7838b0());
            NewEditorOperationBottomFragment newEditorOperationBottomFragment = this.f25626k;
            if (newEditorOperationBottomFragment != null) {
                newEditorOperationBottomFragment.m30102O9();
            }
        }
    }

    /* renamed from: Ba */
    public void m29951Ba() {
        if (C23913a.m97492h0() != null && !C26117w.m106867s(C23913a.m97494i0()) && C26117w.m106852d(C23913a.m97494i0(), NewCommonHtmlEditorViewModel.m30663T0())) {
            this.f25633r.setVisibility(0);
            this.f25633r.f26317a.setText(m29823Ac(C23913a.m97492h0().m97553f0()));
            if (C23913a.m97492h0().m97565n0() == 1) {
                this.f25633r.setRecordStatus(1001);
                return;
            } else {
                if (C23913a.m97492h0().m97565n0() == 4) {
                    this.f25633r.m30952b();
                    return;
                }
                return;
            }
        }
        this.f25633r.setVisibility(8);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: D */
    public void mo29953D() {
        if (!m31661k9()) {
            NewEditorOperationBottomFragment newEditorOperationBottomFragment = this.f25626k;
            if (newEditorOperationBottomFragment.f25834p == 0) {
                newEditorOperationBottomFragment.m30090A9(false);
                m29878Wb();
                return;
            }
        }
        this.f25626k.m30090A9(true);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: H3 */
    public void mo29484H3(ArrayList<OpenImage> arrayList, int i11) {
        m30022vc(i11, arrayList);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: I */
    public void mo29960I(boolean z11) {
        if (m31661k9()) {
            C26119y.m106911a0(getActivity(), this.f25624i);
            if (!z11) {
                m29850Kb();
                new AsyncTaskC7851h().executeOnExecutor(f25551T, new Void[0]);
            }
        }
    }

    @Override // com.chaoxing.record.view.RecordRecognizeView.InterfaceC23931b
    /* renamed from: I3 */
    public void mo29489I3() {
        NewEditorOperationBottomFragment newEditorOperationBottomFragment;
        if (C23913a.m97492h0() != null && (newEditorOperationBottomFragment = this.f25626k) != null && !C26117w.m106852d(newEditorOperationBottomFragment.f25812S, C23913a.m97504q0())) {
            C6518a.m23606k(this.f26984e, "有其他录音正在进行").m23623s();
        } else if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            m29943yc(1);
        }
    }

    /* renamed from: Ib */
    public final void m29961Ib(String str, int i11, String str2) {
        String strM4697f = C3030c.m4697f(str);
        if (!C26117w.m106867s(strM4697f) && new File(strM4697f).exists()) {
            m30008ob(strM4697f, i11, str2);
        } else {
            ComponentCallbacks2C5403c.m17357H(this.f26984e).mo17592t().load(str).m17544j1(new C7862m0(strM4697f, i11, str2));
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: J8 */
    public void mo29491J8(List<String> list, int i11) {
        m30025wc(i11, list);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: L4 */
    public void mo29498L4(String str, int i11, String str2, int i12, String str3) {
        int i13;
        if (System.currentTimeMillis() - this.f25613D.m30826c1() < 500 || C26119y.m106919e0(this.f26984e)) {
            return;
        }
        this.f25621L = true;
        int scale = (int) (this.f25624i.getScale() * i11);
        this.f25624i.getLocationOnScreen(new int[2]);
        int iM23592a = (int) ((scale + r1[1]) - C6514d.m23592a(this.f26984e, 40.0f));
        if (iM23592a < 0) {
            i13 = 0;
        } else {
            i13 = iM23592a;
        }
        this.f25640y = C40307a.m163718l().mo63317b(this.f25624i, str, str2, i13, true, getContext(), new C7854i0(i12, str2, str3));
    }

    /* renamed from: La */
    public void m29964La() {
        C40307a.m163709c().mo63231r(this.f26984e, this.f25619J);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: M */
    public void mo29965M() {
        if (m31661k9()) {
            C8162a.m31301a(this.f26984e.getCurrentFocus());
            return;
        }
        NewEditorOperationBottomFragment newEditorOperationBottomFragment = this.f25626k;
        if (newEditorOperationBottomFragment.f25834p == 0) {
            C8162a.m31305e(this.f25624i);
        } else {
            newEditorOperationBottomFragment.m30112t9();
            this.f25626k.m30115w9(false);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: M2 */
    public void mo29502M2(Attachment attachment, String str) {
        m29852Lb(attachment, str);
    }

    /* renamed from: Ma */
    public void m29966Ma() {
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

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: N2 */
    public void mo29506N2() {
        m29903kb();
    }

    /* renamed from: Nb */
    public void m29968Nb(Intent intent) {
        C6335d.m22919d().mo22909i("insertAnnex", "---onNewIntent---timemill=" + System.currentTimeMillis());
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30864l2(intent, this.f26984e);
        }
    }

    /* renamed from: Oa */
    public void m29969Oa() {
        C40307a.m163709c().mo63232s(this.f26984e, this, 65318, 65317, null, 0, 0);
    }

    /* renamed from: Pa */
    public void m29970Pa(int i11) {
        AlbumSelector.C7438b c7438bM27606i = AlbumSelector.m27593c().m27601d(i11).m27604g(20).m27605h(true).m27608k(VideoConfig.create(true).setMaxLimitSize(1073741824L)).m27606i(AlbumSelector.UriMode.MEDIA);
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null && newCommonHtmlEditorViewModel.m30795V1() && i11 == 2) {
            c7438bM27606i.m27602e(NewCommonHtmlEditorViewModel.m30660G0() - this.f25613D.m30720F0());
            c7438bM27606i.m27600c(new C37735e());
        }
        c7438bM27606i.m27610m(this, 62242);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: S7 */
    public void mo29527S7(List<String> list, int i11, int[] iArr) {
        m30025wc(i11, list);
    }

    /* renamed from: Ta */
    public void m29974Ta() {
        C40307a.m163709c().mo63230q(this.f26984e, this, 65319, this.f25618I);
    }

    /* renamed from: Ya */
    public void m29979Ya() {
        C40307a.m163709c().mo63228o(this.f26984e, this, null, 65332);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: a6 */
    public void mo29560a6() {
        if (isResumed()) {
            m29984cc();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: b3 */
    public void mo29562b3() {
        C6335d.m22919d().mo22909i("insertAnnex", "---allAnnexLoaded---timemill=" + System.currentTimeMillis());
        this.f25613D.m30708C3(this.f26984e, new C7837b());
    }

    @Subscribe
    public void existCopy(C32608f c32608f) {
        if (isResumed()) {
            m29984cc();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: g2 */
    public void mo29584g2(List<String> list, int i11) {
        m30025wc(i11, list);
    }

    /* renamed from: ib */
    public String m29995ib() {
        return C7690g.m29186T(getContext()).m29232Y();
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: l4 */
    public void mo29603l4(String str) {
        int iM97553f0;
        if (!C26117w.m106867s(str) && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1 && C26117w.m106852d(this.f25626k.f25812S, C23913a.m97504q0())) {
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
                Handler handler = this.f25615F;
                if (handler != null) {
                    handler.post(new RunnableC7846e0(strM97488e0, iM97553f0, strOptString, iOptInt));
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
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null && newCommonHtmlEditorViewModel.m30715E0() != null) {
            this.f25613D.m30715E0().mo30040d0();
        }
        this.f25626k.m30115w9(false);
        m29878Wb();
        Handler handler = this.f25615F;
        if (handler != null) {
            handler.postDelayed(new RunnableC7871r(), 300L);
        }
    }

    /* renamed from: nb */
    public final void m30004nb(String str, int i11, String str2) {
        if (!C26117w.m106867s(str)) {
            if (str.startsWith("http")) {
                m29961Ib(str, i11, str2);
                return;
            }
            if (!str.startsWith("file") && !str.startsWith("/")) {
                if (str.contains("base64")) {
                    m29981ab(str, i11, str2);
                    return;
                }
                return;
            }
            m30008ob(str, i11, str2);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f25623N);
        }
        this.f25624i.setOnTouchListener(new ViewOnTouchListenerC7886y0());
        m29923sc();
        this.f25613D.m30887r3(new C8025w1(requireActivity(), "javaJs"));
        this.f25624i.addJavascriptInterface(this.f25613D.m30733I0(), "javaJs");
        this.f25613D.m30869m3(new C8019u1(this.f25624i, m22178i9()));
        this.f25613D.m30710D0().m30621u3();
        this.f25613D.m30710D0().m30557e3(this);
        this.f25613D.m30710D0().m30553d3(true);
        this.f25613D.m30733I0().m30645c(this.f25613D.m30710D0());
        this.f25613D.m30902w1(getArguments());
        m29951Ba();
        m29885Zb();
        m30017rb();
        Bundle bundle2 = new Bundle();
        bundle2.putIntArray("list_tools", this.f25613D.m30752M0());
        bundle2.putBoolean("isFromFloatView", this.f25613D.m30790U1());
        bundle2.putBoolean("canRecord", this.f25613D.m30762O1());
        bundle2.putInt(C10883e.f36843a, this.f25613D.m30700B0());
        bundle2.putParcelable(CreateTopicActivityNew.f51311b1, this.f25613D.m30705C0());
        this.f25626k.setArguments(bundle2);
        this.f25626k.m30092C9(this);
        getChildFragmentManager().beginTransaction().add(C7662R.id.fl_footer, this.f25626k).commitAllowingStateLoss();
        this.f25626k.m30117y9(NewCommonHtmlEditorViewModel.m30663T0());
        this.f25624i.setWebViewClient(new C7834a());
        EditorWebView editorWebView = this.f25624i;
        String strM29995ib = m29995ib();
        if (!C0264s.m968a(editorWebView)) {
            editorWebView.loadUrl(strM29995ib);
        } else {
            NBSWebLoadInstrument.loadUrl((View) editorWebView, strM29995ib);
        }
        this.f25613D.m30906x1(this);
        if (this.f25613D.m30705C0() != null) {
            int prohibitTopicPasting = this.f25613D.m30705C0().getProhibitTopicPasting();
            EditorWebView editorWebView2 = this.f25624i;
            if (editorWebView2 != null) {
                editorWebView2.setProhibitTopicPasting(prohibitTopicPasting);
            }
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        EventBus.getDefault().register(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NewEditorOperationBottomFragment newEditorOperationBottomFragment;
        NBSActionInstrumentation.onClickEventEnter(view);
        RecordBarView recordBarView = this.f25633r;
        if (view == recordBarView) {
            if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                C23913a.m97492h0().m97520D0();
            } else if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 4 && (newEditorOperationBottomFragment = this.f25626k) != null) {
                newEditorOperationBottomFragment.m30103P9();
            }
        } else if (view == recordBarView.f26322f) {
            mo30006o();
        } else if (view == recordBarView.f26320d) {
            mo30003n();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = (NewCommonHtmlEditorViewModel) new ViewModelProvider(this).get(NewCommonHtmlEditorViewModel.class);
        this.f25613D = newCommonHtmlEditorViewModel;
        newCommonHtmlEditorViewModel.m30862k3(this.f25615F);
        this.f25613D.m30872n3(this.f25616G);
        this.f25613D.m30907x3(new C7694k(getContext()));
        this.f25613D.m30856j1().observe(this, new C7879v());
        this.f25613D.m30816a1().observe(this, new C7850g0());
        this.f25613D.m30852i1().observe(this, new C7872r0());
        this.f25613D.m30870n0().observe(this, new C7878u0());
        this.f25613D.m30866m0().observe(this, new C7880v0());
        this.f25613D.m30803X0().observe(this, new C7882w0());
        this.f25613D.m30821b1().observe(this, new C7884x0());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7662R.layout.fragment_common_html_editor, (ViewGroup) null);
        this.f25630o = viewInflate;
        m29922sb(viewInflate);
        View view = this.f25630o;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if ((getActivity() instanceof InterfaceC8100a) && this.f25623N != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f25623N);
        }
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30849h2();
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30845g2();
        }
        EditorWebView editorWebView = this.f25624i;
        if (editorWebView != null) {
            editorWebView.destroy();
            this.f25624i = null;
        }
        C7695l.m29279c(getContext()).m29280a();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m29982bc();
        C8162a.m31301a(getActivity().getCurrentFocus());
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30777R2(false);
        }
        Handler handler = this.f25615F;
        if (handler != null) {
            handler.removeMessages(65368);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m29985db();
        EditorWebView editorWebView = this.f25624i;
        if (editorWebView != null && !editorWebView.m30946h()) {
            NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
            if (newCommonHtmlEditorViewModel != null && newCommonHtmlEditorViewModel.m30715E0() != null && this.f25613D.m30715E0().mo30039c0()) {
                m29986dc();
            }
        } else {
            m29887ac();
        }
        m29878Wb();
        Handler handler = this.f25615F;
        if (handler != null) {
            handler.postDelayed(new RunnableC7885y(), 500L);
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
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel;
        NoteImage noteImageM157008a = c38137d.m157008a();
        if (noteImageM157008a != null && (newCommonHtmlEditorViewModel = this.f25613D) != null) {
            newCommonHtmlEditorViewModel.m30814Z3(noteImageM157008a.getImgUrl(), noteImageM157008a.getCode());
        }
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
        NewCommonHtmlEditorViewModel newCommonHtmlEditorViewModel = this.f25613D;
        if (newCommonHtmlEditorViewModel != null) {
            newCommonHtmlEditorViewModel.m30810Y3(code, iM157010b);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: t */
    public void mo30018t(Throwable th2) {
        m29839Fc();
    }

    /* renamed from: zc */
    public void m30027zc() {
        m29878Wb();
    }

    @SuppressLint({"ValidFragment"})
    public NewCommonHtmlEditorFragment(Bundle bundle) {
        setArguments(bundle == null ? new Bundle() : bundle);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: A0 */
    public void mo29948A0(boolean z11) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: Q6 */
    public void mo29518Q6(String str) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: V3 */
    public void mo29543V3(int i11) {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: f8 */
    public void mo29580f8(String str) {
    }

    /* renamed from: ic */
    public void m29996ic(String str) {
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
    /* renamed from: D3 */
    public void mo29467D3() {
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.NewEditorOperationBottomFragment.InterfaceC7935m
    /* renamed from: f1 */
    public void mo29989f1() {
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

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8028x1
    /* renamed from: F5 */
    public void mo29474F5(int i11, int i12) {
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
    /* renamed from: y2 */
    public void mo29658y2(String str, String str2, String str3) {
    }
}
