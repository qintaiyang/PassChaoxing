package com.chaoxing.mobile.fanya.p229ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12263b;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.p229ui.ClassPPTEditAdapter;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm.C35163c;
import m30.InterfaceC37621c;
import n30.InterfaceC37865b;
import n30.InterfaceC37867d;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p1063wv.C41243d;
import p514df.C32541b0;
import p746lm.InterfaceC37478d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditAllPptTaskActivity extends BaseActivity {

    /* renamed from: u */
    public static final int f43913u = 16913;

    /* renamed from: a */
    public CToolbar f43914a;

    /* renamed from: b */
    public SwipeRecyclerView f43915b;

    /* renamed from: c */
    public TextView f43916c;

    /* renamed from: d */
    public TextView f43917d;

    /* renamed from: e */
    public View f43918e;

    /* renamed from: h */
    public ClassPPTEditAdapter f43921h;

    /* renamed from: i */
    public Course f43922i;

    /* renamed from: j */
    public ClassPPT f43923j;

    /* renamed from: p */
    public boolean f43929p;

    /* renamed from: f */
    public List<ClassPPT> f43919f = new ArrayList();

    /* renamed from: g */
    public List<ClassPPT> f43920g = new ArrayList();

    /* renamed from: k */
    public ClassPPTEditAdapter.InterfaceC12489c f43924k = new C12821d();

    /* renamed from: l */
    public InterfaceC37865b f43925l = new C12822e();

    /* renamed from: m */
    public InterfaceC37621c f43926m = new C12823f();

    /* renamed from: n */
    public int f43927n = -1;

    /* renamed from: o */
    public int f43928o = -1;

    /* renamed from: q */
    public InterfaceC37867d f43930q = new C12824g();

    /* renamed from: r */
    public CToolbar.InterfaceC8173c f43931r = new C12825h();

    /* renamed from: s */
    public View.OnClickListener f43932s = new ViewOnClickListenerC12826i();

    /* renamed from: t */
    public boolean f43933t = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditAllPptTaskActivity$a */
    public class C12818a extends AbstractC33340c<CourseBaseResponse> {
        public C12818a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditAllPptTaskActivity$b */
    public class C12819b implements Observer<C32518b<CourseBaseResponse>> {
        public C12819b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                EditAllPptTaskActivity.this.f43918e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                EditAllPptTaskActivity.this.m49611I5(apiResponse);
                EditAllPptTaskActivity.this.f43918e.setVisibility(8);
            } else if (apiResponse.m132373d()) {
                EditAllPptTaskActivity.this.f43918e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditAllPptTaskActivity$c */
    public class C12820c extends AbstractC33340c<CourseBaseResponse> {
        public C12820c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditAllPptTaskActivity$d */
    public class C12821d implements ClassPPTEditAdapter.InterfaceC12489c {
        public C12821d() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassPPTEditAdapter.InterfaceC12489c
        /* renamed from: a */
        public boolean mo48339a(ClassPPT task) {
            return EditAllPptTaskActivity.this.m49605A5(task);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassPPTEditAdapter.InterfaceC12489c
        /* renamed from: b */
        public void mo48340b(RecyclerView.ViewHolder viewHolder) {
            EditAllPptTaskActivity.this.f43915b.m131427y(viewHolder);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.ClassPPTEditAdapter.InterfaceC12489c
        /* renamed from: c */
        public void mo48341c(ClassPPT task, boolean isChecked) {
            if (!isChecked) {
                Iterator it = EditAllPptTaskActivity.this.f43920g.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((ClassPPT) it.next()).getAid() == task.getAid()) {
                        it.remove();
                        break;
                    }
                }
            } else if (!EditAllPptTaskActivity.this.m49605A5(task)) {
                EditAllPptTaskActivity.this.f43920g.add(task);
            }
            EditAllPptTaskActivity.this.f43921h.notifyDataSetChanged();
            EditAllPptTaskActivity.this.m49614O5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditAllPptTaskActivity$e */
    public class C12822e implements InterfaceC37865b {
        public C12822e() {
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: a */
        public boolean mo27100a(RecyclerView.ViewHolder srcHolder, RecyclerView.ViewHolder targetHolder) {
            int adapterPosition = srcHolder.getAdapterPosition();
            int adapterPosition2 = targetHolder.getAdapterPosition();
            Collections.swap(EditAllPptTaskActivity.this.f43919f, adapterPosition, adapterPosition2);
            EditAllPptTaskActivity.this.f43921h.notifyItemMoved(adapterPosition, adapterPosition2);
            return true;
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: b */
        public void mo27101b(RecyclerView.ViewHolder srcHolder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditAllPptTaskActivity$f */
    public class C12823f implements InterfaceC37621c {
        public C12823f() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            CheckBox checkBox;
            if (!CommonUtils.isFastClick() && (checkBox = (CheckBox) itemView.findViewById(C8207R.id.cb_select)) != null) {
                checkBox.setChecked(!checkBox.isChecked());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditAllPptTaskActivity$g */
    public class C12824g implements InterfaceC37867d {

        /* renamed from: d */
        public int f43940d;

        @Override // n30.InterfaceC37867d
        /* renamed from: a */
        public void mo27102a(RecyclerView.ViewHolder viewHolder, int actionState) {
            int adapterPosition;
            if (actionState == 2) {
                this.f43940d = viewHolder.getAdapterPosition();
                return;
            }
            if (actionState != 0 || (adapterPosition = viewHolder.getAdapterPosition()) == this.f43940d) {
                return;
            }
            EditAllPptTaskActivity.this.f43929p = true;
            EditAllPptTaskActivity.this.f43919f.add(adapterPosition, (ClassPPT) EditAllPptTaskActivity.this.f43919f.remove(adapterPosition));
            EditAllPptTaskActivity.this.f43921h.notifyDataSetChanged();
            if (EditAllPptTaskActivity.this.f43927n == -1 || EditAllPptTaskActivity.this.f43928o == -1) {
                EditAllPptTaskActivity.this.f43927n = this.f43940d;
                EditAllPptTaskActivity.this.f43928o = adapterPosition;
            }
            EditAllPptTaskActivity editAllPptTaskActivity = EditAllPptTaskActivity.this;
            editAllPptTaskActivity.f43927n = Math.min(editAllPptTaskActivity.f43927n, this.f43940d);
            EditAllPptTaskActivity editAllPptTaskActivity2 = EditAllPptTaskActivity.this;
            editAllPptTaskActivity2.f43927n = Math.min(editAllPptTaskActivity2.f43927n, adapterPosition);
            EditAllPptTaskActivity editAllPptTaskActivity3 = EditAllPptTaskActivity.this;
            editAllPptTaskActivity3.f43928o = Math.max(editAllPptTaskActivity3.f43928o, this.f43940d);
            EditAllPptTaskActivity editAllPptTaskActivity4 = EditAllPptTaskActivity.this;
            editAllPptTaskActivity4.f43928o = Math.max(editAllPptTaskActivity4.f43928o, adapterPosition);
            EditAllPptTaskActivity.this.m49614O5();
            C35163c.m139593U();
        }

        public C12824g() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditAllPptTaskActivity$h */
    public class C12825h implements CToolbar.InterfaceC8173c {
        public C12825h() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == EditAllPptTaskActivity.this.f43914a.getRightAction()) {
                EditAllPptTaskActivity.this.m49581L5();
                return;
            }
            if (view == EditAllPptTaskActivity.this.f43914a.getLeftAction()) {
                EditAllPptTaskActivity.this.onBackPressed();
                return;
            }
            if (view == EditAllPptTaskActivity.this.f43914a.getLeftAction2()) {
                if (EditAllPptTaskActivity.this.m49612J5()) {
                    EditAllPptTaskActivity.this.f43920g.clear();
                    EditAllPptTaskActivity.this.f43921h.notifyDataSetChanged();
                } else {
                    EditAllPptTaskActivity.this.f43920g.clear();
                    EditAllPptTaskActivity.this.m49615x5();
                    EditAllPptTaskActivity.this.f43921h.notifyDataSetChanged();
                }
                EditAllPptTaskActivity.this.m49614O5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditAllPptTaskActivity$i */
    public class ViewOnClickListenerC12826i implements View.OnClickListener {
        public ViewOnClickListenerC12826i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.tv_delete) {
                EditAllPptTaskActivity.this.m49603y5();
                C35163c.m139591S();
            } else if (id2 == C8207R.id.tv_move) {
                EditAllPptTaskActivity.this.m49604z5();
                C35163c.m139592T();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditAllPptTaskActivity$j */
    public class C12827j implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ClassPPT f43944a;

        public C12827j(final ClassPPT val$moveFolder) {
            this.f43944a = val$moveFolder;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                EditAllPptTaskActivity.this.f43918e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                EditAllPptTaskActivity.this.m49610H5(apiResponse, this.f43944a);
                EditAllPptTaskActivity.this.f43918e.setVisibility(8);
            } else if (apiResponse.m132373d()) {
                EditAllPptTaskActivity.this.f43918e.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditAllPptTaskActivity$k */
    public class C12828k extends AbstractC33340c<CourseBaseResponse> {
        public C12828k() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.EditAllPptTaskActivity$l */
    public class C12829l implements Observer<C32518b<CourseBaseResponse>> {
        public C12829l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                EditAllPptTaskActivity.this.f43918e.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                EditAllPptTaskActivity.this.m49609G5(apiResponse);
                EditAllPptTaskActivity.this.f43918e.setVisibility(8);
            } else if (apiResponse.m132373d()) {
                EditAllPptTaskActivity.this.f43918e.setVisibility(8);
            }
        }
    }

    /* renamed from: I5 */
    public final void m49611I5(C32518b<CourseBaseResponse> apiResponse) {
        this.f43933t = false;
        if (apiResponse.f125855c.getResult() != 1) {
            C6518a.m23606k(this, apiResponse.f125855c.getErrorMsg()).m23623s();
            return;
        }
        C6518a.m23606k(this, apiResponse.f125855c.getMsg()).m23623s();
        EventBus.getDefault().post(new C32541b0(this.f43923j));
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L5 */
    public void m49581L5() {
        String str;
        if (this.f43929p && !this.f43933t) {
            this.f43933t = true;
            Map mapM49606C5 = m49606C5(this.f43919f);
            if (mapM49606C5.isEmpty()) {
                return;
            }
            InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132429a().m135176k(new C12820c()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
            String str2 = mapM49606C5.get(0) + "";
            String str3 = mapM49606C5.get(1) + "";
            String str4 = mapM49606C5.get(2) + "";
            if (this.f43923j == null) {
                str = "0";
            } else {
                str = this.f43923j.getAid() + "";
            }
            interfaceC37478d.m154091M(str2, str3, str4, str).observe(this, new C12819b());
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f43914a = cToolbar;
        cToolbar.setTitle(C8207R.string.bookCollections_longclick);
        this.f43914a.setOnActionClickListener(this.f43931r);
        this.f43914a.getLeftAction2().setVisibility(0);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_ppt_task);
        this.f43915b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f43915b.setOnItemClickListener(this.f43926m);
        this.f43915b.setOnItemMoveListener(this.f43925l);
        this.f43915b.setOnItemStateChangedListener(this.f43930q);
        ClassPPTEditAdapter classPPTEditAdapter = new ClassPPTEditAdapter(this, this.f43919f);
        this.f43921h = classPPTEditAdapter;
        classPPTEditAdapter.m48338s(this.f43924k);
        this.f43915b.setAdapter(this.f43921h);
        TextView textView = (TextView) findViewById(C8207R.id.tv_delete);
        this.f43916c = textView;
        textView.setOnClickListener(this.f43932s);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_move);
        this.f43917d = textView2;
        textView2.setOnClickListener(this.f43932s);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f43918e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        m49614O5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m49603y5() {
        if (this.f43920g.isEmpty()) {
            return;
        }
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12818a()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154173q(m49607E5(this.f43920g)).observe(this, new C12829l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m49604z5() {
        Intent intent = new Intent(this, (Class<?>) PptFolderListActivity.class);
        intent.putExtra("course", (Parcelable) this.f43922i);
        intent.putExtra("parentFolder", this.f43923j);
        intent.putParcelableArrayListExtra("moveList", (ArrayList) this.f43920g);
        startActivityForResult(intent, f43913u);
    }

    /* renamed from: A5 */
    public final boolean m49605A5(ClassPPT checkTask) {
        Iterator<ClassPPT> it = this.f43920g.iterator();
        while (it.hasNext()) {
            if (it.next().getAid() == checkTask.getAid()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: C5 */
    public final Map m49606C5(List<ClassPPT> list) {
        HashMap map = new HashMap();
        if (list.isEmpty()) {
            return map;
        }
        double sort = list.get(0).getSort();
        double sort2 = list.get(0).getSort();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            ClassPPT classPPT = list.get(i11);
            double sort3 = classPPT.getSort();
            if (sort3 > sort) {
                sort = sort3;
            }
            if (sort3 < sort2) {
                sort2 = sort3;
            }
            if (i11 == list.size() - 1) {
                sb2.append(classPPT.getAid() + "");
            } else {
                sb2.append(classPPT.getAid() + ",");
            }
        }
        map.put(0, Double.valueOf(sort));
        map.put(1, Double.valueOf(sort2));
        map.put(2, sb2.toString());
        return map;
    }

    /* renamed from: E5 */
    public final String m49607E5(List<ClassPPT> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            ClassPPT classPPT = list.get(i11);
            if (i11 == list.size() - 1) {
                sb2.append(classPPT.getAid() + "");
            } else {
                sb2.append(classPPT.getAid() + ",");
            }
        }
        return sb2.toString();
    }

    /* renamed from: F5 */
    public final String m49608F5() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f43920g.size(); i11++) {
            ClassPPT classPPT = this.f43920g.get(i11);
            if (i11 == this.f43920g.size() - 1) {
                sb2.append(classPPT.getAid() + "");
            } else {
                sb2.append(classPPT.getAid() + ",");
            }
        }
        return sb2.toString();
    }

    /* renamed from: G5 */
    public final void m49609G5(C32518b<CourseBaseResponse> apiResponse) {
        if (apiResponse.f125855c.getResult() != 1) {
            C6518a.m23606k(this, apiResponse.f125855c.getErrorMsg()).m23623s();
            return;
        }
        Iterator<ClassPPT> it = this.f43919f.iterator();
        while (it.hasNext()) {
            ClassPPT next = it.next();
            Iterator<ClassPPT> it2 = this.f43920g.iterator();
            while (it2.hasNext()) {
                if (next.getAid() == it2.next().getAid()) {
                    it.remove();
                }
            }
        }
        this.f43920g.clear();
        C6518a.m23606k(this, apiResponse.f125855c.getMsg()).m23623s();
        this.f43921h.notifyDataSetChanged();
        EventBus.getDefault().post(new C32541b0(this.f43923j, null));
        m49614O5();
    }

    /* renamed from: H5 */
    public final void m49610H5(C32518b<CourseBaseResponse> apiResponse, ClassPPT moveFolder) {
        if (apiResponse.f125855c.getResult() != 1) {
            C6518a.m23606k(this, apiResponse.f125855c.getErrorMsg()).m23623s();
            return;
        }
        Iterator<ClassPPT> it = this.f43919f.iterator();
        while (it.hasNext()) {
            ClassPPT next = it.next();
            Iterator<ClassPPT> it2 = this.f43920g.iterator();
            while (it2.hasNext()) {
                if (next.getAid() == it2.next().getAid()) {
                    it.remove();
                }
            }
        }
        this.f43920g.clear();
        C6518a.m23606k(this, apiResponse.f125855c.getMsg()).m23623s();
        this.f43921h.notifyDataSetChanged();
        m49614O5();
        EventBus.getDefault().post(new C32541b0(this.f43923j, moveFolder));
    }

    /* renamed from: J5 */
    public final boolean m49612J5() {
        return !this.f43919f.isEmpty() && this.f43920g.size() == this.f43919f.size();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 16913 && resultCode == -1 && data != null) {
            m49613K5((ClassPPT) data.getParcelableExtra("folder"));
        }
    }

    /* renamed from: x5 */
    public final void m49615x5() {
        Iterator<ClassPPT> it = this.f43919f.iterator();
        while (it.hasNext()) {
            this.f43920g.add(it.next());
        }
    }

    /* renamed from: K5 */
    public final void m49613K5(ClassPPT moveFolder) {
        String str;
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132429a().m135176k(new C12828k()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        String strM49608F5 = m49608F5();
        if (this.f43923j == null) {
            str = "0";
        } else {
            str = this.f43923j.getAid() + "";
        }
        interfaceC37478d.m154174q0(strM49608F5, str, moveFolder.getAid() + "", this.f43922i.f23564id).observe(this, new C12827j(moveFolder));
    }

    /* renamed from: O5 */
    public final void m49614O5() {
        if (m49612J5()) {
            this.f43914a.getLeftAction2().setText(C25727R.string.public_cancel_select_all);
        } else {
            this.f43914a.getLeftAction2().setText(C25727R.string.public_select_all);
        }
        if (this.f43919f.isEmpty()) {
            this.f43914a.getLeftAction2().setTextColor(-6710887);
            this.f43914a.getLeftAction2().setEnabled(false);
        } else {
            this.f43914a.getLeftAction2().setTextColor(-16737793);
            this.f43914a.getLeftAction2().setEnabled(true);
        }
        if (this.f43929p) {
            this.f43914a.getRightAction().setText(C8207R.string.positive);
            this.f43914a.getRightAction().setTextColor(-16737793);
            this.f43914a.getRightAction().setVisibility(0);
        } else {
            this.f43914a.getRightAction().setVisibility(8);
        }
        if (this.f43920g.isEmpty()) {
            this.f43916c.setEnabled(false);
            this.f43917d.setEnabled(false);
            this.f43916c.setTextColor(-6710887);
            this.f43916c.setBackgroundColor(-657672);
            this.f43917d.setTextColor(-6710887);
            this.f43917d.setBackgroundColor(-657672);
            return;
        }
        this.f43916c.setEnabled(true);
        this.f43917d.setEnabled(true);
        this.f43916c.setTextColor(-1);
        this.f43916c.setBackgroundColor(getResources().getColor(C8207R.color.common_delete));
        this.f43917d.setTextColor(-1);
        this.f43917d.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_move));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.POSTING)
    public void getEditTaskList(C12263b editEvent) {
        List<ClassPPT> listM47292a = editEvent.m47292a();
        if (!listM47292a.isEmpty()) {
            this.f43919f.addAll(listM47292a);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_edit_all_ppttask);
        EventBus.getDefault().register(this);
        this.f43922i = (Course) getIntent().getParcelableExtra("course");
        this.f43923j = (ClassPPT) getIntent().getParcelableExtra("folder");
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().removeAllStickyEvents();
        EventBus.getDefault().unregister(this);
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
