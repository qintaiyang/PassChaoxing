package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectAdapter;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.fanya.viewmodel.CourseChapterSelectViewModel;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseChapterSelectorActivity extends BaseActivity {

    /* renamed from: j */
    public static final String f43576j = "params";

    /* renamed from: a */
    public CToolbar f43577a;

    /* renamed from: b */
    public View f43578b;

    /* renamed from: c */
    public SwipeRecyclerView f43579c;

    /* renamed from: d */
    public View f43580d;

    /* renamed from: e */
    public CourseChapterSelectAdapter f43581e;

    /* renamed from: f */
    public CourseChapterSelectViewModel f43582f;

    /* renamed from: g */
    public InterfaceC37621c f43583g = new C12711b();

    /* renamed from: h */
    public CToolbar.InterfaceC8173c f43584h = new C12712c();

    /* renamed from: i */
    public CourseChapterSelectAdapter.InterfaceC12708d f43585i = new C12713d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C12709a();
        private Course course;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.CourseChapterSelectorActivity$Params$a */
        public class C12709a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.course = (Course) in2.readParcelable(Course.class.getClassLoader());
        }

        public Course getCourse() {
            return this.course;
        }

        public Params setCourse(Course course) {
            this.course = course;
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.course, flags);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseChapterSelectorActivity$a */
    public class ViewOnClickListenerC12710a implements View.OnClickListener {
        public ViewOnClickListenerC12710a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseChapterSelectorActivity.this.f43582f.m51085r(CourseChapterSelectorActivity.this);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseChapterSelectorActivity$b */
    public class C12711b implements InterfaceC37621c {
        public C12711b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            Knowledge knowledge = (Knowledge) CourseChapterSelectorActivity.this.f43581e.getItem(position);
            if (knowledge.layer != 1) {
                CourseChapterSelectorActivity.this.m49264n5(knowledge);
                return;
            }
            CheckBox checkBox = (CheckBox) view.findViewById(C8207R.id.cbSelector);
            if (checkBox != null) {
                checkBox.setChecked(!checkBox.isChecked());
            }
            CourseChapterSelectorActivity.this.f43581e.notifyDataSetChanged();
            CourseChapterSelectorActivity.this.m49265q5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseChapterSelectorActivity$c */
    public class C12712c implements CToolbar.InterfaceC8173c {
        public C12712c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CourseChapterSelectorActivity.this.f43577a.getRightAction()) {
                if (CourseChapterSelectorActivity.this.f43582f.m51083p().size() > 0) {
                    CourseChapterSelectorActivity.this.m49267s5();
                }
            } else if (view != CourseChapterSelectorActivity.this.f43577a.getLeftAction2()) {
                if (view == CourseChapterSelectorActivity.this.f43577a.getLeftAction()) {
                    CourseChapterSelectorActivity.this.onBackPressed();
                }
            } else {
                if (CourseChapterSelectorActivity.this.f43582f.m51084q()) {
                    CourseChapterSelectorActivity.this.f43582f.m51075h();
                } else {
                    CourseChapterSelectorActivity.this.f43582f.m51074a();
                }
                CourseChapterSelectorActivity.this.f43581e.notifyDataSetChanged();
                CourseChapterSelectorActivity.this.m49265q5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseChapterSelectorActivity$d */
    public class C12713d implements CourseChapterSelectAdapter.InterfaceC12708d {
        public C12713d() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectAdapter.InterfaceC12708d
        /* renamed from: a */
        public boolean mo25735a(Knowledge chapter) {
            return CourseChapterSelectorActivity.this.f43582f.m51076i(chapter);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectAdapter.InterfaceC12708d
        /* renamed from: b */
        public void mo25736b(boolean selected, Knowledge chapter) {
            CourseChapterSelectorActivity.this.f43582f.m51086s(selected, chapter);
            CourseChapterSelectorActivity.this.f43581e.notifyDataSetChanged();
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m49250T4(CourseChapterSelectorActivity courseChapterSelectorActivity, Boolean bool) {
        courseChapterSelectorActivity.f43580d.setVisibility(bool.booleanValue() ? 0 : 8);
        courseChapterSelectorActivity.f43580d.setOnClickListener(courseChapterSelectorActivity.new ViewOnClickListenerC12710a());
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m49252W4(CourseChapterSelectorActivity courseChapterSelectorActivity, List list) {
        courseChapterSelectorActivity.f43577a.getTitleView().setText(courseChapterSelectorActivity.f43582f.m51080m().course.name);
        courseChapterSelectorActivity.f43581e.m49247o(list);
    }

    /* renamed from: h5 */
    private void m49260h5() {
        this.f43579c.setLayoutManager(new LinearLayoutManager(this));
        CourseChapterSelectAdapter courseChapterSelectAdapter = new CourseChapterSelectAdapter(this);
        this.f43581e = courseChapterSelectAdapter;
        courseChapterSelectAdapter.m49249q(this.f43585i);
        this.f43579c.setOnItemClickListener(this.f43583g);
        this.f43579c.setAdapter(this.f43581e);
    }

    /* renamed from: i5 */
    public static void m49261i5(Activity activity, Course course) {
        Params course2 = new Params().setCourse(course);
        Intent intent = new Intent(activity, (Class<?>) CourseChapterSelectorActivity.class);
        intent.putExtra("params", course2);
        activity.startActivity(intent);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.titleBar);
        this.f43577a = cToolbar;
        cToolbar.setOnActionClickListener(this.f43584h);
        this.f43577a.getRightAction().setVisibility(0);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f43578b = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.reload);
        this.f43580d = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f43579c = (SwipeRecyclerView) findViewById(C8207R.id.lv_chapter);
    }

    /* renamed from: j5 */
    public static void m49262j5(Activity activity, Course course, int requestCode) {
        Params course2 = new Params().setCourse(course);
        Intent intent = new Intent(activity, (Class<?>) CourseChapterSelectorActivity.class);
        intent.putExtra("params", course2);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: l5 */
    public static void m49263l5(Fragment fragment, Course course, int requestCode) {
        Params course2 = new Params().setCourse(course);
        Intent intent = new Intent(fragment.getContext(), (Class<?>) CourseChapterSelectorActivity.class);
        intent.putExtra("params", course2);
        fragment.startActivityForResult(intent, requestCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m49264n5(Knowledge chapter) {
        if (chapter.layer == 1) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) ChapterDetailActivity.class);
        intent.putExtra("knowledgeId", chapter.f23564id);
        intent.putExtra("courseId", this.f43582f.m51080m().course.f23564id);
        intent.putExtra("comefrom", ChapterDetailActivity.f21981R);
        intent.putExtra("singleBrowse", true);
        intent.putExtra("isMirror", this.f43582f.m51080m().course.isMirror);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m49265q5() {
        if (this.f43582f.m51084q()) {
            this.f43577a.getLeftAction2().setText(getString(C25727R.string.public_cancel_select_all));
        } else {
            this.f43577a.getLeftAction2().setText(getString(C25727R.string.public_select_all));
        }
        this.f43577a.getLeftAction2().setTextColor(Color.parseColor(WheelView.f45509w));
        this.f43577a.getLeftAction2().setVisibility(0);
        if (this.f43582f.m51083p().size() > 0) {
            this.f43577a.getRightAction().setText(getString(C8207R.string.comment_done) + "(" + this.f43582f.m51083p().size() + ")");
            this.f43577a.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
        } else {
            this.f43577a.getRightAction().setText(getString(C8207R.string.comment_done));
            this.f43577a.getRightAction().setTextColor(Color.parseColor("#999999"));
        }
        this.f43577a.getRightAction().setVisibility(0);
    }

    /* renamed from: t5 */
    private void m49266t5() {
        this.f43582f.m51078k().observe(this, new Observer() { // from class: com.chaoxing.mobile.fanya.ui.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseChapterSelectorActivity.m49252W4(this.f45222a, (List) obj);
            }
        });
        this.f43582f.m51079l().observe(this, new Observer() { // from class: com.chaoxing.mobile.fanya.ui.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f45227a.f43578b.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
            }
        });
        this.f43582f.m51082o().observe(this, new Observer() { // from class: com.chaoxing.mobile.fanya.ui.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseChapterSelectorActivity.m49250T4(this.f45251a, (Boolean) obj);
            }
        });
        this.f43582f.m51081n().observe(this, new Observer() { // from class: com.chaoxing.mobile.fanya.ui.n0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f45256a.m49265q5();
            }
        });
    }

    private void init() {
        m49260h5();
        m49265q5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_selector);
        Params params = (Params) getIntent().getParcelableExtra("params");
        CourseChapterSelectViewModel courseChapterSelectViewModel = (CourseChapterSelectViewModel) new ViewModelProvider(this).get(CourseChapterSelectViewModel.class);
        this.f43582f = courseChapterSelectViewModel;
        courseChapterSelectViewModel.m51087u(params);
        initView();
        init();
        this.f43582f.m51085r(this);
        m49266t5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C13188j0.m50812b().m50813a();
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

    /* renamed from: s5 */
    public final void m49267s5() {
        C13188j0.m50812b().m50815d(this.f43582f.m51080m().course, this.f43582f.m51083p());
        setResult(-1);
        finish();
    }
}
