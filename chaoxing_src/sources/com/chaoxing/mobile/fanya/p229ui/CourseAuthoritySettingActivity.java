package com.chaoxing.mobile.fanya.p229ui;

import ae.C0133a;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.AuthoritySetting;
import com.chaoxing.mobile.fanya.CourseTeacher;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.SyncClazzRoom;
import com.chaoxing.mobile.fanya.p229ui.SettingAdapter;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p678j9.C35109t;
import p746lm.InterfaceC37478d;
import p951t.C40111a;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseAuthoritySettingActivity extends BaseActivity {

    /* renamed from: a */
    public RecyclerView f43545a;

    /* renamed from: b */
    public View f43546b;

    /* renamed from: c */
    public CToolbar f43547c;

    /* renamed from: d */
    public Course f43548d;

    /* renamed from: e */
    public CourseTeacher f43549e;

    /* renamed from: f */
    public SettingAdapter f43550f;

    /* renamed from: g */
    public List<AuthoritySetting> f43551g = new ArrayList();

    /* renamed from: h */
    public CToolbar.InterfaceC8173c f43552h = new C12704i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseAuthoritySettingActivity$a */
    public class C12696a implements Observer<C32518b<CourseBaseResponse<SyncClazzRoom>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f43553a;

        public C12696a(final boolean val$isSelf) {
            this.f43553a = val$isSelf;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse<SyncClazzRoom>> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseAuthoritySettingActivity.this.f43546b.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseAuthoritySettingActivity.this.f43546b.setVisibility(8);
                CourseAuthoritySettingActivity.this.m49236x5(apiResponse.f125855c, this.f43553a);
            } else if (apiResponse.m132373d()) {
                CourseAuthoritySettingActivity.this.f43546b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseAuthoritySettingActivity$b */
    public class C12697b extends AbstractC33340c<CourseBaseResponse<SyncClazzRoom>> {
        public C12697b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse<SyncClazzRoom> mo879a(ResponseBody responseBody) throws IOException {
            return CourseAuthoritySettingActivity.this.m49229E5(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseAuthoritySettingActivity$c */
    public class C12698c implements Observer<C35109t<DataModel<List<AuthoritySetting>>>> {
        public C12698c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C35109t<DataModel<List<AuthoritySetting>>> apiResponse) {
            if (apiResponse == null || !apiResponse.isSuccessful()) {
                return;
            }
            CourseAuthoritySettingActivity.this.f43546b.setVisibility(8);
            CourseAuthoritySettingActivity.this.m49234v5(apiResponse.m139286g());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseAuthoritySettingActivity$d */
    public class C12699d implements SettingAdapter.InterfaceC12982b {
        @Override // com.chaoxing.mobile.fanya.p229ui.SettingAdapter.InterfaceC12982b
        /* renamed from: a */
        public void mo49241a(boolean check, AuthoritySetting setting) {
            if (check) {
                setting.setOpenState(1);
                setting.setLocalStatus(1);
            } else {
                setting.setOpenState(0);
                setting.setLocalStatus(0);
            }
            if ((CourseAuthoritySettingActivity.this.f43548d.role != 1 || CourseAuthoritySettingActivity.this.f43549e.getRole() != 0) && (CourseAuthoritySettingActivity.this.f43548d.role != 2 || !Objects.equals(AccountManager.m97946E().m97969F().getPuid(), CourseAuthoritySettingActivity.this.f43549e.getUserId()))) {
                CourseAuthoritySettingActivity.this.m49230q5(setting);
            } else if ("manageCourseActivity".equals(setting.getBackName())) {
                CourseAuthoritySettingActivity.this.m49231s5(setting);
            } else {
                CourseAuthoritySettingActivity.this.m49230q5(setting);
            }
        }

        public C12699d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseAuthoritySettingActivity$e */
    public class C12700e implements Observer<C32518b<CourseBaseResponse<SyncClazzRoom>>> {

        /* renamed from: a */
        public final /* synthetic */ AuthoritySetting f43558a;

        public C12700e(final AuthoritySetting val$setting) {
            this.f43558a = val$setting;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse<SyncClazzRoom>> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseAuthoritySettingActivity.this.f43546b.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseAuthoritySettingActivity.this.f43546b.setVisibility(8);
                CourseAuthoritySettingActivity.this.m49235w5(apiResponse.f125855c, this.f43558a);
            } else if (apiResponse.m132373d()) {
                CourseAuthoritySettingActivity.this.f43546b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseAuthoritySettingActivity$f */
    public class C12701f extends AbstractC22114a<CourseBaseResponse<SyncClazzRoom>> {
        public C12701f(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse<SyncClazzRoom> mo25639c(String json) throws IOException {
            return CourseAuthoritySettingActivity.this.m49228C5(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseAuthoritySettingActivity$g */
    public class C12702g implements Observer<C32518b<Result>> {
        public C12702g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseAuthoritySettingActivity.this.f43546b.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseAuthoritySettingActivity.this.f43546b.setVisibility(8);
                CourseAuthoritySettingActivity.this.m49233u5(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CourseAuthoritySettingActivity.this.f43546b.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseAuthoritySettingActivity$h */
    public class C12703h extends AbstractC22114a<Result> {
        public C12703h(AppCompatActivity activity, InterfaceC22118e callback) {
            super(activity, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            return CourseAuthoritySettingActivity.this.m49227A5(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseAuthoritySettingActivity$i */
    public class C12704i implements CToolbar.InterfaceC8173c {
        public C12704i() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CourseAuthoritySettingActivity.this.f43547c.getLeftAction()) {
                CourseAuthoritySettingActivity.this.onBackPressed();
            }
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f43547c = cToolbar;
        cToolbar.setOnActionClickListener(this.f43552h);
        this.f43547c.getTitleView().setText(getResources().getString(C8207R.string.course_authority_setting));
        View viewFindViewById = findViewById(C8207R.id.loading_view);
        this.f43546b = viewFindViewById;
        viewFindViewById.setVisibility(8);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rv_setting);
        this.f43545a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        SettingAdapter settingAdapter = new SettingAdapter(this, this.f43551g);
        this.f43550f = settingAdapter;
        this.f43545a.setAdapter(settingAdapter);
        this.f43550f.m50145o(new C12699d());
    }

    /* renamed from: y5 */
    private void m49226y5() {
        ((InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154105Q1(this.f43548d.f23564id, this.f43549e.getPersonId(), this.f43548d.personid, "json").observe(this, new C12698c());
    }

    /* renamed from: C5 */
    public final CourseBaseResponse<SyncClazzRoom> m49228C5(String string) {
        return (CourseBaseResponse) C0133a.m637b(string, CourseBaseResponse.class);
    }

    /* renamed from: E5 */
    public final CourseBaseResponse<SyncClazzRoom> m49229E5(String string) {
        return (CourseBaseResponse) C0133a.m637b(string, CourseBaseResponse.class);
    }

    /* renamed from: q5 */
    public final void m49230q5(AuthoritySetting setting) {
        HashMap map = new HashMap();
        for (AuthoritySetting authoritySetting : this.f43551g) {
            map.put(authoritySetting.getBackName(), authoritySetting.getLocalStatus() + "");
            if (C33960f.m137141q(authoritySetting.getSubSet())) {
                for (AuthoritySetting authoritySetting2 : authoritySetting.getSubSet()) {
                    map.put(authoritySetting2.getBackName(), authoritySetting2.getLocalStatus() + "");
                }
            }
        }
        ((InterfaceC37478d) new C33346i().m135176k(new C12703h(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.h0
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                CourseAuthoritySettingActivity.m49211T4();
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154111T(this.f43548d.f23564id, C40111a.f146200j, this.f43549e.getPersonId(), "json", map).observe(this, new C12702g());
    }

    /* renamed from: s5 */
    public final void m49231s5(AuthoritySetting setting) {
        ((InterfaceC37478d) new C33346i().m135176k(new C12701f(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.i0
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                CourseAuthoritySettingActivity.m49212U4();
            }
        })).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154116V0(this.f43548d.f23564id, this.f43549e.getUserId(), setting.getOpenState()).observe(this, new C12700e(setting));
    }

    /* renamed from: t5 */
    public final AuthoritySetting m49232t5(String title, int openStatus, String option) {
        AuthoritySetting authoritySetting = new AuthoritySetting();
        authoritySetting.setTitle(title);
        authoritySetting.setBackName("manageCourseActivity");
        authoritySetting.setOpenState(openStatus);
        authoritySetting.setAllowChange(1);
        authoritySetting.setLocalStatus(-1);
        return authoritySetting;
    }

    /* renamed from: v5 */
    public final void m49234v5(DataModel<List<AuthoritySetting>> data) {
        if (data != null && data.getResult() == 1 && data.getData() != null) {
            List<AuthoritySetting> data2 = data.getData();
            this.f43551g.clear();
            this.f43551g.addAll(data2);
            this.f43550f.notifyDataSetChanged();
        }
        m49237z5(false);
    }

    /* renamed from: z5 */
    public final void m49237z5(boolean isSelf) {
        ((InterfaceC37478d) new C33346i().m135176k(new C12697b()).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154088L(this.f43548d.f23564id, this.f43549e.getUserId()).observe(this, new C12696a(isSelf));
    }

    /* renamed from: A5 */
    public final Result m49227A5(Result result) {
        if (C26117w.m106865q(result.getRawData())) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            boolean zOptBoolean = jSONObject.optBoolean("status");
            result.setMessage(jSONObject.optString("msg"));
            if (zOptBoolean) {
                result.setStatus(1);
                return result;
            }
            result.setStatus(0);
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            return result;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_authority_setting);
        this.f43548d = (Course) getIntent().getParcelableExtra("course");
        this.f43549e = (CourseTeacher) getIntent().getParcelableExtra("teacher");
        initView();
        if ((this.f43548d.role == 1 && this.f43549e.getRole() == 0) || (this.f43548d.role == 2 && Objects.equals(AccountManager.m97946E().m97969F().getPuid(), this.f43549e.getUserId()))) {
            m49237z5(true);
        } else {
            m49226y5();
        }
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

    /* renamed from: u5 */
    public final void m49233u5(Result data) {
        if (data.getStatus() == 1) {
            for (AuthoritySetting authoritySetting : this.f43551g) {
                authoritySetting.setLocalStatus(-1);
                if (C33960f.m137141q(authoritySetting.getSubSet())) {
                    Iterator<AuthoritySetting> it = authoritySetting.getSubSet().iterator();
                    while (it.hasNext()) {
                        it.next().setLocalStatus(-1);
                    }
                }
            }
            this.f43550f.notifyDataSetChanged();
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: w5 */
    public final void m49235w5(CourseBaseResponse<SyncClazzRoom> data, AuthoritySetting setting) {
        if (data.getResult() == 1) {
            C6518a.m23606k(this, data.getMsg()).m23623s();
        } else {
            C6518a.m23606k(this, data.getErrorMsg()).m23623s();
        }
    }

    /* renamed from: x5 */
    public final void m49236x5(CourseBaseResponse<SyncClazzRoom> data, boolean isSelf) {
        if (data.getResult() == 1 && data.getData() != null) {
            if (isSelf) {
                AuthoritySetting authoritySettingM49232t5 = m49232t5(getResources().getString(C8207R.string.manage_sync_class_room), 0, "manageCourseActivity");
                if (data.getData().getShow() == 1) {
                    authoritySettingM49232t5.setOpenState(data.getData().getHasPermission());
                    this.f43551g.clear();
                    this.f43551g.add(authoritySettingM49232t5);
                    this.f43550f.notifyDataSetChanged();
                    return;
                }
                return;
            }
            for (AuthoritySetting authoritySetting : this.f43551g) {
                if (C33960f.m137141q(authoritySetting.getSubSet())) {
                    for (AuthoritySetting authoritySetting2 : authoritySetting.getSubSet()) {
                        if ("manageCourseActivity".equals(authoritySetting2.getBackName())) {
                            authoritySetting2.setOpenState(data.getData().getHasPermission());
                            this.f43550f.notifyDataSetChanged();
                            return;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m49211T4() {
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m49212U4() {
    }
}
