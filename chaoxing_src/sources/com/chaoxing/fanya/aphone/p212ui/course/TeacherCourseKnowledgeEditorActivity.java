package com.chaoxing.fanya.aphone.p212ui.course;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.p212ui.course.C7376o;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.p225ui.adapter.CourseChapterListAdapter;
import com.chaoxing.mobile.course.persistence.C11590m0;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import n30.InterfaceC37865b;
import n30.InterfaceC37867d;
import org.json.JSONArray;
import org.json.JSONObject;
import p983ub.C40492a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TeacherCourseKnowledgeEditorActivity extends BaseActivity {

    /* renamed from: a */
    public Course f23163a;

    /* renamed from: b */
    public CToolbar f23164b;

    /* renamed from: c */
    public AppCompatTextView f23165c;

    /* renamed from: d */
    public ImageView f23166d;

    /* renamed from: e */
    public SwipeRecyclerView f23167e;

    /* renamed from: f */
    public View f23168f;

    /* renamed from: g */
    public CourseChapterListAdapter f23169g;

    /* renamed from: i */
    public boolean f23171i;

    /* renamed from: j */
    public int f23172j;

    /* renamed from: k */
    public int f23173k;

    /* renamed from: l */
    public View f23174l;

    /* renamed from: h */
    public ArrayList<Knowledge> f23170h = new ArrayList<>();

    /* renamed from: m */
    public CourseChapterListAdapter.InterfaceC11868i f23175m = new C7300b();

    /* renamed from: n */
    public InterfaceC37865b f23176n = new C7301c();

    /* renamed from: o */
    public int f23177o = -1;

    /* renamed from: p */
    public int f23178p = -1;

    /* renamed from: q */
    public boolean f23179q = false;

    /* renamed from: r */
    public InterfaceC37867d f23180r = new C7302d();

    /* renamed from: s */
    public CToolbar.InterfaceC8173c f23181s = new C7303e();

    /* renamed from: t */
    public View.OnClickListener f23182t = new ViewOnClickListenerC7304f();

    /* renamed from: u */
    public List<String> f23183u = new ArrayList();

    /* renamed from: v */
    public DragSortListView.InterfaceC29071j f23184v = new C7307i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseKnowledgeEditorActivity$a */
    public class C7299a implements InterfaceC22118e {
        public C7299a() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherCourseKnowledgeEditorActivity.this.m27092F5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseKnowledgeEditorActivity$b */
    public class C7300b implements CourseChapterListAdapter.InterfaceC11868i {
        public C7300b() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.CourseChapterListAdapter.InterfaceC11868i
        /* renamed from: b */
        public void mo27098b(RecyclerView.ViewHolder holder) {
            TeacherCourseKnowledgeEditorActivity.this.f23167e.m131427y(holder);
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.CourseChapterListAdapter.InterfaceC11868i
        /* renamed from: c */
        public void mo27099c(Knowledge chapter) {
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.CourseChapterListAdapter.InterfaceC11868i
        /* renamed from: a */
        public void mo27097a(int position, Knowledge item) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseKnowledgeEditorActivity$c */
    public class C7301c implements InterfaceC37865b {
        public C7301c() {
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: a */
        public boolean mo27100a(RecyclerView.ViewHolder srcHolder, RecyclerView.ViewHolder targetHolder) {
            int adapterPosition = srcHolder.getAdapterPosition();
            int adapterPosition2 = targetHolder.getAdapterPosition();
            if (TeacherCourseKnowledgeEditorActivity.this.f23172j == 0 && adapterPosition2 == 0) {
                return true;
            }
            Collections.swap(TeacherCourseKnowledgeEditorActivity.this.f23170h, adapterPosition, adapterPosition2);
            TeacherCourseKnowledgeEditorActivity.this.f23169g.notifyItemMoved(adapterPosition, adapterPosition2);
            return true;
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: b */
        public void mo27101b(RecyclerView.ViewHolder srcHolder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseKnowledgeEditorActivity$d */
    public class C7302d implements InterfaceC37867d {

        /* renamed from: d */
        public int f23188d;

        @Override // n30.InterfaceC37867d
        /* renamed from: a */
        public void mo27102a(RecyclerView.ViewHolder viewHolder, int actionState) {
            if (actionState == 2) {
                this.f23188d = viewHolder.getAdapterPosition();
                return;
            }
            if (actionState == 0) {
                int adapterPosition = viewHolder.getAdapterPosition();
                if ((adapterPosition == 0 && this.f23188d == 0) || adapterPosition == this.f23188d) {
                    return;
                }
                TeacherCourseKnowledgeEditorActivity.this.f23171i = true;
                TeacherCourseKnowledgeEditorActivity teacherCourseKnowledgeEditorActivity = TeacherCourseKnowledgeEditorActivity.this;
                teacherCourseKnowledgeEditorActivity.f23179q = true;
                if (adapterPosition >= 0 && adapterPosition <= teacherCourseKnowledgeEditorActivity.f23170h.size() - 1) {
                    TeacherCourseKnowledgeEditorActivity.this.f23170h.add(adapterPosition, (Knowledge) TeacherCourseKnowledgeEditorActivity.this.f23170h.remove(adapterPosition));
                }
                TeacherCourseKnowledgeEditorActivity.this.f23169g.notifyDataSetChanged();
                TeacherCourseKnowledgeEditorActivity.this.m27095y5();
                if (TeacherCourseKnowledgeEditorActivity.this.f23177o == -1 || TeacherCourseKnowledgeEditorActivity.this.f23178p == -1) {
                    TeacherCourseKnowledgeEditorActivity.this.f23177o = this.f23188d;
                    TeacherCourseKnowledgeEditorActivity.this.f23178p = adapterPosition;
                }
                TeacherCourseKnowledgeEditorActivity teacherCourseKnowledgeEditorActivity2 = TeacherCourseKnowledgeEditorActivity.this;
                teacherCourseKnowledgeEditorActivity2.f23177o = Math.min(teacherCourseKnowledgeEditorActivity2.f23177o, this.f23188d);
                TeacherCourseKnowledgeEditorActivity teacherCourseKnowledgeEditorActivity3 = TeacherCourseKnowledgeEditorActivity.this;
                teacherCourseKnowledgeEditorActivity3.f23177o = Math.min(teacherCourseKnowledgeEditorActivity3.f23177o, adapterPosition);
                TeacherCourseKnowledgeEditorActivity teacherCourseKnowledgeEditorActivity4 = TeacherCourseKnowledgeEditorActivity.this;
                teacherCourseKnowledgeEditorActivity4.f23178p = Math.max(teacherCourseKnowledgeEditorActivity4.f23178p, this.f23188d);
                TeacherCourseKnowledgeEditorActivity teacherCourseKnowledgeEditorActivity5 = TeacherCourseKnowledgeEditorActivity.this;
                teacherCourseKnowledgeEditorActivity5.f23178p = Math.max(teacherCourseKnowledgeEditorActivity5.f23178p, adapterPosition);
            }
        }

        public C7302d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseKnowledgeEditorActivity$e */
    public class C7303e implements CToolbar.InterfaceC8173c {
        public C7303e() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == TeacherCourseKnowledgeEditorActivity.this.f23164b.getRightAction()) {
                TeacherCourseKnowledgeEditorActivity.this.m27092F5();
            } else if (view == TeacherCourseKnowledgeEditorActivity.this.f23164b.getLeftAction()) {
                TeacherCourseKnowledgeEditorActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseKnowledgeEditorActivity$f */
    public class ViewOnClickListenerC7304f implements View.OnClickListener {
        public ViewOnClickListenerC7304f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == TeacherCourseKnowledgeEditorActivity.this.f23174l) {
                TeacherCourseKnowledgeEditorActivity.this.m27096z5(true);
                TeacherCourseKnowledgeEditorActivity.this.m27091E5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseKnowledgeEditorActivity$g */
    public class C7305g implements C40279a.h {
        public C7305g() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(TeacherCourseKnowledgeEditorActivity.this.getResources().getString(C8207R.string.common_abadon), item)) {
                TeacherCourseKnowledgeEditorActivity.this.f23171i = false;
                TeacherCourseKnowledgeEditorActivity.this.onBackPressed();
            } else if (C26117w.m106852d(TeacherCourseKnowledgeEditorActivity.this.getResources().getString(C8207R.string.commen_Save), item)) {
                TeacherCourseKnowledgeEditorActivity.this.m27092F5();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseKnowledgeEditorActivity$h */
    public class C7306h implements C7376o.e {

        /* renamed from: a */
        public final /* synthetic */ C7376o f23193a;

        public C7306h(final C7376o val$pwMenu) {
            this.f23193a = val$pwMenu;
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.C7376o.e
        /* renamed from: a */
        public void mo27103a(int position, String item) {
            this.f23193a.m27419g();
            if (C26117w.m106852d(TeacherCourseKnowledgeEditorActivity.this.getString(C8207R.string.sort_chapter), item)) {
                TeacherCourseKnowledgeEditorActivity.this.f23173k = 0;
                TeacherCourseKnowledgeEditorActivity.this.m27094x5();
            } else {
                TeacherCourseKnowledgeEditorActivity.this.f23173k = 1;
                TeacherCourseKnowledgeEditorActivity.this.m27094x5();
            }
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.C7376o.e
        public void onDismiss() {
            TeacherCourseKnowledgeEditorActivity.this.m27096z5(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseKnowledgeEditorActivity$i */
    public class C7307i implements DragSortListView.InterfaceC29071j {
        public C7307i() {
        }

        @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
        /* renamed from: U */
        public void mo27104U(int from, int to2) {
            if (from == to2) {
                return;
            }
            if (TeacherCourseKnowledgeEditorActivity.this.f23172j == 0 && to2 == 0) {
                return;
            }
            TeacherCourseKnowledgeEditorActivity.this.f23171i = true;
            if (from >= 0 && from <= TeacherCourseKnowledgeEditorActivity.this.f23170h.size() - 1) {
                TeacherCourseKnowledgeEditorActivity.this.f23170h.add(to2, (Knowledge) TeacherCourseKnowledgeEditorActivity.this.f23170h.remove(from));
            }
            TeacherCourseKnowledgeEditorActivity.this.f23169g.notifyDataSetChanged();
            TeacherCourseKnowledgeEditorActivity.this.m27095y5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherCourseKnowledgeEditorActivity$j */
    public class C7308j implements Observer<C32518b<Result>> {
        public C7308j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                TeacherCourseKnowledgeEditorActivity.this.f23168f.setVisibility(0);
                TeacherCourseKnowledgeEditorActivity.this.f23164b.getRightAction().setEnabled(false);
            } else if (apiResponse.m132376g()) {
                TeacherCourseKnowledgeEditorActivity.this.f23168f.setVisibility(8);
                TeacherCourseKnowledgeEditorActivity.this.m27093w5(apiResponse.f125855c);
                TeacherCourseKnowledgeEditorActivity.this.f23164b.getRightAction().setEnabled(true);
            } else if (apiResponse.m132373d()) {
                TeacherCourseKnowledgeEditorActivity.this.f23168f.setVisibility(8);
                TeacherCourseKnowledgeEditorActivity.this.f23164b.getRightAction().setEnabled(true);
            }
        }
    }

    /* renamed from: A5 */
    private void m27069A5() {
        if (this.f23172j == 0) {
            this.f23165c.setText(C8207R.string.sort_chapter);
        } else {
            this.f23165c.setText(C8207R.string.sort_unit);
        }
    }

    private void initData() {
        ArrayList<Knowledge> arrayList = this.f23163a.chapterList;
        if (arrayList != null) {
            Iterator<Knowledge> it = arrayList.iterator();
            while (it.hasNext()) {
                Knowledge next = it.next();
                if (this.f23172j == 0) {
                    int i11 = next.layer;
                    if (i11 == 1 || i11 == 2) {
                        this.f23170h.add(next);
                    }
                } else if (next.layer == 1) {
                    this.f23170h.add(next);
                }
            }
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f23164b = cToolbar;
        cToolbar.setOnActionClickListener(this.f23181s);
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.toolbar_title_right_icon_item, (ViewGroup) null, false);
        this.f23174l = viewInflate;
        this.f23165c = (AppCompatTextView) viewInflate.findViewById(C8207R.id.tv_title);
        this.f23174l.setOnClickListener(this.f23182t);
        this.f23166d = (ImageView) this.f23174l.findViewById(C8207R.id.iv_icon);
        this.f23164b.getTitleLayoutParent().addView(this.f23174l);
        this.f23164b.getTitleLayoutParent().setDisplayedChild(1);
        m27096z5(false);
        m27069A5();
        this.f23164b.getRightAction().setText(C8207R.string.commen_done);
        this.f23164b.getRightAction().setTextColor(-16737793);
        m27095y5();
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.lv_chapter);
        this.f23167e = swipeRecyclerView;
        swipeRecyclerView.setOnItemMoveListener(this.f23176n);
        this.f23167e.setOnItemStateChangedListener(this.f23180r);
        this.f23167e.setLayoutManager(new LinearLayoutManager(this));
        CourseChapterListAdapter courseChapterListAdapter = new CourseChapterListAdapter(this, this.f23170h);
        this.f23169g = courseChapterListAdapter;
        courseChapterListAdapter.m45742t(false);
        this.f23169g.m45746x(this.f23175m);
        this.f23169g.m45741s(this.f23163a.bulletformat);
        this.f23169g.m45748z(true);
        this.f23169g.m45747y(this.f23172j);
        this.f23167e.setAdapter(this.f23169g);
        this.f23168f = findViewById(C8207R.id.loading_transparent);
    }

    /* renamed from: v5 */
    private List<String> m27089v5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.common_abadon));
        arrayList.add(getResources().getString(C8207R.string.commen_Save));
        return arrayList;
    }

    /* renamed from: C5 */
    public final void m27090C5() {
        C40279a c40279a = new C40279a();
        c40279a.m163562l(this, m27089v5(), true);
        c40279a.m163574x(new C7305g());
        c40279a.m163576z(this.f23165c);
    }

    /* renamed from: E5 */
    public final void m27091E5() {
        this.f23183u.clear();
        this.f23183u.add(getString(C8207R.string.sort_chapter));
        this.f23183u.add(getString(C8207R.string.sort_unit));
        C7376o c7376o = new C7376o(this);
        c7376o.m27417e(this, this.f23183u);
        if (this.f23172j == 0) {
            c7376o.m27420h(getString(C8207R.string.sort_chapter));
        } else {
            c7376o.m27420h(getString(C8207R.string.sort_unit));
        }
        c7376o.m27422j(this.f23165c, 49);
        c7376o.m27421i(new C7306h(c7376o));
    }

    /* renamed from: F5 */
    public final void m27092F5() {
        HashMap<String, Object> map = new HashMap<>();
        String strM164848v3 = C40492a.m164848v3();
        try {
            map.put("courseid", this.f23163a.f23564id);
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator<Knowledge> it = this.f23170h.iterator();
            while (it.hasNext()) {
                Knowledge next = it.next();
                int i11 = next.layer;
                if (i11 == 1 || i11 == 2) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("indexorder", next.indexorder);
                    jSONObject2.put("id", next.f23564id);
                    jSONObject2.put("layer", next.layer);
                    jSONObject2.put("parentnodeid", next.parentnodeid);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("data", jSONArray);
            map.put("data", jSONObject.toString());
            C11590m0.m44589i().m44600m(strM164848v3, map, this, new C7299a()).observe(this, new C7308j());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f23171i) {
            m27090C5();
        } else {
            super.onBackPressed();
        }
    }

    /* renamed from: x5 */
    public final void m27094x5() {
        int i11 = this.f23173k;
        if (i11 != this.f23172j) {
            if (i11 == 0) {
                this.f23172j = 0;
            } else {
                this.f23172j = 1;
            }
            this.f23170h.clear();
            initData();
            this.f23169g.m45741s(this.f23163a.bulletformat);
            this.f23169g.m45748z(true);
            this.f23169g.m45747y(this.f23172j);
            this.f23169g.notifyDataSetChanged();
            m27069A5();
            m27096z5(false);
        }
    }

    /* renamed from: y5 */
    public final void m27095y5() {
        if (this.f23171i) {
            this.f23164b.getRightAction().setVisibility(0);
        } else {
            this.f23164b.getRightAction().setVisibility(8);
        }
    }

    /* renamed from: z5 */
    public final void m27096z5(boolean click) {
        if (click) {
            this.f23166d.setImageResource(C8207R.drawable.blue_ic_up);
        } else {
            this.f23166d.setImageResource(C8207R.drawable.blue_ic_down);
        }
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
        setContentView(C8207R.layout.activity_teacher_course_knowledge_editor);
        this.f23172j = getIntent().getIntExtra("sortMode", 0);
        Course course = (Course) C12265d.m47318b().m47320c("course");
        this.f23163a = course;
        if (course == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            initData();
            initView();
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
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

    /* renamed from: w5 */
    public final void m27093w5(Result result) {
        DataParser.parseResultStatus(this, result);
        if (result.getStatus() == 1) {
            setResult(-1);
            finish();
        } else {
            C6518a.m23606k(this, result.getMessage()).m23623s();
        }
    }
}
