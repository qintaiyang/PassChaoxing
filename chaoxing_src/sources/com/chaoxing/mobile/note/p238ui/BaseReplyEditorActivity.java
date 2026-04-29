package com.chaoxing.mobile.note.p238ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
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
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttLinker;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.CreateRedPacketFragment;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.chat.p217ui.MyLocationMapActivity;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.ReplyResult;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.dao.C14146h;
import com.chaoxing.mobile.group.p230ui.C15916q;
import com.chaoxing.mobile.group.p230ui.ReplyEditorActivity;
import com.chaoxing.mobile.note.C17300b;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.record.p264ui.RecordVoiceFragment;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.MyInfoEditActivity;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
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
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p1063wv.C41240a;
import p1063wv.C41243d;
import p1063wv.C41244e;
import p716kf.C35305a;
import p774n2.C37853i;
import p899qv.C39327a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class BaseReplyEditorActivity extends ReplyEditorActivity {

    /* renamed from: H */
    public static final int f62628H = 65315;

    /* renamed from: I */
    public static Executor f62629I = C10881c.m41487g();

    /* renamed from: J */
    public static final int f62630J = 65508;

    /* renamed from: K */
    public static final int f62631K = 65509;

    /* renamed from: L */
    public static final int f62632L = 65510;

    /* renamed from: M */
    public static final int f62633M = 65511;

    /* renamed from: N */
    public static final int f62634N = 65512;

    /* renamed from: O */
    public static final int f62635O = 65513;

    /* renamed from: P */
    public static final int f62636P = 65440;

    /* renamed from: Q */
    public static final int f62637Q = 65441;

    /* renamed from: R */
    public static final int f62638R = 65515;

    /* renamed from: S */
    public static final int f62639S = 65516;

    /* renamed from: T */
    public static final int f62640T = 65518;

    /* renamed from: U */
    public static final int f62641U = 65519;

    /* renamed from: V */
    public static final int f62642V = 65521;

    /* renamed from: W */
    public static final int f62643W = 65522;

    /* renamed from: X */
    public static final int f62644X = 65321;

    /* renamed from: Y */
    public static final int f62645Y = 60929;

    /* renamed from: C */
    public View f62648C;

    /* renamed from: D */
    public int f62649D;

    /* renamed from: E */
    public CustomerDialog f62650E;

    /* renamed from: i */
    public TopicReply f62653i;

    /* renamed from: j */
    public TopicReply f62654j;

    /* renamed from: k */
    public int f62655k;

    /* renamed from: l */
    public int f62656l;

    /* renamed from: m */
    public String f62657m;

    /* renamed from: o */
    public LoaderManager f62659o;

    /* renamed from: p */
    public C14146h f62660p;

    /* renamed from: q */
    public UUID f62661q;

    /* renamed from: r */
    public String f62662r;

    /* renamed from: s */
    public int f62663s;

    /* renamed from: u */
    public String f62665u;

    /* renamed from: v */
    public File f62666v;

    /* renamed from: w */
    public String f62667w;

    /* renamed from: x */
    public String f62668x;

    /* renamed from: y */
    public List<AtToInfo> f62669y;

    /* renamed from: z */
    public int f62670z;

    /* renamed from: n */
    public Handler f62658n = new Handler();

    /* renamed from: t */
    public ArrayList<Attachment> f62664t = new ArrayList<>();

    /* renamed from: A */
    public int f62646A = 9;

    /* renamed from: B */
    public ArrayList<AlbumItem> f62647B = new ArrayList<>();

    /* renamed from: F */
    public C21592x.a f62651F = new C17461h();

    /* renamed from: G */
    public C14123t.a f62652G = new C17464k();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class AttachmentLiveLoaderCallBack implements LoaderManager.LoaderCallbacks<Result> {
        public AttachmentLiveLoaderCallBack() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            BaseReplyEditorActivity.this.f62659o.destroyLoader(loader.getId());
            BaseReplyEditorActivity.this.m68015H6(loader.getId(), result);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            return new DataLoader(BaseReplyEditorActivity.this, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$a */
    public class C17454a extends C2815a<ArrayList<Attachment>> {
        public C17454a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$b */
    public class C17455b implements C17300b.b<Attachment> {
        public C17455b() {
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
    /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$c */
    public class C17456c extends C2815a<List<String>> {
        public C17456c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$d */
    public class RunnableC17457d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$atContent;
        final /* synthetic */ List val$atList;
        final /* synthetic */ List val$attachments;
        final /* synthetic */ String val$replyText;
        final /* synthetic */ List val$selectedImages;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                BaseReplyEditorActivity.this.m59087h5("抱歉，回复发表失败~~(>_<)~~，请稍后再试");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$d$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ HashMap val$fieldsMap;
            final /* synthetic */ HashMap val$filesMap;

            public b(final HashMap val$fieldsMap, final HashMap val$filesMap) {
                this.val$fieldsMap = val$fieldsMap;
                this.val$filesMap = val$filesMap;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Bundle bundle = new Bundle();
                bundle.putString("url", BaseReplyEditorActivity.this.mo68067q6());
                LoaderManager loaderManager = BaseReplyEditorActivity.this.f62659o;
                RunnableC17457d runnableC17457d = RunnableC17457d.this;
                loaderManager.initLoader(65315, bundle, BaseReplyEditorActivity.this.new C17465l(this.val$fieldsMap, this.val$filesMap, runnableC17457d.val$replyText, runnableC17457d.val$atList, runnableC17457d.val$attachments));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC17457d(final List val$selectedImages, final String val$replyText, final String val$atContent, final List val$attachments, final List val$atList) {
            this.val$selectedImages = val$selectedImages;
            this.val$replyText = val$replyText;
            this.val$atContent = val$atContent;
            this.val$attachments = val$attachments;
            this.val$atList = val$atList;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            try {
                BaseReplyEditorActivity.this.m68065c6(map, map2, this.val$selectedImages);
                BaseReplyEditorActivity.this.m68040d6(map, this.val$replyText, this.val$atContent);
                BaseReplyEditorActivity.this.m68039a6(map, this.val$attachments);
                BaseReplyEditorActivity.this.f62658n.post(new b(map, map2));
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Exception e11) {
                e11.printStackTrace();
                BaseReplyEditorActivity.this.f62658n.post(new a());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$e */
    public class DialogInterfaceOnClickListenerC17458e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17458e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BaseReplyEditorActivity.this.startActivity(new Intent(BaseReplyEditorActivity.this, (Class<?>) MyInfoEditActivity.class));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$f */
    public class DialogInterfaceOnClickListenerC17459f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17459f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$g */
    public class DialogInterfaceOnClickListenerC17460g implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17460g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BaseReplyEditorActivity.this.setResult(0);
            BaseReplyEditorActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$h */
    public class C17461h implements C21592x.a {
        public C17461h() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> listSelected) {
            if (listSelected == null || listSelected.isEmpty()) {
                return;
            }
            BaseReplyEditorActivity.this.m68064b6(BaseReplyEditorActivity.this.m68058z6(listSelected));
            BaseReplyEditorActivity baseReplyEditorActivity = BaseReplyEditorActivity.this;
            baseReplyEditorActivity.mo59095u5(baseReplyEditorActivity.f62667w, BaseReplyEditorActivity.this.f62668x, BaseReplyEditorActivity.this.f62669y, BaseReplyEditorActivity.this.f62647B, BaseReplyEditorActivity.this.f62664t);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$i */
    public class C17462i implements C40279a.h {
        public C17462i() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, BaseReplyEditorActivity.this.getResources().getString(C8207R.string.pupop_window_local_file))) {
                BaseReplyEditorActivity.this.m68025Q6();
            } else if (C26117w.m106852d(item, BaseReplyEditorActivity.this.getResources().getString(C8207R.string.pc_file))) {
                BaseReplyEditorActivity.this.m68006C6();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$j */
    public class C17463j implements Observer<List<Object>> {
        public C17463j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        arrayList.add(C13449m.m51851l((CloudDiskFile1) obj));
                    }
                }
                BaseReplyEditorActivity.this.m68064b6(arrayList);
                BaseReplyEditorActivity baseReplyEditorActivity = BaseReplyEditorActivity.this;
                baseReplyEditorActivity.mo59095u5(baseReplyEditorActivity.f62667w, BaseReplyEditorActivity.this.f62668x, BaseReplyEditorActivity.this.f62669y, BaseReplyEditorActivity.this.f62647B, BaseReplyEditorActivity.this.f62664t);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$k */
    public class C17464k implements C14123t.a {
        public C17464k() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedGroup);
            selectedGroup.clear();
            BaseReplyEditorActivity.this.m68064b6(BaseReplyEditorActivity.this.m68050s6(arrayList));
            BaseReplyEditorActivity baseReplyEditorActivity = BaseReplyEditorActivity.this;
            baseReplyEditorActivity.mo59095u5(baseReplyEditorActivity.f62667w, BaseReplyEditorActivity.this.f62668x, BaseReplyEditorActivity.this.f62669y, BaseReplyEditorActivity.this.f62647B, BaseReplyEditorActivity.this.f62664t);
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup != null && selectedGroup.size() > 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(selectedGroup);
                selectedGroup.clear();
                BaseReplyEditorActivity.this.m68064b6(BaseReplyEditorActivity.this.m68050s6(arrayList));
                BaseReplyEditorActivity baseReplyEditorActivity = BaseReplyEditorActivity.this;
                baseReplyEditorActivity.mo59095u5(baseReplyEditorActivity.f62667w, BaseReplyEditorActivity.this.f62668x, BaseReplyEditorActivity.this.f62669y, BaseReplyEditorActivity.this.f62647B, BaseReplyEditorActivity.this.f62664t);
            }
            if (selectedFolder != null && selectedFolder.size() > 0) {
                if (otherGroup == null) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(selectedFolder);
                selectedFolder.clear();
                BaseReplyEditorActivity.this.m68064b6(BaseReplyEditorActivity.this.m68004B6(arrayList2, otherGroup));
                BaseReplyEditorActivity baseReplyEditorActivity2 = BaseReplyEditorActivity.this;
                baseReplyEditorActivity2.mo59095u5(baseReplyEditorActivity2.f62667w, BaseReplyEditorActivity.this.f62668x, BaseReplyEditorActivity.this.f62669y, BaseReplyEditorActivity.this.f62647B, BaseReplyEditorActivity.this.f62664t);
            }
            if (selectedTopic == null || selectedTopic.size() <= 0) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(selectedTopic);
            selectedTopic.clear();
            BaseReplyEditorActivity.this.m68064b6(BaseReplyEditorActivity.this.m68003A6(arrayList3));
            BaseReplyEditorActivity baseReplyEditorActivity3 = BaseReplyEditorActivity.this;
            baseReplyEditorActivity3.mo59095u5(baseReplyEditorActivity3.f62667w, BaseReplyEditorActivity.this.f62668x, BaseReplyEditorActivity.this.f62669y, BaseReplyEditorActivity.this.f62647B, BaseReplyEditorActivity.this.f62664t);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.BaseReplyEditorActivity$l */
    public final class C17465l implements LoaderManager.LoaderCallbacks<TData<ReplyResult>> {

        /* renamed from: a */
        public HashMap<String, String> f62682a;

        /* renamed from: b */
        public HashMap<String, File> f62683b;

        /* renamed from: c */
        public String f62684c;

        /* renamed from: d */
        public List<AtToInfo> f62685d;

        /* renamed from: e */
        public List<Attachment> f62686e;

        public C17465l(HashMap<String, String> fieldsMap, HashMap<String, File> filesMap, String replyText, List<AtToInfo> remindList, List<Attachment> attachments) {
            this.f62682a = fieldsMap;
            this.f62683b = filesMap;
            this.f62684c = replyText;
            this.f62685d = remindList;
            this.f62686e = attachments;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<ReplyResult>> loader, TData<ReplyResult> data) {
            BaseReplyEditorActivity.this.m59086g5();
            BaseReplyEditorActivity.this.f62659o.destroyLoader(65315);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (data != null && data.getErrorCode() == 804032) {
                    BaseReplyEditorActivity.this.m68061T6(errorMsg);
                    return;
                }
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，回复发表失败~~(>_<)~~，请稍后再试";
                }
                BaseReplyEditorActivity.this.m59087h5(errorMsg);
                return;
            }
            BaseReplyEditorActivity.this.f62661q = null;
            if (data.getData() == null || data.getData().getReplyId() == 0) {
                BaseReplyEditorActivity.this.m59087h5("服务器未返回数据");
                return;
            }
            BaseReplyEditorActivity.this.mo59090l5(data.getMsg());
            List<Attachment> list = this.f62686e;
            if (list != null && list.size() == 1) {
                Attachment attachment = this.f62686e.get(0);
                if (attachment.getAttachmentType() == 19 && attachment.getAtt_red_packet() != null) {
                    BaseReplyEditorActivity.this.mo68062W6(attachment.getAtt_red_packet(), data.getData());
                }
            }
            BaseReplyEditorActivity.this.mo68063X6(this.f62686e);
            if (BaseReplyEditorActivity.this.mo59084e5()) {
                BaseReplyEditorActivity.this.m68009E6(data, this.f62684c, this.f62686e);
            } else {
                BaseReplyEditorActivity.this.m68013G6(data, this.f62684c, this.f62685d, this.f62686e);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<ReplyResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65315) {
                args.putSerializable("fieldsMap", this.f62682a);
                args.putSerializable("filesMap", this.f62683b);
                return new DepDataLoader(BaseReplyEditorActivity.this, args, ReplyResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<ReplyResult>> loader) {
        }
    }

    /* renamed from: W6 */
    public abstract void mo68062W6(AttRedPacket attRedPacket, ReplyResult replyResult);

    /* renamed from: X6 */
    public abstract void mo68063X6(List<Attachment> attachments);

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity
    /* renamed from: b5 */
    public void mo59082b5(int operation, String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments) {
        m68021M6(replyText, atContent, atList, selectedImages, attachments);
        if (operation == C8207R.string.attach_note) {
            C18599q.m73207K(this, 65321, 65510, this.f53486e.m66994h());
            return;
        }
        if (operation == C8207R.string.attach_my) {
            m68047n6();
            return;
        }
        if (operation == C8207R.string.attach_qa) {
            m68045k6();
            return;
        }
        if (operation == C8207R.string.attach_live) {
            mo68060P6();
            return;
        }
        if (operation == C8207R.string.attach_sign_in) {
            m68048o6();
            return;
        }
        if (operation == C8207R.string.attach_red_packet) {
            m68046m6();
            return;
        }
        if (operation == C8207R.string.attach_grouplist) {
            m68043i6();
            return;
        }
        if (operation == C8207R.string.attach_wechat) {
            m68044j6();
            return;
        }
        if (operation == C8207R.string.attach_local_file) {
            m68042g6();
            return;
        }
        if (operation == C8207R.string.attach_remind) {
            return;
        }
        if (operation == C8207R.string.attach_voice) {
            m68066p6();
            return;
        }
        if (operation == C8207R.string.attach_examination) {
            return;
        }
        if (operation == C8207R.string.attach_yun_pan) {
            m68007D6();
        } else if (operation == C8207R.string.attach_linker) {
            m68031U6();
        } else if (operation == C8207R.string.attach_location) {
            m68027R6();
        }
    }

    /* renamed from: q6 */
    public abstract String mo68067q6();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A6 */
    public List<Attachment> m68003A6(ArrayList<Topic> selectedTopic) {
        ArrayList arrayList = new ArrayList();
        Iterator<Topic> it = selectedTopic.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51853n(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B6 */
    public List<Attachment> m68004B6(ArrayList<TopicFolder> selectedFolder, List<Group> otherGroup) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C6 */
    public void m68006C6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: D6 */
    private void m68007D6() {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(20);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setResourceFolderSelectable(true);
        cloudSelectRules.setChooseSuKe(1);
        cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C17463j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E6 */
    public void m68009E6(TData<ReplyResult> data, String replyText, List<Attachment> attachments) {
        this.f62660p.delete(this.f62662r);
        this.f62654j.setContent(replyText);
        this.f62654j.setImg_data(data.getData().getImg_data());
        this.f62654j.setUpdateText(data.getData().getUpdateText());
        this.f62654j.setAtTo(data.getData().getAtTo());
        this.f62654j.setAttachment(attachments);
        this.f62654j.setUuid(data.getData().getReplyUuid());
        if (attachments != null && attachments.size() == 1) {
            Attachment attachment = attachments.get(0);
            if (attachment.getAttachmentType() == 19 && attachment.getAtt_red_packet() != null) {
                mo68062W6(attachment.getAtt_red_packet(), data.getData());
            }
        }
        Intent intent = new Intent();
        intent.putExtra("reply", this.f62654j);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: F6 */
    private void m68011F6(Result result) {
        if (result != null) {
            String rawData = result.getRawData();
            if (C26117w.m106865q(rawData)) {
                C6518a.m23606k(this, result.getMessage()).m23623s();
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                m68064b6((ArrayList) C41243d.m166798a().m107936s(jSONObject.optJSONArray("message").toString(), new C17454a().m2969g()));
                mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G6 */
    public void m68013G6(TData<ReplyResult> data, String replyText, List<AtToInfo> remindList, List<Attachment> attachments) {
        this.f62660p.delete(this.f62662r);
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
        topicReply.setUuid(data2.getReplyUuid());
        if (this.f62653i == null) {
            topicReply.setPhoto(AccountManager.m97946E().m97969F().getPic());
            topicReply.setFloor(data2.getFloor());
            topicReply.setCreaterFacility(AccountManager.m97946E().m97969F().getSchoolname());
            topicReply.setAtTo(data2.getAtTo());
        } else {
            topicReply.setAtTo(data2.getAtTo());
            topicReply.setParent_id(this.f62653i.getId());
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

    /* renamed from: K6 */
    private void m68019K6() {
        Bundle bundle = new Bundle();
        bundle.putInt(RemoteMessageConst.INPUT_TYPE, this.f62656l);
        bundle.putInt(C10883e.f36843a, this.f62663s);
        if (mo59084e5()) {
            bundle.putString("hintText", String.format(getString(C8207R.string.topic_reply_note_edit), this.f62654j.getCreater_name()));
            bundle.putString("historyText", this.f62654j.getContent());
            TopicReply topicReply = this.f62654j;
            if (topicReply != null && topicReply.getAttachment() != null) {
                bundle.putParcelableArrayList("attachments", (ArrayList) this.f62654j.getAttachment());
            }
            if (this.f62653i == null) {
                bundle.putInt("imageMaxCount", 9);
                bundle.putBoolean("isFromMain", true);
            } else {
                bundle.putInt("imageMaxCount", 9);
            }
            List<TopicImage> img_data = this.f62654j.getImg_data();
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
            if (this.f62653i == null) {
                bundle.putString("hintText", mo68069x6());
                bundle.putInt("imageMaxCount", 9);
                bundle.putBoolean("isFromMain", true);
            } else {
                bundle.putString("hintText", getString(C8207R.string.topiclist_code_Reply) + this.f62653i.getCreater_name());
                bundle.putInt("imageMaxCount", 9);
            }
            m68022N6(bundle);
        }
        bundle.putInt("canChooseOriginalImg", this.f62649D);
        m59093s5(bundle);
    }

    /* renamed from: M6 */
    private void m68021M6(String text, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments) {
        this.f62667w = text;
        this.f62668x = atContent;
        if (selectedImages != null && !selectedImages.isEmpty()) {
            this.f62647B.clear();
            this.f62647B.addAll(selectedImages);
        }
        if (attachments != null && !attachments.isEmpty()) {
            this.f62664t.clear();
            this.f62664t.addAll(attachments);
        }
        if (atList == null || atList.isEmpty()) {
            return;
        }
        atList.clear();
        this.f62669y = atList;
    }

    /* renamed from: N6 */
    private void m68022N6(Bundle args) {
        Map<String, String> mapM54417h;
        if (C26117w.m106867s(this.f62662r) || (mapM54417h = this.f62660p.m54417h(this.f62662r)) == null) {
            return;
        }
        args.putString("historyText", mapM54417h.get("replyContent"));
        String str = mapM54417h.get("images");
        if (C26117w.m106865q(str)) {
            return;
        }
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            List<String> list = (List) C41243d.m166798a().m107936s(str, new C17456c().m2969g());
            if (list == null || list.isEmpty()) {
                return;
            }
            for (String str2 : list) {
                if (!C26117w.m106865q(str2)) {
                    AlbumItem albumItem = new AlbumItem();
                    if (C26117w.m106871w(str2)) {
                        albumItem.setFromServer(true);
                        albumItem.setMediaUrl(str2);
                    } else {
                        albumItem.setMediaPath(str2);
                    }
                    arrayList.add(albumItem);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            args.putParcelableArrayList("historyImages", arrayList);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q6 */
    public void m68025Q6() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(this, (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, 65518);
    }

    /* renamed from: R6 */
    private void m68027R6() {
        startActivityForResult(new Intent(this, (Class<?>) MyLocationMapActivity.class), 65521);
    }

    /* renamed from: S6 */
    private void m68028S6() {
        CustomerDialog customerDialog = this.f62650E;
        if (customerDialog == null || !customerDialog.isShowing()) {
            CustomerDialog customerDialog2 = new CustomerDialog(this);
            customerDialog2.m24858C("亲，您真的要放弃此次编辑吗？");
            customerDialog2.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC17459f());
            customerDialog2.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC17460g());
            customerDialog2.show();
        }
    }

    /* renamed from: U6 */
    private void m68031U6() {
        startActivityForResult(new Intent(this, (Class<?>) NoteLinkerActivity.class), 65522);
    }

    /* renamed from: V6 */
    private void m68033V6() {
        startFragmentForResult(new Intent(this, (Class<?>) RecordVoiceFragment.class), 65441);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a6 */
    public void m68039a6(HashMap<String, String> fieldsMap, List<Attachment> attachments) throws UnsupportedEncodingException {
        if (attachments == null || attachments.size() == 0) {
            return;
        }
        fieldsMap.put("attachment", C41243d.m166798a().m107913D(attachments));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d6 */
    public void m68040d6(HashMap<String, String> fieldsMap, String text, String atContent) {
        if (text == null) {
            text = "";
        }
        fieldsMap.put("content", text);
        if (!C26117w.m106865q(atContent)) {
            fieldsMap.put("atTo", atContent);
        }
        if (C26117w.m106865q(this.f62657m)) {
            return;
        }
        fieldsMap.put("flagInfo", this.f62657m);
    }

    /* renamed from: e6 */
    private void m68041e6(Attachment attachmentVoice) {
        this.f53486e.m66988b(attachmentVoice, new C17455b());
        if (attachmentVoice == null) {
            return;
        }
        m68064b6(this.f53486e.m66991e());
        this.f53486e.m66990d();
    }

    /* renamed from: g6 */
    private void m68042g6() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this, m68051t6());
        c40279a.m163576z(this.f62648C);
        c40279a.m163574x(new C17462i());
    }

    /* renamed from: j6 */
    private void m68044j6() {
        Intent intent = new Intent(this, (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36879s);
        intent.putExtra("choiceModel", true);
        startActivityForResult(intent, 65515);
    }

    /* renamed from: k6 */
    private void m68045k6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86611B0(this, 6));
        webViewerParams.setPostFields(m68068w6());
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    /* renamed from: m6 */
    private void m68046m6() {
        Intent intent = new Intent(this, (Class<?>) CreateRedPacketFragment.class);
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("3");
        intent.putExtra("attachs", redPaperParam);
        intent.putExtra(C10883e.f36843a, C10883e.f36853f);
        startFragmentForResult(intent, 65513);
    }

    /* renamed from: o6 */
    private void m68048o6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86671F0(this, 5));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m68068w6());
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65512);
    }

    /* renamed from: r6 */
    private List<Attachment> m68049r6(ArrayList<ConversationInfo> selectedItems) {
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationInfo> it = selectedItems.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51850k(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s6 */
    public List<Attachment> m68050s6(ArrayList<Group> selectedGroups) {
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = selectedGroups.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51852m(it.next()));
        }
        return arrayList;
    }

    /* renamed from: t6 */
    private List<String> m68051t6() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* renamed from: u6 */
    private List<Attachment> m68052u6(List<Note> listNote) {
        ArrayList arrayList = new ArrayList();
        Iterator<Note> it = listNote.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51837a(this, it.next(), AccountManager.m97946E().m97969F()));
        }
        return arrayList;
    }

    /* renamed from: v6 */
    private List<Attachment> m68053v6(List<NoteBook> listNoteBook) {
        ArrayList arrayList = new ArrayList();
        Iterator<NoteBook> it = listNoteBook.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51855p(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z6 */
    public List<Attachment> m68058z6(List<Resource> listSelected) {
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

    /* renamed from: L6 */
    public boolean mo68059L6(Bundle params) {
        this.f62656l = params.getInt(RemoteMessageConst.INPUT_TYPE);
        this.f62653i = (TopicReply) params.getParcelable("parentReply");
        this.f62654j = (TopicReply) params.getParcelable("editReply");
        this.f62655k = params.getInt("resultImageWidth");
        this.f62657m = params.getString("flagInfo");
        this.f62649D = params.getInt("canChooseOriginalImg");
        return true;
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity
    /* renamed from: e5 */
    public boolean mo59084e5() {
        return this.f62654j != null;
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        ArrayList<CloudDiskFile1> arrayListM39480g;
        if (message == null || (arrayListM39480g = C10355f0.m39480g(message.getString("value"), AccountManager.m97946E().m97969F())) == null) {
            return super.onReceiveMessage(what, message);
        }
        m68064b6(C10355f0.m39484i(arrayListM39480g));
        mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
        return true;
    }

    /* renamed from: w6 */
    public HashMap<String, String> m68068w6() {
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

    /* renamed from: x6 */
    public String mo68069x6() {
        return getString(C8207R.string.reply_note_hint);
    }

    /* renamed from: y6 */
    public String mo68070y6() {
        return getString(C8207R.string.something_xuexitong_notice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H6 */
    public void m68015H6(int id2, Result result) {
        if (id2 != 60929) {
            return;
        }
        m68011F6(result);
    }

    /* renamed from: Y6 */
    private void m68037Y6() {
        String strM61442h = C15916q.m61442h();
        this.f62665u = new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()) + C19747o.f72588d;
        File file = new File(strM61442h, this.f62665u);
        this.f62666v = file;
        if (!file.getParentFile().exists()) {
            this.f62666v.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(this, C0112b.m560a() + ".appFileProvider", this.f62666v);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 65508);
    }

    /* renamed from: i6 */
    private void m68043i6() {
        C14123t.m54263b().m54276n(this.f62652G);
        C14123t.m54264f(this);
    }

    /* renamed from: n6 */
    private void m68047n6() {
        Intent intentM84911qa = ResourceSelectorFragment.m84911qa(this);
        if (intentM84911qa != null) {
            startActivityForResult(intentM84911qa, 65511);
        }
        C21592x.m85366d().m85374i(this.f62651F);
    }

    /* renamed from: T6 */
    public final void m68061T6(String errorMsg) {
        if (!C26119y.m106919e0(this)) {
            CustomerDialog customerDialog = this.f62650E;
            if (customerDialog != null && customerDialog.isShowing()) {
                return;
            }
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "暂无权限，请先绑定单位后重试";
            }
            CustomerDialog customerDialog2 = new CustomerDialog(this);
            this.f62650E = customerDialog2;
            customerDialog2.m24858C(errorMsg).m24864I(getString(C8207R.string.notice_cancel), null).m24869N(getString(C8207R.string.notice_to_bind), new DialogInterfaceOnClickListenerC17458e());
            this.f62650E.show();
            m59088i5();
        }
    }

    /* renamed from: b6 */
    public void m68064b6(List<Attachment> attachment) {
        Iterator<Attachment> it = attachment.iterator();
        while (it.hasNext()) {
            Attachment next = it.next();
            Iterator<Attachment> it2 = this.f62664t.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (it2.next().compareTo(next)) {
                    it.remove();
                    break;
                }
            }
        }
        this.f62664t.addAll(attachment);
    }

    /* renamed from: c6 */
    public final void m68065c6(HashMap<String, String> fieldsMap, HashMap<String, File> filesMap, List<AlbumItem> selectedImages) throws Throwable {
        String mediaPath;
        String str = "";
        for (AlbumItem albumItem : selectedImages) {
            if (albumItem.isFromServer()) {
                str = str + albumItem.getMediaUrl() + ";";
            } else {
                File file = new File(albumItem.getMediaPath());
                if (!albumItem.isUploadOriginal() && file.length() > 204800) {
                    mediaPath = C41244e.m166807i(this, albumItem.getMediaPath());
                } else {
                    mediaPath = albumItem.getMediaPath();
                }
                if (!C26117w.m106865q(mediaPath) && new File(mediaPath).exists()) {
                    filesMap.put("files", new File(mediaPath));
                }
            }
        }
        if (mo59084e5()) {
            fieldsMap.put("files_url", str);
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity
    /* renamed from: f5 */
    public void mo59085f5(String replyText, List<AlbumItem> images) {
        if (!mo59084e5()) {
            m59091n5();
            return;
        }
        if (!C26117w.m106852d(replyText, this.f62654j.getContent())) {
            m68028S6();
        } else if (!m59083c5(images, m59096v5(this.f62654j.getImg_data()))) {
            m68028S6();
        } else {
            m59091n5();
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity
    /* renamed from: l5 */
    public void mo59090l5(String msg) {
        super.mo59090l5(msg);
        if (!mo59084e5()) {
            this.f62660p.delete(this.f62662r);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        ArrayList parcelableArrayListExtra2;
        Parcelable[] parcelableArrayExtra;
        ArrayList<ConversationInfo> parcelableArrayListExtra3;
        Attachment attachment;
        List<Attachment> parcelableArrayListExtra4;
        Attachment attachment2;
        boolean z11;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        List list;
        super.onActivityResult(requestCode, resultCode, data);
        boolean z12 = true;
        if (requestCode == 65508) {
            if (resultCode == -1) {
                AlbumItem albumItem = new AlbumItem();
                albumItem.setMediaPath(this.f62666v.getPath());
                this.f62647B.add(albumItem);
                this.f62670z++;
                mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
                return;
            }
            return;
        }
        if (requestCode == 65509) {
            if (resultCode == -1 && (list = (List) data.getSerializableExtra(C41240a.f149751n)) != null) {
                this.f62647B.addAll(list);
                this.f62670z = this.f62647B.size();
                mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
                return;
            }
            return;
        }
        if (requestCode == 65510) {
            if (resultCode == -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (data == null) {
                z12 = false;
            }
            if (z11 & z12) {
                String stringExtra = data.getStringExtra("_note_data_holder_id");
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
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
                    m68064b6(arrayList2);
                    mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65321 && data != null) {
            if (resultCode == -1 && (attachment2 = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(attachment2);
                m68064b6(arrayList3);
                mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
                return;
            }
            return;
        }
        if (requestCode == 65512) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra4 = data.getParcelableArrayListExtra("attachmentList")) != null) {
                m68064b6(parcelableArrayListExtra4);
                mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
                return;
            }
            return;
        }
        if (requestCode == 65513) {
            if (resultCode == -1 && data != null && (attachment = (Attachment) data.getParcelableExtra("attachment")) != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(attachment);
                m68064b6(arrayList4);
                mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
                return;
            }
            return;
        }
        if (requestCode == 65515) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems")) != null) {
                m68064b6(m68049r6(parcelableArrayListExtra3));
                mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
                return;
            }
            return;
        }
        if (requestCode != 65440) {
            if (requestCode == 65441) {
                if (resultCode == -1 && data != null) {
                    m68041e6((Attachment) data.getParcelableExtra("attachment"));
                    mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
                    return;
                }
                return;
            }
            if (requestCode == 65518) {
                if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                    CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                    ArrayList arrayList5 = new ArrayList();
                    for (CxFile cxFile : cxFileArr) {
                        arrayList5.add(cxFile.uri());
                    }
                    UploadParams uploadParams = new UploadParams();
                    uploadParams.setDestination("/Upload-Files");
                    uploadParams.setMode(2);
                    startActivityForResult(C10363n.m39540a(this, arrayList5, uploadParams), 65519);
                    return;
                }
                return;
            }
            if (requestCode == 65519) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra2 = data.getParcelableArrayListExtra("data")) != null && !parcelableArrayListExtra2.isEmpty()) {
                    m68064b6(C10355f0.m39484i(parcelableArrayListExtra2));
                    mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
                    return;
                }
                return;
            }
            if (requestCode == 65521) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra.isEmpty()) {
                    m68064b6(parcelableArrayListExtra);
                    mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
                    return;
                }
                return;
            }
            if (requestCode == 65522 && resultCode == -1 && data != null) {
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
                m68064b6(arrayList6);
                mo59095u5(this.f62667w, this.f62668x, this.f62669y, this.f62647B, this.f62664t);
            }
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity, com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f62659o = getSupportLoaderManager();
        if (!mo68059L6(getIntent().getBundleExtra("args"))) {
            return;
        }
        this.f62648C = findViewById(C8207R.id.container);
        this.f62660p = C14146h.m54415i(this, AccountManager.m97946E().m97969F().getUid());
        m68019K6();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C14123t.m54263b().m54274l();
        super.onDestroy();
    }

    /* renamed from: p6 */
    public void m68066p6() {
        m68033V6();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity
    /* renamed from: q5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo59092q5(String replyText, String atContent, List<AlbumItem> selectedImages) {
        String strM107913D;
        if (!mo59084e5() && !C26117w.m106867s(this.f62662r)) {
            if (C26117w.m106865q(replyText) && selectedImages.isEmpty()) {
                this.f62660p.delete(this.f62662r);
                return;
            }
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
            this.f62660p.m54421m(this.f62662r, replyText, atContent, strM107913D);
        }
    }

    @Override // com.chaoxing.mobile.group.p230ui.ReplyEditorActivity
    /* renamed from: u5 */
    public void mo59095u5(final String replyText, final String atContent, final List<AtToInfo> atList, final List<AlbumItem> selectedImages, final List<Attachment> attachments) {
        m59089j5();
        this.f62659o.destroyLoader(65315);
        new Thread(new RunnableC17457d(selectedImages, replyText, atContent, attachments, atList)).start();
    }

    /* renamed from: P6 */
    public void mo68060P6() {
    }
}
