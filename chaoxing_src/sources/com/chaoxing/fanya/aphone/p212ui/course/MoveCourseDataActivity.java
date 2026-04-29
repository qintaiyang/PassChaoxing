package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.p212ui.course.C7325i;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.p225ui.TeacherDataFolderActivity2;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.util.C22766f;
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
import java.util.List;
import org.json.JSONObject;
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MoveCourseDataActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: A */
    public static final int f22528A = 3;

    /* renamed from: B */
    public static String f22529B = null;

    /* renamed from: w */
    public static final String f22530w = "MoveCourseDataActivity";

    /* renamed from: x */
    public static final int f22531x = 8738;

    /* renamed from: y */
    public static final int f22532y = 8744;

    /* renamed from: z */
    public static final int f22533z = 1;

    /* renamed from: a */
    public Button f22534a;

    /* renamed from: b */
    public TextView f22535b;

    /* renamed from: c */
    public ImageView f22536c;

    /* renamed from: d */
    public C7325i f22537d;

    /* renamed from: e */
    public View f22538e;

    /* renamed from: f */
    public ListView f22539f;

    /* renamed from: g */
    public String f22540g;

    /* renamed from: h */
    public long f22541h;

    /* renamed from: i */
    public long f22542i;

    /* renamed from: j */
    public String f22543j;

    /* renamed from: k */
    public String f22544k;

    /* renamed from: l */
    public String f22545l;

    /* renamed from: m */
    public String f22546m;

    /* renamed from: n */
    public String f22547n;

    /* renamed from: o */
    public Resource f22548o;

    /* renamed from: p */
    public List<Resource> f22549p = new ArrayList();

    /* renamed from: q */
    public List<Resource> f22550q = new ArrayList();

    /* renamed from: r */
    public List<Resource> f22551r = new ArrayList();

    /* renamed from: s */
    public boolean f22552s;

    /* renamed from: t */
    public Resource f22553t;

    /* renamed from: u */
    public int f22554u;

    /* renamed from: v */
    public String f22555v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.MoveCourseDataActivity$a */
    public class C7110a implements AdapterView.OnItemClickListener {
        public C7110a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            Resource resource = (Resource) MoveCourseDataActivity.this.f22537d.getItem(position);
            FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(resource);
            if (MoveCourseDataActivity.this.f22554u == 8744) {
                C7321e.m27216c(resource);
                MoveCourseDataActivity.this.finish();
            } else {
                if (MoveCourseDataActivity.this.f22552s) {
                    if (MoveCourseDataActivity.this.m26306J5(folderInfoM82692k.getCfid()) || MoveCourseDataActivity.this.f22542i == folderInfoM82692k.getCfid()) {
                        C6518a.m23606k(MoveCourseDataActivity.this.m26299u5(), MoveCourseDataActivity.this.getResources().getString(C8207R.string.teacher_course_data_already_in)).m23623s();
                        NBSActionInstrumentation.onItemClickExit();
                        return;
                    }
                } else if (MoveCourseDataActivity.this.f22541h == folderInfoM82692k.getCfid() || MoveCourseDataActivity.this.f22542i == folderInfoM82692k.getCfid()) {
                    C6518a.m23606k(MoveCourseDataActivity.this.m26299u5(), MoveCourseDataActivity.this.getResources().getString(C8207R.string.teacher_course_data_already_in)).m23623s();
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                MoveCourseDataActivity.this.m26302F5(folderInfoM82692k.getCfid());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.MoveCourseDataActivity$b */
    public class C7111b implements C7325i.b {
        @Override // com.chaoxing.fanya.aphone.p212ui.course.C7325i.b
        /* renamed from: a */
        public boolean mo26316a(FolderInfo folder) {
            return false;
        }

        public C7111b() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.C7325i.b
        /* renamed from: b */
        public boolean mo26317b(FolderInfo folder) {
            MoveCourseDataActivity.this.m26314y5(folder);
            return true;
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.C7325i.b
        /* renamed from: c */
        public void mo26318c(FolderInfo folder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.MoveCourseDataActivity$c */
    public class C7112c implements Observer<C32518b<Result>> {
        public C7112c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                MoveCourseDataActivity.this.f22538e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                MoveCourseDataActivity.this.f22538e.setVisibility(8);
                MoveCourseDataActivity.this.m26300A5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                MoveCourseDataActivity.this.f22538e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.MoveCourseDataActivity$d */
    public class C7113d extends AbstractC22114a<Result> {
        public C7113d(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            MoveCourseDataActivity.this.m26304H5(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.MoveCourseDataActivity$e */
    public class C7114e implements Observer<C32518b<CourseBaseResponse>> {
        public C7114e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                MoveCourseDataActivity.this.f22538e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                MoveCourseDataActivity.this.f22538e.setVisibility(8);
                MoveCourseDataActivity.this.m26301C5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                MoveCourseDataActivity.this.f22538e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.MoveCourseDataActivity$f */
    public class C7115f extends AbstractC22114a<CourseBaseResponse> {
        public C7115f(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.MoveCourseDataActivity$g */
    public class C7116g extends C2815a<List<Resource>> {
        public C7116g() {
        }
    }

    /* renamed from: E5 */
    private void m26283E5() {
        TextView textView = (TextView) findViewById(C8207R.id.tvMoveTitle);
        this.f22535b = textView;
        if (this.f22554u != 8744) {
            textView.setText(getResources().getString(C8207R.string.sub_moveToFolder));
        } else {
            textView.setText(getResources().getString(C8207R.string.forward_to));
        }
        this.f22534a = (Button) findViewById(C8207R.id.btnLeft);
        this.f22536c = (ImageView) findViewById(C8207R.id.ivCreateFolder);
        this.f22538e = findViewById(C8207R.id.vLoading);
        this.f22539f = (ListView) findViewById(C8207R.id.listView);
        C7325i c7325i = new C7325i(m26299u5(), this.f22550q, this.f22542i, this.f22541h, this.f22554u);
        this.f22537d = c7325i;
        c7325i.m27222c(this.f22551r);
        this.f22539f.setOnItemClickListener(new C7110a());
        this.f22537d.m27223d(new C7111b());
        this.f22539f.setAdapter((ListAdapter) this.f22537d);
        this.f22534a.setOnClickListener(this);
        this.f22536c.setOnClickListener(this);
    }

    /* renamed from: A5 */
    public final void m26300A5(Result result) {
        try {
            if (this.f22549p == null) {
                this.f22549p = new ArrayList();
            }
            this.f22549p.clear();
            if (result.getStatus() == 1) {
                if (((List) result.getData()) != null) {
                    this.f22549p.addAll((List) result.getData());
                }
                Resource resource = this.f22548o;
                if (resource != null) {
                    m26303G5(resource);
                } else {
                    m26303G5(this.f22553t);
                }
            }
            C7328l.m27243a().m27245c(this.f22549p);
            this.f22537d.notifyDataSetChanged();
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f22530w, (String) null, e11);
        }
    }

    /* renamed from: F5 */
    public final void m26302F5(final long folderId) {
        ((InterfaceC37478d) new C33346i().m135176k(new C7115f(this, new InterfaceC22118e() { // from class: com.chaoxing.fanya.aphone.ui.course.h
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f23308a.m26302F5(folderId);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146629s).m160426g(InterfaceC37478d.class)).m154141f0(this.f22552s ? C40492a.m164690N2(this.f22546m, m26309s5(), folderId, this.f22555v) : C40492a.m164690N2(this.f22546m, this.f22540g, folderId, this.f22555v)).observe(this, new C7114e());
    }

    /* renamed from: G5 */
    public final void m26303G5(Resource rootResource) {
        this.f22550q.clear();
        this.f22550q.addAll(m26312w5(rootResource));
        this.f22550q.add(0, this.f22553t);
    }

    /* renamed from: H5 */
    public void m26304H5(Result result) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            if (jSONObject.optInt("result") != 1) {
                result.setStatus(0);
                return;
            }
            result.setStatus(1);
            if (C26117w.m106867s(result.getRawData())) {
                return;
            }
            String strOptString = jSONObject.optString("data");
            if (C26117w.m106867s(strOptString)) {
                return;
            }
            result.setData((List) C41243d.m166798a().m107936s(strOptString, new C7116g().m2969g()));
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f22530w, (String) null, e11);
        }
    }

    /* renamed from: J5 */
    public final boolean m26306J5(long cfid) {
        if (!C22766f.m91330a(this.f22551r)) {
            for (int i11 = 0; i11 < this.f22551r.size(); i11++) {
                Resource resource = this.f22551r.get(i11);
                if (resource.getCataid().equalsIgnoreCase("100000017") && ResourceClassBridge.m82692k(resource).getCfid() == cfid) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: K5 */
    public final void m26307K5() {
        LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent("com.chaoxing.teachercourse.resource.change"));
    }

    /* renamed from: q5 */
    public final Resource m26308q5() {
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setCfid(-1L);
        folderInfo.setFolderName(getResources().getString(C8207R.string.comment_root_folder));
        Resource resource = new Resource();
        resource.setCataid("100000017");
        resource.setCataName("文件夹");
        resource.setCfid(-1L);
        resource.setKey("");
        resource.setContent(C41243d.m166798a().m107913D(folderInfo));
        resource.setSubResource(new ArrayList());
        return resource;
    }

    /* renamed from: s5 */
    public final String m26309s5() {
        StringBuilder sb2 = new StringBuilder();
        if (!C22766f.m91330a(this.f22551r)) {
            for (int i11 = 0; i11 < this.f22551r.size(); i11++) {
                if (i11 == this.f22551r.size() - 1) {
                    sb2.append(this.f22551r.get(i11).getDataId());
                } else {
                    sb2.append(this.f22551r.get(i11).getDataId());
                    sb2.append(",");
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: v5 */
    public final void m26311v5() {
        ((InterfaceC37478d) new C33346i().m135176k(new C7113d(this, new InterfaceC22118e() { // from class: com.chaoxing.fanya.aphone.ui.course.g
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f23307a.m26311v5();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164647D2(this.f22546m)).observe(this, new C7112c());
    }

    /* renamed from: y5 */
    public final void m26314y5(FolderInfo folderInfo) {
        Intent intent = new Intent(m26299u5(), (Class<?>) MoveCourseDataActivity.class);
        intent.putExtra("courseId", this.f22546m);
        intent.putExtra("dataId", this.f22540g);
        if (this.f22552s) {
            intent.putExtra("folderId", folderInfo.getCfid());
            intent.putExtra("parentFolderId", folderInfo.getCfid());
        } else {
            intent.putExtra("folderId", this.f22541h);
            intent.putExtra("parentFolderId", this.f22542i);
        }
        intent.putExtra("parentFolderName", this.f22543j);
        intent.putExtra("currentFolderName", this.f22545l);
        intent.putExtra("courseName", this.f22547n);
        intent.putExtra("mode", this.f22554u);
        intent.putExtra("rootId", String.valueOf(folderInfo.getCfid()));
        intent.putExtra("currentResource", ResourceClassBridge.m82684c(folderInfo));
        intent.putParcelableArrayListExtra("allFolder", (ArrayList) this.f22549p);
        intent.putParcelableArrayListExtra("selectResourceList", (ArrayList) this.f22551r);
        startActivityForResult(intent, 3);
    }

    /* renamed from: z5 */
    public final void m26315z5() {
        Intent intent = new Intent(m26299u5(), (Class<?>) TeacherDataFolderActivity2.class);
        intent.putExtra("courseId", this.f22546m);
        if (C26117w.m106867s(this.f22544k)) {
            this.f22544k = "0";
        }
        intent.putExtra("rootId", this.f22544k);
        intent.putExtra("currentResource", this.f22548o);
        intent.putExtra("dataId", this.f22540g);
        intent.putExtra("isFolder", true);
        intent.putExtra("courseName", this.f22547n);
        startActivityForResult(intent, f22531x);
    }

    /* renamed from: n5 */
    public static void m26298n5(Resource rootFolder, List<Resource> resourceList) {
        FolderInfo folderInfo = (FolderInfo) rootFolder.getContents();
        ArrayList arrayList = new ArrayList();
        for (Resource resource : resourceList) {
            if (resource.getCfid() == folderInfo.getCfid()) {
                resource.setParent(rootFolder);
                C6335d.m22919d().mo22907e(f22530w, resource.getKey());
                arrayList.add(resource);
            }
        }
        resourceList.removeAll(arrayList);
        rootFolder.setSubResource(arrayList);
        for (Resource resource2 : arrayList) {
            if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                C6335d.m22919d().mo22907e(f22530w, resource2.getKey());
                m26298n5(resource2, resourceList);
            }
        }
    }

    /* renamed from: C5 */
    public final void m26301C5(CourseBaseResponse response) {
        if (response.getResult() == 1) {
            m26305I5();
        } else {
            C6518a.m23606k(this, response.getMsg()).m23623s();
        }
    }

    /* renamed from: I5 */
    public final void m26305I5() {
        m26307K5();
        setResult(-1, new Intent());
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            if (requestCode == 3) {
                setResult(-1, data);
                finish();
                overridePendingTransition(0, 0);
            } else {
                this.f22548o = (Resource) getIntent().getParcelableExtra("currentResource");
                m26311v5();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f22534a) {
            onBackPressed();
        } else if (v11 == this.f22536c) {
            m26315z5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.move_teacher_course_folder_layout);
        m26313x5();
        f22529B = getResources().getString(C8207R.string.comment_root_folder);
        this.f22553t = m26308q5();
        m26283E5();
        m26311v5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C7321e.m27215b();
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
    public final List<Resource> m26310t5(Resource resource) {
        FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(resource);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f22549p.size(); i11++) {
            if (folderInfoM82692k.getCfid() == ResourceClassBridge.m82692k(this.f22549p.get(i11)).getPid()) {
                arrayList.add(this.f22549p.get(i11));
            }
        }
        return arrayList;
    }

    /* renamed from: w5 */
    public final List<Resource> m26312w5(Resource rootResource) {
        FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(rootResource);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (folderInfoM82692k.getCfid() == -1) {
            for (int i12 = 0; i12 < this.f22549p.size(); i12++) {
                if (ResourceClassBridge.m82692k(this.f22549p.get(i12)).getPid() == -1) {
                    arrayList.add(this.f22549p.get(i12));
                }
            }
            while (i11 < arrayList.size()) {
                Resource resource = (Resource) arrayList.get(i11);
                resource.setSubResource(m26310t5(resource));
                i11++;
            }
        } else {
            for (int i13 = 0; i13 < this.f22549p.size(); i13++) {
                if (folderInfoM82692k.getCfid() == ResourceClassBridge.m82692k(this.f22549p.get(i13)).getPid()) {
                    arrayList.add(this.f22549p.get(i13));
                }
            }
            if (!C22766f.m91330a(arrayList)) {
                while (i11 < arrayList.size()) {
                    Resource resource2 = (Resource) arrayList.get(i11);
                    resource2.setSubResource(m26310t5(resource2));
                    i11++;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: x5 */
    public final void m26313x5() {
        Intent intent = getIntent();
        this.f22546m = intent.getStringExtra("courseId");
        this.f22547n = intent.getStringExtra("courseName");
        this.f22548o = (Resource) intent.getParcelableExtra("currentResource");
        this.f22554u = intent.getIntExtra("mode", 0);
        this.f22540g = intent.getStringExtra("dataId");
        this.f22541h = intent.getLongExtra("folderId", this.f22541h);
        this.f22544k = intent.getStringExtra("rootId");
        this.f22542i = intent.getLongExtra("parentFolderId", -1L);
        this.f22551r = intent.getParcelableArrayListExtra("selectResourceList");
        this.f22552s = !C22766f.m91330a(r1);
        this.f22549p = intent.getParcelableArrayListExtra("allFolder");
        this.f22555v = intent.getStringExtra("unitId");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public Context m26299u5() {
        return this;
    }
}
