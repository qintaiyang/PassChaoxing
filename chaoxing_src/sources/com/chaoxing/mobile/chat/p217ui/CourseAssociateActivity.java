package com.chaoxing.mobile.chat.p217ui;

import ae.C0133a;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import be.C2947a;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6930c;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.course.FolderChildListActivity;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttCourseDiscuss;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8722h0;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.CourseAssociateAdapter;
import com.chaoxing.mobile.chat.widget.C10254v;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.bean.CourseData;
import com.chaoxing.mobile.fanya.C12262a;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.C12276j;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.TaskItem;
import com.chaoxing.mobile.fanya.p229ui.C13188j0;
import com.chaoxing.mobile.fanya.p229ui.ClassTaskActivity;
import com.chaoxing.mobile.fanya.p229ui.ClassTopicDiscussionActivity;
import com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectorActivity;
import com.chaoxing.mobile.fanya.p229ui.TeacherCourseActivity;
import com.chaoxing.mobile.fanya.persistence.C12310d;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.fanya.viewmodel.ClassTaskViewModel;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.note.C17300b;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.BottomTool;
import com.chaoxing.mobile.webapp.RightConfig;
import com.chaoxing.mobile.webapp.ToolInfo;
import com.chaoxing.mobile.webapp.ToolType;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.bean.CourseBottomPanel;
import com.chaoxing.mobile.webapp.bean.ToolsBean;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.tencent.open.SocialConstants;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import ie.C33964j;
import ie.C33967m;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1156zg.C41939h;
import p514df.C32546e;
import p514df.C32548f;
import p514df.C32560l;
import p514df.C32562m;
import p584ft.C33154n;
import p740le.C37446k;
import p746lm.InterfaceC37478d;
import p878q9.C39258a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseAssociateActivity extends BaseActivity implements View.OnClickListener, CourseAssociateAdapter.InterfaceC9472c {

    /* renamed from: E */
    public static final String f31656E = "CourseAssociateActivity";

    /* renamed from: F */
    public static final int f31657F = 65281;

    /* renamed from: G */
    public static final String f31658G = "chat_active_data";

    /* renamed from: H */
    public static final String f31659H = "sp_chat_course_task_";

    /* renamed from: I */
    public static final int f31660I = 32805;

    /* renamed from: J */
    public static final int f31661J = 32806;

    /* renamed from: K */
    public static final int f31662K = 32807;

    /* renamed from: L */
    public static final int f31663L = 32801;

    /* renamed from: M */
    public static final int f31664M = 32803;

    /* renamed from: N */
    public static final int f31665N = 32804;

    /* renamed from: O */
    public static final int f31666O = 32808;

    /* renamed from: C */
    public C10254v f31669C;

    /* renamed from: a */
    public CToolbar f31671a;

    /* renamed from: b */
    public SwipeRecyclerView f31672b;

    /* renamed from: c */
    public LoadMoreFooter f31673c;

    /* renamed from: d */
    public View f31674d;

    /* renamed from: e */
    public RelativeLayout f31675e;

    /* renamed from: f */
    public TextView f31676f;

    /* renamed from: g */
    public View f31677g;

    /* renamed from: h */
    public CourseAssociateAdapter f31678h;

    /* renamed from: l */
    public int f31682l;

    /* renamed from: o */
    public int f31685o;

    /* renamed from: p */
    public int f31686p;

    /* renamed from: q */
    public boolean f31687q;

    /* renamed from: r */
    public ChatCourseInfo f31688r;

    /* renamed from: s */
    public C12315i f31689s;

    /* renamed from: t */
    public ClassTaskViewModel f31690t;

    /* renamed from: u */
    public Course f31691u;

    /* renamed from: v */
    public Clazz f31692v;

    /* renamed from: x */
    public C17300b f31694x;

    /* renamed from: i */
    public List<Course> f31679i = new ArrayList();

    /* renamed from: j */
    public Map<String, String> f31680j = new HashMap();

    /* renamed from: k */
    public List<Course> f31681k = new ArrayList();

    /* renamed from: m */
    public List<Course> f31683m = new ArrayList();

    /* renamed from: n */
    public List<Course> f31684n = new ArrayList();

    /* renamed from: w */
    public List<TaskItem> f31693w = new ArrayList();

    /* renamed from: y */
    public InterfaceC37626h f31695y = new InterfaceC37626h() { // from class: com.chaoxing.mobile.chat.ui.g2
        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public final void mo23860a(C37624f c37624f, C37624f c37624f2, int i11) {
            CourseAssociateActivity.m36428T4(this.f33095a, c37624f, c37624f2, i11);
        }
    };

    /* renamed from: z */
    public Paint f31696z = new Paint();

    /* renamed from: A */
    public InterfaceC37623e f31667A = new C9464u();

    /* renamed from: B */
    public Observer<Resource> f31668B = new C9445b();

    /* renamed from: D */
    public C21592x.a f31670D = new C9452i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$a */
    public class C9444a implements Observer<C32518b<Result<List<CourseData>>>> {
        public C9444a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<List<CourseData>>> response) {
            String message;
            if (response.m132376g()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
                Result<List<CourseData>> result = response.f125855c;
                if (result != null && result.getResult() == 1) {
                    CourseAssociateActivity.this.f31679i.clear();
                    CourseAssociateActivity.this.f31680j.clear();
                    List<CourseData> data = result.getData();
                    if (!C33960f.m137131g(data)) {
                        for (CourseData courseData : data) {
                            Course course = new Course();
                            course.f23564id = courseData.getCourseid();
                            course.name = courseData.getCourseName();
                            course.teacherfactor = courseData.getCreaterName();
                            course.imageurl = courseData.getImageurl();
                            CourseAssociateActivity.this.m36492V5(course);
                            CourseAssociateActivity.this.f31680j.put(course.f23564id, courseData.getClazzid());
                        }
                    }
                    if (CourseAssociateActivity.this.f31679i.isEmpty()) {
                        CourseAssociateActivity.this.f31676f.setVisibility(0);
                    } else {
                        CourseAssociateActivity.this.f31676f.setVisibility(8);
                    }
                    CourseAssociateActivity.this.f31678h.notifyDataSetChanged();
                    CourseAssociateActivity.this.f31672b.m131417o(false, false);
                    return;
                }
                AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                if (("getSycnClass " + result) == null) {
                    message = "error";
                } else {
                    message = result.getMessage();
                }
                abstractC6346oM23008u.mo22909i(CourseAssociateActivity.f31656E, message);
                return;
            }
            if (response.m132373d()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
                C6335d.m22919d().m23008u().mo22903b(CourseAssociateActivity.f31656E, "getSycnClass", response.f125856d);
                C6518a.m23606k(CourseAssociateActivity.this.getApplicationContext(), response.f125856d.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$b */
    public class C9445b implements Observer<Resource> {
        public C9445b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Resource resource) {
            if (resource != null) {
                CourseAssociateActivity.this.m36498h7(resource);
                CourseAssociateActivity.this.m36494X6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$c */
    public class C9446c implements C10254v.f {
        public C9446c() {
        }

        @Override // com.chaoxing.mobile.chat.widget.C10254v.f
        /* renamed from: a */
        public void mo36506a() {
            CourseAssociateActivity.this.m36458i7();
        }

        @Override // com.chaoxing.mobile.chat.widget.C10254v.f
        /* renamed from: b */
        public void mo36507b(TaskItem item) {
            CourseAssociateActivity.this.m36453g6(item);
        }

        @Override // com.chaoxing.mobile.chat.widget.C10254v.f
        /* renamed from: c */
        public void mo36508c() {
            CourseAssociateActivity.this.m36427S6();
        }

        @Override // com.chaoxing.mobile.chat.widget.C10254v.f
        public void onDismiss() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$d */
    public class C9447d implements C12262a.a {
        public C9447d() {
        }

        @Override // com.chaoxing.mobile.fanya.C12262a.a
        /* renamed from: a */
        public void mo36509a(List<ClassTask> chooseList) {
            CourseAssociateActivity.this.m36438Y6(chooseList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$e */
    public class C9448e implements Observer<C32518b<CourseBaseResponse>> {
        public C9448e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseAssociateActivity.this.f31677g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
                if (apiResponse.f125855c.getResult() == 1) {
                    EventBus.getDefault().post(new C32548f(0));
                    C6518a.m23606k(CourseAssociateActivity.this, apiResponse.f125855c.getMsg()).m23623s();
                    return;
                } else {
                    C6518a.m23606k(CourseAssociateActivity.this, apiResponse.f125855c.getErrorMsg()).m23623s();
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$f */
    public class C9449f extends AbstractC33340c<CourseBaseResponse> {
        public C9449f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$g */
    public class C9450g implements Observer<C32518b<DataModel<CourseBottomPanel>>> {
        public C9450g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseBottomPanel>> response) {
            if (response.m132375f()) {
                CourseAssociateActivity.this.f31677g.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
                if (response.f125855c.getResult() == 1) {
                    CourseAssociateActivity.this.m36412G6(response.f125855c.getData());
                    return;
                } else {
                    CourseAssociateActivity.this.m36451f7();
                    return;
                }
            }
            if (response.m132373d()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
                CourseAssociateActivity.this.m36451f7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$h */
    public class C9451h implements Observer<List<Object>> {
        public C9451h() {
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
            CourseAssociateActivity.this.m36435W5(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$i */
    public class C9452i implements C21592x.a {
        public C9452i() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> listSelected) {
            CourseAssociateActivity.this.m36435W5(listSelected);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$j */
    public class C9453j implements C13188j0.a {
        public C9453j() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13188j0.a
        /* renamed from: a */
        public void mo26205a(Course course, ArrayList<Knowledge> chapterList) {
            CourseAssociateActivity courseAssociateActivity = CourseAssociateActivity.this;
            courseAssociateActivity.m36429T5(courseAssociateActivity.f31691u.f23564id, CourseAssociateActivity.this.f31692v.f23564id, course, chapterList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$k */
    public class C9454k implements CToolbar.InterfaceC8173c {
        public C9454k() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == CourseAssociateActivity.this.f31671a.getLeftAction()) {
                CourseAssociateActivity.this.onBackPressed();
            } else if (view == CourseAssociateActivity.this.f31671a.getRightAction2()) {
                if (CourseAssociateActivity.this.f31685o == 0) {
                    CourseAssociateActivity.this.m36488C6();
                } else {
                    CourseAssociateActivity.this.m36487A6();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$l */
    public class C9455l implements Observer<C32518b<Result>> {
        public C9455l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                CourseAssociateActivity.this.f31677g.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
                CourseAssociateActivity.this.m36410F6(response);
            } else if (response.m132373d()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$m */
    public class C9456m implements Observer<Course> {
        public C9456m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                course.isMirror = CourseAssociateActivity.this.f31691u.isMirror;
                course.fid = CourseAssociateActivity.this.f31691u.fid;
                CourseAssociateActivity.this.f31691u = course;
            }
            CourseAssociateActivity.this.m36432U6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$n */
    public class C9457n implements C6930c.a {
        public C9457n() {
        }

        @Override // com.chaoxing.fanya.aphone.C6930c.a
        /* renamed from: a */
        public void mo25616a(List<Resource> chooseList) {
            CourseAssociateActivity.this.m36435W5(chooseList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$o */
    public class DialogInterfaceOnClickListenerC9458o implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9458o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseAssociateActivity.this.m36440Z6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$p */
    public class C9459p implements Observer<C32518b<Result>> {
        public C9459p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseAssociateActivity.this.f31677g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
                Result result = apiResponse.f125855c;
                if (result != null) {
                    CourseAssociateActivity.this.m36414H6(result);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$q */
    public class C9460q extends AbstractC33340c<Result> {
        public C9460q() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return CourseAssociateActivity.this.m36436W6(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$r */
    public class C9461r implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ Course f31714a;

        /* renamed from: b */
        public final /* synthetic */ String f31715b;

        public C9461r(final Course val$course, final String val$clazzName) {
            this.f31714a = val$course;
            this.f31715b = val$clazzName;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132376g()) {
                String str = response.f125855c;
                if (!C26117w.m106867s(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.optInt("result") == 1) {
                            CourseChatActivity.f31746X2.put(this.f31714a.f23564id, jSONObject.optString("clazzid"));
                            CourseAssociateActivity.this.f31683m.add(this.f31714a);
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                CourseAssociateActivity.this.m36493X5(this.f31715b);
                return;
            }
            if (response.m132373d()) {
                CourseAssociateActivity.this.m36493X5(this.f31715b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$s */
    public class C9462s extends RecyclerView.OnScrollListener {
        public C9462s() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            CourseAssociateActivity.this.m36490P6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$t */
    public class C9463t extends ClickableSpan {
        public C9463t() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            CourseAssociateActivity.this.m36487A6();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$u */
    public class C9464u implements InterfaceC37623e {
        public C9464u() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            C6335d.m22919d().m23008u().mo22935D("OnItemMenuClickListener = " + position);
            CourseAssociateActivity courseAssociateActivity = CourseAssociateActivity.this;
            courseAssociateActivity.m36497e7((Course) courseAssociateActivity.f31679i.get(position));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$v */
    public class DialogInterfaceOnClickListenerC9465v implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9465v() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseAssociateActivity.this.f31672b.m131421s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$w */
    public class DialogInterfaceOnClickListenerC9466w implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Course f31721a;

        public DialogInterfaceOnClickListenerC9466w(final Course val$course) {
            this.f31721a = val$course;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws NoSuchAlgorithmException {
            CourseAssociateActivity.this.m36499p6(this.f31721a);
            CourseAssociateActivity.this.f31672b.m131421s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$x */
    public class C9467x implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Course f31723a;

        public C9467x(final Course val$course) {
            this.f31723a = val$course;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> response) {
            if (response.m132375f()) {
                CourseAssociateActivity.this.f31677g.setVisibility(0);
                return;
            }
            String str = "操作失败";
            if (response.m132376g()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
                TData<String> tData = response.f125855c;
                if (tData == null) {
                    C6518a.m23606k(CourseAssociateActivity.this, "操作失败").m23623s();
                    return;
                }
                if (tData.getResult() == 1) {
                    if (CourseAssociateActivity.this.f31679i != null && !CourseAssociateActivity.this.f31679i.isEmpty()) {
                        Iterator it = CourseAssociateActivity.this.f31679i.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Course course = (Course) it.next();
                            if (C26117w.m106852d(this.f31723a.f23564id, course.f23564id)) {
                                CourseAssociateActivity.this.f31679i.remove(course);
                                break;
                            }
                        }
                    }
                    if (CourseAssociateActivity.this.f31679i.isEmpty()) {
                        CourseAssociateActivity.this.f31676f.setVisibility(0);
                    } else {
                        CourseAssociateActivity.this.f31676f.setVisibility(8);
                    }
                    CourseAssociateActivity.this.f31678h.notifyDataSetChanged();
                    EventBus.getDefault().post(new C32560l(new ArrayList(CourseAssociateActivity.this.f31679i)));
                    return;
                }
                String errorMsg = tData.getErrorMsg();
                if (!C26117w.m106867s(errorMsg)) {
                    str = errorMsg;
                }
                C6518a.m23606k(CourseAssociateActivity.this, str).m23623s();
                return;
            }
            if (response.m132373d()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
                C6518a.m23606k(CourseAssociateActivity.this, "操作失败").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$y */
    public class C9468y implements Observer<List<Resource>> {
        public C9468y() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Resource> resources) {
            CourseAssociateActivity.this.f31677g.setVisibility(8);
            if (resources != null) {
                CourseAssociateActivity.this.f31679i.clear();
                Iterator<Resource> it = resources.iterator();
                while (it.hasNext()) {
                    Object objM82675A = ResourceClassBridge.m82675A(it.next());
                    if (objM82675A instanceof Course) {
                        Course course = (Course) objM82675A;
                        if (CourseAssociateActivity.this.f31684n != null && !CourseAssociateActivity.this.f31684n.isEmpty()) {
                            Iterator it2 = CourseAssociateActivity.this.f31684n.iterator();
                            while (it2.hasNext()) {
                                if (C26117w.m106852d(((Course) it2.next()).f23564id, course.f23564id)) {
                                    break;
                                }
                            }
                        }
                        CourseAssociateActivity.this.m36492V5(course);
                    }
                }
                CourseAssociateActivity.this.f31676f.setVisibility(CourseAssociateActivity.this.f31679i.isEmpty() ? 0 : 8);
                CourseAssociateActivity.this.f31675e.setVisibility(CourseAssociateActivity.this.f31679i.isEmpty() ? 8 : 0);
                CourseAssociateActivity.this.f31678h.notifyDataSetChanged();
                CourseAssociateActivity.this.f31672b.m131417o(false, false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseAssociateActivity$z */
    public class C9469z implements Observer<C32518b<Result<List<CourseData>>>> {
        public C9469z() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<List<CourseData>>> response) {
            String message;
            if (response.m132376g()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
                Result<List<CourseData>> result = response.f125855c;
                if (result != null && result.getResult() == 1) {
                    CourseAssociateActivity.this.f31679i.clear();
                    CourseAssociateActivity.this.f31680j.clear();
                    List<CourseData> data = result.getData();
                    if (!C33960f.m137131g(data)) {
                        for (CourseData courseData : data) {
                            Course course = new Course();
                            course.f23564id = courseData.getCourseid();
                            course.name = courseData.getCourseName();
                            course.teacherfactor = courseData.getCreaterName();
                            course.imageurl = courseData.getImageurl();
                            CourseAssociateActivity.this.m36492V5(course);
                            CourseAssociateActivity.this.f31680j.put(course.f23564id, courseData.getClazzid());
                        }
                    }
                    if (CourseAssociateActivity.this.f31679i.isEmpty()) {
                        CourseAssociateActivity.this.f31676f.setVisibility(0);
                    } else {
                        CourseAssociateActivity.this.f31676f.setVisibility(8);
                    }
                    CourseAssociateActivity.this.f31678h.notifyDataSetChanged();
                    CourseAssociateActivity.this.f31672b.m131417o(false, false);
                    return;
                }
                AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                if (("getSycnClass " + result) == null) {
                    message = "error";
                } else {
                    message = result.getMessage();
                }
                abstractC6346oM23008u.mo22909i(CourseAssociateActivity.f31656E, message);
                return;
            }
            if (response.m132373d()) {
                CourseAssociateActivity.this.f31677g.setVisibility(8);
                C6335d.m22919d().m23008u().mo22903b(CourseAssociateActivity.f31656E, "getSycnClass", response.f125856d);
                C6518a.m23606k(CourseAssociateActivity.this.getApplicationContext(), response.f125856d.getMessage()).m23623s();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f7 */
    public void m36451f7() {
        List<TaskItem> listM36474s6 = m36474s6(true);
        this.f31693w.clear();
        this.f31693w.addAll(listM36474s6);
        m36496c7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i7 */
    public void m36458i7() {
        List<TaskItem> listM36474s6 = m36474s6(false);
        this.f31693w.clear();
        this.f31693w.addAll(listM36474s6);
        this.f31669C.m39205l(this.f31693w);
    }

    /* renamed from: m7 */
    private void m36466m7(TaskItem item) {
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
    private List<TaskItem> m36486z6(boolean isFold) {
        return isFold ? this.f31690t.m51054p(this.f31691u, this.f31692v, true) : this.f31690t.m51056r(this.f31691u, this.f31692v, true);
    }

    /* renamed from: B6 */
    private void m36404B6(String classid, String courseid) {
        Intent intent = new Intent(this, (Class<?>) ClassTaskActivity.class);
        new Clazz().f23564id = classid;
        intent.putExtra("from", 3);
        new Course().f23564id = courseid;
        intent.putExtra("hasAssociate", true);
        C12265d.m47318b().m47322e("course", this.f31691u);
        C12265d.m47318b().m47322e("clazz", this.f31692v);
        startActivity(intent);
    }

    /* renamed from: D6 */
    private void m36406D6(Course course) {
        Intent intent = new Intent(this, (Class<?>) StudentCourseActivity.class);
        Clazz clazz = new Clazz();
        clazz.f23564id = this.f31680j.get(course.f23564id);
        ChatCourseInfo chatCourseInfo = this.f31688r;
        if (chatCourseInfo != null) {
            clazz.chatid = chatCourseInfo.getChatid();
            clazz.course = course;
            intent.putExtra("clazz", (Parcelable) clazz);
            startActivity(intent);
            return;
        }
        C6335d.m22919d().m23008u().mo22907e(f31656E, "goStudentCourse e = " + course);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F6 */
    public void m36410F6(C32518b<Result> response) {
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
            if (this.f31686p == 2) {
                finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G6 */
    public void m36412G6(CourseBottomPanel data) {
        if (data != null) {
            C33967m.m137187A(this, "sp_chat_course_task_", "chat_active_data_" + AccountManager.m97946E().m97969F().getPuid(), C0133a.m642g(data));
            List<TaskItem> listM36500t6 = m36500t6(data);
            this.f31693w.clear();
            this.f31693w.addAll(listM36500t6);
            m36496c7();
        }
    }

    /* renamed from: K6 */
    private void m36418K6() throws NoSuchAlgorithmException {
        if (this.f31688r == null) {
            C6335d.m22919d().m23008u().mo22907e(f31656E, "loadAllAssociateCourse e");
            return;
        }
        this.f31677g.setVisibility(0);
        this.f31689s.m47580E(this.f31688r.getChatid(), C33964j.m137169c(this.f31688r.getChatid() + "uhZxJkJmck")).observe(this, new C9444a());
    }

    /* renamed from: L6 */
    private void m36420L6() {
        if (this.f31688r == null) {
            C6335d.m22919d().m23008u().mo22907e(f31656E, "loadAssociateCourseList e");
        } else {
            this.f31677g.setVisibility(0);
            this.f31689s.m47579D(this.f31688r.getChatid()).observe(this, new C9469z());
        }
    }

    /* renamed from: M6 */
    private void m36421M6() {
        if (this.f31688r == null) {
            C6335d.m22919d().m23008u().mo22907e(f31656E, "loadNewTaskItems e");
            return;
        }
        C12310d c12310d = new C12310d(this);
        ChatCourseInfo chatCourseInfo = this.f31688r;
        c12310d.m47531i(chatCourseInfo.courseid, chatCourseInfo.classid, "1").observe(this, new C9450g());
    }

    /* renamed from: R6 */
    private void m36426R6(JCameraResult result) {
        if (result != null) {
            int optMode = result.getOptMode();
            if (optMode == 1) {
                List<Uri> imageUris = result.getImageUris();
                if (imageUris == null || imageUris.isEmpty()) {
                    return;
                }
                m36461j7(imageUris);
                return;
            }
            if (optMode == 2) {
                Uri videoUri = result.getVideoUri();
                m36439Z5(videoUri);
                if (this.f31688r == null) {
                    C6335d.m22919d().m23008u().mo22907e(f31656E, "onReceiveJCameraResult e");
                } else {
                    EventBus.getDefault().post(new C32546e(this.f31688r.getChatid(), videoUri));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S6 */
    public void m36427S6() {
        C12262a.m47289a(this, this.f31691u.f23564id, this.f31692v.f23564id, "", new C9447d());
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m36428T4(CourseAssociateActivity courseAssociateActivity, C37624f c37624f, C37624f c37624f2, int i11) {
        if (i11 != 0) {
            c37624f2.m154641a(courseAssociateActivity.m36501u6("取消关联", courseAssociateActivity.getResources().getColor(C8207R.color.common_delete)));
        } else {
            courseAssociateActivity.getClass();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T5 */
    public void m36429T5(String currentCourseId, String clazzId, Course course, List<Knowledge> chapterList) {
        this.f31690t.m51042c(currentCourseId, clazzId, course, chapterList).observe(this, new C9455l());
    }

    /* renamed from: T6 */
    private void m36430T6(TaskItem item) {
        ArrayList<Clazz> arrayList = this.f31691u.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6932e.m25629k(this, this.f31691u.f23564id, this, new C9456m());
        } else {
            m36432U6();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U6 */
    public void m36432U6() {
        Intent intent = new Intent(this, (Class<?>) CreateNoticeEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mFrom", 1);
        ArrayList<Clazz> arrayList = new ArrayList<>();
        arrayList.add(this.f31692v);
        Course course = this.f31691u;
        if (course != null) {
            course.clazzList = arrayList;
        }
        C12265d.m47318b().m47322e("course", this.f31691u);
        bundle.putString("clazzId", this.f31692v.f23564id);
        intent.putExtra("args", bundle);
        startActivity(intent);
        if (this.f31686p == 2) {
            finish();
        }
    }

    /* renamed from: V6 */
    private void m36433V6(TaskItem item) {
        String str;
        String str2;
        if (item.getInfo() != null) {
            String url = item.getInfo().getUrl();
            if (C33960f.m137127c(url)) {
                return;
            }
            WebViewerParams webViewerParams = new WebViewerParams();
            try {
                if (this.f31691u != null) {
                    if (url.contains("{courseId}") && (str2 = this.f31691u.f23564id) != null) {
                        url = url.replace("{courseId}", str2);
                    }
                    if (url.contains("{classId}") && (str = this.f31692v.f23564id) != null) {
                        url = url.replace("{classId}", str);
                    }
                    if (url.contains("{puid}") && AccountManager.m97946E().m97969F().getPuid() != null) {
                        url = url.replace("{puid}", AccountManager.m97946E().m97969F().getPuid());
                    }
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22954v("openWeb eoor = " + e11);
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
            if (this.f31686p == 2) {
                finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W6 */
    public Result m36436W6(String ss2) {
        Result result = new Result();
        result.setRawData(ss2);
        DataParser.parseObject(this, result, ClassTask.class);
        return result;
    }

    /* renamed from: Z5 */
    private void m36439Z5(Uri videoUri) {
        if (videoUri == null) {
            return;
        }
        UriFile.factory().mo22841d().mo22828a(this, videoUri).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.f2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseAssociateActivity.m36431U4(this.f33045a, (UriFile) obj);
            }
        });
    }

    /* renamed from: a6 */
    private void m36442a6(TaskItem item) {
        CourseChapterSelectorActivity.m49261i5(this, C6932e.m25626h(this.f31691u));
        C13188j0.m50812b().m50816e(new C9453j());
    }

    /* renamed from: b6 */
    private void m36444b6() {
        Intent intent = new Intent(this, (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f31691u);
        bundle.putParcelable("curClazz", this.f31692v);
        intent.putExtras(bundle);
        startActivity(intent);
        if (this.f31686p == 2) {
            finish();
        }
    }

    /* renamed from: d6 */
    private void m36447d6(TaskItem item) {
        C18599q.m73209M(this, null, 32803, 32804, this.f31694x.m66994h(), C10883e.f36826J);
    }

    /* renamed from: e6 */
    private void m36449e6(TaskItem item) {
        Intent intentM84925xa = ResourceSelectorFragment.m84925xa(this, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false);
        if (intentM84925xa != null) {
            startActivityForResult(intentM84925xa, 32801);
        }
        C21592x.m85366d().m85374i(this.f31670D);
    }

    /* renamed from: g7 */
    private void m36454g7() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.send_discuss)).m24869N(getResources().getString(C8207R.string.send), new DialogInterfaceOnClickListenerC9458o()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: i6 */
    private void m36457i6(TaskItem item) {
        Course course = this.f31691u;
        C6930c.m25608c(this, "0", course.f23564id, course.name, true, "资料", 0, 36865, false, FolderChildListActivity.f22484B, course.isMirror, new C9457n());
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.cToolBar);
        this.f31671a = cToolbar;
        cToolbar.setOnActionClickListener(new C9454k());
        this.f31672b = (SwipeRecyclerView) findViewById(C8207R.id.rv_associate);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f31673c = loadMoreFooter;
        loadMoreFooter.m31681c();
        this.f31672b.m131409b(this.f31673c);
        this.f31672b.setLoadMoreView(this.f31673c);
        this.f31672b.addOnScrollListener(new C9462s());
        CourseAssociateAdapter courseAssociateAdapter = new CourseAssociateAdapter(this, this.f31679i);
        this.f31678h = courseAssociateAdapter;
        courseAssociateAdapter.m36530v(this);
        this.f31672b.setLayoutManager(new LinearLayoutManager(this));
        this.f31672b.setSwipeMenuCreator(this.f31695y);
        this.f31672b.setOnItemMenuClickListener(this.f31667A);
        this.f31672b.setAdapter(this.f31678h);
        this.f31674d = findViewById(C8207R.id.view_divider);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rl_confirm);
        this.f31675e = relativeLayout;
        relativeLayout.setOnClickListener(this);
        this.f31676f = (TextView) findViewById(C8207R.id.tv_associate);
        SpannableString spannableString = new SpannableString("点击右上角+，添加关联课程");
        spannableString.setSpan(new C9463t(), spannableString.length() - 4, spannableString.length(), 33);
        this.f31676f.setMovementMethod(LinkMovementMethod.getInstance());
        this.f31676f.setText(spannableString);
        this.f31677g = findViewById(C8207R.id.viewLoading);
    }

    /* renamed from: j7 */
    private void m36461j7(List<Uri> uriList) {
        ArrayList arrayList = new ArrayList(uriList);
        UploadParams uploadParams = new UploadParams();
        uploadParams.setDestination("/Upload-Files");
        uploadParams.setMode(2);
        startActivityForResult(C10363n.m39540a(this, arrayList, uploadParams), 32806);
    }

    /* renamed from: k6 */
    private void m36462k6(TaskItem item) {
        startActivityForResult(new Intent(this, (Class<?>) NoteLinkerActivity.class), 32808);
    }

    /* renamed from: k7 */
    private void m36463k7(List<Uri> uriList) {
        ArrayList arrayList = new ArrayList(uriList);
        UploadParams uploadParams = new UploadParams();
        uploadParams.setDestination("/Upload-Files");
        uploadParams.setMode(2);
        startActivityForResult(C10363n.m39540a(this, arrayList, uploadParams), 32806);
    }

    /* renamed from: n6 */
    private void m36468n6(Intent data) {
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
        m36435W5(arrayList);
    }

    /* renamed from: q6 */
    private String m36471q6(List<ClassTask> chooseList) {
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

    /* renamed from: r6 */
    private Attachment m36472r6() {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(53);
        AttCourseDiscuss attCourseDiscuss = new AttCourseDiscuss();
        attCourseDiscuss.setBbsId(this.f31691u.bbsid);
        attCourseDiscuss.setClassId(this.f31692v.f23564id);
        attCourseDiscuss.setCourseId(this.f31691u.f23564id);
        attCourseDiscuss.setTitle(getResources().getString(C8207R.string.course_task_discuss));
        attCourseDiscuss.setCreatorId(this.f31691u.createrid);
        attCourseDiscuss.setCreatorName(this.f31691u.creator);
        attCourseDiscuss.setCreateTime(System.currentTimeMillis());
        attachment.setAtt_course_discuss(attCourseDiscuss);
        return attachment;
    }

    /* renamed from: s6 */
    private List<TaskItem> m36474s6(boolean isFold) {
        String strM137208o = C33967m.m137208o(this, "sp_chat_course_task_", "chat_active_data_" + AccountManager.m97946E().m97969F().getPuid(), "");
        if (C26117w.m106867s(strM137208o)) {
            return m36486z6(isFold);
        }
        CourseBottomPanel courseBottomPanel = (CourseBottomPanel) C0133a.m637b(strM137208o, CourseBottomPanel.class);
        return courseBottomPanel != null ? isFold ? m36500t6(courseBottomPanel) : m36478v6(courseBottomPanel) : m36486z6(isFold);
    }

    /* renamed from: v6 */
    private List<TaskItem> m36478v6(CourseBottomPanel courseBottomPanel) {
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
                            taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                        } else if (!C26117w.m106852d(bottomTool.getName(), ToolType.cx_note.name())) {
                            taskItem2 = (!C26117w.m106852d(bottomTool.getName(), ToolType.cx_web.name()) || bottomTool.getInfo() == null || bottomTool.getInfo().getOptionType() == 1) ? new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo()) : new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                        } else if (C39327a.f143003I) {
                            taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                        }
                        arrayList.add(taskItem2);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: x6 */
    private HashMap<String, String> m36482x6() {
        return new HashMap<>();
    }

    /* renamed from: y6 */
    private List<String> m36484y6() {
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

    /* renamed from: A6 */
    public final void m36487A6() {
        Intent intent = new Intent(this, (Class<?>) CourseAssociateActivity.class);
        intent.putExtra("courseInfo", this.f31688r);
        intent.putParcelableArrayListExtra("filterList", (ArrayList) this.f31679i);
        startActivityForResult(intent, 65281);
    }

    /* renamed from: C6 */
    public void m36488C6() {
        Intent intent = new Intent(this, (Class<?>) CreateCourseActivity.class);
        intent.putExtra("mode", 30721);
        intent.putExtra(CreateCourseActivity.f78417G, 1);
        startActivity(intent);
        if (C2947a.m4224h(CreateCourseActivity.f78425O, Resource.class) != null) {
            C2947a.m4224h(CreateCourseActivity.f78425O, Resource.class).observe(this, this.f31668B);
        }
    }

    /* renamed from: N6 */
    public final void m36489N6() {
        this.f31677g.setVisibility(8);
        C21097f.m83252H().m83268G(this).observe(this, new C9468y());
    }

    /* renamed from: P6 */
    public final void m36490P6() {
        if (this.f31673c.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f31672b.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (this.f31672b.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
            this.f31673c.m31681c();
        } else {
            this.f31673c.m31683e();
        }
    }

    /* renamed from: V5 */
    public final void m36492V5(Course course) {
        List<Course> list = this.f31679i;
        if (list != null) {
            m36491U5(list.size(), course);
        }
    }

    /* renamed from: X5 */
    public final void m36493X5(String clazzName) {
        if (!this.f31681k.isEmpty()) {
            m36495Y5(clazzName, this.f31681k.remove(0));
            return;
        }
        C6518a.m23606k(this, this.f31683m.size() == this.f31682l ? "关联成功" : "关联失败").m23623s();
        if (this.f31687q) {
            Intent intent = new Intent(this, (Class<?>) CourseAssociateActivity.class);
            intent.putExtra("courseInfo", this.f31688r);
            intent.putExtra("fromType", 1);
            intent.putParcelableArrayListExtra("successList", (ArrayList) this.f31683m);
            startActivity(intent);
        } else {
            Intent intent2 = new Intent();
            intent2.putParcelableArrayListExtra("successList", (ArrayList) this.f31683m);
            setResult(-1, intent2);
        }
        finish();
    }

    /* renamed from: X6 */
    public final void m36494X6() {
        if (C2947a.m4224h(CreateCourseActivity.f78425O, Resource.class) != null) {
            C2947a.m4224h(CreateCourseActivity.f78425O, Resource.class).removeObserver(this.f31668B);
        }
    }

    /* renamed from: Y5 */
    public final void m36495Y5(String clazzName, Course course) {
        this.f31689s.m47592l(this.f31688r.getChatid(), course.f23564id).observe(this, new C9461r(course, clazzName));
    }

    /* renamed from: c7 */
    public void m36496c7() {
        this.f31669C = new C10254v();
        if (this.f31693w.isEmpty()) {
            m36421M6();
        } else {
            this.f31669C.m39204k(this, this.f31693w, this.f31671a);
            this.f31669C.m39202i(new C9446c());
        }
    }

    /* renamed from: e7 */
    public final void m36497e7(Course course) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("取消关联后该课程班级将无法查看之前的聊天记录，确认取消关联该课程？").m24869N("取消关联", new DialogInterfaceOnClickListenerC9466w(course)).m24864I("暂不取消", new DialogInterfaceOnClickListenerC9465v());
        customerDialog.show();
    }

    /* renamed from: p6 */
    public final void m36499p6(Course course) throws NoSuchAlgorithmException {
        if (this.f31688r == null) {
            C6335d.m22919d().m23008u().mo22907e(f31656E, "deleteSyncCourse e");
            return;
        }
        this.f31689s.m47599s(this.f31688r.getChatid(), course.f23564id, C33964j.m137169c(this.f31688r.getChatid() + course.f23564id + "uhZxJkJmck")).observe(this, new C9467x(course));
    }

    /* renamed from: t6 */
    public final List<TaskItem> m36500t6(CourseBottomPanel courseBottomPanel) {
        TaskItem taskItem;
        TaskItem taskItem2;
        ArrayList arrayList = new ArrayList();
        boolean zEquals = Objects.equals(Locale.ENGLISH.getLanguage(), C37446k.m153820g(this).getLanguage());
        if (courseBottomPanel.getTools() != null && !courseBottomPanel.getTools().isEmpty()) {
            for (ToolsBean toolsBean : courseBottomPanel.getTools()) {
                int iIndexOf = courseBottomPanel.getTools().indexOf(toolsBean);
                if (iIndexOf == 0 && courseBottomPanel.getMenuButton() != null && courseBottomPanel.getMenuButton().getShow() == 1) {
                    ToolInfo toolInfo = new ToolInfo();
                    RightConfig menuButton = courseBottomPanel.getMenuButton();
                    toolInfo.setLogo(zEquals ? menuButton.getEnIcon() : menuButton.getIcon());
                    toolInfo.setOption(courseBottomPanel.getMenuButton().getOption());
                    toolInfo.setShow(courseBottomPanel.getShow());
                    taskItem = new TaskItem(zEquals ? toolsBean.getEnTitle() : toolsBean.getTitle(), TaskItem.ItemType.ITEM_LABEL_1.ordinal(), toolInfo);
                } else if (iIndexOf == 1) {
                    if (arrayList.size() > 8) {
                        arrayList.add(new TaskItem(toolsBean.getTitle(), TaskItem.ItemType.ITEM_LABEL_MORE.ordinal(), (ToolInfo) null));
                    }
                    taskItem = new TaskItem(toolsBean.getTitle(), TaskItem.ItemType.ITEM_LABEL_2.ordinal(), (ToolInfo) null);
                } else {
                    taskItem = new TaskItem(zEquals ? toolsBean.getEnTitle() : toolsBean.getTitle(), TaskItem.ItemType.ITEM_LABEL_2.ordinal(), (ToolInfo) null);
                }
                arrayList.add(taskItem);
                if (toolsBean.getSubTools() != null && !toolsBean.getSubTools().isEmpty()) {
                    for (BottomTool bottomTool : toolsBean.getSubTools()) {
                        if (iIndexOf != 0 || arrayList.size() <= 8) {
                            if (C26117w.m106852d(bottomTool.getName(), ToolType.cx_clazz_notice.name())) {
                                taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                            } else if (!C26117w.m106852d(bottomTool.getName(), ToolType.cx_note.name())) {
                                taskItem2 = (!C26117w.m106852d(bottomTool.getName(), ToolType.cx_web.name()) || bottomTool.getInfo() == null || bottomTool.getInfo().getOptionType() == 1) ? new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo()) : new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                            } else if (C39327a.f143003I) {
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

    /* renamed from: u6 */
    public final C37627i m36501u6(String menu, int backgroundColor) {
        this.f31696z.setTextSize(C6514d.m23595d(this, 16.0f));
        this.f31696z.measureText(menu);
        C6514d.m23592a(this, 24.0f);
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) C6514d.m23592a(this, 88.0f)).m154666o(-1);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.CourseAssociateAdapter.InterfaceC9472c
    /* renamed from: y0 */
    public void mo36503y0(Course course) {
        int i11 = this.f31686p;
        if (i11 == 1) {
            String str = course.f23564id;
            C6934g.m25647g().m25674q(this, "", 2, String.format("https://mooc1-1.chaoxing.com/work/task/library?courseId=%s&classId=%s", str, this.f31680j.get(str)));
            return;
        }
        if (i11 == 2) {
            Course course2 = new Course();
            this.f31691u = course2;
            course2.f23564id = course.f23564id;
            Clazz clazz = new Clazz();
            this.f31692v = clazz;
            clazz.f23564id = this.f31680j.get(course.f23564id);
            m36496c7();
            return;
        }
        if (i11 != 3) {
            Intent intent = new Intent(this, (Class<?>) TeacherCourseActivity.class);
            C12265d.m47318b().m47322e("course", course);
            startActivity(intent);
        } else {
            ChatCourseInfo chatCourseInfo = this.f31688r;
            if (chatCourseInfo == null || !chatCourseInfo.isTeacher()) {
                m36406D6(course);
            } else {
                m36404B6(this.f31680j.get(course.f23564id), course.f23564id);
            }
        }
    }

    /* renamed from: E6 */
    private void m36408E6(TaskItem item) {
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
        cloudSelectRules.setSubscribeSupportExp(m36484y6());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setChooseSuKe(1);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C9451h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H6 */
    public void m36414H6(Result data) {
        if (data.getStatus() == 1) {
            if (this.f31686p == 2) {
                finish();
                return;
            }
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: Q6 */
    private void m36424Q6(AlbumResult result) {
        List<Uri> selectedList = result.getSelectedList();
        if (selectedList.isEmpty()) {
            return;
        }
        m36461j7(selectedList);
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m36431U4(CourseAssociateActivity courseAssociateActivity, UriFile uriFile) {
        courseAssociateActivity.getClass();
        if (uriFile == null) {
            return;
        }
        if (UriFile.isFileUri(uriFile.getUri())) {
            String path = uriFile.getUri().getPath();
            if (C33960f.m137127c(path) || !new File(path).isFile()) {
                C6518a.m23606k(courseAssociateActivity, "无效视频文件").m23623s();
                return;
            }
        }
        if (uriFile.length() > 209715200) {
            C6518a.m23606k(courseAssociateActivity, "视频文件超过200M").m23623s();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(uriFile.getUri());
        courseAssociateActivity.m36463k7(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W5 */
    public void m36435W5(List<Resource> listSelected) {
        if (listSelected.isEmpty()) {
            return;
        }
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C9460q()).m135168c("https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154135d0(this.f31691u.f23564id, this.f31692v.f23564id, m36480w6(listSelected)).observe(this, new C9459p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y6 */
    public void m36438Y6(List<ClassTask> list) {
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C9449f()).m135168c("https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154119X(m36471q6(list), this.f31691u.f23564id, this.f31692v.f23564id, !C26117w.m106867s("") ? 1 : 0, m36482x6()).observe(this, new C9448e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z6 */
    public void m36440Z6() {
        Attachment attachmentM36472r6 = m36472r6();
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachmentM36472r6);
        new C8722h0(this).m33446g(this.f31692v.chatid, true, arrayList);
        if (this.f31686p == 2) {
            finish();
        }
    }

    /* renamed from: c6 */
    private void m36446c6(TaskItem item) {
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
    /* renamed from: g6 */
    public void m36453g6(TaskItem item) {
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_camera.name())) {
            m36466m7(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_image.name())) {
            m36446c6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_cloud.name())) {
            m36408E6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_video.name())) {
            m36460j6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_subscribe.name())) {
            m36449e6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_note.name())) {
            m36447d6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_copy_link.name())) {
            m36462k6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_chapter.name())) {
            m36442a6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_clazz_notice.name())) {
            m36430T6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_course_resource.name())) {
            m36457i6(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_class_discuss.name())) {
            m36444b6();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_discuss.name())) {
            m36454g7();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_web.name())) {
            if (C26117w.m106852d(item.getInfo().getTitle(), getString(C8207R.string.attach_resource))) {
                m36457i6(item);
            } else if (C26117w.m106852d(item.getInfo().getTitle(), getString(C8207R.string.attach_local_pc_file))) {
                m36433V6(item);
            } else {
                m36433V6(item);
            }
        }
    }

    private void initData() throws NoSuchAlgorithmException {
        int i11 = 0;
        this.f31685o = getIntent().getIntExtra("fromType", 0);
        this.f31688r = (ChatCourseInfo) getIntent().getParcelableExtra("courseInfo");
        if (this.f31685o == 0) {
            this.f31672b.setSwipeItemMenuEnabled(false);
            this.f31684n = getIntent().getParcelableArrayListExtra("filterList");
            this.f31687q = getIntent().getBooleanExtra("showList", false);
            this.f31671a.setTitle("添加关联课程");
            this.f31678h.m36531w(true);
            this.f31674d.setVisibility(0);
            this.f31676f.setText("暂无数据");
            this.f31671a.getRightAction2().setActionIcon(C8207R.drawable.toolbar_add);
            m36489N6();
            return;
        }
        this.f31671a.setTitle("关联课程");
        this.f31678h.m36531w(false);
        this.f31674d.setVisibility(8);
        this.f31675e.setVisibility(8);
        this.f31671a.getRightAction2().setActionIcon(C8207R.drawable.toolbar_add);
        int intExtra = getIntent().getIntExtra("selectType", 0);
        this.f31686p = intExtra;
        if (intExtra != 0) {
            this.f31671a.getRightAction2().setVisibility(8);
            this.f31672b.setSwipeItemMenuEnabled(false);
            this.f31676f.setText("暂无关联课程");
        } else {
            this.f31678h.m36528t(true);
        }
        if (this.f31686p == 3) {
            this.f31676f.setText("教师暂未关联任何课程");
        }
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("successList");
        if (parcelableArrayListExtra != null) {
            this.f31677g.setVisibility(8);
            this.f31679i.addAll(parcelableArrayListExtra);
            TextView textView = this.f31676f;
            if (!this.f31679i.isEmpty()) {
                i11 = 8;
            }
            textView.setVisibility(i11);
            this.f31678h.notifyDataSetChanged();
            EventBus.getDefault().post(new C32560l(new ArrayList(this.f31679i)));
            return;
        }
        ChatCourseInfo chatCourseInfo = this.f31688r;
        if (chatCourseInfo != null && chatCourseInfo.isTeacher()) {
            m36420L6();
        } else {
            m36418K6();
        }
    }

    /* renamed from: j6 */
    private void m36460j6(TaskItem item) {
        C22784o.m91417q(this);
    }

    /* renamed from: m6 */
    private void m36465m6(List<CloudDiskFile1> selectedCloudList) {
        m36435W5(C12276j.m47391a(selectedCloudList));
    }

    /* renamed from: o6 */
    private void m36469o6(ArrayList<Attachment> listNote) {
        m36435W5(C12276j.m47394d(listNote));
    }

    /* renamed from: w6 */
    private String m36480w6(List<Resource> listSelected) {
        return C12276j.m47395e(listSelected);
    }

    /* renamed from: U5 */
    public final void m36491U5(int index, Course course) {
        List<Course> list;
        C6335d.m22919d().m23008u().mo22935D("addCourse2List..");
        if (course != null && (list = this.f31679i) != null && !list.contains(course)) {
            Iterator<Course> it = this.f31679i.iterator();
            while (it.hasNext()) {
                if (C26117w.m106852d(it.next().getId(), course.getId())) {
                    return;
                }
            }
            List<Course> list2 = this.f31679i;
            if (index > list2.size()) {
                index = this.f31679i.size();
            }
            list2.add(index, course);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h7 */
    public final void m36498h7(Resource resource) {
        int i11;
        Object objM82675A = ResourceClassBridge.m82675A(resource);
        if (objM82675A instanceof Course) {
            int i12 = 0;
            m36491U5(0, (Course) objM82675A);
            TextView textView = this.f31676f;
            if (this.f31679i.isEmpty()) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView.setVisibility(i11);
            RelativeLayout relativeLayout = this.f31675e;
            if (this.f31679i.isEmpty()) {
                i12 = 8;
            }
            relativeLayout.setVisibility(i12);
            this.f31678h.notifyDataSetChanged();
        }
        C21097f.m83252H().m83269I(this);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        Attachment attachment;
        int i11;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65281) {
            if (resultCode == -1 && data != null) {
                C21097f.m83252H().m83271K(this, this);
                ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("successList");
                if (parcelableArrayListExtra != null) {
                    List<Course> list = this.f31679i;
                    list.addAll(list.size(), parcelableArrayListExtra);
                    TextView textView = this.f31676f;
                    if (this.f31679i.isEmpty()) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                    textView.setVisibility(i11);
                    this.f31678h.notifyDataSetChanged();
                    EventBus.getDefault().post(new C32560l(new ArrayList(this.f31679i)));
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 32805) {
            new ArrayList();
            if (resultCode == -1 && data != null) {
                m36426R6((JCameraResult) data.getParcelableExtra("data"));
                return;
            }
            return;
        }
        if (requestCode == 32806) {
            if (resultCode == -1 && data != null) {
                m36465m6(data.getParcelableArrayListExtra("data"));
                return;
            }
            return;
        }
        if (requestCode == 32807) {
            if (resultCode == -1 && data != null) {
                m36424Q6(AlbumSelector.m27595e(data));
                return;
            }
            return;
        }
        if (requestCode == 32808) {
            if (resultCode == -1 && data != null) {
                m36468n6(data);
                return;
            }
            return;
        }
        if (requestCode == 65332) {
            if (resultCode == -1 && data != null) {
                m36439Z5(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
                return;
            }
            return;
        }
        if (requestCode == 32803) {
            if (resultCode == -1 && data != null && (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                ArrayList<Attachment> arrayList = new ArrayList<>();
                arrayList.add(attachment);
                m36469o6(arrayList);
                return;
            }
            return;
        }
        if (requestCode == 32804 && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra("_note_data_holder_id");
            ArrayList arrayList2 = new ArrayList();
            if (!C26117w.m106867s(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                arrayList2.addAll(selectNoteData);
            }
            if (!arrayList2.isEmpty()) {
                ArrayList<Attachment> arrayList3 = new ArrayList<>();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Parcelable parcelable = (Parcelable) it.next();
                    if (parcelable instanceof NoteInfo) {
                        arrayList3.add(C13449m.m51839b(this, (NoteInfo) parcelable));
                    } else if (parcelable instanceof Note) {
                        arrayList3.add(C13449m.m51837a(this, (Note) parcelable, AccountManager.m97946E().m97969F()));
                    }
                }
                m36469o6(arrayList3);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        String coursename;
        NBSActionInstrumentation.onClickEventEnter(v11);
        List<Course> listM36525q = this.f31678h.m36525q();
        this.f31681k = listM36525q;
        this.f31682l = listM36525q.size();
        this.f31683m.clear();
        List<Course> list = this.f31681k;
        if (list != null && !list.isEmpty()) {
            ChatCourseInfo chatCourseInfo = this.f31688r;
            if (chatCourseInfo == null) {
                C6335d.m22919d().m23008u().mo22907e(f31656E, "onClick..e");
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            EMGroup eMGroupM33298n0 = C8717g0.m33298n0(chatCourseInfo.getChatid());
            if (eMGroupM33298n0 != null) {
                coursename = eMGroupM33298n0.getGroupName();
            } else {
                coursename = "";
            }
            if (C26117w.m106867s(coursename)) {
                coursename = this.f31688r.getCoursename();
            }
            this.f31677g.setVisibility(0);
            m36493X5(coursename);
        } else {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Subscribe
    public void onCourseCreateSuccess(C32562m event) {
        Resource resourceM132464a = event.m132464a();
        if (this.f31685o == 0 && resourceM132464a != null) {
            m36498h7(resourceM132464a);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws NoSuchAlgorithmException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_associate);
        this.f31690t = (ClassTaskViewModel) new ViewModelProvider(this).get(ClassTaskViewModel.class);
        this.f31694x = new C17300b(this);
        this.f31689s = C12315i.m47565A();
        initView();
        initData();
        EventBus.getDefault().register(this);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m36494X6();
        EventBus.getDefault().unregister(this);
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

    @Override // com.chaoxing.mobile.chat.p217ui.CourseAssociateAdapter.InterfaceC9472c
    /* renamed from: v0 */
    public void mo36502v0(Course course) {
        m36497e7(course);
    }
}
