package com.chaoxing.mobile.group.p230ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttLinker;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.CreateRedPacketFragment;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.chat.p217ui.MyLocationMapActivity;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.ReplyResult;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.TopicReplyCache;
import com.chaoxing.mobile.group.bean.TopicReplyItem;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.dao.C14140c0;
import com.chaoxing.mobile.group.topic.ReplySelectImageFragment;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.note.C17300b;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.redpaper.C20770b;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.util.C22798v;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.record.p264ui.RecordVoiceFragment;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fort.andjni.JniLib;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import hk.C33668q;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p1063wv.C41240a;
import p1063wv.C41243d;
import p716kf.C35305a;
import p774n2.C37853i;
import p899qv.C39327a;
import p963tb.C40267b;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicReplyEditorActivity extends ReplyEditorActivity {

    /* renamed from: H */
    public static final int f54783H = 65315;

    /* renamed from: I */
    public static final int f54784I = 60929;

    /* renamed from: J */
    public static final int f54785J = 65508;

    /* renamed from: K */
    public static final int f54786K = 65509;

    /* renamed from: L */
    public static final int f54787L = 65510;

    /* renamed from: M */
    public static final int f54788M = 65511;

    /* renamed from: N */
    public static final int f54789N = 65512;

    /* renamed from: O */
    public static final int f54790O = 65513;

    /* renamed from: P */
    public static final int f54791P = 65515;

    /* renamed from: Q */
    public static final int f54792Q = 65516;

    /* renamed from: R */
    public static final int f54793R = 65440;

    /* renamed from: S */
    public static final int f54794S = 65441;

    /* renamed from: T */
    public static final int f54795T = 65442;

    /* renamed from: U */
    public static final int f54796U = 65443;

    /* renamed from: V */
    public static final int f54797V = 65444;

    /* renamed from: W */
    public static final int f54798W = 65445;

    /* renamed from: X */
    public static final int f54799X = 65446;

    /* renamed from: Y */
    public static final int f54800Y = 65447;

    /* renamed from: A */
    public String f54801A;

    /* renamed from: B */
    public String f54802B;

    /* renamed from: C */
    public List<AtToInfo> f54803C;

    /* renamed from: D */
    public View f54804D;

    /* renamed from: E */
    public int f54805E;

    /* renamed from: i */
    public boolean f54808i;

    /* renamed from: j */
    public Group f54809j;

    /* renamed from: k */
    public Topic f54810k;

    /* renamed from: l */
    public TopicReply f54811l;

    /* renamed from: m */
    public TopicReply f54812m;

    /* renamed from: n */
    public int f54813n;

    /* renamed from: o */
    public int f54814o;

    /* renamed from: p */
    public String f54815p;

    /* renamed from: r */
    public LoaderManager f54817r;

    /* renamed from: s */
    public C14140c0 f54818s;

    /* renamed from: t */
    public UUID f54819t;

    /* renamed from: u */
    public String f54820u;

    /* renamed from: v */
    public File f54821v;

    /* renamed from: w */
    public int f54822w;

    /* renamed from: q */
    public Handler f54816q = new Handler();

    /* renamed from: x */
    public int f54823x = 9;

    /* renamed from: y */
    public ArrayList<Attachment> f54824y = new ArrayList<>();

    /* renamed from: z */
    public ArrayList<AlbumItem> f54825z = new ArrayList<>();

    /* renamed from: F */
    public C21592x.a f54806F = new C15613i();

    /* renamed from: G */
    public C14123t.a f54807G = new C15615k();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class AttachmentLiveLoaderCallBack implements LoaderManager.LoaderCallbacks<Result> {
        public AttachmentLiveLoaderCallBack() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            TopicReplyEditorActivity.this.f54817r.destroyLoader(loader.getId());
            TopicReplyEditorActivity.this.m60447K6(loader.getId(), result);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            return new DataLoader(TopicReplyEditorActivity.this, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$a */
    public class C15605a extends C2815a<ArrayList<Attachment>> {
        public C15605a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$b */
    public class C15606b implements C17300b.b<Attachment> {
        public C15606b() {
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
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$c */
    public class C15607c implements C22798v.m {

        /* renamed from: a */
        public final /* synthetic */ String f54829a;

        /* renamed from: b */
        public final /* synthetic */ String f54830b;

        /* renamed from: c */
        public final /* synthetic */ List f54831c;

        /* renamed from: d */
        public final /* synthetic */ List f54832d;

        public C15607c(final String val$replyText, final String val$atContent, final List val$atList, final List val$attachments) {
            this.f54829a = val$replyText;
            this.f54830b = val$atContent;
            this.f54831c = val$atList;
            this.f54832d = val$attachments;
        }

        @Override // com.chaoxing.mobile.util.C22798v.m
        /* renamed from: a */
        public void mo29108a(String errorMsg) {
            TopicReplyEditorActivity.this.m59086g5();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "抱歉，回复发表失败~~(>_<)~~，请稍后再试";
            }
            TopicReplyEditorActivity.this.m59087h5(errorMsg);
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
            TopicReplyEditorActivity.this.m60496X6(sb2.toString(), this.f54829a, this.f54830b, this.f54831c, this.f54832d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$d */
    public class RunnableC15608d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$atContent;
        final /* synthetic */ List val$atList;
        final /* synthetic */ List val$attachments;
        final /* synthetic */ String val$fileUrl;
        final /* synthetic */ String val$replyText;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicReplyEditorActivity.this.m59087h5("抱歉，回复发表失败~~(>_<)~~，请稍后再试");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$d$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ HashMap val$fieldsMap;

            public b(final HashMap val$fieldsMap) {
                this.val$fieldsMap = val$fieldsMap;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Bundle bundle = new Bundle();
                bundle.putString("url", TopicReplyEditorActivity.this.m60479s6());
                LoaderManager loaderManager = TopicReplyEditorActivity.this.f54817r;
                RunnableC15608d runnableC15608d = RunnableC15608d.this;
                loaderManager.initLoader(65315, bundle, TopicReplyEditorActivity.this.new C15616l(this.val$fieldsMap, runnableC15608d.val$replyText, runnableC15608d.val$atList, runnableC15608d.val$attachments));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC15608d(final String val$fileUrl, final String val$replyText, final String val$atContent, final List val$attachments, final List val$atList) {
            this.val$fileUrl = val$fileUrl;
            this.val$replyText = val$replyText;
            this.val$atContent = val$atContent;
            this.val$attachments = val$attachments;
            this.val$atList = val$atList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HashMap map = new HashMap();
            try {
                if (TopicReplyEditorActivity.this.mo59084e5() || !C26117w.m106867s(this.val$fileUrl)) {
                    map.put("files_url", this.val$fileUrl);
                }
                TopicReplyEditorActivity.this.m60500b6(map, this.val$replyText, this.val$atContent);
                TopicReplyEditorActivity.this.m60498Z5(map, this.val$attachments);
                TopicReplyEditorActivity.this.f54816q.post(new b(map));
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Exception e11) {
                e11.printStackTrace();
                TopicReplyEditorActivity.this.f54816q.post(new a());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$e */
    public class DialogInterfaceOnClickListenerC15609e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15609e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$f */
    public class DialogInterfaceOnClickListenerC15610f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15610f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicReplyEditorActivity.this.setResult(0);
            TopicReplyEditorActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$g */
    public class C15611g implements C40279a.h {
        public C15611g() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, TopicReplyEditorActivity.this.getResources().getString(C8207R.string.pupop_window_local_file))) {
                TopicReplyEditorActivity.this.m60456S6();
            } else if (C26117w.m106852d(item, TopicReplyEditorActivity.this.getResources().getString(C8207R.string.pc_file))) {
                TopicReplyEditorActivity.this.m60436D6();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$h */
    public class C15612h implements Observer<List<Object>> {
        public C15612h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        arrayList.add(C13449m.m51851l((CloudDiskFile1) obj));
                    } else if (obj instanceof Resource) {
                        arrayList.add(C13449m.m51860u((Resource) obj, AccountManager.m97946E().m97969F()));
                    }
                }
                TopicReplyEditorActivity.this.m60499a6(arrayList);
                TopicReplyEditorActivity topicReplyEditorActivity = TopicReplyEditorActivity.this;
                topicReplyEditorActivity.mo59095u5(topicReplyEditorActivity.f54801A, TopicReplyEditorActivity.this.f54802B, TopicReplyEditorActivity.this.f54803C, TopicReplyEditorActivity.this.f54825z, TopicReplyEditorActivity.this.f54824y);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$i */
    public class C15613i implements C21592x.a {
        public C15613i() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> listSelected) {
            if (listSelected == null || listSelected.isEmpty()) {
                return;
            }
            TopicReplyEditorActivity.this.m60499a6(TopicReplyEditorActivity.this.m60489z6(listSelected));
            TopicReplyEditorActivity topicReplyEditorActivity = TopicReplyEditorActivity.this;
            topicReplyEditorActivity.mo59095u5(topicReplyEditorActivity.f54801A, TopicReplyEditorActivity.this.f54802B, TopicReplyEditorActivity.this.f54803C, TopicReplyEditorActivity.this.f54825z, TopicReplyEditorActivity.this.f54824y);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$j */
    public class C15614j implements C16753a.c {
        public C15614j() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            TopicReplyEditorActivity.this.m60472j6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$k */
    public class C15615k implements C14123t.a {
        public C15615k() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedGroup);
            selectedGroup.clear();
            TopicReplyEditorActivity.this.m60499a6(TopicReplyEditorActivity.this.m60481u6(arrayList));
            TopicReplyEditorActivity topicReplyEditorActivity = TopicReplyEditorActivity.this;
            topicReplyEditorActivity.mo59095u5(topicReplyEditorActivity.f54801A, TopicReplyEditorActivity.this.f54802B, TopicReplyEditorActivity.this.f54803C, TopicReplyEditorActivity.this.f54825z, TopicReplyEditorActivity.this.f54824y);
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup != null && selectedGroup.size() > 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(selectedGroup);
                selectedGroup.clear();
                TopicReplyEditorActivity.this.m60499a6(TopicReplyEditorActivity.this.m60481u6(arrayList));
                TopicReplyEditorActivity topicReplyEditorActivity = TopicReplyEditorActivity.this;
                topicReplyEditorActivity.mo59095u5(topicReplyEditorActivity.f54801A, TopicReplyEditorActivity.this.f54802B, TopicReplyEditorActivity.this.f54803C, TopicReplyEditorActivity.this.f54825z, TopicReplyEditorActivity.this.f54824y);
            }
            if (selectedFolder != null && selectedFolder.size() > 0) {
                if (otherGroup == null) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(selectedFolder);
                selectedFolder.clear();
                TopicReplyEditorActivity.this.m60499a6(TopicReplyEditorActivity.this.m60491B6(arrayList2, otherGroup));
                TopicReplyEditorActivity topicReplyEditorActivity2 = TopicReplyEditorActivity.this;
                topicReplyEditorActivity2.mo59095u5(topicReplyEditorActivity2.f54801A, TopicReplyEditorActivity.this.f54802B, TopicReplyEditorActivity.this.f54803C, TopicReplyEditorActivity.this.f54825z, TopicReplyEditorActivity.this.f54824y);
            }
            if (selectedTopic == null || selectedTopic.size() <= 0) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(selectedTopic);
            selectedTopic.clear();
            TopicReplyEditorActivity.this.m60499a6(TopicReplyEditorActivity.this.m60490A6(arrayList3));
            TopicReplyEditorActivity topicReplyEditorActivity3 = TopicReplyEditorActivity.this;
            topicReplyEditorActivity3.mo59095u5(topicReplyEditorActivity3.f54801A, TopicReplyEditorActivity.this.f54802B, TopicReplyEditorActivity.this.f54803C, TopicReplyEditorActivity.this.f54825z, TopicReplyEditorActivity.this.f54824y);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyEditorActivity$l */
    public final class C15616l implements LoaderManager.LoaderCallbacks<TData<ReplyResult>> {

        /* renamed from: a */
        public HashMap<String, String> f54841a;

        /* renamed from: b */
        public String f54842b;

        /* renamed from: c */
        public List<AtToInfo> f54843c;

        /* renamed from: d */
        public List<Attachment> f54844d;

        public C15616l(HashMap<String, String> fieldsMap, String replyText, List<AtToInfo> remindList, List<Attachment> attachments) {
            this.f54841a = fieldsMap;
            this.f54842b = replyText;
            this.f54843c = remindList;
            this.f54844d = attachments;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<ReplyResult>> loader, TData<ReplyResult> data) {
            TopicReplyEditorActivity.this.m59086g5();
            TopicReplyEditorActivity.this.f54817r.destroyLoader(65315);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，回复发表失败~~(>_<)~~，请稍后再试";
                }
                TopicReplyEditorActivity.this.m59087h5(errorMsg);
                return;
            }
            TopicReplyEditorActivity.this.f54819t = null;
            if (data.getData() == null || data.getData().getReplyId() == 0) {
                TopicReplyEditorActivity.this.m59087h5("服务器未返回数据");
                return;
            }
            TopicReplyEditorActivity.this.mo59090l5(data.getMsg());
            TopicReplyEditorActivity.this.m60497Y6();
            if (TopicReplyEditorActivity.this.mo59084e5()) {
                TopicReplyEditorActivity.this.m60492F6(data, this.f54842b, this.f54844d);
            } else {
                TopicReplyEditorActivity.this.m60443H6(data, this.f54842b, this.f54843c, this.f54844d);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<ReplyResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65315) {
                args.putSerializable("fieldsMap", this.f54841a);
                return new DepDataLoader(TopicReplyEditorActivity.this, args, ReplyResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<ReplyResult>> loader) {
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity
    /* renamed from: b5 */
    public void mo59082b5(int operation, String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments) {
        m60494P6(replyText, atContent, atList, selectedImages, attachments);
        if (operation == C8207R.string.attach_note) {
            m60474m6();
            return;
        }
        if (operation == C8207R.string.attach_my) {
            m60477p6();
            return;
        }
        if (operation == C8207R.string.attach_qa) {
            m60475n6();
            return;
        }
        if (operation == C8207R.string.attach_live) {
            m60468d6();
            return;
        }
        if (operation == C8207R.string.attach_sign_in) {
            m60478q6();
            return;
        }
        if (operation == C8207R.string.attach_red_packet) {
            m60476o6();
            return;
        }
        if (operation == C8207R.string.attach_grouplist) {
            m60471i6();
            return;
        }
        if (operation == C8207R.string.attach_wechat) {
            m60473k6();
            return;
        }
        if (operation == C8207R.string.attach_local_file) {
            m60469e6();
            return;
        }
        if (operation == C8207R.string.attach_remind) {
            return;
        }
        if (operation == C8207R.string.attach_voice) {
            m60501r6();
            return;
        }
        if (operation == C8207R.string.attach_examination) {
            m60470g6();
            return;
        }
        if (operation == C8207R.string.attach_yun_pan) {
            m60438E6();
        } else if (operation == C8207R.string.attach_linker) {
            m60461V6();
        } else if (operation == C8207R.string.attach_location) {
            m60458T6();
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity, com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(TopicReplyEditorActivity.class, this, savedInstanceState, 45);
    }

    /* renamed from: C6 */
    private void m60435C6() {
        Intent intent = new Intent();
        intent.setClass(this, AlbumActivity.class);
        intent.putExtra(C41240a.f149751n, this.f54825z);
        intent.putExtra(C41240a.f149738a, this.f54805E);
        intent.putExtra("imgMaxSize", this.f54823x);
        startActivityForResult(intent, 65509);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D6 */
    public void m60436D6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: E6 */
    private void m60438E6() {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(20);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setResourceFolderSelectable(true);
        cloudSelectRules.setChooseSuKe(1);
        cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C15612h());
    }

    /* renamed from: G6 */
    private void m60441G6(Result result) {
        if (result != null) {
            String rawData = result.getRawData();
            if (C26117w.m106865q(rawData)) {
                C6518a.m23606k(this, result.getMessage()).m23623s();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                m60499a6((ArrayList) C41243d.m166798a().m107936s(jSONObject.optJSONArray("message").toString(), new C15605a().m2969g()));
                mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: L6 */
    private void m60449L6() {
        Bundle bundle = new Bundle();
        bundle.putInt(RemoteMessageConst.INPUT_TYPE, this.f54814o);
        bundle.putInt("imageMaxCount", this.f54823x);
        bundle.putString("from", ReplySelectImageFragment.f49467F);
        if (mo59084e5()) {
            bundle.putString("hintText", String.format(getString(C8207R.string.topic_reply_note_edit), this.f54812m.getCreater_name()));
            bundle.putString("historyText", this.f54812m.getContent());
            TopicReply topicReply = this.f54812m;
            if (topicReply != null && topicReply.getAttachment() != null) {
                bundle.putParcelableArrayList("attachments", (ArrayList) this.f54812m.getAttachment());
            }
            if (this.f54811l == null) {
                bundle.putBoolean("isFromMain", true);
                bundle.putParcelable("group", this.f54809j);
            }
            List<TopicImage> img_data = this.f54812m.getImg_data();
            if (img_data != null && !img_data.isEmpty()) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (TopicImage topicImage : img_data) {
                    AlbumItem albumItem = new AlbumItem();
                    albumItem.setFromServer(true);
                    albumItem.setMediaUrl(topicImage.getImgUrl());
                    arrayList.add(albumItem);
                }
                bundle.putParcelableArrayList("historyImages", arrayList);
            }
        } else {
            m60455R6(bundle);
            if (this.f54811l == null) {
                bundle.putString("hintText", getString(C8207R.string.something_xuexitong_reply));
                bundle.putBoolean("isFromMain", true);
                bundle.putParcelable("group", this.f54809j);
            } else {
                bundle.putString("hintText", getString(C8207R.string.topiclist_code_Reply) + this.f54811l.getCreater_name());
            }
        }
        bundle.putInt("canChooseOriginalImg", this.f54805E);
        if (m60453Q6(this.f54809j)) {
            bundle.putBoolean("isCourseGroup", m60453Q6(this.f54809j));
        } else {
            GroupAuth groupAuth = this.f54809j.getGroupAuth();
            if (groupAuth != null && groupAuth.getAddMem() == 1) {
                bundle.putBoolean("showExam", true);
                bundle.putBoolean("isManager", true);
            }
        }
        m59093s5(bundle);
    }

    /* renamed from: R6 */
    private void m60455R6(Bundle args) {
        TopicReplyCache topicReplyCacheM54377m;
        Group group = this.f54809j;
        if (group == null || group.getId() == null || this.f54809j.getId().equals("0") || (topicReplyCacheM54377m = this.f54818s.m54377m(String.valueOf(this.f54810k.getId()))) == null) {
            return;
        }
        if (this.f54811l == null && !this.f54808i && topicReplyCacheM54377m.getTopicId() == this.f54810k.getId() && topicReplyCacheM54377m.getParentId() > 0) {
            TopicReply topicReply = new TopicReply();
            this.f54811l = topicReply;
            topicReply.setId(topicReplyCacheM54377m.getParentId());
            this.f54811l.setCreater_name(topicReplyCacheM54377m.getParentName());
        }
        args.putString("historyText", topicReplyCacheM54377m.getContent());
        List<AlbumItem> listM59081a5 = m59081a5(topicReplyCacheM54377m.getImages());
        if (listM59081a5.isEmpty()) {
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(listM59081a5);
        args.putParcelableArrayList("historyImages", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S6 */
    public void m60456S6() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(this, (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, 65443);
    }

    /* renamed from: T6 */
    private void m60458T6() {
        startActivityForResult(new Intent(this, (Class<?>) MyLocationMapActivity.class), 65444);
    }

    /* renamed from: V6 */
    private void m60461V6() {
        startActivityForResult(new Intent(this, (Class<?>) NoteLinkerActivity.class), 65445);
    }

    /* renamed from: W6 */
    private void m60463W6() {
        startFragmentForResult(new Intent(this, (Class<?>) RecordVoiceFragment.class), 65441);
    }

    /* renamed from: c6 */
    private void m60467c6(Attachment attachmentVoice) {
        this.f53486e.m66988b(attachmentVoice, new C15606b());
        if (attachmentVoice == null) {
            return;
        }
        m60499a6(this.f53486e.m66991e());
        this.f53486e.m66990d();
    }

    /* renamed from: d6 */
    private void m60468d6() {
        C16753a.m64942c(this, new C15614j());
    }

    /* renamed from: e6 */
    private void m60469e6() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this, m60482v6());
        c40279a.m163576z(this.f54804D);
        c40279a.m163574x(new C15611g());
    }

    /* renamed from: g6 */
    private void m60470g6() {
        Group group = this.f54809j;
        if (group == null || TextUtils.isEmpty(group.getBbsid())) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40267b.f146621k + "testPaper/preAddQuestion?uid=%s&appType=6&notFromGroupCreateActive=false&groupId=%s", AccountManager.m97946E().m97969F().getPuid(), this.f54809j.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m60502y6());
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65442);
    }

    /* renamed from: k6 */
    private void m60473k6() {
        Intent intent = new Intent(this, (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36879s);
        intent.putExtra("choiceModel", true);
        startActivityForResult(intent, 65515);
    }

    /* renamed from: m6 */
    private void m60474m6() {
        C18599q.m73207K(this, 65446, 65510, this.f53486e.m66994h());
    }

    /* renamed from: n6 */
    private void m60475n6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86611B0(this, 6));
        webViewerParams.setPostFields(m60502y6());
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    /* renamed from: o6 */
    private void m60476o6() {
        Intent intent = new Intent(this, (Class<?>) CreateRedPacketFragment.class);
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("3");
        intent.putExtra("attachs", redPaperParam);
        intent.putExtra(C10883e.f36843a, C10883e.f36853f);
        intent.putExtra("memberCount", this.f54809j.getMem_count());
        startFragmentForResult(intent, 65513);
    }

    /* renamed from: q6 */
    private void m60478q6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        Group group = this.f54809j;
        webViewerParams.setUrl((group == null || C26117w.m106865q(group.getBbsid())) ? "" : C21883s.m86686G0(this, 6, this.f54809j.getBbsid(), this.f54809j.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m60502y6());
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s6 */
    public String m60479s6() {
        String bbsid;
        ArrayList arrayList = new ArrayList();
        if (this.f54819t == null) {
            this.f54819t = UUID.randomUUID();
        }
        arrayList.add(new BasicNameValuePair("puid", AccountManager.m97946E().m97969F().getPuid()));
        arrayList.add(new BasicNameValuePair("uuid", this.f54819t + ""));
        if (mo59084e5()) {
            arrayList.add(new BasicNameValuePair("rid", this.f54812m.getId() + ""));
        }
        if (this.f54811l != null) {
            arrayList.add(new BasicNameValuePair(C33668q.f128739i, this.f54811l.getId() + ""));
        }
        arrayList.add(new BasicNameValuePair("maxW", this.f54813n + ""));
        Group group = this.f54809j;
        if (group == null || C26117w.m106865q(group.getBbsid())) {
            Topic topic = this.f54810k;
            bbsid = (topic == null || topic.getGroup() == null || C26117w.m106865q(this.f54810k.getGroup().getBbsid())) ? "" : this.f54810k.getGroup().getBbsid();
        } else {
            bbsid = this.f54809j.getBbsid();
        }
        if (!mo59084e5()) {
            arrayList.add(new BasicNameValuePair("topicUUID", this.f54810k.getUuid()));
            return C21883s.m87282ub(arrayList, bbsid);
        }
        arrayList.add(new BasicNameValuePair("topicId", this.f54810k.getId() + ""));
        return C21883s.m87344yd(arrayList, bbsid);
    }

    /* renamed from: t6 */
    private List<Attachment> m60480t6(ArrayList<ConversationInfo> selectedItems) {
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationInfo> it = selectedItems.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51850k(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u6 */
    public List<Attachment> m60481u6(ArrayList<Group> selectedGroups) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = selectedGroups.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51852m(it.next()));
        }
        return arrayList;
    }

    /* renamed from: v6 */
    private List<String> m60482v6() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* renamed from: w6 */
    private List<Attachment> m60484w6(List<Note> listNote) {
        ArrayList arrayList = new ArrayList();
        Iterator<Note> it = listNote.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51837a(this, it.next(), AccountManager.m97946E().m97969F()));
        }
        return arrayList;
    }

    /* renamed from: x6 */
    private List<Attachment> m60486x6(List<NoteBook> listNoteBook) {
        ArrayList arrayList = new ArrayList();
        Iterator<NoteBook> it = listNoteBook.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51855p(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z6 */
    public List<Attachment> m60489z6(List<Resource> listSelected) {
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

    /* renamed from: A6 */
    public final List<Attachment> m60490A6(ArrayList<Topic> selectedTopic) {
        ArrayList arrayList = new ArrayList();
        Iterator<Topic> it = selectedTopic.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51853n(it.next()));
        }
        return arrayList;
    }

    /* renamed from: B6 */
    public final List<Attachment> m60491B6(ArrayList<TopicFolder> selectedFolder, List<Group> otherGroup) {
        ArrayList arrayList = new ArrayList();
        Iterator<TopicFolder> it = selectedFolder.iterator();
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
            if (group != null) {
                arrayList.add(C13449m.m51854o(next, group));
            }
        }
        return arrayList;
    }

    /* renamed from: F6 */
    public final void m60492F6(TData<ReplyResult> data, String replyText, List<Attachment> attachments) {
        Attachment attachment;
        this.f54812m.setContent(replyText);
        this.f54812m.setContentTag(replyText);
        this.f54812m.setImg_data(data.getData().getImg_data());
        this.f54812m.setUpdateText(data.getData().getUpdateText());
        this.f54812m.setAtTo(data.getData().getAtTo());
        this.f54812m.setAttachment(attachments);
        if (attachments != null && !attachments.isEmpty() && (attachment = attachments.get(0)) != null && attachment.getAttachmentType() == 19 && attachment.getAtt_red_packet() != null) {
            C20770b.m82164f(this.f54809j, this.f54810k, this.f54812m, attachments);
        }
        Intent intent = new Intent();
        intent.putExtra("reply", this.f54812m);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: M6 */
    public final void m60493M6() {
        this.f54804D = findViewById(C8207R.id.container);
        this.f54817r = getSupportLoaderManager();
        this.f54818s = new C14140c0(this);
        m60449L6();
    }

    /* renamed from: P6 */
    public final void m60494P6(String text, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments) {
        this.f54801A = text;
        this.f54802B = atContent;
        if (selectedImages != null && !selectedImages.isEmpty()) {
            this.f54825z.clear();
            this.f54825z.addAll(selectedImages);
        }
        if (attachments != null && !attachments.isEmpty()) {
            this.f54824y.clear();
            this.f54824y.addAll(attachments);
        }
        if (atList == null || atList.isEmpty()) {
            return;
        }
        atList.clear();
        this.f54803C = atList;
    }

    /* renamed from: U6 */
    public final void m60495U6() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("亲，您真的要放弃此次编辑吗？");
        customerDialog.m24864I(EditorForHtmlFragment.f41743O1, new DialogInterfaceOnClickListenerC15609e());
        customerDialog.m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC15610f());
        customerDialog.show();
    }

    /* renamed from: X6 */
    public final void m60496X6(String fileUrl, String replyText, String atContent, List<AtToInfo> atList, List<Attachment> attachments) {
        new Thread(new RunnableC15608d(fileUrl, replyText, atContent, attachments, atList)).start();
    }

    /* renamed from: Z5 */
    public final void m60498Z5(HashMap<String, String> fieldsMap, List<Attachment> attachments) throws UnsupportedEncodingException {
        if (attachments == null || attachments.size() == 0) {
            return;
        }
        fieldsMap.put("attachment", C41243d.m166798a().m107913D(attachments));
    }

    /* renamed from: b6 */
    public final void m60500b6(HashMap<String, String> fieldsMap, String text, String atContent) throws Exception {
        if (text == null) {
            text = "";
        }
        fieldsMap.put("content", text);
        if (!C26117w.m106865q(atContent)) {
            fieldsMap.put("atTo", atContent);
        }
        if (C26117w.m106865q(this.f54815p)) {
            return;
        }
        fieldsMap.put("flagInfo", this.f54815p);
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity
    /* renamed from: e5 */
    public boolean mo59084e5() {
        return this.f54812m != null;
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        ArrayList<CloudDiskFile1> arrayListM39480g;
        if (message == null || (arrayListM39480g = C10355f0.m39480g(message.getString("value"), AccountManager.m97946E().m97969F())) == null) {
            return super.onReceiveMessage(what, message);
        }
        m60499a6(C10355f0.m39484i(arrayListM39480g));
        mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
        return true;
    }

    /* renamed from: y6 */
    public HashMap<String, String> m60502y6() {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H6 */
    public void m60443H6(TData<ReplyResult> data, String replyText, List<AtToInfo> remindList, List<Attachment> attachments) {
        Attachment attachment;
        C14183l.m54785a().m54786b();
        ReplyResult data2 = data.getData();
        TopicReply topicReply = new TopicReply();
        topicReply.setId(data2.getReplyId());
        topicReply.setContent(replyText);
        topicReply.setCreate_time(System.currentTimeMillis());
        topicReply.setCreater_id(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
        topicReply.setCreaterPuid(Integer.parseInt(AccountManager.m97946E().m97969F().getPuid()));
        topicReply.setCreater_name(AccountManager.m97946E().m97969F().getName());
        topicReply.setImg_data(data2.getImg_data());
        topicReply.setAttachment(attachments);
        topicReply.setContentTag(data2.getContent());
        TopicReplyItem reply = data2.getReply();
        if (reply != null) {
            topicReply.setScore(reply.getScore());
            topicReply.setUuid(reply.getUuid() + "");
        }
        if (this.f54811l == null) {
            topicReply.setPhoto(AccountManager.m97946E().m97969F().getPic());
            topicReply.setFloor(data2.getFloor());
            topicReply.setCreaterFacility(AccountManager.m97946E().m97969F().getSchoolname());
            topicReply.setAtTo(data2.getAtTo());
        } else {
            topicReply.setAtTo(data2.getAtTo());
        }
        if (attachments != null && !attachments.isEmpty() && (attachment = attachments.get(0)) != null && attachment.getAttachmentType() == 19 && attachment.getAtt_red_packet() != null) {
            C20770b.m82164f(this.f54809j, this.f54810k, topicReply, attachments);
        }
        Intent intent = new Intent();
        intent.putExtra("reply", topicReply);
        Bundle bundle = new Bundle();
        bundle.putInt(C37853i.f139777a, 1);
        bundle.putString("resultJson", data.getJson());
        intent.putExtra("args", bundle);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K6 */
    public void m60447K6(int id2, Result result) {
        if (id2 != 60929) {
            return;
        }
        m60441G6(result);
    }

    /* renamed from: N6 */
    private void m60450N6() {
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        this.f54808i = bundleExtra.getBoolean("replyBody");
        this.f54814o = bundleExtra.getInt(RemoteMessageConst.INPUT_TYPE);
        this.f54809j = (Group) bundleExtra.getParcelable("group");
        this.f54810k = (Topic) bundleExtra.getParcelable("topic");
        this.f54811l = (TopicReply) bundleExtra.getParcelable("parentReply");
        this.f54812m = (TopicReply) bundleExtra.getParcelable("editReply");
        this.f54813n = bundleExtra.getInt("resultImageWidth");
        this.f54815p = bundleExtra.getString("flagInfo");
        this.f54805E = bundleExtra.getInt("canChooseOriginalImg");
        if (this.f54809j != null && this.f54810k != null) {
            m60493M6();
        }
    }

    /* renamed from: Q6 */
    private boolean m60453Q6(Group group) {
        if (group.getDeptId() == 10000) {
            return true;
        }
        return false;
    }

    /* renamed from: Z6 */
    private void m60466Z6() {
        String strM61442h = C15916q.m61442h();
        this.f54820u = new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()) + C19747o.f72588d;
        this.f54821v = new File(strM61442h, this.f54820u);
        File file = new File(strM61442h, System.currentTimeMillis() + C19747o.f72588d);
        this.f54821v = file;
        if (!file.getParentFile().exists()) {
            this.f54821v.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(this, C0112b.m560a() + ".appFileProvider", this.f54821v);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 65508);
    }

    /* renamed from: i6 */
    private void m60471i6() {
        C14123t.m54263b().m54276n(this.f54807G);
        C14123t.m54264f(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j6 */
    public void m60472j6() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this);
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87331y0(this, 1));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    /* renamed from: p6 */
    private void m60477p6() {
        Intent intentM84911qa = ResourceSelectorFragment.m84911qa(this);
        if (intentM84911qa != null) {
            startActivityForResult(intentM84911qa, 65511);
        }
        C21592x.m85366d().m85374i(this.f54806F);
    }

    /* renamed from: a6 */
    public void m60499a6(List<Attachment> attachment) {
        Iterator<Attachment> it = attachment.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            Iterator<Attachment> it2 = this.f54824y.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (it2.next().compareTo(next)) {
                    it.remove();
                    break;
                }
            }
        }
        this.f54824y.addAll(attachment);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity
    /* renamed from: f5 */
    public void mo59085f5(String replyText, List<AlbumItem> images) {
        if (!mo59084e5()) {
            m59091n5();
            return;
        }
        if (!C26117w.m106852d(replyText, this.f54812m.getContent())) {
            m60495U6();
        } else if (!m59083c5(images, m59096v5(this.f54812m.getImg_data()))) {
            m60495U6();
        } else {
            m59091n5();
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity
    /* renamed from: l5 */
    public void mo59090l5(String msg) {
        Topic topic;
        super.mo59090l5(msg);
        if (!mo59084e5() && (topic = this.f54810k) != null) {
            this.f54818s.m54373i(String.valueOf(topic.getId()));
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        ArrayList parcelableArrayListExtra2;
        Parcelable[] parcelableArrayExtra;
        List<Attachment> parcelableArrayListExtra3;
        ArrayList<ConversationInfo> parcelableArrayListExtra4;
        Attachment attachment;
        List<Attachment> parcelableArrayListExtra5;
        Attachment attachment2;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        List list;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65508) {
            if (resultCode == -1) {
                AlbumItem albumItem = new AlbumItem();
                albumItem.setMediaPath(this.f54821v.getPath());
                this.f54825z.add(albumItem);
                this.f54822w++;
                mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
                return;
            }
            return;
        }
        if (requestCode == 65509) {
            if (resultCode == -1 && data != null && (list = (List) data.getSerializableExtra(C41240a.f149751n)) != null) {
                this.f54825z.addAll(list);
                this.f54822w = this.f54825z.size();
                mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
                return;
            }
            return;
        }
        if (requestCode == 65510) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("_note_data_holder_id");
                ArrayList arrayList = new ArrayList();
                if (!C26117w.m106867s(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                    arrayList.addAll(selectNoteData);
                }
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Parcelable parcelable = (Parcelable) it.next();
                        if (parcelable instanceof NoteBook) {
                            Attachment attachmentM54309e = C14130c.m54309e((NoteBook) parcelable);
                            if (attachmentM54309e != null) {
                                arrayList2.add(attachmentM54309e);
                            }
                        } else if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                            arrayList2.add(C13449m.m51837a(this, (Note) parcelable, AccountManager.m97946E().m97969F()));
                        }
                    }
                    m60499a6(arrayList2);
                    mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65446 && data != null) {
            if (resultCode == -1 && (attachment2 = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(attachment2);
                m60499a6(arrayList3);
                mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
                return;
            }
            return;
        }
        if (requestCode == 65512) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra5 = data.getParcelableArrayListExtra("attachmentList")) != null) {
                m60499a6(parcelableArrayListExtra5);
                mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
                return;
            }
            return;
        }
        if (requestCode == 65513) {
            if (resultCode == -1 && data != null && (attachment = (Attachment) data.getParcelableExtra("attachment")) != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(attachment);
                m60499a6(arrayList4);
                mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
                return;
            }
            return;
        }
        if (requestCode == 65515) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedItems")) != null) {
                m60499a6(m60480t6(parcelableArrayListExtra4));
                mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
                return;
            }
            return;
        }
        if (requestCode != 65440) {
            if (requestCode == 65441) {
                if (resultCode == -1 && data != null) {
                    m60467c6((Attachment) data.getParcelableExtra("attachment"));
                    mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
                    return;
                }
                return;
            }
            if (requestCode == 65442) {
                if (data != null && (parcelableArrayListExtra3 = data.getParcelableArrayListExtra("attachmentList")) != null) {
                    m60499a6(parcelableArrayListExtra3);
                    mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
                    return;
                }
                return;
            }
            if (requestCode == 65443) {
                if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                    CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                    ArrayList arrayList5 = new ArrayList();
                    for (CxFile cxFile : cxFileArr) {
                        arrayList5.add(cxFile.uri());
                    }
                    UploadParams uploadParams = new UploadParams();
                    uploadParams.setDestination("/Upload-Files");
                    uploadParams.setMode(2);
                    startActivityForResult(C10363n.m39540a(this, arrayList5, uploadParams), 65447);
                    return;
                }
                return;
            }
            if (requestCode == 65447) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra2 = data.getParcelableArrayListExtra("data")) != null && !parcelableArrayListExtra2.isEmpty()) {
                    m60499a6(C10355f0.m39484i(parcelableArrayListExtra2));
                    mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
                    return;
                }
                return;
            }
            if (requestCode == 65444) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra.isEmpty()) {
                    m60499a6(parcelableArrayListExtra);
                    mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
                    return;
                }
                return;
            }
            if (requestCode == 65445 && resultCode == -1 && data != null) {
                String stringExtra2 = data.getStringExtra("title");
                String stringExtra3 = data.getStringExtra("text");
                String stringExtra4 = data.getStringExtra(SocialConstants.PARAM_IMG_URL);
                String stringExtra5 = data.getStringExtra("linker_url");
                AttLinker attLinker = new AttLinker();
                attLinker.setTitle(stringExtra2 + "");
                attLinker.setTextContent(stringExtra3 + "");
                attLinker.setImgUrl(stringExtra4 + "");
                attLinker.setUrl(stringExtra5 + "");
                Attachment attachment3 = new Attachment();
                attachment3.setAttachmentType(31);
                attachment3.setAtt_linker(attLinker);
                List<Attachment> arrayList6 = new ArrayList<>();
                arrayList6.add(attachment3);
                m60499a6(arrayList6);
                mo59095u5(this.f54801A, this.f54802B, this.f54803C, this.f54825z, this.f54824y);
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C14123t.m54263b().m54274l();
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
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

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity
    /* renamed from: q5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo59092q5(String replyText, String atContent, List<AlbumItem> selectedImages) throws Throwable {
        Group group;
        String strM107913D;
        if (!mo59084e5() && (group = this.f54809j) != null && group.getId() != null && !this.f54809j.getId().equals("0") && this.f54810k != null) {
            if (C26117w.m106865q(replyText) && selectedImages.isEmpty()) {
                this.f54818s.m54373i(String.valueOf(this.f54810k.getId()));
                return;
            }
            TopicReplyCache topicReplyCacheM54377m = this.f54818s.m54377m(String.valueOf(this.f54810k.getId()));
            if (topicReplyCacheM54377m == null || !C26117w.m106852d(replyText.trim(), topicReplyCacheM54377m.getContent()) || !m59083c5(selectedImages, m59081a5(topicReplyCacheM54377m.getImages()))) {
                if (selectedImages != null && !selectedImages.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (AlbumItem albumItem : selectedImages) {
                        if (albumItem.isFromServer()) {
                            arrayList.add(albumItem.getMediaUrl());
                        } else {
                            arrayList.add(albumItem.getMediaPath());
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        strM107913D = C41243d.m166798a().m107913D(arrayList);
                    }
                } else {
                    strM107913D = "";
                }
                TopicReplyCache topicReplyCache = new TopicReplyCache();
                topicReplyCache.setUid(AccountManager.m97946E().m97969F().getUid());
                topicReplyCache.setGroupId(this.f54809j.getId());
                TopicReply topicReply = this.f54811l;
                if (topicReply != null) {
                    topicReplyCache.setParentId(topicReply.getId());
                    topicReplyCache.setParentName(this.f54811l.getCreater_name());
                }
                topicReplyCache.setTopicId(this.f54810k.getId());
                topicReplyCache.setContent(replyText);
                topicReplyCache.setAtTo(atContent);
                topicReplyCache.setImages(strM107913D);
                this.f54818s.m54381s(topicReplyCache);
            }
        }
    }

    /* renamed from: r6 */
    public void m60501r6() {
        m60463W6();
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity
    /* renamed from: u5 */
    public void mo59095u5(final String replyText, final String atContent, final List<AtToInfo> atList, final List<AlbumItem> selectedImages, final List<Attachment> attachments) {
        m59089j5();
        this.f54817r.destroyLoader(65315);
        if (selectedImages.size() > 0) {
            C22798v.m91506w(this, selectedImages, new C15607c(replyText, atContent, atList, attachments));
        } else {
            m60496X6("", replyText, atContent, atList, attachments);
        }
    }

    /* renamed from: Y6 */
    public final void m60497Y6() {
    }
}
