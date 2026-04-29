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
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttCourseDiscuss;
import com.chaoxing.mobile.chat.manager.C8722h0;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.bean.Curriculum;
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
import com.chaoxing.mobile.webapp.RightConfig;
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
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.tencent.open.SocialConstants;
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
import java.util.Locale;
import java.util.Objects;
import mh.C37748b;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1156zg.C41939h;
import p514df.C32548f;
import p584ft.C33154n;
import p716kf.C35305a;
import p740le.C37446k;
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p748lo.C37487b0;
import p878q9.C39258a;
import p899qv.C39327a;
import p921rh.C39569b;
import p963tb.C40267b;
import p983ub.C40492a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassCurriculumTaskActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: J */
    public static final int f42444J = 32800;

    /* renamed from: K */
    public static final int f42445K = 32801;

    /* renamed from: L */
    public static final int f42446L = 32803;

    /* renamed from: M */
    public static final int f42447M = 32804;

    /* renamed from: N */
    public static final int f42448N = 32805;

    /* renamed from: O */
    public static final int f42449O = 32806;

    /* renamed from: P */
    public static final int f42450P = 32807;

    /* renamed from: Q */
    public static final int f42451Q = 32808;

    /* renamed from: R */
    public static final int f42452R = 32816;

    /* renamed from: S */
    public static final int f42453S = 32817;

    /* renamed from: T */
    public static final int f42454T = 0;

    /* renamed from: U */
    public static final int f42455U = 1;

    /* renamed from: V */
    public static final int f42456V = 2;

    /* renamed from: W */
    public static int f42457W = 39321;

    /* renamed from: X */
    public static final String f42458X = "active_data";

    /* renamed from: Y */
    public static final String f42459Y = "sp_course_task_";

    /* renamed from: Z */
    public static final String f42460Z = "app_version_code";

    /* renamed from: a0 */
    public static final String f42461a0 = "sp_course_active_code";

    /* renamed from: b0 */
    public static List<String> f42462b0;

    /* renamed from: C */
    public C12305n f42465C;

    /* renamed from: E */
    public CourseQrCode f42467E;

    /* renamed from: F */
    public DialogC7400c f42468F;

    /* renamed from: a */
    public RelativeLayout f42472a;

    /* renamed from: b */
    public View f42473b;

    /* renamed from: c */
    public View f42474c;

    /* renamed from: d */
    public TextView f42475d;

    /* renamed from: e */
    public RadioButton f42476e;

    /* renamed from: f */
    public RadioButton f42477f;

    /* renamed from: g */
    public ImageView f42478g;

    /* renamed from: h */
    public ViewFlipper f42479h;

    /* renamed from: i */
    public LinearLayout f42480i;

    /* renamed from: j */
    public TextView f42481j;

    /* renamed from: k */
    public ImageView f42482k;

    /* renamed from: l */
    public Clazz f42483l;

    /* renamed from: m */
    public Course f42484m;

    /* renamed from: o */
    public Context f42486o;

    /* renamed from: p */
    public ClassTaskCurriculumFragment f42487p;

    /* renamed from: r */
    public int f42489r;

    /* renamed from: t */
    public CToolbar f42491t;

    /* renamed from: u */
    public C17300b f42492u;

    /* renamed from: v */
    public ClassTaskViewModel f42493v;

    /* renamed from: w */
    public CourseAuthority f42494w;

    /* renamed from: x */
    public String f42495x;

    /* renamed from: y */
    public Curriculum f42496y;

    /* renamed from: n */
    public int f42485n = 0;

    /* renamed from: q */
    public int f42488q = -1;

    /* renamed from: s */
    public int f42490s = 1;

    /* renamed from: z */
    public CToolbar.InterfaceC8173c f42497z = new C12350g0();

    /* renamed from: A */
    public SelectClazzPopupWindow f42463A = null;

    /* renamed from: B */
    public List<TaskItem> f42464B = new ArrayList();

    /* renamed from: D */
    public boolean f42466D = false;

    /* renamed from: G */
    public C21592x.a f42469G = new C12355j();

    /* renamed from: H */
    public InterfaceC24745b f42470H = new C12338a0();

    /* renamed from: I */
    public int f42471I = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$a */
    public class C12337a implements C12305n.f {
        public C12337a() {
        }

        @Override // com.chaoxing.mobile.fanya.C12305n.f
        /* renamed from: a */
        public void mo47499a() {
            ClassCurriculumTaskActivity.this.m47764S8();
        }

        @Override // com.chaoxing.mobile.fanya.C12305n.f
        /* renamed from: b */
        public void mo47500b(TaskItem item) {
            ClassCurriculumTaskActivity.this.m47730B6(item);
        }

        @Override // com.chaoxing.mobile.fanya.C12305n.f
        /* renamed from: c */
        public void mo47501c() {
            ClassCurriculumTaskActivity.this.m47800g8();
        }

        @Override // com.chaoxing.mobile.fanya.C12305n.f
        public void onDismiss() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$a0 */
    public class C12338a0 implements InterfaceC24745b {
        public C12338a0() {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24745b
        /* renamed from: a */
        public void mo25595a(int state) {
            ClassCurriculumTaskActivity.this.f42488q = state;
            ClassCurriculumTaskActivity.this.m47891y8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$b */
    public class C12339b implements Observer<C32518b<DataModel<CourseBottomPanel>>> {
        public C12339b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseBottomPanel>> response) {
            if (!response.m132375f()) {
                if (response.m132376g()) {
                    if (response.f125855c.getResult() == 1) {
                        DataModel<CourseBottomPanel> dataModel = response.f125855c;
                        if (dataModel != null && dataModel.getData() != null) {
                            CourseBottomPanel data = response.f125855c.getData();
                            C33967m.m137187A(ClassCurriculumTaskActivity.this, "sp_course_task_", "active_data_" + AccountManager.m97946E().m97969F().getPuid(), C0133a.m642g(data));
                            List listM47796f7 = ClassCurriculumTaskActivity.this.m47796f7(data);
                            ClassCurriculumTaskActivity.this.f42464B.clear();
                            ClassCurriculumTaskActivity.this.f42464B.addAll(listM47796f7);
                            if (ClassCurriculumTaskActivity.this.f42465C != null) {
                                ClassCurriculumTaskActivity.this.f42465C.m47498m(ClassCurriculumTaskActivity.this.f42464B);
                            }
                        }
                        ClassCurriculumTaskActivity.this.f42466D = true;
                        return;
                    }
                    return;
                }
                if (response.m132373d()) {
                    ClassCurriculumTaskActivity.this.f42466D = false;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$b0 */
    public class C12340b0 extends C2815a<List<Resource>> {
        public C12340b0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$c */
    public class C12341c implements Observer<C32518b<DataModel<CourseBottomPanel>>> {
        public C12341c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseBottomPanel>> response) {
            if (response.m132375f()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(8);
                if (response.f125855c.getResult() == 1) {
                    ClassCurriculumTaskActivity.this.m47742G7(response.f125855c.getData());
                    return;
                } else {
                    ClassCurriculumTaskActivity.this.m47755N8();
                    return;
                }
            }
            if (response.m132373d()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(8);
                ClassCurriculumTaskActivity.this.m47755N8();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$c0 */
    public class C12342c0 implements Observer<Course> {
        public C12342c0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                course.isMirror = ClassCurriculumTaskActivity.this.f42484m.isMirror;
                course.fid = ClassCurriculumTaskActivity.this.f42484m.fid;
                ClassCurriculumTaskActivity.this.f42484m = course;
                C11559b.m44301l(ClassCurriculumTaskActivity.this).m44310o(ClassCurriculumTaskActivity.this.f42484m);
                ClassCurriculumTaskActivity classCurriculumTaskActivity = ClassCurriculumTaskActivity.this;
                classCurriculumTaskActivity.m47839D7(classCurriculumTaskActivity.f42484m);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$d */
    public class DialogInterfaceOnClickListenerC12343d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12343d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassCurriculumTaskActivity.this.m47734C8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$d0 */
    public class C12344d0 implements Observer<Boolean> {
        public C12344d0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            ClassCurriculumTaskActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$e */
    public class C12345e implements Observer<Course> {
        public C12345e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                course.isMirror = ClassCurriculumTaskActivity.this.f42484m.isMirror;
                course.fid = ClassCurriculumTaskActivity.this.f42484m.fid;
                ClassCurriculumTaskActivity.this.f42484m = course;
            }
            ClassCurriculumTaskActivity.this.m47808k8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$e0 */
    public class C12346e0 extends C2815a<List<Clazz>> {
        public C12346e0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$f */
    public class C12347f implements C13188j0.a {
        public C12347f() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13188j0.a
        /* renamed from: a */
        public void mo26205a(Course course, ArrayList<Knowledge> chapterList) {
            ClassCurriculumTaskActivity classCurriculumTaskActivity = ClassCurriculumTaskActivity.this;
            classCurriculumTaskActivity.m47787a6(classCurriculumTaskActivity.f42484m.f23564id, ClassCurriculumTaskActivity.this.f42483l.f23564id, course, chapterList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$f0 */
    public class C12348f0 implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f42509a;

        public C12348f0(final JSONObject val$joClazz) {
            this.f42509a = val$joClazz;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            this.f42509a.put(ChatTableChatsProperty.CHAT_ID, ClassCurriculumTaskActivity.this.f42483l.chatid);
            this.f42509a.put("id", ClassCurriculumTaskActivity.this.f42483l.f23564id);
            this.f42509a.put("bbsid", ClassCurriculumTaskActivity.this.f42483l.bbsid);
            this.f42509a.put("name", ClassCurriculumTaskActivity.this.f42483l.name);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", ClassCurriculumTaskActivity.this.f42484m.f23564id);
            jSONObject.put("teacherfactor", ClassCurriculumTaskActivity.this.f42484m.teacherfactor);
            jSONObject.put("name", ClassCurriculumTaskActivity.this.f42484m.name);
            jSONObject.put("imageurl", ClassCurriculumTaskActivity.this.f42484m.imageurl);
            jSONObject.put("isMirror", ClassCurriculumTaskActivity.this.f42484m.isMirror);
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONArray);
            this.f42509a.put("course", jSONObject2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$g */
    public class C12349g implements Observer<C32518b<Result>> {
        public C12349g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(8);
                ClassCurriculumTaskActivity.this.m47833y7(response);
            } else if (response.m132373d()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$g0 */
    public class C12350g0 implements CToolbar.InterfaceC8173c {
        public C12350g0() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == ClassCurriculumTaskActivity.this.f42491t.getLeftAction()) {
                ClassCurriculumTaskActivity.this.onBackPressed();
                return;
            }
            if (view == ClassCurriculumTaskActivity.this.f42491t.getRightAction()) {
                ClassCurriculumTaskActivity.this.m47863X7();
            } else if (view == ClassCurriculumTaskActivity.this.f42491t.getRightAction2() && ClassCurriculumTaskActivity.this.f42487p != null && ClassCurriculumTaskActivity.this.f42487p.isAdded()) {
                ClassCurriculumTaskActivity.this.f42487p.m48918Da();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$h */
    public class DialogInterfaceOnClickListenerC12351h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12351h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassCurriculumTaskActivity.this.m47857R7(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$h0 */
    public class C12352h0 implements Observer<C32518b<DataModel<CourseQrCode>>> {
        public C12352h0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseQrCode>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<CourseQrCode> dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getData() != null) {
                        ClassCurriculumTaskActivity.this.f42467E = apiResponse.f125855c.getData();
                        ClassCurriculumTaskActivity.this.m47847J8();
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$i */
    public class C12353i implements Observer<List<Object>> {
        public C12353i() {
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
            ClassCurriculumTaskActivity.this.m47789b6(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$i0 */
    public class C12354i0 implements SelectClazzPopupWindow.InterfaceC12254f {

        /* renamed from: a */
        public final /* synthetic */ List f42516a;

        public C12354i0(final List val$list) {
            this.f42516a = val$list;
        }

        @Override // com.chaoxing.mobile.fanya.SelectClazzPopupWindow.InterfaceC12254f
        /* renamed from: a */
        public void mo47270a() {
            ClassCurriculumTaskActivity.this.m47852N6();
        }

        @Override // com.chaoxing.mobile.fanya.SelectClazzPopupWindow.InterfaceC12254f
        /* renamed from: b */
        public void mo47271b() {
            ClassCurriculumTaskActivity.this.m47856R6(this.f42516a);
        }

        @Override // com.chaoxing.mobile.fanya.SelectClazzPopupWindow.InterfaceC12254f
        public void onDismiss() {
            ClassCurriculumTaskActivity.this.m47837A8(1);
        }

        @Override // com.chaoxing.mobile.fanya.SelectClazzPopupWindow.InterfaceC12254f
        /* renamed from: c */
        public void mo47272c(ClazzItem item) {
            if (C26117w.m106852d(item.getItemId(), "-100")) {
                ClassCurriculumTaskActivity.this.m47852N6();
            } else {
                ClassCurriculumTaskActivity.this.m47867d6(item);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$j */
    public class C12355j implements C21592x.a {
        public C12355j() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> listSelected) {
            ClassCurriculumTaskActivity.this.m47789b6(listSelected);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$k */
    public class C12356k implements Observer<CourseAuthority> {
        public C12356k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority authoritie) {
            ClassCurriculumTaskActivity.this.f42494w = authoritie;
            ClassCurriculumTaskActivity.this.f42493v.m51064z(ClassCurriculumTaskActivity.this.f42494w);
            if (ClassCurriculumTaskActivity.this.f42487p == null || !ClassCurriculumTaskActivity.this.f42487p.isAdded()) {
                return;
            }
            ClassCurriculumTaskActivity.this.f42487p.m48956fc();
            ClassCurriculumTaskActivity.this.f42487p.m48961ic();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$l */
    public class C12357l implements C40279a.h {
        public C12357l() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, ClassCurriculumTaskActivity.this.getResources().getString(C8207R.string.choose_from_cloud))) {
                ClassCurriculumTaskActivity.this.m47874k6();
            } else if (C26117w.m106852d(item, ClassCurriculumTaskActivity.this.getResources().getString(C8207R.string.cloud_pc_upload))) {
                ClassCurriculumTaskActivity.this.m47848K6();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$m */
    public class C12358m implements Observer<List<Object>> {
        public C12358m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        arrayList.add((CloudDiskFile1) obj);
                    }
                }
                ClassCurriculumTaskActivity.this.m47853Q6(arrayList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$n */
    public class C12359n implements C12262a.a {
        public C12359n() {
        }

        @Override // com.chaoxing.mobile.fanya.C12262a.a
        /* renamed from: a */
        public void mo36509a(List<ClassTask> chooseList) {
            ClassCurriculumTaskActivity.this.m47731B8(chooseList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$o */
    public class C12360o implements Observer<C32518b<CourseBaseResponse>> {
        public C12360o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(8);
                if (apiResponse.f125855c.getResult() == 1) {
                    EventBus.getDefault().post(new C32548f(0));
                    C6518a.m23606k(ClassCurriculumTaskActivity.this, apiResponse.f125855c.getMsg()).m23623s();
                    return;
                } else {
                    C6518a.m23606k(ClassCurriculumTaskActivity.this, apiResponse.f125855c.getErrorMsg()).m23623s();
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$p */
    public class C12361p extends AbstractC33340c<CourseBaseResponse> {
        public C12361p() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$q */
    public class C12362q implements C6930c.a {
        public C12362q() {
        }

        @Override // com.chaoxing.fanya.aphone.C6930c.a
        /* renamed from: a */
        public void mo25616a(List<Resource> chooseList) {
            ClassCurriculumTaskActivity.this.m47789b6(chooseList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$r */
    public class C12363r implements C16753a.c {
        public C12363r() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            ClassCurriculumTaskActivity.this.m47819r6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$s */
    public class C12364s implements Observer<C32518b<Result>> {
        public C12364s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(8);
                Result result = apiResponse.f125855c;
                if (result != null) {
                    ClassCurriculumTaskActivity.this.m47737E7(result);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$t */
    public class C12365t extends AbstractC33340c<Result> {
        public C12365t() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return ClassCurriculumTaskActivity.this.m47826v8(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$u */
    public class C12366u implements Observer<C32518b<Result>> {
        public C12366u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(8);
                Result result = apiResponse.f125855c;
                if (result != null) {
                    ClassCurriculumTaskActivity.this.m47747J7(result);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$v */
    public class C12367v implements InterfaceC22118e {
        public C12367v() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ClassCurriculumTaskActivity.this.m47887u7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$w */
    public class C12368w extends AbstractC33340c<Result> {
        public C12368w() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return ClassCurriculumTaskActivity.this.m47826v8(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$x */
    public class C12369x implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ List f42532a;

        public C12369x(final List val$attachments) {
            this.f42532a = val$attachments;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(8);
                Result result = apiResponse.f125855c;
                if (result != null) {
                    ClassCurriculumTaskActivity.this.m47845I7(result, this.f42532a);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                ClassCurriculumTaskActivity.this.f42473b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$y */
    public class C12370y extends AbstractC33340c<Result> {
        public C12370y() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return ClassCurriculumTaskActivity.this.m47826v8(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassCurriculumTaskActivity$z */
    public class C12371z implements InterfaceC24744a {

        /* renamed from: a */
        public final /* synthetic */ boolean f42535a;

        public C12371z(final boolean val$checkStatus) {
            this.f42535a = val$checkStatus;
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: a */
        public void mo33693a(int state) {
            ClassCurriculumTaskActivity.this.m47842F7(state, this.f42535a);
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        public void onError(String s11) {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: f */
        public void mo33694f() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N8 */
    public void m47755N8() {
        List<TaskItem> listM47784Z6 = m47784Z6(true);
        this.f42464B.clear();
        this.f42464B.addAll(listM47784Z6);
        m47844H8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S8 */
    public void m47764S8() {
        List<TaskItem> listM47784Z6 = m47784Z6(false);
        this.f42464B.clear();
        this.f42464B.addAll(listM47784Z6);
        this.f42465C.m47498m(this.f42464B);
    }

    /* renamed from: V8 */
    private void m47776V8(TaskItem item) {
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

    /* renamed from: o7 */
    public static List<String> m47814o7() {
        if (C33960f.m137131g(f42462b0)) {
            ArrayList arrayList = new ArrayList();
            f42462b0 = arrayList;
            arrayList.add("ppt");
            f42462b0.add("pptx");
            f42462b0.add("pptm");
            f42462b0.add("pdf");
            f42462b0.add("doc");
            f42462b0.add("docx");
        }
        return f42462b0;
    }

    /* renamed from: F7 */
    public final void m47842F7(int status, boolean refresh) {
        if (status != 2) {
            this.f42488q = status;
            ClassCastScreenManager.m101093h().m101121Z(this.f42488q);
        } else if (!refresh) {
            m47866c8();
        }
        m47891y8();
    }

    /* renamed from: K6 */
    public final void m47848K6() {
        this.f42471I = 0;
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140470a(10, m47865c7()));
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
                            ClassTaskCurriculumFragment classTaskCurriculumFragment = this.f42487p;
                            boolean z11 = false;
                            if (classTaskCurriculumFragment != null && classTaskCurriculumFragment.isAdded()) {
                                boolean zM48957gb = this.f42487p.m48957gb();
                                this.f42487p.m48939Tb(false);
                                z11 = zM48957gb;
                            }
                            if (z11) {
                                ClassTaskCurriculumFragment classTaskCurriculumFragment2 = this.f42487p;
                                if (classTaskCurriculumFragment2 != null && classTaskCurriculumFragment2.isAdded()) {
                                    this.f42487p.m48959hc(string);
                                }
                            } else {
                                m47791c6(strOptString2);
                            }
                        } else if (C23252g.f85746C.equals(strOptString)) {
                            String strOptString3 = new JSONObject(strOptString2).optString("address");
                            ClassTaskCurriculumFragment classTaskCurriculumFragment3 = this.f42487p;
                            if (classTaskCurriculumFragment3 != null && classTaskCurriculumFragment3.isAdded()) {
                                this.f42487p.m48971sb(strOptString3);
                            }
                        } else if (C23252g.f85747D.equals(strOptString)) {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(strOptString2).optJSONObject("meetInfo");
                            String strOptString4 = jSONObjectOptJSONObject.optString("uuid");
                            String strOptString5 = jSONObjectOptJSONObject.optString("title");
                            String strOptString6 = jSONObjectOptJSONObject.optString("qrcode");
                            ClassTaskCurriculumFragment classTaskCurriculumFragment4 = this.f42487p;
                            if (classTaskCurriculumFragment4 != null && classTaskCurriculumFragment4.isAdded()) {
                                this.f42487p.m48972wa(strOptString4, strOptString5, strOptString6);
                            }
                        }
                    }
                    m47751L6(C10355f0.m39480g(string, AccountManager.m97946E().m97969F()));
                    return true;
                }
                m47789b6((List) C0133a.m638c(strOptString2, new C12340b0().m2969g()));
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return true;
    }

    /* renamed from: u6 */
    public final void m47886u6() {
        this.f42471I = 1;
        String strM140483n = C35305a.m140483n(null, 100);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(strM140483n);
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: C6 */
    private void m47733C6(TaskItem item) {
        Course course = this.f42484m;
        C6930c.m25608c(this, "0", course.f23564id, course.name, true, "资料", 0, 36865, false, FolderChildListActivity.f22484B, course.isMirror, new C12362q());
    }

    /* renamed from: E6 */
    private void m47736E6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164722V2(), this.f42484m.f23564id, this.f42483l.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), ""));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: G6 */
    private void m47741G6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164836t1(), this.f42484m.f23564id, this.f42483l.f23564id));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G7 */
    public void m47742G7(CourseBottomPanel data) {
        if (data != null) {
            C33967m.m137187A(this, "sp_course_task_", "active_data_" + AccountManager.m97946E().m97969F().getPuid(), C0133a.m642g(data));
            this.f42464B.addAll(m47796f7(data));
            m47844H8();
        }
    }

    /* renamed from: H6 */
    private void m47744H6(TaskItem item) {
        startActivityForResult(new Intent(this, (Class<?>) NoteLinkerActivity.class), 32808);
    }

    /* renamed from: L7 */
    private void m47752L7() {
        Bundle bundle = new Bundle();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        ClassTaskCurriculumFragment classTaskCurriculumFragment = this.f42487p;
        if (classTaskCurriculumFragment == null) {
            ClassTaskCurriculumFragment classTaskCurriculumFragmentM48842Na = ClassTaskCurriculumFragment.m48842Na(bundle);
            this.f42487p = classTaskCurriculumFragmentM48842Na;
            classTaskCurriculumFragmentM48842Na.m48941Ub(this.f42483l);
            this.f42487p.m48943Vb(this.f42484m);
            this.f42487p.m48945Xb(this.f42496y);
            supportFragmentManager.beginTransaction().replace(C8207R.id.flMissionRight, this.f42487p).commitAllowingStateLoss();
        } else {
            classTaskCurriculumFragment.m48941Ub(this.f42483l);
            this.f42487p.m48943Vb(this.f42484m);
            this.f42487p.m48945Xb(this.f42496y);
        }
        m47892z8(1, false);
    }

    /* renamed from: M6 */
    private void m47753M6(Intent data) {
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
        m47789b6(arrayList);
    }

    /* renamed from: N7 */
    private void m47754N7() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f42491t = cToolbar;
        ActionView rightAction2 = cToolbar.getRightAction2();
        rightAction2.setText(C8207R.string.edit);
        rightAction2.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        rightAction2.setVisibility(0);
        this.f42491t.setOnActionClickListener(this.f42497z);
        this.f42478g = (ImageView) findViewById(C8207R.id.iv_tab_bottom_img);
        this.f42479h = (ViewFlipper) findViewById(C8207R.id.vfMission);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rl_head);
        this.f42472a = relativeLayout;
        relativeLayout.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.viewLoading);
        this.f42473b = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.loading_view);
        this.f42474c = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f42476e = (RadioButton) findViewById(C8207R.id.rb_tab_ppt);
        this.f42477f = (RadioButton) findViewById(C8207R.id.rb_tab_task);
        this.f42481j = (TextView) findViewById(C8207R.id.mission_chat);
        this.f42482k = (ImageView) findViewById(C8207R.id.mission_add);
        this.f42475d = (TextView) findViewById(C8207R.id.mission_control);
        this.f42476e.setOnClickListener(this);
        this.f42477f.setOnClickListener(this);
        this.f42482k.setOnClickListener(this);
        this.f42481j.setOnClickListener(this);
        this.f42475d.setOnClickListener(this);
        this.f42480i = (LinearLayout) findViewById(C8207R.id.ll_bottom);
    }

    /* renamed from: P7 */
    public static void m47760P7(Context context, Curriculum curriculum) {
        Intent intent = new Intent(context, (Class<?>) ClassCurriculumTaskActivity.class);
        intent.putExtra("curriculum", curriculum);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: P8 */
    private void m47761P8() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.send_discuss)).m24869N(getResources().getString(C8207R.string.send), new DialogInterfaceOnClickListenerC12343d()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: S7 */
    private void m47763S7() {
        this.f42493v.m51058t(this.f42484m.f23564id, this.f42483l.f23564id).observe(this, new C12341c());
    }

    /* renamed from: T8 */
    private void m47768T8(List<Uri> uriList) {
        ArrayList arrayList = new ArrayList(uriList);
        UploadParams uploadParams = new UploadParams();
        uploadParams.setDestination("/Upload-Files");
        uploadParams.setMode(2);
        startActivityForResult(C10363n.m39540a(this, arrayList, uploadParams), 32806);
    }

    /* renamed from: U6 */
    private String m47771U6(List<ClassTask> chooseList) {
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

    /* renamed from: U8 */
    private void m47773U8(List<Uri> chooseList) {
        ArrayList arrayList = new ArrayList(chooseList);
        UploadParams uploadParams = new UploadParams();
        uploadParams.setDestination("/Upload-Files");
        uploadParams.setMode(2);
        startActivityForResult(C10363n.m39540a(this, arrayList, uploadParams), 32806);
    }

    /* renamed from: V7 */
    private void m47775V7(JCameraResult result) {
        if (result != null) {
            int optMode = result.getOptMode();
            if (optMode != 1) {
                if (optMode == 2) {
                    m47798g6(result.getVideoUri());
                }
            } else {
                List<Uri> imageUris = result.getImageUris();
                if (imageUris == null || imageUris.isEmpty()) {
                    return;
                }
                m47768T8(imageUris);
            }
        }
    }

    /* renamed from: W6 */
    private Attachment m47779W6() {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(53);
        AttCourseDiscuss attCourseDiscuss = new AttCourseDiscuss();
        attCourseDiscuss.setBbsId(this.f42484m.bbsid);
        attCourseDiscuss.setClassId(this.f42483l.f23564id);
        attCourseDiscuss.setCourseId(this.f42484m.f23564id);
        attCourseDiscuss.setTitle(getResources().getString(C8207R.string.course_task_discuss));
        attCourseDiscuss.setCreatorId(AccountManager.m97946E().m97969F().getPuid());
        attCourseDiscuss.setCreatorName(AccountManager.m97946E().m97969F().getName());
        attCourseDiscuss.setCreateTime(System.currentTimeMillis());
        attachment.setAtt_course_discuss(attCourseDiscuss);
        return attachment;
    }

    /* renamed from: Z6 */
    private List<TaskItem> m47784Z6(boolean isFold) {
        String strM137208o = C33967m.m137208o(this, "sp_course_task_", "active_data_" + AccountManager.m97946E().m97969F().getPuid(), "");
        if (C26117w.m106867s(strM137208o)) {
            return m47817p7(isFold);
        }
        CourseBottomPanel courseBottomPanel = (CourseBottomPanel) C0133a.m637b(strM137208o, CourseBottomPanel.class);
        return courseBottomPanel != null ? isFold ? m47796f7(courseBottomPanel) : m47799g7(courseBottomPanel) : m47817p7(isFold);
    }

    /* renamed from: Z7 */
    private void m47785Z7() {
        startActivity(C14125v.m54290e(this, null, this.f42483l.bbsid, null, this.f42484m, 1, m47864Y6(), this.f42484m.clazzList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a6 */
    public void m47787a6(String currentCourseId, String clazzId, Course course, List<Knowledge> chapterList) {
        this.f42493v.m51042c(currentCourseId, clazzId, course, chapterList).observe(this, new C12349g());
    }

    /* renamed from: e6 */
    private void m47793e6() {
        C16753a.m64942c(this, new C12363r());
    }

    /* renamed from: e7 */
    private List<String> m47794e7() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.choose_from_cloud));
        arrayList.add(getResources().getString(C8207R.string.cloud_pc_upload));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f7 */
    public List<TaskItem> m47796f7(CourseBottomPanel courseBottomPanel) {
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
                                CourseAuthority courseAuthority = this.f42494w;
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
                                CourseAuthority courseAuthority2 = this.f42494w;
                                if (courseAuthority2 != null && courseAuthority2.getInformation() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.homework.name())) {
                                CourseAuthority courseAuthority3 = this.f42494w;
                                if (courseAuthority3 != null && courseAuthority3.getHomework() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.exam.name())) {
                                CourseAuthority courseAuthority4 = this.f42494w;
                                if (courseAuthority4 != null && courseAuthority4.getExamine() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else {
                                if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.teachPlan.name())) {
                                    CourseAuthority courseAuthority5 = this.f42494w;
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

    /* renamed from: g6 */
    private void m47798g6(Uri videoUri) {
        if (videoUri == null) {
            return;
        }
        UriFile.factory().mo22841d().mo22828a(this, videoUri).observe(this, new Observer() { // from class: com.chaoxing.mobile.fanya.ui.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ClassCurriculumTaskActivity.m47765T4(this.f45178a, (UriFile) obj);
            }
        });
    }

    /* renamed from: g7 */
    private List<TaskItem> m47799g7(CourseBottomPanel courseBottomPanel) {
        TaskItem taskItem;
        TaskItem taskItem2;
        ArrayList arrayList = new ArrayList();
        boolean zEquals = Objects.equals(Locale.ENGLISH.getLanguage(), C37446k.m153820g(this).getLanguage());
        if (courseBottomPanel.getTools() != null && !courseBottomPanel.getTools().isEmpty()) {
            for (ToolsBean toolsBean : courseBottomPanel.getTools()) {
                if (courseBottomPanel.getTools().indexOf(toolsBean) == 0 && courseBottomPanel.getMenuButton() != null && courseBottomPanel.getMenuButton().getShow() == 1) {
                    ToolInfo toolInfo = new ToolInfo();
                    RightConfig menuButton = courseBottomPanel.getMenuButton();
                    toolInfo.setLogo(zEquals ? menuButton.getEnIcon() : menuButton.getIcon());
                    toolInfo.setOption(courseBottomPanel.getMenuButton().getOption());
                    toolInfo.setShow(courseBottomPanel.getShow());
                    taskItem = new TaskItem(zEquals ? toolsBean.getEnTitle() : toolsBean.getTitle(), TaskItem.ItemType.ITEM_LABEL_1.ordinal(), toolInfo);
                } else {
                    taskItem = new TaskItem(zEquals ? toolsBean.getEnTitle() : toolsBean.getTitle(), TaskItem.ItemType.ITEM_LABEL_2.ordinal(), (ToolInfo) null);
                }
                arrayList.add(taskItem);
                if (toolsBean.getSubTools() != null && !toolsBean.getSubTools().isEmpty()) {
                    for (BottomTool bottomTool : toolsBean.getSubTools()) {
                        if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_clazz_notice.name())) {
                            CourseAuthority courseAuthority = this.f42494w;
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
                            CourseAuthority courseAuthority2 = this.f42494w;
                            if (courseAuthority2 != null && courseAuthority2.getInformation() == 1) {
                                taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                arrayList.add(taskItem2);
                            }
                        } else if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.homework.name())) {
                            CourseAuthority courseAuthority3 = this.f42494w;
                            if (courseAuthority3 != null && courseAuthority3.getHomework() == 1) {
                                taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                arrayList.add(taskItem2);
                            }
                        } else if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.exam.name())) {
                            CourseAuthority courseAuthority4 = this.f42494w;
                            if (courseAuthority4 != null && courseAuthority4.getExamine() == 1) {
                                taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                arrayList.add(taskItem2);
                            }
                        } else {
                            if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.teachPlan.name())) {
                                CourseAuthority courseAuthority5 = this.f42494w;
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
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g8 */
    public void m47800g8() {
        C12262a.m47289a(this, this.f42484m.f23564id, this.f42483l.f23564id, "", new C12359n());
    }

    /* renamed from: i6 */
    private void m47803i6(TaskItem item) {
        CourseChapterSelectorActivity.m49261i5(this, C6932e.m25626h(this.f42484m));
        C13188j0.m50812b().m50816e(new C12347f());
    }

    /* renamed from: i8 */
    private void m47805i8(TaskItem item) {
        ArrayList<Clazz> arrayList = this.f42484m.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6932e.m25629k(this, this.f42484m.f23564id, this, new C12345e());
        } else {
            m47808k8();
        }
    }

    /* renamed from: j7 */
    private HashMap<String, String> m47807j7() {
        return new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k8 */
    public void m47808k8() {
        Intent intent = new Intent(this, (Class<?>) CreateNoticeEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mFrom", 1);
        ArrayList<Clazz> arrayList = new ArrayList<>();
        arrayList.add(this.f42483l);
        Course course = this.f42484m;
        if (course != null) {
            course.clazzList = arrayList;
        }
        C12265d.m47318b().m47322e("course", this.f42484m);
        bundle.putString("clazzId", this.f42483l.f23564id);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: m6 */
    private void m47810m6() {
        Intent intent = new Intent(this, (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f42484m);
        bundle.putParcelable("curClazz", this.f42483l);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: m7 */
    private List<String> m47811m7() {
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

    /* renamed from: n6 */
    private void m47813n6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164672J0(), this.f42484m.f23564id, this.f42483l.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: p7 */
    private List<TaskItem> m47817p7(boolean isFold) {
        return isFold ? this.f42493v.m51053o(this.f42484m, this.f42483l, this.f42494w) : this.f42493v.m51055q(this.f42484m, this.f42483l, this.f42494w);
    }

    /* renamed from: s6 */
    private void m47821s6(TaskItem item) {
        C18599q.m73209M(this, null, 32803, 32804, this.f42492u.m66994h(), C10883e.f36826J);
    }

    /* renamed from: v6 */
    private void m47825v6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164661G1(), this.f42484m.f23564id, this.f42483l.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v8 */
    public Result m47826v8(String ss2) {
        Result result = new Result();
        result.setRawData(ss2);
        DataParser.parseObject(this, result, ClassTask.class);
        return result;
    }

    /* renamed from: x6 */
    private void m47829x6(TaskItem item) {
        Intent intentM84925xa = ResourceSelectorFragment.m84925xa(this, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false);
        if (intentM84925xa != null) {
            startActivityForResult(intentM84925xa, 32801);
        }
        C21592x.m85366d().m85374i(this.f42469G);
    }

    /* renamed from: y6 */
    private void m47832y6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164685M1(), this.f42484m.f23564id, this.f42483l.f23564id, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y7 */
    public void m47833y7(C32518b<Result> response) {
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
            if (this.f42487p != null) {
                if (ClassCastScreenManager.m101093h().m101129m() == 1) {
                    this.f42487p.m48919Db(classTaskItem);
                }
                this.f42487p.m48965mb(true);
            }
        }
    }

    /* renamed from: z6 */
    private void m47835z6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164821q1(), this.f42484m.f23564id, this.f42483l.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1, 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: A6 */
    public final void m47836A6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C40492a.m164808n3(this.f42484m.f23564id, this.f42483l.f23564id));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: A8 */
    public final void m47837A8(int up2) {
        this.f42491t.getTitleView().setText(this.f42483l.name);
        if (up2 == 0) {
            this.f42491t.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
        } else {
            this.f42491t.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        }
    }

    /* renamed from: D6 */
    public final void m47838D6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164714T2(), this.f42484m.f23564id, this.f42483l.f23564id, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: D7 */
    public final void m47839D7(Course course) {
        ArrayList<Clazz> arrayList = course.clazzList;
        if (arrayList == null) {
            C6518a.m23606k(this, "该班级已被删除").m23623s();
            finish();
            return;
        }
        Course course2 = this.f42484m;
        course.isMirror = course2.isMirror;
        course.fid = course2.fid;
        this.f42484m = course;
        Iterator<Clazz> it = arrayList.iterator();
        while (it.hasNext()) {
            Clazz next = it.next();
            if (C26117w.m106852d(next.f23564id, this.f42483l.f23564id)) {
                this.f42483l = next;
                CourseAuthority courseAuthority = this.f42494w;
                if (courseAuthority == null) {
                    m47887u7();
                    m47757O7();
                    return;
                } else {
                    this.f42493v.m51064z(courseAuthority);
                    m47757O7();
                    return;
                }
            }
        }
        C6518a.m23606k(this, "该班级已被删除").m23623s();
        C37487b0.m154230T().m154273Q(this, m47871h7()).observe(this, new C12344d0());
        finish();
    }

    /* renamed from: D8 */
    public final void m47840D8() {
        this.f42491t.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        if (C26117w.m106867s(this.f42483l.name)) {
            this.f42491t.getTitleView().setOnClickListener(null);
        } else {
            this.f42491t.getTitleView().setText(this.f42496y.getTitle());
        }
    }

    /* renamed from: E8 */
    public final void m47841E8(int position) {
        int i11 = this.f42489r;
        TranslateAnimation translateAnimation = new TranslateAnimation(this.f42490s * i11, i11 * position, 0.0f, 0.0f);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(300L);
        this.f42478g.startAnimation(translateAnimation);
        this.f42490s = position;
    }

    /* renamed from: F8 */
    public final void m47843F8() {
        C13449m.m51832V(this, this.f42484m, this.f42467E);
    }

    /* renamed from: H8 */
    public void m47844H8() {
        this.f42465C = new C12305n();
        if (!this.f42464B.isEmpty()) {
            this.f42465C.m47497l(this, this.f42464B, this.f42491t);
            this.f42465C.m47495j(new C12337a());
            if (this.f42466D) {
                return;
            }
            m47855Q8();
            return;
        }
        if (C26117w.m106867s(C33967m.m137208o(this, "sp_course_task_", "active_data_" + AccountManager.m97946E().m97969F().getPuid(), ""))) {
            m47763S7();
        } else {
            m47755N8();
        }
    }

    /* renamed from: I8 */
    public final void m47846I8() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this, m47794e7());
        c40279a.m163576z(this.f42491t);
        c40279a.m163574x(new C12357l());
    }

    /* renamed from: J8 */
    public final void m47847J8() {
        DialogC7400c dialogC7400c = this.f42468F;
        if (dialogC7400c != null && !dialogC7400c.isShowing()) {
            this.f42468F.m27495y(this.f42483l.f23564id);
            this.f42468F.m27494x(this.f42483l.name);
            this.f42468F.show();
            return;
        }
        DialogC7400c dialogC7400c2 = new DialogC7400c(this);
        this.f42468F = dialogC7400c2;
        dialogC7400c2.m27486p(this.f42467E);
        this.f42468F.m27495y(this.f42483l.f23564id);
        this.f42468F.m27494x(this.f42483l.name);
        this.f42468F.m27496z(this.f42484m);
        this.f42468F.m27479A(this.f42484m.name);
        this.f42468F.m27481C(true);
        this.f42468F.m27482D(false);
        this.f42468F.show();
    }

    /* renamed from: K8 */
    public final void m47849K8() throws Resources.NotFoundException {
        if (this.f42484m.clazzList != null) {
            List<ClazzItem> listM47861V6 = m47861V6();
            SelectClazzPopupWindow selectClazzPopupWindow = new SelectClazzPopupWindow();
            this.f42463A = selectClazzPopupWindow;
            selectClazzPopupWindow.m47261c(this, listM47861V6);
            this.f42463A.m47268j(new C12354i0(listM47861V6));
            this.f42463A.m47269k(this, this.f42491t);
            m47837A8(0);
        }
    }

    /* renamed from: L8 */
    public final void m47850L8() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.close_ppt)).m24869N(getResources().getString(C8207R.string.screen_cast_status), new DialogInterfaceOnClickListenerC12351h()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: N6 */
    public final void m47852N6() {
        Intent intent = new Intent(this, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f42484m.f23564id);
        bundle.putString("title", getString(C8207R.string.create_class_title));
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: Q7 */
    public void m47854Q7() {
        if (this.f42467E != null) {
            m47847J8();
        } else {
            ((InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154055A(this.f42484m.f23564id, this.f42483l.f23564id, "").observe(this, new C12352h0());
        }
    }

    /* renamed from: Q8 */
    public final void m47855Q8() {
        this.f42493v.m51058t(this.f42484m.f23564id, this.f42483l.f23564id).observe(this, new C12339b());
    }

    /* renamed from: R6 */
    public final void m47856R6(List<ClazzItem> list) {
        Intent intent = new Intent(this, (Class<?>) CourseClassWindowSearchActivity.class);
        intent.putParcelableArrayListExtra("classInfos", (ArrayList) list);
        startActivityForResult(intent, 32816);
    }

    /* renamed from: R8 */
    public final void m47858R8() {
        int iM137204k = C33967m.m137204k(this, "sp_course_task_", m47875k7("app_version_code"), 0);
        try {
            int i11 = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
            if (i11 > iM137204k) {
                C33967m.m137216w(this, "sp_course_task_", m47875k7("sp_course_active_code"), 0);
                C33967m.m137187A(this, "sp_course_task_", m47875k7("active_data"), "");
                C33967m.m137216w(this, "sp_course_task_", m47875k7("app_version_code"), i11);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: S6 */
    public final void m47859S6(String name) {
        Intent intent = new Intent(this, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f42484m.f23564id);
        bundle.putString("clazzid", this.f42483l.f23564id);
        bundle.putString("clazzname", this.f42483l.name);
        bundle.putString("title", getString(C8207R.string.teacher_class_name));
        intent.putExtras(bundle);
        startActivityForResult(intent, 32800);
    }

    /* renamed from: V6 */
    public final List<ClazzItem> m47861V6() {
        ArrayList arrayList = new ArrayList();
        ArrayList<Clazz> arrayList2 = this.f42484m.clazzList;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator<Clazz> it = this.f42484m.clazzList.iterator();
            while (it.hasNext()) {
                Clazz next = it.next();
                ClazzItem clazzItem = new ClazzItem();
                if (C26117w.m106852d(next.f23564id, this.f42483l.f23564id)) {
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

    /* renamed from: X6 */
    public final void m47862X6() {
        ArrayList<Clazz> arrayList = this.f42484m.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6932e.m25630l(this, this.f42484m.f23564id, this, true, new C12342c0());
        } else {
            this.f42493v.m51064z(this.f42494w);
        }
    }

    /* renamed from: X7 */
    public void m47863X7() {
        Intent intent = new Intent(this, (Class<?>) TeacherCourseActivity.class);
        Course course = this.f42484m;
        if (course.isMirror == 1) {
            C8528c.m32296c(course.fid);
        } else {
            C40267b.m163477b(null, null, null, null, null, null);
        }
        C12265d.m47318b().m47322e("course", this.f42484m);
        startActivity(intent);
    }

    /* renamed from: Y6 */
    public final int m47864Y6() {
        if (!this.f42484m.clazzList.isEmpty()) {
            for (int i11 = 0; i11 < this.f42484m.clazzList.size(); i11++) {
                if (C26117w.m106852d(this.f42484m.clazzList.get(i11).f23564id, this.f42483l.f23564id)) {
                    return i11;
                }
            }
        }
        return 0;
    }

    /* renamed from: c7 */
    public final String m47865c7() {
        StringBuilder sb2 = new StringBuilder();
        List<String> listM47814o7 = m47814o7();
        for (int i11 = 0; i11 < listM47814o7.size(); i11++) {
            String str = listM47814o7.get(i11);
            if (i11 == listM47814o7.size() - 1) {
                sb2.append(str);
            } else {
                sb2.append(str + ",");
            }
        }
        return sb2.toString();
    }

    /* renamed from: c8 */
    public final void m47866c8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86616B5(this.f42483l.f23564id));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: d6 */
    public final void m47867d6(ClazzItem selectClass) {
        Iterator<Clazz> it = this.f42484m.clazzList.iterator();
        while (it.hasNext()) {
            Clazz next = it.next();
            if (C26117w.m106852d(next.f23564id, selectClass.getItemId())) {
                this.f42483l = next;
                ClassTaskCurriculumFragment classTaskCurriculumFragment = this.f42487p;
                if (classTaskCurriculumFragment != null && classTaskCurriculumFragment.isAdded()) {
                    this.f42487p.m48941Ub(this.f42483l);
                    this.f42487p.m48943Vb(this.f42484m);
                    this.f42487p.m48965mb(true);
                    this.f42487p.m48960ib();
                }
                ClassCastScreenManager.m101093h().m101134r(this.f42483l.f23564id, this.f42484m.f23564id);
            }
        }
        m47837A8(0);
    }

    /* renamed from: e8 */
    public final void m47869e8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C37477c.m154049o(this.f42484m.f23564id, this.f42483l.f23564id));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: f8 */
    public final void m47870f8(String url) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: h7 */
    public final ResourceLog m47871h7() {
        Resource resource = new Resource();
        resource.setCataid("100000032");
        resource.setKey(this.f42483l.f23564id);
        resource.setCataName("班课");
        resource.setContent(m47881r7());
        return C20740h.m82051q(this, resource);
    }

    /* renamed from: h8 */
    public final void m47872h8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C37477c.m154050p());
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: j6 */
    public final void m47873j6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86763L2(this.f42484m.f23564id, this.f42483l.f23564id));
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: k6 */
    public void m47874k6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("ppt");
        arrayList.add("pptx");
        arrayList.add("pptm");
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(100);
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setSupportExp(arrayList);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C12358m());
    }

    /* renamed from: k7 */
    public String m47875k7(String spKey) {
        return spKey + "_" + AccountManager.m97946E().m97969F().getPuid();
    }

    /* renamed from: l8 */
    public final void m47876l8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86748K2(this.f42484m.f23564id, this.f42483l.f23564id, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: m8 */
    public final void m47877m8() {
        C22674c.m90871b(this, "作业", C37477c.m154042h(this.f42484m.f23564id, this.f42483l.f23564id, 1));
    }

    /* renamed from: o6 */
    public final void m47878o6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164704R0(), this.f42484m.f23564id, this.f42483l.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        webViewerParams.setShowCloseBtnOnForwardPage(0);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("course", (Parcelable) this.f42484m);
        ClassTaskCurriculumFragment classTaskCurriculumFragment = this.f42487p;
        intent.putExtra("curriculumChanged", (classTaskCurriculumFragment == null || !classTaskCurriculumFragment.isAdded()) ? false : this.f42487p.m48958hb());
        setResult(0, intent);
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeToCloseBefore() {
        Intent intent = new Intent();
        intent.putExtra("course", (Parcelable) this.f42484m);
        setResult(0, intent);
        super.onSwipeToCloseBefore();
    }

    /* renamed from: p8 */
    public final void m47879p8() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C37477c.m154054t(this.f42484m.f23564id, this.f42483l.f23564id));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: q6 */
    public final void m47880q6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164746b1(), this.f42484m.f23564id, this.f42483l.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: r7 */
    public final String m47881r7() {
        JSONObject jSONObject = new JSONObject();
        C33968n.m137221b(new C12348f0(jSONObject));
        return jSONObject.toString();
    }

    /* renamed from: r8 */
    public final Course m47882r8(String ss2) {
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
                    Collection<? extends Clazz> arrayList = (List) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optString("data"), new C12346e0().m2969g());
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

    /* renamed from: t6 */
    public final void m47884t6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164631A1(), this.f42484m.f23564id, this.f42483l.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(2);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: t8 */
    public final Result m47885t8(String rawData) {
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

    /* renamed from: v7 */
    public final void m47888v7() {
        Clazz clazz = this.f42483l;
        String str = clazz.f23564id;
        Course course = this.f42484m;
        TeacherClassManagerActivity.m50357v7(this, str, course.f23564id, clazz.name, course.isMirror);
    }

    /* renamed from: w6 */
    public final void m47889w6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164816p1(), this.f42484m.f23564id, this.f42483l.f23564id, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 1, 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: x8 */
    public final void m47890x8() {
        this.f42491t.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        m47891y8();
        Clazz clazz = this.f42483l;
        if (clazz == null || clazz.studentcount <= 0) {
            this.f42481j.setText("学生(0)");
        } else {
            this.f42481j.setText("学生(" + this.f42483l.studentcount + ")");
        }
        int i11 = this.f42485n;
        if (i11 == 1) {
            this.f42491t.getRightAction().setVisibility(8);
            this.f42480i.setWeightSum(3.0f);
            this.f42475d.setVisibility(0);
            this.f42482k.setVisibility(0);
            this.f42481j.setVisibility(0);
            this.f42491t.getRightAction().setText(getResources().getString(C8207R.string.course_teacher_manage));
            return;
        }
        if (i11 == 2) {
            this.f42491t.getRightAction().setVisibility(0);
            this.f42480i.setWeightSum(3.0f);
            this.f42475d.setVisibility(0);
            this.f42482k.setVisibility(0);
            this.f42481j.setVisibility(0);
            this.f42491t.getRightAction().setText(getResources().getString(C8207R.string.course_teacher_manage));
            return;
        }
        this.f42480i.setWeightSum(3.0f);
        this.f42475d.setVisibility(0);
        this.f42481j.setVisibility(0);
        this.f42482k.setVisibility(0);
        this.f42491t.getRightAction().setVisibility(8);
        this.f42491t.getRightAction().setText(getResources().getString(C8207R.string.course_teacher_manage));
    }

    /* renamed from: z8 */
    public final void m47892z8(int current_index, boolean refresh) {
        ClassTaskCurriculumFragment classTaskCurriculumFragment;
        if (current_index == 0) {
            this.f42476e.setTextColor(this.f42486o.getResources().getColor(C8207R.color.blue_0099ff));
            this.f42477f.setTextColor(this.f42486o.getResources().getColor(C8207R.color.color_808080));
            this.f42479h.setDisplayedChild(0);
            return;
        }
        this.f42476e.setTextColor(this.f42486o.getResources().getColor(C8207R.color.color_808080));
        this.f42477f.setTextColor(this.f42486o.getResources().getColor(C8207R.color.blue_0099ff));
        this.f42479h.setDisplayedChild(1);
        if (!refresh || (classTaskCurriculumFragment = this.f42487p) == null) {
            return;
        }
        classTaskCurriculumFragment.m48964lb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B6 */
    public void m47730B6(TaskItem item) {
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_camera.name())) {
            m47776V8(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_image.name())) {
            m47816p6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_cloud.name())) {
            m47830x7(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_video.name())) {
            m47739F6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_subscribe.name())) {
            m47829x6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_note.name())) {
            m47821s6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_copy_link.name())) {
            m47744H6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_chapter.name())) {
            m47803i6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_clazz_notice.name())) {
            m47805i8(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_course_resource.name())) {
            m47733C6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_class_discuss.name())) {
            m47810m6();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_discuss.name())) {
            m47761P8();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_web.name())) {
            if (C26117w.m106852d(item.getInfo().getTitle(), getString(C8207R.string.attach_resource))) {
                m47733C6(item);
            } else if (C26117w.m106852d(item.getInfo().getTitle(), getString(C8207R.string.attach_local_pc_file))) {
                this.f42471I = 1;
                m47815o8(item);
            } else {
                m47815o8(item);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B8 */
    public void m47731B8(List<ClassTask> list) {
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12361p()).m135168c("https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154119X(m47771U6(list), this.f42484m.f23564id, this.f42483l.f23564id, !C26117w.m106867s("") ? 1 : 0, m47807j7()).observe(this, new C12360o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C8 */
    public void m47734C8() {
        Attachment attachmentM47779W6 = m47779W6();
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachmentM47779W6);
        new C8722h0(this).m33446g(this.f42483l.chatid, true, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E7 */
    public void m47737E7(Result data) {
        if (data.getStatus() == 1) {
            ClassTaskCurriculumFragment classTaskCurriculumFragment = this.f42487p;
            if (classTaskCurriculumFragment != null) {
                classTaskCurriculumFragment.m48965mb(true);
                return;
            }
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: F6 */
    private void m47739F6(TaskItem item) {
        C22784o.m91417q(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J7 */
    public void m47747J7(Result data) {
        if (data.getStatus() == 1) {
            ClassTaskItem classTaskItem = new ClassTaskItem();
            if (data.getData() != null) {
                ClassTask classTask = (ClassTask) data.getData();
                classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_TASK);
                classTaskItem.setClassTask(classTask);
                if (ClassCastScreenManager.m101093h().m101129m() == 1) {
                    this.f42487p.m48919Db(classTaskItem);
                }
            }
            ClassTaskCurriculumFragment classTaskCurriculumFragment = this.f42487p;
            if (classTaskCurriculumFragment != null) {
                classTaskCurriculumFragment.m48965mb(true);
                return;
            }
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: K7 */
    private void m47749K7() {
        this.f42489r = C6515e.m23596a(this).getWidth() / 2;
    }

    /* renamed from: L6 */
    private void m47751L6(List<CloudDiskFile1> selectedCloudList) {
        m47789b6(C12276j.m47391a(selectedCloudList));
    }

    /* renamed from: O7 */
    private void m47757O7() {
        m47767T7();
        m47840D8();
        m47890x8();
        ClassTaskCurriculumFragment classTaskCurriculumFragment = this.f42487p;
        if (classTaskCurriculumFragment != null) {
            classTaskCurriculumFragment.m48943Vb(this.f42484m);
        }
    }

    /* renamed from: P6 */
    private void m47759P6(ArrayList<Attachment> listNote) {
        m47789b6(C12276j.m47394d(listNote));
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m47765T4(ClassCurriculumTaskActivity classCurriculumTaskActivity, UriFile uriFile) {
        classCurriculumTaskActivity.getClass();
        if (uriFile == null) {
            return;
        }
        if (UriFile.isFileUri(uriFile.getUri())) {
            String path = uriFile.getUri().getPath();
            if (C33960f.m137127c(path) || !new File(path).isFile()) {
                C6518a.m23606k(classCurriculumTaskActivity, "无效视频文件").m23623s();
                return;
            }
        }
        if (uriFile.length() > 209715200) {
            C6518a.m23606k(classCurriculumTaskActivity, "视频文件超过200M").m23623s();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(uriFile.getUri());
        classCurriculumTaskActivity.m47773U8(arrayList);
    }

    /* renamed from: U7 */
    private void m47772U7(AlbumResult result) {
        List<Uri> selectedList = result.getSelectedList();
        if (selectedList.isEmpty()) {
            return;
        }
        m47768T8(selectedList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b6 */
    public void m47789b6(List<Resource> listSelected) {
        if (listSelected.isEmpty()) {
            return;
        }
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12368w()).m135168c("https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154135d0(this.f42484m.f23564id, this.f42483l.f23564id, m47804i7(listSelected)).observe(this, new C12366u());
    }

    /* renamed from: c6 */
    private void m47791c6(String teachPlan) {
        if (C33960f.m137127c(teachPlan)) {
            return;
        }
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12365t()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154067E(this.f42484m.f23564id, this.f42483l.f23564id, teachPlan).observe(this, new C12364s());
    }

    /* renamed from: i7 */
    private String m47804i7(List<Resource> listSelected) {
        return C12276j.m47395e(listSelected);
    }

    /* renamed from: o8 */
    private void m47815o8(TaskItem item) {
        if (item.getInfo() != null) {
            String url = item.getInfo().getUrl();
            if (!C33960f.m137127c(url)) {
                WebViewerParams webViewerParams = new WebViewerParams();
                if (url.contains("{courseId}") || url.contains("{classId}") || url.contains("{puid}")) {
                    url = url.replace("{courseId}", this.f42484m.f23564id).replace("{classId}", this.f42483l.f23564id).replace("{puid}", AccountManager.m97946E().m97969F().getPuid());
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

    /* renamed from: p6 */
    private void m47816p6(TaskItem item) {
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
    /* renamed from: r6 */
    public void m47819r6() {
        if (C16689r1.m64771c()) {
            C16689r1.m64774f(this.f42486o);
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87036e5(this.f42484m.f23564id, this.f42483l.f23564id, AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: x7 */
    private void m47830x7(TaskItem item) {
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
        cloudSelectRules.setSubscribeSupportExp(m47811m7());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setChooseSuKe(1);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C12353i());
    }

    /* renamed from: I7 */
    public final void m47845I7(Result data, List<CloudDiskFile1> attachments) {
        if (data.getStatus() == 1) {
            ClassTaskCurriculumFragment classTaskCurriculumFragment = this.f42487p;
            if (classTaskCurriculumFragment != null) {
                classTaskCurriculumFragment.m48963kb();
                return;
            }
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: M7 */
    public final void m47851M7() {
        m47752L7();
        ClassCastScreenManager.m101093h().m101134r(this.f42483l.f23564id, this.f42484m.f23564id);
    }

    /* renamed from: Q6 */
    public final void m47853Q6(List<CloudDiskFile1> attachments) {
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12370y()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154108R1(this.f42484m.f23564id, this.f42483l.f23564id, C41243d.m166798a().m107913D(attachments), AccountManager.m97946E().m97969F().getFid()).observe(this, new C12369x(attachments));
    }

    /* renamed from: R7 */
    public final void m47857R7(boolean checkStatus) {
        ClassCastScreenManager.m101093h().m101122a0(this, "", checkStatus, this.f42488q, new C12371z(checkStatus));
    }

    /* renamed from: T6 */
    public final void m47860T6(ArrayList<CloudDiskFile1> selectedCloudList) {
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
        m47853Q6(selectedCloudList);
        if (i11 > 0) {
            C6518a.m23606k(this, "部分PPT大于200M，无法打开").m23623s();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void addMission(C32548f event) {
        event.m132450a();
        m47892z8(1, true);
    }

    /* renamed from: d8 */
    public final void m47868d8() {
        C6934g.m25647g().m25674q(this, "", 2, String.format(C40492a.m164831s1(this.f42483l.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f42484m.f23564id), new Object[0]));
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
        if (!C26117w.m106867s(strM50859b) && C26117w.m106852d(strM50858a, this.f42483l.f23564id)) {
            this.f42483l.name = strM50859b;
            m47840D8();
            DialogC7400c dialogC7400c = this.f42468F;
            if (dialogC7400c != null && dialogC7400c.isShowing()) {
                this.f42468F.m27494x(this.f42483l.name);
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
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
                    m47759P6(arrayList2);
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
                m47759P6(arrayList3);
                return;
            }
            return;
        }
        if (requestCode == 32805) {
            if (resultCode == -1 && data != null) {
                m47775V7((JCameraResult) data.getParcelableExtra("data"));
                return;
            }
            return;
        }
        if (requestCode == 32806) {
            if (resultCode == -1 && data != null) {
                m47751L6(data.getParcelableArrayListExtra("data"));
                return;
            }
            return;
        }
        if (requestCode == 32807) {
            if (resultCode == -1 && data != null) {
                m47772U7(AlbumSelector.m27595e(data));
                return;
            }
            return;
        }
        if (requestCode == 65331) {
            if (resultCode == -1 && data != null) {
                m47798g6(data.getData());
                return;
            }
            return;
        }
        if (requestCode == 65332) {
            if (resultCode == -1 && data != null) {
                m47798g6(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
                return;
            }
            return;
        }
        if (requestCode == 32808) {
            if (resultCode == -1 && data != null) {
                m47753M6(data);
                return;
            }
            return;
        }
        if (requestCode == 32816) {
            if (resultCode == -1 && data != null && (clazzItem = (ClazzItem) data.getParcelableExtra("selectClass")) != null) {
                m47867d6(clazzItem);
                return;
            }
            return;
        }
        if (requestCode == 32817 && data != null) {
            Course course = (Course) data.getParcelableExtra("course");
            if (data.getBooleanExtra("deleteCourse", false)) {
                setResult(-1, data);
                finish();
            } else {
                this.f42484m = course;
                m47840D8();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (v11 == this.f42491t.getTitleView()) {
            m47854Q7();
        } else if (id2 == C8207R.id.rb_tab_ppt) {
            this.f42490s = 0;
        } else if (id2 == C8207R.id.rb_tab_task) {
            this.f42490s = 1;
        } else if (id2 == C8207R.id.mission_chat) {
            m47888v7();
        } else if (id2 == C8207R.id.mission_add) {
            m47844H8();
        } else if (id2 == C8207R.id.mission_student) {
            m47888v7();
        } else if (id2 == C8207R.id.mission_control) {
            if (this.f42488q == 1) {
                m47850L8();
            } else {
                m47857R7(false);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_class_curriculum_task);
        EventBus.getDefault().register(this);
        this.f42493v = (ClassTaskViewModel) new ViewModelProvider(this).get(ClassTaskViewModel.class);
        this.f42486o = this;
        this.f42492u = new C17300b(this);
        Intent intent = getIntent();
        this.f42496y = (Curriculum) intent.getParcelableExtra("curriculum");
        this.f42494w = (CourseAuthority) intent.getParcelableExtra("courseAuthority");
        this.f42495x = intent.getStringExtra("personId");
        m47858R8();
        if (this.f42496y == null) {
            C6518a.m23606k(this, "参数错误").m23623s();
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        Course course = new Course();
        this.f42484m = course;
        course.f23564id = this.f42496y.getCourseId();
        this.f42484m.name = this.f42496y.getCourseName();
        this.f42484m.fid = this.f42496y.getFid();
        this.f42484m.isMirror = this.f42496y.getIsMirror();
        Clazz clazz = new Clazz();
        this.f42483l = clazz;
        clazz.f23564id = this.f42496y.getClassId();
        this.f42483l.name = this.f42496y.getClassName();
        this.f42483l.course = this.f42484m;
        m47754N7();
        m47862X6();
        m47767T7();
        m47840D8();
        m47890x8();
        m47851M7();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        ClassCastScreenManager.m101093h().m101118W(this.f42470H);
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
        m47857R7(true);
        ClassCastScreenManager.m101093h().m101123c(this, this.f42470H);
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
        m47862X6();
    }

    /* renamed from: s8 */
    public final CourseQrCode m47883s8(String rawData) {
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

    /* renamed from: u7 */
    public final void m47887u7() {
        C12315i.m47565A().m47602v(this.f42484m.f23564id, this, new C12367v()).observe(this, new C12356k());
    }

    /* renamed from: y8 */
    public final void m47891y8() {
        this.f42488q = ClassCastScreenManager.m101093h().m101129m();
        if (isFinishing()) {
            return;
        }
        if (this.f42488q == 1) {
            this.f42475d.setText(getResources().getString(C8207R.string.mission_control_close));
            this.f42475d.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_close, 0, 0);
            this.f42475d.setTextColor(getResources().getColor(C8207R.color.color_screen_close));
        } else {
            this.f42475d.setText(getResources().getString(C8207R.string.mission_control_open));
            this.f42475d.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.mission_control_open, 0, 0);
            this.f42475d.setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        }
    }

    /* renamed from: T7 */
    private void m47767T7() {
    }
}
