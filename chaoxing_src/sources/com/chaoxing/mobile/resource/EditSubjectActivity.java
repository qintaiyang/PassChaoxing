package com.chaoxing.mobile.resource;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.bean.SubjectList;
import com.chaoxing.mobile.resource.bean.SubjectResponse;
import com.chaoxing.mobile.resource.viewmodel.EditSubjectViewModel;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.MultipartBody;
import org.json.JSONArray;
import org.json.JSONObject;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class EditSubjectActivity extends BaseActivity {

    /* renamed from: a */
    public String f76420a;

    /* renamed from: b */
    public String f76421b;

    /* renamed from: c */
    public int f76422c;

    /* renamed from: d */
    public CToolbar f76423d;

    /* renamed from: e */
    public DragSortListView f76424e;

    /* renamed from: f */
    public TextView f76425f;

    /* renamed from: g */
    public View f76426g;

    /* renamed from: h */
    public View f76427h;

    /* renamed from: i */
    public Subject f76428i;

    /* renamed from: k */
    public ChapterAdapter f76430k;

    /* renamed from: l */
    public EditSubjectViewModel f76431l;

    /* renamed from: m */
    public int f76432m;

    /* renamed from: j */
    public List<Chapter> f76429j = new ArrayList();

    /* renamed from: n */
    public CToolbar.InterfaceC8173c f76433n = new C20811a();

    /* renamed from: o */
    public View.OnClickListener f76434o = new ViewOnClickListenerC20812b();

    /* renamed from: p */
    public DragSortListView.InterfaceC29071j f76435p = new C20813c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.EditSubjectActivity$a */
    public class C20811a implements CToolbar.InterfaceC8173c {
        public C20811a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                EditSubjectActivity.this.onBackPressed();
            } else if (view == cToolbar.getRightAction()) {
                EditSubjectActivity.this.m82285s5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.EditSubjectActivity$b */
    public class ViewOnClickListenerC20812b implements View.OnClickListener {
        public ViewOnClickListenerC20812b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.reload) {
                EditSubjectActivity.this.m82289j5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.EditSubjectActivity$c */
    public class C20813c implements DragSortListView.InterfaceC29071j {
        public C20813c() {
        }

        @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
        /* renamed from: U */
        public void mo27104U(int from, int to2) {
            if (from == to2) {
                return;
            }
            if (EditSubjectActivity.this.f76432m == 0 && to2 == 0) {
                return;
            }
            EditSubjectActivity.this.f76429j.add(to2, (Chapter) EditSubjectActivity.this.f76429j.remove(from));
            EditSubjectActivity.this.f76430k.notifyDataSetChanged();
            EditSubjectActivity.this.f76423d.getRightAction().setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.EditSubjectActivity$d */
    public class C20814d implements Observer<C32518b<SubjectList>> {
        public C20814d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SubjectList> response) {
            if (response.m132376g()) {
                SubjectList subjectList = response.f125855c;
                SubjectResponse subjectResponse = new SubjectResponse();
                if (subjectList != null) {
                    subjectResponse.setData(subjectList);
                    subjectResponse.setResult(1);
                }
                EditSubjectActivity.this.m82287h5(subjectResponse, false);
                return;
            }
            if (response.m132373d()) {
                SubjectResponse subjectResponse2 = new SubjectResponse();
                subjectResponse2.setResult(0);
                subjectResponse2.setErrorMsg(C41628a.m168537a(response.f125856d));
                EditSubjectActivity.this.m82287h5(subjectResponse2, false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.EditSubjectActivity$e */
    public class C20815e implements Observer<C32518b<SubjectResponse>> {
        public C20815e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SubjectResponse> response) {
            if (response.m132375f()) {
                EditSubjectActivity.this.f76426g.setVisibility(0);
                EditSubjectActivity.this.f76423d.getRightAction().setEnabled(false);
                return;
            }
            if (response.m132376g()) {
                SubjectResponse subjectResponse = response.f125855c;
                if (subjectResponse == null) {
                    subjectResponse = new SubjectResponse();
                }
                EditSubjectActivity.this.m82288i5(subjectResponse);
                return;
            }
            if (response.m132373d()) {
                SubjectResponse subjectResponse2 = response.f125855c;
                if (subjectResponse2 == null) {
                    subjectResponse2 = new SubjectResponse();
                }
                subjectResponse2.setErrorMsg(C41628a.m168537a(response.f125856d));
                EditSubjectActivity.this.m82288i5(subjectResponse2);
            }
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f76423d = cToolbar;
        cToolbar.setOnActionClickListener(this.f76433n);
        this.f76423d.setTitle(this.f76420a);
        this.f76423d.getRightAction().setActionText("完成");
        this.f76423d.getRightAction().setTextColor(-16737793);
        DragSortListView dragSortListView = (DragSortListView) findViewById(C8207R.id.lv_chapter);
        this.f76424e = dragSortListView;
        dragSortListView.setDragEnabled(true);
        this.f76424e.setDropListener(this.f76435p);
        ChapterAdapter chapterAdapter = new ChapterAdapter(this, this.f76429j);
        this.f76430k = chapterAdapter;
        chapterAdapter.m82197f(true);
        this.f76430k.m82203l(this.f76432m);
        this.f76424e.setAdapter((ListAdapter) this.f76430k);
        TextView textView = (TextView) findViewById(C8207R.id.tv_prompt_message);
        this.f76425f = textView;
        textView.setVisibility(8);
        this.f76426g = findViewById(C8207R.id.loading_transparent);
        View viewFindViewById = findViewById(C8207R.id.reload);
        this.f76427h = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f76434o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m82285s5() {
        try {
            MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            type.addFormDataPart("courseid", this.f76421b);
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (Chapter chapter : this.f76429j) {
                if (chapter.getLayer() == 1 || chapter.getLayer() == 2) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("indexorder", chapter.getIndexorder());
                    jSONObject2.put("id", chapter.getId());
                    jSONObject2.put("layer", chapter.getLayer());
                    jSONObject2.put("parentnodeid", chapter.getParentnodeid());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("data", jSONArray);
            type.addFormDataPart("data", jSONObject.toString());
            this.f76431l.m85317b(type.build()).observe(this, new C20815e());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: g5 */
    public final List<Chapter> m82286g5(List<Chapter> chapterList) {
        ArrayList arrayList = new ArrayList();
        Iterator<Chapter> it = chapterList.iterator();
        while (it.hasNext()) {
            Chapter next = it.next();
            if (next.getLayer() == 1) {
                arrayList.add(next);
                it.remove();
            }
        }
        m82292q5(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Chapter chapter : arrayList) {
            arrayList2.add(chapter);
            m82291n5(chapter, chapterList, arrayList2);
        }
        return arrayList2;
    }

    /* renamed from: h5 */
    public final void m82287h5(SubjectResponse<SubjectList> result, boolean sync) {
        List<Subject> data;
        this.f76426g.setVisibility(8);
        if (result.getResult() != 1) {
            if (sync) {
                return;
            }
            C6518a.m23606k(this, result.getErrorMsg()).m23623s();
            this.f76427h.setVisibility(0);
            return;
        }
        if (result.getData() == null || (data = result.getData().getData()) == null || data.isEmpty()) {
            return;
        }
        ArrayList<Chapter> arrayList = new ArrayList();
        Subject subject = data.get(0);
        this.f76428i = subject;
        if (subject.getKnowledge() != null && this.f76428i.getKnowledge().getData() != null) {
            arrayList.addAll(this.f76428i.getKnowledge().getData());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Chapter chapter : arrayList) {
            if (chapter.getLayer() < 3) {
                arrayList2.add(chapter);
            }
        }
        m82290l5(arrayList2);
    }

    /* renamed from: i5 */
    public final void m82288i5(SubjectResponse result) {
        this.f76426g.setVisibility(8);
        this.f76423d.getRightAction().setEnabled(true);
        if (result.getResult() != 1) {
            C6518a.m23606k(this, result.getErrorMsg()).m23623s();
        } else {
            setResult(-1);
            finish();
        }
    }

    /* renamed from: j5 */
    public final void m82289j5() {
        this.f76426g.setVisibility(0);
        this.f76427h.setVisibility(8);
        this.f76431l.m85316a(this.f76421b).observe(this, new C20814d());
    }

    /* renamed from: l5 */
    public final void m82290l5(List<Chapter> chapterList) {
        if (this.f76432m == 1) {
            Iterator<Chapter> it = chapterList.iterator();
            while (it.hasNext()) {
                if (it.next().getLayer() != 1) {
                    it.remove();
                }
            }
        }
        List<Chapter> listM82286g5 = m82286g5(chapterList);
        this.f76429j.clear();
        this.f76429j.addAll(listM82286g5);
        this.f76430k.notifyDataSetChanged();
        if (this.f76422c >= this.f76430k.getCount()) {
            int count = this.f76430k.getCount() - 1;
            this.f76422c = count;
            if (count < 0) {
                this.f76422c = 0;
            }
        }
        if (this.f76432m == 1) {
            this.f76422c = 0;
        }
        int i11 = this.f76422c;
        if (i11 > 0) {
            this.f76424e.setSelection(i11);
            this.f76422c = 0;
        }
        listM82286g5.clear();
        if (this.f76429j.isEmpty()) {
            this.f76425f.setVisibility(0);
        } else {
            this.f76425f.setVisibility(8);
        }
    }

    /* renamed from: n5 */
    public final void m82291n5(Chapter parent, List<Chapter> chapterList, List<Chapter> sortedList) {
        ArrayList arrayList = new ArrayList();
        Iterator<Chapter> it = chapterList.iterator();
        while (it.hasNext()) {
            Chapter next = it.next();
            if (next.getLayer() == parent.getLayer() + 1 && next.getParentnodeid() == parent.getId()) {
                arrayList.add(next);
                it.remove();
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m82292q5(arrayList);
        for (Chapter chapter : arrayList) {
            sortedList.add(chapter);
            m82291n5(chapter, chapterList, sortedList);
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
        setContentView(C8207R.layout.activity_edit_subject);
        this.f76431l = (EditSubjectViewModel) new ViewModelProvider(this).get(EditSubjectViewModel.class);
        this.f76420a = getIntent().getStringExtra("title");
        this.f76421b = getIntent().getStringExtra("id");
        this.f76422c = getIntent().getIntExtra("position", 0);
        this.f76432m = getIntent().getIntExtra("sortMode", 0);
        initView();
        m82289j5();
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

    /* renamed from: q5 */
    public final void m82292q5(List<Chapter> chapterList) {
        for (int size = chapterList.size() - 1; size > 0; size--) {
            int i11 = 0;
            while (i11 < size) {
                int i12 = i11 + 1;
                if (chapterList.get(i12).getIndexorder() < chapterList.get(i11).getIndexorder()) {
                    chapterList.add(i11, chapterList.remove(i12));
                }
                i11 = i12;
            }
        }
    }
}
