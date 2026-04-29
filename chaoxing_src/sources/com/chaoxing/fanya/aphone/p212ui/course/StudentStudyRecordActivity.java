package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseDetailAdapter;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.StudyStatistics;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentStudyRecordActivity extends BaseActivity {

    /* renamed from: g */
    public static final String f23031g = "StudentStudyRecordActivity";

    /* renamed from: h */
    public static final int f23032h = 240;

    /* renamed from: a */
    public StudentCourseDetailAdapter f23033a;

    /* renamed from: c */
    public Clazz f23035c;

    /* renamed from: d */
    public C6934g f23036d;

    /* renamed from: e */
    public View f23037e;

    /* renamed from: b */
    public List<StudyStatistics> f23034b = new ArrayList();

    /* renamed from: f */
    public DataLoader.OnCompleteListener f23038f = new C7263c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentStudyRecordActivity$a */
    public class ViewOnClickListenerC7261a implements View.OnClickListener {
        public ViewOnClickListenerC7261a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            StudentStudyRecordActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentStudyRecordActivity$b */
    public class C7262b implements StudentCourseDetailAdapter.InterfaceC7190c {
        public C7262b() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentCourseDetailAdapter.InterfaceC7190c
        /* renamed from: a */
        public void mo26591a(int position) {
            StudyStatistics studyStatistics = (StudyStatistics) StudentStudyRecordActivity.this.f23034b.get(position);
            if (studyStatistics == null || C26117w.m106867s(studyStatistics.url)) {
                return;
            }
            StudentStudyRecordActivity.this.m26936e5(studyStatistics.url, studyStatistics.type);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentStudyRecordActivity$c */
    public class C7263c implements DataLoader.OnCompleteListener {
        public C7263c() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result data) {
            if (C26117w.m106867s(data.getRawData())) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            try {
                JSONObject jSONObject = new JSONObject(data.getRawData());
                if (jSONObject.getInt("result") != 1) {
                    String strOptString = jSONObject.optString("msg");
                    data.setStatus(0);
                    data.setMessage(strOptString);
                    return;
                }
                JSONArray jSONArray = new JSONArray(jSONObject.getString("data"));
                if (jSONArray.length() > 0) {
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                        StudyStatistics studyStatistics = new StudyStatistics();
                        if (jSONObject2.has("url")) {
                            studyStatistics.setUrl(jSONObject2.getString("url"));
                        }
                        if (jSONObject2.has(StudyStatistics.LEFT)) {
                            studyStatistics.setLeft(jSONObject2.getString(StudyStatistics.LEFT));
                        }
                        if (jSONObject2.has(StudyStatistics.RIGHT)) {
                            studyStatistics.setRight(jSONObject2.getString(StudyStatistics.RIGHT));
                        }
                        if (jSONObject2.has("image")) {
                            studyStatistics.setImage(jSONObject2.getString("image"));
                        }
                        if (jSONObject2.has("type")) {
                            studyStatistics.setType(jSONObject2.getString("type"));
                        }
                        arrayList.add(studyStatistics);
                    }
                }
                data.setData(arrayList);
                data.setStatus(1);
            } catch (JSONException e11) {
                C6335d.m22919d().mo22908e(StudentStudyRecordActivity.f23031g, (String) null, e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentStudyRecordActivity$d */
    public class C7264d implements LoaderManager.LoaderCallbacks<Result> {
        public C7264d() {
        }

        public /* synthetic */ C7264d(StudentStudyRecordActivity studentStudyRecordActivity, ViewOnClickListenerC7261a viewOnClickListenerC7261a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            StudentStudyRecordActivity.this.getSupportLoaderManager().destroyLoader(loader.getId());
            StudentStudyRecordActivity.this.f23037e.setVisibility(8);
            if (data.getStatus() != 1) {
                C6518a.m23606k(StudentStudyRecordActivity.this, data.getMessage()).m23623s();
                return;
            }
            StudentStudyRecordActivity.this.f23034b.clear();
            StudentStudyRecordActivity.this.f23034b.addAll((Collection) data.getData());
            StudentStudyRecordActivity.this.f23033a.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 240) {
                return null;
            }
            DataLoader dataLoader = new DataLoader(StudentStudyRecordActivity.this, args);
            dataLoader.setOnCompleteListener(StudentStudyRecordActivity.this.f23038f);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: c5 */
    private void m26935c5() {
        if (this.f23035c == null) {
            return;
        }
        getSupportLoaderManager().destroyLoader(240);
        Bundle bundle = new Bundle();
        Clazz clazz = this.f23035c;
        bundle.putString("apiUrl", C40492a.m164747b2(clazz.course.f23564id, clazz.f23564id));
        getSupportLoaderManager().initLoader(240, bundle, new C7264d(this, null));
        this.f23037e.setVisibility(0);
    }

    private void initView() {
        ((TextView) findViewById(C8207R.id.tvTitle)).setText(getResources().getString(C8207R.string.study_record));
        findViewById(C8207R.id.btnLeft).setOnClickListener(new ViewOnClickListenerC7261a());
        this.f23037e = findViewById(C8207R.id.pbWait);
        this.f23036d = C6934g.m25647g();
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.studyList);
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        StudentCourseDetailAdapter studentCourseDetailAdapter = new StudentCourseDetailAdapter(this, this.f23034b, this.f23035c);
        this.f23033a = studentCourseDetailAdapter;
        swipeRecyclerView.setAdapter(studentCourseDetailAdapter);
        this.f23033a.m26581o(new C7262b());
    }

    /* renamed from: e5 */
    public final void m26936e5(String url, String title) {
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(title);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setUrl(url);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_student_course_record);
        Clazz clazz = (Clazz) C12265d.m47318b().m47320c("clazz");
        this.f23035c = clazz;
        if (clazz == null) {
            finish();
        }
        initView();
        m26935c5();
        NBSAppInstrumentation.activityCreateEndIns();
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
}
