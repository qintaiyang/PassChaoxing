package com.chaoxing.mobile.course.p225ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.common.model.ClassStudentListData;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.bean.ClazzGroupPlan;
import com.chaoxing.mobile.course.p225ui.DialogC11937q;
import com.chaoxing.mobile.course.p225ui.adapter.NewTeacherClassGroupManageAdapter;
import com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.C12275i;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.ClassManageGroup;
import com.chaoxing.mobile.fanya.model.ClassManageInfo;
import com.chaoxing.mobile.fanya.model.ClassManageStudent;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.StudentIntegral;
import com.chaoxing.mobile.fanya.p229ui.AddStudentActivity;
import com.chaoxing.mobile.fanya.p229ui.C13224v0;
import com.chaoxing.mobile.fanya.p229ui.ClassBatchScoreEditFragment;
import com.chaoxing.mobile.fanya.p229ui.ClassManageChooseAndEditStudentFragment;
import com.chaoxing.mobile.fanya.p229ui.ClassManageChooseGroupActivity;
import com.chaoxing.mobile.fanya.p229ui.ClassManageGroupEditActivity;
import com.chaoxing.mobile.fanya.p229ui.ClassStudentListFragment;
import com.chaoxing.mobile.fanya.persistence.C12314h;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.fanya.view.C13268a;
import com.chaoxing.mobile.fanya.view.EditStudentScoreCustomerDialog;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.jsprotocal.web.C23252g;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.vivo.push.PushClientConstants;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import ml.C37768e;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p065ce.C3185a;
import p1063wv.C41243d;
import p678j9.C35109t;
import p746lm.InterfaceC37478d;
import p814oh.C38148a;
import p921rh.C39569b;
import p963tb.C40267b;
import p983ub.C40492a;
import pg.C38990b;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NewTeacherClassGroupManagerActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: J */
    public static final int f40349J = 65024;

    /* renamed from: K */
    public static final int f40350K = 65025;

    /* renamed from: L */
    public static final int f40351L = 65026;

    /* renamed from: M */
    public static final int f40352M = 65027;

    /* renamed from: N */
    public static final int f40353N = 65028;

    /* renamed from: O */
    public static final int f40354O = 65029;

    /* renamed from: P */
    public static final int f40355P = 65030;

    /* renamed from: Q */
    public static final int f40356Q = 65031;

    /* renamed from: R */
    public static final int f40357R = 65032;

    /* renamed from: S */
    public static final int f40358S = 65033;

    /* renamed from: T */
    public static final int f40359T = 65040;

    /* renamed from: U */
    public static final int f40360U = 65041;

    /* renamed from: V */
    public static final int f40361V = 20;

    /* renamed from: W */
    public static final int f40362W = 0;

    /* renamed from: X */
    public static final int f40363X = 1;

    /* renamed from: Y */
    public static final int f40364Y = 2;

    /* renamed from: I */
    public C40279a f40373I;

    /* renamed from: a */
    public Clazz f40374a;

    /* renamed from: b */
    public Course f40375b;

    /* renamed from: c */
    public View f40376c;

    /* renamed from: d */
    public CToolbar f40377d;

    /* renamed from: e */
    public ClassManageInfo f40378e;

    /* renamed from: f */
    public ArrayList<ClazzGroupPlan> f40379f;

    /* renamed from: g */
    public SwipeRecyclerView f40380g;

    /* renamed from: h */
    public TextView f40381h;

    /* renamed from: k */
    public NewTeacherClassGroupManageAdapter f40384k;

    /* renamed from: l */
    public int f40385l;

    /* renamed from: m */
    public ListFooter f40386m;

    /* renamed from: o */
    public View f40388o;

    /* renamed from: q */
    public C21127j f40390q;

    /* renamed from: r */
    public String f40391r;

    /* renamed from: s */
    public String f40392s;

    /* renamed from: t */
    public String f40393t;

    /* renamed from: u */
    public CourseAuthority f40394u;

    /* renamed from: v */
    public ClazzGroupPlan f40395v;

    /* renamed from: w */
    public DialogC11937q f40396w;

    /* renamed from: x */
    public ClazzGroupPlan f40397x;

    /* renamed from: i */
    public ArrayList<ClassManageGroup> f40382i = new ArrayList<>();

    /* renamed from: j */
    public ArrayList<ClassManageStudent> f40383j = new ArrayList<>();

    /* renamed from: n */
    public Handler f40387n = new Handler();

    /* renamed from: p */
    public int f40389p = 2;

    /* renamed from: y */
    public ArrayList<ClassManageStudent> f40398y = new ArrayList<>();

    /* renamed from: z */
    public boolean f40399z = false;

    /* renamed from: A */
    public CToolbar.InterfaceC8173c f40365A = new C11765e0();

    /* renamed from: B */
    public C3185a.c f40366B = new C11767f0();

    /* renamed from: C */
    public InterfaceC37621c f40367C = new C11769g0();

    /* renamed from: D */
    public InterfaceC37623e f40368D = new C11775j0();

    /* renamed from: E */
    public InterfaceC37626h f40369E = new C11756a();

    /* renamed from: F */
    public Paint f40370F = new Paint();

    /* renamed from: G */
    public BaseArrayRecyclerViewAdapter.InterfaceC12227c f40371G = new C11762d();

    /* renamed from: H */
    public NewTeacherClassGroupManageAdapter.InterfaceC11886e f40372H = new C11764e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$a */
    public class C11756a implements InterfaceC37626h {
        public C11756a() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            int itemViewType = NewTeacherClassGroupManagerActivity.this.f40384k.getItemViewType(position);
            if (NewTeacherClassGroupManagerActivity.this.f40394u == null || NewTeacherClassGroupManagerActivity.this.f40394u.getClazzManage() != 1) {
                return;
            }
            if (itemViewType == NewTeacherClassGroupManageAdapter.ITEM_TYPE.TYPE_GROUP_SLIDE.ordinal()) {
                NewTeacherClassGroupManagerActivity newTeacherClassGroupManagerActivity = NewTeacherClassGroupManagerActivity.this;
                swipeRightMenu.m154641a(newTeacherClassGroupManagerActivity.m45400A6(newTeacherClassGroupManagerActivity.getString(C8207R.string.common_rename), NewTeacherClassGroupManagerActivity.this.getResources().getColor(C8207R.color.common_stick)));
                NewTeacherClassGroupManagerActivity newTeacherClassGroupManagerActivity2 = NewTeacherClassGroupManagerActivity.this;
                swipeRightMenu.m154641a(newTeacherClassGroupManagerActivity2.m45400A6(newTeacherClassGroupManagerActivity2.getString(C8207R.string.grouplist_Dismiss), NewTeacherClassGroupManagerActivity.this.getResources().getColor(C8207R.color.common_delete)));
                return;
            }
            if (itemViewType == NewTeacherClassGroupManageAdapter.ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_MOVE.ordinal()) {
                NewTeacherClassGroupManagerActivity newTeacherClassGroupManagerActivity3 = NewTeacherClassGroupManagerActivity.this;
                swipeRightMenu.m154641a(newTeacherClassGroupManagerActivity3.m45400A6(newTeacherClassGroupManagerActivity3.getString(C8207R.string.common_move), NewTeacherClassGroupManagerActivity.this.getResources().getColor(C8207R.color.common_stick)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$a0 */
    public class ViewOnClickListenerC11757a0 implements View.OnClickListener {
        public ViewOnClickListenerC11757a0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NewTeacherClassGroupManagerActivity.this.m45493m7();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$b */
    public class C11758b extends RecyclerView.OnScrollListener {
        public C11758b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            NewTeacherClassGroupManagerActivity.this.m45491k7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$b0 */
    public class C11759b0 extends ClickableSpan {
        public C11759b0() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            NewTeacherClassGroupManagerActivity.this.m45495o6();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(Color.parseColor("#0099ff"));
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$c */
    public class C11760c implements ListFooter.InterfaceC26135b {
        public C11760c() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            NewTeacherClassGroupManagerActivity.this.m45484Z6(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$c0 */
    public class C11761c0 implements C21127j.b {
        public C11761c0() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            NewTeacherClassGroupManagerActivity.this.f40384k.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$d */
    public class C11762d implements BaseArrayRecyclerViewAdapter.InterfaceC12227c {
        public C11762d() {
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
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$d0 */
    public class C11763d0 implements InterfaceC22118e {
        public C11763d0() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            NewTeacherClassGroupManagerActivity.this.m45463x6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$e */
    public class C11764e implements NewTeacherClassGroupManageAdapter.InterfaceC11886e {
        public C11764e() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.NewTeacherClassGroupManageAdapter.InterfaceC11886e
        /* renamed from: a */
        public ClassManageInfo mo45510a() {
            return NewTeacherClassGroupManagerActivity.this.f40378e;
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.NewTeacherClassGroupManageAdapter.InterfaceC11886e
        /* renamed from: b */
        public void mo45511b(ClassManageStudent student) {
            if (student == null) {
                return;
            }
            NewTeacherClassGroupManagerActivity.this.m45450j8(student.getUid());
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.NewTeacherClassGroupManageAdapter.InterfaceC11886e
        /* renamed from: c */
        public void mo45512c(ClassManageStudent student) {
            if (student == null) {
                return;
            }
            NewTeacherClassGroupManagerActivity.this.m45509y7(student);
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.NewTeacherClassGroupManageAdapter.InterfaceC11886e
        /* renamed from: d */
        public UserFlower mo45513d(ClassManageStudent person) {
            return NewTeacherClassGroupManagerActivity.this.m45467C6(person);
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.NewTeacherClassGroupManageAdapter.InterfaceC11886e
        /* renamed from: e */
        public void mo45514e() {
            NewTeacherClassGroupManagerActivity.this.m45505v7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$e0 */
    public class C11765e0 implements CToolbar.InterfaceC8173c {
        public C11765e0() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) throws Resources.NotFoundException {
            if (view == NewTeacherClassGroupManagerActivity.this.f40377d.getLeftAction()) {
                NewTeacherClassGroupManagerActivity.this.onBackPressed();
            } else if (view == NewTeacherClassGroupManagerActivity.this.f40377d.getRightAction()) {
                NewTeacherClassGroupManagerActivity.this.m45449j7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$f */
    public class C11766f implements C40279a.h {
        public C11766f() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, NewTeacherClassGroupManagerActivity.this.getResources().getString(C8207R.string.class_student_sort_by_number))) {
                NewTeacherClassGroupManagerActivity.this.f40393t = "";
                NewTeacherClassGroupManagerActivity.this.m45507x7(2);
            } else if (C26117w.m106852d(item, NewTeacherClassGroupManagerActivity.this.getResources().getString(C8207R.string.class_student_sort_by_score))) {
                NewTeacherClassGroupManagerActivity.this.f40391r = "";
                NewTeacherClassGroupManagerActivity.this.m45507x7(0);
            } else if (C26117w.m106852d(item, NewTeacherClassGroupManagerActivity.this.getResources().getString(C8207R.string.class_student_sort_by_score_desc))) {
                NewTeacherClassGroupManagerActivity.this.f40392s = "";
                NewTeacherClassGroupManagerActivity.this.m45507x7(1);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$f0 */
    public class C11767f0 implements C3185a.c {
        public C11767f0() {
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String item) {
            if (C26117w.m106852d(NewTeacherClassGroupManagerActivity.this.getString(C8207R.string.course_class_group_manager), item)) {
                NewTeacherClassGroupManagerActivity.this.m45503u6();
            } else if (C26117w.m106852d(NewTeacherClassGroupManagerActivity.this.getString(C8207R.string.course_class_group_manager_batch), item)) {
                NewTeacherClassGroupManagerActivity.this.m45454p6();
            } else if (C26117w.m106852d(NewTeacherClassGroupManagerActivity.this.getString(C8207R.string.class_manage_batch_scoring), item)) {
                NewTeacherClassGroupManagerActivity.this.m45498q6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$g */
    public class DialogInterfaceOnClickListenerC11768g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String[] f40412a;

        /* renamed from: b */
        public final /* synthetic */ int[] f40413b;

        /* renamed from: c */
        public final /* synthetic */ EditStudentScoreCustomerDialog f40414c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$g$a */
        public class a implements C13268a.c {
            public a() {
            }

            @Override // com.chaoxing.mobile.fanya.view.C13268a.c
            /* renamed from: a */
            public void mo45515a(int index, String item) {
                if (C26117w.m106867s(item)) {
                    return;
                }
                DialogInterfaceOnClickListenerC11768g dialogInterfaceOnClickListenerC11768g = DialogInterfaceOnClickListenerC11768g.this;
                dialogInterfaceOnClickListenerC11768g.f40412a[0] = item;
                dialogInterfaceOnClickListenerC11768g.f40413b[0] = index;
                dialogInterfaceOnClickListenerC11768g.f40414c.m50917G(item);
            }

            @Override // com.chaoxing.mobile.fanya.view.C13268a.c
            public void onDismiss() {
            }
        }

        public DialogInterfaceOnClickListenerC11768g(final String[] val$scoreItem, final int[] val$scoreIndex, final EditStudentScoreCustomerDialog val$editStudentScoreCustomerDialog) {
            this.f40412a = val$scoreItem;
            this.f40413b = val$scoreIndex;
            this.f40414c = val$editStudentScoreCustomerDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            List<String> listM45506w6 = NewTeacherClassGroupManagerActivity.this.m45506w6();
            C13268a c13268a = new C13268a(NewTeacherClassGroupManagerActivity.this);
            c13268a.m51008f(3);
            c13268a.m51007e(listM45506w6);
            c13268a.m51010h(listM45506w6.size() / 2);
            c13268a.m51009g(new a());
            c13268a.m51012j();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$g0 */
    public class C11769g0 implements InterfaceC37621c {
        public C11769g0() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            Object item = NewTeacherClassGroupManagerActivity.this.f40384k.getItem(position);
            if (item instanceof ClassManageStudent) {
                NewTeacherClassGroupManagerActivity.this.m45488g7((ClassManageStudent) item);
            } else if (item instanceof ClassManageGroup) {
                NewTeacherClassGroupManagerActivity.this.m45487f7((ClassManageGroup) item);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$h */
    public class DialogInterfaceOnClickListenerC11770h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f40418a;

        /* renamed from: b */
        public final /* synthetic */ int[] f40419b;

        /* renamed from: c */
        public final /* synthetic */ String[] f40420c;

        /* renamed from: d */
        public final /* synthetic */ EditStudentScoreCustomerDialog f40421d;

        public DialogInterfaceOnClickListenerC11770h(final ClassManageStudent val$student, final int[] val$scoreIndex, final String[] val$scoreItem, final EditStudentScoreCustomerDialog val$editStudentScoreCustomerDialog) {
            this.f40418a = val$student;
            this.f40419b = val$scoreIndex;
            this.f40420c = val$scoreItem;
            this.f40421d = val$editStudentScoreCustomerDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NewTeacherClassGroupManagerActivity.this.m45499r6(this.f40418a, this.f40419b[0], this.f40420c[0], this.f40421d.m50926t());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$h0 */
    public class C11771h0 implements DialogC11937q.c {
        public C11771h0() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.DialogC11937q.c
        /* renamed from: a */
        public void mo45516a(ClazzGroupPlan clazzGroupPlan) {
            if (NewTeacherClassGroupManagerActivity.this.f40397x == null || NewTeacherClassGroupManagerActivity.this.f40397x.equals(clazzGroupPlan)) {
                return;
            }
            NewTeacherClassGroupManagerActivity.this.m45496o7(clazzGroupPlan);
        }

        @Override // com.chaoxing.mobile.course.p225ui.DialogC11937q.c
        /* renamed from: b */
        public void mo45517b() {
            Bundle bundle = new Bundle();
            bundle.putString("title", NewTeacherClassGroupManagerActivity.this.getString(C8207R.string.clazz_group_plan_title_group_plan_manager));
            bundle.putParcelable("course", NewTeacherClassGroupManagerActivity.this.f40375b);
            bundle.putParcelable("class", NewTeacherClassGroupManagerActivity.this.f40374a);
            bundle.putParcelable("authority", NewTeacherClassGroupManagerActivity.this.f40394u);
            C8107h.m31048c(NewTeacherClassGroupManagerActivity.this, GroupPlanManageFragment.class, bundle, 65041);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$i */
    public class C11772i implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ int f40424a;

        /* renamed from: b */
        public final /* synthetic */ ClassManageStudent f40425b;

        /* renamed from: c */
        public final /* synthetic */ String f40426c;

        public C11772i(final int val$index, final ClassManageStudent val$student, final String val$scroe) {
            this.f40424a = val$index;
            this.f40425b = val$student;
            this.f40426c = val$scroe;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                int i11 = this.f40424a;
                if (i11 < 10) {
                    C6518a.m23606k(NewTeacherClassGroupManagerActivity.this, "正在减分").m23623s();
                } else if (i11 > 10) {
                    C6518a.m23606k(NewTeacherClassGroupManagerActivity.this, "正在加分").m23623s();
                }
                NewTeacherClassGroupManagerActivity.this.f40399z = true;
                return;
            }
            if (apiResponse.m132376g()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
                NewTeacherClassGroupManagerActivity.this.m45470E6(apiResponse.f125855c, this.f40425b, this.f40426c);
            } else if (apiResponse.m132373d()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$i0 */
    public class DialogInterfaceOnDismissListenerC11773i0 implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC11773i0() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            NewTeacherClassGroupManagerActivity.this.f40377d.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$j */
    public class C11774j extends AbstractC22114a<CourseBaseResponse> {
        public C11774j(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$j0 */
    public class C11775j0 implements InterfaceC37623e {
        public C11775j0() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (!CommonUtils.isFastClick()) {
                int iM154651c = menuBridge.m154651c();
                Object item = NewTeacherClassGroupManagerActivity.this.f40384k.getItem(position);
                if (item instanceof ClassManageStudent) {
                    NewTeacherClassGroupManagerActivity.this.m45486e7((ClassManageStudent) item);
                    menuBridge.m154649a();
                } else if (item instanceof ClassManageGroup) {
                    ClassManageGroup classManageGroup = (ClassManageGroup) item;
                    if (iM154651c == 0) {
                        menuBridge.m154649a();
                        NewTeacherClassGroupManagerActivity.this.m45468D6(classManageGroup);
                    } else if (iM154651c == 1) {
                        menuBridge.m154649a();
                        NewTeacherClassGroupManagerActivity.this.m45500r7(classManageGroup);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$k */
    public class ViewOnClickListenerC11776k implements View.OnClickListener {
        public ViewOnClickListenerC11776k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NewTeacherClassGroupManagerActivity.this.m45493m7();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$l */
    public class DialogInterfaceOnClickListenerC11777l implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageGroup f40432a;

        public DialogInterfaceOnClickListenerC11777l(final ClassManageGroup val$group) {
            this.f40432a = val$group;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NewTeacherClassGroupManagerActivity.this.m45504v6(this.f40432a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$m */
    public class C11778m implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ClassManageGroup f40434a;

        public C11778m(final ClassManageGroup val$group) {
            this.f40434a = val$group;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
                NewTeacherClassGroupManagerActivity.this.m45476H6(apiResponse.f125855c, this.f40434a);
            } else if (apiResponse.m132373d()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$n */
    public class C11779n extends AbstractC22114a<CourseBaseResponse> {
        public C11779n(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$o */
    public class C11780o implements Observer<C32518b<Result>> {
        public C11780o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(0);
                NewTeacherClassGroupManagerActivity.this.f40388o.setVisibility(8);
            } else if (apiResponse.m132376g()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
                NewTeacherClassGroupManagerActivity.this.m45474G6(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
                NewTeacherClassGroupManagerActivity.this.f40388o.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$p */
    public class C11781p extends AbstractC22114a<Result> {
        public C11781p(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            NewTeacherClassGroupManagerActivity newTeacherClassGroupManagerActivity = NewTeacherClassGroupManagerActivity.this;
            newTeacherClassGroupManagerActivity.m45489h7(newTeacherClassGroupManagerActivity.getApplicationContext(), result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$q */
    public class C11782q implements Observer<C32518b<Result>> {
        public C11782q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(0);
                NewTeacherClassGroupManagerActivity.this.f40388o.setVisibility(8);
            } else if (apiResponse.m132376g()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
                NewTeacherClassGroupManagerActivity.this.m45472F6(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
                NewTeacherClassGroupManagerActivity.this.f40388o.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$r */
    public class C11783r extends AbstractC22114a<Result> {
        public C11783r(AppCompatActivity activity, InterfaceC22118e callback) {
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
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$s */
    public class C11784s implements Observer<C32518b<Result>> {
        public C11784s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(0);
                NewTeacherClassGroupManagerActivity.this.f40388o.setVisibility(8);
            } else if (apiResponse.m132376g()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
                NewTeacherClassGroupManagerActivity.this.m45477K6(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
                NewTeacherClassGroupManagerActivity.this.f40388o.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$t */
    public class C11785t extends AbstractC22114a<Result> {
        public C11785t(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C12275i.m47384a().m47388e(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$u */
    public class C11786u implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f40443a;

        public C11786u(final boolean val$refresh) {
            this.f40443a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                NewTeacherClassGroupManagerActivity.this.f40388o.setVisibility(8);
                if (!this.f40443a && NewTeacherClassGroupManagerActivity.this.f40385l >= 1) {
                    NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
                    return;
                } else {
                    NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(0);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
                NewTeacherClassGroupManagerActivity.this.m45478L6(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                NewTeacherClassGroupManagerActivity.this.f40376c.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$v */
    public class C11787v implements Observer<CourseAuthority> {
        public C11787v() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority authoritie) {
            NewTeacherClassGroupManagerActivity.this.f40394u = authoritie;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$w */
    public class C11788w extends AbstractC22114a<Result> {
        public C11788w(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            NewTeacherClassGroupManagerActivity.this.m45490i7(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$x */
    public class RunnableC11789x implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11789x() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewTeacherClassGroupManagerActivity.this.m45491k7();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$y */
    public class C11790y implements Observer<C35109t<DataModel<List<StudentIntegral>>>> {
        public C11790y() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<DataModel<List<StudentIntegral>>> response) {
            List<StudentIntegral> data;
            if (response.isSuccessful() && (data = response.m139286g().getData()) != null && !data.isEmpty()) {
                NewTeacherClassGroupManagerActivity.this.m45473F7(data);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.NewTeacherClassGroupManagerActivity$z */
    public class ViewOnClickListenerC11791z implements View.OnClickListener {
        public ViewOnClickListenerC11791z() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NewTeacherClassGroupManagerActivity.this.m45493m7();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: D7 */
    public final void m45469D7(ClassManageStudent student, String score) {
        this.f40399z = true;
        if (student == null || C26117w.m106867s(score)) {
            return;
        }
        try {
            Iterator<ClassManageStudent> it = this.f40398y.iterator();
            while (it.hasNext()) {
                ClassManageStudent next = it.next();
                if (C26117w.m106852d(next.getUid(), student.getUid())) {
                    this.f40398y.remove(next);
                }
            }
            Iterator<ClassManageStudent> it2 = this.f40383j.iterator();
            while (it2.hasNext()) {
                ClassManageStudent next2 = it2.next();
                if (C26117w.m106852d(next2.getUid(), student.getUid())) {
                    next2.setIntegral(Integer.parseInt(score) + next2.getIntegral());
                    this.f40398y.add(next2);
                    this.f40384k.notifyDataSetChanged();
                    return;
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A6 */
    public C37627i m45400A6(String menu, int backgroundColor) {
        this.f40370F.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f40370F.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* renamed from: B6 */
    private List<String> m45401B6() {
        ArrayList arrayList = new ArrayList();
        Iterator<ClassManageStudent> it = this.f40383j.iterator();
        while (it.hasNext()) {
            ClassManageStudent next = it.next();
            if (!C26117w.m106867s(next.getUid())) {
                arrayList.add(next.getUid());
            }
        }
        return arrayList;
    }

    /* renamed from: M6 */
    private void m45411M6() {
        ListFooter listFooter = new ListFooter(this);
        this.f40386m = listFooter;
        listFooter.setOnLoadMoreListener(new C11760c());
        this.f40386m.setLoadEnable(false);
        this.f40384k.m47209p(this.f40386m);
    }

    /* renamed from: N6 */
    private void m45412N6() {
        this.f40384k.m45788D(this.f40372H);
        this.f40384k.m47215z(this.f40371G);
        this.f40380g.addOnScrollListener(new C11758b());
    }

    /* renamed from: R6 */
    private void m45418R6() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f40377d = cToolbar;
        cToolbar.setOnActionClickListener(this.f40365A);
        if (!m45479S6()) {
            this.f40377d.getTitleView().setOnClickListener(this);
        }
        CourseAuthority courseAuthority = this.f40394u;
        if (courseAuthority == null || courseAuthority.getClazzManage() != 1) {
            this.f40377d.getRightAction().setVisibility(8);
        } else {
            this.f40377d.getRightAction().setActionIcon(this.f40377d.getIconPlus());
            this.f40377d.getRightAction().setVisibility(0);
        }
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f40376c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f40380g = (SwipeRecyclerView) findViewById(C8207R.id.rvView);
        this.f40381h = (TextView) findViewById(C8207R.id.tvEmptyMessage);
        View viewFindViewById2 = findViewById(C8207R.id.reload);
        this.f40388o = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC11776k());
        this.f40388o.setVisibility(8);
        findViewById(C8207R.id.tvEmptyMessage).setVisibility(8);
    }

    /* renamed from: T6 */
    public static void m45421T6(Activity activity, String classId, String courseId, String className, CourseAuthority courseAuthority, int requestCode) {
        Bundle bundle = new Bundle();
        bundle.putString("classId", classId);
        bundle.putString("courseId", courseId);
        bundle.putString(PushClientConstants.TAG_CLASS_NAME, className);
        bundle.putParcelable("authority", courseAuthority);
        Intent intent = new Intent(activity, (Class<?>) NewTeacherClassGroupManagerActivity.class);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: U6 */
    public static void m45424U6(Activity activity, String classId, String courseId, String className, CourseAuthority courseAuthority, ClazzGroupPlan clazzGroupPlan, int requestCode) {
        Bundle bundle = new Bundle();
        bundle.putString("classId", classId);
        bundle.putString("courseId", courseId);
        bundle.putString(PushClientConstants.TAG_CLASS_NAME, className);
        bundle.putParcelable("authority", courseAuthority);
        bundle.putParcelable("clazzGroupPlan", clazzGroupPlan);
        Intent intent = new Intent(activity, (Class<?>) NewTeacherClassGroupManagerActivity.class);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p6 */
    public void m45454p6() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f40374a);
        bundle.putParcelable("course", this.f40375b);
        bundle.putParcelable("group", m45508y6());
        bundle.putParcelable("groupPlan", this.f40397x);
        bundle.putInt("mode", 2);
        C8107h.m31048c(this, ClassManageChooseAndEditStudentFragment.class, bundle, 65033);
    }

    /* renamed from: u7 */
    private void m45459u7() {
        int i11;
        if (this.f40396w.isShowing()) {
            i11 = C8207R.drawable.blue_ic_down;
            this.f40396w.dismiss();
        } else {
            ClazzGroupPlan clazzGroupPlan = this.f40397x;
            if (clazzGroupPlan != null) {
                this.f40396w.m45875n(clazzGroupPlan.getGroupPlanId());
            }
            i11 = C8207R.drawable.blue_ic_up;
            this.f40396w.show();
        }
        this.f40377d.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, i11, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x6 */
    public void m45463x6() {
        if (this.f40394u == null) {
            C12315i.m47565A().m47602v(this.f40375b.f23564id, this, new C11763d0()).observe(this, new C11787v());
        }
    }

    /* renamed from: z6 */
    private List<String> m45466z6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.class_student_sort_by_number));
        arrayList.add(getResources().getString(C8207R.string.class_student_sort_by_score));
        arrayList.add(getResources().getString(C8207R.string.class_student_sort_by_score_desc));
        return arrayList;
    }

    /* renamed from: C6 */
    public final UserFlower m45467C6(ClassManageStudent member) {
        if (this.f40390q == null) {
            return null;
        }
        return this.f40390q.m83497d(member.getUid());
    }

    /* renamed from: D6 */
    public final void m45468D6(ClassManageGroup group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f40375b);
        bundle.putParcelable("class", this.f40374a);
        bundle.putParcelable("group", group);
        bundle.putInt("mode", 1);
        ClassManageGroupEditActivity.m48094t5(this, bundle, 65028);
    }

    /* renamed from: G7 */
    public final void m45475G7(List<ClassManageStudent> list) {
        new C12314h().m47564b(this.f40375b.f23564id, this.f40374a.f23564id, list).observe(this, new C11790y());
    }

    /* renamed from: S6 */
    public final boolean m45479S6() {
        return this.f40395v != null;
    }

    /* renamed from: W6 */
    public final void m45481W6() {
        ((InterfaceC37478d) new C33346i().m135176k(new C11781p(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.ui.n
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f40945a.m45481W6();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164727X(this.f40374a.f23564id)).observe(this, new C11780o());
    }

    /* renamed from: X6 */
    public void m45482X6() {
        if (this.f40390q == null) {
            C21127j c21127j = new C21127j(this, getSupportLoaderManager());
            this.f40390q = c21127j;
            c21127j.m83501h(new C11761c0());
        }
        ArrayList arrayList = new ArrayList();
        if (this.f40383j != null) {
            arrayList.addAll(m45401B6());
        }
    }

    /* renamed from: Z6 */
    public final void m45484Z6(final boolean refresh) {
        int i11;
        ClazzGroupPlan clazzGroupPlan = this.f40397x;
        if (clazzGroupPlan == null) {
            C6518a.m23606k(this, "分组方案不存在").m23623s();
            return;
        }
        int i12 = (refresh || (i11 = this.f40385l) < 1) ? 1 : 1 + i11;
        if (clazzGroupPlan == null) {
            return;
        }
        int i13 = this.f40389p;
        ((InterfaceC37478d) new C33346i().m135176k(new C11788w(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.ui.m
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f40943a.m45484Z6(refresh);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(i13 == 2 ? C26117w.m106867s(this.f40393t) ? C40492a.m164715U(this.f40375b.f23564id, this.f40374a.f23564id, 0L, i12, 20, 0, "0", this.f40397x.getGroupPlanId()) : C40492a.m164715U(this.f40375b.f23564id, this.f40374a.f23564id, 0L, i12, 20, 0, this.f40393t, this.f40397x.getGroupPlanId()) : i13 == 0 ? C26117w.m106867s(this.f40391r) ? C40492a.m164723W(this.f40375b.f23564id, this.f40374a.f23564id, -1L, i12, 20, "0", this.f40389p, this.f40397x.getGroupPlanId()) : C40492a.m164723W(this.f40375b.f23564id, this.f40374a.f23564id, -1L, i12, 20, this.f40391r, this.f40389p, this.f40397x.getGroupPlanId()) : C26117w.m106867s(this.f40392s) ? C40492a.m164723W(this.f40375b.f23564id, this.f40374a.f23564id, -1L, i12, 20, "0", this.f40389p, this.f40397x.getGroupPlanId()) : C40492a.m164723W(this.f40375b.f23564id, this.f40374a.f23564id, -1L, i12, 20, this.f40392s, this.f40389p, this.f40397x.getGroupPlanId())).observe(this, new C11786u(refresh));
    }

    /* renamed from: c7 */
    public final void m45485c7(ClassManageGroup group) {
        Iterator<ClassManageGroup> it = this.f40382i.iterator();
        while (it.hasNext()) {
            ClassManageGroup next = it.next();
            if (next.getGroupId() == group.getGroupId()) {
                next.setGroupName(group.getGroupName());
                return;
            }
        }
    }

    /* renamed from: e7 */
    public final void m45486e7(ClassManageStudent student) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f40374a);
        bundle.putParcelable("course", this.f40375b);
        bundle.putString("userId", student.getUid());
        bundle.putParcelable("authority", this.f40394u);
        bundle.putParcelable("groupPlan", this.f40397x);
        ClassManageChooseGroupActivity.m48070y5(this, bundle, 65029);
    }

    /* renamed from: f7 */
    public final void m45487f7(ClassManageGroup group) {
        Bundle bundle = new Bundle();
        C12265d.m47318b().m47322e("course", this.f40375b);
        C12265d.m47318b().m47322e("clazz", this.f40374a);
        bundle.putParcelable("classInfo", this.f40378e);
        bundle.putParcelable("group", group);
        bundle.putParcelable("authority", this.f40394u);
        bundle.putParcelable("groupPlan", this.f40397x);
        bundle.putInt("option", 1);
        new Intent(this, (Class<?>) ClassStudentListFragment.class).putExtras(bundle);
        C8107h.m31048c(this, ClassStudentListFragment.class, bundle, 65026);
    }

    /* renamed from: h7 */
    public final void m45489h7(Context applicationContext, Result result) {
        if (C26117w.m106865q(result.getRawData())) {
            return;
        }
        try {
            Clazz clazz = new Clazz();
            Course course = new Course();
            JSONArray jSONArrayOptJSONArray = new JSONObject(result.getRawData()).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return;
            }
            JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0);
            clazz.f23564id = jSONObject.optString("id");
            clazz.chatid = jSONObject.optString(ChatTableChatsProperty.CHAT_ID);
            clazz.bbsid = jSONObject.optString("bbsid");
            clazz.name = jSONObject.optString("name");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONObject("course").optJSONArray("data");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray2.get(0);
                course.f23564id = jSONObject2.optString("id");
                course.imageurl = jSONObject2.optString("imageurl");
                course.name = jSONObject2.optString("name");
            }
            clazz.course = course;
            result.setStatus(1);
            result.setData(clazz);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: k7 */
    public final void m45491k7() {
        if (this.f40386m.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f40380g.getLayoutManager();
            if (this.f40384k.mo26338r() <= linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                this.f40386m.setLoadEnable(false);
            } else {
                this.f40386m.setLoadEnable(true);
                this.f40386m.m107019e();
            }
        }
    }

    /* renamed from: m6 */
    public final void m45492m6(List<ClassManageGroup> groups) {
        this.f40382i.addAll(groups);
        Iterator<ClassManageGroup> it = groups.iterator();
        while (it.hasNext()) {
            it.next().getGroupStudentCount();
        }
    }

    /* renamed from: m7 */
    public final void m45493m7() {
        this.f40382i.clear();
        this.f40385l = 0;
        if (C33960f.m137136l(this)) {
            m45483Y6();
        } else {
            this.f40388o.setVisibility(0);
            C6518a.m23606k(this, "亲，请检查你的网络连接…").m23623s();
        }
    }

    /* renamed from: n6 */
    public final void m45494n6(ClassManageGroup group) {
        if (this.f40382i.isEmpty()) {
            this.f40382i.add(group);
            return;
        }
        int size = this.f40382i.size();
        while (true) {
            size--;
            if (size < 0) {
                size = -1;
                break;
            }
            ClassManageGroup classManageGroup = this.f40382i.get(size);
            if (classManageGroup.getGroupId() == 0 && classManageGroup.getType() == 2) {
                break;
            }
        }
        if (size != -1) {
            this.f40382i.add(size, group);
        } else {
            this.f40382i.add(group);
        }
    }

    /* renamed from: o6 */
    public final void m45495o6() {
        Bundle bundle = new Bundle();
        bundle.putString("classId", this.f40374a.f23564id);
        bundle.putString("courseId", this.f40375b.f23564id);
        bundle.putString("courseAuthName", this.f40375b.teacherfactor);
        bundle.putInt("memberType", 0);
        bundle.putBoolean("needVerification", false);
        bundle.putBoolean("chooseGroup", true);
        bundle.putString("title", getString(C8207R.string.pcenter_notes_group_new_member));
        Intent intent = new Intent(this, (Class<?>) AddStudentActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65024);
    }

    /* renamed from: o7 */
    public void m45496o7(ClazzGroupPlan selClazzGroupPlan) {
        if (selClazzGroupPlan == null) {
            return;
        }
        this.f40377d.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        if (selClazzGroupPlan.equals(this.f40397x)) {
            return;
        }
        this.f40397x = selClazzGroupPlan;
        if (C26117w.m106852d(selClazzGroupPlan.getDefaultPlan(), "1")) {
            SpannableString spannableString = new SpannableString("[默认] ");
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 0, 4, 33);
            spannableString.setSpan(new AbsoluteSizeSpan(14, true), 0, 4, 34);
            spannableString.setSpan(new C38990b(14), 0, 4, 34);
            this.f40377d.getTitleView().setText(spannableString);
            this.f40377d.getTitleView().append(selClazzGroupPlan.getGroupPlanName());
        } else {
            this.f40377d.getTitleView().setText(selClazzGroupPlan.getGroupPlanName());
        }
        m45480V6();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f40399z) {
            Intent intent = new Intent();
            intent.putExtra("isScoreChange", this.f40399z);
            intent.putParcelableArrayListExtra("mStudentList", this.f40398y);
            setResult(-1, intent);
            finish();
        }
        finish();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        r2.setIntegral(java.lang.Integer.parseInt(r5));
        r4.f40384k.notifyDataSetChanged();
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
                    Iterator<ClassManageStudent> it = this.f40383j.iterator();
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

    /* renamed from: p7 */
    public void m45497p7(ArrayList<ClazzGroupPlan> selClazzGroupPlans) {
        if (selClazzGroupPlans == null || selClazzGroupPlans.size() <= 0) {
            return;
        }
        Iterator<ClazzGroupPlan> it = selClazzGroupPlans.iterator();
        ClazzGroupPlan clazzGroupPlan = null;
        while (it.hasNext()) {
            ClazzGroupPlan next = it.next();
            if (C26117w.m106852d(next.getDefaultPlan(), "1")) {
                clazzGroupPlan = next;
            }
        }
        DialogC11937q dialogC11937q = this.f40396w;
        if (dialogC11937q != null && dialogC11937q.isShowing()) {
            this.f40377d.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
        }
        ClazzGroupPlan clazzGroupPlan2 = this.f40397x;
        if (clazzGroupPlan2 != null && selClazzGroupPlans.contains(clazzGroupPlan2)) {
            m45480V6();
            return;
        }
        this.f40397x = clazzGroupPlan;
        if (C26117w.m106852d(clazzGroupPlan.getDefaultPlan(), "1")) {
            SpannableString spannableString = new SpannableString("[默认] ");
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#666666")), 0, 4, 33);
            spannableString.setSpan(new AbsoluteSizeSpan(14, true), 0, 4, 17);
            spannableString.setSpan(new C38990b(14), 0, 4, 34);
            this.f40377d.getTitleView().setText(spannableString);
            this.f40377d.getTitleView().append(clazzGroupPlan.getGroupPlanName());
        } else {
            this.f40377d.getTitleView().setText(clazzGroupPlan.getGroupPlanName());
        }
        m45480V6();
    }

    /* renamed from: q6 */
    public final void m45498q6() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f40374a);
        bundle.putParcelable("course", this.f40375b);
        bundle.putParcelable("group", m45508y6());
        bundle.putParcelable("groupPlan", this.f40397x);
        bundle.putInt("mode", 2);
        C8107h.m31048c(this, ClassBatchScoreEditFragment.class, bundle, 65040);
    }

    /* renamed from: r6 */
    public final void m45499r6(final ClassManageStudent student, final int index, final String scroe, final String reason) {
        ((InterfaceC37478d) new C33346i().m135176k(new C11774j(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.ui.l
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f40938a.m45499r6(student, index, scroe, reason);
            }
        })).m135169d(C32535s.a.f125886a, "https://study-api.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154121Y(this.f40374a.f23564id, AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getPuid(), student.getUid(), scroe, reason).observe(this, new C11772i(index, student, scroe));
    }

    /* renamed from: r7 */
    public final void m45500r7(ClassManageGroup group) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.class_manage_dismiss_group);
        customerDialog.m24869N(getString(C8207R.string.grouplist_Dismiss), new DialogInterfaceOnClickListenerC11777l(group)).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
    }

    /* renamed from: s6 */
    public final void m45501s6() {
        if (this.f40378e.getStudentCount() > 0 || !this.f40382i.isEmpty() || !this.f40383j.isEmpty()) {
            this.f40381h.setVisibility(8);
            return;
        }
        if (this.f40378e.getAddStudentBycouseSet() == 1) {
            String string = getString(C8207R.string.class_manager_empty_message);
            int iIndexOf = string.indexOf(getString(C8207R.string.class_manager_empty_message_tag));
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new C11759b0(), iIndexOf, string.length(), 33);
            this.f40381h.setText(spannableString);
            this.f40381h.setMovementMethod(LinkMovementMethod.getInstance());
        } else {
            this.f40381h.setText(C8207R.string.class_manager_empty_message_no_auth);
        }
        this.f40381h.setVisibility(0);
    }

    /* renamed from: t6 */
    public final void m45502t6() {
        CourseAuthority courseAuthority = this.f40394u;
        if (courseAuthority == null || courseAuthority.getClazzManage() != 1) {
            this.f40377d.getRightAction().setVisibility(8);
        } else {
            this.f40377d.getRightAction().setVisibility(0);
        }
    }

    /* renamed from: u6 */
    public final void m45503u6() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f40375b);
        bundle.putParcelable("class", this.f40374a);
        bundle.putParcelable("classGroupPlan", this.f40397x);
        bundle.putInt("mode", 2);
        ClassManageGroupEditActivity.m48094t5(this, bundle, 65027);
    }

    /* renamed from: v6 */
    public final void m45504v6(final ClassManageGroup group) {
        if (this.f40397x == null) {
            C6518a.m23606k(this, "分组方案不存在").m23623s();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C11779n(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.ui.k
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f40936a.m45504v6(group);
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154063C1(this.f40375b.f23564id, this.f40374a.f23564id, group.getGroupId(), this.f40397x.getGroupPlanId()).observe(this, new C11778m(group));
        }
    }

    /* renamed from: v7 */
    public final void m45505v7() {
        if (this.f40373I == null) {
            C40279a c40279a = new C40279a();
            this.f40373I = c40279a;
            c40279a.m163562l(this, m45466z6(), true);
            this.f40373I.m163572v(0);
            this.f40373I.m163574x(new C11766f());
        }
        this.f40373I.m163576z(this.f40377d);
    }

    /* renamed from: w6 */
    public final List<String> m45506w6() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = -10; i11 < 11; i11++) {
            arrayList.add(i11 + "");
        }
        return arrayList;
    }

    /* renamed from: x7 */
    public final void m45507x7(int type) {
        if (type == this.f40389p) {
            return;
        }
        this.f40389p = type;
        m45493m7();
    }

    /* renamed from: y6 */
    public final Parcelable m45508y6() {
        ClassManageGroup classManageGroup = new ClassManageGroup();
        classManageGroup.setGroupName(getString(C8207R.string.class_manager_no_group));
        classManageGroup.setGroupId(0L);
        classManageGroup.setType(2);
        return classManageGroup;
    }

    /* renamed from: y7 */
    public final void m45509y7(ClassManageStudent student) {
        String[] strArr = {"0"};
        int[] iArr = {10};
        EditStudentScoreCustomerDialog editStudentScoreCustomerDialog = new EditStudentScoreCustomerDialog(this);
        editStudentScoreCustomerDialog.m50913C(new DialogInterfaceOnClickListenerC11768g(strArr, iArr, editStudentScoreCustomerDialog));
        editStudentScoreCustomerDialog.show();
        editStudentScoreCustomerDialog.m50917G(strArr[0]);
        editStudentScoreCustomerDialog.m50912B(new DialogInterfaceOnClickListenerC11770h(student, iArr, strArr, editStudentScoreCustomerDialog));
    }

    /* renamed from: P6 */
    private boolean m45415P6() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return false;
        }
        String string = extras.getString("classId");
        String string2 = extras.getString("courseId");
        String string3 = extras.getString(PushClientConstants.TAG_CLASS_NAME);
        this.f40394u = (CourseAuthority) extras.getParcelable("authority");
        this.f40395v = (ClazzGroupPlan) extras.getParcelable("clazzGroupPlan");
        if (C26117w.m106867s(string) || C26117w.m106867s(string2)) {
            return false;
        }
        Clazz clazz = new Clazz();
        this.f40374a = clazz;
        clazz.f23564id = string;
        clazz.name = string3;
        Course course = new Course();
        this.f40375b = course;
        course.f23564id = string2;
        return true;
    }

    /* renamed from: Q6 */
    private void m45416Q6() {
        boolean z11 = false;
        if (!m45479S6()) {
            this.f40377d.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
            this.f40377d.getTitleView().setCompoundDrawablePadding((int) C6514d.m23592a(this, 5.0f));
        }
        DialogC11937q dialogC11937q = new DialogC11937q(this, C8207R.style.StudyTheme_Light_Dialog);
        this.f40396w = dialogC11937q;
        dialogC11937q.setCanceledOnTouchOutside(true);
        DialogC11937q dialogC11937q2 = this.f40396w;
        CourseAuthority courseAuthority = this.f40394u;
        if (courseAuthority != null && courseAuthority.getClazzManage() == 1) {
            z11 = true;
        }
        dialogC11937q2.m45873l(z11);
        this.f40396w.m45874m(new C11771h0());
        this.f40396w.setOnDismissListener(new DialogInterfaceOnDismissListenerC11773i0());
    }

    private void initData() {
        if (m45479S6()) {
            this.f40377d.getTitleView().setText(this.f40395v.getGroupPlanName());
        } else {
            this.f40377d.getTitleView().setText(getResources().getString(C8207R.string.class_group_manage));
        }
        this.f40384k = new NewTeacherClassGroupManageAdapter(this, this.f40382i, this.f40383j);
        EventBus.getDefault().register(this);
        m45411M6();
        this.f40380g.setLayoutManager(new LinearLayoutManager(this));
        this.f40380g.setSwipeMenuCreator(this.f40369E);
        this.f40380g.setOnItemClickListener(this.f40367C);
        this.f40380g.setOnItemMenuClickListener(this.f40368D);
        this.f40380g.setAdapter(this.f40384k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j7 */
    public void m45449j7() throws Resources.NotFoundException {
        String string = getResources().getString(C8207R.string.course_class_group_manager);
        String string2 = getResources().getString(C8207R.string.course_class_group_manager_batch);
        String string3 = getResources().getString(C8207R.string.class_manage_batch_scoring);
        ArrayList arrayList = new ArrayList();
        arrayList.add(string);
        arrayList.add(string2);
        arrayList.add(string3);
        CToolbar cToolbar = this.f40377d;
        cToolbar.m31338d(cToolbar.getRightAction(), arrayList, this.f40366B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j8 */
    public void m45450j8(String uId) {
        Intent intentM101054a = C24702w.m101054a(this, uId);
        ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(this).m33903s0(this.f40374a, false);
        if (chatCourseInfoM33903s0 != null) {
            intentM101054a.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM101054a.putExtra("clazzData", chatCourseInfoM33903s0);
        }
        startActivity(intentM101054a);
    }

    /* renamed from: E6 */
    public final void m45470E6(CourseBaseResponse data, ClassManageStudent student, String score) {
        if (data.getResult() == 1) {
            m45469D7(student, score);
        } else {
            C6518a.m23606k(this, data.getMsg()).m23623s();
        }
    }

    /* renamed from: E7 */
    public final void m45471E7(ArrayList<ClassManageStudent> studentList) {
        Iterator<ClassManageStudent> it = studentList.iterator();
        while (it.hasNext()) {
            ClassManageStudent next = it.next();
            Iterator<ClassManageStudent> it2 = this.f40383j.iterator();
            while (true) {
                if (it2.hasNext()) {
                    ClassManageStudent next2 = it2.next();
                    if (C26117w.m106852d(next.getUid(), next2.getUid())) {
                        next2.setIntegral(next.getIntegral());
                        break;
                    }
                }
            }
        }
        this.f40384k.notifyDataSetChanged();
    }

    /* renamed from: F6 */
    public final void m45472F6(Result data) {
        if (data.getStatus() == 1) {
            this.f40378e = (ClassManageInfo) data.getData();
            this.f40382i.clear();
            List<ClassManageGroup> group = this.f40378e.getGroup();
            if (group != null && !group.isEmpty()) {
                m45492m6(group);
            }
            if (this.f40378e.getStudentCount() > 0) {
                m45484Z6(true);
            } else {
                this.f40383j.clear();
            }
            m45502t6();
            m45501s6();
            if (this.f40378e.getStudentCount() == 0 && this.f40382i.isEmpty()) {
                this.f40386m.setLoadEnable(false);
            }
            this.f40384k.notifyDataSetChanged();
            return;
        }
        this.f40388o.setVisibility(0);
        this.f40388o.setOnClickListener(new ViewOnClickListenerC11791z());
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: F7 */
    public final void m45473F7(List<StudentIntegral> studentIntegralList) {
        for (StudentIntegral studentIntegral : studentIntegralList) {
            Iterator<ClassManageStudent> it = this.f40383j.iterator();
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
        this.f40384k.notifyDataSetChanged();
    }

    /* renamed from: G6 */
    public final void m45474G6(Result data) {
        if (data.getStatus() == 1) {
            Clazz clazz = (Clazz) data.getData();
            if (clazz != null) {
                this.f40374a = clazz;
                this.f40375b = clazz.course;
            }
            m45483Y6();
        }
    }

    /* renamed from: H6 */
    public final void m45476H6(CourseBaseResponse data, ClassManageGroup group) {
        if (data.isStatus()) {
            m45493m7();
        } else {
            C6518a.m23606k(this, data.getMsg()).m23623s();
        }
    }

    /* renamed from: K6 */
    public final void m45477K6(Result data) {
        if (data.getStatus() == 1) {
            ArrayList<ClazzGroupPlan> arrayList = (ArrayList) data.getData();
            this.f40379f = arrayList;
            this.f40396w.m45872k(arrayList);
            ClazzGroupPlan clazzGroupPlan = this.f40397x;
            if (clazzGroupPlan != null) {
                this.f40396w.m45875n(clazzGroupPlan.getGroupPlanId());
            }
            m45497p7(this.f40379f);
            this.f40396w.m45871j();
            return;
        }
        this.f40388o.setVisibility(0);
        this.f40388o.setOnClickListener(new ViewOnClickListenerC11757a0());
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: L6 */
    public final void m45478L6(Result data) {
        if (data.getStatus() == 1) {
            ClassStudentListData classStudentListData = (ClassStudentListData) data.getData();
            this.f40385l = classStudentListData.getPage();
            int i11 = this.f40389p;
            if (i11 == 2) {
                this.f40393t = classStudentListData.getLastClazzPersonId();
            } else if (i11 == 0) {
                this.f40391r = classStudentListData.getLastClazzPersonId();
            } else {
                this.f40392s = classStudentListData.getLastClazzPersonId();
            }
            List<ClassManageStudent> list = classStudentListData.getList();
            if (this.f40385l <= 1) {
                this.f40383j.clear();
                if (list != null && !list.isEmpty()) {
                    ClassManageStudent classManageStudent = new ClassManageStudent();
                    classManageStudent.setType(1);
                    m45475G7(list);
                    this.f40383j.add(classManageStudent);
                }
            }
            this.f40383j.addAll(list);
            m45501s6();
            this.f40384k.notifyDataSetChanged();
            if (this.f40385l < classStudentListData.getPageCount()) {
                this.f40386m.setLoadEnable(true);
                this.f40386m.m107021g();
                return;
            } else {
                this.f40386m.setLoadEnable(false);
                this.f40386m.m107019e();
                this.f40387n.postDelayed(new RunnableC11789x(), 100L);
                return;
            }
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: V6 */
    public final void m45480V6() {
        String groupPlanId;
        if (m45479S6()) {
            this.f40397x = this.f40395v;
        }
        if (this.f40397x == null) {
            C6518a.m23606k(this, "分组方案不存在").m23623s();
            return;
        }
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) new C33346i().m135176k(new C11783r(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.ui.o
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f40946a.m45480V6();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class);
        String str = this.f40375b.f23564id;
        String str2 = this.f40374a.f23564id;
        ClazzGroupPlan clazzGroupPlan = this.f40397x;
        if (clazzGroupPlan == null) {
            groupPlanId = "";
        } else {
            groupPlanId = clazzGroupPlan.getGroupPlanId();
        }
        interfaceC37478d.m154162m0(str, str2, "t", groupPlanId).observe(this, new C11782q());
    }

    /* renamed from: Y6 */
    public final void m45483Y6() {
        if (m45479S6()) {
            m45480V6();
        } else {
            ((InterfaceC37478d) new C33346i().m135176k(new C11785t(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.ui.p
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f40947a.m45483Y6();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154176r(this.f40375b.f23564id, this.f40374a.f23564id, C37768e.m155323q(this).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f40375b.f23564id)).observe(this, new C11784s());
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
        if (!C26117w.m106867s(strM50859b) && C26117w.m106852d(strM50858a, this.f40374a.f23564id)) {
            this.f40374a.name = strM50859b;
            this.f40377d.getTitleView().setText(strM50859b);
        }
    }

    /* renamed from: g7 */
    public final void m45488g7(ClassManageStudent student) {
        if (C26117w.m106867s(student.getUrl())) {
            return;
        }
        C6934g.m25647g().m25674q(this, "", 2, C40492a.m164782i2(this.f40374a.f23564id, this.f40375b.f23564id, student.getUid(), "t", C37768e.m155323q(this).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f40375b.f23564id)));
    }

    /* renamed from: i7 */
    public final void m45490i7(Result result) {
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

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList<ClassManageStudent> parcelableArrayListExtra;
        ClassManageInfo classManageInfo;
        ClassManageGroup classManageGroup;
        ClassManageGroup classManageGroup2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65024) {
            if (resultCode == -1) {
                m45493m7();
                return;
            }
            return;
        }
        if (requestCode == 65025) {
            if (resultCode == -1) {
                m45493m7();
                return;
            }
            return;
        }
        if (requestCode == 65041) {
            m45493m7();
            return;
        }
        if (requestCode == 65027) {
            if (resultCode == -1 && data != null && (classManageGroup2 = (ClassManageGroup) data.getParcelableExtra("group")) != null) {
                m45494n6(classManageGroup2);
                m45501s6();
                this.f40384k.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 65028) {
            if (resultCode == -1 && data != null && (classManageGroup = (ClassManageGroup) data.getParcelableExtra("group")) != null) {
                m45485c7(classManageGroup);
                this.f40384k.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 65029) {
            if (resultCode == -1) {
                m45493m7();
                return;
            }
            return;
        }
        if (requestCode == 65030) {
            if (resultCode == -1 && data != null && (classManageInfo = (ClassManageInfo) data.getParcelableExtra("classInfo")) != null) {
                this.f40378e = classManageInfo;
                this.f40377d.getTitleView().setText(this.f40378e.getClazzName());
                return;
            }
            return;
        }
        if (requestCode == 65026) {
            if (resultCode == -1 && data != null) {
                boolean booleanExtra = data.getBooleanExtra("isChanged", false);
                boolean booleanExtra2 = data.getBooleanExtra("isScoreChange", false);
                if (booleanExtra) {
                    if (booleanExtra2) {
                        this.f40399z = booleanExtra2;
                        ArrayList<ClassManageStudent> parcelableArrayListExtra2 = data.getParcelableArrayListExtra("mStudentList");
                        if (parcelableArrayListExtra2 != null) {
                            this.f40398y = parcelableArrayListExtra2;
                        }
                    }
                    m45493m7();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65031) {
            if (resultCode == -1) {
                m45493m7();
            }
        } else if (requestCode == 65033) {
            if (resultCode == -1) {
                m45484Z6(true);
            }
        } else if (requestCode == 65040 && resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("mStudentList")) != null) {
            this.f40399z = true;
            this.f40398y = parcelableArrayListExtra;
            m45471E7(parcelableArrayListExtra);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick(500L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11 == this.f40377d.getTitleView()) {
            m45459u7();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_teacher_class_gorup_manager_new);
        if (!m45415P6()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        m45418R6();
        m45463x6();
        m45416Q6();
        m45481W6();
        initData();
        m45412N6();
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

    @Subscribe
    public void reloadData(C38148a event) {
        m45493m7();
    }
}
