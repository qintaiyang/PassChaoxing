package com.chaoxing.mobile.personal;

import android.R;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.UserPositionAndWorkplace;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.personal.JobInfoSettingsActivity;
import com.chaoxing.mobile.personal.model.JobLocation;
import com.chaoxing.mobile.personal.model.JobPosition;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p633hq.ViewOnClickListenerC33682a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class JobInfoSettingsActivity extends BaseActivity {

    /* renamed from: a */
    public JobInfoSettingsViewModel f74871a;

    /* renamed from: b */
    public TextView f74872b;

    /* renamed from: c */
    public TextView f74873c;

    /* renamed from: d */
    public final View.OnClickListener f74874d = new ViewOnClickListenerC20294a();

    /* renamed from: e */
    public boolean f74875e;

    /* renamed from: f */
    public boolean f74876f;

    /* renamed from: g */
    public boolean f74877g;

    /* renamed from: h */
    public boolean f74878h;

    /* renamed from: i */
    public boolean f74879i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.personal.JobInfoSettingsActivity$a */
    public class ViewOnClickListenerC20294a implements View.OnClickListener {
        public ViewOnClickListenerC20294a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.jobPositionView) {
                JobInfoSettingsActivity.this.m80373u5();
            } else if (id2 == C8207R.id.jobLocationView) {
                JobInfoSettingsActivity.this.m80372t5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personal.JobInfoSettingsActivity$b */
    public class C20295b implements ViewOnClickListenerC33682a.b {

        /* renamed from: a */
        public final /* synthetic */ List f74881a;

        public C20295b(final List val$jobPositionStrList) {
            this.f74881a = val$jobPositionStrList;
        }

        @Override // p633hq.ViewOnClickListenerC33682a.b
        /* renamed from: a */
        public void mo80376a(int options1, int options2, int options3, View v11) {
            if (options1 < this.f74881a.size()) {
                JobInfoSettingsActivity.this.m80375w5((String) this.f74881a.get(options1));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personal.JobInfoSettingsActivity$c */
    public class C20296c implements ViewOnClickListenerC33682a.b {

        /* renamed from: a */
        public final /* synthetic */ List f74883a;

        /* renamed from: b */
        public final /* synthetic */ List f74884b;

        @Override // p633hq.ViewOnClickListenerC33682a.b
        /* renamed from: a */
        public void mo80376a(int options1, int options2, int options3, View v11) {
            String str = null;
            String str2 = (options1 < 0 || options1 >= this.f74883a.size()) ? null : (String) this.f74883a.get(options1);
            if (options1 >= 0 && options2 >= 0 && options1 < this.f74884b.size() && options2 < ((List) this.f74884b.get(options1)).size()) {
                str = (String) ((List) this.f74884b.get(options1)).get(options2);
            }
            JobInfoSettingsActivity.this.m80374v5(str2, str);
        }

        public C20296c(final List val$provinceStrList, final List val$cityStrList) {
            this.f74883a = val$provinceStrList;
            this.f74884b = val$cityStrList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personal.JobInfoSettingsActivity$d */
    public class C20297d implements Observer<ResponseData<Boolean>> {

        /* renamed from: a */
        public final /* synthetic */ String f74886a;

        public C20297d(final String val$jobPosition) {
            this.f74886a = val$jobPosition;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ResponseData<Boolean> responseData) {
            JobInfoSettingsActivity.this.f74878h = false;
            if (responseData.status == 1) {
                JobInfoSettingsActivity.this.f74872b.setText(this.f74886a);
            } else {
                C6518a.m23606k(JobInfoSettingsActivity.this, responseData.message).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personal.JobInfoSettingsActivity$e */
    public class C20298e implements Observer<ResponseData<Boolean>> {
        public C20298e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ResponseData<Boolean> responseData) {
            JobInfoSettingsActivity.this.f74879i = false;
            if (responseData.status != 1) {
                C6518a.m23606k(JobInfoSettingsActivity.this, responseData.message);
            }
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m80359a5(JobInfoSettingsActivity jobInfoSettingsActivity, ResponseData responseData) {
        jobInfoSettingsActivity.f74877g = false;
        if (responseData.status != 1) {
            C6518a.m23606k(jobInfoSettingsActivity, responseData.message).m23623s();
        }
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m80360b5(JobInfoSettingsActivity jobInfoSettingsActivity, ResponseData responseData) {
        jobInfoSettingsActivity.f74876f = false;
        if (responseData.status != 1) {
            C6518a.m23606k(jobInfoSettingsActivity, responseData.message).m23623s();
        }
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m80361c5(JobInfoSettingsActivity jobInfoSettingsActivity, ResponseData responseData) {
        jobInfoSettingsActivity.f74875e = false;
        if (responseData.status != 1) {
            C6518a.m23606k(jobInfoSettingsActivity, responseData.message).m23623s();
            return;
        }
        if (jobInfoSettingsActivity.f74871a.m80385g().getValue() == null) {
            jobInfoSettingsActivity.m80371q5();
        }
        if (jobInfoSettingsActivity.f74871a.m80384f().getValue() == null) {
            jobInfoSettingsActivity.m80370n5();
        }
    }

    private void init() {
        this.f74871a.m80391m().observe(this, new Observer() { // from class: xk.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                JobInfoSettingsActivity.m80358X4(this.f150660a, (UserProfile) obj);
            }
        });
        m80369s5();
        m80371q5();
        m80370n5();
    }

    private void initView() {
        ((Toolbar) findViewById(C8207R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() { // from class: xk.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JobInfoSettingsActivity.m80357W4(this.f150663a, view);
            }
        });
        findViewById(C8207R.id.jobPositionView).setOnClickListener(this.f74874d);
        this.f74872b = (TextView) findViewById(C8207R.id.tvJobPosition);
        findViewById(C8207R.id.jobLocationView).setOnClickListener(this.f74874d);
        this.f74873c = (TextView) findViewById(C8207R.id.tvJobLocation);
    }

    /* renamed from: s5 */
    private void m80369s5() {
        if (this.f74875e) {
            return;
        }
        this.f74875e = true;
        this.f74871a.m80388j().observe(this, new Observer() { // from class: xk.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                JobInfoSettingsActivity.m80361c5(this.f150662a, (ResponseData) obj);
            }
        });
    }

    /* renamed from: n5 */
    public final void m80370n5() {
        if (this.f74877g) {
            return;
        }
        this.f74877g = true;
        this.f74871a.m80386h().observe(this, new Observer() { // from class: xk.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                JobInfoSettingsActivity.m80359a5(this.f150659a, (ResponseData) obj);
            }
        });
    }

    /* renamed from: q5 */
    public final void m80371q5() {
        if (this.f74876f) {
            return;
        }
        this.f74876f = true;
        this.f74871a.m80387i(null).observe(this, new Observer() { // from class: xk.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                JobInfoSettingsActivity.m80360b5(this.f150661a, (ResponseData) obj);
            }
        });
    }

    /* renamed from: t5 */
    public final void m80372t5() {
        String workplacePrivince;
        String workplaceCity;
        int i11;
        if (this.f74871a.m80391m().getValue() == null) {
            m80369s5();
            C6518a.m23605j(this, C8207R.string.personal_loading_user_info).m23623s();
            return;
        }
        List<JobLocation> value = this.f74871a.m80384f().getValue();
        if (value == null) {
            m80370n5();
            C6518a.m23605j(this, C8207R.string.personal_loading_job_location_list).m23623s();
            return;
        }
        if (value.isEmpty() || this.f74879i) {
            return;
        }
        Collections.sort(value, new Comparator() { // from class: xk.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((JobLocation) obj).getId(), ((JobLocation) obj2).getId());
            }
        });
        ArrayList<JobLocation> arrayList = new ArrayList();
        ArrayList<List> arrayList2 = new ArrayList();
        for (JobLocation jobLocation : value) {
            if (jobLocation.getLevel() == 2) {
                arrayList.add(jobLocation);
            }
        }
        for (JobLocation jobLocation2 : arrayList) {
            ArrayList arrayList3 = new ArrayList();
            for (JobLocation jobLocation3 : value) {
                if (jobLocation3.getParentId() == jobLocation2.getId()) {
                    arrayList3.add(jobLocation3);
                }
            }
            arrayList2.add(arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList4.add(((JobLocation) it.next()).getText());
        }
        for (List list : arrayList2) {
            ArrayList arrayList6 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList6.add(((JobLocation) it2.next()).getText());
            }
            arrayList5.add(arrayList6);
        }
        UserProfile value2 = this.f74871a.m80391m().getValue();
        Objects.requireNonNull(value2);
        UserPositionAndWorkplace userPositionAndWorkplace = value2.getUserPositionAndWorkplace();
        if (userPositionAndWorkplace != null) {
            workplacePrivince = userPositionAndWorkplace.getWorkplacePrivince();
            workplaceCity = userPositionAndWorkplace.getWorkplaceCity();
        } else {
            workplacePrivince = null;
            workplaceCity = null;
        }
        int i12 = -1;
        if (workplacePrivince != null) {
            i11 = 0;
            while (i11 < arrayList4.size()) {
                if (Objects.equals(arrayList4.get(i11), workplacePrivince)) {
                    break;
                } else {
                    i11++;
                }
            }
            i11 = -1;
        } else {
            i11 = -1;
        }
        if (i11 >= 0 && i11 < arrayList5.size() && workplaceCity != null) {
            List list2 = (List) arrayList5.get(i11);
            int i13 = 0;
            while (true) {
                if (i13 >= list2.size()) {
                    break;
                }
                if (Objects.equals(list2.get(i13), workplaceCity)) {
                    i12 = i13;
                    break;
                }
                i13++;
            }
        }
        int iMax = Math.max(i11, 0);
        int iMax2 = Math.max(i12, 0);
        ViewOnClickListenerC33682a viewOnClickListenerC33682aM136265I = new ViewOnClickListenerC33682a.a(this, new C20296c(arrayList4, arrayList5)).m136291i0(getString(C8207R.string.personal_job_location)).m136289g0(-13421773).m136270N(getString(R.string.cancel)).m136269M(-16737793).m136285c0(getString(R.string.ok)).m136284b0(-16737793).m136265I();
        viewOnClickListenerC33682aM136265I.m136222B(arrayList4, arrayList5);
        viewOnClickListenerC33682aM136265I.m136225E(iMax, iMax2);
        viewOnClickListenerC33682aM136265I.m94443t();
    }

    /* renamed from: u5 */
    public final void m80373u5() {
        if (this.f74871a.m80391m().getValue() == null) {
            m80369s5();
            C6518a.m23605j(this, C8207R.string.personal_loading_user_info).m23623s();
            return;
        }
        if (this.f74878h) {
            return;
        }
        List<JobPosition> value = this.f74871a.m80385g().getValue();
        if (value == null) {
            m80371q5();
            C6518a.m23605j(this, C8207R.string.personal_loading_job_position_list).m23623s();
            return;
        }
        if (value.isEmpty()) {
            return;
        }
        Collections.sort(value, new Comparator() { // from class: xk.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((JobPosition) obj).getId(), ((JobPosition) obj2).getId());
            }
        });
        ArrayList arrayList = new ArrayList();
        Iterator<JobPosition> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getText());
        }
        UserProfile value2 = this.f74871a.m80391m().getValue();
        Objects.requireNonNull(value2);
        UserPositionAndWorkplace userPositionAndWorkplace = value2.getUserPositionAndWorkplace();
        String position = userPositionAndWorkplace != null ? userPositionAndWorkplace.getPosition() : null;
        int i11 = 0;
        if (position != null) {
            int i12 = 0;
            while (true) {
                if (i12 >= arrayList.size()) {
                    break;
                }
                if (Objects.equals(arrayList.get(i12), position)) {
                    i11 = i12;
                    break;
                }
                i12++;
            }
        }
        ViewOnClickListenerC33682a viewOnClickListenerC33682aM136265I = new ViewOnClickListenerC33682a.a(this, new C20295b(arrayList)).m136291i0(getString(C8207R.string.personal_job_position)).m136289g0(-13421773).m136270N(getString(R.string.cancel)).m136269M(-16737793).m136285c0(getString(R.string.ok)).m136284b0(-16737793).m136265I();
        viewOnClickListenerC33682aM136265I.m136221A(arrayList);
        viewOnClickListenerC33682aM136265I.m136224D(i11);
        viewOnClickListenerC33682aM136265I.m94443t();
    }

    /* renamed from: v5 */
    public final void m80374v5(String province, String city) {
        if (this.f74879i) {
            return;
        }
        this.f74879i = true;
        this.f74871a.m80389k(province, city).observe(this, new C20298e());
    }

    /* renamed from: w5 */
    public final void m80375w5(String jobPosition) {
        if (this.f74878h) {
            return;
        }
        this.f74878h = true;
        this.f74871a.m80390l(jobPosition).observe(this, new C20297d(jobPosition));
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m80357W4(JobInfoSettingsActivity jobInfoSettingsActivity, View view) {
        jobInfoSettingsActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        jobInfoSettingsActivity.getOnBackPressedDispatcher().onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m80358X4(JobInfoSettingsActivity jobInfoSettingsActivity, UserProfile userProfile) {
        jobInfoSettingsActivity.getClass();
        UserPositionAndWorkplace userPositionAndWorkplace = userProfile.getUserPositionAndWorkplace();
        if (userPositionAndWorkplace != null) {
            jobInfoSettingsActivity.f74872b.setText(userPositionAndWorkplace.getPosition());
            jobInfoSettingsActivity.f74873c.setText(userPositionAndWorkplace.getWorkplace());
        }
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
        setContentView(C8207R.layout.activity_job_info_settings);
        this.f74871a = (JobInfoSettingsViewModel) new ViewModelProvider(this).get(JobInfoSettingsViewModel.class);
        initView();
        init();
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
