package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.C12275i;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.ClassManageGroup;
import com.chaoxing.mobile.fanya.model.ClassManageInfo;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.vivo.push.PushClientConstants;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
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
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassGroupListActivity extends BaseActivity {

    /* renamed from: s */
    public static final int f42537s = 26233;

    /* renamed from: t */
    public static final int f42538t = 26240;

    /* renamed from: u */
    public static final int f42539u = 26241;

    /* renamed from: a */
    public Button f42540a;

    /* renamed from: b */
    public Button f42541b;

    /* renamed from: c */
    public TextView f42542c;

    /* renamed from: d */
    public SwipeRecyclerView f42543d;

    /* renamed from: e */
    public View f42544e;

    /* renamed from: f */
    public View f42545f;

    /* renamed from: g */
    public TextView f42546g;

    /* renamed from: h */
    public Clazz f42547h;

    /* renamed from: i */
    public Course f42548i;

    /* renamed from: j */
    public CourseAuthority f42549j;

    /* renamed from: k */
    public ClassManageInfo f42550k;

    /* renamed from: m */
    public ClassGroupManageAdapter f42552m;

    /* renamed from: l */
    public ArrayList<ClassManageGroup> f42551l = new ArrayList<>();

    /* renamed from: n */
    public InterfaceC37623e f42553n = new C12375d();

    /* renamed from: o */
    public InterfaceC37621c f42554o = new C12379h();

    /* renamed from: p */
    public InterfaceC37626h f42555p = new C12380i();

    /* renamed from: q */
    public Paint f42556q = new Paint();

    /* renamed from: r */
    public View.OnClickListener f42557r = new ViewOnClickListenerC12381j();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupListActivity$a */
    public class C12372a implements Observer<C32518b<Result>> {
        public C12372a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassGroupListActivity.this.f42544e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassGroupListActivity.this.f42544e.setVisibility(8);
                ClassGroupListActivity.this.m47936y5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassGroupListActivity.this.f42544e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupListActivity$b */
    public class C12373b extends AbstractC22114a<Result> {
        public C12373b(AppCompatActivity activity, InterfaceC22118e callback) {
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupListActivity$c */
    public class ViewOnClickListenerC12374c implements View.OnClickListener {
        public ViewOnClickListenerC12374c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ClassGroupListActivity.this.m47912E5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupListActivity$d */
    public class C12375d implements InterfaceC37623e {
        public C12375d() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (!CommonUtils.isFastClick()) {
                ClassManageGroup classManageGroupM47948A = ClassGroupListActivity.this.f42552m.m47948A(position);
                int iM154651c = menuBridge.m154651c();
                if (iM154651c == 0) {
                    menuBridge.m154649a();
                    ClassGroupListActivity.this.m47941v5(classManageGroupM47948A);
                } else if (iM154651c == 1) {
                    menuBridge.m154649a();
                    ClassGroupListActivity.this.m47915I5(classManageGroupM47948A);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupListActivity$e */
    public class DialogInterfaceOnClickListenerC12376e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageGroup f42562a;

        public DialogInterfaceOnClickListenerC12376e(final ClassManageGroup val$group) {
            this.f42562a = val$group;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ClassGroupListActivity.this.m47940u5(this.f42562a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupListActivity$f */
    public class C12377f implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ClassManageGroup f42564a;

        public C12377f(final ClassManageGroup val$group) {
            this.f42564a = val$group;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassGroupListActivity.this.f42544e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassGroupListActivity.this.f42544e.setVisibility(8);
                ClassGroupListActivity.this.m47937z5(apiResponse.f125855c, this.f42564a);
            } else if (apiResponse.m132373d()) {
                ClassGroupListActivity.this.f42544e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupListActivity$g */
    public class C12378g extends AbstractC22114a<CourseBaseResponse> {
        public C12378g(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupListActivity$h */
    public class C12379h implements InterfaceC37621c {
        public C12379h() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            ClassGroupListActivity.this.m47914G5(ClassGroupListActivity.this.f42552m.m47948A(position));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupListActivity$i */
    public class C12380i implements InterfaceC37626h {
        public C12380i() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            if (ClassGroupListActivity.this.f42552m.getItemViewType(position) == 0) {
                ClassGroupListActivity classGroupListActivity = ClassGroupListActivity.this;
                swipeRightMenu.m154641a(classGroupListActivity.m47935x5(classGroupListActivity.getString(C8207R.string.common_rename), ClassGroupListActivity.this.getResources().getColor(C8207R.color.common_stick)));
                ClassGroupListActivity classGroupListActivity2 = ClassGroupListActivity.this;
                swipeRightMenu.m154641a(classGroupListActivity2.m47935x5(classGroupListActivity2.getString(C8207R.string.grouplist_Dismiss), ClassGroupListActivity.this.getResources().getColor(C8207R.color.common_delete)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupListActivity$j */
    public class ViewOnClickListenerC12381j implements View.OnClickListener {
        public ViewOnClickListenerC12381j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                ClassGroupListActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight || id2 == C8207R.id.tvEmptyMessage) {
                ClassGroupListActivity.this.m47933t5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupListActivity$k */
    public class C12382k implements Observer<CourseAuthority> {
        public C12382k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority authoritie) {
            ClassGroupListActivity.this.f42549j = authoritie;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassGroupListActivity$l */
    public class C12383l implements InterfaceC22118e {
        public C12383l() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ClassGroupListActivity.this.m47934w5();
        }
    }

    /* renamed from: C5 */
    public static void m47911C5(Context context, String classId, String courseId, String className) {
        Bundle bundle = new Bundle();
        bundle.putString("classId", classId);
        bundle.putString("courseId", courseId);
        bundle.putString(PushClientConstants.TAG_CLASS_NAME, className);
        Intent intent = new Intent(context, (Class<?>) ClassGroupListActivity.class);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E5 */
    public void m47912E5() {
        ((InterfaceC37478d) new C33346i().m135176k(new C12373b(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.g
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45192a.m47912E5();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154154j1(this.f42548i.f23564id, this.f42547h.f23564id, "t").observe(this, new C12372a());
    }

    /* renamed from: F5 */
    private void m47913F5(ClassManageGroup group) {
        Iterator<ClassManageGroup> it = this.f42551l.iterator();
        while (it.hasNext()) {
            ClassManageGroup next = it.next();
            if (next.getGroupId() == group.getGroupId()) {
                next.setGroupName(group.getGroupName());
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G5 */
    public void m47914G5(ClassManageGroup group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("classInfo", this.f42550k);
        bundle.putParcelable("group", group);
        bundle.putParcelable("authority", this.f42549j);
        bundle.putInt("option", 1);
        C12265d.m47318b().m47322e("course", this.f42548i);
        C12265d.m47318b().m47322e("clazz", this.f42547h);
        new Intent(this, (Class<?>) ClassStudentListFragment.class).putExtras(bundle);
        C8107h.m31048c(this, ClassStudentListFragment.class, bundle, 26240);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I5 */
    public void m47915I5(ClassManageGroup group) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.class_manage_dismiss_group);
        customerDialog.m24869N(getString(C8207R.string.grouplist_Dismiss), new DialogInterfaceOnClickListenerC12376e(group)).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.show();
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f42540a = button;
        button.setOnClickListener(this.f42557r);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f42541b = button2;
        button2.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.icon_group_add, 0, 0, 0);
        this.f42541b.setVisibility(8);
        this.f42541b.setOnClickListener(this.f42557r);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f42542c = textView;
        textView.setText(getResources().getString(C8207R.string.class_group_manage));
        this.f42544e = findViewById(C8207R.id.loadingView);
        this.f42545f = findViewById(C8207R.id.reloadView);
        this.f42546g = (TextView) findViewById(C8207R.id.tvEmptyMessage);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_group);
        this.f42543d = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f42552m = new ClassGroupManageAdapter(this, this.f42551l);
        this.f42543d.setSwipeMenuCreator(this.f42555p);
        this.f42543d.setOnItemMenuClickListener(this.f42553n);
        this.f42543d.setOnItemClickListener(this.f42554o);
        this.f42543d.setAdapter(this.f42552m);
    }

    /* renamed from: s5 */
    private void m47932s5(ClassManageGroup group) {
        if (group == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(group);
        Iterator<ClassManageGroup> it = this.f42551l.iterator();
        int groupStudentCount = 0;
        while (it.hasNext()) {
            ClassManageGroup next = it.next();
            arrayList.add(next);
            groupStudentCount += next.getGroupStudentCount();
        }
        if (this.f42550k.getStudentCount() > groupStudentCount) {
            ClassManageGroup classManageGroup = new ClassManageGroup();
            classManageGroup.setGroupId(0L);
            classManageGroup.setGroupName(getString(C8207R.string.class_manager_no_group));
            classManageGroup.setGroupStudentCount(this.f42550k.getStudentCount() - groupStudentCount);
            classManageGroup.setType(2);
            arrayList.add(classManageGroup);
        }
        this.f42551l.clear();
        this.f42551l.addAll(arrayList);
        this.f42552m.notifyDataSetChanged();
        m47939H5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m47933t5() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f42548i);
        bundle.putParcelable("class", this.f42547h);
        bundle.putInt("mode", 2);
        ClassManageGroupEditActivity.m48094t5(this, bundle, f42537s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m47934w5() {
        if (this.f42549j == null) {
            C12315i.m47565A().m47602v(this.f42548i.f23564id, this, new C12383l()).observe(this, new C12382k());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public C37627i m47935x5(String menu, int backgroundColor) {
        this.f42556q.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f42556q.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* renamed from: A5 */
    public final void m47938A5(String classId, String courseId, String className) {
        Clazz clazz = new Clazz();
        this.f42547h = clazz;
        clazz.f23564id = classId;
        clazz.name = className;
        Course course = new Course();
        this.f42548i = course;
        course.f23564id = courseId;
    }

    /* renamed from: H5 */
    public final void m47939H5() {
        if (!this.f42551l.isEmpty()) {
            this.f42546g.setVisibility(8);
            return;
        }
        this.f42546g.setVisibility(0);
        String string = getString(C8207R.string.class_no_group_tips);
        String string2 = getString(C8207R.string.class_no_group_tips1);
        if (this.f42550k.getGroupPower() != 1) {
            this.f42546g.setText(string);
            return;
        }
        int iIndexOf = string.indexOf(string2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iIndexOf, string2.length() + iIndexOf, 33);
        this.f42546g.setText(spannableStringBuilder);
        this.f42546g.setOnClickListener(this.f42557r);
    }

    /* renamed from: u5 */
    public final void m47940u5(final ClassManageGroup group) {
        ((InterfaceC37478d) new C33346i().m135176k(new C12378g(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.h
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45209a.m47940u5(group);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154127a1(this.f42548i.f23564id, this.f42547h.f23564id, group.getGroupId()).observe(this, new C12377f(group));
    }

    /* renamed from: v5 */
    public final void m47941v5(ClassManageGroup group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f42548i);
        bundle.putParcelable("class", this.f42547h);
        bundle.putParcelable("group", group);
        bundle.putInt("mode", 1);
        ClassManageGroupEditActivity.m48094t5(this, bundle, f42539u);
    }

    /* renamed from: q5 */
    private void m47931q5(List<ClassManageGroup> groups) {
        int groupStudentCount = 0;
        for (ClassManageGroup classManageGroup : groups) {
            this.f42551l.add(classManageGroup);
            groupStudentCount += classManageGroup.getGroupStudentCount();
        }
        if (this.f42550k.getStudentCount() > groupStudentCount) {
            ClassManageGroup classManageGroup2 = new ClassManageGroup();
            classManageGroup2.setGroupId(0L);
            classManageGroup2.setGroupName(getString(C8207R.string.class_manager_no_group));
            classManageGroup2.setGroupStudentCount(this.f42550k.getStudentCount() - groupStudentCount);
            classManageGroup2.setType(2);
            this.f42551l.add(classManageGroup2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m47936y5(Result data) {
        if (data.getStatus() == 1) {
            this.f42550k = (ClassManageInfo) data.getData();
            this.f42551l.clear();
            ClassManageInfo classManageInfo = this.f42550k;
            if (classManageInfo != null && classManageInfo.getGroupPower() == 1) {
                this.f42541b.setVisibility(0);
            } else {
                this.f42541b.setVisibility(8);
            }
            List<ClassManageGroup> group = this.f42550k.getGroup();
            if (group != null && !group.isEmpty()) {
                m47931q5(group);
            }
            m47939H5();
            this.f42552m.m47949B(this.f42550k);
            this.f42552m.notifyDataSetChanged();
            return;
        }
        this.f42545f.setVisibility(0);
        this.f42545f.setOnClickListener(new ViewOnClickListenerC12374c());
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m47937z5(CourseBaseResponse data, ClassManageGroup group) {
        if (data.isStatus()) {
            m47912E5();
        } else {
            C6518a.m23606k(this, data.getMsg()).m23623s();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ClassManageGroup classManageGroup;
        ClassManageGroup classManageGroup2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 26233) {
            if (data != null && (classManageGroup2 = (ClassManageGroup) data.getParcelableExtra("group")) != null) {
                m47932s5(classManageGroup2);
                m47939H5();
                this.f42552m.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 26241) {
            if (data != null && (classManageGroup = (ClassManageGroup) data.getParcelableExtra("group")) != null) {
                m47913F5(classManageGroup);
                this.f42552m.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 26240 && data != null && data.getBooleanExtra("isChanged", false)) {
            m47912E5();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_class_group_list);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            m47938A5(extras.getString("classId"), extras.getString("courseId"), extras.getString(PushClientConstants.TAG_CLASS_NAME));
        }
        initView();
        m47934w5();
        m47912E5();
        NBSAppInstrumentation.activityCreateEndIns();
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
}
