package com.chaoxing.mobile.course.p225ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.DataFolderTeamResponse;
import com.chaoxing.mobile.course.bean.TeacherFolderResource;
import com.chaoxing.mobile.course.p225ui.adapter.TeacherDataFolderAdapter;
import com.chaoxing.mobile.course.viewmodel.TeacherDataFolderViewModel;
import com.chaoxing.mobile.fanya.p229ui.SelectClassFragment;
import com.chaoxing.mobile.fanya.p229ui.SelectTeacherFragment;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import kg.C35311b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherDataFolderActivity2 extends BaseActivity implements CToolbar.InterfaceC8173c {

    /* renamed from: B */
    public static final int f40462B = 1001;

    /* renamed from: C */
    public static final int f40463C = 1002;

    /* renamed from: a */
    public CToolbar f40465a;

    /* renamed from: b */
    public View f40466b;

    /* renamed from: c */
    public LinearLayout f40467c;

    /* renamed from: d */
    public LinearLayout f40468d;

    /* renamed from: e */
    public LinearLayout f40469e;

    /* renamed from: f */
    public LinearLayout f40470f;

    /* renamed from: g */
    public LinearLayout f40471g;

    /* renamed from: h */
    public LinearLayout f40472h;

    /* renamed from: i */
    public EditText f40473i;

    /* renamed from: j */
    public LinearLayout f40474j;

    /* renamed from: k */
    public LinearLayout f40475k;

    /* renamed from: l */
    public LinearLayout f40476l;

    /* renamed from: m */
    public RadioGroup f40477m;

    /* renamed from: n */
    public ImageView f40478n;

    /* renamed from: o */
    public ImageView f40479o;

    /* renamed from: p */
    public TextView f40480p;

    /* renamed from: q */
    public TextView f40481q;

    /* renamed from: r */
    public RecyclerView f40482r;

    /* renamed from: s */
    public RecyclerView f40483s;

    /* renamed from: t */
    public TeacherDataFolderAdapter f40484t;

    /* renamed from: u */
    public TeacherDataFolderAdapter f40485u;

    /* renamed from: v */
    public TeacherDataFolderViewModel f40486v;

    /* renamed from: w */
    public View.OnClickListener f40487w = new ViewOnClickListenerC11799e();

    /* renamed from: x */
    public Observer<Result<DataFolderTeamResponse>> f40488x = new C11800f();

    /* renamed from: y */
    public Observer<Boolean> f40489y = new C11801g();

    /* renamed from: z */
    public Observer<Boolean> f40490z = new C11802h();

    /* renamed from: A */
    public Observer<Boolean> f40464A = new C11803i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherDataFolderActivity2$a */
    public class ViewOnClickListenerC11795a implements View.OnClickListener {
        public ViewOnClickListenerC11795a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            TeacherDataFolderActivity2.this.f40473i.setText("");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherDataFolderActivity2$b */
    public class C11796b implements TextWatcher {

        /* renamed from: a */
        public final /* synthetic */ ImageView f40492a;

        public C11796b(final ImageView val$ivDelete) {
            this.f40492a = val$ivDelete;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            int i11;
            String strTrim = s11.toString().trim();
            TeacherDataFolderActivity2.this.f40486v.m46148q().m140651u(strTrim);
            ImageView imageView = this.f40492a;
            if (C26117w.m106867s(strTrim)) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            imageView.setVisibility(i11);
            TeacherDataFolderActivity2.this.m45564A5(strTrim);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherDataFolderActivity2$c */
    public class C11797c implements TeacherDataFolderAdapter.InterfaceC11896b {
        public C11797c() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.TeacherDataFolderAdapter.InterfaceC11896b
        /* renamed from: a */
        public void mo45575a(int position) {
            TeacherDataFolderActivity2.this.f40486v.m46156y(position);
            TeacherDataFolderActivity2.this.f40484t.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherDataFolderActivity2$d */
    public class C11798d implements TeacherDataFolderAdapter.InterfaceC11896b {
        public C11798d() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.TeacherDataFolderAdapter.InterfaceC11896b
        /* renamed from: a */
        public void mo45575a(int position) {
            TeacherDataFolderActivity2.this.f40486v.m46155x(position);
            TeacherDataFolderActivity2.this.f40485u.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherDataFolderActivity2$e */
    public class ViewOnClickListenerC11799e implements View.OnClickListener {
        public ViewOnClickListenerC11799e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i11;
            int i12;
            NBSActionInstrumentation.onClickEventEnter(view);
            int i13 = 8;
            boolean z11 = true;
            if (view == TeacherDataFolderActivity2.this.f40468d) {
                if (TeacherDataFolderActivity2.this.f40469e.getVisibility() != 0) {
                    z11 = false;
                }
                LinearLayout linearLayout = TeacherDataFolderActivity2.this.f40469e;
                if (!z11) {
                    i13 = 0;
                }
                linearLayout.setVisibility(i13);
                ImageView imageView = TeacherDataFolderActivity2.this.f40478n;
                if (z11) {
                    i12 = C8207R.drawable.arrow_down_course_data;
                } else {
                    i12 = C8207R.drawable.arrow_up_course_data;
                }
                imageView.setImageResource(i12);
            } else if (view != TeacherDataFolderActivity2.this.f40469e) {
                if (view == TeacherDataFolderActivity2.this.f40471g) {
                    if (TeacherDataFolderActivity2.this.f40472h.getVisibility() != 0) {
                        z11 = false;
                    }
                    LinearLayout linearLayout2 = TeacherDataFolderActivity2.this.f40472h;
                    if (!z11) {
                        i13 = 0;
                    }
                    linearLayout2.setVisibility(i13);
                    ImageView imageView2 = TeacherDataFolderActivity2.this.f40479o;
                    if (z11) {
                        i11 = C8207R.drawable.arrow_down_course_data;
                    } else {
                        i11 = C8207R.drawable.arrow_up_course_data;
                    }
                    imageView2.setImageResource(i11);
                } else if (view != TeacherDataFolderActivity2.this.f40472h) {
                    if (view == TeacherDataFolderActivity2.this.f40474j) {
                        TeacherDataFolderActivity2.this.m45573x5();
                    } else if (view == TeacherDataFolderActivity2.this.f40475k) {
                        TeacherDataFolderActivity2.this.m45571v5();
                    } else if (view == TeacherDataFolderActivity2.this.f40476l) {
                        TeacherDataFolderActivity2.this.m45572w5();
                    } else if (view == TeacherDataFolderActivity2.this.f40480p) {
                        TeacherDataFolderActivity2.this.m45569H5();
                    } else if (view == TeacherDataFolderActivity2.this.f40481q) {
                        TeacherDataFolderActivity2.this.m45568G5();
                    }
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherDataFolderActivity2$f */
    public class C11800f implements Observer<Result<DataFolderTeamResponse>> {
        public C11800f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result<DataFolderTeamResponse> dataFolderTeam) {
            TeacherDataFolderActivity2.this.m45574z5(dataFolderTeam);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherDataFolderActivity2$g */
    public class C11801g implements Observer<Boolean> {
        public C11801g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean show) {
            TeacherDataFolderActivity2.this.f40466b.setVisibility(show == Boolean.TRUE ? 0 : 8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherDataFolderActivity2$h */
    public class C11802h implements Observer<Boolean> {
        public C11802h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean success) {
            Resources resources;
            int i11;
            TeacherDataFolderActivity2 teacherDataFolderActivity2 = TeacherDataFolderActivity2.this;
            if (success == Boolean.TRUE) {
                resources = teacherDataFolderActivity2.getResources();
                i11 = C8207R.string.create_success;
            } else {
                resources = teacherDataFolderActivity2.getResources();
                i11 = C8207R.string.create_failed;
            }
            C6518a.m23606k(teacherDataFolderActivity2, resources.getString(i11)).m23623s();
            TeacherDataFolderActivity2.this.m45542I5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherDataFolderActivity2$i */
    public class C11803i implements Observer<Boolean> {
        public C11803i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean success) {
            Resources resources;
            int i11;
            TeacherDataFolderActivity2 teacherDataFolderActivity2 = TeacherDataFolderActivity2.this;
            if (success == Boolean.TRUE) {
                resources = teacherDataFolderActivity2.getResources();
                i11 = C8207R.string.rename_success;
            } else {
                resources = teacherDataFolderActivity2.getResources();
                i11 = C8207R.string.rename_failed;
            }
            C6518a.m23606k(teacherDataFolderActivity2, resources.getString(i11)).m23623s();
            TeacherDataFolderActivity2.this.m45542I5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I5 */
    public void m45542I5() {
        Intent intent = new Intent();
        if (this.f40486v.m46148q().m140643m()) {
            m45543J5();
            intent.putExtra("name", this.f40486v.m46145n());
        } else {
            intent.putExtra("name", this.f40486v.m46145n());
            intent.putExtra("currentResource", this.f40486v.m46148q().m140633c());
        }
        setResult(-1, intent);
        finish();
    }

    /* renamed from: J5 */
    private void m45543J5() {
        LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent("com.chaoxing.teachercourse.resource.change"));
    }

    /* renamed from: K5 */
    private void m45544K5() {
        this.f40486v.m46143l().observe(this, this.f40488x);
        this.f40486v.m46141j().observe(this, this.f40490z);
        this.f40486v.m46149r().observe(this, this.f40464A);
        this.f40486v.m46146o().observe(this, this.f40489y);
    }

    private void init() {
        TeacherDataFolderViewModel teacherDataFolderViewModel = (TeacherDataFolderViewModel) new ViewModelProvider(this).get(TeacherDataFolderViewModel.class);
        this.f40486v = teacherDataFolderViewModel;
        C35311b c35311bM46148q = teacherDataFolderViewModel.m46148q();
        Intent intent = getIntent();
        c35311bM46148q.m140644n(intent.getStringExtra("courseId"));
        c35311bM46148q.m140645o(intent.getStringExtra("courseName"));
        c35311bM46148q.m140653w(intent.getStringExtra("rootId"));
        c35311bM46148q.m140647q(intent.getStringExtra("dataId"));
        c35311bM46148q.m140646p((Resource) intent.getParcelableExtra("currentResource"));
        c35311bM46148q.m140652v(intent.getBooleanExtra("isRename", false));
        c35311bM46148q.m140651u(intent.getStringExtra("name"));
        c35311bM46148q.m140648r(intent.getBooleanExtra("isFolder", false));
        c35311bM46148q.m140655y(intent.getStringExtra("unitId"));
        if (c35311bM46148q.m140642l()) {
            c35311bM46148q.m140650t(intent.getStringExtra("isOpen"));
        }
        this.f40486v.m46153v();
    }

    private void initData() {
        this.f40486v.m46142k(this);
    }

    private void initView() {
        Resources resources;
        int i11;
        C35311b c35311bM46148q = this.f40486v.m46148q();
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f40465a = cToolbar;
        if (c35311bM46148q.m140643m()) {
            resources = getResources();
            i11 = C8207R.string.common_modify;
        } else {
            resources = getResources();
            i11 = C8207R.string.create_folder;
        }
        cToolbar.setTitle(resources.getString(i11));
        m45564A5(this.f40486v.m46148q().m140638h());
        this.f40466b = findViewById(C8207R.id.pbWait);
        this.f40467c = (LinearLayout) findViewById(C8207R.id.ll_edit_data_athor);
        if (this.f40486v.m46148q().m140642l()) {
            this.f40467c.setVisibility(0);
        } else {
            this.f40467c.setVisibility(8);
        }
        this.f40468d = (LinearLayout) findViewById(C8207R.id.ll_share_to_teacher);
        this.f40471g = (LinearLayout) findViewById(C8207R.id.ll_share_to_clazz);
        this.f40469e = (LinearLayout) findViewById(C8207R.id.ll_list_teacher);
        this.f40470f = (LinearLayout) findViewById(C8207R.id.ll_list_clazz);
        this.f40472h = (LinearLayout) findViewById(C8207R.id.ll_clazz_share_type);
        this.f40480p = (TextView) findViewById(C8207R.id.tv_button_add_tea);
        this.f40481q = (TextView) findViewById(C8207R.id.tv_button_add_clazz);
        this.f40478n = (ImageView) findViewById(C8207R.id.iv_arrow_share_to_tea);
        this.f40479o = (ImageView) findViewById(C8207R.id.iv_arrow_share_to_clazz);
        this.f40474j = (LinearLayout) findViewById(C8207R.id.ll_share_to_clazz_public);
        this.f40475k = (LinearLayout) findViewById(C8207R.id.ll_share_to_clazz_private);
        this.f40476l = (LinearLayout) findViewById(C8207R.id.ll_share_to_clazz_private_partly);
        this.f40477m = (RadioGroup) findViewById(C8207R.id.radioGroup);
        this.f40473i = (EditText) findViewById(C8207R.id.editName);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_delete);
        imageView.setOnClickListener(new ViewOnClickListenerC11795a());
        this.f40473i.addTextChangedListener(new C11796b(imageView));
        this.f40473i.requestFocus();
        if (this.f40486v.m46148q().m140642l()) {
            this.f40473i.setHint(getResources().getString(C8207R.string.bookCollections_createfolder_hint));
        } else {
            this.f40473i.setHint(getResources().getString(C8207R.string.create_file_hint));
        }
        if (C26117w.m106865q(this.f40486v.m46148q().m140638h())) {
            this.f40473i.setText("");
        } else {
            this.f40473i.setText(this.f40486v.m46148q().m140638h());
            this.f40473i.setSelection(this.f40486v.m46148q().m140638h().length());
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rv_list_teacher);
        this.f40482r = recyclerView;
        recyclerView.getItemAnimator().setChangeDuration(0L);
        this.f40482r.setLayoutManager(new LinearLayoutManager(this));
        TeacherDataFolderAdapter teacherDataFolderAdapter = new TeacherDataFolderAdapter(this, this.f40486v.m46152u());
        this.f40484t = teacherDataFolderAdapter;
        teacherDataFolderAdapter.m45819p(new C11797c());
        this.f40482r.setAdapter(this.f40484t);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(C8207R.id.rv_list_clazz);
        this.f40483s = recyclerView2;
        recyclerView2.getItemAnimator().setChangeDuration(0L);
        this.f40483s.setLayoutManager(new LinearLayoutManager(this));
        TeacherDataFolderAdapter teacherDataFolderAdapter2 = new TeacherDataFolderAdapter(this, this.f40486v.m46140i());
        this.f40485u = teacherDataFolderAdapter2;
        teacherDataFolderAdapter2.m45819p(new C11798d());
        this.f40483s.setAdapter(this.f40485u);
    }

    /* renamed from: y5 */
    private void m45563y5() {
        this.f40465a.setOnActionClickListener(this);
        this.f40468d.setOnClickListener(this.f40487w);
        this.f40471g.setOnClickListener(this.f40487w);
        this.f40469e.setOnClickListener(this.f40487w);
        this.f40472h.setOnClickListener(this.f40487w);
        this.f40474j.setOnClickListener(this.f40487w);
        this.f40475k.setOnClickListener(this.f40487w);
        this.f40476l.setOnClickListener(this.f40487w);
        this.f40480p.setOnClickListener(this.f40487w);
        this.f40481q.setOnClickListener(this.f40487w);
    }

    /* renamed from: C5 */
    public final void m45565C5() {
        if (this.f40486v.m46148q().m140643m()) {
            this.f40486v.m46154w(this);
        } else {
            this.f40486v.m46139h(this);
        }
    }

    /* renamed from: E5 */
    public final void m45566E5(List<Clazz> clazzList) {
        if (clazzList != null) {
            this.f40486v.m46137f(clazzList);
            this.f40485u.notifyDataSetChanged();
        }
    }

    /* renamed from: F5 */
    public final void m45567F5(List<DataFolderTeamResponse.TeacherTeam> teacherList) {
        if (teacherList != null) {
            this.f40486v.m46138g(teacherList);
            this.f40484t.notifyDataSetChanged();
        }
    }

    /* renamed from: G5 */
    public void m45568G5() {
        Bundle bundle = new Bundle();
        bundle.putString("courseId", this.f40486v.m46148q().m140631a());
        bundle.putBoolean("singleChoose", false);
        List<TeacherFolderResource> listM46140i = this.f40486v.m46140i();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (TeacherFolderResource teacherFolderResource : listM46140i) {
            Clazz clazz = new Clazz();
            if ((teacherFolderResource.getData() instanceof DataFolderTeamResponse.Clazz) && ((DataFolderTeamResponse.Clazz) teacherFolderResource.getData()).isSelected()) {
                clazz.setId(((DataFolderTeamResponse.Clazz) teacherFolderResource.getData()).getClassId());
                arrayList.add(clazz);
            }
        }
        if (arrayList.size() == listM46140i.size()) {
            bundle.putBoolean("selectedAll", true);
        }
        bundle.putParcelableArrayList("selectedClazz", arrayList);
        C8107h.m31048c(this, SelectClassFragment.class, bundle, 1001);
    }

    /* renamed from: H5 */
    public void m45569H5() {
        Bundle bundle = new Bundle();
        bundle.putString("courseId", this.f40486v.m46148q().m140631a());
        bundle.putBoolean("singleChoose", false);
        List<TeacherFolderResource> listM46152u = this.f40486v.m46152u();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (TeacherFolderResource teacherFolderResource : listM46152u) {
            if (teacherFolderResource.getData() instanceof DataFolderTeamResponse.TeacherTeam) {
                arrayList.add((DataFolderTeamResponse.TeacherTeam) teacherFolderResource.getData());
            }
        }
        bundle.putParcelableArrayList("teaDataList", arrayList);
        C8107h.m31048c(this, SelectTeacherFragment.class, bundle, 1002);
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar toolbar, View view) {
        if (view == this.f40465a.getLeftAction()) {
            onBackPressed();
        } else if (view == this.f40465a.getRightAction()) {
            m45565C5();
        }
    }

    /* renamed from: u5 */
    public final void m45570u5(Result<DataFolderTeamResponse> dataFolderTeam) {
        if (dataFolderTeam == null || dataFolderTeam.getData() == null) {
            return;
        }
        int folderStatus = dataFolderTeam.getData().getFolderStatus();
        if (folderStatus == 0) {
            m45573x5();
        } else if (folderStatus == 1) {
            m45571v5();
        } else if (folderStatus == 2) {
            m45572w5();
        }
    }

    /* renamed from: v5 */
    public void m45571v5() {
        this.f40477m.check(C8207R.id.rb_share_to_clazz_private);
        this.f40470f.setVisibility(8);
        this.f40486v.m46148q().m140649s(1);
    }

    /* renamed from: w5 */
    public void m45572w5() {
        this.f40477m.check(C8207R.id.rb_share_to_clazz_private_partly);
        this.f40470f.setVisibility(0);
        this.f40486v.m46148q().m140649s(2);
    }

    /* renamed from: x5 */
    public void m45573x5() {
        this.f40477m.check(C8207R.id.rb_share_to_clazz_public);
        this.f40470f.setVisibility(8);
        this.f40486v.m46148q().m140649s(0);
    }

    /* renamed from: z5 */
    public final void m45574z5(Result<DataFolderTeamResponse> dataFolderTeam) {
        if (dataFolderTeam != null) {
            this.f40486v.m46136e(dataFolderTeam);
            m45570u5(dataFolderTeam);
            this.f40484t.notifyDataSetChanged();
            this.f40485u.notifyDataSetChanged();
        }
    }

    /* renamed from: A5 */
    public void m45564A5(String name) {
        if (!C26117w.m106865q(name)) {
            this.f40465a.getRightAction().setClickable(true);
            this.f40465a.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        } else {
            this.f40465a.getRightAction().setClickable(false);
            this.f40465a.getRightAction().setTextColor(getResources().getColor(C8207R.color.gray_999999));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001) {
            if (data != null) {
                m45566E5(data.getParcelableArrayListExtra("selectedClazz"));
            }
        } else if (requestCode == 1002 && data != null) {
            m45567F5(data.getParcelableArrayListExtra("teaDataList"));
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_teacher_data_folder2);
        init();
        initView();
        m45544K5();
        m45563y5();
        initData();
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
