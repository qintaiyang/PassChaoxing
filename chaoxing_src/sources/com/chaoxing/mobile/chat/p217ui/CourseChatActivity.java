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
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Observer;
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
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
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
import com.chaoxing.mobile.chat.util.C10011e;
import com.chaoxing.mobile.chat.util.C10033r;
import com.chaoxing.mobile.chat.viewmodel.ChattingViewModel;
import com.chaoxing.mobile.chat.widget.C10206d0;
import com.chaoxing.mobile.chat.widget.C10254v;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10883e;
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
import com.chaoxing.mobile.study.course.InterfaceC22118e;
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
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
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
import com.fort.andjni.JniLib;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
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
import p1063wv.C41243d;
import p1084xf.C41385d;
import p1156zg.C41939h;
import p514df.C32544d;
import p514df.C32546e;
import p514df.C32548f;
import p514df.C32554i;
import p514df.C32555i0;
import p514df.C32560l;
import p514df.C32565n0;
import p514df.C32586y;
import p544ef.C32810a;
import p584ft.C33154n;
import p740le.C37442g;
import p740le.C37446k;
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p878q9.C39258a;
import p899qv.C39327a;
import p921rh.C39569b;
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
public class CourseChatActivity extends ChattingActivity {

    /* renamed from: T2 */
    public static final String f31742T2 = "CourseChatActivity";

    /* renamed from: U2 */
    public static ChatCourseInfo f31743U2 = null;

    /* renamed from: V2 */
    public static final String f31744V2 = "course_user_id";

    /* renamed from: W2 */
    public static final String f31745W2 = "sp_course_slient_status_";

    /* renamed from: Y2 */
    public static boolean f31747Y2 = false;

    /* renamed from: Z2 */
    public static final String f31748Z2 = "chat_active_data";

    /* renamed from: a3 */
    public static final String f31749a3 = "sp_chat_course_task_";

    /* renamed from: b3 */
    public static final String f31750b3 = "active_data";

    /* renamed from: c3 */
    public static final String f31751c3 = "sp_course_task_";

    /* renamed from: d3 */
    public static final int f31752d3 = 32805;

    /* renamed from: e3 */
    public static final int f31753e3 = 32806;

    /* renamed from: f3 */
    public static final int f31754f3 = 32807;

    /* renamed from: g3 */
    public static final int f31755g3 = 32801;

    /* renamed from: h3 */
    public static final int f31756h3 = 32803;

    /* renamed from: i3 */
    public static final int f31757i3 = 32804;

    /* renamed from: j3 */
    public static final int f31758j3 = 32808;

    /* renamed from: k3 */
    public static final int f31759k3 = 32809;

    /* renamed from: n3 */
    public static final int f31762n3 = -1001;

    /* renamed from: A2 */
    public boolean f31763A2;

    /* renamed from: B2 */
    public long f31764B2;

    /* renamed from: D2 */
    public Clazz f31766D2;

    /* renamed from: E2 */
    public C12315i f31767E2;

    /* renamed from: F2 */
    public C8698c2 f31768F2;

    /* renamed from: H2 */
    public boolean f31770H2;

    /* renamed from: I2 */
    public ClassTaskViewModel f31771I2;

    /* renamed from: J2 */
    public Course f31772J2;

    /* renamed from: K2 */
    public Clazz f31773K2;

    /* renamed from: M2 */
    public C17300b f31775M2;

    /* renamed from: N2 */
    public CourseAuthority f31776N2;

    /* renamed from: O2 */
    public boolean f31777O2;

    /* renamed from: P2 */
    public C10254v f31778P2;

    /* renamed from: u2 */
    public C8704d2 f31782u2;

    /* renamed from: v2 */
    public ContactPersonInfo f31783v2;

    /* renamed from: w2 */
    public boolean f31784w2;

    /* renamed from: x2 */
    public boolean f31785x2;

    /* renamed from: y2 */
    public boolean f31786y2;

    /* renamed from: z2 */
    public String f31787z2;

    /* renamed from: X2 */
    public static Map<String, String> f31746X2 = new HashMap();

    /* renamed from: l3 */
    public static int f31760l3 = 0;

    /* renamed from: m3 */
    public static int f31761m3 = -100;

    /* renamed from: C2 */
    public int f31765C2 = 0;

    /* renamed from: G2 */
    public List<Course> f31769G2 = new ArrayList();

    /* renamed from: L2 */
    public List<TaskItem> f31774L2 = new ArrayList();

    /* renamed from: Q2 */
    public C21592x.a f31779Q2 = new C9496l();

    /* renamed from: R2 */
    public long f31780R2 = 0;

    /* renamed from: S2 */
    public C8162a.d f31781S2 = new C9485f0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum GroupType {
        TYPE_TEMPORARY_COURSE(0),
        TYPE_GROUP_DISCUSSION(1),
        TYPE_COURSE_GROUP(2);

        public int type;

        public static GroupType getGroupType(int type) {
            return type != 0 ? type != 1 ? TYPE_COURSE_GROUP : TYPE_GROUP_DISCUSSION : TYPE_TEMPORARY_COURSE;
        }

        GroupType(int type) {
            this.type = type;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$a */
    public class C9474a implements Observer<C32518b<DataModel<CourseInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Clazz f31788a;

        public C9474a(final Clazz val$clazz) {
            this.f31788a = val$clazz;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseInfo>> apiResponse) throws NoSuchAlgorithmException {
            Clazz clazz;
            if (apiResponse.m132376g()) {
                DataModel<CourseInfo> dataModel = apiResponse.f125855c;
                if (dataModel != null) {
                    CourseChatActivity.this.m36672pe(dataModel.getData());
                    return;
                }
                Clazz clazz2 = this.f31788a;
                if (clazz2 != null) {
                    CourseChatActivity.this.m36680se(clazz2);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d() && (clazz = this.f31788a) != null) {
                CourseChatActivity.this.m36680se(clazz);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$a0 */
    public class C9475a0 implements InterfaceC40499d<Integer> {
        public C9475a0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer code) {
            if (C26119y.m106919e0(CourseChatActivity.this)) {
                return;
            }
            if (code.intValue() == 604) {
                C6518a.m23606k(CourseChatActivity.this, "群聊人数已满，无法加入该群聊").m23623s();
                CourseChatActivity.this.finish();
                return;
            }
            if (code.intValue() == CourseChatActivity.f31761m3) {
                CourseChatActivity courseChatActivity = CourseChatActivity.this;
                courseChatActivity.mo35212X9(courseChatActivity.f30290p);
            } else {
                if (code.intValue() != -1001 || C26119y.m106919e0(CourseChatActivity.this)) {
                    return;
                }
                C6335d.m22919d().m23008u().mo22907e("CourseChatActivity", "joinChatIfNotIn-isClassGroup = " + CourseChatActivity.this.f30290p);
                C6518a.m23606k(CourseChatActivity.this, "您未加入该群聊").m23623s();
                CourseChatActivity.this.finish();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$b */
    public class C9476b implements InterfaceC24110v {
        public C9476b() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ChatCourseInfo chatCourseInfo;
            if (!CourseChatActivity.this.f31784w2 || (chatCourseInfo = CourseChatActivity.f31743U2) == null) {
                ChatCourseInfo chatCourseInfo2 = CourseChatActivity.f31743U2;
                if (chatCourseInfo2 == null || !chatCourseInfo2.isTeacher()) {
                    C12274h.m47381a(CourseChatActivity.this, C41243d.m166798a().m107913D(CourseChatActivity.f31743U2));
                    return;
                } else {
                    C12274h.m47382b(CourseChatActivity.this, C41243d.m166798a().m107913D(CourseChatActivity.f31743U2));
                    return;
                }
            }
            if (chatCourseInfo.isTeacher()) {
                Intent intent = new Intent(CourseChatActivity.this, (Class<?>) CourseAssociateActivity.class);
                intent.putExtra("fromType", 1);
                intent.putExtra("courseInfo", CourseChatActivity.f31743U2);
                CourseChatActivity.this.startActivityForResult(intent, 32809);
                return;
            }
            if (CourseChatActivity.this.f31769G2 != null && !CourseChatActivity.this.f31769G2.isEmpty()) {
                Intent intent2 = new Intent(CourseChatActivity.this, (Class<?>) CourseAssociateActivity.class);
                intent2.putExtra("fromType", 1);
                intent2.putExtra("selectType", 3);
                intent2.putExtra("courseInfo", CourseChatActivity.f31743U2);
                CourseChatActivity.this.startActivity(intent2);
                return;
            }
            Intent intent3 = new Intent(CourseChatActivity.this, (Class<?>) StudentCourseActivity.class);
            Clazz clazz = new Clazz();
            clazz.f23564id = CourseChatActivity.f31743U2.getClassid();
            clazz.chatid = CourseChatActivity.f31743U2.getChatid();
            Course course = new Course();
            ChatCourseInfo chatCourseInfo3 = CourseChatActivity.f31743U2;
            course.f23564id = chatCourseInfo3.courseid;
            course.name = chatCourseInfo3.getCoursename();
            course.imageurl = CourseChatActivity.f31743U2.getImageUrl();
            course.isMirror = CourseChatActivity.f31743U2.getIsMirror();
            course.bbsid = CourseChatActivity.f31743U2.getBbsid();
            course.teacherfactor = CourseChatActivity.f31743U2.getTeacherfactor();
            course.role = CourseChatActivity.f31743U2.getRole();
            clazz.course = course;
            intent3.putExtra("clazz", (Parcelable) clazz);
            CourseChatActivity.this.startActivity(intent3);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$b0 */
    public class C9477b0 implements InterfaceC40498c<Integer> {
        public C9477b0() {
        }

        /* renamed from: a */
        public Integer m36701a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8717g0.m33312u0(CourseChatActivity.this.getApplicationContext()).m33358b1(CourseChatActivity.this.f30290p)) {
                int unused = CourseChatActivity.f31761m3 = 0;
            } else {
                C6335d.m22919d().m23008u().mo22907e("CourseChatActivity", "-----------------error----------" + CourseChatActivity.this.f30290p);
                try {
                    if (CourseChatActivity.this.f31784w2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return -1001;
                    }
                    EMClient.getInstance().groupManager().joinGroup(CourseChatActivity.this.f30290p);
                } catch (HyphenateException e11) {
                    C6335d.m22919d().m23008u().mo22903b("CourseChatActivity", "joinChatIfNotIn", e11);
                    Integer numValueOf = Integer.valueOf(e11.getErrorCode());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return numValueOf;
                }
            }
            Integer numValueOf2 = Integer.valueOf(CourseChatActivity.f31761m3);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM36701a = m36701a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM36701a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$c */
    public class C9478c implements C10254v.f {
        public C9478c() {
        }

        @Override // com.chaoxing.mobile.chat.widget.C10254v.f
        /* renamed from: a */
        public void mo36506a() {
            CourseChatActivity.this.m36673pf();
        }

        @Override // com.chaoxing.mobile.chat.widget.C10254v.f
        /* renamed from: b */
        public void mo36507b(TaskItem item) {
            CourseChatActivity.this.m36600Bd(item);
        }

        @Override // com.chaoxing.mobile.chat.widget.C10254v.f
        /* renamed from: c */
        public void mo36508c() {
            CourseChatActivity.this.m36623Ne();
        }

        @Override // com.chaoxing.mobile.chat.widget.C10254v.f
        public void onDismiss() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$c0 */
    public class C9479c0 extends C26058b {
        public C9479c0() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null) {
                return;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                C8717g0.m33237I0(CourseChatActivity.this.m36640Yd("course_user_id", (Attachment) it.next()));
            }
            CourseChatActivity.this.f30255Y.m32692h1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$d */
    public class C9480d implements Observer<CourseAuthority> {
        public C9480d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority authoritie) {
            CourseChatActivity.this.f31776N2 = authoritie;
            CourseChatActivity.this.f31771I2.m51064z(CourseChatActivity.this.f31776N2);
            if (CourseChatActivity.this.f31778P2 != null && CourseChatActivity.this.f31778P2.m39199f()) {
                CourseChatActivity.this.m36673pf();
                return;
            }
            List listM36652ee = CourseChatActivity.this.m36652ee(false);
            CourseChatActivity.this.f31774L2.clear();
            CourseChatActivity.this.f31774L2.addAll(listM36652ee);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$d0 */
    public class C9481d0 implements InterfaceC39534f<String> {
        public C9481d0() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (response.m160417g()) {
                CourseChatActivity.this.m36677re(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$e */
    public class C9482e implements InterfaceC22118e {
        public C9482e() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseChatActivity.this.m36603Ce();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$e0 */
    public class C9483e0 implements ScreenCastController.InterfaceC24791e {

        /* renamed from: a */
        public final /* synthetic */ ClassCastScreenManager f31798a;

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

        public C9483e0(final ClassCastScreenManager val$manager) {
            this.f31798a = val$manager;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: d */
        public void mo25894d(int clickMode) {
            C40349c.m163836b().m163841g(0);
            ClassCastScreenManager classCastScreenManager = this.f31798a;
            CourseChatActivity courseChatActivity = CourseChatActivity.this;
            classCastScreenManager.m101136t(1, courseChatActivity.f30290p, courseChatActivity.f31780R2, CourseChatActivity.this.f31764B2, 0, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: e */
        public void mo25895e(int clickMode) {
            C40349c.m163836b().m163841g(0);
            ClassCastScreenManager classCastScreenManager = this.f31798a;
            CourseChatActivity courseChatActivity = CourseChatActivity.this;
            classCastScreenManager.m101136t(1, courseChatActivity.f30290p, courseChatActivity.f31780R2, CourseChatActivity.this.f31764B2, 1, clickMode);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastController.InterfaceC24791e
        /* renamed from: t */
        public void mo25896t() {
            C40349c.m163836b().m163841g(0);
            ClassCastScreenManager classCastScreenManager = this.f31798a;
            CourseChatActivity courseChatActivity = CourseChatActivity.this;
            classCastScreenManager.m101136t(1, courseChatActivity.f30290p, courseChatActivity.f31780R2, CourseChatActivity.this.f31764B2, -1, 2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$f */
    public class C9484f implements C12262a.a {
        public C9484f() {
        }

        @Override // com.chaoxing.mobile.fanya.C12262a.a
        /* renamed from: a */
        public void mo36509a(List<ClassTask> chooseList) {
            CourseChatActivity.this.m36641Ye(chooseList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$f0 */
    public class C9485f0 implements C8162a.d {
        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean visible, int i11) {
            if (visible) {
                CourseChatActivity.this.f30267d1.setVisibility(8);
            } else {
                CourseChatActivity.this.f30267d1.setVisibility(0);
            }
            return false;
        }

        public C9485f0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$g */
    public class C9486g implements Observer<C32518b<CourseBaseResponse>> {
        public C9486g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseChatActivity.this.f30308y.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseChatActivity.this.f30308y.setVisibility(8);
                if (apiResponse.f125855c.getResult() == 1) {
                    EventBus.getDefault().post(new C32548f(0));
                    C6518a.m23606k(CourseChatActivity.this, apiResponse.f125855c.getMsg()).m23623s();
                    return;
                } else {
                    C6518a.m23606k(CourseChatActivity.this, apiResponse.f125855c.getErrorMsg()).m23623s();
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                CourseChatActivity.this.f30308y.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$g0 */
    public class ViewOnClickListenerC9487g0 implements View.OnClickListener {
        public ViewOnClickListenerC9487g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseChatActivity.this.m36682ta();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$h */
    public class C9488h extends AbstractC33340c<CourseBaseResponse> {
        public C9488h() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$h0 */
    public class C9489h0 implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ int[] f31805a;

        /* renamed from: b */
        public final /* synthetic */ String f31806b;

        public C9489h0(final int[] val$errorCode, final String val$groupId) {
            this.f31805a = val$errorCode;
            this.f31806b = val$groupId;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            if (C26119y.m106919e0(CourseChatActivity.this)) {
                return;
            }
            CourseChatActivity.this.mo35270lc(emGroup);
            if (emGroup != null) {
                CourseChatActivity.this.m35192Sb();
                return;
            }
            int i11 = this.f31805a[0];
            if (i11 == 606 || i11 == 602 || i11 == 600) {
                if (i11 == 602) {
                    CourseChatActivity.this.m36692we();
                    return;
                }
                C6518a.m23606k(CourseChatActivity.this, "群聊已解散").m23623s();
                C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "deleteConversation loadGroupDetail");
                EMClient.getInstance().chatManager().deleteConversation(this.f31806b, true);
                C15932u c15932u = new C15932u();
                CourseChatActivity courseChatActivity = CourseChatActivity.this;
                c15932u.m61548p(courseChatActivity, courseChatActivity.f30290p);
                CourseChatActivity.this.finish();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$i */
    public class C9490i implements Observer<C32518b<DataModel<CourseBottomPanel>>> {
        public C9490i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseBottomPanel>> response) {
            if (!response.m132375f()) {
                if (response.m132376g()) {
                    CourseChatActivity.this.f30308y.setVisibility(8);
                    if (response.f125855c.getResult() == 1) {
                        CourseChatActivity.this.m36684te(response.f125855c.getData());
                        return;
                    } else {
                        CourseChatActivity.this.m36657gf();
                        return;
                    }
                }
                if (response.m132373d()) {
                    CourseChatActivity.this.f30308y.setVisibility(8);
                    CourseChatActivity.this.m36657gf();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$i0 */
    public class C9491i0 implements InterfaceC40498c<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ String f31809a;

        /* renamed from: b */
        public final /* synthetic */ int[] f31810b;

        public C9491i0(final String val$groupId, final int[] val$errorCode) {
            this.f31809a = val$groupId;
            this.f31810b = val$errorCode;
        }

        /* renamed from: a */
        public EMGroup m36707a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMGroup eMGroupM33300o0 = C8717g0.m33300o0(this.f31809a);
                C8717g0.m33259Y(eMGroupM33300o0);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return eMGroupM33300o0;
            } catch (HyphenateException unused) {
                try {
                    EMGroup groupFromServer = EMClient.getInstance().groupManager().getGroupFromServer(this.f31809a, false);
                    C8717g0.m33259Y(groupFromServer);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return groupFromServer;
                } catch (HyphenateException e11) {
                    C6335d.m22919d().m23008u().mo22903b("CourseChatActivity", "loadGroupDetail error=", e11);
                    this.f31810b[0] = e11.getErrorCode();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM36707a = m36707a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM36707a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$j */
    public class C9492j implements Observer<List<Object>> {
        public C9492j() {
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
            CourseChatActivity.this.m36679sd(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$j0 */
    public class C9493j0 implements InterfaceC0113c {

        /* renamed from: a */
        public final /* synthetic */ boolean f31813a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$j0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C9493j0 c9493j0 = C9493j0.this;
                CourseChatActivity courseChatActivity = CourseChatActivity.this;
                if (courseChatActivity.f31786y2) {
                    courseChatActivity.m36622Me(c9493j0.f31813a);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9493j0(final boolean val$silent) {
            this.f31813a = val$silent;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().mo22935D("muteGroutChat onFailed msg = " + msg);
            C6518a.m23606k(CourseChatActivity.this, msg).m23623s();
        }

        @Override // p010a9.InterfaceC0113c
        public void onSuccess(Object data) {
            C6335d.m22919d().mo22935D("muteGroutChat onSuccess data = " + data);
            if ((data instanceof Boolean) && ((Boolean) data).booleanValue()) {
                CourseChatActivity.this.f30234H.postDelayed(new a(), 100L);
                EventBus.getDefault().post(new C32544d(CourseChatActivity.this.f30288o.m693e(), this.f31813a));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$k */
    public class C9494k implements InterfaceC40499d<ChatCourseInfo> {

        /* renamed from: a */
        public final /* synthetic */ C0139f f31815a;

        public C9494k(final C0139f val$emGroup) {
            this.f31815a = val$emGroup;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ChatCourseInfo info) {
            CourseChatActivity.f31743U2 = info;
            if (info != null && info.getIsMirror() == 1) {
                C8528c.m32295b();
            }
            if (info != null) {
                C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", CourseChatActivity.this.f30290p + " =getCourseInfo chatCourseInfo = " + info.getChatid() + " = " + info.getCourseid() + "= " + info.getClassid());
            }
            C0139f c0139f = this.f31815a;
            if (c0139f != null) {
                CourseChatActivity.this.mo35270lc(c0139f.m692d());
            }
            CourseChatActivity.this.initData();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$k0 */
    public class DialogInterfaceOnClickListenerC9495k0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9495k0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseChatActivity.this.m36609Fe(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$l */
    public class C9496l implements C21592x.a {
        public C9496l() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> listSelected) {
            CourseChatActivity.this.m36679sd(listSelected);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$l0 */
    public class C9497l0 implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ boolean f31819a;

        public C9497l0(final boolean val$slient) {
            this.f31819a = val$slient;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            CourseChatActivity.this.m36642Zd(emGroup, this.f31819a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$m */
    public class C9498m implements C13188j0.a {
        public C9498m() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13188j0.a
        /* renamed from: a */
        public void mo26205a(Course course, ArrayList<Knowledge> chapterList) {
            CourseChatActivity courseChatActivity = CourseChatActivity.this;
            courseChatActivity.m36676rd(courseChatActivity.f31772J2.f23564id, CourseChatActivity.this.f31773K2.f23564id, course, chapterList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$m0 */
    public class C9499m0 implements InterfaceC40498c<EMGroup> {
        public C9499m0() {
        }

        /* renamed from: a */
        public EMGroup m36711a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMGroup eMGroupM33300o0 = C8717g0.m33300o0(CourseChatActivity.this.f30288o.m693e());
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
            EMGroup eMGroupM36711a = m36711a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM36711a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$n */
    public class C9500n implements Observer<C32518b<Result>> {
        public C9500n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                CourseChatActivity.this.f30308y.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                CourseChatActivity.this.f30308y.setVisibility(8);
                CourseChatActivity.this.m36670oe(response);
            } else if (response.m132373d()) {
                CourseChatActivity.this.f30308y.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$n0 */
    public class C9501n0 extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31824a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31825b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$n0$a */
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
                C9501n0 c9501n0 = C9501n0.this;
                CourseChatActivity courseChatActivity = CourseChatActivity.this;
                if (courseChatActivity.f31786y2) {
                    courseChatActivity.m36622Me(c9501n0.f31825b);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9501n0(final EMGroup val$emGroup, final boolean val$slient) {
            this.f31824a = val$emGroup;
            this.f31825b = val$slient;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (((Boolean) obj).booleanValue()) {
                C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", this.f31824a.getGroupId() + "sendCmdMessage13=" + this.f31825b);
                EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
                eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
                eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28096d));
                eMMessageCreateSendMessage.setTo(this.f31824a.getGroupId());
                eMMessageCreateSendMessage.setAttribute(NotificationCompat.GROUP_KEY_SILENT, this.f31825b ? 1 : 0);
                CourseChatActivity.this.f30234H.postDelayed(new a(eMMessageCreateSendMessage), 100L);
                EventBus.getDefault().post(new C32544d(this.f31824a.getGroupId(), this.f31825b));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$o */
    public class C9502o implements Observer<Course> {
        public C9502o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                course.isMirror = CourseChatActivity.this.f31772J2.isMirror;
                course.fid = CourseChatActivity.this.f31772J2.fid;
                CourseChatActivity.this.f31772J2 = course;
            }
            CourseChatActivity.this.m36625Pe();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$o0 */
    public class DialogInterfaceOnClickListenerC9503o0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9503o0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseChatActivity courseChatActivity = CourseChatActivity.this;
            courseChatActivity.m36642Zd(courseChatActivity.f30288o.m692d(), false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$p */
    public class C9504p implements C6930c.a {
        public C9504p() {
        }

        @Override // com.chaoxing.fanya.aphone.C6930c.a
        /* renamed from: a */
        public void mo25616a(List<Resource> chooseList) {
            CourseChatActivity.this.m36679sd(chooseList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$p0 */
    public class C9505p0 extends C2815a<List<Resource>> {
        public C9505p0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$q */
    public class DialogInterfaceOnClickListenerC9506q implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9506q() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseChatActivity.this.m36645af();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$q0 */
    public class C9507q0 implements Observer<C32518b<Result<List<CourseData>>>> {
        public C9507q0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<List<CourseData>>> response) {
            Result<List<CourseData>> result;
            if (response.m132376g() && (result = response.f125855c) != null && result.getResult() == 1) {
                CourseChatActivity.this.f31769G2.clear();
                CourseChatActivity.f31746X2.clear();
                List<CourseData> data = result.getData();
                if (!C33960f.m137131g(data)) {
                    for (CourseData courseData : data) {
                        if (courseData.getIsMain() != 1) {
                            Course course = new Course();
                            course.f23564id = courseData.getCourseid();
                            course.name = courseData.getCourseName();
                            course.teacherfactor = courseData.getCreaterName();
                            course.imageurl = courseData.getImageurl();
                            CourseChatActivity.this.f31769G2.add(course);
                            CourseChatActivity.f31746X2.put(course.f23564id, courseData.getClazzid());
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$r */
    public class C9508r implements Observer<C32518b<Result>> {
        public C9508r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseChatActivity.this.f30308y.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseChatActivity.this.f30308y.setVisibility(8);
                Result result = apiResponse.f125855c;
                if (result != null) {
                    CourseChatActivity.this.m36687ue(result);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CourseChatActivity.this.f30308y.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$r0 */
    public class C9509r0 implements Observer<C32518b<Result<List<CourseData>>>> {
        public C9509r0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<List<CourseData>>> response) {
            Result<List<CourseData>> result;
            if (response.m132376g() && (result = response.f125855c) != null && result.getResult() == 1) {
                CourseChatActivity.this.f31769G2.clear();
                CourseChatActivity.f31746X2.clear();
                List<CourseData> data = result.getData();
                if (!C33960f.m137131g(data)) {
                    for (CourseData courseData : data) {
                        if (courseData.getIsMain() != 1) {
                            Course course = new Course();
                            course.f23564id = courseData.getCourseid();
                            course.name = courseData.getCourseName();
                            course.teacherfactor = courseData.getCreaterName();
                            course.imageurl = courseData.getImageurl();
                            CourseChatActivity.this.f31769G2.add(course);
                            CourseChatActivity.f31746X2.put(course.f23564id, courseData.getClazzid());
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$s */
    public class C9510s extends AbstractC33340c<Result> {
        public C9510s() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return CourseChatActivity.this.m36633Ue(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$s0 */
    public class C9511s0 implements Observer<C32518b<String>> {
        public C9511s0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            if (apiResponse.m132376g()) {
                CourseChatActivity.this.m36635Ve(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CourseChatActivity.this.m36648cf();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$t */
    public class C9512t implements Observer<C32518b<Result>> {
        public C9512t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseChatActivity.this.f30308y.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseChatActivity.this.f30308y.setVisibility(8);
                Result result = apiResponse.f125855c;
                if (result != null) {
                    CourseChatActivity.this.m36674qe(result);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CourseChatActivity.this.f30308y.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$t0 */
    public class RunnableC9513t0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9513t0() {
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchAlgorithmException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (CourseChatActivity.f31743U2.isTeacher()) {
                CourseChatActivity.this.m36696ye();
            } else {
                CourseChatActivity.this.m36694xe();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$u */
    public class C9514u extends AbstractC33340c<Result> {
        public C9514u() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return CourseChatActivity.this.m36633Ue(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$u0 */
    public class C9515u0 implements C10206d0.c {

        /* renamed from: a */
        public final /* synthetic */ C6934g f31839a;

        public C9515u0(final C6934g val$moocManager) {
            this.f31839a = val$moocManager;
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: a */
        public void mo36721a() {
            ChatCourseInfo chatCourseInfo = CourseChatActivity.f31743U2;
            if (chatCourseInfo == null) {
                return;
            }
            if (chatCourseInfo.isTeacher()) {
                C12274h.m47382b(CourseChatActivity.this, C41243d.m166798a().m107913D(CourseChatActivity.f31743U2));
            } else {
                C12274h.m47381a(CourseChatActivity.this, C41243d.m166798a().m107913D(CourseChatActivity.f31743U2));
            }
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: c */
        public void mo36723c() {
            ChatCourseInfo chatCourseInfo = CourseChatActivity.f31743U2;
            if (chatCourseInfo == null) {
                return;
            }
            if (chatCourseInfo.isTeacher()) {
                this.f31839a.m25674q(CourseChatActivity.this, "已发放", 2, String.format(C40492a.m164682L2(), CourseChatActivity.f31743U2.getCourseid()));
            } else {
                this.f31839a.m25674q(CourseChatActivity.this, "作业", 2, String.format(C40492a.m164767f2(), CourseChatActivity.f31743U2.getCourseid(), CourseChatActivity.f31743U2.getClassid()));
            }
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: e */
        public void mo36725e() {
            this.f31839a.m25674q(CourseChatActivity.this, CourseChatActivity.this.getString(C8207R.string.topiclist_item_material), 2, C40492a.m164742a2(CourseChatActivity.f31743U2.getCourseid(), CourseChatActivity.f31743U2.getClassid()));
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: f */
        public void mo36726f() {
            Intent intent = new Intent(CourseChatActivity.this, (Class<?>) CourseDetailFragment.class);
            intent.putExtra("courseInfo", CourseChatActivity.f31743U2);
            intent.putExtra("clazz", (Parcelable) CourseChatActivity.this.f31766D2);
            CourseChatActivity.this.startFragmentForResult(intent, 65316);
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: g */
        public void mo36727g() {
            Intent intent = new Intent(CourseChatActivity.this, (Class<?>) NoticeListActivity.class);
            intent.putExtra("courseId", CourseChatActivity.f31743U2.getCourseid());
            CourseChatActivity.this.startActivity(intent);
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: h */
        public void mo36728h() {
            if (CourseChatActivity.f31743U2 == null) {
                return;
            }
            Course course = new Course();
            course.f23564id = CourseChatActivity.f31743U2.getCourseid();
            course.teacherfactor = CourseChatActivity.f31743U2.getTeacherfactor();
            course.name = CourseChatActivity.f31743U2.getCoursename();
            course.imageurl = CourseChatActivity.f31743U2.getImageUrl();
            course.classscore = CourseChatActivity.f31743U2.getClassscore();
            Clazz clazz = new Clazz();
            clazz.f23564id = CourseChatActivity.f31743U2.getClassid();
            clazz.bbsid = CourseChatActivity.f31743U2.getBbsid();
            clazz.chatid = CourseChatActivity.f31743U2.getChatid();
            ArrayList arrayList = new ArrayList();
            arrayList.add(clazz);
            CourseChatActivity.this.startActivity(C14125v.m54290e(CourseChatActivity.this, null, CourseChatActivity.f31743U2.getBbsid(), null, course, 0, 0, arrayList));
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: i */
        public void mo36729i() {
            ChatCourseInfo chatCourseInfo = CourseChatActivity.f31743U2;
            if (chatCourseInfo == null) {
                return;
            }
            if (chatCourseInfo.isTeacher()) {
                this.f31839a.m25674q(CourseChatActivity.this, "已发放", 2, String.format(C40492a.m164674J2(), CourseChatActivity.f31743U2.getCourseid()));
            } else {
                this.f31839a.m25674q(CourseChatActivity.this, CourseChatActivity.this.getString(C8207R.string.course_exam), 2, String.format(C40492a.m164762e2(), CourseChatActivity.f31743U2.getCourseid(), CourseChatActivity.f31743U2.getClassid()));
            }
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: j */
        public void mo36730j() {
            Intent intent = new Intent(CourseChatActivity.this, (Class<?>) ImGroupMemberFragment.class);
            intent.putExtra(C10883e.f36843a, C10883e.f36873p);
            intent.putExtra("imGroupId", CourseChatActivity.this.f30290p);
            intent.putExtra("courseInfo", CourseChatActivity.f31743U2);
            CourseChatActivity.this.startFragment(intent);
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: b */
        public void mo36722b() {
            this.f31839a.m25674q(CourseChatActivity.this, "答疑", 2, String.format(C40492a.m164757d2(), CourseChatActivity.f31743U2.getCourseid()));
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: d */
        public void mo36724d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$v */
    public class C9516v implements InterfaceC40498c<ChatCourseInfo> {

        /* renamed from: a */
        public final /* synthetic */ String f31841a;

        /* renamed from: b */
        public final /* synthetic */ C0139f f31842b;

        public C9516v(final String val$conversationInfoID, final C0139f val$emGroup) {
            this.f31841a = val$conversationInfoID;
            this.f31842b = val$emGroup;
        }

        /* renamed from: a */
        public ChatCourseInfo m36731a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatCourseInfo chatCourseInfoM32999h = CourseChatActivity.this.f31768F2.m32999h(this.f31841a);
            if (chatCourseInfoM32999h == null) {
                chatCourseInfoM32999h = C8768q1.m33733O0(CourseChatActivity.this).m33913y0(this.f31842b);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return chatCourseInfoM32999h;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ChatCourseInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatCourseInfo chatCourseInfoM36731a = m36731a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return chatCourseInfoM36731a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$v0 */
    public class C9517v0 implements Observer<Clazz> {
        public C9517v0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Clazz clazz) throws NoSuchAlgorithmException {
            int i11;
            if (clazz == null) {
                C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "loadClazzInfo null");
                CourseChatActivity.this.m36698ze(null);
                return;
            }
            CourseChatActivity courseChatActivity = CourseChatActivity.this;
            if (courseChatActivity.f31784w2 && courseChatActivity.f30288o != null) {
                String uid = AccountManager.m97946E().m97969F().getUid();
                boolean z11 = false;
                boolean z12 = C26117w.m106852d(CourseChatActivity.this.f30288o.m698j(), uid) || C8717g0.m33261Z0(CourseChatActivity.this.f30288o.m692d(), uid);
                Course course = clazz.course;
                if (course != null && ((i11 = course.role) == 1 || i11 == 2 || i11 == 3)) {
                    z11 = true;
                }
                if (z12 != z11) {
                    C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "onChanged loadClazzFromServer");
                    CourseChatActivity.this.m36698ze(clazz);
                    return;
                }
            }
            CourseChatActivity.this.m36680se(clazz);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$w */
    public class C9518w implements Observer<C32518b<Result>> {
        public C9518w() {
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
                            CourseChatActivity.f31743U2.setIsTeacher(true);
                            CourseChatActivity.this.m36659hf(2);
                            CourseChatActivity.this.m36614Ie();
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
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$w0 */
    public class C9519w0 implements DataLoader.OnCompleteListener {
        public C9519w0() {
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
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$x */
    public class C9520x extends AbstractC33340c<Result> {
        public C9520x() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return CourseChatActivity.this.m36637We(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$y */
    public class C9521y extends C2815a<List<Course>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.CourseChatActivity$z */
    public class DialogInterfaceOnClickListenerC9522z implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9522z() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseChatActivity.this.m36644ae();
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: X9 */
    public void mo35212X9(final String groupId) {
        int[] iArr = {0};
        C40496a.m164887c().m31224b(new C9491i0(groupId, iArr), this.f30246S).mo31205b(new C9489h0(iArr, groupId));
    }

    /* renamed from: bf */
    public final void m36647bf(boolean showSilent) {
        if (showSilent) {
            this.f30304w.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
            this.f30304w.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f30304w.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.j2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CourseChatActivity.m36592uc(this.f33119a, view);
                }
            });
        } else {
            this.f30304w.setText("");
            this.f30304w.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.toolbar_menu, 0);
            this.f30304w.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.k2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CourseChatActivity.m36590sc(this.f33146a, view);
                }
            });
        }
    }

    /* renamed from: gf */
    public final void m36657gf() {
        List<TaskItem> listM36652ee = m36652ee(true);
        this.f31774L2.clear();
        this.f31774L2.addAll(listM36652ee);
        m36650df();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: j8 */
    public void mo32488j8(String userId) {
        Intent intentM101055b = C24702w.m101055b(this, null, userId);
        if (!this.f30263c) {
            intentM101055b.putExtra(C10883e.f36843a, C10883e.f36859i);
        }
        if (this.f30263c && this.f30288o != null) {
            intentM101055b.putExtra("extroInfo", m36651e9());
        }
        intentM101055b.putExtra(C10883e.f36845b, C10883e.f36854f0);
        intentM101055b.putExtra("clazzData", f31743U2);
        startActivity(intentM101055b);
    }

    @Subscribe
    public void onClickCreateClassActiveEvent(C32554i event) {
        this.f30303v1 = false;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(CourseChatActivity.class, this, savedInstanceState, 14);
    }

    /* renamed from: pf */
    public final void m36673pf() {
        List<TaskItem> listM36652ee = m36652ee(false);
        this.f31774L2.clear();
        this.f31774L2.addAll(listM36652ee);
        this.f31778P2.m39205l(this.f31774L2);
    }

    /* renamed from: uf */
    public final void m36688uf(TaskItem item) {
        File directory = C39258a.m159705g(this, "image", new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(9 - f31760l3);
        c13697b.m52642q(true);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        JCameraActivity.m58700j6(this, c13697b.m52626a(), 32805);
    }

    /* renamed from: we */
    public final synchronized void m36692we() {
        if (this.f30245R != C10883e.f36873p) {
            return;
        }
        C40496a.m164887c().m31224b(new C9477b0(), this.f30246S).mo31205b(new C9475a0());
    }

    /* renamed from: Id */
    private void m36546Id() {
        Intent intent = new Intent(this, (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f31766D2.course);
        bundle.putParcelable("curClazz", this.f31766D2);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: Nd */
    private void m36552Nd() {
        if (f31743U2 == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164816p1 = C40492a.m164816p1();
        ChatCourseInfo chatCourseInfo = f31743U2;
        webViewerParams.setUrl(String.format(strM164816p1, chatCourseInfo.courseid, chatCourseInfo.classid, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 1, 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Od */
    private void m36554Od() {
        if (f31743U2 == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164685M1 = C40492a.m164685M1();
        ChatCourseInfo chatCourseInfo = f31743U2;
        webViewerParams.setUrl(String.format(strM164685M1, chatCourseInfo.courseid, chatCourseInfo.classid, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Pd */
    private void m36556Pd() {
        if (f31743U2 == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164821q1 = C40492a.m164821q1();
        ChatCourseInfo chatCourseInfo = f31743U2;
        webViewerParams.setUrl(String.format(strM164821q1, chatCourseInfo.courseid, chatCourseInfo.classid, AccountManager.m97946E().m97969F().getPuid(), 1, 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Td */
    private void m36561Td() {
        if (f31743U2 == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164836t1 = C40492a.m164836t1();
        ChatCourseInfo chatCourseInfo = f31743U2;
        webViewerParams.setUrl(String.format(strM164836t1, chatCourseInfo.courseid, chatCourseInfo.classid));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Te */
    public static Clazz m36562Te(String ss2) {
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
                if (jSONObjectOptJSONObject != null && (list = (List) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optString("data"), new C9521y().m2969g())) != null && list.size() > 0) {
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

    /* renamed from: ce */
    private Attachment m36573ce() {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(53);
        AttCourseDiscuss attCourseDiscuss = new AttCourseDiscuss();
        attCourseDiscuss.setBbsId(this.f31772J2.bbsid);
        attCourseDiscuss.setClassId(this.f31773K2.f23564id);
        attCourseDiscuss.setCourseId(this.f31772J2.f23564id);
        attCourseDiscuss.setTitle(getResources().getString(C8207R.string.course_task_discuss));
        attCourseDiscuss.setCreatorId(this.f31772J2.createrid);
        attCourseDiscuss.setCreatorName(this.f31772J2.creator);
        attCourseDiscuss.setCreateTime(System.currentTimeMillis());
        attachment.setAtt_course_discuss(attCourseDiscuss);
        return attachment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        ContactPersonInfo contactPersonInfo = this.f31783v2;
        if (contactPersonInfo != null) {
            ChatCourseInfo chatCourseInfo = f31743U2;
            contactPersonInfo.setPic(chatCourseInfo == null ? "" : chatCourseInfo.getImageUrl());
            ContactPersonInfo contactPersonInfo2 = this.f31783v2;
            ChatCourseInfo chatCourseInfo2 = f31743U2;
            contactPersonInfo2.setName(chatCourseInfo2 != null ? chatCourseInfo2.getCoursename() : "");
        }
        if (f31743U2 != null) {
            this.f30271f1.setVisibility(0);
            this.f30273g1.setVisibility(8);
            if (this.f31784w2 || this.f31786y2) {
                this.f30268e.setText(C8717g0.m33258X0(this.f30288o) ? f31743U2.getCoursename() : this.f30288o.m694f());
            } else if (this.f31785x2 && f31743U2.isTeacher()) {
                this.f30271f1.setVisibility(8);
                this.f30273g1.setVisibility(0);
                this.f30275h1.setText(f31743U2.getCoursename());
                this.f30277i1.setText(f31743U2.getClazzName());
            } else {
                this.f30268e.setText(f31743U2.getCoursename());
            }
            m36690ve();
        }
        this.f30304w.setOnClickListener(new ViewOnClickListenerC9487g0());
        m36643Ze();
        m36648cf();
        m36599Ae();
        m36692we();
        m36686ud();
    }

    /* renamed from: kf */
    private void m36582kf(View v11) {
        C10206d0 c10206d0 = new C10206d0();
        c10206d0.m38962d(new C9515u0(C6934g.m25647g()));
        PopupWindow popupWindowM38961c = c10206d0.m38961c(this, 2);
        popupWindowM38961c.showAtLocation(v11, 53, (int) C6514d.m23592a(this, 8.0f), (int) C6514d.m23592a(this, 64.0f));
        C6778g.m24682d().m24684b(popupWindowM38961c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: rc */
    public static /* synthetic */ void m36589rc(C32518b c32518b) {
        if (c32518b == null || c32518b.f125855c == 0) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "syncChatGroupAdmin result = " + ((TData) c32518b.f125855c).getResult() + ";errorMsg =" + ((TData) c32518b.f125855c).getErrorMsg() + ";msg =" + ((TData) c32518b.f125855c).getMsg());
    }

    /* renamed from: Ad */
    public final void m36598Ad(TaskItem item) {
        Intent intentM84925xa = ResourceSelectorFragment.m84925xa(this, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false);
        if (intentM84925xa != null) {
            startActivityForResult(intentM84925xa, 32801);
        }
        C21592x.m85366d().m85374i(this.f31779Q2);
    }

    /* renamed from: Ae */
    public final void m36599Ae() {
        ChatCourseInfo chatCourseInfo = f31743U2;
        if (chatCourseInfo == null || C26117w.m106867s(chatCourseInfo.getClassid())) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "loadClazzInfo");
        C11559b.m44301l(this).m44306j(f31743U2.getClassid()).observe(this, new C9517v0());
    }

    /* renamed from: Be */
    public final void m36601Be() {
        ChatCourseInfo chatCourseInfo = f31743U2;
        if (chatCourseInfo == null) {
            return;
        }
        if (chatCourseInfo.isTeacher()) {
            m36614Ie();
        } else {
            ((InterfaceC37478d) C32535s.m132429a().m135176k(new C9520x()).m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C21883s.m86819P2(this, f31743U2.classid)).observe(this, new C9518w());
        }
    }

    /* renamed from: Cd */
    public final void m36602Cd(TaskItem item) {
        Course course = this.f31772J2;
        C6930c.m25608c(this, "0", course.f23564id, course.name, true, "资料", 0, 36865, false, FolderChildListActivity.f22484B, course.isMirror, new C9504p());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: D4 */
    public C9922m mo29751D4() {
        return new C9922m(PageType.COURSE_CHAT_ACTIVITY, f31743U2);
    }

    /* renamed from: De */
    public final void m36605De() {
        C9490i c9490i = new C9490i();
        ChatCourseInfo chatCourseInfo = f31743U2;
        if (chatCourseInfo == null) {
            return;
        }
        if (!this.f31784w2) {
            this.f31771I2.m51058t(chatCourseInfo.courseid, chatCourseInfo.classid).observe(this, c9490i);
            return;
        }
        String str = this.f31769G2.size() > 0 ? "1" : "0";
        C12310d c12310d = new C12310d(this);
        ChatCourseInfo chatCourseInfo2 = f31743U2;
        c12310d.m47531i(chatCourseInfo2.courseid, chatCourseInfo2.classid, str).observe(this, c9490i);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: E9 */
    public void mo35129E9() {
        this.f30232F.f34652a.setVisibility(8);
    }

    /* renamed from: Ed */
    public final void m36606Ed(TaskItem item) {
        startActivityForResult(new Intent(this, (Class<?>) NoteLinkerActivity.class), 32808);
    }

    /* renamed from: Ee */
    public final void m36607Ee() {
        if (f31743U2 == null) {
            return;
        }
        if ((this.f31784w2 || this.f31785x2) && !this.f31777O2) {
            this.f31777O2 = true;
            ((InterfaceC37478d) C32535s.m132431c(InterfaceC37478d.f138362a).m160426g(InterfaceC37478d.class)).m154157k1(f31743U2.getClassid()).observe(this, new C9511s0());
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: F1 */
    public void mo29754F1(int operation) throws NoSuchAlgorithmException {
        if (operation == C8207R.string.attach_sign_in) {
            m36556Pd();
            return;
        }
        if (operation == C8207R.string.attach_vote) {
            m36561Td();
            return;
        }
        if (operation == C8207R.string.attach_discuss_mission) {
            m36546Id();
            return;
        }
        if (operation == C8207R.string.course_task_work) {
            m36628Rd();
            return;
        }
        if (operation == C8207R.string.attach_sel_person) {
            m36554Od();
            return;
        }
        if (operation == C8207R.string.attach_preemptive_answer) {
            m36621Md();
            return;
        }
        if (operation == C8207R.string.attach_vote_question) {
            m36552Nd();
            return;
        }
        if (operation == C8207R.string.attach_grade) {
            m36617Kd();
            return;
        }
        if (operation == C8207R.string.attach_missions) {
            m36626Qd();
            return;
        }
        if (operation == C8207R.string.course_exam) {
            m36615Jd();
            return;
        }
        if (operation == C8207R.string.attach_test_mission) {
            m36630Sd();
            return;
        }
        if (operation == C8207R.string.btn_text_write) {
            m36632Ud();
            return;
        }
        if (operation == C8207R.string.course_task_active) {
            m36639Xe();
            return;
        }
        if (operation == C8207R.string.course_homework) {
            m36619Ld();
        } else if (operation == C8207R.string.btn_text_check_in) {
            m36612Hd();
        } else {
            super.mo29754F1(operation);
        }
    }

    /* renamed from: Fd */
    public final void m36608Fd() {
        String str;
        ChatCourseInfo chatCourseInfo = f31743U2;
        if (chatCourseInfo == null) {
            return;
        }
        if (chatCourseInfo.isTeacher()) {
            ChatCourseInfo chatCourseInfo2 = f31743U2;
            str = String.format("https://mobilelearn.chaoxing.com/widget/active/teaActiveView?DB_STRATEGY=COURSEID&STRATEGY_PARA=courseId&courseId=%s&classId=%s", chatCourseInfo2.courseid, chatCourseInfo2.classid);
        } else {
            ChatCourseInfo chatCourseInfo3 = f31743U2;
            str = String.format("https://mobilelearn.chaoxing.com/widget/active/stuActiveView?DB_STRATEGY=COURSEID&STRATEGY_PARA=courseId&courseId=%s&classId=%s", chatCourseInfo3.courseid, chatCourseInfo3.classid);
        }
        C22674c.m90871b(this, "活动", str);
    }

    /* renamed from: Fe */
    public final void m36609Fe(final boolean silent) {
        if (this.f30288o == null) {
            C6335d.m22919d().mo22935D("imGroup == null)");
            return;
        }
        C6335d.m22919d().mo22935D("muteGroutChat...");
        C8768q1.m33733O0(this).m33852U1(this.f30288o.m693e(), silent, new C9493j0(silent));
    }

    /* renamed from: Hd */
    public final void m36612Hd() {
        ChatCourseInfo chatCourseInfo = f31743U2;
        if (chatCourseInfo == null) {
            return;
        }
        C22674c.m90871b(this, "打卡", String.format("https://appcd.chaoxing.com/punch-class/index?classId=%s&classChatId=%s", chatCourseInfo.classid, chatCourseInfo.getChatid()));
    }

    /* renamed from: He */
    public final void m36613He() {
        if (m36611Ge(this.f31787z2, this.f31763A2)) {
            ClassCastScreenManager.m101093h().m101137u(this, this.f30290p, 1, AccountManager.m97946E().m97969F().getPuid(), this.f31780R2, this.f31764B2, 0);
            m36659hf(1);
        }
    }

    /* renamed from: Ie */
    public final void m36614Ie() {
        if (this.f31780R2 <= 0 && m36611Ge(this.f31787z2, this.f31763A2)) {
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            this.f31780R2 = System.currentTimeMillis();
            classCastScreenManagerM101093h.m101137u(this, this.f30290p, 1, AccountManager.m97946E().m97969F().getPuid(), this.f31780R2, this.f31764B2, 1);
            m36659hf(2);
        }
    }

    /* renamed from: Jd */
    public final void m36615Jd() {
        if (f31743U2 == null) {
            return;
        }
        C6934g.m25647g().m25674q(this, "已发放", 1, String.format("https://mooc1-api.chaoxing.com/exam/phone/publish-list?courseId=%s", f31743U2.courseid));
    }

    /* renamed from: Kd */
    public final void m36617Kd() {
        if (f31743U2 == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164672J0 = C40492a.m164672J0();
        ChatCourseInfo chatCourseInfo = f31743U2;
        webViewerParams.setUrl(String.format(strM164672J0, chatCourseInfo.courseid, chatCourseInfo.classid, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Ld */
    public final void m36619Ld() throws NoSuchAlgorithmException {
        if (!this.f31784w2 && !this.f31785x2) {
            ChatCourseInfo chatCourseInfo = f31743U2;
            if (chatCourseInfo == null || !chatCourseInfo.isTeacher()) {
                return;
            }
            ChatCourseInfo chatCourseInfo2 = f31743U2;
            m36629Re(chatCourseInfo2.courseid, chatCourseInfo2.classid);
            return;
        }
        ChatCourseInfo chatCourseInfo3 = f31743U2;
        if (chatCourseInfo3 == null || !chatCourseInfo3.isTeacher()) {
            m36627Qe();
            return;
        }
        List<Course> list = this.f31769G2;
        if (list == null || list.isEmpty()) {
            ChatCourseInfo chatCourseInfo4 = f31743U2;
            m36629Re(chatCourseInfo4.courseid, chatCourseInfo4.classid);
        } else {
            if (this.f31769G2.size() == 1) {
                m36629Re(this.f31769G2.get(0).f23564id, f31746X2.get(this.f31769G2.get(0).f23564id));
                return;
            }
            Intent intent = new Intent(this, (Class<?>) CourseAssociateActivity.class);
            intent.putExtra("fromType", 1);
            intent.putExtra("selectType", 1);
            intent.putExtra("courseInfo", f31743U2);
            startActivity(intent);
        }
    }

    /* renamed from: Le */
    public final void m36620Le(JCameraResult result) {
        if (result != null) {
            int optMode = result.getOptMode();
            if (optMode != 1) {
                if (optMode == 2) {
                    Uri videoUri = result.getVideoUri();
                    m36689vd(videoUri);
                    m35291pc(videoUri);
                    return;
                }
                return;
            }
            List<Uri> imageUris = result.getImageUris();
            if (imageUris == null || imageUris.isEmpty()) {
                return;
            }
            f31760l3 += imageUris.size();
            m36681sf(imageUris);
        }
    }

    /* renamed from: Md */
    public final void m36621Md() {
        if (f31743U2 == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164661G1 = C40492a.m164661G1();
        ChatCourseInfo chatCourseInfo = f31743U2;
        webViewerParams.setUrl(String.format(strM164661G1, chatCourseInfo.courseid, chatCourseInfo.classid, 1, AccountManager.m97946E().m97969F().getPuid(), "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Me */
    public final void m36622Me(boolean silent) {
        if (silent) {
            this.f30304w.setText(getString(C8207R.string.message_tip_unMute_person2));
        } else {
            this.f30304w.setText(getString(C8207R.string.message_tip_mute_person));
        }
    }

    /* renamed from: Ne */
    public final void m36623Ne() {
        C12262a.m47289a(this, this.f31772J2.f23564id, this.f31773K2.f23564id, "", new C9484f());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: O6 */
    public void mo34570O6(int operation, Object o11) throws NoSuchAlgorithmException {
        if (operation == C8207R.string.btn_text_course) {
            m36610Gd();
            return;
        }
        if (operation == C8207R.string.course_homework) {
            m36619Ld();
            return;
        }
        if (operation == C8207R.string.btn_text_check_in) {
            m36612Hd();
        } else if (operation == C8207R.string.mission_add) {
            m36608Fd();
        } else if (operation == C8207R.string.course_task_active) {
            m36639Xe();
        }
    }

    /* renamed from: Oe */
    public final void m36624Oe(TaskItem item) {
        ArrayList<Clazz> arrayList = this.f31772J2.clazzList;
        if (arrayList == null || arrayList.isEmpty()) {
            C6932e.m25629k(this, this.f31772J2.f23564id, this, new C9502o());
        } else {
            m36625Pe();
        }
    }

    /* renamed from: Pe */
    public final void m36625Pe() {
        Intent intent = new Intent(this, (Class<?>) CreateNoticeEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mFrom", 1);
        ArrayList<Clazz> arrayList = new ArrayList<>();
        arrayList.add(this.f31773K2);
        Course course = this.f31772J2;
        if (course != null) {
            course.clazzList = arrayList;
        }
        C12265d.m47318b().m47322e("course", this.f31772J2);
        bundle.putString("clazzId", this.f31773K2.f23564id);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: Q9 */
    public boolean mo35180Q9() {
        ChatCourseInfo chatCourseInfo = f31743U2;
        return chatCourseInfo == null ? super.mo35180Q9() : chatCourseInfo.isTeacher();
    }

    /* renamed from: Qd */
    public final void m36626Qd() {
        if (f31743U2 == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        ChatCourseInfo chatCourseInfo = f31743U2;
        webViewerParams.setUrl(C40492a.m164808n3(chatCourseInfo.courseid, chatCourseInfo.classid));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Qe */
    public final void m36627Qe() throws NoSuchAlgorithmException {
        if (f31743U2 == null) {
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM137169c = C33964j.m137169c(puid + "~!wk@*em~");
        String str = C40267b.f146614d + "work/task-list?courseId=%s&classId=%s&only=1";
        ChatCourseInfo chatCourseInfo = f31743U2;
        String str2 = String.format(str, chatCourseInfo.courseid, chatCourseInfo.classid);
        if (C8768q1.m33755k1(this.f30288o)) {
            str2 = String.format(C40267b.f146614d + "work/stu-work?userId=%s&enc=%s", puid, strM137169c);
        }
        C22674c.m90871b(this, "作业", str2);
    }

    /* renamed from: Rd */
    public final void m36628Rd() {
        ChatCourseInfo chatCourseInfo = f31743U2;
        if (chatCourseInfo == null) {
            return;
        }
        C22674c.m90871b(this, "作业", C37477c.m154042h(chatCourseInfo.courseid, chatCourseInfo.classid, 1));
    }

    /* renamed from: Re */
    public final void m36629Re(String courseid, String classid) {
        C6934g.m25647g().m25674q(this, "", 2, String.format(C40267b.f146614d + "work/task/library?courseId=%s&classId=%s", courseid, classid));
    }

    /* renamed from: Sd */
    public final void m36630Sd() {
        if (f31743U2 == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM164714T2 = C40492a.m164714T2();
        ChatCourseInfo chatCourseInfo = f31743U2;
        webViewerParams.setUrl(String.format(strM164714T2, chatCourseInfo.courseid, chatCourseInfo.classid, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Ud */
    public final void m36632Ud() {
        if (f31743U2 == null) {
            return;
        }
        String string = getString(C8207R.string.btn_text_write);
        ChatCourseInfo chatCourseInfo = f31743U2;
        C22674c.m90871b(this, string, String.format("https://appcd.chaoxing.com/writing/writingTask/newTask?classId=%s&classChatId=%s", chatCourseInfo.classid, chatCourseInfo.getChatid()));
    }

    /* renamed from: Ue */
    public final Result m36633Ue(String ss2) {
        Result result = new Result();
        result.setRawData(ss2);
        DataParser.parseObject(this, result, ClassTask.class);
        return result;
    }

    /* renamed from: Ve */
    public final void m36635Ve(String result) {
        if (result == null) {
            m36648cf();
            return;
        }
        try {
            f31747Y2 = new JSONObject(result).optInt("data") > 0;
            m36648cf();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Wd */
    public final void m36636Wd(Intent data) {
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
        m36679sd(arrayList);
    }

    /* renamed from: We */
    public final Result m36637We(String string) {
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

    /* renamed from: Xe */
    public final void m36639Xe() {
        if (f31743U2 == null) {
            C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "cour publishActivity e");
            return;
        }
        this.f30303v1 = false;
        if (!this.f31784w2) {
            Course course = new Course();
            this.f31772J2 = course;
            course.f23564id = f31743U2.courseid;
            Clazz clazz = new Clazz();
            this.f31773K2 = clazz;
            clazz.f23564id = f31743U2.classid;
            m36650df();
            return;
        }
        List<Course> list = this.f31769G2;
        if (list == null || list.isEmpty()) {
            Course course2 = new Course();
            this.f31772J2 = course2;
            course2.f23564id = f31743U2.courseid;
            Clazz clazz2 = new Clazz();
            this.f31773K2 = clazz2;
            clazz2.f23564id = f31743U2.classid;
            m36650df();
            return;
        }
        if (this.f31769G2.size() != 1) {
            Intent intent = new Intent(this, (Class<?>) CourseAssociateActivity.class);
            intent.putExtra("fromType", 1);
            intent.putExtra("selectType", 2);
            intent.putExtra("courseInfo", f31743U2);
            startActivity(intent);
            return;
        }
        Course course3 = new Course();
        this.f31772J2 = course3;
        course3.f23564id = this.f31769G2.get(0).f23564id;
        Clazz clazz3 = new Clazz();
        this.f31773K2 = clazz3;
        clazz3.f23564id = f31746X2.get(this.f31769G2.get(0).f23564id);
        m36650df();
    }

    /* renamed from: Yd */
    public final EMMessage m36640Yd(String from, Attachment attachment) {
        EMMessage eMMessageCreateReceiveMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody("欢迎使用");
        try {
            eMMessageCreateReceiveMessage.setAttribute("attachment", new JSONObject(C41243d.m166798a().m107913D(attachment)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateReceiveMessage.addBody(eMTextMessageBody);
        eMMessageCreateReceiveMessage.setFrom(from);
        eMMessageCreateReceiveMessage.setTo(this.f30290p);
        eMMessageCreateReceiveMessage.setChatType(EMMessage.ChatType.GroupChat);
        eMMessageCreateReceiveMessage.setMsgTime(System.currentTimeMillis() - C23470c.f86893b);
        return eMMessageCreateReceiveMessage;
    }

    /* renamed from: Zd */
    public final void m36642Zd(EMGroup eMGroup, boolean z11) {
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
            this.f30240N.m33891l0(eMGroup.getGroupId(), jSONObject, new C9501n0(eMGroup, z11));
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: Ze */
    public final void m36643Ze() {
        EMConversation eMConversation = this.f30294r;
        if (eMConversation == null) {
            return;
        }
        String extField = eMConversation.getExtField();
        int i11 = this.f30245R;
        boolean z11 = i11 == C10883e.f36879s || i11 == C10883e.f36883u;
        if (C26117w.m106867s(extField) || !z11) {
            ConversationInfo conversationInfo = new ConversationInfo();
            conversationInfo.setId(this.f30290p);
            ChatCourseInfo chatCourseInfo = f31743U2;
            conversationInfo.setTitle(chatCourseInfo == null ? "" : chatCourseInfo.getCoursename());
            conversationInfo.setType(11);
            conversationInfo.setChatCourseInfo(f31743U2);
            this.f30294r.setExtField(conversationInfo.toJsonStr());
        }
    }

    /* renamed from: ae */
    public void m36644ae() {
        if (f31743U2 == null) {
            return;
        }
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132431c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        ChatCourseInfo chatCourseInfo = f31743U2;
        interfaceC37478d.m154060B1(chatCourseInfo.courseid, chatCourseInfo.classid, this.f31787z2, this.f30290p).mo160392i(new C9481d0());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: b9 */
    public String mo35224b9() {
        if (f31743U2 == null) {
            return super.mo35224b9();
        }
        return "[课程群聊]" + f31743U2.getCoursename();
    }

    /* renamed from: be */
    public final String m36646be(List<ClassTask> chooseList) {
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

    /* renamed from: cf */
    public final void m36648cf() {
        ArrayList arrayList = new ArrayList();
        if (this.f31786y2) {
            if (f31743U2 != null) {
                EventBus.getDefault().post(new C32586y(f31743U2.getChatid()));
            }
            m35192Sb();
            arrayList.add(new C8623i(C8207R.string.mission_add, C8207R.drawable.ic_class_chat_activity));
        } else if (this.f31784w2) {
            arrayList.add(new C8623i(C8207R.string.btn_text_course, C8207R.drawable.ic_class_chat_course));
            ChatCourseInfo chatCourseInfo = f31743U2;
            if (chatCourseInfo != null && chatCourseInfo.isTeacher()) {
                arrayList.add(new C8623i(C8207R.string.course_task_active, C8207R.drawable.ic_class_chat_publish_activity));
            }
            arrayList.add(new C8623i(C8207R.string.course_homework, C8207R.drawable.ic_class_chat_homework));
            ChatCourseInfo chatCourseInfo2 = f31743U2;
            if (chatCourseInfo2 != null && !chatCourseInfo2.isTeacher() && f31747Y2) {
                arrayList.add(new C8623i(C8207R.string.btn_text_check_in, C8207R.drawable.ic_class_chat_clock_in));
            }
        } else {
            if (!C39327a.f143039q) {
                arrayList.add(new C8623i(C8207R.string.btn_text_course, C8207R.drawable.ic_class_chat_course));
            }
            ChatCourseInfo chatCourseInfo3 = f31743U2;
            if (chatCourseInfo3 != null && chatCourseInfo3.isTeacher()) {
                arrayList.add(new C8623i(C8207R.string.course_task_active, C8207R.drawable.ic_class_chat_publish_activity));
            }
            arrayList.add(new C8623i(C8207R.string.course_homework, C8207R.drawable.ic_class_chat_homework));
            ChatCourseInfo chatCourseInfo4 = f31743U2;
            if (chatCourseInfo4 != null && !chatCourseInfo4.isTeacher() && f31747Y2) {
                arrayList.add(new C8623i(C8207R.string.btn_text_check_in, C8207R.drawable.ic_class_chat_clock_in));
            }
        }
        this.f30278j.m34550ya(arrayList);
    }

    /* renamed from: df */
    public void m36650df() {
        this.f31778P2 = new C10254v();
        if (this.f31774L2.isEmpty()) {
            m36605De();
            m36603Ce();
        } else {
            this.f30278j.m34520R9();
            this.f31778P2.m39204k(this, this.f31774L2, findViewById(C8207R.id.vTitleBar));
            this.f31778P2.m39202i(new C9478c());
        }
    }

    /* renamed from: e9 */
    public final String m36651e9() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("chatId", this.f30288o.m693e());
            ChatCourseInfo chatCourseInfo = f31743U2;
            jSONObject.put("chatName", chatCourseInfo == null ? "" : chatCourseInfo.getCoursename());
            ContactPersonInfo contactPersonInfoM139874Q = this.f30235I.m139874Q(this.f30288o.m698j());
            if (contactPersonInfoM139874Q != null) {
                jSONObject.put("groupOwner", contactPersonInfoM139874Q.getShowName());
                jSONObject.put("groupOwnerPuid", contactPersonInfoM139874Q.getPuid());
            }
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: ee */
    public final List<TaskItem> m36652ee(boolean isFold) {
        String strM137208o;
        if (this.f31784w2) {
            strM137208o = C33967m.m137208o(this, "sp_chat_course_task_", "chat_active_data_" + AccountManager.m97946E().m97969F().getPuid(), "");
        } else {
            strM137208o = C33967m.m137208o(this, "sp_course_task_", "active_data_" + AccountManager.m97946E().m97969F().getPuid(), "");
        }
        if (C26117w.m106867s(strM137208o)) {
            return m36664le(isFold);
        }
        CourseBottomPanel courseBottomPanel = (CourseBottomPanel) C0133a.m637b(strM137208o, CourseBottomPanel.class);
        return courseBottomPanel != null ? isFold ? m36656ge(courseBottomPanel) : m36658he(courseBottomPanel) : m36664le(isFold);
    }

    /* renamed from: ef */
    public final void m36653ef() {
        new CustomerDialog(this).m24883z(C8207R.string.message_chat_talk).m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC9503o0()).m24862G(C8207R.string.cancel, null).show();
    }

    /* renamed from: fe */
    public final GroupType m36654fe() {
        if (!this.f31786y2 || this.f31785x2 || this.f31784w2) {
            return GroupType.TYPE_COURSE_GROUP;
        }
        Clazz clazz = this.f31766D2;
        return (clazz == null || !C26117w.m106852d(clazz.chatid, this.f30290p)) ? GroupType.TYPE_GROUP_DISCUSSION : GroupType.TYPE_TEMPORARY_COURSE;
    }

    /* renamed from: ff */
    public final void m36655ff() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("结束活动？").m24867L(C8207R.string.comment_ok, new DialogInterfaceOnClickListenerC9522z()).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* renamed from: ge */
    public final List<TaskItem> m36656ge(CourseBottomPanel courseBottomPanel) {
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
                                CourseAuthority courseAuthority = this.f31776N2;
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
                                CourseAuthority courseAuthority2 = this.f31776N2;
                                if (courseAuthority2 != null && courseAuthority2.getInformation() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.homework.name())) {
                                CourseAuthority courseAuthority3 = this.f31776N2;
                                if (courseAuthority3 != null && courseAuthority3.getHomework() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.exam.name())) {
                                CourseAuthority courseAuthority4 = this.f31776N2;
                                if (courseAuthority4 != null && courseAuthority4.getExamine() == 1) {
                                    taskItem2 = new TaskItem(bottomTool.getName(), TaskItem.ItemType.ITEM_COMMON_PANEL.ordinal(), bottomTool.getInfo());
                                    arrayList.add(taskItem2);
                                }
                            } else {
                                if (Objects.equals(bottomTool.getType(), BottomTool.ToolType.teachPlan.name())) {
                                    CourseAuthority courseAuthority5 = this.f31776N2;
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

    /* renamed from: he */
    public final List<TaskItem> m36658he(CourseBottomPanel courseBottomPanel) {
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

    /* renamed from: hf */
    public void m36659hf(int status) {
        if (m36611Ge(this.f31787z2, this.f31763A2)) {
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            if (classCastScreenManagerM101093h.m101129m() != 1 || !f31743U2.isTeacher()) {
                this.f30267d1.setVisibility(8);
                return;
            }
            this.f31765C2 = status;
            if (status == 0) {
                this.f30267d1.setVisibility(8);
            } else if (status == 2) {
                C8162a.m31304d(this, this.f31781S2);
                this.f30267d1.setVisibility(0);
                this.f30267d1.setOnOptionListener(new C9483e0(classCastScreenManagerM101093h));
            }
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: jb */
    public boolean mo35259jb(EMMessage message, Attachment attachment, boolean original) {
        if (m36611Ge(this.f31787z2, this.f31763A2)) {
            message.setAttribute("em_ignore_notification", true);
            message.setAttribute("isStuFeedback", this.f31763A2);
        }
        if (this.f31786y2) {
            message.setAttribute("em_ignore_notification", true);
            message.setAttribute("isOnlineLesson", true);
        }
        return super.mo35259jb(message, attachment, original);
    }

    /* renamed from: je */
    public final HashMap<String, String> m36661je() {
        return new HashMap<>();
    }

    /* renamed from: jf */
    public final void m36662jf() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.send_discuss)).m24869N(getResources().getString(C8207R.string.send), new DialogInterfaceOnClickListenerC9506q()).m24862G(C25727R.string.dialog_cancel_button, null);
        customerDialog.show();
    }

    /* renamed from: ke */
    public final List<String> m36663ke() {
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

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: l9 */
    public HashMap mo35267l9(JSONArray uids) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uids", uids);
            jSONObject.put(CameraActivity.f86722A, 1);
            jSONObject.put(ChatTableChatsProperty.CHAT_ID, this.f30290p);
            jSONObject.put("courseInfo", new JSONObject(C41243d.m166798a().m107913D(f31743U2)));
            map.put("data", jSONObject.toString());
            return map;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return map;
        }
    }

    /* renamed from: le */
    public final List<TaskItem> m36664le(boolean isFold) {
        if (this.f31784w2) {
            if (isFold) {
                return this.f31771I2.m51054p(this.f31772J2, this.f31773K2, this.f31769G2.size() > 0);
            }
            return this.f31771I2.m51056r(this.f31772J2, this.f31773K2, this.f31769G2.size() > 0);
        }
        CourseAuthority courseAuthority = new CourseAuthority();
        courseAuthority.setNotice(1);
        courseAuthority.setHomework(1);
        return isFold ? this.f31771I2.m51053o(this.f31772J2, this.f31773K2, courseAuthority) : this.f31771I2.m51055q(this.f31772J2, this.f31773K2, courseAuthority);
    }

    /* renamed from: lf */
    public final void m36665lf() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.setCancelable(false);
        customerDialog.m24858C(C6759c.m24571b(C8207R.string.message_chat_talk)).m24867L(C8207R.string.comment_done, new DialogInterfaceOnClickListenerC9495k0()).m24862G(C8207R.string.comment_cancle, null).show();
    }

    /* renamed from: mf */
    public void m36667mf(boolean slient) {
        if (this.f30288o == null) {
            return;
        }
        C40496a.m164887c().m31224b(new C9499m0(), this.f30246S).mo31205b(new C9497l0(slient));
    }

    /* renamed from: ne */
    public final boolean m36668ne(EMGroup emGroup) {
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

    /* renamed from: oe */
    public final void m36670oe(C32518b<Result> response) {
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
        }
    }

    /* renamed from: of */
    public final void m36671of(Clazz clazz) throws NoSuchAlgorithmException {
        if (f31743U2 == null || clazz == null) {
            return;
        }
        C6784m.m24775k(this.f30271f1, this);
        C6784m.m24775k(this.f30273g1, this);
        if (clazz.course != null) {
            if (C26117w.m106867s(f31743U2.getCourseid()) && !C26117w.m106867s(clazz.course.f23564id)) {
                f31743U2.setCourseid(clazz.course.f23564id);
            }
            if (C26117w.m106867s(f31743U2.getTeacherfactor()) && !C26117w.m106867s(clazz.course.teacherfactor)) {
                f31743U2.setTeacherfactor(clazz.course.teacherfactor);
            }
            if (C26117w.m106867s(f31743U2.getCoursename()) && !C26117w.m106867s(clazz.course.name)) {
                this.f30271f1.setVisibility(0);
                this.f30273g1.setVisibility(8);
                f31743U2.setCoursename(clazz.course.name);
                ChatCourseInfo chatCourseInfo = f31743U2;
                if (chatCourseInfo != null && this.f31785x2 && chatCourseInfo.isTeacher()) {
                    this.f30271f1.setVisibility(8);
                    this.f30273g1.setVisibility(0);
                    this.f30275h1.setText(f31743U2.getCoursename());
                    this.f30277i1.setText(f31743U2.getClazzName());
                } else {
                    AutoSizeTextView autoSizeTextView = this.f30268e;
                    if (autoSizeTextView != null) {
                        if (this.f31784w2 || this.f31786y2) {
                            autoSizeTextView.setText(C8717g0.m33258X0(this.f30288o) ? f31743U2.getCoursename() : this.f30288o.m694f());
                        } else {
                            ChatCourseInfo chatCourseInfo2 = f31743U2;
                            autoSizeTextView.setText(chatCourseInfo2 == null ? "" : chatCourseInfo2.getCoursename());
                        }
                    }
                }
            }
        }
        this.f31766D2 = clazz;
        m35192Sb();
        m36648cf();
        if (this.f31784w2) {
            if (f31743U2.isTeacher()) {
                m36696ye();
            } else {
                m36694xe();
            }
        }
    }

    @Subscribe
    public void onClassChatSelectVideo(C32546e event) {
        Uri uriM132449b;
        if (!this.f31784w2 || event == null || !C26117w.m106852d(event.m132448a(), this.f30290p) || (uriM132449b = event.m132449b()) == null) {
            return;
        }
        m35291pc(uriM132449b);
    }

    @Subscribe
    public void onCourseAssociate(C32560l event) {
        if (f31743U2 != null) {
            this.f30234H.postDelayed(new RunnableC9513t0(), 100L);
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f31783v2 = null;
        m36613He();
        try {
            List<ChatMessageTip> listM38324f = C10033r.m38320g().m38324f(ChatMessageTip.class);
            if (listM38324f != null) {
                for (ChatMessageTip chatMessageTip : listM38324f) {
                    if (chatMessageTip != null && chatMessageTip.getChatRecordCallback() == this) {
                        chatMessageTip.releaseCallback();
                        C6335d.m22919d().m23008u().mo22907e("CourseChatActivity", "onDestroy clear ChatMessageTip releaseCallback ");
                    }
                }
            }
        } catch (Throwable th2) {
            C6335d.m22919d().m23008u().mo22907e("CourseChatActivity", "onDestroy clear ChatMessageTip callback error = " + th2);
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    public boolean onReceiveMessage(int what, Bundle message) {
        if (this.f30303v1) {
            return super.onReceiveMessage(what, message);
        }
        if (message != null) {
            String string = message.getString("value");
            try {
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("typeflag");
                String strOptString2 = jSONObject.optString(C39569b.a.f143600m);
                if (!C26117w.m106852d(C23252g.f85768u, strOptString) && !C23252g.f85764q.equals(strOptString)) {
                    if (!C26117w.m106852d(C23252g.f85759l, strOptString) && !C23252g.f85763p.equals(strOptString)) {
                        if (C23252g.f85770w.equals(strOptString)) {
                            m36683td(strOptString2);
                        }
                    }
                    m36634Vd(C10355f0.m39480g(string, AccountManager.m97946E().m97969F()));
                    return true;
                }
                m36679sd((List) C0133a.m638c(strOptString2, new C9505p0().m2969g()));
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return true;
    }

    /* renamed from: pe */
    public final void m36672pe(CourseInfo data) throws NoSuchAlgorithmException {
        if (data == null) {
            C6335d.m22919d().m23008u().mo22907e("CourseChatActivity", "handleCourseInfo error");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "handleCourseInfo data " + data.getCourseId() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + data.getChatid());
        if (data.getIsCourseSquare() == 1) {
            ChatCourseInfo chatCourseInfo = f31743U2;
            if (chatCourseInfo != null) {
                chatCourseInfo.setIsCourseSquare(data.getIsCourseSquare());
                f31743U2.setCourseSquareUrl(data.getCourseSquareUrl());
                return;
            }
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
            if (this.f31784w2 && data.getTeaRole() != 0) {
                course.role = data.getTeaRole();
            }
            course.teacherfactor = data.getTeacherfactor();
            course.personid = data.getPersonid();
            clazz.course = course;
            course.isCourseSquare = data.getIsCourseSquare();
            course.courseSquareUrl = data.getCourseSquareUrl();
            ChatCourseInfo chatCourseInfo2 = f31743U2;
            if (chatCourseInfo2 != null) {
                chatCourseInfo2.setRole(course.role);
                int i11 = clazz.course.role;
                if (i11 == 1 || i11 == 2 || i11 == 3) {
                    f31743U2.setIsTeacher(true);
                    m36659hf(2);
                } else {
                    f31743U2.setIsTeacher(false);
                }
                if (C26117w.m106867s(f31743U2.getClazzName())) {
                    f31743U2.setClazzName(data.getClazzName());
                }
                C6335d.m22919d().m23008u().mo22935D("handleCourseInfo_server_isTeacher_classId" + f31743U2.isTeacher() + "_" + f31743U2.classid);
            }
            m36671of(clazz);
            Course course2 = clazz.course;
            if (course2 == null || C26117w.m106867s(course2.f23564id)) {
                return;
            }
            C11559b.m44301l(this).m44308m(clazz);
            return;
        }
        if (C33960f.m137137m(data.getCourseId())) {
            Clazz clazz2 = new Clazz();
            Course course3 = new Course();
            course3.f23564id = data.getCourseId();
            course3.name = data.getCourseName();
            course3.bbsid = data.getBbsid();
            if (data.getTeaRole() > 0) {
                course3.role = data.getTeaRole();
            } else {
                course3.role = data.getRole();
            }
            if (this.f31784w2 && data.getTeaRole() != 0) {
                course3.role = data.getTeaRole();
            }
            course3.teacherfactor = data.getTeacherfactor();
            course3.personid = data.getPersonid();
            clazz2.course = course3;
            course3.isCourseSquare = data.getIsCourseSquare();
            course3.courseSquareUrl = data.getCourseSquareUrl();
            clazz2.name = data.getClazzName();
            clazz2.chatid = data.getChatid();
            ChatCourseInfo chatCourseInfo3 = f31743U2;
            if (chatCourseInfo3 != null) {
                clazz2.setId(chatCourseInfo3.getClassid());
                if (C26117w.m106867s(f31743U2.getClazzName())) {
                    f31743U2.setClazzName(data.getClazzName());
                }
                if (C26117w.m106867s(clazz2.chatid)) {
                    clazz2.chatid = f31743U2.getChatid();
                }
                C6335d.m22919d().m23008u().mo22935D("handleCourseInfo_chatid " + f31743U2.getChatid() + " =  " + data.getChatid());
                clazz2.bbsid = f31743U2.getBbsid();
                f31743U2.setIsTeacher(true);
                f31743U2.setRole(course3.role);
                m36659hf(2);
            }
            C6335d.m22919d().m23008u().mo22935D("handleCourseInfo_server_isTeacher" + f31743U2.isTeacher());
            m36671of(clazz2);
            Course course4 = clazz2.course;
            if (course4 == null || C26117w.m106867s(course4.f23564id)) {
                return;
            }
            C11559b.m44301l(this).m44308m(clazz2);
        }
    }

    /* renamed from: qf */
    public final void m36675qf() {
        C0139f c0139f = this.f30288o;
        if (c0139f == null) {
            return;
        }
        C0134a c0134aM690b = c0139f.m690b();
        this.f31787z2 = c0134aM690b.m643a();
        this.f31763A2 = c0134aM690b.m655m();
        if (this.f31764B2 == 0) {
            this.f31764B2 = c0134aM690b.m647e();
        }
        m36678rf();
    }

    /* renamed from: rd */
    public final void m36676rd(String currentCourseId, String clazzId, Course course, List<Knowledge> chapterList) {
        this.f31771I2.m51042c(currentCourseId, clazzId, course, chapterList).observe(this, new C9500n());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: sa */
    public void mo35303sa() {
        if (this.f30294r.getAllMessages().size() == 0) {
            this.f31782u2.m33031a(this.f30290p, new C9479c0());
        }
    }

    /* renamed from: se */
    public final void m36680se(Clazz clazz) throws NoSuchAlgorithmException {
        if (clazz == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "handleLocalClazzInfo" + clazz.courseid + Constants.ACCEPT_TIME_SEPARATOR_SERVER + clazz.chatid);
        ChatCourseInfo chatCourseInfo = f31743U2;
        if (chatCourseInfo != null) {
            Course course = clazz.course;
            chatCourseInfo.setRole(course != null ? course.role : 4);
            Course course2 = clazz.course;
            if (course2 != null) {
                int i11 = course2.role;
                if (i11 == 1 || i11 == 2 || i11 == 3) {
                    f31743U2.setIsTeacher(true);
                    m36659hf(2);
                } else {
                    f31743U2.setIsTeacher(false);
                }
                C6335d.m22919d().m23008u().mo22935D("handleLocalClazzInfo_isTeacher" + f31743U2.isTeacher());
            }
        }
        m36671of(clazz);
    }

    /* renamed from: sf */
    public final void m36681sf(List<Uri> uriList) {
        ArrayList arrayList = new ArrayList(uriList);
        UploadParams uploadParams = new UploadParams();
        uploadParams.setDestination("/Upload-Files");
        uploadParams.setMode(2);
        startActivityForResult(C10363n.m39540a(this, arrayList, uploadParams), 32806);
    }

    /* renamed from: ta */
    public final void m36682ta() {
        if (!this.f31784w2 && !this.f31786y2) {
            Intent intent = new Intent(this, (Class<?>) CourseDetailFragment.class);
            intent.putExtra("courseInfo", f31743U2);
            intent.putExtra("clazz", (Parcelable) this.f31766D2);
            C37442g.m153807e(this, intent, 65316);
            return;
        }
        int i11 = m36654fe().type;
        Intent intent2 = new Intent(this, (Class<?>) ConversationGroupDetailActivity.class);
        intent2.putExtra("imGroupName", this.f30288o.m693e());
        intent2.putExtra("courseInfo", f31743U2);
        intent2.putExtra("groupType", i11);
        intent2.putParcelableArrayListExtra("courseList", (ArrayList) this.f31769G2);
        startActivityForResult(intent2, 65316);
    }

    /* renamed from: te */
    public final void m36684te(CourseBottomPanel data) {
        if (data != null) {
            if (this.f31784w2) {
                C33967m.m137187A(this, "sp_chat_course_task_", "chat_active_data_" + AccountManager.m97946E().m97969F().getPuid(), C0133a.m642g(data));
            } else {
                C33967m.m137187A(this, "sp_course_task_", "active_data_" + AccountManager.m97946E().m97969F().getPuid(), C0133a.m642g(data));
            }
            List<TaskItem> listM36656ge = m36656ge(data);
            this.f31774L2.clear();
            this.f31774L2.addAll(listM36656ge);
            m36650df();
        }
    }

    /* renamed from: tf */
    public final void m36685tf(List<Uri> uriList) {
        ArrayList arrayList = new ArrayList(uriList);
        UploadParams uploadParams = new UploadParams();
        uploadParams.setDestination("/Upload-Files");
        uploadParams.setMode(2);
        startActivityForResult(C10363n.m39540a(this, arrayList, uploadParams), 32806);
    }

    /* renamed from: ud */
    public final void m36686ud() {
        ChatCourseInfo chatCourseInfo = f31743U2;
        if (chatCourseInfo == null || this.f30288o == null) {
            C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "checkTeacherIsManager..null.");
            return;
        }
        if (!chatCourseInfo.isTeacher()) {
            C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "checkTeacherIsManager..!isTeacher.");
            return;
        }
        boolean zM36668ne = m36668ne(this.f30288o.m692d());
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "checkTeacherIsManager..." + zM36668ne);
        if (zM36668ne) {
            return;
        }
        if (!C8768q1.m33737Y1(this.f30288o.m692d())) {
            C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "checkTeacherIsManager...else");
            m36669nf();
            return;
        }
        try {
            if (m36668ne(C8717g0.m33300o0(this.f30288o.m693e()))) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "checkTeacherIsManager...2");
            m36669nf();
        } catch (HyphenateException e11) {
            C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "checkTeacherIsManager e = " + e11);
            m36669nf();
        }
    }

    /* renamed from: ue */
    public final void m36687ue(Result data) {
        if (data == null || data.getStatus() == 1) {
            return;
        }
        String message = data.getMessage();
        if (C26117w.m106867s(data.getMessage()) && !C26117w.m106867s(data.getRawData())) {
            try {
                message = new JSONObject(data.getRawData()).optString("errormsg", "");
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e("CourseChatActivity", "error", e11);
            }
        }
        C6518a.m23606k(this, message).m23623s();
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.MAIN)
    public void updateCourseInfoEvent(final C32565n0 event) {
        if (f31743U2 == null || event == null || C26117w.m106867s(event.m132466a()) || !event.m132466a().equals(f31743U2.courseid) || C26117w.m106867s(event.m132467b())) {
            return;
        }
        this.f30268e.setText(event.m132467b());
    }

    /* renamed from: vd */
    public final void m36689vd(Uri videoUri) {
        if (videoUri == null) {
            return;
        }
        UriFile.factory().mo22841d().mo22828a(this, videoUri).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.l2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseChatActivity.m36591tc(this.f33151a, (UriFile) obj);
            }
        });
    }

    /* renamed from: ve */
    public final void m36690ve() {
        if (this.f31772J2 == null || this.f31773K2 == null) {
            Course course = new Course();
            this.f31772J2 = course;
            course.f23564id = f31743U2.courseid;
            Clazz clazz = new Clazz();
            this.f31773K2 = clazz;
            clazz.f23564id = f31743U2.classid;
        }
    }

    /* renamed from: wd */
    public final void m36691wd(TaskItem item) {
        CourseChapterSelectorActivity.m49261i5(this, C6932e.m25626h(this.f31772J2));
        C13188j0.m50812b().m50816e(new C9498m());
    }

    /* renamed from: xd */
    public final void m36693xd() {
        Intent intent = new Intent(this, (Class<?>) ClassTopicDiscussionActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f31772J2);
        bundle.putInt("from", 2);
        bundle.putParcelable("curClazz", this.f31773K2);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: xe */
    public final void m36694xe() throws NoSuchAlgorithmException {
        if (f31743U2 == null) {
            return;
        }
        this.f31767E2.m47580E(f31743U2.getChatid(), C33964j.m137169c(f31743U2.getChatid() + "uhZxJkJmck")).observe(this, new C9509r0());
    }

    /* renamed from: ye */
    public final void m36696ye() {
        ChatCourseInfo chatCourseInfo = f31743U2;
        if (chatCourseInfo == null) {
            return;
        }
        this.f31767E2.m47579D(chatCourseInfo.getChatid()).observe(this, new C9507q0());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: zb */
    public void mo35329zb() {
        ChattingViewModel chattingViewModel = this.f30291p1;
        if (chattingViewModel != null) {
            chattingViewModel.m38354e("course_user_id", this.f31783v2);
        }
    }

    /* renamed from: zd */
    public final void m36697zd(TaskItem item) {
        C18599q.m73209M(this, null, 32803, 32804, this.f31775M2.m66994h(), C10883e.f36826J);
    }

    /* renamed from: ze */
    public final void m36698ze(Clazz clazz) {
        if (f31743U2 == null) {
            C6335d.m22919d().m23008u().mo22907e("CourseChatActivity", "chatCourseInfo null");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "loadClazzFromServer " + clazz);
        C11575f.m44451b().m44452a(f31743U2.getCourseid(), f31743U2.getClassid()).observe(this, new C9474a(clazz));
    }

    /* renamed from: Zb */
    public static void m36568Zb(Context context, Intent args) {
        C8104e.m30969l().m30977j(CourseChatActivity.class);
        Intent intent = new Intent(context, (Class<?>) CourseChatActivity.class);
        intent.putExtras(args);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: sc */
    public static /* synthetic */ void m36590sc(CourseChatActivity courseChatActivity, View view) {
        courseChatActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C6335d.m22919d().m23008u().mo22935D("btnRight.setOnClick isMeetingChat");
        if (!courseChatActivity.f31784w2 && !courseChatActivity.f31786y2) {
            Intent intent = new Intent(courseChatActivity, (Class<?>) CourseDetailFragment.class);
            intent.putExtra("courseInfo", f31743U2);
            intent.putExtra("clazz", (Parcelable) courseChatActivity.f31766D2);
            C37442g.m153807e(courseChatActivity, intent, 65316);
        } else {
            Intent intent2 = new Intent(courseChatActivity, (Class<?>) ConversationGroupDetailActivity.class);
            intent2.putExtra("imGroupName", courseChatActivity.f30288o.m693e());
            intent2.putExtra("courseInfo", f31743U2);
            intent2.putParcelableArrayListExtra("courseList", (ArrayList) courseChatActivity.f31769G2);
            courseChatActivity.startActivityForResult(intent2, 65316);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: tc */
    public static /* synthetic */ void m36591tc(CourseChatActivity courseChatActivity, UriFile uriFile) {
        courseChatActivity.getClass();
        if (uriFile == null) {
            return;
        }
        if (UriFile.isFileUri(uriFile.getUri())) {
            String path = uriFile.getUri().getPath();
            if (C33960f.m137127c(path) || !new File(path).isFile()) {
                C6518a.m23606k(courseChatActivity, "无效视频文件").m23623s();
                return;
            }
        }
        if (uriFile.length() > 209715200) {
            C6518a.m23606k(courseChatActivity, "视频文件超过200M").m23623s();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(uriFile.getUri());
        courseChatActivity.m36685tf(arrayList);
    }

    /* renamed from: uc */
    public static /* synthetic */ void m36592uc(CourseChatActivity courseChatActivity, View view) {
        courseChatActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C6335d.m22919d().m23008u().mo22935D("btnRight.setOnClick");
        if (C8717g0.m33290k1(courseChatActivity.f30288o.m692d())) {
            courseChatActivity.m36653ef();
        } else {
            courseChatActivity.m36642Zd(courseChatActivity.f30288o.m692d(), true);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: A9 */
    public void mo35113A9() {
        super.mo35113A9();
        this.f30271f1.setVisibility(0);
        ((TextView) findViewById(C8207R.id.tvSilent)).setText(C8207R.string.message_has_silent);
        this.f30266d.setVisibility(8);
        initData();
        m36649de(this.f30290p);
    }

    /* renamed from: Bd */
    public final void m36600Bd(TaskItem item) {
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_camera.name())) {
            m36688uf(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_image.name())) {
            m36695yd(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_cloud.name())) {
            m36666me(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_video.name())) {
            m36604Dd(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_subscribe.name())) {
            m36598Ad(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_note.name())) {
            m36697zd(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_copy_link.name())) {
            m36606Ed(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_chapter.name())) {
            m36691wd(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_clazz_notice.name())) {
            m36624Oe(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_course_resource.name())) {
            m36602Cd(item);
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_class_discuss.name())) {
            m36693xd();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_discuss.name())) {
            m36662jf();
            return;
        }
        if (C26117w.m106852d(item.getTitle(), ToolType.cx_web.name())) {
            if (C26117w.m106852d(item.getInfo().getTitle(), getString(C8207R.string.attach_resource))) {
                m36602Cd(item);
            } else if (C26117w.m106852d(item.getInfo().getTitle(), getString(C8207R.string.attach_local_pc_file))) {
                m36631Se(item);
            } else {
                m36631Se(item);
            }
        }
    }

    /* renamed from: Ce */
    public final void m36603Ce() {
        C12315i.m47565A().m47602v(this.f31772J2.f23564id, this, new C9482e()).observe(this, new C9480d());
    }

    /* renamed from: Dd */
    public final void m36604Dd(TaskItem item) {
        C22784o.m91417q(this);
    }

    /* renamed from: Gd */
    public final void m36610Gd() {
        AccountManager.m97946E().m98008Y0(this, new C9476b());
    }

    /* renamed from: Ge */
    public final boolean m36611Ge(String aid, boolean isStuFeedback) {
        ChatCourseInfo chatCourseInfo;
        if (!C26117w.m106867s(aid) && isStuFeedback && (chatCourseInfo = f31743U2) != null && chatCourseInfo.isTeacher()) {
            return true;
        }
        return false;
    }

    /* renamed from: Je */
    public final void m36616Je(boolean silent) {
        C6335d.m22919d().mo22935D("onMuteSBChange = " + silent);
        if (silent) {
            m36609Fe(true);
        } else {
            m36665lf();
        }
    }

    /* renamed from: Ke */
    public final void m36618Ke(AlbumResult result) {
        List<Uri> selectedList = result.getSelectedList();
        f31760l3 = selectedList.size();
        if (selectedList.isEmpty()) {
            return;
        }
        m36681sf(selectedList);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: Qa */
    public void mo35181Qa(String data) {
        super.mo35181Qa(data);
        C22775j0.m91371j(this, "sp_live_course_info", C41243d.m166798a().m107913D(f31743U2));
    }

    /* renamed from: Se */
    public final void m36631Se(TaskItem item) {
        if (item.getInfo() != null) {
            String url = item.getInfo().getUrl();
            if (!C33960f.m137127c(url)) {
                WebViewerParams webViewerParams = new WebViewerParams();
                if (url.contains("{courseId}") || url.contains("{classId}") || url.contains("{puid}")) {
                    url = url.replace("{courseId}", this.f31772J2.f23564id).replace("{classId}", this.f31773K2.f23564id).replace("{puid}", AccountManager.m97946E().m97969F().getPuid());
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

    /* renamed from: Vd */
    public final void m36634Vd(List<CloudDiskFile1> selectedCloudList) {
        m36679sd(C12276j.m47391a(selectedCloudList));
    }

    /* renamed from: Xd */
    public final void m36638Xd(ArrayList<Attachment> listNote) {
        m36679sd(C12276j.m47394d(listNote));
    }

    /* renamed from: Ye */
    public final void m36641Ye(List<ClassTask> list) {
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C9488h()).m135168c("https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154119X(m36646be(list), this.f31772J2.f23564id, this.f31773K2.f23564id, !C26117w.m106867s("") ? 1 : 0, m36661je()).observe(this, new C9486g());
    }

    /* renamed from: af */
    public final void m36645af() {
        Attachment attachmentM36573ce = m36573ce();
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachmentM36573ce);
        new C8722h0(this).m33446g(this.f31773K2.chatid, true, arrayList);
    }

    /* renamed from: de */
    public final void m36649de(String conversationInfoID) {
        if (C26117w.m106867s(conversationInfoID)) {
            C6335d.m22919d().m23008u().mo22954v("conversationInfoID is null");
        } else {
            C0139f c0139fM33295m0 = C8717g0.m33295m0(conversationInfoID);
            C40496a.m164887c().m31224b(new C9516v(conversationInfoID, c0139fM33295m0), this.f30246S).mo31204a(this, new C9494k(c0139fM33295m0));
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: ie */
    public final String m36660ie(List<Resource> listSelected) {
        return C12276j.m47395e(listSelected);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: lc */
    public void mo35270lc(EMGroup group) {
        super.mo35270lc(group);
        if (group == null) {
            return;
        }
        if (!C26117w.m106867s(group.getDescription())) {
            m36675qf();
        }
        this.f31784w2 = C8768q1.m33757l1(group);
        this.f31785x2 = C8768q1.m33767p1(group);
        this.f31786y2 = C8768q1.m33775t1(group);
        m36607Ee();
    }

    /* renamed from: me */
    public final void m36666me(TaskItem item) {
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
        cloudSelectRules.setSubscribeSupportExp(m36663ke());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setChooseSuKe(1);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39767l(this, cloudSelectRules).observe(this, new C9492j());
    }

    /* renamed from: nf */
    public final void m36669nf() {
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "syncChatGroupAdmin...");
        C32810a.m133397e().m133407k(this.f30288o.m693e()).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.i2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseChatActivity.m36589rc((C32518b) obj);
            }
        });
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: oc */
    public void mo35285oc() {
        m35192Sb();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        Attachment attachment;
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", "onActivityResult." + requestCode + " ; = " + resultCode);
        if (requestCode == 65316 && resultCode == -1) {
            m36686ud();
        }
        if (!this.f31784w2 && !this.f31785x2) {
            super.onActivityResult(requestCode, resultCode, data);
            return;
        }
        if (requestCode == 65316 && resultCode == 1 && data != null) {
            String stringExtra = data.getStringExtra("imGroupName");
            if (!C26117w.m106867s(stringExtra)) {
                this.f30268e.setText(stringExtra);
                return;
            }
            return;
        }
        if (requestCode == 32805) {
            new ArrayList();
            if (resultCode == -1 && data != null) {
                m36620Le((JCameraResult) data.getParcelableExtra("data"));
                return;
            }
            return;
        }
        if (requestCode == 32806) {
            if (resultCode == -1 && data != null) {
                m36634Vd(data.getParcelableArrayListExtra("data"));
                return;
            }
            return;
        }
        if (requestCode == 32807) {
            if (resultCode == -1 && data != null) {
                m36618Ke(AlbumSelector.m27595e(data));
                return;
            }
            return;
        }
        if (requestCode == 32808) {
            if (resultCode == -1 && data != null) {
                m36636Wd(data);
                return;
            }
            return;
        }
        if (requestCode == 65332) {
            if (resultCode == -1 && data != null) {
                m36689vd(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
                return;
            }
            return;
        }
        if (requestCode == 32803) {
            if (resultCode == -1 && data != null && (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                ArrayList<Attachment> arrayList = new ArrayList<>();
                arrayList.add(attachment);
                m36638Xd(arrayList);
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
                            arrayList3.add(C13449m.m51839b(this, (NoteInfo) parcelable));
                        } else if (parcelable instanceof Note) {
                            arrayList3.add(C13449m.m51837a(this, (Note) parcelable, AccountManager.m97946E().m97969F()));
                        }
                    }
                    m36638Xd(arrayList3);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 32809) {
            if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("successList")) != null && !parcelableArrayListExtra.isEmpty()) {
                this.f31769G2.addAll(0, parcelableArrayListExtra);
                return;
            }
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 != this.f30266d && v11 != this.f30268e) {
            if (v11 != this.f30271f1 && v11 != this.f30273g1) {
                if (v11 == this.f30306x) {
                    m36655ff();
                } else {
                    super.onClick(v11);
                }
            } else {
                m36682ta();
            }
        } else {
            ChatCourseInfo chatCourseInfo = f31743U2;
            if (chatCourseInfo != null) {
                if (chatCourseInfo.getIsCourseSquare() == 1) {
                    C32300a.m131644a().m131646b().mo4595a(this, new WebLink().setToolbarType(2).setTitle(f31743U2.getCoursename()).setUrl(f31743U2.getCourseSquareUrl()));
                } else if (f31743U2.isTeacher()) {
                    C12274h.m47382b(this, C41243d.m166798a().m107913D(f31743U2));
                } else {
                    C12274h.m47381a(this, C41243d.m166798a().m107913D(f31743U2));
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Subscribe
    public void onMeetChatRoleChange(C41385d event) {
        boolean z11;
        C6335d.m22919d().m23008u().mo22935D("onMeetChatRoleChange" + event);
        if (this.f31786y2 && event != null && C26117w.m106852d(event.m167646a(), this.f30290p)) {
            ChatCourseInfo chatCourseInfo = f31743U2;
            if (chatCourseInfo != null) {
                if (event.m167648c() != MeetRole.ASSISTANT && event.m167648c() != MeetRole.ASS_SPECTATOR) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                chatCourseInfo.setIsTeacher(z11);
            }
            m35192Sb();
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Subscribe
    public void onStuFeedbackEvent(C32555i0 event) {
        if (!C26117w.m106852d(event.m132457b(), this.f30290p)) {
            return;
        }
        this.f31787z2 = event.m132456a();
        boolean z11 = true;
        if (event.m132458c() != 1) {
            z11 = false;
        }
        this.f31763A2 = z11;
        m36678rf();
    }

    /* renamed from: qe */
    public final void m36674qe(Result data) {
        if (data.getStatus() == 1) {
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: re */
    public final void m36677re(String ss2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (((SimpleData) C41243d.m166798a().m107935r(ss2, SimpleData.class)).getResult() == 1) {
            m35192Sb();
            this.f30306x.setVisibility(8);
            EventBus.getDefault().post(new C32548f(2));
            if (C22775j0.m91363b(this, "sp_course_slient_status_" + this.f30288o.m693e())) {
                C22775j0.m91372k(this, "sp_course_slient_status_" + this.f30288o.m693e());
                m36667mf(true);
            }
            finish();
        }
    }

    /* renamed from: rf */
    public final void m36678rf() {
        C6335d.m22919d().m23008u().mo22909i("CourseChatActivity", this.f31787z2 + " = updateStuFeedbackView = " + this.f31763A2 + " = " + f31743U2 + "; = " + mo35180Q9());
        if (m36611Ge(this.f31787z2, this.f31763A2)) {
            if (mo35180Q9()) {
                this.f30306x.setVisibility(0);
                this.f30306x.setText("结束");
                this.f30306x.setOnClickListener(this);
                if (!this.f31770H2) {
                    boolean zM33290k1 = C8717g0.m33290k1(this.f30288o.m692d());
                    boolean zM91363b = C22775j0.m91363b(this, "sp_course_slient_status_" + this.f30288o.m693e());
                    if (zM33290k1 && !zM91363b) {
                        C22775j0.m91369h(this, "sp_course_slient_status_" + this.f30288o.m693e(), zM33290k1 ? 1 : 0);
                        m36667mf(false);
                    }
                }
                this.f31770H2 = true;
            }
            m36659hf(1);
            m36614Ie();
            return;
        }
        this.f30306x.setVisibility(8);
        m36659hf(0);
    }

    /* renamed from: sd */
    public final void m36679sd(List<Resource> listSelected) {
        if (listSelected.isEmpty()) {
            return;
        }
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C9510s()).m135168c("https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154135d0(this.f31772J2.f23564id, this.f31773K2.f23564id, m36660ie(listSelected)).observe(this, new C9508r());
    }

    /* renamed from: td */
    public final void m36683td(String teachPlan) {
        if (C33960f.m137127c(teachPlan)) {
            return;
        }
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C9514u()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154067E(this.f31772J2.f23564id, this.f31773K2.f23564id, teachPlan).observe(this, new C9512t());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChattingActivity
    /* renamed from: y9 */
    public void mo35324y9(EMMessage message) {
        String strAction = ((EMCmdMessageBody) message.getBody()).action();
        if (C8560b.f28106i.equals(strAction)) {
            if (m35175P9(message) && mo35180Q9()) {
                ChatMessageTip chatMessageTip = new ChatMessageTip();
                chatMessageTip.setType(2);
                chatMessageTip.setShowUserId(message.getFrom());
                chatMessageTip.setShowDefaultUserName(message.getStringAttribute("defalutName", null));
                C8717g0.m33237I0(C10011e.m38198b(message, chatMessageTip));
                m35133Fa();
                return;
            }
            return;
        }
        if (C8560b.f28108j.equals(strAction)) {
            if (mo35180Q9()) {
                ChatMessageTip chatMessageTip2 = new ChatMessageTip();
                chatMessageTip2.setType(3);
                chatMessageTip2.setShowUserId(message.getFrom());
                chatMessageTip2.setShowDefaultUserName(message.getStringAttribute("defalutName", null));
                C8717g0.m33237I0(C10011e.m38198b(message, chatMessageTip2));
                m35133Fa();
                return;
            }
            return;
        }
        super.mo35324y9(message);
    }

    /* renamed from: yd */
    public final void m36695yd(TaskItem item) {
        int maxSize;
        AlbumSelector.C7438b c7438bM27601d = AlbumSelector.m27593c().m27601d(0);
        if (item.getInfo() == null) {
            maxSize = 9;
        } else {
            maxSize = item.getInfo().getMaxSize();
        }
        c7438bM27601d.m27604g(maxSize).m27606i(AlbumSelector.UriMode.MEDIA).m27609l(this, 32807);
        C41939h.m169691c().m169698j();
    }
}
