package com.chaoxing.mobile.editor;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.libhtmleditor.bean.AttDababase;
import com.chaoxing.libhtmleditor.bean.CloudInfo;
import com.chaoxing.libhtmleditor.bean.EditorDataInfo;
import com.chaoxing.libhtmleditor.bean.MenuInfoList;
import com.chaoxing.libhtmleditor.bean.ResoureKuInfo;
import com.chaoxing.libhtmleditor.p215ui.C7994m0;
import com.chaoxing.libhtmleditor.p215ui.OperationBottomFragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.bean.ExpressionInfo;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.C9922m;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3;
import com.chaoxing.mobile.chat.p217ui.PageType;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.p219ui.UploadListActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.persistence.C11581i;
import com.chaoxing.mobile.fanya.p229ui.C13188j0;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.MyClassListFragment;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.notify.bean.EditorDiscussionResult;
import com.chaoxing.mobile.notify.p239ui.TopicDiscussionActivity;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.ResCourseFragment;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebActionView;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.p264ui.RecordVoiceFragment;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.Mirror;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import de.C32518b;
import hk.C33665n;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import md.AbstractC37734d;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2987b;
import p1063wv.C41243d;
import p1156zg.C41939h;
import p509d9.InterfaceC32467c;
import p584ft.C33154n;
import p716kf.C35305a;
import p740le.C37442g;
import p810od.C38136c;
import p878q9.C39260c;
import p899qv.C39327a;
import p921rh.C39569b;
import p963tb.C40267b;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditorForHtmlFragment extends WebAppViewerFragment implements InterfaceC32467c, InterfaceC9915k3, RecordVoiceFragment.InterfaceC23926j, View.OnClickListener {

    /* renamed from: F1 */
    public static final int f41734F1 = 62246;

    /* renamed from: G1 */
    public static final int f41735G1 = 62247;

    /* renamed from: H1 */
    public static final int f41736H1 = 62248;

    /* renamed from: I1 */
    public static final int f41737I1 = 62249;

    /* renamed from: J1 */
    public static final int f41738J1 = 62256;

    /* renamed from: K1 */
    public static final int f41739K1 = 62257;

    /* renamed from: L1 */
    public static final int f41740L1 = 62241;

    /* renamed from: M1 */
    public static final int f41741M1 = 62242;

    /* renamed from: N1 */
    public static final int f41742N1 = 62244;

    /* renamed from: O1 */
    public static final String f41743O1 = "取消";

    /* renamed from: P1 */
    public static final int f41744P1 = 65328;

    /* renamed from: Q1 */
    public static final int f41745Q1 = 65321;

    /* renamed from: R1 */
    public static final int f41746R1 = 65320;

    /* renamed from: S1 */
    public static final int f41747S1 = 65317;

    /* renamed from: T1 */
    public static final int f41748T1 = 65319;

    /* renamed from: U1 */
    public static String f41749U1 = "voice";

    /* renamed from: f1 */
    public OperationBottomFragment f41755f1;

    /* renamed from: g1 */
    public FrameLayout f41756g1;

    /* renamed from: h1 */
    public TextView f41757h1;

    /* renamed from: i1 */
    public File f41758i1;

    /* renamed from: j1 */
    public String f41759j1;

    /* renamed from: k1 */
    public C7994m0 f41760k1;

    /* renamed from: l1 */
    public WebActionView f41761l1;

    /* renamed from: m1 */
    public EditText f41762m1;

    /* renamed from: o1 */
    public String f41764o1;

    /* renamed from: p1 */
    public String f41765p1;

    /* renamed from: q1 */
    public String f41766q1;

    /* renamed from: s1 */
    public String f41768s1;

    /* renamed from: t1 */
    public MirrorConfig f41769t1;

    /* renamed from: n1 */
    public String f41763n1 = "";

    /* renamed from: r1 */
    public int f41767r1 = 0;

    /* renamed from: u1 */
    public String f41770u1 = "";

    /* renamed from: v1 */
    public String f41771v1 = "";

    /* renamed from: w1 */
    public String f41772w1 = "";

    /* renamed from: x1 */
    public List<String> f41773x1 = new ArrayList();

    /* renamed from: y1 */
    public String f41774y1 = "";

    /* renamed from: z1 */
    public C21592x.a f41775z1 = new C12118o();

    /* renamed from: A1 */
    public String f41750A1 = C40267b.f146614d + "ananas/ueditor/dialogs/insertziliao/ziliao/teachingResourceLibrary.html";

    /* renamed from: B1 */
    public TextWatcher f41751B1 = new C12109f();

    /* renamed from: C1 */
    public List<MenuInfoList> f41752C1 = new ArrayList();

    /* renamed from: D1 */
    public String f41753D1 = "false";

    /* renamed from: E1 */
    public boolean f41754E1 = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$a */
    public class C12104a extends AbstractC37734d {
        public C12104a() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String value) {
            EditorForHtmlFragment.this.m46782Wb(value);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$b */
    public class C12105b extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ String f41777b;

        public C12105b(final String val$attachemts) {
            this.f41777b = val$attachemts;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(final String result) {
            EditorForHtmlFragment.this.mo46733qc(this.f41777b, result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$c */
    public class C12106c implements Observer<C32518b<Result>> {
        public C12106c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                EditorForHtmlFragment.this.m46798tc();
                return;
            }
            if (apiResponse.m132376g()) {
                EditorForHtmlFragment.this.m46786dc();
                Result result = apiResponse.f125855c;
                if (result != null) {
                    EditorForHtmlFragment.this.m46785cc(result);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                EditorForHtmlFragment.this.m46786dc();
                EditorForHtmlFragment.this.m46802yc(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$d */
    public class C12107d implements Observer<C32518b<Result>> {
        public C12107d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                EditorForHtmlFragment.this.m46798tc();
                return;
            }
            if (apiResponse.m132376g()) {
                EditorForHtmlFragment.this.m46786dc();
                if (apiResponse.f125855c.getStatus() == 1) {
                    EditorForHtmlFragment.this.m46784bc(apiResponse.f125855c);
                    return;
                } else {
                    C6518a.m23606k(EditorForHtmlFragment.this.getContext(), "加载数据出错了").m23623s();
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                EditorForHtmlFragment.this.m46786dc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$e */
    public class C12108e extends TimerTask {
        public C12108e() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C26119y.m106951u0(EditorForHtmlFragment.this.f86062i, EditorForHtmlFragment.this.f41762m1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$f */
    public class C12109f implements TextWatcher {
        public C12109f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$g */
    public class ViewOnClickListenerC12110g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f41782a;

        public ViewOnClickListenerC12110g(final PopupWindow val$pw) {
            this.f41782a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f41782a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$h */
    public class C12111h implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f41784a;

        public C12111h(final PopupWindow val$pw) {
            this.f41784a = val$pw;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long l11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            String str = ((MenuInfoList) EditorForHtmlFragment.this.f41752C1.get(i11)).option;
            if (EditorForHtmlFragment.f41743O1.equals(((MenuInfoList) EditorForHtmlFragment.this.f41752C1.get(i11)).menu)) {
                PopupWindow popupWindow = this.f41784a;
                if (popupWindow != null && popupWindow.isShowing()) {
                    this.f41784a.dismiss();
                }
            } else {
                EditorForHtmlFragment.this.f41760k1.m30373k(str);
                PopupWindow popupWindow2 = this.f41784a;
                if (popupWindow2 != null && popupWindow2.isShowing()) {
                    this.f41784a.dismiss();
                }
            }
            C26119y.m106911a0(EditorForHtmlFragment.this.f86062i, view);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$i */
    public class C12112i extends AbstractC37734d {
        public C12112i() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(final String result) {
            EditorForHtmlFragment.this.f41753D1 = result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$j */
    public class C12113j extends AbstractC37734d {
        public C12113j() {
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(final String result) {
            EditorForHtmlFragment.this.f41753D1 = result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$k */
    public class C12114k implements OperationBottomFragment.InterfaceC7941e {
        public C12114k() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.OperationBottomFragment.InterfaceC7941e
        /* renamed from: R */
        public void mo30131R(String path) {
            if (!C26117w.m106867s(path)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Uri.fromFile(new File(path)));
                if (!arrayList.isEmpty()) {
                    EditorForHtmlFragment.this.m46746Jb(arrayList, false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$l */
    public class RunnableC12115l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$l$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                EditorForHtmlFragment.this.f41754E1 = false;
                EditorForHtmlFragment.this.getActivity().finish();
            }
        }

        public RunnableC12115l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!EditorForHtmlFragment.this.isAdded()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (EditorForHtmlFragment.this.f41753D1.equals("false")) {
                EditorForHtmlFragment.this.f41754E1 = false;
                EditorForHtmlFragment.this.onBackPressed();
            } else {
                new CustomerDialog(EditorForHtmlFragment.this.f86062i).m24883z(C8207R.string.html_edit_abord).m24864I(EditorForHtmlFragment.this.getString(C8207R.string.Timeline_code_Cancel), null).m24869N(EditorForHtmlFragment.this.getString(C8207R.string.common_abadon), new a()).show();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$m */
    public class DialogInterfaceOnClickListenerC12116m implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f41790a;

        public DialogInterfaceOnClickListenerC12116m(final boolean val$isBack) {
            this.f41790a = val$isBack;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23913a.m97464F0();
            if (this.f41790a) {
                EditorForHtmlFragment.this.mo29777Y();
            } else {
                EditorForHtmlFragment.this.mo29777Y();
                EditorForHtmlFragment.this.m46762t0();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$n */
    public class C12117n implements OperationBottomFragment.InterfaceC7942f {
        public C12117n() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.OperationBottomFragment.InterfaceC7942f
        /* renamed from: a */
        public void mo30132a(int panelStatus) {
            EditorForHtmlFragment editorForHtmlFragment = EditorForHtmlFragment.this;
            OperationBottomFragment operationBottomFragment = editorForHtmlFragment.f41755f1;
            if (operationBottomFragment.f25866o) {
                if (panelStatus == 0) {
                    operationBottomFragment.m30130u9();
                    return;
                } else {
                    if (panelStatus == 2) {
                        editorForHtmlFragment.m46799uc(true);
                        return;
                    }
                    return;
                }
            }
            if (panelStatus == 0) {
                editorForHtmlFragment.mo29777Y();
                EditorForHtmlFragment.this.f41755f1.m30130u9();
            } else if (panelStatus == 2) {
                operationBottomFragment.m30124o9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$o */
    public class C12118o implements C21592x.a {
        public C12118o() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            EditorForHtmlFragment.this.m46791kc(selectedResource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$p */
    public class C12119p implements C13188j0.a {
        public C12119p() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13188j0.a
        /* renamed from: a */
        public void mo26205a(Course course, ArrayList<Knowledge> chapterList) {
            EditorForHtmlFragment.this.m46788gc(course, chapterList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$q */
    public class C12120q implements C40279a.h {
        public C12120q() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, EditorForHtmlFragment.this.f86062i.getResources().getString(C8207R.string.pupop_window_local_file))) {
                EditorForHtmlFragment.this.m46757oc();
            } else if (C26117w.m106852d(item, EditorForHtmlFragment.this.f86062i.getResources().getString(C8207R.string.pc_file))) {
                EditorForHtmlFragment.this.m46751Zb();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$r */
    public class C12121r implements Observer<List<Object>> {
        public C12121r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        ArrayList arrayList = new ArrayList();
                        CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) obj;
                        CloudInfo cloudInfo = new CloudInfo();
                        cloudInfo.name = cloudDiskFile1.getName();
                        cloudInfo.size = cloudDiskFile1.getSize();
                        cloudInfo.objectid = cloudDiskFile1.getObjectId();
                        cloudInfo.filePath = cloudDiskFile1.getFilepath();
                        cloudInfo.filetype = C39260c.m159710c(cloudDiskFile1.getName());
                        cloudInfo.isMirror = EditorForHtmlFragment.this.f41769t1.getIsMirror();
                        cloudInfo.fid = EditorForHtmlFragment.this.f41769t1.getFid();
                        cloudInfo.mirrorConfig = C2987b.m4488i(EditorForHtmlFragment.this.f41769t1.getFid());
                        arrayList.add(cloudInfo);
                        String strM107913D = C41243d.m166798a().m107913D(arrayList);
                        if (EditorForHtmlFragment.this.f41767r1 == 1) {
                            Mirror mirrorM32294a = C8528c.m32294a(EditorForHtmlFragment.this.f41768s1);
                            if (mirrorM32294a != null) {
                                EditorForHtmlFragment.this.f41760k1.m30378p("cloud", strM107913D, mirrorM32294a.getCsDomain());
                            }
                        } else {
                            EditorForHtmlFragment.this.f41760k1.m30377o(strM107913D);
                        }
                    } else if (obj instanceof Resource) {
                        ArrayList arrayList2 = new ArrayList();
                        Attachment attachmentM51860u = C13449m.m51860u((Resource) obj, AccountManager.m97946E().m97969F());
                        if (attachmentM51860u != null) {
                            arrayList2.add(attachmentM51860u);
                            EditorForHtmlFragment.this.f41760k1.m30384v(C41243d.m166798a().m107913D(arrayList2));
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$s */
    public class C12122s implements C22784o.j {
        public C12122s() {
        }

        @Override // com.chaoxing.mobile.util.C22784o.j
        /* renamed from: a */
        public void mo46806a(String errorMsg) {
            EditorForHtmlFragment.this.m46786dc();
            if (C26117w.m106867s(errorMsg)) {
                return;
            }
            C6518a.m23606k(EditorForHtmlFragment.this.f86062i, errorMsg).m23623s();
        }

        @Override // com.chaoxing.mobile.util.C22784o.j
        /* renamed from: x */
        public void mo46807x(Attachment attachment) {
            EditorForHtmlFragment.this.m46786dc();
            EditorForHtmlFragment.this.f41760k1.m30359A(C41243d.m166798a().m107913D(attachment));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$t */
    public class RunnableC12123t implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC12123t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!EditorForHtmlFragment.this.isAdded()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                EditorForHtmlFragment.this.f41755f1.m30124o9();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$u */
    public class C12124u extends C2815a<ArrayList<MenuInfoList>> {
        public C12124u() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$v */
    public class C12125v extends BaseAdapter {

        /* renamed from: a */
        public LayoutInflater f41799a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.editor.EditorForHtmlFragment$v$a */
        public class a {

            /* renamed from: a */
            public TextView f41801a;

            public a(View contentView) {
                this.f41801a = (TextView) contentView.findViewById(C8207R.id.tv_name);
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        public C12125v(Context mContext) {
            this.f41799a = LayoutInflater.from(mContext);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return EditorForHtmlFragment.this.f41752C1.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i11) {
            return EditorForHtmlFragment.this.f41752C1.get(i11);
        }

        @Override // android.widget.Adapter
        public View getView(final int i11, View contentView, ViewGroup viewGroup) {
            a aVar;
            if (contentView == null) {
                contentView = this.f41799a.inflate(C8207R.layout.pw_editor_options_items, (ViewGroup) null);
                aVar = new a(contentView);
                contentView.setTag(aVar);
            } else {
                aVar = (a) contentView.getTag();
            }
            MenuInfoList menuInfoList = (MenuInfoList) getItem(i11);
            aVar.f41801a.setText("" + menuInfoList.menu);
            return contentView;
        }
    }

    /* renamed from: cc */
    public final void m46785cc(Result data) {
        if (data == null) {
            C6518a.m23606k(this.f86062i, "保存失败").m23623s();
        } else if (data.getStatus() == 1) {
            C6518a.m23606k(this.f86062i, "保存成功").m23623s();
            getActivity().setResult(-1);
            m46749Ub();
        } else {
            C6518a.m23606k(this.f86062i, data.getMessage()).m23623s();
        }
        m46802yc(true);
    }

    /* renamed from: Ac */
    private void m46737Ac(Uri uri) throws IllegalArgumentException {
        C22784o.m91396B(this.f86062i, this.f41769t1, uri, new C12122s(), this.f41761l1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Jb */
    public void m46746Jb(List<Uri> listImage, boolean uploadOrigin) {
        this.f41755f1.m30124o9();
        if (listImage == null || listImage.isEmpty()) {
            return;
        }
        UploadListActivity.m40967t6(this, listImage, this.f41769t1, uploadOrigin, f41738J1);
    }

    /* renamed from: Nb */
    private void m46747Nb() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this.f86062i, m46750Xb());
        c40279a.m163576z(this.f86064k.getTitleView());
        c40279a.m163574x(new C12120q());
    }

    /* renamed from: Xb */
    private List<String> m46750Xb() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(this.f86062i.getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(this.f86062i.getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Zb */
    public void m46751Zb() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140482m(C2987b.m4497r(this.f41768s1, this.f41767r1, "")));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: ac */
    private void m46752ac() {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(10);
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setChooseSuKe(1);
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setContainZTChapter(1);
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000006");
        arrayList.add("100000017");
        arrayList.add("100000015");
        arrayList.add("100000021");
        arrayList.add("100000026");
        cloudSelectRules.setSubscribeSupportExp(arrayList);
        cloudSelectRules.setIsMirror(this.f41767r1);
        cloudSelectRules.setFid(this.f41768s1);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(this, cloudSelectRules).observe(this, new C12121r());
    }

    /* renamed from: jc */
    private void m46753jc(ArrayList<NoteBook> listSelectedNoteBook, ArrayList<Note> listSelectedNote) {
        if ((listSelectedNoteBook == null || listSelectedNoteBook.isEmpty()) && (listSelectedNote == null || listSelectedNote.isEmpty())) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (listSelectedNoteBook != null) {
            Iterator<NoteBook> it = listSelectedNoteBook.iterator();
            while (it.hasNext()) {
                List<Attachment> listM54310f = C14130c.m54310f(this.f86062i, it.next());
                if (listM54310f != null && !listM54310f.isEmpty()) {
                    arrayList.addAll(listM54310f);
                }
            }
        }
        if (listSelectedNote != null) {
            Iterator<Note> it2 = listSelectedNote.iterator();
            while (it2.hasNext()) {
                Attachment attachmentM51837a = C13449m.m51837a(this.f86062i, it2.next(), AccountManager.m97946E().m97969F());
                if (attachmentM51837a != null) {
                    arrayList.add(attachmentM51837a);
                }
            }
        }
        this.f41760k1.m30385w(C41243d.m166798a().m107913D(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oc */
    public void m46757oc() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(requireContext(), (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, 62247);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t0 */
    public void m46762t0() {
        this.f41760k1.m30368f(new C12104a());
    }

    /* renamed from: zc */
    private void m46771zc() {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52641p(260);
        C23913a c23913aM97492h0 = C23913a.m97492h0();
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52640o("正在语音通话，请稍后再试");
        } else if (c23913aM97492h0 != null && c23913aM97492h0.m97565n0() == 1) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在录音，请稍后再试");
        }
        JCameraActivity.m58701k6(this, c13697b.m52626a(), 62241);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: B */
    public void mo29747B() {
        OperationBottomFragment operationBottomFragment = this.f41755f1;
        operationBottomFragment.f25866o = true;
        operationBottomFragment.f25867p = false;
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: C */
    public void mo29749C() {
        this.f41757h1.setVisibility(0);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: D4 */
    public C9922m mo29751D4() {
        return new C9922m(PageType.DEFAULT, null);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: F1 */
    public void mo29754F1(int operation) {
        boolean zBooleanValue = ((Boolean) C22775j0.m91366e(this.f86062i, C22784o.f84163e, Boolean.FALSE)).booleanValue();
        if (operation == C8207R.string.attach_video) {
            if (zBooleanValue) {
                C22784o.m91400F(this.f86062i, this.f41761l1);
                return;
            } else {
                C22784o.m91417q(this.f86062i);
                return;
            }
        }
        if (zBooleanValue) {
            C6518a.m23606k(this.f86062i, "视频上传中,请稍后...").m23623s();
            return;
        }
        if (operation == C8207R.string.attach_take_pic) {
            m46771zc();
            return;
        }
        if (operation == C8207R.string.attach_aubum) {
            m46748Pb();
            return;
        }
        if (operation == C8207R.string.attach_test) {
            if (this.f41767r1 != 1) {
                this.f41760k1.m30386x("work");
                return;
            }
            Mirror mirrorM32294a = C8528c.m32294a(this.f41768s1);
            if (mirrorM32294a != null) {
                this.f41760k1.m30360B("work", mirrorM32294a.getMoocDomain());
                return;
            }
            return;
        }
        if (operation == C8207R.string.attach_qa) {
            m46776Qb();
            return;
        }
        if (operation == C8207R.string.attach_my) {
            m46777Rb();
            return;
        }
        if (operation == C8207R.string.attach_note) {
            m46775Ob();
            return;
        }
        if (operation == C8207R.string.attach_yun_pan) {
            m46752ac();
            return;
        }
        if (operation == C8207R.string.attach_file) {
            m46747Nb();
            return;
        }
        if (operation == C8207R.string.attach_select_chapter) {
            m46800vc();
            return;
        }
        if (operation == C8207R.string.attach_voice) {
            m46768xc();
            return;
        }
        if (operation == C8207R.string.attach_topic) {
            m46779Sb();
            return;
        }
        if (operation == C8207R.string.attach_resoure_ku) {
            m46794nc();
            return;
        }
        if (operation == C8207R.string.attach_microcourse) {
            m46793mc();
        } else if (operation == C8207R.string.attach_linker) {
            m46773Lb();
        } else if (operation == C7662R.string.attach_experience) {
            this.f41760k1.m30386x("experience");
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: G0 */
    public void mo29756G0() {
        OperationBottomFragment operationBottomFragment = this.f41755f1;
        if (operationBottomFragment.f25861j == 0) {
            operationBottomFragment.m30130u9();
        }
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, com.chaoxing.library.app.InterfaceC8101b
    /* renamed from: J3 */
    public void mo27068J3(Activity activity, int i11, Bundle bundle) {
        ArrayList<CloudDiskFile1> arrayListM39480g;
        if (i11 != 14720 || bundle == null || (arrayListM39480g = C10355f0.m39480g(bundle.getString("value"), AccountManager.m97946E().m97969F())) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<CloudDiskFile1> it = arrayListM39480g.iterator();
        while (it.hasNext()) {
            CloudDiskFile1 next = it.next();
            CloudInfo cloudInfo = new CloudInfo();
            cloudInfo.name = next.getName();
            cloudInfo.size = next.getSize();
            cloudInfo.objectid = next.getObjectId();
            cloudInfo.filetype = C39260c.m159710c(next.getName());
            arrayList.add(cloudInfo);
        }
        String strM107913D = C41243d.m166798a().m107913D(arrayList);
        if (this.f41767r1 != 1) {
            this.f41760k1.m30377o(strM107913D);
            return;
        }
        Mirror mirrorM32294a = C8528c.m32294a(this.f41768s1);
        if (mirrorM32294a != null) {
            this.f41760k1.m30378p("cloud", strM107913D, mirrorM32294a.getCsDomain());
        }
    }

    /* renamed from: Kb */
    public final void m46772Kb(Intent data) {
        String stringExtra = data.getStringExtra("title");
        String stringExtra2 = data.getStringExtra("text");
        String stringExtra3 = data.getStringExtra(SocialConstants.PARAM_IMG_URL);
        String stringExtra4 = data.getStringExtra("linker_url");
        ResWeb resWeb = new ResWeb();
        resWeb.setResTitle(stringExtra);
        resWeb.setResLogo(stringExtra3);
        resWeb.setResContent(stringExtra2);
        resWeb.setResUrl(stringExtra4);
        resWeb.setToolbarType(2);
        Resource resource = new Resource();
        resource.setCataid("100000015");
        resource.setKey(stringExtra4.lastIndexOf("/") == stringExtra4.length() + (-1) ? C33154n.m134641f(stringExtra4.substring(0, stringExtra4.length() - 1)) : C33154n.m134641f(stringExtra4));
        resource.setContent(C41243d.m166798a().m107913D(resWeb));
        ArrayList arrayList = new ArrayList();
        arrayList.add(C13449m.m51860u(resource, AccountManager.m97946E().m97969F()));
        this.f41760k1.m30384v(C41243d.m166798a().m107913D(arrayList));
    }

    /* renamed from: Lb */
    public final void m46773Lb() {
        startActivityForResult(new Intent(getContext(), (Class<?>) NoteLinkerActivity.class), f41737I1);
    }

    /* renamed from: Mb */
    public final boolean m46774Mb() {
        boolean z11 = this.f41754E1;
        if (!z11) {
            return z11;
        }
        if (((Boolean) C22775j0.m91366e(this.f86062i, C22784o.f84163e, Boolean.FALSE)).booleanValue()) {
            C22784o.m91400F(this.f86062i, this.f41761l1);
            this.f41754E1 = true;
        }
        if (this.f41755f1.f25866o) {
            m46799uc(true);
            this.f41754E1 = true;
        } else {
            m46781Vb();
            this.f41754E1 = true;
            C26119y.m106911a0(getContext(), this.f41762m1);
            this.f41762m1.postDelayed(new RunnableC12115l(), 200L);
        }
        return this.f41754E1;
    }

    /* renamed from: Ob */
    public void m46775Ob() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putInt(C10883e.f36843a, C10883e.f36826J);
        C8107h.m31050e(this, NoteListResultFragment.class, bundle, 65317);
    }

    /* renamed from: Qb */
    public void m46776Qb() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86646D5(this.f86062i, 16, this.f41772w1));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f86062i, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* renamed from: Rb */
    public void m46777Rb() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000006");
        arrayList.add("100000017");
        arrayList.add("100000015");
        arrayList.add("100000021");
        Intent intentM84919ua = ResourceSelectorFragment.m84919ua(getActivity(), ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), 20, arrayList);
        if (intentM84919ua != null) {
            startActivityForResult(intentM84919ua, 65319);
        }
        C21592x.m85366d().m85374i(this.f41775z1);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: S9 */
    public int mo46778S9() {
        return C8207R.layout.fragment_html_editor;
    }

    /* renamed from: Sb */
    public void m46779Sb() {
        Intent intent = new Intent(this.f86062i, (Class<?>) TopicDiscussionActivity.class);
        intent.putExtra(C33665n.f128666z, new SelPersonInfo());
        intent.putExtra("camera", 257);
        intent.putExtra(C10883e.f36849d, C10883e.f36830N);
        startActivityForResult(intent, 65321);
    }

    /* renamed from: Tb */
    public final void m46780Tb() {
        if (((Boolean) C22775j0.m91366e(this.f86062i, C22784o.f84163e, Boolean.FALSE)).booleanValue()) {
            C22784o.m91400F(this.f86062i, this.f41761l1);
        } else if (this.f41755f1.f25866o) {
            m46799uc(false);
        } else {
            m46802yc(false);
            m46762t0();
        }
    }

    /* renamed from: Vb */
    public final void m46781Vb() {
        if (C26117w.m106865q(this.f41770u1) || this.f41770u1.equals("0")) {
            this.f41760k1.m30372j(new C12113j());
        } else {
            this.f41760k1.m30369g(new C12112i());
        }
    }

    /* renamed from: Wb */
    public final void m46782Wb(final String attachemts) {
        this.f41760k1.m30371i(new C12105b(attachemts));
    }

    /* renamed from: Yb */
    public final String m46783Yb(String description) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("typeflag", C23252g.f85769v);
            jSONObject.put(C39569b.a.f143600m, description);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: dc */
    public void m46786dc() {
        WebClient webClient = this.f86071r;
        if (webClient != null) {
            webClient.m106547q();
        }
    }

    /* renamed from: fc */
    public void mo46732fc() {
        if (this.f41755f1 != null) {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("list_tools", (ArrayList) this.f41773x1);
            this.f41755f1.setArguments(bundle);
        }
    }

    /* renamed from: gc */
    public final void m46788gc(Course course, ArrayList<Knowledge> chapterList) {
        if (chapterList != null && chapterList.size() > 0) {
            ArrayList<Knowledge> arrayList = new ArrayList<>();
            course.chapterList = arrayList;
            arrayList.addAll(chapterList);
        }
        course.chaptertype = 1;
        course.chapterMap = new HashMap<>();
        course.chapterRootList = new ArrayList<>();
        this.f41760k1.m30376n(C41243d.m166798a().m107913D(course));
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return this.f41754E1;
    }

    /* renamed from: hc */
    public final void m46789hc(String url) {
        this.f41760k1.m30381s(url);
    }

    /* renamed from: ic */
    public final void m46790ic(ArrayList<Parcelable> listSelected) {
        if (listSelected == null || listSelected.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Parcelable> it = listSelected.iterator();
        while (it.hasNext()) {
            Parcelable next = it.next();
            if (next instanceof NoteBook) {
                List<Attachment> listM54310f = C14130c.m54310f(this.f86062i, (NoteBook) next);
                if (listM54310f != null && !listM54310f.isEmpty()) {
                    arrayList.addAll(listM54310f);
                }
            } else if ((next instanceof Note) || (next instanceof NoteInfo)) {
                Attachment attachmentM51837a = C13449m.m51837a(this.f86062i, (Note) next, AccountManager.m97946E().m97969F());
                if (attachmentM51837a != null) {
                    arrayList.add(attachmentM51837a);
                }
            }
        }
        this.f41760k1.m30385w(C41243d.m166798a().m107913D(arrayList));
    }

    /* renamed from: kc */
    public final void m46791kc(final List<Resource> listSelected) {
        if (listSelected == null || listSelected.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = listSelected.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51860u = C13449m.m51860u(it.next(), AccountManager.m97946E().m97969F());
            if (attachmentM51860u != null) {
                arrayList.add(attachmentM51860u);
            }
        }
        this.f41760k1.m30384v(C41243d.m166798a().m107913D(arrayList));
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        this.f86069p.postDelayed(new RunnableC12123t(), 100L);
    }

    /* renamed from: mc */
    public final void m46793mc() {
        Intent intent = new Intent(this.f86062i, (Class<?>) MyClassListFragment.class);
        intent.putExtra("choiceModel", true);
        intent.putExtra("mSelectedFixedItemList", new ArrayList());
        intent.putExtra("selectedItems", new ArrayList());
        C37442g.m153806d(this, intent, 62248);
    }

    /* renamed from: nc */
    public final void m46794nc() {
        Intent intent = new Intent(this.f86062i, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("url", this.f41750A1);
        intent.putExtra("title", "");
        intent.putExtra("useClientTool", 1);
        startActivityForResult(intent, 65328);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        ArrayList parcelableArrayListExtra;
        ArrayList parcelableArrayListExtra2;
        EditorDiscussionResult editorDiscussionResult;
        ArrayList parcelableArrayListExtra3;
        DataHolder dataHolderM31229e;
        Collection<? extends Parcelable> collection;
        Parcelable[] parcelableArrayExtra;
        List<Uri> arrayList = new ArrayList<>();
        boolean zIsChooseOriginal = false;
        if (requestCode == 62241 && data != null) {
            JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
            if (jCameraResult != null) {
                int optMode = jCameraResult.getOptMode();
                if (optMode == 1) {
                    List<Uri> imageUris = jCameraResult.getImageUris();
                    if (imageUris == null || imageUris.isEmpty()) {
                        return;
                    } else {
                        arrayList.addAll(imageUris);
                    }
                } else if (optMode == 2) {
                    m46737Ac(jCameraResult.getVideoUri());
                }
            }
        } else if (requestCode == 62242) {
            if (resultCode == -1 && data != null) {
                AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
                zIsChooseOriginal = albumResultM27595e.isChooseOriginal();
                List<Uri> selectedList = albumResultM27595e.getSelectedList();
                if (selectedList.isEmpty()) {
                    return;
                } else {
                    arrayList.addAll(selectedList);
                }
            }
        } else if (requestCode == 20565) {
            if (data != null) {
                String stringExtra = data.getStringExtra("Vaule");
                if (!C26117w.m106867s(stringExtra)) {
                    try {
                        JSONObject jSONObject = new JSONObject(stringExtra);
                        this.f41760k1.m30363E(jSONObject.optString("callbackName") + "(" + jSONObject.optString("args") + ")");
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        } else if (requestCode == 62247) {
            if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                ArrayList arrayList2 = new ArrayList();
                for (CxFile cxFile : cxFileArr) {
                    arrayList2.add(cxFile.uri());
                }
                UploadParams uploadParams = new UploadParams();
                uploadParams.setDestination("/Upload-Files");
                uploadParams.setMode(2);
                uploadParams.setMirrorConfig(this.f41769t1);
                startActivityForResult(C10363n.m39540a(getContext(), arrayList2, uploadParams), f41739K1);
            }
        } else if (requestCode == 62257 || requestCode == 62256) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("data")) != null && !parcelableArrayListExtra.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it = parcelableArrayListExtra.iterator();
                while (it.hasNext()) {
                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) it.next();
                    CloudInfo cloudInfo = new CloudInfo();
                    cloudInfo.name = cloudDiskFile1.getName();
                    cloudInfo.size = cloudDiskFile1.getSize();
                    cloudInfo.objectid = cloudDiskFile1.getObjectId();
                    cloudInfo.isMirror = this.f41769t1.getIsMirror();
                    cloudInfo.filetype = C39260c.m159710c(cloudDiskFile1.getName());
                    if (this.f41769t1.getIsMirror() == 1) {
                        cloudInfo.fid = this.f41769t1.getFid();
                        cloudInfo.mirrorConfig = C2987b.m4488i(this.f41769t1.getFid());
                    }
                    arrayList3.add(cloudInfo);
                }
                String strM107913D = C41243d.m166798a().m107913D(arrayList3);
                if (this.f41767r1 == 1) {
                    Mirror mirrorM32294a = C8528c.m32294a(this.f41768s1);
                    if (mirrorM32294a != null) {
                        this.f41760k1.m30378p("cloud", strM107913D, mirrorM32294a.getCsDomain());
                    }
                } else {
                    this.f41760k1.m30377o(strM107913D);
                }
            }
        } else if (requestCode == 65317) {
            if (resultCode == -1 && data != null) {
                String stringExtra2 = data.getStringExtra("_note_data_holder_id");
                ArrayList<Parcelable> arrayList4 = new ArrayList<>();
                if (!C26117w.m106867s(stringExtra2) && (dataHolderM31229e = DataHolder.m31229e(stringExtra2, SelectNoteData.class)) != null && (collection = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                    arrayList4.addAll(collection);
                }
                m46790ic(arrayList4);
            }
        } else if (requestCode == 65320) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra3 = data.getParcelableArrayListExtra("attachmentList")) != null) {
                this.f41760k1.m30387y(C41243d.m166798a().m107913D(parcelableArrayListExtra3));
            }
        } else if (requestCode == 65321) {
            if (resultCode == -1 && data != null && (editorDiscussionResult = (EditorDiscussionResult) data.getParcelableExtra("EDResult")) != null) {
                this.f41760k1.m30382t(C41243d.m166798a().m107913D(editorDiscussionResult));
            }
        } else if (requestCode == 65331) {
            if (resultCode == -1) {
                m46737Ac(data.getData());
            }
        } else if (requestCode == 65332) {
            if (resultCode == -1) {
                m46737Ac(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
            }
        } else if (requestCode == 65328) {
            if (resultCode == -1) {
                String stringExtra3 = data.getStringExtra("value");
                ArrayList arrayList5 = new ArrayList();
                if (!TextUtils.isEmpty(stringExtra3)) {
                    try {
                        JSONArray jSONArray = new JSONArray(new JSONObject(stringExtra3).optString(C39569b.a.f143600m));
                        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                            if (jSONObjectOptJSONObject != null) {
                                ResoureKuInfo resoureKuInfo = new ResoureKuInfo();
                                resoureKuInfo.setAttachmentType(32);
                                AttDababase attDababase = new AttDababase();
                                attDababase.setDataSize(jSONObjectOptJSONObject.getInt("dataSize"));
                                attDababase.setDataName(jSONObjectOptJSONObject.getString("dataName"));
                                attDababase.setDataType(jSONObjectOptJSONObject.getString("dataType"));
                                attDababase.setObjectid(jSONObjectOptJSONObject.getString("objectid"));
                                resoureKuInfo.setAtt_dababase(attDababase);
                                arrayList5.add(resoureKuInfo);
                            }
                        }
                        if (arrayList5.size() > 0) {
                            this.f41760k1.m30388z(C41243d.m166798a().m107913D(arrayList5));
                        }
                    } catch (JSONException e12) {
                        e12.printStackTrace();
                    }
                }
            }
        } else if (requestCode == 62248) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra2 = data.getParcelableArrayListExtra("attachmentList")) != null && !parcelableArrayListExtra2.isEmpty()) {
                this.f41760k1.m30383u(C41243d.m166798a().m107913D(parcelableArrayListExtra2));
            }
        } else if (requestCode == 62249 && resultCode == -1 && data != null) {
            m46772Kb(data);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m46746Jb(arrayList, zIsChooseOriginal);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C23913a.m97466G0(this.f41764o1);
        super.onDestroyView();
    }

    /* renamed from: pc */
    public List<String> m46795pc(String jsonStr) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(jsonStr);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string = jSONArray.getString(i11);
                if (string.equals("work")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_test));
                } else if (string.equals("cloud")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_yun_pan));
                } else if (string.equals("file")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_file));
                } else if (string.equals("note")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_note));
                } else if (string.equals("image")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_aubum));
                } else if (string.equals("camera")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_take_pic));
                } else if (string.equals("chapter")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_select_chapter));
                } else if (string.equals("qa")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_qa));
                } else if (string.equals("audio")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_voice));
                } else if (string.equals("bbs")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_topic));
                } else if (string.equals("video")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_video));
                } else if (string.equals("resourceLibrary")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_resoure_ku));
                } else if (string.equals("microCourse")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_microcourse));
                } else if (string.equals("cx_copy_link")) {
                    arrayList.add(getResources().getString(C8207R.string.attach_linker));
                } else if (string.equals("experience")) {
                    arrayList.add(getResources().getString(C7662R.string.attach_experience));
                }
            }
            return arrayList;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: qc */
    public void mo46733qc(String attachments, String conent) {
        String strTrim = this.f41762m1.getText().toString().trim();
        if (C26117w.m106867s(strTrim)) {
            C6518a.m23606k(getContext(), "标题不能为空").m23623s();
            m46802yc(true);
            return;
        }
        String strM86678F7 = C21883s.m86678F7();
        HashMap<String, Object> map = new HashMap<>();
        if (!C26117w.m106867s(attachments)) {
            map.put("attachments", attachments);
        }
        map.put("cardid", this.f41770u1);
        map.put("courseid", this.f41772w1);
        map.put("knowledgeid", this.f41771v1);
        map.put("title", strTrim);
        map.put("content", conent);
        map.put("params", this.f41763n1);
        if (!C26117w.m106867s(this.f41765p1)) {
            map.put("unitid", this.f41765p1);
        }
        if (!C26117w.m106867s(this.f41766q1)) {
            map.put("cpi", this.f41766q1);
        }
        C11581i.m44492c().m44497g(strM86678F7, map).observe(this, new C12106c());
    }

    /* renamed from: sc */
    public final void m46797sc(String description) {
        m93507Ha("CLIENT_WEB_EXTRAINFO", m46783Yb(description));
    }

    @Subscribe
    public void showMenu(C38136c editorMenuEvent) {
        if (this.f86062i != editorMenuEvent.m157006a()) {
            return;
        }
        List<MenuInfoList> list = this.f41752C1;
        if (list != null && list.size() > 0) {
            this.f41752C1.clear();
        }
        this.f41752C1 = (List) C41243d.m166798a().m107936s(editorMenuEvent.m157007b(), new C12124u().m2969g());
        MenuInfoList menuInfoList = new MenuInfoList();
        menuInfoList.menu = f41743O1;
        menuInfoList.option = "option";
        this.f41752C1.add(menuInfoList);
        m46801wc();
    }

    /* renamed from: tc */
    public void m46798tc() {
        WebClient webClient = this.f86071r;
        if (webClient != null) {
            webClient.m106528K();
        }
    }

    /* renamed from: uc */
    public void m46799uc(final boolean isBack) {
        CustomerDialog customerDialog = new CustomerDialog(this.f86062i);
        customerDialog.m24883z(C7662R.string.recode_not_finish_message);
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC12116m(isBack));
        customerDialog.show();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: v */
    public void mo29800v() {
        this.f41755f1.f25866o = false;
        this.f41757h1.setVisibility(8);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: w2 */
    public void mo29803w2() {
        this.f41755f1.f25867p = true;
    }

    /* renamed from: wc */
    public final void m46801wc() {
        View viewInflate = LayoutInflater.from(this.f86062i).inflate(C8207R.layout.pw_editor_options, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(C8207R.color.transparent)));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setAnimationStyle(C25727R.style.popup_window);
        viewInflate.findViewById(C8207R.id.viewContainer).setOnClickListener(new ViewOnClickListenerC12110g(popupWindow));
        popupWindow.showAtLocation(this.f41762m1, 81, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.lv_menu);
        listView.setAdapter((ListAdapter) new C12125v(this.f86062i));
        listView.setOnItemClickListener(new C12111h(popupWindow));
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: x */
    public void mo29805x(Attachment attachment) {
        if (attachment != null) {
            this.f41760k1.m30375m(C41243d.m166798a().m107913D(attachment));
        }
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(f41749U1);
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        this.f41755f1.f25866o = false;
        this.f41757h1.setVisibility(8);
        this.f41755f1.m30124o9();
    }

    /* renamed from: Pb */
    private void m46748Pb() {
        AlbumSelector.m27593c().m27601d(2).m27604g(9).m27605h(true).m27603f(new ArrayList()).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(this, 62242);
        C41939h.m169691c().m169698j();
    }

    /* renamed from: Ub */
    private void m46749Ub() {
        if (isAdded()) {
            getActivity().finish();
        }
    }

    /* renamed from: mb */
    public static /* synthetic */ void m46754mb(EditorForHtmlFragment editorForHtmlFragment, View view) {
        editorForHtmlFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        editorForHtmlFragment.m46780Tb();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: xc */
    private void m46768xc() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(f41749U1);
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        RecordVoiceFragment recordVoiceFragment = new RecordVoiceFragment();
        Bundle bundle = new Bundle();
        bundle.putString("record_uuid", this.f41764o1);
        bundle.putParcelable("mirrorConfig", this.f41769t1);
        recordVoiceFragment.setArguments(bundle);
        recordVoiceFragment.m97603p9(this);
        getChildFragmentManager().beginTransaction().add(C8207R.id.fl_footer_panel, recordVoiceFragment, f41749U1).commitAllowingStateLoss();
        OperationBottomFragment operationBottomFragment = this.f41755f1;
        operationBottomFragment.f25866o = false;
        operationBottomFragment.f25867p = false;
        operationBottomFragment.m30130u9();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Y */
    public void mo29777Y() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(f41749U1);
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        C23913a.m97466G0(this.f41764o1);
        OperationBottomFragment operationBottomFragment = this.f41755f1;
        operationBottomFragment.f25866o = false;
        operationBottomFragment.m30124o9();
    }

    /* renamed from: bc */
    public final void m46784bc(Result result) {
        TData tData = (TData) result.getData();
        String str = "加载失败";
        if (tData.getData() != null) {
            if (tData.getData() != null && !((List) tData.getData()).isEmpty()) {
                if (((List) tData.getData()).get(0) != null && ((EditorDataInfo) ((List) tData.getData()).get(0)).getName() != null) {
                    this.f41762m1.setText(((EditorDataInfo) ((List) tData.getData()).get(0)).getName());
                }
                List<EditorDataInfo.CardList> data = ((EditorDataInfo) ((List) tData.getData()).get(0)).getCard().getData();
                if (data != null && !data.isEmpty()) {
                    for (EditorDataInfo.CardList cardList : data) {
                        if (C26117w.m106852d(this.f41770u1, cardList.getId())) {
                            m46797sc(cardList.getDescription());
                        }
                    }
                }
                m46802yc(true);
                this.f41760k1.m30379q("请输入正文");
                EditText editText = this.f41762m1;
                editText.setSelection(editText.getText().length());
                this.f41762m1.setFocusable(true);
                this.f41762m1.setFocusableInTouchMode(true);
                this.f41762m1.requestFocus();
                new Timer().schedule(new C12108e(), 300L);
                return;
            }
            m46786dc();
            String errorMsg = tData.getErrorMsg();
            if (!C26117w.m106865q(errorMsg)) {
                str = errorMsg;
            }
            C6518a.m23606k(this.f86062i, str).m23623s();
            return;
        }
        m46786dc();
        C6518a.m23606k(this.f86062i, "加载失败").m23623s();
    }

    /* renamed from: ec */
    public void m46787ec() {
        this.f41763n1 = (String) getArguments().get("params");
        this.f41774y1 = (String) getArguments().get("conf");
        this.f41765p1 = getArguments().getString("unitId");
        this.f41766q1 = getArguments().getString("personId");
        this.f41767r1 = getArguments().getInt("isMirror");
        this.f41768s1 = getArguments().getString("fid");
        String string = getArguments().getString("mirrorConfig", "");
        if (C33960f.m137129e(this.f41768s1)) {
            this.f41768s1 = AccountManager.m97946E().m97969F().getFid();
        }
        this.f41769t1 = new MirrorConfig(this.f41768s1, this.f41767r1, string);
        try {
            if (!C26117w.m106867s(this.f41763n1)) {
                JSONObject jSONObject = new JSONObject(this.f41763n1);
                this.f41770u1 = jSONObject.optString("cardid", "");
                this.f41771v1 = jSONObject.optString("knowledgeid");
                this.f41772w1 = jSONObject.optString("courseid");
            }
            if (!C26117w.m106867s(this.f41774y1)) {
                this.f41773x1 = m46795pc(new JSONObject(this.f41774y1).optString("tools"));
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if ((!C26117w.m106865q(this.f41770u1) && !this.f41770u1.equals("0")) || (!C26117w.m106865q(this.f41771v1) && !C26117w.m106852d("0", this.f41771v1))) {
            m46802yc(false);
        } else {
            m46802yc(true);
        }
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    public void initView(View view) {
        super.initView(view);
        if (this.f86070q == null) {
            this.f86070q = new WebViewerParams();
        }
        this.f41756g1 = (FrameLayout) C6783l.m24761k(view, C8207R.id.fl_footer);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: j1 */
    public void mo29785j1() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(f41749U1);
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        OperationBottomFragment operationBottomFragment = this.f41755f1;
        operationBottomFragment.f25866o = false;
        operationBottomFragment.m30124o9();
    }

    /* renamed from: lc */
    public final void m46792lc() {
        C11581i.m44492c().m44495e(this.f41771v1, this.f41772w1).observe(this, new C12107d());
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f41764o1 = UUID.randomUUID().toString();
        OperationBottomFragment operationBottomFragment = new OperationBottomFragment();
        this.f41755f1 = operationBottomFragment;
        operationBottomFragment.setArguments(getArguments());
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_footer, this.f41755f1).commitAllowingStateLoss();
        this.f41755f1.m30126q9(this);
        this.f41760k1 = new C7994m0(this.f86071r.m106541k());
        m46787ec();
        mo46732fc();
        this.f41762m1.setFocusable(true);
        this.f41762m1.setFocusableInTouchMode(true);
        this.f41762m1.requestFocus();
        this.f41762m1.setHint(getString(C8207R.string.course_chapter_add_chapter_title_hint));
        this.f41755f1.m30128s9(new C12114k());
        this.f41755f1.m30129t9(new C12117n());
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (m46774Mb()) {
            return true;
        }
        C26119y.m106911a0(getContext(), this.f41762m1);
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        view.getId();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        WebActionView rightWebAction2 = this.f86064k.getRightWebAction2();
        this.f41761l1 = rightWebAction2;
        rightWebAction2.setBackgroundColor(getResources().getColor(C8207R.color.bg_tm_color));
        this.f41761l1.setActionText(getString(C8207R.string.course_teacher_new_class_ok));
        this.f41761l1.setVisibility(0);
        this.f41761l1.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.editor.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditorForHtmlFragment.m46754mb(this.f41840a, view);
            }
        });
        EditText editText = (EditText) C6783l.m24761k(viewOnCreateView, C8207R.id.ed_editor_title);
        this.f41762m1 = editText;
        editText.addTextChangedListener(this.f41751B1);
        this.f41757h1 = (TextView) C6783l.m24761k(viewOnCreateView, C8207R.id.tvUploading);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: rc */
    public void m46796rc() {
        C13188j0.m50812b().m50816e(new C12119p());
        Bundle bundle = new Bundle();
        bundle.putInt("toolBar", 1);
        bundle.putInt("mode", 26929);
        C8107h.m31046a(getContext(), ResCourseFragment.class, bundle);
    }

    /* renamed from: vc */
    public final void m46800vc() {
        m46796rc();
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: ya */
    public void mo46330ya(WebView view, String url) {
        super.mo46330ya(view, url);
        if ((!C26117w.m106865q(this.f41770u1) && !this.f41770u1.equals("0")) || (!C26117w.m106865q(this.f41771v1) && !C26117w.m106852d("0", this.f41771v1))) {
            m46792lc();
        } else {
            this.f41760k1.m30379q(getResources().getString(C8207R.string.editor_insert_hint));
        }
    }

    /* renamed from: yc */
    public void m46802yc(boolean state) {
        if (isAdded()) {
            if (state) {
                this.f41761l1.setClickable(true);
                this.f41761l1.m93638e().setTextColor(getResources().getColor(C8207R.color.normal_blue));
            } else {
                this.f41761l1.setClickable(false);
                this.f41761l1.m93638e().setTextColor(getResources().getColor(C8207R.color.normal_gray));
            }
        }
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
