package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.ClazzGroupPlan;
import com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem;
import com.chaoxing.mobile.fanya.C12275i;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.ClassManageGroup;
import com.chaoxing.mobile.fanya.model.ClassManageInfo;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;
import p814oh.C38148a;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassManageChooseGroupActivity extends BaseActivity {

    /* renamed from: o */
    public static final int f42688o = 65280;

    /* renamed from: a */
    public Clazz f42689a;

    /* renamed from: b */
    public Course f42690b;

    /* renamed from: c */
    public String f42691c;

    /* renamed from: d */
    public ArrayList<ClassManageGroup> f42692d = new ArrayList<>();

    /* renamed from: e */
    public View f42693e;

    /* renamed from: f */
    public Button f42694f;

    /* renamed from: g */
    public TextView f42695g;

    /* renamed from: h */
    public RecyclerView f42696h;

    /* renamed from: i */
    public View f42697i;

    /* renamed from: j */
    public C12422h f42698j;

    /* renamed from: k */
    public ClassManageGroup f42699k;

    /* renamed from: l */
    public View f42700l;

    /* renamed from: m */
    public CourseAuthority f42701m;

    /* renamed from: n */
    public ClazzGroupPlan f42702n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseGroupActivity$a */
    public class C12415a implements Observer<CourseAuthority> {
        public C12415a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority authoritie) {
            ClassManageChooseGroupActivity.this.f42701m = authoritie;
            ClassManageChooseGroupActivity.this.m48051A5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseGroupActivity$b */
    public class C12416b implements InterfaceC22118e {
        public C12416b() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ClassManageChooseGroupActivity.this.m48066s5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseGroupActivity$c */
    public class C12417c implements Observer<C32518b<Result>> {
        public C12417c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassManageChooseGroupActivity.this.f42697i.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassManageChooseGroupActivity.this.f42697i.setVisibility(8);
                ClassManageChooseGroupActivity.this.m48074u5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassManageChooseGroupActivity.this.f42697i.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseGroupActivity$d */
    public class C12418d extends AbstractC22114a<Result> {
        public C12418d(AppCompatActivity activity, InterfaceC22118e callback) {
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
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseGroupActivity$e */
    public class C12419e implements Observer<C32518b<CourseBaseResponse>> {
        public C12419e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                ClassManageChooseGroupActivity.this.f42697i.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                ClassManageChooseGroupActivity.this.f42697i.setVisibility(8);
                ClassManageChooseGroupActivity.this.m48073t5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                ClassManageChooseGroupActivity.this.f42697i.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseGroupActivity$f */
    public class C12420f extends AbstractC22114a<CourseBaseResponse> {
        public C12420f(AppCompatActivity activity, InterfaceC22118e callback) {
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
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseGroupActivity$g */
    public class ViewOnClickListenerC12421g implements View.OnClickListener {
        public ViewOnClickListenerC12421g() {
        }

        public /* synthetic */ ViewOnClickListenerC12421g(ClassManageChooseGroupActivity classManageChooseGroupActivity, C12415a c12415a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnRight) {
                ClassManageChooseGroupActivity.this.m48065q5();
            } else if (id2 == C8207R.id.btnLeft) {
                ClassManageChooseGroupActivity.this.onBackPressed();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseGroupActivity$h */
    public class C12422h extends RecyclerView.Adapter<C12423i> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseGroupActivity$h$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ClassManageGroup f42711a;

            public a(final ClassManageGroup val$group) {
                this.f42711a = val$group;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (this.f42711a.getGroupId() != ClassManageChooseGroupActivity.this.f42699k.getGroupId()) {
                    ClassManageChooseGroupActivity.this.m48072l5(this.f42711a);
                    NBSActionInstrumentation.onClickEventExit();
                } else {
                    NBSActionInstrumentation.onClickEventExit();
                }
            }
        }

        public C12422h() {
        }

        public /* synthetic */ C12422h(ClassManageChooseGroupActivity classManageChooseGroupActivity, C12415a c12415a) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return ClassManageChooseGroupActivity.this.f42692d.size();
        }

        /* renamed from: n */
        public void m48081n(@NonNull C12423i holder, int position) {
            ClassManageGroup classManageGroup = (ClassManageGroup) ClassManageChooseGroupActivity.this.f42692d.get(position);
            if (classManageGroup == null) {
                return;
            }
            holder.f42714b.setText(classManageGroup.getGroupName());
            holder.f42716d.setOnClickListener(new a(classManageGroup));
            holder.f42717e.setCanSlide(false);
            if (classManageGroup.getGroupId() == ClassManageChooseGroupActivity.this.f42699k.getGroupId()) {
                holder.f42714b.setTextColor(Color.parseColor(WheelView.f45511y));
            } else {
                holder.f42714b.setTextColor(Color.parseColor("#333333"));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public C12423i onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return ClassManageChooseGroupActivity.this.new C12423i(LayoutInflater.from(ClassManageChooseGroupActivity.this).inflate(C8207R.layout.item_class_manage_group, (ViewGroup) null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            m48081n((C12423i) holder, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseGroupActivity$i */
    public class C12423i extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f42713a;

        /* renamed from: b */
        public TextView f42714b;

        /* renamed from: c */
        public TextView f42715c;

        /* renamed from: d */
        public View f42716d;

        /* renamed from: e */
        public SwipeLeftDeleteItem f42717e;

        public C12423i(View itemView) {
            super(itemView);
            this.f42714b = (TextView) itemView.findViewById(C8207R.id.tvGroupName);
            this.f42715c = (TextView) itemView.findViewById(C8207R.id.tvStudentCount);
            this.f42716d = itemView.findViewById(C8207R.id.rlContainer);
            this.f42715c.setVisibility(8);
            View viewFindViewById = itemView.findViewById(C8207R.id.ivDelteGroup);
            this.f42713a = viewFindViewById;
            viewFindViewById.setVisibility(8);
            this.f42717e = (SwipeLeftDeleteItem) itemView.findViewById(C8207R.id.rootView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m48051A5() {
        CourseAuthority courseAuthority = this.f42701m;
        if (courseAuthority == null || courseAuthority.getClazzManage() != 1) {
            this.f42694f.setVisibility(8);
        } else {
            this.f42694f.setText(C8207R.string.class_manager_new_group);
            this.f42694f.setVisibility(0);
        }
    }

    private void initData() {
        this.f42694f.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f42695g.setText(C8207R.string.class_manager_select_group);
        this.f42696h.setLayoutManager(new LinearLayoutManager(this));
        C12422h c12422h = new C12422h(this, null);
        this.f42698j = c12422h;
        this.f42696h.setAdapter(c12422h);
        m48075z5();
    }

    /* renamed from: n5 */
    private void m48064n5() {
        if (this.f42692d.isEmpty()) {
            this.f42700l.setVisibility(0);
        } else {
            this.f42700l.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m48065q5() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f42690b);
        bundle.putParcelable("class", this.f42689a);
        bundle.putParcelable("class", this.f42689a);
        bundle.putParcelable("classGroupPlan", this.f42702n);
        bundle.putInt("mode", 2);
        ClassManageGroupEditActivity.m48094t5(this, bundle, 65280);
    }

    /* renamed from: v5 */
    private void m48067v5() {
        C12415a c12415a = null;
        this.f42693e.setOnClickListener(new ViewOnClickListenerC12421g(this, c12415a));
        this.f42694f.setOnClickListener(new ViewOnClickListenerC12421g(this, c12415a));
    }

    /* renamed from: x5 */
    private void m48069x5() {
        this.f42693e = findViewById(C8207R.id.btnLeft);
        this.f42694f = (Button) findViewById(C8207R.id.btnRight);
        this.f42695g = (TextView) findViewById(C8207R.id.tvTitle);
        this.f42696h = (RecyclerView) findViewById(C8207R.id.rvGroups);
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f42697i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.tvEmptyMessage);
        this.f42700l = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
    }

    /* renamed from: y5 */
    public static void m48070y5(Activity activity, Bundle bundle, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) ClassManageChooseGroupActivity.class);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: j5 */
    public final void m48071j5(ClassManageGroup group) {
        if (this.f42692d.isEmpty()) {
            this.f42692d.add(group);
            ClassManageGroup classManageGroup = new ClassManageGroup();
            classManageGroup.setGroupId(0L);
            classManageGroup.setType(2);
            classManageGroup.setGroupName(getString(C8207R.string.class_manager_no_group));
            this.f42692d.add(classManageGroup);
            return;
        }
        int size = this.f42692d.size();
        while (true) {
            size--;
            if (size < 0) {
                size = -1;
                break;
            }
            ClassManageGroup classManageGroup2 = this.f42692d.get(size);
            if (classManageGroup2 != null && classManageGroup2.getGroupId() == 0 && classManageGroup2.getType() == 2) {
                break;
            }
        }
        if (size != -1) {
            this.f42692d.add(size, group);
        }
    }

    /* renamed from: l5 */
    public final void m48072l5(final ClassManageGroup group) {
        ((InterfaceC37478d) new C33346i().m135176k(new C12420f(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.o
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45259a.m48072l5(group);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154062C0(this.f42690b.f23564id, this.f42689a.f23564id, this.f42691c, group.getGroupId(), this.f42702n.getGroupPlanId()).observe(this, new C12419e());
    }

    /* renamed from: z5 */
    public final void m48075z5() {
        if (this.f42702n == null) {
            return;
        }
        ((InterfaceC37478d) new C33346i().m135176k(new C12418d(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.p
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45269a.m48075z5();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154162m0(this.f42690b.f23564id, this.f42689a.f23564id, "t", this.f42702n.getGroupPlanId()).observe(this, new C12417c());
        this.f42697i.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m48066s5() {
        C12315i.m47565A().m47602v(this.f42690b.f23564id, this, new C12416b()).observe(this, new C12415a());
    }

    /* renamed from: w5 */
    private boolean m48068w5() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return false;
        }
        this.f42689a = (Clazz) extras.getParcelable("class");
        this.f42690b = (Course) extras.getParcelable("course");
        this.f42699k = (ClassManageGroup) extras.getParcelable("group");
        this.f42702n = (ClazzGroupPlan) extras.getParcelable("groupPlan");
        this.f42691c = extras.getString("userId");
        this.f42701m = (CourseAuthority) extras.getParcelable("authority");
        if (this.f42699k == null) {
            this.f42699k = new ClassManageGroup();
        }
        if (this.f42689a == null || this.f42690b == null || C26117w.m106867s(this.f42691c)) {
            return false;
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ClassManageGroup classManageGroup;
        if (requestCode == 65280 && data != null && (classManageGroup = (ClassManageGroup) data.getParcelableExtra("group")) != null) {
            this.f42692d.add(classManageGroup);
            m48064n5();
            this.f42698j.notifyDataSetChanged();
            EventBus.getDefault().post(new C38148a());
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_class_manage_choose_group);
        if (!m48068w5()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        m48069x5();
        initData();
        if (this.f42701m == null) {
            m48066s5();
        } else {
            m48051A5();
        }
        m48067v5();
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

    /* renamed from: t5 */
    public final void m48073t5(CourseBaseResponse data) {
        if (data.getResult() == 1) {
            C6518a.m23606k(this, "移动成功").m23623s();
            Intent intent = new Intent();
            intent.putExtra("groups", this.f42692d);
            intent.putExtra("userId", this.f42691c);
            setResult(-1, intent);
            finish();
            return;
        }
        C6518a.m23606k(this, data.getMsg()).m23623s();
    }

    /* renamed from: u5 */
    public final void m48074u5(Result data) {
        if (data.getStatus() == 1) {
            ClassManageInfo classManageInfo = (ClassManageInfo) data.getData();
            this.f42692d.clear();
            this.f42692d.addAll(classManageInfo.getGroup());
            m48064n5();
            this.f42698j.notifyDataSetChanged();
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }
}
