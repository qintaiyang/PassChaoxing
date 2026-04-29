package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import bw.C3030c;
import com.alibaba.android.arouter.launcher.C3731a;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.VideoConfig;
import com.chaoxing.libhtmleditor.bean.C7677a;
import com.chaoxing.libhtmleditor.bean.C7678b;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SwipeBackActivity2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttLinker;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.C8623i;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8780s3;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.CreateRedPacketFragment;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.chat.p217ui.MyLocationMapActivity;
import com.chaoxing.mobile.chat.util.C10029n;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.C13671a0;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.group.C14182k0;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.TopicEditResult;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicHistory;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicUploadParam;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.branch.GroupListActivity;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.dao.C14150l;
import com.chaoxing.mobile.group.topic.C14531c;
import com.chaoxing.mobile.group.widget.AtToInBlueEditText;
import com.chaoxing.mobile.group.widget.TopicGridView;
import com.chaoxing.mobile.group.widget.ViewOnClickListenerC16014l;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.note.C17300b;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.dao.C17329a;
import com.chaoxing.mobile.note.p238ui.C18504e;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.note.widget.C18991k0;
import com.chaoxing.mobile.redpaper.C20770b;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.util.C22758b;
import com.chaoxing.mobile.util.C22767f0;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.util.C22798v;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.p264ui.RecordVoiceFragment;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.heytap.mcssdk.constant.C27107a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import com.tencent.open.SocialConstants;
import dk.C32624v;
import ie.C33960f;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import jm.C35164d;
import md.C37735e;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41240a;
import p1063wv.C41243d;
import p1122yh.C41637d;
import p1156zg.C41939h;
import p578fh.C33065c;
import p716kf.C35305a;
import p740le.C37442g;
import p878q9.C39258a;
import p881qd.C39277c;
import p881qd.C39278d;
import p899qv.C39327a;
import p963tb.C40267b;
import p985ud.InterfaceC40499d;
import q50.InterfaceC39210l;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreateTopicActivity extends SwipeBackActivity2 implements View.OnClickListener, RecordVoiceFragment.InterfaceC23926j {

    /* renamed from: A1 */
    public static final int f51129A1 = 65315;

    /* renamed from: B1 */
    public static final int f51130B1 = 65316;

    /* renamed from: C1 */
    public static final int f51131C1 = 65317;

    /* renamed from: D1 */
    public static final int f51132D1 = 65318;

    /* renamed from: E1 */
    public static final int f51133E1 = 65319;

    /* renamed from: F1 */
    public static final int f51134F1 = 65320;

    /* renamed from: G1 */
    public static final int f51135G1 = 65321;

    /* renamed from: H1 */
    public static final int f51136H1 = 61216;

    /* renamed from: I1 */
    public static final int f51137I1 = 61217;

    /* renamed from: J1 */
    public static final int f51138J1 = 65322;

    /* renamed from: K1 */
    public static final int f51139K1 = 0;

    /* renamed from: L1 */
    public static final int f51140L1 = 1;

    /* renamed from: M1 */
    public static final int f51141M1 = 61218;

    /* renamed from: N1 */
    public static final int f51142N1 = 61219;

    /* renamed from: O1 */
    public static final int f51143O1 = 61221;

    /* renamed from: P1 */
    public static final int f51144P1 = 61222;

    /* renamed from: Q1 */
    public static final int f51145Q1 = 61223;

    /* renamed from: R1 */
    public static final int f51146R1 = 61224;

    /* renamed from: S1 */
    public static final int f51147S1 = 61225;

    /* renamed from: T1 */
    public static final int f51148T1 = 61232;

    /* renamed from: U1 */
    public static final int f51149U1 = 61233;

    /* renamed from: V1 */
    public static int f51150V1 = 0;

    /* renamed from: W1 */
    public static final int f51151W1 = 100;

    /* renamed from: X1 */
    public static final int f51152X1 = 101;

    /* renamed from: Y1 */
    public static final String f51153Y1 = "voice";

    /* renamed from: Z1 */
    public static final String f51154Z1 = "operation";

    /* renamed from: a2 */
    public static Executor f51155a2 = C10881c.m41487g();

    /* renamed from: v1 */
    public static final int f51156v1 = 65280;

    /* renamed from: w1 */
    public static final int f51157w1 = 65281;

    /* renamed from: x1 */
    public static final int f51158x1 = 65298;

    /* renamed from: y1 */
    public static final int f51159y1 = 65313;

    /* renamed from: z1 */
    public static final int f51160z1 = 65314;

    /* renamed from: A */
    public File f51161A;

    /* renamed from: B */
    public List<AlbumItem> f51162B;

    /* renamed from: C */
    public String f51163C;

    /* renamed from: C0 */
    public PopupWindow f51164C0;

    /* renamed from: G */
    public C14773m0 f51168G;

    /* renamed from: H */
    public C14773m0 f51169H;

    /* renamed from: L */
    public C14150l f51173L;

    /* renamed from: M */
    public Group f51174M;

    /* renamed from: N */
    public ViewOnClickListenerC16014l f51175N;

    /* renamed from: O */
    public int f51176O;

    /* renamed from: P */
    public TopicHistory f51177P;

    /* renamed from: P0 */
    public PopupWindow f51178P0;

    /* renamed from: Q */
    public TopicFolder f51179Q;

    /* renamed from: R */
    public RelativeLayout f51180R;

    /* renamed from: S */
    public ImageView f51181S;

    /* renamed from: V */
    public FrameLayout f51184V;

    /* renamed from: V0 */
    public PopupWindow f51185V0;

    /* renamed from: W */
    public TopicOperationFragment f51186W;

    /* renamed from: W0 */
    public C17300b f51187W0;

    /* renamed from: Y */
    public NoteBook f51190Y;

    /* renamed from: Y0 */
    public boolean f51191Y0;

    /* renamed from: Z */
    public int f51192Z;

    /* renamed from: Z0 */
    public TextView f51193Z0;

    /* renamed from: a0 */
    public LoaderManager f51194a0;

    /* renamed from: a1 */
    public ImageView f51195a1;

    /* renamed from: b0 */
    public C22758b f51196b0;

    /* renamed from: b1 */
    public ImageView f51197b1;

    /* renamed from: c0 */
    public C18991k0 f51198c0;

    /* renamed from: c1 */
    public ImageView f51199c1;

    /* renamed from: d */
    public TopicGridView f51200d;

    /* renamed from: d1 */
    public CheckBox f51201d1;

    /* renamed from: e */
    public TextView f51202e;

    /* renamed from: e1 */
    public LinearLayout f51203e1;

    /* renamed from: f */
    public TextView f51204f;

    /* renamed from: f1 */
    public AttachmentViewLayout f51205f1;

    /* renamed from: g */
    public AtToInBlueEditText f51206g;

    /* renamed from: g1 */
    public CourseGroupClassItem f51207g1;

    /* renamed from: h */
    public AtToInBlueEditText f51208h;

    /* renamed from: h1 */
    public View f51209h1;

    /* renamed from: i */
    public View f51210i;

    /* renamed from: i1 */
    public TextView f51211i1;

    /* renamed from: j */
    public TextView f51212j;

    /* renamed from: j1 */
    public RecordVoiceFragment f51213j1;

    /* renamed from: k */
    public View f51214k;

    /* renamed from: l */
    public TextView f51216l;

    /* renamed from: m */
    public RelativeLayout f51218m;

    /* renamed from: n */
    public FrameLayout f51220n;

    /* renamed from: o */
    public ViewAttachment f51222o;

    /* renamed from: o1 */
    public String f51223o1;

    /* renamed from: p */
    public View f51224p;

    /* renamed from: q */
    public View f51226q;

    /* renamed from: r */
    public View f51228r;

    /* renamed from: r1 */
    public UUID f51229r1;

    /* renamed from: s */
    public ImageView f51230s;

    /* renamed from: t */
    public View f51232t;

    /* renamed from: u */
    public View f51234u;

    /* renamed from: u1 */
    public AlbumItem f51235u1;

    /* renamed from: v */
    public View f51236v;

    /* renamed from: w */
    public ImageView f51237w;

    /* renamed from: x */
    public Bundle f51238x;

    /* renamed from: y */
    public C14182k0 f51239y;

    /* renamed from: z */
    public C13671a0 f51240z;

    /* renamed from: D */
    public boolean f51165D = false;

    /* renamed from: E */
    public boolean f51166E = true;

    /* renamed from: F */
    public int f51167F = 32;

    /* renamed from: I */
    public Handler f51170I = new Handler();

    /* renamed from: J */
    public Topic f51171J = null;

    /* renamed from: K */
    public boolean f51172K = true;

    /* renamed from: T */
    public List<Attachment> f51182T = new ArrayList();

    /* renamed from: U */
    public ArrayList<Attachment> f51183U = new ArrayList<>();

    /* renamed from: X */
    public int f51188X = 100;

    /* renamed from: X0 */
    public boolean f51189X0 = false;

    /* renamed from: k1 */
    public boolean f51215k1 = true;

    /* renamed from: l1 */
    public String f51217l1 = null;

    /* renamed from: m1 */
    public int f51219m1 = 20;

    /* renamed from: n1 */
    public int f51221n1 = 20;

    /* renamed from: p1 */
    public C14123t.a f51225p1 = new C14763h0();

    /* renamed from: q1 */
    public C14123t.a f51227q1 = new C14765i0();

    /* renamed from: s1 */
    public Handler f51231s1 = new Handler();

    /* renamed from: t1 */
    public C21592x.a f51233t1 = new C14788y();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class AttachmentLiveLoaderCallBack implements LoaderManager.LoaderCallbacks<Result> {
        public AttachmentLiveLoaderCallBack() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) throws Resources.NotFoundException {
            CreateTopicActivity.this.f51194a0.destroyLoader(loader.getId());
            CreateTopicActivity.this.m56861B8(loader.getId(), result);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            return new DataLoader(CreateTopicActivity.this, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$a */
    public class C14748a implements C22798v.m {

        /* renamed from: a */
        public final /* synthetic */ TopicUploadParam f51242a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$a$a */
        public class a implements InterfaceC40499d<TData<TopicEditResult>> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(TData<TopicEditResult> pTopicEditResultTData) throws InterruptedException {
                CreateTopicActivity.this.m57005V8(pTopicEditResultTData);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable pThrowable) {
                CreateTopicActivity.this.f51210i.setVisibility(8);
            }
        }

        public C14748a(final TopicUploadParam val$topicUploadParam) {
            this.f51242a = val$topicUploadParam;
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: a */
        public void mo29108a(String errorMsg) {
            CreateTopicActivity.this.f51210i.setVisibility(0);
            CreateTopicActivity.this.f51204f.setClickable(true);
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "抱歉，发表失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(CreateTopicActivity.this, errorMsg).m23623s();
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: b */
        public void mo29109b(List<String> listUrl) {
            StringBuilder sb2 = new StringBuilder();
            if (listUrl != null && !listUrl.isEmpty()) {
                for (int i11 = 0; i11 < listUrl.size(); i11++) {
                    if (i11 == listUrl.size() - 1) {
                        sb2.append(listUrl.get(i11));
                    } else {
                        sb2.append(listUrl.get(i11));
                        sb2.append(";");
                    }
                }
            }
            this.f51242a.setFilesUrl(sb2.toString());
            CreateTopicActivity.this.f51239y.m54778e(CreateTopicActivity.this, this.f51242a, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$a0 */
    public class C14749a0 implements C40279a.h {
        public C14749a0() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, CreateTopicActivity.this.getResources().getString(C8207R.string.pupop_window_local_file))) {
                CreateTopicActivity.this.m56921c9();
            } else if (C26117w.m106852d(item, CreateTopicActivity.this.getResources().getString(C8207R.string.pc_file))) {
                CreateTopicActivity.this.m56976y8();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$b */
    public class C14750b implements InterfaceC40499d<TData<TopicEditResult>> {
        public C14750b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<TopicEditResult> pTopicEditResultTData) throws InterruptedException {
            CreateTopicActivity.this.m57005V8(pTopicEditResultTData);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
            CreateTopicActivity.this.f51210i.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$b0 */
    public class C14751b0 extends C2815a<ArrayList<Attachment>> {
        public C14751b0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$c */
    public class C14752c implements C22798v.l {

        /* renamed from: a */
        public final /* synthetic */ TopicUploadParam f51248a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$c$a */
        public class a implements InterfaceC40499d<TData<TopicEditResult>> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(TData<TopicEditResult> pTopicEditResultTData) throws InterruptedException {
                CreateTopicActivity.this.m57005V8(pTopicEditResultTData);
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable pThrowable) {
                CreateTopicActivity.this.f51210i.setVisibility(8);
            }
        }

        public C14752c(final TopicUploadParam val$topicUploadParam) {
            this.f51248a = val$topicUploadParam;
        }

        @Override // com.chaoxing.mobile.util.C22798v.l
        /* renamed from: a */
        public void mo57048a(String errorMsg) {
            CreateTopicActivity.this.f51210i.setVisibility(0);
            CreateTopicActivity.this.f51204f.setClickable(true);
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "抱歉，发表失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(CreateTopicActivity.this, errorMsg).m23623s();
        }

        @Override // com.chaoxing.mobile.util.C22798v.l
        /* renamed from: b */
        public void mo57049b(Map<String, String> uploadImgs) {
            StringBuilder sb2 = new StringBuilder();
            ArrayList arrayList = new ArrayList();
            for (AlbumItem albumItem : CreateTopicActivity.this.f51162B) {
                if (!albumItem.isFromServer()) {
                    String mediaPath = albumItem.getMediaPath();
                    if (C33960f.m137137m(mediaPath)) {
                        albumItem.setMediaUrl(uploadImgs.get(mediaPath));
                    }
                }
                arrayList.add(albumItem.getMediaUrl());
            }
            if (!arrayList.isEmpty()) {
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    if (i11 == arrayList.size() - 1) {
                        sb2.append(arrayList.get(i11));
                    } else {
                        sb2.append(arrayList.get(i11));
                        sb2.append(";");
                    }
                }
            }
            this.f51248a.setFilesUrl(sb2.toString());
            CreateTopicActivity.this.f51240z.m52560f(CreateTopicActivity.this, this.f51248a, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$c0 */
    public class C14753c0 extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$c0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String thumbPath;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (CreateTopicActivity.this.f51235u1 == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long tokenTime = CreateTopicActivity.this.f51235u1.getTokenTime();
                if (jCurrentTimeMillis - tokenTime >= C27107a.f102060h || tokenTime == CreateTopicActivity.this.getSharedPreferences("recent_picture", 0).getLong("last_picture_time", 0L)) {
                    CreateTopicActivity.this.f51228r.setVisibility(8);
                } else {
                    CreateTopicActivity.this.f51228r.setVisibility(0);
                    AlbumItem albumItem = CreateTopicActivity.this.f51235u1;
                    if (albumItem != null) {
                        thumbPath = albumItem.getThumbPath();
                        if (C6782k.m24737l(thumbPath) || !new File(thumbPath).exists()) {
                            thumbPath = CreateTopicActivity.this.f51235u1.getMediaPath();
                        }
                    } else {
                        thumbPath = "camera_default";
                    }
                    ComponentCallbacks2C5403c.m17357H(CreateTopicActivity.this).load("file://" + thumbPath).m17547m1(CreateTopicActivity.this.f51230s);
                    CreateTopicActivity.this.m57016h9();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14753c0() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            CreateTopicActivity createTopicActivity = CreateTopicActivity.this;
            createTopicActivity.f51235u1 = createTopicActivity.f51196b0.m91292e(CreateTopicActivity.this);
            CreateTopicActivity.this.f51170I.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$d */
    public class C14754d implements InterfaceC40499d<TData<TopicEditResult>> {
        public C14754d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<TopicEditResult> pTopicEditResultTData) throws InterruptedException {
            CreateTopicActivity.this.m57005V8(pTopicEditResultTData);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
            CreateTopicActivity.this.f51210i.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$d0 */
    public class RunnableC14755d0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14755d0() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateTopicActivity.this.m56980A9();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$e */
    public class DialogInterfaceOnClickListenerC14756e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14756e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C22775j0.m91369h(CreateTopicActivity.this, "createTopicRemind", 1);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$e0 */
    public class C14757e0 implements TopicGridView.InterfaceC15993e {
        public C14757e0() {
        }

        @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15993e
        /* renamed from: m */
        public boolean mo57052m(View view, int position) {
            if (position == CreateTopicActivity.this.f51162B.size()) {
                return false;
            }
            CreateTopicActivity.this.m56923d9(view, position);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$f */
    public class C14758f implements C22767f0.c {
        public C14758f() {
        }

        @Override // com.chaoxing.mobile.util.C22767f0.c
        /* renamed from: b */
        public void mo57054b(String permission) {
            CreateTopicActivity.this.m56969v9();
        }

        @Override // com.chaoxing.mobile.util.C22767f0.c
        /* renamed from: a */
        public void mo57053a(String permission) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$f0 */
    public class ViewOnClickListenerC14759f0 implements View.OnClickListener {
        public ViewOnClickListenerC14759f0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CreateTopicActivity.this.m57040x8();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$g */
    public class DialogInterfaceOnClickListenerC14760g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f51256a;

        public DialogInterfaceOnClickListenerC14760g(final boolean val$isBack) {
            this.f51256a = val$isBack;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException, Resources.NotFoundException {
            CreateTopicActivity.this.mo29777Y();
            if (this.f51256a) {
                CreateTopicActivity.this.m57041x9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$g0 */
    public class ViewOnClickListenerC14761g0 implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$g0$a */
        public class a implements C18991k0.f {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$g0$a$a, reason: collision with other inner class name */
            public class C42099a implements C18504e.d {
                public C42099a() {
                }

                @Override // com.chaoxing.mobile.note.p238ui.C18504e.d
                /* renamed from: a */
                public void mo57058a(Group group, boolean success) {
                    CreateTopicActivity.this.f51210i.setVisibility(8);
                    CreateTopicActivity.this.m56981B9(group);
                    CreateTopicActivity.this.f51174M = group;
                    C15932u c15932u = new C15932u();
                    CreateTopicActivity createTopicActivity = CreateTopicActivity.this;
                    c15932u.m61535c(createTopicActivity, createTopicActivity.f51174M);
                    C17329a c17329a = new C17329a();
                    CreateTopicActivity createTopicActivity2 = CreateTopicActivity.this;
                    c17329a.m67108a(createTopicActivity2, createTopicActivity2.f51174M);
                    CreateTopicActivity.this.m57014f9();
                }

                @Override // com.chaoxing.mobile.note.p238ui.C18504e.d
                /* renamed from: b */
                public void mo57059b(NoteBook noteBook, boolean success) {
                    CreateTopicActivity.this.f51210i.setVisibility(8);
                    if (success) {
                        CreateTopicActivity.this.finish();
                    }
                }
            }

            public a() {
            }

            @Override // com.chaoxing.mobile.note.widget.C18991k0.f
            /* renamed from: a */
            public void mo57055a(ForwardHistory forwardHistory) {
                CreateTopicActivity.this.f51164C0.dismiss();
                CreateTopicActivity.this.f51198c0 = null;
                CreateTopicActivity.this.f51210i.setVisibility(0);
                C18504e.m72611e(CreateTopicActivity.this, forwardHistory, new C42099a(), false);
            }

            @Override // com.chaoxing.mobile.note.widget.C18991k0.f
            /* renamed from: b */
            public void mo57056b() {
                CreateTopicActivity.this.m57033s8();
                CreateTopicActivity.this.f51164C0.dismiss();
                CreateTopicActivity.this.f51198c0 = null;
            }

            @Override // com.chaoxing.mobile.note.widget.C18991k0.f
            /* renamed from: c */
            public void mo57057c() {
                CreateTopicActivity.this.m57040x8();
                CreateTopicActivity.this.f51164C0.dismiss();
                CreateTopicActivity.this.f51198c0 = null;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$g0$b */
        public class b implements PopupWindow.OnDismissListener {
            public b() {
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                CreateTopicActivity.this.f51216l.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
            }
        }

        public ViewOnClickListenerC14761g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CreateTopicActivity.this.f51216l.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
            CreateTopicActivity.this.m56866D8();
            CreateTopicActivity.this.hideKeyboard();
            if (CreateTopicActivity.this.f51198c0 == null) {
                CreateTopicActivity.this.f51198c0 = new C18991k0();
                CreateTopicActivity createTopicActivity = CreateTopicActivity.this;
                createTopicActivity.f51164C0 = createTopicActivity.f51198c0.m74770d(CreateTopicActivity.this);
                CreateTopicActivity.this.f51198c0.m74775i(new a());
            }
            CreateTopicActivity.this.f51164C0.setOnDismissListener(new b());
            if (Build.VERSION.SDK_INT >= 24) {
                int[] iArr = new int[2];
                v11.getLocationInWindow(iArr);
                CreateTopicActivity.this.f51164C0.showAtLocation(CreateTopicActivity.this.getWindow().getDecorView(), 0, 0, iArr[1] + v11.getHeight());
            } else {
                CreateTopicActivity.this.f51164C0.showAsDropDown(CreateTopicActivity.this.f51232t);
            }
            C6778g.m24682d().m24684b(CreateTopicActivity.this.f51164C0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$h */
    public class RunnableC14762h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14762h() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateTopicActivity.this.f51186W.setCurrentItem(0);
            CreateTopicActivity.this.f51184V.setVisibility(0);
            CreateTopicActivity.this.f51195a1.setVisibility(8);
            CreateTopicActivity.this.f51197b1.setVisibility(8);
            CreateTopicActivity.this.f51199c1.setVisibility(8);
            CreateTopicActivity.this.f51180R.setVisibility(0);
            CreateTopicActivity.this.f51181S.setImageResource(C25727R.drawable.icon_note_down);
            CreateTopicActivity.this.f51188X = 101;
            CreateTopicActivity.this.f51237w.setVisibility(8);
            CreateTopicActivity.this.m56980A9();
            CreateTopicActivity.this.f51209h1.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$h0 */
    public class C14763h0 implements C14123t.a {
        public C14763h0() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            CreateTopicActivity.this.m56981B9(selectedGroup.get(0));
            CreateTopicActivity.this.f51174M = selectedGroup.get(0);
            if (CreateTopicActivity.this.f51174M != null && CreateTopicActivity.this.f51174M.getGroupAuth() != null) {
                CreateTopicActivity.this.f51186W.m60366o9(CreateTopicActivity.this.f51174M.getGroupAuth().getAddMem() == 1);
            }
            C17329a c17329a = new C17329a();
            CreateTopicActivity createTopicActivity = CreateTopicActivity.this;
            c17329a.m67108a(createTopicActivity, createTopicActivity.f51174M);
            C15932u c15932u = new C15932u();
            CreateTopicActivity createTopicActivity2 = CreateTopicActivity.this;
            c15932u.m61535c(createTopicActivity2, createTopicActivity2.f51174M);
            CreateTopicActivity.this.m57014f9();
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup == null || selectedGroup.size() <= 0) {
                return;
            }
            CreateTopicActivity.this.m56981B9(selectedGroup.get(0));
            CreateTopicActivity.this.f51174M = selectedGroup.get(0);
            if (CreateTopicActivity.this.f51174M != null && CreateTopicActivity.this.f51174M.getGroupAuth() != null) {
                CreateTopicActivity.this.f51186W.m60366o9(CreateTopicActivity.this.f51174M.getGroupAuth().getAddMem() == 1);
            }
            C17329a c17329a = new C17329a();
            CreateTopicActivity createTopicActivity = CreateTopicActivity.this;
            c17329a.m67108a(createTopicActivity, createTopicActivity.f51174M);
            C15932u c15932u = new C15932u();
            CreateTopicActivity createTopicActivity2 = CreateTopicActivity.this;
            c15932u.m61535c(createTopicActivity2, createTopicActivity2.f51174M);
            CreateTopicActivity.this.m57014f9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$i */
    public class RunnableC14764i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14764i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CreateTopicActivity.this.f51175N != null) {
                CreateTopicActivity.this.f51175N.m62003b();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$i0 */
    public class C14765i0 implements C14123t.a {
        public C14765i0() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) throws Resources.NotFoundException {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedGroup);
            selectedGroup.clear();
            CreateTopicActivity.this.m57025o7(CreateTopicActivity.this.m56932g8(arrayList));
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) throws Resources.NotFoundException {
            C7677a c7677aM29013g;
            C7678b c7678bM29038g = C7678b.m29038g();
            if (c7678bM29038g != null && c7678bM29038g.m29048m() > 0) {
                for (int i11 = 0; i11 < c7678bM29038g.m29048m(); i11++) {
                    Parcelable parcelable = (Parcelable) c7678bM29038g.m29042f(i11);
                    if (parcelable instanceof Group) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((Group) parcelable);
                        selectedGroup.clear();
                        CreateTopicActivity.this.m57025o7(CreateTopicActivity.this.m56932g8(arrayList));
                    }
                    if ((parcelable instanceof TopicFolder) && (c7677aM29013g = C7677a.m29013g()) != null && c7677aM29013g.m29023m() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i12 = 0; i12 < c7677aM29013g.m29023m(); i12++) {
                            arrayList2.add((Group) c7677aM29013g.m29017f(i12));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add((TopicFolder) parcelable);
                        selectedFolder.clear();
                        CreateTopicActivity.this.m57025o7(CreateTopicActivity.this.m57031r8(arrayList3, arrayList2));
                    }
                    if (parcelable instanceof Topic) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add((Topic) parcelable);
                        selectedTopic.clear();
                        CreateTopicActivity.this.m57025o7(CreateTopicActivity.this.m57029p8(arrayList4));
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$j */
    public class C14766j implements ViewOnClickListenerC16014l.a {
        public C14766j() {
        }

        @Override // com.chaoxing.mobile.group.widget.ViewOnClickListenerC16014l.a
        /* renamed from: b */
        public void mo57061b() {
            CreateTopicActivity.this.m57035t8();
            CreateTopicActivity.this.m57002U7();
        }

        @Override // com.chaoxing.mobile.group.widget.ViewOnClickListenerC16014l.a
        /* renamed from: c */
        public void mo57062c() {
            CreateTopicActivity.this.m56986E9();
            CreateTopicActivity.this.m57002U7();
        }

        @Override // com.chaoxing.mobile.group.widget.ViewOnClickListenerC16014l.a
        /* renamed from: a */
        public void mo57060a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$j0 */
    public class ViewOnClickListenerC14767j0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f51265a;

        /* renamed from: b */
        public final /* synthetic */ int f51266b;

        public ViewOnClickListenerC14767j0(final PopupWindow val$pw, final int val$position) {
            this.f51265a = val$pw;
            this.f51266b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f51265a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f51265a.dismiss();
            }
            CreateTopicActivity.this.f51162B.remove(this.f51266b);
            CreateTopicActivity.m56870F5();
            CreateTopicActivity.this.f51200d.m61871d();
            CreateTopicActivity.this.m57039x7();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$k */
    public class ViewOnTouchListenerC14768k implements View.OnTouchListener {
        public ViewOnTouchListenerC14768k() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            CreateTopicActivity.this.m56999S8();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$k0 */
    public class C14769k0 extends C2815a<ArrayList<Attachment>> {
        public C14769k0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$l */
    public class DialogInterfaceOnClickListenerC14770l implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f51270a;

        public DialogInterfaceOnClickListenerC14770l(final CustomerDialog val$cd) {
            this.f51270a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f51270a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$l0 */
    public class ViewOnClickListenerC14771l0 implements View.OnClickListener {

        /* renamed from: a */
        public String f51272a;

        /* renamed from: b */
        public String f51273b;

        public ViewOnClickListenerC14771l0(String topicid, String uuid) {
            this.f51272a = topicid;
            this.f51273b = uuid;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.viewReload) {
                CreateTopicActivity.this.m57013f8(this.f51272a, this.f51273b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$m */
    public class DialogInterfaceOnClickListenerC14772m implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f51275a;

        public DialogInterfaceOnClickListenerC14772m(final CustomerDialog val$cd) {
            this.f51275a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException {
            this.f51275a.dismiss();
            CreateTopicActivity.this.m56964u7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$m0 */
    public class C14773m0 implements TextWatcher {

        /* renamed from: a */
        public int f51277a;

        /* renamed from: b */
        public int f51278b = 0;

        public C14773m0(int editTextType) {
            this.f51277a = editTextType;
        }

        /* renamed from: a */
        public final int m57063a(CharSequence c11) {
            double d11 = 0.0d;
            for (int i11 = 0; i11 < c11.length(); i11++) {
                char cCharAt = c11.charAt(i11);
                d11 += (cCharAt <= 0 || cCharAt >= 127) ? 1.0d : 0.5d;
            }
            return (int) Math.round(d11);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            int length = s11.toString().trim().length();
            int i11 = this.f51278b;
            if ((i11 == 0 && length > 0) || (i11 > 0 && length == 0)) {
                CreateTopicActivity.this.m57039x7();
            }
            int i12 = this.f51277a;
            if (i12 == 1) {
                if (length > 20000) {
                    CreateTopicActivity.this.f51208h.setText(s11.subSequence(0, 20000));
                    C6518a.m23606k(CreateTopicActivity.this, "话题内容不能超过2万字哦").m23623s();
                }
            } else if (i12 == 0 && length > 200) {
                C6518a.m23606k(CreateTopicActivity.this, "话题标题不能超过200字哦").m23623s();
                return;
            }
            CreateTopicActivity.this.m57015g9();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
            this.f51278b = s11.toString().trim().length();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$n */
    public class C14774n implements Observer<List<AlbumItem>> {
        public C14774n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AlbumItem> albumItems) {
            if (albumItems != null && !albumItems.isEmpty()) {
                CreateTopicActivity.this.f51162B.addAll(albumItems);
                int unused = CreateTopicActivity.f51150V1 = CreateTopicActivity.this.f51162B.size();
                CreateTopicActivity.this.m57015g9();
            }
            if (CreateTopicActivity.this.f51200d != null) {
                CreateTopicActivity.this.f51200d.m61871d();
            }
            CreateTopicActivity.this.m57039x7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$n0 */
    public class C14775n0 implements TopicGridView.InterfaceC15991c {

        /* renamed from: a */
        public LayoutInflater f51281a;

        /* renamed from: b */
        public Context f51282b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$n0$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f51284a;

            public a(final int val$position) {
                this.f51284a = val$position;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                C14775n0.this.m57066c(this.f51284a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$n0$b */
        public class b {

            /* renamed from: a */
            public ImageView f51286a;

            /* renamed from: b */
            public View f51287b;

            public b() {
            }
        }

        public C14775n0(Context context) {
            this.f51282b = context;
            this.f51281a = LayoutInflater.from(context);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
        @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15991c
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public View mo50708a(View contentView, final int position) {
            View viewInflate;
            b bVar;
            String string;
            String mediaPath;
            if (contentView == null) {
                bVar = new b();
                viewInflate = this.f51281a.inflate(C8207R.layout.item_topic_select_img_grid, (ViewGroup) null);
                bVar.f51286a = (ImageView) viewInflate.findViewById(C8207R.id.item_grid_image);
                bVar.f51287b = viewInflate.findViewById(C8207R.id.ivDelete);
                viewInflate.setTag(bVar);
            } else {
                viewInflate = contentView;
                bVar = (b) contentView.getTag();
            }
            bVar.f51287b.setOnClickListener(new a(position));
            AlbumItem albumItem = (AlbumItem) CreateTopicActivity.this.f51162B.get(position);
            if (albumItem.isFromServer()) {
                string = C3030c.m4697f(albumItem.getMediaPath());
                if (!C26115u.m106829l(string)) {
                    if (new File(string).exists()) {
                        mediaPath = "file://" + string;
                    } else {
                        mediaPath = albumItem.getMediaPath();
                    }
                    string = mediaPath;
                }
            } else {
                String thumbPath = albumItem.getThumbPath();
                if (C26115u.m106829l(thumbPath) || !new File(thumbPath).exists()) {
                    thumbPath = albumItem.getMediaPath();
                }
                if (!C26117w.m106867s(thumbPath)) {
                    File file = new File(thumbPath);
                    if (file.exists()) {
                        string = file.getPath();
                    } else {
                        Uri uri = Uri.parse(thumbPath);
                        string = uri != null ? uri.toString() : "";
                    }
                }
            }
            C26119y.m106940p(this.f51282b, string, bVar.f51286a);
            bVar.f51286a.setBackgroundResource(C8207R.drawable.ic_topic_image_border);
            return viewInflate;
        }

        /* renamed from: c */
        public final void m57066c(int position) {
            CreateTopicActivity.this.f51162B.remove(position);
            CreateTopicActivity.m56870F5();
            CreateTopicActivity.this.f51200d.m61871d();
        }

        @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15991c
        public int getCount() {
            return CreateTopicActivity.this.f51162B.size();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$o */
    public class C14776o implements Observer<List<AlbumItem>> {

        /* renamed from: a */
        public final /* synthetic */ List f51289a;

        public C14776o(final List val$imageUris) {
            this.f51289a = val$imageUris;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<AlbumItem> albumItems) {
            Iterator<AlbumItem> it = albumItems.iterator();
            while (it.hasNext()) {
                CreateTopicActivity.this.f51162B.add(it.next());
            }
            CreateTopicActivity.m56874G5(this.f51289a.size());
            CreateTopicActivity.this.m57015g9();
            if (CreateTopicActivity.this.f51200d != null) {
                CreateTopicActivity.this.f51200d.m61871d();
                CreateTopicActivity.this.m57039x7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$o0 */
    public class C14777o0 extends C41637d {
        public C14777o0() {
        }

        @Override // p1122yh.C41637d, com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: F1 */
        public void mo29754F1(int operation) {
            if (CreateTopicActivity.this.f51186W == null || !CreateTopicActivity.this.f51186W.isAdded()) {
                return;
            }
            if (CreateTopicActivity.this.f51228r.getVisibility() == 0) {
                CreateTopicActivity.this.f51228r.setVisibility(8);
            }
            if (operation == C8207R.string.attach_video) {
                C22784o.m91417q(CreateTopicActivity.this);
                return;
            }
            if (operation == C8207R.string.attach_take_pic) {
                if (CreateTopicActivity.f51150V1 >= CreateTopicActivity.this.f51221n1) {
                    C6518a.m23606k(CreateTopicActivity.this, String.format(CreateTopicActivity.this.getString(C8207R.string.choose_pic_max_count), Integer.valueOf(CreateTopicActivity.this.f51221n1))).m23623s();
                    return;
                } else {
                    CreateTopicActivity.this.m56986E9();
                    return;
                }
            }
            if (operation == C8207R.string.attach_picture) {
                CreateTopicActivity.this.m57035t8();
                return;
            }
            if (operation == C8207R.string.attach_note) {
                CreateTopicActivity.this.m56886L7();
                return;
            }
            if (operation == C8207R.string.attach_vote) {
                return;
            }
            if (operation == C8207R.string.attach_my) {
                CreateTopicActivity.this.m56895P7();
                return;
            }
            if (operation == C8207R.string.attach_qa) {
                CreateTopicActivity.this.m56890N7();
                return;
            }
            if (operation == C8207R.string.attach_topic) {
                return;
            }
            if (operation == C8207R.string.attach_live) {
                CreateTopicActivity.this.m56865D7();
                return;
            }
            if (operation == C8207R.string.attach_sign_in) {
                CreateTopicActivity.this.m56901R7();
                return;
            }
            if (operation == C8207R.string.attach_preemptive_answer || operation == C8207R.string.attach_sel_person) {
                return;
            }
            if (operation == C8207R.string.attach_red_packet) {
                CreateTopicActivity.this.m56892O7();
                return;
            }
            if (operation == C8207R.string.attach_grouplist) {
                CreateTopicActivity.this.m56990I7();
                return;
            }
            if (operation == C8207R.string.attach_wechat) {
                CreateTopicActivity.this.m56992K7();
                return;
            }
            if (operation == C8207R.string.attach_yun_pan) {
                CreateTopicActivity.this.m56979z8();
                return;
            }
            if (operation == C8207R.string.attach_remind) {
                return;
            }
            if (operation == C8207R.string.attach_voice) {
                CreateTopicActivity.this.m56998S7();
                return;
            }
            if (operation == C8207R.string.attach_examination) {
                CreateTopicActivity.this.m56988G7();
                return;
            }
            if (operation == C8207R.string.attach_local_file) {
                CreateTopicActivity.this.m56872F7();
            } else if (operation == C8207R.string.attach_linker) {
                CreateTopicActivity.this.m56965u9();
            } else if (operation == C8207R.string.attach_location) {
                CreateTopicActivity.this.m56939i9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$p */
    public class C14778p implements Observer<UriFile> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f51292a;

        public C14778p(final MutableLiveData val$liveData) {
            this.f51292a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UriFile uriFile) {
            this.f51292a.postValue(uriFile);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$p0 */
    public class C14779p0 implements LoaderManager.LoaderCallbacks<TData<TopicBody>> {

        /* renamed from: a */
        public String f51294a;

        /* renamed from: b */
        public String f51295b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$p0$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                C14779p0 c14779p0 = C14779p0.this;
                CreateTopicActivity.this.m57013f8(c14779p0.f51295b, C14779p0.this.f51294a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C14779p0(String topicId, String uuid) {
            this.f51295b = topicId;
            this.f51294a = uuid;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<TopicBody>> tDataLoader, TData<TopicBody> data) throws Resources.NotFoundException {
            CreateTopicActivity.this.f51194a0.destroyLoader(65280);
            CreateTopicActivity.this.f51224p.setVisibility(8);
            if (data.getResult() == 1) {
                TopicBody data2 = data.getData();
                Topic topic = new Topic();
                CreateTopicActivity.this.m57043y9(data2, topic);
                CreateTopicActivity.this.f51171J = topic;
                CreateTopicActivity.this.initData();
                CreateTopicActivity.this.m56994L8();
                CreateTopicActivity.this.m57039x7();
                return;
            }
            CreateTopicActivity.this.f51224p.setVisibility(8);
            CreateTopicActivity.this.f51226q.setVisibility(0);
            CreateTopicActivity.this.f51226q.setOnClickListener(new a());
            String errorMsg = data.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "话题正文加载失败了";
            }
            C6518a.m23606k(CreateTopicActivity.this, errorMsg).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<TopicBody>> onCreateLoader(int i11, Bundle args) {
            if (i11 == 65280) {
                return new DepDataLoader(CreateTopicActivity.this, args, TopicBody.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<TopicBody>> tDataLoader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$q */
    public class RunnableC14780q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Uri val$uri;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$q$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$q$a$a, reason: collision with other inner class name */
            public class C42100a implements Observer<UriFile> {

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @NBSInstrumented
                /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$q$a$a$a, reason: collision with other inner class name */
                public class RunnableC42101a implements Runnable {
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                    final /* synthetic */ UploadAttachment val$uploadAttachment;

                    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                    @NBSInstrumented
                    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$q$a$a$a$a, reason: collision with other inner class name */
                    public class RunnableC42102a implements Runnable {
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        public RunnableC42102a() {
                        }

                        @Override // java.lang.Runnable
                        public void run() throws Resources.NotFoundException {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            CreateTopicActivity.this.m56980A9();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }

                    public RunnableC42101a(final UploadAttachment val$uploadAttachment) {
                        this.val$uploadAttachment = val$uploadAttachment;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws Resources.NotFoundException {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        CreateTopicActivity.this.m57028p7(this.val$uploadAttachment.getAttachment());
                        CreateTopicActivity.this.f51170I.postDelayed(new RunnableC42102a(), 200L);
                        C8780s3.m34062s(CreateTopicActivity.this).m34069l(this.val$uploadAttachment);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }

                public C42100a() {
                }

                @Override // androidx.lifecycle.Observer
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onChanged(@Nullable UriFile uriFile) throws Throwable {
                    CreateTopicActivity createTopicActivity = CreateTopicActivity.this;
                    UploadAttachment uploadAttachmentM159848c = C39277c.m159848c(createTopicActivity, uriFile, createTopicActivity.f51174M.getId(), C10883e.f36853f);
                    if (uploadAttachmentM159848c == null) {
                        return;
                    }
                    CreateTopicActivity.this.f51170I.post(new RunnableC42101a(uploadAttachmentM159848c));
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RunnableC14780q runnableC14780q = RunnableC14780q.this;
                CreateTopicActivity.this.m57006X7(runnableC14780q.val$uri).observe(CreateTopicActivity.this, new C42100a());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC14780q(final Uri val$uri) {
            this.val$uri = val$uri;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateTopicActivity.this.f51170I.post(new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$r */
    public class C14781r implements C17300b.b<Attachment> {
        public C14781r() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$s */
    public class C14782s implements C17300b.b<Attachment> {
        public C14782s() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$t */
    public class C14783t implements AttachmentViewLayout.InterfaceC8394i {
        public C14783t() {
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8394i
        /* renamed from: a */
        public void mo31955a(Attachment attachment) {
            Iterator it = CreateTopicActivity.this.f51183U.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((Attachment) it.next()).compareTo(attachment)) {
                    it.remove();
                    break;
                }
            }
            CreateTopicActivity.this.m57039x7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$u */
    public class C14784u implements Observer<List<Object>> {
        public C14784u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) throws Resources.NotFoundException {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        arrayList.add(C13449m.m51851l((CloudDiskFile1) obj));
                    } else if (obj instanceof Resource) {
                        arrayList.add(C13449m.m51860u((Resource) obj, AccountManager.m97946E().m97969F()));
                    }
                }
                CreateTopicActivity.this.m57025o7(arrayList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$v */
    public class C14785v implements TopicGridView.InterfaceC15992d {
        public C14785v() {
        }

        @Override // com.chaoxing.mobile.group.widget.TopicGridView.InterfaceC15992d
        /* renamed from: a */
        public void mo49206a(View v11, int position) {
            if (position == CreateTopicActivity.this.f51162B.size()) {
                CreateTopicActivity.this.m56869E8();
                CreateTopicActivity.this.m57032r9();
                return;
            }
            Intent intent = new Intent();
            intent.setClass(CreateTopicActivity.this, AlbumGalleryActivity.class);
            CreateTopicActivity.this.m57018j9();
            intent.putExtra(C41240a.f149751n, (Serializable) CreateTopicActivity.this.f51162B);
            intent.putExtra("position", position);
            CreateTopicActivity.this.startActivityForResult(intent, 65315);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$w */
    public class RunnableC14786w implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14786w() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateTopicActivity.this.f51180R.setVisibility(0);
            CreateTopicActivity.this.m56866D8();
            if (CreateTopicActivity.this.f51228r.getVisibility() == 0) {
                CreateTopicActivity.this.f51228r.setVisibility(8);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$x */
    public class RunnableC14787x implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14787x() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CreateTopicActivity.this.f51188X == 101) {
                CreateTopicActivity.this.f51234u.setVisibility(8);
                CreateTopicActivity.this.f51236v.setVisibility(0);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                CreateTopicActivity.this.f51180R.setVisibility(8);
                CreateTopicActivity.this.f51234u.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$y */
    public class C14788y implements C21592x.a {
        public C14788y() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) throws Resources.NotFoundException {
            if (selectedResource == null || selectedResource.isEmpty()) {
                return;
            }
            CreateTopicActivity.this.m57025o7(CreateTopicActivity.this.m57026o8(selectedResource));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivity$z */
    public class C14789z implements C16753a.c {
        public C14789z() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            CreateTopicActivity.this.m56881J7();
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: B */
    public void mo29747B() {
        this.f51191Y0 = true;
        this.f51189X0 = false;
    }

    /* renamed from: E7 */
    public final void m56985E7() {
        this.f51215k1 = false;
        C22767f0.m91334d(this, "android.permission.SYSTEM_ALERT_WINDOW", getString(C8207R.string.permission_system_alert_window_rationale_record), 61225, new C14758f());
    }

    /* renamed from: E9 */
    public final void m56986E9() {
        File directory = C39258a.m159705g(this, "image", new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(this.f51221n1 - f51150V1);
        c13697b.m52642q(true);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52641p(257);
            c13697b.m52640o(getString(C8207R.string.on_voice_call));
        } else if (this.f51191Y0) {
            c13697b.m52641p(257);
            c13697b.m52640o(getString(C8207R.string.topiclist_send_wirte));
        }
        JCameraActivity.m58700j6(this, c13697b.m52626a(), 65313);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Q1 */
    public void mo29772Q1(boolean remove) {
        if (!remove) {
            if (this.f51188X == 100) {
                this.f51211i1.setVisibility(0);
                return;
            } else {
                this.f51211i1.setVisibility(8);
                return;
            }
        }
        this.f51211i1.setVisibility(8);
        this.f51191Y0 = false;
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("voice");
        if (fragmentFindFragmentByTag != null) {
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
    }

    /* renamed from: Y8 */
    public final void m57007Y8(List<Uri> imageUris) {
        m57004V7(imageUris, false).observe(this, new C14776o(imageUris));
    }

    /* renamed from: s8 */
    public final void m57033s8() {
        C18504e.m72613g(this, null);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: v */
    public void mo29800v() {
        this.f51191Y0 = false;
        this.f51193Z0.setVisibility(8);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: w2 */
    public void mo29803w2() {
        this.f51189X0 = true;
    }

    /* renamed from: A8 */
    private void m56859A8(Result result) throws Resources.NotFoundException {
        if (result != null) {
            String rawData = result.getRawData();
            if (C26117w.m106865q(rawData)) {
                C6518a.m23606k(this, result.getMessage()).m23623s();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                m57025o7((ArrayList) C41243d.m166798a().m107936s(jSONObject.optJSONArray("message").toString(), new C14751b0().m2969g()));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D7 */
    public void m56865D7() {
        C16753a.m64942c(this, new C14789z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D8 */
    public void m56866D8() throws Resources.NotFoundException {
        this.f51186W.setCurrentItem(0);
        this.f51184V.setVisibility(8);
        this.f51180R.setVisibility(8);
        this.f51195a1.setVisibility(0);
        this.f51197b1.setVisibility(0);
        this.f51199c1.setVisibility(8);
        this.f51181S.setImageResource(C8207R.drawable.note_panel_open);
        this.f51188X = 100;
        this.f51209h1.setVisibility(8);
        if (!this.f51191Y0 || this.f51189X0) {
            return;
        }
        EventBus.getDefault().post(new C33065c(false));
        this.f51211i1.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E8 */
    public void m56869E8() {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
    }

    /* renamed from: F5 */
    public static /* synthetic */ int m56870F5() {
        int i11 = f51150V1;
        f51150V1 = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F7 */
    public void m56872F7() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this, m56935h8());
        c40279a.m163576z(this.f51216l);
        c40279a.m163574x(new C14749a0());
    }

    @RequiresApi(api = 19)
    @TargetApi(19)
    /* renamed from: F9 */
    private void m56873F9(Uri uri) {
        f51155a2.execute(new RunnableC14780q(uri));
    }

    /* renamed from: G5 */
    public static /* synthetic */ int m56874G5(int i11) {
        int i12 = f51150V1 + i11;
        f51150V1 = i12;
        return i12;
    }

    /* renamed from: I8 */
    private void m56879I8() {
        TopicOperationFragment topicOperationFragment = new TopicOperationFragment();
        this.f51186W = topicOperationFragment;
        topicOperationFragment.m60367p9(new C14777o0());
        if (this.f51174M != null) {
            this.f51186W.m60370s9(!m56997R8(r0));
            this.f51186W.m60365n9(m56997R8(this.f51174M));
            if (this.f51174M.getGroupAuth() != null) {
                this.f51186W.m60366o9(this.f51174M.getGroupAuth().getAddMem() == 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L7 */
    public void m56886L7() {
        C18599q.m73207K(this, 65318, 65317, this.f51187W0.m66994h());
    }

    /* renamed from: M7 */
    private void m56888M7() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87346z0(this, 2));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m57021l8());
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65316);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N7 */
    public void m56890N7() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86611B0(this, 6));
        webViewerParams.setPostFields(m57021l8());
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O7 */
    public void m56892O7() {
        Intent intent = new Intent(this, (Class<?>) CreateRedPacketFragment.class);
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("3");
        intent.putExtra("attachs", redPaperParam);
        intent.putExtra(C10883e.f36843a, C10883e.f36853f);
        intent.putExtra("memberCount", this.f51174M.getMem_count());
        C37442g.m153805c(this, intent, 61216);
    }

    /* renamed from: Q7 */
    private void m56897Q7() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86656E0(this, 2));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m57021l8());
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65316);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a3, code lost:
    
        r3 = false;
     */
    /* renamed from: Q8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m56898Q8() {
        boolean z11;
        if (this.f51191Y0) {
            return true;
        }
        if (this.f51172K) {
            return (C26117w.m106867s(this.f51206g.getText().toString()) && C26117w.m106867s(this.f51208h.getText().toString()) && this.f51162B.isEmpty() && this.f51183U.isEmpty()) ? false : true;
        }
        Topic topic = this.f51171J;
        if (topic == null || topic.getTopicBody() == null) {
            return false;
        }
        TopicBody topicBody = this.f51171J.getTopicBody();
        String title = topicBody.getTitle();
        if (title == null) {
            title = "";
        }
        String text_content = topicBody.getText_content();
        String str = text_content != null ? text_content : "";
        if (!this.f51206g.getText().toString().equals(title) || !this.f51208h.getText().toString().equals(str)) {
            return true;
        }
        int i11 = 0;
        while (true) {
            List<AlbumItem> list = this.f51162B;
            if (list == null || i11 >= list.size()) {
                break;
            }
            if (!this.f51162B.get(i11).isFromServer()) {
                z11 = true;
                break;
            }
            i11++;
        }
        if (!z11 && topicBody.getImg_data() != null) {
            z11 = this.f51162B.size() != topicBody.getImg_data().size();
        }
        List<Attachment> attachment = this.f51171J.getTopicBody().getAttachment();
        if (attachment == null || (attachment.containsAll(this.f51183U) && this.f51183U.containsAll(attachment))) {
            return z11;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R7 */
    public void m56901R7() {
        WebViewerParams webViewerParams = new WebViewerParams();
        Group group = this.f51174M;
        webViewerParams.setUrl((group == null || C26117w.m106865q(group.getBbsid())) ? "" : C21883s.m86686G0(this, 6, this.f51174M.getBbsid(), this.f51174M.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m57021l8());
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c9 */
    public void m56921c9() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(this, (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, f51145Q1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d9 */
    public void m56923d9(View parentView, final int position) {
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.pw_toolbar_1, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText("删除");
        button.setOnClickListener(new ViewOnClickListenerC14767j0(popupWindow, position));
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        popupWindow.showAsDropDown(parentView, parentView.getWidth() > measuredWidth ? (parentView.getWidth() - measuredWidth) / 2 : 0, (-viewInflate.getMeasuredHeight()) - parentView.getHeight());
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: e8 */
    private List<Attachment> m56926e8(ArrayList<ConversationInfo> selectedItems) {
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationInfo> it = selectedItems.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51850k(it.next()));
        }
        return arrayList;
    }

    /* renamed from: f5 */
    public static /* synthetic */ List m56927f5(boolean z11, List list) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g8 */
    public List<Attachment> m56932g8(ArrayList<Group> selectedGroups) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = selectedGroups.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51852m(it.next()));
        }
        return arrayList;
    }

    /* renamed from: h8 */
    private List<String> m56935h8() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i9 */
    public void m56939i9() {
        startActivityForResult(new Intent(this, (Class<?>) MyLocationMapActivity.class), f51148T1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() throws Resources.NotFoundException {
        this.f51162B = new ArrayList();
        this.f51200d.setAdpter(new C14775n0(this));
        if (!this.f51172K) {
            this.f51216l.setText(getString(C8207R.string.topiclist_editTopic));
            m56989H8();
        } else {
            C35164d.m139658h(4);
            this.f51216l.setText(getString(C8207R.string.topiclist_createTopic));
            m56987F8();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ef  */
    /* renamed from: m9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private TopicUploadParam m56948m9() throws InterruptedException {
        String id2;
        String bbsid;
        AttVoice att_voice;
        AttVideo att_video;
        boolean z11;
        boolean z12;
        Group group = this.f51174M;
        if (group != null) {
            id2 = group.getId();
            bbsid = this.f51174M.getBbsid();
            if (C26115u.m106829l(id2) && C26117w.m106865q(bbsid)) {
                C6518a.m23606k(this, "未选择小组").m23623s();
                return null;
            }
        } else {
            id2 = "";
            bbsid = id2;
        }
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            finish();
            return null;
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String string = this.f51206g.getText().toString();
        String string2 = this.f51208h.getText().toString();
        if (!this.f51172K) {
            int i11 = 0;
            while (true) {
                if (i11 >= this.f51162B.size()) {
                    z11 = false;
                    break;
                }
                if (!this.f51162B.get(i11).isFromServer()) {
                    z11 = true;
                    break;
                }
                i11++;
            }
            if (!z11) {
                z11 = this.f51162B.size() != this.f51171J.getTopicBody().getImg_data().size();
            }
            List<Attachment> attachment = this.f51171J.getTopicBody().getAttachment();
            if (attachment != null) {
                z12 = (attachment.containsAll(this.f51183U) && this.f51183U.containsAll(attachment)) ? false : true;
                if (!z12) {
                    z12 = this.f51183U.size() != this.f51171J.getTopicBody().getAttachment().size();
                }
            } else {
                ArrayList<Attachment> arrayList = this.f51183U;
                if (arrayList == null || arrayList.size() <= 0) {
                }
            }
            String title = this.f51171J.getTitle();
            String text_content = this.f51171J.getTopicBody().getText_content();
            if (title == null) {
                title = "";
            }
            if (text_content == null) {
                text_content = "";
            }
            if (title.equals(string) && text_content.equals(string2) && !z11 && !z12) {
                onBackPressed();
                return null;
            }
        }
        TopicUploadParam topicUploadParam = new TopicUploadParam();
        topicUploadParam.setCircleId(id2);
        topicUploadParam.setGroupBBSId(bbsid);
        topicUploadParam.setPuid(puid);
        topicUploadParam.setUid(uid);
        if (this.f51172K) {
            if (this.f51229r1 == null) {
                this.f51229r1 = UUID.randomUUID();
            }
            topicUploadParam.setUuid(this.f51229r1.toString());
        } else {
            topicUploadParam.setTopicId(this.f51171J.getId() + "");
            topicUploadParam.setMaxW(this.f51238x.getInt("maxW"));
            if (this.f51176O == C10883e.f36886v0) {
                topicUploadParam.setUuid(this.f51217l1 + "");
            } else if (this.f51171J != null) {
                topicUploadParam.setUuid(this.f51171J.getUuid() + "");
            }
        }
        CourseGroupClassItem courseGroupClassItem = this.f51207g1;
        if (courseGroupClassItem != null) {
            topicUploadParam.setTags(C14531c.m56036i(courseGroupClassItem, 0));
        }
        topicUploadParam.setTitle(string);
        topicUploadParam.setContent(string2);
        int size = this.f51162B.size();
        ArrayList arrayList2 = new ArrayList();
        String str = "";
        for (int i12 = 0; i12 < size; i12++) {
            AlbumItem albumItem = this.f51162B.get(i12);
            if (albumItem.isFromServer()) {
                str = str + albumItem.getMediaUrl() + ";";
            } else {
                arrayList2.add(this.f51162B.get(i12));
            }
        }
        topicUploadParam.setFiles(arrayList2);
        if (!this.f51172K && (str.length() != 0 || arrayList2.size() != 0)) {
            topicUploadParam.setFilesUrl(str);
        }
        TopicFolder topicFolder = this.f51179Q;
        if (topicFolder != null) {
            if (!TextUtils.isEmpty(topicFolder.getFolder_uuid())) {
                topicUploadParam.setFolder_uuid(this.f51179Q.getFolder_uuid());
            }
            topicUploadParam.setFolderId(this.f51179Q.getId() + "");
        }
        ArrayList<Attachment> arrayList3 = this.f51183U;
        if (arrayList3 != null) {
            Iterator<Attachment> it = arrayList3.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next == null) {
                    it.remove();
                } else {
                    if (next.getAttachmentType() == 29 && (att_video = next.getAtt_video()) != null && (!C26117w.m106867s(att_video.getObjectId()) || !C26117w.m106867s(att_video.getObjectId2()))) {
                        att_video.setFile_path(null);
                    }
                    if (next.getAttachmentType() == 26 && (att_voice = next.getAtt_voice()) != null && (!C26117w.m106867s(att_voice.getObjectId()) || !C26117w.m106867s(att_voice.getObjectId2()))) {
                        att_voice.setLocal_Path(null);
                    }
                }
            }
            if (!this.f51183U.isEmpty()) {
                topicUploadParam.setAttachment(C41243d.m166798a().m107913D(this.f51183U));
            }
        }
        if (this.f51201d1.isChecked()) {
            topicUploadParam.setRemind(1);
            return topicUploadParam;
        }
        topicUploadParam.setRemind(0);
        return topicUploadParam;
    }

    /* renamed from: r7 */
    private void m56957r7(Attachment attachmentVoice) throws Resources.NotFoundException {
        this.f51187W0.m66988b(attachmentVoice, new C14782s());
        if (attachmentVoice == null) {
            return;
        }
        m57025o7(this.f51187W0.m66991e());
        this.f51187W0.m66990d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u7 */
    public void m56964u7() throws InterruptedException {
        if (this.f51165D) {
            C14182k0 c14182k0 = this.f51239y;
            if (c14182k0 != null && !c14182k0.f48956b.isCanceled()) {
                this.f51239y.f48956b.cancel();
            }
            this.f51210i.setVisibility(8);
            m57022l9(false);
        } else {
            m56869E8();
            finish();
        }
        m57000T7();
        m57038w9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m56965u9() {
        startActivityForResult(new Intent(this, (Class<?>) NoteLinkerActivity.class), 61224);
    }

    /* renamed from: v7 */
    private void m56968v7() {
        if (!this.f51201d1.isChecked() && C22775j0.m91364c(this, "createTopicRemind", 0) == 0) {
            m57024n9();
        }
        this.f51201d1.setChecked(!r0.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v9 */
    public void m56969v9() {
        if (this.f51191Y0) {
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("operation");
            if (fragmentFindFragmentByTag != null) {
                getSupportFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag).commitAllowingStateLoss();
            }
            getSupportFragmentManager().beginTransaction().show(this.f51213j1).commitAllowingStateLoss();
            m56955q9();
            if (!this.f51191Y0 || this.f51189X0) {
                return;
            }
            EventBus.getDefault().post(new C33065c(true));
            this.f51211i1.setVisibility(8);
            return;
        }
        if (VoiceCallManager.m32820i0()) {
            C6518a.m23606k(this, "正在语音通话，请稍后再试").m23623s();
            return;
        }
        if (getSupportFragmentManager().findFragmentByTag("voice") != null && this.f51213j1 != null) {
            getSupportFragmentManager().beginTransaction().show(this.f51213j1).commitAllowingStateLoss();
            m56955q9();
            if (!this.f51191Y0 || this.f51189X0) {
                return;
            }
            EventBus.getDefault().post(new C33065c(true));
            this.f51211i1.setVisibility(8);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("imedite", true);
        bundle.putString("record_uuid", this.f51223o1);
        RecordVoiceFragment recordVoiceFragment = new RecordVoiceFragment();
        this.f51213j1 = recordVoiceFragment;
        recordVoiceFragment.setArguments(bundle);
        this.f51213j1.m97604q9(true);
        this.f51213j1.m97603p9(this);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_footer_panel, this.f51213j1, "voice").commitAllowingStateLoss();
        getSupportFragmentManager().beginTransaction().hide(this.f51213j1).commitAllowingStateLoss();
        this.f51191Y0 = true;
        this.f51189X0 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y8 */
    public void m56976y8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z8 */
    public void m56979z8() {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(20);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setResourceFolderSelectable(true);
        cloudSelectRules.setChooseSuKe(1);
        cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C14784u());
    }

    /* renamed from: A9 */
    public final void m56980A9() throws Resources.NotFoundException {
        if (this.f51183U.isEmpty()) {
            this.f51205f1.setVisibility(8);
            return;
        }
        this.f51205f1.setShowTailView(false);
        this.f51205f1.setEditMode(true);
        this.f51205f1.setAttachmentList(this.f51183U);
        this.f51205f1.setVisibility(0);
        this.f51205f1.setOnItemRemovedListener(new C14783t());
    }

    /* renamed from: C8 */
    public final boolean m56982C8() {
        ArrayList<Attachment> arrayList = this.f51183U;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<Attachment> it = this.f51183U.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 29 || next.getAttachmentType() == 26) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: C9 */
    public final void m56983C9(TData<TopicEditResult> result) {
        String string = this.f51206g.getText().toString();
        String string2 = this.f51208h.getText().toString();
        this.f51171J.setTitle(string);
        this.f51171J.setContent(string2);
        this.f51171J.getTopicBody().setTitle(string);
        this.f51171J.getTopicBody().setText_content(string2);
        this.f51171J.getTopicBody().setUpdateText(result.getData().getUpdateText());
        this.f51171J.getTopicBody().setImg_data(result.getData().getImg_data());
        this.f51171J.getTopicBody().setAttachment(this.f51183U);
        this.f51171J.setAttachment(this.f51183U);
        this.f51171J.setContent_imgs(result.getData().getImg_data());
    }

    /* renamed from: F8 */
    public final void m56987F8() throws Resources.NotFoundException {
        Group group = this.f51174M;
        if (group != null) {
            group.getId();
        }
        TopicHistory topicHistory = this.f51177P;
        if (topicHistory == null) {
            return;
        }
        String title = topicHistory.getTitle();
        String content = this.f51177P.getContent();
        String selectImg = this.f51177P.getSelectImg();
        if (title.length() > 0) {
            this.f51206g.setText(title);
            AtToInBlueEditText atToInBlueEditText = this.f51206g;
            atToInBlueEditText.setSelection(C26117w.m106867s(atToInBlueEditText.getText().toString()) ? 0 : this.f51206g.getText().toString().length());
        }
        if (content.length() > 0) {
            this.f51208h.setText(content);
            AtToInBlueEditText atToInBlueEditText2 = this.f51208h;
            atToInBlueEditText2.setSelection(C26117w.m106867s(atToInBlueEditText2.getText().toString()) ? 0 : this.f51208h.getText().toString().length());
        }
        if (selectImg.length() > 0) {
            String[] strArrSplit = selectImg.split(";");
            int length = strArrSplit.length;
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                AlbumItem albumItem = new AlbumItem();
                albumItem.setMediaPath(strArrSplit[i12]);
                if (new File(strArrSplit[i12]).exists()) {
                    this.f51162B.add(albumItem);
                    i11++;
                }
            }
            f51150V1 = i11;
            this.f51200d.m61871d();
        }
        String attachments = this.f51177P.getAttachments();
        if (C26117w.m106865q(attachments)) {
            return;
        }
        List<Attachment> list = (List) C41243d.m166798a().m107936s(attachments, new C14769k0().m2969g());
        this.f51182T = list;
        m57025o7(list);
    }

    /* renamed from: G7 */
    public final void m56988G7() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40267b.f146621k + "testPaper/preAddQuestion?uid=%s&appType=6&notFromGroupCreateActive=false&groupId=%s", AccountManager.m97946E().m97969F().getPuid(), this.f51174M.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m57021l8());
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 61217);
    }

    /* renamed from: H8 */
    public final void m56989H8() throws Resources.NotFoundException {
        String title = this.f51171J.getTitle();
        if (this.f51171J.getTopicBody() != null) {
            String text_content = this.f51171J.getTopicBody().getText_content();
            if (!C26115u.m106829l(text_content)) {
                this.f51208h.setText(text_content);
                AtToInBlueEditText atToInBlueEditText = this.f51208h;
                atToInBlueEditText.setSelection(C26117w.m106867s(atToInBlueEditText.getText().toString()) ? 0 : this.f51208h.getText().toString().length());
            }
        }
        if (!C26115u.m106829l(title)) {
            this.f51206g.setText(title);
            AtToInBlueEditText atToInBlueEditText2 = this.f51206g;
            atToInBlueEditText2.setSelection(C26117w.m106867s(atToInBlueEditText2.getText().toString()) ? 0 : this.f51206g.getText().toString().length());
        }
        List<TopicImage> img_data = this.f51171J.getTopicBody().getImg_data();
        if (img_data != null && !img_data.isEmpty()) {
            for (int i11 = 0; i11 < img_data.size(); i11++) {
                AlbumItem albumItem = new AlbumItem();
                TopicImage topicImage = img_data.get(i11);
                albumItem.setMediaUrl(topicImage.getImgUrl());
                albumItem.setMediaPath(topicImage.getLitimg());
                albumItem.setFromServer(true);
                this.f51162B.add(albumItem);
            }
            f51150V1 = img_data.size();
            this.f51200d.m61871d();
        }
        List<Attachment> attachment = this.f51171J.getTopicBody().getAttachment();
        if (attachment == null || attachment.isEmpty()) {
            return;
        }
        m57025o7(attachment);
    }

    /* renamed from: K7 */
    public final void m56992K7() {
        Intent intent = new Intent(this, (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36879s);
        intent.putExtra("choiceModel", true);
        startActivityForResult(intent, 61218);
    }

    /* renamed from: L8 */
    public final void m56994L8() {
        if (this.f51238x.getInt("source", 0) == 1) {
            this.f51204f.setText(C8207R.string.submit);
            this.f51216l.setText(C8207R.string.create_new_topic_qikan);
        }
        m57014f9();
    }

    /* renamed from: N8 */
    public Topic m56995N8(TopicEditResult result) {
        Topic topic = new Topic();
        topic.setId(result.getTopicId());
        topic.setShareUrl(result.getShareUrl());
        topic.setContent_imgs(result.getImg_data());
        topic.setCreate_time(result.getCreate_time());
        topic.setCreaterFacility(result.getCreaterFacility());
        topic.setPhoto(result.getPhoto());
        topic.setTitle(this.f51206g.getText().toString());
        topic.setContent(this.f51208h.getText().toString());
        topic.setAttachment(this.f51183U);
        try {
            topic.setCreaterId(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
            topic.setCreaterName(AccountManager.m97946E().m97969F().getName());
        } catch (NumberFormatException e11) {
            e11.printStackTrace();
        }
        topic.setGroup(this.f51174M);
        return topic;
    }

    /* renamed from: P8 */
    public final void m56996P8(String topicId, String uuid) {
        this.f51216l = (TextView) findViewById(C8207R.id.tvTitle);
        this.f51206g = (AtToInBlueEditText) findViewById(C8207R.id.etTitle);
        this.f51208h = (AtToInBlueEditText) findViewById(C8207R.id.etContent);
        this.f51202e = (TextView) findViewById(C8207R.id.tvCanncel);
        this.f51204f = (TextView) findViewById(C8207R.id.tvSend);
        this.f51200d = (TopicGridView) findViewById(C8207R.id.imgGridView);
        this.f51218m = (RelativeLayout) findViewById(C8207R.id.rlImgGridView);
        this.f51206g.setOnTouchListener(new ViewOnTouchListenerC14768k());
        this.f51200d.setOnItemClickListener(new C14785v());
        this.f51200d.setOnItemLongClickListener(new C14757e0());
        this.f51202e.setOnClickListener(this);
        this.f51204f.setOnClickListener(this);
        this.f51168G = new C14773m0(0);
        this.f51169H = new C14773m0(1);
        this.f51206g.addTextChangedListener(this.f51168G);
        this.f51208h.addTextChangedListener(this.f51169H);
        this.f51210i = findViewById(C8207R.id.loading_view);
        this.f51212j = (TextView) findViewById(C8207R.id.tvLoading);
        ImageView imageView = (ImageView) findViewById(C8207R.id.btnOperaPanel);
        this.f51181S = imageView;
        imageView.setOnClickListener(this);
        this.f51184V = (FrameLayout) findViewById(C8207R.id.fl_footer_panel);
        this.f51180R = (RelativeLayout) findViewById(C8207R.id.rlOperaPanel);
        View viewFindViewById = findViewById(C8207R.id.ll_new_picture);
        this.f51228r = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f51230s = (ImageView) findViewById(C8207R.id.img_new_picture);
        this.f51232t = findViewById(C8207R.id.rlToolbar);
        if (this.f51176O == C10883e.f36886v0) {
            View viewFindViewById2 = findViewById(C8207R.id.viewLoading);
            this.f51224p = viewFindViewById2;
            viewFindViewById2.setVisibility(8);
            View viewFindViewById3 = findViewById(C8207R.id.viewReload);
            this.f51226q = viewFindViewById3;
            viewFindViewById3.setVisibility(8);
            this.f51226q.setOnClickListener(new ViewOnClickListenerC14771l0(topicId, uuid));
            m57013f8(topicId, uuid);
        }
        this.f51234u = findViewById(C8207R.id.fl_main_bottom);
        this.f51236v = findViewById(C8207R.id.llBottom);
        ImageView imageView2 = (ImageView) findViewById(C8207R.id.btn_hide_key_board);
        this.f51237w = imageView2;
        imageView2.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tvUploading);
        this.f51193Z0 = textView;
        textView.setVisibility(8);
        ImageView imageView3 = (ImageView) findViewById(C8207R.id.iv_camera);
        this.f51195a1 = imageView3;
        imageView3.setOnClickListener(this);
        ImageView imageView4 = (ImageView) findViewById(C8207R.id.iv_voice);
        this.f51197b1 = imageView4;
        imageView4.setOnClickListener(this);
        ImageView imageView5 = (ImageView) findViewById(C8207R.id.iv_pic_sel);
        this.f51199c1 = imageView5;
        imageView5.setOnClickListener(this);
        CheckBox checkBox = (CheckBox) findViewById(C8207R.id.cbsendMessageToMember);
        this.f51201d1 = checkBox;
        checkBox.setChecked(false);
        this.f51203e1 = (LinearLayout) findViewById(C8207R.id.llShowPushRemind);
        View viewFindViewById4 = findViewById(C8207R.id.tvImageCount);
        this.f51209h1 = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
        this.f51208h.requestFocus();
        this.f51205f1 = (AttachmentViewLayout) findViewById(C8207R.id.attachmentLayout);
        this.f51211i1 = (TextView) findViewById(C8207R.id.tvVoiceTag);
        this.f51205f1.setFrom(C10883e.f36853f);
        this.f51205f1.setCurrentId(this.f51174M.getId());
    }

    /* renamed from: S8 */
    public final boolean m56999S8() {
        return (this.f51206g.getText().toString().length() * 17) + 32 >= C6515e.m23596a(this).getWidth();
    }

    /* renamed from: T7 */
    public final void m57000T7() throws InterruptedException {
        if (this.f51171J == null || !this.f51173L.m54470j(AccountManager.m97946E().m97969F().getUid(), this.f51174M.getId(), this.f51174M.getBbsid(), this.f51171J.getUuid())) {
            return;
        }
        this.f51173L.m54463D(AccountManager.m97946E().m97969F().getUid(), this.f51174M.getId(), this.f51174M.getBbsid(), this.f51171J.getUuid());
    }

    /* renamed from: T8 */
    public final boolean m57001T8(AlbumItem lastImgItem) {
        Iterator<AlbumItem> it = this.f51162B.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(lastImgItem.getMediaPath(), it.next().getMediaPath())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: U7 */
    public final void m57002U7() {
        this.f51170I.postDelayed(new RunnableC14764i(), 210L);
    }

    /* renamed from: U8 */
    public final boolean m57003U8() {
        Iterator<Attachment> it = this.f51183U.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            if (next.getAttachmentType() == 26) {
                if (next.getAtt_voice() != null && C26117w.m106867s(next.getAtt_voice().getObjectId2()) && C26117w.m106867s(next.getAtt_voice().getObjectId())) {
                    return true;
                }
            } else if (next.getAttachmentType() == 29 && next.getAtt_video() != null && C26117w.m106867s(next.getAtt_video().getObjectId2()) && C26117w.m106867s(next.getAtt_video().getObjectId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: V7 */
    public final LiveData<List<AlbumItem>> m57004V7(List<Uri> uriList, final boolean isUploadOriginal) {
        if (uriList != null && !uriList.isEmpty()) {
            return Transformations.map(UriFile.factory().mo22841d().mo22829b(this, uriList), new InterfaceC39210l() { // from class: com.chaoxing.mobile.group.ui.o
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return CreateTopicActivity.m56927f5(isUploadOriginal, (List) obj);
                }
            });
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.postValue(new ArrayList());
        return mutableLiveData;
    }

    /* renamed from: V8 */
    public void m57005V8(TData<TopicEditResult> result) throws InterruptedException {
        this.f51210i.setVisibility(8);
        if (result.getResult() == 1) {
            C6518a.m23606k(this, result.getMsg()).m23623s();
            Intent intent = new Intent();
            if (result.getData() != null) {
                intent.putExtra("TopicId", result.getData().getTopicId());
                if (this.f51172K) {
                    m57010c8(result.getData());
                } else {
                    m56983C9(result);
                    intent.putExtra("topic", this.f51171J);
                }
                this.f51229r1 = null;
                Topic topic = new Topic();
                topic.setId(result.getData().getTopicId());
                topic.setTitle(this.f51206g.getText().toString());
                topic.setContent(this.f51208h.getText().toString());
                C20770b.m82162d(this.f51174M, topic, this.f51162B, this.f51183U);
            }
            intent.putExtra("group", this.f51174M);
            m57000T7();
            setResult(-1, intent);
            new C15932u().m61535c(this, this.f51174M);
            new C17329a().m67108a(this, this.f51174M);
            if (this.f51176O == C10883e.f36814A) {
                EventBus.getDefault().post(new C32624v());
            }
            finish();
            GroupManager.m53092I(this).m53126W();
        } else {
            m57042y7(result.getJson());
            C6518a.m23606k(this, result.getErrorMsg()).m23623s();
            this.f51204f.setClickable(true);
        }
        m57022l9(false);
    }

    /* renamed from: X7 */
    public final LiveData<UriFile> m57006X7(Uri videoUri) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (videoUri == null) {
            mutableLiveData.postValue(null);
            return mutableLiveData;
        }
        UriFile.factory().mo22841d().mo22828a(this, videoUri).observe(this, new C14778p(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: Z7 */
    public final TopicHistory m57008Z7() {
        String strTrim = this.f51206g.getText().toString().trim();
        if (!C26117w.m106867s(strTrim)) {
            strTrim = this.f51206g.getText().toString();
        }
        String strTrim2 = this.f51208h.getText().toString().trim();
        if (!C26117w.m106867s(strTrim2)) {
            strTrim2 = this.f51208h.getText().toString();
        }
        String str = "";
        int i11 = 0;
        while (true) {
            int i12 = f51150V1;
            if (i11 >= i12) {
                break;
            }
            if (i11 == i12 - 1) {
                str = str + this.f51162B.get(i11).getMediaPath();
                break;
            }
            str = str + this.f51162B.get(i11).getMediaPath() + ";";
            i11++;
        }
        String strM107913D = C41243d.m166798a().m107913D(this.f51183U);
        TopicHistory topicHistory = new TopicHistory();
        topicHistory.setUid(AccountManager.m97946E().m97969F().getUid());
        topicHistory.setSelectImg(str);
        topicHistory.setTitle(strTrim);
        topicHistory.setContent(strTrim2);
        topicHistory.setGroupId(this.f51174M.getId());
        topicHistory.setGroupBBSId(this.f51174M.getBbsid());
        topicHistory.setAttachments(strM107913D);
        Topic topic = this.f51171J;
        if (topic == null || C26117w.m106867s(topic.getUuid())) {
            topicHistory.setUuid(UUID.randomUUID().toString());
            return topicHistory;
        }
        topicHistory.setUuid(this.f51171J.getUuid());
        return topicHistory;
    }

    /* renamed from: b9 */
    public void m57009b9() {
        startActivity(new Intent(this, (Class<?>) GroupListActivity.class));
    }

    /* renamed from: c8 */
    public void m57010c8(TopicEditResult result) {
        if (this.f51174M == null || !this.f51201d1.isChecked() || result == null) {
            return;
        }
        Topic topicM56995N8 = m56995N8(result);
        if (m56997R8(this.f51174M)) {
            C10029n.m38294e(this, topicM56995N8, this.f51174M.getBbsid());
        } else {
            if (C26117w.m106867s(this.f51174M.getGroupChatId())) {
                return;
            }
            C10029n.m38293d(this, this.f51174M, topicM56995N8);
        }
    }

    /* renamed from: e9 */
    public final void m57012e9() {
        Group group = this.f51174M;
        if (group == null) {
            return;
        }
        GroupAuth groupAuth = group.getGroupAuth();
        if (groupAuth == null) {
            this.f51203e1.setVisibility(8);
        } else if (groupAuth.getAddMem() != 1 || !this.f51172K) {
            this.f51203e1.setVisibility(8);
        } else {
            this.f51203e1.setVisibility(8);
            this.f51203e1.setOnClickListener(this);
        }
    }

    /* renamed from: f8 */
    public final void m57013f8(String topicId, String uuid) {
        this.f51194a0.destroyLoader(65280);
        this.f51192Z = (int) (C6515e.m23596a(this).getWidth() - C6514d.m23592a(this, 24.0f));
        String strM86608Ac = C21883s.m86608Ac(topicId, uuid, AccountManager.m97946E().m97969F().getPuid(), this.f51192Z, this.f51174M.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86608Ac);
        this.f51226q.setVisibility(8);
        this.f51226q.setOnClickListener(null);
        this.f51224p.setVisibility(0);
        this.f51194a0.initLoader(65280, bundle, new C14779p0(topicId, uuid));
    }

    /* renamed from: f9 */
    public final void m57014f9() {
        int i11 = this.f51176O;
        if (i11 == C10883e.f36814A || i11 == C10883e.f36884u0) {
            String str = "[小组] " + this.f51174M.getName();
            SpannableString spannableString = new SpannableString(str);
            int length = str.length();
            if (this.f51176O == C10883e.f36884u0) {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0099ff")), 5, length, 33);
                this.f51216l.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_down, 0);
            } else {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#333333")), 5, length, 33);
                this.f51216l.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
            }
            spannableString.setSpan(new AbsoluteSizeSpan((int) C6514d.m23595d(this, 13.0f)), 0, 5, 33);
            this.f51216l.setText(spannableString);
            this.f51216l.setCompoundDrawablePadding((int) C6514d.m23592a(this, 5.0f));
            m57036t9();
        }
        m57012e9();
    }

    /* renamed from: g9 */
    public final void m57015g9() {
        if (this.f51172K) {
            this.f51173L.m54469i(m57008Z7());
        }
    }

    /* renamed from: h9 */
    public final void m57016h9() {
        getSharedPreferences("recent_picture", 0).edit().putLong("last_picture_time", this.f51235u1.getTokenTime()).commit();
    }

    /* renamed from: i8 */
    public final List<Attachment> m57017i8(List<Note> listNote) {
        ArrayList arrayList = new ArrayList();
        Iterator<Note> it = listNote.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51837a(this, it.next(), AccountManager.m97946E().m97969F()));
        }
        return arrayList;
    }

    /* renamed from: j9 */
    public final void m57018j9() {
        List<AlbumItem> list = this.f51162B;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (AlbumItem albumItem : this.f51162B) {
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

    /* renamed from: k8 */
    public final List<Attachment> m57019k8(List<NoteBook> listNoteBook) {
        ArrayList arrayList = new ArrayList();
        Iterator<NoteBook> it = listNoteBook.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51855p(it.next()));
        }
        return arrayList;
    }

    /* renamed from: k9 */
    public final void m57020k9() {
        AlbumItem albumItem = this.f51235u1;
        if (albumItem != null) {
            if (!m57001T8(albumItem)) {
                this.f51162B.add(this.f51235u1);
                f51150V1++;
                this.f51200d.m61871d();
                m57039x7();
            }
            m57016h9();
        }
        this.f51228r.setVisibility(8);
    }

    /* renamed from: l8 */
    public HashMap<String, String> m57021l8() {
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

    /* renamed from: l9 */
    public final void m57022l9(boolean b11) {
        this.f51165D = b11;
    }

    /* renamed from: m8 */
    public List<C8623i> m57023m8() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8623i(C8207R.string.attach_aubum, C25727R.drawable.image_icon));
        arrayList.add(new C8623i(C8207R.string.attach_take_pic, C25727R.drawable.photograph_icon));
        arrayList.add(new C8623i(C8207R.string.attach_voice, C25727R.drawable.item_voice));
        arrayList.add(new C8623i(C8207R.string.attach_yun_pan, C25727R.drawable.item_att_cloud_file));
        arrayList.add(new C8623i(C8207R.string.attach_local_file, C25727R.drawable.item_att_file));
        arrayList.add(new C8623i(C8207R.string.attach_note, C25727R.drawable.item_chat_note));
        arrayList.add(new C8623i(C8207R.string.attach_wechat, C8207R.drawable.item_groulist));
        arrayList.add(new C8623i(C8207R.string.attach_grouplist, C8207R.drawable.item_wechat));
        arrayList.add(new C8623i(C8207R.string.attach_qa, C25727R.drawable.item_chat_qa));
        arrayList.add(new C8623i(C8207R.string.attach_live, C25727R.drawable.item_chat_live));
        arrayList.add(new C8623i(C8207R.string.attach_location, C25727R.drawable.item_chat_location));
        arrayList.add(new C8623i(C8207R.string.attach_linker, C8207R.drawable.item_chat_linkers));
        if (this.f51174M.getGroupAuth().getModifyName() != 1 && this.f51174M.getGroupAuth().getAddMem() != 1) {
            return arrayList;
        }
        arrayList.add(new C8623i(C8207R.string.attach_sign_in, C25727R.drawable.item_chat_sign_in));
        arrayList.add(new C8623i(C8207R.string.attach_examination, C25727R.drawable.item_chat_test_mission));
        return arrayList;
    }

    /* renamed from: n9 */
    public void m57024n9() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("成员将收到红点提醒，且此话题默认置顶");
        customerDialog.m24869N("知道了", new DialogInterfaceOnClickListenerC14756e()).show();
    }

    /* renamed from: o8 */
    public final List<Attachment> m57026o8(List<Resource> listSelected) {
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = listSelected.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51860u = C13449m.m51860u(it.next(), AccountManager.m97946E().m97969F());
            if (attachmentM51860u != null) {
                arrayList.add(attachmentM51860u);
            }
        }
        return arrayList;
    }

    /* renamed from: o9 */
    public final void m57027o9() {
        new C14753c0().start();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2
    public void onKeyboardHiden() {
        this.f51170I.postDelayed(new RunnableC14787x(), 30L);
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2
    public void onKeyboardShow() {
        this.f51234u.setVisibility(8);
        this.f51237w.setVisibility(0);
        this.f51236v.setVisibility(0);
        this.f51170I.postDelayed(new RunnableC14786w(), 30L);
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) throws Resources.NotFoundException {
        ArrayList<CloudDiskFile1> arrayListM39480g;
        if (message == null || (arrayListM39480g = C10355f0.m39480g(message.getString("value"), AccountManager.m97946E().m97969F())) == null) {
            return super.onReceiveMessage(what, message);
        }
        m57025o7(C10355f0.m39484i(arrayListM39480g));
        return true;
    }

    /* renamed from: p7 */
    public final void m57028p7(Attachment attachment) throws Resources.NotFoundException {
        this.f51187W0.m66988b(attachment, new C14781r());
        if (attachment == null) {
            return;
        }
        m57025o7(this.f51187W0.m66991e());
        this.f51187W0.m66990d();
    }

    /* renamed from: p8 */
    public final List<Attachment> m57029p8(List<Topic> selectedTopic) {
        ArrayList arrayList = new ArrayList();
        Iterator<Topic> it = selectedTopic.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51853n(it.next()));
        }
        return arrayList;
    }

    /* renamed from: r8 */
    public final List<Attachment> m57031r8(List<TopicFolder> pTopicFolderList, List<Group> pGroupList) {
        ArrayList arrayList = new ArrayList();
        Group group = null;
        for (TopicFolder topicFolder : pTopicFolderList) {
            if (pGroupList != null && pGroupList.size() > 0) {
                for (int i11 = 0; i11 < pGroupList.size(); i11++) {
                    if (pGroupList.get(i11).getId().equals(String.valueOf(topicFolder.getCircleId()))) {
                        group = pGroupList.get(i11);
                    }
                }
            }
            if (group != null) {
                arrayList.add(C13449m.m51854o(topicFolder, group));
            }
        }
        return arrayList;
    }

    /* renamed from: r9 */
    public final void m57032r9() {
        if (this.f51175N == null) {
            ViewOnClickListenerC16014l viewOnClickListenerC16014l = new ViewOnClickListenerC16014l(this);
            this.f51175N = viewOnClickListenerC16014l;
            viewOnClickListenerC16014l.m62004c(new C14766j());
        }
        this.f51175N.m62005d(this.f51214k);
    }

    /* renamed from: s9 */
    public void m57034s9(final boolean isBack) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("录音未完成，确定要发表吗？");
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC14760g(isBack));
        customerDialog.show();
    }

    /* renamed from: t8 */
    public final void m57035t8() {
        int i11 = this.f51221n1 - f51150V1;
        if (i11 == 0) {
            C6518a.m23606k(this, String.format(getString(C8207R.string.choose_pic_max_count), Integer.valueOf(this.f51221n1))).m23623s();
            return;
        }
        int i12 = this.f51219m1;
        if (i11 >= i12) {
            i11 = i12;
        }
        AlbumSelector.C7438b c7438bM27608k = AlbumSelector.m27593c().m27601d(0).m27605h(true).m27604g(20).m27608k(VideoConfig.create(true).setMaxLimitSize(1073741824L));
        c7438bM27608k.m27602e(i11);
        c7438bM27608k.m27600c(new C37735e());
        c7438bM27608k.m27606i(AlbumSelector.UriMode.MEDIA);
        c7438bM27608k.m27609l(this, 65314);
        C41939h.m169691c().m169698j();
    }

    /* renamed from: t9 */
    public final void m57036t9() {
        if (this.f51176O == C10883e.f36884u0) {
            this.f51216l.setOnClickListener(new ViewOnClickListenerC14759f0());
        } else {
            this.f51216l.setOnClickListener(new ViewOnClickListenerC14761g0());
        }
    }

    /* renamed from: v8 */
    public final void m57037v8() {
        Intent intent = new Intent(this, (Class<?>) AlbumPreviewActivity.class);
        intent.putExtra("canChooseOriginalImg", 1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f51235u1);
        intent.putExtra("showImgList", arrayList);
        startActivityForResult(intent, 61222);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    @RequiresApi(api = 19)
    @TargetApi(19)
    /* renamed from: x */
    public void mo29805x(Attachment attachment) throws Resources.NotFoundException {
        if (attachment != null) {
            m56957r7(attachment);
            m56980A9();
        }
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("voice");
        if (fragmentFindFragmentByTag != null) {
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        this.f51191Y0 = false;
        this.f51189X0 = false;
        this.f51211i1.setVisibility(8);
        m56866D8();
        this.f51213j1 = null;
        UploadAttachment uploadAttachment = new UploadAttachment();
        uploadAttachment.setAttachment(attachment);
        uploadAttachment.setAttachmentType(26);
        uploadAttachment.setId(this.f51174M.getId());
        uploadAttachment.setFrom(C10883e.f36853f);
        this.f51170I.postDelayed(new RunnableC14755d0(), 200L);
        C8700c4.m33018k(this).m33022g(uploadAttachment);
    }

    /* renamed from: x7 */
    public final void m57039x7() {
        if (f51150V1 == 0) {
            this.f51200d.setVisibility(8);
        } else {
            this.f51200d.setVisibility(0);
        }
        if (this.f51206g.getText().toString().trim().length() > 0 || this.f51208h.getText().toString().trim().length() > 0 || f51150V1 > 0 || this.f51183U.size() > 0) {
            this.f51204f.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
            this.f51204f.setClickable(true);
        } else {
            this.f51204f.setTextColor(getResources().getColor(C8207R.color.gray_999999));
            this.f51204f.setClickable(false);
        }
    }

    /* renamed from: x9 */
    public final void m57041x9() throws InterruptedException {
        if (this.f51165D || CommonUtils.isFastClick()) {
            return;
        }
        m56869E8();
        if (this.f51172K) {
            m56984D9();
        } else {
            m57011d8();
        }
        if (this.f51228r.getVisibility() == 0) {
            this.f51228r.setVisibility(8);
        }
    }

    /* renamed from: y7 */
    public final void m57042y7(final String json) {
        JSONObject jSONObjectOptJSONObject;
        if (json != null) {
            try {
                if (C26117w.m106867s(json) || (jSONObjectOptJSONObject = new JSONObject(json).optJSONObject("data")) == null || jSONObjectOptJSONObject.optInt(Constants.KEY_ERROR_CODE) != -1) {
                    return;
                }
                String strOptString = jSONObjectOptJSONObject.optString("circleId");
                if (C26117w.m106867s(strOptString)) {
                    return;
                }
                ForwardHistory forwardHistory = new ForwardHistory();
                forwardHistory.setId(strOptString);
                forwardHistory.setTargetType(1);
                forwardHistory.setUserId(AccountManager.m97946E().m97969F().getUid());
                new C15932u().m61543k(getApplicationContext(), AccountManager.m97946E().m97969F(), forwardHistory);
                new C17329a().m67114g(getApplicationContext(), AccountManager.m97946E().m97969F(), forwardHistory);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: z9 */
    public final void m57044z9(Intent data) throws Resources.NotFoundException {
        String stringExtra = data.getStringExtra("title");
        String stringExtra2 = data.getStringExtra("text");
        String stringExtra3 = data.getStringExtra(SocialConstants.PARAM_IMG_URL);
        String stringExtra4 = data.getStringExtra("linker_url");
        AttLinker attLinker = new AttLinker();
        attLinker.setTitle(stringExtra + "");
        attLinker.setTextContent(stringExtra2 + "");
        attLinker.setImgUrl(stringExtra3 + "");
        attLinker.setUrl(stringExtra4 + "");
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(31);
        attachment.setAtt_linker(attLinker);
        m57028p7(attachment);
        m56980A9();
        if (TextUtils.isEmpty(stringExtra2)) {
            return;
        }
        this.f51208h.setText(this.f51208h.getText().toString() + stringExtra2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B8 */
    public void m56861B8(int id2, Result result) throws Resources.NotFoundException {
        if (id2 != 65281) {
            return;
        }
        m56859A8(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J7 */
    public void m56881J7() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this);
            return;
        }
        if (VoiceCallManager.m32820i0()) {
            C6518a.m23606k(this, "正在语音通话，请稍后再试").m23623s();
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87331y0(this, 1));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P7 */
    public void m56895P7() {
        Intent intentM84911qa = ResourceSelectorFragment.m84911qa(this);
        if (intentM84911qa != null) {
            startActivityForResult(intentM84911qa, 65319);
        }
        C21592x.m85366d().m85374i(this.f51233t1);
    }

    /* renamed from: q9 */
    private void m56955q9() {
        m56869E8();
        this.f51170I.postDelayed(new RunnableC14762h(), 50L);
        if (this.f51191Y0 && !this.f51189X0) {
            this.f51211i1.setVisibility(8);
        }
    }

    /* renamed from: B9 */
    public final void m56981B9(Group group) {
        if (!C26117w.m106852d(group.getId(), this.f51174M.getId())) {
            C22775j0.m91371j(this, "dynamic_new_group", C41243d.m166798a().m107913D(group));
        }
    }

    /* renamed from: D9 */
    public final void m56984D9() throws InterruptedException {
        if (!C33960f.m137136l(this)) {
            C6518a.m23605j(this, C25727R.string.message_no_network).m23623s();
            return;
        }
        m57022l9(true);
        this.f51239y = new C14182k0(this);
        TopicUploadParam topicUploadParamM56948m9 = m56948m9();
        if (topicUploadParamM56948m9 == null) {
            return;
        }
        this.f51204f.setClickable(false);
        this.f51210i.setVisibility(0);
        this.f51212j.setText(C8207R.string.add_topic_tip);
        List<AlbumItem> files = topicUploadParamM56948m9.getFiles();
        if (files.size() > 0) {
            C22798v.m91507x(this, files, new C14748a(topicUploadParamM56948m9));
        } else {
            this.f51239y.m54778e(this, topicUploadParamM56948m9, new C14750b());
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: G0 */
    public void mo29756G0() {
        m56969v9();
    }

    /* renamed from: I7 */
    public final void m56990I7() {
        C14123t.m54263b().m54276n(this.f51227q1);
        C14123t.m54264f(this);
    }

    /* renamed from: J8 */
    public final void m56991J8() {
        this.f51194a0 = getSupportLoaderManager();
        this.f51187W0 = new C17300b(this);
        this.f51196b0 = new C22758b(getApplicationContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* renamed from: K8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m56993K8() throws Resources.NotFoundException {
        boolean z11;
        String string;
        Group group;
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        this.f51238x = bundleExtra;
        if (bundleExtra == null) {
            finish();
            return;
        }
        this.f51174M = (Group) bundleExtra.getParcelable(CreateTopicActivityNew.f51311b1);
        this.f51171J = (Topic) this.f51238x.getParcelable("topic");
        this.f51179Q = (TopicFolder) this.f51238x.getParcelable("folder");
        this.f51207g1 = (CourseGroupClassItem) this.f51238x.getParcelable("courseGroupClassInfo");
        if (this.f51171J == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f51172K = z11;
        int i11 = this.f51238x.getInt("from");
        this.f51176O = i11;
        if (i11 == C10883e.f36836T) {
            String string2 = this.f51238x.getString("groupId");
            String string3 = this.f51238x.getString("groupBBSId");
            Group group2 = new Group();
            this.f51174M = group2;
            group2.setId(string2);
            this.f51174M.setBbsid(string3);
            this.f51238x.putParcelable(CreateTopicActivityNew.f51311b1, this.f51174M);
        } else {
            if (i11 == C10883e.f36886v0) {
                this.f51172K = false;
                string = this.f51238x.getString("topicId");
                this.f51217l1 = this.f51238x.getString("uuid");
            }
            this.f51173L = C14150l.m54459n(this);
            m56996P8(string, this.f51217l1);
            if (this.f51176O != C10883e.f36886v0) {
                if (this.f51171J != null) {
                    this.f51177P = this.f51173L.m54475p(AccountManager.m97946E().m97969F().getUid(), this.f51174M.getId(), this.f51174M.getBbsid(), this.f51171J.getUuid());
                }
                initData();
                m57039x7();
                m56994L8();
            }
            group = this.f51174M;
            if (group == null) {
                int prohibitTopicPasting = group.getProhibitTopicPasting();
                AtToInBlueEditText atToInBlueEditText = this.f51208h;
                if (atToInBlueEditText != null) {
                    atToInBlueEditText.setProhibitReplyPasting(prohibitTopicPasting);
                    return;
                }
                return;
            }
            return;
        }
        string = null;
        this.f51173L = C14150l.m54459n(this);
        m56996P8(string, this.f51217l1);
        if (this.f51176O != C10883e.f36886v0) {
        }
        group = this.f51174M;
        if (group == null) {
        }
    }

    /* renamed from: R8 */
    public boolean m56997R8(Group group) {
        if (group.getDeptId() == 10000) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: S0 */
    public void mo29775S0() throws Resources.NotFoundException {
        m56866D8();
        if (this.f51191Y0 && !this.f51189X0) {
            EventBus.getDefault().post(new C33065c(false));
        }
        this.f51208h.requestFocus();
        C26119y.m106951u0(this, this.f51208h);
    }

    /* renamed from: S7 */
    public void m56998S7() {
        m56969v9();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Y */
    public void mo29777Y() throws Resources.NotFoundException {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("voice");
        if (fragmentFindFragmentByTag != null) {
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        this.f51191Y0 = false;
        this.f51189X0 = false;
        this.f51193Z0.setVisibility(8);
        C23913a.m97464F0();
        this.f51211i1.setVisibility(8);
        m56866D8();
        this.f51213j1 = null;
    }

    /* renamed from: d8 */
    public final void m57011d8() throws InterruptedException {
        if (!C33960f.m137136l(this)) {
            C6518a.m23605j(this, C25727R.string.message_no_network).m23623s();
            return;
        }
        m57022l9(true);
        this.f51240z = new C13671a0(this);
        TopicUploadParam topicUploadParamM56948m9 = m56948m9();
        if (topicUploadParamM56948m9 == null) {
            setResult(-1);
            finish();
            return;
        }
        this.f51204f.setClickable(false);
        this.f51210i.setVisibility(0);
        this.f51212j.setText(C8207R.string.add_topic_tip);
        List<AlbumItem> files = topicUploadParamM56948m9.getFiles();
        if (files.size() > 0) {
            C22798v.m91508y(this, files, new C14752c(topicUploadParamM56948m9));
        } else {
            this.f51240z.m52560f(this, topicUploadParamM56948m9, new C14754d());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void hideKeyboard() {
        if (getCurrentFocus() != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: j1 */
    public void mo29785j1() throws Resources.NotFoundException {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("voice");
        if (fragmentFindFragmentByTag != null) {
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag);
        }
        this.f51191Y0 = false;
        m56866D8();
    }

    /* renamed from: o7 */
    public void m57025o7(List<Attachment> attachment) throws Resources.NotFoundException {
        Iterator<Attachment> it = attachment.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            Iterator<Attachment> it2 = this.f51183U.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Attachment next2 = it2.next();
                if (next2 != null && next2.compareTo(next)) {
                    it.remove();
                    break;
                }
            }
        }
        this.f51183U.addAll(attachment);
        m56980A9();
        m57039x7();
        m57015g9();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws Resources.NotFoundException {
        ArrayList parcelableArrayListExtra;
        ArrayList parcelableArrayListExtra2;
        Parcelable[] parcelableArrayExtra;
        ArrayList arrayList;
        ArrayList<ConversationInfo> parcelableArrayListExtra3;
        Attachment attachment;
        List<Attachment> parcelableArrayListExtra4;
        List<Attachment> parcelableArrayListExtra5;
        Attachment attachment2;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        AlbumResult albumResultM27595e;
        JCameraResult jCameraResult;
        if (requestCode == 65313) {
            if (resultCode == -1 && data != null && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null) {
                int optMode = jCameraResult.getOptMode();
                if (optMode == 1) {
                    List<Uri> imageUris = jCameraResult.getImageUris();
                    if (imageUris != null && !imageUris.isEmpty()) {
                        m57007Y8(imageUris);
                        return;
                    }
                    return;
                }
                if (optMode == 2) {
                    m56873F9(jCameraResult.getVideoUri());
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65314) {
            if (resultCode == -1 && data != null && (albumResultM27595e = AlbumSelector.m27595e(data)) != null && albumResultM27595e.getSelectedList() != null) {
                m57004V7(albumResultM27595e.getSelectedList(), albumResultM27595e.isChooseOriginal()).observe(this, new C14774n());
                return;
            }
            return;
        }
        if (requestCode == 65315) {
            if (resultCode == -1 && data != null) {
                List list = (List) data.getSerializableExtra(C41240a.f149751n);
                if (list != null && !list.isEmpty()) {
                    this.f51162B.clear();
                    this.f51162B.addAll(list);
                    f51150V1 = this.f51162B.size();
                }
            } else {
                return;
            }
        } else {
            if (requestCode == 65317) {
                if (resultCode == -1 && data != null) {
                    String stringExtra = data.getStringExtra("_note_data_holder_id");
                    ArrayList arrayList2 = new ArrayList();
                    if (!C26117w.m106867s(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                        arrayList2.addAll(selectNoteData);
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Parcelable parcelable = (Parcelable) it.next();
                            if (parcelable instanceof NoteBook) {
                                Attachment attachmentM54309e = C14130c.m54309e((NoteBook) parcelable);
                                if (attachmentM54309e != null) {
                                    arrayList3.add(attachmentM54309e);
                                }
                            } else if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                                arrayList3.add(C13449m.m51837a(this, (Note) parcelable, AccountManager.m97946E().m97969F()));
                            }
                        }
                        m57025o7(arrayList3);
                        return;
                    }
                    return;
                }
                return;
            }
            if (requestCode == 65318 && data != null) {
                if (resultCode == -1 && (attachment2 = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(attachment2);
                    m57025o7(arrayList4);
                    m56980A9();
                    return;
                }
                return;
            }
            if (requestCode == 65320) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra5 = data.getParcelableArrayListExtra("attachmentList")) != null) {
                    m57025o7(parcelableArrayListExtra5);
                    return;
                }
                return;
            }
            if (requestCode == 61217) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra4 = data.getParcelableArrayListExtra("attachmentList")) != null) {
                    m57025o7(parcelableArrayListExtra4);
                    return;
                }
                return;
            }
            if (requestCode == 61216) {
                if (resultCode == -1 && data != null && (attachment = (Attachment) data.getParcelableExtra("attachment")) != null) {
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(attachment);
                    m57025o7(arrayList5);
                    return;
                }
                return;
            }
            if (requestCode == 61218 && resultCode == -1) {
                if (data != null && (parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems")) != null) {
                    m57025o7(m56926e8(parcelableArrayListExtra3));
                    return;
                }
                return;
            }
            if (requestCode == 888) {
                if (resultCode == -1 && data != null) {
                    ArrayList parcelableArrayListExtra6 = data.getParcelableArrayListExtra("selectedNotebooks");
                    if (parcelableArrayListExtra6 != null && !parcelableArrayListExtra6.isEmpty()) {
                        C18504e.m72607a(this, null, (NoteBook) parcelableArrayListExtra6.get(0));
                        finish();
                    }
                    this.f51164C0.dismiss();
                    return;
                }
                return;
            }
            if (requestCode != 65321) {
                if (requestCode == 65322) {
                    if (resultCode == -1 && data != null) {
                        m56957r7((Attachment) data.getParcelableExtra("attachment"));
                        m56980A9();
                        return;
                    }
                    return;
                }
                if (requestCode == 65331) {
                    if (resultCode == -1 && data != null) {
                        m56873F9(data.getData());
                        return;
                    }
                    return;
                }
                if (requestCode == 65332) {
                    if (resultCode == -1 && data != null) {
                        m56873F9(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
                        return;
                    }
                    return;
                }
                if (requestCode == 61222) {
                    if (f51150V1 >= this.f51219m1) {
                        C6518a.m23606k(this, String.format(getString(C8207R.string.choose_pic_max_count), Integer.valueOf(this.f51219m1))).m23623s();
                        return;
                    }
                    if (data != null && (arrayList = (ArrayList) data.getSerializableExtra("selectedImages")) != null) {
                        this.f51162B.addAll(arrayList);
                        if (this.f51162B.size() > 9) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList.addAll(arrayList.subList(0, 9));
                            this.f51162B.clear();
                            this.f51162B.addAll(arrayList6);
                        }
                        f51150V1 = this.f51162B.size();
                    } else {
                        return;
                    }
                } else {
                    if (requestCode == 61223) {
                        if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                            CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                            ArrayList arrayList7 = new ArrayList();
                            for (CxFile cxFile : cxFileArr) {
                                arrayList7.add(cxFile.uri());
                            }
                            UploadParams uploadParams = new UploadParams();
                            uploadParams.setDestination("/Upload-Files");
                            uploadParams.setMode(2);
                            startActivityForResult(C10363n.m39540a(this, arrayList7, uploadParams), f51149U1);
                            return;
                        }
                        return;
                    }
                    if (requestCode == 61233) {
                        if (resultCode == -1 && data != null && (parcelableArrayListExtra2 = data.getParcelableArrayListExtra("data")) != null && !parcelableArrayListExtra2.isEmpty()) {
                            m57025o7(C10355f0.m39484i(parcelableArrayListExtra2));
                            return;
                        }
                        return;
                    }
                    if (requestCode == 61224) {
                        if (resultCode == -1 && data != null) {
                            m57044z9(data);
                            return;
                        }
                        return;
                    }
                    if (requestCode == 61225) {
                        m56969v9();
                        return;
                    }
                    if (requestCode == 61232 && resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra.isEmpty()) {
                        Iterator it2 = parcelableArrayListExtra.iterator();
                        while (it2.hasNext()) {
                            m56957r7((Attachment) it2.next());
                            m56980A9();
                        }
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        this.f51200d.m61871d();
        m57039x7();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws InterruptedException {
        if (m56898Q8()) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24858C(getString(C8207R.string.topiclist_nothing_hint_give));
            customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14770l(customerDialog));
            customerDialog.m24869N(getString(C8207R.string.topiclist_nothing_hint_giveUp), new DialogInterfaceOnClickListenerC14772m(customerDialog));
            customerDialog.show();
            return;
        }
        m56964u7();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws InterruptedException, Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f51202e) {
            if (this.f51165D) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            onBackPressed();
        } else if (v11 == this.f51204f) {
            C23913a c23913aM97492h0 = C23913a.m97492h0();
            if (c23913aM97492h0 != null && C26117w.m106852d(this.f51223o1, C23913a.m97504q0())) {
                if (c23913aM97492h0.m97565n0() == 1) {
                    C6518a.m23606k(this, "正在录音，请上传后发表").m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else if (c23913aM97492h0.m97565n0() == 4) {
                    C6518a.m23606k(this, "录音未上传，请上传后发表").m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
            if (C8780s3.m34062s(this).m34073v() != 0) {
                C6518a.m23606k(this, "有未上传完成的视频，请稍后…").m23623s();
            } else if (C8700c4.m33018k(this).m33027m() != 0) {
                C6518a.m23606k(this, "有未上传完成的录音，请稍后…").m23623s();
            } else if (m57003U8()) {
                C6518a.m23606k(this, "有失败的音频或者视频文件,请检查重试...").m23623s();
            } else if (!m56982C8()) {
                m57041x9();
            } else {
                m57041x9();
            }
        } else if (v11.getId() == C8207R.id.llImgChooseTip) {
            m56869E8();
            m57032r9();
        } else if (v11.getId() == C8207R.id.btnOperaPanel) {
            if (this.f51191Y0) {
                int i11 = this.f51188X;
                if (i11 == 100) {
                    m57030p9();
                } else if (i11 == 101) {
                    m56866D8();
                    onKeyboardHiden();
                    this.f51228r.setVisibility(8);
                }
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int i12 = this.f51188X;
            if (i12 == 100) {
                m57030p9();
                m57027o9();
            } else if (i12 == 101) {
                m56866D8();
                onKeyboardHiden();
                this.f51228r.setVisibility(8);
            }
        } else if (v11 == this.f51228r) {
            if (f51150V1 >= this.f51219m1) {
                C6518a.m23606k(this, String.format(getString(C8207R.string.choose_pic_max_count), Integer.valueOf(this.f51219m1))).m23623s();
                this.f51228r.setVisibility(8);
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m57020k9();
        } else if (v11 == this.f51237w) {
            m56869E8();
        } else if (v11 == this.f51197b1) {
            m56969v9();
        } else if (v11 == this.f51195a1) {
            if (((Boolean) C22775j0.m91366e(this, C22784o.f84163e, Boolean.FALSE)).booleanValue()) {
                C6518a.m23606k(this, "视频上传中,请稍后...").m23623s();
            } else {
                if (f51150V1 >= this.f51221n1) {
                    C6518a.m23606k(this, String.format(getString(C8207R.string.choose_pic_max_count), Integer.valueOf(this.f51221n1))).m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                m56986E9();
            }
        } else if (v11 == this.f51199c1) {
            m57035t8();
        } else if (v11 == this.f51203e1) {
            m56968v7();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f51223o1 = UUID.randomUUID().toString();
        View viewInflate = getLayoutInflater().inflate(C8207R.layout.new_create_topic_view, (ViewGroup) null);
        this.f51214k = viewInflate;
        setContentView(viewInflate);
        C8121c.m31110c(this).m31129n(false);
        m56991J8();
        m56993K8();
        m56879I8();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f51150V1 = 0;
        List<AlbumItem> list = this.f51162B;
        if (list != null) {
            list.clear();
        }
        C14123t.m54263b().m54274l();
        this.f51173L.m54467g();
        C23913a.m97466G0(this.f51223o1);
        this.f51196b0.m91288a();
        this.f51196b0 = null;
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
        if (this.f51191Y0 && !this.f51189X0) {
            EventBus.getDefault().post(new C33065c(false));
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
    }

    /* renamed from: p9 */
    public final void m57030p9() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("voice");
        if (fragmentFindFragmentByTag != null) {
            getSupportFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        if (getSupportFragmentManager().findFragmentByTag("operation") == null) {
            getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_footer_panel, this.f51186W, "operation").commitAllowingStateLoss();
        }
        getSupportFragmentManager().beginTransaction().show(this.f51186W).commitAllowingStateLoss();
        m56955q9();
    }

    /* renamed from: w9 */
    public final void m57038w9() {
        C8700c4.m33018k(this).m33030r();
        C8780s3.m34062s(this).m34068C();
    }

    /* renamed from: x8 */
    public final void m57040x8() {
        C14123t.m54263b().m54276n(this.f51225p1);
        C14123t.m54268j(this, "小组");
    }

    /* renamed from: y9 */
    public final void m57043y9(TopicBody topicBody, Topic topic) {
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
        topic.setUuid(topicBody.getUuid());
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: A */
    public void mo29745A() {
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: C */
    public void mo29749C() {
    }
}
