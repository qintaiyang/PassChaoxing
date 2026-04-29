package com.chaoxing.mobile.fanya.p229ui;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import ax.C2815a;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.PPTActiveController;
import com.chaoxing.fanya.aphone.C6930c;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.course.FolderChildListActivity;
import com.chaoxing.fanya.aphone.view.DialogC7400c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.CourseSetting;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttCourseDiscuss;
import com.chaoxing.mobile.chat.manager.C8722h0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8775r3;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.persistence.C11559b;
import com.chaoxing.mobile.fanya.C12262a;
import com.chaoxing.mobile.fanya.C12264c;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.C12276j;
import com.chaoxing.mobile.fanya.C12305n;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.SelectClazzPopupWindow;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.TaskItem;
import com.chaoxing.mobile.fanya.p229ui.C13188j0;
import com.chaoxing.mobile.fanya.persistence.C12310d;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.fanya.view.ClazzItem;
import com.chaoxing.mobile.fanya.viewmodel.ClassTaskViewModel;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.note.C17300b;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.BottomTool;
import com.chaoxing.mobile.webapp.ToolInfo;
import com.chaoxing.mobile.webapp.ToolType;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.bean.CourseBottomPanel;
import com.chaoxing.mobile.webapp.bean.ToolsBean;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.InterfaceC24744a;
import com.chaoxing.study.screencast.InterfaceC24745b;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.tencent.open.SocialConstants;
import cu.C32300a;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import ie.C33967m;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jm.C35163c;
import mh.C37748b;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p065ce.C3185a;
import p1063wv.C41243d;
import p1156zg.C41939h;
import p514df.C32548f;
import p514df.C32554i;
import p584ft.C33154n;
import p716kf.C35305a;
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p748lo.C37487b0;
import p878q9.C39258a;
import p899qv.C39327a;
import p921rh.C39569b;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassTaskActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: C0 */
    public static final int f43156C0 = 3;

    /* renamed from: P */
    public static final int f43157P = 32800;

    /* renamed from: P0 */
    public static int f43158P0 = 39321;

    /* renamed from: Q */
    public static final int f43159Q = 32801;

    /* renamed from: R */
    public static final int f43160R = 32803;

    /* renamed from: S */
    public static final int f43161S = 32804;

    /* renamed from: T */
    public static final int f43162T = 32805;

    /* renamed from: U */
    public static final int f43163U = 32806;

    /* renamed from: V */
    public static final int f43164V = 32807;

    /* renamed from: V0 */
    public static final String f43165V0 = "active_data";

    /* renamed from: W */
    public static final int f43166W = 32808;

    /* renamed from: W0 */
    public static final String f43167W0 = "sp_course_task_";

    /* renamed from: X */
    public static final int f43168X = 32816;

    /* renamed from: X0 */
    public static final String f43169X0 = "chat_active_data";

    /* renamed from: Y */
    public static final int f43170Y = 32817;

    /* renamed from: Y0 */
    public static final String f43171Y0 = "sp_chat_course_task_";

    /* renamed from: Z */
    public static final int f43172Z = 32818;

    /* renamed from: a0 */
    public static final int f43173a0 = 0;

    /* renamed from: b0 */
    public static final int f43174b0 = 1;

    /* renamed from: c0 */
    public static final int f43175c0 = 2;

    /* renamed from: A */
    public C8775r3 f43176A;

    /* renamed from: B */
    public boolean f43177B;

    /* renamed from: I */
    public String f43184I;

    /* renamed from: J */
    public CourseQrCode f43185J;

    /* renamed from: K */
    public DialogC7400c f43186K;

    /* renamed from: a */
    public RelativeLayout f43191a;

    /* renamed from: b */
    public View f43192b;

    /* renamed from: c */
    public View f43193c;

    /* renamed from: d */
    public TextView f43194d;

    /* renamed from: e */
    public RadioButton f43195e;

    /* renamed from: f */
    public RadioButton f43196f;

    /* renamed from: g */
    public ImageView f43197g;

    /* renamed from: h */
    public ViewFlipper f43198h;

    /* renamed from: i */
    public LinearLayout f43199i;

    /* renamed from: j */
    public TextView f43200j;

    /* renamed from: k */
    public ImageView f43201k;

    /* renamed from: l */
    public Clazz f43202l;

    /* renamed from: m */
    public Course f43203m;

    /* renamed from: o */
    public Context f43205o;

    /* renamed from: p */
    public ClassPPTFragment f43206p;

    /* renamed from: q */
    public ClassTaskFragment f43207q;

    /* renamed from: s */
    public int f43209s;

    /* renamed from: u */
    public boolean f43211u;

    /* renamed from: v */
    public CToolbar f43212v;

    /* renamed from: w */
    public C17300b f43213w;

    /* renamed from: x */
    public ClassTaskViewModel f43214x;

    /* renamed from: y */
    public CourseAuthority f43215y;

    /* renamed from: z */
    public String f43216z;

    /* renamed from: n */
    public int f43204n = 0;

    /* renamed from: r */
    public int f43208r = -1;

    /* renamed from: t */
    public int f43210t = 1;

    /* renamed from: C */
    public CToolbar.InterfaceC8173c f43178C = new C12582h0();

    /* renamed from: D */
    public final C3185a.c f43179D = new C12584i0();

    /* renamed from: E */
    public SelectClazzPopupWindow f43180E = null;

    /* renamed from: F */
    public List<TaskItem> f43181F = new ArrayList();

    /* renamed from: G */
    public C12305n f43182G = null;

    /* renamed from: H */
    public boolean f43183H = false;

    /* renamed from: L */
    public C21592x.a f43187L = new C12589m();

    /* renamed from: M */
    public C8775r3.m f43188M = new C12595s();

    /* renamed from: N */
    public InterfaceC24745b f43189N = new C12570b0();

    /* renamed from: O */
    public int f43190O = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$a */
    public class C12567a implements SelectClazzPopupWindow.InterfaceC12254f {

        /* renamed from: a */
        public final /* synthetic */ List f43217a;

        public C12567a(final List val$list) {
            this.f43217a = val$list;
        }

        @Override // com.chaoxing.mobile.fanya.SelectClazzPopupWindow.InterfaceC12254f
        /* renamed from: a */
        public void mo47270a() {
            ClassTaskActivity.this.m48666S6();
        }

        @Override // com.chaoxing.mobile.fanya.SelectClazzPopupWindow.InterfaceC12254f
        /* renamed from: b */
        public void mo47271b() {
            ClassTaskActivity.this.m48680V6(this.f43217a);
        }

        @Override // com.chaoxing.mobile.fanya.SelectClazzPopupWindow.InterfaceC12254f
        public void onDismiss() {
            ClassTaskActivity.this.m48661Q8(1);
        }

        @Override // com.chaoxing.mobile.fanya.SelectClazzPopupWindow.InterfaceC12254f
        /* renamed from: c */
        public void mo47272c(ClazzItem item) {
            if (C26117w.m106852d(item.getItemId(), "-100")) {
                ClassTaskActivity.this.m48666S6();
            } else {
                ClassTaskActivity.this.m48736m6(item);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$a0 */
    public class C12568a0 implements InterfaceC24744a {

        /* renamed from: a */
        public final /* synthetic */ boolean f43219a;

        public C12568a0(final boolean val$checkStatus) {
            this.f43219a = val$checkStatus;
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: a */
        public void mo33693a(int state) {
            ClassTaskActivity.this.m48649M7(state, this.f43219a);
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
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$b */
    public class C12569b implements C12305n.f {
        public C12569b() {
        }

        @Override // com.chaoxing.mobile.fanya.C12305n.f
        /* renamed from: a */
        public void mo47499a() {
            ClassTaskActivity.this.m48783h9();
        }

        @Override // com.chaoxing.mobile.fanya.C12305n.f
        /* renamed from: b */
        public void mo47500b(TaskItem item) {
            ClassTaskActivity.this.m48630G6(item);
        }

        @Override // com.chaoxing.mobile.fanya.C12305n.f
        /* renamed from: c */
        public void mo47501c() {
            ClassTaskActivity.this.m48767x8();
        }

        @Override // com.chaoxing.mobile.fanya.C12305n.f
        public void onDismiss() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$b0 */
    public class C12570b0 implements InterfaceC24745b {
        public C12570b0() {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24745b
        /* renamed from: a */
        public void mo25595a(int state) {
            ClassTaskActivity.this.f43208r = state;
            ClassTaskActivity.this.m48652N8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$c */
    public class C12571c implements Observer<C32518b<DataModel<CourseBottomPanel>>> {
        public C12571c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseBottomPanel>> response) {
            DataModel<CourseBottomPanel> dataModel;
            String url;
            if (!response.m132375f()) {
                if (response.m132376g()) {
                    if (response.f125855c.getResult() == 1 && (dataModel = response.f125855c) != null && dataModel.getData() != null) {
                        CourseBottomPanel data = response.f125855c.getData();
                        C33967m.m137187A(ClassTaskActivity.this, "sp_course_task_", "active_data_" + AccountManager.m97946E().m97969F().getPuid(), C0133a.m642g(data));
                        List listM48727j7 = ClassTaskActivity.this.m48727j7(response.f125855c.getData());
                        ClassTaskActivity classTaskActivity = ClassTaskActivity.this;
                        if (data.getMenuButton() == null) {
                            url = null;
                        } else {
                            url = data.getMenuButton().getUrl();
                        }
                        classTaskActivity.f43184I = url;
                        ClassTaskActivity.this.f43181F.clear();
                        ClassTaskActivity.this.f43181F.addAll(listM48727j7);
                        if (ClassTaskActivity.this.f43182G != null) {
                            ClassTaskActivity.this.f43182G.m47498m(ClassTaskActivity.this.f43181F);
                        }
                    }
                    ClassTaskActivity.this.f43183H = true;
                    return;
                }
                if (response.m132373d()) {
                    ClassTaskActivity.this.f43183H = false;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$c0 */
    public class C12572c0 extends C2815a<List<Resource>> {
        public C12572c0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$d */
    public class C12573d implements Observer<C32518b<DataModel<CourseBottomPanel>>> {
        public C12573d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseBottomPanel>> response) {
            if (response.m132375f()) {
                ClassTaskActivity.this.f43192b.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
                if (response.f125855c.getResult() == 1) {
                    ClassTaskActivity.this.m48776J7(response.f125855c.getData());
                    return;
                } else {
                    ClassTaskActivity.this.m48780e9(false);
                    return;
                }
            }
            if (response.m132373d()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
                ClassTaskActivity.this.m48780e9(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$d0 */
    public class C12574d0 implements Observer<Course> {
        public C12574d0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                course.isMirror = ClassTaskActivity.this.f43203m.isMirror;
                course.fid = ClassTaskActivity.this.f43203m.fid;
                ClassTaskActivity.this.f43203m = course;
                C11559b.m44301l(ClassTaskActivity.this).m44310o(ClassTaskActivity.this.f43203m);
                ClassTaskActivity classTaskActivity = ClassTaskActivity.this;
                classTaskActivity.m48642K7(classTaskActivity.f43203m);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$e */
    public class C12575e implements Observer<C32518b<DataModel<CourseBottomPanel>>> {
        public C12575e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseBottomPanel>> response) {
            if (response.m132375f()) {
                ClassTaskActivity.this.f43192b.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
                if (response.f125855c.getResult() == 1) {
                    ClassTaskActivity.this.m48651N7(response.f125855c.getData());
                    return;
                } else {
                    ClassTaskActivity.this.m48780e9(true);
                    return;
                }
            }
            if (response.m132373d()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
                ClassTaskActivity.this.m48780e9(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$e0 */
    public class C12576e0 implements Observer<Boolean> {
        public C12576e0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            ClassTaskActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$f */
    public class DialogInterfaceOnClickListenerC12577f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12577f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassTaskActivity.this.m48668S8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$f0 */
    public class C12578f0 extends C2815a<List<Clazz>> {
        public C12578f0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$g */
    public class C12579g implements Observer<Course> {
        public C12579g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                course.isMirror = ClassTaskActivity.this.f43203m.isMirror;
                course.fid = ClassTaskActivity.this.f43203m.fid;
                ClassTaskActivity.this.f43203m = course;
            }
            ClassTaskActivity.this.m48613A8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$g0 */
    public class C12580g0 implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f43232a;

        public C12580g0(final JSONObject val$joClazz) {
            this.f43232a = val$joClazz;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            this.f43232a.put(ChatTableChatsProperty.CHAT_ID, ClassTaskActivity.this.f43202l.chatid);
            this.f43232a.put("id", ClassTaskActivity.this.f43202l.f23564id);
            this.f43232a.put("bbsid", ClassTaskActivity.this.f43202l.bbsid);
            this.f43232a.put("name", ClassTaskActivity.this.f43202l.name);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", ClassTaskActivity.this.f43203m.f23564id);
            jSONObject.put("teacherfactor", ClassTaskActivity.this.f43203m.teacherfactor);
            jSONObject.put("name", ClassTaskActivity.this.f43203m.name);
            jSONObject.put("imageurl", ClassTaskActivity.this.f43203m.imageurl);
            jSONObject.put("isMirror", ClassTaskActivity.this.f43203m.isMirror);
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONArray);
            this.f43232a.put("course", jSONObject2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$h */
    public class C12581h implements C13188j0.a {
        public C12581h() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13188j0.a
        /* renamed from: a */
        public void mo26205a(Course course, ArrayList<Knowledge> chapterList) {
            ClassTaskActivity classTaskActivity = ClassTaskActivity.this;
            classTaskActivity.m48721i6(classTaskActivity.f43203m.f23564id, ClassTaskActivity.this.f43202l.f23564id, course, chapterList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$h0 */
    public class C12582h0 implements CToolbar.InterfaceC8173c {
        public C12582h0() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) throws Resources.NotFoundException {
            if (view == ClassTaskActivity.this.f43212v.getLeftAction()) {
                ClassTaskActivity.this.onBackPressed();
            } else if (view == ClassTaskActivity.this.f43212v.getRightAction()) {
                if (ClassTaskActivity.this.f43204n == 2) {
                    ClassTaskActivity.this.m48643K8();
                } else {
                    ClassTaskActivity.this.m48775F7();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$i */
    public class C12583i implements Observer<C32518b<Result>> {
        public C12583i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                ClassTaskActivity.this.f43192b.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
                ClassTaskActivity.this.m48636I7(response);
            } else if (response.m132373d()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$i0 */
    public class C12584i0 implements C3185a.c {
        public C12584i0() {
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String item) {
            if (Objects.equals(ClassTaskActivity.this.getResources().getString(C8207R.string.course_teacher_manage), item)) {
                ClassTaskActivity.this.m48784o8();
            } else if (Objects.equals(ClassTaskActivity.this.getResources().getString(C8207R.string.course_teacher_recyle), item)) {
                ClassTaskActivity.this.m48775F7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$j */
    public class DialogInterfaceOnClickListenerC12585j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12585j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassTaskActivity.this.m48719h8(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$j0 */
    public class C12586j0 implements Observer<C32518b<DataModel<CourseQrCode>>> {
        public C12586j0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseQrCode>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<CourseQrCode> dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getData() != null) {
                        ClassTaskActivity.this.f43185J = apiResponse.f125855c.getData();
                        ClassTaskActivity.this.m48698b9();
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$k */
    public class C12587k implements Observer<CourseAuthority> {
        public C12587k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority authoritie) {
            ClassTaskActivity.this.f43215y = authoritie;
            ClassTaskActivity.this.f43214x.m51064z(ClassTaskActivity.this.f43215y);
            if (ClassTaskActivity.this.f43207q == null || !ClassTaskActivity.this.f43207q.isAdded()) {
                return;
            }
            ClassTaskActivity.this.f43207q.m49108Ib();
            ClassTaskActivity.this.f43207q.m49110Kb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$l */
    public class C12588l implements Observer<List<Object>> {
        public C12588l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList == null || selectedCloudList.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : selectedCloudList) {
                if (obj instanceof CloudDiskFile1) {
                    arrayList.add(C10355f0.m39500q((CloudDiskFile1) obj, AccountManager.m97946E().m97969F()));
                } else if (obj instanceof Resource) {
                    arrayList.add((Resource) obj);
                }
            }
            ClassTaskActivity.this.m48726j6(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$m */
    public class C12589m implements C21592x.a {
        public C12589m() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> listSelected) {
            ClassTaskActivity.this.m48726j6(listSelected);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$n */
    public class C12590n implements C12262a.a {
        public C12590n() {
        }

        @Override // com.chaoxing.mobile.fanya.C12262a.a
        /* renamed from: a */
        public void mo36509a(List<ClassTask> chooseList) {
            ClassTaskActivity.this.m48665R8(chooseList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$o */
    public class C12591o implements Observer<C32518b<CourseBaseResponse>> {
        public C12591o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskActivity.this.f43192b.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
                if (apiResponse.f125855c.getResult() == 1) {
                    EventBus.getDefault().post(new C32548f(0));
                    C6518a.m23606k(ClassTaskActivity.this, apiResponse.f125855c.getMsg()).m23623s();
                    return;
                } else {
                    C6518a.m23606k(ClassTaskActivity.this, apiResponse.f125855c.getErrorMsg()).m23623s();
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$p */
    public class C12592p extends AbstractC33340c<CourseBaseResponse> {
        public C12592p() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$q */
    public class C12593q implements C6930c.a {
        public C12593q() {
        }

        @Override // com.chaoxing.fanya.aphone.C6930c.a
        /* renamed from: a */
        public void mo25616a(List<Resource> chooseList) {
            ClassTaskActivity.this.m48726j6(chooseList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$r */
    public class C12594r implements C16753a.c {
        public C12594r() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            ClassTaskActivity.this.m48764w6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$s */
    public class C12595s implements C8775r3.m {
        public C12595s() {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
        /* renamed from: N5 */
        public void mo32723N5(C8775r3.n videoInfo, String errorMsg) {
            ClassTaskActivity.this.f43176A.m33962H(ClassTaskActivity.this.f43188M);
        }

        @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
        /* renamed from: W3 */
        public void mo32724W3(C8775r3.n videoInfo, Attachment attachment) {
            EMMessage eMMessageCreateTxtSendMessage = EMMessage.createTxtSendMessage("[视频]", ClassTaskActivity.this.f43202l.chatid);
            eMMessageCreateTxtSendMessage.setChatType(EMMessage.ChatType.GroupChat);
            eMMessageCreateTxtSendMessage.setTo(ClassTaskActivity.this.f43202l.chatid);
            eMMessageCreateTxtSendMessage.setAttribute("to_chat", "");
            eMMessageCreateTxtSendMessage.setAttribute("temp_video_path", "");
            try {
                eMMessageCreateTxtSendMessage.setAttribute("attachment", new JSONObject(C41243d.m166798a().m107913D(attachment)));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            ChatRecordManager.m32558A1(ClassTaskActivity.this, eMMessageCreateTxtSendMessage, attachment);
            ClassTaskActivity.this.f43176A.m33962H(ClassTaskActivity.this.f43188M);
        }

        @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
        /* renamed from: G8 */
        public void mo32722G8(C8775r3.n videoInfo) {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
        /* renamed from: a9 */
        public void mo32725a9(C8775r3.n videoInfo) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$t */
    public class C12596t implements Observer<C32518b<Result>> {
        public C12596t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskActivity.this.f43192b.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
                Result result = apiResponse.f125855c;
                if (result != null) {
                    ClassTaskActivity.this.m48646L7(result);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$u */
    public class C12597u extends AbstractC33340c<Result> {
        public C12597u() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return ClassTaskActivity.this.m48639J8(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$v */
    public class C12598v implements InterfaceC22118e {
        public C12598v() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ClassTaskActivity.this.m48620D7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$w */
    public class C12599w implements Observer<C32518b<Result>> {
        public C12599w() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskActivity.this.f43192b.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
                Result result = apiResponse.f125855c;
                if (result != null) {
                    ClassTaskActivity.this.m48657P7(result);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$x */
    public class C12600x extends AbstractC33340c<Result> {
        public C12600x() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return ClassTaskActivity.this.m48639J8(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$y */
    public class C12601y implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ List f43254a;

        public C12601y(final List val$attachments) {
            this.f43254a = val$attachments;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassTaskActivity.this.f43192b.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
                Result result = apiResponse.f125855c;
                if (result != null) {
                    ClassTaskActivity.this.m48654O7(result, this.f43254a);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                ClassTaskActivity.this.f43192b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassTaskActivity$z */
    public class C12602z extends AbstractC33340c<Result> {
        public C12602z() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return ClassTaskActivity.this.m48639J8(responseBody.string());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M7 */
    public void m48649M7(int status, boolean refresh) {
        if (status != 2) {
            this.f43208r = status;
            ClassCastScreenManager.m101093h().m101121Z(this.f43208r);
        } else if (!refresh) {
            m48750r8();
        }
        m48652N8();
    }

    /* renamed from: P8 */
    private void m48658P8(int current_index, boolean refresh) {
        ClassTaskFragment classTaskFragment;
        ClassPPTFragment classPPTFragment;
        if (current_index == 0) {
            this.f43195e.setTextColor(this.f43205o.getResources().getColor(C8207R.color.blue_0099ff));
            this.f43196f.setTextColor(this.f43205o.getResources().getColor(C8207R.color.color_808080));
            this.f43198h.setDisplayedChild(0);
            if (!refresh || (classPPTFragment = this.f43206p) == null) {
                return;
            }
            classPPTFragment.m48405Fa(refresh, 1);
            return;
        }
        this.f43195e.setTextColor(this.f43205o.getResources().getColor(C8207R.color.color_808080));
        this.f43196f.setTextColor(this.f43205o.getResources().getColor(C8207R.color.blue_0099ff));
        this.f43198h.setDisplayedChild(1);
        if (!refresh || (classTaskFragment = this.f43207q) == null) {
            return;
        }
        classTaskFragment.m49116Ta();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j6 */
    public void m48726j6(List<Resource> listSelected) {
        if (C33960f.m137131g(listSelected)) {
            return;
        }
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12600x()).m135168c("https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154135d0(this.f43203m.f23564id, this.f43202l.f23564id, m48744p7(listSelected)).observe(this, new C12599w());
    }

    /* renamed from: k9 */
    private void m48732k9(TaskItem item) {
        File directory = C39258a.m159705g(this, "image", new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52642q(true);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        JCameraActivity.m58700j6(this, c13697b.m52626a(), 32805);
    }

    /* renamed from: z6 */
    private void m48773z6() {
        this.f43190O = 1;
        String strM140483n = C35305a.m140483n(null, 100);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(strM140483n);
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        if (message != null) {
            String string = message.getString("value");
            try {
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("typeflag");
                String strOptString2 = jSONObject.optString(C39569b.a.f143600m);
                if (!C26117w.m106852d(C23252g.f85768u, strOptString) && !C23252g.f85764q.equals(strOptString)) {
                    if (!C26117w.m106852d(C23252g.f85759l, strOptString) && !C23252g.f85763p.equals(strOptString)) {
                        if (C23252g.f85770w.equals(strOptString)) {
                            m48729k6(strOptString2);
                        }
                    }
                    m48659Q6(C10355f0.m39480g(string, AccountManager.m97946E().m97969F()));
                    return true;
                }
                m48726j6((List) C0133a.m638c(strOptString2, new C12572c0().m2969g()));
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return true;
    }

    /* renamed from: A6 */
    private void m48612A6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164661G1(), this.f43203m.f23564id, this.f43202l.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A8 */
    public void m48613A8() {
        Intent intent = new Intent(this, (Class<?>) CreateNoticeEditorActivity.class);
        Bundle bundle = new Bundle();
        ArrayList<Clazz> arrayList = new ArrayList<>();
        arrayList.add(this.f43202l);
        Course course = this.f43203m;
        if (course != null) {
            course.clazzList = arrayList;
        }
        bundle.putInt("mFrom", 1);
        C12265d.m47318b().m47322e("course", this.f43203m);
        bundle.putString("clazzId", this.f43202l.f23564id);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: B6 */
    private void m48614B6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164816p1(), this.f43203m.f23564id, this.f43202l.f23564id, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 1, 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: B8 */
    private void m48615B8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86748K2(this.f43203m.f23564id, this.f43202l.f23564id, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: C6 */
    private void m48617C6(TaskItem item) {
        Intent intentM84925xa = ResourceSelectorFragment.m84925xa(this, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false);
        if (intentM84925xa != null) {
            startActivityForResult(intentM84925xa, 32801);
        }
        C21592x.m85366d().m85374i(this.f43187L);
    }

    /* renamed from: C8 */
    private void m48618C8() {
        C22674c.m90871b(this, "作业", C37477c.m154042h(this.f43203m.f23564id, this.f43202l.f23564id, 1));
    }

    /* renamed from: D6 */
    private void m48619D6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164685M1(), this.f43203m.f23564id, this.f43202l.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: E6 */
    private void m48623E6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164821q1(), this.f43203m.f23564id, this.f43202l.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1, 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: E7 */
    private void m48624E7() {
        Clazz clazz = this.f43202l;
        String str = clazz.f23564id;
        Course course = this.f43203m;
        TeacherClassManagerActivity.m50362x7(this, str, course.f23564id, clazz.name, course.isMirror, this.f43215y);
    }

    /* renamed from: E8 */
    private void m48625E8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C37477c.m154054t(this.f43203m.f23564id, this.f43202l.f23564id));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: F6 */
    private void m48627F6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C40492a.m164808n3(this.f43203m.f23564id, this.f43202l.f23564id));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: F8 */
    private Course m48628F8(String ss2) {
        Course course = null;
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0);
            Course course2 = new Course();
            try {
                course2.f23564id = jSONObject.optString("id");
                course2.role = jSONObject.optInt("role");
                course2.bbsid = jSONObject.optString("bbsid");
                course2.name = jSONObject.optString("name");
                course2.description = jSONObject.optString("description");
                course2.imageurl = jSONObject.optString("imageurl");
                course2.infocontent = jSONObject.optString("infocontent");
                course2.teacherfactor = jSONObject.optString("teacherfactor");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clazz");
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("coursesetting");
                if (jSONObjectOptJSONObject2 != null) {
                    course2.coursesetting = (CourseSetting) C41243d.m166798a().m107935r(jSONObjectOptJSONObject2.toString(), CourseSetting.class);
                }
                if (jSONObjectOptJSONObject != null) {
                    Collection<? extends Clazz> arrayList = (List) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optString("data"), new C12578f0().m2969g());
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    ArrayList<Clazz> arrayList2 = new ArrayList<>();
                    course2.clazzList = arrayList2;
                    arrayList2.addAll(arrayList);
                }
                return course2;
            } catch (JSONException e11) {
                e = e11;
                course = course2;
                e.printStackTrace();
                return course;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: H6 */
    private void m48633H6(TaskItem item) {
        Course course = this.f43203m;
        C6930c.m25608c(this, "0", course.f23564id, course.name, true, "资料", 0, 36865, false, FolderChildListActivity.f22484B, course.isMirror, new C12593q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I7 */
    public void m48636I7(C32518b<Result> response) {
        Result result = response.f125855c;
        if (result != null) {
            if (result.getStatus() != 1) {
                C6518a.m23606k(this, response.f125855c.getMessage()).m23623s();
                return;
            }
            ClassTaskItem classTaskItem = new ClassTaskItem();
            if (response.f125855c.getData() != null) {
                ClassTask classTask = (ClassTask) response.f125855c.getData();
                classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_TASK);
                classTaskItem.setClassTask(classTask);
            }
            if (this.f43207q != null) {
                if (ClassCastScreenManager.m101093h().m101129m() == 1) {
                    this.f43207q.m49120ib(classTaskItem);
                }
                this.f43207q.m49117Ua(true);
            }
        }
    }

    /* renamed from: I8 */
    private Result m48637I8(String rawData) {
        Result result = new Result();
        result.setRawData(rawData);
        if (C26117w.m106867s(rawData)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("result") != 1) {
                result.setStatus(0);
                return result;
            }
            int iOptInt = jSONObject.optInt("data");
            result.setStatus(1);
            result.setData(Integer.valueOf(iOptInt));
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J8 */
    public Result m48639J8(String ss2) {
        Result result = new Result();
        result.setRawData(ss2);
        DataParser.parseObject(this, result, ClassTask.class);
        return result;
    }

    /* renamed from: K6 */
    private void m48641K6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164714T2(), this.f43203m.f23564id, this.f43202l.f23564id, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K7 */
    public void m48642K7(Course course) {
        ArrayList<Clazz> arrayList = course.clazzList;
        if (arrayList == null) {
            C6518a.m23606k(this, "该班级已被删除").m23623s();
            finish();
            return;
        }
        Course course2 = this.f43203m;
        course.isMirror = course2.isMirror;
        course.fid = course2.fid;
        this.f43203m = course;
        Iterator<Clazz> it = arrayList.iterator();
        while (it.hasNext()) {
            Clazz next = it.next();
            if (C26117w.m106852d(next.f23564id, this.f43202l.f23564id)) {
                this.f43202l = next;
                CourseAuthority courseAuthority = this.f43215y;
                if (courseAuthority == null) {
                    m48620D7();
                    m48677U7();
                    return;
                } else {
                    this.f43214x.m51064z(courseAuthority);
                    m48677U7();
                    return;
                }
            }
        }
        C6518a.m23606k(this, "该班级已被删除").m23623s();
        C37487b0.m154230T().m154273Q(this, m48742o7()).observe(this, new C12576e0());
        finish();
    }

    /* renamed from: L6 */
    private void m48645L6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164722V2(), this.f43203m.f23564id, this.f43202l.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), ""));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: L8 */
    private void m48647L8() {
        if (this.f43204n == 2) {
            this.f43212v.getRightAction().setActionIcon(this.f43212v.getIconMore());
        } else {
            this.f43212v.getRightAction().setActionText(getResources().getString(C8207R.string.course_teacher_recyle));
        }
        m48652N8();
        int i11 = this.f43204n;
        if (i11 == 1) {
            this.f43199i.setWeightSum(3.0f);
            this.f43194d.setVisibility(0);
            this.f43201k.setVisibility(0);
            this.f43200j.setVisibility(0);
            return;
        }
        if (i11 == 2) {
            this.f43199i.setWeightSum(3.0f);
            this.f43194d.setVisibility(0);
            this.f43201k.setVisibility(0);
            this.f43200j.setVisibility(0);
            return;
        }
        this.f43199i.setWeightSum(3.0f);
        this.f43194d.setVisibility(0);
        this.f43200j.setVisibility(0);
        this.f43201k.setVisibility(0);
    }

    /* renamed from: N6 */
    private void m48650N6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164836t1(), this.f43203m.f23564id, this.f43202l.f23564id));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N7 */
    public void m48651N7(CourseBottomPanel data) {
        if (data != null) {
            C33967m.m137187A(this, "sp_course_task_", "active_data_" + AccountManager.m97946E().m97969F().getPuid(), C0133a.m642g(data));
            List<TaskItem> listM48727j7 = m48727j7(data);
            this.f43184I = data.getMenuButton() == null ? null : data.getMenuButton().getUrl();
            this.f43181F.addAll(listM48727j7);
            m48778Y8();
        }
    }

    /* renamed from: P6 */
    private void m48656P6(TaskItem item) {
        startActivityForResult(new Intent(this, (Class<?>) NoteLinkerActivity.class), 32808);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q8 */
    public void m48661Q8(int up2) {
        this.f43212v.getTitleView().setText(this.f43202l.name);
        if (up2 == 0) {
            this.f43212v.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
        } else {
            this.f43212v.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        }
    }

    /* renamed from: R6 */
    private void m48663R6(Intent data) {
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
        arrayList.add(resource);
        m48726j6(arrayList);
    }

    /* renamed from: R7 */
    private void m48664R7() {
        Bundle bundle = new Bundle();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        ClassTaskFragment classTaskFragment = this.f43207q;
        if (classTaskFragment != null) {
            classTaskFragment.m49125yb(this.f43202l);
            this.f43207q.m49126zb(this.f43203m);
            m48658P8(1, false);
        } else {
            ClassTaskFragment classTaskFragmentM49091va = ClassTaskFragment.m49091va(bundle);
            this.f43207q = classTaskFragmentM49091va;
            classTaskFragmentM49091va.m49125yb(this.f43202l);
            this.f43207q.m49126zb(this.f43203m);
            supportFragmentManager.beginTransaction().replace(C8207R.id.flMissionRight, this.f43207q).commitAllowingStateLoss();
            m48658P8(1, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S6 */
    public void m48666S6() {
        Intent intent = new Intent(this, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f43203m.f23564id);
        bundle.putString("title", getString(C8207R.string.create_class_title));
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: T7 */
    private void m48672T7() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f43212v = cToolbar;
        cToolbar.setOnActionClickListener(this.f43178C);
        this.f43197g = (ImageView) findViewById(C8207R.id.iv_tab_bottom_img);
        this.f43198h = (ViewFlipper) findViewById(C8207R.id.vfMission);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rl_head);
        this.f43191a = relativeLayout;
        relativeLayout.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.viewLoading);
        this.f43192b = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.loading_view);
        this.f43193c = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f43195e = (RadioButton) findViewById(C8207R.id.rb_tab_ppt);
        this.f43196f = (RadioButton) findViewById(C8207R.id.rb_tab_task);
        this.f43200j = (TextView) findViewById(C8207R.id.mission_chat);
        this.f43201k = (ImageView) findViewById(C8207R.id.mission_add);
        this.f43194d = (TextView) findViewById(C8207R.id.mission_control);
        this.f43195e.setOnClickListener(this);
        this.f43196f.setOnClickListener(this);
        this.f43201k.setOnClickListener(this);
        this.f43200j.setOnClickListener(this);
        this.f43194d.setOnClickListener(this);
        this.f43199i = (LinearLayout) findViewById(C8207R.id.ll_bottom);
    }

    /* renamed from: U8 */
    private void m48678U8(int position) {
        int i11 = this.f43209s;
        TranslateAnimation translateAnimation = new TranslateAnimation(this.f43210t * i11, i11 * position, 0.0f, 0.0f);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(300L);
        this.f43197g.startAnimation(translateAnimation);
        this.f43210t = position;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V6 */
    public void m48680V6(List<ClazzItem> list) {
        Intent intent = new Intent(this, (Class<?>) CourseClassWindowSearchActivity.class);
        intent.putParcelableArrayListExtra("classInfos", (ArrayList) list);
        startActivityForResult(intent, 32816);
    }

    /* renamed from: V8 */
    private void m48681V8() {
        C13449m.m51832V(this, this.f43203m, this.f43185J);
    }

    /* renamed from: W6 */
    private void m48684W6(String name) {
        Intent intent = new Intent(this, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f43203m.f23564id);
        bundle.putString("clazzid", this.f43202l.f23564id);
        bundle.putString("clazzname", this.f43202l.name);
        bundle.putString("title", getString(C8207R.string.teacher_class_name));
        intent.putExtras(bundle);
        startActivityForResult(intent, 32800);
    }

    /* renamed from: X7 */
    public static void m48688X7(Context context, Clazz clazz, Course course, int from) {
        Intent intent = new Intent(context, (Class<?>) ClassTaskActivity.class);
        intent.putExtra("from", from);
        C12265d.m47318b().m47322e("course", course);
        C12265d.m47318b().m47322e("clazz", clazz);
        context.startActivity(intent);
    }

    /* renamed from: Y6 */
    private String m48690Y6(List<ClassTask> chooseList) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < chooseList.size(); i11++) {
            if (i11 == chooseList.size() - 1) {
                sb2.append(chooseList.get(i11).getAid());
            } else {
                sb2.append(chooseList.get(i11).getAid() + ",");
            }
        }
        return sb2.toString();
    }

    /* renamed from: Z6 */
    private List<ClazzItem> m48692Z6() {
        ArrayList arrayList = new ArrayList();
        ArrayList<Clazz> arrayList2 = this.f43203m.clazzList;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<Clazz> it = this.f43203m.clazzList.iterator();
            while (it.hasNext()) {
                Clazz next = it.next();
                ClazzItem clazzItem = new ClazzItem();
                if (C26117w.m106852d(next.f23564id, this.f43202l.f23564id)) {
                    clazzItem.setSelect(true);
                } else {
                    clazzItem.setSelect(false);
                }
                clazzItem.setItemId(next.f23564id);
                clazzItem.setTitle(next.name);
                clazzItem.setSubtitle(next.studentcount + "人");
                arrayList.add(clazzItem);
            }
            ClazzItem clazzItem2 = new ClazzItem();
            clazzItem2.setTitle(getResources().getString(C8207R.string.create_class_title));
            clazzItem2.setItemId("-100");
            arrayList.add(clazzItem2);
        }
        return arrayList;
    }

    /* renamed from: Z7 */
    public static void m48693Z7(Context context, Clazz clazz, String courseId, String courseName, int from) {
        Intent intent = new Intent(context, (Class<?>) ClassTaskActivity.class);
        intent.putExtra("from", from);
        Course course = new Course();
        course.f23564id = courseId;
        course.name = courseName;
        C12265d.m47318b().m47322e("course", course);
        C12265d.m47318b().m47322e("clazz", clazz);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b9 */
    public void m48698b9() {
        DialogC7400c dialogC7400c = this.f43186K;
        if (dialogC7400c != null && !dialogC7400c.isShowing()) {
            this.f43186K.m27495y(this.f43202l.f23564id);
            this.f43186K.m27494x(this.f43202l.name);
            this.f43186K.show();
            return;
        }
        DialogC7400c dialogC7400c2 = new DialogC7400c(this);
        this.f43186K = dialogC7400c2;
        dialogC7400c2.m27486p(this.f43185J);
        this.f43186K.m27495y(this.f43202l.f23564id);
        this.f43186K.m27494x(this.f43202l.name);
        this.f43186K.m27496z(this.f43203m);
        this.f43186K.m27479A(this.f43203m.name);
        this.f43186K.m27481C(true);
        this.f43186K.m27482D(false);
        this.f43186K.show();
    }

    /* renamed from: c7 */
    private Attachment m48701c7() {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(53);
        AttCourseDiscuss attCourseDiscuss = new AttCourseDiscuss();
        attCourseDiscuss.setBbsId(this.f43203m.bbsid);
        attCourseDiscuss.setClassId(this.f43202l.f23564id);
        attCourseDiscuss.setCourseId(this.f43203m.f23564id);
        attCourseDiscuss.setTitle(getResources().getString(C8207R.string.course_task_discuss));
        attCourseDiscuss.setCreatorId(this.f43203m.createrid);
        attCourseDiscuss.setCreatorName(this.f43203m.creator);
        attCourseDiscuss.setCreateTime(System.currentTimeMillis());
        attachment.setAtt_course_discuss(attCourseDiscuss);
        return attachment;
    }

    /* renamed from: c8 */
    public static void m48702c8(Context context, String clazzId, String courseId, int from) {
        Intent intent = new Intent(context, (Class<?>) ClassTaskActivity.class);
        Clazz clazz = new Clazz();
        clazz.f23564id = clazzId;
        intent.putExtra("from", from);
        Course course = new Course();
        course.f23564id = courseId;
        C12265d.m47318b().m47322e("course", course);
        C12265d.m47318b().m47322e("clazz", clazz);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: c9 */
    private void m48703c9() throws Resources.NotFoundException {
        if (this.f43203m.clazzList != null) {
            List<ClazzItem> listM48692Z6 = m48692Z6();
            SelectClazzPopupWindow selectClazzPopupWindow = new SelectClazzPopupWindow();
            this.f43180E = selectClazzPopupWindow;
            selectClazzPopupWindow.m47261c(this, listM48692Z6);
            this.f43180E.m47268j(new C12567a(listM48692Z6));
            this.f43180E.m47269k(this, this.f43212v);
            m48661Q8(0);
        }
    }

    /* renamed from: d8 */
    public static void m48705d8(Context context, String personId, String clazzId, String courseId, int from) {
        Intent intent = new Intent(context, (Class<?>) ClassTaskActivity.class);
        Clazz clazz = new Clazz();
        clazz.f23564id = clazzId;
        intent.putExtra("from", from);
        intent.putExtra("personId", personId);
        Course course = new Course();
        course.f23564id = courseId;
        C12265d.m47318b().m47322e("course", course);
        C12265d.m47318b().m47322e("clazz", clazz);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: d9 */
    private void m48706d9() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.close_ppt)).m24869N(getResources().getString(C8207R.string.screen_cast_status), new DialogInterfaceOnClickListenerC12585j()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: e8 */
    public static void m48709e8(Context context, String clazzId, String courseId, String courseName, int from) {
        Intent intent = new Intent(context, (Class<?>) ClassTaskActivity.class);
        Clazz clazz = new Clazz();
        clazz.f23564id = clazzId;
        intent.putExtra("from", from);
        Course course = new Course();
        course.f23564id = courseId;
        course.name = courseName;
        C12265d.m47318b().m47322e("course", course);
        C12265d.m47318b().m47322e("clazz", clazz);
        intent.setFlags(67108864);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: f9 */
    private void m48711f9() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.send_discuss)).m24869N(getResources().getString(C8207R.string.send), new DialogInterfaceOnClickListenerC12577f()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: g7 */
    private void m48714g7() {
        ArrayList<Clazz> arrayList = this.f43203m.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6932e.m25630l(this, this.f43203m.f23564id, this, true, new C12574d0());
        } else {
            this.f43214x.m51064z(this.f43215y);
        }
    }

    /* renamed from: g8 */
    private void m48715g8() {
        if (this.f43185J != null) {
            m48698b9();
        } else {
            ((InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154055A(this.f43203m.f23564id, this.f43202l.f23564id, "").observe(this, new C12586j0());
        }
    }

    /* renamed from: g9 */
    private void m48716g9() {
        this.f43214x.m51058t(this.f43203m.f23564id, this.f43202l.f23564id).observe(this, new C12571c());
    }

    /* renamed from: h7 */
    private int m48718h7() {
        if (!this.f43203m.clazzList.isEmpty()) {
            for (int i11 = 0; i11 < this.f43203m.clazzList.size(); i11++) {
                if (C26117w.m106852d(this.f43203m.clazzList.get(i11).f23564id, this.f43202l.f23564id)) {
                    return i11;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i6 */
    public void m48721i6(String currentCourseId, String clazzId, Course course, List<Knowledge> chapterList) {
        this.f43214x.m51042c(currentCourseId, clazzId, course, chapterList).observe(this, new C12583i());
    }

    /* renamed from: i7 */
    private List<TaskItem> m48722i7(boolean isFold) {
        String strM137208o = C33967m.m137208o(this, "sp_course_task_", "active_data_" + AccountManager.m97946E().m97969F().getPuid(), "");
        if (C26117w.m106867s(strM137208o)) {
            return m48786x7();
        }
        CourseBottomPanel courseBottomPanel = (CourseBottomPanel) C0133a.m637b(strM137208o, CourseBottomPanel.class);
        if (courseBottomPanel == null) {
            return m48786x7();
        }
        this.f43184I = courseBottomPanel.getMenuButton() == null ? null : courseBottomPanel.getMenuButton().getUrl();
        return isFold ? m48727j7(courseBottomPanel) : m48737m7(courseBottomPanel);
    }

    /* renamed from: i8 */
    private void m48723i8() {
        this.f43214x.m51058t(this.f43203m.f23564id, this.f43202l.f23564id).observe(this, new C12575e());
    }

    /* renamed from: i9 */
    private void m48724i9(List<Uri> uriList) {
        ArrayList arrayList = new ArrayList(uriList);
        UploadParams uploadParams = new UploadParams();
        uploadParams.setDestination("/Upload-Files");
        uploadParams.setMode(2);
        startActivityForResult(C10363n.m39540a(this, arrayList, uploadParams), 32806);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j7 */
    public List<TaskItem> m48727j7(CourseBottomPanel courseBottomPanel) {
        TaskItem taskItem;
        TaskItem taskItem2;
        ArrayList arrayList = new ArrayList();
        if (courseBottomPanel.getTools() != null && !courseBottomPanel.getTools().isEmpty()) {
            Iterator<ToolsBean> it = courseBottomPanel.getTools().iterator();
            while (it.hasNext()) {
                ToolsBean next = it.next();
                int iIndexOf = courseBottomPanel.getTools().indexOf(next);
                if (iIndexOf == 0 && courseBottomPanel.getMenuButton() != null && courseBottomPanel.getMenuButton().getShow() == 1) {
                    ToolInfo toolInfo = new ToolInfo();
                    toolInfo.setLogo(courseBottomPanel.getMenuButton().getIcon());
                    toolInfo.setOption(courseBottomPanel.getMenuButton().getOption());
                    toolInfo.setShow(courseBottomPanel.getShow());
                    taskItem = new TaskItem(next.getTitle(), TaskItem.ItemType.ITEM_LABEL_1.ordinal(), toolInfo);
                } else {
                    if (iIndexOf == 1 && arrayList.size() > 8) {
                        arrayList.add(new TaskItem(next.getTitle(), TaskItem.ItemType.ITEM_LABEL_MORE.ordinal(), (ToolInfo) null));
                    }
                    taskItem = new TaskItem(next.getTitle(), TaskItem.ItemType.ITEM_LABEL_2.ordinal(), (ToolInfo) null);
                }
                arrayList.add(taskItem);
                if (next.getSubTools() != null && !next.getSubTools().isEmpty()) {
                    for (BottomTool bottomTool : next.getSubTools()) {
                        if (iIndexOf != 0 || arrayList.size() <= 8) {
                            if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_clazz_notice.name())) {
                                CourseAuthority courseAuthority = this.f43215y;
                                if (courseAuthority != null && courseAuthority.getNotice() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_note.name())) {
                                if (C39327a.f143003I) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_course_resource.name())) {
                                CourseAuthority courseAuthority2 = this.f43215y;
                                if (courseAuthority2 != null && courseAuthority2.getInformation() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.homework.name())) {
                                CourseAuthority courseAuthority3 = this.f43215y;
                                if (courseAuthority3 != null && courseAuthority3.getHomework() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.exam.name())) {
                                CourseAuthority courseAuthority4 = this.f43215y;
                                if (courseAuthority4 != null && courseAuthority4.getExamine() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else {
                                if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.teachPlan.name())) {
                                    CourseAuthority courseAuthority5 = this.f43215y;
                                    if (courseAuthority5 != null && courseAuthority5.getAllowedUsePpt() == 1) {
                                        taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    }
                                } else {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                }
                                arrayList.add(taskItem2);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: j9 */
    private void m48728j9(List<Uri> uriList) {
        ArrayList arrayList = new ArrayList(uriList);
        UploadParams uploadParams = new UploadParams();
        uploadParams.setDestination("/Upload-Files");
        uploadParams.setMode(2);
        startActivityForResult(C10363n.m39540a(this, arrayList, uploadParams), 32806);
    }

    /* renamed from: k7 */
    private List<String> m48730k7() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.choose_from_cloud));
        arrayList.add(getResources().getString(C8207R.string.cloud_pc_upload));
        return arrayList;
    }

    /* renamed from: l9 */
    private void m48735l9(Uri videoUri) {
        Clazz clazz = this.f43202l;
        if (clazz == null || C26117w.m106867s(clazz.chatid)) {
            return;
        }
        if (!C8768q1.f29109H.contains(this.f43202l.chatid)) {
            this.f43176A.m33971m(this.f43188M);
        }
        this.f43176A.m33959E(this, videoUri, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m6 */
    public void m48736m6(ClazzItem selectClass) {
        Iterator<Clazz> it = this.f43203m.clazzList.iterator();
        while (it.hasNext()) {
            Clazz next = it.next();
            if (C26117w.m106852d(next.f23564id, selectClass.getItemId())) {
                this.f43202l = next;
                ClassTaskFragment classTaskFragment = this.f43207q;
                if (classTaskFragment != null && classTaskFragment.isAdded()) {
                    this.f43207q.m49125yb(this.f43202l);
                    this.f43207q.m49126zb(this.f43203m);
                    this.f43207q.m49117Ua(true);
                    this.f43207q.m49113Qa();
                }
                ClassCastScreenManager.m101093h().m101134r(this.f43202l.f23564id, this.f43203m.f23564id);
            }
        }
        m48661Q8(0);
    }

    /* renamed from: m7 */
    private List<TaskItem> m48737m7(CourseBottomPanel courseBottomPanel) {
        TaskItem taskItem;
        TaskItem taskItem2;
        ArrayList arrayList = new ArrayList();
        if (courseBottomPanel.getTools() != null && !courseBottomPanel.getTools().isEmpty()) {
            for (ToolsBean toolsBean : courseBottomPanel.getTools()) {
                if (courseBottomPanel.getTools().indexOf(toolsBean) == 0 && courseBottomPanel.getMenuButton() != null && courseBottomPanel.getMenuButton().getShow() == 1) {
                    ToolInfo toolInfo = new ToolInfo();
                    toolInfo.setLogo(courseBottomPanel.getMenuButton().getIcon());
                    toolInfo.setOption(courseBottomPanel.getMenuButton().getOption());
                    toolInfo.setShow(courseBottomPanel.getShow());
                    taskItem = new TaskItem(toolsBean.getTitle(), TaskItem.ItemType.ITEM_LABEL_1.ordinal(), toolInfo);
                } else {
                    taskItem = new TaskItem(toolsBean.getTitle(), TaskItem.ItemType.ITEM_LABEL_2.ordinal(), (ToolInfo) null);
                }
                arrayList.add(taskItem);
                if (toolsBean.getSubTools() != null && !toolsBean.getSubTools().isEmpty()) {
                    for (BottomTool bottomTool : toolsBean.getSubTools()) {
                        if (!C39327a.f143039q || !C26117w.m106852d(bottomTool.getName(), ToolType.cx_cloud.name())) {
                            if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_clazz_notice.name())) {
                                CourseAuthority courseAuthority = this.f43215y;
                                if (courseAuthority != null && courseAuthority.getNotice() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_note.name())) {
                                if (C39327a.f143003I) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_course_resource.name())) {
                                CourseAuthority courseAuthority2 = this.f43215y;
                                if (courseAuthority2 != null && courseAuthority2.getInformation() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.homework.name())) {
                                CourseAuthority courseAuthority3 = this.f43215y;
                                if (courseAuthority3 != null && courseAuthority3.getHomework() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.exam.name())) {
                                CourseAuthority courseAuthority4 = this.f43215y;
                                if (courseAuthority4 != null && courseAuthority4.getExamine() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else {
                                if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.teachPlan.name())) {
                                    CourseAuthority courseAuthority5 = this.f43215y;
                                    if (courseAuthority5 != null && courseAuthority5.getAllowedUsePpt() == 1) {
                                        taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    }
                                } else {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                }
                                arrayList.add(taskItem2);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: m8 */
    private void m48738m8(JCameraResult result) {
        if (result != null) {
            int optMode = result.getOptMode();
            if (optMode == 1) {
                List<Uri> imageUris = result.getImageUris();
                if (imageUris == null || imageUris.isEmpty()) {
                    return;
                }
                m48724i9(imageUris);
                return;
            }
            if (optMode == 2) {
                Uri videoUri = result.getVideoUri();
                m48741o6(videoUri);
                m48735l9(videoUri);
            }
        }
    }

    /* renamed from: n6 */
    private void m48740n6() {
        C16753a.m64942c(this, new C12594r());
    }

    /* renamed from: o6 */
    private void m48741o6(Uri videoUri) {
        if (videoUri == null) {
            return;
        }
        UriFile.factory().mo22841d().mo22828a(this, videoUri).observe(this, new Observer() { // from class: com.chaoxing.mobile.fanya.ui.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ClassTaskActivity.m48669T4(this.f45179a, (UriFile) obj);
            }
        });
    }

    /* renamed from: o7 */
    private ResourceLog m48742o7() {
        Resource resource = new Resource();
        resource.setCataid("100000032");
        resource.setKey(this.f43202l.f23564id);
        resource.setCataName("班课");
        resource.setContent(m48770y7());
        return C20740h.m82051q(this, resource);
    }

    /* renamed from: p6 */
    private void m48743p6(TaskItem item) {
        CourseChapterSelectorActivity.m49261i5(this, C6932e.m25626h(this.f43203m));
        C13188j0.m50812b().m50816e(new C12581h());
    }

    /* renamed from: p8 */
    private void m48745p8() {
        startActivity(C14125v.m54290e(this, null, this.f43202l.bbsid, null, this.f43203m, 1, m48718h7(), this.f43203m.clazzList));
    }

    /* renamed from: q6 */
    private void m48747q6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86763L2(this.f43203m.f23564id, this.f43202l.f23564id));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: r6 */
    private void m48748r6() {
        Intent intent = new Intent(this, (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f43203m);
        bundle.putParcelable("curClazz", this.f43202l);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: r7 */
    private HashMap<String, String> m48749r7() {
        return new HashMap<>();
    }

    /* renamed from: r8 */
    private void m48750r8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86616B5(this.f43202l.f23564id));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: s6 */
    private void m48752s6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164672J0(), this.f43203m.f23564id, this.f43202l.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: t6 */
    private void m48755t6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164704R0(), this.f43203m.f23564id, this.f43202l.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        webViewerParams.setShowCloseBtnOnForwardPage(0);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: t8 */
    private void m48756t8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C37477c.m154049o(this.f43203m.f23564id, this.f43202l.f23564id));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: v6 */
    private void m48760v6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164746b1(), this.f43203m.f23564id, this.f43202l.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: v7 */
    private List<String> m48761v7() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000006");
        arrayList.add("100000017");
        arrayList.add("100000019");
        arrayList.add("100000018");
        arrayList.add("100000020");
        arrayList.add("100000021");
        arrayList.add("100000015");
        arrayList.add("100000028");
        arrayList.add("100000022");
        arrayList.add("100000026");
        arrayList.add("100000023");
        return arrayList;
    }

    /* renamed from: v8 */
    private void m48762v8(String url) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: x6 */
    private void m48766x6(TaskItem item) {
        C18599q.m73209M(this, null, 32803, 32804, this.f43213w.m66994h(), C10883e.f36826J);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x8 */
    public void m48767x8() {
        if (!C33960f.m137137m(this.f43184I)) {
            C12262a.m47289a(this, this.f43203m.f23564id, this.f43202l.f23564id, "", new C12590n());
            return;
        }
        if (this.f43184I.contains("{courseId}") || this.f43184I.contains("{classId}") || this.f43184I.contains("{puid}")) {
            this.f43184I = this.f43184I.replace("{courseId}", this.f43203m.f23564id).replace("{classId}", this.f43202l.f23564id).replace("{puid}", AccountManager.m97946E().m97969F().getPuid());
        }
        C32300a.m131644a().m131646b().mo4595a(this, new WebLink().setUrl(this.f43184I));
    }

    /* renamed from: y6 */
    private void m48769y6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164631A1(), this.f43203m.f23564id, this.f43202l.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(2);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: y7 */
    private String m48770y7() {
        JSONObject jSONObject = new JSONObject();
        C33968n.m137221b(new C12580g0(jSONObject));
        return jSONObject.toString();
    }

    /* renamed from: y8 */
    private void m48771y8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C37477c.m154050p());
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: z8 */
    private void m48774z8(TaskItem item) {
        ArrayList<Clazz> arrayList = this.f43203m.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6932e.m25629k(this, this.f43203m.f23564id, this, new C12579g());
        } else {
            m48613A8();
        }
    }

    /* renamed from: F7 */
    public final void m48775F7() {
        WebViewerParams webViewerParams = new WebViewerParams();
        Course course = this.f43203m;
        webViewerParams.setUrl(C37477c.m154052r(course.fid, course.f23564id, this.f43202l.f23564id));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 32818);
    }

    /* renamed from: J7 */
    public final void m48776J7(CourseBottomPanel data) {
        if (data != null) {
            C33967m.m137187A(this, "sp_chat_course_task_", "chat_active_data_" + AccountManager.m97946E().m97969F().getPuid(), C0133a.m642g(data));
            List<TaskItem> listM48727j7 = m48727j7(data);
            this.f43181F.clear();
            this.f43181F.addAll(listM48727j7);
            m48778Y8();
        }
    }

    /* renamed from: V7 */
    public final boolean m48777V7() {
        return this.f43203m.charge == 1;
    }

    /* renamed from: Y8 */
    public void m48778Y8() {
        this.f43182G = new C12305n();
        if (!this.f43181F.isEmpty()) {
            this.f43182G.m47497l(this, this.f43181F, this.f43212v);
            this.f43182G.m47495j(new C12569b());
            if (this.f43204n == 3 || this.f43183H) {
                return;
            }
            m48716g9();
            return;
        }
        if (this.f43204n == 3) {
            m48782f8();
            return;
        }
        if (C26117w.m106867s(C33967m.m137208o(this, "sp_course_task_", "active_data_" + AccountManager.m97946E().m97969F().getPuid(), ""))) {
            m48723i8();
        } else {
            m48780e9(true);
        }
    }

    /* renamed from: e7 */
    public final List<TaskItem> m48779e7(boolean isFold) {
        String strM137208o = C33967m.m137208o(this, "sp_chat_course_task_", "chat_active_data_" + AccountManager.m97946E().m97969F().getPuid(), "");
        if (C26117w.m106867s(strM137208o)) {
            return m48781f7(isFold);
        }
        CourseBottomPanel courseBottomPanel = (CourseBottomPanel) C0133a.m637b(strM137208o, CourseBottomPanel.class);
        if (courseBottomPanel == null) {
            return m48781f7(isFold);
        }
        this.f43184I = courseBottomPanel.getMenuButton() == null ? null : courseBottomPanel.getMenuButton().getUrl();
        return isFold ? m48727j7(courseBottomPanel) : m48737m7(courseBottomPanel);
    }

    /* renamed from: e9 */
    public final void m48780e9(boolean isFold) {
        List<TaskItem> listM48779e7 = this.f43204n == 3 ? m48779e7(isFold) : m48722i7(isFold);
        this.f43181F.clear();
        this.f43181F.addAll(listM48779e7);
        m48778Y8();
    }

    /* renamed from: f7 */
    public final List<TaskItem> m48781f7(boolean isFold) {
        return isFold ? this.f43214x.m51054p(this.f43203m, this.f43202l, this.f43177B) : this.f43214x.m51056r(this.f43203m, this.f43202l, this.f43177B);
    }

    /* renamed from: f8 */
    public final void m48782f8() {
        new C12310d(this).m47531i(this.f43203m.f23564id, this.f43202l.f23564id, this.f43177B ? "1" : "0").observe(this, new C12573d());
    }

    /* renamed from: h9 */
    public final void m48783h9() {
        List<TaskItem> listM48779e7 = this.f43204n == 3 ? m48779e7(false) : m48722i7(false);
        this.f43181F.clear();
        this.f43181F.addAll(listM48779e7);
        C12305n c12305n = this.f43182G;
        if (c12305n != null) {
            c12305n.m47498m(this.f43181F);
        }
    }

    /* renamed from: o8 */
    public final void m48784o8() {
        Intent intent = new Intent(this, (Class<?>) TeacherCourseActivity.class);
        Course course = this.f43203m;
        if (course.isMirror == 1) {
            C8528c.m32296c(course.fid);
        } else {
            C40267b.m163477b(null, null, null, null, null, null);
        }
        C12265d.m47318b().m47322e("course", this.f43203m);
        startActivity(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        C12265d.m47318b().m47322e("course", this.f43203m);
        setResult(0, intent);
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeToCloseBefore() {
        Intent intent = new Intent();
        C12265d.m47318b().m47322e("course", this.f43203m);
        setResult(0, intent);
        super.onSwipeToCloseBefore();
    }

    /* renamed from: u7 */
    public String m48785u7(String spKey) {
        return spKey + "_" + AccountManager.m97946E().m97969F().getPuid();
    }

    /* renamed from: x7 */
    public final List<TaskItem> m48786x7() {
        return this.f43214x.m51055q(this.f43203m, this.f43202l, this.f43215y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D7 */
    public void m48620D7() {
        C12315i.m47565A().m47602v(this.f43203m.f23564id, this, new C12598v()).observe(this, new C12587k());
    }

    /* renamed from: D8 */
    private void m48621D8(TaskItem item) {
        if (item.getInfo() != null) {
            String url = item.getInfo().getUrl();
            if (!C33960f.m137127c(url)) {
                WebViewerParams webViewerParams = new WebViewerParams();
                if (url.contains("{courseId}") || url.contains("{classId}") || url.contains("{puid}")) {
                    url = url.replace("{courseId}", this.f43203m.f23564id).replace("{classId}", this.f43202l.f23564id).replace("{puid}", AccountManager.m97946E().m97969F().getPuid());
                }
                webViewerParams.setUrl(url);
                webViewerParams.setTitle(item.getInfo().getTitle());
                if (item.getInfo().getToolbarType() == 0) {
                    webViewerParams.setUseClientTool(0);
                } else {
                    webViewerParams.setUseClientTool(1);
                }
                webViewerParams.setToolbarType(item.getInfo().getToolbarType());
                Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                startActivity(intent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G6 */
    public void m48630G6(TaskItem item) {
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_camera.name())) {
            m48732k9(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_image.name())) {
            m48758u6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_cloud.name())) {
            m48631G7(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_video.name())) {
            m48648M6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_subscribe.name())) {
            m48617C6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_note.name())) {
            m48766x6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_copy_link.name())) {
            m48656P6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_chapter.name())) {
            m48743p6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_clazz_notice.name())) {
            m48774z8(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_course_resource.name())) {
            m48633H6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_class_discuss.name())) {
            m48748r6();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_discuss.name())) {
            m48711f9();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_web.name())) {
            if (C26117w.m106852d(item.getInfo().getTitle(), getString(C8207R.string.attach_resource))) {
                m48633H6(item);
            } else if (C26117w.m106852d(item.getInfo().getTitle(), getString(C8207R.string.attach_local_pc_file))) {
                this.f43190O = 1;
                m48621D8(item);
            } else {
                m48621D8(item);
            }
        }
    }

    /* renamed from: G7 */
    private void m48631G7(TaskItem item) {
        List<String> supports;
        int maxSize;
        if (item.getInfo() == null) {
            supports = C12276j.m47397g();
        } else {
            supports = item.getInfo().getSupports();
        }
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        if (item.getInfo() == null) {
            maxSize = 100;
        } else {
            maxSize = item.getInfo().getMaxSize();
        }
        cloudSelectRules.setMaxCount(maxSize);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setSupportExp(supports);
        cloudSelectRules.setSubscribeSupportExp(m48761v7());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setChooseSuKe(1);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C12588l());
    }

    /* renamed from: H8 */
    private CourseQrCode m48634H8(String rawData) {
        if (C26117w.m106865q(rawData)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            return (CourseQrCode) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), CourseQrCode.class);
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K8 */
    public void m48643K8() throws Resources.NotFoundException {
        String string = getResources().getString(C8207R.string.course_teacher_manage);
        String string2 = getResources().getString(C8207R.string.course_teacher_recyle);
        ArrayList arrayList = new ArrayList();
        arrayList.add(string);
        arrayList.add(string2);
        CToolbar cToolbar = this.f43212v;
        cToolbar.m31338d(cToolbar.getRightAction(), arrayList, this.f43179D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L7 */
    public void m48646L7(Result data) {
        if (data.getStatus() == 1) {
            ClassTaskFragment classTaskFragment = this.f43207q;
            if (classTaskFragment != null) {
                classTaskFragment.m49117Ua(true);
                return;
            }
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: M6 */
    private void m48648M6(TaskItem item) {
        C22784o.m91417q(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N8 */
    public void m48652N8() {
        this.f43208r = ClassCastScreenManager.m101093h().m101129m();
        if (isFinishing()) {
            return;
        }
        if (this.f43208r == 1) {
            this.f43194d.setText(getResources().getString(C8207R.string.mission_control_close));
            this.f43194d.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_close, 0, 0);
            this.f43194d.setTextColor(getResources().getColor(C8207R.color.color_screen_close));
        } else {
            this.f43194d.setText(getResources().getString(C8207R.string.mission_control_open));
            this.f43194d.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_open, 0, 0);
            this.f43194d.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O7 */
    public void m48654O7(Result data, List<CloudDiskFile1> attachments) {
        if (data.getStatus() == 1) {
            ClassTaskFragment classTaskFragment = this.f43207q;
            if (classTaskFragment != null) {
                classTaskFragment.m49115Sa();
                return;
            }
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P7 */
    public void m48657P7(Result data) {
        if (data.getStatus() == 1) {
            ClassTaskItem classTaskItem = new ClassTaskItem();
            if (data.getData() != null) {
                ClassTask classTask = (ClassTask) data.getData();
                classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_TASK);
                classTaskItem.setClassTask(classTask);
                if (ClassCastScreenManager.m101093h().m101129m() == 1) {
                    this.f43207q.m49120ib(classTaskItem);
                }
            }
            ClassTaskFragment classTaskFragment = this.f43207q;
            if (classTaskFragment != null) {
                classTaskFragment.m49117Ua(true);
                return;
            }
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: Q6 */
    private void m48659Q6(List<CloudDiskFile1> selectedCloudList) {
        m48726j6(C12276j.m47391a(selectedCloudList));
    }

    /* renamed from: Q7 */
    private void m48660Q7() {
        this.f43209s = C6515e.m23596a(this).getWidth() / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R8 */
    public void m48665R8(List<ClassTask> list) {
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12592p()).m135168c("https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154119X(m48690Y6(list), this.f43203m.f23564id, this.f43202l.f23564id, !C26117w.m106867s("") ? 1 : 0, m48749r7()).observe(this, new C12591o());
    }

    /* renamed from: S7 */
    private void m48667S7() {
        m48664R7();
        ClassCastScreenManager.m101093h().m101134r(this.f43202l.f23564id, this.f43203m.f23564id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S8 */
    public void m48668S8() {
        Attachment attachmentM48701c7 = m48701c7();
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachmentM48701c7);
        new C8722h0(this).m33446g(this.f43202l.chatid, true, arrayList);
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m48669T4(ClassTaskActivity classTaskActivity, UriFile uriFile) {
        classTaskActivity.getClass();
        if (uriFile == null) {
            return;
        }
        if (UriFile.isFileUri(uriFile.getUri())) {
            String path = uriFile.getUri().getPath();
            if (C33960f.m137127c(path) || !new File(path).isFile()) {
                C6518a.m23606k(classTaskActivity, "无效视频文件").m23623s();
                return;
            }
        }
        if (uriFile.length() > 209715200) {
            C6518a.m23606k(classTaskActivity, "视频文件超过200M").m23623s();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(uriFile.getUri());
        classTaskActivity.m48728j9(arrayList);
    }

    /* renamed from: T6 */
    private void m48671T6(ArrayList<Attachment> listNote) {
        m48726j6(C12276j.m47394d(listNote));
    }

    /* renamed from: T8 */
    private void m48673T8() {
        if (m48777V7()) {
            this.f43212v.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            this.f43212v.getTitleView().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_class_mamager_qrcode, 0, 0, 0);
            this.f43212v.getTitleView().setCompoundDrawablePadding(14);
        }
        if (C26117w.m106867s(this.f43202l.name)) {
            this.f43212v.getTitleView().setOnClickListener(null);
            return;
        }
        this.f43212v.getTitleView().setText(this.f43202l.name);
        if (m48777V7()) {
            this.f43212v.getTitleView().setOnClickListener(null);
        } else {
            this.f43212v.getTitleView().setOnClickListener(this);
        }
    }

    /* renamed from: U6 */
    private void m48676U6(List<CloudDiskFile1> attachments) {
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12602z()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154108R1(this.f43203m.f23564id, this.f43202l.f23564id, C41243d.m166798a().m107913D(attachments), AccountManager.m97946E().m97969F().getFid()).observe(this, new C12601y(attachments));
    }

    /* renamed from: U7 */
    private void m48677U7() {
        m48731k8();
        m48673T8();
        m48647L8();
        ClassTaskFragment classTaskFragment = this.f43207q;
        if (classTaskFragment != null) {
            classTaskFragment.m49126zb(this.f43203m);
        }
    }

    /* renamed from: X6 */
    private void m48687X6(ArrayList<CloudDiskFile1> selectedCloudList) {
        Iterator<CloudDiskFile1> it = selectedCloudList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            try {
                if (Long.parseLong(it.next().getSize()) > 209715200) {
                    it.remove();
                    i11++;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        m48676U6(selectedCloudList);
        if (i11 > 0) {
            C6518a.m23606k(this, "部分PPT大于200M，无法打开").m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h8 */
    public void m48719h8(boolean checkStatus) {
        ClassCastScreenManager.m101093h().m101122a0(this, "", checkStatus, this.f43208r, new C12568a0(checkStatus));
    }

    /* renamed from: k6 */
    private void m48729k6(String teachPlan) {
        if (C33960f.m137127c(teachPlan)) {
            return;
        }
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12597u()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154067E(this.f43203m.f23564id, this.f43202l.f23564id, teachPlan).observe(this, new C12596t());
    }

    /* renamed from: l8 */
    private void m48734l8(AlbumResult result) {
        List<Uri> selectedList = result.getSelectedList();
        if (selectedList.isEmpty()) {
            return;
        }
        m48724i9(selectedList);
    }

    /* renamed from: p7 */
    private String m48744p7(List<Resource> listSelected) {
        return C12276j.m47395e(listSelected);
    }

    /* renamed from: s8 */
    private void m48753s8() {
        C6934g.m25647g().m25674q(this, "", 2, String.format(C40492a.m164831s1(this.f43202l.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f43203m.f23564id), new Object[0]));
    }

    /* renamed from: u6 */
    private void m48758u6(TaskItem item) {
        int maxSize;
        AlbumSelector.C7438b c7438bM27601d = AlbumSelector.m27593c().m27601d(0);
        if (item.getInfo() == null) {
            maxSize = 9;
        } else {
            maxSize = item.getInfo().getMaxSize();
        }
        c7438bM27601d.m27604g(maxSize).m27605h(true).m27606i(AlbumSelector.UriMode.MEDIA).m27609l(this, 32807);
        C41939h.m169691c().m169698j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w6 */
    public void m48764w6() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this.f43205o);
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87036e5(this.f43203m.f23564id, this.f43202l.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void addMission(C32548f event) {
        event.m132450a();
        m48658P8(1, true);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void editClassName(C13224v0 event) {
        String strM50858a = event.m50858a();
        String strM50859b = event.m50859b();
        if (!C26117w.m106867s(strM50859b) && C26117w.m106852d(strM50858a, this.f43202l.f23564id)) {
            this.f43202l.name = strM50859b;
            m48673T8();
            DialogC7400c dialogC7400c = this.f43186K;
            if (dialogC7400c != null && dialogC7400c.isShowing()) {
                this.f43186K.m27494x(this.f43202l.name);
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ClassTaskFragment classTaskFragment;
        ClazzItem clazzItem;
        Attachment attachment;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 32804) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("_note_data_holder_id");
                ArrayList arrayList = new ArrayList();
                if (!C26117w.m106867s(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                    arrayList.addAll(selectNoteData);
                }
                if (!arrayList.isEmpty()) {
                    ArrayList<Attachment> arrayList2 = new ArrayList<>();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Parcelable parcelable = (Parcelable) it.next();
                        if (parcelable instanceof NoteInfo) {
                            arrayList2.add(C13449m.m51839b(this, (NoteInfo) parcelable));
                        } else if (parcelable instanceof Note) {
                            arrayList2.add(C13449m.m51837a(this, (Note) parcelable, AccountManager.m97946E().m97969F()));
                        }
                    }
                    m48671T6(arrayList2);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 32803) {
            if (resultCode == -1 && data != null && (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                ArrayList<Attachment> arrayList3 = new ArrayList<>();
                arrayList3.add(attachment);
                m48671T6(arrayList3);
                return;
            }
            return;
        }
        if (requestCode == 32805) {
            if (resultCode == -1 && data != null) {
                m48738m8((JCameraResult) data.getParcelableExtra("data"));
                return;
            }
            return;
        }
        if (requestCode == 32806) {
            if (resultCode == -1 && data != null) {
                m48659Q6(data.getParcelableArrayListExtra("data"));
                return;
            }
            return;
        }
        if (requestCode == 32807) {
            if (resultCode == -1 && data != null) {
                m48734l8(AlbumSelector.m27595e(data));
                return;
            }
            return;
        }
        if (requestCode == 65331) {
            if (resultCode == -1 && data != null) {
                m48741o6(data.getData());
                return;
            }
            return;
        }
        if (requestCode == 65332) {
            if (resultCode == -1 && data != null) {
                m48741o6(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
                return;
            }
            return;
        }
        if (requestCode == 32808) {
            if (resultCode == -1 && data != null) {
                m48663R6(data);
                return;
            }
            return;
        }
        if (requestCode == 32816) {
            if (resultCode == -1 && data != null && (clazzItem = (ClazzItem) data.getParcelableExtra("selectClass")) != null) {
                m48736m6(clazzItem);
                return;
            }
            return;
        }
        if (requestCode == 32817) {
            if (data != null) {
                Course course = (Course) data.getParcelableExtra("course");
                if (data.getBooleanExtra("deleteCourse", false)) {
                    setResult(-1, data);
                    finish();
                    return;
                } else {
                    this.f43203m = course;
                    m48673T8();
                    return;
                }
            }
            return;
        }
        if (requestCode == 32818 && (classTaskFragment = this.f43207q) != null && classTaskFragment.isAdded()) {
            this.f43207q.m49117Ua(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (v11 == this.f43212v.getTitleView()) {
            m48715g8();
        } else if (id2 == C8207R.id.rb_tab_ppt) {
            this.f43210t = 0;
        } else if (id2 == C8207R.id.rb_tab_task) {
            this.f43210t = 1;
        } else if (id2 == C8207R.id.mission_chat) {
            C35163c.m139627o();
            m48624E7();
        } else if (id2 == C8207R.id.mission_add) {
            EventBus.getDefault().post(new C32554i());
            C35163c.m139621l();
            m48778Y8();
        } else if (id2 == C8207R.id.mission_student) {
            m48624E7();
        } else if (id2 == C8207R.id.mission_control) {
            C35163c.m139625n();
            if (this.f43208r == 1) {
                m48706d9();
            } else {
                m48719h8(false);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_class_task);
        EventBus.getDefault().register(this);
        this.f43214x = (ClassTaskViewModel) new ViewModelProvider(this).get(ClassTaskViewModel.class);
        this.f43176A = C8775r3.m33954v(this);
        this.f43205o = this;
        this.f43211u = true;
        this.f43213w = new C17300b(this);
        Intent intent = getIntent();
        this.f43204n = intent.getIntExtra("from", 0);
        this.f43215y = (CourseAuthority) intent.getParcelableExtra("courseAuthority");
        this.f43216z = intent.getStringExtra("personId");
        this.f43177B = intent.getBooleanExtra("hasAssociate", false);
        this.f43202l = (Clazz) C12265d.m47318b().m47320c("clazz");
        Course course = (Course) C12265d.m47318b().m47320c("course");
        this.f43203m = course;
        if (this.f43202l != null && course != null) {
            m48672T7();
            m48714g7();
            m48731k8();
            m48673T8();
            m48647L8();
            m48667S7();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        C6518a.m23606k(this, "参数错误").m23623s();
        finish();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        EventBus.getDefault().removeAllStickyEvents();
        ClassCastScreenManager.m101093h().m101118W(this.f43189N);
        C8775r3 c8775r3 = this.f43176A;
        if (c8775r3 != null) {
            c8775r3.m33962H(this.f43188M);
        }
        PPTActiveController.m25585e().m25589h();
        C12264c.m47294i(this).m47296b();
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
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
        m48719h8(true);
        ClassCastScreenManager.m101093h().m101123c(this, this.f43189N);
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshCreateClazz(C37748b event) {
        if (event.m155280a() == null) {
            return;
        }
        m48714g7();
    }

    /* renamed from: k8 */
    private void m48731k8() {
    }
}
