package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.course.CourseGroupChatLabel;
import com.chaoxing.fanya.aphone.view.DialogC7400c;
import com.chaoxing.fanya.common.model.ClassStudentListData;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.p225ui.C11923c;
import com.chaoxing.mobile.course.p225ui.NewTeacherClassGroupManagerActivity;
import com.chaoxing.mobile.course.p225ui.OnKeyChatActivity;
import com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.C12275i;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.ClassManageGroup;
import com.chaoxing.mobile.fanya.model.ClassManageInfo;
import com.chaoxing.mobile.fanya.model.ClassManageStudent;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.StudentIntegral;
import com.chaoxing.mobile.fanya.p229ui.ClassManageHeaderView;
import com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter;
import com.chaoxing.mobile.fanya.persistence.C12314h;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.fanya.view.C13268a;
import com.chaoxing.mobile.fanya.view.EditStudentScoreCustomerDialog;
import com.chaoxing.mobile.notify.p239ui.SelReceiverModuleActivity;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.C26167c;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.vivo.push.PushClientConstants;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm.C35163c;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import mh.C37748b;
import ml.C37768e;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p678j9.C35109t;
import p746lm.InterfaceC37478d;
import p814oh.C38148a;
import p921rh.C39569b;
import p963tb.C40267b;
import p983ub.C40492a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherClassManagerActivity extends BaseActivity {

    /* renamed from: K */
    public static final int f44784K = 65024;

    /* renamed from: L */
    public static final int f44785L = 65025;

    /* renamed from: M */
    public static final int f44786M = 65026;

    /* renamed from: N */
    public static final int f44787N = 65027;

    /* renamed from: O */
    public static final int f44788O = 65028;

    /* renamed from: P */
    public static final int f44789P = 65029;

    /* renamed from: Q */
    public static final int f44790Q = 65030;

    /* renamed from: R */
    public static final int f44791R = 65031;

    /* renamed from: S */
    public static final int f44792S = 65032;

    /* renamed from: T */
    public static final int f44793T = 65033;

    /* renamed from: U */
    public static final int f44794U = 65033;

    /* renamed from: V */
    public static final int f44795V = 65040;

    /* renamed from: W */
    public static final int f44796W = 20;

    /* renamed from: X */
    public static final int f44797X = 0;

    /* renamed from: Y */
    public static final int f44798Y = 1;

    /* renamed from: Z */
    public static final int f44799Z = 2;

    /* renamed from: H */
    public C40279a f44807H;

    /* renamed from: I */
    public CourseQrCode f44808I;

    /* renamed from: J */
    public DialogC7400c f44809J;

    /* renamed from: a */
    public Clazz f44810a;

    /* renamed from: b */
    public Course f44811b;

    /* renamed from: c */
    public View f44812c;

    /* renamed from: d */
    public TextView f44813d;

    /* renamed from: e */
    public Button f44814e;

    /* renamed from: f */
    public View f44815f;

    /* renamed from: g */
    public ClassManageInfo f44816g;

    /* renamed from: h */
    public SwipeRecyclerView f44817h;

    /* renamed from: i */
    public TextView f44818i;

    /* renamed from: l */
    public TeacherClassManageAdapter f44821l;

    /* renamed from: m */
    public int f44822m;

    /* renamed from: n */
    public LoadMoreFooter f44823n;

    /* renamed from: p */
    public View f44825p;

    /* renamed from: r */
    public CourseGroupChatLabel f44827r;

    /* renamed from: s */
    public ClassManageHeaderView f44828s;

    /* renamed from: t */
    public C21127j f44829t;

    /* renamed from: u */
    public String f44830u;

    /* renamed from: v */
    public String f44831v;

    /* renamed from: w */
    public String f44832w;

    /* renamed from: x */
    public int f44833x;

    /* renamed from: y */
    public CourseAuthority f44834y;

    /* renamed from: j */
    public ArrayList<ClassManageGroup> f44819j = new ArrayList<>();

    /* renamed from: k */
    public List<ClassManageStudent> f44820k = new ArrayList();

    /* renamed from: o */
    public Handler f44824o = new Handler();

    /* renamed from: q */
    public int f44826q = 2;

    /* renamed from: z */
    public boolean f44835z = false;

    /* renamed from: A */
    public ArrayList<ClassManageStudent> f44800A = new ArrayList<>();

    /* renamed from: B */
    public InterfaceC37623e f44801B = new C13040e0();

    /* renamed from: C */
    public InterfaceC37626h f44802C = new C13042f0();

    /* renamed from: D */
    public Paint f44803D = new Paint();

    /* renamed from: E */
    public SwipeRecyclerView.InterfaceC32249g f44804E = new C13046h0();

    /* renamed from: F */
    public BaseArrayRecyclerViewAdapter.InterfaceC12227c f44805F = new C13052k0();

    /* renamed from: G */
    public TeacherClassManageAdapter.InterfaceC13028j f44806G = new C13031a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$a */
    public class C13031a implements TeacherClassManageAdapter.InterfaceC13028j {
        public C13031a() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: a */
        public ClassManageInfo mo48593a() {
            return TeacherClassManagerActivity.this.f44816g;
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: b */
        public void mo48594b(ClassManageStudent student) {
            if (student == null) {
                return;
            }
            TeacherClassManagerActivity.this.m50330j8(student.getUid());
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: c */
        public void mo48595c(ClassManageStudent student) {
            if (student == null) {
                return;
            }
            TeacherClassManagerActivity.this.m50332k8(student);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: d */
        public UserFlower mo48596d(ClassManageStudent person) {
            return TeacherClassManagerActivity.this.m50296W6(person);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: e */
        public void mo48597e() {
            TeacherClassManagerActivity.this.m50322h8();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: f */
        public void mo48598f(ClassManageGroup group) {
            if (group == null) {
                return;
            }
            TeacherClassManagerActivity.this.m50277N7(group);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: g */
        public void mo48599g(ClassManageStudent student) {
            if (student == null) {
                return;
            }
            TeacherClassManagerActivity.this.m50283R7(student);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: h */
        public void mo48600h(ClassManageGroup group) {
            if (group == null) {
                return;
            }
            TeacherClassManagerActivity.this.m50301Y6(group);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: i */
        public CourseAuthority mo48601i() {
            return TeacherClassManagerActivity.this.f44834y;
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: j */
        public void mo48602j() {
            TeacherClassManagerActivity.this.m50366z6();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.TeacherClassManageAdapter.InterfaceC13028j
        /* renamed from: k */
        public void mo48603k(ClassManageGroup group) {
            if (group == null) {
                return;
            }
            TeacherClassManagerActivity.this.m50319g8(group);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$a0 */
    public class C13032a0 implements Observer<C32518b<DataModel<CourseQrCode>>> {
        public C13032a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseQrCode>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<CourseQrCode> dataModel = apiResponse.f125855c;
                    if (dataModel != null && dataModel.getData() != null) {
                        TeacherClassManagerActivity.this.m50316f7(apiResponse.f125855c.getData());
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$b */
    public class C13033b implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f44838a;

        public C13033b(final ClassManageStudent val$student) {
            this.f44838a = val$student;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            try {
                if (response.m160417g()) {
                    JSONObject jSONObject = new JSONObject(response.m160413a());
                    int iOptInt = jSONObject.optInt("result");
                    String strOptString = jSONObject.optString("msg");
                    if (iOptInt == 1) {
                        this.f44838a.setRole(3);
                        TeacherClassManagerActivity.this.f44821l.notifyDataSetChanged();
                    } else if (!C26117w.m106865q(strOptString)) {
                        C6518a.m23606k(TeacherClassManagerActivity.this, strOptString).m23623s();
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$b0 */
    public class C13034b0 implements DialogC7400c.h {
        public C13034b0() {
        }

        @Override // com.chaoxing.fanya.aphone.view.DialogC7400c.h
        /* renamed from: a */
        public void mo27498a() {
            C35163c.m139637t();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$c */
    public class C13035c implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f44841a;

        public C13035c(final ClassManageStudent val$student) {
            this.f44841a = val$student;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            try {
                if (response.m160417g()) {
                    JSONObject jSONObject = new JSONObject(response.m160413a());
                    boolean zOptBoolean = jSONObject.optBoolean("status", false);
                    jSONObject.optString("msg");
                    if (zOptBoolean) {
                        this.f44841a.setRole(4);
                        TeacherClassManagerActivity.this.f44821l.notifyDataSetChanged();
                    } else {
                        C6518a.m23606k(TeacherClassManagerActivity.this, "无权限操作").m23623s();
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$c0 */
    public class C13036c0 implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f44843a;

        public C13036c0(final C26167c val$pwMenu) {
            this.f44843a = val$pwMenu;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) {
            this.f44843a.m107252f();
            TeacherClassManagerActivity.this.m50373K7(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$d */
    public class C13037d implements C40279a.h {
        public C13037d() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, TeacherClassManagerActivity.this.getResources().getString(C8207R.string.class_student_sort_by_number))) {
                TeacherClassManagerActivity.this.f44832w = "";
                TeacherClassManagerActivity.this.m50326i8(2);
            } else if (C26117w.m106852d(item, TeacherClassManagerActivity.this.getResources().getString(C8207R.string.class_student_sort_by_score))) {
                TeacherClassManagerActivity.this.f44831v = "";
                TeacherClassManagerActivity.this.m50326i8(1);
            } else if (C26117w.m106852d(item, TeacherClassManagerActivity.this.getResources().getString(C8207R.string.class_student_sort_by_score_desc))) {
                TeacherClassManagerActivity.this.f44830u = "";
                TeacherClassManagerActivity.this.m50326i8(0);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$d0 */
    public class C13038d0 implements C21127j.b {
        public C13038d0() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            TeacherClassManagerActivity.this.f44821l.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$e */
    public class DialogInterfaceOnClickListenerC13039e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String[] f44847a;

        /* renamed from: b */
        public final /* synthetic */ int[] f44848b;

        /* renamed from: c */
        public final /* synthetic */ EditStudentScoreCustomerDialog f44849c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$e$a */
        public class a implements C13268a.c {
            public a() {
            }

            @Override // com.chaoxing.mobile.fanya.view.C13268a.c
            /* renamed from: a */
            public void mo45515a(int index, String item) {
                if (C26117w.m106867s(item)) {
                    return;
                }
                DialogInterfaceOnClickListenerC13039e dialogInterfaceOnClickListenerC13039e = DialogInterfaceOnClickListenerC13039e.this;
                dialogInterfaceOnClickListenerC13039e.f44847a[0] = item;
                dialogInterfaceOnClickListenerC13039e.f44848b[0] = index;
                dialogInterfaceOnClickListenerC13039e.f44849c.m50917G(item);
            }

            @Override // com.chaoxing.mobile.fanya.view.C13268a.c
            public void onDismiss() {
            }
        }

        public DialogInterfaceOnClickListenerC13039e(final String[] val$scoreItem, final int[] val$scoreIndex, final EditStudentScoreCustomerDialog val$editStudentScoreCustomerDialog) {
            this.f44847a = val$scoreItem;
            this.f44848b = val$scoreIndex;
            this.f44849c = val$editStudentScoreCustomerDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            List<String> listM50276N6 = TeacherClassManagerActivity.this.m50276N6();
            C13268a c13268a = new C13268a(TeacherClassManagerActivity.this);
            c13268a.m51008f(3);
            c13268a.m51007e(listM50276N6);
            c13268a.m51010h(listM50276N6.size() / 2);
            c13268a.m51009g(new a());
            c13268a.m51012j();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$e0 */
    public class C13040e0 implements InterfaceC37623e {
        public C13040e0() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (!CommonUtils.isFastClick()) {
                Object item = TeacherClassManagerActivity.this.f44821l.getItem(position);
                if (item instanceof ClassManageStudent) {
                    ClassManageStudent classManageStudent = (ClassManageStudent) item;
                    if (classManageStudent.getType() != 1) {
                        int iM154651c = menuBridge.m154651c();
                        if (!TeacherClassManagerActivity.this.m50395u7()) {
                            TeacherClassManagerActivity.this.m50389f8(classManageStudent);
                            menuBridge.m154649a();
                            return;
                        }
                        if (classManageStudent.getRole() == 3) {
                            if (iM154651c == 0) {
                                TeacherClassManagerActivity.this.m50368C6(classManageStudent);
                                menuBridge.m154649a();
                                return;
                            } else {
                                TeacherClassManagerActivity.this.m50389f8(classManageStudent);
                                menuBridge.m154649a();
                                return;
                            }
                        }
                        if (classManageStudent.getRole() != 4) {
                            TeacherClassManagerActivity.this.m50389f8(classManageStudent);
                            menuBridge.m154649a();
                        } else if (iM154651c == 0) {
                            TeacherClassManagerActivity.this.m50368C6(classManageStudent);
                            menuBridge.m154649a();
                        } else {
                            TeacherClassManagerActivity.this.m50389f8(classManageStudent);
                            menuBridge.m154649a();
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$f */
    public class DialogInterfaceOnClickListenerC13041f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f44853a;

        /* renamed from: b */
        public final /* synthetic */ int[] f44854b;

        /* renamed from: c */
        public final /* synthetic */ String[] f44855c;

        /* renamed from: d */
        public final /* synthetic */ EditStudentScoreCustomerDialog f44856d;

        public DialogInterfaceOnClickListenerC13041f(final ClassManageStudent val$student, final int[] val$scoreIndex, final String[] val$scoreItem, final EditStudentScoreCustomerDialog val$editStudentScoreCustomerDialog) {
            this.f44853a = val$student;
            this.f44854b = val$scoreIndex;
            this.f44855c = val$scoreItem;
            this.f44856d = val$editStudentScoreCustomerDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TeacherClassManagerActivity.this.m50257B6(this.f44853a, this.f44854b[0], this.f44855c[0], this.f44856d.m50926t());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$f0 */
    public class C13042f0 implements InterfaceC37626h {
        public C13042f0() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            Object item = TeacherClassManagerActivity.this.f44821l.getItem(position);
            if (item instanceof ClassManageStudent) {
                ClassManageStudent classManageStudent = (ClassManageStudent) item;
                if (TeacherClassManagerActivity.this.f44834y == null || TeacherClassManagerActivity.this.f44834y.getClazzManage() == 0 || classManageStudent.getType() == 1) {
                    return;
                }
                if (!TeacherClassManagerActivity.this.m50395u7()) {
                    TeacherClassManagerActivity teacherClassManagerActivity = TeacherClassManagerActivity.this;
                    swipeRightMenu.m154641a(teacherClassManagerActivity.m50287T6(teacherClassManagerActivity.getString(C8207R.string.delete_student_from_class), TeacherClassManagerActivity.this.getResources().getColor(C8207R.color.common_delete)));
                    return;
                }
                if (classManageStudent.getRole() == 3) {
                    TeacherClassManagerActivity teacherClassManagerActivity2 = TeacherClassManagerActivity.this;
                    swipeRightMenu.m154641a(teacherClassManagerActivity2.m50287T6(teacherClassManagerActivity2.getString(C8207R.string.class_manager_cancel_assistant), TeacherClassManagerActivity.this.getResources().getColor(C8207R.color.common_stick)));
                    TeacherClassManagerActivity teacherClassManagerActivity3 = TeacherClassManagerActivity.this;
                    swipeRightMenu.m154641a(teacherClassManagerActivity3.m50287T6(teacherClassManagerActivity3.getString(C8207R.string.delete_student_from_class), TeacherClassManagerActivity.this.getResources().getColor(C8207R.color.common_delete)));
                    return;
                }
                if (classManageStudent.getRole() != 4) {
                    TeacherClassManagerActivity teacherClassManagerActivity4 = TeacherClassManagerActivity.this;
                    swipeRightMenu.m154641a(teacherClassManagerActivity4.m50287T6(teacherClassManagerActivity4.getString(C8207R.string.delete_student_from_class), TeacherClassManagerActivity.this.getResources().getColor(C8207R.color.common_delete)));
                } else {
                    TeacherClassManagerActivity teacherClassManagerActivity5 = TeacherClassManagerActivity.this;
                    swipeRightMenu.m154641a(teacherClassManagerActivity5.m50287T6(teacherClassManagerActivity5.getString(C8207R.string.class_manager_setting_assistant), TeacherClassManagerActivity.this.getResources().getColor(C8207R.color.common_stick)));
                    TeacherClassManagerActivity teacherClassManagerActivity6 = TeacherClassManagerActivity.this;
                    swipeRightMenu.m154641a(teacherClassManagerActivity6.m50287T6(teacherClassManagerActivity6.getString(C8207R.string.delete_student_from_class), TeacherClassManagerActivity.this.getResources().getColor(C8207R.color.common_delete)));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$g */
    public class C13043g implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ int f44859a;

        /* renamed from: b */
        public final /* synthetic */ ClassManageStudent f44860b;

        /* renamed from: c */
        public final /* synthetic */ String f44861c;

        public C13043g(final int val$index, final ClassManageStudent val$student, final String val$scroe) {
            this.f44859a = val$index;
            this.f44860b = val$student;
            this.f44861c = val$scroe;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                int i11 = this.f44859a;
                if (i11 < 10) {
                    C6518a.m23606k(TeacherClassManagerActivity.this, "正在减分").m23623s();
                    return;
                } else {
                    if (i11 > 10) {
                        C6518a.m23606k(TeacherClassManagerActivity.this, "正在加分").m23623s();
                        return;
                    }
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(8);
                TeacherClassManagerActivity.this.m50309c7(apiResponse.f125855c, this.f44860b, this.f44861c);
            } else if (apiResponse.m132373d()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$g0 */
    public class C13044g0 extends RecyclerView.OnScrollListener {
        public C13044g0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            TeacherClassManagerActivity.this.m50293V7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$h */
    public class C13045h implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f44864a;

        /* renamed from: b */
        public final /* synthetic */ int f44865b;

        /* renamed from: c */
        public final /* synthetic */ String f44866c;

        /* renamed from: d */
        public final /* synthetic */ String f44867d;

        public C13045h(final ClassManageStudent val$student, final int val$index, final String val$scroe, final String val$finalReason) {
            this.f44864a = val$student;
            this.f44865b = val$index;
            this.f44866c = val$scroe;
            this.f44867d = val$finalReason;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherClassManagerActivity.this.m50257B6(this.f44864a, this.f44865b, this.f44866c, this.f44867d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$h0 */
    public class C13046h0 implements SwipeRecyclerView.InterfaceC32249g {
        public C13046h0() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            TeacherClassManagerActivity.this.f44823n.mo31684f();
            TeacherClassManagerActivity.this.m50266G7(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$i */
    public class C13047i extends AbstractC22114a<CourseBaseResponse> {
        public C13047i(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$i0 */
    public class ViewOnClickListenerC13048i0 implements View.OnClickListener {
        public ViewOnClickListenerC13048i0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TeacherClassManagerActivity.this.m50387c8();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$j */
    public class DialogInterfaceOnClickListenerC13049j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f44872a;

        public DialogInterfaceOnClickListenerC13049j(final ClassManageStudent val$student) {
            this.f44872a = val$student;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TeacherClassManagerActivity.this.m50371G6(this.f44872a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$j0 */
    public class C13050j0 implements ClassManageHeaderView.InterfaceC12436g {
        public C13050j0() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageHeaderView.InterfaceC12436g
        /* renamed from: b */
        public boolean mo48109b() {
            return TeacherClassManagerActivity.this.m50346r7();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageHeaderView.InterfaceC12436g
        /* renamed from: d */
        public void mo48111d() {
            TeacherClassManagerActivity.this.m50378P7();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageHeaderView.InterfaceC12436g
        /* renamed from: h */
        public void mo48115h() {
            TeacherClassManagerActivity.this.m50369F6();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageHeaderView.InterfaceC12436g
        /* renamed from: c */
        public void mo48110c() {
            C35163c.m139635s();
            TeacherClassManagerActivity.this.m50263E7();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageHeaderView.InterfaceC12436g
        /* renamed from: e */
        public void mo48112e() {
            C35163c.m139639u();
            TeacherClassManagerActivity.this.m50374L7();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageHeaderView.InterfaceC12436g
        /* renamed from: f */
        public void mo48113f() {
            C35163c.m139631q();
            TeacherClassManagerActivity.this.m50396y6();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassManageHeaderView.InterfaceC12436g
        /* renamed from: g */
        public void mo48114g() {
            C35163c.m139633r();
            TeacherClassManagerActivity.this.m50372K6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$k */
    public class C13051k implements Observer<CourseAuthority> {
        public C13051k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority authoritie) {
            TeacherClassManagerActivity.this.f44834y = authoritie;
            if (TeacherClassManagerActivity.this.f44828s != null) {
                TeacherClassManagerActivity.this.f44828s.setCourseAuthority(authoritie);
            }
            TeacherClassManagerActivity.this.f44814e.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$k0 */
    public class C13052k0 implements BaseArrayRecyclerViewAdapter.InterfaceC12227c {
        public C13052k0() {
        }

        @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter.InterfaceC12227c
        /* renamed from: a */
        public void mo26403a(View view) {
            if (view == null || !(view instanceof ListFooter)) {
                return;
            }
            ((ListFooter) view).m107024j();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$l */
    public class DialogInterfaceOnClickListenerC13053l implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageGroup f44877a;

        public DialogInterfaceOnClickListenerC13053l(final ClassManageGroup val$group) {
            this.f44877a = val$group;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TeacherClassManagerActivity.this.m50268H6(this.f44877a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$l0 */
    public class ViewOnClickListenerC13054l0 implements View.OnClickListener {
        public ViewOnClickListenerC13054l0() {
        }

        public /* synthetic */ ViewOnClickListenerC13054l0(TeacherClassManagerActivity teacherClassManagerActivity, C13051k c13051k) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                TeacherClassManagerActivity.this.onBackPressed();
            } else if (id2 != C8207R.id.btnRight && id2 == C8207R.id.tvTitle) {
                TeacherClassManagerActivity.this.m50263E7();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$m */
    public class C13055m implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f44880a;

        public C13055m(final ClassManageStudent val$student) {
            this.f44880a = val$student;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(8);
                TeacherClassManagerActivity.this.m50390g7(apiResponse.f125855c, this.f44880a);
            } else if (apiResponse.m132373d()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$n */
    public class C13056n extends AbstractC22114a<CourseBaseResponse> {
        public C13056n(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$o */
    public class C13057o implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ClassManageGroup f44883a;

        public C13057o(final ClassManageGroup val$group) {
            this.f44883a = val$group;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(8);
                TeacherClassManagerActivity.this.m50321h7(apiResponse.f125855c, this.f44883a);
            } else if (apiResponse.m132373d()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$p */
    public class C13058p extends AbstractC22114a<CourseBaseResponse> {
        public C13058p(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$q */
    public class C13059q implements Observer<Course> {
        public C13059q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                course.isMirror = TeacherClassManagerActivity.this.f44833x;
                TeacherClassManagerActivity.this.f44811b = course;
                Iterator<Clazz> it = course.clazzList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Clazz next = it.next();
                    if (C26117w.m106852d(next.f23564id, TeacherClassManagerActivity.this.f44810a.f23564id)) {
                        TeacherClassManagerActivity.this.f44810a = next;
                        TeacherClassManagerActivity.this.f44810a.course = C6932e.m25627i(course.f23564id);
                        TeacherClassManagerActivity.this.m50388d8();
                        break;
                    }
                }
                if (TeacherClassManagerActivity.this.f44828s != null) {
                    TeacherClassManagerActivity.this.f44828s.m48108c();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$r */
    public class C13060r implements Observer<C32518b<Result>> {
        public C13060r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(0);
                TeacherClassManagerActivity.this.f44825p.setVisibility(8);
            } else if (apiResponse.m132376g()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(8);
                TeacherClassManagerActivity.this.m50313e7(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(8);
                TeacherClassManagerActivity.this.f44825p.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$s */
    public class C13061s extends AbstractC22114a<Result> {
        public C13061s(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C12275i.m47384a().m47385b(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$t */
    public class C13062t implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f44889a;

        public C13062t(final boolean val$refresh) {
            this.f44889a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherClassManagerActivity.this.f44825p.setVisibility(8);
                if (!this.f44889a && TeacherClassManagerActivity.this.f44822m >= 1) {
                    TeacherClassManagerActivity.this.f44815f.setVisibility(8);
                    return;
                } else {
                    TeacherClassManagerActivity.this.f44815f.setVisibility(0);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(8);
                TeacherClassManagerActivity.this.m50325i7(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                TeacherClassManagerActivity.this.f44815f.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$u */
    public class C13063u extends AbstractC22114a<Result> {
        public C13063u(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            TeacherClassManagerActivity.this.m50288T7(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$v */
    public class C13064v implements InterfaceC22118e {
        public C13064v() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherClassManagerActivity.this.m50280P6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$w */
    public class RunnableC13065w implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13065w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TeacherClassManagerActivity.this.m50293V7();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$x */
    public class C13066x implements Observer<C35109t<DataModel<List<StudentIntegral>>>> {
        public C13066x() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<DataModel<List<StudentIntegral>>> response) {
            List<StudentIntegral> data;
            if (response.isSuccessful() && (data = response.m139286g().getData()) != null && !data.isEmpty()) {
                TeacherClassManagerActivity.this.m50347r8(data);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$y */
    public class ViewOnClickListenerC13067y implements View.OnClickListener {
        public ViewOnClickListenerC13067y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TeacherClassManagerActivity.this.m50299X7();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManagerActivity$z */
    public class C13068z extends ClickableSpan {
        public C13068z() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            TeacherClassManagerActivity.this.m50361x6();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(Color.parseColor("#0099ff"));
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G7 */
    public void m50266G7(final boolean refresh) {
        int i11;
        int i12;
        if (refresh || (i12 = this.f44822m) < 1) {
            this.f44815f.setVisibility(0);
            i11 = 1;
        } else {
            i11 = 1 + i12;
        }
        int i13 = this.f44826q;
        ((InterfaceC37478d) new C33346i().m135176k(new C13063u(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.h1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45211a.m50266G7(refresh);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(i13 == 2 ? C26117w.m106867s(this.f44832w) ? C40492a.m164711T(this.f44811b.f23564id, this.f44810a.f23564id, 0L, i11, 20, 1, "0") : C40492a.m164711T(this.f44811b.f23564id, this.f44810a.f23564id, 0L, i11, 20, 1, this.f44832w) : i13 == 0 ? C26117w.m106867s(this.f44830u) ? C40492a.m164719V(this.f44811b.f23564id, this.f44810a.f23564id, -1L, i11, 20, "0", this.f44826q) : C40492a.m164719V(this.f44811b.f23564id, this.f44810a.f23564id, -1L, i11, 20, this.f44830u, this.f44826q) : C26117w.m106867s(this.f44831v) ? C40492a.m164719V(this.f44811b.f23564id, this.f44810a.f23564id, -1L, i11, 20, "0", this.f44826q) : C40492a.m164719V(this.f44811b.f23564id, this.f44810a.f23564id, -1L, i11, 20, this.f44831v, this.f44826q)).observe(this, new C13062t(refresh));
    }

    /* renamed from: Z7 */
    public final void m50386Z7() {
        m50266G7(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B6 */
    public void m50257B6(ClassManageStudent student, int index, String scroe, String reason) {
        ((InterfaceC37478d) new C33346i().m135176k(new C13047i(this, new C13045h(student, index, scroe, reason))).m135169d(C32535s.a.f125886a, "https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154121Y(this.f44810a.f23564id, AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getPuid(), student.getUid(), scroe, reason).observe(this, new C13043g(index, student, scroe));
    }

    /* renamed from: D6 */
    private void m50259D6() {
        ClassManageInfo classManageInfo = this.f44816g;
        if (classManageInfo == null) {
            this.f44818i.setVisibility(0);
            return;
        }
        if (classManageInfo.getStudentCount() > 0 || !this.f44819j.isEmpty() || !this.f44820k.isEmpty()) {
            this.f44818i.setVisibility(8);
            return;
        }
        if (this.f44816g.getAddStudentBycouseSet() != 1) {
            this.f44818i.setText(C8207R.string.class_manager_empty_message_no_auth);
            return;
        }
        String string = getString(C8207R.string.class_manager_empty_message);
        int iIndexOf = string.indexOf(getString(C8207R.string.class_manager_empty_message_tag));
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new C13068z(), iIndexOf, string.length(), 33);
        this.f44818i.setText(spannableString);
        this.f44818i.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: D7 */
    private void m50260D7() {
        C6932e.m25629k(this, this.f44811b.f23564id, this, new C13059q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E7 */
    public void m50263E7() {
        if (this.f44808I != null) {
            m50314e8();
        } else {
            ((InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154055A(this.f44811b.f23564id, this.f44810a.f23564id, "").observe(this, new C13032a0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H6 */
    public void m50268H6(final ClassManageGroup group) {
        ((InterfaceC37478d) new C33346i().m135176k(new C13058p(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.j1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45219a.m50268H6(group);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154127a1(this.f44811b.f23564id, this.f44810a.f23564id, group.getGroupId()).observe(this, new C13057o(group));
    }

    /* renamed from: I7 */
    private void m50270I7(ClassManageGroup group) {
        Iterator<ClassManageGroup> it = this.f44819j.iterator();
        while (it.hasNext()) {
            ClassManageGroup next = it.next();
            if (next.getGroupId() == group.getGroupId()) {
                next.setGroupName(group.getGroupName());
                return;
            }
        }
    }

    /* renamed from: J7 */
    private void m50272J7(ClassManageStudent student) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f44810a);
        bundle.putParcelable("course", this.f44811b);
        bundle.putString("userId", student.getUid());
        bundle.putParcelable("authority", this.f44834y);
        ClassManageChooseGroupActivity.m48070y5(this, bundle, 65029);
    }

    /* renamed from: L6 */
    private void m50275L6(String name) {
        Intent intent = new Intent(this, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f44811b.f23564id);
        bundle.putString("clazzid", this.f44810a.f23564id);
        bundle.putString("clazzname", this.f44810a.name);
        bundle.putString("title", getString(C8207R.string.common_rename));
        intent.putExtras(bundle);
        startActivityForResult(intent, 65032);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N6 */
    public List<String> m50276N6() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = -10; i11 < 11; i11++) {
            arrayList.add(i11 + "");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N7 */
    public void m50277N7(ClassManageGroup group) {
        Bundle bundle = new Bundle();
        C12265d.m47318b().m47322e("course", this.f44811b);
        C12265d.m47318b().m47322e("clazz", this.f44810a);
        bundle.putParcelable("classInfo", this.f44816g);
        bundle.putParcelable("group", group);
        bundle.putParcelable("authority", this.f44834y);
        new Intent(this, (Class<?>) ClassStudentListFragment.class).putExtras(bundle);
        C8107h.m31048c(this, ClassStudentListFragment.class, bundle, 65026);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P6 */
    public void m50280P6() {
        if (this.f44834y == null) {
            C12315i.m47565A().m47602v(this.f44811b.f23564id, this, new C13064v()).observe(this, new C13051k());
        }
    }

    /* renamed from: Q6 */
    private List<String> m50281Q6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.class_student_sort_by_number));
        arrayList.add(getResources().getString(C8207R.string.class_student_sort_by_score));
        arrayList.add(getResources().getString(C8207R.string.class_student_sort_by_score_desc));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T6 */
    public C37627i m50287T6(String menu, int backgroundColor) {
        this.f44803D.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f44803D.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* renamed from: V6 */
    private List<String> m50292V6() {
        ArrayList arrayList = new ArrayList();
        for (ClassManageStudent classManageStudent : this.f44820k) {
            if (!C26117w.m106867s(classManageStudent.getUid())) {
                arrayList.add(classManageStudent.getUid());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V7 */
    public void m50293V7() {
        if (this.f44823n.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f44817h.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (this.f44821l.getItemCount() <= (iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition()) - this.f44817h.getHeaderCount() || iFindLastVisibleItemPosition <= 1) {
            this.f44823n.m31681c();
        } else {
            this.f44823n.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W6 */
    public UserFlower m50296W6(ClassManageStudent member) {
        if (this.f44829t == null) {
            return null;
        }
        return this.f44829t.m83497d(member.getUid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X7 */
    public void m50299X7() {
        this.f44819j.clear();
        this.f44822m = 0;
        m50364y7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y6 */
    public void m50301Y6(ClassManageGroup group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f44811b);
        bundle.putParcelable("class", this.f44810a);
        bundle.putParcelable("group", group);
        bundle.putInt("mode", 1);
        ClassManageGroupEditActivity.m48094t5(this, bundle, 65028);
    }

    /* renamed from: e8 */
    private void m50314e8() {
        DialogC7400c dialogC7400c = this.f44809J;
        if (dialogC7400c == null || dialogC7400c.isShowing()) {
            DialogC7400c dialogC7400c2 = new DialogC7400c(this);
            this.f44809J = dialogC7400c2;
            dialogC7400c2.m27486p(this.f44808I);
            this.f44809J.m27495y(this.f44810a.f23564id);
            this.f44809J.m27494x(this.f44810a.name);
            this.f44809J.m27496z(this.f44811b);
            this.f44809J.m27479A(this.f44811b.name);
            this.f44809J.m27481C(false);
            this.f44809J.m27482D(false);
            this.f44809J.show();
        } else {
            this.f44809J.m27495y(this.f44810a.f23564id);
            this.f44809J.m27494x(this.f44810a.name);
            this.f44809J.show();
        }
        this.f44809J.m27480B(new C13034b0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f7 */
    public void m50316f7(CourseQrCode data) {
        this.f44808I = data;
        m50314e8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g8 */
    public void m50319g8(ClassManageGroup group) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.class_manage_dismiss_group);
        customerDialog.m24869N(getString(C8207R.string.grouplist_Dismiss), new DialogInterfaceOnClickListenerC13053l(group)).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h8 */
    public void m50322h8() {
        if (this.f44807H == null) {
            C40279a c40279a = new C40279a();
            this.f44807H = c40279a;
            c40279a.m163562l(this, m50281Q6(), true);
            this.f44807H.m163572v(0);
            this.f44807H.m163574x(new C13037d());
        }
        this.f44807H.m163576z(this.f44813d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i8 */
    public void m50326i8(int type) {
        this.f44826q = type;
        m50299X7();
    }

    /* renamed from: j7 */
    private void m50329j7() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f44823n = loadMoreFooter;
        this.f44817h.m131409b(loadMoreFooter);
        this.f44817h.setLoadMoreView(this.f44823n);
        this.f44817h.setAutoLoadMore(true);
        this.f44823n.mo31679a(this.f44804E);
        this.f44817h.setLoadMoreListener(this.f44804E);
        this.f44823n.m31681c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k8 */
    public void m50332k8(ClassManageStudent student) {
        String[] strArr = {"0"};
        int[] iArr = {10};
        EditStudentScoreCustomerDialog editStudentScoreCustomerDialog = new EditStudentScoreCustomerDialog(this);
        editStudentScoreCustomerDialog.m50913C(new DialogInterfaceOnClickListenerC13039e(strArr, iArr, editStudentScoreCustomerDialog));
        editStudentScoreCustomerDialog.show();
        editStudentScoreCustomerDialog.m50917G(strArr[0]);
        editStudentScoreCustomerDialog.m50912B(new DialogInterfaceOnClickListenerC13041f(student, iArr, strArr, editStudentScoreCustomerDialog));
    }

    /* renamed from: m7 */
    private void m50335m7() {
        this.f44812c.setOnClickListener(new ViewOnClickListenerC13054l0(this, null));
        this.f44821l.m50254s(this.f44806G);
        this.f44817h.addOnScrollListener(new C13044g0());
    }

    /* renamed from: o8 */
    private void m50340o8(ClassManageStudent student, String score) {
        if (student == null || C26117w.m106867s(score)) {
            return;
        }
        try {
            for (ClassManageStudent classManageStudent : this.f44820k) {
                if (C26117w.m106852d(classManageStudent.getUid(), student.getUid())) {
                    classManageStudent.setIntegral(Integer.parseInt(score) + classManageStudent.getIntegral());
                    this.f44821l.notifyDataSetChanged();
                    return;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: p7 */
    private void m50342p7() {
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f44814e = button;
        button.setVisibility(8);
        this.f44812c = findViewById(C8207R.id.btnLeft);
        this.f44813d = (TextView) findViewById(C8207R.id.tvTitle);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f44815f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f44817h = (SwipeRecyclerView) findViewById(C8207R.id.rvView);
        this.f44818i = (TextView) findViewById(C8207R.id.tvEmptyMessage);
        View viewFindViewById2 = findViewById(C8207R.id.reload);
        this.f44825p = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        findViewById(C8207R.id.tvEmptyMessage).setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r7 */
    public boolean m50346r7() {
        return this.f44811b.charge == 1;
    }

    /* renamed from: s8 */
    private void m50350s8(List<ClassManageStudent> list) {
        new C12314h().m47564b(this.f44811b.f23564id, this.f44810a.f23564id, list).observe(this, new C13066x());
    }

    /* renamed from: v7 */
    public static void m50357v7(Context context, String classId, String courseId, String className, int isMirror) {
        Bundle bundle = new Bundle();
        bundle.putString("classId", classId);
        bundle.putString("courseId", courseId);
        bundle.putString(PushClientConstants.TAG_CLASS_NAME, className);
        bundle.putInt("isMirror", isMirror);
        Intent intent = new Intent(context, (Class<?>) TeacherClassManagerActivity.class);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: w6 */
    private void m50359w6(ClassManageGroup group) {
        if (this.f44819j.isEmpty()) {
            ClassManageGroup classManageGroup = new ClassManageGroup();
            classManageGroup.setType(1);
            this.f44819j.add(classManageGroup);
            this.f44819j.add(group);
            if (this.f44820k.isEmpty()) {
                return;
            }
            ClassManageGroup classManageGroup2 = new ClassManageGroup();
            classManageGroup2.setGroupId(0L);
            classManageGroup2.setType(2);
            classManageGroup2.setGroupName("未分组");
            classManageGroup2.setGroupStudentCount(this.f44816g.getStudentCount());
            this.f44819j.add(classManageGroup2);
            return;
        }
        int size = this.f44819j.size() - 1;
        while (true) {
            if (size < 0) {
                size = -1;
                break;
            }
            ClassManageGroup classManageGroup3 = this.f44819j.get(size);
            if (classManageGroup3.getGroupId() == 0 && classManageGroup3.getType() == 2) {
                break;
            } else {
                size--;
            }
        }
        if (size != -1) {
            this.f44819j.add(size, group);
        } else {
            this.f44819j.add(group);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x6 */
    public void m50361x6() {
        Bundle bundle = new Bundle();
        bundle.putString("classId", this.f44810a.f23564id);
        bundle.putString("courseId", this.f44811b.f23564id);
        bundle.putString("courseAuthName", this.f44811b.teacherfactor);
        bundle.putInt("memberType", 0);
        bundle.putBoolean("needVerification", false);
        bundle.putBoolean("chooseGroup", true);
        bundle.putString("pageTitle", getString(C8207R.string.pcenter_notes_group_new_member));
        Intent intent = new Intent(this, (Class<?>) AddStudentActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65024);
    }

    /* renamed from: x7 */
    public static void m50362x7(Context context, String classId, String courseId, String className, int isMirror, CourseAuthority authority) {
        Bundle bundle = new Bundle();
        bundle.putString("classId", classId);
        bundle.putString("courseId", courseId);
        bundle.putString(PushClientConstants.TAG_CLASS_NAME, className);
        bundle.putInt("isMirror", isMirror);
        bundle.putParcelable("authority", authority);
        Intent intent = new Intent(context, (Class<?>) TeacherClassManagerActivity.class);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y7 */
    public void m50364y7() {
        ((InterfaceC37478d) new C33346i().m135176k(new C13061s(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.i1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45215a.m50364y7();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154154j1(this.f44811b.f23564id, this.f44810a.f23564id, "t").observe(this, new C13060r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z6 */
    public void m50366z6() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f44810a);
        bundle.putParcelable("course", this.f44811b);
        bundle.putInt("mode", 2);
        C8107h.m31048c(this, ClassBatchScoreEditFragment.class, bundle, 65040);
    }

    /* renamed from: A6 */
    public final void m50367A6(ClassManageStudent student) {
        ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154130b1(this.f44811b.f23564id, student.getUid()).mo160392i(new C13035c(student));
    }

    /* renamed from: F6 */
    public final void m50369F6() {
        if (C26117w.m106867s(this.f44810a.chatid)) {
            m50385Z6();
            return;
        }
        Intent intent = new Intent(this, (Class<?>) CourseChatActivity.class);
        ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(this).m33903s0(this.f44810a, true);
        intent.putExtra("chatCourseInfo", chatCourseInfoM33903s0);
        intent.putExtra("imGroupName", chatCourseInfoM33903s0.getChatid());
        intent.putExtra(C10883e.f36843a, C10883e.f36873p);
        CourseChatActivity.m36568Zb(this, intent);
    }

    /* renamed from: F7 */
    public void m50370F7() {
        if (this.f44829t == null) {
            C21127j c21127j = new C21127j(this, getSupportLoaderManager());
            this.f44829t = c21127j;
            c21127j.m83501h(new C13038d0());
        }
        ArrayList arrayList = new ArrayList();
        if (this.f44820k != null) {
            arrayList.addAll(m50292V6());
        }
    }

    /* renamed from: G6 */
    public final void m50371G6(final ClassManageStudent student) {
        ((InterfaceC37478d) new C33346i().m135176k(new C13056n(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.k1
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45223a.m50371G6(student);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154061C(this.f44811b.f23564id, this.f44810a.f23564id, student.getPersonId()).observe(this, new C13055m(student));
    }

    /* renamed from: K6 */
    public final void m50372K6() {
        Intent intent = new Intent(this, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f44811b.f23564id);
        bundle.putString("clazzid", this.f44810a.f23564id);
        bundle.putString("clazzname", this.f44810a.name);
        bundle.putString("title", getString(C8207R.string.teacher_class_name));
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: K7 */
    public final void m50373K7(String item) {
        if (C26117w.m106852d(item, getString(C8207R.string.class_manager_new_group))) {
            m50384X6();
            return;
        }
        if (C26117w.m106852d(item, getString(C8207R.string.class_manager_add_student))) {
            m50361x6();
            return;
        }
        if (C26117w.m106852d(item, getString(C8207R.string.common_batch_edit))) {
            m50375M6();
            return;
        }
        if (C26117w.m106852d(item, getString(C8207R.string.class_manager_class_setting))) {
            m50374L7();
        } else if (C26117w.m106852d(item, getString(C8207R.string.class_manager_activity_report))) {
            m50376M7();
        } else if (C26117w.m106852d(item, getString(C8207R.string.class_manage_batch_scoring))) {
            m50366z6();
        }
    }

    /* renamed from: L7 */
    public final void m50374L7() {
        ClassManageInfo classManageInfo = this.f44816g;
        if (classManageInfo == null) {
            return;
        }
        if (classManageInfo.getAlertClazzDetail() != 1) {
            C6518a.m23606k(this, "暂无操作权限").m23623s();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f44810a);
        bundle.putParcelable("course", C6932e.m25627i(this.f44811b.f23564id));
        bundle.putParcelable("classInfo", this.f44816g);
        ClassManageInfoActivity.m48118J5(this, bundle, 65030);
    }

    /* renamed from: M6 */
    public final void m50375M6() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f44810a);
        bundle.putParcelable("course", this.f44811b);
        bundle.putParcelable("classInfo", this.f44816g);
        bundle.putInt("mode", 3);
        new Intent(this, (Class<?>) ClassManageChooseAndEditStudentFragment.class).putExtras(bundle);
        C8107h.m31048c(this, ClassManageChooseAndEditStudentFragment.class, bundle, 65031);
    }

    /* renamed from: O7 */
    public final void m50377O7() {
        Clazz clazz = this.f44810a;
        if (clazz == null || C26117w.m106867s(clazz.chatid)) {
            return;
        }
        C6934g.m25647g().m25668k(this, this.f44810a, false);
    }

    /* renamed from: P7 */
    public final void m50378P7() {
        Clazz clazz = this.f44810a;
        NewTeacherClassGroupManagerActivity.m45421T6(this, clazz.f23564id, this.f44811b.f23564id, clazz.name, this.f44834y, 65033);
    }

    /* renamed from: R6 */
    public final String m50380R6(ClassManageStudent student) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObjectM50381S6 = m50381S6(student);
            if (jSONObjectM50381S6 != null) {
                jSONArray.put(jSONObjectM50381S6);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("memberInfo", jSONArray);
            return jSONObject.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: S6 */
    public final JSONObject m50381S6(ClassManageStudent person) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", person.getUid());
            jSONObject.put("personId", person.getPersonId());
            jSONObject.put("name", person.getName());
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: U6 */
    public final List<String> m50382U6() {
        ArrayList arrayList = new ArrayList();
        CourseAuthority courseAuthority = this.f44834y;
        if (courseAuthority != null && courseAuthority.getClazzManage() == 1) {
            arrayList.add(getString(C8207R.string.class_manage_batch_scoring));
        }
        return arrayList;
    }

    /* renamed from: X6 */
    public final void m50384X6() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f44811b);
        bundle.putParcelable("class", this.f44810a);
        bundle.putInt("mode", 2);
        ClassManageGroupEditActivity.m48094t5(this, bundle, 65027);
    }

    /* renamed from: Z6 */
    public final void m50385Z6() {
        Intent intent = new Intent(this, (Class<?>) OnKeyChatActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", C6932e.m25626h(this.f44811b));
        bundle.putParcelable("clazz", this.f44810a);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: c8 */
    public final void m50387c8() {
        Bundle bundle = new Bundle();
        C12265d.m47318b().m47322e("course", this.f44811b);
        C12265d.m47318b().m47322e("clazz", this.f44810a);
        bundle.putParcelable("classInfo", this.f44816g);
        bundle.putParcelable("authority", this.f44834y);
        bundle.putInt("option", 2);
        bundle.putInt(ClassStudentListFragment.f43068T, 1);
        bundle.putInt("from", 1);
        ClassManageSearchActivity.m48162n5(this, bundle, 65025);
    }

    /* renamed from: d8 */
    public final void m50388d8() {
        this.f44813d.setSingleLine(false);
        this.f44813d.setMaxLines(2);
        this.f44813d.setEllipsize(TextUtils.TruncateAt.END);
        Clazz clazz = this.f44810a;
        if (clazz == null || C26117w.m106867s(clazz.name)) {
            return;
        }
        if (this.f44810a.name.length() >= 8) {
            this.f44813d.setTextSize(14.0f);
        } else {
            this.f44813d.setTextSize(18.0f);
        }
        this.f44813d.setText(this.f44810a.name);
    }

    /* renamed from: f8 */
    public final void m50389f8(ClassManageStudent student) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.course_delete_student_message);
        customerDialog.m24869N(getString(C8207R.string.delete_student_from_class), new DialogInterfaceOnClickListenerC13049j(student)).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
    }

    /* renamed from: k7 */
    public final void m50391k7() {
        StiffSearchBar stiffSearchBar = new StiffSearchBar(this);
        stiffSearchBar.setOnClickListener(new ViewOnClickListenerC13048i0());
        this.f44817h.m131410c(stiffSearchBar);
        ClassManageHeaderView classManageHeaderView = new ClassManageHeaderView(this);
        this.f44828s = classManageHeaderView;
        classManageHeaderView.setCourseAuthority(this.f44834y);
        this.f44828s.setOnTeacherClassManagerHeadViewListener(new C13050j0());
        this.f44817h.m131410c(this.f44828s);
    }

    /* renamed from: l8 */
    public final void m50392l8() {
        if (C26117w.m106867s(this.f44810a.chatid)) {
            return;
        }
        C8768q1 c8768q1M33733O0 = C8768q1.m33733O0(this);
        Clazz clazz = this.f44810a;
        if (clazz != null) {
            this.f44827r.m26040c(c8768q1M33733O0.m33866b0(clazz.chatid));
        }
    }

    /* renamed from: m8 */
    public final void m50393m8(ClassManageStudent student, String score) {
        if (student == null || C26117w.m106867s(score)) {
            return;
        }
        try {
            for (ClassManageStudent classManageStudent : this.f44820k) {
                if (C26117w.m106852d(classManageStudent.getUid(), student.getUid())) {
                    classManageStudent.setAddScore(Integer.parseInt(score) + classManageStudent.getAddScore());
                    this.f44821l.notifyDataSetChanged();
                    return;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        r2.setIntegral(java.lang.Integer.parseInt(r5));
        r4.f44821l.notifyDataSetChanged();
     */
    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.InterfaceC8100a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onReceiveMessage(int what, Bundle message) {
        if (what == 14720 && message != null) {
            try {
                String string = message.getString("value");
                if (C26117w.m106867s(string)) {
                    return true;
                }
                JSONObject jSONObject = new JSONObject(string);
                String strOptString = jSONObject.optString("typeflag");
                String strOptString2 = jSONObject.optString(C39569b.a.f143600m);
                if (C26117w.m106852d(C23252g.f85761n, strOptString)) {
                    JSONObject jSONObject2 = new JSONObject(strOptString2);
                    String strOptString3 = jSONObject2.optString("uid");
                    jSONObject2.optString("loginName");
                    String strOptString4 = jSONObject2.optString("integral");
                    Iterator<ClassManageStudent> it = this.f44820k.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ClassManageStudent next = it.next();
                        if (C26117w.m106852d(next.getUid(), strOptString3)) {
                            break;
                        }
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return true;
    }

    /* renamed from: u7 */
    public final boolean m50395u7() {
        int i11 = this.f44811b.role;
        return i11 == 1 || i11 == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R7 */
    public void m50283R7(ClassManageStudent student) {
        if (C26117w.m106867s(student.getUrl())) {
            return;
        }
        C6934g.m25647g().m25674q(this, "", 2, C40492a.m164782i2(this.f44810a.f23564id, this.f44811b.f23564id, student.getUid(), "t", C37768e.m155323q(this).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f44811b.f23564id)));
    }

    /* renamed from: S7 */
    private void m50284S7(Result result) {
        if (C26117w.m106865q(result.getRawData())) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(result.getRawData()).optJSONArray("data");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                CourseQrCode courseQrCode = (CourseQrCode) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), CourseQrCode.class);
                result.setStatus(1);
                result.setData(courseQrCode);
            } else {
                result.setStatus(0);
                result.setMessage("获取课程二维码出错");
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T7 */
    public void m50288T7(Result result) {
        String rawData = result.getRawData();
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                int iOptInt = jSONObject.optInt("result");
                result.setStatus(iOptInt);
                if (iOptInt == 1) {
                    result.setData((ClassStudentListData) C41243d.m166798a().m107936s(jSONObject.optString("data"), DataParser.type(ClassStudentListData.class, ClassManageStudent.class)));
                    if (result.getData() == null) {
                        result.setData(new ClassStudentListData());
                        return;
                    }
                    return;
                }
                result.setMessage(jSONObject.optString("msg"));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c7 */
    public void m50309c7(CourseBaseResponse data, ClassManageStudent student, String score) {
        if (data.getResult() == 1) {
            m50340o8(student, score);
        } else {
            C6518a.m23606k(this, data.getMsg()).m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e7 */
    public void m50313e7(Result data) {
        if (data.getStatus() == 1) {
            ClassManageInfo classManageInfo = (ClassManageInfo) data.getData();
            this.f44816g = classManageInfo;
            if (classManageInfo == null) {
                return;
            }
            this.f44819j.clear();
            List<ClassManageGroup> group = this.f44816g.getGroup();
            if (group != null && !group.isEmpty()) {
                m50356v6(group);
            }
            if (this.f44816g.getStudentCount() > 0) {
                m50266G7(true);
            } else {
                this.f44820k.clear();
            }
            m50259D6();
            ClassManageHeaderView classManageHeaderView = this.f44828s;
            if (classManageHeaderView != null) {
                classManageHeaderView.setClassInfo(this.f44816g);
            }
            this.f44821l.notifyDataSetChanged();
            return;
        }
        this.f44825p.setVisibility(0);
        this.f44825p.setOnClickListener(new ViewOnClickListenerC13067y());
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h7 */
    public void m50321h7(CourseBaseResponse data, ClassManageGroup group) {
        if (data.isStatus()) {
            m50299X7();
        } else {
            C6518a.m23606k(this, data.getMsg()).m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i7 */
    public void m50325i7(Result data) {
        if (data.getStatus() == 1) {
            ClassStudentListData classStudentListData = (ClassStudentListData) data.getData();
            this.f44822m = classStudentListData.getPage();
            int i11 = this.f44826q;
            if (i11 == 2) {
                this.f44832w = classStudentListData.getLastClazzPersonId();
            } else if (i11 == 0) {
                this.f44830u = classStudentListData.getLastClazzPersonId();
            } else {
                this.f44831v = classStudentListData.getLastClazzPersonId();
            }
            List<ClassManageStudent> list = classStudentListData.getList();
            m50350s8(list);
            if (this.f44822m <= 1) {
                this.f44820k.clear();
                if (list != null && !list.isEmpty()) {
                    ClassManageStudent classManageStudent = new ClassManageStudent();
                    classManageStudent.setType(1);
                    this.f44820k.add(classManageStudent);
                }
            }
            this.f44820k.addAll(list);
            if (this.f44835z) {
                this.f44835z = false;
                m50394p8(this.f44800A);
            }
            m50259D6();
            this.f44821l.notifyDataSetChanged();
            if (this.f44822m >= classStudentListData.getPageCount()) {
                this.f44817h.m131417o(false, false);
                this.f44823n.mo31685g(false, false);
            } else {
                this.f44817h.m131417o(false, true);
                this.f44823n.mo31685g(false, true);
            }
            this.f44824o.postDelayed(new RunnableC13065w(), 100L);
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    private void initData() {
        m50388d8();
        TeacherClassManageAdapter teacherClassManageAdapter = new TeacherClassManageAdapter(this, this.f44819j, this.f44820k);
        this.f44821l = teacherClassManageAdapter;
        teacherClassManageAdapter.m50253r(2);
        EventBus.getDefault().register(this);
        m50391k7();
        m50329j7();
        this.f44817h.setLayoutManager(new LinearLayoutManager(this));
        this.f44817h.setSwipeMenuCreator(this.f44802C);
        this.f44817h.setOnItemMenuClickListener(this.f44801B);
        this.f44817h.setAdapter(this.f44821l);
        m50364y7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j8 */
    public void m50330j8(String uId) {
        Intent intentM101054a = C24702w.m101054a(this, uId);
        ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(this).m33903s0(this.f44810a, false);
        if (chatCourseInfoM33903s0 != null) {
            intentM101054a.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM101054a.putExtra("clazzData", chatCourseInfoM33903s0);
        }
        startActivity(intentM101054a);
    }

    /* renamed from: o7 */
    private boolean m50339o7() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return false;
        }
        String string = extras.getString("classId");
        String string2 = extras.getString("courseId");
        String string3 = extras.getString(PushClientConstants.TAG_CLASS_NAME);
        this.f44833x = extras.getInt("isMirror");
        this.f44834y = (CourseAuthority) extras.getParcelable("authority");
        if (C26117w.m106867s(string) || C26117w.m106867s(string2)) {
            return false;
        }
        Clazz clazz = new Clazz();
        this.f44810a = clazz;
        clazz.f23564id = string;
        clazz.name = string3;
        Course course = new Course();
        this.f44811b = course;
        course.f23564id = string2;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r8 */
    public void m50347r8(List<StudentIntegral> studentIntegralList) {
        for (StudentIntegral studentIntegral : studentIntegralList) {
            Iterator<ClassManageStudent> it = this.f44820k.iterator();
            while (true) {
                if (it.hasNext()) {
                    ClassManageStudent next = it.next();
                    if (C26117w.m106852d(studentIntegral.getUid(), next.getUid())) {
                        next.setIntegral(studentIntegral.getScore());
                        break;
                    }
                }
            }
        }
        this.f44821l.notifyDataSetChanged();
    }

    /* renamed from: C6 */
    public final void m50368C6(ClassManageStudent student) {
        try {
            if (student.getRole() == 3) {
                m50367A6(student);
            } else {
                ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154189v0(this.f44810a.f23564id, this.f44811b.f23564id, "2", m50380R6(student)).mo160392i(new C13033b(student));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: M7 */
    public final void m50376M7() {
        C6934g.m25647g().m25674q(this, "", 2, C40492a.m164831s1(this.f44810a.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f44811b.f23564id));
    }

    /* renamed from: Q7 */
    public final void m50379Q7(ClassManageStudent student) {
        C6934g.m25647g().m25674q(this, "", 2, C40492a.m164777h2(this.f44810a.f23564id, student.getUid()));
    }

    /* renamed from: U7 */
    public final void m50383U7() {
        List<String> listM50382U6 = m50382U6();
        if (listM50382U6 != null && !listM50382U6.isEmpty()) {
            C26167c c26167c = new C26167c();
            c26167c.m107249c(this, listM50382U6);
            c26167c.m107257k(this.f44814e, 53);
            c26167c.m107256j(new C13036c0(c26167c));
        }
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
        if (!C26117w.m106867s(strM50859b) && C26117w.m106852d(strM50858a, this.f44810a.f23564id)) {
            this.f44810a.name = strM50859b;
            m50388d8();
            this.f44816g.setClazzName(strM50859b);
            this.f44828s.setClassInfo(this.f44816g);
            DialogC7400c dialogC7400c = this.f44809J;
            if (dialogC7400c != null && dialogC7400c.isShowing()) {
                this.f44809J.m27494x(this.f44810a.name);
            }
        }
    }

    /* renamed from: g7 */
    public final void m50390g7(CourseBaseResponse data, ClassManageStudent student) {
        if (data.isStatus()) {
            m50299X7();
            EventBus eventBus = EventBus.getDefault();
            Clazz clazz = this.f44810a;
            eventBus.post(new C37748b(clazz.f23564id, clazz.name));
            C21097f.m83252H().m83271K(this, this);
            return;
        }
        C6518a.m23606k(this, data.getMsg()).m23623s();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        boolean booleanExtra;
        ClassManageInfo classManageInfo;
        ClassManageGroup classManageGroup;
        ClassManageGroup classManageGroup2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65024) {
            if (resultCode == -1) {
                m50299X7();
                EventBus eventBus = EventBus.getDefault();
                Clazz clazz = this.f44810a;
                eventBus.post(new C37748b(clazz.f23564id, clazz.name));
                C21097f.m83252H().m83271K(this, this);
                return;
            }
            return;
        }
        if (requestCode == 65025) {
            if (resultCode == -1) {
                m50299X7();
                return;
            }
            return;
        }
        if (requestCode == 65027) {
            if (resultCode == -1 && data != null && (classManageGroup2 = (ClassManageGroup) data.getParcelableExtra("group")) != null) {
                m50359w6(classManageGroup2);
                m50259D6();
                this.f44821l.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 65028) {
            if (resultCode == -1 && data != null && (classManageGroup = (ClassManageGroup) data.getParcelableExtra("group")) != null) {
                m50270I7(classManageGroup);
                this.f44821l.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 65029) {
            if (resultCode == -1) {
                m50299X7();
                return;
            }
            return;
        }
        if (requestCode == 65030) {
            if (resultCode == -1 && data != null && (classManageInfo = (ClassManageInfo) data.getParcelableExtra("classInfo")) != null) {
                this.f44816g = classManageInfo;
                this.f44813d.setText(classManageInfo.getClazzName());
                return;
            }
            return;
        }
        if (requestCode == 65026) {
            if (resultCode == -1 && data != null && data.getBooleanExtra("isChanged", false)) {
                m50299X7();
                return;
            }
            return;
        }
        if (requestCode == 65031) {
            if (resultCode == -1) {
                m50299X7();
                return;
            }
            return;
        }
        if (requestCode == 65033) {
            if (resultCode == -1 && data != null && (booleanExtra = data.getBooleanExtra("isScoreChange", false))) {
                this.f44835z = booleanExtra;
                ArrayList<ClassManageStudent> parcelableArrayListExtra = data.getParcelableArrayListExtra("mStudentList");
                if (parcelableArrayListExtra != null) {
                    this.f44800A = parcelableArrayListExtra;
                    m50394p8(parcelableArrayListExtra);
                }
            }
            m50364y7();
            return;
        }
        if (requestCode == 65040 && resultCode == -1 && data != null) {
            Iterator it = data.getParcelableArrayListExtra("mStudentList").iterator();
            while (it.hasNext()) {
                ClassManageStudent classManageStudent = (ClassManageStudent) it.next();
                Iterator<ClassManageStudent> it2 = this.f44820k.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ClassManageStudent next = it2.next();
                        if (C26117w.m106852d(next.getUid(), classManageStudent.getUid())) {
                            next.setIntegral(classManageStudent.getIntegral());
                            break;
                        }
                    }
                }
            }
            this.f44821l.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_teacher_class_manager);
        if (!m50339o7()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        m50342p7();
        m50260D7();
        m50280P6();
        initData();
        m50335m7();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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

    /* renamed from: p8 */
    public final void m50394p8(List<ClassManageStudent> studentList) {
        for (ClassManageStudent classManageStudent : studentList) {
            Iterator<ClassManageStudent> it = this.f44820k.iterator();
            while (true) {
                if (it.hasNext()) {
                    ClassManageStudent next = it.next();
                    if (C26117w.m106852d(classManageStudent.getUid(), next.getUid())) {
                        next.setIntegral(classManageStudent.getIntegral());
                        break;
                    }
                }
            }
        }
        this.f44821l.notifyDataSetChanged();
    }

    @Subscribe
    public void refreshClazzChatId(C11923c event) {
        Clazz clazzM45861a = event.m45861a();
        if (clazzM45861a != null) {
            this.f44810a.chatid = clazzM45861a.chatid;
        }
    }

    @Subscribe
    public void reloadData(C38148a event) {
        m50299X7();
    }

    /* renamed from: y6 */
    public final void m50396y6() {
        C6335d.m22919d().m23008u().mo22935D("addMemberCommon....");
        Intent intent = new Intent();
        JSONObject jSONObject = new JSONObject();
        intent.putExtra("onlyChoicePerson", true);
        try {
            jSONObject.put("showContact", 1);
            jSONObject.put("showStructures", 1);
            jSONObject.put("choosePerson", 1);
            jSONObject.put("multiple", 1);
            jSONObject.put("isShowSelAll", 1);
            jSONObject.put("fid", AccountManager.m97946E().m97969F().getFid());
            jSONObject.put("courseId", this.f44811b.f23564id);
            jSONObject.put("classId", this.f44810a.f23564id);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22935D("-addMemberCommon-e" + e11);
        }
        intent.putExtra("memberType", 0);
        intent.putParcelableArrayListExtra("selectedCommonReceiver", new ArrayList<>());
        intent.putExtra("jsonValue", jSONObject.toString());
        intent.putExtra("fromCourseAddMember", true);
        intent.putExtra("classChat", true);
        intent.putExtra("fid_mu", AccountManager.m97946E().m97969F().getFid());
        SelReceiverModuleActivity.m76960U5(this, intent.getExtras(), 65024);
    }

    /* renamed from: v6 */
    private void m50356v6(List<ClassManageGroup> groups) {
    }

    /* renamed from: E6 */
    private void m50262E6() {
    }
}
