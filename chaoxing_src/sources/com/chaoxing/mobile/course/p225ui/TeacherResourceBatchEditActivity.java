package com.chaoxing.mobile.course.p225ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.p212ui.course.MoveCourseDataActivity;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.course.p225ui.TeacherResourcesEditAdapter;
import com.chaoxing.mobile.course.viewmodel.TeacherResourcesViewModel;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import m30.InterfaceC37621c;
import n30.InterfaceC37865b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherResourceBatchEditActivity extends BaseActivity {

    /* renamed from: G */
    public static final String f40501G = "com.chaoxing.teachercourse.resource.change";

    /* renamed from: H */
    public static final int f40502H = 2;

    /* renamed from: a */
    public SwipeRecyclerView f40509a;

    /* renamed from: b */
    public TeacherResourcesEditAdapter f40510b;

    /* renamed from: c */
    public View f40511c;

    /* renamed from: d */
    public TextView f40512d;

    /* renamed from: e */
    public TextView f40513e;

    /* renamed from: f */
    public TextView f40514f;

    /* renamed from: g */
    public TextView f40515g;

    /* renamed from: j */
    public String f40518j;

    /* renamed from: k */
    public String f40519k;

    /* renamed from: l */
    public String f40520l;

    /* renamed from: m */
    public String f40521m;

    /* renamed from: n */
    public boolean f40522n;

    /* renamed from: o */
    public String f40523o;

    /* renamed from: p */
    public CToolbar f40524p;

    /* renamed from: q */
    public TeacherResourcesViewModel f40525q;

    /* renamed from: r */
    public LoadMoreFooter f40526r;

    /* renamed from: s */
    public String f40527s;

    /* renamed from: t */
    public int f40528t;

    /* renamed from: u */
    public boolean f40529u;

    /* renamed from: w */
    public String f40531w;

    /* renamed from: h */
    public List<Resource> f40516h = new ArrayList();

    /* renamed from: i */
    public List<Resource> f40517i = new ArrayList();

    /* renamed from: v */
    public boolean f40530v = false;

    /* renamed from: x */
    public Observer<List<Resource>> f40532x = new C11811h();

    /* renamed from: y */
    public InterfaceC37865b f40533y = new C11812i();

    /* renamed from: z */
    public InterfaceC37621c f40534z = new C11813j();

    /* renamed from: A */
    public RecyclerView.OnScrollListener f40503A = new C11814k();

    /* renamed from: B */
    public SwipeRecyclerView.InterfaceC32249g f40504B = new C11815l();

    /* renamed from: C */
    public View.OnClickListener f40505C = new ViewOnClickListenerC11816m();

    /* renamed from: D */
    public CToolbar.InterfaceC8173c f40506D = new C11817n();

    /* renamed from: E */
    public TeacherResourcesEditAdapter.InterfaceC11822c f40507E = new C11819p();

    /* renamed from: F */
    public BroadcastReceiver f40508F = new C11810g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$a */
    public class DialogInterfaceOnClickListenerC11804a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11804a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$b */
    public class DialogInterfaceOnClickListenerC11805b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11805b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TeacherResourceBatchEditActivity.this.m45580E5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$c */
    public class C11806c implements Observer<C32518b<CourseBaseResponse>> {
        public C11806c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g() && apiResponse.f125855c.getResult() == 1) {
                    CourseBaseResponse courseBaseResponse = apiResponse.f125855c;
                    if (courseBaseResponse != null && courseBaseResponse.getResult() == 1) {
                        TeacherResourceBatchEditActivity teacherResourceBatchEditActivity = TeacherResourceBatchEditActivity.this;
                        C6518a.m23606k(teacherResourceBatchEditActivity, teacherResourceBatchEditActivity.getString(C8207R.string.resource_delete_success)).m23623s();
                        TeacherResourceBatchEditActivity.this.m45613F5();
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$d */
    public class C11807d implements InterfaceC22118e {
        public C11807d() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherResourceBatchEditActivity.this.m45580E5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$e */
    public class C11808e implements Observer<C32518b<CourseBaseResponse>> {
        public C11808e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CourseBaseResponse courseBaseResponse = apiResponse.f125855c;
                    if (courseBaseResponse != null && courseBaseResponse.getResult() == 1) {
                        TeacherResourceBatchEditActivity.this.m45586T5();
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$f */
    public class C11809f implements InterfaceC22118e {
        public C11809f() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherResourceBatchEditActivity.this.m45621X5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$g */
    public class C11810g extends BroadcastReceiver {
        public C11810g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!C26117w.m106867s(intent.getAction()) && intent.getAction().equalsIgnoreCase("com.chaoxing.teachercourse.resource.change")) {
                TeacherResourceBatchEditActivity.this.m45617P5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$h */
    public class C11811h implements Observer<List<Resource>> {
        public C11811h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Resource> resources) {
            int iM46169j = TeacherResourceBatchEditActivity.this.f40525q.m46169j();
            if (iM46169j == 1) {
                TeacherResourceBatchEditActivity.this.f40516h.clear();
            }
            TeacherResourceBatchEditActivity.this.f40516h.addAll(resources);
            TeacherResourceBatchEditActivity.this.f40510b.notifyDataSetChanged();
            TeacherResourceBatchEditActivity.this.m45618R5();
            if (!TeacherResourceBatchEditActivity.this.f40525q.m46174o()) {
                TeacherResourceBatchEditActivity.this.f40509a.m131417o(false, false);
                TeacherResourceBatchEditActivity.this.f40526r.mo31685g(false, false);
            } else {
                TeacherResourceBatchEditActivity.this.f40525q.m46176q(iM46169j + 1);
                TeacherResourceBatchEditActivity.this.f40509a.m131417o(false, true);
                TeacherResourceBatchEditActivity.this.f40526r.mo31685g(false, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$i */
    public class C11812i implements InterfaceC37865b {
        public C11812i() {
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: a */
        public boolean mo27100a(RecyclerView.ViewHolder srcHolder, RecyclerView.ViewHolder targetHolder) {
            int adapterPosition = srcHolder.getAdapterPosition();
            int adapterPosition2 = targetHolder.getAdapterPosition();
            if (adapterPosition2 >= TeacherResourceBatchEditActivity.this.f40516h.size()) {
                adapterPosition2 = TeacherResourceBatchEditActivity.this.f40516h.size() - 1;
            }
            if (adapterPosition == adapterPosition2) {
                return true;
            }
            Collections.swap(TeacherResourceBatchEditActivity.this.f40516h, adapterPosition, adapterPosition2);
            TeacherResourceBatchEditActivity.this.f40510b.notifyItemMoved(adapterPosition, adapterPosition2);
            TeacherResourceBatchEditActivity.this.f40524p.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
            TeacherResourceBatchEditActivity.this.f40524p.getRightAction().setVisibility(0);
            return true;
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: b */
        public void mo27101b(RecyclerView.ViewHolder srcHolder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$j */
    public class C11813j implements InterfaceC37621c {
        public C11813j() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            CheckBox checkBox = (CheckBox) view.findViewById(C8207R.id.cb_selector);
            if (checkBox != null) {
                checkBox.setChecked(!checkBox.isChecked());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$k */
    public class C11814k extends RecyclerView.OnScrollListener {
        public C11814k() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            TeacherResourceBatchEditActivity.this.m45584O5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$l */
    public class C11815l implements SwipeRecyclerView.InterfaceC32249g {
        public C11815l() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            TeacherResourceBatchEditActivity.this.m45615I5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$m */
    public class ViewOnClickListenerC11816m implements View.OnClickListener {
        public ViewOnClickListenerC11816m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == TeacherResourceBatchEditActivity.this.f40512d) {
                TeacherResourceBatchEditActivity.this.m45588V5();
            } else if (v11 == TeacherResourceBatchEditActivity.this.f40513e) {
                TeacherResourceBatchEditActivity.this.m45610z5();
            } else if (v11 == TeacherResourceBatchEditActivity.this.f40515g) {
                TeacherResourceBatchEditActivity.this.m45619U5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$n */
    public class C11817n implements CToolbar.InterfaceC8173c {
        public C11817n() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == TeacherResourceBatchEditActivity.this.f40524p.getRightAction()) {
                TeacherResourceBatchEditActivity.this.m45621X5();
                return;
            }
            if (view == TeacherResourceBatchEditActivity.this.f40524p.getLeftAction()) {
                TeacherResourceBatchEditActivity.this.onBackPressed();
                return;
            }
            if (view == TeacherResourceBatchEditActivity.this.f40524p.getLeftAction2()) {
                if (TeacherResourceBatchEditActivity.this.m45583L5()) {
                    TeacherResourceBatchEditActivity.this.f40517i.clear();
                    TeacherResourceBatchEditActivity.this.f40510b.notifyDataSetChanged();
                } else {
                    TeacherResourceBatchEditActivity.this.f40517i.clear();
                    TeacherResourceBatchEditActivity.this.f40517i.addAll(TeacherResourceBatchEditActivity.this.f40516h);
                    TeacherResourceBatchEditActivity.this.f40510b.notifyDataSetChanged();
                }
                TeacherResourceBatchEditActivity.this.m45618R5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$o */
    public class C11818o implements InterfaceC22118e {
        public C11818o() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            TeacherResourceBatchEditActivity.this.m45615I5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourceBatchEditActivity$p */
    public class C11819p implements TeacherResourcesEditAdapter.InterfaceC11822c {
        public C11819p() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.TeacherResourcesEditAdapter.InterfaceC11822c
        /* renamed from: a */
        public boolean mo45625a(Resource resource) {
            return TeacherResourceBatchEditActivity.this.f40517i.contains(resource);
        }

        @Override // com.chaoxing.mobile.course.p225ui.TeacherResourcesEditAdapter.InterfaceC11822c
        /* renamed from: b */
        public void mo45626b(boolean selected, Resource resource) {
            if (selected) {
                TeacherResourceBatchEditActivity.this.f40517i.add(resource);
            } else {
                TeacherResourceBatchEditActivity.this.f40517i.remove(resource);
            }
            TeacherResourceBatchEditActivity.this.m45618R5();
        }

        @Override // com.chaoxing.mobile.course.p225ui.TeacherResourcesEditAdapter.InterfaceC11822c
        /* renamed from: c */
        public void mo45627c(TeacherResourcesEditAdapter.C11823d holder) {
            TeacherResourceBatchEditActivity.this.f40509a.m131427y(holder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E5 */
    public void m45580E5() {
        this.f40525q.m46166g(this, this.f40518j, m45614G5(), this.f40527s, new C11807d()).observe(this, new C11806c());
    }

    /* renamed from: K5 */
    private void m45582K5() {
        this.f40524p.setOnActionClickListener(this.f40506D);
        this.f40512d.setOnClickListener(this.f40505C);
        if (this.f40530v) {
            this.f40513e.setVisibility(8);
        }
        this.f40513e.setOnClickListener(this.f40505C);
        this.f40515g.setOnClickListener(this.f40505C);
        this.f40509a.addOnScrollListener(this.f40503A);
        this.f40512d.setClickable(false);
        this.f40513e.setClickable(false);
        LocalBroadcastManager.getInstance(this).registerReceiver(this.f40508F, new IntentFilter("com.chaoxing.teachercourse.resource.change"));
        this.f40509a.setOnItemMoveListener(this.f40533y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L5 */
    public boolean m45583L5() {
        return (this.f40517i.isEmpty() || this.f40516h.isEmpty() || this.f40517i.size() != this.f40516h.size()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O5 */
    public void m45584O5() {
        if (this.f40526r.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f40509a.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if (((this.f40509a.getAdapter().getItemCount() - this.f40509a.getHeaderCount()) - this.f40509a.getFooterCount()) - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition <= 1) {
            this.f40526r.m31681c();
        } else {
            this.f40526r.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T5 */
    public void m45586T5() {
        setResult(-1, new Intent());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V5 */
    public void m45588V5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24878u(C8207R.string.delete_course_resource);
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC11804a());
        customerDialog.m24869N(getResources().getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC11805b());
        customerDialog.show();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f40524p = cToolbar;
        cToolbar.getTitleView().setText(getResources().getString(C8207R.string.common_batch_edit));
        this.f40524p.getRightAction().setText(getResources().getString(C8207R.string.bookCollections_OK));
        this.f40509a = (SwipeRecyclerView) findViewById(C8207R.id.listView);
        this.f40511c = findViewById(C8207R.id.edit_container);
        this.f40512d = (TextView) findViewById(C8207R.id.tvDelete);
        this.f40513e = (TextView) findViewById(C8207R.id.tvMove);
        TextView textView = (TextView) findViewById(C8207R.id.tv_tips);
        this.f40514f = textView;
        if (this.f40530v) {
            textView.setVisibility(8);
        }
        this.f40515g = (TextView) findViewById(C8207R.id.tvTransfer);
        m45609y5();
        this.f40509a.setLayoutManager(new LinearLayoutManager(this));
        TeacherResourcesEditAdapter teacherResourcesEditAdapter = new TeacherResourcesEditAdapter(this, this.f40516h);
        this.f40510b = teacherResourcesEditAdapter;
        teacherResourcesEditAdapter.m45632C(!this.f40530v);
        this.f40510b.m45641u(this.f40507E);
        this.f40509a.setOnItemClickListener(this.f40534z);
        this.f40510b.m45634E(true);
        this.f40509a.setAdapter(this.f40510b);
    }

    /* renamed from: y5 */
    private void m45609y5() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f40526r = loadMoreFooter;
        this.f40509a.m131409b(loadMoreFooter);
        this.f40509a.setLoadMoreView(this.f40526r);
        this.f40509a.setAutoLoadMore(true);
        this.f40526r.mo31679a(this.f40504B);
        this.f40509a.setLoadMoreListener(this.f40504B);
        this.f40526r.m31681c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m45610z5() {
        Intent intent = new Intent(this, (Class<?>) MoveCourseDataActivity.class);
        intent.putExtra("courseId", this.f40518j);
        intent.putParcelableArrayListExtra("selectResourceList", (ArrayList) this.f40517i);
        intent.putExtra("currentFolderName", this.f40521m);
        intent.putExtra("courseName", this.f40520l);
        intent.putExtra("rootId", this.f40523o);
        if (C26117w.m106865q(this.f40523o)) {
            intent.putExtra("parentFolderId", -1);
        } else {
            intent.putExtra("parentFolderId", Long.parseLong(this.f40523o));
        }
        intent.putExtra("unitId", this.f40527s);
        startActivityForResult(intent, 2);
    }

    /* renamed from: A5 */
    public final void m45611A5() {
        if (C22766f.m91330a(this.f40517i)) {
            this.f40511c.setBackgroundColor(getResources().getColor(C25727R.color.bg_color_f5f6f8));
            this.f40513e.setClickable(false);
            this.f40512d.setClickable(false);
            this.f40515g.setClickable(false);
            this.f40513e.setTextColor(getResources().getColor(C25727R.color.gray_b3b3b3));
            this.f40513e.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.gray_course_resource_move, 0, 0);
            this.f40512d.setTextColor(getResources().getColor(C25727R.color.gray_b3b3b3));
            this.f40512d.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.gray_course_resource_delete, 0, 0);
            this.f40515g.setTextColor(getResources().getColor(C25727R.color.gray_b3b3b3));
            this.f40515g.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.gray_course_resource_transfer, 0, 0);
            return;
        }
        this.f40511c.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_move));
        if (m45612C5()) {
            this.f40515g.setClickable(false);
            this.f40515g.setTextColor(getResources().getColor(C25727R.color.gray_b3b3b3));
            this.f40515g.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.gray_course_resource_transfer, 0, 0);
        } else {
            this.f40515g.setClickable(true);
            this.f40515g.setTextColor(-1);
            this.f40515g.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.white_course_resource_transfer, 0, 0);
        }
        this.f40513e.setClickable(true);
        this.f40512d.setClickable(true);
        this.f40513e.setTextColor(-1);
        this.f40513e.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.white_course_resource_move, 0, 0);
        this.f40512d.setTextColor(-1);
        this.f40512d.setCompoundDrawablesWithIntrinsicBounds(0, C8207R.drawable.white_course_resource_delete, 0, 0);
    }

    /* renamed from: C5 */
    public final boolean m45612C5() {
        Iterator<Resource> it = this.f40517i.iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().getCataid(), "100000017")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: F5 */
    public final void m45613F5() {
        if (!C22766f.m91330a(this.f40516h) && !C22766f.m91330a(this.f40517i)) {
            this.f40522n = true;
            this.f40516h.removeAll(this.f40517i);
            this.f40510b.notifyDataSetChanged();
            this.f40517i.clear();
        }
        m45611A5();
    }

    /* renamed from: G5 */
    public final String m45614G5() {
        StringBuilder sb2 = new StringBuilder();
        if (!C22766f.m91330a(this.f40517i)) {
            for (int i11 = 0; i11 < this.f40517i.size(); i11++) {
                if (i11 == this.f40517i.size() - 1) {
                    sb2.append(this.f40517i.get(i11).getDataId());
                } else {
                    sb2.append(this.f40517i.get(i11).getDataId());
                    sb2.append(",");
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: I5 */
    public final void m45615I5() {
        this.f40525q.m46171l(this, this.f40518j, this.f40523o, this.f40519k, this.f40527s, this.f40529u, this.f40530v, this.f40531w, new C11818o());
    }

    /* renamed from: J5 */
    public final String m45616J5() {
        StringBuilder sb2 = new StringBuilder();
        if (!C22766f.m91330a(this.f40516h)) {
            for (int i11 = 0; i11 < this.f40516h.size(); i11++) {
                if (i11 == this.f40516h.size() - 1) {
                    sb2.append(this.f40516h.get(i11).getDataId());
                } else {
                    sb2.append(this.f40516h.get(i11).getDataId());
                    sb2.append(",");
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: P5 */
    public final void m45617P5() {
        if (!C22766f.m91330a(this.f40516h) && !C22766f.m91330a(this.f40517i)) {
            this.f40516h.removeAll(this.f40517i);
            this.f40510b.notifyDataSetChanged();
        }
        m45618R5();
    }

    /* renamed from: R5 */
    public final void m45618R5() {
        if (C22766f.m91330a(this.f40516h)) {
            this.f40524p.getLeftAction2().setVisibility(8);
            this.f40524p.getRightAction().setVisibility(8);
        } else if (m45583L5()) {
            this.f40524p.getLeftAction2().setText(getResources().getString(C25727R.string.public_cancel_select_all));
            this.f40524p.getLeftAction2().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f40524p.getLeftAction2().setVisibility(0);
        } else {
            this.f40524p.getLeftAction2().setText(getResources().getString(C25727R.string.public_select_all));
            this.f40524p.getLeftAction2().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f40524p.getLeftAction2().setVisibility(0);
        }
        m45611A5();
    }

    /* renamed from: U5 */
    public final void m45619U5() {
        if (this.f40517i.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = this.f40517i.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51860u(it.next(), AccountManager.m97946E().m97969F()));
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        C13449m.m51820J(this, 0, sourceData, arrayList);
    }

    /* renamed from: W5 */
    public final void m45620W5() {
        this.f40525q.m46170k().observe(this, this.f40532x);
    }

    /* renamed from: X5 */
    public final void m45621X5() {
        this.f40525q.m46179t(this, this.f40518j, m45616J5(), this.f40527s, new C11809f()).observe(this, new C11808e());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f40522n) {
            m45586T5();
        } else {
            finish();
        }
    }

    /* renamed from: H5 */
    private void m45581H5() {
        Intent intent = getIntent();
        this.f40518j = intent.getStringExtra("courseId");
        this.f40520l = intent.getStringExtra("courseName");
        this.f40521m = intent.getStringExtra("currentFolderName");
        this.f40523o = intent.getStringExtra("rootId");
        this.f40519k = intent.getStringExtra("personId");
        this.f40527s = intent.getStringExtra("unitId");
        this.f40528t = intent.getIntExtra("isMirror", -1);
        this.f40529u = intent.getBooleanExtra("isBusiness", false);
        this.f40530v = intent.getBooleanExtra("isFromKnowledgeGraph", false);
        this.f40531w = intent.getStringExtra("microTopicId");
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
            this.f40522n = true;
            if (requestCode == 2) {
                if (!C22766f.m91330a(this.f40516h) && !C22766f.m91330a(this.f40517i)) {
                    this.f40516h.removeAll(this.f40517i);
                    this.f40517i.clear();
                    this.f40510b.notifyDataSetChanged();
                }
                m45618R5();
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_teacher_resource_batch_edit);
        this.f40525q = (TeacherResourcesViewModel) new ViewModelProvider(this).get(TeacherResourcesViewModel.class);
        m45581H5();
        initView();
        m45582K5();
        m45615I5();
        m45620W5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LocalBroadcastManager.getInstance(this).unregisterReceiver(this.f40508F);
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
