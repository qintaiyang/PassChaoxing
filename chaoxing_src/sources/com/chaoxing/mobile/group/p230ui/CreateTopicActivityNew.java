package com.chaoxing.mobile.group.p230ui;

import ai.C0148a;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.ChapterDiscuss;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.libhtmleditor.manager.C7688e;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13447k;
import com.chaoxing.mobile.forward.DestinationInfo4Group;
import com.chaoxing.mobile.forward.FormParams4Group;
import com.chaoxing.mobile.forward.ForwardParams;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceCircle;
import com.chaoxing.mobile.forward.SourceInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.TopicEditResult;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicHistory;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.mobile.group.dao.C14150l;
import com.chaoxing.mobile.group.topic.C14531c;
import com.chaoxing.mobile.group.viewmodel.GroupModel;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.note.bean.ListTagInfo;
import com.chaoxing.mobile.note.bean.TagsHeadInfo;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.redpaper.C20770b;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.mine.MyInfoEditActivity;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import jm.C35164d;
import md.AbstractC37734d;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1017vh.C40747j;
import p1017vh.C40748k;
import p1017vh.C40749l;
import p1017vh.C40753p;
import p1063wv.C41243d;
import p899qv.C39327a;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreateTopicActivityNew extends BaseActivity {

    /* renamed from: W0 */
    public static final int f51306W0 = 61217;

    /* renamed from: X0 */
    public static final int f51307X0 = 65320;

    /* renamed from: Y0 */
    public static final int f51308Y0 = 65321;

    /* renamed from: Z0 */
    public static final int f51309Z0 = 65328;

    /* renamed from: a1 */
    public static final String f51310a1 = "args";

    /* renamed from: b1 */
    public static final String f51311b1 = "groupInfo";

    /* renamed from: c1 */
    public static final String f51312c1 = "groupId";

    /* renamed from: d1 */
    public static final String f51313d1 = "groupBBSId";

    /* renamed from: e1 */
    public static final String f51314e1 = "topicId";

    /* renamed from: f1 */
    public static final String f51315f1 = "uuid";

    /* renamed from: g1 */
    public static final String f51316g1 = "topic";

    /* renamed from: h1 */
    public static final String f51317h1 = "folder";

    /* renamed from: i1 */
    public static final String f51318i1 = "courseGroupClassInfo";

    /* renamed from: j1 */
    public static final String f51319j1 = "classItemsList";

    /* renamed from: k1 */
    public static final String f51320k1 = "from";

    /* renamed from: l1 */
    public static final String f51321l1 = "forwardText";

    /* renamed from: m1 */
    public static final String f51322m1 = "chapterDiscuss";

    /* renamed from: n1 */
    public static final int f51323n1 = 61221;

    /* renamed from: o1 */
    public static final int f51324o1 = 65298;

    /* renamed from: p1 */
    public static final int f51325p1 = 28931;

    /* renamed from: q1 */
    public static final int f51326q1 = 4065;

    /* renamed from: A */
    public C13447k f51327A;

    /* renamed from: C */
    public C15932u f51329C;

    /* renamed from: D */
    public Attachment f51331D;

    /* renamed from: E */
    public String f51332E;

    /* renamed from: F */
    public ChapterDiscuss f51333F;

    /* renamed from: G */
    public ViewOnClickListenerC18493b0 f51334G;

    /* renamed from: H */
    public String f51335H;

    /* renamed from: J */
    public String f51337J;

    /* renamed from: K */
    public String f51338K;

    /* renamed from: L */
    public String f51339L;

    /* renamed from: M */
    public Attachment f51340M;

    /* renamed from: N */
    public TopicHistory f51341N;

    /* renamed from: O */
    public String f51342O;

    /* renamed from: P */
    public List<TopicTagsInfo> f51343P;

    /* renamed from: Q */
    public String f51345Q;

    /* renamed from: R */
    public boolean f51346R;

    /* renamed from: S */
    public long f51347S;

    /* renamed from: T */
    public int f51348T;

    /* renamed from: U */
    public int f51349U;

    /* renamed from: V */
    public int f51350V;

    /* renamed from: V0 */
    public Timer f51351V0;

    /* renamed from: W */
    public int f51352W;

    /* renamed from: Y */
    public int f51354Y;

    /* renamed from: Z */
    public int f51355Z;

    /* renamed from: a */
    public Bundle f51356a;

    /* renamed from: a0 */
    public int f51357a0;

    /* renamed from: b */
    public Group f51358b;

    /* renamed from: b0 */
    public String f51359b0;

    /* renamed from: c */
    public TopicTagsInfo f51360c;

    /* renamed from: c0 */
    public CustomerDialog f51361c0;

    /* renamed from: e */
    public int f51363e;

    /* renamed from: f */
    public TopicFolder f51364f;

    /* renamed from: g */
    public CourseGroupClassItem f51365g;

    /* renamed from: h */
    public ArrayList<CourseGroupClassItem> f51366h;

    /* renamed from: j */
    public CToolbar f51368j;

    /* renamed from: k */
    public CommonHtmlEditorFragment f51369k;

    /* renamed from: m */
    public C14150l f51371m;

    /* renamed from: q */
    public TopicDetailViewModel f51375q;

    /* renamed from: r */
    public TextView f51376r;

    /* renamed from: s */
    public ActionView f51377s;

    /* renamed from: t */
    public AppCompatTextView f51378t;

    /* renamed from: u */
    public View f51379u;

    /* renamed from: v */
    public ForwardParams f51380v;

    /* renamed from: x */
    public String f51382x;

    /* renamed from: y */
    public GroupModel f51383y;

    /* renamed from: z */
    public String f51384z;

    /* renamed from: d */
    public Topic f51362d = null;

    /* renamed from: i */
    public String f51367i = null;

    /* renamed from: l */
    public Handler f51370l = new Handler(Looper.getMainLooper());

    /* renamed from: n */
    public int[] f51372n = null;

    /* renamed from: o */
    public ArrayList<ForwardPictureInfo> f51373o = null;

    /* renamed from: p */
    public boolean f51374p = false;

    /* renamed from: w */
    public ArrayList<Group> f51381w = new ArrayList<>();

    /* renamed from: B */
    public Map<String, String> f51328B = new HashMap();

    /* renamed from: I */
    public String f51336I = "";

    /* renamed from: X */
    public int f51353X = 1;

    /* renamed from: C0 */
    public boolean f51330C0 = false;

    /* renamed from: P0 */
    public CToolbar.InterfaceC8173c f51344P0 = new C14795f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$a */
    public class C14790a extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ EditorData f51385b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ StringBuilder val$stb_uids;

            public a(final StringBuilder val$stb_uids) {
                this.val$stb_uids = val$stb_uids;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C14790a c14790a = C14790a.this;
                CreateTopicActivityNew.this.m57182y7(c14790a.f51385b, this.val$stb_uids.toString());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14790a(final EditorData val$editorData) {
            this.f51385b = val$editorData;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            StringBuilder sb2 = new StringBuilder();
            if (!TextUtils.isEmpty(result)) {
                try {
                    C6335d.m22919d().mo22909i("LabelInfo", "--------getLabelEditData--------" + result);
                    JSONArray jSONArray = new JSONArray(result);
                    if (jSONArray.length() > 0) {
                        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                            sb2.append(jSONArray.optString(i11) + ",");
                        }
                    }
                    if (!TextUtils.isEmpty(sb2.toString()) && TextUtils.equals(sb2.substring(sb2.length() - 1, sb2.length()), ",")) {
                        sb2.deleteCharAt(sb2.length() - 1);
                    }
                } catch (Exception unused) {
                }
            }
            CreateTopicActivityNew.this.f51370l.post(new a(sb2));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$b */
    public class C14791b implements C7684a.d {

        /* renamed from: a */
        public final /* synthetic */ HashMap f51387a;

        /* renamed from: b */
        public final /* synthetic */ EditorData f51388b;

        public C14791b(final HashMap val$paramMap, final EditorData val$editorData) {
            this.f51387a = val$paramMap;
            this.f51388b = val$editorData;
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.d
        /* renamed from: a */
        public void mo29111a(String content, List<String> imageList) {
            this.f51387a.put("rtf_content", content + "");
            if (imageList.size() > 50) {
                CreateTopicActivityNew.this.m57174r7(8);
                CreateTopicActivityNew.this.m57160e7(true);
                C6518a.m23606k(CreateTopicActivityNew.this, "一次最多上传50张图片").m23623s();
            } else {
                if (imageList.size() > 0) {
                    this.f51387a.put("files_url", CreateTopicActivityNew.this.m57169n6(imageList));
                } else {
                    this.f51387a.put("files_url", "");
                }
                CreateTopicActivityNew.this.m57143E7(this.f51387a, this.f51388b);
            }
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.d
        /* renamed from: b */
        public void mo29112b() {
            CreateTopicActivityNew.this.m57174r7(8);
            CreateTopicActivityNew.this.m57160e7(true);
            C6518a.m23606k(CreateTopicActivityNew.this, "转换失败").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$c */
    public class C14792c implements Observer<TData<TopicEditResult>> {

        /* renamed from: a */
        public final /* synthetic */ EditorData f51390a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ TData val$topicEditResultTData;

            public a(final TData val$topicEditResultTData) {
                this.val$topicEditResultTData = val$topicEditResultTData;
            }

            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateTopicActivityNew.this.m57174r7(8);
                C40753p c40753p = new C40753p();
                c40753p.m165603f("all");
                if (CreateTopicActivityNew.this.f51360c != null) {
                    c40753p.m165604g(CreateTopicActivityNew.this.f51360c.getUuid());
                } else {
                    c40753p.m165604g("-1");
                }
                EventBus.getDefault().post(c40753p);
                if (this.val$topicEditResultTData.getData() != null) {
                    C14792c c14792c = C14792c.this;
                    CreateTopicActivityNew.this.m57166k7(c14792c.f51390a, ((TopicEditResult) this.val$topicEditResultTData.getData()).getTopicId());
                }
                if (CreateTopicActivityNew.this.f51363e == C10883e.f36861j) {
                    CreateTopicActivityNew createTopicActivityNew = CreateTopicActivityNew.this;
                    C6518a.m23606k(createTopicActivityNew, createTopicActivityNew.getString(C8207R.string.forward_successful)).m23623s();
                    String msg = this.val$topicEditResultTData.getMsg();
                    if (C26117w.m106865q(msg)) {
                        msg = CreateTopicActivityNew.this.getString(C8207R.string.forward_successful);
                    }
                    if (CreateTopicActivityNew.this.f51365g != null) {
                        CreateTopicActivityNew.this.f51358b.setCourseTag(CreateTopicActivityNew.this.f51365g);
                    }
                    C15932u c15932u = CreateTopicActivityNew.this.f51329C;
                    CreateTopicActivityNew createTopicActivityNew2 = CreateTopicActivityNew.this;
                    c15932u.m61535c(createTopicActivityNew2, createTopicActivityNew2.f51358b);
                    if (this.val$topicEditResultTData.getData() != null) {
                        EventBus.getDefault().post(new C40749l(((TopicEditResult) this.val$topicEditResultTData.getData()).getTopicId(), C14792c.this.f51390a.getId()));
                    }
                    Intent intent = new Intent();
                    intent.putExtra("success", msg);
                    CreateTopicActivityNew.this.setResult(-1, intent);
                } else {
                    C6518a.m23606k(CreateTopicActivityNew.this, this.val$topicEditResultTData.getMsg() + "").m23623s();
                }
                if (CreateTopicActivityNew.this.f51363e == C10883e.f36862j0) {
                    CreateTopicActivityNew.this.setResult(80);
                }
                C14792c c14792c2 = C14792c.this;
                CreateTopicActivityNew.this.m57172p6(c14792c2.f51390a.getId());
                CreateTopicActivityNew.this.finish();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14792c(final EditorData val$editorData) {
            this.f51390a = val$editorData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicEditResult> topicEditResultTData) {
            String errorMsg;
            if (topicEditResultTData.getResult() != 1) {
                CreateTopicActivityNew.this.m57174r7(8);
                if (!C26117w.m106867s(topicEditResultTData.getErrorMsg())) {
                    errorMsg = topicEditResultTData.getErrorMsg();
                } else {
                    errorMsg = "";
                }
                if (topicEditResultTData.getErrorCode() == 804032) {
                    CreateTopicActivityNew.this.m57129u7(errorMsg);
                    return;
                } else {
                    C6518a.m23606k(CreateTopicActivityNew.this, topicEditResultTData.getErrorMsg()).m23623s();
                    return;
                }
            }
            CreateTopicActivityNew.this.f51370l.postDelayed(new a(topicEditResultTData), 1000L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$d */
    public class C14793d implements Observer<TData<TopicEditResult>> {

        /* renamed from: a */
        public final /* synthetic */ EditorData f51392a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ TData val$topicEditResultTData;

            public a(final TData val$topicEditResultTData) {
                this.val$topicEditResultTData = val$topicEditResultTData;
            }

            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateTopicActivityNew.this.m57174r7(8);
                C14793d c14793d = C14793d.this;
                CreateTopicActivityNew.this.m57172p6(c14793d.f51392a.getId());
                if (CreateTopicActivityNew.this.f51363e == C10883e.f36892y0) {
                    Intent intent = new Intent();
                    TData tData = this.val$topicEditResultTData;
                    if (tData != null && !TextUtils.isEmpty(tData.getMsg())) {
                        intent.putExtra("success", this.val$topicEditResultTData.getMsg());
                    } else {
                        intent.putExtra("success", "");
                    }
                    CreateTopicActivityNew.this.setResult(-1, intent);
                } else {
                    if (this.val$topicEditResultTData.getData() != null) {
                        C14793d c14793d2 = C14793d.this;
                        CreateTopicActivityNew.this.m57166k7(c14793d2.f51392a, ((TopicEditResult) this.val$topicEditResultTData.getData()).getTopicId());
                    }
                    EventBus.getDefault().post(new C40747j(0));
                    C40753p c40753p = new C40753p();
                    c40753p.m165603f("all");
                    if (CreateTopicActivityNew.this.f51360c != null) {
                        c40753p.m165604g(CreateTopicActivityNew.this.f51360c.getUuid());
                    } else {
                        c40753p.m165604g("-1");
                    }
                    EventBus.getDefault().post(c40753p);
                }
                C6518a.m23606k(CreateTopicActivityNew.this, this.val$topicEditResultTData.getMsg() + "").m23623s();
                CreateTopicActivityNew.this.finish();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14793d(final EditorData val$editorData) {
            this.f51392a = val$editorData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicEditResult> topicEditResultTData) {
            String errorMsg;
            if (topicEditResultTData.getResult() != 1) {
                CreateTopicActivityNew.this.m57174r7(8);
                if (!C26117w.m106867s(topicEditResultTData.getErrorMsg())) {
                    errorMsg = topicEditResultTData.getErrorMsg();
                } else {
                    errorMsg = "";
                }
                if (topicEditResultTData.getErrorCode() == 804032) {
                    CreateTopicActivityNew.this.m57129u7(errorMsg);
                    return;
                } else {
                    C6518a.m23606k(CreateTopicActivityNew.this, topicEditResultTData.getErrorMsg()).m23623s();
                    return;
                }
            }
            CreateTopicActivityNew.this.f51370l.postDelayed(new a(topicEditResultTData), 1000L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$e */
    public class DialogInterfaceOnClickListenerC14794e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14794e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateTopicActivityNew.this.startActivity(new Intent(CreateTopicActivityNew.this, (Class<?>) MyInfoEditActivity.class));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$f */
    public class C14795f implements CToolbar.InterfaceC8173c {
        public C14795f() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CreateTopicActivityNew.this.f51368j.getLeftAction()) {
                CreateTopicActivityNew.this.onBackPressed();
            } else if (actionView == CreateTopicActivityNew.this.f51377s) {
                CreateTopicActivityNew.this.m57161f7(1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$g */
    public class C14796g implements C7684a.d {

        /* renamed from: a */
        public final /* synthetic */ FormParams4Group f51396a;

        public C14796g(final FormParams4Group val$params) {
            this.f51396a = val$params;
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.d
        /* renamed from: b */
        public void mo29112b() {
            C6518a.m23605j(CreateTopicActivityNew.this, C8207R.string.image_convert_failed_toast).m23617m(1).m23623s();
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.d
        /* renamed from: a */
        public void mo29111a(String content, List<String> imageList) throws Throwable {
            if (imageList.size() > 0) {
                this.f51396a.setFiles_url(CreateTopicActivityNew.this.m57169n6(imageList));
            }
            CreateTopicActivityNew.this.f51327A.m51806c(this.f51396a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$h */
    public class DialogInterfaceOnClickListenerC14797h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f51398a;

        public DialogInterfaceOnClickListenerC14797h(final CustomerDialog val$cd) {
            this.f51398a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f51398a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$i */
    public class DialogInterfaceOnClickListenerC14798i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f51400a;

        /* renamed from: b */
        public final /* synthetic */ String f51401b;

        public DialogInterfaceOnClickListenerC14798i(final CustomerDialog val$cd, final String val$uuid) {
            this.f51400a = val$cd;
            this.f51401b = val$uuid;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException {
            this.f51400a.dismiss();
            CreateTopicActivityNew.this.m57172p6(this.f51401b);
            EventBus.getDefault().post(new C40753p("Topic_Draft"));
            CreateTopicActivityNew.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$j */
    public class C14799j implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ EditorData f51403a;

        public C14799j(final EditorData val$editorData) {
            this.f51403a = val$editorData;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
            if (CreateTopicActivityNew.this.f51334G == null || !CreateTopicActivityNew.this.f51334G.isShowing()) {
                return;
            }
            CreateTopicActivityNew.this.f51334G.dismiss();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            Timer timer = CreateTopicActivityNew.this.f51351V0;
            if (timer != null) {
                timer.cancel();
            }
            CreateTopicActivityNew.this.m57162g7(this.f51403a, false);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() throws InterruptedException {
            CreateTopicActivityNew.this.m57172p6(this.f51403a.getId());
            if (CreateTopicActivityNew.this.f51363e == C10883e.f36862j0 && CreateTopicActivityNew.this.f51341N != null) {
                CreateTopicActivityNew.this.f51371m.m54461B(CreateTopicActivityNew.this.f51341N);
            }
            CreateTopicActivityNew.this.finish();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$k */
    public class C14800k implements Observer<C32518b<TData<Group>>> {
        public C14800k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Group>> apiResponse) {
            TData<Group> tData;
            if (apiResponse.m132376g() && (tData = apiResponse.f125855c) != null) {
                if (tData.getResult() == 1) {
                    Group data = apiResponse.f125855c.getData();
                    if (data == null) {
                        CreateTopicActivityNew.this.finish();
                    }
                    CreateTopicActivityNew.this.f51358b = data;
                    CreateTopicActivityNew.this.f51356a.putParcelable(CreateTopicActivityNew.f51311b1, CreateTopicActivityNew.this.f51358b);
                    CreateTopicActivityNew.this.m57151R6();
                    return;
                }
                CreateTopicActivityNew.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$l */
    public class C14801l extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateTopicActivityNew.this.m57161f7(2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14801l() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            CreateTopicActivityNew.this.f51370l.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$m */
    public class C14802m extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ TopicHistory f51406b;

        /* renamed from: c */
        public final /* synthetic */ boolean f51407c;

        /* renamed from: d */
        public final /* synthetic */ EditorData f51408d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$m$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONArray val$jsonArray;

            public a(final JSONArray val$jsonArray) {
                this.val$jsonArray = val$jsonArray;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C14802m c14802m = C14802m.this;
                CreateTopicActivityNew.this.m57180x6(this.val$jsonArray, c14802m.f51406b, c14802m.f51407c, c14802m.f51408d);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14802m(final TopicHistory val$history, final boolean val$isAutoSave, final EditorData val$editorData) {
            this.f51406b = val$history;
            this.f51407c = val$isAutoSave;
            this.f51408d = val$editorData;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (!TextUtils.isEmpty(result)) {
                try {
                    C6335d.m22919d().mo22909i("LabelInfo", "--------getLabelEditData--------" + result);
                    CreateTopicActivityNew.this.f51370l.post(new a(new JSONArray(result)));
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$n */
    public class C14803n implements C13447k.b {
        public C14803n() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x003e  */
        @Override // com.chaoxing.mobile.forward.C13447k.b
        /* renamed from: W0 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo51705W0(Result result) {
            CreateTopicActivityNew.this.m57174r7(8);
            GroupManager.m53092I(CreateTopicActivityNew.this).m53126W();
            if (!CreateTopicActivityNew.this.f51381w.isEmpty()) {
                CreateTopicActivityNew createTopicActivityNew = CreateTopicActivityNew.this;
                if (createTopicActivityNew.m57152S6((Group) createTopicActivityNew.f51381w.get(0))) {
                    C15932u c15932u = new C15932u();
                    CreateTopicActivityNew createTopicActivityNew2 = CreateTopicActivityNew.this;
                    c15932u.m61534b(createTopicActivityNew2, createTopicActivityNew2.f51381w);
                } else {
                    C15932u c15932u2 = new C15932u();
                    CreateTopicActivityNew createTopicActivityNew3 = CreateTopicActivityNew.this;
                    c15932u2.m61536d(createTopicActivityNew3, createTopicActivityNew3.f51381w);
                }
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(result.getRawData()).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.optLong("id");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            String message = result.getMessage();
            if (C26117w.m106865q(message)) {
                message = CreateTopicActivityNew.this.getString(C8207R.string.forward_successful);
            }
            Intent intent = new Intent();
            intent.putExtra("success", message);
            CreateTopicActivityNew.this.setResult(-1, intent);
            CreateTopicActivityNew.this.finish();
        }

        @Override // com.chaoxing.mobile.forward.C13447k.b
        /* renamed from: V3 */
        public void mo51704V3(Result result) {
            String message = result.getMessage();
            if (C26117w.m106865q(message)) {
                message = "发表失败";
            }
            C6518a.m23606k(CreateTopicActivityNew.this, message).m23623s();
        }

        @Override // com.chaoxing.mobile.forward.C13447k.b
        /* renamed from: F2 */
        public void mo51693F2() {
        }

        @Override // com.chaoxing.mobile.forward.C13447k.b
        /* renamed from: q2 */
        public void mo51706q2() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$o */
    public class C14804o extends AbstractC37734d {
        public C14804o() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String result) {
            if (!TextUtils.isEmpty(result)) {
                try {
                    C6335d.m22919d().mo22909i("LabelInfo", "--------setLabelEdit--------" + result);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$p */
    public class C14805p implements CommonHtmlEditorFragment.InterfaceC7745l2 {
        public C14805p() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7745l2
        /* renamed from: a */
        public void mo29688a() {
            Intent intent = new Intent(CreateTopicActivityNew.this, (Class<?>) CourseDiscussTopicReplySettingActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("mTopic", CreateTopicActivityNew.this.f51362d);
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, CreateTopicActivityNew.this.f51358b);
            bundle.putLong("deadline", CreateTopicActivityNew.this.f51347S);
            bundle.putInt("replyWordsLimit", CreateTopicActivityNew.this.f51348T);
            bundle.putInt("replyWordsLimitMax", CreateTopicActivityNew.this.f51349U);
            bundle.putInt("replyTimesLimit", CreateTopicActivityNew.this.f51350V);
            bundle.putInt("sendNoticeToStu", CreateTopicActivityNew.this.f51352W);
            bundle.putInt("allowStuViewReply", CreateTopicActivityNew.this.f51353X);
            bundle.putInt("replyCanAnonymous", CreateTopicActivityNew.this.f51354Y);
            bundle.putInt("recordAnonymousScore", CreateTopicActivityNew.this.f51355Z);
            bundle.putBoolean("isCreateTopic", CreateTopicActivityNew.this.f51374p);
            intent.putExtras(bundle);
            CreateTopicActivityNew.this.startActivityForResult(intent, 65328);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$q */
    public class C14806q implements CommonHtmlEditorFragment.InterfaceC7765q2 {
        public C14806q() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7765q2
        /* renamed from: g */
        public void mo29713g(boolean state) {
            CreateTopicActivityNew.this.f51330C0 = state;
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7765q2
        /* renamed from: h */
        public boolean mo29714h() {
            CreateTopicActivityNew.this.m57159c7();
            return true;
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7765q2
        /* renamed from: i */
        public boolean mo29715i() {
            CreateTopicActivityNew.this.m57158Z6();
            return true;
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7765q2
        /* renamed from: j */
        public boolean mo29716j() {
            CreateTopicActivityNew.this.m57157Y6();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$r */
    public class C14807r implements Observer<TData<TopicBody>> {
        public C14807r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicBody> topicBodyTData) {
            if (topicBodyTData.getResult() == 1) {
                CreateTopicActivityNew.this.m57134x7(topicBodyTData.getData(), CreateTopicActivityNew.this.f51362d);
                CreateTopicActivityNew.this.m57163h7(CreateTopicActivityNew.this.f51362d.getTitle() + "", CreateTopicActivityNew.this.f51362d.getContent() + "");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$s */
    public class C14808s implements CommonHtmlEditorFragment.InterfaceC7749m2 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$s$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$isContent;

            public a(final boolean val$isContent) {
                this.val$isContent = val$isContent;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateTopicActivityNew.this.m57160e7(this.val$isContent);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$s$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$attachment;

            public b(final UploadAttachment val$attachment) {
                this.val$attachment = val$attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateTopicActivityNew.this.f51331D = null;
                C8700c4.m33018k(CreateTopicActivityNew.this).m33022g(this.val$attachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: c0 */
        public boolean mo29700c0() {
            return true;
        }

        public C14808s() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: T */
        public void mo29693T(String type) {
            if (CommonUtils.isFastClick(1000L)) {
                return;
            }
            type.getClass();
            if (!type.equals("BUTTON_EDIT")) {
                if (type.equals("BUTTON_OPEN")) {
                    CreateTopicActivityNew.this.m57167m6(null);
                }
            } else {
                if (CreateTopicActivityNew.this.f51358b == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable(CreateTopicActivityNew.f51311b1, CreateTopicActivityNew.this.f51358b);
                C8107h.m31048c(CreateTopicActivityNew.this, TopicTagsInfoFragment.class, bundle, 4065);
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: X */
        public void mo29695X(boolean isContent) {
            CreateTopicActivityNew.this.f51370l.post(new a(isContent));
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: Y */
        public void mo29696Y(EditorData editorData, boolean isRecording, int action) {
            if (action == 0) {
                if (CommonUtils.isFastClick(500L)) {
                    return;
                }
                CreateTopicActivityNew.this.m57171o7(editorData);
                return;
            }
            if (action != 1) {
                if (action != 2) {
                    return;
                }
                CreateTopicActivityNew.this.m57162g7(editorData, true);
                return;
            }
            if (CommonUtils.isFastClick(500L)) {
                return;
            }
            if (isRecording) {
                CreateTopicActivityNew createTopicActivityNew = CreateTopicActivityNew.this;
                C6518a.m23606k(createTopicActivityNew, createTopicActivityNew.getString(C8207R.string.topiclist_send_wirte)).m23623s();
            } else if (CreateTopicActivityNew.this.m57153T6(editorData)) {
                CreateTopicActivityNew createTopicActivityNew2 = CreateTopicActivityNew.this;
                C6518a.m23606k(createTopicActivityNew2, createTopicActivityNew2.getString(C8207R.string.topiclist_send_topic_files)).m23623s();
            } else if (TextUtils.isEmpty(CreateTopicActivityNew.this.f51345Q) || !TextUtils.isEmpty(editorData.getTitle())) {
                CreateTopicActivityNew.this.m57141D7(editorData);
            } else {
                CreateTopicActivityNew createTopicActivityNew3 = CreateTopicActivityNew.this;
                C6518a.m23606k(createTopicActivityNew3, createTopicActivityNew3.getString(C8207R.string.topic_create_not_title)).m23623s();
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: a0 */
        public void mo29698a0(boolean isContent, int action) {
            if (CreateTopicActivityNew.this.f51363e == C10883e.f36862j0) {
                CreateTopicActivityNew.this.finish();
            }
            if (isContent && CreateTopicActivityNew.this.f51341N == null) {
                CreateTopicActivityNew.this.finish();
            } else if (CreateTopicActivityNew.this.f51341N == null || action == 1) {
                CreateTopicActivityNew.this.f51369k.m29556Yd(action, true);
            } else {
                CreateTopicActivityNew createTopicActivityNew = CreateTopicActivityNew.this;
                createTopicActivityNew.m57168m7(createTopicActivityNew.f51341N.getUuid());
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: e0 */
        public void mo29702e0() {
            if (CreateTopicActivityNew.this.f51363e == C10883e.f36861j || !TextUtils.isEmpty(CreateTopicActivityNew.this.f51345Q)) {
                CreateTopicActivityNew.this.m57156X6();
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: g0 */
        public void mo29704g0(UploadAttachment attachment) {
            CreateTopicActivityNew.this.f51370l.postDelayed(new b(attachment), 500L);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: q */
        public void mo29705q() {
            CreateTopicActivityNew.this.f51331D = null;
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: z */
        public void mo29706z(Attachment attachment) {
            if (attachment != null) {
                CreateTopicActivityNew.this.f51331D = attachment;
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: f0 */
        public void mo29703f0(boolean isChange) {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: K */
        public void mo29691K() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: V */
        public void mo29694V() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: Z */
        public void mo29697Z() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: b0 */
        public void mo29699b0() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: d0 */
        public void mo29701d0() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: O */
        public void mo29692O(int time, String cid, String attachmentStr) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$t */
    public class C14809t implements Observer<TDataListNew<TopicTagsInfo>> {
        public C14809t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataListNew<TopicTagsInfo> pStringTData) {
            CreateTopicActivityNew.this.f51379u.setVisibility(8);
            if (pStringTData.getResult() != 1) {
                if (TextUtils.isEmpty(pStringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(CreateTopicActivityNew.this, pStringTData.getErrorMsg()).m23623s();
            } else if (pStringTData.getData() != null) {
                CreateTopicActivityNew.this.m57165j7(pStringTData.getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateTopicActivityNew$u */
    public class C14810u implements Observer<C32518b<TData<Group>>> {
        public C14810u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Group>> apiResponse) {
            TData<Group> tData;
            if (apiResponse.m132376g() && (tData = apiResponse.f125855c) != null && tData.getResult() == 1) {
                Group data = apiResponse.f125855c.getData();
                int i11 = 0;
                while (true) {
                    if (i11 < CreateTopicActivityNew.this.f51381w.size()) {
                        Group group = (Group) CreateTopicActivityNew.this.f51381w.get(i11);
                        if (data.getId().equals(group.getId())) {
                            CreateTopicActivityNew.this.f51381w.remove(group);
                            data.setIsCreater(group.getIsCreater());
                            CreateTopicActivityNew.this.f51381w.add(i11, data);
                            break;
                        }
                        i11++;
                    } else {
                        CreateTopicActivityNew.this.f51381w.add(data);
                        break;
                    }
                }
                if (CreateTopicActivityNew.this.f51381w != null) {
                    CreateTopicActivityNew.this.f51381w.size();
                }
            }
        }
    }

    /* renamed from: D7 */
    public final void m57141D7(EditorData editorData) {
        m57174r7(0);
        m57132w6(new C14790a(editorData));
    }

    /* renamed from: S6 */
    public boolean m57152S6(Group group) {
        return group != null && group.getDeptId() == 10000;
    }

    /* renamed from: n6 */
    public final String m57169n6(List<String> imageList) {
        int i11 = 0;
        while (i11 < imageList.size()) {
            String str = imageList.get(i11);
            if (!str.contains("http") && !str.contains("https")) {
                imageList.remove(str);
                i11--;
            }
            i11++;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < imageList.size(); i12++) {
            String str2 = imageList.get(i12);
            if (i12 == imageList.size() - 1) {
                stringBuffer.append(str2);
            } else {
                stringBuffer.append(str2 + ";");
            }
        }
        return String.valueOf(stringBuffer);
    }

    /* renamed from: t6 */
    public final void m57176t6(EditorData editorData) throws Throwable {
        m57174r7(0);
        FormParams4Group formParams4Group = new FormParams4Group();
        formParams4Group.setTitle(editorData.getTitle() + "");
        formParams4Group.setContent(editorData.getText() + "");
        SourceInfo sourceInfoM57137A6 = m57137A6(this.f51380v, 1);
        if (sourceInfoM57137A6 == null) {
            C6518a.m23606k(this, "发表失败").m23623s();
            return;
        }
        formParams4Group.setSourceInfo(sourceInfoM57137A6);
        DestinationInfo4Group destinationInfo4Group = new DestinationInfo4Group();
        destinationInfo4Group.setSource_type(this.f51380v.getSourceType());
        destinationInfo4Group.setType(1);
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.f51381w.iterator();
        while (it.hasNext()) {
            Group next = it.next();
            if (next != null) {
                SourceCircle sourceCircle = new SourceCircle();
                sourceCircle.setCircleId(next.getId());
                sourceCircle.setUuid(editorData.getId() + "");
                arrayList.add(sourceCircle);
            }
        }
        destinationInfo4Group.setSource_circles(arrayList);
        formParams4Group.setDestinationInfo(destinationInfo4Group);
        if (TextUtils.isEmpty(editorData.getContent())) {
            this.f51327A.m51806c(formParams4Group);
        } else {
            C7684a.m29093o(this).m29098l(editorData.getContent(), new C14796g(formParams4Group));
        }
    }

    /* renamed from: K6 */
    private void m57085K6() {
        this.f51369k.m29592ie(new C14808s());
    }

    /* renamed from: Q6 */
    private void m57089Q6() {
        if (!TextUtils.isEmpty(this.f51345Q)) {
            this.f51378t.setText(this.f51345Q);
            m57160e7(false);
        } else if (this.f51374p) {
            this.f51378t.setText(getString(C8207R.string.topiclist_createTopic));
            m57160e7(false);
        } else {
            this.f51378t.setText(getString(C8207R.string.topiclist_editTopic));
            m57160e7(true);
        }
    }

    /* renamed from: V6 */
    private void m57096V6() {
        this.f51383y.m61617b(this.f51384z, this.f51358b.getId(), 256, null).observe(this, new C14810u());
    }

    private void initView() {
        this.f51379u = findViewById(C8207R.id.loading_view);
        this.f51376r = (TextView) findViewById(C8207R.id.tvLoading);
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f51368j = cToolbar;
        this.f51378t = cToolbar.getTitleView();
        ActionView rightAction2 = this.f51368j.getRightAction2();
        this.f51377s = rightAction2;
        rightAction2.setVisibility(0);
        this.f51368j.setOnActionClickListener(this.f51344P0);
    }

    /* renamed from: p7 */
    private void m57123p7() {
        this.f51379u.setVisibility(0);
    }

    /* renamed from: w6 */
    private void m57132w6(AbstractC37734d jsCallBack) {
        this.f51369k.m29490Ic(jsCallBack);
    }

    /* renamed from: A6 */
    public SourceInfo m57137A6(ForwardParams params, int type) {
        SourceInfo sourceInfo = new SourceInfo();
        sourceInfo.setType(type);
        int sourceType = params.getSourceType();
        sourceInfo.setSource_type(sourceType);
        sourceInfo.setAttachment(m57183z6());
        if (sourceType == 1) {
            sourceInfo.setSource_circles(params.getSourceData().getTopic().getGroup().getId());
            sourceInfo.setSource_createrId(params.getSourceData().getTopic().getCreaterId() + "");
            sourceInfo.setSource_topicId(params.getSourceData().getTopic().getId() + "");
            return sourceInfo;
        }
        if (sourceType == 7) {
            sourceInfo.setSource_circles(null);
            sourceInfo.setSource_createrId(params.getSourceData().getGroup().getCreaterId());
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 2) {
            sourceInfo.setSource_circles(params.getSourceData().getNoteInfo().getNotebookCid());
            sourceInfo.setSource_createrId(params.getSourceData().getNoteInfo().getCreaterId());
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 3 || sourceType == 4 || sourceType == 6 || sourceType == 5) {
            sourceInfo.setSource_circles(null);
            sourceInfo.setSource_createrId(null);
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 17) {
            sourceInfo.setSource_circles(null);
            sourceInfo.setSource_createrId(null);
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 16) {
            sourceInfo.setSource_circles(null);
            sourceInfo.setSource_createrId(null);
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 8) {
            sourceInfo.setSource_circles(null);
            sourceInfo.setSource_createrId(params.getSourceData().getNoticeInfo().getCreaterPuid() + "");
            sourceInfo.setSource_topicId(params.getSourceData().getNoticeInfo().getId() + "");
            return sourceInfo;
        }
        if (sourceType == 9) {
            sourceInfo.setSource_circles(null);
            Account user = params.getSourceData().getUser();
            if (user == null) {
                user = AccountManager.m97946E().m97969F();
            }
            sourceInfo.setSource_createrId(user.getUid());
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 11) {
            sourceInfo.setSource_circles(null);
            Account user2 = params.getSourceData().getUser();
            if (user2 == null) {
                user2 = AccountManager.m97946E().m97969F();
            }
            sourceInfo.setSource_createrId(user2.getUid());
            sourceInfo.setSource_topicId(null);
            return sourceInfo;
        }
        if (sourceType == 18) {
            sourceInfo.setSource_circles(null);
            Account user3 = params.getSourceData().getUser();
            if (user3 == null) {
                user3 = AccountManager.m97946E().m97969F();
            }
            sourceInfo.setSource_createrId(user3.getUid());
            sourceInfo.setSource_topicId(null);
        }
        return sourceInfo;
    }

    /* renamed from: B6 */
    public final String m57138B6(List<TopicTagsInfo> pTagsInfos) {
        TagsHeadInfo tagsHeadInfo = new TagsHeadInfo();
        Group group = this.f51358b;
        if (group != null && group.getGroupAuth() != null) {
            if (this.f51358b.getGroupAuth().getModifyName() == 1 || m57154U6()) {
                tagsHeadInfo.setCreator(1);
            } else {
                tagsHeadInfo.setCreator(0);
            }
        }
        Group group2 = this.f51358b;
        if (group2 == null || group2.getDeptId() != 10000) {
            tagsHeadInfo.setDiscuss(0);
        } else {
            tagsHeadInfo.setDiscuss(1);
        }
        if (pTagsInfos != null && !pTagsInfos.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            if (!pTagsInfos.isEmpty()) {
                for (int i11 = 0; i11 < pTagsInfos.size(); i11++) {
                    TopicTagsInfo topicTagsInfo = pTagsInfos.get(i11);
                    if (!TextUtils.equals(topicTagsInfo.getUuid(), "-1")) {
                        ListTagInfo listTagInfo = new ListTagInfo();
                        listTagInfo.setName(topicTagsInfo.getName());
                        listTagInfo.setUuid(topicTagsInfo.getUuid());
                        listTagInfo.setSelected(0);
                        Topic topic = this.f51362d;
                        if (topic != null) {
                            List<TopicTagsInfo> label = topic.getLabel();
                            if (label == null || label.isEmpty()) {
                                TopicTagsInfo topicTagsInfo2 = this.f51360c;
                                if (topicTagsInfo2 != null && TextUtils.equals(topicTagsInfo2.getUuid(), topicTagsInfo.getUuid())) {
                                    listTagInfo.setSelected(1);
                                }
                            } else {
                                int i12 = 0;
                                while (true) {
                                    if (i12 >= label.size()) {
                                        break;
                                    }
                                    if (TextUtils.equals(label.get(i12).getUuid(), topicTagsInfo.getUuid())) {
                                        listTagInfo.setSelected(1);
                                        break;
                                    }
                                    i12++;
                                }
                            }
                        } else {
                            TopicTagsInfo topicTagsInfo3 = this.f51360c;
                            if (topicTagsInfo3 != null && TextUtils.equals(topicTagsInfo3.getUuid(), topicTagsInfo.getUuid())) {
                                listTagInfo.setSelected(1);
                            }
                        }
                        arrayList.add(listTagInfo);
                    }
                }
            }
            tagsHeadInfo.setList(arrayList);
        }
        return C41243d.m166798a().m107913D(tagsHeadInfo);
    }

    /* renamed from: D6 */
    public final long m57140D6(File file) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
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

    /* renamed from: E6 */
    public final void m57142E6() {
        this.f51379u.setVisibility(8);
    }

    /* renamed from: E7 */
    public final void m57143E7(Map<String, Object> paramMap, EditorData editorData) {
        if (this.f51374p) {
            this.f51375q.m61661g(paramMap, this.f51358b.getBbsid()).observe(this, new C14792c(editorData));
            return;
        }
        if (this.f51362d != null) {
            C14793d c14793d = new C14793d(editorData);
            if (this.f51363e == C10883e.f36892y0) {
                this.f51375q.m61647R(this.f51362d.getUuid(), paramMap, this.f51358b.getBbsid()).observe(this, c14793d);
            } else {
                this.f51375q.m61646Q(this.f51362d.getUuid(), paramMap, this.f51358b.getBbsid()).observe(this, c14793d);
            }
        }
    }

    /* renamed from: F6 */
    public final void m57144F6(CommonHtmlEditorFragment commonHtmlEditorFragment) {
        Topic topic = this.f51362d;
        if (topic != null && topic.getQuoteInfo() != null) {
            this.f51352W = this.f51362d.getQuoteInfo().getSendNoticeToStu();
            if (this.f51362d.getQuoteInfo().getReplySetting() != null) {
                this.f51353X = this.f51362d.getQuoteInfo().getReplySetting().getAllowViewReply();
                this.f51354Y = this.f51362d.getQuoteInfo().getReplySetting().getReplyCanAnonymous();
                this.f51355Z = this.f51362d.getQuoteInfo().getReplySetting().getRecordAnonymousScore();
            }
        }
        commonHtmlEditorFragment.m29582fe(new C14805p());
    }

    /* renamed from: G6 */
    public final void m57145G6() {
        this.f51327A.m51808e(new C14803n());
    }

    /* renamed from: L6 */
    public final void m57147L6(CommonHtmlEditorFragment commonHtmlEditorFragment) {
        commonHtmlEditorFragment.m29609me(new C14806q());
    }

    /* renamed from: M6 */
    public final void m57148M6() {
        int[] iArr = this.f51372n;
        if (iArr == null || iArr.length <= 0) {
            if (C39327a.f143039q) {
                this.f51372n = new int[]{C7688e.f24970a0, C7688e.f24971b};
                return;
            }
            if (m57152S6(this.f51358b)) {
                if (m57154U6() || (this.f51358b.getGroupAuth() != null && this.f51358b.getGroupAuth().getModifyName() == 1)) {
                    this.f51372n = new int[]{C7688e.f24970a0, C7688e.f24971b, C7688e.f24994w, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24989r, C7688e.f24988q, C7688e.f24980i, C7688e.f24981j, C7688e.f24956N, C7688e.f24954L, C7688e.f24967Y};
                    return;
                } else {
                    this.f51372n = new int[]{C7688e.f24970a0, C7688e.f24971b, C7688e.f24994w, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24989r, C7688e.f24988q, C7688e.f24980i, C7688e.f24981j, C7688e.f24956N, C7688e.f24954L, C7688e.f24967Y};
                    return;
                }
            }
            if ((m57152S6(this.f51358b) || !m57154U6()) && (this.f51358b.getGroupAuth() == null || this.f51358b.getGroupAuth().getModifyName() != 1)) {
                this.f51372n = new int[]{C7688e.f24970a0, C7688e.f24971b, C7688e.f24994w, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24989r, C7688e.f24988q, C7688e.f24980i, C7688e.f24981j, C7688e.f24956N, C7688e.f24954L, C7688e.f24967Y};
            } else {
                this.f51372n = new int[]{C7688e.f24970a0, C7688e.f24971b, C7688e.f24994w, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24989r, C7688e.f24988q, C7688e.f24980i, C7688e.f24981j, C7688e.f24956N, C7688e.f24954L, C7688e.f24967Y, C7688e.f24997z, C7688e.f24982k};
            }
        }
    }

    /* renamed from: U6 */
    public boolean m57154U6() {
        Group group = this.f51358b;
        return (group == null || group.getGroupAuth() == null || this.f51358b.getGroupAuth().getAddMem() != 1) ? false : true;
    }

    /* renamed from: W6 */
    public final void m57155W6() {
        this.f51375q.m61638I(String.valueOf(this.f51362d.getId()), this.f51362d.getUuid(), (int) (C6515e.m23596a(this).getWidth() - C6514d.m23592a(this, 24.0f)), new HashMap(), this.f51358b.getBbsid()).observe(this, new C14807r());
    }

    /* renamed from: X6 */
    public final void m57156X6() {
        Group group = this.f51358b;
        if (group == null) {
            return;
        }
        this.f51375q.m61640K(group.getBbsid()).observe(this, new C14809t());
    }

    /* renamed from: Y6 */
    public final void m57157Y6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40267b.f146621k + "testPaper/preAddQuestion?uid=%s&appType=6&notFromGroupCreateActive=false&groupId=%s", AccountManager.m97946E().m97969F().getPuid(), this.f51358b.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m57181y6());
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 61217);
    }

    /* renamed from: Z6 */
    public final void m57158Z6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format("https://appcd.chaoxing.com/punch/add", new Object[0]));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65321);
    }

    /* renamed from: c7 */
    public final void m57159c7() {
        WebViewerParams webViewerParams = new WebViewerParams();
        Group group = this.f51358b;
        webViewerParams.setUrl((group == null || C26117w.m106865q(group.getBbsid())) ? "" : C21883s.m86686G0(this, 6, this.f51358b.getBbsid(), this.f51358b.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m57181y6());
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* renamed from: e7 */
    public final void m57160e7(boolean enable) {
        this.f51377s.setBackgroundColor(0);
        this.f51377s.setEnabled(enable);
        if (enable) {
            this.f51377s.setTextColor(-16737793);
        } else {
            this.f51377s.setTextColor(-10066330);
        }
    }

    /* renamed from: f7 */
    public final void m57161f7(int action) {
        CommonHtmlEditorFragment commonHtmlEditorFragment = this.f51369k;
        if (commonHtmlEditorFragment != null) {
            if (action == 1) {
                commonHtmlEditorFragment.m29556Yd(action, this.f51363e == C10883e.f36862j0);
            } else {
                commonHtmlEditorFragment.m29552Xd(action);
            }
        }
    }

    /* renamed from: h7 */
    public final void m57163h7(String title, String content) {
        EditorData editorData = new EditorData();
        editorData.setContent(content);
        editorData.setTitle(title + "");
        editorData.setId(this.f51362d.getUuid() + "");
        this.f51362d.setEditorData(editorData);
    }

    /* renamed from: i7 */
    public final void m57164i7(List<TopicTagsInfo> pTopicTagsInfos, JSONArray jsonArray, TopicHistory history, boolean isAutoSave, EditorData editorData) {
        ArrayList arrayList = new ArrayList();
        if (pTopicTagsInfos != null && !pTopicTagsInfos.isEmpty()) {
            for (int i11 = 0; i11 < pTopicTagsInfos.size(); i11++) {
                TopicTagsInfo topicTagsInfo = pTopicTagsInfos.get(i11);
                topicTagsInfo.setIsActive(0);
                if (jsonArray != null && jsonArray.length() > 0) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < jsonArray.length()) {
                            if (TextUtils.equals(topicTagsInfo.getUuid(), jsonArray.optString(i12))) {
                                topicTagsInfo.setIsActive(1);
                                arrayList.add(topicTagsInfo);
                                break;
                            }
                            i12++;
                        }
                    }
                }
            }
            history.setLabel_list(C41243d.m166798a().m107913D(arrayList));
        }
        if (history != null) {
            history.setTopicSync(0);
            this.f51371m.m54461B(history);
        }
        if (isAutoSave) {
            return;
        }
        setResult(80);
        EventBus.getDefault().post(new C40753p("Topic_Draft"));
        finish();
    }

    /* renamed from: k7 */
    public final void m57166k7(EditorData editorData, long id2) {
        ArrayList arrayList = new ArrayList();
        if (editorData != null) {
            if (editorData.getImgList() != null) {
                for (int i11 = 0; i11 < editorData.getImgList().size(); i11++) {
                    AlbumItem albumItem = new AlbumItem();
                    albumItem.setMediaUrl(editorData.getImgList().get(i11));
                    arrayList.add(albumItem);
                }
            }
            if (this.f51362d == null) {
                Topic topic = new Topic();
                this.f51362d = topic;
                topic.setId(id2);
                this.f51362d.setTitle(editorData.getTitle() + "");
                this.f51362d.setContent(editorData.getDescribe() + "");
            }
            C20770b.m82162d(this.f51358b, this.f51362d, arrayList, editorData.getAttachmentList());
        }
    }

    /* renamed from: m6 */
    public void m57167m6(TopicTagsInfo folder) {
        if (this.f51358b == null) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) BuildNewTagActivity.class);
        intent.putExtra("folder", folder);
        intent.putExtra("bbsid", this.f51358b.getBbsid());
        startActivityForResult(intent, 28931);
    }

    /* renamed from: m7 */
    public final void m57168m7(String uuid) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.topiclist_nothing_hint_give));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14797h(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_nothing_hint_giveUp), new DialogInterfaceOnClickListenerC14798i(customerDialog, uuid));
        customerDialog.show();
    }

    /* renamed from: o6 */
    public void m57170o6() {
        Timer timer = new Timer();
        this.f51351V0 = timer;
        timer.schedule(new C14801l(), 1000L, 3000L);
    }

    /* renamed from: o7 */
    public final void m57171o7(EditorData editorData) {
        Topic topic;
        if (this.f51334G == null) {
            this.f51334G = new ViewOnClickListenerC18493b0(this);
        }
        if (this.f51363e == C10883e.f36862j0 || ((topic = this.f51362d) != null && !TextUtils.isEmpty(topic.getUuid()))) {
            this.f51334G.m72525a(getString(C8207R.string.note_undo));
            this.f51334G.m72528d(getString(C8207R.string.save_note_draft));
        }
        this.f51334G.m72526b(-50384);
        this.f51334G.m72527c(new C14799j(editorData));
        this.f51334G.showAtLocation(this.f51369k.getView(), 80, 0, 0);
        C6778g.m24682d().m24684b(this.f51334G);
    }

    /* renamed from: p6 */
    public final void m57172p6(String uuid) throws InterruptedException {
        Timer timer = this.f51351V0;
        if (timer != null) {
            timer.cancel();
        }
        if (this.f51371m.m54470j(AccountManager.m97946E().m97969F().getUid(), this.f51358b.getId(), this.f51358b.getBbsid(), uuid)) {
            this.f51371m.m54463D(AccountManager.m97946E().m97969F().getUid(), this.f51358b.getId(), this.f51358b.getBbsid(), uuid);
        }
    }

    /* renamed from: r7 */
    public final void m57174r7(int visibility) {
        if (visibility != 0) {
            m57160e7(true);
            m57142E6();
        } else {
            this.f51376r.setText(C8207R.string.add_topic_tip);
            m57160e7(false);
            hideKeyboard();
            m57123p7();
        }
    }

    /* renamed from: s6 */
    public final String m57175s6(String content) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrSplit = content.split("\n");
        int i11 = 0;
        while (true) {
            if (i11 >= strArrSplit.length) {
                break;
            }
            String str = strArrSplit[i11];
            if (i11 == strArrSplit.length - 1) {
                stringBuffer.append(str);
                break;
            }
            if (TextUtils.isEmpty(str)) {
                stringBuffer.append(str);
            } else {
                stringBuffer.append(str + "\n");
            }
            i11++;
        }
        return String.valueOf(stringBuffer);
    }

    /* renamed from: v6 */
    public final String m57178v6() {
        Group group = this.f51358b;
        return (group == null || group.getGroupAuth() == null || this.f51358b.getGroupAuth().getAddMem() != 1 || this.f51358b.getGroupAuth().getAddManager() != 0) ? C14531c.m56036i(this.f51365g, 0) : C14531c.m56030c(this.f51365g, this.f51366h);
    }

    /* renamed from: x6 */
    public final void m57180x6(JSONArray jsonArray, TopicHistory history, boolean isAutoSave, EditorData editorData) {
        List<TopicTagsInfo> list = this.f51343P;
        if (list != null && !list.isEmpty()) {
            m57164i7(this.f51343P, jsonArray, history, isAutoSave, editorData);
            return;
        }
        Group group = this.f51358b;
        if (group != null) {
            m57164i7(group.getCircleLabel(), jsonArray, history, isAutoSave, editorData);
        }
    }

    /* renamed from: y6 */
    public HashMap<String, String> m57181y6() {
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

    /* renamed from: y7 */
    public final void m57182y7(EditorData editorData, String labelUuid) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(editorData.getTitle() + "")) {
            if (TextUtils.isEmpty(editorData.getContent() + "")) {
                C6518a.m23606k(this, "内容/文字/附件不能同时为空").m23623s();
                return;
            }
        }
        map.put("bbsid", this.f51358b.getBbsid());
        if (this.f51374p) {
            map.put("uuid", editorData.getId());
        } else {
            Topic topic = this.f51362d;
            if (topic != null) {
                map.put("uuid", topic.getUuid());
            }
        }
        if (!TextUtils.isEmpty(this.f51336I)) {
            map.put("folder_uuid", this.f51336I);
        } else if (!TextUtils.isEmpty(this.f51335H)) {
            map.put("folderId", this.f51335H);
        }
        if (!TextUtils.isEmpty(this.f51337J)) {
            map.put("tags", this.f51337J);
        }
        if (!TextUtils.isEmpty(this.f51338K)) {
            map.put("chapterId", this.f51338K);
        }
        if (!TextUtils.isEmpty(this.f51339L)) {
            map.put(C14138b0.f48538t, this.f51339L);
        }
        map.put("isRtf", "1");
        map.put(C14138b0.f48525g, editorData.getTitle() + "");
        map.put(C14138b0.f48526h, m57175s6(editorData.getText() + ""));
        map.put("attachment", editorData.getAttachmentListStr() == null ? "" : editorData.getAttachmentListStr());
        map.put("label", "" + labelUuid);
        if (this.f51330C0) {
            map.put("anonymous", "1");
        } else {
            map.put("anonymous", "0");
        }
        long j11 = this.f51347S;
        if (j11 != 0) {
            map.put("deadline", Long.valueOf(j11));
        }
        int i11 = this.f51348T;
        if (i11 != 0) {
            map.put("replyWordsLimit", Integer.valueOf(i11));
        }
        int i12 = this.f51349U;
        if (i12 != 0) {
            map.put("replyWordsMax", Integer.valueOf(i12));
        }
        int i13 = this.f51350V;
        if (i13 != 0) {
            map.put("replyTimesLimit", Integer.valueOf(i13));
        }
        map.put("replyCanAnonymous", Integer.valueOf(this.f51354Y));
        map.put("recordAnonymousScore", Integer.valueOf(this.f51355Z));
        map.put("sendNoticeToStu", Integer.valueOf(this.f51352W));
        map.put("allowViewReply", Integer.valueOf(this.f51353X));
        if (this.f51357a0 == 15) {
            map.put("isKnowledgeTopic", "1");
            map.put("topicType", "15");
        }
        if (!TextUtils.isEmpty(editorData.getContent())) {
            C7684a.m29093o(this).m29098l(editorData.getContent(), new C14791b(map, editorData));
            return;
        }
        map.put("rtf_content", "");
        map.put("files_url", "");
        m57143E7(map, editorData);
    }

    /* renamed from: z6 */
    public List<Attachment> m57183z6() {
        List<Attachment> attachmentList = this.f51380v.getAttachmentList();
        ArrayList arrayList = new ArrayList();
        if (attachmentList != null) {
            arrayList.addAll(attachmentList);
        }
        return attachmentList;
    }

    /* renamed from: r6 */
    private void m57125r6() {
        EditorData editorData;
        m57148M6();
        Bundle bundle = new Bundle();
        bundle.putIntArray("list_tools", this.f51372n);
        bundle.putParcelable(f51311b1, this.f51358b);
        Topic topic = this.f51362d;
        if (topic != null) {
            if (this.f51341N != null) {
                m57163h7(this.f51341N.getTitle() + "", this.f51341N.getRtfContent() + "");
                editorData = this.f51362d.getEditorData();
            } else {
                editorData = topic.getEditorData();
            }
        } else {
            editorData = null;
        }
        if (editorData == null) {
            editorData = new EditorData();
            Topic topic2 = this.f51362d;
            if (topic2 != null && !TextUtils.isEmpty(topic2.getUuid())) {
                editorData.setId(this.f51362d.getUuid());
            } else {
                editorData.setId(UUID.randomUUID().toString());
                if (this.f51363e == C10883e.f36826J) {
                    editorData.setContent(this.f51356a.getString("editorDataContent"));
                    editorData.setTitle(this.f51356a.getString("editorDataTitle"));
                }
            }
        }
        if (this.f51340M != null) {
            m57160e7(true);
            bundle.putParcelable("tempAttachment", this.f51340M);
        }
        bundle.putString("focusPosition", this.f51342O);
        bundle.putString(CommonHtmlEditorFragment.f25096U1, DataHolder.m31235r(this, EditorData.class).m31239k(editorData).m31238j(true).m31237g());
        if (this.f51363e == C10883e.f36861j) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            arrayList.addAll(C10355f0.m39508u(this.f51380v.getAttachmentList()));
            bundle.putParcelableArrayList("listAttachment", arrayList);
            ArrayList<ForwardPictureInfo> arrayList2 = this.f51373o;
            if (arrayList2 != null) {
                bundle.putParcelableArrayList("pictureList", arrayList2);
            }
            if (!TextUtils.isEmpty(this.f51332E)) {
                bundle.putString("content", this.f51332E);
            }
            bundle.putString(CommonHtmlEditorFragment.f25096U1, DataHolder.m31235r(this, EditorData.class).m31239k(editorData).m31238j(true).m31237g());
        } else {
            Group group = this.f51358b;
            if (group != null && this.f51357a0 != 15) {
                bundle.putString("labelTag", m57138B6(group.getCircleLabel()));
            }
        }
        if (C39327a.f143039q) {
            bundle.putBoolean(CommonHtmlEditorFragment.f25131l3, false);
        }
        bundle.putBoolean("isStudent", this.f51346R);
        CommonHtmlEditorFragment commonHtmlEditorFragment = new CommonHtmlEditorFragment(bundle);
        this.f51369k = commonHtmlEditorFragment;
        m57147L6(commonHtmlEditorFragment);
        m57144F6(this.f51369k);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f51369k).commitAllowingStateLoss();
        m57085K6();
        m57170o6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u7 */
    public void m57129u7(String errorMsg) {
        if (!C26119y.m106919e0(this)) {
            CustomerDialog customerDialog = this.f51361c0;
            if (customerDialog != null && customerDialog.isShowing()) {
                return;
            }
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "暂无权限，请先绑定单位后重试";
            }
            CustomerDialog customerDialog2 = new CustomerDialog(this);
            this.f51361c0 = customerDialog2;
            customerDialog2.m24858C(errorMsg).m24864I(getString(C8207R.string.notice_cancel), null).m24869N(getString(C8207R.string.notice_to_bind), new DialogInterfaceOnClickListenerC14794e());
            this.f51361c0.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x7 */
    public void m57134x7(TopicBody topicBody, Topic topic) {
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
        topic.setUserAuth(topicBody.getUserAuth());
        topic.setScore(topicBody.getScore());
        topic.setUuid(topicBody.getUuid());
        topic.setQuoteInfo(topicBody.getQuoteInfo());
    }

    /* renamed from: C6 */
    public final Attachment m57139C6(TopicHistory note) {
        if (!C26117w.m106867s(note.getTempAttachment_str())) {
            Attachment tempAttachment = note.getTempAttachment();
            if (tempAttachment.getAttachmentType() == 26) {
                String local_Path = tempAttachment.getAtt_voice().getLocal_Path();
                if (!C26117w.m106867s(local_Path)) {
                    File file = new File(local_Path);
                    if (file.exists() && file.length() > 0) {
                        tempAttachment.getAtt_voice().setFileLength(file.length());
                        tempAttachment.getAtt_voice().setVoiceLength(m57140D6(file));
                    }
                }
            }
            return tempAttachment;
        }
        return null;
    }

    /* renamed from: N6 */
    public final void m57149N6() {
        m57125r6();
    }

    /* renamed from: P6 */
    public final boolean m57150P6() {
        boolean z11;
        boolean z12;
        boolean z13;
        Intent intent = getIntent();
        Bundle bundleExtra = intent.getBundleExtra("args");
        this.f51356a = bundleExtra;
        if (bundleExtra == null) {
            return true;
        }
        this.f51357a0 = bundleExtra.getInt("topicType", 0);
        this.f51338K = this.f51356a.getString("chapterId", "");
        this.f51358b = (Group) this.f51356a.getParcelable(f51311b1);
        this.f51360c = (TopicTagsInfo) this.f51356a.getParcelable("createTopicLable");
        this.f51345Q = this.f51356a.getString("createTopicHeadTitle");
        this.f51346R = this.f51356a.getBoolean("isStudent", false);
        this.f51332E = intent.getStringExtra(f51321l1);
        Object objM47321d = C12265d.m47318b().m47321d("topic");
        if (objM47321d != null) {
            this.f51362d = (Topic) objM47321d;
            C12265d.m47318b().m47320c("topic");
        } else {
            C35164d.m139658h(4);
        }
        this.f51342O = this.f51356a.getString("focusPosition");
        TopicFolder topicFolder = (TopicFolder) this.f51356a.getParcelable("folder");
        this.f51364f = topicFolder;
        if (topicFolder != null) {
            this.f51335H = this.f51364f.getId() + "";
            if (!TextUtils.isEmpty(this.f51364f.getFolder_uuid())) {
                this.f51336I = this.f51364f.getFolder_uuid();
            }
        }
        this.f51365g = (CourseGroupClassItem) this.f51356a.getParcelable("courseGroupClassInfo");
        Object objM47321d2 = C12265d.m47318b().m47321d(f51319j1);
        if (objM47321d2 != null) {
            this.f51366h = (ArrayList) objM47321d2;
            C12265d.m47318b().m47320c(f51319j1);
        }
        if (this.f51365g != null) {
            this.f51337J = m57178v6();
        }
        if (this.f51362d == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f51374p = z11;
        this.f51363e = this.f51356a.getInt("from");
        ChapterDiscuss chapterDiscuss = (ChapterDiscuss) this.f51356a.getParcelable(f51322m1);
        this.f51333F = chapterDiscuss;
        if (chapterDiscuss != null) {
            this.f51338K = chapterDiscuss.getChapterId();
            this.f51339L = this.f51333F.getJsonExtra();
        }
        if (this.f51357a0 == 15) {
            this.f51338K = this.f51356a.getString(TopicSubListFragment.f55034H2, "");
        }
        if (this.f51358b != null && this.f51362d != null) {
            this.f51341N = this.f51371m.m54475p(AccountManager.m97946E().m97969F().getUid(), this.f51358b.getId(), this.f51358b.getBbsid(), this.f51362d.getUuid());
        }
        if (this.f51363e == C10883e.f36862j0) {
            TopicHistory topicHistory = this.f51341N;
            if (topicHistory != null) {
                this.f51335H = topicHistory.getmFordId();
                this.f51336I = this.f51341N.getFolder_uuid();
                this.f51337J = this.f51341N.getTags();
                this.f51338K = this.f51341N.getChapterId();
                this.f51339L = this.f51341N.getDescribes();
                if (this.f51341N.getIsEdit() == 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                this.f51374p = z13;
                this.f51340M = m57139C6(this.f51341N);
            }
        } else {
            TopicHistory topicHistory2 = this.f51341N;
            if (topicHistory2 != null) {
                this.f51335H = topicHistory2.getmFordId();
                this.f51336I = this.f51341N.getFolder_uuid();
                this.f51337J = this.f51341N.getTags();
                this.f51338K = this.f51341N.getChapterId();
                this.f51339L = this.f51341N.getDescribes();
                if (this.f51341N.getIsEdit() == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                this.f51374p = z12;
                this.f51340M = m57139C6(this.f51341N);
            }
        }
        int i11 = this.f51363e;
        if (i11 == C10883e.f36836T) {
            if (this.f51358b == null) {
                String string = this.f51356a.getString("groupId");
                String string2 = this.f51356a.getString("groupBBSId");
                Group group = new Group();
                this.f51358b = group;
                group.setId(string);
                this.f51358b.setBbsid(string2);
                this.f51356a.putParcelable(f51311b1, this.f51358b);
            }
        } else if (i11 == C10883e.f36886v0) {
            this.f51374p = false;
            if (this.f51362d == null) {
                this.f51362d = new Topic();
            }
            String string3 = this.f51356a.getString("topicId");
            this.f51367i = this.f51356a.getString("uuid");
            this.f51362d.setUuid(this.f51367i + "");
            this.f51362d.setId(Long.valueOf(string3).longValue());
            m57155W6();
        } else if (i11 == C10883e.f36861j) {
            this.f51327A = new C13447k(this);
            this.f51329C = new C15932u();
            m57145G6();
            this.f51380v = (ForwardParams) this.f51356a.getParcelable("forwardParams");
            this.f51381w = this.f51356a.getParcelableArrayList("selectedGroups");
            this.f51373o = this.f51356a.getParcelableArrayList("pictureList");
            ArrayList<Group> arrayList = this.f51381w;
            if (arrayList != null && arrayList.size() == 1) {
                this.f51358b = this.f51381w.get(0);
            }
        } else if (this.f51358b == null) {
            String string4 = this.f51356a.getString("groupId");
            String string5 = this.f51356a.getString("groupBBSId");
            Group group2 = new Group();
            this.f51358b = group2;
            group2.setId(string4);
            this.f51358b.setBbsid(string5);
            this.f51356a.putParcelable(f51311b1, this.f51358b);
        }
        Group group3 = this.f51358b;
        if (group3 == null || (TextUtils.isEmpty(group3.getId()) && TextUtils.isEmpty(this.f51358b.getBbsid()))) {
            return true;
        }
        return false;
    }

    /* renamed from: R6 */
    public final void m57151R6() {
        m57146H6();
        m57149N6();
        m57089Q6();
        if (this.f51363e != C10883e.f36886v0) {
            this.f51377s.setActionText(C8207R.string.pcenter_notes_edit_finish);
        }
    }

    /* renamed from: T6 */
    public final boolean m57153T6(EditorData editorData) {
        ArrayList<Attachment> attachmentList = editorData.getAttachmentList();
        if (attachmentList != null && !attachmentList.isEmpty()) {
            Iterator<Attachment> it = attachmentList.iterator();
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
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g7 */
    public final void m57162g7(EditorData editorData, boolean isAutoSave) {
        TopicHistory topicHistoryM57173q6 = m57173q6(editorData, isAutoSave);
        if (topicHistoryM57173q6 != null) {
            m57132w6(new C14802m(topicHistoryM57173q6, isAutoSave, editorData));
        }
    }

    public void hideKeyboard() {
        if (getCurrentFocus() != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        }
    }

    /* renamed from: j7 */
    public final void m57165j7(List<TopicTagsInfo> pTagsInfos) {
        Topic topic;
        if (pTagsInfos.isEmpty() && (topic = this.f51362d) != null) {
            topic.setLabel(pTagsInfos);
        }
        EventBus.getDefault().post(new C40748k(pTagsInfos));
        String strM57138B6 = m57138B6(pTagsInfos);
        if (!TextUtils.isEmpty(strM57138B6)) {
            this.f51369k.m29601ke(strM57138B6, new C14804o());
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        ArrayList parcelableArrayListExtra2;
        ArrayList parcelableArrayListExtra3;
        if (requestCode == 61217) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra3 = data.getParcelableArrayListExtra("attachmentList")) != null) {
                this.f51369k.m29555Yc(parcelableArrayListExtra3);
                return;
            }
            return;
        }
        if (requestCode == 65320) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra2 = data.getParcelableArrayListExtra("attachmentList")) != null) {
                this.f51369k.m29555Yc(parcelableArrayListExtra2);
                return;
            }
            return;
        }
        if (requestCode == 65321) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("attachmentList")) != null) {
                this.f51369k.m29555Yc(parcelableArrayListExtra);
                return;
            }
            return;
        }
        if (requestCode == 28931) {
            if (resultCode == -1 && data != null) {
                TopicTagsInfo topicTagsInfo = (TopicTagsInfo) data.getParcelableExtra("addLableRes");
                this.f51360c = topicTagsInfo;
                if (topicTagsInfo != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f51360c);
                    m57165j7(arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 4065) {
            if (resultCode == -1 && data != null) {
                ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("listLabelArray");
                this.f51343P = parcelableArrayListExtra4;
                m57165j7(parcelableArrayListExtra4);
                return;
            }
            return;
        }
        if (requestCode == 65328) {
            if (resultCode == -1 && data != null) {
                this.f51347S = data.getLongExtra("deadline", 0L);
                this.f51348T = data.getIntExtra("replyWordsLimit", 0);
                this.f51349U = data.getIntExtra("replyWordsLimitMax", 0);
                this.f51350V = data.getIntExtra("replyTimesLimit", 0);
                this.f51352W = data.getIntExtra("sendNoticeToStu", 0);
                this.f51353X = data.getIntExtra("allowStuViewReply", 1);
                this.f51354Y = data.getIntExtra("replyCanAnonymous", 0);
                this.f51355Z = data.getIntExtra("recordAnonymousScore", 0);
                return;
            }
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C8162a.m31301a(getCurrentFocus());
        m57161f7(0);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        supportRequestWindowFeature(10);
        this.f51375q = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        this.f51383y = (GroupModel) new ViewModelProvider(this).get(GroupModel.class);
        this.f51371m = C14150l.m54459n(this);
        setContentView(C8207R.layout.activity_crt_topic_new);
        initView();
        C8121c.m31110c(this).m31129n(false);
        if (m57150P6()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            m57151R6();
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C8162a.m31301a(getCurrentFocus());
        Timer timer = this.f51351V0;
        if (timer != null) {
            timer.cancel();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = this.f51334G;
        if (viewOnClickListenerC18493b0 != null && viewOnClickListenerC18493b0.isShowing()) {
            this.f51334G.dismiss();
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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

    /* renamed from: q6 */
    public final TopicHistory m57173q6(EditorData editorData, boolean z11) {
        String strM107913D;
        String title = editorData.getTitle();
        String content = editorData.getContent();
        String noteContent = editorData.getNoteContent();
        if (TextUtils.isEmpty(title) && TextUtils.isEmpty(content) && this.f51331D == null) {
            return null;
        }
        if (editorData.getAttachmentList() == null) {
            strM107913D = "";
        } else {
            strM107913D = C41243d.m166798a().m107913D(editorData.getAttachmentList());
        }
        TopicHistory topicHistory = new TopicHistory();
        topicHistory.setUid(AccountManager.m97946E().m97969F().getUid());
        topicHistory.setTitle(title);
        topicHistory.setContent(m57175s6(editorData.getText() + ""));
        topicHistory.setNoteContent(noteContent);
        topicHistory.setGroupId(this.f51358b.getId());
        topicHistory.setGroupBBSId(this.f51358b.getBbsid());
        topicHistory.setAttachments(strM107913D);
        topicHistory.setTempAttachment(this.f51331D);
        topicHistory.setRtfContent(content);
        topicHistory.setUuid(editorData.getId());
        topicHistory.setmFordId(this.f51335H);
        topicHistory.setFolder_uuid(this.f51336I);
        topicHistory.setTags(this.f51337J);
        topicHistory.setDescribes(this.f51339L);
        topicHistory.setChapterId(this.f51338K);
        if (z11) {
            topicHistory.setIsNormalSave(1);
        } else {
            topicHistory.setIsNormalSave(0);
        }
        topicHistory.setIsRtf(1);
        topicHistory.setIsEdit(1 ^ (this.f51374p ? 1 : 0));
        return topicHistory;
    }

    /* renamed from: u6 */
    public final void m57177u6() {
        C0148a.m757c().m759b(this.f51333F.getBbsid(), 256, new HashMap()).observe(this, new C14800k());
    }

    /* renamed from: v7 */
    public final void m57179v7(EditorData editorData) {
        m57141D7(editorData);
    }

    /* renamed from: H6 */
    public final void m57146H6() {
    }
}
