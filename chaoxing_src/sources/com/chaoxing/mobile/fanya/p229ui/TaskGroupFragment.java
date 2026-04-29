package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.persistence.C11563d;
import com.chaoxing.mobile.fanya.C12264c;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.chaoxing.mobile.fanya.p229ui.C13180g1;
import com.fanzhou.loader.Result;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import n30.InterfaceC37865b;
import n30.InterfaceC37867d;
import org.json.JSONArray;
import org.json.JSONObject;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TaskGroupFragment extends BaseFragment implements View.OnClickListener, DragSortListView.InterfaceC29071j {

    /* renamed from: w */
    public static final int f44663w = 61056;

    /* renamed from: e */
    public SwipeRecyclerView f44664e;

    /* renamed from: f */
    public int f44665f;

    /* renamed from: g */
    public View f44666g;

    /* renamed from: h */
    public C13180g1 f44667h;

    /* renamed from: l */
    public Course f44671l;

    /* renamed from: m */
    public String f44672m;

    /* renamed from: n */
    public TaskGroup f44673n;

    /* renamed from: o */
    public C12264c f44674o;

    /* renamed from: i */
    public List<ClassTaskItem> f44668i = new ArrayList();

    /* renamed from: j */
    public List<TaskGroup> f44669j = new ArrayList();

    /* renamed from: k */
    public List<ClassTaskItem> f44670k = new ArrayList();

    /* renamed from: p */
    public int f44675p = -1;

    /* renamed from: q */
    public int f44676q = -1;

    /* renamed from: r */
    public boolean f44677r = false;

    /* renamed from: s */
    public InterfaceC37867d f44678s = new C13003e();

    /* renamed from: t */
    public InterfaceC37865b f44679t = new C13004f();

    /* renamed from: u */
    public C13180g1.c f44680u = new C13005g();

    /* renamed from: v */
    public InterfaceC37621c f44681v = new C13006h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$a */
    public class C12999a implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ TaskGroup f44682a;

        /* renamed from: b */
        public final /* synthetic */ String f44683b;

        public C12999a(final TaskGroup val$missionGroup, final String val$name) {
            this.f44682a = val$missionGroup;
            this.f44683b = val$name;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                TaskGroupFragment.this.f44666g.setVisibility(0);
                return;
            }
            TaskGroupFragment.this.f44666g.setVisibility(8);
            if (response.m132376g()) {
                TaskGroupFragment.this.m50220I9(response.f125855c, this.f44682a, this.f44683b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$b */
    public class C13000b implements TextWatcher {

        /* renamed from: a */
        public final /* synthetic */ EditText f44685a;

        public C13000b(final EditText val$etName) {
            this.f44685a = val$etName;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String string = s11.toString();
            if (string.length() > 16) {
                this.f44685a.setText(string.substring(0, 16));
                this.f44685a.setSelection(16);
                C6518a.m23606k(TaskGroupFragment.this.getContext(), "最多输入16个字哦").m23623s();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$c */
    public class DialogInterfaceOnClickListenerC13001c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13001c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$d */
    public class DialogInterfaceOnClickListenerC13002d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f44688a;

        /* renamed from: b */
        public final /* synthetic */ TaskGroup f44689b;

        public DialogInterfaceOnClickListenerC13002d(final EditText val$etName, final TaskGroup val$missionGroup) {
            this.f44688a = val$etName;
            this.f44689b = val$missionGroup;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TaskGroupFragment.this.f44672m = this.f44688a.getText().toString();
            TaskGroupFragment taskGroupFragment = TaskGroupFragment.this;
            taskGroupFragment.m50218F9(this.f44689b, taskGroupFragment.f44672m);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$e */
    public class C13003e implements InterfaceC37867d {

        /* renamed from: d */
        public int f44691d;

        @Override // n30.InterfaceC37867d
        /* renamed from: a */
        public void mo27102a(RecyclerView.ViewHolder viewHolder, int actionState) {
            if (actionState == 2) {
                this.f44691d = viewHolder.getAdapterPosition();
            } else if (actionState == 0) {
                int adapterPosition = viewHolder.getAdapterPosition();
                if (adapterPosition == this.f44691d) {
                    return;
                }
                TaskGroupFragment taskGroupFragment = TaskGroupFragment.this;
                taskGroupFragment.f44677r = true;
                TaskGroupFragment.this.f44669j.add(adapterPosition, (TaskGroup) taskGroupFragment.f44669j.remove(adapterPosition));
                TaskGroupFragment.this.f44667h.notifyDataSetChanged();
                if (TaskGroupFragment.this.f44675p == -1 || TaskGroupFragment.this.f44676q == -1) {
                    TaskGroupFragment.this.f44675p = this.f44691d;
                    TaskGroupFragment.this.f44676q = adapterPosition;
                }
                TaskGroupFragment taskGroupFragment2 = TaskGroupFragment.this;
                taskGroupFragment2.f44675p = Math.min(taskGroupFragment2.f44675p, this.f44691d);
                TaskGroupFragment taskGroupFragment3 = TaskGroupFragment.this;
                taskGroupFragment3.f44675p = Math.min(taskGroupFragment3.f44675p, adapterPosition);
                TaskGroupFragment taskGroupFragment4 = TaskGroupFragment.this;
                taskGroupFragment4.f44676q = Math.max(taskGroupFragment4.f44676q, this.f44691d);
                TaskGroupFragment taskGroupFragment5 = TaskGroupFragment.this;
                taskGroupFragment5.f44676q = Math.max(taskGroupFragment5.f44676q, adapterPosition);
            }
            ((EditTaskActivity) TaskGroupFragment.this.getActivity()).m49664i5();
        }

        public C13003e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$f */
    public class C13004f implements InterfaceC37865b {
        public C13004f() {
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: a */
        public boolean mo27100a(RecyclerView.ViewHolder srcHolder, RecyclerView.ViewHolder targetHolder) {
            int adapterPosition = srcHolder.getAdapterPosition();
            int adapterPosition2 = targetHolder.getAdapterPosition();
            Collections.swap(TaskGroupFragment.this.f44669j, adapterPosition, adapterPosition2);
            TaskGroupFragment.this.f44667h.notifyItemMoved(adapterPosition, adapterPosition2);
            return true;
        }

        @Override // n30.InterfaceC37865b
        /* renamed from: b */
        public void mo27101b(RecyclerView.ViewHolder srcHolder) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$g */
    public class C13005g implements C13180g1.c {
        public C13005g() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13180g1.c
        /* renamed from: a */
        public void mo50228a(TaskGroup group, int position) {
            TaskGroupFragment.this.m50224N9(group);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13180g1.c
        /* renamed from: b */
        public void mo50229b(C13180g1.d holder) {
            TaskGroupFragment.this.f44664e.m131427y(holder);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$h */
    public class C13006h implements InterfaceC37621c {
        public C13006h() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            TaskGroup taskGroupM50806p = TaskGroupFragment.this.f44667h.m50806p(position);
            if (TaskGroupFragment.this.f44665f != 39169) {
                TaskGroupFragment.this.m50225O9(taskGroupM50806p);
            } else if (TaskGroupFragment.this.f44667h.m50807q(taskGroupM50806p)) {
                TaskGroupFragment.this.m50223M9(taskGroupM50806p);
            } else {
                C6518a.m23606k(TaskGroupFragment.this.getContext(), "活动已在分组内").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$i */
    public class DialogInterfaceOnClickListenerC13007i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13007i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$j */
    public class DialogInterfaceOnClickListenerC13008j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TaskGroup f44697a;

        public DialogInterfaceOnClickListenerC13008j(final TaskGroup val$group) {
            this.f44697a = val$group;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TaskGroupFragment.this.m50217E9(this.f44697a);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$k */
    public class C13009k implements Observer<C32518b<Result>> {
        public C13009k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                TaskGroupFragment.this.f44666g.setVisibility(0);
                return;
            }
            TaskGroupFragment.this.f44666g.setVisibility(8);
            if (response.m132376g()) {
                TaskGroupFragment.this.m50198K9(response.f125855c);
            } else if (response.m132373d()) {
                C6518a.m23606k(TaskGroupFragment.this.getContext(), C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$l */
    public class C13010l implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ TaskGroup f44700a;

        public C13010l(final TaskGroup val$group) {
            this.f44700a = val$group;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                TaskGroupFragment.this.f44666g.setVisibility(0);
                return;
            }
            TaskGroupFragment.this.f44666g.setVisibility(8);
            if (response.m132376g()) {
                TaskGroupFragment.this.m50219H9(response.f125855c, this.f44700a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskGroupFragment$m */
    public class C13011m implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ TaskGroup f44702a;

        public C13011m(final TaskGroup val$group) {
            this.f44702a = val$group;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                TaskGroupFragment.this.f44666g.setVisibility(0);
                return;
            }
            TaskGroupFragment.this.f44666g.setVisibility(8);
            if (response.m132376g()) {
                TaskGroupFragment.this.m50221J9(response.f125855c, this.f44702a);
            }
        }
    }

    /* renamed from: G9 */
    private String m50197G9() {
        String str = "";
        for (int i11 = 0; i11 < this.f44670k.size(); i11++) {
            ClassTask classTask = this.f44670k.get(i11).getClassTask();
            str = i11 == this.f44670k.size() - 1 ? str + classTask.getAid() + "" : str + classTask.getAid() + ",";
        }
        return str;
    }

    private void initView(View view) {
        this.f44666g = view.findViewById(C8207R.id.viewLoading);
        this.f44664e = (SwipeRecyclerView) view.findViewById(C8207R.id.listView);
        C13180g1 c13180g1 = new C13180g1(getContext(), this.f44669j);
        this.f44667h = c13180g1;
        c13180g1.m50809s(this.f44680u);
        this.f44664e.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f44664e.setOnItemMoveListener(this.f44679t);
        this.f44664e.setOnItemStateChangedListener(this.f44678s);
        this.f44664e.setOnItemClickListener(this.f44681v);
        this.f44664e.setAdapter(this.f44667h);
        this.f44667h.notifyDataSetChanged();
        this.f44667h.m50808r(this.f44665f);
        this.f44667h.m50810t(this.f44670k);
    }

    /* renamed from: D9 */
    public void m50216D9() {
        Intent intent = new Intent(getContext(), (Class<?>) CreateTaskGroupActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f44671l);
        intent.putExtras(bundle);
        startActivityForResult(intent, 61056);
    }

    /* renamed from: N9 */
    public final void m50224N9(final TaskGroup group) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24879v("删除此分组，组下的活动会移动到未分组，确认删除？");
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC13007i());
        customerDialog.m24867L(C8207R.string.positive, new DialogInterfaceOnClickListenerC13008j(group));
        customerDialog.show();
    }

    /* renamed from: O9 */
    public final void m50225O9(final TaskGroup missionGroup) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24879v("编辑分组名称");
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.mission_group_et, (ViewGroup) null);
        EditText editText = (EditText) viewInflate.findViewById(C8207R.id.et_name);
        editText.setText(missionGroup.getName());
        editText.setSelection(editText.length());
        editText.requestFocus();
        editText.addTextChangedListener(new C13000b(editText));
        customerDialog.m24870i(viewInflate);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC13001c());
        customerDialog.m24867L(C8207R.string.positive, new DialogInterfaceOnClickListenerC13002d(editText, missionGroup));
        CustomerDialog.m24844O(getContext(), editText);
        customerDialog.show();
    }

    /* renamed from: P9 */
    public void m50226P9() {
        if (this.f44677r) {
            try {
                ArrayList<TaskGroup> arrayList = new ArrayList();
                arrayList.add(this.f44673n);
                arrayList.addAll(this.f44669j);
                JSONArray jSONArray = new JSONArray();
                for (TaskGroup taskGroup : arrayList) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", taskGroup.getId());
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("data", jSONArray);
                C11563d.m44343l().m44363v(this.f44671l.f23564id, jSONObject2.toString()).observe(this, new C13009k());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        if (from == to2) {
            return;
        }
        List<ClassTaskItem> list = this.f44668i;
        list.add(to2, list.remove(from));
        this.f44667h.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m50198K9(Result result) {
        if (result.getStatus() == 1) {
            C6518a.m23606k(getContext(), result.getMessage()).m23623s();
            this.f44674o.m47307n(this.f44673n, this.f44669j);
            this.f44674o.m47314u(true);
            getActivity().setResult(-1, new Intent());
            getActivity().finish();
            return;
        }
        C6518a.m23606k(getContext(), result.getMessage()).m23623s();
    }

    /* renamed from: E9 */
    public final void m50217E9(TaskGroup group) {
        C11563d.m44343l().m44347e(group.getId() + "").observe(this, new C13010l(group));
    }

    /* renamed from: F9 */
    public final void m50218F9(TaskGroup missionGroup, String name) {
        C11563d.m44343l().m44348f(missionGroup.getId() + "", name).observe(this, new C12999a(missionGroup, name));
    }

    /* renamed from: H9 */
    public final void m50219H9(Result result, TaskGroup deleteGroup) {
        if (result.getStatus() == 1) {
            Iterator<TaskGroup> it = this.f44669j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().getId() == deleteGroup.getId()) {
                    it.remove();
                    break;
                }
            }
            this.f44674o.m47307n(this.f44673n, this.f44669j);
            this.f44674o.m47314u(true);
            this.f44667h.notifyDataSetChanged();
            C6518a.m23606k(getContext(), result.getMessage()).m23623s();
            return;
        }
        C6518a.m23606k(getContext(), result.getMessage()).m23623s();
    }

    /* renamed from: I9 */
    public final void m50220I9(Result result, TaskGroup editGroup, String name) {
        if (result.getStatus() == 1) {
            Iterator<TaskGroup> it = this.f44669j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TaskGroup next = it.next();
                if (next.getId() == editGroup.getId()) {
                    next.setName(name);
                    break;
                }
            }
            this.f44674o.m47307n(this.f44673n, this.f44669j);
            this.f44674o.m47314u(false);
            this.f44667h.notifyDataSetChanged();
        }
        C6518a.m23606k(getContext(), result.getMessage()).m23623s();
    }

    /* renamed from: J9 */
    public final void m50221J9(Result result, TaskGroup group) {
        if (result.getStatus() == 1) {
            this.f44674o.m47308o(group);
            this.f44674o.m47314u(true);
            C6518a.m23606k(getContext(), result.getMessage()).m23623s();
            getActivity().setResult(-1, new Intent());
            getActivity().finish();
            return;
        }
        C6518a.m23606k(getContext(), result.getMessage()).m23623s();
    }

    /* renamed from: L9 */
    public void m50222L9() {
        C12264c c12264cM47294i = C12264c.m47294i(getContext());
        this.f44674o = c12264cM47294i;
        this.f44671l = c12264cM47294i.m47301g();
        this.f44670k.clear();
        List<ClassTaskItem> listM47306m = this.f44674o.m47306m();
        if (listM47306m != null) {
            this.f44670k.addAll(listM47306m);
        }
        List<ClassTaskItem> listM47299e = this.f44674o.m47299e();
        List<ClassTaskItem> list = this.f44674o.m47304k().get(C12264c.f42137n);
        if (!listM47299e.isEmpty()) {
            this.f44668i.addAll(listM47299e);
            this.f44669j.clear();
            Iterator<ClassTaskItem> it = list.iterator();
            while (it.hasNext()) {
                this.f44669j.add(it.next().getTaskGroup());
            }
            int i11 = this.f44665f;
            if (i11 == 39170 || i11 == 39171) {
                this.f44673n = this.f44669j.remove(0);
            }
        }
    }

    /* renamed from: M9 */
    public final void m50223M9(TaskGroup group) {
        C11563d.m44343l().m44361t(m50197G9(), group.getId() + "").observe(this, new C13011m(group));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        List<ClassTaskItem> list;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61056 && resultCode == -1 && data != null && (list = C12264c.m47294i(getContext()).m47304k().get(C12264c.f42137n)) != null) {
            this.f44669j.clear();
            Iterator<ClassTaskItem> it = list.iterator();
            while (it.hasNext()) {
                this.f44669j.add(it.next().getTaskGroup());
            }
            this.f44667h.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            getActivity().finish();
        } else if (id2 == C8207R.id.btnRight) {
            if (this.f44665f == 39169) {
                m50216D9();
            } else {
                m50226P9();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        super.onCreate(savedInstanceState);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_task_group, (ViewGroup) null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f44665f = arguments.getInt("editMode");
        }
        initView(viewInflate);
        m50222L9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
