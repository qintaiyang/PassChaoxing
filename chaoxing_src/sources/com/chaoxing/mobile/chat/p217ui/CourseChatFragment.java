package com.chaoxing.mobile.chat.p217ui;

import ae.C0133a;
import af.C0134a;
import af.C0139f;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import ax.C2815a;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6930c;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.course.FolderChildListActivity;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.fanya.common.model.OpenClassInfo;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttCourseDiscuss;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.C8623i;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8704d2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8722h0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.chat.util.C10011e;
import com.chaoxing.mobile.chat.util.C10013f;
import com.chaoxing.mobile.chat.viewmodel.ChattingViewModel;
import com.chaoxing.mobile.chat.widget.C10206d0;
import com.chaoxing.mobile.chat.widget.C10254v;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.bean.MeetRole;
import com.chaoxing.mobile.course.bean.CourseData;
import com.chaoxing.mobile.course.bean.CourseInfo;
import com.chaoxing.mobile.course.persistence.C11559b;
import com.chaoxing.mobile.course.persistence.C11575f;
import com.chaoxing.mobile.fanya.C12262a;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.C12274h;
import com.chaoxing.mobile.fanya.C12276j;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.TaskItem;
import com.chaoxing.mobile.fanya.p229ui.C13188j0;
import com.chaoxing.mobile.fanya.p229ui.ClassTopicDiscussionActivity;
import com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectorActivity;
import com.chaoxing.mobile.fanya.persistence.C12310d;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.fanya.viewmodel.ClassTaskViewModel;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.note.C17300b;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.NoteLinkerActivity;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.BottomTool;
import com.chaoxing.mobile.webapp.RightConfig;
import com.chaoxing.mobile.webapp.ToolInfo;
import com.chaoxing.mobile.webapp.ToolType;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.bean.CourseBottomPanel;
import com.chaoxing.mobile.webapp.bean.ToolsBean;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.AutoSizeTextView;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.mine.C24702w;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.view.ScreenCastController;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.tencent.open.SocialConstants;
import com.xiaomi.mipush.sdk.Constants;
import cu.C32300a;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import ie.C33964j;
import ie.C33967m;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.InterfaceC0113c;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p1084xf.C41385d;
import p1156zg.C41939h;
import p514df.C32544d;
import p514df.C32546e;
import p514df.C32548f;
import p514df.C32555i0;
import p514df.C32560l;
import p514df.C32565n0;
import p514df.C32570q;
import p514df.C32586y;
import p544ef.C32810a;
import p584ft.C33154n;
import p740le.C37442g;
import p740le.C37446k;
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p878q9.C39258a;
import p878q9.C39261d;
import p899qv.C39327a;
import p963tb.C40267b;
import p968ts.C40349c;
import p983ub.C40492a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseChatFragment extends ChattingFragment {

    /* renamed from: K2 */
    public static final String f31849K2 = "CourseChatActivity";

    /* renamed from: L2 */
    public static ChatCourseInfo f31850L2 = null;

    /* renamed from: M2 */
    public static final String f31851M2 = "course_user_id";

    /* renamed from: N2 */
    public static final String f31852N2 = "sp_course_slient_status_";

    /* renamed from: O2 */
    public static boolean f31853O2 = false;

    /* renamed from: P2 */
    public static boolean f31854P2 = false;

    /* renamed from: R2 */
    public static boolean f31856R2 = false;

    /* renamed from: S2 */
    public static final String f31857S2 = "chat_active_data";

    /* renamed from: T2 */
    public static final String f31858T2 = "sp_chat_course_task_";

    /* renamed from: U2 */
    public static final String f31859U2 = "active_data";

    /* renamed from: V2 */
    public static final String f31860V2 = "sp_course_task_";

    /* renamed from: W2 */
    public static final int f31861W2 = 32805;

    /* renamed from: X2 */
    public static final int f31862X2 = 32806;

    /* renamed from: Y2 */
    public static final int f31863Y2 = 32807;

    /* renamed from: Z2 */
    public static final int f31864Z2 = 32801;

    /* renamed from: a3 */
    public static final int f31865a3 = 32803;

    /* renamed from: b3 */
    public static final int f31866b3 = 32804;

    /* renamed from: c3 */
    public static final int f31867c3 = 32808;

    /* renamed from: d3 */
    public static final int f31868d3 = 32809;

    /* renamed from: A2 */
    public boolean f31870A2;

    /* renamed from: B2 */
    public ClassTaskViewModel f31871B2;

    /* renamed from: C2 */
    public Course f31872C2;

    /* renamed from: D2 */
    public Clazz f31873D2;

    /* renamed from: F2 */
    public C17300b f31875F2;

    /* renamed from: G2 */
    public C10254v f31876G2;

    /* renamed from: p2 */
    public C8704d2 f31880p2;

    /* renamed from: q2 */
    public ContactPersonInfo f31881q2;

    /* renamed from: r2 */
    public boolean f31882r2;

    /* renamed from: s2 */
    public String f31883s2;

    /* renamed from: t2 */
    public boolean f31884t2;

    /* renamed from: u2 */
    public long f31885u2;

    /* renamed from: w2 */
    public Clazz f31887w2;

    /* renamed from: x2 */
    public C12315i f31888x2;

    /* renamed from: y2 */
    public C8698c2 f31889y2;

    /* renamed from: Q2 */
    public static Map<String, String> f31855Q2 = new HashMap();

    /* renamed from: e3 */
    public static int f31869e3 = 0;

    /* renamed from: v2 */
    public int f31886v2 = 0;

    /* renamed from: z2 */
    public List<Course> f31890z2 = new ArrayList();

    /* renamed from: E2 */
    public List<TaskItem> f31874E2 = new ArrayList();

    /* renamed from: H2 */
    public C21592x.a f31877H2 = new C9539i();

    /* renamed from: I2 */
    public long f31878I2 = 0;

    /* renamed from: J2 */
    public C8162a.d f31879J2 = new C9564z();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$a */
    public class C9523a implements Observer<C32518b<DataModel<CourseInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Clazz f31891a;

        public C9523a(final Clazz val$clazz) {
            this.f31891a = val$clazz;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseInfo>> apiResponse) throws NoSuchAlgorithmException {
            Clazz clazz;
            if (apiResponse.m132376g()) {
                DataModel<CourseInfo> dataModel = apiResponse.f125855c;
                if (dataModel != null) {
                    CourseChatFragment.this.m36795Vg(dataModel.getData());
                    return;
                }
                Clazz clazz2 = this.f31891a;
                if (clazz2 != null) {
                    CourseChatFragment.this.m36801Xg(clazz2);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d() && (clazz = this.f31891a) != null) {
                CourseChatFragment.this.m36801Xg(clazz);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$a0 */
    public class C9524a0 implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ int[] f31893a;

        /* renamed from: b */
        public final /* synthetic */ String f31894b;

        public C9524a0(final int[] val$errorCode, final String val$groupId) {
            this.f31893a = val$errorCode;
            this.f31894b = val$groupId;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            if (C26119y.m106919e0(CourseChatFragment.this.getContext())) {
                return;
            }
            CourseChatFragment.this.mo35648af(emGroup);
            if (emGroup != null) {
                CourseChatFragment.this.m35618Je();
                return;
            }
            int i11 = this.f31893a[0];
            if (i11 == 606 || i11 == 602 || i11 == 600) {
                if (i11 == 602) {
                    CourseChatFragment.this.m36811bh();
                    return;
                }
                C6518a.m23606k(CourseChatFragment.this.getContext(), "群聊已解散").m23623s();
                C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "deleteConversation loadGroupDetail");
                EMClient.getInstance().chatManager().deleteConversation(this.f31894b, true);
                new C15932u().m61548p(CourseChatFragment.this.getContext(), CourseChatFragment.this.f30640v);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$b */
    public class C9525b implements InterfaceC24110v {
        public C9525b() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ChatCourseInfo chatCourseInfo;
            if (!CourseChatFragment.f31853O2 || (chatCourseInfo = CourseChatFragment.f31850L2) == null) {
                ChatCourseInfo chatCourseInfo2 = CourseChatFragment.f31850L2;
                if (chatCourseInfo2 == null || !chatCourseInfo2.isTeacher()) {
                    C12274h.m47381a(CourseChatFragment.this.getContext(), C41243d.m166798a().m107913D(CourseChatFragment.f31850L2));
                    return;
                } else {
                    C12274h.m47382b(CourseChatFragment.this.getContext(), C41243d.m166798a().m107913D(CourseChatFragment.f31850L2));
                    return;
                }
            }
            if (chatCourseInfo.isTeacher()) {
                Intent intent = new Intent(CourseChatFragment.this.getContext(), (Class<?>) CourseAssociateActivity.class);
                intent.putExtra("fromType", 1);
                intent.putExtra("courseInfo", CourseChatFragment.f31850L2);
                CourseChatFragment.this.startActivityForResult(intent, 32809);
                return;
            }
            if (CourseChatFragment.this.f31890z2 != null && !CourseChatFragment.this.f31890z2.isEmpty()) {
                Intent intent2 = new Intent(CourseChatFragment.this.getContext(), (Class<?>) CourseAssociateActivity.class);
                intent2.putExtra("fromType", 1);
                intent2.putExtra("selectType", 3);
                intent2.putExtra("courseInfo", CourseChatFragment.f31850L2);
                CourseChatFragment.this.startActivity(intent2);
                return;
            }
            Intent intent3 = new Intent(CourseChatFragment.this.getContext(), (Class<?>) StudentCourseActivity.class);
            Clazz clazz = new Clazz();
            clazz.f23564id = CourseChatFragment.f31850L2.getClassid();
            clazz.chatid = CourseChatFragment.f31850L2.getChatid();
            Course course = new Course();
            ChatCourseInfo chatCourseInfo3 = CourseChatFragment.f31850L2;
            course.f23564id = chatCourseInfo3.courseid;
            course.name = chatCourseInfo3.getCoursename();
            course.imageurl = CourseChatFragment.f31850L2.getImageUrl();
            course.isMirror = CourseChatFragment.f31850L2.getIsMirror();
            course.bbsid = CourseChatFragment.f31850L2.getBbsid();
            course.teacherfactor = CourseChatFragment.f31850L2.getTeacherfactor();
            course.role = CourseChatFragment.f31850L2.getRole();
            clazz.course = course;
            intent3.putExtra("clazz", (Parcelable) clazz);
            CourseChatFragment.this.startActivity(intent3);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$b0 */
    public class C9526b0 implements InterfaceC40498c<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String f31897a;

        /* renamed from: b */
        public final /* synthetic */ int[] f31898b;

        public C9526b0(final String val$groupId, final int[] val$errorCode) {
            this.f31897a = val$groupId;
            this.f31898b = val$errorCode;
        }

        /* renamed from: a */
        public EMGroup m36885a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMGroup eMGroupM33300o0 = C8717g0.m33300o0(this.f31897a);
                C8717g0.m33259Y(eMGroupM33300o0);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return eMGroupM33300o0;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                this.f31898b[0] = e11.getErrorCode();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM36885a = m36885a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM36885a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$c */
    public class C9527c implements C10254v.f {
        public C9527c() {
        }

        @Override // com.chaoxing.mobile.chat.widget.C10254v.f
        /* renamed from: a */
        public void mo36506a() {
            CourseChatFragment.this.m36787Sh();
        }

        @Override // com.chaoxing.mobile.chat.widget.C10254v.f
        /* renamed from: b */
        public void mo36507b(TaskItem item) {
            CourseChatFragment.this.m36824hg(item);
        }

        @Override // com.chaoxing.mobile.chat.widget.C10254v.f
        /* renamed from: c */
        public void mo36508c() {
            CourseChatFragment.this.m36854rh();
        }

        @Override // com.chaoxing.mobile.chat.widget.C10254v.f
        public void onDismiss() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$c0 */
    public class C9528c0 implements InterfaceC0113c {

        /* renamed from: a */
        public final /* synthetic */ boolean f31901a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$c0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (CourseChatFragment.f31854P2) {
                    C9528c0 c9528c0 = C9528c0.this;
                    CourseChatFragment.this.m36851qh(c9528c0.f31901a);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9528c0(final boolean val$silent) {
            this.f31901a = val$silent;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().mo22935D("muteGroutChat onFailed msg = " + msg);
            C6518a.m23606k(CourseChatFragment.this.getContext(), msg).m23623s();
        }

        @Override // p010a9.InterfaceC0113c
        public void onSuccess(Object data) {
            C6335d.m22919d().mo22935D("muteGroutChat onSuccess data = " + data);
            if ((data instanceof Boolean) && ((Boolean) data).booleanValue()) {
                CourseChatFragment.this.f30584N.postDelayed(new a(), 100L);
                EventBus.getDefault().post(new C32544d(CourseChatFragment.this.f30638u.m693e(), this.f31901a));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$d */
    public class C9529d implements C12262a.a {
        public C9529d() {
        }

        @Override // com.chaoxing.mobile.fanya.C12262a.a
        /* renamed from: a */
        public void mo36509a(List<ClassTask> chooseList) {
            CourseChatFragment.this.m36743Ch(chooseList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$d0 */
    public class DialogInterfaceOnClickListenerC9530d0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9530d0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseChatFragment.this.m36830jh(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$e */
    public class C9531e implements Observer<C32518b<CourseBaseResponse>> {
        public C9531e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseChatFragment.this.f30575E.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseChatFragment.this.f30575E.setVisibility(8);
                if (apiResponse.f125855c.getResult() == 1) {
                    EventBus.getDefault().post(new C32548f(0));
                    C6518a.m23606k(CourseChatFragment.this.getContext(), apiResponse.f125855c.getMsg()).m23623s();
                    return;
                } else {
                    C6518a.m23606k(CourseChatFragment.this.getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                CourseChatFragment.this.f30575E.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$e0 */
    public class C9532e0 implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ boolean f31906a;

        public C9532e0(final boolean val$slient) {
            this.f31906a = val$slient;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            CourseChatFragment.this.m36751Fg(emGroup, this.f31906a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$f */
    public class C9533f extends AbstractC33340c<CourseBaseResponse> {
        public C9533f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$f0 */
    public class C9534f0 implements InterfaceC40498c<EMGroup> {
        public C9534f0() {
        }

        /* renamed from: a */
        public EMGroup m36889a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMGroup eMGroupM33300o0 = C8717g0.m33300o0(CourseChatFragment.this.f30638u.m693e());
                C8717g0.m33259Y(eMGroupM33300o0);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return eMGroupM33300o0;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM36889a = m36889a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM36889a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$g */
    public class C9535g implements Observer<C32518b<DataModel<CourseBottomPanel>>> {
        public C9535g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseBottomPanel>> response) {
            if (!response.m132375f()) {
                if (response.m132376g()) {
                    CourseChatFragment.this.f30575E.setVisibility(8);
                    if (response.f125855c.getResult() == 1) {
                        CourseChatFragment.this.m36804Yg(response.f125855c.getData());
                        return;
                    } else {
                        CourseChatFragment.this.m36765Kh();
                        return;
                    }
                }
                if (response.m132373d()) {
                    CourseChatFragment.this.f30575E.setVisibility(8);
                    CourseChatFragment.this.m36765Kh();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$g0 */
    public class ViewOnClickListenerC9536g0 implements View.OnClickListener {
        public ViewOnClickListenerC9536g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int i11 = CourseChatFragment.this.m36767Lg().type;
            if (!CourseChatFragment.f31853O2 && !CourseChatFragment.f31854P2) {
                Intent intent = new Intent(CourseChatFragment.this.getContext(), (Class<?>) CourseDetailFragment.class);
                intent.putExtra("courseInfo", CourseChatFragment.f31850L2);
                intent.putExtra("clazz", (Parcelable) CourseChatFragment.this.f31887w2);
                C37442g.m153808f(CourseChatFragment.this, intent, 65316);
            } else {
                Intent intent2 = new Intent(CourseChatFragment.this.getContext(), (Class<?>) ConversationGroupDetailActivity.class);
                intent2.putExtra("imGroupName", CourseChatFragment.this.f30638u.m693e());
                intent2.putExtra("courseInfo", CourseChatFragment.f31850L2);
                intent2.putExtra("groupType", i11);
                intent2.putParcelableArrayListExtra("courseList", (ArrayList) CourseChatFragment.this.f31890z2);
                CourseChatFragment.this.startActivityForResult(intent2, 65316);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$h */
    public class C9537h implements Observer<List<Object>> {
        public C9537h() {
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
            CourseChatFragment.this.m36806Zf(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$h0 */
    public class C9538h0 extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31913a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31914b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$h0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ EMMessage val$cmdMsg;

            public a(final EMMessage val$cmdMsg) {
                this.val$cmdMsg = val$cmdMsg;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMClient.getInstance().chatManager().sendMessage(this.val$cmdMsg);
                if (CourseChatFragment.f31854P2) {
                    C9538h0 c9538h0 = C9538h0.this;
                    CourseChatFragment.this.m36851qh(c9538h0.f31914b);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9538h0(final EMGroup val$emGroup, final boolean val$slient) {
            this.f31913a = val$emGroup;
            this.f31914b = val$slient;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (((Boolean) obj).booleanValue()) {
                C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", this.f31913a.getGroupId() + "sendCmdMessage13=" + this.f31914b);
                EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
                eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
                eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28096d));
                eMMessageCreateSendMessage.setTo(this.f31913a.getGroupId());
                eMMessageCreateSendMessage.setAttribute(NotificationCompat.GROUP_KEY_SILENT, this.f31914b ? 1 : 0);
                CourseChatFragment.this.f30584N.postDelayed(new a(eMMessageCreateSendMessage), 100L);
                EventBus.getDefault().post(new C32544d(this.f31913a.getGroupId(), this.f31914b));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$i */
    public class C9539i implements C21592x.a {
        public C9539i() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> listSelected) {
            CourseChatFragment.this.m36806Zf(listSelected);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$i0 */
    public class DialogInterfaceOnClickListenerC9540i0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9540i0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseChatFragment courseChatFragment = CourseChatFragment.this;
            courseChatFragment.m36751Fg(courseChatFragment.f30638u.m692d(), false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$j */
    public class C9541j implements C13188j0.a {
        public C9541j() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13188j0.a
        /* renamed from: a */
        public void mo26205a(Course course, ArrayList<Knowledge> chapterList) {
            CourseChatFragment courseChatFragment = CourseChatFragment.this;
            courseChatFragment.m36803Yf(courseChatFragment.f31872C2.f23564id, CourseChatFragment.this.f31873D2.f23564id, course, chapterList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$j0 */
    public class C9542j0 implements Observer<C32518b<Result<List<CourseData>>>> {
        public C9542j0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<List<CourseData>>> response) {
            Result<List<CourseData>> result;
            if (response.m132376g() && (result = response.f125855c) != null && result.getResult() == 1) {
                CourseChatFragment.this.f31890z2.clear();
                CourseChatFragment.f31855Q2.clear();
                List<CourseData> data = result.getData();
                if (!C33960f.m137131g(data)) {
                    for (CourseData courseData : data) {
                        if (courseData.getIsMain() != 1) {
                            Course course = new Course();
                            course.f23564id = courseData.getCourseid();
                            course.name = courseData.getCourseName();
                            course.teacherfactor = courseData.getCreaterName();
                            course.imageurl = courseData.getImageurl();
                            CourseChatFragment.this.f31890z2.add(course);
                            CourseChatFragment.f31855Q2.put(course.f23564id, courseData.getClazzid());
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$k */
    public class C9543k implements InterfaceC40499d<ChatCourseInfo> {

        /* renamed from: a */
        public final /* synthetic */ C0139f f31920a;

        public C9543k(final C0139f val$emGroup) {
            this.f31920a = val$emGroup;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ChatCourseInfo info) {
            CourseChatFragment.f31850L2 = info;
            if (info != null) {
                C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", CourseChatFragment.this.f30640v + " =getCourseInfo chatCourseInfo = " + info.getChatid() + " = " + info.getCourseid() + "= " + info.getClassid());
            }
            C0139f c0139f = this.f31920a;
            if (c0139f != null) {
                CourseChatFragment.this.mo35648af(c0139f.m692d());
            }
            CourseChatFragment.this.m36809ah();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$k0 */
    public class C9544k0 implements Observer<C32518b<Result<List<CourseData>>>> {
        public C9544k0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<List<CourseData>>> response) {
            Result<List<CourseData>> result;
            if (response.m132376g() && (result = response.f125855c) != null && result.getResult() == 1) {
                CourseChatFragment.this.f31890z2.clear();
                CourseChatFragment.f31855Q2.clear();
                List<CourseData> data = result.getData();
                if (!C33960f.m137131g(data)) {
                    for (CourseData courseData : data) {
                        if (courseData.getIsMain() != 1) {
                            Course course = new Course();
                            course.f23564id = courseData.getCourseid();
                            course.name = courseData.getCourseName();
                            course.teacherfactor = courseData.getCreaterName();
                            course.imageurl = courseData.getImageurl();
                            CourseChatFragment.this.f31890z2.add(course);
                            CourseChatFragment.f31855Q2.put(course.f23564id, courseData.getClazzid());
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$l */
    public class C9545l implements Observer<C32518b<Result>> {
        public C9545l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                CourseChatFragment.this.f30575E.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                CourseChatFragment.this.f30575E.setVisibility(8);
                CourseChatFragment.this.m36792Ug(response);
            } else if (response.m132373d()) {
                CourseChatFragment.this.f30575E.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$l0 */
    public class C9546l0 implements Observer<C32518b<String>> {
        public C9546l0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            if (apiResponse.m132376g()) {
                CourseChatFragment.this.m36878zh(apiResponse.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$m */
    public class C9547m implements Observer<Course> {
        public C9547m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                course.isMirror = CourseChatFragment.this.f31872C2.isMirror;
                course.fid = CourseChatFragment.this.f31872C2.fid;
                CourseChatFragment.this.f31872C2 = course;
            }
            CourseChatFragment.this.m36860th();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$m0 */
    public class RunnableC9548m0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9548m0() {
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchAlgorithmException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CourseChatFragment.f31850L2.isTeacher()) {
                CourseChatFragment.this.m36815dh();
            } else {
                CourseChatFragment.this.m36813ch();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$n */
    public class C9549n implements C6930c.a {
        public C9549n() {
        }

        @Override // com.chaoxing.fanya.aphone.C6930c.a
        /* renamed from: a */
        public void mo25616a(List<Resource> chooseList) {
            CourseChatFragment.this.m36806Zf(chooseList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$n0 */
    public class C9550n0 implements C10206d0.c {

        /* renamed from: a */
        public final /* synthetic */ C6934g f31927a;

        public C9550n0(final C6934g val$moocManager) {
            this.f31927a = val$moocManager;
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: a */
        public void mo36721a() {
            if (CourseChatFragment.f31850L2.isTeacher()) {
                C12274h.m47382b(CourseChatFragment.this.getContext(), C41243d.m166798a().m107913D(CourseChatFragment.f31850L2));
            } else {
                C12274h.m47381a(CourseChatFragment.this.getContext(), C41243d.m166798a().m107913D(CourseChatFragment.f31850L2));
            }
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: c */
        public void mo36723c() {
            if (CourseChatFragment.f31850L2.isTeacher()) {
                this.f31927a.m25674q(CourseChatFragment.this.getContext(), "已发放", 2, String.format(C40492a.m164682L2(), CourseChatFragment.f31850L2.getCourseid()));
            } else {
                this.f31927a.m25674q(CourseChatFragment.this.getContext(), "作业", 2, String.format(C40492a.m164767f2(), CourseChatFragment.f31850L2.getCourseid(), CourseChatFragment.f31850L2.getClassid()));
            }
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: e */
        public void mo36725e() {
            this.f31927a.m25674q(CourseChatFragment.this.getContext(), CourseChatFragment.this.getString(C8207R.string.topiclist_item_material), 2, C40492a.m164742a2(CourseChatFragment.f31850L2.getCourseid(), CourseChatFragment.f31850L2.getClassid()));
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: f */
        public void mo36726f() {
            Intent intent = new Intent(CourseChatFragment.this.getContext(), (Class<?>) CourseDetailFragment.class);
            intent.putExtra("courseInfo", CourseChatFragment.f31850L2);
            intent.putExtra("clazz", (Parcelable) CourseChatFragment.this.f31887w2);
            CourseChatFragment.this.m35628Qe(intent, 65316);
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: g */
        public void mo36727g() {
            Intent intent = new Intent(CourseChatFragment.this.getContext(), (Class<?>) NoticeListActivity.class);
            intent.putExtra("courseId", CourseChatFragment.f31850L2.getCourseid());
            CourseChatFragment.this.startActivity(intent);
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: h */
        public void mo36728h() {
            if (CourseChatFragment.f31850L2 == null) {
                return;
            }
            Course course = new Course();
            course.f23564id = CourseChatFragment.f31850L2.getCourseid();
            course.teacherfactor = CourseChatFragment.f31850L2.getTeacherfactor();
            course.name = CourseChatFragment.f31850L2.getCoursename();
            course.imageurl = CourseChatFragment.f31850L2.getImageUrl();
            course.classscore = CourseChatFragment.f31850L2.getClassscore();
            Clazz clazz = new Clazz();
            clazz.f23564id = CourseChatFragment.f31850L2.getClassid();
            clazz.bbsid = CourseChatFragment.f31850L2.getBbsid();
            clazz.chatid = CourseChatFragment.f31850L2.getChatid();
            ArrayList arrayList = new ArrayList();
            arrayList.add(clazz);
            CourseChatFragment.this.startActivity(C14125v.m54290e(CourseChatFragment.this.getContext(), null, CourseChatFragment.f31850L2.getBbsid(), null, course, 0, 0, arrayList));
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: i */
        public void mo36729i() {
            if (CourseChatFragment.f31850L2.isTeacher()) {
                this.f31927a.m25674q(CourseChatFragment.this.getContext(), "已发放", 2, String.format(C40492a.m164674J2(), CourseChatFragment.f31850L2.getCourseid()));
            } else {
                this.f31927a.m25674q(CourseChatFragment.this.getContext(), CourseChatFragment.this.getString(C8207R.string.course_exam), 2, String.format(C40492a.m164762e2(), CourseChatFragment.f31850L2.getCourseid(), CourseChatFragment.f31850L2.getClassid()));
            }
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: j */
        public void mo36730j() throws ClassNotFoundException {
            Intent intent = new Intent(CourseChatFragment.this.getContext(), (Class<?>) ImGroupMemberFragment.class);
            intent.putExtra(C10883e.f36843a, C10883e.f36873p);
            intent.putExtra("imGroupId", CourseChatFragment.this.f30640v);
            intent.putExtra("courseInfo", CourseChatFragment.f31850L2);
            CourseChatFragment.this.m35626Pe(intent);
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: b */
        public void mo36722b() {
            this.f31927a.m25674q(CourseChatFragment.this.getContext(), "答疑", 2, String.format(C40492a.m164757d2(), CourseChatFragment.f31850L2.getCourseid()));
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: d */
        public void mo36724d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$o */
    public class DialogInterfaceOnClickListenerC9551o implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9551o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseChatFragment.this.m36749Eh();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$o0 */
    public class C9552o0 implements Observer<Clazz> {
        public C9552o0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Clazz clazz) throws NoSuchAlgorithmException {
            int i11;
            if (clazz == null) {
                C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "loadClazzInfo null");
                CourseChatFragment.this.m36817eh(null);
                return;
            }
            if (CourseChatFragment.f31853O2 && CourseChatFragment.this.f30638u != null) {
                String uid = AccountManager.m97946E().m97969F().getUid();
                boolean z11 = false;
                boolean z12 = C26117w.m106852d(CourseChatFragment.this.f30638u.m698j(), uid) || C8717g0.m33261Z0(CourseChatFragment.this.f30638u.m692d(), uid);
                Course course = clazz.course;
                if (course != null && ((i11 = course.role) == 1 || i11 == 2 || i11 == 3)) {
                    z11 = true;
                }
                if (z12 != z11) {
                    C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "onChanged loadClazzFromServer");
                    CourseChatFragment.this.m36817eh(clazz);
                    return;
                }
            }
            CourseChatFragment.this.m36801Xg(clazz);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$p */
    public class C9553p implements Observer<C32518b<Result>> {
        public C9553p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseChatFragment.this.f30575E.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseChatFragment.this.f30575E.setVisibility(8);
                Result result = apiResponse.f125855c;
                if (result != null) {
                    CourseChatFragment.this.m36807Zg(result);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CourseChatFragment.this.f30575E.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$p0 */
    public class C9554p0 implements DataLoader.OnCompleteListener {
        public C9554p0() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            JSONObject jSONObjectOptJSONObject;
            try {
                JSONObject jSONObject = new JSONObject(result.getRawData());
                int iOptInt = jSONObject.optInt("status");
                if (iOptInt == 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                    result.setData((OpenClassInfo) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), OpenClassInfo.class));
                }
                result.setStatus(iOptInt);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$q */
    public class C9555q extends AbstractC33340c<Result> {
        public C9555q() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return CourseChatFragment.this.m36875yh(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$r */
    public class C9556r implements Observer<C32518b<Result>> {
        public C9556r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (!response.m132375f()) {
                if (response.m132376g()) {
                    Result result = response.f125855c;
                    if (result != null) {
                        int iIntValue = ((Integer) result.getData()).intValue();
                        if (iIntValue == 1 || iIntValue == 3) {
                            CourseChatFragment.f31850L2.setIsTeacher(true);
                            CourseChatFragment.this.m36881Lh(2);
                            CourseChatFragment.this.m36839mh();
                            return;
                        }
                        return;
                    }
                    return;
                }
                response.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$s */
    public class C9557s extends AbstractC33340c<Result> {
        public C9557s() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return CourseChatFragment.this.m36737Ah(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$t */
    public class C9558t extends C2815a<List<Course>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$u */
    public class DialogInterfaceOnClickListenerC9559u implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9559u() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseChatFragment.this.m36879Gg();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$v */
    public class C9560v implements InterfaceC40498c<ChatCourseInfo> {

        /* renamed from: a */
        public final /* synthetic */ C0139f f31937a;

        public C9560v(final C0139f val$emGroup) {
            this.f31937a = val$emGroup;
        }

        /* renamed from: a */
        public ChatCourseInfo m36903a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatCourseInfo chatCourseInfoM32999h = CourseChatFragment.this.f31889y2.m32999h(this.f31937a.m693e());
            if (chatCourseInfoM32999h == null) {
                chatCourseInfoM32999h = C8768q1.m33733O0(CourseChatFragment.this.getContext()).m33913y0(this.f31937a);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return chatCourseInfoM32999h;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ChatCourseInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatCourseInfo chatCourseInfoM36903a = m36903a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return chatCourseInfoM36903a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$w */
    public class C9561w extends C26058b {
        public C9561w() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null) {
                return;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                C8717g0.m33237I0(CourseChatFragment.this.m36748Eg("course_user_id", (Attachment) it.next()));
            }
            CourseChatFragment.this.f30587P0.m32692h1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$x */
    public class C9562x implements InterfaceC39534f<String> {
        public C9562x() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (response.m160417g()) {
                CourseChatFragment.this.m36798Wg(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$y */
    public class C9563y implements ScreenCastController.InterfaceC24791e {

        /* renamed from: a */
        public final /* synthetic */ ClassCastScreenManager f31941a;

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: a */
        public void mo25892a(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(1);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: c */
        public void mo25893c(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(2);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        public C9563y(final ClassCastScreenManager val$manager) {
            this.f31941a = val$manager;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: d */
        public void mo25894d(int clickMode) {
            C40349c.m163836b().m163841g(0);
            ClassCastScreenManager classCastScreenManager = this.f31941a;
            CourseChatFragment courseChatFragment = CourseChatFragment.this;
            classCastScreenManager.m101136t(1, courseChatFragment.f30640v, courseChatFragment.f31878I2, CourseChatFragment.this.f31885u2, 0, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: e */
        public void mo25895e(int clickMode) {
            C40349c.m163836b().m163841g(0);
            ClassCastScreenManager classCastScreenManager = this.f31941a;
            CourseChatFragment courseChatFragment = CourseChatFragment.this;
            classCastScreenManager.m101136t(1, courseChatFragment.f30640v, courseChatFragment.f31878I2, CourseChatFragment.this.f31885u2, 1, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: t */
        public void mo25896t() {
            C40349c.m163836b().m163841g(0);
            ClassCastScreenManager classCastScreenManager = this.f31941a;
            CourseChatFragment courseChatFragment = CourseChatFragment.this;
            classCastScreenManager.m101136t(1, courseChatFragment.f30640v, courseChatFragment.f31878I2, CourseChatFragment.this.f31885u2, -1, 2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatFragment$z */
    public class C9564z implements C8162a.d {
        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean visible, int i11) {
            if (visible) {
                CourseChatFragment.this.f30617j1.setVisibility(8);
            } else {
                CourseChatFragment.this.f30617j1.setVisibility(0);
            }
            return false;
        }

        public C9564z() {
        }
    }

    /* renamed from: Fh */
    private void m36752Fh(boolean showSilent) {
        if (showSilent) {
            this.f30572C.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
            this.f30572C.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f30572C.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.q2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CourseChatFragment.m36828jf(this.f33278a, view);
                }
            });
        } else {
            this.f30572C.setText("");
            this.f30572C.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.toolbar_menu, 0);
            this.f30572C.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.r2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CourseChatFragment.m36837mf(this.f33284a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kh */
    public void m36765Kh() {
        List<TaskItem> listM36764Kg = m36764Kg(true);
        this.f31874E2.clear();
        this.f31874E2.addAll(listM36764Kg);
        m36880Hh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sh */
    public void m36787Sh() {
        List<TaskItem> listM36764Kg = m36764Kg(false);
        this.f31874E2.clear();
        this.f31874E2.addAll(listM36764Kg);
        this.f31876G2.m39205l(this.f31874E2);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment
    /* renamed from: Rc */
    public void mo35629Rc(final String groupId) {
        int[] iArr = {0};
        C40496a.m164887c().m31224b(new C9526b0(groupId, iArr), this.f30599Y).mo31205b(new C9524a0(iArr, groupId));
    }

    /* renamed from: Ag */
    private void m36736Ag() {
        String string = getString(C8207R.string.btn_text_write);
        ChatCourseInfo chatCourseInfo = f31850L2;
        C22674c.m90873d(this, string, String.format("https://appcd.chaoxing.com/writing/writingTask/newTask?classId=%s&classChatId=%s", chatCourseInfo.classid, chatCourseInfo.getChatid()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ah */
    public Result m36737Ah(String string) {
        Result result = new Result();
        int iOptInt = 0;
        result.setStatus(0);
        if (C26117w.m106867s(string)) {
            return result;
        }
        result.setRawData(string);
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(string).optJSONArray("data");
            if (jSONArrayOptJSONArray.length() > 0) {
                iOptInt = jSONArrayOptJSONArray.optJSONObject(0).optInt("isteacher");
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        result.setData(Integer.valueOf(iOptInt));
        result.setStatus(1);
        return result;
    }

    /* renamed from: Bh */
    private void m36740Bh() {
        if (f31850L2 == null) {
            C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "cour publishActivity e");
            return;
        }
        if (!f31853O2) {
            Course course = new Course();
            this.f31872C2 = course;
            course.f23564id = f31850L2.courseid;
            Clazz clazz = new Clazz();
            this.f31873D2 = clazz;
            clazz.f23564id = f31850L2.classid;
            m36880Hh();
            return;
        }
        List<Course> list = this.f31890z2;
        if (list == null || list.isEmpty()) {
            Course course2 = new Course();
            this.f31872C2 = course2;
            course2.f23564id = f31850L2.courseid;
            Clazz clazz2 = new Clazz();
            this.f31873D2 = clazz2;
            clazz2.f23564id = f31850L2.classid;
            m36880Hh();
            return;
        }
        if (this.f31890z2.size() != 1) {
            Intent intent = new Intent(getContext(), (Class<?>) CourseAssociateActivity.class);
            intent.putExtra("fromType", 1);
            intent.putExtra("selectType", 2);
            intent.putExtra("courseInfo", f31850L2);
            startActivity(intent);
            return;
        }
        Course course3 = new Course();
        this.f31872C2 = course3;
        course3.f23564id = this.f31890z2.get(0).f23564id;
        Clazz clazz3 = new Clazz();
        this.f31873D2 = clazz3;
        clazz3.f23564id = f31855Q2.get(this.f31890z2.get(0).f23564id);
        m36880Hh();
    }

    /* renamed from: Cg */
    private void m36742Cg(Intent data) {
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
        m36806Zf(arrayList);
    }

    /* renamed from: Dh */
    private void m36746Dh() {
        EMConversation eMConversation = this.f30644x;
        if (eMConversation == null) {
            return;
        }
        String extField = eMConversation.getExtField();
        int i11 = this.f30597X;
        boolean z11 = i11 == C10883e.f36879s || i11 == C10883e.f36883u;
        if (C26117w.m106867s(extField) || !z11) {
            ConversationInfo conversationInfo = new ConversationInfo();
            conversationInfo.setId(this.f30640v);
            ChatCourseInfo chatCourseInfo = f31850L2;
            conversationInfo.setTitle(chatCourseInfo == null ? "" : chatCourseInfo.getCoursename());
            conversationInfo.setType(11);
            conversationInfo.setChatCourseInfo(f31850L2);
            this.f30644x.setExtField(conversationInfo.toJsonStr());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Eg */
    public EMMessage m36748Eg(String from, Attachment attachment) {
        EMMessage eMMessageCreateReceiveMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody("欢迎使用");
        try {
            eMMessageCreateReceiveMessage.setAttribute("attachment", new JSONObject(C41243d.m166798a().m107913D(attachment)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateReceiveMessage.addBody(eMTextMessageBody);
        eMMessageCreateReceiveMessage.setFrom(from);
        eMMessageCreateReceiveMessage.setTo(this.f30640v);
        eMMessageCreateReceiveMessage.setChatType(EMMessage.ChatType.GroupChat);
        eMMessageCreateReceiveMessage.setMsgTime(System.currentTimeMillis() - C23470c.f86893b);
        return eMMessageCreateReceiveMessage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fg */
    public void m36751Fg(EMGroup eMGroup, boolean z11) {
        JSONObject jSONObject;
        if (eMGroup == null) {
            return;
        }
        String description = eMGroup.getDescription();
        if (C26117w.m106867s(description)) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(description);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put(NotificationCompat.GROUP_KEY_SILENT, z11 ? 1 : 0);
            this.f30591T.m33891l0(eMGroup.getGroupId(), jSONObject, new C9538h0(eMGroup, z11));
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: Gh */
    private void m36754Gh() {
        ArrayList arrayList = new ArrayList();
        if (f31854P2) {
            EventBus.getDefault().post(new C32586y(f31850L2.getChatid()));
            m35618Je();
            arrayList.add(new C8623i(C8207R.string.mission_add, C8207R.drawable.ic_class_chat_activity));
        } else if (f31853O2) {
            arrayList.add(new C8623i(C8207R.string.btn_text_course, C8207R.drawable.ic_class_chat_course));
            ChatCourseInfo chatCourseInfo = f31850L2;
            if (chatCourseInfo != null && chatCourseInfo.isTeacher()) {
                arrayList.add(new C8623i(C8207R.string.course_task_active, C8207R.drawable.ic_class_chat_publish_activity));
            }
            arrayList.add(new C8623i(C8207R.string.course_homework, C8207R.drawable.ic_class_chat_homework));
            ChatCourseInfo chatCourseInfo2 = f31850L2;
            if (chatCourseInfo2 != null && !chatCourseInfo2.isTeacher() && f31856R2) {
                arrayList.add(new C8623i(C8207R.string.btn_text_check_in, C8207R.drawable.ic_class_chat_clock_in));
            }
        } else {
            arrayList.add(new C8623i(C8207R.string.btn_text_course, C8207R.drawable.ic_class_chat_course));
            ChatCourseInfo chatCourseInfo3 = f31850L2;
            if (chatCourseInfo3 != null && chatCourseInfo3.isTeacher()) {
                arrayList.add(new C8623i(C8207R.string.course_task_active, C8207R.drawable.ic_class_chat_publish_activity));
            }
            arrayList.add(new C8623i(C8207R.string.course_homework, C8207R.drawable.ic_class_chat_homework));
        }
        if (C26117w.m106852d(LessonOnlineManager.m41729V3().m42167p3(), this.f30640v)) {
            this.f30630q.m34498Ca(true);
        }
        this.f30630q.m34550ya(arrayList);
    }

    /* renamed from: Hg */
    private String m36756Hg(List<ClassTask> chooseList) {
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

    /* renamed from: Ig */
    private Attachment m36758Ig() {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(53);
        AttCourseDiscuss attCourseDiscuss = new AttCourseDiscuss();
        attCourseDiscuss.setBbsId(this.f31872C2.bbsid);
        attCourseDiscuss.setClassId(this.f31873D2.f23564id);
        attCourseDiscuss.setCourseId(this.f31872C2.f23564id);
        attCourseDiscuss.setTitle(getResources().getString(C8207R.string.course_task_discuss));
        attCourseDiscuss.setCreatorId(this.f31872C2.createrid);
        attCourseDiscuss.setCreatorName(this.f31872C2.creator);
        attCourseDiscuss.setCreateTime(System.currentTimeMillis());
        attachment.setAtt_course_discuss(attCourseDiscuss);
        return attachment;
    }

    /* renamed from: Ih */
    private void m36759Ih() {
        new CustomerDialog(getContext()).m24883z(C8207R.string.message_chat_talk).m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC9540i0()).m24862G(C8207R.string.cancel, null).show();
    }

    /* renamed from: Jh */
    private void m36762Jh() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C("结束活动？").m24867L(C8207R.string.comment_ok, new DialogInterfaceOnClickListenerC9559u()).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* renamed from: Kg */
    private List<TaskItem> m36764Kg(boolean isFold) {
        String strM137208o;
        if (f31853O2) {
            strM137208o = C33967m.m137208o(getContext(), "sp_chat_course_task_", "chat_active_data_" + AccountManager.m97946E().m97969F().getPuid(), "");
        } else {
            strM137208o = C33967m.m137208o(getContext(), "sp_course_task_", "active_data_" + AccountManager.m97946E().m97969F().getPuid(), "");
        }
        if (C26117w.m106867s(strM137208o)) {
            return m36783Rg(isFold);
        }
        CourseBottomPanel courseBottomPanel = (CourseBottomPanel) C0133a.m637b(strM137208o, CourseBottomPanel.class);
        return courseBottomPanel != null ? isFold ? m36769Mg(courseBottomPanel) : m36772Ng(courseBottomPanel) : m36783Rg(isFold);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Lg */
    public CourseChatActivity.GroupType m36767Lg() {
        if (!f31854P2 || this.f31882r2 || f31853O2) {
            return CourseChatActivity.GroupType.TYPE_COURSE_GROUP;
        }
        Clazz clazz = this.f31887w2;
        return (clazz == null || !C26117w.m106852d(clazz.chatid, this.f30640v)) ? CourseChatActivity.GroupType.TYPE_GROUP_DISCUSSION : CourseChatActivity.GroupType.TYPE_TEMPORARY_COURSE;
    }

    /* renamed from: Mg */
    private List<TaskItem> m36769Mg(CourseBottomPanel courseBottomPanel) {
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

    /* renamed from: Mh */
    private void m36770Mh() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getResources().getString(C8207R.string.send_discuss)).m24869N(getResources().getString(C8207R.string.send), new DialogInterfaceOnClickListenerC9551o()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: Ng */
    private List<TaskItem> m36772Ng(CourseBottomPanel courseBottomPanel) {
        TaskItem taskItem;
        TaskItem taskItem2;
        ArrayList arrayList = new ArrayList();
        boolean zEquals = Objects.equals(Locale.ENGLISH.getLanguage(), C37446k.m153820g(getContext()).getLanguage());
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

    /* renamed from: Nh */
    private void m36773Nh(View v11) {
        C10206d0 c10206d0 = new C10206d0();
        c10206d0.m38962d(new C9550n0(C6934g.m25647g()));
        PopupWindow popupWindowM38961c = c10206d0.m38961c(getContext(), 2);
        popupWindowM38961c.showAtLocation(v11, 53, (int) C6514d.m23592a(getContext(), 8.0f), (int) C6514d.m23592a(getContext(), 64.0f));
        C6778g.m24682d().m24684b(popupWindowM38961c);
    }

    /* renamed from: Oh */
    private void m36776Oh() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.setCancelable(false);
        customerDialog.m24858C(C6759c.m24571b(C8207R.string.message_chat_talk)).m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC9530d0()).m24862G(C8207R.string.comment_cancle, null).show();
    }

    /* renamed from: Pg */
    private HashMap<String, String> m36778Pg() {
        return new HashMap<>();
    }

    /* renamed from: Qg */
    private List<String> m36780Qg() {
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

    /* renamed from: Rg */
    private List<TaskItem> m36783Rg(boolean isFold) {
        if (f31853O2) {
            if (isFold) {
                return this.f31871B2.m51054p(this.f31872C2, this.f31873D2, this.f31890z2.size() > 0);
            }
            return this.f31871B2.m51056r(this.f31872C2, this.f31873D2, this.f31890z2.size() > 0);
        }
        CourseAuthority courseAuthority = new CourseAuthority();
        courseAuthority.setNotice(1);
        courseAuthority.setHomework(1);
        return isFold ? this.f31871B2.m51053o(this.f31872C2, this.f31873D2, courseAuthority) : this.f31871B2.m51055q(this.f31872C2, this.f31873D2, courseAuthority);
    }

    /* renamed from: Rh */
    private void m36784Rh(Clazz clazz) throws NoSuchAlgorithmException {
        ChatCourseInfo chatCourseInfo = f31850L2;
        if (chatCourseInfo == null || clazz == null) {
            return;
        }
        if (clazz.course != null) {
            if (C26117w.m106867s(chatCourseInfo.getCourseid()) && !C26117w.m106867s(clazz.course.f23564id)) {
                f31850L2.setCourseid(clazz.course.f23564id);
            }
            if (C26117w.m106867s(f31850L2.getTeacherfactor()) && !C26117w.m106867s(clazz.course.teacherfactor)) {
                f31850L2.setTeacherfactor(clazz.course.teacherfactor);
            }
            if (C26117w.m106867s(f31850L2.getCoursename()) && !C26117w.m106867s(clazz.course.name)) {
                f31850L2.setCoursename(clazz.course.name);
                AutoSizeTextView autoSizeTextView = this.f30620l;
                if (autoSizeTextView != null) {
                    if (f31853O2 || f31854P2) {
                        autoSizeTextView.setText(C8717g0.m33258X0(this.f30638u) ? f31850L2.getCoursename() : this.f30638u.m694f());
                    } else {
                        ChatCourseInfo chatCourseInfo2 = f31850L2;
                        autoSizeTextView.setText(chatCourseInfo2 == null ? "" : chatCourseInfo2.getCoursename());
                    }
                }
            }
        }
        this.f31887w2 = clazz;
        m36754Gh();
        m35618Je();
        if (f31853O2) {
            if (f31850L2.isTeacher()) {
                m36815dh();
            } else {
                m36813ch();
            }
            m36827ih();
        }
    }

    /* renamed from: Tg */
    private boolean m36789Tg(EMGroup emGroup) {
        boolean z11;
        if (emGroup == null || emGroup.getAdminList() == null) {
            z11 = false;
        } else {
            String uid = AccountManager.m97946E().m97969F().getUid();
            List<String> adminList = emGroup.getAdminList();
            if (adminList == null) {
                adminList = new ArrayList<>();
            }
            adminList.add(emGroup.getOwner());
            Iterator<String> it = adminList.iterator();
            while (it.hasNext()) {
                if (C26117w.m106852d(uid, it.next())) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "groupContainThisAdmin..." + z11);
        return z11;
    }

    /* renamed from: Th */
    private void m36790Th() {
        C0139f c0139f = this.f30638u;
        if (c0139f == null) {
            return;
        }
        C0134a c0134aM690b = c0139f.m690b();
        this.f31883s2 = c0134aM690b.m643a();
        this.f31884t2 = c0134aM690b.m655m();
        if (this.f31885u2 == 0) {
            this.f31885u2 = c0134aM690b.m647e();
        }
        m36793Uh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ug */
    public void m36792Ug(C32518b<Result> response) {
        Result result = response.f125855c;
        if (result != null) {
            if (result.getStatus() != 1) {
                C6518a.m23606k(getContext(), response.f125855c.getMessage()).m23623s();
                return;
            }
            ClassTaskItem classTaskItem = new ClassTaskItem();
            if (response.f125855c.getData() != null) {
                ClassTask classTask = (ClassTask) response.f125855c.getData();
                classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_TASK);
                classTaskItem.setClassTask(classTask);
            }
        }
    }

    /* renamed from: Uh */
    private void m36793Uh() {
        if (!m36833kh(this.f31883s2, this.f31884t2)) {
            this.f30574D.setVisibility(8);
            m36881Lh(0);
            return;
        }
        if (mo35620Lc()) {
            this.f30574D.setVisibility(0);
            this.f30574D.setText("结束");
            this.f30574D.setOnClickListener(this);
            if (!this.f31870A2) {
                boolean zM33290k1 = C8717g0.m33290k1(this.f30638u.m692d());
                boolean zM91363b = C22775j0.m91363b(getContext(), "sp_course_slient_status_" + this.f30638u.m693e());
                if (zM33290k1 && !zM91363b) {
                    C22775j0.m91369h(getContext(), "sp_course_slient_status_" + this.f30638u.m693e(), zM33290k1 ? 1 : 0);
                    m36882Ph(false);
                }
            }
            this.f31870A2 = true;
        }
        m36881Lh(1);
        m36839mh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Vg */
    public void m36795Vg(CourseInfo data) throws NoSuchAlgorithmException {
        if (data == null) {
            C6335d.m22919d().m23008u().mo22907e("CourseChatActivity", "handleCourseInfo error");
            return;
        }
        if (data.getIsCourseSquare() == 1) {
            f31850L2.setIsCourseSquare(data.getIsCourseSquare());
            f31850L2.setCourseSquareUrl(data.getCourseSquareUrl());
            return;
        }
        if (!C33960f.m137127c(data.getClassId())) {
            Clazz clazz = new Clazz();
            clazz.setId(data.getClassId());
            clazz.name = data.getClazzName();
            clazz.chatid = data.getChatid();
            clazz.bbsid = data.getBbsid();
            clazz.roletype = data.getRole();
            Course course = new Course();
            course.f23564id = data.getCourseId();
            course.name = data.getCourseName();
            course.bbsid = data.getBbsid();
            course.role = data.getRole();
            if (f31853O2 && data.getTeaRole() != 0) {
                course.role = data.getTeaRole();
            }
            course.teacherfactor = data.getTeacherfactor();
            course.personid = data.getPersonid();
            clazz.course = course;
            course.isCourseSquare = data.getIsCourseSquare();
            course.courseSquareUrl = data.getCourseSquareUrl();
            ChatCourseInfo chatCourseInfo = f31850L2;
            if (chatCourseInfo != null) {
                chatCourseInfo.setRole(course.role);
                int i11 = clazz.course.role;
                if (i11 == 1 || i11 == 2 || i11 == 3) {
                    f31850L2.setIsTeacher(true);
                    m36881Lh(2);
                } else {
                    f31850L2.setIsTeacher(false);
                }
            }
            m36784Rh(clazz);
            Course course2 = clazz.course;
            if (course2 == null || C26117w.m106867s(course2.f23564id)) {
                return;
            }
            C11559b.m44301l(getContext()).m44308m(clazz);
            return;
        }
        if (C33960f.m137137m(data.getCourseId())) {
            Clazz clazz2 = new Clazz();
            Course course3 = new Course();
            course3.f23564id = data.getCourseId();
            course3.name = data.getCourseName();
            course3.bbsid = data.getBbsid();
            course3.role = data.getRole();
            if (f31853O2 && data.getTeaRole() != 0) {
                course3.role = data.getTeaRole();
            }
            course3.teacherfactor = data.getTeacherfactor();
            course3.personid = data.getPersonid();
            clazz2.course = course3;
            course3.isCourseSquare = data.getIsCourseSquare();
            course3.courseSquareUrl = data.getCourseSquareUrl();
            clazz2.chatid = data.getChatid();
            ChatCourseInfo chatCourseInfo2 = f31850L2;
            if (chatCourseInfo2 != null) {
                clazz2.setId(chatCourseInfo2.getClassid());
                if (C26117w.m106867s(f31850L2.getClazzName())) {
                    f31850L2.setClazzName(data.getClazzName());
                }
                if (C26117w.m106867s(clazz2.chatid)) {
                    clazz2.chatid = f31850L2.getChatid();
                }
                C6335d.m22919d().m23008u().mo22935D("handleCourseInfo_chatid " + f31850L2.getChatid() + " =  " + data.getChatid());
                clazz2.bbsid = f31850L2.getBbsid();
                f31850L2.setIsTeacher(true);
                f31850L2.setRole(course3.role);
                m36881Lh(2);
            }
            m36784Rh(clazz2);
            Course course4 = clazz2.course;
            if (course4 == null || C26117w.m106867s(course4.f23564id)) {
                return;
            }
            C11559b.m44301l(getContext()).m44308m(clazz2);
        }
    }

    /* renamed from: Vh */
    private void m36796Vh(List<Uri> uriList) {
        final ArrayList arrayList = new ArrayList(uriList);
        final Context applicationContext = getActivity().getApplicationContext();
        C40729a.m165576b(new InterfaceC40731c() { // from class: com.chaoxing.mobile.chat.ui.n2
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return CourseChatFragment.m36834lf(this.f33190a, arrayList, applicationContext);
            }
        }).execute().observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.o2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseChatFragment.m36831kf(this.f33201a, (CallData) obj);
            }
        });
        UploadParams uploadParams = new UploadParams();
        uploadParams.setDestination("/Upload-Files");
        uploadParams.setMode(2);
        startActivityForResult(C10363n.m39540a(getContext(), arrayList, uploadParams), 32806);
    }

    /* renamed from: Wh */
    private void m36799Wh(List<Uri> uriList) {
        ArrayList arrayList = new ArrayList(uriList);
        UploadParams uploadParams = new UploadParams();
        uploadParams.setDestination("/Upload-Files");
        uploadParams.setMode(2);
        startActivityForResult(C10363n.m39540a(getContext(), arrayList, uploadParams), 32806);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xg */
    public void m36801Xg(Clazz clazz) throws NoSuchAlgorithmException {
        if (clazz == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "handleLocalClazzInfo" + clazz.courseid + Constants.ACCEPT_TIME_SEPARATOR_SERVER + clazz.chatid);
        ChatCourseInfo chatCourseInfo = f31850L2;
        if (chatCourseInfo != null) {
            Course course = clazz.course;
            chatCourseInfo.setRole(course != null ? course.role : 4);
            Course course2 = clazz.course;
            if (course2 != null) {
                int i11 = course2.role;
                if (i11 == 1 || i11 == 2 || i11 == 3) {
                    f31850L2.setIsTeacher(true);
                    m36881Lh(2);
                } else {
                    f31850L2.setIsTeacher(false);
                }
            }
        }
        m36784Rh(clazz);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Yf */
    public void m36803Yf(String currentCourseId, String clazzId, Course course, List<Knowledge> chapterList) {
        this.f31871B2.m51042c(currentCourseId, clazzId, course, chapterList).observe(this, new C9545l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Yg */
    public void m36804Yg(CourseBottomPanel data) {
        if (data != null) {
            if (f31853O2) {
                C33967m.m137187A(getContext(), "sp_chat_course_task_", "chat_active_data_" + AccountManager.m97946E().m97969F().getPuid(), C0133a.m642g(data));
            } else {
                C33967m.m137187A(getContext(), "sp_course_task_", "active_data_" + AccountManager.m97946E().m97969F().getPuid(), C0133a.m642g(data));
            }
            List<TaskItem> listM36769Mg = m36769Mg(data);
            this.f31874E2.clear();
            this.f31874E2.addAll(listM36769Mg);
            m36880Hh();
        }
    }

    /* renamed from: Zb */
    private String m36805Zb() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("chatId", this.f30638u.m693e());
            ChatCourseInfo chatCourseInfo = f31850L2;
            jSONObject.put("chatName", chatCourseInfo == null ? "" : chatCourseInfo.getCoursename());
            ContactPersonInfo contactPersonInfoM139874Q = this.f30585O.m139874Q(this.f30638u.m698j());
            if (contactPersonInfoM139874Q != null) {
                jSONObject.put("groupOwner", contactPersonInfoM139874Q.getShowName());
                jSONObject.put("groupOwnerPuid", contactPersonInfoM139874Q.getPuid());
            }
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: ag */
    private void m36808ag() {
        ChatCourseInfo chatCourseInfo = f31850L2;
        if (chatCourseInfo == null || this.f30638u == null) {
            C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "checkTeacherIsManager..null.");
            return;
        }
        if (!chatCourseInfo.isTeacher()) {
            C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "checkTeacherIsManager..!isTeacher.");
            return;
        }
        boolean zM36789Tg = m36789Tg(this.f30638u.m692d());
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "checkTeacherIsManager..." + zM36789Tg);
        if (zM36789Tg) {
            return;
        }
        if (!C8768q1.m33737Y1(this.f30638u.m692d())) {
            C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "checkTeacherIsManager...else");
            m36781Qh();
            return;
        }
        try {
            if (m36789Tg(C8717g0.m33300o0(this.f30638u.m693e()))) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "checkTeacherIsManager...2");
            m36781Qh();
        } catch (HyphenateException e11) {
            C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "checkTeacherIsManager e = " + e11);
            m36781Qh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ah */
    public void m36809ah() {
        ContactPersonInfo contactPersonInfo = this.f31881q2;
        if (contactPersonInfo != null) {
            ChatCourseInfo chatCourseInfo = f31850L2;
            contactPersonInfo.setPic(chatCourseInfo == null ? "" : chatCourseInfo.getImageUrl());
            ContactPersonInfo contactPersonInfo2 = this.f31881q2;
            ChatCourseInfo chatCourseInfo2 = f31850L2;
            contactPersonInfo2.setName(chatCourseInfo2 != null ? chatCourseInfo2.getCoursename() : "");
        }
        ChatCourseInfo chatCourseInfo3 = f31850L2;
        if (chatCourseInfo3 != null) {
            if (f31853O2 || f31854P2) {
                this.f30620l.setText(C8717g0.m33258X0(this.f30638u) ? f31850L2.getCoursename() : this.f30638u.m694f());
            } else {
                this.f30620l.setText(chatCourseInfo3.getCoursename());
            }
        }
        this.f30572C.setOnClickListener(new ViewOnClickListenerC9536g0());
        m36746Dh();
        m36819fh();
        m36811bh();
        m36808ag();
    }

    /* renamed from: bg */
    private void m36810bg(Uri videoUri) {
        if (videoUri == null) {
            return;
        }
        UriFile.factory().mo22841d().mo22828a(getContext(), videoUri).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.p2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseChatFragment.m36820gf(this.f33232a, (UriFile) obj);
            }
        });
    }

    /* renamed from: cg */
    private void m36812cg(TaskItem item) {
        CourseChapterSelectorActivity.m49261i5(getActivity(), C6932e.m25626h(this.f31872C2));
        C13188j0.m50812b().m50816e(new C9541j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ch */
    public void m36813ch() throws NoSuchAlgorithmException {
        this.f31888x2.m47580E(f31850L2.getChatid(), C33964j.m137169c(f31850L2.getChatid() + "uhZxJkJmck")).observe(this, new C9544k0());
    }

    /* renamed from: dg */
    private void m36814dg() {
        Intent intent = new Intent(getContext(), (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f31872C2);
        bundle.putInt("from", 2);
        bundle.putParcelable("curClazz", this.f31873D2);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dh */
    public void m36815dh() {
        this.f31888x2.m47579D(f31850L2.getChatid()).observe(this, new C9542j0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: eh */
    public void m36817eh(Clazz clazz) {
        if (f31850L2 == null) {
            return;
        }
        C11575f.m44451b().m44452a(f31850L2.getCourseid(), f31850L2.getClassid()).observe(this, new C9523a(clazz));
    }

    /* renamed from: fh */
    private void m36819fh() {
        ChatCourseInfo chatCourseInfo = f31850L2;
        if (chatCourseInfo == null || C26117w.m106867s(chatCourseInfo.getClassid())) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "loadClazzInfo");
        C11559b.m44301l(getContext()).m44306j(f31850L2.getClassid()).observe(getViewLifecycleOwner(), new C9552o0());
    }

    /* renamed from: gh */
    private void m36822gh() {
        ChatCourseInfo chatCourseInfo = f31850L2;
        if (chatCourseInfo == null) {
            return;
        }
        if (chatCourseInfo.isTeacher()) {
            m36839mh();
        } else {
            ((InterfaceC37478d) C32535s.m132429a().m135176k(new C9557s()).m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C21883s.m86819P2(getContext(), f31850L2.classid)).observe(this, new C9556r());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: hf */
    public static /* synthetic */ void m36823hf(C32518b c32518b) {
        if (c32518b == null || c32518b.f125855c == 0) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "syncChatGroupAdmin result = " + ((TData) c32518b.f125855c).getResult() + ";errorMsg =" + ((TData) c32518b.f125855c).getErrorMsg() + ";msg =" + ((TData) c32518b.f125855c).getMsg());
    }

    /* renamed from: hh */
    private void m36825hh() {
        C9535g c9535g = new C9535g();
        if (!f31853O2) {
            ClassTaskViewModel classTaskViewModel = this.f31871B2;
            ChatCourseInfo chatCourseInfo = f31850L2;
            classTaskViewModel.m51058t(chatCourseInfo.courseid, chatCourseInfo.classid).observe(this, c9535g);
        } else {
            String str = this.f31890z2.size() > 0 ? "1" : "0";
            C12310d c12310d = new C12310d(getContext());
            ChatCourseInfo chatCourseInfo2 = f31850L2;
            c12310d.m47531i(chatCourseInfo2.courseid, chatCourseInfo2.classid, str).observe(this, c9535g);
        }
    }

    /* renamed from: ih */
    private void m36827ih() {
        ((InterfaceC37478d) C32535s.m132431c(InterfaceC37478d.f138362a).m160426g(InterfaceC37478d.class)).m154157k1(f31850L2.getClassid()).observe(this, new C9546l0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jh */
    public void m36830jh(final boolean silent) {
        if (this.f30638u == null) {
            C6335d.m22919d().mo22935D("imGroup == null)");
            return;
        }
        C6335d.m22919d().mo22935D("muteGroutChat...");
        C8768q1.m33733O0(getContext()).m33852U1(this.f30638u.m693e(), silent, new C9528c0(silent));
    }

    /* renamed from: kg */
    private void m36832kg(TaskItem item) {
        startActivityForResult(new Intent(getContext(), (Class<?>) NoteLinkerActivity.class), 32808);
    }

    /* renamed from: lg */
    private void m36835lg() {
        String str;
        if (f31850L2.isTeacher()) {
            ChatCourseInfo chatCourseInfo = f31850L2;
            str = String.format("https://mobilelearn.chaoxing.com/widget/active/teaActiveView?DB_STRATEGY=COURSEID&STRATEGY_PARA=courseId&courseId=%s&classId=%s", chatCourseInfo.courseid, chatCourseInfo.classid);
        } else {
            ChatCourseInfo chatCourseInfo2 = f31850L2;
            str = String.format("https://mobilelearn.chaoxing.com/widget/active/stuActiveView?DB_STRATEGY=COURSEID&STRATEGY_PARA=courseId&courseId=%s&classId=%s", chatCourseInfo2.courseid, chatCourseInfo2.classid);
        }
        C22674c.m90873d(this, "活动", str);
    }

    /* renamed from: lh */
    private void m36836lh() {
        if (m36833kh(this.f31883s2, this.f31884t2)) {
            ClassCastScreenManager.m101093h().m101137u(getContext(), this.f30640v, 1, AccountManager.m97946E().m97969F().getPuid(), this.f31878I2, this.f31885u2, 0);
            m36881Lh(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: mh */
    public void m36839mh() {
        if (this.f31878I2 <= 0 && m36833kh(this.f31883s2, this.f31884t2)) {
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            this.f31878I2 = System.currentTimeMillis();
            classCastScreenManagerM101093h.m101137u(getContext(), this.f30640v, 1, AccountManager.m97946E().m97969F().getPuid(), this.f31878I2, this.f31885u2, 1);
            m36881Lh(2);
        }
    }

    /* renamed from: ng */
    private void m36841ng() {
        ChatCourseInfo chatCourseInfo = f31850L2;
        C22674c.m90873d(this, "打卡", String.format("https://appcd.chaoxing.com/punch-class/index?classId=%s&classChatId=%s", chatCourseInfo.classid, chatCourseInfo.getChatid()));
    }

    /* renamed from: og */
    private void m36844og() {
        Intent intent = new Intent(getContext(), (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f31887w2.course);
        bundle.putParcelable("curClazz", this.f31887w2);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: ph */
    private void m36848ph(JCameraResult result) {
        if (result != null) {
            int optMode = result.getOptMode();
            if (optMode != 1) {
                if (optMode == 2) {
                    Uri videoUri = result.getVideoUri();
                    m36810bg(videoUri);
                    m35656df(videoUri);
                    return;
                }
                return;
            }
            List<Uri> imageUris = result.getImageUris();
            if (imageUris == null || imageUris.isEmpty()) {
                return;
            }
            f31869e3 += imageUris.size();
            m36796Vh(imageUris);
        }
    }

    /* renamed from: qg */
    private void m36850qg() {
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164672J0 = C40492a.m164672J0();
        ChatCourseInfo chatCourseInfo = f31850L2;
        webViewerParams.setUrl(String.format(strM164672J0, chatCourseInfo.courseid, chatCourseInfo.classid, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: rg */
    private void m36853rg() throws NoSuchAlgorithmException {
        if (!f31853O2 && !this.f31882r2) {
            if (f31850L2.isTeacher()) {
                ChatCourseInfo chatCourseInfo = f31850L2;
                m36866vh(chatCourseInfo.courseid, chatCourseInfo.classid);
                return;
            }
            return;
        }
        ChatCourseInfo chatCourseInfo2 = f31850L2;
        if (chatCourseInfo2 == null || !chatCourseInfo2.isTeacher()) {
            m36863uh();
            return;
        }
        List<Course> list = this.f31890z2;
        if (list == null || list.isEmpty()) {
            ChatCourseInfo chatCourseInfo3 = f31850L2;
            m36866vh(chatCourseInfo3.courseid, chatCourseInfo3.classid);
        } else {
            if (this.f31890z2.size() == 1) {
                m36866vh(this.f31890z2.get(0).f23564id, f31855Q2.get(this.f31890z2.get(0).f23564id));
                return;
            }
            Intent intent = new Intent(getContext(), (Class<?>) CourseAssociateActivity.class);
            intent.putExtra("fromType", 1);
            intent.putExtra("selectType", 1);
            intent.putExtra("courseInfo", f31850L2);
            startActivity(intent);
        }
    }

    /* renamed from: sg */
    private void m36856sg() {
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164661G1 = C40492a.m164661G1();
        ChatCourseInfo chatCourseInfo = f31850L2;
        webViewerParams.setUrl(String.format(strM164661G1, chatCourseInfo.courseid, chatCourseInfo.classid, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: sh */
    private void m36857sh(TaskItem item) {
        ArrayList<Clazz> arrayList = this.f31872C2.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6932e.m25629k(getContext(), this.f31872C2.f23564id, this, new C9547m());
        } else {
            m36860th();
        }
    }

    /* renamed from: tg */
    private void m36859tg() {
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164816p1 = C40492a.m164816p1();
        ChatCourseInfo chatCourseInfo = f31850L2;
        webViewerParams.setUrl(String.format(strM164816p1, chatCourseInfo.courseid, chatCourseInfo.classid, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 1, 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: th */
    public void m36860th() {
        Intent intent = new Intent(getContext(), (Class<?>) CreateNoticeEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mFrom", 1);
        ArrayList<Clazz> arrayList = new ArrayList<>();
        arrayList.add(this.f31873D2);
        Course course = this.f31872C2;
        if (course != null) {
            course.clazzList = arrayList;
        }
        C12265d.m47318b().m47322e("course", this.f31872C2);
        bundle.putString("clazzId", this.f31873D2.f23564id);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: ug */
    private void m36862ug() {
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164685M1 = C40492a.m164685M1();
        ChatCourseInfo chatCourseInfo = f31850L2;
        webViewerParams.setUrl(String.format(strM164685M1, chatCourseInfo.courseid, chatCourseInfo.classid, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: vg */
    private void m36865vg() {
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164821q1 = C40492a.m164821q1();
        ChatCourseInfo chatCourseInfo = f31850L2;
        webViewerParams.setUrl(String.format(strM164821q1, chatCourseInfo.courseid, chatCourseInfo.classid, AccountManager.m97946E().m97969F().getPuid(), 1, 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: vh */
    private void m36866vh(String courseid, String classid) {
        C6934g.m25647g().m25674q(getContext(), "", 2, String.format(C40267b.f146614d + "work/task/library?courseId=%s&classId=%s", courseid, classid));
    }

    /* renamed from: wg */
    private void m36868wg() {
        WebViewerParams webViewerParams = new WebViewerParams();
        ChatCourseInfo chatCourseInfo = f31850L2;
        webViewerParams.setUrl(C40492a.m164808n3(chatCourseInfo.courseid, chatCourseInfo.classid));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: xg */
    private void m36871xg() {
        ChatCourseInfo chatCourseInfo = f31850L2;
        C22674c.m90873d(this, "作业", C37477c.m154042h(chatCourseInfo.courseid, chatCourseInfo.classid, 1));
    }

    /* renamed from: xh */
    private static Clazz m36872xh(String ss2) {
        List list;
        Clazz clazz = null;
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0);
            Clazz clazz2 = new Clazz();
            try {
                clazz2.f23564id = jSONObject.optString("id");
                clazz2.chatid = jSONObject.optString(ChatTableChatsProperty.CHAT_ID);
                clazz2.bbsid = jSONObject.optString("bbsid");
                clazz2.name = jSONObject.optString("name");
                clazz2.isfiled = jSONObject.optInt("isfiled");
                int iOptInt = jSONObject.optInt("isteacher");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("course");
                if (jSONObjectOptJSONObject != null && (list = (List) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optString("data"), new C9558t().m2969g())) != null && list.size() > 0) {
                    Course course = (Course) list.get(0);
                    clazz2.course = course;
                    if (course != null) {
                        course.role = iOptInt;
                        return clazz2;
                    }
                }
                return clazz2;
            } catch (JSONException e11) {
                e = e11;
                clazz = clazz2;
                e.printStackTrace();
                return clazz;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: yg */
    private void m36874yg() {
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164714T2 = C40492a.m164714T2();
        ChatCourseInfo chatCourseInfo = f31850L2;
        webViewerParams.setUrl(String.format(strM164714T2, chatCourseInfo.courseid, chatCourseInfo.classid, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yh */
    public Result m36875yh(String ss2) {
        Result result = new Result();
        result.setRawData(ss2);
        DataParser.parseObject(getContext(), result, ClassTask.class);
        return result;
    }

    /* renamed from: zg */
    private void m36877zg() {
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164836t1 = C40492a.m164836t1();
        ChatCourseInfo chatCourseInfo = f31850L2;
        webViewerParams.setUrl(String.format(strM164836t1, chatCourseInfo.courseid, chatCourseInfo.classid));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zh */
    public void m36878zh(String result) {
        if (result == null) {
            return;
        }
        try {
            f31856R2 = new JSONObject(result).optInt("data") > 0;
            m36754Gh();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment, com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: D4 */
    public C9922m mo29751D4() {
        return new C9922m(PageType.COURSE_CHAT_FRAGMENT, f31850L2);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment, com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: F1 */
    public void mo29754F1(int operation) throws NoSuchAlgorithmException {
        if (operation == C8207R.string.attach_sign_in) {
            m36865vg();
            return;
        }
        if (operation == C8207R.string.attach_vote) {
            m36877zg();
            return;
        }
        if (operation == C8207R.string.attach_discuss_mission) {
            m36844og();
            return;
        }
        if (operation == C8207R.string.course_task_work) {
            m36871xg();
            return;
        }
        if (operation == C8207R.string.attach_sel_person) {
            m36862ug();
            return;
        }
        if (operation == C8207R.string.attach_preemptive_answer) {
            m36856sg();
            return;
        }
        if (operation == C8207R.string.attach_vote_question) {
            m36859tg();
            return;
        }
        if (operation == C8207R.string.attach_grade) {
            m36850qg();
            return;
        }
        if (operation == C8207R.string.attach_missions) {
            m36868wg();
            return;
        }
        if (operation == C8207R.string.course_exam) {
            m36847pg();
            return;
        }
        if (operation == C8207R.string.attach_test_mission) {
            m36874yg();
            return;
        }
        if (operation == C8207R.string.btn_text_write) {
            m36736Ag();
            return;
        }
        if (operation == C8207R.string.course_task_active) {
            m36740Bh();
            return;
        }
        if (operation == C8207R.string.course_homework) {
            m36853rg();
        } else if (operation == C8207R.string.btn_text_check_in) {
            m36841ng();
        } else {
            super.mo29754F1(operation);
        }
    }

    /* renamed from: Gg */
    public void m36879Gg() {
        if (f31850L2 == null) {
            return;
        }
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132431c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        ChatCourseInfo chatCourseInfo = f31850L2;
        interfaceC37478d.m154060B1(chatCourseInfo.courseid, chatCourseInfo.classid, this.f31883s2, this.f30640v).mo160392i(new C9562x());
    }

    /* renamed from: Hh */
    public void m36880Hh() {
        this.f31876G2 = new C10254v();
        if (this.f31874E2.isEmpty()) {
            m36825hh();
            return;
        }
        this.f30630q.m34520R9();
        this.f31876G2.m39204k(getActivity(), this.f31874E2, this.f30618k);
        this.f31876G2.m39202i(new C9527c());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment
    /* renamed from: Lc */
    public boolean mo35620Lc() {
        ChatCourseInfo chatCourseInfo = f31850L2;
        return chatCourseInfo == null ? super.mo35620Lc() : chatCourseInfo.isTeacher();
    }

    /* renamed from: Lh */
    public void m36881Lh(int status) {
        if (f31850L2 == null) {
            return;
        }
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        if (classCastScreenManagerM101093h.m101129m() != 1 || !f31850L2.isTeacher()) {
            this.f30617j1.setVisibility(8);
            return;
        }
        this.f31886v2 = status;
        if (status == 0) {
            this.f30617j1.setVisibility(8);
        } else if (status == 2) {
            C8162a.m31304d(getActivity(), this.f31879J2);
            this.f30617j1.setVisibility(0);
            this.f30617j1.setOnOptionListener(new C9563y(classCastScreenManagerM101093h));
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment, com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: O6 */
    public void mo34570O6(int operation, Object o11) throws NoSuchAlgorithmException {
        if (operation == C8207R.string.btn_text_course) {
            m36838mg();
            return;
        }
        if (operation == C8207R.string.course_homework) {
            m36853rg();
            return;
        }
        if (operation == C8207R.string.btn_text_check_in) {
            m36841ng();
        } else if (operation == C8207R.string.mission_add) {
            m36835lg();
        } else if (operation == C8207R.string.course_task_active) {
            m36740Bh();
        }
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.MAIN)
    public void OnMeetFeedbackTipClick(final C32570q event) {
        ChatFooterFragment chatFooterFragment = this.f30630q;
        if (chatFooterFragment != null) {
            chatFooterFragment.m34499Da();
        }
    }

    /* renamed from: Ph */
    public void m36882Ph(boolean slient) {
        if (this.f30638u == null) {
            return;
        }
        C40496a.m164887c().m31224b(new C9534f0(), this.f30599Y).mo31205b(new C9532e0(slient));
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment
    /* renamed from: Wb */
    public String mo35637Wb() {
        if (f31850L2 == null) {
            return super.mo35637Wb();
        }
        return "[课程群聊]" + f31850L2.getCoursename();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment
    /* renamed from: ce */
    public boolean mo35653ce(EMMessage message, Attachment attachment, boolean original) {
        if (m36833kh(this.f31883s2, this.f31884t2)) {
            message.setAttribute("em_ignore_notification", true);
            message.setAttribute("isStuFeedback", this.f31884t2);
        }
        if (f31854P2) {
            message.setAttribute("em_ignore_notification", true);
            message.setAttribute("isOnlineLesson", true);
        }
        return super.mo35653ce(message, attachment, original);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment
    /* renamed from: gc */
    public HashMap mo35662gc(JSONArray uids) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uids", uids);
            jSONObject.put(CameraActivity.f86722A, 1);
            jSONObject.put(ChatTableChatsProperty.CHAT_ID, this.f30640v);
            jSONObject.put("courseInfo", new JSONObject(C41243d.m166798a().m107913D(f31850L2)));
            map.put("data", jSONObject.toString());
            return map;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return map;
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment
    /* renamed from: nd */
    public void mo35675nd() {
        if (this.f30644x.getAllMessages().size() == 0) {
            this.f31880p2.m33031a(this.f30640v, new C9561w());
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment, com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        this.f31871B2 = (ClassTaskViewModel) new ViewModelProvider(this).get(ClassTaskViewModel.class);
        this.f31875F2 = new C17300b(getContext());
        this.f31888x2 = C12315i.m47565A();
        this.f31889y2 = C8698c2.m32992l(getContext());
        this.f31880p2 = new C8704d2(getContext());
        Bundle arguments = getArguments();
        if (arguments != null) {
            f31850L2 = (ChatCourseInfo) arguments.getParcelable("chatCourseInfo");
        }
        this.f31881q2 = new ContactPersonInfo();
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "onCreate chatCourseInfo = " + f31850L2);
        this.f31881q2.setUid("course_user_id");
        super.onActivityCreated(savedInstanceState);
        C6784m.m24778n(this.f30621l1, 0);
        this.f30618k.setVisibility(8);
        this.f30587P0.m32643H1(true);
        m36809ah();
        m36761Jg(this.f30640v);
    }

    @Subscribe
    public void onClassChatSelectVideo(C32546e event) {
        Uri uriM132449b;
        if (!f31853O2 || event == null || !C26117w.m106852d(event.m132448a(), this.f30640v) || (uriM132449b = event.m132449b()) == null) {
            return;
        }
        m35656df(uriM132449b);
    }

    @Subscribe
    public void onCourseAssociate(C32560l event) {
        if (f31850L2 != null) {
            this.f30584N.postDelayed(new RunnableC9548m0(), 100L);
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment
    /* renamed from: re */
    public void mo35686re() {
        ChattingViewModel chattingViewModel = this.f30641v1;
        if (chattingViewModel != null) {
            chattingViewModel.m38354e("course_user_id", this.f31881q2);
        }
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.MAIN)
    public void updateCourseInfoEvent(final C32565n0 event) {
        if (f31850L2 == null || event == null || C26117w.m106867s(event.m132466a()) || !event.m132466a().equals(f31850L2.courseid) || C26117w.m106867s(event.m132467b())) {
            return;
        }
        this.f30620l.setText(event.m132467b());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment
    /* renamed from: yc */
    public void mo35694yc() {
        this.f30582L.f34652a.setVisibility(8);
    }

    /* renamed from: Bg */
    private void m36739Bg(List<CloudDiskFile1> selectedCloudList) {
        m36806Zf(C12276j.m47391a(selectedCloudList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ch */
    public void m36743Ch(List<ClassTask> list) {
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C9533f()).m135168c("https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154119X(m36756Hg(list), this.f31872C2.f23564id, this.f31873D2.f23564id, !C26117w.m106867s("") ? 1 : 0, m36778Pg()).observe(this, new C9531e());
    }

    /* renamed from: Dg */
    private void m36745Dg(ArrayList<Attachment> listNote) {
        m36806Zf(C12276j.m47394d(listNote));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Eh */
    public void m36749Eh() {
        Attachment attachmentM36758Ig = m36758Ig();
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachmentM36758Ig);
        new C8722h0(getContext()).m33446g(this.f31873D2.chatid, true, arrayList);
    }

    /* renamed from: Jg */
    private void m36761Jg(String conversationInfoID) {
        if (C26117w.m106867s(conversationInfoID)) {
            C6335d.m22919d().m23008u().mo22954v("conversationInfoID is null");
        } else {
            C0139f c0139fM33295m0 = C8717g0.m33295m0(conversationInfoID);
            C40496a.m164887c().m31224b(new C9560v(c0139fM33295m0), this.f30599Y).mo31204a(this, new C9543k(c0139fM33295m0));
        }
    }

    /* renamed from: Og */
    private String m36775Og(List<Resource> listSelected) {
        return C12276j.m47395e(listSelected);
    }

    /* renamed from: Qh */
    private void m36781Qh() {
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "syncChatGroupAdmin...");
        C32810a.m133397e().m133407k(this.f30638u.m693e()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.chat.ui.m2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseChatFragment.m36823hf((C32518b) obj);
            }
        });
    }

    /* renamed from: Sg */
    private void m36786Sg(TaskItem item) {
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
        cloudSelectRules.setSubscribeSupportExp(m36780Qg());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setChooseSuKe(1);
        if (!(getActivity() instanceof AppCompatActivity)) {
            return;
        }
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l((AppCompatActivity) getActivity(), cloudSelectRules).observe(this, new C9537h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wg */
    public void m36798Wg(String ss2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (((SimpleData) C41243d.m166798a().m107935r(ss2, SimpleData.class)).getResult() == 1) {
            m35618Je();
            this.f30574D.setVisibility(8);
            EventBus.getDefault().post(new C32548f(2));
            if (C22775j0.m91363b(getContext(), "sp_course_slient_status_" + this.f30638u.m693e())) {
                C22775j0.m91372k(getContext(), "sp_course_slient_status_" + this.f30638u.m693e());
                m36882Ph(true);
            }
        }
    }

    /* renamed from: Xh */
    private void m36802Xh(TaskItem item) {
        File directory = C39258a.m159705g(getContext(), "image", new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(9 - f31869e3);
        c13697b.m52642q(true);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        JCameraActivity.m58701k6(this, c13697b.m52626a(), 32805);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Zf */
    public void m36806Zf(List<Resource> listSelected) {
        if (listSelected.isEmpty()) {
            return;
        }
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C9555q()).m135168c("https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154135d0(this.f31872C2.f23564id, this.f31873D2.f23564id, m36775Og(listSelected)).observe(this, new C9553p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Zg */
    public void m36807Zg(Result data) {
        if (data.getStatus() == 1) {
            return;
        }
        C6518a.m23606k(getContext(), data.getMessage()).m23623s();
    }

    /* renamed from: eg */
    private void m36816eg(TaskItem item) {
        int maxSize;
        AlbumSelector.C7438b c7438bM27601d = AlbumSelector.m27593c().m27601d(0);
        if (item.getInfo() == null) {
            maxSize = 9;
        } else {
            maxSize = item.getInfo().getMaxSize();
        }
        c7438bM27601d.m27604g(maxSize).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(this, 32807);
        C41939h.m169691c().m169698j();
    }

    /* renamed from: fg */
    private void m36818fg(TaskItem item) {
        C18599q.m73209M(getActivity(), null, 32803, 32804, this.f31875F2.m66994h(), C10883e.f36826J);
    }

    /* renamed from: gf */
    public static /* synthetic */ void m36820gf(CourseChatFragment courseChatFragment, UriFile uriFile) {
        courseChatFragment.getClass();
        if (uriFile == null) {
            return;
        }
        if (UriFile.isFileUri(uriFile.getUri())) {
            String path = uriFile.getUri().getPath();
            if (C33960f.m137127c(path) || !new File(path).isFile()) {
                C6518a.m23606k(courseChatFragment.getContext(), "无效视频文件").m23623s();
                return;
            }
        }
        if (uriFile.length() > 209715200) {
            C6518a.m23606k(courseChatFragment.getContext(), "视频文件超过200M").m23623s();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(uriFile.getUri());
        courseChatFragment.m36799Wh(arrayList);
    }

    /* renamed from: gg */
    private void m36821gg(TaskItem item) {
        Intent intentM84925xa = ResourceSelectorFragment.m84925xa(getContext(), ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false);
        if (intentM84925xa != null) {
            startActivityForResult(intentM84925xa, 32801);
        }
        C21592x.m85366d().m85374i(this.f31877H2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hg */
    public void m36824hg(TaskItem item) {
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_camera.name())) {
            m36802Xh(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_image.name())) {
            m36816eg(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_cloud.name())) {
            m36786Sg(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_video.name())) {
            m36829jg(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_subscribe.name())) {
            m36821gg(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_note.name())) {
            m36818fg(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_copy_link.name())) {
            m36832kg(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_chapter.name())) {
            m36812cg(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_clazz_notice.name())) {
            m36857sh(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_course_resource.name())) {
            m36826ig(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_class_discuss.name())) {
            m36814dg();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_discuss.name())) {
            m36770Mh();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_web.name())) {
            if (C26117w.m106852d(item.getInfo().getTitle(), getString(C8207R.string.attach_resource))) {
                m36826ig(item);
            } else if (C26117w.m106852d(item.getInfo().getTitle(), getString(C8207R.string.attach_local_pc_file))) {
                m36869wh(item);
            } else {
                m36869wh(item);
            }
        }
    }

    /* renamed from: ig */
    private void m36826ig(TaskItem item) {
        FragmentActivity activity = getActivity();
        Course course = this.f31872C2;
        C6930c.m25608c(activity, "0", course.f23564id, course.name, true, "资料", 0, 36865, false, FolderChildListActivity.f22484B, course.isMirror, new C9549n());
    }

    /* renamed from: jf */
    public static /* synthetic */ void m36828jf(CourseChatFragment courseChatFragment, View view) {
        courseChatFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C6335d.m22919d().m23008u().mo22935D("btnRight.setOnClick");
        if (C8717g0.m33290k1(courseChatFragment.f30638u.m692d())) {
            courseChatFragment.m36759Ih();
        } else {
            courseChatFragment.m36751Fg(courseChatFragment.f30638u.m692d(), true);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: jg */
    private void m36829jg(TaskItem item) {
        C22784o.m91418r(this);
    }

    /* renamed from: kf */
    public static /* synthetic */ void m36831kf(CourseChatFragment courseChatFragment, CallData callData) {
        ArrayList arrayList;
        courseChatFragment.getClass();
        if (callData != null && callData.isSuccess() && (arrayList = (ArrayList) callData.getData()) != null && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                courseChatFragment.m35646Zd((String) it.next());
            }
        }
    }

    /* renamed from: kh */
    private boolean m36833kh(String aid, boolean isStuFeedback) {
        ChatCourseInfo chatCourseInfo;
        if (!C26117w.m106867s(aid) && isStuFeedback && (chatCourseInfo = f31850L2) != null && chatCourseInfo.isTeacher()) {
            return true;
        }
        return false;
    }

    /* renamed from: lf */
    public static /* synthetic */ ArrayList m36834lf(CourseChatFragment courseChatFragment, ArrayList arrayList, Context context) {
        courseChatFragment.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            try {
                String strM38217a = C10013f.m38217a(courseChatFragment.f30644x, uri.getPath());
                if (C33960f.m137137m(strM38217a)) {
                    C39261d.m159725b(context, uri, new File(strM38217a));
                    arrayList2.add(strM38217a);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return arrayList2;
    }

    /* renamed from: mf */
    public static /* synthetic */ void m36837mf(CourseChatFragment courseChatFragment, View view) {
        courseChatFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C6335d.m22919d().m23008u().mo22935D("btnRight.setOnClick isMeetingChat");
        if (!f31853O2 && !f31854P2) {
            Intent intent = new Intent(courseChatFragment.getContext(), (Class<?>) CourseDetailFragment.class);
            intent.putExtra("courseInfo", f31850L2);
            intent.putExtra("clazz", (Parcelable) courseChatFragment.f31887w2);
            C37442g.m153807e(courseChatFragment.getActivity(), intent, 65316);
        } else {
            Intent intent2 = new Intent(courseChatFragment.getContext(), (Class<?>) ConversationGroupDetailActivity.class);
            intent2.putExtra("imGroupName", courseChatFragment.f30638u.m693e());
            intent2.putExtra("courseInfo", f31850L2);
            intent2.putParcelableArrayListExtra("courseList", (ArrayList) courseChatFragment.f31890z2);
            courseChatFragment.startActivityForResult(intent2, 65316);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: mg */
    private void m36838mg() {
        AccountManager.m97946E().m98008Y0(this, new C9525b());
    }

    /* renamed from: nh */
    private void m36842nh(boolean silent) {
        C6335d.m22919d().mo22935D("onMuteSBChange = " + silent);
        if (silent) {
            m36830jh(true);
        } else {
            m36776Oh();
        }
    }

    /* renamed from: oh */
    private void m36845oh(AlbumResult result) {
        List<Uri> selectedList = result.getSelectedList();
        f31869e3 = selectedList.size();
        if (selectedList.isEmpty()) {
            return;
        }
        m36796Vh(selectedList);
    }

    /* renamed from: pg */
    private void m36847pg() {
        C6934g.m25647g().m25674q(getContext(), "已发放", 1, String.format("https://mooc1-api.chaoxing.com/exam/phone/publish-list?courseId=%s", f31850L2.courseid));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qh */
    public void m36851qh(boolean silent) {
        if (getContext() == null) {
            return;
        }
        if (silent) {
            this.f30572C.setText(getString(C8207R.string.message_tip_unMute_person2));
        } else {
            this.f30572C.setText(getString(C8207R.string.message_tip_mute_person));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rh */
    public void m36854rh() {
        C12262a.m47289a(getContext(), this.f31872C2.f23564id, this.f31873D2.f23564id, "", new C9529d());
    }

    /* renamed from: uh */
    private void m36863uh() throws NoSuchAlgorithmException {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM137169c = C33964j.m137169c(puid + "~!wk@*em~");
        String str = C40267b.f146614d + "work/task-list?courseId=%s&classId=%s&only=1";
        ChatCourseInfo chatCourseInfo = f31850L2;
        String str2 = String.format(str, chatCourseInfo.courseid, chatCourseInfo.classid);
        if (C8768q1.m33755k1(this.f30638u)) {
            str2 = String.format(C40267b.f146614d + "work/stu-work?userId=%s&enc=%s", puid, strM137169c);
        }
        C22674c.m90872c(getContext(), "作业", str2);
    }

    /* renamed from: wh */
    private void m36869wh(TaskItem item) {
        if (item.getInfo() != null) {
            String url = item.getInfo().getUrl();
            if (!C33960f.m137127c(url)) {
                WebViewerParams webViewerParams = new WebViewerParams();
                if (url.contains("{courseId}") || url.contains("{classId}") || url.contains("{puid}")) {
                    url = url.replace("{courseId}", this.f31872C2.f23564id).replace("{classId}", this.f31873D2.f23564id).replace("{puid}", AccountManager.m97946E().m97969F().getPuid());
                }
                webViewerParams.setUrl(url);
                webViewerParams.setTitle(item.getInfo().getTitle());
                if (item.getInfo().getToolbarType() == 0) {
                    webViewerParams.setUseClientTool(0);
                } else {
                    webViewerParams.setUseClientTool(1);
                }
                webViewerParams.setToolbarType(item.getInfo().getToolbarType());
                Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                startActivity(intent);
            }
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment
    /* renamed from: Jd */
    public void mo35617Jd(String data) {
        super.mo35617Jd(data);
        C22775j0.m91371j(getContext(), "sp_live_course_info", C41243d.m166798a().m107913D(f31850L2));
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment
    /* renamed from: af */
    public void mo35648af(EMGroup group) {
        super.mo35648af(group);
        if (group != null && isAdded()) {
            if (!C26117w.m106867s(group.getDescription())) {
                m36790Th();
            }
            f31853O2 = C8768q1.m33757l1(group);
            this.f31882r2 = C8768q1.m33767p1(group);
            f31854P2 = C8768q1.m33775t1(group);
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment, com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: j8 */
    public void mo32488j8(String userId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, userId);
        if (!this.f30614i) {
            intentM101055b.putExtra(C10883e.f36843a, C10883e.f36859i);
        }
        if (this.f30614i && this.f30638u != null) {
            intentM101055b.putExtra("extroInfo", m36805Zb());
        }
        intentM101055b.putExtra(C10883e.f36845b, C10883e.f36854f0);
        intentM101055b.putExtra("clazzData", f31850L2);
        startActivity(intentM101055b);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        Attachment attachment;
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "onActivityResult." + requestCode + " ; = " + resultCode);
        if (requestCode == 65316 && resultCode == -1) {
            m36808ag();
        }
        if (f31853O2) {
            if (requestCode == 65316 && resultCode == 1 && data != null) {
                String stringExtra = data.getStringExtra("imGroupName");
                if (!C26117w.m106867s(stringExtra)) {
                    this.f30620l.setText(stringExtra);
                    return;
                }
                return;
            }
            if (requestCode == 32805) {
                new ArrayList();
                if (resultCode == -1 && data != null) {
                    m36848ph((JCameraResult) data.getParcelableExtra("data"));
                    return;
                }
                return;
            }
            if (requestCode == 32806) {
                if (resultCode == -1 && data != null) {
                    m36739Bg(data.getParcelableArrayListExtra("data"));
                    return;
                }
                return;
            }
            if (requestCode == 32807) {
                if (resultCode == -1 && data != null) {
                    m36845oh(AlbumSelector.m27595e(data));
                    return;
                }
                return;
            }
            if (requestCode == 32808) {
                if (resultCode == -1 && data != null) {
                    m36742Cg(data);
                    return;
                }
                return;
            }
            if (requestCode == 65332) {
                if (resultCode == -1 && data != null) {
                    m36810bg(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
                    return;
                }
                return;
            }
            if (requestCode == 32803) {
                if (resultCode == -1 && data != null && (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                    ArrayList<Attachment> arrayList = new ArrayList<>();
                    arrayList.add(attachment);
                    m36745Dg(arrayList);
                    return;
                }
                return;
            }
            if (requestCode == 32804) {
                if (resultCode == -1 && data != null) {
                    String stringExtra2 = data.getStringExtra("_note_data_holder_id");
                    ArrayList arrayList2 = new ArrayList();
                    if (!C26117w.m106867s(stringExtra2) && (dataHolderM31229e = DataHolder.m31229e(stringExtra2, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                        arrayList2.addAll(selectNoteData);
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList<Attachment> arrayList3 = new ArrayList<>();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Parcelable parcelable = (Parcelable) it.next();
                            if (parcelable instanceof NoteInfo) {
                                arrayList3.add(C13449m.m51839b(getContext(), (NoteInfo) parcelable));
                            } else if (parcelable instanceof Note) {
                                arrayList3.add(C13449m.m51837a(getContext(), (Note) parcelable, AccountManager.m97946E().m97969F()));
                            }
                        }
                        m36745Dg(arrayList3);
                        return;
                    }
                    return;
                }
                return;
            }
            if (requestCode == 32809) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("successList")) != null && !parcelableArrayListExtra.isEmpty()) {
                    this.f31890z2.addAll(0, parcelableArrayListExtra);
                    return;
                }
                return;
            }
            super.onActivityResult(requestCode, resultCode, data);
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment, android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 != this.f30618k && v11 != this.f30620l) {
            if (v11 == this.f30574D) {
                m36762Jh();
            } else {
                super.onClick(v11);
            }
        } else {
            ChatCourseInfo chatCourseInfo = f31850L2;
            if (chatCourseInfo != null) {
                if (chatCourseInfo.getIsCourseSquare() == 1) {
                    C32300a.m131644a().m131646b().mo4595a(getContext(), new WebLink().setToolbarType(2).setTitle(f31850L2.getCoursename()).setUrl(f31850L2.getCourseSquareUrl()));
                } else if (f31850L2.isTeacher()) {
                    C12274h.m47382b(getContext(), C41243d.m166798a().m107913D(f31850L2));
                } else {
                    C12274h.m47381a(getContext(), C41243d.m166798a().m107913D(f31850L2));
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f31881q2 = null;
        m36836lh();
    }

    @Subscribe
    public void onMeetChatRoleChange(C41385d event) {
        boolean z11;
        C6335d.m22919d().m23008u().mo22935D("onMeetChatRoleChange" + event);
        if (f31854P2 && event != null && C26117w.m106852d(event.m167646a(), this.f30640v)) {
            ChatCourseInfo chatCourseInfo = f31850L2;
            if (event.m167648c() != MeetRole.ASSISTANT && event.m167648c() != MeetRole.ASS_SPECTATOR) {
                z11 = false;
            } else {
                z11 = true;
            }
            chatCourseInfo.setIsTeacher(z11);
            m35618Je();
        }
    }

    @Subscribe
    public void onStuFeedbackEvent(C32555i0 event) {
        if (!C26117w.m106852d(event.m132457b(), this.f30640v)) {
            return;
        }
        this.f31883s2 = event.m132456a();
        boolean z11 = true;
        if (event.m132458c() != 1) {
            z11 = false;
        }
        this.f31884t2 = z11;
        m36793Uh();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment
    /* renamed from: sc */
    public void mo35687sc(EMMessage message) {
        String strAction = ((EMCmdMessageBody) message.getBody()).action();
        if (C8560b.f28106i.equals(strAction)) {
            if (m35619Kc(message) && mo35620Lc()) {
                ChatMessageTip chatMessageTip = new ChatMessageTip();
                chatMessageTip.setType(2);
                chatMessageTip.setShowUserId(message.getFrom());
                chatMessageTip.setShowDefaultUserName(message.getStringAttribute("defalutName", null));
                C8717g0.m33237I0(C10011e.m38198b(message, chatMessageTip));
                m35696zd();
                return;
            }
            return;
        }
        if (C8560b.f28108j.equals(strAction)) {
            if (mo35620Lc()) {
                ChatMessageTip chatMessageTip2 = new ChatMessageTip();
                chatMessageTip2.setType(3);
                chatMessageTip2.setShowUserId(message.getFrom());
                chatMessageTip2.setShowDefaultUserName(message.getStringAttribute("defalutName", null));
                C8717g0.m33237I0(C10011e.m38198b(message, chatMessageTip2));
                m35696zd();
                return;
            }
            return;
        }
        super.mo35687sc(message);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment
    public void updateTitle() {
        m35618Je();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bh */
    public void m36811bh() {
    }
}
